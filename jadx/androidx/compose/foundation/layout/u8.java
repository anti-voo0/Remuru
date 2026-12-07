package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FlexBox.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\b\u001a\u00020\u0004*\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u000eJ\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u000eJ\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001f\u001a\u00020\f2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001bH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010\u000eJ\u0017\u0010#\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b#\u0010\u0016J\u0017\u0010$\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b$\u0010\u0016J\u001f\u0010'\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0004H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020)H\u0000¢\u0006\u0004\b+\u0010,J\u001d\u00101\u001a\u00020\f2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\u001d¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u001d¢\u0006\u0004\b5\u00104J\u000f\u00107\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108R\u0016\u0010;\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R(\u0010@\u001a\u0004\u0018\u00010\u00172\b\u0010\u000b\u001a\u0004\u0018\u00010\u00178\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R(\u0010F\u001a\u0004\u0018\u00010A2\b\u0010\u000b\u001a\u0004\u0018\u00010A8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER$\u00100\u001a\u00020/2\u0006\u0010\u000b\u001a\u00020/8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\"\u0010O\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u00104\"\u0004\bN\u0010\u000eR\"\u0010S\u001a\u00020\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bP\u0010L\u001a\u0004\bQ\u00104\"\u0004\bR\u0010\u000eR\"\u0010W\u001a\u00020\u00118\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bT\u0010L\u001a\u0004\bU\u00104\"\u0004\bV\u0010\u000eR\"\u0010[\u001a\u00020\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bX\u0010L\u001a\u0004\bY\u00104\"\u0004\bZ\u0010\u000eR\"\u0010_\u001a\u00020!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\\\u0010L\u001a\u0004\b]\u00104\"\u0004\b^\u0010\u000eR\"\u0010d\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bI\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010\u0016R\"\u0010h\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\be\u0010`\u001a\u0004\bf\u0010b\"\u0004\bg\u0010\u0016R\u0014\u0010.\u001a\u00020i8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010bR\u0014\u0010k\u001a\u00020i8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bj\u0010bR\u0012\u0010o\u001a\u00020l8Æ\u0002¢\u0006\u0006\u001a\u0004\bm\u0010nR\u0012\u0010q\u001a\u00020l8Æ\u0002¢\u0006\u0006\u001a\u0004\bp\u0010nR\u0012\u0010s\u001a\u00020l8Æ\u0002¢\u0006\u0006\u001a\u0004\br\u0010nR\u0012\u0010u\u001a\u00020l8Æ\u0002¢\u0006\u0006\u001a\u0004\bt\u0010n¨\u0006v"}, d2 = {"Landroidx/compose/foundation/layout/u8;", "Landroidx/compose/foundation/layout/d3;", "<init>", "()V", "Landroidx/compose/ui/unit/i;", "Landroidx/compose/ui/unit/a0;", "i0", "(F)J", "H", "(J)F", "Landroidx/compose/foundation/layout/m3;", "value", "", "N2", "(I)V", "Landroidx/compose/foundation/layout/p3;", "r8", "Landroidx/compose/foundation/layout/n3;", "o2", "Landroidx/compose/foundation/layout/x2;", "X4", "g0", "(F)V", "Landroidx/compose/ui/layout/a;", "alignmentLine", "M9", "(Landroidx/compose/ui/layout/a;)V", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/j1;", "", "alignmentLineBlock", "i6", "(Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/foundation/layout/w2;", "S2", "p0", "a0", "row", "column", "v0", "(FF)V", "Landroidx/compose/ui/layout/t2;", "placeable", "L", "(Landroidx/compose/ui/layout/t2;)I", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/unit/c;", "constraints", "j0", "(Landroidx/compose/ui/unit/e;J)V", "h0", "()I", "w", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/compose/ui/unit/e;", "_density", "b", "Landroidx/compose/ui/layout/a;", "O", "()Landroidx/compose/ui/layout/a;", "baselineAlignmentLine", "Landroidx/compose/foundation/layout/i;", "c", "Landroidx/compose/foundation/layout/i;", "M", "()Landroidx/compose/foundation/layout/i;", "baselineAlignmentBlock", "d", "J", "j", "()J", "e", "I", "S", "t0", "direction", "f", "Z", "y0", "wrap", "g", "W", "w0", "justifyContent", "h", "G", "q0", "alignItems", "i", "z", "l0", "alignContent", "F", "Y", "()F", "x0", "rowGap", "k", "P", "r0", "columnGap", "", "s0", "fontScale", "", "c0", "()Z", "isHorizontal", "e0", "isWrapEnabled", "b0", "isCrossAxisReverse", "T", "hasBaseline", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nFlexBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlexBox.kt\nandroidx/compose/foundation/layout/ResolvedFlexBoxConfig\n+ 2 FlexBox.kt\nandroidx/compose/foundation/layout/FlexDirection$Companion\n+ 3 FlexBox.kt\nandroidx/compose/foundation/layout/FlexWrap$Companion\n+ 4 FlexBox.kt\nandroidx/compose/foundation/layout/FlexJustifyContent$Companion\n+ 5 FlexBox.kt\nandroidx/compose/foundation/layout/FlexAlignItems$Companion\n+ 6 FlexBox.kt\nandroidx/compose/foundation/layout/FlexAlignContent$Companion\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2499:1\n2050#1:2531\n2050#1:2534\n1304#2:2500\n1304#2:2510\n1304#2:2517\n1322#2:2518\n1304#2:2532\n1322#2:2533\n1304#2:2535\n1322#2:2536\n1359#3:2501\n1359#3:2511\n1367#3,10:2519\n1376#3:2529\n1579#4:2502\n1579#4:2512\n1404#5:2503\n1423#5:2508\n1423#5:2509\n1404#5:2513\n1423#5:2530\n1512#6:2504\n1512#6:2514\n118#7:2505\n118#7:2506\n118#7:2515\n118#7:2516\n1#8:2507\n*S KotlinDebug\n*F\n+ 1 FlexBox.kt\nandroidx/compose/foundation/layout/ResolvedFlexBoxConfig\n*L\n2062#1:2531\n2065#1:2534\n1946#1:2500\n2038#1:2510\n2050#1:2517\n2050#1:2518\n2062#1:2532\n2062#1:2533\n2065#1:2535\n2065#1:2536\n1948#1:2501\n2039#1:2511\n2053#1:2519,10\n2056#1:2529\n1950#1:2502\n2040#1:2512\n1952#1:2503\n1982#1:2508\n1988#1:2509\n2041#1:2513\n2059#1:2530\n1954#1:2504\n2042#1:2514\n1956#1:2505\n1958#1:2506\n2043#1:2515\n2044#1:2516\n*E\n"})
public final class u8 implements d3 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f10505l = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.layout.a f10507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private i f10508c;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f10515j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f10516k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.unit.e f10506a = e3.e();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f10509d = androidx.compose.ui.unit.d.b(0, 0, 0, 0, 15, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10510e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f10511f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f10512g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f10513h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f10514i = 0;

    public u8() {
        float f10 = 0;
        this.f10515j = f10;
        this.f10516k = f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int o(Function1 function1, androidx.compose.ui.layout.j1 j1Var) {
        return ((Number) function1.invoke(j1Var)).intValue();
    }

    public final int G() {
        return this.f10513h;
    }

    @Override // androidx.compose.ui.unit.o
    public float H(long j10) {
        return this.f10506a.H(j10);
    }

    public final int L(@qd.l androidx.compose.ui.layout.t2 t2Var) {
        i iVar = this.f10508c;
        if (iVar != null) {
            Intrinsics.m(iVar);
            return iVar.a(t2Var);
        }
        androidx.compose.ui.layout.a aVar = this.f10507b;
        if (aVar == null) {
            int iL = t2Var.L(androidx.compose.ui.layout.b.a());
            return iL != Integer.MIN_VALUE ? iL : t2Var.t1();
        }
        Intrinsics.m(aVar);
        int iL2 = t2Var.L(aVar);
        if (iL2 != Integer.MIN_VALUE) {
            return iL2;
        }
        androidx.compose.ui.layout.a aVar2 = this.f10507b;
        Intrinsics.m(aVar2);
        return aVar2 instanceof androidx.compose.ui.layout.t3 ? t2Var.w1() : t2Var.t1();
    }

    @qd.m
    public final i M() {
        return this.f10508c;
    }

    @Override // androidx.compose.foundation.layout.d3
    public void M9(@qd.l androidx.compose.ui.layout.a aVar) {
        this.f10513h = 4;
        this.f10507b = aVar;
        this.f10508c = null;
    }

    @Override // androidx.compose.foundation.layout.d3
    public void N2(int i10) {
        this.f10510e = i10;
    }

    @qd.m
    public final androidx.compose.ui.layout.a O() {
        return this.f10507b;
    }

    public final float P() {
        return this.f10516k;
    }

    public final int S() {
        return this.f10510e;
    }

    @Override // androidx.compose.foundation.layout.d3
    public void S2(int i10) {
        this.f10514i = i10;
    }

    public final boolean T() {
        return this.f10513h == 4;
    }

    public final int W() {
        return this.f10512g;
    }

    @Override // androidx.compose.foundation.layout.d3
    public void X4(int i10) {
        this.f10513h = i10;
    }

    public final float Y() {
        return this.f10515j;
    }

    public final int Z() {
        return this.f10511f;
    }

    @Override // androidx.compose.ui.unit.e
    public float a() {
        return this.f10506a.a();
    }

    @Override // androidx.compose.foundation.layout.d3
    public void a0(float f10) {
        this.f10516k = f10;
    }

    public final boolean b0() {
        return this.f10511f == 2;
    }

    public final boolean c0() {
        int i10 = this.f10510e;
        return i10 == 0 || i10 == 2;
    }

    public final boolean e0() {
        int i10 = this.f10511f;
        return i10 == 1 || i10 == 2;
    }

    @Override // androidx.compose.foundation.layout.d3
    public void g0(float f10) {
        this.f10515j = f10;
        this.f10516k = f10;
    }

    public final int h0() {
        int i10 = this.f10510e;
        return f8((i10 == 0 || i10 == 2) ? this.f10516k : this.f10515j);
    }

    @Override // androidx.compose.ui.unit.o
    public long i0(float f10) {
        return this.f10506a.i0(f10);
    }

    @Override // androidx.compose.foundation.layout.d3
    public void i6(@qd.l final Function1<? super androidx.compose.ui.layout.j1, Integer> function1) {
        this.f10513h = 4;
        this.f10507b = null;
        this.f10508c = new i() { // from class: androidx.compose.foundation.layout.t8
            @Override // androidx.compose.foundation.layout.i
            public final int a(androidx.compose.ui.layout.j1 j1Var) {
                return u8.o(function1, j1Var);
            }
        };
    }

    @Override // androidx.compose.foundation.layout.d3
    public long j() {
        return this.f10509d;
    }

    public final void j0(@qd.l androidx.compose.ui.unit.e eVar, long j10) {
        this.f10506a = eVar;
        this.f10509d = j10;
        this.f10510e = 0;
        this.f10511f = 0;
        this.f10512g = 0;
        this.f10513h = 0;
        this.f10514i = 0;
        float f10 = 0;
        this.f10515j = f10;
        this.f10516k = f10;
        this.f10507b = null;
        this.f10508c = null;
    }

    public final void l0(int i10) {
        this.f10514i = i10;
    }

    @Override // androidx.compose.foundation.layout.d3
    public void o2(int i10) {
        this.f10512g = i10;
    }

    @Override // androidx.compose.foundation.layout.d3
    public void p0(float f10) {
        this.f10515j = f10;
    }

    public final void q0(int i10) {
        this.f10513h = i10;
    }

    public final void r0(float f10) {
        this.f10516k = f10;
    }

    @Override // androidx.compose.foundation.layout.d3
    public void r8(int i10) {
        this.f10511f = i10;
    }

    @Override // androidx.compose.ui.unit.o
    public float s0() {
        return this.f10506a.s0();
    }

    public final void t0(int i10) {
        this.f10510e = i10;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("\n        FlexBoxConfig(\n            direction = ");
        sb2.append((Object) m3.f(this.f10510e));
        sb2.append(",\n            wrap = ");
        sb2.append((Object) p3.f(this.f10511f));
        sb2.append(",\n            justifyContent = ");
        sb2.append((Object) n3.f(this.f10512g));
        sb2.append(",\n            alignItems = ");
        sb2.append((Object) x2.f(this.f10513h));
        sb2.append(",\n            alignContent = ");
        sb2.append((Object) w2.f(this.f10514i));
        sb2.append(",\n            rowGap = ");
        androidx.compose.foundation.j1.a(this.f10515j, sb2, ",\n            columnGap = ");
        sb2.append((Object) androidx.compose.ui.unit.i.s(this.f10516k));
        sb2.append("\n        )\n    ");
        return StringsKt.v(sb2.toString());
    }

    @Override // androidx.compose.foundation.layout.d3
    public void v0(float f10, float f11) {
        this.f10515j = f10;
        this.f10516k = f11;
    }

    public final int w() {
        int i10 = this.f10510e;
        return f8((i10 == 0 || i10 == 2) ? this.f10515j : this.f10516k);
    }

    public final void w0(int i10) {
        this.f10512g = i10;
    }

    public final void x0(float f10) {
        this.f10515j = f10;
    }

    public final void y0(int i10) {
        this.f10511f = i10;
    }

    public final int z() {
        return this.f10514i;
    }
}