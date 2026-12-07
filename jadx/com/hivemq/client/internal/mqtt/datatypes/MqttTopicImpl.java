package com.hivemq.client.internal.mqtt.datatypes;

import com.hivemq.client.annotations.Immutable;
import com.hivemq.client.internal.mqtt.datatypes.MqttTopicImplBuilder;
import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Contract;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Checks;
import com.hivemq.client.internal.util.collections.ImmutableList;
import com.hivemq.client.mqtt.datatypes.MqttTopic;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
public class MqttTopicImpl extends MqttUtf8StringImpl implements MqttTopic {
    private MqttTopicImpl(byte[] bArr) {
        super(bArr);
    }

    private static void checkNoWildcardCharacters(@NotNull String str, @NotNull String str2) {
        int iIndexOf = str.indexOf(35);
        if (iIndexOf != -1) {
            throw new IllegalArgumentException(str2 + " [" + str + "] must not contain multi level wildcard (#), found at index " + iIndexOf + ".");
        }
        int iIndexOf2 = str.indexOf(43);
        if (iIndexOf2 == -1) {
            return;
        }
        throw new IllegalArgumentException(str2 + " [" + str + "] must not contain single level wildcard (+), found at index " + iIndexOf2 + ".");
    }

    static void checkWellFormed(@NotNull String str, @NotNull String str2) {
        MqttUtf8StringImpl.checkWellFormed(str, str2);
        checkNoWildcardCharacters(str, str2);
    }

    private static boolean containsWildcardCharacters(byte[] bArr) {
        for (byte b10 : bArr) {
            if (b10 == 35 || b10 == 43) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public static MqttTopicImpl decode(@NotNull ByteBuf byteBuf) {
        byte[] bArrDecode = MqttBinaryData.decode(byteBuf);
        if (bArrDecode == null) {
            return null;
        }
        return of(bArrDecode);
    }

    static boolean isWellFormed(byte[] bArr) {
        return MqttUtf8StringImpl.isWellFormed(bArr) || containsWildcardCharacters(bArr);
    }

    @Contract("null -> fail")
    @NotNull
    public static MqttTopicImpl of(@Nullable String str) {
        return of(str, "Topic");
    }

    @NotNull
    static ImmutableList<String> splitLevels(@NotNull String str) {
        ImmutableList.Builder builder = ImmutableList.builder();
        int i10 = 0;
        while (true) {
            int iIndexOf = str.indexOf(47, i10);
            if (iIndexOf == -1) {
                builder.add(str.substring(i10));
                return builder.build();
            }
            builder.add(str.substring(i10, iIndexOf));
            i10 = iIndexOf + 1;
        }
    }

    private MqttTopicImpl(@NotNull String str) {
        super(str);
    }

    @Contract("null, _ -> fail")
    @NotNull
    public static MqttTopicImpl of(@Nullable String str, @NotNull String str2) {
        Checks.notEmpty(str, str2);
        MqttUtf8StringImpl.checkLength(str, str2);
        checkWellFormed(str, str2);
        return new MqttTopicImpl(str);
    }

    @Override // com.hivemq.client.mqtt.datatypes.MqttTopic
    public MqttTopicImplBuilder.Default extend() {
        return new MqttTopicImplBuilder.Default(this);
    }

    @Override // com.hivemq.client.mqtt.datatypes.MqttTopic
    @NotNull
    public MqttTopicFilterImpl filter() {
        return MqttTopicFilterImpl.of(this);
    }

    @Override // com.hivemq.client.mqtt.datatypes.MqttTopic
    @NotNull
    public ImmutableList<String> getLevels() {
        return splitLevels(toString());
    }

    @Nullable
    public static MqttTopicImpl of(byte[] bArr) {
        if (bArr.length == 0 || !MqttBinaryData.isInRange(bArr) || isWellFormed(bArr)) {
            return null;
        }
        return new MqttTopicImpl(bArr);
    }
}