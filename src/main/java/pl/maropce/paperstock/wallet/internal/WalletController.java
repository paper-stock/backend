package pl.maropce.paperstock.wallet.internal;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.maropce.paperstock.appUserDetails.AppUserDetails;
import pl.maropce.paperstock.wallet.internal.dto.WalletDTO;

@RestController
@RequestMapping("/api/wallets")
@RequiredArgsConstructor
public class WalletController {

    private final WalletService walletService;

    @GetMapping
    public ResponseEntity<WalletDTO> getWalletBalance(
            @AuthenticationPrincipal AppUserDetails appUserDetails
    ) {
        WalletDTO wallet = walletService.getWallet(appUserDetails.getAppUserId());
        return ResponseEntity.ok(wallet);
    }
}
