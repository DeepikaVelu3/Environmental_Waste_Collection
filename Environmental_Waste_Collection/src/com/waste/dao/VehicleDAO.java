package com.waste.dao; 
import java.sql.*; 
import java.util.ArrayList; 
import java.util.List; 
import com.waste.bean.Vehicle; 
import com.waste.util.DBUtil; 
public class VehicleDAO { 
    public Vehicle findVehicle(String vehicleID) throws Exception { 
        Connection con = DBUtil.getDBConnection(); 
        PreparedStatement ps = 
con.prepareStatement("SELECT * FROM VEHICLE_TBL WHERE VEHICLE_ID=?"); 
        ps.setString(1, vehicleID); 
        ResultSet rs = ps.executeQuery(); 
        if (rs.next()) { 
            Vehicle v = new Vehicle(); 
            v.setVehicleID(rs.getString(1)); 
            v.setVehicleType(rs.getString(2)); 
            v.setCapacityKg(rs.getInt(3)); 
            v.setSuitability(rs.getString(4)); 
            v.setStatus(rs.getString(5)); 
            return v; 
        } 
        return null; 
    }
    public boolean insertVehicle(Vehicle v) throws Exception { 
        Connection con = DBUtil.getDBConnection(); 
 PreparedStatement ps =con.prepareStatement("INSERT INTO VEHICLE_TBL VALUES (?,?,?,?,?)"); 
        ps.setString(1, v.getVehicleID()); 
        ps.setString(2, v.getVehicleType()); 
        ps.setInt(3, v.getCapacityKg()); 
        ps.setString(4, v.getSuitability()); 
        ps.setString(5, v.getStatus()); 
        int rows = ps.executeUpdate(); 
        con.commit(); 
        return rows > 0; 
    }
    public boolean deleteVehicle(String vehicleID) throws Exception { 
        Connection con = DBUtil.getDBConnection(); 
PreparedStatement ps =con.prepareStatement("DELETE FROM VEHICLE_TBL WHERE VEHICLE_ID=?"); 
        ps.setString(1, vehicleID); 
        int rows = ps.executeUpdate(); 
        con.commit(); 
        return rows > 0; 
    }
    public List<Vehicle> viewAllVehicles() throws Exception { 
        Connection con = DBUtil.getDBConnection(); 
        Statement st = con.createStatement(); 
        ResultSet rs = st.executeQuery("SELECT * FROM VEHICLE_TBL"); 
        List<Vehicle> list = new ArrayList<>(); 
        while (rs.next()) { 
            Vehicle v = new Vehicle(); 
            v.setVehicleID(rs.getString(1)); 
            v.setVehicleType(rs.getString(2)); 
            v.setCapacityKg(rs.getInt(3)); 
            v.setSuitability(rs.getString(4)); 
            v.setStatus(rs.getString(5)); 
            list.add(v); 
        } 
        return list; 
    } 
}