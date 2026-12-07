package n4;

import coil3.l0;
import coil3.request.p;
import coil3.util.k0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: AndroidResourceUriKeyer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Ln4/a;", "Ln4/c;", "Lcoil3/l0;", "<init>", "()V", "data", "Lcoil3/request/p;", "options", "", "b", "(Lcoil3/l0;Lcoil3/request/p;)Ljava/lang/String;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a implements c<l0> {
    @Override // n4.c
    @m
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String a(@l l0 l0Var, @l p pVar) {
        if (!Intrinsics.g(l0Var.e(), "android.resource")) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(l0Var);
        sb2.append(':');
        sb2.append(k0.e(pVar.c().getResources().getConfiguration()));
        return sb2.toString();
    }
}