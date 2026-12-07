package androidx.compose.material;

import androidx.compose.animation.core.n3;
import androidx.compose.runtime.h0;
import androidx.compose.ui.g0;
import androidx.profileinstaller.n;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Checkbox.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\u001aW\u0010\f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001aQ\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00102\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a/\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a3\u0010\u001e\u001a\u00020\u0003*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a;\u0010&\u001a\u00020\u0003*\u00020\u00172\u0006\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'\"\u0014\u0010+\u001a\u00020(8\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010*\"\u0014\u0010-\u001a\u00020(8\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010*\"\u0014\u0010/\u001a\u00020(8\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010*\"\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102\"\u0014\u00105\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00102\"\u0014\u00107\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00102\"\u0014\u00109\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00102\"\u0014\u0010:\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00102¨\u0006=²\u0006\f\u0010;\u001a\u00020\u001b8\nX\u008a\u0084\u0002²\u0006\f\u0010<\u001a\u00020\u001b8\nX\u008a\u0084\u0002²\u0006\f\u0010 \u001a\u00020\u00188\nX\u008a\u0084\u0002²\u0006\f\u0010\u0019\u001a\u00020\u00188\nX\u008a\u0084\u0002²\u0006\f\u0010\u001a\u001a\u00020\u00188\nX\u008a\u0084\u0002"}, d2 = {"", "checked", "Lkotlin/Function1;", "", "onCheckedChange", "Landroidx/compose/ui/g0;", "modifier", "enabled", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/material/d5;", "colors", "h", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/material/d5;Landroidx/compose/runtime/h0;II)V", "Lx0/a;", "state", "Lkotlin/Function0;", "onClick", "u", "(Lx0/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/material/d5;Landroidx/compose/runtime/h0;II)V", "value", "k", "(ZLx0/a;Landroidx/compose/ui/g0;Landroidx/compose/material/d5;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/ui/graphics/drawscope/f;", "Landroidx/compose/ui/graphics/h2;", "boxColor", "borderColor", "", "radius", "strokeWidth", "w", "(Landroidx/compose/ui/graphics/drawscope/f;JJFF)V", "checkColor", "checkFraction", "crossCenterGravitation", "strokeWidthPx", "Landroidx/compose/material/c5;", "drawingCache", "x", "(Landroidx/compose/ui/graphics/drawscope/f;JFFFLandroidx/compose/material/c5;)V", "", "a", "I", "BoxInDuration", "b", "BoxOutDuration", "c", "CheckAnimationDuration", "Landroidx/compose/ui/unit/i;", "d", "F", "CheckboxRippleRadius", "e", "CheckboxDefaultPadding", "f", "CheckboxSize", "g", "StrokeWidth", "RadiusSize", "checkDrawFraction", "checkCenterGravitationShiftFraction", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckbox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material/CheckboxKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 8 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 9 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,482:1\n1047#2,6:483\n1047#2,6:507\n1047#2,6:513\n1925#3:489\n1923#3:490\n1832#3,7:491\n1925#3:498\n1923#3:499\n1832#3,7:500\n57#4:519\n57#4:554\n60#5:520\n53#5,3:523\n53#5,3:527\n53#5,3:531\n53#5,3:535\n53#5,3:539\n53#5,3:543\n53#5,3:547\n53#5,3:551\n60#5:555\n22#6:521\n22#6:556\n33#7:522\n33#7:534\n33#7:546\n33#8:526\n33#8:538\n33#8:550\n30#9:530\n30#9:542\n85#10:557\n85#10:558\n85#10:559\n85#10:560\n85#10:561\n113#11:562\n113#11:563\n113#11:564\n113#11:565\n113#11:566\n*S KotlinDebug\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material/CheckboxKt\n*L\n96#1:483,6\n292#1:507,6\n296#1:513,6\n260#1:489\n260#1:490\n260#1:491,7\n277#1:498\n277#1:499\n277#1:500,7\n322#1:519\n356#1:554\n322#1:520\n326#1:523,3\n327#1:527,3\n333#1:531,3\n334#1:535,3\n335#1:539,3\n340#1:543,3\n341#1:547,3\n342#1:551,3\n356#1:555\n322#1:521\n356#1:556\n326#1:522\n334#1:534\n341#1:546\n327#1:526\n335#1:538\n342#1:550\n333#1:530\n340#1:542\n260#1:557\n277#1:558\n293#1:559\n294#1:560\n295#1:561\n477#1:562\n478#1:563\n479#1:564\n480#1:565\n481#1:566\n*E\n"})
public final class m5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f18156a = 50;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f18157b = 100;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f18158c = 100;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f18160e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f18162g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f18163h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f18159d = 24;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f18161f = 20;

    /* JADX INFO: compiled from: Checkbox.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f18164a;

        static {
            int[] iArr = new int[x0.a.values().length];
            try {
                iArr[x0.a.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[x0.a.Off.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[x0.a.Indeterminate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f18164a = iArr;
        }
    }

    static {
        float f10 = 2;
        f18160e = f10;
        f18162g = f10;
        f18163h = f10;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b7  */
    @androidx.compose.runtime.internal.k0(endOffset = 4453, key = -2118660998, startOffset = 3862)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(final boolean z10, @qd.m final Function1<? super Boolean, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m d5 d5Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) throws Throwable {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z12;
        int i14;
        androidx.compose.foundation.interaction.j jVar2;
        d5 d5Var2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z13;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        boolean z14;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-2118660998);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        int i15 = i11 & 4;
        if (i15 != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    z12 = z11;
                    i12 |= h0VarA0.P(z12) ? 2048 : 1024;
                }
                i14 = i11 & 16;
                if (i14 == 0) {
                    if ((i10 & 24576) == 0) {
                        jVar2 = jVar;
                        i12 |= h0VarA0.M(jVar2) ? 16384 : 8192;
                    }
                    if ((196608 & i10) != 0) {
                        if ((i11 & 32) == 0) {
                            d5Var2 = d5Var;
                            int i16 = h0VarA0.M(d5Var2) ? 131072 : 65536;
                            i12 |= i16;
                        } else {
                            d5Var2 = d5Var;
                        }
                        i12 |= i16;
                    } else {
                        d5Var2 = d5Var;
                    }
                    if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
                        h0VarA0.E();
                        g0Var3 = g0Var2;
                        z13 = z12;
                    } else {
                        h0VarA0.u0();
                        Function0 function0 = null;
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            androidx.compose.ui.g0 g0Var5 = i15 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            boolean z15 = i13 != 0 ? true : z12;
                            androidx.compose.foundation.interaction.j jVar3 = i14 != 0 ? null : jVar2;
                            if ((i11 & 32) != 0) {
                                d5 d5VarA = e5.f16832a.a(0L, 0L, 0L, 0L, 0L, h0VarA0, n.c.f61245m, 31);
                                h0VarA0 = h0VarA0;
                                i12 &= -458753;
                                g0Var4 = g0Var5;
                                z14 = z15;
                                d5Var2 = d5VarA;
                            } else {
                                g0Var4 = g0Var5;
                                z14 = z15;
                            }
                            jVar2 = jVar3;
                        } else {
                            h0VarA0.E();
                            if ((i11 & 32) != 0) {
                                i12 &= -458753;
                            }
                            z14 = z12;
                            g0Var4 = g0Var2;
                        }
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(-2118660998, i12, -1, "androidx.compose.material.Checkbox (Checkbox.kt:90)");
                        }
                        x0.a aVarA = x0.b.a(z10);
                        if (function1 != null) {
                            h0VarA0.N(1809972427);
                            boolean z16 = ((i12 & org.objectweb.asm.w.Y1) == 32) | ((i12 & 14) == 4);
                            Object objR0 = h0VarA0.r0();
                            if (z16 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR0 = new Function0() { // from class: androidx.compose.material.k5
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return m5.i(function1, z10);
                                    }
                                };
                                h0VarA0.h0(objR0);
                            }
                            function0 = (Function0) objR0;
                            h0VarA0.J();
                        } else {
                            h0VarA0.N(1810037123);
                            h0VarA0.J();
                        }
                        u(aVarA, function0, g0Var4, z14, jVar2, d5Var2, h0VarA0, i12 & 524160, 0);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        g0Var3 = g0Var4;
                        z13 = z14;
                    }
                    final androidx.compose.foundation.interaction.j jVar4 = jVar2;
                    final d5 d5Var3 = d5Var2;
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.l5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return m5.j(z10, function1, g0Var3, z13, jVar4, d5Var3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 24576;
                jVar2 = jVar;
                if ((196608 & i10) != 0) {
                }
                if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
                }
                final androidx.compose.foundation.interaction.j jVar42 = jVar2;
                final d5 d5Var32 = d5Var2;
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            z12 = z11;
            i14 = i11 & 16;
            if (i14 == 0) {
            }
            jVar2 = jVar;
            if ((196608 & i10) != 0) {
            }
            if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
            }
            final androidx.compose.foundation.interaction.j jVar422 = jVar2;
            final d5 d5Var322 = d5Var2;
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        z12 = z11;
        i14 = i11 & 16;
        if (i14 == 0) {
        }
        jVar2 = jVar;
        if ((196608 & i10) != 0) {
        }
        if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
        }
        final androidx.compose.foundation.interaction.j jVar4222 = jVar2;
        final d5 d5Var3222 = d5Var2;
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(Function1 function1, boolean z10) {
        function1.invoke(Boolean.valueOf(!z10));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(boolean z10, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z11, androidx.compose.foundation.interaction.j jVar, d5 d5Var, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) throws Throwable {
        h(z10, function1, g0Var, z11, jVar, d5Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ae  */
    @androidx.compose.runtime.internal.k0(endOffset = 12812, key = -2118895727, startOffset = 10704)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void k(final boolean z10, final x0.a aVar, final androidx.compose.ui.g0 g0Var, final d5 d5Var, androidx.compose.runtime.h0 h0Var, final int i10) throws Throwable {
        int i11;
        float f10;
        int i12;
        float f11;
        final androidx.compose.runtime.d9 d9VarB;
        int i13;
        int i14;
        float f12;
        int i15;
        final androidx.compose.runtime.d9 d9VarB2;
        Object objR0;
        h0.a aVar2;
        final c5 c5Var;
        final androidx.compose.runtime.d9 d9VarB3;
        final androidx.compose.runtime.d9 d9VarA;
        final androidx.compose.runtime.d9 d9VarC;
        boolean zM;
        Object objR02;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-2118895727);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.T(aVar.ordinal()) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.M(g0Var) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.M(d5Var) ? 2048 : 1024;
        }
        int i16 = i11;
        if (h0VarA0.r((i16 & 1171) != 1170, i16 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-2118895727, i16, -1, "androidx.compose.material.CheckboxImpl (Checkbox.kt:256)");
            }
            int i17 = i16 >> 3;
            int i18 = i17 & 14;
            androidx.compose.animation.core.n3 n3VarI = androidx.compose.animation.core.y3.I(aVar, null, h0VarA0, i18, 2);
            f5 f5Var = new f5();
            FloatCompanionObject floatCompanionObject = FloatCompanionObject.f108300a;
            androidx.compose.animation.core.b4 b4VarP = androidx.compose.animation.core.v4.P(floatCompanionObject);
            x0.a aVar3 = (x0.a) n3VarI.p();
            h0VarA0.N(-1798345588);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1798345588, 0, -1, "androidx.compose.material.CheckboxImpl.<anonymous> (Checkbox.kt:268)");
            }
            int[] iArr = a.f18164a;
            int i19 = iArr[aVar3.ordinal()];
            float f13 = 0.0f;
            if (i19 == 1) {
                f10 = 1.0f;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                h0VarA0.J();
                Float fValueOf = Float.valueOf(f10);
                x0.a aVar4 = (x0.a) n3VarI.y();
                h0VarA0.N(-1798345588);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-1798345588, 0, -1, "androidx.compose.material.CheckboxImpl.<anonymous> (Checkbox.kt:268)");
                }
                i12 = iArr[aVar4.ordinal()];
                if (i12 != 1) {
                    if (i12 == 2) {
                        f11 = 0.0f;
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        h0VarA0.J();
                        d9VarB = androidx.compose.animation.core.y3.B(n3VarI, fValueOf, Float.valueOf(f11), (androidx.compose.animation.core.z0) f5Var.r(n3VarI.w(), h0VarA0, 0), b4VarP, "FloatAnimation", h0VarA0, 0);
                        g5 g5Var = new g5();
                        androidx.compose.animation.core.b4 b4VarP2 = androidx.compose.animation.core.v4.P(floatCompanionObject);
                        x0.a aVar5 = (x0.a) n3VarI.p();
                        h0VarA0.N(-2098942571);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(-2098942571, 0, -1, "androidx.compose.material.CheckboxImpl.<anonymous> (Checkbox.kt:285)");
                        }
                        i13 = iArr[aVar5.ordinal()];
                        if (i13 != 1 || i13 == 2) {
                            i14 = 3;
                            f12 = 0.0f;
                        } else {
                            i14 = 3;
                            if (i13 != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            f12 = 1.0f;
                        }
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        h0VarA0.J();
                        Float fValueOf2 = Float.valueOf(f12);
                        x0.a aVar6 = (x0.a) n3VarI.y();
                        h0VarA0.N(-2098942571);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(-2098942571, 0, -1, "androidx.compose.material.CheckboxImpl.<anonymous> (Checkbox.kt:285)");
                        }
                        i15 = iArr[aVar6.ordinal()];
                        if (i15 != 1 && i15 != 2) {
                            if (i15 == i14) {
                                throw new NoWhenBranchMatchedException();
                            }
                            f13 = 1.0f;
                        }
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        h0VarA0.J();
                        d9VarB2 = androidx.compose.animation.core.y3.B(n3VarI, fValueOf2, Float.valueOf(f13), (androidx.compose.animation.core.z0) g5Var.r(n3VarI.w(), h0VarA0, 0), b4VarP2, "FloatAnimation", h0VarA0, 0);
                        objR0 = h0VarA0.r0();
                        aVar2 = androidx.compose.runtime.h0.f30440a;
                        if (objR0 == aVar2.a()) {
                            objR0 = new c5(null, null, null, 7, null);
                            h0VarA0.h0(objR0);
                        }
                        c5Var = (c5) objR0;
                        d9VarB3 = d5Var.b(aVar, h0VarA0, i18 | ((i16 >> 6) & org.objectweb.asm.w.Y1));
                        int i20 = (i17 & 896) | (i16 & 126);
                        d9VarA = d5Var.a(z10, aVar, h0VarA0, i20);
                        d9VarC = d5Var.c(z10, aVar, h0VarA0, i20);
                        androidx.compose.ui.g0 g0VarO = androidx.compose.foundation.layout.u9.o(androidx.compose.foundation.layout.u9.H(g0Var, androidx.compose.ui.e.f31990a.i(), false, 2, null), f18161f);
                        zM = h0VarA0.M(d9VarA) | h0VarA0.M(d9VarC) | h0VarA0.M(d9VarB3) | h0VarA0.M(d9VarB) | h0VarA0.M(d9VarB2);
                        objR02 = h0VarA0.r0();
                        if (!zM || objR02 == aVar2.a()) {
                            objR02 = new Function1() { // from class: androidx.compose.material.h5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return m5.m(c5Var, d9VarA, d9VarC, d9VarB3, d9VarB, d9VarB2, (androidx.compose.ui.graphics.drawscope.f) obj);
                                }
                            };
                            h0VarA0.h0(objR02);
                        }
                        androidx.compose.foundation.q1.e(g0VarO, (Function1) objR02, h0VarA0, 0);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                    } else if (i12 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                f11 = 1.0f;
                if (androidx.compose.runtime.j0.G()) {
                }
                h0VarA0.J();
                d9VarB = androidx.compose.animation.core.y3.B(n3VarI, fValueOf, Float.valueOf(f11), (androidx.compose.animation.core.z0) f5Var.r(n3VarI.w(), h0VarA0, 0), b4VarP, "FloatAnimation", h0VarA0, 0);
                g5 g5Var2 = new g5();
                androidx.compose.animation.core.b4 b4VarP22 = androidx.compose.animation.core.v4.P(floatCompanionObject);
                x0.a aVar52 = (x0.a) n3VarI.p();
                h0VarA0.N(-2098942571);
                if (androidx.compose.runtime.j0.G()) {
                }
                i13 = iArr[aVar52.ordinal()];
                if (i13 != 1) {
                    i14 = 3;
                    f12 = 0.0f;
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    h0VarA0.J();
                    Float fValueOf22 = Float.valueOf(f12);
                    x0.a aVar62 = (x0.a) n3VarI.y();
                    h0VarA0.N(-2098942571);
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    i15 = iArr[aVar62.ordinal()];
                    if (i15 != 1) {
                        if (i15 == i14) {
                        }
                    }
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    h0VarA0.J();
                    d9VarB2 = androidx.compose.animation.core.y3.B(n3VarI, fValueOf22, Float.valueOf(f13), (androidx.compose.animation.core.z0) g5Var2.r(n3VarI.w(), h0VarA0, 0), b4VarP22, "FloatAnimation", h0VarA0, 0);
                    objR0 = h0VarA0.r0();
                    aVar2 = androidx.compose.runtime.h0.f30440a;
                    if (objR0 == aVar2.a()) {
                    }
                    c5Var = (c5) objR0;
                    d9VarB3 = d5Var.b(aVar, h0VarA0, i18 | ((i16 >> 6) & org.objectweb.asm.w.Y1));
                    int i202 = (i17 & 896) | (i16 & 126);
                    d9VarA = d5Var.a(z10, aVar, h0VarA0, i202);
                    d9VarC = d5Var.c(z10, aVar, h0VarA0, i202);
                    androidx.compose.ui.g0 g0VarO2 = androidx.compose.foundation.layout.u9.o(androidx.compose.foundation.layout.u9.H(g0Var, androidx.compose.ui.e.f31990a.i(), false, 2, null), f18161f);
                    zM = h0VarA0.M(d9VarA) | h0VarA0.M(d9VarC) | h0VarA0.M(d9VarB3) | h0VarA0.M(d9VarB) | h0VarA0.M(d9VarB2);
                    objR02 = h0VarA0.r0();
                    if (!zM) {
                        objR02 = new Function1() { // from class: androidx.compose.material.h5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return m5.m(c5Var, d9VarA, d9VarC, d9VarB3, d9VarB, d9VarB2, (androidx.compose.ui.graphics.drawscope.f) obj);
                            }
                        };
                        h0VarA0.h0(objR02);
                        androidx.compose.foundation.q1.e(g0VarO2, (Function1) objR02, h0VarA0, 0);
                        if (androidx.compose.runtime.j0.G()) {
                        }
                    }
                }
            } else if (i19 != 2) {
                if (i19 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                f10 = 1.0f;
                if (androidx.compose.runtime.j0.G()) {
                }
                h0VarA0.J();
                Float fValueOf3 = Float.valueOf(f10);
                x0.a aVar42 = (x0.a) n3VarI.y();
                h0VarA0.N(-1798345588);
                if (androidx.compose.runtime.j0.G()) {
                }
                i12 = iArr[aVar42.ordinal()];
                if (i12 != 1) {
                }
                f11 = 1.0f;
                if (androidx.compose.runtime.j0.G()) {
                }
                h0VarA0.J();
                d9VarB = androidx.compose.animation.core.y3.B(n3VarI, fValueOf3, Float.valueOf(f11), (androidx.compose.animation.core.z0) f5Var.r(n3VarI.w(), h0VarA0, 0), b4VarP, "FloatAnimation", h0VarA0, 0);
                g5 g5Var22 = new g5();
                androidx.compose.animation.core.b4 b4VarP222 = androidx.compose.animation.core.v4.P(floatCompanionObject);
                x0.a aVar522 = (x0.a) n3VarI.p();
                h0VarA0.N(-2098942571);
                if (androidx.compose.runtime.j0.G()) {
                }
                i13 = iArr[aVar522.ordinal()];
                if (i13 != 1) {
                }
            } else {
                f10 = 0.0f;
                if (androidx.compose.runtime.j0.G()) {
                }
                h0VarA0.J();
                Float fValueOf32 = Float.valueOf(f10);
                x0.a aVar422 = (x0.a) n3VarI.y();
                h0VarA0.N(-1798345588);
                if (androidx.compose.runtime.j0.G()) {
                }
                i12 = iArr[aVar422.ordinal()];
                if (i12 != 1) {
                }
                f11 = 1.0f;
                if (androidx.compose.runtime.j0.G()) {
                }
                h0VarA0.J();
                d9VarB = androidx.compose.animation.core.y3.B(n3VarI, fValueOf32, Float.valueOf(f11), (androidx.compose.animation.core.z0) f5Var.r(n3VarI.w(), h0VarA0, 0), b4VarP, "FloatAnimation", h0VarA0, 0);
                g5 g5Var222 = new g5();
                androidx.compose.animation.core.b4 b4VarP2222 = androidx.compose.animation.core.v4.P(floatCompanionObject);
                x0.a aVar5222 = (x0.a) n3VarI.p();
                h0VarA0.N(-2098942571);
                if (androidx.compose.runtime.j0.G()) {
                }
                i13 = iArr[aVar5222.ordinal()];
                if (i13 != 1) {
                }
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.i5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return m5.n(z10, aVar, g0Var, d5Var, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 11225, key = -1707702900, startOffset = 10964)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final androidx.compose.animation.core.z0 l(n3.b bVar, androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(-1707702900);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1707702900, i10, -1, "androidx.compose.material.CheckboxImpl.<anonymous> (Checkbox.kt:261)");
        }
        Object objL = bVar.l();
        x0.a aVar = x0.a.Off;
        androidx.compose.animation.core.z0 z0VarT = objL == aVar ? androidx.compose.animation.core.o.t(100, 0, null, 6, null) : bVar.j() == aVar ? new androidx.compose.animation.core.m2(100) : androidx.compose.animation.core.o.r(0.0f, 0.0f, null, 7, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return z0VarT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(c5 c5Var, androidx.compose.runtime.d9 d9Var, androidx.compose.runtime.d9 d9Var2, androidx.compose.runtime.d9 d9Var3, androidx.compose.runtime.d9 d9Var4, androidx.compose.runtime.d9 d9Var5, androidx.compose.ui.graphics.drawscope.f fVar) {
        float fFloor = (float) Math.floor(fVar.va(f18162g));
        w(fVar, s(d9Var), t(d9Var2), fVar.va(f18163h), fFloor);
        x(fVar, r(d9Var3), o(d9Var4), q(d9Var5), fFloor, c5Var);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(boolean z10, x0.a aVar, androidx.compose.ui.g0 g0Var, d5 d5Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) throws Throwable {
        k(z10, aVar, g0Var, d5Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    private static final float o(androidx.compose.runtime.d9<Float> d9Var) {
        return d9Var.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 11807, key = 1075283605, startOffset = 11531)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final androidx.compose.animation.core.z0 p(n3.b bVar, androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(1075283605);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1075283605, i10, -1, "androidx.compose.material.CheckboxImpl.<anonymous> (Checkbox.kt:278)");
        }
        Object objL = bVar.l();
        x0.a aVar = x0.a.Off;
        androidx.compose.animation.core.z0 z0VarP = objL == aVar ? androidx.compose.animation.core.o.p(0, 1, null) : bVar.j() == aVar ? new androidx.compose.animation.core.m2(100) : androidx.compose.animation.core.o.t(100, 0, null, 6, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return z0VarP;
    }

    private static final float q(androidx.compose.runtime.d9<Float> d9Var) {
        return d9Var.getValue().floatValue();
    }

    private static final long r(androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9Var) {
        return d9Var.getValue().M();
    }

    private static final long s(androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9Var) {
        return d9Var.getValue().M();
    }

    private static final long t(androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9Var) {
        return d9Var.getValue().M();
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b3  */
    @androidx.compose.runtime.internal.k0(endOffset = 7278, key = 2031255194, startOffset = 6110)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void u(@qd.l final x0.a aVar, @qd.m final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m d5 d5Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) throws Throwable {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z11;
        int i14;
        androidx.compose.foundation.interaction.j jVar2;
        d5 d5VarA;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z12;
        final d5 d5Var2;
        androidx.compose.runtime.o7 o7VarC0;
        int i15;
        androidx.compose.ui.g0 g0Var4;
        boolean z13;
        androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.ui.g0 g0VarJ;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(2031255194);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.T(aVar.ordinal()) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function0) ? 32 : 16;
        }
        int i16 = i11 & 4;
        if (i16 != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 2048 : 1024;
                }
                i14 = i11 & 16;
                if (i14 == 0) {
                    if ((i10 & 24576) == 0) {
                        jVar2 = jVar;
                        i12 |= h0VarA0.M(jVar2) ? 16384 : 8192;
                    }
                    if ((196608 & i10) != 0) {
                        if ((i11 & 32) == 0) {
                            d5VarA = d5Var;
                            int i17 = h0VarA0.M(d5VarA) ? 131072 : 65536;
                            i12 |= i17;
                        } else {
                            d5VarA = d5Var;
                        }
                        i12 |= i17;
                    } else {
                        d5VarA = d5Var;
                    }
                    if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
                        h0Var2 = h0VarA0;
                        h0Var2.E();
                        g0Var3 = g0Var2;
                        z12 = z11;
                        d5Var2 = d5VarA;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            androidx.compose.ui.g0 g0Var5 = i16 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            boolean z14 = i13 != 0 ? true : z11;
                            androidx.compose.foundation.interaction.j jVar4 = i14 != 0 ? null : jVar2;
                            if ((i11 & 32) != 0) {
                                h0Var2 = h0VarA0;
                                i15 = i12 & (-458753);
                                g0Var4 = g0Var5;
                                z13 = z14;
                                d5VarA = e5.f16832a.a(0L, 0L, 0L, 0L, 0L, h0Var2, n.c.f61245m, 31);
                            } else {
                                h0Var2 = h0VarA0;
                                i15 = i12;
                                g0Var4 = g0Var5;
                                z13 = z14;
                            }
                            jVar3 = jVar4;
                        } else {
                            h0VarA0.E();
                            if ((i11 & 32) != 0) {
                                i12 &= -458753;
                            }
                            i15 = i12;
                            h0Var2 = h0VarA0;
                            z13 = z11;
                            jVar3 = jVar2;
                            g0Var4 = g0Var2;
                        }
                        h0Var2.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(2031255194, i15, -1, "androidx.compose.material.TriStateCheckbox (Checkbox.kt:138)");
                        }
                        if (function0 != null) {
                            g0.a aVar2 = androidx.compose.ui.g0.O;
                            androidx.compose.ui.semantics.n.f35988b.getClass();
                            boolean z15 = z13;
                            g0VarJ = androidx.compose.foundation.selection.j.j(aVar2, aVar, jVar3, jh.h(false, f18159d, 0L, 4, null), z15, androidx.compose.ui.semantics.n.j(androidx.compose.ui.semantics.n.f35990d), function0);
                            jVar2 = jVar3;
                            z13 = z15;
                        } else {
                            jVar2 = jVar3;
                            g0VarJ = androidx.compose.ui.g0.O;
                        }
                        d5 d5Var3 = d5VarA;
                        k(z13, aVar, androidx.compose.foundation.layout.d8.s(g0Var4.w3(function0 != null ? ec.h(androidx.compose.ui.g0.O) : androidx.compose.ui.g0.O).w3(g0VarJ), f18160e), d5Var3, h0Var2, ((i15 >> 9) & 14) | ((i15 << 3) & org.objectweb.asm.w.Y1) | ((i15 >> 6) & 7168));
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        d5Var2 = d5Var3;
                        g0Var3 = g0Var4;
                        z12 = z13;
                    }
                    final androidx.compose.foundation.interaction.j jVar5 = jVar2;
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.j5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return m5.v(aVar, function0, g0Var3, z12, jVar5, d5Var2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 24576;
                jVar2 = jVar;
                if ((196608 & i10) != 0) {
                }
                if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
                }
                final androidx.compose.foundation.interaction.j jVar52 = jVar2;
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            z11 = z10;
            i14 = i11 & 16;
            if (i14 == 0) {
            }
            jVar2 = jVar;
            if ((196608 & i10) != 0) {
            }
            if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
            }
            final androidx.compose.foundation.interaction.j jVar522 = jVar2;
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        z11 = z10;
        i14 = i11 & 16;
        if (i14 == 0) {
        }
        jVar2 = jVar;
        if ((196608 & i10) != 0) {
        }
        if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
        }
        final androidx.compose.foundation.interaction.j jVar5222 = jVar2;
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(x0.a aVar, Function0 function0, androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.foundation.interaction.j jVar, d5 d5Var, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) throws Throwable {
        u(aVar, function0, g0Var, z10, jVar, d5Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static final void w(androidx.compose.ui.graphics.drawscope.f fVar, long j10, long j11, float f10, float f11) {
        float f12 = f11 / 2.0f;
        androidx.compose.ui.graphics.drawscope.n nVar = new androidx.compose.ui.graphics.drawscope.n(f11, 0.0f, 0, 0, null, 30, null);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.e() >> 32));
        if (androidx.compose.ui.graphics.h2.y(j10, j11)) {
            androidx.compose.ui.graphics.drawscope.f.hb(fVar, j10, 0L, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L), androidx.compose.ui.graphics.drawscope.m.f32414b, 0.0f, null, 0, 226, null);
            return;
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L);
        float f13 = fIntBitsToFloat - (2 * f11);
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f13)) << 32) | (((long) Float.floatToRawIntBits(f13)) & 4294967295L);
        float fMax = Math.max(0.0f, f10 - f11);
        androidx.compose.ui.graphics.drawscope.f.hb(fVar, j10, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax)) & 4294967295L), androidx.compose.ui.graphics.drawscope.m.f32414b, 0.0f, null, 0, 224, null);
        float f14 = fIntBitsToFloat - f11;
        float f15 = f10 - f12;
        androidx.compose.ui.graphics.drawscope.f.hb(fVar, j11, (((long) Float.floatToRawIntBits(f12)) << 32) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L), (((long) Float.floatToRawIntBits(f14)) & 4294967295L) | (Float.floatToRawIntBits(f14) << 32), (((long) Float.floatToRawIntBits(f15)) << 32) | (((long) Float.floatToRawIntBits(f15)) & 4294967295L), nVar, 0.0f, null, 0, 224, null);
    }

    private static final void x(androidx.compose.ui.graphics.drawscope.f fVar, long j10, float f10, float f11, float f12, c5 c5Var) {
        androidx.compose.ui.graphics.n5.f32807b.getClass();
        androidx.compose.ui.graphics.drawscope.n nVar = new androidx.compose.ui.graphics.drawscope.n(f12, 0.0f, androidx.compose.ui.graphics.n5.f32810e, 0, null, 26, null);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.e() >> 32));
        float fR = androidx.compose.ui.util.f.r(0.4f, 0.5f, f11);
        float fR2 = androidx.compose.ui.util.f.r(0.7f, 0.5f, f11);
        float fR3 = androidx.compose.ui.util.f.r(0.5f, 0.5f, f11);
        float fR4 = androidx.compose.ui.util.f.r(0.3f, 0.5f, f11);
        c5Var.a().reset();
        c5Var.a().E(0.2f * fIntBitsToFloat, fR3 * fIntBitsToFloat);
        c5Var.a().I(fR * fIntBitsToFloat, fR2 * fIntBitsToFloat);
        c5Var.a().I(0.8f * fIntBitsToFloat, fIntBitsToFloat * fR4);
        c5Var.b().d(c5Var.a(), false);
        c5Var.c().reset();
        c5Var.b().b(0.0f, c5Var.b().getLength() * f10, c5Var.c(), true);
        androidx.compose.ui.graphics.drawscope.f.m2(fVar, c5Var.c(), j10, 0.0f, nVar, null, 0, 52, null);
    }
}