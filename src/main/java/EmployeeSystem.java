public class EmployeeSystem {

    public static final double Vat_Rate = 0.21;
    public String debugMessage = "Iniciando proceso...";

    public void process(String type, String name, double salary, int years) {

        System.out.println(debugMessage);

        if (type.equals("Manager")) {
            System.out.println("Es un jefe");
        } else if (type.equals("Engineer")) {
            System.out.println("Es un ingeniero");
        }

        double net = CalculateNetSalary(salary);

        if (years > 5) {
            net = net + 100;
        }

        System.out.println("Empleado: " + name + " Salario: " + net);
    }

    private static double CalculateNetSalary(double salary) {
        double tax = salary * Vat_Rate;
        double net = salary - tax;
        return net;
    }

    public void () {
        int x = 10 + 5;
    }
}