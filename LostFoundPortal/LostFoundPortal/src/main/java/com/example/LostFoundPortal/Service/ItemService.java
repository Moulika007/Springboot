
package com.example.LostFoundPortal.Service;

import com.example.LostFoundPortal.Model.LostItem;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class ItemService {

    List<LostItem> list = new ArrayList<>(
            Arrays.asList(
                    new LostItem(1, "Mobile Phone", "Electronics",
                            "Black Samsung mobile", "College Canteen",
                            "9876543210", "LOST", "user"),

                    new LostItem(2, "Wallet", "Personal",
                            "Brown leather wallet", "Library",
                            "9876543211", "FOUND", "admin"),

                    new LostItem(3, "ID Card", "Documents",
                            "College ID card", "Parking Area",
                            "9876543212", "LOST", "user")
            )
    );

    private final AtomicInteger nextId = new AtomicInteger(4);

    public List<LostItem> getAllItems() {
        return list;
    }

    public List<LostItem> getItemsForUser(String username, boolean admin) {
        if (admin) {
            return list;
        }

        return list.stream()
                .filter(item -> item.getReportedBy().equals(username))
                .toList();
    }

    public LostItem getItemById(int itemId) {

        int index = 0;
        boolean flag = false;

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getItemId() == itemId) {
                index = i;
                flag = true;
                break;
            }
        }

        if (!flag)
            return null;
        else
            return list.get(index);
    }

    public String addItem(LostItem item) {
        item.setItemId(nextId.getAndIncrement());
        list.add(item);
        return "Item added Successfully";
    }

    public String updateItem(LostItem item) {

        int index = 0;
        boolean flag = false;

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getItemId() == item.getItemId()) {
                index = i;
                flag = true;
                break;
            }
        }

        if (!flag)
            return "No such item";
        else {
            list.set(index, item);
            return "Item updated Successfully";
        }
    }

    public String deleteItem(int itemId) {

        int index = 0;
        boolean flag = false;

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getItemId() == itemId) {
                index = i;
                flag = true;
                break;
            }
        }

        if (!flag)
            return "No such item";
        else {
            list.remove(index);
            return "Item deleted Successfully";
        }
    }

    public List<LostItem> searchItem(String itemName) {

        List<LostItem> result = new ArrayList<>();

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getItemName()
                    .toLowerCase()
                    .contains(itemName.toLowerCase())) {

                result.add(list.get(i));
            }
        }

        return result;
    }
}
