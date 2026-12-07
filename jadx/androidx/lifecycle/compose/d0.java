package androidx.lifecycle.compose;

import androidx.compose.runtime.e9;
import androidx.compose.runtime.g6;
import androidx.lifecycle.o0;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LocalLifecycleOwner.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\"#\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006¢\u0006\u0012\n\u0004\b\u0002\u0010\u0003\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0004\u0010\u0005¨\u0006\t"}, d2 = {"Landroidx/compose/runtime/g6;", "Landroidx/lifecycle/o0;", "a", "Landroidx/compose/runtime/g6;", "c", "()Landroidx/compose/runtime/g6;", "d", "()V", "LocalLifecycleOwner", "lifecycle-runtime-compose_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "LocalLifecycleOwnerKt")
@SourceDebugExtension({"SMAP\nLocalLifecycleOwner.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalLifecycleOwner.android.kt\nandroidx/lifecycle/compose/LocalLifecycleOwnerKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,66:1\n12574#2,2:67\n*S KotlinDebug\n*F\n+ 1 LocalLifecycleOwner.android.kt\nandroidx/lifecycle/compose/LocalLifecycleOwnerKt\n*L\n49#1:67,2\n*E\n"})
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final g6<o0> f46626a;

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002d, code lost:
    
        r1 = r1.invoke(null, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0033, code lost:
    
        if ((r1 instanceof androidx.compose.runtime.g6) == false) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
    
        r1 = (androidx.compose.runtime.g6) r1;
     */
    static {
        Object objA;
        DefaultConstructorMarker defaultConstructorMarker = null;
        try {
            Result.Companion companion = Result.f107742b;
            ClassLoader classLoader = o0.class.getClassLoader();
            Intrinsics.m(classLoader);
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalLifecycleOwner", null);
            Annotation[] annotations = method.getAnnotations();
            int length = annotations.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                } else if (annotations[i10] instanceof Deprecated) {
                    break;
                } else {
                    i10++;
                }
            }
            objA = null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.f107742b;
            objA = ResultKt.a(th);
        }
        if (Result.i(objA)) {
            objA = null;
        }
        g6<o0> e9Var = (g6) objA;
        if (e9Var == null) {
            e9Var = new e9(new c0(), defaultConstructorMarker);
        }
        f46626a = e9Var;
    }

    public static /* synthetic */ o0 a() {
        b();
        throw null;
    }

    private static final o0 b() {
        throw new IllegalStateException("CompositionLocal LocalLifecycleOwner not present");
    }

    @qd.l
    public static final g6<o0> c() {
        return f46626a;
    }

    public static /* synthetic */ void d() {
    }
}