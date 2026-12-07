package okhttp3.internal.cache;

import androidx.camera.camera2.internal.q2;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okio.a1;
import okio.c1;
import okio.m0;
import okio.n;
import okio.v0;
import okio.w0;
import okio.y;
import org.apache.commons.io.j;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: DiskLruCache.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0085\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010)\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004*\u0001v\u0018\u0000 %2\u00020\u00012\u00020\u0002:\u0004@DHJB9\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u0012J\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u0012J\u000f\u0010\u001f\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001f\u0010\u001dJ\u0017\u0010!\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u0016H\u0002¢\u0006\u0004\b!\u0010\u0019J\r\u0010\"\u001a\u00020\u0010¢\u0006\u0004\b\"\u0010\u0012J\u000f\u0010#\u001a\u00020\u0010H\u0000¢\u0006\u0004\b#\u0010\u0012J\u001e\u0010%\u001a\b\u0018\u00010$R\u00020\u00002\u0006\u0010 \u001a\u00020\u0016H\u0086\u0002¢\u0006\u0004\b%\u0010&J'\u0010)\u001a\b\u0018\u00010(R\u00020\u00002\u0006\u0010 \u001a\u00020\u00162\b\b\u0002\u0010'\u001a\u00020\nH\u0007¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\n¢\u0006\u0004\b+\u0010,J#\u0010/\u001a\u00020\u00102\n\u0010-\u001a\u00060(R\u00020\u00002\u0006\u0010.\u001a\u00020\u001bH\u0000¢\u0006\u0004\b/\u00100J\u0015\u00101\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u0016¢\u0006\u0004\b1\u00102J\u001b\u00105\u001a\u00020\u001b2\n\u00104\u001a\u000603R\u00020\u0000H\u0000¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0010H\u0016¢\u0006\u0004\b7\u0010\u0012J\r\u00108\u001a\u00020\u001b¢\u0006\u0004\b8\u0010\u001dJ\u000f\u00109\u001a\u00020\u0010H\u0016¢\u0006\u0004\b9\u0010\u0012J\r\u0010:\u001a\u00020\u0010¢\u0006\u0004\b:\u0010\u0012J\r\u0010;\u001a\u00020\u0010¢\u0006\u0004\b;\u0010\u0012J\r\u0010<\u001a\u00020\u0010¢\u0006\u0004\b<\u0010\u0012J\u0017\u0010>\u001a\f\u0012\b\u0012\u00060$R\u00020\u00000=¢\u0006\u0004\b>\u0010?R\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u001a\u0010\t\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\bJ\u0010I\u001a\u0004\bK\u0010LR*\u0010\u000b\u001a\u00020\n2\u0006\u0010M\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010,\"\u0004\bQ\u0010RR\u0014\u0010T\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010ER\u0014\u0010V\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010ER\u0014\u0010X\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010ER\u0016\u0010+\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010OR\u0018\u0010[\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR*\u0010`\u001a\u0012\u0012\u0004\u0012\u00020\u0016\u0012\b\u0012\u000603R\u00020\u00000\\8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b/\u0010]\u001a\u0004\b^\u0010_R\u0016\u0010b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010IR\u0016\u0010e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010g\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010dR\u0016\u0010h\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010dR\"\u0010l\u001a\u00020\u001b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bi\u0010d\u001a\u0004\bj\u0010\u001d\"\u0004\bd\u0010kR\u0016\u0010n\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010dR\u0016\u0010o\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010dR\u0016\u0010q\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010OR\u0014\u0010u\u001a\u00020r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0014\u0010x\u001a\u00020v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010w¨\u0006y"}, d2 = {"Lokhttp3/internal/cache/d;", "Ljava/io/Closeable;", "Ljava/io/Flushable;", "Lokhttp3/internal/io/a;", "fileSystem", "Ljava/io/File;", "directory", "", "appVersion", "valueCount", "", "maxSize", "Lokhttp3/internal/concurrent/d;", "taskRunner", "<init>", "(Lokhttp3/internal/io/a;Ljava/io/File;IIJLokhttp3/internal/concurrent/d;)V", "", "P", "()V", "Lokio/m;", "L", "()Lokio/m;", "", "line", "Q", "(Ljava/lang/String;)V", "N", "", "K", "()Z", "i", "W", "key", "d0", "H", "R", "Lokhttp3/internal/cache/d$d;", "v", "(Ljava/lang/String;)Lokhttp3/internal/cache/d$d;", "expectedSequenceNumber", "Lokhttp3/internal/cache/d$b;", "r", "(Ljava/lang/String;J)Lokhttp3/internal/cache/d$b;", "size", "()J", "editor", "success", "k", "(Lokhttp3/internal/cache/d$b;Z)V", "T", "(Ljava/lang/String;)Z", "Lokhttp3/internal/cache/d$c;", "entry", "V", "(Lokhttp3/internal/cache/d$c;)Z", "flush", "isClosed", "close", "c0", "o", "u", "", "b0", "()Ljava/util/Iterator;", "a", "Lokhttp3/internal/io/a;", "z", "()Lokhttp3/internal/io/a;", "b", "Ljava/io/File;", "y", "()Ljava/io/File;", "c", "I", "d", "D", "()I", "value", "e", "J", "C", "a0", "(J)V", "f", "journalFile", "g", "journalFileTmp", "h", "journalFileBackup", "j", "Lokio/m;", "journalWriter", "Ljava/util/LinkedHashMap;", "Ljava/util/LinkedHashMap;", "A", "()Ljava/util/LinkedHashMap;", "lruEntries", "l", "redundantOpCount", "m", "Z", "hasJournalErrors", "n", "civilizedFileSystem", "initialized", "p", "x", "(Z)V", "closed", "q", "mostRecentTrimFailed", "mostRecentRebuildFailed", "s", "nextSequenceNumber", "Lokhttp3/internal/concurrent/c;", "t", "Lokhttp3/internal/concurrent/c;", "cleanupQueue", "okhttp3/internal/cache/d$e", "Lokhttp3/internal/cache/d$e;", "cleanupTask", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDiskLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiskLruCache.kt\nokhttp3/internal/cache/DiskLruCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Util.kt\nokhttp3/internal/Util\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,1065:1\n1#2:1066\n608#3,4:1067\n37#4,2:1071\n37#4,2:1073\n*S KotlinDebug\n*F\n+ 1 DiskLruCache.kt\nokhttp3/internal/cache/DiskLruCache\n*L\n215#1:1067,4\n672#1:1071,2\n721#1:1073,2\n*E\n"})
public final class d implements Closeable, Flushable, AutoCloseable {

    @JvmField
    public static final long B = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final okhttp3.internal.io.a f114865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final File f114866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f114867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f114868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f114869e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    private final File f114870f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    private final File f114871g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @l
    private final File f114872h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f114873i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @m
    private okio.m f114874j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @l
    private final LinkedHashMap<String, c> f114875k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f114876l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f114877m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f114878n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f114879o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f114880p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f114881q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f114882r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f114883s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @l
    private final okhttp3.internal.concurrent.c f114884t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @l
    private final e f114885u;

    @l
    @JvmField
    public static final String A = "1";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @l
    @JvmField
    public static final String f114861w = "journal";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @l
    @JvmField
    public static final String f114862x = "journal.tmp";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @l
    @JvmField
    public static final String f114863y = "journal.bkp";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @l
    @JvmField
    public static final String f114864z = "libcore.io.DiskLruCache";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @l
    public static final a f114860v = new a();

    @l
    @JvmField
    public static final Regex C = new Regex("[a-z0-9_-]{1,120}");

    @l
    @JvmField
    public static final String D = "CLEAN";

    @l
    @JvmField
    public static final String E = "DIRTY";

    @l
    @JvmField
    public static final String F = "REMOVE";

    @l
    @JvmField
    public static final String G = "READ";

    /* JADX INFO: compiled from: DiskLruCache.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087D¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0087D¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0006X\u0087D¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00078\u0006X\u0087D¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078\u0006X\u0087D¢\u0006\u0006\n\u0004\b\f\u0010\tR\u0014\u0010\r\u001a\u00020\u00078\u0006X\u0087D¢\u0006\u0006\n\u0004\b\r\u0010\tR\u0014\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00078\u0006X\u0087D¢\u0006\u0006\n\u0004\b\u0011\u0010\tR\u0014\u0010\u0012\u001a\u00020\u00078\u0006X\u0087D¢\u0006\u0006\n\u0004\b\u0012\u0010\tR\u0014\u0010\u0013\u001a\u00020\u00078\u0006X\u0087D¢\u0006\u0006\n\u0004\b\u0013\u0010\tR\u0014\u0010\u0014\u001a\u00020\u00078\u0006X\u0087D¢\u0006\u0006\n\u0004\b\u0014\u0010\t¨\u0006\u0015"}, d2 = {"Lokhttp3/internal/cache/d$a;", "", "<init>", "()V", "", "ANY_SEQUENCE_NUMBER", "J", "", "CLEAN", "Ljava/lang/String;", "DIRTY", "JOURNAL_FILE", "JOURNAL_FILE_BACKUP", "JOURNAL_FILE_TEMP", "Lkotlin/text/Regex;", "LEGAL_KEY_PATTERN", "Lkotlin/text/Regex;", "MAGIC", "READ", "REMOVE", "VERSION_1", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0018\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0015\b\u0000\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\tJ\r\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\tR\u001e\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001d¨\u0006\u001f"}, d2 = {"Lokhttp3/internal/cache/d$b;", "", "Lokhttp3/internal/cache/d$c;", "Lokhttp3/internal/cache/d;", "entry", "<init>", "(Lokhttp3/internal/cache/d;Lokhttp3/internal/cache/d$c;)V", "", "c", "()V", "", "index", "Lokio/c1;", "g", "(I)Lokio/c1;", "Lokio/a1;", "f", "(I)Lokio/a1;", "b", "a", "Lokhttp3/internal/cache/d$c;", "d", "()Lokhttp3/internal/cache/d$c;", "", "[Z", "e", "()[Z", "written", "", "Z", "done", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final c f114886a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @m
        private final boolean[] f114887b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f114888c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d f114889d;

        /* JADX INFO: compiled from: DiskLruCache.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ljava/io/IOException;", "it", "", "d", "(Ljava/io/IOException;)V"}, k = 3, mv = {1, 8, 0})
        static final class a extends Lambda implements Function1<IOException, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f114890b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ b f114891c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d dVar, b bVar) {
                super(1);
                this.f114890b = dVar;
                this.f114891c = bVar;
            }

            public final void d(@l IOException it) {
                Intrinsics.p(it, "it");
                d dVar = this.f114890b;
                b bVar = this.f114891c;
                synchronized (dVar) {
                    bVar.c();
                    Unit unit = Unit.f107790a;
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(IOException iOException) {
                d(iOException);
                return Unit.f107790a;
            }
        }

        public b(@l d dVar, c entry) {
            Intrinsics.p(entry, "entry");
            this.f114889d = dVar;
            this.f114886a = entry;
            this.f114887b = entry.g() ? null : new boolean[dVar.D()];
        }

        public final void a() throws IOException {
            d dVar = this.f114889d;
            synchronized (dVar) {
                try {
                    if (this.f114888c) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (Intrinsics.g(this.f114886a.b(), this)) {
                        dVar.k(this, false);
                    }
                    this.f114888c = true;
                    Unit unit = Unit.f107790a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void b() throws IOException {
            d dVar = this.f114889d;
            synchronized (dVar) {
                try {
                    if (this.f114888c) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (Intrinsics.g(this.f114886a.b(), this)) {
                        dVar.k(this, true);
                    }
                    this.f114888c = true;
                    Unit unit = Unit.f107790a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void c() throws IOException {
            if (Intrinsics.g(this.f114886a.b(), this)) {
                if (this.f114889d.f114878n) {
                    this.f114889d.k(this, false);
                } else {
                    this.f114886a.q(true);
                }
            }
        }

        @l
        public final c d() {
            return this.f114886a;
        }

        @m
        public final boolean[] e() {
            return this.f114887b;
        }

        @l
        public final a1 f(int i10) {
            d dVar = this.f114889d;
            synchronized (dVar) {
                if (this.f114888c) {
                    throw new IllegalStateException("Check failed.");
                }
                if (!Intrinsics.g(this.f114886a.b(), this)) {
                    return m0.c();
                }
                if (!this.f114886a.g()) {
                    boolean[] zArr = this.f114887b;
                    Intrinsics.m(zArr);
                    zArr[i10] = true;
                }
                try {
                    return new okhttp3.internal.cache.e(dVar.z().h(this.f114886a.c().get(i10)), new a(dVar, this));
                } catch (FileNotFoundException unused) {
                    return m0.c();
                }
            }
        }

        @m
        public final c1 g(int i10) {
            d dVar = this.f114889d;
            synchronized (dVar) {
                if (this.f114888c) {
                    throw new IllegalStateException("Check failed.");
                }
                c1 c1VarG = null;
                if (!this.f114886a.g() || !Intrinsics.g(this.f114886a.b(), this) || this.f114886a.i()) {
                    return null;
                }
                try {
                    c1VarG = dVar.z().g(this.f114886a.a().get(i10));
                } catch (FileNotFoundException unused) {
                }
                return c1VarG;
            }
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.kt */
    @Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0016\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0006\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\u00102\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\b\u0018\u00010\u0017R\u00020\u0018H\u0000¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010$\u001a\u00020\u001f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R \u0010*\u001a\b\u0012\u0004\u0012\u00020&0%8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u001b\u0010)R \u0010+\u001a\b\u0012\u0004\u0012\u00020&0%8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010(\u001a\u0004\b'\u0010)R\"\u00102\u001a\u00020,8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00106\u001a\u00020,8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b3\u0010-\u001a\u0004\b4\u0010/\"\u0004\b5\u00101R(\u0010<\u001a\b\u0018\u000107R\u00020\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b.\u00108\u001a\u0004\b \u00109\"\u0004\b:\u0010;R\"\u0010B\u001a\u00020\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b3\u0010?\"\u0004\b@\u0010AR\"\u0010H\u001a\u00020C8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b4\u0010D\u001a\u0004\b=\u0010E\"\u0004\bF\u0010G¨\u0006I"}, d2 = {"Lokhttp3/internal/cache/d$c;", "", "", "key", "<init>", "(Lokhttp3/internal/cache/d;Ljava/lang/String;)V", "", "strings", "", "j", "(Ljava/util/List;)Ljava/lang/Void;", "", "index", "Lokio/c1;", "k", "(I)Lokio/c1;", "", "m", "(Ljava/util/List;)V", "Lokio/m;", "writer", "s", "(Lokio/m;)V", "Lokhttp3/internal/cache/d$d;", "Lokhttp3/internal/cache/d;", "r", "()Lokhttp3/internal/cache/d$d;", "a", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "", "b", "[J", "e", "()[J", "lengths", "", "Ljava/io/File;", "c", "Ljava/util/List;", "()Ljava/util/List;", "cleanFiles", "dirtyFiles", "", "Z", "g", "()Z", "o", "(Z)V", "readable", "f", "i", "q", "zombie", "Lokhttp3/internal/cache/d$b;", "Lokhttp3/internal/cache/d$b;", "()Lokhttp3/internal/cache/d$b;", "l", "(Lokhttp3/internal/cache/d$b;)V", "currentEditor", "h", "I", "()I", "n", "(I)V", "lockingSourceCount", "", "J", "()J", "p", "(J)V", "sequenceNumber", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDiskLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiskLruCache.kt\nokhttp3/internal/cache/DiskLruCache$Entry\n+ 2 Util.kt\nokhttp3/internal/Util\n*L\n1#1,1065:1\n608#2,4:1066\n*S KotlinDebug\n*F\n+ 1 DiskLruCache.kt\nokhttp3/internal/cache/DiskLruCache$Entry\n*L\n1001#1:1066,4\n*E\n"})
    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final String f114892a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @l
        private final long[] f114893b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @l
        private final List<File> f114894c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @l
        private final List<File> f114895d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f114896e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f114897f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @m
        private b f114898g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f114899h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f114900i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ d f114901j;

        /* JADX INFO: compiled from: DiskLruCache.kt */
        @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0016\u0010\b\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"okhttp3/internal/cache/d$c$a", "Lokio/y;", "", "close", "()V", "", "b", "Z", "closed", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class a extends y {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f114902b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ d f114903c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ c f114904d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(c1 c1Var, d dVar, c cVar) {
                super(c1Var);
                this.f114903c = dVar;
                this.f114904d = cVar;
            }

            @Override // okio.y, okio.c1, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                super.close();
                if (this.f114902b) {
                    return;
                }
                this.f114902b = true;
                d dVar = this.f114903c;
                c cVar = this.f114904d;
                synchronized (dVar) {
                    try {
                        cVar.n(cVar.f() - 1);
                        if (cVar.f() == 0 && cVar.i()) {
                            dVar.V(cVar);
                        }
                        Unit unit = Unit.f107790a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public c(@l d dVar, String key) {
            Intrinsics.p(key, "key");
            this.f114901j = dVar;
            this.f114892a = key;
            this.f114893b = new long[dVar.D()];
            this.f114894c = new ArrayList();
            this.f114895d = new ArrayList();
            StringBuilder sb2 = new StringBuilder(key);
            sb2.append(j.f116242a);
            int length = sb2.length();
            int iD = dVar.D();
            for (int i10 = 0; i10 < iD; i10++) {
                sb2.append(i10);
                this.f114894c.add(new File(this.f114901j.y(), sb2.toString()));
                sb2.append(".tmp");
                this.f114895d.add(new File(this.f114901j.y(), sb2.toString()));
                sb2.setLength(length);
            }
        }

        private final Void j(List<String> list) throws IOException {
            throw new IOException("unexpected journal line: " + list);
        }

        private final c1 k(int i10) throws FileNotFoundException {
            c1 c1VarG = this.f114901j.z().g(this.f114894c.get(i10));
            if (this.f114901j.f114878n) {
                return c1VarG;
            }
            this.f114899h++;
            return new a(c1VarG, this.f114901j, this);
        }

        @l
        public final List<File> a() {
            return this.f114894c;
        }

        @m
        public final b b() {
            return this.f114898g;
        }

        @l
        public final List<File> c() {
            return this.f114895d;
        }

        @l
        public final String d() {
            return this.f114892a;
        }

        @l
        public final long[] e() {
            return this.f114893b;
        }

        public final int f() {
            return this.f114899h;
        }

        public final boolean g() {
            return this.f114896e;
        }

        public final long h() {
            return this.f114900i;
        }

        public final boolean i() {
            return this.f114897f;
        }

        public final void l(@m b bVar) {
            this.f114898g = bVar;
        }

        public final void m(@l List<String> strings) throws IOException {
            Intrinsics.p(strings, "strings");
            if (strings.size() != this.f114901j.D()) {
                j(strings);
                throw null;
            }
            try {
                int size = strings.size();
                for (int i10 = 0; i10 < size; i10++) {
                    this.f114893b[i10] = Long.parseLong(strings.get(i10));
                }
            } catch (NumberFormatException unused) {
                j(strings);
                throw null;
            }
        }

        public final void n(int i10) {
            this.f114899h = i10;
        }

        public final void o(boolean z10) {
            this.f114896e = z10;
        }

        public final void p(long j10) {
            this.f114900i = j10;
        }

        public final void q(boolean z10) {
            this.f114897f = z10;
        }

        @m
        public final C1255d r() {
            d dVar = this.f114901j;
            if (gc.f.f98161h && !Thread.holdsLock(dVar)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + dVar);
            }
            if (!this.f114896e) {
                return null;
            }
            if (!this.f114901j.f114878n && (this.f114898g != null || this.f114897f)) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            long[] jArr = (long[]) this.f114893b.clone();
            int i10 = 0;
            try {
                int iD = this.f114901j.D();
                for (int i11 = 0; i11 < iD; i11++) {
                    arrayList.add(k(i11));
                }
                return new C1255d(this.f114901j, this.f114892a, this.f114900i, arrayList, jArr);
            } catch (FileNotFoundException unused) {
                int size = arrayList.size();
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    gc.f.o((c1) obj);
                }
                try {
                    this.f114901j.V(this);
                    return null;
                } catch (IOException unused2) {
                    return null;
                }
            }
        }

        public final void s(@l okio.m writer) throws IOException {
            Intrinsics.p(writer, "writer");
            for (long j10 : this.f114893b) {
                writer.writeByte(32).s1(j10);
            }
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.cache.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DiskLruCache.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B/\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\b\u0018\u00010\u000fR\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001dR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001eR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001f¨\u0006 "}, d2 = {"Lokhttp3/internal/cache/d$d;", "Ljava/io/Closeable;", "", "key", "", "sequenceNumber", "", "Lokio/c1;", "sources", "", "lengths", "<init>", "(Lokhttp3/internal/cache/d;Ljava/lang/String;JLjava/util/List;[J)V", "d", "()Ljava/lang/String;", "Lokhttp3/internal/cache/d$b;", "Lokhttp3/internal/cache/d;", "a", "()Lokhttp3/internal/cache/d$b;", "", "index", "c", "(I)Lokio/c1;", "b", "(I)J", "", "close", "()V", "Ljava/lang/String;", "J", "Ljava/util/List;", "[J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class C1255d implements Closeable, AutoCloseable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final String f114905a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f114906b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @l
        private final List<c1> f114907c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @l
        private final long[] f114908d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d f114909e;

        /* JADX WARN: Multi-variable type inference failed */
        public C1255d(@l d dVar, String key, @l long j10, @l List<? extends c1> sources, long[] lengths) {
            Intrinsics.p(key, "key");
            Intrinsics.p(sources, "sources");
            Intrinsics.p(lengths, "lengths");
            this.f114909e = dVar;
            this.f114905a = key;
            this.f114906b = j10;
            this.f114907c = sources;
            this.f114908d = lengths;
        }

        @m
        public final b a() throws IOException {
            return this.f114909e.r(this.f114905a, this.f114906b);
        }

        public final long b(int i10) {
            return this.f114908d[i10];
        }

        @l
        public final c1 c(int i10) {
            return this.f114907c.get(i10);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            Iterator<c1> it = this.f114907c.iterator();
            while (it.hasNext()) {
                gc.f.o(it.next());
            }
        }

        @l
        public final String d() {
            return this.f114905a;
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"okhttp3/internal/cache/d$e", "Lokhttp3/internal/concurrent/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class e extends okhttp3.internal.concurrent.a {
        e(String str) {
            super(str, false, 2, null);
        }

        @Override // okhttp3.internal.concurrent.a
        public long f() {
            d dVar = d.this;
            synchronized (dVar) {
                if (!dVar.f114879o || dVar.x()) {
                    return -1L;
                }
                try {
                    dVar.c0();
                } catch (IOException unused) {
                    dVar.f114881q = true;
                }
                try {
                    if (dVar.K()) {
                        dVar.R();
                        dVar.f114876l = 0;
                    }
                } catch (IOException unused2) {
                    dVar.f114882r = true;
                    dVar.f114874j = m0.d(m0.c());
                }
                return -1L;
            }
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ljava/io/IOException;", "it", "", "d", "(Ljava/io/IOException;)V"}, k = 3, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nDiskLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiskLruCache.kt\nokhttp3/internal/cache/DiskLruCache$newJournalWriter$faultHidingSink$1\n+ 2 Util.kt\nokhttp3/internal/Util\n*L\n1#1,1065:1\n608#2,4:1066\n*S KotlinDebug\n*F\n+ 1 DiskLruCache.kt\nokhttp3/internal/cache/DiskLruCache$newJournalWriter$faultHidingSink$1\n*L\n304#1:1066,4\n*E\n"})
    static final class f extends Lambda implements Function1<IOException, Unit> {
        f() {
            super(1);
        }

        public final void d(@l IOException it) {
            Intrinsics.p(it, "it");
            d dVar = d.this;
            if (!gc.f.f98161h || Thread.holdsLock(dVar)) {
                d.this.f114877m = true;
                return;
            }
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(IOException iOException) {
            d(iOException);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00030\u0001J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\u0007\u001a\u00060\u0002R\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR*\u0010\u000f\u001a\u0018\u0012\u0014\u0012\u0012 \r*\b\u0018\u00010\fR\u00020\u00030\fR\u00020\u00030\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000eR\u001c\u0010\u0012\u001a\b\u0018\u00010\u0002R\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0014\u001a\b\u0018\u00010\u0002R\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011¨\u0006\u0015"}, d2 = {"okhttp3/internal/cache/d$g", "", "Lokhttp3/internal/cache/d$d;", "Lokhttp3/internal/cache/d;", "", "hasNext", "()Z", "a", "()Lokhttp3/internal/cache/d$d;", "", "remove", "()V", "Lokhttp3/internal/cache/d$c;", "kotlin.jvm.PlatformType", "Ljava/util/Iterator;", "delegate", "b", "Lokhttp3/internal/cache/d$d;", "nextSnapshot", "c", "removeSnapshot", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDiskLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiskLruCache.kt\nokhttp3/internal/cache/DiskLruCache$snapshots$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1065:1\n1#2:1066\n*E\n"})
    public static final class g implements Iterator<C1255d>, KMutableIterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final Iterator<c> f114912a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @m
        private C1255d f114913b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @m
        private C1255d f114914c;

        g() {
            Iterator<c> it = new ArrayList(d.this.A().values()).iterator();
            Intrinsics.o(it, "ArrayList(lruEntries.values).iterator()");
            this.f114912a = it;
        }

        @Override // java.util.Iterator
        @l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1255d next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            C1255d c1255d = this.f114913b;
            this.f114914c = c1255d;
            this.f114913b = null;
            Intrinsics.m(c1255d);
            return c1255d;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            C1255d c1255dR;
            if (this.f114913b != null) {
                return true;
            }
            d dVar = d.this;
            synchronized (dVar) {
                if (dVar.x()) {
                    return false;
                }
                while (this.f114912a.hasNext()) {
                    c next = this.f114912a.next();
                    if (next != null && (c1255dR = next.r()) != null) {
                        this.f114913b = c1255dR;
                        return true;
                    }
                }
                Unit unit = Unit.f107790a;
                return false;
            }
        }

        @Override // java.util.Iterator
        public void remove() {
            C1255d c1255d = this.f114914c;
            if (c1255d == null) {
                throw new IllegalStateException("remove() before next()");
            }
            try {
                d.this.T(c1255d.d());
            } catch (IOException unused) {
            } finally {
                this.f114914c = null;
            }
        }
    }

    public d(@l okhttp3.internal.io.a fileSystem, @l File directory, int i10, int i11, long j10, @l okhttp3.internal.concurrent.d taskRunner) {
        Intrinsics.p(fileSystem, "fileSystem");
        Intrinsics.p(directory, "directory");
        Intrinsics.p(taskRunner, "taskRunner");
        this.f114865a = fileSystem;
        this.f114866b = directory;
        this.f114867c = i10;
        this.f114868d = i11;
        this.f114869e = j10;
        this.f114875k = new LinkedHashMap<>(0, 0.75f, true);
        this.f114884t = taskRunner.j();
        this.f114885u = new e(android.support.v4.media.c.a(new StringBuilder(), gc.f.f98162i, " Cache"));
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i11 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        this.f114870f = new File(directory, f114861w);
        this.f114871g = new File(directory, f114862x);
        this.f114872h = new File(directory, f114863y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean K() {
        int i10 = this.f114876l;
        return i10 >= 2000 && i10 >= this.f114875k.size();
    }

    private final okio.m L() throws FileNotFoundException {
        return m0.d(new okhttp3.internal.cache.e(this.f114865a.e(this.f114870f), new f()));
    }

    private final void N() throws IOException {
        this.f114865a.c(this.f114871g);
        Iterator<c> it = this.f114875k.values().iterator();
        while (it.hasNext()) {
            c next = it.next();
            Intrinsics.o(next, "i.next()");
            c cVar = next;
            int i10 = 0;
            if (cVar.b() == null) {
                int i11 = this.f114868d;
                while (i10 < i11) {
                    this.f114873i += cVar.e()[i10];
                    i10++;
                }
            } else {
                cVar.l(null);
                int i12 = this.f114868d;
                while (i10 < i12) {
                    this.f114865a.c(cVar.a().get(i10));
                    this.f114865a.c(cVar.c().get(i10));
                    i10++;
                }
                it.remove();
            }
        }
    }

    private final void P() throws IOException {
        n nVarE = m0.e(this.f114865a.g(this.f114870f));
        try {
            String strA3 = ((w0) nVarE).a3(Long.MAX_VALUE);
            String strA32 = ((w0) nVarE).a3(Long.MAX_VALUE);
            String strA33 = ((w0) nVarE).a3(Long.MAX_VALUE);
            String strA34 = ((w0) nVarE).a3(Long.MAX_VALUE);
            String strA35 = ((w0) nVarE).a3(Long.MAX_VALUE);
            if (!Intrinsics.g(f114864z, strA3) || !Intrinsics.g(A, strA32) || !Intrinsics.g(String.valueOf(this.f114867c), strA33) || !Intrinsics.g(String.valueOf(this.f114868d), strA34) || strA35.length() > 0) {
                throw new IOException("unexpected journal header: [" + strA3 + ", " + strA32 + ", " + strA34 + ", " + strA35 + ']');
            }
            int i10 = 0;
            while (true) {
                try {
                    Q(((w0) nVarE).a3(Long.MAX_VALUE));
                    i10++;
                } catch (EOFException unused) {
                    this.f114876l = i10 - this.f114875k.size();
                    w0 w0Var = (w0) nVarE;
                    if (w0Var.c4()) {
                        this.f114874j = L();
                    } else {
                        R();
                    }
                    Unit unit = Unit.f107790a;
                    w0Var.close();
                    return;
                }
            }
        } finally {
        }
    }

    private final void Q(String str) throws IOException {
        String strSubstring;
        int iI3 = StringsKt.I3(str, ' ', 0, false, 6, null);
        if (iI3 == -1) {
            throw new IOException(q2.a("unexpected journal line: ", str));
        }
        int i10 = iI3 + 1;
        int iI32 = StringsKt.I3(str, ' ', i10, false, 4, null);
        if (iI32 == -1) {
            strSubstring = str.substring(i10);
            Intrinsics.o(strSubstring, "this as java.lang.String).substring(startIndex)");
            String str2 = F;
            if (iI3 == str2.length() && StringsKt.J2(str, str2, false, 2, null)) {
                this.f114875k.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i10, iI32);
            Intrinsics.o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        c cVar = this.f114875k.get(strSubstring);
        if (cVar == null) {
            cVar = new c(this, strSubstring);
            this.f114875k.put(strSubstring, cVar);
        }
        if (iI32 != -1) {
            String str3 = D;
            if (iI3 == str3.length() && StringsKt.J2(str, str3, false, 2, null)) {
                String strSubstring2 = str.substring(iI32 + 1);
                Intrinsics.o(strSubstring2, "this as java.lang.String).substring(startIndex)");
                List<String> listN5 = StringsKt.n5(strSubstring2, new char[]{' '}, false, 0, 6, null);
                cVar.o(true);
                cVar.l(null);
                cVar.m(listN5);
                return;
            }
        }
        if (iI32 == -1) {
            String str4 = E;
            if (iI3 == str4.length() && StringsKt.J2(str, str4, false, 2, null)) {
                cVar.l(new b(this, cVar));
                return;
            }
        }
        if (iI32 == -1) {
            String str5 = G;
            if (iI3 == str5.length() && StringsKt.J2(str, str5, false, 2, null)) {
                return;
            }
        }
        throw new IOException(q2.a("unexpected journal line: ", str));
    }

    private final boolean W() throws IOException {
        for (c cVar : this.f114875k.values()) {
            if (!cVar.i()) {
                V(cVar);
                return true;
            }
        }
        return false;
    }

    private final void d0(String str) {
        if (!C.m(str)) {
            throw new IllegalArgumentException(a0.c.a("keys must match regex [a-z0-9_-]{1,120}: \"", str, '\"').toString());
        }
    }

    private final synchronized void i() {
        if (this.f114880p) {
            throw new IllegalStateException("cache is closed");
        }
    }

    public static /* synthetic */ b t(d dVar, String str, long j10, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            j10 = B;
        }
        return dVar.r(str, j10);
    }

    @l
    public final LinkedHashMap<String, c> A() {
        return this.f114875k;
    }

    public final synchronized long C() {
        return this.f114869e;
    }

    public final int D() {
        return this.f114868d;
    }

    public final synchronized void H() throws IOException {
        try {
            if (gc.f.f98161h && !Thread.holdsLock(this)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
            }
            if (this.f114879o) {
                return;
            }
            if (this.f114865a.d(this.f114872h)) {
                if (this.f114865a.d(this.f114870f)) {
                    this.f114865a.c(this.f114872h);
                } else {
                    this.f114865a.b(this.f114872h, this.f114870f);
                }
            }
            this.f114878n = gc.f.M(this.f114865a, this.f114872h);
            if (this.f114865a.d(this.f114870f)) {
                try {
                    P();
                    N();
                    this.f114879o = true;
                    return;
                } catch (IOException e10) {
                    okhttp3.internal.platform.j.f115432a.getClass();
                    okhttp3.internal.platform.j.f115433b.m("DiskLruCache " + this.f114866b + " is corrupt: " + e10.getMessage() + ", removing", 5, e10);
                    try {
                        o();
                        this.f114880p = false;
                        R();
                        this.f114879o = true;
                    } catch (Throwable th) {
                        this.f114880p = false;
                        throw th;
                    }
                }
            }
            R();
            this.f114879o = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void R() throws IOException {
        try {
            okio.m mVar = this.f114874j;
            if (mVar != null) {
                mVar.close();
            }
            okio.m mVarD = m0.d(this.f114865a.h(this.f114871g));
            try {
                v0 v0Var = (v0) mVarD;
                v0Var.i3(f114864z).writeByte(10);
                v0Var.i3(A).writeByte(10);
                v0Var.s1(this.f114867c);
                v0Var.writeByte(10);
                v0Var.s1(this.f114868d);
                v0Var.writeByte(10);
                v0Var.writeByte(10);
                for (c cVar : this.f114875k.values()) {
                    if (cVar.b() != null) {
                        v0Var.i3(E).writeByte(32);
                        v0Var.i3(cVar.d());
                        v0Var.writeByte(10);
                    } else {
                        v0Var.i3(D).writeByte(32);
                        v0Var.i3(cVar.d());
                        cVar.s(mVarD);
                        v0Var.writeByte(10);
                    }
                }
                Unit unit = Unit.f107790a;
                v0Var.close();
                if (this.f114865a.d(this.f114870f)) {
                    this.f114865a.b(this.f114870f, this.f114872h);
                }
                this.f114865a.b(this.f114871g, this.f114870f);
                this.f114865a.c(this.f114872h);
                this.f114874j = L();
                this.f114877m = false;
                this.f114882r = false;
            } finally {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean T(@l String key) throws IOException {
        Intrinsics.p(key, "key");
        H();
        i();
        d0(key);
        c cVar = this.f114875k.get(key);
        if (cVar == null) {
            return false;
        }
        V(cVar);
        if (this.f114873i <= this.f114869e) {
            this.f114881q = false;
        }
        return true;
    }

    public final boolean V(@l c entry) throws IOException {
        okio.m mVar;
        Intrinsics.p(entry, "entry");
        if (!this.f114878n) {
            if (entry.f() > 0 && (mVar = this.f114874j) != null) {
                mVar.i3(E);
                mVar.writeByte(32);
                mVar.i3(entry.d());
                mVar.writeByte(10);
                mVar.flush();
            }
            if (entry.f() > 0 || entry.b() != null) {
                entry.q(true);
                return true;
            }
        }
        b bVarB = entry.b();
        if (bVarB != null) {
            bVarB.c();
        }
        int i10 = this.f114868d;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f114865a.c(entry.a().get(i11));
            this.f114873i -= entry.e()[i11];
            entry.e()[i11] = 0;
        }
        this.f114876l++;
        okio.m mVar2 = this.f114874j;
        if (mVar2 != null) {
            mVar2.i3(F);
            mVar2.writeByte(32);
            mVar2.i3(entry.d());
            mVar2.writeByte(10);
        }
        this.f114875k.remove(entry.d());
        if (K()) {
            okhttp3.internal.concurrent.c.p(this.f114884t, this.f114885u, 0L, 2, null);
        }
        return true;
    }

    public final void Z(boolean z10) {
        this.f114880p = z10;
    }

    public final synchronized void a0(long j10) {
        this.f114869e = j10;
        if (this.f114879o) {
            okhttp3.internal.concurrent.c.p(this.f114884t, this.f114885u, 0L, 2, null);
        }
    }

    @l
    public final synchronized Iterator<C1255d> b0() throws IOException {
        H();
        return new g();
    }

    public final void c0() throws IOException {
        while (this.f114873i > this.f114869e) {
            if (!W()) {
                return;
            }
        }
        this.f114881q = false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        b bVarB;
        try {
            if (this.f114879o && !this.f114880p) {
                Collection<c> collectionValues = this.f114875k.values();
                Intrinsics.o(collectionValues, "lruEntries.values");
                for (c cVar : (c[]) collectionValues.toArray(new c[0])) {
                    if (cVar.b() != null && (bVarB = cVar.b()) != null) {
                        bVarB.c();
                    }
                }
                c0();
                okio.m mVar = this.f114874j;
                Intrinsics.m(mVar);
                mVar.close();
                this.f114874j = null;
                this.f114880p = true;
                return;
            }
            this.f114880p = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Flushable
    public synchronized void flush() throws IOException {
        if (this.f114879o) {
            i();
            c0();
            okio.m mVar = this.f114874j;
            Intrinsics.m(mVar);
            mVar.flush();
        }
    }

    public final synchronized boolean isClosed() {
        return this.f114880p;
    }

    public final synchronized void k(@l b editor, boolean z10) throws IOException {
        Intrinsics.p(editor, "editor");
        c cVarD = editor.d();
        if (!Intrinsics.g(cVarD.b(), editor)) {
            throw new IllegalStateException("Check failed.");
        }
        if (z10 && !cVarD.g()) {
            int i10 = this.f114868d;
            for (int i11 = 0; i11 < i10; i11++) {
                boolean[] zArrE = editor.e();
                Intrinsics.m(zArrE);
                if (!zArrE[i11]) {
                    editor.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i11);
                }
                if (!this.f114865a.d(cVarD.c().get(i11))) {
                    editor.a();
                    return;
                }
            }
        }
        int i12 = this.f114868d;
        for (int i13 = 0; i13 < i12; i13++) {
            File file = cVarD.c().get(i13);
            if (!z10 || cVarD.i()) {
                this.f114865a.c(file);
            } else if (this.f114865a.d(file)) {
                File file2 = cVarD.a().get(i13);
                this.f114865a.b(file, file2);
                long j10 = cVarD.e()[i13];
                long jF = this.f114865a.f(file2);
                cVarD.e()[i13] = jF;
                this.f114873i = (this.f114873i - j10) + jF;
            }
        }
        cVarD.l(null);
        if (cVarD.i()) {
            V(cVarD);
            return;
        }
        this.f114876l++;
        okio.m mVar = this.f114874j;
        Intrinsics.m(mVar);
        if (cVarD.g() || z10) {
            cVarD.o(true);
            mVar.i3(D).writeByte(32);
            mVar.i3(cVarD.d());
            cVarD.s(mVar);
            mVar.writeByte(10);
            if (z10) {
                long j11 = this.f114883s;
                this.f114883s = 1 + j11;
                cVarD.p(j11);
            }
        } else {
            this.f114875k.remove(cVarD.d());
            mVar.i3(F).writeByte(32);
            mVar.i3(cVarD.d());
            mVar.writeByte(10);
        }
        mVar.flush();
        if (this.f114873i > this.f114869e || K()) {
            okhttp3.internal.concurrent.c.p(this.f114884t, this.f114885u, 0L, 2, null);
        }
    }

    public final void o() throws IOException {
        close();
        this.f114865a.a(this.f114866b);
    }

    @m
    @JvmOverloads
    public final b p(@l String key) throws IOException {
        Intrinsics.p(key, "key");
        return t(this, key, 0L, 2, null);
    }

    @m
    @JvmOverloads
    public final synchronized b r(@l String key, long j10) throws IOException {
        Intrinsics.p(key, "key");
        H();
        i();
        d0(key);
        c cVar = this.f114875k.get(key);
        if (j10 != B && (cVar == null || cVar.h() != j10)) {
            return null;
        }
        if ((cVar != null ? cVar.b() : null) != null) {
            return null;
        }
        if (cVar != null && cVar.f() != 0) {
            return null;
        }
        if (!this.f114881q && !this.f114882r) {
            okio.m mVar = this.f114874j;
            Intrinsics.m(mVar);
            mVar.i3(E).writeByte(32).i3(key).writeByte(10);
            mVar.flush();
            if (this.f114877m) {
                return null;
            }
            if (cVar == null) {
                cVar = new c(this, key);
                this.f114875k.put(key, cVar);
            }
            b bVar = new b(this, cVar);
            cVar.l(bVar);
            return bVar;
        }
        okhttp3.internal.concurrent.c.p(this.f114884t, this.f114885u, 0L, 2, null);
        return null;
    }

    public final synchronized long size() throws IOException {
        H();
        return this.f114873i;
    }

    public final synchronized void u() throws IOException {
        try {
            H();
            Collection<c> collectionValues = this.f114875k.values();
            Intrinsics.o(collectionValues, "lruEntries.values");
            for (c entry : (c[]) collectionValues.toArray(new c[0])) {
                Intrinsics.o(entry, "entry");
                V(entry);
            }
            this.f114881q = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @m
    public final synchronized C1255d v(@l String key) throws IOException {
        Intrinsics.p(key, "key");
        H();
        i();
        d0(key);
        c cVar = this.f114875k.get(key);
        if (cVar == null) {
            return null;
        }
        C1255d c1255dR = cVar.r();
        if (c1255dR == null) {
            return null;
        }
        this.f114876l++;
        okio.m mVar = this.f114874j;
        Intrinsics.m(mVar);
        mVar.i3(G).writeByte(32).i3(key).writeByte(10);
        if (K()) {
            okhttp3.internal.concurrent.c.p(this.f114884t, this.f114885u, 0L, 2, null);
        }
        return c1255dR;
    }

    public final boolean x() {
        return this.f114880p;
    }

    @l
    public final File y() {
        return this.f114866b;
    }

    @l
    public final okhttp3.internal.io.a z() {
        return this.f114865a;
    }
}