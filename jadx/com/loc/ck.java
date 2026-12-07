package com.loc;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: compiled from: UpdateDataStrategy.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ck {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ck f91872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    byte[] f91873d = null;

    ck() {
    }

    public final byte[] a() throws BadPaddingException, NoSuchPaddingException, InvalidKeySpecException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException {
        byte[] bArrA = a(this.f91873d);
        ck ckVar = this.f91872c;
        if (ckVar == null) {
            return bArrA;
        }
        ckVar.f91873d = bArrA;
        return ckVar.a();
    }

    protected abstract byte[] a(byte[] bArr) throws BadPaddingException, NoSuchPaddingException, InvalidKeySpecException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException;

    public void b(byte[] bArr) {
    }

    ck(ck ckVar) {
        this.f91872c = ckVar;
    }
}