package be.enterpriseapps.ngoapp.repository;

import be.enterpriseapps.ngoapp.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EventRepository extends JpaRepository<Event, Long> {
    List<Event> findTop10ByOrderByIdDesc();
}
