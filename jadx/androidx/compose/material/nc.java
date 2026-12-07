package androidx.compose.material;

import androidx.compose.material.nc;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import androidx.compose.ui.text.style.j;
import androidx.profileinstaller.n;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ListItem.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a\u0092\u0001\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0015\b\u0002\u0010\u0005\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00042\u0015\b\u0002\u0010\u0006\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0015\b\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00042\u0015\b\u0002\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00042\u0011\u0010\u000b\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0007¢\u0006\u0004\b\f\u0010\r\u001a:\u0010\u0012\u001a\u00020\u00032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0011\u0010\u0011\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a4\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0011\u0010\u0011\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001aA\u0010\u001b\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00042\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0013\u0010\u0005\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "icon", "secondaryText", "", "singleLineSecondaryText", "overlineText", "trailing", "text", "i", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "", "Landroidx/compose/ui/unit/i;", "offsets", "content", "g", "(Ljava/util/List;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "offset", "l", "(FLandroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/text/v4;", "textStyle", "", "contentAlpha", "p", "(Landroidx/compose/ui/text/v4;FLkotlin/jvm/functions/Function2;)Lkotlin/jvm/functions/Function2;", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nListItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListItem.kt\nandroidx/compose/material/ListItemKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,444:1\n1047#2,6:445\n1047#2,6:451\n1047#2,6:487\n79#3,6:457\n86#3,3:472\n89#3,2:481\n93#3:486\n79#3,6:493\n86#3,3:508\n89#3,2:517\n93#3:522\n347#4,9:463\n356#4,3:483\n347#4,9:499\n356#4,3:519\n4206#5,6:475\n4206#5,6:511\n*S KotlinDebug\n*F\n+ 1 ListItem.kt\nandroidx/compose/material/ListItemKt\n*L\n96#1:445,6\n366#1:451,6\n405#1:487,6\n366#1:457,6\n366#1:472,3\n366#1:481,2\n366#1:486\n405#1:493,6\n405#1:508,3\n405#1:517,2\n405#1:522\n366#1:463,9\n366#1:483,3\n405#1:499,9\n405#1:519,3\n366#1:475,6\n405#1:511,6\n*E\n"})
public final class nc {

