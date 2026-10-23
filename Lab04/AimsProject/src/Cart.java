public class Cart {
    private static final int MAX_NUMBERS_ORDERED = 20;
    private DigitalVideoDisc itemsOrdered[] = new DigitalVideoDisc[MAX_NUMBERS_ORDERED];
    private int qtyOrdered;

    public boolean addDigitalVideoDisc(DigitalVideoDisc disc) {
        if (qtyOrdered == MAX_NUMBERS_ORDERED) {
            System.out.println("The disc cannot be added since the cart is already full.");
            return false;
        } 

        itemsOrdered[qtyOrdered++] = disc;
        System.out.println("The disc has been added.");
        if (qtyOrdered == MAX_NUMBERS_ORDERED - 1) {
            System.out.println("The cart is now almost full.");
        } else if (qtyOrdered == MAX_NUMBERS_ORDERED) {
            System.out.println("The cart is now full.");
        }
        return true;
    }

    /* 
    public void addDigitalVideoDisc(DigitalVideoDisc[] dvdList) {
        for (DigitalVideoDisc dvd : dvdList) {
            if (!addDigitalVideoDisc(dvd)) {
                return;
            }
        }
    }
    */

    public void addDigitalVideoDisc(DigitalVideoDisc... dvdList) {
        for (DigitalVideoDisc dvd : dvdList) {
            if (!addDigitalVideoDisc(dvd)) {
                return;
            }
        }
    }

    public void addDigitalVideoDisc(DigitalVideoDisc dvd1, DigitalVideoDisc dvd2) {
        addDigitalVideoDisc(dvd1);
        addDigitalVideoDisc(dvd2);
    }

    public void removeDigitalVideoDisc(DigitalVideoDisc disc) {
        DigitalVideoDisc oldItemOrdered[] = itemsOrdered;
        itemsOrdered = new DigitalVideoDisc[MAX_NUMBERS_ORDERED];
        int count = 0;
        boolean found = false;

        for (int i = 0; i < qtyOrdered; i++) {
            if (!oldItemOrdered[i].equals(disc)) {
                itemsOrdered[count++] = oldItemOrdered[i];
            } else {
                found = true;
            }
        }

        qtyOrdered = count;
        if (found) {
            System.out.println("Removed");
        } else {
            System.out.println("Not found");
        }
    }

    public float totalCost() {
        float cost = 0.0f;
        for (int i = 0; i < qtyOrdered; i++) {
            cost += itemsOrdered[i].getCost();
        }
        return cost;
    }

    public void display() {
        for (int i = 0; i < qtyOrdered; i++) {
            System.out.printf("%d. %s - %f%n", i + 1, itemsOrdered[i].getTitle(), itemsOrdered[i].getCost());
        }
        System.out.println("Total cost is: " + totalCost());
    }
}
