package com.hivemq.client.internal.mqtt.datatypes;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.ByteArray;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class MqttTopicLevel extends ByteArray {

    @NotNull
    private static final MqttTopicLevel SINGLE_LEVEL_WILDCARD = new MqttTopicLevel(new byte[]{43});

    MqttTopicLevel(byte[] bArr) {
        super(bArr);
    }

    private static boolean isSingleLevelWildcard(byte[] bArr, int i10, int i11) {
        return i11 - i10 == 1 && bArr[i10] == 43;
    }

    @NotNull
    static MqttTopicLevel of(byte[] bArr, int i10, int i11) {
        return isSingleLevelWildcard(bArr, i10, i11) ? SINGLE_LEVEL_WILDCARD : new MqttTopicLevel(Arrays.copyOfRange(bArr, i10, i11));
    }

    @Nullable
    public static MqttTopicFilterImpl toFilter(byte[] bArr, @Nullable MqttTopicLevel mqttTopicLevel, boolean z10) {
        int length;
        int length2 = bArr != null ? bArr.length + 1 : 0;
        if (mqttTopicLevel != null) {
            length2 += mqttTopicLevel.array.length;
        }
        if (z10) {
            if (mqttTopicLevel != null) {
                length2++;
            }
            length2++;
        }
        byte[] bArr2 = new byte[length2];
        if (bArr != null) {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            int length3 = bArr.length;
            bArr2[length3] = 47;
            length = length3 + 1;
        } else {
            length = 0;
        }
        if (mqttTopicLevel != null) {
            byte[] bArr3 = mqttTopicLevel.array;
            System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
            length += mqttTopicLevel.array.length;
        }
        if (z10) {
            if (mqttTopicLevel != null) {
                bArr2[length] = 47;
                length++;
            }
            bArr2[length] = 35;
        }
        return MqttTopicFilterImpl.of(bArr2);
    }

    byte[] getArray() {
        return this.array;
    }

    @NotNull
    public MqttTopicLevel trim() {
        return this;
    }

    public boolean isSingleLevelWildcard() {
        return isSingleLevelWildcard(this.array, getStart(), getEnd());
    }
}