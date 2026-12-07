package com.androidquery.auth;

import android.content.Context;
import com.androidquery.callback.c;
import java.net.HttpURLConnection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import org.apache.http.HttpRequest;

/* JADX INFO: compiled from: AccountHandle.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LinkedHashSet<com.androidquery.callback.a<?, ?>> f72756a;

    public void a(com.androidquery.callback.a<?, ?> aVar, HttpURLConnection httpURLConnection) {
    }

    public void b(com.androidquery.callback.a<?, ?> aVar, HttpRequest httpRequest) {
    }

    protected abstract void c();

    public synchronized void d(com.androidquery.callback.a<?, ?> aVar) {
        try {
            LinkedHashSet<com.androidquery.callback.a<?, ?>> linkedHashSet = this.f72756a;
            if (linkedHashSet == null) {
                LinkedHashSet<com.androidquery.callback.a<?, ?>> linkedHashSet2 = new LinkedHashSet<>();
                this.f72756a = linkedHashSet2;
                linkedHashSet2.add(aVar);
                c();
            } else {
                linkedHashSet.add(aVar);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public abstract boolean e();

    public abstract boolean f(com.androidquery.callback.a<?, ?> aVar, c cVar);

    protected synchronized void g(Context context, int i10, String str) {
        try {
            LinkedHashSet<com.androidquery.callback.a<?, ?>> linkedHashSet = this.f72756a;
            if (linkedHashSet != null) {
                Iterator<com.androidquery.callback.a<?, ?>> it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    it.next().C(i10, str);
                }
                this.f72756a = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public String h(String str) {
        return str;
    }

    public String i(String str) {
        return str;
    }

    public abstract boolean j(com.androidquery.callback.a<?, ?> aVar);

    protected synchronized void k(Context context) {
        try {
            LinkedHashSet<com.androidquery.callback.a<?, ?>> linkedHashSet = this.f72756a;
            if (linkedHashSet != null) {
                Iterator<com.androidquery.callback.a<?, ?>> it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    it.next().f(context);
                }
                this.f72756a = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void l() {
    }
}