package intersectionSystem;

import intersectionSystem.model.*;
import intersectionSystem.model.Map.Map8Intersections;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class App extends Application {
    private Pane root;
    private Map8Intersections cityMap;
    private List<Car> cars = new ArrayList<>();

    @Override
    public void start(Stage primaryStage) {
        root = new Pane();
        cityMap = new Map8Intersections();

        // Display the map background
        ImageView mapView = new ImageView(cityMap.getMapImage());
        root.getChildren().add(mapView);

        // Spawn initial cars
        spawnInitialCars(1,0, 7);
        //spawnInitialCars(10, 1,5);

        Scene scene = new Scene(root, 1500, 835);
        primaryStage.setTitle("Smart Intersection System");
        primaryStage.setScene(scene);
        primaryStage.show();

        // Start simulation loop
        startSimulation();
    }
    private void spawnInitialCars(int numCars, int entry, int exit) {
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

        Runnable task = new Runnable() {
            int carsSpawned = 0;

            @Override
            public void run() {
                if (carsSpawned < numCars) {
                    Platform.runLater(() -> spawnCar(entry, exit));
                    carsSpawned++;
                } else {
                    scheduler.shutdown(); // Stop scheduling after all cars are spawned
                }
            }
        };

        scheduler.scheduleAtFixedRate(task, 0, 1500, TimeUnit.MILLISECONDS); 
    }


    /*private void spawnInitialCars(int numCars, int entry, int exit) {
        for (int i = 0; i < numCars; i++) {
            spawnCar(entry, exit);
        }
    }*/

    private void spawnCar(int i,int a) {
        List<Entry> entries = cityMap.getEntries();
        List<Exit> exits = cityMap.getExits();
        if (entries.isEmpty() || exits.isEmpty()) return;

        Random rand = new Random();
        Entry startEntry = entries.get(i);//rand.nextInt(entries.size())
        Exit targetExit;

        do {
            targetExit = exits.get(rand.nextInt(exits.size()));
        } while (startEntry.getId() == targetExit.getId()); // Keep picking until different

        targetExit = exits.get(a);

        System.out.println("Entry: " + startEntry.getId() + ", Exit: " + targetExit.getId());

        Car car = new Car(startEntry.getDirection(), targetExit, startEntry.getNextIntersection(),cars, root);
        ImageView carView = car.getCarView();

        double toAddX=0;
        double toAddY=0;
        switch (startEntry.getDirection()) {
            case NORTH -> toAddX=-12;
            case SOUTH -> toAddX=0;
            case EAST  -> toAddY=-17;
            case WEST  -> toAddY=0;
        }
        carView.setX(startEntry.getX()+toAddX);
        carView.setY(startEntry.getY()+toAddY);
        double laneAdditionX=0;
        double laneAdditionY=0;
        if(car.getDirection()== Entry.Direction.SOUTH){
            switch (car.getLane()){
                case 1 -> laneAdditionX=18;
                case 2 -> laneAdditionX=37;
            }
        }else if(car.getDirection()== Entry.Direction.NORTH){
            switch (car.getLane()){
                case 1 -> laneAdditionX=-17;
                case 2 -> laneAdditionX=-34;
            }
        }else if(car.getDirection()== Entry.Direction.EAST){
            switch (car.getLane()){
                case 1 -> laneAdditionY=-18;
                case 2 -> laneAdditionY=-35;
            }
        }else if(car.getDirection()== Entry.Direction.WEST){
            switch (car.getLane()){
                case 1 -> laneAdditionY=16;
                case 2 -> laneAdditionY=32;
            }
        }
        carView.setX(carView.getX()+laneAdditionX);
        carView.setY(carView.getY()+laneAdditionY);


        // Rotate car to match entry direction
        switch (startEntry.getDirection()) {
            case NORTH -> carView.setRotate(0);
            case SOUTH -> carView.setRotate(180);
            case EAST  -> carView.setRotate(90);
            case WEST  -> carView.setRotate(270);
        }

        cars.add(car);
        root.getChildren().add(carView);
    }

    private void startSimulation() {
        new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(50); // Update every 50ms
                    updateWorld();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }).start();
        for(Intersection inter : cityMap.getIntersections()){
            inter.stopProcessing();
        }
    }

    private void updateWorld() {
        for (Car car : cars) {
            car.run();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
