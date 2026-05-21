package Controller;

import Model.Candidate.Candidate;
import Model.Candidate.CandidateDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.ResultSet;

public class CandidateController {

    CandidateDAO dao = new CandidateDAO();

    public void insertData(Candidate candidate){
        dao.insert(candidate);
    }

    public void deleteData(int id){
        dao.delete(id);
    }

    public void updateData(int id, Candidate candidate){
        dao.update(id, candidate);
    }

    public void showData(JTable table){
        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Path");
        model.addColumn("Writing");
        model.addColumn("Coding");
        model.addColumn("Interview");
        model.addColumn("Score");
        model.addColumn("Status");

        try {
            ResultSet rs = dao.getData();

            while (rs.next()){
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("nama"),
                        rs.getString("path"),
                        rs.getString("writing"),
                        rs.getString("Coding"),
                        rs.getInt("interview"),
                        rs.getFloat("score"),
                        rs.getString("status")
                });
            }

            table.setModel(model);

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }
    }
}
