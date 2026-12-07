package androidx.profileinstaller;

import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.compose.material3.ob;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: ProfileTranscoder.java */
/* JADX INFO: loaded from: classes3.dex */
class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f61215a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f61216b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f61217c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f61218d = 4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f61219e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f61220f = 6;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f61221g = 7;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final byte[] f61222h = {112, 114, 111, 0};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final byte[] f61223i = {112, 114, 109, 0};

    private m() {
    }

    private static void A(@o0 byte[] bArr, int i10, int i11, @o0 d dVar) {
        int iM = m(i10, i11, dVar.f61171g);
        int i12 = iM / 8;
        bArr[i12] = (byte) ((1 << (iM % 8)) | bArr[i12]);
    }

    private static void B(@o0 InputStream inputStream) throws IOException {
        e.h(inputStream);
        int iG = (int) e.g(inputStream, 1);
        if (iG == 6 || iG == 7) {
            return;
        }
        while (iG > 0) {
            e.j(inputStream);
            for (int iG2 = (int) e.g(inputStream, 1); iG2 > 0; iG2--) {
                e.h(inputStream);
            }
            iG--;
        }
    }

    static boolean C(@o0 OutputStream outputStream, @o0 byte[] bArr, @o0 d[] dVarArr) throws IOException {
        if (Arrays.equals(bArr, o.f61252a)) {
            Q(outputStream, dVarArr);
            return true;
        }
        if (Arrays.equals(bArr, o.f61253b)) {
            O(outputStream, dVarArr);
            return true;
        }
        if (Arrays.equals(bArr, o.f61255d)) {
            M(outputStream, dVarArr);
            return true;
        }
        if (Arrays.equals(bArr, o.f61254c)) {
            N(outputStream, dVarArr);
            return true;
        }
        if (!Arrays.equals(bArr, o.f61256e)) {
            return false;
        }
        L(outputStream, dVarArr);
        return true;
    }

    private static void D(@o0 OutputStream outputStream, @o0 d dVar) throws IOException {
        int[] iArr = dVar.f61172h;
        int length = iArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = iArr[i10];
            e.p(outputStream, i12 - i11);
            i10++;
            i11 = i12;
        }
    }

    private static q E(@o0 d[] dVarArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            e.p(byteArrayOutputStream, dVarArr.length);
            int i10 = 2;
            for (d dVar : dVarArr) {
                e.o(byteArrayOutputStream, dVar.f61167c, 4);
                e.o(byteArrayOutputStream, dVar.f61168d, 4);
                e.o(byteArrayOutputStream, dVar.f61171g, 4);
                String strJ = j(dVar.f61165a, dVar.f61166b, o.f61252a);
                int iK = e.k(strJ);
                e.p(byteArrayOutputStream, iK);
                i10 = i10 + 14 + iK;
                e.n(byteArrayOutputStream, strJ);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (i10 == byteArray.length) {
                q qVar = new q(f.DEX_FILES, i10, byteArray, false);
                byteArrayOutputStream.close();
                return qVar;
            }
            throw new IllegalStateException("Expected size " + i10 + ", does not match actual size " + byteArray.length);
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    static void F(@o0 OutputStream outputStream, byte[] bArr) throws IOException {
        outputStream.write(f61222h);
        outputStream.write(bArr);
    }

    private static void G(@o0 OutputStream outputStream, @o0 d dVar) throws IOException {
        K(outputStream, dVar);
        D(outputStream, dVar);
        I(outputStream, dVar);
    }

    private static void H(@o0 OutputStream outputStream, @o0 d dVar, @o0 String str) throws IOException {
        e.p(outputStream, e.k(str));
        e.p(outputStream, dVar.f61169e);
        e.o(outputStream, dVar.f61170f, 4);
        e.o(outputStream, dVar.f61167c, 4);
        e.o(outputStream, dVar.f61171g, 4);
        e.n(outputStream, str);
    }

    private static void I(@o0 OutputStream outputStream, @o0 d dVar) throws IOException {
        byte[] bArr = new byte[k(dVar.f61171g)];
        for (Map.Entry<Integer, Integer> entry : dVar.f61173i.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            int iIntValue2 = entry.getValue().intValue();
            if ((iIntValue2 & 2) != 0) {
                A(bArr, 2, iIntValue, dVar);
            }
            if ((iIntValue2 & 4) != 0) {
                A(bArr, 4, iIntValue, dVar);
            }
        }
        outputStream.write(bArr);
    }

    private static void J(@o0 OutputStream outputStream, int i10, @o0 d dVar) throws IOException {
        byte[] bArr = new byte[l(i10, dVar.f61171g)];
        for (Map.Entry<Integer, Integer> entry : dVar.f61173i.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            int iIntValue2 = entry.getValue().intValue();
            int i11 = 0;
            for (int i12 = 1; i12 <= 4; i12 <<= 1) {
                if (i12 != 1 && (i12 & i10) != 0) {
                    if ((i12 & iIntValue2) == i12) {
                        int i13 = (dVar.f61171g * i11) + iIntValue;
                        int i14 = i13 / 8;
                        bArr[i14] = (byte) ((1 << (i13 % 8)) | bArr[i14]);
                    }
                    i11++;
                }
            }
        }
        outputStream.write(bArr);
    }

    private static void K(@o0 OutputStream outputStream, @o0 d dVar) throws IOException {
        int i10 = 0;
        for (Map.Entry<Integer, Integer> entry : dVar.f61173i.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            if ((entry.getValue().intValue() & 1) != 0) {
                e.p(outputStream, iIntValue - i10);
                e.p(outputStream, 0);
                i10 = iIntValue;
            }
        }
    }

    private static void L(@o0 OutputStream outputStream, @o0 d[] dVarArr) throws IOException {
        e.p(outputStream, dVarArr.length);
        for (d dVar : dVarArr) {
            String strJ = j(dVar.f61165a, dVar.f61166b, o.f61256e);
            e.p(outputStream, e.k(strJ));
            e.p(outputStream, dVar.f61173i.size());
            e.p(outputStream, dVar.f61172h.length);
            e.o(outputStream, dVar.f61167c, 4);
            e.n(outputStream, strJ);
            Iterator<Integer> it = dVar.f61173i.keySet().iterator();
            while (it.hasNext()) {
                e.p(outputStream, it.next().intValue());
            }
            for (int i10 : dVar.f61172h) {
                e.p(outputStream, i10);
            }
        }
    }

    private static void M(@o0 OutputStream outputStream, @o0 d[] dVarArr) throws IOException {
        e.r(outputStream, dVarArr.length);
        for (d dVar : dVarArr) {
            int size = dVar.f61173i.size() * 4;
            String strJ = j(dVar.f61165a, dVar.f61166b, o.f61255d);
            e.p(outputStream, e.k(strJ));
            e.p(outputStream, dVar.f61172h.length);
            e.o(outputStream, size, 4);
            e.o(outputStream, dVar.f61167c, 4);
            e.n(outputStream, strJ);
            Iterator<Integer> it = dVar.f61173i.keySet().iterator();
            while (it.hasNext()) {
                e.p(outputStream, it.next().intValue());
                e.p(outputStream, 0);
            }
            for (int i10 : dVar.f61172h) {
                e.p(outputStream, i10);
            }
        }
    }

    private static void N(@o0 OutputStream outputStream, @o0 d[] dVarArr) throws IOException {
        byte[] bArrB = b(dVarArr, o.f61254c);
        e.r(outputStream, dVarArr.length);
        e.m(outputStream, bArrB);
    }

    private static void O(@o0 OutputStream outputStream, @o0 d[] dVarArr) throws IOException {
        byte[] bArrB = b(dVarArr, o.f61253b);
        e.r(outputStream, dVarArr.length);
        e.m(outputStream, bArrB);
    }

    private static void P(@o0 OutputStream outputStream, @o0 d[] dVarArr) throws IOException {
        Q(outputStream, dVarArr);
    }

    private static void Q(@o0 OutputStream outputStream, @o0 d[] dVarArr) throws IOException {
        int length;
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(3);
        arrayList.add(E(dVarArr));
        arrayList.add(c(dVarArr));
        arrayList.add(d(dVarArr));
        long length2 = ((long) o.f61252a.length) + ((long) f61222h.length) + 4 + ((long) (arrayList.size() * 16));
        e.o(outputStream, arrayList.size(), 4);
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            q qVar = (q) arrayList.get(i10);
            e.o(outputStream, qVar.f61260a.c(), 4);
            e.o(outputStream, length2, 4);
            if (qVar.f61263d) {
                byte[] bArr = qVar.f61262c;
                long length3 = bArr.length;
                byte[] bArrB = e.b(bArr);
                arrayList2.add(bArrB);
                e.o(outputStream, bArrB.length, 4);
                e.o(outputStream, length3, 4);
                length = bArrB.length;
            } else {
                arrayList2.add(qVar.f61262c);
                e.o(outputStream, qVar.f61262c.length, 4);
                e.o(outputStream, 0L, 4);
                length = qVar.f61262c.length;
            }
            length2 += (long) length;
        }
        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
            outputStream.write((byte[]) arrayList2.get(i11));
        }
    }

    private static int a(@o0 d dVar) {
        Iterator<Map.Entry<Integer, Integer>> it = dVar.f61173i.entrySet().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue |= it.next().getValue().intValue();
        }
        return iIntValue;
    }

    @o0
    private static byte[] b(@o0 d[] dVarArr, @o0 byte[] bArr) throws IOException {
        int i10 = 0;
        int iK = 0;
        for (d dVar : dVarArr) {
            iK += (dVar.f61169e * 2) + e.k(j(dVar.f61165a, dVar.f61166b, bArr)) + 16 + dVar.f61170f + k(dVar.f61171g);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(iK);
        if (Arrays.equals(bArr, o.f61254c)) {
            int length = dVarArr.length;
            while (i10 < length) {
                d dVar2 = dVarArr[i10];
                H(byteArrayOutputStream, dVar2, j(dVar2.f61165a, dVar2.f61166b, bArr));
                G(byteArrayOutputStream, dVar2);
                i10++;
            }
        } else {
            for (d dVar3 : dVarArr) {
                H(byteArrayOutputStream, dVar3, j(dVar3.f61165a, dVar3.f61166b, bArr));
            }
            int length2 = dVarArr.length;
            while (i10 < length2) {
                G(byteArrayOutputStream, dVarArr[i10]);
                i10++;
            }
        }
        if (byteArrayOutputStream.size() == iK) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + iK);
    }

    private static q c(@o0 d[] dVarArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i10 = 0;
        for (int i11 = 0; i11 < dVarArr.length; i11++) {
            try {
                d dVar = dVarArr[i11];
                e.p(byteArrayOutputStream, i11);
                e.p(byteArrayOutputStream, dVar.f61169e);
                i10 = i10 + 4 + (dVar.f61169e * 2);
                D(byteArrayOutputStream, dVar);
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i10 == byteArray.length) {
            q qVar = new q(f.CLASSES, i10, byteArray, true);
            byteArrayOutputStream.close();
            return qVar;
        }
        throw new IllegalStateException("Expected size " + i10 + ", does not match actual size " + byteArray.length);
    }

    private static q d(@o0 d[] dVarArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i10 = 0;
        for (int i11 = 0; i11 < dVarArr.length; i11++) {
            try {
                d dVar = dVarArr[i11];
                int iA = a(dVar);
                byte[] bArrE = e(iA, dVar);
                byte[] bArrF = f(dVar);
                e.p(byteArrayOutputStream, i11);
                int length = bArrE.length + 2 + bArrF.length;
                e.o(byteArrayOutputStream, length, 4);
                e.p(byteArrayOutputStream, iA);
                byteArrayOutputStream.write(bArrE);
                byteArrayOutputStream.write(bArrF);
                i10 = i10 + 6 + length;
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i10 == byteArray.length) {
            q qVar = new q(f.METHODS, i10, byteArray, true);
            byteArrayOutputStream.close();
            return qVar;
        }
        throw new IllegalStateException("Expected size " + i10 + ", does not match actual size " + byteArray.length);
    }

    private static byte[] e(int i10, @o0 d dVar) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            J(byteArrayOutputStream, i10, dVar);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static byte[] f(@o0 d dVar) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            K(byteArrayOutputStream, dVar);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @o0
    private static String g(@o0 String str, @o0 String str2) {
        return "!".equals(str2) ? str.replace(":", "!") : ":".equals(str2) ? str.replace("!", ":") : str;
    }

    @o0
    private static String h(@o0 String str) {
        int iIndexOf = str.indexOf("!");
        if (iIndexOf < 0) {
            iIndexOf = str.indexOf(":");
        }
        return iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
    }

    @q0
    private static d i(@o0 d[] dVarArr, @o0 String str) {
        if (dVarArr.length <= 0) {
            return null;
        }
        String strH = h(str);
        for (int i10 = 0; i10 < dVarArr.length; i10++) {
            if (dVarArr[i10].f61166b.equals(strH)) {
                return dVarArr[i10];
            }
        }
        return null;
    }

    @o0
    private static String j(@o0 String str, @o0 String str2, @o0 byte[] bArr) {
        String strA = o.a(bArr);
        return str.length() <= 0 ? g(str2, strA) : str2.equals("classes.dex") ? str : (str2.contains("!") || str2.contains(":")) ? g(str2, strA) : str2.endsWith(".apk") ? str2 : android.support.v4.media.c.a(ob.a(str), o.a(bArr), str2);
    }

    private static int k(int i10) {
        return z(i10 * 2) / 8;
    }

    private static int l(int i10, int i11) {
        return z(Integer.bitCount(i10 & (-2)) * i11) / 8;
    }

    private static int m(int i10, int i11, int i12) {
        if (i10 == 1) {
            throw new IllegalStateException("HOT methods are not stored in the bitmap");
        }
        if (i10 == 2) {
            return i11;
        }
        if (i10 == 4) {
            return i11 + i12;
        }
        throw new IllegalStateException(android.support.v4.media.a.a("Unexpected flag: ", i10));
    }

    private static int[] n(@o0 InputStream inputStream, int i10) throws IOException {
        int[] iArr = new int[i10];
        int iG = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iG += (int) e.g(inputStream, 2);
            iArr[i11] = iG;
        }
        return iArr;
    }

    private static int o(@o0 BitSet bitSet, int i10, int i11) {
        int i12 = bitSet.get(i10) ? 2 : 0;
        return bitSet.get(i10 + i11) ? i12 | 4 : i12;
    }

    static byte[] p(@o0 InputStream inputStream, @o0 byte[] bArr) throws IOException {
        if (Arrays.equals(bArr, e.d(inputStream, bArr.length))) {
            return e.d(inputStream, o.f61253b.length);
        }
        throw new IllegalStateException("Invalid magic");
    }

    private static void q(@o0 InputStream inputStream, @o0 d dVar) throws IOException {
        int iAvailable = inputStream.available() - dVar.f61170f;
        int iG = 0;
        while (inputStream.available() > iAvailable) {
            iG += (int) e.g(inputStream, 2);
            dVar.f61173i.put(Integer.valueOf(iG), 1);
            for (int iG2 = (int) e.g(inputStream, 2); iG2 > 0; iG2--) {
                B(inputStream);
            }
        }
        if (inputStream.available() != iAvailable) {
            throw new IllegalStateException("Read too much data during profile line parse");
        }
    }

    @o0
    static d[] r(@o0 InputStream inputStream, @o0 byte[] bArr, @o0 byte[] bArr2, d[] dVarArr) throws IOException {
        if (Arrays.equals(bArr, o.f61257f)) {
            if (Arrays.equals(o.f61252a, bArr2)) {
                throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            }
            return s(inputStream, bArr, dVarArr);
        }
        if (Arrays.equals(bArr, o.f61258g)) {
            return u(inputStream, bArr2, dVarArr);
        }
        throw new IllegalStateException("Unsupported meta version");
    }

    @o0
    static d[] s(@o0 InputStream inputStream, @o0 byte[] bArr, d[] dVarArr) throws IOException {
        if (!Arrays.equals(bArr, o.f61257f)) {
            throw new IllegalStateException("Unsupported meta version");
        }
        int iG = (int) e.g(inputStream, 1);
        byte[] bArrE = e.e(inputStream, (int) e.g(inputStream, 4), (int) e.g(inputStream, 4));
        if (inputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrE);
        try {
            d[] dVarArrT = t(byteArrayInputStream, iG, dVarArr);
            byteArrayInputStream.close();
            return dVarArrT;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @o0
    private static d[] t(@o0 InputStream inputStream, int i10, d[] dVarArr) throws IOException {
        if (inputStream.available() == 0) {
            return new d[0];
        }
        if (i10 != dVarArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i10];
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            int iG = (int) e.g(inputStream, 2);
            iArr[i11] = (int) e.g(inputStream, 2);
            strArr[i11] = e.f(inputStream, iG);
        }
        for (int i12 = 0; i12 < i10; i12++) {
            d dVar = dVarArr[i12];
            if (!dVar.f61166b.equals(strArr[i12])) {
                throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
            }
            int i13 = iArr[i12];
            dVar.f61169e = i13;
            dVar.f61172h = n(inputStream, i13);
        }
        return dVarArr;
    }

    @o0
    static d[] u(@o0 InputStream inputStream, @o0 byte[] bArr, d[] dVarArr) throws IOException {
        int iG = (int) e.g(inputStream, 2);
        byte[] bArrE = e.e(inputStream, (int) e.g(inputStream, 4), (int) e.g(inputStream, 4));
        if (inputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrE);
        try {
            d[] dVarArrV = v(byteArrayInputStream, bArr, iG, dVarArr);
            byteArrayInputStream.close();
            return dVarArrV;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @o0
    private static d[] v(@o0 InputStream inputStream, @o0 byte[] bArr, int i10, d[] dVarArr) throws IOException {
        if (inputStream.available() == 0) {
            return new d[0];
        }
        if (i10 != dVarArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        for (int i11 = 0; i11 < i10; i11++) {
            e.h(inputStream);
            String strF = e.f(inputStream, (int) e.g(inputStream, 2));
            long jG = e.g(inputStream, 4);
            int iG = (int) e.g(inputStream, 2);
            d dVarI = i(dVarArr, strF);
            if (dVarI == null) {
                throw new IllegalStateException("Missing profile key: ".concat(strF));
            }
            dVarI.f61168d = jG;
            int[] iArrN = n(inputStream, iG);
            if (Arrays.equals(bArr, o.f61256e)) {
                dVarI.f61169e = iG;
                dVarI.f61172h = iArrN;
            }
        }
        return dVarArr;
    }

    private static void w(@o0 InputStream inputStream, @o0 d dVar) throws IOException {
        BitSet bitSetValueOf = BitSet.valueOf(e.d(inputStream, e.a(dVar.f61171g * 2)));
        int i10 = 0;
        while (true) {
            int i11 = dVar.f61171g;
            if (i10 >= i11) {
                return;
            }
            int iO = o(bitSetValueOf, i10, i11);
            if (iO != 0) {
                Integer num = dVar.f61173i.get(Integer.valueOf(i10));
                if (num == null) {
                    num = 0;
                }
                dVar.f61173i.put(Integer.valueOf(i10), Integer.valueOf(iO | num.intValue()));
            }
            i10++;
        }
    }

    @o0
    static d[] x(@o0 InputStream inputStream, @o0 byte[] bArr, @o0 String str) throws IOException {
        if (!Arrays.equals(bArr, o.f61253b)) {
            throw new IllegalStateException("Unsupported version");
        }
        int iG = (int) e.g(inputStream, 1);
        byte[] bArrE = e.e(inputStream, (int) e.g(inputStream, 4), (int) e.g(inputStream, 4));
        if (inputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrE);
        try {
            d[] dVarArrY = y(byteArrayInputStream, str, iG);
            byteArrayInputStream.close();
            return dVarArrY;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @o0
    private static d[] y(@o0 InputStream inputStream, @o0 String str, int i10) throws IOException {
        if (inputStream.available() == 0) {
            return new d[0];
        }
        d[] dVarArr = new d[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            int iG = (int) e.g(inputStream, 2);
            int iG2 = (int) e.g(inputStream, 2);
            dVarArr[i11] = new d(str, e.f(inputStream, iG), e.g(inputStream, 4), 0L, iG2, (int) e.g(inputStream, 4), (int) e.g(inputStream, 4), new int[iG2], new TreeMap());
        }
        for (int i12 = 0; i12 < i10; i12++) {
            d dVar = dVarArr[i12];
            q(inputStream, dVar);
            dVar.f61172h = n(inputStream, dVar.f61169e);
            w(inputStream, dVar);
        }
        return dVarArr;
    }

    private static int z(int i10) {
        return (i10 + 7) & (-8);
    }
}