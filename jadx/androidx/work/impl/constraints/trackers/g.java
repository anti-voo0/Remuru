package androidx.work.impl.constraints.trackers;

import android.content.Context;
import androidx.annotation.c1;
import androidx.work.d0;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ConstraintTracker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\t\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0019\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00028\u0000H&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH&¢\u0006\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001a\u001a\u00020\u00038\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001bR \u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001bR$\u0010%\u001a\u00028\u00002\u0006\u0010\"\u001a\u00028\u00008F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010\u0010\"\u0004\b#\u0010$¨\u0006&"}, d2 = {"Landroidx/work/impl/constraints/trackers/g;", "T", "", "Landroid/content/Context;", "context", "Landroidx/work/impl/utils/taskexecutor/b;", "taskExecutor", "<init>", "(Landroid/content/Context;Landroidx/work/impl/utils/taskexecutor/b;)V", "Landroidx/work/impl/constraints/a;", "listener", "", "c", "(Landroidx/work/impl/constraints/a;)V", "g", "f", "()Ljava/lang/Object;", "i", "()V", "j", "a", "Landroidx/work/impl/utils/taskexecutor/b;", "b", "Landroid/content/Context;", "d", "()Landroid/content/Context;", "appContext", "Ljava/lang/Object;", "lock", "Ljava/util/LinkedHashSet;", "Ljava/util/LinkedHashSet;", "listeners", "e", "currentState", "newState", "h", "(Ljava/lang/Object;)V", "state", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@c1({c1.a.LIBRARY_GROUP})
@SourceDebugExtension({"SMAP\nConstraintTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConstraintTracker.kt\nandroidx/work/impl/constraints/trackers/ConstraintTracker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,113:1\n1855#2,2:114\n*S KotlinDebug\n*F\n+ 1 ConstraintTracker.kt\nandroidx/work/impl/constraints/trackers/ConstraintTracker\n*L\n90#1:114,2\n*E\n"})
public abstract class g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.work.impl.utils.taskexecutor.b f65289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Context f65290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Object f65291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final LinkedHashSet<androidx.work.impl.constraints.a<T>> f65292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private T f65293e;

    protected g(@qd.l Context context, @qd.l androidx.work.impl.utils.taskexecutor.b taskExecutor) {
        Intrinsics.p(context, "context");
        Intrinsics.p(taskExecutor, "taskExecutor");
        this.f65289a = taskExecutor;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.o(applicationContext, "context.applicationContext");
        this.f65290b = applicationContext;
        this.f65291c = new Object();
        this.f65292d = new LinkedHashSet<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(List list, g gVar) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((androidx.work.impl.constraints.a) it.next()).a(gVar.f65293e);
        }
    }

    public final void c(@qd.l androidx.work.impl.constraints.a<T> listener) {
        Intrinsics.p(listener, "listener");
        synchronized (this.f65291c) {
            try {
                if (this.f65292d.add(listener)) {
                    if (this.f65292d.size() == 1) {
                        this.f65293e = f();
                        d0 d0VarE = d0.e();
                        String unused = h.f65294a;
                        Objects.toString(this.f65293e);
                        d0VarE.getClass();
                        i();
                    }
                    listener.a(this.f65293e);
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @qd.l
    protected final Context d() {
        return this.f65290b;
    }

    public final T e() {
        T t10 = this.f65293e;
        return t10 == null ? f() : t10;
    }

    public abstract T f();

    public final void g(@qd.l androidx.work.impl.constraints.a<T> listener) {
        Intrinsics.p(listener, "listener");
        synchronized (this.f65291c) {
            try {
                if (this.f65292d.remove(listener) && this.f65292d.isEmpty()) {
                    j();
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(T t10) {
        synchronized (this.f65291c) {
            T t11 = this.f65293e;
            if (t11 == null || !t11.equals(t10)) {
                this.f65293e = t10;
                final List listA6 = CollectionsKt.a6(this.f65292d);
                this.f65289a.c().execute(new Runnable() { // from class: androidx.work.impl.constraints.trackers.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        g.b(listA6, this);
                    }
                });
                Unit unit = Unit.f107790a;
            }
        }
    }

    public abstract void i();

    public abstract void j();
}