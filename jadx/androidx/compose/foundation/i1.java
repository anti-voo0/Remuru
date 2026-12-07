package androidx.compose.foundation;

import androidx.compose.ui.graphics.drawscope.a;
import androidx.compose.ui.graphics.i2;
import androidx.compose.ui.graphics.y3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Border.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ3\u0010\u0014\u001a\u00020\u0013*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015JC\u0010\u001b\u001a\u00020\u0013*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001f\u001a\u00020\u001e*\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010%\u001a\u00020\u000f8\u0016X\u0096D¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010(\u001a\u00020\u000f8\u0016X\u0096D¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010$R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R*\u00104\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u00038\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R*\u0010\f\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u00058\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R*\u0010A\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u00078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0014\u0010E\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006F"}, d2 = {"Landroidx/compose/foundation/i1;", "Landroidx/compose/ui/node/m;", "Landroidx/compose/ui/node/k2;", "Landroidx/compose/ui/unit/i;", "widthParameter", "Landroidx/compose/ui/graphics/x1;", "brushParameter", "Landroidx/compose/ui/graphics/j5;", "shapeParameter", "<init>", "(FLandroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/draw/k;", "brush", "Landroidx/compose/ui/graphics/y3$a;", "outline", "", "fillArea", "", "strokeWidth", "Landroidx/compose/ui/draw/r;", "wc", "(Landroidx/compose/ui/draw/k;Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/y3$a;ZF)Landroidx/compose/ui/draw/r;", "Landroidx/compose/ui/graphics/y3$c;", "Lo0/g;", "topLeft", "Lo0/n;", "borderSize", "zc", "(Landroidx/compose/ui/draw/k;Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/y3$c;JJZF)Landroidx/compose/ui/draw/r;", "Landroidx/compose/ui/semantics/k0;", "", "w0", "(Landroidx/compose/ui/semantics/k0;)V", "s", "Z", "Ib", "()Z", "shouldAutoInvalidate", "t", "q6", "isImportantForBounds", "Landroidx/compose/foundation/z0;", "u", "Landroidx/compose/foundation/z0;", "borderCache", "value", "v", "F", "Dc", "()F", "Ec", "(F)V", "width", "w", "Landroidx/compose/ui/graphics/x1;", "u0", "()Landroidx/compose/ui/graphics/x1;", "g9", "(Landroidx/compose/ui/graphics/x1;)V", "x", "Landroidx/compose/ui/graphics/j5;", "w4", "()Landroidx/compose/ui/graphics/j5;", "Y4", "(Landroidx/compose/ui/graphics/j5;)V", "shape", "Landroidx/compose/ui/draw/i;", "y", "Landroidx/compose/ui/draw/i;", "drawWithCacheModifierNode", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nBorder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Border.kt\nandroidx/compose/foundation/BorderModifierNode\n+ 2 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Border.kt\nandroidx/compose/foundation/BorderCache\n+ 6 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 7 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScope\n+ 11 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 12 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 13 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 14 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n*L\n1#1,480:1\n57#2,6:481\n30#3:487\n80#4:488\n60#4:501\n70#4:505\n85#4:511\n90#4:513\n60#4:541\n70#4:544\n53#4,3:580\n60#4:584\n70#4:587\n53#4,3:589\n60#4:600\n60#4:603\n70#4:606\n377#5,11:489\n388#5:503\n389#5,4:506\n393#5,2:514\n391#5,6:516\n399#5,3:523\n404#5,2:535\n406#5:568\n407#5,2:577\n57#6:500\n61#6:504\n57#6:540\n61#6:543\n57#6:583\n61#6:586\n57#6:602\n61#6:605\n23#7:502\n23#7:542\n23#7:585\n23#7:601\n23#7:604\n23#7:607\n54#8:510\n59#8:512\n1#9:522\n536#10,9:526\n545#10,8:569\n120#11,3:537\n167#11,6:545\n249#11,14:551\n124#11,3:565\n120#11,7:592\n209#11:608\n249#11,14:609\n30#12:579\n33#13:588\n48#14:599\n*S KotlinDebug\n*F\n+ 1 Border.kt\nandroidx/compose/foundation/BorderModifierNode\n*L\n248#1:481,6\n248#1:487\n248#1:488\n255#1:501\n255#1:505\n255#1:511\n255#1:513\n270#1:541\n270#1:544\n177#1:580,3\n178#1:584\n178#1:587\n178#1:589,3\n311#1:600\n319#1:603\n320#1:606\n255#1:489,11\n255#1:503\n255#1:506,4\n255#1:514,2\n255#1:516,6\n255#1:523,3\n255#1:535,2\n255#1:568\n255#1:577,2\n255#1:500\n255#1:504\n270#1:540\n270#1:543\n178#1:583\n178#1:586\n319#1:602\n320#1:605\n255#1:502\n270#1:542\n178#1:585\n311#1:601\n319#1:604\n320#1:607\n255#1:510\n255#1:512\n255#1:522\n255#1:526,9\n255#1:569,8\n258#1:537,3\n270#1:545,6\n270#1:551,14\n258#1:565,3\n284#1:592,7\n316#1:608\n316#1:609,14\n177#1:579\n178#1:588\n311#1:599\n*E\n"})
public final class i1 extends androidx.compose.ui.node.m implements androidx.compose.ui.node.k2 {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f9562z = 8;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f9563s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f9564t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.m
    private z0 f9565u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f9566v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.graphics.x1 f9567w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.graphics.j5 f9568x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.draw.i f9569y;

