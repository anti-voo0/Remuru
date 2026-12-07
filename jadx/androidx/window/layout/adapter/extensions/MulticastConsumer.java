package androidx.window.layout.adapter.extensions;

import android.content.Context;
import androidx.annotation.b0;
import androidx.window.extensions.layout.WindowLayoutInfo;
import androidx.window.layout.v;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: MulticastConsumer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0001¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R \u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00010\u00198\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Landroidx/window/layout/adapter/extensions/MulticastConsumer;", "Landroidx/core/util/e;", "Landroidx/window/extensions/layout/WindowLayoutInfo;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "value", "", "accept", "(Landroidx/window/extensions/layout/WindowLayoutInfo;)V", "Landroidx/window/layout/v;", "listener", "a", "(Landroidx/core/util/e;)V", "c", "", "b", "()Z", "Landroid/content/Context;", "Ljava/util/concurrent/locks/ReentrantLock;", "Ljava/util/concurrent/locks/ReentrantLock;", "globalLock", "Landroidx/window/layout/v;", "lastKnownValue", "", "d", "Ljava/util/Set;", "registeredListeners", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMulticastConsumer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MulticastConsumer.kt\nandroidx/window/layout/adapter/extensions/MulticastConsumer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,58:1\n1863#2,2:59\n1#3:61\n*S KotlinDebug\n*F\n+ 1 MulticastConsumer.kt\nandroidx/window/layout/adapter/extensions/MulticastConsumer\n*L\n39#1:59,2\n*E\n"})
public final class MulticastConsumer implements androidx.core.util.e<WindowLayoutInfo> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final Context f64722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final ReentrantLock f64723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @m
    @b0("globalLock")
    private v f64724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    @b0("globalLock")
    private final Set<androidx.core.util.e<v>> f64725d;

    public MulticastConsumer(@l Context context) {
        Intrinsics.p(context, "context");
        this.f64722a = context;
        this.f64723b = new ReentrantLock();
        this.f64725d = new LinkedHashSet();
    }

    public final void a(@l androidx.core.util.e<v> listener) {
        Intrinsics.p(listener, "listener");
        ReentrantLock reentrantLock = this.f64723b;
        reentrantLock.lock();
        try {
            v vVar = this.f64724c;
            if (vVar != null) {
                listener.accept(vVar);
            }
            this.f64725d.add(listener);
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final boolean b() {
        return this.f64725d.isEmpty();
    }

    public final void c(@l androidx.core.util.e<v> listener) {
        Intrinsics.p(listener, "listener");
        ReentrantLock reentrantLock = this.f64723b;
        reentrantLock.lock();
        try {
            this.f64725d.remove(listener);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // androidx.core.util.e
    public void accept(@l WindowLayoutInfo value) {
        Intrinsics.p(value, "value");
        ReentrantLock reentrantLock = this.f64723b;
        reentrantLock.lock();
        try {
            v vVarB = h.f64738a.b(this.f64722a, value);
            this.f64724c = vVarB;
            Iterator<T> it = this.f64725d.iterator();
            while (it.hasNext()) {
                ((androidx.core.util.e) it.next()).accept(vVarB);
            }
            Unit unit = Unit.f107790a;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}