.class public final Landroidx/room/coroutines/h;
.super Ljava/lang/Object;
.source "ConnectionPoolImpl.kt"

# interfaces
.implements Landroidx/room/coroutines/c;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nConnectionPoolImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/ConnectionPoolImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,624:1\n1#2:625\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u000e\u0008\u0000\u0018\u00002\u00020\u0001B!\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tB1\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\u000cJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016JB\u0010\u001d\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u00172\u0006\u0010\u0013\u001a\u00020\u00122\"\u0010\u001c\u001a\u001e\u0008\u0001\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0018H\u0096@\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008!\u0010\"R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008$\u0010%R\u0014\u0010(\u001a\u00020#8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\'\u0010%R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008*\u0010+R$\u00101\u001a\u0012\u0012\u0004\u0012\u00020\r0-j\u0008\u0012\u0004\u0012\u00020\r`.8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008/\u00100R\u0016\u00104\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00082\u00103R\"\u0010<\u001a\u0002058\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u00086\u00107\u001a\u0004\u00088\u00109\"\u0004\u0008:\u0010;R\"\u0010B\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0010\u0010=\u001a\u0004\u0008>\u0010?\"\u0004\u0008@\u0010A\u00a8\u0006C"
    }
    d2 = {
        "Landroidx/room/coroutines/h;",
        "Landroidx/room/coroutines/c;",
        "Lu3/d;",
        "driver",
        "",
        "fileName",
        "",
        "preparedStatementCacheSize",
        "<init>",
        "(Lu3/d;Ljava/lang/String;I)V",
        "maxNumOfReaders",
        "maxNumOfWriters",
        "(Lu3/d;Ljava/lang/String;III)V",
        "Landroidx/room/coroutines/r;",
        "connection",
        "Lkotlin/coroutines/CoroutineContext;",
        "h",
        "(Landroidx/room/coroutines/r;)Lkotlin/coroutines/CoroutineContext;",
        "",
        "isReadOnly",
        "",
        "o",
        "(Z)V",
        "R",
        "Lkotlin/Function2;",
        "Landroidx/room/v2;",
        "Lkotlin/coroutines/Continuation;",
        "",
        "block",
        "Q2",
        "(ZLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "close",
        "()V",
        "a",
        "Lu3/d;",
        "Landroidx/room/coroutines/q;",
        "b",
        "Landroidx/room/coroutines/q;",
        "readers",
        "c",
        "writers",
        "Landroidx/room/coroutines/b;",
        "d",
        "Landroidx/room/coroutines/b;",
        "connectionElementKey",
        "Ljava/lang/ThreadLocal;",
        "Landroidx/room/concurrent/ThreadLocal;",
        "e",
        "Ljava/lang/ThreadLocal;",
        "connectionThreadLocal",
        "f",
        "Z",
        "isClosed",
        "Lkotlin/time/Duration;",
        "g",
        "J",
        "k",
        "()J",
        "r",
        "(J)V",
        "timeout",
        "I",
        "i",
        "()I",
        "p",
        "(I)V",
        "onTimeout",
        "room-runtime"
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
        "SMAP\nConnectionPoolImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/ConnectionPoolImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,624:1\n1#2:625\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Lu3/d;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/room/coroutines/q;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/room/coroutines/q;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/room/coroutines/b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Ljava/lang/ThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ThreadLocal<",
            "Landroidx/room/coroutines/r;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private volatile f:Z

.field private g:J

.field private h:I


# direct methods
.method public constructor <init>(Lu3/d;Ljava/lang/String;I)V
    .locals 2
    .param p1    # Lu3/d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    const-string v0, "driver"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fileName"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Landroidx/room/coroutines/b;

    invoke-direct {v0}, Landroidx/room/coroutines/b;-><init>()V

    iput-object v0, p0, Landroidx/room/coroutines/h;->d:Landroidx/room/coroutines/b;

    .line 3
    new-instance v0, Ljava/lang/ThreadLocal;

    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    iput-object v0, p0, Landroidx/room/coroutines/h;->e:Ljava/lang/ThreadLocal;

    .line 4
    sget-object v0, Lkotlin/time/Duration;->b:Lkotlin/time/Duration$Companion;

    const/16 v0, 0x1e

    sget-object v1, Lkotlin/time/DurationUnit;->SECONDS:Lkotlin/time/DurationUnit;

    invoke-static {v0, v1}, Lkotlin/time/DurationKt;->w(ILkotlin/time/DurationUnit;)J

    move-result-wide v0

    iput-wide v0, p0, Landroidx/room/coroutines/h;->g:J

    const/4 v0, 0x2

    .line 5
    iput v0, p0, Landroidx/room/coroutines/h;->h:I

    .line 6
    iput-object p1, p0, Landroidx/room/coroutines/h;->a:Lu3/d;

    .line 7
    new-instance v0, Landroidx/room/coroutines/q;

    .line 8
    new-instance v1, Landroidx/room/coroutines/g;

    invoke-direct {v1, p1, p2}, Landroidx/room/coroutines/g;-><init>(Lu3/d;Ljava/lang/String;)V

    const/4 p1, 0x1

    .line 9
    invoke-direct {v0, p1, v1, p3}, Landroidx/room/coroutines/q;-><init>(ILkotlin/jvm/functions/Function0;I)V

    .line 10
    iput-object v0, p0, Landroidx/room/coroutines/h;->b:Landroidx/room/coroutines/q;

    .line 11
    iput-object v0, p0, Landroidx/room/coroutines/h;->c:Landroidx/room/coroutines/q;

    return-void
.end method

.method public constructor <init>(Lu3/d;Ljava/lang/String;III)V
    .locals 2
    .param p1    # Lu3/d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    const-string v0, "driver"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fileName"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    new-instance v0, Landroidx/room/coroutines/b;

    invoke-direct {v0}, Landroidx/room/coroutines/b;-><init>()V

    iput-object v0, p0, Landroidx/room/coroutines/h;->d:Landroidx/room/coroutines/b;

    .line 14
    new-instance v0, Ljava/lang/ThreadLocal;

    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    iput-object v0, p0, Landroidx/room/coroutines/h;->e:Ljava/lang/ThreadLocal;

    .line 15
    sget-object v0, Lkotlin/time/Duration;->b:Lkotlin/time/Duration$Companion;

    const/16 v0, 0x1e

    sget-object v1, Lkotlin/time/DurationUnit;->SECONDS:Lkotlin/time/DurationUnit;

    invoke-static {v0, v1}, Lkotlin/time/DurationKt;->w(ILkotlin/time/DurationUnit;)J

    move-result-wide v0

    iput-wide v0, p0, Landroidx/room/coroutines/h;->g:J

    const/4 v0, 0x2

    .line 16
    iput v0, p0, Landroidx/room/coroutines/h;->h:I

    if-lez p3, :cond_1

    if-lez p4, :cond_0

    .line 17
    iput-object p1, p0, Landroidx/room/coroutines/h;->a:Lu3/d;

    .line 18
    new-instance v0, Landroidx/room/coroutines/q;

    .line 19
    new-instance v1, Landroidx/room/coroutines/d;

    invoke-direct {v1, p1, p2}, Landroidx/room/coroutines/d;-><init>(Lu3/d;Ljava/lang/String;)V

    .line 20
    invoke-direct {v0, p3, v1, p5}, Landroidx/room/coroutines/q;-><init>(ILkotlin/jvm/functions/Function0;I)V

    .line 21
    iput-object v0, p0, Landroidx/room/coroutines/h;->b:Landroidx/room/coroutines/q;

    .line 22
    new-instance p3, Landroidx/room/coroutines/q;

    .line 23
    new-instance v0, Landroidx/room/coroutines/e;

    invoke-direct {v0, p1, p2}, Landroidx/room/coroutines/e;-><init>(Lu3/d;Ljava/lang/String;)V

    .line 24
    invoke-direct {p3, p4, v0, p5}, Landroidx/room/coroutines/q;-><init>(ILkotlin/jvm/functions/Function0;I)V

    .line 25
    iput-object p3, p0, Landroidx/room/coroutines/h;->c:Landroidx/room/coroutines/q;

    return-void

    .line 26
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Maximum number of writers must be greater than 0"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 27
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Maximum number of readers must be greater than 0"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static a(Landroidx/room/coroutines/h;Z)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/room/coroutines/h;->o(Z)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static synthetic b(Lu3/d;Ljava/lang/String;)Lu3/c;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/room/coroutines/h;->f(Lu3/d;Ljava/lang/String;)Lu3/c;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static c(Lu3/d;Ljava/lang/String;)Lu3/c;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Lu3/d;->a(Ljava/lang/String;)Lu3/c;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static d(Lu3/d;Ljava/lang/String;)Lu3/c;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Lu3/d;->a(Ljava/lang/String;)Lu3/c;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final e(Lu3/d;Ljava/lang/String;)Lu3/c;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Lu3/d;->a(Ljava/lang/String;)Lu3/c;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final f(Lu3/d;Ljava/lang/String;)Lu3/c;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Lu3/d;->a(Ljava/lang/String;)Lu3/c;

    .line 4
    move-result-object p0

    .line 5
    const-string p1, "PRAGMA query_only = 1"

    .line 7
    invoke-static {p0, p1}, Lu3/b;->a(Lu3/c;Ljava/lang/String;)V

    .line 10
    return-object p0
.end method

.method private static final g(Lu3/d;Ljava/lang/String;)Lu3/c;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Lu3/d;->a(Ljava/lang/String;)Lu3/c;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final h(Landroidx/room/coroutines/r;)Lkotlin/coroutines/CoroutineContext;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/room/coroutines/a;

    .line 3
    iget-object v1, p0, Landroidx/room/coroutines/h;->d:Landroidx/room/coroutines/b;

    .line 5
    invoke-direct {v0, v1, p1}, Landroidx/room/coroutines/a;-><init>(Lkotlin/coroutines/CoroutineContext$Key;Landroidx/room/coroutines/r;)V

    .line 8
    iget-object v1, p0, Landroidx/room/coroutines/h;->e:Ljava/lang/ThreadLocal;

    .line 10
    invoke-static {v1, p1}, Lo3/j;->b(Ljava/lang/ThreadLocal;Ljava/lang/Object;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 13
    move-result-object p1

    .line 14
    invoke-static {v0, p1}, Lkotlin/coroutines/CoroutineContext$Element$DefaultImpls;->d(Lkotlin/coroutines/CoroutineContext$Element;Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method private final o(Z)V
    .locals 3

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    const-string p1, "reader"

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const-string p1, "writer"

    .line 8
    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 10
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    new-instance v1, Ljava/lang/StringBuilder;

    .line 15
    const-string v2, "Timed out attempting to acquire a "

    .line 17
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    const-string p1, " connection."

    .line 25
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    const-string p1, "\n\nWriter pool:\n"

    .line 37
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    iget-object p1, p0, Landroidx/room/coroutines/h;->c:Landroidx/room/coroutines/q;

    .line 42
    invoke-virtual {p1, v0}, Landroidx/room/coroutines/q;->d(Ljava/lang/StringBuilder;)V

    .line 45
    const-string p1, "Reader pool:"

    .line 47
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    const/16 p1, 0xa

    .line 52
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 55
    iget-object p1, p0, Landroidx/room/coroutines/h;->b:Landroidx/room/coroutines/q;

    .line 57
    invoke-virtual {p1, v0}, Landroidx/room/coroutines/q;->d(Ljava/lang/StringBuilder;)V

    .line 60
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    move-result-object p1

    .line 64
    const/4 v0, 0x5

    .line 65
    :try_start_0
    invoke-static {v0, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 68
    const/4 p1, 0x0

    .line 69
    throw p1
    :try_end_0
    .catch Landroid/database/SQLException; {:try_start_0 .. :try_end_0} :catch_0

    .line 70
    :catch_0
    move-exception p1

    .line 71
    iget v0, p0, Landroidx/room/coroutines/h;->h:I

    .line 73
    const/4 v1, 0x1

    .line 74
    if-eq v0, v1, :cond_2

    .line 76
    const/4 v1, 0x2

    .line 77
    if-eq v0, v1, :cond_1

    .line 79
    goto :goto_1

    .line 80
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 83
    :goto_1
    return-void

    .line 84
    :cond_2
    throw p1
.end method

.method private static final t(Landroidx/room/coroutines/h;Z)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/room/coroutines/h;->o(Z)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method


# virtual methods
.method public Q2(ZLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 17
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(Z",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/room/v2;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-TR;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move/from16 v0, p1

    .line 5
    move-object/from16 v2, p2

    .line 7
    move-object/from16 v3, p3

    .line 9
    instance-of v4, v3, Landroidx/room/coroutines/h$a;

    .line 11
    if-eqz v4, :cond_0

    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Landroidx/room/coroutines/h$a;

    .line 16
    iget v5, v4, Landroidx/room/coroutines/h$a;->j:I

    .line 18
    const/high16 v6, -0x80000000

    .line 20
    and-int v7, v5, v6

    .line 22
    if-eqz v7, :cond_0

    .line 24
    sub-int/2addr v5, v6

    .line 25
    iput v5, v4, Landroidx/room/coroutines/h$a;->j:I

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance v4, Landroidx/room/coroutines/h$a;

    .line 30
    invoke-direct {v4, v1, v3}, Landroidx/room/coroutines/h$a;-><init>(Landroidx/room/coroutines/h;Lkotlin/coroutines/Continuation;)V

    .line 33
    :goto_0
    iget-object v3, v4, Landroidx/room/coroutines/h$a;->h:Ljava/lang/Object;

    .line 35
    sget-object v5, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 37
    iget v6, v4, Landroidx/room/coroutines/h$a;->j:I

    .line 39
    const/4 v7, 0x0

    .line 40
    const/4 v8, 0x4

    .line 41
    const/4 v9, 0x3

    .line 42
    const/4 v10, 0x2

    .line 43
    const/4 v11, 0x1

    .line 44
    if-eqz v6, :cond_5

    .line 46
    if-eq v6, v11, :cond_4

    .line 48
    if-eq v6, v10, :cond_3

    .line 50
    if-eq v6, v9, :cond_2

    .line 52
    if-ne v6, v8, :cond_1

    .line 54
    iget-object v0, v4, Landroidx/room/coroutines/h$a;->c:Ljava/lang/Object;

    .line 56
    move-object v2, v0

    .line 57
    check-cast v2, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 59
    iget-object v0, v4, Landroidx/room/coroutines/h$a;->b:Ljava/lang/Object;

    .line 61
    move-object v4, v0

    .line 62
    check-cast v4, Landroidx/room/coroutines/q;

    .line 64
    :try_start_0
    invoke-static {v3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 67
    goto/16 :goto_8

    .line 69
    :catchall_0
    move-exception v0

    .line 70
    move-object v6, v2

    .line 71
    move-object v2, v0

    .line 72
    goto/16 :goto_9

    .line 74
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 76
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 78
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 81
    throw v0

    .line 82
    :cond_2
    iget-boolean v0, v4, Landroidx/room/coroutines/h$a;->a:Z

    .line 84
    iget-object v2, v4, Landroidx/room/coroutines/h$a;->g:Ljava/lang/Object;

    .line 86
    check-cast v2, Landroidx/room/coroutines/b;

    .line 88
    iget-object v6, v4, Landroidx/room/coroutines/h$a;->f:Ljava/lang/Object;

    .line 90
    check-cast v6, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 92
    iget-object v9, v4, Landroidx/room/coroutines/h$a;->e:Ljava/lang/Object;

    .line 94
    check-cast v9, Lkotlin/coroutines/CoroutineContext;

    .line 96
    iget-object v10, v4, Landroidx/room/coroutines/h$a;->d:Ljava/lang/Object;

    .line 98
    check-cast v10, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 100
    iget-object v12, v4, Landroidx/room/coroutines/h$a;->c:Ljava/lang/Object;

    .line 102
    check-cast v12, Landroidx/room/coroutines/q;

    .line 104
    iget-object v13, v4, Landroidx/room/coroutines/h$a;->b:Ljava/lang/Object;

    .line 106
    check-cast v13, Lkotlin/jvm/functions/Function2;

    .line 108
    :try_start_1
    invoke-static {v3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 111
    move-object/from16 v16, v9

    .line 113
    move-object v9, v6

    .line 114
    move-object v6, v10

    .line 115
    move-object/from16 v10, v16

    .line 117
    goto/16 :goto_5

    .line 119
    :catchall_1
    move-exception v0

    .line 120
    move-object v2, v0

    .line 121
    move-object v6, v10

    .line 122
    :goto_1
    move-object v4, v12

    .line 123
    goto/16 :goto_9

    .line 125
    :cond_3
    invoke-static {v3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 128
    return-object v3

    .line 129
    :cond_4
    invoke-static {v3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 132
    return-object v3

    .line 133
    :cond_5
    invoke-static {v3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 136
    iget-boolean v3, v1, Landroidx/room/coroutines/h;->f:Z

    .line 138
    if-nez v3, :cond_15

    .line 140
    iget-object v3, v1, Landroidx/room/coroutines/h;->e:Ljava/lang/ThreadLocal;

    .line 142
    invoke-virtual {v3}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 145
    move-result-object v3

    .line 146
    check-cast v3, Landroidx/room/coroutines/r;

    .line 148
    if-nez v3, :cond_7

    .line 150
    invoke-interface {v4}, Lkotlin/coroutines/Continuation;->getContext()Lkotlin/coroutines/CoroutineContext;

    .line 153
    move-result-object v3

    .line 154
    iget-object v6, v1, Landroidx/room/coroutines/h;->d:Landroidx/room/coroutines/b;

    .line 156
    invoke-interface {v3, v6}, Lkotlin/coroutines/CoroutineContext;->e(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 159
    move-result-object v3

    .line 160
    check-cast v3, Landroidx/room/coroutines/a;

    .line 162
    if-eqz v3, :cond_6

    .line 164
    invoke-virtual {v3}, Landroidx/room/coroutines/a;->c()Landroidx/room/coroutines/r;

    .line 167
    move-result-object v3

    .line 168
    goto :goto_2

    .line 169
    :cond_6
    move-object v3, v7

    .line 170
    :cond_7
    :goto_2
    if-eqz v3, :cond_d

    .line 172
    if-nez v0, :cond_9

    .line 174
    invoke-virtual {v3}, Landroidx/room/coroutines/r;->p()Z

    .line 177
    move-result v0

    .line 178
    if-nez v0, :cond_8

    .line 180
    goto :goto_3

    .line 181
    :cond_8
    const-string v0, "Cannot upgrade connection from reader to writer"

    .line 183
    invoke-static {v11, v0}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 186
    throw v7

    .line 187
    :cond_9
    :goto_3
    invoke-interface {v4}, Lkotlin/coroutines/Continuation;->getContext()Lkotlin/coroutines/CoroutineContext;

    .line 190
    move-result-object v0

    .line 191
    iget-object v6, v1, Landroidx/room/coroutines/h;->d:Landroidx/room/coroutines/b;

    .line 193
    invoke-interface {v0, v6}, Lkotlin/coroutines/CoroutineContext;->e(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 196
    move-result-object v0

    .line 197
    if-nez v0, :cond_b

    .line 199
    invoke-direct {v1, v3}, Landroidx/room/coroutines/h;->h(Landroidx/room/coroutines/r;)Lkotlin/coroutines/CoroutineContext;

    .line 202
    move-result-object v0

    .line 203
    new-instance v6, Landroidx/room/coroutines/h$b;

    .line 205
    invoke-direct {v6, v2, v3, v7}, Landroidx/room/coroutines/h$b;-><init>(Lkotlin/jvm/functions/Function2;Landroidx/room/coroutines/r;Lkotlin/coroutines/Continuation;)V

    .line 208
    iput v11, v4, Landroidx/room/coroutines/h$a;->j:I

    .line 210
    invoke-static {v0, v6, v4}, Lkotlinx/coroutines/i;->h(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 213
    move-result-object v0

    .line 214
    if-ne v0, v5, :cond_a

    .line 216
    goto/16 :goto_7

    .line 218
    :cond_a
    return-object v0

    .line 219
    :cond_b
    iput v10, v4, Landroidx/room/coroutines/h$a;->j:I

    .line 221
    invoke-interface {v2, v3, v4}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 224
    move-result-object v0

    .line 225
    if-ne v0, v5, :cond_c

    .line 227
    goto/16 :goto_7

    .line 229
    :cond_c
    return-object v0

    .line 230
    :cond_d
    if-eqz v0, :cond_e

    .line 232
    iget-object v3, v1, Landroidx/room/coroutines/h;->b:Landroidx/room/coroutines/q;

    .line 234
    goto :goto_4

    .line 235
    :cond_e
    iget-object v3, v1, Landroidx/room/coroutines/h;->c:Landroidx/room/coroutines/q;

    .line 237
    :goto_4
    new-instance v6, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 239
    invoke-direct {v6}, Lkotlin/jvm/internal/Ref$ObjectRef;-><init>()V

    .line 242
    :try_start_2
    invoke-interface {v4}, Lkotlin/coroutines/Continuation;->getContext()Lkotlin/coroutines/CoroutineContext;

    .line 245
    move-result-object v10

    .line 246
    iget-object v12, v1, Landroidx/room/coroutines/h;->d:Landroidx/room/coroutines/b;

    .line 248
    iget-wide v13, v1, Landroidx/room/coroutines/h;->g:J

    .line 250
    new-instance v15, Landroidx/room/coroutines/f;

    .line 252
    invoke-direct {v15, v1, v0}, Landroidx/room/coroutines/f;-><init>(Landroidx/room/coroutines/h;Z)V

    .line 255
    iput-object v2, v4, Landroidx/room/coroutines/h$a;->b:Ljava/lang/Object;

    .line 257
    iput-object v3, v4, Landroidx/room/coroutines/h$a;->c:Ljava/lang/Object;

    .line 259
    iput-object v6, v4, Landroidx/room/coroutines/h$a;->d:Ljava/lang/Object;

    .line 261
    iput-object v10, v4, Landroidx/room/coroutines/h$a;->e:Ljava/lang/Object;

    .line 263
    iput-object v6, v4, Landroidx/room/coroutines/h$a;->f:Ljava/lang/Object;

    .line 265
    iput-object v12, v4, Landroidx/room/coroutines/h$a;->g:Ljava/lang/Object;

    .line 267
    iput-boolean v0, v4, Landroidx/room/coroutines/h$a;->a:Z

    .line 269
    iput v9, v4, Landroidx/room/coroutines/h$a;->j:I

    .line 271
    invoke-virtual {v3, v13, v14, v15, v4}, Landroidx/room/coroutines/q;->b(JLkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 274
    move-result-object v9
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 275
    if-ne v9, v5, :cond_f

    .line 277
    goto :goto_7

    .line 278
    :cond_f
    move-object v13, v2

    .line 279
    move-object v2, v12

    .line 280
    move-object v12, v3

    .line 281
    move-object v3, v9

    .line 282
    move-object v9, v6

    .line 283
    :goto_5
    :try_start_3
    check-cast v3, Landroidx/room/coroutines/k;

    .line 285
    invoke-virtual {v3, v10}, Landroidx/room/coroutines/k;->g(Lkotlin/coroutines/CoroutineContext;)Landroidx/room/coroutines/k;

    .line 288
    iget-object v10, v1, Landroidx/room/coroutines/h;->b:Landroidx/room/coroutines/q;

    .line 290
    iget-object v14, v1, Landroidx/room/coroutines/h;->c:Landroidx/room/coroutines/q;

    .line 292
    if-eq v10, v14, :cond_10

    .line 294
    if-eqz v0, :cond_10

    .line 296
    goto :goto_6

    .line 297
    :cond_10
    const/4 v11, 0x0

    .line 298
    :goto_6
    new-instance v0, Landroidx/room/coroutines/r;

    .line 300
    invoke-direct {v0, v2, v3, v11}, Landroidx/room/coroutines/r;-><init>(Landroidx/room/coroutines/b;Landroidx/room/coroutines/k;Z)V

    .line 303
    iput-object v0, v9, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 305
    iget-object v0, v6, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 307
    if-eqz v0, :cond_13

    .line 309
    check-cast v0, Landroidx/room/coroutines/r;

    .line 311
    invoke-direct {v1, v0}, Landroidx/room/coroutines/h;->h(Landroidx/room/coroutines/r;)Lkotlin/coroutines/CoroutineContext;

    .line 314
    move-result-object v0

    .line 315
    new-instance v2, Landroidx/room/coroutines/h$c;

    .line 317
    invoke-direct {v2, v13, v6, v7}, Landroidx/room/coroutines/h$c;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/coroutines/Continuation;)V

    .line 320
    iput-object v12, v4, Landroidx/room/coroutines/h$a;->b:Ljava/lang/Object;

    .line 322
    iput-object v6, v4, Landroidx/room/coroutines/h$a;->c:Ljava/lang/Object;

    .line 324
    iput-object v7, v4, Landroidx/room/coroutines/h$a;->d:Ljava/lang/Object;

    .line 326
    iput-object v7, v4, Landroidx/room/coroutines/h$a;->e:Ljava/lang/Object;

    .line 328
    iput-object v7, v4, Landroidx/room/coroutines/h$a;->f:Ljava/lang/Object;

    .line 330
    iput-object v7, v4, Landroidx/room/coroutines/h$a;->g:Ljava/lang/Object;

    .line 332
    iput v8, v4, Landroidx/room/coroutines/h$a;->j:I

    .line 334
    invoke-static {v0, v2, v4}, Lkotlinx/coroutines/i;->h(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 337
    move-result-object v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 338
    if-ne v3, v5, :cond_11

    .line 340
    :goto_7
    return-object v5

    .line 341
    :cond_11
    move-object v2, v6

    .line 342
    move-object v4, v12

    .line 343
    :goto_8
    iget-object v0, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 345
    check-cast v0, Landroidx/room/coroutines/r;

    .line 347
    if-eqz v0, :cond_12

    .line 349
    invoke-virtual {v0}, Landroidx/room/coroutines/r;->q()V

    .line 352
    invoke-virtual {v0}, Landroidx/room/coroutines/r;->o()Landroidx/room/coroutines/k;

    .line 355
    move-result-object v2

    .line 356
    invoke-virtual {v2}, Landroidx/room/coroutines/k;->k()Landroidx/room/coroutines/k;

    .line 359
    invoke-virtual {v0}, Landroidx/room/coroutines/r;->o()Landroidx/room/coroutines/k;

    .line 362
    move-result-object v0

    .line 363
    invoke-virtual {v4, v0}, Landroidx/room/coroutines/q;->h(Landroidx/room/coroutines/k;)V

    .line 366
    :cond_12
    return-object v3

    .line 367
    :catchall_2
    move-exception v0

    .line 368
    move-object v2, v0

    .line 369
    goto/16 :goto_1

    .line 371
    :cond_13
    :try_start_4
    const-string v0, "Required value was null."

    .line 373
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 375
    invoke-direct {v2, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 378
    throw v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 379
    :catchall_3
    move-exception v0

    .line 380
    move-object v2, v0

    .line 381
    move-object v4, v3

    .line 382
    :goto_9
    :try_start_5
    throw v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 383
    :catchall_4
    move-exception v0

    .line 384
    move-object v3, v0

    .line 385
    :try_start_6
    iget-object v0, v6, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 387
    check-cast v0, Landroidx/room/coroutines/r;

    .line 389
    if-eqz v0, :cond_14

    .line 391
    invoke-virtual {v0}, Landroidx/room/coroutines/r;->q()V

    .line 394
    invoke-virtual {v0}, Landroidx/room/coroutines/r;->o()Landroidx/room/coroutines/k;

    .line 397
    move-result-object v5

    .line 398
    invoke-virtual {v5}, Landroidx/room/coroutines/k;->k()Landroidx/room/coroutines/k;

    .line 401
    invoke-virtual {v0}, Landroidx/room/coroutines/r;->o()Landroidx/room/coroutines/k;

    .line 404
    move-result-object v0

    .line 405
    invoke-virtual {v4, v0}, Landroidx/room/coroutines/q;->h(Landroidx/room/coroutines/k;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    .line 408
    goto :goto_a

    .line 409
    :catchall_5
    move-exception v0

    .line 410
    invoke-static {v2, v0}, Lkotlin/ExceptionsKt;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 413
    :cond_14
    :goto_a
    throw v3

    .line 414
    :cond_15
    const/16 v0, 0x15

    .line 416
    const-string v2, "Connection pool is closed"

    .line 418
    invoke-static {v0, v2}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 421
    throw v7
.end method

.method public close()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/room/coroutines/h;->f:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Landroidx/room/coroutines/h;->f:Z

    .line 8
    iget-object v0, p0, Landroidx/room/coroutines/h;->b:Landroidx/room/coroutines/q;

    .line 10
    invoke-virtual {v0}, Landroidx/room/coroutines/q;->c()V

    .line 13
    iget-object v0, p0, Landroidx/room/coroutines/h;->c:Landroidx/room/coroutines/q;

    .line 15
    invoke-virtual {v0}, Landroidx/room/coroutines/q;->c()V

    .line 18
    :cond_0
    return-void
.end method

.method public final i()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/room/coroutines/h;->h:I

    .line 3
    return v0
.end method

.method public final k()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/room/coroutines/h;->g:J

    .line 3
    return-wide v0
.end method

.method public final p(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/room/coroutines/h;->h:I

    .line 3
    return-void
.end method

.method public final r(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/room/coroutines/h;->g:J

    .line 3
    return-void
.end method
