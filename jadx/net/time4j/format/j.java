package net.time4j.format;

import androidx.camera.camera2.internal.q2;
import androidx.compose.runtime.tooling.f0;
import java.io.IOException;
import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: NumberSystem.java */
/* JADX INFO: loaded from: classes7.dex */
public class j {
    private static final /* synthetic */ j[] $VALUES;
    public static final j ARABIC;
    public static final j ARABIC_INDIC;
    public static final j ARABIC_INDIC_EXT;
    public static final j BENGALI;
    public static final j DEVANAGARI;
    public static final j DOZENAL;
    private static final int[] D_FACTORS;
    public static final j ETHIOPIC;
    private static final char ETHIOPIC_HUNDRED = 4987;
    private static final char ETHIOPIC_ONE = 4969;
    private static final char ETHIOPIC_TEN = 4978;
    private static final char ETHIOPIC_TEN_THOUSAND = 4988;
    public static final j GUJARATI;
    public static final j JAPANESE;
    public static final j KHMER;
    private static final String[] LETTERS;
    public static final j MYANMAR;
    private static final int[] NUMBERS;
    public static final j ORYA;
    public static final j ROMAN;
    public static final j TELUGU;
    public static final j THAI;
    private final String code;

    /* JADX INFO: compiled from: NumberSystem.java */
    enum a extends j {
        a(String str, int i10, String str2) {
            super(str, i10, str2, null);
        }

        @Override // net.time4j.format.j
        public String j() {
            return "០១២៣៤៥៦៧៨៩";
        }

        @Override // net.time4j.format.j
        public boolean l() {
            return true;
        }
    }

    /* JADX INFO: compiled from: NumberSystem.java */
    enum b extends j {
        b(String str, int i10, String str2) {
            super(str, i10, str2, null);
        }

        @Override // net.time4j.format.j
        public String j() {
            return "၀၁၂၃၄၅၆၇၈၉";
        }

        @Override // net.time4j.format.j
        public boolean l() {
            return true;
        }
    }

    /* JADX INFO: compiled from: NumberSystem.java */
    enum c extends j {
        c(String str, int i10, String str2) {
            super(str, i10, str2, null);
        }

        @Override // net.time4j.format.j
        public String j() {
            return "୦୧୨୩୪୫୬୭୮୯";
        }

        @Override // net.time4j.format.j
        public boolean l() {
            return true;
        }
    }

    /* JADX INFO: compiled from: NumberSystem.java */
    enum d extends j {
        d(String str, int i10, String str2) {
            super(str, i10, str2, null);
        }

        @Override // net.time4j.format.j
        public boolean h(char c10) {
            char upperCase = Character.toUpperCase(c10);
            return upperCase == 'I' || upperCase == 'V' || upperCase == 'X' || upperCase == 'L' || upperCase == 'C' || upperCase == 'D' || upperCase == 'M';
        }

        @Override // net.time4j.format.j
        public String j() {
            return "IVXLCDM";
        }

        @Override // net.time4j.format.j
        public boolean l() {
            return false;
        }

        /* JADX WARN: Code restructure failed: missing block: B:72:0x0016, code lost:
        
            continue;
         */
        @Override // net.time4j.format.j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int o(String str, net.time4j.format.g gVar) {
            if (str.isEmpty()) {
                throw new NumberFormatException("Empty Roman numeral.");
            }
            String upperCase = str.toUpperCase(Locale.US);
            boolean zC = gVar.c();
            int length = str.length();
            int i10 = 0;
            int i11 = 0;
            while (i10 < length) {
                char cCharAt = upperCase.charAt(i10);
                int iK = j.k(cCharAt);
                i10++;
                if (i10 == length) {
                    i11 += iK;
                } else {
                    int i12 = 1;
                    while (true) {
                        if (i10 < length) {
                            char cCharAt2 = upperCase.charAt(i10);
                            int i13 = i10 + 1;
                            if (cCharAt2 == cCharAt) {
                                i12++;
                                if (i12 >= 4 && zC) {
                                    throw new NumberFormatException("Roman numeral contains more than 3 equal letters in sequence: ".concat(str));
                                }
                                if (i13 == length) {
                                    i11 = (iK * i12) + i11;
                                }
                                i10 = i13;
                            } else {
                                int iK2 = j.k(cCharAt2);
                                if (iK2 < iK) {
                                    i11 = (iK * i12) + i11;
                                } else {
                                    if (zC && (i12 > 1 || !j.m(cCharAt, cCharAt2))) {
                                        throw new NumberFormatException("Not conform with modern usage: ".concat(str));
                                    }
                                    i11 = (i11 + iK2) - (iK * i12);
                                    i10 = i13;
                                }
                            }
                        }
                    }
                }
            }
            if (i11 > 3999) {
                throw new NumberFormatException("Roman numbers bigger than 3999 not supported.");
            }
            if (zC) {
                if (i11 >= 900 && upperCase.contains("DCD")) {
                    throw new NumberFormatException("Roman number contains invalid sequence DCD.");
                }
                if (i11 >= 90 && upperCase.contains("LXL")) {
                    throw new NumberFormatException("Roman number contains invalid sequence LXL.");
                }
                if (i11 >= 9 && upperCase.contains("VIV")) {
                    throw new NumberFormatException("Roman number contains invalid sequence VIV.");
                }
            }
            return i11;
        }

