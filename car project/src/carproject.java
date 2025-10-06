///Begin
/// Organize the Car's traits such as the model, brand, color, and odometer function
/// Ensure the arguments regarding the internals such as the relationship between the fuel, and odometer is valid
/// Extension of the original vehicle consisting of a Electric Vehicle
/// Organizing the EV's traits
/// Ensuring the internal arguments are valid
/// End

// Part 1: Class
public class carproject {
    private String brand;
    private String model;
    private String color;
    private int odometer;

    public carproject(String brand, String model, String color) {
        this.model = model;
        this.brand = brand;
        this.color = color;
        this.odometer = 0;
    }

    public boolean drive(int kilometers) {
        if (kilometers > 0) {
            this.odometer += kilometers;
            return true;
        }
        return false;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public String getColor() {
        return color;
    }

    public int getOdometer() {
        return odometer;
    }

    public void setColor(String color) {
        this.color = color;
    }
}

// Part 2: Internals
class InternalCombustionStuff extends carproject {
    private double kilometersPerliter;
    private double maxliters;
    private double currentliters;

    public InternalCombustionStuff(String brand, String model, String color, double kilometersPerliter, double maxliters) {
        super(brand, model, color);
        this.kilometersPerliter = kilometersPerliter;
        this.maxliters = maxliters;
        this.currentliters = 0;
    }

    public double getKilometersPerliter() {
        return kilometersPerliter;
    }

    public double getMaxliters() {
        return maxliters;
    }

    public double getCurrentliters() {
        return currentliters;
    }

    public void addGas(double litersOfGas) {
        if (litersOfGas > 0) {
            this.currentliters = Math.min(this.currentliters + litersOfGas, maxliters);
        }
    }

    @Override
    public boolean drive(int kilometers) {
        double neededfuel = kilometers / kilometersPerliter;
        if (neededfuel <= currentliters) {
            super.drive(kilometers);
            currentliters -= neededfuel;
            return true;
        } else {
            return false;
        }
    }
}

// Part 3: EV
class EV extends carproject {
    private double kilometersperKWH;
    private double maxKW;
    private double currentKW;

    public EV(String brand, String model, String color, double kilometersperKWH, double maxKW) {
        super(brand, model, color);
        this.kilometersperKWH = kilometersperKWH;
        this.maxKW = maxKW;
        this.currentKW = 0;
    }

    public double getKilometersperKWH() {
        return kilometersperKWH;
    }
    public double getMaxKW() {
        return maxKW;
    }

    public double getCurrentKW() {
        return currentKW;
    }

    public void charge(double kilowattstocharge) {
        if (kilowattstocharge > 0) {
            this.currentKW = Math.min(this.currentKW + kilowattstocharge, maxKW);
        }
    }

    @Override
    public boolean drive(int kilometers) {
        double neededenergy = kilometers / kilometersperKWH;
        if (neededenergy <= currentKW) {
            super.drive(kilometers);
            currentKW -= neededenergy;
            return true;
        } else {
            return false;
        }
    }
        }

