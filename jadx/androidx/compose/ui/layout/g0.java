package androidx.compose.ui.layout;

import androidx.compose.runtime.e5;
import androidx.compose.runtime.t8;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LayoutBoundsHolder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R/\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00048G@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Landroidx/compose/ui/layout/g0;", "", "<init>", "()V", "Landroidx/compose/ui/spatial/l;", "<set-?>", "a", "Landroidx/compose/runtime/e5;", "()Landroidx/compose/ui/spatial/l;", "b", "(Landroidx/compose/ui/spatial/l;)V", "bounds", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nLayoutBoundsHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutBoundsHolder.kt\nandroidx/compose/ui/layout/LayoutBoundsHolder\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,97:1\n85#2:98\n117#2,2:99\n*S KotlinDebug\n*F\n+ 1 LayoutBoundsHolder.kt\nandroidx/compose/ui/layout/LayoutBoundsHolder\n*L\n45#1:98\n45#1:99,2\n*E\n"})
public final class g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f34113b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final e5 f34114a = t8.l(null, null, 2, null);

    @d0.b
    @qd.m
    public final androidx.compose.ui.spatial.l a() {
        return (androidx.compose.ui.spatial.l) this.f34114a.getValue();
    }

    public final void b(@qd.m androidx.compose.ui.spatial.l lVar) {
        this.f34114a.setValue(lVar);
    }
}