.class public final Lcoil3/gif/k$a;
.super Ljava/lang/Object;
.source "GifDecoder.kt"

# interfaces
.implements Lcoil3/decode/k$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcoil3/gif/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J)\u0010\r\u001a\u0004\u0018\u00010\u000c2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Lcoil3/gif/k$a;",
        "Lcoil3/decode/k$a;",
        "",
        "enforceMinimumFrameDelay",
        "<init>",
        "(Z)V",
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
        "b",
        "()Z",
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

    invoke-direct {p0, v2, v0, v1}, Lcoil3/gif/k$a;-><init>(ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Z)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-boolean p1, p0, Lcoil3/gif/k$a;->a:Z

    return-void
.end method

.method public synthetic constructor <init>(ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    const/4 p3, 0x1

    and-int/2addr p2, p3

    if-eqz p2, :cond_0

    move p1, p3

    .line 4
    :cond_0
    invoke-direct {p0, p1}, Lcoil3/gif/k$a;-><init>(Z)V

    return-void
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
    sget-object p3, Lcoil3/decode/j;->a:Lcoil3/decode/j;

    .line 3
    invoke-virtual {p1}, Lcoil3/fetch/o;->c()Lcoil3/decode/u;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcoil3/decode/u;->source()Lokio/n;

    .line 10
    move-result-object v0

    .line 11
    invoke-static {p3, v0}, Lcoil3/gif/i;->c(Lcoil3/decode/j;Lokio/n;)Z

    .line 14
    move-result p3

    .line 15
    if-nez p3, :cond_0

    .line 17
    const/4 p1, 0x0

    .line 18
    return-object p1

    .line 19
    :cond_0
    new-instance p3, Lcoil3/gif/k;

    .line 21
    invoke-virtual {p1}, Lcoil3/fetch/o;->c()Lcoil3/decode/u;

    .line 24
    move-result-object p1

    .line 25
    iget-boolean v0, p0, Lcoil3/gif/k$a;->a:Z

    .line 27
    invoke-direct {p3, p1, p2, v0}, Lcoil3/gif/k;-><init>(Lcoil3/decode/u;Lcoil3/request/p;Z)V

    .line 30
    return-object p3
.end method

.method public final b()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcoil3/gif/k$a;->a:Z

    .line 3
    return v0
.end method
