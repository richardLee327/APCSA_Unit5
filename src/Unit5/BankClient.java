package Unit5;

public class BankClient {
    private String name;
    private String id;
    public static final String BANK_NAME = "Bank of China";
    private String membership;

    private boolean isLocal;

    public static int totalClients = 0;

    public BankClient(String name, String id) {
//        name = name//parameter name hides the attribute name
        this.name = name;
        this.id = id;
        totalClients++;
    }

    //another constructor with boolean
    public BankClient(String name, String id, boolean isLocal, String m) {
        this(name, id); //calling a first constructor
        this.isLocal = isLocal; //this helps to avoid hiding
        membership = m;//gold, silver, bronze
    }

    public void compareClients(BankClient another) {
        System.out.println("this client has status: " + this.membership +
                " anohter client has status: " + another.membership);
    }

    //you can use static variables (functions) inside instance methods
    public void printClientInfo() {
        System.out.println("Client name: " + this.name);
        System.out.println("Client id: " + this.id);
        System.out.println("Total client: " + totalClients);
    }

    //you cannot use instance variables (methods) in static context
    public static int getTotalClients() {
//        System.out.println("Client name: " + name);
        return totalClients;
    }

    @Override
    public String toString() {
        return "The bank client. \nName: " + name + "\nID: " + id;
    }

    public static void main(String[] args) {
        BankClient bc = new BankClient("john", "12345");
        BankClient bc2 = new BankClient("Mary", "56789");
        bc.printClientInfo();
        bc.printClientInfo();

        System.out.println(BankClient.getTotalClients());

        System.out.println(bc);

        //can read, but not modify
        System.out.println(BankClient.BANK_NAME);
    }
}
