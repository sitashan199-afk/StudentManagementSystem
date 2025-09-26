package Auth;

import java.io.*;

public class UserAuth {
    private final File file = new File("Data/users.txt");

    public UserAuth() {
        ensureDefaultUser();
    }

    private void ensureDefaultUser() {
        try {
            File p = file.getParentFile();
            if (p != null) p.mkdirs();
            if (!file.exists()) {
                try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
                    pw.println("admin,1234");
                }
            }
        } catch (IOException e) {
            System.out.println("User file error: " + e.getMessage());
        }
    }

    public boolean login(String user, String pass) {
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",", 2);
                if (parts.length == 2) {
                    String u = parts[0].trim();
                    String pw = parts[1].trim();
                    if (user.equals(u) && pass.equals(pw)) return true;
                }
            }
        } catch (IOException e) {
            System.out.println("Login read error: " + e.getMessage());
        }
        return false;
    }
}
