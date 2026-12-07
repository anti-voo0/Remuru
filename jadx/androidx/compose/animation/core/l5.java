package androidx.compose.animation.core;

import androidx.compose.ui.unit.i;
import androidx.compose.ui.unit.k;
import androidx.compose.ui.unit.r;
import androidx.compose.ui.unit.v;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.g;
import o0.j;
import o0.n;

/* JADX INFO: compiled from: VisibilityThresholds.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u0014\u0010\u0005\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0004\u0010\u0002\"\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b\"4\u0010\u0012\u001a\u0016\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000b\u0012\u0004\u0012\u00020\u00000\n8\u0000X\u0080\u0004¢\u0006\u0012\n\u0004\b\f\u0010\r\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000f\"\u0015\u0010\u0016\u001a\u00020\u0014*\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\f\u0010\u0015\"\u0015\u0010\u0016\u001a\u00020\u0018*\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\"\u0015\u0010\u0016\u001a\u00020\u001c*\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u001d\"\u0015\u0010\u0016\u001a\u00020\u001f*\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b\u0001\u0010 \"\u0015\u0010\u0016\u001a\u00020\"*\u00020!8F¢\u0006\u0006\u001a\u0004\b\u0007\u0010#\"\u0015\u0010\u0016\u001a\u00020%*\u00020$8F¢\u0006\u0006\u001a\u0004\b&\u0010'\"\u0015\u0010\u0016\u001a\u00020)*\u00020(8F¢\u0006\u0006\u001a\u0004\b*\u0010+\"\u0015\u0010\u0016\u001a\u00020\u0006*\u00020,8F¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u0006/"}, d2 = {"", "a", "F", "DpVisibilityThreshold", "b", "PxVisibilityThreshold", "Lo0/j;", "c", "Lo0/j;", "RectVisibilityThreshold", "", "Landroidx/compose/animation/core/b4;", "d", "Ljava/util/Map;", "i", "()Ljava/util/Map;", "j", "()V", "VisibilityThresholdMap", "Landroidx/compose/ui/unit/r$a;", "Landroidx/compose/ui/unit/r;", "(Landroidx/compose/ui/unit/r$a;)J", "VisibilityThreshold", "Lo0/g$a;", "Lo0/g;", "f", "(Lo0/g$a;)J", "Lkotlin/Int$Companion;", "", "(Lkotlin/jvm/internal/IntCompanionObject;)I", "Landroidx/compose/ui/unit/i$a;", "Landroidx/compose/ui/unit/i;", "(Landroidx/compose/ui/unit/i$a;)F", "Landroidx/compose/ui/unit/k$a;", "Landroidx/compose/ui/unit/k;", "(Landroidx/compose/ui/unit/k$a;)J", "Lo0/n$a;", "Lo0/n;", "g", "(Lo0/n$a;)J", "Landroidx/compose/ui/unit/v$a;", "Landroidx/compose/ui/unit/v;", "e", "(Landroidx/compose/ui/unit/v$a;)J", "Lo0/j$a;", "h", "(Lo0/j$a;)Lo0/j;", "animation-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVisibilityThresholds.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VisibilityThresholds.kt\nandroidx/compose/animation/core/VisibilityThresholdsKt\n+ 2 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 7 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,125:1\n32#2:126\n80#3:127\n53#3,3:129\n53#3,3:134\n53#3,3:138\n80#3:142\n30#4:128\n132#5:132\n197#5:133\n33#6:137\n30#7:141\n*S KotlinDebug\n*F\n+ 1 VisibilityThresholds.kt\nandroidx/compose/animation/core/VisibilityThresholdsKt\n*L\n50#1:126\n50#1:127\n58#1:129,3\n82#1:134,3\n90#1:138,3\n98#1:142\n58#1:128\n74#1:132\n82#1:133\n90#1:137\n98#1:141\n*E\n"})
public final class l5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f6796a = 0.4f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f6797b = 1.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final o0.j f6798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final Map<b4<?, ?>, Float> f6799d;

    static {
        Float fValueOf = Float.valueOf(1.0f);
        f6798c = new o0.j(1.0f, 1.0f, 1.0f, 1.0f);
        f6799d = MapsKt.W(new Pair(v4.Q(IntCompanionObject.f108310a), fValueOf), new Pair(v4.O(androidx.compose.ui.unit.v.f37266b), fValueOf), new Pair(v4.N(androidx.compose.ui.unit.r.f37255b), fValueOf), new Pair(v4.P(FloatCompanionObject.f108300a), Float.valueOf(0.01f)), new Pair(v4.S(o0.j.f114495e), fValueOf), new Pair(v4.T(o0.n.f114514b), fValueOf), new Pair(v4.R(o0.g.f114490b), fValueOf), new Pair(v4.L(androidx.compose.ui.unit.i.f37235b), Float.valueOf(0.4f)), new Pair(v4.M(androidx.compose.ui.unit.k.f37240b), Float.valueOf(0.4f)));
    }

    public static final float a(@qd.l i.a aVar) {
        return 0.4f;
    }

    public static final int b(@qd.l IntCompanionObject intCompanionObject) {
        return 1;
    }

    public static final long c(@qd.l k.a aVar) {
        return (((long) Float.floatToRawIntBits(0.4f)) << 32) | (((long) Float.floatToRawIntBits(0.4f)) & 4294967295L);
    }

    public static final long d(@qd.l r.a aVar) {
        long j10 = 1;
        return (j10 & 4294967295L) | (j10 << 32);
    }

    public static final long e(@qd.l v.a aVar) {
        long j10 = 1;
        return (j10 & 4294967295L) | (j10 << 32);
    }

    public static final long f(@qd.l g.a aVar) {
        return (((long) Float.floatToRawIntBits(1.0f)) << 32) | (((long) Float.floatToRawIntBits(1.0f)) & 4294967295L);
    }

    public static final long g(@qd.l n.a aVar) {
        return (((long) Float.floatToRawIntBits(1.0f)) << 32) | (((long) Float.floatToRawIntBits(1.0f)) & 4294967295L);
    }

    @qd.l
    public static final o0.j h(@qd.l j.a aVar) {
        return f6798c;
    }

    @qd.l
    public static final Map<b4<?, ?>, Float> i() {
        return f6799d;
    }

    public static /* synthetic */ void j() {
    }
}