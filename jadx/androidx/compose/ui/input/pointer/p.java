package androidx.compose.ui.input.pointer;

import androidx.collection.i1;
import androidx.collection.n2;
import androidx.compose.ui.g0;
import androidx.compose.ui.input.pointer.w;
import androidx.compose.ui.node.f2;
import androidx.compose.ui.node.m1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: HitPathTracker.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\u0011\u001a\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000fH\u0082\b¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00000\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J5\u0010!\u001a\u00020\t2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b#\u0010$J5\u0010%\u001a\u00020\t2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\b%\u0010\"J\u000f\u0010&\u001a\u00020\fH\u0016¢\u0006\u0004\b&\u0010\u000eJ\r\u0010'\u001a\u00020\f¢\u0006\u0004\b'\u0010\u000eJ\u0017\u0010(\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010-\u001a\u0004\b.\u0010/R\u0017\u00104\u001a\u0002008\u0006¢\u0006\f\n\u0004\b#\u00101\u001a\u0004\b2\u00103R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u00105R\u0018\u00109\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010;\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010:R\u0016\u0010>\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010?\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010=R\u0016\u0010@\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010=¨\u0006A"}, d2 = {"Landroidx/compose/ui/input/pointer/p;", "Landroidx/compose/ui/input/pointer/q;", "Landroidx/compose/ui/g0$d;", "modifierNode", "<init>", "(Landroidx/compose/ui/g0$d;)V", "Landroidx/compose/ui/input/pointer/s;", "oldEvent", "newEvent", "", "n", "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/s;)Z", "", "j", "()V", "Lkotlin/Function0;", "block", "k", "(Lkotlin/jvm/functions/Function0;)Z", "", "pointerIdValue", "Landroidx/collection/n2;", "hitNodes", "h", "(JLandroidx/collection/n2;)V", "Landroidx/collection/i1;", "Landroidx/compose/ui/input/pointer/f0;", "changes", "Landroidx/compose/ui/layout/j0;", "parentCoordinates", "Landroidx/compose/ui/input/pointer/h;", "internalPointerEvent", "isInBounds", "f", "(Landroidx/collection/i1;Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/input/pointer/h;Z)Z", "e", "(Landroidx/compose/ui/input/pointer/h;)Z", "a", "d", "o", "b", "(Landroidx/compose/ui/input/pointer/h;)V", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/g0$d;", "l", "()Landroidx/compose/ui/g0$d;", "Lt0/f;", "Lt0/f;", "m", "()Lt0/f;", "pointerIds", "Landroidx/collection/i1;", "relevantChanges", "g", "Landroidx/compose/ui/layout/j0;", "coordinates", "Landroidx/compose/ui/input/pointer/s;", "pointerEvent", "i", "Z", "wasIn", "isIn", "hasExited", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nHitPathTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HitPathTracker.kt\nandroidx/compose/ui/input/pointer/Node\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 3 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 4 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 5 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 6 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 9 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 10 PointerIdArray.kt\nandroidx/compose/ui/input/pointer/util/PointerIdArray\n*L\n1#1,708:1\n646#1,12:717\n660#1:839\n646#1,12:840\n660#1:911\n424#2,8:709\n424#2,8:780\n424#2,8:903\n424#2,8:979\n95#3:729\n95#3:788\n95#3:852\n95#3:912\n95#3:987\n573#4:730\n586#4,12:731\n602#4,2:744\n604#4,8:749\n612#4,9:760\n621#4,8:772\n573#4:789\n586#4,12:790\n602#4,2:803\n604#4,8:808\n612#4,9:819\n621#4,8:831\n573#4:853\n586#4,12:854\n602#4,2:867\n604#4,8:872\n612#4,9:883\n621#4,8:895\n573#4:913\n586#4,12:914\n602#4,2:927\n604#4,8:932\n612#4,9:943\n621#4,8:955\n573#4:988\n586#4,12:989\n602#4,2:1002\n604#4,8:1007\n612#4,9:1018\n621#4,8:1030\n247#5:743\n247#5:802\n247#5:866\n247#5:926\n247#5:1001\n240#6,3:746\n243#6,3:769\n240#6,3:805\n243#6,3:828\n240#6,3:869\n243#6,3:892\n240#6,3:929\n243#6,3:952\n240#6,3:1004\n243#6,3:1027\n1107#7:757\n1085#7,2:758\n1107#7:816\n1085#7,2:817\n1107#7:880\n1085#7,2:881\n1107#7:940\n1085#7,2:941\n1107#7:1015\n1085#7,2:1016\n111#8,2:963\n111#8,2:968\n35#9,3:965\n39#9:970\n118#9:972\n35#9,5:973\n119#9:978\n35#9,3:1038\n39#9:1042\n40#10:971\n67#10:1041\n*S KotlinDebug\n*F\n+ 1 HitPathTracker.kt\nandroidx/compose/ui/input/pointer/Node\n*L\n420#1:717,12\n420#1:839\n459#1:840,12\n459#1:911\n405#1:709,8\n431#1:780,8\n469#1:903,8\n670#1:979,8\n425#1:729\n445#1:788\n463#1:852\n497#1:912\n671#1:987\n425#1:730\n425#1:731,12\n425#1:744,2\n425#1:749,8\n425#1:760,9\n425#1:772,8\n445#1:789\n445#1:790,12\n445#1:803,2\n445#1:808,8\n445#1:819,9\n445#1:831,8\n463#1:853\n463#1:854,12\n463#1:867,2\n463#1:872,8\n463#1:883,9\n463#1:895,8\n497#1:913\n497#1:914,12\n497#1:927,2\n497#1:932,8\n497#1:943,9\n497#1:955,8\n671#1:988\n671#1:989,12\n671#1:1002,2\n671#1:1007,8\n671#1:1018,9\n671#1:1030,8\n425#1:743\n445#1:802\n463#1:866\n497#1:926\n671#1:1001\n425#1:746,3\n425#1:769,3\n445#1:805,3\n445#1:828,3\n463#1:869,3\n463#1:892,3\n497#1:929,3\n497#1:952,3\n671#1:1004,3\n671#1:1027,3\n425#1:757\n425#1:758,2\n445#1:816\n445#1:817,2\n463#1:880\n463#1:881,2\n497#1:940\n497#1:941,2\n671#1:1015\n671#1:1016,2\n514#1:963,2\n524#1:968,2\n519#1:965,3\n519#1:970\n576#1:972\n576#1:973,5\n576#1:978\n685#1:1038,3\n685#1:1042\n562#1:971\n696#1:1041\n*E\n"})
public final class p extends q {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f33922l = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final g0.d f33923d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.layout.j0 f33926g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private s f33927h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f33928i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final t0.f f33924e = new t0.f();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final i1<f0> f33925f = new i1<>(2);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f33929j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f33930k = true;

