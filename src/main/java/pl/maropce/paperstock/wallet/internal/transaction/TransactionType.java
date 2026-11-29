package pl.maropce.paperstock.wallet.internal.transaction;

public enum TransactionType {
    DEPOSIT,
    WITHDRAWAL,

    ORDER_BUY,
    ORDER_SELL,
    ORDER_RESERVE,
    ORDER_RELEASE_RESERVED,
    ORDER_DEDUCT_RESERVED,
}
