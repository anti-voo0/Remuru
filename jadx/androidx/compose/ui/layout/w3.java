package androidx.compose.ui.layout;

import android.graphics.Rect;
import androidx.compose.runtime.e5;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: WindowInsetsRulers.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR \u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0016À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/layout/w3;", "", "Landroidx/collection/h3;", "Landroidx/compose/ui/layout/b4;", "S9", "()Landroidx/collection/h3;", "insetsValues", "", "Landroidx/compose/ui/layout/x2;", "C3", "()Ljava/util/List;", "cutoutRulers", "Landroidx/compose/ui/layout/z;", "w8", "()Landroidx/compose/ui/layout/z;", "insetsListener", "Landroidx/collection/n2;", "Landroidx/compose/runtime/e5;", "Landroid/graphics/Rect;", "i9", "()Landroidx/collection/n2;", "cutoutRects", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface w3 {
    @qd.l
    List<x2> C3();

    @qd.l
    androidx.collection.h3<Object, b4> S9();

    @qd.l
    androidx.collection.n2<e5<Rect>> i9();

    @qd.l
    z w8();
}