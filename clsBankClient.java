import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class clsBankClient extends clsPerson {

    private String accountNumber;
    private String pinCode;
    private double accountBalance;

    // 2. الوضع: هل العميل موجود بالفعل أم فاضي

    public enum enMode {EmptyMode ,UpdateMode  }
    private enMode mode;

    public clsBankClient(enMode mode, String firstName, String lastName,
                         String email, String phone,
                         String accountNumber, String pinCode,
                         double accountBalance) {
        super(firstName, lastName, email, phone); // استدعاء الكونستركتور للكلاس الأب
        this.mode = mode;
        this.accountNumber = accountNumber;
        this.pinCode = pinCode;
        this.accountBalance = accountBalance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setPinCode(String pinCode) {
        this.pinCode = pinCode;
    }

    public String getPinCode() {
        return pinCode;
    }

    public void setAccountBalance(double accountBalance) {
        this.accountBalance = accountBalance;
    }

    public double getAccountBalance() {
        return accountBalance;
    }

    public boolean isEmpty(){
        return mode == enMode.EmptyMode;
    }

    //طباعه بيانات العميل
    public void print(){
        super.print(); // بيانات الشخص
        System.out.println("Acc. Number : " + accountNumber);
        System.out.println("PIN         : " + pinCode);
        System.out.println("Balance     : " + accountBalance);
        System.out.println("___________________\n");
    }
    // 7. تحويل سطر نصي من الملف إلى كائن عميل
    public static clsBankClient convertLineToClient(String line) {
        String[] data = line.split("#//#"); // نفس الفاصل اللي في الملف
        return new clsBankClient(
                enMode.UpdateMode,
                data[0], data[1], data[2], data[3],
                data[4], data[5],
                Double.parseDouble(data[6])
        );
    }

    // 8. تحويل كائن العميل إلى سطر نصي لحفظه في الملف
    public String convertClientToLine() {
        return getFirstName() + "#//#" + getLastName() + "#//#" +
                getEmail() + "#//#" + getPhone() + "#//#" +
                accountNumber + "#//#" + pinCode + "#//#" + accountBalance;
    }

    // 9. تحميل كل العملاء من الملف
    public static List<clsBankClient> loadClientsFromFile() {
        List<clsBankClient> clients = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader("Clients.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                clients.add(convertLineToClient(line));
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        return clients;
    }

    // 10. حفظ كل العملاء في الملف
    public static void saveClientsToFile(List<clsBankClient> clients) {
        try (PrintWriter writer = new PrintWriter(new FileWriter("Clients.txt"))) {
            for (clsBankClient client : clients) {
                writer.println(client.convertClientToLine());
            }
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }

    // 11. البحث عن عميل برقم الحساب فقط
    public static clsBankClient find(String accountNumber) {
        for (clsBankClient client : loadClientsFromFile()) {
            if (client.getAccountNumber().equals(accountNumber))
                return client;
        }
        return getEmptyClient();
    }

    // 12. البحث عن عميل برقم الحساب + PIN
    public static clsBankClient find(String accountNumber, String pinCode) {
        for (clsBankClient client : loadClientsFromFile()) {
            if (client.getAccountNumber().equals(accountNumber) && client.getPinCode().equals(pinCode))
                return client;
        }
        return getEmptyClient();
    }

    // 13. إنشاء عميل فارغ
    public static clsBankClient getEmptyClient() {
        return new clsBankClient(enMode.EmptyMode, "", "", "", "", "", "", 0);
    }

    // 14. التحقق إذا العميل موجود
    public static boolean isClientExist(String accountNumber) {
        return !find(accountNumber).isEmpty();
    }

    // 15. تحديث بيانات العميل في الملف
    public void update() {
        List<clsBankClient> clients = loadClientsFromFile();
        for (int i = 0; i < clients.size(); i++) {
            if (clients.get(i).getAccountNumber().equals(accountNumber)) {
                clients.set(i, this); // تحديث العميل
                break;
            }
        }
        saveClientsToFile(clients);
    }
}
