package pl.maropce.paperstock.wallet.internal.transaction;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface WalletTransactionRepository extends JpaRepository<WalletTransaction, UUID> {

    boolean existsByTypeAndReferenceId(TransactionType type, UUID referenceId);

    @Query("""
            SELECT wt
            FROM WalletTransaction wt
            WHERE wt.walletId = :walletId
            AND wt.type IN ('DEPOSIT' , 'WITHDRAWAL')
            ORDER BY wt.createdAt DESC
            """)
    List<WalletTransaction> findDepositAndWithdrawals(@Param("walletId") UUID walletId);
}
