package com.hivemq.client.mqtt.mqtt3.message.unsubscribe;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt3UnsubscribeBuilder extends Mqtt3UnsubscribeBuilderBase<Complete> {

    @DoNotImplement
    public interface Complete extends Mqtt3UnsubscribeBuilder, Mqtt3UnsubscribeBuilderBase<Complete> {
        @CheckReturnValue
        @NotNull
        Mqtt3Unsubscribe build();
    }

    @DoNotImplement
    public interface Nested<P> extends Mqtt3UnsubscribeBuilderBase<Complete<P>> {

        @DoNotImplement
        public interface Complete<P> extends Nested<P>, Mqtt3UnsubscribeBuilderBase<Complete<P>> {
            @NotNull
            P applyUnsubscribe();
        }

        @DoNotImplement
        public interface Start<P> extends Nested<P>, Mqtt3UnsubscribeBuilderBase.Start<Complete<P>> {
        }
    }

    @DoNotImplement
    public interface Send<P> extends Mqtt3UnsubscribeBuilderBase<Complete<P>> {

        @DoNotImplement
        public interface Complete<P> extends Send<P>, Mqtt3UnsubscribeBuilderBase<Complete<P>> {
            @NotNull
            P send();
        }

        @DoNotImplement
        public interface Start<P> extends Send<P>, Mqtt3UnsubscribeBuilderBase.Start<Complete<P>> {
        }
    }

    @DoNotImplement
    public interface SendVoid extends Mqtt3UnsubscribeBuilderBase<Complete> {

        @DoNotImplement
        public interface Complete extends SendVoid, Mqtt3UnsubscribeBuilderBase<Complete> {
            void send();
        }

        @DoNotImplement
        public interface Start extends SendVoid, Mqtt3UnsubscribeBuilderBase.Start<Complete> {
        }
    }

    @DoNotImplement
    public interface Start extends Mqtt3UnsubscribeBuilder, Mqtt3UnsubscribeBuilderBase.Start<Complete> {
    }
}