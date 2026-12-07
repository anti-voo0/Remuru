package com.android.volley;

/* JADX INFO: loaded from: classes3.dex */
public class VolleyError extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f72485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f72486b;

    public VolleyError() {
        this.f72485a = null;
    }

    public long a() {
        return this.f72486b;
    }

    void b(long j10) {
        this.f72486b = j10;
    }

    public VolleyError(l lVar) {
        this.f72485a = lVar;
    }

    public VolleyError(String str) {
        super(str);
        this.f72485a = null;
    }

    public VolleyError(String str, Throwable th) {
        super(str, th);
        this.f72485a = null;
    }

    public VolleyError(Throwable th) {
        super(th);
        this.f72485a = null;
    }
}