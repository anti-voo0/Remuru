package androidx.window.layout.adapter.extensions;

import android.content.Context;
import androidx.annotation.b0;
import androidx.annotation.m1;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.layout.v;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: ExtensionWindowBackendApi2.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.window.c(version = 2)
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0011\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R \u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR&\u0010!\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0004\u0012\u00020\b0\u001b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b \u0010\u001e¨\u0006\""}, d2 = {"Landroidx/window/layout/adapter/extensions/e;", "Landroidx/window/layout/adapter/extensions/d;", "Landroidx/window/extensions/layout/WindowLayoutComponent;", "component", "Landroidx/window/core/e;", "adapter", "<init>", "(Landroidx/window/extensions/layout/WindowLayoutComponent;Landroidx/window/core/e;)V", "Landroid/content/Context;", "context", "Ljava/util/concurrent/Executor;", "executor", "Landroidx/core/util/e;", "Landroidx/window/layout/v;", "callback", "", "f", "(Landroid/content/Context;Ljava/util/concurrent/Executor;Landroidx/core/util/e;)V", "e", "(Landroidx/core/util/e;)V", "", "d", "()Z", "Ljava/util/concurrent/locks/ReentrantLock;", "g", "Ljava/util/concurrent/locks/ReentrantLock;", "globalLock", "", "Landroidx/window/layout/adapter/extensions/i;", "h", "Ljava/util/Map;", "contextToListeners", "i", "listenerToContext", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class e extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    private final ReentrantLock f64735g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @l
    @b0("globalLock")
    private final Map<Context, i> f64736h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @l
    @b0("globalLock")
    private final Map<androidx.core.util.e<v>, Context> f64737i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(@l WindowLayoutComponent component, @l androidx.window.core.e adapter) {
        super(component, adapter);
        Intrinsics.p(component, "component");
        Intrinsics.p(adapter, "adapter");
        this.f64735g = new ReentrantLock();
        this.f64736h = new LinkedHashMap();
        this.f64737i = new LinkedHashMap();
    }

    @Override // androidx.window.layout.adapter.extensions.d, h4.a
    @m1
    public boolean d() {
        return (this.f64736h.isEmpty() && this.f64737i.isEmpty()) ? false : true;
    }

    @Override // androidx.window.layout.adapter.extensions.d, androidx.window.layout.adapter.extensions.c, h4.a
    public void e(@l androidx.core.util.e<v> callback) {
        Intrinsics.p(callback, "callback");
        ReentrantLock reentrantLock = this.f64735g;
        reentrantLock.lock();
        try {
            Context context = this.f64737i.get(callback);
            if (context == null) {
                reentrantLock.unlock();
                return;
            }
            i iVar = this.f64736h.get(context);
            if (iVar == null) {
                reentrantLock.unlock();
                return;
            }
            iVar.d(callback);
            this.f64737i.remove(callback);
            if (iVar.c()) {
                this.f64736h.remove(context);
                i().removeWindowLayoutInfoListener(iVar);
            }
            Unit unit = Unit.f107790a;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // androidx.window.layout.adapter.extensions.d, androidx.window.layout.adapter.extensions.c, h4.a
    public void f(@l Context context, @l Executor executor, @l androidx.core.util.e<v> callback) {
        Intrinsics.p(context, "context");
        Intrinsics.p(executor, "executor");
        Intrinsics.p(callback, "callback");
        ReentrantLock reentrantLock = this.f64735g;
        reentrantLock.lock();
        try {
            i iVar = this.f64736h.get(context);
            if (iVar != null) {
                iVar.b(callback);
                this.f64737i.put(callback, context);
            } else {
                i iVar2 = new i(context);
                this.f64736h.put(context, iVar2);
                this.f64737i.put(callback, context);
                iVar2.b(callback);
                i().addWindowLayoutInfoListener(context, iVar2);
            }
            Unit unit = Unit.f107790a;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}