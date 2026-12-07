package androidx.window.layout.adapter.extensions;

import android.content.Context;
import androidx.annotation.b0;
import androidx.window.extensions.layout.WindowLayoutInfo;
import androidx.window.layout.v;
import androidx.window.reflection.Consumer2;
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

/* JADX INFO: compiled from: MulticastConsumerApi2.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.window.c(version = 2)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\u0003\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0010\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0001¢\u0006\u0004\b\u0010\u0010\u000fJ\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0018R \u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00010\u001a8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001b¨\u0006\u001d"}, d2 = {"Landroidx/window/layout/adapter/extensions/i;", "Landroidx/core/util/e;", "Landroidx/window/extensions/layout/WindowLayoutInfo;", "Landroidx/window/reflection/Consumer2;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "value", "", "a", "(Landroidx/window/extensions/layout/WindowLayoutInfo;)V", "Landroidx/window/layout/v;", "listener", "b", "(Landroidx/core/util/e;)V", "d", "", "c", "()Z", "Landroid/content/Context;", "Ljava/util/concurrent/locks/ReentrantLock;", "Ljava/util/concurrent/locks/ReentrantLock;", "globalLock", "Landroidx/window/layout/v;", "lastKnownValue", "", "Ljava/util/Set;", "registeredListeners", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMulticastConsumerApi2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MulticastConsumerApi2.kt\nandroidx/window/layout/adapter/extensions/MulticastConsumerApi2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,62:1\n1863#2,2:63\n1#3:65\n*S KotlinDebug\n*F\n+ 1 MulticastConsumerApi2.kt\nandroidx/window/layout/adapter/extensions/MulticastConsumerApi2\n*L\n43#1:63,2\n*E\n"})
public final class i implements androidx.core.util.e<WindowLayoutInfo>, Consumer2<WindowLayoutInfo> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final Context f64739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final ReentrantLock f64740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @m
    @b0("globalLock")
    private v f64741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    @b0("globalLock")
    private final Set<androidx.core.util.e<v>> f64742d;

    public i(@l Context context) {
        Intrinsics.p(context, "context");
        this.f64739a = context;
        this.f64740b = new ReentrantLock();
        this.f64742d = new LinkedHashSet();
    }

    @Override // androidx.core.util.e
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void accept(@l WindowLayoutInfo value) {
        Intrinsics.p(value, "value");
        ReentrantLock reentrantLock = this.f64740b;
        reentrantLock.lock();
        try {
            v vVarB = h.f64738a.b(this.f64739a, value);
            this.f64741c = vVarB;
            Iterator<T> it = this.f64742d.iterator();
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

    public final void b(@l androidx.core.util.e<v> listener) {
        Intrinsics.p(listener, "listener");
        ReentrantLock reentrantLock = this.f64740b;
        reentrantLock.lock();
        try {
            v vVar = this.f64741c;
            if (vVar != null) {
                listener.accept(vVar);
            }
            this.f64742d.add(listener);
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final boolean c() {
        return this.f64742d.isEmpty();
    }

    public final void d(@l androidx.core.util.e<v> listener) {
        Intrinsics.p(listener, "listener");
        ReentrantLock reentrantLock = this.f64740b;
        reentrantLock.lock();
        try {
            this.f64742d.remove(listener);
        } finally {
            reentrantLock.unlock();
        }
    }
}