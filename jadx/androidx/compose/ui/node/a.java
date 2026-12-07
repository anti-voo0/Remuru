package androidx.compose.ui.node;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LayoutNodeAlignmentLines.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010%\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u00020\b*\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H$¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0010J\u000f\u0010\u0017\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0017\u0010\u0010J\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u0010J\u001b\u0010\u001b\u001a\u00020\u0019*\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019H$¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\"\u0010(\u001a\u00020!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010+\u001a\u00020!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\r\u0010#\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R\"\u0010.\u001a\u00020!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010#\u001a\u0004\b,\u0010%\"\u0004\b-\u0010'R\"\u00102\u001a\u00020!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b/\u0010#\u001a\u0004\b0\u0010%\"\u0004\b1\u0010'R\"\u00105\u001a\u00020!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010#\u001a\u0004\b3\u0010%\"\u0004\b4\u0010'R\"\u00108\u001a\u00020!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b$\u0010#\u001a\u0004\b6\u0010%\"\u0004\b7\u0010'R\u0018\u00109\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001eR \u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010;R\u0014\u0010>\u001a\u00020!8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b=\u0010%R\u0014\u0010@\u001a\u00020!8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b?\u0010%R$\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u0011*\u00020\n8$X¤\u0004¢\u0006\u0006\u001a\u0004\b/\u0010A\u0082\u0001\u0002CD¨\u0006E"}, d2 = {"Landroidx/compose/ui/node/a;", "", "Landroidx/compose/ui/node/b;", "alignmentLinesOwner", "<init>", "(Landroidx/compose/ui/node/b;)V", "Landroidx/compose/ui/layout/a;", "alignmentLine", "", "initialPosition", "Landroidx/compose/ui/node/m1;", "initialCoordinator", "", "c", "(Landroidx/compose/ui/layout/a;ILandroidx/compose/ui/node/m1;)V", "s", "()V", "", "h", "()Ljava/util/Map;", "i", "(Landroidx/compose/ui/node/m1;Landroidx/compose/ui/layout/a;)I", "r", "t", "q", "Lo0/g;", "position", "d", "(Landroidx/compose/ui/node/m1;J)J", "a", "Landroidx/compose/ui/node/b;", "f", "()Landroidx/compose/ui/node/b;", "", "b", "Z", "g", "()Z", "u", "(Z)V", "dirty", "p", "z", "usedDuringParentMeasurement", "o", "y", "usedDuringParentLayout", "e", "j", "v", "previousUsedDuringParentLayout", "n", "x", "usedByModifierMeasurement", "m", "w", "usedByModifierLayout", "queryOwner", "", "Ljava/util/Map;", "alignmentLineMap", "k", "queried", "l", "required", "(Landroidx/compose/ui/node/m1;)Ljava/util/Map;", "alignmentLinesMap", "Landroidx/compose/ui/node/m0;", "Landroidx/compose/ui/node/t0;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLayoutNodeAlignmentLines.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNodeAlignmentLines.kt\nandroidx/compose/ui/node/AlignmentLines\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,228:1\n30#2:229\n30#2:233\n53#3,3:230\n53#3,3:234\n70#3:238\n60#3:241\n69#4:237\n65#4:240\n23#5:239\n23#5:242\n27#5:243\n*S KotlinDebug\n*F\n+ 1 LayoutNodeAlignmentLines.kt\nandroidx/compose/ui/node/AlignmentLines\n*L\n112#1:229\n120#1:233\n112#1:230,3\n120#1:234,3\n126#1:238\n128#1:241\n126#1:237\n128#1:240\n126#1:239\n128#1:242\n130#1:243\n*E\n"})
public abstract class a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f34485j = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final b f34486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f34487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f34488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f34489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f34490e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f34491f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f34492g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private b f34493h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final Map<androidx.compose.ui.layout.a, Integer> f34494i;

    /* JADX INFO: renamed from: androidx.compose.ui.node.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LayoutNodeAlignmentLines.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/b;", "childOwner", "", "d", "(Landroidx/compose/ui/node/b;)V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nLayoutNodeAlignmentLines.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNodeAlignmentLines.kt\nandroidx/compose/ui/node/AlignmentLines$recalculate$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,228:1\n216#2,2:229\n1869#3,2:231\n*S KotlinDebug\n*F\n+ 1 LayoutNodeAlignmentLines.kt\nandroidx/compose/ui/node/AlignmentLines$recalculate$1\n*L\n152#1:229,2\n159#1:231,2\n*E\n"})
    static final class C0253a extends Lambda implements Function1<b, Unit> {
        C0253a() {
            super(1);
        }

        public final void d(b bVar) {
            if (bVar.e0() == Integer.MAX_VALUE) {
                return;
            }
            if (bVar.w().g()) {
                bVar.H0();
            }
            Map map = bVar.w().f34494i;
            a aVar = a.this;
            for (Map.Entry entry : map.entrySet()) {
                aVar.c((androidx.compose.ui.layout.a) entry.getKey(), ((Number) entry.getValue()).intValue(), bVar.P0());
            }
            m1 m1VarY6 = bVar.P0().y6();
            Intrinsics.m(m1VarY6);
            while (!m1VarY6.equals(a.this.f().P0())) {
                Set<androidx.compose.ui.layout.a> setKeySet = a.this.e(m1VarY6).keySet();
                a aVar2 = a.this;
                for (androidx.compose.ui.layout.a aVar3 : setKeySet) {
                    aVar2.c(aVar3, aVar2.i(m1VarY6, aVar3), m1VarY6);
                }
                m1VarY6 = m1VarY6.y6();
                Intrinsics.m(m1VarY6);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(b bVar) {
            d(bVar);
            return Unit.f107790a;
        }
    }

    public /* synthetic */ a(b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(androidx.compose.ui.layout.a aVar, int i10, m1 m1Var) {
        long jD;
        float f10 = i10;
        long jFloatToRawIntBits = ((long) Float.floatToRawIntBits(f10)) << 32;
        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(f10)) & 4294967295L;
        loop0: while (true) {
            jD = jFloatToRawIntBits | jFloatToRawIntBits2;
            do {
                jD = d(m1Var, jD);
                m1Var = m1Var.y6();
                Intrinsics.m(m1Var);
                if (m1Var.equals(this.f34486a.P0())) {
                    break loop0;
                }
            } while (!e(m1Var).containsKey(aVar));
            float fI = i(m1Var, aVar);
            long jFloatToRawIntBits3 = Float.floatToRawIntBits(fI);
            long jFloatToRawIntBits4 = Float.floatToRawIntBits(fI);
            jFloatToRawIntBits = jFloatToRawIntBits3 << 32;
            jFloatToRawIntBits2 = jFloatToRawIntBits4 & 4294967295L;
        }
        int iRound = Math.round(aVar instanceof androidx.compose.ui.layout.u ? Float.intBitsToFloat((int) (jD & 4294967295L)) : Float.intBitsToFloat((int) (jD >> 32)));
        Map<androidx.compose.ui.layout.a, Integer> map = this.f34494i;
        if (map.containsKey(aVar)) {
            iRound = androidx.compose.ui.layout.b.c(aVar, ((Number) MapsKt.K(this.f34494i, aVar)).intValue(), iRound);
        }
        map.put(aVar, Integer.valueOf(iRound));
    }

    protected abstract long d(@qd.l m1 m1Var, long j10);

    @qd.l
    protected abstract Map<androidx.compose.ui.layout.a, Integer> e(@qd.l m1 m1Var);

    @qd.l
    public final b f() {
        return this.f34486a;
    }

    public final boolean g() {
        return this.f34487b;
    }

    @qd.l
    public final Map<androidx.compose.ui.layout.a, Integer> h() {
        return this.f34494i;
    }

    protected abstract int i(@qd.l m1 m1Var, @qd.l androidx.compose.ui.layout.a aVar);

    public final boolean j() {
        return this.f34490e;
    }

    public final boolean k() {
        return this.f34488c || this.f34490e || this.f34491f || this.f34492g;
    }

    public final boolean l() {
        s();
        return this.f34493h != null;
    }

    public final boolean m() {
        return this.f34492g;
    }

    public final boolean n() {
        return this.f34491f;
    }

    public final boolean o() {
        return this.f34489d;
    }

    public final boolean p() {
        return this.f34488c;
    }

    public final void q() {
        this.f34487b = true;
        b bVarY0 = this.f34486a.y0();
        if (bVarY0 == null) {
            return;
        }
        if (this.f34488c) {
            bVarY0.q0();
        } else if (this.f34490e || this.f34489d) {
            bVarY0.requestLayout();
        }
        if (this.f34491f) {
            this.f34486a.q0();
        }
        if (this.f34492g) {
            this.f34486a.requestLayout();
        }
        bVarY0.w().q();
    }

    public final void r() {
        this.f34494i.clear();
        this.f34486a.b1(new C0253a());
        this.f34494i.putAll(e(this.f34486a.P0()));
        this.f34487b = false;
    }

    public final void s() {
        b bVar;
        a aVarW;
        a aVarW2;
        if (k()) {
            bVar = this.f34486a;
        } else {
            b bVarY0 = this.f34486a.y0();
            if (bVarY0 == null) {
                return;
            }
            bVar = bVarY0.w().f34493h;
            if (bVar == null || !bVar.w().k()) {
                b bVar2 = this.f34493h;
                if (bVar2 == null || bVar2.w().k()) {
                    return;
                }
                b bVarY02 = bVar2.y0();
                if (bVarY02 != null && (aVarW2 = bVarY02.w()) != null) {
                    aVarW2.s();
                }
                b bVarY03 = bVar2.y0();
                bVar = (bVarY03 == null || (aVarW = bVarY03.w()) == null) ? null : aVarW.f34493h;
            }
        }
        this.f34493h = bVar;
    }

    public final void t() {
        this.f34487b = true;
        this.f34488c = false;
        this.f34490e = false;
        this.f34489d = false;
        this.f34491f = false;
        this.f34492g = false;
        this.f34493h = null;
    }

    public final void u(boolean z10) {
        this.f34487b = z10;
    }

    public final void v(boolean z10) {
        this.f34490e = z10;
    }

    public final void w(boolean z10) {
        this.f34492g = z10;
    }

    public final void x(boolean z10) {
        this.f34491f = z10;
    }

    public final void y(boolean z10) {
        this.f34489d = z10;
    }

    public final void z(boolean z10) {
        this.f34488c = z10;
    }

    private a(b bVar) {
        this.f34486a = bVar;
        this.f34487b = true;
        this.f34494i = new HashMap();
    }
}