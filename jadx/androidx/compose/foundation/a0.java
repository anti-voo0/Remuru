package androidx.compose.foundation;

import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Background.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B)\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u0010*\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u0010*\u00020\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0012J\u000f\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\u00020\u0010*\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001a\u0010:\u001a\u0002058\u0016X\u0096D¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001a\u0010=\u001a\u0002058\u0016X\u0096D¢\u0006\f\n\u0004\b;\u00107\u001a\u0004\b<\u00109R\u0016\u0010@\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010\u001eR\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010G\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010I\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u00100R\u0018\u0010K\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010F¨\u0006L"}, d2 = {"Landroidx/compose/foundation/a0;", "Landroidx/compose/ui/node/t;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/s1;", "Landroidx/compose/ui/node/k2;", "Landroidx/compose/ui/graphics/h2;", "color", "Landroidx/compose/ui/graphics/x1;", "brush", "", "alpha", "Landroidx/compose/ui/graphics/j5;", "shape", "<init>", "(JLandroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/j5;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/graphics/drawscope/c;", "", "ic", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "hc", "Landroidx/compose/ui/graphics/y3;", "jc", "(Landroidx/compose/ui/graphics/drawscope/c;)Landroidx/compose/ui/graphics/y3;", "S", "X7", "()V", "Landroidx/compose/ui/semantics/k0;", "w0", "(Landroidx/compose/ui/semantics/k0;)V", "p", "J", "l", "()J", "R", "(J)V", "q", "Landroidx/compose/ui/graphics/x1;", "u0", "()Landroidx/compose/ui/graphics/x1;", "g9", "(Landroidx/compose/ui/graphics/x1;)V", "r", "F", "getAlpha", "()F", "setAlpha", "(F)V", "s", "Landroidx/compose/ui/graphics/j5;", "w4", "()Landroidx/compose/ui/graphics/j5;", "Y4", "(Landroidx/compose/ui/graphics/j5;)V", "", "t", "Z", "Ib", "()Z", "shouldAutoInvalidate", "u", "q6", "isImportantForBounds", "Lo0/n;", "v", "lastSize", "Landroidx/compose/ui/unit/x;", "w", "Landroidx/compose/ui/unit/x;", "lastLayoutDirection", "x", "Landroidx/compose/ui/graphics/y3;", "lastOutline", "y", "lastShape", "z", "tmpOutline", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBackground.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Background.kt\nandroidx/compose/foundation/BackgroundNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,214:1\n1#2:215\n*E\n"})
final class a0 extends g0.d implements androidx.compose.ui.node.t, androidx.compose.ui.node.s1, androidx.compose.ui.node.k2 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f7730p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.x1 f7731q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f7732r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.graphics.j5 f7733s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f7734t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f7735u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f7736v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.unit.x f7737w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.y3 f7738x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.j5 f7739y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.y3 f7740z;

    public /* synthetic */ a0(long j10, androidx.compose.ui.graphics.x1 x1Var, float f10, androidx.compose.ui.graphics.j5 j5Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, x1Var, f10, j5Var);
    }

    private final void hc(androidx.compose.ui.graphics.drawscope.c cVar) {
        androidx.compose.ui.graphics.drawscope.c cVar2;
        androidx.compose.ui.graphics.y3 y3VarJc = jc(cVar);
        long j10 = this.f7730p;
        androidx.compose.ui.graphics.h2.f32494b.getClass();
        if (ULong.o(j10, androidx.compose.ui.graphics.h2.f32507o)) {
            cVar2 = cVar;
        } else {
            cVar2 = cVar;
            androidx.compose.ui.graphics.z3.f(cVar2, y3VarJc, this.f7730p, 0.0f, null, null, 0, 60, null);
        }
        androidx.compose.ui.graphics.x1 x1Var = this.f7731q;
        if (x1Var != null) {
            androidx.compose.ui.graphics.z3.d(cVar2, y3VarJc, x1Var, this.f7732r, null, null, 0, 56, null);
        }
    }

    private final void ic(androidx.compose.ui.graphics.drawscope.c cVar) {
        long j10 = this.f7730p;
        androidx.compose.ui.graphics.h2.f32494b.getClass();
        if (!ULong.o(j10, androidx.compose.ui.graphics.h2.f32507o)) {
            androidx.compose.ui.graphics.drawscope.f.e5(cVar, this.f7730p, 0L, 0L, 0.0f, null, null, 0, 126, null);
        }
        androidx.compose.ui.graphics.x1 x1Var = this.f7731q;
        if (x1Var != null) {
            androidx.compose.ui.graphics.drawscope.f.d4(cVar, x1Var, 0L, 0L, this.f7732r, null, null, 0, org.objectweb.asm.w.f117660e2, null);
        }
    }

    private final androidx.compose.ui.graphics.y3 jc(final androidx.compose.ui.graphics.drawscope.c cVar) {
        androidx.compose.ui.graphics.y3 y3Var;
        if (o0.n.k(cVar.e(), this.f7736v) && cVar.getLayoutDirection() == this.f7737w && Intrinsics.g(this.f7739y, this.f7733s)) {
            y3Var = this.f7738x;
            Intrinsics.m(y3Var);
        } else {
            androidx.compose.ui.node.t1.a(this, new Function0() { // from class: androidx.compose.foundation.z
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return a0.kc(this.f16206a, cVar);
                }
            });
            y3Var = this.f7740z;
            this.f7740z = null;
        }
        this.f7738x = y3Var;
        this.f7736v = cVar.e();
        this.f7737w = cVar.getLayoutDirection();
        this.f7739y = this.f7733s;
        Intrinsics.m(y3Var);
        return y3Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit kc(a0 a0Var, androidx.compose.ui.graphics.drawscope.c cVar) {
        a0Var.f7740z = a0Var.f7733s.a(cVar.e(), cVar.getLayoutDirection(), cVar);
        return Unit.f107790a;
    }

    @Override // androidx.compose.ui.g0.d
    public boolean Ib() {
        return this.f7734t;
    }

    public final void R(long j10) {
        this.f7730p = j10;
    }

    @Override // androidx.compose.ui.node.t
    public void S(@qd.l androidx.compose.ui.graphics.drawscope.c cVar) {
        if (this.f7733s == androidx.compose.ui.graphics.w4.a()) {
            ic(cVar);
        } else {
            hc(cVar);
        }
        cVar.d6();
    }

    @Override // androidx.compose.ui.node.s1
    public void X7() {
        o0.n.f114514b.getClass();
        this.f7736v = o0.n.f114516d;
        this.f7737w = null;
        this.f7738x = null;
        this.f7739y = null;
        androidx.compose.ui.node.u.b(this);
    }

    public final void Y4(@qd.l androidx.compose.ui.graphics.j5 j5Var) {
        this.f7733s = j5Var;
    }

    public final void g9(@qd.m androidx.compose.ui.graphics.x1 x1Var) {
        this.f7731q = x1Var;
    }

    public final float getAlpha() {
        return this.f7732r;
    }

    public final long l() {
        return this.f7730p;
    }

    @Override // androidx.compose.ui.node.k2
    public boolean q6() {
        return this.f7735u;
    }

    public final void setAlpha(float f10) {
        this.f7732r = f10;
    }

    @qd.m
    public final androidx.compose.ui.graphics.x1 u0() {
        return this.f7731q;
    }

    @Override // androidx.compose.ui.node.k2
    public void w0(@qd.l androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.Z1(k0Var, this.f7733s);
    }

    @qd.l
    public final androidx.compose.ui.graphics.j5 w4() {
        return this.f7733s;
    }

    private a0(long j10, androidx.compose.ui.graphics.x1 x1Var, float f10, androidx.compose.ui.graphics.j5 j5Var) {
        this.f7730p = j10;
        this.f7731q = x1Var;
        this.f7732r = f10;
        this.f7733s = j5Var;
        o0.n.f114514b.getClass();
        this.f7736v = o0.n.f114516d;
    }
}