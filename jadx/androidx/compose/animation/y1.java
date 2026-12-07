package androidx.compose.animation;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SharedElement.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\"\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"", "Landroidx/compose/animation/x1;", "", "c", "(Ljava/util/List;)Z", "Landroidx/compose/ui/unit/d0;", "Lo0/g;", "d", "(J)J", "Landroidx/compose/animation/core/s2;", "a", "Landroidx/compose/animation/core/s2;", "DefaultMomentumSpring", "animation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSharedElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedElement.kt\nandroidx/compose/animation/SharedElementKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,203:1\n103#2:204\n35#2,5:205\n104#2:210\n30#3:211\n30#3:215\n53#4,3:212\n53#4,3:216\n*S KotlinDebug\n*F\n+ 1 SharedElement.kt\nandroidx/compose/animation/SharedElementKt\n*L\n195#1:204\n195#1:205,5\n195#1:210\n202#1:211\n200#1:215\n202#1:212,3\n200#1:216,3\n*E\n"})
public final class y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.s2<o0.g> f7702a = androidx.compose.animation.core.o.r(0.0f, 400.0f, o0.g.d((((long) Float.floatToRawIntBits(3.0f)) << 32) | (((long) Float.floatToRawIntBits(3.0f)) & 4294967295L)), 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(List<x1> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (list.get(i10).d().h()) {
                return true;
            }
        }
        return false;
    }

    public static final long d(long j10) {
        float fL = androidx.compose.ui.unit.d0.l(j10);
        return (((long) Float.floatToRawIntBits(androidx.compose.ui.unit.d0.n(j10))) & 4294967295L) | (Float.floatToRawIntBits(fL) << 32);
    }
}