package androidx.compose.material;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ProgressIndicator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/compose/material/bg;", "", "<init>", "()V", "Landroidx/compose/ui/unit/i;", "b", "F", "()F", "StrokeWidth", "", "c", "IndicatorBackgroundOpacity", "Landroidx/compose/animation/core/s2;", "d", "Landroidx/compose/animation/core/s2;", "a", "()Landroidx/compose/animation/core/s2;", "ProgressAnimationSpec", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nProgressIndicator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProgressIndicator.kt\nandroidx/compose/material/ProgressIndicatorDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,608:1\n113#2:609\n*S KotlinDebug\n*F\n+ 1 ProgressIndicator.kt\nandroidx/compose/material/ProgressIndicatorDefaults\n*L\n490#1:609\n*E\n"})
public final class bg {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f16381c = 0.24f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f16383e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final bg f16379a = new bg();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f16380b = 4;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.s2<Float> f16382d = new androidx.compose.animation.core.s2<>(1.0f, 50.0f, Float.valueOf(0.001f));

    private bg() {
    }

    @qd.l
    public final androidx.compose.animation.core.s2<Float> a() {
        return f16382d;
    }

    public final float b() {
        return f16380b;
    }
}