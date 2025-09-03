import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;
import java.util.List;

public class Dashboard extends JFrame {
    private JLabel logoLabel;
    private static final String LOGO_PATH = "C:\\Users\\Zhafkiel\\Documents\\Java1\\photo\\AICSlogo.png";

    
    public Dashboard() {
        setTitle("Student Information System - Administrator Dashboard");
        setSize(1000, 800);
        

        // Set overall frame background
        JPanel contentPane = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                GradientPaint gradient = new GradientPaint(0, 0, new Color(52, 152, 219), 0, getHeight(), new Color(26, 188, 156));
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        setContentPane(contentPane);

        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Create header with gradient background
        JPanel headerPanel = createHeaderPanel();

        // Create main dashboard panel
        JPanel mainPanel = createMainPanel();
        add(mainPanel, BorderLayout.CENTER);

        // Create footer with logout
        JPanel footerPanel = createFooterPanel();
        add(headerPanel, BorderLayout.NORTH);

        add(footerPanel, BorderLayout.SOUTH);
    }

    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel();
        
        headerPanel.setPreferredSize(new Dimension(900, 120));

        // Logo panel
        JPanel logoPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 10));
        logoPanel.setOpaque(false);

        logoLabel = new JLabel();
        loadLogo();
        logoPanel.add(logoLabel);

        // Title panel
        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setOpaque(false);

        JLabel titleLabel = new JLabel("Student Information System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Administrator Dashboard");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        subtitleLabel.setForeground(new Color(240, 240, 240));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        titlePanel.add(Box.createVerticalStrut(20));
        titlePanel.add(titleLabel);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(subtitleLabel);

        headerPanel.setBackground(new Color(52, 152, 219));
        headerPanel.add(logoPanel, BorderLayout.WEST);
        headerPanel.add(titlePanel, BorderLayout.CENTER);

        return headerPanel;
    }

    private JPanel createMainPanel() {
        JPanel mainPanel = new JPanel();
        mainPanel.setOpaque(false);
        mainPanel.setLayout(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);

        // First row of buttons
        gbc.gridx = 0;
        gbc.gridy = 0;
        Icon eyeIcon = loadScaledIcon("C:\\Users\\Zhafkiel\\Documents\\Java1\\photo\\search.png", 36, 36);
        if (eyeIcon != null) {
            mainPanel.add(createDashboardButton("See Information", eyeIcon, new Color(52, 152, 219), this::showInformation), gbc);
        } else {
            mainPanel.add(createDashboardButton("See Information", "👁", new Color(52, 152, 219), this::showInformation), gbc);
        }

        gbc.gridx = 1;
        gbc.gridy = 0;
        Icon addIcon = loadScaledIcon("C:\\Users\\Zhafkiel\\Documents\\Java1\\photo\\student.png", 36, 36);
        if (addIcon != null) {
            mainPanel.add(createDashboardButton("Add Student", addIcon, new Color(52, 152, 219), this::addStudent), gbc);
        } else {
            mainPanel.add(createDashboardButton("Add Student", "➕", new Color(52, 152, 219), this::addStudent), gbc);
        }

        gbc.gridx = 2;
        gbc.gridy = 0;
        Icon updateIcon = loadScaledIcon("C:\\Users\\Zhafkiel\\Documents\\Java1\\photo\\update.png", 36, 36);
        if (updateIcon != null) {
            mainPanel.add(createDashboardButton("Update Info", updateIcon, new Color(52, 152, 219), this::updateInfo), gbc);
        } else {
            mainPanel.add(createDashboardButton("Update Info", "✅", new Color(52, 152, 219), this::updateInfo), gbc);
        }

        gbc.gridx = 3;
        gbc.gridy = 0;
        Icon deleteIcon = loadScaledIcon("C:\\Users\\Zhafkiel\\Documents\\Java1\\photo\\delete.png", 36, 36);
        if (deleteIcon != null) {
            mainPanel.add(createDashboardButton("Delete Info", deleteIcon, new Color(52, 152, 219), this::deleteInfo), gbc);
        } else {
            mainPanel.add(createDashboardButton("Delete Info", "❌", new Color(52, 152, 219), this::deleteInfo), gbc);
        }

        return mainPanel;
    }

    private JPanel createFooterPanel() {
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 10));
        footerPanel.setOpaque(false);

        JButton logoutBtn;
        Icon logoutIcon = loadScaledIcon("C:\\Users\\Zhafkiel\\Documents\\Java1\\photo\\log out.png", 20, 20);
        if (logoutIcon != null) {
            logoutBtn = new JButton("Log Out", logoutIcon);
        } else {
            logoutBtn = new JButton("🚪 Log Out");
        }
        logoutBtn.setFont(new Font("Arial", Font.BOLD, 14));
        logoutBtn.setBackground(new Color(231, 76, 60));
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setFocusPainted(false);
        logoutBtn.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        logoutBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        logoutBtn.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to log out?",
                    "Logout Confirmation",
                    JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION) {
                new LoginForm().setVisible(true);
                dispose();
            }
        });

        footerPanel.add(logoutBtn);
        return footerPanel;
    }

    private JPanel createDashboardButton(String text, String icon, Color bgColor, Runnable action) {
        JPanel buttonPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(getBackground());
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
            }
        };

        buttonPanel.setLayout(new BorderLayout());
        buttonPanel.setBackground(bgColor);
        buttonPanel.setPreferredSize(new Dimension(180, 120));
        buttonPanel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel iconLabel = new JLabel(icon, SwingConstants.CENTER);
        iconLabel.setFont(new Font("Arial", Font.BOLD, 36));
        iconLabel.setForeground(Color.WHITE);

        JLabel textLabel = new JLabel(text, SwingConstants.CENTER);
        textLabel.setFont(new Font("Arial", Font.BOLD, 14));
        textLabel.setForeground(Color.WHITE);

        buttonPanel.add(iconLabel, BorderLayout.CENTER);
        buttonPanel.add(textLabel, BorderLayout.SOUTH);

        buttonPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                buttonPanel.setBackground(bgColor.darker());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                buttonPanel.setBackground(bgColor);
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                action.run();
            }
        });

        return buttonPanel;
    }

    private Icon loadScaledIcon(String path, int w, int h) {
        File f = new File(path);
        if (!f.exists()) return null;
        ImageIcon original = new ImageIcon(path);
        Image img = original.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
        return new ImageIcon(img);
    }

    private JPanel createDashboardButton(String text, Icon icon, Color bgColor, Runnable action) {
        JPanel buttonPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(getBackground());
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
            }
        };

        buttonPanel.setLayout(new BorderLayout());
        buttonPanel.setBackground(bgColor);
        buttonPanel.setPreferredSize(new Dimension(180, 120));
        buttonPanel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel iconLabel = new JLabel(icon, SwingConstants.CENTER);

        JLabel textLabel = new JLabel(text, SwingConstants.CENTER);
        textLabel.setFont(new Font("Arial", Font.BOLD, 14));
        textLabel.setForeground(Color.WHITE);

        buttonPanel.add(iconLabel, BorderLayout.CENTER);
        buttonPanel.add(textLabel, BorderLayout.SOUTH);

        buttonPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                buttonPanel.setBackground(bgColor.darker());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                buttonPanel.setBackground(bgColor);
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                action.run();
            }
        });

        return buttonPanel;
    }

    private void loadLogo() {
        try {
            File logoFile = new File(LOGO_PATH);
            if (logoFile.exists()) {
                ImageIcon originalIcon = new ImageIcon(LOGO_PATH);
                Image scaledImage = originalIcon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
                ImageIcon scaledIcon = new ImageIcon(scaledImage);
                logoLabel.setIcon(scaledIcon);
                logoLabel.setText("");
            } else {
                logoLabel.setText("AICS");
                logoLabel.setFont(new Font("Arial", Font.BOLD, 16));
                logoLabel.setForeground(Color.WHITE);
                logoLabel.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(Color.WHITE, 2),
                        BorderFactory.createEmptyBorder(10, 15, 10, 15)
                ));
                logoLabel.setHorizontalAlignment(SwingConstants.CENTER);
                logoLabel.setVerticalAlignment(SwingConstants.CENTER);
                logoLabel.setPreferredSize(new Dimension(80, 80));
            }
        } catch (Exception e) {
            logoLabel.setText("LOGO");
            logoLabel.setFont(new Font("Arial", Font.BOLD, 12));
            logoLabel.setForeground(Color.WHITE);
            logoLabel.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1));
            logoLabel.setPreferredSize(new Dimension(80, 80));
            logoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        }
    }

    // Dashboard button actions
