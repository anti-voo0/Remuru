package androidx.compose.ui.platform;

import android.view.MotionEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidComposeView.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/platform/w2;", "", "<init>", "()V", "Landroid/view/MotionEvent;", "event", "", "index", "", "a", "(Landroid/view/MotionEvent;I)Z", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.x0(29)
@SourceDebugExtension({"SMAP\nAndroidComposeView.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidComposeView.android.kt\nandroidx/compose/ui/platform/MotionEventVerifierApi29\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,4174:1\n139#2:4175\n*S KotlinDebug\n*F\n+ 1 AndroidComposeView.android.kt\nandroidx/compose/ui/platform/MotionEventVerifierApi29\n*L\n3969#1:4175\n*E\n"})
final class w2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final w2 f35745a = new w2();

    private w2() {
    }

    @androidx.annotation.u
    public final boolean a(@qd.l MotionEvent motionEvent, int i10) {
        return (Float.floatToRawIntBits(androidx.compose.ui.input.pointer.k.a(motionEvent, i10)) & Integer.MAX_VALUE) < 2139095040 && (Float.floatToRawIntBits(androidx.compose.ui.input.pointer.l.a(motionEvent, i10)) & Integer.MAX_VALUE) < 2139095040;
    }
}