package com.hivemq.client.mqtt.mqtt3.message.connect;

import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.mqtt.message.connect.mqtt3.Mqtt3ConnectViewBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.mqtt3.message.Mqtt3Message;
import com.hivemq.client.mqtt.mqtt3.message.Mqtt3MessageType;
import com.hivemq.client.mqtt.mqtt3.message.auth.Mqtt3SimpleAuth;
import com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3Publish;
import java.util.Optional;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt3Connect extends Mqtt3Message {
    public static final boolean DEFAULT_CLEAN_SESSION = true;
    public static final int DEFAULT_KEEP_ALIVE = 60;
    public static final int NO_KEEP_ALIVE = 0;

    @NotNull
    static Mqtt3ConnectBuilder builder() {
        return new Mqtt3ConnectViewBuilder.Default();
    }

    @NotNull
    Mqtt3ConnectBuilder extend();

    int getKeepAlive();

    @NotNull
    Mqtt3ConnectRestrictions getRestrictions();

    @NotNull
    Optional<Mqtt3SimpleAuth> getSimpleAuth();

    @Override // com.hivemq.client.mqtt.mqtt3.message.Mqtt3Message
    @NotNull
    default Mqtt3MessageType getType() {
        return Mqtt3MessageType.CONNECT;
    }

    @NotNull
    Optional<Mqtt3Publish> getWillPublish();

    boolean isCleanSession();
}