        @Override // net.time4j.format.j
        public String q(int i10) {
            if (i10 < 1 || i10 > 3999) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Out of range (1-3999): ", i10));
            }
            StringBuilder sb2 = new StringBuilder();
            for (int i11 = 0; i11 < j.NUMBERS.length; i11++) {
                while (i10 >= j.NUMBERS[i11]) {
                    sb2.append(j.LETTERS[i11]);
                    i10 -= j.NUMBERS[i11];
                }
            }
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: NumberSystem.java */
    enum e extends j {
        e(String str, int i10, String str2) {
            super(str, i10, str2, null);
        }

        @Override // net.time4j.format.j
        public String j() {
            return "౦౧౨౩౪౫౬౭౮౯";
        }

        @Override // net.time4j.format.j
        public boolean l() {
            return true;
        }
    }

    /* JADX INFO: compiled from: NumberSystem.java */
    enum f extends j {
        f(String str, int i10, String str2) {
            super(str, i10, str2, null);
        }

        @Override // net.time4j.format.j
        public String j() {
            return "๐๑๒๓๔๕๖๗๘๙";
        }

        @Override // net.time4j.format.j
        public boolean l() {
            return true;
        }
    }

    /* JADX INFO: compiled from: NumberSystem.java */
    enum g extends j {
        g(String str, int i10, String str2) {
            super(str, i10, str2, null);
        }

        @Override // net.time4j.format.j
        public boolean h(char c10) {
            return c10 >= '0' && c10 <= '9';
        }

        @Override // net.time4j.format.j
        public String j() {
            return "0123456789";
        }

        @Override // net.time4j.format.j
        public boolean l() {
            return true;
        }

        @Override // net.time4j.format.j
        public int o(String str, net.time4j.format.g gVar) {
            int i10 = Integer.parseInt(str);
            if (i10 >= 0) {
                return i10;
            }
            throw new NumberFormatException(q2.a("Cannot convert negative number: ", str));
        }

        @Override // net.time4j.format.j
        public String q(int i10) {
            if (i10 >= 0) {
                return Integer.toString(i10);
            }
            throw new IllegalArgumentException(android.support.v4.media.a.a("Cannot convert: ", i10));
        }
    }

    /* JADX INFO: compiled from: NumberSystem.java */
    enum h extends j {
        h(String str, int i10, String str2) {
            super(str, i10, str2, null);
        }

        @Override // net.time4j.format.j
        public String j() {
            return "٠١٢٣٤٥٦٧٨٩";
        }

        @Override // net.time4j.format.j
        public boolean l() {
            return true;
        }
    }

    /* JADX INFO: compiled from: NumberSystem.java */
    enum i extends j {
        i(String str, int i10, String str2) {
            super(str, i10, str2, null);
        }

        @Override // net.time4j.format.j
        public String j() {
            return "۰۱۲۳۴۵۶۷۸۹";
        }

        @Override // net.time4j.format.j
        public boolean l() {
            return true;
        }
    }

    /* JADX INFO: renamed from: net.time4j.format.j$j, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NumberSystem.java */
    enum C1238j extends j {
        C1238j(String str, int i10, String str2) {
            super(str, i10, str2, null);
        }

        @Override // net.time4j.format.j
        public String j() {
            return "০১২৩৪৫৬৭৮৯";
        }

        @Override // net.time4j.format.j
        public boolean l() {
            return true;
        }
    }

    /* JADX INFO: compiled from: NumberSystem.java */
    enum k extends j {
        k(String str, int i10, String str2) {
            super(str, i10, str2, null);
        }

        @Override // net.time4j.format.j
        public String j() {
            return "०१२३४५६७८९";
        }

        @Override // net.time4j.format.j
        public boolean l() {
            return true;
        }
    }

    /* JADX INFO: compiled from: NumberSystem.java */
    enum l extends j {
        l(String str, int i10, String str2) {
            super(str, i10, str2, null);
        }

