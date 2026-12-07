package com.hivemq.client.internal.mqtt.datatypes;

import com.hivemq.client.annotations.Immutable;
import com.hivemq.client.internal.mqtt.datatypes.MqttUserPropertiesImplBuilder;
import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.collections.ImmutableList;
import com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserProperties;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
public class MqttUserPropertiesImpl implements Mqtt5UserProperties {

    @NotNull
    public static final MqttUserPropertiesImpl NO_USER_PROPERTIES = new MqttUserPropertiesImpl(ImmutableList.of());
    private int encodedLength = -1;

    @NotNull
    private final ImmutableList<MqttUserPropertyImpl> userProperties;

    private MqttUserPropertiesImpl(@NotNull ImmutableList<MqttUserPropertyImpl> immutableList) {
        this.userProperties = immutableList;
    }

    @NotNull
    public static MqttUserPropertiesImpl build(@Nullable ImmutableList.Builder<MqttUserPropertyImpl> builder) {
        return builder == null ? NO_USER_PROPERTIES : of(builder.build());
    }

    private int calculateEncodedLength() {
        int iEncodedLength = 0;
        for (int i10 = 0; i10 < this.userProperties.size(); i10++) {
            iEncodedLength += this.userProperties.get(i10).encodedLength();
        }
        return iEncodedLength;
    }

    @NotNull
    public static MqttUserPropertiesImpl of(@NotNull ImmutableList<MqttUserPropertyImpl> immutableList) {
        return immutableList.isEmpty() ? NO_USER_PROPERTIES : new MqttUserPropertiesImpl(immutableList);
    }

    public void encode(@NotNull ByteBuf byteBuf) {
        for (int i10 = 0; i10 < this.userProperties.size(); i10++) {
            this.userProperties.get(i10).encode(byteBuf);
        }
    }

    public int encodedLength() {
        if (this.encodedLength == -1) {
            this.encodedLength = calculateEncodedLength();
        }
        return this.encodedLength;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MqttUserPropertiesImpl) {
            return this.userProperties.equals(((MqttUserPropertiesImpl) obj).userProperties);
        }
        return false;
    }

    public int hashCode() {
        return this.userProperties.hashCode();
    }

    @NotNull
    public String toString() {
        return this.userProperties.toString();
    }

    @Override // com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserProperties
    @NotNull
    public ImmutableList<MqttUserPropertyImpl> asList() {
        return this.userProperties;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserProperties
    public MqttUserPropertiesImplBuilder.Default extend() {
        return new MqttUserPropertiesImplBuilder.Default(this);
    }
}