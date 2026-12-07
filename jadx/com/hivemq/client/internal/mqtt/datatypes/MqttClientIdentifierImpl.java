package com.hivemq.client.internal.mqtt.datatypes;

import com.hivemq.client.annotations.Immutable;
import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Contract;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Checks;
import com.hivemq.client.mqtt.datatypes.MqttClientIdentifier;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
public class MqttClientIdentifierImpl extends MqttUtf8StringImpl implements MqttClientIdentifier {
    private static final int MUST_BE_ALLOWED_BY_SERVER_MAX_BYTES = 23;
    private static final int MUST_BE_ALLOWED_BY_SERVER_MIN_BYTES = 1;

    @NotNull
    public static final MqttClientIdentifierImpl REQUEST_CLIENT_IDENTIFIER_FROM_SERVER = new MqttClientIdentifierImpl(new byte[0]);

    private MqttClientIdentifierImpl(byte[] bArr) {
        super(bArr);
    }

    @Nullable
    public static MqttClientIdentifierImpl decode(@NotNull ByteBuf byteBuf) {
        byte[] bArrDecode = MqttBinaryData.decode(byteBuf);
        if (bArrDecode == null) {
            return null;
        }
        return of(bArrDecode);
    }

    @Contract("null -> fail")
    @NotNull
    public static MqttClientIdentifierImpl of(@Nullable String str) {
        Checks.notNull(str, "Client identifier");
        MqttUtf8StringImpl.checkLength(str, "Client identifier");
        MqttUtf8StringImpl.checkWellFormed(str, "Client identifier");
        return new MqttClientIdentifierImpl(str);
    }

    @Override // com.hivemq.client.mqtt.datatypes.MqttClientIdentifier
    public boolean mustBeAllowedByServer() {
        byte[] binary = toBinary();
        int length = binary.length;
        if (length < 1 || length > 23) {
            return false;
        }
        for (byte b10 : binary) {
            if ((b10 < 97 || b10 > 122) && ((b10 < 65 || b10 > 90) && (b10 < 48 || b10 > 57))) {
                return false;
            }
        }
        return true;
    }

    private MqttClientIdentifierImpl(@NotNull String str) {
        super(str);
    }

    @Nullable
    public static MqttClientIdentifierImpl of(byte[] bArr) {
        if (!MqttBinaryData.isInRange(bArr) || MqttUtf8StringImpl.isWellFormed(bArr)) {
            return null;
        }
        return new MqttClientIdentifierImpl(bArr);
    }
}