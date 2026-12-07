.class public final Lcoil3/gif/internal/b;
.super Ljava/lang/Object;
.source "FrameDelayRewritingSource.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "Lcoil3/decode/u;",
        "source",
        "",
        "enforceMinimumFrameDelay",
        "a",
        "(Lcoil3/decode/u;Z)Lcoil3/decode/u;",
        "coil-gif_release"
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
.method public static final a(Lcoil3/decode/u;Z)Lcoil3/decode/u;
    .locals 2
    .param p0    # Lcoil3/decode/u;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    sget-object p1, Lcoil3/decode/j;->a:Lcoil3/decode/j;

    .line 5
    invoke-interface {p0}, Lcoil3/decode/u;->source()Lokio/n;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {p1, v0}, Lcoil3/gif/i;->c(Lcoil3/decode/j;Lokio/n;)Z

    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 15
    new-instance p1, Lcoil3/gif/internal/a;

    .line 17
    invoke-interface {p0}, Lcoil3/decode/u;->source()Lokio/n;

    .line 20
    move-result-object v0

    .line 21
    invoke-direct {p1, v0}, Lcoil3/gif/internal/a;-><init>(Lokio/c1;)V

    .line 24
    invoke-static {p1}, Lokio/m0;->e(Lokio/c1;)Lokio/n;

    .line 27
    move-result-object p1

    .line 28
    invoke-interface {p0}, Lcoil3/decode/u;->X()Lokio/v;

    .line 31
    move-result-object p0

    .line 32
    const/4 v0, 0x4

    .line 33
    const/4 v1, 0x0

    .line 34
    invoke-static {p1, p0, v1, v0, v1}, Lcoil3/decode/v;->c(Lokio/n;Lokio/v;Lcoil3/decode/u$a;ILjava/lang/Object;)Lcoil3/decode/u;

    .line 37
    move-result-object p0

    .line 38
    :cond_0
    return-object p0
.end method
