package net.time4j.calendar;

import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: SolarTerm.java */
/* JADX INFO: loaded from: classes7.dex */
public enum n0 {
    MINOR_01_LICHUN_315,
    MAJOR_01_YUSHUI_330,
    MINOR_02_JINGZHE_345,
    MAJOR_02_CHUNFEN_000,
    MINOR_03_QINGMING_015,
    MAJOR_03_GUYU_030,
    MINOR_04_LIXIA_045,
    MAJOR_04_XIAOMAN_060,
    MINOR_05_MANGZHONG_075,
    MAJOR_05_XIAZHI_090,
    MINOR_06_XIAOSHU_105,
    MAJOR_06_DASHU_120,
    MINOR_07_LIQIU_135,
    MAJOR_07_CHUSHU_150,
    MINOR_08_BAILU_165,
    MAJOR_08_QIUFEN_180,
    MINOR_09_HANLU_195,
    MAJOR_09_SHUANGJIANG_210,
    MINOR_10_LIDONG_225,
    MAJOR_10_XIAOXUE_240,
    MINOR_11_DAXUE_255,
    MAJOR_11_DONGZHI_270,
    MINOR_12_XIAOHAN_285,
    MAJOR_12_DAHAN_300;

    private static final double MEAN_TROPICAL_YEAR = 365.242189d;
    private static final n0[] ENUMS = values();
    private static final String[] SIMPLE = {"lichun", "yushui", "jingzhe", "chunfen", "qingming", "guyu", "lixia", "xiaoman", "mangzhong", "xiazhi", "xiaoshu", "dashu", "liqiu", "chushu", "bailu", "qiufen", "hanlu", "shuangjiang", "lidong", "xiaoxue", "daxue", "dongzhi", "xiaohan", "dahan"};
    private static final String[] TRANSSCRIPTION = {"lìchūn", "yǔshuǐ", "jīngzhé", "chūnfēn", "qīngmíng", "gǔyǔ", "lìxià", "xiǎomǎn", "mángzhòng", "xiàzhì", "xiǎoshǔ", "dàshǔ", "lìqiū", "chǔshǔ", "báilù", "qiūfēn", "hánlù", "shuāngjiàng", "lìdōng", "xiǎoxuě", "dàxuě", "dōngzhì", "xiǎohán", "dàhán"};
    private static final String[] CHINESE_SIMPLIFIED = {"立春", "雨水", "惊蛰", "春分", "清明", "谷雨", "立夏", "小满", "芒种", "夏至", "小暑", "大暑", "立秋", "处暑", "白露", "秋分", "寒露", "霜降", "立冬", "小雪", "大雪", "冬至", "小寒", "大寒"};
    private static final String[] CHINESE_TRADITIONAL = {"立春", "雨水", "驚蟄", "春分", "清明", "穀雨", "立夏", "小滿", "芒種", "夏至", "小暑", "大暑", "立秋", "處暑", "白露", "秋分", "寒露", "霜降", "立冬", "小雪", "大雪", "冬至", "小寒", "大寒"};
    private static final String[] KOREAN = {"입춘", "우수", "경칩", "춘분", "청명", "곡우", "입하", "소만", "망종", "하지", "소서", "대서", "입추", "처서", "백로", "추분", "한로", "상강", "입동", "소설", "대설", "동지", "소한", "대한"};
    private static final String[] VIETNAMESE = {"Lập xuân", "Vũ thủy", "Kinh trập", "Xuân phân", "Thanh minh", "Cốc vũ", "Lập hạ", "Tiểu mãn", "Mang chủng", "Hạ chí", "Tiểu thử", "Đại thử", "Lập thu", "Xử thử", "Bạch lộ", "Thu phân", "Hàn lộ", "Sương giáng", "Lập đông", "Tiểu tuyết", "Đại tuyết", "Đông chí", "Tiểu hàn", "Đại hàn"};
    private static final String[] JAPANESE = {"立春", "雨水", "啓蟄", "春分", "清明", "穀雨", "立夏", "小満", "芒種", "夏至", "小暑", "大暑", "立秋", "処暑", "白露", "秋分", "寒露", "霜降", "立冬", "小雪", "大雪", "冬至", "小寒", "大寒"};

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* JADX INFO: compiled from: SolarTerm.java */
    class a<D> implements net.time4j.engine.v<D> {
        a() {
        }

