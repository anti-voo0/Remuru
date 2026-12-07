package androidx.paging;

import androidx.paging.o1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MutableLoadStateCollection.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0019\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001d\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\"\u0010\u001f\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001e\u0010\u0018¨\u0006 "}, d2 = {"Landroidx/paging/z1;", "", "<init>", "()V", "Landroidx/paging/q1;", "j", "()Landroidx/paging/q1;", "Landroidx/paging/r1;", "loadType", "Landroidx/paging/o1;", "a", "(Landroidx/paging/r1;)Landroidx/paging/o1;", "type", "state", "", "f", "(Landroidx/paging/r1;Landroidx/paging/o1;)V", "states", "e", "(Landroidx/paging/q1;)V", "Landroidx/paging/o1;", "d", "()Landroidx/paging/o1;", "i", "(Landroidx/paging/o1;)V", "refresh", "b", "c", "h", "prepend", "g", "append", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private o1 f60898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private o1 f60899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private o1 f60900c;

    /* JADX INFO: compiled from: MutableLoadStateCollection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f60901a;

        static {
            int[] iArr = new int[r1.values().length];
            try {
                iArr[r1.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[r1.APPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[r1.PREPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f60901a = iArr;
        }
    }

    public z1() {
        o1.c.a aVar = o1.c.f60530b;
        aVar.getClass();
        this.f60898a = o1.c.f60532d;
        aVar.getClass();
        this.f60899b = o1.c.f60532d;
        aVar.getClass();
        this.f60900c = o1.c.f60532d;
    }

    @qd.l
    public final o1 a(@qd.l r1 loadType) {
        Intrinsics.p(loadType, "loadType");
        int i10 = a.f60901a[loadType.ordinal()];
        if (i10 == 1) {
            return this.f60898a;
        }
        if (i10 == 2) {
            return this.f60900c;
        }
        if (i10 == 3) {
            return this.f60899b;
        }
        throw new NoWhenBranchMatchedException();
    }

    @qd.l
    public final o1 b() {
        return this.f60900c;
    }

    @qd.l
    public final o1 c() {
        return this.f60899b;
    }

    @qd.l
    public final o1 d() {
        return this.f60898a;
    }

    public final void e(@qd.l q1 states) {
        Intrinsics.p(states, "states");
        this.f60898a = states.k();
        this.f60900c = states.i();
        this.f60899b = states.j();
    }

    public final void f(@qd.l r1 type, @qd.l o1 state) {
        Intrinsics.p(type, "type");
        Intrinsics.p(state, "state");
        int i10 = a.f60901a[type.ordinal()];
        if (i10 == 1) {
            this.f60898a = state;
        } else if (i10 == 2) {
            this.f60900c = state;
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            this.f60899b = state;
        }
    }

    public final void g(@qd.l o1 o1Var) {
        Intrinsics.p(o1Var, "<set-?>");
        this.f60900c = o1Var;
    }

    public final void h(@qd.l o1 o1Var) {
        Intrinsics.p(o1Var, "<set-?>");
        this.f60899b = o1Var;
    }

    public final void i(@qd.l o1 o1Var) {
        Intrinsics.p(o1Var, "<set-?>");
        this.f60898a = o1Var;
    }

    @qd.l
    public final q1 j() {
        return new q1(this.f60898a, this.f60899b, this.f60900c);
    }
}