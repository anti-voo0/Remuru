package androidx.compose.ui.text.android.selection;

import android.text.SegmentFinder;
import androidx.annotation.x0;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import qd.l;

/* JADX INFO: compiled from: SegmentFinder.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/text/android/selection/a;", "", "<init>", "()V", "Landroidx/compose/ui/text/android/selection/f;", "Landroid/text/SegmentFinder;", "a", "(Landroidx/compose/ui/text/android/selection/f;)Landroid/text/SegmentFinder;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@x0(34)
@y0(parameters = 1)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final a f36274a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f36275b = 0;

    /* JADX INFO: renamed from: androidx.compose.ui.text.android.selection.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SegmentFinder.android.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0005¨\u0006\t"}, d2 = {"androidx/compose/ui/text/android/selection/a$a", "Landroid/text/SegmentFinder;", "", "offset", "previousStartBoundary", "(I)I", "previousEndBoundary", "nextStartBoundary", "nextEndBoundary", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0279a extends SegmentFinder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f36276a;

        C0279a(f fVar) {
            this.f36276a = fVar;
        }

        public int nextEndBoundary(int i10) {
            return this.f36276a.d(i10);
        }

        public int nextStartBoundary(int i10) {
            return this.f36276a.b(i10);
        }

        public int previousEndBoundary(int i10) {
            return this.f36276a.a(i10);
        }

        public int previousStartBoundary(int i10) {
            return this.f36276a.c(i10);
        }
    }

    private a() {
    }

    @l
    public final SegmentFinder a(@l f fVar) {
        return androidx.compose.ui.text.android.a.a(new C0279a(fVar));
    }
}