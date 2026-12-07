package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.gestures.u3;
import androidx.compose.foundation.lazy.layout.u;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.j;
import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: LazyLayoutBeyondBoundsModifierLocal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0001\u0018\u0000 62\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u00017B'\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\t*\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0017\u001a\u00020\t*\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\t*\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u0011J#\u0010 \u001a\u00020\u001f*\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010!J:\u0010'\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\"2\u0006\u0010\u0014\u001a\u00020\u000f2\u0019\u0010&\u001a\u0015\u0012\u0004\u0012\u00020$\u0012\u0006\u0012\u0004\u0018\u00018\u00000#¢\u0006\u0002\b%H\u0016¢\u0006\u0004\b'\u0010(J-\u0010*\u001a\u00020)2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b*\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00105\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00104¨\u00068"}, d2 = {"Landroidx/compose/foundation/lazy/layout/y;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/ui/layout/l;", "Landroidx/compose/ui/layout/j;", "Landroidx/compose/foundation/lazy/layout/z;", "state", "Landroidx/compose/foundation/lazy/layout/u;", "beyondBoundsInfo", "", "reverseLayout", "Landroidx/compose/foundation/gestures/u3;", "orientation", "<init>", "(Landroidx/compose/foundation/lazy/layout/z;Landroidx/compose/foundation/lazy/layout/u;ZLandroidx/compose/foundation/gestures/u3;)V", "Landroidx/compose/ui/layout/j$b;", "kc", "(I)Z", "Landroidx/compose/foundation/lazy/layout/u$a;", "currentInterval", "direction", "ic", "(Landroidx/compose/foundation/lazy/layout/u$a;I)Landroidx/compose/foundation/lazy/layout/u$a;", "jc", "(Landroidx/compose/foundation/lazy/layout/u$a;I)Z", "lc", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "T", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/j$a;", "Lkotlin/ExtensionFunctionType;", "block", "m7", "(ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "", "nc", "p", "Landroidx/compose/foundation/lazy/layout/z;", "q", "Landroidx/compose/foundation/lazy/layout/u;", "r", "Z", "s", "Landroidx/compose/foundation/gestures/u3;", "m5", "()Landroidx/compose/ui/layout/j;", "beyondBoundsLayout", "t", "b", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class y extends g0.d implements androidx.compose.ui.node.g0, androidx.compose.ui.layout.l, androidx.compose.ui.layout.j {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f11691u = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private z f11693p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private u f11694q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f11695r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private u3 f11696s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    public static final b f11690t = new b();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private static final a f11692v = new a();

    /* JADX INFO: compiled from: LazyLayoutBeyondBoundsModifierLocal.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, d2 = {"androidx/compose/foundation/lazy/layout/y$a", "Landroidx/compose/ui/layout/j$a;", "", "a", "Z", "()Z", "hasMoreContent", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements j.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f11697a;

        a() {
        }

        @Override // androidx.compose.ui.layout.j.a
        public boolean a() {
            return this.f11697a;
        }
    }

    /* JADX INFO: compiled from: LazyLayoutBeyondBoundsModifierLocal.kt */
    @Metadata(d1 = {"\u0000\u0013\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\b\u0004*\u0001\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/lazy/layout/y$b;", "", "<init>", "()V", "androidx/compose/foundation/lazy/layout/y$a", "emptyBeyondBoundsScope", "Landroidx/compose/foundation/lazy/layout/y$a;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: LazyLayoutBeyondBoundsModifierLocal.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11698a;

        static {
            int[] iArr = new int[androidx.compose.ui.unit.x.values().length];
            try {
                iArr[androidx.compose.ui.unit.x.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.compose.ui.unit.x.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f11698a = iArr;
        }
    }

    /* JADX INFO: compiled from: LazyLayoutBeyondBoundsModifierLocal.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"androidx/compose/foundation/lazy/layout/y$d", "Landroidx/compose/ui/layout/j$a;", "", "a", "()Z", "hasMoreContent", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements j.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<u.a> f11700b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f11701c;

        d(Ref.ObjectRef<u.a> objectRef, int i10) {
            this.f11700b = objectRef;
            this.f11701c = i10;
        }

        @Override // androidx.compose.ui.layout.j.a
        public boolean a() {
            return y.this.jc(this.f11700b.f108336a, this.f11701c);
        }
    }

    public y(@qd.l z zVar, @qd.l u uVar, boolean z10, @qd.l u3 u3Var) {
        this.f11693p = zVar;
        this.f11694q = uVar;
        this.f11695r = z10;
        this.f11696s = u3Var;
    }

    private final u.a ic(u.a aVar, int i10) {
        int iF = aVar.f();
        int iE = aVar.e();
        if (kc(i10)) {
            iE++;
        } else {
            iF--;
        }
        return this.f11694q.a(iF, iE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean jc(u.a aVar, int i10) {
        if (lc(i10)) {
            return false;
        }
        return kc(i10) ? aVar.e() < this.f11693p.a() - 1 : aVar.f() > 0;
    }

    private final boolean kc(int i10) {
        j.b.a aVar = j.b.f34162b;
        aVar.getClass();
        if (i10 == j.b.f34163c) {
            return false;
        }
        aVar.getClass();
        if (i10 == j.b.f34164d) {
            return true;
        }
        aVar.getClass();
        if (i10 == j.b.f34167g) {
            return this.f11695r;
        }
        aVar.getClass();
        if (i10 == j.b.f34168h) {
            return !this.f11695r;
        }
        aVar.getClass();
        if (i10 == j.b.f34165e) {
            int i11 = c.f11698a[androidx.compose.ui.node.k.z(this).getLayoutDirection().ordinal()];
            if (i11 == 1) {
                return this.f11695r;
            }
            if (i11 == 2) {
                return !this.f11695r;
            }
            throw new NoWhenBranchMatchedException();
        }
        aVar.getClass();
        if (i10 != j.b.f34166f) {
            w.a();
            throw null;
        }
        int i12 = c.f11698a[androidx.compose.ui.node.k.z(this).getLayoutDirection().ordinal()];
        if (i12 == 1) {
            return !this.f11695r;
        }
        if (i12 == 2) {
            return this.f11695r;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final boolean lc(int i10) {
        j.b.a aVar = j.b.f34162b;
        aVar.getClass();
        if (i10 != j.b.f34167g) {
            aVar.getClass();
            if (i10 != j.b.f34168h) {
                aVar.getClass();
                if (i10 != j.b.f34165e) {
                    aVar.getClass();
                    if (i10 != j.b.f34166f) {
                        aVar.getClass();
                        if (i10 != j.b.f34163c) {
                            aVar.getClass();
                            if (i10 != j.b.f34164d) {
                                w.a();
                                throw null;
                            }
                        }
                        return false;
                    }
                }
                return this.f11696s == u3.Vertical;
            }
        }
        return this.f11696s == u3.Horizontal;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mc(androidx.compose.ui.layout.t2 t2Var, t2.a aVar) {
        t2.a.P(aVar, t2Var, 0, 0, 0.0f, 4, null);
        return Unit.f107790a;
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(j10);
        return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new Function1() { // from class: androidx.compose.foundation.lazy.layout.x
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y.mc(t2VarZ0, (t2.a) obj);
            }
        }, 4, null);
    }

    @Override // androidx.compose.ui.layout.l
    @qd.l
    public androidx.compose.ui.layout.j m5() {
        return this;
    }

    @Override // androidx.compose.ui.layout.j
    @qd.m
    public <T> T m7(int i10, @qd.l Function1<? super j.a, ? extends T> function1) {
        if (this.f11693p.a() <= 0 || !this.f11693p.b() || !Lb()) {
            return function1.invoke(f11692v);
        }
        int iE = kc(i10) ? this.f11693p.e() : this.f11693p.d();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f108336a = (T) this.f11694q.a(iE, iE);
        int iC = this.f11693p.c() * 2;
        int iA = this.f11693p.a();
        if (iC > iA) {
            iC = iA;
        }
        T tInvoke = null;
        int i11 = 0;
        while (tInvoke == null && jc((u.a) objectRef.f108336a, i10) && i11 < iC) {
            T t10 = (T) ic((u.a) objectRef.f108336a, i10);
            this.f11694q.e((u.a) objectRef.f108336a);
            objectRef.f108336a = t10;
            i11++;
            androidx.compose.ui.node.k.z(this).j();
            tInvoke = function1.invoke(new d(objectRef, i10));
        }
        this.f11694q.e((u.a) objectRef.f108336a);
        androidx.compose.ui.node.k.z(this).j();
        return tInvoke;
    }

    public final void nc(@qd.l z zVar, @qd.l u uVar, boolean z10, @qd.l u3 u3Var) {
        this.f11693p = zVar;
        this.f11694q = uVar;
        this.f11695r = z10;
        this.f11696s = u3Var;
    }
}