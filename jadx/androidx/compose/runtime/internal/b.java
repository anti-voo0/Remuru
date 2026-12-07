package androidx.compose.runtime.internal;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Atomic.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0081@\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c\u0088\u0001\u0007\u0092\u0001\u00020\u0006¨\u0006\u001d"}, d2 = {"Landroidx/compose/runtime/internal/b;", "", "", "value", "c", "(Z)Landroidx/compose/runtime/internal/c;", "Landroidx/compose/runtime/internal/c;", "wrapped", "b", "(Landroidx/compose/runtime/internal/c;)Landroidx/compose/runtime/internal/c;", "g", "(Landroidx/compose/runtime/internal/c;)Z", "", "j", "(Landroidx/compose/runtime/internal/c;Z)V", "newValue", "h", "(Landroidx/compose/runtime/internal/c;Z)Z", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Landroidx/compose/runtime/internal/c;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final c f30504a;

    private /* synthetic */ b(c cVar) {
        this.f30504a = cVar;
    }

    public static final /* synthetic */ b a(c cVar) {
        return new b(cVar);
    }

    @qd.l
    public static c b(@qd.l c cVar) {
        return cVar;
    }

    @qd.l
    public static c c(boolean z10) {
        return new c(z10 ? 1 : 0);
    }

    public static c d(c cVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        return (i10 & 1) != 0 ? new c(0) : cVar;
    }

    public static boolean e(c cVar, Object obj) {
        return (obj instanceof b) && Intrinsics.g(cVar, ((b) obj).f30504a);
    }

    public static final boolean f(c cVar, c cVar2) {
        return Intrinsics.g(cVar, cVar2);
    }

    public static final boolean g(c cVar) {
        return cVar.get() != 0;
    }

    public static final boolean h(c cVar, boolean z10) {
        return cVar.compareAndSet(1, z10 ? 1 : 0);
    }

    public static int i(c cVar) {
        return cVar.hashCode();
    }

    public static final void j(c cVar, boolean z10) {
        cVar.set(z10 ? 1 : 0);
    }

    public static String k(c cVar) {
        return "AtomicBoolean(wrapped=" + cVar + ')';
    }

    public boolean equals(Object obj) {
        return e(this.f30504a, obj);
    }

    public int hashCode() {
        return this.f30504a.hashCode();
    }

    public final /* synthetic */ c l() {
        return this.f30504a;
    }

    public String toString() {
        return k(this.f30504a);
    }
}