        @Override // net.time4j.format.j
        public boolean h(char c10) {
            return (c10 >= '0' && c10 <= '9') || c10 == 8586 || c10 == 8587;
        }

        @Override // net.time4j.format.j
        public String j() {
            return "0123456789↊↋";
        }

        @Override // net.time4j.format.j
        public boolean l() {
            return false;
        }

        @Override // net.time4j.format.j
        public int o(String str, net.time4j.format.g gVar) {
            int i10 = Integer.parseInt(str.replace((char) 8586, 'a').replace((char) 8587, 'b'), 12);
            if (i10 >= 0) {
                return i10;
            }
            throw new NumberFormatException("Cannot convert negative number: ".concat(str));
        }

        @Override // net.time4j.format.j
        public int p(int i10, Appendable appendable) throws IOException {
            if (i10 >= 0) {
                int i11 = 1;
                while (true) {
                    if (i11 > 4) {
                        i11 = 0;
                        break;
                    }
                    if (i10 < j.D_FACTORS[i11]) {
                        break;
                    }
                    i11++;
                }
                if (i11 > 0) {
                    int i12 = i11 - 1;
                    do {
                        int i13 = i10 / j.D_FACTORS[i12];
                        appendable.append(i13 == 11 ? (char) 8587 : i13 == 10 ? (char) 8586 : (char) (i13 + 48));
                        i10 -= i13 * j.D_FACTORS[i12];
                        i12--;
                    } while (i12 >= 0);
                    return i11;
                }
            }
            return super.p(i10, appendable);
        }

        @Override // net.time4j.format.j
        public String q(int i10) {
            if (i10 >= 0) {
                return Integer.toString(i10, 12).replace('a', (char) 8586).replace('b', (char) 8587);
            }
            throw new IllegalArgumentException(android.support.v4.media.a.a("Cannot convert: ", i10));
        }
    }

    /* JADX INFO: compiled from: NumberSystem.java */
    enum m extends j {
        m(String str, int i10, String str2) {
            super(str, i10, str2, null);
        }

        @Override // net.time4j.format.j
        public boolean h(char c10) {
            return c10 >= 4969 && c10 <= 4988;
        }

        @Override // net.time4j.format.j
        public String j() {
            return "፩፪፫፬፭፮፯፰፱፲፳፴፵፶፷፸፹፺፻፼";
        }

        @Override // net.time4j.format.j
        public boolean l() {
            return false;
        }

        @Override // net.time4j.format.j
        public int o(String str, net.time4j.format.g gVar) {
            int i10;
            int i11 = 1;
            boolean z10 = false;
            boolean z11 = false;
            int iG = 0;
            int i12 = 0;
            for (int length = str.length() - 1; length >= 0; length--) {
                char cCharAt = str.charAt(length);
                if (cCharAt >= 4969 && cCharAt < 4978) {
                    i10 = cCharAt - 4968;
                } else if (cCharAt < 4978 || cCharAt >= 4987) {
                    if (cCharAt == 4988) {
                        if (z10 && i12 == 0) {
                            i12 = 1;
                        }
                        iG = j.g(iG, i12, i11);
                        i11 = z10 ? i11 * 100 : i11 * 10000;
                        z11 = true;
                        z10 = false;
                        i12 = 0;
                    } else if (cCharAt == 4987) {
                        iG = j.g(iG, i12, i11);
                        i11 *= 100;
                        z10 = true;
                        z11 = false;
                        i12 = 0;
                    }
                } else {
                    i10 = (cCharAt - 4977) * 10;
                }
                i12 += i10;
            }
            return j.g(iG, ((z10 || z11) && i12 == 0) ? 1 : i12, i11);
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x0053  */
        @Override // net.time4j.format.j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public String q(int i10) {
            char c10;
            if (i10 < 1) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Can only convert positive numbers: ", i10));
            }
            String strValueOf = String.valueOf(i10);
            int length = strValueOf.length();
            int i11 = length - 1;
            if (i11 % 2 == 0) {
                strValueOf = "0".concat(strValueOf);
            } else {
                length = i11;
            }
            StringBuilder sb2 = new StringBuilder();
            for (int i12 = length; i12 >= 0; i12 -= 2) {
                char cCharAt = strValueOf.charAt(length - i12);
                int i13 = i12 - 1;
                char cCharAt2 = strValueOf.charAt(length - i13);
                char c11 = 0;
                char c12 = cCharAt2 != '0' ? (char) (cCharAt2 + 4920) : (char) 0;
                char c13 = cCharAt != '0' ? (char) (cCharAt + 4929) : (char) 0;
                int i14 = (i13 % 4) / 2;
                if (i13 == 0) {
                    c10 = 0;
                } else if (i14 == 0) {
                    c10 = j.ETHIOPIC_TEN_THOUSAND;
                } else if (c12 != 0 || c13 != 0) {
                    c10 = 4987;
                }
                if (c12 != 4969 || c13 != 0 || length <= 1 || (c10 != 4987 && i12 != length)) {
                    c11 = c12;
                }
                if (c13 != 0) {
                    sb2.append(c13);
                }
                if (c11 != 0) {
                    sb2.append(c11);
                }
                if (c10 != 0) {
                    sb2.append(c10);
                }
            }
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: NumberSystem.java */
    enum n extends j {
        n(String str, int i10, String str2) {
            super(str, i10, str2, null);
        }

