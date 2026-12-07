package com.hivemq.client.internal.mqtt.datatypes;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.util.ByteArrayUtil;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class MqttTopicLevels extends MqttTopicLevel {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final int firstEnd;

    MqttTopicLevels(byte[] bArr, int i10) {
        super(bArr);
        this.firstEnd = i10;
    }

    @NotNull
    public static MqttTopicLevels concat(@NotNull MqttTopicLevel mqttTopicLevel, @NotNull MqttTopicLevel mqttTopicLevel2) {
        byte[] array = mqttTopicLevel.trim().getArray();
        byte[] array2 = mqttTopicLevel2.trim().getArray();
        byte[] bArr = new byte[array.length + 1 + array2.length];
        System.arraycopy(array, 0, bArr, 0, array.length);
        bArr[array.length] = 47;
        System.arraycopy(array2, 0, bArr, array.length + 1, array2.length);
        return new MqttTopicLevels(bArr, mqttTopicLevel.length());
    }

    @NotNull
    public MqttTopicLevel after(int i10) {
        int i11 = i10 + 1;
        int iIndexOf = ByteArrayUtil.indexOf(this.array, i11, (byte) 47);
        byte[] bArr = this.array;
        return iIndexOf == bArr.length ? MqttTopicLevel.of(bArr, i11, bArr.length) : new MqttTopicLevels(Arrays.copyOfRange(bArr, i11, bArr.length), iIndexOf - i11);
    }

    @NotNull
    public MqttTopicLevel before(int i10) {
        byte[] bArr = this.array;
        if (i10 == bArr.length) {
            return this;
        }
        int i11 = this.firstEnd;
        return i10 == i11 ? MqttTopicLevel.of(bArr, 0, i11) : new MqttTopicLevels(Arrays.copyOfRange(bArr, 0, i10), this.firstEnd);
    }

    @Override // com.hivemq.client.internal.util.ByteArray
    protected int getEnd() {
        return this.firstEnd;
    }
}