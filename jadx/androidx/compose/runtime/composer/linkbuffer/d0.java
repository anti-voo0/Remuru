package androidx.compose.runtime.composer.linkbuffer;

import androidx.compose.runtime.a3;
import androidx.compose.runtime.c4;
import androidx.compose.runtime.composer.linkbuffer.w;
import androidx.compose.runtime.g3;
import androidx.compose.runtime.g7;
import androidx.compose.runtime.j1;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.m7;
import androidx.compose.runtime.n7;
import androidx.compose.runtime.o0;
import androidx.compose.runtime.o6;
import androidx.compose.runtime.t3;
import androidx.compose.runtime.t4;
import androidx.compose.runtime.u4;
import androidx.compose.runtime.u7;
import androidx.compose.runtime.v4;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.util.ConcurrentModificationException;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u001b\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u0010\u001a\u00020\u000f*\u00020\u00072\n\u0010\u000e\u001a\u00060\u0000j\u0002`\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001b\u0010\u0015\u001a\u00020\n*\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u0017\u001a\u00020\n*\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0017\u0010\u0016\u001a#\u0010\u001a\u001a\u00020\u00002\n\u0010\u0018\u001a\u00060\u0000j\u0002`\r2\u0006\u0010\u0019\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a5\u0010$\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00122\f\u0010\"\u001a\b\u0012\u0002\b\u0003\u0018\u00010!H\u0002¢\u0006\u0004\b$\u0010%\u001a:\u0010.\u001a\u0004\u0018\u00010-*\u00020\u00072#\u0010,\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010'¢\u0006\f\b(\u0012\b\b)\u0012\u0004\b\b(*\u0012\u0004\u0012\u00020+0&H\u0000¢\u0006\u0004\b.\u0010/\u001a'\u00102\u001a\u00020\n*\u00020\u00072\n\u0010\u000e\u001a\u00060\u0000j\u0002`\r2\u0006\u00101\u001a\u000200H\u0000¢\u0006\u0004\b2\u00103\u001a)\u00108\u001a\u0004\u0018\u000107*\n\u0012\u0006\u0012\u0004\u0018\u00010'042\n\u00106\u001a\u00060\u0000j\u0002`5H\u0002¢\u0006\u0004\b8\u00109\u001a\u001c\u0010<\u001a\u00060:j\u0002`;*\u00060\u0000j\u0002`\rH\u0082\b¢\u0006\u0004\b<\u0010=\u001a\u001d\u0010?\u001a\u00020\u0003*\u0004\u0018\u00010'2\u0006\u0010>\u001a\u00020\u0000H\u0002¢\u0006\u0004\b?\u0010@\"\u0014\u0010C\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006D"}, d2 = {"", "Landroidx/compose/runtime/composer/linkbuffer/GroupFlags;", "flags", "", "n", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/u7;", "Landroidx/compose/runtime/composer/linkbuffer/r;", "h", "(Landroidx/compose/runtime/u7;)Landroidx/compose/runtime/composer/linkbuffer/r;", "", "t", "()V", "Landroidx/compose/runtime/composer/linkbuffer/GroupAddress;", "group", "Landroidx/compose/runtime/tooling/q;", "i", "(Landroidx/compose/runtime/composer/linkbuffer/r;I)Landroidx/compose/runtime/tooling/q;", "Landroidx/compose/runtime/composer/linkbuffer/w;", "Le0/e;", "rememberManager", "q", "(Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;)V", "j", "groupAddress", "table", "o", "(ILandroidx/compose/runtime/composer/linkbuffer/r;)I", "Landroidx/compose/runtime/j1;", "composition", "Landroidx/compose/runtime/v4;", "reference", "slots", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/u4;", "l", "(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/v4;Landroidx/compose/runtime/composer/linkbuffer/w;Landroidx/compose/runtime/h;)Landroidx/compose/runtime/u4;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "value", "", "filter", "Landroidx/compose/runtime/tooling/a0;", "m", "(Landroidx/compose/runtime/composer/linkbuffer/r;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/tooling/a0;", "Landroidx/compose/runtime/o6;", "newOwner", "g", "(Landroidx/compose/runtime/composer/linkbuffer/r;ILandroidx/compose/runtime/o6;)V", "", "Landroidx/compose/runtime/composer/linkbuffer/SlotRange;", "slotRegion", "Landroidx/compose/runtime/m6;", "p", "([Ljava/lang/Object;I)Landroidx/compose/runtime/m6;", "", "Landroidx/compose/runtime/composer/linkbuffer/GroupHandle;", "u", "(I)J", "size", "s", "(Ljava/lang/Object;I)Ljava/lang/String;", "a", "I", "LIVE_EDIT_INVALID_KEY", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableKt\n+ 2 SlotTableBuilder.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableBuilderKt\n+ 3 GroupFlags.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupFlagsKt\n+ 4 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n+ 5 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable\n+ 8 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable$Companion\n+ 9 SlotTableBuilder.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableBuilder\n+ 10 GroupHandle.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupHandleKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 Stack.kt\nandroidx/compose/runtime/IntStack\n*L\n1#1,1271:1\n1252#1:1345\n529#2:1272\n529#2:1273\n529#2:1274\n529#2:1275\n529#2:1276\n529#2:1277\n529#2:1278\n529#2:1279\n529#2:1280\n529#2:1291\n529#2:1297\n124#3:1281\n114#3:1290\n124#3:1292\n952#4:1282\n955#4:1285\n984#4:1288\n958#4:1289\n949#4:1294\n958#4:1296\n952#4:1308\n961#4:1362\n1080#4:1366\n1077#4:1368\n1082#4:1370\n949#4:1386\n955#4:1390\n961#4:1427\n1080#4:1431\n1077#4:1433\n1082#4:1435\n949#4:1451\n955#4:1455\n961#4:1478\n949#4:1481\n955#4:1485\n1077#4:1495\n518#5,2:1283\n520#5,2:1286\n522#5:1293\n524#5:1295\n527#5,10:1298\n537#5,5:1309\n542#5:1318\n528#5:1319\n549#5,6:1355\n709#5:1365\n710#5:1367\n711#5:1369\n712#5:1371\n555#5,2:1384\n557#5,3:1387\n560#5,4:1391\n564#5,4:1396\n549#5,6:1419\n709#5:1430\n710#5:1432\n711#5:1434\n712#5:1436\n555#5,2:1449\n557#5,3:1452\n560#5,4:1456\n564#5,4:1461\n549#5,6:1472\n555#5,2:1479\n557#5,3:1482\n560#5,4:1486\n564#5,4:1491\n1395#6,4:1314\n1395#6,4:1349\n84#7:1320\n342#7:1348\n343#7:1353\n333#7:1354\n350#7:1361\n351#7,2:1363\n353#7,8:1372\n362#7,3:1381\n334#7,11:1400\n96#7,3:1411\n326#7,5:1414\n100#7:1425\n350#7:1426\n351#7,2:1428\n353#7,12:1437\n101#7,2:1465\n326#7,5:1467\n702#8,4:1321\n701#8,8:1325\n709#8:1347\n171#9,12:1333\n70#10:1346\n70#10:1496\n1#11:1380\n84#12:1395\n84#12:1460\n84#12:1490\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableKt\n*L\n1157#1:1345\n716#1:1272\n717#1:1273\n718#1:1274\n719#1:1275\n720#1:1276\n721#1:1277\n722#1:1278\n723#1:1279\n724#1:1280\n1094#1:1291\n1097#1:1297\n725#1:1281\n1094#1:1290\n1094#1:1292\n1090#1:1282\n1092#1:1285\n1094#1:1288\n1094#1:1289\n1092#1:1294\n1097#1:1296\n1127#1:1308\n1165#1:1362\n1165#1:1366\n1165#1:1368\n1165#1:1370\n1165#1:1386\n1165#1:1390\n1220#1:1427\n1220#1:1431\n1220#1:1433\n1220#1:1435\n1216#1:1451\n1216#1:1455\n1239#1:1478\n1237#1:1481\n1237#1:1485\n1246#1:1495\n1092#1:1283,2\n1092#1:1286,2\n1092#1:1293\n1092#1:1295\n1127#1:1298,10\n1127#1:1309,5\n1127#1:1318\n1127#1:1319\n1165#1:1355,6\n1165#1:1365\n1165#1:1367\n1165#1:1369\n1165#1:1371\n1165#1:1384,2\n1165#1:1387,3\n1165#1:1391,4\n1165#1:1396,4\n1216#1:1419,6\n1220#1:1430\n1220#1:1432\n1220#1:1434\n1220#1:1436\n1216#1:1449,2\n1216#1:1452,3\n1216#1:1456,4\n1216#1:1461,4\n1237#1:1472,6\n1237#1:1479,2\n1237#1:1482,3\n1237#1:1486,4\n1237#1:1491,4\n1127#1:1314,4\n1165#1:1349,4\n1152#1:1320\n1165#1:1348\n1165#1:1353\n1165#1:1354\n1165#1:1361\n1165#1:1363,2\n1165#1:1372,8\n1165#1:1381,3\n1165#1:1400,11\n1215#1:1411,3\n1216#1:1414,5\n1215#1:1425\n1220#1:1426\n1220#1:1428,2\n1220#1:1437,12\n1215#1:1465,2\n1237#1:1467,5\n1152#1:1321,4\n1152#1:1325,8\n1152#1:1347\n1153#1:1333,12\n1157#1:1346\n1252#1:1496\n1165#1:1395\n1216#1:1460\n1237#1:1490\n*E\n"})
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f30023a = -3;

    /* JADX INFO: compiled from: SlotTable.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"androidx/compose/runtime/composer/linkbuffer/d0$a", "Landroidx/compose/runtime/o6;", "Landroidx/compose/runtime/m6;", "scope", "", "instance", "Landroidx/compose/runtime/g3;", "h", "(Landroidx/compose/runtime/m6;Ljava/lang/Object;)Landroidx/compose/runtime/g3;", "", "d", "(Landroidx/compose/runtime/m6;)V", "value", "a", "(Ljava/lang/Object;)V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements o6 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j1 f30024a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ v4 f30025b;

        a(j1 j1Var, v4 v4Var) {
            this.f30024a = j1Var;
            this.f30025b = v4Var;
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
            j1 j1Var = this.f30024a;
            o6 o6Var = j1Var instanceof o6 ? (o6) j1Var : null;
            if (o6Var == null || (g3VarH = o6Var.h(m6Var, obj)) == null) {
                g3VarH = g3.IGNORED;
            }
            if (g3VarH != g3.IGNORED) {
                return g3VarH;
            }
            v4 v4Var = this.f30025b;
            List<Pair<m6, Object>> listD = v4Var.d();
            if (obj == null) {
                obj = n7.f30950a;
            }
            v4Var.i(CollectionsKt.J4(listD, new Pair(m6Var, obj)));
            return g3.SCHEDULED;
        }
    }

    public static /* synthetic */ boolean a(e0.e eVar, int i10, int i11, Object obj) {
        r(eVar, i10, i11, obj);
        return false;
    }

    public static final void g(@qd.l r rVar, int i10, @qd.l o6 o6Var) {
        int i11;
        int[] iArrP = rVar.q0().p();
        Object[] objArrR = rVar.q0().r();
        t tVarQ0 = rVar.q0();
        if (i10 < 0) {
            return;
        }
        a3 a3Var = new a3();
        int[] iArrP2 = tVarQ0.p();
        int iJ = i10;
        while (true) {
            m6 m6VarP = p(objArrR, iArrP[iJ + 5]);
            if (m6VarP != null) {
                m6VarP.d(o6Var);
            }
            if (iJ != i10 && (i11 = iArrP2[iJ + 1]) >= 0) {
                a3Var.l(i11);
            }
            iJ = iArrP2[iJ + 3];
            if (iJ < 0) {
                if (a3Var.f29555b == 0) {
                    return;
                } else {
                    iJ = a3Var.j();
                }
            }
        }
    }

    @qd.l
    public static final r h(@qd.l u7 u7Var) {
        r rVar = u7Var instanceof r ? (r) u7Var : null;
        if (rVar != null) {
            return rVar;
        }
        throw o0.a("Inconsistent composer");
    }

    @qd.l
    public static final androidx.compose.runtime.tooling.q i(@qd.l r rVar, int i10) {
        return new a0(rVar, i10, rVar.z0());
    }

    public static final void j(@qd.l w wVar, @qd.l final e0.e eVar) {
        wVar.f0(wVar.m(), new w.a() { // from class: androidx.compose.runtime.composer.linkbuffer.b0
            @Override // androidx.compose.runtime.composer.linkbuffer.w.a
            public final boolean a(int i10, int i11, Object obj) {
                return d0.k(eVar, i10, i11, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k(e0.e eVar, int i10, int i11, Object obj) {
        if (obj instanceof androidx.compose.runtime.c0) {
            eVar.b((androidx.compose.runtime.c0) obj);
            return false;
        }
        if (obj instanceof m7) {
            return false;
        }
        if (obj instanceof g7) {
            eVar.d((g7) obj);
            return true;
        }
        if (!(obj instanceof m6)) {
            return false;
        }
        ((m6) obj).E();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u4 l(j1 j1Var, v4 v4Var, w wVar, androidx.compose.runtime.h<?> hVar) {
        int iM = wVar.m();
        if (hVar != null && wVar.K(iM) > 0) {
            t tVarQ0 = wVar.s().q0();
            int iQ = wVar.q();
            int[] iArrP = tVarQ0.p();
            int i10 = iArrP[iQ + 2];
            while (true) {
                if (i10 <= 0) {
                    if (!(i10 != 0)) {
                        t3.a("Traversing parent of group not in the slot table: ", iQ);
                    }
                    i10 = -1;
                } else {
                    if (wVar.B(i10)) {
                        break;
                    }
                    i10 = iArrP[i10 + 2];
                }
            }
            if (i10 >= 0 && wVar.B(i10)) {
                Object objJ = wVar.J(i10);
                if (objJ == null) {
                    androidx.compose.runtime.j0.d("Invalid slot table structure");
                    objJ = Unit.f107790a;
                }
                int iO = o(iM, wVar.s());
                int iK = wVar.K(iM);
                hVar.n(objJ);
                hVar.b(iO, iK);
                hVar.o();
            }
        }
        u uVar = new u(wVar.s().q0(), false, false);
        uVar.f();
        c4<Object> c4VarC = v4Var.c();
        uVar.P(t4.f31363a, c4VarC == androidx.compose.runtime.h0.f30440a.a() ? 0 : 16777216, c4VarC, null, null);
        uVar.b(268435456);
        uVar.c(v4Var.g());
        uVar.A(wVar, (((long) 0) << 32) | (((long) wVar.h(l.c(v4Var.a()).b())) & 4294967295L));
        uVar.j();
        r rVarD = uVar.d();
        u4 u4Var = new u4(rVarD);
        if (rVarD.s0()) {
            androidx.compose.runtime.j0.d("Cannot read while an editor is pending");
        }
        t tVarQ02 = rVarD.q0();
        int iX0 = rVarD.x0();
        if (iX0 < 0) {
            return u4Var;
        }
        a3 a3Var = new a3();
        int[] iArrP2 = tVarQ02.p();
        a aVar = null;
        while (true) {
            int i11 = r.X(rVarD)[iX0 + 5];
            if (i11 != -1) {
                t tVarQ03 = rVarD.q0();
                int iN = (i11 & 15) + 1;
                int i12 = i11 >> 4;
                if (iN > 15) {
                    iN = tVarQ03.q().n(i12);
                }
                for (int i13 = 0; i13 < iN; i13++) {
                    Object obj = r.Y(rVarD)[i12 + i13];
                    if (Intrinsics.g(obj, androidx.compose.runtime.h0.f30440a.a())) {
                        break;
                    }
                    if (obj instanceof m6) {
                        if (aVar == null) {
                            aVar = new a(j1Var, v4Var);
                        }
                        ((m6) obj).d(aVar);
                        aVar = aVar;
                    }
                }
            }
            int i14 = iArrP2[iX0 + 1];
            if (i14 >= 0) {
                a3Var.l(i14);
            }
            iX0 = iArrP2[iX0 + 3];
            if (iX0 < 0) {
                if (a3Var.f29555b == 0) {
                    return u4Var;
                }
                iX0 = a3Var.j();
            }
        }
    }

    @qd.m
    public static final androidx.compose.runtime.tooling.a0 m(@qd.l r rVar, @qd.l Function1<Object, Boolean> function1) {
        int i10;
        e0 e0VarQ0 = rVar.Q0();
        try {
            int iX0 = rVar.x0();
            t tVarQ0 = rVar.q0();
            if (iX0 >= 0) {
                a3 a3Var = new a3();
                int[] iArrP = tVarQ0.p();
                int iJ = iX0;
                while (true) {
                    if (e0VarQ0.X(iJ) && function1.invoke(e0VarQ0.b0(iJ)).booleanValue()) {
                        return new androidx.compose.runtime.tooling.a0(iJ, null);
                    }
                    int i11 = r.X(rVar)[iJ + 5];
                    if (i11 != -1) {
                        t tVarQ02 = rVar.q0();
                        int iN = (i11 & 15) + 1;
                        int i12 = i11 >> 4;
                        if (iN > 15) {
                            iN = tVarQ02.q().n(i12);
                        }
                        for (int i13 = 0; i13 < iN; i13++) {
                            Object obj = r.Y(rVar)[i12 + i13];
                            if (Intrinsics.g(obj, androidx.compose.runtime.h0.f30440a.a())) {
                                break;
                            }
                            if (function1.invoke(obj).booleanValue()) {
                                return new androidx.compose.runtime.tooling.a0(iJ, Integer.valueOf(i13));
                            }
                        }
                    }
                    if (iJ != iX0 && (i10 = iArrP[iJ + 1]) >= 0) {
                        a3Var.l(i10);
                    }
                    iJ = iArrP[iJ + 3];
                    if (iJ < 0) {
                        if (a3Var.f29555b == 0) {
                            break;
                        }
                        iJ = a3Var.j();
                    }
                }
            }
            Unit unit = Unit.f107790a;
            return null;
        } finally {
            e0VarQ0.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String n(int i10) {
        String str = (i10 & 8388608) == 8388608 ? "N" : "";
        if ((i10 & 16777216) == 16777216) {
            str = str + 'O';
        }
        if ((i10 & f.f30044c) == 33554432) {
            str = str + 'A';
        }
        if ((i10 & 67108864) == 67108864) {
            str = str + 'R';
        }
        if ((i10 & 134217728) == 134217728) {
            str = str + 'r';
        }
        if ((i10 & 268435456) == 268435456) {
            str = str + 'C';
        }
        if ((i10 & 536870912) == 536870912) {
            str = str + 'c';
        }
        if ((i10 & 1073741824) == 1073741824) {
            str = str + 'S';
        }
        if ((i10 & Integer.MIN_VALUE) == Integer.MIN_VALUE) {
            str = str + 's';
        }
        int i11 = 8388607 & i10;
        if (i11 == 0) {
            return str;
        }
        if ((i10 & (-8388608)) != 0) {
            str = str + StringUtil.SPACE;
        }
        return str + "CC(" + i11 + ')';
    }

    public static final int o(int i10, @qd.l r rVar) {
        t tVarQ0 = rVar.q0();
        int[] iArrP = tVarQ0.p();
        int i11 = 0;
        while (i10 > 0) {
            int i12 = iArrP[i10 + 2];
            int[] iArrP2 = tVarQ0.p();
            for (int i13 = iArrP2[i12 + 3]; i13 > 0 && i13 != i10; i13 = iArrP2[i13 + 1]) {
                int i14 = iArrP[i10 + 4];
                i11 += (i14 & 8388608) == 8388608 ? 1 : 8388607 & i14;
            }
            if ((iArrP[i12 + 4] & 8388608) == 8388608) {
                return i11;
            }
            i10 = i12;
        }
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m6 p(Object[] objArr, int i10) {
        if (i10 < 0) {
            return null;
        }
        Object obj = objArr[i10 >> 4];
        if (obj instanceof m6) {
            return (m6) obj;
        }
        return null;
    }

    public static final void q(@qd.l w wVar, @qd.l final e0.e eVar) {
        wVar.f0(wVar.m(), new w.a() { // from class: androidx.compose.runtime.composer.linkbuffer.c0
            @Override // androidx.compose.runtime.composer.linkbuffer.w.a
            public final boolean a(int i10, int i11, Object obj) {
                d0.a(eVar, i10, i11, obj);
                return false;
            }
        });
        w.R(wVar, false, 1, null);
    }

    private static final boolean r(e0.e eVar, int i10, int i11, Object obj) {
        if (obj instanceof androidx.compose.runtime.c0) {
            eVar.f((androidx.compose.runtime.c0) obj);
        }
        if (obj instanceof g7) {
            eVar.d((g7) obj);
        }
        if (!(obj instanceof m6)) {
            return false;
        }
        ((m6) obj).E();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String s(Object obj, int i10) {
        String str = obj instanceof String ? (String) obj : null;
        if (str != null) {
            return str;
        }
        String strZ2 = StringsKt.z2(StringsKt.z2(StringsKt.z2(StringsKt.z2(StringsKt.z2(StringsKt.z2(StringsKt.z2(StringsKt.z2(StringsKt.z2(StringsKt.z2(StringsKt.z2(String.valueOf(obj), "androidx.", "a.", false, 4, null), "compose.", "c.", false, 4, null), "runtime.", "r.", false, 4, null), "internal.", "ι.", false, 4, null), "ui.", "u.", false, 4, null), "foundation.", "f.", false, 4, null), "Modifier", "μ", false, 4, null), "material.", "m.", false, 4, null), "Function", "λ", false, 4, null), "OpaqueKey", "κ", false, 4, null), "MutableState", "σ", false, 4, null);
        String strSubstring = strZ2.substring(0, Math.min(i10, strZ2.length()));
        Intrinsics.o(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final void t() {
        throw new ConcurrentModificationException();
    }

    private static final long u(int i10) {
        UInt.h(i10);
        return (((long) 0) << 32) | (((long) i10) & 4294967295L);
    }
}