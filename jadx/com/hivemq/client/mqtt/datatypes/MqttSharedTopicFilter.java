package com.hivemq.client.mqtt.datatypes;

import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.mqtt.datatypes.MqttSharedTopicFilterImpl;
import com.hivemq.client.internal.mqtt.datatypes.MqttTopicFilterImplBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.datatypes.MqttSharedTopicFilterBuilder;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface MqttSharedTopicFilter extends MqttTopicFilter {

    @NotNull
    public static final String SHARE_PREFIX = "$share/";

    @NotNull
    static MqttSharedTopicFilterBuilder builder(@NotNull String str) {
        return new MqttTopicFilterImplBuilder.SharedDefault(str);
    }

    @NotNull
    static MqttSharedTopicFilter of(@NotNull String str, @NotNull String str2) {
        return MqttSharedTopicFilterImpl.of(str, str2);
    }

    MqttSharedTopicFilterBuilder.Complete extendShared();

    @NotNull
    String getShareName();

    @NotNull
    MqttTopicFilter getTopicFilter();
}