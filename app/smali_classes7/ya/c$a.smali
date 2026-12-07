.class public final Lya/c$a;
.super Ljava/lang/Object;
.source "TimeoutConfig.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lya/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\nJ\u0015\u0010\u000c\u001a\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\nJ5\u0010\u0012\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u0010H\u0007\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00078\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0016"
    }
    d2 = {
        "Lya/c$a;",
        "",
        "<init>",
        "()V",
        "Lya/c;",
        "f",
        "()Lya/c;",
        "",
        "timeout",
        "i",
        "(J)Lya/c;",
        "h",
        "g",
        "connect",
        "read",
        "write",
        "Ljava/util/concurrent/TimeUnit;",
        "unit",
        "d",
        "(JJJLjava/util/concurrent/TimeUnit;)Lya/c;",
        "DEFAULT_TIMEOUT_SECONDS",
        "J",
        "NetworkModule_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic e(Lya/c$a;JJJLjava/util/concurrent/TimeUnit;ILjava/lang/Object;)Lya/c;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p9, p8, 0x2

    .line 3
    if-eqz p9, :cond_0

    .line 5
    move-wide p3, p1

    .line 6
    :cond_0
    and-int/lit8 p9, p8, 0x4

    .line 8
    if-eqz p9, :cond_1

    .line 10
    move-wide p5, p1

    .line 11
    :cond_1
    and-int/lit8 p8, p8, 0x8

    .line 13
    if-eqz p8, :cond_2

    .line 15
    sget-object p7, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 17
    :cond_2
    invoke-virtual/range {p0 .. p7}, Lya/c$a;->d(JJJLjava/util/concurrent/TimeUnit;)Lya/c;

    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method


# virtual methods
.method public final a(J)Lya/c;
    .locals 10
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/16 v8, 0xe

    .line 3
    const/4 v9, 0x0

    .line 4
    const-wide/16 v3, 0x0

    .line 6
    const-wide/16 v5, 0x0

    .line 8
    const/4 v7, 0x0

    .line 9
    move-object v0, p0

    .line 10
    move-wide v1, p1

    .line 11
    invoke-static/range {v0 .. v9}, Lya/c$a;->e(Lya/c$a;JJJLjava/util/concurrent/TimeUnit;ILjava/lang/Object;)Lya/c;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final b(JJ)Lya/c;
    .locals 10
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/16 v8, 0xc

    .line 3
    const/4 v9, 0x0

    .line 4
    const-wide/16 v5, 0x0

    .line 6
    const/4 v7, 0x0

    .line 7
    move-object v0, p0

    .line 8
    move-wide v1, p1

    .line 9
    move-wide v3, p3

    .line 10
    invoke-static/range {v0 .. v9}, Lya/c$a;->e(Lya/c$a;JJJLjava/util/concurrent/TimeUnit;ILjava/lang/Object;)Lya/c;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final c(JJJ)Lya/c;
    .locals 10
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/16 v8, 0x8

    .line 3
    const/4 v9, 0x0

    .line 4
    const/4 v7, 0x0

    .line 5
    move-object v0, p0

    .line 6
    move-wide v1, p1

    .line 7
    move-wide v3, p3

    .line 8
    move-wide v5, p5

    .line 9
    invoke-static/range {v0 .. v9}, Lya/c$a;->e(Lya/c$a;JJJLjava/util/concurrent/TimeUnit;ILjava/lang/Object;)Lya/c;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final d(JJJLjava/util/concurrent/TimeUnit;)Lya/c;
    .locals 9
    .param p7    # Ljava/util/concurrent/TimeUnit;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "unit"

    .line 3
    move-object/from16 v8, p7

    .line 5
    invoke-static {v8, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    new-instance v1, Lya/c;

    .line 10
    move-wide v2, p1

    .line 11
    move-wide v4, p3

    .line 12
    move-wide v6, p5

    .line 13
    invoke-direct/range {v1 .. v8}, Lya/c;-><init>(JJJLjava/util/concurrent/TimeUnit;)V

    .line 16
    return-object v1
.end method

.method public final f()Lya/c;
    .locals 8
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lya/c;

    .line 3
    const-wide/16 v5, 0x1e

    .line 5
    sget-object v7, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 7
    const-wide/16 v1, 0x1e

    .line 9
    const-wide/16 v3, 0x1e

    .line 11
    invoke-direct/range {v0 .. v7}, Lya/c;-><init>(JJJLjava/util/concurrent/TimeUnit;)V

    .line 14
    return-object v0
.end method

.method public final g(J)Lya/c;
    .locals 8
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lya/c;

    .line 3
    sget-object v7, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 5
    move-wide v3, p1

    .line 6
    move-wide v5, p1

    .line 7
    move-wide v1, p1

    .line 8
    invoke-direct/range {v0 .. v7}, Lya/c;-><init>(JJJLjava/util/concurrent/TimeUnit;)V

    .line 11
    return-object v0
.end method

.method public final h(J)Lya/c;
    .locals 8
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lya/c;

    .line 3
    sget-object v7, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;

    .line 5
    move-wide v3, p1

    .line 6
    move-wide v5, p1

    .line 7
    move-wide v1, p1

    .line 8
    invoke-direct/range {v0 .. v7}, Lya/c;-><init>(JJJLjava/util/concurrent/TimeUnit;)V

    .line 11
    return-object v0
.end method

.method public final i(J)Lya/c;
    .locals 8
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lya/c;

    .line 3
    sget-object v7, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 5
    move-wide v3, p1

    .line 6
    move-wide v5, p1

    .line 7
    move-wide v1, p1

    .line 8
    invoke-direct/range {v0 .. v7}, Lya/c;-><init>(JJJLjava/util/concurrent/TimeUnit;)V

    .line 11
    return-object v0
.end method
