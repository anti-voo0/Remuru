package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Recomposer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b2\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\u0003J\u001f\u0010\r\u001a\u0004\u0018\u00010\u00062\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u0010\u001a\u00020\u000f2\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004H\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R(\u0010\u0019\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004\u0012\u0004\u0012\u00020\u00060\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R(\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00040\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018¨\u0006\u001b"}, d2 = {"Landroidx/compose/runtime/g5;", "", "<init>", "()V", "Landroidx/compose/runtime/c4;", "content", "Landroidx/compose/runtime/h5;", "nestedContent", "", "b", "(Landroidx/compose/runtime/c4;Landroidx/compose/runtime/h5;)V", "c", "key", "e", "(Landroidx/compose/runtime/c4;)Landroidx/compose/runtime/h5;", "", "d", "(Landroidx/compose/runtime/c4;)Z", "Landroidx/compose/runtime/v4;", "reference", "f", "(Landroidx/compose/runtime/v4;)V", "Landroidx/compose/runtime/collection/c;", "a", "Landroidx/collection/r2;", "contentMap", "containerMap", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecomposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/NestedContentMap\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 MultiValueMap.kt\nandroidx/compose/runtime/collection/MultiValueMap\n+ 4 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,1853:1\n1#2:1854\n118#3,4:1855\n123#3,4:1865\n287#4,6:1859\n*S KotlinDebug\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/NestedContentMap\n*L\n1842#1:1855,4\n1842#1:1865,4\n1842#1:1859,6\n*E\n"})
final class g5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.collection.r2<Object, Object> f30436a = androidx.compose.runtime.collection.c.e(null, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.collection.r2<Object, Object> f30437b = androidx.compose.runtime.collection.c.e(null, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(v4 v4Var, h5 h5Var) {
        return Intrinsics.g(h5Var.a(), v4Var);
    }

    public final void b(@qd.l c4<Object> c4Var, @qd.l h5 h5Var) {
        androidx.compose.runtime.collection.c.a(this.f30436a, c4Var, h5Var);
        androidx.compose.runtime.collection.c.a(this.f30437b, h5Var.a(), c4Var);
    }

    public final void c() {
        this.f30436a.K();
        this.f30437b.K();
    }

    public final boolean d(@qd.l c4<Object> c4Var) {
        return this.f30436a.f(c4Var);
    }

    @qd.m
    public final h5 e(@qd.l c4<Object> c4Var) {
        h5 h5Var = (h5) androidx.compose.runtime.collection.c.p(this.f30436a, c4Var);
        if (this.f30436a.x()) {
            this.f30437b.K();
        }
        return h5Var;
    }

    public final void f(@qd.l final v4 v4Var) {
        Object objP = this.f30437b.p(v4Var);
        if (objP != null) {
            if (!(objP instanceof androidx.collection.n2)) {
                androidx.compose.runtime.collection.c.q(this.f30436a, (c4) objP, new Function1() { // from class: androidx.compose.runtime.f5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(g5.g(v4Var, (h5) obj));
                    }
                });
                return;
            }
            androidx.collection.z2 z2Var = (androidx.collection.z2) objP;
            Object[] objArr = z2Var.f6297a;
            int i10 = z2Var.f6298b;
            for (int i11 = 0; i11 < i10; i11++) {
                Object obj = objArr[i11];
                Intrinsics.n(obj, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
                androidx.compose.runtime.collection.c.q(this.f30436a, (c4) obj, new Function1() { // from class: androidx.compose.runtime.f5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Boolean.valueOf(g5.g(v4Var, (h5) obj2));
                    }
                });
            }
        }
    }
}