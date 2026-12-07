package androidx.compose.runtime.composer.linkbuffer;

import androidx.compose.runtime.a3;
import androidx.compose.runtime.t3;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00010\u0002B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010\u0007\u001a\u00060\u0005j\u0002`\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b#\u0010\u001aR\u0014\u0010$\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0016\u0010+\u001a\u0004\u0018\u00010)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010*R\u0016\u0010-\u001a\u0004\u0018\u00010\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010'R\u001c\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00101\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010'R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u0010/R\u0014\u00105\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\u001aR\u0014\u00107\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u0010\u001a¨\u00068"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/a0;", "Landroidx/compose/runtime/tooling/q;", "", "Landroidx/compose/runtime/composer/linkbuffer/r;", "table", "", "Landroidx/compose/runtime/composer/linkbuffer/GroupAddress;", "group", "version", "<init>", "(Landroidx/compose/runtime/composer/linkbuffer/r;II)V", "", "E", "()V", "", "iterator", "()Ljava/util/Iterator;", "", "identityToFind", "l", "(Ljava/lang/Object;)Landroidx/compose/runtime/tooling/q;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "Landroidx/compose/runtime/composer/linkbuffer/r;", "x", "()Landroidx/compose/runtime/composer/linkbuffer/r;", "b", "I", "w", "c", "B", "isEmpty", "()Z", "getKey", "()Ljava/lang/Object;", "key", "", "()Ljava/lang/String;", "sourceInfo", "z", "node", "getData", "()Ljava/lang/Iterable;", "data", "identity", "n", "compositionGroups", "e", "groupSize", "q", "slotsSize", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableGroup\n+ 2 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n+ 3 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n+ 4 Stack.kt\nandroidx/compose/runtime/IntStack\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1271:1\n544#2,13:1272\n557#2,3:1286\n560#2,4:1290\n564#2,4:1295\n544#2,11:1299\n702#2,2:1311\n704#2:1314\n705#2:1317\n555#2,2:1318\n557#2,3:1321\n560#2,4:1325\n564#2,4:1330\n527#2,10:1334\n537#2,5:1345\n542#2:1354\n528#2:1355\n949#3:1285\n955#3:1289\n961#3:1310\n1080#3:1313\n1082#3:1315\n1077#3:1316\n949#3:1320\n955#3:1324\n952#3:1344\n84#4:1294\n84#4:1329\n1395#5,4:1350\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableGroup\n*L\n853#1:1272,13\n853#1:1286,3\n853#1:1290,4\n853#1:1295,4\n860#1:1299,11\n863#1:1311,2\n863#1:1314\n863#1:1317\n860#1:1318,2\n860#1:1321,3\n860#1:1325,4\n860#1:1330,4\n880#1:1334,10\n880#1:1345,5\n880#1:1354\n880#1:1355\n853#1:1285\n853#1:1289\n861#1:1310\n863#1:1313\n863#1:1315\n863#1:1316\n860#1:1320\n860#1:1324\n880#1:1344\n853#1:1294\n860#1:1329\n880#1:1350,4\n*E\n"})
final class a0 implements androidx.compose.runtime.tooling.q, Iterable<androidx.compose.runtime.tooling.q>, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final r f29877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f29878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f29879c;

    public a0(@qd.l r rVar, int i10, int i11) {
        this.f29877a = rVar;
        this.f29878b = i10;
        this.f29879c = i11;
    }

    private final void E() {
        if (this.f29877a.z0() != this.f29879c) {
            d0.t();
        }
    }

    private static final androidx.compose.runtime.tooling.q s(a0 a0Var, k kVar) {
        t tVarQ0 = a0Var.f29877a.q0();
        if (!tVarQ0.y(kVar)) {
            return null;
        }
        int iB = kVar.b();
        if (iB == a0Var.f29878b) {
            return a0Var;
        }
        int[] iArrP = tVarQ0.p();
        int i10 = iArrP[iB + 2];
        while (i10 > 0) {
            if (i10 == a0Var.f29878b) {
                return new a0(a0Var.f29877a, iB, a0Var.f29879c);
            }
            i10 = iArrP[i10 + 2];
        }
        if (i10 != 0) {
            return null;
        }
        t3.a("Traversing parent of group not in the slot table: ", iB);
        return null;
    }

    private static final androidx.compose.runtime.tooling.q t(androidx.compose.runtime.tooling.q qVar, int i10) {
        return (androidx.compose.runtime.tooling.q) CollectionsKt.L2(CollectionsKt.g2(qVar.n(), i10));
    }

    public final int B() {
        return this.f29879c;
    }

    @Override // androidx.compose.runtime.tooling.q
    @qd.l
    public Object b() {
        E();
        return this.f29877a.q0().e(this.f29878b);
    }

    @Override // androidx.compose.runtime.tooling.q
    @qd.m
    public String c() {
        if (this.f29877a.C0(this.f29878b)) {
            Object objA0 = this.f29877a.A0(this.f29878b);
            if (objA0 instanceof String) {
                return (String) objA0;
            }
            return null;
        }
        m mVarR = this.f29877a.q0().R(this.f29878b);
        if (mVarR != null) {
            return mVarR.e();
        }
        return null;
    }

    @Override // androidx.compose.runtime.tooling.q
    public int e() {
        int i10;
        t tVarQ0 = this.f29877a.q0();
        int i11 = this.f29878b;
        int i12 = 0;
        if (i11 < 0) {
            return 0;
        }
        a3 a3Var = new a3();
        int[] iArrP = tVarQ0.p();
        int iJ = i11;
        while (true) {
            i12++;
            if (iJ != i11 && (i10 = iArrP[iJ + 1]) >= 0) {
                a3Var.l(i10);
            }
            iJ = iArrP[iJ + 3];
            if (iJ < 0) {
                if (a3Var.f29555b == 0) {
                    return i12;
                }
                iJ = a3Var.j();
            }
        }
    }

    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return a0Var.f29878b == this.f29878b && a0Var.f29879c == this.f29879c && Intrinsics.g(a0Var.f29877a, this.f29877a);
    }

    @Override // androidx.compose.runtime.tooling.q
    @qd.l
    public Iterable<Object> getData() {
        m mVarR = this.f29877a.q0().R(this.f29878b);
        return mVarR != null ? new g0(this.f29877a, this.f29878b, mVarR) : new d(this.f29877a, this.f29878b);
    }

    @Override // androidx.compose.runtime.tooling.q
    @qd.l
    public Object getKey() {
        Object objF0 = this.f29877a.F0(this.f29878b);
        return objF0 == null ? Integer.valueOf(this.f29877a.D0(this.f29878b)) : objF0;
    }

    public int hashCode() {
        return (this.f29877a.hashCode() * 31) + this.f29878b;
    }

    @Override // androidx.compose.runtime.tooling.j
    public boolean isEmpty() {
        return this.f29877a.n0(this.f29878b) == -1;
    }

    @Override // java.lang.Iterable
    @qd.l
    public Iterator<androidx.compose.runtime.tooling.q> iterator() {
        E();
        m mVarR = this.f29877a.q0().R(this.f29878b);
        if (mVarR == null) {
            r rVar = this.f29877a;
            return new i(rVar, rVar.n0(this.f29878b));
        }
        r rVar2 = this.f29877a;
        int i10 = this.f29878b;
        return new h0(rVar2, i10, mVarR, new b(i10));
    }

    @Override // androidx.compose.runtime.tooling.j
    @qd.m
    public androidx.compose.runtime.tooling.q l(@qd.l Object obj) {
        if (obj instanceof k) {
            return s(this, (k) obj);
        }
        if (obj instanceof k0) {
            k0 k0Var = (k0) obj;
            androidx.compose.runtime.tooling.q qVarL = l(k0Var.f());
            if (qVarL != null) {
                return t(qVarL, k0Var.e());
            }
        }
        return null;
    }

    @Override // androidx.compose.runtime.tooling.j
    @qd.l
    public Iterable<androidx.compose.runtime.tooling.q> n() {
        return this;
    }

    @Override // androidx.compose.runtime.tooling.q
    public int q() {
        int i10;
        int iN;
        t tVarQ0 = this.f29877a.q0();
        int i11 = this.f29878b;
        if (i11 < 0) {
            return 0;
        }
        a3 a3Var = new a3();
        int[] iArrP = tVarQ0.p();
        int iJ = i11;
        int i12 = 0;
        while (true) {
            int i13 = this.f29877a.q0().p()[iJ + 5];
            if (i13 != -1) {
                t tVarQ02 = this.f29877a.q0();
                if (i13 == -1) {
                    iN = 0;
                } else {
                    iN = (i13 & 15) + 1;
                    if (iN > 15) {
                        iN = tVarQ02.q().n(i13 >> 4);
                    }
                }
                i12 += iN;
            }
            if (iJ != i11 && (i10 = iArrP[iJ + 1]) >= 0) {
                a3Var.l(i10);
            }
            iJ = iArrP[iJ + 3];
            if (iJ < 0) {
                if (a3Var.f29555b == 0) {
                    return i12;
                }
                iJ = a3Var.j();
            }
        }
    }

    public final int w() {
        return this.f29878b;
    }

    @qd.l
    public final r x() {
        return this.f29877a;
    }

    @Override // androidx.compose.runtime.tooling.q
    @qd.m
    public Object z() {
        return this.f29877a.E0(this.f29878b);
    }

    public /* synthetic */ a0(r rVar, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(rVar, i10, (i12 & 4) != 0 ? rVar.z0() : i11);
    }
}