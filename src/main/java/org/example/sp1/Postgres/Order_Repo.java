
package org.example.sp1.Postgres;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface Order_Repo extends JpaRepository<Order_Entity, Integer> {

    Optional<Order_Entity> findByOrderId(String orderId);

}
