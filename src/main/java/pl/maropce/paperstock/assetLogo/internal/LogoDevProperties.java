package pl.maropce.paperstock.assetLogo.internal;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "logo.dev")
record LogoDevProperties(
        String publishableKey,
        String host
) {
}
