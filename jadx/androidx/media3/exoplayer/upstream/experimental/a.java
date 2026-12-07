package androidx.media3.exoplayer.upstream.experimental;

import android.os.Handler;
import androidx.media3.common.util.h1;
import androidx.media3.datasource.o;
import androidx.media3.exoplayer.upstream.d;

/* JADX INFO: compiled from: BandwidthEstimator.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f54164a = Long.MIN_VALUE;

    void a(d.a aVar);

    long b();

    void c(Handler handler, d.a aVar);

    void d(o oVar);

    void e(o oVar);

    void f(o oVar, int i10);

    void g(long j10);

    void h(o oVar);
}