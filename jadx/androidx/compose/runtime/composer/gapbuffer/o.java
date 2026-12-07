package androidx.compose.runtime.composer.gapbuffer;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00010\u0002B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\rH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\u0019R\u0014\u0010#\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0016\u0010*\u001a\u0004\u0018\u00010(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010)R\u0016\u0010,\u001a\u0004\u0018\u00010\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010&R\u001c\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0014\u00100\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010&R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u0010.R\u0014\u00104\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u0010\u0019R\u0014\u00106\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u0010\u0019¨\u00067"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/o;", "Landroidx/compose/runtime/tooling/q;", "", "Landroidx/compose/runtime/composer/gapbuffer/n;", "table", "", "group", "version", "<init>", "(Landroidx/compose/runtime/composer/gapbuffer/n;II)V", "", "E", "()V", "", "iterator", "()Ljava/util/Iterator;", "", "identityToFind", "l", "(Ljava/lang/Object;)Landroidx/compose/runtime/tooling/q;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "Landroidx/compose/runtime/composer/gapbuffer/n;", "x", "()Landroidx/compose/runtime/composer/gapbuffer/n;", "b", "I", "w", "c", "B", "isEmpty", "()Z", "getKey", "()Ljava/lang/Object;", "key", "", "()Ljava/lang/String;", "sourceInfo", "z", "node", "getData", "()Ljava/lang/Iterable;", "data", "identity", "n", "compositionGroups", "e", "groupSize", "q", "slotsSize", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTableGroup\n+ 2 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTableKt\n+ 3 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTable\n*L\n1#1,4244:1\n3950#2:4245\n4004#2:4246\n3944#2,4:4247\n4055#2:4258\n4055#2:4259\n191#3,7:4251\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTableGroup\n*L\n3489#1:4245\n3490#1:4246\n3496#1:4247,4\n3527#1:4258\n3529#1:4259\n3507#1:4251,7\n*E\n"})
final class o implements androidx.compose.runtime.tooling.q, Iterable<androidx.compose.runtime.tooling.q>, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final n f29799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f29800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f29801c;

    public o(@qd.l n nVar, int i10, int i11) {
        this.f29799a = nVar;
        this.f29800b = i10;
        this.f29801c = i11;
    }

    private final void E() {
        if (this.f29799a.x0() != this.f29801c) {
            p.o0();
        }
    }

    private static final androidx.compose.runtime.tooling.q s(o oVar, e eVar) {
        int iA0;
        int i10;
        if (!oVar.f29799a.F0(eVar) || (iA0 = oVar.f29799a.a0(eVar)) < (i10 = oVar.f29800b) || iA0 - i10 >= p.Q(oVar.f29799a.s0(), oVar.f29800b)) {
            return null;
        }
        return new o(oVar.f29799a, iA0, oVar.f29801c);
    }

    private static final androidx.compose.runtime.tooling.q t(androidx.compose.runtime.tooling.q qVar, int i10) {
        return (androidx.compose.runtime.tooling.q) CollectionsKt.L2(CollectionsKt.g2(qVar.n(), i10));
    }

    public final int B() {
        return this.f29801c;
    }

    @Override // androidx.compose.runtime.tooling.q
    @qd.l
    public Object b() {
        E();
        l lVarD0 = this.f29799a.D0();
        try {
            return lVarD0.a(this.f29800b);
        } finally {
            lVarD0.e();
        }
    }

    @Override // androidx.compose.runtime.tooling.q
    @qd.m
    public String c() {
        g gVarS0 = this.f29799a.S0(this.f29800b);
        if (gVarS0 != null) {
            return gVarS0.e();
        }
        return null;
    }

    @Override // androidx.compose.runtime.tooling.q
    public int e() {
        return p.Q(this.f29799a.s0(), this.f29800b);
    }

    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return oVar.f29800b == this.f29800b && oVar.f29801c == this.f29801c && Intrinsics.g(oVar.f29799a, this.f29799a);
    }

    @Override // androidx.compose.runtime.tooling.q
    @qd.l
    public Iterable<Object> getData() {
        g gVarS0 = this.f29799a.S0(this.f29800b);
        return gVarS0 != null ? new r(this.f29799a, this.f29800b, gVarS0) : new d(this.f29799a, this.f29800b);
    }

    @Override // androidx.compose.runtime.tooling.q
    @qd.l
    public Object getKey() {
        if ((this.f29799a.s0()[(this.f29800b * 5) + 1] & 536870912) == 0) {
            return Integer.valueOf(this.f29799a.s0()[this.f29800b * 5]);
        }
        Object obj = this.f29799a.v0()[p.g0(this.f29799a.s0(), this.f29800b)];
        Intrinsics.m(obj);
        return obj;
    }

    public int hashCode() {
        return (this.f29799a.hashCode() * 31) + this.f29800b;
    }

    @Override // androidx.compose.runtime.tooling.j
    public boolean isEmpty() {
        return p.Q(this.f29799a.s0(), this.f29800b) == 0;
    }

    @Override // java.lang.Iterable
    @qd.l
    public Iterator<androidx.compose.runtime.tooling.q> iterator() {
        E();
        g gVarS0 = this.f29799a.S0(this.f29800b);
        if (gVarS0 != null) {
            n nVar = this.f29799a;
            int i10 = this.f29800b;
            return new s(nVar, i10, gVarS0, new a(i10));
        }
        n nVar2 = this.f29799a;
        int i11 = this.f29800b;
        return new h(nVar2, i11 + 1, p.Q(nVar2.s0(), this.f29800b) + i11);
    }

    @Override // androidx.compose.runtime.tooling.j
    @qd.m
    public androidx.compose.runtime.tooling.q l(@qd.l Object obj) {
        if (obj instanceof e) {
            return s(this, (e) obj);
        }
        if (obj instanceof v) {
            v vVar = (v) obj;
            androidx.compose.runtime.tooling.q qVarL = l(vVar.f());
            if (qVarL != null) {
                return t(qVarL, vVar.e());
            }
        }
        return null;
    }

    @Override // androidx.compose.runtime.tooling.j
    @qd.l
    public Iterable<androidx.compose.runtime.tooling.q> n() {
        return this;
    }

    @Override // androidx.compose.runtime.tooling.q
    public int q() {
        int iE = this.f29800b + e();
        return (iE < this.f29799a.u0() ? this.f29799a.s0()[(iE * 5) + 4] : this.f29799a.q()) - this.f29799a.s0()[(this.f29800b * 5) + 4];
    }

    public final int w() {
        return this.f29800b;
    }

    @qd.l
    public final n x() {
        return this.f29799a;
    }

    @Override // androidx.compose.runtime.tooling.q
    @qd.m
    public Object z() {
        if ((this.f29799a.s0()[(this.f29800b * 5) + 1] & 1073741824) != 0) {
            return this.f29799a.v0()[this.f29799a.s0()[(this.f29800b * 5) + 4]];
        }
        return null;
    }

    public /* synthetic */ o(n nVar, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(nVar, i10, (i12 & 4) != 0 ? nVar.x0() : i11);
    }
}