    public /* synthetic */ i1(float f10, androidx.compose.ui.graphics.x1 x1Var, androidx.compose.ui.graphics.j5 j5Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, x1Var, j5Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Ac(boolean z10, androidx.compose.ui.graphics.x1 x1Var, long j10, float f10, float f11, long j11, long j12, androidx.compose.ui.graphics.drawscope.n nVar, androidx.compose.ui.graphics.drawscope.c cVar) {
        cVar.d6();
        if (z10) {
            androidx.compose.ui.graphics.drawscope.f.lb(cVar, x1Var, 0L, 0L, j10, 0.0f, null, null, 0, 246, null);
        } else if (Float.intBitsToFloat((int) (j10 >> 32)) < f10) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (cVar.e() >> 32)) - f11;
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (cVar.e() & 4294967295L)) - f11;
            androidx.compose.ui.graphics.g2.f32486b.getClass();
            int i10 = androidx.compose.ui.graphics.g2.f32487c;
            androidx.compose.ui.graphics.drawscope.d dVarJ5 = cVar.j5();
            long jE = dVarJ5.e();
            dVarJ5.g().I();
            try {
                dVarJ5.j().b(f11, f11, fIntBitsToFloat, fIntBitsToFloat2, i10);
                androidx.compose.ui.graphics.drawscope.f.lb(cVar, x1Var, 0L, 0L, j10, 0.0f, null, null, 0, 246, null);
            } finally {
                androidx.compose.animation.f1.a(dVarJ5, jE);
            }
        } else {
            androidx.compose.ui.graphics.drawscope.f.lb(cVar, x1Var, j11, j12, c1.f(j10, f10), 0.0f, nVar, null, 0, 208, null);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Bc(androidx.compose.ui.graphics.d4 d4Var, androidx.compose.ui.graphics.x1 x1Var, androidx.compose.ui.graphics.drawscope.c cVar) {
        cVar.d6();
        androidx.compose.ui.graphics.drawscope.f.Q4(cVar, d4Var, x1Var, 0.0f, null, null, 0, 60, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.draw.r Cc(i1 i1Var, androidx.compose.ui.draw.k kVar) {
        if (kVar.a() * i1Var.f9566v < 0.0f || o0.n.q(kVar.e()) <= 0.0f) {
            return c1.d(kVar);
        }
        float f10 = i1Var.f9566v;
        androidx.compose.ui.unit.i.f37235b.getClass();
        float f11 = 2;
        float fMin = Math.min(androidx.compose.ui.unit.i.l(f10, androidx.compose.ui.unit.i.f37236c) ? 1.0f : (float) Math.ceil(kVar.a() * i1Var.f9566v), (float) Math.ceil(o0.n.q(kVar.e()) / f11));
        float f12 = fMin / f11;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f12)) << 32) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L);
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (kVar.e() >> 32)) - fMin)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (kVar.e() & 4294967295L)) - fMin)) & 4294967295L);
        boolean z10 = f11 * fMin > o0.n.q(kVar.e());
        androidx.compose.ui.graphics.y3 y3VarA = i1Var.f9568x.a(kVar.e(), kVar.getLayoutDirection(), kVar);
        if (y3VarA instanceof y3.a) {
            return i1Var.wc(kVar, i1Var.f9567w, (y3.a) y3VarA, z10, fMin);
        }
        if (y3VarA instanceof y3.c) {
            return i1Var.zc(kVar, i1Var.f9567w, (y3.c) y3VarA, jFloatToRawIntBits, jFloatToRawIntBits2, z10, fMin);
        }
        if (y3VarA instanceof y3.b) {
            return c1.e(kVar, i1Var.f9567w, jFloatToRawIntBits, jFloatToRawIntBits2, z10, fMin);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:(6:(1:41)(22:33|(0)(1:39)|40|43|(1:45)|46|80|47|48|82|49|78|50|51|74|52|53|84|54|55|56|57)|84|54|55|56|57)|82|49|78|50|51|74|52|53) */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x02c2, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x02c3, code lost:
    
        r14 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x02c5, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x02c6, code lost:
    
        r14 = r8;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x015d  */
    /* JADX WARN: Type inference failed for: r11v2, types: [T, androidx.compose.ui.graphics.l3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final androidx.compose.ui.draw.r wc(androidx.compose.ui.draw.k kVar, final androidx.compose.ui.graphics.x1 x1Var, final y3.a aVar, boolean z10, float f10) throws Throwable {
        int i10;
        androidx.compose.ui.graphics.i2 i2VarD;
        boolean z11;
        z0 z0Var;
        Ref.ObjectRef objectRef;
        z0 z0Var2;
        androidx.compose.ui.graphics.drawscope.a aVar2;
        androidx.compose.ui.graphics.drawscope.a aVar3;
        float f11;
        float f12;
        float f13;
        androidx.compose.ui.graphics.drawscope.d dVarJ5;
        long j10;
        if (z10) {
            return kVar.O(new Function1() { // from class: androidx.compose.foundation.f1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return i1.xc(aVar, x1Var, (androidx.compose.ui.graphics.drawscope.c) obj);
                }
            });
        }
        if (x1Var instanceof androidx.compose.ui.graphics.l5) {
            androidx.compose.ui.graphics.m3.f32751b.getClass();
            i10 = androidx.compose.ui.graphics.m3.f32753d;
            i2VarD = i2.a.d(androidx.compose.ui.graphics.i2.f32542b, androidx.compose.ui.graphics.h2.w(((androidx.compose.ui.graphics.l5) x1Var).d(), 1.0f, 0.0f, 0.0f, 0.0f, 14, null), 0, 2, null);
        } else {
            androidx.compose.ui.graphics.m3.f32751b.getClass();
            i10 = androidx.compose.ui.graphics.m3.f32752c;
            i2VarD = null;
        }
        int i11 = i10;
        final o0.j bounds = aVar.b().getBounds();
        if (this.f9565u == null) {
            this.f9565u = new z0(null, null, null, null, 15, null);
        }
        z0 z0Var3 = this.f9565u;
        Intrinsics.m(z0Var3);
        androidx.compose.ui.graphics.d4 d4VarN = z0Var3.n();
        d4VarN.reset();
        androidx.compose.ui.graphics.d4.s(d4VarN, bounds, null, 2, null);
        androidx.compose.ui.graphics.d4 d4VarB = aVar.b();
        androidx.compose.ui.graphics.m4.f32758b.getClass();
        d4VarN.V(d4VarN, d4VarB, androidx.compose.ui.graphics.m4.f32759c);
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        final long jCeil = (((long) ((int) Math.ceil(bounds.x() - bounds.t()))) << 32) | (((long) ((int) Math.ceil(bounds.j() - bounds.B()))) & 4294967295L);
        z0 z0Var4 = this.f9565u;
        Intrinsics.m(z0Var4);
        androidx.compose.ui.graphics.l3 l3VarB = z0Var4.f16208a;
        androidx.compose.ui.graphics.z1 z1VarA = z0Var4.f16209b;
        androidx.compose.ui.graphics.m3 m3VarF = l3VarB != null ? androidx.compose.ui.graphics.m3.f(l3VarB.d()) : null;
        androidx.compose.ui.graphics.m3.f32751b.getClass();
        int i12 = androidx.compose.ui.graphics.m3.f32752c;
        if (m3VarF != null && m3VarF.m() == i12) {
            z11 = true;
        } else {
            if (!androidx.compose.ui.graphics.m3.h(i11, l3VarB != null ? androidx.compose.ui.graphics.m3.f(l3VarB.d()) : null)) {
                z11 = false;
            }
        }
        try {
            try {
                try {
                    if (l3VarB != null && z1VarA != null) {
                        z0Var = z0Var4;
                        if (Float.intBitsToFloat((int) (kVar.e() >> 32)) <= l3VarB.getWidth() && Float.intBitsToFloat((int) (kVar.e() & 4294967295L)) <= l3VarB.getHeight() && z11) {
                            objectRef = objectRef2;
                            z0Var2 = z0Var;
                        }
                        ?? r11 = l3VarB;
                        androidx.compose.ui.graphics.z1 z1Var = z1VarA;
                        aVar2 = z0Var2.f16210c;
                        if (aVar2 == null) {
                            aVar2 = new androidx.compose.ui.graphics.drawscope.a();
                            z0Var2.f16210c = aVar2;
                        }
                        aVar3 = aVar2;
                        long jH = androidx.compose.ui.unit.w.h(jCeil);
                        androidx.compose.ui.unit.x layoutDirection = kVar.getLayoutDirection();
                        a.C0233a c0233aS = aVar3.S();
                        androidx.compose.ui.unit.e eVarA = c0233aS.a();
                        final Ref.ObjectRef objectRef3 = objectRef;
                        androidx.compose.ui.unit.x xVarB = c0233aS.b();
                        androidx.compose.ui.graphics.z1 z1VarC = c0233aS.c();
                        long jD = c0233aS.d();
                        a.C0233a c0233aS2 = aVar3.S();
                        c0233aS2.l(kVar);
                        c0233aS2.m(layoutDirection);
                        c0233aS2.k(z1Var);
                        c0233aS2.n(jH);
                        z1Var.I();
                        androidx.compose.ui.graphics.h2.f32494b.getClass();
                        long j11 = androidx.compose.ui.graphics.h2.f32495c;
                        androidx.compose.ui.graphics.n1.f32781b.getClass();
                        androidx.compose.ui.graphics.drawscope.f.e5(aVar3, j11, 0L, jH, 0.0f, null, null, androidx.compose.ui.graphics.n1.f32782c, 58, null);
                        f11 = -bounds.t();
                        f12 = -bounds.B();
                        aVar3.j5().j().c(f11, f12);
                        androidx.compose.ui.graphics.drawscope.f.Q4(aVar3, aVar.b(), x1Var, 0.0f, new androidx.compose.ui.graphics.drawscope.n(f10 * 2, 0.0f, 0, 0, null, 30, null), null, 0, 52, null);
                        float f14 = 1;
                        float fIntBitsToFloat = (Float.intBitsToFloat((int) (aVar3.e() >> 32)) + f14) / Float.intBitsToFloat((int) (aVar3.e() >> 32));
                        float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (aVar3.e() & 4294967295L)) + f14) / Float.intBitsToFloat((int) (aVar3.e() & 4294967295L));
                        long jD0 = aVar3.d0();
                        dVarJ5 = aVar3.j5();
                        long jE = dVarJ5.e();
                        dVarJ5.g().I();
                        dVarJ5.j().g(fIntBitsToFloat, fIntBitsToFloat2, jD0);
                        final androidx.compose.ui.graphics.i2 i2Var = i2VarD;
                        j10 = jE;
                        androidx.compose.ui.graphics.drawscope.f.Q4(aVar3, d4VarN, x1Var, 0.0f, null, null, androidx.compose.ui.graphics.n1.f32782c, 28, null);
                        dVarJ5.g().x();
                        dVarJ5.h(j10);
                        aVar3.j5().j().c(-f11, -f12);
                        z1Var.x();
                        a.C0233a c0233aS3 = aVar3.S();
                        c0233aS3.l(eVarA);
                        c0233aS3.m(xVarB);
                        c0233aS3.k(z1VarC);
                        c0233aS3.n(jD);
                        r11.b();
                        objectRef3.f108336a = r11;
                        return kVar.O(new Function1() { // from class: androidx.compose.foundation.g1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return i1.yc(bounds, objectRef3, jCeil, i2Var, (androidx.compose.ui.graphics.drawscope.c) obj);
                            }
                        });
                    }
                    z0Var = z0Var4;
                    androidx.compose.ui.graphics.drawscope.f.Q4(aVar3, d4VarN, x1Var, 0.0f, null, null, androidx.compose.ui.graphics.n1.f32782c, 28, null);
                    dVarJ5.g().x();
                    dVarJ5.h(j10);
                    aVar3.j5().j().c(-f11, -f12);
                    z1Var.x();
                    a.C0233a c0233aS32 = aVar3.S();
                    c0233aS32.l(eVarA);
                    c0233aS32.m(xVarB);
                    c0233aS32.k(z1VarC);
                    c0233aS32.n(jD);
                    r11.b();
                    objectRef3.f108336a = r11;
                    return kVar.O(new Function1() { // from class: androidx.compose.foundation.g1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return i1.yc(bounds, objectRef3, jCeil, i2Var, (androidx.compose.ui.graphics.drawscope.c) obj);
                        }
                    });
                } catch (Throwable th) {
                    th = th;
                    f13 = f12;
                    try {
                        dVarJ5.g().x();
                        dVarJ5.h(j10);
                        throw th;
                    } catch (Throwable th2) {
                        th = th2;
                        aVar3.j5().j().c(-f11, -f13);
                        throw th;
                    }
                }
                androidx.compose.ui.graphics.drawscope.f.Q4(aVar3, aVar.b(), x1Var, 0.0f, new androidx.compose.ui.graphics.drawscope.n(f10 * 2, 0.0f, 0, 0, null, 30, null), null, 0, 52, null);
                float f142 = 1;
                float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (aVar3.e() >> 32)) + f142) / Float.intBitsToFloat((int) (aVar3.e() >> 32));
                float fIntBitsToFloat22 = (Float.intBitsToFloat((int) (aVar3.e() & 4294967295L)) + f142) / Float.intBitsToFloat((int) (aVar3.e() & 4294967295L));
                long jD02 = aVar3.d0();
                dVarJ5 = aVar3.j5();
                long jE2 = dVarJ5.e();
                dVarJ5.g().I();
                dVarJ5.j().g(fIntBitsToFloat3, fIntBitsToFloat22, jD02);
                final androidx.compose.ui.graphics.i2 i2Var2 = i2VarD;
                j10 = jE2;
            } catch (Throwable th3) {
                th = th3;
                f13 = f12;
            }
        } catch (Throwable th4) {
            th = th4;
            f13 = f12;
        }
        objectRef = objectRef2;
        z0Var2 = z0Var;
        l3VarB = androidx.compose.ui.graphics.n3.b((int) (jCeil >> 32), (int) (jCeil & 4294967295L), i11, false, null, 24, null);
        z0Var2.f16208a = l3VarB;
        z1VarA = androidx.compose.ui.graphics.h0.a(l3VarB);
        z0Var2.f16209b = z1VarA;
        ?? r112 = l3VarB;
        androidx.compose.ui.graphics.z1 z1Var2 = z1VarA;
        aVar2 = z0Var2.f16210c;
        if (aVar2 == null) {
        }
        aVar3 = aVar2;
        long jH2 = androidx.compose.ui.unit.w.h(jCeil);
        androidx.compose.ui.unit.x layoutDirection2 = kVar.getLayoutDirection();
        a.C0233a c0233aS4 = aVar3.S();
        androidx.compose.ui.unit.e eVarA2 = c0233aS4.a();
        final Ref.ObjectRef objectRef32 = objectRef;
        androidx.compose.ui.unit.x xVarB2 = c0233aS4.b();
        androidx.compose.ui.graphics.z1 z1VarC2 = c0233aS4.c();
        long jD2 = c0233aS4.d();
        a.C0233a c0233aS22 = aVar3.S();
        c0233aS22.l(kVar);
        c0233aS22.m(layoutDirection2);
        c0233aS22.k(z1Var2);
        c0233aS22.n(jH2);
        z1Var2.I();
        androidx.compose.ui.graphics.h2.f32494b.getClass();
        long j112 = androidx.compose.ui.graphics.h2.f32495c;
        androidx.compose.ui.graphics.n1.f32781b.getClass();
        androidx.compose.ui.graphics.drawscope.f.e5(aVar3, j112, 0L, jH2, 0.0f, null, null, androidx.compose.ui.graphics.n1.f32782c, 58, null);
        f11 = -bounds.t();
        f12 = -bounds.B();
        aVar3.j5().j().c(f11, f12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit xc(y3.a aVar, androidx.compose.ui.graphics.x1 x1Var, androidx.compose.ui.graphics.drawscope.c cVar) {
        cVar.d6();
        androidx.compose.ui.graphics.drawscope.f.Q4(cVar, aVar.b(), x1Var, 0.0f, null, null, 0, 60, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit yc(o0.j jVar, Ref.ObjectRef objectRef, long j10, androidx.compose.ui.graphics.i2 i2Var, androidx.compose.ui.graphics.drawscope.c cVar) {
        cVar.d6();
        float fT = jVar.t();
        float fB = jVar.B();
        cVar.j5().j().c(fT, fB);
        try {
            androidx.compose.ui.graphics.drawscope.f.J0(cVar, (androidx.compose.ui.graphics.l3) objectRef.f108336a, 0L, j10, 0L, 0L, 0.0f, null, i2Var, 0, 0, 890, null);
            cVar.j5().j().c(-fT, -fB);
            return Unit.f107790a;
        } catch (Throwable th) {
            cVar.j5().j().c(-fT, -fB);
            throw th;
        }
    }

    private final androidx.compose.ui.draw.r zc(androidx.compose.ui.draw.k kVar, final androidx.compose.ui.graphics.x1 x1Var, y3.c cVar, final long j10, final long j11, final boolean z10, final float f10) {
        if (o0.m.q(cVar.b())) {
            final long jT = cVar.b().t();
            final float f11 = f10 / 2;
            final androidx.compose.ui.graphics.drawscope.n nVar = new androidx.compose.ui.graphics.drawscope.n(f10, 0.0f, 0, 0, null, 30, null);
            return kVar.O(new Function1() { // from class: androidx.compose.foundation.d1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return i1.Ac(z10, x1Var, jT, f11, f10, j10, j11, nVar, (androidx.compose.ui.graphics.drawscope.c) obj);
                }
            });
        }
        if (this.f9565u == null) {
            this.f9565u = new z0(null, null, null, null, 15, null);
        }
        z0 z0Var = this.f9565u;
        Intrinsics.m(z0Var);
        final androidx.compose.ui.graphics.d4 d4VarN = z0Var.n();
        c1.c(d4VarN, cVar.b(), f10, z10);
        return kVar.O(new Function1() { // from class: androidx.compose.foundation.e1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return i1.Bc(d4VarN, x1Var, (androidx.compose.ui.graphics.drawscope.c) obj);
            }
        });
    }

    public final float Dc() {
        return this.f9566v;
    }

    public final void Ec(float f10) {
        if (androidx.compose.ui.unit.i.l(this.f9566v, f10)) {
            return;
        }
        this.f9566v = f10;
        this.f9569y.d9();
    }

    @Override // androidx.compose.ui.g0.d
    public boolean Ib() {
        return this.f9563s;
    }

    public final void Y4(@qd.l androidx.compose.ui.graphics.j5 j5Var) {
        if (Intrinsics.g(this.f9568x, j5Var)) {
            return;
        }
        this.f9568x = j5Var;
        this.f9569y.d9();
        androidx.compose.ui.node.k.z(this).i1();
    }

    public final void g9(@qd.l androidx.compose.ui.graphics.x1 x1Var) {
        if (Intrinsics.g(this.f9567w, x1Var)) {
            return;
        }
        this.f9567w = x1Var;
        this.f9569y.d9();
    }

    @Override // androidx.compose.ui.node.k2
    public boolean q6() {
        return this.f9564t;
    }

    @qd.l
    public final androidx.compose.ui.graphics.x1 u0() {
        return this.f9567w;
    }

    @Override // androidx.compose.ui.node.k2
    public void w0(@qd.l androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.Z1(k0Var, this.f9568x);
    }

    @qd.l
    public final androidx.compose.ui.graphics.j5 w4() {
        return this.f9568x;
    }

    private i1(float f10, androidx.compose.ui.graphics.x1 x1Var, androidx.compose.ui.graphics.j5 j5Var) {
        this.f9566v = f10;
        this.f9567w = x1Var;
        this.f9568x = j5Var;
        androidx.compose.ui.draw.i iVarA = androidx.compose.ui.draw.q.a(new Function1() { // from class: androidx.compose.foundation.h1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return i1.Cc(this.f9545a, (androidx.compose.ui.draw.k) obj);
            }
        });
        gc(iVarA);
        this.f9569y = iVarA;
    }
}