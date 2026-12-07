.class final synthetic Lokio/p0;
.super Ljava/lang/Object;
.source "ZlibOkio.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "Lokio/v;",
        "Lokio/s0;",
        "zipPath",
        "a",
        "(Lokio/v;Lokio/s0;)Lokio/v;",
        "okio"
    }
    k = 0x5
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
    xs = "okio/Okio"
.end annotation


# direct methods
.method public static final a(Lokio/v;Lokio/s0;)Lokio/v;
    .locals 2
    .param p0    # Lokio/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lokio/s0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "zipPath"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x0

    .line 12
    const/4 v1, 0x4

    .line 13
    invoke-static {p1, p0, v0, v1, v0}, Lokio/internal/m;->g(Lokio/s0;Lokio/v;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lokio/i1;

    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
