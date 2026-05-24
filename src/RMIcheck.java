import java.rmi.Naming;

public class RMIcheck {
    public static void main(String[] args) {
        try {
            String[] names = Naming.list("rmi://localhost:2090/");
            System.out.println("Bound objects in registry:");
            for (String name : names) {
                System.out.println(name);
            }
        } catch (Exception e) {
            System.out.println("RMI registry not found or server not bound!");
            e.printStackTrace();
        }
    }
}