package com.loc;

import android.content.Context;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: LocationRequest.java */
/* JADX INFO: loaded from: classes5.dex */
public final class fr extends bq {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Map<String, String> f92394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f92395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f92396f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    byte[] f92397g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    byte[] f92398h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f92399i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    String f92400j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    Map<String, String> f92401k;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    boolean f92402p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f92403q;

    public fr(Context context, x xVar) {
        super(context, xVar);
        this.f92394d = null;
        this.f92403q = "";
        this.f92395e = "";
        this.f92396f = "";
        this.f92397g = null;
        this.f92398h = null;
        this.f92399i = false;
        this.f92400j = null;
        this.f92401k = null;
        this.f92402p = false;
    }

    @Override // com.loc.bu
    public final Map<String, String> a() {
        return this.f92394d;
    }

    @Override // com.loc.bq
    public final byte[] a_() {
        return this.f92397g;
    }

    @Override // com.loc.bu
    public final String b() {
        return this.f92395e;
    }

    @Override // com.loc.bq
    public final byte[] b_() {
        return this.f92398h;
    }

    @Override // com.loc.s, com.loc.bu
    public final String c() {
        return this.f92396f;
    }

    @Override // com.loc.bu
    public final String c_() {
        return "loc";
    }

    public final void d(String str) {
        this.f92396f = str;
    }

    @Override // com.loc.bq, com.loc.bu
    public final Map<String, String> e() {
        return this.f92401k;
    }

    @Override // com.loc.bu
    public final String g() {
        return this.f92403q;
    }

    @Override // com.loc.bq
    public final boolean i() {
        return this.f92399i;
    }

    @Override // com.loc.bq
    public final String j() {
        return this.f92400j;
    }

    @Override // com.loc.bq
    protected final boolean k() {
        return this.f92402p;
    }

    public final void a(Map<String, String> map) {
        this.f92401k = map;
    }

    public final void b(String str) {
        this.f92400j = str;
    }

    public final void c(String str) {
        this.f92395e = str;
    }

    public final void e(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f92403q = "";
        } else {
            this.f92403q = str;
        }
    }

    public final void b(Map<String, String> map) {
        this.f92394d = map;
    }

    public final void c(boolean z10) {
        this.f92402p = z10;
    }

    public final void b(boolean z10) {
        this.f92399i = z10;
    }

    public final void c(byte[] bArr) {
        this.f92397g = bArr;
    }

    public final void b(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            if (bArr != null) {
                try {
                    byteArrayOutputStream2.write(bq.a(bArr));
                    byteArrayOutputStream2.write(bArr);
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    try {
                        th.printStackTrace();
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                                return;
                            } catch (IOException e10) {
                                e10.printStackTrace();
                                return;
                            }
                        }
                        return;
                    } catch (Throwable th2) {
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                        }
                        throw th2;
                    }
                }
            }
            this.f92398h = byteArrayOutputStream2.toByteArray();
            try {
                byteArrayOutputStream2.close();
            } catch (IOException e12) {
                e12.printStackTrace();
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}