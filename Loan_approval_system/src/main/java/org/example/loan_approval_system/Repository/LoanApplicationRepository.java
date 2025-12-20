package org.example.loan_approval_system.Repository;

import org.example.loan_approval_system.Model.LoanApplication;

import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanApplicationRepository extends JpaRepository<LoanApplication, Long> {
}
