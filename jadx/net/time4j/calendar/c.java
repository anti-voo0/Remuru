package net.time4j.calendar;

import java.util.Locale;

/* JADX INFO: compiled from: ChineseEra.java */
/* JADX INFO: loaded from: classes7.dex */
public enum c implements net.time4j.engine.j {
    QING_SHUNZHI_1644_1662,
    QING_KANGXI_1662_1723,
    QING_YONGZHENG_1723_1736,
    QING_QIANLONG_1736_1796,
    QING_JIAQING_1796_1821,
    QING_DAOGUANG_1821_1851,
    QING_XIANFENG_1851_1862,
    QING_TONGZHI_1862_1875,
    QING_GUANGXU_1875_1909,
    QING_XUANTONG_1909_1912,
    YELLOW_EMPEROR;

    /* JADX INFO: compiled from: ChineseEra.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f113147a;

        static {
            int[] iArr = new int[c.values().length];
            f113147a = iArr;
            try {
                iArr[c.QING_SHUNZHI_1644_1662.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f113147a[c.QING_KANGXI_1662_1723.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f113147a[c.QING_YONGZHENG_1723_1736.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f113147a[c.QING_QIANLONG_1736_1796.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f113147a[c.QING_JIAQING_1796_1821.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f113147a[c.QING_DAOGUANG_1821_1851.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f113147a[c.QING_XIANFENG_1851_1862.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f113147a[c.QING_TONGZHI_1862_1875.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f113147a[c.QING_GUANGXU_1875_1909.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f113147a[c.QING_XUANTONG_1909_1912.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f113147a[c.YELLOW_EMPEROR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public String a(Locale locale) {
        return b(locale, net.time4j.format.x.WIDE);
    }

    public String b(Locale locale, net.time4j.format.x xVar) {
        String language = locale.getLanguage();
        switch (a.f113147a[ordinal()]) {
            case 1:
                return language.equals("zh") ? "順治" : language.isEmpty() ? "Shunzhi" : "Shùnzhì";
            case 2:
                return language.equals("zh") ? "康熙" : language.isEmpty() ? "Kangxi" : "Kāngxī";
            case 3:
                return language.equals("zh") ? "雍正" : language.isEmpty() ? "Yongzheng" : "Yōngzhèng";
            case 4:
                return language.equals("zh") ? "乾隆" : language.isEmpty() ? "Qianlong" : "Qiánlóng";
            case 5:
                return language.equals("zh") ? "嘉慶" : language.isEmpty() ? "Jiaqing" : "Jiāqìng";
            case 6:
                return language.equals("zh") ? "道光" : language.isEmpty() ? "Daoguang" : "Dàoguāng";
            case 7:
                return language.equals("zh") ? "咸豐" : language.isEmpty() ? "Xianfeng" : "Xiánfēng";
            case 8:
                return language.equals("zh") ? "同治" : language.isEmpty() ? "Tongzhi" : "Tóngzhì";
            case 9:
                return language.equals("zh") ? "光緒" : language.isEmpty() ? "Guangxu" : "Guāngxù";
            case 10:
                return language.equals("zh") ? "宣統" : language.isEmpty() ? "Xuantong" : "Xuāntǒng";
            case 11:
                return language.equals("zh") ? "黄帝紀年" : xVar == net.time4j.format.x.WIDE ? language.isEmpty() ? "Anno Huangdi" : "Anno Huángdì" : xVar == net.time4j.format.x.NARROW ? "H" : language.isEmpty() ? "Huangdi" : "Huángdì";
            default:
                throw new UnsupportedOperationException("Not yet implemented: " + name());
        }
    }

    int c() {
        switch (a.f113147a[ordinal()]) {
            case 1:
                return 18;
            case 2:
                return 61;
            case 3:
                return 13;
            case 4:
                return 60;
            case 5:
                return 25;
            case 6:
                return 30;
            case 7:
                return 11;
            case 8:
                return 13;
            case 9:
                return 34;
            case 10:
                return 3;
            case 11:
                return 5697;
            default:
                throw new UnsupportedOperationException("Not yet implemented: " + name());
        }
    }

    int d() {
        return this == YELLOW_EMPEROR ? 4343 : 1;
    }

    int e() {
        switch (a.f113147a[ordinal()]) {
            case 1:
                return 1644;
            case 2:
                return 1662;
            case 3:
                return 1723;
            case 4:
                return 1736;
            case 5:
                return 1796;
            case 6:
                return 1821;
            case 7:
                return 1851;
            case 8:
                return 1862;
            case 9:
                return 1875;
            case 10:
                return 1909;
            case 11:
                return -2697;
            default:
                throw new UnsupportedOperationException("Not yet implemented: " + name());
        }
    }

    public boolean f() {
        return ordinal() <= QING_XUANTONG_1909_1912.ordinal();
    }
}