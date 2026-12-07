package androidx.compose.ui.input.pointer;

import android.view.MotionEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MotionEventAdapter.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/input/pointer/o;", "", "<init>", "()V", "Landroid/view/MotionEvent;", "motionEvent", "", "index", "Lo0/g;", "a", "(Landroid/view/MotionEvent;I)J", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.x0(29)
@SourceDebugExtension({"SMAP\nMotionEventAdapter.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MotionEventAdapter.android.kt\nandroidx/compose/ui/input/pointer/MotionEventHelper\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,681:1\n30#2:682\n53#3,3:683\n*S KotlinDebug\n*F\n+ 1 MotionEventAdapter.android.kt\nandroidx/compose/ui/input/pointer/MotionEventHelper\n*L\n678#1:682\n678#1:683,3\n*E\n"})
final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final o f33921a = new o();

    private o() {
    }

    public final long a(@qd.l MotionEvent motionEvent, int i10) {
        float fA = k.a(motionEvent, i10);
        return (((long) Float.floatToRawIntBits(l.a(motionEvent, i10))) & 4294967295L) | (Float.floatToRawIntBits(fA) << 32);
    }
}