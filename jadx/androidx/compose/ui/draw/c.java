package androidx.compose.ui.draw;

import androidx.compose.animation.v0;
import androidx.compose.foundation.h4;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.j5;
import androidx.compose.ui.graphics.n1;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.node.s1;
import androidx.compose.ui.node.t1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Shadow.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B(\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u000eJ\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u000eJ\u000f\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u000eJ.\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\t¢\u0006\u0004\b\u0015\u0010\fJ\u0013\u0010\u0017\u001a\u00020\b*\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u000eJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R$\u0010\u0006\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u00058\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b1\u00102\"\u0004\b3\u00104RF\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\t2\u0017\u00100\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\t8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b5\u00106\"\u0004\b7\u00108R*\u0010@\u001a\u0002092\u0006\u00100\u001a\u0002098\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R*\u0010D\u001a\u0002092\u0006\u00100\u001a\u0002098\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bA\u0010;\u001a\u0004\bB\u0010=\"\u0004\bC\u0010?R*\u0010L\u001a\u00020E2\u0006\u00100\u001a\u00020E8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR*\u0010Q\u001a\u00020M2\u0006\u00100\u001a\u00020M8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bN\u0010G\u001a\u0004\bO\u0010I\"\u0004\bP\u0010KR.\u0010Y\u001a\u0004\u0018\u00010R2\b\u00100\u001a\u0004\u0018\u00010R8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR*\u0010]\u001a\u0002092\u0006\u00100\u001a\u0002098\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bZ\u0010;\u001a\u0004\b[\u0010=\"\u0004\b\\\u0010?R*\u0010d\u001a\u00020^2\u0006\u00100\u001a\u00020^8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010!\"\u0004\bb\u0010cR\u0014\u0010f\u001a\u0002098VX\u0096\u0004¢\u0006\u0006\u001a\u0004\be\u0010=R\u0014\u0010h\u001a\u0002098VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bg\u0010=¨\u0006i"}, d2 = {"Landroidx/compose/ui/draw/c;", "Landroidx/compose/ui/node/t;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/s1;", "Landroidx/compose/ui/draw/v;", "Landroidx/compose/ui/graphics/j5;", "shape", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "block", "<init>", "(Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function1;)V", "lc", "()V", "Landroidx/compose/ui/graphics/shadow/e;", "ic", "()Landroidx/compose/ui/graphics/shadow/e;", "hc", "Pb", "r0", "kc", "Landroidx/compose/ui/graphics/drawscope/c;", "S", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "X7", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/ui/unit/e;", "p", "Landroidx/compose/ui/unit/e;", "densityObject", "Landroidx/compose/ui/graphics/shadow/l;", "q", "Landroidx/compose/ui/graphics/shadow/l;", "targetShadow", "r", "Landroidx/compose/ui/graphics/shadow/e;", "shadowPainter", "s", "Z", "blockRead", "value", "t", "Landroidx/compose/ui/graphics/j5;", "Y4", "(Landroidx/compose/ui/graphics/j5;)V", "u", "Lkotlin/jvm/functions/Function1;", "jc", "(Lkotlin/jvm/functions/Function1;)V", "", "v", "F", "getRadius", "()F", "M2", "(F)V", "radius", "w", "H7", "B4", "spread", "Lo0/g;", "x", "J", "V4", "()J", "R9", "(J)V", "offset", "Landroidx/compose/ui/graphics/h2;", "y", "l", "R", "color", "Landroidx/compose/ui/graphics/x1;", "z", "Landroidx/compose/ui/graphics/x1;", "u0", "()Landroidx/compose/ui/graphics/x1;", "g9", "(Landroidx/compose/ui/graphics/x1;)V", "brush", "A", "getAlpha", "setAlpha", "alpha", "Landroidx/compose/ui/graphics/n1;", "B", "I", "h", "f", "(I)V", "blendMode", "a", "density", "s0", "fontScale", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
@SourceDebugExtension({"SMAP\nShadow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Shadow.kt\nandroidx/compose/ui/draw/BlockDropShadowNode\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,895:1\n635#2:896\n1#3:897\n65#4:898\n69#4:901\n60#5:899\n70#5:902\n53#5,3:904\n23#6:900\n193#7:903\n*S KotlinDebug\n*F\n+ 1 Shadow.kt\nandroidx/compose/ui/draw/BlockDropShadowNode\n*L\n720#1:896\n794#1:898\n794#1:901\n794#1:899\n794#1:902\n794#1:904,3\n794#1:900\n794#1:903\n*E\n"})
public final class c extends g0.d implements androidx.compose.ui.node.t, s1, v {
    public static final int C = 0;
    private float A;
    private int B;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.unit.e f31894p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.shadow.l f31895q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.shadow.e f31896r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f31897s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private j5 f31898t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private Function1<? super v, Unit> f31899u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f31900v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f31901w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f31902x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f31903y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.m
    private x1 f31904z;

    /* JADX INFO: compiled from: Shadow.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function0<Unit> {
        a() {
            super(0);
        }

        public final void d() {
            c.this.f31899u.invoke(c.this);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    public c(@qd.l j5 j5Var, @qd.l Function1<? super v, Unit> function1) {
        this.f31898t = j5Var;
        this.f31899u = function1;
        o0.g.f114490b.getClass();
        this.f31902x = o0.g.f114491c;
        h2.f32494b.getClass();
        this.f31903y = h2.f32495c;
        this.A = 1.0f;
        n1.f32781b.getClass();
        this.B = n1.f32785f;
    }

    private final void Y4(j5 j5Var) {
        if (Intrinsics.g(this.f31898t, j5Var)) {
            return;
        }
        this.f31898t = j5Var;
        hc();
    }

    private final void hc() {
        this.f31895q = null;
        this.f31896r = null;
        androidx.compose.ui.node.u.b(this);
    }

    private final androidx.compose.ui.graphics.shadow.e ic() {
        if (!this.f31897s) {
            this.f31897s = true;
            f0.f(this);
            t1.a(this, new a());
        }
        androidx.compose.ui.graphics.shadow.l lVar = this.f31895q;
        androidx.compose.ui.graphics.shadow.e eVar = this.f31896r;
        x1 x1Var = this.f31904z;
        float fA = this.f31900v / a();
        float fA2 = this.f31901w / a();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.f31902x >> 32)) / a();
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (this.f31902x & 4294967295L)) / a())) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32);
        if (eVar != null && lVar != null && androidx.compose.ui.unit.i.l(lVar.g(), fA) && androidx.compose.ui.unit.i.l(lVar.h(), fA2) && h2.y(lVar.e(), this.f31903y) && Intrinsics.g(lVar.d(), x1Var) && lVar.b() == this.A && lVar.c() == this.B && androidx.compose.ui.unit.k.h(lVar.f(), jFloatToRawIntBits)) {
            return eVar;
        }
        androidx.compose.ui.graphics.shadow.l lVar2 = x1Var != null ? new androidx.compose.ui.graphics.shadow.l(fA, x1Var, fA2, jFloatToRawIntBits, this.A, this.B, (DefaultConstructorMarker) null) : new androidx.compose.ui.graphics.shadow.l(fA, this.f31903y, fA2, jFloatToRawIntBits, this.A, this.B, (DefaultConstructorMarker) null);
        this.f31895q = lVar2;
        androidx.compose.ui.graphics.shadow.e eVarC = androidx.compose.ui.node.k.A(this).q0().a().c(this.f31898t, lVar2);
        this.f31896r = eVarC;
        return eVarC;
    }

    private final void jc(Function1<? super v, Unit> function1) {
        if (this.f31899u != function1) {
            this.f31899u = function1;
            this.f31897s = false;
            androidx.compose.ui.node.u.b(this);
        }
    }

    private final void lc() {
        androidx.compose.ui.unit.e eVarA = androidx.compose.ui.node.k.z(this).a();
        if (Intrinsics.g(this.f31894p, eVarA)) {
            return;
        }
        this.f31894p = eVarA;
        this.f31897s = false;
        hc();
    }

    @Override // androidx.compose.ui.draw.g0
    public void B4(float f10) {
        if (this.f31901w == f10) {
            return;
        }
        this.f31901w = f10;
        hc();
    }

    @Override // androidx.compose.ui.draw.g0
    public float H7() {
        return this.f31901w;
    }

    @Override // androidx.compose.ui.draw.g0
    public void M2(float f10) {
        if (this.f31900v == f10) {
            return;
        }
        this.f31900v = f10;
        hc();
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        lc();
    }

    @Override // androidx.compose.ui.draw.g0
    public void R(long j10) {
        if (j10 == 16) {
            h2.f32494b.getClass();
            j10 = h2.f32495c;
        }
        if (h2.y(this.f31903y, j10)) {
            return;
        }
        this.f31903y = j10;
        hc();
    }

    @Override // androidx.compose.ui.draw.g0
    public void R9(long j10) {
        if (o0.g.l(this.f31902x, j10)) {
            return;
        }
        this.f31902x = j10;
        androidx.compose.ui.node.u.b(this);
    }

    @Override // androidx.compose.ui.node.t
    public void S(@qd.l androidx.compose.ui.graphics.drawscope.c cVar) {
        androidx.compose.ui.graphics.painter.e.h(ic(), cVar, cVar.e(), 0.0f, null, 6, null);
        cVar.d6();
    }

    @Override // androidx.compose.ui.draw.g0
    public long V4() {
        return this.f31902x;
    }

    @Override // androidx.compose.ui.node.s1
    public void X7() {
        this.f31897s = false;
        hc();
    }

    @Override // androidx.compose.ui.unit.e
    public float a() {
        androidx.compose.ui.unit.e eVar = this.f31894p;
        if (eVar != null) {
            return eVar.a();
        }
        return 1.0f;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof c)) {
            c cVar = (c) obj;
            if (this.A == cVar.A && Intrinsics.g(this.f31898t, cVar.f31898t) && this.f31899u == cVar.f31899u && this.f31900v == cVar.f31900v && this.f31901w == cVar.f31901w && o0.g.l(this.f31902x, cVar.f31902x) && h2.y(this.f31903y, cVar.f31903y) && Intrinsics.g(this.f31904z, cVar.f31904z) && this.B == cVar.B) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.draw.g0
    public void f(int i10) {
        if (this.B == i10) {
            return;
        }
        this.B = i10;
        hc();
    }

    @Override // androidx.compose.ui.draw.g0
    public void g9(@qd.m x1 x1Var) {
        if (Intrinsics.g(this.f31904z, x1Var)) {
            return;
        }
        this.f31904z = x1Var;
        hc();
    }

    @Override // androidx.compose.ui.draw.g0
    public float getAlpha() {
        return this.A;
    }

    @Override // androidx.compose.ui.draw.g0
    public float getRadius() {
        return this.f31900v;
    }

    @Override // androidx.compose.ui.draw.g0
    public int h() {
        return this.B;
    }

    public int hashCode() {
        int iK = (h2.K(this.f31903y) + h4.a(this.f31902x, v0.a(this.f31901w, v0.a(this.f31900v, (this.f31899u.hashCode() + ((this.f31898t.hashCode() + (Float.hashCode(this.A) * 31)) * 31)) * 31, 31), 31), 31)) * 31;
        x1 x1Var = this.f31904z;
        return Integer.hashCode(this.B) + ((iK + (x1Var != null ? x1Var.hashCode() : 0)) * 31);
    }

    public final void kc(@qd.l j5 j5Var, @qd.l Function1<? super v, Unit> function1) {
        Y4(j5Var);
        jc(function1);
    }

    @Override // androidx.compose.ui.draw.g0
    public long l() {
        return this.f31903y;
    }

    @Override // androidx.compose.ui.node.j, androidx.compose.ui.node.f2
    public void r0() {
        if (Lb()) {
            lc();
        }
    }

    @Override // androidx.compose.ui.unit.o
    public float s0() {
        androidx.compose.ui.unit.e eVar = this.f31894p;
        if (eVar != null) {
            return eVar.s0();
        }
        return 1.0f;
    }

    @Override // androidx.compose.ui.draw.g0
    public void setAlpha(float f10) {
        if (this.A == f10) {
            return;
        }
        this.A = f10;
        hc();
    }

    @Override // androidx.compose.ui.draw.g0
    @qd.m
    public x1 u0() {
        return this.f31904z;
    }
}