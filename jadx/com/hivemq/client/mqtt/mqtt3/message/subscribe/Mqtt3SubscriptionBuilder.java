package com.hivemq.client.mqtt.mqtt3.message.subscribe;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.mqtt3.message.subscribe.Mqtt3SubscriptionBuilderBase;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt3SubscriptionBuilder extends Mqtt3SubscriptionBuilderBase<Complete> {

    @DoNotImplement
    public interface Complete extends Mqtt3SubscriptionBuilder, Mqtt3SubscriptionBuilderBase.Complete<Complete> {
        @CheckReturnValue
        @NotNull
        Mqtt3Subscription build();
    }

    @DoNotImplement
    public interface Nested<P> extends Mqtt3SubscriptionBuilderBase<Complete<P>> {

        @DoNotImplement
        public interface Complete<P> extends Nested<P>, Mqtt3SubscriptionBuilderBase.Complete<Complete<P>> {
            @NotNull
            P applySubscription();
        }
    }
}