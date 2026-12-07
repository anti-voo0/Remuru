package androidx.compose.ui.layout;

import androidx.compose.ui.platform.l5;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: LayoutInfo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0014\u0010\u000f\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010$\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u0012R\u0014\u0010&\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\bR\u0014\u0010(\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\u0012ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006)À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/layout/q0;", "", "", "Landroidx/compose/ui/layout/l1;", "a0", "()Ljava/util/List;", "", "getWidth", "()I", "width", "getHeight", "height", "Landroidx/compose/ui/layout/j0;", "X", "()Landroidx/compose/ui/layout/j0;", "coordinates", "", "b0", "()Z", "isPlaced", "Y", "()Landroidx/compose/ui/layout/q0;", "parentInfo", "Landroidx/compose/ui/unit/e;", "a", "()Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/unit/x;", "getLayoutDirection", "()Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/platform/l5;", "c", "()Landroidx/compose/ui/platform/l5;", "viewConfiguration", "z", "isAttached", "Z", "semanticsId", "c0", "isDeactivated", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface q0 {
    @qd.l
    j0 X();

    @qd.m
    q0 Y();

    int Z();

    @qd.l
    androidx.compose.ui.unit.e a();

    @qd.l
    List<l1> a0();

    boolean b0();

    @qd.l
    l5 c();

    default boolean c0() {
        return false;
    }

    int getHeight();

    @qd.l
    androidx.compose.ui.unit.x getLayoutDirection();

    int getWidth();

    boolean z();
}