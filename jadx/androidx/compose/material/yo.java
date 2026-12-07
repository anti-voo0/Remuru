package androidx.compose.material;

import androidx.compose.material.yo;
import androidx.compose.runtime.h0;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextFieldImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001aÛ\u0001\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0011\u0010\u0007\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u00062\u0006\u0010\t\u001a\u00020\b2\u0013\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\b\u00062\u0013\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\b\u00062\u0013\u0010\f\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\b\u00062\u0013\u0010\r\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\b\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0013\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\b\u0006H\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001aQ\u0010&\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2 \u0010%\u001a\u001c\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0006¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\u0003\u0010\u0000H\u0001¢\u0006\u0004\b&\u0010'\u001a#\u0010*\u001a\u00020(*\u00020(2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u0002H\u0000¢\u0006\u0004\b*\u0010+\u001a\u0019\u0010/\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010,H\u0000¢\u0006\u0004\b/\u00100\u001a\u0019\u00101\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010,H\u0000¢\u0006\u0004\b1\u00100\"\u0014\u00104\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b2\u00103\"\u0014\u00106\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b5\u00103\"\u0014\u00108\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b7\u00103\"\u0014\u0010:\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b9\u00103\"\u0014\u0010<\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b;\u00103\"\u0014\u0010>\u001a\u00020.8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001b\u0010=\"\u0014\u0010@\u001a\u00020.8\u0002X\u0082T¢\u0006\u0006\n\u0004\b?\u0010=\"\u0014\u0010A\u001a\u00020.8\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010=\"\u001a\u0010G\u001a\u00020B8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u001a\u0010J\u001a\u00020B8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bH\u0010D\u001a\u0004\bI\u0010F\"\u001a\u0010O\u001a\u0004\u0018\u00010L*\u00020K8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bM\u0010N¨\u0006P"}, d2 = {"Landroidx/compose/material/wp;", "type", "", "value", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "innerTextField", "Landroidx/compose/ui/text/input/j1;", "visualTransformation", "label", "placeholder", "leadingIcon", "trailingIcon", "", "singleLine", "enabled", "isError", "Landroidx/compose/foundation/interaction/h;", "interactionSource", "Landroidx/compose/foundation/layout/g8;", "contentPadding", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/material/zn;", "colors", "border", "f", "(Landroidx/compose/material/wp;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/input/j1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/foundation/layout/g8;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/zn;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/graphics/h2;", "contentColor", "Landroidx/compose/ui/text/v4;", "typography", "", "contentAlpha", "Landroidx/compose/runtime/s;", "index", "content", "h", "(JLandroidx/compose/ui/text/v4;Ljava/lang/Float;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/g0;", "defaultErrorMessage", "l", "(Landroidx/compose/ui/g0;ZLjava/lang/String;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/layout/t2;", "placeable", "", "r", "(Landroidx/compose/ui/layout/t2;)I", "q", "a", "Ljava/lang/String;", "TextFieldId", "b", "PlaceholderId", "c", "LabelId", "d", "LeadingId", "e", "TrailingId", "I", "AnimationDuration", "g", "PlaceholderAnimationDuration", "PlaceholderAnimationDelayOrDuration", "Landroidx/compose/ui/unit/i;", "i", "F", "p", "()F", "TextFieldPadding", "j", "n", "HorizontalIconPadding", "Landroidx/compose/ui/layout/a0;", "", "o", "(Landroidx/compose/ui/layout/a0;)Ljava/lang/Object;", "layoutId", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material/TextFieldImplKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,381:1\n1047#2,6:382\n646#3:388\n635#3:389\n646#3:390\n635#3:391\n113#4:392\n113#4:393\n*S KotlinDebug\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material/TextFieldImplKt\n*L\n81#1:382,6\n118#1:388\n118#1:389\n123#1:390\n123#1:391\n379#1:392\n380#1:393\n*E\n"})
public final class yo {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f19974f = 150;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f19975g = 83;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f19976h = 67;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final String f19969a = "TextField";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final String f19970b = "Hint";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final String f19971c = "Label";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final String f19972d = "Leading";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final String f19973e = "Trailing";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f19977i = 16;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f19978j = 12;

