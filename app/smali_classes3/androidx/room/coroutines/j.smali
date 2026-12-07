.class public final Landroidx/room/coroutines/j;
.super Ljava/lang/Object;
.source "ConnectionPool.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004H\u0000\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u001a9\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004H\u0000\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Lu3/d;",
        "driver",
        "",
        "fileName",
        "",
        "preparedStatementCacheSize",
        "Landroidx/room/coroutines/c;",
        "c",
        "(Lu3/d;Ljava/lang/String;I)Landroidx/room/coroutines/c;",
        "maxNumOfReaders",
        "maxNumOfWriters",
        "a",
        "(Lu3/d;Ljava/lang/String;III)Landroidx/room/coroutines/c;",
        "room-runtime"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final a(Lu3/d;Ljava/lang/String;III)Landroidx/room/coroutines/c;
    .locals 7
    .param p0    # Lu3/d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "driver"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "fileName"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance v1, Landroidx/room/coroutines/h;

    .line 13
    move-object v2, p0

    .line 14
    move-object v3, p1

    .line 15
    move v4, p2

    .line 16
    move v5, p3

    .line 17
    move v6, p4

    .line 18
    invoke-direct/range {v1 .. v6}, Landroidx/room/coroutines/h;-><init>(Lu3/d;Ljava/lang/String;III)V

    .line 21
    return-object v1
.end method

.method public static synthetic b(Lu3/d;Ljava/lang/String;IIIILjava/lang/Object;)Landroidx/room/coroutines/c;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p5, 0x10

    .line 3
    if-eqz p5, :cond_0

    .line 5
    const/16 p4, 0x19

    .line 7
    :cond_0
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/room/coroutines/j;->a(Lu3/d;Ljava/lang/String;III)Landroidx/room/coroutines/c;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static final c(Lu3/d;Ljava/lang/String;I)Landroidx/room/coroutines/c;
    .locals 1
    .param p0    # Lu3/d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "driver"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "fileName"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance v0, Landroidx/room/coroutines/h;

    .line 13
    invoke-direct {v0, p0, p1, p2}, Landroidx/room/coroutines/h;-><init>(Lu3/d;Ljava/lang/String;I)V

    .line 16
    return-object v0
.end method

.method public static synthetic d(Lu3/d;Ljava/lang/String;IILjava/lang/Object;)Landroidx/room/coroutines/c;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x4

    .line 3
    if-eqz p3, :cond_0

    .line 5
    const/16 p2, 0x19

    .line 7
    :cond_0
    invoke-static {p0, p1, p2}, Landroidx/room/coroutines/j;->c(Lu3/d;Ljava/lang/String;I)Landroidx/room/coroutines/c;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
