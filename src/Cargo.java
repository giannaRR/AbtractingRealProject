/**
 * Represents a Cargo class with attributes such as itemName and weight.
 * @Collaborators: GitHib Copilot
 */
public class Cargo {
    private String itemName;
    private double weight;

    public Cargo(String itemName, double weight) {
        this.itemName = itemName;
        this.weight = weight;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    @Override
    public String toString() {
        return "Cargo [Item Name: " + itemName + ", Weight: " + weight + " g]";
    }
}