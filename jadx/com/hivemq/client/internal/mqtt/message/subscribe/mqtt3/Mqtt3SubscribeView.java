package com.hivemq.client.internal.mqtt.message.subscribe.mqtt3;

import androidx.compose.foundation.layout.bc;
import com.hivemq.client.annotations.Immutable;
import com.hivemq.client.internal.mqtt.datatypes.MqttUserPropertiesImpl;
import com.hivemq.client.internal.mqtt.message.subscribe.MqttSubscribe;
import com.hivemq.client.internal.mqtt.message.subscribe.MqttSubscription;
import com.hivemq.client.internal.mqtt.message.subscribe.mqtt3.Mqtt3SubscribeViewBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.collections.ImmutableList;
import com.hivemq.client.mqtt.mqtt3.message.subscribe.Mqtt3Subscribe;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
public class Mqtt3SubscribeView implements Mqtt3Subscribe {

    @NotNull
    private final MqttSubscribe delegate;

    private Mqtt3SubscribeView(@NotNull MqttSubscribe mqttSubscribe) {
        this.delegate = mqttSubscribe;
    }

    @NotNull
    private static MqttSubscribe delegate(@NotNull ImmutableList<MqttSubscription> immutableList) {
        return new MqttSubscribe(immutableList, MqttUserPropertiesImpl.NO_USER_PROPERTIES);
    }

    @NotNull
    static Mqtt3SubscribeView of(@NotNull ImmutableList<MqttSubscription> immutableList) {
        return new Mqtt3SubscribeView(delegate(immutableList));
    }

    @NotNull
    private String toAttributeString() {
        return "subscriptions=" + getSubscriptions();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Mqtt3SubscribeView) {
            return this.delegate.equals(((Mqtt3SubscribeView) obj).delegate);
        }
        return false;
    }

    @NotNull
    public MqttSubscribe getDelegate() {
        return this.delegate;
    }

    public int hashCode() {
        return this.delegate.hashCode();
    }

    @NotNull
    public String toString() {
        return bc.a(new StringBuilder("MqttSubscribe{"), toAttributeString(), '}');
    }

    @NotNull
    public static Mqtt3SubscribeView of(@NotNull MqttSubscribe mqttSubscribe) {
        return new Mqtt3SubscribeView(mqttSubscribe);
    }

    @Override // com.hivemq.client.mqtt.mqtt3.message.subscribe.Mqtt3Subscribe
    public Mqtt3SubscribeViewBuilder.Default extend() {
        return new Mqtt3SubscribeViewBuilder.Default(this);
    }

    @Override // com.hivemq.client.mqtt.mqtt3.message.subscribe.Mqtt3Subscribe
    @NotNull
    public ImmutableList<Mqtt3SubscriptionView> getSubscriptions() {
        ImmutableList subscriptions = this.delegate.getSubscriptions();
        ImmutableList.Builder builder = ImmutableList.builder(subscriptions.size());
        for (int i10 = 0; i10 < subscriptions.size(); i10++) {
            builder.add(Mqtt3SubscriptionView.of((MqttSubscription) subscriptions.get(i10)));
        }
        return builder.build();
    }
}