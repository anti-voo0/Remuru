package androidx.media3.exoplayer;

import android.content.Context;
import androidx.media3.exoplayer.j5;
import java.util.Arrays;

/* JADX INFO: compiled from: DefaultRendererCapabilitiesList.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class j implements j5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h5[] f52090a;

    @Override // androidx.media3.exoplayer.j5
    public i5[] a() {
        i5[] i5VarArr = new i5[this.f52090a.length];
        int i10 = 0;
        while (true) {
            h5[] h5VarArr = this.f52090a;
            if (i10 >= h5VarArr.length) {
                return i5VarArr;
            }
            i5VarArr[i10] = h5VarArr[i10].P();
            i10++;
        }
    }

    @Override // androidx.media3.exoplayer.j5
    public void release() {
        for (h5 h5Var : this.f52090a) {
            h5Var.release();
        }
    }

    @Override // androidx.media3.exoplayer.j5
    public int size() {
        return this.f52090a.length;
    }

    /* JADX INFO: compiled from: DefaultRendererCapabilitiesList.java */
    public static final class b implements j5.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m5 f52091a;

        /* JADX INFO: compiled from: DefaultRendererCapabilitiesList.java */
        class a implements androidx.media3.exoplayer.video.r0 {
            a() {
            }
        }

        /* JADX INFO: renamed from: androidx.media3.exoplayer.j$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DefaultRendererCapabilitiesList.java */
        class C0442b implements androidx.media3.exoplayer.audio.f0 {
            C0442b() {
            }
        }

        public b(Context context) {
            this.f52091a = new m(context);
        }

        public static /* synthetic */ void b(androidx.media3.common.g1 g1Var) {
        }

        public static /* synthetic */ void c(androidx.media3.common.text.e eVar) {
        }

        private static /* synthetic */ void e(androidx.media3.common.text.e eVar) {
        }

        private static /* synthetic */ void f(androidx.media3.common.g1 g1Var) {
        }

        @Override // androidx.media3.exoplayer.j5.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public j a() {
            return new j(this.f52091a.b(androidx.media3.common.util.r1.L(), new a(), new C0442b(), new k(), new l()));
        }

        public b(m5 m5Var) {
            this.f52091a = m5Var;
        }
    }

    private j(h5[] h5VarArr) {
        this.f52090a = (h5[]) Arrays.copyOf(h5VarArr, h5VarArr.length);
        for (int i10 = 0; i10 < h5VarArr.length; i10++) {
            this.f52090a[i10].E(i10, androidx.media3.exoplayer.analytics.j4.f50578c, androidx.media3.common.util.k.f48919a);
        }
    }
}