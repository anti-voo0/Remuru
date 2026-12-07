package androidx.compose.ui;

import androidx.compose.ui.node.g1;
import androidx.compose.ui.platform.n2;
import java.lang.reflect.Field;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Actual.jvmAndAndroid.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u001f\u0010\u0004\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0004\u0010\u0007\u001a\u0017\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\b\u001a\u001f\u0010\r\u001a\u00020\f*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"", "c", "()J", "", "a", "b", "", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "(Ljava/lang/Object;)Ljava/lang/Object;", "Landroidx/compose/ui/platform/n2;", "Landroidx/compose/ui/node/g1;", "element", "", "d", "(Landroidx/compose/ui/platform/n2;Landroidx/compose/ui/node/g1;)V", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nActual.jvmAndAndroid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Actual.jvmAndAndroid.kt\nandroidx/compose/ui/Actual_jvmAndAndroidKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,54:1\n6482#2:55\n35#3,5:56\n*S KotlinDebug\n*F\n+ 1 Actual.jvmAndAndroid.kt\nandroidx/compose/ui/Actual_jvmAndAndroidKt\n*L\n38#1:55\n39#1:56,5\n*E\n"})
public final class d {

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 Actual.jvmAndAndroid.kt\nandroidx/compose/ui/Actual_jvmAndAndroidKt\n*L\n1#1,102:1\n38#2:103\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return ComparisonsKt.l(((Field) t10).getName(), ((Field) t11).getName());
        }
    }

    public static final boolean a(@qd.l Object obj, @qd.l Object obj2) {
        return obj.getClass() == obj2.getClass();
    }

    @qd.l
    public static final Object b(@qd.l Object obj) {
        return obj.getClass();
    }

    public static final long c() {
        return System.currentTimeMillis();
    }

    public static final void d(@qd.l n2 n2Var, @qd.l g1<?> g1Var) {
        List listEw = ArraysKt.ew(g1Var.getClass().getDeclaredFields(), new a());
        int size = listEw.size();
        for (int i10 = 0; i10 < size; i10++) {
            Field field = (Field) listEw.get(i10);
            if (!field.getDeclaringClass().isAssignableFrom(g1.class)) {
                try {
                    field.setAccessible(true);
                    n2Var.b().c(field.getName(), field.get(g1Var));
                } catch (IllegalAccessException | SecurityException unused) {
                }
            }
        }
    }
}