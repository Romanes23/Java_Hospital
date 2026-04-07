package org.ee.jacarta.hospitalsistem.DAO;

import org.ee.jacarta.hospitalsistem.entity.Spec;
import org.ee.jacarta.hospitalsistem.entity.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class SpecDAO {
    private Connection conn;
    public SpecDAO(Connection conn){this.conn = conn;}
    public boolean addSpec( String spec){
        boolean flag = false;
        try {
            String sql = "insert into spec(spec_name) values (?)";
            PreparedStatement ps =  conn.prepareStatement(sql);
            ps.setString(1, spec);
            int row = ps.executeUpdate(); if (row==1) flag=true;
        }catch (Exception e){e.printStackTrace();}
        return flag;
    }

    public List<Spec> getAllSpec() {
        List<Spec> list = new ArrayList<Spec>();
        Spec spec = null;
        try {
            String sql = "select * from spec";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                spec = new Spec();
                spec.setId(rs.getInt(1));
                spec.setSpecName(rs.getString(2));
                list.add(spec);
            }

        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }



}
//Спец-в будет создавать алминистратор  в AddSpec