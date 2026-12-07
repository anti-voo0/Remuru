package com.hivemq.client.internal.mqtt.message.publish;

import com.hivemq.client.internal.mqtt.datatypes.MqttTopicImpl;
import com.hivemq.client.internal.mqtt.datatypes.MqttTopicImplBuilder;
import com.hivemq.client.internal.mqtt.datatypes.MqttUserPropertiesImpl;
import com.hivemq.client.internal.mqtt.datatypes.MqttUserPropertiesImplBuilder;
import com.hivemq.client.internal.mqtt.datatypes.MqttUtf8StringImpl;
import com.hivemq.client.internal.mqtt.message.publish.MqttPublishBuilder;
import com.hivemq.client.internal.mqtt.util.MqttChecks;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.ByteBufferUtil;
import com.hivemq.client.internal.util.Checks;
import com.hivemq.client.mqtt.datatypes.MqttQos;
import com.hivemq.client.mqtt.datatypes.MqttTopic;
import com.hivemq.client.mqtt.datatypes.MqttTopicBuilder;
import com.hivemq.client.mqtt.datatypes.MqttUtf8String;
import com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserProperties;
import com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserPropertiesBuilder;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PayloadFormatIndicator;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5Publish;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilder;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5WillPublish;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5WillPublishBuilder;
import java.nio.ByteBuffer;
import java.util.function.Function;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MqttPublishBuilder<B extends MqttPublishBuilder<B>> {

    @Nullable
    MqttUtf8StringImpl contentType;

    @Nullable
    ByteBuffer correlationData;
    long messageExpiryInterval;

    @Nullable
    ByteBuffer payload;

    @Nullable
    Mqtt5PayloadFormatIndicator payloadFormatIndicator;

    @NotNull
    MqttQos qos;

    @Nullable
    MqttTopicImpl responseTopic;
    boolean retain;

    @Nullable
    MqttTopicImpl topic;

    @NotNull
    MqttUserPropertiesImpl userProperties;

    private static abstract class Base<B extends Base<B>> extends MqttPublishBuilder<B> {
        Base() {
        }

        @NotNull
        public WillDefault asWill() {
            return new WillDefault(this);
        }

        @NotNull
        public MqttPublish build() {
            Checks.notNull(this.topic, "Topic");
            return new MqttPublish(this.topic, this.payload, this.qos, this.retain, this.messageExpiryInterval, this.payloadFormatIndicator, this.contentType, this.responseTopic, this.correlationData, this.userProperties, null);
        }

        @NotNull
        public B payload(byte[] bArr) {
            this.payload = ByteBufferUtil.wrap(bArr);
            return self();
        }

        Base(@NotNull MqttPublish mqttPublish) {
            super(mqttPublish);
        }

        @NotNull
        public B payload(@Nullable ByteBuffer byteBuffer) {
            this.payload = ByteBufferUtil.slice(byteBuffer);
            return self();
        }
    }

    public static class Default extends Base<Default> implements Mqtt5PublishBuilder.Complete {
        public Default() {
        }

        @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublishBuilder.Base, com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilder.Complete, com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilder
        @NotNull
        public /* bridge */ /* synthetic */ WillDefault asWill() {
            return super.asWill();
        }

        @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublishBuilder.Base, com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilder.Complete
        @NotNull
        public /* bridge */ /* synthetic */ MqttPublish build() {
            return super.build();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete contentType(@Nullable MqttUtf8String mqttUtf8String) {
            return (Mqtt5PublishBuilderBase.Complete) super.contentType(mqttUtf8String);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete correlationData(@Nullable ByteBuffer byteBuffer) {
            return (Mqtt5PublishBuilderBase.Complete) super.correlationData(byteBuffer);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete messageExpiryInterval(long j10) {
            return (Mqtt5PublishBuilderBase.Complete) super.messageExpiryInterval(j10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete noMessageExpiry() {
            return (Mqtt5PublishBuilderBase.Complete) super.noMessageExpiry();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete payload(@Nullable ByteBuffer byteBuffer) {
            return (Mqtt5PublishBuilderBase.Complete) super.payload(byteBuffer);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete payloadFormatIndicator(@Nullable Mqtt5PayloadFormatIndicator mqtt5PayloadFormatIndicator) {
            return (Mqtt5PublishBuilderBase.Complete) super.payloadFormatIndicator(mqtt5PayloadFormatIndicator);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete qos(@Nullable MqttQos mqttQos) {
            return (Mqtt5PublishBuilderBase.Complete) super.qos(mqttQos);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        public /* bridge */ /* synthetic */ MqttTopicBuilder.Nested responseTopic() {
            return super.responseTopic();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete retain(boolean z10) {
            return (Mqtt5PublishBuilderBase.Complete) super.retain(z10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublishBuilder
        @NotNull
        public Default self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase
        public /* bridge */ /* synthetic */ MqttTopicBuilder.Nested topic() {
            return super.topic();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        public /* bridge */ /* synthetic */ Mqtt5UserPropertiesBuilder.Nested userProperties() {
            return super.userProperties();
        }

        Default(@NotNull MqttPublish mqttPublish) {
            super(mqttPublish);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilder.Complete, com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilder
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5WillPublishBuilder.Complete asWill() {
            return super.asWill();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilder.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5Publish build() {
            return super.build();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete contentType(@Nullable String str) {
            return (Mqtt5PublishBuilderBase.Complete) super.contentType(str);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete correlationData(byte[] bArr) {
            return (Mqtt5PublishBuilderBase.Complete) super.correlationData(bArr);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete payload(byte[] bArr) {
            return (Mqtt5PublishBuilderBase.Complete) super.payload(bArr);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete responseTopic(@Nullable MqttTopic mqttTopic) {
            return (Mqtt5PublishBuilderBase.Complete) super.responseTopic(mqttTopic);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete topic(@Nullable MqttTopic mqttTopic) {
            return (Mqtt5PublishBuilderBase.Complete) super.topic(mqttTopic);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete userProperties(@Nullable Mqtt5UserProperties mqtt5UserProperties) {
            return (Mqtt5PublishBuilderBase.Complete) super.userProperties(mqtt5UserProperties);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilder.Complete, com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilder
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5WillPublishBuilder asWill() {
            return super.asWill();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete responseTopic(@Nullable String str) {
            return (Mqtt5PublishBuilderBase.Complete) super.responseTopic(str);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete topic(@Nullable String str) {
            return (Mqtt5PublishBuilderBase.Complete) super.topic(str);
        }
    }

    public static class Nested<P> extends Base<Nested<P>> implements Mqtt5PublishBuilder.Nested.Complete<P> {

        @NotNull
        private final Function<? super MqttPublish, P> parentConsumer;

        public Nested(@NotNull Function<? super MqttPublish, P> function) {
            this.parentConsumer = function;
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilder.Nested.Complete
        @NotNull
        public P applyPublish() {
            return this.parentConsumer.apply(build());
        }

        @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublishBuilder.Base, com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilder.Complete, com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilder
        @NotNull
        public /* bridge */ /* synthetic */ WillDefault asWill() {
            return super.asWill();
        }

        @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublishBuilder.Base, com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilder.Complete
        @NotNull
        public /* bridge */ /* synthetic */ MqttPublish build() {
            return super.build();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete contentType(@Nullable MqttUtf8String mqttUtf8String) {
            return (Mqtt5PublishBuilderBase.Complete) super.contentType(mqttUtf8String);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete correlationData(@Nullable ByteBuffer byteBuffer) {
            return (Mqtt5PublishBuilderBase.Complete) super.correlationData(byteBuffer);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete messageExpiryInterval(long j10) {
            return (Mqtt5PublishBuilderBase.Complete) super.messageExpiryInterval(j10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete noMessageExpiry() {
            return (Mqtt5PublishBuilderBase.Complete) super.noMessageExpiry();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete payload(@Nullable ByteBuffer byteBuffer) {
            return (Mqtt5PublishBuilderBase.Complete) super.payload(byteBuffer);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete payloadFormatIndicator(@Nullable Mqtt5PayloadFormatIndicator mqtt5PayloadFormatIndicator) {
            return (Mqtt5PublishBuilderBase.Complete) super.payloadFormatIndicator(mqtt5PayloadFormatIndicator);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete qos(@Nullable MqttQos mqttQos) {
            return (Mqtt5PublishBuilderBase.Complete) super.qos(mqttQos);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        public /* bridge */ /* synthetic */ MqttTopicBuilder.Nested responseTopic() {
            return super.responseTopic();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete retain(boolean z10) {
            return (Mqtt5PublishBuilderBase.Complete) super.retain(z10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublishBuilder
        @NotNull
        public Nested<P> self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase
        public /* bridge */ /* synthetic */ MqttTopicBuilder.Nested topic() {
            return super.topic();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        public /* bridge */ /* synthetic */ Mqtt5UserPropertiesBuilder.Nested userProperties() {
            return super.userProperties();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete contentType(@Nullable String str) {
            return (Mqtt5PublishBuilderBase.Complete) super.contentType(str);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete correlationData(byte[] bArr) {
            return (Mqtt5PublishBuilderBase.Complete) super.correlationData(bArr);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete payload(byte[] bArr) {
            return (Mqtt5PublishBuilderBase.Complete) super.payload(bArr);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete responseTopic(@Nullable MqttTopic mqttTopic) {
            return (Mqtt5PublishBuilderBase.Complete) super.responseTopic(mqttTopic);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete topic(@Nullable MqttTopic mqttTopic) {
            return (Mqtt5PublishBuilderBase.Complete) super.topic(mqttTopic);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete userProperties(@Nullable Mqtt5UserProperties mqtt5UserProperties) {
            return (Mqtt5PublishBuilderBase.Complete) super.userProperties(mqtt5UserProperties);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete responseTopic(@Nullable String str) {
            return (Mqtt5PublishBuilderBase.Complete) super.responseTopic(str);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete topic(@Nullable String str) {
            return (Mqtt5PublishBuilderBase.Complete) super.topic(str);
        }
    }

    public static class Send<P> extends Base<Send<P>> implements Mqtt5PublishBuilder.Send.Complete<P> {

        @NotNull
        private final Function<? super MqttPublish, P> parentConsumer;

        public Send(@NotNull Function<? super MqttPublish, P> function) {
            this.parentConsumer = function;
        }

        @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublishBuilder.Base, com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilder.Complete, com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilder
        @NotNull
        public /* bridge */ /* synthetic */ WillDefault asWill() {
            return super.asWill();
        }

        @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublishBuilder.Base, com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilder.Complete
        @NotNull
        public /* bridge */ /* synthetic */ MqttPublish build() {
            return super.build();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete contentType(@Nullable MqttUtf8String mqttUtf8String) {
            return (Mqtt5PublishBuilderBase.Complete) super.contentType(mqttUtf8String);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete correlationData(@Nullable ByteBuffer byteBuffer) {
            return (Mqtt5PublishBuilderBase.Complete) super.correlationData(byteBuffer);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete messageExpiryInterval(long j10) {
            return (Mqtt5PublishBuilderBase.Complete) super.messageExpiryInterval(j10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete noMessageExpiry() {
            return (Mqtt5PublishBuilderBase.Complete) super.noMessageExpiry();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete payload(@Nullable ByteBuffer byteBuffer) {
            return (Mqtt5PublishBuilderBase.Complete) super.payload(byteBuffer);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete payloadFormatIndicator(@Nullable Mqtt5PayloadFormatIndicator mqtt5PayloadFormatIndicator) {
            return (Mqtt5PublishBuilderBase.Complete) super.payloadFormatIndicator(mqtt5PayloadFormatIndicator);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete qos(@Nullable MqttQos mqttQos) {
            return (Mqtt5PublishBuilderBase.Complete) super.qos(mqttQos);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        public /* bridge */ /* synthetic */ MqttTopicBuilder.Nested responseTopic() {
            return super.responseTopic();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete retain(boolean z10) {
            return (Mqtt5PublishBuilderBase.Complete) super.retain(z10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublishBuilder
        @NotNull
        public Send<P> self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilder.Send.Complete
        @NotNull
        public P send() {
            return this.parentConsumer.apply(build());
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase
        public /* bridge */ /* synthetic */ MqttTopicBuilder.Nested topic() {
            return super.topic();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        public /* bridge */ /* synthetic */ Mqtt5UserPropertiesBuilder.Nested userProperties() {
            return super.userProperties();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete contentType(@Nullable String str) {
            return (Mqtt5PublishBuilderBase.Complete) super.contentType(str);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete correlationData(byte[] bArr) {
            return (Mqtt5PublishBuilderBase.Complete) super.correlationData(bArr);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete payload(byte[] bArr) {
            return (Mqtt5PublishBuilderBase.Complete) super.payload(bArr);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete responseTopic(@Nullable MqttTopic mqttTopic) {
            return (Mqtt5PublishBuilderBase.Complete) super.responseTopic(mqttTopic);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete topic(@Nullable MqttTopic mqttTopic) {
            return (Mqtt5PublishBuilderBase.Complete) super.topic(mqttTopic);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete userProperties(@Nullable Mqtt5UserProperties mqtt5UserProperties) {
            return (Mqtt5PublishBuilderBase.Complete) super.userProperties(mqtt5UserProperties);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete responseTopic(@Nullable String str) {
            return (Mqtt5PublishBuilderBase.Complete) super.responseTopic(str);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete topic(@Nullable String str) {
            return (Mqtt5PublishBuilderBase.Complete) super.topic(str);
        }
    }

    public static class WillDefault extends WillBase<WillDefault> implements Mqtt5WillPublishBuilder.Complete {
        public WillDefault() {
        }

        @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublishBuilder.WillBase, com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5WillPublishBuilder.Complete
        @NotNull
        public /* bridge */ /* synthetic */ MqttWillPublish build() {
            return super.build();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete contentType(@Nullable MqttUtf8String mqttUtf8String) {
            return (Mqtt5PublishBuilderBase.Complete) super.contentType(mqttUtf8String);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete correlationData(@Nullable ByteBuffer byteBuffer) {
            return (Mqtt5PublishBuilderBase.Complete) super.correlationData(byteBuffer);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.WillBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.WillBase.Complete delayInterval(long j10) {
            return (Mqtt5PublishBuilderBase.WillBase.Complete) super.delayInterval(j10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete messageExpiryInterval(long j10) {
            return (Mqtt5PublishBuilderBase.Complete) super.messageExpiryInterval(j10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete noMessageExpiry() {
            return (Mqtt5PublishBuilderBase.Complete) super.noMessageExpiry();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete payload(@Nullable ByteBuffer byteBuffer) {
            return (Mqtt5PublishBuilderBase.Complete) super.payload(byteBuffer);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete payloadFormatIndicator(@Nullable Mqtt5PayloadFormatIndicator mqtt5PayloadFormatIndicator) {
            return (Mqtt5PublishBuilderBase.Complete) super.payloadFormatIndicator(mqtt5PayloadFormatIndicator);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete qos(@Nullable MqttQos mqttQos) {
            return (Mqtt5PublishBuilderBase.Complete) super.qos(mqttQos);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        public /* bridge */ /* synthetic */ MqttTopicBuilder.Nested responseTopic() {
            return super.responseTopic();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete retain(boolean z10) {
            return (Mqtt5PublishBuilderBase.Complete) super.retain(z10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublishBuilder
        @NotNull
        public WillDefault self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase
        public /* bridge */ /* synthetic */ MqttTopicBuilder.Nested topic() {
            return super.topic();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        public /* bridge */ /* synthetic */ Mqtt5UserPropertiesBuilder.Nested userProperties() {
            return super.userProperties();
        }

        WillDefault(@NotNull MqttPublish mqttPublish) {
            super(mqttPublish);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5WillPublishBuilder.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5WillPublish build() {
            return super.build();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete contentType(@Nullable String str) {
            return (Mqtt5PublishBuilderBase.Complete) super.contentType(str);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete correlationData(byte[] bArr) {
            return (Mqtt5PublishBuilderBase.Complete) super.correlationData(bArr);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete payload(byte[] bArr) {
            return (Mqtt5PublishBuilderBase.Complete) super.payload(bArr);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete responseTopic(@Nullable MqttTopic mqttTopic) {
            return (Mqtt5PublishBuilderBase.Complete) super.responseTopic(mqttTopic);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete topic(@Nullable MqttTopic mqttTopic) {
            return (Mqtt5PublishBuilderBase.Complete) super.topic(mqttTopic);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete userProperties(@Nullable Mqtt5UserProperties mqtt5UserProperties) {
            return (Mqtt5PublishBuilderBase.Complete) super.userProperties(mqtt5UserProperties);
        }

        WillDefault(@NotNull MqttPublishBuilder<?> mqttPublishBuilder) {
            super(mqttPublishBuilder);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete responseTopic(@Nullable String str) {
            return (Mqtt5PublishBuilderBase.Complete) super.responseTopic(str);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete topic(@Nullable String str) {
            return (Mqtt5PublishBuilderBase.Complete) super.topic(str);
        }
    }

    public static class WillNested<P> extends WillBase<WillNested<P>> implements Mqtt5WillPublishBuilder.Nested.Complete<P> {

        @NotNull
        private final Function<? super MqttWillPublish, P> parentConsumer;

        public WillNested(@NotNull Function<? super MqttWillPublish, P> function) {
            this.parentConsumer = function;
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5WillPublishBuilder.Nested.Complete
        @NotNull
        public P applyWillPublish() {
            return this.parentConsumer.apply(build());
        }

        @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublishBuilder.WillBase, com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5WillPublishBuilder.Complete
        @NotNull
        public /* bridge */ /* synthetic */ MqttWillPublish build() {
            return super.build();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete contentType(@Nullable MqttUtf8String mqttUtf8String) {
            return (Mqtt5PublishBuilderBase.Complete) super.contentType(mqttUtf8String);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete correlationData(@Nullable ByteBuffer byteBuffer) {
            return (Mqtt5PublishBuilderBase.Complete) super.correlationData(byteBuffer);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.WillBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.WillBase.Complete delayInterval(long j10) {
            return (Mqtt5PublishBuilderBase.WillBase.Complete) super.delayInterval(j10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete messageExpiryInterval(long j10) {
            return (Mqtt5PublishBuilderBase.Complete) super.messageExpiryInterval(j10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete noMessageExpiry() {
            return (Mqtt5PublishBuilderBase.Complete) super.noMessageExpiry();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete payload(@Nullable ByteBuffer byteBuffer) {
            return (Mqtt5PublishBuilderBase.Complete) super.payload(byteBuffer);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete payloadFormatIndicator(@Nullable Mqtt5PayloadFormatIndicator mqtt5PayloadFormatIndicator) {
            return (Mqtt5PublishBuilderBase.Complete) super.payloadFormatIndicator(mqtt5PayloadFormatIndicator);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete qos(@Nullable MqttQos mqttQos) {
            return (Mqtt5PublishBuilderBase.Complete) super.qos(mqttQos);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        public /* bridge */ /* synthetic */ MqttTopicBuilder.Nested responseTopic() {
            return super.responseTopic();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete retain(boolean z10) {
            return (Mqtt5PublishBuilderBase.Complete) super.retain(z10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublishBuilder
        @NotNull
        public WillNested<P> self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase
        public /* bridge */ /* synthetic */ MqttTopicBuilder.Nested topic() {
            return super.topic();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        public /* bridge */ /* synthetic */ Mqtt5UserPropertiesBuilder.Nested userProperties() {
            return super.userProperties();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete contentType(@Nullable String str) {
            return (Mqtt5PublishBuilderBase.Complete) super.contentType(str);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete correlationData(byte[] bArr) {
            return (Mqtt5PublishBuilderBase.Complete) super.correlationData(bArr);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete payload(byte[] bArr) {
            return (Mqtt5PublishBuilderBase.Complete) super.payload(bArr);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete responseTopic(@Nullable MqttTopic mqttTopic) {
            return (Mqtt5PublishBuilderBase.Complete) super.responseTopic(mqttTopic);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete topic(@Nullable MqttTopic mqttTopic) {
            return (Mqtt5PublishBuilderBase.Complete) super.topic(mqttTopic);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete userProperties(@Nullable Mqtt5UserProperties mqtt5UserProperties) {
            return (Mqtt5PublishBuilderBase.Complete) super.userProperties(mqtt5UserProperties);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete responseTopic(@Nullable String str) {
            return (Mqtt5PublishBuilderBase.Complete) super.responseTopic(str);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5PublishBuilderBase.Complete topic(@Nullable String str) {
            return (Mqtt5PublishBuilderBase.Complete) super.topic(str);
        }
    }

    MqttPublishBuilder() {
        this.qos = Mqtt5Publish.DEFAULT_QOS;
        this.messageExpiryInterval = Long.MAX_VALUE;
        this.userProperties = MqttUserPropertiesImpl.NO_USER_PROPERTIES;
    }

    @NotNull
    public B contentType(@Nullable String str) {
        this.contentType = MqttChecks.stringOrNull(str, "Content type");
        return (B) self();
    }

    @NotNull
    public B correlationData(byte[] bArr) {
        this.correlationData = MqttChecks.binaryDataOrNull(bArr, "Correlation data");
        return (B) self();
    }

    @NotNull
    public B messageExpiryInterval(long j10) {
        this.messageExpiryInterval = Checks.unsignedInt(j10, "Message expiry interval");
        return (B) self();
    }

    @NotNull
    public B noMessageExpiry() {
        this.messageExpiryInterval = Long.MAX_VALUE;
        return (B) self();
    }

    @NotNull
    public B payloadFormatIndicator(@Nullable Mqtt5PayloadFormatIndicator mqtt5PayloadFormatIndicator) {
        this.payloadFormatIndicator = mqtt5PayloadFormatIndicator;
        return (B) self();
    }

    @NotNull
    public B qos(@Nullable MqttQos mqttQos) {
        this.qos = (MqttQos) Checks.notNull(mqttQos, "QoS");
        return (B) self();
    }

    @NotNull
    public B responseTopic(@Nullable String str) {
        this.responseTopic = str == null ? null : MqttTopicImpl.of(str, "Response topic");
        return (B) self();
    }

    @NotNull
    public B retain(boolean z10) {
        this.retain = z10;
        return (B) self();
    }

    @NotNull
    abstract B self();

    @NotNull
    public B topic(@Nullable String str) {
        this.topic = MqttTopicImpl.of(str);
        return (B) self();
    }

    @NotNull
    public B userProperties(@Nullable Mqtt5UserProperties mqtt5UserProperties) {
        this.userProperties = MqttChecks.userProperties(mqtt5UserProperties);
        return (B) self();
    }

    private static abstract class WillBase<B extends WillBase<B>> extends MqttPublishBuilder<B> {
        private long delayInterval;

        WillBase() {
            this.delayInterval = 0L;
        }

        @NotNull
        public MqttWillPublish build() {
            Checks.notNull(this.topic, "Topic");
            return new MqttWillPublish(this.topic, this.payload, this.qos, this.retain, this.messageExpiryInterval, this.payloadFormatIndicator, this.contentType, this.responseTopic, this.correlationData, this.userProperties, this.delayInterval);
        }

        @NotNull
        public B delayInterval(long j10) {
            this.delayInterval = Checks.unsignedInt(j10, "Will delay interval");
            return self();
        }

        @NotNull
        public B payload(byte[] bArr) {
            this.payload = MqttChecks.binaryDataOrNull(bArr, "Payload");
            return self();
        }

        WillBase(@NotNull MqttPublish mqttPublish) {
            super(mqttPublish);
            this.delayInterval = 0L;
            if (mqttPublish instanceof MqttWillPublish) {
                this.delayInterval = ((MqttWillPublish) mqttPublish).getDelayInterval();
            } else {
                payload(this.payload);
            }
        }

        @NotNull
        public B payload(@Nullable ByteBuffer byteBuffer) {
            this.payload = MqttChecks.binaryDataOrNull(byteBuffer, "Payload");
            return self();
        }

        WillBase(@NotNull MqttPublishBuilder<?> mqttPublishBuilder) {
            super(mqttPublishBuilder);
            this.delayInterval = 0L;
            if (mqttPublishBuilder instanceof WillBase) {
                this.delayInterval = ((WillBase) mqttPublishBuilder).delayInterval;
            } else {
                payload(this.payload);
            }
        }
    }

    @NotNull
    public B contentType(@Nullable MqttUtf8String mqttUtf8String) {
        this.contentType = MqttChecks.stringOrNull(mqttUtf8String, "Content type");
        return (B) self();
    }

    @NotNull
    public B correlationData(@Nullable ByteBuffer byteBuffer) {
        this.correlationData = MqttChecks.binaryDataOrNull(byteBuffer, "Correlation data");
        return (B) self();
    }

    @NotNull
    public B responseTopic(@Nullable MqttTopic mqttTopic) {
        this.responseTopic = (MqttTopicImpl) Checks.notImplementedOrNull(mqttTopic, MqttTopicImpl.class, "Response topic");
        return (B) self();
    }

    @NotNull
    public B topic(@Nullable MqttTopic mqttTopic) {
        this.topic = MqttChecks.topic(mqttTopic);
        return (B) self();
    }

    public MqttUserPropertiesImplBuilder.Nested<B> userProperties() {
        return new MqttUserPropertiesImplBuilder.Nested<>(this.userProperties, new Function() { // from class: com.hivemq.client.internal.mqtt.message.publish.b
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91365a.userProperties((MqttUserPropertiesImpl) obj);
            }
        });
    }

    MqttPublishBuilder(@NotNull MqttPublish mqttPublish) {
        this.qos = Mqtt5Publish.DEFAULT_QOS;
        this.messageExpiryInterval = Long.MAX_VALUE;
        this.userProperties = MqttUserPropertiesImpl.NO_USER_PROPERTIES;
        this.topic = mqttPublish.getTopic();
        this.payload = mqttPublish.getRawPayload();
        this.qos = mqttPublish.getQos();
        this.retain = mqttPublish.isRetain();
        this.messageExpiryInterval = mqttPublish.getRawMessageExpiryInterval();
        this.payloadFormatIndicator = mqttPublish.getRawPayloadFormatIndicator();
        this.contentType = mqttPublish.getRawContentType();
        this.responseTopic = mqttPublish.getRawResponseTopic();
        this.correlationData = mqttPublish.getRawCorrelationData();
        this.userProperties = mqttPublish.getUserProperties();
    }

    public MqttTopicImplBuilder.Nested<B> responseTopic() {
        return new MqttTopicImplBuilder.Nested<>(new Function() { // from class: com.hivemq.client.internal.mqtt.message.publish.a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91364a.responseTopic((MqttTopicImpl) obj);
            }
        });
    }

    public MqttTopicImplBuilder.Nested<B> topic() {
        return new MqttTopicImplBuilder.Nested<>(new Function() { // from class: com.hivemq.client.internal.mqtt.message.publish.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91366a.topic((MqttTopicImpl) obj);
            }
        });
    }

    MqttPublishBuilder(@NotNull MqttPublishBuilder<?> mqttPublishBuilder) {
        this.qos = Mqtt5Publish.DEFAULT_QOS;
        this.messageExpiryInterval = Long.MAX_VALUE;
        this.userProperties = MqttUserPropertiesImpl.NO_USER_PROPERTIES;
        this.topic = mqttPublishBuilder.topic;
        this.payload = mqttPublishBuilder.payload;
        this.qos = mqttPublishBuilder.qos;
        this.retain = mqttPublishBuilder.retain;
        this.messageExpiryInterval = mqttPublishBuilder.messageExpiryInterval;
        this.payloadFormatIndicator = mqttPublishBuilder.payloadFormatIndicator;
        this.contentType = mqttPublishBuilder.contentType;
        this.responseTopic = mqttPublishBuilder.responseTopic;
        this.correlationData = mqttPublishBuilder.correlationData;
        this.userProperties = mqttPublishBuilder.userProperties;
    }
}