    /* JADX INFO: compiled from: TextFieldImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material/TextFieldImplKt$CommonDecorationBox$3\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 9 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 10 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,381:1\n1047#2,6:382\n1047#2,6:388\n57#3:394\n61#3:397\n57#3:400\n61#3:403\n60#4:395\n70#4:398\n60#4:401\n70#4:404\n53#4,3:407\n22#5:396\n22#5:399\n22#5:402\n22#5:405\n33#6:406\n70#7:410\n67#7,9:411\n77#7:450\n70#7:451\n67#7,9:452\n77#7:491\n79#8,6:420\n86#8,3:435\n89#8,2:444\n93#8:449\n79#8,6:461\n86#8,3:476\n89#8,2:485\n93#8:490\n347#9,9:426\n356#9,3:446\n347#9,9:467\n356#9,3:487\n4206#10,6:438\n4206#10,6:479\n*S KotlinDebug\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material/TextFieldImplKt$CommonDecorationBox$3\n*L\n192#1:382,6\n210#1:388,6\n211#1:394\n212#1:397\n214#1:400\n215#1:403\n211#1:395\n212#1:398\n214#1:401\n215#1:404\n217#1:407,3\n211#1:396\n212#1:399\n214#1:402\n215#1:405\n217#1:406\n152#1:410\n152#1:411,9\n152#1:450\n194#1:451\n194#1:452,9\n194#1:491\n152#1:420,6\n152#1:435,3\n152#1:444,2\n152#1:449\n194#1:461,6\n194#1:476,3\n194#1:485,2\n194#1:490\n152#1:426,9\n152#1:446,3\n194#1:467,9\n194#1:487,3\n152#1:438,6\n194#1:479,6\n*E\n"})
    static final class a implements Function6<Float, androidx.compose.ui.graphics.h2, androidx.compose.ui.graphics.h2, Float, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f19979a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f19980b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f19981c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ zn f19982d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f19983e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f19984f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.h f19985g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f19986h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f19987i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f19988j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ wp f19989k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f19990l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ boolean f19991m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.g8 f19992n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ boolean f19993o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f19994p;

        /* JADX INFO: renamed from: androidx.compose.material.yo$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TextFieldImpl.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final /* synthetic */ class C0149a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f19995a;

