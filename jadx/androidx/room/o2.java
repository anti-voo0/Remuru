package androidx.room;

import androidx.annotation.c1;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SharedSQLiteStatement.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH$¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\bJ\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001aR\u001b\u0010\u001e\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u001c\u001a\u0004\b\u001d\u0010\b¨\u0006\u001f"}, d2 = {"Landroidx/room/o2;", "", "Landroidx/room/u1;", "database", "<init>", "(Landroidx/room/u1;)V", "Lv3/i;", "d", "()Lv3/i;", "", "canUseCached", "g", "(Z)Lv3/i;", "", "e", "()Ljava/lang/String;", "", "c", "()V", "b", "statement", "h", "(Lv3/i;)V", "a", "Landroidx/room/u1;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "lock", "Lkotlin/Lazy;", "f", "stmt", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class o2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final u1 f62474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final AtomicBoolean f62475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Lazy f62476c;

    public o2(@qd.l u1 database) {
        Intrinsics.p(database, "database");
        this.f62474a = database;
        this.f62475b = new AtomicBoolean(false);
        this.f62476c = LazyKt.c(new Function0() { // from class: androidx.room.n2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return o2.a(this.f62470a);
            }
        });
    }

    public static v3.i a(o2 o2Var) {
        return o2Var.d();
    }

    private final v3.i d() {
        return this.f62474a.m(e());
    }

    private final v3.i f() {
        return (v3.i) this.f62476c.getValue();
    }

    private final v3.i g(boolean z10) {
        return z10 ? f() : d();
    }

    private static final v3.i i(o2 o2Var) {
        return o2Var.d();
    }

    @qd.l
    public v3.i b() {
        c();
        return g(this.f62475b.compareAndSet(false, true));
    }

    protected void c() {
        this.f62474a.h();
    }

    @qd.l
    protected abstract String e();

    public void h(@qd.l v3.i statement) {
        Intrinsics.p(statement, "statement");
        if (statement == f()) {
            this.f62475b.set(false);
        }
    }
}