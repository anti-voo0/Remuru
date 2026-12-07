package androidx.compose.material;

import androidx.compose.material.internal.o;
import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ExposedDropdownMenu.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJë\u0001\u0010#\u001a\u00020\"2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u000b2\b\b\u0002\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u000b2\b\b\u0002\u0010\u0018\u001a\u00020\u000b2\b\b\u0002\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u000b2\b\b\u0002\u0010\u001b\u001a\u00020\u000b2\b\b\u0002\u0010\u001c\u001a\u00020\u000b2\b\b\u0002\u0010\u001d\u001a\u00020\u000b2\b\b\u0002\u0010\u001e\u001a\u00020\u000b2\b\b\u0002\u0010\u001f\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u000b2\b\b\u0002\u0010!\u001a\u00020\u000bH\u0007¢\u0006\u0004\b#\u0010$Jë\u0001\u0010)\u001a\u00020\"2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010%\u001a\u00020\u000b2\b\b\u0002\u0010&\u001a\u00020\u000b2\b\b\u0002\u0010'\u001a\u00020\u000b2\b\b\u0002\u0010(\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u000b2\b\b\u0002\u0010\u0018\u001a\u00020\u000b2\b\b\u0002\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u000b2\b\b\u0002\u0010\u001b\u001a\u00020\u000b2\b\b\u0002\u0010\u001c\u001a\u00020\u000b2\b\b\u0002\u0010\u001d\u001a\u00020\u000b2\b\b\u0002\u0010\u001e\u001a\u00020\u000b2\b\b\u0002\u0010\u001f\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u000b2\b\b\u0002\u0010!\u001a\u00020\u000bH\u0007¢\u0006\u0004\b)\u0010$¨\u0006*"}, d2 = {"Landroidx/compose/material/pa;", "", "<init>", "()V", "", "expanded", "Lkotlin/Function0;", "", "onIconClick", "e", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/graphics/h2;", "textColor", "disabledTextColor", "backgroundColor", "cursorColor", "errorCursorColor", "focusedIndicatorColor", "unfocusedIndicatorColor", "disabledIndicatorColor", "errorIndicatorColor", "leadingIconColor", "disabledLeadingIconColor", "errorLeadingIconColor", "trailingIconColor", "focusedTrailingIconColor", "disabledTrailingIconColor", "errorTrailingIconColor", "focusedLabelColor", "unfocusedLabelColor", "disabledLabelColor", "errorLabelColor", "placeholderColor", "disabledPlaceholderColor", "Landroidx/compose/material/zn;", "k", "(JJJJJJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/h0;IIII)Landroidx/compose/material/zn;", "focusedBorderColor", "unfocusedBorderColor", "disabledBorderColor", "errorBorderColor", "j", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@ga
@SourceDebugExtension({"SMAP\nExposedDropdownMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material/ExposedDropdownMenuDefaults\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,671:1\n1047#2,6:672\n1047#2,6:678\n75#3:684\n75#3:685\n*S KotlinDebug\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material/ExposedDropdownMenuDefaults\n*L\n236#1:672,6\n241#1:678,6\n293#1:684\n391#1:685\n*E\n"})
public final class pa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final pa f18616a = new pa();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f18617b = 0;

    private pa() {
    }

    public static Unit a(androidx.compose.ui.semantics.k0 k0Var) {
        return Unit.f107790a;
    }

    public static Unit d() {
        return Unit.f107790a;
    }

    private static final Unit f() {
        return Unit.f107790a;
    }

    private static final Unit g(androidx.compose.ui.semantics.k0 k0Var) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 10444, key = 726122713, startOffset = 10235)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit h(boolean z10, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(726122713, i10, -1, "androidx.compose.material.ExposedDropdownMenuDefaults.TrailingIcon.<anonymous> (ExposedDropdownMenu.kt:241)");
            }
            bc.e(o.a.f17696a.a(), "Trailing icon for exposed dropdown menu", androidx.compose.ui.draw.b0.a(androidx.compose.ui.g0.O, z10 ? 180.0f : 360.0f), 0L, h0Var, 48, 8);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(pa paVar, boolean z10, Function0 function0, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        paVar.e(z10, function0, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 10450, key = 876077373, startOffset = 9783)
    @ga
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public final void e(final boolean z10, @qd.m Function0<Unit> function0, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        final Function0<Unit> function02;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(876077373);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function0) ? 32 : 16;
        }
        if (h0VarA0.r((i12 & 19) != 18, i12 & 1)) {
            if (i13 != 0) {
                Object objR0 = h0VarA0.r0();
                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = new la();
                    h0VarA0.h0(objR0);
                }
                function02 = (Function0) objR0;
            } else {
                function02 = function0;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(876077373, i12, -1, "androidx.compose.material.ExposedDropdownMenuDefaults.TrailingIcon (ExposedDropdownMenu.kt:235)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            Object objR02 = h0VarA0.r0();
            if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = new ma();
                h0VarA0.h0(objR02);
            }
            yb.c(function02, androidx.compose.ui.semantics.y.c(aVar, (Function1) objR02), false, null, androidx.compose.runtime.internal.a0.e(726122713, true, new Function2() { // from class: androidx.compose.material.na
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return pa.h(z10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0VarA0, 54), h0VarA0, ((i12 >> 3) & 14) | 24576, 12);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
            function02 = function0;
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.oa
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return pa.i(this.f18391a, z10, function02, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 22237, key = 1162641182, startOffset = 19031)
    @qd.l
    @androidx.compose.runtime.q
    public final zn j(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11, int i12, int i13) {
        long j32;
        long j33;
        long jW;
        long j34;
        long jW2;
        long j35;
        long jW3;
        long j36;
        long jW4;
        long j37;
        long jW5 = (i13 & 1) != 0 ? androidx.compose.ui.graphics.h2.w(((androidx.compose.ui.graphics.h2) h0Var.f0(d7.a())).M(), ((Number) h0Var.f0(c7.c())).floatValue(), 0.0f, 0.0f, 0.0f, 14, null) : j10;
        long jW6 = (i13 & 2) != 0 ? androidx.compose.ui.graphics.h2.w(jW5, a7.f16251a.b(h0Var, 6), 0.0f, 0.0f, 0.0f, 14, null) : j11;
        if ((i13 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j32 = androidx.compose.ui.graphics.h2.f32506n;
        } else {
            j32 = j12;
        }
        long j38 = (i13 & 8) != 0 ? sc.f19294a.a(h0Var, 6).j() : j13;
        long jD = (i13 & 16) != 0 ? sc.f19294a.a(h0Var, 6).d() : j14;
        long jW7 = (i13 & 32) != 0 ? androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).j(), a7.f16251a.c(h0Var, 6), 0.0f, 0.0f, 0.0f, 14, null) : j15;
        long jW8 = (i13 & 64) != 0 ? androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).i(), a7.f16251a.b(h0Var, 6), 0.0f, 0.0f, 0.0f, 14, null) : j16;
        if ((i13 & 128) != 0) {
            long j39 = jW8;
            jW = androidx.compose.ui.graphics.h2.w(j39, a7.f16251a.b(h0Var, 6), 0.0f, 0.0f, 0.0f, 14, null);
            j33 = j39;
        } else {
            j33 = jW8;
            jW = j17;
        }
        long jD2 = (i13 & 256) != 0 ? sc.f19294a.a(h0Var, 6).d() : j18;
        long jW9 = (i13 & 512) != 0 ? androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).i(), 0.54f, 0.0f, 0.0f, 0.0f, 14, null) : j19;
        if ((i13 & 1024) != 0) {
            long j40 = jW9;
            jW2 = androidx.compose.ui.graphics.h2.w(j40, a7.f16251a.b(h0Var, 6), 0.0f, 0.0f, 0.0f, 14, null);
            j34 = j40;
        } else {
            j34 = jW9;
            jW2 = j20;
        }
        long j41 = (i13 & 2048) != 0 ? j34 : j21;
        long jW10 = (i13 & 4096) != 0 ? androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).i(), 0.54f, 0.0f, 0.0f, 0.0f, 14, null) : j22;
        long jW11 = (i13 & 8192) != 0 ? androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).j(), a7.f16251a.c(h0Var, 6), 0.0f, 0.0f, 0.0f, 14, null) : j23;
        if ((i13 & 16384) != 0) {
            long j42 = jW10;
            jW3 = androidx.compose.ui.graphics.h2.w(j42, a7.f16251a.b(h0Var, 6), 0.0f, 0.0f, 0.0f, 14, null);
            j35 = j42;
        } else {
            j35 = jW10;
            jW3 = j24;
        }
        long jD3 = (32768 & i13) != 0 ? sc.f19294a.a(h0Var, 6).d() : j25;
        long jW12 = (65536 & i13) != 0 ? androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).j(), a7.f16251a.c(h0Var, 6), 0.0f, 0.0f, 0.0f, 14, null) : j26;
        long jW13 = (131072 & i13) != 0 ? androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).i(), a7.f16251a.d(h0Var, 6), 0.0f, 0.0f, 0.0f, 14, null) : j27;
        if ((262144 & i13) != 0) {
            long j43 = jW13;
            jW4 = androidx.compose.ui.graphics.h2.w(j43, a7.f16251a.b(h0Var, 6), 0.0f, 0.0f, 0.0f, 14, null);
            j36 = j43;
        } else {
            j36 = jW13;
            jW4 = j28;
        }
        long jD4 = (524288 & i13) != 0 ? sc.f19294a.a(h0Var, 6).d() : j29;
        long jW14 = (1048576 & i13) != 0 ? androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).i(), a7.f16251a.d(h0Var, 6), 0.0f, 0.0f, 0.0f, 14, null) : j30;
        long jW15 = (i13 & 2097152) != 0 ? androidx.compose.ui.graphics.h2.w(jW14, a7.f16251a.b(h0Var, 6), 0.0f, 0.0f, 0.0f, 14, null) : j31;
        if (androidx.compose.runtime.j0.G()) {
            j37 = jW15;
            androidx.compose.runtime.j0.Q(1162641182, i10, i11, "androidx.compose.material.ExposedDropdownMenuDefaults.outlinedTextFieldColors (ExposedDropdownMenu.kt:417)");
        } else {
            j37 = jW15;
        }
        long j44 = j35;
        q7 q7Var = new q7(jW5, jW6, j38, jD, jW7, j33, jD2, jW, j34, jW2, j41, j44, jW11, jW3, jD3, j32, jW12, j36, jW4, jD4, jW14, j37, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return q7Var;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 16427, key = 1208167904, startOffset = 13071)
    @qd.l
    @androidx.compose.runtime.q
    public final zn k(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11, int i12, int i13) {
        long j32;
        long jW;
        long j33;
        long jW2;
        long j34;
        long jW3;
        long j35;
        long jW4;
        long j36;
        long jW5 = (i13 & 1) != 0 ? androidx.compose.ui.graphics.h2.w(((androidx.compose.ui.graphics.h2) h0Var.f0(d7.a())).M(), ((Number) h0Var.f0(c7.c())).floatValue(), 0.0f, 0.0f, 0.0f, 14, null) : j10;
        long jW6 = (i13 & 2) != 0 ? androidx.compose.ui.graphics.h2.w(jW5, a7.f16251a.b(h0Var, 6), 0.0f, 0.0f, 0.0f, 14, null) : j11;
        long jW7 = (i13 & 4) != 0 ? androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null) : j12;
        long j37 = (i13 & 8) != 0 ? sc.f19294a.a(h0Var, 6).j() : j13;
        long jD = (i13 & 16) != 0 ? sc.f19294a.a(h0Var, 6).d() : j14;
        long jW8 = (i13 & 32) != 0 ? androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).j(), a7.f16251a.c(h0Var, 6), 0.0f, 0.0f, 0.0f, 14, null) : j15;
        long jW9 = (i13 & 64) != 0 ? androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).i(), 0.42f, 0.0f, 0.0f, 0.0f, 14, null) : j16;
        if ((i13 & 128) != 0) {
            long j38 = jW9;
            jW = androidx.compose.ui.graphics.h2.w(j38, a7.f16251a.b(h0Var, 6), 0.0f, 0.0f, 0.0f, 14, null);
            j32 = j38;
        } else {
            j32 = jW9;
            jW = j17;
        }
        long jD2 = (i13 & 256) != 0 ? sc.f19294a.a(h0Var, 6).d() : j18;
        long jW10 = (i13 & 512) != 0 ? androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).i(), 0.54f, 0.0f, 0.0f, 0.0f, 14, null) : j19;
        if ((i13 & 1024) != 0) {
            long j39 = jW10;
            jW2 = androidx.compose.ui.graphics.h2.w(j39, a7.f16251a.b(h0Var, 6), 0.0f, 0.0f, 0.0f, 14, null);
            j33 = j39;
        } else {
            j33 = jW10;
            jW2 = j20;
        }
        long j40 = (i13 & 2048) != 0 ? j33 : j21;
        long jW11 = (i13 & 4096) != 0 ? androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).i(), 0.54f, 0.0f, 0.0f, 0.0f, 14, null) : j22;
        long jW12 = (i13 & 8192) != 0 ? androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).j(), a7.f16251a.c(h0Var, 6), 0.0f, 0.0f, 0.0f, 14, null) : j23;
        if ((i13 & 16384) != 0) {
            long j41 = jW11;
            jW3 = androidx.compose.ui.graphics.h2.w(j41, a7.f16251a.b(h0Var, 6), 0.0f, 0.0f, 0.0f, 14, null);
            j34 = j41;
        } else {
            j34 = jW11;
            jW3 = j24;
        }
        long jD3 = (32768 & i13) != 0 ? sc.f19294a.a(h0Var, 6).d() : j25;
        long jW13 = (65536 & i13) != 0 ? androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).j(), a7.f16251a.c(h0Var, 6), 0.0f, 0.0f, 0.0f, 14, null) : j26;
        long jW14 = (131072 & i13) != 0 ? androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).i(), a7.f16251a.d(h0Var, 6), 0.0f, 0.0f, 0.0f, 14, null) : j27;
        if ((262144 & i13) != 0) {
            long j42 = jW14;
            jW4 = androidx.compose.ui.graphics.h2.w(j42, a7.f16251a.b(h0Var, 6), 0.0f, 0.0f, 0.0f, 14, null);
            j35 = j42;
        } else {
            j35 = jW14;
            jW4 = j28;
        }
        long jD4 = (524288 & i13) != 0 ? sc.f19294a.a(h0Var, 6).d() : j29;
        long jW15 = (1048576 & i13) != 0 ? androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).i(), a7.f16251a.d(h0Var, 6), 0.0f, 0.0f, 0.0f, 14, null) : j30;
        long jW16 = (i13 & 2097152) != 0 ? androidx.compose.ui.graphics.h2.w(jW15, a7.f16251a.b(h0Var, 6), 0.0f, 0.0f, 0.0f, 14, null) : j31;
        if (androidx.compose.runtime.j0.G()) {
            j36 = jW16;
            androidx.compose.runtime.j0.Q(1208167904, i10, i11, "androidx.compose.material.ExposedDropdownMenuDefaults.textFieldColors (ExposedDropdownMenu.kt:322)");
        } else {
            j36 = jW16;
        }
        long j43 = j34;
        q7 q7Var = new q7(jW5, jW6, j37, jD, jW8, j32, jD2, jW, j33, jW2, j40, j43, jW12, jW3, jD3, jW7, jW13, j35, jW4, jD4, jW15, j36, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return q7Var;
    }
}