package com.loc;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: compiled from: EncryptRsaDataStrategy.java */
/* JADX INFO: loaded from: classes5.dex */
public final class cf extends ck {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private bi f91862a;

    public cf() {
        this.f91862a = new bk();
    }

    @Override // com.loc.ck
    protected final byte[] a(byte[] bArr) throws BadPaddingException, NoSuchPaddingException, InvalidKeySpecException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException {
        return this.f91862a.b(bArr);
    }

    public cf(ck ckVar) {
        super(ckVar);
        this.f91862a = new bk();
    }
}