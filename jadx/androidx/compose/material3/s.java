package androidx.compose.material3;

import androidx.compose.runtime.h0;
import androidx.profileinstaller.n;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidMenu.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u009f\u0001\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u001c\u0010\u001a\u001a\u0018\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00030\u0016¢\u0006\u0002\b\u0018¢\u0006\u0002\b\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001ak\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u001c\u0010\u001a\u001a\u0018\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00030\u0016¢\u0006\u0002\b\u0018¢\u0006\u0002\b\u0019H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001aa\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u000b2\u001c\u0010\u001a\u001a\u0018\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00030\u0016¢\u0006\u0002\b\u0018¢\u0006\u0002\b\u0019H\u0007¢\u0006\u0004\b\u001f\u0010 \u001a\u0092\u0001\u0010,\u001a\u00020\u00032\u0011\u0010!\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00182\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0015\b\u0002\u0010#\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00182\u0015\b\u0002\u0010$\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00182\b\b\u0002\u0010%\u001a\u00020\u00002\b\b\u0002\u0010'\u001a\u00020&2\b\b\u0002\u0010)\u001a\u00020(2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*H\u0007¢\u0006\u0004\b,\u0010-\"\u001a\u00102\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101¨\u00063"}, d2 = {"", "expanded", "Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/unit/k;", "offset", "Landroidx/compose/foundation/m6;", "scrollState", "Landroidx/compose/ui/window/w;", "properties", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/ui/graphics/h2;", "containerColor", "Landroidx/compose/ui/unit/i;", "tonalElevation", "shadowElevation", "Landroidx/compose/foundation/l1;", "border", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/s0;", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "content", "h", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;JLandroidx/compose/foundation/m6;Landroidx/compose/ui/window/w;Landroidx/compose/ui/graphics/j5;JFFLandroidx/compose/foundation/l1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V", "f", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;JLandroidx/compose/foundation/m6;Landroidx/compose/ui/window/w;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "g", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;JLandroidx/compose/ui/window/w;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "text", "onClick", "leadingIcon", "trailingIcon", "enabled", "Landroidx/compose/material3/yj;", "colors", "Landroidx/compose/foundation/layout/g8;", "contentPadding", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "i", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/yj;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V", "a", "Landroidx/compose/ui/window/w;", "o", "()Landroidx/compose/ui/window/w;", "DefaultMenuProperties", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidMenu.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidMenu.android.kt\nandroidx/compose/material3/AndroidMenu_androidKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,195:1\n113#2:196\n188#2:197\n113#2:220\n188#2:221\n113#2:225\n188#2:226\n53#3,3:198\n53#3,3:222\n53#3,3:227\n1282#4,6:201\n1282#4,6:207\n1282#4,6:214\n75#5:213\n*S KotlinDebug\n*F\n+ 1 AndroidMenu.android.kt\nandroidx/compose/material3/AndroidMenu_androidKt\n*L\n178#1:196\n177#1:197\n119#1:220\n119#1:221\n155#1:225\n155#1:226\n177#1:198,3\n119#1:222,3\n155#1:227,3\n56#1:201,6\n60#1:207,6\n63#1:214,6\n61#1:213\n*E\n"})
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.ui.window.w f26897a = new androidx.compose.ui.window.w(true, false, false, false, 14, (DefaultConstructorMarker) null);

    /* JADX INFO: compiled from: AndroidMenu.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f26898a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.y1<Boolean> f26899b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<androidx.compose.ui.graphics.s5> f26900c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.m6 f26901d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f26902e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f26903f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ float f26904g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ float f26905h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.l1 f26906i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> f26907j;

        /* JADX WARN: Multi-variable type inference failed */
        a(androidx.compose.ui.g0 g0Var, androidx.compose.animation.core.y1<Boolean> y1Var, androidx.compose.runtime.e5<androidx.compose.ui.graphics.s5> e5Var, androidx.compose.foundation.m6 m6Var, androidx.compose.ui.graphics.j5 j5Var, long j10, float f10, float f11, androidx.compose.foundation.l1 l1Var, Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
            this.f26898a = g0Var;
            this.f26899b = y1Var;
            this.f26900c = e5Var;
            this.f26901d = m6Var;
            this.f26902e = j5Var;
            this.f26903f = j10;
            this.f26904g = f10;
            this.f26905h = f11;
            this.f26906i = l1Var;
            this.f26907j = function3;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-917492520, i10, -1, "androidx.compose.material3.DropdownMenu.<anonymous> (AndroidMenu.android.kt:73)");
            }
            ck.d(this.f26898a, this.f26899b, this.f26900c, this.f26901d, this.f26902e, this.f26903f, this.f26904g, this.f26905h, this.f26906i, this.f26907j, h0Var, (androidx.compose.animation.core.y1.f7022e << 3) | androidx.media3.exoplayer.i5.R0);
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

    /* JADX WARN: Removed duplicated region for block: B:109:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e5  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use overload with parameters for shape, color, elevation, and border.", replaceWith = @ReplaceWith(expression = "DropdownMenu(\n    expanded = expanded,\n    onDismissRequest = onDismissRequest,\n    modifier = modifier,\n    offset = offset,\n    scrollState = scrollState,\n    properties = properties,\n    shape = MenuDefaults.shape,\n    containerColor = MenuDefaults.containerColor,\n    tonalElevation = MenuDefaults.TonalElevation,\n    shadowElevation = MenuDefaults.ShadowElevation,\n    border = null,\n    content = content,\n)", imports = {}))
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(final boolean z10, final Function0 function0, androidx.compose.ui.g0 g0Var, long j10, androidx.compose.foundation.m6 m6Var, androidx.compose.ui.window.w wVar, final Function3 function3, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        boolean z11;
        int i12;
        Function0 function02;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        long jFloatToRawIntBits;
        androidx.compose.foundation.m6 m6VarF;
        int i14;
        androidx.compose.ui.window.w wVar2;
        int i15;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final long j11;
        final androidx.compose.foundation.m6 m6Var2;
        final androidx.compose.ui.window.w wVar3;
        androidx.compose.runtime.o7 o7VarC0;
        int i16;
        androidx.compose.ui.g0 g0Var4;
        int i17;
        androidx.compose.foundation.m6 m6Var3;
        androidx.compose.ui.window.w wVar4;
        int i18;
        androidx.compose.ui.g0 g0Var5;
        long j12;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1518067413);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            z11 = z10;
        } else {
            z11 = z10;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.P(z11) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.t0(function02) ? 32 : 16;
            }
        }
        int i19 = i11 & 4;
        if (i19 != 0) {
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
                    jFloatToRawIntBits = j10;
                    i12 |= h0VarA0.U(jFloatToRawIntBits) ? 2048 : 1024;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        m6VarF = m6Var;
                        int i20 = h0VarA0.M(m6VarF) ? 16384 : 8192;
                        i12 |= i20;
                    } else {
                        m6VarF = m6Var;
                    }
                    i12 |= i20;
                } else {
                    m6VarF = m6Var;
                }
                i14 = i11 & 32;
                if (i14 != 0) {
                    i12 |= n.c.f61245m;
                } else {
                    if ((196608 & i10) == 0) {
                        wVar2 = wVar;
                        i12 |= h0VarA0.M(wVar2) ? 131072 : 65536;
                    }
                    if ((i11 & 64) != 0) {
                        if ((i10 & 1572864) == 0) {
                            i12 |= h0VarA0.t0(function3) ? 1048576 : 524288;
                        }
                        i15 = i12;
                        if (h0VarA0.r((i12 & 599187) != 599186, i15 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                if (i19 != 0) {
                                    g0Var2 = androidx.compose.ui.g0.O;
                                }
                                if (i13 != 0) {
                                    float f10 = 0;
                                    i16 = -57345;
                                    g0Var4 = g0Var2;
                                    jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f10)) & 4294967295L) | (((long) Float.floatToRawIntBits(f10)) << 32);
                                } else {
                                    i16 = -57345;
                                    g0Var4 = g0Var2;
                                }
                                if ((i11 & 16) != 0) {
                                    i17 = i15 & i16;
                                    m6VarF = androidx.compose.foundation.b6.f(0, h0VarA0, 0, 1);
                                } else {
                                    i17 = i15;
                                }
                                if (i14 != 0) {
                                    j12 = jFloatToRawIntBits;
                                    m6Var3 = m6VarF;
                                    wVar4 = new androidx.compose.ui.window.w(true, false, false, false, 14, (DefaultConstructorMarker) null);
                                    i18 = 1518067413;
                                    g0Var5 = g0Var4;
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(i18, i17, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:123)");
                                    }
                                    xj xjVar = xj.f28912a;
                                    h0Var2 = h0VarA0;
                                    h(z11, function02, g0Var5, j12, m6Var3, wVar4, xjVar.e(h0VarA0, 6), xjVar.a(h0VarA0, 6), xjVar.f(), xjVar.d(), null, function3, h0Var2, (i17 & 14) | 905969664 | (i17 & org.objectweb.asm.w.Y1) | (i17 & 896) | (i17 & 7168) | (57344 & i17) | (458752 & i17), ((i17 >> 15) & org.objectweb.asm.w.Y1) | 6, 0);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    g0Var3 = g0Var5;
                                    j11 = j12;
                                    m6Var2 = m6Var3;
                                    wVar3 = wVar4;
                                } else {
                                    m6Var3 = m6VarF;
                                    wVar4 = wVar2;
                                    i18 = 1518067413;
                                    g0Var5 = g0Var4;
                                }
                            } else {
                                h0VarA0.E();
                                if ((i11 & 16) != 0) {
                                    i17 = i15 & (-57345);
                                    m6Var3 = m6VarF;
                                    wVar4 = wVar2;
                                } else {
                                    m6Var3 = m6VarF;
                                    wVar4 = wVar2;
                                    i17 = i15;
                                }
                                i18 = 1518067413;
                                g0Var5 = g0Var2;
                            }
                            j12 = jFloatToRawIntBits;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            xj xjVar2 = xj.f28912a;
                            h0Var2 = h0VarA0;
                            h(z11, function02, g0Var5, j12, m6Var3, wVar4, xjVar2.e(h0VarA0, 6), xjVar2.a(h0VarA0, 6), xjVar2.f(), xjVar2.d(), null, function3, h0Var2, (i17 & 14) | 905969664 | (i17 & org.objectweb.asm.w.Y1) | (i17 & 896) | (i17 & 7168) | (57344 & i17) | (458752 & i17), ((i17 >> 15) & org.objectweb.asm.w.Y1) | 6, 0);
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            g0Var3 = g0Var5;
                            j11 = j12;
                            m6Var2 = m6Var3;
                            wVar3 = wVar4;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            g0Var3 = g0Var2;
                            j11 = jFloatToRawIntBits;
                            m6Var2 = m6VarF;
                            wVar3 = wVar2;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.r
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return s.k(z10, function0, g0Var3, j11, m6Var2, wVar3, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 1572864;
                    i15 = i12;
                    if (h0VarA0.r((i12 & 599187) != 599186, i15 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                wVar2 = wVar;
                if ((i11 & 64) != 0) {
                }
                i15 = i12;
                if (h0VarA0.r((i12 & 599187) != 599186, i15 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            jFloatToRawIntBits = j10;
            if ((i10 & 24576) == 0) {
            }
            i14 = i11 & 32;
            if (i14 != 0) {
            }
            wVar2 = wVar;
            if ((i11 & 64) != 0) {
            }
            i15 = i12;
            if (h0VarA0.r((i12 & 599187) != 599186, i15 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        jFloatToRawIntBits = j10;
        if ((i10 & 24576) == 0) {
        }
        i14 = i11 & 32;
        if (i14 != 0) {
        }
        wVar2 = wVar;
        if ((i11 & 64) != 0) {
        }
        i15 = i12;
        if (h0VarA0.r((i12 & 599187) != 599186, i15 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Replaced by a DropdownMenu function with a ScrollState parameter", replaceWith = @ReplaceWith(expression = "DropdownMenu(expanded,onDismissRequest, modifier, offset, rememberScrollState(), properties, content)", imports = {"androidx.compose.foundation.rememberScrollState"}))
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g(final boolean z10, final Function0 function0, androidx.compose.ui.g0 g0Var, long j10, androidx.compose.ui.window.w wVar, final Function3 function3, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        boolean z11;
        int i12;
        Function0 function02;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        int i14;
        Function3 function32;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.window.w wVar2;
        final androidx.compose.ui.g0 g0Var3;
        final long j11;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.runtime.h0 h0Var3;
        long jFloatToRawIntBits;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1744198621);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            z11 = z10;
        } else {
            z11 = z10;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.P(z11) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.t0(function02) ? 32 : 16;
            }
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
            } else if ((i10 & 3072) == 0) {
                i12 |= h0VarA0.U(j10) ? 2048 : 1024;
            }
            i14 = i11 & 16;
            if (i14 == 0) {
                i12 |= 24576;
            } else {
                if ((i10 & 24576) == 0) {
                    i12 |= h0VarA0.M(wVar) ? 16384 : 8192;
                }
                if ((i11 & 32) == 0) {
                    if ((i10 & n.c.f61245m) == 0) {
                        function32 = function3;
                        i12 |= h0VarA0.t0(function32) ? 131072 : 65536;
                    }
                    if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
                        h0Var2 = h0VarA0;
                        h0Var2.E();
                        wVar2 = wVar;
                        g0Var3 = g0Var2;
                        j11 = j10;
                    } else {
                        androidx.compose.ui.g0 g0Var4 = i15 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        if (i13 != 0) {
                            float f10 = 0;
                            h0Var3 = h0VarA0;
                            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f10)) & 4294967295L) | (((long) Float.floatToRawIntBits(f10)) << 32);
                        } else {
                            h0Var3 = h0VarA0;
                            jFloatToRawIntBits = j10;
                        }
                        androidx.compose.ui.window.w wVar3 = i14 != 0 ? new androidx.compose.ui.window.w(true, false, false, false, 14, (DefaultConstructorMarker) null) : wVar;
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(1744198621, i12, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:158)");
                        }
                        androidx.compose.runtime.h0 h0Var4 = h0Var3;
                        h0Var2 = h0Var4;
                        h(z11, function02, g0Var4, jFloatToRawIntBits, androidx.compose.foundation.b6.f(0, h0Var4, 0, 1), wVar3, null, 0L, 0.0f, 0.0f, null, function32, h0Var2, (i12 & 8190) | ((i12 << 3) & org.objectweb.asm.w.f117652d), (i12 >> 12) & org.objectweb.asm.w.Y1, 1984);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        g0Var3 = g0Var4;
                        j11 = jFloatToRawIntBits;
                        wVar2 = wVar3;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.q
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return s.l(z10, function0, g0Var3, j11, wVar2, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= n.c.f61245m;
                function32 = function3;
                if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            if ((i11 & 32) == 0) {
            }
            function32 = function3;
            if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        i14 = i11 & 16;
        if (i14 == 0) {
        }
        if ((i11 & 32) == 0) {
        }
        function32 = function3;
        if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:217:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0116  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(final boolean z10, @qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, long j10, @qd.m androidx.compose.foundation.m6 m6Var, @qd.m androidx.compose.ui.window.w wVar, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j11, float f10, float f11, @qd.m androidx.compose.foundation.l1 l1Var, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        Function0<Unit> function02;
        int i14;
        androidx.compose.ui.g0 g0Var2;
        int i15;
        long jFloatToRawIntBits;
        int i16;
        int i17;
        androidx.compose.ui.window.w wVar2;
        androidx.compose.ui.graphics.j5 j5Var2;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.foundation.m6 m6Var2;
        final float f12;
        final long j12;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.ui.graphics.j5 j5Var3;
        final long j13;
        final float f13;
        final androidx.compose.foundation.l1 l1Var2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.foundation.m6 m6VarF;
        androidx.compose.ui.graphics.j5 j5VarE;
        long jA;
        androidx.compose.foundation.l1 l1Var3;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.ui.graphics.j5 j5Var4;
        androidx.compose.foundation.m6 m6Var3;
        long j14;
        float f14;
        float f15;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1725609375);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                function02 = function0;
                i13 |= h0VarA0.t0(function02) ? 32 : 16;
            }
            i14 = i12 & 4;
            if (i14 == 0) {
                i13 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    g0Var2 = g0Var;
                    i13 |= h0VarA0.M(g0Var2) ? 256 : 128;
                }
                i15 = i12 & 8;
                if (i15 != 0) {
                    i13 |= 3072;
                    jFloatToRawIntBits = j10;
                    i16 = 32;
                } else {
                    jFloatToRawIntBits = j10;
                    i16 = 32;
                    if ((i10 & 3072) == 0) {
                        i13 |= h0VarA0.U(jFloatToRawIntBits) ? 2048 : 1024;
                    }
                }
                if ((i10 & 24576) == 0) {
                    i13 |= ((i12 & 16) == 0 && h0VarA0.M(m6Var)) ? 16384 : 8192;
                }
                i17 = i12 & 32;
                if (i17 != 0) {
                    i13 |= n.c.f61245m;
                    wVar2 = wVar;
                } else {
                    wVar2 = wVar;
                    if ((i10 & n.c.f61245m) == 0) {
                        i13 |= h0VarA0.M(wVar2) ? 131072 : 65536;
                    }
                }
                if ((i10 & 1572864) == 0) {
                    j5Var2 = j5Var;
                    i13 |= ((i12 & 64) == 0 && h0VarA0.M(j5Var2)) ? 1048576 : 524288;
                } else {
                    j5Var2 = j5Var;
                }
                if ((i10 & 12582912) == 0) {
                    i13 |= ((i12 & 128) == 0 && h0VarA0.U(j11)) ? 8388608 : 4194304;
                }
                i18 = i12 & 256;
                if (i18 != 0) {
                    i13 |= 100663296;
                } else if ((i10 & 100663296) == 0) {
                    i13 |= h0VarA0.R(f10) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                }
                i19 = i12 & 512;
                if (i19 == 0) {
                    if ((i10 & 805306368) == 0) {
                        i20 = i19;
                        i13 |= h0VarA0.R(f11) ? 536870912 : 268435456;
                    }
                    i21 = i12 & 1024;
                    if (i21 == 0) {
                        i23 = i11 | 6;
                        i22 = i21;
                    } else if ((i11 & 6) == 0) {
                        i22 = i21;
                        i23 = i11 | (h0VarA0.M(l1Var) ? 4 : 2);
                    } else {
                        i22 = i21;
                        i23 = i11;
                    }
                    if ((i12 & 2048) == 0) {
                        i23 |= 48;
                    } else if ((i11 & 48) == 0) {
                        i23 |= h0VarA0.t0(function3) ? i16 : 16;
                    }
                    i24 = i23;
                    if (h0VarA0.r((i13 & 306783379) == 306783378 || (i24 & 19) != 18, i13 & 1)) {
                        h0Var2 = h0VarA0;
                        h0Var2.E();
                        m6Var2 = m6Var;
                        f12 = f11;
                        j12 = jFloatToRawIntBits;
                        g0Var3 = g0Var2;
                        j5Var3 = j5Var2;
                        j13 = j11;
                        f13 = f10;
                        l1Var2 = l1Var;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            androidx.compose.ui.g0 g0Var5 = i14 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            if (i15 != 0) {
                                float f16 = 0;
                                jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f16)) << i16) | (((long) Float.floatToRawIntBits(f16)) & 4294967295L);
                            }
                            if ((i12 & 16) != 0) {
                                m6VarF = androidx.compose.foundation.b6.f(0, h0VarA0, 0, 1);
                                i13 &= -57345;
                            } else {
                                m6VarF = m6Var;
                            }
                            if (i17 != 0) {
                                wVar2 = f26897a;
                            }
                            if ((i12 & 64) != 0) {
                                j5VarE = xj.f28912a.e(h0VarA0, 6);
                                i13 &= -3670017;
                            } else {
                                j5VarE = j5Var2;
                            }
                            if ((i12 & 128) != 0) {
                                jA = xj.f28912a.a(h0VarA0, 6);
                                i13 &= -29360129;
                            } else {
                                jA = j11;
                            }
                            float f17 = i18 != 0 ? xj.f28912a.f() : f10;
                            float fD = i20 != 0 ? xj.f28912a.d() : f11;
                            if (i22 != 0) {
                                g0Var4 = g0Var5;
                                l1Var3 = null;
                            } else {
                                l1Var3 = l1Var;
                                g0Var4 = g0Var5;
                            }
                            j5Var4 = j5VarE;
                            m6Var3 = m6VarF;
                            j14 = jA;
                            f14 = f17;
                            f15 = fD;
                        } else {
                            h0VarA0.E();
                            if ((i12 & 16) != 0) {
                                i13 &= -57345;
                            }
                            if ((i12 & 64) != 0) {
                                i13 &= -3670017;
                            }
                            if ((i12 & 128) != 0) {
                                i13 &= -29360129;
                            }
                            m6Var3 = m6Var;
                            j14 = j11;
                            f14 = f10;
                            f15 = f11;
                            l1Var3 = l1Var;
                            g0Var4 = g0Var2;
                            j5Var4 = j5Var2;
                        }
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(1725609375, i13, i24, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:54)");
                        }
                        Object objR0 = h0VarA0.r0();
                        h0.a aVar = androidx.compose.runtime.h0.f30440a;
                        if (objR0 == aVar.a()) {
                            objR0 = new androidx.compose.animation.core.y1(Boolean.FALSE);
                            h0VarA0.h0(objR0);
                        }
                        androidx.compose.animation.core.y1 y1Var = (androidx.compose.animation.core.y1) objR0;
                        y1Var.f(Boolean.valueOf(z10));
                        if (((Boolean) y1Var.a()).booleanValue() || ((Boolean) y1Var.b()).booleanValue()) {
                            h0VarA0.N(1165905588);
                            Object objR02 = h0VarA0.r0();
                            if (objR02 == aVar.a()) {
                                androidx.compose.ui.graphics.s5.f32902b.getClass();
                                objR02 = androidx.compose.runtime.y8.g(androidx.compose.ui.graphics.s5.b(androidx.compose.ui.graphics.s5.f32903c), null, 2, null);
                                h0VarA0.h0(objR02);
                            }
                            final androidx.compose.runtime.e5 e5Var = (androidx.compose.runtime.e5) objR02;
                            androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m());
                            boolean zM = ((i13 & 7168) == 2048) | h0VarA0.M(eVar);
                            Object objR03 = h0VarA0.r0();
                            if (zM || objR03 == aVar.a()) {
                                objR03 = new androidx.compose.material3.internal.l2(jFloatToRawIntBits, eVar, 0, new Function2() { // from class: androidx.compose.material3.n
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return s.m(e5Var, (androidx.compose.ui.unit.t) obj, (androidx.compose.ui.unit.t) obj2);
                                    }
                                }, 4, null);
                                h0VarA0.h0(objR03);
                            }
                            androidx.compose.ui.window.c.a((androidx.compose.material3.internal.l2) objR03, function02, wVar2, androidx.compose.runtime.internal.a0.e(-917492520, true, new a(g0Var4, y1Var, e5Var, m6Var3, j5Var4, j14, f14, f15, l1Var3, function3), h0VarA0, 54), h0VarA0, (i13 & org.objectweb.asm.w.Y1) | 3072 | ((i13 >> 9) & 896), 0);
                            h0Var2 = h0VarA0;
                            h0Var2.J();
                        } else {
                            h0VarA0.N(1166965571);
                            h0VarA0.J();
                            h0Var2 = h0VarA0;
                        }
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        j12 = jFloatToRawIntBits;
                        g0Var3 = g0Var4;
                        m6Var2 = m6Var3;
                        j5Var3 = j5Var4;
                        j13 = j14;
                        f13 = f14;
                        f12 = f15;
                        l1Var2 = l1Var3;
                    }
                    final androidx.compose.ui.window.w wVar3 = wVar2;
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.o
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return s.n(z10, function0, g0Var3, j12, m6Var2, wVar3, j5Var3, j13, f13, f12, l1Var2, function3, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i13 |= 805306368;
                i20 = i19;
                i21 = i12 & 1024;
                if (i21 == 0) {
                }
                if ((i12 & 2048) == 0) {
                }
                i24 = i23;
                if (h0VarA0.r((i13 & 306783379) == 306783378 || (i24 & 19) != 18, i13 & 1)) {
                }
                final androidx.compose.ui.window.w wVar32 = wVar2;
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            g0Var2 = g0Var;
            i15 = i12 & 8;
            if (i15 != 0) {
            }
            if ((i10 & 24576) == 0) {
            }
            i17 = i12 & 32;
            if (i17 != 0) {
            }
            if ((i10 & 1572864) == 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            i18 = i12 & 256;
            if (i18 != 0) {
            }
            i19 = i12 & 512;
            if (i19 == 0) {
            }
            i20 = i19;
            i21 = i12 & 1024;
            if (i21 == 0) {
            }
            if ((i12 & 2048) == 0) {
            }
            i24 = i23;
            if (h0VarA0.r((i13 & 306783379) == 306783378 || (i24 & 19) != 18, i13 & 1)) {
            }
            final androidx.compose.ui.window.w wVar322 = wVar2;
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        function02 = function0;
        i14 = i12 & 4;
        if (i14 == 0) {
        }
        g0Var2 = g0Var;
        i15 = i12 & 8;
        if (i15 != 0) {
        }
        if ((i10 & 24576) == 0) {
        }
        i17 = i12 & 32;
        if (i17 != 0) {
        }
        if ((i10 & 1572864) == 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        i18 = i12 & 256;
        if (i18 != 0) {
        }
        i19 = i12 & 512;
        if (i19 == 0) {
        }
        i20 = i19;
        i21 = i12 & 1024;
        if (i21 == 0) {
        }
        if ((i12 & 2048) == 0) {
        }
        i24 = i23;
        if (h0VarA0.r((i13 & 306783379) == 306783378 || (i24 & 19) != 18, i13 & 1)) {
        }
        final androidx.compose.ui.window.w wVar3222 = wVar2;
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fb  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(@qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, boolean z10, @qd.m yj yjVar, @qd.m androidx.compose.foundation.layout.g8 g8Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        int i12;
        Function0<Unit> function02;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        int i14;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        int i15;
        boolean z11;
        yj yjVarG;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.foundation.interaction.j jVar2;
        final androidx.compose.ui.g0 g0Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        final boolean z12;
        final yj yjVar2;
        final androidx.compose.foundation.layout.g8 g8Var2;
        androidx.compose.runtime.o7 o7VarC0;
        int i21;
        androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.foundation.layout.g8 g8Var3;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-532959117);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            function24 = function2;
        } else {
            function24 = function2;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.t0(function24) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.t0(function02) ? 32 : 16;
            }
        }
        int i22 = i11 & 4;
        if (i22 != 0) {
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
                    function25 = function22;
                    i12 |= h0VarA0.t0(function25) ? 2048 : 1024;
                }
                i14 = i11 & 16;
                if (i14 != 0) {
                    i12 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        function26 = function23;
                        i12 |= h0VarA0.t0(function26) ? 16384 : 8192;
                    }
                    i15 = i11 & 32;
                    if (i15 == 0) {
                        i12 |= n.c.f61245m;
                    } else {
                        if ((196608 & i10) == 0) {
                            z11 = z10;
                            i12 |= h0VarA0.P(z11) ? 131072 : 65536;
                        }
                        if ((1572864 & i10) == 0) {
                            if ((i11 & 64) == 0) {
                                yjVarG = yjVar;
                                int i23 = h0VarA0.M(yjVarG) ? 1048576 : 524288;
                                i12 |= i23;
                            } else {
                                yjVarG = yjVar;
                            }
                            i12 |= i23;
                        } else {
                            yjVarG = yjVar;
                        }
                        i16 = i11 & 128;
                        if (i16 != 0) {
                            i12 |= 12582912;
                        } else {
                            if ((i10 & 12582912) == 0) {
                                i17 = i16;
                                i12 |= h0VarA0.M(g8Var) ? 8388608 : 4194304;
                            }
                            i18 = i11 & 256;
                            if (i18 != 0) {
                                if ((i10 & 100663296) == 0) {
                                    i19 = i18;
                                    i12 |= h0VarA0.M(jVar) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                                }
                                i20 = i12;
                                if (h0VarA0.r((i12 & 38347923) != 38347922, i20 & 1)) {
                                    h0VarA0.u0();
                                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                                        if (i22 != 0) {
                                            g0Var2 = androidx.compose.ui.g0.O;
                                        }
                                        if (i13 != 0) {
                                            function25 = null;
                                        }
                                        if (i14 != 0) {
                                            function26 = null;
                                        }
                                        if (i15 != 0) {
                                            z11 = true;
                                        }
                                        if ((i11 & 64) != 0) {
                                            i21 = i20 & (-3670017);
                                            yjVarG = xj.f28912a.g(h0VarA0, 6);
                                        } else {
                                            i21 = i20;
                                        }
                                        androidx.compose.foundation.layout.g8 g8VarC = i17 != 0 ? xj.f28912a.c() : g8Var;
                                        jVar3 = i19 != 0 ? null : jVar;
                                        g8Var3 = g8VarC;
                                    } else {
                                        h0VarA0.E();
                                        if ((i11 & 64) != 0) {
                                            i21 = i20 & (-3670017);
                                            g8Var3 = g8Var;
                                            jVar3 = jVar;
                                        } else {
                                            g8Var3 = g8Var;
                                            jVar3 = jVar;
                                            i21 = i20;
                                        }
                                    }
                                    Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29 = function26;
                                    boolean z13 = z11;
                                    yj yjVar3 = yjVarG;
                                    androidx.compose.ui.g0 g0Var4 = g0Var2;
                                    Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function210 = function25;
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(-532959117, i21, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                                    }
                                    h0Var2 = h0VarA0;
                                    ck.i(function24, function02, g0Var4, function210, function29, z13, yjVar3, g8Var3, jVar3, h0Var2, i21 & 268435454);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    g0Var3 = g0Var4;
                                    function27 = function210;
                                    function28 = function29;
                                    z12 = z13;
                                    yjVar2 = yjVar3;
                                    g8Var2 = g8Var3;
                                    jVar2 = jVar3;
                                } else {
                                    h0Var2 = h0VarA0;
                                    h0Var2.E();
                                    jVar2 = jVar;
                                    g0Var3 = g0Var2;
                                    function27 = function25;
                                    function28 = function26;
                                    z12 = z11;
                                    yjVar2 = yjVarG;
                                    g8Var2 = g8Var;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.p
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return s.j(function2, function0, g0Var3, function27, function28, z12, yjVar2, g8Var2, jVar2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i12 |= 100663296;
                            i19 = i18;
                            i20 = i12;
                            if (h0VarA0.r((i12 & 38347923) != 38347922, i20 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        i17 = i16;
                        i18 = i11 & 256;
                        if (i18 != 0) {
                        }
                        i19 = i18;
                        i20 = i12;
                        if (h0VarA0.r((i12 & 38347923) != 38347922, i20 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    z11 = z10;
                    if ((1572864 & i10) == 0) {
                    }
                    i16 = i11 & 128;
                    if (i16 != 0) {
                    }
                    i17 = i16;
                    i18 = i11 & 256;
                    if (i18 != 0) {
                    }
                    i19 = i18;
                    i20 = i12;
                    if (h0VarA0.r((i12 & 38347923) != 38347922, i20 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function26 = function23;
                i15 = i11 & 32;
                if (i15 == 0) {
                }
                z11 = z10;
                if ((1572864 & i10) == 0) {
                }
                i16 = i11 & 128;
                if (i16 != 0) {
                }
                i17 = i16;
                i18 = i11 & 256;
                if (i18 != 0) {
                }
                i19 = i18;
                i20 = i12;
                if (h0VarA0.r((i12 & 38347923) != 38347922, i20 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            function25 = function22;
            i14 = i11 & 16;
            if (i14 != 0) {
            }
            function26 = function23;
            i15 = i11 & 32;
            if (i15 == 0) {
            }
            z11 = z10;
            if ((1572864 & i10) == 0) {
            }
            i16 = i11 & 128;
            if (i16 != 0) {
            }
            i17 = i16;
            i18 = i11 & 256;
            if (i18 != 0) {
            }
            i19 = i18;
            i20 = i12;
            if (h0VarA0.r((i12 & 38347923) != 38347922, i20 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        function25 = function22;
        i14 = i11 & 16;
        if (i14 != 0) {
        }
        function26 = function23;
        i15 = i11 & 32;
        if (i15 == 0) {
        }
        z11 = z10;
        if ((1572864 & i10) == 0) {
        }
        i16 = i11 & 128;
        if (i16 != 0) {
        }
        i17 = i16;
        i18 = i11 & 256;
        if (i18 != 0) {
        }
        i19 = i18;
        i20 = i12;
        if (h0VarA0.r((i12 & 38347923) != 38347922, i20 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(Function2 function2, Function0 function0, androidx.compose.ui.g0 g0Var, Function2 function22, Function2 function23, boolean z10, yj yjVar, androidx.compose.foundation.layout.g8 g8Var, androidx.compose.foundation.interaction.j jVar, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        i(function2, function0, g0Var, function22, function23, z10, yjVar, g8Var, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(boolean z10, Function0 function0, androidx.compose.ui.g0 g0Var, long j10, androidx.compose.foundation.m6 m6Var, androidx.compose.ui.window.w wVar, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        f(z10, function0, g0Var, j10, m6Var, wVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(boolean z10, Function0 function0, androidx.compose.ui.g0 g0Var, long j10, androidx.compose.ui.window.w wVar, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        g(z10, function0, g0Var, j10, wVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(androidx.compose.runtime.e5 e5Var, androidx.compose.ui.unit.t tVar, androidx.compose.ui.unit.t tVar2) {
        e5Var.setValue(androidx.compose.ui.graphics.s5.b(ck.l(tVar, tVar2)));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(boolean z10, Function0 function0, androidx.compose.ui.g0 g0Var, long j10, androidx.compose.foundation.m6 m6Var, androidx.compose.ui.window.w wVar, androidx.compose.ui.graphics.j5 j5Var, long j11, float f10, float f11, androidx.compose.foundation.l1 l1Var, Function3 function3, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        h(z10, function0, g0Var, j10, m6Var, wVar, j5Var, j11, f10, f11, l1Var, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    @qd.l
    public static final androidx.compose.ui.window.w o() {
        return f26897a;
    }
}