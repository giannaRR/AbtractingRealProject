/**
 * Represents an Amazon delivery van with various attributes such as cargo, speed,
 * color, length, driver, and music.
 * @Collaborators: GitHib Copilot
 */
public class AmazonVan {

    // Instance variables
    private Cargo cargo;      
    private int speed;
    private String vanColor;
    private double length;
    private String driver;
    private String music;

    /**
     * Default constructor that initializes the van with default values.
     */
    public AmazonVan() {
        this.cargo = new Cargo("Packages", 50.0);
        this.speed = 40;
        this.vanColor = "Blue";
        this.length = 4.5;
        this.driver = "Default Driver";
        this.music = "Pop";
    }

    /**
     * Constructs an AmazonVan object with the specified attributes.
     *
     * @param cargo    The Cargo object the van is carrying.
     * @param speed    The speed of the van in kilometers per hour.
     * @param vanColor The color of the van.
     * @param length   The length of the van in meters.
     * @param driver   The name of the driver.
     * @param music    The type of music playing in the van.
     */
    public AmazonVan(Cargo cargo, int speed, String vanColor, double length, String driver, String music) {
        this.cargo = cargo;
        this.speed = speed;
        this.vanColor = vanColor;
        this.length = length;
        this.driver = driver;
        this.music = music;
    }

    // --- Getters and Setters ---
    public Cargo getCargo() {
        return cargo;
    }

    public void setCargo(Cargo cargo) {
        this.cargo = cargo;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public String getVanColor() {
        return vanColor;
    }

    public void setVanColor(String vanColor) {
        this.vanColor = vanColor;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public String getDriver() {
        return driver;
    }

    public void setDriver(String driver) {
        this.driver = driver;
    }

    public String getMusic() {
        return music;
    }

    public void setMusic(String music) {
        this.music = music;
    }

    // --- Behavior Methods ---

    /** Accelerates the van by a given amount. */
    public void accelerate(int amount) {
        speed += amount;
    }

    /** Brakes the van by a given amount, not allowing speed to go below 0. */
    public void brake(int amount) {
        speed = Math.max(0, speed - amount);
    }

    /** Honks the horn. */
    public void honk() {
        System.out.println(driver + ": Honk! Honk!");
    }

    /** Plays the current music. */
    public void playMusic() {
        System.out.println(driver + " plays " + music + " music.");
    }

    /**
     * Returns a string representation of the AmazonVan object.
     */
    public String toString() {
        return "Cargo: " + cargo + ", Speed: " + speed + " mph, Color: " + vanColor +
               ", Length: " + length + "m, Driver: " + driver + ", Music: " + music;
    }
}
