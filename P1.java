// jiratheep subsanor 692115009
// [your email]

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.StringTokenizer;
import java.util.Vector;

public class P1 {

    public static Vector<Student> readStudents(String fileName) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(fileName), "UTF-8");
        Vector<Student> list = new Vector<>();

        for (int i = 0; i < 7; i++) {
            if (sc.hasNextLine()) {
                sc.nextLine();
            }
        }

        while (sc.hasNextLine()) {
            String data = sc.nextLine();
            if (data.trim().isEmpty() == false) {
                StringTokenizer tokenizer = new StringTokenizer(data, ",");
                Vector<String> tok = new Vector<>();
                while (tokenizer.hasMoreElements()) {
                    tok.add(tokenizer.nextToken().trim());
                }
                if (tok.size() >= 4) {
                    String id = tok.get(1);
                    String first = tok.get(2);
                    String last = tok.get(3);
                    list.add(new Student(id, first, last));
                }
            }
        }
        sc.close();

        return list;
    }

    static void sortStudents(Vector<Student> list, String opt) {
        int n = list.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                Student a = list.get(j);
                Student b = list.get(j + 1);
                boolean swap = false;

                if (opt.equals("-n")) {
                    if (Long.parseLong(a.getId()) > Long.parseLong(b.getId())) {
                        swap = true;
                    }
                } else if (opt.equals("-f")) {
                    if (a.getFirstName().compareToIgnoreCase(b.getFirstName()) > 0) {
                        swap = true;
                    }
                } else if (opt.equals("-l")) {
                    if (a.getLastName().compareToIgnoreCase(b.getLastName()) > 0) {
                        swap = true;
                    }
                }

                if (swap == true) {
                    list.set(j, b);
                    list.set(j + 1, a);
                }
            }
        }
    }

    public static void main(String[] args) throws FileNotFoundException {
        if (args.length != 2 || (args[0].equals("-n") == false && args[0].equals("-f") == false && args[0].equals("-l") == false)) {
            System.out.println("Usage: java P1 <-n|-f|-l> <csv file>");
            return;
        }

        String opt = args[0];
        String fileName = args[1];

        Vector<Student> list = readStudents(fileName);
        sortStudents(list, opt);

        for (int i = 0; i < list.size(); i++) {
            Student s = list.get(i);
            System.out.println(s.getId() + " " + s.getFirstName() + " " + s.getLastName());
        }
    }
}
