package org.miniprojecttwo.concurrencysafeapigateway.repository;

import org.miniprojecttwo.concurrencysafeapigateway.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}