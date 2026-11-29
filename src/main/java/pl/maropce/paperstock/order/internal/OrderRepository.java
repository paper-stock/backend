package pl.maropce.paperstock.order.internal;

import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface OrderRepository extends JpaRepository<Order, UUID> {


    List<Order> findAllByOrderStatus(OrderStatus orderStatus);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<Order> findWithLockById(UUID orderId);

    List<Order> findAllByAppUserIdAndOrderStatus(UUID appUserId, OrderStatus orderStatus);
    List<Order> findAllByAppUserId(UUID appUserId);


}
