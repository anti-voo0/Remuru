package com.bumptech.glide.request;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.g0;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.v;
import androidx.annotation.x;
import com.bumptech.glide.load.m;
import com.bumptech.glide.load.resource.bitmap.o;

/* JADX INFO: compiled from: RequestOptions.java */
/* JADX INFO: loaded from: classes3.dex */
public class h extends a<h> {

    @q0
    private static h A2;

    @q0
    private static h B2;

    @q0
    private static h C2;

    @q0
    private static h D2;

    @q0
    private static h E2;

    @q0
    private static h F2;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    @q0
    private static h f75998y2;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    @q0
    private static h f75999z2;

    @androidx.annotation.j
    @o0
    public static h V0(@o0 m<Bitmap> mVar) {
        return new h().N0(mVar, true);
    }

    @androidx.annotation.j
    @o0
    public static h X0() {
        if (C2 == null) {
            C2 = new h().k().j();
        }
        return C2;
    }

    @androidx.annotation.j
    @o0
    public static h Y0() {
        if (B2 == null) {
            B2 = new h().l().j();
        }
        return B2;
    }

    @androidx.annotation.j
    @o0
    public static h Z0() {
        if (D2 == null) {
            D2 = new h().m().j();
        }
        return D2;
    }

    @androidx.annotation.j
    @o0
    public static h a1(@o0 Class<?> cls) {
        return new h().o(cls);
    }

    @androidx.annotation.j
    @o0
    public static h b1(@o0 com.bumptech.glide.load.engine.j jVar) {
        return new h().q(jVar);
    }

    @androidx.annotation.j
    @o0
    public static h c1(@o0 o oVar) {
        return new h().t(oVar);
    }

    @androidx.annotation.j
    @o0
    public static h d1(@o0 Bitmap.CompressFormat compressFormat) {
        return new h().u(compressFormat);
    }

    @androidx.annotation.j
    @o0
    public static h e1(@g0(from = 0, to = 100) int i10) {
        return new h().v(i10);
    }

    @androidx.annotation.j
    @o0
    public static h f1(@v int i10) {
        return new h().w(i10);
    }

    @androidx.annotation.j
    @o0
    public static h h1(@q0 Drawable drawable) {
        return new h().x(drawable);
    }

    @androidx.annotation.j
    @o0
    public static h i1() {
        if (A2 == null) {
            A2 = new h().B().j();
        }
        return A2;
    }

    @androidx.annotation.j
    @o0
    public static h j1(@o0 com.bumptech.glide.load.b bVar) {
        return new h().C(bVar);
    }

    @androidx.annotation.j
    @o0
    public static h k1(@g0(from = 0) long j10) {
        return new h().D(j10);
    }

    @androidx.annotation.j
    @o0
    public static h l1() {
        if (F2 == null) {
            F2 = new h().r().j();
        }
        return F2;
    }

    @androidx.annotation.j
    @o0
    public static h m1() {
        if (E2 == null) {
            E2 = new h().s().j();
        }
        return E2;
    }

    @androidx.annotation.j
    @o0
    public static <T> h n1(@o0 com.bumptech.glide.load.h<T> hVar, @o0 T t10) {
        return new h().G0(hVar, t10);
    }

    @androidx.annotation.j
    @o0
    public static h o1(int i10) {
        return p1(i10, i10);
    }

    @androidx.annotation.j
    @o0
    public static h p1(int i10, int i11) {
        return new h().x0(i10, i11);
    }

    @androidx.annotation.j
    @o0
    public static h q1(@v int i10) {
        return new h().y0(i10);
    }

    @androidx.annotation.j
    @o0
    public static h r1(@q0 Drawable drawable) {
        return new h().z0(drawable);
    }

    @androidx.annotation.j
    @o0
    public static h s1(@o0 com.bumptech.glide.h hVar) {
        return new h().A0(hVar);
    }

    @androidx.annotation.j
    @o0
    public static h t1(@o0 com.bumptech.glide.load.f fVar) {
        return new h().H0(fVar);
    }

    @androidx.annotation.j
    @o0
    public static h u1(@x(from = 0.0d, to = 1.0d) float f10) {
        return new h().I0(f10);
    }

    @androidx.annotation.j
    @o0
    public static h v1(boolean z10) {
        if (z10) {
            if (f75998y2 == null) {
                f75998y2 = new h().J0(true).j();
            }
            return f75998y2;
        }
        if (f75999z2 == null) {
            f75999z2 = new h().J0(false).j();
        }
        return f75999z2;
    }

    @androidx.annotation.j
    @o0
    public static h w1(@g0(from = 0) int i10) {
        return new h().L0(i10);
    }
}