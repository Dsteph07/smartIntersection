/*package intersectionSystem.model.Map;

import intersectionSystem.model.Intersection;
import intersectionSystem.model.Entry;
import intersectionSystem.model.Exit;

import java.util.ArrayList;

public class Map2Intersections extends Map{

    public Map2Intersections() {
        this.mapType = mapType;
        this.intersections = new ArrayList<>();
        this.entries = new ArrayList<>();
        this.exits = new ArrayList<>();
        String imagePath="images/road.png";
        loadImage(imagePath);

        //Intersections
        Intersection i1 = new Intersection(205, 245, 90);
        intersections.add(i1);
        Intersection i2 = new Intersection(685, 245, 90);
        intersections.add(i2);


        Entry entry1 = new Entry(5, 245, Entry.Direction.EAST);
        entries.add(entry1);

        Entry entry2 = new Entry(170, 5, Entry.Direction.SOUTH);
        entries.add(entry2);

        Entry entry3 = new Entry(650, 5, Entry.Direction.SOUTH);
        entries.add(entry3);

        Entry entry4 = new Entry(885, 200, Entry.Direction.WEST);
        entries.add(entry4);

        Entry entry5 = new Entry(695, 470, Entry.Direction.NORTH);
        entries.add(entry5);

        Entry entry6 = new Entry(215, 470, Entry.Direction.NORTH);
        entries.add(entry6);

        Exit exit1 = new Exit(5, 200);
        exits.add(exit1);
        Exit exit2 = new Exit(215, 5);
        exits.add(exit2);
        Exit exit3 = new Exit(695, 5);
        exits.add(exit3);
        Exit exit4 = new Exit(899, 245);
        exits.add(exit4);
        Exit exit5 = new Exit(650, 480);
        exits.add(exit5);
        Exit exit6 = new Exit(170, 479);
        exits.add(exit6);
    }
}*/
