package com.waste.app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import com.waste.bean.Vehicle;
import com.waste.bean.Zone;
import com.waste.dao.PickupDAO;
import com.waste.service.WasteService;

public class WasteMain {
	private static WasteService service = new WasteService();

	public static void main(String[] args) throws Exception {
		Zone z = new Zone();
		z.setZoneID("ZN07");
		z.setZoneName("Commercial Hub West");
		z.setZoneType("Commercial");
		z.setAreaSqKm(4.2);
		z.setStatus("ACTIVE");
		service.registerZone(z);
		Vehicle v = new Vehicle();
		v.setVehicleID("VH33");
		v.setVehicleType("Mini-Truck");
		v.setCapacityKg(1200);
		v.setSuitability("Commercial");
		v.setStatus("AVAILABLE");
		service.registerVehicle(v);
		java.sql.Date d = new java.sql.Date(System.currentTimeMillis());
		service.schedulePickup("ZN07", "VH33", d, "06:30", 900);
		PickupDAO dao = new PickupDAO();
		boolean updated = dao.updatePickup(70002, 880, "COMPLETED");

		if (updated) {
		    System.out.println("Pickup updated successfully!");
		} else {
		    System.out.println("Pickup ID not found.");
		}
		System.out.println("DB conntected and works successfully");
	}
}