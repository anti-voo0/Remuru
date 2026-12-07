package androidx.media3.exoplayer.upstream;

import androidx.compose.runtime.l2;
import androidx.media3.common.util.h1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: compiled from: SlidingPercentile.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class t {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Comparator<b> f54433h = new r();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Comparator<b> f54434i = new s();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f54435j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f54436k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f54437l = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f54438m = 5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f54439a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f54443e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f54444f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f54445g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b[] f54441c = new b[5];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<b> f54440b = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f54442d = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SlidingPercentile.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f54446a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f54447b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f54448c;

        private b() {
        }
    }

    public t(int i10) {
        this.f54439a = i10;
    }

    public static /* synthetic */ int b(b bVar, b bVar2) {
        return bVar.f54446a - bVar2.f54446a;
    }

    private void d() {
        if (this.f54442d != 1) {
            Collections.sort(this.f54440b, f54433h);
            this.f54442d = 1;
        }
    }

    private void e() {
        if (this.f54442d != 0) {
            Collections.sort(this.f54440b, f54434i);
            this.f54442d = 0;
        }
    }

    public void c(int i10, float f10) {
        b bVar;
        d();
        int i11 = this.f54445g;
        if (i11 > 0) {
            b[] bVarArr = this.f54441c;
            int i12 = i11 - 1;
            this.f54445g = i12;
            bVar = bVarArr[i12];
        } else {
            bVar = new b();
        }
        int i13 = this.f54443e;
        this.f54443e = i13 + 1;
        bVar.f54446a = i13;
        bVar.f54447b = i10;
        bVar.f54448c = f10;
        this.f54440b.add(bVar);
        this.f54444f += i10;
        while (true) {
            int i14 = this.f54444f;
            int i15 = this.f54439a;
            if (i14 <= i15) {
                return;
            }
            int i16 = i14 - i15;
            b bVar2 = this.f54440b.get(0);
            int i17 = bVar2.f54447b;
            if (i17 <= i16) {
                this.f54444f -= i17;
                this.f54440b.remove(0);
                int i18 = this.f54445g;
                if (i18 < 5) {
                    b[] bVarArr2 = this.f54441c;
                    this.f54445g = i18 + 1;
                    bVarArr2[i18] = bVar2;
                }
            } else {
                bVar2.f54447b = i17 - i16;
                this.f54444f -= i16;
            }
        }
    }

    public float f(float f10) {
        e();
        float f11 = f10 * this.f54444f;
        int i10 = 0;
        for (int i11 = 0; i11 < this.f54440b.size(); i11++) {
            b bVar = this.f54440b.get(i11);
            i10 += bVar.f54447b;
            if (i10 >= f11) {
                return bVar.f54448c;
            }
        }
        if (this.f54440b.isEmpty()) {
            return Float.NaN;
        }
        return ((b) l2.a(this.f54440b, 1)).f54448c;
    }

    public void g() {
        this.f54440b.clear();
        this.f54442d = -1;
        this.f54443e = 0;
        this.f54444f = 0;
    }
}