package com.hivemq.client.internal.mqtt.message.subscribe;

import androidx.compose.foundation.layout.bc;
import com.hivemq.client.annotations.Immutable;
import com.hivemq.client.internal.mqtt.datatypes.MqttUserPropertiesImpl;
import com.hivemq.client.internal.mqtt.message.MqttMessageWithUserProperties;
import com.hivemq.client.internal.mqtt.message.subscribe.MqttSubscribeBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.StringUtil;
import com.hivemq.client.internal.util.collections.ImmutableList;
import com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserProperties;
import com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5Subscribe;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
public class MqttSubscribe extends MqttMessageWithUserProperties implements Mqtt5Subscribe {

    @NotNull
    private final ImmutableList<MqttSubscription> subscriptions;

    public MqttSubscribe(@NotNull ImmutableList<MqttSubscription> immutableList, @NotNull MqttUserPropertiesImpl mqttUserPropertiesImpl) {
        super(mqttUserPropertiesImpl);
        this.subscriptions = immutableList;
    }

    @NotNull
    public MqttStatefulSubscribe createStateful(int i10, int i11) {
        return new MqttStatefulSubscribe(this, i10, i11);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MqttSubscribe)) {
            return false;
        }
        MqttSubscribe mqttSubscribe = (MqttSubscribe) obj;
        return partialEquals(mqttSubscribe) && this.subscriptions.equals(mqttSubscribe.subscriptions);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5Subscribe
    @NotNull
    public /* bridge */ /* synthetic */ Mqtt5UserProperties getUserProperties() {
        return super.getUserProperties();
    }

    public int hashCode() {
        return this.subscriptions.hashCode() + (partialHashCode() * 31);
    }

    @Override // com.hivemq.client.internal.mqtt.message.MqttMessageWithUserProperties
    @NotNull
    protected String toAttributeString() {
        return "subscriptions=" + this.subscriptions + StringUtil.prepend(", ", super.toAttributeString());
    }

    @NotNull
    public String toString() {
        return bc.a(new StringBuilder("MqttSubscribe{"), toAttributeString(), '}');
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5Subscribe
    public MqttSubscribeBuilder.Default extend() {
        return new MqttSubscribeBuilder.Default(this);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5Subscribe
    @NotNull
    public ImmutableList<MqttSubscription> getSubscriptions() {
        return this.subscriptions;
    }
}