package com.hivemq.client.internal.mqtt.message.unsubscribe;

import androidx.compose.foundation.layout.bc;
import com.hivemq.client.annotations.Immutable;
import com.hivemq.client.internal.mqtt.datatypes.MqttTopicFilterImpl;
import com.hivemq.client.internal.mqtt.datatypes.MqttUserPropertiesImpl;
import com.hivemq.client.internal.mqtt.message.MqttMessageWithUserProperties;
import com.hivemq.client.internal.mqtt.message.unsubscribe.MqttUnsubscribeBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.StringUtil;
import com.hivemq.client.internal.util.collections.ImmutableList;
import com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserProperties;
import com.hivemq.client.mqtt.mqtt5.message.unsubscribe.Mqtt5Unsubscribe;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
public class MqttUnsubscribe extends MqttMessageWithUserProperties implements Mqtt5Unsubscribe {

    @NotNull
    private final ImmutableList<MqttTopicFilterImpl> topicFilters;

    public MqttUnsubscribe(@NotNull ImmutableList<MqttTopicFilterImpl> immutableList, @NotNull MqttUserPropertiesImpl mqttUserPropertiesImpl) {
        super(mqttUserPropertiesImpl);
        this.topicFilters = immutableList;
    }

    @NotNull
    public MqttStatefulUnsubscribe createStateful(int i10) {
        return new MqttStatefulUnsubscribe(this, i10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MqttUnsubscribe)) {
            return false;
        }
        MqttUnsubscribe mqttUnsubscribe = (MqttUnsubscribe) obj;
        return partialEquals(mqttUnsubscribe) && this.topicFilters.equals(mqttUnsubscribe.topicFilters);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.unsubscribe.Mqtt5Unsubscribe
    @NotNull
    public /* bridge */ /* synthetic */ Mqtt5UserProperties getUserProperties() {
        return super.getUserProperties();
    }

    public int hashCode() {
        return this.topicFilters.hashCode() + (partialHashCode() * 31);
    }

    @Override // com.hivemq.client.internal.mqtt.message.MqttMessageWithUserProperties
    @NotNull
    protected String toAttributeString() {
        return "topicFilters=" + this.topicFilters + StringUtil.prepend(", ", super.toAttributeString());
    }

    @NotNull
    public String toString() {
        return bc.a(new StringBuilder("MqttUnsubscribe{"), toAttributeString(), '}');
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.unsubscribe.Mqtt5Unsubscribe
    public MqttUnsubscribeBuilder.Default extend() {
        return new MqttUnsubscribeBuilder.Default(this);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.unsubscribe.Mqtt5Unsubscribe
    @NotNull
    public ImmutableList<MqttTopicFilterImpl> getTopicFilters() {
        return this.topicFilters;
    }
}