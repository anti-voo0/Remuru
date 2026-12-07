package androidx.compose.foundation.text.input;

import androidx.compose.foundation.text.m5;
import androidx.compose.ui.semantics.k0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: InputTransformation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000b\u001a\u00020\u0007*\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Landroidx/compose/foundation/text/input/b;", "Landroidx/compose/foundation/text/input/c;", "first", "second", "<init>", "(Landroidx/compose/foundation/text/input/c;Landroidx/compose/foundation/text/input/c;)V", "Landroidx/compose/ui/semantics/k0;", "", "w0", "(Landroidx/compose/ui/semantics/k0;)V", "Landroidx/compose/foundation/text/input/k;", "x0", "(Landroidx/compose/foundation/text/input/k;)V", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "b", "Landroidx/compose/foundation/text/input/c;", "c", "Landroidx/compose/foundation/text/m5;", "y0", "()Landroidx/compose/foundation/text/m5;", "keyboardOptions", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInputTransformation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InputTransformation.kt\nandroidx/compose/foundation/text/input/FilterChain\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,250:1\n1#2:251\n*E\n"})
final class b implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final c f13734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final c f13735c;

    public b(@qd.l c cVar, @qd.l c cVar2) {
        this.f13734b = cVar;
        this.f13735c = cVar2;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.g(this.f13734b, bVar.f13734b) && Intrinsics.g(this.f13735c, bVar.f13735c) && Intrinsics.g(y0(), bVar.y0());
    }

    public int hashCode() {
        int iHashCode = (this.f13735c.hashCode() + (this.f13734b.hashCode() * 31)) * 32;
        m5 m5VarY0 = y0();
        return iHashCode + (m5VarY0 != null ? m5VarY0.hashCode() : 0);
    }

    @qd.l
    public String toString() {
        return this.f13734b + ".then(" + this.f13735c + ')';
    }

    @Override // androidx.compose.foundation.text.input.c
    public void w0(@qd.l k0 k0Var) {
        this.f13734b.w0(k0Var);
        this.f13735c.w0(k0Var);
    }

    @Override // androidx.compose.foundation.text.input.c
    public void x0(@qd.l k kVar) {
        this.f13734b.x0(kVar);
        this.f13735c.x0(kVar);
    }

    @Override // androidx.compose.foundation.text.input.c
    @qd.m
    public m5 y0() {
        m5 m5VarY0 = this.f13735c.y0();
        return m5VarY0 != null ? m5VarY0.k(this.f13734b.y0()) : this.f13734b.y0();
    }
}