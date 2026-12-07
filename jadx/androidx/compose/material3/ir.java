package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AppBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0014\u001a\u00020\u00058\u0016X\u0096D¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\r\u0010\u0013R\"\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0011\u0010\u0019R\"\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0017\u0010\u001eR\"\u0010&\u001a\u00020 8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b\t\u0010#\"\u0004\b$\u0010%¨\u0006'"}, d2 = {"Landroidx/compose/material3/ir;", "Landroidx/compose/material3/da0;", "Landroidx/compose/material3/ga0;", "state", "Lkotlin/Function0;", "", "canScroll", "<init>", "(Landroidx/compose/material3/ga0;Lkotlin/jvm/functions/Function0;)V", "a", "Landroidx/compose/material3/ga0;", "getState", "()Landroidx/compose/material3/ga0;", "b", "Lkotlin/jvm/functions/Function0;", "g", "()Lkotlin/jvm/functions/Function0;", "c", "Z", "()Z", "isPinned", "Landroidx/compose/animation/core/n;", "", "d", "Landroidx/compose/animation/core/n;", "()Landroidx/compose/animation/core/n;", "snapAnimationSpec", "Landroidx/compose/animation/core/g0;", "e", "Landroidx/compose/animation/core/g0;", "()Landroidx/compose/animation/core/g0;", "flingAnimationSpec", "Landroidx/compose/ui/input/nestedscroll/a;", "f", "Landroidx/compose/ui/input/nestedscroll/a;", "()Landroidx/compose/ui/input/nestedscroll/a;", "h", "(Landroidx/compose/ui/input/nestedscroll/a;)V", "nestedScrollConnection", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class ir implements da0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final ga0 f23625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function0<Boolean> f23626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f23627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final androidx.compose.animation.core.n<Float> f23628d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final androidx.compose.animation.core.g0<Float> f23629e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.input.nestedscroll.a f23630f;

    /* JADX INFO: compiled from: AppBar.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ \u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\tH\u0096@¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"androidx/compose/material3/ir$a", "Landroidx/compose/ui/input/nestedscroll/a;", "Lo0/g;", "consumed", "available", "Landroidx/compose/ui/input/nestedscroll/g;", "source", "L2", "(JJI)J", "Landroidx/compose/ui/unit/d0;", "M0", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/PinnedScrollBehavior$nestedScrollConnection$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,3517:1\n69#2:3518\n70#3:3519\n22#4:3520\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/PinnedScrollBehavior$nestedScrollConnection$1\n*L\n3271#1:3518\n3271#1:3519\n3271#1:3520\n*E\n"})
    public static final class a implements androidx.compose.ui.input.nestedscroll.a {
        a() {
        }

        @Override // androidx.compose.ui.input.nestedscroll.a
        public long L2(long j10, long j11, int i10) {
            if (!ir.this.g().invoke().booleanValue()) {
                o0.g.f114490b.getClass();
                return o0.g.f114491c;
            }
            ga0 state = ir.this.getState();
            state.k(Float.intBitsToFloat((int) (j10 & 4294967295L)) + state.g());
            o0.g.f114490b.getClass();
            return o0.g.f114491c;
        }

        @Override // androidx.compose.ui.input.nestedscroll.a
        public Object M0(long j10, long j11, Continuation<? super androidx.compose.ui.unit.d0> continuation) {
            if (androidx.compose.ui.unit.d0.n(j11) > 0.0f) {
                ir.this.getState().k(0.0f);
            }
            return androidx.compose.ui.input.nestedscroll.a.A6(this, j10, j11, continuation);
        }
    }

    public ir(@qd.l ga0 ga0Var, @qd.l Function0<Boolean> function0) {
        this.f23625a = ga0Var;
        this.f23626b = function0;
        this.f23627c = true;
        this.f23630f = new a();
    }

    public static /* synthetic */ boolean e() {
        return true;
    }

    private static final boolean f() {
        return true;
    }

    @Override // androidx.compose.material3.da0
    @qd.l
    public androidx.compose.ui.input.nestedscroll.a a() {
        return this.f23630f;
    }

    @Override // androidx.compose.material3.da0
    public boolean b() {
        return this.f23627c;
    }

    @Override // androidx.compose.material3.da0
    @qd.m
    public androidx.compose.animation.core.n<Float> c() {
        return this.f23628d;
    }

    @Override // androidx.compose.material3.da0
    @qd.m
    public androidx.compose.animation.core.g0<Float> d() {
        return this.f23629e;
    }

    @qd.l
    public final Function0<Boolean> g() {
        return this.f23626b;
    }

    @Override // androidx.compose.material3.da0
    @qd.l
    public ga0 getState() {
        return this.f23625a;
    }

    public void h(@qd.l androidx.compose.ui.input.nestedscroll.a aVar) {
        this.f23630f = aVar;
    }

    public /* synthetic */ ir(ga0 ga0Var, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(ga0Var, (i10 & 2) != 0 ? new androidx.activity.compose.q0() : function0);
    }
}