package androidx.window.layout.adapter.extensions;

import android.content.Context;
import androidx.annotation.c1;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.layout.m;
import androidx.window.layout.v;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: ExtensionWindowBackend.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J.\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\u000f\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H\u0097\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0097\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188WX\u0097\u0005¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Landroidx/window/layout/adapter/extensions/a;", "Lh4/a;", "backend", "<init>", "(Lh4/a;)V", "Landroid/content/Context;", "context", "Ljava/util/concurrent/Executor;", "executor", "Landroidx/core/util/e;", "Landroidx/window/layout/v;", "callback", "", "f", "(Landroid/content/Context;Ljava/util/concurrent/Executor;Landroidx/core/util/e;)V", "e", "(Landroidx/core/util/e;)V", "", "d", "()Z", "b", "(Landroid/content/Context;)Landroidx/window/layout/v;", "a", "Lh4/a;", "", "Landroidx/window/layout/m;", "c", "()Ljava/util/List;", "supportedPostures", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a implements h4.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    public static final C0635a f64726b = new C0635a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final h4.a f64727a;

    /* JADX INFO: renamed from: androidx.window.layout.adapter.extensions.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ExtensionWindowBackend.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/window/layout/adapter/extensions/a$a;", "", "<init>", "()V", "Landroidx/window/extensions/layout/WindowLayoutComponent;", "component", "Landroidx/window/core/e;", "adapter", "Lh4/a;", "a", "(Landroidx/window/extensions/layout/WindowLayoutComponent;Landroidx/window/core/e;)Lh4/a;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class C0635a {
        private C0635a() {
        }

        @l
        public final h4.a a(@l WindowLayoutComponent component, @l androidx.window.core.e adapter) {
            Intrinsics.p(component, "component");
            Intrinsics.p(adapter, "adapter");
            int iA = androidx.window.core.h.f64296a.a();
            return iA >= 9 ? new g(component, adapter) : iA >= 6 ? new f(component, adapter) : iA >= 2 ? new e(component, adapter) : iA == 1 ? new d(component, adapter) : new c();
        }

        public C0635a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public a(@l h4.a backend) {
        Intrinsics.p(backend, "backend");
        this.f64727a = backend;
    }

    @Override // h4.a
    @androidx.window.c(version = 9)
    @l
    public v b(@l Context context) {
        Intrinsics.p(context, "context");
        return this.f64727a.b(context);
    }

    @Override // h4.a
    @androidx.window.c(version = 6)
    @l
    public List<m> c() {
        return this.f64727a.c();
    }

    @Override // h4.a
    @c1({c1.a.LIBRARY})
    public boolean d() {
        return this.f64727a.d();
    }

    @Override // h4.a
    public void e(@l androidx.core.util.e<v> callback) {
        Intrinsics.p(callback, "callback");
        this.f64727a.e(callback);
    }

    @Override // h4.a
    public void f(@l Context context, @l Executor executor, @l androidx.core.util.e<v> callback) {
        Intrinsics.p(context, "context");
        Intrinsics.p(executor, "executor");
        Intrinsics.p(callback, "callback");
        this.f64727a.f(context, executor, callback);
    }
}