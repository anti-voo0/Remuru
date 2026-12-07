package com.hivemq.client.internal.mqtt;

import androidx.collection.n3;
import com.hivemq.client.internal.mqtt.MqttProxyConfigImplBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Checks;
import com.hivemq.client.internal.util.InetSocketAddressUtil;
import com.hivemq.client.mqtt.MqttProxyConfig;
import com.hivemq.client.mqtt.MqttProxyConfigBuilder;
import com.hivemq.client.mqtt.MqttProxyConfigBuilderBase;
import com.hivemq.client.mqtt.MqttProxyProtocol;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MqttProxyConfigImplBuilder<B extends MqttProxyConfigImplBuilder<B>> {

    @Nullable
    private InetSocketAddress address;
    private int handshakeTimeoutMs;

    @NotNull
    private Object host;

    @Nullable
    private String password;
    private int port;

    @NotNull
    private MqttProxyProtocol protocol;

    @Nullable
    private String username;

    /* JADX INFO: renamed from: com.hivemq.client.internal.mqtt.MqttProxyConfigImplBuilder$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$hivemq$client$mqtt$MqttProxyProtocol;

        static {
            int[] iArr = new int[MqttProxyProtocol.values().length];
            $SwitchMap$com$hivemq$client$mqtt$MqttProxyProtocol = iArr;
            try {
                iArr[MqttProxyProtocol.SOCKS_4.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$hivemq$client$mqtt$MqttProxyProtocol[MqttProxyProtocol.SOCKS_5.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$hivemq$client$mqtt$MqttProxyProtocol[MqttProxyProtocol.HTTP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static class Default extends MqttProxyConfigImplBuilder<Default> implements MqttProxyConfigBuilder {
        public Default() {
        }

        @Override // com.hivemq.client.mqtt.MqttProxyConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttProxyConfigBuilderBase address(@Nullable InetSocketAddress inetSocketAddress) {
            return (MqttProxyConfigBuilderBase) super.address(inetSocketAddress);
        }

        @Override // com.hivemq.client.mqtt.MqttProxyConfigBuilder
        @NotNull
        public /* bridge */ /* synthetic */ MqttProxyConfig build() {
            return super.build();
        }

        @Override // com.hivemq.client.mqtt.MqttProxyConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttProxyConfigBuilderBase handshakeTimeout(long j10, @Nullable TimeUnit timeUnit) {
            return (MqttProxyConfigBuilderBase) super.handshakeTimeout(j10, timeUnit);
        }

        @Override // com.hivemq.client.mqtt.MqttProxyConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttProxyConfigBuilderBase host(@Nullable String str) {
            return (MqttProxyConfigBuilderBase) super.host(str);
        }

        @Override // com.hivemq.client.mqtt.MqttProxyConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttProxyConfigBuilderBase password(@Nullable String str) {
            return (MqttProxyConfigBuilderBase) super.password(str);
        }

        @Override // com.hivemq.client.mqtt.MqttProxyConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttProxyConfigBuilderBase port(int i10) {
            return (MqttProxyConfigBuilderBase) super.port(i10);
        }

        @Override // com.hivemq.client.mqtt.MqttProxyConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttProxyConfigBuilderBase protocol(@Nullable MqttProxyProtocol mqttProxyProtocol) {
            return (MqttProxyConfigBuilderBase) super.protocol(mqttProxyProtocol);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.MqttProxyConfigImplBuilder
        @NotNull
        public Default self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.MqttProxyConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttProxyConfigBuilderBase username(@Nullable String str) {
            return (MqttProxyConfigBuilderBase) super.username(str);
        }

        Default(@Nullable MqttProxyConfigImpl mqttProxyConfigImpl) {
            super(mqttProxyConfigImpl);
        }

        @Override // com.hivemq.client.mqtt.MqttProxyConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttProxyConfigBuilderBase host(@Nullable InetAddress inetAddress) {
            return (MqttProxyConfigBuilderBase) super.host(inetAddress);
        }
    }

    public static class Nested<P> extends MqttProxyConfigImplBuilder<Nested<P>> implements MqttProxyConfigBuilder.Nested<P> {

        @NotNull
        private final Function<? super MqttProxyConfigImpl, P> parentConsumer;

        Nested(@Nullable MqttProxyConfigImpl mqttProxyConfigImpl, @NotNull Function<? super MqttProxyConfigImpl, P> function) {
            super(mqttProxyConfigImpl);
            this.parentConsumer = function;
        }

        @Override // com.hivemq.client.mqtt.MqttProxyConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttProxyConfigBuilderBase address(@Nullable InetSocketAddress inetSocketAddress) {
            return (MqttProxyConfigBuilderBase) super.address(inetSocketAddress);
        }

        @Override // com.hivemq.client.mqtt.MqttProxyConfigBuilder.Nested
        @NotNull
        public P applyProxyConfig() {
            return this.parentConsumer.apply(build());
        }

        @Override // com.hivemq.client.mqtt.MqttProxyConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttProxyConfigBuilderBase handshakeTimeout(long j10, @Nullable TimeUnit timeUnit) {
            return (MqttProxyConfigBuilderBase) super.handshakeTimeout(j10, timeUnit);
        }

        @Override // com.hivemq.client.mqtt.MqttProxyConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttProxyConfigBuilderBase host(@Nullable String str) {
            return (MqttProxyConfigBuilderBase) super.host(str);
        }

        @Override // com.hivemq.client.mqtt.MqttProxyConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttProxyConfigBuilderBase password(@Nullable String str) {
            return (MqttProxyConfigBuilderBase) super.password(str);
        }

        @Override // com.hivemq.client.mqtt.MqttProxyConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttProxyConfigBuilderBase port(int i10) {
            return (MqttProxyConfigBuilderBase) super.port(i10);
        }

        @Override // com.hivemq.client.mqtt.MqttProxyConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttProxyConfigBuilderBase protocol(@Nullable MqttProxyProtocol mqttProxyProtocol) {
            return (MqttProxyConfigBuilderBase) super.protocol(mqttProxyProtocol);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.MqttProxyConfigImplBuilder
        @NotNull
        public Nested<P> self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.MqttProxyConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttProxyConfigBuilderBase username(@Nullable String str) {
            return (MqttProxyConfigBuilderBase) super.username(str);
        }

        @Override // com.hivemq.client.mqtt.MqttProxyConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttProxyConfigBuilderBase host(@Nullable InetAddress inetAddress) {
            return (MqttProxyConfigBuilderBase) super.host(inetAddress);
        }
    }

    MqttProxyConfigImplBuilder() {
        this.protocol = MqttProxyConfig.DEFAULT_PROXY_PROTOCOL;
        this.host = "localhost";
        this.port = -1;
        this.handshakeTimeoutMs = 10000;
    }

    @NotNull
    private InetSocketAddress getAddress() {
        InetSocketAddress inetSocketAddress = this.address;
        if (inetSocketAddress != null) {
            return inetSocketAddress;
        }
        Object obj = this.host;
        return obj instanceof InetAddress ? new InetSocketAddress((InetAddress) this.host, getPort()) : InetSocketAddressUtil.create((String) obj, getPort());
    }

    private int getPort() {
        int i10 = this.port;
        if (i10 != -1) {
            return i10;
        }
        int i11 = AnonymousClass1.$SwitchMap$com$hivemq$client$mqtt$MqttProxyProtocol[this.protocol.ordinal()];
        if (i11 == 1 || i11 == 2) {
            return MqttProxyConfig.DEFAULT_SOCKS_PROXY_PORT;
        }
        return 80;
    }

    private void setProxyHost(@NotNull Object obj) {
        this.host = obj;
        InetSocketAddress inetSocketAddress = this.address;
        if (inetSocketAddress != null) {
            this.port = inetSocketAddress.getPort();
            this.address = null;
        }
    }

    @NotNull
    public B address(@Nullable InetSocketAddress inetSocketAddress) {
        this.address = (InetSocketAddress) Checks.notNull(inetSocketAddress, "Proxy address");
        return (B) self();
    }

    @NotNull
    public MqttProxyConfigImpl build() {
        return new MqttProxyConfigImpl(this.protocol, getAddress(), this.username, this.password, this.handshakeTimeoutMs);
    }

    @NotNull
    public B handshakeTimeout(long j10, @Nullable TimeUnit timeUnit) {
        Checks.notNull(timeUnit, "Time unit");
        this.handshakeTimeoutMs = (int) Checks.range(timeUnit.toMillis(j10), 0L, n3.f6103c, "Handshake timeout in milliseconds");
        return (B) self();
    }

    @NotNull
    public B host(@Nullable String str) {
        setProxyHost(Checks.notEmpty(str, "Proxy host"));
        return (B) self();
    }

    @NotNull
    public B password(@Nullable String str) {
        this.password = str;
        return (B) self();
    }

    @NotNull
    public B port(int i10) {
        this.port = Checks.unsignedShort(i10, "Proxy port");
        InetSocketAddress inetSocketAddress = this.address;
        if (inetSocketAddress != null) {
            InetAddress address = inetSocketAddress.getAddress();
            if (address != null) {
                this.host = address;
            } else {
                this.host = this.address.getHostString();
            }
            this.address = null;
        }
        return (B) self();
    }

    @NotNull
    public B protocol(@Nullable MqttProxyProtocol mqttProxyProtocol) {
        this.protocol = (MqttProxyProtocol) Checks.notNull(mqttProxyProtocol, "Proxy protocol");
        return (B) self();
    }

    @NotNull
    abstract B self();

    @NotNull
    public B username(@Nullable String str) {
        this.username = str;
        return (B) self();
    }

    @NotNull
    public B host(@Nullable InetAddress inetAddress) {
        setProxyHost(Checks.notNull(inetAddress, "Proxy host"));
        return (B) self();
    }

    MqttProxyConfigImplBuilder(@Nullable MqttProxyConfigImpl mqttProxyConfigImpl) {
        this.protocol = MqttProxyConfig.DEFAULT_PROXY_PROTOCOL;
        this.host = "localhost";
        this.port = -1;
        this.handshakeTimeoutMs = 10000;
        if (mqttProxyConfigImpl != null) {
            this.protocol = mqttProxyConfigImpl.getProtocol();
            this.address = mqttProxyConfigImpl.getAddress();
            this.username = mqttProxyConfigImpl.getRawUsername();
            this.password = mqttProxyConfigImpl.getRawPassword();
            this.handshakeTimeoutMs = mqttProxyConfigImpl.getHandshakeTimeoutMs();
        }
    }
}