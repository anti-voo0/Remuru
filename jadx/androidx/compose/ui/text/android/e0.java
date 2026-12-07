package androidx.compose.ui.text.android;

import kotlin.Metadata;

/* JADX INFO: compiled from: TextLayout.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019¨\u0006\u001b"}, d2 = {"Landroidx/compose/ui/text/android/e0;", "", "Landroidx/compose/ui/text/android/n1;", "layout", "<init>", "(Landroidx/compose/ui/text/android/n1;)V", "", "offset", "", "upstream", "cache", "primary", "", "a", "(IZZZ)F", "c", "(I)F", "d", "e", "f", "Landroidx/compose/ui/text/android/n1;", "b", "()Landroidx/compose/ui/text/android/n1;", "I", "cachedKey", "F", "cachedValue", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final n1 f36155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f36156b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f36157c;

    public e0(@qd.l n1 n1Var) {
        this.f36155a = n1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final float a(int i10, boolean z10, boolean z11, boolean z12) {
        boolean z13;
        int i11 = 1;
        if (z10) {
            int iA = i0.a(this.f36155a.k(), i10, z10);
            z13 = i10 == this.f36155a.B(iA) || i10 == this.f36155a.v(iA);
        }
        int i12 = i10 * 4;
        if (!z12) {
            i11 = z13 ? 2 : 3;
        } else if (z13) {
            i11 = 0;
        }
        int i13 = i12 + i11;
        if (this.f36156b == i13) {
            return this.f36157c;
        }
        float fJ = z12 ? this.f36155a.J(i10, z10) : this.f36155a.M(i10, z10);
        if (z11) {
            this.f36156b = i13;
            this.f36157c = fJ;
        }
        return fJ;
    }

    @qd.l
    public final n1 b() {
        return this.f36155a;
    }

    public final float c(int i10) {
        return a(i10, false, false, true);
    }

    public final float d(int i10) {
        return a(i10, true, true, true);
    }

    public final float e(int i10) {
        return a(i10, false, false, false);
    }

    public final float f(int i10) {
        return a(i10, true, true, false);
    }
}