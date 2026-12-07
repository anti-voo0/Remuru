package androidx.compose.material3;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AppBarDsl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R+\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\nR+\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u000f"}, d2 = {"Landroidx/compose/material3/u1;", "Landroidx/compose/material3/r1;", "<init>", "()V", "", "<set-?>", "a", "Landroidx/compose/runtime/c5;", "()I", "c", "(I)V", "totalItemCount", "b", "d", "visibleItemCount", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppBarDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBarDsl.kt\nandroidx/compose/material3/AppBarOverflowStateImpl\n+ 2 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n*L\n1#1,403:1\n78#2:404\n111#2,2:405\n78#2:407\n111#2,2:408\n*S KotlinDebug\n*F\n+ 1 AppBarDsl.kt\nandroidx/compose/material3/AppBarOverflowStateImpl\n*L\n270#1:404\n270#1:405,2\n271#1:407\n271#1:408,2\n*E\n"})
final class u1 implements r1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final a f27679c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.saveable.d0<u1, ?> f27680d = androidx.compose.runtime.saveable.g0.e(new s1(), new t1());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.c5 f27681a = androidx.compose.runtime.b8.b(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.c5 f27682b = androidx.compose.runtime.b8.b(0);

    /* JADX INFO: compiled from: AppBarDsl.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/material3/u1$a;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/material3/u1;", "Saver", "Landroidx/compose/runtime/saveable/d0;", "a", "()Landroidx/compose/runtime/saveable/d0;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final androidx.compose.runtime.saveable.d0<u1, ?> a() {
            return u1.f27680d;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List g(androidx.compose.runtime.saveable.h0 h0Var, u1 u1Var) {
        return CollectionsKt.Q(Integer.valueOf(u1Var.f27681a.h()), Integer.valueOf(u1Var.f27682b.h()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1 h(List list) {
        u1 u1Var = new u1();
        u1Var.c(((Number) list.get(0)).intValue());
        u1Var.b(((Number) list.get(1)).intValue());
        return u1Var;
    }

    @Override // androidx.compose.material3.r1
    public int a() {
        return this.f27681a.h();
    }

    @Override // androidx.compose.material3.r1
    public void b(int i10) {
        this.f27682b.o(i10);
    }

    @Override // androidx.compose.material3.r1
    public void c(int i10) {
        this.f27681a.o(i10);
    }

    @Override // androidx.compose.material3.r1
    public int d() {
        return this.f27682b.h();
    }
}