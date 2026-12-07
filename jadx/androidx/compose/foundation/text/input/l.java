package androidx.compose.foundation.text.input;

import androidx.compose.foundation.text.input.k;
import androidx.compose.foundation.w2;
import androidx.compose.ui.text.t4;
import androidx.compose.ui.text.u4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: TextFieldBuffer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\b\t\u001a/\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\r\u001a\u00020\f*\u00020\b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e\u001a!\u0010\u0011\u001a\u00020\f*\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0011\u0010\u0013\u001a\u00020\f*\u00020\b¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0011\u0010\u0015\u001a\u00020\f*\u00020\b¢\u0006\u0004\b\u0015\u0010\u0014\u001aL\u0010\u001c\u001a\u00020\f*\u00020\u001626\u0010\u001b\u001a2\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u0001\u0012\u0004\u0012\u00020\f0\u0017H\u0087\b¢\u0006\u0004\b\u001c\u0010\u001d\u001aL\u0010\u001e\u001a\u00020\f*\u00020\u001626\u0010\u001b\u001a2\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u0001\u0012\u0004\u0012\u00020\f0\u0017H\u0087\b¢\u0006\u0004\b\u001e\u0010\u001d\u001a\u0082\u0001\u0010&\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u001f2\u0006\u0010\u0011\u001a\u00020\u001f2`\u0010%\u001a\\\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(!\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\"\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\f0 H\u0080\b¢\u0006\u0004\b&\u0010'\u001a%\u0010(\u001a\u00020\f*\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u0002H\u0000¢\u0006\u0004\b(\u0010\u0012¨\u0006)"}, d2 = {"Landroidx/compose/ui/text/t4;", "originalRange", "", "replaceStart", "replaceEnd", "insertedTextLength", "a", "(JIII)J", "Landroidx/compose/foundation/text/input/k;", "index", "", "text", "", "f", "(Landroidx/compose/foundation/text/input/k;ILjava/lang/String;)V", "start", "end", "b", "(Landroidx/compose/foundation/text/input/k;II)V", "g", "(Landroidx/compose/foundation/text/input/k;)V", "h", "Landroidx/compose/foundation/text/input/k$a;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "range", "block", "d", "(Landroidx/compose/foundation/text/input/k$a;Lkotlin/jvm/functions/Function2;)V", "e", "", "Lkotlin/Function4;", "aPrefixStart", "aSuffixStart", "bPrefixStart", "bSuffixStart", "onFound", "c", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function4;)V", "i", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class l {
    public static final long a(long j10, int i10, int i11, int i12) {
        int i13;
        int iL = t4.l(j10);
        int iK = t4.k(j10);
        if (iK < i10) {
            return j10;
        }
        if (iL <= i10 && i11 <= iK) {
            i13 = i12 - (i11 - i10);
            if (iL == iK) {
            }
            i10 = iK + i13;
            return u4.b(iL, i10);
        }
        if (iL > i10 && iK < i11) {
            i10 += i12;
            iL = i10;
        } else if (iL >= i11) {
            i13 = i12 - (i11 - i10);
        } else if (i10 < iL) {
            iL = i10 + i12;
            i10 = (i12 - (i11 - i10)) + iK;
        }
        return u4.b(iL, i10);
        iL += i13;
        i10 = iK + i13;
        return u4.b(iL, i10);
    }

    public static final void b(@qd.l k kVar, int i10, int i11) {
        kVar.getClass();
        kVar.D(i10, i11, "", 0, "".length());
    }

    public static final void c(@qd.l CharSequence charSequence, @qd.l CharSequence charSequence2, @qd.l Function4<? super Integer, ? super Integer, ? super Integer, ? super Integer, Unit> function4) {
        int i10;
        int length = charSequence.length();
        int length2 = charSequence2.length();
        int i11 = 0;
        if (charSequence.length() <= 0 || charSequence2.length() <= 0) {
            i10 = 0;
        } else {
            int i12 = 0;
            i10 = 0;
            boolean z10 = false;
            while (true) {
                if (i11 == 0) {
                    if (charSequence.charAt(i12) == charSequence2.charAt(i10)) {
                        i12++;
                        i10++;
                    } else {
                        i11 = 1;
                    }
                }
                if (!z10) {
                    if (charSequence.charAt(length - 1) == charSequence2.charAt(length2 - 1)) {
                        length--;
                        length2--;
                    } else {
                        z10 = true;
                    }
                }
                if (i12 >= length || i10 >= length2 || (i11 != 0 && z10)) {
                    break;
                }
            }
            i11 = i12;
        }
        if (i11 < length || i10 < length2) {
            function4.H(Integer.valueOf(i11), Integer.valueOf(length), Integer.valueOf(i10), Integer.valueOf(length2));
        }
    }

    @w2
    public static final void d(@qd.l k.a aVar, @qd.l Function2<? super t4, ? super t4, Unit> function2) {
        for (int i10 = 0; i10 < aVar.a(); i10++) {
            function2.invoke(t4.b(aVar.c(i10)), t4.b(aVar.b(i10)));
        }
    }

    @w2
    public static final void e(@qd.l k.a aVar, @qd.l Function2<? super t4, ? super t4, Unit> function2) {
        for (int iA = aVar.a() - 1; iA >= 0; iA--) {
            function2.invoke(t4.b(aVar.c(iA)), t4.b(aVar.b(iA)));
        }
    }

    public static final void f(@qd.l k kVar, int i10, @qd.l String str) {
        kVar.C(i10, i10, str);
    }

    public static final void g(@qd.l k kVar) {
        kVar.B(kVar.r());
    }

    public static final void h(@qd.l k kVar) {
        kVar.O(u4.b(0, kVar.r()));
    }

    public static final void i(@qd.l k kVar, int i10, int i11) {
        kVar.O(u4.b(RangesKt.I(i10, 0, kVar.r()), RangesKt.I(i11, 0, kVar.r())));
    }

    public static /* synthetic */ void j(k kVar, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = i10;
        }
        i(kVar, i10, i11);
    }
}