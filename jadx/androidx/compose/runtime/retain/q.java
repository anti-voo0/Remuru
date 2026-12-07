package androidx.compose.runtime.retain;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: RetainedEffect.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B \u0012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000bJ\u000f\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u000bR%\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0010R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/compose/runtime/retain/q;", "Landroidx/compose/runtime/retain/p;", "Lkotlin/Function1;", "Landroidx/compose/runtime/retain/x;", "Landroidx/compose/runtime/retain/w;", "Lkotlin/ExtensionFunctionType;", "effect", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "c", "()V", "b", "a", "d", "e", "Lkotlin/jvm/functions/Function1;", "Landroidx/compose/runtime/retain/w;", "onRetire", "runtime-retain"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class q implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function1<x, w> f31077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private w f31078b;

    /* JADX WARN: Multi-variable type inference failed */
    public q(@qd.l Function1<? super x, ? extends w> function1) {
        this.f31077a = function1;
    }

    @Override // androidx.compose.runtime.retain.p
    public void a() {
    }

    @Override // androidx.compose.runtime.retain.p
    public void b() {
        w wVar = this.f31078b;
        if (wVar != null) {
            wVar.a();
        }
        this.f31078b = null;
    }

    @Override // androidx.compose.runtime.retain.p
    public void c() {
        this.f31078b = this.f31077a.invoke(v.f31083a);
    }

    @Override // androidx.compose.runtime.retain.p
    public void d() {
    }

    @Override // androidx.compose.runtime.retain.p
    public void e() {
    }
}