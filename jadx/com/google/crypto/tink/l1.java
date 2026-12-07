package com.google.crypto.tink;

import com.google.crypto.tink.proto.r5;
import java.io.IOException;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: LegacyKeysetSerialization.java */
/* JADX INFO: loaded from: classes5.dex */
public final class l1 {
    private l1() {
    }

    public static r5 a(f1 handle) {
        return handle.z();
    }

    public static f1 b(h1 reader, b aead, byte[] associatedData) throws GeneralSecurityException, IOException {
        return f1.O(reader, aead, associatedData);
    }

    public static f1 c(h1 reader, w1 access) throws GeneralSecurityException, IOException {
        if (access != null) {
            return f.d(reader);
        }
        throw new NullPointerException("SecretKeyAccess cannot be null");
    }

    public static f1 d(h1 reader) throws GeneralSecurityException, IOException {
        return f1.M(reader);
    }

    public static void e(f1 keysetHandle, i1 writer, b aead, byte[] associatedData) throws GeneralSecurityException, IOException {
        keysetHandle.V(writer, aead, associatedData);
    }

    public static void f(f1 keysetHandle, i1 writer, w1 access) throws IOException {
        if (access == null) {
            throw new NullPointerException("SecretKeyAccess cannot be null");
        }
        f.f(keysetHandle, writer);
    }

    public static void g(f1 keysetHandle, i1 writer) throws GeneralSecurityException, IOException {
        keysetHandle.U(writer);
    }
}