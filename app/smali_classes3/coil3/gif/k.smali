.class public final Lcoil3/gif/k;
.super Ljava/lang/Object;
.source "GifDecoder.kt"

# interfaces
.implements Lcoil3/decode/k;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcoil3/gif/k$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nGifDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifDecoder.kt\ncoil3/gif/GifDecoder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,84:1\n1#2:85\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0018\u00002\u00020\u0001:\u0001\u000bB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0096@\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Lcoil3/gif/k;",
        "Lcoil3/decode/k;",
        "Lcoil3/decode/u;",
        "source",
        "Lcoil3/request/p;",
        "options",
        "",
        "enforceMinimumFrameDelay",
        "<init>",
        "(Lcoil3/decode/u;Lcoil3/request/p;Z)V",
        "Lcoil3/decode/i;",
        "a",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lcoil3/decode/u;",
        "b",
        "Lcoil3/request/p;",
        "c",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nGifDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifDecoder.kt\ncoil3/gif/GifDecoder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,84:1\n1#2:85\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Lcoil3/decode/u;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lcoil3/request/p;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Z


# direct methods
.method public constructor <init>(Lcoil3/decode/u;Lcoil3/request/p;Z)V
    .locals 0
    .param p1    # Lcoil3/decode/u;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lcoil3/request/p;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcoil3/gif/k;->a:Lcoil3/decode/u;

    .line 3
    iput-object p2, p0, Lcoil3/gif/k;->b:Lcoil3/request/p;

    .line 4
    iput-boolean p3, p0, Lcoil3/gif/k;->c:Z

    return-void
.end method

