package com.example.riderapp.repository;


import com.example.riderapp.entity.Ride;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RideRepository extends JpaRepository<Ride, Long> {
    List<Ride> findByRiderId(Long riderId);
    List<Ride> findByDriverId(Long driverId);
    List<Ride> findByStatus(Ride.RideStatus status);

    @Query("SELECT r FROM Ride r WHERE r.status IN ('ACCEPTED', 'STARTED')")
    List<Ride> findActiveRides();
}

