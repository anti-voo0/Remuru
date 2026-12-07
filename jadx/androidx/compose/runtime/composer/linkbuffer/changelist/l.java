package androidx.compose.runtime.composer.linkbuffer.changelist;

import androidx.collection.b2;
import androidx.collection.t0;
import androidx.compose.runtime.a3;
import androidx.compose.runtime.c4;
import androidx.compose.runtime.composer.linkbuffer.d0;
import androidx.compose.runtime.composer.linkbuffer.r;
import androidx.compose.runtime.composer.linkbuffer.u;
import androidx.compose.runtime.composer.linkbuffer.w;
import androidx.compose.runtime.composer.linkbuffer.z;
import androidx.compose.runtime.g3;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.j1;
import androidx.compose.runtime.m0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n7;
import androidx.compose.runtime.o6;
import androidx.compose.runtime.t3;
import androidx.compose.runtime.t4;
import androidx.compose.runtime.u4;
import androidx.compose.runtime.v4;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Operation.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0006\u001a3\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006H\u0002¢\u0006\u0004\b\t\u0010\n\u001a3\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\u000b\u001a\u00060\u0005j\u0002`\u00062\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a#\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\u0010\u001a\u00060\fj\u0002`\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a;\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a<\u0010!\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u00002\n\u0010\u001e\u001a\u00060\u0005j\u0002`\u00062\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u001fH\u0082\b¢\u0006\u0004\b!\u0010\"\u001a1\u0010$\u001a\u00020#*\u00020#2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u00002\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006H\u0002¢\u0006\u0004\b$\u0010%\u001a\u001b\u0010&\u001a\u00020\u001b*\u00020\u001b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b&\u0010'*\f\b\u0000\u0010(\"\u00020\f2\u00020\f¨\u0006)"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Landroidx/compose/runtime/h;", "", "applier", "", "Landroidx/compose/runtime/composer/linkbuffer/GroupHandle;", "handle", "", "j", "(Landroidx/compose/runtime/composer/linkbuffer/w;Landroidx/compose/runtime/h;J)V", "destination", "", "i", "(Landroidx/compose/runtime/composer/linkbuffer/w;JLandroidx/compose/runtime/h;)I", "Landroidx/compose/runtime/composer/linkbuffer/GroupAddress;", "group", "h", "(Landroidx/compose/runtime/composer/linkbuffer/w;I)I", "Landroidx/compose/runtime/j1;", "composition", "Landroidx/compose/runtime/m0;", "parentContext", "Landroidx/compose/runtime/v4;", "reference", "k", "(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/m0;Landroidx/compose/runtime/v4;Landroidx/compose/runtime/composer/linkbuffer/w;Landroidx/compose/runtime/h;)V", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "editor", "location", "Lkotlin/Function0;", "block", "m", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/h;Landroidx/compose/runtime/composer/linkbuffer/w;JLkotlin/jvm/functions/Function0;)V", "", "f", "(Ljava/lang/Throwable;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;Landroidx/compose/runtime/composer/linkbuffer/w;J)Ljava/lang/Throwable;", "l", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/h;Landroidx/compose/runtime/composer/linkbuffer/w;)Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "IntParameter", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/OperationKt\n+ 2 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable\n+ 3 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n+ 4 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Stack.kt\nandroidx/compose/runtime/IntStack\n+ 7 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable$Companion\n+ 8 SlotTableBuilder.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableBuilder\n+ 9 GroupHandle.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupHandleKt\n*L\n1#1,1510:1\n319#2:1511\n319#2:1530\n319#2:1554\n314#2:1565\n84#2:1581\n530#3,7:1512\n537#3,5:1520\n542#3:1529\n530#3,7:1531\n537#3,5:1539\n542#3:1548\n530#3,7:1555\n537#3,2:1563\n494#3,5:1566\n500#3:1572\n539#3,3:1573\n542#3:1580\n952#4:1519\n952#4:1538\n952#4:1562\n949#4:1571\n955#4:1606\n1395#5,4:1525\n1395#5,4:1544\n1395#5,4:1549\n1395#5,4:1576\n86#6:1553\n702#7,4:1582\n701#7,8:1586\n709#7:1608\n171#8,12:1594\n70#9:1607\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/OperationKt\n*L\n1256#1:1511\n1290#1:1530\n1345#1:1554\n1357#1:1565\n1388#1:1581\n1256#1:1512,7\n1256#1:1520,5\n1256#1:1529\n1290#1:1531,7\n1290#1:1539,5\n1290#1:1548\n1345#1:1555,7\n1345#1:1563,2\n1357#1:1566,5\n1357#1:1572\n1345#1:1573,3\n1345#1:1580\n1256#1:1519\n1290#1:1538\n1345#1:1562\n1357#1:1571\n1397#1:1606\n1256#1:1525,4\n1290#1:1544,4\n1296#1:1549,4\n1345#1:1576,4\n1309#1:1553\n1388#1:1582,4\n1388#1:1586,8\n1388#1:1608\n1390#1:1594,12\n1401#1:1607\n*E\n"})
public final class l {

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"androidx/compose/runtime/composer/linkbuffer/changelist/l$a", "Landroidx/compose/runtime/o6;", "Landroidx/compose/runtime/m6;", "scope", "", "instance", "Landroidx/compose/runtime/g3;", "h", "(Landroidx/compose/runtime/m6;Ljava/lang/Object;)Landroidx/compose/runtime/g3;", "", "d", "(Landroidx/compose/runtime/m6;)V", "value", "a", "(Ljava/lang/Object;)V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements o6 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j1 f29996a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ v4 f29997b;

        a(j1 j1Var, v4 v4Var) {
            this.f29996a = j1Var;
            this.f29997b = v4Var;
        }

        @Override // androidx.compose.runtime.o6
        public void a(Object obj) {
        }

        @Override // androidx.compose.runtime.o6
        public void d(m6 m6Var) {
        }

        @Override // androidx.compose.runtime.o6
        public g3 h(m6 m6Var, Object obj) {
            g3 g3VarH;
            j1 j1Var = this.f29996a;
            o6 o6Var = j1Var instanceof o6 ? (o6) j1Var : null;
            if (o6Var == null || (g3VarH = o6Var.h(m6Var, obj)) == null) {
                g3VarH = g3.IGNORED;
            }
            if (g3VarH != g3.IGNORED) {
                return g3VarH;
            }
            v4 v4Var = this.f29997b;
            List<Pair<m6, Object>> listD = v4Var.d();
            if (obj == null) {
                obj = n7.f30950a;
            }
            v4Var.i(CollectionsKt.J4(listD, new Pair(m6Var, obj)));
            return g3.SCHEDULED;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"androidx/compose/runtime/composer/linkbuffer/changelist/l$b", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "", "currentOffset", "", "Landroidx/compose/runtime/tooling/d;", "l", "(Ljava/lang/Integer;)Ljava/util/List;", "", "c", "()Z", "sourceInformationEnabled", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements androidx.compose.runtime.composer.gapbuffer.changelist.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.composer.gapbuffer.changelist.h f29998a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ w f29999b;

        b(androidx.compose.runtime.composer.gapbuffer.changelist.h hVar, w wVar) {
            this.f29998a = hVar;
            this.f29999b = wVar;
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.h
        public boolean c() {
            return this.f29998a.c();
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.h
        public List<androidx.compose.runtime.tooling.d> l(Integer num) {
            List<androidx.compose.runtime.tooling.d> listL = this.f29998a.l(null);
            int iQ = this.f29999b.q();
            return iQ < 0 ? listL : CollectionsKt.I4(z.c(this.f29999b, num, iQ), listL);
        }
    }

    public static final androidx.compose.runtime.composer.gapbuffer.changelist.h e(androidx.compose.runtime.composer.gapbuffer.changelist.h hVar, w wVar) {
        return new b(hVar, wVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable f(Throwable th, final androidx.compose.runtime.composer.gapbuffer.changelist.h hVar, final w wVar, final long j10) {
        if (hVar == null) {
            return th;
        }
        androidx.compose.runtime.tooling.e.f(th, new Function0() { // from class: androidx.compose.runtime.composer.linkbuffer.changelist.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return l.g(j10, wVar, hVar);
            }
        });
        return th;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.runtime.tooling.a g(long j10, w wVar, androidx.compose.runtime.composer.gapbuffer.changelist.h hVar) {
        if (j10 != -1) {
            wVar.T(j10);
        }
        List listD = z.d(wVar, null, 0, 3, null);
        androidx.compose.runtime.tooling.d dVar = (androidx.compose.runtime.tooling.d) CollectionsKt.A3(listD);
        Integer numG = dVar != null ? dVar.g() : null;
        List listL = hVar.l(numG);
        if (numG != null && !listL.isEmpty()) {
            listL = CollectionsKt.I4(CollectionsKt.l(androidx.compose.runtime.tooling.d.e((androidx.compose.runtime.tooling.d) CollectionsKt.G2(listL), 0, null, numG, 3, null)), CollectionsKt.g2(listL, 1));
        }
        return new androidx.compose.runtime.tooling.a(CollectionsKt.I4(listD, listL), hVar.c());
    }

    private static final int h(w wVar, int i10) {
        if (i10 < 0) {
            return 0;
        }
        r rVarS = wVar.s();
        int[] iArrP = rVarS.q0().p();
        int i11 = i10;
        int i12 = i11;
        int iK = 0;
        while (true) {
            if (i11 > 0) {
                if (wVar.B(i11)) {
                    break;
                }
                int iN = wVar.N(i11);
                int[] iArrP2 = rVarS.q0().p();
                for (int iX0 = iN < 0 ? rVarS.x0() : wVar.h(iN); iX0 >= 0 && iX0 != i12; iX0 = iArrP2[iX0 + 1]) {
                    iK += wVar.K(iX0);
                }
                i11 = iArrP[i11 + 2];
                i12 = iN;
            } else if (!(i11 != 0)) {
                t3.a("Traversing parent of group not in the slot table: ", i10);
            }
        }
        return iK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int i(w wVar, long j10, androidx.compose.runtime.h<Object> hVar) {
        j(wVar, hVar, j10);
        int iQ = wVar.q();
        int i10 = (int) j10;
        a3 a3Var = new a3();
        int[] iArrP = wVar.s().q0().p();
        int i11 = i10;
        while (true) {
            if (i11 <= 0) {
                if (!(i11 != 0)) {
                    t3.a("Traversing parent of group not in the slot table: ", i10);
                }
            } else {
                if (i11 == iQ) {
                    break;
                }
                a3Var.l(i11);
                i11 = iArrP[i11 + 2];
            }
        }
        if (!(wVar.q() == iQ)) {
            j0.d("Unexpected slot table structure when inserting movable content");
        }
        int iM = wVar.m();
        int iX = 0;
        boolean z10 = false;
        while (wVar.m() != i10) {
            if (a3Var.f29555b == 0 || wVar.m() != a3Var.f()) {
                iX += wVar.X();
            } else {
                if (wVar.A()) {
                    hVar.n(wVar.o());
                    z10 = true;
                    iX = 0;
                }
                wVar.Z();
                a3Var.j();
            }
        }
        return iX + (z10 ? 0 : h(wVar, iM));
    }

    private static final void j(w wVar, androidx.compose.runtime.h<Object> hVar, long j10) {
        if (wVar.q() >= 0) {
            b2 b2VarK = t0.k();
            r rVarS = wVar.s();
            int iN = wVar.N((int) j10);
            int[] iArrP = rVarS.q0().p();
            int i10 = iN;
            while (i10 > 0) {
                b2VarK.G(i10);
                i10 = iArrP[i10 + 2];
            }
            if (!(i10 != 0)) {
                t3.a("Traversing parent of group not in the slot table: ", iN);
            }
            while (wVar.q() >= 0 && !b2VarK.d(wVar.q())) {
                if (wVar.C()) {
                    hVar.o();
                }
                wVar.g();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(j1 j1Var, m0 m0Var, v4 v4Var, w wVar, androidx.compose.runtime.h<?> hVar) {
        u uVar = new u(wVar.s().q0(), false, false);
        uVar.f();
        c4<Object> c4VarC = v4Var.c();
        uVar.P(t4.f31363a, c4VarC == h0.f30440a.a() ? 0 : 16777216, c4VarC, null, null);
        uVar.b(268435456);
        uVar.c(v4Var.g());
        uVar.A(wVar, (((long) 0) << 32) | (((long) wVar.s().q0().p()[androidx.compose.runtime.composer.linkbuffer.l.c(v4Var.a()).b() + 3]) & 4294967295L));
        uVar.j();
        r rVarD = uVar.d();
        u4 u4Var = new u4(rVarD);
        if (rVarD.J0(rVarD.x0())) {
            d0.g(rVarD, rVarD.x0(), new a(j1Var, v4Var));
        }
        m0Var.q(v4Var, u4Var, hVar);
    }

    private static final androidx.compose.runtime.composer.gapbuffer.changelist.h l(androidx.compose.runtime.composer.gapbuffer.changelist.h hVar, w wVar) {
        return new b(hVar, wVar);
    }

    private static final void m(androidx.compose.runtime.composer.gapbuffer.changelist.h hVar, w wVar, long j10, Function0<Unit> function0) throws Throwable {
        try {
            function0.invoke();
        } catch (Throwable th) {
            throw f(th, hVar, wVar, j10);
        }
    }
}