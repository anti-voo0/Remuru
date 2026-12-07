package androidx.compose.ui.text.android.selection;

import androidx.compose.runtime.internal.y0;
import java.text.BreakIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;

/* JADX INFO: compiled from: SegmentFinder.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001c\u0010\u0010\u001a\n \u000e*\u0004\u0018\u00010\r0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/text/android/selection/e;", "Landroidx/compose/ui/text/android/selection/b;", "", "text", "<init>", "(Ljava/lang/CharSequence;)V", "", "offset", "f", "(I)I", "e", "d", "Ljava/lang/CharSequence;", "Ljava/text/BreakIterator;", "kotlin.jvm.PlatformType", "Ljava/text/BreakIterator;", "breakIterator", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSegmentFinder.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentFinder.android.kt\nandroidx/compose/ui/text/android/selection/GraphemeClusterSegmentFinderUnderApi29\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,240:1\n1#2:241\n*E\n"})
public final class e extends b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f36281f = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final CharSequence f36282d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final BreakIterator f36283e;

    public e(@l CharSequence charSequence) {
        this.f36282d = charSequence;
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(charSequence.toString());
        this.f36283e = characterInstance;
    }

    @Override // androidx.compose.ui.text.android.selection.b
    public int e(int i10) {
        return this.f36283e.following(i10);
    }

    @Override // androidx.compose.ui.text.android.selection.b
    public int f(int i10) {
        return this.f36283e.preceding(i10);
    }
}