    public p(@qd.l g0.d dVar) {
        this.f33923d = dVar;
    }

    private final void j() {
        this.f33925f.b();
        this.f33926g = null;
    }

    private final boolean k(Function0<Unit> function0) {
        androidx.compose.ui.node.l0 l0VarC5;
        if (!this.f33925f.k() && this.f33923d.Lb()) {
            m1 m1VarAb = this.f33923d.Ab();
            if ((m1VarAb == null || (l0VarC5 = m1VarAb.C5()) == null) ? false : l0VarC5.b0()) {
                function0.invoke();
                return true;
            }
        }
        return false;
    }

    private final boolean n(s sVar, s sVar2) {
        if (sVar == null || sVar.e().size() != sVar2.e().size()) {
            return true;
        }
        int size = sVar2.e().size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!o0.g.l(sVar.e().get(i10).x(), sVar2.e().get(i10).x())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02c9  */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r5v2, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r5v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [androidx.compose.runtime.collection.d] */
    @Override // androidx.compose.ui.input.pointer.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean a(@qd.l i1<f0> i1Var, @qd.l androidx.compose.ui.layout.j0 j0Var, @qd.l h hVar, boolean z10) {
        f0 f0Var;
        boolean z11;
        boolean z12;
        int i10;
        boolean z13;
        int i11;
        boolean z14;
        int i12;
        int i13;
        boolean zA = super.a(i1Var, j0Var, hVar, z10);
        boolean z15 = true;
        if (!this.f33923d.Lb()) {
            return true;
        }
        ?? S = this.f33923d;
        ?? dVar = 0;
        while (S != 0) {
            if (S instanceof f2) {
                this.f33926g = androidx.compose.ui.node.k.u((f2) S, 16);
            } else if ((S.Eb() & 16) != 0 && (S instanceof androidx.compose.ui.node.m)) {
                g0.d dVarJc = ((androidx.compose.ui.node.m) S).jc();
                int i14 = 0;
                S = S;
                dVar = dVar;
                while (dVarJc != null) {
                    if ((dVarJc.Eb() & 16) != 0) {
                        i14++;
                        dVar = dVar;
                        if (i14 == 1) {
                            S = dVarJc;
                        } else {
                            if (dVar == 0) {
                                dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                            }
                            if (S != 0) {
                                dVar.add(S);
                                S = 0;
                            }
                            dVar.add(dVarJc);
                        }
                    }
                    dVarJc = dVarJc.zb();
                    S = S;
                    dVar = dVar;
                }
                if (i14 == 1) {
                }
            }
            S = androidx.compose.ui.node.k.s(dVar);
        }
        if (this.f33926g == null) {
            return true;
        }
        int iV = i1Var.v();
        int i15 = 0;
        while (i15 < iV) {
            long jL = i1Var.l(i15);
            f0 f0Var2 = (f0) i1Var.w(i15);
            if (this.f33924e.d(jL)) {
                long jB = f0Var2.B();
                boolean z16 = z15;
                long jX = f0Var2.x();
                if ((((jB & 9223372034707292159L) + o0.d.f114484i) & (-9223372034707292160L)) == 0 && (((jX & 9223372034707292159L) + o0.d.f114484i) & (-9223372034707292160L)) == 0) {
                    z14 = z16;
                    ArrayList arrayList = new ArrayList(f0Var2.t().size());
                    List<e> listT = f0Var2.t();
                    z13 = zA;
                    int size = listT.size();
                    i11 = iV;
                    int i16 = 0;
                    while (i16 < size) {
                        e eVar = listT.get(i16);
                        int i17 = size;
                        int i18 = i16;
                        long jC = eVar.c();
                        if ((((jC & 9223372034707292159L) + o0.d.f114484i) & (-9223372034707292160L)) == 0) {
                            long jE = eVar.e();
                            i13 = i15;
                            androidx.compose.ui.layout.j0 j0Var2 = this.f33926g;
                            Intrinsics.m(j0Var2);
                            arrayList.add(new e(jE, j0Var2.w0(j0Var, jC), eVar.d(), eVar.b(), eVar.a(), (DefaultConstructorMarker) null));
                        } else {
                            i13 = i15;
                        }
                        i16 = i18 + 1;
                        size = i17;
                        i15 = i13;
                    }
                    i12 = i15;
                    i1<f0> i1Var2 = this.f33925f;
                    androidx.compose.ui.layout.j0 j0Var3 = this.f33926g;
                    Intrinsics.m(j0Var3);
                    long jW0 = j0Var3.w0(j0Var, jB);
                    androidx.compose.ui.layout.j0 j0Var4 = this.f33926g;
                    Intrinsics.m(j0Var4);
                    i1Var2.m(jL, f0.i(f0Var2, 0L, 0L, j0Var4.w0(j0Var, jX), false, 0L, jW0, false, 0, arrayList, 0L, 731, null));
                } else {
                    z13 = zA;
                    i11 = iV;
                    i12 = i15;
                    z14 = z16;
                }
            } else {
                z13 = zA;
                i11 = iV;
                z14 = z15;
                i12 = i15;
            }
            i15 = i12 + 1;
            z15 = z14;
            zA = z13;
            iV = i11;
        }
        boolean z17 = zA;
        boolean z18 = z15;
        if (this.f33925f.k()) {
            this.f33924e.c();
            g().clear();
            return z18;
        }
        int iH = this.f33924e.h();
        while (true) {
            iH--;
            if (-1 >= iH) {
                break;
            }
            if (!i1Var.d(this.f33924e.f(iH))) {
                this.f33924e.l(iH);
            }
        }
        ArrayList arrayList2 = new ArrayList(this.f33925f.v());
        int iV2 = this.f33925f.v();
        for (int i19 = 0; i19 < iV2; i19++) {
            arrayList2.add(this.f33925f.w(i19));
        }
        s sVar = new s(arrayList2, hVar);
        List<f0> listE = sVar.e();
        int size2 = listE.size();
        int i20 = 0;
        while (true) {
            if (i20 >= size2) {
                f0Var = null;
                break;
            }
            f0 f0Var3 = listE.get(i20);
            if (hVar.a(f0Var3.u())) {
                f0Var = f0Var3;
                break;
            }
            i20++;
        }
        f0 f0Var4 = f0Var;
        if (f0Var4 != null) {
            if (z10) {
                z11 = false;
                if (!this.f33929j && (f0Var4.z() || f0Var4.C())) {
                    Intrinsics.m(this.f33926g);
                    this.f33929j = !t.i(f0Var4, r3.b());
                }
            } else {
                z11 = false;
                this.f33929j = false;
            }
            if (this.f33929j != this.f33928i) {
                int iJ = sVar.j();
                w.a aVar = w.f33972b;
                aVar.getClass();
                if (iJ != w.f33976f) {
                    int iJ2 = sVar.j();
                    aVar.getClass();
                    if (iJ2 != w.f33977g) {
                        int iJ3 = sVar.j();
                        aVar.getClass();
                        if (iJ3 != w.f33978h) {
                            int iJ4 = sVar.j();
                            w.a aVar2 = w.f33972b;
                            aVar2.getClass();
                            if (iJ4 == w.f33977g && this.f33928i && !this.f33930k) {
                                aVar2.getClass();
                                sVar.k(w.f33976f);
                            } else {
                                int iJ5 = sVar.j();
                                aVar2.getClass();
                                if (iJ5 == w.f33978h && this.f33929j && f0Var4.z()) {
                                    aVar2.getClass();
                                    sVar.k(w.f33976f);
                                }
                            }
                        }
                    }
                }
                if (this.f33929j) {
                    aVar.getClass();
                    i10 = w.f33977g;
                } else {
                    aVar.getClass();
                    i10 = w.f33978h;
                }
                sVar.k(i10);
            }
        } else {
            z11 = false;
        }
        if (!z17) {
            int iJ6 = sVar.j();
            w.f33972b.getClass();
            z12 = (iJ6 != w.f33976f || n(this.f33927h, sVar)) ? z18 : z11;
        }
        this.f33927h = sVar;
        return z12;
    }

