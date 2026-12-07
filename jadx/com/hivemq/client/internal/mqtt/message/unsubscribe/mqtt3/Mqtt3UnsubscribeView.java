package com.hivemq.client.internal.mqtt.message.unsubscribe.mqtt3;

import androidx.compose.foundation.layout.bc;
import com.hivemq.client.annotations.Immutable;
import com.hivemq.client.internal.mqtt.datatypes.MqttTopicFilterImpl;
import com.hivemq.client.internal.mqtt.datatypes.MqttUserPropertiesImpl;
import com.hivemq.client.internal.mqtt.message.unsubscribe.MqttUnsubscribe;
import com.hivemq.client.internal.mqtt.message.unsubscribe.mqtt3.Mqtt3UnsubscribeViewBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.collections.ImmutableList;
import com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3Unsubscribe;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
public class Mqtt3UnsubscribeView implements Mqtt3Unsubscribe {

    @NotNull
    private final MqttUnsubscribe delegate;

    private Mqtt3UnsubscribeView(@NotNull MqttUnsubscribe mqttUnsubscribe) {
        this.delegate = mqttUnsubscribe;
    }

    @NotNull
    private static MqttUnsubscribe delegate(@NotNull ImmutableList<MqttTopicFilterImpl> immutableList) {
        return new MqttUnsubscribe(immutableList, MqttUserPropertiesImpl.NO_USER_PROPERTIES);
    }

    @NotNull
    static Mqtt3UnsubscribeView of(@NotNull ImmutableList<MqttTopicFilterImpl> immutableList) {
        return new Mqtt3UnsubscribeView(delegate(immutableList));
    }

    @NotNull
    private String toAttributeString() {
        return "topicFilters=" + getTopicFilters();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Mqtt3UnsubscribeView) {
            return this.delegate.equals(((Mqtt3UnsubscribeView) obj).delegate);
        }
        return false;
    }

    @NotNull
    public MqttUnsubscribe getDelegate() {
        return this.delegate;
    }

    public int hashCode() {
        return this.delegate.hashCode();
    }

    @NotNull
    public String toString() {
        return bc.a(new StringBuilder("MqttUnsubscribe{"), toAttributeString(), '}');
    }

    @NotNull
    public static Mqtt3UnsubscribeView of(@NotNull MqttUnsubscribe mqttUnsubscribe) {
        return new Mqtt3UnsubscribeView(mqttUnsubscribe);
    }

    @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3Unsubscribe
    public Mqtt3UnsubscribeViewBuilder.Default extend() {
        return new Mqtt3UnsubscribeViewBuilder.Default(this);
    }

    @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3Unsubscribe
    @NotNull
    public ImmutableList<MqttTopicFilterImpl> getTopicFilters() {
        return this.delegate.getTopicFilters();
    }
}