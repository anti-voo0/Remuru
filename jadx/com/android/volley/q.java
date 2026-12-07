package com.android.volley;

import androidx.annotation.q0;
import com.android.volley.e;

/* JADX INFO: compiled from: Response.java */
/* JADX INFO: loaded from: classes3.dex */
public class q<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    public final T f72606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    public final e.a f72607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    public final VolleyError f72608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f72609d;

    /* JADX INFO: compiled from: Response.java */
    public interface a {
        void onErrorResponse(VolleyError volleyError);
    }

    /* JADX INFO: compiled from: Response.java */
    public interface b<T> {
        void onResponse(T t10);
    }

    private q(@q0 T t10, @q0 e.a aVar) {
        this.f72609d = false;
        this.f72606a = t10;
        this.f72607b = aVar;
        this.f72608c = null;
    }

    public static <T> q<T> a(VolleyError volleyError) {
        return new q<>(volleyError);
    }

    public static <T> q<T> c(@q0 T t10, @q0 e.a aVar) {
        return new q<>(t10, aVar);
    }

    public boolean b() {
        return this.f72608c == null;
    }

    private q(VolleyError volleyError) {
        this.f72609d = false;
        this.f72606a = null;
        this.f72607b = null;
        this.f72608c = volleyError;
    }
}