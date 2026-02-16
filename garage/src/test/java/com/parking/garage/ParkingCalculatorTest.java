package com.parking.garage;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

public class ParkingCalculatorTest {

    @Test
    void testCaseInsensitivity() {
        ParkingCalculator calc = new ParkingCalculator();
        // Testing "truck" in lowercase to see if our logic handles it
        assertEquals(5.0, calc.calculatePrice("truck", 60));
        assertEquals(5.0, calc.calculatePrice("TRuCK", 60));
    }

    @Test
    void testRate(){
        ParkingCalculator clac = new ParkingCalculator();
        // 60 min for each type of vheical to test the rate
        assertEquals(3.0 , clac.calculatePrice("car" , 60));
        assertEquals(5.0 , clac.calculatePrice("Truck" , 60));
        assertEquals(2.0 , clac.calculatePrice("bike" , 60));
        assertEquals(4.0 , clac.calculatePrice("LMV" , 60));
    }

    @Test 
    void testBoundaryPrecision() {
        ParkingCalculator calc = new ParkingCalculator();
        //This tests what if mins are more than 60
        assertEquals(6.0 , calc.calculatePrice("car", 61));
        assertEquals(10.0 , calc.calculatePrice("Truck", 120));
        assertEquals(4.0 , calc.calculatePrice("bike", 61));
        assertEquals(8.0 , calc.calculatePrice("LMV", 61));
    }

    @Test
    void testMaxDaliyCap() {
        ParkingCalculator calc = new ParkingCalculator();
        //this tests Maximum cap for each type of vheical
        assertEquals(20 , calc.calculatePrice("truck" , 1200));
        assertEquals(20 , calc.calculatePrice("car", 1300));
        assertEquals(20 , calc.calculatePrice("bike", 1400));
        assertEquals(20 , calc.calculatePrice("LMV", 1400));
    }

    @Test
    void testDailyLimitexceed() {
        ParkingCalculator  calc = new ParkingCalculator();
        //This tests what if minutes are over than 1440
        assertThrows(IllegalArgumentException.class , () -> {
            calc.calculatePrice("car" , 1442);
        });
        assertThrows(IllegalArgumentException.class , () -> {
            calc.calculatePrice("truck" , 1500);
        });
        assertThrows(IllegalArgumentException.class , () -> {
            calc.calculatePrice("bike" , 2000);
        });
        assertThrows(IllegalArgumentException.class , () -> {
            calc.calculatePrice("LMV" , 1600);
        });
    }

    @Test
    void testFreePeriod() {
        ParkingCalculator calc = new ParkingCalculator();
        //This tests if minutes are 0 then what happens
        assertEquals(0.0 ,calc.calculatePrice("Car", 15));
        assertEquals(0.0 , calc.calculatePrice("Truck", 0));
        assertEquals(0.0, calc.calculatePrice("bike", 12));
        assertEquals(0.0, calc.calculatePrice("LMV", 10));
    }

    @Test 
    void testonemingreater (){
        ParkingCalculator calc = new ParkingCalculator();
        //This will test if the amount of 16 min is what 
        assertEquals(3 , calc.calculatePrice("car", 16));
        assertEquals(5.0 , calc.calculatePrice("Truck", 16));
        assertEquals(2.0 , calc.calculatePrice("bike", 16));
        assertEquals(4.0 , calc.calculatePrice("LMV", 16));
    }

    @Test
    void testneagtivetime () {
        ParkingCalculator calc = new ParkingCalculator();
        // this swill test negative time 
        assertThrows(IllegalArgumentException.class , () ->{
            calc.calculatePrice("car",-6);
        });

        assertThrows(IllegalArgumentException.class , () ->{
            calc.calculatePrice("bike", -10);
        });

        assertThrows(IllegalArgumentException.class , () ->{
            calc.calculatePrice("LMV", -20);
        });

        assertThrows(IllegalArgumentException.class , () ->{
            calc.calculatePrice("Truck", -15);
        });
    }
    
    @Test 
    void testinvalidvheicaltype (){
        ParkingCalculator calc = new ParkingCalculator();
        //Tis will test what if the type of vheical is other than bike,truck and car
        assertThrows(IllegalArgumentException.class , () ->{
            calc.calculatePrice("spaceship", 17);
        });
    }

    @Test
    void nulltype () {
        ParkingCalculator calc = new ParkingCalculator();
        // this will test null pionter error
        assertThrows(IllegalArgumentException.class , () ->{
            calc.calculatePrice(null,17);
        });
    }

    @Test
    void emptytype () {
        ParkingCalculator calc = new ParkingCalculator();
        // this will test empty string error
        assertThrows(IllegalArgumentException.class , () ->{
            calc.calculatePrice("",17);
        });
    }

    @Test
    void testExact1440Minutes() {
        ParkingCalculator calc = new ParkingCalculator();
        // This will test if the minutes are exactly 1440
        assertEquals(20.0 , calc.calculatePrice("car", 1440));
        assertEquals(20.0 , calc.calculatePrice("truck", 1440));
        assertEquals(20.0 , calc.calculatePrice("bike", 1440));
        assertEquals(20.0 , calc.calculatePrice("LMV", 1440));
    }
}