package com.hivemq.client.internal.mqtt.message.unsubscribe.mqtt3;

import com.hivemq.client.internal.mqtt.datatypes.MqttTopicFilterImpl;
import com.hivemq.client.internal.mqtt.datatypes.MqttTopicFilterImplBuilder;
import com.hivemq.client.internal.mqtt.message.subscribe.MqttSubscription;
import com.hivemq.client.internal.mqtt.message.unsubscribe.mqtt3.Mqtt3UnsubscribeViewBuilder;
import com.hivemq.client.internal.mqtt.util.MqttChecks;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Checks;
import com.hivemq.client.internal.util.collections.ImmutableList;
import com.hivemq.client.mqtt.datatypes.MqttTopicFilter;
import com.hivemq.client.mqtt.datatypes.MqttTopicFilterBuilder;
import com.hivemq.client.mqtt.mqtt3.message.subscribe.Mqtt3Subscribe;
import com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3Unsubscribe;
import com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilder;
import com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase;
import java.util.Collection;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Mqtt3UnsubscribeViewBuilder<B extends Mqtt3UnsubscribeViewBuilder<B>> {
    private final ImmutableList.Builder<MqttTopicFilterImpl> topicFiltersBuilder;

    public static class Default extends Mqtt3UnsubscribeViewBuilder<Default> implements Mqtt3UnsubscribeBuilder.Complete, Mqtt3UnsubscribeBuilder.Start {
        public Default() {
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase
        public /* bridge */ /* synthetic */ MqttTopicFilterBuilder.Nested addTopicFilter() {
            return super.addTopicFilter();
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3UnsubscribeBuilderBase addTopicFilters(@Nullable Collection collection) {
            return (Mqtt3UnsubscribeBuilderBase) super.addTopicFilters((Collection<? extends MqttTopicFilter>) collection);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilder.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3Unsubscribe build() {
            return super.build();
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3UnsubscribeBuilderBase reverse(@Nullable Mqtt3Subscribe mqtt3Subscribe) {
            return (Mqtt3UnsubscribeBuilderBase) super.reverse(mqtt3Subscribe);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.message.unsubscribe.mqtt3.Mqtt3UnsubscribeViewBuilder
        @NotNull
        public Default self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase.Start
        public /* bridge */ /* synthetic */ MqttTopicFilterBuilder.Nested topicFilter() {
            return super.topicFilter();
        }

        Default(@NotNull Mqtt3UnsubscribeView mqtt3UnsubscribeView) {
            super(mqtt3UnsubscribeView);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3UnsubscribeBuilderBase addTopicFilter(@Nullable MqttTopicFilter mqttTopicFilter) {
            return (Mqtt3UnsubscribeBuilderBase) super.addTopicFilter(mqttTopicFilter);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3UnsubscribeBuilderBase addTopicFilters(@Nullable Stream stream) {
            return (Mqtt3UnsubscribeBuilderBase) super.addTopicFilters((Stream<? extends MqttTopicFilter>) stream);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase.Start
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3UnsubscribeBuilderBase topicFilter(@Nullable MqttTopicFilter mqttTopicFilter) {
            return (Mqtt3UnsubscribeBuilderBase) super.topicFilter(mqttTopicFilter);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3UnsubscribeBuilderBase addTopicFilter(@Nullable String str) {
            return (Mqtt3UnsubscribeBuilderBase) super.addTopicFilter(str);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3UnsubscribeBuilderBase addTopicFilters(@Nullable MqttTopicFilter[] mqttTopicFilterArr) {
            return (Mqtt3UnsubscribeBuilderBase) super.addTopicFilters(mqttTopicFilterArr);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase.Start
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3UnsubscribeBuilderBase topicFilter(@Nullable String str) {
            return (Mqtt3UnsubscribeBuilderBase) super.topicFilter(str);
        }
    }

    public static class Nested<P> extends Mqtt3UnsubscribeViewBuilder<Nested<P>> implements Mqtt3UnsubscribeBuilder.Nested.Complete<P>, Mqtt3UnsubscribeBuilder.Nested.Start<P> {

        @NotNull
        private final Function<? super Mqtt3UnsubscribeView, P> parentConsumer;

        public Nested(@NotNull Function<? super Mqtt3UnsubscribeView, P> function) {
            this.parentConsumer = function;
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase
        public /* bridge */ /* synthetic */ MqttTopicFilterBuilder.Nested addTopicFilter() {
            return super.addTopicFilter();
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3UnsubscribeBuilderBase addTopicFilters(@Nullable Collection collection) {
            return (Mqtt3UnsubscribeBuilderBase) super.addTopicFilters((Collection<? extends MqttTopicFilter>) collection);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilder.Nested.Complete
        @NotNull
        public P applyUnsubscribe() {
            return this.parentConsumer.apply(build());
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3UnsubscribeBuilderBase reverse(@Nullable Mqtt3Subscribe mqtt3Subscribe) {
            return (Mqtt3UnsubscribeBuilderBase) super.reverse(mqtt3Subscribe);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.message.unsubscribe.mqtt3.Mqtt3UnsubscribeViewBuilder
        @NotNull
        public Nested<P> self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase.Start
        public /* bridge */ /* synthetic */ MqttTopicFilterBuilder.Nested topicFilter() {
            return super.topicFilter();
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3UnsubscribeBuilderBase addTopicFilter(@Nullable MqttTopicFilter mqttTopicFilter) {
            return (Mqtt3UnsubscribeBuilderBase) super.addTopicFilter(mqttTopicFilter);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3UnsubscribeBuilderBase addTopicFilters(@Nullable Stream stream) {
            return (Mqtt3UnsubscribeBuilderBase) super.addTopicFilters((Stream<? extends MqttTopicFilter>) stream);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase.Start
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3UnsubscribeBuilderBase topicFilter(@Nullable MqttTopicFilter mqttTopicFilter) {
            return (Mqtt3UnsubscribeBuilderBase) super.topicFilter(mqttTopicFilter);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3UnsubscribeBuilderBase addTopicFilter(@Nullable String str) {
            return (Mqtt3UnsubscribeBuilderBase) super.addTopicFilter(str);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3UnsubscribeBuilderBase addTopicFilters(@Nullable MqttTopicFilter[] mqttTopicFilterArr) {
            return (Mqtt3UnsubscribeBuilderBase) super.addTopicFilters(mqttTopicFilterArr);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase.Start
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3UnsubscribeBuilderBase topicFilter(@Nullable String str) {
            return (Mqtt3UnsubscribeBuilderBase) super.topicFilter(str);
        }
    }

    public static class Send<P> extends Mqtt3UnsubscribeViewBuilder<Send<P>> implements Mqtt3UnsubscribeBuilder.Send.Complete<P>, Mqtt3UnsubscribeBuilder.Send.Start<P> {

        @NotNull
        private final Function<? super Mqtt3UnsubscribeView, P> parentConsumer;

        public Send(@NotNull Function<? super Mqtt3UnsubscribeView, P> function) {
            this.parentConsumer = function;
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase
        public /* bridge */ /* synthetic */ MqttTopicFilterBuilder.Nested addTopicFilter() {
            return super.addTopicFilter();
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3UnsubscribeBuilderBase addTopicFilters(@Nullable Collection collection) {
            return (Mqtt3UnsubscribeBuilderBase) super.addTopicFilters((Collection<? extends MqttTopicFilter>) collection);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3UnsubscribeBuilderBase reverse(@Nullable Mqtt3Subscribe mqtt3Subscribe) {
            return (Mqtt3UnsubscribeBuilderBase) super.reverse(mqtt3Subscribe);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.message.unsubscribe.mqtt3.Mqtt3UnsubscribeViewBuilder
        @NotNull
        public Send<P> self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilder.Send.Complete
        @NotNull
        public P send() {
            return this.parentConsumer.apply(build());
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase.Start
        public /* bridge */ /* synthetic */ MqttTopicFilterBuilder.Nested topicFilter() {
            return super.topicFilter();
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3UnsubscribeBuilderBase addTopicFilter(@Nullable MqttTopicFilter mqttTopicFilter) {
            return (Mqtt3UnsubscribeBuilderBase) super.addTopicFilter(mqttTopicFilter);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3UnsubscribeBuilderBase addTopicFilters(@Nullable Stream stream) {
            return (Mqtt3UnsubscribeBuilderBase) super.addTopicFilters((Stream<? extends MqttTopicFilter>) stream);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase.Start
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3UnsubscribeBuilderBase topicFilter(@Nullable MqttTopicFilter mqttTopicFilter) {
            return (Mqtt3UnsubscribeBuilderBase) super.topicFilter(mqttTopicFilter);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3UnsubscribeBuilderBase addTopicFilter(@Nullable String str) {
            return (Mqtt3UnsubscribeBuilderBase) super.addTopicFilter(str);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3UnsubscribeBuilderBase addTopicFilters(@Nullable MqttTopicFilter[] mqttTopicFilterArr) {
            return (Mqtt3UnsubscribeBuilderBase) super.addTopicFilters(mqttTopicFilterArr);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase.Start
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3UnsubscribeBuilderBase topicFilter(@Nullable String str) {
            return (Mqtt3UnsubscribeBuilderBase) super.topicFilter(str);
        }
    }

    public static class SendVoid extends Mqtt3UnsubscribeViewBuilder<SendVoid> implements Mqtt3UnsubscribeBuilder.SendVoid.Complete, Mqtt3UnsubscribeBuilder.SendVoid.Start {

        @NotNull
        private final Consumer<? super Mqtt3UnsubscribeView> parentConsumer;

        public SendVoid(@NotNull Consumer<? super Mqtt3UnsubscribeView> consumer) {
            this.parentConsumer = consumer;
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase
        public /* bridge */ /* synthetic */ MqttTopicFilterBuilder.Nested addTopicFilter() {
            return super.addTopicFilter();
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3UnsubscribeBuilderBase addTopicFilters(@Nullable Collection collection) {
            return (Mqtt3UnsubscribeBuilderBase) super.addTopicFilters((Collection<? extends MqttTopicFilter>) collection);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3UnsubscribeBuilderBase reverse(@Nullable Mqtt3Subscribe mqtt3Subscribe) {
            return (Mqtt3UnsubscribeBuilderBase) super.reverse(mqtt3Subscribe);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.message.unsubscribe.mqtt3.Mqtt3UnsubscribeViewBuilder
        @NotNull
        public SendVoid self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilder.SendVoid.Complete
        public void send() {
            this.parentConsumer.accept(build());
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase.Start
        public /* bridge */ /* synthetic */ MqttTopicFilterBuilder.Nested topicFilter() {
            return super.topicFilter();
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3UnsubscribeBuilderBase addTopicFilter(@Nullable MqttTopicFilter mqttTopicFilter) {
            return (Mqtt3UnsubscribeBuilderBase) super.addTopicFilter(mqttTopicFilter);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3UnsubscribeBuilderBase addTopicFilters(@Nullable Stream stream) {
            return (Mqtt3UnsubscribeBuilderBase) super.addTopicFilters((Stream<? extends MqttTopicFilter>) stream);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase.Start
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3UnsubscribeBuilderBase topicFilter(@Nullable MqttTopicFilter mqttTopicFilter) {
            return (Mqtt3UnsubscribeBuilderBase) super.topicFilter(mqttTopicFilter);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3UnsubscribeBuilderBase addTopicFilter(@Nullable String str) {
            return (Mqtt3UnsubscribeBuilderBase) super.addTopicFilter(str);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3UnsubscribeBuilderBase addTopicFilters(@Nullable MqttTopicFilter[] mqttTopicFilterArr) {
            return (Mqtt3UnsubscribeBuilderBase) super.addTopicFilters(mqttTopicFilterArr);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase.Start
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3UnsubscribeBuilderBase topicFilter(@Nullable String str) {
            return (Mqtt3UnsubscribeBuilderBase) super.topicFilter(str);
        }
    }

    Mqtt3UnsubscribeViewBuilder() {
        this.topicFiltersBuilder = ImmutableList.builder();
    }

    private void ensureAtLeastOneSubscription() {
        Checks.state(this.topicFiltersBuilder.getSize() > 0, "At least one topic filter must be added.");
    }

    @NotNull
    public B addTopicFilter(@Nullable String str) {
        this.topicFiltersBuilder.add(MqttTopicFilterImpl.of(str));
        return (B) self();
    }

    @NotNull
    public B addTopicFilters(@Nullable MqttTopicFilter... mqttTopicFilterArr) {
        Checks.notNull(mqttTopicFilterArr, "Topic Filters");
        this.topicFiltersBuilder.ensureFree(mqttTopicFilterArr.length);
        for (MqttTopicFilter mqttTopicFilter : mqttTopicFilterArr) {
            addTopicFilter(mqttTopicFilter);
        }
        ensureAtLeastOneSubscription();
        return (B) self();
    }

    @NotNull
    public Mqtt3UnsubscribeView build() {
        ensureAtLeastOneSubscription();
        return Mqtt3UnsubscribeView.of(this.topicFiltersBuilder.build());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public B reverse(@Nullable Mqtt3Subscribe mqtt3Subscribe) {
        ImmutableList.ImmutableListIterator it = MqttChecks.subscribe(mqtt3Subscribe).getSubscriptions().iterator();
        while (it.hasNext()) {
            this.topicFiltersBuilder.add(((MqttSubscription) it.next()).getTopicFilter());
        }
        return (B) self();
    }

    @NotNull
    abstract B self();

    @NotNull
    public B topicFilter(@Nullable String str) {
        return (B) addTopicFilter(str);
    }

    @NotNull
    public B topicFilter(@Nullable MqttTopicFilter mqttTopicFilter) {
        return (B) addTopicFilter(mqttTopicFilter);
    }

    Mqtt3UnsubscribeViewBuilder(@NotNull Mqtt3UnsubscribeView mqtt3UnsubscribeView) {
        ImmutableList topicFilters = mqtt3UnsubscribeView.getDelegate().getTopicFilters();
        ImmutableList.Builder<MqttTopicFilterImpl> builder = ImmutableList.builder(topicFilters.size() + 1);
        this.topicFiltersBuilder = builder;
        builder.addAll(topicFilters);
    }

    @NotNull
    public B addTopicFilter(@Nullable MqttTopicFilter mqttTopicFilter) {
        this.topicFiltersBuilder.add(MqttChecks.topicFilter(mqttTopicFilter));
        return (B) self();
    }

    public MqttTopicFilterImplBuilder.Nested<B> topicFilter() {
        return new MqttTopicFilterImplBuilder.Nested<>(new Function() { // from class: com.hivemq.client.internal.mqtt.message.unsubscribe.mqtt3.a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91381a.topicFilter((MqttTopicFilterImpl) obj);
            }
        });
    }

    public MqttTopicFilterImplBuilder.Nested<B> addTopicFilter() {
        return new MqttTopicFilterImplBuilder.Nested<>(new Function() { // from class: com.hivemq.client.internal.mqtt.message.unsubscribe.mqtt3.b
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91382a.addTopicFilter((MqttTopicFilterImpl) obj);
            }
        });
    }

    @NotNull
    public B addTopicFilters(@Nullable Collection<? extends MqttTopicFilter> collection) {
        Checks.notNull(collection, "Topic Filters");
        this.topicFiltersBuilder.ensureFree(collection.size());
        collection.forEach(new c(this));
        ensureAtLeastOneSubscription();
        return (B) self();
    }

    @NotNull
    public B addTopicFilters(@Nullable Stream<? extends MqttTopicFilter> stream) {
        Checks.notNull(stream, "Topic Filters");
        stream.forEach(new c(this));
        ensureAtLeastOneSubscription();
        return (B) self();
    }
}