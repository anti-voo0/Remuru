package androidx.compose.ui.platform;

import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WindowInfo.kt */
/* JADX INFO: loaded from: classes2.dex */
@a9
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/platform/s5;", "", "", "d", "()Z", "isWindowFocused", "Landroidx/compose/ui/input/pointer/s0;", "b", "()I", "keyboardModifiers", "Landroidx/compose/ui/unit/v;", "c", "()J", "containerSize", "Landroidx/compose/ui/unit/m;", "a", "containerDpSize", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWindowInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInfo.kt\nandroidx/compose/ui/platform/WindowInfo\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,94:1\n30#2:95\n80#3:96\n*S KotlinDebug\n*F\n+ 1 WindowInfo.kt\nandroidx/compose/ui/platform/WindowInfo\n*L\n51#1:95\n51#1:96\n*E\n"})
public interface s5 {
    default long a() {
        androidx.compose.ui.unit.m.f37250b.getClass();
        return androidx.compose.ui.unit.m.f37252d;
    }

    default int b() {
        t5.f35685d.getClass();
        return ((androidx.compose.ui.input.pointer.s0) t5.f35687f.getValue()).g();
    }

    default long c() {
        long j10 = Integer.MIN_VALUE;
        return (j10 & 4294967295L) | (j10 << 32);
    }

    boolean d();
}