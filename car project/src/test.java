import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class test {
    class VehicleTest {
        @Test
        void testVehicleConstructorAndGetters() {
            Vehicle vehicle = new Vehicle("Toyota", "Corolla", "Red");
            assertEquals("Toyota", vehicle.getMake());
            assertEquals("Corolla", vehicle.getModel());
            assertEquals("Red", vehicle.getColor());
            assertEquals(0, vehicle.getOdometer());
        }

        @Test
        void testDriveValidDistance() {
            Vehicle vehicle = new Vehicle("Toyota", "Corolla", "Red");
            assertTrue(vehicle.drive(100));
            assertEquals(100, vehicle.getOdometer());
        }

        @Test
        void testDriveInvalidDistance() {
            Vehicle vehicle = new Vehicle("Toyota", "Corolla", "Red");
            assertFalse(vehicle.drive(-10));
            assertEquals(0, vehicle.getOdometer());
        }
    }

    class InternalCombustionEngineVehicleTest {
        @Test
        void testICEVConstructorAndGetters() {
            InternalCombustionEngineVehicle icev = new InternalCombustionEngineVehicle("Honda", "Civic", "Blue", 15, 50);
            assertEquals(15, icev.getKilometersPerLiter());
            assertEquals(50, icev.getMaxLitersInTank());
            assertEquals(0, icev.getCurrentLitersInTank());
        }

        @Test
        void testAddGasWithinLimit() {
            InternalCombustionEngineVehicle icev = new InternalCombustionEngineVehicle("Honda", "Civic", "Blue", 15, 50);
            icev.addGas(30);
            assertEquals(30, icev.getCurrentLitersInTank());
        }

        @Test
        void testAddGasExceedingLimit() {
            InternalCombustionEngineVehicle icev = new InternalCombustionEngineVehicle("Honda", "Civic", "Blue", 15, 50);
            icev.addGas(60);
            assertEquals(50, icev.getCurrentLitersInTank());
        }

        @Test
        void testDriveWithEnoughGas() {
            InternalCombustionEngineVehicle icev = new InternalCombustionEngineVehicle("Honda", "Civic", "Blue", 15, 50);
            icev.addGas(10);
            assertTrue(icev.drive(100));
            assertEquals(100, icev.getOdometer());
            assertEquals(3.33, icev.getCurrentLitersInTank(), 0.01);
        }

        @Test
        void testDriveWithoutEnoughGas() {
            InternalCombustionEngineVehicle icev = new InternalCombustionEngineVehicle("Honda", "Civic", "Blue", 15, 50);
            assertFalse(icev.drive(100));
            assertEquals(0, icev.getOdometer());
        }
    }

    class ElectricVehicleTest {
        @Test
        void testEVConstructorAndGetters() {
            ElectricVehicle ev = new ElectricVehicle("Tesla", "Model S", "White", 5, 100);
            assertEquals(5, ev.getKilometersPerKilowattHour());
            assertEquals(100, ev.getMaxKilowattsInBattery());
            assertEquals(0, ev.getCurrentKilowattsInBattery());
        }

        @Test
        void testChargeWithinLimit() {
            ElectricVehicle ev = new ElectricVehicle("Tesla", "Model S", "White", 5, 100);
            ev.charge(50);
            assertEquals(50, ev.getCurrentKilowattsInBattery());
        }

        @Test
        void testChargeExceedingLimit() {
            ElectricVehicle ev = new ElectricVehicle("Tesla", "Model S", "White", 5, 100);
            ev.charge(150);
            assertEquals(100, ev.getCurrentKilowattsInBattery());
        }

        @Test
        void testDriveWithEnoughCharge() {
            ElectricVehicle ev = new ElectricVehicle("Tesla", "Model S", "White", 5, 100);
            ev.charge(10);
            assertTrue(ev.drive(40));
            assertEquals(40, ev.getOdometer());
            assertEquals(2, ev.getCurrentKilowattsInBattery(), 0.01);
        }

@Test
void testDriveWithoutEnoughCharge() {
    ElectricVehicle ev = new ElectricVehicle("Tesla", "Model S", "White", 5, 100);
    assertFalse(ev.drive(100));
    assertEquals(0, ev.getOdometer());
}
    }

            }
