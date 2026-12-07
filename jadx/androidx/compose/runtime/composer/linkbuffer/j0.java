package androidx.compose.runtime.composer.linkbuffer;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\u000e\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00010\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\rH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010*\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R \u0010/\u001a\b\u0012\u0004\u0012\u00020\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0016\u00102\u001a\u0004\u0018\u0001008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u00101R\u0016\u00104\u001a\u0004\u0018\u00010\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u0010)R\u001c\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u0010.R\u0014\u00107\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010)R\u0014\u00108\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00109¨\u0006:"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/j0;", "Landroidx/compose/runtime/tooling/q;", "", "Landroidx/compose/runtime/composer/linkbuffer/r;", "table", "", "parent", "Landroidx/compose/runtime/composer/linkbuffer/m;", "sourceInformation", "Landroidx/compose/runtime/composer/linkbuffer/i0;", "identityPath", "<init>", "(Landroidx/compose/runtime/composer/linkbuffer/r;ILandroidx/compose/runtime/composer/linkbuffer/m;Landroidx/compose/runtime/composer/linkbuffer/i0;)V", "", "iterator", "()Ljava/util/Iterator;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "Landroidx/compose/runtime/composer/linkbuffer/r;", "x", "()Landroidx/compose/runtime/composer/linkbuffer/r;", "b", "I", "t", "c", "Landroidx/compose/runtime/composer/linkbuffer/m;", "w", "()Landroidx/compose/runtime/composer/linkbuffer/m;", "d", "Landroidx/compose/runtime/composer/linkbuffer/i0;", "s", "()Landroidx/compose/runtime/composer/linkbuffer/i0;", "e", "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", "key", "f", "Ljava/lang/Iterable;", "n", "()Ljava/lang/Iterable;", "compositionGroups", "", "()Ljava/lang/String;", "sourceInfo", "z", "node", "getData", "data", "identity", "isEmpty", "()Z", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class j0 implements androidx.compose.runtime.tooling.q, Iterable<androidx.compose.runtime.tooling.q>, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final r f30082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f30083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final m f30084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final i0 f30085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Object f30086e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final Iterable<androidx.compose.runtime.tooling.q> f30087f = this;

    public j0(@qd.l r rVar, int i10, @qd.l m mVar, @qd.l i0 i0Var) {
        this.f30082a = rVar;
        this.f30083b = i10;
        this.f30084c = mVar;
        this.f30085d = i0Var;
        this.f30086e = Integer.valueOf(mVar.getKey());
    }

    @Override // androidx.compose.runtime.tooling.q
    @qd.l
    public Object b() {
        return this.f30085d.a(this.f30082a.q0());
    }

    @Override // androidx.compose.runtime.tooling.q
    @qd.m
    public String c() {
        return this.f30084c.e();
    }

    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return j0Var.f30083b == this.f30083b && Intrinsics.g(j0Var.f30082a, this.f30082a) && Intrinsics.g(j0Var.f30085d, this.f30085d);
    }

    @Override // androidx.compose.runtime.tooling.q
    @qd.l
    public Iterable<Object> getData() {
        return new g0(this.f30082a, this.f30083b, this.f30084c);
    }

    @Override // androidx.compose.runtime.tooling.q
    @qd.l
    public Object getKey() {
        return this.f30086e;
    }

    public int hashCode() {
        return this.f30085d.hashCode() + ((this.f30082a.hashCode() + (this.f30083b * 31)) * 31);
    }

    @Override // androidx.compose.runtime.tooling.j
    public boolean isEmpty() {
        ArrayList<Object> arrayListA = this.f30084c.a();
        boolean z10 = false;
        if (arrayListA != null && !arrayListA.isEmpty()) {
            z10 = true;
        }
        return !z10;
    }

    @Override // java.lang.Iterable
    @qd.l
    public Iterator<androidx.compose.runtime.tooling.q> iterator() {
        return new h0(this.f30082a, this.f30083b, this.f30084c, this.f30085d);
    }

    @Override // androidx.compose.runtime.tooling.j
    @qd.l
    public Iterable<androidx.compose.runtime.tooling.q> n() {
        return this.f30087f;
    }

    @qd.l
    public final i0 s() {
        return this.f30085d;
    }

    public final int t() {
        return this.f30083b;
    }

    @qd.l
    public final m w() {
        return this.f30084c;
    }

    @qd.l
    public final r x() {
        return this.f30082a;
    }

    @Override // androidx.compose.runtime.tooling.q
    @qd.m
    public Object z() {
        return null;
    }
}