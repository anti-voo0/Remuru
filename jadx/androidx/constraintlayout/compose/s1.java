package androidx.constraintlayout.compose;

import androidx.compose.material3.ob;
import androidx.compose.ui.layout.t2;
import androidx.constraintlayout.core.widgets.analyzer.b;
import androidx.constraintlayout.core.widgets.e;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Measurer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u000b\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006JO\u0010\u0013\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0019\u001a\u00020\u0018*\b\u0012\u0004\u0012\u00020\t0\u00152\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\"\u0010 \u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002ø\u0001\u0000¢\u0006\u0004\b \u0010!J'\u0010&\u001a\u00020$2\u0006\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020\t2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u00182\b\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0018H\u0016¢\u0006\u0004\b.\u0010/JR\u0010<\u001a\u00020;2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u0002022\f\u00106\u001a\b\u0012\u0004\u0012\u000205042\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u000208072\u0006\u0010:\u001a\u00020\tø\u0001\u0000¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0018H\u0000¢\u0006\u0004\b>\u0010/J\u001a\u0010?\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001dH\u0004ø\u0001\u0000¢\u0006\u0004\b?\u0010@J3\u0010B\u001a\u00020\u0018*\u00020A2\f\u00106\u001a\b\u0012\u0004\u0012\u000205042\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020807¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u0018H\u0016¢\u0006\u0004\bD\u0010/R\u0016\u0010F\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010ER$\u0010K\u001a\u0004\u0018\u00010*8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bD\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010-R\u001a\u0010P\u001a\u00020L8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b(\u0010M\u001a\u0004\bN\u0010OR.\u0010V\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u000208078\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b,\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR&\u0010W\u001a\u0014\u0012\u0004\u0012\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0015078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010QR&\u0010Z\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020X078\u0004X\u0084\u0004¢\u0006\f\n\u0004\b.\u0010Q\u001a\u0004\bY\u0010SR\u001a\u0010_\u001a\u00020[8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0019\u0010\\\u001a\u0004\b]\u0010^R\u0014\u0010b\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010c\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010aR\"\u0010j\u001a\u00020d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\b`\u0010g\"\u0004\bh\u0010iR\u0011\u0010m\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bk\u0010lR\u0011\u0010n\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\be\u0010l\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006o"}, d2 = {"Landroidx/constraintlayout/compose/s1;", "Landroidx/constraintlayout/core/widgets/analyzer/b$b;", "Landroidx/constraintlayout/compose/l0;", "Landroidx/compose/ui/unit/e;", "density", "<init>", "(Landroidx/compose/ui/unit/e;)V", "Landroidx/constraintlayout/core/widgets/e$b;", "dimensionBehaviour", "", "dimension", "matchConstraintDefaultDimension", "measureStrategy", "", "otherDimensionResolved", "currentDimensionResolved", "rootMaxConstraint", "", "outConstraints", "q", "(Landroidx/constraintlayout/core/widgets/e$b;IIIZZI[I)Z", "", "Landroidx/constraintlayout/core/widgets/analyzer/b$a;", "measure", "", "g", "([Ljava/lang/Integer;Landroidx/constraintlayout/core/widgets/analyzer/b$a;)V", "Landroidx/constraintlayout/core/widgets/e;", "constraintWidget", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/collection/k0;", "p", "(Landroidx/constraintlayout/core/widgets/e;J)J", "startX", "startY", "", "args", "a", "(IILjava/lang/String;)Ljava/lang/String;", "c", "(Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$a;)V", "Landroidx/constraintlayout/compose/o1;", "layoutReceiver", "d", "(Landroidx/constraintlayout/compose/o1;)V", "f", "()V", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/constraintlayout/compose/a0;", "constraintSet", "", "Landroidx/compose/ui/layout/e1;", "measurables", "", "Landroidx/compose/ui/layout/t2;", "placeableMap", "optimizationLevel", "Landroidx/compose/ui/unit/v;", "s", "(JLandroidx/compose/ui/unit/x;Landroidx/constraintlayout/compose/a0;Ljava/util/List;Ljava/util/Map;I)J", "t", "e", "(J)V", "Landroidx/compose/ui/layout/t2$a;", "r", "(Landroidx/compose/ui/layout/t2$a;Ljava/util/List;Ljava/util/Map;)V", "b", "Ljava/lang/String;", "computedLayoutResult", "Landroidx/constraintlayout/compose/o1;", "l", "()Landroidx/constraintlayout/compose/o1;", "v", "layoutInformationReceiver", "Landroidx/constraintlayout/core/widgets/f;", "Landroidx/constraintlayout/core/widgets/f;", "n", "()Landroidx/constraintlayout/core/widgets/f;", "root", "Ljava/util/Map;", "m", "()Ljava/util/Map;", "w", "(Ljava/util/Map;)V", "placeables", "lastMeasures", "Landroidx/constraintlayout/core/state/v;", "i", "frameCache", "Landroidx/constraintlayout/compose/x2;", "Landroidx/constraintlayout/compose/x2;", "o", "()Landroidx/constraintlayout/compose/x2;", "state", "h", "[I", "widthConstraintsHolder", "heightConstraintsHolder", "", "j", "F", "()F", "u", "(F)V", "forcedScaleFactor", "k", "()I", "layoutCurrentWidth", "layoutCurrentHeight", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@PublishedApi
@SourceDebugExtension({"SMAP\nMeasurer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Measurer.kt\nandroidx/constraintlayout/compose/Measurer2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,527:1\n1#2:528\n361#3,7:529\n33#4,6:536\n33#4,6:542\n*S KotlinDebug\n*F\n+ 1 Measurer.kt\nandroidx/constraintlayout/compose/Measurer2\n*L\n215#1:529,7\n458#1:536,6\n465#1:542,6\n*E\n"})
public class s1 implements b.InterfaceC0316b, l0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f38321k = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private String f38322a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private o1 f38323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.constraintlayout.core.widgets.f f38324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private Map<androidx.compose.ui.layout.e1, androidx.compose.ui.layout.t2> f38325d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Map<String, Integer[]> f38326e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final Map<String, androidx.constraintlayout.core.state.v> f38327f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final x2 f38328g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final int[] f38329h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final int[] f38330i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f38331j;

    /* JADX INFO: compiled from: Measurer.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f38332a;

        static {
            int[] iArr = new int[e.b.values().length];
            try {
                iArr[e.b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e.b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[e.b.MATCH_CONSTRAINT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[e.b.MATCH_PARENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f38332a = iArr;
        }
    }

    public s1(@qd.l androidx.compose.ui.unit.e eVar) {
        androidx.constraintlayout.core.widgets.f fVar = new androidx.constraintlayout.core.widgets.f(0, 0);
        fVar.V2(this);
        this.f38324c = fVar;
        this.f38325d = new LinkedHashMap();
        this.f38326e = new LinkedHashMap();
        this.f38327f = new LinkedHashMap();
        this.f38328g = new x2(eVar);
        this.f38329h = new int[2];
        this.f38330i = new int[2];
        this.f38331j = Float.NaN;
    }

    private final void g(Integer[] numArr, b.a aVar) {
        numArr[0] = Integer.valueOf(aVar.f39850e);
        numArr[1] = Integer.valueOf(aVar.f39851f);
        numArr[2] = Integer.valueOf(aVar.f39852g);
    }

    private final long p(androidx.constraintlayout.core.widgets.e eVar, long j10) {
        Object objW = eVar.w();
        int i10 = 0;
        if (!(eVar instanceof androidx.constraintlayout.core.widgets.n)) {
            if (!(objW instanceof androidx.compose.ui.layout.e1)) {
                return androidx.collection.k0.d(0, 0);
            }
            androidx.compose.ui.layout.t2 t2VarZ0 = ((androidx.compose.ui.layout.e1) objW).Z0(j10);
            this.f38325d.put((androidx.compose.ui.layout.e1) objW, t2VarZ0);
            return androidx.collection.k0.d(t2VarZ0.w1(), t2VarZ0.t1());
        }
        int i11 = androidx.compose.ui.unit.c.n(j10) ? 1073741824 : androidx.compose.ui.unit.c.j(j10) ? Integer.MIN_VALUE : 0;
        if (androidx.compose.ui.unit.c.l(j10)) {
            i10 = 1073741824;
        } else if (androidx.compose.ui.unit.c.i(j10)) {
            i10 = Integer.MIN_VALUE;
        }
        androidx.constraintlayout.core.widgets.n nVar = (androidx.constraintlayout.core.widgets.n) eVar;
        nVar.w2(i11, androidx.compose.ui.unit.c.p(j10), i10, androidx.compose.ui.unit.c.o(j10));
        return androidx.collection.k0.d(nVar.r2(), nVar.q2());
    }

    private final boolean q(e.b bVar, int i10, int i11, int i12, boolean z10, boolean z11, int i13, int[] iArr) {
        int i14 = a.f38332a[bVar.ordinal()];
        if (i14 == 1) {
            iArr[0] = i10;
            iArr[1] = i10;
            return false;
        }
        if (i14 == 2) {
            iArr[0] = 0;
            iArr[1] = i13;
            return true;
        }
        if (i14 == 3) {
            boolean z12 = z11 || ((i12 == b.a.f39844l || i12 == b.a.f39845m) && (i12 == b.a.f39845m || i11 != 1 || z10));
            iArr[0] = z12 ? i10 : 0;
            if (!z12) {
                i10 = i13;
            }
            iArr[1] = i10;
            return !z12;
        }
        if (i14 == 4) {
            iArr[0] = i13;
            iArr[1] = i13;
            return false;
        }
        throw new IllegalStateException((bVar + " is not supported").toString());
    }

    @Override // androidx.constraintlayout.compose.l0
    @qd.l
    public String a(int i10, int i11, @qd.l String str) {
        return c3.j(this.f38324c, this.f38328g, i10, i11, str);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.b.InterfaceC0316b
    public void b() {
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009f  */
    @Override // androidx.constraintlayout.core.widgets.analyzer.b.InterfaceC0316b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c(@qd.l androidx.constraintlayout.core.widgets.e eVar, @qd.l b.a aVar) {
        boolean z10;
        String str = eVar.f40023o;
        Integer[] numArr = this.f38326e.get(str);
        q(aVar.f39846a, aVar.f39848c, eVar.f40039w, aVar.f39855j, (numArr != null ? numArr[1].intValue() : 0) == eVar.D(), eVar.G0(), androidx.compose.ui.unit.c.p(this.f38328g.W()), this.f38329h);
        q(aVar.f39847b, aVar.f39849d, eVar.f40041x, aVar.f39855j, (numArr != null ? numArr[0].intValue() : 0) == eVar.m0(), eVar.H0(), androidx.compose.ui.unit.c.o(this.f38328g.W()), this.f38330i);
        int[] iArr = this.f38329h;
        int i10 = iArr[0];
        int i11 = iArr[1];
        int[] iArr2 = this.f38330i;
        long jA = androidx.compose.ui.unit.d.a(i10, i11, iArr2[0], iArr2[1]);
        int i12 = aVar.f39855j;
        if (i12 == b.a.f39844l || i12 == b.a.f39845m) {
            long jP = p(eVar, jA);
            eVar.O1(false);
            int i13 = (int) (jP >> 32);
            Integer numValueOf = Integer.valueOf(i13);
            int i14 = eVar.f40045z;
            Integer numValueOf2 = Integer.valueOf(i14);
            if (i14 <= 0) {
                numValueOf2 = null;
            }
            int i15 = eVar.A;
            int iIntValue = ((Number) RangesKt.M(numValueOf, numValueOf2, i15 > 0 ? Integer.valueOf(i15) : null)).intValue();
            int i16 = (int) (jP & 4294967295L);
            Integer numValueOf3 = Integer.valueOf(i16);
            int i17 = eVar.C;
            Integer numValueOf4 = Integer.valueOf(i17);
            if (i17 <= 0) {
                numValueOf4 = null;
            }
            int i18 = eVar.D;
            int iIntValue2 = ((Number) RangesKt.M(numValueOf3, numValueOf4, i18 > 0 ? Integer.valueOf(i18) : null)).intValue();
            if (iIntValue != i13) {
                jA = androidx.compose.ui.unit.d.a(iIntValue, iIntValue, androidx.compose.ui.unit.c.q(jA), androidx.compose.ui.unit.c.o(jA));
                z10 = true;
            } else {
                z10 = false;
            }
            if (iIntValue2 != i16) {
                jA = androidx.compose.ui.unit.d.a(androidx.compose.ui.unit.c.r(jA), androidx.compose.ui.unit.c.p(jA), iIntValue2, iIntValue2);
                z10 = true;
            }
            if (z10) {
                p(eVar, jA);
                eVar.O1(false);
            }
        } else {
            e.b bVar = aVar.f39846a;
            e.b bVar2 = e.b.MATCH_CONSTRAINT;
            if (bVar != bVar2 || eVar.f40039w != 0 || aVar.f39847b != bVar2 || eVar.f40041x != 0) {
            }
        }
        androidx.compose.ui.layout.t2 t2Var = this.f38325d.get(eVar.w());
        aVar.f39850e = t2Var != null ? t2Var.w1() : eVar.m0();
        aVar.f39851f = t2Var != null ? t2Var.t1() : eVar.D();
        int iL = (t2Var == null || !this.f38328g.y(eVar)) ? Integer.MIN_VALUE : t2Var.L(androidx.compose.ui.layout.b.a());
        aVar.f39853h = iL != Integer.MIN_VALUE;
        aVar.f39852g = iL;
        Map<String, Integer[]> map = this.f38326e;
        Integer[] numArr2 = map.get(str);
        if (numArr2 == null) {
            numArr2 = new Integer[]{0, 0, Integer.MIN_VALUE};
            map.put(str, numArr2);
        }
        g(numArr2, aVar);
        aVar.f39854i = (aVar.f39850e == aVar.f39848c && aVar.f39851f == aVar.f39849d) ? false : true;
    }

    public final void d(@qd.m o1 o1Var) {
        this.f38323b = o1Var;
        if (o1Var != null) {
            o1Var.e(this.f38322a);
        }
    }

    protected final void e(long j10) {
        this.f38324c.d2(androidx.compose.ui.unit.c.p(j10));
        this.f38324c.z1(androidx.compose.ui.unit.c.o(j10));
        this.f38331j = Float.NaN;
        o1 o1Var = this.f38323b;
        if (o1Var != null && o1Var.z() != Integer.MIN_VALUE) {
            o1 o1Var2 = this.f38323b;
            Intrinsics.m(o1Var2);
            int iZ = o1Var2.z();
            if (iZ > this.f38324c.m0()) {
                this.f38331j = this.f38324c.m0() / iZ;
            } else {
                this.f38331j = 1.0f;
            }
            this.f38324c.d2(iZ);
        }
        o1 o1Var3 = this.f38323b;
        if (o1Var3 == null || o1Var3.q() == Integer.MIN_VALUE) {
            return;
        }
        o1 o1Var4 = this.f38323b;
        Intrinsics.m(o1Var4);
        int iQ = o1Var4.q();
        if (Float.isNaN(this.f38331j)) {
            this.f38331j = 1.0f;
        }
        float fD = iQ > this.f38324c.D() ? this.f38324c.D() / iQ : 1.0f;
        if (fD < this.f38331j) {
            this.f38331j = fD;
        }
        this.f38324c.z1(iQ);
    }

    public void f() {
        androidx.constraintlayout.core.widgets.e eVar;
        StringBuilder sbA = ob.a("{   root: {interpolated: { left:  0,  top:  0,");
        sbA.append("  right:   " + this.f38324c.m0() + " ,");
        sbA.append("  bottom:  " + this.f38324c.D() + " ,");
        sbA.append(" } }");
        ArrayList<androidx.constraintlayout.core.widgets.e> arrayListM2 = this.f38324c.m2();
        int size = arrayListM2.size();
        int i10 = 0;
        while (i10 < size) {
            androidx.constraintlayout.core.widgets.e eVar2 = arrayListM2.get(i10);
            i10++;
            androidx.constraintlayout.core.widgets.e eVar3 = eVar2;
            Object objW = eVar3.w();
            if (objW instanceof androidx.compose.ui.layout.e1) {
                androidx.constraintlayout.core.state.v vVar = null;
                if (eVar3.f40023o == null) {
                    androidx.compose.ui.layout.e1 e1Var = (androidx.compose.ui.layout.e1) objW;
                    Object objA = androidx.compose.ui.layout.n0.a(e1Var);
                    if (objA == null) {
                        objA = y.a(e1Var);
                    }
                    eVar3.f40023o = objA != null ? objA.toString() : null;
                }
                androidx.constraintlayout.core.state.v vVar2 = this.f38327f.get(t1.a((androidx.compose.ui.layout.e1) objW));
                if (vVar2 != null && (eVar = vVar2.f39776a) != null) {
                    vVar = eVar.f40021n;
                }
                if (vVar != null) {
                    sbA.append(" " + eVar3.f40023o + ": {");
                    sbA.append(" interpolated : ");
                    vVar.v(sbA, true);
                    sbA.append("}, ");
                }
            } else if (eVar3 instanceof androidx.constraintlayout.core.widgets.h) {
                sbA.append(" " + eVar3.f40023o + ": {");
                androidx.constraintlayout.core.widgets.h hVar = (androidx.constraintlayout.core.widgets.h) eVar3;
                if (hVar.o2() == 0) {
                    sbA.append(" type: 'hGuideline', ");
                } else {
                    sbA.append(" type: 'vGuideline', ");
                }
                sbA.append(" interpolated: ");
                sbA.append(" { left: " + hVar.o0() + ", top: " + hVar.p0() + ", right: " + (hVar.m0() + hVar.o0()) + ", bottom: " + (hVar.D() + hVar.p0()) + " }");
                sbA.append("}, ");
            }
        }
        sbA.append(" }");
        String string = sbA.toString();
        this.f38322a = string;
        o1 o1Var = this.f38323b;
        if (o1Var != null) {
            o1Var.e(string);
        }
    }

    public final float h() {
        return this.f38331j;
    }

    @qd.l
    protected final Map<String, androidx.constraintlayout.core.state.v> i() {
        return this.f38327f;
    }

    public final int j() {
        return this.f38324c.D();
    }

    public final int k() {
        return this.f38324c.m0();
    }

    @qd.m
    protected final o1 l() {
        return this.f38323b;
    }

    @qd.l
    protected final Map<androidx.compose.ui.layout.e1, androidx.compose.ui.layout.t2> m() {
        return this.f38325d;
    }

    @qd.l
    protected final androidx.constraintlayout.core.widgets.f n() {
        return this.f38324c;
    }

    @qd.l
    protected final x2 o() {
        return this.f38328g;
    }

    public final void r(@qd.l t2.a aVar, @qd.l List<? extends androidx.compose.ui.layout.e1> list, @qd.l Map<androidx.compose.ui.layout.e1, androidx.compose.ui.layout.t2> map) {
        androidx.compose.ui.layout.t2 t2Var;
        t2.a aVar2;
        this.f38325d = map;
        int i10 = 0;
        if (this.f38327f.isEmpty()) {
            ArrayList<androidx.constraintlayout.core.widgets.e> arrayListM2 = this.f38324c.m2();
            int size = arrayListM2.size();
            for (int i11 = 0; i11 < size; i11++) {
                androidx.constraintlayout.core.widgets.e eVar = arrayListM2.get(i11);
                Object objW = eVar.w();
                if (objW instanceof androidx.compose.ui.layout.e1) {
                    this.f38327f.put(t1.a((androidx.compose.ui.layout.e1) objW), new androidx.constraintlayout.core.state.v(eVar.f40021n.E()));
                }
            }
        }
        int size2 = list.size();
        while (i10 < size2) {
            androidx.compose.ui.layout.e1 e1Var = list.get(i10);
            androidx.constraintlayout.core.state.v vVar = this.f38327f.get(t1.a(e1Var));
            if (vVar == null || (t2Var = this.f38325d.get(e1Var)) == null) {
                aVar2 = aVar;
            } else {
                aVar2 = aVar;
                u.D(aVar2, t2Var, vVar, 0L, 4, null);
            }
            i10++;
            aVar = aVar2;
        }
        o1 o1Var = this.f38323b;
        if ((o1Var != null ? o1Var.t() : null) == n1.BOUNDS) {
            f();
        }
    }

    public final long s(long j10, @qd.l androidx.compose.ui.unit.x xVar, @qd.l a0 a0Var, @qd.l List<? extends androidx.compose.ui.layout.e1> list, @qd.l Map<androidx.compose.ui.layout.e1, androidx.compose.ui.layout.t2> map, int i10) {
        androidx.constraintlayout.core.state.e eVarS;
        androidx.constraintlayout.core.state.e eVarS2;
        this.f38325d = map;
        if (list.isEmpty()) {
            return androidx.compose.ui.unit.w.a(androidx.compose.ui.unit.c.r(j10), androidx.compose.ui.unit.c.q(j10));
        }
        x2 x2Var = this.f38328g;
        if (androidx.compose.ui.unit.c.n(j10)) {
            eVarS = androidx.constraintlayout.core.state.e.k(androidx.compose.ui.unit.c.p(j10));
        } else {
            eVarS = androidx.constraintlayout.core.state.e.s();
            eVarS.z(androidx.compose.ui.unit.c.r(j10));
        }
        x2Var.L(eVarS);
        x2 x2Var2 = this.f38328g;
        if (androidx.compose.ui.unit.c.l(j10)) {
            eVarS2 = androidx.constraintlayout.core.state.e.k(androidx.compose.ui.unit.c.o(j10));
        } else {
            eVarS2 = androidx.constraintlayout.core.state.e.s();
            eVarS2.z(androidx.compose.ui.unit.c.q(j10));
        }
        x2Var2.H(eVarS2);
        this.f38328g.f39704f.Y().j(this.f38328g, this.f38324c, 0);
        this.f38328g.f39704f.G().j(this.f38328g, this.f38324c, 1);
        this.f38328g.Y(j10);
        this.f38328g.J(xVar == androidx.compose.ui.unit.x.Rtl);
        t();
        if (a0Var.m(list)) {
            this.f38328g.D();
            a0Var.a(this.f38328g, list);
            u.w(this.f38328g, list);
            this.f38328g.a(this.f38324c);
        } else {
            u.w(this.f38328g, list);
        }
        e(j10);
        this.f38324c.b3();
        this.f38324c.W2(i10);
        androidx.constraintlayout.core.widgets.f fVar = this.f38324c;
        fVar.R2(fVar.I2(), 0, 0, 0, 0, 0, 0, 0, 0);
        return androidx.compose.ui.unit.w.a(this.f38324c.m0(), this.f38324c.D());
    }

    public final void t() {
        this.f38325d.clear();
        this.f38326e.clear();
        this.f38327f.clear();
    }

    public final void u(float f10) {
        this.f38331j = f10;
    }

    protected final void v(@qd.m o1 o1Var) {
        this.f38323b = o1Var;
    }

    protected final void w(@qd.l Map<androidx.compose.ui.layout.e1, androidx.compose.ui.layout.t2> map) {
        this.f38325d = map;
    }
}