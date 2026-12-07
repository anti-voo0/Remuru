package com.hivemq.client.mqtt.mqtt5.message.subscribe;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscriptionBuilderBase;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt5SubscriptionBuilder extends Mqtt5SubscriptionBuilderBase<Complete> {

    @DoNotImplement
    public interface Complete extends Mqtt5SubscriptionBuilder, Mqtt5SubscriptionBuilderBase.Complete<Complete> {
        @CheckReturnValue
        @NotNull
        Mqtt5Subscription build();
    }

    @DoNotImplement
    public interface Nested<P> extends Mqtt5SubscriptionBuilderBase<Complete<P>> {

        @DoNotImplement
        public interface Complete<P> extends Nested<P>, Mqtt5SubscriptionBuilderBase.Complete<Complete<P>> {
            @NotNull
            P applySubscription();
        }
    }
}