package com.hivemq.client.internal.mqtt.handler.publish.incoming;

import com.hivemq.client.internal.annotations.NotThreadSafe;
import com.hivemq.client.internal.mqtt.datatypes.MqttTopicFilterImpl;
import com.hivemq.client.internal.mqtt.message.subscribe.MqttSubscription;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@NotThreadSafe
public interface MqttSubscribedPublishFlows {
    void cancel(@NotNull MqttSubscribedPublishFlow mqttSubscribedPublishFlow);

    void clear(@NotNull Throwable th);

    void findMatching(@NotNull MqttStatefulPublishWithFlows mqttStatefulPublishWithFlows);

    @NotNull
    Map<Integer, List<MqttSubscription>> getSubscriptions();

    void suback(@NotNull MqttTopicFilterImpl mqttTopicFilterImpl, int i10, boolean z10);

    void subscribe(@NotNull MqttSubscription mqttSubscription, int i10, @Nullable MqttSubscribedPublishFlow mqttSubscribedPublishFlow);

    void unsubscribe(@NotNull MqttTopicFilterImpl mqttTopicFilterImpl);
}