package kz.kaznu.muratHash;

public class MainApplication {
    public static void main(String[] args) {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Murat" , "+7 747 120 5514");
        phoneBook.add("Daniyal" , "+7 777 619 5055");
        phoneBook.add("Nursultan" , "+7 777 999 0376");
        phoneBook.add("Murat", "+7 708 764 9647");
        phoneBook.add("Abai", "+7 702 069 1905");
        phoneBook.add("Kiril", "7 777 131 0441");

        phoneBook.find("Murat");
        phoneBook.find("Kiril");
        phoneBook.find("Daniyal");
        phoneBook.find("Nursultan");
        phoneBook.find("Abai");

        phoneBook.containsPhoneNumber("7 777 131 0441");
        phoneBook.containsPhoneNumber("+7 702 069 1905");
        phoneBook.containsPhoneNumber("+7 708 764 9147");
        phoneBook.containsPhoneNumber("+7 708 764 9647");
    }
}
