package com.hivemq.client.internal.mqtt.datatypes;

import com.hivemq.client.annotations.Immutable;
import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Contract;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserProperty;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
public class MqttUserPropertyImpl implements Mqtt5UserProperty {

    @NotNull
    private final MqttUtf8StringImpl name;

    @NotNull
    private final MqttUtf8StringImpl value;

    public MqttUserPropertyImpl(@NotNull MqttUtf8StringImpl mqttUtf8StringImpl, @NotNull MqttUtf8StringImpl mqttUtf8StringImpl2) {
        this.name = mqttUtf8StringImpl;
        this.value = mqttUtf8StringImpl2;
    }

    @Nullable
    public static MqttUserPropertyImpl decode(@NotNull ByteBuf byteBuf) {
        MqttUtf8StringImpl mqttUtf8StringImplDecode;
        MqttUtf8StringImpl mqttUtf8StringImplDecode2 = MqttUtf8StringImpl.decode(byteBuf);
        if (mqttUtf8StringImplDecode2 == null || (mqttUtf8StringImplDecode = MqttUtf8StringImpl.decode(byteBuf)) == null) {
            return null;
        }
        return new MqttUserPropertyImpl(mqttUtf8StringImplDecode2, mqttUtf8StringImplDecode);
    }

    @Contract("null, _ -> fail; _, null -> fail")
    @NotNull
    public static MqttUserPropertyImpl of(@Nullable String str, @Nullable String str2) {
        return of(MqttUtf8StringImpl.of(str, "User property name"), MqttUtf8StringImpl.of(str2, "User property value"));
    }

    void encode(@NotNull ByteBuf byteBuf) {
        byteBuf.writeByte(38);
        this.name.encode(byteBuf);
        this.value.encode(byteBuf);
    }

    int encodedLength() {
        return this.value.encodedLength() + this.name.encodedLength() + 1;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MqttUserPropertyImpl)) {
            return false;
        }
        MqttUserPropertyImpl mqttUserPropertyImpl = (MqttUserPropertyImpl) obj;
        return this.name.equals(mqttUserPropertyImpl.name) && this.value.equals(mqttUserPropertyImpl.value);
    }

    public int hashCode() {
        return this.value.hashCode() + (this.name.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "(" + this.name + ", " + this.value + ")";
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull Mqtt5UserProperty mqtt5UserProperty) {
        int iCompareTo2 = this.name.compareTo(mqtt5UserProperty.getName());
        return iCompareTo2 != 0 ? iCompareTo2 : this.value.compareTo(mqtt5UserProperty.getValue());
    }

    @Override // com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserProperty
    @NotNull
    public MqttUtf8StringImpl getName() {
        return this.name;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserProperty
    @NotNull
    public MqttUtf8StringImpl getValue() {
        return this.value;
    }

    @NotNull
    public static MqttUserPropertyImpl of(@NotNull MqttUtf8StringImpl mqttUtf8StringImpl, @NotNull MqttUtf8StringImpl mqttUtf8StringImpl2) {
        return new MqttUserPropertyImpl(mqttUtf8StringImpl, mqttUtf8StringImpl2);
    }
}