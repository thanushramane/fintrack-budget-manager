package com.fintrack;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
@RestController @RequestMapping("/api/transactions")
public class TransactionController {
 private final TransactionRepository records;
 public TransactionController(TransactionRepository records){this.records=records;}
 @GetMapping public List<Transaction> list(){return records.findAllByOrderByDateDescIdDesc();}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Transaction create(@Valid @RequestBody Transaction input){return records.save(input);}
 @PutMapping("/{id}") public Transaction update(@PathVariable Long id,@Valid @RequestBody Transaction input){
   Transaction row=records.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));
   row.setDescription(input.getDescription());row.setType(input.getType());row.setAmountCents(input.getAmountCents());row.setCategory(input.getCategory());row.setDate(input.getDate());return records.save(row);
 }
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void remove(@PathVariable Long id){
  Transaction row=records.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));records.delete(row);
 }
}
