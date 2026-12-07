package com.hivemq.client.mqtt.mqtt5.message.unsubscribe;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.mqtt5.message.unsubscribe.Mqtt5UnsubscribeBuilderBase;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt5UnsubscribeBuilder extends Mqtt5UnsubscribeBuilderBase<Complete> {

    @DoNotImplement
    public interface Complete extends Mqtt5UnsubscribeBuilder, Mqtt5UnsubscribeBuilderBase.Complete<Complete> {
        @CheckReturnValue
        @NotNull
        Mqtt5Unsubscribe build();
    }

    @DoNotImplement
    public interface Nested<P> extends Mqtt5UnsubscribeBuilderBase<Complete<P>> {

        @DoNotImplement
        public interface Complete<P> extends Nested<P>, Mqtt5UnsubscribeBuilderBase.Complete<Complete<P>> {
            @NotNull
            P applyUnsubscribe();
        }

        @DoNotImplement
        public interface Start<P> extends Nested<P>, Mqtt5UnsubscribeBuilderBase.Start<Complete<P>> {
        }
    }

    @DoNotImplement
    public interface Send<P> extends Mqtt5UnsubscribeBuilderBase<Complete<P>> {

        @DoNotImplement
        public interface Complete<P> extends Send<P>, Mqtt5UnsubscribeBuilderBase.Complete<Complete<P>> {
            @NotNull
            P send();
        }

        @DoNotImplement
        public interface Start<P> extends Send<P>, Mqtt5UnsubscribeBuilderBase.Start<Complete<P>> {
        }
    }

    @DoNotImplement
    public interface Start extends Mqtt5UnsubscribeBuilder, Mqtt5UnsubscribeBuilderBase.Start<Complete> {
    }
}