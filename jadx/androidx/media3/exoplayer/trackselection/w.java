package androidx.media3.exoplayer.trackselection;

import androidx.annotation.q0;
import androidx.media3.common.q4;
import androidx.media3.common.util.h1;
import java.util.List;

/* JADX INFO: compiled from: FixedTrackSelection.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class w extends c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f54047k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @q0
    private final Object f54048l;

    public w(q4 q4Var, int i10) {
        this(q4Var, i10, 0);
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public int c() {
        return 0;
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public void r(long j10, long j11, long j12, List<? extends androidx.media3.exoplayer.source.chunk.n> list, androidx.media3.exoplayer.source.chunk.o[] oVarArr) {
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    @q0
    public Object t() {
        return this.f54048l;
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public int v() {
        return this.f54047k;
    }

    public w(q4 q4Var, int i10, int i11) {
        this(q4Var, i10, i11, 0, null);
    }

    public w(q4 q4Var, int i10, int i11, int i12, @q0 Object obj) {
        super(q4Var, new int[]{i10}, i11);
        this.f54047k = i12;
        this.f54048l = obj;
    }
}