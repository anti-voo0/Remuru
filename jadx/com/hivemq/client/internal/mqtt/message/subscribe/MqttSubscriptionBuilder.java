package com.hivemq.client.internal.mqtt.message.subscribe;

import com.hivemq.client.internal.mqtt.datatypes.MqttTopicFilterImpl;
import com.hivemq.client.internal.mqtt.datatypes.MqttTopicFilterImplBuilder;
import com.hivemq.client.internal.mqtt.message.subscribe.MqttSubscriptionBuilder;
import com.hivemq.client.internal.mqtt.util.MqttChecks;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Checks;
import com.hivemq.client.mqtt.datatypes.MqttQos;
import com.hivemq.client.mqtt.datatypes.MqttTopicFilter;
import com.hivemq.client.mqtt.datatypes.MqttTopicFilterBuilder;
import com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5RetainHandling;
import com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5Subscription;
import com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscriptionBuilder;
import com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscriptionBuilderBase;
import java.util.function.Function;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MqttSubscriptionBuilder<B extends MqttSubscriptionBuilder<B>> {
    private boolean noLocal;

    @NotNull
    private MqttQos qos;
    private boolean retainAsPublished;

    @NotNull
    private Mqtt5RetainHandling retainHandling;

    @Nullable
    private MqttTopicFilterImpl topicFilter;

    public static class Default extends MqttSubscriptionBuilder<Default> implements Mqtt5SubscriptionBuilder.Complete {
        public Default() {
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscriptionBuilder.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5Subscription build() {
            return super.build();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscriptionBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5SubscriptionBuilderBase.Complete noLocal(boolean z10) {
            return (Mqtt5SubscriptionBuilderBase.Complete) super.noLocal(z10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscriptionBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5SubscriptionBuilderBase.Complete qos(@Nullable MqttQos mqttQos) {
            return (Mqtt5SubscriptionBuilderBase.Complete) super.qos(mqttQos);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscriptionBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5SubscriptionBuilderBase.Complete retainAsPublished(boolean z10) {
            return (Mqtt5SubscriptionBuilderBase.Complete) super.retainAsPublished(z10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscriptionBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5SubscriptionBuilderBase.Complete retainHandling(@Nullable Mqtt5RetainHandling mqtt5RetainHandling) {
            return (Mqtt5SubscriptionBuilderBase.Complete) super.retainHandling(mqtt5RetainHandling);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.message.subscribe.MqttSubscriptionBuilder
        @NotNull
        public Default self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscriptionBuilderBase
        public /* bridge */ /* synthetic */ MqttTopicFilterBuilder.Nested topicFilter() {
            return super.topicFilter();
        }

        Default(@NotNull MqttSubscription mqttSubscription) {
            super(mqttSubscription);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscriptionBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5SubscriptionBuilderBase.Complete topicFilter(@Nullable MqttTopicFilter mqttTopicFilter) {
            return (Mqtt5SubscriptionBuilderBase.Complete) super.topicFilter(mqttTopicFilter);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscriptionBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5SubscriptionBuilderBase.Complete topicFilter(@Nullable String str) {
            return (Mqtt5SubscriptionBuilderBase.Complete) super.topicFilter(str);
        }
    }

    public static class Nested<P> extends MqttSubscriptionBuilder<Nested<P>> implements Mqtt5SubscriptionBuilder.Nested.Complete<P> {

        @NotNull
        private final Function<? super Mqtt5Subscription, P> parentConsumer;

        public Nested(@NotNull Function<? super Mqtt5Subscription, P> function) {
            this.parentConsumer = function;
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscriptionBuilder.Nested.Complete
        @NotNull
        public P applySubscription() {
            return this.parentConsumer.apply(build());
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscriptionBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5SubscriptionBuilderBase.Complete noLocal(boolean z10) {
            return (Mqtt5SubscriptionBuilderBase.Complete) super.noLocal(z10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscriptionBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5SubscriptionBuilderBase.Complete qos(@Nullable MqttQos mqttQos) {
            return (Mqtt5SubscriptionBuilderBase.Complete) super.qos(mqttQos);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscriptionBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5SubscriptionBuilderBase.Complete retainAsPublished(boolean z10) {
            return (Mqtt5SubscriptionBuilderBase.Complete) super.retainAsPublished(z10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscriptionBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5SubscriptionBuilderBase.Complete retainHandling(@Nullable Mqtt5RetainHandling mqtt5RetainHandling) {
            return (Mqtt5SubscriptionBuilderBase.Complete) super.retainHandling(mqtt5RetainHandling);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.message.subscribe.MqttSubscriptionBuilder
        @NotNull
        public Nested<P> self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscriptionBuilderBase
        public /* bridge */ /* synthetic */ MqttTopicFilterBuilder.Nested topicFilter() {
            return super.topicFilter();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscriptionBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5SubscriptionBuilderBase.Complete topicFilter(@Nullable MqttTopicFilter mqttTopicFilter) {
            return (Mqtt5SubscriptionBuilderBase.Complete) super.topicFilter(mqttTopicFilter);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscriptionBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5SubscriptionBuilderBase.Complete topicFilter(@Nullable String str) {
            return (Mqtt5SubscriptionBuilderBase.Complete) super.topicFilter(str);
        }
    }

    MqttSubscriptionBuilder() {
        this.qos = Mqtt5Subscription.DEFAULT_QOS;
        this.noLocal = false;
        this.retainHandling = Mqtt5Subscription.DEFAULT_RETAIN_HANDLING;
        this.retainAsPublished = false;
    }

    @NotNull
    public MqttSubscription build() {
        Checks.notNull(this.topicFilter, "Topic filter");
        Checks.state((this.topicFilter.isShared() && this.noLocal) ? false : true, "It is a Protocol Error to set no local to true on a Shared Subscription.");
        return new MqttSubscription(this.topicFilter, this.qos, this.noLocal, this.retainHandling, this.retainAsPublished);
    }

    @NotNull
    public B noLocal(boolean z10) {
        this.noLocal = z10;
        return (B) self();
    }

    @NotNull
    public B qos(@Nullable MqttQos mqttQos) {
        this.qos = (MqttQos) Checks.notNull(mqttQos, "QoS");
        return (B) self();
    }

    @NotNull
    public B retainAsPublished(boolean z10) {
        this.retainAsPublished = z10;
        return (B) self();
    }

    @NotNull
    public B retainHandling(@Nullable Mqtt5RetainHandling mqtt5RetainHandling) {
        this.retainHandling = (Mqtt5RetainHandling) Checks.notNull(mqtt5RetainHandling, "Retain handling");
        return (B) self();
    }

    @NotNull
    abstract B self();

    @NotNull
    public B topicFilter(@Nullable String str) {
        this.topicFilter = MqttTopicFilterImpl.of(str);
        return (B) self();
    }

    @NotNull
    public B topicFilter(@Nullable MqttTopicFilter mqttTopicFilter) {
        this.topicFilter = MqttChecks.topicFilter(mqttTopicFilter);
        return (B) self();
    }

    public MqttTopicFilterImplBuilder.Nested<B> topicFilter() {
        return new MqttTopicFilterImplBuilder.Nested<>(new Function() { // from class: com.hivemq.client.internal.mqtt.message.subscribe.e
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91372a.topicFilter((MqttTopicFilterImpl) obj);
            }
        });
    }

    MqttSubscriptionBuilder(@NotNull MqttSubscription mqttSubscription) {
        this.qos = Mqtt5Subscription.DEFAULT_QOS;
        this.noLocal = false;
        this.retainHandling = Mqtt5Subscription.DEFAULT_RETAIN_HANDLING;
        this.retainAsPublished = false;
        this.topicFilter = mqttSubscription.getTopicFilter();
        this.qos = mqttSubscription.getQos();
        this.noLocal = mqttSubscription.isNoLocal();
        this.retainHandling = mqttSubscription.getRetainHandling();
        this.retainAsPublished = mqttSubscription.isRetainAsPublished();
    }
}