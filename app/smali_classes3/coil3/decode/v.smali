.class public final Lcoil3/decode/v;
.super Ljava/lang/Object;
.source "ImageSource.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001aG\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\u0008\u0002\u0010\u0008\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00072\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0004\u0008\u000c\u0010\r\u001a)\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Lokio/s0;",
        "file",
        "Lokio/v;",
        "fileSystem",
        "",
        "diskCacheKey",
        "Ljava/lang/AutoCloseable;",
        "Lkotlin/AutoCloseable;",
        "closeable",
        "Lcoil3/decode/u$a;",
        "metadata",
        "Lcoil3/decode/u;",
        "b",
        "(Lokio/s0;Lokio/v;Ljava/lang/String;Ljava/lang/AutoCloseable;Lcoil3/decode/u$a;)Lcoil3/decode/u;",
        "Lokio/n;",
        "source",
        "a",
        "(Lokio/n;Lokio/v;Lcoil3/decode/u$a;)Lcoil3/decode/u;",
        "coil-core_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final a(Lokio/n;Lokio/v;Lcoil3/decode/u$a;)Lcoil3/decode/u;
    .locals 1
    .param p0    # Lokio/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lokio/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lcoil3/decode/u$a;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcoil3/decode/x;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Lcoil3/decode/x;-><init>(Lokio/n;Lokio/v;Lcoil3/decode/u$a;)V

    .line 6
    return-object v0
.end method

.method public static final b(Lokio/s0;Lokio/v;Ljava/lang/String;Ljava/lang/AutoCloseable;Lcoil3/decode/u$a;)Lcoil3/decode/u;
    .locals 6
    .param p0    # Lokio/s0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lokio/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Ljava/lang/AutoCloseable;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lcoil3/decode/u$a;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcoil3/decode/t;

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
    invoke-direct/range {v0 .. v5}, Lcoil3/decode/t;-><init>(Lokio/s0;Lokio/v;Ljava/lang/String;Ljava/lang/AutoCloseable;Lcoil3/decode/u$a;)V

    .line 11
    return-object v0
.end method

.method public static c(Lokio/n;Lokio/v;Lcoil3/decode/u$a;ILjava/lang/Object;)Lcoil3/decode/u;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x4

    .line 3
    if-eqz p3, :cond_0

    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    new-instance p3, Lcoil3/decode/x;

    .line 8
    invoke-direct {p3, p0, p1, p2}, Lcoil3/decode/x;-><init>(Lokio/n;Lokio/v;Lcoil3/decode/u$a;)V

    .line 11
    return-object p3
.end method

.method public static d(Lokio/s0;Lokio/v;Ljava/lang/String;Ljava/lang/AutoCloseable;Lcoil3/decode/u$a;ILjava/lang/Object;)Lcoil3/decode/u;
    .locals 1

    .prologue
    .line 1
    and-int/lit8 p6, p5, 0x4

    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p6, :cond_0

    .line 6
    move-object p2, v0

    .line 7
    :cond_0
    and-int/lit8 p6, p5, 0x8

    .line 9
    if-eqz p6, :cond_1

    .line 11
    move-object p3, v0

    .line 12
    :cond_1
    and-int/lit8 p5, p5, 0x10

    .line 14
    if-eqz p5, :cond_2

    .line 16
    move-object p5, v0

    .line 17
    :goto_0
    move-object p4, p3

    .line 18
    move-object p3, p2

    .line 19
    move-object p2, p1

    .line 20
    move-object p1, p0

    .line 21
    goto :goto_1

    .line 22
    :cond_2
    move-object p5, p4

    .line 23
    goto :goto_0

    .line 24
    :goto_1
    new-instance p0, Lcoil3/decode/t;

    .line 26
    invoke-direct/range {p0 .. p5}, Lcoil3/decode/t;-><init>(Lokio/s0;Lokio/v;Ljava/lang/String;Ljava/lang/AutoCloseable;Lcoil3/decode/u$a;)V

    .line 29
    return-object p0
.end method
