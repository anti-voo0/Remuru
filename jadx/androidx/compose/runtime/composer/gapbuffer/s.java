package androidx.compose.runtime.composer.gapbuffer;

import androidx.compose.runtime.o0;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0012\u0010\u001bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001c\u001a\u0004\b\u0019\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017R\u0016\u0010 \u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0017¨\u0006!"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/s;", "", "Landroidx/compose/runtime/tooling/q;", "Landroidx/compose/runtime/composer/gapbuffer/n;", "table", "", "parent", "Landroidx/compose/runtime/composer/gapbuffer/g;", "group", "Landroidx/compose/runtime/composer/gapbuffer/t;", "path", "<init>", "(Landroidx/compose/runtime/composer/gapbuffer/n;ILandroidx/compose/runtime/composer/gapbuffer/g;Landroidx/compose/runtime/composer/gapbuffer/t;)V", "", "hasNext", "()Z", "e", "()Landroidx/compose/runtime/tooling/q;", "a", "Landroidx/compose/runtime/composer/gapbuffer/n;", "d", "()Landroidx/compose/runtime/composer/gapbuffer/n;", "b", "I", "()I", "c", "Landroidx/compose/runtime/composer/gapbuffer/g;", "()Landroidx/compose/runtime/composer/gapbuffer/g;", "Landroidx/compose/runtime/composer/gapbuffer/t;", "()Landroidx/compose/runtime/composer/gapbuffer/t;", "version", "f", "index", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SourceInformationGroupIterator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,4244:1\n1#2:4245\n*E\n"})
final class s implements Iterator<androidx.compose.runtime.tooling.q>, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final n f29860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f29861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final g f29862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final t f29863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f29864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f29865f;

    public s(@qd.l n nVar, int i10, @qd.l g gVar, @qd.l t tVar) {
        this.f29860a = nVar;
        this.f29861b = i10;
        this.f29862c = gVar;
        this.f29863d = tVar;
        this.f29864e = nVar.x0();
    }

    @qd.l
    public final g a() {
        return this.f29862c;
    }

    public final int b() {
        return this.f29861b;
    }

    @qd.l
    public final t c() {
        return this.f29863d;
    }

    @qd.l
    public final n d() {
        return this.f29860a;
    }

    @Override // java.util.Iterator
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public androidx.compose.runtime.tooling.q next() {
        Object obj;
        ArrayList arrayListA = this.f29862c.a();
        if (arrayListA != null) {
            int i10 = this.f29865f;
            this.f29865f = i10 + 1;
            obj = arrayListA.get(i10);
        } else {
            obj = null;
        }
        if (obj instanceof e) {
            return new o(this.f29860a, ((e) obj).b(), this.f29864e);
        }
        if (obj instanceof g) {
            return new u(this.f29860a, this.f29861b, (g) obj, new k(this.f29863d, this.f29865f - 1));
        }
        throw o0.a("Unexpected group information structure");
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        ArrayList arrayListA = this.f29862c.a();
        return arrayListA != null && this.f29865f < arrayListA.size();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}