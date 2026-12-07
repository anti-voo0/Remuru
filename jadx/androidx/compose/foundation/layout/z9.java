package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.t2;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: Spacer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/foundation/layout/z9;", "Landroidx/compose/ui/layout/f1;", "<init>", "()V", "Landroidx/compose/ui/layout/h1;", "", "Landroidx/compose/ui/layout/e1;", "measurables", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class z9 implements androidx.compose.ui.layout.f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final z9 f10747a = new z9();

    private z9() {
    }

    public static Unit f(t2.a aVar) {
        return Unit.f107790a;
    }

    private static final Unit g(t2.a aVar) {
        return Unit.f107790a;
    }

    @Override // androidx.compose.ui.layout.f1
    @qd.l
    public androidx.compose.ui.layout.g1 a(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l List<? extends androidx.compose.ui.layout.e1> list, long j10) {
        return androidx.compose.ui.layout.h1.h8(h1Var, androidx.compose.ui.unit.c.n(j10) ? androidx.compose.ui.unit.c.p(j10) : 0, androidx.compose.ui.unit.c.l(j10) ? androidx.compose.ui.unit.c.o(j10) : 0, null, new y9(), 4, null);
    }
}