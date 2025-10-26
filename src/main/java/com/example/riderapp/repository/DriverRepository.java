package com.example.riderapp.repository;



import com.example.riderapp.entity.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface DriverRepository extends JpaRepository<Driver, Long> {
    Optional<Driver> findByUserId(Long userId);
    Optional<Driver> findByLicenseNumber(String licenseNumber);
    List<Driver> findByIsAvailable(Boolean isAvailable);

    @Query("SELECT d FROM Driver d WHERE d.isAvailable = true AND d.user.isActive = true")
    List<Driver> findAllAvailableDrivers();

    boolean existsByLicenseNumber(String licenseNumber);
}

