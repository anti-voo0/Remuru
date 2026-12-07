package androidx.media3.exoplayer.source.chunk;

import android.net.Uri;
import androidx.annotation.q0;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.datasource.k1;
import androidx.media3.datasource.v;
import androidx.media3.exoplayer.source.c0;
import androidx.media3.exoplayer.upstream.Loader;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Chunk.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public abstract class f implements Loader.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f53056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f53057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f53058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m0 f53059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f53060e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    public final Object f53061f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f53062g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f53063h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final k1 f53064i;

    public f(androidx.media3.datasource.o oVar, v vVar, int i10, m0 m0Var, int i11, @q0 Object obj, long j10, long j11) {
        this.f53064i = new k1(oVar);
        vVar.getClass();
        this.f53057b = vVar;
        this.f53058c = i10;
        this.f53059d = m0Var;
        this.f53060e = i11;
        this.f53061f = obj;
        this.f53062g = j10;
        this.f53063h = j11;
        this.f53056a = c0.b();
    }

    public final long b() {
        return this.f53064i.u();
    }

    public final long d() {
        return this.f53063h - this.f53062g;
    }

    public final Map<String, List<String>> e() {
        return this.f53064i.w();
    }

    public final Uri f() {
        return this.f53064i.v();
    }
}