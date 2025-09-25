package com.url.url.shortner.sb.dtos;


import java.time.LocalDate;
import java.time.LocalDateTime;

public class ClickEventDTO {
private LocalDate clickDate;
private Long count;

    // Getter and Setter for clickDate
    public LocalDate getClickDate() {
        return clickDate;
    }

    public void setClickDate(LocalDate clickDate) {
        this.clickDate = clickDate;
    }

    // Getter and Setter for count
    public Long getCount() {
        return count;
    }

    public void setCount(Long count) {
        this.count = count;
    }


}
