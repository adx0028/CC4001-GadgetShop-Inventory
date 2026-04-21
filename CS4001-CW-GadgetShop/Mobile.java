public class Mobile extends Gadget {
    private int callingCredit;

    public Mobile(String model, double price, int weight, String size, int callingCredit) {
        super(model, price, weight, size); // Pass parameters to Gadget constructor [cite: 57]
        this.callingCredit = callingCredit;
    }

    public int getCallingCredit() { return callingCredit; }

    // Add credit logic [cite: 58, 59]
    public void addCredit(int creditAmount) {
        if (creditAmount > 0) {
            callingCredit += creditAmount;
        } else {
            System.out.println("Please enter a positive amount for credit.");
        }
    }

    // Make a call logic [cite: 62, 63]
    public void makeCall(String phoneNumber, int duration) {
        if (callingCredit >= duration) {
            System.out.println("Calling " + phoneNumber + " for " + duration + " minutes.");
            callingCredit -= duration;
        } else {
            System.out.println("Insufficient credit to make the call.");
        }
    }

    @Override
    public void display() {
        super.display(); // Call Gadget's display [cite: 66]
        System.out.println("Remaining Credit: " + callingCredit + " minutes");
    }
}