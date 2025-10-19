import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.Scanner;


public class Main {

    static ArrayList<Place> placesList = new ArrayList<>();
    static Gson gson = new GsonBuilder()
            .setPrettyPrinting().
            create();

    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner scanner = new Scanner(System.in);
        String choose = "";

        readData();
        while (!choose.equals("go out")) {
            showRecordersPlaces();
            System.out.println("""
                    Welcome to Cep Register. What do you wish?
                    1-Search to new place or add new place at placesList
                    2-See all data of specific place at list
                    3-Delete a specific register
                    4-See registers in JSON
                    5-Clean the list
                    Other thing- go out""");

            choose = scanner.nextLine();
            switch (choose) {
                case "1":
                    searchPlace(scanner);
                    break;

                case "2":
                    showDataSheetOfSpecificPlace(scanner);
                    break;
                case "3":
                    deleteSpecificRecorder(scanner);
                    break;
                case "4":
                    printJson();
                    break;
                case "5":
                    cleanData();
                    break;

                default:
                    System.out.println("Bye, Bye!");
                    choose = "go out";
                    break;
            }
            System.out.println("\n");
        }
        saveData();
        scanner.close();
    }

    static String enteringCep(Scanner scanner) {
        try {
            return Place.formatCep(scanner.nextLine());

        } catch (IllegalArgumentException e) {
            System.out.println(e + " Enter again");
            return enteringCep(scanner);
        }
    }


    static void searchPlace(Scanner scanner) throws IOException, InterruptedException {
        System.out.println("Enter the Cep of place");
        String cepSearched = enteringCep(scanner);

        String cepAddres = "https://viacep.com.br/ws/" + cepSearched + "/json";
        System.out.println(cepAddres);
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(cepAddres))
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        String json = response.body();

        if (!existError(json, response.statusCode())) {//Check if the requisition was successful
            Place place = gson.fromJson(json, Place.class);
            System.out.println(place.toString());

            if (!existPlaceAtList(place, placesList)) {
                System.out.println("Do you want add to the place searched at PlacesList? ( Enter \"yes\" to continue, and other thing to back  )");
                if (scanner.nextLine().equalsIgnoreCase("yes")) {
                    placesList.add(place);
                }
            }
        } else {
            System.out.println("This Cep doesn't exist, or is invalid");
        }
    }

    static void showRecordersPlaces() {
        if(!placesList.isEmpty()) {
            System.out.println("PlacesList:");
            for (Place place : placesList) {
                if (place != null) {
                    System.out.println(place);
                } else {
                    System.out.println("Null");
                }
            }
        }
        System.out.println();
    }

    static boolean existError(String responseBody, int responseCodeStatus) {
        return (responseCodeStatus != 200) || (responseBody.contains("\"erro\": \"true\""));
    }

    static boolean existPlaceAtList(Place placeChecked, ArrayList<Place> placesList) {
        for (Place place : placesList) {
            if (place.getCep().equals(placeChecked.getCep())) {
                System.out.println("This Cep already exist at placesList");
                return true;
            }
        }
        return false;
    }

    /// In the Future, I believe that is interesting do this search through binary search
    static void showDataSheetOfSpecificPlace(Scanner scanner) {
        System.out.print("Enter the cep of the place: ");
        String cepSearched = enteringCep(scanner);

        for (Place place : placesList) {
            if (cepSearched.equals(place.getCep())) {
                System.out.println(place.dataSheet());
                return;
            }
        }
        System.out.println("Don't exist this place at list");
    }

    static void deleteSpecificRecorder(Scanner scanner) {
        System.out.print("Enter the cep of the place that will be deleted: ");
        String cepWillBeDeleted = enteringCep(scanner);
        for (Place place : placesList) {
            if (cepWillBeDeleted.equals(place.getCep())) {
                placesList.remove(place);
                return;
            }
        }
        System.out.println("Don't exist this place at list");
    }

    static void saveData() throws IOException {
        FileWriter fileWriter = new FileWriter("CepRecorder.json");
        if (!placesList.isEmpty()) {
            fileWriter.write(gson.toJson(placesList));
            fileWriter.close();
        }
    }

    static void readData() {
        try {
            FileReader fileReader = new FileReader("CepRecorder.json");
            Type placeTypeToken = new TypeToken<ArrayList<Place>>() {}.getType();
            placesList = gson.fromJson(fileReader, placeTypeToken);
        } catch (FileNotFoundException | NullPointerException e) {
            System.out.println("There aren't any cep recovered");
        }
        if(placesList==null){
            placesList=new ArrayList<>();
            System.out.println("There aren't any cep recovered");
        }
        placesList.removeIf(place -> place==null);
    }

    static void printJson() {
        System.out.println("Printing data of the places in Json.....");
        System.out.println(gson.toJson(placesList));
    }

    static void cleanData() {
        placesList.clear();
        System.out.println("Dates erased with successful");
    }
}









