package androidx.compose.foundation.text.selection;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TextPreparedSelection.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/foundation/text/selection/t5;", "Landroidx/compose/foundation/text/selection/m;", "Landroidx/compose/ui/text/f;", "originalText", "Landroidx/compose/ui/text/t4;", "originalSelection", "Landroidx/compose/ui/text/m4;", "layoutResult", "Landroidx/compose/ui/text/input/m0;", "offsetMapping", "Landroidx/compose/foundation/text/selection/u5;", "state", "<init>", "(Landroidx/compose/ui/text/f;JLandroidx/compose/ui/text/m4;Landroidx/compose/ui/text/input/m0;Landroidx/compose/foundation/text/selection/u5;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class t5 extends m<t5> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f15705k = 8;

    private t5(androidx.compose.ui.text.f fVar, long j10, androidx.compose.ui.text.m4 m4Var, androidx.compose.ui.text.input.m0 m0Var, u5 u5Var) {
        super(fVar, j10, m4Var, m0Var, u5Var, null);
    }

    public t5(androidx.compose.ui.text.f fVar, long j10, androidx.compose.ui.text.m4 m4Var, androidx.compose.ui.text.input.m0 m0Var, u5 u5Var, DefaultConstructorMarker defaultConstructorMarker) {
        super(fVar, j10, m4Var, m0Var, u5Var, null);
    }

    public t5(androidx.compose.ui.text.f fVar, long j10, androidx.compose.ui.text.m4 m4Var, androidx.compose.ui.text.input.m0 m0Var, u5 u5Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        super(fVar, j10, (i10 & 4) != 0 ? null : m4Var, (i10 & 8) != 0 ? androidx.compose.ui.text.input.m0.f36717a.a() : m0Var, (i10 & 16) != 0 ? new u5() : u5Var, null);
    }
}