package com.google.android.material.carousel;

import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: KeylineState.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f78485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f78486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<c> f78487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f78488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f78489e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f78490f;

    /* JADX INFO: compiled from: KeylineState.java */
    public static final class b {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final int f78491j = -1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final float f78492k = Float.MIN_VALUE;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f78493a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f78494b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f78496d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private c f78497e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<c> f78495c = new ArrayList();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f78498f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f78499g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f78500h = 0.0f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f78501i = -1;

        public b(float f10, int i10) {
            this.f78493a = f10;
            this.f78494b = i10;
        }

        private static float j(float f10, float f11, int i10, int i11) {
            return (i11 * f11) + (f10 - (i10 * f11));
        }

        @o0
        @y5.a
        public b a(float f10, @x(from = 0.0d, to = 1.0d) float f11, float f12) {
            d(f10, f11, f12, false, true);
            return this;
        }

        @o0
        @y5.a
        public b b(float f10, @x(from = 0.0d, to = 1.0d) float f11, float f12) {
            d(f10, f11, f12, false, false);
            return this;
        }

        @o0
        @y5.a
        public b c(float f10, @x(from = 0.0d, to = 1.0d) float f11, float f12, boolean z10) {
            d(f10, f11, f12, z10, false);
            return this;
        }

        @o0
        @y5.a
        public b d(float f10, @x(from = 0.0d, to = 1.0d) float f11, float f12, boolean z10, boolean z11) {
            float fAbs;
            float f13 = f12 / 2.0f;
            float f14 = f10 - f13;
            float f15 = f13 + f10;
            int i10 = this.f78494b;
            if (f15 > i10) {
                fAbs = Math.abs(f15 - Math.max(f15 - f12, i10));
            } else {
                fAbs = 0.0f;
                if (f14 < 0.0f) {
                    fAbs = Math.abs(f14 - Math.min(f14 + f12, 0.0f));
                }
            }
            e(f10, f11, f12, z10, z11, fAbs);
            return this;
        }

        @o0
        @y5.a
        public b e(float f10, @x(from = 0.0d, to = 1.0d) float f11, float f12, boolean z10, boolean z11, float f13) {
            f(f10, f11, f12, z10, z11, f13, 0.0f, 0.0f);
            return this;
        }

        @o0
        @y5.a
        public b f(float f10, @x(from = 0.0d, to = 1.0d) float f11, float f12, boolean z10, boolean z11, float f13, float f14, float f15) {
            if (f12 <= 0.0f) {
                return this;
            }
            if (z11) {
                if (z10) {
                    throw new IllegalArgumentException("Anchor keylines cannot be focal.");
                }
                int i10 = this.f78501i;
                if (i10 != -1 && i10 != 0) {
                    throw new IllegalArgumentException("Anchor keylines must be either the first or last keyline.");
                }
                this.f78501i = this.f78495c.size();
            }
            c cVar = new c(Float.MIN_VALUE, f10, f11, f12, z11, f13, f14, f15);
            if (z10) {
                if (this.f78496d == null) {
                    this.f78496d = cVar;
                    this.f78498f = this.f78495c.size();
                }
                if (this.f78499g != -1 && this.f78495c.size() - this.f78499g > 1) {
                    throw new IllegalArgumentException("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
                }
                if (f12 != this.f78496d.f78505d) {
                    throw new IllegalArgumentException("Keylines that are marked as focal must all have the same masked item size.");
                }
                this.f78497e = cVar;
                this.f78499g = this.f78495c.size();
            } else {
                if (this.f78496d == null && f12 < this.f78500h) {
                    throw new IllegalArgumentException("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
                }
                if (this.f78497e != null && f12 > this.f78500h) {
                    throw new IllegalArgumentException("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
                }
            }
            this.f78500h = f12;
            this.f78495c.add(cVar);
            return this;
        }

        @o0
        @y5.a
        public b g(float f10, @x(from = 0.0d, to = 1.0d) float f11, float f12, int i10) {
            h(f10, f11, f12, i10, false);
            return this;
        }

        @o0
        @y5.a
        public b h(float f10, @x(from = 0.0d, to = 1.0d) float f11, float f12, int i10, boolean z10) {
            if (i10 > 0 && f12 > 0.0f) {
                int i11 = 0;
                while (i11 < i10) {
                    float f13 = f11;
                    float f14 = f12;
                    boolean z11 = z10;
                    d((i11 * f12) + f10, f13, f14, z11, false);
                    i11++;
                    f11 = f13;
                    f12 = f14;
                    z10 = z11;
                }
            }
            return this;
        }

        @o0
        public k i() {
            if (this.f78496d == null) {
                throw new IllegalStateException("There must be a keyline marked as focal.");
            }
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < this.f78495c.size(); i10++) {
                c cVar = this.f78495c.get(i10);
                arrayList.add(new c(j(this.f78496d.f78503b, this.f78493a, this.f78498f, i10), cVar.f78503b, cVar.f78504c, cVar.f78505d, cVar.f78506e, cVar.f78507f, cVar.f78508g, cVar.f78509h));
            }
            return new k(this.f78493a, arrayList, this.f78498f, this.f78499g, this.f78494b);
        }
    }

    /* JADX INFO: compiled from: KeylineState.java */
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final float f78502a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final float f78503b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final float f78504c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final float f78505d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f78506e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final float f78507f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final float f78508g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final float f78509h;

        c(float f10, float f11, float f12, float f13) {
            this(f10, f11, f12, f13, false, 0.0f, 0.0f, 0.0f);
        }

        static c a(c cVar, c cVar2, @x(from = 0.0d, to = 1.0d) float f10) {
            return new c(com.google.android.material.animation.c.a(cVar.f78502a, cVar2.f78502a, f10), com.google.android.material.animation.c.a(cVar.f78503b, cVar2.f78503b, f10), com.google.android.material.animation.c.a(cVar.f78504c, cVar2.f78504c, f10), com.google.android.material.animation.c.a(cVar.f78505d, cVar2.f78505d, f10));
        }

        c(float f10, float f11, float f12, float f13, boolean z10, float f14, float f15, float f16) {
            this.f78502a = f10;
            this.f78503b = f11;
            this.f78504c = f12;
            this.f78505d = f13;
            this.f78506e = z10;
            this.f78507f = f14;
            this.f78508g = f15;
            this.f78509h = f16;
        }
    }

    static k o(k kVar, k kVar2, float f10) {
        if (kVar.f78485a != kVar2.f78485a) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same item size.");
        }
        List<c> list = kVar.f78487c;
        List<c> list2 = kVar2.f78487c;
        if (list.size() != list2.size()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same number of keylines.");
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < kVar.f78487c.size(); i10++) {
            arrayList.add(c.a(list.get(i10), list2.get(i10), f10));
        }
        return new k(kVar.f78485a, arrayList, com.google.android.material.animation.c.c(kVar.f78488d, kVar2.f78488d, f10), com.google.android.material.animation.c.c(kVar.f78489e, kVar2.f78489e, f10), kVar.f78490f);
    }

    static k p(k kVar, int i10) {
        b bVar = new b(kVar.f78485a, i10);
        float f10 = (i10 - kVar.k().f78503b) - (kVar.k().f78505d / 2.0f);
        int size = kVar.f78487c.size() - 1;
        while (size >= 0) {
            c cVar = kVar.f78487c.get(size);
            float f11 = cVar.f78505d;
            bVar.d((f11 / 2.0f) + f10, cVar.f78504c, f11, size >= kVar.f78488d && size <= kVar.f78489e, cVar.f78506e);
            f10 += cVar.f78505d;
            size--;
        }
        return bVar.i();
    }

    int a() {
        return this.f78490f;
    }

    c b() {
        return this.f78487c.get(this.f78488d);
    }

    int c() {
        return this.f78488d;
    }

    c d() {
        return this.f78487c.get(0);
    }

    @q0
    c e() {
        for (int i10 = 0; i10 < this.f78487c.size(); i10++) {
            c cVar = this.f78487c.get(i10);
            if (!cVar.f78506e) {
                return cVar;
            }
        }
        return null;
    }

    List<c> f() {
        return this.f78487c.subList(this.f78488d, this.f78489e + 1);
    }

    float g() {
        return this.f78485a;
    }

    List<c> h() {
        return this.f78487c;
    }

    c i() {
        return this.f78487c.get(this.f78489e);
    }

    int j() {
        return this.f78489e;
    }

    c k() {
        return (c) androidx.appcompat.view.menu.d.a(this.f78487c, 1);
    }

    @q0
    c l() {
        for (int size = this.f78487c.size() - 1; size >= 0; size--) {
            c cVar = this.f78487c.get(size);
            if (!cVar.f78506e) {
                return cVar;
            }
        }
        return null;
    }

    int m() {
        Iterator<c> it = this.f78487c.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (it.next().f78506e) {
                i10++;
            }
        }
        return this.f78487c.size() - i10;
    }

    int n() {
        return this.f78486b;
    }

    private k(float f10, List<c> list, int i10, int i11, int i12) {
        this.f78485a = f10;
        this.f78487c = Collections.unmodifiableList(list);
        this.f78488d = i10;
        this.f78489e = i11;
        while (i10 <= i11) {
            if (list.get(i10).f78507f == 0.0f) {
                this.f78486b++;
            }
            i10++;
        }
        this.f78490f = i12;
    }
}