package Repo;

import Classes.Student;
import java.io.*;

public class StudentRepository {
    private Student[] list = new Student[100];
    private int count = 0;

    private final File file = new File("Data/students.txt");

    public StudentRepository() {
        try {
            File p = file.getParentFile();
            if (p != null) p.mkdirs();
        } catch (Exception ignored) {}
        loadFromFile();
    }

    private void loadFromFile() {
        count = 0;
        if (!file.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.length() == 0) continue;
                String[] p = line.split(",", 4);
                if (p.length < 4) continue;
                int id = Integer.parseInt(p[0].trim());
                String name = p[1].trim();
                String program = p[2].trim();
                double cgpa = Double.parseDouble(p[3].trim());
                if (count < list.length && getById(id) == null) {
                    list[count++] = new Student(id, name, program, cgpa);
                }
            }
        } catch (Exception e) {
            System.out.println("Load error: " + e.getMessage());
        }
    }

    private void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            for (int i = 0; i < count; i++) {
                pw.println(list[i].getId() + "," + list[i].getName() + "," + list[i].getProgram() + "," + list[i].getCgpa());
            }
        } catch (Exception e) {
            System.out.println("Save error: " + e.getMessage());
        }
    }

    public boolean insert(Student s) {
        if (s == null || count >= list.length) return false;
        if (getById(s.getId()) != null) return false;
        list[count++] = s;
        saveToFile();
        return true;
    }

    public boolean update(Student s) {
        if (s == null) return false;
        for (int i = 0; i < count; i++) {
            if (list[i].getId() == s.getId()) {
                list[i].setName(s.getName());
                list[i].setProgram(s.getProgram());
                list[i].setCgpa(s.getCgpa());
                saveToFile();
                return true;
            }
        }
        return false;
    }

    public boolean delete(int id) {
        for (int i = 0; i < count; i++) {
            if (list[i].getId() == id) {
                for (int j = i; j < count - 1; j++) list[j] = list[j + 1];
                list[count - 1] = null;
                count--;
                saveToFile();
                return true;
            }
        }
        return false;
    }

    public Student getById(int id) {
        for (int i = 0; i < count; i++) if (list[i].getId() == id) return list[i];
        return null;
    }

    public Student[] getAll() {
        Student[] copy = new Student[count];
        for (int i = 0; i < count; i++) copy[i] = list[i];
        return copy;
    }
}
