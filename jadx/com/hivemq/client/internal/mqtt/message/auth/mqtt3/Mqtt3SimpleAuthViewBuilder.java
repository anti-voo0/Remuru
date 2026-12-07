package com.hivemq.client.internal.mqtt.message.auth.mqtt3;

import com.hivemq.client.internal.mqtt.datatypes.MqttUtf8StringImpl;
import com.hivemq.client.internal.mqtt.message.auth.mqtt3.Mqtt3SimpleAuthViewBuilder;
import com.hivemq.client.internal.mqtt.util.MqttChecks;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Checks;
import com.hivemq.client.mqtt.datatypes.MqttUtf8String;
import com.hivemq.client.mqtt.mqtt3.message.auth.Mqtt3SimpleAuth;
import com.hivemq.client.mqtt.mqtt3.message.auth.Mqtt3SimpleAuthBuilder;
import com.hivemq.client.mqtt.mqtt3.message.auth.Mqtt3SimpleAuthBuilderBase;
import java.nio.ByteBuffer;
import java.util.function.Function;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Mqtt3SimpleAuthViewBuilder<B extends Mqtt3SimpleAuthViewBuilder<B>> {

    @Nullable
    private ByteBuffer password;

    @Nullable
    private MqttUtf8StringImpl username;

    public static class Default extends Mqtt3SimpleAuthViewBuilder<Default> implements Mqtt3SimpleAuthBuilder.Complete {
        @Override // com.hivemq.client.mqtt.mqtt3.message.auth.Mqtt3SimpleAuthBuilder.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3SimpleAuth build() {
            return super.build();
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.auth.Mqtt3SimpleAuthBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3SimpleAuthBuilderBase.Complete password(@Nullable ByteBuffer byteBuffer) {
            return (Mqtt3SimpleAuthBuilderBase.Complete) super.password(byteBuffer);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.message.auth.mqtt3.Mqtt3SimpleAuthViewBuilder
        @NotNull
        public Default self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.auth.Mqtt3SimpleAuthBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3SimpleAuthBuilderBase.Complete username(@Nullable MqttUtf8String mqttUtf8String) {
            return (Mqtt3SimpleAuthBuilderBase.Complete) super.username(mqttUtf8String);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.auth.Mqtt3SimpleAuthBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3SimpleAuthBuilderBase.Complete password(byte[] bArr) {
            return (Mqtt3SimpleAuthBuilderBase.Complete) super.password(bArr);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.auth.Mqtt3SimpleAuthBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3SimpleAuthBuilderBase.Complete username(@Nullable String str) {
            return (Mqtt3SimpleAuthBuilderBase.Complete) super.username(str);
        }
    }

    public static class Nested<P> extends Mqtt3SimpleAuthViewBuilder<Nested<P>> implements Mqtt3SimpleAuthBuilder.Nested.Complete<P> {

        @NotNull
        private final Function<? super Mqtt3SimpleAuthView, P> parentConsumer;

        public Nested(@NotNull Function<? super Mqtt3SimpleAuthView, P> function) {
            this.parentConsumer = function;
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.auth.Mqtt3SimpleAuthBuilder.Nested.Complete
        @NotNull
        public P applySimpleAuth() {
            return this.parentConsumer.apply(build());
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.auth.Mqtt3SimpleAuthBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3SimpleAuthBuilderBase.Complete password(@Nullable ByteBuffer byteBuffer) {
            return (Mqtt3SimpleAuthBuilderBase.Complete) super.password(byteBuffer);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.message.auth.mqtt3.Mqtt3SimpleAuthViewBuilder
        @NotNull
        public Nested<P> self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.auth.Mqtt3SimpleAuthBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3SimpleAuthBuilderBase.Complete username(@Nullable MqttUtf8String mqttUtf8String) {
            return (Mqtt3SimpleAuthBuilderBase.Complete) super.username(mqttUtf8String);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.auth.Mqtt3SimpleAuthBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3SimpleAuthBuilderBase.Complete password(byte[] bArr) {
            return (Mqtt3SimpleAuthBuilderBase.Complete) super.password(bArr);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.auth.Mqtt3SimpleAuthBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3SimpleAuthBuilderBase.Complete username(@Nullable String str) {
            return (Mqtt3SimpleAuthBuilderBase.Complete) super.username(str);
        }
    }

    @NotNull
    public Mqtt3SimpleAuthView build() {
        Checks.state(this.username != null, "Username must be given.");
        return Mqtt3SimpleAuthView.of(this.username, this.password);
    }

    @NotNull
    public B password(byte[] bArr) {
        this.password = MqttChecks.binaryData(bArr, "Password");
        return (B) self();
    }

    @NotNull
    abstract B self();

    @NotNull
    public B username(@Nullable String str) {
        this.username = MqttUtf8StringImpl.of(str, "Username");
        return (B) self();
    }

    @NotNull
    public B password(@Nullable ByteBuffer byteBuffer) {
        this.password = MqttChecks.binaryData(byteBuffer, "Password");
        return (B) self();
    }

    @NotNull
    public B username(@Nullable MqttUtf8String mqttUtf8String) {
        this.username = MqttChecks.string(mqttUtf8String, "Username");
        return (B) self();
    }
}