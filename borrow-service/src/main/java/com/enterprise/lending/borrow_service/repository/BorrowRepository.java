package com.enterprise.lending.borrow_service.repository;

import com.enterprise.lending.borrow_service.entity.BorrowRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BorrowRepository extends JpaRepository<BorrowRecord,Long> {

}
