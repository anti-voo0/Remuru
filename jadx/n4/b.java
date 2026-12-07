package n4;

import coil3.l0;
import coil3.m0;
import coil3.request.g;
import coil3.request.p;
import coil3.util.j0;
import kotlin.Metadata;
import okio.s0;
import okio.v;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: FileUriKeyer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Ln4/b;", "Ln4/c;", "Lcoil3/l0;", "<init>", "()V", "data", "Lcoil3/request/p;", "options", "", "b", "(Lcoil3/l0;Lcoil3/request/p;)Ljava/lang/String;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b implements c<l0> {
    @Override // n4.c
    @m
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String a(@l l0 l0Var, @l p pVar) {
        String strD;
        if (!j0.n(l0Var) || !g.g(pVar) || (strD = m0.d(l0Var)) == null) {
            return null;
        }
        v vVarG = pVar.g();
        s0 s0VarH = s0.a.h(s0.f115928b, strD, false, 1, null);
        vVarG.getClass();
        Long lG = okio.internal.d.g(vVarG, s0VarH).g();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(l0Var);
        sb2.append(org.objectweb.asm.signature.b.f117578c);
        sb2.append(lG);
        return sb2.toString();
    }
}