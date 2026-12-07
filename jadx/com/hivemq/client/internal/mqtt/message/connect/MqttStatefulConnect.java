package com.hivemq.client.internal.mqtt.message.connect;

import androidx.compose.foundation.layout.bc;
import com.hivemq.client.annotations.Immutable;
import com.hivemq.client.internal.mqtt.datatypes.MqttClientIdentifierImpl;
import com.hivemq.client.internal.mqtt.message.MqttStatefulMessage;
import com.hivemq.client.internal.mqtt.message.auth.MqttEnhancedAuth;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
public class MqttStatefulConnect extends MqttStatefulMessage<MqttConnect> {

    @NotNull
    private final MqttClientIdentifierImpl clientIdentifier;

    @Nullable
    private final MqttEnhancedAuth enhancedAuth;

    MqttStatefulConnect(@NotNull MqttConnect mqttConnect, @NotNull MqttClientIdentifierImpl mqttClientIdentifierImpl, @Nullable MqttEnhancedAuth mqttEnhancedAuth) {
        super(mqttConnect);
        this.clientIdentifier = mqttClientIdentifierImpl;
        this.enhancedAuth = mqttEnhancedAuth;
    }

    @NotNull
    public MqttClientIdentifierImpl getClientIdentifier() {
        return this.clientIdentifier;
    }

    @Nullable
    public MqttEnhancedAuth getEnhancedAuth() {
        return this.enhancedAuth;
    }

    @Override // com.hivemq.client.internal.mqtt.message.MqttStatefulMessage
    @NotNull
    protected String toAttributeString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toAttributeString());
        sb2.append(", clientIdentifier=");
        sb2.append(this.clientIdentifier);
        if (this.enhancedAuth == null) {
            str = "";
        } else {
            str = ", enhancedAuth=" + this.enhancedAuth;
        }
        sb2.append(str);
        return sb2.toString();
    }

    @NotNull
    public String toString() {
        return bc.a(new StringBuilder("MqttStatefulConnect{"), toAttributeString(), '}');
    }
}