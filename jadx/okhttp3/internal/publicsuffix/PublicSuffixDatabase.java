package okhttp3.internal.publicsuffix;

import com.sand.airdroidkids.ProtectedSandApp;
import gc.f;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import okio.b0;
import okio.m0;
import okio.n;
import okio.w0;
import org.apache.commons.io.j;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: PublicSuffixDatabase.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \r2\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001bR\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010\u001dR\u0016\u0010\u0013\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010\u001d¨\u0006\u001e"}, d2 = {"Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;", "", "<init>", "()V", "", "domain", "", "g", "(Ljava/lang/String;)Ljava/util/List;", "domainLabels", "b", "(Ljava/util/List;)Ljava/util/List;", "", "e", "d", "c", "(Ljava/lang/String;)Ljava/lang/String;", "", "publicSuffixListBytes", "publicSuffixExceptionListBytes", "f", "([B[B)V", "Ljava/util/concurrent/atomic/AtomicBoolean;", "a", "Ljava/util/concurrent/atomic/AtomicBoolean;", "listRead", "Ljava/util/concurrent/CountDownLatch;", "Ljava/util/concurrent/CountDownLatch;", "readCompleteLatch", "[B", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PublicSuffixDatabase {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final char f115441i = '!';

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final AtomicBoolean f115443a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final CountDownLatch f115444b = new CountDownLatch(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f115445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f115446d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    public static final String f115438f = "publicsuffixes.gz";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    public static final a f115437e = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    private static final byte[] f115439g = {42};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @l
    private static final List<String> f115440h = CollectionsKt.l("*");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @l
    private static final PublicSuffixDatabase f115442j = new PublicSuffixDatabase();

    /* JADX INFO: compiled from: PublicSuffixDatabase.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lokhttp3/internal/publicsuffix/PublicSuffixDatabase$a;", "", "<init>", "()V", "", "", "labels", "", "labelIndex", "", "b", "([B[[BI)Ljava/lang/String;", "Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;", "c", "()Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;", "", "EXCEPTION_MARKER", "C", "", "PREVAILING_RULE", "Ljava/util/List;", "PUBLIC_SUFFIX_RESOURCE", "Ljava/lang/String;", "WILDCARD_LABEL", "[B", "instance", "Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String b(byte[] bArr, byte[][] bArr2, int i10) {
            int i11;
            int iD;
            boolean z10;
            int iD2;
            int length = bArr.length;
            int i12 = 0;
            while (i12 < length) {
                int i13 = (i12 + length) / 2;
                while (i13 > -1 && bArr[i13] != 10) {
                    i13--;
                }
                int i14 = i13 + 1;
                int i15 = 1;
                while (true) {
                    i11 = i14 + i15;
                    if (bArr[i11] == 10) {
                        break;
                    }
                    i15++;
                }
                int i16 = i11 - i14;
                int i17 = i10;
                boolean z11 = false;
                int i18 = 0;
                int i19 = 0;
                while (true) {
                    if (z11) {
                        iD = 46;
                        z10 = false;
                    } else {
                        boolean z12 = z11;
                        iD = f.d(bArr2[i17][i18], 255);
                        z10 = z12;
                    }
                    iD2 = iD - f.d(bArr[i14 + i19], 255);
                    if (iD2 != 0) {
                        break;
                    }
                    i19++;
                    i18++;
                    if (i19 == i16) {
                        break;
                    }
                    if (bArr2[i17].length != i18) {
                        z11 = z10;
                    } else {
                        if (i17 == bArr2.length - 1) {
                            break;
                        }
                        i17++;
                        z11 = true;
                        i18 = -1;
                    }
                }
                if (iD2 >= 0) {
                    if (iD2 <= 0) {
                        int i20 = i16 - i19;
                        int length2 = bArr2[i17].length - i18;
                        int length3 = bArr2.length;
                        for (int i21 = i17 + 1; i21 < length3; i21++) {
                            length2 += bArr2[i21].length;
                        }
                        if (length2 >= i20) {
                            if (length2 <= i20) {
                                Charset UTF_8 = StandardCharsets.UTF_8;
                                Intrinsics.o(UTF_8, "UTF_8");
                                return new String(bArr, i14, i16, UTF_8);
                            }
                        }
                    }
                    i12 = i11 + 1;
                }
                length = i13;
            }
            return null;
        }

        @l
        public final PublicSuffixDatabase c() {
            return PublicSuffixDatabase.f115442j;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private final List<String> b(List<String> list) {
        String str;
        String strB;
        String str2;
        if (this.f115443a.get() || !this.f115443a.compareAndSet(false, true)) {
            try {
                this.f115444b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            e();
        }
        if (this.f115445c == null) {
            throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
        }
        int size = list.size();
        byte[][] bArr = new byte[size][];
        for (int i10 = 0; i10 < size; i10++) {
            String str3 = list.get(i10);
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.o(UTF_8, "UTF_8");
            byte[] bytes = str3.getBytes(UTF_8);
            Intrinsics.o(bytes, "this as java.lang.String).getBytes(charset)");
            bArr[i10] = bytes;
        }
        int i11 = 0;
        while (true) {
            str = null;
            if (i11 >= size) {
                strB = null;
                break;
            }
            a aVar = f115437e;
            byte[] bArr2 = this.f115445c;
            if (bArr2 == null) {
                Intrinsics.S("publicSuffixListBytes");
                throw null;
            }
            strB = aVar.b(bArr2, bArr, i11);
            if (strB != null) {
                break;
            }
            i11++;
        }
        if (size > 1) {
            byte[][] bArr3 = (byte[][]) bArr.clone();
            int length = bArr3.length - 1;
            for (int i12 = 0; i12 < length; i12++) {
                bArr3[i12] = f115439g;
                a aVar2 = f115437e;
                byte[] bArr4 = this.f115445c;
                if (bArr4 == null) {
                    Intrinsics.S("publicSuffixListBytes");
                    throw null;
                }
                String strB2 = aVar2.b(bArr4, bArr3, i12);
                if (strB2 != null) {
                    str2 = strB2;
                    break;
                }
            }
            str2 = null;
        } else {
            str2 = null;
        }
        if (str2 != null) {
            int i13 = size - 1;
            int i14 = 0;
            while (true) {
                if (i14 >= i13) {
                    break;
                }
                a aVar3 = f115437e;
                byte[] bArr5 = this.f115446d;
                if (bArr5 == null) {
                    Intrinsics.S("publicSuffixExceptionListBytes");
                    throw null;
                }
                String strB3 = aVar3.b(bArr5, bArr, i14);
                if (strB3 != null) {
                    str = strB3;
                    break;
                }
                i14++;
            }
        }
        if (str != null) {
            return StringsKt.n5("!".concat(str), new char[]{j.f116242a}, false, 0, 6, null);
        }
        if (strB == null && str2 == null) {
            return f115440h;
        }
        List<String> listN5 = strB != null ? StringsKt.n5(strB, new char[]{j.f116242a}, false, 0, 6, null) : EmptyList.f107855a;
        List<String> listN52 = str2 != null ? StringsKt.n5(str2, new char[]{j.f116242a}, false, 0, 6, null) : EmptyList.f107855a;
        return listN5.size() > listN52.size() ? listN5 : listN52;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [T, byte[]] */
    /* JADX WARN: Type inference failed for: r4v5, types: [T, byte[]] */
    private final void d() throws IOException {
        try {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            InputStream inputStreamA = ProtectedSandApp.a(PublicSuffixDatabase.class, "publicsuffixes.gz");
            if (inputStreamA != null) {
                n nVarE = m0.e(new b0(m0.u(inputStreamA)));
                try {
                    w0 w0Var = (w0) nVarE;
                    objectRef.f108336a = w0Var.y3(w0Var.readInt());
                    objectRef2.f108336a = w0Var.y3(w0Var.readInt());
                    Unit unit = Unit.f107790a;
                    w0Var.close();
                    synchronized (this) {
                        T t10 = objectRef.f108336a;
                        Intrinsics.m(t10);
                        this.f115445c = (byte[]) t10;
                        T t11 = objectRef2.f108336a;
                        Intrinsics.m(t11);
                        this.f115446d = (byte[]) t11;
                    }
                } finally {
                }
            }
        } finally {
            this.f115444b.countDown();
        }
    }

    private final void e() {
        boolean z10 = false;
        while (true) {
            try {
                try {
                    d();
                    break;
                } catch (InterruptedIOException unused) {
                    Thread.interrupted();
                    z10 = true;
                } catch (IOException e10) {
                    okhttp3.internal.platform.j.f115432a.getClass();
                    okhttp3.internal.platform.j.f115433b.m("Failed to read public suffix list", 5, e10);
                    if (!z10) {
                        return;
                    }
                }
            } finally {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    private final List<String> g(String str) {
        List<String> listN5 = StringsKt.n5(str, new char[]{j.f116242a}, false, 0, 6, null);
        return Intrinsics.g(CollectionsKt.u3(listN5), "") ? CollectionsKt.h2(listN5, 1) : listN5;
    }

    @m
    public final String c(@l String domain) {
        int size;
        int size2;
        Intrinsics.p(domain, "domain");
        String unicodeDomain = IDN.toUnicode(domain);
        Intrinsics.o(unicodeDomain, "unicodeDomain");
        List<String> listG = g(unicodeDomain);
        List<String> listB = b(listG);
        if (listG.size() == listB.size() && listB.get(0).charAt(0) != '!') {
            return null;
        }
        if (listB.get(0).charAt(0) == '!') {
            size = listG.size();
            size2 = listB.size();
        } else {
            size = listG.size();
            size2 = listB.size() + 1;
        }
        return SequencesKt.H1(SequencesKt.J0(CollectionsKt.E1(g(domain)), size - size2), ".", null, null, 0, null, null, 62, null);
    }

    public final void f(@l byte[] publicSuffixListBytes, @l byte[] publicSuffixExceptionListBytes) {
        Intrinsics.p(publicSuffixListBytes, "publicSuffixListBytes");
        Intrinsics.p(publicSuffixExceptionListBytes, "publicSuffixExceptionListBytes");
        this.f115445c = publicSuffixListBytes;
        this.f115446d = publicSuffixExceptionListBytes;
        this.f115443a.set(true);
        this.f115444b.countDown();
    }
}