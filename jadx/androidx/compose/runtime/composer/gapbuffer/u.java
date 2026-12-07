package androidx.compose.runtime.composer.gapbuffer;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\u000e\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00010\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\rH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010*\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R \u0010/\u001a\b\u0012\u0004\u0012\u00020\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0016\u00102\u001a\u0004\u0018\u0001008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u00101R\u0016\u00104\u001a\u0004\u0018\u00010\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u0010)R\u001c\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u0010.R\u0014\u00107\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010)R\u0014\u00108\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00109¨\u0006:"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/u;", "Landroidx/compose/runtime/tooling/q;", "", "Landroidx/compose/runtime/composer/gapbuffer/n;", "table", "", "parent", "Landroidx/compose/runtime/composer/gapbuffer/g;", "sourceInformation", "Landroidx/compose/runtime/composer/gapbuffer/t;", "identityPath", "<init>", "(Landroidx/compose/runtime/composer/gapbuffer/n;ILandroidx/compose/runtime/composer/gapbuffer/g;Landroidx/compose/runtime/composer/gapbuffer/t;)V", "", "iterator", "()Ljava/util/Iterator;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "Landroidx/compose/runtime/composer/gapbuffer/n;", "x", "()Landroidx/compose/runtime/composer/gapbuffer/n;", "b", "I", "t", "c", "Landroidx/compose/runtime/composer/gapbuffer/g;", "w", "()Landroidx/compose/runtime/composer/gapbuffer/g;", "d", "Landroidx/compose/runtime/composer/gapbuffer/t;", "s", "()Landroidx/compose/runtime/composer/gapbuffer/t;", "e", "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", "key", "f", "Ljava/lang/Iterable;", "n", "()Ljava/lang/Iterable;", "compositionGroups", "", "()Ljava/lang/String;", "sourceInfo", "z", "node", "getData", "data", "identity", "isEmpty", "()Z", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class u implements androidx.compose.runtime.tooling.q, Iterable<androidx.compose.runtime.tooling.q>, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final n f29866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f29867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final g f29868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final t f29869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Object f29870e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final Iterable<androidx.compose.runtime.tooling.q> f29871f = this;

    public u(@qd.l n nVar, int i10, @qd.l g gVar, @qd.l t tVar) {
        this.f29866a = nVar;
        this.f29867b = i10;
        this.f29868c = gVar;
        this.f29869d = tVar;
        this.f29870e = Integer.valueOf(gVar.getKey());
    }

    @Override // androidx.compose.runtime.tooling.q
    @qd.l
    public Object b() {
        return this.f29869d.a(this.f29866a);
    }

    @Override // androidx.compose.runtime.tooling.q
    @qd.m
    public String c() {
        return this.f29868c.e();
    }

    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return uVar.f29867b == this.f29867b && Intrinsics.g(uVar.f29866a, this.f29866a) && Intrinsics.g(uVar.f29869d, this.f29869d);
    }

    @Override // androidx.compose.runtime.tooling.q
    @qd.l
    public Iterable<Object> getData() {
        return new r(this.f29866a, this.f29867b, this.f29868c);
    }

    @Override // androidx.compose.runtime.tooling.q
    @qd.l
    public Object getKey() {
        return this.f29870e;
    }

    public int hashCode() {
        return this.f29869d.hashCode() + ((this.f29866a.hashCode() + (this.f29867b * 31)) * 31);
    }

    @Override // androidx.compose.runtime.tooling.j
    public boolean isEmpty() {
        ArrayList arrayListA = this.f29868c.a();
        boolean z10 = false;
        if (arrayListA != null && !arrayListA.isEmpty()) {
            z10 = true;
        }
        return !z10;
    }

    @Override // java.lang.Iterable
    @qd.l
    public Iterator<androidx.compose.runtime.tooling.q> iterator() {
        return new s(this.f29866a, this.f29867b, this.f29868c, this.f29869d);
    }

    @Override // androidx.compose.runtime.tooling.j
    @qd.l
    public Iterable<androidx.compose.runtime.tooling.q> n() {
        return this.f29871f;
    }

    @qd.l
    public final t s() {
        return this.f29869d;
    }

    public final int t() {
        return this.f29867b;
    }

    @qd.l
    public final g w() {
        return this.f29868c;
    }

    @qd.l
    public final n x() {
        return this.f29866a;
    }

    @Override // androidx.compose.runtime.tooling.q
    @qd.m
    public Object z() {
        return null;
    }
}