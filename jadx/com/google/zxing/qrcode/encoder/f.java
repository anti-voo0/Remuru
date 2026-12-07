package com.google.zxing.qrcode.encoder;

import com.google.zxing.qrcode.decoder.h;
import com.google.zxing.qrcode.decoder.j;

/* JADX INFO: compiled from: QRCode.java */
/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f91204f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h f91205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.zxing.qrcode.decoder.f f91206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private j f91207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f91208d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f91209e;

    public static boolean f(int i10) {
        return i10 >= 0 && i10 < 8;
    }

    public com.google.zxing.qrcode.decoder.f a() {
        return this.f91206b;
    }

    public int b() {
        return this.f91208d;
    }

    public b c() {
        return this.f91209e;
    }

    public h d() {
        return this.f91205a;
    }

    public j e() {
        return this.f91207c;
    }

    public void g(com.google.zxing.qrcode.decoder.f fVar) {
        this.f91206b = fVar;
    }

    public void h(int i10) {
        this.f91208d = i10;
    }

    public void i(b bVar) {
        this.f91209e = bVar;
    }

    public void j(h hVar) {
        this.f91205a = hVar;
    }

    public void k(j jVar) {
        this.f91207c = jVar;
    }

    public String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(200, "<<\n mode: ");
        sbA.append(this.f91205a);
        sbA.append("\n ecLevel: ");
        sbA.append(this.f91206b);
        sbA.append("\n version: ");
        sbA.append(this.f91207c);
        sbA.append("\n maskPattern: ");
        sbA.append(this.f91208d);
        if (this.f91209e == null) {
            sbA.append("\n matrix: null\n");
        } else {
            sbA.append("\n matrix:\n");
            sbA.append(this.f91209e);
        }
        sbA.append(">>\n");
        return sbA.toString();
    }
}