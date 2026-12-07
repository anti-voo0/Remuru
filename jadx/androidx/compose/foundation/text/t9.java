package androidx.compose.foundation.text;

import kotlin.Metadata;

/* JADX INFO: compiled from: ValidatingOffsetMapping.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/compose/foundation/text/t9;", "Landroidx/compose/ui/text/input/m0;", "delegate", "", "originalLength", "transformedLength", "<init>", "(Landroidx/compose/ui/text/input/m0;II)V", "offset", "b", "(I)I", "a", "Landroidx/compose/ui/text/input/m0;", "c", "I", "d", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class t9 implements androidx.compose.ui.text.input.m0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.input.m0 f15859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f15860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f15861d;

    public t9(@qd.l androidx.compose.ui.text.input.m0 m0Var, int i10, int i11) {
        this.f15859b = m0Var;
        this.f15860c = i10;
        this.f15861d = i11;
    }

    @Override // androidx.compose.ui.text.input.m0
    public int a(int i10) {
        int iA = this.f15859b.a(i10);
        if (i10 >= 0 && i10 <= this.f15861d) {
            u9.h(iA, this.f15860c, i10);
        }
        return iA;
    }

    @Override // androidx.compose.ui.text.input.m0
    public int b(int i10) {
        int iB = this.f15859b.b(i10);
        if (i10 >= 0 && i10 <= this.f15860c) {
            u9.g(iB, this.f15861d, i10);
        }
        return iB;
    }
}