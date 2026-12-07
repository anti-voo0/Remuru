.class public abstract Landroidx/paging/r2;
.super Ljava/util/AbstractList;
.source "PagedList.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/paging/r2$a;,
        Landroidx/paging/r2$b;,
        Landroidx/paging/r2$c;,
        Landroidx/paging/r2$d;,
        Landroidx/paging/r2$e;,
        Landroidx/paging/r2$f;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/AbstractList<",
        "TT;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPagedList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagedList.kt\nandroidx/paging/PagedList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1235:1\n1869#2,2:1236\n1869#2,2:1238\n1869#2,2:1240\n*S KotlinDebug\n*F\n+ 1 PagedList.kt\nandroidx/paging/PagedList\n*L\n1180#1:1236,2\n1186#1:1238,2\n1192#1:1240,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Deprecated;
    message = "PagedList is deprecated and has been replaced by PagingData"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010 \n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\'\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u000b\n\u0002\u0008\n\u0008\'\u0018\u0000 z*\u0008\u0008\u0000\u0010\u0002*\u00020\u00012\u0008\u0012\u0004\u0012\u00028\u00000\u0003:\u0006PHLTDXBA\u0008\u0000\u0012\u0010\u0010\u0005\u001a\u000c\u0012\u0002\u0008\u0003\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0010H\u0007\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0007\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J)\u0010\u001b\u001a\u00020\u00192\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0016H\'\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0013H\'\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0019H&\u00a2\u0006\u0004\u0008 \u0010!J\u001f\u0010$\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u0018H\u0017\u00a2\u0006\u0004\u0008$\u0010%J\u000f\u0010&\u001a\u00020\u0019H\u0016\u00a2\u0006\u0004\u0008&\u0010!J\u0019\u0010)\u001a\u00020\u00192\u0008\u0010(\u001a\u0004\u0018\u00010\'H\u0007\u00a2\u0006\u0004\u0008)\u0010*J\u001f\u0010-\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u00172\u0006\u0010,\u001a\u00020\u0018H\u0000\u00a2\u0006\u0004\u0008-\u0010%J\u001a\u0010.\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u001d\u001a\u00020\u0013H\u0096\u0002\u00a2\u0006\u0004\u0008.\u0010/J\u0015\u00100\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0013\u00a2\u0006\u0004\u00080\u0010\u001fJ\u0013\u00102\u001a\u0008\u0012\u0004\u0012\u00028\u000001\u00a2\u0006\u0004\u00082\u00103J\'\u00105\u001a\u00020\u00192\u0018\u00104\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0016\u00a2\u0006\u0004\u00085\u0010\u001cJ\'\u00106\u001a\u00020\u00192\u0018\u00104\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0016\u00a2\u0006\u0004\u00086\u0010\u001cJ\'\u00109\u001a\u00020\u00192\u000e\u00107\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001012\u0006\u0010\u001a\u001a\u000208H\u0007\u00a2\u0006\u0004\u00089\u0010:J\u0015\u0010;\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u000208\u00a2\u0006\u0004\u0008;\u0010<J\u0015\u0010=\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u000208\u00a2\u0006\u0004\u0008=\u0010<J\u001f\u0010@\u001a\u00020\u00192\u0006\u0010>\u001a\u00020\u00132\u0006\u0010?\u001a\u00020\u0013H\u0000\u00a2\u0006\u0004\u0008@\u0010AJ\u001f\u0010B\u001a\u00020\u00192\u0006\u0010>\u001a\u00020\u00132\u0006\u0010?\u001a\u00020\u0013H\u0007\u00a2\u0006\u0004\u0008B\u0010AJ\u001f\u0010C\u001a\u00020\u00192\u0006\u0010>\u001a\u00020\u00132\u0006\u0010?\u001a\u00020\u0013H\u0007\u00a2\u0006\u0004\u0008C\u0010AR$\u0010\u0005\u001a\u000c\u0012\u0002\u0008\u0003\u0012\u0004\u0012\u00028\u00000\u00048\u0017X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008D\u0010E\u001a\u0004\u0008F\u0010GR\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008H\u0010I\u001a\u0004\u0008J\u0010KR\u001a\u0010\t\u001a\u00020\u00088\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008L\u0010M\u001a\u0004\u0008N\u0010OR \u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00028\u00000\n8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008P\u0010Q\u001a\u0004\u0008R\u0010SR\u0017\u0010\r\u001a\u00020\u000c8\u0006\u00a2\u0006\u000c\n\u0004\u0008T\u0010U\u001a\u0004\u0008V\u0010WR$\u0010(\u001a\u0004\u0018\u00010\'8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008X\u0010Y\u001a\u0004\u0008Z\u0010[\"\u0004\u0008\\\u0010*R\u001a\u0010_\u001a\u00020\u00138\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008]\u0010-\u001a\u0004\u0008^\u0010\u0015R \u0010d\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u0002080a0`8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008b\u0010cR2\u0010f\u001a \u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00160a0`8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008e\u0010cR$\u0010k\u001a\u000c\u0012\u0002\u0008\u0003\u0012\u0004\u0012\u00028\u00000g8FX\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u0008j\u0010!\u001a\u0004\u0008h\u0010iR\u0014\u0010m\u001a\u00020\u00138VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008l\u0010\u0015R\u0016\u0010p\u001a\u0004\u0018\u00010\u00018&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008n\u0010oR\u0014\u0010t\u001a\u00020q8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008r\u0010sR\u0011\u0010u\u001a\u00020\u00138F\u00a2\u0006\u0006\u001a\u0004\u0008\u0002\u0010\u0015R\u0014\u0010w\u001a\u00020q8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008v\u0010sR\u0011\u0010y\u001a\u00020\u00138F\u00a2\u0006\u0006\u001a\u0004\u0008x\u0010\u0015\u00a8\u0006{"
    }
    d2 = {
        "Landroidx/paging/r2;",
        "",
        "T",
        "Ljava/util/AbstractList;",
        "Landroidx/paging/w3;",
        "pagingSource",
        "Lkotlinx/coroutines/r0;",
        "coroutineScope",
        "Lkotlinx/coroutines/m0;",
        "notifyDispatcher",
        "Landroidx/paging/a3;",
        "storage",
        "Landroidx/paging/r2$e;",
        "config",
        "<init>",
        "(Landroidx/paging/w3;Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m0;Landroidx/paging/a3;Landroidx/paging/r2$e;)V",
        "Landroidx/paging/a4;",
        "Y",
        "()Landroidx/paging/a4;",
        "",
        "l0",
        "()I",
        "Lkotlin/Function2;",
        "Landroidx/paging/r1;",
        "Landroidx/paging/o1;",
        "",
        "callback",
        "G",
        "(Lkotlin/jvm/functions/Function2;)V",
        "index",
        "n0",
        "(I)V",
        "F",
        "()V",
        "loadType",
        "loadState",
        "y0",
        "(Landroidx/paging/r1;Landroidx/paging/o1;)V",
        "x0",
        "Ljava/lang/Runnable;",
        "refreshRetryCallback",
        "A0",
        "(Ljava/lang/Runnable;)V",
        "type",
        "state",
        "I",
        "get",
        "(I)Ljava/lang/Object;",
        "m0",
        "",
        "B0",
        "()Ljava/util/List;",
        "listener",
        "z",
        "v0",
        "previousSnapshot",
        "Landroidx/paging/r2$c;",
        "w",
        "(Ljava/util/List;Landroidx/paging/r2$c;)V",
        "t",
        "(Landroidx/paging/r2$c;)V",
        "s0",
        "position",
        "count",
        "p0",
        "(II)V",
        "o0",
        "q0",
        "a",
        "Landroidx/paging/w3;",
        "X",
        "()Landroidx/paging/w3;",
        "b",
        "Lkotlinx/coroutines/r0;",
        "M",
        "()Lkotlinx/coroutines/r0;",
        "c",
        "Lkotlinx/coroutines/m0;",
        "U",
        "()Lkotlinx/coroutines/m0;",
        "d",
        "Landroidx/paging/a3;",
        "h0",
        "()Landroidx/paging/a3;",
        "e",
        "Landroidx/paging/r2$e;",
        "J",
        "()Landroidx/paging/r2$e;",
        "f",
        "Ljava/lang/Runnable;",
        "c0",
        "()Ljava/lang/Runnable;",
        "z0",
        "g",
        "e0",
        "requiredRemainder",
        "",
        "Ljava/lang/ref/WeakReference;",
        "h",
        "Ljava/util/List;",
        "callbacks",
        "i",
        "loadStateListeners",
        "Landroidx/paging/d0;",
        "O",
        "()Landroidx/paging/d0;",
        "Q",
        "dataSource",
        "f0",
        "size",
        "S",
        "()Ljava/lang/Object;",
        "lastKey",
        "",
        "i0",
        "()Z",
        "isDetached",
        "loadedCount",
        "j0",
        "isImmutable",
        "a0",
        "positionOffset",
        "j",
        "paging-common"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nPagedList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagedList.kt\nandroidx/paging/PagedList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1235:1\n1869#2,2:1236\n1869#2,2:1238\n1869#2,2:1240\n*S KotlinDebug\n*F\n+ 1 PagedList.kt\nandroidx/paging/PagedList\n*L\n1180#1:1236,2\n1186#1:1238,2\n1192#1:1240,2\n*E\n"
    }
