package pl.maropce.paperstock.wallet.internal.transaction;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface WalletTransactionRepository extends JpaRepository<WalletTransaction, UUID> {

    boolean existsByReferenceId(UUID referenceId);

    boolean existsByTypeAndReferenceId(TransactionType type, UUID referenceId);
}