private void showInformation() {
    StudentList listWindow = new StudentList();
    listWindow.setVisible(true);
}


    private void addStudent() {
        StudentProfile profile = new StudentProfile();
        profile.setTitle("Add New Student");
        profile.setVisible(true);
    }

    private void updateInfo() {
        showStudentSelectionDialog("Update Student Information", (studentId) -> {
            StudentProfile profile = new StudentProfile();
            profile.setTitle("Update Student - ID: " + studentId);
            profile.setVisible(true);
        });
    }

    private void deleteInfo() {
        showStudentSelectionDialog("Delete Student", (studentId) -> {
            int choice = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to delete student with ID: " + studentId + "?",
                    "Confirm Deletion",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);

            if (choice == JOptionPane.YES_OPTION) {
                if (deleteStudentFromFile(studentId)) {
                    JOptionPane.showMessageDialog(this,
                            "Student with ID " + studentId + " has been deleted successfully.",
                            "Deletion Successful",
                            JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Failed to delete student with ID " + studentId + ".",
                            "Deletion Failed",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    private void showStudentSelectionDialog(String title, StudentSelectionCallback callback) {
        List<String> students = getStudentList();

        if (students.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "No students found in the database.",
                    "No Students",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String[] studentArray = students.toArray(new String[0]);
        String selectedStudent = (String) JOptionPane.showInputDialog(this,
                "Select a student:",
                title,
                JOptionPane.QUESTION_MESSAGE,
                null,
                studentArray,
                studentArray[0]);

        if (selectedStudent != null) {
            String studentId = selectedStudent.split(" - ")[0];
            callback.onStudentSelected(studentId);
        }
    }

    private List<String> getStudentList() {
        List<String> students = new ArrayList<>();
        String dbFile = System.getProperty("user.home") + File.separator + "student_db.txt";
        File file = new File(dbFile);

        if (!file.exists()) return students;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",", -1);
                if (data.length >= 4) {
                    String displayText = data[0] + " - " + data[1] + " " + data[3];
                    students.add(displayText);
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error reading student database: " + e.getMessage());
        }

        return students;
    }

    private boolean deleteStudentFromFile(String studentId) {
        String dbFile = System.getProperty("user.home") + File.separator + "student_db.txt";
        File file = new File(dbFile);

        if (!file.exists()) return false;

        List<String> lines = new ArrayList<>();
        boolean found = false;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",", -1);
                if (data.length > 0 && !data[0].equals(studentId)) {
                    lines.add(line);
                } else if (data.length > 0 && data[0].equals(studentId)) {
                    found = true;
                }
            }
        } catch (IOException e) {
            return false;
        }

        if (!found) return false;

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            for (String line : lines) {
                bw.write(line);
                bw.newLine();
            }
        } catch (IOException e) {
            return false;
        }

        return true;
    }

    private interface StudentSelectionCallback {
        void onStudentSelected(String studentId);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Dashboard().setVisible(true));
    }
}