        @Override // net.time4j.format.j
        public String j() {
            return "૦૧૨૩૪૫૬૭૮૯";
        }

        @Override // net.time4j.format.j
        public boolean l() {
            return true;
        }
    }

    /* JADX INFO: compiled from: NumberSystem.java */
    enum o extends j {
        o(String str, int i10, String str2) {
            super(str, i10, str2, null);
        }

        @Override // net.time4j.format.j
        public String j() {
            return "一二三四五六七八九十百千";
        }

        @Override // net.time4j.format.j
        public boolean l() {
            return false;
        }

        @Override // net.time4j.format.j
        public int o(String str, net.time4j.format.g gVar) {
            boolean z10;
            int i10;
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            for (int length = str.length() - 1; length >= 0; length--) {
                char cCharAt = str.charAt(length);
                if (cCharAt == 21313) {
                    if (i11 != 0 || i13 != 0 || i14 != 0) {
                        throw new IllegalArgumentException("Invalid Japanese numeral: ".concat(str));
                    }
                    i11++;
                } else if (cCharAt == 21315) {
                    if (i14 != 0) {
                        throw new IllegalArgumentException("Invalid Japanese numeral: ".concat(str));
                    }
                    i14++;
                } else if (cCharAt != 30334) {
                    int i15 = 0;
                    while (true) {
                        if (i15 >= 9) {
                            z10 = false;
                            break;
                        }
                        if ("一二三四五六七八九十百千".charAt(i15) == cCharAt) {
                            int i16 = i15 + 1;
                            if (i14 == 1) {
                                i10 = (i16 * 1000) + i12;
                                i14 = -1;
                            } else if (i13 == 1) {
                                i10 = (i16 * 100) + i12;
                                i13 = -1;
                            } else if (i11 == 1) {
                                i10 = (i16 * 10) + i12;
                                i11 = -1;
                            } else {
                                i12 += i16;
                                z10 = true;
                            }
                            i12 = i10;
                            z10 = true;
                        } else {
                            i15++;
                        }
                    }
                    if (!z10) {
                        throw new IllegalArgumentException("Invalid Japanese numeral: ".concat(str));
                    }
                } else {
                    if (i13 != 0 || i14 != 0) {
                        throw new IllegalArgumentException("Invalid Japanese numeral: ".concat(str));
                    }
                    i13++;
                }
            }
            if (i11 == 1) {
                i12 += 10;
            }
            if (i13 == 1) {
                i12 += 100;
            }
            return i14 == 1 ? i12 + 1000 : i12;
        }

        @Override // net.time4j.format.j
        public String q(int i10) {
            if (i10 < 1 || i10 > 9999) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Cannot convert: ", i10));
            }
            int i11 = i10 / 1000;
            int i12 = i10 % 1000;
            int i13 = i12 / 100;
            int i14 = i12 % 100;
            int i15 = i14 / 10;
            int i16 = i14 % 10;
            StringBuilder sb2 = new StringBuilder();
            if (i11 >= 1) {
                if (i11 > 1) {
                    sb2.append("一二三四五六七八九十百千".charAt(i11 - 1));
                }
                sb2.append((char) 21315);
            }
            if (i13 >= 1) {
                if (i13 > 1) {
                    sb2.append("一二三四五六七八九十百千".charAt(i13 - 1));
                }
                sb2.append((char) 30334);
            }
            if (i15 >= 1) {
                if (i15 > 1) {
                    sb2.append("一二三四五六七八九十百千".charAt(i15 - 1));
                }
                sb2.append((char) 21313);
            }
            if (i16 > 0) {
                sb2.append("一二三四五六七八九十百千".charAt(i16 - 1));
            }
            return sb2.toString();
        }
    }

