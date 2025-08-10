package ra.edu.repository;

import org.springframework.stereotype.Repository;
import ra.edu.model.entity.Student;
import ra.edu.until.ConnectionDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepository {

    public List<Student> findAll() {
        Connection conn = null;
        CallableStatement stmt = null;
        ResultSet rs = null;
        List<Student> students = new ArrayList<>();
        try {
            conn = ConnectionDB.openConnection();
            stmt = conn.prepareCall("{call student_session08.find_all()}");
            rs = stmt.executeQuery();
            while (rs.next()) {
                Student student = new Student();
                student.setId(rs.getInt("id"));
                student.setName(rs.getString("name"));
                student.setDateOfBirth(rs.getDate("dob").toLocalDate());
//                student.setImgUrl(rs.getString("img_url"));
                students.add(student);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(stmt, conn);
        }
        return students;
    }

    public Student findById(int id) {
        Connection conn = null;
        CallableStatement stmt = null;
        ResultSet rs = null;
        Student student = null;
        try {
            conn = ConnectionDB.openConnection();
            stmt = conn.prepareCall("{call student_session08.find_by_id(?)}");
            stmt.setInt(1, id);
            rs = stmt.executeQuery();
            if (rs.next()) {
                student = new Student();
                student.setId(rs.getInt("id"));
                student.setName(rs.getString("name"));
                student.setEmail(rs.getString("email"));
                student.setDateOfBirth(rs.getDate("dob").toLocalDate());
//                student.setImgUrl(rs.getString("img_url"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(stmt, conn);
        }
        return student;
    }

    public boolean update(Student student) {
        Connection conn = null;
        CallableStatement stmt = null;
        try {
            conn = ConnectionDB.openConnection();
            stmt = conn.prepareCall("{call student_session08.update_by_id(?,?,?,?,?)}");
            stmt.setInt(1, student.getId());
            stmt.setString(2, student.getName());
            stmt.setString(3, student.getEmail());
            stmt.setDate(4, Date.valueOf(student.getDateOfBirth()));
//            stmt.setString(5, student.getImgUrl());
            int affected = stmt.executeUpdate();
            if (affected > 0) {
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(stmt, conn);
        }
        return false;
    }

    public boolean insert(Student student) {
        Connection conn = null;
        CallableStatement stmt = null;
        try {
            conn = ConnectionDB.openConnection();
            stmt = conn.prepareCall("{call student_session08.add_student(?,?,?)}");
            stmt.setString(1, student.getName());
            stmt.setString(2, student.getEmail());
            stmt.setDate(3, Date.valueOf(student.getDateOfBirth()));
            int affected = stmt.executeUpdate();
            if (affected > 0) {
                return true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(stmt, conn);
        }
        return false;
    }

    public boolean isExistsEmail(String email) {
        Connection conn = null;
        CallableStatement callSt = null;
        try {
            conn = ConnectionDB.openConnection();
            callSt = conn.prepareCall("{call student_session08.is_exists_email(?,?)}");
            callSt.setString(1, email);
            callSt.registerOutParameter(2, java.sql.Types.INTEGER);
            callSt.execute();
            int isExists = callSt.getInt(2);
            if (isExists == 0) {
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(callSt, conn);
        }
        return false;
    }

    public boolean delete(int id) {
        Connection conn = null;
        CallableStatement callSt = null;
        try {
            conn = ConnectionDB.openConnection();
            callSt = conn.prepareCall("{call student_session08.delete_by_id(?)}");
            callSt.setInt(1, id);
            int affected = callSt.executeUpdate();
            if (affected > 0) {
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(callSt, conn);
        }
        return false;
    }

}
