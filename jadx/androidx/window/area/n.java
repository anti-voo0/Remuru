package androidx.window.area;

import android.app.Activity;
import android.os.Binder;
import android.util.DisplayMetrics;
import androidx.annotation.x0;
import androidx.window.area.g;
import androidx.window.area.n;
import androidx.window.area.u;
import androidx.window.extensions.area.ExtensionWindowAreaPresentation;
import androidx.window.extensions.area.ExtensionWindowAreaStatus;
import androidx.window.extensions.area.WindowAreaComponent;
import androidx.window.layout.z;
import androidx.window.reflection.Consumer2;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.h0;
import kotlinx.coroutines.channels.j0;
import kotlinx.coroutines.channels.m0;

/* JADX INFO: compiled from: WindowAreaControllerImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.window.c(version = 3)
@androidx.window.core.f
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0007\b\u0001\u0018\u0000 E2\u00020\u0001:\u0003FGHB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010!\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J'\u0010%\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J/\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020'2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b)\u0010*J/\u0010+\u001a\u00020\b2\u0006\u0010(\u001a\u00020'2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001c\u00102\u001a\b\u0012\u0004\u0012\u00020\u00060/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00105\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00106\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u00104R\u0016\u00109\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010:\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u00108R0\u0010@\u001a\u001e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\u00160;j\u000e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\u0016`=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R \u0010D\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160B0A8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010C¨\u0006I"}, d2 = {"Landroidx/window/area/n;", "Landroidx/window/area/i;", "Landroidx/window/extensions/area/WindowAreaComponent;", "windowAreaComponent", "<init>", "(Landroidx/window/extensions/area/WindowAreaComponent;)V", "", "status", "", "z", "(I)V", "Landroidx/window/extensions/area/ExtensionWindowAreaStatus;", "extensionWindowAreaStatus", "A", "(Landroidx/window/extensions/area/ExtensionWindowAreaStatus;)V", "Landroidx/window/area/g$a;", "operation", "Landroidx/window/area/g$b;", "Landroidx/window/layout/w;", "metrics", "B", "(Landroidx/window/area/g$a;Landroidx/window/area/g$b;Landroidx/window/layout/w;)V", "Landroidx/window/area/u;", "windowAreaInfo", "", "v", "(Landroidx/window/area/u;)Z", "Landroid/app/Activity;", "activity", "Ljava/util/concurrent/Executor;", "executor", "Landroidx/window/area/x;", "windowAreaSessionCallback", "w", "(Landroid/app/Activity;Ljava/util/concurrent/Executor;Landroidx/window/area/x;)V", "Landroidx/window/area/v;", "windowAreaPresentationSessionCallback", "x", "(Landroid/app/Activity;Ljava/util/concurrent/Executor;Landroidx/window/area/v;)V", "Landroid/os/Binder;", "token", "j", "(Landroid/os/Binder;Landroid/app/Activity;Ljava/util/concurrent/Executor;Landroidx/window/area/x;)V", "h", "(Landroid/os/Binder;Landroid/app/Activity;Ljava/util/concurrent/Executor;Landroidx/window/area/v;)V", "e", "Landroidx/window/extensions/area/WindowAreaComponent;", "Landroidx/window/reflection/Consumer2;", "f", "Landroidx/window/reflection/Consumer2;", "rearDisplaySessionConsumer", "g", "Landroidx/window/area/g$b;", "currentRearDisplayModeStatus", "currentRearDisplayPresentationStatus", "i", "Z", "activeWindowAreaSession", "presentationSessionActive", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "k", "Ljava/util/HashMap;", "currentWindowAreaInfoMap", "Lkotlinx/coroutines/flow/i;", "", "()Lkotlinx/coroutines/flow/i;", "windowAreaInfos", "l", "c", "b", "a", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@x0(29)
public final class n extends i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final WindowAreaComponent f64164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Consumer2<Integer> f64165f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private g.b f64166g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private g.b f64167h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f64168i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f64169j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final HashMap<String, u> f64170k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private static final String f64163n = "WINDOW_AREA_REAR_DISPLAY";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    public static final a f64161l = new a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private static final String f64162m = ((ClassReference) Reflection.d(n.class)).V();

    /* JADX INFO: compiled from: WindowAreaControllerImpl.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Landroidx/window/area/n$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "REAR_DISPLAY_BINDER_DESCRIPTOR", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: WindowAreaControllerImpl.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0080\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Landroidx/window/area/n$b;", "Landroidx/window/reflection/Consumer2;", "", "Ljava/util/concurrent/Executor;", "executor", "Landroidx/window/area/v;", "windowAreaPresentationSessionCallback", "Landroidx/window/extensions/area/WindowAreaComponent;", "windowAreaComponent", "<init>", "(Landroidx/window/area/n;Ljava/util/concurrent/Executor;Landroidx/window/area/v;Landroidx/window/extensions/area/WindowAreaComponent;)V", "value", "", "b", "(I)V", "a", "Ljava/util/concurrent/Executor;", "Landroidx/window/area/v;", "c", "Landroidx/window/extensions/area/WindowAreaComponent;", "d", "I", "lastReportedSessionStatus", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class b implements Consumer2<Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Executor f64171a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final v f64172b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final WindowAreaComponent f64173c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f64174d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ n f64175e;

        public b(@qd.l n nVar, @qd.l Executor executor, @qd.l v windowAreaPresentationSessionCallback, WindowAreaComponent windowAreaComponent) {
            Intrinsics.p(executor, "executor");
            Intrinsics.p(windowAreaPresentationSessionCallback, "windowAreaPresentationSessionCallback");
            Intrinsics.p(windowAreaComponent, "windowAreaComponent");
            this.f64175e = nVar;
            this.f64171a = executor;
            this.f64172b = windowAreaPresentationSessionCallback;
            this.f64173c = windowAreaComponent;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(int i10, int i11, b bVar, n nVar) {
            if (i10 == 0) {
                nVar.f64169j = false;
                bVar.f64172b.a(null);
                return;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    String unused = n.f64162m;
                    return;
                } else {
                    bVar.f64172b.b(true);
                    return;
                }
            }
            if (i11 == 2) {
                bVar.f64172b.b(false);
                return;
            }
            v vVar = bVar.f64172b;
            WindowAreaComponent windowAreaComponent = bVar.f64173c;
            ExtensionWindowAreaPresentation rearDisplayPresentation = windowAreaComponent.getRearDisplayPresentation();
            Intrinsics.m(rearDisplayPresentation);
            vVar.c(new androidx.window.area.c(windowAreaComponent, rearDisplayPresentation, androidx.window.core.h.f64296a.a()));
        }

        @Override // androidx.window.reflection.Consumer2
        public /* bridge */ /* synthetic */ void accept(Integer num) {
            b(num.intValue());
        }

        public void b(final int i10) {
            final int i11 = this.f64174d;
            this.f64174d = i10;
            Executor executor = this.f64171a;
            final n nVar = this.f64175e;
            executor.execute(new Runnable() { // from class: androidx.window.area.o
                @Override // java.lang.Runnable
                public final void run() {
                    n.b.c(i10, i11, this, nVar);
                }
            });
        }
    }

    /* JADX INFO: compiled from: WindowAreaControllerImpl.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0016R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018¨\u0006\u001a"}, d2 = {"Landroidx/window/area/n$c;", "Landroidx/window/reflection/Consumer2;", "", "Ljava/util/concurrent/Executor;", "executor", "Landroidx/window/area/x;", "appCallback", "Landroidx/window/extensions/area/WindowAreaComponent;", "extensionsComponent", "<init>", "(Landroidx/window/area/n;Ljava/util/concurrent/Executor;Landroidx/window/area/x;Landroidx/window/extensions/area/WindowAreaComponent;)V", "", "f", "()V", "d", "value", "c", "(I)V", "a", "Ljava/util/concurrent/Executor;", "b", "Landroidx/window/area/x;", "Landroidx/window/extensions/area/WindowAreaComponent;", "Landroidx/window/area/w;", "Landroidx/window/area/w;", "session", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWindowAreaControllerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowAreaControllerImpl.kt\nandroidx/window/area/WindowAreaControllerImpl$RearDisplaySessionConsumer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,372:1\n1#2:373\n*E\n"})
    public final class c implements Consumer2<Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Executor f64176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final x f64177b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final WindowAreaComponent f64178c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.m
        private w f64179d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ n f64180e;

        public c(@qd.l n nVar, @qd.l Executor executor, @qd.l x appCallback, WindowAreaComponent extensionsComponent) {
            Intrinsics.p(executor, "executor");
            Intrinsics.p(appCallback, "appCallback");
            Intrinsics.p(extensionsComponent, "extensionsComponent");
            this.f64180e = nVar;
            this.f64176a = executor;
            this.f64177b = appCallback;
            this.f64178c = extensionsComponent;
        }

        private final void d() {
            this.f64180e.f64168i = false;
            this.f64179d = null;
            this.f64176a.execute(new Runnable() { // from class: androidx.window.area.q
                @Override // java.lang.Runnable
                public final void run() {
                    n.c.e(this.f64190a);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(c cVar) {
            cVar.f64177b.a(null);
        }

        private final void f() {
            final androidx.window.area.d dVar = new androidx.window.area.d(this.f64178c);
            this.f64179d = dVar;
            this.f64176a.execute(new Runnable() { // from class: androidx.window.area.p
                @Override // java.lang.Runnable
                public final void run() {
                    n.c.g(this.f64188a, dVar);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void g(c cVar, w wVar) {
            cVar.f64177b.b(wVar);
        }

        @Override // androidx.window.reflection.Consumer2
        public /* bridge */ /* synthetic */ void accept(Integer num) {
            c(num.intValue());
        }

        public void c(int i10) {
            if (i10 == 0) {
                d();
            } else {
                if (i10 == 1) {
                    f();
                    return;
                }
                if (androidx.window.core.d.f64282a.a() == androidx.window.core.o.STRICT) {
                    String unused = n.f64162m;
                }
                d();
            }
        }
    }

    /* JADX INFO: compiled from: WindowAreaControllerImpl.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/channels/j0;", "", "Landroidx/window/area/u;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/j0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.window.area.WindowAreaControllerImpl$windowAreaInfos$1", f = "WindowAreaControllerImpl.kt", i = {}, l = {org.objectweb.asm.w.E1}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<j0<? super List<? extends u>>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f64181a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f64182b;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void A(n nVar, j0 j0Var, ExtensionWindowAreaStatus extensionWindowAreaStatus) {
            nVar.A(extensionWindowAreaStatus);
            m0 m0VarC = j0Var.c();
            Collection collectionValues = nVar.f64170k.values();
            Intrinsics.o(collectionValues, "<get-values>(...)");
            m0VarC.n(CollectionsKt.a6(collectionValues));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit B(n nVar, Consumer2 consumer2, Consumer2 consumer22) {
            nVar.f64164e.removeRearDisplayStatusListener(consumer2);
            nVar.f64164e.removeRearDisplayPresentationStatusListener(consumer22);
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void z(n nVar, j0 j0Var, int i10) {
            nVar.z(i10);
            m0 m0VarC = j0Var.c();
            Collection collectionValues = nVar.f64170k.values();
            Intrinsics.o(collectionValues, "<get-values>(...)");
            m0VarC.n(CollectionsKt.a6(collectionValues));
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = n.this.new d(continuation);
            dVar.f64182b = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f64181a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final j0 j0Var = (j0) this.f64182b;
                final n nVar = n.this;
                final Consumer2 consumer2 = new Consumer2() { // from class: androidx.window.area.r
                    @Override // androidx.window.reflection.Consumer2
                    public final void accept(Object obj2) {
                        n.d.z(nVar, j0Var, ((Integer) obj2).intValue());
                    }
                };
                final n nVar2 = n.this;
                final Consumer2 consumer22 = new Consumer2() { // from class: androidx.window.area.s
                    @Override // androidx.window.reflection.Consumer2
                    public final void accept(Object obj2) {
                        n.d.A(nVar2, j0Var, (ExtensionWindowAreaStatus) obj2);
                    }
                };
                n.this.f64164e.addRearDisplayStatusListener(consumer2);
                n.this.f64164e.addRearDisplayPresentationStatusListener(consumer22);
                final n nVar3 = n.this;
                Function0 function0 = new Function0() { // from class: androidx.window.area.t
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return n.d.B(nVar3, consumer2, consumer22);
                    }
                };
                this.f64181a = 1;
                if (h0.b(j0Var, function0, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public final Object invoke(j0<? super List<u>> j0Var, Continuation<? super Unit> continuation) {
            return ((d) create(j0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public n(@qd.l WindowAreaComponent windowAreaComponent) {
        Intrinsics.p(windowAreaComponent, "windowAreaComponent");
        this.f64164e = windowAreaComponent;
        g.b.a aVar = g.b.f64148b;
        aVar.getClass();
        this.f64166g = g.b.a();
        aVar.getClass();
        this.f64167h = g.b.a();
        this.f64170k = new HashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(ExtensionWindowAreaStatus extensionWindowAreaStatus) {
        this.f64167h = d4.a.b(d4.a.f96414a, extensionWindowAreaStatus.getWindowAreaStatus(), this.f64169j, 0, 4, null);
        z.a aVar = z.f64861a;
        DisplayMetrics windowAreaDisplayMetrics = extensionWindowAreaStatus.getWindowAreaDisplayMetrics();
        Intrinsics.o(windowAreaDisplayMetrics, "getWindowAreaDisplayMetrics(...)");
        B(g.a.f64146d, this.f64167h, aVar.d(windowAreaDisplayMetrics));
    }

    private final void B(g.a aVar, g.b bVar, androidx.window.layout.w wVar) {
        u uVar = this.f64170k.get("WINDOW_AREA_REAR_DISPLAY");
        if (!Intrinsics.g(bVar, g.b.f64150d)) {
            if (uVar == null) {
                uVar = new u(wVar, u.a.f64204c, k.a("WINDOW_AREA_REAR_DISPLAY"), this.f64164e);
            }
            uVar.d().put(aVar, new g(aVar, bVar));
            uVar.h(wVar);
            this.f64170k.put("WINDOW_AREA_REAR_DISPLAY", uVar);
            return;
        }
        if (uVar != null) {
            if (v(uVar)) {
                this.f64170k.remove("WINDOW_AREA_REAR_DISPLAY");
            } else {
                uVar.d().put(aVar, new g(aVar, bVar));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(v vVar) {
        vVar.a(new IllegalArgumentException("Invalid WindowAreaInfo token"));
    }

    private final boolean v(u uVar) {
        for (g gVar : uVar.d().values()) {
            Intrinsics.o(gVar, "next(...)");
            if (!Intrinsics.g(gVar.b(), g.b.f64150d)) {
                return false;
            }
        }
        return true;
    }

    private final void w(Activity activity, Executor executor, x xVar) {
        if (Intrinsics.g(this.f64166g, g.b.f64153g)) {
            xVar.a(new IllegalStateException("The WindowArea feature is currently active, WindowAreaInfo#getActiveSessioncan be used to get an instance of the current active session"));
            return;
        }
        if (!Intrinsics.g(this.f64166g, g.b.f64152f)) {
            xVar.a(new IllegalStateException("The WindowArea feature is currently not available to be entered"));
            return;
        }
        this.f64168i = true;
        c cVar = new c(this, executor, xVar, this.f64164e);
        this.f64165f = cVar;
        this.f64164e.startRearDisplaySession(activity, cVar);
    }

    private final void x(Activity activity, Executor executor, v vVar) {
        if (!Intrinsics.g(this.f64167h, g.b.f64152f)) {
            vVar.a(new IllegalStateException("The WindowArea feature is currently not available to be entered"));
        } else {
            this.f64169j = true;
            this.f64164e.startRearDisplayPresentationSession(activity, new b(this, executor, vVar, this.f64164e));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(x xVar) {
        xVar.a(new IllegalArgumentException("Invalid WindowAreaInfo token"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z(int i10) {
        z.a aVar = z.f64861a;
        DisplayMetrics rearDisplayMetrics = this.f64164e.getRearDisplayMetrics();
        Intrinsics.o(rearDisplayMetrics, "getRearDisplayMetrics(...)");
        androidx.window.layout.w wVarD = aVar.d(rearDisplayMetrics);
        g.b bVarB = d4.a.b(d4.a.f96414a, i10, this.f64168i, 0, 4, null);
        this.f64166g = bVarB;
        B(g.a.f64145c, bVarB, wVarD);
    }

    @Override // androidx.window.area.i
    @qd.l
    public kotlinx.coroutines.flow.i<List<u>> f() {
        return kotlinx.coroutines.flow.k.r(new d(null));
    }

    @Override // androidx.window.area.i
    public void h(@qd.l Binder token, @qd.l Activity activity, @qd.l Executor executor, @qd.l final v windowAreaPresentationSessionCallback) {
        Intrinsics.p(token, "token");
        Intrinsics.p(activity, "activity");
        Intrinsics.p(executor, "executor");
        Intrinsics.p(windowAreaPresentationSessionCallback, "windowAreaPresentationSessionCallback");
        if (Intrinsics.g(token.getInterfaceDescriptor(), "WINDOW_AREA_REAR_DISPLAY")) {
            x(activity, executor, windowAreaPresentationSessionCallback);
        } else {
            executor.execute(new Runnable() { // from class: androidx.window.area.l
                @Override // java.lang.Runnable
                public final void run() {
                    n.u(windowAreaPresentationSessionCallback);
                }
            });
        }
    }

    @Override // androidx.window.area.i
    public void j(@qd.l Binder token, @qd.l Activity activity, @qd.l Executor executor, @qd.l final x windowAreaSessionCallback) {
        Intrinsics.p(token, "token");
        Intrinsics.p(activity, "activity");
        Intrinsics.p(executor, "executor");
        Intrinsics.p(windowAreaSessionCallback, "windowAreaSessionCallback");
        if (Intrinsics.g(token.getInterfaceDescriptor(), "WINDOW_AREA_REAR_DISPLAY")) {
            w(activity, executor, windowAreaSessionCallback);
        } else {
            executor.execute(new Runnable() { // from class: androidx.window.area.m
                @Override // java.lang.Runnable
                public final void run() {
                    n.y(windowAreaSessionCallback);
                }
            });
        }
    }
}