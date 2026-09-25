package expensetracker.expenseservice.service;

import expensetracker.expenseservice.dto.request.ExpenseRequestDTO;
import expensetracker.expenseservice.dto.response.ExpenseResponseDTO;
import expensetracker.expenseservice.entity.Expense;
import expensetracker.expenseservice.event.BankMessageEvent;
import expensetracker.expenseservice.mapper.ExpenseMapper;
import expensetracker.expenseservice.repository.ExpenseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final ExpenseMapper expenseMapper;

    public void createExpenseFromEvent(BankMessageEvent bankMessageEvent) {
        Expense expense = expenseMapper.toEntity(bankMessageEvent);
        expenseRepository.save(expense);
    }

    public ExpenseResponseDTO createExpense(ExpenseRequestDTO expenseRequestDTO) {
        Expense expense = expenseMapper.toEntity(expenseRequestDTO);
        Expense savedExpense = expenseRepository.save(expense);
        return expenseMapper.toExpenseResponseDto(savedExpense);
    }

    public ExpenseResponseDTO getExpense(String expenseId) {
        Expense expense = expenseRepository
                .findById(expenseId)
                .orElseThrow(() -> new RuntimeException("expense not found for expenseId: " + expenseId));

        return expenseMapper.toExpenseResponseDto(expense);
    }

    public List<ExpenseResponseDTO> getAllExpenses() {
        return expenseRepository
                .findAll()
                .stream()
                .map(expenseMapper::toExpenseResponseDto)
                .collect(Collectors.toList());
    }

    public List<ExpenseResponseDTO> getExpensesByUserId(String userId) {
        return expenseRepository
                .findAllByUserId(userId)
                .stream()
                .map(expenseMapper::toExpenseResponseDto)
                .collect(Collectors.toList());
    }

    public ExpenseResponseDTO updateExpense(String expenseId, ExpenseRequestDTO expenseRequestDTO){
        Expense updatedExpense = expenseRepository
                .findById(expenseId)
                .orElseThrow(() -> new RuntimeException("expense not found for expenseId: " + expenseId));

        updatedExpense.setTransactionType(expenseRequestDTO.getTransactionType());
        updatedExpense.setCurrency(expenseRequestDTO.getCurrency());
        updatedExpense.setAmount(expenseRequestDTO.getAmount());
        updatedExpense.setMerchant(expenseRequestDTO.getMerchant());
        updatedExpense.setTransactionDate(expenseRequestDTO.getTransactionDate());

        Expense savedExpense = expenseRepository.save(updatedExpense);

        return expenseMapper.toExpenseResponseDto(savedExpense);
    }

    public void deleteExpense(String expenseId) {
        Expense expense = expenseRepository
                .findById(expenseId)
                .orElseThrow(() -> new RuntimeException("expense not found for expenseId:" + expenseId));

        expenseRepository.delete(expense);
    }
}
