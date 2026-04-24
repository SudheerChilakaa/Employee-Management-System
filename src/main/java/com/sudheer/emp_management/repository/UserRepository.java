package com.sudheer.emp_management.repository;


import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.sudheer.emp_management.entity.User;
import com.sudheer.emp_management.entity.User.Role;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
			// derived query methods
	long countByRole(Role role);
	Optional<User> findByUsername(String username);
}
