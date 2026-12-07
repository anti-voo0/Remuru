.class public final Lcoil3/disk/d;
.super Ljava/lang/Object;
.source "DiskLruCache.kt"

# interfaces
.implements Ljava/lang/AutoCloseable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcoil3/disk/d$a;,
        Lcoil3/disk/d$b;,
        Lcoil3/disk/d$c;,
        Lcoil3/disk/d$d;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDiskLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiskLruCache.kt\ncoil3/disk/DiskLruCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Okio.kt\nokio/Okio__OkioKt\n+ 4 FileSystem.kt\nokio/FileSystem\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 6 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,860:1\n1#2:861\n66#3:862\n52#3,4:864\n60#3,10:869\n56#3,3:879\n71#3,3:882\n52#3,4:895\n60#3,10:900\n56#3,18:910\n67#4:863\n68#4:868\n80#4:892\n165#4:893\n81#4:894\n82#4:899\n381#5,7:885\n37#6,2:928\n37#6,2:930\n*S KotlinDebug\n*F\n+ 1 DiskLruCache.kt\ncoil3/disk/DiskLruCache\n*L\n207#1:862\n207#1:864,4\n207#1:869,10\n207#1:879,3\n207#1:882,3\n319#1:895,4\n319#1:900,10\n319#1:910,18\n207#1:863\n207#1:868\n319#1:892\n319#1:893\n319#1:894\n319#1:899\n270#1:885,7\n578#1:928,2\n632#1:930,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0085\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0018\n\u0002\u0010%\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0013\n\u0002\u0008\u0005*\u0001f\u0008\u0000\u0018\u0000 i2\u00060\u0001j\u0002`\u0002:\u0004B>@<B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u0012J\u000f\u0010\u001b\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u0012J#\u0010 \u001a\u00020\u00102\n\u0010\u001d\u001a\u00060\u001cR\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001eH\u0002\u00a2\u0006\u0004\u0008 \u0010!J\u000f\u0010\"\u001a\u00020\u001eH\u0002\u00a2\u0006\u0004\u0008\"\u0010#J\u001b\u0010&\u001a\u00020\u001e2\n\u0010%\u001a\u00060$R\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008&\u0010\'J\u000f\u0010(\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008(\u0010\u0012J\u000f\u0010)\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008)\u0010\u0012J\u000f\u0010*\u001a\u00020\u001eH\u0002\u00a2\u0006\u0004\u0008*\u0010#J\u000f\u0010+\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008+\u0010\u0012J\u000f\u0010,\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008,\u0010\u0012J\u0017\u0010.\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008.\u0010\u0019J\r\u0010/\u001a\u00020\u0010\u00a2\u0006\u0004\u0008/\u0010\u0012J\u001e\u00101\u001a\u0008\u0018\u000100R\u00020\u00002\u0006\u0010-\u001a\u00020\u0016H\u0086\u0002\u00a2\u0006\u0004\u00081\u00102J\u001b\u00103\u001a\u0008\u0018\u00010\u001cR\u00020\u00002\u0006\u0010-\u001a\u00020\u0016\u00a2\u0006\u0004\u00083\u00104J\r\u00105\u001a\u00020\t\u00a2\u0006\u0004\u00085\u00106J\u0015\u00107\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020\u0016\u00a2\u0006\u0004\u00087\u00108J\u000f\u00109\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u00089\u0010\u0012J\r\u0010:\u001a\u00020\u0010\u00a2\u0006\u0004\u0008:\u0010\u0012J\r\u0010;\u001a\u00020\u0010\u00a2\u0006\u0004\u0008;\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008<\u0010=R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008>\u0010?R\u0014\u0010\u000c\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008@\u0010AR\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008B\u0010AR\u0014\u0010D\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008C\u0010=R\u0014\u0010F\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008E\u0010=R\u0014\u0010H\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008G\u0010=R$\u0010L\u001a\u0012\u0012\u0004\u0012\u00020\u0016\u0012\u0008\u0012\u00060$R\u00020\u00000I8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008J\u0010KR\u0014\u0010P\u001a\u00020M8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008N\u0010OR\u0018\u0010U\u001a\u00060Qj\u0002`R8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008S\u0010TR\u0016\u00105\u001a\u00020\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008V\u0010?R\u0016\u0010X\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008W\u0010AR\u0018\u0010[\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008Y\u0010ZR\u0016\u0010]\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\\\u0010)R\u0016\u0010_\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008^\u0010)R\u0016\u0010a\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008`\u0010)R\u0016\u0010c\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008b\u0010)R\u0016\u0010e\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008d\u0010)R\u0014\u0010\u0004\u001a\u00020f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008g\u0010h\u00a8\u0006j"
    }
    d2 = {
        "Lcoil3/disk/d;",
        "Ljava/lang/AutoCloseable;",
        "Lkotlin/AutoCloseable;",
        "Lokio/v;",
        "fileSystem",
        "Lokio/s0;",
        "directory",
        "Lkotlinx/coroutines/m0;",
        "cleanupDispatcher",
        "",
        "maxSize",
        "",
        "appVersion",
        "valueCount",
        "<init>",
        "(Lokio/v;Lokio/s0;Lkotlinx/coroutines/m0;JII)V",
        "",
        "Q",
        "()V",
        "Lokio/m;",
        "L",
        "()Lokio/m;",
        "",
        "line",
        "R",
        "(Ljava/lang/String;)V",
        "P",
        "b0",
        "Lcoil3/disk/d$b;",
        "editor",
        "",
        "success",
        "x",
        "(Lcoil3/disk/d$b;Z)V",
        "H",
        "()Z",
        "Lcoil3/disk/d$c;",
        "entry",
        "V",
        "(Lcoil3/disk/d$c;)Z",
        "v",
        "Z",
        "W",
        "y",
        "K",
        "key",
        "a0",
        "D",
        "Lcoil3/disk/d$d;",
        "C",
        "(Ljava/lang/String;)Lcoil3/disk/d$d;",
        "z",
        "(Ljava/lang/String;)Lcoil3/disk/d$b;",
        "size",
        "()J",
        "T",
        "(Ljava/lang/String;)Z",
        "close",
        "flush",
        "A",
        "a",
        "Lokio/s0;",
        "b",
        "J",
        "c",
        "I",
        "d",
        "e",
        "journalFile",
        "f",
        "journalFileTmp",
        "g",
        "journalFileBackup",
        "",
        "h",
        "Ljava/util/Map;",
        "lruEntries",
        "Lkotlinx/coroutines/r0;",
        "i",
        "Lkotlinx/coroutines/r0;",
        "cleanupScope",
        "",
        "Lkotlinx/atomicfu/locks/SynchronizedObject;",
        "j",
        "Ljava/lang/Object;",
        "lock",
        "k",
        "l",
        "operationsSinceRewrite",
        "m",
        "Lokio/m;",
        "journalWriter",
        "n",
        "hasJournalErrors",
        "o",
        "initialized",
        "p",
        "closed",
        "q",
        "mostRecentTrimFailed",
        "r",
        "mostRecentRebuildFailed",
        "coil3/disk/d$e",
        "s",
        "Lcoil3/disk/d$e;",
        "t",
        "coil-core_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nDiskLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiskLruCache.kt\ncoil3/disk/DiskLruCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Okio.kt\nokio/Okio__OkioKt\n+ 4 FileSystem.kt\nokio/FileSystem\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 6 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,860:1\n1#2:861\n66#3:862\n52#3,4:864\n60#3,10:869\n56#3,3:879\n71#3,3:882\n52#3,4:895\n60#3,10:900\n56#3,18:910\n67#4:863\n68#4:868\n80#4:892\n165#4:893\n81#4:894\n82#4:899\n381#5,7:885\n37#6,2:928\n37#6,2:930\n*S KotlinDebug\n*F\n+ 1 DiskLruCache.kt\ncoil3/disk/DiskLruCache\n*L\n207#1:862\n207#1:864,4\n207#1:869,10\n207#1:879,3\n207#1:882,3\n319#1:895,4\n319#1:900,10\n319#1:910,18\n207#1:863\n207#1:868\n319#1:892\n319#1:893\n319#1:894\n319#1:899\n270#1:885,7\n578#1:928,2\n632#1:930,2\n*E\n"
    }
.end annotation


# static fields
.field private static final A:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final B:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final C:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final D:Lkotlin/text/Regex;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final t:Lcoil3/disk/d$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final u:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final v:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final w:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final x:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final y:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final z:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Lokio/s0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:J

.field private final c:I

.field private final d:I

.field private final e:Lokio/s0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Lokio/s0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Lokio/s0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcoil3/disk/d$c;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final i:Lkotlinx/coroutines/r0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final j:Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private k:J

.field private l:I

.field private m:Lokio/m;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private n:Z

.field private o:Z

.field private p:Z

.field private q:Z

.field private r:Z

