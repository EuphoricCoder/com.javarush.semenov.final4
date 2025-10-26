package com.javarush.redis;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;


@Data
@Setter
@Getter
public class Language {
    private String language;
    private Boolean isOfficial;
    private BigDecimal percentage;

    public void setOfficial(Object official) {
        isOfficial = (Boolean) official;
    }
}