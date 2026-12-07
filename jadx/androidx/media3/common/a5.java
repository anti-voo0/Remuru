package androidx.media3.common;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: VideoGraph.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public interface a5 {

    /* JADX INFO: compiled from: VideoGraph.java */
    public interface a {
        a5 a(Context context, a0 a0Var, d0 d0Var, b bVar, Executor executor, long j10, boolean z10);

        boolean b();
    }

    /* JADX INFO: compiled from: VideoGraph.java */
    public interface b {
        default void d(VideoFrameProcessingException videoFrameProcessingException) {
        }

        default void e(float f10) {
        }

        default void f(long j10, boolean z10) {
        }

        default void g(int i10, int i11) {
        }

        default void i(long j10) {
        }
    }

    void b() throws VideoFrameProcessingException;

    boolean c(int i10);

    void d(int i10, Runnable runnable);

    void e();

    void f(@androidx.annotation.q0 k4 k4Var);

    void flush();

    Surface g(int i10);

    void h(long j10);

    void i(int i10, i1 i1Var);

    void j(y4 y4Var);

    void k(int i10);

    void l(int i10, int i11, m0 m0Var, List<f0> list, long j10);

    boolean m(int i10, Bitmap bitmap, androidx.media3.common.util.e1 e1Var);

    void n(List<f0> list);

    boolean o();

    int p(int i10);

    void q(@androidx.annotation.g0(from = 0) int i10) throws VideoFrameProcessingException;

    boolean r(int i10, int i11, long j10);

    void release();
}