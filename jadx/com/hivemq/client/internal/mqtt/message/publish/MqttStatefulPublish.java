package com.hivemq.client.internal.mqtt.message.publish;

import androidx.compose.foundation.layout.bc;
import com.hivemq.client.annotations.Immutable;
import com.hivemq.client.internal.mqtt.message.MqttStatefulMessage;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.util.collections.ImmutableIntList;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
public class MqttStatefulPublish extends MqttStatefulMessage.WithId<MqttPublish> {

    @NotNull
    public static final ImmutableIntList DEFAULT_NO_SUBSCRIPTION_IDENTIFIERS = ImmutableIntList.of();
    public static final int DEFAULT_NO_TOPIC_ALIAS = 0;
    public static final int NO_PACKET_IDENTIFIER_QOS_0 = -1;
    public static final int TOPIC_ALIAS_FLAG = 65535;
    public static final int TOPIC_ALIAS_FLAG_NEW = 65536;
    private final boolean dup;

    @NotNull
    private final ImmutableIntList subscriptionIdentifiers;
    private final int topicAlias;

    MqttStatefulPublish(@NotNull MqttPublish mqttPublish, int i10, boolean z10, int i11, @NotNull ImmutableIntList immutableIntList) {
        super(mqttPublish, i10);
        this.dup = z10;
        this.topicAlias = i11;
        this.subscriptionIdentifiers = immutableIntList;
    }

    @NotNull
    public ImmutableIntList getSubscriptionIdentifiers() {
        return this.subscriptionIdentifiers;
    }

    public int getTopicAlias() {
        return this.topicAlias & 65535;
    }

    public boolean isDup() {
        return this.dup;
    }

    public boolean isNewTopicAlias() {
        return (this.topicAlias & 65536) != 0;
    }

    @Override // com.hivemq.client.internal.mqtt.message.MqttStatefulMessage.WithId, com.hivemq.client.internal.mqtt.message.MqttStatefulMessage
    @NotNull
    protected String toAttributeString() {
        return super.toAttributeString() + ", dup=" + this.dup + ", topicAlias=" + this.topicAlias + ", subscriptionIdentifiers=" + this.subscriptionIdentifiers;
    }

    @NotNull
    public String toString() {
        return bc.a(new StringBuilder("MqttStatefulPublish{"), toAttributeString(), '}');
    }
}