.class public final Lcoil3/disk/e;
.super Ljava/lang/Object;
.source "FaultHidingSink.kt"

# interfaces
.implements Lokio/a1;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u0008\u0000\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u0008\u0012\u00060\u0004j\u0002`\u0005\u0012\u0004\u0012\u00020\u00060\u0003\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u0013H\u0096\u0001\u00a2\u0006\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017R$\u0010\u0007\u001a\u0012\u0012\u0008\u0012\u00060\u0004j\u0002`\u0005\u0012\u0004\u0012\u00020\u00060\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001c\u00a8\u0006\u001e"
    }
    d2 = {
        "Lcoil3/disk/e;",
        "Lokio/a1;",
        "delegate",
        "Lkotlin/Function1;",
        "Ljava/io/IOException;",
        "Lokio/IOException;",
        "",
        "onException",
        "<init>",
        "(Lokio/a1;Lkotlin/jvm/functions/Function1;)V",
        "Lokio/l;",
        "source",
        "",
        "byteCount",
        "m3",
        "(Lokio/l;J)V",
        "flush",
        "()V",
        "close",
        "Lokio/f1;",
        "I",
        "()Lokio/f1;",
        "a",
        "Lokio/a1;",
        "b",
        "Lkotlin/jvm/functions/Function1;",
        "",
        "c",
        "Z",
        "hasErrors",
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


# instance fields
.field private final a:Lokio/a1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/io/IOException;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:Z


# direct methods
.method public constructor <init>(Lokio/a1;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p1    # Lokio/a1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokio/a1;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/io/IOException;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcoil3/disk/e;->a:Lokio/a1;

    .line 6
    iput-object p2, p0, Lcoil3/disk/e;->b:Lkotlin/jvm/functions/Function1;

    .line 8
    return-void
.end method


# virtual methods
.method public I()Lokio/f1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcoil3/disk/e;->a:Lokio/a1;

    .line 3
    invoke-interface {v0}, Lokio/a1;->I()Lokio/f1;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public close()V
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcoil3/disk/e;->a:Lokio/a1;

    .line 3
    invoke-interface {v0}, Lokio/a1;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    return-void

    .line 7
    :catch_0
    move-exception v0

    .line 8
    const/4 v1, 0x1

    .line 9
    iput-boolean v1, p0, Lcoil3/disk/e;->c:Z

    .line 11
    iget-object v1, p0, Lcoil3/disk/e;->b:Lkotlin/jvm/functions/Function1;

    .line 13
    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    return-void
.end method

.method public flush()V
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcoil3/disk/e;->a:Lokio/a1;

    .line 3
    invoke-interface {v0}, Lokio/a1;->flush()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    return-void

    .line 7
    :catch_0
    move-exception v0

    .line 8
    const/4 v1, 0x1

    .line 9
    iput-boolean v1, p0, Lcoil3/disk/e;->c:Z

    .line 11
    iget-object v1, p0, Lcoil3/disk/e;->b:Lkotlin/jvm/functions/Function1;

    .line 13
    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    return-void
.end method

.method public m3(Lokio/l;J)V
    .locals 1
    .param p1    # Lokio/l;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-boolean v0, p0, Lcoil3/disk/e;->c:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p1, p2, p3}, Lokio/l;->skip(J)V

    .line 8
    return-void

    .line 9
    :cond_0
    :try_start_0
    iget-object v0, p0, Lcoil3/disk/e;->a:Lokio/a1;

    .line 11
    invoke-interface {v0, p1, p2, p3}, Lokio/a1;->m3(Lokio/l;J)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    return-void

    .line 15
    :catch_0
    move-exception p1

    .line 16
    const/4 p2, 0x1

    .line 17
    iput-boolean p2, p0, Lcoil3/disk/e;->c:Z

    .line 19
    iget-object p2, p0, Lcoil3/disk/e;->b:Lkotlin/jvm/functions/Function1;

    .line 21
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    return-void
.end method
