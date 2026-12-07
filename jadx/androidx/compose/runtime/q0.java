package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: Composition.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\u001a)\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a0\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0006*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0080\b¢\u0006\u0004\b\f\u0010\r\u001a!\u0010\u0012\u001a\u00020\u00012\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013\u001a!\u0010\u0015\u001a\u00020\u00142\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016\u001a#\u0010\u0017\u001a\u00020\u00072\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\"\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001a\"&\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00028\u0000X\u0080\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010\u001d\u0012\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001f\"\u0014\u0010%\u001a\u00020#8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010$\"\u0014\u0010'\u001a\u00020#8\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010$\"\u0014\u0010(\u001a\u00020#8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0004\u0010$\"\u0014\u0010)\u001a\u00020#8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010$¨\u0006*"}, d2 = {"T", "Landroidx/compose/runtime/l0;", "Landroidx/compose/runtime/d1;", "key", "e", "(Landroidx/compose/runtime/l0;Landroidx/compose/runtime/d1;)Ljava/lang/Object;", "R", "Landroidx/compose/runtime/j1;", "Landroidx/compose/runtime/p7;", "shouldPause", "Lkotlin/Function0;", "block", "h", "(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/p7;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/m0;", "parent", "a", "(Landroidx/compose/runtime/h;Landroidx/compose/runtime/m0;)Landroidx/compose/runtime/l0;", "Landroidx/compose/runtime/j7;", "c", "(Landroidx/compose/runtime/h;Landroidx/compose/runtime/m0;)Landroidx/compose/runtime/j7;", "b", "(Landroidx/compose/runtime/h;Landroidx/compose/runtime/m0;)Landroidx/compose/runtime/j1;", "", "Ljava/lang/Object;", "PendingApplyNoModifications", "Landroidx/compose/runtime/tooling/b0;", "Landroidx/compose/runtime/d1;", "f", "()Landroidx/compose/runtime/d1;", "g", "()V", "ObservableCompositionServiceKey", "", "I", "RUNNING", "d", "DEACTIVATED", "INCONSISTENT", "DISPOSED", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final Object f31008a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final d1<androidx.compose.runtime.tooling.b0> f31009b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f31010c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f31011d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f31012e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f31013f = 3;

    /* JADX INFO: compiled from: Composition.kt */
    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"androidx/compose/runtime/q0$a", "Landroidx/compose/runtime/d1;", "Landroidx/compose/runtime/tooling/b0;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements d1<androidx.compose.runtime.tooling.b0> {
        a() {
        }
    }

    @qd.l
    public static final l0 a(@qd.l h<?> hVar, @qd.l m0 m0Var) {
        return new p0(m0Var, hVar);
    }

    @qd.l
    @qd.p
    public static final j1 b(@qd.l h<?> hVar, @qd.l m0 m0Var) {
        return new p0(m0Var, hVar);
    }

    @qd.l
    public static final j7 c(@qd.l h<?> hVar, @qd.l m0 m0Var) {
        return new p0(m0Var, hVar);
    }

    @qd.m
    public static final <T> T e(@qd.l l0 l0Var, @qd.l d1<T> d1Var) {
        e1 e1Var = l0Var instanceof e1 ? (e1) l0Var : null;
        if (e1Var != null) {
            return (T) e1Var.i(d1Var);
        }
        return null;
    }

    @qd.l
    public static final d1<androidx.compose.runtime.tooling.b0> f() {
        return f31009b;
    }

    public static /* synthetic */ void g() {
    }

    public static final <R> R h(@qd.l j1 j1Var, @qd.l p7 p7Var, @qd.l Function0<? extends R> function0) {
        p7 p7VarX0 = j1Var.x0(p7Var);
        try {
            return function0.invoke();
        } finally {
            j1Var.x0(p7VarX0);
        }
    }
}