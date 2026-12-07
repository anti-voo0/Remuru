package androidx.compose.runtime.composer.linkbuffer;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0019\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018R\"\u0010\u001e\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/d;", "", "", "", "Landroidx/compose/runtime/composer/linkbuffer/r;", "table", "", "group", "<init>", "(Landroidx/compose/runtime/composer/linkbuffer/r;I)V", "iterator", "()Ljava/util/Iterator;", "", "hasNext", "()Z", "next", "()Ljava/lang/Object;", "a", "Landroidx/compose/runtime/composer/linkbuffer/r;", "i", "()Landroidx/compose/runtime/composer/linkbuffer/r;", "b", "I", "c", "()I", "end", "d", "e", "j", "(I)V", "index", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/DataIterator\n+ 2 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n+ 3 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n*L\n1#1,1271:1\n702#2,2:1272\n704#2:1275\n705#2:1278\n1080#3:1274\n1082#3:1276\n1077#3:1277\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/DataIterator\n*L\n938#1:1272,2\n938#1:1275\n938#1:1278\n938#1:1274\n938#1:1276\n938#1:1277\n*E\n"})
final class d implements Iterable<Object>, Iterator<Object>, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final r f30019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f30020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f30021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f30022d;

    public d(@qd.l r rVar, int i10) {
        int iN;
        this.f30019a = rVar;
        this.f30020b = i10;
        t tVarQ0 = rVar.q0();
        int iI0 = rVar.I0(i10);
        if (iI0 == -1) {
            iN = 0;
        } else {
            int i11 = (iI0 & 15) + 1;
            iN = i11 > 15 ? tVarQ0.q().n(iI0 >> 4) : i11;
        }
        this.f30021c = iN;
        this.f30022d = f.i(rVar.B0(i10));
    }

    public final int b() {
        return this.f30021c;
    }

    public final int c() {
        return this.f30020b;
    }

    public final int e() {
        return this.f30022d;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f30022d < this.f30021c;
    }

    @qd.l
    public final r i() {
        return this.f30019a;
    }

    @Override // java.lang.Iterable
    @qd.l
    public Iterator<Object> iterator() {
        return this;
    }

    public final void j(int i10) {
        this.f30022d = i10;
    }

    @Override // java.util.Iterator
    @qd.m
    public Object next() {
        r rVar = this.f30019a;
        int i10 = this.f30020b;
        int i11 = this.f30022d;
        this.f30022d = i11 + 1;
        return rVar.G0(i10, i11);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}