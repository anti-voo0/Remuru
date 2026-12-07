package androidx.compose.material;

import androidx.compose.foundation.layout.t;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Chip.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0092\u0001\u0010\u0015\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0015\b\u0002\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u000f2\u001c\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u0011¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001aÈ\u0001\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u00182\u0015\b\u0002\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u000f2\u0015\b\u0002\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u000f2\u0015\b\u0002\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u000f2\u001c\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u0011¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0013H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\"\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\"\u0014\u0010\"\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001f\"\u0014\u0010$\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001f\"\u0014\u0010&\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u001f\"\u0014\u0010)\u001a\u00020'8\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010\u001f\"\u0014\u0010+\u001a\u00020'8\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010\u001f\"\u0014\u0010-\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010\u001f¨\u00061²\u0006\f\u0010/\u001a\u00020.8\nX\u008a\u0084\u0002²\u0006\f\u00100\u001a\u00020.8\nX\u008a\u0084\u0002"}, d2 = {"Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/g0;", "modifier", "", "enabled", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/foundation/l1;", "border", "Landroidx/compose/material/n5;", "colors", "Landroidx/compose/runtime/q;", "leadingIcon", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f9;", "Lkotlin/ExtensionFunctionType;", "content", "k", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Landroidx/compose/foundation/l1;Landroidx/compose/material/n5;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "selected", "Landroidx/compose/material/ki;", "selectedIcon", "trailingIcon", "s", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Landroidx/compose/foundation/l1;Landroidx/compose/material/ki;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V", "Landroidx/compose/ui/unit/i;", "a", "F", "HorizontalPadding", "b", "LeadingIconStartSpacing", "c", "LeadingIconEndSpacing", "d", "TrailingIconSpacing", "", "e", "SurfaceOverlayOpacity", "f", "SelectedOverlayOpacity", "g", "SelectedIconContainerSize", "Landroidx/compose/ui/graphics/h2;", "contentColor", "leadingIconContentColor", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Chip.kt\nandroidx/compose/material/ChipKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,728:1\n1047#2,6:729\n1047#2,6:735\n85#3:741\n85#3:780\n113#4:742\n113#4:781\n113#4:782\n113#4:939\n113#4:940\n113#4:941\n113#4:942\n113#4:943\n99#5,6:743\n106#5:779\n99#5,6:783\n99#5,6:898\n106#5:934\n106#5:938\n79#6,6:749\n86#6,3:764\n89#6,2:773\n93#6:778\n79#6,6:789\n86#6,3:804\n89#6,2:813\n79#6,6:827\n86#6,3:842\n89#6,2:851\n79#6,6:863\n86#6,3:878\n89#6,2:887\n93#6:892\n93#6:896\n79#6,6:904\n86#6,3:919\n89#6,2:928\n93#6:933\n93#6:937\n347#7,9:755\n356#7,3:775\n347#7,9:795\n356#7:815\n347#7,9:833\n356#7:853\n347#7,9:869\n356#7,3:889\n357#7,2:894\n347#7,9:910\n356#7,3:930\n357#7,2:935\n4206#8,6:767\n4206#8,6:807\n4206#8,6:845\n4206#8,6:881\n4206#8,6:922\n70#9:816\n66#9,10:817\n70#9:854\n68#9,8:855\n77#9:893\n77#9:897\n*S KotlinDebug\n*F\n+ 1 Chip.kt\nandroidx/compose/material/ChipKt\n*L\n104#1:729,6\n201#1:735,6\n128#1:741\n101#1:780\n120#1:742\n217#1:781\n225#1:782\n707#1:939\n710#1:940\n713#1:941\n716#1:942\n727#1:943\n114#1:743,6\n114#1:779\n211#1:783,6\n269#1:898,6\n269#1:934\n211#1:938\n114#1:749,6\n114#1:764,3\n114#1:773,2\n114#1:778\n211#1:789,6\n211#1:804,3\n211#1:813,2\n233#1:827,6\n233#1:842,3\n233#1:851,2\n256#1:863,6\n256#1:878,3\n256#1:887,2\n256#1:892\n233#1:896\n269#1:904,6\n269#1:919,3\n269#1:928,2\n269#1:933\n211#1:937\n114#1:755,9\n114#1:775,3\n211#1:795,9\n211#1:815\n233#1:833,9\n233#1:853\n256#1:869,9\n256#1:889,3\n233#1:894,2\n269#1:910,9\n269#1:930,3\n211#1:935,2\n114#1:767,6\n211#1:807,6\n233#1:845,6\n256#1:881,6\n269#1:922,6\n233#1:816\n233#1:817,10\n256#1:854\n256#1:855,8\n256#1:893\n233#1:897\n*E\n"})
public final class z5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f20068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f20069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f20070e = 0.12f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f20071f = 0.16f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f20066a = 12;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f20067b = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f20072g = 24;

    static {
        float f10 = 8;
        f20068c = f10;
        f20069d = f10;
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0114  */
    @androidx.compose.runtime.internal.k0(endOffset = 6309, key = -1232125330, startOffset = 4109)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @ga
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void k(@qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m androidx.compose.foundation.l1 l1Var, @qd.m n5 n5Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        Function0<Unit> function02;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z11;
        int i14;
        androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.ui.graphics.j5 j5Var2;
        int i15;
        n5 n5Var2;
        int i16;
        int i17;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.foundation.l1 l1Var2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z12;
        final androidx.compose.foundation.interaction.j jVar3;
        final androidx.compose.ui.graphics.j5 j5Var3;
        final n5 n5Var3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.graphics.j5 j5VarD;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        boolean z13;
        androidx.compose.runtime.h0 h0Var3;
        n5 n5VarA;
        androidx.compose.ui.graphics.j5 j5Var4;
        androidx.compose.foundation.l1 l1Var3;
        boolean z14;
        androidx.compose.foundation.interaction.j jVar4;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1232125330);
        if ((i10 & 6) == 0) {
            function02 = function0;
            i12 = (h0VarA0.t0(function02) ? 4 : 2) | i10;
        } else {
            function02 = function0;
            i12 = i10;
        }
        int i18 = i11 & 2;
        if (i18 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        jVar2 = jVar;
                        i12 |= h0VarA0.M(jVar2) ? 2048 : 1024;
                    }
                    if ((i10 & 24576) != 0) {
                        if ((i11 & 16) == 0) {
                            j5Var2 = j5Var;
                            int i19 = h0VarA0.M(j5Var2) ? 16384 : 8192;
                            i12 |= i19;
                        } else {
                            j5Var2 = j5Var;
                        }
                        i12 |= i19;
                    } else {
                        j5Var2 = j5Var;
                    }
                    i15 = i11 & 32;
                    if (i15 != 0) {
                        if ((196608 & i10) == 0) {
                            i12 |= h0VarA0.M(l1Var) ? 131072 : 65536;
                        }
                        if ((1572864 & i10) == 0) {
                            if ((i11 & 64) == 0) {
                                n5Var2 = n5Var;
                                int i20 = h0VarA0.M(n5Var2) ? 1048576 : 524288;
                                i12 |= i20;
                            } else {
                                n5Var2 = n5Var;
                            }
                            i12 |= i20;
                        } else {
                            n5Var2 = n5Var;
                        }
                        i16 = i11 & 128;
                        if (i16 != 0) {
                            i12 |= 12582912;
                            i17 = i15;
                        } else {
                            i17 = i15;
                            if ((i10 & 12582912) == 0) {
                                i12 |= h0VarA0.t0(function2) ? 8388608 : 4194304;
                            }
                        }
                        if ((i10 & 100663296) == 0) {
                            i12 |= h0VarA0.t0(function3) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                if (i18 != 0) {
                                    g0Var2 = androidx.compose.ui.g0.O;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i14 != 0) {
                                    jVar2 = null;
                                }
                                if ((i11 & 16) != 0) {
                                    androidx.compose.foundation.shape.e eVarE = sc.f19294a.b(h0VarA0, 6).e();
                                    androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(50);
                                    j5VarD = eVarE.d(fVarB, fVarB, fVarB, fVarB);
                                    i12 &= -57345;
                                } else {
                                    j5VarD = j5Var2;
                                }
                                androidx.compose.foundation.l1 l1Var4 = i17 != 0 ? null : l1Var;
                                if ((i11 & 64) != 0) {
                                    function23 = null;
                                    z13 = false;
                                    n5VarA = o5.f18336a.a(0L, 0L, 0L, 0L, 0L, 0L, h0VarA0, 1572864, 63);
                                    h0Var3 = h0VarA0;
                                    i12 &= -3670017;
                                } else {
                                    function23 = null;
                                    z13 = false;
                                    h0Var3 = h0VarA0;
                                    n5VarA = n5Var2;
                                }
                                j5Var4 = j5VarD;
                                l1Var3 = l1Var4;
                                z14 = z11;
                                if (i16 != 0) {
                                    function24 = function23;
                                    jVar4 = jVar2;
                                } else {
                                    jVar4 = jVar2;
                                    function24 = function2;
                                }
                            } else {
                                h0VarA0.E();
                                if ((i11 & 16) != 0) {
                                    i12 &= -57345;
                                }
                                if ((i11 & 64) != 0) {
                                    i12 &= -3670017;
                                }
                                n5 n5Var4 = n5Var2;
                                j5Var4 = j5Var2;
                                n5VarA = n5Var4;
                                l1Var3 = l1Var;
                                function24 = function2;
                                jVar4 = jVar2;
                                function23 = null;
                                z13 = false;
                                h0Var3 = h0VarA0;
                                z14 = z11;
                            }
                            h0Var3.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-1232125330, i12, -1, "androidx.compose.material.Chip (Chip.kt:99)");
                            }
                            int i21 = ((i12 >> 6) & 14) | ((i12 >> 15) & org.objectweb.asm.w.Y1);
                            final androidx.compose.runtime.d9 d9VarB = n5VarA.b(z14, h0Var3, i21);
                            Object objR0 = h0Var3.r0();
                            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR0 = new w5();
                                h0Var3.h0(objR0);
                            }
                            final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25 = function24;
                            final n5 n5Var5 = n5VarA;
                            final boolean z15 = z14;
                            h0Var2 = h0Var3;
                            il.k(function02, androidx.compose.ui.semantics.y.f(g0Var2, z13, (Function1) objR0, 1, function23), z14, j5Var4, ((androidx.compose.ui.graphics.h2) n5VarA.a(z14, h0Var3, i21).getValue()).M(), androidx.compose.ui.graphics.h2.w(((androidx.compose.ui.graphics.h2) d9VarB.getValue()).M(), 1.0f, 0.0f, 0.0f, 0.0f, 14, null), l1Var3, 0.0f, jVar4, androidx.compose.runtime.internal.a0.e(-1849195083, true, new Function2() { // from class: androidx.compose.material.x5
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return z5.n(d9VarB, function25, n5Var5, z15, function3, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            }, h0Var3, 54), h0Var2, (i12 & 14) | 805306368 | (i12 & 896) | ((i12 >> 3) & 7168) | (3670016 & (i12 << 3)) | ((i12 << 15) & 234881024), 128);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            n5Var3 = n5Var5;
                            function22 = function25;
                            g0Var3 = g0Var2;
                            z12 = z14;
                            j5Var3 = j5Var4;
                            l1Var2 = l1Var3;
                            jVar3 = jVar4;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            l1Var2 = l1Var;
                            function22 = function2;
                            g0Var3 = g0Var2;
                            z12 = z11;
                            jVar3 = jVar2;
                            j5Var3 = j5Var2;
                            n5Var3 = n5Var2;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.y5
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return z5.r(function0, g0Var3, z12, jVar3, j5Var3, l1Var2, n5Var3, function22, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= n.c.f61245m;
                    if ((1572864 & i10) == 0) {
                    }
                    i16 = i11 & 128;
                    if (i16 != 0) {
                    }
                    if ((i10 & 100663296) == 0) {
                    }
                    if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                jVar2 = jVar;
                if ((i10 & 24576) != 0) {
                }
                i15 = i11 & 32;
                if (i15 != 0) {
                }
                if ((1572864 & i10) == 0) {
                }
                i16 = i11 & 128;
                if (i16 != 0) {
                }
                if ((i10 & 100663296) == 0) {
                }
                if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            z11 = z10;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            jVar2 = jVar;
            if ((i10 & 24576) != 0) {
            }
            i15 = i11 & 32;
            if (i15 != 0) {
            }
            if ((1572864 & i10) == 0) {
            }
            i16 = i11 & 128;
            if (i16 != 0) {
            }
            if ((i10 & 100663296) == 0) {
            }
            if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        z11 = z10;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        jVar2 = jVar;
        if ((i10 & 24576) != 0) {
        }
        i15 = i11 & 32;
        if (i15 != 0) {
        }
        if ((1572864 & i10) == 0) {
        }
        i16 = i11 & 128;
        if (i16 != 0) {
        }
        if ((i10 & 100663296) == 0) {
        }
        if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    private static final long l(androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9Var) {
        return d9Var.getValue().M();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.n.f35988b.getClass();
        androidx.compose.ui.semantics.h0.U1(k0Var, androidx.compose.ui.semantics.n.f35989c);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 6307, key = -1849195083, startOffset = 4916)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit n(androidx.compose.runtime.d9 d9Var, final Function2 function2, final n5 n5Var, final boolean z10, final Function3 function3, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1849195083, i10, -1, "androidx.compose.material.Chip.<anonymous> (Chip.kt:111)");
            }
            androidx.compose.runtime.y0.f(c7.c().e(Float.valueOf(androidx.compose.ui.graphics.h2.A(l(d9Var)))), androidx.compose.runtime.internal.a0.e(1808091765, true, new Function2() { // from class: androidx.compose.material.u5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return z5.o(function2, n5Var, z10, function3, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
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
    @androidx.compose.runtime.internal.k0(endOffset = 6301, key = 1808091765, startOffset = 4998)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit o(final Function2 function2, final n5 n5Var, final boolean z10, final Function3 function3, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1808091765, i10, -1, "androidx.compose.material.Chip.<anonymous>.<anonymous> (Chip.kt:112)");
            }
            hq.l(sc.f19294a.c(h0Var, 6).d(), androidx.compose.runtime.internal.a0.e(1507027814, true, new Function2() { // from class: androidx.compose.material.t5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return z5.p(function2, n5Var, z10, function3, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0Var, 54), h0Var, 48);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 6291, key = 1507027814, startOffset = 5069)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit p(Function2 function2, n5 n5Var, boolean z10, Function3 function3, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1507027814, i10, -1, "androidx.compose.material.Chip.<anonymous>.<anonymous>.<anonymous> (Chip.kt:113)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.d8.w(androidx.compose.foundation.layout.u9.b(aVar, 0.0f, o5.f18336a.d(), 1, null), function2 == null ? f20066a : 0, 0.0f, f20066a, 0.0f, 10, null);
            androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(androidx.compose.foundation.layout.t.f10416a.w(), androidx.compose.ui.e.f31990a.q(), h0Var, 54);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarW);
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
            Function2 function2A = n.a(aVar2, h0Var, f1VarE, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar2.g());
            androidx.compose.foundation.layout.h9 h9Var = androidx.compose.foundation.layout.h9.f10034a;
            if (function2 != null) {
                h0Var.N(1856981007);
                androidx.compose.foundation.layout.x9.a(androidx.compose.foundation.layout.u9.B(aVar, f20067b), h0Var, 6);
                androidx.compose.runtime.d9 d9VarC = n5Var.c(z10, h0Var, 0);
                androidx.compose.runtime.y0.g(new androidx.compose.runtime.h6[]{d7.a().e(androidx.compose.ui.graphics.h2.n(((androidx.compose.ui.graphics.h2) d9VarC.getValue()).M())), c7.c().e(Float.valueOf(androidx.compose.ui.graphics.h2.A(((androidx.compose.ui.graphics.h2) d9VarC.getValue()).M())))}, function2, h0Var, androidx.compose.runtime.h6.f30453i);
                androidx.compose.foundation.layout.x9.a(androidx.compose.foundation.layout.u9.B(aVar, f20068c), h0Var, 6);
                h0Var.J();
            } else {
                h0Var.N(1857512440);
                h0Var.J();
            }
            function3.r(h9Var, h0Var, 6);
            h0Var.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    private static final long q(androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9Var) {
        return d9Var.getValue().M();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(Function0 function0, androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.j5 j5Var, androidx.compose.foundation.l1 l1Var, n5 n5Var, Function2 function2, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        k(function0, g0Var, z10, jVar, j5Var, l1Var, n5Var, function2, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:189:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010e  */
    @androidx.compose.runtime.internal.k0(endOffset = 13461, key = 69602198, startOffset = 8513)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @ga
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void s(final boolean z10, @qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m androidx.compose.foundation.l1 l1Var, @qd.m ki kiVar, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.l final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        boolean z12;
        int i15;
        int i16;
        androidx.compose.foundation.l1 l1Var2;
        int i17;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.foundation.interaction.j jVar2;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final ki kiVar2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        final androidx.compose.foundation.l1 l1Var3;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z13;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.graphics.j5 j5VarD;
        androidx.compose.ui.g0 g0Var4;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        int i24;
        int i25;
        int i26;
        int i27;
        ki kiVarB;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function210;
        androidx.compose.foundation.interaction.j jVar3;
        int i28;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211;
        ki kiVar3;
        androidx.compose.ui.g0 g0Var5;
        int i29;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(69602198);
        if ((i10 & 6) == 0) {
            i13 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i10 & 48) == 0) {
            i13 |= h0VarA0.t0(function0) ? 32 : 16;
        }
        int i30 = i12 & 4;
        if (i30 != 0) {
            i13 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i14 = i12 & 8;
            if (i14 == 0) {
                i13 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    z12 = z11;
                    i13 |= h0VarA0.P(z12) ? 2048 : 1024;
                }
                i15 = i12 & 16;
                if (i15 != 0) {
                    i13 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        i13 |= h0VarA0.M(jVar) ? 16384 : 8192;
                    }
                    if ((i10 & n.c.f61245m) == 0) {
                        i13 |= ((i12 & 32) == 0 && h0VarA0.M(j5Var)) ? 131072 : 65536;
                    }
                    i16 = i12 & 64;
                    if (i16 == 0) {
                        i13 |= 1572864;
                        l1Var2 = l1Var;
                    } else {
                        l1Var2 = l1Var;
                        if ((i10 & 1572864) == 0) {
                            i13 |= h0VarA0.M(l1Var2) ? 1048576 : 524288;
                        }
                    }
                    if ((i10 & 12582912) == 0) {
                        if ((i12 & 128) != 0) {
                            i29 = 4194304;
                            i13 |= i29;
                        } else {
                            if ((16777216 & i10) == 0 ? h0VarA0.M(kiVar) : h0VarA0.t0(kiVar)) {
                                i29 = 8388608;
                            }
                            i13 |= i29;
                        }
                    }
                    i17 = i12 & 256;
                    if (i17 == 0) {
                        i13 |= 100663296;
                        function24 = function2;
                    } else {
                        function24 = function2;
                        if ((i10 & 100663296) == 0) {
                            i13 |= h0VarA0.t0(function24) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                    }
                    i18 = i12 & 512;
                    if (i18 != 0) {
                        if ((i10 & 805306368) == 0) {
                            i19 = i18;
                            i13 |= h0VarA0.t0(function22) ? 536870912 : 268435456;
                        }
                        i20 = i12 & 1024;
                        if (i20 != 0) {
                            i22 = i11 | 6;
                            i21 = i20;
                        } else if ((i11 & 6) == 0) {
                            i21 = i20;
                            i22 = i11 | (h0VarA0.t0(function23) ? 4 : 2);
                        } else {
                            i21 = i20;
                            i22 = i11;
                        }
                        if ((i11 & 48) == 0) {
                            i22 |= h0VarA0.t0(function3) ? 32 : 16;
                        }
                        i23 = i22;
                        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i23 & 19) == 18) ? false : true, i13 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var6 = i30 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                boolean z14 = i14 != 0 ? true : z12;
                                androidx.compose.foundation.interaction.j jVar4 = i15 != 0 ? null : jVar;
                                if ((i12 & 32) != 0) {
                                    androidx.compose.foundation.shape.e eVarE = sc.f19294a.b(h0VarA0, 6).e();
                                    androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(50);
                                    i13 &= -458753;
                                    j5VarD = eVarE.d(fVarB, fVarB, fVarB, fVarB);
                                } else {
                                    j5VarD = j5Var;
                                }
                                int i31 = i13;
                                androidx.compose.foundation.l1 l1Var4 = i16 != 0 ? null : l1Var2;
                                if ((i12 & 128) != 0) {
                                    i24 = i17;
                                    i26 = i21;
                                    i25 = i19;
                                    g0Var4 = g0Var6;
                                    function28 = null;
                                    i27 = i23;
                                    kiVarB = o5.f18336a.b(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, h0VarA0, 805306368, 511);
                                    h0VarA0 = h0VarA0;
                                    i31 &= -29360129;
                                } else {
                                    g0Var4 = g0Var6;
                                    function28 = null;
                                    i24 = i17;
                                    i25 = i19;
                                    i26 = i21;
                                    i27 = i23;
                                    kiVarB = kiVar;
                                }
                                Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function212 = i24 != 0 ? function28 : function2;
                                Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function213 = i25 != 0 ? function28 : function22;
                                function29 = i26 != 0 ? function28 : function23;
                                function210 = function213;
                                z12 = z14;
                                jVar3 = jVar4;
                                i28 = i31;
                                l1Var2 = l1Var4;
                                function211 = function212;
                                kiVar3 = kiVarB;
                                g0Var5 = g0Var4;
                            } else {
                                h0VarA0.E();
                                if ((i12 & 32) != 0) {
                                    i13 &= -458753;
                                }
                                if ((i12 & 128) != 0) {
                                    i13 &= -29360129;
                                }
                                androidx.compose.ui.g0 g0Var7 = g0Var2;
                                i28 = i13;
                                g0Var5 = g0Var7;
                                jVar3 = jVar;
                                j5VarD = j5Var;
                                function210 = function22;
                                function29 = function23;
                                i27 = i23;
                                function211 = function24;
                                kiVar3 = kiVar;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(69602198, i28, i27, "androidx.compose.material.FilterChip (Chip.kt:194)");
                            }
                            int i32 = i28 << 3;
                            int i33 = ((i28 >> 9) & 14) | (i32 & org.objectweb.asm.w.Y1) | ((i28 >> 15) & 896);
                            final androidx.compose.runtime.d9 d9VarC = kiVar3.c(z12, z10, h0VarA0, i33);
                            Object objR0 = h0VarA0.r0();
                            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR0 = new p5();
                                h0VarA0.h0(objR0);
                            }
                            final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function214 = function211;
                            final ki kiVar4 = kiVar3;
                            final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function215 = function210;
                            final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function216 = function29;
                            final boolean z15 = z12;
                            androidx.compose.ui.g0 g0Var8 = g0Var5;
                            androidx.compose.ui.graphics.j5 j5Var3 = j5VarD;
                            il.l(z10, function0, androidx.compose.ui.semantics.y.f(g0Var5, false, (Function1) objR0, 1, null), z15, j5Var3, ((androidx.compose.ui.graphics.h2) kiVar3.d(z12, z10, h0VarA0, i33).getValue()).M(), androidx.compose.ui.graphics.h2.w(((androidx.compose.ui.graphics.h2) d9VarC.getValue()).M(), 1.0f, 0.0f, 0.0f, 0.0f, 14, null), l1Var2, 0.0f, jVar3, androidx.compose.runtime.internal.a0.e(-60565717, true, new Function2() { // from class: androidx.compose.material.q5
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return z5.u(d9VarC, function214, z10, function215, function216, function3, kiVar4, z15, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            }, h0VarA0, 54), h0VarA0, (i28 & 7294) | (57344 & (i28 >> 3)) | (i32 & 29360128) | ((i28 << 15) & androidx.media3.common.z.J), 6, 256);
                            h0Var2 = h0VarA0;
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            j5Var2 = j5Var3;
                            l1Var3 = l1Var2;
                            jVar2 = jVar3;
                            kiVar2 = kiVar4;
                            function27 = function214;
                            function25 = function215;
                            function26 = function216;
                            z13 = z15;
                            g0Var3 = g0Var8;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            jVar2 = jVar;
                            j5Var2 = j5Var;
                            kiVar2 = kiVar;
                            function25 = function22;
                            function26 = function23;
                            l1Var3 = l1Var2;
                            g0Var3 = g0Var2;
                            z13 = z12;
                            function27 = function2;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.r5
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return z5.x(z10, function0, g0Var3, z13, jVar2, j5Var2, l1Var3, kiVar2, function27, function25, function26, function3, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i13 |= 805306368;
                    i19 = i18;
                    i20 = i12 & 1024;
                    if (i20 != 0) {
                    }
                    if ((i11 & 48) == 0) {
                    }
                    i23 = i22;
                    if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i23 & 19) == 18) ? false : true, i13 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                if ((i10 & n.c.f61245m) == 0) {
                }
                i16 = i12 & 64;
                if (i16 == 0) {
                }
                if ((i10 & 12582912) == 0) {
                }
                i17 = i12 & 256;
                if (i17 == 0) {
                }
                i18 = i12 & 512;
                if (i18 != 0) {
                }
                i19 = i18;
                i20 = i12 & 1024;
                if (i20 != 0) {
                }
                if ((i11 & 48) == 0) {
                }
                i23 = i22;
                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i23 & 19) == 18) ? false : true, i13 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            z12 = z11;
            i15 = i12 & 16;
            if (i15 != 0) {
            }
            if ((i10 & n.c.f61245m) == 0) {
            }
            i16 = i12 & 64;
            if (i16 == 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            i17 = i12 & 256;
            if (i17 == 0) {
            }
            i18 = i12 & 512;
            if (i18 != 0) {
            }
            i19 = i18;
            i20 = i12 & 1024;
            if (i20 != 0) {
            }
            if ((i11 & 48) == 0) {
            }
            i23 = i22;
            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i23 & 19) == 18) ? false : true, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i14 = i12 & 8;
        if (i14 == 0) {
        }
        z12 = z11;
        i15 = i12 & 16;
        if (i15 != 0) {
        }
        if ((i10 & n.c.f61245m) == 0) {
        }
        i16 = i12 & 64;
        if (i16 == 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        i17 = i12 & 256;
        if (i17 == 0) {
        }
        i18 = i12 & 512;
        if (i18 != 0) {
        }
        i19 = i18;
        i20 = i12 & 1024;
        if (i20 != 0) {
        }
        if ((i11 & 48) == 0) {
        }
        i23 = i22;
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i23 & 19) == 18) ? false : true, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.n.f35988b.getClass();
        androidx.compose.ui.semantics.h0.U1(k0Var, androidx.compose.ui.semantics.n.f35990d);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 13459, key = -60565717, startOffset = 9602)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit u(final androidx.compose.runtime.d9 d9Var, final Function2 function2, final boolean z10, final Function2 function22, final Function2 function23, final Function3 function3, final ki kiVar, final boolean z11, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-60565717, i10, -1, "androidx.compose.material.FilterChip.<anonymous> (Chip.kt:208)");
            }
            androidx.compose.runtime.y0.f(c7.c().e(Float.valueOf(androidx.compose.ui.graphics.h2.A(((androidx.compose.ui.graphics.h2) d9Var.getValue()).M()))), androidx.compose.runtime.internal.a0.e(-773543317, true, new Function2() { // from class: androidx.compose.material.s5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return z5.v(function2, z10, function22, function23, function3, kiVar, z11, d9Var, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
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
    @androidx.compose.runtime.internal.k0(endOffset = 13453, key = -773543317, startOffset = 9690)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit v(final Function2 function2, final boolean z10, final Function2 function22, final Function2 function23, final Function3 function3, final ki kiVar, final boolean z11, final androidx.compose.runtime.d9 d9Var, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-773543317, i10, -1, "androidx.compose.material.FilterChip.<anonymous>.<anonymous> (Chip.kt:209)");
            }
            hq.l(sc.f19294a.c(h0Var, 6).d(), androidx.compose.runtime.internal.a0.e(-44453990, true, new Function2() { // from class: androidx.compose.material.v5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return z5.w(function2, z10, function22, function23, function3, kiVar, z11, d9Var, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0Var, 54), h0Var, 48);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v9 */
    @androidx.compose.runtime.internal.k0(endOffset = 13443, key = -44453990, startOffset = 9761)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit w(Function2 function2, boolean z10, Function2 function22, Function2 function23, Function3 function3, ki kiVar, boolean z11, androidx.compose.runtime.d9 d9Var, androidx.compose.runtime.h0 h0Var, int i10) {
        androidx.compose.foundation.layout.t tVar;
        ?? r11;
        androidx.compose.ui.g0 g0VarA;
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-44453990, i10, -1, "androidx.compose.material.FilterChip.<anonymous>.<anonymous>.<anonymous> (Chip.kt:210)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.d8.w(androidx.compose.foundation.layout.u9.b(androidx.compose.foundation.layout.x6.d(aVar, androidx.compose.foundation.layout.z6.Max), 0.0f, o5.f18336a.d(), 1, null), (function2 != null || (z10 && function22 != null)) ? 0 : f20066a, 0.0f, function23 == null ? f20066a : 0, 0.0f, 10, null);
            androidx.compose.foundation.layout.t tVar2 = androidx.compose.foundation.layout.t.f10416a;
            t.e eVarW = tVar2.w();
            e.a aVar2 = androidx.compose.ui.e.f31990a;
            androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(eVarW, aVar2.q(), h0Var, 54);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarW);
            g.a aVar3 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar3.b();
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
            Function2 function2A = n.a(aVar3, h0Var, f1VarE, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar3.g());
            androidx.compose.foundation.layout.h9 h9Var = androidx.compose.foundation.layout.h9.f10034a;
            if (function2 != null || (z10 && function22 != null)) {
                h0Var.N(-1505271403);
                androidx.compose.foundation.layout.x9.a(androidx.compose.foundation.layout.u9.B(aVar, f20067b), h0Var, 6);
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar2.C(), false);
                int iJ2 = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU2 = h0Var.u();
                androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0Var, aVar);
                tVar = tVar2;
                Function0<androidx.compose.ui.node.g> function0B2 = aVar3.b();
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
                Function2 function2A2 = n.a(aVar3, h0Var, f1VarK, h0Var, z0VarU2);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ2))) {
                    o.a(iJ2, h0Var, iJ2, function2A2);
                }
                androidx.compose.runtime.q9.o(h0Var, g0VarN2, aVar3.g());
                if (function2 != null) {
                    h0Var.N(-2077339967);
                    androidx.compose.runtime.d9 d9VarB = kiVar.b(z11, z10, h0Var, 0);
                    androidx.compose.runtime.y0.g(new androidx.compose.runtime.h6[]{d7.a().e(d9VarB.getValue()), c7.c().e(Float.valueOf(androidx.compose.ui.graphics.h2.A(((androidx.compose.ui.graphics.h2) d9VarB.getValue()).M())))}, function2, h0Var, androidx.compose.runtime.h6.f30453i);
                    h0Var.J();
                } else {
                    h0Var.N(-2076897907);
                    h0Var.J();
                }
                if (!z10 || function22 == null) {
                    h0Var.N(-2075540851);
                    h0Var.J();
                } else {
                    h0Var.N(-2076791112);
                    long jM = ((androidx.compose.ui.graphics.h2) d9Var.getValue()).M();
                    if (function2 != null) {
                        h0Var.N(-2076615869);
                        g0VarA = androidx.compose.ui.draw.l.a(androidx.compose.foundation.y.c(androidx.compose.foundation.layout.u9.o(aVar, f20072g), ((androidx.compose.ui.graphics.h2) d9Var.getValue()).M(), androidx.compose.foundation.shape.o.k()), androidx.compose.foundation.shape.o.k());
                        r11 = 0;
                        jM = ((androidx.compose.ui.graphics.h2) kiVar.d(z11, z10, h0Var, 0).getValue()).M();
                        h0Var.J();
                    } else {
                        r11 = 0;
                        h0Var.N(-2076052723);
                        h0Var.J();
                        g0VarA = aVar;
                    }
                    androidx.compose.ui.layout.f1 f1VarK2 = androidx.compose.foundation.layout.c0.k(aVar2.i(), r11);
                    int iJ3 = androidx.compose.runtime.a0.j(h0Var, r11);
                    androidx.compose.runtime.z0 z0VarU3 = h0Var.u();
                    androidx.compose.ui.g0 g0VarN3 = androidx.compose.ui.n.n(h0Var, g0VarA);
                    Function0<androidx.compose.ui.node.g> function0B3 = aVar3.b();
                    if (h0Var.b0() == null) {
                        androidx.compose.runtime.a0.r();
                        throw null;
                    }
                    h0Var.A();
                    if (h0Var.Y()) {
                        h0Var.z0(function0B3);
                    } else {
                        h0Var.v();
                    }
                    Function2 function2A3 = n.a(aVar3, h0Var, f1VarK2, h0Var, z0VarU3);
                    if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ3))) {
                        o.a(iJ3, h0Var, iJ3, function2A3);
                    }
                    androidx.compose.runtime.q9.o(h0Var, g0VarN3, aVar3.g());
                    androidx.compose.runtime.y0.f(d7.a().e(androidx.compose.ui.graphics.h2.n(jM)), function22, h0Var, androidx.compose.runtime.h6.f30453i);
                    h0Var.y();
                    h0Var.J();
                }
                h0Var.y();
                androidx.compose.foundation.layout.x9.a(androidx.compose.foundation.layout.u9.B(aVar, f20068c), h0Var, 6);
                h0Var.J();
            } else {
                h0Var.N(-1503250420);
                h0Var.J();
                tVar = tVar2;
            }
            androidx.compose.ui.g0 g0VarQ = androidx.compose.foundation.layout.f9.q(h9Var, aVar, 1.0f, false, 2, null);
            androidx.compose.ui.layout.f1 f1VarE2 = androidx.compose.foundation.layout.c9.e(tVar.w(), aVar2.q(), h0Var, 54);
            int iJ4 = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU4 = h0Var.u();
            androidx.compose.ui.g0 g0VarN4 = androidx.compose.ui.n.n(h0Var, g0VarQ);
            Function0<androidx.compose.ui.node.g> function0B4 = aVar3.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B4);
            } else {
                h0Var.v();
            }
            Function2 function2A4 = n.a(aVar3, h0Var, f1VarE2, h0Var, z0VarU4);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ4))) {
                o.a(iJ4, h0Var, iJ4, function2A4);
            }
            function3.r(h9Var, h0Var, j.a(aVar3, h0Var, g0VarN4, 6));
            h0Var.y();
            if (function23 != null) {
                h0Var.N(-1502914938);
                float f10 = f20069d;
                androidx.compose.foundation.layout.x9.a(androidx.compose.foundation.layout.u9.B(aVar, f10), h0Var, 6);
                function23.invoke(h0Var, 0);
                androidx.compose.foundation.layout.x9.a(androidx.compose.foundation.layout.u9.B(aVar, f10), h0Var, 6);
                h0Var.J();
            } else {
                h0Var.N(-1502724660);
                h0Var.J();
            }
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
    public static final Unit x(boolean z10, Function0 function0, androidx.compose.ui.g0 g0Var, boolean z11, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.j5 j5Var, androidx.compose.foundation.l1 l1Var, ki kiVar, Function2 function2, Function2 function22, Function2 function23, Function3 function3, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        s(z10, function0, g0Var, z11, jVar, j5Var, l1Var, kiVar, function2, function22, function23, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }
}