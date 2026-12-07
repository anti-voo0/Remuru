package com.airbnb.lottie;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import androidx.annotation.c1;
import androidx.annotation.n1;
import androidx.collection.q3;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: LottieComposition.java */
/* JADX INFO: loaded from: classes3.dex */
public class k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, List<com.airbnb.lottie.model.layer.e>> f70347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, x0> f70348d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<String, com.airbnb.lottie.model.c> f70349e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<com.airbnb.lottie.model.h> f70350f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private q3<com.airbnb.lottie.model.d> f70351g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private androidx.collection.i1<com.airbnb.lottie.model.layer.e> f70352h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<com.airbnb.lottie.model.layer.e> f70353i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Rect f70354j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f70355k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f70356l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f70357m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f70358n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h1 f70345a = new h1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashSet<String> f70346b = new HashSet<>();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f70359o = 0;

    /* JADX INFO: compiled from: LottieComposition.java */
    @Deprecated
    public static class b {

        /* JADX INFO: compiled from: LottieComposition.java */
        private static final class a implements y0<k>, com.airbnb.lottie.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final g1 f70360a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f70361b;

            @Override // com.airbnb.lottie.y0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onResult(k kVar) {
                if (this.f70361b) {
                    return;
                }
                this.f70360a.a(kVar);
            }

            @Override // com.airbnb.lottie.b
            public void cancel() {
                this.f70361b = true;
            }

            private a(g1 g1Var) {
                this.f70361b = false;
                this.f70360a = g1Var;
            }
        }

        private b() {
        }

        @Deprecated
        public static com.airbnb.lottie.b a(Context context, String str, g1 g1Var) {
            a aVar = new a(g1Var);
            d0.v(context, str).d(aVar);
            return aVar;
        }

        @n1
        @androidx.annotation.q0
        @Deprecated
        public static k b(Context context, String str) {
            return d0.x(context, str).b();
        }

        @Deprecated
        public static com.airbnb.lottie.b c(InputStream inputStream, g1 g1Var) {
            a aVar = new a(g1Var);
            d0.A(inputStream, null).d(aVar);
            return aVar;
        }

        @n1
        @androidx.annotation.q0
        @Deprecated
        public static k d(InputStream inputStream) {
            return d0.C(inputStream, null).b();
        }

        @n1
        @androidx.annotation.q0
        @Deprecated
        public static k e(InputStream inputStream, boolean z10) {
            if (z10) {
                com.airbnb.lottie.utils.d.e("Lottie now auto-closes input stream!");
            }
            return d0.C(inputStream, null).b();
        }

        @Deprecated
        public static com.airbnb.lottie.b f(com.airbnb.lottie.parser.moshi.c cVar, g1 g1Var) {
            a aVar = new a(g1Var);
            d0.E(cVar, null).d(aVar);
            return aVar;
        }

        @Deprecated
        public static com.airbnb.lottie.b g(String str, g1 g1Var) {
            a aVar = new a(g1Var);
            d0.H(str, null).d(aVar);
            return aVar;
        }

        @n1
        @androidx.annotation.q0
        @Deprecated
        public static k h(Resources resources, JSONObject jSONObject) {
            return d0.J(jSONObject, null).b();
        }

        @n1
        @androidx.annotation.q0
        @Deprecated
        public static k i(com.airbnb.lottie.parser.moshi.c cVar) {
            return d0.F(cVar, null).b();
        }

        @n1
        @androidx.annotation.q0
        @Deprecated
        public static k j(String str) {
            return d0.I(str, null).b();
        }

        @Deprecated
        public static com.airbnb.lottie.b k(Context context, @androidx.annotation.v0 int i10, g1 g1Var) {
            a aVar = new a(g1Var);
            d0.K(context, i10).d(aVar);
            return aVar;
        }
    }

    @androidx.annotation.c1({c1.a.LIBRARY})
    public void a(String str) {
        com.airbnb.lottie.utils.d.e(str);
        this.f70346b.add(str);
    }

    public Rect b() {
        return this.f70354j;
    }

    public q3<com.airbnb.lottie.model.d> c() {
        return this.f70351g;
    }

    public float d() {
        return (long) ((e() / this.f70357m) * 1000.0f);
    }

    public float e() {
        return this.f70356l - this.f70355k;
    }

    public float f() {
        return this.f70356l;
    }

    public Map<String, com.airbnb.lottie.model.c> g() {
        return this.f70349e;
    }

    public float h(float f10) {
        return com.airbnb.lottie.utils.i.k(this.f70355k, this.f70356l, f10);
    }

    public float i() {
        return this.f70357m;
    }

    public Map<String, x0> j() {
        return this.f70348d;
    }

    public List<com.airbnb.lottie.model.layer.e> k() {
        return this.f70353i;
    }

    @androidx.annotation.q0
    public com.airbnb.lottie.model.h l(String str) {
        int size = this.f70350f.size();
        for (int i10 = 0; i10 < size; i10++) {
            com.airbnb.lottie.model.h hVar = this.f70350f.get(i10);
            if (hVar.d(str)) {
                return hVar;
            }
        }
        return null;
    }

    public List<com.airbnb.lottie.model.h> m() {
        return this.f70350f;
    }

    @androidx.annotation.c1({c1.a.LIBRARY})
    public int n() {
        return this.f70359o;
    }

    public h1 o() {
        return this.f70345a;
    }

    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY})
    public List<com.airbnb.lottie.model.layer.e> p(String str) {
        return this.f70347c.get(str);
    }

    public float q(float f10) {
        float f11 = this.f70355k;
        return (f10 - f11) / (this.f70356l - f11);
    }

    public float r() {
        return this.f70355k;
    }

    public ArrayList<String> s() {
        HashSet<String> hashSet = this.f70346b;
        return new ArrayList<>(Arrays.asList((String[]) hashSet.toArray(new String[hashSet.size()])));
    }

    @androidx.annotation.c1({c1.a.LIBRARY})
    public boolean t() {
        return this.f70358n;
    }

    @androidx.annotation.o0
    public String toString() {
        StringBuilder sb2 = new StringBuilder("LottieComposition:\n");
        Iterator<com.airbnb.lottie.model.layer.e> it = this.f70353i.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().y("\t"));
        }
        return sb2.toString();
    }

    public boolean u() {
        return !this.f70348d.isEmpty();
    }

    @androidx.annotation.c1({c1.a.LIBRARY})
    public void v(int i10) {
        this.f70359o += i10;
    }

    @androidx.annotation.c1({c1.a.LIBRARY})
    public void w(Rect rect, float f10, float f11, float f12, List<com.airbnb.lottie.model.layer.e> list, androidx.collection.i1<com.airbnb.lottie.model.layer.e> i1Var, Map<String, List<com.airbnb.lottie.model.layer.e>> map, Map<String, x0> map2, q3<com.airbnb.lottie.model.d> q3Var, Map<String, com.airbnb.lottie.model.c> map3, List<com.airbnb.lottie.model.h> list2) {
        this.f70354j = rect;
        this.f70355k = f10;
        this.f70356l = f11;
        this.f70357m = f12;
        this.f70353i = list;
        this.f70352h = i1Var;
        this.f70347c = map;
        this.f70348d = map2;
        this.f70351g = q3Var;
        this.f70349e = map3;
        this.f70350f = list2;
    }

    @androidx.annotation.c1({c1.a.LIBRARY})
    public com.airbnb.lottie.model.layer.e x(long j10) {
        return (com.airbnb.lottie.model.layer.e) this.f70352h.g(j10);
    }

    @androidx.annotation.c1({c1.a.LIBRARY})
    public void y(boolean z10) {
        this.f70358n = z10;
    }

    public void z(boolean z10) {
        this.f70345a.g(z10);
    }
}