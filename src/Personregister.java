import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Personregister {
    public static void main(String[] args) throws Exception {
        List<Person> register = new ArrayList<>();

        // Personer som uppgiften sa att jag ska ha:
        register.add(new Person("Anna", 1990));
        register.add(new Person("Berit", 1955));
        register.add(new Person("Carl", 2005));
        register.add(new Person("David", 1982));

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n\n PersonRegister");
            System.out.println("1) Lägg till");
            System.out.println("2) Sök (namn)");
            System.out.println("3) Ta bort (namn)");
            System.out.println("0) Avsluta");
            System.out.print("Välj: ");

            String val = scanner.nextLine().trim();

            if (val.equals("0")) {
                break;
            }

            if (val.equals("1")) {
                läggTill(register, scanner);
            } else if (val.equals("2")) {
                sök(register, scanner);
            } else if (val.equals("3")) {
                taBort(register, scanner);
            }
        }
        scanner.close();
    }

    private static void läggTill(List<Person> register, Scanner scanner) {
        System.out.println("Namn: ");
        String namn = scanner.nextLine().trim();
        if (namn.isEmpty()) {
            System.out.println("Namn får inte vara tomt >:(");
            return;
        }

        System.out.print("Födelseår: ");
        String ärText = scanner.nextLine().trim();

        int födelseår;
        try {
            födelseår = Integer.parseInt(ärText);
        } catch (NumberFormatException e) {
            System.out.println("Måste vara heltal >:( eller så gick något annat fel idk");
            return;
        }

        register.add(new Person(namn, födelseår));
        System.out.println("Tillagd");
    }

    private static void sök(List<Person> register, Scanner scanner) {
        System.out.println("SÖK DÅ: ");
        String sök = scanner.nextLine().trim();

        Person personjäkel = hittaPerson(register, sök);

        if (personjäkel == null) {
            System.out.println("Hittade ingen");
        } else {
            System.out.println("Personjäkeln heter " + personjäkel);
        }
    }


    private static void taBort(List<Person> register, Scanner scanner) {
        System.out.println("Vad är det för namn du vill ta bort: ");
        String tabortnamn = scanner.nextLine().trim();

        if (tabortnamn == null) {
            System.out.println("Det finns ingen att ta bort!");
            return;
        }

        register.remove(tabortnamn);
        System.out.println("Vi tog bort " + tabortnamn);
    }

    private static Person hittaPerson(List<Person> register, String namn) {
        for (Person p : register) {
            if (p.getNamn().equalsIgnoreCase(namn)) {
                return p;
            }
        }
        return null;
    }
}
