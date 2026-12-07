package androidx.compose.runtime.composer.linkbuffer;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0003B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017R\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u0017¨\u0006#"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/g0;", "", "", "", "Landroidx/compose/runtime/composer/linkbuffer/r;", "table", "", "group", "Landroidx/compose/runtime/composer/linkbuffer/m;", "sourceInformation", "<init>", "(Landroidx/compose/runtime/composer/linkbuffer/r;ILandroidx/compose/runtime/composer/linkbuffer/m;)V", "iterator", "()Ljava/util/Iterator;", "", "hasNext", "()Z", "next", "()Ljava/lang/Object;", "a", "Landroidx/compose/runtime/composer/linkbuffer/r;", "b", "()Landroidx/compose/runtime/composer/linkbuffer/r;", "I", "base", "c", "start", "d", "end", "Landroidx/compose/runtime/composer/gapbuffer/c;", "e", "Landroidx/compose/runtime/composer/gapbuffer/c;", "filter", "f", "index", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SourceInformationGroupDataIterator\n+ 2 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n+ 5 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,1271:1\n961#2:1272\n1077#2:1273\n961#2:1275\n1080#2:1278\n1082#2:1280\n1077#2:1281\n1#3:1274\n702#4,2:1276\n704#4:1279\n705#4:1282\n35#5,5:1283\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SourceInformationGroupDataIterator\n*L\n953#1:1272\n953#1:1273\n957#1:1275\n957#1:1278\n957#1:1280\n957#1:1281\n957#1:1276,2\n957#1:1279\n957#1:1282\n964#1:1283,5\n*E\n"})
final class g0 implements Iterable<Object>, Iterator<Object>, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final r f30060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f30061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f30062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f30063d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.composer.gapbuffer.c f30064e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f30065f;

    public g0(@qd.l r rVar, int i10, @qd.l m mVar) {
        this.f30060a = rVar;
        int i11 = i10 + 5;
        this.f30061b = rVar.q0().p()[i11] >> 4;
        this.f30062c = mVar.d();
        int iB = mVar.b();
        if (iB <= 0) {
            t tVarQ0 = rVar.q0();
            int i12 = tVarQ0.p()[i11];
            if (i12 == -1) {
                iB = 0;
            } else {
                iB = (i12 & 15) + 1;
                if (iB > 15) {
                    iB = tVarQ0.q().n(i12 >> 4);
                }
            }
        }
        this.f30063d = iB;
        androidx.compose.runtime.composer.gapbuffer.c cVar = new androidx.compose.runtime.composer.gapbuffer.c();
        ArrayList<Object> arrayListA = mVar.a();
        if (arrayListA != null) {
            int size = arrayListA.size();
            for (int i13 = 0; i13 < size; i13++) {
                Object obj = arrayListA.get(i13);
                if (obj instanceof m) {
                    m mVar2 = (m) obj;
                    cVar.g(mVar2.d(), mVar2.b());
                }
            }
        }
        this.f30064e = cVar;
        this.f30065f = cVar.d(this.f30062c);
    }

    @qd.l
    public final r b() {
        return this.f30060a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f30065f < this.f30063d;
    }

    @Override // java.lang.Iterable
    @qd.l
    public Iterator<Object> iterator() {
        return this;
    }

    @Override // java.util.Iterator
    @qd.m
    public Object next() {
        int i10 = this.f30063d;
        int i11 = this.f30065f;
        Object obj = (i11 < 0 || i11 >= i10) ? null : this.f30060a.q0().r()[this.f30061b + this.f30065f];
        this.f30065f = this.f30064e.d(this.f30065f + 1);
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}