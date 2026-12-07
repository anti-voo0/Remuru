package androidx.work.impl.background.greedy;

import androidx.work.impl.x0;
import androidx.work.impl.z;
import androidx.work.t0;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;

/* JADX INFO: compiled from: TimeLimiter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Landroidx/work/impl/background/greedy/d;", "", "Landroidx/work/t0;", "runnableScheduler", "Landroidx/work/impl/x0;", "launcher", "", "timeoutMs", "<init>", "(Landroidx/work/t0;Landroidx/work/impl/x0;J)V", "Landroidx/work/impl/z;", "token", "", "c", "(Landroidx/work/impl/z;)V", "b", "a", "Landroidx/work/t0;", "Landroidx/work/impl/x0;", "J", "d", "Ljava/lang/Object;", "lock", "", "Ljava/lang/Runnable;", "e", "Ljava/util/Map;", "tracked", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimeLimiter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeLimiter.kt\nandroidx/work/impl/background/greedy/TimeLimiter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1#2:46\n*E\n"})
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final t0 f65087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final x0 f65088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f65089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final Object f65090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private final Map<z, Runnable> f65091e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public d(@l t0 runnableScheduler, @l x0 launcher) {
        this(runnableScheduler, launcher, 0L, 4, null);
        Intrinsics.p(runnableScheduler, "runnableScheduler");
        Intrinsics.p(launcher, "launcher");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(d dVar, z zVar) {
        dVar.f65088b.d(zVar, 3);
    }

    public final void b(@l z token) {
        Runnable runnableRemove;
        Intrinsics.p(token, "token");
        synchronized (this.f65090d) {
            runnableRemove = this.f65091e.remove(token);
        }
        if (runnableRemove != null) {
            this.f65087a.a(runnableRemove);
        }
    }

    public final void c(@l final z token) {
        Intrinsics.p(token, "token");
        Runnable runnable = new Runnable() { // from class: androidx.work.impl.background.greedy.c
            @Override // java.lang.Runnable
            public final void run() {
                d.d(this.f65085a, token);
            }
        };
        synchronized (this.f65090d) {
            this.f65091e.put(token, runnable);
        }
        this.f65087a.b(this.f65089c, runnable);
    }

    @JvmOverloads
    public d(@l t0 runnableScheduler, @l x0 launcher, long j10) {
        Intrinsics.p(runnableScheduler, "runnableScheduler");
        Intrinsics.p(launcher, "launcher");
        this.f65087a = runnableScheduler;
        this.f65088b = launcher;
        this.f65089c = j10;
        this.f65090d = new Object();
        this.f65091e = new LinkedHashMap();
    }

    public /* synthetic */ d(t0 t0Var, x0 x0Var, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(t0Var, x0Var, (i10 & 4) != 0 ? TimeUnit.MINUTES.toMillis(90L) : j10);
    }
}