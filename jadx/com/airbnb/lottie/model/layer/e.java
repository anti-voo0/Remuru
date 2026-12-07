package com.airbnb.lottie.model.layer;

import androidx.annotation.q0;
import androidx.compose.material3.ob;
import com.airbnb.lottie.k;
import com.airbnb.lottie.model.animatable.l;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: Layer.java */
/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<com.airbnb.lottie.model.content.c> f70569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f70570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f70571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f70572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f70573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f70574f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    private final String f70575g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<com.airbnb.lottie.model.content.h> f70576h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final l f70577i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f70578j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f70579k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f70580l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final float f70581m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final float f70582n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final float f70583o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final float f70584p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @q0
    private final com.airbnb.lottie.model.animatable.j f70585q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @q0
    private final com.airbnb.lottie.model.animatable.k f70586r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @q0
    private final com.airbnb.lottie.model.animatable.b f70587s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final List<com.airbnb.lottie.value.a<Float>> f70588t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final b f70589u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f70590v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @q0
    private final com.airbnb.lottie.model.content.a f70591w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @q0
    private final com.airbnb.lottie.parser.j f70592x;

    /* JADX INFO: compiled from: Layer.java */
    public enum a {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    /* JADX INFO: compiled from: Layer.java */
    public enum b {
        NONE,
        ADD,
        INVERT,
        LUMA,
        LUMA_INVERTED,
        UNKNOWN
    }

    public e(List<com.airbnb.lottie.model.content.c> list, k kVar, String str, long j10, a aVar, long j11, @q0 String str2, List<com.airbnb.lottie.model.content.h> list2, l lVar, int i10, int i11, int i12, float f10, float f11, float f12, float f13, @q0 com.airbnb.lottie.model.animatable.j jVar, @q0 com.airbnb.lottie.model.animatable.k kVar2, List<com.airbnb.lottie.value.a<Float>> list3, b bVar, @q0 com.airbnb.lottie.model.animatable.b bVar2, boolean z10, @q0 com.airbnb.lottie.model.content.a aVar2, @q0 com.airbnb.lottie.parser.j jVar2) {
        this.f70569a = list;
        this.f70570b = kVar;
        this.f70571c = str;
        this.f70572d = j10;
        this.f70573e = aVar;
        this.f70574f = j11;
        this.f70575g = str2;
        this.f70576h = list2;
        this.f70577i = lVar;
        this.f70578j = i10;
        this.f70579k = i11;
        this.f70580l = i12;
        this.f70581m = f10;
        this.f70582n = f11;
        this.f70583o = f12;
        this.f70584p = f13;
        this.f70585q = jVar;
        this.f70586r = kVar2;
        this.f70588t = list3;
        this.f70589u = bVar;
        this.f70587s = bVar2;
        this.f70590v = z10;
        this.f70591w = aVar2;
        this.f70592x = jVar2;
    }

    @q0
    public com.airbnb.lottie.model.content.a a() {
        return this.f70591w;
    }

    k b() {
        return this.f70570b;
    }

    @q0
    public com.airbnb.lottie.parser.j c() {
        return this.f70592x;
    }

    public long d() {
        return this.f70572d;
    }

    List<com.airbnb.lottie.value.a<Float>> e() {
        return this.f70588t;
    }

    public a f() {
        return this.f70573e;
    }

    List<com.airbnb.lottie.model.content.h> g() {
        return this.f70576h;
    }

    b h() {
        return this.f70589u;
    }

    public String i() {
        return this.f70571c;
    }

    long j() {
        return this.f70574f;
    }

    float k() {
        return this.f70584p;
    }

    float l() {
        return this.f70583o;
    }

    @q0
    public String m() {
        return this.f70575g;
    }

    List<com.airbnb.lottie.model.content.c> n() {
        return this.f70569a;
    }

    int o() {
        return this.f70580l;
    }

    int p() {
        return this.f70579k;
    }

    int q() {
        return this.f70578j;
    }

    float r() {
        return this.f70582n / this.f70570b.e();
    }

    @q0
    com.airbnb.lottie.model.animatable.j s() {
        return this.f70585q;
    }

    @q0
    com.airbnb.lottie.model.animatable.k t() {
        return this.f70586r;
    }

    public String toString() {
        return y("");
    }

    @q0
    com.airbnb.lottie.model.animatable.b u() {
        return this.f70587s;
    }

    float v() {
        return this.f70581m;
    }

    l w() {
        return this.f70577i;
    }

    public boolean x() {
        return this.f70590v;
    }

    public String y(String str) {
        StringBuilder sbA = ob.a(str);
        sbA.append(i());
        sbA.append("\n");
        e eVarX = this.f70570b.x(j());
        if (eVarX != null) {
            sbA.append("\t\tParents: ");
            sbA.append(eVarX.i());
            e eVarX2 = this.f70570b.x(eVarX.j());
            while (eVarX2 != null) {
                sbA.append("->");
                sbA.append(eVarX2.i());
                eVarX2 = this.f70570b.x(eVarX2.j());
            }
            sbA.append(str);
            sbA.append("\n");
        }
        if (!g().isEmpty()) {
            sbA.append(str);
            sbA.append("\tMasks: ");
            sbA.append(g().size());
            sbA.append("\n");
        }
        if (q() != 0 && p() != 0) {
            sbA.append(str);
            sbA.append("\tBackground: ");
            sbA.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(q()), Integer.valueOf(p()), Integer.valueOf(o())));
        }
        if (!this.f70569a.isEmpty()) {
            sbA.append(str);
            sbA.append("\tShapes:\n");
            for (com.airbnb.lottie.model.content.c cVar : this.f70569a) {
                sbA.append(str);
                sbA.append("\t\t");
                sbA.append(cVar);
                sbA.append("\n");
            }
        }
        return sbA.toString();
    }
}