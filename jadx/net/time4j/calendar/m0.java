package net.time4j.calendar;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: SexagesimalName.java */
/* JADX INFO: loaded from: classes7.dex */
public class m0 implements Comparable<m0>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f113338a = {"jia", "yi", "bing", "ding", "wu", "ji", "geng", "xin", "ren", "gui"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f113339b = {"jiǎ", "yǐ", "bǐng", "dīng", "wù", "jǐ", "gēng", "xīn", "rén", "guǐ"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f113340c = {"甲", "乙", "丙", "丁", "戊", "己", "庚", "辛", "壬", "癸"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String[] f113341d = {"갑", "을", "병", "정", "무", "기", "경", "신", "임", "계"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String[] f113342e = {"giáp", "ất", "bính", "đinh", "mậu", "kỷ", "canh", "tân", "nhâm", "quý"};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String[] f113343f = {"Цзя", "И", "Бин", "Дин", "У", "Цзи", "Гэн", "Синь", "Жэнь", "Гуй"};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String[] f113344g = {"zi", "chou", "yin", "mao", "chen", "si", "wu", "wei", "shen", "you", "xu", "hai"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String[] f113345h = {"zǐ", "chǒu", "yín", "mǎo", "chén", "sì", "wǔ", "wèi", "shēn", "yǒu", "xū", "hài"};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String[] f113346i = {"子", "丑", "寅", "卯", "辰", "巳", "午", "未", "申", "酉", "戌", "亥"};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String[] f113347j = {"자", "축", "인", "묘", "진", "사", "오", "미", "신", "유", "술", "해"};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String[] f113348k = {"tí", "sửu", "dần", "mão", "thìn", "tị", "ngọ", "mùi", "thân", "dậu", "tuất", "hợi"};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String[] f113349l = {"Цзы", "Чоу", "Инь", "Мао", "Чэнь", "Сы", "У", "Вэй", "Шэнь", "Ю", "Сюй", "Хай"};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final m0[] f113350m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Map<String, String[]> f113351n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Map<String, String[]> f113352o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Set<String> f113353p;
    private static final long serialVersionUID = -4556668597489844917L;
    private final int number;

    /* JADX INFO: compiled from: SexagesimalName.java */
    public enum a {
        ZI_1_RAT,
        CHOU_2_OX,
        YIN_3_TIGER,
        MAO_4_HARE,
        CHEN_5_DRAGON,
        SI_6_SNAKE,
        WU_7_HORSE,
        WEI_8_SHEEP,
        SHEN_9_MONKEY,
        YOU_10_FOWL,
        XU_11_DOG,
        HAI_12_PIG;

        public String a(Locale locale) {
            String language = locale.getLanguage();
            Map map = m0.f113352o;
            if (language.isEmpty()) {
                language = "root";
            }
            String[] strArr = (String[]) map.get(language);
            if (strArr == null) {
                strArr = m0.f113345h;
            }
            return strArr[ordinal()];
        }

        public String b(Locale locale) {
            return net.time4j.format.b.d("chinese", locale).o().get("zodiac-" + String.valueOf(ordinal() + 1));
        }
    }

    /* JADX INFO: compiled from: SexagesimalName.java */
    public enum b {
        JIA_1_WOOD_YANG,
        YI_2_WOOD_YIN,
        BING_3_FIRE_YANG,
        DING_4_FIRE_YIN,
        WU_5_EARTH_YANG,
        JI_6_EARTH_YIN,
        GENG_7_METAL_YANG,
        XIN_8_METAL_YIN,
        REN_9_WATER_YANG,
        GUI_10_WATER_YIN;

        public String a(Locale locale) {
            String language = locale.getLanguage();
            Map map = m0.f113351n;
            if (language.isEmpty()) {
                language = "root";
            }
            String[] strArr = (String[]) map.get(language);
            if (strArr == null) {
                strArr = m0.f113339b;
            }
            return strArr[ordinal()];
        }
    }

