package androidx.compose.ui.text.android.selection;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import qd.l;

/* JADX INFO: compiled from: SegmentFinder.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/text/android/selection/j;", "Landroidx/compose/ui/text/android/selection/f;", "", "text", "Landroidx/compose/ui/text/android/selection/i;", "wordIterator", "<init>", "(Ljava/lang/CharSequence;Landroidx/compose/ui/text/android/selection/i;)V", "", "offset", "c", "(I)I", "a", "b", "d", "Ljava/lang/CharSequence;", "Landroidx/compose/ui/text/android/selection/i;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class j implements f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f36295e = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final CharSequence f36296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final i f36297d;

    public j(@l CharSequence charSequence, @l i iVar) {
        this.f36296c = charSequence;
        this.f36297d = iVar;
    }

    @Override // androidx.compose.ui.text.android.selection.f
    public int a(int i10) {
        do {
            i10 = this.f36297d.r(i10);
            if (i10 == -1 || i10 == 0) {
                return -1;
            }
        } while (Character.isWhitespace(this.f36296c.charAt(i10 - 1)));
        return i10;
    }

    @Override // androidx.compose.ui.text.android.selection.f
    public int b(int i10) {
        do {
            i10 = this.f36297d.q(i10);
            if (i10 == -1 || i10 == this.f36296c.length()) {
                return -1;
            }
        } while (Character.isWhitespace(this.f36296c.charAt(i10)));
        return i10;
    }

    @Override // androidx.compose.ui.text.android.selection.f
    public int c(int i10) {
        do {
            i10 = this.f36297d.r(i10);
            if (i10 == -1) {
                return -1;
            }
        } while (Character.isWhitespace(this.f36296c.charAt(i10)));
        return i10;
    }

    @Override // androidx.compose.ui.text.android.selection.f
    public int d(int i10) {
        do {
            i10 = this.f36297d.q(i10);
            if (i10 == -1) {
                return -1;
            }
        } while (Character.isWhitespace(this.f36296c.charAt(i10 - 1)));
        return i10;
    }
}