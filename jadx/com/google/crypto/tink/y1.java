package com.google.crypto.tink;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: TinkJsonProtoKeysetFormat.java */
/* JADX INFO: loaded from: classes5.dex */
public final class y1 {
    private y1() {
    }

    public static f1 a(String serializedEncryptedKeyset, b keysetEncryptionAead, byte[] associatedData) throws GeneralSecurityException {
        try {
            return f1.O(v0.s(serializedEncryptedKeyset), keysetEncryptionAead, associatedData);
        } catch (IOException unused) {
            throw new GeneralSecurityException("Parse keyset failed");
        }
    }

    public static f1 b(String serializedKeyset, w1 access) throws GeneralSecurityException {
        if (access == null) {
            throw new NullPointerException("SecretKeyAccess cannot be null");
        }
        try {
            return f1.o(v0.s(serializedKeyset).read());
        } catch (IOException unused) {
            throw new GeneralSecurityException("Parse keyset failed");
        }
    }

    public static f1 c(String serializedKeyset) throws GeneralSecurityException {
        try {
            return f1.M(v0.s(serializedKeyset));
        } catch (IOException unused) {
            throw new GeneralSecurityException("Parse keyset failed");
        }
    }

    public static String d(f1 keysetHandle, b keysetEncryptionAead, byte[] associatedData) throws GeneralSecurityException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            keysetHandle.V(w0.k(byteArrayOutputStream), keysetEncryptionAead, associatedData);
            return new String(byteArrayOutputStream.toByteArray(), com.google.crypto.tink.internal.w0.f86055a);
        } catch (IOException unused) {
            throw new GeneralSecurityException("Serialize keyset failed");
        }
    }

    public static String e(f1 keysetHandle, w1 access) throws GeneralSecurityException {
        if (access == null) {
            throw new NullPointerException("SecretKeyAccess cannot be null");
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            f.f(keysetHandle, w0.k(byteArrayOutputStream));
            return new String(byteArrayOutputStream.toByteArray(), com.google.crypto.tink.internal.w0.f86055a);
        } catch (IOException unused) {
            throw new GeneralSecurityException("Serialize keyset failed");
        }
    }

    public static String f(f1 keysetHandle) throws GeneralSecurityException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            keysetHandle.U(w0.k(byteArrayOutputStream));
            return new String(byteArrayOutputStream.toByteArray(), com.google.crypto.tink.internal.w0.f86055a);
        } catch (IOException unused) {
            throw new GeneralSecurityException("Serialize keyset failed");
        }
    }
}