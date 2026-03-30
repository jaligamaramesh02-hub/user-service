package user.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import user.model.User;
@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
	boolean existsByUserEmail(String userEmail);
	List<User> findByUserIdBetween(Integer id1, Integer id2);
	List<User> findByDeletedFalse();

}
