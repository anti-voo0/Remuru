package androidx.compose.material3;

import androidx.compose.foundation.text.input.p;
import androidx.compose.material3.v40;
import androidx.compose.ui.g0;
import androidx.compose.ui.i0;
import androidx.profileinstaller.n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SecureTextField.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u008f\u0003\u00101\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2 \b\u0002\u0010\u000f\u001a\u001a\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0011\u001a\u000f\u0012\u0004\u0012\u00020\f\u0018\u00010\u0010¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u0012\u001a\u000f\u0012\u0004\u0012\u00020\f\u0018\u00010\u0010¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u0013\u001a\u000f\u0012\u0004\u0012\u00020\f\u0018\u00010\u0010¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u0014\u001a\u000f\u0012\u0004\u0012\u00020\f\u0018\u00010\u0010¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u0015\u001a\u000f\u0012\u0004\u0012\u00020\f\u0018\u00010\u0010¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\f\u0018\u00010\u0010¢\u0006\u0002\b\r2\b\b\u0002\u0010\u0017\u001a\u00020\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 28\b\u0002\u0010(\u001a2\u0012\u0004\u0012\u00020#\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010$0\u0010¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\f\u0018\u00010\"¢\u0006\u0002\b\u000e2\b\b\u0002\u0010*\u001a\u00020)2\b\b\u0002\u0010,\u001a\u00020+2\b\b\u0002\u0010.\u001a\u00020-2\n\b\u0002\u00100\u001a\u0004\u0018\u00010/H\u0007¢\u0006\u0004\b1\u00102\u001a\u008f\u0003\u00103\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2 \b\u0002\u0010\u000f\u001a\u001a\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0011\u001a\u000f\u0012\u0004\u0012\u00020\f\u0018\u00010\u0010¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u0012\u001a\u000f\u0012\u0004\u0012\u00020\f\u0018\u00010\u0010¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u0013\u001a\u000f\u0012\u0004\u0012\u00020\f\u0018\u00010\u0010¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u0014\u001a\u000f\u0012\u0004\u0012\u00020\f\u0018\u00010\u0010¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u0015\u001a\u000f\u0012\u0004\u0012\u00020\f\u0018\u00010\u0010¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\f\u0018\u00010\u0010¢\u0006\u0002\b\r2\b\b\u0002\u0010\u0017\u001a\u00020\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 28\b\u0002\u0010(\u001a2\u0012\u0004\u0012\u00020#\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010$0\u0010¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\f\u0018\u00010\"¢\u0006\u0002\b\u000e2\b\b\u0002\u0010*\u001a\u00020)2\b\b\u0002\u0010,\u001a\u00020+2\b\b\u0002\u0010.\u001a\u00020-2\n\b\u0002\u00100\u001a\u0004\u0018\u00010/H\u0007¢\u0006\u0004\b3\u00102\"\u0014\u00106\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105\"\u0014\u00109\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0006\n\u0004\b7\u00108¨\u0006:"}, d2 = {"Landroidx/compose/foundation/text/input/q;", "state", "Landroidx/compose/ui/g0;", "modifier", "", "enabled", "Landroidx/compose/ui/text/v4;", "textStyle", "Landroidx/compose/material3/v40;", "labelPosition", "Lkotlin/Function1;", "Landroidx/compose/material3/w40;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "label", "Lkotlin/Function0;", "placeholder", "leadingIcon", "trailingIcon", "prefix", "suffix", "supportingText", "isError", "Landroidx/compose/foundation/text/input/c;", "inputTransformation", "Landroidx/compose/foundation/text/input/u;", "textObfuscationMode", "", "textObfuscationCharacter", "Landroidx/compose/foundation/text/m5;", "keyboardOptions", "Landroidx/compose/foundation/text/input/f;", "onKeyboardAction", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/e;", "Landroidx/compose/ui/text/m4;", "Lkotlin/ParameterName;", "name", "getResult", "onTextLayout", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/material3/j40;", "colors", "Landroidx/compose/foundation/layout/g8;", "contentPadding", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "e", "(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/text/v4;Landroidx/compose/material3/v40;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/text/input/c;ICLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;IIII)V", "c", "a", "Landroidx/compose/foundation/text/m5;", "SecureTextFieldKeyboardOptions", "b", "C", "DefaultObfuscationCharacter", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSecureTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SecureTextField.kt\nandroidx/compose/material3/SecureTextFieldKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,394:1\n75#2:395\n75#2:404\n1282#3,6:396\n1282#3,6:405\n646#4:402\n635#4:403\n646#4:411\n635#4:412\n*S KotlinDebug\n*F\n+ 1 SecureTextField.kt\nandroidx/compose/material3/SecureTextFieldKt\n*L\n131#1:395\n296#1:404\n158#1:396,6\n318#1:405,6\n161#1:402\n161#1:403\n321#1:411\n321#1:412\n*E\n"})
public final class dw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.text.m5 f21462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char f21463b = 8226;

    /* JADX INFO: compiled from: SecureTextField.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSecureTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SecureTextField.kt\nandroidx/compose/material3/SecureTextFieldKt$OutlinedSecureTextField$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n*L\n1#1,394:1\n1282#2,6:395\n51#3:401\n*S KotlinDebug\n*F\n+ 1 SecureTextField.kt\nandroidx/compose/material3/SecureTextFieldKt$OutlinedSecureTextField$1\n*L\n337#1:395,6\n343#1:401\n*E\n"})
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f21464a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function3<w40, androidx.compose.runtime.h0, Integer, Unit> f21465b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ v40 f21466c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f21467d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ j40 f21468e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.q f21469f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f21470g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f21471h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21472i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21473j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21474k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21475l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21476m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21477n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.g8 f21478o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.c f21479p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.text.v4 f21480q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.m5 f21481r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.f f21482s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.ui.unit.e, Function0<androidx.compose.ui.text.m4>, Unit> f21483t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ int f21484u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ char f21485v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f21486w;

        /* JADX INFO: renamed from: androidx.compose.material3.dw$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SecureTextField.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0159a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ boolean f21487a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f21488b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.interaction.j f21489c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ j40 f21490d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.graphics.j5 f21491e;

            C0159a(boolean z10, boolean z11, androidx.compose.foundation.interaction.j jVar, j40 j40Var, androidx.compose.ui.graphics.j5 j5Var) {
                this.f21487a = z10;
                this.f21488b = z11;
                this.f21489c = jVar;
                this.f21490d = j40Var;
                this.f21491e = j5Var;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-1406782897, i10, -1, "androidx.compose.material3.OutlinedSecureTextField.<anonymous>.<anonymous> (SecureTextField.kt:376)");
                }
                nq.f25238a.d(this.f21487a, this.f21488b, this.f21489c, null, this.f21490d, this.f21491e, 0.0f, 0.0f, h0Var, 100663296, 200);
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
        a(androidx.compose.ui.g0 g0Var, Function3<? super w40, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, v40 v40Var, boolean z10, j40 j40Var, androidx.compose.foundation.text.input.q qVar, boolean z11, androidx.compose.foundation.interaction.j jVar, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26, androidx.compose.foundation.layout.g8 g8Var, androidx.compose.foundation.text.input.c cVar, androidx.compose.ui.text.v4 v4Var, androidx.compose.foundation.text.m5 m5Var, androidx.compose.foundation.text.input.f fVar, Function2<? super androidx.compose.ui.unit.e, ? super Function0<androidx.compose.ui.text.m4>, Unit> function27, int i10, char c10, androidx.compose.ui.graphics.j5 j5Var) {
            this.f21464a = g0Var;
            this.f21465b = function3;
            this.f21466c = v40Var;
            this.f21467d = z10;
            this.f21468e = j40Var;
            this.f21469f = qVar;
            this.f21470g = z11;
            this.f21471h = jVar;
            this.f21472i = function2;
            this.f21473j = function22;
            this.f21474k = function23;
            this.f21475l = function24;
            this.f21476m = function25;
            this.f21477n = function26;
            this.f21478o = g8Var;
            this.f21479p = cVar;
            this.f21480q = v4Var;
            this.f21481r = m5Var;
            this.f21482s = fVar;
            this.f21483t = function27;
            this.f21484u = i10;
            this.f21485v = c10;
            this.f21486w = j5Var;
        }

        public static Unit d(androidx.compose.ui.semantics.k0 k0Var) {
            return Unit.f107790a;
        }

        private static final Unit h(androidx.compose.ui.semantics.k0 k0Var) {
            return Unit.f107790a;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void e(androidx.compose.runtime.h0 h0Var, int i10) {
            androidx.compose.ui.g0 g0VarW;
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1147500080, i10, -1, "androidx.compose.material3.OutlinedSecureTextField.<anonymous> (SecureTextField.kt:327)");
            }
            androidx.compose.ui.g0 g0Var = this.f21464a;
            if (this.f21465b == null || (this.f21466c instanceof v40.a)) {
                h0Var.N(1530795410);
                h0Var.J();
                g0VarW = androidx.compose.ui.g0.O;
            } else {
                h0Var.N(1530411723);
                g0.a aVar = androidx.compose.ui.g0.O;
                Object objR0 = h0Var.r0();
                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = new cw();
                    h0Var.h0(objR0);
                }
                g0VarW = androidx.compose.foundation.layout.d8.w(androidx.compose.ui.semantics.y.e(aVar, true, (Function1) objR0), 0.0f, androidx.compose.material3.internal.b4.N(h0Var, 0), 0.0f, 0.0f, 13, null);
                h0Var.J();
            }
            androidx.compose.ui.g0 g0VarA = androidx.compose.material3.internal.b4.A(g0Var.w3(g0VarW), this.f21467d, androidx.compose.material3.internal.m3.b(i0.c.f33540d, h0Var, 0));
            nq nqVar = nq.f25238a;
            androidx.compose.ui.g0 g0VarA2 = androidx.compose.foundation.layout.u9.a(g0VarA, nqVar.r(), nqVar.q());
            androidx.compose.ui.graphics.l5 l5Var = new androidx.compose.ui.graphics.l5(this.f21468e.f(this.f21467d), null);
            androidx.compose.foundation.text.input.q qVar = this.f21469f;
            boolean z10 = this.f21470g;
            p.c cVar = p.c.f14630b;
            androidx.compose.foundation.interaction.j jVar = this.f21471h;
            v40 v40Var = this.f21466c;
            Function3<w40, androidx.compose.runtime.h0, Integer, Unit> function3 = this.f21465b;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f21472i;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function22 = this.f21473j;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function23 = this.f21474k;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function24 = this.f21475l;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function25 = this.f21476m;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function26 = this.f21477n;
            boolean z11 = this.f21467d;
            j40 j40Var = this.f21468e;
            androidx.compose.foundation.text.v.i(this.f21469f, g0VarA2, this.f21470g, false, this.f21479p, this.f21480q, this.f21481r, this.f21482s, this.f21483t, this.f21471h, l5Var, nqVar.n(qVar, z10, cVar, null, jVar, v40Var, function3, function2, function22, function23, function24, function25, function26, z11, j40Var, this.f21478o, androidx.compose.runtime.internal.a0.e(-1406782897, true, new C0159a(z10, z11, jVar, j40Var, this.f21486w), h0Var, 54), h0Var, 3456, 14155776, 0), this.f21484u, this.f21485v, h0Var, 0, 0, 8);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            e(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SecureTextField.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSecureTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SecureTextField.kt\nandroidx/compose/material3/SecureTextFieldKt$SecureTextField$1\n+ 2 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n*L\n1#1,394:1\n51#2:395\n*S KotlinDebug\n*F\n+ 1 SecureTextField.kt\nandroidx/compose/material3/SecureTextFieldKt$SecureTextField$1\n*L\n172#1:395\n*E\n"})
    static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f21492a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f21493b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ j40 f21494c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.q f21495d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f21496e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f21497f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ v40 f21498g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function3<w40, androidx.compose.runtime.h0, Integer, Unit> f21499h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21500i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21501j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21502k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21503l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21504m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21505n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.g8 f21506o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.c f21507p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.text.v4 f21508q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.m5 f21509r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.f f21510s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.ui.unit.e, Function0<androidx.compose.ui.text.m4>, Unit> f21511t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ int f21512u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ char f21513v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f21514w;

        /* JADX INFO: compiled from: SecureTextField.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ boolean f21515a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f21516b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.interaction.j f21517c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ j40 f21518d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.graphics.j5 f21519e;

            a(boolean z10, boolean z11, androidx.compose.foundation.interaction.j jVar, j40 j40Var, androidx.compose.ui.graphics.j5 j5Var) {
                this.f21515a = z10;
                this.f21516b = z11;
                this.f21517c = jVar;
                this.f21518d = j40Var;
                this.f21519e = j5Var;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-43781811, i10, -1, "androidx.compose.material3.SecureTextField.<anonymous>.<anonymous> (SecureTextField.kt:205)");
                }
                n40.f25086a.d(this.f21515a, this.f21516b, this.f21517c, null, this.f21518d, this.f21519e, 0.0f, 0.0f, h0Var, 100663296, 200);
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
        b(androidx.compose.ui.g0 g0Var, boolean z10, j40 j40Var, androidx.compose.foundation.text.input.q qVar, boolean z11, androidx.compose.foundation.interaction.j jVar, v40 v40Var, Function3<? super w40, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26, androidx.compose.foundation.layout.g8 g8Var, androidx.compose.foundation.text.input.c cVar, androidx.compose.ui.text.v4 v4Var, androidx.compose.foundation.text.m5 m5Var, androidx.compose.foundation.text.input.f fVar, Function2<? super androidx.compose.ui.unit.e, ? super Function0<androidx.compose.ui.text.m4>, Unit> function27, int i10, char c10, androidx.compose.ui.graphics.j5 j5Var) {
            this.f21492a = g0Var;
            this.f21493b = z10;
            this.f21494c = j40Var;
            this.f21495d = qVar;
            this.f21496e = z11;
            this.f21497f = jVar;
            this.f21498g = v40Var;
            this.f21499h = function3;
            this.f21500i = function2;
            this.f21501j = function22;
            this.f21502k = function23;
            this.f21503l = function24;
            this.f21504m = function25;
            this.f21505n = function26;
            this.f21506o = g8Var;
            this.f21507p = cVar;
            this.f21508q = v4Var;
            this.f21509r = m5Var;
            this.f21510s = fVar;
            this.f21511t = function27;
            this.f21512u = i10;
            this.f21513v = c10;
            this.f21514w = j5Var;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-2072926674, i10, -1, "androidx.compose.material3.SecureTextField.<anonymous> (SecureTextField.kt:167)");
            }
            androidx.compose.ui.g0 g0VarA = androidx.compose.material3.internal.b4.A(this.f21492a, this.f21493b, androidx.compose.material3.internal.m3.b(i0.c.f33540d, h0Var, 0));
            n40 n40Var = n40.f25086a;
            androidx.compose.ui.g0 g0VarA2 = androidx.compose.foundation.layout.u9.a(g0VarA, n40Var.x(), n40Var.w());
            androidx.compose.ui.graphics.l5 l5Var = new androidx.compose.ui.graphics.l5(this.f21494c.f(this.f21493b), null);
            androidx.compose.foundation.text.input.q qVar = this.f21495d;
            boolean z10 = this.f21496e;
            p.c cVar = p.c.f14630b;
            androidx.compose.foundation.interaction.j jVar = this.f21497f;
            v40 v40Var = this.f21498g;
            Function3<w40, androidx.compose.runtime.h0, Integer, Unit> function3 = this.f21499h;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f21500i;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function22 = this.f21501j;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function23 = this.f21502k;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function24 = this.f21503l;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function25 = this.f21504m;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function26 = this.f21505n;
            boolean z11 = this.f21493b;
            j40 j40Var = this.f21494c;
            androidx.compose.foundation.text.v.i(this.f21495d, g0VarA2, this.f21496e, false, this.f21507p, this.f21508q, this.f21509r, this.f21510s, this.f21511t, this.f21497f, l5Var, n40Var.p(qVar, z10, cVar, null, jVar, v40Var, function3, function2, function22, function23, function24, function25, function26, z11, j40Var, this.f21506o, androidx.compose.runtime.internal.a0.e(-43781811, true, new a(z10, z11, jVar, j40Var, this.f21514w), h0Var, 54), h0Var, 3456, 14155776, 0), this.f21512u, this.f21513v, h0Var, 0, 0, 8);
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

    static {
        Boolean bool = Boolean.FALSE;
        androidx.compose.ui.text.input.b0.f36631b.getClass();
        f21462a = new androidx.compose.foundation.text.m5(0, bool, androidx.compose.ui.text.input.b0.f36639j, 0, (androidx.compose.ui.text.input.p0) null, (Boolean) null, (a1.e) null, org.objectweb.asm.w.f117675h2, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:365:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0116  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(@qd.l final androidx.compose.foundation.text.input.q qVar, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m androidx.compose.ui.text.v4 v4Var, @qd.m v40 v40Var, @qd.m Function3<? super w40, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26, boolean z11, @qd.m androidx.compose.foundation.text.input.c cVar, int i10, char c10, @qd.m androidx.compose.foundation.text.m5 m5Var, @qd.m androidx.compose.foundation.text.input.f fVar, @qd.m Function2<? super androidx.compose.ui.unit.e, ? super Function0<androidx.compose.ui.text.m4>, Unit> function27, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m j40 j40Var, @qd.m androidx.compose.foundation.layout.g8 g8Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12, final int i13, final int i14) {
        androidx.compose.foundation.text.input.q qVar2;
        int i15;
        androidx.compose.ui.g0 g0Var2;
        int i16;
        boolean z12;
        androidx.compose.ui.text.v4 v4Var2;
        v40 bVar;
        int i17;
        Function3<? super w40, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32;
        int i18;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29;
        final boolean z13;
        final int i40;
        final char c11;
        final androidx.compose.foundation.text.m5 m5Var2;
        final androidx.compose.foundation.text.input.f fVar2;
        final Function2<? super androidx.compose.ui.unit.e, ? super Function0<androidx.compose.ui.text.m4>, Unit> function210;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final j40 j40Var2;
        final androidx.compose.foundation.layout.g8 g8Var2;
        final androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.h0 h0Var2;
        final boolean z14;
        final androidx.compose.ui.text.v4 v4Var3;
        final v40 v40Var2;
        final Function3<? super w40, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33;
        final androidx.compose.ui.g0 g0Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function212;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function213;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function214;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function215;
        final androidx.compose.foundation.text.input.c cVar2;
        androidx.compose.runtime.o7 o7VarC0;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function216;
        int iB;
        androidx.compose.ui.graphics.j5 j5VarS;
        v40 v40Var3;
        androidx.compose.ui.g0 g0Var4;
        int i41;
        androidx.compose.ui.graphics.j5 j5Var3;
        char c12;
        androidx.compose.foundation.text.input.c cVar3;
        androidx.compose.foundation.text.m5 m5Var3;
        androidx.compose.foundation.text.input.f fVar3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function217;
        Function2<? super androidx.compose.ui.unit.e, ? super Function0<androidx.compose.ui.text.m4>, Unit> function218;
        int i42;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function219;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function220;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function221;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function222;
        j40 j40VarJ;
        androidx.compose.foundation.layout.g8 g8VarM;
        androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.foundation.interaction.j jVar4;
        int i43;
        int i44;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-273370384);
        if ((i14 & 1) != 0) {
            i15 = i11 | 6;
            qVar2 = qVar;
        } else {
            qVar2 = qVar;
            if ((i11 & 6) == 0) {
                i15 = (h0VarA0.M(qVar2) ? 4 : 2) | i11;
            } else {
                i15 = i11;
            }
        }
        int i45 = i14 & 2;
        if (i45 != 0) {
            i15 |= 48;
        } else {
            if ((i11 & 48) == 0) {
                g0Var2 = g0Var;
                i15 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i16 = i14 & 4;
            if (i16 == 0) {
                i15 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                    z12 = z10;
                    i15 |= h0VarA0.P(z12) ? 256 : 128;
                }
                if ((i11 & 3072) == 0) {
                    if ((i14 & 8) == 0) {
                        v4Var2 = v4Var;
                        if (h0VarA0.M(v4Var2)) {
                            i44 = 2048;
                        }
                        i15 |= i44;
                    } else {
                        v4Var2 = v4Var;
                    }
                    i44 = 1024;
                    i15 |= i44;
                } else {
                    v4Var2 = v4Var;
                }
                int i46 = 8192;
                if ((i11 & 24576) == 0) {
                    if ((i14 & 16) == 0) {
                        bVar = v40Var;
                        if (h0VarA0.M(bVar)) {
                            i43 = 16384;
                        }
                        i15 |= i43;
                    } else {
                        bVar = v40Var;
                    }
                    i43 = 8192;
                    i15 |= i43;
                } else {
                    bVar = v40Var;
                }
                i17 = i14 & 32;
                if (i17 != 0) {
                    i15 |= n.c.f61245m;
                    function32 = function3;
                } else {
                    function32 = function3;
                    if ((i11 & n.c.f61245m) == 0) {
                        i15 |= h0VarA0.t0(function32) ? 131072 : 65536;
                    }
                }
                i18 = i14 & 64;
                if (i18 != 0) {
                    i15 |= 1572864;
                    function28 = function2;
                } else {
                    function28 = function2;
                    if ((i11 & 1572864) == 0) {
                        i15 |= h0VarA0.t0(function28) ? 1048576 : 524288;
                    }
                }
                i19 = i14 & 128;
                if (i19 != 0) {
                    i15 |= 12582912;
                } else if ((i11 & 12582912) == 0) {
                    i15 |= h0VarA0.t0(function22) ? 8388608 : 4194304;
                }
                i20 = i14 & 256;
                if (i20 != 0) {
                    i15 |= 100663296;
                } else {
                    if ((i11 & 100663296) == 0) {
                        i21 = i20;
                        i15 |= h0VarA0.t0(function23) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    i22 = i14 & 512;
                    if (i22 == 0) {
                        i15 |= 805306368;
                    } else {
                        if ((i11 & 805306368) == 0) {
                            i23 = i22;
                            i15 |= h0VarA0.t0(function24) ? 536870912 : 268435456;
                        }
                        i24 = i14 & 1024;
                        if (i24 != 0) {
                            i26 = i12 | 6;
                            i25 = i24;
                        } else if ((i12 & 6) == 0) {
                            i25 = i24;
                            i26 = i12 | (h0VarA0.t0(function25) ? 4 : 2);
                        } else {
                            i25 = i24;
                            i26 = i12;
                        }
                        i27 = i14 & 2048;
                        if (i27 != 0) {
                            i26 |= 48;
                            i28 = i27;
                        } else if ((i12 & 48) == 0) {
                            i28 = i27;
                            i26 |= h0VarA0.t0(function26) ? 32 : 16;
                        } else {
                            i28 = i27;
                        }
                        int i47 = i26;
                        i29 = i14 & 4096;
                        if (i29 != 0) {
                            i30 = i47 | androidx.media3.exoplayer.i5.R0;
                        } else {
                            int i48 = i47;
                            if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                                i48 |= h0VarA0.P(z11) ? 256 : 128;
                            }
                            i30 = i48;
                        }
                        i31 = i14 & 8192;
                        if (i31 == 0) {
                            i32 = i30;
                            if ((i12 & 3072) == 0) {
                                i32 |= h0VarA0.M(cVar) ? 2048 : 1024;
                            }
                            if ((i12 & 24576) == 0) {
                                if ((i14 & 16384) == 0 && h0VarA0.T(i10)) {
                                    i46 = 16384;
                                }
                                i32 |= i46;
                            }
                            i33 = i14 & 32768;
                            if (i33 == 0) {
                                i32 |= n.c.f61245m;
                            } else if ((i12 & n.c.f61245m) == 0) {
                                i32 |= h0VarA0.W(c10) ? 131072 : 65536;
                            }
                            i34 = i14 & 65536;
                            if (i34 == 0) {
                                i32 |= 1572864;
                            } else if ((i12 & 1572864) == 0) {
                                i32 |= h0VarA0.M(m5Var) ? 1048576 : 524288;
                            }
                            i35 = i14 & 131072;
                            if (i35 == 0) {
                                i32 |= 12582912;
                            } else if ((i12 & 12582912) == 0) {
                                i32 |= h0VarA0.M(fVar) ? 8388608 : 4194304;
                            }
                            i36 = i14 & 262144;
                            if (i36 == 0) {
                                i32 |= 100663296;
                            } else if ((i12 & 100663296) == 0) {
                                i32 |= h0VarA0.t0(function27) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                            }
                            if ((i12 & 805306368) == 0) {
                                i32 |= ((i14 & 524288) == 0 && h0VarA0.M(j5Var)) ? 536870912 : 268435456;
                            }
                            if ((i13 & 6) != 0) {
                                i37 = i13 | (((i14 & 1048576) == 0 && h0VarA0.M(j40Var)) ? 4 : 2);
                            } else {
                                i37 = i13;
                            }
                            if ((i13 & 48) == 0) {
                                i37 |= ((i14 & 2097152) == 0 && h0VarA0.M(g8Var)) ? 32 : 16;
                            }
                            int i49 = i37;
                            i38 = i14 & 4194304;
                            if (i38 == 0) {
                                i39 = i49 | androidx.media3.exoplayer.i5.R0;
                            } else if ((i13 & androidx.media3.exoplayer.i5.R0) == 0) {
                                i39 = i49 | (h0VarA0.M(jVar) ? 256 : 128);
                            } else {
                                i39 = i49;
                            }
                            if (h0VarA0.r(((i15 & 306783379) != 306783378 && (i32 & 306783379) == 306783378 && (i39 & org.objectweb.asm.w.H2) == 146) ? false : true, i15 & 1)) {
                                h0VarA0.E();
                                function29 = function23;
                                z13 = z11;
                                i40 = i10;
                                c11 = c10;
                                m5Var2 = m5Var;
                                fVar2 = fVar;
                                function210 = function27;
                                j5Var2 = j5Var;
                                j40Var2 = j40Var;
                                g8Var2 = g8Var;
                                jVar2 = jVar;
                                h0Var2 = h0VarA0;
                                z14 = z12;
                                v4Var3 = v4Var2;
                                v40Var2 = bVar;
                                function33 = function32;
                                g0Var3 = g0Var2;
                                function211 = function28;
                                function212 = function22;
                                function213 = function24;
                                function214 = function25;
                                function215 = function26;
                                cVar2 = cVar;
                            } else {
                                h0VarA0.u0();
                                if ((i11 & 1) == 0 || h0VarA0.H()) {
                                    if (i45 != 0) {
                                        g0Var2 = androidx.compose.ui.g0.O;
                                    }
                                    if (i16 != 0) {
                                        z12 = true;
                                    }
                                    if ((i14 & 8) != 0) {
                                        i15 &= -7169;
                                        v4Var2 = (androidx.compose.ui.text.v4) h0VarA0.f0(q50.I());
                                    }
                                    if ((i14 & 16) != 0) {
                                        i15 &= -57345;
                                        bVar = new v40.b(false, null, null, 7, null);
                                    }
                                    if (i17 != 0) {
                                        function32 = null;
                                    }
                                    if (i18 != 0) {
                                        function28 = null;
                                    }
                                    Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function223 = i19 != 0 ? null : function22;
                                    Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function224 = i21 != 0 ? null : function23;
                                    Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function225 = i23 != 0 ? null : function24;
                                    Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function226 = i25 != 0 ? null : function25;
                                    function216 = i28 != 0 ? null : function26;
                                    boolean z15 = i29 != 0 ? false : z11;
                                    androidx.compose.foundation.text.input.c cVar4 = i31 != 0 ? null : cVar;
                                    if ((i14 & 16384) != 0) {
                                        androidx.compose.foundation.text.input.u.f14649b.getClass();
                                        iB = androidx.compose.foundation.text.input.u.b();
                                        i32 &= -57345;
                                    } else {
                                        iB = i10;
                                    }
                                    char c13 = i33 != 0 ? (char) 8226 : c10;
                                    androidx.compose.foundation.text.m5 m5Var4 = i34 != 0 ? f21462a : m5Var;
                                    androidx.compose.foundation.text.input.f fVar4 = i35 != 0 ? null : fVar;
                                    Function2<? super androidx.compose.ui.unit.e, ? super Function0<androidx.compose.ui.text.m4>, Unit> function227 = i36 != 0 ? null : function27;
                                    int i50 = iB;
                                    if ((i14 & 524288) != 0) {
                                        j5VarS = nq.f25238a.s(h0VarA0, 6);
                                        i32 &= -1879048193;
                                    } else {
                                        j5VarS = j5Var;
                                    }
                                    androidx.compose.ui.g0 g0Var5 = g0Var2;
                                    v40Var3 = bVar;
                                    g0Var4 = g0Var5;
                                    i41 = i50;
                                    j5Var3 = j5VarS;
                                    c12 = c13;
                                    cVar3 = cVar4;
                                    m5Var3 = m5Var4;
                                    fVar3 = fVar4;
                                    function217 = function226;
                                    function218 = function227;
                                    i42 = i32;
                                    function219 = function223;
                                    function220 = function224;
                                    function221 = function225;
                                    function222 = function28;
                                    z13 = z15;
                                    j40VarJ = (i14 & 1048576) != 0 ? nq.f25238a.j(h0VarA0, 6) : j40Var;
                                    g8VarM = (2097152 & i14) != 0 ? nq.m(nq.f25238a, 0.0f, 0.0f, 0.0f, 0.0f, 15, null) : g8Var;
                                    jVar3 = i38 != 0 ? null : jVar;
                                } else {
                                    h0VarA0.E();
                                    if ((i14 & 8) != 0) {
                                        i15 &= -7169;
                                    }
                                    if ((i14 & 16) != 0) {
                                        i15 &= -57345;
                                    }
                                    if ((i14 & 16384) != 0) {
                                        i32 &= -57345;
                                    }
                                    if ((i14 & 524288) != 0) {
                                        i32 &= -1879048193;
                                    }
                                    androidx.compose.ui.g0 g0Var6 = g0Var2;
                                    v40Var3 = bVar;
                                    g0Var4 = g0Var6;
                                    function219 = function22;
                                    function220 = function23;
                                    function221 = function24;
                                    function217 = function25;
                                    function216 = function26;
                                    z13 = z11;
                                    cVar3 = cVar;
                                    i41 = i10;
                                    c12 = c10;
                                    m5Var3 = m5Var;
                                    fVar3 = fVar;
                                    function218 = function27;
                                    j5Var3 = j5Var;
                                    g8VarM = g8Var;
                                    jVar3 = jVar;
                                    function222 = function28;
                                    i42 = i32;
                                    j40VarJ = j40Var;
                                }
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(-273370384, i15, i42, "androidx.compose.material3.OutlinedSecureTextField (SecureTextField.kt:315)");
                                }
                                if (jVar3 == null) {
                                    h0VarA0.N(-717679893);
                                    Object objR0 = h0VarA0.r0();
                                    if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR0 = androidx.compose.foundation.interaction.i.a();
                                        h0VarA0.h0(objR0);
                                    }
                                    jVar4 = (androidx.compose.foundation.interaction.j) objR0;
                                    h0VarA0.J();
                                } else {
                                    h0VarA0.N(-715888276);
                                    h0VarA0.J();
                                    jVar4 = jVar3;
                                }
                                h0VarA0.N(-715882166);
                                long jT = v4Var2.t();
                                if (jT == 16) {
                                    jT = j40VarJ.f0(z12, z13, ((Boolean) androidx.compose.foundation.interaction.d.a(jVar4, h0VarA0, 0).getValue()).booleanValue());
                                }
                                long j10 = jT;
                                h0VarA0.J();
                                boolean z16 = z12;
                                androidx.compose.runtime.y0.f(androidx.compose.foundation.text.selection.x5.c().e(j40VarJ.M()), androidx.compose.runtime.internal.a0.e(1147500080, true, new a(g0Var4, function32, v40Var3, z13, j40VarJ, qVar2, z16, jVar4, function222, function219, function220, function221, function217, function216, g8VarM, cVar3, v4Var2.e0(new androidx.compose.ui.text.v4(j10, 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (androidx.compose.ui.graphics.h5) null, (androidx.compose.ui.graphics.drawscope.i) null, 0, 0, 0L, (androidx.compose.ui.text.style.w) null, (androidx.compose.ui.text.b1) null, (androidx.compose.ui.text.style.j) null, 0, 0, (androidx.compose.ui.text.style.y) null, 16777214, (DefaultConstructorMarker) null)), m5Var3, fVar3, function218, i41, c12, j5Var3), h0VarA0, 54), h0VarA0, androidx.compose.runtime.h6.f30453i | 48);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function228 = function216;
                                jVar2 = jVar3;
                                h0Var2 = h0VarA0;
                                v40Var2 = v40Var3;
                                function215 = function228;
                                v4Var3 = v4Var2;
                                g0Var3 = g0Var4;
                                function33 = function32;
                                z14 = z16;
                                function211 = function222;
                                function212 = function219;
                                function29 = function220;
                                function213 = function221;
                                function214 = function217;
                                g8Var2 = g8VarM;
                                m5Var2 = m5Var3;
                                fVar2 = fVar3;
                                function210 = function218;
                                i40 = i41;
                                c11 = c12;
                                j5Var2 = j5Var3;
                                j40Var2 = j40VarJ;
                                cVar2 = cVar3;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.aw
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return dw.d(qVar, g0Var3, z14, v4Var3, v40Var2, function33, function211, function212, function29, function213, function214, function215, z13, cVar2, i40, c11, m5Var2, fVar2, function210, j5Var2, j40Var2, g8Var2, jVar2, i11, i12, i13, i14, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i32 = i30 | 3072;
                        if ((i12 & 24576) == 0) {
                        }
                        i33 = i14 & 32768;
                        if (i33 == 0) {
                        }
                        i34 = i14 & 65536;
                        if (i34 == 0) {
                        }
                        i35 = i14 & 131072;
                        if (i35 == 0) {
                        }
                        i36 = i14 & 262144;
                        if (i36 == 0) {
                        }
                        if ((i12 & 805306368) == 0) {
                        }
                        if ((i13 & 6) != 0) {
                        }
                        if ((i13 & 48) == 0) {
                        }
                        int i492 = i37;
                        i38 = i14 & 4194304;
                        if (i38 == 0) {
                        }
                        if (h0VarA0.r(((i15 & 306783379) != 306783378 && (i32 & 306783379) == 306783378 && (i39 & org.objectweb.asm.w.H2) == 146) ? false : true, i15 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    i23 = i22;
                    i24 = i14 & 1024;
                    if (i24 != 0) {
                    }
                    i27 = i14 & 2048;
                    if (i27 != 0) {
                    }
                    int i472 = i26;
                    i29 = i14 & 4096;
                    if (i29 != 0) {
                    }
                    i31 = i14 & 8192;
                    if (i31 == 0) {
                    }
                    if ((i12 & 24576) == 0) {
                    }
                    i33 = i14 & 32768;
                    if (i33 == 0) {
                    }
                    i34 = i14 & 65536;
                    if (i34 == 0) {
                    }
                    i35 = i14 & 131072;
                    if (i35 == 0) {
                    }
                    i36 = i14 & 262144;
                    if (i36 == 0) {
                    }
                    if ((i12 & 805306368) == 0) {
                    }
                    if ((i13 & 6) != 0) {
                    }
                    if ((i13 & 48) == 0) {
                    }
                    int i4922 = i37;
                    i38 = i14 & 4194304;
                    if (i38 == 0) {
                    }
                    if (h0VarA0.r(((i15 & 306783379) != 306783378 && (i32 & 306783379) == 306783378 && (i39 & org.objectweb.asm.w.H2) == 146) ? false : true, i15 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                i21 = i20;
                i22 = i14 & 512;
                if (i22 == 0) {
                }
                i23 = i22;
                i24 = i14 & 1024;
                if (i24 != 0) {
                }
                i27 = i14 & 2048;
                if (i27 != 0) {
                }
                int i4722 = i26;
                i29 = i14 & 4096;
                if (i29 != 0) {
                }
                i31 = i14 & 8192;
                if (i31 == 0) {
                }
                if ((i12 & 24576) == 0) {
                }
                i33 = i14 & 32768;
                if (i33 == 0) {
                }
                i34 = i14 & 65536;
                if (i34 == 0) {
                }
                i35 = i14 & 131072;
                if (i35 == 0) {
                }
                i36 = i14 & 262144;
                if (i36 == 0) {
                }
                if ((i12 & 805306368) == 0) {
                }
                if ((i13 & 6) != 0) {
                }
                if ((i13 & 48) == 0) {
                }
                int i49222 = i37;
                i38 = i14 & 4194304;
                if (i38 == 0) {
                }
                if (h0VarA0.r(((i15 & 306783379) != 306783378 && (i32 & 306783379) == 306783378 && (i39 & org.objectweb.asm.w.H2) == 146) ? false : true, i15 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            z12 = z10;
            if ((i11 & 3072) == 0) {
            }
            int i462 = 8192;
            if ((i11 & 24576) == 0) {
            }
            i17 = i14 & 32;
            if (i17 != 0) {
            }
            i18 = i14 & 64;
            if (i18 != 0) {
            }
            i19 = i14 & 128;
            if (i19 != 0) {
            }
            i20 = i14 & 256;
            if (i20 != 0) {
            }
            i21 = i20;
            i22 = i14 & 512;
            if (i22 == 0) {
            }
            i23 = i22;
            i24 = i14 & 1024;
            if (i24 != 0) {
            }
            i27 = i14 & 2048;
            if (i27 != 0) {
            }
            int i47222 = i26;
            i29 = i14 & 4096;
            if (i29 != 0) {
            }
            i31 = i14 & 8192;
            if (i31 == 0) {
            }
            if ((i12 & 24576) == 0) {
            }
            i33 = i14 & 32768;
            if (i33 == 0) {
            }
            i34 = i14 & 65536;
            if (i34 == 0) {
            }
            i35 = i14 & 131072;
            if (i35 == 0) {
            }
            i36 = i14 & 262144;
            if (i36 == 0) {
            }
            if ((i12 & 805306368) == 0) {
            }
            if ((i13 & 6) != 0) {
            }
            if ((i13 & 48) == 0) {
            }
            int i492222 = i37;
            i38 = i14 & 4194304;
            if (i38 == 0) {
            }
            if (h0VarA0.r(((i15 & 306783379) != 306783378 && (i32 & 306783379) == 306783378 && (i39 & org.objectweb.asm.w.H2) == 146) ? false : true, i15 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i16 = i14 & 4;
        if (i16 == 0) {
        }
        z12 = z10;
        if ((i11 & 3072) == 0) {
        }
        int i4622 = 8192;
        if ((i11 & 24576) == 0) {
        }
        i17 = i14 & 32;
        if (i17 != 0) {
        }
        i18 = i14 & 64;
        if (i18 != 0) {
        }
        i19 = i14 & 128;
        if (i19 != 0) {
        }
        i20 = i14 & 256;
        if (i20 != 0) {
        }
        i21 = i20;
        i22 = i14 & 512;
        if (i22 == 0) {
        }
        i23 = i22;
        i24 = i14 & 1024;
        if (i24 != 0) {
        }
        i27 = i14 & 2048;
        if (i27 != 0) {
        }
        int i472222 = i26;
        i29 = i14 & 4096;
        if (i29 != 0) {
        }
        i31 = i14 & 8192;
        if (i31 == 0) {
        }
        if ((i12 & 24576) == 0) {
        }
        i33 = i14 & 32768;
        if (i33 == 0) {
        }
        i34 = i14 & 65536;
        if (i34 == 0) {
        }
        i35 = i14 & 131072;
        if (i35 == 0) {
        }
        i36 = i14 & 262144;
        if (i36 == 0) {
        }
        if ((i12 & 805306368) == 0) {
        }
        if ((i13 & 6) != 0) {
        }
        if ((i13 & 48) == 0) {
        }
        int i4922222 = i37;
        i38 = i14 & 4194304;
        if (i38 == 0) {
        }
        if (h0VarA0.r(((i15 & 306783379) != 306783378 && (i32 & 306783379) == 306783378 && (i39 & org.objectweb.asm.w.H2) == 146) ? false : true, i15 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(androidx.compose.foundation.text.input.q qVar, androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.ui.text.v4 v4Var, v40 v40Var, Function3 function3, Function2 function2, Function2 function22, Function2 function23, Function2 function24, Function2 function25, Function2 function26, boolean z11, androidx.compose.foundation.text.input.c cVar, int i10, char c10, androidx.compose.foundation.text.m5 m5Var, androidx.compose.foundation.text.input.f fVar, Function2 function27, androidx.compose.ui.graphics.j5 j5Var, j40 j40Var, androidx.compose.foundation.layout.g8 g8Var, androidx.compose.foundation.interaction.j jVar, int i11, int i12, int i13, int i14, androidx.compose.runtime.h0 h0Var, int i15) {
        c(qVar, g0Var, z10, v4Var, v40Var, function3, function2, function22, function23, function24, function25, function26, z11, cVar, i10, c10, m5Var, fVar, function27, j5Var, j40Var, g8Var, jVar, h0Var, androidx.compose.runtime.n6.a(i11 | 1), androidx.compose.runtime.n6.a(i12), androidx.compose.runtime.n6.a(i13), i14);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x05e8  */
    /* JADX WARN: Removed duplicated region for block: B:370:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0116  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(@qd.l final androidx.compose.foundation.text.input.q qVar, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m androidx.compose.ui.text.v4 v4Var, @qd.m v40 v40Var, @qd.m Function3<? super w40, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26, boolean z11, @qd.m androidx.compose.foundation.text.input.c cVar, int i10, char c10, @qd.m androidx.compose.foundation.text.m5 m5Var, @qd.m androidx.compose.foundation.text.input.f fVar, @qd.m Function2<? super androidx.compose.ui.unit.e, ? super Function0<androidx.compose.ui.text.m4>, Unit> function27, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m j40 j40Var, @qd.m androidx.compose.foundation.layout.g8 g8Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12, final int i13, final int i14) {
        androidx.compose.foundation.text.input.q qVar2;
        int i15;
        androidx.compose.ui.g0 g0Var2;
        int i16;
        boolean z12;
        androidx.compose.ui.text.v4 v4Var2;
        v40 bVar;
        int i17;
        Function3<? super w40, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32;
        int i18;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29;
        final boolean z13;
        final androidx.compose.foundation.text.input.c cVar2;
        final char c11;
        final androidx.compose.foundation.text.m5 m5Var2;
        final androidx.compose.foundation.text.input.f fVar2;
        final Function2<? super androidx.compose.ui.unit.e, ? super Function0<androidx.compose.ui.text.m4>, Unit> function210;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final j40 j40Var2;
        final androidx.compose.foundation.layout.g8 g8Var2;
        final androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.h0 h0Var2;
        final boolean z14;
        final androidx.compose.ui.text.v4 v4Var3;
        final v40 v40Var2;
        final Function3<? super w40, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33;
        final androidx.compose.ui.g0 g0Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function212;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function213;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function214;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function215;
        final int i40;
        androidx.compose.runtime.o7 o7VarC0;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function216;
        int iB;
        androidx.compose.ui.graphics.j5 j5VarA;
        int i41;
        androidx.compose.ui.graphics.j5 j5Var3;
        char c12;
        Function3<? super w40, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function34;
        androidx.compose.foundation.text.input.c cVar3;
        androidx.compose.foundation.text.m5 m5Var3;
        androidx.compose.foundation.text.input.f fVar3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function217;
        Function2<? super androidx.compose.ui.unit.e, ? super Function0<androidx.compose.ui.text.m4>, Unit> function218;
        boolean z15;
        int i42;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function219;
        androidx.compose.foundation.layout.g8 g8Var3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function220;
        v40 v40Var3;
        androidx.compose.ui.g0 g0Var4;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function221;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function222;
        j40 j40Var3;
        boolean z16;
        androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.foundation.interaction.j jVar4;
        int i43;
        int i44;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1177133806);
        if ((i14 & 1) != 0) {
            i15 = i11 | 6;
            qVar2 = qVar;
        } else {
            qVar2 = qVar;
            if ((i11 & 6) == 0) {
                i15 = (h0VarA0.M(qVar2) ? 4 : 2) | i11;
            } else {
                i15 = i11;
            }
        }
        int i45 = i14 & 2;
        if (i45 != 0) {
            i15 |= 48;
        } else {
            if ((i11 & 48) == 0) {
                g0Var2 = g0Var;
                i15 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i16 = i14 & 4;
            if (i16 == 0) {
                i15 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                    z12 = z10;
                    i15 |= h0VarA0.P(z12) ? 256 : 128;
                }
                if ((i11 & 3072) == 0) {
                    if ((i14 & 8) == 0) {
                        v4Var2 = v4Var;
                        if (h0VarA0.M(v4Var2)) {
                            i44 = 2048;
                        }
                        i15 |= i44;
                    } else {
                        v4Var2 = v4Var;
                    }
                    i44 = 1024;
                    i15 |= i44;
                } else {
                    v4Var2 = v4Var;
                }
                int i46 = 8192;
                if ((i11 & 24576) == 0) {
                    if ((i14 & 16) == 0) {
                        bVar = v40Var;
                        if (h0VarA0.M(bVar)) {
                            i43 = 16384;
                        }
                        i15 |= i43;
                    } else {
                        bVar = v40Var;
                    }
                    i43 = 8192;
                    i15 |= i43;
                } else {
                    bVar = v40Var;
                }
                i17 = i14 & 32;
                if (i17 != 0) {
                    i15 |= n.c.f61245m;
                    function32 = function3;
                } else {
                    function32 = function3;
                    if ((i11 & n.c.f61245m) == 0) {
                        i15 |= h0VarA0.t0(function32) ? 131072 : 65536;
                    }
                }
                i18 = i14 & 64;
                if (i18 != 0) {
                    i15 |= 1572864;
                    function28 = function2;
                } else {
                    function28 = function2;
                    if ((i11 & 1572864) == 0) {
                        i15 |= h0VarA0.t0(function28) ? 1048576 : 524288;
                    }
                }
                i19 = i14 & 128;
                if (i19 != 0) {
                    i15 |= 12582912;
                } else if ((i11 & 12582912) == 0) {
                    i15 |= h0VarA0.t0(function22) ? 8388608 : 4194304;
                }
                i20 = i14 & 256;
                if (i20 != 0) {
                    i15 |= 100663296;
                } else {
                    if ((i11 & 100663296) == 0) {
                        i21 = i20;
                        i15 |= h0VarA0.t0(function23) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    i22 = i14 & 512;
                    if (i22 == 0) {
                        i15 |= 805306368;
                    } else {
                        if ((i11 & 805306368) == 0) {
                            i23 = i22;
                            i15 |= h0VarA0.t0(function24) ? 536870912 : 268435456;
                        }
                        i24 = i14 & 1024;
                        if (i24 != 0) {
                            i26 = i12 | 6;
                            i25 = i24;
                        } else if ((i12 & 6) == 0) {
                            i25 = i24;
                            i26 = i12 | (h0VarA0.t0(function25) ? 4 : 2);
                        } else {
                            i25 = i24;
                            i26 = i12;
                        }
                        i27 = i14 & 2048;
                        if (i27 != 0) {
                            i26 |= 48;
                            i28 = i27;
                        } else if ((i12 & 48) == 0) {
                            i28 = i27;
                            i26 |= h0VarA0.t0(function26) ? 32 : 16;
                        } else {
                            i28 = i27;
                        }
                        int i47 = i26;
                        i29 = i14 & 4096;
                        if (i29 != 0) {
                            i30 = i47 | androidx.media3.exoplayer.i5.R0;
                        } else {
                            int i48 = i47;
                            if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                                i48 |= h0VarA0.P(z11) ? 256 : 128;
                            }
                            i30 = i48;
                        }
                        i31 = i14 & 8192;
                        if (i31 == 0) {
                            i32 = i30;
                            if ((i12 & 3072) == 0) {
                                i32 |= h0VarA0.M(cVar) ? 2048 : 1024;
                            }
                            if ((i12 & 24576) == 0) {
                                if ((i14 & 16384) == 0 && h0VarA0.T(i10)) {
                                    i46 = 16384;
                                }
                                i32 |= i46;
                            }
                            i33 = i14 & 32768;
                            if (i33 == 0) {
                                i32 |= n.c.f61245m;
                            } else if ((i12 & n.c.f61245m) == 0) {
                                i32 |= h0VarA0.W(c10) ? 131072 : 65536;
                            }
                            i34 = i14 & 65536;
                            if (i34 == 0) {
                                i32 |= 1572864;
                            } else if ((i12 & 1572864) == 0) {
                                i32 |= h0VarA0.M(m5Var) ? 1048576 : 524288;
                            }
                            i35 = i14 & 131072;
                            if (i35 == 0) {
                                i32 |= 12582912;
                            } else if ((i12 & 12582912) == 0) {
                                i32 |= h0VarA0.M(fVar) ? 8388608 : 4194304;
                            }
                            i36 = i14 & 262144;
                            if (i36 == 0) {
                                i32 |= 100663296;
                            } else if ((i12 & 100663296) == 0) {
                                i32 |= h0VarA0.t0(function27) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                            }
                            if ((i12 & 805306368) == 0) {
                                i32 |= ((i14 & 524288) == 0 && h0VarA0.M(j5Var)) ? 536870912 : 268435456;
                            }
                            if ((i13 & 6) != 0) {
                                i37 = i13 | (((i14 & 1048576) == 0 && h0VarA0.M(j40Var)) ? 4 : 2);
                            } else {
                                i37 = i13;
                            }
                            if ((i13 & 48) == 0) {
                                i37 |= ((i14 & 2097152) == 0 && h0VarA0.M(g8Var)) ? 32 : 16;
                            }
                            int i49 = i37;
                            i38 = i14 & 4194304;
                            if (i38 == 0) {
                                i39 = i49 | androidx.media3.exoplayer.i5.R0;
                            } else if ((i13 & androidx.media3.exoplayer.i5.R0) == 0) {
                                i39 = i49 | (h0VarA0.M(jVar) ? 256 : 128);
                            } else {
                                i39 = i49;
                            }
                            if (h0VarA0.r(((i15 & 306783379) != 306783378 && (i32 & 306783379) == 306783378 && (i39 & org.objectweb.asm.w.H2) == 146) ? false : true, i15 & 1)) {
                                h0VarA0.E();
                                function29 = function23;
                                z13 = z11;
                                cVar2 = cVar;
                                c11 = c10;
                                m5Var2 = m5Var;
                                fVar2 = fVar;
                                function210 = function27;
                                j5Var2 = j5Var;
                                j40Var2 = j40Var;
                                g8Var2 = g8Var;
                                jVar2 = jVar;
                                h0Var2 = h0VarA0;
                                z14 = z12;
                                v4Var3 = v4Var2;
                                v40Var2 = bVar;
                                function33 = function32;
                                g0Var3 = g0Var2;
                                function211 = function28;
                                function212 = function22;
                                function213 = function24;
                                function214 = function25;
                                function215 = function26;
                                i40 = i10;
                            } else {
                                h0VarA0.u0();
                                if ((i11 & 1) == 0 || h0VarA0.H()) {
                                    if (i45 != 0) {
                                        g0Var2 = androidx.compose.ui.g0.O;
                                    }
                                    if (i16 != 0) {
                                        z12 = true;
                                    }
                                    if ((i14 & 8) != 0) {
                                        i15 &= -7169;
                                        v4Var2 = (androidx.compose.ui.text.v4) h0VarA0.f0(q50.I());
                                    }
                                    if ((i14 & 16) != 0) {
                                        i15 &= -57345;
                                        bVar = new v40.b(false, null, null, 7, null);
                                    }
                                    if (i17 != 0) {
                                        function32 = null;
                                    }
                                    if (i18 != 0) {
                                        function28 = null;
                                    }
                                    Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function223 = i19 != 0 ? null : function22;
                                    Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function224 = i21 != 0 ? null : function23;
                                    Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function225 = i23 != 0 ? null : function24;
                                    Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function226 = i25 != 0 ? null : function25;
                                    function216 = i28 != 0 ? null : function26;
                                    boolean z17 = i29 != 0 ? false : z11;
                                    androidx.compose.foundation.text.input.c cVar4 = i31 != 0 ? null : cVar;
                                    if ((i14 & 16384) != 0) {
                                        androidx.compose.foundation.text.input.u.f14649b.getClass();
                                        iB = androidx.compose.foundation.text.input.u.b();
                                        i32 &= -57345;
                                    } else {
                                        iB = i10;
                                    }
                                    char c13 = i33 != 0 ? (char) 8226 : c10;
                                    androidx.compose.foundation.text.m5 m5Var4 = i34 != 0 ? f21462a : m5Var;
                                    androidx.compose.foundation.text.input.f fVar4 = i35 != 0 ? null : fVar;
                                    Function2<? super androidx.compose.ui.unit.e, ? super Function0<androidx.compose.ui.text.m4>, Unit> function227 = i36 != 0 ? null : function27;
                                    int i50 = iB;
                                    if ((i14 & 524288) != 0) {
                                        j5VarA = n40.f25086a.A(h0VarA0, 6);
                                        i32 &= -1879048193;
                                    } else {
                                        j5VarA = j5Var;
                                    }
                                    androidx.compose.ui.graphics.j5 j5Var4 = j5VarA;
                                    j40 j40VarJ = (i14 & 1048576) != 0 ? n40.f25086a.j(h0VarA0, 6) : j40Var;
                                    androidx.compose.foundation.layout.g8 g8VarO = (2097152 & i14) != 0 ? (function32 == null || (bVar instanceof v40.a)) ? n40.o(n40.f25086a, 0.0f, 0.0f, 0.0f, 0.0f, 15, null) : n40.m(n40.f25086a, 0.0f, 0.0f, 0.0f, 0.0f, 15, null) : g8Var;
                                    i41 = i50;
                                    j5Var3 = j5Var4;
                                    c12 = c13;
                                    if (i38 != 0) {
                                        function34 = function32;
                                        cVar3 = cVar4;
                                        m5Var3 = m5Var4;
                                        fVar3 = fVar4;
                                        function217 = function226;
                                        function218 = function227;
                                        z15 = z17;
                                        i42 = i32;
                                        function219 = function223;
                                        g8Var3 = g8VarO;
                                        function220 = function224;
                                        v40Var3 = bVar;
                                        g0Var4 = g0Var2;
                                        function221 = function225;
                                        function222 = function28;
                                        j40Var3 = j40VarJ;
                                        z16 = z12;
                                        jVar3 = null;
                                    } else {
                                        function34 = function32;
                                        cVar3 = cVar4;
                                        m5Var3 = m5Var4;
                                        fVar3 = fVar4;
                                        function217 = function226;
                                        function218 = function227;
                                        z15 = z17;
                                        i42 = i32;
                                        function219 = function223;
                                        g8Var3 = g8VarO;
                                        function220 = function224;
                                        v40Var3 = bVar;
                                        g0Var4 = g0Var2;
                                        function221 = function225;
                                        function222 = function28;
                                        j40Var3 = j40VarJ;
                                        z16 = z12;
                                        jVar3 = jVar;
                                    }
                                } else {
                                    h0VarA0.E();
                                    if ((i14 & 8) != 0) {
                                        i15 &= -7169;
                                    }
                                    if ((i14 & 16) != 0) {
                                        i15 &= -57345;
                                    }
                                    if ((i14 & 16384) != 0) {
                                        i32 &= -57345;
                                    }
                                    if ((i14 & 524288) != 0) {
                                        i32 &= -1879048193;
                                    }
                                    function219 = function22;
                                    function220 = function23;
                                    function221 = function24;
                                    function217 = function25;
                                    function216 = function26;
                                    cVar3 = cVar;
                                    i41 = i10;
                                    c12 = c10;
                                    m5Var3 = m5Var;
                                    fVar3 = fVar;
                                    function218 = function27;
                                    j5Var3 = j5Var;
                                    g8Var3 = g8Var;
                                    jVar3 = jVar;
                                    z16 = z12;
                                    v40Var3 = bVar;
                                    function34 = function32;
                                    g0Var4 = g0Var2;
                                    function222 = function28;
                                    i42 = i32;
                                    z15 = z11;
                                    j40Var3 = j40Var;
                                }
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(1177133806, i15, i42, "androidx.compose.material3.SecureTextField (SecureTextField.kt:155)");
                                }
                                if (jVar3 == null) {
                                    h0VarA0.N(-413168883);
                                    Object objR0 = h0VarA0.r0();
                                    if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR0 = androidx.compose.foundation.interaction.i.a();
                                        h0VarA0.h0(objR0);
                                    }
                                    h0VarA0.J();
                                    jVar4 = (androidx.compose.foundation.interaction.j) objR0;
                                } else {
                                    h0VarA0.N(1649239306);
                                    h0VarA0.J();
                                    jVar4 = jVar3;
                                }
                                h0VarA0.N(1649245416);
                                long jT = v4Var2.t();
                                if (jT == 16) {
                                    jT = j40Var3.f0(z16, z15, ((Boolean) androidx.compose.foundation.interaction.d.a(jVar4, h0VarA0, 0).getValue()).booleanValue());
                                }
                                long j10 = jT;
                                h0VarA0.J();
                                androidx.compose.runtime.y0.f(androidx.compose.foundation.text.selection.x5.c().e(j40Var3.M()), androidx.compose.runtime.internal.a0.e(-2072926674, true, new b(g0Var4, z15, j40Var3, qVar2, z16, jVar4, v40Var3, function34, function222, function219, function220, function221, function217, function216, g8Var3, cVar3, v4Var2.e0(new androidx.compose.ui.text.v4(j10, 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (androidx.compose.ui.graphics.h5) null, (androidx.compose.ui.graphics.drawscope.i) null, 0, 0, 0L, (androidx.compose.ui.text.style.w) null, (androidx.compose.ui.text.b1) null, (androidx.compose.ui.text.style.j) null, 0, 0, (androidx.compose.ui.text.style.y) null, 16777214, (DefaultConstructorMarker) null)), m5Var3, fVar3, function218, i41, c12, j5Var3), h0VarA0, 54), h0VarA0, androidx.compose.runtime.h6.f30453i | 48);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                v4Var3 = v4Var2;
                                g0Var3 = g0Var4;
                                z13 = z15;
                                z14 = z16;
                                function33 = function34;
                                function211 = function222;
                                function212 = function219;
                                function29 = function220;
                                function213 = function221;
                                function214 = function217;
                                g8Var2 = g8Var3;
                                cVar2 = cVar3;
                                m5Var2 = m5Var3;
                                fVar2 = fVar3;
                                function210 = function218;
                                i40 = i41;
                                j5Var2 = j5Var3;
                                j40Var2 = j40Var3;
                                function215 = function216;
                                jVar2 = jVar3;
                                h0Var2 = h0VarA0;
                                v40Var2 = v40Var3;
                                c11 = c12;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.bw
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return dw.f(qVar, g0Var3, z14, v4Var3, v40Var2, function33, function211, function212, function29, function213, function214, function215, z13, cVar2, i40, c11, m5Var2, fVar2, function210, j5Var2, j40Var2, g8Var2, jVar2, i11, i12, i13, i14, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i32 = i30 | 3072;
                        if ((i12 & 24576) == 0) {
                        }
                        i33 = i14 & 32768;
                        if (i33 == 0) {
                        }
                        i34 = i14 & 65536;
                        if (i34 == 0) {
                        }
                        i35 = i14 & 131072;
                        if (i35 == 0) {
                        }
                        i36 = i14 & 262144;
                        if (i36 == 0) {
                        }
                        if ((i12 & 805306368) == 0) {
                        }
                        if ((i13 & 6) != 0) {
                        }
                        if ((i13 & 48) == 0) {
                        }
                        int i492 = i37;
                        i38 = i14 & 4194304;
                        if (i38 == 0) {
                        }
                        if (h0VarA0.r(((i15 & 306783379) != 306783378 && (i32 & 306783379) == 306783378 && (i39 & org.objectweb.asm.w.H2) == 146) ? false : true, i15 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    i23 = i22;
                    i24 = i14 & 1024;
                    if (i24 != 0) {
                    }
                    i27 = i14 & 2048;
                    if (i27 != 0) {
                    }
                    int i472 = i26;
                    i29 = i14 & 4096;
                    if (i29 != 0) {
                    }
                    i31 = i14 & 8192;
                    if (i31 == 0) {
                    }
                    if ((i12 & 24576) == 0) {
                    }
                    i33 = i14 & 32768;
                    if (i33 == 0) {
                    }
                    i34 = i14 & 65536;
                    if (i34 == 0) {
                    }
                    i35 = i14 & 131072;
                    if (i35 == 0) {
                    }
                    i36 = i14 & 262144;
                    if (i36 == 0) {
                    }
                    if ((i12 & 805306368) == 0) {
                    }
                    if ((i13 & 6) != 0) {
                    }
                    if ((i13 & 48) == 0) {
                    }
                    int i4922 = i37;
                    i38 = i14 & 4194304;
                    if (i38 == 0) {
                    }
                    if (h0VarA0.r(((i15 & 306783379) != 306783378 && (i32 & 306783379) == 306783378 && (i39 & org.objectweb.asm.w.H2) == 146) ? false : true, i15 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                i21 = i20;
                i22 = i14 & 512;
                if (i22 == 0) {
                }
                i23 = i22;
                i24 = i14 & 1024;
                if (i24 != 0) {
                }
                i27 = i14 & 2048;
                if (i27 != 0) {
                }
                int i4722 = i26;
                i29 = i14 & 4096;
                if (i29 != 0) {
                }
                i31 = i14 & 8192;
                if (i31 == 0) {
                }
                if ((i12 & 24576) == 0) {
                }
                i33 = i14 & 32768;
                if (i33 == 0) {
                }
                i34 = i14 & 65536;
                if (i34 == 0) {
                }
                i35 = i14 & 131072;
                if (i35 == 0) {
                }
                i36 = i14 & 262144;
                if (i36 == 0) {
                }
                if ((i12 & 805306368) == 0) {
                }
                if ((i13 & 6) != 0) {
                }
                if ((i13 & 48) == 0) {
                }
                int i49222 = i37;
                i38 = i14 & 4194304;
                if (i38 == 0) {
                }
                if (h0VarA0.r(((i15 & 306783379) != 306783378 && (i32 & 306783379) == 306783378 && (i39 & org.objectweb.asm.w.H2) == 146) ? false : true, i15 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            z12 = z10;
            if ((i11 & 3072) == 0) {
            }
            int i462 = 8192;
            if ((i11 & 24576) == 0) {
            }
            i17 = i14 & 32;
            if (i17 != 0) {
            }
            i18 = i14 & 64;
            if (i18 != 0) {
            }
            i19 = i14 & 128;
            if (i19 != 0) {
            }
            i20 = i14 & 256;
            if (i20 != 0) {
            }
            i21 = i20;
            i22 = i14 & 512;
            if (i22 == 0) {
            }
            i23 = i22;
            i24 = i14 & 1024;
            if (i24 != 0) {
            }
            i27 = i14 & 2048;
            if (i27 != 0) {
            }
            int i47222 = i26;
            i29 = i14 & 4096;
            if (i29 != 0) {
            }
            i31 = i14 & 8192;
            if (i31 == 0) {
            }
            if ((i12 & 24576) == 0) {
            }
            i33 = i14 & 32768;
            if (i33 == 0) {
            }
            i34 = i14 & 65536;
            if (i34 == 0) {
            }
            i35 = i14 & 131072;
            if (i35 == 0) {
            }
            i36 = i14 & 262144;
            if (i36 == 0) {
            }
            if ((i12 & 805306368) == 0) {
            }
            if ((i13 & 6) != 0) {
            }
            if ((i13 & 48) == 0) {
            }
            int i492222 = i37;
            i38 = i14 & 4194304;
            if (i38 == 0) {
            }
            if (h0VarA0.r(((i15 & 306783379) != 306783378 && (i32 & 306783379) == 306783378 && (i39 & org.objectweb.asm.w.H2) == 146) ? false : true, i15 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i16 = i14 & 4;
        if (i16 == 0) {
        }
        z12 = z10;
        if ((i11 & 3072) == 0) {
        }
        int i4622 = 8192;
        if ((i11 & 24576) == 0) {
        }
        i17 = i14 & 32;
        if (i17 != 0) {
        }
        i18 = i14 & 64;
        if (i18 != 0) {
        }
        i19 = i14 & 128;
        if (i19 != 0) {
        }
        i20 = i14 & 256;
        if (i20 != 0) {
        }
        i21 = i20;
        i22 = i14 & 512;
        if (i22 == 0) {
        }
        i23 = i22;
        i24 = i14 & 1024;
        if (i24 != 0) {
        }
        i27 = i14 & 2048;
        if (i27 != 0) {
        }
        int i472222 = i26;
        i29 = i14 & 4096;
        if (i29 != 0) {
        }
        i31 = i14 & 8192;
        if (i31 == 0) {
        }
        if ((i12 & 24576) == 0) {
        }
        i33 = i14 & 32768;
        if (i33 == 0) {
        }
        i34 = i14 & 65536;
        if (i34 == 0) {
        }
        i35 = i14 & 131072;
        if (i35 == 0) {
        }
        i36 = i14 & 262144;
        if (i36 == 0) {
        }
        if ((i12 & 805306368) == 0) {
        }
        if ((i13 & 6) != 0) {
        }
        if ((i13 & 48) == 0) {
        }
        int i4922222 = i37;
        i38 = i14 & 4194304;
        if (i38 == 0) {
        }
        if (h0VarA0.r(((i15 & 306783379) != 306783378 && (i32 & 306783379) == 306783378 && (i39 & org.objectweb.asm.w.H2) == 146) ? false : true, i15 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(androidx.compose.foundation.text.input.q qVar, androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.ui.text.v4 v4Var, v40 v40Var, Function3 function3, Function2 function2, Function2 function22, Function2 function23, Function2 function24, Function2 function25, Function2 function26, boolean z11, androidx.compose.foundation.text.input.c cVar, int i10, char c10, androidx.compose.foundation.text.m5 m5Var, androidx.compose.foundation.text.input.f fVar, Function2 function27, androidx.compose.ui.graphics.j5 j5Var, j40 j40Var, androidx.compose.foundation.layout.g8 g8Var, androidx.compose.foundation.interaction.j jVar, int i11, int i12, int i13, int i14, androidx.compose.runtime.h0 h0Var, int i15) {
        e(qVar, g0Var, z10, v4Var, v40Var, function3, function2, function22, function23, function24, function25, function26, z11, cVar, i10, c10, m5Var, fVar, function27, j5Var, j40Var, g8Var, jVar, h0Var, androidx.compose.runtime.n6.a(i11 | 1), androidx.compose.runtime.n6.a(i12), androidx.compose.runtime.n6.a(i13), i14);
        return Unit.f107790a;
    }
}