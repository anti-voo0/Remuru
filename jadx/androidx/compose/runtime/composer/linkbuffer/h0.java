package androidx.compose.runtime.composer.linkbuffer;

import androidx.compose.runtime.o0;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0012\u0010\u001bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001c\u001a\u0004\b\u0019\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017R\u0016\u0010 \u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0017¨\u0006!"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/h0;", "", "Landroidx/compose/runtime/tooling/q;", "Landroidx/compose/runtime/composer/linkbuffer/r;", "table", "", "parent", "Landroidx/compose/runtime/composer/linkbuffer/m;", "group", "Landroidx/compose/runtime/composer/linkbuffer/i0;", "path", "<init>", "(Landroidx/compose/runtime/composer/linkbuffer/r;ILandroidx/compose/runtime/composer/linkbuffer/m;Landroidx/compose/runtime/composer/linkbuffer/i0;)V", "", "hasNext", "()Z", "e", "()Landroidx/compose/runtime/tooling/q;", "a", "Landroidx/compose/runtime/composer/linkbuffer/r;", "d", "()Landroidx/compose/runtime/composer/linkbuffer/r;", "b", "I", "()I", "c", "Landroidx/compose/runtime/composer/linkbuffer/m;", "()Landroidx/compose/runtime/composer/linkbuffer/m;", "Landroidx/compose/runtime/composer/linkbuffer/i0;", "()Landroidx/compose/runtime/composer/linkbuffer/i0;", "version", "f", "index", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SourceInformationGroupIterator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1271:1\n1#2:1272\n*E\n"})
final class h0 implements Iterator<androidx.compose.runtime.tooling.q>, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final r f30067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f30068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final m f30069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final i0 f30070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f30071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f30072f;

    public h0(@qd.l r rVar, int i10, @qd.l m mVar, @qd.l i0 i0Var) {
        this.f30067a = rVar;
        this.f30068b = i10;
        this.f30069c = mVar;
        this.f30070d = i0Var;
        this.f30071e = rVar.z0();
    }

    @qd.l
    public final m a() {
        return this.f30069c;
    }

    public final int b() {
        return this.f30068b;
    }

    @qd.l
    public final i0 c() {
        return this.f30070d;
    }

    @qd.l
    public final r d() {
        return this.f30067a;
    }

    @Override // java.util.Iterator
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public androidx.compose.runtime.tooling.q next() {
        Object obj;
        ArrayList<Object> arrayListA = this.f30069c.a();
        if (arrayListA != null) {
            int i10 = this.f30072f;
            this.f30072f = i10 + 1;
            obj = arrayListA.get(i10);
        } else {
            obj = null;
        }
        if (obj instanceof k) {
            return new a0(this.f30067a, ((k) obj).b(), this.f30071e);
        }
        if (obj instanceof m) {
            return new j0(this.f30067a, this.f30068b, (m) obj, new p(this.f30070d, this.f30072f - 1));
        }
        throw o0.a("Unexpected group information structure");
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        ArrayList<Object> arrayListA = this.f30069c.a();
        return arrayListA != null && this.f30072f < arrayListA.size();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}