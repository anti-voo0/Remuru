package androidx.compose.foundation.text.selection;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SelectionRegistrarImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a/\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lo0/g;", "boxATopLeft", "boxABottomRight", "boxBTopLeft", "boxBBottomRight", "", "a", "(JJJJ)Z", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelectionRegistrarImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionRegistrarImpl.kt\nandroidx/compose/foundation/text/selection/SelectionRegistrarImplKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,300:1\n69#2:301\n65#2:304\n69#2:307\n65#2:310\n69#2:313\n69#2:316\n65#2:319\n65#2:322\n70#3:302\n60#3:305\n70#3:308\n60#3:311\n70#3:314\n70#3:317\n60#3:320\n60#3:323\n23#4:303\n23#4:306\n23#4:309\n23#4:312\n23#4:315\n23#4:318\n23#4:321\n23#4:324\n*S KotlinDebug\n*F\n+ 1 SelectionRegistrarImpl.kt\nandroidx/compose/foundation/text/selection/SelectionRegistrarImplKt\n*L\n271#1:301\n272#1:304\n274#1:307\n275#1:310\n279#1:313\n280#1:316\n284#1:319\n285#1:322\n271#1:302\n272#1:305\n274#1:308\n275#1:311\n279#1:314\n280#1:317\n284#1:320\n285#1:323\n271#1:303\n272#1:306\n274#1:309\n275#1:312\n279#1:315\n280#1:318\n284#1:321\n285#1:324\n*E\n"})
public final class c4 {
    public static final boolean a(long j10, long j11, long j12, long j13) {
        int i10 = (int) (j11 & 4294967295L);
        int i11 = (int) (j10 & 4294967295L);
        float fIntBitsToFloat = Float.intBitsToFloat(i10) - Float.intBitsToFloat(i11);
        int i12 = (int) (j11 >> 32);
        int i13 = (int) (j10 >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i12) - Float.intBitsToFloat(i13);
        int i14 = (int) (j13 & 4294967295L);
        int i15 = (int) (4294967295L & j12);
        float fIntBitsToFloat3 = Float.intBitsToFloat(i14) - Float.intBitsToFloat(i15);
        int i16 = (int) (j13 >> 32);
        int i17 = (int) (j12 >> 32);
        float fIntBitsToFloat4 = Float.intBitsToFloat(i16) - Float.intBitsToFloat(i17);
        float fMax = Math.max(0.0f, Math.min(Float.intBitsToFloat(i10), Float.intBitsToFloat(i14)) - Math.max(Float.intBitsToFloat(i11), Float.intBitsToFloat(i15)));
        float fMax2 = Math.max(0.0f, Math.min(Float.intBitsToFloat(i12), Float.intBitsToFloat(i16)) - Math.max(Float.intBitsToFloat(i13), Float.intBitsToFloat(i17)));
        return ((fMax > (fIntBitsToFloat * 0.5f) ? 1 : (fMax == (fIntBitsToFloat * 0.5f) ? 0 : -1)) >= 0 || (fMax > (fIntBitsToFloat3 * 0.5f) ? 1 : (fMax == (fIntBitsToFloat3 * 0.5f) ? 0 : -1)) >= 0) && ((fMax2 > (fIntBitsToFloat2 * 0.5f) ? 1 : (fMax2 == (fIntBitsToFloat2 * 0.5f) ? 0 : -1)) < 0 && (fMax2 > (fIntBitsToFloat4 * 0.5f) ? 1 : (fMax2 == (fIntBitsToFloat4 * 0.5f) ? 0 : -1)) < 0);
    }
}