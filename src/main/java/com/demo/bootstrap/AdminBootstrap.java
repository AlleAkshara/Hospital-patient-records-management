
package com.demo.bootstrap;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

import com.demo.util.DBConnection;

@WebListener
public class AdminBootstrap implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent event) {

        String checkSql =
                "SELECT id FROM users WHERE username = ?";

        String insertSql =
                "INSERT INTO users(username, password) VALUES(?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement check =
                     con.prepareStatement(checkSql)) {

            check.setString(1, "admin");

            try (ResultSet rs = check.executeQuery()) {

                if (!rs.next()) {

                    try (PreparedStatement insert =
                            con.prepareStatement(insertSql)) {

                        insert.setString(1, "admin");
                        insert.setString(2, "admin123");

                        insert.executeUpdate();

                        event.getServletContext().log(
                                "Default admin account created successfully."
                        );
                    }

                } else {

                    event.getServletContext().log(
                            "Admin account already exists."
                    );
                }
            }

        } catch (SQLException e) {

            event.getServletContext().log(
                    "Admin user not created.", e
            );
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent event) {

        // Application shutdown

    }
}
