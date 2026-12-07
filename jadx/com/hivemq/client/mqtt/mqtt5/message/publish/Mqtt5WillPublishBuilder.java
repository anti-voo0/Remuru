package com.hivemq.client.mqtt.mqtt5.message.publish;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt5WillPublishBuilder extends Mqtt5PublishBuilderBase.WillBase<Complete> {

    @DoNotImplement
    public interface Complete extends Mqtt5WillPublishBuilder, Mqtt5PublishBuilderBase.WillBase.Complete<Complete> {
        @CheckReturnValue
        @NotNull
        Mqtt5WillPublish build();
    }

    @DoNotImplement
    public interface Nested<P> extends Mqtt5PublishBuilderBase.WillBase<Complete<P>> {

        @DoNotImplement
        public interface Complete<P> extends Nested<P>, Mqtt5PublishBuilderBase.WillBase.Complete<Complete<P>> {
            @NotNull
            P applyWillPublish();
        }
    }
}