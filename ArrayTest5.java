package MyArray4;
import java.util.Scanner;
public class ArrayTest5 {
    int[] array;
    int size;
    int count = 0;

    // Constructor – size ka qaadanaya user-ka
    ArrayTest5(int size) {
        this.size = size;
        array = new int[size];
    }

    // Hubinta duplicate (isku mid)
    boolean duplicate(int value) {
        for (int i = 0; i < count; i++) {
            if (array[i] == value) {
                return true;
            }
        }
        return false;
    }

    // 1) Ku dar xog
    void add(int value) {
        if (count == size) {
            System.out.println(" Array-gu wuu buuxsamay");
            return;
        }

        if (duplicate(value)) {
            System.out.println(" Xogtan horay ayay u jirtay (duplicate)");
            return;
        }

        array[count] = value;
        count++;
        System.out.println(" Xog si guul leh ayaa loo daray");
    }

    // 2) Ka saar xog
    void remove(int value) {
        int index = -1;

        for (int i = 0; i < count; i++) {
            if (array[i] == value) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println(" Xogtan lama helin");
            return;
        }

        for (int i = index; i < count - 1; i++) {
            array[i] = array[i + 1];
        }

        count--;
        System.out.println(" Xog waa la saaray");
    }

    // 3) Muuji dhammaan xogta
    void display() {
        if (count == 0) {
            System.out.println(" Array-gu waa madhan yahay");
            return;
        }

        System.out.print(" Xogta ku jirta array-ga: ");
        for (int i = 0; i < count; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }

    // 4) Raadi xog (Search)
    void search(int value) {
        for (int i = 0; i < count; i++) {
            if (array[i] == value) {
                System.out.println(" Xogta waa la helay → Index: " + i);
                return;
            }
        }
        System.out.println(" Xogta lama helin");
    }

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Geli size-ka array-ga: ");
        int size = sc.nextInt();

        ArrayTest5 ca = new ArrayTest5(size);

        while (true) {
            System.out.println("\n====== MENU ======");
            System.out.println("1. Add (Ku dar)");
            System.out.println("2. Remove (Ka saar)");
            System.out.println("3. Display (Muuji)");
            System.out.println("4. Search (Raadi)");
            System.out.println("5. Exit (Ka bax)");
            System.out.print("Dooro number: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Geli xogta aad ku darayso: ");
                    ca.add(sc.nextInt());
                    break;

                case 2:
                    System.out.print("Geli xogta aad ka saaraysid: ");
                    ca.remove(sc.nextInt());
                    break;

                case 3:
                    ca.display();
                    break;

                case 4:
                    System.out.print("Geli xogta aad raadinayso: ");
                    ca.search(sc.nextInt());
                    break;

                case 5:
                    System.out.println(" Bxogta waa la xiray");
                    return;

                default:
                    System.out.println("Doorasho khaldan");
            }
        }}
}

