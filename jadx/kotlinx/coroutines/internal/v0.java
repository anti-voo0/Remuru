package kotlinx.coroutines.internal;

import androidx.compose.foundation.lazy.layout.l3;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.u0;

/* JADX INFO: compiled from: ConcurrentLinkedList.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0081@\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0003B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0003HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0014\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0010R\u0017\u0010\u0019\u001a\u00028\u00008F¢\u0006\f\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016\u0088\u0001\u0004\u0092\u0001\u0004\u0018\u00010\u0003¨\u0006\u001a"}, d2 = {"Lkotlinx/coroutines/internal/v0;", "Lkotlinx/coroutines/internal/u0;", "S", "", "value", "b", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Object;", "h", "isClosed", "f", "(Ljava/lang/Object;)Lkotlinx/coroutines/internal/u0;", "e", "()V", "segment", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
public final class v0<S extends u0<S>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final Object f110496a;

    private /* synthetic */ v0(Object obj) {
        this.f110496a = obj;
    }

    public static final /* synthetic */ v0 a(Object obj) {
        return new v0(obj);
    }

    @qd.l
    public static <S extends u0<S>> Object b(@qd.m Object obj) {
        return obj;
    }

    public static boolean c(Object obj, Object obj2) {
        return (obj2 instanceof v0) && Intrinsics.g(obj, ((v0) obj2).f110496a);
    }

    public static final boolean d(Object obj, Object obj2) {
        return Intrinsics.g(obj, obj2);
    }

    public static /* synthetic */ void e() {
    }

    @qd.l
    public static final S f(Object obj) {
        if (obj == e.f110410b) {
            throw new IllegalStateException("Does not contain segment");
        }
        Intrinsics.n(obj, "null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
        return (S) obj;
    }

    public static int g(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public static final boolean h(Object obj) {
        return obj == e.f110410b;
    }

    public static String i(Object obj) {
        return l3.a("SegmentOrClosed(value=", obj, ')');
    }

    public boolean equals(Object obj) {
        return c(this.f110496a, obj);
    }

    public int hashCode() {
        return g(this.f110496a);
    }

    public final /* synthetic */ Object j() {
        return this.f110496a;
    }

    public String toString() {
        return i(this.f110496a);
    }
}