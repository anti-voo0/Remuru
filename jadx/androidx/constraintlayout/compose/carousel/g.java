package androidx.constraintlayout.compose.carousel;

import androidx.compose.animation.core.s2;
import androidx.compose.runtime.internal.y0;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: CarouselSwipeable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0015\u001a\u00020\u00128\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\r\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013R\u0014\u0010\u0019\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0013\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001a"}, d2 = {"Landroidx/constraintlayout/compose/carousel/g;", "", "<init>", "()V", "", "", "anchors", "factorAtMin", "factorAtMax", "Landroidx/constraintlayout/compose/carousel/e;", "c", "(Ljava/util/Set;FF)Landroidx/constraintlayout/compose/carousel/e;", "Landroidx/compose/animation/core/s2;", "b", "Landroidx/compose/animation/core/s2;", "a", "()Landroidx/compose/animation/core/s2;", "AnimationSpec", "Landroidx/compose/ui/unit/i;", "F", "()F", "VelocityThreshold", "d", "StiffResistanceFactor", "e", "StandardResistanceFactor", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@y0(parameters = 1)
@SourceDebugExtension({"SMAP\nCarouselSwipeable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CarouselSwipeable.kt\nandroidx/constraintlayout/compose/carousel/SwipeableDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,850:1\n149#2:851\n*S KotlinDebug\n*F\n+ 1 CarouselSwipeable.kt\nandroidx/constraintlayout/compose/carousel/SwipeableDefaults\n*L\n775#1:851\n*E\n"})
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final g f37808a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private static final s2<Float> f37809b = new s2<>(0.0f, 0.0f, null, 7, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f37810c = 125;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f37811d = 20.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f37812e = 10.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f37813f = 0;

    private g() {
    }

    public static /* synthetic */ e d(g gVar, Set set, float f10, float f11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = 10.0f;
        }
        if ((i10 & 4) != 0) {
            f11 = 10.0f;
        }
        return gVar.c(set, f10, f11);
    }

    @l
    public final s2<Float> a() {
        return f37809b;
    }

    public final float b() {
        return f37810c;
    }

    @m
    public final e c(@l Set<Float> set, float f10, float f11) {
        if (set.size() <= 1) {
            return null;
        }
        Set<Float> set2 = set;
        Float fW3 = CollectionsKt.W3(set2);
        Intrinsics.m(fW3);
        float fFloatValue = fW3.floatValue();
        Float fO4 = CollectionsKt.o4(set2);
        Intrinsics.m(fO4);
        return new e(fFloatValue - fO4.floatValue(), f10, f11);
    }
}