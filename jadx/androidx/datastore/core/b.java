package androidx.datastore.core;

import kotlin.Metadata;

/* JADX INFO: compiled from: SingleProcessDataStore.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\t\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/datastore/core/b;", "T", "Landroidx/datastore/core/m;", "value", "", "hashCode", "<init>", "(Ljava/lang/Object;I)V", "", "a", "()V", "Ljava/lang/Object;", "c", "()Ljava/lang/Object;", "b", "I", "()I", "datastore-core"}, k = 1, mv = {1, 5, 1}, xi = 48)
final class b<T> extends m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f44565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f44566b;

    public b(T t10, int i10) {
        super(null);
        this.f44565a = t10;
        this.f44566b = i10;
    }

    public final void a() {
        T t10 = this.f44565a;
        if (!((t10 != null ? t10.hashCode() : 0) == this.f44566b)) {
            throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
        }
    }

    public final int b() {
        return this.f44566b;
    }

    public final T c() {
        return this.f44565a;
    }
}