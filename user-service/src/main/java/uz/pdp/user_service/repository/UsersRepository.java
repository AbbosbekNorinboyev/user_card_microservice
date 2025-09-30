package uz.pdp.user_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import uz.pdp.user_service.entity.Users;

import java.util.List;

public interface UsersRepository extends JpaRepository<Users, Integer> {
    @Query(value = "select u.id from users u", nativeQuery = true)
    List<Integer> ids();
}