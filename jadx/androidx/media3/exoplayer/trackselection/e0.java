package androidx.media3.exoplayer.trackselection;

import android.content.Context;
import androidx.annotation.q0;
import androidx.media3.common.o4;
import androidx.media3.common.t4;
import androidx.media3.common.util.h1;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.h5;
import androidx.media3.exoplayer.i5;
import androidx.media3.exoplayer.source.f2;
import androidx.media3.exoplayer.source.s0;
import com.google.common.base.j0;

/* JADX INFO: compiled from: TrackSelector.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public abstract class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private b f53926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    private androidx.media3.exoplayer.upstream.d f53927b;

    /* JADX INFO: compiled from: TrackSelector.java */
    public interface a {
        e0 a(Context context);
    }

    /* JADX INFO: compiled from: TrackSelector.java */
    public interface b {
        default void a(h5 h5Var) {
        }

        void b();
    }

    protected final androidx.media3.exoplayer.upstream.d b() {
        androidx.media3.exoplayer.upstream.d dVar = this.f53927b;
        dVar.getClass();
        return dVar;
    }

    public t4 c() {
        return t4.J;
    }

    @q0
    public i5.f d() {
        return null;
    }

    @androidx.annotation.i
    public void e(b bVar, androidx.media3.exoplayer.upstream.d dVar) {
        j0.g0(this.f53926a == null);
        this.f53926a = bVar;
        this.f53927b = dVar;
    }

    protected final void f() {
        b bVar = this.f53926a;
        if (bVar != null) {
            bVar.b();
        }
    }

    protected final void g(h5 h5Var) {
        b bVar = this.f53926a;
        if (bVar != null) {
            bVar.a(h5Var);
        }
    }

    public boolean h() {
        return this instanceof o;
    }

    public abstract void i(@q0 Object obj);

    @androidx.annotation.i
    public void j() {
        this.f53926a = null;
        this.f53927b = null;
    }

    public abstract f0 k(i5[] i5VarArr, f2 f2Var, s0.b bVar, o4 o4Var) throws ExoPlaybackException;

    public void l(androidx.media3.common.h hVar) {
    }

    public void m(t4 t4Var) {
    }
}