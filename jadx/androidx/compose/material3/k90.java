package androidx.compose.material3;

import androidx.compose.material3.t80;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Tooltip.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0015J%\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0015J-\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u001e\u0010\u001d¨\u0006\u001f"}, d2 = {"Landroidx/compose/material3/k90;", "Landroidx/compose/ui/window/v;", "Landroidx/compose/material3/t80;", "type", "", "tooltipAnchorSpacing", "<init>", "(IILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/unit/t;", "anchorBounds", "Landroidx/compose/ui/unit/v;", "windowSize", "Landroidx/compose/ui/unit/x;", "layoutDirection", "popupContentSize", "Landroidx/compose/ui/unit/r;", "a", "(Landroidx/compose/ui/unit/t;JLandroidx/compose/ui/unit/x;J)J", "g", "(Landroidx/compose/ui/unit/t;J)J", "h", "(Landroidx/compose/ui/unit/t;JJ)J", "b", "c", "i", "(Landroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/t;JJ)J", "d", "I", "f", "()I", "e", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipPositionProviderImpl\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,1654:1\n54#2:1655\n59#2:1657\n54#2:1661\n54#2:1663\n59#2:1665\n54#2:1669\n54#2:1671\n54#2:1673\n59#2:1675\n54#2:1679\n54#2:1681\n54#2:1683\n59#2:1685\n59#2:1687\n85#3:1656\n90#3:1658\n80#3:1660\n85#3:1662\n85#3:1664\n90#3:1666\n80#3:1668\n85#3:1670\n85#3:1672\n85#3:1674\n90#3:1676\n80#3:1678\n85#3:1680\n85#3:1682\n85#3:1684\n90#3:1686\n90#3:1688\n80#3:1690\n32#4:1659\n32#4:1667\n32#4:1677\n32#4:1689\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipPositionProviderImpl\n*L\n1027#1:1655\n1036#1:1657\n1051#1:1661\n1054#1:1663\n1058#1:1665\n1071#1:1669\n1077#1:1671\n1080#1:1673\n1086#1:1675\n1100#1:1679\n1106#1:1681\n1109#1:1683\n1116#1:1685\n1117#1:1687\n1027#1:1656\n1036#1:1658\n1037#1:1660\n1051#1:1662\n1054#1:1664\n1058#1:1666\n1059#1:1668\n1071#1:1670\n1077#1:1672\n1080#1:1674\n1086#1:1676\n1088#1:1678\n1100#1:1680\n1106#1:1682\n1109#1:1684\n1116#1:1686\n1117#1:1688\n1119#1:1690\n1037#1:1659\n1059#1:1667\n1088#1:1677\n1119#1:1689\n*E\n"})
final class k90 implements androidx.compose.ui.window.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f24276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f24277b;

    public /* synthetic */ k90(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11);
    }

    @Override // androidx.compose.ui.window.v
    public long a(@qd.l androidx.compose.ui.unit.t tVar, long j10, @qd.l androidx.compose.ui.unit.x xVar, long j11) {
        int i10 = this.f24276a;
        t80.a aVar = t80.f27559b;
        aVar.getClass();
        if (i10 == t80.f27562e) {
            return g(tVar, j11);
        }
        aVar.getClass();
        if (i10 == t80.f27563f) {
            return h(tVar, j11, j10);
        }
        aVar.getClass();
        if (i10 == t80.f27560c) {
            return b(tVar, j11, j10);
        }
        aVar.getClass();
        if (i10 == t80.f27561d) {
            return c(tVar, j11, j10);
        }
        aVar.getClass();
        if (i10 == t80.f27564g) {
            return i(xVar, tVar, j11, j10);
        }
        aVar.getClass();
        return i10 == t80.f27565h ? d(xVar, tVar, j11, j10) : b(tVar, j11, j10);
    }

    public final long b(@qd.l androidx.compose.ui.unit.t tVar, long j10, long j11) {
        int i10 = (int) (j10 >> 32);
        int iA = androidx.appcompat.widget.a.a(tVar.G(), i10, 2, tVar.t());
        if (iA < 0) {
            iA = tVar.t();
        } else if (iA + i10 > ((int) (j11 >> 32))) {
            iA = tVar.x() - i10;
        }
        int iB = (tVar.B() - ((int) (j10 & 4294967295L))) - this.f24277b;
        if (iB < 0) {
            iB = tVar.j() + this.f24277b;
        }
        return (((long) iA) << 32) | (((long) iB) & 4294967295L);
    }

    public final long c(@qd.l androidx.compose.ui.unit.t tVar, long j10, long j11) {
        int i10 = (int) (j10 >> 32);
        int iA = androidx.appcompat.widget.a.a(tVar.G(), i10, 2, tVar.t());
        if (iA < 0) {
            iA = tVar.t();
        } else if (iA + i10 > ((int) (j11 >> 32))) {
            iA = tVar.x() - i10;
        }
        int iJ = tVar.j() + this.f24277b;
        int i11 = (int) (j10 & 4294967295L);
        if (iJ + i11 > ((int) (j11 & 4294967295L))) {
            iJ = (tVar.B() - i11) - this.f24277b;
        }
        return (((long) iA) << 32) | (((long) iJ) & 4294967295L);
    }

    public final long d(@qd.l androidx.compose.ui.unit.x xVar, @qd.l androidx.compose.ui.unit.t tVar, long j10, long j11) {
        return xVar == androidx.compose.ui.unit.x.Ltr ? h(tVar, j10, j11) : g(tVar, j10);
    }

    public final int e() {
        return this.f24277b;
    }

    public final int f() {
        return this.f24276a;
    }

    public final long g(@qd.l androidx.compose.ui.unit.t tVar, long j10) {
        int iT = tVar.t() - (((int) (j10 >> 32)) + this.f24277b);
        if (iT < 0) {
            iT = tVar.x() + this.f24277b;
        }
        return (((long) iT) << 32) | (((long) (((tVar.j() + tVar.B()) - ((int) (j10 & 4294967295L))) / 2)) & 4294967295L);
    }

    public final long h(@qd.l androidx.compose.ui.unit.t tVar, long j10, long j11) {
        int iX = tVar.x() + this.f24277b;
        int i10 = (int) (j10 >> 32);
        if (iX + i10 > ((int) (j11 >> 32))) {
            iX = tVar.t() - (i10 + this.f24277b);
        }
        return (((long) iX) << 32) | (4294967295L & ((long) (((tVar.j() + tVar.B()) - ((int) (j10 & 4294967295L))) / 2)));
    }

    public final long i(@qd.l androidx.compose.ui.unit.x xVar, @qd.l androidx.compose.ui.unit.t tVar, long j10, long j11) {
        return xVar == androidx.compose.ui.unit.x.Ltr ? g(tVar, j10) : h(tVar, j10, j11);
    }

    private k90(int i10, int i11) {
        this.f24276a = i10;
        this.f24277b = i11;
    }
}