.field private final s:Lcoil3/disk/d$e;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const-string v0, "DIRTY"

    sput-object v0, Lcoil3/disk/d;->A:Ljava/lang/String;

    const-string v0, "REMOVE"

    sput-object v0, Lcoil3/disk/d;->B:Ljava/lang/String;

    const-string v0, "READ"

    sput-object v0, Lcoil3/disk/d;->C:Ljava/lang/String;

    const-string v0, "journal"

    sput-object v0, Lcoil3/disk/d;->u:Ljava/lang/String;

    const-string v0, "journal.tmp"

    sput-object v0, Lcoil3/disk/d;->v:Ljava/lang/String;

    const-string v0, "journal.bkp"

    sput-object v0, Lcoil3/disk/d;->w:Ljava/lang/String;

    const-string v0, "libcore.io.DiskLruCache"

    sput-object v0, Lcoil3/disk/d;->x:Ljava/lang/String;

    const-string v0, "1"

    sput-object v0, Lcoil3/disk/d;->y:Ljava/lang/String;

    const-string v0, "CLEAN"

    sput-object v0, Lcoil3/disk/d;->z:Ljava/lang/String;

    .line 1
    new-instance v0, Lcoil3/disk/d$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lcoil3/disk/d;->t:Lcoil3/disk/d$a;

    .line 8
    new-instance v0, Lkotlin/text/Regex;

    .line 10
    const-string v1, "[a-z0-9_-]{1,120}"

    .line 12
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 15
    sput-object v0, Lcoil3/disk/d;->D:Lkotlin/text/Regex;

    .line 17
    return-void
.end method

