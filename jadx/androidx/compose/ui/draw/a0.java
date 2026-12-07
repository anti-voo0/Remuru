package androidx.compose.ui.draw;

import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.i2;
import androidx.compose.ui.layout.e1;
import androidx.compose.ui.layout.g1;
import androidx.compose.ui.layout.h1;
import androidx.compose.ui.layout.i3;
import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PainterModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b+\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BA\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0015J\u0013\u0010\u0019\u001a\u00020\u0006*\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u0006*\u00020\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ#\u0010 \u001a\u00020\u001f*\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b \u0010!J#\u0010&\u001a\u00020$*\u00020\"2\u0006\u0010\u001e\u001a\u00020#2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J#\u0010(\u001a\u00020$*\u00020\"2\u0006\u0010\u001e\u001a\u00020#2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b(\u0010'J#\u0010*\u001a\u00020$*\u00020\"2\u0006\u0010\u001e\u001a\u00020#2\u0006\u0010)\u001a\u00020$H\u0016¢\u0006\u0004\b*\u0010'J#\u0010+\u001a\u00020$*\u00020\"2\u0006\u0010\u001e\u001a\u00020#2\u0006\u0010)\u001a\u00020$H\u0016¢\u0006\u0004\b+\u0010'J\u0013\u0010.\u001a\u00020-*\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u0014\u0010X\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bW\u0010<R\u0014\u0010Z\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bY\u0010<¨\u0006["}, d2 = {"Landroidx/compose/ui/draw/a0;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/t;", "Landroidx/compose/ui/graphics/painter/e;", "painter", "", "sizeToIntrinsics", "Landroidx/compose/ui/e;", "alignment", "Landroidx/compose/ui/layout/n;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/i2;", "colorFilter", "<init>", "(Landroidx/compose/ui/graphics/painter/e;ZLandroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;)V", "Lo0/n;", "dstSize", "gc", "(J)J", "Landroidx/compose/ui/unit/c;", "constraints", "oc", "nc", "(J)Z", "mc", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/layout/b0;", "Landroidx/compose/ui/layout/a0;", "", "height", "Y", "(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I", "b0", "width", "q0", "j0", "Landroidx/compose/ui/graphics/drawscope/c;", "", "S", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "", "toString", "()Ljava/lang/String;", "p", "Landroidx/compose/ui/graphics/painter/e;", "jc", "()Landroidx/compose/ui/graphics/painter/e;", "rc", "(Landroidx/compose/ui/graphics/painter/e;)V", "q", "Z", "kc", "()Z", "sc", "(Z)V", "r", "Landroidx/compose/ui/e;", "hc", "()Landroidx/compose/ui/e;", "pc", "(Landroidx/compose/ui/e;)V", "s", "Landroidx/compose/ui/layout/n;", "ic", "()Landroidx/compose/ui/layout/n;", "qc", "(Landroidx/compose/ui/layout/n;)V", "t", "F", "getAlpha", "()F", "setAlpha", "(F)V", "u", "Landroidx/compose/ui/graphics/i2;", "g", "()Landroidx/compose/ui/graphics/i2;", "k", "(Landroidx/compose/ui/graphics/i2;)V", "lc", "useIntrinsicSize", "Ib", "shouldAutoInvalidate", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPainterModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PainterModifier.kt\nandroidx/compose/ui/draw/PainterNode\n+ 2 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 7 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,364:1\n136#2:365\n33#2:378\n33#2:401\n33#2:431\n57#3:366\n57#3:369\n61#3:372\n61#3:375\n57#3:382\n61#3:385\n57#3:387\n61#3:394\n57#3:405\n61#3:412\n57#3:419\n57#3:422\n61#3:425\n61#3:428\n57#3:435\n61#3:438\n57#3:440\n61#3:447\n57#3:451\n61#3:458\n57#3:469\n61#3:473\n60#4:367\n60#4:370\n70#4:373\n70#4:376\n53#4,3:379\n60#4:383\n70#4:386\n60#4:388\n70#4:395\n53#4,3:402\n60#4:406\n70#4:413\n60#4:420\n60#4:423\n70#4:426\n70#4:429\n53#4,3:432\n60#4:436\n70#4:439\n60#4:441\n70#4:448\n80#4:450\n60#4:452\n70#4:459\n80#4:461\n60#4:470\n70#4:474\n23#5:368\n23#5:371\n23#5:374\n23#5:377\n23#5:384\n23#5,5:389\n23#5,5:396\n23#5,5:407\n23#5,5:414\n23#5:421\n23#5:424\n23#5:427\n23#5:430\n23#5:437\n23#5,5:442\n23#5,5:453\n23#5:471\n23#5:475\n30#6:449\n30#6:460\n120#7,3:462\n124#7,3:466\n1#8:465\n139#9:472\n139#9:476\n*S KotlinDebug\n*F\n+ 1 PainterModifier.kt\nandroidx/compose/ui/draw/PainterNode\n*L\n162#1:365\n245#1:378\n289#1:401\n318#1:431\n233#1:366\n235#1:369\n240#1:372\n242#1:375\n246#1:382\n246#1:385\n272#1:387\n279#1:394\n297#1:405\n298#1:412\n306#1:419\n308#1:422\n313#1:425\n315#1:428\n323#1:435\n323#1:438\n331#1:440\n331#1:447\n332#1:451\n332#1:458\n351#1:469\n354#1:473\n233#1:367\n235#1:370\n240#1:373\n242#1:376\n245#1:379,3\n246#1:383\n246#1:386\n272#1:388\n279#1:395\n289#1:402,3\n297#1:406\n298#1:413\n306#1:420\n308#1:423\n313#1:426\n315#1:429\n318#1:432,3\n323#1:436\n323#1:439\n331#1:441\n331#1:448\n331#1:450\n332#1:452\n332#1:459\n332#1:461\n351#1:470\n354#1:474\n233#1:368\n235#1:371\n240#1:374\n242#1:377\n246#1:384\n272#1:389,5\n279#1:396,5\n297#1:407,5\n298#1:414,5\n306#1:421\n308#1:424\n313#1:427\n315#1:430\n323#1:437\n331#1:442,5\n332#1:453,5\n351#1:471\n354#1:475\n331#1:449\n332#1:460\n343#1:462,3\n343#1:466,3\n351#1:472\n354#1:476\n*E\n"})
final class a0 extends g0.d implements androidx.compose.ui.node.g0, androidx.compose.ui.node.t {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.graphics.painter.e f31884p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f31885q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.e f31886r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.layout.n f31887s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f31888t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.m
    private i2 f31889u;

