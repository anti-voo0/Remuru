package androidx.compose.foundation.text;

import kotlin.Metadata;

/* JADX INFO: compiled from: TextAutoSize.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u0000 \b2\u00020\u0001:\u0001\bJ#\u0010\b\u001a\u00020\u0007*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H¦\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/text/m6;", "", "Landroidx/compose/foundation/text/modifiers/d0;", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/text/f;", "text", "Landroidx/compose/ui/unit/a0;", "a", "(Landroidx/compose/foundation/text/modifiers/d0;JLandroidx/compose/ui/text/f;)J", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface m6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f14792a = a.f14793a;

    /* JADX INFO: compiled from: TextAutoSize.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/text/m6$a;", "", "<init>", "()V", "Landroidx/compose/ui/unit/a0;", "minFontSize", "maxFontSize", "stepSize", "Landroidx/compose/foundation/text/m6;", "a", "(JJJ)Landroidx/compose/foundation/text/m6;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f14793a = new a();

        private a() {
        }

        public static /* synthetic */ m6 b(a aVar, long j10, long j11, long j12, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = n6.f15016a.b();
            }
            long j13 = j10;
            if ((i10 & 2) != 0) {
                j11 = n6.f15016a.a();
            }
            long j14 = j11;
            if ((i10 & 4) != 0) {
                j12 = androidx.compose.ui.unit.b0.k(0.25d);
            }
            return aVar.a(j13, j14, j12);
        }

        @qd.l
        public final m6 a(long j10, long j11, long j12) {
            return new k(j10, j11, j12, null);
        }
    }

    long a(@qd.l androidx.compose.foundation.text.modifiers.d0 d0Var, long j10, @qd.l androidx.compose.ui.text.f fVar);

    boolean equals(@qd.m Object obj);

    int hashCode();
}