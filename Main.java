import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<Vehicule> vehicules = new ArrayList<>();

    static Scanner scanner = new Scanner(System.in);

    static boolean running = true;

    public static void main(String[] args) {


        Vehicule car = new Vehicule(2024, "Renault", "Clio 3", "Car");

        vehicules.addFirst(car);

        Menu menu = new Menu();
        while (running) {
            menu.menu();
            String choix = scanner.nextLine().trim();


            switch (choix) {
                case "1" -> showCar();
                case "2" -> addCar();
                case "3" -> deleteCar();
                case "4" -> updateCar();
                case "5" -> closeProgram();
                default -> System.out.println("Choix invalide !");
            }
        }


    }


    private static void showCar() {
        if (vehicules.isEmpty()) {
            System.out.println("Aucune voiture dans la liste");
            return;
        }

        for (int i = 0; i < vehicules.size(); i++) {
            System.out.println("n° " + (i + 1) + " " + vehicules.get(i).details().toUpperCase());
        }


    }

    private static void addCar() {
        int year = readInt("Veuillez choisir l'année : ");
        System.out.println("Veuillez choisir la marque :");
        String marque = scanner.nextLine().trim();
        System.out.println("Veuillez choisir le modèle :");
        String model = scanner.nextLine().trim();
        System.out.println("Veuillez choisir le type :");
        String type = scanner.nextLine().trim();
        Vehicule car = new Vehicule(year, marque, model, type);

        vehicules.add(car);

        System.out.println(car.details().toUpperCase() + " a été ajouté");


    }

    private static void deleteCar() {
        showCar();
        if (vehicules.isEmpty()) return;

        int indexToDelete = readInt("Choisissez le numéro de la voiture à supprimer : ");


        if (indexToDelete < 1 || indexToDelete > vehicules.size()) {
            System.out.println("Numéro invalide !");
            return;
        }
        vehicules.remove(indexToDelete - 1);
        System.out.println("Voiture n°" + indexToDelete + " supprimée");
    }

    private static Vehicule showOneCar(int index) {

        return vehicules.get(index);

    }

    private static void updateCar() {
        showCar();
        if (vehicules.isEmpty()) return;
        int indexToUpdate = readInt("Choisissez le numéro de la voiture à mettre à jour : ");
        if (indexToUpdate < 1 || indexToUpdate > vehicules.size()) {
            System.out.println("Numéro invalide !");
            return;
        }
        Vehicule carToUpdate = showOneCar(indexToUpdate - 1);

        String type = carToUpdate.getType();
        String marque = carToUpdate.getMarque();
        String model = carToUpdate.getModel();
        int year = carToUpdate.getYear();
        System.out.println("Voiture sélectionnée : type: " + type + ". marque: " + marque + ". modèle: " + model + ". année: " + year);

        System.out.println("Entrez le nouveau type (laisser vide pour conserver) :");
        String newType = scanner.nextLine().trim();
        if (!newType.isEmpty()) carToUpdate.setType(newType);

        System.out.println("Entrez la nouvelle marque (laisser vide pour conserver) :");
        String newMarque = scanner.nextLine().trim();
        if (!newMarque.isEmpty()) carToUpdate.setMarque(newMarque);

        System.out.println("Entrez le nouveau modèle (laisser vide pour conserver) :");
        String newModel = scanner.nextLine().trim();
        if (!newModel.isEmpty()) carToUpdate.setModel(newModel);


        System.out.println("Entrez la nouvelle année (laisser vide pour conserver) :");
        String yearLine = scanner.nextLine().trim();
        if (!yearLine.isEmpty()) {
            try {
                int newYear = Integer.parseInt(yearLine);
                carToUpdate.setYear(newYear);
            } catch (NumberFormatException e) {
                System.out.println("Année non modifiée (entrée invalide).");
            }
        }


        System.out.println("Mise à jour effectuée.");

    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Entrée invalide. Merci d'entrer un nombre.");
            }
        }
    }


    private static void closeProgram() {
        System.out.println("Programme fermé");
        running = false;
        scanner.close();
    }

}