            static {
                int[] iArr = new int[wp.values().length];
                try {
                    iArr[wp.Filled.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[wp.Outlined.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f19995a = iArr;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, String str, zn znVar, boolean z10, boolean z11, androidx.compose.foundation.interaction.h hVar, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, androidx.compose.ui.graphics.j5 j5Var, wp wpVar, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, boolean z12, androidx.compose.foundation.layout.g8 g8Var, boolean z13, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26) {
            this.f19979a = function2;
            this.f19980b = function22;
            this.f19981c = str;
            this.f19982d = znVar;
            this.f19983e = z10;
            this.f19984f = z11;
            this.f19985g = hVar;
            this.f19986h = function23;
            this.f19987i = function24;
            this.f19988j = j5Var;
            this.f19989k = wpVar;
            this.f19990l = function25;
            this.f19991m = z12;
            this.f19992n = g8Var;
            this.f19993o = z13;
            this.f19994p = function26;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @androidx.compose.runtime.internal.k0(endOffset = 8215, key = -1107746014, startOffset = 7928)
        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public static final Unit A(androidx.compose.runtime.e5 e5Var, androidx.compose.foundation.layout.g8 g8Var, Function2 function2, androidx.compose.runtime.h0 h0Var, int i10) {
            if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-1107746014, i10, -1, "androidx.compose.material.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:193)");
                }
                androidx.compose.ui.g0 g0VarN = uf.N(androidx.compose.ui.layout.n0.b(androidx.compose.ui.g0.O, "border"), ((o0.n) e5Var.getValue()).y(), g8Var);
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), true);
                int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU = h0Var.u();
                androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0Var, g0VarN);
                g.a aVar = androidx.compose.ui.node.g.S;
                Function0<androidx.compose.ui.node.g> function0B = aVar.b();
                if (h0Var.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0Var.A();
                if (h0Var.Y()) {
                    h0Var.z0(function0B);
                } else {
                    h0Var.v();
                }
                Function2 function2A = n.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                    o.a(iJ, h0Var, iJ, function2A);
                }
                androidx.compose.runtime.q9.o(h0Var, g0VarN2, aVar.g());
                if (function2 == null) {
                    h0Var.N(-1295979683);
                } else {
                    h0Var.N(235288868);
                    function2.invoke(h0Var, 0);
                }
                h0Var.J();
                h0Var.y();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            } else {
                h0Var.E();
            }
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit B(float f10, androidx.compose.runtime.e5 e5Var, o0.n nVar) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (nVar.y() >> 32)) * f10;
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (nVar.y() & 4294967295L)) * f10;
            if (Float.intBitsToFloat((int) (((o0.n) e5Var.getValue()).y() >> 32)) != fIntBitsToFloat || Float.intBitsToFloat((int) (((o0.n) e5Var.getValue()).y() & 4294967295L)) != fIntBitsToFloat2) {
                e5Var.setValue(o0.n.c((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L)));
            }
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @androidx.compose.runtime.internal.k0(endOffset = 5667, key = 723429411, startOffset = 5046)
        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public static final Unit o(float f10, long j10, Function2 function2, boolean z10, long j11, androidx.compose.runtime.h0 h0Var, int i10) {
            if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(723429411, i10, -1, "androidx.compose.material.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:131)");
                }
                sc scVar = sc.f19294a;
                androidx.compose.ui.text.v4 v4VarC = androidx.compose.ui.text.w4.c(scVar.c(h0Var, 6).n(), scVar.c(h0Var, 6).f(), f10);
                if (z10) {
                    v4VarC = androidx.compose.ui.text.v4.m(v4VarC, j11, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
                }
                yo.h(j10, v4VarC, null, function2, h0Var, androidx.media3.exoplayer.i5.R0, 0);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            } else {
                h0Var.E();
            }
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @androidx.compose.runtime.internal.k0(endOffset = 6436, key = -426706263, startOffset = 6042)
        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public static final Unit q(float f10, zn znVar, boolean z10, Function2 function2, androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, int i10) {
            if ((i10 & 6) == 0) {
                i10 |= h0Var.M(g0Var) ? 4 : 2;
            }
            if (h0Var.r((i10 & 19) != 18, i10 & 1)) {
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-426706263, i10, -1, "androidx.compose.material.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:151)");
                }
                androidx.compose.ui.g0 g0VarA = androidx.compose.ui.draw.a.a(g0Var, f10);
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
                int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU = h0Var.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarA);
                g.a aVar = androidx.compose.ui.node.g.S;
                Function0<androidx.compose.ui.node.g> function0B = aVar.b();
                if (h0Var.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0Var.A();
                if (h0Var.Y()) {
                    h0Var.z0(function0B);
                } else {
                    h0Var.v();
                }
                Function2 function2A = n.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                    o.a(iJ, h0Var, iJ, function2A);
                }
                androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar.g());
                yo.h(znVar.g(z10, h0Var, 0).getValue().M(), sc.f19294a.c(h0Var, 6).n(), null, function2, h0Var, 0, 4);
                h0Var.y();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            } else {
                h0Var.E();
            }
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @androidx.compose.runtime.internal.k0(endOffset = 6738, key = -317090443, startOffset = 6677)
        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public static final Unit w(long j10, Function2 function2, androidx.compose.runtime.h0 h0Var, int i10) {
            if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-317090443, i10, -1, "androidx.compose.material.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:164)");
                }
                yo.h(j10, null, null, function2, h0Var, 0, 6);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            } else {
                h0Var.E();
            }
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @androidx.compose.runtime.internal.k0(endOffset = 7035, key = 262889693, startOffset = 6973)
        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public static final Unit z(long j10, Function2 function2, androidx.compose.runtime.h0 h0Var, int i10) {
            if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(262889693, i10, -1, "androidx.compose.material.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:170)");
                }
                yo.h(j10, null, null, function2, h0Var, 0, 6);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            } else {
                h0Var.E();
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function6
        public /* bridge */ /* synthetic */ Unit K(Float f10, androidx.compose.ui.graphics.h2 h2Var, androidx.compose.ui.graphics.h2 h2Var2, Float f11, androidx.compose.runtime.h0 h0Var, Integer num) {
            n(f10.floatValue(), h2Var.M(), h2Var2.M(), f11.floatValue(), h0Var, num.intValue());
            return Unit.f107790a;
        }

        @androidx.compose.runtime.internal.k0(endOffset = 9288, key = 33336375, startOffset = 4852)
        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void n(float f10, long j10, final long j11, final float f11, androidx.compose.runtime.h0 h0Var, int i10) {
            int i11;
            long j12;
            int i12;
            androidx.compose.runtime.internal.g gVar;
            androidx.compose.runtime.internal.g gVar2;
            androidx.compose.runtime.internal.g gVar3;
            final float f12 = f10;
            if ((i10 & 6) == 0) {
                i11 = (h0Var.R(f12) ? 4 : 2) | i10;
            } else {
                i11 = i10;
            }
            if ((i10 & 48) == 0) {
                j12 = j10;
                i11 |= h0Var.U(j12) ? 32 : 16;
            } else {
                j12 = j10;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                i11 |= h0Var.U(j11) ? 256 : 128;
            }
            if ((i10 & 3072) == 0) {
                i11 |= h0Var.R(f11) ? 2048 : 1024;
            }
            int i13 = i11;
            if (!h0Var.r((i13 & 9363) != 9362, i13 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(33336375, i13, -1, "androidx.compose.material.CommonDecorationBox.<anonymous> (TextFieldImpl.kt:128)");
            }
            final Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f19979a;
            androidx.compose.runtime.internal.g gVarE = null;
            if (function2 == null) {
                h0Var.N(986681709);
                h0Var.J();
                i12 = 54;
            } else {
                h0Var.N(986681710);
                final boolean z10 = this.f19993o;
                i12 = 54;
                final long j13 = j12;
                Function2 function22 = new Function2() { // from class: androidx.compose.material.ro
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return yo.a.o(f12, j11, function2, z10, j13, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                };
                f12 = f12;
                gVarE = androidx.compose.runtime.internal.a0.e(723429411, true, function22, h0Var, 54);
                h0Var.J();
            }
            androidx.compose.runtime.internal.g gVar4 = gVarE;
            if (this.f19980b == null || this.f19981c.length() != 0 || f11 <= 0.0f) {
                h0Var.N(988093542);
                h0Var.J();
                gVar = null;
            } else {
                h0Var.N(987666549);
                final zn znVar = this.f19982d;
                final boolean z11 = this.f19983e;
                final Function2<androidx.compose.runtime.h0, Integer, Unit> function23 = this.f19980b;
                androidx.compose.runtime.internal.g gVarE2 = androidx.compose.runtime.internal.a0.e(-426706263, true, new Function3() { // from class: androidx.compose.material.so
                    @Override // kotlin.jvm.functions.Function3
                    public final Object r(Object obj, Object obj2, Object obj3) {
                        return yo.a.q(f11, znVar, z11, function23, (androidx.compose.ui.g0) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                    }
                }, h0Var, i12);
                h0Var.J();
                gVar = gVarE2;
            }
            final long jM = this.f19982d.d(this.f19983e, this.f19984f, this.f19985g, h0Var, 0).getValue().M();
            final Function2<androidx.compose.runtime.h0, Integer, Unit> function24 = this.f19986h;
            if (function24 == null) {
                h0Var.N(988282301);
                h0Var.J();
                gVar2 = null;
            } else {
                h0Var.N(988282302);
                androidx.compose.runtime.internal.g gVarE3 = androidx.compose.runtime.internal.a0.e(-317090443, true, new Function2() { // from class: androidx.compose.material.to
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return yo.a.w(jM, function24, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                }, h0Var, i12);
                h0Var.J();
                gVar2 = gVarE3;
            }
            final long jM2 = this.f19982d.j(this.f19983e, this.f19984f, this.f19985g, h0Var, 0).getValue().M();
            final Function2<androidx.compose.runtime.h0, Integer, Unit> function25 = this.f19987i;
            if (function25 == null) {
                h0Var.N(988575964);
                h0Var.J();
                gVar3 = null;
            } else {
                h0Var.N(988575965);
                androidx.compose.runtime.internal.g gVarE4 = androidx.compose.runtime.internal.a0.e(262889693, true, new Function2() { // from class: androidx.compose.material.uo
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return yo.a.z(jM2, function25, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                }, h0Var, i12);
                h0Var.J();
                gVar3 = gVarE4;
            }
            androidx.compose.ui.g0 g0VarC = androidx.compose.foundation.y.c(androidx.compose.ui.g0.O, this.f19982d.a(this.f19983e, h0Var, 0).getValue().M(), this.f19988j);
            int i14 = C0149a.f19995a[this.f19989k.ordinal()];
            if (i14 == 1) {
                h0Var.N(988856360);
                jp.v(g0VarC, this.f19990l, gVar4, gVar, gVar2, gVar3, this.f19991m, f10, this.f19992n, h0Var, (i13 << 21) & 29360128);
                h0Var.J();
            } else {
                if (i14 != 2) {
                    throw xo.a(h0Var, 1971561250);
                }
                h0Var.N(989436742);
                Object objR0 = h0Var.r0();
                h0.a aVar = androidx.compose.runtime.h0.f30440a;
                if (objR0 == aVar.a()) {
                    o0.n.f114514b.getClass();
                    objR0 = androidx.compose.runtime.y8.g(o0.n.c(o0.n.f114515c), null, 2, null);
                    h0Var.h0(objR0);
                }
                final androidx.compose.runtime.e5 e5Var = (androidx.compose.runtime.e5) objR0;
                final androidx.compose.foundation.layout.g8 g8Var = this.f19992n;
                final Function2<androidx.compose.runtime.h0, Integer, Unit> function26 = this.f19994p;
                androidx.compose.runtime.internal.g gVarE5 = androidx.compose.runtime.internal.a0.e(-1107746014, true, new Function2() { // from class: androidx.compose.material.vo
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return yo.a.A(e5Var, g8Var, function26, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                }, h0Var, i12);
                Function2<androidx.compose.runtime.h0, Integer, Unit> function27 = this.f19990l;
                boolean z12 = this.f19991m;
                boolean z13 = (i13 & 14) == 4;
                Object objR02 = h0Var.r0();
                if (z13 || objR02 == aVar.a()) {
                    objR02 = new Function1() { // from class: androidx.compose.material.wo
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return yo.a.B(f12, e5Var, (o0.n) obj);
                        }
                    };
                    h0Var.h0(objR02);
                }
                uf.F(g0VarC, function27, gVar, gVar4, gVar2, gVar3, z12, f12, (Function1) objR02, gVarE5, this.f19992n, h0Var, 805306368 | ((i13 << 21) & 29360128), 0);
                h0Var.J();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }
    }

    /* JADX INFO: compiled from: TextFieldImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b implements Function3<cc, androidx.compose.runtime.h0, Integer, androidx.compose.ui.graphics.h2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ zn f19996a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f19997b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f19998c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.h f19999d;

        b(zn znVar, boolean z10, boolean z11, androidx.compose.foundation.interaction.h hVar) {
            this.f19996a = znVar;
            this.f19997b = z10;
            this.f19998c = z11;
            this.f19999d = hVar;
        }

        @androidx.compose.runtime.internal.k0(endOffset = 3905, key = 1423138213, startOffset = 3552)
        @androidx.compose.runtime.q
        public final long d(cc ccVar, androidx.compose.runtime.h0 h0Var, int i10) {
            h0Var.N(1423138213);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1423138213, i10, -1, "androidx.compose.material.CommonDecorationBox.<anonymous> (TextFieldImpl.kt:95)");
            }
            long jM = this.f19996a.h(this.f19997b, ccVar == cc.UnfocusedEmpty ? false : this.f19998c, this.f19999d, h0Var, 0).getValue().M();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return jM;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ androidx.compose.ui.graphics.h2 r(cc ccVar, androidx.compose.runtime.h0 h0Var, Integer num) {
            return androidx.compose.ui.graphics.h2.n(d(ccVar, h0Var, num.intValue()));
        }
    }

    public static Unit e(String str, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.q(k0Var, str);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 9290, key = 418608794, startOffset = 2458)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void f(@qd.l final wp wpVar, @qd.l final String str, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l final androidx.compose.ui.text.input.j1 j1Var, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, final boolean z10, final boolean z11, final boolean z12, @qd.l final androidx.compose.foundation.interaction.h hVar, @qd.l final androidx.compose.foundation.layout.g8 g8Var, @qd.l final androidx.compose.ui.graphics.j5 j5Var, @qd.l final zn znVar, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        int i13;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        int i14;
        androidx.compose.runtime.h0 h0Var2;
        boolean z13;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(418608794);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.T(wpVar.ordinal()) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.M(str) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            function27 = function2;
            i12 |= h0VarA0.t0(function27) ? 256 : 128;
        } else {
            function27 = function2;
        }
        if ((i10 & 3072) == 0) {
            i12 |= h0VarA0.M(j1Var) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= h0VarA0.t0(function22) ? 16384 : 8192;
        }
        if ((i10 & n.c.f61245m) == 0) {
            i13 = 196608;
            function28 = function23;
            i12 |= h0VarA0.t0(function28) ? 131072 : 65536;
        } else {
            i13 = 196608;
            function28 = function23;
        }
        if ((i10 & 1572864) == 0) {
            i12 |= h0VarA0.t0(function24) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i12 |= h0VarA0.t0(function25) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i12 |= h0VarA0.P(z10) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        if ((i10 & 805306368) == 0) {
            i12 |= h0VarA0.P(z11) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i14 = i11 | (h0VarA0.P(z12) ? 4 : 2);
        } else {
            i14 = i11;
        }
        if ((i11 & 48) == 0) {
            i14 |= h0VarA0.M(hVar) ? 32 : 16;
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
            i14 |= h0VarA0.M(g8Var) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i14 |= h0VarA0.M(j5Var) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i14 |= h0VarA0.M(znVar) ? 16384 : 8192;
        }
        if ((i11 & i13) == 0) {
            i14 |= h0VarA0.t0(function26) ? 131072 : 65536;
        }
        int i15 = i14;
        if (h0VarA0.r(((i12 & 306783379) == 306783378 && (74899 & i15) == 74898) ? false : true, i12 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(418608794, i12, i15, "androidx.compose.material.CommonDecorationBox (TextFieldImpl.kt:78)");
            }
            boolean z14 = ((i12 & org.objectweb.asm.w.Y1) == 32) | ((i12 & 7168) == 2048);
            Object objR0 = h0VarA0.r0();
            if (z14 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = j1Var.a(new androidx.compose.ui.text.f(str, null, 2, null));
                h0VarA0.h0(objR0);
            }
            String strM = ((androidx.compose.ui.text.input.h1) objR0).b().m();
            cc ccVar = ((Boolean) androidx.compose.foundation.interaction.d.a(hVar, h0VarA0, (i15 >> 3) & 14).getValue()).booleanValue() ? cc.Focused : strM.length() == 0 ? cc.UnfocusedEmpty : cc.UnfocusedNotEmpty;
            b bVar = new b(znVar, z11, z12, hVar);
            sc scVar = sc.f19294a;
            rq rqVarC = scVar.c(h0VarA0, 6);
            androidx.compose.ui.text.v4 v4VarN = rqVarC.n();
            androidx.compose.ui.text.v4 v4VarF = rqVarC.f();
            long jT = v4VarN.t();
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            boolean z15 = (ULong.o(jT, androidx.compose.ui.graphics.h2.f32507o) && !ULong.o(v4VarF.t(), androidx.compose.ui.graphics.h2.f32507o)) || (!ULong.o(v4VarN.t(), androidx.compose.ui.graphics.h2.f32507o) && ULong.o(v4VarF.t(), androidx.compose.ui.graphics.h2.f32507o));
            vp vpVar = vp.f19655a;
            h0VarA0.N(-1443813555);
            long jT2 = scVar.c(h0VarA0, 6).f().t();
            if (z15) {
                z13 = z15;
                h0VarA0.N(-887928539);
                if (jT2 == 16) {
                    jT2 = ((androidx.compose.ui.graphics.h2) bVar.r(ccVar, h0VarA0, 0)).M();
                }
                h0VarA0.J();
            } else {
                z13 = z15;
                h0VarA0.N(1218284988);
                h0VarA0.J();
            }
            long j10 = jT2;
            h0VarA0.J();
            h0VarA0.N(-1443806289);
            long jT3 = scVar.c(h0VarA0, 6).n().t();
            if (z13) {
                h0VarA0.N(-1026713946);
                if (jT3 == 16) {
                    jT3 = ((androidx.compose.ui.graphics.h2) bVar.r(ccVar, h0VarA0, 0)).M();
                }
                h0VarA0.J();
            } else {
                h0VarA0.N(798166043);
                h0VarA0.J();
            }
            long j11 = jT3;
            h0VarA0.J();
            boolean z16 = function22 != null;
            androidx.compose.runtime.internal.g gVarE = androidx.compose.runtime.internal.a0.e(33336375, true, new a(function22, function28, strM, znVar, z11, z12, hVar, function24, function25, j5Var, wpVar, function27, z10, g8Var, z13, function26), h0VarA0, 54);
            h0Var2 = h0VarA0;
            vpVar.f(ccVar, j10, j11, bVar, z16, gVarE, h0Var2, 1769472);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var2 = h0VarA0;
            h0Var2.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.no
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return yo.g(wpVar, str, function2, j1Var, function22, function23, function24, function25, z10, z11, z12, hVar, g8Var, j5Var, znVar, function26, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(wp wpVar, String str, Function2 function2, androidx.compose.ui.text.input.j1 j1Var, Function2 function22, Function2 function23, Function2 function24, Function2 function25, boolean z10, boolean z11, boolean z12, androidx.compose.foundation.interaction.h hVar, androidx.compose.foundation.layout.g8 g8Var, androidx.compose.ui.graphics.j5 j5Var, zn znVar, Function2 function26, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        f(wpVar, str, function2, j1Var, function22, function23, function24, function25, z10, z11, z12, hVar, g8Var, j5Var, znVar, function26, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.s(index = 0)
    @androidx.compose.runtime.internal.k0(endOffset = 10326, key = 2064632657, startOffset = 9421)
    @androidx.compose.runtime.q
    public static final void h(final long j10, @qd.m androidx.compose.ui.text.v4 v4Var, @qd.m Float f10, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        final androidx.compose.ui.text.v4 v4Var2;
        final Float f11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(2064632657);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.U(j10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.M(v4Var) ? 32 : 16;
        }
        int i14 = i11 & 4;
        if (i14 != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= h0VarA0.M(f10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= h0VarA0.t0(function2) ? 2048 : 1024;
        }
        if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
            androidx.compose.ui.text.v4 v4Var3 = i13 != 0 ? null : v4Var;
            final Float f12 = i14 != 0 ? null : f10;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(2064632657, i12, -1, "androidx.compose.material.Decoration (TextFieldImpl.kt:236)");
            }
            androidx.compose.runtime.internal.g gVarE = androidx.compose.runtime.internal.a0.e(-650790565, true, new Function2() { // from class: androidx.compose.material.po
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return yo.i(j10, f12, function2, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0VarA0, 54);
            if (v4Var3 != null) {
                h0VarA0.N(-162880673);
                hq.l(v4Var3, gVarE, h0VarA0, ((i12 >> 3) & 14) | 48);
            } else {
                h0VarA0.N(-162879037);
                ((androidx.compose.runtime.internal.z) gVarE).invoke(h0VarA0, 6);
            }
            h0VarA0.J();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            v4Var2 = v4Var3;
            f11 = f12;
        } else {
            h0VarA0.E();
            v4Var2 = v4Var;
            f11 = f10;
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.qo
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return yo.k(j10, v4Var2, f11, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 10225, key = -650790565, startOffset = 9675)
    @androidx.compose.runtime.q
    public static final Unit i(final long j10, final Float f10, final Function2 function2, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-650790565, i10, -1, "androidx.compose.material.Decoration.<anonymous> (TextFieldImpl.kt:239)");
            }
            androidx.compose.runtime.y0.f(d7.a().e(androidx.compose.ui.graphics.h2.n(j10)), androidx.compose.runtime.internal.a0.e(-1624601445, true, new Function2() { // from class: androidx.compose.material.oo
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return yo.j(f10, function2, j10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0Var, 54), h0Var, androidx.compose.runtime.h6.f30453i | 48);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 10215, key = -1624601445, startOffset = 9755)
    @androidx.compose.runtime.q
    public static final Unit j(Float f10, Function2 function2, long j10, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1624601445, i10, -1, "androidx.compose.material.Decoration.<anonymous>.<anonymous> (TextFieldImpl.kt:240)");
            }
            if (f10 != null) {
                h0Var.N(1484860324);
                androidx.compose.runtime.y0.f(c7.c().e(f10), function2, h0Var, androidx.compose.runtime.h6.f30453i);
                h0Var.J();
            } else {
                h0Var.N(1485059902);
                androidx.compose.runtime.y0.f(c7.c().e(Float.valueOf(androidx.compose.ui.graphics.h2.A(j10))), function2, h0Var, androidx.compose.runtime.h6.f30453i);
                h0Var.J();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(long j10, androidx.compose.ui.text.v4 v4Var, Float f10, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        h(j10, v4Var, f10, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @qd.l
    public static final androidx.compose.ui.g0 l(@qd.l androidx.compose.ui.g0 g0Var, boolean z10, @qd.l final String str) {
        return z10 ? androidx.compose.ui.semantics.y.f(g0Var, false, new Function1() { // from class: androidx.compose.material.mo
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yo.e(str, (androidx.compose.ui.semantics.k0) obj);
            }
        }, 1, null) : g0Var;
    }

    private static final Unit m(String str, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.q(k0Var, str);
        return Unit.f107790a;
    }

    public static final float n() {
        return f19978j;
    }

    @qd.m
    public static final Object o(@qd.l androidx.compose.ui.layout.a0 a0Var) {
        Object objI = a0Var.i();
        androidx.compose.ui.layout.p0 p0Var = objI instanceof androidx.compose.ui.layout.p0 ? (androidx.compose.ui.layout.p0) objI : null;
        if (p0Var != null) {
            return p0Var.e9();
        }
        return null;
    }

    public static final float p() {
        return f19977i;
    }

    public static final int q(@qd.m androidx.compose.ui.layout.t2 t2Var) {
        if (t2Var != null) {
            return t2Var.t1();
        }
        return 0;
    }

    public static final int r(@qd.m androidx.compose.ui.layout.t2 t2Var) {
        if (t2Var != null) {
            return t2Var.w1();
        }
        return 0;
    }
}