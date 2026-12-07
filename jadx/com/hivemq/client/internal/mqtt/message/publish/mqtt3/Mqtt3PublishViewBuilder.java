package com.hivemq.client.internal.mqtt.message.publish.mqtt3;

import com.hivemq.client.internal.mqtt.datatypes.MqttTopicImpl;
import com.hivemq.client.internal.mqtt.datatypes.MqttTopicImplBuilder;
import com.hivemq.client.internal.mqtt.message.publish.MqttPublish;
import com.hivemq.client.internal.mqtt.message.publish.MqttWillPublish;
import com.hivemq.client.internal.mqtt.message.publish.mqtt3.Mqtt3PublishViewBuilder;
import com.hivemq.client.internal.mqtt.util.MqttChecks;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.ByteBufferUtil;
import com.hivemq.client.internal.util.Checks;
import com.hivemq.client.mqtt.datatypes.MqttQos;
import com.hivemq.client.mqtt.datatypes.MqttTopic;
import com.hivemq.client.mqtt.datatypes.MqttTopicBuilder;
import com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3Publish;
import com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilder;
import com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase;
import com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3WillPublishBuilder;
import java.nio.ByteBuffer;
import java.util.function.Consumer;
import java.util.function.Function;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Mqtt3PublishViewBuilder<B extends Mqtt3PublishViewBuilder<B>> {

    @Nullable
    ByteBuffer payload;

    @NotNull
    MqttQos qos;
    boolean retain;

    @Nullable
    MqttTopicImpl topic;

    private static abstract class Base<B extends Base<B>> extends Mqtt3PublishViewBuilder<B> {
        Base() {
        }

        @NotNull
        public Mqtt3PublishView build() {
            Checks.notNull(this.topic, "Topic");
            return Mqtt3PublishView.of(this.topic, this.payload, this.qos, this.retain);
        }

        @NotNull
        public B payload(byte[] bArr) {
            this.payload = ByteBufferUtil.wrap(bArr);
            return self();
        }

        Base(@NotNull Mqtt3PublishView mqtt3PublishView) {
            super(mqtt3PublishView);
        }

        @NotNull
        public B payload(@Nullable ByteBuffer byteBuffer) {
            this.payload = ByteBufferUtil.slice(byteBuffer);
            return self();
        }
    }

    public static class Default extends Base<Default> implements Mqtt3PublishBuilder.Complete {
        public Default() {
        }

        @Override // com.hivemq.client.internal.mqtt.message.publish.mqtt3.Mqtt3PublishViewBuilder.Base, com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilder.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishView build() {
            return super.build();
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete payload(@Nullable ByteBuffer byteBuffer) {
            return (Mqtt3PublishBuilderBase.Complete) super.payload(byteBuffer);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete qos(@Nullable MqttQos mqttQos) {
            return (Mqtt3PublishBuilderBase.Complete) super.qos(mqttQos);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete retain(boolean z10) {
            return (Mqtt3PublishBuilderBase.Complete) super.retain(z10);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.hivemq.client.internal.mqtt.message.publish.mqtt3.Mqtt3PublishViewBuilder
        @NotNull
        public Default self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase
        public /* bridge */ /* synthetic */ MqttTopicBuilder.Nested topic() {
            return super.topic();
        }

        Default(@NotNull Mqtt3PublishView mqtt3PublishView) {
            super(mqtt3PublishView);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilder.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3Publish build() {
            return super.build();
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete payload(byte[] bArr) {
            return (Mqtt3PublishBuilderBase.Complete) super.payload(bArr);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete topic(@Nullable MqttTopic mqttTopic) {
            return (Mqtt3PublishBuilderBase.Complete) super.topic(mqttTopic);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete topic(@Nullable String str) {
            return (Mqtt3PublishBuilderBase.Complete) super.topic(str);
        }
    }

    public static class Nested<P> extends Base<Nested<P>> implements Mqtt3PublishBuilder.Nested.Complete<P> {

        @NotNull
        private final Function<? super Mqtt3PublishView, P> parentConsumer;

        public Nested(@NotNull Function<? super Mqtt3PublishView, P> function) {
            this.parentConsumer = function;
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilder.Nested.Complete
        @NotNull
        public P applyPublish() {
            return this.parentConsumer.apply(build());
        }

        @Override // com.hivemq.client.internal.mqtt.message.publish.mqtt3.Mqtt3PublishViewBuilder.Base, com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilder.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishView build() {
            return super.build();
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete payload(@Nullable ByteBuffer byteBuffer) {
            return (Mqtt3PublishBuilderBase.Complete) super.payload(byteBuffer);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete qos(@Nullable MqttQos mqttQos) {
            return (Mqtt3PublishBuilderBase.Complete) super.qos(mqttQos);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete retain(boolean z10) {
            return (Mqtt3PublishBuilderBase.Complete) super.retain(z10);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.hivemq.client.internal.mqtt.message.publish.mqtt3.Mqtt3PublishViewBuilder
        @NotNull
        public Nested<P> self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase
        public /* bridge */ /* synthetic */ MqttTopicBuilder.Nested topic() {
            return super.topic();
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete payload(byte[] bArr) {
            return (Mqtt3PublishBuilderBase.Complete) super.payload(bArr);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete topic(@Nullable MqttTopic mqttTopic) {
            return (Mqtt3PublishBuilderBase.Complete) super.topic(mqttTopic);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete topic(@Nullable String str) {
            return (Mqtt3PublishBuilderBase.Complete) super.topic(str);
        }
    }

    public static class Send<P> extends Base<Send<P>> implements Mqtt3PublishBuilder.Send.Complete<P> {

        @NotNull
        private final Function<? super Mqtt3PublishView, P> parentConsumer;

        public Send(@NotNull Function<? super Mqtt3PublishView, P> function) {
            this.parentConsumer = function;
        }

        @Override // com.hivemq.client.internal.mqtt.message.publish.mqtt3.Mqtt3PublishViewBuilder.Base, com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilder.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishView build() {
            return super.build();
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete payload(@Nullable ByteBuffer byteBuffer) {
            return (Mqtt3PublishBuilderBase.Complete) super.payload(byteBuffer);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete qos(@Nullable MqttQos mqttQos) {
            return (Mqtt3PublishBuilderBase.Complete) super.qos(mqttQos);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete retain(boolean z10) {
            return (Mqtt3PublishBuilderBase.Complete) super.retain(z10);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.hivemq.client.internal.mqtt.message.publish.mqtt3.Mqtt3PublishViewBuilder
        @NotNull
        public Send<P> self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilder.Send.Complete
        @NotNull
        public P send() {
            return this.parentConsumer.apply(build());
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase
        public /* bridge */ /* synthetic */ MqttTopicBuilder.Nested topic() {
            return super.topic();
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete payload(byte[] bArr) {
            return (Mqtt3PublishBuilderBase.Complete) super.payload(bArr);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete topic(@Nullable MqttTopic mqttTopic) {
            return (Mqtt3PublishBuilderBase.Complete) super.topic(mqttTopic);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete topic(@Nullable String str) {
            return (Mqtt3PublishBuilderBase.Complete) super.topic(str);
        }
    }

    public static class SendVoid extends Base<SendVoid> implements Mqtt3PublishBuilder.SendVoid.Complete {

        @NotNull
        private final Consumer<? super Mqtt3PublishView> parentConsumer;

        public SendVoid(@NotNull Consumer<? super Mqtt3PublishView> consumer) {
            this.parentConsumer = consumer;
        }

        @Override // com.hivemq.client.internal.mqtt.message.publish.mqtt3.Mqtt3PublishViewBuilder.Base, com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilder.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishView build() {
            return super.build();
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete payload(@Nullable ByteBuffer byteBuffer) {
            return (Mqtt3PublishBuilderBase.Complete) super.payload(byteBuffer);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete qos(@Nullable MqttQos mqttQos) {
            return (Mqtt3PublishBuilderBase.Complete) super.qos(mqttQos);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete retain(boolean z10) {
            return (Mqtt3PublishBuilderBase.Complete) super.retain(z10);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.hivemq.client.internal.mqtt.message.publish.mqtt3.Mqtt3PublishViewBuilder
        @NotNull
        public SendVoid self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilder.SendVoid.Complete
        public void send() {
            this.parentConsumer.accept(build());
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase
        public /* bridge */ /* synthetic */ MqttTopicBuilder.Nested topic() {
            return super.topic();
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete payload(byte[] bArr) {
            return (Mqtt3PublishBuilderBase.Complete) super.payload(bArr);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete topic(@Nullable MqttTopic mqttTopic) {
            return (Mqtt3PublishBuilderBase.Complete) super.topic(mqttTopic);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete topic(@Nullable String str) {
            return (Mqtt3PublishBuilderBase.Complete) super.topic(str);
        }
    }

    private static abstract class WillBase<B extends WillBase<B>> extends Mqtt3PublishViewBuilder<B> {
        WillBase() {
        }

        @NotNull
        public Mqtt3PublishView build() {
            Checks.notNull(this.topic, "Topic");
            return Mqtt3PublishView.willOf(this.topic, this.payload, this.qos, this.retain);
        }

        @NotNull
        public B payload(byte[] bArr) {
            this.payload = MqttChecks.binaryDataOrNull(bArr, "Payload");
            return self();
        }

        WillBase(@NotNull Mqtt3PublishView mqtt3PublishView) {
            super(mqtt3PublishView);
            if (mqtt3PublishView.getDelegate() instanceof MqttWillPublish) {
                return;
            }
            payload(this.payload);
        }

        @NotNull
        public B payload(@Nullable ByteBuffer byteBuffer) {
            this.payload = MqttChecks.binaryDataOrNull(byteBuffer, "Payload");
            return self();
        }
    }

    public static class WillDefault extends WillBase<WillDefault> implements Mqtt3WillPublishBuilder.Complete {
        public WillDefault() {
        }

        @Override // com.hivemq.client.internal.mqtt.message.publish.mqtt3.Mqtt3PublishViewBuilder.WillBase, com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3WillPublishBuilder.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishView build() {
            return super.build();
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete payload(@Nullable ByteBuffer byteBuffer) {
            return (Mqtt3PublishBuilderBase.Complete) super.payload(byteBuffer);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete qos(@Nullable MqttQos mqttQos) {
            return (Mqtt3PublishBuilderBase.Complete) super.qos(mqttQos);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete retain(boolean z10) {
            return (Mqtt3PublishBuilderBase.Complete) super.retain(z10);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.hivemq.client.internal.mqtt.message.publish.mqtt3.Mqtt3PublishViewBuilder
        @NotNull
        public WillDefault self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase
        public /* bridge */ /* synthetic */ MqttTopicBuilder.Nested topic() {
            return super.topic();
        }

        WillDefault(@NotNull Mqtt3PublishView mqtt3PublishView) {
            super(mqtt3PublishView);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3WillPublishBuilder.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3Publish build() {
            return super.build();
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete payload(byte[] bArr) {
            return (Mqtt3PublishBuilderBase.Complete) super.payload(bArr);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete topic(@Nullable MqttTopic mqttTopic) {
            return (Mqtt3PublishBuilderBase.Complete) super.topic(mqttTopic);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete topic(@Nullable String str) {
            return (Mqtt3PublishBuilderBase.Complete) super.topic(str);
        }
    }

    public static class WillNested<P> extends WillBase<WillNested<P>> implements Mqtt3WillPublishBuilder.Nested.Complete<P> {

        @NotNull
        private final Function<? super Mqtt3PublishView, P> parentConsumer;

        public WillNested(@NotNull Function<? super Mqtt3PublishView, P> function) {
            this.parentConsumer = function;
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3WillPublishBuilder.Nested.Complete
        @NotNull
        public P applyWillPublish() {
            return this.parentConsumer.apply(build());
        }

        @Override // com.hivemq.client.internal.mqtt.message.publish.mqtt3.Mqtt3PublishViewBuilder.WillBase, com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3WillPublishBuilder.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishView build() {
            return super.build();
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete payload(@Nullable ByteBuffer byteBuffer) {
            return (Mqtt3PublishBuilderBase.Complete) super.payload(byteBuffer);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete qos(@Nullable MqttQos mqttQos) {
            return (Mqtt3PublishBuilderBase.Complete) super.qos(mqttQos);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete retain(boolean z10) {
            return (Mqtt3PublishBuilderBase.Complete) super.retain(z10);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.hivemq.client.internal.mqtt.message.publish.mqtt3.Mqtt3PublishViewBuilder
        @NotNull
        public WillNested<P> self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase
        public /* bridge */ /* synthetic */ MqttTopicBuilder.Nested topic() {
            return super.topic();
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete payload(byte[] bArr) {
            return (Mqtt3PublishBuilderBase.Complete) super.payload(bArr);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete topic(@Nullable MqttTopic mqttTopic) {
            return (Mqtt3PublishBuilderBase.Complete) super.topic(mqttTopic);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3PublishBuilderBase.Complete topic(@Nullable String str) {
            return (Mqtt3PublishBuilderBase.Complete) super.topic(str);
        }
    }

    Mqtt3PublishViewBuilder() {
        this.qos = Mqtt3Publish.DEFAULT_QOS;
    }

    @NotNull
    public B qos(@Nullable MqttQos mqttQos) {
        this.qos = (MqttQos) Checks.notNull(mqttQos, "QoS");
        return (B) self();
    }

    @NotNull
    public B retain(boolean z10) {
        this.retain = z10;
        return (B) self();
    }

    @NotNull
    protected abstract B self();

    @NotNull
    public B topic(@Nullable String str) {
        this.topic = MqttTopicImpl.of(str);
        return (B) self();
    }

    Mqtt3PublishViewBuilder(@NotNull Mqtt3PublishView mqtt3PublishView) {
        this.qos = Mqtt3Publish.DEFAULT_QOS;
        MqttPublish delegate = mqtt3PublishView.getDelegate();
        this.topic = delegate.getTopic();
        this.payload = delegate.getRawPayload();
        this.qos = delegate.getQos();
        this.retain = delegate.isRetain();
    }

    @NotNull
    public B topic(@Nullable MqttTopic mqttTopic) {
        this.topic = MqttChecks.topic(mqttTopic);
        return (B) self();
    }

    public MqttTopicImplBuilder.Nested<B> topic() {
        return new MqttTopicImplBuilder.Nested<>(new Function() { // from class: com.hivemq.client.internal.mqtt.message.publish.mqtt3.d
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91367a.topic((MqttTopicImpl) obj);
            }
        });
    }
}