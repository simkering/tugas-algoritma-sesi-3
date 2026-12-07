package mengubah_ke_linkedlist;
import java.util.LinkedList; // merubah import linkedList menggantikan arraylist

public class SampleLinkedList {
    public static void main(String[] args) {
        // berubah deklarasi objek menggunakan linkedList
        LinkedList<String> students = new LinkedList<String>();
        students.add("Arwa");
        students.add("Maryam");
        students.add("Yusuf");
        students.add("Joseph");
        students.add("Neva");

        System.out.print(students.get(2)); // fungsi sama, tapi linkedList mencari node satu per satu
        System.out.print(students.size()); // tetap sama untuk cek jumlah data

        for (String name : students) {
            System.out.println(name);
        }

        students.remove(3); // hapus node Joseph tanpa menggeser array, langsung sambung ke node Neva
        for (String name : students) {
            System.out.println(name);
        }

        students.set(3, "Dalia"); // tetap sama untuk mengganti data di index 3
        for (String name : students) {
            System.out.println(name);
        }
        
        students.clear(); // tetap sama untuk mengosongkan list
        System.out.print(students.size());
    }
}
// PENGAMATAN FUNGSI & PENGGUNAAN ARRAYLIST VS LINKEDLIST
// 1. Apa saja fungsi yang berubah?
// - Secara kode (sintaks), fungsi add(), get(), size(), remove(), set(),
//   dan clear() tidak berubah karena arrayList & linkedList sama-sama turunan
//   dari interface list. Yang berubah hanya bagian import dan deklarasi objek.
// - Secara cara kerja internal, LinkedList tidak menggeser elemen array saat
//   remove(), melainkan hanya memutus dan menyambungkan pointer node.
// - Method tambahan: linkedList punya fungsi khusus deque seperti
//   addFirst(), addLast(), removeFirst(), removeLast(), peek(), dan poll().
//   Sedangkan method seperti ensureCapacity() & trimToSize() hanya ada di ArrayList.
// 2. Kapan menggunakan arrayList vs linkedList?
// - arrayList: dipakai kalau lebih sering membaca/akses data lewat index (get/set),
//   jarang hapus/tambah data di awal atau tengah, serta butuh memori lebih hemat.
// - linkedList: Dipakai kalau sangat sering menambah/menghapus data di awal atau
//   tengah list, atau saat butuh konsep antrean/tumpukan (Queue/Stack).