package Scenario3;

// AnytownTest.java
public class AnytownTest {

    public static void main(String[] args) {

        // Buildings
        Building b1 = new Building();
        b1.setAddress("3 High Street");
        b1.setOwner("Smith’s Newsagent");

        Building b2 = new Building("27 Main Street", "Rex Dog Grooming");
        Building b3 = new Building("18 Low Street", "Mary Jones");

        System.out.println(b1); System.out.println(b2); System.out.println(b3);

        // Houses (use each constructor at least once)
        House h1 = new House();
        h1.setAddress("12 High Street");
        h1.setOwner("Ali Khan");
        h1.setNumBedrooms(3);
        h1.setHasGarage(true);

        House h2 = new House("5 Low Street", "Mary Jones", 2, false);

        System.out.println(h1); System.out.println(h2);

        // Shops (use each constructor at least once)
        Shop s1 = new Shop();
        s1.setAddress("2 Main Street");
        s1.setOwner("Corner Cafe");
        s1.setNumEmployees(6);
        s1.setAverageTurnover(12000);

        Shop s2 = new Shop("30 Main Street", "Tech Repairs", 3, 8000);

        System.out.println(s1); System.out.println(s2);

        // Final message (as required)
        System.out.println();
        System.out.println("There are a total of " + Building.getNumBuildings()
                + " buildings of which " + House.getNumHouses()
                + " are houses and " + Shop.getNumShops()
                + " are shops");
    }
}

