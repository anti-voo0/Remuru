package androidx.media3.exoplayer.upstream;

import androidx.annotation.q0;
import androidx.media3.common.util.h1;

/* JADX INFO: compiled from: Allocator.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface b {

    /* JADX INFO: compiled from: Allocator.java */
    public interface a {
        androidx.media3.exoplayer.upstream.a a();

        @q0
        a next();
    }

    int a();

    void b(a aVar);

    androidx.media3.exoplayer.upstream.a c();

    void d(androidx.media3.exoplayer.upstream.a aVar);

    int f();

    void trim();
}