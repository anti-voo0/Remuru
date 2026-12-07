package q3;

import androidx.compose.runtime.e9;
import androidx.compose.runtime.g6;
import androidx.savedstate.m;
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
import qd.l;

/* JADX INFO: compiled from: LocalSavedStateRegistryOwner.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\"\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Landroidx/compose/runtime/g6;", "Landroidx/savedstate/m;", "a", "Landroidx/compose/runtime/g6;", "c", "()Landroidx/compose/runtime/g6;", "LocalSavedStateRegistryOwner", "savedstate-compose"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "LocalSavedStateRegistryOwnerKt")
@SourceDebugExtension({"SMAP\nLocalSavedStateRegistryOwner.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalSavedStateRegistryOwner.android.kt\nandroidx/savedstate/compose/LocalSavedStateRegistryOwnerKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,68:1\n12574#2,2:69\n*S KotlinDebug\n*F\n+ 1 LocalSavedStateRegistryOwner.android.kt\nandroidx/savedstate/compose/LocalSavedStateRegistryOwnerKt\n*L\n51#1:69,2\n*E\n"})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private static final g6<m> f118218a;

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0032, code lost:
    
        r1 = r1.invoke(null, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0038, code lost:
    
        if ((r1 instanceof androidx.compose.runtime.g6) == false) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003a, code lost:
    
        r1 = (androidx.compose.runtime.g6) r1;
     */
    static {
        Object objA;
        DefaultConstructorMarker defaultConstructorMarker = null;
        try {
            Result.Companion companion = Result.f107742b;
            ClassLoader classLoader = m.class.getClassLoader();
            Intrinsics.m(classLoader);
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalSavedStateRegistryOwner", null);
            Annotation[] annotations = method.getAnnotations();
            Intrinsics.o(annotations, "getAnnotations(...)");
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
        g6<m> e9Var = (g6) objA;
        if (e9Var == null) {
            e9Var = new e9(new a(), defaultConstructorMarker);
        }
        f118218a = e9Var;
    }

    public static /* synthetic */ m a() {
        b();
        throw null;
    }

    private static final m b() {
        throw new IllegalStateException("CompositionLocal LocalSavedStateRegistryOwner not present");
    }

    @l
    public static final g6<m> c() {
        return f118218a;
    }
}