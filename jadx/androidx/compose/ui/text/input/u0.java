package androidx.compose.ui.text.input;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: EditCommand.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u001d\u0010\u0016R\u0011\u0010\t\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0018¨\u0006\u001f"}, d2 = {"Landroidx/compose/ui/text/input/u0;", "Landroidx/compose/ui/text/input/j;", "Landroidx/compose/ui/text/f;", "annotatedString", "", "newCursorPosition", "<init>", "(Landroidx/compose/ui/text/f;I)V", "", "text", "(Ljava/lang/String;I)V", "Landroidx/compose/ui/text/input/n;", "buffer", "", "a", "(Landroidx/compose/ui/text/input/n;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/text/f;", "b", "()Landroidx/compose/ui/text/f;", "I", "c", "d", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class u0 implements j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f36782c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.f f36783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f36784b;

    public u0(@qd.l androidx.compose.ui.text.f fVar, int i10) {
        this.f36783a = fVar;
        this.f36784b = i10;
    }

    @Override // androidx.compose.ui.text.input.j
    public void a(@qd.l n nVar) {
        if (nVar.m()) {
            int iG = nVar.g();
            nVar.o(nVar.g(), nVar.f(), this.f36783a.m());
            if (this.f36783a.m().length() > 0) {
                nVar.p(iG, this.f36783a.m().length() + iG);
            }
        } else {
            int iL = nVar.l();
            nVar.o(nVar.l(), nVar.k(), this.f36783a.m());
            if (this.f36783a.m().length() > 0) {
                nVar.p(iL, this.f36783a.m().length() + iL);
            }
        }
        int iH = nVar.h();
        int i10 = this.f36784b;
        int I = RangesKt.I(i10 > 0 ? (iH + i10) - 1 : (iH + i10) - this.f36783a.m().length(), 0, nVar.i());
        nVar.r(I, I);
    }

    @qd.l
    public final androidx.compose.ui.text.f b() {
        return this.f36783a;
    }

    public final int c() {
        return this.f36784b;
    }

    @qd.l
    public final String d() {
        return this.f36783a.m();
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return Intrinsics.g(this.f36783a.m(), u0Var.f36783a.m()) && this.f36784b == u0Var.f36784b;
    }

    public int hashCode() {
        return (this.f36783a.m().hashCode() * 31) + this.f36784b;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SetComposingTextCommand(text='");
        sb2.append(this.f36783a.m());
        sb2.append("', newCursorPosition=");
        return androidx.collection.j0.a(sb2, this.f36784b, ')');
    }

    public u0(@qd.l String str, int i10) {
        this(new androidx.compose.ui.text.f(str, null, 2, null), i10);
    }
}