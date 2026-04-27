package kuis;

public class kuisArray {

    public static void main(String[] args) {
        int[] age;
	age = new int[5]; 

        
        int[] nilai = {7, 3, 2, 5, 1};
        int n = nilai.length;
        float total = 0, rataRata = 0;
        //nomor 1 (Nilai Rata-rata)
        for (int i = 0; i < n; i++) {
            total += nilai[i];
            rataRata = total / n;
        }

        //nomor 2 (Nilai Tertinggi)
        int max = nilai[0];
        for (int i = 1; i < n; i++) {
            if (nilai[i] > max) {
                max = nilai[i];
            }
        }

        //nomor 3 (Nilai Terendah)
        int min = nilai[0];
        for (int i = 1; i < n; i++) {
            if (nilai[i] < min) {
                min = nilai[i];
            }
        }

        //nomor 4 (Nilai Tengah)
        int nilaiTengah = (nilai[n / 2]);

        //tampilkan array
        for (int i = 0; i < n; i++) {
            System.out.print(nilai[i] + " ");
        }
        System.out.println("");
        
        System.out.println("Rata - rata nilai : " + rataRata);
        System.out.println("Nilai Tertringgi : " + max);
        System.out.println("Nilai Terendah : " + min);
        System.out.println("Nilai Tengah : " + nilaiTengah);
    }

}
