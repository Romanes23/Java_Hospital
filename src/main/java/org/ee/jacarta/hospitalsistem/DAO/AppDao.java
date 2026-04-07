package org.ee.jacarta.hospitalsistem.DAO;

import org.ee.jacarta.hospitalsistem.entity.AppEntity;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

            public class AppDao {
                private Connection conn;

                public AppDao(Connection conn) {this.conn = conn;}

                public boolean AddApp(AppEntity appEntity) { //принимает заполненную сущность
                    boolean flag = false;                    // и заполняет ее полями  параметры запроса и экзикуция
                    try {
                        String sql = "insert into app (user_id, full_name)   values (?,?)";
                        PreparedStatement ps = conn.prepareStatement(sql);
                        ps.setInt(1, appEntity.getUserId());
                        ps.setString(2, appEntity.getFullName());
                        int row = ps.executeUpdate();
                        if (row == 1) { flag = true; }
                    } catch (SQLException e) { e.printStackTrace();}
                    return flag;
                }


            }
