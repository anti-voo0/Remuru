package com.android.volley.toolbox;

import androidx.annotation.q0;
import com.android.volley.q;
import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: StringRequest.java */
/* JADX INFO: loaded from: classes3.dex */
public class a0 extends com.android.volley.n<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f72634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    @androidx.annotation.b0("mLock")
    private q.b<String> f72635b;

    public a0(int i10, String str, q.b<String> bVar, @q0 q.a aVar) {
        super(i10, str, aVar);
        this.f72634a = new Object();
        this.f72635b = bVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.volley.n
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void deliverResponse(String str) {
        q.b<String> bVar;
        synchronized (this.f72634a) {
            bVar = this.f72635b;
        }
        if (bVar != null) {
            bVar.onResponse(str);
        }
    }

    @Override // com.android.volley.n
    public void cancel() {
        super.cancel();
        synchronized (this.f72634a) {
            this.f72635b = null;
        }
    }

    @Override // com.android.volley.n
    protected com.android.volley.q<String> parseNetworkResponse(com.android.volley.l lVar) {
        String str;
        try {
            str = new String(lVar.f72574b, m.g(lVar.f72575c, "ISO-8859-1"));
        } catch (UnsupportedEncodingException unused) {
            str = new String(lVar.f72574b);
        }
        return com.android.volley.q.c(str, m.e(lVar));
    }

    public a0(String str, q.b<String> bVar, @q0 q.a aVar) {
        this(0, str, bVar, aVar);
    }
}