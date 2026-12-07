package androidx.compose.foundation.lazy;

import kotlin.Metadata;

/* JADX INFO: compiled from: LazyListPrefetchStrategy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\u0007\u0010\n¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/lazy/u0;", "Landroidx/compose/foundation/lazy/t0;", "", "index", "mainAxisSize", "<init>", "(II)V", "a", "I", "getIndex", "()I", "b", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class u0 implements t0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f12193c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f12194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f12195b;

    public u0(int i10, int i11) {
        this.f12194a = i10;
        this.f12195b = i11;
    }

    @Override // androidx.compose.foundation.lazy.t0
    public int a() {
        return this.f12195b;
    }

    @Override // androidx.compose.foundation.lazy.t0
    public int getIndex() {
        return this.f12194a;
    }
}