package androidx.activity;

import androidx.annotation.c1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FullyDrawnReporter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\nJ\u001b\u0010\u000e\u001a\u00020\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0010\u001a\u00020\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0011\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00178\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u001a8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001cR \u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u001f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010 R\u0014\u0010$\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010#R\u0011\u0010&\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010%¨\u0006'"}, d2 = {"Landroidx/activity/x0;", "", "Ljava/util/concurrent/Executor;", "executor", "Lkotlin/Function0;", "", "reportFullyDrawn", "<init>", "(Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function0;)V", "f", "()V", "c", "h", "callback", "b", "(Lkotlin/jvm/functions/Function0;)V", "g", "d", "a", "Ljava/util/concurrent/Executor;", "Lkotlin/jvm/functions/Function0;", "Ljava/lang/Object;", "lock", "", "I", "reporterCount", "", "e", "Z", "reportPosted", "reportedFullyDrawn", "", "Ljava/util/List;", "onReportCallbacks", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "reportRunnable", "()Z", "isFullyDrawnReported", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFullyDrawnReporter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FullyDrawnReporter.kt\nandroidx/activity/FullyDrawnReporter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,178:1\n1#2:179\n1863#3,2:180\n*S KotlinDebug\n*F\n+ 1 FullyDrawnReporter.kt\nandroidx/activity/FullyDrawnReporter\n*L\n143#1:180,2\n*E\n"})
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Executor f1503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function0<Unit> f1504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Object f1505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.b0("lock")
    private int f1506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.b0("lock")
    private boolean f1507e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.b0("lock")
    private boolean f1508f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    @androidx.annotation.b0("lock")
    private final List<Function0<Unit>> f1509g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final Runnable f1510h;

    public x0(@qd.l Executor executor, @qd.l Function0<Unit> reportFullyDrawn) {
        Intrinsics.p(executor, "executor");
        Intrinsics.p(reportFullyDrawn, "reportFullyDrawn");
        this.f1503a = executor;
        this.f1504b = reportFullyDrawn;
        this.f1505c = new Object();
        this.f1509g = new ArrayList();
        this.f1510h = new Runnable() { // from class: androidx.activity.w0
            @Override // java.lang.Runnable
            public final void run() {
                x0.i(this.f1501a);
            }
        };
    }

    private final void f() {
        if (this.f1507e || this.f1506d != 0) {
            return;
        }
        this.f1507e = true;
        this.f1503a.execute(this.f1510h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(x0 x0Var) {
        synchronized (x0Var.f1505c) {
            try {
                x0Var.f1507e = false;
                if (x0Var.f1506d == 0 && !x0Var.f1508f) {
                    x0Var.f1504b.invoke();
                    x0Var.d();
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(@qd.l Function0<Unit> callback) {
        boolean z10;
        Intrinsics.p(callback, "callback");
        synchronized (this.f1505c) {
            if (this.f1508f) {
                z10 = true;
            } else {
                this.f1509g.add(callback);
                z10 = false;
            }
        }
        if (z10) {
            callback.invoke();
        }
    }

    public final void c() {
        synchronized (this.f1505c) {
            try {
                if (!this.f1508f) {
                    this.f1506d++;
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final void d() {
        synchronized (this.f1505c) {
            try {
                this.f1508f = true;
                Iterator<T> it = this.f1509g.iterator();
                while (it.hasNext()) {
                    ((Function0) it.next()).invoke();
                }
                this.f1509g.clear();
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean e() {
        boolean z10;
        synchronized (this.f1505c) {
            z10 = this.f1508f;
        }
        return z10;
    }

    public final void g(@qd.l Function0<Unit> callback) {
        Intrinsics.p(callback, "callback");
        synchronized (this.f1505c) {
            this.f1509g.remove(callback);
            Unit unit = Unit.f107790a;
        }
    }

    public final void h() {
        int i10;
        synchronized (this.f1505c) {
            try {
                if (!this.f1508f && (i10 = this.f1506d) > 0) {
                    this.f1506d = i10 - 1;
                    f();
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}