package Model.Candidate;

import connection.Connector;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class CandidateDAO {

    Connection conn;
    public CandidateDAO(){
        conn = Connector.getConnection();
    }

    public void insert(Candidate candidate){

        try {
            String query = "INSERT INTO recruit (nama, path, writing, coding, interview, score, status) VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setString(1, candidate.getName());
            pst.setString(2, candidate.getPath());
            pst.setInt(3, candidate.getWriting());
            pst.setInt(4, candidate.getCoding());
            pst.setInt(5, candidate.getInterview());
            pst.setFloat(6, candidate.calculateScore());
            pst.setString(7, candidate.getStatus());
            pst.executeUpdate();
            System.out.println("Data berhasil ditambah");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    public ResultSet getData(){
        try {
            String query = "SELECT * FROM recruit";
            Statement st = conn.createStatement();
            return  st.executeQuery(query);

        } catch (Exception e) {
            System.out.println(e.getMessage());
            return null;
        }
    }

    public void delete(int id) {
        try {
            String query = "DELETE FROM recruit WHERE id=?";
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setInt(1, id);
            pst.executeUpdate();

        } catch (Exception e) {
            System.out.println(e.getMessage());;
        }
    }

    public void update(int id, Candidate candidate){
        try {
            String query = "UPDATE recruit SET nama=?, path=?, writing=?, coding=?, " +
                    "interview=?, score=?, status=? WHERE id=?";
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setString(1, candidate.getName());
            pst.setString(2, candidate.getPath());
            pst.setInt(3, candidate.getWriting());
            pst.setInt(4, candidate.getCoding());
            pst.setInt(5, candidate.getInterview());
            pst.setFloat(6, candidate.calculateScore());
            pst.setString(7, candidate.getStatus());
            pst.setInt(8, id);
            pst.executeUpdate();

        } catch (Exception e) {
            System.out.println(e.getMessage());;
        }
    }
}
