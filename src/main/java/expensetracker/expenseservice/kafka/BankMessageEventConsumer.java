package expensetracker.expenseservice.kafka;

import expensetracker.expenseservice.event.BankMessageEvent;
import expensetracker.expenseservice.service.ExpenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BankMessageEventConsumer {
    private final ExpenseService expenseService;

    @KafkaListener(topics = KafkaTopics.BANK_MESSAGE)
    public void consume(BankMessageEvent event) {
        expenseService.createExpenseFromEvent(event);
    }
}
