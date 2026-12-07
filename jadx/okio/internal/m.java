package okio.internal;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import okio.i1;
import okio.m0;
import okio.s0;
import okio.t;
import okio.v;
import okio.w0;

/* JADX INFO: compiled from: ZipFiles.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\b\"\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a5\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0000¢\u0006\u0004\b\t\u0010\n\u001a)\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0011\u001a\u00020\u0005*\u00020\u0010H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001b\u0010\u0017\u001a\u00020\u0013*\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a5\u0010\u001f\u001a\u00020\u001d*\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00192\u0018\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001bH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u0013\u0010!\u001a\u00020\u001d*\u00020\u0010H\u0000¢\u0006\u0004\b!\u0010\"\u001a\u001b\u0010$\u001a\u00020\u0005*\u00020\u00102\u0006\u0010#\u001a\u00020\u0005H\u0000¢\u0006\u0004\b$\u0010%\u001a\u001f\u0010&\u001a\u0004\u0018\u00010\u0005*\u00020\u00102\b\u0010#\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b&\u0010%\u001a\u0017\u0010(\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020\u001cH\u0000¢\u0006\u0004\b(\u0010)\u001a!\u0010,\u001a\u0004\u0018\u00010\u001c2\u0006\u0010*\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u0019H\u0000¢\u0006\u0004\b,\u0010-\"\u0014\u00100\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010/\"\u0014\u00101\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010/\"\u0014\u00102\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010/\"\u0014\u00103\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010/\"\u0014\u00105\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b4\u0010/\"\u0014\u00106\u001a\u00020\u00198\u0000X\u0080T¢\u0006\u0006\n\u0004\b\t\u0010/\"\u0014\u00108\u001a\u00020\u00198\u0000X\u0080T¢\u0006\u0006\n\u0004\b7\u0010/\"\u0014\u00109\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010/\"\u0014\u0010:\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010/\"\u0014\u0010<\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010;\"\u0014\u0010=\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010/\"\u0014\u0010>\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010/\"\u0014\u0010?\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010/\"\u0018\u0010B\u001a\u00020@*\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u0010A¨\u0006C"}, d2 = {"Lokio/s0;", "zipPath", "Lokio/v;", "fileSystem", "Lkotlin/Function1;", "Lokio/internal/l;", "", "predicate", "Lokio/i1;", "f", "(Lokio/s0;Lokio/v;Lkotlin/jvm/functions/Function1;)Lokio/i1;", "", "entries", "", "b", "(Ljava/util/List;)Ljava/util/Map;", "Lokio/n;", "h", "(Lokio/n;)Lokio/internal/l;", "Lokio/internal/i;", "i", "(Lokio/n;)Lokio/internal/i;", "regularRecord", "m", "(Lokio/n;Lokio/internal/i;)Lokio/internal/i;", "", "extraSize", "Lkotlin/Function2;", "", "", "block", "j", "(Lokio/n;ILkotlin/jvm/functions/Function2;)V", "n", "(Lokio/n;)V", "centralDirectoryZipEntry", "k", "(Lokio/n;Lokio/internal/l;)Lokio/internal/l;", "l", "filetime", "d", "(J)J", "date", "time", "c", "(II)Ljava/lang/Long;", "a", "I", "LOCAL_FILE_HEADER_SIGNATURE", "CENTRAL_FILE_HEADER_SIGNATURE", "END_OF_CENTRAL_DIRECTORY_SIGNATURE", "ZIP64_LOCATOR_SIGNATURE", "e", "ZIP64_EOCD_RECORD_SIGNATURE", "COMPRESSION_METHOD_DEFLATED", "g", "COMPRESSION_METHOD_STORED", "BIT_FLAG_ENCRYPTED", "BIT_FLAG_UNSUPPORTED_MASK", "J", "MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE", "HEADER_ID_ZIP64_EXTENDED_INFO", "HEADER_ID_NTFS_EXTRA", "HEADER_ID_EXTENDED_TIMESTAMP", "", "(I)Ljava/lang/String;", "hex", "okio"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nZipFiles.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ZipFiles.kt\nokio/internal/ZipFilesKt\n+ 2 Okio.kt\nokio/Okio__OkioKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,503:1\n52#2,4:504\n52#2,4:508\n52#2,22:512\n60#2,10:534\n56#2,3:544\n71#2,3:547\n52#2,22:550\n60#2,10:572\n56#2,3:582\n71#2,3:585\n1045#3:588\n*S KotlinDebug\n*F\n+ 1 ZipFiles.kt\nokio/internal/ZipFilesKt\n*L\n66#1:504,4\n101#1:508,4\n109#1:512,22\n101#1:534,10\n101#1:544,3\n101#1:547,3\n125#1:550,22\n66#1:572,10\n66#1:582,3\n66#1:585,3\n155#1:588\n*E\n"})
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f115840a = 67324752;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f115841b = 33639248;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f115842c = 101010256;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f115843d = 117853008;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f115844e = 101075792;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f115845f = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f115846g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f115847h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f115848i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f115849j = 4294967295L;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f115850k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f115851l = 10;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f115852m = 21589;

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 ZipFiles.kt\nokio/internal/ZipFilesKt\n*L\n1#1,328:1\n155#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return ComparisonsKt.l(((l) t10).b(), ((l) t11).b());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: ZipFiles.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lokio/internal/l;", "it", "", "d", "(Lokio/internal/l;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<l, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f115853b = new b(1);

        b() {
            super(1);
        }

        @qd.l
        public final Boolean d(@qd.l l it) {
            Intrinsics.p(it, "it");
            return Boolean.TRUE;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(l lVar) {
            d(lVar);
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: ZipFiles.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "headerId", "", "dataSize", "", "d", "(IJ)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends Lambda implements Function2<Integer, Long, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Ref.BooleanRef f115854b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f115855c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Ref.LongRef f115856d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ okio.n f115857e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Ref.LongRef f115858f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Ref.LongRef f115859g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<Long> f115860h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<Long> f115861i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<Long> f115862j;

        /* JADX INFO: compiled from: ZipFiles.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "attributeId", "", "attributeSize", "", "d", "(IJ)V"}, k = 3, mv = {1, 9, 0})
        static final class a extends Lambda implements Function2<Integer, Long, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Ref.ObjectRef<Long> f115863b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ okio.n f115864c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Ref.ObjectRef<Long> f115865d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Ref.ObjectRef<Long> f115866e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Ref.ObjectRef<Long> objectRef, okio.n nVar, Ref.ObjectRef<Long> objectRef2, Ref.ObjectRef<Long> objectRef3) {
                super(2);
                this.f115863b = objectRef;
                this.f115864c = nVar;
                this.f115865d = objectRef2;
                this.f115866e = objectRef3;
            }

            public final void d(int i10, long j10) throws IOException {
                if (i10 == 1) {
                    Ref.ObjectRef<Long> objectRef = this.f115863b;
                    if (objectRef.f108336a != null) {
                        throw new IOException("bad zip: NTFS extra attribute tag 0x0001 repeated");
                    }
                    if (j10 != 24) {
                        throw new IOException("bad zip: NTFS extra attribute tag 0x0001 size != 24");
                    }
                    objectRef.f108336a = Long.valueOf(this.f115864c.o1());
                    this.f115865d.f108336a = Long.valueOf(this.f115864c.o1());
                    this.f115866e.f108336a = Long.valueOf(this.f115864c.o1());
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Long l10) throws IOException {
                d(num.intValue(), l10.longValue());
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Ref.BooleanRef booleanRef, long j10, Ref.LongRef longRef, okio.n nVar, Ref.LongRef longRef2, Ref.LongRef longRef3, Ref.ObjectRef<Long> objectRef, Ref.ObjectRef<Long> objectRef2, Ref.ObjectRef<Long> objectRef3) {
            super(2);
            this.f115854b = booleanRef;
            this.f115855c = j10;
            this.f115856d = longRef;
            this.f115857e = nVar;
            this.f115858f = longRef2;
            this.f115859g = longRef3;
            this.f115860h = objectRef;
            this.f115861i = objectRef2;
            this.f115862j = objectRef3;
        }

        public final void d(int i10, long j10) throws IOException {
            if (i10 != 1) {
                if (i10 != 10) {
                    return;
                }
                if (j10 < 4) {
                    throw new IOException("bad zip: NTFS extra too short");
                }
                this.f115857e.skip(4L);
                okio.n nVar = this.f115857e;
                m.j(nVar, (int) (j10 - 4), new a(this.f115860h, nVar, this.f115861i, this.f115862j));
                return;
            }
            Ref.BooleanRef booleanRef = this.f115854b;
            if (booleanRef.f108329a) {
                throw new IOException("bad zip: zip64 extra repeated");
            }
            booleanRef.f108329a = true;
            if (j10 < this.f115855c) {
                throw new IOException("bad zip: zip64 extra too short");
            }
            Ref.LongRef longRef = this.f115856d;
            long jO1 = longRef.f108335a;
            if (jO1 == 4294967295L) {
                jO1 = this.f115857e.o1();
            }
            longRef.f108335a = jO1;
            Ref.LongRef longRef2 = this.f115858f;
            longRef2.f108335a = longRef2.f108335a == 4294967295L ? this.f115857e.o1() : 0L;
            Ref.LongRef longRef3 = this.f115859g;
            longRef3.f108335a = longRef3.f108335a == 4294967295L ? this.f115857e.o1() : 0L;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Long l10) throws IOException {
            d(num.intValue(), l10.longValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: ZipFiles.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "headerId", "", "dataSize", "", "d", "(IJ)V"}, k = 3, mv = {1, 9, 0})
    static final class d extends Lambda implements Function2<Integer, Long, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ okio.n f115867b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<Integer> f115868c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<Integer> f115869d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<Integer> f115870e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(okio.n nVar, Ref.ObjectRef<Integer> objectRef, Ref.ObjectRef<Integer> objectRef2, Ref.ObjectRef<Integer> objectRef3) {
            super(2);
            this.f115867b = nVar;
            this.f115868c = objectRef;
            this.f115869d = objectRef2;
            this.f115870e = objectRef3;
        }

        public final void d(int i10, long j10) throws IOException {
            if (i10 == m.f115852m) {
                if (j10 < 1) {
                    throw new IOException("bad zip: extended timestamp extra too short");
                }
                byte b10 = this.f115867b.readByte();
                boolean z10 = (b10 & 1) == 1;
                boolean z11 = (b10 & 2) == 2;
                boolean z12 = (b10 & 4) == 4;
                okio.n nVar = this.f115867b;
                long j11 = z10 ? 5L : 1L;
                if (z11) {
                    j11 += 4;
                }
                if (z12) {
                    j11 += 4;
                }
                if (j10 < j11) {
                    throw new IOException("bad zip: extended timestamp extra too short");
                }
                if (z10) {
                    this.f115868c.f108336a = Integer.valueOf(nVar.z4());
                }
                if (z11) {
                    this.f115869d.f108336a = Integer.valueOf(this.f115867b.z4());
                }
                if (z12) {
                    this.f115870e.f108336a = Integer.valueOf(this.f115867b.z4());
                }
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Long l10) throws IOException {
            d(num.intValue(), l10.longValue());
            return Unit.f107790a;
        }
    }

    private static final Map<s0, l> b(List<l> list) {
        s0 s0VarH = s0.a.h(s0.f115928b, "/", false, 1, null);
        Map<s0, l> mapJ0 = MapsKt.j0(new Pair(s0VarH, new l(s0VarH, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, null, null, null, 65532, null)));
        for (l lVar : CollectionsKt.z5(list, new a())) {
            if (mapJ0.put(lVar.b(), lVar) == null) {
                while (true) {
                    s0 s0VarQ = lVar.b().q();
                    if (s0VarQ != null) {
                        l lVar2 = (l) ((LinkedHashMap) mapJ0).get(s0VarQ);
                        if (lVar2 != null) {
                            lVar2.c().add(lVar.b());
                            break;
                        }
                        l lVar3 = new l(s0VarQ, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, null, null, null, 65532, null);
                        mapJ0.put(s0VarQ, lVar3);
                        lVar3.c().add(lVar.b());
                        lVar = lVar3;
                    }
                }
            }
        }
        return mapJ0;
    }

    @qd.m
    public static final Long c(int i10, int i11) {
        if (i11 == -1) {
            return null;
        }
        return Long.valueOf(o.a(((i10 >> 9) & 127) + 1980, (i10 >> 5) & 15, i10 & 31, (i11 >> 11) & 31, (i11 >> 5) & 63, (i11 & 31) << 1));
    }

    public static final long d(long j10) {
        return (j10 / ((long) 10000)) - 11644473600000L;
    }

    private static final String e(int i10) {
        CharsKt.a(16);
        String string = Integer.toString(i10, 16);
        Intrinsics.o(string, "toString(...)");
        return "0x".concat(string);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0053, code lost:
    
        r0.close();
        r5 = r5 - ((long) 20);
        r11 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x005d, code lost:
    
        if (r5 <= r7) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x005f, code lost:
    
        r5 = okio.m0.e(r4.L(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0067, code lost:
    
        r6 = (okio.w0) r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0071, code lost:
    
        if (r6.z4() != okio.internal.m.f115843d) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0073, code lost:
    
        r0 = r6.z4();
        r12 = r6.o1();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0080, code lost:
    
        if (r6.z4() != 1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0082, code lost:
    
        if (r0 != 0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0084, code lost:
    
        r12 = okio.m0.e(r4.L(r12));
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x008c, code lost:
    
        r0 = (okio.w0) r12;
        r13 = r0.z4();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0096, code lost:
    
        if (r13 != okio.internal.m.f115844e) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0098, code lost:
    
        r9 = m(r12, r9);
        r12 = kotlin.Unit.f107790a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x009e, code lost:
    
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a1, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a3, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a5, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ce, code lost:
    
        throw new java.io.IOException("bad zip: expected " + e(okio.internal.m.f115844e) + " but was " + e(r13));
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00cf, code lost:
    
        ((okio.w0) r12).close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00d5, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00d6, code lost:
    
        kotlin.ExceptionsKt.a(r0, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00d9, code lost:
    
        r0 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00de, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e8, code lost:
    
        throw new java.io.IOException("unsupported zip: spanned");
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f2, code lost:
    
        ((okio.w0) r5).close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00f8, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00f9, code lost:
    
        kotlin.ExceptionsKt.a(r0, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00fc, code lost:
    
        r0 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0100, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0105, code lost:
    
        r5 = new java.util.ArrayList();
        r6 = okio.m0.e(r4.L(r9.a()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0116, code lost:
    
        r7 = r9.c();
        r16 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0120, code lost:
    
        r0 = h(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x012e, code lost:
    
        if (r0.s() < r9.a()) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x013a, code lost:
    
        if (((java.lang.Boolean) r20.invoke(r0)).booleanValue() != false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x013c, code lost:
    
        r5.add(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0140, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0143, code lost:
    
        r16 = r16 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x014f, code lost:
    
        throw new java.io.IOException("bad zip: local file header offset >= central directory offset");
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0150, code lost:
    
        r0 = kotlin.Unit.f107790a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0152, code lost:
    
        ((okio.w0) r6).close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0158, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0159, code lost:
    
        r11 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x015b, code lost:
    
        ((okio.w0) r6).close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0161, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0162, code lost:
    
        kotlin.ExceptionsKt.a(r0, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0165, code lost:
    
        r11 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0166, code lost:
    
        if (r11 == null) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0168, code lost:
    
        r3 = new okio.i1(r18, r19, b(r5), r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0171, code lost:
    
        r4.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0174, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0175, code lost:
    
        throw r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0046, code lost:
    
        r9 = i(r11);
        r10 = r0.v1(r9.b());
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0100 A[Catch: all -> 0x0101, TryCatch #4 {all -> 0x0101, blocks: (B:3:0x001b, B:5:0x0029, B:6:0x0032, B:10:0x0053, B:12:0x005f, B:54:0x0100, B:50:0x00f9, B:57:0x0105, B:82:0x0168, B:85:0x0175, B:79:0x0162, B:88:0x0178, B:91:0x0186, B:92:0x018d, B:93:0x018e, B:94:0x0193, B:95:0x0194, B:96:0x01a9, B:58:0x0116, B:61:0x0120, B:63:0x0130, B:65:0x013c, B:68:0x0143, B:69:0x0148, B:70:0x014f, B:71:0x0150, B:76:0x015b, B:7:0x003a, B:9:0x0046, B:47:0x00f2, B:13:0x0067, B:15:0x0073, B:18:0x0084, B:37:0x00dd, B:33:0x00d6, B:40:0x00e1, B:41:0x00e8, B:42:0x00e9), top: B:111:0x001b, inners: #1, #3, #9, #11, #12 }] */
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final i1 f(@qd.l s0 zipPath, @qd.l v fileSystem, @qd.l Function1<? super l, Boolean> predicate) throws IOException {
        Throwable th;
        w0 w0Var;
        Throwable th2;
        Intrinsics.p(zipPath, "zipPath");
        Intrinsics.p(fileSystem, "fileSystem");
        Intrinsics.p(predicate, "predicate");
        t tVarF = fileSystem.F(zipPath);
        try {
            long size = tVarF.size() - ((long) 22);
            long j10 = 0;
            if (size < 0) {
                throw new IOException("not a zip: size=" + tVarF.size());
            }
            long jMax = Math.max(size - PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH, 0L);
            while (true) {
                okio.n nVarE = m0.e(tVarF.L(size));
                try {
                    w0 w0Var2 = (w0) nVarE;
                    if (w0Var2.z4() == f115842c) {
                        break;
                    }
                    w0Var2.close();
                    size--;
                    if (size < jMax) {
                        throw new IOException("not a zip: end of central directory signature not found");
                    }
                    j10 = 0;
                } finally {
                    ((w0) nVarE).close();
                }
            }
            if (th2 != null) {
                throw th2;
            }
            Unit unit = Unit.f107790a;
            try {
                w0Var.close();
                th = null;
            } catch (Throwable th3) {
                th = th3;
            }
            if (th != null) {
            }
        } finally {
        }
    }

    public static /* synthetic */ i1 g(s0 s0Var, v vVar, Function1 function1, int i10, Object obj) throws IOException {
        if ((i10 & 4) != 0) {
            function1 = b.f115853b;
        }
        return f(s0Var, vVar, function1);
    }

    @qd.l
    public static final l h(@qd.l okio.n nVar) throws IOException {
        Intrinsics.p(nVar, "<this>");
        int iZ4 = nVar.z4();
        if (iZ4 != f115841b) {
            throw new IOException("bad zip: expected " + e(f115841b) + " but was " + e(iZ4));
        }
        nVar.skip(4L);
        short sL1 = nVar.l1();
        int i10 = sL1 & 65535;
        if ((sL1 & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + e(i10));
        }
        int iL1 = nVar.l1() & 65535;
        int iL12 = nVar.l1() & 65535;
        int iL13 = nVar.l1() & 65535;
        long jZ4 = ((long) nVar.z4()) & 4294967295L;
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.f108335a = ((long) nVar.z4()) & 4294967295L;
        Ref.LongRef longRef2 = new Ref.LongRef();
        longRef2.f108335a = ((long) nVar.z4()) & 4294967295L;
        int iL14 = nVar.l1() & 65535;
        int iL15 = nVar.l1() & 65535;
        int iL16 = nVar.l1() & 65535;
        nVar.skip(8L);
        Ref.LongRef longRef3 = new Ref.LongRef();
        longRef3.f108335a = ((long) nVar.z4()) & 4294967295L;
        String strV1 = nVar.v1(iL14);
        if (StringsKt.m3(strV1, (char) 0, false, 2, null)) {
            throw new IOException("bad zip: filename contains 0x00");
        }
        long j10 = longRef2.f108335a == 4294967295L ? 8 : 0L;
        if (longRef.f108335a == 4294967295L) {
            j10 += (long) 8;
        }
        if (longRef3.f108335a == 4294967295L) {
            j10 += (long) 8;
        }
        long j11 = j10;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        j(nVar, iL15, new c(booleanRef, j11, longRef2, nVar, longRef, longRef3, objectRef, objectRef2, objectRef3));
        if (j11 <= 0 || booleanRef.f108329a) {
            return new l(s0.a.h(s0.f115928b, "/", false, 1, null).s(strV1), StringsKt.b2(strV1, "/", false, 2, null), nVar.v1(iL16), jZ4, longRef.f108335a, longRef2.f108335a, iL1, longRef3.f108335a, iL13, iL12, (Long) objectRef.f108336a, (Long) objectRef2.f108336a, (Long) objectRef3.f108336a, null, null, null, 57344, null);
        }
        throw new IOException("bad zip: zip64 extra required but absent");
    }

    private static final i i(okio.n nVar) throws IOException {
        int iL1 = nVar.l1() & 65535;
        int iL12 = nVar.l1() & 65535;
        long jL1 = nVar.l1() & 65535;
        if (jL1 != (nVar.l1() & 65535) || iL1 != 0 || iL12 != 0) {
            throw new IOException("unsupported zip: spanned");
        }
        nVar.skip(4L);
        return new i(jL1, 4294967295L & ((long) nVar.z4()), nVar.l1() & 65535);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(okio.n nVar, int i10, Function2<? super Integer, ? super Long, Unit> function2) throws IOException {
        long j10 = i10;
        while (j10 != 0) {
            if (j10 < 4) {
                throw new IOException("bad zip: truncated header in extra field");
            }
            int iL1 = nVar.l1() & 65535;
            long jL1 = ((long) nVar.l1()) & 65535;
            long j11 = j10 - ((long) 4);
            if (j11 < jL1) {
                throw new IOException("bad zip: truncated value in extra field");
            }
            nVar.M3(jL1);
            long size = nVar.getBuffer().size();
            function2.invoke(Integer.valueOf(iL1), Long.valueOf(jL1));
            long size2 = (nVar.getBuffer().size() + jL1) - size;
            if (size2 < 0) {
                throw new IOException(android.support.v4.media.a.a("unsupported zip: too many bytes processed for ", iL1));
            }
            if (size2 > 0) {
                nVar.getBuffer().skip(size2);
            }
            j10 = j11 - jL1;
        }
    }

    @qd.l
    public static final l k(@qd.l okio.n nVar, @qd.l l centralDirectoryZipEntry) throws IOException {
        Intrinsics.p(nVar, "<this>");
        Intrinsics.p(centralDirectoryZipEntry, "centralDirectoryZipEntry");
        l lVarL = l(nVar, centralDirectoryZipEntry);
        Intrinsics.m(lVarL);
        return lVarL;
    }

    private static final l l(okio.n nVar, l lVar) throws IOException {
        int iZ4 = nVar.z4();
        if (iZ4 != f115840a) {
            throw new IOException("bad zip: expected " + e(f115840a) + " but was " + e(iZ4));
        }
        nVar.skip(2L);
        short sL1 = nVar.l1();
        int i10 = sL1 & 65535;
        if ((sL1 & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + e(i10));
        }
        nVar.skip(18L);
        long jL1 = ((long) nVar.l1()) & 65535;
        int iL1 = nVar.l1() & 65535;
        nVar.skip(jL1);
        if (lVar == null) {
            nVar.skip(iL1);
            return null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        j(nVar, iL1, new d(nVar, objectRef, objectRef2, objectRef3));
        return lVar.a((Integer) objectRef.f108336a, (Integer) objectRef2.f108336a, (Integer) objectRef3.f108336a);
    }

    private static final i m(okio.n nVar, i iVar) throws IOException {
        nVar.skip(12L);
        int iZ4 = nVar.z4();
        int iZ42 = nVar.z4();
        long jO1 = nVar.o1();
        if (jO1 != nVar.o1() || iZ4 != 0 || iZ42 != 0) {
            throw new IOException("unsupported zip: spanned");
        }
        nVar.skip(8L);
        return new i(jO1, nVar.o1(), iVar.b());
    }

    public static final void n(@qd.l okio.n nVar) throws IOException {
        Intrinsics.p(nVar, "<this>");
        l(nVar, null);
    }
}