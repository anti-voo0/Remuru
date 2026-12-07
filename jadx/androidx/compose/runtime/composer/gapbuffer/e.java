package androidx.compose.runtime.composer.gapbuffer;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;

/* JADX INFO: compiled from: GapAnchor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0016\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0005R\u0014\u0010\u0019\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0018¨\u0006\u001a"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/e;", "Landroidx/compose/runtime/g;", "", "loc", "<init>", "(I)V", "Landroidx/compose/runtime/composer/gapbuffer/n;", "slots", "d", "(Landroidx/compose/runtime/composer/gapbuffer/n;)I", "Landroidx/compose/runtime/composer/gapbuffer/q;", "writer", "e", "(Landroidx/compose/runtime/composer/gapbuffer/q;)I", "", "toString", "()Ljava/lang/String;", "a", "I", "b", "()I", "c", "location", "", "()Z", "valid", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class e implements androidx.compose.runtime.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f29742b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f29743a;

    public e(int i10) {
        this.f29743a = i10;
    }

    @Override // androidx.compose.runtime.g
    public boolean a() {
        return this.f29743a != Integer.MIN_VALUE;
    }

    public final int b() {
        return this.f29743a;
    }

    public final void c(int i10) {
        this.f29743a = i10;
    }

    public final int d(@qd.l n nVar) {
        return nVar.a0(this);
    }

    public final int e(@qd.l q qVar) {
        return qVar.E(this);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("{ location = ");
        return android.support.v4.media.b.a(sb2, this.f29743a, " }");
    }
}