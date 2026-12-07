package androidx.compose.material3;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: AppBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e\bg\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eR\u001c\u0010\u0007\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\u0004\"\u0004\b\t\u0010\u0006R\u001c\u0010\r\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\u0004\"\u0004\b\f\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Landroidx/compose/material3/u2;", "", "", "b", "()F", "g", "(F)V", "heightOffsetLimit", "d", "c", "heightOffset", "e", "f", "contentOffset", "a", "collapsedFraction", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@af
public interface u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f27684a = a.f27685a;

    /* JADX INFO: compiled from: AppBar.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\n\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Landroidx/compose/material3/u2$a;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/material3/u2;", "b", "Landroidx/compose/runtime/saveable/d0;", "e", "()Landroidx/compose/runtime/saveable/d0;", "Saver", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f27685a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private static final androidx.compose.runtime.saveable.d0<u2, ?> f27686b = androidx.compose.runtime.saveable.b.b(new s2(), new t2());

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List c(androidx.compose.runtime.saveable.h0 h0Var, u2 u2Var) {
            return CollectionsKt.Q(Float.valueOf(u2Var.b()), Float.valueOf(u2Var.d()), Float.valueOf(u2Var.e()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final u2 d(List list) {
            return p1.V(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue(), ((Number) list.get(2)).floatValue());
        }

        @qd.l
        public final androidx.compose.runtime.saveable.d0<u2, ?> e() {
            return f27686b;
        }
    }

    float a();

    float b();

    void c(float f10);

    float d();

    float e();

    void f(float f10);

    void g(float f10);
}