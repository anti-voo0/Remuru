package androidx.compose.material;

import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Swipeable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0015\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\r\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013R\u0014\u0010\u0019\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0013¨\u0006\u001a"}, d2 = {"Landroidx/compose/material/sl;", "", "<init>", "()V", "", "", "anchors", "factorAtMin", "factorAtMax", "Landroidx/compose/material/fh;", "c", "(Ljava/util/Set;FF)Landroidx/compose/material/fh;", "Landroidx/compose/animation/core/s2;", "b", "Landroidx/compose/animation/core/s2;", "a", "()Landroidx/compose/animation/core/s2;", "AnimationSpec", "Landroidx/compose/ui/unit/i;", "F", "()F", "VelocityThreshold", "d", "StiffResistanceFactor", "e", "StandardResistanceFactor", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@Deprecated(message = "Material's Swipeable has been replaced by Foundation's AnchoredDraggable APIs. Please see developer.android.com for an overview of the changes and a migration guide.")
@SourceDebugExtension({"SMAP\nSwipeable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Swipeable.kt\nandroidx/compose/material/SwipeableDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,881:1\n113#2:882\n*S KotlinDebug\n*F\n+ 1 Swipeable.kt\nandroidx/compose/material/SwipeableDefaults\n*L\n801#1:882\n*E\n"})
public final class sl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final sl f19339a = new sl();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.s2<Float> f19340b = new androidx.compose.animation.core.s2<>(0.0f, 0.0f, null, 7, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f19341c = 125;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f19342d = 20.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f19343e = 10.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f19344f = 0;

    private sl() {
    }

    public static /* synthetic */ fh d(sl slVar, Set set, float f10, float f11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = 10.0f;
        }
        if ((i10 & 4) != 0) {
            f11 = 10.0f;
        }
        return slVar.c(set, f10, f11);
    }

    @qd.l
    public final androidx.compose.animation.core.s2<Float> a() {
        return f19340b;
    }

    public final float b() {
        return f19341c;
    }

    @qd.m
    public final fh c(@qd.l Set<Float> set, float f10, float f11) {
        if (set.size() <= 1) {
            return null;
        }
        Set<Float> set2 = set;
        Float fW3 = CollectionsKt.W3(set2);
        Intrinsics.m(fW3);
        float fFloatValue = fW3.floatValue();
        Float fO4 = CollectionsKt.o4(set2);
        Intrinsics.m(fO4);
        return new fh(fFloatValue - fO4.floatValue(), f10, f11);
    }
}