package com.hivemq.client.internal.mqtt.message.publish.mqtt3;

import androidx.compose.foundation.layout.bc;
import com.hivemq.client.internal.mqtt.exceptions.mqtt3.Mqtt3ExceptionFactory;
import com.hivemq.client.internal.mqtt.message.publish.MqttPublishResult;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3Publish;
import com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishResult;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishResult;
import java.util.Optional;
import qb.o;

/* JADX INFO: loaded from: classes5.dex */
public class Mqtt3PublishResultView implements Mqtt3PublishResult {

    @NotNull
    public static final o<Mqtt5PublishResult, Mqtt3PublishResult> MAPPER = new a();

    @NotNull
    private final MqttPublishResult delegate;

    private Mqtt3PublishResultView(@NotNull MqttPublishResult mqttPublishResult) {
        this.delegate = mqttPublishResult;
    }

    @NotNull
    public static Mqtt3PublishResultView of(@NotNull Mqtt5PublishResult mqtt5PublishResult) {
        return new Mqtt3PublishResultView((MqttPublishResult) mqtt5PublishResult);
    }

    @NotNull
    private String toAttributeString() {
        String str;
        StringBuilder sb2 = new StringBuilder("publish=");
        sb2.append(getPublish());
        if (getError().isPresent()) {
            str = ", error=" + getError().get();
        } else {
            str = "";
        }
        sb2.append(str);
        return sb2.toString();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Mqtt3PublishResultView) {
            return this.delegate.equals(((Mqtt3PublishResultView) obj).delegate);
        }
        return false;
    }

    @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishResult
    @NotNull
    public Optional<Throwable> getError() {
        return this.delegate.getError().map(Mqtt3ExceptionFactory.MAPPER_JAVA);
    }

    @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishResult
    @NotNull
    public Mqtt3Publish getPublish() {
        return Mqtt3PublishView.of(this.delegate.getPublish());
    }

    public int hashCode() {
        return this.delegate.hashCode();
    }

    @NotNull
    public String toString() {
        return bc.a(new StringBuilder("MqttPublishResult{"), toAttributeString(), '}');
    }
}