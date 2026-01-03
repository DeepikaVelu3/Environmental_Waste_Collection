package com.waste.service; 
 
import com.waste.bean.*; 
import com.waste.dao.*; 
import com.waste.util.*; 
import java.sql.Date; 
import com.waste.util.ValidationException;
import com.waste.util.VehicleNotSuitableException;
public class WasteService { 
	 
    private ZoneDAO zoneDAO = new ZoneDAO(); 
    private VehicleDAO vehicleDAO = new VehicleDAO(); 
    private PickupDAO pickupDAO = new PickupDAO(); 
    public boolean registerZone(Zone z) throws Exception { 
        if (z.getZoneName() == null || z.getZoneName().isEmpty()) {  throw new ValidationException(); 
        }  
        return zoneDAO.insertZone(z); 
    }
    public boolean schedulePickup(String zoneID, String vehicleID,Date date, String 
time, int volume)throws Exception { 
        Zone z = zoneDAO.findZone(zoneID); 
        Vehicle v = vehicleDAO.findVehicle(vehicleID); 
        if (z == null || v == null) return false; 
        if (!v.getSuitability().equalsIgnoreCase(z.getZoneType())) {
            throw new VehicleNotSuitableException("Vehicle not suitable for this zone");
        }

        Pickup p = new Pickup(); 
        p.setPickupID(pickupDAO.generatePickupID()); 
        p.setZoneID(zoneID); 
        p.setVehicleID(vehicleID); 
        p.setPickupDate(date); 
        p.setStartTime(time); 
        p.setExpectedVolumeKg(volume); 
        return pickupDAO.insertPickup(p); 
    } 
    public boolean registerVehicle(Vehicle v) throws Exception { 
        if (v == null ||v.getVehicleID() == null || v.getVehicleID().isEmpty() 
||v.getCapacityKg() <= 0 ||v.getSuitability() == null || v.getSuitability().isEmpty()) { 
         throw new ValidationException(); 
        } 
        if (vehicleDAO.findVehicle(v.getVehicleID()) != null) { 
            return false; 
        } 
        return vehicleDAO.insertVehicle(v); 
    } 
}