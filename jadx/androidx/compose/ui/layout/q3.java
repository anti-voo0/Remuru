package androidx.compose.ui.layout;

import androidx.annotation.c1;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TestModifierUpdater.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a#\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/Function1;", "Landroidx/compose/ui/layout/p3;", "", "onAttached", "a", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTestModifierUpdater.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TestModifierUpdater.kt\nandroidx/compose/ui/layout/TestModifierUpdaterKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,63:1\n1047#2,6:64\n293#3,11:70\n*S KotlinDebug\n*F\n+ 1 TestModifierUpdater.kt\nandroidx/compose/ui/layout/TestModifierUpdaterKt\n*L\n51#1:64,6\n54#1:70,11\n*E\n"})
public final class q3 {

    /* JADX INFO: compiled from: TestModifierUpdater.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/node/l0;", "", "d", "(Landroidx/compose/ui/node/l0;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<androidx.compose.ui.node.l0, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<p3, Unit> f34267b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super p3, Unit> function1) {
            super(1);
            this.f34267b = function1;
        }

        public final void d(androidx.compose.ui.node.l0 l0Var) {
            this.f34267b.invoke(new p3(l0Var));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.node.l0 l0Var) {
            d(l0Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TestModifierUpdater.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<p3, Unit> f34268b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f34269c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super p3, Unit> function1, int i10) {
            super(2);
            this.f34268b = function1;
            this.f34269c = i10;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            q3.a(this.f34268b, h0Var, n6.a(this.f34269c | 1));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TestModifierUpdater.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/ui/layout/h1;", "", "Landroidx/compose/ui/layout/e1;", "<unused var>", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "<anonymous>", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;"}, k = 3, mv = {2, 1, 0})
    static final class c implements f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f34270a = new c();

        /* JADX INFO: compiled from: TestModifierUpdater.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "d", "(Landroidx/compose/ui/layout/t2$a;)V"}, k = 3, mv = {2, 1, 0})
        static final class a extends Lambda implements Function1<t2.a, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final a f34271b = new a(1);

            a() {
                super(1);
            }

            public final void d(t2.a aVar) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
                return Unit.f107790a;
            }
        }

        c() {
        }

        @Override // androidx.compose.ui.layout.f1
        public final g1 a(h1 h1Var, List<? extends e1> list, long j10) {
            return h1.h8(h1Var, androidx.compose.ui.unit.c.p(j10), androidx.compose.ui.unit.c.o(j10), null, a.f34271b, 4, null);
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 2221, key = -1673066036, startOffset = 1668)
    @Deprecated(level = DeprecationLevel.ERROR, message = "It is a test API, do not use it in the real applications")
    @androidx.annotation.c1({c1.a.LIBRARY})
    @androidx.compose.runtime.q
    public static final void a(@qd.l Function1<? super p3, Unit> function1, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1673066036);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(function1) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (h0VarA0.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1673066036, i11, -1, "androidx.compose.ui.layout.TestModifierUpdaterLayout (TestModifierUpdater.kt:48)");
            }
            int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, 0));
            Object objR0 = h0VarA0.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = c.f34270a;
                h0VarA0.h0(objR0);
            }
            f1 f1Var = (f1) objR0;
            androidx.compose.ui.node.l0.f34638w2.getClass();
            Function0 function0 = androidx.compose.ui.node.l0.A2;
            if (h0VarA0.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0VarA0.e0();
            if (h0VarA0.Y()) {
                h0VarA0.z0(function0);
            } else {
                h0VarA0.v();
            }
            g.a aVar = androidx.compose.ui.node.g.S;
            q9.o(h0VarA0, f1Var, aVar.f());
            q9.o(h0VarA0, Integer.valueOf(iHashCode), aVar.c());
            q9.j(h0VarA0, new a(function1));
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new b(function1, i10));
        }
    }
}