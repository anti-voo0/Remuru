package com.hivemq.client.internal.mqtt.datatypes;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.util.ByteArrayUtil;
import java.util.Arrays;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
public class MqttTopicIterator extends MqttTopicLevel {
    private final int allEnd;
    private int end;
    private int start;

    private MqttTopicIterator(byte[] bArr, int i10, int i11, int i12) {
        super(bArr);
        this.start = i10;
        this.end = i11;
        this.allEnd = i12;
    }

    @NotNull
    public static MqttTopicIterator of(@NotNull MqttTopicImpl mqttTopicImpl) {
        byte[] binary = mqttTopicImpl.toBinary();
        return new MqttTopicIterator(binary, -1, -1, binary.length);
    }

    @NotNull
    public MqttTopicIterator fork() {
        return new MqttTopicIterator(this.array, this.start, this.end, this.allEnd);
    }

    public boolean forwardIfEqual(@NotNull MqttTopicLevels mqttTopicLevels) {
        byte[] array = mqttTopicLevels.getArray();
        int end = mqttTopicLevels.getEnd();
        int i10 = this.end;
        int length = (array.length + i10) - end;
        int i11 = this.allEnd;
        if (length > i11) {
            return false;
        }
        if ((length != i11 && this.array[length] != 47) || !ByteArrayUtil.equals(this.array, i10 + 1, length, array, end + 1, array.length)) {
            return false;
        }
        this.end = length;
        this.start = length;
        return true;
    }

    public boolean forwardIfMatch(@NotNull MqttTopicLevels mqttTopicLevels) {
        if (!hasNext()) {
            return false;
        }
        int i10 = this.end + 1;
        int end = mqttTopicLevels.getEnd() + 1;
        byte[] array = mqttTopicLevels.getArray();
        while (true) {
            boolean z10 = i10 == this.allEnd;
            if (end == array.length) {
                if (!z10 && this.array[i10] != 47) {
                    return false;
                }
                this.end = i10;
                this.start = i10;
                return true;
            }
            if (z10) {
                return false;
            }
            byte b10 = array[end];
            if (this.array[i10] == b10) {
                i10++;
            } else {
                if (b10 != 43) {
                    return false;
                }
                while (i10 < this.allEnd && this.array[i10] != 47) {
                    i10++;
                }
            }
            end++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x003e, code lost:
    
        if (r5 != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0042, code lost:
    
        if (r9[r3] != 47) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0044, code lost:
    
        if (r4 != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004a, code lost:
    
        if (r8.array[r2] != 47) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x004c, code lost:
    
        r0 = r2;
        r1 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int forwardWhileEqual(@NotNull MqttTopicLevels mqttTopicLevels) {
        if (!hasNext()) {
            return mqttTopicLevels.getEnd();
        }
        int i10 = this.end;
        int end = mqttTopicLevels.getEnd();
        int i11 = i10 + 1;
        int i12 = end + 1;
        byte[] array = mqttTopicLevels.getArray();
        while (true) {
            boolean z10 = i11 == this.allEnd;
            boolean z11 = i12 == array.length;
            if (!z11 && !z10) {
                byte b10 = array[i12];
                if (this.array[i11] != b10) {
                    break;
                }
                if (b10 == 47) {
                    i10 = i11;
                    end = i12;
                }
                i11++;
                i12++;
            } else {
                break;
            }
        }
        this.end = i10;
        this.start = i10;
        return end;
    }

    @Override // com.hivemq.client.internal.util.ByteArray
    protected int getEnd() {
        return this.end;
    }

    @Override // com.hivemq.client.internal.util.ByteArray
    protected int getStart() {
        return this.start;
    }

    public boolean hasMultiLevelWildcard() {
        return this.allEnd != this.array.length;
    }

    public boolean hasNext() {
        return this.end != this.allEnd;
    }

    @NotNull
    public MqttTopicLevel next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.end + 1;
        this.start = i10;
        this.end = ByteArrayUtil.indexOf(this.array, i10, (byte) 47);
        return this;
    }

    @Override // com.hivemq.client.internal.mqtt.datatypes.MqttTopicLevel
    @NotNull
    public MqttTopicLevel trim() {
        if (!hasNext()) {
            return MqttTopicLevel.of(this.array, this.start, this.end);
        }
        int i10 = this.start;
        int i11 = this.end;
        int i12 = this.allEnd;
        this.end = i12;
        this.start = i12;
        return new MqttTopicLevels(Arrays.copyOfRange(this.array, i10, i12), i11 - i10);
    }

    @NotNull
    public static MqttTopicIterator of(@NotNull MqttTopicFilterImpl mqttTopicFilterImpl) {
        byte[] binary = mqttTopicFilterImpl.toBinary();
        int filterByteStart = mqttTopicFilterImpl.getFilterByteStart() - 1;
        return new MqttTopicIterator(binary, filterByteStart, filterByteStart, mqttTopicFilterImpl.containsMultiLevelWildcard() ? binary.length - 2 : binary.length);
    }
}