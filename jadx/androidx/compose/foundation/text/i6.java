package androidx.compose.foundation.text;

import java.text.BreakIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: StringHelpers.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a#\u0010\b\u001a\u00020\u0001*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\b\u0010\t\u001a#\u0010\n\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"", "", "index", "d", "(Ljava/lang/String;I)I", "c", "", "ifNotFound", "a", "(Ljava/lang/CharSequence;II)I", "b", "(Ljava/lang/String;II)I", "Landroidx/emoji2/text/g;", "e", "()Landroidx/emoji2/text/g;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStringHelpers.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringHelpers.android.kt\nandroidx/compose/foundation/text/StringHelpers_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,65:1\n1#2:66\n*E\n"})
public final class i6 {
    private static final int a(CharSequence charSequence, int i10, int i11) {
        return i10 <= 0 ? i11 : Character.offsetByCodePoints(charSequence, i10, -1);
    }

    public static final int b(@qd.l String str, int i10, int i11) {
        if (i10 <= 0) {
            return i11;
        }
        androidx.emoji2.text.g gVarE = e();
        if (gVarE == null) {
            return a(str, i10, i11);
        }
        int iH = gVarE.h(str, i10 - 1);
        return iH < 0 ? a(str, i10, i11) : iH;
    }

    public static final int c(@qd.l String str, int i10) {
        androidx.emoji2.text.g gVarE = e();
        Integer num = null;
        if (gVarE != null) {
            int iE = gVarE.e(str, i10);
            Integer numValueOf = Integer.valueOf(iE);
            if (iE != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.following(i10);
    }

    public static final int d(@qd.l String str, int i10) {
        androidx.emoji2.text.g gVarE = e();
        Integer num = null;
        if (gVarE != null) {
            int iH = gVarE.h(str, Math.max(0, i10 - 1));
            Integer numValueOf = Integer.valueOf(iH);
            if (iH != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.preceding(i10);
    }

    private static final androidx.emoji2.text.g e() {
        if (androidx.emoji2.text.g.q()) {
            androidx.emoji2.text.g gVarC = androidx.emoji2.text.g.c();
            if (gVarC.i() == 1) {
                return gVarC;
            }
        }
        return null;
    }
}