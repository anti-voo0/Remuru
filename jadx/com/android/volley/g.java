package com.android.volley;

/* JADX INFO: compiled from: DefaultRetryPolicy.java */
/* JADX INFO: loaded from: classes3.dex */
public class g implements s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f72553e = 2500;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f72554f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f72555g = 1.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f72556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f72557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f72558c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f72559d;

    public g() {
        this(f72553e, 1, 1.0f);
    }

    @Override // com.android.volley.s
    public int a() {
        return this.f72557b;
    }

    @Override // com.android.volley.s
    public void b(VolleyError volleyError) throws VolleyError {
        this.f72557b++;
        int i10 = this.f72556a;
        this.f72556a = i10 + ((int) (i10 * this.f72559d));
        if (!e()) {
            throw volleyError;
        }
    }

    @Override // com.android.volley.s
    public int c() {
        return this.f72556a;
    }

    public float d() {
        return this.f72559d;
    }

    protected boolean e() {
        return this.f72557b <= this.f72558c;
    }

    public g(int i10, int i11, float f10) {
        this.f72556a = i10;
        this.f72558c = i11;
        this.f72559d = f10;
    }
}