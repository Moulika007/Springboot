
package com.example.LostFoundPortal.Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LostItem {

    private Integer itemId;
    private String itemName;
    private String category;
    private String description;
    private String location;
    private String contact;
    private String status;
    private String reportedBy;
}