    static {
        m0[] m0VarArr = new m0[60];
        int i10 = 0;
        while (i10 < 60) {
            int i11 = i10 + 1;
            m0VarArr[i10] = new m0(i11);
            i10 = i11;
        }
        f113350m = m0VarArr;
        HashMap map = new HashMap();
        map.put("root", f113338a);
        String[] strArr = f113340c;
        map.put("zh", strArr);
        map.put("ja", strArr);
        map.put("ko", f113341d);
        map.put("vi", f113342e);
        map.put("ru", f113343f);
        f113351n = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("root", f113344g);
        String[] strArr2 = f113346i;
        map2.put("zh", strArr2);
        map2.put("ja", strArr2);
        map2.put("ko", f113347j);
        map2.put("vi", f113348k);
        map2.put("ru", f113349l);
        f113352o = Collections.unmodifiableMap(map2);
        HashSet hashSet = new HashSet();
        hashSet.add("zh");
        hashSet.add("ja");
        hashSet.add("ko");
        f113353p = Collections.unmodifiableSet(hashSet);
    }

    m0(int i10) {
        this.number = i10;
    }

    public static m0 j(int i10) {
        if (i10 < 1 || i10 > 60) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Out of range: ", i10));
        }
        return f113350m[i10 - 1];
    }

