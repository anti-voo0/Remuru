package com.airbnb.lottie.model.content;

import android.graphics.Paint;
import androidx.annotation.q0;
import com.airbnb.lottie.animation.content.u;
import com.airbnb.lottie.w0;
import java.util.List;

/* JADX INFO: compiled from: ShapeStroke.java */
/* JADX INFO: loaded from: classes3.dex */
public class r implements com.airbnb.lottie.model.content.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f70504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    private final com.airbnb.lottie.model.animatable.b f70505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<com.airbnb.lottie.model.animatable.b> f70506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.a f70507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.d f70508e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.b f70509f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f70510g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final c f70511h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f70512i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f70513j;

    /* JADX INFO: compiled from: ShapeStroke.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f70514a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f70515b;

        static {
            int[] iArr = new int[c.values().length];
            f70515b = iArr;
            try {
                iArr[c.BEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f70515b[c.MITER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f70515b[c.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[b.values().length];
            f70514a = iArr2;
            try {
                iArr2[b.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f70514a[b.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f70514a[b.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: compiled from: ShapeStroke.java */
    public enum b {
        BUTT,
        ROUND,
        UNKNOWN;

        public Paint.Cap b() {
            int i10 = a.f70514a[ordinal()];
            return i10 != 1 ? i10 != 2 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }
    }

    /* JADX INFO: compiled from: ShapeStroke.java */
    public enum c {
        MITER,
        ROUND,
        BEVEL;

        public Paint.Join b() {
            int i10 = a.f70515b[ordinal()];
            if (i10 == 1) {
                return Paint.Join.BEVEL;
            }
            if (i10 == 2) {
                return Paint.Join.MITER;
            }
            if (i10 != 3) {
                return null;
            }
            return Paint.Join.ROUND;
        }
    }

    public r(String str, @q0 com.airbnb.lottie.model.animatable.b bVar, List<com.airbnb.lottie.model.animatable.b> list, com.airbnb.lottie.model.animatable.a aVar, com.airbnb.lottie.model.animatable.d dVar, com.airbnb.lottie.model.animatable.b bVar2, b bVar3, c cVar, float f10, boolean z10) {
        this.f70504a = str;
        this.f70505b = bVar;
        this.f70506c = list;
        this.f70507d = aVar;
        this.f70508e = dVar;
        this.f70509f = bVar2;
        this.f70510g = bVar3;
        this.f70511h = cVar;
        this.f70512i = f10;
        this.f70513j = z10;
    }

    @Override // com.airbnb.lottie.model.content.c
    public com.airbnb.lottie.animation.content.c a(w0 w0Var, com.airbnb.lottie.k kVar, com.airbnb.lottie.model.layer.b bVar) {
        return new u(w0Var, bVar, this);
    }

    public b b() {
        return this.f70510g;
    }

    public com.airbnb.lottie.model.animatable.a c() {
        return this.f70507d;
    }

    public com.airbnb.lottie.model.animatable.b d() {
        return this.f70505b;
    }

    public c e() {
        return this.f70511h;
    }

    public List<com.airbnb.lottie.model.animatable.b> f() {
        return this.f70506c;
    }

    public float g() {
        return this.f70512i;
    }

    public String h() {
        return this.f70504a;
    }

    public com.airbnb.lottie.model.animatable.d i() {
        return this.f70508e;
    }

    public com.airbnb.lottie.model.animatable.b j() {
        return this.f70509f;
    }

    public boolean k() {
        return this.f70513j;
    }
}