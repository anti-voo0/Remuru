package com.hivemq.client.mqtt.mqtt5.message.publish;

import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.mqtt5.message.publish.puback.Mqtt5PubAck;
import com.hivemq.client.mqtt.mqtt5.message.publish.pubcomp.Mqtt5PubComp;
import com.hivemq.client.mqtt.mqtt5.message.publish.pubrec.Mqtt5PubRec;
import com.hivemq.client.mqtt.mqtt5.message.publish.pubrel.Mqtt5PubRel;
import java.util.Optional;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt5PublishResult {

    @DoNotImplement
    public interface Mqtt5Qos1Result extends Mqtt5PublishResult {
        @NotNull
        Mqtt5PubAck getPubAck();
    }

    @DoNotImplement
    public interface Mqtt5Qos2CompleteResult extends Mqtt5Qos2Result {
        @NotNull
        Mqtt5PubComp getPubComp();

        @NotNull
        Mqtt5PubRel getPubRel();
    }

    @DoNotImplement
    public interface Mqtt5Qos2Result extends Mqtt5PublishResult {
        @NotNull
        Mqtt5PubRec getPubRec();
    }

    @NotNull
    Optional<Throwable> getError();

    @NotNull
    Mqtt5Publish getPublish();
}