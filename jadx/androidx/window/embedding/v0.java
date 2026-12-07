package androidx.window.embedding;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import androidx.window.embedding.c4;
import androidx.window.embedding.q0;
import androidx.window.embedding.s0;
import androidx.window.embedding.v0;
import androidx.window.extensions.embedding.ActivityEmbeddingComponent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: ExtensionEmbeddingBackend.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0005PD[/UB\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0017¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0017¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0011H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0011H\u0017¢\u0006\u0004\b\u001b\u0010\u001aJ3\u0010\"\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0012\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001eH\u0016¢\u0006\u0004\b\"\u0010#J#\u0010%\u001a\u00020\u00152\u0012\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001eH\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010-\u001a\u00020\b2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H\u0017¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00152\u0006\u0010*\u001a\u00020)H\u0017¢\u0006\u0004\b/\u00100J#\u00105\u001a\u00020\u00152\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020301H\u0017¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0015H\u0017¢\u0006\u0004\b7\u00108J\u0019\u00109\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b9\u0010\u000fJ\u001f\u0010=\u001a\u00020:2\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020\rH\u0017¢\u0006\u0004\b=\u0010>J\u001f\u0010A\u001a\u00020:2\u0006\u0010;\u001a\u00020:2\u0006\u0010@\u001a\u00020?H\u0017¢\u0006\u0004\bA\u0010BJ\u001d\u0010D\u001a\u00020\u00152\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\r0\u0010H\u0017¢\u0006\u0004\bD\u0010\u0017J\u0017\u0010G\u001a\u00020\u00152\u0006\u0010F\u001a\u00020EH\u0017¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u0015H\u0017¢\u0006\u0004\bI\u00108J\u001f\u0010L\u001a\u00020\u00152\u0006\u0010J\u001a\u00020 2\u0006\u0010K\u001a\u000203H\u0017¢\u0006\u0004\bL\u0010MJ#\u0010P\u001a\u00020\u00152\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020N\u0012\u0004\u0012\u00020O01H\u0017¢\u0006\u0004\bP\u00106J\u000f\u0010Q\u001a\u00020\u0015H\u0017¢\u0006\u0004\bQ\u00108J\u001f\u0010U\u001a\u00020\u00152\u0006\u0010S\u001a\u00020R2\u0006\u0010T\u001a\u00020OH\u0017¢\u0006\u0004\bU\u0010VJ-\u0010Y\u001a\u00020\u00152\u0006\u0010S\u001a\u00020R2\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010X\u001a\b\u0012\u0004\u0012\u00020W0\u001eH\u0017¢\u0006\u0004\bY\u0010ZJ\u001d\u0010[\u001a\u00020\u00152\f\u0010X\u001a\b\u0012\u0004\u0012\u00020W0\u001eH\u0017¢\u0006\u0004\b[\u0010&J%\u0010]\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u000b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\\0\u001eH\u0017¢\u0006\u0004\b]\u0010^J\u001d\u0010_\u001a\u00020\u00152\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\\0\u001eH\u0017¢\u0006\u0004\b_\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010`R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR&\u0010l\u001a\b\u0012\u0004\u0012\u00020g0f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bD\u0010h\u0012\u0004\bk\u00108\u001a\u0004\bi\u0010jR\u0018\u0010o\u001a\u00060mR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010nR\u0014\u0010r\u001a\u00020p8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b5\u0010qR\u001b\u0010w\u001a\u00020s8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bI\u0010t\u001a\u0004\bu\u0010v¨\u0006x"}, d2 = {"Landroidx/window/embedding/v0;", "Landroidx/window/embedding/j0;", "Landroid/content/Context;", "applicationContext", "Landroidx/window/embedding/s0;", "embeddingExtension", "<init>", "(Landroid/content/Context;Landroidx/window/embedding/s0;)V", "", "G", "()Z", "Landroid/app/Activity;", "activity", "Landroidx/window/embedding/h;", "H", "(Landroid/app/Activity;)Landroidx/window/embedding/h;", "", "Landroidx/window/embedding/t0;", "B", "()Ljava/util/Set;", "rules", "", "h", "(Ljava/util/Set;)V", "rule", "u", "(Landroidx/window/embedding/t0;)V", "w", "Ljava/util/concurrent/Executor;", "executor", "Landroidx/core/util/e;", "", "Landroidx/window/embedding/f4;", "callback", "A", "(Landroid/app/Activity;Ljava/util/concurrent/Executor;Landroidx/core/util/e;)V", "consumer", "v", "(Landroidx/core/util/e;)V", "m", "(Landroid/app/Activity;)Z", "", "taskId", "Landroidx/window/embedding/i4;", "splitPinRule", "q", "(ILandroidx/window/embedding/i4;)Z", "c", "(I)V", "Lkotlin/Function1;", "Landroidx/window/embedding/b4;", "Landroidx/window/embedding/z3;", "calculator", "f", "(Lkotlin/jvm/functions/Function1;)V", "p", "()V", "z", "Landroid/os/Bundle;", "options", "activityStack", "j", "(Landroid/os/Bundle;Landroidx/window/embedding/h;)Landroid/os/Bundle;", "Landroidx/window/embedding/i1;", "overlayCreateParams", "n", "(Landroid/os/Bundle;Landroidx/window/embedding/i1;)Landroid/os/Bundle;", "activityStacks", "d", "Landroidx/window/embedding/r0;", "embeddingConfig", "l", "(Landroidx/window/embedding/r0;)V", "g", "splitInfo", "splitAttributes", "i", "(Landroidx/window/embedding/f4;Landroidx/window/embedding/z3;)V", "Landroidx/window/embedding/z0;", "Landroidx/window/embedding/y0;", "b", "o", "", "overlayTag", "overlayAttributes", "a", "(Ljava/lang/String;Landroidx/window/embedding/y0;)V", "Landroidx/window/embedding/j1;", "overlayInfoCallback", "k", "(Ljava/lang/String;Ljava/util/concurrent/Executor;Landroidx/core/util/e;)V", "e", "Landroidx/window/embedding/m;", "s", "(Landroid/app/Activity;Landroidx/core/util/e;)V", "r", "Landroid/content/Context;", "Landroidx/window/embedding/s0;", "I", "()Landroidx/window/embedding/s0;", "L", "(Landroidx/window/embedding/s0;)V", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Landroidx/window/embedding/v0$e;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "J", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "K", "splitChangeCallbacks", "Landroidx/window/embedding/v0$c;", "Landroidx/window/embedding/v0$c;", "embeddingCallback", "Landroidx/window/embedding/v0$d;", "Landroidx/window/embedding/v0$d;", "ruleTracker", "Landroidx/window/embedding/c4$b;", "Lkotlin/Lazy;", "y", "()Landroidx/window/embedding/c4$b;", "splitSupportStatus", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExtensionEmbeddingBackend.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtensionEmbeddingBackend.kt\nandroidx/window/embedding/ExtensionEmbeddingBackend\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,521:1\n1#2:522\n*E\n"})
public final class v0 implements j0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private static volatile v0 f64631i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Context f64634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    @androidx.annotation.b0("globalLock")
    @androidx.annotation.m1
    private s0 f64635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final CopyOnWriteArrayList<e> f64636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final c f64637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    @androidx.annotation.b0("globalLock")
    private final d f64638f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final Lazy f64639g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private static final String f64633k = "EmbeddingBackend";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    public static final b f64630h = new b();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final ReentrantLock f64632j = new ReentrantLock();

    /* JADX INFO: compiled from: ExtensionEmbeddingBackend.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/window/embedding/v0$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroidx/window/embedding/c4$b;", "a", "(Landroid/content/Context;)Landroidx/window/embedding/c4$b;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @androidx.annotation.x0(31)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        public static final a f64640a = new a();

        private a() {
        }

        @qd.l
        public final c4.b a(@qd.l Context context) {
            Intrinsics.p(context, "context");
            try {
                PackageManager.Property property = context.getPackageManager().getProperty("android.window.PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED", context.getPackageName());
                Intrinsics.m(property);
                if (property.isBoolean()) {
                    return property.getBoolean() ? c4.b.f64366c : c4.b.f64367d;
                }
                androidx.window.core.d.f64282a.a();
                androidx.window.core.o oVar = androidx.window.core.o.LOG;
                return c4.b.f64368e;
            } catch (PackageManager.NameNotFoundException unused) {
                androidx.window.core.d.f64282a.a();
                androidx.window.core.o oVar2 = androidx.window.core.o.LOG;
                return c4.b.f64368e;
            } catch (Exception unused2) {
                androidx.window.core.d.f64282a.a();
                androidx.window.core.o oVar3 = androidx.window.core.o.LOG;
                return c4.b.f64368e;
            }
        }
    }

    /* JADX INFO: compiled from: ExtensionEmbeddingBackend.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Landroidx/window/embedding/v0$b;", "", "<init>", "()V", "Landroid/content/Context;", "applicationContext", "Landroidx/window/embedding/s0;", "b", "(Landroid/content/Context;)Landroidx/window/embedding/s0;", "context", "Landroidx/window/embedding/j0;", "a", "(Landroid/content/Context;)Landroidx/window/embedding/j0;", "", "extensionVersion", "", "c", "(Ljava/lang/Integer;)Z", "Landroidx/window/embedding/v0;", "globalInstance", "Landroidx/window/embedding/v0;", "Ljava/util/concurrent/locks/ReentrantLock;", "globalLock", "Ljava/util/concurrent/locks/ReentrantLock;", "", "TAG", "Ljava/lang/String;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        private final s0 b(Context context) {
            ClassLoader classLoader;
            int iC = androidx.window.h.f64717b.a().c();
            try {
                if (c(Integer.valueOf(iC))) {
                    q0.a aVar = q0.f64594i;
                    if (aVar.e() && (classLoader = j0.class.getClassLoader()) != null) {
                        ActivityEmbeddingComponent activityEmbeddingComponentB = aVar.b();
                        x xVar = new x(new androidx.window.core.k(classLoader));
                        return new q0(activityEmbeddingComponentB, xVar, new androidx.window.core.e(classLoader), context, iC >= 8 ? new h1(activityEmbeddingComponentB, xVar) : null, iC >= 6 ? new k(activityEmbeddingComponentB) : null);
                    }
                }
            } catch (Throwable th) {
                th.toString();
            }
            return null;
        }

        @qd.l
        public final j0 a(@qd.l Context context) {
            Intrinsics.p(context, "context");
            if (v0.f64631i == null) {
                ReentrantLock reentrantLock = v0.f64632j;
                reentrantLock.lock();
                try {
                    if (v0.f64631i == null) {
                        Context applicationContext = context.getApplicationContext();
                        b bVar = v0.f64630h;
                        Intrinsics.m(applicationContext);
                        v0.f64631i = new v0(applicationContext, bVar.b(applicationContext));
                    }
                    Unit unit = Unit.f107790a;
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            v0 v0Var = v0.f64631i;
            Intrinsics.m(v0Var);
            return v0Var;
        }

        @androidx.annotation.m1
        public final boolean c(@qd.m Integer num) {
            return num != null && num.intValue() >= 1;
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: ExtensionEmbeddingBackend.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0004H\u0016¢\u0006\u0004\b\f\u0010\tR(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\tR(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\t¨\u0006\u0015"}, d2 = {"Landroidx/window/embedding/v0$c;", "Landroidx/window/embedding/s0$a;", "<init>", "(Landroidx/window/embedding/v0;)V", "", "Landroidx/window/embedding/f4;", "splitInfo", "", "a", "(Ljava/util/List;)V", "Landroidx/window/embedding/h;", "activityStacks", "b", "Ljava/util/List;", "d", "()Ljava/util/List;", "f", "lastInfo", "c", "e", "lastActivityStacks", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class c implements s0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private List<f4> f64641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private List<h> f64642b;

        public c() {
            EmptyList emptyList = EmptyList.f107855a;
            this.f64641a = emptyList;
            this.f64642b = emptyList;
        }

        @Override // androidx.window.embedding.s0.a
        public void a(@qd.l List<f4> splitInfo) {
            Intrinsics.p(splitInfo, "splitInfo");
            this.f64641a = splitInfo;
            Iterator<e> it = v0.this.J().iterator();
            Intrinsics.o(it, "iterator(...)");
            while (it.hasNext()) {
                it.next().b(splitInfo);
            }
        }

        @Override // androidx.window.embedding.s0.a
        public void b(@qd.l List<h> activityStacks) {
            Intrinsics.p(activityStacks, "activityStacks");
            this.f64642b = activityStacks;
        }

        @qd.l
        public final List<h> c() {
            return this.f64642b;
        }

        @qd.l
        public final List<f4> d() {
            return this.f64641a;
        }

        public final void e(@qd.l List<h> list) {
            Intrinsics.p(list, "<set-?>");
            this.f64642b = list;
        }

        public final void f(@qd.l List<f4> list) {
            Intrinsics.p(list, "<set-?>");
            this.f64641a = list;
        }
    }

    /* JADX INFO: compiled from: ExtensionEmbeddingBackend.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u0003J\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0005H\u0086\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00148\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R0\u0010\u001e\u001a\u001e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u0019j\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0005`\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Landroidx/window/embedding/v0$d;", "", "<init>", "()V", "", "Landroidx/window/embedding/t0;", "rules", "", "g", "(Ljava/util/Set;)V", "c", "rule", "", "throwOnDuplicateTag", "a", "(Landroidx/window/embedding/t0;Z)V", "f", "(Landroidx/window/embedding/t0;)V", "d", "(Landroidx/window/embedding/t0;)Z", "Landroidx/collection/d;", "Landroidx/collection/d;", "e", "()Landroidx/collection/d;", "splitRules", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "b", "Ljava/util/HashMap;", "tagRuleMap", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nExtensionEmbeddingBackend.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtensionEmbeddingBackend.kt\nandroidx/window/embedding/ExtensionEmbeddingBackend$RuleTracker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,521:1\n1863#2,2:522\n*S KotlinDebug\n*F\n+ 1 ExtensionEmbeddingBackend.kt\nandroidx/window/embedding/ExtensionEmbeddingBackend$RuleTracker\n*L\n199#1:522,2\n*E\n"})
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final androidx.collection.d<t0> f64644a = new androidx.collection.d<>(0, 1, null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final HashMap<String, t0> f64645b = new HashMap<>();

        public static /* synthetic */ void b(d dVar, t0 t0Var, boolean z10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            dVar.a(t0Var, z10);
        }

        public final void a(@qd.l t0 rule, boolean z10) {
            Intrinsics.p(rule, "rule");
            if (this.f64644a.contains(rule)) {
                return;
            }
            String strA = rule.a();
            if (strA == null) {
                this.f64644a.add(rule);
                return;
            }
            if (!this.f64645b.containsKey(strA)) {
                this.f64645b.put(strA, rule);
                this.f64644a.add(rule);
            } else {
                if (z10) {
                    throw new IllegalArgumentException(android.support.v4.media.d.a("Duplicated tag: ", strA, ". Tag must be unique among all registered rules"));
                }
                TypeIntrinsics.a(this.f64644a).remove(this.f64645b.get(strA));
                this.f64645b.put(strA, rule);
                this.f64644a.add(rule);
            }
        }

        public final void c() {
            this.f64644a.clear();
            this.f64645b.clear();
        }

        public final boolean d(@qd.l t0 rule) {
            Intrinsics.p(rule, "rule");
            return this.f64644a.contains(rule);
        }

        @qd.l
        public final androidx.collection.d<t0> e() {
            return this.f64644a;
        }

        public final void f(@qd.l t0 rule) {
            Intrinsics.p(rule, "rule");
            if (this.f64644a.contains(rule)) {
                this.f64644a.remove(rule);
                if (rule.a() != null) {
                    this.f64645b.remove(rule.a());
                }
            }
        }

        public final void g(@qd.l Set<? extends t0> rules) {
            Intrinsics.p(rules, "rules");
            c();
            Iterator<T> it = rules.iterator();
            while (it.hasNext()) {
                a((t0) it.next(), true);
            }
        }
    }

    /* JADX INFO: compiled from: ExtensionEmbeddingBackend.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012R#\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/window/embedding/v0$e;", "", "Landroid/app/Activity;", "activity", "Ljava/util/concurrent/Executor;", "executor", "Landroidx/core/util/e;", "", "Landroidx/window/embedding/f4;", "callback", "<init>", "(Landroid/app/Activity;Ljava/util/concurrent/Executor;Landroidx/core/util/e;)V", "splitInfoList", "", "b", "(Ljava/util/List;)V", "a", "Landroid/app/Activity;", "Ljava/util/concurrent/Executor;", "c", "Landroidx/core/util/e;", "d", "()Landroidx/core/util/e;", "Ljava/util/List;", "lastValue", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nExtensionEmbeddingBackend.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtensionEmbeddingBackend.kt\nandroidx/window/embedding/ExtensionEmbeddingBackend$SplitListenerWrapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,521:1\n774#2:522\n865#2,2:523\n*S KotlinDebug\n*F\n+ 1 ExtensionEmbeddingBackend.kt\nandroidx/window/embedding/ExtensionEmbeddingBackend$SplitListenerWrapper\n*L\n268#1:522\n268#1:523,2\n*E\n"})
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Activity f64646a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final Executor f64647b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final androidx.core.util.e<List<f4>> f64648c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.m
        private List<f4> f64649d;

        public e(@qd.l Activity activity, @qd.l Executor executor, @qd.l androidx.core.util.e<List<f4>> callback) {
            Intrinsics.p(activity, "activity");
            Intrinsics.p(executor, "executor");
            Intrinsics.p(callback, "callback");
            this.f64646a = activity;
            this.f64647b = executor;
            this.f64648c = callback;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(e eVar, List list) {
            eVar.f64648c.accept(list);
        }

        public final void b(@qd.l List<f4> splitInfoList) {
            Intrinsics.p(splitInfoList, "splitInfoList");
            final ArrayList arrayList = new ArrayList();
            for (Object obj : splitInfoList) {
                if (((f4) obj).a(this.f64646a)) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.equals(this.f64649d)) {
                return;
            }
            this.f64649d = arrayList;
            this.f64647b.execute(new Runnable() { // from class: androidx.window.embedding.w0
                @Override // java.lang.Runnable
                public final void run() {
                    v0.e.c(this.f64651a, arrayList);
                }
            });
        }

        @qd.l
        public final androidx.core.util.e<List<f4>> d() {
            return this.f64648c;
        }
    }

    @androidx.annotation.m1
    public v0(@qd.l Context applicationContext, @qd.m s0 s0Var) {
        Intrinsics.p(applicationContext, "applicationContext");
        this.f64634b = applicationContext;
        this.f64635c = s0Var;
        c cVar = new c();
        this.f64637e = cVar;
        this.f64636d = new CopyOnWriteArrayList<>();
        s0 s0Var2 = this.f64635c;
        if (s0Var2 != null) {
            s0Var2.t(cVar);
        }
        this.f64638f = new d();
        this.f64639g = LazyKt.c(new Function0() { // from class: androidx.window.embedding.u0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return v0.M(this.f64627a);
            }
        });
    }

    private final boolean G() {
        return this.f64635c != null;
    }

    @androidx.annotation.b0("globalLock")
    private final h H(Activity activity) {
        for (f4 f4Var : this.f64637e.d()) {
            if (f4Var.a(activity)) {
                if (f4Var.d().a(activity)) {
                    return f4Var.d();
                }
                if (f4Var.e().a(activity)) {
                    return f4Var.e();
                }
            }
        }
        return null;
    }

    @androidx.annotation.m1
    public static /* synthetic */ void K() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c4.b M(v0 v0Var) {
        return !v0Var.G() ? c4.b.f64367d : Build.VERSION.SDK_INT >= 31 ? a.f64640a.a(v0Var.f64634b) : c4.b.f64366c;
    }

    @Override // androidx.window.embedding.j0
    public void A(@qd.l Activity activity, @qd.l Executor executor, @qd.l androidx.core.util.e<List<f4>> callback) {
        Intrinsics.p(activity, "activity");
        Intrinsics.p(executor, "executor");
        Intrinsics.p(callback, "callback");
        ReentrantLock reentrantLock = f64632j;
        reentrantLock.lock();
        try {
            if (this.f64635c == null) {
                callback.accept(EmptyList.f107855a);
                return;
            }
            e eVar = new e(activity, executor, callback);
            this.f64636d.add(eVar);
            eVar.b(this.f64637e.d());
            Unit unit = Unit.f107790a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // androidx.window.embedding.j0
    @qd.l
    @androidx.annotation.b0("globalLock")
    public Set<t0> B() {
        ReentrantLock reentrantLock = f64632j;
        reentrantLock.lock();
        try {
            return CollectionsKt.f6(this.f64638f.e());
        } finally {
            reentrantLock.unlock();
        }
    }

    @qd.m
    public final s0 I() {
        return this.f64635c;
    }

    @qd.l
    public final CopyOnWriteArrayList<e> J() {
        return this.f64636d;
    }

    public final void L(@qd.m s0 s0Var) {
        this.f64635c = s0Var;
    }

    @Override // androidx.window.embedding.j0
    @androidx.window.c(version = 8)
    public void a(@qd.l String overlayTag, @qd.l y0 overlayAttributes) {
        Intrinsics.p(overlayTag, "overlayTag");
        Intrinsics.p(overlayAttributes, "overlayAttributes");
        s0 s0Var = this.f64635c;
        if (s0Var != null) {
            s0Var.a(overlayTag, overlayAttributes);
        }
    }

    @Override // androidx.window.embedding.j0
    @androidx.window.c(version = 8)
    public void b(@qd.l Function1<? super z0, y0> calculator) {
        Intrinsics.p(calculator, "calculator");
        s0 s0Var = this.f64635c;
        if (s0Var != null) {
            s0Var.b(calculator);
        }
    }

    @Override // androidx.window.embedding.j0
    @androidx.window.c(version = 5)
    public void c(int i10) {
        s0 s0Var = this.f64635c;
        if (s0Var != null) {
            s0Var.c(i10);
        }
    }

    @Override // androidx.window.embedding.j0
    @androidx.window.c(version = 5)
    public void d(@qd.l Set<h> activityStacks) {
        Intrinsics.p(activityStacks, "activityStacks");
        s0 s0Var = this.f64635c;
        if (s0Var != null) {
            s0Var.d(activityStacks);
        }
    }

    @Override // androidx.window.embedding.j0
    @androidx.window.c(version = 8)
    public void e(@qd.l androidx.core.util.e<j1> overlayInfoCallback) {
        Intrinsics.p(overlayInfoCallback, "overlayInfoCallback");
        s0 s0Var = this.f64635c;
        if (s0Var != null) {
            s0Var.e(overlayInfoCallback);
        }
    }

    @Override // androidx.window.embedding.j0
    @androidx.window.c(version = 2)
    public void f(@qd.l Function1<? super b4, z3> calculator) {
        Intrinsics.p(calculator, "calculator");
        ReentrantLock reentrantLock = f64632j;
        reentrantLock.lock();
        try {
            s0 s0Var = this.f64635c;
            if (s0Var != null) {
                s0Var.f(calculator);
                Unit unit = Unit.f107790a;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // androidx.window.embedding.j0
    @androidx.window.c(version = 3)
    public void g() {
        s0 s0Var = this.f64635c;
        if (s0Var != null) {
            s0Var.g();
        }
    }

    @Override // androidx.window.embedding.j0
    @androidx.annotation.b0("globalLock")
    public void h(@qd.l Set<? extends t0> rules) {
        Intrinsics.p(rules, "rules");
        ReentrantLock reentrantLock = f64632j;
        reentrantLock.lock();
        try {
            this.f64638f.g(rules);
            s0 s0Var = this.f64635c;
            if (s0Var != null) {
                s0Var.h(B());
                Unit unit = Unit.f107790a;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // androidx.window.embedding.j0
    @androidx.window.c(version = 3)
    public void i(@qd.l f4 splitInfo, @qd.l z3 splitAttributes) {
        Intrinsics.p(splitInfo, "splitInfo");
        Intrinsics.p(splitAttributes, "splitAttributes");
        s0 s0Var = this.f64635c;
        if (s0Var != null) {
            s0Var.i(splitInfo, splitAttributes);
        }
    }

    @Override // androidx.window.embedding.j0
    @androidx.window.c(version = 5)
    @qd.l
    public Bundle j(@qd.l Bundle options, @qd.l h activityStack) {
        Intrinsics.p(options, "options");
        Intrinsics.p(activityStack, "activityStack");
        s0 s0Var = this.f64635c;
        return s0Var != null ? s0Var.j(options, activityStack) : options;
    }

    @Override // androidx.window.embedding.j0
    @androidx.window.c(version = 8)
    public void k(@qd.l String overlayTag, @qd.l Executor executor, @qd.l androidx.core.util.e<j1> overlayInfoCallback) {
        Intrinsics.p(overlayTag, "overlayTag");
        Intrinsics.p(executor, "executor");
        Intrinsics.p(overlayInfoCallback, "overlayInfoCallback");
        s0 s0Var = this.f64635c;
        if (s0Var != null) {
            s0Var.k(overlayTag, executor, overlayInfoCallback);
        } else {
            overlayInfoCallback.accept(new j1(overlayTag, null, null));
        }
    }

    @Override // androidx.window.embedding.j0
    @androidx.window.c(version = 5)
    public void l(@qd.l r0 embeddingConfig) {
        Intrinsics.p(embeddingConfig, "embeddingConfig");
        s0 s0Var = this.f64635c;
        if (s0Var != null) {
            s0Var.l(embeddingConfig);
        }
    }

    @Override // androidx.window.embedding.j0
    public boolean m(@qd.l Activity activity) {
        Intrinsics.p(activity, "activity");
        s0 s0Var = this.f64635c;
        if (s0Var != null) {
            return s0Var.m(activity);
        }
        return false;
    }

    @Override // androidx.window.embedding.j0
    @androidx.window.c(version = 8)
    @qd.l
    public Bundle n(@qd.l Bundle options, @qd.l i1 overlayCreateParams) {
        Intrinsics.p(options, "options");
        Intrinsics.p(overlayCreateParams, "overlayCreateParams");
        s0 s0Var = this.f64635c;
        return s0Var != null ? s0Var.n(options, overlayCreateParams) : options;
    }

    @Override // androidx.window.embedding.j0
    @androidx.window.c(version = 8)
    public void o() {
        s0 s0Var = this.f64635c;
        if (s0Var != null) {
            s0Var.o();
        }
    }

    @Override // androidx.window.embedding.j0
    @androidx.window.c(version = 2)
    public void p() {
        ReentrantLock reentrantLock = f64632j;
        reentrantLock.lock();
        try {
            s0 s0Var = this.f64635c;
            if (s0Var != null) {
                s0Var.p();
                Unit unit = Unit.f107790a;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // androidx.window.embedding.j0
    @androidx.window.c(version = 5)
    public boolean q(int i10, @qd.l i4 splitPinRule) {
        Intrinsics.p(splitPinRule, "splitPinRule");
        s0 s0Var = this.f64635c;
        if (s0Var != null) {
            return s0Var.q(i10, splitPinRule);
        }
        return false;
    }

    @Override // androidx.window.embedding.j0
    @androidx.window.c(version = 6)
    public void r(@qd.l androidx.core.util.e<m> callback) {
        Intrinsics.p(callback, "callback");
        s0 s0Var = this.f64635c;
        if (s0Var != null) {
            s0Var.r(callback);
        }
    }

    @Override // androidx.window.embedding.j0
    @androidx.window.c(version = 6)
    public void s(@qd.l Activity activity, @qd.l androidx.core.util.e<m> callback) {
        Intrinsics.p(activity, "activity");
        Intrinsics.p(callback, "callback");
        s0 s0Var = this.f64635c;
        if (s0Var != null) {
            s0Var.s(activity, callback);
        }
    }

    @Override // androidx.window.embedding.j0
    @androidx.annotation.b0("globalLock")
    public void u(@qd.l t0 rule) {
        Intrinsics.p(rule, "rule");
        ReentrantLock reentrantLock = f64632j;
        reentrantLock.lock();
        try {
            if (!this.f64638f.d(rule)) {
                d.b(this.f64638f, rule, false, 2, null);
                s0 s0Var = this.f64635c;
                if (s0Var != null) {
                    s0Var.h(B());
                }
            }
            Unit unit = Unit.f107790a;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // androidx.window.embedding.j0
    public void v(@qd.l androidx.core.util.e<List<f4>> consumer) {
        Intrinsics.p(consumer, "consumer");
        ReentrantLock reentrantLock = f64632j;
        reentrantLock.lock();
        try {
            Iterator<e> it = this.f64636d.iterator();
            Intrinsics.o(it, "iterator(...)");
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e next = it.next();
                if (Intrinsics.g(next.d(), consumer)) {
                    this.f64636d.remove(next);
                    break;
                }
            }
            Unit unit = Unit.f107790a;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // androidx.window.embedding.j0
    @androidx.annotation.b0("globalLock")
    public void w(@qd.l t0 rule) {
        Intrinsics.p(rule, "rule");
        ReentrantLock reentrantLock = f64632j;
        reentrantLock.lock();
        try {
            if (this.f64638f.d(rule)) {
                this.f64638f.f(rule);
                s0 s0Var = this.f64635c;
                if (s0Var != null) {
                    s0Var.h(B());
                }
            }
            Unit unit = Unit.f107790a;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // androidx.window.embedding.j0
    @qd.l
    public c4.b y() {
        return (c4.b) this.f64639g.getValue();
    }

    @Override // androidx.window.embedding.j0
    @qd.m
    public h z(@qd.l Activity activity) {
        Object next;
        Intrinsics.p(activity, "activity");
        ReentrantLock reentrantLock = f64632j;
        reentrantLock.lock();
        try {
            Iterator<T> it = this.f64637e.c().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((h) next).a(activity)) {
                    break;
                }
            }
            h hVarH = (h) next;
            if (hVarH == null) {
                hVarH = H(activity);
            }
            reentrantLock.unlock();
            return hVarH;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}