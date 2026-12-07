package androidx.window.embedding;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.IBinder;
import androidx.window.extensions.WindowExtensions;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.core.util.function.Function;
import androidx.window.extensions.core.util.function.Predicate;
import androidx.window.extensions.embedding.ActivityEmbeddingComponent;
import androidx.window.extensions.embedding.ActivityRule;
import androidx.window.extensions.embedding.ActivityStack;
import androidx.window.extensions.embedding.ActivityStackAttributes;
import androidx.window.extensions.embedding.ActivityStackAttributesCalculatorParams;
import androidx.window.extensions.embedding.AnimationBackground;
import androidx.window.extensions.embedding.AnimationParams;
import androidx.window.extensions.embedding.DividerAttributes;
import androidx.window.extensions.embedding.EmbeddedActivityWindowInfo;
import androidx.window.extensions.embedding.ParentContainerInfo;
import androidx.window.extensions.embedding.SplitAttributes;
import androidx.window.extensions.embedding.SplitAttributesCalculatorParams;
import androidx.window.extensions.embedding.SplitInfo;
import androidx.window.extensions.embedding.SplitPairRule;
import androidx.window.extensions.embedding.SplitPinRule;
import androidx.window.extensions.embedding.SplitPlaceholderRule;
import androidx.window.extensions.embedding.SplitRule;
import androidx.window.extensions.embedding.WindowAttributes;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SafeActivityEmbeddingComponentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\bP\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\fJ\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\fJ\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\fJ\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\fJ\u000f\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\fJ\u000f\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\fJ\u000f\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\fJ\u000f\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\fJ\u000f\u0010\u0019\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\fJ\u000f\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\fJ\u000f\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\fJ\u000f\u0010\u001c\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\fJ\u000f\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\fJ\u000f\u0010\u001e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\fJ\u000f\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010\fJ\u000f\u0010 \u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010\fJ\u000f\u0010!\u001a\u00020\nH\u0002¢\u0006\u0004\b!\u0010\fJ\u000f\u0010\"\u001a\u00020\nH\u0002¢\u0006\u0004\b\"\u0010\fJ\u000f\u0010#\u001a\u00020\nH\u0002¢\u0006\u0004\b#\u0010\fJ\u000f\u0010$\u001a\u00020\nH\u0002¢\u0006\u0004\b$\u0010\fJ\u000f\u0010%\u001a\u00020\nH\u0002¢\u0006\u0004\b%\u0010\fJ\u000f\u0010&\u001a\u00020\nH\u0002¢\u0006\u0004\b&\u0010\fJ\u000f\u0010'\u001a\u00020\nH\u0002¢\u0006\u0004\b'\u0010\fJ\u000f\u0010(\u001a\u00020\nH\u0002¢\u0006\u0004\b(\u0010\fJ\u000f\u0010)\u001a\u00020\nH\u0002¢\u0006\u0004\b)\u0010\fJ\u000f\u0010*\u001a\u00020\nH\u0002¢\u0006\u0004\b*\u0010\fJ\u000f\u0010+\u001a\u00020\nH\u0002¢\u0006\u0004\b+\u0010\fJ\u000f\u0010,\u001a\u00020\nH\u0002¢\u0006\u0004\b,\u0010\fJ\u000f\u0010-\u001a\u00020\nH\u0002¢\u0006\u0004\b-\u0010\fJ\u000f\u0010.\u001a\u00020\nH\u0002¢\u0006\u0004\b.\u0010\fJ\u000f\u0010/\u001a\u00020\nH\u0002¢\u0006\u0004\b/\u0010\fJ\u000f\u00100\u001a\u00020\nH\u0002¢\u0006\u0004\b0\u0010\fJ\u000f\u00101\u001a\u00020\nH\u0002¢\u0006\u0004\b1\u0010\fJ\u000f\u00102\u001a\u00020\nH\u0002¢\u0006\u0004\b2\u0010\fJ\u000f\u00103\u001a\u00020\nH\u0002¢\u0006\u0004\b3\u0010\fJ\u000f\u00104\u001a\u00020\nH\u0002¢\u0006\u0004\b4\u0010\fJ\u000f\u00105\u001a\u00020\nH\u0002¢\u0006\u0004\b5\u0010\fJ\u000f\u00106\u001a\u00020\nH\u0002¢\u0006\u0004\b6\u0010\fJ\u000f\u00107\u001a\u00020\nH\u0002¢\u0006\u0004\b7\u0010\fJ\u000f\u00108\u001a\u00020\nH\u0002¢\u0006\u0004\b8\u0010\fJ\u000f\u00109\u001a\u00020\nH\u0002¢\u0006\u0004\b9\u0010\fJ\u000f\u0010:\u001a\u00020\nH\u0002¢\u0006\u0004\b:\u0010\fJ\u000f\u0010;\u001a\u00020\nH\u0002¢\u0006\u0004\b;\u0010\fJ\u000f\u0010<\u001a\u00020\nH\u0002¢\u0006\u0004\b<\u0010\fJ\u000f\u0010=\u001a\u00020\nH\u0002¢\u0006\u0004\b=\u0010\fJ\u000f\u0010>\u001a\u00020\nH\u0002¢\u0006\u0004\b>\u0010\fJ\u000f\u0010?\u001a\u00020\nH\u0002¢\u0006\u0004\b?\u0010\fJ\u000f\u0010@\u001a\u00020\nH\u0002¢\u0006\u0004\b@\u0010\fJ\u000f\u0010A\u001a\u00020\nH\u0002¢\u0006\u0004\bA\u0010\fJ\u000f\u0010B\u001a\u00020\nH\u0002¢\u0006\u0004\bB\u0010\fJ\u000f\u0010C\u001a\u00020\nH\u0002¢\u0006\u0004\bC\u0010\fJ\u000f\u0010D\u001a\u00020\nH\u0002¢\u0006\u0004\bD\u0010\fJ\u000f\u0010E\u001a\u00020\nH\u0002¢\u0006\u0004\bE\u0010\fJ\u000f\u0010F\u001a\u00020\nH\u0002¢\u0006\u0004\bF\u0010\fJ\u000f\u0010G\u001a\u00020\nH\u0002¢\u0006\u0004\bG\u0010\fJ\u000f\u0010H\u001a\u00020\nH\u0002¢\u0006\u0004\bH\u0010\fJ\u000f\u0010I\u001a\u00020\nH\u0002¢\u0006\u0004\bI\u0010\fJ\u000f\u0010J\u001a\u00020\nH\u0002¢\u0006\u0004\bJ\u0010\fJ\u000f\u0010K\u001a\u00020\nH\u0002¢\u0006\u0004\bK\u0010\fJ\u000f\u0010L\u001a\u00020\nH\u0002¢\u0006\u0004\bL\u0010\fJ\u000f\u0010M\u001a\u00020\nH\u0001¢\u0006\u0004\bM\u0010\fJ\u000f\u0010N\u001a\u00020\nH\u0001¢\u0006\u0004\bN\u0010\fJ\u000f\u0010O\u001a\u00020\nH\u0001¢\u0006\u0004\bO\u0010\fJ\u000f\u0010P\u001a\u00020\nH\u0001¢\u0006\u0004\bP\u0010\fJ\u000f\u0010Q\u001a\u00020\nH\u0001¢\u0006\u0004\bQ\u0010\fJ\u000f\u0010R\u001a\u00020\nH\u0001¢\u0006\u0004\bR\u0010\fJ\u000f\u0010S\u001a\u00020\nH\u0001¢\u0006\u0004\bS\u0010\fJ\u000f\u0010T\u001a\u00020\nH\u0001¢\u0006\u0004\bT\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010^\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010b\u001a\u0006\u0012\u0002\b\u00030_8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b`\u0010aR\u0013\u0010f\u001a\u0004\u0018\u00010c8F¢\u0006\u0006\u001a\u0004\bd\u0010e¨\u0006g"}, d2 = {"Landroidx/window/embedding/y3;", "", "Ljava/lang/ClassLoader;", "loader", "Landroidx/window/core/e;", "consumerAdapter", "Landroidx/window/extensions/WindowExtensions;", "windowExtensions", "<init>", "(Ljava/lang/ClassLoader;Landroidx/window/core/e;Landroidx/window/extensions/WindowExtensions;)V", "", "l0", "()Z", "S2", "w0", "A2", "i2", "C2", "e2", "W1", "G0", "C0", "m1", "s1", "o1", "y1", "u1", "E2", "I1", "G2", "a2", "U1", "O1", "E0", "c1", "i1", "g1", "A1", "q1", "w1", "g2", "O2", "I2", "y0", "o2", "K2", "m2", "Q2", "c2", "Q0", "O0", "C1", "k1", "S1", "y2", "G1", "Q1", "u2", "a1", "Y0", "W0", "M1", "s2", "k2", "w2", "U0", "S0", "A0", "K1", "e1", "Y1", "q2", "E1", "M2", "M0", "I0", "K0", "v0", "o0", "p0", "q0", "r0", "s0", "t0", "u0", "a", "Ljava/lang/ClassLoader;", "b", "Landroidx/window/core/e;", "c", "Landroidx/window/extensions/WindowExtensions;", "Landroidx/window/f;", "d", "Landroidx/window/f;", "safeWindowExtensionsProvider", "Ljava/lang/Class;", "n0", "()Ljava/lang/Class;", "activityEmbeddingComponentClass", "Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;", "m0", "()Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;", "activityEmbeddingComponent", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class y3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final ClassLoader f64673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.window.core.e f64674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final WindowExtensions f64675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.window.f f64676d;

    public y3(@qd.l ClassLoader loader, @qd.l androidx.window.core.e consumerAdapter, @qd.l WindowExtensions windowExtensions) {
        Intrinsics.p(loader, "loader");
        Intrinsics.p(consumerAdapter, "consumerAdapter");
        Intrinsics.p(windowExtensions, "windowExtensions");
        this.f64673a = loader;
        this.f64674b = consumerAdapter;
        this.f64675c = windowExtensions;
        this.f64676d = new androidx.window.f(loader);
    }

    private final boolean A0() {
        return i4.b.j("ActivityStack#getTag is not valid", new p2());
    }

    private final boolean A1() {
        return i4.b.j("Class SplitAttributes.SplitType is not valid", new x2());
    }

    private final boolean A2() {
        return i4.b.j("ActivityEmbeddingComponent#setEmbeddingRules is not valid", new Function0() { // from class: androidx.window.embedding.n3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(y3.B2(this.f64586a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B0() throws NoSuchMethodException {
        Method method = ActivityStack.class.getMethod("getTag", null);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method) && bVar.c(method, String.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B1() throws NoSuchMethodException {
        Class<?> cls = Float.TYPE;
        Constructor<?> declaredConstructor = SplitAttributes.SplitType.RatioSplitType.class.getDeclaredConstructor(cls);
        Method method = SplitAttributes.SplitType.RatioSplitType.class.getMethod("getRatio", null);
        Method method2 = SplitAttributes.SplitType.RatioSplitType.class.getMethod("splitEqually", null);
        Constructor<?> declaredConstructor2 = SplitAttributes.SplitType.HingeSplitType.class.getDeclaredConstructor(SplitAttributes.SplitType.class);
        Method method3 = SplitAttributes.SplitType.HingeSplitType.class.getMethod("getFallbackSplitType", null);
        Constructor<?> declaredConstructor3 = SplitAttributes.SplitType.ExpandContainersSplitType.class.getDeclaredConstructor(null);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(declaredConstructor);
        if (!bVar.e(declaredConstructor)) {
            return false;
        }
        Intrinsics.m(method);
        if (!bVar.g(method) || !bVar.c(method, cls)) {
            return false;
        }
        Intrinsics.m(declaredConstructor2);
        if (!bVar.e(declaredConstructor2)) {
            return false;
        }
        Intrinsics.m(method2);
        if (!bVar.g(method2) || !bVar.c(method2, SplitAttributes.SplitType.RatioSplitType.class)) {
            return false;
        }
        Intrinsics.m(method3);
        if (!bVar.g(method3) || !bVar.c(method3, SplitAttributes.SplitType.class)) {
            return false;
        }
        Intrinsics.m(declaredConstructor3);
        return bVar.e(declaredConstructor3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B2(y3 y3Var) throws NoSuchMethodException {
        Method method = y3Var.n0().getMethod("setEmbeddingRules", Set.class);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method);
    }

    private final boolean C0() {
        return i4.b.j("Class ActivityRule.Builder is not valid", new n2());
    }

    private final boolean C1() {
        return i4.b.j("Class WindowAttributes is not valid", new k2());
    }

    private final boolean C2() {
        return i4.b.j("ActivityEmbeddingComponent#setSplitInfoCallback is not valid", new Function0() { // from class: androidx.window.embedding.b3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(y3.D2(this.f64349a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean D0() throws NoSuchMethodException {
        Method method = ActivityRule.Builder.class.getMethod("setShouldAlwaysExpand", Boolean.TYPE);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method) && bVar.c(method, ActivityRule.Builder.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean D1() throws NoSuchMethodException {
        Method method = WindowAttributes.class.getMethod("getDimAreaBehavior", null);
        Method method2 = SplitAttributes.class.getMethod("getWindowAttributes", null);
        Method method3 = SplitAttributes.Builder.class.getMethod("setWindowAttributes", WindowAttributes.class);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        if (!bVar.g(method) || !bVar.c(method, Integer.TYPE)) {
            return false;
        }
        Intrinsics.m(method2);
        if (!bVar.g(method2) || !bVar.c(method2, WindowAttributes.class)) {
            return false;
        }
        Intrinsics.m(method3);
        return bVar.g(method3) && bVar.c(method3, SplitAttributes.Builder.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean D2(y3 y3Var) throws NoSuchMethodException {
        Class clsC = y3Var.f64674b.c();
        if (clsC == null) {
            return false;
        }
        Method method = y3Var.n0().getMethod("setSplitInfoCallback", clsC);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method);
    }

    private final boolean E0() {
        return i4.b.j("Class ActivityRule.Builder is not valid", new u2());
    }

    private final boolean E1() {
        return i4.b.j("clearActivityStackAttributesCalculator is not valid", new Function0() { // from class: androidx.window.embedding.t1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(y3.F1(this.f64624a));
            }
        });
    }

    private final boolean E2() {
        return i4.b.j("ActivityEmbeddingComponent#setSplitInfoCallback is not valid", new Function0() { // from class: androidx.window.embedding.c3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(y3.F2(this.f64361a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean F0() throws NoSuchMethodException {
        Constructor<?> declaredConstructor = ActivityRule.Builder.class.getDeclaredConstructor(Predicate.class, Predicate.class);
        Method method = ActivityRule.Builder.class.getMethod("setTag", String.class);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(declaredConstructor);
        if (!bVar.e(declaredConstructor)) {
            return false;
        }
        Intrinsics.m(method);
        return bVar.g(method) && bVar.c(method, ActivityRule.Builder.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean F1(y3 y3Var) throws NoSuchMethodException {
        Method method = y3Var.n0().getMethod("clearActivityStackAttributesCalculator", null);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean F2(y3 y3Var) throws NoSuchMethodException {
        Method method = y3Var.n0().getMethod("setSplitInfoCallback", Consumer.class);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method);
    }

    private final boolean G0() {
        return i4.b.j("Class ActivityRule is not valid", new y1());
    }

    private final boolean G1() {
        return i4.b.j("ActivityEmbeddingComponent#clearEmbeddedActivityWindowInfoCallback is not valid", new Function0() { // from class: androidx.window.embedding.u1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(y3.H1(this.f64628a));
            }
        });
    }

    private final boolean G2() {
        return i4.b.j("ActivityEmbeddingComponent#setSplitAttributesCalculator is not valid", new Function0() { // from class: androidx.window.embedding.p3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(y3.H2(this.f64592a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean H0() throws NoSuchMethodException {
        Method method = ActivityRule.class.getMethod("shouldAlwaysExpand", null);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method) && bVar.c(method, Boolean.TYPE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean H1(y3 y3Var) throws NoSuchMethodException {
        Method method = y3Var.n0().getMethod("clearEmbeddedActivityWindowInfoCallback", null);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean H2(y3 y3Var) throws NoSuchMethodException {
        Method method = y3Var.n0().getMethod("setSplitAttributesCalculator", Function.class);
        Method method2 = y3Var.n0().getMethod("clearSplitAttributesCalculator", null);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        if (!bVar.g(method)) {
            return false;
        }
        Intrinsics.m(method2);
        return bVar.g(method2);
    }

    private final boolean I0() {
        return i4.b.j("Class ActivityStackAttributes.Builder is not valid", new s2());
    }

    private final boolean I1() {
        return i4.b.j("ActivityEmbeddingComponent#clearSplitInfoCallback is not valid", new Function0() { // from class: androidx.window.embedding.i2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(y3.J1(this.f64466a));
            }
        });
    }

    private final boolean I2() {
        return i4.b.j("SplitInfo#getToken is not valid", new x1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean J0() throws NoSuchMethodException {
        Constructor<?> declaredConstructor = ActivityStackAttributes.Builder.class.getDeclaredConstructor(null);
        Method method = ActivityStackAttributes.Builder.class.getMethod("setRelativeBounds", Rect.class);
        Method method2 = ActivityStackAttributes.Builder.class.getMethod("setWindowAttributes", WindowAttributes.class);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(declaredConstructor);
        if (!bVar.e(declaredConstructor)) {
            return false;
        }
        Intrinsics.m(method);
        if (!bVar.g(method) || !bVar.c(method, ActivityStackAttributes.Builder.class)) {
            return false;
        }
        Intrinsics.m(method2);
        return bVar.g(method2) && bVar.c(method2, ActivityStackAttributes.Builder.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean J1(y3 y3Var) throws NoSuchMethodException {
        Method method = y3Var.n0().getMethod("clearSplitInfoCallback", null);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean J2() throws NoSuchMethodException {
        Method method = SplitInfo.class.getMethod("getToken", null);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method) && bVar.c(method, IBinder.class);
    }

    private final boolean K0() {
        return i4.b.j("Class ActivityStackAttributesCalculatorParams is not valid", new a2());
    }

    private final boolean K1() {
        return i4.b.j("getActivityStackToken is not valid", new Function0() { // from class: androidx.window.embedding.o3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(y3.L1(this.f64590a));
            }
        });
    }

    private final boolean K2() {
        return i4.b.j("unregisterActivityStackCallback is not valid", new Function0() { // from class: androidx.window.embedding.w3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(y3.L2(this.f64654a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean L0() throws NoSuchMethodException {
        Method method = ActivityStackAttributesCalculatorParams.class.getMethod("getParentContainerInfo", null);
        Method method2 = ActivityStackAttributesCalculatorParams.class.getMethod("getActivityStackTag", null);
        Method method3 = ActivityStackAttributesCalculatorParams.class.getMethod("getLaunchOptions", null);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        if (!bVar.g(method) || !bVar.c(method, ParentContainerInfo.class)) {
            return false;
        }
        Intrinsics.m(method2);
        if (!bVar.g(method2) || !bVar.c(method2, String.class)) {
            return false;
        }
        Intrinsics.m(method3);
        return bVar.g(method3) && bVar.c(method3, Bundle.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean L1(y3 y3Var) throws NoSuchMethodException {
        Method method = y3Var.n0().getMethod("getActivityStackToken", String.class);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method) && bVar.c(method, ActivityStack.Token.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean L2(y3 y3Var) throws NoSuchMethodException {
        Method method = y3Var.n0().getMethod("unregisterActivityStackCallback", Consumer.class);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method);
    }

    private final boolean M0() {
        return i4.b.j("Class ActivityStackAttributes is not valid", new o1());
    }

    private final boolean M1() {
        return i4.b.j("SplitAttributes#getAnimationParams is not valid", new c2());
    }

    private final boolean M2() {
        return i4.b.j("updateActivityStackAttributes is not valid", new Function0() { // from class: androidx.window.embedding.w1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(y3.N2(this.f64653a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean N0() throws NoSuchMethodException {
        Method method = ActivityStackAttributes.class.getMethod("getRelativeBounds", null);
        Method method2 = ActivityStackAttributes.class.getMethod("getWindowAttributes", null);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        if (!bVar.g(method) || !bVar.c(method, Rect.class)) {
            return false;
        }
        Intrinsics.m(method2);
        return bVar.g(method2) && bVar.c(method2, WindowAttributes.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean N1() throws NoSuchMethodException {
        Method method = SplitAttributes.class.getMethod("getAnimationParams", null);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method) && bVar.c(method, AnimationParams.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean N2(y3 y3Var) throws NoSuchMethodException {
        Method method = y3Var.n0().getMethod("updateActivityStackAttributes", ActivityStack.Token.class, ActivityStackAttributes.class);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method);
    }

    private final boolean O0() {
        return i4.b.j("Class ActivityStack.Token is not valid", new x3());
    }

    private final boolean O1() {
        return i4.b.j("SplitRule#getDefaultSplitAttributes is not valid", new a3());
    }

    private final boolean O2() {
        return i4.b.j("#updateSplitAttributes is not valid", new Function0() { // from class: androidx.window.embedding.j2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(y3.P2(this.f64483a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean P0() throws NoSuchFieldException, NoSuchMethodException {
        Method method = ActivityStack.Token.class.getMethod("toBundle", null);
        Method method2 = ActivityStack.Token.class.getMethod("readFromBundle", Bundle.class);
        Method method3 = ActivityStack.Token.class.getMethod("createFromBinder", IBinder.class);
        Field declaredField = ActivityStack.Token.class.getDeclaredField("INVALID_ACTIVITY_STACK_TOKEN");
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        if (!bVar.g(method) || !bVar.c(method, Bundle.class)) {
            return false;
        }
        Intrinsics.m(method2);
        if (!bVar.g(method2) || !bVar.c(method2, ActivityStack.Token.class)) {
            return false;
        }
        Intrinsics.m(method3);
        if (!bVar.g(method3) || !bVar.c(method3, ActivityStack.Token.class)) {
            return false;
        }
        Intrinsics.m(declaredField);
        return bVar.f(declaredField);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean P1() throws NoSuchMethodException {
        Method method = SplitRule.class.getMethod("getDefaultSplitAttributes", null);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method) && bVar.c(method, SplitAttributes.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean P2(y3 y3Var) throws NoSuchMethodException {
        Method method = y3Var.n0().getMethod("updateSplitAttributes", IBinder.class, SplitAttributes.class);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method);
    }

    private final boolean Q0() {
        return i4.b.j("Class AnimationBackground is not valid", new t2());
    }

    private final boolean Q1() {
        return i4.b.j("SplitAttributes#getDividerAttributes is not valid", new j3());
    }

    private final boolean Q2() {
        return i4.b.j("updateSplitAttributes is not valid", new Function0() { // from class: androidx.window.embedding.r3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(y3.R2(this.f64619a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean R0() throws NoSuchFieldException, NoSuchMethodException {
        Class<?> cls = Integer.TYPE;
        Method method = AnimationBackground.class.getMethod("createColorBackground", cls);
        Field declaredField = AnimationBackground.class.getDeclaredField("ANIMATION_BACKGROUND_DEFAULT");
        Method method2 = AnimationBackground.ColorBackground.class.getMethod("getColor", null);
        Method method3 = SplitAttributes.class.getMethod("getAnimationBackground", null);
        Method method4 = SplitAttributes.Builder.class.getMethod("setAnimationBackground", AnimationBackground.class);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        if (!bVar.g(method) || !bVar.c(method, AnimationBackground.ColorBackground.class)) {
            return false;
        }
        Intrinsics.m(declaredField);
        if (!bVar.f(declaredField)) {
            return false;
        }
        Intrinsics.m(method2);
        if (!bVar.g(method2) || !bVar.c(method2, cls)) {
            return false;
        }
        Intrinsics.m(method3);
        if (!bVar.g(method3) || !bVar.c(method3, AnimationBackground.class)) {
            return false;
        }
        Intrinsics.m(method4);
        return bVar.g(method4) && bVar.c(method4, SplitAttributes.Builder.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean R1() throws NoSuchMethodException {
        Method method = SplitAttributes.class.getMethod("getDividerAttributes", null);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method) && bVar.c(method, DividerAttributes.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean R2(y3 y3Var) throws NoSuchMethodException {
        Method method = y3Var.n0().getMethod("updateSplitAttributes", SplitInfo.Token.class, SplitAttributes.class);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method);
    }

    private final boolean S0() {
        return i4.b.j("Class AnimationParams.Builder is not valid", new r2());
    }

    private final boolean S1() {
        return i4.b.j("ActivityEmbeddingComponent#getEmbeddedActivityWindowInfo is not valid", new Function0() { // from class: androidx.window.embedding.g2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(y3.T1(this.f64429a));
            }
        });
    }

    private final boolean S2() {
        return A0() && K1() && e1() && Y1() && q2() && E1() && M2() && M0() && I0() && K0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean T0() throws NoSuchMethodException {
        Method method = AnimationParams.Builder.class.getMethod("setAnimationBackground", AnimationBackground.class);
        Class cls = Integer.TYPE;
        Method method2 = AnimationParams.Builder.class.getMethod("setOpenAnimationResId", cls);
        Method method3 = AnimationParams.Builder.class.getMethod("setCloseAnimationResId", cls);
        Method method4 = AnimationParams.Builder.class.getMethod("setChangeAnimationResId", cls);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        if (!bVar.g(method) || !bVar.c(method, AnimationParams.Builder.class)) {
            return false;
        }
        Intrinsics.m(method2);
        if (!bVar.g(method2) || !bVar.c(method2, AnimationParams.Builder.class)) {
            return false;
        }
        Intrinsics.m(method3);
        if (!bVar.g(method3) || !bVar.c(method3, AnimationParams.Builder.class)) {
            return false;
        }
        Intrinsics.m(method4);
        return bVar.g(method4) && bVar.c(method4, AnimationParams.Builder.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean T1(y3 y3Var) throws NoSuchMethodException {
        Method method = y3Var.n0().getMethod("getEmbeddedActivityWindowInfo", Activity.class);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method) && bVar.c(method, EmbeddedActivityWindowInfo.class);
    }

    private final boolean U0() {
        return i4.b.j("Class AnimationParams is not valid", new v2());
    }

    private final boolean U1() {
        return i4.b.j("SplitPlaceholderRule#getFinishPrimaryWithPlaceholder is not valid", new z1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean V0() throws NoSuchFieldException, NoSuchMethodException {
        Field declaredField = AnimationParams.class.getDeclaredField("DEFAULT_ANIMATION_RESOURCES_ID");
        Method method = AnimationParams.class.getMethod("getAnimationBackground", null);
        Method method2 = AnimationParams.class.getMethod("getOpenAnimationResId", null);
        Method method3 = AnimationParams.class.getMethod("getCloseAnimationResId", null);
        Method method4 = AnimationParams.class.getMethod("getChangeAnimationResId", null);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(declaredField);
        if (!bVar.f(declaredField)) {
            return false;
        }
        Intrinsics.m(method);
        if (!bVar.g(method) || !bVar.c(method, AnimationBackground.class)) {
            return false;
        }
        Intrinsics.m(method2);
        if (!bVar.g(method2)) {
            return false;
        }
        Class<?> cls = Integer.TYPE;
        if (!bVar.c(method2, cls)) {
            return false;
        }
        Intrinsics.m(method3);
        if (!bVar.g(method3) || !bVar.c(method3, cls)) {
            return false;
        }
        Intrinsics.m(method4);
        return bVar.g(method4) && bVar.c(method4, cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean V1() throws NoSuchMethodException {
        Method method = SplitPlaceholderRule.class.getMethod("getFinishPrimaryWithPlaceholder", null);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method) && bVar.c(method, Integer.TYPE);
    }

    private final boolean W0() {
        return i4.b.j("Class DividerAttributes.Builder is not valid", new o2());
    }

    private final boolean W1() {
        return i4.b.j("SplitRule#getLayoutDirection is not valid", new l3());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean X0() throws NoSuchMethodException {
        Class cls = Integer.TYPE;
        Constructor<?> declaredConstructor = DividerAttributes.Builder.class.getDeclaredConstructor(cls);
        Constructor<?> declaredConstructor2 = DividerAttributes.Builder.class.getDeclaredConstructor(DividerAttributes.class);
        Method method = DividerAttributes.Builder.class.getMethod("setWidthDp", cls);
        Class cls2 = Float.TYPE;
        Method method2 = DividerAttributes.Builder.class.getMethod("setPrimaryMinRatio", cls2);
        Method method3 = DividerAttributes.Builder.class.getMethod("setPrimaryMaxRatio", cls2);
        Method method4 = DividerAttributes.Builder.class.getMethod("setDividerColor", cls);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(declaredConstructor);
        if (!bVar.e(declaredConstructor)) {
            return false;
        }
        Intrinsics.m(declaredConstructor2);
        if (!bVar.e(declaredConstructor2)) {
            return false;
        }
        Intrinsics.m(method);
        if (!bVar.g(method) || !bVar.c(method, DividerAttributes.Builder.class)) {
            return false;
        }
        Intrinsics.m(method2);
        if (!bVar.g(method2) || !bVar.c(method2, DividerAttributes.Builder.class)) {
            return false;
        }
        Intrinsics.m(method3);
        if (!bVar.g(method3) || !bVar.c(method3, DividerAttributes.Builder.class)) {
            return false;
        }
        Intrinsics.m(method4);
        return bVar.g(method4) && bVar.c(method4, DividerAttributes.Builder.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean X1() throws NoSuchMethodException {
        Method method = SplitRule.class.getMethod("getLayoutDirection", null);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method) && bVar.c(method, Integer.TYPE);
    }

    private final boolean Y0() {
        return i4.b.j("Class DividerAttributes is not valid", new m3());
    }

    private final boolean Y1() {
        return i4.b.j("ActivityEmbeddingComponent#getParentContainerInfo is not valid", new Function0() { // from class: androidx.window.embedding.k3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(y3.Z1(this.f64511a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Z0() throws NoSuchMethodException {
        Method method = DividerAttributes.class.getMethod("getDividerType", null);
        Method method2 = DividerAttributes.class.getMethod("getWidthDp", null);
        Method method3 = DividerAttributes.class.getMethod("getPrimaryMinRatio", null);
        Method method4 = DividerAttributes.class.getMethod("getPrimaryMaxRatio", null);
        Method method5 = DividerAttributes.class.getMethod("getDividerColor", null);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        if (!bVar.g(method)) {
            return false;
        }
        Class<?> cls = Integer.TYPE;
        if (!bVar.c(method, cls)) {
            return false;
        }
        Intrinsics.m(method2);
        if (!bVar.g(method2) || !bVar.c(method2, cls)) {
            return false;
        }
        Intrinsics.m(method3);
        if (!bVar.g(method3)) {
            return false;
        }
        Class<?> cls2 = Float.TYPE;
        if (!bVar.c(method3, cls2)) {
            return false;
        }
        Intrinsics.m(method4);
        if (!bVar.g(method4) || !bVar.c(method4, cls2)) {
            return false;
        }
        Intrinsics.m(method5);
        return bVar.g(method5) && bVar.c(method5, cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Z1(y3 y3Var) throws NoSuchMethodException {
        Method method = y3Var.n0().getMethod("getParentContainerInfo", ActivityStack.Token.class);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method) && bVar.c(method, ParentContainerInfo.class);
    }

    private final boolean a1() {
        return i4.b.j("Class EmbeddedActivityWindowInfo is not valid", new g3());
    }

    private final boolean a2() {
        return i4.b.j("SplitInfo#getSplitAttributes is not valid", new v3());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b1() throws NoSuchMethodException {
        Method method = EmbeddedActivityWindowInfo.class.getMethod("getActivity", null);
        Method method2 = EmbeddedActivityWindowInfo.class.getMethod("isEmbedded", null);
        Method method3 = EmbeddedActivityWindowInfo.class.getMethod("getTaskBounds", null);
        Method method4 = EmbeddedActivityWindowInfo.class.getMethod("getActivityStackBounds", null);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        if (!bVar.g(method) || !bVar.c(method, Activity.class)) {
            return false;
        }
        Intrinsics.m(method2);
        if (!bVar.g(method2) || !bVar.c(method2, Boolean.TYPE)) {
            return false;
        }
        Intrinsics.m(method3);
        if (!bVar.g(method3) || !bVar.c(method3, Rect.class)) {
            return false;
        }
        Intrinsics.m(method4);
        return bVar.g(method4) && bVar.c(method4, Rect.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b2() throws NoSuchMethodException {
        Method method = SplitInfo.class.getMethod("getSplitAttributes", null);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method) && bVar.c(method, SplitAttributes.class);
    }

    private final boolean c1() {
        return i4.b.j("Class EmbeddingRule is not valid", new v1());
    }

    private final boolean c2() {
        return i4.b.j("SplitInfo#getSplitInfoToken is not valid", new s1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d1() throws NoSuchMethodException {
        Method method = t0.class.getMethod("a", null);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method) && bVar.c(method, String.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d2() throws NoSuchMethodException {
        Method method = SplitInfo.class.getMethod("getSplitInfoToken", null);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method) && bVar.c(method, SplitInfo.Token.class);
    }

    private final boolean e1() {
        return i4.b.j("ParentContainerInfo is not valid", new i3());
    }

    private final boolean e2() {
        return i4.b.j("SplitRule#getSplitRatio is not valid", new y2());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f1() throws NoSuchMethodException {
        Method method = ParentContainerInfo.class.getMethod("getWindowMetrics", null);
        Method method2 = ParentContainerInfo.class.getMethod("getConfiguration", null);
        Method method3 = ParentContainerInfo.class.getMethod("getWindowLayoutInfo", null);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        if (!bVar.g(method) || !bVar.c(method, y.a())) {
            return false;
        }
        Intrinsics.m(method2);
        if (!bVar.g(method2) || !bVar.c(method2, Configuration.class)) {
            return false;
        }
        Intrinsics.m(method3);
        return bVar.g(method3) && bVar.c(method3, WindowLayoutInfo.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f2() throws NoSuchMethodException {
        Method method = SplitRule.class.getMethod("getSplitRatio", null);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method) && bVar.c(method, Float.TYPE);
    }

    private final boolean g1() {
        return i4.b.j("Class SplitAttributesCalculatorParams is not valid", new h2());
    }

    private final boolean g2() {
        return i4.b.j("#invalidateTopVisibleSplitAttributes is not valid", new Function0() { // from class: androidx.window.embedding.m2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(y3.h2(this.f64581a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h1() throws NoSuchMethodException {
        Method method = SplitAttributesCalculatorParams.class.getMethod("getParentWindowMetrics", null);
        Method method2 = SplitAttributesCalculatorParams.class.getMethod("getParentConfiguration", null);
        Method method3 = SplitAttributesCalculatorParams.class.getMethod("getDefaultSplitAttributes", null);
        Method method4 = SplitAttributesCalculatorParams.class.getMethod("areDefaultConstraintsSatisfied", null);
        Method method5 = SplitAttributesCalculatorParams.class.getMethod("getParentWindowLayoutInfo", null);
        Method method6 = SplitAttributesCalculatorParams.class.getMethod("getSplitRuleTag", null);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        if (!bVar.g(method) || !bVar.c(method, y.a())) {
            return false;
        }
        Intrinsics.m(method2);
        if (!bVar.g(method2) || !bVar.c(method2, Configuration.class)) {
            return false;
        }
        Intrinsics.m(method3);
        if (!bVar.g(method3) || !bVar.c(method3, SplitAttributes.class)) {
            return false;
        }
        Intrinsics.m(method4);
        if (!bVar.g(method4) || !bVar.c(method4, Boolean.TYPE)) {
            return false;
        }
        Intrinsics.m(method5);
        if (!bVar.g(method5) || !bVar.c(method5, WindowLayoutInfo.class)) {
            return false;
        }
        Intrinsics.m(method6);
        return bVar.g(method6) && bVar.c(method6, String.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h2(y3 y3Var) throws NoSuchMethodException {
        Method method = y3Var.n0().getMethod("invalidateTopVisibleSplitAttributes", null);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method);
    }

    private final boolean i1() {
        return i4.b.j("Class SplitAttributes is not valid", new w2());
    }

    private final boolean i2() {
        return i4.b.j("ActivityEmbeddingComponent#isActivityEmbedded is not valid", new Function0() { // from class: androidx.window.embedding.z2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(y3.j2(this.f64683a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean j1() throws NoSuchMethodException {
        Method method = SplitAttributes.class.getMethod("getLayoutDirection", null);
        Method method2 = SplitAttributes.class.getMethod("getSplitType", null);
        Method method3 = SplitAttributes.Builder.class.getMethod("setSplitType", SplitAttributes.SplitType.class);
        Class<?> cls = Integer.TYPE;
        Method method4 = SplitAttributes.Builder.class.getMethod("setLayoutDirection", cls);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        if (!bVar.g(method) || !bVar.c(method, cls)) {
            return false;
        }
        Intrinsics.m(method2);
        if (!bVar.g(method2) || !bVar.c(method2, SplitAttributes.SplitType.class)) {
            return false;
        }
        Intrinsics.m(method3);
        if (!bVar.g(method3)) {
            return false;
        }
        Intrinsics.m(method4);
        return bVar.g(method4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean j2(y3 y3Var) throws NoSuchMethodException {
        Method method = y3Var.n0().getMethod("isActivityEmbedded", Activity.class);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method) && bVar.c(method, Boolean.TYPE);
    }

    private final boolean k1() {
        return i4.b.j("SplitInfo.Token is not valid", new l2());
    }

    private final boolean k2() {
        return i4.b.j("DividerAttributes#isDraggingToFullscreenAllowed is not valid", new e3());
    }

    private final boolean l0() {
        if (!v0()) {
            return false;
        }
        int iC = androidx.window.h.f64717b.a().c();
        if (iC == 1) {
            return o0();
        }
        if (iC == 2) {
            return p0();
        }
        if (3 <= iC && iC < 5) {
            return q0();
        }
        if (iC == 5) {
            return r0();
        }
        if (iC == 6) {
            return s0();
        }
        if (iC == 7) {
            return t0();
        }
        if (8 > iC || iC > Integer.MAX_VALUE) {
            return false;
        }
        return t0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l1() throws NoSuchMethodException {
        Method method = SplitInfo.Token.class.getMethod("createFromBinder", IBinder.class);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method) && bVar.c(method, SplitInfo.Token.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l2() throws NoSuchMethodException {
        Method method = DividerAttributes.class.getMethod("isDraggingToFullscreenAllowed", null);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method) && bVar.c(method, Boolean.TYPE);
    }

    private final boolean m1() {
        return i4.b.j("Class SplitInfo is not valid", new f2());
    }

    private final boolean m2() {
        return i4.b.j("#pin(unPin)TopActivityStack is not valid", new Function0() { // from class: androidx.window.embedding.r1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(y3.n2(this.f64618a));
            }
        });
    }

    private final Class<?> n0() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.f64673a.loadClass("androidx.window.extensions.embedding.ActivityEmbeddingComponent");
        Intrinsics.o(clsLoadClass, "loadClass(...)");
        return clsLoadClass;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n1() throws NoSuchMethodException {
        Method method = SplitInfo.class.getMethod("getPrimaryActivityStack", null);
        Method method2 = SplitInfo.class.getMethod("getSecondaryActivityStack", null);
        Method method3 = SplitInfo.class.getMethod("getSplitRatio", null);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        if (!bVar.g(method) || !bVar.c(method, ActivityStack.class)) {
            return false;
        }
        Intrinsics.m(method2);
        if (!bVar.g(method2) || !bVar.c(method2, ActivityStack.class)) {
            return false;
        }
        Intrinsics.m(method3);
        return bVar.g(method3) && bVar.c(method3, Float.TYPE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n2(y3 y3Var) throws NoSuchMethodException, ClassNotFoundException {
        Method method = SplitPinRule.class.getMethod("isSticky", null);
        Class<?> clsN0 = y3Var.n0();
        Class cls = Integer.TYPE;
        Method method2 = clsN0.getMethod("pinTopActivityStack", cls, SplitPinRule.class);
        Method method3 = y3Var.n0().getMethod("unpinTopActivityStack", cls);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        if (!bVar.g(method)) {
            return false;
        }
        Class<?> cls2 = Boolean.TYPE;
        if (!bVar.c(method, cls2)) {
            return false;
        }
        Intrinsics.m(method2);
        if (!bVar.g(method2) || !bVar.c(method2, cls2)) {
            return false;
        }
        Intrinsics.m(method3);
        return bVar.g(method3);
    }

    private final boolean o1() {
        return i4.b.j("Class SplitPairRule.Builder is not valid", new p1());
    }

    private final boolean o2() {
        return i4.b.j("registerActivityStackCallback is not valid", new Function0() { // from class: androidx.window.embedding.q3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(y3.p2(this.f64606a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p1() throws NoSuchMethodException {
        Method method = SplitPairRule.Builder.class.getMethod("setSplitRatio", Float.TYPE);
        Method method2 = SplitPairRule.Builder.class.getMethod("setLayoutDirection", Integer.TYPE);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        if (!bVar.g(method) || !bVar.c(method, SplitPairRule.Builder.class)) {
            return false;
        }
        Intrinsics.m(method2);
        return bVar.g(method2) && bVar.c(method2, SplitPairRule.Builder.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p2(y3 y3Var) throws NoSuchMethodException {
        Method method = y3Var.n0().getMethod("registerActivityStackCallback", Executor.class, Consumer.class);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method);
    }

    private final boolean q1() {
        return i4.b.j("Class SplitPairRule.Builder is not valid", new n1());
    }

    private final boolean q2() {
        return i4.b.j("setActivityStackAttributesCalculator is not valid", new Function0() { // from class: androidx.window.embedding.e2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(y3.r2(this.f64393a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r1() throws NoSuchMethodException {
        Constructor<?> declaredConstructor = SplitPairRule.Builder.class.getDeclaredConstructor(Predicate.class, Predicate.class, Predicate.class);
        Method method = SplitPairRule.Builder.class.getMethod("setDefaultSplitAttributes", SplitAttributes.class);
        Method method2 = SplitPairRule.Builder.class.getMethod("setTag", String.class);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(declaredConstructor);
        if (!bVar.e(declaredConstructor)) {
            return false;
        }
        Intrinsics.m(method);
        if (!bVar.g(method) || !bVar.c(method, SplitPairRule.Builder.class)) {
            return false;
        }
        Intrinsics.m(method2);
        return bVar.g(method2) && bVar.c(method2, SplitPairRule.Builder.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r2(y3 y3Var) throws NoSuchMethodException {
        Method method = y3Var.n0().getMethod("setActivityStackAttributesCalculator", Function.class);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method);
    }

    private final boolean s1() {
        return i4.b.j("Class SplitPairRule is not valid", new u3());
    }

    private final boolean s2() {
        return i4.b.j("SplitAttributes#setAnimationParams is not valid", new t3());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t1() throws NoSuchMethodException {
        Method method = SplitPairRule.class.getMethod("getFinishPrimaryWithSecondary", null);
        Method method2 = SplitPairRule.class.getMethod("getFinishSecondaryWithPrimary", null);
        Method method3 = SplitPairRule.class.getMethod("shouldClearTop", null);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        if (!bVar.g(method)) {
            return false;
        }
        Class<?> cls = Integer.TYPE;
        if (!bVar.c(method, cls)) {
            return false;
        }
        Intrinsics.m(method2);
        if (!bVar.g(method2) || !bVar.c(method2, cls)) {
            return false;
        }
        Intrinsics.m(method3);
        return bVar.g(method3) && bVar.c(method3, Boolean.TYPE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t2() throws NoSuchMethodException {
        Method method = SplitAttributes.Builder.class.getMethod("setAnimationParams", AnimationParams.class);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method) && bVar.c(method, SplitAttributes.Builder.class);
    }

    private final boolean u1() {
        return i4.b.j("Class SplitPlaceholderRule.Builder is not valid", new b2());
    }

    private final boolean u2() {
        return i4.b.j("SplitAttributes#setDividerAttributes is not valid", new q2());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v1() throws NoSuchMethodException {
        Method method = SplitPlaceholderRule.Builder.class.getMethod("setSplitRatio", Float.TYPE);
        Class cls = Integer.TYPE;
        Method method2 = SplitPlaceholderRule.Builder.class.getMethod("setLayoutDirection", cls);
        Method method3 = SplitPlaceholderRule.Builder.class.getMethod("setSticky", Boolean.TYPE);
        Method method4 = SplitPlaceholderRule.Builder.class.getMethod("setFinishPrimaryWithSecondary", cls);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        if (!bVar.g(method) || !bVar.c(method, SplitPlaceholderRule.Builder.class)) {
            return false;
        }
        Intrinsics.m(method2);
        if (!bVar.g(method2) || !bVar.c(method2, SplitPlaceholderRule.Builder.class)) {
            return false;
        }
        Intrinsics.m(method3);
        if (!bVar.g(method3) || !bVar.c(method3, SplitPlaceholderRule.Builder.class)) {
            return false;
        }
        Intrinsics.m(method4);
        return bVar.g(method4) && bVar.c(method4, SplitPlaceholderRule.Builder.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v2() throws NoSuchMethodException {
        Method method = SplitAttributes.Builder.class.getMethod("setDividerAttributes", DividerAttributes.class);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method) && bVar.c(method, SplitAttributes.Builder.class);
    }

    private final boolean w0() {
        return i4.b.j("WindowExtensions#getActivityEmbeddingComponent is not valid", new Function0() { // from class: androidx.window.embedding.s3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(y3.x0(this.f64621a));
            }
        });
    }

    private final boolean w1() {
        return i4.b.j("Class SplitPlaceholderRule.Builder is not valid", new h3());
    }

    private final boolean w2() {
        return i4.b.j("DividerAttributes.Builder#setDraggingToFullscreenAllowed is not valid", new d2());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean x0(y3 y3Var) throws NoSuchMethodException, ClassNotFoundException {
        Method method = y3Var.f64676d.d().getMethod("getActivityEmbeddingComponent", null);
        Class<?> clsN0 = y3Var.n0();
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method) && bVar.c(method, clsN0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean x1() throws NoSuchMethodException {
        Constructor<?> declaredConstructor = SplitPlaceholderRule.Builder.class.getDeclaredConstructor(Intent.class, Predicate.class, Predicate.class, Predicate.class);
        Method method = SplitPlaceholderRule.Builder.class.getMethod("setDefaultSplitAttributes", SplitAttributes.class);
        Method method2 = SplitPlaceholderRule.Builder.class.getMethod("setFinishPrimaryWithPlaceholder", Integer.TYPE);
        Method method3 = SplitPlaceholderRule.Builder.class.getMethod("setTag", String.class);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(declaredConstructor);
        if (!bVar.e(declaredConstructor)) {
            return false;
        }
        Intrinsics.m(method);
        if (!bVar.g(method) || !bVar.c(method, SplitPlaceholderRule.Builder.class)) {
            return false;
        }
        Intrinsics.m(method2);
        if (!bVar.g(method2) || !bVar.c(method2, SplitPlaceholderRule.Builder.class)) {
            return false;
        }
        Intrinsics.m(method3);
        return bVar.g(method3) && bVar.c(method3, SplitPlaceholderRule.Builder.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean x2() throws NoSuchMethodException {
        Method method = DividerAttributes.Builder.class.getMethod("setDraggingToFullscreenAllowed", Boolean.TYPE);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method) && bVar.c(method, DividerAttributes.Builder.class);
    }

    private final boolean y0() {
        return i4.b.j("ActivityStack#getActivityToken is not valid", new d3());
    }

    private final boolean y1() {
        return i4.b.j("Class SplitPlaceholderRule is not valid", new f3());
    }

    private final boolean y2() {
        return i4.b.j("ActivityEmbeddingComponent#setEmbeddedActivityWindowInfoCallback is not valid", new Function0() { // from class: androidx.window.embedding.q1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(y3.z2(this.f64605a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z0() throws NoSuchMethodException {
        Method method = ActivityStack.class.getMethod("getActivityStackToken", null);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method) && bVar.c(method, ActivityStack.Token.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z1() throws NoSuchMethodException {
        Method method = SplitPlaceholderRule.class.getMethod("getPlaceholderIntent", null);
        Method method2 = SplitPlaceholderRule.class.getMethod("isSticky", null);
        Method method3 = SplitPlaceholderRule.class.getMethod("getFinishPrimaryWithSecondary", null);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        if (!bVar.g(method) || !bVar.c(method, Intent.class)) {
            return false;
        }
        Intrinsics.m(method2);
        if (!bVar.g(method2) || !bVar.c(method2, Boolean.TYPE)) {
            return false;
        }
        Intrinsics.m(method3);
        return bVar.g(method3) && bVar.c(method3, Integer.TYPE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z2(y3 y3Var) throws NoSuchMethodException {
        Method method = y3Var.n0().getMethod("setEmbeddedActivityWindowInfoCallback", Executor.class, Consumer.class);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method);
    }

    @qd.m
    public final ActivityEmbeddingComponent m0() {
        if (!l0()) {
            return null;
        }
        try {
            return this.f64675c.getActivityEmbeddingComponent();
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    @androidx.annotation.m1
    public final boolean o0() {
        return A2() && i2() && C2() && e2() && W1() && G0() && C0() && m1() && s1() && o1() && y1() && u1();
    }

    @androidx.annotation.m1
    public final boolean p0() {
        return o0() && E2() && I1() && G2() && a2() && U1() && O1() && E0() && c1() && i1() && g1() && A1() && q1() && w1();
    }

    @androidx.annotation.m1
    public final boolean q0() {
        return p0() && g2() && O2() && I2();
    }

    @androidx.annotation.m1
    public final boolean r0() {
        return q0() && y0() && o2() && K2() && m2() && Q2() && c2() && Q0() && O0() && C1() && k1();
    }

    @androidx.annotation.m1
    public final boolean s0() {
        return r0() && S1() && y2() && G1() && Q1() && u2() && a1() && Y0() && W0();
    }

    @androidx.annotation.m1
    public final boolean t0() {
        return s0() && M1() && s2() && k2() && w2() && U0() && S0();
    }

    @androidx.annotation.m1
    public final boolean u0() {
        return t0();
    }

    @androidx.annotation.m1
    public final boolean v0() {
        return this.f64676d.i() && w0();
    }
}