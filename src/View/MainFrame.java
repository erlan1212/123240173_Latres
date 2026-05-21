package View;

import Controller.CandidateController;
import Model.Candidate.*;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    CandidateController controller =
            new CandidateController();

    JLabel lblName =
            new JLabel("Name");

    JLabel lblPath =
            new JLabel("Path");

    JLabel lblWriting =
            new JLabel("Writing");

    JLabel lblCoding =
            new JLabel("Coding");

    JLabel lblInterview =
            new JLabel("Interview");

    JTextField txtName =
            new JTextField();

    JTextField txtWriting =
            new JTextField();

    JTextField txtCoding =
            new JTextField();

    JTextField txtInterview =
            new JTextField();

    JComboBox<String> cbPath =
            new JComboBox<>();

    JButton btnAdd =
            new JButton("Add");

    JButton btnUpdate =
            new JButton("Update");

    JButton btnDelete =
            new JButton("Delete");

    JButton btnClear =
            new JButton("Clear");

    JTable tableCandidate =
            new JTable();

    JScrollPane scrollPane =
            new JScrollPane(tableCandidate);

    public MainFrame() {

        setTitle("Recruitment System");

        setSize(900, 500);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(null);

        // LABEL

        lblName.setBounds(620, 30, 100, 25);
        add(lblName);

        lblPath.setBounds(620, 90, 100, 25);
        add(lblPath);

        lblWriting.setBounds(620, 150, 100, 25);
        add(lblWriting);

        lblCoding.setBounds(620, 210, 100, 25);
        add(lblCoding);

        lblInterview.setBounds(620, 270, 100, 25);
        add(lblInterview);

        // TEXTFIELD

        txtName.setBounds(620, 55, 200, 30);
        add(txtName);

        txtWriting.setBounds(620, 175, 200, 30);
        add(txtWriting);

        txtCoding.setBounds(620, 235, 200, 30);
        add(txtCoding);

        txtInterview.setBounds(620, 295, 200, 30);
        add(txtInterview);

        // COMBOBOX

        cbPath.addItem("Android Dev");
        cbPath.addItem("Web Dev");

        cbPath.setBounds(620, 115, 200, 30);

        add(cbPath);

        // BUTTON

        btnAdd.setBounds(620, 350, 200, 30);
        add(btnAdd);

        btnUpdate.setBounds(620, 390, 200, 30);
        add(btnUpdate);

        btnDelete.setBounds(620, 430, 95, 30);
        add(btnDelete);

        btnClear.setBounds(725, 430, 95, 30);
        add(btnClear);

        // TABLE

        scrollPane.setBounds(20, 30, 570, 430);

        add(scrollPane);

        // SHOW DATA

        controller.showData(tableCandidate);

        // EVENT

        addAction();

        updateAction();

        deleteAction();

        clearAction();

        tableClick();
    }

    // ==================================
    // ADD
    // ==================================

    private void addAction() {

        btnAdd.addActionListener(e -> {

            try {

                String name =
                        txtName.getText();

                String path =
                        cbPath
                                .getSelectedItem()
                                .toString();

                int writing =
                        Integer.parseInt(
                                txtWriting.getText());

                int coding =
                        Integer.parseInt(
                                txtCoding.getText());

                int interview =
                        Integer.parseInt(
                                txtInterview.getText());

                if(writing < 0 || writing > 100 ||
                        coding < 0 || coding > 100 ||
                        interview < 0 || interview > 100) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Nilai harus 0-100"
                    );

                    return;
                }

                Candidate candidate;

                if(path.equals("Android Dev")) {

                    candidate =
                            new AndroidDev(
                                    name,
                                    path,
                                    writing,
                                    coding,
                                    interview
                            );

                } else {

                    candidate =
                            new WebDev(
                                    name,
                                    path,
                                    writing,
                                    coding,
                                    interview
                            );
                }

                controller.insertData(candidate);

                controller.showData(tableCandidate);

                JOptionPane.showMessageDialog(
                        null,
                        "Data berhasil ditambah"
                );

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        null,
                        "Input tidak valid"
                );
            }
        });
    }

    // ==================================
    // UPDATE
    // ==================================

    private void updateAction() {

        btnUpdate.addActionListener(e -> {

            try {

                int row =
                        tableCandidate.getSelectedRow();

                if(row == -1) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Pilih data dulu"
                    );

                    return;
                }

                int id =
                        Integer.parseInt(
                                tableCandidate
                                        .getValueAt(row, 0)
                                        .toString()
                        );

                String name =
                        txtName.getText();

                String path =
                        cbPath
                                .getSelectedItem()
                                .toString();

                int writing =
                        Integer.parseInt(
                                txtWriting.getText());

                int coding =
                        Integer.parseInt(
                                txtCoding.getText());

                int interview =
                        Integer.parseInt(
                                txtInterview.getText());

                Candidate candidate;

                if(path.equals("Android Dev")) {

                    candidate =
                            new AndroidDev(
                                    name,
                                    path,
                                    writing,
                                    coding,
                                    interview
                            );

                } else {

                    candidate =
                            new WebDev(
                                    name,
                                    path,
                                    writing,
                                    coding,
                                    interview
                            );
                }

                controller.updateData(id, candidate);

                controller.showData(tableCandidate);

                JOptionPane.showMessageDialog(
                        null,
                        "Data berhasil diupdate"
                );

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        null,
                        "Error update"
                );
            }
        });
    }

    // ==================================
    // DELETE
    // ==================================

    private void deleteAction() {

        btnDelete.addActionListener(e -> {

            int row =
                    tableCandidate.getSelectedRow();

            if(row == -1) {

                JOptionPane.showMessageDialog(
                        null,
                        "Pilih data dulu"
                );

                return;
            }

            int id =
                    Integer.parseInt(
                            tableCandidate
                                    .getValueAt(row, 0)
                                    .toString()
                    );

            controller.deleteData(id);

            controller.showData(tableCandidate);
        });
    }

    // ==================================
    // CLEAR
    // ==================================

    private void clearAction() {

        btnClear.addActionListener(e -> {

            txtName.setText("");

            txtWriting.setText("");

            txtCoding.setText("");

            txtInterview.setText("");
        });
    }

    // ==================================
    // TABLE CLICK
    // ==================================

    private void tableClick() {

        tableCandidate.getSelectionModel()
                .addListSelectionListener(e -> {

                    int row =
                            tableCandidate.getSelectedRow();

                    if(row != -1) {

                        txtName.setText(
                                tableCandidate
                                        .getValueAt(row, 1)
                                        .toString()
                        );

                        cbPath.setSelectedItem(
                                tableCandidate
                                        .getValueAt(row, 2)
                                        .toString()
                        );

                        txtWriting.setText(
                                tableCandidate
                                        .getValueAt(row, 3)
                                        .toString()
                        );

                        txtCoding.setText(
                                tableCandidate
                                        .getValueAt(row, 4)
                                        .toString()
                        );

                        txtInterview.setText(
                                tableCandidate
                                        .getValueAt(row, 5)
                                        .toString()
                        );
                    }
                });
    }
}