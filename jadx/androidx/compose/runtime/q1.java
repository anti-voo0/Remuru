package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Effects.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B \u0012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bR%\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/compose/runtime/q1;", "Landroidx/compose/runtime/f7;", "Lkotlin/Function1;", "Landroidx/compose/runtime/s1;", "Landroidx/compose/runtime/r1;", "Lkotlin/ExtensionFunctionType;", "effect", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "j", "()V", "w", "q", "a", "Lkotlin/jvm/functions/Function1;", "b", "Landroidx/compose/runtime/r1;", "onDispose", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class q1 implements f7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function1<s1, r1> f31014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private r1 f31015b;

    /* JADX WARN: Multi-variable type inference failed */
    public q1(@qd.l Function1<? super s1, ? extends r1> function1) {
        this.f31014a = function1;
    }

    @Override // androidx.compose.runtime.f7
    public void j() {
        this.f31015b = this.f31014a.invoke(y1.f31629a);
    }

    @Override // androidx.compose.runtime.f7
    public void q() {
    }

    @Override // androidx.compose.runtime.f7
    public void w() {
        r1 r1Var = this.f31015b;
        if (r1Var != null) {
            r1Var.dispose();
        }
        this.f31015b = null;
    }
}