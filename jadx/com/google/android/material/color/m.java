package com.google.android.material.color;

import android.content.Context;
import android.util.Pair;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: ColorResourcesTableCreator.java */
/* JADX INFO: loaded from: classes4.dex */
final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final short f78659a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final short f78660b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final short f78661c = 512;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final short f78662d = 513;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final short f78663e = 514;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final byte f78664f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final byte f78665g = 127;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static byte f78667i;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f78666h = "color";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final d f78668j = new d(1, "android");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Comparator<b> f78669k = new a();

    /* JADX INFO: compiled from: ColorResourcesTableCreator.java */
    class a implements Comparator<b> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(b bVar, b bVar2) {
            return bVar.f78672c - bVar2.f78672c;
        }
    }

    /* JADX INFO: compiled from: ColorResourcesTableCreator.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte f78670a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte f78671b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final short f78672c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f78673d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @androidx.annotation.l
        private final int f78674e;

        b(int i10, String str, int i11) {
            this.f78673d = str;
            this.f78674e = i11;
            this.f78672c = (short) (65535 & i10);
            this.f78671b = (byte) ((i10 >> 16) & 255);
            this.f78670a = (byte) ((i10 >> 24) & 255);
        }
    }

    /* JADX INFO: compiled from: ColorResourcesTableCreator.java */
    private static class c {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final short f78675f = 288;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final int f78676g = 128;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f78677a = new e(m.f78661c, f78675f, c());

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f78678b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final h f78679c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final h f78680d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final k f78681e;

        c(d dVar, List<b> list) {
            this.f78678b = dVar;
            this.f78679c = new h(false, b(list));
            this.f78680d = new h(true, a(list));
            this.f78681e = new k(list);
        }

        private String[] a(List<b> list) {
            String[] strArr = new String[list.size()];
            for (int i10 = 0; i10 < list.size(); i10++) {
                strArr[i10] = list.get(i10).f78673d;
            }
            return strArr;
        }

        private String[] b(List<b> list) {
            int i10 = 0;
            if (list.isEmpty()) {
                return new String[0];
            }
            int i11 = list.get(0).f78671b;
            String[] strArr = new String[i11];
            while (true) {
                int i12 = i11 - 1;
                if (i10 >= i12) {
                    strArr[i12] = "color";
                    return strArr;
                }
                StringBuilder sb2 = new StringBuilder("?");
                int i13 = i10 + 1;
                sb2.append(i13);
                strArr[i10] = sb2.toString();
                i10 = i13;
            }
        }

        int c() {
            return this.f78679c.a() + 288 + this.f78680d.a() + this.f78681e.b();
        }

        void d(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            this.f78677a.a(byteArrayOutputStream);
            byteArrayOutputStream.write(m.l(this.f78678b.f78682a));
            char[] charArray = this.f78678b.f78683b.toCharArray();
            for (int i10 = 0; i10 < 128; i10++) {
                if (i10 < charArray.length) {
                    byteArrayOutputStream.write(m.h(charArray[i10]));
                } else {
                    byteArrayOutputStream.write(m.h((char) 0));
                }
            }
            byteArrayOutputStream.write(m.l(288));
            byteArrayOutputStream.write(m.l(0));
            byteArrayOutputStream.write(m.l(this.f78679c.a() + 288));
            byteArrayOutputStream.write(m.l(0));
            byteArrayOutputStream.write(m.l(0));
            this.f78679c.c(byteArrayOutputStream);
            this.f78680d.c(byteArrayOutputStream);
            this.f78681e.c(byteArrayOutputStream);
        }
    }

    /* JADX INFO: compiled from: ColorResourcesTableCreator.java */
    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f78682a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f78683b;

        d(int i10, String str) {
            this.f78682a = i10;
            this.f78683b = str;
        }
    }

    /* JADX INFO: compiled from: ColorResourcesTableCreator.java */
    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final short f78684a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final short f78685b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f78686c;

        e(short s10, short s11, int i10) {
            this.f78684a = s10;
            this.f78685b = s11;
            this.f78686c = i10;
        }

        void a(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            byteArrayOutputStream.write(m.m(this.f78684a));
            byteArrayOutputStream.write(m.m(this.f78685b));
            byteArrayOutputStream.write(m.l(this.f78686c));
        }
    }

    /* JADX INFO: compiled from: ColorResourcesTableCreator.java */
    private static class f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final short f78687c = 8;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final short f78688d = 2;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final short f78689e = 8;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final byte f78690f = 28;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final int f78691g = 16;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f78692a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f78693b;

        f(int i10, @androidx.annotation.l int i11) {
            this.f78692a = i10;
            this.f78693b = i11;
        }

        void a(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            byteArrayOutputStream.write(m.m((short) 8));
            byteArrayOutputStream.write(m.m((short) 2));
            byteArrayOutputStream.write(m.l(this.f78692a));
            byteArrayOutputStream.write(m.m((short) 8));
            byteArrayOutputStream.write(new byte[]{0, 28});
            byteArrayOutputStream.write(m.l(this.f78693b));
        }
    }

    /* JADX INFO: compiled from: ColorResourcesTableCreator.java */
    private static class g {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final short f78694e = 12;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f78695a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f78696b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List<c> f78698d = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final h f78697c = new h(false, new String[0]);

        g(Map<d, List<b>> map) {
            this.f78696b = map.size();
            for (Map.Entry<d, List<b>> entry : map.entrySet()) {
                List<b> value = entry.getValue();
                Collections.sort(value, m.f78669k);
                this.f78698d.add(new c(entry.getKey(), value));
            }
            this.f78695a = new e((short) 2, f78694e, a());
        }

        private int a() {
            Iterator<c> it = this.f78698d.iterator();
            int iC = 0;
            while (it.hasNext()) {
                iC += it.next().c();
            }
            return this.f78697c.a() + 12 + iC;
        }

        void b(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            this.f78695a.a(byteArrayOutputStream);
            byteArrayOutputStream.write(m.l(this.f78696b));
            this.f78697c.c(byteArrayOutputStream);
            Iterator<c> it = this.f78698d.iterator();
            while (it.hasNext()) {
                it.next().d(byteArrayOutputStream);
            }
        }
    }

    /* JADX INFO: compiled from: ColorResourcesTableCreator.java */
    private static class h {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final short f78699m = 28;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final int f78700n = 256;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final int f78701o = -1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f78702a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f78703b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f78704c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f78705d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f78706e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final List<Integer> f78707f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final List<Integer> f78708g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final List<byte[]> f78709h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final List<List<i>> f78710i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final boolean f78711j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final int f78712k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f78713l;

        h(String... strArr) {
            this(false, strArr);
        }

        private Pair<byte[], List<i>> b(String str) {
            return new Pair<>(this.f78711j ? m.o(str) : m.n(str), Collections.EMPTY_LIST);
        }

        int a() {
            return this.f78713l;
        }

        void c(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            this.f78702a.a(byteArrayOutputStream);
            byteArrayOutputStream.write(m.l(this.f78703b));
            byteArrayOutputStream.write(m.l(this.f78704c));
            byteArrayOutputStream.write(m.l(this.f78711j ? 256 : 0));
            byteArrayOutputStream.write(m.l(this.f78705d));
            byteArrayOutputStream.write(m.l(this.f78706e));
            Iterator<Integer> it = this.f78707f.iterator();
            while (it.hasNext()) {
                byteArrayOutputStream.write(m.l(it.next().intValue()));
            }
            Iterator<Integer> it2 = this.f78708g.iterator();
            while (it2.hasNext()) {
                byteArrayOutputStream.write(m.l(it2.next().intValue()));
            }
            Iterator<byte[]> it3 = this.f78709h.iterator();
            while (it3.hasNext()) {
                byteArrayOutputStream.write(it3.next());
            }
            int i10 = this.f78712k;
            if (i10 > 0) {
                byteArrayOutputStream.write(new byte[i10]);
            }
            Iterator<List<i>> it4 = this.f78710i.iterator();
            while (it4.hasNext()) {
                Iterator<i> it5 = it4.next().iterator();
                while (it5.hasNext()) {
                    it5.next().b(byteArrayOutputStream);
                }
                byteArrayOutputStream.write(m.l(-1));
            }
        }

        h(boolean z10, String... strArr) {
            this.f78707f = new ArrayList();
            this.f78708g = new ArrayList();
            this.f78709h = new ArrayList();
            this.f78710i = new ArrayList();
            this.f78711j = z10;
            int length = 0;
            for (String str : strArr) {
                Pair<byte[], List<i>> pairB = b(str);
                this.f78707f.add(Integer.valueOf(length));
                Object obj = pairB.first;
                length += ((byte[]) obj).length;
                this.f78709h.add((byte[]) obj);
                this.f78710i.add((List) pairB.second);
            }
            int size = 0;
            for (List<i> list : this.f78710i) {
                for (i iVar : list) {
                    this.f78707f.add(Integer.valueOf(length));
                    length += iVar.f78714a.length;
                    this.f78709h.add(iVar.f78714a);
                }
                this.f78708g.add(Integer.valueOf(size));
                size += (list.size() * 12) + 4;
            }
            int i10 = length % 4;
            int i11 = i10 == 0 ? 0 : 4 - i10;
            this.f78712k = i11;
            int size2 = this.f78709h.size();
            this.f78703b = size2;
            this.f78704c = this.f78709h.size() - strArr.length;
            boolean z11 = this.f78709h.size() - strArr.length > 0;
            if (!z11) {
                this.f78708g.clear();
                this.f78710i.clear();
            }
            int iA = androidx.datastore.preferences.protobuf.n.a(this.f78708g, 4, (size2 * 4) + 28);
            this.f78705d = iA;
            int i12 = length + i11;
            this.f78706e = z11 ? iA + i12 : 0;
            int i13 = iA + i12 + (z11 ? size : 0);
            this.f78713l = i13;
            this.f78702a = new e((short) 1, f78699m, i13);
        }
    }

    /* JADX INFO: compiled from: ColorResourcesTableCreator.java */
    private static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private byte[] f78714a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f78715b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f78716c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f78717d;

        private i() {
        }

        void b(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            byteArrayOutputStream.write(m.l(this.f78715b));
            byteArrayOutputStream.write(m.l(this.f78716c));
            byteArrayOutputStream.write(m.l(this.f78717d));
        }
    }

    /* JADX INFO: compiled from: ColorResourcesTableCreator.java */
    private static class j {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final int f78718f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final short f78719g = 84;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final byte f78720h = 64;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f78721a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f78722b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final byte[] f78723c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int[] f78724d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final f[] f78725e;

        j(List<b> list, Set<Short> set, int i10) {
            byte[] bArr = new byte[64];
            this.f78723c = bArr;
            this.f78722b = i10;
            bArr[0] = 64;
            this.f78725e = new f[list.size()];
            for (int i11 = 0; i11 < list.size(); i11++) {
                this.f78725e[i11] = new f(i11, list.get(i11).f78674e);
            }
            this.f78724d = new int[i10];
            int i12 = 0;
            for (short s10 = 0; s10 < i10; s10 = (short) (s10 + 1)) {
                if (set.contains(Short.valueOf(s10))) {
                    this.f78724d[s10] = i12;
                    i12 += 16;
                } else {
                    this.f78724d[s10] = -1;
                }
            }
            this.f78721a = new e(m.f78662d, f78719g, a());
        }

        private int b() {
            return c() + 84;
        }

        private int c() {
            return this.f78724d.length * 4;
        }

        int a() {
            return (this.f78725e.length * 16) + b();
        }

        void d(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            this.f78721a.a(byteArrayOutputStream);
            byteArrayOutputStream.write(new byte[]{m.f78667i, 0, 0, 0});
            byteArrayOutputStream.write(m.l(this.f78722b));
            byteArrayOutputStream.write(m.l(b()));
            byteArrayOutputStream.write(this.f78723c);
            for (int i10 : this.f78724d) {
                byteArrayOutputStream.write(m.l(i10));
            }
            for (f fVar : this.f78725e) {
                fVar.a(byteArrayOutputStream);
            }
        }
    }

    /* JADX INFO: compiled from: ColorResourcesTableCreator.java */
    private static class k {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final short f78726e = 16;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final int f78727f = 1073741824;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f78728a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f78729b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f78730c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final j f78731d;

        k(List<b> list) {
            this.f78729b = ((b) androidx.appcompat.view.menu.d.a(list, 1)).f78672c + 1;
            HashSet hashSet = new HashSet();
            Iterator<b> it = list.iterator();
            while (it.hasNext()) {
                hashSet.add(Short.valueOf(it.next().f78672c));
            }
            this.f78730c = new int[this.f78729b];
            for (short s10 = 0; s10 < this.f78729b; s10 = (short) (s10 + 1)) {
                if (hashSet.contains(Short.valueOf(s10))) {
                    this.f78730c[s10] = 1073741824;
                }
            }
            this.f78728a = new e(m.f78663e, (short) 16, a());
            this.f78731d = new j(list, hashSet, this.f78729b);
        }

        private int a() {
            return (this.f78729b * 4) + 16;
        }

        int b() {
            return a() + this.f78731d.a();
        }

        void c(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            this.f78728a.a(byteArrayOutputStream);
            byteArrayOutputStream.write(new byte[]{m.f78667i, 0, 0, 0});
            byteArrayOutputStream.write(m.l(this.f78729b));
            for (int i10 : this.f78730c) {
                byteArrayOutputStream.write(m.l(i10));
            }
            this.f78731d.d(byteArrayOutputStream);
        }
    }

    private m() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] h(char c10) {
        return new byte[]{(byte) (c10 & 255), (byte) ((c10 >> '\b') & 255)};
    }

    private static byte[] i(byte[]... bArr) {
        int length = 0;
        for (byte[] bArr2 : bArr) {
            length += bArr2.length;
        }
        byte[] bArr3 = new byte[length];
        int length2 = 0;
        for (byte[] bArr4 : bArr) {
            System.arraycopy(bArr4, 0, bArr3, length2, bArr4.length);
            length2 += bArr4.length;
        }
        return bArr3;
    }

    static byte[] j(Context context, Map<Integer, Integer> map) throws IOException {
        d dVar;
        if (map.entrySet().isEmpty()) {
            throw new IllegalArgumentException("No color resources provided for harmonization.");
        }
        d dVar2 = new d(127, context.getPackageName());
        HashMap map2 = new HashMap();
        b bVar = null;
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            b bVar2 = new b(entry.getKey().intValue(), context.getResources().getResourceEntryName(entry.getKey().intValue()), entry.getValue().intValue());
            if (!context.getResources().getResourceTypeName(entry.getKey().intValue()).equals("color")) {
                StringBuilder sb2 = new StringBuilder("Non color resource found: name=");
                sb2.append(bVar2.f78673d);
                sb2.append(", typeId=");
                throw new IllegalArgumentException(androidx.camera.core.processing.util.d.a(bVar2.f78671b & 255, sb2));
            }
            if (bVar2.f78670a == 1) {
                dVar = f78668j;
            } else {
                if (bVar2.f78670a != 127) {
                    throw new IllegalArgumentException("Not supported with unknown package id: " + ((int) bVar2.f78670a));
                }
                dVar = dVar2;
            }
            if (!map2.containsKey(dVar)) {
                map2.put(dVar, new ArrayList());
            }
            ((List) map2.get(dVar)).add(bVar2);
            bVar = bVar2;
        }
        byte b10 = bVar.f78671b;
        f78667i = b10;
        if (b10 == 0) {
            throw new IllegalArgumentException("No color resources found for harmonization.");
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        new g(map2).b(byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    private static byte[] k(short s10) {
        return s10 > 127 ? new byte[]{(byte) ((127 & (s10 >> 8)) | 128), (byte) (s10 & 255)} : new byte[]{(byte) (s10 & 255)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] l(int i10) {
        return new byte[]{(byte) (i10 & 255), (byte) ((i10 >> 8) & 255), (byte) ((i10 >> 16) & 255), (byte) ((i10 >> 24) & 255)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] m(short s10) {
        return new byte[]{(byte) (s10 & 255), (byte) ((s10 >> 8) & 255)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] n(String str) {
        char[] charArray = str.toCharArray();
        int length = charArray.length * 2;
        byte[] bArr = new byte[length + 4];
        byte[] bArrM = m((short) charArray.length);
        bArr[0] = bArrM[0];
        bArr[1] = bArrM[1];
        for (int i10 = 0; i10 < charArray.length; i10++) {
            byte[] bArrH = h(charArray[i10]);
            int i11 = i10 * 2;
            bArr[i11 + 2] = bArrH[0];
            bArr[i11 + 3] = bArrH[1];
        }
        bArr[length + 2] = 0;
        bArr[length + 3] = 0;
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] o(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        return i(k((short) str.length()), k((short) bytes.length), bytes, new byte[]{0});
    }
}