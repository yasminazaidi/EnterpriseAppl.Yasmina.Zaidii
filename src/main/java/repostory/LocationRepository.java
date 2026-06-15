package be.enterpriseapps.ngoapp.repostory;

import be.enterpriseapps.ngoapp.model.Location;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LocationRepository extends JpaRepository<Location, Long> {
}