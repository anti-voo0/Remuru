package net.time4j.calendar;

import androidx.camera.camera2.internal.q2;
import androidx.compose.runtime.l2;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.io.StreamCorruptedException;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.time4j.engine.ChronoException;

/* JADX INFO: compiled from: Nengo.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f0 implements net.time4j.engine.j, Serializable {
    public static final net.time4j.engine.c<d> A;
    private static final String[] B;
    private static final f0[] C;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte f113157h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final byte f113158i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final byte f113159j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f113160k = "net.time4j.calendar.japanese.supplemental.era";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final f0[] f113161l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final f0[] f113162m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final f0 f113163n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final f0 f113164o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Map<String, f0> f113165p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Map<String, f0> f113166q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final e f113167r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final e f113168s;
    private static final long serialVersionUID = 5696395761628504723L;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final e f113169t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final f0 f113170u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final f0 f113171v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final f0 f113172w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final f0 f113173x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final f0 f113174y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final f0 f113175z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient int f113176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient long f113177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient String f113178c;
    private final byte court;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient String f113179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient String f113180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final transient String f113181f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final transient String f113182g;
    private final int index;

    /* JADX INFO: compiled from: Nengo.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f113183a;

        static {
            int[] iArr = new int[d.values().length];
            f113183a = iArr;
            try {
                iArr[d.OFFICIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f113183a[d.MODERN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f113183a[d.NORTHERN_COURT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f113183a[d.SOUTHERN_COURT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f113183a[d.EDO_PERIOD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f113183a[d.AZUCHI_MOMOYAMA_PERIOD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f113183a[d.MUROMACHI_PERIOD.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f113183a[d.KAMAKURA_PERIOD.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f113183a[d.HEIAN_PERIOD.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f113183a[d.NARA_PERIOD.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f113183a[d.ASUKA_PERIOD.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    /* JADX INFO: compiled from: Nengo.java */
    static class b implements net.time4j.format.v<f0>, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f113184a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ boolean f113185b = false;
        private static final long serialVersionUID = -1099321098836107792L;

        /* JADX INFO: compiled from: Nengo.java */
        class a implements Comparator<f0> {
            a() {
            }

            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(f0 f0Var, f0 f0Var2) {
                if (f0Var.f113177b < f0Var2.f113177b) {
                    return 1;
                }
                return f0Var.f113177b == f0Var2.f113177b ? 0 : -1;
            }
        }

        private b() {
        }

        private Object readResolve() throws ObjectStreamException {
            return f113184a;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: F0 */
        public int compare(net.time4j.engine.p pVar, net.time4j.engine.p pVar2) {
            f0 f0Var = (f0) pVar.v(this);
            f0 f0Var2 = (f0) pVar2.v(this);
            if (f0Var.f113177b < f0Var2.f113177b) {
                return -1;
            }
            if (f0Var.f113177b > f0Var2.f113177b) {
                return 1;
            }
            return f0Var.court == 1 ? f0Var2.court == 1 ? 0 : 1 : f0Var2.court == 1 ? -1 : 0;
        }

        @Override // net.time4j.format.v
        public void J0(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar) throws IOException, ChronoException {
            appendable.append(((f0) pVar.v(this)).r((Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT), (net.time4j.format.x) dVar.b(net.time4j.format.a.f113525g, net.time4j.format.x.WIDE)));
        }

        @Override // net.time4j.engine.q
        public String S(Locale locale) {
            String str = net.time4j.format.b.f(locale).o().get("L_era");
            return str == null ? "ERA" : str;
        }

        @Override // net.time4j.engine.q
        public boolean Z0() {
            return false;
        }

        @Override // net.time4j.engine.q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public f0 y0() {
            return f0.f113161l[f0.f113161l.length - 1];
        }

        @Override // net.time4j.engine.q
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public f0 Y0() {
            return f0.f113161l[0];
        }

        /* JADX WARN: Removed duplicated region for block: B:45:0x00d9  */
        @Override // net.time4j.format.v
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public f0 z(CharSequence charSequence, ParsePosition parsePosition, net.time4j.engine.d dVar) {
            int length;
            f0 f0Var;
            String strE;
            int i10;
            Locale locale = (Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT);
            net.time4j.format.x xVar = (net.time4j.format.x) dVar.b(net.time4j.format.a.f113525g, net.time4j.format.x.WIDE);
            Map<String, String> mapO = net.time4j.format.b.d("japanese", locale).o();
            int index = parsePosition.getIndex();
            if (index >= charSequence.length()) {
                parsePosition.setErrorIndex(index);
                return null;
            }
            String strN = locale.getLanguage().equals("ru") ? f0.n(charSequence, index) : f0.z(charSequence, index);
            int i11 = 0;
            while (true) {
                if (i11 >= f0.B.length) {
                    length = 0;
                    f0Var = null;
                    break;
                }
                String strA = f0.B[i11];
                net.time4j.format.x xVar2 = net.time4j.format.x.NARROW;
                if (xVar == xVar2) {
                    strA = androidx.camera.core.k.a(strA, "_n");
                }
                String str = mapO.get(strA);
                if (strN.startsWith(str)) {
                    f0Var = f0.C[i11];
                    length = str.length();
                    if (xVar != xVar2 && f0Var != f0.f113172w) {
                        parsePosition.setIndex(index + length);
                        return f0Var;
                    }
                } else {
                    i11++;
                }
            }
            if (strN.length() < 2) {
                if (f0Var != null) {
                    parsePosition.setIndex(index + 1);
                }
                return f0Var;
            }
            List<f0> listA = Collections.EMPTY_LIST;
            if (locale.getLanguage().equals("ja")) {
                int i12 = strN.length() >= 4 ? 4 : 2;
                strE = strN.substring(0, i12);
                f0 f0Var2 = (f0) f0.f113165p.get(strE);
                if (f0Var2 == null && i12 == 4) {
                    strE = strN.substring(0, 2);
                    f0Var2 = (f0) f0.f113165p.get(strE);
                }
                if (f0Var2 != null) {
                    if (f0Var2 == f0Var) {
                        f0Var = null;
                    }
                    listA = Collections.singletonList(f0Var2);
                } else {
                    strE = null;
                }
                i10 = 0;
            } else {
                if (locale.getLanguage().equals("zh")) {
                    int i13 = strN.length() >= 4 ? 4 : 2;
                    strE = strN.substring(0, i13);
                    f0 f0Var3 = (f0) f0.f113166q.get(strE);
                    if (f0Var3 == null && i13 == 4) {
                        strE = strN.substring(0, 2);
                        f0Var3 = (f0) f0.f113166q.get(strE);
                    }
                    if (f0Var3 != null) {
                        if (f0Var3 == f0Var) {
                            f0Var = null;
                        }
                        listA = Collections.singletonList(f0Var3);
                    }
                } else if (locale.getLanguage().equals("ko")) {
                    strE = f0.f113167r.e(strN, index);
                    listA = f0.f113167r.a(strE);
                } else if (locale.getLanguage().equals("ru")) {
                    if (strN.startsWith("Период ")) {
                        i10 = 7;
                        strN = strN.substring(7);
                    } else {
                        i10 = 0;
                    }
                    strE = f0.f113168s.e(strN, index);
                    listA = f0.f113168s.a(strE);
                } else {
                    strE = f0.f113169t.e(strN, index);
                    listA = f0.f113169t.a(strE);
                }
                i10 = 0;
            }
            int size = listA.size();
            if (size != 0 && strE != null) {
                int length2 = strE.length() + i10;
                if (length < length2) {
                    f0Var = null;
                } else if (length > length2) {
                    parsePosition.setIndex(index + length);
                    return f0Var;
                }
                if (size == 1) {
                    f0 f0Var4 = listA.get(0);
                    if (f0Var == null || f0Var4 == f0Var) {
                        parsePosition.setIndex(index + length2);
                        return f0Var4;
                    }
                }
                d dVar2 = (d) dVar.b(f0.A, d.OFFICIAL);
                ArrayList arrayList = new ArrayList(listA);
                if (f0Var != null && !arrayList.contains(f0Var)) {
                    arrayList.add(f0Var);
                }
                Collections.sort(arrayList, new a());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    f0 f0Var5 = (f0) it.next();
                    f0Var5.getClass();
                    if (!dVar2.test(f0Var5)) {
                        it.remove();
                    }
                }
                if (arrayList.size() == 1) {
                    parsePosition.setIndex(index + length2);
                    return (f0) arrayList.get(0);
                }
                if (arrayList.size() > 1 && !((net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART)).c()) {
                    parsePosition.setIndex(index + length2);
                    return (f0) arrayList.get(0);
                }
            } else if (f0Var != null) {
                parsePosition.setIndex(index + length);
                return f0Var;
            }
            return null;
        }

        @Override // net.time4j.engine.q
        public Class<f0> getType() {
            return f0.class;
        }

        @Override // net.time4j.engine.q
        public char l() {
            return 'G';
        }

        @Override // net.time4j.engine.q
        public String name() {
            return "ERA";
        }

        @Override // net.time4j.engine.q
        public boolean s0() {
            return true;
        }

        @Override // net.time4j.engine.q
        public boolean x() {
            return false;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: Nengo.java */
    public static abstract class d implements net.time4j.engine.o<f0> {
        private static final /* synthetic */ d[] $VALUES;
        public static final d ASUKA_PERIOD;
        public static final d AZUCHI_MOMOYAMA_PERIOD;
        public static final d EDO_PERIOD;
        public static final d HEIAN_PERIOD;
        public static final d KAMAKURA_PERIOD;
        public static final d MODERN;
        public static final d MUROMACHI_PERIOD;
        public static final d NARA_PERIOD;
        public static final d NORTHERN_COURT;
        public static final d OFFICIAL;
        public static final d SOUTHERN_COURT;

        /* JADX INFO: compiled from: Nengo.java */
        enum a extends d {
            a(String str, int i10) {
                super(str, i10);
            }

            @Override // net.time4j.engine.o
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public boolean test(f0 f0Var) {
                return f0Var.f113176a >= 710 && f0Var.f113176a < 794;
            }
        }

        /* JADX INFO: compiled from: Nengo.java */
        enum b extends d {
            b(String str, int i10) {
                super(str, i10);
            }

            @Override // net.time4j.engine.o
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public boolean test(f0 f0Var) {
                return f0Var.f113176a >= 538 && f0Var.f113176a < 710;
            }
        }

        /* JADX INFO: compiled from: Nengo.java */
        enum c extends d {
            c(String str, int i10) {
                super(str, i10);
            }

            @Override // net.time4j.engine.o
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public boolean test(f0 f0Var) {
                return f0Var.court != 1;
            }
        }

        /* JADX INFO: renamed from: net.time4j.calendar.f0$d$d, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Nengo.java */
        enum C1224d extends d {
            C1224d(String str, int i10) {
                super(str, i10);
            }

            @Override // net.time4j.engine.o
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public boolean test(f0 f0Var) {
                return f0Var.index >= f0.f113170u.index;
            }
        }

        /* JADX INFO: compiled from: Nengo.java */
        enum e extends d {
            e(String str, int i10) {
                super(str, i10);
            }

            @Override // net.time4j.engine.o
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public boolean test(f0 f0Var) {
                return f0Var.f113176a >= 1603 && f0Var.f113176a < 1868;
            }
        }

        /* JADX INFO: compiled from: Nengo.java */
        enum f extends d {
            f(String str, int i10) {
                super(str, i10);
            }

            @Override // net.time4j.engine.o
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public boolean test(f0 f0Var) {
                return f0Var.f113176a >= 1573 && f0Var.f113176a < 1603;
            }
        }

        /* JADX INFO: compiled from: Nengo.java */
        enum g extends d {
            g(String str, int i10) {
                super(str, i10);
            }

            @Override // net.time4j.engine.o
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public boolean test(f0 f0Var) {
                return f0Var.f113176a >= 1336 && f0Var.f113176a < 1573 && f0Var.court != 1;
            }
        }

        /* JADX INFO: compiled from: Nengo.java */
        enum h extends d {
            h(String str, int i10) {
                super(str, i10);
            }

            @Override // net.time4j.engine.o
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public boolean test(f0 f0Var) {
                return f0Var.court == 1;
            }
        }

        /* JADX INFO: compiled from: Nengo.java */
        enum i extends d {
            i(String str, int i10) {
                super(str, i10);
            }

            @Override // net.time4j.engine.o
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public boolean test(f0 f0Var) {
                return f0Var.court == -1;
            }
        }

        /* JADX INFO: compiled from: Nengo.java */
        enum j extends d {
            j(String str, int i10) {
                super(str, i10);
            }

            @Override // net.time4j.engine.o
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public boolean test(f0 f0Var) {
                return f0Var.f113176a >= 1185 && f0Var.f113176a < 1332;
            }
        }

        /* JADX INFO: compiled from: Nengo.java */
        enum k extends d {
            k(String str, int i10) {
                super(str, i10);
            }

            @Override // net.time4j.engine.o
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public boolean test(f0 f0Var) {
                return f0Var.f113176a >= 794 && f0Var.f113176a < 1185;
            }
        }

        static {
            c cVar = new c("OFFICIAL", 0);
            OFFICIAL = cVar;
            C1224d c1224d = new C1224d("MODERN", 1);
            MODERN = c1224d;
            e eVar = new e("EDO_PERIOD", 2);
            EDO_PERIOD = eVar;
            f fVar = new f("AZUCHI_MOMOYAMA_PERIOD", 3);
            AZUCHI_MOMOYAMA_PERIOD = fVar;
            g gVar = new g("MUROMACHI_PERIOD", 4);
            MUROMACHI_PERIOD = gVar;
            h hVar = new h("NORTHERN_COURT", 5);
            NORTHERN_COURT = hVar;
            i iVar = new i("SOUTHERN_COURT", 6);
            SOUTHERN_COURT = iVar;
            j jVar = new j("KAMAKURA_PERIOD", 7);
            KAMAKURA_PERIOD = jVar;
            k kVar = new k("HEIAN_PERIOD", 8);
            HEIAN_PERIOD = kVar;
            a aVar = new a("NARA_PERIOD", 9);
            NARA_PERIOD = aVar;
            b bVar = new b("ASUKA_PERIOD", 10);
            ASUKA_PERIOD = bVar;
            $VALUES = new d[]{cVar, c1224d, eVar, fVar, gVar, hVar, iVar, jVar, kVar, aVar, bVar};
        }

        private d(String str, int i10) {
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }

        d(String str, int i10, a aVar) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x00f0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x012e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x009c A[Catch: EOFException -> 0x0050, IOException -> 0x015a, TRY_ENTER, TRY_LEAVE, TryCatch #0 {IOException -> 0x015a, blocks: (B:4:0x0045, B:8:0x0053, B:10:0x005a, B:14:0x0084, B:17:0x0091, B:20:0x009c, B:22:0x00a1, B:33:0x00e9, B:36:0x00f0, B:42:0x00fd, B:44:0x0106, B:46:0x010b, B:48:0x0115, B:52:0x012e, B:53:0x014d, B:26:0x00c1), top: B:122:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0106 A[Catch: EOFException -> 0x012b, IOException -> 0x015a, TRY_LEAVE, TryCatch #0 {IOException -> 0x015a, blocks: (B:4:0x0045, B:8:0x0053, B:10:0x005a, B:14:0x0084, B:17:0x0091, B:20:0x009c, B:22:0x00a1, B:33:0x00e9, B:36:0x00f0, B:42:0x00fd, B:44:0x0106, B:46:0x010b, B:48:0x0115, B:52:0x012e, B:53:0x014d, B:26:0x00c1), top: B:122:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x016b  */
    static {
        e eVar;
        f0 f0Var;
        f0 f0Var2;
        DataInputStream dataInputStream;
        byte b10;
        byte b11;
        int i10;
        e eVar2;
        f0 f0Var3;
        String str;
        String str2;
        String str3;
        String str4;
        f0 f0Var4;
        String property;
        f0 f0Var5;
        ArrayList arrayList = new ArrayList(256);
        ArrayList arrayList2 = new ArrayList(16);
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        a aVar = null;
        e eVar3 = new e(aVar);
        e eVar4 = new e(aVar);
        e eVar5 = new e(aVar);
        InputStream inputStreamE = net.time4j.base.d.c().e(net.time4j.base.d.c().f("calendar", f0.class, "data/nengo.data"), true);
        if (inputStreamE == null) {
            try {
                try {
                    inputStreamE = net.time4j.base.d.c().d(f0.class, "data/nengo.data", true);
                    try {
                        dataInputStream = new DataInputStream(inputStreamE);
                        f0Var = null;
                        f0Var2 = null;
                        while (true) {
                            try {
                                short s10 = dataInputStream.readShort();
                                int i11 = dataInputStream.readInt();
                                String utf = dataInputStream.readUTF();
                                String utf2 = dataInputStream.readUTF();
                                String utf3 = dataInputStream.readUTF();
                                String utf4 = dataInputStream.readUTF();
                                b10 = dataInputStream.readByte();
                                b11 = dataInputStream.readByte();
                                ArrayList arrayList3 = new ArrayList(b11);
                                i10 = 0;
                                while (i10 < b11) {
                                    byte b12 = b11;
                                    try {
                                        arrayList3.add(dataInputStream.readUTF());
                                        i10++;
                                        b11 = b12;
                                    } catch (EOFException unused) {
                                        eVar = eVar4;
                                        property = System.getProperty("net.time4j.calendar.japanese.supplemental.era");
                                        if (property == null) {
                                        }
                                        f0[] f0VarArr = (f0[]) arrayList.toArray(new f0[arrayList.size()]);
                                        f113161l = f0VarArr;
                                        f113162m = (f0[]) arrayList2.toArray(new f0[arrayList2.size()]);
                                        f113163n = f0Var5;
                                        f113164o = f0Var2;
                                        f113165p = Collections.unmodifiableMap(map);
                                        f113166q = Collections.unmodifiableMap(map2);
                                        f113167r = eVar3;
                                        f113168s = eVar;
                                        f113169t = eVar5;
                                        f0 f0Var6 = f0VarArr[223];
                                        f113170u = f0Var6;
                                        f0 f0Var7 = f0VarArr[224];
                                        f113171v = f0Var7;
                                        f0 f0Var8 = f0VarArr[225];
                                        f113172w = f0Var8;
                                        f0 f0Var9 = f0VarArr[226];
                                        f113173x = f0Var9;
                                        f0 f0Var10 = f0VarArr[227];
                                        f113174y = f0Var10;
                                        f113175z = f0VarArr[f0VarArr.length - 1];
                                        A = net.time4j.format.a.e("NENGO_SELECTOR", d.class);
                                        B = new String[]{"reiwa", "heisei", "showa", "taisho", "meiji"};
                                        C = new f0[]{f0Var10, f0Var9, f0Var8, f0Var7, f0Var6};
                                    }
                                }
                                String str5 = (String) arrayList3.get(0);
                                if (b10 != 1) {
                                    eVar2 = eVar4;
                                    try {
                                        f0 f0Var11 = new f0(s10, i11, utf, utf2, utf3, utf4, str5, b10, arrayList2.size());
                                        arrayList2.add(f0Var11);
                                        f0Var3 = f0Var11;
                                        str = utf;
                                        str2 = utf2;
                                        str3 = utf3;
                                        str4 = utf4;
                                    } catch (EOFException unused2) {
                                        eVar = eVar2;
                                        property = System.getProperty("net.time4j.calendar.japanese.supplemental.era");
                                        if (property == null) {
                                        }
                                        f0[] f0VarArr2 = (f0[]) arrayList.toArray(new f0[arrayList.size()]);
                                        f113161l = f0VarArr2;
                                        f113162m = (f0[]) arrayList2.toArray(new f0[arrayList2.size()]);
                                        f113163n = f0Var5;
                                        f113164o = f0Var2;
                                        f113165p = Collections.unmodifiableMap(map);
                                        f113166q = Collections.unmodifiableMap(map2);
                                        f113167r = eVar3;
                                        f113168s = eVar;
                                        f113169t = eVar5;
                                        f0 f0Var62 = f0VarArr2[223];
                                        f113170u = f0Var62;
                                        f0 f0Var72 = f0VarArr2[224];
                                        f113171v = f0Var72;
                                        f0 f0Var82 = f0VarArr2[225];
                                        f113172w = f0Var82;
                                        f0 f0Var92 = f0VarArr2[226];
                                        f113173x = f0Var92;
                                        f0 f0Var102 = f0VarArr2[227];
                                        f113174y = f0Var102;
                                        f113175z = f0VarArr2[f0VarArr2.length - 1];
                                        A = net.time4j.format.a.e("NENGO_SELECTOR", d.class);
                                        B = new String[]{"reiwa", "heisei", "showa", "taisho", "meiji"};
                                        C = new f0[]{f0Var102, f0Var92, f0Var82, f0Var72, f0Var62};
                                    }
                                } else {
                                    eVar2 = eVar4;
                                    f0Var3 = new f0(s10, i11, utf, utf2, utf3, utf4, str5, b10, arrayList.size());
                                    str = utf;
                                    str2 = utf2;
                                    str3 = utf3;
                                    str4 = utf4;
                                    arrayList.add(f0Var3);
                                    f0 f0Var12 = f0Var;
                                    if (s10 == 1334) {
                                        f0Var = f0Var3;
                                    } else {
                                        if (s10 == 1394) {
                                            f0Var2 = f0Var3;
                                        }
                                        f0Var = f0Var12;
                                    }
                                }
                                try {
                                    f0Var4 = f0Var;
                                    try {
                                        if (f0Var3.court == 1) {
                                            try {
                                                if (f0Var3.f113176a == 1334) {
                                                    eVar = eVar2;
                                                }
                                                eVar4 = eVar;
                                                f0Var = f0Var4;
                                            } catch (EOFException unused3) {
                                                f0Var = f0Var4;
                                                eVar = eVar2;
                                            }
                                        }
                                        map.put(str, f0Var3);
                                        if (map2.put(str2, f0Var3) == null) {
                                            eVar = eVar2;
                                            throw new IllegalStateException(f0Var3.f113176a + " " + f0Var3.f113179d);
                                        }
                                        eVar3.d(str3, f0Var3);
                                        eVar = eVar2;
                                        try {
                                            eVar.d(str4, f0Var3);
                                            int size = arrayList3.size();
                                            int i12 = 0;
                                            while (i12 < size) {
                                                Object obj = arrayList3.get(i12);
                                                i12++;
                                                eVar5.d((String) obj, f0Var3);
                                            }
                                            eVar4 = eVar;
                                            f0Var = f0Var4;
                                        } catch (EOFException unused4) {
                                        }
                                    } catch (EOFException unused5) {
                                        eVar = eVar2;
                                    }
                                    f0Var = f0Var4;
                                } catch (EOFException unused6) {
                                }
                            } catch (EOFException unused7) {
                                eVar = eVar4;
                            }
                        }
                    } catch (EOFException unused8) {
                        eVar = eVar4;
                        f0Var = null;
                        f0Var2 = null;
                    }
                } catch (IOException e10) {
                    throw new IllegalStateException("Invalid nengo data.", e10);
                }
            } catch (EOFException unused9) {
                f0Var = null;
                f0Var2 = null;
                eVar = eVar4;
                property = System.getProperty("net.time4j.calendar.japanese.supplemental.era");
                if (property == null) {
                }
                f0[] f0VarArr22 = (f0[]) arrayList.toArray(new f0[arrayList.size()]);
                f113161l = f0VarArr22;
                f113162m = (f0[]) arrayList2.toArray(new f0[arrayList2.size()]);
                f113163n = f0Var5;
                f113164o = f0Var2;
                f113165p = Collections.unmodifiableMap(map);
                f113166q = Collections.unmodifiableMap(map2);
                f113167r = eVar3;
                f113168s = eVar;
                f113169t = eVar5;
                f0 f0Var622 = f0VarArr22[223];
                f113170u = f0Var622;
                f0 f0Var722 = f0VarArr22[224];
                f113171v = f0Var722;
                f0 f0Var822 = f0VarArr22[225];
                f113172w = f0Var822;
                f0 f0Var922 = f0VarArr22[226];
                f113173x = f0Var922;
                f0 f0Var1022 = f0VarArr22[227];
                f113174y = f0Var1022;
                f113175z = f0VarArr22[f0VarArr22.length - 1];
                A = net.time4j.format.a.e("NENGO_SELECTOR", d.class);
                B = new String[]{"reiwa", "heisei", "showa", "taisho", "meiji"};
                C = new f0[]{f0Var1022, f0Var922, f0Var822, f0Var722, f0Var622};
            }
        } else {
            dataInputStream = new DataInputStream(inputStreamE);
            f0Var = null;
            f0Var2 = null;
            while (true) {
                short s102 = dataInputStream.readShort();
                int i112 = dataInputStream.readInt();
                String utf5 = dataInputStream.readUTF();
                String utf22 = dataInputStream.readUTF();
                String utf32 = dataInputStream.readUTF();
                String utf42 = dataInputStream.readUTF();
                b10 = dataInputStream.readByte();
                b11 = dataInputStream.readByte();
                ArrayList arrayList32 = new ArrayList(b11);
                i10 = 0;
                while (i10 < b11) {
                }
                String str52 = (String) arrayList32.get(0);
                if (b10 != 1) {
                }
                f0Var4 = f0Var;
                if (f0Var3.court == 1) {
                }
                map.put(str, f0Var3);
                if (map2.put(str2, f0Var3) == null) {
                }
                f0Var = f0Var4;
                eVar4 = eVar;
                f0Var = f0Var4;
            }
        }
        property = System.getProperty("net.time4j.calendar.japanese.supplemental.era");
        if (property == null) {
            String[] strArrSplit = property.split(",");
            int length = strArrSplit.length;
            int i13 = 0;
            net.time4j.l0 l0VarI = null;
            String str6 = null;
            String strN = null;
            String str7 = null;
            String strZ = null;
            String str8 = null;
            while (i13 < length) {
                f0 f0Var13 = f0Var;
                String[] strArr = strArrSplit;
                String[] strArrSplit2 = strArrSplit[i13].split("=");
                if (strArrSplit2.length == 2) {
                    if (strArrSplit2[0].equals("name")) {
                        strZ = z(strArrSplit2[1], 0);
                    } else if (strArrSplit2[0].equals("kanji")) {
                        String str9 = strArrSplit2[1];
                        str7 = str9;
                        if (str9.length() != 2) {
                            throw new IllegalArgumentException("Japanese kanji must be of length 2.");
                        }
                    } else if (strArrSplit2[0].equals("chinese")) {
                        String str10 = strArrSplit2[1];
                        if (str10.length() != 2) {
                            throw new IllegalArgumentException("Chinese kanji must be of length 2.");
                        }
                        str8 = str10;
                    } else if (strArrSplit2[0].equals("korean")) {
                        str6 = strArrSplit2[1];
                    } else if (strArrSplit2[0].equals("russian")) {
                        strN = n(strArrSplit2[1], 0);
                    } else if (strArrSplit2[0].equals("since")) {
                        try {
                            l0VarI = net.time4j.format.expert.n.i(strArrSplit2[1]);
                        } catch (ParseException unused10) {
                        }
                    }
                }
                i13++;
                strArrSplit = strArr;
                f0Var = f0Var13;
            }
            f0Var5 = f0Var;
            if (strZ == null || str7 == null || l0VarI == null) {
                throw new IllegalStateException("Invalid syntax: ".concat(property));
            }
            f0 f0Var14 = (f0) l2.a(arrayList, 1);
            if (!l0VarI.n(f0Var14.v())) {
                throw new IllegalStateException("New Japanese era must be after last defined nengo: " + f0Var14.f113182g);
            }
            String str11 = str8 == null ? str7 : str8;
            String str12 = str6 == null ? strZ : str6;
            String str13 = strN == null ? strZ : strN;
            net.time4j.l0 l0Var = l0VarI;
            f0 f0Var15 = new f0(l0Var.l(), l0Var.d(), str7, str11, str12, str13, strZ, (byte) 0, arrayList.size());
            arrayList.add(f0Var15);
            map.put(str7, f0Var15);
            map2.put(str11, f0Var15);
            eVar3.d(str12, f0Var15);
            eVar.d(str13, f0Var15);
            eVar5.d(strZ, f0Var15);
        } else {
            f0Var5 = f0Var;
        }
        f0[] f0VarArr222 = (f0[]) arrayList.toArray(new f0[arrayList.size()]);
        f113161l = f0VarArr222;
        f113162m = (f0[]) arrayList2.toArray(new f0[arrayList2.size()]);
        f113163n = f0Var5;
        f113164o = f0Var2;
        f113165p = Collections.unmodifiableMap(map);
        f113166q = Collections.unmodifiableMap(map2);
        f113167r = eVar3;
        f113168s = eVar;
        f113169t = eVar5;
        f0 f0Var6222 = f0VarArr222[223];
        f113170u = f0Var6222;
        f0 f0Var7222 = f0VarArr222[224];
        f113171v = f0Var7222;
        f0 f0Var8222 = f0VarArr222[225];
        f113172w = f0Var8222;
        f0 f0Var9222 = f0VarArr222[226];
        f113173x = f0Var9222;
        f0 f0Var10222 = f0VarArr222[227];
        f113174y = f0Var10222;
        f113175z = f0VarArr222[f0VarArr222.length - 1];
        A = net.time4j.format.a.e("NENGO_SELECTOR", d.class);
        B = new String[]{"reiwa", "heisei", "showa", "taisho", "meiji"};
        C = new f0[]{f0Var10222, f0Var9222, f0Var8222, f0Var7222, f0Var6222};
    }

    private f0(int i10, long j10, String str, String str2, String str3, String str4, String str5, byte b10, int i11) {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Missing kanji.");
        }
        if (str5.isEmpty()) {
            throw new IllegalArgumentException("Missing latin transcription.");
        }
        if (b10 > 1 || b10 < -1) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Undefined court byte: ", b10));
        }
        this.f113176a = i10;
        this.f113177b = j10;
        this.f113178c = str;
        this.f113179d = str2;
        this.f113180e = str3;
        this.f113181f = str4;
        this.f113182g = str5;
        this.court = b10;
        this.index = i11;
    }

    public static List<f0> B() {
        return C(d.OFFICIAL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList] */
    public static List<f0> C(d dVar) {
        ?? AsList;
        int i10 = a.f113183a[dVar.ordinal()];
        if (i10 == 1) {
            AsList = Arrays.asList(f113161l);
        } else if (i10 != 3) {
            int iU = u(dVar);
            int iX = x(dVar);
            AsList = new ArrayList((iX - iU) + 1);
            while (iU <= iX) {
                AsList.add(f113161l[iU]);
                iU++;
            }
        } else {
            AsList = Arrays.asList(f113162m);
        }
        return Collections.unmodifiableList(AsList);
    }

    private static f0 E(int i10, boolean z10) {
        return z10 ? f113162m[i10] : f113161l[i10];
    }

    static f0 F(int i10) {
        return f113161l[i10];
    }

    public static f0 G(String str) {
        f0 f0Var = f113165p.get(str);
        if (f0Var != null) {
            return f0Var;
        }
        throw new IllegalArgumentException(q2.a("Could not find any nengo for Japanese kanji: ", str));
    }

    public static f0 H(int i10) {
        return I(i10, d.OFFICIAL);
    }

    public static f0 I(int i10, d dVar) {
        f0 f0Var;
        f0 f0Var2;
        f0 f0Var3 = null;
        if (i10 >= 701) {
            int i11 = a.f113183a[dVar.ordinal()];
            if (i11 == 1) {
                if (i10 >= 1873) {
                    return I(i10, d.MODERN);
                }
                int length = f113161l.length - 1;
                int i12 = 0;
                while (i12 <= length) {
                    int i13 = (i12 + length) >> 1;
                    if (f113161l[i13].f113176a <= i10) {
                        i12 = i13 + 1;
                    } else {
                        length = i13 - 1;
                    }
                }
                if (i12 != 0) {
                    return f113161l[i12 - 1];
                }
            } else if (i11 == 2) {
                int iU = u(dVar);
                for (int length2 = f113161l.length - 1; length2 >= iU; length2--) {
                    f0Var = f113161l[length2];
                    if (f0Var.f113176a <= i10) {
                        f0Var3 = f0Var;
                        break;
                    }
                }
            } else if (i11 != 3) {
                if (i11 != 4) {
                    int iU2 = u(dVar);
                    int iX = x(dVar);
                    f0[] f0VarArr = f113161l;
                    if (i10 >= f0VarArr[iU2].f113176a && i10 <= f0VarArr[iX + 1].f113176a) {
                        while (iX >= iU2) {
                            f0Var = f113161l[iX];
                            if (f0Var.f113176a <= i10) {
                                f0Var3 = f0Var;
                                break;
                            }
                            iX--;
                        }
                    }
                } else if (i10 >= 1334 && i10 <= 1393) {
                    int i14 = f113164o.index - 1;
                    while (true) {
                        f0Var2 = f113161l[i14];
                        if (f0Var2.court != -1) {
                            break;
                        }
                        if (f0Var2.f113176a <= i10) {
                            break;
                        }
                        i14--;
                    }
                    f0Var3 = f0Var2;
                }
            } else if (i10 >= 1332 && i10 <= 1394) {
                for (int length3 = f113162m.length - 1; length3 >= 0; length3--) {
                    f0Var2 = f113162m[length3];
                    if (f0Var2.f113176a <= i10) {
                        f0Var3 = f0Var2;
                    }
                }
            }
        }
        if (f0Var3 != null) {
            return f0Var3;
        }
        throw new IllegalArgumentException("Could not find nengo for year=" + i10 + ", selector=" + dVar + ".");
    }

    public static List<f0> J(String str) {
        String strZ = z(str, 0);
        e eVar = f113169t;
        return eVar.a(eVar.e(strZ, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String n(CharSequence charSequence, int i10) {
        int iMin = Math.min(charSequence.length(), i10 + 32);
        StringBuilder sb2 = null;
        int i11 = i10;
        boolean z10 = true;
        while (i11 < iMin) {
            char cCharAt = charSequence.charAt(i11);
            char upperCase = z10 ? Character.toUpperCase(cCharAt) : Character.toLowerCase(cCharAt);
            boolean z11 = cCharAt == ' ';
            if (sb2 != null || upperCase != cCharAt) {
                if (sb2 == null) {
                    sb2 = new StringBuilder(32);
                    sb2.append(charSequence.subSequence(i10, i11));
                }
                sb2.append(upperCase);
            }
            i11++;
            z10 = z11;
        }
        return sb2 == null ? charSequence.subSequence(i10, iMin).toString() : sb2.toString();
    }

    private Object readResolve() throws ObjectStreamException {
        try {
            int i10 = this.index;
            boolean z10 = true;
            if (this.court != 1) {
                z10 = false;
            }
            return E(i10, z10);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new StreamCorruptedException();
        }
    }

    private static int u(d dVar) {
        switch (a.f113183a[dVar.ordinal()]) {
            case 2:
                return f113170u.index;
            case 3:
            default:
                return 0;
            case 4:
                return f113163n.index;
            case 5:
                return 188;
            case 6:
                return org.objectweb.asm.w.f117736t3;
            case 7:
                return f113163n.index + 1;
            case 8:
                return org.objectweb.asm.w.P1;
            case 9:
                return 15;
            case 10:
                return 3;
        }
    }

    private static int x(d dVar) {
        switch (a.f113183a[dVar.ordinal()]) {
            case 3:
                return f113162m.length - 1;
            case 4:
                return f113163n.index + 8;
            case 5:
                return f113170u.index - 1;
            case 6:
                return org.objectweb.asm.w.f117746v3;
            case 7:
                return 184;
            case 8:
                return f113163n.index - 1;
            case 9:
                return 102;
            case 10:
                return 14;
            case 11:
                return 2;
            default:
                return f113161l.length - 1;
        }
    }

    static String z(CharSequence charSequence, int i10) {
        int iMin = Math.min(charSequence.length(), i10 + 32);
        StringBuilder sb2 = null;
        for (int i11 = i10; i11 < iMin; i11++) {
            char cCharAt = charSequence.charAt(i11);
            char c10 = 362;
            char c11 = 363;
            char upperCase = 332;
            char lowerCase = 333;
            if (i11 == i10) {
                if (cCharAt != 212 && cCharAt != 244 && cCharAt != 333) {
                    upperCase = Character.toUpperCase(cCharAt);
                }
                if (cCharAt != 219 && cCharAt != 251 && cCharAt != 363) {
                    c10 = upperCase;
                }
            } else {
                if (cCharAt != 212 && cCharAt != 244 && cCharAt != 332) {
                    lowerCase = Character.toLowerCase(cCharAt);
                }
                if (cCharAt != 219 && cCharAt != 251 && cCharAt != 362) {
                    c11 = lowerCase;
                }
                c10 = c11;
            }
            if (cCharAt == '\'') {
                c10 = 8217;
            }
            if (cCharAt == ' ') {
                c10 = org.objectweb.asm.signature.b.f117578c;
            }
            if (sb2 != null || c10 != cCharAt) {
                if (sb2 == null) {
                    sb2 = new StringBuilder(32);
                    sb2.append(charSequence.subSequence(i10, i11));
                }
                sb2.append(c10);
            }
        }
        return sb2 == null ? charSequence.subSequence(i10, iMin).toString() : sb2.toString();
    }

    public boolean A() {
        return this.index >= f113170u.index;
    }

    public boolean D(d dVar) {
        return dVar.test(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f0) {
            f0 f0Var = (f0) obj;
            if (this.f113176a == f0Var.f113176a && this.f113177b == f0Var.f113177b && this.f113178c.equals(f0Var.f113178c) && this.f113182g.equals(f0Var.f113182g) && this.court == f0Var.court) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f113177b;
        return (int) (j10 ^ (j10 >>> 32));
    }

    @Override // net.time4j.engine.j
    public String name() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f113182g);
        sb2.append(" (");
        f0 f0VarO = o();
        if (f0VarO != null) {
            sb2.append(this.f113176a);
            sb2.append(org.objectweb.asm.signature.b.f117578c);
            sb2.append(f0VarO.f113176a);
        } else {
            sb2.append("since ");
            sb2.append(this.f113176a);
        }
        sb2.append(')');
        return sb2.toString();
    }

    public f0 o() {
        if (this.court == 1) {
            int i10 = this.index;
            f0[] f0VarArr = f113162m;
            return i10 == f0VarArr.length - 1 ? f113164o : f0VarArr[i10 + 1];
        }
        int i11 = this.index;
        f0[] f0VarArr2 = f113161l;
        if (i11 == f0VarArr2.length - 1) {
            return null;
        }
        return f0VarArr2[i11 + 1];
    }

    public f0 p() {
        if (this.court == 1) {
            int i10 = this.index;
            return i10 == 0 ? f113161l[f113163n.index - 1] : f113162m[i10 - 1];
        }
        int i11 = this.index;
        if (i11 == 0) {
            return null;
        }
        return f113161l[i11 - 1];
    }

    public String q(Locale locale) {
        return r(locale, net.time4j.format.x.WIDE);
    }

    public String r(Locale locale, net.time4j.format.x xVar) {
        String strConcat;
        if (locale.getLanguage().isEmpty()) {
            return this.f113182g;
        }
        int i10 = this.index;
        if (i10 < f113170u.index || i10 > f113175z.index || locale.getLanguage().equals("ru")) {
            if (locale.getLanguage().equals("ja")) {
                return this.f113178c;
            }
            if (locale.getLanguage().equals("zh")) {
                return this.f113179d;
            }
            if (locale.getLanguage().equals("ko")) {
                return this.f113180e;
            }
            if (!locale.getLanguage().equals("ru")) {
                return this.f113182g;
            }
            return "Период " + this.f113181f;
        }
        int i11 = 0;
        while (true) {
            f0[] f0VarArr = C;
            if (i11 >= f0VarArr.length) {
                strConcat = null;
                break;
            }
            if (equals(f0VarArr[i11])) {
                strConcat = B[i11];
                break;
            }
            i11++;
        }
        if (strConcat == null) {
            throw new IllegalStateException("Modern nengos need an update.");
        }
        if (xVar == net.time4j.format.x.NARROW) {
            strConcat = strConcat.concat("_n");
        }
        return net.time4j.format.b.d("japanese", locale).o().get(strConcat);
    }

    public int s() {
        return this.f113176a;
    }

    int t() {
        return this.index;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f113182g);
        sb2.append(' ');
        sb2.append(this.f113178c);
        sb2.append(' ');
        f0 f0VarO = o();
        if (f0VarO != null) {
            sb2.append(this.f113176a);
            sb2.append(org.objectweb.asm.signature.b.f117578c);
            sb2.append(f0VarO.f113176a);
        } else {
            sb2.append("since ");
            sb2.append(this.f113176a);
        }
        if (this.court != 0) {
            sb2.append(" (");
            sb2.append(this.court == 1 ? 'N' : 'S');
            sb2.append(')');
        }
        return sb2.toString();
    }

    public net.time4j.l0 v() {
        return net.time4j.l0.C1(this.f113177b, net.time4j.engine.b0.UTC);
    }

    long w() {
        return this.f113177b;
    }

    int y() {
        int length;
        int i10;
        if (d.NORTHERN_COURT.test(this)) {
            length = (this.index - f113162m.length) + f113164o.index;
            i10 = f113172w.index;
        } else {
            length = this.index;
            i10 = f113172w.index;
        }
        return (length - i10) + 1;
    }

    /* JADX INFO: compiled from: Nengo.java */
    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private c f113192a;

        private e() {
            this.f113192a = null;
        }

        private static c b(c cVar, String str, int i10) {
            if (cVar == null) {
                return null;
            }
            char cCharAt = str.charAt(i10);
            return cCharAt < cVar.f113187a ? b(cVar.f113188b, str, i10) : cCharAt > cVar.f113187a ? b(cVar.f113190d, str, i10) : i10 < str.length() + (-1) ? b(cVar.f113189c, str, i10 + 1) : cVar;
        }

        private static c c(c cVar, String str, f0 f0Var, int i10) {
            char cCharAt = str.charAt(i10);
            if (cVar == null) {
                cVar = new c(null);
                cVar.f113187a = cCharAt;
            }
            if (cCharAt < cVar.f113187a) {
                cVar.f113188b = c(cVar.f113188b, str, f0Var, i10);
                return cVar;
            }
            if (cCharAt > cVar.f113187a) {
                cVar.f113190d = c(cVar.f113190d, str, f0Var, i10);
                return cVar;
            }
            if (i10 < str.length() - 1) {
                cVar.f113189c = c(cVar.f113189c, str, f0Var, i10 + 1);
                return cVar;
            }
            if (cVar.f113191e == null) {
                cVar.f113191e = new ArrayList();
            }
            cVar.f113191e.add(f0Var);
            return cVar;
        }

        List<f0> a(String str) {
            if (str == null || str.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            c cVarB = b(this.f113192a, str, 0);
            return cVarB == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(cVarB.f113191e);
        }

        void d(String str, f0 f0Var) {
            if (str.isEmpty()) {
                throw new IllegalArgumentException("Empty key cannot be inserted.");
            }
            this.f113192a = c(this.f113192a, str, f0Var, 0);
        }

        String e(CharSequence charSequence, int i10) {
            c cVar = this.f113192a;
            int length = charSequence.length();
            int i11 = i10;
            int i12 = i11;
            while (cVar != null && i11 < length) {
                char cCharAt = charSequence.charAt(i11);
                if (cCharAt < cVar.f113187a) {
                    cVar = cVar.f113188b;
                } else if (cCharAt > cVar.f113187a) {
                    cVar = cVar.f113190d;
                } else {
                    i11++;
                    if (cVar.f113191e != null) {
                        i12 = i11;
                    }
                    cVar = cVar.f113189c;
                }
            }
            if (i10 >= i12) {
                return null;
            }
            return charSequence.subSequence(i10, i12).toString();
        }

        /* synthetic */ e(a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: Nengo.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private char f113187a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c f113188b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c f113189c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f113190d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private List<f0> f113191e;

        private c() {
            this.f113187a = (char) 0;
            this.f113188b = null;
            this.f113189c = null;
            this.f113190d = null;
            this.f113191e = null;
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }
}