public class Gadget {
    private String model;
    private double price;
    private int weight;
    private String size;

    // Constructor to initialize all four attributes [cite: 53]
    public Gadget(String model, double price, int weight, String size) {
        this.model = model;
        this.price = price;
        this.weight = weight;
        this.size = size;
    }

    // Accessor methods [cite: 53]
    public String getModel() { return model; }
    public double getPrice() { return price; }
    public int getWeight() { return weight; }
    public String getSize() { return size; }

    // Display method for annotated output [cite: 54]
    public void display() {
        System.out.println("Model: " + model);
        System.out.println("Price: £" + price);
        System.out.println("Weight: " + weight + "g");
        System.out.println("Size: " + size);
    }
}