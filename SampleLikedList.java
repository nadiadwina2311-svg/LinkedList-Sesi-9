package sesi_9;
import java.util.LinkedList;

public class SampleLikedList {
    public static void main(String[] args) {
        LinkedList <String> students = new LinkedList<String>();
        students.add("Arwa");
        students.add("Maryam");
        students.add("Yusuf");
        students.add("Joseph");
        students.add("Neva");

        System.out.print(students.get(2));
        System.out.print(students.size());

        for (String name:students) {
            System.out.println(name);
        }

        students.remove(3);
        for (String name:students) {
            System.out.println(name);
        }

        students.set(3,"Dalia");
        for (String name:students) {
            System.out.println(name);
        }

        students.clear();
        System.out.print(students.size());

        //Fungsi apa saja yang berubah? 
        //Tidak ada fungsi dasar yang berubah, 
        //hanya mengganti import ArrayList menjadi LinkedList 
        //dan mengganti objek ArrayList menjadi LinkedList.

        //Kapan menggunakan ArrayList dan LinkedList?
        //ArrayList digunakan ketika sering mengakses data berdasarkan index.
        //LinkedList digunakan ketika menambahkan atau menghapus data di awal dan akhir.
    }
}