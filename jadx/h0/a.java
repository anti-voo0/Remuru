package h0;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: PersistentOrderedSet.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006B\u0013\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\f\u0010\nR\u0019\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0015\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0014R\u0011\u0010\u0016\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0014¨\u0006\u0017"}, d2 = {"Lh0/a;", "", "previous", "next", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;)V", "()V", "(Ljava/lang/Object;)V", "newNext", "e", "(Ljava/lang/Object;)Lh0/a;", "newPrevious", "f", "a", "Ljava/lang/Object;", "d", "()Ljava/lang/Object;", "b", "c", "", "()Z", "hasNext", "hasPrevious", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f98164c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @m
    private final Object f98165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @m
    private final Object f98166b;

    public a(@m Object obj, @m Object obj2) {
        this.f98165a = obj;
        this.f98166b = obj2;
    }

    public final boolean a() {
        return this.f98166b != i0.c.f98396a;
    }

    public final boolean b() {
        return this.f98165a != i0.c.f98396a;
    }

    @m
    public final Object c() {
        return this.f98166b;
    }

    @m
    public final Object d() {
        return this.f98165a;
    }

    @l
    public final a e(@m Object obj) {
        return new a(this.f98165a, obj);
    }

    @l
    public final a f(@m Object obj) {
        return new a(obj, this.f98166b);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a() {
        i0.c cVar = i0.c.f98396a;
        this(cVar, cVar);
    }

    public a(@m Object obj) {
        this(obj, i0.c.f98396a);
    }
}