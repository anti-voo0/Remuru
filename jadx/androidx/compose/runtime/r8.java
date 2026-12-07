package androidx.compose.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: SnapshotMutationPolicy.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u001f\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00028\u0000H&¢\u0006\u0004\b\u0004\u0010\u0006J)\u0010\n\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/r8;", "T", "", "a", "b", "", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "previous", "current", "applied", "c", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface r8<T> {

    /* JADX INFO: compiled from: SnapshotMutationPolicy.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @qd.m
        @Deprecated
        public static <T> T a(@qd.l r8<T> r8Var, T t10, T t11, T t12) {
            r8Var.getClass();
            return null;
        }
    }

    static /* synthetic */ Object a(r8 r8Var, Object obj, Object obj2, Object obj3) {
        r8Var.getClass();
        return null;
    }

    boolean b(T t10, T t11);

    @qd.m
    default T c(T t10, T t11, T t12) {
        return null;
    }
}