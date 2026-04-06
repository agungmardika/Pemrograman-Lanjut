package pembelajaran;

public class LinearSearch {

    public static void main(String[] args) {
        int[] angka = {2, 6, 1, 7, 8};
        int angkaAwal = 0;

        for (int i = 0; i <= angka.length; i++) {
            angkaAwal = angka[i];
            if (angkaAwal == 7) {
                System.out.println("Anda menemukan angka 7 di index ke-" + i);
                break;
            }
        }
    }
}



        