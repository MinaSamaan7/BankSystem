public class Main {
    public static void main(String[] args) {
        //  البحث عن عميل برقم الحساب فقط
        clsBankClient client1 = clsBankClient.find("A101");

        if (!client1.isEmpty()) {
            System.out.println("Client Found :-)");
            client1.print();
        } else {
            System.out.println("Client Not Found :-(");
        }

        //  البحث عن عميل برقم الحساب + PIN
        clsBankClient client2 = clsBankClient.find("A101", "1234");

        if (!client2.isEmpty()) {
            System.out.println("Client Found with PIN :-)");
            client2.print();
        } else {
            System.out.println("Wrong Account Number or PIN :-(");
        }

        //  التحقق هل العميل موجود
        System.out.println(
                "Is Client Exist? " + clsBankClient.isClientExist("A101")
        );

        //  مثال على تحديث الرصيد
        if (!client2.isEmpty()) {
            client2.setAccountBalance(
                    client2.getAccountBalance() + 1000
            );
            client2.update();
            System.out.println("Balance Updated Successfully ✔");
        }
    }
}