package org.example.loan_approval_system.Service;


import org.example.loan_approval_system.Model.LoanApplication;
import org.example.loan_approval_system.Model.LoanStatus;
import org.example.loan_approval_system.Repository.LoanApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class LoanApplicationService {

    @Autowired
    private LoanApplicationRepository loanRepository;

    /**
     * This method handles submitting a new loan application.
     * It runs the business logic and saves the application.
     */
    public LoanApplication submitApplication(LoanApplication application) {
        // Run the business rules engine to set the initial status
        application.setStatus(processLoanRules(application));

        // Save the application to the database
        return loanRepository.save(application);
    }

    /**
     * This is our simple "business rules engine".
     * It checks the application against a set of predefined rules.
     */
    private LoanStatus processLoanRules(LoanApplication app) {
        // Rule 1: Auto-reject if credit score is too low
        if (app.getCreditScore() < 600) {
            return LoanStatus.REJECTED;
        }

        // Rule 2: Auto-reject if income is too low for the loan amount
        // (e.g., loan is more than 5 times annual income)
        BigDecimal maxLoanAmount = app.getAnnualIncome().multiply(new BigDecimal("5"));
        if (app.getLoanAmount().compareTo(maxLoanAmount) > 0) {
            return LoanStatus.REJECTED;
        }

        // Rule 3: Flag for review if credit score is borderline (600-650)
        if (app.getCreditScore() >= 600 && app.getCreditScore() < 650) {
            return LoanStatus.FLAGGED_FOR_REVIEW;
        }

        // Rule 4: Auto-approve if credit score is excellent (>750) and loan is small
        if (app.getCreditScore() > 750 && app.getLoanAmount().compareTo(new BigDecimal("50000")) < 0) {
            return LoanStatus.APPROVED;
        }

        // Default Rule: If no other rules match, send for manual review
        return LoanStatus.PENDING;
    }

    /**
     * This method is for admins to get all applications.
     */
    public List<LoanApplication> getAllApplications() {
        return loanRepository.findAll();
    }
}
