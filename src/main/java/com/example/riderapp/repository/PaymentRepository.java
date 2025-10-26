package com.example.riderapp.repository;



import com.example.riderapp.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    Optional<Payment> findByRideId(Long rideId);
    List<Payment> findByPaymentStatus(Payment.PaymentStatus paymentStatus);
    Optional<Payment> findByTransactionId(String transactionId);
}
