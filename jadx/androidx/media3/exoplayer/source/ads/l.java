package androidx.media3.exoplayer.source.ads;

import androidx.annotation.m1;
import androidx.media3.common.o4;
import androidx.media3.common.util.h1;
import androidx.media3.exoplayer.source.a0;
import com.google.common.base.j0;

/* JADX INFO: compiled from: SinglePeriodAdTimeline.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
@m1(otherwise = 3)
public final class l extends a0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final androidx.media3.common.b f53003f;

    public l(o4 o4Var, androidx.media3.common.b bVar) {
        super(o4Var);
        j0.g0(o4Var.p() == 1);
        j0.g0(o4Var.y() == 1);
        this.f53003f = bVar;
    }

    @Override // androidx.media3.exoplayer.source.a0, androidx.media3.common.o4
    public o4.b n(int i10, o4.b bVar, boolean z10) {
        this.f52912e.n(i10, bVar, z10);
        long j10 = bVar.f48502d;
        if (j10 == -9223372036854775807L) {
            j10 = this.f53003f.f47794d;
        }
        bVar.x(bVar.f48499a, bVar.f48500b, bVar.f48501c, j10, bVar.f48503e, this.f53003f, bVar.f48504f);
        return bVar;
    }
}