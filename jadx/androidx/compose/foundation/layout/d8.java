package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Padding.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a;\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\n\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\f\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0011\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a;\u0010\u0015\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0015\u0010\u0007\u001a\u001c\u0010\u0017\u001a\u00020\u000f*\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000fH\u0087\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001c\u0010\u0019\u001a\u00020\u000f*\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000fH\u0087\u0002¢\u0006\u0004\b\u0019\u0010\u0018\u001a\u001b\u0010\u001c\u001a\u00020\u0001*\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001b\u0010\u001e\u001a\u00020\u0001*\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001e\u0010\u001d\u001a\u0017\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u001f\u0010 \u001a#\u0010!\u001a\u00020\u000f2\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u0001H\u0007¢\u0006\u0004\b!\u0010\"\u001a7\u0010#\u001a\u00020\u000f2\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b#\u0010$¨\u0006%"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/ui/unit/i;", "start", "top", "end", "bottom", "v", "(Landroidx/compose/ui/g0;FFFF)Landroidx/compose/ui/g0;", "horizontal", "vertical", "t", "(Landroidx/compose/ui/g0;FF)Landroidx/compose/ui/g0;", "all", "s", "(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/layout/g8;", "paddingValues", "q", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;)Landroidx/compose/ui/g0;", "left", "right", "k", "other", "A", "(Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/layout/g8;)Landroidx/compose/foundation/layout/g8;", "p", "Landroidx/compose/ui/unit/x;", "layoutDirection", "o", "(Landroidx/compose/foundation/layout/g8;Landroidx/compose/ui/unit/x;)F", "n", "f", "(F)Landroidx/compose/foundation/layout/g8;", "g", "(FF)Landroidx/compose/foundation/layout/g8;", "i", "(FFFF)Landroidx/compose/foundation/layout/g8;", "foundation-layout"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,520:1\n118#2:521\n118#2:522\n118#2:523\n118#2:524\n118#2:525\n118#2:526\n118#2:527\n118#2:528\n*S KotlinDebug\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingKt\n*L\n54#1:521\n84#1:522\n163#1:523\n322#1:524\n332#1:525\n333#1:526\n334#1:527\n335#1:528\n*E\n"})
public final class d8 {

