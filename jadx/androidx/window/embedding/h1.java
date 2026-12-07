package androidx.window.embedding;

import android.content.res.Configuration;
import android.os.Bundle;
import android.util.ArrayMap;
import android.view.WindowMetrics;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.core.util.function.Function;
import androidx.window.extensions.embedding.ActivityEmbeddingComponent;
import androidx.window.extensions.embedding.ActivityStack;
import androidx.window.extensions.embedding.ActivityStackAttributes;
import androidx.window.extensions.embedding.ActivityStackAttributesCalculatorParams;
import androidx.window.extensions.embedding.ParentContainerInfo;
import androidx.window.extensions.layout.WindowLayoutInfo;
import androidx.window.layout.z;
import androidx.window.reflection.Consumer2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: OverlayControllerImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.window.c(version = 8)
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0012\u001a\u00020\u0011*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014*\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0019\u001a\u00020\u0018*\u00020\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ9\u0010#\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0001¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u0004\u0018\u00010\u000e2\u0006\u0010%\u001a\u00020\tH\u0011¢\u0006\u0004\b&\u0010'J\u001f\u0010)\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u000eH\u0010¢\u0006\u0004\b)\u0010*J-\u0010/\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\t2\u0006\u0010,\u001a\u00020+2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00180-H\u0016¢\u0006\u0004\b/\u00100J\u001d\u00101\u001a\u00020\u000b2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00180-H\u0016¢\u0006\u0004\b1\u00102R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109RF\u0010D\u001a\u0010\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\u000e\u0018\u00010;2\u0014\u0010=\u001a\u0010\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\u000e\u0018\u00010;8@@@X\u0081\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR \u0010H\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0E8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bF\u0010GR \u0010K\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0I8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b/\u0010JR \u0010M\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00150I8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bL\u0010JR2\u0010O\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180-\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140N0I8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b#\u0010J¨\u0006P"}, d2 = {"Landroidx/window/embedding/h1;", "", "Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;", "embeddingExtension", "Landroidx/window/embedding/x;", "adapter", "<init>", "(Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;Landroidx/window/embedding/x;)V", "", "", "lastOverlayTags", "", "i", "(Ljava/util/Set;)V", "Landroidx/window/embedding/y0;", "Landroidx/window/extensions/embedding/ParentContainerInfo;", "parentContainerInfo", "Landroidx/window/extensions/embedding/ActivityStackAttributes;", "o", "(Landroidx/window/embedding/y0;Landroidx/window/extensions/embedding/ParentContainerInfo;)Landroidx/window/extensions/embedding/ActivityStackAttributes;", "", "Landroidx/window/extensions/embedding/ActivityStack;", "k", "(Ljava/util/List;)Ljava/util/List;", "Landroidx/window/embedding/j1;", "p", "(Landroidx/window/extensions/embedding/ActivityStack;)Landroidx/window/embedding/j1;", "tag", "initialOverlayAttrs", "Landroidx/window/layout/w;", "windowMetrics", "Landroid/content/res/Configuration;", "configuration", "Landroidx/window/layout/v;", "windowLayoutInfo", "h", "(Ljava/lang/String;Landroidx/window/embedding/y0;Landroidx/window/layout/w;Landroid/content/res/Configuration;Landroidx/window/layout/v;)Landroidx/window/embedding/y0;", "overlayTag", "l", "(Ljava/lang/String;)Landroidx/window/embedding/y0;", "overlayAttributes", "q", "(Ljava/lang/String;Landroidx/window/embedding/y0;)V", "Ljava/util/concurrent/Executor;", "executor", "Landroidx/core/util/e;", "overlayInfoCallback", "f", "(Ljava/lang/String;Ljava/util/concurrent/Executor;Landroidx/core/util/e;)V", "m", "(Landroidx/core/util/e;)V", "a", "Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;", "b", "Landroidx/window/embedding/x;", "Ljava/util/concurrent/locks/ReentrantLock;", "c", "Ljava/util/concurrent/locks/ReentrantLock;", "globalLock", "Lkotlin/Function1;", "Landroidx/window/embedding/z0;", "value", "d", "Lkotlin/jvm/functions/Function1;", "j", "()Lkotlin/jvm/functions/Function1;", "n", "(Lkotlin/jvm/functions/Function1;)V", "overlayAttributesCalculator", "", "e", "Ljava/util/Map;", "overlayTagToDefaultAttributesMap", "Landroid/util/ArrayMap;", "Landroid/util/ArrayMap;", "overlayTagToCurrentAttributesMap", "g", "overlayTagToContainerMap", "Landroidx/window/extensions/core/util/function/Consumer;", "overlayInfoToActivityStackCallbackMap", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOverlayControllerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OverlayControllerImpl.kt\nandroidx/window/embedding/OverlayControllerImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,322:1\n1#2:323\n774#3:324\n865#3,2:325\n1557#3:327\n1628#3,3:328\n774#3:331\n865#3,2:332\n*S KotlinDebug\n*F\n+ 1 OverlayControllerImpl.kt\nandroidx/window/embedding/OverlayControllerImpl\n*L\n275#1:324\n275#1:325,2\n135#1:327\n135#1:328,3\n286#1:331\n286#1:332,2\n*E\n"})
public class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final ActivityEmbeddingComponent f64436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final x f64437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final ReentrantLock f64438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    @androidx.annotation.b0("globalLock")
    private Function1<? super z0, y0> f64439d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    @androidx.annotation.b0("globalLock")
    private final Map<String, y0> f64440e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    @androidx.annotation.b0("globalLock")
    private final ArrayMap<String, y0> f64441f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    @androidx.annotation.b0("globalLock")
    private final ArrayMap<String, ActivityStack> f64442g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    @androidx.annotation.b0("globalLock")
    private final ArrayMap<androidx.core.util.e<j1>, Consumer<List<ActivityStack>>> f64443h;

    public h1(@qd.l ActivityEmbeddingComponent embeddingExtension, @qd.l x adapter) {
        Intrinsics.p(embeddingExtension, "embeddingExtension");
        Intrinsics.p(adapter, "adapter");
        this.f64436a = embeddingExtension;
        this.f64437b = adapter;
        this.f64438c = new ReentrantLock();
        this.f64440e = new ArrayMap();
        this.f64441f = new ArrayMap<>();
        this.f64442g = new ArrayMap<>();
        this.f64443h = new ArrayMap<>();
        androidx.window.h.f64717b.a().e(8);
        embeddingExtension.setActivityStackAttributesCalculator(new Function() { // from class: androidx.window.embedding.e1
            public final Object a(Object obj) {
                return h1.d(this.f64392a, (ActivityStackAttributesCalculatorParams) obj);
            }
        });
        embeddingExtension.registerActivityStackCallback(new androidx.media3.exoplayer.dash.offline.b(), new d1(new Function1() { // from class: androidx.window.embedding.f1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return h1.e(this.f64410a, (List) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActivityStackAttributes d(h1 h1Var, ActivityStackAttributesCalculatorParams activityStackAttributesCalculatorParams) {
        ReentrantLock reentrantLock = h1Var.f64438c;
        reentrantLock.lock();
        try {
            ParentContainerInfo parentContainerInfo = activityStackAttributesCalculatorParams.getParentContainerInfo();
            Intrinsics.o(parentContainerInfo, "getParentContainerInfo(...)");
            androidx.window.layout.util.l lVarA = androidx.window.layout.util.l.f64847a.a();
            Configuration configuration = parentContainerInfo.getConfiguration();
            Intrinsics.o(configuration, "getConfiguration(...)");
            WindowMetrics windowMetrics = parentContainerInfo.getWindowMetrics();
            Intrinsics.o(windowMetrics, "getWindowMetrics(...)");
            float fB = lVarA.b(configuration, windowMetrics);
            z.a aVar = androidx.window.layout.z.f64861a;
            WindowMetrics windowMetrics2 = parentContainerInfo.getWindowMetrics();
            Intrinsics.o(windowMetrics2, "getWindowMetrics(...)");
            androidx.window.layout.w wVarI = aVar.i(windowMetrics2, fB);
            String activityStackTag = activityStackAttributesCalculatorParams.getActivityStackTag();
            Intrinsics.o(activityStackTag, "getActivityStackTag(...)");
            e eVar = e.f64377a;
            Bundle launchOptions = activityStackAttributesCalculatorParams.getLaunchOptions();
            Intrinsics.o(launchOptions, "getLaunchOptions(...)");
            y0 y0VarC = eVar.c(launchOptions);
            WindowMetrics windowMetrics3 = activityStackAttributesCalculatorParams.getParentContainerInfo().getWindowMetrics();
            Intrinsics.o(windowMetrics3, "getWindowMetrics(...)");
            androidx.window.layout.w wVarI2 = aVar.i(windowMetrics3, fB);
            Configuration configuration2 = activityStackAttributesCalculatorParams.getParentContainerInfo().getConfiguration();
            Intrinsics.o(configuration2, "getConfiguration(...)");
            androidx.window.layout.adapter.extensions.h hVar = androidx.window.layout.adapter.extensions.h.f64738a;
            WindowLayoutInfo windowLayoutInfo = parentContainerInfo.getWindowLayoutInfo();
            Intrinsics.o(windowLayoutInfo, "getWindowLayoutInfo(...)");
            y0 y0VarH = h1Var.h(activityStackTag, y0VarC, wVarI2, configuration2, hVar.c(wVarI, windowLayoutInfo));
            Bundle launchOptions2 = activityStackAttributesCalculatorParams.getLaunchOptions();
            Intrinsics.o(launchOptions2, "getLaunchOptions(...)");
            eVar.d(launchOptions2, y0VarH.a());
            return h1Var.o(y0VarH, parentContainerInfo);
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(h1 h1Var, List activityStacks) {
        Intrinsics.p(activityStacks, "activityStacks");
        ReentrantLock reentrantLock = h1Var.f64438c;
        reentrantLock.lock();
        try {
            Set<String> setKeySet = h1Var.f64442g.keySet();
            Intrinsics.o(setKeySet, "<get-keys>(...)");
            h1Var.f64442g.clear();
            ArrayMap<String, ActivityStack> arrayMap = h1Var.f64442g;
            List<ActivityStack> listK = h1Var.k(activityStacks);
            ArrayList arrayList = new ArrayList(CollectionsKt.d0(listK, 10));
            for (ActivityStack activityStack : listK) {
                String tag = activityStack.getTag();
                Intrinsics.m(tag);
                arrayList.add(new Pair(tag, activityStack));
            }
            MapsKt.w0(arrayMap, arrayList);
            h1Var.i(setKeySet);
            Unit unit = Unit.f107790a;
            reentrantLock.unlock();
            return unit;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(String str, h1 h1Var, androidx.core.util.e eVar, List activityStacks) {
        Intrinsics.p(activityStacks, "activityStacks");
        ArrayList arrayList = new ArrayList();
        for (Object obj : activityStacks) {
            if (Intrinsics.g(((ActivityStack) obj).getTag(), str)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() > 1) {
            throw new IllegalStateException(androidx.camera.camera2.internal.q2.a("There must be at most one overlay ActivityStack with ", str));
        }
        eVar.accept(arrayList.isEmpty() ? new j1(str, null, null) : h1Var.p((ActivityStack) CollectionsKt.G2(arrayList)));
    }

    @androidx.annotation.b0("globalLock")
    private final void i(Set<String> set) {
        if (set.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Set<String> setKeySet = this.f64442g.keySet();
        Intrinsics.o(setKeySet, "<get-keys>(...)");
        for (String str : set) {
            if (!setKeySet.contains(str) && this.f64436a.getActivityStackToken(str) == null) {
                arrayList.add(str);
            }
        }
        Iterator it = arrayList.iterator();
        Intrinsics.o(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.o(next, "next(...)");
            String str2 = (String) next;
            this.f64440e.remove(str2);
            this.f64441f.remove(str2);
        }
    }

    private final List<ActivityStack> k(List<? extends ActivityStack> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((ActivityStack) obj).getTag() != null) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.a6(arrayList);
    }

    private final ActivityStackAttributes o(y0 y0Var, ParentContainerInfo parentContainerInfo) {
        ActivityStackAttributes activityStackAttributesBuild = new ActivityStackAttributes.Builder().setRelativeBounds(l0.f64552d.c(y0Var.a(), this.f64437b.w(parentContainerInfo)).j()).setWindowAttributes(this.f64437b.X()).build();
        Intrinsics.o(activityStackAttributesBuild, "build(...)");
        return activityStackAttributesBuild;
    }

    private final j1 p(ActivityStack activityStack) {
        String tag = activityStack.getTag();
        Intrinsics.m(tag);
        ArrayMap<String, y0> arrayMap = this.f64441f;
        String tag2 = activityStack.getTag();
        Intrinsics.m(tag2);
        return new j1(tag, arrayMap.get(tag2), this.f64437b.v(activityStack));
    }

    public void f(@qd.l final String overlayTag, @qd.l Executor executor, @qd.l final androidx.core.util.e<j1> overlayInfoCallback) {
        Intrinsics.p(overlayTag, "overlayTag");
        Intrinsics.p(executor, "executor");
        Intrinsics.p(overlayInfoCallback, "overlayInfoCallback");
        ReentrantLock reentrantLock = this.f64438c;
        reentrantLock.lock();
        try {
            Consumer2 consumer2 = new Consumer2() { // from class: androidx.window.embedding.g1
                @Override // androidx.window.reflection.Consumer2
                public final void accept(Object obj) {
                    h1.g(overlayTag, this, overlayInfoCallback, (List) obj);
                }
            };
            this.f64443h.put(overlayInfoCallback, consumer2);
            this.f64436a.registerActivityStackCallback(executor, consumer2);
            Unit unit = Unit.f107790a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @qd.l
    @androidx.annotation.m1
    public final y0 h(@qd.l String tag, @qd.m y0 y0Var, @qd.l androidx.window.layout.w windowMetrics, @qd.l Configuration configuration, @qd.l androidx.window.layout.v windowLayoutInfo) {
        y0 y0Var2;
        String str;
        Intrinsics.p(tag, "tag");
        Intrinsics.p(windowMetrics, "windowMetrics");
        Intrinsics.p(configuration, "configuration");
        Intrinsics.p(windowLayoutInfo, "windowLayoutInfo");
        y0 y0VarL = l(tag);
        if (y0VarL != null) {
            y0Var2 = y0VarL;
        } else {
            if (y0Var == null) {
                throw new IllegalArgumentException("Can't retrieve overlay attributes from launch options");
            }
            y0Var2 = y0Var;
        }
        Function1<z0, y0> function1J = j();
        if (function1J != null) {
            str = tag;
            y0 y0VarInvoke = function1J.invoke(new z0(windowMetrics, configuration, windowLayoutInfo, str, y0Var2));
            if (y0VarInvoke != null) {
                y0Var2 = y0VarInvoke;
            }
        } else {
            str = tag;
        }
        this.f64441f.put(str, y0Var2);
        return y0Var2;
    }

    @qd.m
    public final Function1<z0, y0> j() {
        ReentrantLock reentrantLock = this.f64438c;
        reentrantLock.lock();
        try {
            return this.f64439d;
        } finally {
            reentrantLock.unlock();
        }
    }

    @qd.m
    @androidx.annotation.m1
    public y0 l(@qd.l String overlayTag) {
        Intrinsics.p(overlayTag, "overlayTag");
        return this.f64440e.get(overlayTag);
    }

    public void m(@qd.l androidx.core.util.e<j1> overlayInfoCallback) {
        Intrinsics.p(overlayInfoCallback, "overlayInfoCallback");
        ReentrantLock reentrantLock = this.f64438c;
        reentrantLock.lock();
        try {
            Consumer<List<ActivityStack>> consumerRemove = this.f64443h.remove(overlayInfoCallback);
            if (consumerRemove != null) {
                this.f64436a.unregisterActivityStackCallback(consumerRemove);
            }
            Unit unit = Unit.f107790a;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void n(@qd.m Function1<? super z0, y0> function1) {
        ReentrantLock reentrantLock = this.f64438c;
        reentrantLock.lock();
        try {
            this.f64439d = function1;
            Unit unit = Unit.f107790a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public void q(@qd.l String overlayTag, @qd.l y0 overlayAttributes) {
        ActivityStack.Token activityStackToken;
        Intrinsics.p(overlayTag, "overlayTag");
        Intrinsics.p(overlayAttributes, "overlayAttributes");
        ReentrantLock reentrantLock = this.f64438c;
        reentrantLock.lock();
        try {
            ActivityStack activityStack = this.f64442g.get(overlayTag);
            if (activityStack == null || (activityStackToken = activityStack.getActivityStackToken()) == null) {
                activityStackToken = this.f64436a.getActivityStackToken(overlayTag);
                if (activityStackToken == null) {
                    reentrantLock.unlock();
                    return;
                }
            }
            ActivityEmbeddingComponent activityEmbeddingComponent = this.f64436a;
            ParentContainerInfo parentContainerInfo = activityEmbeddingComponent.getParentContainerInfo(activityStackToken);
            Intrinsics.m(parentContainerInfo);
            activityEmbeddingComponent.updateActivityStackAttributes(activityStackToken, o(overlayAttributes, parentContainerInfo));
            this.f64440e.put(overlayTag, overlayAttributes);
            this.f64441f.put(overlayTag, overlayAttributes);
            Unit unit = Unit.f107790a;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}