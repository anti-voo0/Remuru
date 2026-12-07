package androidx.compose.foundation.lazy.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyLayoutPrefetchState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u00050\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\tR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/compose/foundation/lazy/layout/e3;", "", "<init>", "()V", "contentType", "Landroidx/compose/foundation/lazy/layout/c;", "a", "(Ljava/lang/Object;)Landroidx/compose/foundation/lazy/layout/c;", "Landroidx/collection/r2;", "Landroidx/collection/r2;", "averagesByContentType", "b", "Ljava/lang/Object;", "lastUsedContentType", "c", "Landroidx/compose/foundation/lazy/layout/c;", "lastUsedAverage", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLazyLayoutPrefetchState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutPrefetchState.kt\nandroidx/compose/foundation/lazy/layout/PrefetchMetrics\n+ 2 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,973:1\n683#2:974\n1#3:975\n*S KotlinDebug\n*F\n+ 1 LazyLayoutPrefetchState.kt\nandroidx/compose/foundation/lazy/layout/PrefetchMetrics\n*L\n356#1:974\n356#1:975\n*E\n"})
public final class e3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f11413d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.collection.r2<Object, c> f11414a = androidx.collection.i3.u();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private Object f11415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private c f11416c;

    @qd.l
    public final c a(@qd.m Object obj) {
        c cVar = this.f11416c;
        if (this.f11415b == obj && cVar != null) {
            return cVar;
        }
        androidx.collection.r2<Object, c> r2Var = this.f11414a;
        Object objP = r2Var.p(obj);
        if (objP == null) {
            objP = new c();
            r2Var.q0(obj, objP);
        }
        c cVar2 = (c) objP;
        this.f11415b = obj;
        this.f11416c = cVar2;
        return cVar2;
    }
}