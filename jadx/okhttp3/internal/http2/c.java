package okhttp3.internal.http2;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.c1;
import okio.m0;
import okio.n;
import okio.o;

/* JADX INFO: compiled from: Hpack.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\n\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\rR\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\rR\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\rR\u0014\u0010\u0017\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\rR\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u000f\u0010\u001cR#\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\f\u0010\b¨\u0006!"}, d2 = {"Lokhttp3/internal/http2/c;", "", "<init>", "()V", "", "Lokio/o;", "", "d", "()Ljava/util/Map;", "name", "a", "(Lokio/o;)Lokio/o;", "b", "I", "PREFIX_4_BITS", "c", "PREFIX_5_BITS", "PREFIX_6_BITS", "e", "PREFIX_7_BITS", "f", "SETTINGS_HEADER_TABLE_SIZE", "g", "SETTINGS_HEADER_TABLE_SIZE_LIMIT", "", "Lokhttp3/internal/http2/b;", "h", "[Lokhttp3/internal/http2/b;", "()[Lokhttp3/internal/http2/b;", "STATIC_HEADER_TABLE", "i", "Ljava/util/Map;", "NAME_TO_FIRST_INDEX", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final c f115158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f115159b = 15;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f115160c = 31;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f115161d = 63;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f115162e = 127;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f115163f = 4096;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f115164g = 16384;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final okhttp3.internal.http2.b[] f115165h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final Map<o, Integer> f115166i;

    /* JADX INFO: compiled from: Hpack.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u000bJ\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0012J\u000f\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u000bJ\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010$J\u0013\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001f0%¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0004¢\u0006\u0004\b(\u0010$J\r\u0010)\u001a\u00020\t¢\u0006\u0004\b)\u0010\u000bJ\u001d\u0010,\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u0004¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u0019¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00100R\u0016\u0010\u0006\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u00100R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u001f018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00102R\u0014\u0010\u0003\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00105R\u001e\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b&\u00107R\u0016\u00109\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u00100R\u0016\u0010:\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b!\u00100R\u0016\u0010;\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001d\u00100¨\u0006<"}, d2 = {"Lokhttp3/internal/http2/c$a;", "", "Lokio/c1;", "source", "", "headerTableSizeSetting", "maxDynamicTableByteCount", "<init>", "(Lokio/c1;II)V", "", "a", "()V", "b", "bytesToRecover", "d", "(I)I", "index", "m", "(I)V", "c", "q", "r", "nameIndex", "o", "p", "Lokio/o;", "f", "(I)Lokio/o;", "", "h", "(I)Z", "Lokhttp3/internal/http2/b;", "entry", "g", "(ILokhttp3/internal/http2/b;)V", "j", "()I", "", "e", "()Ljava/util/List;", "i", "l", "firstByte", "prefixMask", "n", "(II)I", "k", "()Lokio/o;", "I", "", "Ljava/util/List;", "headerList", "Lokio/n;", "Lokio/n;", "", "[Lokhttp3/internal/http2/b;", "dynamicTable", "nextHeaderIndex", "headerCount", "dynamicTableByteCount", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f115167a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f115168b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final List<okhttp3.internal.http2.b> f115169c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private final n f115170d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        @JvmField
        public okhttp3.internal.http2.b[] f115171e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f115172f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @JvmField
        public int f115173g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @JvmField
        public int f115174h;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public a(@qd.l c1 source, int i10) {
            this(source, i10, 0, 4, null);
            Intrinsics.p(source, "source");
        }

        private final void a() {
            int i10 = this.f115168b;
            int i11 = this.f115174h;
            if (i10 < i11) {
                if (i10 == 0) {
                    b();
                } else {
                    d(i11 - i10);
                }
            }
        }

        private final void b() {
            ArraysKt.V1(this.f115171e, null, 0, 0, 6, null);
            this.f115172f = this.f115171e.length - 1;
            this.f115173g = 0;
            this.f115174h = 0;
        }

        private final int c(int i10) {
            return this.f115172f + 1 + i10;
        }

        private final int d(int i10) {
            int i11;
            int i12 = 0;
            if (i10 > 0) {
                int length = this.f115171e.length;
                while (true) {
                    length--;
                    i11 = this.f115172f;
                    if (length < i11 || i10 <= 0) {
                        break;
                    }
                    okhttp3.internal.http2.b bVar = this.f115171e[length];
                    Intrinsics.m(bVar);
                    int i13 = bVar.f115157c;
                    i10 -= i13;
                    this.f115174h -= i13;
                    this.f115173g--;
                    i12++;
                }
                okhttp3.internal.http2.b[] bVarArr = this.f115171e;
                System.arraycopy(bVarArr, i11 + 1, bVarArr, i11 + 1 + i12, this.f115173g);
                this.f115172f += i12;
            }
            return i12;
        }

        private final o f(int i10) throws IOException {
            if (h(i10)) {
                return c.f115158a.c()[i10].f115155a;
            }
            int iC = c(i10 - c.f115158a.c().length);
            if (iC >= 0) {
                okhttp3.internal.http2.b[] bVarArr = this.f115171e;
                if (iC < bVarArr.length) {
                    okhttp3.internal.http2.b bVar = bVarArr[iC];
                    Intrinsics.m(bVar);
                    return bVar.f115155a;
                }
            }
            throw new IOException("Header index too large " + (i10 + 1));
        }

        private final void g(int i10, okhttp3.internal.http2.b bVar) {
            this.f115169c.add(bVar);
            int i11 = bVar.f115157c;
            if (i10 != -1) {
                okhttp3.internal.http2.b bVar2 = this.f115171e[c(i10)];
                Intrinsics.m(bVar2);
                i11 -= bVar2.f115157c;
            }
            int i12 = this.f115168b;
            if (i11 > i12) {
                b();
                return;
            }
            int iD = d((this.f115174h + i11) - i12);
            if (i10 == -1) {
                int i13 = this.f115173g + 1;
                okhttp3.internal.http2.b[] bVarArr = this.f115171e;
                if (i13 > bVarArr.length) {
                    okhttp3.internal.http2.b[] bVarArr2 = new okhttp3.internal.http2.b[bVarArr.length * 2];
                    System.arraycopy(bVarArr, 0, bVarArr2, bVarArr.length, bVarArr.length);
                    this.f115172f = this.f115171e.length - 1;
                    this.f115171e = bVarArr2;
                }
                int i14 = this.f115172f;
                this.f115172f = i14 - 1;
                this.f115171e[i14] = bVar;
                this.f115173g++;
            } else {
                this.f115171e[c(i10) + iD + i10] = bVar;
            }
            this.f115174h += i11;
        }

        private final boolean h(int i10) {
            return i10 >= 0 && i10 <= c.f115158a.c().length - 1;
        }

        private final int j() throws IOException {
            return gc.f.d(this.f115170d.readByte(), 255);
        }

        private final void m(int i10) throws IOException {
            if (h(i10)) {
                this.f115169c.add(c.f115158a.c()[i10]);
                return;
            }
            int iC = c(i10 - c.f115158a.c().length);
            if (iC >= 0) {
                okhttp3.internal.http2.b[] bVarArr = this.f115171e;
                if (iC < bVarArr.length) {
                    List<okhttp3.internal.http2.b> list = this.f115169c;
                    okhttp3.internal.http2.b bVar = bVarArr[iC];
                    Intrinsics.m(bVar);
                    list.add(bVar);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i10 + 1));
        }

        private final void o(int i10) throws IOException {
            g(-1, new okhttp3.internal.http2.b(f(i10), k()));
        }

        private final void p() throws IOException {
            c cVar = c.f115158a;
            o oVarK = k();
            cVar.a(oVarK);
            g(-1, new okhttp3.internal.http2.b(oVarK, k()));
        }

        private final void q(int i10) throws IOException {
            this.f115169c.add(new okhttp3.internal.http2.b(f(i10), k()));
        }

        private final void r() throws IOException {
            c cVar = c.f115158a;
            o oVarK = k();
            cVar.a(oVarK);
            this.f115169c.add(new okhttp3.internal.http2.b(oVarK, k()));
        }

        @qd.l
        public final List<okhttp3.internal.http2.b> e() {
            List<okhttp3.internal.http2.b> listA6 = CollectionsKt.a6(this.f115169c);
            this.f115169c.clear();
            return listA6;
        }

        public final int i() {
            return this.f115168b;
        }

        @qd.l
        public final o k() throws IOException {
            int iJ = j();
            boolean z10 = (iJ & 128) == 128;
            long jN = n(iJ, 127);
            if (!z10) {
                return this.f115170d.C1(jN);
            }
            okio.l lVar = new okio.l();
            j.f115348a.b(this.f115170d, jN, lVar);
            return lVar.j2();
        }

        public final void l() throws IOException {
            while (!this.f115170d.c4()) {
                int iD = gc.f.d(this.f115170d.readByte(), 255);
                if (iD == 128) {
                    throw new IOException("index == 0");
                }
                if ((iD & 128) == 128) {
                    m(n(iD, 127) - 1);
                } else if (iD == 64) {
                    p();
                } else if ((iD & 64) == 64) {
                    o(n(iD, 63) - 1);
                } else if ((iD & 32) == 32) {
                    int iN = n(iD, 31);
                    this.f115168b = iN;
                    if (iN < 0 || iN > this.f115167a) {
                        throw new IOException("Invalid dynamic table size update " + this.f115168b);
                    }
                    a();
                } else if (iD == 16 || iD == 0) {
                    r();
                } else {
                    q(n(iD, 15) - 1);
                }
            }
        }

        public final int n(int i10, int i11) throws IOException {
            int i12 = i10 & i11;
            if (i12 < i11) {
                return i12;
            }
            int i13 = 0;
            while (true) {
                int iJ = j();
                if ((iJ & 128) == 0) {
                    return i11 + (iJ << i13);
                }
                i11 += (iJ & 127) << i13;
                i13 += 7;
            }
        }

        @JvmOverloads
        public a(@qd.l c1 source, int i10, int i11) {
            Intrinsics.p(source, "source");
            this.f115167a = i10;
            this.f115168b = i11;
            this.f115169c = new ArrayList();
            this.f115170d = m0.e(source);
            this.f115171e = new okhttp3.internal.http2.b[8];
            this.f115172f = r2.length - 1;
        }

        public /* synthetic */ a(c1 c1Var, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(c1Var, i10, (i12 & 4) != 0 ? i10 : i11);
        }
    }

    /* JADX INFO: compiled from: Hpack.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\b\b\u0018\u00002\u00020\u0001B%\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\fJ\u001b\u0010\u0017\u001a\u00020\n2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u0015¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\"\u0010#R\u0016\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010&R\u0016\u0010'\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010$R\u0016\u0010(\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010%R\u0016\u0010)\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b \u0010$R\u001e\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100*8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010+R\u0016\u0010-\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010$R\u0016\u0010/\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b.\u0010$R\u0016\u00101\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b0\u0010$¨\u00062"}, d2 = {"Lokhttp3/internal/http2/c$b;", "", "", "headerTableSizeSetting", "", "useCompression", "Lokio/l;", "out", "<init>", "(IZLokio/l;)V", "", "b", "()V", "bytesToRecover", "c", "(I)I", "Lokhttp3/internal/http2/b;", "entry", "d", "(Lokhttp3/internal/http2/b;)V", "a", "", "headerBlock", "g", "(Ljava/util/List;)V", "value", "prefixMask", "bits", "h", "(III)V", "Lokio/o;", "data", "f", "(Lokio/o;)V", "e", "(I)V", "I", "Z", "Lokio/l;", "smallestHeaderTableSizeSetting", "emitDynamicTableSizeUpdate", "maxDynamicTableByteCount", "", "[Lokhttp3/internal/http2/b;", "dynamicTable", "nextHeaderIndex", "i", "headerCount", "j", "dynamicTableByteCount", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @JvmField
        public int f115175a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f115176b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final okio.l f115177c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f115178d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f115179e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @JvmField
        public int f115180f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        @JvmField
        public okhttp3.internal.http2.b[] f115181g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f115182h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @JvmField
        public int f115183i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @JvmField
        public int f115184j;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public b(int i10, @qd.l okio.l out) {
            this(i10, false, out, 2, null);
            Intrinsics.p(out, "out");
        }

        private final void a() {
            int i10 = this.f115180f;
            int i11 = this.f115184j;
            if (i10 < i11) {
                if (i10 == 0) {
                    b();
                } else {
                    c(i11 - i10);
                }
            }
        }

        private final void b() {
            ArraysKt.V1(this.f115181g, null, 0, 0, 6, null);
            this.f115182h = this.f115181g.length - 1;
            this.f115183i = 0;
            this.f115184j = 0;
        }

        private final int c(int i10) {
            int i11;
            int i12 = 0;
            if (i10 > 0) {
                int length = this.f115181g.length;
                while (true) {
                    length--;
                    i11 = this.f115182h;
                    if (length < i11 || i10 <= 0) {
                        break;
                    }
                    okhttp3.internal.http2.b bVar = this.f115181g[length];
                    Intrinsics.m(bVar);
                    i10 -= bVar.f115157c;
                    int i13 = this.f115184j;
                    okhttp3.internal.http2.b bVar2 = this.f115181g[length];
                    Intrinsics.m(bVar2);
                    this.f115184j = i13 - bVar2.f115157c;
                    this.f115183i--;
                    i12++;
                }
                okhttp3.internal.http2.b[] bVarArr = this.f115181g;
                System.arraycopy(bVarArr, i11 + 1, bVarArr, i11 + 1 + i12, this.f115183i);
                okhttp3.internal.http2.b[] bVarArr2 = this.f115181g;
                int i14 = this.f115182h;
                Arrays.fill(bVarArr2, i14 + 1, i14 + 1 + i12, (Object) null);
                this.f115182h += i12;
            }
            return i12;
        }

        private final void d(okhttp3.internal.http2.b bVar) {
            int i10 = bVar.f115157c;
            int i11 = this.f115180f;
            if (i10 > i11) {
                b();
                return;
            }
            c((this.f115184j + i10) - i11);
            int i12 = this.f115183i + 1;
            okhttp3.internal.http2.b[] bVarArr = this.f115181g;
            if (i12 > bVarArr.length) {
                okhttp3.internal.http2.b[] bVarArr2 = new okhttp3.internal.http2.b[bVarArr.length * 2];
                System.arraycopy(bVarArr, 0, bVarArr2, bVarArr.length, bVarArr.length);
                this.f115182h = this.f115181g.length - 1;
                this.f115181g = bVarArr2;
            }
            int i13 = this.f115182h;
            this.f115182h = i13 - 1;
            this.f115181g[i13] = bVar;
            this.f115183i++;
            this.f115184j += i10;
        }

        public final void e(int i10) {
            this.f115175a = i10;
            int iMin = Math.min(i10, 16384);
            int i11 = this.f115180f;
            if (i11 == iMin) {
                return;
            }
            if (iMin < i11) {
                this.f115178d = Math.min(this.f115178d, iMin);
            }
            this.f115179e = true;
            this.f115180f = iMin;
            a();
        }

        public final void f(@qd.l o data) throws IOException {
            Intrinsics.p(data, "data");
            if (this.f115176b) {
                j jVar = j.f115348a;
                if (jVar.d(data) < data.s()) {
                    okio.l lVar = new okio.l();
                    jVar.c(data, lVar);
                    o oVarJ2 = lVar.j2();
                    h(oVarJ2.s(), 127, 128);
                    this.f115177c.k0(oVarJ2);
                    return;
                }
            }
            h(data.s(), 127, 0);
            this.f115177c.k0(data);
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0077  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void g(@qd.l List<okhttp3.internal.http2.b> headerBlock) throws IOException {
            int length;
            int length2;
            Intrinsics.p(headerBlock, "headerBlock");
            if (this.f115179e) {
                int i10 = this.f115178d;
                if (i10 < this.f115180f) {
                    h(i10, 31, 32);
                }
                this.f115179e = false;
                this.f115178d = Integer.MAX_VALUE;
                h(this.f115180f, 31, 32);
            }
            int size = headerBlock.size();
            for (int i11 = 0; i11 < size; i11++) {
                okhttp3.internal.http2.b bVar = headerBlock.get(i11);
                o oVarK0 = bVar.f115155a.k0();
                o oVar = bVar.f115156b;
                c cVar = c.f115158a;
                Integer num = cVar.b().get(oVarK0);
                if (num != null) {
                    int iIntValue = num.intValue();
                    length2 = iIntValue + 1;
                    if (2 > length2 || length2 >= 8) {
                        length = length2;
                        length2 = -1;
                    } else if (Intrinsics.g(cVar.c()[iIntValue].f115156b, oVar)) {
                        length = length2;
                    } else if (Intrinsics.g(cVar.c()[length2].f115156b, oVar)) {
                        length = length2;
                        length2 = iIntValue + 2;
                    }
                } else {
                    length = -1;
                    length2 = -1;
                }
                if (length2 == -1) {
                    int i12 = this.f115182h + 1;
                    int length3 = this.f115181g.length;
                    while (true) {
                        if (i12 >= length3) {
                            break;
                        }
                        okhttp3.internal.http2.b bVar2 = this.f115181g[i12];
                        Intrinsics.m(bVar2);
                        if (Intrinsics.g(bVar2.f115155a, oVarK0)) {
                            okhttp3.internal.http2.b bVar3 = this.f115181g[i12];
                            Intrinsics.m(bVar3);
                            if (Intrinsics.g(bVar3.f115156b, oVar)) {
                                length2 = c.f115158a.c().length + (i12 - this.f115182h);
                                break;
                            } else if (length == -1) {
                                length = (i12 - this.f115182h) + c.f115158a.c().length;
                            }
                        }
                        i12++;
                    }
                }
                if (length2 != -1) {
                    h(length2, 127, 128);
                } else if (length == -1) {
                    this.f115177c.p0(64);
                    f(oVarK0);
                    f(oVar);
                    d(bVar);
                } else if (!oVarK0.c0(okhttp3.internal.http2.b.f115144e) || Intrinsics.g(okhttp3.internal.http2.b.f115154o, oVarK0)) {
                    h(length, 63, 64);
                    f(oVar);
                    d(bVar);
                } else {
                    h(length, 15, 0);
                    f(oVar);
                }
            }
        }

        public final void h(int i10, int i11, int i12) {
            if (i10 < i11) {
                this.f115177c.p0(i10 | i12);
                return;
            }
            this.f115177c.p0(i12 | i11);
            int i13 = i10 - i11;
            while (i13 >= 128) {
                this.f115177c.p0(128 | (i13 & 127));
                i13 >>>= 7;
            }
            this.f115177c.p0(i13);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public b(@qd.l okio.l out) {
            this(0, false, out, 3, null);
            Intrinsics.p(out, "out");
        }

        @JvmOverloads
        public b(int i10, boolean z10, @qd.l okio.l out) {
            Intrinsics.p(out, "out");
            this.f115175a = i10;
            this.f115176b = z10;
            this.f115177c = out;
            this.f115178d = Integer.MAX_VALUE;
            this.f115180f = i10;
            this.f115181g = new okhttp3.internal.http2.b[8];
            this.f115182h = r2.length - 1;
        }

        public /* synthetic */ b(int i10, boolean z10, okio.l lVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 4096 : i10, (i11 & 2) != 0 ? true : z10, lVar);
        }
    }

    static {
        c cVar = new c();
        f115158a = cVar;
        okhttp3.internal.http2.b bVar = new okhttp3.internal.http2.b(okhttp3.internal.http2.b.f115154o, "");
        o oVar = okhttp3.internal.http2.b.f115151l;
        okhttp3.internal.http2.b bVar2 = new okhttp3.internal.http2.b(oVar, "GET");
        okhttp3.internal.http2.b bVar3 = new okhttp3.internal.http2.b(oVar, "POST");
        o oVar2 = okhttp3.internal.http2.b.f115152m;
        okhttp3.internal.http2.b bVar4 = new okhttp3.internal.http2.b(oVar2, "/");
        okhttp3.internal.http2.b bVar5 = new okhttp3.internal.http2.b(oVar2, "/index.html");
        o oVar3 = okhttp3.internal.http2.b.f115153n;
        okhttp3.internal.http2.b bVar6 = new okhttp3.internal.http2.b(oVar3, "http");
        okhttp3.internal.http2.b bVar7 = new okhttp3.internal.http2.b(oVar3, "https");
        o oVar4 = okhttp3.internal.http2.b.f115150k;
        f115165h = new okhttp3.internal.http2.b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, new okhttp3.internal.http2.b(oVar4, "200"), new okhttp3.internal.http2.b(oVar4, "204"), new okhttp3.internal.http2.b(oVar4, "206"), new okhttp3.internal.http2.b(oVar4, "304"), new okhttp3.internal.http2.b(oVar4, "400"), new okhttp3.internal.http2.b(oVar4, "404"), new okhttp3.internal.http2.b(oVar4, "500"), new okhttp3.internal.http2.b("accept-charset", ""), new okhttp3.internal.http2.b("accept-encoding", "gzip, deflate"), new okhttp3.internal.http2.b("accept-language", ""), new okhttp3.internal.http2.b("accept-ranges", ""), new okhttp3.internal.http2.b("accept", ""), new okhttp3.internal.http2.b("access-control-allow-origin", ""), new okhttp3.internal.http2.b("age", ""), new okhttp3.internal.http2.b("allow", ""), new okhttp3.internal.http2.b("authorization", ""), new okhttp3.internal.http2.b("cache-control", ""), new okhttp3.internal.http2.b("content-disposition", ""), new okhttp3.internal.http2.b("content-encoding", ""), new okhttp3.internal.http2.b("content-language", ""), new okhttp3.internal.http2.b("content-length", ""), new okhttp3.internal.http2.b("content-location", ""), new okhttp3.internal.http2.b("content-range", ""), new okhttp3.internal.http2.b("content-type", ""), new okhttp3.internal.http2.b("cookie", ""), new okhttp3.internal.http2.b("date", ""), new okhttp3.internal.http2.b("etag", ""), new okhttp3.internal.http2.b("expect", ""), new okhttp3.internal.http2.b("expires", ""), new okhttp3.internal.http2.b("from", ""), new okhttp3.internal.http2.b("host", ""), new okhttp3.internal.http2.b("if-match", ""), new okhttp3.internal.http2.b("if-modified-since", ""), new okhttp3.internal.http2.b("if-none-match", ""), new okhttp3.internal.http2.b("if-range", ""), new okhttp3.internal.http2.b("if-unmodified-since", ""), new okhttp3.internal.http2.b("last-modified", ""), new okhttp3.internal.http2.b("link", ""), new okhttp3.internal.http2.b("location", ""), new okhttp3.internal.http2.b("max-forwards", ""), new okhttp3.internal.http2.b("proxy-authenticate", ""), new okhttp3.internal.http2.b("proxy-authorization", ""), new okhttp3.internal.http2.b("range", ""), new okhttp3.internal.http2.b("referer", ""), new okhttp3.internal.http2.b("refresh", ""), new okhttp3.internal.http2.b("retry-after", ""), new okhttp3.internal.http2.b("server", ""), new okhttp3.internal.http2.b("set-cookie", ""), new okhttp3.internal.http2.b("strict-transport-security", ""), new okhttp3.internal.http2.b("transfer-encoding", ""), new okhttp3.internal.http2.b("user-agent", ""), new okhttp3.internal.http2.b("vary", ""), new okhttp3.internal.http2.b("via", ""), new okhttp3.internal.http2.b("www-authenticate", "")};
        f115166i = cVar.d();
    }

    private c() {
    }

    private final Map<o, Integer> d() {
        okhttp3.internal.http2.b[] bVarArr = f115165h;
        LinkedHashMap linkedHashMap = new LinkedHashMap(bVarArr.length);
        int length = bVarArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            okhttp3.internal.http2.b[] bVarArr2 = f115165h;
            if (!linkedHashMap.containsKey(bVarArr2[i10].f115155a)) {
                linkedHashMap.put(bVarArr2[i10].f115155a, Integer.valueOf(i10));
            }
        }
        Map<o, Integer> mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        Intrinsics.o(mapUnmodifiableMap, "unmodifiableMap(result)");
        return mapUnmodifiableMap;
    }

    @qd.l
    public final o a(@qd.l o name) throws IOException {
        Intrinsics.p(name, "name");
        int iS = name.s();
        for (int i10 = 0; i10 < iS; i10++) {
            byte bG = name.G(i10);
            if (65 <= bG && bG < 91) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: ".concat(name.s0()));
            }
        }
        return name;
    }

    @qd.l
    public final Map<o, Integer> b() {
        return f115166i;
    }

    @qd.l
    public final okhttp3.internal.http2.b[] c() {
        return f115165h;
    }
}