.end annotation


# static fields
.field public static final j:Landroidx/paging/r2$d;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Landroidx/paging/w3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/w3<",
            "*TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lkotlinx/coroutines/r0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Lkotlinx/coroutines/m0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/paging/a3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/a3<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/paging/r2$e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private f:Ljava/lang/Runnable;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final g:I

.field private final h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/ref/WeakReference<",
            "Landroidx/paging/r2$c;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/ref/WeakReference<",
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/paging/r1;",
            "Landroidx/paging/o1;",
            "Lkotlin/Unit;",
            ">;>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/paging/r2$d;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/paging/r2;->j:Landroidx/paging/r2$d;

    .line 8
    return-void
.end method

.method public constructor <init>(Landroidx/paging/w3;Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m0;Landroidx/paging/a3;Landroidx/paging/r2$e;)V
    .locals 1
    .param p1    # Landroidx/paging/w3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlinx/coroutines/r0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlinx/coroutines/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/paging/a3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/paging/r2$e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/w3<",
            "*TT;>;",
            "Lkotlinx/coroutines/r0;",
            "Lkotlinx/coroutines/m0;",
            "Landroidx/paging/a3<",
            "TT;>;",
            "Landroidx/paging/r2$e;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "pagingSource"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "coroutineScope"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "notifyDispatcher"

    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const-string v0, "storage"

    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    const-string v0, "config"

    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    invoke-direct {p0}, Ljava/util/AbstractList;-><init>()V

    .line 29
    iput-object p1, p0, Landroidx/paging/r2;->a:Landroidx/paging/w3;

    .line 31
    iput-object p2, p0, Landroidx/paging/r2;->b:Lkotlinx/coroutines/r0;

    .line 33
    iput-object p3, p0, Landroidx/paging/r2;->c:Lkotlinx/coroutines/m0;

    .line 35
    iput-object p4, p0, Landroidx/paging/r2;->d:Landroidx/paging/a3;

    .line 37
    iput-object p5, p0, Landroidx/paging/r2;->e:Landroidx/paging/r2$e;

    .line 39
    iget p1, p5, Landroidx/paging/r2$e;->b:I

    .line 41
    mul-int/lit8 p1, p1, 0x2

    .line 43
    iget p2, p5, Landroidx/paging/r2$e;->a:I

    .line 45
    add-int/2addr p1, p2

    .line 46
    iput p1, p0, Landroidx/paging/r2;->g:I

    .line 48
    new-instance p1, Ljava/util/ArrayList;

    .line 50
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 53
    iput-object p1, p0, Landroidx/paging/r2;->h:Ljava/util/List;

    .line 55
    new-instance p1, Ljava/util/ArrayList;

    .line 57
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 60
    iput-object p1, p0, Landroidx/paging/r2;->i:Ljava/util/List;

    .line 62
    return-void
