package kz.kaznu.muratHash;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class PhoneBook {
    private HashMap<String, Set<String>> phoneBook = new HashMap<>();

    public void add(String name, String phoneNumber) {
        if (!phoneBook.containsKey(name))
            phoneBook.put(name, new HashSet<>());

        Set<String> phones = phoneBook.get(name);
        if (!phoneNumber.contains("+"))
            phoneNumber = "+" + phoneNumber;
        phones.add(phoneNumber);
    }

    public void find(String name) {
        if(phoneBook.containsKey((name))) {
            Set<String> phones = phoneBook.get(name);
            System.out.print(name + ": ");
            for (String phone : phones)
                System.out.printf("[%s] ", phone);
            System.out.println();
        }
    }

    public void containsPhoneNumber(String phoneNumber) {
        if (!phoneNumber.contains("+"))
            phoneNumber = "+" + phoneNumber;

        boolean isInside = false;
        for (Set<String> phones : phoneBook.values()) if(phones.contains(phoneNumber)) {
            isInside = true;
            break;
        }

        if (isInside) System.out.println(phoneNumber + " is in the phonebook.");
        else System.out.println(phoneNumber + " is not in the phonebook!");
    }
}
