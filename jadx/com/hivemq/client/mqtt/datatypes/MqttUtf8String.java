package com.hivemq.client.mqtt.datatypes;

import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.mqtt.datatypes.MqttUtf8StringImpl;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface MqttUtf8String extends Comparable<MqttUtf8String> {
    @NotNull
    static MqttUtf8String of(@NotNull String str) {
        return MqttUtf8StringImpl.of(str);
    }

    boolean containsShouldNotCharacters();

    @NotNull
    ByteBuffer toByteBuffer();
}