    @Override // androidx.compose.ui.input.pointer.q
    public void b(@qd.l h hVar) {
        super.b(hVar);
        s sVar = this.f33927h;
        if (sVar == null) {
            return;
        }
        this.f33928i = this.f33929j;
        List<f0> listE = sVar.e();
        int size = listE.size();
        for (int i10 = 0; i10 < size; i10++) {
            f0 f0Var = listE.get(i10);
            boolean z10 = f0Var.z();
            boolean zA = hVar.a(f0Var.u());
            boolean z11 = this.f33929j;
            if ((!z10 && !zA) || (!z10 && !z11)) {
                this.f33924e.j(f0Var.u());
            }
        }
        this.f33929j = false;
        int iJ = sVar.j();
        w.f33972b.getClass();
        this.f33930k = iJ == w.f33978h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r4v4 */
    @Override // androidx.compose.ui.input.pointer.q
    public void d() {
        androidx.compose.runtime.collection.d<p> dVarG = g();
        Object[] objArr = dVarG.f29587a;
        int iJ = dVarG.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            ((p) objArr[i10]).d();
        }
        ?? S = this.f33923d;
        ?? dVar = 0;
        while (S != 0) {
            if (S instanceof f2) {
                ((f2) S).s4();
            } else if ((S.Eb() & 16) != 0 && (S instanceof androidx.compose.ui.node.m)) {
                g0.d dVarJc = ((androidx.compose.ui.node.m) S).jc();
                int i11 = 0;
                S = S;
                dVar = dVar;
                while (dVarJc != null) {
                    if ((dVarJc.Eb() & 16) != 0) {
                        i11++;
                        dVar = dVar;
                        if (i11 == 1) {
                            S = dVarJc;
                        } else {
                            if (dVar == 0) {
                                dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                            }
                            if (S != 0) {
                                dVar.add(S);
                                S = 0;
                            }
                            dVar.add(dVarJc);
                        }
                    }
                    dVarJc = dVarJc.zb();
                    S = S;
                    dVar = dVar;
                }
                if (i11 == 1) {
                }
            }
            S = androidx.compose.ui.node.k.s(dVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.ui.input.pointer.q
    public boolean e(@qd.l h hVar) {
        Object[] objArr;
        androidx.compose.ui.node.l0 l0VarC5;
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!this.f33925f.k() && this.f33923d.Lb()) {
            m1 m1VarAb = this.f33923d.Ab();
            if ((m1VarAb == null || (l0VarC5 = m1VarAb.C5()) == null) ? false : l0VarC5.b0()) {
                s sVar = this.f33927h;
                Intrinsics.m(sVar);
                androidx.compose.ui.layout.j0 j0Var = this.f33926g;
                Intrinsics.m(j0Var);
                long jB = j0Var.b();
                g0.d dVarS = this.f33923d;
                androidx.compose.runtime.collection.d dVar = null;
                while (dVarS != null) {
                    if (dVarS instanceof f2) {
                        ((f2) dVarS).f7(sVar, u.Final, jB);
                        objArr = false;
                    } else {
                        objArr = true;
                    }
                    if (objArr != false) {
                        if (((dVarS.Eb() & 16) != 0) != false && (dVarS instanceof androidx.compose.ui.node.m)) {
                            int i10 = 0;
                            for (g0.d dVarJc = ((androidx.compose.ui.node.m) dVarS).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                                if (((dVarJc.Eb() & 16) != 0) != false) {
                                    i10++;
                                    if (i10 == 1) {
                                        dVarS = dVarJc;
                                    } else {
                                        if (dVar == null) {
                                            dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                        }
                                        if (dVarS != null) {
                                            dVar.add(dVarS);
                                            dVarS = null;
                                        }
                                        dVar.add(dVarJc);
                                    }
                                }
                            }
                            if (i10 == 1) {
                            }
                        }
                    }
                    dVarS = androidx.compose.ui.node.k.s(dVar);
                }
                if (this.f33923d.Lb()) {
                    androidx.compose.runtime.collection.d<p> dVarG = g();
                    Object[] objArr2 = dVarG.f29587a;
                    int iJ = dVarG.J();
                    for (int i11 = 0; i11 < iJ; i11++) {
                        ((p) objArr2[i11]).e(hVar);
                    }
                }
                z10 = true;
            }
        }
        b(hVar);
        j();
        return z10;
    }

    @Override // androidx.compose.ui.input.pointer.q
    public boolean f(@qd.l i1<f0> i1Var, @qd.l androidx.compose.ui.layout.j0 j0Var, @qd.l h hVar, boolean z10) {
        boolean z11;
        boolean z12;
        androidx.compose.ui.node.l0 l0VarC5;
        if (!this.f33925f.k() && this.f33923d.Lb()) {
            m1 m1VarAb = this.f33923d.Ab();
            if ((m1VarAb == null || (l0VarC5 = m1VarAb.C5()) == null) ? false : l0VarC5.b0()) {
                s sVar = this.f33927h;
                Intrinsics.m(sVar);
                androidx.compose.ui.layout.j0 j0Var2 = this.f33926g;
                Intrinsics.m(j0Var2);
                long jB = j0Var2.b();
                g0.d dVarS = this.f33923d;
                androidx.compose.runtime.collection.d dVar = null;
                while (dVarS != null) {
                    if (dVarS instanceof f2) {
                        ((f2) dVarS).f7(sVar, u.Initial, jB);
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                    if (z12) {
                        if (((dVarS.Eb() & 16) != 0) && (dVarS instanceof androidx.compose.ui.node.m)) {
                            int i10 = 0;
                            for (g0.d dVarJc = ((androidx.compose.ui.node.m) dVarS).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                                if ((dVarJc.Eb() & 16) != 0) {
                                    i10++;
                                    if (i10 == 1) {
                                        dVarS = dVarJc;
                                    } else {
                                        if (dVar == null) {
                                            dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                        }
                                        if (dVarS != null) {
                                            dVar.add(dVarS);
                                            dVarS = null;
                                        }
                                        dVar.add(dVarJc);
                                    }
                                }
                            }
                            if (i10 == 1) {
                            }
                        }
                    }
                    dVarS = androidx.compose.ui.node.k.s(dVar);
                }
                if (this.f33923d.Lb()) {
                    androidx.compose.runtime.collection.d<p> dVarG = g();
                    Object[] objArr = dVarG.f29587a;
                    int iJ = dVarG.J();
                    for (int i11 = 0; i11 < iJ; i11++) {
                        p pVar = (p) objArr[i11];
                        i1<f0> i1Var2 = this.f33925f;
                        androidx.compose.ui.layout.j0 j0Var3 = this.f33926g;
                        Intrinsics.m(j0Var3);
                        pVar.f(i1Var2, j0Var3, hVar, z10);
                    }
                }
                if (this.f33923d.Lb()) {
                    g0.d dVarS2 = this.f33923d;
                    androidx.compose.runtime.collection.d dVar2 = null;
                    while (dVarS2 != null) {
                        if (dVarS2 instanceof f2) {
                            ((f2) dVarS2).f7(sVar, u.Main, jB);
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                        if (z11) {
                            if (((dVarS2.Eb() & 16) != 0) && (dVarS2 instanceof androidx.compose.ui.node.m)) {
                                int i12 = 0;
                                for (g0.d dVarJc2 = ((androidx.compose.ui.node.m) dVarS2).jc(); dVarJc2 != null; dVarJc2 = dVarJc2.zb()) {
                                    if ((dVarJc2.Eb() & 16) != 0) {
                                        i12++;
                                        if (i12 == 1) {
                                            dVarS2 = dVarJc2;
                                        } else {
                                            if (dVar2 == null) {
                                                dVar2 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                            }
                                            if (dVarS2 != null) {
                                                dVar2.add(dVarS2);
                                                dVarS2 = null;
                                            }
                                            dVar2.add(dVarJc2);
                                        }
                                    }
                                }
                                if (i12 == 1) {
                                }
                            }
                        }
                        dVarS2 = androidx.compose.ui.node.k.s(dVar2);
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.input.pointer.q
    public void h(long j10, @qd.l n2<p> n2Var) {
        if (this.f33924e.d(j10) && !n2Var.d(this)) {
            this.f33924e.j(j10);
            this.f33925f.p(j10);
        }
        androidx.compose.runtime.collection.d<p> dVarG = g();
        Object[] objArr = dVarG.f29587a;
        int iJ = dVarG.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            ((p) objArr[i10]).h(j10, n2Var);
        }
    }

    @qd.l
    public final g0.d l() {
        return this.f33923d;
    }

    @qd.l
    public final t0.f m() {
        return this.f33924e;
    }

    public final void o() {
        this.f33929j = true;
    }

    @qd.l
    public String toString() {
        return "Node(modifierNode=" + this.f33923d + ", children=" + g() + ", pointerIds=" + this.f33924e + ')';
    }
}