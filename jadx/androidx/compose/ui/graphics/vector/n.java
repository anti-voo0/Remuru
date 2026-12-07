package androidx.compose.ui.graphics.vector;

import androidx.compose.animation.f1;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.t8;
import androidx.compose.ui.graphics.i2;
import androidx.compose.ui.graphics.l3;
import androidx.compose.ui.graphics.m3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.n;

/* JADX INFO: compiled from: Vector.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000e\u001a\u00020\u0006*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u0006*\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\u001e\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R(\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00060'8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R/\u00105\u001a\u0004\u0018\u00010\f2\b\u0010/\u001a\u0004\u0018\u00010\f8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u0007\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0018\u00107\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u00106R+\u0010>\u001a\u0002082\u0006\u0010/\u001a\u0002088@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b9\u00100\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0016\u0010@\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010?R\u0016\u0010B\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010AR\u0016\u0010C\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010AR%\u0010G\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060D¢\u0006\u0002\bE8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010FR\u0014\u0010J\u001a\u00020H8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b9\u0010I¨\u0006K"}, d2 = {"Landroidx/compose/ui/graphics/vector/n;", "Landroidx/compose/ui/graphics/vector/l;", "Landroidx/compose/ui/graphics/vector/c;", "root", "<init>", "(Landroidx/compose/ui/graphics/vector/c;)V", "", "h", "()V", "Landroidx/compose/ui/graphics/drawscope/f;", "", "alpha", "Landroidx/compose/ui/graphics/i2;", "colorFilter", "i", "(Landroidx/compose/ui/graphics/drawscope/f;FLandroidx/compose/ui/graphics/i2;)V", "a", "(Landroidx/compose/ui/graphics/drawscope/f;)V", "", "toString", "()Ljava/lang/String;", "c", "Landroidx/compose/ui/graphics/vector/c;", "n", "()Landroidx/compose/ui/graphics/vector/c;", "d", "Ljava/lang/String;", "m", "r", "(Ljava/lang/String;)V", "name", "", "e", "Z", "isDirty", "Landroidx/compose/ui/graphics/vector/a;", "f", "Landroidx/compose/ui/graphics/vector/a;", "cacheDrawScope", "Lkotlin/Function0;", "g", "Lkotlin/jvm/functions/Function0;", "l", "()Lkotlin/jvm/functions/Function0;", "q", "(Lkotlin/jvm/functions/Function0;)V", "invalidateCallback", "<set-?>", "Landroidx/compose/runtime/e5;", "k", "()Landroidx/compose/ui/graphics/i2;", "p", "(Landroidx/compose/ui/graphics/i2;)V", "intrinsicColorFilter", "Landroidx/compose/ui/graphics/i2;", "tintFilter", "Lo0/n;", "j", "o", "()J", "s", "(J)V", "viewportSize", "J", "previousDrawSize", "F", "rootScaleX", "rootScaleY", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "Lkotlin/jvm/functions/Function1;", "drawVectorBlock", "Landroidx/compose/ui/graphics/m3;", "()I", "cacheBitmapConfig", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nVector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Vector.kt\nandroidx/compose/ui/graphics/vector/VectorComponent\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,659:1\n85#2:660\n117#2,2:661\n85#2:663\n117#2,2:664\n635#3:666\n57#4:667\n61#4:670\n57#4:673\n61#4:676\n57#4:680\n61#4:683\n60#5:668\n70#5:671\n60#5:674\n70#5:677\n80#5:679\n60#5:681\n70#5:684\n23#6:669\n23#6:672\n23#6:675\n23#6:682\n23#6:685\n30#7:678\n*S KotlinDebug\n*F\n+ 1 Vector.kt\nandroidx/compose/ui/graphics/vector/VectorComponent\n*L\n121#1:660\n121#1:661,2\n127#1:663\n127#1:664,2\n142#1:666\n161#1:667\n162#1:670\n165#1:673\n165#1:676\n192#1:680\n193#1:683\n161#1:668\n162#1:671\n165#1:674\n165#1:677\n165#1:679\n192#1:681\n193#1:684\n161#1:669\n162#1:672\n165#1:675\n192#1:682\n193#1:685\n165#1:678\n*E\n"})
public final class n extends l {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f33273o = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.vector.c f33274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private String f33275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f33276e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.vector.a f33277f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private Function0<Unit> f33278g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final e5 f33279h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private i2 f33280i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final e5 f33281j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f33282k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f33283l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f33284m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final Function1<androidx.compose.ui.graphics.drawscope.f, Unit> f33285n;

    /* JADX INFO: compiled from: Vector.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/graphics/vector/l;", "it", "", "d", "(Landroidx/compose/ui/graphics/vector/l;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<l, Unit> {
        a() {
            super(1);
        }

        public final void d(l lVar) {
            n.this.h();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(l lVar) {
            d(lVar);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Vector.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/f;", "", "d", "(Landroidx/compose/ui/graphics/drawscope/f;)V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nVector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Vector.kt\nandroidx/compose/ui/graphics/vector/VectorComponent$drawVectorBlock$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,659:1\n1#2:660\n172#3:661\n249#3,14:662\n*S KotlinDebug\n*F\n+ 1 Vector.kt\nandroidx/compose/ui/graphics/vector/VectorComponent$drawVectorBlock$1\n*L\n136#1:661\n136#1:662,14\n*E\n"})
    static final class b extends Lambda implements Function1<androidx.compose.ui.graphics.drawscope.f, Unit> {
        b() {
            super(1);
        }

        public final void d(androidx.compose.ui.graphics.drawscope.f fVar) {
            androidx.compose.ui.graphics.vector.c cVarN = n.this.n();
            n nVar = n.this;
            float f10 = nVar.f33283l;
            float f11 = nVar.f33284m;
            o0.g.f114490b.getClass();
            long j10 = o0.g.f114491c;
            androidx.compose.ui.graphics.drawscope.d dVarJ5 = fVar.j5();
            long jE = dVarJ5.e();
            dVarJ5.g().I();
            try {
                dVarJ5.j().g(f10, f11, j10);
                cVarN.a(fVar);
            } finally {
                f1.a(dVarJ5, jE);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.graphics.drawscope.f fVar) {
            d(fVar);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Vector.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class c extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f33288b = new c(0);

        c() {
            super(0);
        }

        public final void d() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            return Unit.f107790a;
        }
    }

    public n(@qd.l androidx.compose.ui.graphics.vector.c cVar) {
        super(null);
        this.f33274c = cVar;
        cVar.d(new a());
        this.f33275d = "";
        this.f33276e = true;
        this.f33277f = new androidx.compose.ui.graphics.vector.a();
        this.f33278g = c.f33288b;
        this.f33279h = t8.l(null, null, 2, null);
        n.a aVar = o0.n.f114514b;
        aVar.getClass();
        this.f33281j = t8.l(o0.n.c(o0.n.f114515c), null, 2, null);
        aVar.getClass();
        this.f33282k = o0.n.f114516d;
        this.f33283l = 1.0f;
        this.f33284m = 1.0f;
        this.f33285n = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        this.f33276e = true;
        this.f33278g.invoke();
    }

    @Override // androidx.compose.ui.graphics.vector.l
    public void a(@qd.l androidx.compose.ui.graphics.drawscope.f fVar) {
        i(fVar, 1.0f, null);
    }

    public final void i(@qd.l androidx.compose.ui.graphics.drawscope.f fVar, float f10, @qd.m i2 i2Var) {
        int iB;
        androidx.compose.ui.graphics.drawscope.f fVar2;
        if (this.f33274c.s() && this.f33274c.n() != 16 && s.j(k()) && s.j(i2Var)) {
            m3.f32751b.getClass();
            iB = m3.a();
        } else {
            m3.f32751b.getClass();
            iB = m3.b();
        }
        int i10 = iB;
        if (!this.f33276e && o0.n.k(this.f33282k, fVar.e()) && i10 == j()) {
            fVar2 = fVar;
        } else {
            m3.f32751b.getClass();
            this.f33280i = i10 == m3.a() ? i2.a.d(i2.f32542b, s.k(this.f33274c.n()), 0, 2, null) : null;
            this.f33283l = Float.intBitsToFloat((int) (fVar.e() >> 32)) / Float.intBitsToFloat((int) (o() >> 32));
            this.f33284m = Float.intBitsToFloat((int) (fVar.e() & 4294967295L)) / Float.intBitsToFloat((int) (o() & 4294967295L));
            fVar2 = fVar;
            this.f33277f.b(i10, (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (fVar.e() & 4294967295L))))) & 4294967295L) | (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (fVar.e() >> 32))))) << 32), fVar2, fVar.getLayoutDirection(), this.f33285n);
            this.f33276e = false;
            this.f33282k = fVar2.e();
        }
        if (i2Var == null) {
            i2Var = k() != null ? k() : this.f33280i;
        }
        this.f33277f.c(fVar2, f10, i2Var);
    }

    public final int j() {
        l3 l3VarE = this.f33277f.e();
        if (l3VarE != null) {
            return l3VarE.d();
        }
        m3.f32751b.getClass();
        return m3.b();
    }

    @qd.m
    public final i2 k() {
        return (i2) this.f33279h.getValue();
    }

    @qd.l
    public final Function0<Unit> l() {
        return this.f33278g;
    }

    @qd.l
    public final String m() {
        return this.f33275d;
    }

    @qd.l
    public final androidx.compose.ui.graphics.vector.c n() {
        return this.f33274c;
    }

    public final long o() {
        return ((o0.n) this.f33281j.getValue()).y();
    }

    public final void p(@qd.m i2 i2Var) {
        this.f33279h.setValue(i2Var);
    }

    public final void q(@qd.l Function0<Unit> function0) {
        this.f33278g = function0;
    }

    public final void r(@qd.l String str) {
        this.f33275d = str;
    }

    public final void s(long j10) {
        this.f33281j.setValue(o0.n.c(j10));
    }

    @qd.l
    public String toString() {
        return "Params: \tname: " + this.f33275d + "\n\tviewportWidth: " + Float.intBitsToFloat((int) (o() >> 32)) + "\n\tviewportHeight: " + Float.intBitsToFloat((int) (o() & 4294967295L)) + "\n";
    }
}