    static {
        g gVar = null;
        g gVar2 = new g("ARABIC", 0, "latn", gVar);
        ARABIC = gVar2;
        h hVar = new h("ARABIC_INDIC", 1, "arab", gVar);
        ARABIC_INDIC = hVar;
        i iVar = new i("ARABIC_INDIC_EXT", 2, "arabext", gVar);
        ARABIC_INDIC_EXT = iVar;
        C1238j c1238j = new C1238j("BENGALI", 3, "beng", gVar);
        BENGALI = c1238j;
        k kVar = new k("DEVANAGARI", 4, "deva", gVar);
        DEVANAGARI = kVar;
        l lVar = new l("DOZENAL", 5, "dozenal", gVar);
        DOZENAL = lVar;
        m mVar = new m("ETHIOPIC", 6, "ethiopic", gVar);
        ETHIOPIC = mVar;
        n nVar = new n("GUJARATI", 7, "gujr", gVar);
        GUJARATI = nVar;
        o oVar = new o("JAPANESE", 8, "jpan", gVar);
        JAPANESE = oVar;
        a aVar = new a("KHMER", 9, "khmr", gVar);
        KHMER = aVar;
        b bVar = new b("MYANMAR", 10, "mymr", gVar);
        MYANMAR = bVar;
        c cVar = new c("ORYA", 11, "orya", gVar);
        ORYA = cVar;
        d dVar = new d("ROMAN", 12, "roman", gVar);
        ROMAN = dVar;
        e eVar = new e("TELUGU", 13, "telu", gVar);
        TELUGU = eVar;
        f fVar = new f("THAI", 14, "thai", gVar);
        THAI = fVar;
        $VALUES = new j[]{gVar2, hVar, iVar, c1238j, kVar, lVar, mVar, nVar, oVar, aVar, bVar, cVar, dVar, eVar, fVar};
        NUMBERS = new int[]{1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        LETTERS = new String[]{"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
        D_FACTORS = new int[]{1, 12, 144, 1728, 20736};
    }

    /* synthetic */ j(String str, int i10, String str2, g gVar) {
        this(str, i10, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int g(int i10, int i11, int i12) {
        return net.time4j.base.c.e(i10, net.time4j.base.c.h(i11, i12));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int k(char c10) {
        if (c10 == 'C') {
            return 100;
        }
        if (c10 == 'D') {
            return 500;
        }
        if (c10 == 'I') {
            return 1;
        }
        if (c10 == 'V') {
            return 5;
        }
        if (c10 == 'X') {
            return 10;
        }
        if (c10 == 'L') {
            return 50;
        }
        if (c10 == 'M') {
            return 1000;
        }
        throw new NumberFormatException(f0.a("Invalid Roman digit: ", c10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean m(char c10, char c11) {
        if (c10 == 'C') {
            return c11 == 'M' || c11 == 'D';
        }
        if (c10 == 'I') {
            return c11 == 'X' || c11 == 'V';
        }
        if (c10 != 'X') {
            return false;
        }
        return c11 == 'C' || c11 == 'L';
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) $VALUES.clone();
    }

    public boolean h(char c10) {
        String strJ = j();
        int length = strJ.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (strJ.charAt(i10) == c10) {
                return true;
            }
        }
        return false;
    }

    public String i() {
        return this.code;
    }

    public String j() {
        throw new AbstractMethodError();
    }

    public boolean l() {
        throw new AbstractMethodError();
    }

    public final int n(String str) {
        return o(str, net.time4j.format.g.SMART);
    }

    public int o(String str, net.time4j.format.g gVar) {
        if (!l()) {
            throw new NumberFormatException(q2.a("Cannot convert: ", str));
        }
        int iCharAt = j().charAt(0) - '0';
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            sb2.append((char) (str.charAt(i10) - iCharAt));
        }
        int i11 = Integer.parseInt(sb2.toString());
        if (i11 >= 0) {
            return i11;
        }
        throw new NumberFormatException("Cannot convert negative number: ".concat(str));
    }

    public int p(int i10, Appendable appendable) throws IOException {
        String strQ = q(i10);
        appendable.append(strQ);
        return strQ.length();
    }

    public String q(int i10) {
        if (!l() || i10 < 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Cannot convert: ", i10));
        }
        int iCharAt = j().charAt(0) - '0';
        String string = Integer.toString(i10);
        StringBuilder sb2 = new StringBuilder();
        int length = string.length();
        for (int i11 = 0; i11 < length; i11++) {
            sb2.append((char) (string.charAt(i11) + iCharAt));
        }
        return sb2.toString();
    }

    private j(String str, int i10, String str2) {
        this.code = str2;
    }
}