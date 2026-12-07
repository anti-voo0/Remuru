package com.hivemq.client.mqtt.mqtt3.message.publish;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt3PublishBuilder extends Mqtt3PublishBuilderBase<Complete> {

    @DoNotImplement
    public interface Complete extends Mqtt3PublishBuilder, Mqtt3PublishBuilderBase.Complete<Complete> {
        @CheckReturnValue
        @NotNull
        Mqtt3Publish build();
    }

    @DoNotImplement
    public interface Nested<P> extends Mqtt3PublishBuilderBase<Complete<P>> {

        @DoNotImplement
        public interface Complete<P> extends Nested<P>, Mqtt3PublishBuilderBase.Complete<Complete<P>> {
            @NotNull
            P applyPublish();
        }
    }

    @DoNotImplement
    public interface Send<P> extends Mqtt3PublishBuilderBase<Complete<P>> {

        @DoNotImplement
        public interface Complete<P> extends Send<P>, Mqtt3PublishBuilderBase.Complete<Complete<P>> {
            @NotNull
            P send();
        }
    }

    @DoNotImplement
    public interface SendVoid extends Mqtt3PublishBuilderBase<Complete> {

        @DoNotImplement
        public interface Complete extends SendVoid, Mqtt3PublishBuilderBase.Complete<Complete> {
            void send();
        }
    }
}