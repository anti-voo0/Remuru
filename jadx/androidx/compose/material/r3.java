package androidx.compose.material;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BottomSheetScaffold.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\t\u0010\u0007R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/compose/material/r3;", "", "<init>", "()V", "Landroidx/compose/ui/unit/i;", "b", "F", "()F", "SheetElevation", "c", "SheetPeekHeight", "Landroidx/compose/animation/core/n;", "", "d", "Landroidx/compose/animation/core/n;", "a", "()Landroidx/compose/animation/core/n;", "AnimationSpec", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nBottomSheetScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomSheetScaffold.kt\nandroidx/compose/material/BottomSheetScaffoldDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,601:1\n113#2:602\n113#2:603\n*S KotlinDebug\n*F\n+ 1 BottomSheetScaffold.kt\nandroidx/compose/material/BottomSheetScaffoldDefaults\n*L\n448#1:602\n451#1:603\n*E\n"})
public final class r3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final r3 f18989a = new r3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f18990b = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f18991c = 56;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.n<Float> f18992d = androidx.compose.animation.core.o.t(300, 0, androidx.compose.animation.core.v0.d(), 2, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f18993e = 8;

    private r3() {
    }

    @qd.l
    public final androidx.compose.animation.core.n<Float> a() {
        return f18992d;
    }

    public final float b() {
        return f18990b;
    }

    public final float c() {
        return f18991c;
    }
}