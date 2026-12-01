package pl.maropce.paperstock.assetLogo.internal;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
class LogoService {

    private final LogoDevProperties properties;

    String getLogoUrl(String symbol, int size) {
        return properties.host() + "/ticker/"
                + symbol
                + "?token="
                + properties.publishableKey()
                + "&size=" + size
                + "&format=png"
                + "&retina=true"
                + "&fallback=monogram";
    }
}