    /* JADX INFO: compiled from: PainterModifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "d", "(Landroidx/compose/ui/layout/t2$a;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<t2.a, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t2 f31890b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(t2 t2Var) {
            super(1);
            this.f31890b = t2Var;
        }

        public final void d(t2.a aVar) {
            t2.a.e0(aVar, this.f31890b, 0, 0, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
            d(aVar);
            return Unit.f107790a;
        }
    }

    public a0(@qd.l androidx.compose.ui.graphics.painter.e eVar, boolean z10, @qd.l androidx.compose.ui.e eVar2, @qd.l androidx.compose.ui.layout.n nVar, float f10, @qd.m i2 i2Var) {
        this.f31884p = eVar;
        this.f31885q = z10;
        this.f31886r = eVar2;
        this.f31887s = nVar;
        this.f31888t = f10;
        this.f31889u = i2Var;
    }

    private final long gc(long j10) {
        if (!lc()) {
            return j10;
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(!nc(this.f31884p.i()) ? Float.intBitsToFloat((int) (j10 >> 32)) : Float.intBitsToFloat((int) (this.f31884p.i() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(!mc(this.f31884p.i()) ? Float.intBitsToFloat((int) (j10 & 4294967295L)) : Float.intBitsToFloat((int) (this.f31884p.i() & 4294967295L)))) & 4294967295L);
        if (Float.intBitsToFloat((int) (j10 >> 32)) != 0.0f && Float.intBitsToFloat((int) (j10 & 4294967295L)) != 0.0f) {
            return i3.i(jFloatToRawIntBits, this.f31887s.a(jFloatToRawIntBits, j10));
        }
        o0.n.f114514b.getClass();
        return o0.n.f114515c;
    }

    private final boolean lc() {
        return this.f31885q && this.f31884p.i() != o0.d.f114479d;
    }

    private final boolean mc(long j10) {
        o0.n.f114514b.getClass();
        return !o0.n.k(j10, o0.n.f114516d) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 & 4294967295L))) & Integer.MAX_VALUE) < 2139095040;
    }

    private final boolean nc(long j10) {
        o0.n.f114514b.getClass();
        return !o0.n.k(j10, o0.n.f114516d) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 >> 32))) & Integer.MAX_VALUE) < 2139095040;
    }

    private final long oc(long j10) {
        boolean z10 = false;
        boolean z11 = androidx.compose.ui.unit.c.j(j10) && androidx.compose.ui.unit.c.i(j10);
        if (androidx.compose.ui.unit.c.n(j10) && androidx.compose.ui.unit.c.l(j10)) {
            z10 = true;
        }
        if ((!lc() && z11) || z10) {
            return androidx.compose.ui.unit.c.d(j10, androidx.compose.ui.unit.c.p(j10), 0, androidx.compose.ui.unit.c.o(j10), 0, 10, null);
        }
        long jI = this.f31884p.i();
        int iRound = nc(jI) ? Math.round(Float.intBitsToFloat((int) (jI >> 32))) : androidx.compose.ui.unit.c.r(j10);
        int iRound2 = mc(jI) ? Math.round(Float.intBitsToFloat((int) (jI & 4294967295L))) : androidx.compose.ui.unit.c.q(j10);
        long jGc = gc((((long) Float.floatToRawIntBits(androidx.compose.ui.unit.d.h(j10, iRound2))) & 4294967295L) | (((long) Float.floatToRawIntBits(androidx.compose.ui.unit.d.i(j10, iRound))) << 32));
        return androidx.compose.ui.unit.c.d(j10, androidx.compose.ui.unit.d.i(j10, Math.round(Float.intBitsToFloat((int) (jGc >> 32)))), 0, androidx.compose.ui.unit.d.h(j10, Math.round(Float.intBitsToFloat((int) (jGc & 4294967295L)))), 0, 10, null);
    }

    @Override // androidx.compose.ui.g0.d
    public boolean Ib() {
        return false;
    }

    @Override // androidx.compose.ui.node.t
    public void S(@qd.l androidx.compose.ui.graphics.drawscope.c cVar) {
        long jI;
        long jI2 = this.f31884p.i();
        float fIntBitsToFloat = nc(jI2) ? Float.intBitsToFloat((int) (jI2 >> 32)) : Float.intBitsToFloat((int) (cVar.e() >> 32));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(mc(jI2) ? Float.intBitsToFloat((int) (jI2 & 4294967295L)) : Float.intBitsToFloat((int) (cVar.e() & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32);
        if (Float.intBitsToFloat((int) (cVar.e() >> 32)) == 0.0f || Float.intBitsToFloat((int) (cVar.e() & 4294967295L)) == 0.0f) {
            o0.n.f114514b.getClass();
            jI = o0.n.f114515c;
        } else {
            jI = i3.i(jFloatToRawIntBits, this.f31887s.a(jFloatToRawIntBits, cVar.e()));
        }
        long j10 = jI;
        long jA = this.f31886r.a((((long) Math.round(Float.intBitsToFloat((int) (j10 >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (j10 & 4294967295L)))) & 4294967295L), (((long) Math.round(Float.intBitsToFloat((int) (cVar.e() >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (cVar.e() & 4294967295L)))) & 4294967295L), cVar.getLayoutDirection());
        float f10 = (int) (jA >> 32);
        float f11 = (int) (jA & 4294967295L);
        cVar.j5().j().c(f10, f11);
        try {
            this.f31884p.g(cVar, j10, this.f31888t, this.f31889u);
            cVar.j5().j().c(-f10, -f11);
            cVar.d6();
        } catch (Throwable th) {
            cVar.j5().j().c(-f10, -f11);
            throw th;
        }
    }

    @Override // androidx.compose.ui.node.g0
    public int Y(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        if (!lc()) {
            return a0Var.U0(i10);
        }
        long jOc = oc(androidx.compose.ui.unit.d.b(0, 0, 0, i10, 7, null));
        return Math.max(androidx.compose.ui.unit.c.r(jOc), a0Var.U0(i10));
    }

    @Override // androidx.compose.ui.node.g0
    public int b0(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        if (!lc()) {
            return a0Var.Y0(i10);
        }
        long jOc = oc(androidx.compose.ui.unit.d.b(0, 0, 0, i10, 7, null));
        return Math.max(androidx.compose.ui.unit.c.r(jOc), a0Var.Y0(i10));
    }

    @qd.m
    public final i2 g() {
        return this.f31889u;
    }

    public final float getAlpha() {
        return this.f31888t;
    }

    @qd.l
    public final androidx.compose.ui.e hc() {
        return this.f31886r;
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public g1 i(@qd.l h1 h1Var, @qd.l e1 e1Var, long j10) {
        t2 t2VarZ0 = e1Var.Z0(oc(j10));
        return h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new a(t2VarZ0), 4, null);
    }

    @qd.l
    public final androidx.compose.ui.layout.n ic() {
        return this.f31887s;
    }

    @Override // androidx.compose.ui.node.g0
    public int j0(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        if (!lc()) {
            return a0Var.r0(i10);
        }
        long jOc = oc(androidx.compose.ui.unit.d.b(0, i10, 0, 0, 13, null));
        return Math.max(androidx.compose.ui.unit.c.q(jOc), a0Var.r0(i10));
    }

    @qd.l
    public final androidx.compose.ui.graphics.painter.e jc() {
        return this.f31884p;
    }

    public final void k(@qd.m i2 i2Var) {
        this.f31889u = i2Var;
    }

    public final boolean kc() {
        return this.f31885q;
    }

    public final void pc(@qd.l androidx.compose.ui.e eVar) {
        this.f31886r = eVar;
    }

    @Override // androidx.compose.ui.node.g0
    public int q0(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        if (!lc()) {
            return a0Var.K0(i10);
        }
        long jOc = oc(androidx.compose.ui.unit.d.b(0, i10, 0, 0, 13, null));
        return Math.max(androidx.compose.ui.unit.c.q(jOc), a0Var.K0(i10));
    }

    public final void qc(@qd.l androidx.compose.ui.layout.n nVar) {
        this.f31887s = nVar;
    }

    public final void rc(@qd.l androidx.compose.ui.graphics.painter.e eVar) {
        this.f31884p = eVar;
    }

    public final void sc(boolean z10) {
        this.f31885q = z10;
    }

    public final void setAlpha(float f10) {
        this.f31888t = f10;
    }

    @qd.l
    public String toString() {
        return "PainterModifier(painter=" + this.f31884p + ", sizeToIntrinsics=" + this.f31885q + ", alignment=" + this.f31886r + ", alpha=" + this.f31888t + ", colorFilter=" + this.f31889u + ')';
    }

    public /* synthetic */ a0(androidx.compose.ui.graphics.painter.e eVar, boolean z10, androidx.compose.ui.e eVar2, androidx.compose.ui.layout.n nVar, float f10, i2 i2Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, z10, (i10 & 4) != 0 ? androidx.compose.ui.e.f31990a.i() : eVar2, (i10 & 8) != 0 ? androidx.compose.ui.layout.n.f34236a.k() : nVar, (i10 & 16) != 0 ? 1.0f : f10, (i10 & 32) != 0 ? null : i2Var);
    }
}