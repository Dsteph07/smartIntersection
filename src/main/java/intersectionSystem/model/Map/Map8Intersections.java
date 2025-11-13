package intersectionSystem.model.Map;

import intersectionSystem.model.Entry;
import intersectionSystem.model.Exit;
import intersectionSystem.model.Intersection;

import java.util.ArrayList;

import static intersectionSystem.model.Entry.Direction;

public class Map8Intersections extends Map {
    public Map8Intersections() {
        mapType=8;
        this.intersections = new ArrayList<>();
        this.entries = new ArrayList<>();
        this.exits = new ArrayList<>();
        pixelVerti=835;
        pixelHori=1500;
        String imagePath="images/map2bis.png";
        loadImage(imagePath);

        Intersection i1=new Intersection(141, 164, 242, 265);
        Intersection i2=new Intersection(517, 164, 617, 265);
        Intersection i3=new Intersection(882, 164, 982, 265);
        Intersection i4=new Intersection(1257, 164, 1358, 265 );
        Intersection i5=new Intersection(141, 553, 242, 655);
        Intersection i6=new Intersection(517, 553, 617, 655);
        Intersection i7=new Intersection(882, 553, 982, 655);
        Intersection i8=new Intersection(1257, 553, 1358, 655);



        i1.setNextIntersection(Direction.EAST, i2);
        i1.setNextIntersection(Direction.SOUTH, i5);
        i2.setNextIntersection(Direction.EAST, i3);
        i2.setNextIntersection(Direction.SOUTH, i6);
        i2.setNextIntersection(Direction.WEST, i1);
        i3.setNextIntersection(Direction.EAST, i4);
        i3.setNextIntersection(Direction.SOUTH, i7);
        i3.setNextIntersection(Direction.WEST, i2);
        i4.setNextIntersection(Direction.SOUTH, i8);
        i4.setNextIntersection(Direction.WEST, i3);
        i5.setNextIntersection(Direction.EAST, i6);
        i5.setNextIntersection(Direction.NORTH, i1);
        i6.setNextIntersection(Direction.EAST, i7);
        i6.setNextIntersection(Direction.NORTH, i2);
        i6.setNextIntersection(Direction.WEST, i5);
        i7.setNextIntersection(Direction.EAST, i8);
        i7.setNextIntersection(Direction.NORTH, i3);
        i7.setNextIntersection(Direction.WEST, i6);
        i8.setNextIntersection(Direction.NORTH, i4);
        i8.setNextIntersection(Direction.WEST, i7);




        Entry e1 =new Entry(0,266, Direction.EAST, i1,1);
        Entry e2 =new Entry(143,0, Direction.SOUTH,i1,2);
        Entry e3 =new Entry(518,0, Direction.SOUTH,i2,3);
        Entry e4 =new Entry(882,0, Direction.SOUTH,i3,4);
        Entry e5 =new Entry(1257,0, Direction.SOUTH,i4,5);
        Entry e6 =new Entry(1500,165, Direction.WEST,i4,6);
        Entry e7 =new Entry(1500,554, Direction.WEST,i8,7);
        Entry e8 =new Entry(1358,835, Direction.NORTH,i8,8);
        Entry e9 =new Entry(981,835, Direction.NORTH,i7,9);
        Entry e10 =new Entry(616,835, Direction.NORTH,i6,10);
        Entry e11 =new Entry(241,835, Direction.NORTH,i5,11);
        Entry e12 =new Entry(0,654, Direction.EAST,i5,12);



        Exit ex1 =new Exit(0,214, Direction.WEST,1);
        Exit ex2 =new Exit(191,0, Direction.NORTH,2);
        Exit ex3 =new Exit(567,0, Direction.NORTH,3);
        Exit ex4 =new Exit(932,0, Direction.NORTH,4);
        Exit ex5 =new Exit(1307,0, Direction.NORTH,5);
        Exit ex6 =new Exit(1500,214, Direction.EAST,6);
        Exit ex7 =new Exit(1500,603, Direction.EAST,7);
        Exit ex8 =new Exit(1307,835, Direction.SOUTH,8);
        Exit ex9 =new Exit(932,835, Direction.SOUTH,9);
        Exit ex10 =new Exit(567,835, Direction.SOUTH,10);
        Exit ex11 =new Exit(191,835, Direction.SOUTH,11);
        Exit ex12 =new Exit(0,603, Direction.WEST,12);


        i1.setNextExit(Direction.NORTH, ex2);
        i1.setNextExit(Direction.WEST, ex1);
        i2.setNextExit(Direction.NORTH, ex3);
        i3.setNextExit(Direction.NORTH, ex4);
        i4.setNextExit(Direction.NORTH, ex5);
        i4.setNextExit(Direction.EAST, ex6);
        i5.setNextExit(Direction.WEST, ex12);
        i5.setNextExit(Direction.SOUTH, ex11);
        i6.setNextExit(Direction.SOUTH, ex10);
        i7.setNextExit(Direction.SOUTH, ex9);
        i8.setNextExit(Direction.SOUTH, ex8);
        i8.setNextExit(Direction.EAST, ex7);



        addEntry(e1);
        addEntry(e2);
        addEntry(e3);
        addEntry(e4);
        addEntry(e5);
        addEntry(e6);
        addEntry(e7);
        addEntry(e8);
        addEntry(e9);
        addEntry(e10);
        addEntry(e11);
        addEntry(e12);

        addExit(ex1);
        addExit(ex2);
        addExit(ex3);
        addExit(ex4);
        addExit(ex5);
        addExit(ex6);
        addExit(ex7);
        addExit(ex8);
        addExit(ex9);
        addExit(ex10);
        addExit(ex11);
        addExit(ex12);

        addIntersection(i1);
        addIntersection(i2);
        addIntersection(i3);
        addIntersection(i4);
        addIntersection(i5);
        addIntersection(i6);
        addIntersection(i7);
        addIntersection(i8);
    }
}
