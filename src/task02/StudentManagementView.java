/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package task02;

import java.awt.*;
import javax.swing.*;
import java.util.List;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.table.TableRowSorter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;

/**
 *
 * @author jesslyn teo - p2323064 & nyan lin htun p2329594
 */
public class StudentManagementView extends javax.swing.JFrame {

    // ----------------------------------------------
    // declaring attributes
    // ----------------------------------------------
    Student selectedStudent;
    MessagesView messagesView;
    StudentManagementController studentManagementController;

    /**
     * Creates new form ViewPanel
     */
    public StudentManagementView() {
        initComponents();

        // nyan's portion
        loadStudentsData();
        setupTable();
        setupSearchButton();
        setupAllStudentsButton();

        // jesslyn's portion 
        adminSearchByAdminNoRadioButton.setSelected(true);
        adminNoRadioButton.setSelected(true);
    }

    // ----------------------------------------------
    // setting the controller 
    // ----------------------------------------------
    public void setController(StudentManagementController studentManagementController, MessagesView messagesView) {
        this.studentManagementController = studentManagementController;
        this.messagesView = messagesView;
    }

    private void setupTable() {
        detailsTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        detailsTable.getTableHeader().setReorderingAllowed(false);
    }

    private void setupSearchButton() {
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performSearch();
            }
        });

        enterIdTextArea.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performSearch();
            }
        });
    }

    private void setupAllStudentsButton() {
        allStudents.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadStudentsData();
                displayAllStudents();
            }
        });
    }

    private void populateTable(List<String[]> students) {
        String[] columnNames = {"Class", "Admin No", "Name", "Module Code", "Module Name", "Credit Units", "Score"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);

        for (String[] studentData : students) {
            if (studentData.length < 4) {
                System.err.println("Invalid student data: " + String.join(";", studentData));
                continue;  // Skip this invalid entry
            }

            String classId = studentData[0];
            String adminNo = studentData[1];
            String name = studentData[2];
            int numModules;
            try {
                numModules = Integer.parseInt(studentData[3]);
            } catch (NumberFormatException e) {
                System.err.println("Invalid number of modules for student: " + adminNo);
                continue;  // Skip this invalid entry
            }

            if (numModules == 0) {
                // Add a row for the student with no modules
                model.addRow(new Object[]{
                    classId,
                    adminNo,
                    name,
                    "", // Module Code
                    "", // Module Name
                    "", // Credit Units
                    "" // Score
                });
            } else {
                for (int i = 0; i < numModules; i++) {
                    int baseIndex = 4 + (i * 4);
                    if (baseIndex + 3 >= studentData.length) {
                        System.err.println("Incomplete module data for student: " + adminNo);
                        break;  // Stop processing modules for this student
                    }

                    String moduleCode = studentData[baseIndex];
                    String moduleName = studentData[baseIndex + 1];
                    String creditUnits = studentData[baseIndex + 2];
                    String score = studentData[baseIndex + 3];

                    // Add a new row for each module
                    model.addRow(new Object[]{
                        (i == 0) ? classId : "", // Show classId only for the first module
                        (i == 0) ? adminNo : "", // Show adminNo only for the first module
                        (i == 0) ? name : "", // Show name only for the first module
                        moduleCode,
                        moduleName,
                        creditUnits,
                        score
                    });
                }
            }
        }

        detailsTable.setModel(model);

        // Set column widths
        int[] columnWidths = {100, 80, 150, 80, 150, 80, 80};
        for (int i = 0; i < columnWidths.length; i++) {
            detailsTable.getColumnModel().getColumn(i).setPreferredWidth(columnWidths[i]);
        }

        detailsTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(240, 240, 240));
                }
                return c;
            }
        });
    }

    private void displayAllStudents() {
        TableRowSorter<DefaultTableModel> sorter = (TableRowSorter<DefaultTableModel>) detailsTable.getRowSorter();
        if (sorter != null) {
            sorter.setRowFilter(null);
        }
        enterIdTextArea.setText("");
        ((DefaultTableModel) detailsTable.getModel()).fireTableDataChanged();
    }

    private void performSearch() {
        String searchTerm = enterIdTextArea.getText().trim().toLowerCase();
        DefaultTableModel model = (DefaultTableModel) detailsTable.getModel();
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
        detailsTable.setRowSorter(sorter);

        if (searchTerm.length() == 0) {
            sorter.setRowFilter(null);
        } else {
            RowFilter<DefaultTableModel, Object> rf;

            if (nameRadioButton.isSelected()) {
                // Search by name (case-insensitive)
                rf = RowFilter.regexFilter("(?i)" + searchTerm, 2); // Column index 2 is for Name
            } else if (adminNoRadioButton.isSelected()) {
                // Search by admin number (case-insensitive)
                rf = RowFilter.regexFilter("(?i)" + searchTerm, 1); // Column index 1 is for Admin No
            } else if (classIdRadioButton.isSelected()) {
                // Search by class ID (case-insensitive)
                rf = RowFilter.regexFilter("(?i)" + searchTerm, 0); // Column index 0 is for Class
            } else {
                // If no radio button is selected, search all columns
                rf = RowFilter.regexFilter("(?i)" + searchTerm);
            }

            sorter.setRowFilter(rf);

            if (detailsTable.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "No matching records found.", "Search Result", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }

    private void loadStudentsData() {
        List<String[]> students = FileHandler.loadStudentsData();
        populateTable(students);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        searchButtonGroup = new javax.swing.ButtonGroup();
        buttonGroup1 = new javax.swing.ButtonGroup();
        studentManagementMainPanel = new javax.swing.JPanel();
        studentManagementTabbed = new javax.swing.JTabbedPane();
        Search = new javax.swing.JPanel();
        jSplitPane3 = new javax.swing.JSplitPane();
        searchPanel = new javax.swing.JPanel();
        searchByLabel = new javax.swing.JLabel();
        adminNoRadioButton = new javax.swing.JRadioButton();
        nameRadioButton = new javax.swing.JRadioButton();
        classIdRadioButton = new javax.swing.JRadioButton();
        enterIdTextArea = new javax.swing.JTextField();
        searchButton = new javax.swing.JButton();
        allStudents = new javax.swing.JButton();
        detailsPanel = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        detailsTable = new javax.swing.JTable();
        adminPanel = new javax.swing.JPanel();
        adminPanelContents = new javax.swing.JPanel();
        adminContentsSplitPane = new javax.swing.JSplitPane();
        adminPanelSearchCategory = new javax.swing.JPanel();
        adminSearchByLabel = new javax.swing.JLabel();
        adminSearchByAdminNoRadioButton = new javax.swing.JRadioButton();
        adminSearchByNameRadioButton = new javax.swing.JRadioButton();
        adminInputTextField = new javax.swing.JTextField();
        adminSearchButton = new javax.swing.JButton();
        addModuleForStudentButton = new javax.swing.JButton();
        updateClassForStudentButton = new javax.swing.JButton();
        addNewStudentButton = new javax.swing.JButton();
        deleteStudentButton = new javax.swing.JButton();
        adminPanelDisplayCategory = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        studentManagementMainPanel.setBackground(new java.awt.Color(75, 156, 211));

        searchPanel.setBackground(new java.awt.Color(255, 255, 255));
        searchPanel.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(75, 156, 211), 1, true));
        searchPanel.setMinimumSize(new java.awt.Dimension(200, 150));
        searchPanel.setPreferredSize(new java.awt.Dimension(200, 350));
        searchPanel.setLayout(new java.awt.GridBagLayout());

        searchByLabel.setText("Search By:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.FIRST_LINE_START;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        searchPanel.add(searchByLabel, gridBagConstraints);

        searchButtonGroup.add(adminNoRadioButton);
        adminNoRadioButton.setText("Admin No");
        adminNoRadioButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                adminNoRadioButtonActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.LINE_START;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        searchPanel.add(adminNoRadioButton, gridBagConstraints);

        searchButtonGroup.add(nameRadioButton);
        nameRadioButton.setText("Name");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.LINE_START;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        searchPanel.add(nameRadioButton, gridBagConstraints);

        searchButtonGroup.add(classIdRadioButton);
        classIdRadioButton.setText("Class");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.LINE_START;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        searchPanel.add(classIdRadioButton, gridBagConstraints);

        enterIdTextArea.setPreferredSize(new java.awt.Dimension(20, 22));
        enterIdTextArea.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                enterIdTextAreaActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        searchPanel.add(enterIdTextArea, gridBagConstraints);

        searchButton.setText("Search");
        searchButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchButtonActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        searchPanel.add(searchButton, gridBagConstraints);

        allStudents.setText("View All Students");
        allStudents.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                allStudentsActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        searchPanel.add(allStudents, gridBagConstraints);

        jSplitPane3.setLeftComponent(searchPanel);

        detailsPanel.setBackground(new java.awt.Color(255, 255, 255));
        detailsPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(75, 156, 211)));
        detailsPanel.setPreferredSize(new java.awt.Dimension(200, 200));

        detailsTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(detailsTable);

        javax.swing.GroupLayout detailsPanelLayout = new javax.swing.GroupLayout(detailsPanel);
        detailsPanel.setLayout(detailsPanelLayout);
        detailsPanelLayout.setHorizontalGroup(
            detailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, detailsPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 458, Short.MAX_VALUE))
        );
        detailsPanelLayout.setVerticalGroup(
            detailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, detailsPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 425, Short.MAX_VALUE)
                .addContainerGap())
        );

        jSplitPane3.setRightComponent(detailsPanel);

        javax.swing.GroupLayout SearchLayout = new javax.swing.GroupLayout(Search);
        Search.setLayout(SearchLayout);
        SearchLayout.setHorizontalGroup(
            SearchLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(SearchLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jSplitPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 671, Short.MAX_VALUE)
                .addContainerGap())
        );
        SearchLayout.setVerticalGroup(
            SearchLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(SearchLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jSplitPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 439, Short.MAX_VALUE)
                .addContainerGap())
        );

        studentManagementTabbed.addTab("Search", Search);

        adminPanelSearchCategory.setBackground(new java.awt.Color(255, 255, 255));
        adminPanelSearchCategory.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(75, 156, 211), 1, true));
        adminPanelSearchCategory.setMinimumSize(new java.awt.Dimension(200, 150));
        adminPanelSearchCategory.setPreferredSize(new java.awt.Dimension(200, 350));
        adminPanelSearchCategory.setLayout(new java.awt.GridBagLayout());

        adminSearchByLabel.setText("Search By:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.FIRST_LINE_START;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        adminPanelSearchCategory.add(adminSearchByLabel, gridBagConstraints);

        buttonGroup1.add(adminSearchByAdminNoRadioButton);
        adminSearchByAdminNoRadioButton.setText("Admin No");
        adminSearchByAdminNoRadioButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                adminSearchByAdminNoRadioButtonActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.LINE_START;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        adminPanelSearchCategory.add(adminSearchByAdminNoRadioButton, gridBagConstraints);

        buttonGroup1.add(adminSearchByNameRadioButton);
        adminSearchByNameRadioButton.setText("Name");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.LINE_START;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        adminPanelSearchCategory.add(adminSearchByNameRadioButton, gridBagConstraints);

        adminInputTextField.setPreferredSize(new java.awt.Dimension(20, 22));
        adminInputTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                adminInputTextFieldActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        adminPanelSearchCategory.add(adminInputTextField, gridBagConstraints);

        adminSearchButton.setText("Search");
        adminSearchButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                adminSearchButtonActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        adminPanelSearchCategory.add(adminSearchButton, gridBagConstraints);

        addModuleForStudentButton.setText("Add Module for Student");
        addModuleForStudentButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addModuleForStudentButtonActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        adminPanelSearchCategory.add(addModuleForStudentButton, gridBagConstraints);

        updateClassForStudentButton.setText("Update Student Class");
        updateClassForStudentButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateClassForStudentButtonActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 6;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        adminPanelSearchCategory.add(updateClassForStudentButton, gridBagConstraints);

        addNewStudentButton.setText("Add New Student");
        addNewStudentButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addNewStudentButtonActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 7;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        adminPanelSearchCategory.add(addNewStudentButton, gridBagConstraints);

        deleteStudentButton.setText("Delete Student");
        deleteStudentButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteStudentButtonActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 8;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        adminPanelSearchCategory.add(deleteStudentButton, gridBagConstraints);

        adminContentsSplitPane.setLeftComponent(adminPanelSearchCategory);

        adminPanelDisplayCategory.setBackground(new java.awt.Color(255, 255, 255));
        adminPanelDisplayCategory.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(75, 156, 211), 1, true));

        javax.swing.GroupLayout adminPanelDisplayCategoryLayout = new javax.swing.GroupLayout(adminPanelDisplayCategory);
        adminPanelDisplayCategory.setLayout(adminPanelDisplayCategoryLayout);
        adminPanelDisplayCategoryLayout.setHorizontalGroup(
            adminPanelDisplayCategoryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 464, Short.MAX_VALUE)
        );
        adminPanelDisplayCategoryLayout.setVerticalGroup(
            adminPanelDisplayCategoryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 437, Short.MAX_VALUE)
        );

        adminContentsSplitPane.setRightComponent(adminPanelDisplayCategory);

        javax.swing.GroupLayout adminPanelContentsLayout = new javax.swing.GroupLayout(adminPanelContents);
        adminPanelContents.setLayout(adminPanelContentsLayout);
        adminPanelContentsLayout.setHorizontalGroup(
            adminPanelContentsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(adminPanelContentsLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(adminContentsSplitPane)
                .addContainerGap())
        );
        adminPanelContentsLayout.setVerticalGroup(
            adminPanelContentsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(adminPanelContentsLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(adminContentsSplitPane)
                .addContainerGap())
        );

        javax.swing.GroupLayout adminPanelLayout = new javax.swing.GroupLayout(adminPanel);
        adminPanel.setLayout(adminPanelLayout);
        adminPanelLayout.setHorizontalGroup(
            adminPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(adminPanelContents, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        adminPanelLayout.setVerticalGroup(
            adminPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(adminPanelContents, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        studentManagementTabbed.addTab("Admin", adminPanel);

        javax.swing.GroupLayout studentManagementMainPanelLayout = new javax.swing.GroupLayout(studentManagementMainPanel);
        studentManagementMainPanel.setLayout(studentManagementMainPanelLayout);
        studentManagementMainPanelLayout.setHorizontalGroup(
            studentManagementMainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 695, Short.MAX_VALUE)
            .addGroup(studentManagementMainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(studentManagementMainPanelLayout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(studentManagementTabbed)
                    .addContainerGap()))
        );
        studentManagementMainPanelLayout.setVerticalGroup(
            studentManagementMainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 498, Short.MAX_VALUE)
            .addGroup(studentManagementMainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, studentManagementMainPanelLayout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(studentManagementTabbed)
                    .addContainerGap()))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(studentManagementMainPanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(studentManagementMainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void adminSearchByAdminNoRadioButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_adminSearchByAdminNoRadioButtonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_adminSearchByAdminNoRadioButtonActionPerformed

    private void adminInputTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_adminInputTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_adminInputTextFieldActionPerformed

    private void adminSearchButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_adminSearchButtonActionPerformed
        // TODO add your handling code here:
        // Search for the student by admin number
        searchStudent();
        showAddModulePanel();
    }//GEN-LAST:event_adminSearchButtonActionPerformed

    private void addModuleForStudentButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addModuleForStudentButtonActionPerformed
        // TODO add your handling code here:
        searchStudent();
        showAddModulePanel();
    }//GEN-LAST:event_addModuleForStudentButtonActionPerformed

    private void addNewStudentButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addNewStudentButtonActionPerformed
        // TODO add your handling code here:
        showAddStudentPanel();
    }//GEN-LAST:event_addNewStudentButtonActionPerformed

    private void deleteStudentButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteStudentButtonActionPerformed
        // TODO add your handling code here:
        showDeleteStudentPanel();
    }//GEN-LAST:event_deleteStudentButtonActionPerformed

    private void allStudentsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_allStudentsActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_allStudentsActionPerformed

    private void searchButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchButtonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_searchButtonActionPerformed

    private void enterIdTextAreaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_enterIdTextAreaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_enterIdTextAreaActionPerformed

    private void adminNoRadioButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_adminNoRadioButtonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_adminNoRadioButtonActionPerformed

    private void updateClassForStudentButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateClassForStudentButtonActionPerformed
        // TODO add your handling code here:
        showUpdateStudentClassPanel();
    }//GEN-LAST:event_updateClassForStudentButtonActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(StudentManagementView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(StudentManagementView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(StudentManagementView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(StudentManagementView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new StudentManagementView().setVisible(true);

            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Search;
    private javax.swing.JButton addModuleForStudentButton;
    private javax.swing.JButton addNewStudentButton;
    private javax.swing.JSplitPane adminContentsSplitPane;
    private javax.swing.JTextField adminInputTextField;
    private javax.swing.JRadioButton adminNoRadioButton;
    private javax.swing.JPanel adminPanel;
    private javax.swing.JPanel adminPanelContents;
    private javax.swing.JPanel adminPanelDisplayCategory;
    private javax.swing.JPanel adminPanelSearchCategory;
    private javax.swing.JButton adminSearchButton;
    private javax.swing.JRadioButton adminSearchByAdminNoRadioButton;
    private javax.swing.JLabel adminSearchByLabel;
    private javax.swing.JRadioButton adminSearchByNameRadioButton;
    private javax.swing.JButton allStudents;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JRadioButton classIdRadioButton;
    private javax.swing.JButton deleteStudentButton;
    private javax.swing.JPanel detailsPanel;
    private javax.swing.JTable detailsTable;
    private javax.swing.JTextField enterIdTextArea;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSplitPane jSplitPane3;
    private javax.swing.JRadioButton nameRadioButton;
    private javax.swing.JButton searchButton;
    private javax.swing.ButtonGroup searchButtonGroup;
    private javax.swing.JLabel searchByLabel;
    private javax.swing.JPanel searchPanel;
    private javax.swing.JPanel studentManagementMainPanel;
    private javax.swing.JTabbedPane studentManagementTabbed;
    private javax.swing.JButton updateClassForStudentButton;
    // End of variables declaration//GEN-END:variables

    // ----------------------------------------------
    // search category 
    // ----------------------------------------------
    private void searchStudent() {
        if (adminSearchByAdminNoRadioButton.isSelected()) {
            // search for the student by admin number
            String adminNumber = adminInputTextField.getText().toUpperCase();
            if (adminNumber.isEmpty()) {
                messagesView.displayErrorMessage();
                return;
            }
            selectedStudent = studentManagementController.getStudentByAdminNumber(adminNumber);
        } else if (adminSearchByNameRadioButton.isSelected()) {
            // search for the student by name
            String name = adminInputTextField.getText().trim().toLowerCase();
            if (name.isEmpty()) {
                messagesView.displayErrorMessage(); // uses a general error message for empty name
                return;
            }
            selectedStudent = studentManagementController.getStudentByName(name);
        } else {
            messagesView.displayErrorMessage();
            return;
        }

        if (selectedStudent == null) {
            messagesView.unfoundStudentMessage();
            return;
        }
    }

    // ----------------------------------------------
    // panel for add new student
    // ----------------------------------------------
    private void showAddStudentPanel() {
        // clear the panel first 
        adminPanelDisplayCategory.removeAll();
        adminPanelDisplayCategory.setLayout(new GridLayout(5, 2));

        // create labels and fields for name, admin number, and class
        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField();
        JLabel adminLabel = new JLabel("Admin Number:");
        JTextField adminField = new JTextField();
        JLabel classLabel = new JLabel("Class:");
        JTextField classField = new JTextField();

        // add the fields to the panel
        adminPanelDisplayCategory.add(nameLabel);
        adminPanelDisplayCategory.add(nameField);
        adminPanelDisplayCategory.add(adminLabel);
        adminPanelDisplayCategory.add(adminField);
        adminPanelDisplayCategory.add(classLabel);
        adminPanelDisplayCategory.add(classField);

        // create and add an ok(add) button
        JButton okButton = new JButton("ADD STUDENT");
        adminPanelDisplayCategory.add(okButton);
        JButton cancelButton = new JButton("CANCEL");
        adminPanelDisplayCategory.add(cancelButton);

        // set up the action listener for the OK button
        okButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText().trim();
                String adminNumber = adminField.getText().trim().toUpperCase();
                String studentClass = classField.getText().trim();

                // validations
                if (CommonValidations.staticValidateInputIsEmpty(name)) {
                    messagesView.displayEmptyInputMessage();
                    return;
                }

                if (studentManagementController.getStudentByName(name) != null) {
                    messagesView.errorDuplicateName();
                    return;
                }

                if (CommonValidations.staticValidateInputIsEmpty(adminNumber)) {
                    messagesView.displayEmptyInputMessage();
                    return;
                }

                if (!CommonValidations.validateAdminNumber(adminNumber)) {
                    messagesView.displayErrorAdminNumberMessage();
                    return;
                }

                if (studentManagementController.getStudentByAdminNumber(adminNumber) != null) {
                    messagesView.errorDuplicateAdminNumber();
                    return;
                }

                if (!CommonValidations.validateClassFormat(studentClass)) {
                    messagesView.displayErrorClassMessage();
                    return;
                }

                // creating new student accordingly 
                studentManagementController.createNewStudent(name, adminNumber, studentClass);
                messagesView.successfulAddStudentMessage();

                // clears the panel after adding the student
                adminPanelDisplayCategory.removeAll();
                adminPanelDisplayCategory.revalidate();
                adminPanelDisplayCategory.repaint();
            }
        });

        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                adminPanelDisplayCategory.removeAll();
                adminPanelDisplayCategory.revalidate();
                adminPanelDisplayCategory.repaint();
            }
        });

        adminPanelDisplayCategory.revalidate();
        adminPanelDisplayCategory.repaint();
    }

    // ----------------------------------------------
    // portion for the selected student display 
    // ----------------------------------------------
    private void showStudentDetailsPortion() {
        //---------------------------------------------------------------------------------
        // creates labels and fields that are uneditable 
        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField(selectedStudent.getName());
        nameField.setEditable(false); // ensures they cannot be edited 

        JLabel adminLabel = new JLabel("Admin Number:");
        JTextField adminField = new JTextField(selectedStudent.getAdminNumber());
        adminField.setEditable(false);

        JLabel classLabel = new JLabel("Class:");
        JTextField classField = new JTextField(selectedStudent.getStudentClass());
        classField.setEditable(false);

        JLabel gpaLabel = new JLabel("GPA:");
        JTextField gpaField = new JTextField(Double.toString(selectedStudent.getGPA()));
        gpaField.setEditable(false);
        //---------------------------------------------------------------------------------

        // adds uneditable student details to the panel
        adminPanelDisplayCategory.add(nameLabel);
        adminPanelDisplayCategory.add(nameField);
        adminPanelDisplayCategory.add(adminLabel);
        adminPanelDisplayCategory.add(adminField);
        adminPanelDisplayCategory.add(classLabel);
        adminPanelDisplayCategory.add(classField);
        adminPanelDisplayCategory.add(gpaLabel);
        adminPanelDisplayCategory.add(gpaField);
    }

    // ----------------------------------------------
    // panel for updating student class 
    // ----------------------------------------------
    private void showUpdateStudentClassPanel() {
        if (selectedStudent == null) {
            messagesView.unselectedStudentMessage();
            return;
        }

        adminPanelDisplayCategory.removeAll();
        adminPanelDisplayCategory.setLayout(new GridLayout(9, 2));

        showStudentDetailsPortion();

        // create labels and fields for module input 
        JLabel updatedStudentClassLabel = new JLabel("Updated Student Class");
        JTextField updatedStudentClassField = new JTextField();
        adminPanelDisplayCategory.add(updatedStudentClassLabel);
        adminPanelDisplayCategory.add(updatedStudentClassField);

        // adding buttons 
        JButton okButton = new JButton("UPDATE CLASS");
        adminPanelDisplayCategory.add(okButton);
        JButton cancelButton = new JButton("CANCEL");
        adminPanelDisplayCategory.add(cancelButton);

        okButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String updateStudentClass = updatedStudentClassField.getText().trim().toUpperCase();
                // validations 
                if (updateStudentClass.isEmpty()) {
                    messagesView.displayErrorClassMessage();
                    return;
                }
                if (!CommonValidations.validateClassFormat(updateStudentClass)) {
                    messagesView.displayErrorClassMessage();
                    return;
                }
                // updates the student class
                if (selectedStudent != null) {
                    selectedStudent.setStudentClass(updateStudentClass);
                    // Update the file after changing the student's class
                    FileHandler.reupdateFile(studentManagementController.getAllStudents());
                    // Show success message
                    // messagesView.displaySuccessMessage("Student class updated successfully!");
                }
                // refreshes the panel 
                adminPanelDisplayCategory.removeAll();
                adminPanelDisplayCategory.revalidate();
                adminPanelDisplayCategory.repaint();
            }
        });

        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                adminPanelDisplayCategory.removeAll();
                adminPanelDisplayCategory.revalidate();
                adminPanelDisplayCategory.repaint();
            }
        });

        adminPanelDisplayCategory.revalidate();
        adminPanelDisplayCategory.repaint();
    }

    // ----------------------------------------------
    // panel for add module for student 
    // ----------------------------------------------
    private void showAddModulePanel() {
        if (selectedStudent == null) {
            messagesView.unselectedStudentMessage();
            return;
        }

        adminPanelDisplayCategory.removeAll();
        adminPanelDisplayCategory.setLayout(new GridLayout(9, 2));

        showStudentDetailsPortion();

        // create labels and fields for module input 
        JLabel moduleCodeLabel = new JLabel("Module Code:");
        JTextField moduleCodeField = new JTextField();
        JLabel moduleNameLabel = new JLabel("Module Name:");
        JTextField moduleNameField = new JTextField();
        JLabel creditUnitsLabel = new JLabel("Credit Units:");
        JTextField creditUnitsField = new JTextField();
        JLabel marksLabel = new JLabel("Marks:");
        JTextField marksField = new JTextField();

        // adds the editable fields into the panel
        adminPanelDisplayCategory.add(moduleCodeLabel);
        adminPanelDisplayCategory.add(moduleCodeField);
        adminPanelDisplayCategory.add(moduleNameLabel);
        adminPanelDisplayCategory.add(moduleNameField);
        adminPanelDisplayCategory.add(creditUnitsLabel);
        adminPanelDisplayCategory.add(creditUnitsField);
        adminPanelDisplayCategory.add(marksLabel);
        adminPanelDisplayCategory.add(marksField);

        // adding buttons 
        JButton okButton = new JButton("ADD MODULE");
        adminPanelDisplayCategory.add(okButton);
        JButton cancelButton = new JButton("CANCEL");
        adminPanelDisplayCategory.add(cancelButton);

        okButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String moduleCode = moduleCodeField.getText();
                String moduleName = moduleNameField.getText();
                String creditUnitsStr = creditUnitsField.getText();
                String marksStr = marksField.getText();

                // validations
                if (moduleName.isEmpty()) {
                    messagesView.displayEmptyInputMessage();
                    return;
                }

                if (!CommonValidations.validateModuleCode(moduleCode)) {
                    messagesView.displayErrorModuleCodeMessage();
                    return;
                }

                int creditUnits;
                try {
                    creditUnits = Integer.parseInt(creditUnitsStr);
                    if (!CommonValidations.validateModuleCreditUnitInRange(creditUnits)) {
                        messagesView.displayInputNotWithinRange();
                        return;
                    }
                } catch (NumberFormatException ex) {
                    messagesView.displayErrorMessage();
                    return;
                }

                int marks;
                try {
                    marks = Integer.parseInt(marksStr);
                    if (!CommonValidations.validateMarksInput(marks)) {
                        messagesView.displayErrorMessage();
                        return;
                    }
                } catch (NumberFormatException ex) {
                    messagesView.displayErrorMessage();
                    return;
                }

                // adds module to the student 
                Module module = new Module(moduleCode, moduleName, creditUnits, marks);
                studentManagementController.addModuleForStudent(selectedStudent, moduleCode, moduleName, creditUnits, marks);
                messagesView.successfulAddModuleForStudentMessage();

                // refreshes the panel 
                adminPanelDisplayCategory.removeAll();
                adminPanelDisplayCategory.revalidate();
                adminPanelDisplayCategory.repaint();
            }
        });

        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                adminPanelDisplayCategory.removeAll();
                adminPanelDisplayCategory.revalidate();
                adminPanelDisplayCategory.repaint();
            }
        });

        adminPanelDisplayCategory.revalidate();
        adminPanelDisplayCategory.repaint();
    }

    // ----------------------------------------------
    // panel for delete student 
    // ----------------------------------------------
    private void showDeleteStudentPanel() {
        if (selectedStudent == null) {
            messagesView.unselectedStudentMessage();
            return;
        }

        adminPanelDisplayCategory.removeAll();
        adminPanelDisplayCategory.setLayout(new GridLayout(9, 2));

        showStudentDetailsPortion();

        // confirmation labels and buttons 
        JLabel warningLabel = new JLabel("");
        JCheckBox acknowledgeCheckBox = new JCheckBox("ACKNOWLEDGE");
        adminPanelDisplayCategory.add(acknowledgeCheckBox);
        JButton submitButton = new JButton("SUBMIT");
        adminPanelDisplayCategory.add(submitButton);
        JButton cancelButton = new JButton("CANCEL");
        adminPanelDisplayCategory.add(cancelButton);
        
        

        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (acknowledgeCheckBox.isSelected()) {

                    // deletes student 
                    if (studentManagementController.getStudent(selectedStudent) != null) {
                        studentManagementController.removeStudent(selectedStudent);
                        messagesView.successfulDeleteStudentMessage();
                    } else {
                        messagesView.unfoundStudentMessage();
                    }

                    // refreshes the panel 
                    adminPanelDisplayCategory.removeAll();
                    adminPanelDisplayCategory.revalidate();
                    adminPanelDisplayCategory.repaint();

                    selectedStudent = null;
                } else {

                    // ensures the user acknowlesges the student to be deleted
                    JOptionPane.showMessageDialog(null, "Please check both acknowledgment boxes before deleting the student", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                adminPanelDisplayCategory.removeAll();
                adminPanelDisplayCategory.revalidate();
                adminPanelDisplayCategory.repaint();
            }
        });

        adminPanelDisplayCategory.revalidate();
        adminPanelDisplayCategory.repaint();
    }
    
