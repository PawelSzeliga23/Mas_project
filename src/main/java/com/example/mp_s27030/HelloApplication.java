package com.example.mp_s27030;

import com.example.mp_s27030.Controllers.SoundTechnicianHomeView;
import com.example.mp_s27030.Model.*;
import com.example.mp_s27030.util.ObjectPlus;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        Person technician = ObjectPlus.getExtensions(Person.class).stream()
                .filter(p -> p.getSoundTechnician() != null)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No sound technician found"));
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("SoundTechnicianHomeView.fxml"));
        Parent root = fxmlLoader.load();

        SoundTechnicianHomeView controller = fxmlLoader.getController();
        controller.setTechnician(technician.getSoundTechnician());

        Scene scene = new Scene(root, 800, 800);
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.resizableProperty().setValue(Boolean.FALSE);
        stage.show();
    }

    public static void main(String[] args) {
        try {
            ObjectPlus.loadExtensions();
        } catch (FileNotFoundException e) {
            createTestData();
            try {
                ObjectPlus.saveExtensions();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        } catch (IOException | ClassNotFoundException e) {
            File file = new File("extension.ser");
            if (file.delete()) {
                System.out.println("Plik został usunięty.");
            } else {
                System.out.println("Nie udało się usunąć pliku.");
            }
            throw new RuntimeException(e);
        }
        launch();
    }
    private static void createTestData() {
        Person technician = new Person("Pawel", "Szeliga", "psel@gmail.com", "500123456");
        Person technician2 = new Person("Pawel", "Szeliga", "pseasdfl@gmail.com", "500123456");
        technician.makeSoundTechnician(50.0f, 1, LocalDateTime.now().minusMonths(6), "Audio Engineering");
        technician2.makeManager(100f, 2, LocalDateTime.now().minusMonths(12));
        technician2.makeClient(new Address("Warszawa", "00-001", "Nowowiejska", "15A", null), 10);
        technician2.changePositionToSoundTechnician("asdfasdfasf");
        System.out.println(technician2);
        Item item = new PassiveSpeaker(1, 1200.99f, "neox", "JBL", "12356123789456", ItemStatus.IN_STOCK, 80, 40, 4, "40-12000Hz", 2, new FloorStandingSpeaker(45f, 20f, 30f, 10f), true);
        Cable c1 = new Cable(1, 99.99f, "XLR Cable", "Neutrik", "SN001", ItemStatus.IN_STOCK, 10, "audio", 5.0f, "copper");
        Cable c2 = new Cable(2, 59.50f, "TRS Cable", "Hosa", "SN002", ItemStatus.IN_STOCK, 5, "audio", 3.0f, "aluminum");
        Cable c3 = new Cable(3, 120.00f, "Speakon Cable", "Monoprice", "SN003", ItemStatus.IN_STOCK, 8, "audio", 10.0f, "copper");
        Cable c4 = new Cable(4, 45.00f, "RCA Cable", "ProCo", "SN004", ItemStatus.IN_STOCK, 3, "audio", 2.5f, "silver");
        Cable c5 = new Cable(5, 150.00f, "Balanced XLR", "Mogami", "SN005", ItemStatus.IN_STOCK, 12, "audio", 7.5f, "copper");
        Amplifier a1 = new Amplifier(6, 499.99f, "Yamaha P7000S", "Yamaha", "AMP001", ItemStatus.IN_STOCK, 2, 700, List.of("XLR", "TRS"));
        Amplifier a2 = new Amplifier(7, 299.99f, "Behringer A500", "Behringer", "AMP002", ItemStatus.IN_STOCK, 1, 500, List.of("RCA", "XLR"));
        Amplifier a3 = new Amplifier(8, 799.99f, "Crown XLS1002", "Crown", "AMP003", ItemStatus.IN_STOCK, 3, 1000, List.of("XLR", "TRS"));
        Amplifier a4 = new Amplifier(9, 650.00f, "QSC GX5", "QSC", "AMP004", ItemStatus.IN_STOCK, 1, 700, List.of("XLR", "RCA"));
        Amplifier a5 = new Amplifier(10, 850.00f, "Peavey IPR2 5000", "Peavey", "AMP005", ItemStatus.IN_STOCK, 2, 1500, List.of("XLR"));
        PassiveSpeaker s1 = new PassiveSpeaker(11, 299.99f, "JBL Control 25", "JBL", "SPK001", ItemStatus.IN_STOCK, 4, 200, 8, "80Hz-20kHz", 90, new FloorStandingSpeaker(40f, 40f, 30f, 7f), true);
        PassiveSpeaker s2 = new PassiveSpeaker(12, 449.50f, "Yamaha CBR15", "Yamaha", "SPK002", ItemStatus.OUT_OF_STOCK, 0, 500, 8, "50Hz-20kHz", 96, new FloorStandingSpeaker(40f, 40f, 30f, 7f), false);
        PassiveSpeaker s3 = new PassiveSpeaker(13, 399.00f, "Electro-Voice ZLX-12", "EV", "SPK003", ItemStatus.IN_STOCK, 6, 300, 8, "55Hz-18kHz", 95, new FloorStandingSpeaker(40f, 40f, 30f, 7f), true);
        ActiveSpeaker as1 = new ActiveSpeaker(
                14, 699.99f, "Pioneer TS-WX130DA", "Pioneer", "ASPK001",
                ItemStatus.IN_STOCK, 3, 160, 4, "40Hz-200Hz", 98,
                new FloorStandingSpeaker(40f, 40f, 30f, 7f),
                "12V DC", true, a1
        );

        ActiveSpeaker as2 = new ActiveSpeaker(
                15, 799.00f, "Kenwood KSC-PSW8", "Kenwood", "ASPK002",
                ItemStatus.OUT_OF_STOCK, 0, 150, 4, "35Hz-150Hz", 95,
                new CarSpeaker(List.of("Ford Focus", "Volkswagen Golf", "BMW 3 Series")),
                "12V DC", false, a1
        );

        ActiveSpeaker as3 = new ActiveSpeaker(
                16, 599.50f, "JBL BassPro SL2", "JBL", "ASPK003",
                ItemStatus.IN_STOCK, 5, 125, 4, "35Hz-120Hz", 97,
                new FloorStandingSpeaker(40f, 40f, 30f, 7f),
                "12V DC", true, a1
        );
        Person cl1 = new Person("Anna", "Kowalska", "anna.kowalska@example.com", "500123456");
        cl1.makeClient(new Address("Warszawa", "00-001", "Nowowiejska", "15A", null), 120);

        Person cl2 = new Person("Jan", "Nowak", "jan.nowak@example.com", "501234567");
        cl2.makeClient(new Address("Kraków", "30-002", "Długa", "8", 43), 80);

        Person cl3 = new Person("Katarzyna", "Wiśniewska", "k.wisniewska@example.com", "502345678");
        cl3.makeClient(new Address("Poznań", "60-003", "Głogowska", "22", null), 150);

        Person cl4 = new Person("Marek", "Zieliński", "marek.zielinski@example.com", "503456789");
        cl4.makeClient(new Address("Wrocław", "50-004", "Legnicka", "12", null), 60);

        Person cl5 = new Person("Ewa", "Szymańska", "ewa.szymanska@example.com", "504567890");
        cl5.makeClient(new Address("Gdańsk", "80-005", "Grunwaldzka", "5", 1), 200);

        Order o1 = new Order("ORD001", "Potrzebuję systemu audio Pioneer TS-WX130DA do mojego samochodu Toyota Corolla, montaż w przestrzeni około 3x2 metry", OrderStatus.NEW, LocalDateTime.now().minusDays(5), cl1.getClient());
        Order o2 = new Order("ORD002", "Potrzebuję nagłośnienia Yamaha CBR15 do salonu o wymiarach 5x7 metrów, wysokość sufitu 2.8m, do wykorzystania 4 kolumny pasywne", OrderStatus.NEW, LocalDateTime.now().minusDays(4), cl2.getClient());
        Order o3 = new Order("ORD003", "Chcę 4 kolumny Electo-Voice ZLX-12 do małej sali konferencyjnej 6x4 metry, z mocą nominalną 300W", OrderStatus.NEW, LocalDateTime.now().minusDays(10), cl4.getClient());
        Order o4 = new Order("ORD004", "Potrzebuję wzmacniacz Crown XLS1002 i głośniki JBL Control 25 do klubu muzycznego o powierzchni 50m2", OrderStatus.NEW, LocalDateTime.now().minusDays(1), cl5.getClient());
        Order o5 = new Order("ORD005", "System audio do małego studia nagraniowego z 2 kolumnami aktywnymi Peavey IPR2 5000, pomieszczenie 4x5 metrów", OrderStatus.NEW, LocalDateTime.now().minusDays(2), cl2.getClient());
        Order o6 = new Order("ORD006", "Potrzebuję nagłośnienia na imprezę plenerową, 6 kolumn JBL BassPro SL2 i 2 wzmacniacze Behringer A500", OrderStatus.NEW, LocalDateTime.now().minusDays(3), cl3.getClient());
        Order o7 = new Order("ORD007", "4 kolumny i mikrofony do sali wykładowej 8x6 metrów, preferowane modele Yamaha CBR15", OrderStatus.NEW, LocalDateTime.now().minusDays(6), cl3.getClient());
        Order o8 = new Order("ORD008", "Nagłośnienie do restauracji o powierzchni 100m2, 8 kolumn Electo-Voice ZLX-12, wzmacniacz QSC GX5", OrderStatus.NEW, LocalDateTime.now().minusDays(7), cl1.getClient());
        Order o9 = new Order("ORD009", "System audio do samochodu terenowego Audi A4, aktywny głośnik Pioneer TS-WX130DA", OrderStatus.COMPLETED, LocalDateTime.now().minusDays(8), cl5.getClient());
        Order o10 = new Order("ORD010", "Potrzebuję kolumny aktywne i pasywne do mojego domu o powierzchni 120m2, model JBL Control 25 i wzmacniacz Yamaha P7000S", OrderStatus.NEW, LocalDateTime.now(), cl2.getClient());
    }
}