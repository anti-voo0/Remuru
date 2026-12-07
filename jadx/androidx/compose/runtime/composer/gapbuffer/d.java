package androidx.compose.runtime.composer.gapbuffer;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0019\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018R\"\u0010\u001f\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/d;", "", "", "", "Landroidx/compose/runtime/composer/gapbuffer/n;", "table", "", "group", "<init>", "(Landroidx/compose/runtime/composer/gapbuffer/n;I)V", "iterator", "()Ljava/util/Iterator;", "", "hasNext", "()Z", "next", "()Ljava/lang/Object;", "a", "Landroidx/compose/runtime/composer/gapbuffer/n;", "i", "()Landroidx/compose/runtime/composer/gapbuffer/n;", "b", "I", "e", "()I", "start", "c", "end", "d", "j", "(I)V", "index", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/DataIterator\n+ 2 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTableKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,4244:1\n4055#2:4245\n4055#2:4246\n1#3:4247\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/DataIterator\n*L\n3668#1:4245\n3670#1:4246\n*E\n"})
final class d implements Iterable<Object>, Iterator<Object>, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final n f29738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f29739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f29740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f29741d;

    public d(@qd.l n nVar, int i10) {
        this.f29738a = nVar;
        int i11 = nVar.s0()[(i10 * 5) + 4];
        this.f29739b = i11;
        int i12 = i10 + 1;
        this.f29740c = i12 < nVar.u0() ? nVar.s0()[(i12 * 5) + 4] : nVar.q();
        this.f29741d = i11;
    }

    public final int b() {
        return this.f29740c;
    }

    public final int c() {
        return this.f29741d;
    }

    public final int e() {
        return this.f29739b;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f29741d < this.f29740c;
    }

    @qd.l
    public final n i() {
        return this.f29738a;
    }

    @Override // java.lang.Iterable
    @qd.l
    public Iterator<Object> iterator() {
        return this;
    }

    public final void j(int i10) {
        this.f29741d = i10;
    }

    @Override // java.util.Iterator
    @qd.m
    public Object next() {
        int i10 = this.f29741d;
        Object obj = (i10 < 0 || i10 >= this.f29738a.v0().length) ? null : this.f29738a.v0()[this.f29741d];
        this.f29741d++;
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}