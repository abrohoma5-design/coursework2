public class H2otube {
    private static int counter = 1000;

    public static int getreception() {
        return counter;
    }

    public WaterConnection(int connectionId) {
        this.connectionId = connectionId;
    }

    public static int getCounter() {
        return counter;
    }

    private int connectionId;
    private String customerName;

    public static void setcustomer(int counter) {
        WaterConnection.counter = counter;
    }

    {
        connectionId = counter++;
        System.out.println("Initializing WaterConnection with ID: " + connectionId);
    }

    public WaterConnection(String customerName) {
        this.customerName = customerName;
    }

    public int getConnectionId() {
        return connectionId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public static void main(String[] args) {
        WaterConnection wc1 = new WaterConnection("Kampala Bottlers Ltd");
        WaterConnection wc2 = new WaterConnection("Crystal Springs Co.");
        WaterConnection wc3 = new WaterConnection("BlueDrop Uganda");
        System.out.println("Connection ID: " + wc1.getConnectionId() + ", Customer: " + wc1.getCustomerName());
        System.out.println("Connection ID: " + wc2.getConnectionId() + ", Customer: " + wc2.getCustomerName());
        System.out.println("Connection ID: " + wc3.getConnectionId() + ", Customer: " + wc3.getCustomerName());
        System.out.println("thankyou for chossing our servives");
    }

    public void setConnectionId(int connectionId) {
        this.connectionId = connectionId;
    }
}
