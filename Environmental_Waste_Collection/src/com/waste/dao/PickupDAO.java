package com.waste.dao; 
import java.sql.*; 
import com.waste.bean.Pickup; 
import com.waste.util.DBUtil; 
public class PickupDAO { 
    public int generatePickupID() throws Exception { 
        Connection con = DBUtil.getDBConnection(); 
        Statement st = con.createStatement(); 
  ResultSet rs = st.executeQuery("SELECT NVL(MAX(PICKUP_ID),70000)+1 FROM PICKUP_TBL"); 
        rs.next(); 
        return rs.getInt(1); 
    } 
    public boolean insertPickup(Pickup p) throws Exception { 
        Connection con = DBUtil.getDBConnection(); 
        PreparedStatement ps = 
    con.prepareStatement("INSERT INTO PICKUP_TBL VALUES (?,?,?,?,?,?,?,?)"); 
        ps.setInt(1, p.getPickupID()); 
        ps.setString(2, p.getZoneID()); 
        ps.setString(3, p.getVehicleID()); 
        ps.setDate(4, p.getPickupDate()); 
        ps.setString(5, p.getStartTime()); 
        ps.setInt(6, p.getExpectedVolumeKg()); 
        ps.setObject(7, null); 
        ps.setString(8, "SCHEDULED"); 
        int rows = ps.executeUpdate(); 
        con.commit(); 
        return rows > 0; 
    } 
    public boolean updatePickup(int pickupID, int actualVolumeKg, String status) 
throws Exception { 
        Connection con = DBUtil.getDBConnection(); 
        String sql = "UPDATE PICKUP_TBL SET ACTUAL_VOLUME_KG = ?, STATUS = ? WHERE PICKUP_ID = ?"; 
        PreparedStatement ps = con.prepareStatement(sql); 
        ps.setInt(1, actualVolumeKg);   
        ps.setString(2, status);       
        ps.setInt(3, pickupID);  
        int rows = ps.executeUpdate(); 
        con.commit(); 
        return rows > 0; 
    } 
} 