package androidx.compose.ui.text.android.selection;

import androidx.camera.camera2.internal.o3;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.text.android.d0;
import java.lang.Character;
import java.text.BreakIterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: WordIterator.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000  2\u00020\u0001:\u0001\u0018B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0013J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u0013J\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u0013J\u0015\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010\u001dJ\u0015\u0010 \u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b \u0010\u001dJ\u0015\u0010!\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b!\u0010\u001dJ\u0015\u0010\"\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010\u001dJ\u0015\u0010#\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b#\u0010\u0013J\u0015\u0010$\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b$\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010(R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010(R\u0014\u0010+\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010*¨\u0006,"}, d2 = {"Landroidx/compose/ui/text/android/selection/i;", "", "", "charSequence", "", "start", "end", "Ljava/util/Locale;", "locale", "<init>", "(Ljava/lang/CharSequence;IILjava/util/Locale;)V", "offset", "", "getPrevWordBeginningOnTwoWordsBoundary", "b", "(IZ)I", "getNextWordEndOnTwoWordBoundary", "d", "p", "(I)Z", "o", "i", "m", "", "a", "(I)V", "k", "l", "q", "(I)I", "r", "f", "e", "g", "h", "j", "n", "Ljava/lang/CharSequence;", "c", "()Ljava/lang/CharSequence;", "I", "Ljava/text/BreakIterator;", "Ljava/text/BreakIterator;", "iterator", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nWordIterator.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WordIterator.android.kt\nandroidx/compose/ui/text/android/selection/WordIterator\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n*L\n1#1,377:1\n118#2,4:378\n118#2,4:382\n118#2,4:386\n*S KotlinDebug\n*F\n+ 1 WordIterator.android.kt\nandroidx/compose/ui/text/android/selection/WordIterator\n*L\n44#1:378,4\n47#1:382,4\n323#1:386,4\n*E\n"})
public final class i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    public static final a f36288e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f36289f = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f36290g = 50;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final CharSequence f36291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f36292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f36293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final BreakIterator f36294d;

    /* JADX INFO: compiled from: WordIterator.android.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/text/android/selection/i$a;", "", "<init>", "()V", "", "cp", "", "a", "(I)Z", "WINDOW_WIDTH", "I", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final boolean a(int i10) {
            int type = Character.getType(i10);
            return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public i(@l CharSequence charSequence, int i10, int i11, @m Locale locale) {
        this.f36291a = charSequence;
        if (!(i10 >= 0 && i10 <= charSequence.length())) {
            z0.a.e("input start index is outside the CharSequence");
        }
        if (!(i11 >= 0 && i11 <= charSequence.length())) {
            z0.a.e("input end index is outside the CharSequence");
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
        this.f36294d = wordInstance;
        this.f36292b = Math.max(0, i10 - 50);
        this.f36293c = Math.min(charSequence.length(), i11 + 50);
        wordInstance.setText(new d0(charSequence, i10, i11));
    }

    private final void a(int i10) {
        int i11 = this.f36292b;
        boolean z10 = false;
        if (i10 <= this.f36293c && i11 <= i10) {
            z10 = true;
        }
        if (z10) {
            return;
        }
        StringBuilder sbA = o3.a("Invalid offset: ", i10, ". Valid range is [");
        sbA.append(this.f36292b);
        sbA.append(" , ");
        sbA.append(this.f36293c);
        sbA.append(']');
        z0.a.e(sbA.toString());
    }

    private final int b(int i10, boolean z10) {
        a(i10);
        if (m(i10)) {
            return (!k(i10) || (i(i10) && z10)) ? r(i10) : i10;
        }
        if (i(i10)) {
            return r(i10);
        }
        return -1;
    }

    private final int d(int i10, boolean z10) {
        a(i10);
        if (i(i10)) {
            return (!k(i10) || (m(i10) && z10)) ? q(i10) : i10;
        }
        if (m(i10)) {
            return q(i10);
        }
        return -1;
    }

    private final boolean i(int i10) {
        int i11 = this.f36292b + 1;
        if (i10 > this.f36293c || i11 > i10) {
            return false;
        }
        if (!Character.isLetterOrDigit(Character.codePointBefore(this.f36291a, i10))) {
            int i12 = i10 - 1;
            if (!Character.isSurrogate(this.f36291a.charAt(i12))) {
                if (!androidx.emoji2.text.g.q()) {
                    return false;
                }
                androidx.emoji2.text.g gVarC = androidx.emoji2.text.g.c();
                if (gVarC.i() != 1 || gVarC.h(this.f36291a, i12) == -1) {
                    return false;
                }
            }
        }
        return true;
    }

    private final boolean k(int i10) {
        a(i10);
        if (!this.f36294d.isBoundary(i10)) {
            return false;
        }
        if (m(i10) && m(i10 - 1) && m(i10 + 1)) {
            return false;
        }
        return i10 <= 0 || i10 >= this.f36291a.length() - 1 || !(l(i10) || l(i10 + 1));
    }

    private final boolean l(int i10) {
        int i11 = i10 - 1;
        Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(this.f36291a.charAt(i11));
        Character.UnicodeBlock unicodeBlock = Character.UnicodeBlock.HIRAGANA;
        if (Intrinsics.g(unicodeBlockOf, unicodeBlock) && Intrinsics.g(Character.UnicodeBlock.of(this.f36291a.charAt(i10)), Character.UnicodeBlock.KATAKANA)) {
            return true;
        }
        return Intrinsics.g(Character.UnicodeBlock.of(this.f36291a.charAt(i10)), unicodeBlock) && Intrinsics.g(Character.UnicodeBlock.of(this.f36291a.charAt(i11)), Character.UnicodeBlock.KATAKANA);
    }

    private final boolean m(int i10) {
        int i11 = this.f36292b;
        if (i10 >= this.f36293c || i11 > i10) {
            return false;
        }
        if (!Character.isLetterOrDigit(Character.codePointAt(this.f36291a, i10)) && !Character.isSurrogate(this.f36291a.charAt(i10))) {
            if (!androidx.emoji2.text.g.q()) {
                return false;
            }
            androidx.emoji2.text.g gVarC = androidx.emoji2.text.g.c();
            if (gVarC.i() != 1 || gVarC.h(this.f36291a, i10) == -1) {
                return false;
            }
        }
        return true;
    }

    private final boolean o(int i10) {
        return !n(i10) && j(i10);
    }

    private final boolean p(int i10) {
        return n(i10) && !j(i10);
    }

    @l
    public final CharSequence c() {
        return this.f36291a;
    }

    public final int e(int i10) {
        return d(i10, true);
    }

    public final int f(int i10) {
        return b(i10, true);
    }

    public final int g(int i10) {
        a(i10);
        while (i10 != -1 && !p(i10)) {
            i10 = r(i10);
        }
        return i10;
    }

    public final int h(int i10) {
        a(i10);
        while (i10 != -1 && !o(i10)) {
            i10 = q(i10);
        }
        return i10;
    }

    public final boolean j(int i10) {
        int i11 = this.f36292b + 1;
        if (i10 > this.f36293c || i11 > i10) {
            return false;
        }
        return f36288e.a(Character.codePointBefore(this.f36291a, i10));
    }

    public final boolean n(int i10) {
        int i11 = this.f36292b;
        if (i10 >= this.f36293c || i11 > i10) {
            return false;
        }
        return f36288e.a(Character.codePointAt(this.f36291a, i10));
    }

    public final int q(int i10) {
        a(i10);
        int iFollowing = this.f36294d.following(i10);
        return (m(iFollowing + (-1)) && m(iFollowing) && !l(iFollowing)) ? q(iFollowing) : iFollowing;
    }

    public final int r(int i10) {
        a(i10);
        int iPreceding = this.f36294d.preceding(i10);
        return (m(iPreceding) && i(iPreceding) && !l(iPreceding)) ? r(iPreceding) : iPreceding;
    }
}