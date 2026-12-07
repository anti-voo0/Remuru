package com.hivemq.client.internal.mqtt.datatypes;

import android.support.v4.media.b;
import com.hivemq.client.annotations.Immutable;
import com.hivemq.client.internal.mqtt.datatypes.MqttTopicFilterImplBuilder;
import com.hivemq.client.internal.mqtt.util.MqttChecks;
import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Contract;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Checks;
import com.hivemq.client.internal.util.collections.ImmutableList;
import com.hivemq.client.mqtt.datatypes.MqttTopic;
import com.hivemq.client.mqtt.datatypes.MqttTopicFilter;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
public class MqttTopicFilterImpl extends MqttUtf8StringImpl implements MqttTopicFilter {
    static final int WILDCARD_CHECK_FAILURE = -1;
    private static final int WILDCARD_CHECK_STATE_BEFORE = 1;
    private static final int WILDCARD_CHECK_STATE_MULTI_LEVEL = 2;
    private static final int WILDCARD_CHECK_STATE_NOT_BEFORE = 0;
    private static final int WILDCARD_CHECK_STATE_SINGLE_LEVEL = 3;
    private static final int WILDCARD_FLAG_MULTI_LEVEL = 1;
    private static final int WILDCARD_FLAG_SINGLE_LEVEL = 2;
    final int wildcardFlags;

    MqttTopicFilterImpl(byte[] bArr, int i10) {
        super(bArr);
        this.wildcardFlags = i10;
    }

    @Nullable
    public static MqttTopicFilterImpl decode(@NotNull ByteBuf byteBuf) {
        byte[] bArrDecode = MqttBinaryData.decode(byteBuf);
        if (bArrDecode == null) {
            return null;
        }
        return of(bArrDecode);
    }

