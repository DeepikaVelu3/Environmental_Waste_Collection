package com.waste.util; 
public class ActivePickupExistsException extends Exception{ 
 @Override 
 public String toString() { 
        return "Cannot delete. Active pickup exists."; 
    }     
} 