package com.hivemq.client.mqtt.mqtt5.message.subscribe;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscribeBuilderBase;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt5SubscribeBuilder extends Mqtt5SubscribeBuilderBase<Complete> {

    @DoNotImplement
    public interface Complete extends Mqtt5SubscribeBuilder, Mqtt5SubscribeBuilderBase.Complete<Complete> {
        @CheckReturnValue
        @NotNull
        Mqtt5Subscribe build();
    }

    @DoNotImplement
    public interface Nested<P> extends Mqtt5SubscribeBuilderBase<Complete<P>> {

        @DoNotImplement
        public interface Complete<P> extends Nested<P>, Mqtt5SubscribeBuilderBase.Complete<Complete<P>> {
            @NotNull
            P applySubscribe();
        }

        @DoNotImplement
        public interface Start<P> extends Nested<P>, Mqtt5SubscribeBuilderBase.Start<Complete<P>, Complete<P>> {

            @DoNotImplement
            public interface Complete<P> extends Start<P>, Complete<P>, Mqtt5SubscribeBuilderBase.Start.Complete<Complete<P>, Complete<P>> {
            }
        }
    }

    @DoNotImplement
    public interface Publishes<P> extends Mqtt5SubscribeBuilderBase<Complete<P>> {

        @DoNotImplement
        public interface Args<P> {
            @NotNull
            P applySubscribe();

            @CheckReturnValue
            @NotNull
            Args<P> manualAcknowledgement(boolean z10);
        }

        @DoNotImplement
        public interface Complete<P> extends Publishes<P>, Args<P>, Mqtt5SubscribeBuilderBase.Complete<Complete<P>> {
        }

        @DoNotImplement
        public interface Start<P> extends Publishes<P>, Mqtt5SubscribeBuilderBase.Start<Complete<P>, Complete<P>> {

            @DoNotImplement
            public interface Complete<P> extends Start<P>, Complete<P>, Mqtt5SubscribeBuilderBase.Start.Complete<Complete<P>, Complete<P>> {
            }
        }
    }

    @DoNotImplement
    public interface Send<P> extends Mqtt5SubscribeBuilderBase<Complete<P>> {

        @DoNotImplement
        public interface Complete<P> extends Send<P>, Mqtt5SubscribeBuilderBase.Complete<Complete<P>> {
            @NotNull
            P send();
        }

        @DoNotImplement
        public interface Start<P> extends Send<P>, Mqtt5SubscribeBuilderBase.Start<Complete<P>, Complete<P>> {

            @DoNotImplement
            public interface Complete<P> extends Start<P>, Complete<P>, Mqtt5SubscribeBuilderBase.Start.Complete<Complete<P>, Complete<P>> {
            }
        }
    }

    @DoNotImplement
    public interface Start extends Mqtt5SubscribeBuilder, Mqtt5SubscribeBuilderBase.Start<Complete, Complete> {

        @DoNotImplement
        public interface Complete extends Start, Complete, Mqtt5SubscribeBuilderBase.Start.Complete<Complete, Complete> {
        }
    }
}