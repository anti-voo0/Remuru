package coil3.gif.internal;

import coil3.decode.j;
import coil3.decode.u;
import coil3.decode.v;
import coil3.gif.i;
import kotlin.Metadata;
import okio.m0;
import qd.l;

/* JADX INFO: compiled from: FrameDelayRewritingSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcoil3/decode/u;", "source", "", "enforceMinimumFrameDelay", "a", "(Lcoil3/decode/u;Z)Lcoil3/decode/u;", "coil-gif_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class b {
    @l
    public static final u a(@l u uVar, boolean z10) {
        return (z10 && i.c(j.f68918a, uVar.source())) ? v.c(m0.e(new a(uVar.source())), uVar.X(), null, 4, null) : uVar;
    }
}