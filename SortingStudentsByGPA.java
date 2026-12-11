import java.util.Comparator;

public class SortingStudentsByGPA implements Comparator<Student> {
    public int compare(Student first, Student second) {
        return Double.compare(second.getGpa(), first.getGpa());
    }

    public static void quickSort(Student[] students, int low, int high,
                                 Comparator<Student> comparator) {
        if (low < high) {
            int pivot = partition(students, low, high, comparator);
            quickSort(students, low, pivot - 1, comparator);
            quickSort(students, pivot + 1, high, comparator);
        }
    }

    private static int partition(Student[] students, int low, int high,
                                 Comparator<Student> comparator) {
        Student pivot = students[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (comparator.compare(students[j], pivot) < 0) {
                i++;
                Student temp = students[i];
                students[i] = students[j];
                students[j] = temp;
            }
        }

        Student temp = students[i + 1];
        students[i + 1] = students[high];
        students[high] = temp;

        return i + 1;
    }

    public static void main(String[] args) {
        Student[] students = {
            new Student("Anna", 4.2),
            new Student("Petr", 3.8),
            new Student("Maria", 4.7),
            new Student("Ivan", 4.0)
        };

        SortingStudentsByGPA comparator = new SortingStudentsByGPA();
        quickSort(students, 0, students.length - 1, comparator);

        for (Student student : students) {
            System.out.println(student);
        }
    }
}
