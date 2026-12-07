package com.loc;

import android.content.Context;
import android.text.TextUtils;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: compiled from: HeaderAddStrategy.java */
/* JADX INFO: loaded from: classes5.dex */
public final class cg extends ck {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f91863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f91864b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private bi f91865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Object[] f91866f;

    public cg(Context context, ck ckVar, bi biVar, String str, Object... objArr) {
        super(ckVar);
        this.f91863a = context;
        this.f91864b = str;
        this.f91865e = biVar;
        this.f91866f = objArr;
    }

    private String b() {
        try {
            return String.format(y.c(this.f91864b), this.f91866f);
        } catch (Throwable th) {
            th.printStackTrace();
            aw.b(th, "ofm", "gpj");
            return "";
        }
    }

    @Override // com.loc.ck
    protected final byte[] a(byte[] bArr) throws BadPaddingException, NoSuchPaddingException, InvalidKeySpecException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException {
        String strA = y.a(bArr);
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return y.a("{\"pinfo\":\"" + y.a(this.f91865e.b(y.a(b()))) + "\",\"els\":[" + strA + "]}");
    }
}