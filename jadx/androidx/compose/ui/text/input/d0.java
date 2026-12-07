package androidx.compose.ui.text.input;

import kotlin.Metadata;

/* JADX INFO: compiled from: EditCommand.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0011¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/text/input/d0;", "Landroidx/compose/ui/text/input/j;", "", "amount", "<init>", "(I)V", "Landroidx/compose/ui/text/input/n;", "buffer", "", "a", "(Landroidx/compose/ui/text/input/n;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "I", "b", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class d0 implements j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f36668b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f36669a;

    public d0(int i10) {
        this.f36669a = i10;
    }

    @Override // androidx.compose.ui.text.input.j
    public void a(@qd.l n nVar) {
        if (nVar.h() == -1) {
            int iL = nVar.l();
            nVar.r(iL, iL);
        }
        int iL2 = nVar.l();
        String string = nVar.toString();
        int i10 = this.f36669a;
        int i11 = 0;
        if (i10 <= 0) {
            int i12 = -i10;
            while (i11 < i12) {
                int iB = androidx.compose.ui.text.s.b(string, iL2);
                if (iB == -1) {
                    break;
                }
                i11++;
                iL2 = iB;
            }
        } else {
            while (i11 < i10) {
                int iA = androidx.compose.ui.text.s.a(string, iL2);
                if (iA == -1) {
                    break;
                }
                i11++;
                iL2 = iA;
            }
        }
        nVar.r(iL2, iL2);
    }

    public final int b() {
        return this.f36669a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d0) && this.f36669a == ((d0) obj).f36669a;
    }

    public int hashCode() {
        return this.f36669a;
    }

    @qd.l
    public String toString() {
        return androidx.collection.j0.a(new StringBuilder("MoveCursorCommand(amount="), this.f36669a, ')');
    }
}