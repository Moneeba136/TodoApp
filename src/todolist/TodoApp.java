package todolist;

import javax.swing.*;
import java.awt.*;

public class TodoApp extends JFrame {
    private TaskManager manager;
    private DefaultListModel<Task> listModel;
    private JList<Task> taskList;

    public TodoApp() {
        manager = new TaskManager();
        listModel = new DefaultListModel<>();

        setTitle("TODO List Application");
        setSize(550, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center window
        setLayout(new BorderLayout(10, 10));

        // Task list with font & color
        taskList = new JList<>(listModel);
        taskList.setFont(new Font("Arial", Font.PLAIN, 16));
        taskList.setSelectionBackground(new Color(135, 206, 250)); // Light blue
        JScrollPane scrollPane = new JScrollPane(taskList);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Your Tasks"));
        add(scrollPane, BorderLayout.CENTER);

        // Button panel with spacing
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 4, 10, 0));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton addBtn = new JButton("Add");
        JButton editBtn = new JButton("Edit");
        JButton deleteBtn = new JButton("Delete");
        JButton doneBtn = new JButton("Mark Completed");

        // Button colors
        addBtn.setBackground(new Color(60, 179, 113)); // Green
        addBtn.setForeground(Color.WHITE);
        editBtn.setBackground(new Color(30, 144, 255)); // Blue
        editBtn.setForeground(Color.WHITE);
        deleteBtn.setBackground(new Color(220, 20, 60)); // Red
        deleteBtn.setForeground(Color.WHITE);
        doneBtn.setBackground(new Color(255, 140, 0)); // Orange
        doneBtn.setForeground(Color.WHITE);

        buttonPanel.add(addBtn);
        buttonPanel.add(editBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(doneBtn);
        add(buttonPanel, BorderLayout.SOUTH);

        // Button actions
        addBtn.addActionListener(e -> addTask());
        editBtn.addActionListener(e -> editTask());
        deleteBtn.addActionListener(e -> deleteTask());
        doneBtn.addActionListener(e -> markCompleted());

        // Window background
        getContentPane().setBackground(new Color(245, 245, 245));
        setVisible(true);
    }

    private void addTask() {
        String title = JOptionPane.showInputDialog(this, "Enter task title:");
        if (title == null || title.trim().isEmpty()) return;
        String desc = JOptionPane.showInputDialog(this, "Enter task description:");
        String priority = JOptionPane.showInputDialog(this, "Enter task priority (High/Medium/Low):");
        Task task = new Task(title, desc, priority);
        manager.addTask(task);
        listModel.addElement(task);
    }

    private void editTask() {
        Task selected = taskList.getSelectedValue();
        if (selected == null) return;
        String newTitle = JOptionPane.showInputDialog(this, "Edit title:", selected.getTitle());
        if (newTitle != null) selected.setTitle(newTitle);
        listModel.setElementAt(selected, taskList.getSelectedIndex());
    }

    private void deleteTask() {
        Task selected = taskList.getSelectedValue();
        if (selected == null) return;
        manager.removeTask(selected);
        listModel.removeElement(selected);
    }

    private void markCompleted() {
        Task selected = taskList.getSelectedValue();
        if (selected == null) return;
        selected.setCompleted(true);
        listModel.setElementAt(selected, taskList.getSelectedIndex());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TodoApp());
    }
}