//    private void showDeleteStudent() {
//        adminPanelDisplayCategory.removeAll();
//        adminPanelDisplayCategory.setLayout(new GridLayout(9, 2));
//        
//        JLabel moduleCodeLabel = new JLabel("Module Code To Be Deleted:");
//        JTextField moduleCodeField = new JTextField();
//        JLabel deletedStudentsLabel = new JLabel("Students Deleted");
//        JTextArea deletedStudentsTextArea = new JTextArea();
//        
//        JButton deleteButton = new JButton("Delete");
//        adminPanelDisplayCategory.add(moduleCodeLabel);
//        adminPanelDisplayCategory.add(deletedStudentsLabel);
//        adminPanelDisplayCategory.add(deleteButton);
//        
//        deleteButton.addActionListener(new ActionListener() {
//            @Override
//            public void actionPerformed(ActionEvent e) {
//                String moduleCodeInput = isModuleCodeExists(Student student, moduleCodeField);
//                if (moduleCodeInput > 1) {
//
//                    // deletes student 
//                    deletedStudentsTextArea.add(studentManagementController.getStudent(moduleCodeInput));
//
//
//                    // refreshes the panel 
//                    adminPanelDisplayCategory.removeAll();
//                    adminPanelDisplayCategory.revalidate();
//                    adminPanelDisplayCategory.repaint();
//
//                    selectedStudent = null;
//                } else {
//
//                    // ensures the user acknowlesges the student to be deleted
//                    JOptionPane.showMessageDialog(null, "Please check both acknowledgment boxes before deleting the student", "Error", JOptionPane.ERROR_MESSAGE);
//                }
//            }
//        });
//    }
//    
//    private void isModuleCodeExists(Student student, JTextField moduleCodeField) {
//        for(Student student : students) {
//            if (student.getModuleCode == moduleCodeField) {
//                return student;
//            }
//        }
//    }
}
