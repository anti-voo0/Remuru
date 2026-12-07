package androidx.media3.common.audio;

import android.util.Pair;
import androidx.media3.common.audio.a0;
import androidx.media3.common.audio.x;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import com.google.common.base.j0;
import com.google.common.collect.e9;
import com.google.common.collect.jb;
import java.util.Map;

/* JADX INFO: compiled from: DefaultGainProvider.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class x implements a0.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f47768c = new t();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f47769d = new u();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f47770e = new v();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f47771f = new w();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f47772g = -3.4028235E38f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final jb<Long, com.google.common.base.t<Pair<Long, Integer>, Float>> f47773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f47774b;

    /* JADX INFO: compiled from: DefaultGainProvider.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final jb<Long, com.google.common.base.t<Pair<Long, Integer>, Float>> f47775a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f47776b;

        public b(float f10) {
            jb<Long, com.google.common.base.t<Pair<Long, Integer>, Float>> jbVarP = jb.p();
            this.f47775a = jbVarP;
            this.f47776b = f10;
            jbVarP.k(e9.a(), new y());
        }

        public static /* synthetic */ Float a(long j10, c cVar, long j11, Pair pair) {
            int iIntValue = ((Integer) pair.second).intValue();
            return Float.valueOf(cVar.a(((Long) pair.first).longValue() - r1.R(j10, iIntValue), r1.R(j11, iIntValue)));
        }

        @y5.a
        public b c(@androidx.annotation.g0(from = 0) final long j10, @androidx.annotation.g0(from = 1) final long j11, final c cVar) {
            j0.d(j10 >= 0);
            j0.d(j11 > 1);
            this.f47775a.k(e9.g(Long.valueOf(j10), Long.valueOf(j10 + j11)), new com.google.common.base.t() { // from class: androidx.media3.common.audio.z
                @Override // com.google.common.base.t
                public final Object apply(Object obj) {
                    return x.b.a(j10, cVar, j11, (Pair) obj);
                }
            });
            return this;
        }

        public x d() {
            return new x(this.f47775a, this.f47776b);
        }
    }

    /* JADX INFO: compiled from: DefaultGainProvider.java */
    public interface c {
        float a(@androidx.annotation.g0(from = 0) long j10, @androidx.annotation.g0(from = 1) long j11);
    }

    public static /* synthetic */ float c(long j10, long j11) {
        return (float) Math.cos((j10 * 1.5707963267948966d) / j11);
    }

    public static /* synthetic */ float d(long j10, long j11) {
        return (float) Math.sin((j10 * 1.5707963267948966d) / j11);
    }

    public static /* synthetic */ float e(long j10, long j11) {
        return (j11 - j10) / j11;
    }

    public static /* synthetic */ float f(long j10, long j11) {
        return j10 / j11;
    }

    @Override // androidx.media3.common.audio.a0.a
    public float a(@androidx.annotation.g0(from = 0) long j10, @androidx.annotation.g0(from = 1) int i10) {
        j0.g0(i10 > 0);
        j0.d(j10 >= 0);
        Map.Entry<e9<K>, com.google.common.base.t<Pair<Long, Integer>, Float>> entryF = this.f47773a.f(Long.valueOf(r1.k2(j10, i10)));
        com.google.common.base.t<Pair<Long, Integer>, Float> value = entryF == 0 ? null : entryF.getValue();
        value.getClass();
        float fFloatValue = value.apply(Pair.create(Long.valueOf(j10), Integer.valueOf(i10))).floatValue();
        return fFloatValue == -3.4028235E38f ? this.f47774b : fFloatValue;
    }

    @Override // androidx.media3.common.audio.a0.a
    public long b(@androidx.annotation.g0(from = 0) long j10, @androidx.annotation.g0(from = 1) int i10) {
        j0.g0(i10 > 0);
        j0.d(j10 >= 0);
        Map.Entry<e9<K>, com.google.common.base.t<Pair<Long, Integer>, Float>> entryF = this.f47773a.f(Long.valueOf(r1.k2(j10, i10)));
        entryF.getClass();
        float fFloatValue = entryF.getValue().apply(Pair.create(Long.valueOf(j10), Integer.valueOf(i10))).floatValue();
        if (fFloatValue == 1.0f) {
            return j10 + 1;
        }
        if (this.f47774b != 1.0f || fFloatValue != -3.4028235E38f) {
            return androidx.media3.common.z.f49203b;
        }
        if (((e9) entryF.getKey()).r()) {
            return r1.R(((Long) ((e9) entryF.getKey()).K()).longValue(), i10);
        }
        return Long.MIN_VALUE;
    }

    private x(jb<Long, com.google.common.base.t<Pair<Long, Integer>, Float>> jbVar, float f10) {
        jb<Long, com.google.common.base.t<Pair<Long, Integer>, Float>> jbVarP = jb.p();
        this.f47773a = jbVarP;
        jbVarP.h(jbVar);
        this.f47774b = f10;
    }
}