public class MP3 extends Gadget {
    // Attribute to store the amount of available memory on the MP3 player
    private int availableMemory;

    // Constructor to initialize the MP3 player with its specific attributes and parent attributes
    public MP3(String model, double price, int weight, String size, int availableMemory) {
        super(model, price, weight, size); 
        this.availableMemory = availableMemory;
    }

    // Accessor method to retrieve the current available memory
    public int getAvailableMemory() { 
        return availableMemory; 
    }

    // Method to simulate downloading music by reducing available memory if sufficient space exists
    public void downloadMusic(int musicSize) {
        if (availableMemory >= musicSize) {
            availableMemory -= musicSize; // Deduct the downloaded music size from total memory
            System.out.println("Music downloaded successfully. Remaining memory: " + availableMemory + "MB");
        } else {
            // Output an error if the music size exceeds the available space
            System.out.println("Error: Not enough memory to download music.");
        }
    }

    // Method to simulate deleting music by freeing up memory space
    public void deleteMusic(int musicSize) {
        availableMemory += musicSize; // Add the deleted music size back to total memory
    }

    // Overrides the display method to show parent gadget details plus the MP3 specific memory
    @Override
    public void display() {
        super.display(); // Call the display method from the Gadget parent class
        System.out.println("Available Memory: " + availableMemory + "MB");
    }
}