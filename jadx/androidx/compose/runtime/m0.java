package androidx.compose.runtime;

import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: CompositionContext.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0011\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH ¢\u0006\u0004\b\n\u0010\u000bJ8\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0011\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH ¢\u0006\u0004\b\u0010\u0010\u0011J3\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH ¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u000fH ¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H ¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u000fH ¢\u0006\u0004\b\u001a\u0010\u0017J\u001d\u0010\u001e\u001a\u00020\u00072\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0010¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 H\u0010¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 H\u0010¢\u0006\u0004\b$\u0010#J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H ¢\u0006\u0004\b%\u0010\u0019J\u0017\u0010&\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H ¢\u0006\u0004\b&\u0010\u0019J\u000f\u0010(\u001a\u00020'H\u0010¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0007H\u0010¢\u0006\u0004\b*\u0010\u0003J\u000f\u0010+\u001a\u00020\u0007H\u0010¢\u0006\u0004\b+\u0010\u0003J\u0017\u0010.\u001a\u00020\u00072\u0006\u0010-\u001a\u00020,H ¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00072\u0006\u0010-\u001a\u00020,H ¢\u0006\u0004\b0\u0010/J+\u00105\u001a\u00020\u00072\u0006\u0010-\u001a\u00020,2\u0006\u00102\u001a\u0002012\n\u00104\u001a\u0006\u0012\u0002\b\u000303H ¢\u0006\u0004\b5\u00106J\u0019\u00107\u001a\u0004\u0018\u0001012\u0006\u0010-\u001a\u00020,H\u0010¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H ¢\u0006\u0004\b9\u0010\u0019J\u001d\u0010<\u001a\u00020;2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b<\u0010=R\u0018\u0010B\u001a\u00060>j\u0002`?8 X \u0004¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8 X \u0004¢\u0006\u0006\u001a\u0004\bD\u0010ER\u0014\u0010H\u001a\u00020C8 X \u0004¢\u0006\u0006\u001a\u0004\bG\u0010ER\u0014\u0010J\u001a\u00020C8 X \u0004¢\u0006\u0006\u001a\u0004\bI\u0010ER\u0014\u0010L\u001a\u00020C8 X \u0004¢\u0006\u0006\u001a\u0004\bK\u0010ER\u0016\u0010P\u001a\u0004\u0018\u00010M8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\bN\u0010OR\u0014\u0010T\u001a\u00020Q8&X¦\u0004¢\u0006\u0006\u001a\u0004\bR\u0010SR\u0016\u0010\u0005\u001a\u0004\u0018\u00010U8 X \u0004¢\u0006\u0006\u001a\u0004\bV\u0010W¨\u0006X"}, d2 = {"Landroidx/compose/runtime/m0;", "", "<init>", "()V", "Landroidx/compose/runtime/j1;", "composition", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "a", "(Landroidx/compose/runtime/j1;Lkotlin/jvm/functions/Function2;)V", "Landroidx/compose/runtime/p7;", "shouldPause", "Landroidx/collection/j3;", "Landroidx/compose/runtime/m6;", "b", "(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/p7;Lkotlin/jvm/functions/Function2;)Landroidx/collection/j3;", "invalidScopes", "s", "(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/p7;Landroidx/collection/j3;)Landroidx/collection/j3;", "scope", "w", "(Landroidx/compose/runtime/m6;)V", "o", "(Landroidx/compose/runtime/j1;)V", "p", "", "Landroidx/compose/runtime/tooling/j;", "table", "t", "(Ljava/util/Set;)V", "Landroidx/compose/runtime/h0;", "composer", "u", "(Landroidx/compose/runtime/h0;)V", "A", "v", "B", "Landroidx/compose/runtime/y5;", "j", "()Landroidx/compose/runtime/y5;", "z", "d", "Landroidx/compose/runtime/v4;", "reference", "n", "(Landroidx/compose/runtime/v4;)V", "c", "Landroidx/compose/runtime/u4;", "data", "Landroidx/compose/runtime/h;", "applier", "q", "(Landroidx/compose/runtime/v4;Landroidx/compose/runtime/u4;Landroidx/compose/runtime/h;)V", "r", "(Landroidx/compose/runtime/v4;)Landroidx/compose/runtime/u4;", "x", "action", "Landroidx/compose/runtime/m;", "y", "(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/m;", "", "Landroidx/compose/runtime/CompositeKeyHashCode;", "h", "()J", "compositeKeyHashCode", "", "f", "()Z", "collectingParameterInformation", "g", "collectingSourceInformation", "e", "collectingCallByInformation", "m", "stackTraceEnabled", "Landroidx/compose/runtime/b1;", "l", "()Landroidx/compose/runtime/b1;", "observerHolder", "Lkotlin/coroutines/CoroutineContext;", "k", "()Lkotlin/coroutines/CoroutineContext;", "effectCoroutineContext", "Landroidx/compose/runtime/l0;", "i", "()Landroidx/compose/runtime/l0;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public abstract class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f30867a = 0;

    public void A(@qd.l h0 h0Var) {
    }

    public abstract void B(@qd.l j1 j1Var);

    public abstract void a(@qd.l j1 j1Var, @qd.l Function2<? super h0, ? super Integer, Unit> function2);

    @qd.l
    public abstract androidx.collection.j3<m6> b(@qd.l j1 j1Var, @qd.l p7 p7Var, @qd.l Function2<? super h0, ? super Integer, Unit> function2);

    public abstract void c(@qd.l v4 v4Var);

    public void d() {
    }

    public abstract boolean e();

    public abstract boolean f();

    public abstract boolean g();

    public abstract long h();

    @qd.m
    public abstract l0 i();

    @qd.l
    public y5 j() {
        return n0.f30931a;
    }

    @qd.l
    public abstract CoroutineContext k();

    @qd.m
    public b1 l() {
        return null;
    }

    public abstract boolean m();

    public abstract void n(@qd.l v4 v4Var);

    public abstract void o(@qd.l j1 j1Var);

    public abstract void p(@qd.l m6 m6Var);

    public abstract void q(@qd.l v4 v4Var, @qd.l u4 u4Var, @qd.l h<?> hVar);

    @qd.m
    public u4 r(@qd.l v4 v4Var) {
        return null;
    }

    @qd.l
    public abstract androidx.collection.j3<m6> s(@qd.l j1 j1Var, @qd.l p7 p7Var, @qd.l androidx.collection.j3<m6> j3Var);

    public void t(@qd.l Set<androidx.compose.runtime.tooling.j> set) {
    }

    public void u(@qd.l h0 h0Var) {
    }

    public abstract void v(@qd.l j1 j1Var);

    public abstract void w(@qd.l m6 m6Var);

    public abstract void x(@qd.l j1 j1Var);

    @qd.l
    public abstract m y(@qd.l Function0<Unit> function0);

    public void z() {
    }
}