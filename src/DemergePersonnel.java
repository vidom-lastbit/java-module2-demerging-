import java.util.Queue;
import java.util.LinkedList;
import java.util.List;
import java.util.ArrayList;

public class DemergePersonnel {

    static class Person {
        String name;
        String gender; // "Nữ" hoặc "Nam"
        String birthDate;

        public Person(String name, String gender, String birthDate) {
            this.name = name;
            this.gender = gender;
            this.birthDate = birthDate;
        }

        @Override
        public String toString() {
            return "Ten: " + name + ", Gioi tinh: " + gender + ", Ngay sinh: " + birthDate;
        }
    }

    public static void main(String[] args) {
        
        List<Person> personnelList = new ArrayList<>();
        personnelList.add(new Person("Nguyen Van A", "Nam", "1990-01-15"));
        personnelList.add(new Person("Tran Thi B", "Nữ", "1991-03-22"));
        personnelList.add(new Person("Le Van C", "Nam", "1991-05-10"));
        personnelList.add(new Person("Pham Thi D", "Nữ", "1992-07-30"));
        personnelList.add(new Person("Hoang Van E", "Nam", "1993-11-01"));
        personnelList.add(new Person("Bui Thi F", "Nữ", "1993-12-05"));

        System.out.println("--- Danh sach goc (da sap xep theo ngay sinh) ---");
        for (Person p : personnelList) {
            System.out.println(p);
        }
        
        Queue<Person> queueNU = new LinkedList<>();
        Queue<Person> queueNAM = new LinkedList<>();

        for (Person p : personnelList) {
            if (p.gender.equals("Nữ")) {
                queueNU.add(p);
            } else if (p.gender.equals("Nam")) {
                queueNAM.add(p);
            }
        }

        List<Person> outputList = new ArrayList<>();

        while (!queueNU.isEmpty()) {
            outputList.add(queueNU.poll());
        }

        while (!queueNAM.isEmpty()) {
            outputList.add(queueNAM.poll());
        }
        
        System.out.println("\n--- Danh sach da to chuc lai (Ghi ra file output) ---");
        for (Person p : outputList) {
            System.out.println(p);
        }
    }
}