package pl.maropce.paperstock.wallet.internal;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import pl.maropce.paperstock.appUserDetails.AppUserDetails;
import pl.maropce.paperstock.wallet.internal.dto.AddFundsRequest;
import pl.maropce.paperstock.wallet.internal.dto.WalletBalanceDTO;
import pl.maropce.paperstock.wallet.internal.dto.WalletHistoryDTO;

import java.util.List;
import java.util.UUID;


@RestController
@RequestMapping("/api/wallet")
@RequiredArgsConstructor
public class WalletController {

    private final WalletService walletService;

    @GetMapping("/balance")
    public ResponseEntity<WalletBalanceDTO> getWalletBalance(
            @AuthenticationPrincipal AppUserDetails appUserDetails
    ) {
        WalletBalanceDTO wallet = walletService.getWalletBalance(appUserDetails.getAppUserId());
        return ResponseEntity.ok(wallet);
    }

    @GetMapping("/history")
    public ResponseEntity<List<WalletHistoryDTO>> getWalletHistory(
            @AuthenticationPrincipal AppUserDetails appUserDetails
    ) {

        List<WalletHistoryDTO> walletHistory = walletService.getWalletHistory(appUserDetails.getAppUserId());
        return ResponseEntity.ok(walletHistory);
    }

    @PostMapping("/add-funds")
    public ResponseEntity<Void> addFunds(
            @AuthenticationPrincipal AppUserDetails appUserDetails,
            @RequestBody AddFundsRequest amount
        ) {
        walletService.creditDeposit(appUserDetails.getAppUserId(), amount.amount(), UUID.randomUUID());
        return ResponseEntity.ok().build();
    }
}
