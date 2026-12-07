package androidx.constraintlayout.compose;

import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConstraintLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@a9
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0003\u0018\u00002\u00020\u0001B(\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R(\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u001a\u0010\u001d\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Landroidx/constraintlayout/compose/v;", "Landroidx/compose/ui/layout/p0;", "Landroidx/constraintlayout/compose/q;", "ref", "Lkotlin/Function1;", "Landroidx/constraintlayout/compose/p;", "", "Lkotlin/ExtensionFunctionType;", "constrain", "<init>", "(Landroidx/constraintlayout/compose/q;Lkotlin/jvm/functions/Function1;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Landroidx/constraintlayout/compose/q;", "b", "()Landroidx/constraintlayout/compose/q;", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "c", "Ljava/lang/Object;", "e9", "()Ljava/lang/Object;", "layoutId", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class v implements androidx.compose.ui.layout.p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final q f38411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function1<p, Unit> f38412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Object f38413c;

    /* JADX WARN: Multi-variable type inference failed */
    public v(@qd.l q qVar, @qd.l Function1<? super p, Unit> function1) {
        this.f38411a = qVar;
        this.f38412b = function1;
        this.f38413c = qVar.c();
    }

    @qd.l
    public final Function1<p, Unit> a() {
        return this.f38412b;
    }

    @qd.l
    public final q b() {
        return this.f38411a;
    }

    @Override // androidx.compose.ui.layout.p0
    @qd.l
    public Object e9() {
        return this.f38413c;
    }

    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return Intrinsics.g(this.f38411a.c(), vVar.f38411a.c()) && this.f38412b == vVar.f38412b;
    }

    public int hashCode() {
        return this.f38412b.hashCode() + (this.f38411a.c().hashCode() * 31);
    }
}