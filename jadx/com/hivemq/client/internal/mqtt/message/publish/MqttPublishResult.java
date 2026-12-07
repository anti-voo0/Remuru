package com.hivemq.client.internal.mqtt.message.publish;

import androidx.compose.foundation.layout.bc;
import com.hivemq.client.internal.mqtt.message.publish.puback.MqttPubAck;
import com.hivemq.client.internal.mqtt.message.publish.pubcomp.MqttPubComp;
import com.hivemq.client.internal.mqtt.message.publish.pubrec.MqttPubRec;
import com.hivemq.client.internal.mqtt.message.publish.pubrel.MqttPubRel;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5Publish;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishResult;
import java.util.Objects;
import java.util.Optional;
import java.util.function.BooleanSupplier;

/* JADX INFO: loaded from: classes5.dex */
public class MqttPublishResult implements Mqtt5PublishResult {

    @Nullable
    private final Throwable error;

    @NotNull
    private final MqttPublish publish;

    public static class MqttQos1Result extends MqttPublishResult implements Mqtt5PublishResult.Mqtt5Qos1Result {

        @NotNull
        private final MqttPubAck pubAck;

        public MqttQos1Result(@NotNull MqttPublish mqttPublish, @Nullable Throwable th, @NotNull MqttPubAck mqttPubAck) {
            super(mqttPublish, th);
            this.pubAck = mqttPubAck;
        }

        @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublishResult
        protected boolean canEqual(@Nullable Object obj) {
            return obj instanceof MqttQos1Result;
        }

