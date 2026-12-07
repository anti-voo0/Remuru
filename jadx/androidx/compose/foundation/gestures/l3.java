package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MouseWheelScrollingLogic.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0010\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006\"\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006\"\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f\"\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0002\u0010\u000f¨\u0006\u0011"}, d2 = {"", "", "d", "(F)Z", "Landroidx/compose/ui/unit/i;", "a", "F", "AnimationThreshold", "b", "AnimationSpeed", "", "c", "I", "MaxAnimationDuration", "", "J", "ScrollProgressTimeout", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMouseWheelScrollingLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MouseWheelScrollingLogic.kt\nandroidx/compose/foundation/gestures/MouseWheelScrollingLogicKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,321:1\n118#2:322\n118#2:323\n*S KotlinDebug\n*F\n+ 1 MouseWheelScrollingLogic.kt\nandroidx/compose/foundation/gestures/MouseWheelScrollingLogicKt\n*L\n317#1:322\n318#1:323\n*E\n"})
public final class l3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f8843a = 6;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f8844b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f8845c = 100;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f8846d = 50;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(float f10) {
        return Float.isNaN(f10) || Math.abs(f10) < 0.5f;
    }
}