package org.miniprojecttwo.concurrencysafeapigateway.repository;

import org.miniprojecttwo.concurrencysafeapigateway.model.Bot;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BotRepository extends JpaRepository<Bot, Long> {
}