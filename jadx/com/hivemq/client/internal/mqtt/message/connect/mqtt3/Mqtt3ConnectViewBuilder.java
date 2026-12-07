package com.hivemq.client.internal.mqtt.message.connect.mqtt3;

import com.hivemq.client.internal.mqtt.message.auth.MqttSimpleAuth;
import com.hivemq.client.internal.mqtt.message.auth.mqtt3.Mqtt3SimpleAuthView;
import com.hivemq.client.internal.mqtt.message.auth.mqtt3.Mqtt3SimpleAuthViewBuilder;
import com.hivemq.client.internal.mqtt.message.connect.MqttConnect;
import com.hivemq.client.internal.mqtt.message.connect.MqttConnectRestrictions;
import com.hivemq.client.internal.mqtt.message.connect.MqttConnectRestrictionsBuilder;
import com.hivemq.client.internal.mqtt.message.connect.mqtt3.Mqtt3ConnectViewBuilder;
import com.hivemq.client.internal.mqtt.message.publish.MqttWillPublish;
import com.hivemq.client.internal.mqtt.message.publish.mqtt3.Mqtt3PublishView;
import com.hivemq.client.internal.mqtt.message.publish.mqtt3.Mqtt3PublishViewBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Checks;
import com.hivemq.client.mqtt.mqtt3.message.auth.Mqtt3SimpleAuth;
import com.hivemq.client.mqtt.mqtt3.message.auth.Mqtt3SimpleAuthBuilder;
import com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3Connect;
import com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectBuilder;
import com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectBuilderBase;
import com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectRestrictions;
import com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectRestrictionsBuilder;
import com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3Publish;
import com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3WillPublishBuilder;
import java.util.function.Function;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Mqtt3ConnectViewBuilder<B extends Mqtt3ConnectViewBuilder<B>> {
    private boolean cleanSession;
    private int keepAliveSeconds;

    @NotNull
    private MqttConnectRestrictions restrictions;

    @Nullable
    private MqttSimpleAuth simpleAuth;

    @Nullable
    private MqttWillPublish willPublish;

    public static class Default extends Mqtt3ConnectViewBuilder<Default> implements Mqtt3ConnectBuilder {
        public Default() {
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectBuilder
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3Connect build() {
            return super.build();
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3ConnectBuilderBase cleanSession(boolean z10) {
            return (Mqtt3ConnectBuilderBase) super.cleanSession(z10);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3ConnectBuilderBase keepAlive(int i10) {
            return (Mqtt3ConnectBuilderBase) super.keepAlive(i10);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3ConnectBuilderBase noKeepAlive() {
            return (Mqtt3ConnectBuilderBase) super.noKeepAlive();
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3ConnectBuilderBase restrictions(@Nullable Mqtt3ConnectRestrictions mqtt3ConnectRestrictions) {
            return (Mqtt3ConnectBuilderBase) super.restrictions(mqtt3ConnectRestrictions);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.message.connect.mqtt3.Mqtt3ConnectViewBuilder
        @NotNull
        public Default self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectBuilderBase
        public /* bridge */ /* synthetic */ Mqtt3SimpleAuthBuilder.Nested simpleAuth() {
            return super.simpleAuth();
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3ConnectBuilderBase willPublish(@Nullable Mqtt3Publish mqtt3Publish) {
            return (Mqtt3ConnectBuilderBase) super.willPublish(mqtt3Publish);
        }

        Default(@NotNull Mqtt3ConnectView mqtt3ConnectView) {
            super(mqtt3ConnectView);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectBuilderBase
        public /* bridge */ /* synthetic */ Mqtt3ConnectRestrictionsBuilder.Nested restrictions() {
            return super.restrictions();
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3ConnectBuilderBase simpleAuth(@Nullable Mqtt3SimpleAuth mqtt3SimpleAuth) {
            return (Mqtt3ConnectBuilderBase) super.simpleAuth(mqtt3SimpleAuth);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectBuilderBase
        public /* bridge */ /* synthetic */ Mqtt3WillPublishBuilder.Nested willPublish() {
            return super.willPublish();
        }
    }

    public static class Nested<P> extends Mqtt3ConnectViewBuilder<Nested<P>> implements Mqtt3ConnectBuilder.Nested<P> {

        @NotNull
        private final Function<? super Mqtt3ConnectView, P> parentConsumer;

        public Nested(@NotNull Function<? super Mqtt3ConnectView, P> function) {
            this.parentConsumer = function;
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectBuilder.Nested
        @NotNull
        public P applyConnect() {
            return this.parentConsumer.apply(build());
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3ConnectBuilderBase cleanSession(boolean z10) {
            return (Mqtt3ConnectBuilderBase) super.cleanSession(z10);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3ConnectBuilderBase keepAlive(int i10) {
            return (Mqtt3ConnectBuilderBase) super.keepAlive(i10);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3ConnectBuilderBase noKeepAlive() {
            return (Mqtt3ConnectBuilderBase) super.noKeepAlive();
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3ConnectBuilderBase restrictions(@Nullable Mqtt3ConnectRestrictions mqtt3ConnectRestrictions) {
            return (Mqtt3ConnectBuilderBase) super.restrictions(mqtt3ConnectRestrictions);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.message.connect.mqtt3.Mqtt3ConnectViewBuilder
        @NotNull
        public Nested<P> self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectBuilderBase
        public /* bridge */ /* synthetic */ Mqtt3SimpleAuthBuilder.Nested simpleAuth() {
            return super.simpleAuth();
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3ConnectBuilderBase willPublish(@Nullable Mqtt3Publish mqtt3Publish) {
            return (Mqtt3ConnectBuilderBase) super.willPublish(mqtt3Publish);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectBuilderBase
        public /* bridge */ /* synthetic */ Mqtt3ConnectRestrictionsBuilder.Nested restrictions() {
            return super.restrictions();
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3ConnectBuilderBase simpleAuth(@Nullable Mqtt3SimpleAuth mqtt3SimpleAuth) {
            return (Mqtt3ConnectBuilderBase) super.simpleAuth(mqtt3SimpleAuth);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectBuilderBase
        public /* bridge */ /* synthetic */ Mqtt3WillPublishBuilder.Nested willPublish() {
            return super.willPublish();
        }

        public Nested(@NotNull Mqtt3ConnectView mqtt3ConnectView, @NotNull Function<? super Mqtt3ConnectView, P> function) {
            super(mqtt3ConnectView);
            this.parentConsumer = function;
        }
    }

    public static class Send<P> extends Mqtt3ConnectViewBuilder<Send<P>> implements Mqtt3ConnectBuilder.Send<P> {

        @NotNull
        private final Function<? super Mqtt3ConnectView, P> parentConsumer;

        public Send(@NotNull Function<? super Mqtt3ConnectView, P> function) {
            this.parentConsumer = function;
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3ConnectBuilderBase cleanSession(boolean z10) {
            return (Mqtt3ConnectBuilderBase) super.cleanSession(z10);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3ConnectBuilderBase keepAlive(int i10) {
            return (Mqtt3ConnectBuilderBase) super.keepAlive(i10);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3ConnectBuilderBase noKeepAlive() {
            return (Mqtt3ConnectBuilderBase) super.noKeepAlive();
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3ConnectBuilderBase restrictions(@Nullable Mqtt3ConnectRestrictions mqtt3ConnectRestrictions) {
            return (Mqtt3ConnectBuilderBase) super.restrictions(mqtt3ConnectRestrictions);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.message.connect.mqtt3.Mqtt3ConnectViewBuilder
        @NotNull
        public Send<P> self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectBuilder.Send
        @NotNull
        public P send() {
            return this.parentConsumer.apply(build());
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectBuilderBase
        public /* bridge */ /* synthetic */ Mqtt3SimpleAuthBuilder.Nested simpleAuth() {
            return super.simpleAuth();
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3ConnectBuilderBase willPublish(@Nullable Mqtt3Publish mqtt3Publish) {
            return (Mqtt3ConnectBuilderBase) super.willPublish(mqtt3Publish);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectBuilderBase
        public /* bridge */ /* synthetic */ Mqtt3ConnectRestrictionsBuilder.Nested restrictions() {
            return super.restrictions();
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3ConnectBuilderBase simpleAuth(@Nullable Mqtt3SimpleAuth mqtt3SimpleAuth) {
            return (Mqtt3ConnectBuilderBase) super.simpleAuth(mqtt3SimpleAuth);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectBuilderBase
        public /* bridge */ /* synthetic */ Mqtt3WillPublishBuilder.Nested willPublish() {
            return super.willPublish();
        }
    }

    Mqtt3ConnectViewBuilder() {
        this.keepAliveSeconds = 60;
        this.cleanSession = true;
        this.restrictions = MqttConnectRestrictions.DEFAULT;
    }

    @NotNull
    public Mqtt3ConnectView build() {
        return Mqtt3ConnectView.of(this.keepAliveSeconds, this.cleanSession, this.restrictions, this.simpleAuth, this.willPublish);
    }

    @NotNull
    public B cleanSession(boolean z10) {
        this.cleanSession = z10;
        return (B) self();
    }

    @NotNull
    public B keepAlive(int i10) {
        this.keepAliveSeconds = Checks.unsignedShort(i10, "Keep alive");
        return (B) self();
    }

    @NotNull
    public B noKeepAlive() {
        this.keepAliveSeconds = 0;
        return (B) self();
    }

    @NotNull
    public B restrictions(@Nullable Mqtt3ConnectRestrictions mqtt3ConnectRestrictions) {
        this.restrictions = (MqttConnectRestrictions) Checks.notImplemented(mqtt3ConnectRestrictions, MqttConnectRestrictions.class, "Connect restrictions");
        return (B) self();
    }

    @NotNull
    abstract B self();

    @NotNull
    public B simpleAuth(@Nullable Mqtt3SimpleAuth mqtt3SimpleAuth) {
        this.simpleAuth = mqtt3SimpleAuth == null ? null : ((Mqtt3SimpleAuthView) Checks.notImplemented(mqtt3SimpleAuth, Mqtt3SimpleAuthView.class, "Simple auth")).getDelegate();
        return (B) self();
    }

    @NotNull
    public B willPublish(@Nullable Mqtt3Publish mqtt3Publish) {
        this.willPublish = mqtt3Publish == null ? null : ((Mqtt3PublishView) Checks.notImplemented(mqtt3Publish, Mqtt3PublishView.class, "Will publish")).getDelegate().asWill();
        return (B) self();
    }

    public MqttConnectRestrictionsBuilder.Nested<B> restrictions() {
        return new MqttConnectRestrictionsBuilder.Nested<>(this.restrictions, new Function() { // from class: com.hivemq.client.internal.mqtt.message.connect.mqtt3.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91362a.restrictions((MqttConnectRestrictions) obj);
            }
        });
    }

    public Mqtt3SimpleAuthViewBuilder.Nested<B> simpleAuth() {
        return new Mqtt3SimpleAuthViewBuilder.Nested<>(new Function() { // from class: com.hivemq.client.internal.mqtt.message.connect.mqtt3.b
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91361a.simpleAuth((Mqtt3SimpleAuthView) obj);
            }
        });
    }

    public Mqtt3PublishViewBuilder.WillNested<B> willPublish() {
        return new Mqtt3PublishViewBuilder.WillNested<>(new Function() { // from class: com.hivemq.client.internal.mqtt.message.connect.mqtt3.a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91360a.willPublish((Mqtt3PublishView) obj);
            }
        });
    }

    Mqtt3ConnectViewBuilder(@NotNull Mqtt3ConnectView mqtt3ConnectView) {
        this.keepAliveSeconds = 60;
        this.cleanSession = true;
        this.restrictions = MqttConnectRestrictions.DEFAULT;
        MqttConnect delegate = mqtt3ConnectView.getDelegate();
        this.keepAliveSeconds = delegate.getKeepAlive();
        this.cleanSession = delegate.isCleanStart();
        this.restrictions = delegate.getRestrictions();
        this.simpleAuth = delegate.getRawSimpleAuth();
        this.willPublish = delegate.getRawWillPublish();
    }
}