package com.hivemq.client.internal.mqtt.datatypes;

import com.hivemq.client.internal.mqtt.datatypes.MqttTopicFilterImplBuilder;
import com.hivemq.client.internal.mqtt.datatypes.MqttTopicImplBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Checks;
import com.hivemq.client.mqtt.datatypes.MqttTopic;
import com.hivemq.client.mqtt.datatypes.MqttTopicBuilder;
import com.hivemq.client.mqtt.datatypes.MqttTopicBuilderBase;
import java.util.function.Function;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MqttTopicImplBuilder<B extends MqttTopicImplBuilder<B>> {

    @Nullable
    StringBuilder stringBuilder;

    public static class Default extends MqttTopicImplBuilder<Default> implements MqttTopicBuilder.Complete {
        public Default() {
        }

        @Override // com.hivemq.client.mqtt.datatypes.MqttTopicBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttTopicBuilderBase addLevel(@Nullable String str) {
            return (MqttTopicBuilderBase) super.addLevel(str);
        }

        @Override // com.hivemq.client.mqtt.datatypes.MqttTopicBuilder.Complete
        @NotNull
        public /* bridge */ /* synthetic */ MqttTopic build() {
            return super.build();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.datatypes.MqttTopicImplBuilder
        @NotNull
        public Default self() {
            return this;
        }

        Default(@NotNull MqttTopicImpl mqttTopicImpl) {
            super(mqttTopicImpl);
        }

        @Override // com.hivemq.client.mqtt.datatypes.MqttTopicBuilder
        public MqttTopicFilterImplBuilder.Default filter() {
            StringBuilder sb2 = this.stringBuilder;
            return sb2 == null ? new MqttTopicFilterImplBuilder.Default() : new MqttTopicFilterImplBuilder.Default(sb2.toString());
        }

        @Override // com.hivemq.client.mqtt.datatypes.MqttTopicBuilder
        public MqttTopicFilterImplBuilder.SharedDefault share(@Nullable String str) {
            StringBuilder sb2 = this.stringBuilder;
            return sb2 == null ? new MqttTopicFilterImplBuilder.SharedDefault(str) : new MqttTopicFilterImplBuilder.SharedDefault(str, sb2.toString());
        }
    }

    public static class Nested<P> extends MqttTopicImplBuilder<Nested<P>> implements MqttTopicBuilder.Nested.Complete<P> {

        @NotNull
        private final Function<? super MqttTopicImpl, P> parentConsumer;

        public Nested(@NotNull Function<? super MqttTopicImpl, P> function) {
            this.parentConsumer = function;
        }

        @Override // com.hivemq.client.mqtt.datatypes.MqttTopicBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttTopicBuilderBase addLevel(@Nullable String str) {
            return (MqttTopicBuilderBase) super.addLevel(str);
        }

        @Override // com.hivemq.client.mqtt.datatypes.MqttTopicBuilder.Nested.Complete
        @NotNull
        public P applyTopic() {
            return this.parentConsumer.apply(build());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.datatypes.MqttTopicImplBuilder
        @NotNull
        public Nested<P> self() {
            return this;
        }
    }

    MqttTopicImplBuilder() {
    }

    @NotNull
    public B addLevel(@Nullable String str) {
        Checks.notEmpty(str, "Topic level");
        StringBuilder sb2 = this.stringBuilder;
        if (sb2 == null) {
            this.stringBuilder = new StringBuilder(str);
        } else {
            sb2.append('/');
            sb2.append(str);
        }
        return (B) self();
    }

    @NotNull
    public MqttTopicImpl build() {
        Checks.state(this.stringBuilder != null, "At least one topic level must be added.");
        String string = this.stringBuilder.toString();
        Checks.state(true ^ string.isEmpty(), "Topic must be at least one character long.");
        return MqttTopicImpl.of(string);
    }

    @NotNull
    abstract B self();

    MqttTopicImplBuilder(@NotNull MqttTopicImpl mqttTopicImpl) {
        this.stringBuilder = new StringBuilder(mqttTopicImpl.toString());
    }
}