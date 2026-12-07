package androidx.compose.ui.text.input;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: EditCommand.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\u0012¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/text/input/t0;", "Landroidx/compose/ui/text/input/j;", "", "start", "end", "<init>", "(II)V", "Landroidx/compose/ui/text/input/n;", "buffer", "", "a", "(Landroidx/compose/ui/text/input/n;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "I", "c", "b", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class t0 implements j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f36769c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f36770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f36771b;

    public t0(int i10, int i11) {
        this.f36770a = i10;
        this.f36771b = i11;
    }

    @Override // androidx.compose.ui.text.input.j
    public void a(@qd.l n nVar) {
        if (nVar.m()) {
            nVar.b();
        }
        int I = RangesKt.I(this.f36770a, 0, nVar.i());
        int I2 = RangesKt.I(this.f36771b, 0, nVar.i());
        if (I != I2) {
            if (I < I2) {
                nVar.p(I, I2);
            } else {
                nVar.p(I2, I);
            }
        }
    }

    public final int b() {
        return this.f36771b;
    }

    public final int c() {
        return this.f36770a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return this.f36770a == t0Var.f36770a && this.f36771b == t0Var.f36771b;
    }

    public int hashCode() {
        return (this.f36770a * 31) + this.f36771b;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SetComposingRegionCommand(start=");
        sb2.append(this.f36770a);
        sb2.append(", end=");
        return androidx.collection.j0.a(sb2, this.f36771b, ')');
    }
}