        /* JADX WARN: Incorrect return type in method signature: (TD;)TD; */
        @Override // net.time4j.engine.v
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public j apply(j jVar) {
            return n0.this.o(n0.MINOR_01_LICHUN_315.o(jVar.s0().f(net.time4j.l0.x1(((net.time4j.l0) jVar.j0(net.time4j.l0.class)).l(), 1, 1).d())));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* JADX INFO: compiled from: SolarTerm.java */
    class b<D> implements net.time4j.engine.v<D> {
        b() {
        }

        /* JADX WARN: Incorrect return type in method signature: (TD;)TD; */
        @Override // net.time4j.engine.v
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public j apply(j jVar) {
            return n0.this.o(jVar.s0().f(n0.k(jVar)));
        }
    }

    private net.time4j.d0 b(net.time4j.d0 d0Var) {
        double dE = e();
        double dE2 = net.time4j.calendar.astro.e.k(d0Var).e();
        double dJ = ((j(dE - u(dE2)) * MEAN_TROPICAL_YEAR) / 360.0d) + dE2;
        double dMax = Math.max(dE2, dJ - 5.0d);
        double d10 = dJ + 5.0d;
        while (true) {
            double d11 = (dMax + d10) / 2.0d;
            if (d10 - dMax < 1.0E-5d) {
                return net.time4j.calendar.astro.e.j(d11).s();
            }
            if (j(u(d11) - dE) < 180.0d) {
                d10 = d11;
            } else {
                dMax = d11;
            }
        }
    }

    private static String[] f(Locale locale) {
        return locale.getLanguage().equals("zh") ? locale.getCountry().equals("TW") ? CHINESE_TRADITIONAL : CHINESE_SIMPLIFIED : locale.getLanguage().equals("ko") ? KOREAN : locale.getLanguage().equals("vi") ? VIETNAMESE : locale.getLanguage().equals("ja") ? JAPANESE : locale.getLanguage().isEmpty() ? SIMPLE : TRANSSCRIPTION;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <D extends j<?, D>> List<D> i(int i10, Class<D> cls) {
        ArrayList arrayList = new ArrayList(24);
        j jVarO = MINOR_01_LICHUN_315.o((j) net.time4j.l0.x1(i10, 1, 1).j0(cls));
        arrayList.add(jVarO);
        n0[] n0VarArrValues = values();
        for (int i11 = 1; i11 < 24; i11++) {
            jVarO = n0VarArrValues[i11].o(jVarO);
            arrayList.add(jVarO);
        }
        return arrayList;
    }

    private static double j(double d10) {
        return d10 - (Math.floor(d10 / 360.0d) * 360.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <D extends j<?, ?>> long k(D d10) {
        return d10.s0().v(d10.t0(), d10.J0().getNumber());
    }

    public static n0 l(net.time4j.d0 d0Var) {
        return ENUMS[(((int) Math.floor(u(net.time4j.calendar.astro.e.k(d0Var).e()) / 15.0d)) + 3) % 24];
    }

    public static n0 m(int i10) {
        if (i10 < 1 || i10 > 12) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Out of range: ", i10));
        }
        return ENUMS[(i10 * 2) - 1];
    }

    public static n0 n(int i10) {
        if (i10 < 1 || i10 > 12) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Out of range: ", i10));
        }
        return ENUMS[(i10 - 1) * 2];
    }

    public static n0 p(CharSequence charSequence, Locale locale) throws ParseException {
        n0 n0VarQ = q(charSequence, locale, new ParsePosition(0));
        if (n0VarQ != null) {
            return n0VarQ;
        }
        throw new ParseException("Cannot parse: " + ((Object) charSequence), 0);
    }

    static n0 q(CharSequence charSequence, Locale locale, ParsePosition parsePosition) {
        String[] strArrF = f(locale);
        boolean zIsEmpty = locale.getLanguage().isEmpty();
        int index = parsePosition.getIndex();
        for (int i10 = 0; i10 < strArrF.length; i10++) {
            String str = strArrF[i10];
            String string = charSequence.subSequence(index, Math.min(charSequence.length(), str.length() + index)).toString();
            if ((zIsEmpty && string.equalsIgnoreCase(str)) || string.equals(str)) {
                parsePosition.setIndex(str.length() + parsePosition.getIndex());
                return ENUMS[i10];
            }
        }
        if (!locale.getLanguage().isEmpty() && strArrF == TRANSSCRIPTION) {
            return q(charSequence, Locale.ROOT, parsePosition);
        }
        parsePosition.setErrorIndex(parsePosition.getIndex());
        return null;
    }

    static double u(double d10) {
        return net.time4j.calendar.astro.k.TIME4J.f(d10, "solar-longitude");
    }

    public String c(Locale locale) {
        return f(locale)[ordinal()];
    }

    public int d() {
        return (ordinal() / 2) + 1;
    }

    public int e() {
        return ((ordinal() + 21) % 24) * 15;
    }

    public boolean g() {
        return ordinal() % 2 == 1;
    }

    public boolean h() {
        return ordinal() % 2 == 0;
    }

    public <D extends j<?, D>> D o(D d10) {
        h hVarS0 = d10.s0();
        long jD = d10.d();
        return (D) hVarS0.f(b(hVarS0.s(jD)).o1(hVarS0.n(jD)).K0().d());
    }

    public n0 r(int i10) {
        return ENUMS[net.time4j.base.c.c(ordinal() + i10, 24)];
    }

    public <D extends j<?, D>> net.time4j.engine.v<D> s() {
        return new a();
    }

    public <D extends j<?, D>> net.time4j.engine.v<D> t() {
        return new b();
    }
}