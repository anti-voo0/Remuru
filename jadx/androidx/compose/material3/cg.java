package androidx.compose.material3;

import androidx.compose.material3.internal.a3;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ExposedDropdownMenu.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u00128\b\u0002\u0010\u0010\u001a2\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00070\n¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001f\u001a\u0004\b&\u0010!RG\u0010\u0010\u001a2\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00070\n8\u0006¢\u0006\f\n\u0004\b$\u0010'\u001a\u0004\b(\u0010)R\u0014\u0010,\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010+R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010+R\u0014\u0010.\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010+R\u0014\u00100\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010+R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00106\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00103R\u0014\u00108\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00103R\u0014\u0010:\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00103¨\u0006;"}, d2 = {"Landroidx/compose/material3/cg;", "Landroidx/compose/ui/window/v;", "Landroidx/compose/ui/unit/e;", "density", "", "topWindowInsets", "Landroidx/compose/runtime/d9;", "", "keyboardSignalState", "verticalMargin", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/t;", "Lkotlin/ParameterName;", "name", "anchorBounds", "menuBounds", "onPositionCalculated", "<init>", "(Landroidx/compose/ui/unit/e;ILandroidx/compose/runtime/d9;ILkotlin/jvm/functions/Function2;)V", "Landroidx/compose/ui/unit/v;", "windowSize", "Landroidx/compose/ui/unit/x;", "layoutDirection", "popupContentSize", "Landroidx/compose/ui/unit/r;", "a", "(Landroidx/compose/ui/unit/t;JLandroidx/compose/ui/unit/x;J)J", "Landroidx/compose/ui/unit/e;", "d", "()Landroidx/compose/ui/unit/e;", "b", "I", "g", "()I", "c", "Landroidx/compose/runtime/d9;", "e", "()Landroidx/compose/runtime/d9;", "h", "Lkotlin/jvm/functions/Function2;", "f", "()Lkotlin/jvm/functions/Function2;", "Landroidx/compose/material3/internal/a3$a;", "Landroidx/compose/material3/internal/a3$a;", "startToAnchorStart", "endToAnchorEnd", "leftToWindowLeft", "i", "rightToWindowRight", "Landroidx/compose/material3/internal/a3$b;", "j", "Landroidx/compose/material3/internal/a3$b;", "topToAnchorBottom", "k", "bottomToAnchorTop", "l", "topToWindowTop", "m", "bottomToWindowBottom", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExposedDropdownMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material3/ExposedDropdownMenuPositionProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 6 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,1537:1\n1#2:1538\n54#3:1539\n59#3:1541\n54#3:1545\n54#3:1547\n54#3:1549\n59#3:1551\n59#3:1553\n59#3:1555\n85#4:1540\n90#4:1542\n80#4:1544\n85#4:1546\n85#4:1548\n85#4:1550\n90#4:1552\n90#4:1554\n90#4:1556\n80#4:1558\n30#5:1543\n32#6:1557\n*S KotlinDebug\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material3/ExposedDropdownMenuPositionProvider\n*L\n1313#1:1539\n1313#1:1541\n1319#1:1545\n1331#1:1547\n1336#1:1549\n1347#1:1551\n1359#1:1553\n1363#1:1555\n1313#1:1540\n1313#1:1542\n1313#1:1544\n1319#1:1546\n1331#1:1548\n1336#1:1550\n1347#1:1552\n1359#1:1554\n1363#1:1556\n1370#1:1558\n1313#1:1543\n1370#1:1557\n*E\n"})
public final class cg implements androidx.compose.ui.window.v {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f21131n = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.unit.e f21132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f21133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final androidx.compose.runtime.d9<Unit> f21134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f21135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Function2<androidx.compose.ui.unit.t, androidx.compose.ui.unit.t, Unit> f21136e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final a3.a f21137f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final a3.a f21138g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final a3.a f21139h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final a3.a f21140i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final a3.b f21141j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final a3.b f21142k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final a3.b f21143l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final a3.b f21144m;

