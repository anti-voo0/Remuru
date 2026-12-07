package com.hivemq.client.internal.mqtt.message.connect;

import com.hivemq.client.internal.mqtt.message.connect.MqttConnectRestrictionsBuilder;
import com.hivemq.client.internal.mqtt.util.MqttChecks;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.util.Checks;
import com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectRestrictions;
import com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectRestrictionsBuilder;
import com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectRestrictionsBuilderBase;
import com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectRestrictions;
import com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectRestrictionsBuilder;
import com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectRestrictionsBuilderBase;
import java.util.function.Function;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MqttConnectRestrictionsBuilder<B extends MqttConnectRestrictionsBuilder<B>> {
    private int maximumPacketSize;
    private int receiveMaximum;
    private boolean requestProblemInformation;
    private boolean requestResponseInformation;
    private int sendMaximum;
    private int sendMaximumPacketSize;
    private int sendTopicAliasMaximum;
    private int topicAliasMaximum;

    public static class Default extends MqttConnectRestrictionsBuilder<Default> implements Mqtt5ConnectRestrictionsBuilder, Mqtt3ConnectRestrictionsBuilder {
        public Default() {
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectRestrictionsBuilder
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3ConnectRestrictions build() {
            return super.build();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectRestrictionsBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectRestrictionsBuilderBase maximumPacketSize(int i10) {
            return (Mqtt5ConnectRestrictionsBuilderBase) super.maximumPacketSize(i10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectRestrictionsBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectRestrictionsBuilderBase receiveMaximum(int i10) {
            return (Mqtt5ConnectRestrictionsBuilderBase) super.receiveMaximum(i10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectRestrictionsBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectRestrictionsBuilderBase requestProblemInformation(boolean z10) {
            return (Mqtt5ConnectRestrictionsBuilderBase) super.requestProblemInformation(z10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectRestrictionsBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectRestrictionsBuilderBase requestResponseInformation(boolean z10) {
            return (Mqtt5ConnectRestrictionsBuilderBase) super.requestResponseInformation(z10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.message.connect.MqttConnectRestrictionsBuilder
        @NotNull
        public Default self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectRestrictionsBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3ConnectRestrictionsBuilderBase sendMaximum(int i10) {
            return (Mqtt3ConnectRestrictionsBuilderBase) super.sendMaximum(i10);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectRestrictionsBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3ConnectRestrictionsBuilderBase sendMaximumPacketSize(int i10) {
            return (Mqtt3ConnectRestrictionsBuilderBase) super.sendMaximumPacketSize(i10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectRestrictionsBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectRestrictionsBuilderBase sendTopicAliasMaximum(int i10) {
            return (Mqtt5ConnectRestrictionsBuilderBase) super.sendTopicAliasMaximum(i10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectRestrictionsBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectRestrictionsBuilderBase topicAliasMaximum(int i10) {
            return (Mqtt5ConnectRestrictionsBuilderBase) super.topicAliasMaximum(i10);
        }

        Default(@NotNull MqttConnectRestrictions mqttConnectRestrictions) {
            super(mqttConnectRestrictions);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectRestrictionsBuilder
        @NotNull
        /* JADX INFO: renamed from: build, reason: collision with other method in class */
        public /* bridge */ /* synthetic */ Mqtt5ConnectRestrictions mo14build() {
            return super.build();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectRestrictionsBuilderBase
        @NotNull
        /* JADX INFO: renamed from: sendMaximum, reason: collision with other method in class */
        public /* bridge */ /* synthetic */ Mqtt5ConnectRestrictionsBuilderBase mo15sendMaximum(int i10) {
            return (Mqtt5ConnectRestrictionsBuilderBase) super.sendMaximum(i10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectRestrictionsBuilderBase
        @NotNull
        /* JADX INFO: renamed from: sendMaximumPacketSize, reason: collision with other method in class */
        public /* bridge */ /* synthetic */ Mqtt5ConnectRestrictionsBuilderBase mo16sendMaximumPacketSize(int i10) {
            return (Mqtt5ConnectRestrictionsBuilderBase) super.sendMaximumPacketSize(i10);
        }
    }

    public static class Nested<P> extends MqttConnectRestrictionsBuilder<Nested<P>> implements Mqtt5ConnectRestrictionsBuilder.Nested<P>, Mqtt3ConnectRestrictionsBuilder.Nested<P> {

        @NotNull
        private final Function<? super MqttConnectRestrictions, P> parentConsumer;

        public Nested(@NotNull MqttConnectRestrictions mqttConnectRestrictions, @NotNull Function<? super MqttConnectRestrictions, P> function) {
            super(mqttConnectRestrictions);
            this.parentConsumer = function;
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectRestrictionsBuilder.Nested, com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectRestrictionsBuilder.Nested
        @NotNull
        public P applyRestrictions() {
            return this.parentConsumer.apply(build());
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectRestrictionsBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectRestrictionsBuilderBase maximumPacketSize(int i10) {
            return (Mqtt5ConnectRestrictionsBuilderBase) super.maximumPacketSize(i10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectRestrictionsBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectRestrictionsBuilderBase receiveMaximum(int i10) {
            return (Mqtt5ConnectRestrictionsBuilderBase) super.receiveMaximum(i10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectRestrictionsBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectRestrictionsBuilderBase requestProblemInformation(boolean z10) {
            return (Mqtt5ConnectRestrictionsBuilderBase) super.requestProblemInformation(z10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectRestrictionsBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectRestrictionsBuilderBase requestResponseInformation(boolean z10) {
            return (Mqtt5ConnectRestrictionsBuilderBase) super.requestResponseInformation(z10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.message.connect.MqttConnectRestrictionsBuilder
        @NotNull
        public Nested<P> self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectRestrictionsBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3ConnectRestrictionsBuilderBase sendMaximum(int i10) {
            return (Mqtt3ConnectRestrictionsBuilderBase) super.sendMaximum(i10);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectRestrictionsBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3ConnectRestrictionsBuilderBase sendMaximumPacketSize(int i10) {
            return (Mqtt3ConnectRestrictionsBuilderBase) super.sendMaximumPacketSize(i10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectRestrictionsBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectRestrictionsBuilderBase sendTopicAliasMaximum(int i10) {
            return (Mqtt5ConnectRestrictionsBuilderBase) super.sendTopicAliasMaximum(i10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectRestrictionsBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ConnectRestrictionsBuilderBase topicAliasMaximum(int i10) {
            return (Mqtt5ConnectRestrictionsBuilderBase) super.topicAliasMaximum(i10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectRestrictionsBuilderBase
        @NotNull
        /* JADX INFO: renamed from: sendMaximum */
        public /* bridge */ /* synthetic */ Mqtt5ConnectRestrictionsBuilderBase mo15sendMaximum(int i10) {
            return (Mqtt5ConnectRestrictionsBuilderBase) super.sendMaximum(i10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectRestrictionsBuilderBase
        @NotNull
        /* JADX INFO: renamed from: sendMaximumPacketSize */
        public /* bridge */ /* synthetic */ Mqtt5ConnectRestrictionsBuilderBase mo16sendMaximumPacketSize(int i10) {
            return (Mqtt5ConnectRestrictionsBuilderBase) super.sendMaximumPacketSize(i10);
        }
    }

    MqttConnectRestrictionsBuilder() {
        this.receiveMaximum = 65535;
        this.sendMaximum = 65535;
        this.maximumPacketSize = 268435460;
        this.sendMaximumPacketSize = 268435460;
        this.topicAliasMaximum = 0;
        this.sendTopicAliasMaximum = 16;
        this.requestProblemInformation = true;
        this.requestResponseInformation = false;
    }

    @NotNull
    public MqttConnectRestrictions build() {
        return new MqttConnectRestrictions(this.receiveMaximum, this.sendMaximum, this.maximumPacketSize, this.sendMaximumPacketSize, this.topicAliasMaximum, this.sendTopicAliasMaximum, this.requestProblemInformation, this.requestResponseInformation);
    }

    @NotNull
    public B maximumPacketSize(int i10) {
        this.maximumPacketSize = MqttChecks.packetSize(i10, "Maximum packet size");
        return (B) self();
    }

    @NotNull
    public B receiveMaximum(int i10) {
        this.receiveMaximum = Checks.unsignedShortNotZero(i10, "Receive maximum");
        return (B) self();
    }

    @NotNull
    public B requestProblemInformation(boolean z10) {
        this.requestProblemInformation = z10;
        return (B) self();
    }

    @NotNull
    public B requestResponseInformation(boolean z10) {
        this.requestResponseInformation = z10;
        return (B) self();
    }

    @NotNull
    abstract B self();

    @NotNull
    public B sendMaximum(int i10) {
        this.sendMaximum = Checks.unsignedShortNotZero(i10, "Send maximum");
        return (B) self();
    }

    @NotNull
    public B sendMaximumPacketSize(int i10) {
        this.sendMaximumPacketSize = MqttChecks.packetSize(i10, "Send maximum packet size");
        return (B) self();
    }

    @NotNull
    public B sendTopicAliasMaximum(int i10) {
        this.sendTopicAliasMaximum = Checks.unsignedShort(i10, "Send topic alias maximum");
        return (B) self();
    }

    @NotNull
    public B topicAliasMaximum(int i10) {
        this.topicAliasMaximum = Checks.unsignedShort(i10, "Topic alias maximum");
        return (B) self();
    }

    MqttConnectRestrictionsBuilder(@NotNull MqttConnectRestrictions mqttConnectRestrictions) {
        this.receiveMaximum = 65535;
        this.sendMaximum = 65535;
        this.maximumPacketSize = 268435460;
        this.sendMaximumPacketSize = 268435460;
        this.topicAliasMaximum = 0;
        this.sendTopicAliasMaximum = 16;
        this.requestProblemInformation = true;
        this.requestResponseInformation = false;
        this.receiveMaximum = mqttConnectRestrictions.getReceiveMaximum();
        this.sendMaximum = mqttConnectRestrictions.getSendMaximum();
        this.maximumPacketSize = mqttConnectRestrictions.getMaximumPacketSize();
        this.sendMaximumPacketSize = mqttConnectRestrictions.getSendMaximumPacketSize();
        this.topicAliasMaximum = mqttConnectRestrictions.getTopicAliasMaximum();
        this.sendTopicAliasMaximum = mqttConnectRestrictions.getSendTopicAliasMaximum();
        this.requestProblemInformation = mqttConnectRestrictions.isRequestProblemInformation();
        this.requestResponseInformation = mqttConnectRestrictions.isRequestResponseInformation();
    }
}