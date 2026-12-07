package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AppBarDsl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001BF\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0011\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0002\b\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0017¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016R\u001f\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0002\b\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Landroidx/compose/material3/q80;", "Landroidx/compose/material3/c0;", "", "checked", "Lkotlin/Function1;", "", "onCheckedChange", "Lkotlin/Function0;", "Landroidx/compose/runtime/q;", "icon", "enabled", "", "label", "<init>", "(ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;ZLjava/lang/String;)V", "b", "(Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/material3/q1;", "state", "a", "(Landroidx/compose/material3/q1;Landroidx/compose/runtime/h0;I)V", "Z", "Lkotlin/jvm/functions/Function1;", "c", "Lkotlin/jvm/functions/Function2;", "d", "e", "Ljava/lang/String;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nAppBarDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBarDsl.kt\nandroidx/compose/material3/ToggleableAppBarItem\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,403:1\n1282#2,6:404\n*S KotlinDebug\n*F\n+ 1 AppBarDsl.kt\nandroidx/compose/material3/ToggleableAppBarItem\n*L\n216#1:404,6\n*E\n"})
public final class q80 implements c0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f26374f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f26375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function1<Boolean, Unit> f26376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Function2<androidx.compose.runtime.h0, Integer, Unit> f26377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f26378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final String f26379e;

    /* JADX INFO: compiled from: AppBarDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function3<l90, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: androidx.compose.material3.q80$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AppBarDsl.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0197a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ q80 f26381a;

            C0197a(q80 q80Var) {
                this.f26381a = q80Var;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(2059984663, i10, -1, "androidx.compose.material3.ToggleableAppBarItem.AppbarContent.<anonymous>.<anonymous> (AppBarDsl.kt:198)");
                }
                q50.t(this.f26381a.f26379e, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, h0Var, 0, 0, 262142);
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

        a() {
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(l90 l90Var, androidx.compose.runtime.h0 h0Var, int i10) {
            int i11;
            if ((i10 & 6) == 0) {
                i11 = i10 | ((i10 & 8) == 0 ? h0Var.M(l90Var) : h0Var.t0(l90Var) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if (!h0Var.r((i11 & 19) != 18, i11 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1965247803, i11, -1, "androidx.compose.material3.ToggleableAppBarItem.AppbarContent.<anonymous> (AppBarDsl.kt:198)");
            }
            i90.m(l90Var, null, null, 0.0f, null, 0L, 0L, 0.0f, 0.0f, androidx.compose.runtime.internal.a0.e(2059984663, true, new C0197a(q80.this), h0Var, 54), h0Var, (i11 & 14) | 805306368, 255);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(l90 l90Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(l90Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AppBarDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {
        b() {
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(694023085, i10, -1, "androidx.compose.material3.ToggleableAppBarItem.AppbarContent.<anonymous> (AppBarDsl.kt:201)");
            }
            ei.J(q80.this.f26375a, q80.this.f26376b, null, q80.this.f26378d, null, null, null, q80.this.f26377c, h0Var, 0, 116);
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

    /* JADX INFO: compiled from: AppBarDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function2<androidx.compose.runtime.h0, Integer, Unit> {
        c() {
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-269621941, i10, -1, "androidx.compose.material3.ToggleableAppBarItem.MenuContent.<anonymous> (AppBarDsl.kt:214)");
            }
            q50.t(q80.this.f26379e, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, h0Var, 0, 0, 262142);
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

    /* JADX WARN: Multi-variable type inference failed */
    public q80(boolean z10, @qd.l Function1<? super Boolean, Unit> function1, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, boolean z11, @qd.l String str) {
        this.f26375a = z10;
        this.f26376b = function1;
        this.f26377c = function2;
        this.f26378d = z11;
        this.f26379e = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(q80 q80Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        q80Var.b(h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(q80 q80Var, q1 q1Var) {
        q80Var.f26376b.invoke(Boolean.valueOf(!q80Var.f26375a));
        q1Var.a();
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(q80 q80Var, q1 q1Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        q80Var.a(q1Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @Override // androidx.compose.material3.c0
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public void a(@qd.l final q1 q1Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1187385573);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(q1Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.M(this) ? 32 : 16;
        }
        if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1187385573, i11, -1, "androidx.compose.material3.ToggleableAppBarItem.MenuContent (AppBarDsl.kt:211)");
            }
            boolean z10 = this.f26378d;
            androidx.compose.runtime.internal.g gVarE = androidx.compose.runtime.internal.a0.e(-269621941, true, new c(), h0VarA0, 54);
            boolean z11 = ((i11 & org.objectweb.asm.w.Y1) == 32) | ((i11 & 14) == 4);
            Object objR0 = h0VarA0.r0();
            if (z11 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function0() { // from class: androidx.compose.material3.n80
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return q80.g(this.f25147a, q1Var);
                    }
                };
                h0VarA0.h0(objR0);
            }
            s.i(gVarE, (Function0) objR0, null, null, null, z10, null, null, null, h0VarA0, 6, 476);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.o80
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return q80.h(this.f25607a, q1Var, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // androidx.compose.material3.c0
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public void b(@qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-53051696);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (h0VarA0.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-53051696, i11, -1, "androidx.compose.material3.ToggleableAppBarItem.AppbarContent (AppBarDsl.kt:193)");
            }
            v80 v80Var = v80.f28161a;
            t80.f27559b.getClass();
            i90.x(v80Var.o(t80.f27560c, 0.0f, h0VarA0, 390, 2), androidx.compose.runtime.internal.a0.e(-1965247803, true, new a(), h0VarA0, 54), i90.S(false, false, null, h0VarA0, 0, 7), null, null, false, false, false, androidx.compose.runtime.internal.a0.e(694023085, true, new b(), h0VarA0, 54), h0VarA0, 100663344, 248);
            h0VarA0 = h0VarA0;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.p80
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return q80.f(this.f25867a, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}