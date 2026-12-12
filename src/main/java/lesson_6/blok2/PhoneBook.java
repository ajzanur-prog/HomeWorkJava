package lesson_6.blok2;

import java.util.*;

public class PhoneBook {
    private Map<String, List<String>> data = new HashMap<>();

    public void add(String surname, String phone) {

        data.computeIfAbsent(surname, k -> new ArrayList<>()).add(phone);
    }

    public List<String> get(String surname) {
        return data.getOrDefault(surname, Collections.emptyList());
    }
}
