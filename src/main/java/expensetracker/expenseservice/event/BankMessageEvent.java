package expensetracker.expenseservice.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tools.jackson.databind.PropertyNamingStrategies;
import tools.jackson.databind.annotation.JsonNaming;

import java.math.BigDecimal;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data

@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class BankMessageEvent {
    private String userId;
    private String transactionType;
    private String currency;
    private BigDecimal amount;
    private String merchant;
    private LocalDate transactionDate;
}
