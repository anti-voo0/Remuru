package androidx.window.embedding;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.window.embedding.c4;
import androidx.window.embedding.s0;
import androidx.window.embedding.z3;
import androidx.window.extensions.WindowExtensions;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.core.util.function.Function;
import androidx.window.extensions.embedding.ActivityEmbeddingComponent;
import androidx.window.extensions.embedding.SplitAttributes;
import androidx.window.extensions.embedding.SplitAttributesCalculatorParams;
import androidx.window.extensions.embedding.SplitInfo;
import androidx.window.reflection.Consumer2;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: EmbeddingCompat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 >2\u00020\u0001:\u0001PB;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u0012*\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001c\u001a\u00020\u00122\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001e\u0010\u0014J\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010(\u001a\u00020!2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&H\u0017¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00122\u0006\u0010%\u001a\u00020$H\u0017¢\u0006\u0004\b*\u0010+J#\u00100\u001a\u00020\u00122\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020.0,H\u0017¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0012H\u0017¢\u0006\u0004\b2\u0010\u0016J\u001d\u00105\u001a\u00020\u00122\f\u00104\u001a\b\u0012\u0004\u0012\u0002030\u0019H\u0017¢\u0006\u0004\b5\u0010\u001dJ\u0017\u00108\u001a\u00020\u00122\u0006\u00107\u001a\u000206H\u0017¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0012H\u0017¢\u0006\u0004\b:\u0010\u0016J\u001f\u0010>\u001a\u00020\u00122\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020.H\u0017¢\u0006\u0004\b>\u0010?J\u001f\u0010C\u001a\u00020@2\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u000203H\u0017¢\u0006\u0004\bC\u0010DJ\u001f\u0010G\u001a\u00020@2\u0006\u0010A\u001a\u00020@2\u0006\u0010F\u001a\u00020EH\u0017¢\u0006\u0004\bG\u0010HJ#\u0010K\u001a\u00020\u00122\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020J0,H\u0017¢\u0006\u0004\bK\u00101J\u000f\u0010L\u001a\u00020\u0012H\u0017¢\u0006\u0004\bL\u0010\u0016J\u001f\u0010P\u001a\u00020\u00122\u0006\u0010N\u001a\u00020M2\u0006\u0010O\u001a\u00020JH\u0017¢\u0006\u0004\bP\u0010QJ-\u0010W\u001a\u00020\u00122\u0006\u0010N\u001a\u00020M2\u0006\u0010S\u001a\u00020R2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020U0TH\u0017¢\u0006\u0004\bW\u0010XJ\u001d\u0010Y\u001a\u00020\u00122\f\u0010V\u001a\b\u0012\u0004\u0012\u00020U0TH\u0017¢\u0006\u0004\bY\u0010ZJ%\u0010]\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u001f2\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020[0TH\u0017¢\u0006\u0004\b]\u0010^J\u001d\u0010_\u001a\u00020\u00122\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020[0TH\u0017¢\u0006\u0004\b_\u0010ZR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010`R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010cR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8AX\u0080\u0004¢\u0006\f\n\u0004\bY\u0010d\u001a\u0004\be\u0010fR\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010gR\u0014\u0010j\u001a\u00020h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010iR\u0016\u0010l\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010k¨\u0006m"}, d2 = {"Landroidx/window/embedding/q0;", "Landroidx/window/embedding/s0;", "Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;", "embeddingExtension", "Landroidx/window/embedding/x;", "adapter", "Landroidx/window/core/e;", "consumerAdapter", "Landroid/content/Context;", "applicationContext", "Landroidx/window/embedding/h1;", "overlayController", "Landroidx/window/embedding/k;", "activityWindowInfoCallbackController", "<init>", "(Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;Landroidx/window/embedding/x;Landroidx/window/core/e;Landroid/content/Context;Landroidx/window/embedding/h1;Landroidx/window/embedding/k;)V", "Landroidx/window/embedding/s0$a;", "embeddingCallback", "", "z", "(Landroidx/window/embedding/s0$a;)V", "B", "()V", "y", "(Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;)V", "", "Landroidx/window/embedding/t0;", "rules", "h", "(Ljava/util/Set;)V", "t", "Landroid/app/Activity;", "activity", "", "m", "(Landroid/app/Activity;)Z", "", "taskId", "Landroidx/window/embedding/i4;", "splitPinRule", "q", "(ILandroidx/window/embedding/i4;)Z", "c", "(I)V", "Lkotlin/Function1;", "Landroidx/window/embedding/b4;", "Landroidx/window/embedding/z3;", "calculator", "f", "(Lkotlin/jvm/functions/Function1;)V", "p", "Landroidx/window/embedding/h;", "activityStacks", "d", "Landroidx/window/embedding/r0;", "embeddingConfig", "l", "(Landroidx/window/embedding/r0;)V", "g", "Landroidx/window/embedding/f4;", "splitInfo", "splitAttributes", "i", "(Landroidx/window/embedding/f4;Landroidx/window/embedding/z3;)V", "Landroid/os/Bundle;", "options", "activityStack", "j", "(Landroid/os/Bundle;Landroidx/window/embedding/h;)Landroid/os/Bundle;", "Landroidx/window/embedding/i1;", "overlayCreateParams", "n", "(Landroid/os/Bundle;Landroidx/window/embedding/i1;)Landroid/os/Bundle;", "Landroidx/window/embedding/z0;", "Landroidx/window/embedding/y0;", "b", "o", "", "overlayTag", "overlayAttributes", "a", "(Ljava/lang/String;Landroidx/window/embedding/y0;)V", "Ljava/util/concurrent/Executor;", "executor", "Landroidx/core/util/e;", "Landroidx/window/embedding/j1;", "overlayInfoCallback", "k", "(Ljava/lang/String;Ljava/util/concurrent/Executor;Landroidx/core/util/e;)V", "e", "(Landroidx/core/util/e;)V", "Landroidx/window/embedding/m;", "callback", "s", "(Landroid/app/Activity;Landroidx/core/util/e;)V", "r", "Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;", "Landroidx/window/embedding/x;", "Landroidx/window/core/e;", "Landroid/content/Context;", "Landroidx/window/embedding/h1;", "x", "()Landroidx/window/embedding/h1;", "Landroidx/window/embedding/k;", "Landroidx/window/h;", "Landroidx/window/h;", "windowSdkExtensions", "Z", "isCustomSplitAttributeCalculatorSet", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEmbeddingCompat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmbeddingCompat.kt\nandroidx/window/embedding/EmbeddingCompat\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,377:1\n1628#2,3:378\n808#2,11:381\n*S KotlinDebug\n*F\n+ 1 EmbeddingCompat.kt\nandroidx/window/embedding/EmbeddingCompat\n*L\n166#1:378,3\n94#1:381,11\n*E\n"})
public final class q0 implements s0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final boolean f64595j = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final ActivityEmbeddingComponent f64597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final x f64598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.window.core.e f64599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Context f64600d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final h1 f64601e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final k f64602f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.window.h f64603g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f64604h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private static final String f64596k = "EmbeddingCompat";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    public static final a f64594i = new a();

    /* JADX INFO: compiled from: EmbeddingCompat.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/window/embedding/q0$a;", "", "<init>", "()V", "Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;", "c", "()Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;", "", "e", "()Z", "b", "DEBUG", "Z", "", "TAG", "Ljava/lang/String;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public static Unit a(Object obj, Method method, Object[] objArr) {
            return Unit.f107790a;
        }

        private final ActivityEmbeddingComponent c() {
            Object objNewProxyInstance = Proxy.newProxyInstance(q0.class.getClassLoader(), new Class[]{ActivityEmbeddingComponent.class}, new p0());
            Intrinsics.n(objNewProxyInstance, "null cannot be cast to non-null type androidx.window.extensions.embedding.ActivityEmbeddingComponent");
            return (ActivityEmbeddingComponent) objNewProxyInstance;
        }

        private static final Unit d(Object obj, Method method, Object[] objArr) {
            return Unit.f107790a;
        }

        @qd.l
        public final ActivityEmbeddingComponent b() {
            if (!e()) {
                return c();
            }
            ClassLoader classLoader = q0.class.getClassLoader();
            if (classLoader != null) {
                androidx.window.core.e eVar = new androidx.window.core.e(classLoader);
                WindowExtensions windowExtensions = WindowExtensionsProvider.getWindowExtensions();
                Intrinsics.o(windowExtensions, "getWindowExtensions(...)");
                ActivityEmbeddingComponent activityEmbeddingComponentM0 = new y3(classLoader, eVar, windowExtensions).m0();
                if (activityEmbeddingComponentM0 != null) {
                    return activityEmbeddingComponentM0;
                }
            }
            return c();
        }

        public final boolean e() {
            try {
                ClassLoader classLoader = q0.class.getClassLoader();
                if (classLoader == null) {
                    return false;
                }
                androidx.window.core.e eVar = new androidx.window.core.e(classLoader);
                WindowExtensions windowExtensions = WindowExtensionsProvider.getWindowExtensions();
                Intrinsics.o(windowExtensions, "getWindowExtensions(...)");
                return new y3(classLoader, eVar, windowExtensions).m0() != null;
            } catch (NoClassDefFoundError | UnsupportedOperationException unused) {
                return false;
            }
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public q0(@qd.l ActivityEmbeddingComponent embeddingExtension, @qd.l x adapter, @qd.l androidx.window.core.e consumerAdapter, @qd.l Context applicationContext, @qd.m h1 h1Var, @qd.m k kVar) {
        Intrinsics.p(embeddingExtension, "embeddingExtension");
        Intrinsics.p(adapter, "adapter");
        Intrinsics.p(consumerAdapter, "consumerAdapter");
        Intrinsics.p(applicationContext, "applicationContext");
        this.f64597a = embeddingExtension;
        this.f64598b = adapter;
        this.f64599c = consumerAdapter;
        this.f64600d = applicationContext;
        this.f64601e = h1Var;
        this.f64602f = kVar;
        this.f64603g = androidx.window.h.f64717b.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(s0.a aVar, q0 q0Var, List splitInfoList) {
        Intrinsics.p(splitInfoList, "splitInfoList");
        aVar.a(q0Var.f64598b.t(splitInfoList));
    }

    private final void B() {
        if (this.f64603g.c() < 5 || this.f64604h || this.f64598b.n() == null) {
            return;
        }
        this.f64597a.setSplitAttributesCalculator(new Function() { // from class: androidx.window.embedding.o0
            public final Object a(Object obj) {
                return q0.C(this.f64589a, (SplitAttributesCalculatorParams) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SplitAttributes C(q0 q0Var, SplitAttributesCalculatorParams splitAttributesCalculatorParams) {
        if (splitAttributesCalculatorParams.areDefaultConstraintsSatisfied()) {
            x xVar = q0Var.f64598b;
            SplitAttributes defaultSplitAttributes = splitAttributesCalculatorParams.getDefaultSplitAttributes();
            Intrinsics.o(defaultSplitAttributes, "getDefaultSplitAttributes(...)");
            return xVar.D(xVar.x(defaultSplitAttributes));
        }
        x xVar2 = q0Var.f64598b;
        z3.a aVar = new z3.a();
        aVar.e(z3.d.f64703d);
        return xVar2.D(aVar.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(s0.a aVar, q0 q0Var, List values) {
        Intrinsics.p(values, "values");
        ArrayList arrayList = new ArrayList();
        for (Object obj : values) {
            if (obj instanceof SplitInfo) {
                arrayList.add(obj);
            }
        }
        aVar.a(q0Var.f64598b.t(arrayList));
        return Unit.f107790a;
    }

    private final void y(ActivityEmbeddingComponent activityEmbeddingComponent) {
        activityEmbeddingComponent.invalidateTopVisibleSplitAttributes();
    }

    private final void z(final s0.a aVar) {
        this.f64597a.setSplitInfoCallback(new Consumer2() { // from class: androidx.window.embedding.n0
            @Override // androidx.window.reflection.Consumer2
            public final void accept(Object obj) {
                q0.A(aVar, this, (List) obj);
            }
        });
    }

    @Override // androidx.window.embedding.s0
    @androidx.window.c(version = 8)
    public void a(@qd.l String overlayTag, @qd.l y0 overlayAttributes) {
        Intrinsics.p(overlayTag, "overlayTag");
        Intrinsics.p(overlayAttributes, "overlayAttributes");
        this.f64603g.e(8);
        h1 h1Var = this.f64601e;
        Intrinsics.m(h1Var);
        h1Var.q(overlayTag, overlayAttributes);
    }

    @Override // androidx.window.embedding.s0
    @androidx.window.c(version = 8)
    public void b(@qd.l Function1<? super z0, y0> calculator) {
        Intrinsics.p(calculator, "calculator");
        this.f64603g.e(8);
        h1 h1Var = this.f64601e;
        Intrinsics.m(h1Var);
        h1Var.n(calculator);
    }

    @Override // androidx.window.embedding.s0
    @androidx.window.c(version = 5)
    public void c(int i10) {
        this.f64603g.e(5);
        this.f64597a.unpinTopActivityStack(i10);
    }

    @Override // androidx.window.embedding.s0
    @androidx.window.c(version = 5)
    public void d(@qd.l Set<h> activityStacks) {
        Intrinsics.p(activityStacks, "activityStacks");
        this.f64603g.e(5);
        ActivityEmbeddingComponent activityEmbeddingComponent = this.f64597a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = activityStacks.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((h) it.next()).c());
        }
        activityEmbeddingComponent.finishActivityStacksWithTokens(linkedHashSet);
    }

    @Override // androidx.window.embedding.s0
    @androidx.window.c(version = 8)
    public void e(@qd.l androidx.core.util.e<j1> overlayInfoCallback) {
        Intrinsics.p(overlayInfoCallback, "overlayInfoCallback");
        h1 h1Var = this.f64601e;
        if (h1Var != null) {
            h1Var.m(overlayInfoCallback);
        }
    }

    @Override // androidx.window.embedding.s0
    @androidx.window.c(version = 2)
    public void f(@qd.l Function1<? super b4, z3> calculator) {
        Intrinsics.p(calculator, "calculator");
        this.f64603g.e(2);
        this.f64597a.setSplitAttributesCalculator(this.f64598b.E(calculator));
        this.f64604h = true;
    }

    @Override // androidx.window.embedding.s0
    @androidx.window.c(version = 3)
    public void g() {
        this.f64603g.e(3);
        y(this.f64597a);
    }

    @Override // androidx.window.embedding.s0
    public void h(@qd.l Set<? extends t0> rules) {
        Intrinsics.p(rules, "rules");
        Iterator<? extends t0> it = rules.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (it.next() instanceof k4) {
                if (!Intrinsics.g(c4.f64362b.a(this.f64600d).d(), c4.b.f64366c)) {
                    androidx.window.core.d.f64282a.a();
                    androidx.window.core.o oVar = androidx.window.core.o.LOG;
                    return;
                }
            }
        }
        this.f64597a.setEmbeddingRules(this.f64598b.u(this.f64600d, rules));
    }

    @Override // androidx.window.embedding.s0
    @androidx.window.c(version = 3)
    public void i(@qd.l f4 splitInfo, @qd.l z3 splitAttributes) {
        Intrinsics.p(splitInfo, "splitInfo");
        Intrinsics.p(splitAttributes, "splitAttributes");
        this.f64603g.e(3);
        if (this.f64603g.c() >= 5) {
            this.f64597a.updateSplitAttributes(splitInfo.g(), this.f64598b.D(splitAttributes));
        } else {
            this.f64597a.updateSplitAttributes(splitInfo.c(), this.f64598b.D(splitAttributes));
        }
    }

    @Override // androidx.window.embedding.s0
    @androidx.window.c(version = 5)
    @qd.l
    public Bundle j(@qd.l Bundle options, @qd.l h activityStack) {
        Intrinsics.p(options, "options");
        Intrinsics.p(activityStack, "activityStack");
        this.f64603g.e(5);
        e.f64377a.g(options, activityStack.c());
        return options;
    }

    @Override // androidx.window.embedding.s0
    @androidx.window.c(version = 8)
    public void k(@qd.l String overlayTag, @qd.l Executor executor, @qd.l androidx.core.util.e<j1> overlayInfoCallback) {
        Intrinsics.p(overlayTag, "overlayTag");
        Intrinsics.p(executor, "executor");
        Intrinsics.p(overlayInfoCallback, "overlayInfoCallback");
        h1 h1Var = this.f64601e;
        if (h1Var != null) {
            h1Var.f(overlayTag, executor, overlayInfoCallback);
        } else {
            overlayInfoCallback.accept(new j1(overlayTag, null, null));
        }
    }

    @Override // androidx.window.embedding.s0
    @androidx.window.c(version = 5)
    public void l(@qd.l r0 embeddingConfig) {
        Intrinsics.p(embeddingConfig, "embeddingConfig");
        this.f64603g.e(5);
        this.f64598b.q(embeddingConfig);
        B();
        if (this.f64603g.c() >= 8) {
            try {
                this.f64597a.setAutoSaveEmbeddingState(embeddingConfig.b());
            } catch (Throwable unused) {
            }
        }
        this.f64597a.invalidateTopVisibleSplitAttributes();
    }

    @Override // androidx.window.embedding.s0
    public boolean m(@qd.l Activity activity) {
        Intrinsics.p(activity, "activity");
        return this.f64597a.isActivityEmbedded(activity);
    }

    @Override // androidx.window.embedding.s0
    @androidx.window.c(version = 8)
    @qd.l
    public Bundle n(@qd.l Bundle options, @qd.l i1 overlayCreateParams) {
        Intrinsics.p(options, "options");
        Intrinsics.p(overlayCreateParams, "overlayCreateParams");
        e.f64377a.h(options, overlayCreateParams);
        return options;
    }

    @Override // androidx.window.embedding.s0
    @androidx.window.c(version = 8)
    public void o() {
        this.f64603g.e(8);
        h1 h1Var = this.f64601e;
        Intrinsics.m(h1Var);
        h1Var.n(null);
    }

    @Override // androidx.window.embedding.s0
    @androidx.window.c(version = 2)
    public void p() {
        this.f64603g.e(2);
        this.f64597a.clearSplitAttributesCalculator();
        this.f64604h = false;
        B();
    }

    @Override // androidx.window.embedding.s0
    @androidx.window.c(version = 5)
    public boolean q(int i10, @qd.l i4 splitPinRule) {
        Intrinsics.p(splitPinRule, "splitPinRule");
        this.f64603g.e(5);
        return this.f64597a.pinTopActivityStack(i10, this.f64598b.K(this.f64600d, splitPinRule));
    }

    @Override // androidx.window.embedding.s0
    @androidx.window.c(version = 6)
    public void r(@qd.l androidx.core.util.e<m> callback) {
        Intrinsics.p(callback, "callback");
        k kVar = this.f64602f;
        if (kVar != null) {
            kVar.f(callback);
        }
    }

    @Override // androidx.window.embedding.s0
    @androidx.window.c(version = 6)
    public void s(@qd.l Activity activity, @qd.l androidx.core.util.e<m> callback) {
        Intrinsics.p(activity, "activity");
        Intrinsics.p(callback, "callback");
        k kVar = this.f64602f;
        if (kVar != null) {
            kVar.c(activity, callback);
        }
    }

    @Override // androidx.window.embedding.s0
    public void t(@qd.l final s0.a embeddingCallback) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.p(embeddingCallback, "embeddingCallback");
        int iC = this.f64603g.c();
        if (iC == 1) {
            this.f64599c.a(this.f64597a, Reflection.d(List.class), "setSplitInfoCallback", new Function1() { // from class: androidx.window.embedding.m0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return q0.D(embeddingCallback, this, (List) obj);
                }
            });
            return;
        }
        if (2 <= iC && iC < 5) {
            z(embeddingCallback);
        } else {
            if (5 > iC || iC > Integer.MAX_VALUE) {
                return;
            }
            z(embeddingCallback);
            this.f64597a.registerActivityStackCallback(new androidx.media3.exoplayer.dash.offline.b(), new i(embeddingCallback, this.f64598b));
        }
    }

    @qd.m
    @androidx.annotation.m1
    public final h1 x() {
        return this.f64601e;
    }
}