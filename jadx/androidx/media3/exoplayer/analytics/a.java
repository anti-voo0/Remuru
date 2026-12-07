package androidx.media3.exoplayer.analytics;

import android.os.Looper;
import androidx.media3.common.m1;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.source.s0;
import androidx.media3.exoplayer.upstream.d;
import java.util.List;

/* JADX INFO: compiled from: AnalyticsCollector.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public interface a extends m1.g, androidx.media3.exoplayer.source.a1, d.a, androidx.media3.exoplayer.drm.q {
    void A(androidx.media3.common.m0 m0Var, @androidx.annotation.q0 androidx.media3.exoplayer.f fVar);

    void B(androidx.media3.exoplayer.e eVar);

    void C(int i10, long j10, long j11);

    void E(List<s0.b> list, @androidx.annotation.q0 s0.b bVar);

    void O(b bVar);

    void T(b bVar);

    void W(androidx.media3.common.m1 m1Var, Looper looper);

    void c(AudioSink.a aVar);

    void c0();

    void d(AudioSink.a aVar);

    void f(Exception exc);

    void g(String str);

    void h(String str);

    void i(String str, long j10, long j11);

    void j(androidx.media3.exoplayer.e eVar);

    void j0(int i10);

    void k(androidx.media3.exoplayer.e eVar);

    void l(androidx.media3.common.m0 m0Var, @androidx.annotation.q0 androidx.media3.exoplayer.f fVar);

    void m(androidx.media3.exoplayer.e eVar);

    void n(int i10, long j10);

    void o(Exception exc);

    void p(long j10, int i10);

    void q(String str, long j10, long j11);

    void release();

    void t(long j10);

    void u(Exception exc);

    void u0(int i10, int i11, boolean z10);

    void w(Object obj, long j10);
}