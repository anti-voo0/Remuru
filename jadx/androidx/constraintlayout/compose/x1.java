package androidx.constraintlayout.compose;

import androidx.compose.runtime.d9;
import androidx.constraintlayout.compose.e2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: MotionCarousel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J?\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052&\u0010\r\u001a\"\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0007¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ^\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052E\u0010\r\u001aA\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u001d\u0012\u001b\u0012\b\u0012\u00060\u0012R\u00020\u00130\u0011¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u000b0\u0010¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\"\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u000b0\u0017¢\u0006\u0002\b\f2\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J4\u0010\u001a\u001a\r\u0012\u0004\u0012\u00020\u000b0\u0017¢\u0006\u0002\b\f2\u0006\u0010\n\u001a\u00020\u00052\u0010\u0010\u0014\u001a\f\u0012\b\u0012\u00060\u0012R\u00020\u00130\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010$\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010 \u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010#RD\u0010*\u001a$\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0007¢\u0006\u0002\b\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)Rc\u00100\u001aC\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u001d\u0012\u001b\u0012\b\u0012\u00060\u0012R\u00020\u00130\u0011¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0010¢\u0006\u0002\b\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00061"}, d2 = {"Landroidx/constraintlayout/compose/x1;", "Landroidx/constraintlayout/compose/w1;", "Landroidx/constraintlayout/compose/a2;", "<init>", "()V", "", "count", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "index", "", "Landroidx/compose/runtime/q;", "itemContent", "a", "(ILkotlin/jvm/functions/Function3;)V", "Lkotlin/Function2;", "Landroidx/compose/runtime/d9;", "Landroidx/constraintlayout/compose/e2$b;", "Landroidx/constraintlayout/compose/e2;", "properties", "e", "(ILkotlin/jvm/functions/Function4;)V", "Lkotlin/Function0;", "d", "(I)Lkotlin/jvm/functions/Function2;", "c", "(ILandroidx/compose/runtime/d9;)Lkotlin/jvm/functions/Function2;", "()I", "", "b", "()Z", "I", "f", "i", "(I)V", "itemsCount", "Lkotlin/jvm/functions/Function3;", "g", "()Lkotlin/jvm/functions/Function3;", "j", "(Lkotlin/jvm/functions/Function3;)V", "itemsProvider", "Lkotlin/jvm/functions/Function4;", "h", "()Lkotlin/jvm/functions/Function4;", "k", "(Lkotlin/jvm/functions/Function4;)V", "itemsProviderWithProperties", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class x1 implements w1, a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f38493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private Function3<? super Integer, ? super androidx.compose.runtime.h0, ? super Integer, Unit> f38494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private Function4<? super Integer, ? super d9<e2.b>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> f38495c;

    /* JADX INFO: compiled from: MotionCarousel.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "(Landroidx/compose/runtime/h0;I)V"}, k = 3, mv = {1, 8, 0})
    static final class a extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f38497c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i10) {
            super(2);
            this.f38497c = i10;
        }

        @androidx.compose.runtime.q
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if ((i10 & 3) == 2 && h0Var.n()) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(752436001, i10, -1, "androidx.constraintlayout.compose.MotionCarouselScopeImpl.getContent.<anonymous> (MotionCarousel.kt:354)");
            }
            Function3<Integer, androidx.compose.runtime.h0, Integer, Unit> function3G = x1.this.g();
            if (function3G != null) {
                function3G.r(Integer.valueOf(this.f38497c), h0Var, 0);
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: MotionCarousel.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "(Landroidx/compose/runtime/h0;I)V"}, k = 3, mv = {1, 8, 0})
    static final class b extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f38499c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d9<e2.b> f38500d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i10, d9<e2.b> d9Var) {
            super(2);
            this.f38499c = i10;
            this.f38500d = d9Var;
        }

        @androidx.compose.runtime.q
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if ((i10 & 3) == 2 && h0Var.n()) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1612828220, i10, -1, "androidx.constraintlayout.compose.MotionCarouselScopeImpl.getContent.<anonymous> (MotionCarousel.kt:361)");
            }
            Function4<Integer, d9<e2.b>, androidx.compose.runtime.h0, Integer, Unit> function4H = x1.this.h();
            if (function4H != null) {
                function4H.H(Integer.valueOf(this.f38499c), this.f38500d, h0Var, 0);
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    @Override // androidx.constraintlayout.compose.w1
    public void a(int i10, @qd.l Function3<? super Integer, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
        this.f38493a = i10;
        this.f38494b = function3;
    }

    @Override // androidx.constraintlayout.compose.a2
    public boolean b() {
        return this.f38495c != null;
    }

    @Override // androidx.constraintlayout.compose.a2
    @qd.l
    public Function2<androidx.compose.runtime.h0, Integer, Unit> c(int i10, @qd.l d9<e2.b> d9Var) {
        return new androidx.compose.runtime.internal.z(1612828220, true, new b(i10, d9Var));
    }

    @Override // androidx.constraintlayout.compose.a2
    public int count() {
        return this.f38493a;
    }

    @Override // androidx.constraintlayout.compose.a2
    @qd.l
    public Function2<androidx.compose.runtime.h0, Integer, Unit> d(int i10) {
        return new androidx.compose.runtime.internal.z(752436001, true, new a(i10));
    }

    @Override // androidx.constraintlayout.compose.w1
    public void e(int i10, @qd.l Function4<? super Integer, ? super d9<e2.b>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
        this.f38493a = i10;
        this.f38495c = function4;
    }

    public final int f() {
        return this.f38493a;
    }

    @qd.m
    public final Function3<Integer, androidx.compose.runtime.h0, Integer, Unit> g() {
        return this.f38494b;
    }

    @qd.m
    public final Function4<Integer, d9<e2.b>, androidx.compose.runtime.h0, Integer, Unit> h() {
        return this.f38495c;
    }

    public final void i(int i10) {
        this.f38493a = i10;
    }

    public final void j(@qd.m Function3<? super Integer, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
        this.f38494b = function3;
    }

    public final void k(@qd.m Function4<? super Integer, ? super d9<e2.b>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
        this.f38495c = function4;
    }
}