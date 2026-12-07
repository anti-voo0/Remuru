package com.hivemq.client.internal.mqtt.datatypes;

import android.support.v4.media.b;
import androidx.camera.core.processing.util.e;
import com.hivemq.client.annotations.Immutable;
import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Contract;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Checks;
import com.hivemq.client.internal.util.Utf8Util;
import com.hivemq.client.mqtt.datatypes.MqttUtf8String;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
public class MqttUtf8StringImpl implements MqttUtf8String {

    @NotNull
    public static final MqttUtf8StringImpl PROTOCOL_NAME = new MqttUtf8StringImpl("MQTT".getBytes(StandardCharsets.UTF_8));
    private byte[] binary;
    private int conversions;

    @Nullable
    private String string;

    MqttUtf8StringImpl(byte[] bArr) {
        this.binary = bArr;
    }

    static void checkLength(@NotNull String str, @NotNull String str2) {
        int iEncodedLength;
        if (str.length() * 3 <= 65535 || (iEncodedLength = Utf8Util.encodedLength(str)) <= 65535) {
            return;
        }
        StringBuilder sbA = e.a(str2, " [");
        sbA.append(str.substring(0, 10));
        sbA.append("...] must not be longer than 65535 bytes, but was ");
        throw new IllegalArgumentException(b.a(sbA, iEncodedLength, " bytes."));
    }

    static void checkWellFormed(@NotNull String str, @NotNull String str2) {
        boolean zIsHighSurrogate = false;
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == 0) {
                throw new IllegalArgumentException(str2 + " [" + str + "] must not contain null character (U+0000), found at index " + i10 + ".");
            }
            if (zIsHighSurrogate != Character.isLowSurrogate(cCharAt)) {
                throw new IllegalArgumentException(str2 + " [" + str + "] must not contain unmatched UTF-16 surrogate, found at index " + i10 + ".");
            }
            zIsHighSurrogate = Character.isHighSurrogate(cCharAt);
        }
        if (zIsHighSurrogate) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str2);
            sb2.append(" [");
            sb2.append(str);
            sb2.append("] must not contain unmatched UTF-16 surrogate, found at index ");
            sb2.append(str.length() - 1);
            sb2.append(".");
            throw new IllegalArgumentException(sb2.toString());
        }
    }

    @Nullable
    public static MqttUtf8StringImpl decode(@NotNull ByteBuf byteBuf) {
        byte[] bArrDecode = MqttBinaryData.decode(byteBuf);
        if (bArrDecode == null) {
            return null;
        }
        return of(bArrDecode);
    }

    static boolean isWellFormed(byte[] bArr) {
        if (Utf8Util.isWellFormed(bArr) != 0) {
            return true;
        }
        for (byte b10 : bArr) {
            if (b10 == 0) {
                return true;
            }
        }
        return false;
    }

    @Contract("null -> fail")
    @NotNull
    public static MqttUtf8StringImpl of(@Nullable String str) {
        return of(str, "UTF-8 encoded string");
    }

    @Override // com.hivemq.client.mqtt.datatypes.MqttUtf8String
    public boolean containsShouldNotCharacters() {
        String string = toString();
        boolean z10 = false;
        for (int i10 = 0; i10 < string.length(); i10++) {
            char cCharAt = string.charAt(i10);
            if (Character.isISOControl(cCharAt)) {
                return true;
            }
            if (z10) {
                if ((cCharAt & 57342) == 57342) {
                    return true;
                }
                z10 = false;
            } else if (cCharAt < 55359) {
                continue;
            } else {
                if ((cCharAt >= 64976 && cCharAt <= 65007) || (cCharAt & 65534) == 65534) {
                    return true;
                }
                if (cCharAt == 55359 || cCharAt == 55423 || cCharAt == 55487 || cCharAt == 55551 || cCharAt == 55615 || cCharAt == 55679 || cCharAt == 55743 || cCharAt == 55807 || cCharAt == 55871 || cCharAt == 55935 || cCharAt == 55999 || cCharAt == 56063 || cCharAt == 56127 || cCharAt == 56191 || cCharAt == 56255 || cCharAt == 56319) {
                    z10 = true;
                }
            }
        }
        return false;
    }

    public void encode(@NotNull ByteBuf byteBuf) {
        MqttBinaryData.encode(toBinary(), byteBuf);
    }

    public int encodedLength() {
        return MqttBinaryData.encodedLength(toBinary());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MqttUtf8StringImpl)) {
            return false;
        }
        MqttUtf8StringImpl mqttUtf8StringImpl = (MqttUtf8StringImpl) obj;
        String str = this.string;
        String str2 = mqttUtf8StringImpl.string;
        if (str != null && str2 != null) {
            return str.equals(str2);
        }
        byte[] bArr = this.binary;
        byte[] bArr2 = mqttUtf8StringImpl.binary;
        return (bArr == null || bArr2 == null) ? toString().equals(mqttUtf8StringImpl.toString()) : Arrays.equals(bArr, bArr2);
    }

    public int hashCode() {
        return toString().hashCode();
    }

    byte[] toBinary() {
        byte[] bytes = this.binary;
        if (bytes == null) {
            String str = this.string;
            if (str == null) {
                return toBinary();
            }
            bytes = str.getBytes(StandardCharsets.UTF_8);
            this.binary = bytes;
            int i10 = this.conversions + 1;
            this.conversions = i10;
            if (i10 < 3) {
                this.string = null;
            }
        }
        return bytes;
    }

    @Override // com.hivemq.client.mqtt.datatypes.MqttUtf8String
    @NotNull
    public ByteBuffer toByteBuffer() {
        return ByteBuffer.wrap(toBinary()).asReadOnlyBuffer();
    }

    @NotNull
    public String toString() {
        String str = this.string;
        if (str != null) {
            return str;
        }
        byte[] bArr = this.binary;
        if (bArr == null) {
            return toString();
        }
        String str2 = new String(bArr, StandardCharsets.UTF_8);
        this.string = str2;
        int i10 = this.conversions + 1;
        this.conversions = i10;
        if (i10 < 3) {
            this.binary = null;
        }
        return str2;
    }

    @Contract("null, _ -> fail")
    @NotNull
    public static MqttUtf8StringImpl of(@Nullable String str, @NotNull String str2) {
        Checks.notNull(str, str2);
        checkLength(str, str2);
        checkWellFormed(str, str2);
        return new MqttUtf8StringImpl(str);
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull MqttUtf8String mqttUtf8String) {
        return toString().compareTo(mqttUtf8String.toString());
    }

    MqttUtf8StringImpl(@NotNull String str) {
        this.string = str;
    }

    @Nullable
    public static MqttUtf8StringImpl of(byte[] bArr) {
        if (!MqttBinaryData.isInRange(bArr) || isWellFormed(bArr)) {
            return null;
        }
        return new MqttUtf8StringImpl(bArr);
    }
}