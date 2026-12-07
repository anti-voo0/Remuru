package coil3.util;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import coil3.util.w;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SystemCallbacks.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u0000 $2\u00020\u00012\u00020\u0002:\u0001\fB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J$\u0010\n\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007H\u0082\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\rR/\u0010\u0004\u001a\u0014\u0012\f\u0012\n \u0019*\u0004\u0018\u00010\u00030\u00030\u0018j\u0002`\u001a8\u0006¢\u0006\u0012\n\u0004\b\f\u0010\u001b\u0012\u0004\b\u001e\u0010\r\u001a\u0004\b\u001c\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010 R(\u0010\u000e\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b\u001e\u0010#\u0012\u0004\b(\u0010\r\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcoil3/util/a;", "Lcoil3/util/f0;", "Landroid/content/ComponentCallbacks2;", "Lcoil3/z;", "imageLoader", "<init>", "(Lcoil3/z;)V", "Lkotlin/Function1;", "", "block", "g", "(Lkotlin/jvm/functions/Function1;)V", "a", "()V", "shutdown", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "", "level", "onTrimMemory", "(I)V", "onLowMemory", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "Lcoil3/util/WeakReference;", "Ljava/lang/ref/WeakReference;", "b", "()Ljava/lang/ref/WeakReference;", "c", "Landroid/content/Context;", "Landroid/content/Context;", "application", "", "Z", "d", "()Z", "f", "(Z)V", "e", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSystemCallbacks.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SystemCallbacks.kt\ncoil3/util/AndroidSystemCallbacks\n+ 2 logging.kt\ncoil3/util/LoggingKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,77:1\n70#1,2:78\n70#1,2:80\n70#1:82\n71#1:88\n63#2,4:83\n1#3:87\n*S KotlinDebug\n*F\n+ 1 SystemCallbacks.kt\ncoil3/util/AndroidSystemCallbacks\n*L\n32#1:78,2\n50#1:80,2\n53#1:82\n53#1:88\n54#1:83,4\n*E\n"})
public final class a implements f0, ComponentCallbacks2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final WeakReference<coil3.z> f69617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private Context f69618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f69619c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final String f69616e = "AndroidSystemCallbacks";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final C0703a f69615d = new C0703a();

    /* JADX INFO: renamed from: coil3.util.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SystemCallbacks.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcoil3/util/a$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class C0703a {
        private C0703a() {
        }

        public C0703a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public a(@qd.l coil3.z zVar) {
        this.f69617a = new WeakReference<>(zVar);
    }

    public static /* synthetic */ void c() {
    }

    public static /* synthetic */ void e() {
    }

    private final void g(Function1<? super coil3.z, Unit> function1) {
        coil3.z zVar = this.f69617a.get();
        if (zVar != null) {
            function1.invoke(zVar);
        } else {
            shutdown();
        }
    }

    @Override // coil3.util.f0
    public synchronized void a() {
        try {
            coil3.z zVar = this.f69617a.get();
            if (zVar == null) {
                shutdown();
            } else if (this.f69618b == null) {
                Context contextJ = zVar.k().j();
                this.f69618b = contextJ;
                contextJ.registerComponentCallbacks(this);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @qd.l
    public final WeakReference<coil3.z> b() {
        return this.f69617a;
    }

    public final boolean d() {
        return this.f69619c;
    }

    public final void f(boolean z10) {
        this.f69619c = z10;
    }

    @Override // android.content.ComponentCallbacks
    public synchronized void onConfigurationChanged(@qd.l Configuration configuration) {
        if (this.f69617a.get() == null) {
            shutdown();
        }
    }

    @Override // android.content.ComponentCallbacks
    public synchronized void onLowMemory() {
        onTrimMemory(80);
    }

    @Override // android.content.ComponentCallbacks2
    public synchronized void onTrimMemory(int i10) {
        coil3.memory.e eVarF;
        try {
            coil3.z zVar = this.f69617a.get();
            if (zVar != null) {
                w wVarO = zVar.k().o();
                if (wVarO != null) {
                    w.a aVar = w.a.Verbose;
                    if (wVarO.b().compareTo(aVar) <= 0) {
                        wVarO.c("AndroidSystemCallbacks", aVar, "trimMemory, level=" + i10, null);
                    }
                }
                if (i10 >= 40) {
                    coil3.memory.e eVarF2 = zVar.f();
                    if (eVarF2 != null) {
                        eVarF2.clear();
                    }
                } else if (i10 >= 10 && (eVarF = zVar.f()) != null) {
                    eVarF.e(eVarF.m() / ((long) 2));
                }
            } else {
                shutdown();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // coil3.util.f0
    public synchronized void shutdown() {
        try {
            if (this.f69619c) {
                return;
            }
            this.f69619c = true;
            Context context = this.f69618b;
            if (context != null) {
                context.unregisterComponentCallbacks(this);
            }
            this.f69617a.clear();
        } catch (Throwable th) {
            throw th;
        }
    }
}