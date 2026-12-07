package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.h6;
import androidx.compose.foundation.text.selection.w0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectionAdjustment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bà\u0080\u0001\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/text/selection/c1;", "", "Landroidx/compose/foundation/text/selection/f2;", "layout", "Landroidx/compose/foundation/text/selection/w0;", "a", "(Landroidx/compose/foundation/text/selection/f2;)Landroidx/compose/foundation/text/selection/w0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f15314a = a.f15315a;

    /* JADX INFO: compiled from: SelectionAdjustment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\b¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/text/selection/c1$a;", "", "<init>", "()V", "Landroidx/compose/foundation/text/selection/c1;", "b", "Landroidx/compose/foundation/text/selection/c1;", "m", "()Landroidx/compose/foundation/text/selection/c1;", "None", "c", "k", "Character", "d", "o", "Word", "e", "n", "Paragraph", "f", "l", "CharacterWithWordAccelerate", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f15315a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private static final c1 f15316b = new x0();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private static final c1 f15317c = new y0();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private static final c1 f15318d = new z0();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private static final c1 f15319e = new a1();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        private static final c1 f15320f = new b1();

        /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.c1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SelectionAdjustment.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C0128a implements n {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0128a f15321a = new C0128a();

            C0128a() {
            }

            @Override // androidx.compose.foundation.text.selection.n
            public final long a(u0 u0Var, int i10) {
                return h6.c(u0Var.c(), i10);
            }
        }

        /* JADX INFO: compiled from: SelectionAdjustment.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class b implements n {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final b f15322a = new b();

            b() {
            }

            @Override // androidx.compose.foundation.text.selection.n
            public final long a(u0 u0Var, int i10) {
                return u0Var.k().D(i10);
            }
        }

        private a() {
        }

        public static w0 b(f2 f2Var) {
            return f1.e(f2Var, C0128a.f15321a);
        }

        public static w0 e(f2 f2Var) {
            return f1.e(f2Var, b.f15322a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final w0 f(f2 f2Var) {
            return f1.h(f15316b.a(f2Var), f2Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final w0 g(f2 f2Var) {
            w0.a aVarF;
            w0.a aVarL;
            w0.a aVarH;
            w0.a aVarF2;
            w0 w0VarE = f2Var.e();
            if (w0VarE == null) {
                return f15318d.a(f2Var);
            }
            if (f2Var.a()) {
                aVarF = w0VarE.h();
                aVarL = f1.l(f2Var, f2Var.h(), aVarF);
                aVarF2 = w0VarE.f();
                aVarH = aVarL;
            } else {
                aVarF = w0VarE.f();
                aVarL = f1.l(f2Var, f2Var.g(), aVarF);
                aVarH = w0VarE.h();
                aVarF2 = aVarL;
            }
            if (Intrinsics.g(aVarL, aVarF)) {
                return w0VarE;
            }
            return f1.h(new w0(aVarH, aVarF2, f2Var.d() == p.CROSSED || (f2Var.d() == p.COLLAPSED && aVarH.g() > aVarF2.g())), f2Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final w0 h(f2 f2Var) {
            return new w0(f2Var.h().a(f2Var.h().g()), f2Var.g().a(f2Var.g().e()), f2Var.d() == p.CROSSED);
        }

        private static final w0 i(f2 f2Var) {
            return f1.e(f2Var, C0128a.f15321a);
        }

        private static final w0 j(f2 f2Var) {
            return f1.e(f2Var, b.f15322a);
        }

        @qd.l
        public final c1 k() {
            return f15317c;
        }

        @qd.l
        public final c1 l() {
            return f15320f;
        }

        @qd.l
        public final c1 m() {
            return f15316b;
        }

        @qd.l
        public final c1 n() {
            return f15319e;
        }

        @qd.l
        public final c1 o() {
            return f15318d;
        }
    }

    @qd.l
    w0 a(@qd.l f2 f2Var);
}