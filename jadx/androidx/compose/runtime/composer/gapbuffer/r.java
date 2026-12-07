package androidx.compose.runtime.composer.gapbuffer;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0003B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017R\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u0017¨\u0006#"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/r;", "", "", "", "Landroidx/compose/runtime/composer/gapbuffer/n;", "table", "", "group", "Landroidx/compose/runtime/composer/gapbuffer/g;", "sourceInformation", "<init>", "(Landroidx/compose/runtime/composer/gapbuffer/n;ILandroidx/compose/runtime/composer/gapbuffer/g;)V", "iterator", "()Ljava/util/Iterator;", "", "hasNext", "()Z", "next", "()Ljava/lang/Object;", "a", "Landroidx/compose/runtime/composer/gapbuffer/n;", "b", "()Landroidx/compose/runtime/composer/gapbuffer/n;", "I", "base", "c", "start", "d", "end", "Landroidx/compose/runtime/composer/gapbuffer/c;", "e", "Landroidx/compose/runtime/composer/gapbuffer/c;", "filter", "f", "index", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SourceInformationGroupDataIterator\n+ 2 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTableKt\n+ 3 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,4244:1\n4055#2:4245\n4055#2:4246\n35#3,5:4247\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SourceInformationGroupDataIterator\n*L\n3686#1:4245\n3692#1:4246\n3699#1:4247,5\n*E\n"})
final class r implements Iterable<Object>, Iterator<Object>, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final n f29854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f29855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f29856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f29857d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final c f29858e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f29859f;

    public r(@qd.l n nVar, int i10, @qd.l g gVar) {
        this.f29854a = nVar;
        int i11 = nVar.s0()[(i10 * 5) + 4];
        this.f29855b = i11;
        this.f29856c = gVar.d();
        int iB = gVar.b();
        if (iB <= 0) {
            int i12 = i10 + 1;
            iB = (i12 < nVar.u0() ? nVar.s0()[(i12 * 5) + 4] : nVar.q()) - i11;
        }
        this.f29857d = iB;
        c cVar = new c();
        ArrayList arrayListA = gVar.a();
        if (arrayListA != null) {
            int size = arrayListA.size();
            for (int i13 = 0; i13 < size; i13++) {
                Object obj = arrayListA.get(i13);
                if (obj instanceof g) {
                    g gVar2 = (g) obj;
                    cVar.g(gVar2.d(), gVar2.b());
                }
            }
        }
        this.f29858e = cVar;
        this.f29859f = cVar.d(this.f29856c);
    }

    @qd.l
    public final n b() {
        return this.f29854a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f29859f < this.f29857d;
    }

    @Override // java.lang.Iterable
    @qd.l
    public Iterator<Object> iterator() {
        return this;
    }

    @Override // java.util.Iterator
    @qd.m
    public Object next() {
        int i10 = this.f29857d;
        int i11 = this.f29859f;
        Object obj = (i11 < 0 || i11 >= i10) ? null : this.f29854a.v0()[this.f29855b + this.f29859f];
        this.f29859f = this.f29858e.d(this.f29859f + 1);
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}