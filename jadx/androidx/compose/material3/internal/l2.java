package androidx.compose.material3.internal;

import androidx.compose.material3.ck;
import androidx.compose.material3.internal.a3;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MenuPosition.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0081\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u00128\b\u0002\u0010\u000f\u001a2\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\b¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0018\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ@\u0010 \u001a2\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\bHÆ\u0003¢\u0006\u0004\b \u0010!Jh\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u000628\b\u0002\u0010\u000f\u001a2\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\bHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b'\u0010\u001fJ\u001a\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010(HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010-\u001a\u0004\b.\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u0010\u001fRG\u0010\u000f\u001a2\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\b8\u0006¢\u0006\f\n\u0004\b\u001a\u00105\u001a\u0004\b6\u0010!R\u0014\u00109\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u00108R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00108R\u0014\u0010;\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00108R\u0014\u0010<\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00108R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010A\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010?R\u0014\u0010B\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010?R\u0014\u0010C\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010?R\u0014\u0010D\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010?¨\u0006E"}, d2 = {"Landroidx/compose/material3/internal/l2;", "Landroidx/compose/ui/window/v;", "Landroidx/compose/ui/unit/k;", "contentOffset", "Landroidx/compose/ui/unit/e;", "density", "", "verticalMargin", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/t;", "Lkotlin/ParameterName;", "name", "anchorBounds", "menuBounds", "", "onPositionCalculated", "<init>", "(JLandroidx/compose/ui/unit/e;ILkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/unit/v;", "windowSize", "Landroidx/compose/ui/unit/x;", "layoutDirection", "popupContentSize", "Landroidx/compose/ui/unit/r;", "a", "(Landroidx/compose/ui/unit/t;JLandroidx/compose/ui/unit/x;J)J", "d", "()J", "e", "()Landroidx/compose/ui/unit/e;", "f", "()I", "g", "()Lkotlin/jvm/functions/Function2;", "h", "(JLandroidx/compose/ui/unit/e;ILkotlin/jvm/functions/Function2;)Landroidx/compose/material3/internal/l2;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "j", "b", "Landroidx/compose/ui/unit/e;", "k", "c", "I", "m", "Lkotlin/jvm/functions/Function2;", "l", "Landroidx/compose/material3/internal/a3$a;", "Landroidx/compose/material3/internal/a3$a;", "startToAnchorStart", "endToAnchorEnd", "leftToWindowLeft", "rightToWindowRight", "Landroidx/compose/material3/internal/a3$b;", "i", "Landroidx/compose/material3/internal/a3$b;", "topToAnchorBottom", "bottomToAnchorTop", "centerToAnchorTop", "topToWindowTop", "bottomToWindowBottom", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenuPosition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuPosition.kt\nandroidx/compose/material3/internal/DropdownMenuPositionProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,394:1\n1#2:395\n54#3:396\n54#3:398\n54#3:400\n59#3:402\n59#3:404\n59#3:406\n85#4:397\n85#4:399\n85#4:401\n90#4:403\n90#4:405\n90#4:407\n80#4:409\n32#5:408\n*S KotlinDebug\n*F\n+ 1 MenuPosition.kt\nandroidx/compose/material3/internal/DropdownMenuPositionProvider\n*L\n333#1:396\n345#1:398\n350#1:400\n362#1:402\n374#1:404\n379#1:406\n333#1:397\n345#1:399\n350#1:401\n362#1:403\n374#1:405\n379#1:407\n386#1:409\n386#1:408\n*E\n"})
public final class l2 implements androidx.compose.ui.window.v {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f23330n = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f23331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.unit.e f23332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f23333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Function2<androidx.compose.ui.unit.t, androidx.compose.ui.unit.t, Unit> f23334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final a3.a f23335e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final a3.a f23336f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final a3.a f23337g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final a3.a f23338h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final a3.b f23339i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final a3.b f23340j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final a3.b f23341k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final a3.b f23342l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final a3.b f23343m;

