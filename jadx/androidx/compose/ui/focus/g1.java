package androidx.compose.ui.focus;

import androidx.compose.ui.focus.h;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.j;
import androidx.compose.ui.node.k1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: OneDimensionalFocusSearch.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\u001a/\u0010\u0006\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\b\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\n\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\n\u0010\t\u001a7\u0010\f\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\f\u0010\r\u001a7\u0010\u000e\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\r\u001a'\u0010\u000f\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\t\u001a'\u0010\u0010\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\t\u001a\u0013\u0010\u0011\u001a\u00020\u0004*\u00020\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001aG\u0010\u0018\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u0013*\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010\u0015\u001a\u00028\u00002\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00160\u0003H\u0082\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001aG\u0010\u001a\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u0013*\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010\u0015\u001a\u00028\u00002\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00160\u0003H\u0082\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0004\b\u001a\u0010\u0019\"\u001a\u0010 \u001a\u00020\u001b8\u0002X\u0082T¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b\u001e\u0010\u001f\"\u001a\u0010\"\u001a\u00020\u001b8\u0002X\u0082T¢\u0006\f\n\u0004\b\n\u0010\u001d\u0012\u0004\b!\u0010\u001f¨\u0006#"}, d2 = {"Landroidx/compose/ui/focus/z0;", "Landroidx/compose/ui/focus/h;", "direction", "Lkotlin/Function1;", "", "onFound", "j", "(Landroidx/compose/ui/focus/z0;ILkotlin/jvm/functions/Function1;)Z", "e", "(Landroidx/compose/ui/focus/z0;Lkotlin/jvm/functions/Function1;)Z", "b", "focusedItem", "f", "(Landroidx/compose/ui/focus/z0;Landroidx/compose/ui/focus/z0;ILkotlin/jvm/functions/Function1;)Z", "m", "l", "k", "i", "(Landroidx/compose/ui/focus/z0;)Z", "T", "Landroidx/compose/runtime/collection/d;", "item", "", "action", "c", "(Landroidx/compose/runtime/collection/d;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "d", "", "a", "Ljava/lang/String;", "g", "()V", "InvalidFocusDirection", "h", "NoActiveChild", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOneDimensionalFocusSearch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OneDimensionalFocusSearch.kt\nandroidx/compose/ui/focus/OneDimensionalFocusSearchKt\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 5 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 8 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 9 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n*L\n1#1,273:1\n195#1,2:358\n197#1,2:361\n200#1,5:364\n210#1,2:369\n212#1,2:372\n215#1,5:375\n1085#2,2:274\n1107#2:289\n1085#2,2:380\n1107#2:394\n1085#2,2:469\n1107#2:483\n1107#2:612\n1085#2,2:613\n1#3:276\n119#4:277\n119#4:382\n119#4:471\n119#4:560\n321#5,5:278\n159#5:283\n160#5:288\n161#5,3:290\n164#5:294\n165#5,9:296\n573#5:305\n586#5,12:306\n602#5,2:319\n604#5,17:324\n621#5,8:344\n174#5,6:352\n321#5,5:383\n159#5:388\n160#5:393\n161#5,3:395\n164#5:399\n165#5,9:401\n573#5:410\n586#5,12:411\n602#5,2:424\n604#5,17:429\n621#5,8:449\n174#5,6:457\n321#5,5:472\n159#5:477\n160#5:482\n161#5,3:484\n164#5:488\n165#5,9:490\n573#5:499\n586#5,12:500\n602#5,2:513\n604#5,17:518\n621#5,8:538\n174#5,6:546\n315#5:561\n269#5,6:562\n101#5:568\n102#5,8:573\n586#5,6:581\n316#5:587\n594#5:588\n589#5,9:589\n602#5,2:599\n604#5,8:604\n612#5,9:615\n621#5,8:627\n111#5,7:635\n318#5:642\n57#6,4:284\n57#6,4:389\n57#6,4:478\n57#6,4:569\n519#7:293\n44#7:295\n48#7:360\n472#7:363\n48#7:371\n472#7:374\n519#7:398\n44#7:400\n195#7,6:463\n519#7:487\n44#7:489\n448#7,8:552\n48#7:643\n472#7:644\n472#7:645\n48#7:646\n472#7:647\n472#7:648\n247#8:318\n247#8:423\n247#8:512\n247#8:598\n240#9,3:321\n243#9,3:341\n240#9,3:426\n243#9,3:446\n240#9,3:515\n243#9,3:535\n240#9,3:601\n243#9,3:624\n*S KotlinDebug\n*F\n+ 1 OneDimensionalFocusSearch.kt\nandroidx/compose/ui/focus/OneDimensionalFocusSearchKt\n*L\n146#1:358,2\n146#1:361,2\n146#1:364,5\n150#1:369,2\n150#1:372,2\n150#1:375,5\n142#1:274,2\n142#1:289\n170#1:380,2\n170#1:394\n179#1:469,2\n179#1:483\n189#1:612\n189#1:613,2\n142#1:277\n170#1:382\n179#1:471\n189#1:560\n142#1:278,5\n142#1:283\n142#1:288\n142#1:290,3\n142#1:294\n142#1:296,9\n142#1:305\n142#1:306,12\n142#1:319,2\n142#1:324,17\n142#1:344,8\n142#1:352,6\n170#1:383,5\n170#1:388\n170#1:393\n170#1:395,3\n170#1:399\n170#1:401,9\n170#1:410\n170#1:411,12\n170#1:424,2\n170#1:429,17\n170#1:449,8\n170#1:457,6\n179#1:472,5\n179#1:477\n179#1:482\n179#1:484,3\n179#1:488\n179#1:490,9\n179#1:499\n179#1:500,12\n179#1:513,2\n179#1:518,17\n179#1:538,8\n179#1:546,6\n189#1:561\n189#1:562,6\n189#1:568\n189#1:573,8\n189#1:581,6\n189#1:587\n189#1:588\n189#1:589,9\n189#1:599,2\n189#1:604,8\n189#1:615,9\n189#1:627,8\n189#1:635,7\n189#1:642\n142#1:284,4\n170#1:389,4\n179#1:478,4\n189#1:569,4\n142#1:293\n142#1:295\n146#1:360\n146#1:363\n150#1:371\n150#1:374\n170#1:398\n170#1:400\n172#1:463,6\n179#1:487\n179#1:489\n181#1:552,8\n196#1:643\n198#1:644\n200#1:645\n211#1:646\n213#1:647\n215#1:648\n142#1:318\n170#1:423\n179#1:512\n189#1:598\n142#1:321,3\n142#1:341,3\n170#1:426,3\n170#1:446,3\n179#1:515,3\n179#1:535,3\n189#1:601,3\n189#1:624,3\n*E\n"})
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final String f32068a = "This function should only be used for 1-D focus search";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final String f32069b = "ActiveParent must have a focusedChild";

    /* JADX INFO: compiled from: OneDimensionalFocusSearch.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32070a;

        static {
            int[] iArr = new int[w0.values().length];
            try {
                iArr[w0.ActiveParent.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[w0.Active.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[w0.Captured.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[w0.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f32070a = iArr;
        }
    }

    /* JADX INFO: compiled from: OneDimensionalFocusSearch.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/j$a;", "", "d", "(Landroidx/compose/ui/layout/j$a;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function1<j.a, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z0 f32071b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z0 f32072c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z0 f32073d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f32074e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function1<z0, Boolean> f32075f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(z0 z0Var, z0 z0Var2, z0 z0Var3, int i10, Function1<? super z0, Boolean> function1) {
            super(1);
            this.f32071b = z0Var;
            this.f32072c = z0Var2;
            this.f32073d = z0Var3;
            this.f32074e = i10;
            this.f32075f = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(j.a aVar) {
            if (this.f32071b != androidx.compose.ui.node.k.A(this.f32072c).Y().m()) {
                return Boolean.TRUE;
            }
            boolean zM = g1.m(this.f32072c, this.f32073d, this.f32074e, this.f32075f);
            Boolean boolValueOf = Boolean.valueOf(zM);
            if (zM || !aVar.a()) {
                return boolValueOf;
            }
            return null;
        }
    }

    private static final boolean b(z0 z0Var, Function1<? super z0, Boolean> function1) {
        w0 w0VarK6 = z0Var.K6();
        int[] iArr = a.f32070a;
        int i10 = iArr[w0VarK6.ordinal()];
        if (i10 != 1) {
            if (i10 == 2 || i10 == 3) {
                return k(z0Var, function1);
            }
            if (i10 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            if (!k(z0Var, function1)) {
                if (!(((e0) z0Var.qc()).Z() ? function1.invoke(z0Var).booleanValue() : false)) {
                    return false;
                }
            }
            return true;
        }
        z0 z0VarF = c1.f(z0Var);
        if (z0VarF == null) {
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        int i11 = iArr[z0VarF.K6().ordinal()];
        if (i11 != 1) {
            if (i11 == 2 || i11 == 3) {
                h.f32076b.getClass();
                return f(z0Var, z0VarF, h.f32078d, function1);
            }
            if (i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        if (!b(z0VarF, function1)) {
            h.f32076b.getClass();
            if (!f(z0Var, z0VarF, h.f32078d, function1) && (!((e0) z0VarF.qc()).Z() || !function1.invoke(z0VarF).booleanValue())) {
                return false;
            }
        }
        return true;
    }

    private static final <T> void c(androidx.compose.runtime.collection.d<T> dVar, T t10, Function1<? super T, Unit> function1) {
        boolean z10 = false;
        IntRange intRangeW1 = RangesKt.W1(0, dVar.J());
        int iJ = intRangeW1.j();
        int iL = intRangeW1.l();
        if (iJ > iL) {
            return;
        }
        while (true) {
            if (z10) {
                function1.invoke(dVar.f29587a[iJ]);
            }
            if (Intrinsics.g(dVar.f29587a[iJ], t10)) {
                z10 = true;
            }
            if (iJ == iL) {
                return;
            } else {
                iJ++;
            }
        }
    }

    private static final <T> void d(androidx.compose.runtime.collection.d<T> dVar, T t10, Function1<? super T, Unit> function1) {
        boolean z10 = false;
        IntRange intRangeW1 = RangesKt.W1(0, dVar.J());
        int iJ = intRangeW1.j();
        int iL = intRangeW1.l();
        if (iJ > iL) {
            return;
        }
        while (true) {
            if (z10) {
                function1.invoke(dVar.f29587a[iL]);
            }
            if (Intrinsics.g(dVar.f29587a[iL], t10)) {
                z10 = true;
            }
            if (iL == iJ) {
                return;
            } else {
                iL--;
            }
        }
    }

    private static final boolean e(z0 z0Var, Function1<? super z0, Boolean> function1) {
        int i10 = a.f32070a[z0Var.K6().ordinal()];
        if (i10 != 1) {
            if (i10 == 2 || i10 == 3) {
                return l(z0Var, function1);
            }
            if (i10 == 4) {
                return ((e0) z0Var.qc()).Z() ? function1.invoke(z0Var).booleanValue() : l(z0Var, function1);
            }
            throw new NoWhenBranchMatchedException();
        }
        z0 z0VarF = c1.f(z0Var);
        if (z0VarF == null) {
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        if (!e(z0VarF, function1)) {
            h.f32076b.getClass();
            if (!f(z0Var, z0VarF, h.f32077c, function1)) {
                return false;
            }
        }
        return true;
    }

    private static final boolean f(z0 z0Var, z0 z0Var2, int i10, Function1<? super z0, Boolean> function1) {
        if (m(z0Var, z0Var2, i10, function1)) {
            return true;
        }
        Boolean bool = (Boolean) androidx.compose.ui.focus.b.a(z0Var, i10, new b(androidx.compose.ui.node.k.A(z0Var).Y().m(), z0Var, z0Var2, i10, function1));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    private static /* synthetic */ void g() {
    }

    private static /* synthetic */ void h() {
    }

    private static final boolean i(z0 z0Var) {
        g0.d dVar;
        k1 k1VarD0;
        if (!z0Var.z().Lb()) {
            u0.a.i("visitAncestors called on an unattached node");
        }
        g0.d dVarHb = z0Var.z().Hb();
        androidx.compose.ui.node.l0 l0VarZ = androidx.compose.ui.node.k.z(z0Var);
        loop0: while (true) {
            dVar = null;
            if (l0VarZ == null) {
                break;
            }
            if ((androidx.compose.ui.focus.a.a(l0VarZ) & 1024) != 0) {
                while (dVarHb != null) {
                    if ((dVarHb.Eb() & 1024) != 0) {
                        g0.d dVarS = dVarHb;
                        androidx.compose.runtime.collection.d dVar2 = null;
                        while (dVarS != null) {
                            if (dVarS instanceof z0) {
                                dVar = dVarS;
                                break loop0;
                            }
                            if ((dVarS.Eb() & 1024) != 0 && (dVarS instanceof androidx.compose.ui.node.m)) {
                                int i10 = 0;
                                for (g0.d dVarJc = ((androidx.compose.ui.node.m) dVarS).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                                    if ((dVarJc.Eb() & 1024) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            dVarS = dVarJc;
                                        } else {
                                            if (dVar2 == null) {
                                                dVar2 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                            }
                                            if (dVarS != null) {
                                                dVar2.add(dVarS);
                                                dVarS = null;
                                            }
                                            dVar2.add(dVarJc);
                                        }
                                    }
                                }
                                if (i10 == 1) {
                                }
                            }
                            dVarS = androidx.compose.ui.node.k.s(dVar2);
                        }
                    }
                    dVarHb = dVarHb.Hb();
                }
            }
            l0VarZ = l0VarZ.L0();
            dVarHb = (l0VarZ == null || (k1VarD0 = l0VarZ.D0()) == null) ? null : k1VarD0.q();
        }
        return dVar == null;
    }

    public static final boolean j(@qd.l z0 z0Var, int i10, @qd.l Function1<? super z0, Boolean> function1) {
        h.a aVar = h.f32076b;
        aVar.getClass();
        if (i10 == h.f32077c) {
            return e(z0Var, function1);
        }
        aVar.getClass();
        if (i10 == h.f32078d) {
            return b(z0Var, function1);
        }
        throw new IllegalStateException("This function should only be used for 1-D focus search");
    }

    private static final boolean k(z0 z0Var, Function1<? super z0, Boolean> function1) {
        androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new z0[16], 0);
        if (!z0Var.z().Lb()) {
            u0.a.i("visitChildren called on an unattached node");
        }
        androidx.compose.runtime.collection.d dVar2 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
        g0.d dVarZb = z0Var.z().zb();
        if (dVarZb == null) {
            androidx.compose.ui.node.k.c(dVar2, z0Var.z(), false);
        } else {
            dVar2.add(dVarZb);
        }
        while (dVar2.J() != 0) {
            g0.d dVarS = (g0.d) androidx.compose.foundation.gestures.i0.a(dVar2, 1);
            if ((dVarS.yb() & 1024) == 0) {
                androidx.compose.ui.node.k.c(dVar2, dVarS, false);
            } else {
                while (true) {
                    if (dVarS == null) {
                        break;
                    }
                    if ((dVarS.Eb() & 1024) != 0) {
                        androidx.compose.runtime.collection.d dVar3 = null;
                        while (dVarS != null) {
                            if (dVarS instanceof z0) {
                                dVar.add((z0) dVarS);
                            } else if ((dVarS.Eb() & 1024) != 0 && (dVarS instanceof androidx.compose.ui.node.m)) {
                                int i10 = 0;
                                for (g0.d dVarJc = ((androidx.compose.ui.node.m) dVarS).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                                    if ((dVarJc.Eb() & 1024) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            dVarS = dVarJc;
                                        } else {
                                            if (dVar3 == null) {
                                                dVar3 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                            }
                                            if (dVarS != null) {
                                                dVar3.add(dVarS);
                                                dVarS = null;
                                            }
                                            dVar3.add(dVarJc);
                                        }
                                    }
                                }
                                if (i10 == 1) {
                                }
                            }
                            dVarS = androidx.compose.ui.node.k.s(dVar3);
                        }
                    } else {
                        dVarS = dVarS.zb();
                    }
                }
            }
        }
        dVar.m0(e1.f32062a);
        int iJ = dVar.J() - 1;
        Object[] objArr = dVar.f29587a;
        if (iJ < objArr.length) {
            while (iJ >= 0) {
                z0 z0Var2 = (z0) objArr[iJ];
                if (c1.g(z0Var2) && b(z0Var2, function1)) {
                    return true;
                }
                iJ--;
            }
        }
        return false;
    }

    private static final boolean l(z0 z0Var, Function1<? super z0, Boolean> function1) {
        androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new z0[16], 0);
        if (!z0Var.z().Lb()) {
            u0.a.i("visitChildren called on an unattached node");
        }
        androidx.compose.runtime.collection.d dVar2 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
        g0.d dVarZb = z0Var.z().zb();
        if (dVarZb == null) {
            androidx.compose.ui.node.k.c(dVar2, z0Var.z(), false);
        } else {
            dVar2.add(dVarZb);
        }
        while (dVar2.J() != 0) {
            g0.d dVarS = (g0.d) androidx.compose.foundation.gestures.i0.a(dVar2, 1);
            if ((dVarS.yb() & 1024) == 0) {
                androidx.compose.ui.node.k.c(dVar2, dVarS, false);
            } else {
                while (true) {
                    if (dVarS == null) {
                        break;
                    }
                    if ((dVarS.Eb() & 1024) != 0) {
                        androidx.compose.runtime.collection.d dVar3 = null;
                        while (dVarS != null) {
                            if (dVarS instanceof z0) {
                                dVar.add((z0) dVarS);
                            } else if ((dVarS.Eb() & 1024) != 0 && (dVarS instanceof androidx.compose.ui.node.m)) {
                                int i10 = 0;
                                for (g0.d dVarJc = ((androidx.compose.ui.node.m) dVarS).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                                    if ((dVarJc.Eb() & 1024) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            dVarS = dVarJc;
                                        } else {
                                            if (dVar3 == null) {
                                                dVar3 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                            }
                                            if (dVarS != null) {
                                                dVar3.add(dVarS);
                                                dVarS = null;
                                            }
                                            dVar3.add(dVarJc);
                                        }
                                    }
                                }
                                if (i10 == 1) {
                                }
                            }
                            dVarS = androidx.compose.ui.node.k.s(dVar3);
                        }
                    } else {
                        dVarS = dVarS.zb();
                    }
                }
            }
        }
        dVar.m0(e1.f32062a);
        Object[] objArr = dVar.f29587a;
        int iJ = dVar.J();
        for (int i11 = 0; i11 < iJ; i11++) {
            z0 z0Var2 = (z0) objArr[i11];
            if (c1.g(z0Var2) && e(z0Var2, function1)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x012b, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean m(z0 z0Var, z0 z0Var2, int i10, Function1<? super z0, Boolean> function1) {
        if (z0Var.K6() != w0.ActiveParent) {
            throw new IllegalStateException("This function should only be used within a parent that has focus.");
        }
        androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new z0[16], 0);
        if (!z0Var.z().Lb()) {
            u0.a.i("visitChildren called on an unattached node");
        }
        androidx.compose.runtime.collection.d dVar2 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
        g0.d dVarZb = z0Var.z().zb();
        if (dVarZb == null) {
            androidx.compose.ui.node.k.c(dVar2, z0Var.z(), false);
        } else {
            dVar2.add(dVarZb);
        }
        while (dVar2.J() != 0) {
            g0.d dVarS = (g0.d) androidx.compose.foundation.gestures.i0.a(dVar2, 1);
            if ((dVarS.yb() & 1024) == 0) {
                androidx.compose.ui.node.k.c(dVar2, dVarS, false);
            } else {
                while (true) {
                    if (dVarS == null) {
                        break;
                    }
                    if ((dVarS.Eb() & 1024) != 0) {
                        androidx.compose.runtime.collection.d dVar3 = null;
                        while (dVarS != null) {
                            if (dVarS instanceof z0) {
                                dVar.add((z0) dVarS);
                            } else if ((dVarS.Eb() & 1024) != 0 && (dVarS instanceof androidx.compose.ui.node.m)) {
                                int i11 = 0;
                                for (g0.d dVarJc = ((androidx.compose.ui.node.m) dVarS).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                                    if ((dVarJc.Eb() & 1024) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            dVarS = dVarJc;
                                        } else {
                                            if (dVar3 == null) {
                                                dVar3 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                            }
                                            if (dVarS != null) {
                                                dVar3.add(dVarS);
                                                dVarS = null;
                                            }
                                            dVar3.add(dVarJc);
                                        }
                                    }
                                }
                                if (i11 == 1) {
                                }
                            }
                            dVarS = androidx.compose.ui.node.k.s(dVar3);
                        }
                    } else {
                        dVarS = dVarS.zb();
                    }
                }
            }
        }
        dVar.m0(e1.f32062a);
        h.f32076b.getClass();
        if (i10 == h.f32077c) {
            IntRange intRangeW1 = RangesKt.W1(0, dVar.J());
            int iJ = intRangeW1.j();
            int iL = intRangeW1.l();
            if (iJ <= iL) {
                boolean z10 = false;
                while (true) {
                    if (z10) {
                        z0 z0Var3 = (z0) dVar.f29587a[iJ];
                        if (c1.g(z0Var3) && e(z0Var3, function1)) {
                            break;
                        }
                    }
                    if (Intrinsics.g(dVar.f29587a[iJ], z0Var2)) {
                        z10 = true;
                    }
                    if (iJ == iL) {
                        break;
                    }
                    iJ++;
                }
            }
            h.f32076b.getClass();
            if (i10 == h.f32077c || !((e0) z0Var.qc()).Z() || i(z0Var)) {
                return false;
            }
            return function1.invoke(z0Var).booleanValue();
        }
        if (i10 != h.f32078d) {
            throw new IllegalStateException("This function should only be used for 1-D focus search");
        }
        IntRange intRangeW12 = RangesKt.W1(0, dVar.J());
        int iJ2 = intRangeW12.j();
        int iL2 = intRangeW12.l();
        if (iJ2 <= iL2) {
            boolean z11 = false;
            while (true) {
                if (z11) {
                    z0 z0Var4 = (z0) dVar.f29587a[iL2];
                    if (c1.g(z0Var4) && b(z0Var4, function1)) {
                        break;
                    }
                }
                if (Intrinsics.g(dVar.f29587a[iL2], z0Var2)) {
                    z11 = true;
                }
                if (iL2 == iJ2) {
                    break;
                }
                iL2--;
            }
        }
        h.f32076b.getClass();
        if (i10 == h.f32077c) {
            return function1.invoke(z0Var).booleanValue();
        }
        return false;
    }
}