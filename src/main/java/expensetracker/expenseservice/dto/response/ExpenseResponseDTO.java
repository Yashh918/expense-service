package expensetracker.expenseservice.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ExpenseResponseDTO {
    private String expenseId;
    private String userId;
    private String transactionType;
    private String currency;
    private BigDecimal amount;
    private String merchant;
    private LocalDate transactionDate;
    private Instant createdAt;
    private Instant updatedAt;
}