.end method

.method private static final B(Ljava/lang/ref/WeakReference;)Z
    .locals 1

    .prologue
    .line 1
    const-string v0, "it"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 9
    move-result-object p0

    .line 10
    if-nez p0, :cond_0

    .line 12
    const/4 p0, 0x1

    .line 13
    return p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0
.end method

.method public static final E(Landroidx/paging/w3;Landroidx/paging/w3$b$c;Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m0;Lkotlinx/coroutines/m0;Landroidx/paging/r2$a;Landroidx/paging/r2$e;Ljava/lang/Object;)Landroidx/paging/r2;
    .locals 9
    .param p0    # Landroidx/paging/w3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/paging/w3$b$c;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Lkotlinx/coroutines/r0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlinx/coroutines/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlinx/coroutines/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/paging/r2$a;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/paging/r2$e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/paging/w3<",
            "TK;TT;>;",
            "Landroidx/paging/w3$b$c<",
            "TK;TT;>;",
            "Lkotlinx/coroutines/r0;",
            "Lkotlinx/coroutines/m0;",
            "Lkotlinx/coroutines/m0;",
            "Landroidx/paging/r2$a<",
            "TT;>;",
            "Landroidx/paging/r2$e;",
            "TK;)",
            "Landroidx/paging/r2<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/paging/r2;->j:Landroidx/paging/r2$d;

    .line 3
    move-object v1, p0

    .line 4
    move-object v2, p1

    .line 5
    move-object v3, p2

    .line 6
    move-object v4, p3

    .line 7
    move-object v5, p4

    .line 8
    move-object v6, p5

    .line 9
    move-object v7, p6

    .line 10
    move-object/from16 v8, p7

    .line 12
    invoke-virtual/range {v0 .. v8}, Landroidx/paging/r2$d;->a(Landroidx/paging/w3;Landroidx/paging/w3$b$c;Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m0;Lkotlinx/coroutines/m0;Landroidx/paging/r2$a;Landroidx/paging/r2$e;Ljava/lang/Object;)Landroidx/paging/r2;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static synthetic Q()V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        message = "DataSource is deprecated and has been replaced by PagingSource. PagedList offers indirect ways of controlling fetch (\'loadAround()\', \'retry()\') so that you should not need to access the DataSource/PagingSource."
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic m(Ljava/lang/ref/WeakReference;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/paging/r2;->x(Ljava/lang/ref/WeakReference;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic n(Landroidx/paging/r2$c;Ljava/lang/ref/WeakReference;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/paging/r2;->u0(Landroidx/paging/r2$c;Ljava/lang/ref/WeakReference;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic o(Lkotlin/jvm/functions/Function2;Ljava/lang/ref/WeakReference;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/paging/r2;->w0(Lkotlin/jvm/functions/Function2;Ljava/lang/ref/WeakReference;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic q(Ljava/lang/ref/WeakReference;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/paging/r2;->B(Ljava/lang/ref/WeakReference;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic s(Landroidx/paging/r2;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/paging/r2;->i:Ljava/util/List;

    .line 3
    return-object p0
.end method

.method private static final u0(Landroidx/paging/r2$c;Ljava/lang/ref/WeakReference;)Z
    .locals 1

    .prologue
    .line 1
    const-string v0, "it"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_1

    .line 12
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 15
    move-result-object p1

    .line 16
    if-ne p1, p0, :cond_0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0

    .line 21
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 22
    return p0
.end method

.method private static final w0(Lkotlin/jvm/functions/Function2;Ljava/lang/ref/WeakReference;)Z
    .locals 1

    .prologue
    .line 1
    const-string v0, "it"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_1

    .line 12
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 15
    move-result-object p1

    .line 16
    if-ne p1, p0, :cond_0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0

    .line 21
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 22
    return p0
.end method

.method private static final x(Ljava/lang/ref/WeakReference;)Z
    .locals 1

    .prologue
    .line 1
    const-string v0, "it"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 9
    move-result-object p0

    .line 10
    if-nez p0, :cond_0

    .line 12
    const/4 p0, 0x1

    .line 13
    return p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0
.end method


# virtual methods
.method public final A0(Ljava/lang/Runnable;)V
    .locals 0
    .param p1    # Ljava/lang/Runnable;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/paging/r2;->f:Ljava/lang/Runnable;

    .line 3
    return-void
.end method

.method public final B0()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/paging/r2;->j0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance v0, Landroidx/paging/e5;

    .line 10
    invoke-direct {v0, p0}, Landroidx/paging/e5;-><init>(Landroidx/paging/r2;)V

    .line 13
    return-object v0
.end method

.method public abstract F()V
.end method

.method public abstract G(Lkotlin/jvm/functions/Function2;)V
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/paging/r1;",
            "-",
            "Landroidx/paging/o1;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation
.end method

.method public final I(Landroidx/paging/r1;Landroidx/paging/o1;)V
    .locals 7
    .param p1    # Landroidx/paging/r1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/paging/o1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "type"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "state"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    iget-object v1, p0, Landroidx/paging/r2;->b:Lkotlinx/coroutines/r0;

    .line 13
    iget-object v2, p0, Landroidx/paging/r2;->c:Lkotlinx/coroutines/m0;

    .line 15
    new-instance v4, Landroidx/paging/r2$g;

    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-direct {v4, p0, p1, p2, v0}, Landroidx/paging/r2$g;-><init>(Landroidx/paging/r2;Landroidx/paging/r1;Landroidx/paging/o1;Lkotlin/coroutines/Continuation;)V

    .line 21
    const/4 v5, 0x2

    .line 22
    const/4 v6, 0x0

    .line 23
    const/4 v3, 0x0

    .line 24
    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 27
    return-void
.end method

.method public final J()Landroidx/paging/r2$e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/r2;->e:Landroidx/paging/r2$e;

    .line 3
    return-object v0
.end method

.method public final M()Lkotlinx/coroutines/r0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/r2;->b:Lkotlinx/coroutines/r0;

    .line 3
    return-object v0
.end method

.method public final O()Landroidx/paging/d0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/paging/d0<",
            "*TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/paging/r2;->X()Landroidx/paging/w3;

    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Landroidx/paging/i1;

    .line 7
    if-eqz v1, :cond_0

    .line 9
    check-cast v0, Landroidx/paging/i1;

    .line 11
    invoke-virtual {v0}, Landroidx/paging/i1;->o()Landroidx/paging/d0;

    .line 14
    move-result-object v0

    .line 15
    const-string v1, "null cannot be cast to non-null type androidx.paging.DataSource<*, T of androidx.paging.PagedList>"

    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    return-object v0

    .line 21
    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 23
    new-instance v2, Ljava/lang/StringBuilder;

    .line 25
    const-string v3, "Attempt to access dataSource on a PagedList that was instantiated with a "

    .line 27
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 30
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    const-string v0, " instead of a DataSource"

    .line 43
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    move-result-object v0

    .line 50
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    throw v1
.end method

.method public abstract S()Ljava/lang/Object;
    .annotation build Lqd/m;
    .end annotation
.end method

.method public final T()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/r2;->d:Landroidx/paging/a3;

    .line 3
    invoke-virtual {v0}, Landroidx/paging/a3;->b()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final U()Lkotlinx/coroutines/m0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/r2;->c:Lkotlinx/coroutines/m0;

    .line 3
    return-object v0
.end method

.method public X()Landroidx/paging/w3;
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/paging/w3<",
            "*TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/r2;->a:Landroidx/paging/w3;

    .line 3
    return-object v0
.end method

.method public final Y()Landroidx/paging/a4;
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/paging/a4<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/r2;->d:Landroidx/paging/a3;

    .line 3
    return-object v0
.end method

.method public final a0()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/r2;->d:Landroidx/paging/a3;

    .line 3
    invoke-virtual {v0}, Landroidx/paging/a3;->t()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final c0()Ljava/lang/Runnable;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/r2;->f:Ljava/lang/Runnable;

    .line 3
    return-object v0
.end method

.method public final e0()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/paging/r2;->g:I

    .line 3
    return v0
.end method

.method public f0()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/r2;->d:Landroidx/paging/a3;

    .line 3
    invoke-virtual {v0}, Landroidx/paging/a3;->m()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public get(I)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TT;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/r2;->d:Landroidx/paging/a3;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/paging/a3;->get(I)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final h0()Landroidx/paging/a3;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/paging/a3<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/r2;->d:Landroidx/paging/a3;

    .line 3
    return-object v0
.end method

.method public abstract i0()Z
.end method

.method public j0()Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/paging/r2;->i0()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public final l0()I
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/r2;->d:Landroidx/paging/a3;

    .line 3
    invoke-virtual {v0}, Landroidx/paging/a3;->o()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final m0(I)V
    .locals 3

    .prologue
    .line 1
    if-ltz p1, :cond_0

    .line 3
    invoke-virtual {p0}, Landroidx/paging/r2;->f0()I

    .line 6
    move-result v0

    .line 7
    if-ge p1, v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/paging/r2;->d:Landroidx/paging/a3;

    .line 11
    invoke-virtual {v0, p1}, Landroidx/paging/a3;->O(I)V

    .line 14
    invoke-virtual {p0, p1}, Landroidx/paging/r2;->n0(I)V

    .line 17
    return-void

    .line 18
    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 20
    const-string v1, "Index: "

    .line 22
    const-string v2, ", Size: "

    .line 24
    invoke-static {v1, p1, v2}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p0}, Landroidx/paging/r2;->f0()I

    .line 31
    move-result v1

    .line 32
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 35
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    move-result-object p1

    .line 39
    invoke-direct {v0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 42
    throw v0
.end method

.method public abstract n0(I)V
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY:Landroidx/annotation/c1$a;
        }
    .end annotation
.end method

.method public final o0(II)V
    .locals 2
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    if-nez p2, :cond_0

    .line 3
    goto :goto_1

    .line 4
    :cond_0
    iget-object v0, p0, Landroidx/paging/r2;->h:Ljava/util/List;

    .line 6
    check-cast v0, Ljava/lang/Iterable;

    .line 8
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->c5(Ljava/lang/Iterable;)Ljava/util/List;

    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/lang/Iterable;

    .line 14
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 17
    move-result-object v0

    .line 18
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_2

    .line 24
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Ljava/lang/ref/WeakReference;

    .line 30
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Landroidx/paging/r2$c;

    .line 36
    if-eqz v1, :cond_1

    .line 38
    invoke-virtual {v1, p1, p2}, Landroidx/paging/r2$c;->a(II)V

    .line 41
    goto :goto_0

    .line 42
    :cond_2
    :goto_1
    return-void
.end method

.method public final p0(II)V
    .locals 2

    .prologue
    .line 1
    if-nez p2, :cond_0

    .line 3
    goto :goto_1

    .line 4
    :cond_0
    iget-object v0, p0, Landroidx/paging/r2;->h:Ljava/util/List;

    .line 6
    check-cast v0, Ljava/lang/Iterable;

    .line 8
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->c5(Ljava/lang/Iterable;)Ljava/util/List;

    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/lang/Iterable;

    .line 14
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 17
    move-result-object v0

    .line 18
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_2

    .line 24
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Ljava/lang/ref/WeakReference;

    .line 30
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Landroidx/paging/r2$c;

    .line 36
    if-eqz v1, :cond_1

    .line 38
    invoke-virtual {v1, p1, p2}, Landroidx/paging/r2$c;->b(II)V

    .line 41
    goto :goto_0

    .line 42
    :cond_2
    :goto_1
    return-void
.end method

.method public final q0(II)V
    .locals 2
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    if-nez p2, :cond_0

    .line 3
    goto :goto_1

    .line 4
    :cond_0
    iget-object v0, p0, Landroidx/paging/r2;->h:Ljava/util/List;

    .line 6
    check-cast v0, Ljava/lang/Iterable;

    .line 8
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->c5(Ljava/lang/Iterable;)Ljava/util/List;

    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/lang/Iterable;

    .line 14
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 17
    move-result-object v0

    .line 18
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_2

    .line 24
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Ljava/lang/ref/WeakReference;

    .line 30
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Landroidx/paging/r2$c;

    .line 36
    if-eqz v1, :cond_1

    .line 38
    invoke-virtual {v1, p1, p2}, Landroidx/paging/r2$c;->c(II)V

    .line 41
    goto :goto_0

    .line 42
    :cond_2
    :goto_1
    return-void
.end method

.method public bridge r0(I)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Ljava/util/AbstractList;->remove(I)Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final bridge remove(I)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TT;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/paging/r2;->r0(I)Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final s0(Landroidx/paging/r2$c;)V
    .locals 2
    .param p1    # Landroidx/paging/r2$c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "callback"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/paging/r2;->h:Ljava/util/List;

    .line 8
    new-instance v1, Landroidx/paging/p2;

    .line 10
    invoke-direct {v1, p1}, Landroidx/paging/p2;-><init>(Landroidx/paging/r2$c;)V

    .line 13
    invoke-static {v0, v1}, Lkotlin/collections/CollectionsKt;->N0(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Z

    .line 16
    return-void
.end method

.method public final bridge size()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/paging/r2;->f0()I

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public final t(Landroidx/paging/r2$c;)V
    .locals 2
    .param p1    # Landroidx/paging/r2$c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "callback"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/paging/r2;->h:Ljava/util/List;

    .line 8
    new-instance v1, Landroidx/paging/q2;

    .line 10
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 13
    invoke-static {v0, v1}, Lkotlin/collections/CollectionsKt;->N0(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Z

    .line 16
    iget-object v0, p0, Landroidx/paging/r2;->h:Ljava/util/List;

    .line 18
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 20
    invoke-direct {v1, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 23
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 26
    return-void
.end method

.method public final v0(Lkotlin/jvm/functions/Function2;)V
    .locals 2
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/paging/r1;",
            "-",
            "Landroidx/paging/o1;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "listener"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/paging/r2;->i:Ljava/util/List;

    .line 8
    new-instance v1, Landroidx/paging/o2;

    .line 10
    invoke-direct {v1, p1}, Landroidx/paging/o2;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 13
    invoke-static {v0, v1}, Lkotlin/collections/CollectionsKt;->N0(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Z

    .line 16
    return-void
.end method

.method public final w(Ljava/util/List;Landroidx/paging/r2$c;)V
    .locals 2
    .param p1    # Ljava/util/List;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/paging/r2$c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+TT;>;",
            "Landroidx/paging/r2$c;",
            ")V"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "Dispatching a diff since snapshot created is behavior that can be instead tracked by attaching a Callback to the PagedList that is mutating, and tracking changes since calling PagedList.snapshot()."
    .end annotation

    .prologue
    .line 1
    const-string v0, "callback"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    if-eqz p1, :cond_0

    .line 8
    if-eq p1, p0, :cond_0

    .line 10
    sget-object v0, Landroidx/paging/r2;->j:Landroidx/paging/r2$d;

    .line 12
    invoke-virtual {p0}, Landroidx/paging/r2;->f0()I

    .line 15
    move-result v1

    .line 16
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 19
    move-result p1

    .line 20
    invoke-virtual {v0, v1, p1, p2}, Landroidx/paging/r2$d;->b(IILandroidx/paging/r2$c;)V

    .line 23
    :cond_0
    invoke-virtual {p0, p2}, Landroidx/paging/r2;->t(Landroidx/paging/r2$c;)V

    .line 26
    return-void
.end method

.method public x0()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public y0(Landroidx/paging/r1;Landroidx/paging/o1;)V
    .locals 1
    .param p1    # Landroidx/paging/r1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/paging/o1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "loadType"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string p1, "loadState"

    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    return-void
.end method

.method public final z(Lkotlin/jvm/functions/Function2;)V
    .locals 2
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/paging/r1;",
            "-",
            "Landroidx/paging/o1;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "listener"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/paging/r2;->i:Ljava/util/List;

    .line 8
    new-instance v1, Landroidx/paging/n2;

    .line 10
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 13
    invoke-static {v0, v1}, Lkotlin/collections/CollectionsKt;->N0(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Z

    .line 16
    iget-object v0, p0, Landroidx/paging/r2;->i:Ljava/util/List;

    .line 18
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 20
    invoke-direct {v1, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 23
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 26
    invoke-virtual {p0, p1}, Landroidx/paging/r2;->G(Lkotlin/jvm/functions/Function2;)V

    .line 29
    return-void
.end method

.method public final z0(Ljava/lang/Runnable;)V
    .locals 0
    .param p1    # Ljava/lang/Runnable;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/paging/r2;->f:Ljava/lang/Runnable;

    .line 3
    return-void
.end method