.method public synthetic constructor <init>(Lcoil3/decode/u;Lcoil3/request/p;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const/4 p3, 0x1

    .line 5
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lcoil3/gif/k;-><init>(Lcoil3/decode/u;Lcoil3/request/p;Z)V

    return-void
.end method

.method public static synthetic b(Lcoil3/gif/k;)Lcoil3/decode/i;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcoil3/gif/k;->c(Lcoil3/gif/k;)Lcoil3/decode/i;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final c(Lcoil3/gif/k;)Lcoil3/decode/i;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcoil3/gif/k;->a:Lcoil3/decode/u;

    .line 3
    iget-boolean v1, p0, Lcoil3/gif/k;->c:Z

    .line 5
    invoke-static {v0, v1}, Lcoil3/gif/internal/b;->a(Lcoil3/decode/u;Z)Lcoil3/decode/u;

    .line 8
    move-result-object v0

    .line 9
    :try_start_0
    invoke-interface {v0}, Lcoil3/decode/u;->source()Lokio/n;

    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v1}, Lokio/n;->r0()Ljava/io/InputStream;

    .line 16
    move-result-object v1

    .line 17
    invoke-static {v1}, Landroid/graphics/Movie;->decodeStream(Ljava/io/InputStream;)Landroid/graphics/Movie;

    .line 20
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    invoke-static {v0}, Landroidx/activity/c1;->a(Ljava/lang/Object;)V

    .line 24
    if-eqz v1, :cond_4

    .line 26
    invoke-virtual {v1}, Landroid/graphics/Movie;->width()I

    .line 29
    move-result v0

    .line 30
    if-lez v0, :cond_4

    .line 32
    invoke-virtual {v1}, Landroid/graphics/Movie;->height()I

    .line 35
    move-result v0

    .line 36
    if-lez v0, :cond_4

    .line 38
    new-instance v0, Lcoil3/gif/m;

    .line 40
    invoke-virtual {v1}, Landroid/graphics/Movie;->isOpaque()Z

    .line 43
    move-result v2

    .line 44
    if-eqz v2, :cond_0

    .line 46
    iget-object v2, p0, Lcoil3/gif/k;->b:Lcoil3/request/p;

    .line 48
    invoke-static {v2}, Lcoil3/request/k;->D(Lcoil3/request/p;)Z

    .line 51
    move-result v2

    .line 52
    if-eqz v2, :cond_0

    .line 54
    sget-object v2, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    .line 56
    goto :goto_0

    .line 57
    :cond_0
    iget-object v2, p0, Lcoil3/gif/k;->b:Lcoil3/request/p;

    .line 59
    invoke-static {v2}, Lcoil3/request/k;->F(Lcoil3/request/p;)Landroid/graphics/Bitmap$Config;

    .line 62
    move-result-object v2

    .line 63
    invoke-static {v2}, Lcoil3/util/b;->e(Landroid/graphics/Bitmap$Config;)Z

    .line 66
    move-result v2

    .line 67
    if-eqz v2, :cond_1

    .line 69
    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 71
    goto :goto_0

    .line 72
    :cond_1
    iget-object v2, p0, Lcoil3/gif/k;->b:Lcoil3/request/p;

    .line 74
    invoke-static {v2}, Lcoil3/request/k;->F(Lcoil3/request/p;)Landroid/graphics/Bitmap$Config;

    .line 77
    move-result-object v2

    .line 78
    :goto_0
    iget-object v3, p0, Lcoil3/gif/k;->b:Lcoil3/request/p;

    .line 80
    invoke-virtual {v3}, Lcoil3/request/p;->k()Lcoil3/size/f;

    .line 83
    move-result-object v3

    .line 84
    invoke-direct {v0, v1, v2, v3}, Lcoil3/gif/m;-><init>(Landroid/graphics/Movie;Landroid/graphics/Bitmap$Config;Lcoil3/size/f;)V

    .line 87
    iget-object v1, p0, Lcoil3/gif/k;->b:Lcoil3/request/p;

    .line 89
    invoke-static {v1}, Lcoil3/gif/l;->l(Lcoil3/request/p;)I

    .line 92
    move-result v1

    .line 93
    invoke-virtual {v0, v1}, Lcoil3/gif/m;->k(I)V

    .line 96
    iget-object v1, p0, Lcoil3/gif/k;->b:Lcoil3/request/p;

    .line 98
    invoke-static {v1}, Lcoil3/gif/l;->j(Lcoil3/request/p;)Lkotlin/jvm/functions/Function0;

    .line 101
    move-result-object v1

    .line 102
    iget-object v2, p0, Lcoil3/gif/k;->b:Lcoil3/request/p;

    .line 104
    invoke-static {v2}, Lcoil3/gif/l;->g(Lcoil3/request/p;)Lkotlin/jvm/functions/Function0;

    .line 107
    move-result-object v2

    .line 108
    if-nez v1, :cond_2

    .line 110
    if-eqz v2, :cond_3

    .line 112
    :cond_2
    invoke-static {v1, v2}, Lcoil3/gif/internal/e;->c(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Landroidx/vectordrawable/graphics/drawable/b$a;

    .line 115
    move-result-object v1

    .line 116
    invoke-virtual {v0, v1}, Lcoil3/gif/m;->c(Landroidx/vectordrawable/graphics/drawable/b$a;)V

    .line 119
    :cond_3
    iget-object p0, p0, Lcoil3/gif/k;->b:Lcoil3/request/p;

    .line 121
    invoke-static {p0}, Lcoil3/gif/l;->d(Lcoil3/request/p;)Lcoil3/gif/h;

    .line 124
    move-result-object p0

    .line 125
    invoke-virtual {v0, p0}, Lcoil3/gif/m;->j(Lcoil3/gif/h;)V

    .line 128
    new-instance p0, Lcoil3/decode/i;

    .line 130
    invoke-static {v0}, Lcoil3/x;->e(Landroid/graphics/drawable/Drawable;)Lcoil3/n;

    .line 133
    move-result-object v0

    .line 134
    const/4 v1, 0x0

    .line 135
    invoke-direct {p0, v0, v1}, Lcoil3/decode/i;-><init>(Lcoil3/n;Z)V

    .line 138
    return-object p0

    .line 139
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 141
    const-string v0, "Failed to decode GIF."

    .line 143
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 146
    throw p0

    .line 147
    :catchall_0
    move-exception p0

    .line 148
    :try_start_1
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 149
    :catchall_1
    move-exception v1

    .line 150
    invoke-static {v0, p0}, Lkotlin/jdk7/AutoCloseableKt;->c(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 153
    throw v1
.end method


# virtual methods
.method public a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .param p1    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcoil3/decode/i;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcoil3/gif/j;

    .line 3
    invoke-direct {v0, p0}, Lcoil3/gif/j;-><init>(Lcoil3/gif/k;)V

    .line 6
    const/4 v1, 0x1

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-static {v2, v0, p1, v1, v2}, Lkotlinx/coroutines/j2;->c(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method