        @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublishResult
        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof MqttQos1Result) && super.equals(obj)) {
                return this.pubAck.equals(((MqttQos1Result) obj).pubAck);
            }
            return false;
        }

        @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublishResult, com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishResult
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5Publish getPublish() {
            return super.getPublish();
        }

        @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublishResult
        public int hashCode() {
            return this.pubAck.hashCode() + (super.hashCode() * 31);
        }

        @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublishResult
        @NotNull
        String toAttributeString() {
            return super.toAttributeString() + ", pubAck=" + this.pubAck;
        }

        @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublishResult
        @NotNull
        public String toString() {
            return bc.a(new StringBuilder("MqttQos1Result{"), toAttributeString(), '}');
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishResult.Mqtt5Qos1Result
        @NotNull
        public MqttPubAck getPubAck() {
            return this.pubAck;
        }
    }

    public static class MqttQos2CompleteResult extends MqttQos2Result implements Mqtt5PublishResult.Mqtt5Qos2CompleteResult {

        @NotNull
        private final MqttPubComp pubComp;

        @NotNull
        private final MqttPubRel pubRel;

        public MqttQos2CompleteResult(@NotNull MqttPublish mqttPublish, @NotNull MqttPubRec mqttPubRec, @NotNull MqttPubRel mqttPubRel, @NotNull MqttPubComp mqttPubComp) {
            super(mqttPublish, null, mqttPubRec);
            this.pubRel = mqttPubRel;
            this.pubComp = mqttPubComp;
        }

        @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublishResult.MqttQos2Result, com.hivemq.client.internal.mqtt.message.publish.MqttPublishResult
        protected boolean canEqual(@Nullable Object obj) {
            return obj instanceof MqttQos2CompleteResult;
        }

        @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublishResult.MqttQos2Result, com.hivemq.client.internal.mqtt.message.publish.MqttPublishResult
        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof MqttQos2CompleteResult) && super.equals(obj)) {
                MqttQos2CompleteResult mqttQos2CompleteResult = (MqttQos2CompleteResult) obj;
                if (this.pubRel.equals(mqttQos2CompleteResult.pubRel) && this.pubComp.equals(mqttQos2CompleteResult.pubComp)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublishResult.MqttQos2Result, com.hivemq.client.internal.mqtt.message.publish.MqttPublishResult
        public int hashCode() {
            return this.pubComp.hashCode() + ((this.pubRel.hashCode() + (super.hashCode() * 31)) * 31);
        }

        @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublishResult.MqttQos2Result, com.hivemq.client.internal.mqtt.message.publish.MqttPublishResult
        @NotNull
        String toAttributeString() {
            return super.toAttributeString() + ", pubRel=" + this.pubRel + ", pubComp=" + this.pubComp;
        }

        @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublishResult.MqttQos2Result, com.hivemq.client.internal.mqtt.message.publish.MqttPublishResult
        @NotNull
        public String toString() {
            return bc.a(new StringBuilder("MqttQos2CompleteResult{"), toAttributeString(), '}');
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishResult.Mqtt5Qos2CompleteResult
        @NotNull
        public MqttPubComp getPubComp() {
            return this.pubComp;
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishResult.Mqtt5Qos2CompleteResult
        @NotNull
        public MqttPubRel getPubRel() {
            return this.pubRel;
        }
    }

    public static class MqttQos2IntermediateResult extends MqttQos2Result {

        @NotNull
        private final BooleanSupplier acknowledgedCallback;

        public MqttQos2IntermediateResult(@NotNull MqttPublish mqttPublish, @NotNull MqttPubRec mqttPubRec, @NotNull BooleanSupplier booleanSupplier) {
            super(mqttPublish, null, mqttPubRec);
            this.acknowledgedCallback = booleanSupplier;
        }

        @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublishResult
        public boolean acknowledged() {
            return this.acknowledgedCallback.getAsBoolean();
        }
    }

    public static class MqttQos2Result extends MqttPublishResult implements Mqtt5PublishResult.Mqtt5Qos2Result {

        @NotNull
        private final MqttPubRec pubRec;

        public MqttQos2Result(@NotNull MqttPublish mqttPublish, @Nullable Throwable th, @NotNull MqttPubRec mqttPubRec) {
            super(mqttPublish, th);
            this.pubRec = mqttPubRec;
        }

        @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublishResult
        protected boolean canEqual(@Nullable Object obj) {
            return obj instanceof MqttQos2Result;
        }

        @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublishResult
        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof MqttQos2Result) && super.equals(obj)) {
                return this.pubRec.equals(((MqttQos2Result) obj).pubRec);
            }
            return false;
        }

        @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublishResult, com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishResult
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5Publish getPublish() {
            return super.getPublish();
        }

        @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublishResult
        public int hashCode() {
            return this.pubRec.hashCode() + (super.hashCode() * 31);
        }

        @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublishResult
        @NotNull
        String toAttributeString() {
            return super.toAttributeString() + ", pubRec=" + this.pubRec;
        }

        @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublishResult
        @NotNull
        public String toString() {
            return bc.a(new StringBuilder("MqttQos2Result{"), toAttributeString(), '}');
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishResult.Mqtt5Qos2Result
        @NotNull
        public MqttPubRec getPubRec() {
            return this.pubRec;
        }
    }

    public MqttPublishResult(@NotNull MqttPublish mqttPublish, @Nullable Throwable th) {
        this.publish = mqttPublish;
        this.error = th;
    }

    public boolean acknowledged() {
        return true;
    }

    protected boolean canEqual(@Nullable Object obj) {
        return obj instanceof MqttPublishResult;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MqttPublishResult)) {
            return false;
        }
        MqttPublishResult mqttPublishResult = (MqttPublishResult) obj;
        return mqttPublishResult.canEqual(this) && this.publish.equals(mqttPublishResult.publish) && Objects.equals(this.error, mqttPublishResult.error);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishResult
    @NotNull
    public Optional<Throwable> getError() {
        return Optional.ofNullable(this.error);
    }

    @Nullable
    public Throwable getRawError() {
        return this.error;
    }

    public int hashCode() {
        return Objects.hashCode(this.error) + (this.publish.hashCode() * 31);
    }

    @NotNull
    String toAttributeString() {
        String str;
        StringBuilder sb2 = new StringBuilder("publish=");
        sb2.append(this.publish);
        if (this.error == null) {
            str = "";
        } else {
            str = ", error=" + this.error;
        }
        sb2.append(str);
        return sb2.toString();
    }

    @NotNull
    public String toString() {
        return bc.a(new StringBuilder("MqttPublishResult{"), toAttributeString(), '}');
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishResult
    @NotNull
    public MqttPublish getPublish() {
        return this.publish;
    }
}