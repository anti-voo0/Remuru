package com.google.common.base;

import com.google.common.base.e;
import java.io.Serializable;
import java.util.Objects;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CaseFormat.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.b
@k
public abstract class d {
    private final com.google.common.base.e wordBoundary;
    private final String wordSeparator;
    public static final d LOWER_HYPHEN = new a("LOWER_HYPHEN", 0, new e.m(org.objectweb.asm.signature.b.f117578c), "-", null);
    public static final d LOWER_UNDERSCORE = new b("LOWER_UNDERSCORE", 1, new e.m('_'), "_", null);
    public static final d LOWER_CAMEL = new c("LOWER_CAMEL", 2, new e.k('A', 'Z'), "", null);
    public static final d UPPER_CAMEL = new C0849d("UPPER_CAMEL", 3, new e.k('A', 'Z'), "", null);
    public static final d UPPER_UNDERSCORE = new e("UPPER_UNDERSCORE", 4, new e.m('_'), "_", null);
    private static final /* synthetic */ d[] $VALUES = a();

    /* JADX INFO: compiled from: CaseFormat.java */
    enum a extends d {
        a(String $enum$name, int $enum$ordinal, com.google.common.base.e wordBoundary, String wordSeparator) {
            super($enum$name, $enum$ordinal, wordBoundary, wordSeparator, null);
        }

        @Override // com.google.common.base.d
        String c(d format, String s10) {
            return format == d.LOWER_UNDERSCORE ? s10.replace(org.objectweb.asm.signature.b.f117578c, '_') : format == d.UPPER_UNDERSCORE ? com.google.common.base.c.j(s10.replace(org.objectweb.asm.signature.b.f117578c, '_')) : super.c(format, s10);
        }

        @Override // com.google.common.base.d
        String g(String word) {
            return com.google.common.base.c.g(word);
        }
    }

    /* JADX INFO: compiled from: CaseFormat.java */
    enum b extends d {
        b(String $enum$name, int $enum$ordinal, com.google.common.base.e wordBoundary, String wordSeparator) {
            super($enum$name, $enum$ordinal, wordBoundary, wordSeparator, null);
        }

        @Override // com.google.common.base.d
        String c(d format, String s10) {
            return format == d.LOWER_HYPHEN ? s10.replace('_', org.objectweb.asm.signature.b.f117578c) : format == d.UPPER_UNDERSCORE ? com.google.common.base.c.j(s10) : super.c(format, s10);
        }

        @Override // com.google.common.base.d
        String g(String word) {
            return com.google.common.base.c.g(word);
        }
    }

    /* JADX INFO: compiled from: CaseFormat.java */
    enum c extends d {
        c(String $enum$name, int $enum$ordinal, com.google.common.base.e wordBoundary, String wordSeparator) {
            super($enum$name, $enum$ordinal, wordBoundary, wordSeparator, null);
        }

        @Override // com.google.common.base.d
        String f(String word) {
            return com.google.common.base.c.g(word);
        }

        @Override // com.google.common.base.d
        String g(String word) {
            return d.e(word);
        }
    }

    /* JADX INFO: renamed from: com.google.common.base.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CaseFormat.java */
    enum C0849d extends d {
        C0849d(String $enum$name, int $enum$ordinal, com.google.common.base.e wordBoundary, String wordSeparator) {
            super($enum$name, $enum$ordinal, wordBoundary, wordSeparator, null);
        }

        @Override // com.google.common.base.d
        String g(String word) {
            return d.e(word);
        }
    }

    /* JADX INFO: compiled from: CaseFormat.java */
    enum e extends d {
        e(String $enum$name, int $enum$ordinal, com.google.common.base.e wordBoundary, String wordSeparator) {
            super($enum$name, $enum$ordinal, wordBoundary, wordSeparator, null);
        }

        @Override // com.google.common.base.d
        String c(d format, String s10) {
            return format == d.LOWER_HYPHEN ? com.google.common.base.c.g(s10.replace('_', org.objectweb.asm.signature.b.f117578c)) : format == d.LOWER_UNDERSCORE ? com.google.common.base.c.g(s10) : super.c(format, s10);
        }

        @Override // com.google.common.base.d
        String g(String word) {
            return com.google.common.base.c.j(word);
        }
    }

    /* JADX INFO: compiled from: CaseFormat.java */
    private static final class f extends i<String, String> implements Serializable {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f81836e = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final d f81837c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final d f81838d;

        f(d sourceFormat, d targetFormat) {
            sourceFormat.getClass();
            this.f81837c = sourceFormat;
            targetFormat.getClass();
            this.f81838d = targetFormat;
        }

        @Override // com.google.common.base.i, com.google.common.base.t
        public boolean equals(@tb.a Object object) {
            if (object instanceof f) {
                f fVar = (f) object;
                if (this.f81837c.equals(fVar.f81837c) && this.f81838d.equals(fVar.f81838d)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return this.f81837c.hashCode() ^ this.f81838d.hashCode();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.i
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public String h(String s10) {
            return this.f81838d.h(this.f81837c, s10);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.i
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public String i(String s10) {
            return this.f81837c.h(this.f81838d, s10);
        }

        public String toString() {
            return this.f81837c + ".converterTo(" + this.f81838d + ")";
        }
    }

    /* synthetic */ d(String str, int i10, com.google.common.base.e eVar, String str2, a aVar) {
        this(str, i10, eVar, str2);
    }

    private static /* synthetic */ d[] a() {
        return new d[]{LOWER_HYPHEN, LOWER_UNDERSCORE, LOWER_CAMEL, UPPER_CAMEL, UPPER_UNDERSCORE};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String e(String word) {
        if (word.isEmpty()) {
            return word;
        }
        return com.google.common.base.c.h(word.charAt(0)) + com.google.common.base.c.g(word.substring(1));
    }

    public static d valueOf(String name) {
        return (d) Enum.valueOf(d.class, name);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }

    String c(d format, String s10) {
        StringBuilder sb2 = null;
        int length = 0;
        int iO = -1;
        while (true) {
            iO = this.wordBoundary.o(s10, iO + 1);
            if (iO == -1) {
                break;
            }
            if (length == 0) {
                sb2 = new StringBuilder((format.wordSeparator.length() * 4) + s10.length());
                sb2.append(format.f(s10.substring(length, iO)));
            } else {
                Objects.requireNonNull(sb2);
                sb2.append(format.g(s10.substring(length, iO)));
            }
            sb2.append(format.wordSeparator);
            length = this.wordSeparator.length() + iO;
        }
        if (length == 0) {
            return format.f(s10);
        }
        Objects.requireNonNull(sb2);
        sb2.append(format.g(s10.substring(length)));
        return sb2.toString();
    }

    public i<String, String> d(d targetFormat) {
        return new f(this, targetFormat);
    }

    String f(String word) {
        return g(word);
    }

    abstract String g(String word);

    public final String h(d format, String str) {
        format.getClass();
        str.getClass();
        return format == this ? str : c(format, str);
    }

    private d(String $enum$name, int $enum$ordinal, com.google.common.base.e wordBoundary, String wordSeparator) {
        this.wordBoundary = wordBoundary;
        this.wordSeparator = wordSeparator;
    }
}