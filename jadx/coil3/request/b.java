package coil3.request;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.m2;

/* JADX INFO: compiled from: RequestDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0081@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0016"}, d2 = {"Lcoil3/request/b;", "Lcoil3/request/q;", "Lkotlinx/coroutines/m2;", "job", "f", "(Lkotlinx/coroutines/m2;)Lkotlinx/coroutines/m2;", "", "g", "(Lkotlinx/coroutines/m2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lkotlinx/coroutines/m2;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
public final class b implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final m2 f69402a;

    private /* synthetic */ b(m2 m2Var) {
        this.f69402a = m2Var;
    }

    public static final /* synthetic */ b e(m2 m2Var) {
        return new b(m2Var);
    }

    @qd.l
    public static m2 f(@qd.l m2 m2Var) {
        return m2Var;
    }

    public static void g(m2 m2Var) {
        m2.a.b(m2Var, null, 1, null);
    }

    public static boolean h(m2 m2Var, Object obj) {
        return (obj instanceof b) && Intrinsics.g(m2Var, ((b) obj).f69402a);
    }

    public static final boolean i(m2 m2Var, m2 m2Var2) {
        return Intrinsics.g(m2Var, m2Var2);
    }

    public static int j(m2 m2Var) {
        return m2Var.hashCode();
    }

    public static String k(m2 m2Var) {
        return "BaseRequestDelegate(job=" + m2Var + ')';
    }

    @Override // coil3.request.q
    public void dispose() {
        g(this.f69402a);
    }

    public boolean equals(Object obj) {
        return h(this.f69402a, obj);
    }

    public int hashCode() {
        return this.f69402a.hashCode();
    }

    public final /* synthetic */ m2 l() {
        return this.f69402a;
    }

    public String toString() {
        return k(this.f69402a);
    }
}