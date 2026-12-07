package androidx.compose.runtime.composer.linkbuffer;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001a\u0010\u0016\u001a\u00060\u0005j\u0002`\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015¨\u0006\u0018"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/i;", "", "Landroidx/compose/runtime/tooling/q;", "Landroidx/compose/runtime/composer/linkbuffer/r;", "table", "", "Landroidx/compose/runtime/composer/linkbuffer/GroupAddress;", "address", "<init>", "(Landroidx/compose/runtime/composer/linkbuffer/r;I)V", "", "c", "()V", "", "hasNext", "()Z", "b", "()Landroidx/compose/runtime/tooling/q;", "a", "Landroidx/compose/runtime/composer/linkbuffer/r;", "()Landroidx/compose/runtime/composer/linkbuffer/r;", "I", "nextGroup", "version", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class i implements Iterator<androidx.compose.runtime.tooling.q>, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final r f30073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f30074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f30075c;

    public i(@qd.l r rVar, int i10) {
        this.f30073a = rVar;
        this.f30074b = i10;
        this.f30075c = rVar.z0();
        if (rVar.s0()) {
            d0.t();
        }
    }

    private final void c() {
        if (this.f30073a.z0() != this.f30075c) {
            d0.t();
        }
    }

    @qd.l
    public final r a() {
        return this.f30073a;
    }

    @Override // java.util.Iterator
    @qd.l
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.compose.runtime.tooling.q next() {
        c();
        int i10 = this.f30074b;
        this.f30074b = this.f30073a.O0(i10);
        return new a0(this.f30073a, i10, this.f30075c);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f30074b != -1;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}