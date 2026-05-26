package com.day5;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BugDAO {

    // ADD BUG
    public void addBug(Bug bug) {

        String sql =
                "INSERT INTO bugs(title, description, status) VALUES(?,?,?)";

        try (
                Connection conn = DBConnection.getConnection();

                PreparedStatement ps =
                        conn.prepareStatement(sql)
        ) {

            ps.setString(1, bug.getTitle());
            ps.setString(2, bug.getDescription());
            ps.setString(3, bug.getStatus());

            ps.executeUpdate();

            System.out.println("Bug Added Successfully");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // VIEW ALL BUGS
    public void viewBugs() {

        String sql = "SELECT * FROM bugs";

        try (
                Connection conn = DBConnection.getConnection();

                PreparedStatement ps =
                        conn.prepareStatement(sql);

                ResultSet rs = ps.executeQuery()
        ) {

            System.out.println();

            System.out.println(
                    "ID | TITLE | DESCRIPTION | STATUS"
            );

            System.out.println(
                    "------------------------------------------"
            );

            while (rs.next()) {

                System.out.println(
                        rs.getInt("bug_id") + " | " +
                        rs.getString("title") + " | " +
                        rs.getString("description") + " | " +
                        rs.getString("status")
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // UPDATE STATUS
    public void updateBugStatus(int id, String status) {

        String sql =
                "UPDATE bugs SET status=? WHERE bug_id=?";

        try (
                Connection conn = DBConnection.getConnection();

                PreparedStatement ps =
                        conn.prepareStatement(sql)
        ) {

            ps.setString(1, status);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Status Updated Successfully");

            } else {

                System.out.println("Bug ID Not Found");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // DELETE BUG
    public void deleteBug(int id) {

        String sql =
                "DELETE FROM bugs WHERE bug_id=?";

        try (
                Connection conn = DBConnection.getConnection();

                PreparedStatement ps =
                        conn.prepareStatement(sql)
        ) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Bug Deleted Successfully");

            } else {

                System.out.println("Bug ID Not Found");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}