    /* JADX INFO: compiled from: Padding.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"androidx/compose/foundation/layout/d8$a", "Landroidx/compose/foundation/layout/g8;", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/unit/i;", "b", "(Landroidx/compose/ui/unit/x;)F", "d", "()F", "c", "a", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingKt$minus$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,520:1\n52#2:521\n52#2:524\n52#2:527\n52#2:530\n118#3:522\n157#3:523\n118#3:525\n157#3:526\n118#3:528\n157#3:529\n118#3:531\n157#3:532\n*S KotlinDebug\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingKt$minus$1\n*L\n272#1:521\n277#1:524\n280#1:527\n285#1:530\n274#1:522\n274#1:523\n277#1:525\n277#1:526\n282#1:528\n282#1:529\n286#1:531\n285#1:532\n*E\n"})
    public static final class a implements g8 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g8 f9875b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g8 f9876c;

        a(g8 g8Var, g8 g8Var2) {
            this.f9875b = g8Var;
            this.f9876c = g8Var2;
        }

        @Override // androidx.compose.foundation.layout.g8
        public float a() {
            float fA = this.f9875b.a() - this.f9876c.a();
            float f10 = 0;
            return fA < f10 ? f10 : fA;
        }

        @Override // androidx.compose.foundation.layout.g8
        public float b(androidx.compose.ui.unit.x xVar) {
            float fB = this.f9875b.b(xVar) - this.f9876c.b(xVar);
            float f10 = 0;
            return fB < f10 ? f10 : fB;
        }

        @Override // androidx.compose.foundation.layout.g8
        public float c(androidx.compose.ui.unit.x xVar) {
            float fC = this.f9875b.c(xVar) - this.f9876c.c(xVar);
            float f10 = 0;
            return fC < f10 ? f10 : fC;
        }

        @Override // androidx.compose.foundation.layout.g8
        public float d() {
            float fD = this.f9875b.d() - this.f9876c.d();
            float f10 = 0;
            return fD < f10 ? f10 : fD;
        }
    }

    /* JADX INFO: compiled from: Padding.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"androidx/compose/foundation/layout/d8$b", "Landroidx/compose/foundation/layout/g8;", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/unit/i;", "b", "(Landroidx/compose/ui/unit/x;)F", "d", "()F", "c", "a", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingKt$plus$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,520:1\n49#2:521\n49#2:522\n49#2:523\n49#2:524\n*S KotlinDebug\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingKt$plus$1\n*L\n253#1:521\n257#1:522\n260#1:523\n264#1:524\n*E\n"})
    public static final class b implements g8 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g8 f9877b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g8 f9878c;

        b(g8 g8Var, g8 g8Var2) {
            this.f9877b = g8Var;
            this.f9878c = g8Var2;
        }

        @Override // androidx.compose.foundation.layout.g8
        public float a() {
            return this.f9878c.a() + this.f9877b.a();
        }

        @Override // androidx.compose.foundation.layout.g8
        public float b(androidx.compose.ui.unit.x xVar) {
            return this.f9878c.b(xVar) + this.f9877b.b(xVar);
        }

        @Override // androidx.compose.foundation.layout.g8
        public float c(androidx.compose.ui.unit.x xVar) {
            return this.f9878c.c(xVar) + this.f9877b.c(xVar);
        }

        @Override // androidx.compose.foundation.layout.g8
        public float d() {
            return this.f9878c.d() + this.f9877b.d();
        }
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final g8 A(@qd.l g8 g8Var, @qd.l g8 g8Var2) {
        return new b(g8Var, g8Var2);
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final g8 f(float f10) {
        return new k8(f10, f10, f10, f10, null);
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final g8 g(float f10, float f11) {
        return new k8(f10, f11, f10, f11, null);
    }

    public static g8 h(float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 0;
        }
        if ((i10 & 2) != 0) {
            f11 = 0;
        }
        return g(f10, f11);
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final g8 i(float f10, float f11, float f12, float f13) {
        return new k8(f10, f11, f12, f13, null);
    }

    public static g8 j(float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 0;
        }
        if ((i10 & 2) != 0) {
            f11 = 0;
        }
        if ((i10 & 4) != 0) {
            f12 = 0;
        }
        if ((i10 & 8) != 0) {
            f13 = 0;
        }
        return i(f10, f11, f12, f13);
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 k(@qd.l androidx.compose.ui.g0 g0Var, final float f10, final float f11, final float f12, final float f13) {
        return g0Var.w3(new x7(f10, f11, f12, f13, false, new Function1() { // from class: androidx.compose.foundation.layout.a8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return d8.m(f10, f11, f12, f13, (androidx.compose.ui.platform.n2) obj);
            }
        }, null));
    }

    public static androidx.compose.ui.g0 l(androidx.compose.ui.g0 g0Var, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 0;
        }
        if ((i10 & 2) != 0) {
            f11 = 0;
        }
        if ((i10 & 4) != 0) {
            f12 = 0;
        }
        if ((i10 & 8) != 0) {
            f13 = 0;
        }
        return k(g0Var, f10, f11, f12, f13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(float f10, float f11, float f12, float f13, androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("absolutePadding");
        androidx.compose.foundation.g4.a(f12, androidx.compose.foundation.g4.a(f11, androidx.compose.foundation.g4.a(f10, n2Var.b(), "left", n2Var), "top", n2Var), "right", n2Var).c("bottom", androidx.compose.ui.unit.i.d(f13));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.a9
    public static final float n(@qd.l g8 g8Var, @qd.l androidx.compose.ui.unit.x xVar) {
        return xVar == androidx.compose.ui.unit.x.Ltr ? g8Var.c(xVar) : g8Var.b(xVar);
    }

    @androidx.compose.runtime.a9
    public static final float o(@qd.l g8 g8Var, @qd.l androidx.compose.ui.unit.x xVar) {
        return xVar == androidx.compose.ui.unit.x.Ltr ? g8Var.b(xVar) : g8Var.c(xVar);
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final g8 p(@qd.l g8 g8Var, @qd.l g8 g8Var2) {
        return new a(g8Var, g8Var2);
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 q(@qd.l androidx.compose.ui.g0 g0Var, @qd.l final g8 g8Var) {
        return g0Var.w3(new j8(g8Var, new Function1() { // from class: androidx.compose.foundation.layout.z7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return d8.r(g8Var, (androidx.compose.ui.platform.n2) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(g8 g8Var, androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("padding");
        n2Var.b().c("paddingValues", g8Var);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 s(@qd.l androidx.compose.ui.g0 g0Var, final float f10) {
        return g0Var.w3(new x7(f10, f10, f10, f10, true, new Function1() { // from class: androidx.compose.foundation.layout.c8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return d8.x(f10, (androidx.compose.ui.platform.n2) obj);
            }
        }, null));
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 t(@qd.l androidx.compose.ui.g0 g0Var, final float f10, final float f11) {
        return g0Var.w3(new x7(f10, f11, f10, f11, true, new Function1() { // from class: androidx.compose.foundation.layout.b8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return d8.y(f10, f11, (androidx.compose.ui.platform.n2) obj);
            }
        }, null));
    }

    public static androidx.compose.ui.g0 u(androidx.compose.ui.g0 g0Var, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 0;
        }
        if ((i10 & 2) != 0) {
            f11 = 0;
        }
        return t(g0Var, f10, f11);
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 v(@qd.l androidx.compose.ui.g0 g0Var, final float f10, final float f11, final float f12, final float f13) {
        return g0Var.w3(new x7(f10, f11, f12, f13, true, new Function1() { // from class: androidx.compose.foundation.layout.y7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return d8.z(f10, f11, f12, f13, (androidx.compose.ui.platform.n2) obj);
            }
        }, null));
    }

    public static androidx.compose.ui.g0 w(androidx.compose.ui.g0 g0Var, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 0;
        }
        if ((i10 & 2) != 0) {
            f11 = 0;
        }
        if ((i10 & 4) != 0) {
            f12 = 0;
        }
        if ((i10 & 8) != 0) {
            f13 = 0;
        }
        return v(g0Var, f10, f11, f12, f13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(float f10, androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("padding");
        n2Var.e(androidx.compose.ui.unit.i.d(f10));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(float f10, float f11, androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("padding");
        androidx.compose.foundation.g4.a(f10, n2Var.b(), "horizontal", n2Var).c("vertical", androidx.compose.ui.unit.i.d(f11));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(float f10, float f11, float f12, float f13, androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("padding");
        androidx.compose.foundation.g4.a(f12, androidx.compose.foundation.g4.a(f11, androidx.compose.foundation.g4.a(f10, n2Var.b(), "start", n2Var), "top", n2Var), "end", n2Var).c("bottom", androidx.compose.ui.unit.i.d(f13));
        return Unit.f107790a;
    }
}