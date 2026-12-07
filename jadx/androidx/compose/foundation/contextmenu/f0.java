package androidx.compose.foundation.contextmenu;

import androidx.annotation.m1;
import androidx.compose.foundation.a2;
import androidx.compose.foundation.b6;
import androidx.compose.foundation.layout.c9;
import androidx.compose.foundation.layout.d8;
import androidx.compose.foundation.layout.h9;
import androidx.compose.foundation.layout.p0;
import androidx.compose.foundation.layout.s0;
import androidx.compose.foundation.layout.t;
import androidx.compose.foundation.layout.u0;
import androidx.compose.foundation.layout.u9;
import androidx.compose.foundation.layout.x6;
import androidx.compose.foundation.layout.z6;
import androidx.compose.foundation.q0;
import androidx.compose.foundation.text.y1;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.runtime.z0;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.layout.f1;
import androidx.compose.ui.node.g;
import androidx.media3.exoplayer.i5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ContextMenuUi.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\t\u001aH\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\b\tH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001aP\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\b\tH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a<\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\b\tH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a?\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u001c\u0010\u0015\u001a\u0018\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\b\u0014¢\u0006\u0002\b\tH\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001ak\u0010\"\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0006\u001a\u00020\u00052*\b\u0002\u0010 \u001a$\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\u0002\b\u00142\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\"\u0010#\"\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&\"\u0014\u0010+\u001a\u00020(8\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010*\"\u001a\u00100\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"Landroidx/compose/ui/window/v;", "popupPositionProvider", "Lkotlin/Function0;", "", "onDismiss", "Landroidx/compose/ui/g0;", "modifier", "Lkotlin/Function1;", "Landroidx/compose/foundation/contextmenu/s;", "Lkotlin/ExtensionFunctionType;", "contextMenuBuilderBlock", "r", "(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/foundation/contextmenu/j;", "colors", "q", "(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/foundation/contextmenu/j;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V", "k", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/contextmenu/j;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/foundation/layout/s0;", "Landroidx/compose/runtime/q;", "content", "i", "(Landroidx/compose/foundation/contextmenu/j;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "", "label", "", "enabled", "Landroidx/compose/ui/graphics/h2;", "Lkotlin/ParameterName;", "name", "iconColor", "leadingIcon", "onClick", "n", "(Ljava/lang/String;ZLandroidx/compose/foundation/contextmenu/j;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/window/w;", "a", "Landroidx/compose/ui/window/w;", "DefaultPopupProperties", "", "b", "F", "DisabledAlpha", "c", "Landroidx/compose/foundation/contextmenu/j;", "v", "()Landroidx/compose/foundation/contextmenu/j;", "DefaultContextMenuColors", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContextMenuUi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextMenuUi.kt\nandroidx/compose/foundation/contextmenu/ContextMenuUiKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,378:1\n87#2:379\n84#2,9:380\n94#2:414\n81#3,6:389\n88#3,6:404\n96#3:413\n81#3,6:427\n88#3,6:442\n81#3,6:459\n88#3,6:474\n96#3:483\n96#3:487\n402#4,9:395\n411#4,3:410\n402#4,9:433\n411#4:448\n402#4,9:465\n411#4,3:480\n412#4,2:485\n1047#5,6:415\n1047#5,6:489\n99#6,6:421\n106#6:488\n70#7:449\n67#7,9:450\n77#7:484\n*S KotlinDebug\n*F\n+ 1 ContextMenuUi.kt\nandroidx/compose/foundation/contextmenu/ContextMenuUiKt\n*L\n155#1:379\n155#1:380,9\n155#1:414\n155#1:389,6\n155#1:404,6\n155#1:413\n193#1:427,6\n193#1:442,6\n213#1:459,6\n213#1:474,6\n213#1:483\n193#1:487\n155#1:395,9\n155#1:410,3\n193#1:433,9\n193#1:448\n213#1:465,9\n213#1:480,3\n193#1:485,2\n198#1:415,6\n135#1:489,6\n193#1:421,6\n193#1:488\n213#1:449\n213#1:450,9\n213#1:484\n*E\n"})
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.ui.window.w f7900a = new androidx.compose.ui.window.w(true, false, false, false, false, 30, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f7901b = 0.38f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final j f7902c;

    static {
        h2.a aVar = h2.f32494b;
        aVar.getClass();
        long j10 = h2.f32499g;
        aVar.getClass();
        long j11 = h2.f32495c;
        aVar.getClass();
        long j12 = h2.f32495c;
        aVar.getClass();
        long jW = h2.w(h2.f32495c, 0.38f, 0.0f, 0.0f, 0.0f, 14, null);
        aVar.getClass();
        f7902c = new j(j10, j11, j12, jW, h2.w(h2.f32495c, 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    @k0(endOffset = 5885, key = -527864079, startOffset = 5265)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @m1
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(@qd.l j jVar, @qd.m androidx.compose.ui.g0 g0Var, @qd.l final Function3<? super s0, ? super h0, ? super Integer, Unit> function3, @qd.m h0 h0Var, final int i10, final int i11) {
        j jVar2;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        androidx.compose.ui.g0 g0Var3;
        o7 o7VarC0;
        h0 h0VarA0 = h0Var.a0(-527864079);
        if ((i10 & 6) == 0) {
            jVar2 = jVar;
            i12 = (h0VarA0.M(jVar2) ? 4 : 2) | i10;
        } else {
            jVar2 = jVar;
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 == 0) {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i10 & i5.R0) == 0) {
                i12 |= h0VarA0.t0(function3) ? 256 : 128;
            }
            if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) == 146, i12 & 1)) {
                h0VarA0.E();
                g0Var3 = g0Var2;
            } else {
                g0Var3 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                if (j0.G()) {
                    j0.Q(-527864079, i12, -1, "androidx.compose.foundation.contextmenu.ContextMenuColumn (ContextMenuUi.kt:153)");
                }
                t tVar = t.f7940a;
                androidx.compose.ui.g0 g0VarM = b6.m(d8.u(x6.d(androidx.compose.foundation.y.d(androidx.compose.ui.draw.f0.h(g0Var3, tVar.o(), androidx.compose.foundation.shape.o.h(tVar.c()), false, 0L, 0L, 28, null), jVar2.a(), null, 2, null), z6.Max), 0.0f, tVar.p(), 1, null), b6.f(0, h0VarA0, 0, 1), false, null, false, 14, null);
                int i14 = (i12 << 3) & 7168;
                f1 f1VarB = p0.b(androidx.compose.foundation.layout.t.f10416a.y(), androidx.compose.ui.e.f31990a.u(), h0VarA0, 0);
                int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, 0));
                z0 z0VarU = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarM);
                g.a aVar = androidx.compose.ui.node.g.S;
                Function0<androidx.compose.ui.node.g> function0B = aVar.b();
                if (h0VarA0.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0VarA0.A();
                if (h0VarA0.Y()) {
                    h0VarA0.z0(function0B);
                } else {
                    h0VarA0.v();
                }
                androidx.compose.animation.h0.a(aVar, h0VarA0, f1VarB, h0VarA0, z0VarU);
                q9.o(h0VarA0, g0VarN, q0.a(aVar, h0VarA0, Integer.valueOf(iHashCode), h0VarA0));
                if (e0.a(((i14 >> 6) & org.objectweb.asm.w.Y1) | 6, function3, u0.f10483a, h0VarA0)) {
                    j0.P();
                }
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                final j jVar3 = jVar2;
                final androidx.compose.ui.g0 g0Var4 = g0Var3;
                ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.contextmenu.w
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return f0.j(jVar3, g0Var4, function3, i10, i11, (h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i12 |= 48;
        g0Var2 = g0Var;
        if ((i10 & i5.R0) == 0) {
        }
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) == 146, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(j jVar, androidx.compose.ui.g0 g0Var, Function3 function3, int i10, int i11, h0 h0Var, int i12) {
        i(jVar, g0Var, function3, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @k0(endOffset = 5223, key = -625529233, startOffset = 4639)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void k(@qd.m androidx.compose.ui.g0 g0Var, @qd.m j jVar, @qd.l final Function1<? super s, Unit> function1, @qd.m h0 h0Var, final int i10, final int i11) {
        int i12;
        final androidx.compose.ui.g0 g0Var2;
        final j jVar2;
        h0 h0VarA0 = h0Var.a0(-625529233);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.M(jVar) ? 32 : 16;
        }
        if ((i10 & i5.R0) == 0) {
            i12 |= h0VarA0.t0(function1) ? 256 : 128;
        }
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
            if (i13 != 0) {
                g0Var = androidx.compose.ui.g0.O;
            }
            androidx.compose.ui.g0 g0Var3 = g0Var;
            if (i14 != 0) {
                jVar = f7902c;
            }
            final j jVar3 = jVar;
            if (j0.G()) {
                j0.Q(-625529233, i12, -1, "androidx.compose.foundation.contextmenu.ContextMenuColumnBuilder (ContextMenuUi.kt:132)");
            }
            i(jVar3, g0Var3, androidx.compose.runtime.internal.a0.e(-250345048, true, new Function3() { // from class: androidx.compose.foundation.contextmenu.x
                @Override // kotlin.jvm.functions.Function3
                public final Object r(Object obj, Object obj2, Object obj3) {
                    return f0.l(function1, jVar3, (s0) obj, (h0) obj2, ((Integer) obj3).intValue());
                }
            }, h0VarA0, 54), h0VarA0, ((i12 >> 3) & 14) | i5.R0 | ((i12 << 3) & org.objectweb.asm.w.Y1), 0);
            if (j0.G()) {
                j0.P();
            }
            jVar2 = jVar3;
            g0Var2 = g0Var3;
        } else {
            h0VarA0.E();
            g0Var2 = g0Var;
            jVar2 = jVar;
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.contextmenu.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return f0.m(g0Var2, jVar2, function1, i10, i11, (h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @k0(endOffset = 5221, key = -250345048, startOffset = 4864)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit l(Function1 function1, j jVar, s0 s0Var, h0 h0Var, int i10) {
        if (h0Var.r((i10 & 17) != 16, i10 & 1)) {
            if (j0.G()) {
                j0.Q(-250345048, i10, -1, "androidx.compose.foundation.contextmenu.ContextMenuColumnBuilder.<anonymous> (ContextMenuUi.kt:134)");
            }
            Object objR0 = h0Var.r0();
            if (objR0 == h0.f30440a.a()) {
                objR0 = new s(c.f7876a.d());
                h0Var.h0(objR0);
            }
            s sVar = (s) objR0;
            sVar.e();
            function1.invoke(sVar);
            sVar.c(jVar, h0Var, 0);
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(androidx.compose.ui.g0 g0Var, j jVar, Function1 function1, int i10, int i11, h0 h0Var, int i12) {
        k(g0Var, jVar, function1, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    @k0(endOffset = 8411, key = -2001167027, startOffset = 6020)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @m1
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void n(@qd.l final String str, final boolean z10, @qd.l final j jVar, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function3<? super h2, ? super h0, ? super Integer, Unit> function3, @qd.l final Function0<Unit> function0, @qd.m h0 h0Var, final int i10, final int i11) {
        String str2;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        Function3<? super h2, ? super h0, ? super Integer, Unit> function32;
        int i14;
        h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final Function3<? super h2, ? super h0, ? super Integer, Unit> function33;
        o7 o7VarC0;
        h0 h0VarA0 = h0Var.a0(-2001167027);
        if ((i10 & 6) == 0) {
            str2 = str;
            i12 = (h0VarA0.M(str2) ? 4 : 2) | i10;
        } else {
            str2 = str;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.P(z10) ? 32 : 16;
        }
        if ((i10 & i5.R0) == 0) {
            i12 |= h0VarA0.M(jVar) ? 256 : 128;
        }
        int i15 = i11 & 8;
        if (i15 != 0) {
            i12 |= 3072;
        } else {
            if ((i10 & 3072) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 2048 : 1024;
            }
            i13 = i11 & 16;
            if (i13 != 0) {
                if ((i10 & 24576) == 0) {
                    function32 = function3;
                    i12 |= h0VarA0.t0(function32) ? 16384 : 8192;
                }
                if ((196608 & i10) == 0) {
                    i12 |= h0VarA0.t0(function0) ? 131072 : 65536;
                }
                i14 = i12;
                if (h0VarA0.r((74899 & i14) != 74898, i14 & 1)) {
                    androidx.compose.ui.g0 g0Var4 = i15 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                    if (i13 != 0) {
                        function32 = null;
                    }
                    if (j0.G()) {
                        j0.Q(-2001167027, i14, -1, "androidx.compose.foundation.contextmenu.ContextMenuItem (ContextMenuUi.kt:191)");
                    }
                    t tVar = t.f7940a;
                    e.c cVarK = tVar.k();
                    t.f fVarG = androidx.compose.foundation.layout.t.f10416a.G(tVar.h());
                    boolean z11 = ((i14 & org.objectweb.asm.w.Y1) == 32) | ((458752 & i14) == 131072);
                    Object objR0 = h0VarA0.r0();
                    if (z11 || objR0 == h0.f30440a.a()) {
                        objR0 = new Function0() { // from class: androidx.compose.foundation.contextmenu.a0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return f0.o(z10, function0);
                            }
                        };
                        h0VarA0.h0(objR0);
                    }
                    androidx.compose.ui.g0 g0Var5 = g0Var4;
                    androidx.compose.ui.g0 g0VarU = d8.u(u9.z(u9.h(a2.s(g0Var5, z10, str2, null, null, (Function0) objR0, 12, null), 0.0f, 1, null), tVar.b(), tVar.n(), tVar.a(), tVar.n()), tVar.h(), 0.0f, 2, null);
                    f1 f1VarE = c9.e(fVarG, cVarK, h0VarA0, 54);
                    int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, 0));
                    z0 z0VarU = h0VarA0.u();
                    androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarU);
                    g.a aVar = androidx.compose.ui.node.g.S;
                    Function0<androidx.compose.ui.node.g> function0B = aVar.b();
                    if (h0VarA0.b0() == null) {
                        androidx.compose.runtime.a0.r();
                        throw null;
                    }
                    h0VarA0.A();
                    if (h0VarA0.Y()) {
                        h0VarA0.z0(function0B);
                    } else {
                        h0VarA0.v();
                    }
                    androidx.compose.animation.h0.a(aVar, h0VarA0, f1VarE, h0VarA0, z0VarU);
                    q9.o(h0VarA0, g0VarN, q0.a(aVar, h0VarA0, Integer.valueOf(iHashCode), h0VarA0));
                    h9 h9Var = h9.f10034a;
                    if (function32 == null) {
                        h0VarA0.N(-1597947094);
                        h0VarA0.J();
                    } else {
                        h0VarA0.N(-1597947093);
                        androidx.compose.ui.g0 g0VarS = u9.s(androidx.compose.ui.g0.O, tVar.i(), 0.0f, tVar.i(), tVar.i(), 2, null);
                        f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
                        int iHashCode2 = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, 0));
                        z0 z0VarU2 = h0VarA0.u();
                        androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarS);
                        Function0<androidx.compose.ui.node.g> function0B2 = aVar.b();
                        if (h0VarA0.b0() == null) {
                            androidx.compose.runtime.a0.r();
                            throw null;
                        }
                        h0VarA0.A();
                        if (h0VarA0.Y()) {
                            h0VarA0.z0(function0B2);
                        } else {
                            h0VarA0.v();
                        }
                        androidx.compose.animation.h0.a(aVar, h0VarA0, f1VarK, h0VarA0, z0VarU2);
                        q9.o(h0VarA0, g0VarN2, q0.a(aVar, h0VarA0, Integer.valueOf(iHashCode2), h0VarA0));
                        function32.r(h2.n(z10 ? jVar.d() : jVar.b()), h0VarA0, 0);
                        h0VarA0.y();
                        h0VarA0.J();
                    }
                    Function3<? super h2, ? super h0, ? super Integer, Unit> function34 = function32;
                    h0Var2 = h0VarA0;
                    y1.A(str, h9Var.g(androidx.compose.ui.g0.O, 1.0f, true), tVar.q(z10 ? jVar.e() : jVar.c()), null, 0, false, 1, 0, null, null, h0Var2, (i14 & 14) | 1572864, 952);
                    h0Var2.y();
                    if (j0.G()) {
                        j0.P();
                    }
                    g0Var3 = g0Var5;
                    function33 = function34;
                } else {
                    h0Var2 = h0VarA0;
                    h0Var2.E();
                    g0Var3 = g0Var2;
                    function33 = function32;
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                    ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.contextmenu.b0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return f0.p(str, z10, jVar, g0Var3, function33, function0, i10, i11, (h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= 24576;
            function32 = function3;
            if ((196608 & i10) == 0) {
            }
            i14 = i12;
            if (h0VarA0.r((74899 & i14) != 74898, i14 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 16;
        if (i13 != 0) {
        }
        function32 = function3;
        if ((196608 & i10) == 0) {
        }
        i14 = i12;
        if (h0VarA0.r((74899 & i14) != 74898, i14 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(boolean z10, Function0 function0) {
        if (z10) {
            function0.invoke();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(String str, boolean z10, j jVar, androidx.compose.ui.g0 g0Var, Function3 function3, Function0 function0, int i10, int i11, h0 h0Var, int i12) {
        n(str, z10, jVar, g0Var, function3, function0, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    @k0(endOffset = 4616, key = -305401220, startOffset = 4149)
    @m1
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void q(@qd.l final androidx.compose.ui.window.v vVar, @qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, @qd.l final j jVar, @qd.l final Function1<? super s, Unit> function1, @qd.m h0 h0Var, final int i10, final int i11) {
        int i12;
        final androidx.compose.ui.g0 g0Var2;
        o7 o7VarC0;
        h0 h0VarA0 = h0Var.a0(-305401220);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(vVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function0) ? 32 : 16;
        }
        int i13 = i11 & 4;
        if (i13 == 0) {
            if ((i10 & i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            if ((i10 & 3072) == 0) {
                i12 |= h0VarA0.M(jVar) ? 2048 : 1024;
            }
            if ((i10 & 24576) == 0) {
                i12 |= h0VarA0.t0(function1) ? 16384 : 8192;
            }
            if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
                h0VarA0.E();
            } else {
                final androidx.compose.ui.g0 g0Var3 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                if (j0.G()) {
                    j0.Q(-305401220, i12, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup (ContextMenuUi.kt:117)");
                }
                androidx.compose.ui.window.c.a(vVar, function0, f7900a, androidx.compose.runtime.internal.a0.e(-1271367778, true, new Function2() { // from class: androidx.compose.foundation.contextmenu.c0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return f0.t(g0Var3, jVar, function1, (h0) obj, ((Integer) obj2).intValue());
                    }
                }, h0VarA0, 54), h0VarA0, (i12 & 14) | 3456 | (i12 & org.objectweb.asm.w.Y1), 0);
                if (j0.G()) {
                    j0.P();
                }
                g0Var2 = g0Var3;
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.contextmenu.d0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return f0.u(vVar, function0, g0Var2, jVar, function1, i10, i11, (h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i12 |= i5.R0;
        g0Var2 = g0Var;
        if ((i10 & 3072) == 0) {
        }
        if ((i10 & 24576) == 0) {
        }
        if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    @k0(endOffset = 4107, key = 307841774, startOffset = 3663)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void r(@qd.l androidx.compose.ui.window.v vVar, @qd.l Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, @qd.l Function1<? super s, Unit> function1, @qd.m h0 h0Var, final int i10, final int i11) {
        int i12;
        Function0<Unit> function02;
        final Function1<? super s, Unit> function12;
        final androidx.compose.ui.window.v vVar2;
        final androidx.compose.ui.g0 g0Var2;
        h0 h0VarA0 = h0Var.a0(307841774);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(vVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function0) ? 32 : 16;
        }
        int i13 = i11 & 4;
        if (i13 != 0) {
            i12 |= i5.R0;
        } else if ((i10 & i5.R0) == 0) {
            i12 |= h0VarA0.M(g0Var) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= h0VarA0.t0(function1) ? 2048 : 1024;
        }
        if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
            if (i13 != 0) {
                g0Var = androidx.compose.ui.g0.O;
            }
            androidx.compose.ui.g0 g0Var3 = g0Var;
            if (j0.G()) {
                j0.Q(307841774, i12, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup (ContextMenuUi.kt:99)");
            }
            function02 = function0;
            q(vVar, function02, g0Var3, g0.b(h0VarA0, 0), function1, h0VarA0, (i12 & androidx.media3.exoplayer.analytics.b.f50371b0) | ((i12 << 3) & 57344), 0);
            vVar2 = vVar;
            function12 = function1;
            if (j0.G()) {
                j0.P();
            }
            g0Var2 = g0Var3;
        } else {
            function02 = function0;
            function12 = function1;
            vVar2 = vVar;
            h0VarA0.E();
            g0Var2 = g0Var;
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            final Function0<Unit> function03 = function02;
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.contextmenu.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return f0.s(vVar2, function03, g0Var2, function12, i10, i11, (h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(androidx.compose.ui.window.v vVar, Function0 function0, androidx.compose.ui.g0 g0Var, Function1 function1, int i10, int i11, h0 h0Var, int i12) {
        r(vVar, function0, g0Var, function1, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @k0(endOffset = 4614, key = -1271367778, startOffset = 4531)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit t(androidx.compose.ui.g0 g0Var, j jVar, Function1 function1, h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (j0.G()) {
                j0.Q(-1271367778, i10, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup.<anonymous> (ContextMenuUi.kt:123)");
            }
            k(g0Var, jVar, function1, h0Var, 0, 0);
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(androidx.compose.ui.window.v vVar, Function0 function0, androidx.compose.ui.g0 g0Var, j jVar, Function1 function1, int i10, int i11, h0 h0Var, int i12) {
        q(vVar, function0, g0Var, jVar, function1, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @qd.l
    public static final j v() {
        return f7902c;
    }
}