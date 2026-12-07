package coil3.disk;

import androidx.camera.camera2.internal.q2;
import coil3.util.n;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.k;
import kotlinx.coroutines.m3;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.s2;
import okio.a1;
import okio.m0;
import okio.s0;
import okio.v;
import okio.v0;
import okio.w;
import okio.w0;
import org.apache.commons.io.j;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: DiskLruCache.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0085\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\b\u0005*\u0001f\b\u0000\u0018\u0000 i2\u00060\u0001j\u0002`\u0002:\u0004B>@<B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u0012J\u000f\u0010\u001b\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u0012J#\u0010 \u001a\u00020\u00102\n\u0010\u001d\u001a\u00060\u001cR\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\"\u0010#J\u001b\u0010&\u001a\u00020\u001e2\n\u0010%\u001a\u00060$R\u00020\u0000H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0010H\u0002¢\u0006\u0004\b(\u0010\u0012J\u000f\u0010)\u001a\u00020\u0010H\u0002¢\u0006\u0004\b)\u0010\u0012J\u000f\u0010*\u001a\u00020\u001eH\u0002¢\u0006\u0004\b*\u0010#J\u000f\u0010+\u001a\u00020\u0010H\u0002¢\u0006\u0004\b+\u0010\u0012J\u000f\u0010,\u001a\u00020\u0010H\u0002¢\u0006\u0004\b,\u0010\u0012J\u0017\u0010.\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\u0016H\u0002¢\u0006\u0004\b.\u0010\u0019J\r\u0010/\u001a\u00020\u0010¢\u0006\u0004\b/\u0010\u0012J\u001e\u00101\u001a\b\u0018\u000100R\u00020\u00002\u0006\u0010-\u001a\u00020\u0016H\u0086\u0002¢\u0006\u0004\b1\u00102J\u001b\u00103\u001a\b\u0018\u00010\u001cR\u00020\u00002\u0006\u0010-\u001a\u00020\u0016¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\t¢\u0006\u0004\b5\u00106J\u0015\u00107\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0010H\u0016¢\u0006\u0004\b9\u0010\u0012J\r\u0010:\u001a\u00020\u0010¢\u0006\u0004\b:\u0010\u0012J\r\u0010;\u001a\u00020\u0010¢\u0006\u0004\b;\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010AR\u0014\u0010D\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010=R\u0014\u0010F\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010=R\u0014\u0010H\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010=R$\u0010L\u001a\u0012\u0012\u0004\u0012\u00020\u0016\u0012\b\u0012\u00060$R\u00020\u00000I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010P\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010U\u001a\u00060Qj\u0002`R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u00105\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010?R\u0016\u0010X\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010AR\u0018\u0010[\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010]\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010)R\u0016\u0010_\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010)R\u0016\u0010a\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010)R\u0016\u0010c\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010)R\u0016\u0010e\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010)R\u0014\u0010\u0004\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010h¨\u0006j"}, d2 = {"Lcoil3/disk/d;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Lokio/v;", "fileSystem", "Lokio/s0;", "directory", "Lkotlinx/coroutines/m0;", "cleanupDispatcher", "", "maxSize", "", "appVersion", "valueCount", "<init>", "(Lokio/v;Lokio/s0;Lkotlinx/coroutines/m0;JII)V", "", "Q", "()V", "Lokio/m;", "L", "()Lokio/m;", "", "line", "R", "(Ljava/lang/String;)V", "P", "b0", "Lcoil3/disk/d$b;", "editor", "", "success", "x", "(Lcoil3/disk/d$b;Z)V", "H", "()Z", "Lcoil3/disk/d$c;", "entry", "V", "(Lcoil3/disk/d$c;)Z", "v", "Z", "W", "y", "K", "key", "a0", "D", "Lcoil3/disk/d$d;", "C", "(Ljava/lang/String;)Lcoil3/disk/d$d;", "z", "(Ljava/lang/String;)Lcoil3/disk/d$b;", "size", "()J", "T", "(Ljava/lang/String;)Z", "close", "flush", "A", "a", "Lokio/s0;", "b", "J", "c", "I", "d", "e", "journalFile", "f", "journalFileTmp", "g", "journalFileBackup", "", "h", "Ljava/util/Map;", "lruEntries", "Lkotlinx/coroutines/r0;", "i", "Lkotlinx/coroutines/r0;", "cleanupScope", "", "Lkotlinx/atomicfu/locks/SynchronizedObject;", "j", "Ljava/lang/Object;", "lock", "k", "l", "operationsSinceRewrite", "m", "Lokio/m;", "journalWriter", "n", "hasJournalErrors", "o", "initialized", "p", "closed", "q", "mostRecentTrimFailed", "r", "mostRecentRebuildFailed", "coil3/disk/d$e", "s", "Lcoil3/disk/d$e;", "t", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDiskLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiskLruCache.kt\ncoil3/disk/DiskLruCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Okio.kt\nokio/Okio__OkioKt\n+ 4 FileSystem.kt\nokio/FileSystem\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 6 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,860:1\n1#2:861\n66#3:862\n52#3,4:864\n60#3,10:869\n56#3,3:879\n71#3,3:882\n52#3,4:895\n60#3,10:900\n56#3,18:910\n67#4:863\n68#4:868\n80#4:892\n165#4:893\n81#4:894\n82#4:899\n381#5,7:885\n37#6,2:928\n37#6,2:930\n*S KotlinDebug\n*F\n+ 1 DiskLruCache.kt\ncoil3/disk/DiskLruCache\n*L\n207#1:862\n207#1:864,4\n207#1:869,10\n207#1:879,3\n207#1:882,3\n319#1:895,4\n319#1:900,10\n319#1:910,18\n207#1:863\n207#1:868\n319#1:892\n319#1:893\n319#1:894\n319#1:899\n270#1:885,7\n578#1:928,2\n632#1:930,2\n*E\n"})
public final class d implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final s0 f68966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f68967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f68968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f68969d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private final s0 f68970e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    private final s0 f68971f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    private final s0 f68972g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @l
    private final Map<String, c> f68973h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @l
    private final r0 f68974i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @l
    private final Object f68975j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f68976k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f68977l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @m
    private okio.m f68978m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f68979n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f68980o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f68981p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f68982q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f68983r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @l
    private final e f68984s;

    @l
    private static final String A = "DIRTY";

    @l
    private static final String B = "REMOVE";

    @l
    private static final String C = "READ";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @l
    public static final String f68960u = "journal";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @l
    public static final String f68961v = "journal.tmp";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @l
    public static final String f68962w = "journal.bkp";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @l
    public static final String f68963x = "libcore.io.DiskLruCache";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @l
    public static final String f68964y = "1";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @l
    private static final String f68965z = "CLEAN";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @l
    public static final a f68959t = new a();

    @l
    private static final Regex D = new Regex("[a-z0-9_-]{1,120}");

    /* JADX INFO: compiled from: DiskLruCache.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080T¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\u0007\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048\u0000X\u0080T¢\u0006\f\n\u0004\b\b\u0010\u0006\u0012\u0004\b\t\u0010\u0003R\u001a\u0010\n\u001a\u00020\u00048\u0000X\u0080T¢\u0006\f\n\u0004\b\n\u0010\u0006\u0012\u0004\b\u000b\u0010\u0003R\u001a\u0010\f\u001a\u00020\u00048\u0000X\u0080T¢\u0006\f\n\u0004\b\f\u0010\u0006\u0012\u0004\b\r\u0010\u0003R\u001a\u0010\u000e\u001a\u00020\u00048\u0000X\u0080T¢\u0006\f\n\u0004\b\u000e\u0010\u0006\u0012\u0004\b\u000f\u0010\u0003R\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0006R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0006R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcoil3/disk/d$a;", "", "<init>", "()V", "", "JOURNAL_FILE", "Ljava/lang/String;", "a", "JOURNAL_FILE_TMP", "c", "JOURNAL_FILE_BACKUP", "b", "MAGIC", "d", "VERSION", "e", "CLEAN", "DIRTY", "REMOVE", "READ", "Lkotlin/text/Regex;", "LEGAL_KEY_PATTERN", "Lkotlin/text/Regex;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public static /* synthetic */ void a() {
        }

        public static /* synthetic */ void b() {
        }

        public static /* synthetic */ void c() {
        }

        public static /* synthetic */ void d() {
        }

        public static /* synthetic */ void e() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0018\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0012J\u0013\u0010\u0015\u001a\b\u0018\u00010\u0014R\u00020\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0012R\u001b\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR\u0017\u0010!\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcoil3/disk/d$b;", "", "Lcoil3/disk/d$c;", "Lcoil3/disk/d;", "entry", "<init>", "(Lcoil3/disk/d;Lcoil3/disk/d$c;)V", "", "success", "", "d", "(Z)V", "", "index", "Lokio/s0;", "f", "(I)Lokio/s0;", "e", "()V", "b", "Lcoil3/disk/d$d;", "c", "()Lcoil3/disk/d$d;", "a", "Lcoil3/disk/d$c;", "g", "()Lcoil3/disk/d$c;", "Z", "closed", "", "[Z", "h", "()[Z", "written", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDiskLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiskLruCache.kt\ncoil3/disk/DiskLruCache$Editor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,860:1\n1#2:861\n*E\n"})
    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final c f68985a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f68986b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @l
        private final boolean[] f68987c;

        public b(@l c cVar) {
            this.f68985a = cVar;
            this.f68987c = new boolean[d.this.f68969d];
        }

        private final void d(boolean z10) {
            Object obj = d.this.f68975j;
            d dVar = d.this;
            synchronized (obj) {
                try {
                    if (this.f68986b) {
                        throw new IllegalStateException("editor is closed");
                    }
                    if (Intrinsics.g(this.f68985a.b(), this)) {
                        dVar.x(this, z10);
                    }
                    this.f68986b = true;
                    Unit unit = Unit.f107790a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void a() {
            d(false);
        }

        public final void b() {
            d(true);
        }

        @m
        public final C0691d c() {
            C0691d c0691dC;
            Object obj = d.this.f68975j;
            d dVar = d.this;
            synchronized (obj) {
                d(true);
                c0691dC = dVar.C(this.f68985a.d());
            }
            return c0691dC;
        }

        public final void e() {
            if (Intrinsics.g(this.f68985a.b(), this)) {
                this.f68985a.m(true);
            }
        }

        @l
        public final s0 f(int i10) {
            s0 s0Var;
            Object obj = d.this.f68975j;
            d dVar = d.this;
            synchronized (obj) {
                if (this.f68986b) {
                    throw new IllegalStateException("editor is closed");
                }
                this.f68987c[i10] = true;
                s0 s0Var2 = this.f68985a.c().get(i10);
                n.b(dVar.f68984s, s0Var2, false, 2, null);
                s0Var = s0Var2;
            }
            return s0Var;
        }

        @l
        public final c g() {
            return this.f68985a;
        }

        @l
        public final boolean[] h() {
            return this.f68987c;
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.kt */
    @Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0016\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\b\u0018\u00010\u000fR\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001c\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR'\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0013\u0010\"R'\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f8\u0006¢\u0006\f\n\u0004\b\u0015\u0010!\u001a\u0004\b \u0010\"R\"\u0010+\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010/\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010&\u001a\u0004\b-\u0010(\"\u0004\b.\u0010*R(\u00105\u001a\b\u0018\u000100R\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u00101\u001a\u0004\b\u0018\u00102\"\u0004\b3\u00104R\"\u0010;\u001a\u0002068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u00107\u001a\u0004\b,\u00108\"\u0004\b9\u0010:¨\u0006<"}, d2 = {"Lcoil3/disk/d$c;", "", "", "key", "<init>", "(Lcoil3/disk/d;Ljava/lang/String;)V", "", "strings", "", "j", "(Ljava/util/List;)V", "Lokio/m;", "writer", "o", "(Lokio/m;)V", "Lcoil3/disk/d$d;", "Lcoil3/disk/d;", "n", "()Lcoil3/disk/d$d;", "a", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "", "b", "[J", "e", "()[J", "lengths", "Ljava/util/ArrayList;", "Lokio/s0;", "Lkotlin/collections/ArrayList;", "c", "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "cleanFiles", "dirtyFiles", "", "Z", "g", "()Z", "l", "(Z)V", "readable", "f", "h", "m", "zombie", "Lcoil3/disk/d$b;", "Lcoil3/disk/d$b;", "()Lcoil3/disk/d$b;", "i", "(Lcoil3/disk/d$b;)V", "currentEditor", "", "I", "()I", "k", "(I)V", "lockingSnapshotCount", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDiskLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiskLruCache.kt\ncoil3/disk/DiskLruCache$Entry\n+ 2 collections.kt\ncoil3/util/CollectionsKt\n*L\n1#1,860:1\n43#2,4:861\n*S KotlinDebug\n*F\n+ 1 DiskLruCache.kt\ncoil3/disk/DiskLruCache$Entry\n*L\n832#1:861,4\n*E\n"})
    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final String f68989a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @l
        private final long[] f68990b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @l
        private final ArrayList<s0> f68991c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @l
        private final ArrayList<s0> f68992d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f68993e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f68994f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @m
        private b f68995g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f68996h;

        public c(@l String str) {
            this.f68989a = str;
            this.f68990b = new long[d.this.f68969d];
            this.f68991c = new ArrayList<>(d.this.f68969d);
            this.f68992d = new ArrayList<>(d.this.f68969d);
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append(j.f116242a);
            int length = sb2.length();
            int i10 = d.this.f68969d;
            for (int i11 = 0; i11 < i10; i11++) {
                sb2.append(i11);
                this.f68991c.add(d.this.f68966a.s(sb2.toString()));
                sb2.append(".tmp");
                this.f68992d.add(d.this.f68966a.s(sb2.toString()));
                sb2.setLength(length);
            }
        }

        @l
        public final ArrayList<s0> a() {
            return this.f68991c;
        }

        @m
        public final b b() {
            return this.f68995g;
        }

        @l
        public final ArrayList<s0> c() {
            return this.f68992d;
        }

        @l
        public final String d() {
            return this.f68989a;
        }

        @l
        public final long[] e() {
            return this.f68990b;
        }

        public final int f() {
            return this.f68996h;
        }

        public final boolean g() {
            return this.f68993e;
        }

        public final boolean h() {
            return this.f68994f;
        }

        public final void i(@m b bVar) {
            this.f68995g = bVar;
        }

        public final void j(@l List<String> list) throws IOException {
            if (list.size() != d.this.f68969d) {
                throw new IOException("unexpected journal line: " + list);
            }
            try {
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    this.f68990b[i10] = Long.parseLong(list.get(i10));
                }
            } catch (NumberFormatException unused) {
                throw new IOException("unexpected journal line: " + list);
            }
        }

        public final void k(int i10) {
            this.f68996h = i10;
        }

        public final void l(boolean z10) {
            this.f68993e = z10;
        }

        public final void m(boolean z10) {
            this.f68994f = z10;
        }

        @m
        public final C0691d n() {
            if (!this.f68993e || this.f68995g != null || this.f68994f) {
                return null;
            }
            ArrayList<s0> arrayList = this.f68991c;
            d dVar = d.this;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (!dVar.f68984s.w(arrayList.get(i10))) {
                    try {
                        d.k(dVar, this);
                    } catch (IOException unused) {
                    }
                    return null;
                }
            }
            this.f68996h++;
            return d.this.new C0691d(this);
        }

        public final void o(@l okio.m mVar) throws IOException {
            for (long j10 : this.f68990b) {
                mVar.writeByte(32).s1(j10);
            }
        }
    }

    /* JADX INFO: renamed from: coil3.disk.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DiskLruCache.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\u0010\u0005\u001a\u00060\u0003R\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\b\u0018\u00010\u0010R\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0005\u001a\u00060\u0003R\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcoil3/disk/d$d;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Lcoil3/disk/d$c;", "Lcoil3/disk/d;", "entry", "<init>", "(Lcoil3/disk/d;Lcoil3/disk/d$c;)V", "", "index", "Lokio/s0;", "b", "(I)Lokio/s0;", "", "close", "()V", "Lcoil3/disk/d$b;", "a", "()Lcoil3/disk/d$b;", "Lcoil3/disk/d$c;", "c", "()Lcoil3/disk/d$c;", "", "Z", "closed", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDiskLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiskLruCache.kt\ncoil3/disk/DiskLruCache$Snapshot\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,860:1\n1#2:861\n*E\n"})
    public final class C0691d implements AutoCloseable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final c f68998a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f68999b;

        public C0691d(@l c cVar) {
            this.f68998a = cVar;
        }

        @m
        public final b a() {
            b bVarZ;
            Object obj = d.this.f68975j;
            d dVar = d.this;
            synchronized (obj) {
                close();
                bVarZ = dVar.z(this.f68998a.d());
            }
            return bVarZ;
        }

        @l
        public final s0 b(int i10) {
            if (this.f68999b) {
                throw new IllegalStateException("snapshot is closed");
            }
            return this.f68998a.a().get(i10);
        }

        @l
        public final c c() {
            return this.f68998a;
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            if (this.f68999b) {
                return;
            }
            this.f68999b = true;
            Object obj = d.this.f68975j;
            d dVar = d.this;
            synchronized (obj) {
                try {
                    this.f68998a.k(r2.f() - 1);
                    if (this.f68998a.f() == 0 && this.f68998a.h()) {
                        d.k(dVar, this.f68998a);
                    }
                    Unit unit = Unit.f107790a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"coil3/disk/d$e", "Lokio/w;", "Lokio/s0;", "file", "", "mustCreate", "Lokio/a1;", "K", "(Lokio/s0;Z)Lokio/a1;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDiskLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiskLruCache.kt\ncoil3/disk/DiskLruCache$fileSystem$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,860:1\n1#2:861\n*E\n"})
    public static final class e extends w {
        e(v vVar) {
            super(vVar);
        }

        @Override // okio.w, okio.v
        public a1 K(s0 s0Var, boolean z10) throws IOException {
            s0 s0VarQ = s0Var.q();
            if (s0VarQ != null) {
                j(s0VarQ);
            }
            return super.K(s0Var, z10);
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "coil3.disk.DiskLruCache$launchCleanup$1", f = "DiskLruCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f69001a;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new f(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f69001a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            Object obj2 = d.this.f68975j;
            d dVar = d.this;
            synchronized (obj2) {
                if (!dVar.f68980o || dVar.f68981p) {
                    return Unit.f107790a;
                }
                try {
                    dVar.Z();
                } catch (IOException unused) {
                    dVar.f68982q = true;
                }
                try {
                    if (dVar.H()) {
                        dVar.b0();
                    }
                } catch (IOException unused2) {
                    dVar.f68983r = true;
                    dVar.f68978m = m0.d(m0.c());
                }
                return Unit.f107790a;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((f) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public d(@l v vVar, @l s0 s0Var, @l kotlinx.coroutines.m0 m0Var, long j10, int i10, int i11) {
        this.f68966a = s0Var;
        this.f68967b = j10;
        this.f68968c = i10;
        this.f68969d = i11;
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i11 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        this.f68970e = s0Var.s("journal");
        this.f68971f = s0Var.s("journal.tmp");
        this.f68972g = s0Var.s("journal.bkp");
        this.f68973h = coil3.util.e.b(0, 0.0f, 3, null);
        this.f68974i = kotlinx.coroutines.s0.a(CoroutineContext.Element.DefaultImpls.d((s2) m3.c(null, 1, null), kotlinx.coroutines.m0.N0(m0Var, 1, null, 2, null)));
        this.f68975j = new Object();
        this.f68984s = new e(vVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean H() {
        return this.f68977l >= 2000;
    }

    private final void K() {
        k.f(this.f68974i, null, null, new f(null), 3, null);
    }

    private final okio.m L() {
        return m0.d(new coil3.disk.e(this.f68984s.d(this.f68970e), new Function1() { // from class: coil3.disk.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return d.a(this.f68958a, (IOException) obj);
            }
        }));
    }

    private static final Unit N(d dVar, IOException iOException) {
        dVar.f68979n = true;
        return Unit.f107790a;
    }

    private final void P() throws IOException {
        Iterator<c> it = this.f68973h.values().iterator();
        long j10 = 0;
        while (it.hasNext()) {
            c next = it.next();
            int i10 = 0;
            if (next.b() == null) {
                int i11 = this.f68969d;
                while (i10 < i11) {
                    j10 += next.e()[i10];
                    i10++;
                }
            } else {
                next.i(null);
                int i12 = this.f68969d;
                while (i10 < i12) {
                    this.f68984s.q(next.a().get(i10));
                    this.f68984s.q(next.c().get(i10));
                    i10++;
                }
                it.remove();
            }
        }
        this.f68976k = j10;
    }

    private final void Q() throws Throwable {
        okio.n nVarE = m0.e(this.f68984s.M(this.f68970e));
        try {
            String strA3 = ((w0) nVarE).a3(Long.MAX_VALUE);
            String strA32 = ((w0) nVarE).a3(Long.MAX_VALUE);
            String strA33 = ((w0) nVarE).a3(Long.MAX_VALUE);
            String strA34 = ((w0) nVarE).a3(Long.MAX_VALUE);
            String strA35 = ((w0) nVarE).a3(Long.MAX_VALUE);
            if (!"libcore.io.DiskLruCache".equals(strA3) || !"1".equals(strA32) || !Intrinsics.g(String.valueOf(this.f68968c), strA33) || !Intrinsics.g(String.valueOf(this.f68969d), strA34) || strA35.length() > 0) {
                throw new IOException("unexpected journal header: [" + strA3 + ", " + strA32 + ", " + strA33 + ", " + strA34 + ", " + strA35 + ']');
            }
            int i10 = 0;
            while (true) {
                try {
                    R(((w0) nVarE).a3(Long.MAX_VALUE));
                    i10++;
                } catch (EOFException unused) {
                    this.f68977l = i10 - this.f68973h.size();
                    w0 w0Var = (w0) nVarE;
                    if (w0Var.c4()) {
                        this.f68978m = L();
                    } else {
                        b0();
                    }
                    Unit unit = Unit.f107790a;
                    try {
                        w0Var.close();
                        th = null;
                    } catch (Throwable th) {
                        th = th;
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                ((w0) nVarE).close();
            } catch (Throwable th3) {
                ExceptionsKt.a(th, th3);
            }
        }
        if (th != null) {
            throw th;
        }
    }

    private final void R(String str) throws IOException {
        String strSubstring;
        int iI3 = StringsKt.I3(str, StringUtil.SPACE, 0, false, 6, null);
        if (iI3 == -1) {
            throw new IOException(q2.a("unexpected journal line: ", str));
        }
        int i10 = iI3 + 1;
        int iI32 = StringsKt.I3(str, StringUtil.SPACE, i10, false, 4, null);
        if (iI32 == -1) {
            strSubstring = str.substring(i10);
            Intrinsics.o(strSubstring, "substring(...)");
            if (iI3 == 6 && StringsKt.J2(str, "REMOVE", false, 2, null)) {
                this.f68973h.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i10, iI32);
            Intrinsics.o(strSubstring, "substring(...)");
        }
        Map<String, c> map = this.f68973h;
        c cVar = map.get(strSubstring);
        if (cVar == null) {
            cVar = new c(strSubstring);
            map.put(strSubstring, cVar);
        }
        c cVar2 = cVar;
        if (iI32 != -1 && iI3 == 5 && StringsKt.J2(str, "CLEAN", false, 2, null)) {
            String strSubstring2 = str.substring(iI32 + 1);
            Intrinsics.o(strSubstring2, "substring(...)");
            List<String> listN5 = StringsKt.n5(strSubstring2, new char[]{StringUtil.SPACE}, false, 0, 6, null);
            cVar2.l(true);
            cVar2.i(null);
            cVar2.j(listN5);
            return;
        }
        if (iI32 == -1 && iI3 == 5 && StringsKt.J2(str, "DIRTY", false, 2, null)) {
            cVar2.i(new b(cVar2));
        } else if (iI32 != -1 || iI3 != 4 || !StringsKt.J2(str, "READ", false, 2, null)) {
            throw new IOException(q2.a("unexpected journal line: ", str));
        }
    }

    private final boolean V(c cVar) throws IOException {
        okio.m mVar;
        if (cVar.f() > 0 && (mVar = this.f68978m) != null) {
            mVar.i3("DIRTY");
            mVar.writeByte(32);
            mVar.i3(cVar.d());
            mVar.writeByte(10);
            mVar.flush();
        }
        if (cVar.f() > 0 || cVar.b() != null) {
            cVar.m(true);
            return true;
        }
        int i10 = this.f68969d;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f68984s.q(cVar.a().get(i11));
            this.f68976k -= cVar.e()[i11];
            cVar.e()[i11] = 0;
        }
        this.f68977l++;
        okio.m mVar2 = this.f68978m;
        if (mVar2 != null) {
            mVar2.i3("REMOVE");
            mVar2.writeByte(32);
            mVar2.i3(cVar.d());
            mVar2.writeByte(10);
        }
        this.f68973h.remove(cVar.d());
        if (H()) {
            K();
        }
        return true;
    }

    private final boolean W() throws IOException {
        for (c cVar : this.f68973h.values()) {
            if (!cVar.h()) {
                V(cVar);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Z() {
        while (this.f68976k > this.f68967b) {
            if (!W()) {
                return;
            }
        }
        this.f68982q = false;
    }

    public static Unit a(d dVar, IOException iOException) {
        dVar.f68979n = true;
        return Unit.f107790a;
    }

    private final void a0(String str) {
        if (!D.m(str)) {
            throw new IllegalArgumentException(a0.c.a("keys must match regex [a-z0-9_-]{1,120}: \"", str, '\"').toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b0() {
        Throwable th;
        synchronized (this.f68975j) {
            try {
                okio.m mVar = this.f68978m;
                if (mVar != null) {
                    mVar.close();
                }
                okio.m mVarD = m0.d(this.f68984s.K(this.f68971f, false));
                try {
                    v0 v0Var = (v0) mVarD;
                    v0Var.i3("libcore.io.DiskLruCache").writeByte(10);
                    v0Var.i3("1").writeByte(10);
                    v0Var.s1(this.f68968c);
                    v0Var.writeByte(10);
                    v0Var.s1(this.f68969d);
                    v0Var.writeByte(10);
                    v0Var.writeByte(10);
                    for (c cVar : this.f68973h.values()) {
                        if (cVar.b() != null) {
                            v0Var.i3("DIRTY");
                            v0Var.writeByte(32);
                            v0Var.i3(cVar.d());
                            v0Var.writeByte(10);
                        } else {
                            v0Var.i3("CLEAN");
                            v0Var.writeByte(32);
                            v0Var.i3(cVar.d());
                            cVar.o(mVarD);
                            v0Var.writeByte(10);
                        }
                    }
                    Unit unit = Unit.f107790a;
                    try {
                        v0Var.close();
                        th = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    try {
                        ((v0) mVarD).close();
                    } catch (Throwable th4) {
                        ExceptionsKt.a(th3, th4);
                    }
                    th = th3;
                }
                if (th != null) {
                    throw th;
                }
                if (this.f68984s.w(this.f68970e)) {
                    this.f68984s.g(this.f68970e, this.f68972g);
                    this.f68984s.g(this.f68971f, this.f68970e);
                    this.f68984s.q(this.f68972g);
                } else {
                    this.f68984s.g(this.f68971f, this.f68970e);
                }
                this.f68978m = L();
                this.f68977l = 0;
                this.f68979n = false;
                this.f68983r = false;
                Unit unit2 = Unit.f107790a;
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    public static final /* synthetic */ boolean k(d dVar, c cVar) throws IOException {
        dVar.V(cVar);
        return true;
    }

    private final void v() {
        if (this.f68981p) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x(b bVar, boolean z10) {
        synchronized (this.f68975j) {
            c cVarG = bVar.g();
            if (!Intrinsics.g(cVarG.b(), bVar)) {
                throw new IllegalStateException("Check failed.");
            }
            if (!z10 || cVarG.h()) {
                int i10 = this.f68969d;
                for (int i11 = 0; i11 < i10; i11++) {
                    this.f68984s.q(cVarG.c().get(i11));
                }
            } else {
                int i12 = this.f68969d;
                for (int i13 = 0; i13 < i12; i13++) {
                    if (bVar.h()[i13] && !this.f68984s.w(cVarG.c().get(i13))) {
                        bVar.a();
                        return;
                    }
                }
                int i14 = this.f68969d;
                for (int i15 = 0; i15 < i14; i15++) {
                    s0 s0Var = cVarG.c().get(i15);
                    s0 s0Var2 = cVarG.a().get(i15);
                    if (this.f68984s.w(s0Var)) {
                        this.f68984s.g(s0Var, s0Var2);
                    } else {
                        n.b(this.f68984s, cVarG.a().get(i15), false, 2, null);
                    }
                    long j10 = cVarG.e()[i15];
                    Long lH = this.f68984s.D(s0Var2).h();
                    long jLongValue = lH != null ? lH.longValue() : 0L;
                    cVarG.e()[i15] = jLongValue;
                    this.f68976k = (this.f68976k - j10) + jLongValue;
                }
            }
            cVarG.i(null);
            if (cVarG.h()) {
                V(cVarG);
                return;
            }
            this.f68977l++;
            okio.m mVar = this.f68978m;
            Intrinsics.m(mVar);
            if (z10 || cVarG.g()) {
                cVarG.l(true);
                mVar.i3("CLEAN");
                mVar.writeByte(32);
                mVar.i3(cVarG.d());
                cVarG.o(mVar);
                mVar.writeByte(10);
            } else {
                this.f68973h.remove(cVarG.d());
                mVar.i3("REMOVE");
                mVar.writeByte(32);
                mVar.i3(cVarG.d());
                mVar.writeByte(10);
            }
            mVar.flush();
            if (this.f68976k > this.f68967b || H()) {
                K();
            }
            Unit unit = Unit.f107790a;
        }
    }

    private final void y() throws IOException {
        close();
        n.d(this.f68984s, this.f68966a);
    }

    public final void A() {
        synchronized (this.f68975j) {
            try {
                D();
                for (c cVar : (c[]) this.f68973h.values().toArray(new c[0])) {
                    V(cVar);
                }
                this.f68982q = false;
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @m
    public final C0691d C(@l String str) {
        C0691d c0691dN;
        synchronized (this.f68975j) {
            v();
            a0(str);
            D();
            c cVar = this.f68973h.get(str);
            if (cVar != null && (c0691dN = cVar.n()) != null) {
                this.f68977l++;
                okio.m mVar = this.f68978m;
                Intrinsics.m(mVar);
                mVar.i3("READ");
                mVar.writeByte(32);
                mVar.i3(str);
                mVar.writeByte(10);
                if (H()) {
                    K();
                }
                return c0691dN;
            }
            return null;
        }
    }

    public final void D() {
        synchronized (this.f68975j) {
            try {
                if (this.f68980o) {
                    return;
                }
                this.f68984s.q(this.f68971f);
                if (this.f68984s.w(this.f68972g)) {
                    if (this.f68984s.w(this.f68970e)) {
                        this.f68984s.q(this.f68972g);
                    } else {
                        this.f68984s.g(this.f68972g, this.f68970e);
                    }
                }
                if (this.f68984s.w(this.f68970e)) {
                    try {
                        Q();
                        P();
                        this.f68980o = true;
                        return;
                    } catch (IOException unused) {
                        try {
                            y();
                            this.f68981p = false;
                            b0();
                            this.f68980o = true;
                            Unit unit = Unit.f107790a;
                        } catch (Throwable th) {
                            this.f68981p = false;
                            throw th;
                        }
                    }
                }
                b0();
                this.f68980o = true;
                Unit unit2 = Unit.f107790a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean T(@l String str) {
        synchronized (this.f68975j) {
            v();
            a0(str);
            D();
            c cVar = this.f68973h.get(str);
            if (cVar == null) {
                return false;
            }
            V(cVar);
            if (this.f68976k <= this.f68967b) {
                this.f68982q = false;
            }
            return true;
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.f68975j) {
            try {
                if (this.f68980o && !this.f68981p) {
                    for (c cVar : (c[]) this.f68973h.values().toArray(new c[0])) {
                        b bVarB = cVar.b();
                        if (bVarB != null) {
                            bVarB.e();
                        }
                    }
                    Z();
                    kotlinx.coroutines.s0.f(this.f68974i, null, 1, null);
                    okio.m mVar = this.f68978m;
                    Intrinsics.m(mVar);
                    mVar.close();
                    this.f68978m = null;
                    this.f68981p = true;
                    Unit unit = Unit.f107790a;
                    return;
                }
                this.f68981p = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void flush() {
        synchronized (this.f68975j) {
            if (this.f68980o) {
                v();
                Z();
                okio.m mVar = this.f68978m;
                Intrinsics.m(mVar);
                mVar.flush();
                Unit unit = Unit.f107790a;
            }
        }
    }

    public final long size() {
        long j10;
        synchronized (this.f68975j) {
            D();
            j10 = this.f68976k;
        }
        return j10;
    }

    @m
    public final b z(@l String str) {
        synchronized (this.f68975j) {
            v();
            a0(str);
            D();
            c cVar = this.f68973h.get(str);
            if ((cVar != null ? cVar.b() : null) != null) {
                return null;
            }
            if (cVar != null && cVar.f() != 0) {
                return null;
            }
            if (!this.f68982q && !this.f68983r) {
                okio.m mVar = this.f68978m;
                Intrinsics.m(mVar);
                mVar.i3("DIRTY");
                mVar.writeByte(32);
                mVar.i3(str);
                mVar.writeByte(10);
                mVar.flush();
                if (this.f68979n) {
                    return null;
                }
                if (cVar == null) {
                    cVar = new c(str);
                    this.f68973h.put(str, cVar);
                }
                b bVar = new b(cVar);
                cVar.i(bVar);
                return bVar;
            }
            K();
            return null;
        }
    }
}