import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ToDoApp {
    private static final String SAVE_FILE = "tasks.txt";
    private DefaultListModel<String> taskListModel;
    private JList<String> taskList;
    private JTextField taskInput;

    public ToDoApp() {
        // Frame setup
        JFrame frame = new JFrame(" To-Do App - Bhavesh");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(480, 600);
        frame.setLocationRelativeTo(null);

        // Model and List
        taskListModel = new DefaultListModel<>();
        taskList = new JList<>(taskListModel);
        taskList.setCellRenderer(new ColorfulTaskRenderer());
        JScrollPane scrollPane = new JScrollPane(taskList);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(100, 149, 237), 2));
        scrollPane.getVerticalScrollBar().setUnitIncrement(16); // smoother scroll

        // Input field & Add button panel
        taskInput = new JTextField(20);
        styleTextField(taskInput);

        JButton addButton = new JButton("Add Task");
        styleButton(addButton, new Color(70, 130, 180), new Color(100, 149, 237));

        JPanel inputPanel = new JPanel(new BorderLayout(8, 8));
        inputPanel.setBackground(new Color(224, 238, 255));
        inputPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        inputPanel.add(taskInput, BorderLayout.CENTER);
        inputPanel.add(addButton, BorderLayout.EAST);

        // Delete button panel
        JButton deleteButton = new JButton("Delete Task");
        styleButton(deleteButton, new Color(220, 20, 60), new Color(255, 69, 0));
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setBackground(new Color(224, 238, 255));
        bottomPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        bottomPanel.add(deleteButton);

        // Combine input and bottom panels
        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.add(inputPanel, BorderLayout.CENTER);
        southPanel.add(bottomPanel, BorderLayout.SOUTH);
        southPanel.setBackground(new Color(224, 238, 255));

        // Frame layout and background
        frame.setLayout(new BorderLayout(10, 10));
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(southPanel, BorderLayout.SOUTH);
        frame.getContentPane().setBackground(new Color(245, 245, 255)); // light background

        // Load saved tasks
        loadTasks();

        // Add task action
        addButton.addActionListener(e -> addTask());

        // Pressing Enter adds task
        taskInput.addActionListener(e -> addButton.doClick());

        // Delete task action
        deleteButton.addActionListener(e -> {
            int selectedIndex = taskList.getSelectedIndex();
            if (selectedIndex != -1) {
                taskListModel.remove(selectedIndex);
                saveTasks();
            } else {
                JOptionPane.showMessageDialog(frame, "Please select a task to delete.");
            }
        });

        frame.setVisible(true);
    }

    private void addTask() {
        String task = taskInput.getText().trim();
        if (!task.isEmpty()) {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            String fullTask = task + " (added on " + timestamp + ")";
            taskListModel.addElement(fullTask);
            taskInput.setText("");
            saveTasks();
        }
    }

    private void saveTasks() {
        try (BufferedWriter writer = Files.newBufferedWriter(Path.of(SAVE_FILE))) {
            for (int i = 0; i < taskListModel.size(); i++) {
                writer.write(taskListModel.get(i));
                writer.newLine();
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving tasks: " + e.getMessage());
        }
    }

    private void loadTasks() {
        Path path = Path.of(SAVE_FILE);
        if (!Files.exists(path)) return;

        try {
            List<String> tasks = Files.readAllLines(path);
            for (String task : tasks) {
                taskListModel.addElement(task);
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error loading tasks: " + e.getMessage());
        }
    }

    // Helper to style buttons with colors and hover effect
    private void styleButton(JButton button, Color bg, Color hoverBg) {
        button.setBackground(bg);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(hoverBg);
            }
            public void mouseExited(MouseEvent e) {
                button.setBackground(bg);
            }
        });
    }

    // Helper to style text field
    private void styleTextField(JTextField field) {
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(100, 149, 237), 2),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
    }

    // Renderer colors tasks by how recently they were added
    static class ColorfulTaskRenderer extends JLabel implements ListCellRenderer<String> {
        private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        public ColorfulTaskRenderer() {
            setOpaque(true);
            setFont(new Font("Segoe UI", Font.PLAIN, 14));
            setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
        }

        @Override
        public Component getListCellRendererComponent(JList<? extends String> list, String value, int index,
                                                      boolean isSelected, boolean cellHasFocus) {
            setText(value);

            Color bg = isSelected ? new Color(100, 149, 237) : Color.WHITE;
            setBackground(bg);

            Color fg = Color.DARK_GRAY;

            try {
                int idx = value.lastIndexOf("(added on ");
                if (idx != -1) {
                    String tsStr = value.substring(idx + 10, idx + 29);
                    LocalDateTime taskTime = LocalDateTime.parse(tsStr, formatter);
                    LocalDateTime now = LocalDateTime.now();
                    long minutesAgo = java.time.Duration.between(taskTime, now).toMinutes();

                    if (minutesAgo < 5) fg = new Color(0, 128, 0);          // bright green <5 mins
                    else if (minutesAgo < 60) fg = new Color(34, 139, 34);  // dark green <1 hour
                    else if (minutesAgo < 1440) fg = new Color(255, 140, 0);// orange <1 day
                    else fg = Color.GRAY;                                   // gray older
                }
            } catch (Exception ignored) {}

            setForeground(fg);

            return this;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ToDoApp::new);
    }
}
