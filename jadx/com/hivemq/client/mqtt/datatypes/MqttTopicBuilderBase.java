package com.hivemq.client.mqtt.datatypes;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.datatypes.MqttTopicBuilderBase;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface MqttTopicBuilderBase<C extends MqttTopicBuilderBase<C>> {
    @CheckReturnValue
    @NotNull
    C addLevel(@NotNull String str);
}