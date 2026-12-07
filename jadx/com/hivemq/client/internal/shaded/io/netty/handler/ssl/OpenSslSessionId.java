package com.hivemq.client.internal.shaded.io.netty.handler.ssl;

import com.hivemq.client.internal.shaded.io.netty.util.internal.EmptyArrays;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
final class OpenSslSessionId {
    static final OpenSslSessionId NULL_ID = new OpenSslSessionId(EmptyArrays.EMPTY_BYTES);
    private final int hashCode;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final byte[] f91428id;

    OpenSslSessionId(byte[] bArr) {
        this.f91428id = bArr;
        this.hashCode = Arrays.hashCode(bArr);
    }

    byte[] cloneBytes() {
        return (byte[]) this.f91428id.clone();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OpenSslSessionId) {
            return Arrays.equals(this.f91428id, ((OpenSslSessionId) obj).f91428id);
        }
        return false;
    }

    public int hashCode() {
        return this.hashCode;
    }

    public String toString() {
        return "OpenSslSessionId{id=" + Arrays.toString(this.f91428id) + '}';
    }
}