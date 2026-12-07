package com.hivemq.client.internal.mqtt.datatypes;

import com.hivemq.client.internal.mqtt.datatypes.MqttTopicFilterImplBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Checks;
import com.hivemq.client.mqtt.datatypes.MqttSharedTopicFilter;
import com.hivemq.client.mqtt.datatypes.MqttSharedTopicFilterBuilder;
import com.hivemq.client.mqtt.datatypes.MqttTopicFilter;
import com.hivemq.client.mqtt.datatypes.MqttTopicFilterBuilder;
import com.hivemq.client.mqtt.datatypes.MqttTopicFilterBuilderBase;
import java.util.function.Function;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MqttTopicFilterImplBuilder<B extends MqttTopicFilterImplBuilder<B>> {

    @Nullable
    StringBuilder stringBuilder;

    public static abstract class Base<B extends Base<B>> extends MqttTopicFilterImplBuilder<B> {
        Base() {
        }

        @NotNull
        public MqttTopicFilterImpl build() {
            Checks.state(this.stringBuilder != null, "At least one topic level must be added.");
            String string = this.stringBuilder.toString();
            Checks.state(true ^ string.isEmpty(), "Topic must be at least one character long.");
            return MqttTopicFilterImpl.of(string);
        }

        Base(@NotNull String str) {
            super(str);
        }

        Base(@NotNull MqttTopicFilterImpl mqttTopicFilterImpl) {
            super(mqttTopicFilterImpl);
        }
    }

    public static class Default extends Base<Default> implements MqttTopicFilterBuilder.Complete {
        public Default() {
        }

        @Override // com.hivemq.client.mqtt.datatypes.MqttTopicFilterBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttTopicFilterBuilderBase addLevel(@Nullable String str) {
            return (MqttTopicFilterBuilderBase) super.addLevel(str);
        }

        @Override // com.hivemq.client.mqtt.datatypes.MqttTopicFilterBuilder.End
        @NotNull
        public /* bridge */ /* synthetic */ MqttTopicFilter build() {
            return super.build();
        }

        @Override // com.hivemq.client.mqtt.datatypes.MqttTopicFilterBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttTopicFilterBuilderBase.End multiLevelWildcard() {
            return (MqttTopicFilterBuilderBase.End) super.multiLevelWildcard();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.datatypes.MqttTopicFilterImplBuilder
        @NotNull
        public Default self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.datatypes.MqttTopicFilterBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttTopicFilterBuilderBase singleLevelWildcard() {
            return (MqttTopicFilterBuilderBase) super.singleLevelWildcard();
        }

        Default(@NotNull String str) {
            super(str);
        }

        @Override // com.hivemq.client.mqtt.datatypes.MqttTopicFilterBuilderBase, com.hivemq.client.mqtt.datatypes.MqttTopicFilterBuilderBase.Complete
        @NotNull
        public SharedDefault share(@Nullable String str) {
            StringBuilder sb2 = this.stringBuilder;
            return sb2 == null ? new SharedDefault(str) : new SharedDefault(str, sb2.toString());
        }

        Default(@NotNull MqttTopicFilterImpl mqttTopicFilterImpl) {
            super(mqttTopicFilterImpl);
        }
    }

    public static class Nested<P> extends Base<Nested<P>> implements MqttTopicFilterBuilder.Nested.Complete<P> {

        @NotNull
        private final Function<? super MqttTopicFilterImpl, P> parentConsumer;

        public Nested(@NotNull Function<? super MqttTopicFilterImpl, P> function) {
            this.parentConsumer = function;
        }

        @Override // com.hivemq.client.mqtt.datatypes.MqttTopicFilterBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttTopicFilterBuilderBase addLevel(@Nullable String str) {
            return (MqttTopicFilterBuilderBase) super.addLevel(str);
        }

        @Override // com.hivemq.client.mqtt.datatypes.MqttTopicFilterBuilder.Nested.End
        @NotNull
        public P applyTopicFilter() {
            return this.parentConsumer.apply(build());
        }

        @Override // com.hivemq.client.mqtt.datatypes.MqttTopicFilterBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttTopicFilterBuilderBase.End multiLevelWildcard() {
            return (MqttTopicFilterBuilderBase.End) super.multiLevelWildcard();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.datatypes.MqttTopicFilterImplBuilder
        @NotNull
        public Nested<P> self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.datatypes.MqttTopicFilterBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttTopicFilterBuilderBase singleLevelWildcard() {
            return (MqttTopicFilterBuilderBase) super.singleLevelWildcard();
        }

        @Override // com.hivemq.client.mqtt.datatypes.MqttTopicFilterBuilderBase, com.hivemq.client.mqtt.datatypes.MqttTopicFilterBuilderBase.Complete
        @NotNull
        public SharedNested<P> share(@Nullable String str) {
            StringBuilder sb2 = this.stringBuilder;
            return sb2 == null ? new SharedNested<>(str, this.parentConsumer) : new SharedNested<>(str, sb2.toString(), this.parentConsumer);
        }
    }

    public static class SharedDefault extends SharedBase<SharedDefault> implements MqttSharedTopicFilterBuilder.Complete {
        public SharedDefault(@Nullable String str) {
            super(str);
        }

        @Override // com.hivemq.client.mqtt.datatypes.MqttTopicFilterBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttTopicFilterBuilderBase addLevel(@Nullable String str) {
            return (MqttTopicFilterBuilderBase) super.addLevel(str);
        }

        @Override // com.hivemq.client.mqtt.datatypes.MqttSharedTopicFilterBuilder.End
        @NotNull
        public /* bridge */ /* synthetic */ MqttSharedTopicFilter build() {
            return super.build();
        }

        @Override // com.hivemq.client.mqtt.datatypes.MqttTopicFilterBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttTopicFilterBuilderBase.End multiLevelWildcard() {
            return (MqttTopicFilterBuilderBase.End) super.multiLevelWildcard();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.datatypes.MqttTopicFilterImplBuilder
        @NotNull
        public SharedDefault self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.datatypes.MqttTopicFilterBuilderBase, com.hivemq.client.mqtt.datatypes.MqttTopicFilterBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ MqttTopicFilterBuilderBase.SharedBase share(@Nullable String str) {
            return (MqttTopicFilterBuilderBase.SharedBase) super.share(str);
        }

        @Override // com.hivemq.client.mqtt.datatypes.MqttTopicFilterBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttTopicFilterBuilderBase singleLevelWildcard() {
            return (MqttTopicFilterBuilderBase) super.singleLevelWildcard();
        }

        SharedDefault(@Nullable String str, @NotNull String str2) {
            super(str, str2);
        }

        SharedDefault(@NotNull MqttSharedTopicFilterImpl mqttSharedTopicFilterImpl) {
            super(mqttSharedTopicFilterImpl);
        }
    }

    MqttTopicFilterImplBuilder() {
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
    public B multiLevelWildcard() {
        StringBuilder sb2 = this.stringBuilder;
        if (sb2 == null) {
            this.stringBuilder = new StringBuilder(1);
        } else {
            sb2.append('/');
        }
        this.stringBuilder.append(MqttTopicFilter.MULTI_LEVEL_WILDCARD);
        return (B) self();
    }

    @NotNull
    abstract B self();

    @NotNull
    public B singleLevelWildcard() {
        StringBuilder sb2 = this.stringBuilder;
        if (sb2 == null) {
            this.stringBuilder = new StringBuilder();
        } else {
            sb2.append('/');
        }
        this.stringBuilder.append('+');
        return (B) self();
    }

    public static abstract class SharedBase<B extends SharedBase<B>> extends MqttTopicFilterImplBuilder<B> {

        @NotNull
        private String shareName;

        SharedBase(@Nullable String str) {
            this.shareName = (String) Checks.notNull(str, "Share name");
        }

        @NotNull
        public MqttSharedTopicFilterImpl build() {
            Checks.state(this.stringBuilder != null, "At least one topic level must be added.");
            String string = this.stringBuilder.toString();
            Checks.state(true ^ string.isEmpty(), "Topic must be at least one character long.");
            return MqttSharedTopicFilterImpl.of(this.shareName, string);
        }

        @NotNull
        public B share(@Nullable String str) {
            this.shareName = (String) Checks.notNull(str, "Share name");
            return self();
        }

        SharedBase(@Nullable String str, @NotNull String str2) {
            super(str2);
            this.shareName = (String) Checks.notNull(str, "Share name");
        }

        SharedBase(@NotNull MqttSharedTopicFilterImpl mqttSharedTopicFilterImpl) {
            super(mqttSharedTopicFilterImpl);
            this.shareName = mqttSharedTopicFilterImpl.getShareName();
        }
    }

    public static class SharedNested<P> extends SharedBase<SharedNested<P>> implements MqttSharedTopicFilterBuilder.Nested.Complete<P> {

        @NotNull
        private final Function<? super MqttSharedTopicFilterImpl, P> parentConsumer;

        SharedNested(@Nullable String str, @NotNull Function<? super MqttSharedTopicFilterImpl, P> function) {
            super(str);
            this.parentConsumer = function;
        }

        @Override // com.hivemq.client.mqtt.datatypes.MqttTopicFilterBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttTopicFilterBuilderBase addLevel(@Nullable String str) {
            return (MqttTopicFilterBuilderBase) super.addLevel(str);
        }

        @Override // com.hivemq.client.mqtt.datatypes.MqttSharedTopicFilterBuilder.Nested.End
        @NotNull
        public P applyTopicFilter() {
            return this.parentConsumer.apply(build());
        }

        @Override // com.hivemq.client.mqtt.datatypes.MqttTopicFilterBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttTopicFilterBuilderBase.End multiLevelWildcard() {
            return (MqttTopicFilterBuilderBase.End) super.multiLevelWildcard();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.datatypes.MqttTopicFilterImplBuilder
        @NotNull
        public SharedNested<P> self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.datatypes.MqttTopicFilterBuilderBase, com.hivemq.client.mqtt.datatypes.MqttTopicFilterBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ MqttTopicFilterBuilderBase.SharedBase share(@Nullable String str) {
            return (MqttTopicFilterBuilderBase.SharedBase) super.share(str);
        }

        @Override // com.hivemq.client.mqtt.datatypes.MqttTopicFilterBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttTopicFilterBuilderBase singleLevelWildcard() {
            return (MqttTopicFilterBuilderBase) super.singleLevelWildcard();
        }

        SharedNested(@Nullable String str, @NotNull String str2, @NotNull Function<? super MqttSharedTopicFilterImpl, P> function) {
            super(str, str2);
            this.parentConsumer = function;
        }
    }

    MqttTopicFilterImplBuilder(@NotNull String str) {
        this.stringBuilder = new StringBuilder(str);
    }

    MqttTopicFilterImplBuilder(@NotNull MqttTopicFilterImpl mqttTopicFilterImpl) {
        this.stringBuilder = new StringBuilder(mqttTopicFilterImpl.getTopicFilterString());
    }
}