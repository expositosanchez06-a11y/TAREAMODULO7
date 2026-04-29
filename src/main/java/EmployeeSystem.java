public class EmployeeSystem {

    public String debugMessage = "Iniciando proceso...";

    public void process(String type, String name, double salary, int years) {

        System.out.println(debugMessage);

        if (type.equals("Manager")) {
            System.out.println("Es un jefe");
        } else if (type.equals("Engineer")) {
            System.out.println("Es un ingeniero");
        }

        double tax = salary * 0.21;
        double net = salary - tax;

        if (years > 5) {
            net = net + 100;
        }

        System.out.println("Empleado: " + name + " Salario: " + net);
    }

    public void metodoInutil() {
        int x = 10 + 5;
    }
}