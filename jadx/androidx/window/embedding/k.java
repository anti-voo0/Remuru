package androidx.window.embedding;

import android.app.Activity;
import android.graphics.Rect;
import android.util.ArrayMap;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.embedding.ActivityEmbeddingComponent;
import androidx.window.extensions.embedding.EmbeddedActivityWindowInfo;
import androidx.window.reflection.Consumer2;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActivityWindowInfoCallbackController.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.window.c(version = 6)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\t\b\u0011\u0018\u00002\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\u001a8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001bR>\u0010&\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\u0012\u00060\u001eR\u00020\u00000\u001d8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u001f\u0010 \u0012\u0004\b$\u0010%\u001a\u0004\b\u001f\u0010!\"\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Landroidx/window/embedding/k;", "", "Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;", "embeddingExtension", "<init>", "(Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;)V", "Landroid/app/Activity;", "activity", "Landroidx/core/util/e;", "Landroidx/window/embedding/m;", "callback", "", "c", "(Landroid/app/Activity;Landroidx/core/util/e;)V", "f", "(Landroidx/core/util/e;)V", "Landroidx/window/extensions/embedding/EmbeddedActivityWindowInfo;", "info", "h", "(Landroidx/window/extensions/embedding/EmbeddedActivityWindowInfo;)Landroidx/window/embedding/m;", "a", "Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;", "Ljava/util/concurrent/locks/ReentrantLock;", "b", "Ljava/util/concurrent/locks/ReentrantLock;", "globalLock", "Landroidx/window/extensions/core/util/function/Consumer;", "Landroidx/window/extensions/core/util/function/Consumer;", "extensionsCallback", "", "Landroidx/window/embedding/k$a;", "d", "Ljava/util/Map;", "()Ljava/util/Map;", "g", "(Ljava/util/Map;)V", "e", "()V", "callbacks", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final ActivityEmbeddingComponent f64499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final ReentrantLock f64500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    @androidx.annotation.b0("globalLock")
    private final Consumer<EmbeddedActivityWindowInfo> f64501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    @androidx.annotation.b0("globalLock")
    private Map<androidx.core.util.e<m>, a> f64502d;

    /* JADX INFO: compiled from: ActivityWindowInfoCallbackController.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\b\u0081\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R$\u0010\u001b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Landroidx/window/embedding/k$a;", "", "Landroid/app/Activity;", "activity", "Landroidx/core/util/e;", "Landroidx/window/embedding/m;", "callback", "<init>", "(Landroidx/window/embedding/k;Landroid/app/Activity;Landroidx/core/util/e;)V", "newInfo", "", "e", "(Landroidx/window/embedding/m;)Z", "Landroidx/window/extensions/embedding/EmbeddedActivityWindowInfo;", "extensionsActivityWindowInfo", "", "a", "(Landroidx/window/extensions/embedding/EmbeddedActivityWindowInfo;)V", "Landroid/app/Activity;", "b", "Landroidx/core/util/e;", "()Landroidx/core/util/e;", "c", "Landroidx/window/embedding/m;", "()Landroidx/window/embedding/m;", "d", "(Landroidx/window/embedding/m;)V", "lastReportedInfo", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @androidx.annotation.m1
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Activity f64503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final androidx.core.util.e<m> f64504b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.m
        private m f64505c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ k f64506d;

        public a(@qd.l k kVar, @qd.l Activity activity, androidx.core.util.e<m> callback) {
            Intrinsics.p(activity, "activity");
            Intrinsics.p(callback, "callback");
            this.f64506d = kVar;
            this.f64503a = activity;
            this.f64504b = callback;
        }

        private final boolean e(m mVar) {
            m mVar2 = this.f64505c;
            if (mVar2 == null) {
                return mVar.c();
            }
            if (mVar2.c() != mVar.c()) {
                return true;
            }
            if (mVar.c()) {
                return !mVar2.equals(mVar);
            }
            return false;
        }

        public final void a(@qd.l EmbeddedActivityWindowInfo extensionsActivityWindowInfo) {
            Intrinsics.p(extensionsActivityWindowInfo, "extensionsActivityWindowInfo");
            Activity activity = extensionsActivityWindowInfo.getActivity();
            Intrinsics.o(activity, "getActivity(...)");
            if (Intrinsics.g(this.f64503a, activity)) {
                m mVarH = this.f64506d.h(extensionsActivityWindowInfo);
                if (e(mVarH)) {
                    this.f64505c = mVarH;
                    this.f64504b.accept(mVarH);
                }
            }
        }

        @qd.l
        public final androidx.core.util.e<m> b() {
            return this.f64504b;
        }

        @qd.m
        public final m c() {
            return this.f64505c;
        }

        public final void d(@qd.m m mVar) {
            this.f64505c = mVar;
        }
    }

    public k(@qd.l ActivityEmbeddingComponent embeddingExtension) {
        Intrinsics.p(embeddingExtension, "embeddingExtension");
        this.f64499a = embeddingExtension;
        this.f64500b = new ReentrantLock();
        this.f64502d = new ArrayMap();
        androidx.window.h.f64717b.a().e(6);
        this.f64501c = new Consumer2() { // from class: androidx.window.embedding.j
            @Override // androidx.window.reflection.Consumer2
            public final void accept(Object obj) {
                k.b(this.f64476a, (EmbeddedActivityWindowInfo) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(k kVar, EmbeddedActivityWindowInfo info) {
        Intrinsics.p(info, "info");
        ReentrantLock reentrantLock = kVar.f64500b;
        reentrantLock.lock();
        try {
            Iterator<a> it = kVar.f64502d.values().iterator();
            while (it.hasNext()) {
                it.next().a(info);
            }
            Unit unit = Unit.f107790a;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @androidx.annotation.m1
    public static /* synthetic */ void e() {
    }

    public final void c(@qd.l Activity activity, @qd.l androidx.core.util.e<m> callback) {
        Intrinsics.p(activity, "activity");
        Intrinsics.p(callback, "callback");
        ReentrantLock reentrantLock = this.f64500b;
        reentrantLock.lock();
        try {
            if (this.f64502d.isEmpty()) {
                this.f64499a.setEmbeddedActivityWindowInfoCallback(new androidx.media3.exoplayer.dash.offline.b(), this.f64501c);
            }
            a aVar = new a(this, activity, callback);
            this.f64502d.put(callback, aVar);
            EmbeddedActivityWindowInfo embeddedActivityWindowInfo = this.f64499a.getEmbeddedActivityWindowInfo(activity);
            if (embeddedActivityWindowInfo != null) {
                aVar.a(embeddedActivityWindowInfo);
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @qd.l
    public final Map<androidx.core.util.e<m>, a> d() {
        return this.f64502d;
    }

    public final void f(@qd.l androidx.core.util.e<m> callback) {
        Intrinsics.p(callback, "callback");
        ReentrantLock reentrantLock = this.f64500b;
        reentrantLock.lock();
        try {
            if (this.f64502d.remove(callback) == null) {
                reentrantLock.unlock();
                return;
            }
            if (this.f64502d.isEmpty()) {
                this.f64499a.clearEmbeddedActivityWindowInfoCallback();
            }
            Unit unit = Unit.f107790a;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void g(@qd.l Map<androidx.core.util.e<m>, a> map) {
        Intrinsics.p(map, "<set-?>");
        this.f64502d = map;
    }

    @qd.l
    @androidx.annotation.m1
    public m h(@qd.l EmbeddedActivityWindowInfo info) {
        Intrinsics.p(info, "info");
        Rect rect = new Rect(info.getTaskBounds());
        Rect rect2 = new Rect(info.getActivityStackBounds());
        rect2.offset(-rect.left, -rect.top);
        return new m(info.isEmbedded(), rect, rect2);
    }
}