package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: Grid.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@f7
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011JE\u0010\n\u001a\u00020\u0002*\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\bH'¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u000f\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\t\u001a\u00020\bH'¢\u0006\u0004\b\u000f\u0010\u0010ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/e6;", "", "Landroidx/compose/ui/g0;", "", "row", "column", "rowSpan", "columnSpan", "Landroidx/compose/ui/e;", "alignment", "d", "(Landroidx/compose/ui/g0;IIIILandroidx/compose/ui/e;)Landroidx/compose/ui/g0;", "Lkotlin/ranges/IntRange;", "rows", "columns", "c", "(Landroidx/compose/ui/g0;Lkotlin/ranges/IntRange;Lkotlin/ranges/IntRange;Landroidx/compose/ui/e;)Landroidx/compose/ui/g0;", "a", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@n2
public interface e6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f9908a = a.f9911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f9909b = 1000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f9910c = 0;

    /* JADX INFO: compiled from: Grid.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0007\u001a\u00020\u00048\u0006X\u0087T¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\u0005\u0010\u0003R\u001a\u0010\n\u001a\u00020\u00048\u0006X\u0087T¢\u0006\f\n\u0004\b\b\u0010\u0006\u0012\u0004\b\t\u0010\u0003¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/layout/e6$a;", "", "<init>", "()V", "", "b", "I", "MaxGridIndex", "c", "a", "GridIndexUnspecified", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f9911a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f9912b = 1000;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f9913c = 0;

        private a() {
        }

        @n2
        public static /* synthetic */ void a() {
        }

        @n2
        public static /* synthetic */ void b() {
        }
    }

    /* JADX INFO: compiled from: Grid.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b {
    }

    static /* synthetic */ androidx.compose.ui.g0 a(e6 e6Var, androidx.compose.ui.g0 g0Var, int i10, int i11, int i12, int i13, androidx.compose.ui.e eVar, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: gridItem");
        }
        if ((i14 & 1) != 0) {
            i10 = 0;
        }
        if ((i14 & 2) != 0) {
            i11 = 0;
        }
        if ((i14 & 4) != 0) {
            i12 = 1;
        }
        if ((i14 & 8) != 0) {
            i13 = 1;
        }
        if ((i14 & 16) != 0) {
            eVar = androidx.compose.ui.e.f31990a.C();
        }
        return e6Var.d(g0Var, i10, i11, i12, i13, eVar);
    }

    static /* synthetic */ androidx.compose.ui.g0 b(e6 e6Var, androidx.compose.ui.g0 g0Var, IntRange intRange, IntRange intRange2, androidx.compose.ui.e eVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: gridItem");
        }
        if ((i10 & 4) != 0) {
            eVar = androidx.compose.ui.e.f31990a.C();
        }
        return e6Var.c(g0Var, intRange, intRange2, eVar);
    }

    @androidx.compose.runtime.a9
    @qd.l
    androidx.compose.ui.g0 c(@qd.l androidx.compose.ui.g0 g0Var, @qd.l IntRange intRange, @qd.l IntRange intRange2, @qd.l androidx.compose.ui.e eVar);

    @androidx.compose.runtime.a9
    @qd.l
    androidx.compose.ui.g0 d(@qd.l androidx.compose.ui.g0 g0Var, @androidx.annotation.g0(from = -1000, to = 1000) int i10, @androidx.annotation.g0(from = -1000, to = 1000) int i11, @androidx.annotation.g0(from = 1) int i12, @androidx.annotation.g0(from = 1) int i13, @qd.l androidx.compose.ui.e eVar);
}