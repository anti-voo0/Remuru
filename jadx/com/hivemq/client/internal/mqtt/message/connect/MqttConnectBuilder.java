package com.hivemq.client.internal.mqtt.message.connect;

import com.hivemq.client.internal.mqtt.datatypes.MqttUserPropertiesImpl;
import com.hivemq.client.internal.mqtt.datatypes.MqttUserPropertiesImplBuilder;
import com.hivemq.client.internal.mqtt.message.auth.MqttSimpleAuth;
import com.hivemq.client.internal.mqtt.message.auth.MqttSimpleAuthBuilder;
import com.hivemq.client.internal.mqtt.message.connect.MqttConnectBuilder;
import com.hivemq.client.internal.mqtt.message.connect.MqttConnectRestrictionsBuilder;
import com.hivemq.client.internal.mqtt.message.publish.MqttPublish;
import com.hivemq.client.internal.mqtt.message.publish.MqttPublishBuilder;
import com.hivemq.client.internal.mqtt.message.publish.MqttWillPublish;
import com.hivemq.client.internal.mqtt.util.MqttChecks;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Checks;
import com.hivemq.client.mqtt.mqtt5.auth.Mqtt5EnhancedAuthMechanism;
import com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserProperties;
import com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserPropertiesBuilder;
import com.hivemq.client.mqtt.mqtt5.message.auth.Mqtt5SimpleAuth;
import com.hivemq.client.mqtt.mqtt5.message.auth.Mqtt5SimpleAuthBuilder;
import com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5Connect;
import com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilder;
import com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase;
import com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectRestrictions;
import com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectRestrictionsBuilder;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5Publish;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5WillPublishBuilder;
import java.util.function.Function;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MqttConnectBuilder<B extends MqttConnectBuilder<B>> {
    private boolean cleanStart;

    @Nullable
    private Mqtt5EnhancedAuthMechanism enhancedAuthMechanism;
    private int keepAlive;

    @NotNull
    private MqttConnectRestrictions restrictions;
    private long sessionExpiryInterval;

    @Nullable
    private MqttSimpleAuth simpleAuth;

    @NotNull
    private MqttUserPropertiesImpl userProperties;

    @Nullable
    private MqttWillPublish willPublish;

    public static class Default extends MqttConnectBuilder<Default> implements Mqtt5ConnectBuilder {
        public Default() {
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilder
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5Connect build() {
            return super.build();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectBuilderBase cleanStart(boolean z10) {
            return (Mqtt5ConnectBuilderBase) super.cleanStart(z10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectBuilderBase enhancedAuth(@Nullable Mqtt5EnhancedAuthMechanism mqtt5EnhancedAuthMechanism) {
            return (Mqtt5ConnectBuilderBase) super.enhancedAuth(mqtt5EnhancedAuthMechanism);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectBuilderBase keepAlive(int i10) {
            return (Mqtt5ConnectBuilderBase) super.keepAlive(i10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectBuilderBase noKeepAlive() {
            return (Mqtt5ConnectBuilderBase) super.noKeepAlive();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectBuilderBase noSessionExpiry() {
            return (Mqtt5ConnectBuilderBase) super.noSessionExpiry();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectBuilderBase restrictions(@Nullable Mqtt5ConnectRestrictions mqtt5ConnectRestrictions) {
            return (Mqtt5ConnectBuilderBase) super.restrictions(mqtt5ConnectRestrictions);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.message.connect.MqttConnectBuilder
        @NotNull
        public Default self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectBuilderBase sessionExpiryInterval(long j10) {
            return (Mqtt5ConnectBuilderBase) super.sessionExpiryInterval(j10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        public /* bridge */ /* synthetic */ Mqtt5SimpleAuthBuilder.Nested simpleAuth() {
            return super.simpleAuth();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        public /* bridge */ /* synthetic */ Mqtt5UserPropertiesBuilder.Nested userProperties() {
            return super.userProperties();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectBuilderBase willPublish(@Nullable Mqtt5Publish mqtt5Publish) {
            return (Mqtt5ConnectBuilderBase) super.willPublish(mqtt5Publish);
        }

        Default(@NotNull MqttConnect mqttConnect) {
            super(mqttConnect);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        public /* bridge */ /* synthetic */ Mqtt5ConnectRestrictionsBuilder.Nested restrictions() {
            return super.restrictions();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectBuilderBase simpleAuth(@Nullable Mqtt5SimpleAuth mqtt5SimpleAuth) {
            return (Mqtt5ConnectBuilderBase) super.simpleAuth(mqtt5SimpleAuth);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectBuilderBase userProperties(@Nullable Mqtt5UserProperties mqtt5UserProperties) {
            return (Mqtt5ConnectBuilderBase) super.userProperties(mqtt5UserProperties);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        public /* bridge */ /* synthetic */ Mqtt5WillPublishBuilder.Nested willPublish() {
            return super.willPublish();
        }
    }

    public static class Nested<P> extends MqttConnectBuilder<Nested<P>> implements Mqtt5ConnectBuilder.Nested<P> {

        @NotNull
        private final Function<? super MqttConnect, P> parentConsumer;

        public Nested(@NotNull Function<? super MqttConnect, P> function) {
            this.parentConsumer = function;
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilder.Nested
        @NotNull
        public P applyConnect() {
            return this.parentConsumer.apply(build());
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectBuilderBase cleanStart(boolean z10) {
            return (Mqtt5ConnectBuilderBase) super.cleanStart(z10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectBuilderBase enhancedAuth(@Nullable Mqtt5EnhancedAuthMechanism mqtt5EnhancedAuthMechanism) {
            return (Mqtt5ConnectBuilderBase) super.enhancedAuth(mqtt5EnhancedAuthMechanism);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectBuilderBase keepAlive(int i10) {
            return (Mqtt5ConnectBuilderBase) super.keepAlive(i10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectBuilderBase noKeepAlive() {
            return (Mqtt5ConnectBuilderBase) super.noKeepAlive();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectBuilderBase noSessionExpiry() {
            return (Mqtt5ConnectBuilderBase) super.noSessionExpiry();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectBuilderBase restrictions(@Nullable Mqtt5ConnectRestrictions mqtt5ConnectRestrictions) {
            return (Mqtt5ConnectBuilderBase) super.restrictions(mqtt5ConnectRestrictions);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.message.connect.MqttConnectBuilder
        @NotNull
        public Nested<P> self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectBuilderBase sessionExpiryInterval(long j10) {
            return (Mqtt5ConnectBuilderBase) super.sessionExpiryInterval(j10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        public /* bridge */ /* synthetic */ Mqtt5SimpleAuthBuilder.Nested simpleAuth() {
            return super.simpleAuth();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        public /* bridge */ /* synthetic */ Mqtt5UserPropertiesBuilder.Nested userProperties() {
            return super.userProperties();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectBuilderBase willPublish(@Nullable Mqtt5Publish mqtt5Publish) {
            return (Mqtt5ConnectBuilderBase) super.willPublish(mqtt5Publish);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        public /* bridge */ /* synthetic */ Mqtt5ConnectRestrictionsBuilder.Nested restrictions() {
            return super.restrictions();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectBuilderBase simpleAuth(@Nullable Mqtt5SimpleAuth mqtt5SimpleAuth) {
            return (Mqtt5ConnectBuilderBase) super.simpleAuth(mqtt5SimpleAuth);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectBuilderBase userProperties(@Nullable Mqtt5UserProperties mqtt5UserProperties) {
            return (Mqtt5ConnectBuilderBase) super.userProperties(mqtt5UserProperties);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        public /* bridge */ /* synthetic */ Mqtt5WillPublishBuilder.Nested willPublish() {
            return super.willPublish();
        }

        public Nested(@NotNull MqttConnect mqttConnect, @NotNull Function<? super MqttConnect, P> function) {
            super(mqttConnect);
            this.parentConsumer = function;
        }
    }

    public static class Send<P> extends MqttConnectBuilder<Send<P>> implements Mqtt5ConnectBuilder.Send<P> {

        @NotNull
        private final Function<? super MqttConnect, P> parentConsumer;

        public Send(@NotNull Function<? super MqttConnect, P> function) {
            this.parentConsumer = function;
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectBuilderBase cleanStart(boolean z10) {
            return (Mqtt5ConnectBuilderBase) super.cleanStart(z10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectBuilderBase enhancedAuth(@Nullable Mqtt5EnhancedAuthMechanism mqtt5EnhancedAuthMechanism) {
            return (Mqtt5ConnectBuilderBase) super.enhancedAuth(mqtt5EnhancedAuthMechanism);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectBuilderBase keepAlive(int i10) {
            return (Mqtt5ConnectBuilderBase) super.keepAlive(i10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectBuilderBase noKeepAlive() {
            return (Mqtt5ConnectBuilderBase) super.noKeepAlive();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectBuilderBase noSessionExpiry() {
            return (Mqtt5ConnectBuilderBase) super.noSessionExpiry();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectBuilderBase restrictions(@Nullable Mqtt5ConnectRestrictions mqtt5ConnectRestrictions) {
            return (Mqtt5ConnectBuilderBase) super.restrictions(mqtt5ConnectRestrictions);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.message.connect.MqttConnectBuilder
        @NotNull
        public Send<P> self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilder.Send
        @NotNull
        public P send() {
            return this.parentConsumer.apply(build());
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectBuilderBase sessionExpiryInterval(long j10) {
            return (Mqtt5ConnectBuilderBase) super.sessionExpiryInterval(j10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        public /* bridge */ /* synthetic */ Mqtt5SimpleAuthBuilder.Nested simpleAuth() {
            return super.simpleAuth();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        public /* bridge */ /* synthetic */ Mqtt5UserPropertiesBuilder.Nested userProperties() {
            return super.userProperties();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectBuilderBase willPublish(@Nullable Mqtt5Publish mqtt5Publish) {
            return (Mqtt5ConnectBuilderBase) super.willPublish(mqtt5Publish);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        public /* bridge */ /* synthetic */ Mqtt5ConnectRestrictionsBuilder.Nested restrictions() {
            return super.restrictions();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectBuilderBase simpleAuth(@Nullable Mqtt5SimpleAuth mqtt5SimpleAuth) {
            return (Mqtt5ConnectBuilderBase) super.simpleAuth(mqtt5SimpleAuth);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectBuilderBase userProperties(@Nullable Mqtt5UserProperties mqtt5UserProperties) {
            return (Mqtt5ConnectBuilderBase) super.userProperties(mqtt5UserProperties);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase
        public /* bridge */ /* synthetic */ Mqtt5WillPublishBuilder.Nested willPublish() {
            return super.willPublish();
        }
    }

    MqttConnectBuilder() {
        this.keepAlive = 60;
        this.cleanStart = true;
        this.sessionExpiryInterval = 0L;
        this.restrictions = MqttConnectRestrictions.DEFAULT;
        this.userProperties = MqttUserPropertiesImpl.NO_USER_PROPERTIES;
    }

    @NotNull
    public MqttConnect build() {
        return new MqttConnect(this.keepAlive, this.cleanStart, this.sessionExpiryInterval, this.restrictions, this.simpleAuth, this.enhancedAuthMechanism, this.willPublish, this.userProperties);
    }

    @NotNull
    public B cleanStart(boolean z10) {
        this.cleanStart = z10;
        return (B) self();
    }

    @NotNull
    public B enhancedAuth(@Nullable Mqtt5EnhancedAuthMechanism mqtt5EnhancedAuthMechanism) {
        this.enhancedAuthMechanism = mqtt5EnhancedAuthMechanism;
        return (B) self();
    }

    @NotNull
    public B keepAlive(int i10) {
        this.keepAlive = Checks.unsignedShort(i10, "Keep alive");
        return (B) self();
    }

    @NotNull
    public B noKeepAlive() {
        this.keepAlive = 0;
        return (B) self();
    }

    @NotNull
    public B noSessionExpiry() {
        this.sessionExpiryInterval = 4294967295L;
        return (B) self();
    }

    @NotNull
    public B restrictions(@Nullable Mqtt5ConnectRestrictions mqtt5ConnectRestrictions) {
        this.restrictions = (MqttConnectRestrictions) Checks.notImplemented(mqtt5ConnectRestrictions, MqttConnectRestrictions.class, "Connect restrictions");
        return (B) self();
    }

    @NotNull
    abstract B self();

    @NotNull
    public B sessionExpiryInterval(long j10) {
        this.sessionExpiryInterval = Checks.unsignedInt(j10, "Session expiry interval");
        return (B) self();
    }

    @NotNull
    public B simpleAuth(@Nullable Mqtt5SimpleAuth mqtt5SimpleAuth) {
        this.simpleAuth = (MqttSimpleAuth) Checks.notImplementedOrNull(mqtt5SimpleAuth, MqttSimpleAuth.class, "Simple auth");
        return (B) self();
    }

    @NotNull
    public B userProperties(@Nullable Mqtt5UserProperties mqtt5UserProperties) {
        this.userProperties = MqttChecks.userProperties(mqtt5UserProperties);
        return (B) self();
    }

    @NotNull
    public B willPublish(@Nullable Mqtt5Publish mqtt5Publish) {
        this.willPublish = mqtt5Publish == null ? null : ((MqttPublish) Checks.notImplemented(mqtt5Publish, MqttPublish.class, "Will publish")).asWill();
        return (B) self();
    }

    public MqttConnectRestrictionsBuilder.Nested<B> restrictions() {
        return new MqttConnectRestrictionsBuilder.Nested<>(this.restrictions, new Function() { // from class: com.hivemq.client.internal.mqtt.message.connect.a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91356a.restrictions((MqttConnectRestrictions) obj);
            }
        });
    }

    public MqttSimpleAuthBuilder.Nested<B> simpleAuth() {
        return new MqttSimpleAuthBuilder.Nested<>(new Function() { // from class: com.hivemq.client.internal.mqtt.message.connect.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91358a.simpleAuth((MqttSimpleAuth) obj);
            }
        });
    }

    public MqttUserPropertiesImplBuilder.Nested<B> userProperties() {
        return new MqttUserPropertiesImplBuilder.Nested<>(this.userProperties, new Function() { // from class: com.hivemq.client.internal.mqtt.message.connect.d
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91359a.userProperties((MqttUserPropertiesImpl) obj);
            }
        });
    }

    public MqttPublishBuilder.WillNested<B> willPublish() {
        return new MqttPublishBuilder.WillNested<>(new Function() { // from class: com.hivemq.client.internal.mqtt.message.connect.b
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91357a.willPublish((MqttWillPublish) obj);
            }
        });
    }

    MqttConnectBuilder(@NotNull MqttConnect mqttConnect) {
        this.keepAlive = 60;
        this.cleanStart = true;
        this.sessionExpiryInterval = 0L;
        this.restrictions = MqttConnectRestrictions.DEFAULT;
        this.userProperties = MqttUserPropertiesImpl.NO_USER_PROPERTIES;
        this.keepAlive = mqttConnect.getKeepAlive();
        this.cleanStart = mqttConnect.isCleanStart();
        this.sessionExpiryInterval = mqttConnect.getSessionExpiryInterval();
        this.restrictions = mqttConnect.getRestrictions();
        this.simpleAuth = mqttConnect.getRawSimpleAuth();
        this.enhancedAuthMechanism = mqttConnect.getRawEnhancedAuthMechanism();
        this.willPublish = mqttConnect.getRawWillPublish();
        this.userProperties = mqttConnect.getUserProperties();
    }
}