    @Contract("null -> fail")
    @NotNull
    public static MqttTopicFilterImpl of(@Nullable String str) {
        Checks.notEmpty(str, "Topic filter");
        MqttUtf8StringImpl.checkLength(str, "Topic filter");
        MqttUtf8StringImpl.checkWellFormed(str, "Topic filter");
        return MqttSharedTopicFilterImpl.isShared(str) ? MqttSharedTopicFilterImpl.ofInternal(str) : new MqttTopicFilterImpl(str, validateWildcards(str, 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static int validateWildcards(byte[] bArr, int i10) {
        int i11 = 0;
        char c10 = 1;
        while (i10 < bArr.length) {
            byte b10 = bArr[i10];
            if (c10 != 0) {
                if (c10 != 1) {
                    if (c10 == 2) {
                        return -1;
                    }
                    if (c10 == 3) {
                        if (b10 != 47) {
                            return -1;
                        }
                    } else {
                        continue;
                    }
                } else if (b10 == 35) {
                    i11 |= 1;
                    c10 = 2;
                } else if (b10 != 43) {
                    c10 = b10 != 47 ? (char) 0 : (char) 1;
                } else {
                    i11 |= 2;
                    c10 = 3;
                }
            } else {
                if (b10 == 43 || b10 == 35) {
                    return -1;
                }
                if (b10 == 47) {
                }
            }
            i10++;
        }
        return i11;
    }

    @Override // com.hivemq.client.mqtt.datatypes.MqttTopicFilter
    public boolean containsMultiLevelWildcard() {
        return (this.wildcardFlags & 1) != 0;
    }

    @Override // com.hivemq.client.mqtt.datatypes.MqttTopicFilter
    public boolean containsSingleLevelWildcard() {
        return (this.wildcardFlags & 2) != 0;
    }

    @Override // com.hivemq.client.mqtt.datatypes.MqttTopicFilter
    public boolean containsWildcards() {
        return this.wildcardFlags != 0;
    }

    int getFilterByteStart() {
        return 0;
    }

    public byte[] getPrefix() {
        int filterByteStart = getFilterByteStart();
        if (filterByteStart == 0) {
            return null;
        }
        return Arrays.copyOfRange(toBinary(), 0, filterByteStart - 1);
    }

    @NotNull
    public String getTopicFilterString() {
        return toString();
    }

    public boolean isShared() {
        return false;
    }

    @Override // com.hivemq.client.mqtt.datatypes.MqttTopicFilter
    public boolean matches(@Nullable MqttTopic mqttTopic) {
        return matches(MqttChecks.topic(mqttTopic));
    }

    @Override // com.hivemq.client.mqtt.datatypes.MqttTopicFilter
    public MqttTopicFilterImplBuilder.Default extend() {
        return new MqttTopicFilterImplBuilder.Default(this);
    }

    @Override // com.hivemq.client.mqtt.datatypes.MqttTopicFilter
    @NotNull
    public ImmutableList<String> getLevels() {
        return MqttTopicImpl.splitLevels(getTopicFilterString());
    }

    public boolean matches(@NotNull MqttTopicImpl mqttTopicImpl) {
        return matches(toBinary(), getFilterByteStart(), mqttTopicImpl.toBinary());
    }

    @Override // com.hivemq.client.mqtt.datatypes.MqttTopicFilter
    @NotNull
    public MqttSharedTopicFilterImpl share(@Nullable String str) {
        return MqttSharedTopicFilterImpl.of(str, this);
    }

    MqttTopicFilterImpl(@NotNull String str, int i10) {
        super(str);
        this.wildcardFlags = i10;
    }

    private static boolean matches(byte[] bArr, int i10, byte[] bArr2) {
        int i11 = 0;
        while (i10 < bArr.length) {
            int i12 = i10 + 1;
            byte b10 = bArr[i10];
            if (b10 == 35) {
                return true;
            }
            if (b10 == 43) {
                while (i11 < bArr2.length && bArr2[i11] != 47) {
                    i11++;
                }
            } else {
                if (i11 == bArr2.length) {
                    return b10 == 47 && i10 + 2 == bArr.length && bArr[i12] == 35;
                }
                int i13 = i11 + 1;
                if (bArr2[i11] != b10) {
                    return false;
                }
                i11 = i13;
            }
            i10 = i12;
        }
        return i10 == bArr.length && i11 == bArr2.length;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static int validateWildcards(@NotNull String str, int i10) {
        int i11 = 0;
        char c10 = 1;
        for (int i12 = i10; i12 < str.length(); i12++) {
            char cCharAt = str.charAt(i12);
            if (c10 == 0) {
                if (cCharAt == '+' || cCharAt == '#') {
                    throw new IllegalArgumentException("Topic filter [" + str.substring(i10) + "] contains misplaced wildcard characters. Wildcard (" + cCharAt + ") at index " + (i12 - i10) + " must follow a topic level separator.");
                }
                if (cCharAt == '/') {
                }
            } else if (c10 != 1) {
                if (c10 == 2) {
                    throw new IllegalArgumentException("Topic filter [" + str.substring(i10) + "] contains misplaced wildcard characters. Multi level wildcard (#) must be the last character.");
                }
                if (c10 != 3) {
                    continue;
                } else if (cCharAt != '/') {
                    StringBuilder sb2 = new StringBuilder("Topic filter [");
                    sb2.append(str.substring(i10));
                    sb2.append("] contains misplaced wildcard characters. Single level wildcard (+) at index ");
                    throw new IllegalArgumentException(b.a(sb2, (i12 - i10) - 1, " must be followed by a topic level separator."));
                }
            } else if (cCharAt == '#') {
                i11 |= 1;
                c10 = 2;
            } else if (cCharAt != '+') {
                c10 = cCharAt != '/' ? (char) 0 : (char) 1;
            } else {
                i11 |= 2;
                c10 = 3;
            }
        }
        return i11;
    }

    @NotNull
    public static MqttTopicFilterImpl of(@NotNull MqttTopicImpl mqttTopicImpl) {
        return new MqttTopicFilterImpl(mqttTopicImpl.toString(), 0);
    }

    @NotNull
    public static MqttTopicFilterImpl of(@NotNull MqttSharedTopicFilterImpl mqttSharedTopicFilterImpl) {
        return new MqttTopicFilterImpl(mqttSharedTopicFilterImpl.getTopicFilterString(), mqttSharedTopicFilterImpl.wildcardFlags);
    }

    @Nullable
    public static MqttTopicFilterImpl of(byte[] bArr) {
        if (bArr.length == 0 || !MqttBinaryData.isInRange(bArr) || MqttUtf8StringImpl.isWellFormed(bArr)) {
            return null;
        }
        if (MqttSharedTopicFilterImpl.isShared(bArr)) {
            return MqttSharedTopicFilterImpl.ofInternal(bArr);
        }
        int iValidateWildcards = validateWildcards(bArr, 0);
        if (iValidateWildcards == -1) {
            return null;
        }
        return new MqttTopicFilterImpl(bArr, iValidateWildcards);
    }

    @Override // com.hivemq.client.mqtt.datatypes.MqttTopicFilter
    public boolean matches(@Nullable MqttTopicFilter mqttTopicFilter) {
        return matches(MqttChecks.topicFilter(mqttTopicFilter));
    }

    public boolean matches(@NotNull MqttTopicFilterImpl mqttTopicFilterImpl) {
        return matches(toBinary(), getFilterByteStart(), mqttTopicFilterImpl.toBinary(), mqttTopicFilterImpl.getFilterByteStart());
    }

    private static boolean matches(byte[] bArr, int i10, byte[] bArr2, int i11) {
        while (i10 < bArr.length) {
            int i12 = i10 + 1;
            byte b10 = bArr[i10];
            if (b10 == 35) {
                return true;
            }
            if (b10 == 43) {
                if (bArr2[i11] == 35) {
                    return false;
                }
                while (i11 < bArr2.length && bArr2[i11] != 47) {
                    i11++;
                }
            } else {
                if (i11 == bArr2.length) {
                    return b10 == 47 && i10 + 2 == bArr.length && bArr[i12] == 35;
                }
                int i13 = i11 + 1;
                if (bArr2[i11] != b10) {
                    return false;
                }
                i11 = i13;
            }
            i10 = i12;
        }
        return i10 == bArr.length && i11 == bArr2.length;
    }
}