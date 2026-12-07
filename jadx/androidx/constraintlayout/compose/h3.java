package androidx.constraintlayout.compose;

import androidx.compose.foundation.layout.f7;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TransitionScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@f7
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\f\u0010\tJ:\u0010\u0014\u001a\u00020\u00072\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\r\"\u00020\u000e2\u0017\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00070\u0010¢\u0006\u0002\b\u0012¢\u0006\u0004\b\u0014\u0010\u0015J:\u0010\u0018\u001a\u00020\u00072\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\r\"\u00020\u000e2\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00070\u0010¢\u0006\u0002\b\u0012¢\u0006\u0004\b\u0018\u0010\u0015J:\u0010\u001b\u001a\u00020\u00072\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\r\"\u00020\u000e2\u0017\u0010\u001a\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00070\u0010¢\u0006\u0002\b\u0012¢\u0006\u0004\b\u001b\u0010\u0015J\u0015\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0000¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\"R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\"R\u0014\u0010$\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010#R\u0014\u0010%\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010#R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010(R\u0014\u0010,\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010(R\u0014\u0010.\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010#R\"\u00104\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u00100\u001a\u0004\b*\u00101\"\u0004\b2\u00103R$\u0010:\u001a\u0004\u0018\u0001058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u00106\u001a\u0004\b-\u00107\"\u0004\b8\u00109R\"\u0010@\u001a\u00020;8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010<\u001a\u0004\b'\u0010=\"\u0004\b>\u0010?¨\u0006A"}, d2 = {"Landroidx/constraintlayout/compose/h3;", "", "", "from", "to", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "a", "()V", "c", "b", "l", "", "Landroidx/constraintlayout/compose/q;", "targets", "Lkotlin/Function1;", "Landroidx/constraintlayout/compose/h1;", "Lkotlin/ExtensionFunctionType;", "keyAttributesContent", "i", "([Landroidx/constraintlayout/compose/q;Lkotlin/jvm/functions/Function1;)V", "Landroidx/constraintlayout/compose/l1;", "keyPositionsContent", "k", "Landroidx/constraintlayout/compose/j1;", "keyCyclesContent", "j", "id", "d", "(Ljava/lang/Object;)Landroidx/constraintlayout/compose/q;", "Landroidx/constraintlayout/core/parser/h;", "g", "()Landroidx/constraintlayout/core/parser/h;", "Ljava/lang/String;", "Landroidx/constraintlayout/core/parser/h;", "containerObject", "keyFramesObject", "Landroidx/constraintlayout/core/parser/a;", "e", "Landroidx/constraintlayout/core/parser/a;", "keyAttributesArray", "f", "keyPositionsArray", "keyCyclesArray", "h", "onSwipeObject", "Landroidx/constraintlayout/compose/c;", "Landroidx/constraintlayout/compose/c;", "()Landroidx/constraintlayout/compose/c;", "n", "(Landroidx/constraintlayout/compose/c;)V", "motionArc", "Landroidx/constraintlayout/compose/o2;", "Landroidx/constraintlayout/compose/o2;", "()Landroidx/constraintlayout/compose/o2;", "o", "(Landroidx/constraintlayout/compose/o2;)V", "onSwipe", "", "F", "()F", "m", "(F)V", "maxStaggerDelay", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@s0
@SourceDebugExtension({"SMAP\nTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransitionScope.kt\nandroidx/constraintlayout/compose/TransitionScope\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,969:1\n1#2:970\n*E\n"})
public final class h3 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f38059l = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f38060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final String f38061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.constraintlayout.core.parser.h f38062c = new androidx.constraintlayout.core.parser.h(new char[0]);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.constraintlayout.core.parser.h f38063d = new androidx.constraintlayout.core.parser.h(new char[0]);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.constraintlayout.core.parser.a f38064e = new androidx.constraintlayout.core.parser.a(new char[0]);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.constraintlayout.core.parser.a f38065f = new androidx.constraintlayout.core.parser.a(new char[0]);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.constraintlayout.core.parser.a f38066g = new androidx.constraintlayout.core.parser.a(new char[0]);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final androidx.constraintlayout.core.parser.h f38067h = new androidx.constraintlayout.core.parser.h(new char[0]);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private c f38068i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private o2 f38069j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.x(from = -1.0d, fromInclusive = false, to = 1.0d, toInclusive = false)
    private float f38070k;

    public h3(@qd.l String str, @qd.l String str2) {
        this.f38060a = str;
        this.f38061b = str2;
        c.f37651b.getClass();
        this.f38068i = c.d();
    }

    private final void a() {
        this.f38062c.x0("KeyFrames", this.f38063d);
        this.f38063d.x0("KeyAttributes", this.f38064e);
    }

    private final void b() {
        this.f38062c.x0("KeyFrames", this.f38063d);
        this.f38063d.x0("KeyCycles", this.f38066g);
    }

    private final void c() {
        this.f38062c.x0("KeyFrames", this.f38063d);
        this.f38063d.x0("KeyPositions", this.f38065f);
    }

    @qd.l
    public final q d(@qd.l Object obj) {
        return new q(obj);
    }

    public final float e() {
        return this.f38070k;
    }

    @qd.l
    public final c f() {
        return this.f38068i;
    }

    @qd.l
    public final androidx.constraintlayout.core.parser.h g() {
        Object objC;
        Object objC2;
        this.f38062c.z0("pathMotionArc", this.f38068i.g());
        this.f38062c.z0("from", this.f38060a);
        this.f38062c.z0("to", this.f38061b);
        this.f38062c.y0("staggered", this.f38070k);
        o2 o2Var = this.f38069j;
        if (o2Var != null) {
            this.f38062c.x0("onSwipe", this.f38067h);
            this.f38067h.z0("direction", o2Var.b().i());
            this.f38067h.y0("scale", o2Var.d());
            q qVarC = o2Var.c();
            if (qVarC != null && (objC2 = qVarC.c()) != null) {
                this.f38067h.z0("around", objC2.toString());
            }
            q qVarF = o2Var.f();
            if (qVarF != null && (objC = qVarF.c()) != null) {
                this.f38067h.z0("limitBounds", objC.toString());
            }
            this.f38067h.y0("threshold", o2Var.e());
            this.f38067h.z0("anchor", o2Var.a().c().toString());
            this.f38067h.z0("side", o2Var.i().h());
            this.f38067h.z0("touchUp", o2Var.h().h());
            this.f38067h.z0("mode", o2Var.g().e());
            this.f38067h.y0("maxVelocity", o2Var.g().d());
            this.f38067h.y0("maxAccel", o2Var.g().c());
            this.f38067h.y0("springMass", o2Var.g().h());
            this.f38067h.y0("springStiffness", o2Var.g().i());
            this.f38067h.y0("springDamping", o2Var.g().g());
            this.f38067h.y0("stopThreshold", o2Var.g().j());
            this.f38067h.z0("springBoundary", o2Var.g().f().e());
        }
        return this.f38062c;
    }

    @qd.m
    public final o2 h() {
        return this.f38069j;
    }

    public final void i(@qd.l q[] qVarArr, @qd.l Function1<? super h1, Unit> function1) {
        h1 h1Var = new h1((q[]) Arrays.copyOf(qVarArr, qVarArr.length));
        function1.invoke(h1Var);
        a();
        this.f38064e.Q(h1Var.e());
    }

    public final void j(@qd.l q[] qVarArr, @qd.l Function1<? super j1, Unit> function1) {
        j1 j1Var = new j1((q[]) Arrays.copyOf(qVarArr, qVarArr.length));
        function1.invoke(j1Var);
        b();
        this.f38066g.Q(j1Var.e());
    }

    public final void k(@qd.l q[] qVarArr, @qd.l Function1<? super l1, Unit> function1) {
        l1 l1Var = new l1((q[]) Arrays.copyOf(qVarArr, qVarArr.length));
        function1.invoke(l1Var);
        c();
        this.f38065f.Q(l1Var.e());
    }

    public final void l() {
        this.f38062c.clear();
        this.f38063d.clear();
        this.f38064e.clear();
        this.f38067h.clear();
    }

    public final void m(float f10) {
        this.f38070k = f10;
    }

    public final void n(@qd.l c cVar) {
        this.f38068i = cVar;
    }

    public final void o(@qd.m o2 o2Var) {
        this.f38069j = o2Var;
    }
}