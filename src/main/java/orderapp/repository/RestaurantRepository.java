package orderapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import orderapp.entity.Restaurant;

public interface RestaurantRepository extends JpaRepository<Restaurant, Integer> {

}
