.class public final Lcoil3/gif/f$a;
.super Ljava/lang/Object;
.source "AnimatedImageDecoder.kt"

# interfaces
.implements Lcoil3/decode/k$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcoil3/gif/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\u0008\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ)\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcoil3/gif/f$a;",
        "Lcoil3/decode/k$a;",
        "",
        "enforceMinimumFrameDelay",
        "<init>",
        "(Z)V",
        "Lokio/n;",
        "source",
        "b",
        "(Lokio/n;)Z",
        "Lcoil3/fetch/o;",
        "result",
        "Lcoil3/request/p;",
        "options",
        "Lcoil3/t;",
        "imageLoader",
        "Lcoil3/decode/k;",
        "a",
        "(Lcoil3/fetch/o;Lcoil3/request/p;Lcoil3/t;)Lcoil3/decode/k;",
        "Z",
        "coil-gif_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final a:Z


# direct methods
.method public constructor <init>()V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {p0, v2, v0, v1}, Lcoil3/gif/f$a;-><init>(ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Z)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-boolean p1, p0, Lcoil3/gif/f$a;->a:Z

    return-void
.end method

.method public synthetic constructor <init>(ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    const/4 p3, 0x1

    and-int/2addr p2, p3

    if-eqz p2, :cond_1

    .line 4
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 p2, 0x22

    if-ge p1, p2, :cond_0

    move p1, p3

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    .line 5
    :cond_1
    :goto_0
    invoke-direct {p0, p1}, Lcoil3/gif/f$a;-><init>(Z)V

    return-void
.end method

.method private final b(Lokio/n;)Z
    .locals 3

    .prologue
    .line 1
    sget-object v0, Lcoil3/decode/j;->a:Lcoil3/decode/j;

    .line 3
    invoke-static {v0, p1}, Lcoil3/gif/i;->c(Lcoil3/decode/j;Lokio/n;)Z

    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_1

    .line 9
    invoke-static {v0, p1}, Lcoil3/gif/i;->b(Lcoil3/decode/j;Lokio/n;)Z

    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_1

    .line 15
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 17
    const/16 v2, 0x1e

    .line 19
    if-lt v1, v2, :cond_0

    .line 21
    invoke-static {v0, p1}, Lcoil3/gif/i;->a(Lcoil3/decode/j;Lokio/n;)Z

    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 p1, 0x0

    .line 29
    return p1

    .line 30
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 31
    return p1
.end method


# virtual methods
.method public a(Lcoil3/fetch/o;Lcoil3/request/p;Lcoil3/t;)Lcoil3/decode/k;
    .locals 1
    .param p1    # Lcoil3/fetch/o;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lcoil3/request/p;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lcoil3/t;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lcoil3/fetch/o;->c()Lcoil3/decode/u;

    .line 4
    move-result-object p3

    .line 5
    invoke-interface {p3}, Lcoil3/decode/u;->source()Lokio/n;

    .line 8
    move-result-object p3

    .line 9
    invoke-direct {p0, p3}, Lcoil3/gif/f$a;->b(Lokio/n;)Z

    .line 12
    move-result p3

    .line 13
    if-nez p3, :cond_0

    .line 15
    const/4 p1, 0x0

    .line 16
    return-object p1

    .line 17
    :cond_0
    new-instance p3, Lcoil3/gif/f;

    .line 19
    invoke-virtual {p1}, Lcoil3/fetch/o;->c()Lcoil3/decode/u;

    .line 22
    move-result-object p1

    .line 23
    iget-boolean v0, p0, Lcoil3/gif/f$a;->a:Z

    .line 25
    invoke-direct {p3, p1, p2, v0}, Lcoil3/gif/f;-><init>(Lcoil3/decode/u;Lcoil3/request/p;Z)V

    .line 28
    return-object p3
.end method
