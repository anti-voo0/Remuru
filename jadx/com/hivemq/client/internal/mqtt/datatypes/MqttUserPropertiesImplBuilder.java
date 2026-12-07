package com.hivemq.client.internal.mqtt.datatypes;

import com.hivemq.client.internal.mqtt.datatypes.MqttUserPropertiesImplBuilder;
import com.hivemq.client.internal.mqtt.util.MqttChecks;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Checks;
import com.hivemq.client.internal.util.collections.ImmutableList;
import com.hivemq.client.mqtt.datatypes.MqttUtf8String;
import com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserProperties;
import com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserPropertiesBuilder;
import com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserPropertiesBuilderBase;
import com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserProperty;
import java.util.Collection;
import java.util.function.Function;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MqttUserPropertiesImplBuilder<B extends MqttUserPropertiesImplBuilder<B>> {
    private final ImmutableList.Builder<MqttUserPropertyImpl> listBuilder;

    public static class Default extends MqttUserPropertiesImplBuilder<Default> implements Mqtt5UserPropertiesBuilder {
        public Default() {
        }

        @Override // com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserPropertiesBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5UserPropertiesBuilderBase add(@Nullable MqttUtf8String mqttUtf8String, @Nullable MqttUtf8String mqttUtf8String2) {
            return (Mqtt5UserPropertiesBuilderBase) super.add(mqttUtf8String, mqttUtf8String2);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserPropertiesBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5UserPropertiesBuilderBase addAll(@Nullable Collection collection) {
            return (Mqtt5UserPropertiesBuilderBase) super.addAll((Collection<? extends Mqtt5UserProperty>) collection);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserPropertiesBuilder
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5UserProperties build() {
            return super.build();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.datatypes.MqttUserPropertiesImplBuilder
        @NotNull
        public Default self() {
            return this;
        }

        Default(@NotNull MqttUserPropertiesImpl mqttUserPropertiesImpl) {
            super(mqttUserPropertiesImpl);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserPropertiesBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5UserPropertiesBuilderBase add(@Nullable Mqtt5UserProperty mqtt5UserProperty) {
            return (Mqtt5UserPropertiesBuilderBase) super.add(mqtt5UserProperty);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserPropertiesBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5UserPropertiesBuilderBase addAll(@Nullable Stream stream) {
            return (Mqtt5UserPropertiesBuilderBase) super.addAll((Stream<? extends Mqtt5UserProperty>) stream);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserPropertiesBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5UserPropertiesBuilderBase add(@Nullable String str, @Nullable String str2) {
            return (Mqtt5UserPropertiesBuilderBase) super.add(str, str2);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserPropertiesBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5UserPropertiesBuilderBase addAll(@Nullable Mqtt5UserProperty[] mqtt5UserPropertyArr) {
            return (Mqtt5UserPropertiesBuilderBase) super.addAll(mqtt5UserPropertyArr);
        }
    }

    public static class Nested<P> extends MqttUserPropertiesImplBuilder<Nested<P>> implements Mqtt5UserPropertiesBuilder.Nested<P> {

        @NotNull
        private final Function<? super MqttUserPropertiesImpl, P> parentConsumer;

        public Nested(@NotNull MqttUserPropertiesImpl mqttUserPropertiesImpl, @NotNull Function<? super MqttUserPropertiesImpl, P> function) {
            super(mqttUserPropertiesImpl);
            this.parentConsumer = function;
        }

        @Override // com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserPropertiesBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5UserPropertiesBuilderBase add(@Nullable MqttUtf8String mqttUtf8String, @Nullable MqttUtf8String mqttUtf8String2) {
            return (Mqtt5UserPropertiesBuilderBase) super.add(mqttUtf8String, mqttUtf8String2);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserPropertiesBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5UserPropertiesBuilderBase addAll(@Nullable Collection collection) {
            return (Mqtt5UserPropertiesBuilderBase) super.addAll((Collection<? extends Mqtt5UserProperty>) collection);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserPropertiesBuilder.Nested
        @NotNull
        public P applyUserProperties() {
            return this.parentConsumer.apply(build());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.datatypes.MqttUserPropertiesImplBuilder
        @NotNull
        public Nested<P> self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserPropertiesBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5UserPropertiesBuilderBase add(@Nullable Mqtt5UserProperty mqtt5UserProperty) {
            return (Mqtt5UserPropertiesBuilderBase) super.add(mqtt5UserProperty);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserPropertiesBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5UserPropertiesBuilderBase addAll(@Nullable Stream stream) {
            return (Mqtt5UserPropertiesBuilderBase) super.addAll((Stream<? extends Mqtt5UserProperty>) stream);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserPropertiesBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5UserPropertiesBuilderBase add(@Nullable String str, @Nullable String str2) {
            return (Mqtt5UserPropertiesBuilderBase) super.add(str, str2);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserPropertiesBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5UserPropertiesBuilderBase addAll(@Nullable Mqtt5UserProperty[] mqtt5UserPropertyArr) {
            return (Mqtt5UserPropertiesBuilderBase) super.addAll(mqtt5UserPropertyArr);
        }
    }

    MqttUserPropertiesImplBuilder() {
        this.listBuilder = ImmutableList.builder();
    }

    @NotNull
    public B add(@Nullable String str, @Nullable String str2) {
        this.listBuilder.add(MqttUserPropertyImpl.of(str, str2));
        return (B) self();
    }

    @NotNull
    public B addAll(@Nullable Mqtt5UserProperty... mqtt5UserPropertyArr) {
        Checks.notNull(mqtt5UserPropertyArr, "User Properties");
        this.listBuilder.ensureFree(mqtt5UserPropertyArr.length);
        for (Mqtt5UserProperty mqtt5UserProperty : mqtt5UserPropertyArr) {
            add(mqtt5UserProperty);
        }
        return (B) self();
    }

    @NotNull
    public MqttUserPropertiesImpl build() {
        return MqttUserPropertiesImpl.build(this.listBuilder);
    }

    @NotNull
    abstract B self();

    MqttUserPropertiesImplBuilder(@NotNull MqttUserPropertiesImpl mqttUserPropertiesImpl) {
        ImmutableList<MqttUserPropertyImpl> immutableListAsList = mqttUserPropertiesImpl.asList();
        ImmutableList.Builder<MqttUserPropertyImpl> builder = ImmutableList.builder(immutableListAsList.size() + 1);
        this.listBuilder = builder;
        builder.addAll(immutableListAsList);
    }

    @NotNull
    public B add(@Nullable MqttUtf8String mqttUtf8String, @Nullable MqttUtf8String mqttUtf8String2) {
        this.listBuilder.add(MqttChecks.userProperty(mqttUtf8String, mqttUtf8String2));
        return (B) self();
    }

    @NotNull
    public B add(@Nullable Mqtt5UserProperty mqtt5UserProperty) {
        this.listBuilder.add(MqttChecks.userProperty(mqtt5UserProperty));
        return (B) self();
    }

    @NotNull
    public B addAll(@Nullable Collection<? extends Mqtt5UserProperty> collection) {
        Checks.notNull(collection, "User Properties");
        this.listBuilder.ensureFree(collection.size());
        collection.forEach(new a(this));
        return (B) self();
    }

    @NotNull
    public B addAll(@Nullable Stream<? extends Mqtt5UserProperty> stream) {
        Checks.notNull(stream, "User Properties");
        stream.forEach(new a(this));
        return (B) self();
    }
}