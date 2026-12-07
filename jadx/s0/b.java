package s0;

import android.view.InputDevice;
import android.view.MotionEvent;
import androidx.compose.ui.r;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: AndroidIndirectPointerEvent.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\u001a-\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\r\u0010\u000e\"\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0010\"\u0015\u0010\u0014\u001a\u00020\u0000*\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroid/view/MotionEvent;", "motionEvent", "Ls0/d;", "primaryDirectionalMotionAxis", "previousMotionEvent", "Ls0/c;", "a", "(Landroid/view/MotionEvent;ILandroid/view/MotionEvent;)Ls0/c;", "", "actionMasked", "Ls0/e;", "c", "(I)I", "e", "(Landroid/view/MotionEvent;)I", "", "F", "RATIO_CUTOFF", "d", "(Ls0/c;)Landroid/view/MotionEvent;", "nativeEvent", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidIndirectPointerEvent.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidIndirectPointerEvent.android.kt\nandroidx/compose/ui/input/indirect/AndroidIndirectPointerEvent_androidKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,183:1\n30#2:184\n30#2:188\n53#3,3:185\n53#3,3:189\n*S KotlinDebug\n*F\n+ 1 AndroidIndirectPointerEvent.android.kt\nandroidx/compose/ui/input/indirect/AndroidIndirectPointerEvent_androidKt\n*L\n93#1:184\n108#1:188\n93#1:185,3\n108#1:189,3\n*E\n"})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f118510a = 5.0f;

    @r
    @l
    public static final c a(@l MotionEvent motionEvent, int i10, @m MotionEvent motionEvent2) {
        long j10;
        long eventTime;
        long jFloatToRawIntBits;
        boolean z10;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = actionMasked != 1 ? actionMasked != 6 ? -1 : motionEvent.getActionIndex() : 0;
        Integer numValueOf = motionEvent2 != null ? Integer.valueOf(motionEvent2.getActionMasked()) : null;
        boolean z11 = (numValueOf != null && numValueOf.intValue() == 0) || (numValueOf != null && numValueOf.intValue() == 5) || (numValueOf != null && numValueOf.intValue() == 2);
        long eventTime2 = motionEvent.getEventTime();
        int pointerCount = motionEvent.getPointerCount();
        ArrayList arrayList = new ArrayList(pointerCount);
        int i11 = 0;
        while (i11 < pointerCount) {
            int pointerId = motionEvent.getPointerId(i11);
            long j11 = pointerId;
            int i12 = actionIndex;
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(motionEvent.getX(i11))) << 32) | (((long) Float.floatToRawIntBits(motionEvent.getY(i11))) & 4294967295L);
            boolean z12 = i11 != i12;
            int iFindPointerIndex = motionEvent2 != null ? motionEvent2.findPointerIndex(pointerId) : -1;
            if (iFindPointerIndex >= 0) {
                Intrinsics.m(motionEvent2);
                j10 = jFloatToRawIntBits2;
                z10 = z11;
                eventTime = motionEvent2.getEventTime();
                jFloatToRawIntBits = (((long) Float.floatToRawIntBits(motionEvent2.getX(iFindPointerIndex))) << 32) | (((long) Float.floatToRawIntBits(motionEvent2.getY(iFindPointerIndex))) & 4294967295L);
            } else {
                j10 = jFloatToRawIntBits2;
                eventTime = eventTime2;
                jFloatToRawIntBits = j10;
                z10 = false;
            }
            int i13 = pointerCount;
            arrayList.add(new f(j11, eventTime2, j10, z12, motionEvent.getPressure(i11), eventTime, jFloatToRawIntBits, z10, null));
            i11++;
            pointerCount = i13;
            actionIndex = i12;
        }
        return new a(arrayList, c(actionMasked), i10, motionEvent, null);
    }

    public static c b(MotionEvent motionEvent, int i10, MotionEvent motionEvent2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            d.f118511b.getClass();
            i10 = d.f118512c;
        }
        if ((i11 & 4) != 0) {
            motionEvent2 = null;
        }
        return a(motionEvent, i10, motionEvent2);
    }

    public static final int c(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    e.f118516b.getClass();
                    return e.f118520f;
                }
                if (i10 != 5) {
                    if (i10 != 6) {
                        e.f118516b.getClass();
                        return e.f118517c;
                    }
                }
            }
            e.f118516b.getClass();
            return e.f118519e;
        }
        e.f118516b.getClass();
        return e.f118518d;
    }

    @l
    public static final MotionEvent d(@l c cVar) {
        Intrinsics.n(cVar, "null cannot be cast to non-null type androidx.compose.ui.input.indirect.AndroidIndirectPointerEvent");
        return ((a) cVar).d();
    }

    public static final int e(@l MotionEvent motionEvent) {
        if (!motionEvent.isFromSource(2097152)) {
            throw new IllegalArgumentException("MotionEvent must be a touch navigation source");
        }
        InputDevice device = motionEvent.getDevice();
        if (device != null) {
            InputDevice.MotionRange motionRange = device.getMotionRange(0);
            InputDevice.MotionRange motionRange2 = device.getMotionRange(1);
            if (motionRange != null && motionRange2 == null) {
                d.f118511b.getClass();
                return d.f118513d;
            }
            if (motionRange2 != null && motionRange == null) {
                d.f118511b.getClass();
                return d.f118514e;
            }
            if (motionRange != null && motionRange2 != null) {
                float range = motionRange.getRange();
                float range2 = motionRange2.getRange();
                if (range > range2 && (range2 == 0.0f || range / range2 >= f118510a)) {
                    d.f118511b.getClass();
                    return d.f118513d;
                }
                if (range2 > range && (range == 0.0f || range2 / range >= f118510a)) {
                    d.f118511b.getClass();
                    return d.f118514e;
                }
            }
        }
        d.f118511b.getClass();
        return d.f118512c;
    }
}