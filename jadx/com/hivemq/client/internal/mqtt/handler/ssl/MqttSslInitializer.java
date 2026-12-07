package com.hivemq.client.internal.mqtt.handler.ssl;

import com.hivemq.client.internal.mqtt.MqttClientConfig;
import com.hivemq.client.internal.mqtt.MqttClientSslConfigImpl;
import com.hivemq.client.internal.shaded.io.netty.channel.Channel;
import com.hivemq.client.internal.shaded.io.netty.handler.ssl.SslContext;
import com.hivemq.client.internal.shaded.io.netty.handler.ssl.SslContextBuilder;
import com.hivemq.client.internal.shaded.io.netty.handler.ssl.SslHandler;
import com.hivemq.client.internal.shaded.io.netty.handler.ssl.SupportedCipherSuiteFilter;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.util.collections.ImmutableList;
import java.net.InetSocketAddress;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLParameters;

/* JADX INFO: loaded from: classes5.dex */
public final class MqttSslInitializer {

    @NotNull
    private static final String SSL_HANDLER_NAME = "ssl";

    private MqttSslInitializer() {
    }

    @NotNull
    static SslContext createSslContext(@NotNull MqttClientSslConfigImpl mqttClientSslConfigImpl) throws SSLException {
        ImmutableList rawProtocols = mqttClientSslConfigImpl.getRawProtocols();
        return SslContextBuilder.forClient().trustManager(mqttClientSslConfigImpl.getRawTrustManagerFactory()).keyManager(mqttClientSslConfigImpl.getRawKeyManagerFactory()).protocols(rawProtocols == null ? null : (String[]) rawProtocols.toArray(new String[0])).ciphers(mqttClientSslConfigImpl.getRawCipherSuites(), SupportedCipherSuiteFilter.INSTANCE).build();
    }

    public static void initChannel(@NotNull Channel channel, @NotNull MqttClientConfig mqttClientConfig, @NotNull MqttClientSslConfigImpl mqttClientSslConfigImpl, @NotNull Consumer<Channel> consumer, @NotNull BiConsumer<Channel, Throwable> biConsumer) {
        BiConsumer<Channel, Throwable> biConsumer2;
        Throwable th;
        InetSocketAddress serverAddress = mqttClientConfig.getCurrentTransportConfig().getServerAddress();
        try {
            SslContext currentSslContext = mqttClientConfig.getCurrentSslContext();
            if (currentSslContext == null) {
                try {
                    currentSslContext = createSslContext(mqttClientSslConfigImpl);
                    mqttClientConfig.setCurrentSslContext(currentSslContext);
                } catch (Throwable th2) {
                    th = th2;
                    biConsumer2 = biConsumer;
                    biConsumer2.accept(channel, th);
                    return;
                }
            }
            SslHandler sslHandlerNewHandler = currentSslContext.newHandler(channel.alloc(), serverAddress.getHostString(), serverAddress.getPort());
            sslHandlerNewHandler.setHandshakeTimeoutMillis(mqttClientSslConfigImpl.getHandshakeTimeoutMs());
            HostnameVerifier rawHostnameVerifier = mqttClientSslConfigImpl.getRawHostnameVerifier();
            if (rawHostnameVerifier == null) {
                SSLParameters sSLParameters = sslHandlerNewHandler.engine().getSSLParameters();
                sSLParameters.setEndpointIdentificationAlgorithm("HTTPS");
                sslHandlerNewHandler.engine().setSSLParameters(sSLParameters);
            }
            channel.pipeline().addLast("ssl", sslHandlerNewHandler).addLast("ssl.adapter", new MqttSslAdapterHandler(sslHandlerNewHandler, serverAddress.getHostString(), rawHostnameVerifier, consumer, biConsumer));
        } catch (Throwable th3) {
            biConsumer2 = biConsumer;
            th = th3;
        }
    }
}