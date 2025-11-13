
package intersectionSystem.model.Map;

import intersectionSystem.model.Intersection;
import intersectionSystem.model.Entry;
import intersectionSystem.model.Exit;
import javafx.scene.image.Image;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public abstract class Map {
    protected int mapType;
    protected Image mapImage;
    protected List<Intersection> intersections;
    protected List<Entry> entries;
    protected List<Exit> exits;
    protected int pixelHori;
    protected int pixelVerti;



    public void loadImage(String imagePath) {
        File file = new File(imagePath);
        if (file.exists()) {
            this.mapImage = new Image(file.toURI().toString());
        } else {
            System.err.println("Image file not found: " + imagePath);
            this.mapImage = null; // Handle missing images gracefully
        }
    }

    public int getMapType() {
        return mapType;
    }

    public void setMapType(int mapType) {
            this.mapType = mapType;
    }

    public Image getMapImage() {
        return mapImage;
    }

    public void setMapImage(String imagePath) {
        loadImage(imagePath);
    }

    public void addIntersection(Intersection intersection) {
        if (intersection != null && !intersections.contains(intersection)) {
            intersections.add(intersection);
        }
    }

    public void addEntry(Entry entry) {
        entries.add(entry);
    }

    // Add an exit point
    public void addExit(Exit exit) {
        exits.add(exit);
    }

    public List<Intersection> getIntersections() {
        return new ArrayList<>(intersections); // Return a copy to prevent modification
    }

    public List<Entry> getEntries() {
        return entries;
    }

    public List<Exit> getExits() {
        return exits;
    }

    public int getPixelHori(){
        return pixelHori;
    }
    public int getPixelVerti(){
        return pixelVerti;
    }
    @Override
    public String toString() {
        return "Map Type: " + mapType + ", Intersections: " + intersections.size() +
                ", Entries: " + entries.size() + ", Exits: " + exits.size();
    }

}

