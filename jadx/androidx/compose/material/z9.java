package androidx.compose.material;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: Menu.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0081\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\"\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ@\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010(\u001a\u0004\b)\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\u0018R)\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010\u001a¨\u00060"}, d2 = {"Landroidx/compose/material/z9;", "Landroidx/compose/ui/window/v;", "Landroidx/compose/ui/unit/k;", "contentOffset", "Landroidx/compose/ui/unit/e;", "density", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/t;", "", "onPositionCalculated", "<init>", "(JLandroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "anchorBounds", "Landroidx/compose/ui/unit/v;", "windowSize", "Landroidx/compose/ui/unit/x;", "layoutDirection", "popupContentSize", "Landroidx/compose/ui/unit/r;", "a", "(Landroidx/compose/ui/unit/t;JLandroidx/compose/ui/unit/x;J)J", "d", "()J", "e", "()Landroidx/compose/ui/unit/e;", "f", "()Lkotlin/jvm/functions/Function2;", "g", "(JLandroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function2;)Landroidx/compose/material/z9;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "i", "b", "Landroidx/compose/ui/unit/e;", "j", "c", "Lkotlin/jvm/functions/Function2;", "k", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/compose/material/DropdownMenuPositionProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 6 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,387:1\n1#2:388\n54#3:389\n54#3:391\n54#3:393\n54#3:396\n59#3:399\n59#3:401\n59#3:403\n59#3:406\n54#3:409\n59#3:411\n85#4:390\n85#4:392\n85#4:394\n85#4:397\n90#4:400\n90#4:402\n90#4:404\n90#4:407\n85#4:410\n90#4:412\n80#4:414\n183#5:395\n184#5:398\n183#5:405\n184#5:408\n32#6:413\n*S KotlinDebug\n*F\n+ 1 Menu.kt\nandroidx/compose/material/DropdownMenuPositionProvider\n*L\n337#1:389\n338#1:391\n356#1:393\n360#1:396\n365#1:399\n366#1:401\n367#1:403\n377#1:406\n382#1:409\n382#1:411\n337#1:390\n338#1:392\n356#1:394\n360#1:397\n365#1:400\n366#1:402\n367#1:404\n377#1:407\n382#1:410\n382#1:412\n384#1:414\n360#1:395\n360#1:398\n375#1:405\n375#1:408\n384#1:413\n*E\n"})
public final class z9 implements androidx.compose.ui.window.v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f20079d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f20080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.unit.e f20081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Function2<androidx.compose.ui.unit.t, androidx.compose.ui.unit.t, Unit> f20082c;

    public /* synthetic */ z9(long j10, androidx.compose.ui.unit.e eVar, Function2 function2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, eVar, function2);
    }

    public static Unit b(androidx.compose.ui.unit.t tVar, androidx.compose.ui.unit.t tVar2) {
        return Unit.f107790a;
    }

    private static final Unit c(androidx.compose.ui.unit.t tVar, androidx.compose.ui.unit.t tVar2) {
        return Unit.f107790a;
    }

    public static z9 h(z9 z9Var, long j10, androidx.compose.ui.unit.e eVar, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = z9Var.f20080a;
        }
        if ((i10 & 2) != 0) {
            eVar = z9Var.f20081b;
        }
        if ((i10 & 4) != 0) {
            function2 = z9Var.f20082c;
        }
        z9Var.getClass();
        return new z9(j10, eVar, function2);
    }

    @Override // androidx.compose.ui.window.v
    public long a(@qd.l androidx.compose.ui.unit.t tVar, long j10, @qd.l androidx.compose.ui.unit.x xVar, long j11) {
        Sequence sequenceC;
        Object obj;
        Object next;
        int iF8 = this.f20081b.f8(id.x());
        int iF82 = this.f20081b.f8(androidx.compose.ui.unit.k.j(this.f20080a));
        androidx.compose.ui.unit.x xVar2 = androidx.compose.ui.unit.x.Ltr;
        int i10 = iF82 * (xVar == xVar2 ? 1 : -1);
        int iF83 = this.f20081b.f8(androidx.compose.ui.unit.k.l(this.f20080a));
        int iT = tVar.t() + i10;
        int i11 = (int) (j11 >> 32);
        int iX = (tVar.x() - i11) + i10;
        int i12 = (int) (j10 >> 32);
        int i13 = i12 - i11;
        if (xVar == xVar2) {
            Integer numValueOf = Integer.valueOf(iT);
            Integer numValueOf2 = Integer.valueOf(iX);
            if (tVar.t() < 0) {
                i13 = 0;
            }
            sequenceC = SequencesKt.C(numValueOf, numValueOf2, Integer.valueOf(i13));
        } else {
            Integer numValueOf3 = Integer.valueOf(iX);
            Integer numValueOf4 = Integer.valueOf(iT);
            if (tVar.x() <= i12) {
                i13 = 0;
            }
            sequenceC = SequencesKt.C(numValueOf3, numValueOf4, Integer.valueOf(i13));
        }
        Iterator it = sequenceC.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            int iIntValue = ((Number) next).intValue();
            if (iIntValue >= 0 && iIntValue + i11 <= i12) {
                break;
            }
        }
        Integer num = (Integer) next;
        if (num != null) {
            iX = num.intValue();
        }
        int iMax = Math.max(tVar.j() + iF83, iF8);
        int i14 = (int) (j11 & 4294967295L);
        int iB = (tVar.B() - i14) + iF83;
        int iB2 = (tVar.B() - (i14 / 2)) + iF83;
        int i15 = (int) (j10 & 4294967295L);
        Iterator it2 = SequencesKt.C(Integer.valueOf(iMax), Integer.valueOf(iB), Integer.valueOf(iB2), Integer.valueOf((i15 - i14) - iF8)).iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            int iIntValue2 = ((Number) next2).intValue();
            if (iIntValue2 >= iF8 && iIntValue2 + i14 <= i15 - iF8) {
                obj = next2;
                break;
            }
        }
        Integer num2 = (Integer) obj;
        if (num2 != null) {
            iB = num2.intValue();
        }
        this.f20082c.invoke(tVar, new androidx.compose.ui.unit.t(iX, iB, i11 + iX, i14 + iB));
        return (((long) iX) << 32) | (((long) iB) & 4294967295L);
    }

    public final long d() {
        return this.f20080a;
    }

    @qd.l
    public final androidx.compose.ui.unit.e e() {
        return this.f20081b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z9)) {
            return false;
        }
        z9 z9Var = (z9) obj;
        return androidx.compose.ui.unit.k.h(this.f20080a, z9Var.f20080a) && Intrinsics.g(this.f20081b, z9Var.f20081b) && Intrinsics.g(this.f20082c, z9Var.f20082c);
    }

    @qd.l
    public final Function2<androidx.compose.ui.unit.t, androidx.compose.ui.unit.t, Unit> f() {
        return this.f20082c;
    }

    @qd.l
    public final z9 g(long j10, @qd.l androidx.compose.ui.unit.e eVar, @qd.l Function2<? super androidx.compose.ui.unit.t, ? super androidx.compose.ui.unit.t, Unit> function2) {
        return new z9(j10, eVar, function2);
    }

    public int hashCode() {
        return this.f20082c.hashCode() + ((this.f20081b.hashCode() + (Long.hashCode(this.f20080a) * 31)) * 31);
    }

    public final long i() {
        return this.f20080a;
    }

    @qd.l
    public final androidx.compose.ui.unit.e j() {
        return this.f20081b;
    }

    @qd.l
    public final Function2<androidx.compose.ui.unit.t, androidx.compose.ui.unit.t, Unit> k() {
        return this.f20082c;
    }

    @qd.l
    public String toString() {
        return "DropdownMenuPositionProvider(contentOffset=" + ((Object) androidx.compose.ui.unit.k.q(this.f20080a)) + ", density=" + this.f20081b + ", onPositionCalculated=" + this.f20082c + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    private z9(long j10, androidx.compose.ui.unit.e eVar, Function2<? super androidx.compose.ui.unit.t, ? super androidx.compose.ui.unit.t, Unit> function2) {
        this.f20080a = j10;
        this.f20081b = eVar;
        this.f20082c = function2;
    }

    public /* synthetic */ z9(long j10, androidx.compose.ui.unit.e eVar, Function2 function2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, eVar, (i10 & 4) != 0 ? new y9() : function2);
    }
}