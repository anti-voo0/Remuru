package androidx.compose.foundation.text;

import androidx.compose.foundation.text.y6;
import androidx.compose.ui.text.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextFieldDelegate.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/compose/foundation/text/y6;", "", "<init>", "()V", "a", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class y6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f16043a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f16044b = 0;

    /* JADX INFO: compiled from: TextFieldDelegate.kt */
    @Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010JE\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\n0\u00182\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\nH\u0001¢\u0006\u0004\b\u001a\u0010\u001bJO\u0010#\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010 \u001a\u00020\f2\u0006\u0010\"\u001a\u00020!H\u0001¢\u0006\u0004\b#\u0010$JG\u0010+\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b+\u0010,J/\u0010/\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020'2\u0006\u0010-\u001a\u00020\u001c2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020.H\u0001¢\u0006\u0004\b/\u00100JC\u00109\u001a\u00020\u000e2\f\u00103\u001a\b\u0012\u0004\u0012\u000202012\u0006\u00105\u001a\u0002042\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000e062\b\u00108\u001a\u0004\u0018\u00010'H\u0001¢\u0006\u0004\b9\u0010:JC\u0010=\u001a\u00020\u000e2\u0006\u0010<\u001a\u00020;2\u0006\u0010\u000b\u001a\u00020.2\u0006\u00105\u001a\u0002042\u0006\u0010\t\u001a\u00020\b2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000e06H\u0001¢\u0006\u0004\b=\u0010>JW\u0010E\u001a\u00020'2\u0006\u0010@\u001a\u00020?2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u00105\u001a\u0002042\u0006\u0010B\u001a\u00020A2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000e062\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u000e06H\u0001¢\u0006\u0004\bE\u0010FJW\u0010G\u001a\u00020'2\u0006\u0010@\u001a\u00020?2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u00105\u001a\u0002042\u0006\u0010B\u001a\u00020A2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000e062\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u000e06H\u0001¢\u0006\u0004\bG\u0010FJ3\u0010H\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020'2\u0006\u00105\u001a\u0002042\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000e06H\u0001¢\u0006\u0004\bH\u0010IJ\u001d\u0010M\u001a\u00020K2\u0006\u0010J\u001a\u00020\u00062\u0006\u0010L\u001a\u00020K¢\u0006\u0004\bM\u0010N¨\u0006O"}, d2 = {"Landroidx/compose/foundation/text/y6$a;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/z1;", "canvas", "Landroidx/compose/ui/text/t4;", "range", "Landroidx/compose/ui/text/input/m0;", "offsetMapping", "Landroidx/compose/ui/text/m4;", "textLayoutResult", "Landroidx/compose/ui/graphics/a4;", "paint", "", "e", "(Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/text/input/m0;Landroidx/compose/ui/text/m4;Landroidx/compose/ui/graphics/a4;)V", "Landroidx/compose/foundation/text/p6;", "textDelegate", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/unit/x;", "layoutDirection", "prevResultText", "Lkotlin/Triple;", "", "f", "(Landroidx/compose/foundation/text/p6;JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/text/m4;)Lkotlin/Triple;", "Landroidx/compose/ui/text/input/y0;", "value", "selectionPreviewHighlightRange", "deletionPreviewHighlightRange", "highlightPaint", "Landroidx/compose/ui/graphics/h2;", "selectionBackgroundColor", "d", "(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/text/input/y0;JJLandroidx/compose/ui/text/input/m0;Landroidx/compose/ui/text/m4;Landroidx/compose/ui/graphics/a4;J)V", "Landroidx/compose/ui/layout/j0;", "layoutCoordinates", "Landroidx/compose/ui/text/input/g1;", "textInputSession", "", "hasFocus", "h", "(Landroidx/compose/ui/text/input/y0;Landroidx/compose/foundation/text/p6;Landroidx/compose/ui/text/m4;Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/text/input/g1;ZLandroidx/compose/ui/text/input/m0;)V", "textFieldValue", "Landroidx/compose/foundation/text/r8;", "p", "(Landroidx/compose/ui/text/input/g1;Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/m0;Landroidx/compose/foundation/text/r8;)V", "", "Landroidx/compose/ui/text/input/j;", "ops", "Landroidx/compose/ui/text/input/m;", "editProcessor", "Lkotlin/Function1;", "onValueChange", "session", "k", "(Ljava/util/List;Landroidx/compose/ui/text/input/m;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/input/g1;)V", "Lo0/g;", "position", "o", "(JLandroidx/compose/foundation/text/r8;Landroidx/compose/ui/text/input/m;Landroidx/compose/ui/text/input/m0;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/text/input/a1;", "textInputService", "Landroidx/compose/ui/text/input/u;", "imeOptions", "Landroidx/compose/ui/text/input/t;", "onImeActionPerformed", "m", "(Landroidx/compose/ui/text/input/a1;Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/m;Landroidx/compose/ui/text/input/u;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/text/input/g1;", "l", "j", "(Landroidx/compose/ui/text/input/g1;Landroidx/compose/ui/text/input/m;Lkotlin/jvm/functions/Function1;)V", "compositionRange", "Landroidx/compose/ui/text/input/h1;", "transformed", "c", "(JLandroidx/compose/ui/text/input/h1;)Landroidx/compose/ui/text/input/h1;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldDelegate.kt\nandroidx/compose/foundation/text/TextFieldDelegate$Companion\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,455:1\n54#2:456\n59#2:458\n85#3:457\n90#3:459\n1#4:460\n640#5:461\n*S KotlinDebug\n*F\n+ 1 TextFieldDelegate.kt\nandroidx/compose/foundation/text/TextFieldDelegate$Companion\n*L\n111#1:456\n111#1:458\n111#1:457\n111#1:459\n150#1:461\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: androidx.compose.foundation.text.y6$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TextFieldDelegate.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C0131a implements Function1<androidx.compose.ui.graphics.v3, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.layout.j0 f16045a;

            C0131a(androidx.compose.ui.layout.j0 j0Var) {
                this.f16045a = j0Var;
            }

            public final void d(float[] fArr) {
                if (this.f16045a.z()) {
                    androidx.compose.ui.layout.k0.f(this.f16045a).E0(this.f16045a, fArr);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.graphics.v3 v3Var) {
                d(v3Var.A());
                return Unit.f107790a;
            }
        }

        private a() {
        }

        private final void e(androidx.compose.ui.graphics.z1 z1Var, long j10, androidx.compose.ui.text.input.m0 m0Var, androidx.compose.ui.text.m4 m4Var, androidx.compose.ui.graphics.a4 a4Var) {
            int iB = m0Var.b(androidx.compose.ui.text.t4.l(j10));
            int iB2 = m0Var.b(androidx.compose.ui.text.t4.k(j10));
            if (iB != iB2) {
                z1Var.K(m4Var.A(iB, iB2), a4Var);
            }
        }

        public static /* synthetic */ Triple g(a aVar, p6 p6Var, long j10, androidx.compose.ui.unit.x xVar, androidx.compose.ui.text.m4 m4Var, int i10, Object obj) {
            if ((i10 & 8) != 0) {
                m4Var = null;
            }
            return aVar.f(p6Var, j10, xVar, m4Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final androidx.compose.ui.unit.v i(p6 p6Var) {
            return androidx.compose.ui.unit.v.b(z6.b(p6Var.m(), p6Var.a(), p6Var.b(), null, 0, 24, null));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final Unit n(androidx.compose.ui.text.input.m mVar, Function1 function1, Ref.ObjectRef objectRef, List list) {
            y6.f16043a.k(list, mVar, function1, (androidx.compose.ui.text.input.g1) objectRef.f108336a);
            return Unit.f107790a;
        }

        @qd.l
        public final androidx.compose.ui.text.input.h1 c(long j10, @qd.l androidx.compose.ui.text.input.h1 h1Var) {
            int iB = h1Var.a().b(androidx.compose.ui.text.t4.n(j10));
            int iB2 = h1Var.a().b((int) (j10 & 4294967295L));
            int iMin = Math.min(iB, iB2);
            int iMax = Math.max(iB, iB2);
            f.b bVar = new f.b(h1Var.b());
            androidx.compose.ui.text.style.n.f37056b.getClass();
            bVar.g(new androidx.compose.ui.text.z3(0L, 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, androidx.compose.ui.text.style.n.f37059e, (androidx.compose.ui.graphics.h5) null, (androidx.compose.ui.text.z0) null, (androidx.compose.ui.graphics.drawscope.i) null, 61439, (DefaultConstructorMarker) null), iMin, iMax);
            return new androidx.compose.ui.text.input.h1(bVar.C(), h1Var.a());
        }

        @JvmStatic
        public final void d(@qd.l androidx.compose.ui.graphics.z1 z1Var, @qd.l androidx.compose.ui.text.input.y0 y0Var, long j10, long j11, @qd.l androidx.compose.ui.text.input.m0 m0Var, @qd.l androidx.compose.ui.text.m4 m4Var, @qd.l androidx.compose.ui.graphics.a4 a4Var, long j12) {
            long jM;
            if (!androidx.compose.ui.text.t4.h(j10)) {
                a4Var.R(j12);
                e(z1Var, j10, m0Var, m4Var, a4Var);
            } else if (!androidx.compose.ui.text.t4.h(j11)) {
                androidx.compose.ui.graphics.h2 h2VarN = androidx.compose.ui.graphics.h2.n(m4Var.l().m().t());
                if (h2VarN.M() == 16) {
                    h2VarN = null;
                }
                if (h2VarN != null) {
                    jM = h2VarN.M();
                } else {
                    androidx.compose.ui.graphics.h2.f32494b.getClass();
                    jM = androidx.compose.ui.graphics.h2.f32495c;
                }
                long j13 = jM;
                a4Var.R(androidx.compose.ui.graphics.h2.w(j13, androidx.compose.ui.graphics.h2.A(j13) * 0.2f, 0.0f, 0.0f, 0.0f, 14, null));
                e(z1Var, j11, m0Var, m4Var, a4Var);
            } else if (!androidx.compose.ui.text.t4.h(y0Var.l())) {
                a4Var.R(j12);
                e(z1Var, y0Var.l(), m0Var, m4Var, a4Var);
            }
            androidx.compose.ui.text.r4.f36982a.a(z1Var, m4Var);
        }

        @JvmStatic
        @qd.l
        public final Triple<Integer, Integer, androidx.compose.ui.text.m4> f(@qd.l p6 p6Var, long j10, @qd.l androidx.compose.ui.unit.x xVar, @qd.m androidx.compose.ui.text.m4 m4Var) {
            androidx.compose.ui.text.m4 m4VarO = p6Var.o(j10, xVar, m4Var);
            return new Triple<>(Integer.valueOf((int) (m4VarO.C() >> 32)), Integer.valueOf((int) (m4VarO.C() & 4294967295L)), m4VarO);
        }

        @JvmStatic
        public final void h(@qd.l androidx.compose.ui.text.input.y0 y0Var, @qd.l final p6 p6Var, @qd.l androidx.compose.ui.text.m4 m4Var, @qd.l androidx.compose.ui.layout.j0 j0Var, @qd.l androidx.compose.ui.text.input.g1 g1Var, boolean z10, @qd.l androidx.compose.ui.text.input.m0 m0Var) {
            if (z10) {
                g1Var.e(z6.c(m4Var, j0Var, m0Var.b(androidx.compose.ui.text.t4.k(y0Var.l())), new Function0() { // from class: androidx.compose.foundation.text.w6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return y6.a.i(p6Var);
                    }
                }));
            }
        }

        @JvmStatic
        public final void j(@qd.l androidx.compose.ui.text.input.g1 g1Var, @qd.l androidx.compose.ui.text.input.m mVar, @qd.l Function1<? super androidx.compose.ui.text.input.y0, Unit> function1) {
            function1.invoke(androidx.compose.ui.text.input.y0.h(mVar.i(), null, 0L, null, 3, null));
            g1Var.a();
        }

        @JvmStatic
        public final void k(@qd.l List<? extends androidx.compose.ui.text.input.j> list, @qd.l androidx.compose.ui.text.input.m mVar, @qd.l Function1<? super androidx.compose.ui.text.input.y0, Unit> function1, @qd.m androidx.compose.ui.text.input.g1 g1Var) {
            androidx.compose.ui.text.input.y0 y0VarB = mVar.b(list);
            if (g1Var != null) {
                g1Var.g(null, y0VarB);
            }
            function1.invoke(y0VarB);
        }

        @JvmStatic
        @qd.l
        public final androidx.compose.ui.text.input.g1 l(@qd.l androidx.compose.ui.text.input.a1 a1Var, @qd.l androidx.compose.ui.text.input.y0 y0Var, @qd.l androidx.compose.ui.text.input.m mVar, @qd.l androidx.compose.ui.text.input.u uVar, @qd.l Function1<? super androidx.compose.ui.text.input.y0, Unit> function1, @qd.l Function1<? super androidx.compose.ui.text.input.t, Unit> function12) {
            return m(a1Var, y0Var, mVar, uVar, function1, function12);
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [T, androidx.compose.ui.text.input.g1] */
        @JvmStatic
        @qd.l
        public final androidx.compose.ui.text.input.g1 m(@qd.l androidx.compose.ui.text.input.a1 a1Var, @qd.l androidx.compose.ui.text.input.y0 y0Var, @qd.l final androidx.compose.ui.text.input.m mVar, @qd.l androidx.compose.ui.text.input.u uVar, @qd.l final Function1<? super androidx.compose.ui.text.input.y0, Unit> function1, @qd.l Function1<? super androidx.compose.ui.text.input.t, Unit> function12) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? D = a1Var.d(y0Var, uVar, new Function1() { // from class: androidx.compose.foundation.text.x6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return y6.a.n(mVar, function1, objectRef, (List) obj);
                }
            }, function12);
            objectRef.f108336a = D;
            return D;
        }

        @JvmStatic
        public final void o(long j10, @qd.l r8 r8Var, @qd.l androidx.compose.ui.text.input.m mVar, @qd.l androidx.compose.ui.text.input.m0 m0Var, @qd.l Function1<? super androidx.compose.ui.text.input.y0, Unit> function1) {
            int iA = m0Var.a(r8.h(r8Var, j10, false, 2, null));
            function1.invoke(androidx.compose.ui.text.input.y0.h(mVar.i(), null, androidx.compose.ui.text.u4.b(iA, iA), null, 5, null));
        }

        @JvmStatic
        public final void p(@qd.l androidx.compose.ui.text.input.g1 g1Var, @qd.l androidx.compose.ui.text.input.y0 y0Var, @qd.l androidx.compose.ui.text.input.m0 m0Var, @qd.l r8 r8Var) {
            androidx.compose.ui.layout.j0 j0VarB;
            androidx.compose.ui.layout.j0 j0VarC = r8Var.c();
            if (j0VarC == null || !j0VarC.z() || (j0VarB = r8Var.b()) == null) {
                return;
            }
            g1Var.h(y0Var, m0Var, r8Var.i(), new C0131a(j0VarC), androidx.compose.foundation.text.selection.i3.q(j0VarC), j0VarC.c0(j0VarB, false));
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @JvmStatic
    public static final void a(@qd.l androidx.compose.ui.graphics.z1 z1Var, @qd.l androidx.compose.ui.text.input.y0 y0Var, long j10, long j11, @qd.l androidx.compose.ui.text.input.m0 m0Var, @qd.l androidx.compose.ui.text.m4 m4Var, @qd.l androidx.compose.ui.graphics.a4 a4Var, long j12) {
        f16043a.d(z1Var, y0Var, j10, j11, m0Var, m4Var, a4Var, j12);
    }

    @JvmStatic
    @qd.l
    public static final Triple<Integer, Integer, androidx.compose.ui.text.m4> b(@qd.l p6 p6Var, long j10, @qd.l androidx.compose.ui.unit.x xVar, @qd.m androidx.compose.ui.text.m4 m4Var) {
        return f16043a.f(p6Var, j10, xVar, m4Var);
    }

    @JvmStatic
    public static final void c(@qd.l androidx.compose.ui.text.input.y0 y0Var, @qd.l p6 p6Var, @qd.l androidx.compose.ui.text.m4 m4Var, @qd.l androidx.compose.ui.layout.j0 j0Var, @qd.l androidx.compose.ui.text.input.g1 g1Var, boolean z10, @qd.l androidx.compose.ui.text.input.m0 m0Var) {
        f16043a.h(y0Var, p6Var, m4Var, j0Var, g1Var, z10, m0Var);
    }

    @JvmStatic
    public static final void d(@qd.l androidx.compose.ui.text.input.g1 g1Var, @qd.l androidx.compose.ui.text.input.m mVar, @qd.l Function1<? super androidx.compose.ui.text.input.y0, Unit> function1) {
        f16043a.j(g1Var, mVar, function1);
    }

    @JvmStatic
    public static final void e(@qd.l List<? extends androidx.compose.ui.text.input.j> list, @qd.l androidx.compose.ui.text.input.m mVar, @qd.l Function1<? super androidx.compose.ui.text.input.y0, Unit> function1, @qd.m androidx.compose.ui.text.input.g1 g1Var) {
        f16043a.k(list, mVar, function1, g1Var);
    }

    @JvmStatic
    @qd.l
    public static final androidx.compose.ui.text.input.g1 f(@qd.l androidx.compose.ui.text.input.a1 a1Var, @qd.l androidx.compose.ui.text.input.y0 y0Var, @qd.l androidx.compose.ui.text.input.m mVar, @qd.l androidx.compose.ui.text.input.u uVar, @qd.l Function1<? super androidx.compose.ui.text.input.y0, Unit> function1, @qd.l Function1<? super androidx.compose.ui.text.input.t, Unit> function12) {
        return f16043a.m(a1Var, y0Var, mVar, uVar, function1, function12);
    }

    @JvmStatic
    @qd.l
    public static final androidx.compose.ui.text.input.g1 g(@qd.l androidx.compose.ui.text.input.a1 a1Var, @qd.l androidx.compose.ui.text.input.y0 y0Var, @qd.l androidx.compose.ui.text.input.m mVar, @qd.l androidx.compose.ui.text.input.u uVar, @qd.l Function1<? super androidx.compose.ui.text.input.y0, Unit> function1, @qd.l Function1<? super androidx.compose.ui.text.input.t, Unit> function12) {
        return f16043a.m(a1Var, y0Var, mVar, uVar, function1, function12);
    }

    @JvmStatic
    public static final void h(long j10, @qd.l r8 r8Var, @qd.l androidx.compose.ui.text.input.m mVar, @qd.l androidx.compose.ui.text.input.m0 m0Var, @qd.l Function1<? super androidx.compose.ui.text.input.y0, Unit> function1) {
        f16043a.o(j10, r8Var, mVar, m0Var, function1);
    }

    @JvmStatic
    public static final void i(@qd.l androidx.compose.ui.text.input.g1 g1Var, @qd.l androidx.compose.ui.text.input.y0 y0Var, @qd.l androidx.compose.ui.text.input.m0 m0Var, @qd.l r8 r8Var) {
        f16043a.p(g1Var, y0Var, m0Var, r8Var);
    }
}