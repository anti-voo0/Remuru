package androidx.window.layout.adapter.extensions;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.b0;
import androidx.annotation.m1;
import androidx.window.core.e;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.extensions.layout.WindowLayoutInfo;
import androidx.window.layout.v;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import qd.l;

/* JADX INFO: compiled from: ExtensionWindowBackendApi1.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.window.c(version = 1)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR \u0010$\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010#R&\u0010%\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0004\u0012\u00020\b0!8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010#R \u0010'\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020&0!8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010#¨\u0006("}, d2 = {"Landroidx/window/layout/adapter/extensions/d;", "Landroidx/window/layout/adapter/extensions/c;", "Landroidx/window/extensions/layout/WindowLayoutComponent;", "component", "Landroidx/window/core/e;", "consumerAdapter", "<init>", "(Landroidx/window/extensions/layout/WindowLayoutComponent;Landroidx/window/core/e;)V", "Landroid/content/Context;", "context", "Ljava/util/concurrent/Executor;", "executor", "Landroidx/core/util/e;", "Landroidx/window/layout/v;", "callback", "", "f", "(Landroid/content/Context;Ljava/util/concurrent/Executor;Landroidx/core/util/e;)V", "e", "(Landroidx/core/util/e;)V", "", "d", "()Z", "a", "Landroidx/window/extensions/layout/WindowLayoutComponent;", "i", "()Landroidx/window/extensions/layout/WindowLayoutComponent;", "b", "Landroidx/window/core/e;", "Ljava/util/concurrent/locks/ReentrantLock;", "c", "Ljava/util/concurrent/locks/ReentrantLock;", "globalLock", "", "Landroidx/window/layout/adapter/extensions/MulticastConsumer;", "Ljava/util/Map;", "contextToListeners", "listenerToContext", "Landroidx/window/core/e$b;", "consumerToToken", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class d extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final WindowLayoutComponent f64729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final androidx.window.core.e f64730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final ReentrantLock f64731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    @b0("globalLock")
    private final Map<Context, MulticastConsumer> f64732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    @b0("globalLock")
    private final Map<androidx.core.util.e<v>, Context> f64733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    @b0("globalLock")
    private final Map<MulticastConsumer, e.b> f64734f;

    /* JADX INFO: compiled from: ExtensionWindowBackendApi1.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class a extends FunctionReferenceImpl implements Function1<WindowLayoutInfo, Unit> {
        a(Object obj) {
            super(1, obj, MulticastConsumer.class, "accept", "accept(Landroidx/window/extensions/layout/WindowLayoutInfo;)V", 0);
        }

        public final void i(WindowLayoutInfo p02) {
            Intrinsics.p(p02, "p0");
            ((MulticastConsumer) this.receiver).accept(p02);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(WindowLayoutInfo windowLayoutInfo) {
            i(windowLayoutInfo);
            return Unit.f107790a;
        }
    }

    public d(@l WindowLayoutComponent component, @l androidx.window.core.e consumerAdapter) {
        Intrinsics.p(component, "component");
        Intrinsics.p(consumerAdapter, "consumerAdapter");
        this.f64729a = component;
        this.f64730b = consumerAdapter;
        this.f64731c = new ReentrantLock();
        this.f64732d = new LinkedHashMap();
        this.f64733e = new LinkedHashMap();
        this.f64734f = new LinkedHashMap();
    }

    @Override // h4.a
    @m1
    public boolean d() {
        return (this.f64732d.isEmpty() && this.f64733e.isEmpty() && this.f64734f.isEmpty()) ? false : true;
    }

    @Override // androidx.window.layout.adapter.extensions.c, h4.a
    public void e(@l androidx.core.util.e<v> callback) {
        Intrinsics.p(callback, "callback");
        ReentrantLock reentrantLock = this.f64731c;
        reentrantLock.lock();
        try {
            Context context = this.f64733e.get(callback);
            if (context == null) {
                reentrantLock.unlock();
                return;
            }
            MulticastConsumer multicastConsumer = this.f64732d.get(context);
            if (multicastConsumer == null) {
                reentrantLock.unlock();
                return;
            }
            multicastConsumer.c(callback);
            this.f64733e.remove(callback);
            if (multicastConsumer.b()) {
                this.f64732d.remove(context);
                e.b bVarRemove = this.f64734f.remove(multicastConsumer);
                if (bVarRemove != null) {
                    bVarRemove.dispose();
                }
            }
            Unit unit = Unit.f107790a;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // androidx.window.layout.adapter.extensions.c, h4.a
    public void f(@l Context context, @l Executor executor, @l androidx.core.util.e<v> callback) {
        Intrinsics.p(context, "context");
        Intrinsics.p(executor, "executor");
        Intrinsics.p(callback, "callback");
        ReentrantLock reentrantLock = this.f64731c;
        reentrantLock.lock();
        try {
            MulticastConsumer multicastConsumer = this.f64732d.get(context);
            if (multicastConsumer != null) {
                multicastConsumer.a(callback);
                this.f64733e.put(callback, context);
            } else {
                MulticastConsumer multicastConsumer2 = new MulticastConsumer(context);
                this.f64732d.put(context, multicastConsumer2);
                this.f64733e.put(callback, context);
                multicastConsumer2.a(callback);
                if (!(context instanceof Activity)) {
                    multicastConsumer2.accept(new WindowLayoutInfo(EmptyList.f107855a));
                    reentrantLock.unlock();
                    return;
                } else {
                    this.f64734f.put(multicastConsumer2, this.f64730b.e(this.f64729a, Reflection.d(WindowLayoutInfo.class), "addWindowLayoutInfoListener", "removeWindowLayoutInfoListener", (Activity) context, new a(multicastConsumer2)));
                }
            }
            Unit unit = Unit.f107790a;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @l
    public final WindowLayoutComponent i() {
        return this.f64729a;
    }
}