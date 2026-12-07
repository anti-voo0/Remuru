package com.hivemq.client.internal.mqtt.handler.publish.outgoing;

import com.hivemq.client.internal.annotations.CallByThread;
import com.hivemq.client.internal.mqtt.MqttClientConfig;
import com.hivemq.client.internal.mqtt.handler.util.FlowWithEventLoop;
import com.hivemq.client.internal.mqtt.message.publish.MqttPublishResult;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
abstract class MqttAckFlow extends FlowWithEventLoop {
    MqttAckFlow(@NotNull MqttClientConfig mqttClientConfig) {
        super(mqttClientConfig);
    }

    @CallByThread("Netty EventLoop")
    abstract void acknowledged(long j10);

    @CallByThread("Netty EventLoop")
    abstract void onNext(@NotNull MqttPublishResult mqttPublishResult);
}