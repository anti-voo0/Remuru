package androidx.compose.foundation.interaction;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;

/* JADX INFO: compiled from: HoverInteraction.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/interaction/e;", "Landroidx/compose/foundation/interaction/g;", "a", "b", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface e extends g {

    /* JADX INFO: compiled from: HoverInteraction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/foundation/interaction/e$a;", "Landroidx/compose/foundation/interaction/e;", "<init>", "()V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    public static final class a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int f9602a = 0;
    }

    /* JADX INFO: compiled from: HoverInteraction.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/foundation/interaction/e$b;", "Landroidx/compose/foundation/interaction/e;", "Landroidx/compose/foundation/interaction/e$a;", "enter", "<init>", "(Landroidx/compose/foundation/interaction/e$a;)V", "a", "Landroidx/compose/foundation/interaction/e$a;", "()Landroidx/compose/foundation/interaction/e$a;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    public static final class b implements e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f9603b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final a f9604a;

        public b(@qd.l a aVar) {
            this.f9604a = aVar;
        }

        @qd.l
        public final a a() {
            return this.f9604a;
        }
    }
}