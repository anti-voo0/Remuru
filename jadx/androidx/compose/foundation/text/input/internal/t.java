package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.input.internal.s;
import androidx.compose.runtime.a9;
import kotlin.Metadata;

/* JADX INFO: compiled from: CodepointTransformation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\u000b\u001a\u00020\n*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/foundation/text/input/internal/s$a;", "", "character", "Landroidx/compose/foundation/text/input/internal/s;", "a", "(Landroidx/compose/foundation/text/input/internal/s$a;C)Landroidx/compose/foundation/text/input/internal/s;", "Landroidx/compose/foundation/text/input/m;", "codepointTransformation", "Landroidx/compose/foundation/text/input/internal/n4;", "offsetMappingCalculator", "", "b", "(Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/internal/s;Landroidx/compose/foundation/text/input/internal/n4;)Ljava/lang/CharSequence;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class t {
    @a9
    @qd.l
    public static final s a(@qd.l s.a aVar, char c10) {
        return new k4(c10);
    }

    @qd.l
    public static final CharSequence b(@qd.l androidx.compose.foundation.text.input.m mVar, @qd.l s sVar, @qd.l n4 n4Var) {
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        boolean z10 = false;
        int i11 = 0;
        while (i10 < mVar.length()) {
            int iCodePointAt = Character.codePointAt(mVar, i10);
            int iA = sVar.a(i11, iCodePointAt);
            int iCharCount = Character.charCount(iCodePointAt);
            if (iA != iCodePointAt) {
                n4Var.e(sb2.length(), sb2.length() + iCharCount, Character.charCount(iA));
                z10 = true;
            }
            sb2.appendCodePoint(iA);
            i10 += iCharCount;
            i11++;
        }
        return z10 ? sb2.toString() : mVar;
    }
}