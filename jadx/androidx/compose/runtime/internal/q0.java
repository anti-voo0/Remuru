package androidx.compose.runtime.internal;

import androidx.compose.runtime.c3;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.y8;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LiveLiteral.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a+\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\b\u0010\t\u001a!\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u000b\u0010\f\"@\u0010\u0011\u001a.\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000e0\rj\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000e`\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0010\"*\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00128\u0006@BX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u0012\u0004\b\u0016\u0010\u0002\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0018"}, d2 = {"", "a", "()V", "T", "", "key", "value", "Landroidx/compose/runtime/d9;", "d", "(Ljava/lang/String;Ljava/lang/Object;)Landroidx/compose/runtime/d9;", "", "e", "(Ljava/lang/String;Ljava/lang/Object;)V", "Ljava/util/HashMap;", "Landroidx/compose/runtime/e5;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "liveLiteralCache", "", "b", "Z", "()Z", "c", "isLiveLiteralsEnabled", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLiveLiteral.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LiveLiteral.kt\nandroidx/compose/runtime/internal/LiveLiteralKt\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,92:1\n384#2,7:93\n384#2,7:100\n*S KotlinDebug\n*F\n+ 1 LiveLiteral.kt\nandroidx/compose/runtime/internal/LiveLiteralKt\n*L\n76#1:93,7\n84#1:100,7\n*E\n"})
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final HashMap<String, e5<Object>> f30666a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f30667b;

    @c3
    public static final void a() {
        f30667b = true;
    }

    public static final boolean b() {
        return f30667b;
    }

    @c3
    @androidx.compose.runtime.b0
    public static /* synthetic */ void c() {
    }

    @c3
    @qd.l
    @androidx.compose.runtime.b0
    public static final <T> d9<T> d(@qd.l String str, T t10) {
        HashMap<String, e5<Object>> map = f30666a;
        e5<Object> e5VarG = map.get(str);
        if (e5VarG == null) {
            e5VarG = y8.g(t10, null, 2, null);
            map.put(str, e5VarG);
        }
        return e5VarG;
    }

    @c3
    public static final void e(@qd.l String str, @qd.m Object obj) {
        boolean z10;
        HashMap<String, e5<Object>> map = f30666a;
        e5<Object> e5VarG = map.get(str);
        if (e5VarG == null) {
            e5VarG = y8.g(obj, null, 2, null);
            map.put(str, e5VarG);
            z10 = false;
        } else {
            z10 = true;
        }
        e5<Object> e5Var = e5VarG;
        if (z10) {
            e5Var.setValue(obj);
        }
    }
}