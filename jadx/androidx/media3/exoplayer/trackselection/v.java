package androidx.media3.exoplayer.trackselection;

import androidx.annotation.q0;
import androidx.media3.common.m0;
import androidx.media3.common.o4;
import androidx.media3.common.q4;
import androidx.media3.common.util.h1;
import androidx.media3.exoplayer.source.s0;
import java.util.List;

/* JADX INFO: compiled from: ExoTrackSelection.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface v extends b0 {

    /* JADX INFO: compiled from: ExoTrackSelection.java */
    public static final class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final String f54043d = "ETSDefinition";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q4 f54044a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f54045b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f54046c;

        public a(q4 q4Var, int... iArr) {
            this(q4Var, iArr, 0);
        }

        public a(q4 q4Var, int[] iArr, int i10) {
            if (iArr.length == 0) {
                androidx.media3.common.util.c0.e("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
            }
            this.f54044a = q4Var;
            this.f54045b = iArr;
            this.f54046c = i10;
        }
    }

    /* JADX INFO: compiled from: ExoTrackSelection.java */
    public interface b {
        v[] a(a[] aVarArr, androidx.media3.exoplayer.upstream.d dVar, s0.b bVar, o4 o4Var);
    }

    default long a() {
        return -2147483647L;
    }

    boolean b(int i10, long j10);

    int c();

    void e();

    boolean f(int i10, long j10);

    default void g() {
    }

    default boolean j(long j10, androidx.media3.exoplayer.source.chunk.f fVar, List<? extends androidx.media3.exoplayer.source.chunk.n> list) {
        return false;
    }

    void k();

    int l(long j10, List<? extends androidx.media3.exoplayer.source.chunk.n> list);

    int m();

    m0 n();

    default void o() {
    }

    void r(long j10, long j11, long j12, List<? extends androidx.media3.exoplayer.source.chunk.n> list, androidx.media3.exoplayer.source.chunk.o[] oVarArr);

    void s(float f10);

    @q0
    Object t();

    default void u(boolean z10) {
    }

    int v();
}