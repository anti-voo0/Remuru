package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ContentInViewNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\u001a\"\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00000\u0001H\u0082\b¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007\"\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\n\"\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e\"\u0014\u0010\u0012\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/unit/v;", "Lkotlin/Function0;", "other", "b", "(JLkotlin/jvm/functions/Function0;)J", "", "a", "Z", "DEBUG", "", "Ljava/lang/String;", "TAG", "", "c", "F", "MinScrollThreshold", "d", "J", "UnspecifiedIntSize", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContentInViewNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentInViewNode.kt\nandroidx/compose/foundation/gestures/ContentInViewNodeKt\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,499:1\n30#2:500\n80#3:501\n*S KotlinDebug\n*F\n+ 1 ContentInViewNode.kt\nandroidx/compose/foundation/gestures/ContentInViewNodeKt\n*L\n495#1:500\n495#1:501\n*E\n"})
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f8976a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final String f8977b = "ContentInViewModifier";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f8978c = 0.5f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f8979d;

    static {
        long j10 = -1;
        f8979d = (j10 & 4294967295L) | (j10 << 32);
    }

    private static final long b(long j10, Function0<androidx.compose.ui.unit.v> function0) {
        return androidx.compose.ui.unit.v.h(j10, f8979d) ? function0.invoke().q() : j10;
    }
}