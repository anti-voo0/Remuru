package com.hivemq.client.internal.mqtt.message.connect.mqtt3;

import androidx.compose.foundation.layout.bc;
import com.hivemq.client.annotations.Immutable;
import com.hivemq.client.internal.mqtt.datatypes.MqttUserPropertiesImpl;
import com.hivemq.client.internal.mqtt.message.auth.MqttSimpleAuth;
import com.hivemq.client.internal.mqtt.message.auth.mqtt3.Mqtt3SimpleAuthView;
import com.hivemq.client.internal.mqtt.message.connect.MqttConnect;
import com.hivemq.client.internal.mqtt.message.connect.MqttConnectRestrictions;
import com.hivemq.client.internal.mqtt.message.connect.mqtt3.Mqtt3ConnectViewBuilder;
import com.hivemq.client.internal.mqtt.message.publish.MqttPublish;
import com.hivemq.client.internal.mqtt.message.publish.MqttWillPublish;
import com.hivemq.client.internal.mqtt.message.publish.mqtt3.Mqtt3PublishView;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.mqtt3.message.auth.Mqtt3SimpleAuth;
import com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3Connect;
import com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectRestrictions;
import com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3Publish;
import java.util.Optional;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
public class Mqtt3ConnectView implements Mqtt3Connect {

    @NotNull
    public static final Mqtt3ConnectView DEFAULT = of(60, true, MqttConnectRestrictions.DEFAULT, null, null);

    @NotNull
    private final MqttConnect delegate;

    private Mqtt3ConnectView(@NotNull MqttConnect mqttConnect) {
        this.delegate = mqttConnect;
    }

    @NotNull
    private static MqttConnect delegate(int i10, boolean z10, @NotNull MqttConnectRestrictions mqttConnectRestrictions, @Nullable MqttSimpleAuth mqttSimpleAuth, @Nullable MqttWillPublish mqttWillPublish) {
        return new MqttConnect(i10, z10, z10 ? 0L : 4294967295L, mqttConnectRestrictions, mqttSimpleAuth, null, mqttWillPublish, MqttUserPropertiesImpl.NO_USER_PROPERTIES);
    }

    @Nullable
    private Mqtt3SimpleAuth getRawSimpleAuth() {
        MqttSimpleAuth rawSimpleAuth = this.delegate.getRawSimpleAuth();
        if (rawSimpleAuth == null) {
            return null;
        }
        return Mqtt3SimpleAuthView.of(rawSimpleAuth);
    }

    @Nullable
    private Mqtt3Publish getRawWillPublish() {
        MqttWillPublish rawWillPublish = this.delegate.getRawWillPublish();
        if (rawWillPublish == null) {
            return null;
        }
        return Mqtt3PublishView.of((MqttPublish) rawWillPublish);
    }

    @NotNull
    static Mqtt3ConnectView of(int i10, boolean z10, @NotNull MqttConnectRestrictions mqttConnectRestrictions, @Nullable MqttSimpleAuth mqttSimpleAuth, @Nullable MqttWillPublish mqttWillPublish) {
        return new Mqtt3ConnectView(delegate(i10, z10, mqttConnectRestrictions, mqttSimpleAuth, mqttWillPublish));
    }

    @NotNull
    private String toAttributeString() {
        String str;
        Mqtt3SimpleAuth rawSimpleAuth = getRawSimpleAuth();
        Mqtt3Publish rawWillPublish = getRawWillPublish();
        Mqtt3ConnectRestrictions restrictions = getRestrictions();
        StringBuilder sb2 = new StringBuilder("keepAlive=");
        sb2.append(getKeepAlive());
        sb2.append(", cleanSession=");
        sb2.append(isCleanSession());
        sb2.append(", restrictions=");
        sb2.append(restrictions);
        String str2 = "";
        if (rawSimpleAuth == null) {
            str = "";
        } else {
            str = ", simpleAuth=" + rawSimpleAuth;
        }
        sb2.append(str);
        if (rawWillPublish != null) {
            str2 = ", willPublish=" + rawWillPublish;
        }
        sb2.append(str2);
        return sb2.toString();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Mqtt3ConnectView) {
            return this.delegate.equals(((Mqtt3ConnectView) obj).delegate);
        }
        return false;
    }

    @NotNull
    public MqttConnect getDelegate() {
        return this.delegate;
    }

    @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3Connect
    public int getKeepAlive() {
        return this.delegate.getKeepAlive();
    }

    @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3Connect
    @NotNull
    public Mqtt3ConnectRestrictions getRestrictions() {
        return this.delegate.getRestrictions();
    }

    @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3Connect
    @NotNull
    public Optional<Mqtt3SimpleAuth> getSimpleAuth() {
        return Optional.ofNullable(getRawSimpleAuth());
    }

    @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3Connect
    @NotNull
    public Optional<Mqtt3Publish> getWillPublish() {
        return Optional.ofNullable(getRawWillPublish());
    }

    public int hashCode() {
        return this.delegate.hashCode();
    }

    @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3Connect
    public boolean isCleanSession() {
        return this.delegate.isCleanStart();
    }

    @NotNull
    public String toString() {
        return bc.a(new StringBuilder("MqttConnect{"), toAttributeString(), '}');
    }

    @NotNull
    public static Mqtt3ConnectView of(@NotNull MqttConnect mqttConnect) {
        return new Mqtt3ConnectView(mqttConnect);
    }

    @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3Connect
    public Mqtt3ConnectViewBuilder.Default extend() {
        return new Mqtt3ConnectViewBuilder.Default(this);
    }
}