    public /* synthetic */ l2(long j10, androidx.compose.ui.unit.e eVar, int i10, Function2 function2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, eVar, i10, function2);
    }

    public static Unit b(androidx.compose.ui.unit.t tVar, androidx.compose.ui.unit.t tVar2) {
        return Unit.f107790a;
    }

    private static final Unit c(androidx.compose.ui.unit.t tVar, androidx.compose.ui.unit.t tVar2) {
        return Unit.f107790a;
    }

    public static l2 i(l2 l2Var, long j10, androidx.compose.ui.unit.e eVar, int i10, Function2 function2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j10 = l2Var.f23331a;
        }
        long j11 = j10;
        if ((i11 & 2) != 0) {
            eVar = l2Var.f23332b;
        }
        androidx.compose.ui.unit.e eVar2 = eVar;
        if ((i11 & 4) != 0) {
            i10 = l2Var.f23333c;
        }
        int i12 = i10;
        if ((i11 & 8) != 0) {
            function2 = l2Var.f23334d;
        }
        l2Var.getClass();
        return new l2(j11, eVar2, i12, function2);
    }

    @Override // androidx.compose.ui.window.v
    public long a(@qd.l androidx.compose.ui.unit.t tVar, long j10, @qd.l androidx.compose.ui.unit.x xVar, long j11) {
        androidx.compose.ui.unit.t tVar2;
        long j12;
        char c10;
        int iA;
        char c11;
        int i10;
        int i11;
        char c12 = 3;
        a3.a aVar = this.f23335e;
        a3.a aVar2 = this.f23336f;
        long jO = tVar.o();
        char c13 = StringUtil.SPACE;
        int i12 = (int) (j10 >> 32);
        List listQ = CollectionsKt.Q(aVar, aVar2, ((int) (jO >> 32)) < i12 / 2 ? this.f23337g : this.f23338h);
        int size = listQ.size();
        int i13 = 0;
        while (true) {
            if (i13 >= size) {
                tVar2 = tVar;
                j12 = j10;
                c10 = c12;
                iA = 0;
                break;
            }
            a3.a aVar3 = (a3.a) listQ.get(i13);
            int i14 = (int) (j11 >> 32);
            int i15 = size;
            c10 = c12;
            j12 = j10;
            int i16 = i13;
            tVar2 = tVar;
            iA = aVar3.a(tVar2, j12, i14, xVar);
            if (i16 == CollectionsKt.L(listQ) || (iA >= 0 && i14 + iA <= i12)) {
                break;
            }
            i13 = i16 + 1;
            size = i15;
            c12 = c10;
        }
        a3.b bVar = this.f23339i;
        a3.b bVar2 = this.f23340j;
        a3.b bVar3 = this.f23341k;
        int i17 = (int) (j12 & 4294967295L);
        a3.b bVar4 = ((int) (tVar2.o() & 4294967295L)) < i17 / 2 ? this.f23342l : this.f23343m;
        a3.b[] bVarArr = new a3.b[4];
        bVarArr[0] = bVar;
        bVarArr[1] = bVar2;
        bVarArr[2] = bVar3;
        bVarArr[c10] = bVar4;
        List listQ2 = CollectionsKt.Q(bVarArr);
        int size2 = listQ2.size();
        int i18 = 0;
        while (i18 < size2) {
            c11 = c13;
            int i19 = (int) (j11 & 4294967295L);
            int iA2 = ((a3.b) listQ2.get(i18)).a(tVar2, j12, i19);
            if (i18 == CollectionsKt.L(listQ2) || (iA2 >= (i11 = this.f23333c) && i19 + iA2 <= i17 - i11)) {
                i10 = iA2;
                break;
            }
            i18++;
            c13 = c11;
        }
        c11 = c13;
        i10 = 0;
        long j13 = (((long) iA) << c11) | (((long) i10) & 4294967295L);
        this.f23334d.invoke(tVar2, androidx.compose.ui.unit.u.b(j13, j11));
        return j13;
    }

    public final long d() {
        return this.f23331a;
    }

    @qd.l
    public final androidx.compose.ui.unit.e e() {
        return this.f23332b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l2)) {
            return false;
        }
        l2 l2Var = (l2) obj;
        return androidx.compose.ui.unit.k.h(this.f23331a, l2Var.f23331a) && Intrinsics.g(this.f23332b, l2Var.f23332b) && this.f23333c == l2Var.f23333c && Intrinsics.g(this.f23334d, l2Var.f23334d);
    }

    public final int f() {
        return this.f23333c;
    }

    @qd.l
    public final Function2<androidx.compose.ui.unit.t, androidx.compose.ui.unit.t, Unit> g() {
        return this.f23334d;
    }

    @qd.l
    public final l2 h(long j10, @qd.l androidx.compose.ui.unit.e eVar, int i10, @qd.l Function2<? super androidx.compose.ui.unit.t, ? super androidx.compose.ui.unit.t, Unit> function2) {
        return new l2(j10, eVar, i10, function2);
    }

    public int hashCode() {
        return this.f23334d.hashCode() + androidx.compose.animation.core.r1.a(this.f23333c, (this.f23332b.hashCode() + (Long.hashCode(this.f23331a) * 31)) * 31, 31);
    }

    public final long j() {
        return this.f23331a;
    }

    @qd.l
    public final androidx.compose.ui.unit.e k() {
        return this.f23332b;
    }

    @qd.l
    public final Function2<androidx.compose.ui.unit.t, androidx.compose.ui.unit.t, Unit> l() {
        return this.f23334d;
    }

    public final int m() {
        return this.f23333c;
    }

    @qd.l
    public String toString() {
        return "DropdownMenuPositionProvider(contentOffset=" + ((Object) androidx.compose.ui.unit.k.q(this.f23331a)) + ", density=" + this.f23332b + ", verticalMargin=" + this.f23333c + ", onPositionCalculated=" + this.f23334d + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    private l2(long j10, androidx.compose.ui.unit.e eVar, int i10, Function2<? super androidx.compose.ui.unit.t, ? super androidx.compose.ui.unit.t, Unit> function2) {
        this.f23331a = j10;
        this.f23332b = eVar;
        this.f23333c = i10;
        this.f23334d = function2;
        int iF8 = eVar.f8(androidx.compose.ui.unit.k.j(j10));
        a3 a3Var = a3.f23030a;
        this.f23335e = a3Var.m(iF8);
        this.f23336f = a3Var.g(iF8);
        this.f23337g = a3Var.i(0);
        this.f23338h = a3Var.k(0);
        int iF82 = eVar.f8(androidx.compose.ui.unit.k.l(j10));
        this.f23339i = a3Var.o(iF82);
        this.f23340j = a3Var.a(iF82);
        this.f23341k = a3Var.e(iF82);
        this.f23342l = a3Var.q(i10);
        this.f23343m = a3Var.c(i10);
    }

    public /* synthetic */ l2(long j10, androidx.compose.ui.unit.e eVar, int i10, Function2 function2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, eVar, (i11 & 4) != 0 ? eVar.f8(ck.n()) : i10, (i11 & 8) != 0 ? new k2() : function2);
    }
}