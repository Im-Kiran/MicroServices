package org.example.loan_approval_system.Controller;
import org.example.loan_approval_system.Model.LoanApplication;
import org.example.loan_approval_system.Service.LoanApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanApplicationController {

    @Autowired
    private LoanApplicationService loanService;

    /**
     * A public endpoint for anyone to submit a new loan application.
     */
    @PostMapping("/submit")
    public ResponseEntity<LoanApplication> submitApplication(@RequestBody LoanApplication application) {
        LoanApplication submittedApp = loanService.submitApplication(application);
        return ResponseEntity.ok(submittedApp);
    }

    /**
     * An endpoint for admins to view all submitted applications.
     * (We will secure this later with Spring Security).
     */
    @GetMapping("/admin/all")
    public ResponseEntity<List<LoanApplication>> getAllApplications() {
        List<LoanApplication> applications = loanService.getAllApplications();
        return ResponseEntity.ok(applications);
    }
}
