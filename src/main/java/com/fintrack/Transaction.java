package com.fintrack;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
@Entity @Table(name="transactions")
public class Transaction {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank @Size(max=100) private String description;
 @NotBlank @Pattern(regexp="INCOME|EXPENSE") private String type;
 @NotNull @Min(1) @Max(1000000000) private Long amountCents;
 @NotBlank @Size(max=40) private String category;
 @NotNull private LocalDate date;
 public Long getId(){return id;} public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public String getType(){return type;} public void setType(String v){type=v;}
 public Long getAmountCents(){return amountCents;} public void setAmountCents(Long v){amountCents=v;}
 public String getCategory(){return category;} public void setCategory(String v){category=v;}
 public LocalDate getDate(){return date;} public void setDate(LocalDate v){date=v;}
}