    public static m0 k(b bVar, a aVar) {
        int iOrdinal = bVar.ordinal();
        m0 m0VarJ = j(net.time4j.base.c.c((aVar.ordinal() - iOrdinal) * 25, 60) + iOrdinal + 1);
        if (m0VarJ.h() == bVar && m0VarJ.f() == aVar) {
            return m0VarJ;
        }
        throw new IllegalArgumentException("Invalid combination of stem and branch.");
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x0140, code lost:
    
        r3 = r17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static m0 l(CharSequence charSequence, ParsePosition parsePosition, Locale locale, boolean z10) {
        b bVar;
        boolean z11;
        m0 m0Var;
        int i10;
        boolean z12;
        a aVar;
        a aVar2;
        Locale locale2 = locale;
        int index = parsePosition.getIndex();
        int length = charSequence.length();
        boolean zIsEmpty = locale2.getLanguage().isEmpty();
        int i11 = index + 1;
        m0 m0Var2 = null;
        if (i11 >= length || index < 0) {
            parsePosition.setErrorIndex(index);
            return null;
        }
        if (f113353p.contains(locale2.getLanguage())) {
            b[] bVarArrValues = b.values();
            int length2 = bVarArrValues.length;
            int i12 = 0;
            while (true) {
                if (i12 >= length2) {
                    bVar = null;
                    break;
                }
                bVar = bVarArrValues[i12];
                if (bVar.a(locale2).charAt(0) == charSequence.charAt(index)) {
                    break;
                }
                i12++;
            }
            if (bVar != null) {
                a[] aVarArrValues = a.values();
                int length3 = aVarArrValues.length;
                int i13 = 0;
                while (true) {
                    if (i13 >= length3) {
                        aVar2 = null;
                        break;
                    }
                    a aVar3 = aVarArrValues[i13];
                    if (aVar3.a(locale2).charAt(0) == charSequence.charAt(i11)) {
                        index += 2;
                        aVar2 = aVar3;
                        break;
                    }
                    i13++;
                }
                z11 = zIsEmpty;
                m0Var = null;
                aVar = aVar2;
            } else {
                z11 = zIsEmpty;
                aVar = 0;
                m0Var = null;
            }
        } else {
            while (true) {
                if (i11 >= length) {
                    i11 = -1;
                    break;
                }
                if (charSequence.charAt(i11) == '-') {
                    break;
                }
                i11++;
            }
            if (i11 == -1) {
                parsePosition.setErrorIndex(index);
                return null;
            }
            b[] bVarArrValues2 = b.values();
            int length4 = bVarArrValues2.length;
            bVar = null;
            int i14 = 0;
            while (i14 < length4) {
                b bVar2 = bVarArrValues2[i14];
                String strA = bVar2.a(locale2);
                m0 m0Var3 = m0Var2;
                int i15 = index;
                while (true) {
                    if (i15 >= i11) {
                        z12 = zIsEmpty;
                        break;
                    }
                    int i16 = i15 - index;
                    char cCharAt = charSequence.charAt(i15);
                    if (zIsEmpty) {
                        cCharAt = o(cCharAt);
                    }
                    char c10 = cCharAt;
                    z12 = zIsEmpty;
                    if (i16 >= strA.length() || strA.charAt(i16) != c10) {
                        break;
                    }
                    if (i16 + 1 == strA.length()) {
                        bVar = bVar2;
                        break;
                    }
                    i15++;
                    zIsEmpty = z12;
                }
                i14++;
                m0Var2 = m0Var3;
                zIsEmpty = z12;
            }
            z11 = zIsEmpty;
            m0Var = m0Var2;
            if (bVar == null) {
                if (z10 && !z11 && i11 + 1 < length) {
                    return l(charSequence, parsePosition, Locale.ROOT, true);
                }
                parsePosition.setErrorIndex(index);
                return m0Var;
            }
            a[] aVarArrValues2 = a.values();
            int length5 = aVarArrValues2.length;
            Object obj = m0Var;
            int i17 = 0;
            while (i17 < length5) {
                a aVar4 = aVarArrValues2[i17];
                String strA2 = aVar4.a(locale2);
                int i18 = i11 + 1;
                while (true) {
                    if (i18 >= length) {
                        i10 = index;
                        break;
                    }
                    int i19 = i18 - i11;
                    int i20 = i19 - 1;
                    char cCharAt2 = charSequence.charAt(i18);
                    if (z11) {
                        cCharAt2 = o(cCharAt2);
                    }
                    char c11 = cCharAt2;
                    i10 = index;
                    if (i20 >= strA2.length() || strA2.charAt(i20) != c11) {
                        break;
                    }
                    if (i19 == strA2.length()) {
                        obj = aVar4;
                        index = i18 + 1;
                        break;
                    }
                    i18++;
                    index = i10;
                }
                i17++;
                locale2 = locale;
                obj = obj;
            }
            aVar = obj;
        }
        if (bVar != null && aVar != 0) {
            parsePosition.setIndex(index);
            return k(bVar, aVar);
        }
        if (z10 && !z11) {
            return l(charSequence, parsePosition, Locale.ROOT, true);
        }
        parsePosition.setErrorIndex(index);
        return m0Var;
    }

    public static m0 m(String str, Locale locale) throws ParseException {
        m0 m0VarL = l(str, new ParsePosition(0), locale, true);
        if (m0VarL != null) {
            return m0VarL;
        }
        throw new ParseException(str, 0);
    }

    private static char o(char c10) {
        if (c10 == 224) {
            return 'a';
        }
        if (c10 == 249) {
            return 'u';
        }
        if (c10 == 275) {
            return 'e';
        }
        if (c10 == 299) {
            return 'i';
        }
        if (c10 == 363) {
            return 'u';
        }
        if (c10 == 462) {
            return 'a';
        }
        if (c10 == 464) {
            return 'i';
        }
        if (c10 == 466) {
            return 'o';
        }
        if (c10 == 232 || c10 == 233) {
            return 'e';
        }
        if (c10 == 236 || c10 == 237) {
            return 'i';
        }
        return c10;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public int compareTo(m0 m0Var) {
        if (getClass().equals(m0Var.getClass())) {
            return this.number - ((m0) m0.class.cast(m0Var)).number;
        }
        throw new ClassCastException("Cannot compare different types.");
    }

    public boolean equals(Object obj) {
        return getClass().equals(obj.getClass()) && this.number == ((m0) obj).number;
    }

    public a f() {
        return a.values()[(this.number % 12 != 0 ? r0 : 12) - 1];
    }

    public String g(Locale locale) {
        b bVarH = h();
        a aVarF = f();
        return bVarH.a(locale) + (f113353p.contains(locale.getLanguage()) ? "" : "-") + aVarF.a(locale);
    }

    public int getNumber() {
        return this.number;
    }

    public b h() {
        return b.values()[(this.number % 10 != 0 ? r0 : 10) - 1];
    }

    public int hashCode() {
        return this.number;
    }

    public String i(Locale locale) {
        return f().b(locale);
    }

    public m0 n(int i10) {
        return i10 == 0 ? this : j(net.time4j.base.c.c(net.time4j.base.c.e(this.number - 1, i10), 60) + 1);
    }

    Object readResolve() throws ObjectStreamException {
        return j(this.number);
    }

    public String toString() {
        return g(Locale.ROOT) + "(" + String.valueOf(this.number) + ")";
    }
}