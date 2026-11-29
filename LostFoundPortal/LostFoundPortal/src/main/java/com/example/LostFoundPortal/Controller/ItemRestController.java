
package com.example.LostFoundPortal.Controller;

import com.example.LostFoundPortal.Model.LostItem;
import com.example.LostFoundPortal.Service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/items")
public class ItemRestController {

    @Autowired
    ItemService s;

    @GetMapping
    public List<LostItem> getAllItems() {
        return s.getAllItems();
    }

    @GetMapping("/{id}")
    public LostItem getItemById(@PathVariable int id) {
        return s.getItemById(id);
    }

    @PostMapping
    public String addItem(
            @RequestBody LostItem item,
            Authentication auth) {

        item.setReportedBy(auth.getName());
        return s.addItem(item);
    }

    @PutMapping("/{id}")
    public String updateItem(
            @PathVariable int id,
            @RequestBody LostItem item,
            Authentication auth) {

        LostItem existing = s.getItemById(id);

        if (existing == null) {
            return "No such item";
        }

        boolean admin = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        if (!admin && !existing.getReportedBy().equals(auth.getName())) {
            return "You cannot update this item";
        }

        item.setItemId(id);
        item.setReportedBy(existing.getReportedBy());

        return s.updateItem(item);
    }

    @DeleteMapping("/{id}")
    public String deleteItem(
            @PathVariable int id,
            Authentication auth) {

        LostItem item = s.getItemById(id);

        if (item == null) {
            return "No such item";
        }

        boolean admin = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        if (!admin && !item.getReportedBy().equals(auth.getName())) {
            return "You cannot delete this item";
        }

        return s.deleteItem(id);
    }
}
