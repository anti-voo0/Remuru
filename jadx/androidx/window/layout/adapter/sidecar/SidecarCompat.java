package androidx.window.layout.adapter.sidecar;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.IBinder;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.b0;
import androidx.annotation.m1;
import androidx.core.content.d0;
import androidx.window.core.q;
import androidx.window.layout.adapter.sidecar.a;
import androidx.window.layout.v;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarDisplayFeature;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarProvider;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: SidecarCompat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 .2\u00020\u0001:\u0004\u0018/\u0013\u001fB\u001b\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u000fJ\u001d\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u000fJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0017¢\u0006\u0004\b\u001f\u0010 R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028G¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010$R \u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000b0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010&R&\u0010*\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0(0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010&R\u0018\u0010\u0012\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u00060"}, d2 = {"Landroidx/window/layout/adapter/sidecar/SidecarCompat;", "Landroidx/window/layout/adapter/sidecar/a;", "Landroidx/window/sidecar/SidecarInterface;", "sidecar", "Landroidx/window/layout/adapter/sidecar/f;", "sidecarAdapter", "<init>", "(Landroidx/window/sidecar/SidecarInterface;Landroidx/window/layout/adapter/sidecar/f;)V", "Landroid/content/Context;", "context", "(Landroid/content/Context;)V", "Landroid/app/Activity;", "activity", "", "l", "(Landroid/app/Activity;)V", "n", "Landroidx/window/layout/adapter/sidecar/a$a;", "extensionCallback", "b", "(Landroidx/window/layout/adapter/sidecar/a$a;)V", "Landroidx/window/layout/v;", "j", "(Landroid/app/Activity;)Landroidx/window/layout/v;", "c", "Landroid/os/IBinder;", "windowToken", "k", "(Landroid/os/IBinder;Landroid/app/Activity;)V", "d", "", "a", "()Z", "Landroidx/window/sidecar/SidecarInterface;", "i", "()Landroidx/window/sidecar/SidecarInterface;", "Landroidx/window/layout/adapter/sidecar/f;", "", "Ljava/util/Map;", "windowListenerRegisteredContexts", "Landroidx/core/util/e;", "Landroid/content/res/Configuration;", "componentCallbackMap", "Landroidx/window/layout/adapter/sidecar/SidecarCompat$b;", "e", "Landroidx/window/layout/adapter/sidecar/SidecarCompat$b;", "f", "TranslatingCallback", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SidecarCompat implements androidx.window.layout.adapter.sidecar.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @m
    private final SidecarInterface f64750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final f f64751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final Map<IBinder, Activity> f64752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final Map<Activity, androidx.core.util.e<Configuration>> f64753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @m
    private b f64754e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    private static final String f64749g = "SidecarCompat";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    public static final a f64748f = new a();

    /* JADX INFO: compiled from: SidecarCompat.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"Landroidx/window/layout/adapter/sidecar/SidecarCompat$TranslatingCallback;", "Landroidx/window/sidecar/SidecarInterface$SidecarCallback;", "<init>", "(Landroidx/window/layout/adapter/sidecar/SidecarCompat;)V", "onDeviceStateChanged", "", "newDeviceState", "Landroidx/window/sidecar/SidecarDeviceState;", "onWindowLayoutChanged", "windowToken", "Landroid/os/IBinder;", "newLayout", "Landroidx/window/sidecar/SidecarWindowLayoutInfo;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSidecarCompat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SidecarCompat.kt\nandroidx/window/layout/adapter/sidecar/SidecarCompat$TranslatingCallback\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,427:1\n1863#2,2:428\n*S KotlinDebug\n*F\n+ 1 SidecarCompat.kt\nandroidx/window/layout/adapter/sidecar/SidecarCompat$TranslatingCallback\n*L\n331#1:428,2\n*E\n"})
    public final class TranslatingCallback implements SidecarInterface.SidecarCallback {
        public TranslatingCallback() {
        }

        public void onDeviceStateChanged(@l SidecarDeviceState newDeviceState) {
            SidecarInterface sidecarInterfaceI;
            Intrinsics.p(newDeviceState, "newDeviceState");
            Collection<Activity> collectionValues = SidecarCompat.this.f64752c.values();
            SidecarCompat sidecarCompat = SidecarCompat.this;
            for (Activity activity : collectionValues) {
                IBinder iBinderA = SidecarCompat.f64748f.a(activity);
                SidecarWindowLayoutInfo windowLayoutInfo = null;
                if (iBinderA != null && (sidecarInterfaceI = sidecarCompat.i()) != null) {
                    windowLayoutInfo = sidecarInterfaceI.getWindowLayoutInfo(iBinderA);
                }
                b bVar = sidecarCompat.f64754e;
                if (bVar != null) {
                    bVar.a(activity, sidecarCompat.f64751b.i(windowLayoutInfo, newDeviceState));
                }
            }
        }

        public void onWindowLayoutChanged(@l IBinder windowToken, @l SidecarWindowLayoutInfo newLayout) {
            SidecarDeviceState sidecarDeviceState;
            Intrinsics.p(windowToken, "windowToken");
            Intrinsics.p(newLayout, "newLayout");
            Activity activity = (Activity) SidecarCompat.this.f64752c.get(windowToken);
            if (activity == null) {
                return;
            }
            f fVar = SidecarCompat.this.f64751b;
            SidecarInterface sidecarInterfaceI = SidecarCompat.this.i();
            if (sidecarInterfaceI == null || (sidecarDeviceState = sidecarInterfaceI.getDeviceState()) == null) {
                sidecarDeviceState = new SidecarDeviceState();
            }
            v vVarI = fVar.i(newLayout, sidecarDeviceState);
            b bVar = SidecarCompat.this.f64754e;
            if (bVar != null) {
                bVar.a(activity, vVarI);
            }
        }
    }

    /* JADX INFO: compiled from: SidecarCompat.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\f\u0010\rR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/window/layout/adapter/sidecar/SidecarCompat$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroidx/window/sidecar/SidecarInterface;", "b", "(Landroid/content/Context;)Landroidx/window/sidecar/SidecarInterface;", "Landroid/app/Activity;", "activity", "Landroid/os/IBinder;", "a", "(Landroid/app/Activity;)Landroid/os/IBinder;", "Landroidx/window/core/q;", "c", "()Landroidx/window/core/q;", "sidecarVersion", "", "TAG", "Ljava/lang/String;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @m
        public final IBinder a(@m Activity activity) {
            Window window;
            WindowManager.LayoutParams attributes;
            if (activity == null || (window = activity.getWindow()) == null || (attributes = window.getAttributes()) == null) {
                return null;
            }
            return attributes.token;
        }

        @m
        public final SidecarInterface b(@l Context context) {
            Intrinsics.p(context, "context");
            return SidecarProvider.getSidecarImpl(context.getApplicationContext());
        }

        @m
        public final q c() {
            try {
                String apiVersion = SidecarProvider.getApiVersion();
                if (TextUtils.isEmpty(apiVersion)) {
                    return null;
                }
                return q.f64317f.e(apiVersion);
            } catch (NoClassDefFoundError | UnsupportedOperationException unused) {
                return null;
            }
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: SidecarCompat.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\u00128\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Landroidx/window/layout/adapter/sidecar/SidecarCompat$b;", "Landroidx/window/layout/adapter/sidecar/a$a;", "callbackInterface", "<init>", "(Landroidx/window/layout/adapter/sidecar/a$a;)V", "Landroid/app/Activity;", "activity", "Landroidx/window/layout/v;", "newLayout", "", "a", "(Landroid/app/Activity;Landroidx/window/layout/v;)V", "b", "(Landroid/app/Activity;)V", "Landroidx/window/layout/adapter/sidecar/a$a;", "Ljava/util/concurrent/locks/ReentrantLock;", "Ljava/util/concurrent/locks/ReentrantLock;", "globalLock", "Ljava/util/WeakHashMap;", "c", "Ljava/util/WeakHashMap;", "activityWindowLayoutInfo", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSidecarCompat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SidecarCompat.kt\nandroidx/window/layout/adapter/sidecar/SidecarCompat$DistinctElementCallback\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,427:1\n1#2:428\n*E\n"})
    private static final class b implements a.InterfaceC0636a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final a.InterfaceC0636a f64756a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @l
        private final ReentrantLock f64757b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @l
        @b0("globalLock")
        private final WeakHashMap<Activity, v> f64758c;

        public b(@l a.InterfaceC0636a callbackInterface) {
            Intrinsics.p(callbackInterface, "callbackInterface");
            this.f64756a = callbackInterface;
            this.f64757b = new ReentrantLock();
            this.f64758c = new WeakHashMap<>();
        }

        @Override // androidx.window.layout.adapter.sidecar.a.InterfaceC0636a
        public void a(@l Activity activity, @l v newLayout) {
            Intrinsics.p(activity, "activity");
            Intrinsics.p(newLayout, "newLayout");
            ReentrantLock reentrantLock = this.f64757b;
            reentrantLock.lock();
            try {
                if (newLayout.equals(this.f64758c.get(activity))) {
                    return;
                }
                this.f64758c.put(activity, newLayout);
                reentrantLock.unlock();
                this.f64756a.a(activity, newLayout);
            } finally {
                reentrantLock.unlock();
            }
        }

        public final void b(@l Activity activity) {
            Intrinsics.p(activity, "activity");
            ReentrantLock reentrantLock = this.f64757b;
            reentrantLock.lock();
            try {
                this.f64758c.put(activity, null);
                Unit unit = Unit.f107790a;
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    /* JADX INFO: compiled from: SidecarCompat.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\"\u0010\u0014\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00040\u00040\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/window/layout/adapter/sidecar/SidecarCompat$c;", "Landroid/view/View$OnAttachStateChangeListener;", "Landroidx/window/layout/adapter/sidecar/SidecarCompat;", "sidecarCompat", "Landroid/app/Activity;", "activity", "<init>", "(Landroidx/window/layout/adapter/sidecar/SidecarCompat;Landroid/app/Activity;)V", "Landroid/view/View;", "view", "", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "a", "Landroidx/window/layout/adapter/sidecar/SidecarCompat;", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "b", "Ljava/lang/ref/WeakReference;", "activityWeakReference", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class c implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final SidecarCompat f64759a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @l
        private final WeakReference<Activity> f64760b;

        public c(@l SidecarCompat sidecarCompat, @l Activity activity) {
            Intrinsics.p(sidecarCompat, "sidecarCompat");
            Intrinsics.p(activity, "activity");
            this.f64759a = sidecarCompat;
            this.f64760b = new WeakReference<>(activity);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@l View view) {
            Intrinsics.p(view, "view");
            view.removeOnAttachStateChangeListener(this);
            Activity activity = this.f64760b.get();
            IBinder iBinderA = SidecarCompat.f64748f.a(activity);
            if (activity == null || iBinderA == null) {
                return;
            }
            this.f64759a.k(iBinderA, activity);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@l View view) {
            Intrinsics.p(view, "view");
        }
    }

    @m1
    public SidecarCompat(@m SidecarInterface sidecarInterface, @l f sidecarAdapter) {
        Intrinsics.p(sidecarAdapter, "sidecarAdapter");
        this.f64750a = sidecarInterface;
        this.f64751b = sidecarAdapter;
        this.f64752c = new LinkedHashMap();
        this.f64753d = new LinkedHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void l(final Activity activity) {
        if (this.f64753d.get(activity) == null && (activity instanceof d0)) {
            androidx.core.util.e<Configuration> eVar = new androidx.core.util.e() { // from class: androidx.window.layout.adapter.sidecar.g
                @Override // androidx.core.util.e
                public final void accept(Object obj) {
                    SidecarCompat.m(this.f64764a, activity, (Configuration) obj);
                }
            };
            this.f64753d.put(activity, eVar);
            ((d0) activity).addOnConfigurationChangedListener(eVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(SidecarCompat sidecarCompat, Activity activity, Configuration configuration) {
        b bVar = sidecarCompat.f64754e;
        if (bVar != null) {
            bVar.a(activity, sidecarCompat.j(activity));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void n(Activity activity) {
        androidx.core.util.e<Configuration> eVar = this.f64753d.get(activity);
        if (eVar == null) {
            return;
        }
        if (activity instanceof d0) {
            ((d0) activity).removeOnConfigurationChangedListener(eVar);
        }
        this.f64753d.remove(activity);
    }

    @Override // androidx.window.layout.adapter.sidecar.a
    @SuppressLint({"BanUncheckedReflection"})
    public boolean a() {
        Class<?> cls;
        Class<?> cls2;
        Class<?> cls3;
        Class<?> cls4;
        try {
            SidecarInterface sidecarInterface = this.f64750a;
            Method method = (sidecarInterface == null || (cls4 = sidecarInterface.getClass()) == null) ? null : cls4.getMethod("setSidecarCallback", SidecarInterface.SidecarCallback.class);
            Class<?> returnType = method != null ? method.getReturnType() : null;
            Class cls5 = Void.TYPE;
            if (!Intrinsics.g(returnType, cls5)) {
                throw new NoSuchMethodException("Illegal return type for 'setSidecarCallback': " + returnType);
            }
            SidecarInterface sidecarInterface2 = this.f64750a;
            if (sidecarInterface2 != null) {
                sidecarInterface2.getDeviceState();
            }
            SidecarInterface sidecarInterface3 = this.f64750a;
            if (sidecarInterface3 != null) {
                sidecarInterface3.onDeviceStateListenersChanged(true);
            }
            SidecarInterface sidecarInterface4 = this.f64750a;
            Method method2 = (sidecarInterface4 == null || (cls3 = sidecarInterface4.getClass()) == null) ? null : cls3.getMethod("getWindowLayoutInfo", IBinder.class);
            Class<?> returnType2 = method2 != null ? method2.getReturnType() : null;
            if (!Intrinsics.g(returnType2, SidecarWindowLayoutInfo.class)) {
                throw new NoSuchMethodException("Illegal return type for 'getWindowLayoutInfo': " + returnType2);
            }
            SidecarInterface sidecarInterface5 = this.f64750a;
            Method method3 = (sidecarInterface5 == null || (cls2 = sidecarInterface5.getClass()) == null) ? null : cls2.getMethod("onWindowLayoutChangeListenerAdded", IBinder.class);
            Class<?> returnType3 = method3 != null ? method3.getReturnType() : null;
            if (!Intrinsics.g(returnType3, cls5)) {
                throw new NoSuchMethodException("Illegal return type for 'onWindowLayoutChangeListenerAdded': " + returnType3);
            }
            SidecarInterface sidecarInterface6 = this.f64750a;
            Method method4 = (sidecarInterface6 == null || (cls = sidecarInterface6.getClass()) == null) ? null : cls.getMethod("onWindowLayoutChangeListenerRemoved", IBinder.class);
            Class<?> returnType4 = method4 != null ? method4.getReturnType() : null;
            if (!Intrinsics.g(returnType4, cls5)) {
                throw new NoSuchMethodException("Illegal return type for 'onWindowLayoutChangeListenerRemoved': " + returnType4);
            }
            SidecarDeviceState sidecarDeviceState = new SidecarDeviceState();
            try {
                sidecarDeviceState.posture = 3;
            } catch (NoSuchFieldError unused) {
                SidecarDeviceState.class.getMethod("setPosture", Integer.TYPE).invoke(sidecarDeviceState, 3);
                Object objInvoke = SidecarDeviceState.class.getMethod("getPosture", null).invoke(sidecarDeviceState, null);
                Intrinsics.n(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                if (((Integer) objInvoke).intValue() != 3) {
                    throw new Exception("Invalid device posture getter/setter");
                }
            }
            SidecarDisplayFeature sidecarDisplayFeature = new SidecarDisplayFeature();
            Rect rect = sidecarDisplayFeature.getRect();
            Intrinsics.o(rect, "getRect(...)");
            sidecarDisplayFeature.setRect(rect);
            sidecarDisplayFeature.getType();
            sidecarDisplayFeature.setType(1);
            SidecarWindowLayoutInfo sidecarWindowLayoutInfo = new SidecarWindowLayoutInfo();
            try {
                List list = sidecarWindowLayoutInfo.displayFeatures;
                return true;
            } catch (NoSuchFieldError unused2) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(sidecarDisplayFeature);
                SidecarWindowLayoutInfo.class.getMethod("setDisplayFeatures", List.class).invoke(sidecarWindowLayoutInfo, arrayList);
                Object objInvoke2 = SidecarWindowLayoutInfo.class.getMethod("getDisplayFeatures", null).invoke(sidecarWindowLayoutInfo, null);
                Intrinsics.n(objInvoke2, "null cannot be cast to non-null type kotlin.collections.List<androidx.window.sidecar.SidecarDisplayFeature>");
                if (arrayList.equals((List) objInvoke2)) {
                    return true;
                }
                throw new Exception("Invalid display feature getter/setter");
            }
        } catch (Throwable unused3) {
            return false;
        }
    }

    @Override // androidx.window.layout.adapter.sidecar.a
    public void b(@l a.InterfaceC0636a extensionCallback) {
        Intrinsics.p(extensionCallback, "extensionCallback");
        this.f64754e = new b(extensionCallback);
        SidecarInterface sidecarInterface = this.f64750a;
        if (sidecarInterface != null) {
            sidecarInterface.setSidecarCallback(new DistinctElementSidecarCallback(this.f64751b, new TranslatingCallback()));
        }
    }

    @Override // androidx.window.layout.adapter.sidecar.a
    public void c(@l Activity activity) {
        Intrinsics.p(activity, "activity");
        IBinder iBinderA = f64748f.a(activity);
        if (iBinderA != null) {
            k(iBinderA, activity);
        } else {
            activity.getWindow().getDecorView().addOnAttachStateChangeListener(new c(this, activity));
        }
    }

    @Override // androidx.window.layout.adapter.sidecar.a
    public void d(@l Activity activity) {
        SidecarInterface sidecarInterface;
        Intrinsics.p(activity, "activity");
        IBinder iBinderA = f64748f.a(activity);
        if (iBinderA == null) {
            return;
        }
        SidecarInterface sidecarInterface2 = this.f64750a;
        if (sidecarInterface2 != null) {
            sidecarInterface2.onWindowLayoutChangeListenerRemoved(iBinderA);
        }
        n(activity);
        b bVar = this.f64754e;
        if (bVar != null) {
            bVar.b(activity);
        }
        boolean z10 = this.f64752c.size() == 1;
        this.f64752c.remove(iBinderA);
        if (!z10 || (sidecarInterface = this.f64750a) == null) {
            return;
        }
        sidecarInterface.onDeviceStateListenersChanged(true);
    }

    @m
    @m1
    public final SidecarInterface i() {
        return this.f64750a;
    }

    @l
    @m1
    public final v j(@l Activity activity) {
        SidecarDeviceState sidecarDeviceState;
        Intrinsics.p(activity, "activity");
        IBinder iBinderA = f64748f.a(activity);
        if (iBinderA == null) {
            return new v(EmptyList.f107855a);
        }
        SidecarInterface sidecarInterface = this.f64750a;
        SidecarWindowLayoutInfo windowLayoutInfo = sidecarInterface != null ? sidecarInterface.getWindowLayoutInfo(iBinderA) : null;
        f fVar = this.f64751b;
        SidecarInterface sidecarInterface2 = this.f64750a;
        if (sidecarInterface2 == null || (sidecarDeviceState = sidecarInterface2.getDeviceState()) == null) {
            sidecarDeviceState = new SidecarDeviceState();
        }
        return fVar.i(windowLayoutInfo, sidecarDeviceState);
    }

    public final void k(@l IBinder windowToken, @l Activity activity) {
        SidecarInterface sidecarInterface;
        Intrinsics.p(windowToken, "windowToken");
        Intrinsics.p(activity, "activity");
        this.f64752c.put(windowToken, activity);
        SidecarInterface sidecarInterface2 = this.f64750a;
        if (sidecarInterface2 != null) {
            sidecarInterface2.onWindowLayoutChangeListenerAdded(windowToken);
        }
        if (this.f64752c.size() == 1 && (sidecarInterface = this.f64750a) != null) {
            sidecarInterface.onDeviceStateListenersChanged(false);
        }
        b bVar = this.f64754e;
        if (bVar != null) {
            bVar.a(activity, j(activity));
        }
        l(activity);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SidecarCompat(@l Context context) {
        this(f64748f.b(context), new f(null, 1, 0 == true ? 1 : 0));
        Intrinsics.p(context, "context");
    }
}