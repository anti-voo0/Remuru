package androidx.compose.ui.node;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DepthSortedSet.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\fJ_\u0010\u0018\u001a\u00020\u000f2M\b\u0004\u0010\u0017\u001aG\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u000f0\u0013H\u0086\b¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0014\u0010$\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001fR\u0011\u0010&\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b%\u0010\u001b¨\u0006'"}, d2 = {"Landroidx/compose/ui/node/p;", "", "", "extraAssertions", "<init>", "(Z)V", "Landroidx/compose/ui/node/l0;", "node", "affectsLookahead", "f", "(Landroidx/compose/ui/node/l0;Z)Z", "e", "(Landroidx/compose/ui/node/l0;)Z", "Landroidx/compose/ui/node/d0;", "invalidation", "", "d", "(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/node/d0;)V", "k", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "relayoutNeeded", "block", "j", "(Lkotlin/jvm/functions/Function3;)V", "h", "()Z", "i", "Landroidx/compose/ui/node/n;", "a", "Landroidx/compose/ui/node/n;", "lookaheadAndAncestorMeasureSet", "b", "lookaheadAndAncestorPlaceSet", "c", "approachSet", "g", "affectsLookaheadMeasure", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nDepthSortedSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DepthSortedSet.kt\nandroidx/compose/ui/node/DepthSortedSetsForDifferentPasses\n+ 2 DepthSortedSet.kt\nandroidx/compose/ui/node/DepthSortedSet\n*L\n1#1,265:1\n107#2:266\n107#2:267\n107#2:268\n107#2:269\n107#2:270\n*S KotlinDebug\n*F\n+ 1 DepthSortedSet.kt\nandroidx/compose/ui/node/DepthSortedSetsForDifferentPasses\n*L\n226#1:266\n231#1:267\n235#1:268\n257#1:269\n261#1:270\n*E\n"})
public final class p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f34742d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final n f34743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final n f34744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final n f34745c;

    /* JADX INFO: compiled from: DepthSortedSet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34746a;

        static {
            int[] iArr = new int[d0.values().length];
            try {
                iArr[d0.LookaheadMeasurement.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d0.LookaheadPlacement.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d0.Measurement.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d0.Placement.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f34746a = iArr;
        }
    }

    public p(boolean z10) {
        this.f34743a = new n(z10);
        this.f34744b = new n(z10);
        this.f34745c = new n(z10);
    }

    public final void d(@qd.l l0 l0Var, @qd.l d0 d0Var) {
        int i10 = a.f34746a[d0Var.ordinal()];
        if (i10 == 1) {
            this.f34743a.a(l0Var);
            this.f34745c.a(l0Var);
            return;
        }
        if (i10 == 2) {
            this.f34744b.a(l0Var);
            this.f34745c.a(l0Var);
            return;
        }
        if (i10 == 3) {
            if (l0Var.t0() != null) {
                this.f34745c.a(l0Var);
                return;
            } else {
                this.f34743a.a(l0Var);
                return;
            }
        }
        if (i10 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        if (l0Var.t0() != null) {
            this.f34745c.a(l0Var);
        } else {
            this.f34744b.a(l0Var);
        }
    }

    public final boolean e(@qd.l l0 l0Var) {
        return this.f34743a.b(l0Var) || this.f34744b.b(l0Var) || this.f34745c.b(l0Var);
    }

    public final boolean f(@qd.l l0 l0Var, boolean z10) {
        boolean z11 = l0Var.t0() == null;
        boolean z12 = this.f34743a.b(l0Var) || this.f34744b.b(l0Var);
        return z10 ? !z11 && z12 : (z11 && z12) || this.f34745c.b(l0Var);
    }

    public final boolean g() {
        return (this.f34745c.c() || this.f34743a.c()) ? false : true;
    }

    public final boolean h() {
        return this.f34743a.c() && this.f34745c.c() && this.f34744b.c();
    }

    public final boolean i() {
        return !h();
    }

    public final void j(@qd.l Function3<? super l0, ? super Boolean, ? super Boolean, Unit> function3) {
        l0 l0VarE;
        while (true) {
            boolean z10 = false;
            if (!this.f34743a.c()) {
                l0VarE = this.f34743a.e();
                z10 = l0VarE.t0() != null;
                z = false;
            } else if (!this.f34744b.c()) {
                l0VarE = this.f34744b.e();
                if (l0VarE.t0() != null) {
                    z10 = true;
                }
            } else if (this.f34745c.c()) {
                return;
            } else {
                l0VarE = this.f34745c.e();
            }
            function3.r(l0VarE, Boolean.valueOf(z10), Boolean.valueOf(z));
        }
    }

    public final boolean k(@qd.l l0 l0Var) {
        return this.f34745c.g(l0Var) || this.f34743a.g(l0Var) || this.f34744b.g(l0Var);
    }
}