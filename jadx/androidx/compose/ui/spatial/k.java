package androidx.compose.ui.spatial;

import androidx.compose.ui.unit.r;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RectManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0014\u0010\u0005\u001a\u00020\u0001*\u00020\u0004H\u0080\b¢\u0006\u0004\b\u0005\u0010\u0006\"\u0018\u0010\n\u001a\u00020\u0004*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\"\u001f\u0010\u000f\u001a\u00020\u0004*\u00020\u00018Â\u0002X\u0082\u0004¢\u0006\f\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f\"\u001f\u0010\u0012\u001a\u00020\u0004*\u00020\u00018Â\u0002X\u0082\u0004¢\u0006\f\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0010\u0010\f¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/graphics/v3;", "", "c", "([F)I", "", "i", "(Z)I", "Landroidx/compose/ui/unit/r;", "h", "(J)Z", "isSet", "f", "(I)Z", "g", "(I)V", "isIdentity", "d", "e", "hasNonTranslationComponents", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRectManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RectManager.kt\nandroidx/compose/ui/spatial/RectManagerKt\n*L\n1#1,730:1\n703#1:731\n*S KotlinDebug\n*F\n+ 1 RectManager.kt\nandroidx/compose/ui/spatial/RectManagerKt\n*L\n692#1:731\n*E\n"})
public final class k {
    /* JADX INFO: Access modifiers changed from: private */
    public static final int c(float[] fArr) {
        int i10 = 0;
        if (fArr.length < 16) {
            return 0;
        }
        int i11 = (fArr[0] == 1.0f && fArr[1] == 0.0f && fArr[2] == 0.0f && fArr[4] == 0.0f && fArr[5] == 1.0f && fArr[6] == 0.0f && fArr[8] == 0.0f && fArr[9] == 0.0f && fArr[10] == 1.0f) ? 1 : 0;
        if (fArr[12] == 0.0f && fArr[13] == 0.0f && fArr[14] == 0.0f && fArr[15] == 1.0f) {
            i10 = 1;
        }
        return (i11 << 1) | i10;
    }

    private static final boolean d(int i10) {
        return (i10 & 2) == 0;
    }

    private static /* synthetic */ void e(int i10) {
    }

    private static final boolean f(int i10) {
        return i10 == 3;
    }

    private static /* synthetic */ void g(int i10) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(long j10) {
        r.f37255b.getClass();
        return !r.k(j10, r.f37257d);
    }

    public static final int i(boolean z10) {
        return z10 ? 1 : 0;
    }
}