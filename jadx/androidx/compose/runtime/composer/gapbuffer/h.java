package androidx.compose.runtime.composer.gapbuffer;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0016¨\u0006\u001a"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/h;", "", "Landroidx/compose/runtime/tooling/q;", "Landroidx/compose/runtime/composer/gapbuffer/n;", "table", "", "start", "end", "<init>", "(Landroidx/compose/runtime/composer/gapbuffer/n;II)V", "", "d", "()V", "", "hasNext", "()Z", "c", "()Landroidx/compose/runtime/tooling/q;", "a", "Landroidx/compose/runtime/composer/gapbuffer/n;", "b", "()Landroidx/compose/runtime/composer/gapbuffer/n;", "I", "()I", "index", "version", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class h implements Iterator<androidx.compose.runtime.tooling.q>, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final n f29751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f29752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f29753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f29754d;

    public h(@qd.l n nVar, int i10, int i11) {
        this.f29751a = nVar;
        this.f29752b = i11;
        this.f29753c = i10;
        this.f29754d = nVar.x0();
        if (nVar.y0()) {
            p.o0();
        }
    }

    private final void d() {
        if (this.f29751a.x0() != this.f29754d) {
            p.o0();
        }
    }

    public final int a() {
        return this.f29752b;
    }

    @qd.l
    public final n b() {
        return this.f29751a;
    }

    @Override // java.util.Iterator
    @qd.l
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public androidx.compose.runtime.tooling.q next() {
        d();
        int i10 = this.f29753c;
        this.f29753c = p.Q(this.f29751a.s0(), i10) + i10;
        return new o(this.f29751a, i10, this.f29754d);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f29753c < this.f29752b;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}