.method public constructor <init>(Lokio/v;Lokio/s0;Lkotlinx/coroutines/m0;JII)V
    .locals 2
    .param p1    # Lokio/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lokio/s0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlinx/coroutines/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p2, p0, Lcoil3/disk/d;->a:Lokio/s0;

    .line 6
    iput-wide p4, p0, Lcoil3/disk/d;->b:J

    .line 8
    iput p6, p0, Lcoil3/disk/d;->c:I

    .line 10
    iput p7, p0, Lcoil3/disk/d;->d:I

    .line 12
    const-wide/16 v0, 0x0

    .line 14
    cmp-long p4, p4, v0

    .line 16
    if-lez p4, :cond_1

    .line 18
    if-lez p7, :cond_0

    .line 20
    const-string p4, "journal"

    .line 22
    invoke-virtual {p2, p4}, Lokio/s0;->s(Ljava/lang/String;)Lokio/s0;

    .line 25
    move-result-object p4

    .line 26
    iput-object p4, p0, Lcoil3/disk/d;->e:Lokio/s0;

    .line 28
    const-string p4, "journal.tmp"

    .line 30
    invoke-virtual {p2, p4}, Lokio/s0;->s(Ljava/lang/String;)Lokio/s0;

    .line 33
    move-result-object p4

    .line 34
    iput-object p4, p0, Lcoil3/disk/d;->f:Lokio/s0;

    .line 36
    const-string p4, "journal.bkp"

    .line 38
    invoke-virtual {p2, p4}, Lokio/s0;->s(Ljava/lang/String;)Lokio/s0;

    .line 41
    move-result-object p2

    .line 42
    iput-object p2, p0, Lcoil3/disk/d;->g:Lokio/s0;

    .line 44
    const/4 p2, 0x0

    .line 45
    const/4 p4, 0x3

    .line 46
    const/4 p5, 0x0

    .line 47
    const/4 p6, 0x0

    .line 48
    invoke-static {p5, p2, p4, p6}, Lcoil3/util/e;->b(IFILjava/lang/Object;)Ljava/util/Map;

    .line 51
    move-result-object p2

    .line 52
    iput-object p2, p0, Lcoil3/disk/d;->h:Ljava/util/Map;

    .line 54
    const/4 p2, 0x1

    .line 55
    invoke-static {p6, p2, p6}, Lkotlinx/coroutines/m3;->c(Lkotlinx/coroutines/m2;ILjava/lang/Object;)Lkotlinx/coroutines/a0;

    .line 58
    move-result-object p4

    .line 59
    const/4 p5, 0x2

    .line 60
    invoke-static {p3, p2, p6, p5, p6}, Lkotlinx/coroutines/m0;->N0(Lkotlinx/coroutines/m0;ILjava/lang/String;ILjava/lang/Object;)Lkotlinx/coroutines/m0;

    .line 63
    move-result-object p2

    .line 64
    check-cast p4, Lkotlinx/coroutines/s2;

    .line 66
    invoke-static {p4, p2}, Lkotlin/coroutines/CoroutineContext$Element$DefaultImpls;->d(Lkotlin/coroutines/CoroutineContext$Element;Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    .line 69
    move-result-object p2

    .line 70
    invoke-static {p2}, Lkotlinx/coroutines/s0;->a(Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/r0;

    .line 73
    move-result-object p2

    .line 74
    iput-object p2, p0, Lcoil3/disk/d;->i:Lkotlinx/coroutines/r0;

    .line 76
    new-instance p2, Ljava/lang/Object;

    .line 78
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 81
    iput-object p2, p0, Lcoil3/disk/d;->j:Ljava/lang/Object;

    .line 83
    new-instance p2, Lcoil3/disk/d$e;

    .line 85
    invoke-direct {p2, p1}, Lokio/w;-><init>(Lokio/v;)V

    .line 88
    iput-object p2, p0, Lcoil3/disk/d;->s:Lcoil3/disk/d$e;

    .line 90
    return-void

    .line 91
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 93
    const-string p2, "valueCount <= 0"

    .line 95
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 98
    throw p1

    .line 99
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 101
    const-string p2, "maxSize <= 0"

    .line 103
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 106
    throw p1
.end method

.method private final H()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcoil3/disk/d;->l:I

    .line 3
    const/16 v1, 0x7d0

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method private final K()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lcoil3/disk/d;->i:Lkotlinx/coroutines/r0;

    .line 3
    new-instance v3, Lcoil3/disk/d$f;

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {v3, p0, v1}, Lcoil3/disk/d$f;-><init>(Lcoil3/disk/d;Lkotlin/coroutines/Continuation;)V

    .line 9
    const/4 v4, 0x3

    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 15
    return-void
.end method

.method private final L()Lokio/m;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcoil3/disk/d;->s:Lcoil3/disk/d$e;

    .line 3
    iget-object v1, p0, Lcoil3/disk/d;->e:Lokio/s0;

    .line 5
    invoke-virtual {v0, v1}, Lokio/v;->d(Lokio/s0;)Lokio/a1;

    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lcoil3/disk/e;

    .line 11
    new-instance v2, Lcoil3/disk/c;

    .line 13
    invoke-direct {v2, p0}, Lcoil3/disk/c;-><init>(Lcoil3/disk/d;)V

    .line 16
    invoke-direct {v1, v0, v2}, Lcoil3/disk/e;-><init>(Lokio/a1;Lkotlin/jvm/functions/Function1;)V

    .line 19
    invoke-static {v1}, Lokio/m0;->d(Lokio/a1;)Lokio/m;

    .line 22
    move-result-object v0

    .line 23
    return-object v0
.end method

.method private static final N(Lcoil3/disk/d;Ljava/io/IOException;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lcoil3/disk/d;->n:Z

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private final P()V
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Lcoil3/disk/d;->h:Ljava/util/Map;

    .line 3
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 10
    move-result-object v0

    .line 11
    const-wide/16 v1, 0x0

    .line 13
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    move-result v3

    .line 17
    if-eqz v3, :cond_3

    .line 19
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    move-result-object v3

    .line 23
    check-cast v3, Lcoil3/disk/d$c;

    .line 25
    invoke-virtual {v3}, Lcoil3/disk/d$c;->b()Lcoil3/disk/d$b;

    .line 28
    move-result-object v4

    .line 29
    const/4 v5, 0x0

    .line 30
    if-nez v4, :cond_1

    .line 32
    iget v4, p0, Lcoil3/disk/d;->d:I

    .line 34
    :goto_1
    if-ge v5, v4, :cond_0

    .line 36
    invoke-virtual {v3}, Lcoil3/disk/d$c;->e()[J

    .line 39
    move-result-object v6

    .line 40
    aget-wide v7, v6, v5

    .line 42
    add-long/2addr v1, v7

    .line 43
    add-int/lit8 v5, v5, 0x1

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    const/4 v4, 0x0

    .line 47
    invoke-virtual {v3, v4}, Lcoil3/disk/d$c;->i(Lcoil3/disk/d$b;)V

    .line 50
    iget v4, p0, Lcoil3/disk/d;->d:I

    .line 52
    :goto_2
    if-ge v5, v4, :cond_2

    .line 54
    iget-object v6, p0, Lcoil3/disk/d;->s:Lcoil3/disk/d$e;

    .line 56
    invoke-virtual {v3}, Lcoil3/disk/d$c;->a()Ljava/util/ArrayList;

    .line 59
    move-result-object v7

    .line 60
    invoke-virtual {v7, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 63
    move-result-object v7

    .line 64
    check-cast v7, Lokio/s0;

    .line 66
    invoke-virtual {v6, v7}, Lokio/v;->q(Lokio/s0;)V

    .line 69
    iget-object v6, p0, Lcoil3/disk/d;->s:Lcoil3/disk/d$e;

    .line 71
    invoke-virtual {v3}, Lcoil3/disk/d$c;->c()Ljava/util/ArrayList;

    .line 74
    move-result-object v7

    .line 75
    invoke-virtual {v7, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 78
    move-result-object v7

    .line 79
    check-cast v7, Lokio/s0;

    .line 81
    invoke-virtual {v6, v7}, Lokio/v;->q(Lokio/s0;)V

    .line 84
    add-int/lit8 v5, v5, 0x1

    .line 86
    goto :goto_2

    .line 87
    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    .line 90
    goto :goto_0

    .line 91
    :cond_3
    iput-wide v1, p0, Lcoil3/disk/d;->k:J

    .line 93
    return-void
.end method

.method private final Q()V
    .locals 11

    .prologue
    .line 1
    const-string v0, ", "

    .line 3
    const-string v1, "unexpected journal header: ["

    .line 5
    iget-object v2, p0, Lcoil3/disk/d;->s:Lcoil3/disk/d$e;

    .line 7
    iget-object v3, p0, Lcoil3/disk/d;->e:Lokio/s0;

    .line 9
    invoke-virtual {v2, v3}, Lokio/w;->M(Lokio/s0;)Lokio/c1;

    .line 12
    move-result-object v2

    .line 13
    invoke-static {v2}, Lokio/m0;->e(Lokio/c1;)Lokio/n;

    .line 16
    move-result-object v2

    .line 17
    :try_start_0
    move-object v3, v2

    .line 18
    check-cast v3, Lokio/w0;

    .line 20
    const-wide v4, 0x7fffffffffffffffL

    .line 25
    invoke-virtual {v3, v4, v5}, Lokio/w0;->a3(J)Ljava/lang/String;

    .line 28
    move-result-object v3

    .line 29
    move-object v6, v2

    .line 30
    check-cast v6, Lokio/w0;

    .line 32
    invoke-virtual {v6, v4, v5}, Lokio/w0;->a3(J)Ljava/lang/String;

    .line 35
    move-result-object v6

    .line 36
    move-object v7, v2

    .line 37
    check-cast v7, Lokio/w0;

    .line 39
    invoke-virtual {v7, v4, v5}, Lokio/w0;->a3(J)Ljava/lang/String;

    .line 42
    move-result-object v7

    .line 43
    move-object v8, v2

    .line 44
    check-cast v8, Lokio/w0;

    .line 46
    invoke-virtual {v8, v4, v5}, Lokio/w0;->a3(J)Ljava/lang/String;

    .line 49
    move-result-object v8

    .line 50
    move-object v9, v2

    .line 51
    check-cast v9, Lokio/w0;

    .line 53
    invoke-virtual {v9, v4, v5}, Lokio/w0;->a3(J)Ljava/lang/String;

    .line 56
    move-result-object v9

    .line 57
    const-string v10, "libcore.io.DiskLruCache"

    .line 59
    invoke-virtual {v10, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 62
    move-result v10

    .line 63
    if-eqz v10, :cond_1

    .line 65
    const-string v10, "1"

    .line 67
    invoke-virtual {v10, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 70
    move-result v10

    .line 71
    if-eqz v10, :cond_1

    .line 73
    iget v10, p0, Lcoil3/disk/d;->c:I

    .line 75
    invoke-static {v10}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 78
    move-result-object v10

    .line 79
    invoke-static {v10, v7}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 82
    move-result v10

    .line 83
    if-eqz v10, :cond_1

    .line 85
    iget v10, p0, Lcoil3/disk/d;->d:I

    .line 87
    invoke-static {v10}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 90
    move-result-object v10

    .line 91
    invoke-static {v10, v8}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 94
    move-result v10

    .line 95
    if-eqz v10, :cond_1

    .line 97
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 100
    move-result v10
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 101
    if-gtz v10, :cond_1

    .line 103
    const/4 v0, 0x0

    .line 104
    :goto_0
    :try_start_1
    move-object v1, v2

    .line 105
    check-cast v1, Lokio/w0;

    .line 107
    invoke-virtual {v1, v4, v5}, Lokio/w0;->a3(J)Ljava/lang/String;

    .line 110
    move-result-object v1

    .line 111
    invoke-direct {p0, v1}, Lcoil3/disk/d;->R(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/io/EOFException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 114
    add-int/lit8 v0, v0, 0x1

    .line 116
    goto :goto_0

    .line 117
    :catchall_0
    move-exception v0

    .line 118
    goto :goto_2

    .line 119
    :catch_0
    :try_start_2
    iget-object v1, p0, Lcoil3/disk/d;->h:Ljava/util/Map;

    .line 121
    invoke-interface {v1}, Ljava/util/Map;->size()I

    .line 124
    move-result v1

    .line 125
    sub-int/2addr v0, v1

    .line 126
    iput v0, p0, Lcoil3/disk/d;->l:I

    .line 128
    move-object v0, v2

    .line 129
    check-cast v0, Lokio/w0;

    .line 131
    invoke-virtual {v0}, Lokio/w0;->c4()Z

    .line 134
    move-result v1

    .line 135
    if-nez v1, :cond_0

    .line 137
    invoke-direct {p0}, Lcoil3/disk/d;->b0()V

    .line 140
    goto :goto_1

    .line 141
    :cond_0
    invoke-direct {p0}, Lcoil3/disk/d;->L()Lokio/m;

    .line 144
    move-result-object v1

    .line 145
    iput-object v1, p0, Lcoil3/disk/d;->m:Lokio/m;

    .line 147
    :goto_1
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 149
    :try_start_3
    invoke-virtual {v0}, Lokio/w0;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 152
    const/4 v0, 0x0

    .line 153
    goto :goto_3

    .line 154
    :catchall_1
    move-exception v0

    .line 155
    goto :goto_3

    .line 156
    :cond_1
    :try_start_4
    new-instance v4, Ljava/io/IOException;

    .line 158
    new-instance v5, Ljava/lang/StringBuilder;

    .line 160
    invoke-direct {v5, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 163
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 175
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 178
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 190
    const/16 v0, 0x5d

    .line 192
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 195
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 198
    move-result-object v0

    .line 199
    invoke-direct {v4, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 202
    throw v4
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 203
    :goto_2
    :try_start_5
    check-cast v2, Lokio/w0;

    .line 205
    invoke-virtual {v2}, Lokio/w0;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 208
    goto :goto_3

    .line 209
    :catchall_2
    move-exception v1

    .line 210
    invoke-static {v0, v1}, Lkotlin/ExceptionsKt;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 213
    :goto_3
    if-nez v0, :cond_2

    .line 215
    return-void

    .line 216
    :cond_2
    throw v0
.end method

.method private final R(Ljava/lang/String;)V
    .locals 20

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    const/4 v7, 0x0

    .line 4
    const/4 v8, 0x1

    .line 5
    const/4 v5, 0x6

    .line 6
    const/4 v6, 0x0

    .line 7
    const/16 v2, 0x20

    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x0

    .line 11
    move-object/from16 v1, p1

    .line 13
    invoke-static/range {v1 .. v6}, Lkotlin/text/StringsKt;->I3(Ljava/lang/CharSequence;CIZILjava/lang/Object;)I

    .line 16
    move-result v9

    .line 17
    const-string v10, "unexpected journal line: "

    .line 19
    const/4 v11, -0x1

    .line 20
    if-eq v9, v11, :cond_6

    .line 22
    add-int/lit8 v3, v9, 0x1

    .line 24
    const/4 v5, 0x4

    .line 25
    const/4 v6, 0x0

    .line 26
    const/16 v2, 0x20

    .line 28
    const/4 v4, 0x0

    .line 29
    move-object/from16 v1, p1

    .line 31
    invoke-static/range {v1 .. v6}, Lkotlin/text/StringsKt;->I3(Ljava/lang/CharSequence;CIZILjava/lang/Object;)I

    .line 34
    move-result v2

    .line 35
    const-string v4, "substring(...)"

    .line 37
    const/4 v5, 0x2

    .line 38
    if-ne v2, v11, :cond_0

    .line 40
    invoke-virtual {v1, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 43
    move-result-object v3

    .line 44
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    const/4 v12, 0x6

    .line 48
    if-ne v9, v12, :cond_1

    .line 50
    const-string v12, "REMOVE"

    .line 52
    invoke-static {v1, v12, v7, v5, v6}, Lkotlin/text/StringsKt;->J2(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 55
    move-result v12

    .line 56
    if-eqz v12, :cond_1

    .line 58
    iget-object v1, v0, Lcoil3/disk/d;->h:Ljava/util/Map;

    .line 60
    invoke-interface {v1, v3}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    return-void

    .line 64
    :cond_0
    invoke-virtual {v1, v3, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 67
    move-result-object v3

    .line 68
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    :cond_1
    iget-object v12, v0, Lcoil3/disk/d;->h:Ljava/util/Map;

    .line 73
    invoke-interface {v12, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    move-result-object v13

    .line 77
    if-nez v13, :cond_2

    .line 79
    new-instance v13, Lcoil3/disk/d$c;

    .line 81
    invoke-direct {v13, v0, v3}, Lcoil3/disk/d$c;-><init>(Lcoil3/disk/d;Ljava/lang/String;)V

    .line 84
    invoke-interface {v12, v3, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    :cond_2
    check-cast v13, Lcoil3/disk/d$c;

    .line 89
    const/4 v3, 0x5

    .line 90
    if-eq v2, v11, :cond_3

    .line 92
    if-ne v9, v3, :cond_3

    .line 94
    const-string v12, "CLEAN"

    .line 96
    invoke-static {v1, v12, v7, v5, v6}, Lkotlin/text/StringsKt;->J2(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 99
    move-result v12

    .line 100
    if-eqz v12, :cond_3

    .line 102
    add-int/2addr v2, v8

    .line 103
    invoke-virtual {v1, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 106
    move-result-object v14

    .line 107
    invoke-static {v14, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 110
    new-array v15, v8, [C

    .line 112
    const/16 v1, 0x20

    .line 114
    aput-char v1, v15, v7

    .line 116
    const/16 v18, 0x6

    .line 118
    const/16 v19, 0x0

    .line 120
    const/16 v16, 0x0

    .line 122
    const/16 v17, 0x0

    .line 124
    invoke-static/range {v14 .. v19}, Lkotlin/text/StringsKt;->n5(Ljava/lang/CharSequence;[CZIILjava/lang/Object;)Ljava/util/List;

    .line 127
    move-result-object v1

    .line 128
    invoke-virtual {v13, v8}, Lcoil3/disk/d$c;->l(Z)V

    .line 131
    invoke-virtual {v13, v6}, Lcoil3/disk/d$c;->i(Lcoil3/disk/d$b;)V

    .line 134
    invoke-virtual {v13, v1}, Lcoil3/disk/d$c;->j(Ljava/util/List;)V

    .line 137
    return-void

    .line 138
    :cond_3
    if-ne v2, v11, :cond_4

    .line 140
    if-ne v9, v3, :cond_4

    .line 142
    const-string v3, "DIRTY"

    .line 144
    invoke-static {v1, v3, v7, v5, v6}, Lkotlin/text/StringsKt;->J2(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 147
    move-result v3

    .line 148
    if-eqz v3, :cond_4

    .line 150
    new-instance v1, Lcoil3/disk/d$b;

    .line 152
    invoke-direct {v1, v0, v13}, Lcoil3/disk/d$b;-><init>(Lcoil3/disk/d;Lcoil3/disk/d$c;)V

    .line 155
    invoke-virtual {v13, v1}, Lcoil3/disk/d$c;->i(Lcoil3/disk/d$b;)V

    .line 158
    return-void

    .line 159
    :cond_4
    if-ne v2, v11, :cond_5

    .line 161
    const/4 v2, 0x4

    .line 162
    if-ne v9, v2, :cond_5

    .line 164
    const-string v2, "READ"

    .line 166
    invoke-static {v1, v2, v7, v5, v6}, Lkotlin/text/StringsKt;->J2(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 169
    move-result v2

    .line 170
    if-eqz v2, :cond_5

    .line 172
    return-void

    .line 173
    :cond_5
    new-instance v2, Ljava/io/IOException;

    .line 175
    invoke-static {v10, v1}, Landroidx/camera/camera2/internal/q2;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 178
    move-result-object v1

    .line 179
    invoke-direct {v2, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 182
    throw v2

    .line 183
    :cond_6
    move-object/from16 v1, p1

    .line 185
    new-instance v2, Ljava/io/IOException;

    .line 187
    invoke-static {v10, v1}, Landroidx/camera/camera2/internal/q2;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 190
    move-result-object v1

    .line 191
    invoke-direct {v2, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 194
    throw v2
.end method

.method private final V(Lcoil3/disk/d$c;)Z
    .locals 10

    .prologue
    .line 1
    invoke-virtual {p1}, Lcoil3/disk/d$c;->f()I

    .line 4
    move-result v0

    .line 5
    const/16 v1, 0xa

    .line 7
    const/16 v2, 0x20

    .line 9
    if-lez v0, :cond_0

    .line 11
    iget-object v0, p0, Lcoil3/disk/d;->m:Lokio/m;

    .line 13
    if-eqz v0, :cond_0

    .line 15
    const-string v3, "DIRTY"

    .line 17
    invoke-interface {v0, v3}, Lokio/m;->i3(Ljava/lang/String;)Lokio/m;

    .line 20
    invoke-interface {v0, v2}, Lokio/m;->writeByte(I)Lokio/m;

    .line 23
    invoke-virtual {p1}, Lcoil3/disk/d$c;->d()Ljava/lang/String;

    .line 26
    move-result-object v3

    .line 27
    invoke-interface {v0, v3}, Lokio/m;->i3(Ljava/lang/String;)Lokio/m;

    .line 30
    invoke-interface {v0, v1}, Lokio/m;->writeByte(I)Lokio/m;

    .line 33
    invoke-interface {v0}, Lokio/m;->flush()V

    .line 36
    :cond_0
    invoke-virtual {p1}, Lcoil3/disk/d$c;->f()I

    .line 39
    move-result v0

    .line 40
    const/4 v3, 0x1

    .line 41
    if-gtz v0, :cond_5

    .line 43
    invoke-virtual {p1}, Lcoil3/disk/d$c;->b()Lcoil3/disk/d$b;

    .line 46
    move-result-object v0

    .line 47
    if-eqz v0, :cond_1

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    iget v0, p0, Lcoil3/disk/d;->d:I

    .line 52
    const/4 v4, 0x0

    .line 53
    :goto_0
    if-ge v4, v0, :cond_2

    .line 55
    iget-object v5, p0, Lcoil3/disk/d;->s:Lcoil3/disk/d$e;

    .line 57
    invoke-virtual {p1}, Lcoil3/disk/d$c;->a()Ljava/util/ArrayList;

    .line 60
    move-result-object v6

    .line 61
    invoke-virtual {v6, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 64
    move-result-object v6

    .line 65
    check-cast v6, Lokio/s0;

    .line 67
    invoke-virtual {v5, v6}, Lokio/v;->q(Lokio/s0;)V

    .line 70
    iget-wide v5, p0, Lcoil3/disk/d;->k:J

    .line 72
    invoke-virtual {p1}, Lcoil3/disk/d$c;->e()[J

    .line 75
    move-result-object v7

    .line 76
    aget-wide v8, v7, v4

    .line 78
    sub-long/2addr v5, v8

    .line 79
    iput-wide v5, p0, Lcoil3/disk/d;->k:J

    .line 81
    invoke-virtual {p1}, Lcoil3/disk/d$c;->e()[J

    .line 84
    move-result-object v5

    .line 85
    const-wide/16 v6, 0x0

    .line 87
    aput-wide v6, v5, v4

    .line 89
    add-int/lit8 v4, v4, 0x1

    .line 91
    goto :goto_0

    .line 92
    :cond_2
    iget v0, p0, Lcoil3/disk/d;->l:I

    .line 94
    add-int/2addr v0, v3

    .line 95
    iput v0, p0, Lcoil3/disk/d;->l:I

    .line 97
    iget-object v0, p0, Lcoil3/disk/d;->m:Lokio/m;

    .line 99
    if-eqz v0, :cond_3

    .line 101
    const-string v4, "REMOVE"

    .line 103
    invoke-interface {v0, v4}, Lokio/m;->i3(Ljava/lang/String;)Lokio/m;

    .line 106
    invoke-interface {v0, v2}, Lokio/m;->writeByte(I)Lokio/m;

    .line 109
    invoke-virtual {p1}, Lcoil3/disk/d$c;->d()Ljava/lang/String;

    .line 112
    move-result-object v2

    .line 113
    invoke-interface {v0, v2}, Lokio/m;->i3(Ljava/lang/String;)Lokio/m;

    .line 116
    invoke-interface {v0, v1}, Lokio/m;->writeByte(I)Lokio/m;

    .line 119
    :cond_3
    iget-object v0, p0, Lcoil3/disk/d;->h:Ljava/util/Map;

    .line 121
    invoke-virtual {p1}, Lcoil3/disk/d$c;->d()Ljava/lang/String;

    .line 124
    move-result-object p1

    .line 125
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    invoke-direct {p0}, Lcoil3/disk/d;->H()Z

    .line 131
    move-result p1

    .line 132
    if-eqz p1, :cond_4

    .line 134
    invoke-direct {p0}, Lcoil3/disk/d;->K()V

    .line 137
    :cond_4
    return v3

    .line 138
    :cond_5
    :goto_1
    invoke-virtual {p1, v3}, Lcoil3/disk/d$c;->m(Z)V

    .line 141
    return v3
.end method

.method private final W()Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcoil3/disk/d;->h:Ljava/util/Map;

    .line 3
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 10
    move-result-object v0

    .line 11
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcoil3/disk/d$c;

    .line 23
    invoke-virtual {v1}, Lcoil3/disk/d$c;->h()Z

    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_0

    .line 29
    invoke-direct {p0, v1}, Lcoil3/disk/d;->V(Lcoil3/disk/d$c;)Z

    .line 32
    const/4 v0, 0x1

    .line 33
    return v0

    .line 34
    :cond_1
    const/4 v0, 0x0

    .line 35
    return v0
.end method

.method private final Z()V
    .locals 4

    .prologue
    .line 1
    :cond_0
    iget-wide v0, p0, Lcoil3/disk/d;->k:J

    .line 3
    iget-wide v2, p0, Lcoil3/disk/d;->b:J

    .line 5
    cmp-long v0, v0, v2

    .line 7
    if-lez v0, :cond_1

    .line 9
    invoke-direct {p0}, Lcoil3/disk/d;->W()Z

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 15
    return-void

    .line 16
    :cond_1
    const/4 v0, 0x0

    .line 17
    iput-boolean v0, p0, Lcoil3/disk/d;->q:Z

    .line 19
    return-void
.end method

.method public static a(Lcoil3/disk/d;Ljava/io/IOException;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lcoil3/disk/d;->n:Z

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private final a0(Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lcoil3/disk/d;->D:Lkotlin/text/Regex;

    .line 3
    invoke-virtual {v0, p1}, Lkotlin/text/Regex;->m(Ljava/lang/CharSequence;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    const-string v0, "keys must match regex [a-z0-9_-]{1,120}: \""

    .line 12
    const/16 v1, 0x22

    .line 14
    invoke-static {v0, p1, v1}, La0/c;->a(Ljava/lang/String;Ljava/lang/String;C)Ljava/lang/String;

    .line 17
    move-result-object p1

    .line 18
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 20
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 23
    move-result-object p1

    .line 24
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 27
    throw v0
.end method

.method public static final synthetic b(Lcoil3/disk/d;Lcoil3/disk/d$b;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcoil3/disk/d;->x(Lcoil3/disk/d$b;Z)V

    .line 4
    return-void
.end method

.method private final b0()V
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Lcoil3/disk/d;->j:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcoil3/disk/d;->m:Lokio/m;

    .line 6
    if-eqz v1, :cond_0

    .line 8
    invoke-interface {v1}, Lokio/a1;->close()V

    .line 11
    goto :goto_0

    .line 12
    :catchall_0
    move-exception v1

    .line 13
    goto/16 :goto_6

    .line 15
    :cond_0
    :goto_0
    iget-object v1, p0, Lcoil3/disk/d;->s:Lcoil3/disk/d$e;

    .line 17
    iget-object v2, p0, Lcoil3/disk/d;->f:Lokio/s0;

    .line 19
    const/4 v3, 0x0

    .line 20
    invoke-virtual {v1, v2, v3}, Lcoil3/disk/d$e;->K(Lokio/s0;Z)Lokio/a1;

    .line 23
    move-result-object v1

    .line 24
    invoke-static {v1}, Lokio/m0;->d(Lokio/a1;)Lokio/m;

    .line 27
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    :try_start_1
    const-string v2, "libcore.io.DiskLruCache"

    .line 30
    move-object v4, v1

    .line 31
    check-cast v4, Lokio/v0;

    .line 33
    invoke-virtual {v4, v2}, Lokio/v0;->i3(Ljava/lang/String;)Lokio/m;

    .line 36
    move-result-object v2

    .line 37
    const/16 v5, 0xa

    .line 39
    invoke-interface {v2, v5}, Lokio/m;->writeByte(I)Lokio/m;

    .line 42
    const-string v2, "1"

    .line 44
    invoke-virtual {v4, v2}, Lokio/v0;->i3(Ljava/lang/String;)Lokio/m;

    .line 47
    move-result-object v2

    .line 48
    invoke-interface {v2, v5}, Lokio/m;->writeByte(I)Lokio/m;

    .line 51
    iget v2, p0, Lcoil3/disk/d;->c:I

    .line 53
    int-to-long v6, v2

    .line 54
    invoke-virtual {v4, v6, v7}, Lokio/v0;->s1(J)Lokio/m;

    .line 57
    invoke-virtual {v4, v5}, Lokio/v0;->writeByte(I)Lokio/m;

    .line 60
    iget v2, p0, Lcoil3/disk/d;->d:I

    .line 62
    int-to-long v6, v2

    .line 63
    invoke-virtual {v4, v6, v7}, Lokio/v0;->s1(J)Lokio/m;

    .line 66
    invoke-virtual {v4, v5}, Lokio/v0;->writeByte(I)Lokio/m;

    .line 69
    invoke-virtual {v4, v5}, Lokio/v0;->writeByte(I)Lokio/m;

    .line 72
    iget-object v2, p0, Lcoil3/disk/d;->h:Ljava/util/Map;

    .line 74
    invoke-interface {v2}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 77
    move-result-object v2

    .line 78
    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 81
    move-result-object v2

    .line 82
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 85
    move-result v6

    .line 86
    if-eqz v6, :cond_2

    .line 88
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 91
    move-result-object v6

    .line 92
    check-cast v6, Lcoil3/disk/d$c;

    .line 94
    invoke-virtual {v6}, Lcoil3/disk/d$c;->b()Lcoil3/disk/d$b;

    .line 97
    move-result-object v7

    .line 98
    const/16 v8, 0x20

    .line 100
    if-eqz v7, :cond_1

    .line 102
    const-string v7, "DIRTY"

    .line 104
    invoke-virtual {v4, v7}, Lokio/v0;->i3(Ljava/lang/String;)Lokio/m;

    .line 107
    invoke-virtual {v4, v8}, Lokio/v0;->writeByte(I)Lokio/m;

    .line 110
    invoke-virtual {v6}, Lcoil3/disk/d$c;->d()Ljava/lang/String;

    .line 113
    move-result-object v6

    .line 114
    invoke-virtual {v4, v6}, Lokio/v0;->i3(Ljava/lang/String;)Lokio/m;

    .line 117
    invoke-virtual {v4, v5}, Lokio/v0;->writeByte(I)Lokio/m;

    .line 120
    goto :goto_1

    .line 121
    :catchall_1
    move-exception v2

    .line 122
    goto :goto_2

    .line 123
    :cond_1
    const-string v7, "CLEAN"

    .line 125
    invoke-virtual {v4, v7}, Lokio/v0;->i3(Ljava/lang/String;)Lokio/m;

    .line 128
    invoke-virtual {v4, v8}, Lokio/v0;->writeByte(I)Lokio/m;

    .line 131
    invoke-virtual {v6}, Lcoil3/disk/d$c;->d()Ljava/lang/String;

    .line 134
    move-result-object v7

    .line 135
    invoke-virtual {v4, v7}, Lokio/v0;->i3(Ljava/lang/String;)Lokio/m;

    .line 138
    invoke-virtual {v6, v1}, Lcoil3/disk/d$c;->o(Lokio/m;)V

    .line 141
    invoke-virtual {v4, v5}, Lokio/v0;->writeByte(I)Lokio/m;

    .line 144
    goto :goto_1

    .line 145
    :cond_2
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 147
    :try_start_2
    invoke-virtual {v4}, Lokio/v0;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 150
    const/4 v1, 0x0

    .line 151
    goto :goto_4

    .line 152
    :catchall_2
    move-exception v1

    .line 153
    goto :goto_4

    .line 154
    :goto_2
    :try_start_3
    check-cast v1, Lokio/v0;

    .line 156
    invoke-virtual {v1}, Lokio/v0;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 159
    goto :goto_3

    .line 160
    :catchall_3
    move-exception v1

    .line 161
    :try_start_4
    invoke-static {v2, v1}, Lkotlin/ExceptionsKt;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 164
    :goto_3
    move-object v1, v2

    .line 165
    :goto_4
    if-nez v1, :cond_4

    .line 167
    iget-object v1, p0, Lcoil3/disk/d;->s:Lcoil3/disk/d$e;

    .line 169
    iget-object v2, p0, Lcoil3/disk/d;->e:Lokio/s0;

    .line 171
    invoke-virtual {v1, v2}, Lokio/v;->w(Lokio/s0;)Z

    .line 174
    move-result v1

    .line 175
    if-eqz v1, :cond_3

    .line 177
    iget-object v1, p0, Lcoil3/disk/d;->s:Lcoil3/disk/d$e;

    .line 179
    iget-object v2, p0, Lcoil3/disk/d;->e:Lokio/s0;

    .line 181
    iget-object v4, p0, Lcoil3/disk/d;->g:Lokio/s0;

    .line 183
    invoke-virtual {v1, v2, v4}, Lokio/w;->g(Lokio/s0;Lokio/s0;)V

    .line 186
    iget-object v1, p0, Lcoil3/disk/d;->s:Lcoil3/disk/d$e;

    .line 188
    iget-object v2, p0, Lcoil3/disk/d;->f:Lokio/s0;

    .line 190
    iget-object v4, p0, Lcoil3/disk/d;->e:Lokio/s0;

    .line 192
    invoke-virtual {v1, v2, v4}, Lokio/w;->g(Lokio/s0;Lokio/s0;)V

    .line 195
    iget-object v1, p0, Lcoil3/disk/d;->s:Lcoil3/disk/d$e;

    .line 197
    iget-object v2, p0, Lcoil3/disk/d;->g:Lokio/s0;

    .line 199
    invoke-virtual {v1, v2}, Lokio/v;->q(Lokio/s0;)V

    .line 202
    goto :goto_5

    .line 203
    :cond_3
    iget-object v1, p0, Lcoil3/disk/d;->s:Lcoil3/disk/d$e;

    .line 205
    iget-object v2, p0, Lcoil3/disk/d;->f:Lokio/s0;

    .line 207
    iget-object v4, p0, Lcoil3/disk/d;->e:Lokio/s0;

    .line 209
    invoke-virtual {v1, v2, v4}, Lokio/w;->g(Lokio/s0;Lokio/s0;)V

    .line 212
    :goto_5
    invoke-direct {p0}, Lcoil3/disk/d;->L()Lokio/m;

    .line 215
    move-result-object v1

    .line 216
    iput-object v1, p0, Lcoil3/disk/d;->m:Lokio/m;

    .line 218
    iput v3, p0, Lcoil3/disk/d;->l:I

    .line 220
    iput-boolean v3, p0, Lcoil3/disk/d;->n:Z

    .line 222
    iput-boolean v3, p0, Lcoil3/disk/d;->r:Z

    .line 224
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 226
    monitor-exit v0

    .line 227
    return-void

    .line 228
    :cond_4
    :try_start_5
    throw v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 229
    :goto_6
    monitor-exit v0

    .line 230
    throw v1
.end method

.method public static final synthetic c(Lcoil3/disk/d;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Lcoil3/disk/d;->p:Z

    .line 3
    return p0
.end method

.method public static final synthetic d(Lcoil3/disk/d;)Lokio/s0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcoil3/disk/d;->a:Lokio/s0;

    .line 3
    return-object p0
.end method

.method public static final synthetic e(Lcoil3/disk/d;)Lcoil3/disk/d$e;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcoil3/disk/d;->s:Lcoil3/disk/d$e;

    .line 3
    return-object p0
.end method

.method public static final synthetic f(Lcoil3/disk/d;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Lcoil3/disk/d;->o:Z

    .line 3
    return p0
.end method

.method public static final synthetic g(Lcoil3/disk/d;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcoil3/disk/d;->j:Ljava/lang/Object;

    .line 3
    return-object p0
.end method

.method public static final synthetic h(Lcoil3/disk/d;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcoil3/disk/d;->d:I

    .line 3
    return p0
.end method

.method public static final synthetic i(Lcoil3/disk/d;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcoil3/disk/d;->H()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic k(Lcoil3/disk/d;Lcoil3/disk/d$c;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcoil3/disk/d;->V(Lcoil3/disk/d$c;)Z

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method public static final synthetic o(Lcoil3/disk/d;Lokio/m;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcoil3/disk/d;->m:Lokio/m;

    .line 3
    return-void
.end method

.method public static final synthetic p(Lcoil3/disk/d;Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcoil3/disk/d;->r:Z

    .line 3
    return-void
.end method

.method public static final synthetic r(Lcoil3/disk/d;Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcoil3/disk/d;->q:Z

    .line 3
    return-void
.end method

.method public static final synthetic t(Lcoil3/disk/d;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcoil3/disk/d;->Z()V

    .line 4
    return-void
.end method

.method public static final synthetic u(Lcoil3/disk/d;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcoil3/disk/d;->b0()V

    .line 4
    return-void
.end method

.method private final v()V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Lcoil3/disk/d;->p:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 8
    const-string v1, "cache is closed"

    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    throw v0
.end method

.method private final x(Lcoil3/disk/d$b;Z)V
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Lcoil3/disk/d;->j:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p1}, Lcoil3/disk/d$b;->g()Lcoil3/disk/d$c;

    .line 7
    move-result-object v1

    .line 8
    invoke-virtual {v1}, Lcoil3/disk/d$c;->b()Lcoil3/disk/d$b;

    .line 11
    move-result-object v2

    .line 12
    invoke-static {v2, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_b

    .line 18
    const/4 v2, 0x0

    .line 19
    const/4 v3, 0x0

    .line 20
    if-eqz p2, :cond_4

    .line 22
    invoke-virtual {v1}, Lcoil3/disk/d$c;->h()Z

    .line 25
    move-result v4

    .line 26
    if-nez v4, :cond_4

    .line 28
    iget v4, p0, Lcoil3/disk/d;->d:I

    .line 30
    move v5, v3

    .line 31
    :goto_0
    if-ge v5, v4, :cond_1

    .line 33
    invoke-virtual {p1}, Lcoil3/disk/d$b;->h()[Z

    .line 36
    move-result-object v6

    .line 37
    aget-boolean v6, v6, v5

    .line 39
    if-eqz v6, :cond_0

    .line 41
    iget-object v6, p0, Lcoil3/disk/d;->s:Lcoil3/disk/d$e;

    .line 43
    invoke-virtual {v1}, Lcoil3/disk/d$c;->c()Ljava/util/ArrayList;

    .line 46
    move-result-object v7

    .line 47
    invoke-virtual {v7, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 50
    move-result-object v7

    .line 51
    check-cast v7, Lokio/s0;

    .line 53
    invoke-virtual {v6, v7}, Lokio/v;->w(Lokio/s0;)Z

    .line 56
    move-result v6

    .line 57
    if-nez v6, :cond_0

    .line 59
    invoke-virtual {p1}, Lcoil3/disk/d$b;->a()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 62
    monitor-exit v0

    .line 63
    return-void

    .line 64
    :catchall_0
    move-exception p1

    .line 65
    goto/16 :goto_7

    .line 67
    :cond_0
    add-int/lit8 v5, v5, 0x1

    .line 69
    goto :goto_0

    .line 70
    :cond_1
    :try_start_1
    iget p1, p0, Lcoil3/disk/d;->d:I

    .line 72
    move v4, v3

    .line 73
    :goto_1
    if-ge v4, p1, :cond_5

    .line 75
    invoke-virtual {v1}, Lcoil3/disk/d$c;->c()Ljava/util/ArrayList;

    .line 78
    move-result-object v5

    .line 79
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 82
    move-result-object v5

    .line 83
    check-cast v5, Lokio/s0;

    .line 85
    invoke-virtual {v1}, Lcoil3/disk/d$c;->a()Ljava/util/ArrayList;

    .line 88
    move-result-object v6

    .line 89
    invoke-virtual {v6, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 92
    move-result-object v6

    .line 93
    check-cast v6, Lokio/s0;

    .line 95
    iget-object v7, p0, Lcoil3/disk/d;->s:Lcoil3/disk/d$e;

    .line 97
    invoke-virtual {v7, v5}, Lokio/v;->w(Lokio/s0;)Z

    .line 100
    move-result v7

    .line 101
    if-eqz v7, :cond_2

    .line 103
    iget-object v7, p0, Lcoil3/disk/d;->s:Lcoil3/disk/d$e;

    .line 105
    invoke-virtual {v7, v5, v6}, Lokio/w;->g(Lokio/s0;Lokio/s0;)V

    .line 108
    goto :goto_2

    .line 109
    :cond_2
    iget-object v5, p0, Lcoil3/disk/d;->s:Lcoil3/disk/d$e;

    .line 111
    invoke-virtual {v1}, Lcoil3/disk/d$c;->a()Ljava/util/ArrayList;

    .line 114
    move-result-object v7

    .line 115
    invoke-virtual {v7, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 118
    move-result-object v7

    .line 119
    check-cast v7, Lokio/s0;

    .line 121
    const/4 v8, 0x2

    .line 122
    invoke-static {v5, v7, v3, v8, v2}, Lcoil3/util/n;->b(Lokio/v;Lokio/s0;ZILjava/lang/Object;)V

    .line 125
    :goto_2
    invoke-virtual {v1}, Lcoil3/disk/d$c;->e()[J

    .line 128
    move-result-object v5

    .line 129
    aget-wide v7, v5, v4

    .line 131
    iget-object v5, p0, Lcoil3/disk/d;->s:Lcoil3/disk/d$e;

    .line 133
    invoke-virtual {v5, v6}, Lokio/v;->D(Lokio/s0;)Lokio/u;

    .line 136
    move-result-object v5

    .line 137
    invoke-virtual {v5}, Lokio/u;->h()Ljava/lang/Long;

    .line 140
    move-result-object v5

    .line 141
    if-eqz v5, :cond_3

    .line 143
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 146
    move-result-wide v5

    .line 147
    goto :goto_3

    .line 148
    :cond_3
    const-wide/16 v5, 0x0

    .line 150
    :goto_3
    invoke-virtual {v1}, Lcoil3/disk/d$c;->e()[J

    .line 153
    move-result-object v9

    .line 154
    aput-wide v5, v9, v4

    .line 156
    iget-wide v9, p0, Lcoil3/disk/d;->k:J

    .line 158
    sub-long/2addr v9, v7

    .line 159
    add-long/2addr v9, v5

    .line 160
    iput-wide v9, p0, Lcoil3/disk/d;->k:J

    .line 162
    add-int/lit8 v4, v4, 0x1

    .line 164
    goto :goto_1

    .line 165
    :cond_4
    iget p1, p0, Lcoil3/disk/d;->d:I

    .line 167
    :goto_4
    if-ge v3, p1, :cond_5

    .line 169
    iget-object v4, p0, Lcoil3/disk/d;->s:Lcoil3/disk/d$e;

    .line 171
    invoke-virtual {v1}, Lcoil3/disk/d$c;->c()Ljava/util/ArrayList;

    .line 174
    move-result-object v5

    .line 175
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 178
    move-result-object v5

    .line 179
    check-cast v5, Lokio/s0;

    .line 181
    invoke-virtual {v4, v5}, Lokio/v;->q(Lokio/s0;)V

    .line 184
    add-int/lit8 v3, v3, 0x1

    .line 186
    goto :goto_4

    .line 187
    :cond_5
    invoke-virtual {v1, v2}, Lcoil3/disk/d$c;->i(Lcoil3/disk/d$b;)V

    .line 190
    invoke-virtual {v1}, Lcoil3/disk/d$c;->h()Z

    .line 193
    move-result p1

    .line 194
    if-eqz p1, :cond_6

    .line 196
    invoke-direct {p0, v1}, Lcoil3/disk/d;->V(Lcoil3/disk/d$c;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 199
    monitor-exit v0

    .line 200
    return-void

    .line 201
    :cond_6
    :try_start_2
    iget p1, p0, Lcoil3/disk/d;->l:I

    .line 203
    const/4 v2, 0x1

    .line 204
    add-int/2addr p1, v2

    .line 205
    iput p1, p0, Lcoil3/disk/d;->l:I

    .line 207
    iget-object p1, p0, Lcoil3/disk/d;->m:Lokio/m;

    .line 209
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 212
    const/16 v3, 0xa

    .line 214
    const/16 v4, 0x20

    .line 216
    if-nez p2, :cond_8

    .line 218
    invoke-virtual {v1}, Lcoil3/disk/d$c;->g()Z

    .line 221
    move-result p2

    .line 222
    if-eqz p2, :cond_7

    .line 224
    goto :goto_5

    .line 225
    :cond_7
    iget-object p2, p0, Lcoil3/disk/d;->h:Ljava/util/Map;

    .line 227
    invoke-virtual {v1}, Lcoil3/disk/d$c;->d()Ljava/lang/String;

    .line 230
    move-result-object v2

    .line 231
    invoke-interface {p2, v2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 234
    const-string p2, "REMOVE"

    .line 236
    invoke-interface {p1, p2}, Lokio/m;->i3(Ljava/lang/String;)Lokio/m;

    .line 239
    invoke-interface {p1, v4}, Lokio/m;->writeByte(I)Lokio/m;

    .line 242
    invoke-virtual {v1}, Lcoil3/disk/d$c;->d()Ljava/lang/String;

    .line 245
    move-result-object p2

    .line 246
    invoke-interface {p1, p2}, Lokio/m;->i3(Ljava/lang/String;)Lokio/m;

    .line 249
    invoke-interface {p1, v3}, Lokio/m;->writeByte(I)Lokio/m;

    .line 252
    goto :goto_6

    .line 253
    :cond_8
    :goto_5
    invoke-virtual {v1, v2}, Lcoil3/disk/d$c;->l(Z)V

    .line 256
    const-string p2, "CLEAN"

    .line 258
    invoke-interface {p1, p2}, Lokio/m;->i3(Ljava/lang/String;)Lokio/m;

    .line 261
    invoke-interface {p1, v4}, Lokio/m;->writeByte(I)Lokio/m;

    .line 264
    invoke-virtual {v1}, Lcoil3/disk/d$c;->d()Ljava/lang/String;

    .line 267
    move-result-object p2

    .line 268
    invoke-interface {p1, p2}, Lokio/m;->i3(Ljava/lang/String;)Lokio/m;

    .line 271
    invoke-virtual {v1, p1}, Lcoil3/disk/d$c;->o(Lokio/m;)V

    .line 274
    invoke-interface {p1, v3}, Lokio/m;->writeByte(I)Lokio/m;

    .line 277
    :goto_6
    invoke-interface {p1}, Lokio/m;->flush()V

    .line 280
    iget-wide p1, p0, Lcoil3/disk/d;->k:J

    .line 282
    iget-wide v1, p0, Lcoil3/disk/d;->b:J

    .line 284
    cmp-long p1, p1, v1

    .line 286
    if-gtz p1, :cond_9

    .line 288
    invoke-direct {p0}, Lcoil3/disk/d;->H()Z

    .line 291
    move-result p1

    .line 292
    if-eqz p1, :cond_a

    .line 294
    :cond_9
    invoke-direct {p0}, Lcoil3/disk/d;->K()V

    .line 297
    :cond_a
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 299
    monitor-exit v0

    .line 300
    return-void

    .line 301
    :cond_b
    :try_start_3
    const-string p1, "Check failed."

    .line 303
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 305
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 308
    throw p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 309
    :goto_7
    monitor-exit v0

    .line 310
    throw p1
.end method

.method private final y()V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcoil3/disk/d;->close()V

    .line 4
    iget-object v0, p0, Lcoil3/disk/d;->s:Lcoil3/disk/d$e;

    .line 6
    iget-object v1, p0, Lcoil3/disk/d;->a:Lokio/s0;

    .line 8
    invoke-static {v0, v1}, Lcoil3/util/n;->d(Lokio/v;Lokio/s0;)V

    .line 11
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lcoil3/disk/d;->j:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Lcoil3/disk/d;->D()V

    .line 7
    iget-object v1, p0, Lcoil3/disk/d;->h:Ljava/util/Map;

    .line 9
    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 12
    move-result-object v1

    .line 13
    const/4 v2, 0x0

    .line 14
    new-array v3, v2, [Lcoil3/disk/d$c;

    .line 16
    invoke-interface {v1, v3}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 19
    move-result-object v1

    .line 20
    check-cast v1, [Lcoil3/disk/d$c;

    .line 22
    array-length v3, v1

    .line 23
    move v4, v2

    .line 24
    :goto_0
    if-ge v4, v3, :cond_0

    .line 26
    aget-object v5, v1, v4

    .line 28
    invoke-direct {p0, v5}, Lcoil3/disk/d;->V(Lcoil3/disk/d$c;)Z

    .line 31
    add-int/lit8 v4, v4, 0x1

    .line 33
    goto :goto_0

    .line 34
    :catchall_0
    move-exception v1

    .line 35
    goto :goto_1

    .line 36
    :cond_0
    iput-boolean v2, p0, Lcoil3/disk/d;->q:Z

    .line 38
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    monitor-exit v0

    .line 41
    return-void

    .line 42
    :goto_1
    monitor-exit v0

    .line 43
    throw v1
.end method

.method public final C(Ljava/lang/String;)Lcoil3/disk/d$d;
    .locals 4
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcoil3/disk/d;->j:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-direct {p0}, Lcoil3/disk/d;->v()V

    .line 7
    invoke-direct {p0, p1}, Lcoil3/disk/d;->a0(Ljava/lang/String;)V

    .line 10
    invoke-virtual {p0}, Lcoil3/disk/d;->D()V

    .line 13
    iget-object v1, p0, Lcoil3/disk/d;->h:Ljava/util/Map;

    .line 15
    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lcoil3/disk/d$c;

    .line 21
    if-eqz v1, :cond_2

    .line 23
    invoke-virtual {v1}, Lcoil3/disk/d$c;->n()Lcoil3/disk/d$d;

    .line 26
    move-result-object v1

    .line 27
    if-nez v1, :cond_0

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    iget v2, p0, Lcoil3/disk/d;->l:I

    .line 32
    add-int/lit8 v2, v2, 0x1

    .line 34
    iput v2, p0, Lcoil3/disk/d;->l:I

    .line 36
    iget-object v2, p0, Lcoil3/disk/d;->m:Lokio/m;

    .line 38
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 41
    const-string v3, "READ"

    .line 43
    invoke-interface {v2, v3}, Lokio/m;->i3(Ljava/lang/String;)Lokio/m;

    .line 46
    const/16 v3, 0x20

    .line 48
    invoke-interface {v2, v3}, Lokio/m;->writeByte(I)Lokio/m;

    .line 51
    invoke-interface {v2, p1}, Lokio/m;->i3(Ljava/lang/String;)Lokio/m;

    .line 54
    const/16 p1, 0xa

    .line 56
    invoke-interface {v2, p1}, Lokio/m;->writeByte(I)Lokio/m;

    .line 59
    invoke-direct {p0}, Lcoil3/disk/d;->H()Z

    .line 62
    move-result p1

    .line 63
    if-eqz p1, :cond_1

    .line 65
    invoke-direct {p0}, Lcoil3/disk/d;->K()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 68
    goto :goto_0

    .line 69
    :catchall_0
    move-exception p1

    .line 70
    goto :goto_2

    .line 71
    :cond_1
    :goto_0
    monitor-exit v0

    .line 72
    return-object v1

    .line 73
    :cond_2
    :goto_1
    monitor-exit v0

    .line 74
    const/4 p1, 0x0

    .line 75
    return-object p1

    .line 76
    :goto_2
    monitor-exit v0

    .line 77
    throw p1
.end method

.method public final D()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcoil3/disk/d;->j:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Lcoil3/disk/d;->o:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    if-eqz v1, :cond_0

    .line 8
    monitor-exit v0

    .line 9
    return-void

    .line 10
    :cond_0
    :try_start_1
    iget-object v1, p0, Lcoil3/disk/d;->s:Lcoil3/disk/d$e;

    .line 12
    iget-object v2, p0, Lcoil3/disk/d;->f:Lokio/s0;

    .line 14
    invoke-virtual {v1, v2}, Lokio/v;->q(Lokio/s0;)V

    .line 17
    iget-object v1, p0, Lcoil3/disk/d;->s:Lcoil3/disk/d$e;

    .line 19
    iget-object v2, p0, Lcoil3/disk/d;->g:Lokio/s0;

    .line 21
    invoke-virtual {v1, v2}, Lokio/v;->w(Lokio/s0;)Z

    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_2

    .line 27
    iget-object v1, p0, Lcoil3/disk/d;->s:Lcoil3/disk/d$e;

    .line 29
    iget-object v2, p0, Lcoil3/disk/d;->e:Lokio/s0;

    .line 31
    invoke-virtual {v1, v2}, Lokio/v;->w(Lokio/s0;)Z

    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_1

    .line 37
    iget-object v1, p0, Lcoil3/disk/d;->s:Lcoil3/disk/d$e;

    .line 39
    iget-object v2, p0, Lcoil3/disk/d;->g:Lokio/s0;

    .line 41
    invoke-virtual {v1, v2}, Lokio/v;->q(Lokio/s0;)V

    .line 44
    goto :goto_0

    .line 45
    :catchall_0
    move-exception v1

    .line 46
    goto :goto_2

    .line 47
    :cond_1
    iget-object v1, p0, Lcoil3/disk/d;->s:Lcoil3/disk/d$e;

    .line 49
    iget-object v2, p0, Lcoil3/disk/d;->g:Lokio/s0;

    .line 51
    iget-object v3, p0, Lcoil3/disk/d;->e:Lokio/s0;

    .line 53
    invoke-virtual {v1, v2, v3}, Lokio/w;->g(Lokio/s0;Lokio/s0;)V

    .line 56
    :cond_2
    :goto_0
    iget-object v1, p0, Lcoil3/disk/d;->s:Lcoil3/disk/d$e;

    .line 58
    iget-object v2, p0, Lcoil3/disk/d;->e:Lokio/s0;

    .line 60
    invoke-virtual {v1, v2}, Lokio/v;->w(Lokio/s0;)Z

    .line 63
    move-result v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 64
    const/4 v2, 0x1

    .line 65
    if-eqz v1, :cond_3

    .line 67
    :try_start_2
    invoke-direct {p0}, Lcoil3/disk/d;->Q()V

    .line 70
    invoke-direct {p0}, Lcoil3/disk/d;->P()V

    .line 73
    iput-boolean v2, p0, Lcoil3/disk/d;->o:Z
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 75
    monitor-exit v0

    .line 76
    return-void

    .line 77
    :catch_0
    const/4 v1, 0x0

    .line 78
    :try_start_3
    invoke-direct {p0}, Lcoil3/disk/d;->y()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 81
    :try_start_4
    iput-boolean v1, p0, Lcoil3/disk/d;->p:Z

    .line 83
    goto :goto_1

    .line 84
    :catchall_1
    move-exception v2

    .line 85
    iput-boolean v1, p0, Lcoil3/disk/d;->p:Z

    .line 87
    throw v2

    .line 88
    :cond_3
    :goto_1
    invoke-direct {p0}, Lcoil3/disk/d;->b0()V

    .line 91
    iput-boolean v2, p0, Lcoil3/disk/d;->o:Z

    .line 93
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 95
    monitor-exit v0

    .line 96
    return-void

    .line 97
    :goto_2
    monitor-exit v0

    .line 98
    throw v1
.end method

.method public final T(Ljava/lang/String;)Z
    .locals 6
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcoil3/disk/d;->j:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-direct {p0}, Lcoil3/disk/d;->v()V

    .line 7
    invoke-direct {p0, p1}, Lcoil3/disk/d;->a0(Ljava/lang/String;)V

    .line 10
    invoke-virtual {p0}, Lcoil3/disk/d;->D()V

    .line 13
    iget-object v1, p0, Lcoil3/disk/d;->h:Ljava/util/Map;

    .line 15
    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lcoil3/disk/d$c;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    const/4 v1, 0x0

    .line 22
    if-nez p1, :cond_0

    .line 24
    monitor-exit v0

    .line 25
    return v1

    .line 26
    :cond_0
    :try_start_1
    invoke-direct {p0, p1}, Lcoil3/disk/d;->V(Lcoil3/disk/d$c;)Z

    .line 29
    iget-wide v2, p0, Lcoil3/disk/d;->k:J

    .line 31
    iget-wide v4, p0, Lcoil3/disk/d;->b:J

    .line 33
    cmp-long p1, v2, v4

    .line 35
    if-gtz p1, :cond_1

    .line 37
    iput-boolean v1, p0, Lcoil3/disk/d;->q:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    goto :goto_0

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    :goto_0
    monitor-exit v0

    .line 43
    const/4 p1, 0x1

    .line 44
    return p1

    .line 45
    :goto_1
    monitor-exit v0

    .line 46
    throw p1
.end method

.method public close()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lcoil3/disk/d;->j:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Lcoil3/disk/d;->o:Z

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eqz v1, :cond_3

    .line 9
    iget-boolean v1, p0, Lcoil3/disk/d;->p:Z

    .line 11
    if-eqz v1, :cond_0

    .line 13
    goto :goto_2

    .line 14
    :cond_0
    iget-object v1, p0, Lcoil3/disk/d;->h:Ljava/util/Map;

    .line 16
    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 19
    move-result-object v1

    .line 20
    const/4 v3, 0x0

    .line 21
    new-array v4, v3, [Lcoil3/disk/d$c;

    .line 23
    invoke-interface {v1, v4}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 26
    move-result-object v1

    .line 27
    check-cast v1, [Lcoil3/disk/d$c;

    .line 29
    array-length v4, v1

    .line 30
    :goto_0
    if-ge v3, v4, :cond_2

    .line 32
    aget-object v5, v1, v3

    .line 34
    invoke-virtual {v5}, Lcoil3/disk/d$c;->b()Lcoil3/disk/d$b;

    .line 37
    move-result-object v5

    .line 38
    if-eqz v5, :cond_1

    .line 40
    invoke-virtual {v5}, Lcoil3/disk/d$b;->e()V

    .line 43
    goto :goto_1

    .line 44
    :catchall_0
    move-exception v1

    .line 45
    goto :goto_3

    .line 46
    :cond_1
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 48
    goto :goto_0

    .line 49
    :cond_2
    invoke-direct {p0}, Lcoil3/disk/d;->Z()V

    .line 52
    iget-object v1, p0, Lcoil3/disk/d;->i:Lkotlinx/coroutines/r0;

    .line 54
    const/4 v3, 0x0

    .line 55
    invoke-static {v1, v3, v2, v3}, Lkotlinx/coroutines/s0;->f(Lkotlinx/coroutines/r0;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 58
    iget-object v1, p0, Lcoil3/disk/d;->m:Lokio/m;

    .line 60
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 63
    invoke-interface {v1}, Lokio/a1;->close()V

    .line 66
    iput-object v3, p0, Lcoil3/disk/d;->m:Lokio/m;

    .line 68
    iput-boolean v2, p0, Lcoil3/disk/d;->p:Z

    .line 70
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 72
    monitor-exit v0

    .line 73
    return-void

    .line 74
    :cond_3
    :goto_2
    :try_start_1
    iput-boolean v2, p0, Lcoil3/disk/d;->p:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 76
    monitor-exit v0

    .line 77
    return-void

    .line 78
    :goto_3
    monitor-exit v0

    .line 79
    throw v1
.end method

.method public final flush()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcoil3/disk/d;->j:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Lcoil3/disk/d;->o:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    if-nez v1, :cond_0

    .line 8
    monitor-exit v0

    .line 9
    return-void

    .line 10
    :cond_0
    :try_start_1
    invoke-direct {p0}, Lcoil3/disk/d;->v()V

    .line 13
    invoke-direct {p0}, Lcoil3/disk/d;->Z()V

    .line 16
    iget-object v1, p0, Lcoil3/disk/d;->m:Lokio/m;

    .line 18
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 21
    invoke-interface {v1}, Lokio/m;->flush()V

    .line 24
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    monitor-exit v0

    .line 27
    return-void

    .line 28
    :catchall_0
    move-exception v1

    .line 29
    monitor-exit v0

    .line 30
    throw v1
.end method

.method public final size()J
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcoil3/disk/d;->j:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Lcoil3/disk/d;->D()V

    .line 7
    iget-wide v1, p0, Lcoil3/disk/d;->k:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    monitor-exit v0

    .line 10
    return-wide v1

    .line 11
    :catchall_0
    move-exception v1

    .line 12
    monitor-exit v0

    .line 13
    throw v1
.end method

.method public final z(Ljava/lang/String;)Lcoil3/disk/d$b;
    .locals 5
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcoil3/disk/d;->j:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-direct {p0}, Lcoil3/disk/d;->v()V

    .line 7
    invoke-direct {p0, p1}, Lcoil3/disk/d;->a0(Ljava/lang/String;)V

    .line 10
    invoke-virtual {p0}, Lcoil3/disk/d;->D()V

    .line 13
    iget-object v1, p0, Lcoil3/disk/d;->h:Ljava/util/Map;

    .line 15
    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lcoil3/disk/d$c;

    .line 21
    const/4 v2, 0x0

    .line 22
    if-eqz v1, :cond_0

    .line 24
    invoke-virtual {v1}, Lcoil3/disk/d$c;->b()Lcoil3/disk/d$b;

    .line 27
    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    goto :goto_2

    .line 31
    :cond_0
    move-object v3, v2

    .line 32
    :goto_0
    if-eqz v3, :cond_1

    .line 34
    monitor-exit v0

    .line 35
    return-object v2

    .line 36
    :cond_1
    if-eqz v1, :cond_2

    .line 38
    :try_start_1
    invoke-virtual {v1}, Lcoil3/disk/d$c;->f()I

    .line 41
    move-result v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    if-eqz v3, :cond_2

    .line 44
    monitor-exit v0

    .line 45
    return-object v2

    .line 46
    :cond_2
    :try_start_2
    iget-boolean v3, p0, Lcoil3/disk/d;->q:Z

    .line 48
    if-nez v3, :cond_6

    .line 50
    iget-boolean v3, p0, Lcoil3/disk/d;->r:Z

    .line 52
    if-eqz v3, :cond_3

    .line 54
    goto :goto_1

    .line 55
    :cond_3
    iget-object v3, p0, Lcoil3/disk/d;->m:Lokio/m;

    .line 57
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 60
    const-string v4, "DIRTY"

    .line 62
    invoke-interface {v3, v4}, Lokio/m;->i3(Ljava/lang/String;)Lokio/m;

    .line 65
    const/16 v4, 0x20

    .line 67
    invoke-interface {v3, v4}, Lokio/m;->writeByte(I)Lokio/m;

    .line 70
    invoke-interface {v3, p1}, Lokio/m;->i3(Ljava/lang/String;)Lokio/m;

    .line 73
    const/16 v4, 0xa

    .line 75
    invoke-interface {v3, v4}, Lokio/m;->writeByte(I)Lokio/m;

    .line 78
    invoke-interface {v3}, Lokio/m;->flush()V

    .line 81
    iget-boolean v3, p0, Lcoil3/disk/d;->n:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 83
    if-eqz v3, :cond_4

    .line 85
    monitor-exit v0

    .line 86
    return-object v2

    .line 87
    :cond_4
    if-nez v1, :cond_5

    .line 89
    :try_start_3
    new-instance v1, Lcoil3/disk/d$c;

    .line 91
    invoke-direct {v1, p0, p1}, Lcoil3/disk/d$c;-><init>(Lcoil3/disk/d;Ljava/lang/String;)V

    .line 94
    iget-object v2, p0, Lcoil3/disk/d;->h:Ljava/util/Map;

    .line 96
    invoke-interface {v2, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    :cond_5
    new-instance p1, Lcoil3/disk/d$b;

    .line 101
    invoke-direct {p1, p0, v1}, Lcoil3/disk/d$b;-><init>(Lcoil3/disk/d;Lcoil3/disk/d$c;)V

    .line 104
    invoke-virtual {v1, p1}, Lcoil3/disk/d$c;->i(Lcoil3/disk/d$b;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 107
    monitor-exit v0

    .line 108
    return-object p1

    .line 109
    :cond_6
    :goto_1
    :try_start_4
    invoke-direct {p0}, Lcoil3/disk/d;->K()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 112
    monitor-exit v0

    .line 113
    return-object v2

    .line 114
    :goto_2
    monitor-exit v0

    .line 115
    throw p1
.end method
