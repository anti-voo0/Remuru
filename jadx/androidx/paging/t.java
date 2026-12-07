package androidx.paging;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CombinedLoadStates.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0019\u001a\u00020\u00172\u001e\u0010\u0018\u001a\u001a\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00170\u0015H\u0000¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b \u0010#R\u0017\u0010'\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\"\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010)\u001a\u00020\f8\u0007¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b(\u0010&¨\u0006*"}, d2 = {"Landroidx/paging/t;", "", "Landroidx/paging/o1;", "refresh", "prepend", "append", "Landroidx/paging/q1;", "source", "mediator", "<init>", "(Landroidx/paging/o1;Landroidx/paging/o1;Landroidx/paging/o1;Landroidx/paging/q1;Landroidx/paging/q1;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lkotlin/Function3;", "Landroidx/paging/r1;", "", "op", "a", "(Lkotlin/jvm/functions/Function3;)V", "Landroidx/paging/o1;", "e", "()Landroidx/paging/o1;", "b", "d", "c", "Landroidx/paging/q1;", "f", "()Landroidx/paging/q1;", "Z", "h", "()Z", "isIdle", "g", "hasError", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCombinedLoadStates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CombinedLoadStates.kt\nandroidx/paging/CombinedLoadStates\n+ 2 LoadStates.kt\nandroidx/paging/LoadStates\n*L\n1#1,150:1\n35#2,4:151\n35#2,4:155\n*S KotlinDebug\n*F\n+ 1 CombinedLoadStates.kt\nandroidx/paging/CombinedLoadStates\n*L\n108#1:151,4\n109#1:155,4\n*E\n"})
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final o1 f60752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final o1 f60753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final o1 f60754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final q1 f60755d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final q1 f60756e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f60757f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f60758g;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public t(@qd.l o1 refresh, @qd.l o1 prepend, @qd.l o1 append, @qd.l q1 source, @qd.m q1 q1Var) {
        boolean z10;
        Intrinsics.p(refresh, "refresh");
        Intrinsics.p(prepend, "prepend");
        Intrinsics.p(append, "append");
        Intrinsics.p(source, "source");
        this.f60752a = refresh;
        this.f60753b = prepend;
        this.f60754c = append;
        this.f60755d = source;
        this.f60756e = q1Var;
        boolean z11 = false;
        if (source.m()) {
            if (q1Var != null ? q1Var.m() : true) {
                z10 = true;
            }
        } else {
            z10 = false;
        }
        this.f60757f = z10;
        if (source.l()) {
            z11 = true;
        } else {
            if (q1Var != null ? q1Var.l() : false) {
            }
        }
        this.f60758g = z11;
    }

    public final void a(@qd.l Function3<? super r1, ? super Boolean, ? super o1, Unit> op) {
        Intrinsics.p(op, "op");
        q1 q1Var = this.f60755d;
        r1 r1Var = r1.REFRESH;
        o1 o1VarK = q1Var.k();
        Boolean bool = Boolean.FALSE;
        op.r(r1Var, bool, o1VarK);
        r1 r1Var2 = r1.PREPEND;
        op.r(r1Var2, bool, q1Var.j());
        r1 r1Var3 = r1.APPEND;
        op.r(r1Var3, bool, q1Var.i());
        q1 q1Var2 = this.f60756e;
        if (q1Var2 != null) {
            o1 o1VarK2 = q1Var2.k();
            Boolean bool2 = Boolean.TRUE;
            op.r(r1Var, bool2, o1VarK2);
            op.r(r1Var2, bool2, q1Var2.j());
            op.r(r1Var3, bool2, q1Var2.i());
        }
    }

    @qd.l
    public final o1 b() {
        return this.f60754c;
    }

    @qd.m
    public final q1 c() {
        return this.f60756e;
    }

    @qd.l
    public final o1 d() {
        return this.f60753b;
    }

    @qd.l
    public final o1 e() {
        return this.f60752a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t.class != obj.getClass()) {
            return false;
        }
        t tVar = (t) obj;
        return Intrinsics.g(this.f60752a, tVar.f60752a) && Intrinsics.g(this.f60753b, tVar.f60753b) && Intrinsics.g(this.f60754c, tVar.f60754c) && Intrinsics.g(this.f60755d, tVar.f60755d) && Intrinsics.g(this.f60756e, tVar.f60756e);
    }

    @qd.l
    public final q1 f() {
        return this.f60755d;
    }

    @JvmName(name = "hasError")
    public final boolean g() {
        return this.f60758g;
    }

    public final boolean h() {
        return this.f60757f;
    }

    public int hashCode() {
        int iHashCode = (this.f60755d.hashCode() + ((this.f60754c.hashCode() + ((this.f60753b.hashCode() + (this.f60752a.hashCode() * 31)) * 31)) * 31)) * 31;
        q1 q1Var = this.f60756e;
        return iHashCode + (q1Var != null ? q1Var.hashCode() : 0);
    }

    @qd.l
    public String toString() {
        return "CombinedLoadStates(refresh=" + this.f60752a + ", prepend=" + this.f60753b + ", append=" + this.f60754c + ", source=" + this.f60755d + ", mediator=" + this.f60756e + ')';
    }

    public /* synthetic */ t(o1 o1Var, o1 o1Var2, o1 o1Var3, q1 q1Var, q1 q1Var2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(o1Var, o1Var2, o1Var3, q1Var, (i10 & 16) != 0 ? null : q1Var2);
    }
}