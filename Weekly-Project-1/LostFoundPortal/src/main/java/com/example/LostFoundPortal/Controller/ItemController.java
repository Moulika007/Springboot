
package com.example.LostFoundPortal.Controller;

import com.example.LostFoundPortal.Model.LostItem;
import com.example.LostFoundPortal.Service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ItemController {

    @Autowired
    ItemService s;

    private boolean isAdmin(Authentication auth) {
        return auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
    }

    private boolean canManage(LostItem item, Authentication auth) {
        return item != null &&
                (isAdmin(auth) ||
                        item.getReportedBy().equals(auth.getName()));
    }

    @GetMapping("/items")
    public String getAllItems(
            @RequestParam(required = false) String search,
            Authentication auth,
            Model model) {

        boolean admin = isAdmin(auth);

        if (search != null && !search.isBlank()) {
            model.addAttribute("items",
                    s.searchItem(search).stream()
                            .filter(item -> admin ||
                                    item.getReportedBy().equals(auth.getName()))
                            .toList());
        } else {
            model.addAttribute("items",
                    s.getItemsForUser(auth.getName(), admin));
        }

        model.addAttribute("username", auth.getName());
        model.addAttribute("admin", admin);

        return "items";
    }

    @GetMapping("/items/new")
    public String showForm(Model model) {
        model.addAttribute("item", new LostItem());
        return "item-form";
    }

    @PostMapping("/items")
    public String addItem(
            @ModelAttribute LostItem item,
            Authentication auth) {

        item.setReportedBy(auth.getName());
        s.addItem(item);

        return "redirect:/items";
    }

    @GetMapping("/items/{id}/edit")
    public String editItem(
            @PathVariable int id,
            Authentication auth,
            Model model) {

        LostItem item = s.getItemById(id);

        if (!canManage(item, auth)) {
            return "redirect:/items";
        }

        model.addAttribute("item", item);
        return "item-form";
    }

    @PostMapping("/items/{id}/update")
    public String updateItem(
            @PathVariable int id,
            @ModelAttribute LostItem item,
            Authentication auth) {

        LostItem existing = s.getItemById(id);

        if (!canManage(existing, auth)) {
            return "redirect:/items";
        }

        item.setItemId(id);
        item.setReportedBy(existing.getReportedBy());

        s.updateItem(item);

        return "redirect:/items";
    }

    @PostMapping("/items/{id}/delete")
    public String deleteItem(
            @PathVariable int id,
            Authentication auth) {

        LostItem item = s.getItemById(id);

        if (canManage(item, auth)) {
            s.deleteItem(id);
        }

        return "redirect:/items";
    }
}
