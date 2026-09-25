package expensetracker.expenseservice.controller;

import expensetracker.expenseservice.dto.request.ExpenseRequestDTO;
import expensetracker.expenseservice.dto.response.ExpenseResponseDTO;
import expensetracker.expenseservice.service.ExpenseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/expenses")
public class ExpenseController {
    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService){
        this.expenseService = expenseService;
    }

    @PostMapping
    public ResponseEntity<ExpenseResponseDTO> createExpense(@RequestBody ExpenseRequestDTO expenseRequestDTO){
        ExpenseResponseDTO response = expenseService.createExpense(expenseRequestDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{expenseId}")
    public ResponseEntity<ExpenseResponseDTO> getExpense(@PathVariable String expenseId){
        ExpenseResponseDTO response = expenseService.getExpense(expenseId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PatchMapping("/{expenseId}")
    public ResponseEntity<ExpenseResponseDTO> updateExpense(@PathVariable String expenseId, @RequestBody ExpenseRequestDTO expenseRequestDTO){
        ExpenseResponseDTO response = expenseService.updateExpense(expenseId, expenseRequestDTO);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/{expenseId}")
    public ResponseEntity<Void> deleteExpense(@PathVariable String expenseId){
        expenseService.deleteExpense(expenseId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ExpenseResponseDTO>> getExpensesByUserId(@PathVariable String userId){
        List<ExpenseResponseDTO> response = expenseService.getExpensesByUserId(userId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<ExpenseResponseDTO>> getAllExpenses(){
        List<ExpenseResponseDTO> response = expenseService.getAllExpenses();
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}
