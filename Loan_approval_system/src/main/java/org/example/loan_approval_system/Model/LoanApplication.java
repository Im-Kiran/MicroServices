package org.example.loan_approval_system.Model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
@Entity
@Data
public class LoanApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String applicantName;
    private String email;
    private BigDecimal loanAmount;
    private Integer creditScore;
    private BigDecimal annualIncome;

    @Enumerated(EnumType.STRING)
    private LoanStatus status;

    // We'll create this Enum next
}
