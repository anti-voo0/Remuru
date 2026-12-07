package androidx.compose.foundation.text.input;

import androidx.compose.ui.text.t4;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextFieldCharSequence.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0003*\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b*\u0018\b\u0000\u0010\u000b\"\b\u0012\u0004\u0012\u00020\n0\t2\b\u0012\u0004\u0012\u00020\n0\t¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/text/input/m;", "", "maxChars", "", "c", "(Landroidx/compose/foundation/text/input/m;I)Ljava/lang/CharSequence;", "b", "a", "(Landroidx/compose/foundation/text/input/m;)Ljava/lang/CharSequence;", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/f$a;", "PlacedAnnotation", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldCharSequence.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldCharSequence.kt\nandroidx/compose/foundation/text/input/TextFieldCharSequenceKt\n+ 2 MathUtils.kt\nandroidx/compose/foundation/text/input/internal/MathUtilsKt\n*L\n1#1,184:1\n32#2,4:185\n25#2,3:189\n*S KotlinDebug\n*F\n+ 1 TextFieldCharSequence.kt\nandroidx/compose/foundation/text/input/TextFieldCharSequenceKt\n*L\n169#1:185,4\n179#1:189,3\n*E\n"})
public final class n {
    @qd.l
    public static final CharSequence a(@qd.l m mVar) {
        return mVar.subSequence(t4.l(mVar.h()), t4.k(mVar.h()));
    }

    @qd.l
    public static final CharSequence b(@qd.l m mVar, int i10) {
        int iK = t4.k(mVar.h());
        int iK2 = t4.k(mVar.h());
        int length = iK2 + i10;
        if (((i10 ^ length) & (iK2 ^ length)) < 0) {
            length = mVar.length();
        }
        return mVar.subSequence(iK, Math.min(length, mVar.length()));
    }

    @qd.l
    public static final CharSequence c(@qd.l m mVar, int i10) {
        int iL = t4.l(mVar.h());
        int i11 = iL - i10;
        if (((i10 ^ iL) & (iL ^ i11)) < 0) {
            i11 = 0;
        }
        return mVar.subSequence(Math.max(0, i11), t4.l(mVar.h()));
    }
}