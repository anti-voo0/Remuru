package androidx.compose.animation;

import androidx.compose.animation.core.n3;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.y8;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BoundsAnimation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u001c\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007R\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J3\u0010\u0013\u001a\u00020\u00122\u001c\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007R\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$RW\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007R\b\u0012\u0004\u0012\u00020\u00050\u00042\u001c\u0010%\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007R\b\u0012\u0004\u0012\u00020\u00050\u00048F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b!\u0010(\"\u0004\b)\u0010*R+\u0010\f\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u000b8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010'\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R(\u00105\u001a\b\u0012\u0004\u0012\u00020\b008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u00101\u001a\u0004\b&\u00102\"\u0004\b3\u00104R;\u0010:\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u0001062\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u0001068F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b#\u0010'\u001a\u0004\b+\u00107\"\u0004\b8\u00109R\u0011\u0010=\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0013\u0010@\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0011\u0010B\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bA\u0010<¨\u0006\n"}, d2 = {"Landroidx/compose/animation/t;", "", "Landroidx/compose/animation/b2;", "transitionScope", "Landroidx/compose/animation/core/n3;", "", "transition", "Landroidx/compose/animation/core/n3$a;", "Lo0/j;", "Landroidx/compose/animation/core/u;", "animation", "Landroidx/compose/animation/y;", "boundsTransform", "Lkotlin/Function0;", "Lo0/g;", "momentumOffset", "<init>", "(Landroidx/compose/animation/b2;Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/y;Lkotlin/jvm/functions/Function0;)V", "", "q", "(Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/y;)V", "currentBounds", "targetBounds", "forcedBoundsTransform", "a", "(Lo0/j;Lo0/j;Landroidx/compose/animation/y;)V", "Landroidx/compose/animation/b2;", "j", "()Landroidx/compose/animation/b2;", "b", "Landroidx/compose/animation/core/n3;", "i", "()Landroidx/compose/animation/core/n3;", "c", "Lkotlin/jvm/functions/Function0;", "g", "()Lkotlin/jvm/functions/Function0;", "<set-?>", "d", "Landroidx/compose/runtime/e5;", "()Landroidx/compose/animation/core/n3$a;", "m", "(Landroidx/compose/animation/core/n3$a;)V", "e", "f", "()Landroidx/compose/animation/y;", "p", "(Landroidx/compose/animation/y;)V", "Landroidx/compose/animation/core/z0;", "Landroidx/compose/animation/core/z0;", "()Landroidx/compose/animation/core/z0;", "n", "(Landroidx/compose/animation/core/z0;)V", "animationSpec", "Landroidx/compose/runtime/d9;", "()Landroidx/compose/runtime/d9;", "o", "(Landroidx/compose/runtime/d9;)V", "animationState", "l", "()Z", "isRunning", "k", "()Lo0/j;", "value", "h", "target"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nBoundsAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BoundsAnimation.kt\nandroidx/compose/animation/BoundsAnimation\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,117:1\n85#2:118\n117#2,2:119\n85#2:121\n117#2,2:122\n85#2:124\n117#2,2:125\n*S KotlinDebug\n*F\n+ 1 BoundsAnimation.kt\nandroidx/compose/animation/BoundsAnimation\n*L\n40#1:118\n40#1:119,2\n55#1:121\n55#1:122,2\n70#1:124\n70#1:125,2\n*E\n"})
public final class t {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f7583h = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final b2 f7584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final n3<Boolean> f7585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Function0<o0.g> f7586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final e5 f7587d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final e5 f7588e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private androidx.compose.animation.core.z0<o0.j> f7589f = v.f7637a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final e5 f7590g = y8.g(null, null, 2, null);

    /* JADX INFO: compiled from: BoundsAnimation.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/animation/core/n3$b;", "", "Landroidx/compose/animation/core/z0;", "Lo0/j;", "d", "(Landroidx/compose/animation/core/n3$b;)Landroidx/compose/animation/core/z0;"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<n3.b<Boolean>, androidx.compose.animation.core.z0<o0.j>> {
        a() {
            super(1);
        }

        public final androidx.compose.animation.core.z0<o0.j> d(n3.b<Boolean> bVar) {
            return t.this.d();
        }

        @Override // kotlin.jvm.functions.Function1
        public androidx.compose.animation.core.z0<o0.j> invoke(n3.b<Boolean> bVar) {
            return t.this.d();
        }
    }

    /* JADX INFO: compiled from: BoundsAnimation.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lo0/j;", "d", "(Z)Lo0/j;"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function1<Boolean, o0.j> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o0.j f7593c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ o0.j f7594d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(o0.j jVar, o0.j jVar2) {
            super(1);
            this.f7593c = jVar;
            this.f7594d = jVar2;
        }

        public final o0.j d(boolean z10) {
            return z10 == t.this.i().y().booleanValue() ? this.f7593c : this.f7594d;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ o0.j invoke(Boolean bool) {
            return d(bool.booleanValue());
        }
    }

    public t(@qd.l b2 b2Var, @qd.l n3<Boolean> n3Var, @qd.l n3<Boolean>.a<o0.j, androidx.compose.animation.core.u> aVar, @qd.l y yVar, @qd.l Function0<o0.g> function0) {
        this.f7584a = b2Var;
        this.f7585b = n3Var;
        this.f7586c = function0;
        this.f7587d = y8.g(aVar, null, 2, null);
        this.f7588e = y8.g(yVar, null, 2, null);
    }

    public static /* synthetic */ void b(t tVar, o0.j jVar, o0.j jVar2, y yVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            yVar = null;
        }
        tVar.a(jVar, jVar2, yVar);
    }

    private final y f() {
        return (y) this.f7588e.getValue();
    }

    private final void m(n3<Boolean>.a<o0.j, androidx.compose.animation.core.u> aVar) {
        this.f7587d.setValue(aVar);
    }

    private final void p(y yVar) {
        this.f7588e.setValue(yVar);
    }

    public final void a(@qd.l o0.j jVar, @qd.l o0.j jVar2, @qd.m y yVar) {
        if (this.f7584a.o()) {
            if (e() == null) {
                if (yVar == null) {
                    yVar = f();
                }
                this.f7589f = yVar.a(jVar, jVar2);
            }
            o(c().a(new a(), new b(jVar2, jVar)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public final n3<Boolean>.a<o0.j, androidx.compose.animation.core.u> c() {
        return (n3.a) this.f7587d.getValue();
    }

    @qd.l
    public final androidx.compose.animation.core.z0<o0.j> d() {
        return this.f7589f;
    }

    @qd.m
    public final d9<o0.j> e() {
        return (d9) this.f7590g.getValue();
    }

    @qd.l
    public final Function0<o0.g> g() {
        return this.f7586c;
    }

    public final boolean h() {
        return this.f7585b.y().booleanValue();
    }

    @qd.l
    public final n3<Boolean> i() {
        return this.f7585b;
    }

    @qd.l
    public final b2 j() {
        return this.f7584a;
    }

    @qd.m
    public final o0.j k() {
        d9<o0.j> d9VarE;
        o0.j value;
        if (!this.f7584a.o() || (d9VarE = e()) == null || (value = d9VarE.getValue()) == null) {
            return null;
        }
        long jB = this.f7586c.invoke().B();
        o0.g.f114490b.getClass();
        return !o0.g.l(jB, o0.g.f114491c) ? value.T(jB) : value;
    }

    public final boolean l() {
        n3 n3VarU = this.f7585b;
        while (n3VarU.u() != null) {
            n3VarU = n3VarU.u();
            Intrinsics.m(n3VarU);
        }
        return !Intrinsics.g(n3VarU.p(), n3VarU.y());
    }

    public final void n(@qd.l androidx.compose.animation.core.z0<o0.j> z0Var) {
        this.f7589f = z0Var;
    }

    public final void o(@qd.m d9<o0.j> d9Var) {
        this.f7590g.setValue(d9Var);
    }

    public final void q(@qd.l n3<Boolean>.a<o0.j, androidx.compose.animation.core.u> aVar, @qd.l y yVar) {
        if (!Intrinsics.g(c(), aVar)) {
            m(aVar);
            o(null);
            this.f7589f = v.f7637a;
        }
        p(yVar);
    }
}