    /* JADX INFO: compiled from: ListItem.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nListItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListItem.kt\nandroidx/compose/material/ListItemKt$BaselinesOffsetColumn$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,444:1\n150#2,3:445\n34#2,6:448\n153#2:454\n269#2,3:455\n34#2,6:458\n272#2:464\n70#2,6:465\n70#2,6:471\n*S KotlinDebug\n*F\n+ 1 ListItem.kt\nandroidx/compose/material/ListItemKt$BaselinesOffsetColumn$1$1\n*L\n368#1:445,3\n368#1:448,6\n368#1:454\n371#1:455,3\n371#1:458,6\n371#1:464\n374#1:465,6\n386#1:471,6\n*E\n"})
    static final class a implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List<androidx.compose.ui.unit.i> f18274a;

        a(List<androidx.compose.ui.unit.i> list) {
            this.f18274a = list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit g(List list, int[] iArr, t2.a aVar) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                t2.a.e0(aVar, (androidx.compose.ui.layout.t2) list.get(i10), 0, iArr[i10], 0.0f, 4, null);
            }
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.layout.f1
        public final androidx.compose.ui.layout.g1 a(androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
            int iT1;
            long jD = androidx.compose.ui.unit.c.d(j10, 0, 0, 0, Integer.MAX_VALUE, 3, null);
            final ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            int iA = 0;
            while (iA < size) {
                iA = androidx.compose.foundation.lazy.layout.h1.a(list.get(iA), jD, arrayList, iA, 1);
            }
            Integer numValueOf = 0;
            int size2 = arrayList.size();
            for (int i10 = 0; i10 < size2; i10++) {
                numValueOf = Integer.valueOf(Math.max(numValueOf.intValue(), ((androidx.compose.ui.layout.t2) arrayList.get(i10)).w1()));
            }
            int iIntValue = numValueOf.intValue();
            final int[] iArr = new int[arrayList.size()];
            List<androidx.compose.ui.unit.i> list2 = this.f18274a;
            int size3 = arrayList.size();
            int iT12 = 0;
            for (int i11 = 0; i11 < size3; i11++) {
                androidx.compose.ui.layout.t2 t2Var = (androidx.compose.ui.layout.t2) arrayList.get(i11);
                if (i11 > 0) {
                    int i12 = i11 - 1;
                    iT1 = ((androidx.compose.ui.layout.t2) arrayList.get(i12)).t1() - ((androidx.compose.ui.layout.t2) arrayList.get(i12)).L(androidx.compose.ui.layout.b.b());
                } else {
                    iT1 = 0;
                }
                int iMax = Math.max(0, (h1Var.f8(list2.get(i11).u()) - t2Var.L(androidx.compose.ui.layout.b.a())) - iT1);
                iArr[i11] = iMax + iT12;
                iT12 += t2Var.t1() + iMax;
            }
            return androidx.compose.ui.layout.h1.h8(h1Var, iIntValue, iT12, null, new Function1() { // from class: androidx.compose.material.mc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return nc.a.g(arrayList, iArr, (t2.a) obj);
                }
            }, 4, null);
        }
    }

    /* JADX INFO: compiled from: ListItem.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nListItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListItem.kt\nandroidx/compose/material/ListItemKt$OffsetToBaselineOrCenter$1$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,444:1\n30#2:445\n80#3:446\n*S KotlinDebug\n*F\n+ 1 ListItem.kt\nandroidx/compose/material/ListItemKt$OffsetToBaselineOrCenter$1$1\n*L\n418#1:445\n418#1:446\n*E\n"})
    static final class b implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f18275a;

        b(float f10) {
            this.f18275a = f10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit g(androidx.compose.ui.layout.t2 t2Var, int i10, t2.a aVar) {
            t2.a.e0(aVar, t2Var, 0, i10, 0.0f, 4, null);
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.layout.f1
        public final androidx.compose.ui.layout.g1 a(androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
            int iMax;
            final int iA;
            final androidx.compose.ui.layout.t2 t2VarZ0 = list.get(0).Z0(androidx.compose.ui.unit.c.d(j10, 0, 0, 0, 0, 11, null));
            int iL = t2VarZ0.L(androidx.compose.ui.layout.b.a());
            if (iL != Integer.MIN_VALUE) {
                iA = h1Var.f8(this.f18275a) - iL;
                iMax = Math.max(androidx.compose.ui.unit.c.q(j10), t2VarZ0.t1() + iA);
            } else {
                iMax = Math.max(androidx.compose.ui.unit.c.q(j10), t2VarZ0.t1());
                androidx.compose.ui.e eVarI = androidx.compose.ui.e.f31990a.i();
                androidx.compose.ui.unit.v.f37266b.getClass();
                iA = (int) (eVarI.a(androidx.compose.ui.unit.v.f37267c, (((long) 0) << 32) | (((long) (iMax - t2VarZ0.t1())) & 4294967295L), h1Var.getLayoutDirection()) & 4294967295L);
            }
            return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), iMax, null, new Function1() { // from class: androidx.compose.material.oc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return nc.b.g(t2VarZ0, iA, (t2.a) obj);
                }
            }, 4, null);
        }
    }

    public static Unit f(androidx.compose.ui.semantics.k0 k0Var) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 14430, key = 872528548, startOffset = 13180)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void g(final List<androidx.compose.ui.unit.i> list, androidx.compose.ui.g0 g0Var, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(872528548);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(list) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.M(g0Var) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= h0VarA0.t0(function2) ? 256 : 128;
        }
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
            if (i13 != 0) {
                g0Var = androidx.compose.ui.g0.O;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(872528548, i12, -1, "androidx.compose.material.BaselinesOffsetColumn (ListItem.kt:364)");
            }
            boolean zT0 = h0VarA0.t0(list);
            Object objR0 = h0VarA0.r0();
            if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new a(list);
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR0;
            int i14 = ((i12 >> 6) & 14) | (i12 & org.objectweb.asm.w.Y1);
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0Var);
            g.a aVar = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar.b();
            int i15 = ((i14 << 6) & 896) | 6;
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
            Function2 function2A = n.a(aVar, h0VarA0, f1Var, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar.g());
            if (androidx.compose.foundation.r0.a((i15 >> 6) & 14, function2, h0VarA0)) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        final androidx.compose.ui.g0 g0Var2 = g0Var;
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.gc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return nc.h(list, g0Var2, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(List list, androidx.compose.ui.g0 g0Var, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        g(list, g0Var, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00df  */
    @androidx.compose.runtime.internal.k0(endOffset = 4666, key = 1618131318, startOffset = 3150)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][_][_][_][_]]")
    @ga
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(@qd.m androidx.compose.ui.g0 g0Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, boolean z10, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        int i13;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        int i14;
        int i15;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        int i16;
        final androidx.compose.ui.g0 g0Var2;
        final boolean z11;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function210;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function212;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1618131318);
        int i17 = i11 & 1;
        if (i17 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i18 = i11 & 2;
        if (i18 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                function26 = function2;
                i12 |= h0VarA0.t0(function26) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    function27 = function22;
                    i12 |= h0VarA0.t0(function27) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        i12 |= h0VarA0.P(z10) ? 2048 : 1024;
                    }
                    i15 = i11 & 16;
                    if (i15 != 0) {
                        if ((i10 & 24576) == 0) {
                            function28 = function23;
                            i12 |= h0VarA0.t0(function28) ? 16384 : 8192;
                        }
                        i16 = i11 & 32;
                        if (i16 != 0) {
                            i12 |= n.c.f61245m;
                        } else if ((i10 & n.c.f61245m) == 0) {
                            i12 |= h0VarA0.t0(function24) ? 131072 : 65536;
                        }
                        if ((i10 & 1572864) == 0) {
                            i12 |= h0VarA0.t0(function25) ? 1048576 : 524288;
                        }
                        if (h0VarA0.r((i12 & 599187) != 599186, i12 & 1)) {
                            androidx.compose.ui.g0 g0Var3 = i17 != 0 ? androidx.compose.ui.g0.O : g0Var;
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function213 = i18 != 0 ? null : function26;
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function214 = i13 != 0 ? null : function27;
                            boolean z12 = i14 != 0 ? true : z10;
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function215 = i15 != 0 ? null : function28;
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function216 = i16 == 0 ? function24 : null;
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(1618131318, i12, -1, "androidx.compose.material.ListItem (ListItem.kt:87)");
                            }
                            rq rqVarC = sc.f19294a.c(h0VarA0, 6);
                            androidx.compose.ui.text.v4 v4VarN = rqVarC.n();
                            a7 a7Var = a7.f16251a;
                            Function2<androidx.compose.runtime.h0, Integer, Unit> function2P = p(v4VarN, a7Var.c(h0VarA0, 6), function25);
                            Intrinsics.m(function2P);
                            Function2<androidx.compose.runtime.h0, Integer, Unit> function2P2 = p(rqVarC.d(), a7Var.d(h0VarA0, 6), function214);
                            Function2<androidx.compose.runtime.h0, Integer, Unit> function2P3 = p(rqVarC.m(), a7Var.c(h0VarA0, 6), function215);
                            Function2<androidx.compose.runtime.h0, Integer, Unit> function2P4 = p(rqVarC.f(), a7Var.c(h0VarA0, 6), function216);
                            Object objR0 = h0VarA0.r0();
                            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR0 = new kc();
                                h0VarA0.h0(objR0);
                            }
                            androidx.compose.ui.g0 g0VarE = androidx.compose.ui.semantics.y.e(g0Var3, true, (Function1) objR0);
                            if (function2P2 == null && function2P3 == null) {
                                h0VarA0.N(-961949257);
                                df.f16682a.b(g0VarE, function213, function2P, function2P4, h0VarA0, (i12 & org.objectweb.asm.w.Y1) | 24576, 0);
                                h0VarA0.J();
                            } else if ((function2P3 == null && z12) || function2P2 == null) {
                                h0VarA0.N(-961749989);
                                qq.f18924a.e(g0VarE, function213, function2P, function2P2, function2P3, function2P4, h0VarA0, (i12 & org.objectweb.asm.w.Y1) | 1572864, 0);
                                h0VarA0 = h0VarA0;
                                h0VarA0.J();
                            } else {
                                h0VarA0.N(-961536647);
                                kq.f17974a.c(g0VarE, function213, function2P, function2P2, function2P3, function2P4, h0VarA0, (i12 & org.objectweb.asm.w.Y1) | 1572864, 0);
                                h0VarA0 = h0VarA0;
                                h0VarA0.J();
                            }
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            function211 = function214;
                            z11 = z12;
                            function212 = function215;
                            function210 = function213;
                            function29 = function216;
                            g0Var2 = g0Var3;
                        } else {
                            h0VarA0.E();
                            g0Var2 = g0Var;
                            z11 = z10;
                            function29 = function24;
                            function210 = function26;
                            function211 = function27;
                            function212 = function28;
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.lc
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return nc.k(g0Var2, function210, function211, z11, function212, function29, function25, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 24576;
                    function28 = function23;
                    i16 = i11 & 32;
                    if (i16 != 0) {
                    }
                    if ((i10 & 1572864) == 0) {
                    }
                    if (h0VarA0.r((i12 & 599187) != 599186, i12 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 != null) {
                    }
                }
                i15 = i11 & 16;
                if (i15 != 0) {
                }
                function28 = function23;
                i16 = i11 & 32;
                if (i16 != 0) {
                }
                if ((i10 & 1572864) == 0) {
                }
                if (h0VarA0.r((i12 & 599187) != 599186, i12 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                }
            }
            function27 = function22;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            i15 = i11 & 16;
            if (i15 != 0) {
            }
            function28 = function23;
            i16 = i11 & 32;
            if (i16 != 0) {
            }
            if ((i10 & 1572864) == 0) {
            }
            if (h0VarA0.r((i12 & 599187) != 599186, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        function26 = function2;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        function27 = function22;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        i15 = i11 & 16;
        if (i15 != 0) {
        }
        function28 = function23;
        i16 = i11 & 32;
        if (i16 != 0) {
        }
        if ((i10 & 1572864) == 0) {
        }
        if (h0VarA0.r((i12 & 599187) != 599186, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    private static final Unit j(androidx.compose.ui.semantics.k0 k0Var) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(androidx.compose.ui.g0 g0Var, Function2 function2, Function2 function22, boolean z10, Function2 function23, Function2 function24, Function2 function25, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        i(g0Var, function2, function22, z10, function23, function24, function25, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 15812, key = 953221030, startOffset = 14828)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void l(final float f10, androidx.compose.ui.g0 g0Var, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(953221030);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.R(f10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.M(g0Var) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= h0VarA0.t0(function2) ? 256 : 128;
        }
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
            if (i13 != 0) {
                g0Var = androidx.compose.ui.g0.O;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(953221030, i12, -1, "androidx.compose.material.OffsetToBaselineOrCenter (ListItem.kt:403)");
            }
            boolean z10 = (i12 & 14) == 4;
            Object objR0 = h0VarA0.r0();
            if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new b(f10);
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR0;
            int i14 = (i12 & org.objectweb.asm.w.Y1) | ((i12 >> 6) & 14);
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0Var);
            g.a aVar = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar.b();
            int i15 = ((i14 << 6) & 896) | 6;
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
            Function2 function2A = n.a(aVar, h0VarA0, f1Var, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar.g());
            if (androidx.compose.foundation.r0.a((i15 >> 6) & 14, function2, h0VarA0)) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        final androidx.compose.ui.g0 g0Var2 = g0Var;
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.ic
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return nc.m(f10, g0Var2, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(float f10, androidx.compose.ui.g0 g0Var, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        l(f10, g0Var, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static final Function2<androidx.compose.runtime.h0, Integer, Unit> p(final androidx.compose.ui.text.v4 v4Var, final float f10, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (function2 == null) {
            return null;
        }
        j.a.f37028b.getClass();
        float f11 = j.a.f37031e;
        j.d.f37039b.getClass();
        final androidx.compose.ui.text.style.j jVar = new androidx.compose.ui.text.style.j(f11, j.d.f37044g, defaultConstructorMarker);
        return new androidx.compose.runtime.internal.z(-1000595778, true, new Function2() { // from class: androidx.compose.material.hc
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return nc.q(f10, v4Var, jVar, function2, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 16356, key = -1000595778, startOffset = 16177)
    @androidx.compose.runtime.q
    public static final Unit q(float f10, final androidx.compose.ui.text.v4 v4Var, final androidx.compose.ui.text.style.j jVar, final Function2 function2, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1000595778, i10, -1, "androidx.compose.material.applyTextStyle.<anonymous> (ListItem.kt:438)");
            }
            androidx.compose.runtime.y0.f(c7.c().e(Float.valueOf(f10)), androidx.compose.runtime.internal.a0.e(-925826178, true, new Function2() { // from class: androidx.compose.material.jc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return nc.r(v4Var, jVar, function2, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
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
    @androidx.compose.runtime.internal.k0(endOffset = 16350, key = -925826178, startOffset = 16253)
    @androidx.compose.runtime.q
    public static final Unit r(androidx.compose.ui.text.v4 v4Var, androidx.compose.ui.text.style.j jVar, Function2 function2, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-925826178, i10, -1, "androidx.compose.material.applyTextStyle.<anonymous>.<anonymous> (ListItem.kt:439)");
            }
            hq.l(androidx.compose.ui.text.v4.m(v4Var, 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, jVar, 0, 0, null, 15728639, null), function2, h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }
}