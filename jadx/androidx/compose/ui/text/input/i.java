package androidx.compose.ui.text.input;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: EditCommand.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\u0012¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/text/input/i;", "Landroidx/compose/ui/text/input/j;", "", "lengthBeforeCursor", "lengthAfterCursor", "<init>", "(II)V", "Landroidx/compose/ui/text/input/n;", "buffer", "", "a", "(Landroidx/compose/ui/text/input/n;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "I", "c", "b", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nEditCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditCommand.kt\nandroidx/compose/ui/text/input/DeleteSurroundingTextInCodePointsCommand\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n*L\n1#1,558:1\n118#2,4:559\n*S KotlinDebug\n*F\n+ 1 EditCommand.kt\nandroidx/compose/ui/text/input/DeleteSurroundingTextInCodePointsCommand\n*L\n309#1:559,4\n*E\n"})
public final class i implements j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f36706c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f36707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f36708b;

    public i(int i10, int i11) {
        this.f36707a = i10;
        this.f36708b = i11;
        if (i10 >= 0 && i11 >= 0) {
            return;
        }
        z0.a.e("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i10 + " and " + i11 + " respectively.");
    }

    @Override // androidx.compose.ui.text.input.j
    public void a(@qd.l n nVar) {
        int i10 = this.f36707a;
        int i11 = 0;
        int i12 = 0;
        int iL = 0;
        while (true) {
            if (i12 < i10) {
                int i13 = iL + 1;
                if (nVar.l() <= i13) {
                    iL = nVar.l();
                    break;
                } else {
                    iL = k.b(nVar.d((nVar.l() - i13) + (-1)), nVar.d(nVar.l() - i13)) ? iL + 2 : i13;
                    i12++;
                }
            } else {
                break;
            }
        }
        int i14 = this.f36708b;
        int i15 = 0;
        while (true) {
            if (i11 >= i14) {
                break;
            }
            int i16 = i15 + 1;
            if (nVar.k() + i16 >= nVar.i()) {
                i15 = nVar.i() - nVar.k();
                break;
            } else {
                i15 = k.b(nVar.d((nVar.k() + i16) + (-1)), nVar.d(nVar.k() + i16)) ? i15 + 2 : i16;
                i11++;
            }
        }
        nVar.c(nVar.k(), nVar.k() + i15);
        nVar.c(nVar.l() - iL, nVar.l());
    }

    public final int b() {
        return this.f36708b;
    }

    public final int c() {
        return this.f36707a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f36707a == iVar.f36707a && this.f36708b == iVar.f36708b;
    }

    public int hashCode() {
        return (this.f36707a * 31) + this.f36708b;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=");
        sb2.append(this.f36707a);
        sb2.append(", lengthAfterCursor=");
        return androidx.collection.j0.a(sb2, this.f36708b, ')');
    }
}