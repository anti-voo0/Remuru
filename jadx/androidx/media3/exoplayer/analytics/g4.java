package androidx.media3.exoplayer.analytics;

import androidx.media3.common.o4;
import androidx.media3.exoplayer.analytics.b;
import androidx.media3.exoplayer.source.s0;

/* JADX INFO: compiled from: PlaybackSessionManager.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public interface g4 {

    /* JADX INFO: compiled from: PlaybackSessionManager.java */
    public interface a {
        void B0(b.C0437b c0437b, String str);

        void D0(b.C0437b c0437b, String str);

        void G(b.C0437b c0437b, String str, boolean z10);

        void a(b.C0437b c0437b, String str, String str2);
    }

    void a(b.C0437b c0437b);

    void b(a aVar);

    void c(b.C0437b c0437b, int i10);

    @androidx.annotation.q0
    String d();

    String e(o4 o4Var, s0.b bVar);

    boolean f(b.C0437b c0437b, String str);

    void g(b.C0437b c0437b);

    void h(b.C0437b c0437b);
}