package com.hbg.quax.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Trade {

    private String symbol;
    private BigDecimal price;
    private BigDecimal quantity;
    private Side side;
    private Long timestamp;
}
