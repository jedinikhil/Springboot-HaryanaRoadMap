package in.sp.main.dao;

import in.sp.main.model.Route;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RouteRepository extends JpaRepository<Route, Long> {
    List<Route> findByStartCityAndEndCity(String startCity, String endCity);
}
