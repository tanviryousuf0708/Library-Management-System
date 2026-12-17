import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

import java.awt.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class LibraryGUI extends JFrame {

    private final Library library;

    // =========================
    // PAGE NAVIGATION
    // =========================

    private CardLayout cardLayout;
    private JPanel mainContainer;
    private JPanel homeView;
    private JPanel workspaceView;

    private CardLayout workspaceCardLayout;
    private JPanel workspaceControlPanel;

    // =========================
    // DISPLAY AREAS
    // =========================

    private JTextArea displayArea;
    private JTextArea receiptArea;

    // =========================
    // BOOK FIELDS
    // =========================

    private JTextField bookIdField;
    private JTextField titleField;
    private JTextField authorField;

    // =========================
    // STUDENT FIELDS
    // =========================

    private JTextField stdIdField;
    private JTextField stdNameField;
    private JTextField stdEmailField;

    // =========================
    // ISSUE FIELDS
    // =========================

    private JTextField issueBookIdField;
    private JTextField issueStdIdField;

    // =========================
    // REMINDER BUTTON
    // =========================

    private JButton reminderBtn;

    // =========================
    // COLORS
    // =========================

    private static final Color BG_DARK =
            new Color(33, 37, 41);

    private final Color PANEL_BG =
            new Color(44, 48, 54);

    private final Color ACCENT_BLUE =
            new Color(13, 110, 253);

    private final Color ACCENT_GREEN =
            new Color(25, 135, 84);

    private final Color ACCENT_RED =
            new Color(220, 53, 69);

    private final Color TEXT_LIGHT =
            new Color(248, 249, 250);

    private final Color FIELD_BG =
            new Color(52, 58, 64);

    // =========================
    // CONSTRUCTOR
    // =========================

    public LibraryGUI() {

        library = new Library();

        setTitle("Library Management System");

        setSize(800, 600);

        setMinimumSize(
                new Dimension(700, 550)
        );

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setLocationRelativeTo(null);

        cardLayout = new CardLayout();

        mainContainer =
                new JPanel(cardLayout);

        mainContainer.setBackground(
                BG_DARK
        );

        createHomeView();

        createWorkSpaceView();

        mainContainer.add(
                homeView,
                "Home"
        );

        mainContainer.add(
                workspaceView,
                "Workspace"
        );

        add(mainContainer);

        cardLayout.show(
                mainContainer,
                "Home"
        );

        setVisible(true);
    }

    // =========================
    // BACKGROUND PANEL
    // =========================

    private static class BackgroundPanel
            extends JPanel {

        public BackgroundPanel(
                LayoutManager layout) {

            super(layout);

            setBackground(BG_DARK);

            setOpaque(true);
        }

        @Override
        protected void paintComponent(
                Graphics g) {

            super.paintComponent(g);

            g.setColor(BG_DARK);

            g.fillRect(
                    0,
                    0,
                    getWidth(),
                    getHeight()
            );
        }
    }

    // =========================
    // HOME VIEW
    // =========================

    private void createHomeView() {

        homeView =
                new BackgroundPanel(
                        new BorderLayout(20, 20)
                );

        homeView.setBorder(
                new EmptyBorder(
                        40,
                        40,
                        40,
                        40
                )
        );

        JLabel title =
                new JLabel(
                        "Library Management System",
                        SwingConstants.CENTER
                );

        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        30
                )
        );

        title.setForeground(
                TEXT_LIGHT
        );

        JLabel subtitle =
                new JLabel(
                        "Manage Books, Students and Issue records",
                        SwingConstants.CENTER
                );

        subtitle.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        subtitle.setForeground(
                new Color(173, 181, 189)
        );

        JPanel headerPanel =
                new JPanel(
                        new GridLayout(2, 1, 5, 5)
                );

        headerPanel.setOpaque(false);

        headerPanel.add(title);

        headerPanel.add(subtitle);

        homeView.add(
                headerPanel,
                BorderLayout.NORTH
        );

        JPanel menuGrid =
                new JPanel(
                        new GridLayout(
                                1,
                                3,
                                10,
                                10
                        )
                );

        menuGrid.setOpaque(false);

        JButton bookMenuBtn =
                createMenuCard(
                        "Book Management",
                        "Add, remove, search, and view all books",
                        ACCENT_BLUE
                );

        JButton studentMenuBtn =
                createMenuCard(
                        "Student Management",
                        "Register and display student profiles",
                        ACCENT_GREEN
                );

        JButton issueMenuBtn =
                createMenuCard(
                        "Issue / Return",
                        "Issue books to students or process returns",
                        new Color(
                                108,
                                117,
                                125
                        )
                );

        bookMenuBtn.addActionListener(
                e -> navigateToSection("Book")
        );

        studentMenuBtn.addActionListener(
                e -> navigateToSection("Student")
        );

        issueMenuBtn.addActionListener(
                e -> navigateToSection("Issue")
        );

        menuGrid.add(bookMenuBtn);

        menuGrid.add(studentMenuBtn);

        menuGrid.add(issueMenuBtn);

        homeView.add(
                menuGrid,
                BorderLayout.CENTER
        );
    }

    // =========================
    // MENU CARD
    // =========================

    private JButton createMenuCard(
            String title,
            String description,
            Color accentColor) {

        JButton card =
                new JButton();

        card.setLayout(
                new BorderLayout(
                        15,
                        15
                )
        );

        card.setBackground(
                PANEL_BG
        );

        card.setFocusPainted(false);

        card.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                accentColor,
                                3,
                                true
                        ),
                        new EmptyBorder(
                                25,
                                20,
                                25,
                                20
                        )
                )
        );

        JLabel titleLabel =
                new JLabel(
                        "<html><body style='text-align: center;'>"
                                + title
                                + "</body></html>",
                        SwingConstants.CENTER
                );

        titleLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        24
                )
        );

        titleLabel.setForeground(
                TEXT_LIGHT
        );

        JLabel descLabel =
                new JLabel(
                        "<html><body style='text-align: center; "
                                + "color: #ADB5BD;'>"
                                + description
                                + "</body></html>",
                        SwingConstants.CENTER
                );

        descLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        12
                )
        );

        card.add(
                titleLabel,
                BorderLayout.CENTER
        );

        card.add(
                descLabel,
                BorderLayout.SOUTH
        );

        return card;
    }

    // =========================
    // WORKSPACE
    // =========================

    private void createWorkSpaceView() {

        workspaceView =
                new JPanel(
                        new BorderLayout(
                                15,
                                15
                        )
                );

        workspaceView.setBackground(
                BG_DARK
        );

        workspaceView.setBorder(
                new EmptyBorder(
                        15,
                        15,
                        15,
                        15
                )
        );

        JPanel topBar =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.LEFT,
                                0,
                                0
                        )
                );

        topBar.setOpaque(false);

        JButton backBtn =
                createStyledButton(
                        "BACK",
                        ACCENT_RED
                );

        backBtn.setPreferredSize(
                new Dimension(
                        100,
                        25
                )
        );

        backBtn.addActionListener(
                e -> cardLayout.show(
                        mainContainer,
                        "Home"
                )
        );

        topBar.add(backBtn);

        workspaceView.add(
                topBar,
                BorderLayout.NORTH
        );

        JPanel centerPanel =
                new JPanel(
                        new BorderLayout(
                                15,
                                15
                        )
                );

        centerPanel.setOpaque(false);

        workspaceCardLayout =
                new CardLayout();

        workspaceControlPanel =
                new JPanel(
                        workspaceCardLayout
                );

        workspaceControlPanel.setOpaque(false);

        workspaceControlPanel.setPreferredSize(
                new Dimension(
                        360,
                        0
                )
        );

        workspaceControlPanel.add(
                buildBookSection(),
                "Book"
        );

        workspaceControlPanel.add(
                buildStudentSection(),
                "Student"
        );

        workspaceControlPanel.add(
                buildIssueSection(),
                "Issue"
        );

        centerPanel.add(
                workspaceControlPanel,
                BorderLayout.WEST
        );

        displayArea =
                new JTextArea();

        displayArea.setFont(
                new Font(
                        "Consolas",
                        Font.PLAIN,
                        14
                )
        );

        displayArea.setBackground(
                PANEL_BG
        );

        displayArea.setForeground(
                TEXT_LIGHT
        );

        displayArea.setCaretColor(
                TEXT_LIGHT
        );

        displayArea.setEditable(false);

        displayArea.setMargin(
                new Insets(
                        15,
                        15,
                        15,
                        15
                )
        );

        JScrollPane scrollPane =
                new JScrollPane(
                        displayArea
                );

        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        new Color(
                                60,
                                64,
                                68
                        ),
                        1
                )
        );

        centerPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );

        workspaceView.add(
                centerPanel,
                BorderLayout.CENTER
        );
    }

    // =========================
    // BOOK SECTION
    // =========================

    private JPanel buildBookSection() {

        JPanel panel =
                createCardPanel(
                        "BOOK MANAGEMENT"
                );

        panel.setLayout(
                new GridBagLayout()
        );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(
                        5,
                        5,
                        5,
                        5
                );

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        bookIdField =
                createStyledTextField();

        titleField =
                createStyledTextField();

        authorField =
                createStyledTextField();

        JButton addBtn =
                createStyledButton(
                        "Add Book",
                        ACCENT_GREEN
                );

        JButton removeBtn =
                createStyledButton(
                        "Remove Book",
                        ACCENT_RED
                );

        JButton showAllBtn =
                createStyledButton(
                        "Show All Books",
                        PANEL_BG
                );

        JButton searchBtn =
                createStyledButton(
                        "Search Book",
                        PANEL_BG
                );

        addBtn.addActionListener(
                e -> addBook()
        );

        removeBtn.addActionListener(
                e -> removeBook()
        );

        showAllBtn.addActionListener(
                e -> showBooks()
        );

        searchBtn.addActionListener(
                e -> searchBook()
        );

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;

        panel.add(
                createLabel("Book ID:"),
                gbc
        );

        gbc.gridx = 1;
        gbc.weightx = 1.0;

        panel.add(
                bookIdField,
                gbc
        );

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;

        panel.add(
                createLabel("Title:"),
                gbc
        );

        gbc.gridx = 1;
        gbc.weightx = 1.0;

        panel.add(
                titleField,
                gbc
        );

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;

        panel.add(
                createLabel("Author:"),
                gbc
        );

        gbc.gridx = 1;
        gbc.weightx = 1.0;

        panel.add(
                authorField,
                gbc
        );

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 1.0;

        panel.add(
                addBtn,
                gbc
        );

        gbc.gridx = 1;
        gbc.weightx = 1.0;

        panel.add(
                removeBtn,
                gbc
        );

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;

        panel.add(
                showAllBtn,
                gbc
        );

        gbc.gridy = 5;

        panel.add(
                searchBtn,
                gbc
        );

        return panel;
    }

    // =========================
    // STUDENT SECTION
    // =========================

    private JPanel buildStudentSection() {

        JPanel panel =
                createCardPanel(
                        "STUDENT MANAGEMENT"
                );

        panel.setLayout(
                new GridBagLayout()
        );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(
                        5,
                        5,
                        5,
                        5
                );

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        gbc.weightx = 1.0;

        stdIdField =
                createStyledTextField();

        stdNameField =
                createStyledTextField();

        stdEmailField =
                createStyledTextField();

        Dimension fieldSize =
                new Dimension(
                        250,
                        40
                );

        stdIdField.setPreferredSize(
                fieldSize
        );

        stdNameField.setPreferredSize(
                fieldSize
        );

        stdEmailField.setPreferredSize(
                fieldSize
        );

        JButton addStdBtn =
                createStyledButton(
                        "Register",
                        ACCENT_GREEN
                );

        JButton showStdBtn =
                createStyledButton(
                        "Show All Students",
                        PANEL_BG
                );

        addStdBtn.addActionListener(
                e -> addStd()
        );

        showStdBtn.addActionListener(
                e -> showStd()
        );

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.weightx = 0;

        panel.add(
                createLabel("Student ID:"),
                gbc
        );

        gbc.gridx = 1;
        gbc.weightx = 1.0;

        panel.add(
                stdIdField,
                gbc
        );

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;

        panel.add(
                createLabel("Student Name:"),
                gbc
        );

        gbc.gridx = 1;
        gbc.weightx = 1.0;

        panel.add(
                stdNameField,
                gbc
        );

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;

        panel.add(
                createLabel("Email:"),
                gbc
        );

        gbc.gridx = 1;
        gbc.weightx = 1.0;

        panel.add(
                stdEmailField,
                gbc
        );

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;

        panel.add(
                addStdBtn,
                gbc
        );

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;

        panel.add(
                showStdBtn,
                gbc
        );

        return panel;
    }

    // =========================
    // ISSUE / RETURN SECTION
    // =========================

    private JPanel buildIssueSection() {

        JPanel mainPanel =
                createCardPanel(
                        "ISSUE / RETURN"
                );

        mainPanel.setLayout(
                new GridLayout(
                        2,
                        1,
                        0,
                        10
                )
        );

        JPanel formPanel =
                new JPanel(
                        new GridBagLayout()
                );

        formPanel.setOpaque(false);

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(
                        5,
                        5,
                        5,
                        5
                );

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        issueBookIdField =
                createStyledTextField();

        issueStdIdField =
                createStyledTextField();

        JButton issueBtn =
                createStyledButton(
                        "Issue Book",
                        ACCENT_BLUE
                );

        JButton returnBtn =
                createStyledButton(
                        "Return Book",
                        new Color(
                                108,
                                117,
                                125
                        )
                );

        JButton showDueBtn =
                createStyledButton(
                        "Show Due",
                        ACCENT_GREEN
                );

        reminderBtn =
                createStyledButton(
                        "Due Reminders (0)",
                        ACCENT_BLUE
                );

        issueBtn.addActionListener(
                e -> issueBook()
        );

        returnBtn.addActionListener(
                e -> returnBook()
        );

        showDueBtn.addActionListener(
                e -> showDueBooks()
        );

        reminderBtn.addActionListener(
                e -> sendDueReminders()
        );

        // Book ID

        gbc.gridx = 0;
        gbc.gridy = 0;

        formPanel.add(
                createLabel("Book ID:"),
                gbc
        );

        gbc.gridx = 1;

        formPanel.add(
                issueBookIdField,
                gbc
        );

        // Student ID

        gbc.gridx = 0;
        gbc.gridy = 1;

        formPanel.add(
                createLabel("Student ID:"),
                gbc
        );

        gbc.gridx = 1;

        formPanel.add(
                issueStdIdField,
                gbc
        );

        // Issue / Return

        gbc.gridx = 0;
        gbc.gridy = 2;

        formPanel.add(
                issueBtn,
                gbc
        );

        gbc.gridx = 1;

        formPanel.add(
                returnBtn,
                gbc
        );

        // Show Due

        gbc.gridx = 0;
        gbc.gridy = 3;

        formPanel.add(
                showDueBtn,
                gbc
        );

        // Reminder

        gbc.gridx = 1;

        formPanel.add(
                reminderBtn,
                gbc
        );

        // Receipt

        JPanel summaryPanel =
                new JPanel(
                        new BorderLayout(
                                5,
                                5
                        )
                );

        summaryPanel.setOpaque(false);

        TitledBorder border =
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(
                                new Color(
                                        70,
                                        75,
                                        80
                                ),
                                1
                        ),
                        "Recent Issue Receipt"
                );

        border.setTitleFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        11
                )
        );

        border.setTitleColor(
                new Color(
                        173,
                        181,
                        189
                )
        );

        summaryPanel.setBorder(border);

        receiptArea =
                new JTextArea();

        receiptArea.setFont(
                new Font(
                        "Consolas",
                        Font.PLAIN,
                        12
                )
        );

        receiptArea.setBackground(
                FIELD_BG
        );

        receiptArea.setForeground(
                TEXT_LIGHT
        );

        receiptArea.setEditable(false);

        receiptArea.setText(
                "\n  No recent issues yet."
        );

        JScrollPane scroll =
                new JScrollPane(
                        receiptArea
                );

        scroll.setBorder(
                BorderFactory.createEmptyBorder()
        );

        summaryPanel.add(
                scroll,
                BorderLayout.CENTER
        );

        mainPanel.add(formPanel);

        mainPanel.add(summaryPanel);

        updateReminderButton();

        return mainPanel;
    }

    // =========================
    // NAVIGATION
    // =========================

    private void navigateToSection(
            String sectionKey) {

        workspaceCardLayout.show(
                workspaceControlPanel,
                sectionKey
        );

        cardLayout.show(
                mainContainer,
                "Workspace"
        );

        if (sectionKey.equals("Book")) {

            showBooks();

        } else if (sectionKey.equals("Student")) {

            showStd();

        } else if (sectionKey.equals("Issue")) {

            showBooks();

            updateReminderButton();
        }
    }

    // =========================
    // CARD PANEL
    // =========================

    private JPanel createCardPanel(
            String title) {

        JPanel panel =
                new JPanel();

        panel.setBackground(
                PANEL_BG
        );

        TitledBorder border =
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(
                                new Color(
                                        70,
                                        75,
                                        80
                                ),
                                1
                        ),
                        title
                );

        border.setTitleFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        border.setTitleColor(
                new Color(
                        173,
                        181,
                        189
                )
        );

        panel.setBorder(
                BorderFactory.createCompoundBorder(
                        border,
                        new EmptyBorder(
                                10,
                                12,
                                10,
                                12
                        )
                )
        );

        return panel;
    }

    // =========================
    // LABEL
    // =========================

    private JLabel createLabel(
            String text) {

        JLabel label =
                new JLabel(text);

        label.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );

        label.setForeground(
                TEXT_LIGHT
        );

        return label;
    }

    // =========================
    // TEXT FIELD
    // =========================

    private JTextField createStyledTextField() {

        JTextField field =
                new JTextField();

        field.setBackground(
                FIELD_BG
        );

        field.setForeground(
                TEXT_LIGHT
        );

        field.setCaretColor(
                TEXT_LIGHT
        );

        field.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );

        field.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(
                                        80,
                                        85,
                                        90
                                ),
                                1
                        ),
                        new EmptyBorder(
                                5,
                                6,
                                5,
                                6
                        )
                )
        );

        return field;
    }

    // =========================
    // BUTTON
    // =========================

    private JButton createStyledButton(
            String text,
            Color bg) {

        JButton button =
                new JButton(text);

        button.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        12
                )
        );

        button.setBackground(bg);

        button.setForeground(
                TEXT_LIGHT
        );

        button.setFocusPainted(false);

        button.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        button.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                bg.brighter(),
                                1
                        ),
                        new EmptyBorder(
                                8,
                                12,
                                8,
                                12
                        )
                )
        );

        return button;
    }

    // =========================
    // ADD BOOK
    // =========================

    private void addBook() {

        try {

            int id =
                    Integer.parseInt(
                            bookIdField
                                    .getText()
                                    .trim()
                    );

            String title =
                    titleField
                            .getText()
                            .trim();

            String author =
                    authorField
                            .getText()
                            .trim();

            if (title.isEmpty()
                    || author.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter all book info!"
                );

                return;
            }

            if (library.searchBook(id) != null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Book ID already exists!"
                );

                return;
            }

            Book book =
                    new Book(
                            id,
                            title,
                            author
                    );

            library.addBook(book);

            JOptionPane.showMessageDialog(
                    this,
                    "Book added successfully!"
            );

            clearBookFields();

            showBooks();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Book ID must be a number!"
            );
        }
    }

    // =========================
    // CLEAR BOOK FIELDS
    // =========================

    private void clearBookFields() {

        bookIdField.setText("");

        titleField.setText("");

        authorField.setText("");
    }

    // =========================
    // REMOVE BOOK
    // =========================

    private void removeBook() {

        try {

            int id =
                    Integer.parseInt(
                            bookIdField
                                    .getText()
                                    .trim()
                    );

            Book book =
                    library.searchBook(id);

            if (book == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Book not found!"
                );

                return;
            }

            if (book.isIssued()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Issued book cannot be removed!"
                );

                return;
            }

            library.removeBook(id);

            JOptionPane.showMessageDialog(
                    this,
                    "Book removed successfully!"
            );

            showBooks();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Enter a valid Book ID!"
            );
        }
    }

    // =========================
    // ADD STUDENT
    // =========================

    private void addStd() {

        try {

            int id =
                    Integer.parseInt(
                            stdIdField
                                    .getText()
                                    .trim()
                    );

            String name =
                    stdNameField
                            .getText()
                            .trim();

            String email =
                    stdEmailField
                            .getText()
                            .trim();

            if (name.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Enter student name!"
                );

                return;
            }

            if (email.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Enter student email!"
                );

                return;
            }

            if (!email.contains("@")
                    || !email.contains(".")) {

                JOptionPane.showMessageDialog(
                        this,
                        "Enter a valid email address!"
                );

                return;
            }

            if (library.searchStudent(id) != null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Student ID already exists!"
                );

                return;
            }

            Student student =
                    new Student(
                            id,
                            name,
                            email
                    );

            library.addStudent(student);

            JOptionPane.showMessageDialog(
                    this,
                    "Student registered successfully!"
            );

            stdIdField.setText("");

            stdNameField.setText("");

            stdEmailField.setText("");

            showStd();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Student ID must be a number!"
            );
        }
    }

    // =========================
    // ISSUE BOOK
    // =========================

    private void issueBook() {

        try {

            int bookId =
                    Integer.parseInt(
                            issueBookIdField
                                    .getText()
                                    .trim()
                    );

            int studentId =
                    Integer.parseInt(
                            issueStdIdField
                                    .getText()
                                    .trim()
                    );

            String result =
                    library.issueBook(
                            bookId,
                            studentId
                    );

            if (result.startsWith("SUCCESS|")) {

                String[] parts =
                        result.split("\\|");

                String bId =
                        parts[1];

                String bTitle =
                        parts[2];

                String sId =
                        parts[3];

                String sName =
                        parts[4];

                String issueDate =
                        parts[5];

                String dueDate =
                        parts[6];

                StringBuilder sb =
                        new StringBuilder();

                sb.append(
                        "==============================\n"
                );

                sb.append(
                        "       BOOK ISSUED RECEIPT     \n"
                );

                sb.append(
                        "==============================\n"
                );

                sb.append(
                        " Book ID    : "
                ).append(bId).append("\n");

                sb.append(
                        " Title      : "
                ).append(bTitle).append("\n");

                sb.append(
                        " Student ID : "
                ).append(sId).append("\n");

                sb.append(
                        " Student    : "
                ).append(sName).append("\n");

                sb.append(
                        " Issue Date : "
                ).append(issueDate).append("\n");

                sb.append(
                        " Due Date   : "
                ).append(dueDate).append("\n");

                sb.append(
                        " Period     : 14 Days\n"
                );

                sb.append(
                        "=============================="
                );

                receiptArea.setText(
                        sb.toString()
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Book issued successfully!\n"
                                + "Return by: "
                                + dueDate
                );

                issueBookIdField.setText("");

                issueStdIdField.setText("");

                showBooks();

                updateReminderButton();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        result
                );
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter valid numerical IDs!"
            );
        }
    }

    // =========================
    // RETURN BOOK
    // =========================

    private void returnBook() {

        try {

            int bookId =
                    Integer.parseInt(
                            issueBookIdField
                                    .getText()
                                    .trim()
                    );

            String message =
                    library.returnBook(
                            bookId
                    );

            JOptionPane.showMessageDialog(
                    this,
                    message
            );

            showBooks();

            updateReminderButton();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Enter a valid Book ID!"
            );
        }
    }

    // =========================
    // SHOW BOOKS
    // =========================

    private void showBooks() {

        displayArea.setText("");

        displayArea.append(
                "============================================================\n"
        );

        displayArea.append(
                "                        BOOK LIST                           \n"
        );

        displayArea.append(
                "============================================================\n"
        );

        displayArea.append(
                String.format(
                        "%-8s %-25s %-20s %-12s\n",
                        "ID",
                        "TITLE",
                        "AUTHOR",
                        "STATUS"
                )
        );

        displayArea.append(
                "------------------------------------------------------------\n"
        );

        for (Book book :
                library.getBooks()) {

            displayArea.append(
                    String.format(
                            "%-8d %-25s %-20s %-12s\n",
                            book.getId(),
                            book.getTitle(),
                            book.getAuthor(),
                            book.isIssued()
                                    ? "Issued"
                                    : "Available"
                    )
            );
        }
    }

    // =========================
    // SHOW STUDENTS
    // =========================

    private void showStd() {

        displayArea.setText("");

        displayArea.append(
                "============================================================\n"
        );

        displayArea.append(
                "                     STUDENT LIST                           \n"
        );

        displayArea.append(
                "============================================================\n"
        );

        displayArea.append(
                String.format(
                        "%-10s %-25s %-35s\n",
                        "ID",
                        "NAME",
                        "EMAIL"
                )
        );

        displayArea.append(
                "------------------------------------------------------------\n"
        );

        for (Student student :
                library.getStudents()) {

            displayArea.append(
                    String.format(
                            "%-10d %-25s %-35s\n",
                            student.getId(),
                            student.getName(),
                            student.getEmail()
                    )
            );
        }
    }

    // =========================
    // SHOW DUE BOOKS
    // =========================

    private void showDueBooks() {

        ArrayList<Transaction> records =
                library.getActiveIssues();

        displayArea.setText("");

        displayArea.append(
                "==========================================================================\n"
        );

        displayArea.append(
                "                         ISSUED / DUE BOOKS                              \n"
        );

        displayArea.append(
                "==========================================================================\n"
        );

        displayArea.append(
                String.format(
                        "%-8s %-22s %-10s %-15s %-15s %-15s\n",
                        "BOOK ID",
                        "BOOK",
                        "STUDENT",
                        "ISSUE DATE",
                        "DUE DATE",
                        "STATUS"
                )
        );

        displayArea.append(
                "--------------------------------------------------------------------------\n"
        );

        if (records.isEmpty()) {

            displayArea.append(
                    "\nNo books are currently issued."
            );

            return;
        }

        for (Transaction record :
                records) {

            String status;

            if (record.isOverdue()) {

                status = "OVERDUE";

            } else {

                long days =
                        record.getDaysLeft();

                status =
                        days + " days left";
            }

            displayArea.append(
                    String.format(
                            "%-8d %-22s %-10d %-15s %-15s %-15s\n",

                            record.getBook().getId(),

                            record.getBook().getTitle(),

                            record.getStudent().getId(),

                            record.getIssueDate(),

                            record.getDueDate(),

                            status
                    )
            );
        }
    }

    // =========================================================
    // UPDATE REMINDER BUTTON
    // COUNTS OVERDUE BOOKS
    // =========================================================

    private void updateReminderButton() {

        if (reminderBtn == null) {
            return;
        }

        ArrayList<Transaction> records =
                library.getActiveIssues();

        int count = 0;

        LocalDate today =
                LocalDate.now();

        for (Transaction record :
                records) {

            LocalDate dueDate =
                    record.getDueDate();

            long daysLeft =
                    ChronoUnit.DAYS.between(
                            today,
                            dueDate
                    );

            // Count overdue books
            if (daysLeft < 0) {
                count++;
            }
        }

        reminderBtn.setText(
                "Due Reminders (" + count + ")"
        );
    }

    // =========================================================
    // SEND OVERDUE REMINDERS
    // =========================================================

    private void sendDueReminders() {

        try {

            int count =
                    OverdueReminderService
                            .sendOverdueReminders();

            updateReminderButton();

            if (count > 0) {

                JOptionPane.showMessageDialog(
                        this,
                        count
                                + " overdue reminder email(s) "
                                + "sent successfully!"
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "No overdue reminder emails were sent."
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error sending overdue reminders:\n"
                            + e.getMessage(),
                    "Email Error",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }

    // =========================
    // SEARCH BOOK
    // =========================

    private void searchBook() {

        String keyword =
                JOptionPane.showInputDialog(
                        this,
                        "Enter book title:"
                );

        if (keyword == null
                || keyword.trim().isEmpty()) {

            return;
        }

        var results =
                library.searchByTitle(
                        keyword
                );

        displayArea.setText("");

        displayArea.append(
                "=============================================\n"
        );

        displayArea.append(
                "               SEARCH RESULTS                \n"
        );

        displayArea.append(
                "=============================================\n\n"
        );

        if (results.isEmpty()) {

            displayArea.append(
                    "No books found matching! '"
                            + keyword
                            + "'."
            );

            return;
        }

        for (Book book :
                results) {

            displayArea.append(
                    book.toString()
                            + "\n"
            );
        }
    }

    // =========================
    // MAIN
    // =========================

    public static void main(
            String[] args) {

        SwingUtilities.invokeLater(
                LibraryGUI::new
        );
    }
}