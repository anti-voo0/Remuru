package com.hivemq.client.mqtt.mqtt3.message.publish;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt3WillPublishBuilder extends Mqtt3PublishBuilderBase<Complete> {

    @DoNotImplement
    public interface Complete extends Mqtt3WillPublishBuilder, Mqtt3PublishBuilderBase.Complete<Complete> {
        @CheckReturnValue
        @NotNull
        Mqtt3Publish build();
    }

    @DoNotImplement
    public interface Nested<P> extends Mqtt3PublishBuilderBase<Complete<P>> {

        @DoNotImplement
        public interface Complete<P> extends Nested<P>, Mqtt3PublishBuilderBase.Complete<Complete<P>> {
            @NotNull
            P applyWillPublish();
        }
    }
}