package androidx.paging;

import androidx.annotation.c1;
import androidx.paging.o1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoadStates.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u0000 /2\u00020\u0001:\u0001$B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\f\u001a\u00020\n2\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\bH\u0087\bø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J.\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010%\u001a\u0004\b'\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010%\u001a\u0004\b(\u0010\u0015R\u0017\u0010,\u001a\u00020!8\u0007¢\u0006\f\n\u0004\b\u0017\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010.\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\u0018\u0010)\u001a\u0004\b-\u0010+\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00060"}, d2 = {"Landroidx/paging/q1;", "", "Landroidx/paging/o1;", "refresh", "prepend", "append", "<init>", "(Landroidx/paging/o1;Landroidx/paging/o1;Landroidx/paging/o1;)V", "Lkotlin/Function2;", "Landroidx/paging/r1;", "", "op", "g", "(Lkotlin/jvm/functions/Function2;)V", "loadType", "newState", "n", "(Landroidx/paging/r1;Landroidx/paging/o1;)Landroidx/paging/q1;", "h", "(Landroidx/paging/r1;)Landroidx/paging/o1;", "b", "()Landroidx/paging/o1;", "c", "d", "e", "(Landroidx/paging/o1;Landroidx/paging/o1;Landroidx/paging/o1;)Landroidx/paging/q1;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroidx/paging/o1;", "k", "j", "i", "Z", "l", "()Z", "hasError", "m", "isIdle", "f", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class q1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    public static final a f60588f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final q1 f60589g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final o1 f60590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final o1 f60591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final o1 f60592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f60593d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f60594e;

    /* JADX INFO: compiled from: LoadStates.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/paging/q1$a;", "", "<init>", "()V", "Landroidx/paging/q1;", "IDLE", "Landroidx/paging/q1;", "a", "()Landroidx/paging/q1;", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final q1 a() {
            return q1.f60589g;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: LoadStates.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f60595a;

        static {
            int[] iArr = new int[r1.values().length];
            try {
                iArr[r1.APPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[r1.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[r1.REFRESH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f60595a = iArr;
        }
    }

    static {
        o1.c.a aVar = o1.c.f60530b;
        aVar.getClass();
        o1.c cVar = o1.c.f60532d;
        aVar.getClass();
        o1.c cVar2 = o1.c.f60532d;
        aVar.getClass();
        f60589g = new q1(cVar, cVar2, o1.c.f60532d);
    }

    public q1(@qd.l o1 refresh, @qd.l o1 prepend, @qd.l o1 append) {
        Intrinsics.p(refresh, "refresh");
        Intrinsics.p(prepend, "prepend");
        Intrinsics.p(append, "append");
        this.f60590a = refresh;
        this.f60591b = prepend;
        this.f60592c = append;
        this.f60593d = (refresh instanceof o1.a) || (append instanceof o1.a) || (prepend instanceof o1.a);
        this.f60594e = (refresh instanceof o1.c) && (append instanceof o1.c) && (prepend instanceof o1.c);
    }

    public static /* synthetic */ q1 f(q1 q1Var, o1 o1Var, o1 o1Var2, o1 o1Var3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            o1Var = q1Var.f60590a;
        }
        if ((i10 & 2) != 0) {
            o1Var2 = q1Var.f60591b;
        }
        if ((i10 & 4) != 0) {
            o1Var3 = q1Var.f60592c;
        }
        return q1Var.e(o1Var, o1Var2, o1Var3);
    }

    @qd.l
    public final o1 b() {
        return this.f60590a;
    }

    @qd.l
    public final o1 c() {
        return this.f60591b;
    }

    @qd.l
    public final o1 d() {
        return this.f60592c;
    }

    @qd.l
    public final q1 e(@qd.l o1 refresh, @qd.l o1 prepend, @qd.l o1 append) {
        Intrinsics.p(refresh, "refresh");
        Intrinsics.p(prepend, "prepend");
        Intrinsics.p(append, "append");
        return new q1(refresh, prepend, append);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q1)) {
            return false;
        }
        q1 q1Var = (q1) obj;
        return Intrinsics.g(this.f60590a, q1Var.f60590a) && Intrinsics.g(this.f60591b, q1Var.f60591b) && Intrinsics.g(this.f60592c, q1Var.f60592c);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final void g(@qd.l Function2<? super r1, ? super o1, Unit> op) {
        Intrinsics.p(op, "op");
        op.invoke(r1.REFRESH, this.f60590a);
        op.invoke(r1.PREPEND, this.f60591b);
        op.invoke(r1.APPEND, this.f60592c);
    }

    @qd.l
    public final o1 h(@qd.l r1 loadType) {
        Intrinsics.p(loadType, "loadType");
        int i10 = b.f60595a[loadType.ordinal()];
        if (i10 == 1) {
            return this.f60592c;
        }
        if (i10 == 2) {
            return this.f60591b;
        }
        if (i10 == 3) {
            return this.f60590a;
        }
        throw new NoWhenBranchMatchedException();
    }

    public int hashCode() {
        return this.f60592c.hashCode() + ((this.f60591b.hashCode() + (this.f60590a.hashCode() * 31)) * 31);
    }

    @qd.l
    public final o1 i() {
        return this.f60592c;
    }

    @qd.l
    public final o1 j() {
        return this.f60591b;
    }

    @qd.l
    public final o1 k() {
        return this.f60590a;
    }

    @JvmName(name = "hasError")
    public final boolean l() {
        return this.f60593d;
    }

    public final boolean m() {
        return this.f60594e;
    }

    @qd.l
    public final q1 n(@qd.l r1 loadType, @qd.l o1 newState) {
        Intrinsics.p(loadType, "loadType");
        Intrinsics.p(newState, "newState");
        int i10 = b.f60595a[loadType.ordinal()];
        if (i10 == 1) {
            return f(this, null, null, newState, 3, null);
        }
        if (i10 == 2) {
            return f(this, null, newState, null, 5, null);
        }
        if (i10 == 3) {
            return f(this, newState, null, null, 6, null);
        }
        throw new NoWhenBranchMatchedException();
    }

    @qd.l
    public String toString() {
        return "LoadStates(refresh=" + this.f60590a + ", prepend=" + this.f60591b + ", append=" + this.f60592c + ')';
    }
}