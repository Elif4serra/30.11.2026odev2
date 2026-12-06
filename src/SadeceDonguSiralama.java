
import java.util.ArrayList;
public class SadeceDonguSiralama {
public static void main(String[] args) {
int[] sayilar = {14, 3, 27, 9, 1, 18, 6, 42, 11, 2};
ArrayList<Integer> siraliListe = new ArrayList<>();
int tur = 0;
while (tur < 10) {
for (int i = 0; i < 9; i++) {
while (sayilar[i] > sayilar[i + 1]) {
    int yedek = sayilar[i];
    sayilar[i] = sayilar[i + 1];
    sayilar[i + 1] = yedek;
}  }
tur++;}
for (int i = 0; i < 10; i++) {
    siraliListe.add(sayilar[i]);
}
for (int i = 0; i < 10; i++) {
    System.out.print(siraliListe.get(i) + " ");
}}

}


