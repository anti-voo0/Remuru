package com.google.crypto.tink;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: TinkProtoKeysetFormat.java */
/* JADX INFO: loaded from: classes5.dex */
public final class z1 {
    private z1() {
    }

    public static f1 a(byte[] serializedEncryptedKeyset, b keysetEncryptionAead, byte[] associatedData) throws GeneralSecurityException {
        try {
            return f1.O(c.b(serializedEncryptedKeyset), keysetEncryptionAead, associatedData);
        } catch (IOException unused) {
            throw new GeneralSecurityException("Parse keyset failed");
        }
    }

    public static f1 b(byte[] serializedKeyset, w1 access) throws GeneralSecurityException {
        if (access == null) {
            throw new NullPointerException("SecretKeyAccess cannot be null");
        }
        try {
            return f1.o(((c) c.b(serializedKeyset)).read());
        } catch (IOException unused) {
            throw new GeneralSecurityException("Parse keyset failed");
        }
    }

    public static f1 c(byte[] serializedKeyset) throws GeneralSecurityException {
        return f1.N(serializedKeyset);
    }

    public static byte[] d(f1 keysetHandle, b keysetEncryptionAead, byte[] associatedData) throws GeneralSecurityException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            keysetHandle.V(d.d(byteArrayOutputStream), keysetEncryptionAead, associatedData);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            throw new GeneralSecurityException("Serialize keyset failed");
        }
    }

    public static byte[] e(f1 keysetHandle, w1 access) throws GeneralSecurityException {
        if (access == null) {
            throw new NullPointerException("SecretKeyAccess cannot be null");
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            f.f(keysetHandle, d.d(byteArrayOutputStream));
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            throw new GeneralSecurityException("Serialize keyset failed");
        }
    }

    public static byte[] f(f1 keysetHandle) throws GeneralSecurityException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            keysetHandle.U(d.d(byteArrayOutputStream));
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            throw new GeneralSecurityException("Serialize keyset failed");
        }
    }
}