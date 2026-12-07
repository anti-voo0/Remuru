package androidx.compose.ui.input.pointer;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PointerInputEventProcessor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a'\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0014\u0010\b\u001a\u00020\u0007*\u00020\u0000H\u0082\b¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "dispatchedToAPointerInputModifier", "anyMovementConsumed", "anyChangeConsumed", "Landroidx/compose/ui/input/pointer/v0;", "a", "(ZZZ)I", "", "b", "(Z)I", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPointerInputEventProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointerInputEventProcessor.kt\nandroidx/compose/ui/input/pointer/PointerInputEventProcessorKt\n*L\n1#1,290:1\n289#1:291\n289#1:292\n289#1:293\n*S KotlinDebug\n*F\n+ 1 PointerInputEventProcessor.kt\nandroidx/compose/ui/input/pointer/PointerInputEventProcessorKt\n*L\n283#1:291\n284#1:292\n285#1:293\n*E\n"})
public final class k0 {
    public static final int a(boolean z10, boolean z11, boolean z12) {
        return (z10 ? 1 : 0) | ((z11 ? 1 : 0) << 1) | ((z12 ? 1 : 0) << 2);
    }

    private static final int b(boolean z10) {
        return z10 ? 1 : 0;
    }
}