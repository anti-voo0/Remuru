package androidx.compose.material3;

import androidx.compose.animation.core.n3;
import androidx.compose.foundation.layout.t;
import androidx.compose.material3.xg;
import androidx.compose.runtime.h0;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FloatingActionButton.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u001d\u001an\u0010\u0010\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0086\u0001\u0010\u0017\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u000eH\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001an\u0010\u0019\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u0019\u0010\u0011\u001an\u0010\u001a\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u001a\u0010\u0011\u001ay\u0010\u001e\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00010\u001b¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u001dH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u008b\u0001\u0010$\u001a\u00020\u00012\u0011\u0010 \u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u000e2\u0011\u0010!\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u000e2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b$\u0010%\u001a»\u0001\u0010)\u001a\u00020\u00012\u0011\u0010 \u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u000e2\u0011\u0010!\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u000e2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\u00142\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0003¢\u0006\u0004\b)\u0010*\u001a\u000f\u0010,\u001a\u00020+H\u0003¢\u0006\u0004\b,\u0010-\u001a\u000f\u0010/\u001a\u00020.H\u0003¢\u0006\u0004\b/\u00100\"\u0014\u00103\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102\"\u0014\u00105\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00102\"\u0014\u00107\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00102\"\u0014\u00109\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00102\"\u0014\u0010;\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00102\"\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>\"\u0014\u0010A\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u00102\"\u0014\u0010C\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u00102\"\u0014\u0010D\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u00102\"\u0014\u0010E\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00102\"\u0014\u0010F\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u00102\"\u0014\u0010H\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010>\"\u0014\u0010J\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u00102\"\u0014\u0010L\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u00102\"\u0014\u0010M\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u00102\"\u0014\u0010N\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u00102\"\u0014\u0010P\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u00102\"\u0014\u0010R\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010>\"\u0014\u0010T\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u00102\"\u0014\u0010U\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00102\"\u0014\u0010W\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u00102\"\u0014\u0010X\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00102¨\u0006Y"}, d2 = {"Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/ui/graphics/h2;", "containerColor", "contentColor", "Landroidx/compose/material3/ng;", "elevation", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/runtime/q;", "content", "o", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JJLandroidx/compose/material3/ng;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/text/v4;", "textStyle", "Landroidx/compose/ui/unit/i;", "minWidth", "minHeight", "p", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/text/v4;FFLandroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JJLandroidx/compose/material3/ng;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V", "v", "t", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f9;", "Lkotlin/ExtensionFunctionType;", "j", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JJLandroidx/compose/material3/ng;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "text", "icon", "", "expanded", "i", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJLandroidx/compose/material3/ng;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V", "startPadding", "endPadding", "iconPadding", "k", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/text/v4;FFFFFLandroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJLandroidx/compose/material3/ng;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;III)V", "Landroidx/compose/animation/p0;", "D", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/p0;", "Landroidx/compose/animation/n0;", "E", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/n0;", "a", "F", "SmallExtendedFabMinimumWidth", "b", "SmallExtendedFabMinimumHeight", "c", "SmallExtendedFabPaddingStart", "d", "SmallExtendedFabPaddingEnd", "e", "SmallExtendedFabIconPadding", "Lc0/f3;", "f", "Lc0/f3;", "SmallExtendedFabTextStyle", "g", "MediumExtendedFabMinimumWidth", "h", "MediumExtendedFabMinimumHeight", "MediumExtendedFabPaddingStart", "MediumExtendedFabPaddingEnd", "MediumExtendedFabIconPadding", "l", "MediumExtendedFabTextStyle", "m", "LargeExtendedFabMinimumWidth", "n", "LargeExtendedFabMinimumHeight", "LargeExtendedFabPaddingStart", "LargeExtendedFabPaddingEnd", "q", "LargeExtendedFabIconPadding", "r", "LargeExtendedFabTextStyle", "s", "ExtendedFabStartIconPadding", "ExtendedFabEndIconPadding", "u", "ExtendedFabTextPadding", "ExtendedFabMinimumWidth", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatingActionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material3/FloatingActionButtonKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,815:1\n1282#2,6:816\n1282#2,6:822\n113#3:828\n113#3:829\n113#3:830\n113#3:831\n113#3:832\n113#3:833\n*S KotlinDebug\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material3/FloatingActionButtonKt\n*L\n148#1:816,6\n151#1:822,6\n775#1:828\n783#1:829\n786#1:830\n788#1:831\n790#1:832\n792#1:833\n*E\n"})
public final class xg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f28861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f28862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f28863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f28864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f28865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final c0.f3 f28866f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f28867g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f28868h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f28869i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f28870j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float f28871k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private static final c0.f3 f28872l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float f28873m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final float f28874n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final float f28875o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final float f28876p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final float f28877q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private static final c0.f3 f28878r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final float f28879s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final float f28880t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final float f28881u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final float f28882v;

    /* JADX INFO: compiled from: FloatingActionButton.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFloatingActionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material3/FloatingActionButtonKt$ExtendedFloatingActionButton$1\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,815:1\n99#2,6:816\n106#2:852\n79#3,6:822\n86#3,3:837\n89#3,2:846\n93#3:851\n347#4,9:828\n356#4,3:848\n4206#5,6:840\n*S KotlinDebug\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material3/FloatingActionButtonKt$ExtendedFloatingActionButton$1\n*L\n331#1:816,6\n331#1:852\n331#1:822,6\n331#1:837,3\n331#1:846,2\n331#1:851\n331#1:828,9\n331#1:848,3\n331#1:840,6\n*E\n"})
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.foundation.layout.f9, androidx.compose.runtime.h0, Integer, Unit> f28883a;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
            this.f28883a = function3;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1233936436, i10, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:330)");
            }
            androidx.compose.ui.g0 g0VarU = androidx.compose.foundation.layout.d8.u(androidx.compose.foundation.layout.u9.A(androidx.compose.ui.g0.O, xg.f28882v, 0.0f, 0.0f, 0.0f, 14, null), xg.f28881u, 0.0f, 2, null);
            t.f fVarM = androidx.compose.foundation.layout.t.f10416a.m();
            e.c cVarQ = androidx.compose.ui.e.f31990a.q();
            Function3<androidx.compose.foundation.layout.f9, androidx.compose.runtime.h0, Integer, Unit> function3 = this.f28883a;
            androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(fVarM, cVarQ, h0Var, 54);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarU);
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
            Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarE, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar.g());
            function3.r(androidx.compose.foundation.layout.h9.f10034a, h0Var, 6);
            h0Var.y();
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

    /* JADX INFO: compiled from: FloatingActionButton.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFloatingActionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material3/FloatingActionButtonKt$ExtendedFloatingActionButton$3\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,815:1\n113#2:816\n113#2:817\n99#3,6:818\n106#3:854\n79#4,6:824\n86#4,3:839\n89#4,2:848\n93#4:853\n347#5,9:830\n356#5,3:850\n4206#6,6:842\n*S KotlinDebug\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material3/FloatingActionButtonKt$ExtendedFloatingActionButton$3\n*L\n402#1:816\n403#1:817\n405#1:818,6\n405#1:854\n405#1:824,6\n405#1:839,3\n405#1:848,2\n405#1:853\n405#1:830,9\n405#1:850,3\n405#1:842,6\n*E\n"})
    static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f28884a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28885b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28886c;

        /* JADX INFO: compiled from: FloatingActionButton.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nFloatingActionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material3/FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,815:1\n1282#2,6:816\n99#3:822\n96#3,9:823\n106#3:862\n79#4,6:832\n86#4,3:847\n89#4,2:856\n93#4:861\n347#5,9:838\n356#5,3:858\n4206#6,6:850\n*S KotlinDebug\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material3/FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1\n*L\n425#1:816,6\n425#1:822\n425#1:823,9\n425#1:862\n425#1:832,6\n425#1:847,3\n425#1:856,2\n425#1:861\n425#1:838,9\n425#1:858,3\n425#1:850,6\n*E\n"})
        static final class a implements Function3<androidx.compose.animation.q, androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28887a;

            /* JADX WARN: Multi-variable type inference failed */
            a(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
                this.f28887a = function2;
            }

            public static Unit d(androidx.compose.ui.semantics.k0 k0Var) {
                return Unit.f107790a;
            }

            private static final Unit h(androidx.compose.ui.semantics.k0 k0Var) {
                return Unit.f107790a;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void e(androidx.compose.animation.q qVar, androidx.compose.runtime.h0 h0Var, int i10) {
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-660008666, i10, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:424)");
                }
                g0.a aVar = androidx.compose.ui.g0.O;
                Object objR0 = h0Var.r0();
                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = new yg();
                    h0Var.h0(objR0);
                }
                androidx.compose.ui.g0 g0VarC = androidx.compose.ui.semantics.y.c(aVar, (Function1) objR0);
                Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f28887a;
                androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(androidx.compose.foundation.layout.t.f10416a.w(), androidx.compose.ui.e.f31990a.w(), h0Var, 0);
                int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU = h0Var.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarC);
                g.a aVar2 = androidx.compose.ui.node.g.S;
                Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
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
                Function2 function2A = androidx.compose.material.n.a(aVar2, h0Var, f1VarE, h0Var, z0VarU);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                    androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
                }
                androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar2.g());
                androidx.compose.foundation.layout.x9.a(androidx.compose.foundation.layout.u9.B(aVar, xg.f28880t), h0Var, 6);
                if (androidx.compose.foundation.r0.a(0, function2, h0Var)) {
                    androidx.compose.runtime.j0.P();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit r(androidx.compose.animation.q qVar, androidx.compose.runtime.h0 h0Var, Integer num) {
                e(qVar, h0Var, num.intValue());
                return Unit.f107790a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        b(boolean z10, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22) {
            this.f28884a = z10;
            this.f28885b = function2;
            this.f28886c = function22;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) throws Throwable {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(632971498, i10, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:401)");
            }
            androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.d8.w(androidx.compose.foundation.layout.u9.A(androidx.compose.ui.g0.O, this.f28884a ? xg.f28882v : c0.k0.f67377a.c(), 0.0f, 0.0f, 0.0f, 14, null), this.f28884a ? xg.f28879s : 0, 0.0f, this.f28884a ? xg.f28881u : 0, 0.0f, 10, null);
            e.c cVarQ = androidx.compose.ui.e.f31990a.q();
            t.e eVarW = this.f28884a ? androidx.compose.foundation.layout.t.f10416a.w() : androidx.compose.foundation.layout.t.f10416a.m();
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f28885b;
            boolean z10 = this.f28884a;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function22 = this.f28886c;
            androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(eVarW, cVarQ, h0Var, 48);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarW);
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
            Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarE, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar.g());
            androidx.compose.foundation.layout.h9 h9Var = androidx.compose.foundation.layout.h9.f10034a;
            function2.invoke(h0Var, 0);
            androidx.compose.animation.p.i(h9Var, z10, null, xg.E(h0Var, 0), xg.D(h0Var, 0), null, androidx.compose.runtime.internal.a0.e(-660008666, true, new a(function22), h0Var, 54), h0Var, 1572870, 18);
            h0Var.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) throws Throwable {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: FloatingActionButton.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFloatingActionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material3/FloatingActionButtonKt$ExtendedFloatingActionButton$5\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,815:1\n1925#2:816\n1923#2:817\n1832#2,7:818\n1925#2:825\n1923#2:826\n1832#2,7:827\n1282#3,6:834\n1282#3,6:877\n1282#3,6:883\n1282#3,6:889\n99#4:840\n96#4,9:841\n99#4:895\n96#4,9:896\n106#4:935\n106#4:939\n79#5,6:850\n86#5,3:865\n89#5,2:874\n79#5,6:905\n86#5,3:920\n89#5,2:929\n93#5:934\n93#5:938\n347#6,9:856\n356#6:876\n347#6,9:911\n356#6,3:931\n357#6,2:936\n4206#7,6:868\n4206#7,6:923\n*S KotlinDebug\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material3/FloatingActionButtonKt$ExtendedFloatingActionButton$5\n*L\n470#1:816\n470#1:817\n470#1:818,7\n472#1:825\n472#1:826\n472#1:827,7\n475#1:834,6\n488#1:877,6\n495#1:883,6\n496#1:889,6\n473#1:840\n473#1:841,9\n494#1:895\n494#1:896,9\n494#1:935\n473#1:939\n473#1:850,6\n473#1:865,3\n473#1:874,2\n494#1:905,6\n494#1:920,3\n494#1:929,2\n494#1:934\n473#1:938\n473#1:856,9\n473#1:876\n494#1:911,9\n494#1:931,3\n473#1:936,2\n473#1:868,6\n494#1:923,6\n*E\n"})
    static final class c implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f28888a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f28889b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f28890c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f28891d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f28892e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28893f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ float f28894g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28895h;

        /* JADX INFO: compiled from: FloatingActionButton.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function3<n3.b<Float>, androidx.compose.runtime.h0, Integer, androidx.compose.animation.core.z0<Float>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.compose.animation.core.z0<Float> f28896a;

            a(androidx.compose.animation.core.z0<Float> z0Var) {
                this.f28896a = z0Var;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final androidx.compose.animation.core.z0<Float> d(n3.b<Float> bVar, androidx.compose.runtime.h0 h0Var, int i10) {
                h0Var.N(-781713402);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-781713402, i10, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous> (FloatingActionButton.kt:471)");
                }
                androidx.compose.animation.core.z0<Float> z0Var = this.f28896a;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                h0Var.J();
                return z0Var;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ androidx.compose.animation.core.z0<Float> r(n3.b<Float> bVar, androidx.compose.runtime.h0 h0Var, Integer num) {
                return d(bVar, h0Var, num.intValue());
            }
        }

        /* JADX INFO: compiled from: FloatingActionButton.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class b implements Function3<n3.b<Float>, androidx.compose.runtime.h0, Integer, androidx.compose.animation.core.z0<Float>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.compose.animation.core.z0<Float> f28897a;

            b(androidx.compose.animation.core.z0<Float> z0Var) {
                this.f28897a = z0Var;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final androidx.compose.animation.core.z0<Float> d(n3.b<Float> bVar, androidx.compose.runtime.h0 h0Var, int i10) {
                h0Var.N(-1114419602);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-1114419602, i10, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous> (FloatingActionButton.kt:469)");
                }
                androidx.compose.animation.core.z0<Float> z0Var = this.f28897a;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                h0Var.J();
                return z0Var;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ androidx.compose.animation.core.z0<Float> r(n3.b<Float> bVar, androidx.compose.runtime.h0 h0Var, Integer num) {
                return d(bVar, h0Var, num.intValue());
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        c(boolean z10, float f10, float f11, float f12, float f13, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, float f14, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22) {
            this.f28888a = z10;
            this.f28889b = f10;
            this.f28890c = f11;
            this.f28891d = f12;
            this.f28892e = f13;
            this.f28893f = function2;
            this.f28894g = f14;
            this.f28895h = function22;
        }

        public static Unit i(androidx.compose.ui.semantics.k0 k0Var) {
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit n(androidx.compose.runtime.d9 d9Var, androidx.compose.ui.graphics.j3 j3Var) {
            j3Var.setAlpha(((Number) d9Var.getValue()).floatValue());
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean o(androidx.compose.animation.core.n3 n3Var) {
            return ((Number) n3Var.p()).floatValue() == 0.0f && !n3Var.D();
        }

        private static final Unit q(androidx.compose.ui.semantics.k0 k0Var) {
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final androidx.compose.ui.layout.g1 w(float f10, androidx.compose.runtime.d9 d9Var, androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.e1 e1Var, androidx.compose.ui.unit.c cVar) {
            int iS = androidx.compose.ui.util.f.s(h1Var.f8(f10), e1Var.Y0(androidx.compose.ui.unit.c.o(cVar.x())), ((Number) d9Var.getValue()).floatValue());
            final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(cVar.x());
            return androidx.compose.ui.layout.h1.h8(h1Var, iS, t2VarZ0.t1(), null, new Function1() { // from class: androidx.compose.material3.dh
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return xg.c.z(t2VarZ0, (t2.a) obj);
                }
            }, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit z(androidx.compose.ui.layout.t2 t2Var, t2.a aVar) {
            t2.a.P(aVar, t2Var, 0, 0, 0.0f, 4, null);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) throws Throwable {
            l(h0Var, num.intValue());
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void l(androidx.compose.runtime.h0 h0Var, int i10) throws Throwable {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-827388388, i10, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:464)");
            }
            final androidx.compose.animation.core.n3 n3VarI = androidx.compose.animation.core.y3.I(Float.valueOf(this.f28888a ? 1.0f : 0.0f), "expanded state", h0Var, 48, 0);
            androidx.compose.animation.core.z0 z0VarB = jm.b(c0.h1.FastSpatial, h0Var, 6);
            androidx.compose.animation.core.z0 z0VarB2 = jm.b(c0.h1.FastEffects, h0Var, 6);
            b bVar = new b(z0VarB);
            FloatCompanionObject floatCompanionObject = FloatCompanionObject.f108300a;
            androidx.compose.animation.core.b4 b4VarP = androidx.compose.animation.core.v4.P(floatCompanionObject);
            float fFloatValue = ((Number) n3VarI.p()).floatValue();
            h0Var.N(-157343033);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-157343033, 0, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous> (FloatingActionButton.kt:469)");
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            Float fValueOf = Float.valueOf(fFloatValue);
            float fFloatValue2 = ((Number) n3VarI.y()).floatValue();
            h0Var.N(-157343033);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-157343033, 0, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous> (FloatingActionButton.kt:469)");
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            final androidx.compose.runtime.d9 d9VarB = androidx.compose.animation.core.y3.B(n3VarI, fValueOf, Float.valueOf(fFloatValue2), bVar.r(n3VarI.w(), h0Var, 0), b4VarP, "FloatAnimation", h0Var, 0);
            a aVar = new a(z0VarB2);
            androidx.compose.animation.core.b4 b4VarP2 = androidx.compose.animation.core.v4.P(floatCompanionObject);
            float fFloatValue3 = ((Number) n3VarI.p()).floatValue();
            h0Var.N(175363167);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(175363167, 0, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous> (FloatingActionButton.kt:471)");
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            Float fValueOf2 = Float.valueOf(fFloatValue3);
            float fFloatValue4 = ((Number) n3VarI.y()).floatValue();
            h0Var.N(175363167);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(175363167, 0, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous> (FloatingActionButton.kt:471)");
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            final androidx.compose.runtime.d9 d9VarB2 = androidx.compose.animation.core.y3.B(n3VarI, fValueOf2, Float.valueOf(fFloatValue4), aVar.r(n3VarI.w(), h0Var, 0), b4VarP2, "FloatAnimation", h0Var, 0);
            g0.a aVar2 = androidx.compose.ui.g0.O;
            boolean zR = h0Var.R(this.f28889b) | h0Var.M(d9VarB);
            final float f10 = this.f28889b;
            Object objR0 = h0Var.r0();
            if (zR || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function3() { // from class: androidx.compose.material3.zg
                    @Override // kotlin.jvm.functions.Function3
                    public final Object r(Object obj, Object obj2, Object obj3) {
                        return xg.c.w(f10, d9VarB, (androidx.compose.ui.layout.h1) obj, (androidx.compose.ui.layout.e1) obj2, (androidx.compose.ui.unit.c) obj3);
                    }
                };
                h0Var.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.d8.w(androidx.compose.foundation.layout.u9.A(androidx.compose.ui.layout.v0.a(aVar2, (Function3) objR0), this.f28889b, this.f28890c, 0.0f, 0.0f, 12, null), this.f28891d, 0.0f, this.f28892e, 0.0f, 10, null);
            e.a aVar3 = androidx.compose.ui.e.f31990a;
            e.c cVarQ = aVar3.q();
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f28893f;
            float f11 = this.f28894g;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function22 = this.f28895h;
            androidx.compose.foundation.layout.t tVar = androidx.compose.foundation.layout.t.f10416a;
            androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(tVar.w(), cVarQ, h0Var, 48);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarW);
            g.a aVar4 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar4.b();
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
            Function2 function2A = androidx.compose.material.n.a(aVar4, h0Var, f1VarE, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar4.g());
            function2.invoke(h0Var, 0);
            boolean zM = h0Var.M(n3VarI);
            Object objR02 = h0Var.r0();
            if (zM || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = androidx.compose.runtime.t8.e(new Function0() { // from class: androidx.compose.material3.ah
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(xg.c.o(n3VarI));
                    }
                });
                h0Var.h0(objR02);
            }
            if (((Boolean) ((androidx.compose.runtime.d9) objR02).getValue()).booleanValue()) {
                h0Var.N(65953058);
                h0Var.J();
            } else {
                h0Var.N(65675329);
                Object objR03 = h0Var.r0();
                h0.a aVar5 = androidx.compose.runtime.h0.f30440a;
                if (objR03 == aVar5.a()) {
                    objR03 = new bh();
                    h0Var.h0(objR03);
                }
                androidx.compose.ui.g0 g0VarC = androidx.compose.ui.semantics.y.c(aVar2, (Function1) objR03);
                boolean zM2 = h0Var.M(d9VarB2);
                Object objR04 = h0Var.r0();
                if (zM2 || objR04 == aVar5.a()) {
                    objR04 = new Function1() { // from class: androidx.compose.material3.ch
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return xg.c.n(d9VarB2, (androidx.compose.ui.graphics.j3) obj);
                        }
                    };
                    h0Var.h0(objR04);
                }
                androidx.compose.ui.g0 g0VarC2 = androidx.compose.ui.graphics.i3.c(g0VarC, (Function1) objR04);
                androidx.compose.ui.layout.f1 f1VarE2 = androidx.compose.foundation.layout.c9.e(tVar.w(), aVar3.w(), h0Var, 0);
                int iJ2 = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU2 = h0Var.u();
                androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0Var, g0VarC2);
                Function0<androidx.compose.ui.node.g> function0B2 = aVar4.b();
                if (h0Var.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0Var.A();
                if (h0Var.Y()) {
                    h0Var.z0(function0B2);
                } else {
                    h0Var.v();
                }
                Function2 function2A2 = androidx.compose.material.n.a(aVar4, h0Var, f1VarE2, h0Var, z0VarU2);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ2))) {
                    androidx.compose.material.o.a(iJ2, h0Var, iJ2, function2A2);
                }
                androidx.compose.runtime.q9.o(h0Var, g0VarN2, aVar4.g());
                androidx.compose.foundation.layout.x9.a(androidx.compose.foundation.layout.u9.B(aVar2, f11), h0Var, 0);
                function22.invoke(h0Var, 0);
                h0Var.y();
                h0Var.J();
            }
            h0Var.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }
    }

    /* JADX INFO: compiled from: FloatingActionButton.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f28898a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.text.v4 f28899b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f28900c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f28901d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28902e;

        /* JADX INFO: compiled from: FloatingActionButton.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nFloatingActionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material3/FloatingActionButtonKt$FloatingActionButton$3$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,815:1\n70#2:816\n68#2,8:817\n77#2:855\n79#3,6:825\n86#3,3:840\n89#3,2:849\n93#3:854\n347#4,9:831\n356#4,3:851\n4206#5,6:843\n*S KotlinDebug\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material3/FloatingActionButtonKt$FloatingActionButton$3$1\n*L\n160#1:816\n160#1:817,8\n160#1:855\n160#1:825,6\n160#1:840,3\n160#1:849,2\n160#1:854\n160#1:831,9\n160#1:851,3\n160#1:843,6\n*E\n"})
        static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ float f28903a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ float f28904b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28905c;

            /* JADX WARN: Multi-variable type inference failed */
            a(float f10, float f11, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
                this.f28903a = f10;
                this.f28904b = f11;
                this.f28905c = function2;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-1767363041, i10, -1, "androidx.compose.material3.FloatingActionButton.<anonymous>.<anonymous> (FloatingActionButton.kt:159)");
                }
                androidx.compose.ui.g0 g0VarA = androidx.compose.foundation.layout.u9.a(androidx.compose.ui.g0.O, this.f28903a, this.f28904b);
                androidx.compose.ui.e eVarI = androidx.compose.ui.e.f31990a.i();
                Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f28905c;
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(eVarI, false);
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
                Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                    androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
                }
                if (androidx.compose.material.sb.a(function2, h0Var, androidx.compose.material.j.a(aVar, h0Var, g0VarN, 0))) {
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
        d(long j10, androidx.compose.ui.text.v4 v4Var, float f10, float f11, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f28898a = j10;
            this.f28899b = v4Var;
            this.f28900c = f10;
            this.f28901d = f11;
            this.f28902e = function2;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1779603465, i10, -1, "androidx.compose.material3.FloatingActionButton.<anonymous> (FloatingActionButton.kt:158)");
            }
            androidx.compose.material3.internal.k3.b(this.f28898a, this.f28899b, androidx.compose.runtime.internal.a0.e(-1767363041, true, new a(this.f28900c, this.f28901d, this.f28902e), h0Var, 54), h0Var, androidx.media3.exoplayer.i5.R0);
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
        c0.j0 j0Var = c0.j0.f67343a;
        f28861a = j0Var.a();
        f28862b = j0Var.a();
        f28863c = j0Var.e();
        f28864d = j0Var.f();
        f28865e = j0Var.c();
        f28866f = c0.f3.TitleMedium;
        c0.h0 h0Var = c0.h0.f67202a;
        f28867g = h0Var.a();
        f28868h = h0Var.a();
        f28869i = h0Var.d();
        f28870j = h0Var.e();
        float f10 = 12;
        f28871k = f10;
        f28872l = c0.f3.TitleLarge;
        c0.g0 g0Var = c0.g0.f67131a;
        f28873m = g0Var.a();
        f28874n = g0Var.a();
        f28875o = g0Var.e();
        f28876p = g0Var.f();
        float f11 = 16;
        f28877q = f11;
        f28878r = c0.f3.HeadlineSmall;
        f28879s = f11;
        f28880t = f10;
        f28881u = 20;
        f28882v = 80;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.q
    public static final androidx.compose.animation.p0 D(androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-56172201, i10, -1, "androidx.compose.material3.extendedFabCollapseAnimation (FloatingActionButton.kt:795)");
        }
        androidx.compose.animation.p0 p0VarD = androidx.compose.animation.l0.r(jm.b(c0.h1.FastEffects, h0Var, 6), 0.0f, 2, null).d(androidx.compose.animation.l0.z(jm.b(c0.h1.DefaultSpatial, h0Var, 6), androidx.compose.ui.e.f31990a.u(), false, null, 12, null));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return p0VarD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.q
    public static final androidx.compose.animation.n0 E(androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-719787506, i10, -1, "androidx.compose.material3.extendedFabExpandAnimation (FloatingActionButton.kt:806)");
        }
        androidx.compose.animation.n0 n0VarC = androidx.compose.animation.l0.p(jm.b(c0.h1.DefaultEffects, h0Var, 6), 0.0f, 2, null).c(androidx.compose.animation.l0.j(jm.b(c0.h1.FastSpatial, h0Var, 6), androidx.compose.ui.e.f31990a.u(), false, null, 12, null));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return n0VarC;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0104  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(@qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, @qd.m ng ngVar, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        Function0<Unit> function02;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z11;
        androidx.compose.ui.graphics.j5 j5VarE;
        long jD;
        int i14;
        ng ngVarC;
        int i15;
        int i16;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z12;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final long j12;
        final ng ngVar2;
        final long j13;
        final androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.o7 o7VarC0;
        long jG;
        androidx.compose.foundation.interaction.j jVar3;
        int i17;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1161000600);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function22) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                i12 |= h0VarA0.t0(function02) ? 256 : 128;
            }
        }
        int i18 = i11 & 8;
        if (i18 != 0) {
            i12 |= 3072;
        } else {
            if ((i10 & 3072) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 2048 : 1024;
            }
            i13 = i11 & 16;
            if (i13 == 0) {
                i12 |= 24576;
            } else {
                if ((i10 & 24576) == 0) {
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 16384 : 8192;
                }
                if ((196608 & i10) == 0) {
                    if ((i11 & 32) == 0) {
                        j5VarE = j5Var;
                        int i19 = h0VarA0.M(j5VarE) ? 131072 : 65536;
                        i12 |= i19;
                    } else {
                        j5VarE = j5Var;
                    }
                    i12 |= i19;
                } else {
                    j5VarE = j5Var;
                }
                if ((1572864 & i10) == 0) {
                    if ((i11 & 64) == 0) {
                        jD = j10;
                        int i20 = h0VarA0.U(jD) ? 1048576 : 524288;
                        i12 |= i20;
                    } else {
                        jD = j10;
                    }
                    i12 |= i20;
                } else {
                    jD = j10;
                }
                if ((i10 & 12582912) == 0) {
                    i14 = 12582912;
                    i12 |= ((i11 & 128) == 0 && h0VarA0.U(j11)) ? 8388608 : 4194304;
                } else {
                    i14 = 12582912;
                }
                if ((i10 & 100663296) == 0) {
                    if ((i11 & 256) == 0) {
                        ngVarC = ngVar;
                        if (h0VarA0.M(ngVarC)) {
                            i17 = 67108864;
                        }
                        i12 |= i17;
                    } else {
                        ngVarC = ngVar;
                    }
                    i17 = androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    i12 |= i17;
                } else {
                    ngVarC = ngVar;
                }
                i15 = i11 & 512;
                if (i15 == 0) {
                    if ((805306368 & i10) == 0) {
                        i12 |= h0VarA0.M(jVar) ? 536870912 : 268435456;
                    }
                    i16 = i12;
                    if (h0VarA0.r((i12 & 306783379) == 306783378, i16 & 1)) {
                        h0VarA0.E();
                        g0Var3 = g0Var2;
                        z12 = z11;
                        j5Var2 = j5VarE;
                        j12 = jD;
                        ngVar2 = ngVarC;
                        j13 = j11;
                        jVar2 = jVar;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            if (i18 != 0) {
                                g0Var2 = androidx.compose.ui.g0.O;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if ((i11 & 32) != 0) {
                                j5VarE = mg.f24937a.e(h0VarA0, 6);
                                i16 &= -458753;
                            }
                            if ((i11 & 64) != 0) {
                                jD = mg.f24937a.d(h0VarA0, 6);
                                i16 &= -3670017;
                            }
                            if ((i11 & 128) != 0) {
                                jG = r6.g(jD, h0VarA0, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            } else {
                                jG = j11;
                            }
                            if ((i11 & 256) != 0) {
                                ngVarC = mg.f24937a.c(0.0f, 0.0f, 0.0f, 0.0f, h0VarA0, 24576, 15);
                                i16 &= -234881025;
                            }
                            if (i15 != 0) {
                                jVar3 = null;
                            }
                            long j14 = jD;
                            ng ngVar3 = ngVarC;
                            int i21 = i16;
                            androidx.compose.ui.graphics.j5 j5Var3 = j5VarE;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-1161000600, i21, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:391)");
                            }
                            int i22 = i21 >> 6;
                            int i23 = i21 >> 9;
                            androidx.compose.ui.g0 g0Var4 = g0Var2;
                            o(function02, g0Var4, j5Var3, j14, jG, ngVar3, jVar3, androidx.compose.runtime.internal.a0.e(632971498, true, new b(z11, function22, function2), h0VarA0, 54), h0VarA0, (i22 & org.objectweb.asm.w.Y1) | (i22 & 14) | i14 | (i23 & 896) | (i23 & 7168) | (57344 & i23) | (458752 & i23) | (i23 & 3670016), 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            z12 = z11;
                            g0Var3 = g0Var4;
                            j5Var2 = j5Var3;
                            j12 = j14;
                            j13 = jG;
                            ngVar2 = ngVar3;
                            jVar2 = jVar3;
                        } else {
                            h0VarA0.E();
                            if ((i11 & 32) != 0) {
                                i16 &= -458753;
                            }
                            if ((i11 & 64) != 0) {
                                i16 &= -3670017;
                            }
                            if ((i11 & 128) != 0) {
                                i16 &= -29360129;
                            }
                            if ((i11 & 256) != 0) {
                                i16 &= -234881025;
                            }
                            jG = j11;
                        }
                        jVar3 = jVar;
                        long j142 = jD;
                        ng ngVar32 = ngVarC;
                        int i212 = i16;
                        androidx.compose.ui.graphics.j5 j5Var32 = j5VarE;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        int i222 = i212 >> 6;
                        int i232 = i212 >> 9;
                        androidx.compose.ui.g0 g0Var42 = g0Var2;
                        o(function02, g0Var42, j5Var32, j142, jG, ngVar32, jVar3, androidx.compose.runtime.internal.a0.e(632971498, true, new b(z11, function22, function2), h0VarA0, 54), h0VarA0, (i222 & org.objectweb.asm.w.Y1) | (i222 & 14) | i14 | (i232 & 896) | (i232 & 7168) | (57344 & i232) | (458752 & i232) | (i232 & 3670016), 0);
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        z12 = z11;
                        g0Var3 = g0Var42;
                        j5Var2 = j5Var32;
                        j12 = j142;
                        j13 = jG;
                        ngVar2 = ngVar32;
                        jVar2 = jVar3;
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.pg
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return xg.l(function2, function22, function0, g0Var3, z12, j5Var2, j12, j13, ngVar2, jVar2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 805306368;
                i16 = i12;
                if (h0VarA0.r((i12 & 306783379) == 306783378, i16 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            z11 = z10;
            if ((196608 & i10) == 0) {
            }
            if ((1572864 & i10) == 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            if ((i10 & 100663296) == 0) {
            }
            i15 = i11 & 512;
            if (i15 == 0) {
            }
            i16 = i12;
            if (h0VarA0.r((i12 & 306783379) == 306783378, i16 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 16;
        if (i13 == 0) {
        }
        z11 = z10;
        if ((196608 & i10) == 0) {
        }
        if ((1572864 & i10) == 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        if ((i10 & 100663296) == 0) {
        }
        i15 = i11 & 512;
        if (i15 == 0) {
        }
        i16 = i12;
        if (h0VarA0.r((i12 & 306783379) == 306783378, i16 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fc  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void j(@qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, @qd.m ng ngVar, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        Function0<Unit> function02;
        int i12;
        androidx.compose.ui.graphics.j5 j5VarE;
        long jD;
        long j12;
        ng ngVarC;
        int i13;
        final androidx.compose.ui.g0 g0Var2;
        final androidx.compose.foundation.interaction.j jVar2;
        final androidx.compose.ui.graphics.j5 j5Var2;
        androidx.compose.runtime.h0 h0Var2;
        final ng ngVar2;
        final long j13;
        final long j14;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var3;
        long j15;
        boolean z10;
        androidx.compose.ui.graphics.j5 j5Var3;
        long j16;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.foundation.interaction.j jVar3;
        ng ngVar3;
        int i14;
        long j17;
        int i15;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1039585610);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.t0(function02) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        int i16 = i11 & 2;
        if (i16 == 0) {
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.M(g0Var) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i11 & 4) == 0) {
                    j5VarE = j5Var;
                    int i17 = h0VarA0.M(j5VarE) ? 256 : 128;
                    i12 |= i17;
                } else {
                    j5VarE = j5Var;
                }
                i12 |= i17;
            } else {
                j5VarE = j5Var;
            }
            if ((i10 & 3072) != 0) {
                jD = j10;
                i12 |= ((i11 & 8) == 0 && h0VarA0.U(jD)) ? 2048 : 1024;
            } else {
                jD = j10;
            }
            if ((i10 & 24576) != 0) {
                j12 = j11;
                i12 |= ((i11 & 16) == 0 && h0VarA0.U(j12)) ? 16384 : 8192;
            } else {
                j12 = j11;
            }
            if ((196608 & i10) != 0) {
                if ((i11 & 32) == 0) {
                    ngVarC = ngVar;
                    int i18 = h0VarA0.M(ngVarC) ? 131072 : 65536;
                    i12 |= i18;
                } else {
                    ngVarC = ngVar;
                }
                i12 |= i18;
            } else {
                ngVarC = ngVar;
            }
            i13 = i11 & 64;
            if (i13 == 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                i12 |= h0VarA0.M(jVar) ? 1048576 : 524288;
            }
            if ((i11 & 128) == 0) {
                i12 |= 12582912;
            } else if ((i10 & 12582912) == 0) {
                i12 |= h0VarA0.t0(function3) ? 8388608 : 4194304;
            }
            if (h0VarA0.r((4793491 & i12) == 4793490, i12 & 1)) {
                h0VarA0.E();
                g0Var2 = g0Var;
                jVar2 = jVar;
                j5Var2 = j5VarE;
                h0Var2 = h0VarA0;
                ngVar2 = ngVarC;
                j13 = jD;
                j14 = j12;
            } else {
                h0VarA0.u0();
                if ((i10 & 1) == 0 || h0VarA0.H()) {
                    androidx.compose.ui.g0 g0Var5 = i16 != 0 ? androidx.compose.ui.g0.O : g0Var;
                    if ((i11 & 4) != 0) {
                        j5VarE = mg.f24937a.e(h0VarA0, 6);
                        i12 &= -897;
                    }
                    androidx.compose.ui.graphics.j5 j5Var4 = j5VarE;
                    if ((i11 & 8) != 0) {
                        jD = mg.f24937a.d(h0VarA0, 6);
                        i12 &= -7169;
                    }
                    int i19 = i12;
                    long j18 = jD;
                    if ((i11 & 16) != 0) {
                        long jG = r6.g(j18, h0VarA0, (i19 >> 9) & 14);
                        i19 &= -57345;
                        j12 = jG;
                    }
                    int i20 = i19;
                    if ((i11 & 32) != 0) {
                        j15 = j18;
                        g0Var3 = g0Var5;
                        z10 = true;
                        ngVarC = mg.f24937a.c(0.0f, 0.0f, 0.0f, 0.0f, h0VarA0, 24576, 15);
                        i12 = i20 & (-458753);
                    } else {
                        g0Var3 = g0Var5;
                        j15 = j18;
                        z10 = true;
                        i12 = i20;
                    }
                    if (i13 != 0) {
                        j5Var3 = j5Var4;
                        j16 = j12;
                        g0Var4 = g0Var3;
                        jVar3 = null;
                    } else {
                        j5Var3 = j5Var4;
                        j16 = j12;
                        g0Var4 = g0Var3;
                        jVar3 = jVar;
                    }
                    ngVar3 = ngVarC;
                    i14 = 12582912;
                    j17 = j15;
                    i15 = 1039585610;
                } else {
                    h0VarA0.E();
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        i12 &= -458753;
                    }
                    jVar3 = jVar;
                    z10 = true;
                    ngVar3 = ngVarC;
                    j16 = j12;
                    i14 = 12582912;
                    i15 = 1039585610;
                    g0Var4 = g0Var;
                    j5Var3 = j5VarE;
                    j17 = jD;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(i15, i12, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:320)");
                }
                o(function02, g0Var4, j5Var3, j17, j16, ngVar3, jVar3, androidx.compose.runtime.internal.a0.e(-1233936436, z10, new a(function3), h0VarA0, 54), h0VarA0, (i12 & 14) | i14 | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (458752 & i12) | (i12 & 3670016), 0);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                h0Var2 = h0VarA0;
                g0Var2 = g0Var4;
                j5Var2 = j5Var3;
                j13 = j17;
                j14 = j16;
                ngVar2 = ngVar3;
                jVar2 = jVar3;
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.vg
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return xg.m(function0, g0Var2, j5Var2, j13, j14, ngVar2, jVar2, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i12 |= 48;
        if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        if ((i10 & 3072) != 0) {
        }
        if ((i10 & 24576) != 0) {
        }
        if ((196608 & i10) != 0) {
        }
        i13 = i11 & 64;
        if (i13 == 0) {
        }
        if ((i11 & 128) == 0) {
        }
        if (h0VarA0.r((4793491 & i12) == 4793490, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:236:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010c  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void k(final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, final Function0<Unit> function0, final androidx.compose.ui.text.v4 v4Var, final float f10, final float f11, final float f12, final float f13, final float f14, androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, ng ngVar, androidx.compose.foundation.interaction.j jVar, androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        long j12;
        int i18;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var2;
        final boolean z11;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final long j13;
        final long j14;
        final ng ngVar2;
        final androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.graphics.j5 j5VarE;
        androidx.compose.ui.g0 g0Var3;
        int i19;
        boolean z12;
        long jD;
        long jG;
        ng ngVarC;
        androidx.compose.foundation.interaction.j jVar3;
        long j15;
        androidx.compose.ui.graphics.j5 j5Var3;
        long j16;
        ng ngVar3;
        int i20;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(193103278);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                i13 |= h0VarA0.t0(function22) ? 32 : 16;
            }
            if ((i12 & 4) == 0) {
                i13 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    i13 |= h0VarA0.t0(function0) ? 256 : 128;
                }
                int i21 = 1024;
                if ((i12 & 8) != 0) {
                    i13 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        i13 |= h0VarA0.M(v4Var) ? 2048 : 1024;
                    }
                    if ((i12 & 16) == 0) {
                        i13 |= 24576;
                    } else {
                        if ((i10 & 24576) == 0) {
                            i13 |= h0VarA0.R(f10) ? 16384 : 8192;
                        }
                        if ((i12 & 32) != 0) {
                            i13 |= n.c.f61245m;
                        } else if ((i10 & n.c.f61245m) == 0) {
                            i13 |= h0VarA0.R(f11) ? 131072 : 65536;
                        }
                        if ((i12 & 64) != 0) {
                            i13 |= 1572864;
                        } else if ((i10 & 1572864) == 0) {
                            i13 |= h0VarA0.R(f12) ? 1048576 : 524288;
                        }
                        if ((i12 & 128) != 0) {
                            i13 |= 12582912;
                        } else {
                            if ((i10 & 12582912) == 0) {
                                i13 |= h0VarA0.R(f13) ? 8388608 : 4194304;
                            }
                            if ((i12 & 256) != 0) {
                                if ((i10 & 100663296) == 0) {
                                    i13 |= h0VarA0.R(f14) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                                }
                                i14 = i12 & 512;
                                if (i14 != 0) {
                                    i13 |= 805306368;
                                } else if ((i10 & 805306368) == 0) {
                                    i13 |= h0VarA0.M(g0Var) ? 536870912 : 268435456;
                                }
                                i15 = i12 & 1024;
                                if (i15 != 0) {
                                    i17 = i11 | 6;
                                    i16 = i15;
                                } else if ((i11 & 6) == 0) {
                                    i16 = i15;
                                    i17 = i11 | (h0VarA0.P(z10) ? 4 : 2);
                                } else {
                                    i16 = i15;
                                    i17 = i11;
                                }
                                if ((i11 & 48) == 0) {
                                    i17 |= ((i12 & 2048) == 0 && h0VarA0.M(j5Var)) ? 32 : 16;
                                }
                                if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                                    i17 |= ((i12 & 4096) == 0 && h0VarA0.U(j10)) ? 256 : 128;
                                }
                                if ((i11 & 3072) == 0) {
                                    j12 = j11;
                                    if ((i12 & 8192) == 0 && h0VarA0.U(j12)) {
                                        i21 = 2048;
                                    }
                                    i17 |= i21;
                                } else {
                                    j12 = j11;
                                }
                                if ((i11 & 24576) == 0) {
                                    i17 |= ((i12 & 16384) == 0 && h0VarA0.M(ngVar)) ? 16384 : 8192;
                                }
                                i18 = i12 & 32768;
                                if (i18 != 0) {
                                    i17 |= n.c.f61245m;
                                } else if ((i11 & n.c.f61245m) == 0) {
                                    i17 |= h0VarA0.M(jVar) ? 131072 : 65536;
                                }
                                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i17 & 74899) == 74898) ? false : true, i13 & 1)) {
                                    h0VarA0.u0();
                                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                                        androidx.compose.ui.g0 g0Var4 = i14 != 0 ? androidx.compose.ui.g0.O : g0Var;
                                        boolean z13 = i16 != 0 ? true : z10;
                                        if ((i12 & 2048) != 0) {
                                            j5VarE = mg.f24937a.e(h0VarA0, 6);
                                            i17 &= -113;
                                        } else {
                                            j5VarE = j5Var;
                                        }
                                        int i22 = i17;
                                        if ((i12 & 4096) != 0) {
                                            g0Var3 = g0Var4;
                                            i19 = i22 & (-897);
                                            z12 = z13;
                                            jD = mg.f24937a.d(h0VarA0, 6);
                                        } else {
                                            g0Var3 = g0Var4;
                                            i19 = i22;
                                            z12 = z13;
                                            jD = j10;
                                        }
                                        if ((i12 & 8192) != 0) {
                                            jG = r6.g(jD, h0VarA0, (i19 >> 6) & 14);
                                            i19 &= -7169;
                                        } else {
                                            jG = j11;
                                        }
                                        long j17 = jD;
                                        if ((i12 & 16384) != 0) {
                                            ngVarC = mg.f24937a.c(0.0f, 0.0f, 0.0f, 0.0f, h0VarA0, 24576, 15);
                                            h0Var2 = h0VarA0;
                                            i19 &= -57345;
                                        } else {
                                            h0Var2 = h0VarA0;
                                            ngVarC = ngVar;
                                        }
                                        jVar3 = i18 != 0 ? null : jVar;
                                        j15 = jG;
                                        j5Var3 = j5VarE;
                                        j16 = j17;
                                        ngVar3 = ngVarC;
                                        i20 = i19;
                                    } else {
                                        h0VarA0.E();
                                        if ((i12 & 2048) != 0) {
                                            i17 &= -113;
                                        }
                                        i20 = i17;
                                        if ((i12 & 4096) != 0) {
                                            i20 &= -897;
                                        }
                                        if ((i12 & 8192) != 0) {
                                            i20 &= -7169;
                                        }
                                        if ((i12 & 16384) != 0) {
                                            i20 &= -57345;
                                        }
                                        g0Var3 = g0Var;
                                        z12 = z10;
                                        j5Var3 = j5Var;
                                        j16 = j10;
                                        ngVar3 = ngVar;
                                        jVar3 = jVar;
                                        h0Var2 = h0VarA0;
                                        j15 = j12;
                                    }
                                    h0Var2.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(193103278, i13, i20, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:451)");
                                    }
                                    androidx.compose.ui.unit.i.f37235b.getClass();
                                    float f15 = androidx.compose.ui.unit.i.f37238e;
                                    float f16 = androidx.compose.ui.unit.i.f37238e;
                                    boolean z14 = z12;
                                    int i23 = i20;
                                    androidx.compose.runtime.internal.g gVarE = androidx.compose.runtime.internal.a0.e(-827388388, true, new c(z14, f10, f11, f12, f13, function22, f14, function2), h0Var2, 54);
                                    int i24 = i13 >> 6;
                                    int i25 = (i24 & org.objectweb.asm.w.Y1) | (i24 & 14) | 3456 | ((i13 >> 15) & 57344);
                                    int i26 = i23 << 12;
                                    androidx.compose.ui.g0 g0Var5 = g0Var3;
                                    p(function0, v4Var, f15, f16, g0Var5, j5Var3, j16, j15, ngVar3, jVar3, gVarE, h0Var2, i25 | (458752 & i26) | (3670016 & i26) | (29360128 & i26) | (234881024 & i26) | (i26 & androidx.media3.common.z.J), 6, 0);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    ngVar2 = ngVar3;
                                    jVar2 = jVar3;
                                    j14 = j15;
                                    j5Var2 = j5Var3;
                                    j13 = j16;
                                    z11 = z14;
                                    g0Var2 = g0Var5;
                                } else {
                                    h0Var2 = h0VarA0;
                                    h0Var2.E();
                                    g0Var2 = g0Var;
                                    z11 = z10;
                                    j5Var2 = j5Var;
                                    j13 = j10;
                                    j14 = j11;
                                    ngVar2 = ngVar;
                                    jVar2 = jVar;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.wg
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return xg.n(function2, function22, function0, v4Var, f10, f11, f12, f13, f14, g0Var2, z11, j5Var2, j13, j14, ngVar2, jVar2, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i13 |= 100663296;
                            i14 = i12 & 512;
                            if (i14 != 0) {
                            }
                            i15 = i12 & 1024;
                            if (i15 != 0) {
                            }
                            if ((i11 & 48) == 0) {
                            }
                            if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                            }
                            if ((i11 & 3072) == 0) {
                            }
                            if ((i11 & 24576) == 0) {
                            }
                            i18 = i12 & 32768;
                            if (i18 != 0) {
                            }
                            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i17 & 74899) == 74898) ? false : true, i13 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        if ((i12 & 256) != 0) {
                        }
                        i14 = i12 & 512;
                        if (i14 != 0) {
                        }
                        i15 = i12 & 1024;
                        if (i15 != 0) {
                        }
                        if ((i11 & 48) == 0) {
                        }
                        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                        }
                        if ((i11 & 3072) == 0) {
                        }
                        if ((i11 & 24576) == 0) {
                        }
                        i18 = i12 & 32768;
                        if (i18 != 0) {
                        }
                        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i17 & 74899) == 74898) ? false : true, i13 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    if ((i12 & 32) != 0) {
                    }
                    if ((i12 & 64) != 0) {
                    }
                    if ((i12 & 128) != 0) {
                    }
                    if ((i12 & 256) != 0) {
                    }
                    i14 = i12 & 512;
                    if (i14 != 0) {
                    }
                    i15 = i12 & 1024;
                    if (i15 != 0) {
                    }
                    if ((i11 & 48) == 0) {
                    }
                    if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                    }
                    if ((i11 & 3072) == 0) {
                    }
                    if ((i11 & 24576) == 0) {
                    }
                    i18 = i12 & 32768;
                    if (i18 != 0) {
                    }
                    if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i17 & 74899) == 74898) ? false : true, i13 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                if ((i12 & 16) == 0) {
                }
                if ((i12 & 32) != 0) {
                }
                if ((i12 & 64) != 0) {
                }
                if ((i12 & 128) != 0) {
                }
                if ((i12 & 256) != 0) {
                }
                i14 = i12 & 512;
                if (i14 != 0) {
                }
                i15 = i12 & 1024;
                if (i15 != 0) {
                }
                if ((i11 & 48) == 0) {
                }
                if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                }
                if ((i11 & 3072) == 0) {
                }
                if ((i11 & 24576) == 0) {
                }
                i18 = i12 & 32768;
                if (i18 != 0) {
                }
                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i17 & 74899) == 74898) ? false : true, i13 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            int i212 = 1024;
            if ((i12 & 8) != 0) {
            }
            if ((i12 & 16) == 0) {
            }
            if ((i12 & 32) != 0) {
            }
            if ((i12 & 64) != 0) {
            }
            if ((i12 & 128) != 0) {
            }
            if ((i12 & 256) != 0) {
            }
            i14 = i12 & 512;
            if (i14 != 0) {
            }
            i15 = i12 & 1024;
            if (i15 != 0) {
            }
            if ((i11 & 48) == 0) {
            }
            if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
            }
            if ((i11 & 3072) == 0) {
            }
            if ((i11 & 24576) == 0) {
            }
            i18 = i12 & 32768;
            if (i18 != 0) {
            }
            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i17 & 74899) == 74898) ? false : true, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        if ((i12 & 4) == 0) {
        }
        int i2122 = 1024;
        if ((i12 & 8) != 0) {
        }
        if ((i12 & 16) == 0) {
        }
        if ((i12 & 32) != 0) {
        }
        if ((i12 & 64) != 0) {
        }
        if ((i12 & 128) != 0) {
        }
        if ((i12 & 256) != 0) {
        }
        i14 = i12 & 512;
        if (i14 != 0) {
        }
        i15 = i12 & 1024;
        if (i15 != 0) {
        }
        if ((i11 & 48) == 0) {
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
        }
        if ((i11 & 3072) == 0) {
        }
        if ((i11 & 24576) == 0) {
        }
        i18 = i12 & 32768;
        if (i18 != 0) {
        }
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i17 & 74899) == 74898) ? false : true, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(Function2 function2, Function2 function22, Function0 function0, androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, ng ngVar, androidx.compose.foundation.interaction.j jVar, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        i(function2, function22, function0, g0Var, z10, j5Var, j10, j11, ngVar, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(Function0 function0, androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, ng ngVar, androidx.compose.foundation.interaction.j jVar, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        j(function0, g0Var, j5Var, j10, j11, ngVar, jVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(Function2 function2, Function2 function22, Function0 function0, androidx.compose.ui.text.v4 v4Var, float f10, float f11, float f12, float f13, float f14, androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, ng ngVar, androidx.compose.foundation.interaction.j jVar, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        k(function2, function22, function0, v4Var, f10, f11, f12, f13, f14, g0Var, z10, j5Var, j10, j11, ngVar, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00fd  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void o(@qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, @qd.m ng ngVar, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        Function0<Unit> function02;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        androidx.compose.ui.graphics.j5 j5Var2;
        long j12;
        long j13;
        ng ngVarC;
        int i13;
        androidx.compose.foundation.interaction.j jVar2;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.ui.graphics.j5 j5Var3;
        androidx.compose.runtime.h0 h0Var2;
        final ng ngVar2;
        final long j14;
        final long j15;
        final androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.graphics.j5 j5VarH;
        long jD;
        androidx.compose.ui.g0 g0Var4;
        int i14;
        long j16;
        androidx.compose.ui.g0 g0Var5;
        ng ngVar3;
        androidx.compose.foundation.interaction.j jVar4;
        androidx.compose.ui.graphics.j5 j5Var4;
        long j17;
        long j18;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(748201188);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.t0(function02) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        int i15 = i11 & 2;
        if (i15 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i11 & 4) == 0) {
                    j5Var2 = j5Var;
                    int i16 = h0VarA0.M(j5Var2) ? 256 : 128;
                    i12 |= i16;
                } else {
                    j5Var2 = j5Var;
                }
                i12 |= i16;
            } else {
                j5Var2 = j5Var;
            }
            if ((i10 & 3072) != 0) {
                j12 = j10;
                i12 |= ((i11 & 8) == 0 && h0VarA0.U(j12)) ? 2048 : 1024;
            } else {
                j12 = j10;
            }
            if ((i10 & 24576) != 0) {
                j13 = j11;
                i12 |= ((i11 & 16) == 0 && h0VarA0.U(j13)) ? 16384 : 8192;
            } else {
                j13 = j11;
            }
            if ((196608 & i10) != 0) {
                if ((i11 & 32) == 0) {
                    ngVarC = ngVar;
                    int i17 = h0VarA0.M(ngVarC) ? 131072 : 65536;
                    i12 |= i17;
                } else {
                    ngVarC = ngVar;
                }
                i12 |= i17;
            } else {
                ngVarC = ngVar;
            }
            i13 = i11 & 64;
            if (i13 == 0) {
                i12 |= 1572864;
            } else {
                if ((1572864 & i10) == 0) {
                    jVar2 = jVar;
                    i12 |= h0VarA0.M(jVar2) ? 1048576 : 524288;
                }
                if ((i11 & 128) == 0) {
                    if ((i10 & 12582912) == 0) {
                        i12 |= h0VarA0.t0(function2) ? 8388608 : 4194304;
                    }
                    if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
                        h0VarA0.E();
                        g0Var3 = g0Var2;
                        j5Var3 = j5Var2;
                        h0Var2 = h0VarA0;
                        ngVar2 = ngVarC;
                        j14 = j12;
                        j15 = j13;
                        jVar3 = jVar2;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            androidx.compose.ui.g0 g0Var6 = i15 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            if ((i11 & 4) != 0) {
                                i12 &= -897;
                                j5VarH = mg.f24937a.h(h0VarA0, 6);
                            } else {
                                j5VarH = j5Var2;
                            }
                            if ((i11 & 8) != 0) {
                                jD = mg.f24937a.d(h0VarA0, 6);
                                i12 &= -7169;
                            } else {
                                jD = j12;
                            }
                            if ((i11 & 16) != 0) {
                                long jG = r6.g(jD, h0VarA0, (i12 >> 9) & 14);
                                i12 &= -57345;
                                j13 = jG;
                            }
                            int i18 = i12;
                            if ((i11 & 32) != 0) {
                                j16 = jD;
                                g0Var4 = g0Var6;
                                i14 = 6;
                                ngVarC = mg.f24937a.c(0.0f, 0.0f, 0.0f, 0.0f, h0VarA0, 24576, 15);
                                i12 = i18 & (-458753);
                            } else {
                                g0Var4 = g0Var6;
                                i14 = 6;
                                j16 = jD;
                                i12 = i18;
                            }
                            if (i13 != 0) {
                                g0Var5 = g0Var4;
                                jVar4 = null;
                                ngVar3 = ngVarC;
                            } else {
                                g0Var5 = g0Var4;
                                ngVar3 = ngVarC;
                                jVar4 = jVar2;
                            }
                            j5Var4 = j5VarH;
                            j17 = j16;
                            j18 = j13;
                        } else {
                            h0VarA0.E();
                            if ((i11 & 4) != 0) {
                                i12 &= -897;
                            }
                            if ((i11 & 8) != 0) {
                                i12 &= -7169;
                            }
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                i12 &= -458753;
                            }
                            i14 = 6;
                            g0Var5 = g0Var2;
                            j5Var4 = j5Var2;
                            ngVar3 = ngVarC;
                            j17 = j12;
                            j18 = j13;
                            jVar4 = jVar2;
                        }
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(748201188, i12, -1, "androidx.compose.material3.FloatingActionButton (FloatingActionButton.kt:118)");
                        }
                        androidx.compose.ui.text.v4 v4VarE = ma0.e(c0.i0.f67252a.n(), h0VarA0, i14);
                        c0.k0 k0Var = c0.k0.f67377a;
                        int i19 = i12 << 9;
                        p(function02, v4VarE, k0Var.c(), k0Var.a(), g0Var5, j5Var4, j17, j18, ngVar3, jVar4, function2, h0VarA0, (i12 & 14) | 3456 | (57344 & i19) | (458752 & i19) | (3670016 & i19) | (29360128 & i19) | (234881024 & i19) | (i19 & androidx.media3.common.z.J), (i12 >> 21) & 14, 0);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        h0Var2 = h0VarA0;
                        g0Var3 = g0Var5;
                        j5Var3 = j5Var4;
                        j14 = j17;
                        j15 = j18;
                        ngVar2 = ngVar3;
                        jVar3 = jVar4;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.ug
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return xg.q(function0, g0Var3, j5Var3, j14, j15, ngVar2, jVar3, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 12582912;
                if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            jVar2 = jVar;
            if ((i11 & 128) == 0) {
            }
            if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        if ((i10 & 3072) != 0) {
        }
        if ((i10 & 24576) != 0) {
        }
        if ((196608 & i10) != 0) {
        }
        i13 = i11 & 64;
        if (i13 == 0) {
        }
        jVar2 = jVar;
        if ((i11 & 128) == 0) {
        }
        if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:189:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0110  */
    /* JADX WARN: Type inference failed for: r1v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v28 */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void p(final Function0<Unit> function0, final androidx.compose.ui.text.v4 v4Var, final float f10, final float f11, androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, ng ngVar, androidx.compose.foundation.interaction.j jVar, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        Function0<Unit> function02;
        int i13;
        float f12;
        androidx.compose.ui.g0 g0Var2;
        androidx.compose.ui.graphics.j5 j5Var2;
        int i14;
        long jG;
        int i15;
        int i16;
        int i17;
        int i18;
        final ng ngVar2;
        final androidx.compose.foundation.interaction.j jVar2;
        final androidx.compose.ui.g0 g0Var3;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.graphics.j5 j5Var3;
        final long j12;
        final long j13;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.graphics.j5 j5VarH;
        long jD;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.foundation.interaction.j jVar3;
        long j14;
        int i19;
        boolean z10;
        boolean z11;
        ng ngVarC;
        androidx.compose.foundation.interaction.j jVar4;
        long j15;
        androidx.compose.ui.graphics.j5 j5Var4;
        long j16;
        ?? r12;
        androidx.compose.foundation.interaction.j jVar5;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(121669932);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i10 & 6) == 0) {
                i13 = (h0VarA0.t0(function02) ? 4 : 2) | i10;
            } else {
                i13 = i10;
            }
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else if ((i10 & 48) == 0) {
            i13 |= h0VarA0.M(v4Var) ? 32 : 16;
        }
        if ((i12 & 4) != 0) {
            i13 |= androidx.media3.exoplayer.i5.R0;
        } else if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i13 |= h0VarA0.R(f10) ? 256 : 128;
        }
        if ((i12 & 8) != 0) {
            i13 |= 3072;
            f12 = f11;
        } else {
            f12 = f11;
            if ((i10 & 3072) == 0) {
                i13 |= h0VarA0.R(f12) ? 2048 : 1024;
            }
        }
        int i20 = i12 & 16;
        if (i20 != 0) {
            i13 |= 24576;
        } else {
            if ((i10 & 24576) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 16384 : 8192;
            }
            if ((196608 & i10) != 0) {
                if ((i12 & 32) == 0) {
                    j5Var2 = j5Var;
                    int i21 = h0VarA0.M(j5Var2) ? 131072 : 65536;
                    i13 |= i21;
                } else {
                    j5Var2 = j5Var;
                }
                i13 |= i21;
            } else {
                j5Var2 = j5Var;
            }
            if ((1572864 & i10) != 0) {
                i14 = i13 | (((i12 & 64) == 0 && h0VarA0.U(j10)) ? 1048576 : 524288);
            } else {
                i14 = i13;
            }
            if ((i10 & 12582912) != 0) {
                jG = j11;
                i14 |= ((i12 & 128) == 0 && h0VarA0.U(jG)) ? 8388608 : 4194304;
            } else {
                jG = j11;
            }
            if ((i10 & 100663296) == 0) {
                i14 |= ((i12 & 256) == 0 && h0VarA0.M(ngVar)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
            }
            i15 = i12 & 512;
            if (i15 != 0) {
                if ((i10 & 805306368) == 0) {
                    i16 = i15;
                    i14 |= h0VarA0.M(jVar) ? 536870912 : 268435456;
                }
                if ((i12 & 1024) != 0) {
                    i17 = i11 | 6;
                } else if ((i11 & 6) == 0) {
                    i17 = i11 | (h0VarA0.t0(function2) ? 4 : 2);
                } else {
                    i17 = i11;
                }
                i18 = i17;
                if (h0VarA0.r(((i14 & 306783379) == 306783378 && (i18 & 3) == 2) ? false : true, i14 & 1)) {
                    h0VarA0.u0();
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        androidx.compose.ui.g0 g0Var5 = i20 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        if ((i12 & 32) != 0) {
                            i14 &= -458753;
                            j5VarH = mg.f24937a.h(h0VarA0, 6);
                        } else {
                            j5VarH = j5Var2;
                        }
                        if ((i12 & 64) != 0) {
                            jD = mg.f24937a.d(h0VarA0, 6);
                            i14 &= -3670017;
                        } else {
                            jD = j10;
                        }
                        if ((i12 & 128) != 0) {
                            jG = r6.g(jD, h0VarA0, (i14 >> 18) & 14);
                            i14 &= -29360129;
                        }
                        int i22 = i14;
                        if ((i12 & 256) != 0) {
                            j14 = jD;
                            g0Var4 = g0Var5;
                            i19 = i18;
                            jVar3 = null;
                            z10 = true;
                            z11 = false;
                            ngVarC = mg.f24937a.c(0.0f, 0.0f, 0.0f, 0.0f, h0VarA0, 24576, 15);
                            i14 = i22 & (-234881025);
                        } else {
                            g0Var4 = g0Var5;
                            jVar3 = null;
                            j14 = jD;
                            i19 = i18;
                            z10 = true;
                            z11 = false;
                            ngVarC = ngVar;
                            i14 = i22;
                        }
                        g0Var2 = g0Var4;
                        jVar4 = i16 != 0 ? jVar3 : jVar;
                        j15 = jG;
                        j5Var4 = j5VarH;
                        j16 = j14;
                        r12 = z10;
                    } else {
                        h0VarA0.E();
                        if ((i12 & 32) != 0) {
                            i14 &= -458753;
                        }
                        if ((i12 & 64) != 0) {
                            i14 &= -3670017;
                        }
                        if ((i12 & 128) != 0) {
                            i14 &= -29360129;
                        }
                        if ((i12 & 256) != 0) {
                            i14 &= -234881025;
                        }
                        jVar3 = null;
                        j5Var4 = j5Var2;
                        j15 = jG;
                        i19 = i18;
                        r12 = 1;
                        z11 = false;
                        j16 = j10;
                        ngVarC = ngVar;
                        jVar4 = jVar;
                    }
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(121669932, i14, i19, "androidx.compose.material3.FloatingActionButton (FloatingActionButton.kt:145)");
                    }
                    if (jVar4 == null) {
                        h0VarA0.N(-282833393);
                        Object objR0 = h0VarA0.r0();
                        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                            objR0 = androidx.compose.foundation.interaction.i.a();
                            h0VarA0.h0(objR0);
                        }
                        jVar5 = (androidx.compose.foundation.interaction.j) objR0;
                        h0VarA0.J();
                    } else {
                        h0VarA0.N(960707016);
                        h0VarA0.J();
                        jVar5 = jVar4;
                    }
                    Object objR02 = h0VarA0.r0();
                    if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR02 = new sg();
                        h0VarA0.h0(objR02);
                    }
                    int i23 = i14 >> 6;
                    t10.f(function02, androidx.compose.ui.semantics.y.f(g0Var2, z11, (Function1) objR02, r12, jVar3), false, j5Var4, j16, j15, ngVarC.g(), ((androidx.compose.ui.unit.i) ((androidx.compose.animation.core.p) ngVarC.f(jVar5, h0VarA0, (i14 >> 21) & org.objectweb.asm.w.Y1)).getValue()).u(), null, jVar5, androidx.compose.runtime.internal.a0.e(-1779603465, r12, new d(j15, v4Var, f10, f12, function2), h0VarA0, 54), h0VarA0, (i14 & 14) | (i23 & 7168) | (57344 & i23) | (i23 & org.objectweb.asm.w.f117652d), 6, 260);
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                    ngVar2 = ngVarC;
                    jVar2 = jVar4;
                    g0Var3 = g0Var2;
                    h0Var2 = h0VarA0;
                    j5Var3 = j5Var4;
                    j13 = j16;
                    j12 = j15;
                } else {
                    h0VarA0.E();
                    ngVar2 = ngVar;
                    jVar2 = jVar;
                    g0Var3 = g0Var2;
                    h0Var2 = h0VarA0;
                    j5Var3 = j5Var2;
                    j12 = jG;
                    j13 = j10;
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.tg
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return xg.s(function0, v4Var, f10, f11, g0Var3, j5Var3, j13, j12, ngVar2, jVar2, function2, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i14 |= 805306368;
            i16 = i15;
            if ((i12 & 1024) != 0) {
            }
            i18 = i17;
            if (h0VarA0.r(((i14 & 306783379) == 306783378 && (i18 & 3) == 2) ? false : true, i14 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        if ((196608 & i10) != 0) {
        }
        if ((1572864 & i10) != 0) {
        }
        if ((i10 & 12582912) != 0) {
        }
        if ((i10 & 100663296) == 0) {
        }
        i15 = i12 & 512;
        if (i15 != 0) {
        }
        i16 = i15;
        if ((i12 & 1024) != 0) {
        }
        i18 = i17;
        if (h0VarA0.r(((i14 & 306783379) == 306783378 && (i18 & 3) == 2) ? false : true, i14 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(Function0 function0, androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, ng ngVar, androidx.compose.foundation.interaction.j jVar, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        o(function0, g0Var, j5Var, j10, j11, ngVar, jVar, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.n.f35988b.getClass();
        androidx.compose.ui.semantics.h0.U1(k0Var, androidx.compose.ui.semantics.n.f35989c);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(Function0 function0, androidx.compose.ui.text.v4 v4Var, float f10, float f11, androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, ng ngVar, androidx.compose.foundation.interaction.j jVar, Function2 function2, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        p(function0, v4Var, f10, f11, g0Var, j5Var, j10, j11, ngVar, jVar, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00fd  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void t(@qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, @qd.m ng ngVar, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        Function0<Unit> function02;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        androidx.compose.ui.graphics.j5 j5Var2;
        long j12;
        long j13;
        ng ngVarC;
        int i13;
        androidx.compose.foundation.interaction.j jVar2;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.ui.graphics.j5 j5Var3;
        androidx.compose.runtime.h0 h0Var2;
        final ng ngVar2;
        final long j14;
        final long j15;
        final androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.graphics.j5 j5VarG;
        int i14;
        long jD;
        long j16;
        long j17;
        int i15;
        ng ngVar3;
        androidx.compose.foundation.interaction.j jVar4;
        androidx.compose.ui.graphics.j5 j5Var4;
        long j18;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1274576261);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.t0(function02) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        int i16 = i11 & 2;
        if (i16 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i11 & 4) == 0) {
                    j5Var2 = j5Var;
                    int i17 = h0VarA0.M(j5Var2) ? 256 : 128;
                    i12 |= i17;
                } else {
                    j5Var2 = j5Var;
                }
                i12 |= i17;
            } else {
                j5Var2 = j5Var;
            }
            if ((i10 & 3072) != 0) {
                j12 = j10;
                i12 |= ((i11 & 8) == 0 && h0VarA0.U(j12)) ? 2048 : 1024;
            } else {
                j12 = j10;
            }
            if ((i10 & 24576) != 0) {
                j13 = j11;
                i12 |= ((i11 & 16) == 0 && h0VarA0.U(j13)) ? 16384 : 8192;
            } else {
                j13 = j11;
            }
            if ((196608 & i10) != 0) {
                if ((i11 & 32) == 0) {
                    ngVarC = ngVar;
                    int i18 = h0VarA0.M(ngVarC) ? 131072 : 65536;
                    i12 |= i18;
                } else {
                    ngVarC = ngVar;
                }
                i12 |= i18;
            } else {
                ngVarC = ngVar;
            }
            i13 = i11 & 64;
            if (i13 == 0) {
                i12 |= 1572864;
            } else {
                if ((1572864 & i10) == 0) {
                    jVar2 = jVar;
                    i12 |= h0VarA0.M(jVar2) ? 1048576 : 524288;
                }
                if ((i11 & 128) == 0) {
                    if ((i10 & 12582912) == 0) {
                        i12 |= h0VarA0.t0(function2) ? 8388608 : 4194304;
                    }
                    if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
                        h0VarA0.E();
                        g0Var3 = g0Var2;
                        j5Var3 = j5Var2;
                        h0Var2 = h0VarA0;
                        ngVar2 = ngVarC;
                        j14 = j12;
                        j15 = j13;
                        jVar3 = jVar2;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            androidx.compose.ui.g0 g0Var4 = i16 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            if ((i11 & 4) != 0) {
                                i12 &= -897;
                                j5VarG = mg.f24937a.g(h0VarA0, 6);
                            } else {
                                j5VarG = j5Var2;
                            }
                            if ((i11 & 8) != 0) {
                                i14 = i12 & (-7169);
                                jD = mg.f24937a.d(h0VarA0, 6);
                            } else {
                                i14 = i12;
                                jD = j12;
                            }
                            if ((i11 & 16) != 0) {
                                long jG = r6.g(jD, h0VarA0, (i14 >> 9) & 14);
                                i14 &= -57345;
                                j13 = jG;
                            }
                            int i19 = i14;
                            if ((i11 & 32) != 0) {
                                j16 = jD;
                                ngVarC = mg.f24937a.c(0.0f, 0.0f, 0.0f, 0.0f, h0VarA0, 24576, 15);
                                i12 = i19 & (-458753);
                            } else {
                                j16 = jD;
                                i12 = i19;
                            }
                            if (i13 != 0) {
                                g0Var2 = g0Var4;
                                j5Var4 = j5VarG;
                                j17 = j16;
                                i15 = 1274576261;
                                jVar4 = null;
                                ngVar3 = ngVarC;
                            } else {
                                g0Var2 = g0Var4;
                                j17 = j16;
                                i15 = 1274576261;
                                ngVar3 = ngVarC;
                                jVar4 = jVar2;
                                j5Var4 = j5VarG;
                            }
                            j18 = j13;
                        } else {
                            h0VarA0.E();
                            if ((i11 & 4) != 0) {
                                i12 &= -897;
                            }
                            if ((i11 & 8) != 0) {
                                i12 &= -7169;
                            }
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                i12 &= -458753;
                            }
                            ngVar3 = ngVarC;
                            j17 = j12;
                            j18 = j13;
                            jVar4 = jVar2;
                            i15 = 1274576261;
                            j5Var4 = j5Var2;
                        }
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(i15, i12, -1, "androidx.compose.material3.LargeFloatingActionButton (FloatingActionButton.kt:262)");
                        }
                        c0.l0 l0Var = c0.l0.f67438a;
                        o(function02, androidx.compose.foundation.layout.u9.A(g0Var2, l0Var.c(), l0Var.a(), 0.0f, 0.0f, 12, null), j5Var4, j17, j18, ngVar3, jVar4, function2, h0VarA0, i12 & 33554318, 0);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        g0Var3 = g0Var2;
                        h0Var2 = h0VarA0;
                        j5Var3 = j5Var4;
                        j14 = j17;
                        j15 = j18;
                        ngVar2 = ngVar3;
                        jVar3 = jVar4;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.qg
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return xg.u(function0, g0Var3, j5Var3, j14, j15, ngVar2, jVar3, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 12582912;
                if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            jVar2 = jVar;
            if ((i11 & 128) == 0) {
            }
            if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        if ((i10 & 3072) != 0) {
        }
        if ((i10 & 24576) != 0) {
        }
        if ((196608 & i10) != 0) {
        }
        i13 = i11 & 64;
        if (i13 == 0) {
        }
        jVar2 = jVar;
        if ((i11 & 128) == 0) {
        }
        if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(Function0 function0, androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, ng ngVar, androidx.compose.foundation.interaction.j jVar, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        t(function0, g0Var, j5Var, j10, j11, ngVar, jVar, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00fd  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void v(@qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, @qd.m ng ngVar, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        Function0<Unit> function02;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        androidx.compose.ui.graphics.j5 j5Var2;
        long j12;
        long j13;
        ng ngVarC;
        int i13;
        androidx.compose.foundation.interaction.j jVar2;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.ui.graphics.j5 j5Var3;
        androidx.compose.runtime.h0 h0Var2;
        final ng ngVar2;
        final long j14;
        final long j15;
        final androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.graphics.j5 j5VarI;
        int i14;
        long jD;
        long j16;
        long j17;
        int i15;
        ng ngVar3;
        androidx.compose.foundation.interaction.j jVar4;
        androidx.compose.ui.graphics.j5 j5Var4;
        long j18;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(26608441);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.t0(function02) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        int i16 = i11 & 2;
        if (i16 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i11 & 4) == 0) {
                    j5Var2 = j5Var;
                    int i17 = h0VarA0.M(j5Var2) ? 256 : 128;
                    i12 |= i17;
                } else {
                    j5Var2 = j5Var;
                }
                i12 |= i17;
            } else {
                j5Var2 = j5Var;
            }
            if ((i10 & 3072) != 0) {
                j12 = j10;
                i12 |= ((i11 & 8) == 0 && h0VarA0.U(j12)) ? 2048 : 1024;
            } else {
                j12 = j10;
            }
            if ((i10 & 24576) != 0) {
                j13 = j11;
                i12 |= ((i11 & 16) == 0 && h0VarA0.U(j13)) ? 16384 : 8192;
            } else {
                j13 = j11;
            }
            if ((196608 & i10) != 0) {
                if ((i11 & 32) == 0) {
                    ngVarC = ngVar;
                    int i18 = h0VarA0.M(ngVarC) ? 131072 : 65536;
                    i12 |= i18;
                } else {
                    ngVarC = ngVar;
                }
                i12 |= i18;
            } else {
                ngVarC = ngVar;
            }
            i13 = i11 & 64;
            if (i13 == 0) {
                i12 |= 1572864;
            } else {
                if ((1572864 & i10) == 0) {
                    jVar2 = jVar;
                    i12 |= h0VarA0.M(jVar2) ? 1048576 : 524288;
                }
                if ((i11 & 128) == 0) {
                    if ((i10 & 12582912) == 0) {
                        i12 |= h0VarA0.t0(function2) ? 8388608 : 4194304;
                    }
                    if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
                        h0VarA0.E();
                        g0Var3 = g0Var2;
                        j5Var3 = j5Var2;
                        h0Var2 = h0VarA0;
                        ngVar2 = ngVarC;
                        j14 = j12;
                        j15 = j13;
                        jVar3 = jVar2;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            androidx.compose.ui.g0 g0Var4 = i16 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            if ((i11 & 4) != 0) {
                                i12 &= -897;
                                j5VarI = mg.f24937a.i(h0VarA0, 6);
                            } else {
                                j5VarI = j5Var2;
                            }
                            if ((i11 & 8) != 0) {
                                i14 = i12 & (-7169);
                                jD = mg.f24937a.d(h0VarA0, 6);
                            } else {
                                i14 = i12;
                                jD = j12;
                            }
                            if ((i11 & 16) != 0) {
                                long jG = r6.g(jD, h0VarA0, (i14 >> 9) & 14);
                                i14 &= -57345;
                                j13 = jG;
                            }
                            int i19 = i14;
                            if ((i11 & 32) != 0) {
                                j16 = jD;
                                ngVarC = mg.f24937a.c(0.0f, 0.0f, 0.0f, 0.0f, h0VarA0, 24576, 15);
                                i12 = i19 & (-458753);
                            } else {
                                j16 = jD;
                                i12 = i19;
                            }
                            if (i13 != 0) {
                                g0Var2 = g0Var4;
                                j5Var4 = j5VarI;
                                j17 = j16;
                                i15 = 26608441;
                                jVar4 = null;
                                ngVar3 = ngVarC;
                            } else {
                                g0Var2 = g0Var4;
                                j17 = j16;
                                i15 = 26608441;
                                ngVar3 = ngVarC;
                                jVar4 = jVar2;
                                j5Var4 = j5VarI;
                            }
                            j18 = j13;
                        } else {
                            h0VarA0.E();
                            if ((i11 & 4) != 0) {
                                i12 &= -897;
                            }
                            if ((i11 & 8) != 0) {
                                i12 &= -7169;
                            }
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                i12 &= -458753;
                            }
                            ngVar3 = ngVarC;
                            j17 = j12;
                            j18 = j13;
                            jVar4 = jVar2;
                            i15 = 26608441;
                            j5Var4 = j5Var2;
                        }
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(i15, i12, -1, "androidx.compose.material3.SmallFloatingActionButton (FloatingActionButton.kt:207)");
                        }
                        c0.q0 q0Var = c0.q0.f67718a;
                        o(function02, androidx.compose.foundation.layout.u9.A(g0Var2, q0Var.c(), q0Var.a(), 0.0f, 0.0f, 12, null), j5Var4, j17, j18, ngVar3, jVar4, function2, h0VarA0, i12 & 33554318, 0);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        g0Var3 = g0Var2;
                        h0Var2 = h0VarA0;
                        j5Var3 = j5Var4;
                        j14 = j17;
                        j15 = j18;
                        ngVar2 = ngVar3;
                        jVar3 = jVar4;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.rg
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return xg.w(function0, g0Var3, j5Var3, j14, j15, ngVar2, jVar3, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 12582912;
                if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            jVar2 = jVar;
            if ((i11 & 128) == 0) {
            }
            if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        if ((i10 & 3072) != 0) {
        }
        if ((i10 & 24576) != 0) {
        }
        if ((196608 & i10) != 0) {
        }
        i13 = i11 & 64;
        if (i13 == 0) {
        }
        jVar2 = jVar;
        if ((i11 & 128) == 0) {
        }
        if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(Function0 function0, androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, ng ngVar, androidx.compose.foundation.interaction.j jVar, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        v(function0, g0Var, j5Var, j10, j11, ngVar, jVar, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }
}