package expensetracker.expenseservice.mapper;

import expensetracker.expenseservice.dto.request.ExpenseRequestDTO;
import expensetracker.expenseservice.dto.response.ExpenseResponseDTO;
import expensetracker.expenseservice.entity.Expense;
import expensetracker.expenseservice.event.BankMessageEvent;
import org.springframework.stereotype.Component;

@Component
public class ExpenseMapper {
    public Expense toEntity(ExpenseRequestDTO dto){
        return Expense
                .builder()
                .userId(dto.getUserId())
                .transactionType(dto.getTransactionType())
                .currency(dto.getCurrency())
                .amount(dto.getAmount())
                .merchant(dto.getMerchant())
                .transactionDate(dto.getTransactionDate())
                .build();
    }

    public Expense toEntity(BankMessageEvent event) {
        return Expense
                .builder()
                .userId(event.getUserId())
                .transactionType(event.getTransactionType())
                .currency(event.getCurrency())
                .amount(event.getAmount())
                .merchant(event.getMerchant())
                .transactionDate(event.getTransactionDate())
                .build();
    }

    public ExpenseResponseDTO toExpenseResponseDto(Expense expense){
        return ExpenseResponseDTO
                .builder()
                .expenseId(expense.getExpenseId())
                .userId(expense.getUserId())
                .transactionType(expense.getTransactionType())
                .currency(expense.getCurrency())
                .amount(expense.getAmount())
                .merchant(expense.getMerchant())
                .transactionDate(expense.getTransactionDate())
                .createdAt(expense.getCreatedAt())
                .updatedAt(expense.getUpdatedAt())
                .build();

    }
}
