package androidx.compose.foundation;

import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: BasicMarquee.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bç\u0080\u0001\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J#\u0010\u0006\u001a\u00020\u0003*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/y4;", "", "Landroidx/compose/ui/unit/e;", "", "contentWidth", "containerWidth", "a", "(Landroidx/compose/ui/unit/e;II)I", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface y4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f16201a = a.f16202a;

    /* JADX INFO: compiled from: BasicMarquee.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/foundation/y4$a;", "", "<init>", "()V", "", "fraction", "Landroidx/compose/foundation/y4;", "b", "(F)Landroidx/compose/foundation/y4;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f16202a = new a();

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int c(float f10, androidx.compose.ui.unit.e eVar, int i10, int i11) {
            return MathKt.L0(f10 * i11);
        }

        @qd.l
        public final y4 b(float f10) {
            return new x4(f10);
        }
    }

    int a(@qd.l androidx.compose.ui.unit.e eVar, int i10, int i11);
}