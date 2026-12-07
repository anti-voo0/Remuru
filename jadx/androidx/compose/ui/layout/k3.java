package androidx.compose.ui.layout;

import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.ui.node.g;
import androidx.media3.exoplayer.i5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SubcomposeLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Q\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0014\u001a8\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u001d\u0010\u0007\u001a\u0019\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a@\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u001d\u0010\u0007\u001a\u0019\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013\"\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0015\"\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018\"\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u001b¨\u0006\u001d"}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "Lkotlin/Function2;", "Landroidx/compose/ui/layout/n3;", "Landroidx/compose/ui/unit/c;", "Landroidx/compose/ui/layout/g1;", "Lkotlin/ExtensionFunctionType;", "measurePolicy", "", "a", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/layout/m3;", "state", "b", "(Landroidx/compose/ui/layout/m3;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "", "maxSlotsToRetainForReuse", "Landroidx/compose/ui/layout/o3;", "c", "(I)Landroidx/compose/ui/layout/o3;", "androidx/compose/ui/layout/k3$a", "Landroidx/compose/ui/layout/k3$a;", "ReusedSlotId", "", "Ljava/lang/Object;", "UnspecifiedSlotId", "", "Z", "ExtraLoggingEnabled", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/SubcomposeLayoutKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,1577:1\n1047#2,6:1578\n1047#2,6:1595\n327#3,11:1584\n*S KotlinDebug\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/SubcomposeLayoutKt\n*L\n98#1:1578,6\n147#1:1595,6\n134#1:1584,11\n*E\n"})
public final class k3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final a f34188a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final Object f34189b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f34190c = false;

    /* JADX INFO: compiled from: SubcomposeLayout.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/ui/layout/k3$a", "", "", "toString", "()Ljava/lang/String;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        a() {
        }

        public String toString() {
            return "ReusedSlotId";
        }
    }

    /* JADX INFO: compiled from: SubcomposeLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f34191b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<n3, androidx.compose.ui.unit.c, g1> f34192c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f34193d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f34194e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(androidx.compose.ui.g0 g0Var, Function2<? super n3, ? super androidx.compose.ui.unit.c, ? extends g1> function2, int i10, int i11) {
            super(2);
            this.f34191b = g0Var;
            this.f34192c = function2;
            this.f34193d = i10;
            this.f34194e = i11;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            k3.a(this.f34191b, this.f34192c, h0Var, n6.a(this.f34193d | 1), this.f34194e);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SubcomposeLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class c extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m3 f34195b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(m3 m3Var) {
            super(0);
            this.f34195b = m3Var;
        }

        public final void d() {
            this.f34195b.e();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SubcomposeLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class d extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m3 f34196b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f34197c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<n3, androidx.compose.ui.unit.c, g1> f34198d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f34199e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f34200f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(m3 m3Var, androidx.compose.ui.g0 g0Var, Function2<? super n3, ? super androidx.compose.ui.unit.c, ? extends g1> function2, int i10, int i11) {
            super(2);
            this.f34196b = m3Var;
            this.f34197c = g0Var;
            this.f34198d = function2;
            this.f34199e = i10;
            this.f34200f = i11;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            k3.b(this.f34196b, this.f34197c, this.f34198d, h0Var, n6.a(this.f34199e | 1), this.f34200f);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 4909, key = -1298353104, startOffset = 4623)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void a(@qd.m androidx.compose.ui.g0 g0Var, @qd.l Function2<? super n3, ? super androidx.compose.ui.unit.c, ? extends g1> function2, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        int i12;
        Function2<? super n3, ? super androidx.compose.ui.unit.c, ? extends g1> function22;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1298353104);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        if (h0VarA0.r((i12 & 19) != 18, i12 & 1)) {
            if (i13 != 0) {
                g0Var = androidx.compose.ui.g0.O;
            }
            androidx.compose.ui.g0 g0Var2 = g0Var;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1298353104, i12, -1, "androidx.compose.ui.layout.SubcomposeLayout (SubcomposeLayout.kt:95)");
            }
            Object objR0 = h0VarA0.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new m3();
                h0VarA0.h0(objR0);
            }
            function22 = function2;
            b((m3) objR0, g0Var2, function22, h0VarA0, (i12 << 3) & 1008, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            g0Var = g0Var2;
        } else {
            function22 = function2;
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new b(g0Var, function22, i10, i11));
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 7073, key = -511989831, startOffset = 6063)
    @androidx.compose.runtime.q
    @androidx.compose.ui.n0
    public static final void b(@qd.l m3 m3Var, @qd.m androidx.compose.ui.g0 g0Var, @qd.l Function2<? super n3, ? super androidx.compose.ui.unit.c, ? extends g1> function2, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        int i12;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-511989831);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(m3Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.M(g0Var) ? 32 : 16;
        }
        if ((i10 & i5.R0) == 0) {
            i12 |= h0VarA0.t0(function2) ? 256 : 128;
        }
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
            if (i13 != 0) {
                g0Var = androidx.compose.ui.g0.O;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-511989831, i12, -1, "androidx.compose.ui.layout.SubcomposeLayout (SubcomposeLayout.kt:128)");
            }
            int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, 0));
            androidx.compose.runtime.m0 m0VarY = androidx.compose.runtime.a0.y(h0VarA0, 0);
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0Var);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.node.l0.f34638w2.getClass();
            Function0 function0 = androidx.compose.ui.node.l0.A2;
            if (h0VarA0.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0VarA0.A();
            if (h0VarA0.Y()) {
                h0VarA0.z0(function0);
            } else {
                h0VarA0.v();
            }
            q9.o(h0VarA0, m3Var, m3Var.h());
            q9.o(h0VarA0, m0VarY, m3Var.f());
            q9.o(h0VarA0, function2, m3Var.g());
            g.a aVar = androidx.compose.ui.node.g.S;
            q9.o(h0VarA0, z0VarU, aVar.h());
            q9.l(h0VarA0, aVar.a());
            q9.o(h0VarA0, g0VarN, aVar.g());
            q9.o(h0VarA0, Integer.valueOf(iHashCode), aVar.c());
            h0VarA0.y();
            if (h0VarA0.n()) {
                h0VarA0.N(-1259187287);
                h0VarA0.J();
            } else {
                h0VarA0.N(-1259245908);
                boolean zT0 = h0VarA0.t0(m3Var);
                Object objR0 = h0VarA0.r0();
                if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = new c(m3Var);
                    h0VarA0.h0(objR0);
                }
                androidx.compose.runtime.y1.m((Function0) objR0, h0VarA0, 0);
                h0VarA0.J();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.ui.g0 g0Var2 = g0Var;
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new d(m3Var, g0Var2, function2, i10, i11));
        }
    }

    @qd.l
    public static final o3 c(int i10) {
        return new q(i10);
    }
}