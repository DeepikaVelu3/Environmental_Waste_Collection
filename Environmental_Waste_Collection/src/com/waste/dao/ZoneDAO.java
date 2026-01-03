package com.waste.dao; 
import java.sql.*; 
import java.util.ArrayList; 
import java.util.List; 
import com.waste.bean.Zone; 
import com.waste.util.DBUtil; 
public class ZoneDAO { 
    public Zone findZone(String zoneID) throws Exception { 
        Connection con = DBUtil.getDBConnection(); 
        PreparedStatement ps =con.prepareStatement("SELECT * FROM ZONE_TBL WHERE ZONE_ID=?"); 
        ps.setString(1, zoneID); 
        ResultSet rs = ps.executeQuery(); 
        if (rs.next()) { 
            Zone z = new Zone();    
            z.setZoneID(rs.getString(1)); 
            z.setZoneName(rs.getString(2)); 
            z.setZoneType(rs.getString(3)); 
            z.setAreaSqKm(rs.getDouble(4)); 
            z.setStatus(rs.getString(5)); 
            return z; 
        } 
        return null; 
    }
    public boolean insertZone(Zone z) throws Exception { 
        Connection con = DBUtil.getDBConnection(); 
        PreparedStatement ps = 
            con.prepareStatement("INSERT INTO ZONE_TBL VALUES (?,?,?,?,?)"); 
        ps.setString(1, z.getZoneID()); 
        ps.setString(2, z.getZoneName()); 
        ps.setString(3, z.getZoneType()); 
        ps.setDouble(4, z.getAreaSqKm()); 
        ps.setString(5, z.getStatus()); 
        int rows = ps.executeUpdate(); 
        con.commit(); 
        return rows > 0; 
    }
    public boolean deleteZone(String zoneID) throws Exception { 
        Connection con = DBUtil.getDBConnection(); 
        PreparedStatement ps = 
          con.prepareStatement("DELETE FROM ZONE_TBL WHERE ZONE_ID=?"); 
        ps.setString(1, zoneID); 
        int rows = ps.executeUpdate(); 
        con.commit(); 
        return rows > 0; 
    } 
    public List<Zone> viewAllZones() throws Exception { 
        Connection con = DBUtil.getDBConnection(); 
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM ZONE_TBL"); 
        List<Zone> list = new ArrayList<>(); 
        while (rs.next()) { 
            Zone z = new Zone(); 
            z.setZoneID(rs.getString(1)); 
            z.setZoneName(rs.getString(2)); 
            z.setZoneType(rs.getString(3)); 
            z.setAreaSqKm(rs.getDouble(4)); 
            z.setStatus(rs.getString(5)); 
            list.add(z); 
        } 
        return list; 
    } 
} 
        