package com.google.common.base;

import java.util.Arrays;
import java.util.BitSet;

/* JADX INFO: compiled from: CharMatcher.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.b(emulated = true)
@com.google.common.base.k
public abstract class e implements k0<Character> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f81839a = 65536;

    /* JADX INFO: compiled from: CharMatcher.java */
    class a extends x {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f81840c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ e f81841d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(final e this$0, e original, final String val$description) {
            super(original);
            this.f81840c = val$description;
            this.f81841d = this$0;
        }

        @Override // com.google.common.base.e.w, com.google.common.base.e
        public String toString() {
            return this.f81840c;
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static class a0 extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f81842b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final char[] f81843c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final char[] f81844d;

        a0(String description, char[] rangeStarts, char[] rangeEnds) {
            this.f81842b = description;
            this.f81843c = rangeStarts;
            this.f81844d = rangeEnds;
            j0.d(rangeStarts.length == rangeEnds.length);
            int i10 = 0;
            while (i10 < rangeStarts.length) {
                j0.d(rangeStarts[i10] <= rangeEnds[i10]);
                int i11 = i10 + 1;
                if (i11 < rangeStarts.length) {
                    j0.d(rangeEnds[i10] < rangeStarts[i11]);
                }
                i10 = i11;
            }
        }

        @Override // com.google.common.base.e
        public boolean B(char c10) {
            int iBinarySearch = Arrays.binarySearch(this.f81843c, c10);
            if (iBinarySearch >= 0) {
                return true;
            }
            int i10 = (~iBinarySearch) - 1;
            return i10 >= 0 && c10 <= this.f81844d[i10];
        }

        @Override // com.google.common.base.e, com.google.common.base.k0
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character character) {
            return super.apply(character);
        }

        @Override // com.google.common.base.e
        public String toString() {
            return this.f81842b;
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class b extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final e f81845b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final e f81846c;

        b(e a10, e b10) {
            a10.getClass();
            this.f81845b = a10;
            b10.getClass();
            this.f81846c = b10;
        }

        @Override // com.google.common.base.e
        public boolean B(char c10) {
            return this.f81845b.B(c10) && this.f81846c.B(c10);
        }

        @Override // com.google.common.base.e
        @com.google.common.annotations.c
        void Q(BitSet table) {
            BitSet bitSet = new BitSet();
            this.f81845b.Q(bitSet);
            BitSet bitSet2 = new BitSet();
            this.f81846c.Q(bitSet2);
            bitSet.and(bitSet2);
            table.or(bitSet);
        }

        @Override // com.google.common.base.e, com.google.common.base.k0
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character character) {
            return apply(character);
        }

        @Override // com.google.common.base.e
        public String toString() {
            return "CharMatcher.and(" + this.f81845b + ", " + this.f81846c + ")";
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class b0 extends a0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final e f81847e = new b0();

        private b0() {
            super("CharMatcher.singleWidth()", "\u0000־א׳\u0600ݐ\u0e00Ḁ℀ﭐﹰ｡".toCharArray(), "ӹ־ת״ۿݿ\u0e7f₯℺﷿\ufeffￜ".toCharArray());
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class c extends v {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final e f81848c = new c();

        private c() {
            super("CharMatcher.any()");
        }

        @Override // com.google.common.base.e
        public int A(CharSequence sequence) {
            return sequence.length() - 1;
        }

        @Override // com.google.common.base.e
        public boolean B(char c10) {
            return true;
        }

        @Override // com.google.common.base.e
        public boolean C(CharSequence sequence) {
            sequence.getClass();
            return true;
        }

        @Override // com.google.common.base.e
        public boolean E(CharSequence sequence) {
            return sequence.length() == 0;
        }

        @Override // com.google.common.base.e.i, com.google.common.base.e
        public e F() {
            return y.f81877c;
        }

        @Override // com.google.common.base.e
        public e I(e other) {
            other.getClass();
            return this;
        }

        @Override // com.google.common.base.e
        public String M(CharSequence sequence) {
            sequence.getClass();
            return "";
        }

        @Override // com.google.common.base.e
        public String N(CharSequence sequence, char replacement) {
            char[] cArr = new char[sequence.length()];
            Arrays.fill(cArr, replacement);
            return new String(cArr);
        }

        @Override // com.google.common.base.e
        public String O(CharSequence sequence, CharSequence replacement) {
            StringBuilder sb2 = new StringBuilder(replacement.length() * sequence.length());
            for (int i10 = 0; i10 < sequence.length(); i10++) {
                sb2.append(replacement);
            }
            return sb2.toString();
        }

        @Override // com.google.common.base.e
        public String U(CharSequence sequence) {
            sequence.getClass();
            return "";
        }

        @Override // com.google.common.base.e
        public e b(e other) {
            other.getClass();
            return other;
        }

        @Override // com.google.common.base.e
        public String h(CharSequence sequence, char replacement) {
            return sequence.length() == 0 ? "" : String.valueOf(replacement);
        }

        @Override // com.google.common.base.e
        public int i(CharSequence sequence) {
            return sequence.length();
        }

        @Override // com.google.common.base.e
        public int n(CharSequence sequence) {
            return sequence.length() == 0 ? -1 : 0;
        }

        @Override // com.google.common.base.e
        public int o(CharSequence sequence, int start) {
            int length = sequence.length();
            j0.d0(start, length);
            if (start == length) {
                return -1;
            }
            return start;
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    @com.google.common.annotations.e
    static final class c0 extends v {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final int f81850d = 1682554634;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final String f81849c = "\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final int f81851e = Integer.numberOfLeadingZeros(31);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final e f81852f = new c0();

        c0() {
            super("CharMatcher.whitespace()");
        }

        @Override // com.google.common.base.e
        public boolean B(char c10) {
            return "\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".charAt((f81850d * c10) >>> f81851e) == c10;
        }

        @Override // com.google.common.base.e
        @com.google.common.annotations.c
        void Q(BitSet table) {
            for (int i10 = 0; i10 < 32; i10++) {
                table.set("\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".charAt(i10));
            }
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class d extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final char[] f81853b;

        public d(CharSequence chars) {
            char[] charArray = chars.toString().toCharArray();
            this.f81853b = charArray;
            Arrays.sort(charArray);
        }

        @Override // com.google.common.base.e
        public boolean B(char c10) {
            return Arrays.binarySearch(this.f81853b, c10) >= 0;
        }

        @Override // com.google.common.base.e
        @com.google.common.annotations.c
        void Q(BitSet table) {
            for (char c10 : this.f81853b) {
                table.set(c10);
            }
        }

        @Override // com.google.common.base.e, com.google.common.base.k0
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character character) {
            return apply(character);
        }

        @Override // com.google.common.base.e
        public String toString() {
            StringBuilder sb2 = new StringBuilder("CharMatcher.anyOf(\"");
            for (char c10 : this.f81853b) {
                sb2.append(e.R(c10));
            }
            sb2.append("\")");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: com.google.common.base.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class C0850e extends v {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final e f81854c = new C0850e();

        C0850e() {
            super("CharMatcher.ascii()");
        }

        @Override // com.google.common.base.e
        public boolean B(char c10) {
            return c10 <= 127;
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    @com.google.common.annotations.c
    private static final class f extends v {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final BitSet f81855c;

        /* synthetic */ f(BitSet bitSet, String str, a aVar) {
            this(bitSet, str);
        }

        @Override // com.google.common.base.e
        public boolean B(char c10) {
            return this.f81855c.get(c10);
        }

        @Override // com.google.common.base.e
        void Q(BitSet bitSet) {
            bitSet.or(this.f81855c);
        }

        private f(BitSet table, String description) {
            super(description);
            this.f81855c = table.length() + 64 < table.size() ? (BitSet) table.clone() : table;
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class g extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final e f81856b = new g();

        private g() {
        }

        @Override // com.google.common.base.e
        public boolean B(char c10) {
            if (c10 != ' ' && c10 != 133 && c10 != 5760) {
                if (c10 != 8199) {
                    if (c10 != 8287 && c10 != 12288 && c10 != 8232 && c10 != 8233) {
                        switch (c10) {
                            case '\t':
                            case '\n':
                            case 11:
                            case '\f':
                            case '\r':
                                break;
                            default:
                                if (c10 >= 8192 && c10 <= 8202) {
                                    return true;
                                }
                                break;
                        }
                    }
                }
                return false;
            }
            return true;
        }

        @Override // com.google.common.base.e, com.google.common.base.k0
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character character) {
            return apply(character);
        }

        @Override // com.google.common.base.e
        public String toString() {
            return "CharMatcher.breakingWhitespace()";
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class h extends a0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f81857e = "0٠۰߀०০੦૦୦௦౦೦൦෦๐໐༠၀႐០᠐᥆᧐᪀᪐᭐᮰᱀᱐꘠꣐꤀꧐꧰꩐꯰０";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final e f81858f = new h();

        private h() {
            super("CharMatcher.digit()", "0٠۰߀०০੦૦୦௦౦೦൦෦๐໐༠၀႐០᠐᥆᧐᪀᪐᭐᮰᱀᱐꘠꣐꤀꧐꧰꩐꯰０".toCharArray(), Y());
        }

        private static char[] Y() {
            char[] cArr = new char[37];
            for (int i10 = 0; i10 < 37; i10++) {
                cArr[i10] = (char) ("0٠۰߀०০੦૦୦௦౦೦൦෦๐໐༠၀႐០᠐᥆᧐᪀᪐᭐᮰᱀᱐꘠꣐꤀꧐꧰꩐꯰０".charAt(i10) + '\t');
            }
            return cArr;
        }

        private static char[] Z() {
            return "0٠۰߀०০੦૦୦௦౦೦൦෦๐໐༠၀႐០᠐᥆᧐᪀᪐᭐᮰᱀᱐꘠꣐꤀꧐꧰꩐꯰０".toCharArray();
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    static abstract class i extends e {
        i() {
        }

        @Override // com.google.common.base.e
        public e F() {
            return new x(this);
        }

        @Override // com.google.common.base.e
        public final e J() {
            return this;
        }

        @Override // com.google.common.base.e, com.google.common.base.k0
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character character) {
            return super.apply(character);
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class j extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final k0<? super Character> f81859b;

        j(k0<? super Character> predicate) {
            predicate.getClass();
            this.f81859b = predicate;
        }

        @Override // com.google.common.base.e
        public boolean B(char c10) {
            return this.f81859b.apply(Character.valueOf(c10));
        }

        @Override // com.google.common.base.e, com.google.common.base.k0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean apply(Character character) {
            k0<? super Character> k0Var = this.f81859b;
            character.getClass();
            return k0Var.apply(character);
        }

        @Override // com.google.common.base.e
        public String toString() {
            return "CharMatcher.forPredicate(" + this.f81859b + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CharMatcher.java */
    static final class k extends i {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final char f81860b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final char f81861c;

        k(char startInclusive, char endInclusive) {
            j0.d(endInclusive >= startInclusive);
            this.f81860b = startInclusive;
            this.f81861c = endInclusive;
        }

        @Override // com.google.common.base.e
        public boolean B(char c10) {
            return this.f81860b <= c10 && c10 <= this.f81861c;
        }

        @Override // com.google.common.base.e
        @com.google.common.annotations.c
        void Q(BitSet table) {
            table.set(this.f81860b, this.f81861c + 1);
        }

        @Override // com.google.common.base.e
        public String toString() {
            StringBuilder sb2 = new StringBuilder("CharMatcher.inRange('");
            sb2.append(e.R(this.f81860b));
            sb2.append("', '");
            return android.support.v4.media.c.a(sb2, e.R(this.f81861c), "')");
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class l extends a0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f81862e = "\u0000\u007f\u00ad\u0600\u061c\u06dd\u070f\u0890\u08e2\u1680\u180e\u2000\u2028\u205f\u2066\u3000\ud800\ufeff\ufff9";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f81863f = "  \u00ad\u0605\u061c\u06dd\u070f\u0891\u08e2\u1680\u180e\u200f \u2064\u206f\u3000\uf8ff\ufeff\ufffb";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final e f81864g = new l();

        private l() {
            super("CharMatcher.invisible()", "\u0000\u007f\u00ad\u0600\u061c\u06dd\u070f\u0890\u08e2\u1680\u180e\u2000\u2028\u205f\u2066\u3000\ud800\ufeff\ufff9".toCharArray(), "  \u00ad\u0605\u061c\u06dd\u070f\u0891\u08e2\u1680\u180e\u200f \u2064\u206f\u3000\uf8ff\ufeff\ufffb".toCharArray());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CharMatcher.java */
    static final class m extends i {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final char f81865b;

        m(char match) {
            this.f81865b = match;
        }

        @Override // com.google.common.base.e
        public boolean B(char c10) {
            return c10 == this.f81865b;
        }

        @Override // com.google.common.base.e.i, com.google.common.base.e
        public e F() {
            return new o(this.f81865b);
        }

        @Override // com.google.common.base.e
        public e I(e other) {
            return other.B(this.f81865b) ? other : new z(this, other);
        }

        @Override // com.google.common.base.e
        public String N(CharSequence sequence, char replacement) {
            return sequence.toString().replace(this.f81865b, replacement);
        }

        @Override // com.google.common.base.e
        @com.google.common.annotations.c
        void Q(BitSet table) {
            table.set(this.f81865b);
        }

        @Override // com.google.common.base.e
        public e b(e other) {
            return other.B(this.f81865b) ? this : y.f81877c;
        }

        @Override // com.google.common.base.e
        public String toString() {
            return android.support.v4.media.c.a(new StringBuilder("CharMatcher.is('"), e.R(this.f81865b), "')");
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class n extends i {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final char f81866b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final char f81867c;

        n(char match1, char match2) {
            this.f81866b = match1;
            this.f81867c = match2;
        }

        @Override // com.google.common.base.e
        public boolean B(char c10) {
            return c10 == this.f81866b || c10 == this.f81867c;
        }

        @Override // com.google.common.base.e
        @com.google.common.annotations.c
        void Q(BitSet table) {
            table.set(this.f81866b);
            table.set(this.f81867c);
        }

        @Override // com.google.common.base.e
        public String toString() {
            StringBuilder sb2 = new StringBuilder("CharMatcher.anyOf(\"");
            sb2.append(e.R(this.f81866b));
            return android.support.v4.media.c.a(sb2, e.R(this.f81867c), "\")");
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class o extends i {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final char f81868b;

        o(char match) {
            this.f81868b = match;
        }

        @Override // com.google.common.base.e
        public boolean B(char c10) {
            return c10 != this.f81868b;
        }

        @Override // com.google.common.base.e.i, com.google.common.base.e
        public e F() {
            return new m(this.f81868b);
        }

        @Override // com.google.common.base.e
        public e I(e other) {
            return other.B(this.f81868b) ? c.f81848c : this;
        }

        @Override // com.google.common.base.e
        @com.google.common.annotations.c
        void Q(BitSet table) {
            table.set(0, this.f81868b);
            table.set(this.f81868b + 1, 65536);
        }

        @Override // com.google.common.base.e
        public e b(e other) {
            return other.B(this.f81868b) ? new b(this, other) : other;
        }

        @Override // com.google.common.base.e
        public String toString() {
            return android.support.v4.media.c.a(new StringBuilder("CharMatcher.isNot('"), e.R(this.f81868b), "')");
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class p extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final e f81869b = new p();

        private p() {
        }

        @Override // com.google.common.base.e
        public boolean B(char c10) {
            return Character.isDigit(c10);
        }

        @Override // com.google.common.base.e, com.google.common.base.k0
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character character) {
            return apply(character);
        }

        @Override // com.google.common.base.e
        public String toString() {
            return "CharMatcher.javaDigit()";
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class q extends v {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final e f81870c = new q();

        private q() {
            super("CharMatcher.javaIsoControl()");
        }

        @Override // com.google.common.base.e
        public boolean B(char c10) {
            if (c10 > 31) {
                return c10 >= 127 && c10 <= 159;
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class r extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final e f81871b = new r();

        private r() {
        }

        @Override // com.google.common.base.e
        public boolean B(char c10) {
            return Character.isLetter(c10);
        }

        @Override // com.google.common.base.e, com.google.common.base.k0
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character character) {
            return apply(character);
        }

        @Override // com.google.common.base.e
        public String toString() {
            return "CharMatcher.javaLetter()";
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class s extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final e f81872b = new s();

        private s() {
        }

        @Override // com.google.common.base.e
        public boolean B(char c10) {
            return Character.isLetterOrDigit(c10);
        }

        @Override // com.google.common.base.e, com.google.common.base.k0
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character character) {
            return apply(character);
        }

        @Override // com.google.common.base.e
        public String toString() {
            return "CharMatcher.javaLetterOrDigit()";
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class t extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final e f81873b = new t();

        private t() {
        }

        @Override // com.google.common.base.e
        public boolean B(char c10) {
            return Character.isLowerCase(c10);
        }

        @Override // com.google.common.base.e, com.google.common.base.k0
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character character) {
            return apply(character);
        }

        @Override // com.google.common.base.e
        public String toString() {
            return "CharMatcher.javaLowerCase()";
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class u extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final e f81874b = new u();

        private u() {
        }

        @Override // com.google.common.base.e
        public boolean B(char c10) {
            return Character.isUpperCase(c10);
        }

        @Override // com.google.common.base.e, com.google.common.base.k0
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character character) {
            return apply(character);
        }

        @Override // com.google.common.base.e
        public String toString() {
            return "CharMatcher.javaUpperCase()";
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    static abstract class v extends i {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f81875b;

        v(String description) {
            description.getClass();
            this.f81875b = description;
        }

        @Override // com.google.common.base.e
        public final String toString() {
            return this.f81875b;
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static class w extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final e f81876b;

        w(e original) {
            original.getClass();
            this.f81876b = original;
        }

        @Override // com.google.common.base.e
        public boolean B(char c10) {
            return !this.f81876b.B(c10);
        }

        @Override // com.google.common.base.e
        public boolean C(CharSequence sequence) {
            return this.f81876b.E(sequence);
        }

        @Override // com.google.common.base.e
        public boolean E(CharSequence sequence) {
            return this.f81876b.C(sequence);
        }

        @Override // com.google.common.base.e
        public e F() {
            return this.f81876b;
        }

        @Override // com.google.common.base.e
        @com.google.common.annotations.c
        void Q(BitSet table) {
            BitSet bitSet = new BitSet();
            this.f81876b.Q(bitSet);
            bitSet.flip(0, 65536);
            table.or(bitSet);
        }

        @Override // com.google.common.base.e, com.google.common.base.k0
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character character) {
            return super.apply(character);
        }

        @Override // com.google.common.base.e
        public int i(CharSequence sequence) {
            return sequence.length() - this.f81876b.i(sequence);
        }

        @Override // com.google.common.base.e
        public String toString() {
            return this.f81876b + ".negate()";
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static class x extends w {
        x(e original) {
            super(original);
        }

        @Override // com.google.common.base.e
        public final e J() {
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CharMatcher.java */
    static final class y extends v {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final e f81877c = new y();

        private y() {
            super("CharMatcher.none()");
        }

        @Override // com.google.common.base.e
        public int A(CharSequence sequence) {
            sequence.getClass();
            return -1;
        }

        @Override // com.google.common.base.e
        public boolean B(char c10) {
            return false;
        }

        @Override // com.google.common.base.e
        public boolean C(CharSequence sequence) {
            return sequence.length() == 0;
        }

        @Override // com.google.common.base.e
        public boolean E(CharSequence sequence) {
            sequence.getClass();
            return true;
        }

        @Override // com.google.common.base.e.i, com.google.common.base.e
        public e F() {
            return c.f81848c;
        }

        @Override // com.google.common.base.e
        public e I(e other) {
            other.getClass();
            return other;
        }

        @Override // com.google.common.base.e
        public String M(CharSequence sequence) {
            return sequence.toString();
        }

        @Override // com.google.common.base.e
        public String N(CharSequence sequence, char replacement) {
            return sequence.toString();
        }

        @Override // com.google.common.base.e
        public String O(CharSequence sequence, CharSequence replacement) {
            replacement.getClass();
            return sequence.toString();
        }

        @Override // com.google.common.base.e
        public String U(CharSequence sequence) {
            return sequence.toString();
        }

        @Override // com.google.common.base.e
        public String V(CharSequence sequence) {
            return sequence.toString();
        }

        @Override // com.google.common.base.e
        public String W(CharSequence sequence) {
            return sequence.toString();
        }

        @Override // com.google.common.base.e
        public e b(e other) {
            other.getClass();
            return this;
        }

        @Override // com.google.common.base.e
        public String h(CharSequence sequence, char replacement) {
            return sequence.toString();
        }

        @Override // com.google.common.base.e
        public int i(CharSequence sequence) {
            sequence.getClass();
            return 0;
        }

        @Override // com.google.common.base.e
        public int n(CharSequence sequence) {
            sequence.getClass();
            return -1;
        }

        @Override // com.google.common.base.e
        public int o(CharSequence sequence, int start) {
            j0.d0(start, sequence.length());
            return -1;
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class z extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final e f81878b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final e f81879c;

        z(e a10, e b10) {
            a10.getClass();
            this.f81878b = a10;
            b10.getClass();
            this.f81879c = b10;
        }

        @Override // com.google.common.base.e
        public boolean B(char c10) {
            return this.f81878b.B(c10) || this.f81879c.B(c10);
        }

        @Override // com.google.common.base.e
        @com.google.common.annotations.c
        void Q(BitSet table) {
            this.f81878b.Q(table);
            this.f81879c.Q(table);
        }

        @Override // com.google.common.base.e, com.google.common.base.k0
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character character) {
            return apply(character);
        }

        @Override // com.google.common.base.e
        public String toString() {
            return "CharMatcher.or(" + this.f81878b + ", " + this.f81879c + ")";
        }
    }

    protected e() {
    }

    public static e G() {
        return y.f81877c;
    }

    public static e H(CharSequence sequence) {
        return d(sequence).F();
    }

    @com.google.common.annotations.c
    private static e L(int totalCharacters, BitSet table, String description) {
        if (totalCharacters == 0) {
            return y.f81877c;
        }
        if (totalCharacters == 1) {
            return new m((char) table.nextSetBit(0));
        }
        if (totalCharacters != 2) {
            return t(totalCharacters, table.length()) ? n0.a0(table, description) : new f(table, description, null);
        }
        char cNextSetBit = (char) table.nextSetBit(0);
        return new n(cNextSetBit, (char) table.nextSetBit(cNextSetBit + 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String R(char c10) {
        char[] cArr = new char[6];
        cArr[0] = org.apache.commons.io.m.f116259c;
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        for (int i10 = 0; i10 < 4; i10++) {
            cArr[5 - i10] = "0123456789ABCDEF".charAt(c10 & 15);
            c10 = (char) (c10 >> 4);
        }
        return String.copyValueOf(cArr);
    }

    @Deprecated
    public static e S() {
        return b0.f81847e;
    }

    public static e X() {
        return c0.f81852f;
    }

    public static e c() {
        return c.f81848c;
    }

    public static e d(final CharSequence sequence) {
        int length = sequence.length();
        return length != 0 ? length != 1 ? length != 2 ? new d(sequence) : new n(sequence.charAt(0), sequence.charAt(1)) : new m(sequence.charAt(0)) : y.f81877c;
    }

    public static e f() {
        return C0850e.f81854c;
    }

    public static e g() {
        return g.f81856b;
    }

    @Deprecated
    public static e j() {
        return h.f81858f;
    }

    private String k(CharSequence sequence, int start, int end, char replacement, StringBuilder builder, boolean inMatchingGroup) {
        while (start < end) {
            char cCharAt = sequence.charAt(start);
            if (!B(cCharAt)) {
                builder.append(cCharAt);
                inMatchingGroup = false;
            } else if (!inMatchingGroup) {
                builder.append(replacement);
                inMatchingGroup = true;
            }
            start++;
        }
        return builder.toString();
    }

    public static e l(final k0<? super Character> predicate) {
        return predicate instanceof e ? (e) predicate : new j(predicate);
    }

    public static e m(final char startInclusive, final char endInclusive) {
        return new k(startInclusive, endInclusive);
    }

    @Deprecated
    public static e p() {
        return l.f81864g;
    }

    public static e q(final char match) {
        return new m(match);
    }

    private static n r(char c12, char c22) {
        return new n(c12, c22);
    }

    public static e s(final char match) {
        return new o(match);
    }

    @com.google.common.annotations.c
    private static boolean t(int totalCharacters, int tableLength) {
        return totalCharacters <= 1023 && tableLength > totalCharacters * 64;
    }

    @Deprecated
    public static e u() {
        return p.f81869b;
    }

    public static e v() {
        return q.f81870c;
    }

    @Deprecated
    public static e w() {
        return r.f81871b;
    }

    @Deprecated
    public static e x() {
        return s.f81872b;
    }

    @Deprecated
    public static e y() {
        return t.f81873b;
    }

    @Deprecated
    public static e z() {
        return u.f81874b;
    }

    public int A(CharSequence sequence) {
        for (int length = sequence.length() - 1; length >= 0; length--) {
            if (B(sequence.charAt(length))) {
                return length;
            }
        }
        return -1;
    }

    public abstract boolean B(char c10);

    public boolean C(CharSequence sequence) {
        for (int length = sequence.length() - 1; length >= 0; length--) {
            if (!B(sequence.charAt(length))) {
                return false;
            }
        }
        return true;
    }

    public boolean D(CharSequence sequence) {
        return !E(sequence);
    }

    public boolean E(CharSequence sequence) {
        return n(sequence) == -1;
    }

    public e F() {
        return new w(this);
    }

    public e I(e other) {
        return new z(this, other);
    }

    public e J() {
        return K();
    }

    @com.google.common.annotations.c
    e K() {
        BitSet bitSet = new BitSet();
        Q(bitSet);
        int iCardinality = bitSet.cardinality();
        if (iCardinality * 2 <= 65536) {
            return L(iCardinality, bitSet, toString());
        }
        bitSet.flip(0, 65536);
        int i10 = 65536 - iCardinality;
        String string = toString();
        return new a(this, L(i10, bitSet, string.endsWith(".negate()") ? androidx.core.content.g.a(string, 9, 0) : string.concat(".negate()")), string);
    }

    public String M(CharSequence sequence) {
        String string = sequence.toString();
        int iN = n(string);
        if (iN == -1) {
            return string;
        }
        char[] charArray = string.toCharArray();
        int i10 = 1;
        while (true) {
            iN++;
            while (iN != charArray.length) {
                if (B(charArray[iN])) {
                    break;
                }
                charArray[iN - i10] = charArray[iN];
                iN++;
            }
            return new String(charArray, 0, iN - i10);
            i10++;
        }
    }

    public String N(CharSequence sequence, char replacement) {
        String string = sequence.toString();
        int iN = n(string);
        if (iN == -1) {
            return string;
        }
        char[] charArray = string.toCharArray();
        charArray[iN] = replacement;
        while (true) {
            iN++;
            if (iN >= charArray.length) {
                return new String(charArray);
            }
            if (B(charArray[iN])) {
                charArray[iN] = replacement;
            }
        }
    }

    public String O(CharSequence sequence, CharSequence replacement) {
        int length = replacement.length();
        if (length == 0) {
            return M(sequence);
        }
        int i10 = 0;
        if (length == 1) {
            return N(sequence, replacement.charAt(0));
        }
        String string = sequence.toString();
        int iN = n(string);
        if (iN == -1) {
            return string;
        }
        int length2 = string.length();
        StringBuilder sb2 = new StringBuilder(androidx.datastore.preferences.protobuf.r.a(length2, 3, 2, 16));
        do {
            sb2.append((CharSequence) string, i10, iN);
            sb2.append(replacement);
            i10 = iN + 1;
            iN = o(string, i10);
        } while (iN != -1);
        sb2.append((CharSequence) string, i10, length2);
        return sb2.toString();
    }

    public String P(CharSequence sequence) {
        return F().M(sequence);
    }

    @com.google.common.annotations.c
    void Q(BitSet table) {
        for (int i10 = 65535; i10 >= 0; i10--) {
            if (B((char) i10)) {
                table.set(i10);
            }
        }
    }

    public String T(CharSequence sequence, char replacement) {
        int length = sequence.length();
        int i10 = length - 1;
        int i11 = 0;
        while (i11 < length && B(sequence.charAt(i11))) {
            i11++;
        }
        int i12 = i10;
        while (i12 > i11 && B(sequence.charAt(i12))) {
            i12--;
        }
        if (i11 == 0 && i12 == i10) {
            return h(sequence, replacement);
        }
        int i13 = i12 + 1;
        return k(sequence, i11, i13, replacement, new StringBuilder(i13 - i11), false);
    }

    public String U(CharSequence sequence) {
        int length = sequence.length();
        int i10 = 0;
        while (i10 < length && B(sequence.charAt(i10))) {
            i10++;
        }
        int i11 = length - 1;
        while (i11 > i10 && B(sequence.charAt(i11))) {
            i11--;
        }
        return sequence.subSequence(i10, i11 + 1).toString();
    }

    public String V(CharSequence sequence) {
        int length = sequence.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!B(sequence.charAt(i10))) {
                return sequence.subSequence(i10, length).toString();
            }
        }
        return "";
    }

    public String W(CharSequence sequence) {
        for (int length = sequence.length() - 1; length >= 0; length--) {
            if (!B(sequence.charAt(length))) {
                return sequence.subSequence(0, length + 1).toString();
            }
        }
        return "";
    }

    public e b(e other) {
        return new b(this, other);
    }

    @Override // com.google.common.base.k0
    @Deprecated
    /* JADX INFO: renamed from: e */
    public boolean apply(Character character) {
        return B(character.charValue());
    }

    public String h(CharSequence sequence, char replacement) {
        int length = sequence.length();
        int i10 = 0;
        while (i10 < length) {
            char cCharAt = sequence.charAt(i10);
            if (B(cCharAt)) {
                if (cCharAt != replacement || (i10 != length - 1 && B(sequence.charAt(i10 + 1)))) {
                    StringBuilder sb2 = new StringBuilder(length);
                    sb2.append(sequence, 0, i10);
                    sb2.append(replacement);
                    return k(sequence, i10 + 1, length, replacement, sb2, true);
                }
                i10++;
            }
            i10++;
            replacement = replacement;
        }
        return sequence.toString();
    }

    public int i(CharSequence sequence) {
        int i10 = 0;
        for (int i11 = 0; i11 < sequence.length(); i11++) {
            if (B(sequence.charAt(i11))) {
                i10++;
            }
        }
        return i10;
    }

    public int n(CharSequence sequence) {
        return o(sequence, 0);
    }

    public int o(CharSequence sequence, int start) {
        int length = sequence.length();
        j0.d0(start, length);
        while (start < length) {
            if (B(sequence.charAt(start))) {
                return start;
            }
            start++;
        }
        return -1;
    }

    public String toString() {
        return super.toString();
    }
}