    /* JADX WARN: Multi-variable type inference failed */
    public cg(@qd.l androidx.compose.ui.unit.e eVar, int i10, @qd.m androidx.compose.runtime.d9<Unit> d9Var, int i11, @qd.l Function2<? super androidx.compose.ui.unit.t, ? super androidx.compose.ui.unit.t, Unit> function2) {
        this.f21132a = eVar;
        this.f21133b = i10;
        this.f21134c = d9Var;
        this.f21135d = i11;
        this.f21136e = function2;
        androidx.compose.material3.internal.a3 a3Var = androidx.compose.material3.internal.a3.f23030a;
        this.f21137f = androidx.compose.material3.internal.a3.n(a3Var, 0, 1, null);
        this.f21138g = androidx.compose.material3.internal.a3.h(a3Var, 0, 1, null);
        this.f21139h = androidx.compose.material3.internal.a3.j(a3Var, 0, 1, null);
        this.f21140i = androidx.compose.material3.internal.a3.l(a3Var, 0, 1, null);
        this.f21141j = androidx.compose.material3.internal.a3.p(a3Var, 0, 1, null);
        this.f21142k = androidx.compose.material3.internal.a3.b(a3Var, 0, 1, null);
        this.f21143l = a3Var.q(i11);
        this.f21144m = a3Var.c(i11);
    }

    public static Unit b(androidx.compose.ui.unit.t tVar, androidx.compose.ui.unit.t tVar2) {
        return Unit.f107790a;
    }

    private static final Unit c(androidx.compose.ui.unit.t tVar, androidx.compose.ui.unit.t tVar2) {
        return Unit.f107790a;
    }

    @Override // androidx.compose.ui.window.v
    public long a(@qd.l androidx.compose.ui.unit.t tVar, long j10, @qd.l androidx.compose.ui.unit.x xVar, long j11) {
        androidx.compose.ui.unit.t tVar2;
        char c10;
        char c11;
        int iA;
        int iA2;
        char c12 = 2;
        androidx.compose.runtime.d9<Unit> d9Var = this.f21134c;
        if (d9Var != null) {
            d9Var.getValue();
        }
        char c13 = StringUtil.SPACE;
        long j12 = (((long) ((int) (j10 >> 32))) << 32) | (((long) (((int) (j10 & 4294967295L)) + this.f21133b)) & 4294967295L);
        int i10 = (int) (j12 >> 32);
        List listQ = CollectionsKt.Q(this.f21137f, this.f21138g, ((int) (tVar.o() >> 32)) < i10 / 2 ? this.f21139h : this.f21140i);
        int size = listQ.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                tVar2 = tVar;
                c10 = c12;
                c11 = c13;
                iA = 0;
                break;
            }
            a3.a aVar = (a3.a) listQ.get(i11);
            c10 = c12;
            c11 = c13;
            int i12 = (int) (j11 >> c11);
            int i13 = size;
            int i14 = i11;
            tVar2 = tVar;
            iA = aVar.a(tVar2, j12, i12, xVar);
            if (i14 == CollectionsKt.L(listQ) || (iA >= 0 && iA + i12 <= i10)) {
                break;
            }
            i11 = i14 + 1;
            size = i13;
            c12 = c10;
            c13 = c11;
        }
        a3.b bVar = this.f21141j;
        a3.b bVar2 = this.f21142k;
        int i15 = (int) (j12 & 4294967295L);
        a3.b bVar3 = ((int) (tVar2.o() & 4294967295L)) < i15 / 2 ? this.f21143l : this.f21144m;
        a3.b[] bVarArr = new a3.b[3];
        bVarArr[0] = bVar;
        bVarArr[1] = bVar2;
        bVarArr[c10] = bVar3;
        List listQ2 = CollectionsKt.Q(bVarArr);
        int size2 = listQ2.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size2) {
                iA2 = 0;
                break;
            }
            int i17 = (int) (j11 & 4294967295L);
            iA2 = ((a3.b) listQ2.get(i16)).a(tVar2, j12, i17);
            if (i16 == CollectionsKt.L(listQ2) || (iA2 >= 0 && i17 + iA2 <= i15)) {
                break;
            }
            i16++;
        }
        long j13 = (((long) iA) << c11) | (((long) iA2) & 4294967295L);
        this.f21136e.invoke(tVar2, androidx.compose.ui.unit.u.b(j13, j11));
        return j13;
    }

    @qd.l
    public final androidx.compose.ui.unit.e d() {
        return this.f21132a;
    }

    @qd.m
    public final androidx.compose.runtime.d9<Unit> e() {
        return this.f21134c;
    }

    @qd.l
    public final Function2<androidx.compose.ui.unit.t, androidx.compose.ui.unit.t, Unit> f() {
        return this.f21136e;
    }

    public final int g() {
        return this.f21133b;
    }

    public final int h() {
        return this.f21135d;
    }

    public /* synthetic */ cg(androidx.compose.ui.unit.e eVar, int i10, androidx.compose.runtime.d9 d9Var, int i11, Function2 function2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, i10, (i12 & 4) != 0 ? null : d9Var, (i12 & 8) != 0 ? eVar.f8(ck.n()) : i11, (i12 & 16) != 0 ? new bg() : function2);
    }
}