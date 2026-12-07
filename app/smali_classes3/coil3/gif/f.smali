.class public final Lcoil3/gif/f;
.super Ljava/lang/Object;
.source "AnimatedImageDecoder.kt"

# interfaces
.implements Lcoil3/decode/k;


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x1c
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcoil3/gif/f$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAnimatedImageDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedImageDecoder.kt\ncoil3/gif/AnimatedImageDecoder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ImageDecoder.kt\nandroidx/core/graphics/ImageDecoderKt\n*L\n1#1,162:1\n1#2:163\n52#3:164\n*S KotlinDebug\n*F\n+ 1 AnimatedImageDecoder.kt\ncoil3/gif/AnimatedImageDecoder\n*L\n61#1:164\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0007\u0018\u00002\u00020\u0001:\u0001\u0013B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0013\u0010\u000c\u001a\u00020\u000b*\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0018\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0082@\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012H\u0096@\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019\u00a8\u0006\u001a"
    }
    d2 = {
        "Lcoil3/gif/f;",
        "Lcoil3/decode/k;",
        "Lcoil3/decode/u;",
        "source",
        "Lcoil3/request/p;",
        "options",
        "",
        "enforceMinimumFrameDelay",
        "<init>",
        "(Lcoil3/decode/u;Lcoil3/request/p;Z)V",
        "Landroid/graphics/ImageDecoder;",
        "",
        "f",
        "(Landroid/graphics/ImageDecoder;)V",
        "Landroid/graphics/drawable/Drawable;",
        "baseDrawable",
        "h",
        "(Landroid/graphics/drawable/Drawable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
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
        "SMAP\nAnimatedImageDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedImageDecoder.kt\ncoil3/gif/AnimatedImageDecoder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ImageDecoder.kt\nandroidx/core/graphics/ImageDecoderKt\n*L\n1#1,162:1\n1#2:163\n52#3:164\n*S KotlinDebug\n*F\n+ 1 AnimatedImageDecoder.kt\ncoil3/gif/AnimatedImageDecoder\n*L\n61#1:164\n*E\n"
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
    iput-object p1, p0, Lcoil3/gif/f;->a:Lcoil3/decode/u;

    .line 3
    iput-object p2, p0, Lcoil3/gif/f;->b:Lcoil3/request/p;

    .line 4
    iput-boolean p3, p0, Lcoil3/gif/f;->c:Z

    return-void
.end method

.method public synthetic constructor <init>(Lcoil3/decode/u;Lcoil3/request/p;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    .line 5
    sget p3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 p4, 0x22

    if-ge p3, p4, :cond_0

    const/4 p3, 0x1

    goto :goto_0

    :cond_0
    const/4 p3, 0x0

    .line 6
    :cond_1
    :goto_0
    invoke-direct {p0, p1, p2, p3}, Lcoil3/gif/f;-><init>(Lcoil3/decode/u;Lcoil3/request/p;Z)V

    return-void
.end method

.method public static synthetic b(Lcoil3/gif/f;Lkotlin/jvm/internal/Ref$BooleanRef;)Landroid/graphics/drawable/Drawable;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Lcoil3/gif/f;->g(Lcoil3/gif/f;Lkotlin/jvm/internal/Ref$BooleanRef;)Landroid/graphics/drawable/Drawable;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic c(Lcoil3/gif/f;Landroid/graphics/ImageDecoder;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcoil3/gif/f;->f(Landroid/graphics/ImageDecoder;)V

    .line 4
    return-void
.end method

.method public static final synthetic d(Lcoil3/gif/f;)Lcoil3/request/p;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcoil3/gif/f;->b:Lcoil3/request/p;

    .line 3
    return-object p0
.end method

.method public static final synthetic e(Lcoil3/gif/f;Landroid/graphics/drawable/Drawable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcoil3/gif/f;->h(Landroid/graphics/drawable/Drawable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final f(Landroid/graphics/ImageDecoder;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcoil3/gif/f;->b:Lcoil3/request/p;

    .line 3
    invoke-static {v0}, Lcoil3/request/k;->F(Lcoil3/request/p;)Landroid/graphics/Bitmap$Config;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lcoil3/util/b;->e(Landroid/graphics/Bitmap$Config;)Z

    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x1

    .line 12
    if-eqz v0, :cond_0

    .line 14
    const/4 v0, 0x3

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move v0, v1

    .line 17
    :goto_0
    invoke-static {p1, v0}, Lcoil3/decode/y;->a(Landroid/graphics/ImageDecoder;I)V

    .line 20
    iget-object v0, p0, Lcoil3/gif/f;->b:Lcoil3/request/p;

    .line 22
    invoke-static {v0}, Lcoil3/request/k;->D(Lcoil3/request/p;)Z

    .line 25
    move-result v0

    .line 26
    xor-int/2addr v0, v1

    .line 27
    invoke-static {p1, v0}, Lcoil3/decode/z;->a(Landroid/graphics/ImageDecoder;I)V

    .line 30
    iget-object v0, p0, Lcoil3/gif/f;->b:Lcoil3/request/p;

    .line 32
    invoke-static {v0}, Lcoil3/request/k;->I(Lcoil3/request/p;)Landroid/graphics/ColorSpace;

    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_1

    .line 38
    iget-object v0, p0, Lcoil3/gif/f;->b:Lcoil3/request/p;

    .line 40
    invoke-static {v0}, Lcoil3/request/k;->I(Lcoil3/request/p;)Landroid/graphics/ColorSpace;

    .line 43
    move-result-object v0

    .line 44
    invoke-static {p1, v0}, Lcoil3/decode/a0;->a(Landroid/graphics/ImageDecoder;Landroid/graphics/ColorSpace;)V

    .line 47
    :cond_1
    iget-object v0, p0, Lcoil3/gif/f;->b:Lcoil3/request/p;

    .line 49
    invoke-static {v0}, Lcoil3/gif/l;->d(Lcoil3/request/p;)Lcoil3/gif/h;

    .line 52
    move-result-object v0

    .line 53
    if-eqz v0, :cond_2

    .line 55
    new-instance v1, Lcoil3/gif/internal/d;

    .line 57
    invoke-direct {v1, v0}, Lcoil3/gif/internal/d;-><init>(Lcoil3/gif/h;)V

    .line 60
    goto :goto_1

    .line 61
    :cond_2
    const/4 v1, 0x0

    .line 62
    :goto_1
    invoke-static {p1, v1}, Lcoil3/gif/a;->a(Landroid/graphics/ImageDecoder;Landroid/graphics/PostProcessor;)V

    .line 65
    return-void
.end method

.method private static final g(Lcoil3/gif/f;Lkotlin/jvm/internal/Ref$BooleanRef;)Landroid/graphics/drawable/Drawable;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcoil3/gif/f;->a:Lcoil3/decode/u;

    .line 3
    iget-boolean v1, p0, Lcoil3/gif/f;->c:Z

    .line 5
    invoke-static {v0, v1}, Lcoil3/gif/internal/b;->a(Lcoil3/decode/u;Z)Lcoil3/decode/u;

    .line 8
    move-result-object v0

    .line 9
    :try_start_0
    iget-object v1, p0, Lcoil3/gif/f;->b:Lcoil3/request/p;

    .line 11
    const/4 v2, 0x1

    .line 12
    invoke-static {v0, v1, v2}, Lcoil3/decode/l0;->b(Lcoil3/decode/u;Lcoil3/request/p;Z)Landroid/graphics/ImageDecoder$Source;

    .line 15
    move-result-object v1

    .line 16
    if-nez v1, :cond_0

    .line 18
    invoke-interface {v0}, Lcoil3/decode/u;->source()Lokio/n;

    .line 21
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    :try_start_1
    invoke-static {v1}, Lcoil3/gif/internal/e;->g(Lokio/n;)Ljava/nio/ByteBuffer;

    .line 25
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 26
    :try_start_2
    invoke-interface {v1}, Ljava/io/Closeable;->close()V

    .line 29
    invoke-static {v2}, Lcoil3/decode/j0;->a(Ljava/nio/ByteBuffer;)Landroid/graphics/ImageDecoder$Source;

    .line 32
    move-result-object v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 33
    goto :goto_0

    .line 34
    :catchall_0
    move-exception p0

    .line 35
    goto :goto_1

    .line 36
    :catchall_1
    move-exception p0

    .line 37
    :try_start_3
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 38
    :catchall_2
    move-exception p1

    .line 39
    :try_start_4
    invoke-static {v1, p0}, Lkotlin/io/CloseableKt;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 42
    throw p1

    .line 43
    :cond_0
    :goto_0
    new-instance v2, Lcoil3/gif/f$c;

    .line 45
    invoke-direct {v2, p0, p1}, Lcoil3/gif/f$c;-><init>(Lcoil3/gif/f;Lkotlin/jvm/internal/Ref$BooleanRef;)V

    .line 48
    invoke-static {v2}, Landroidx/core/graphics/i;->a(Ljava/lang/Object;)Landroid/graphics/ImageDecoder$OnHeaderDecodedListener;

    .line 51
    move-result-object p0

    .line 52
    invoke-static {v1, p0}, Landroidx/core/graphics/j;->a(Landroid/graphics/ImageDecoder$Source;Landroid/graphics/ImageDecoder$OnHeaderDecodedListener;)Landroid/graphics/drawable/Drawable;

    .line 55
    move-result-object p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 56
    invoke-static {v0}, Landroidx/activity/c1;->a(Ljava/lang/Object;)V

    .line 59
    return-object p0

    .line 60
    :goto_1
    :try_start_5
    throw p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 61
    :catchall_3
    move-exception p1

    .line 62
    invoke-static {v0, p0}, Lkotlin/jdk7/AutoCloseableKt;->c(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 65
    throw p1
.end method

.method private final h(Landroid/graphics/drawable/Drawable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/drawable/Drawable;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroid/graphics/drawable/Drawable;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p2, Lcoil3/gif/f$d;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcoil3/gif/f$d;

    .line 8
    iget v1, v0, Lcoil3/gif/f$d;->e:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcoil3/gif/f$d;->e:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcoil3/gif/f$d;

    .line 22
    invoke-direct {v0, p0, p2}, Lcoil3/gif/f$d;-><init>(Lcoil3/gif/f;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p2, v0, Lcoil3/gif/f$d;->c:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Lcoil3/gif/f$d;->e:I

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 34
    if-ne v2, v3, :cond_1

    .line 36
    iget-object p1, v0, Lcoil3/gif/f$d;->b:Ljava/lang/Object;

    .line 38
    check-cast p1, Landroid/graphics/drawable/Drawable;

    .line 40
    iget-object v0, v0, Lcoil3/gif/f$d;->a:Ljava/lang/Object;

    .line 42
    check-cast v0, Lcoil3/gif/f;

    .line 44
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 47
    goto :goto_2

    .line 48
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 50
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    throw p1

    .line 56
    :cond_2
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 59
    invoke-static {p1}, Lcoil3/gif/b;->a(Ljava/lang/Object;)Z

    .line 62
    move-result p2

    .line 63
    if-nez p2, :cond_3

    .line 65
    return-object p1

    .line 66
    :cond_3
    invoke-static {p1}, Lcoil3/gif/c;->a(Ljava/lang/Object;)Landroid/graphics/drawable/AnimatedImageDrawable;

    .line 69
    move-result-object p2

    .line 70
    iget-object v2, p0, Lcoil3/gif/f;->b:Lcoil3/request/p;

    .line 72
    invoke-static {v2}, Lcoil3/gif/l;->l(Lcoil3/request/p;)I

    .line 75
    move-result v2

    .line 76
    invoke-static {p2, v2}, Lcoil3/gif/d;->a(Landroid/graphics/drawable/AnimatedImageDrawable;I)V

    .line 79
    iget-object p2, p0, Lcoil3/gif/f;->b:Lcoil3/request/p;

    .line 81
    invoke-static {p2}, Lcoil3/gif/l;->j(Lcoil3/request/p;)Lkotlin/jvm/functions/Function0;

    .line 84
    move-result-object p2

    .line 85
    iget-object v2, p0, Lcoil3/gif/f;->b:Lcoil3/request/p;

    .line 87
    invoke-static {v2}, Lcoil3/gif/l;->g(Lcoil3/request/p;)Lkotlin/jvm/functions/Function0;

    .line 90
    move-result-object v2

    .line 91
    if-nez p2, :cond_5

    .line 93
    if-eqz v2, :cond_4

    .line 95
    goto :goto_1

    .line 96
    :cond_4
    move-object v0, p0

    .line 97
    goto :goto_2

    .line 98
    :cond_5
    :goto_1
    invoke-static {}, Lkotlinx/coroutines/j1;->e()Lkotlinx/coroutines/w2;

    .line 101
    move-result-object v4

    .line 102
    invoke-virtual {v4}, Lkotlinx/coroutines/w2;->U0()Lkotlinx/coroutines/w2;

    .line 105
    move-result-object v4

    .line 106
    new-instance v5, Lcoil3/gif/f$e;

    .line 108
    const/4 v6, 0x0

    .line 109
    invoke-direct {v5, p1, p2, v2, v6}, Lcoil3/gif/f$e;-><init>(Landroid/graphics/drawable/Drawable;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)V

    .line 112
    iput-object p0, v0, Lcoil3/gif/f$d;->a:Ljava/lang/Object;

    .line 114
    iput-object p1, v0, Lcoil3/gif/f$d;->b:Ljava/lang/Object;

    .line 116
    iput v3, v0, Lcoil3/gif/f$d;->e:I

    .line 118
    invoke-static {v4, v5, v0}, Lkotlinx/coroutines/i;->h(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 121
    move-result-object p2

    .line 122
    if-ne p2, v1, :cond_4

    .line 124
    return-object v1

    .line 125
    :goto_2
    new-instance p2, Lcoil3/size/h;

    .line 127
    iget-object v0, v0, Lcoil3/gif/f;->b:Lcoil3/request/p;

    .line 129
    invoke-virtual {v0}, Lcoil3/request/p;->k()Lcoil3/size/f;

    .line 132
    move-result-object v0

    .line 133
    invoke-direct {p2, p1, v0}, Lcoil3/size/h;-><init>(Landroid/graphics/drawable/Drawable;Lcoil3/size/f;)V

    .line 136
    return-object p2
.end method


# virtual methods
.method public a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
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
    instance-of v0, p1, Lcoil3/gif/f$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcoil3/gif/f$b;

    .line 8
    iget v1, v0, Lcoil3/gif/f$b;->e:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcoil3/gif/f$b;->e:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcoil3/gif/f$b;

    .line 22
    invoke-direct {v0, p0, p1}, Lcoil3/gif/f$b;-><init>(Lcoil3/gif/f;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p1, v0, Lcoil3/gif/f$b;->c:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Lcoil3/gif/f$b;->e:I

    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_3

    .line 36
    if-eq v2, v5, :cond_2

    .line 38
    if-ne v2, v3, :cond_1

    .line 40
    iget-object v0, v0, Lcoil3/gif/f$b;->a:Ljava/lang/Object;

    .line 42
    check-cast v0, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 44
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 47
    goto :goto_3

    .line 48
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 50
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    throw p1

    .line 56
    :cond_2
    iget-object v2, v0, Lcoil3/gif/f$b;->b:Ljava/lang/Object;

    .line 58
    check-cast v2, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 60
    iget-object v5, v0, Lcoil3/gif/f$b;->a:Ljava/lang/Object;

    .line 62
    check-cast v5, Lcoil3/gif/f;

    .line 64
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 67
    goto :goto_1

    .line 68
    :cond_3
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 71
    new-instance p1, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 73
    invoke-direct {p1}, Lkotlin/jvm/internal/Ref$BooleanRef;-><init>()V

    .line 76
    new-instance v2, Lcoil3/gif/e;

    .line 78
    invoke-direct {v2, p0, p1}, Lcoil3/gif/e;-><init>(Lcoil3/gif/f;Lkotlin/jvm/internal/Ref$BooleanRef;)V

    .line 81
    iput-object p0, v0, Lcoil3/gif/f$b;->a:Ljava/lang/Object;

    .line 83
    iput-object p1, v0, Lcoil3/gif/f$b;->b:Ljava/lang/Object;

    .line 85
    iput v5, v0, Lcoil3/gif/f$b;->e:I

    .line 87
    invoke-static {v4, v2, v0, v5, v4}, Lkotlinx/coroutines/j2;->c(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 90
    move-result-object v2

    .line 91
    if-ne v2, v1, :cond_4

    .line 93
    goto :goto_2

    .line 94
    :cond_4
    move-object v5, v2

    .line 95
    move-object v2, p1

    .line 96
    move-object p1, v5

    .line 97
    move-object v5, p0

    .line 98
    :goto_1
    check-cast p1, Landroid/graphics/drawable/Drawable;

    .line 100
    iput-object v2, v0, Lcoil3/gif/f$b;->a:Ljava/lang/Object;

    .line 102
    iput-object v4, v0, Lcoil3/gif/f$b;->b:Ljava/lang/Object;

    .line 104
    iput v3, v0, Lcoil3/gif/f$b;->e:I

    .line 106
    invoke-direct {v5, p1, v0}, Lcoil3/gif/f;->h(Landroid/graphics/drawable/Drawable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 109
    move-result-object p1

    .line 110
    if-ne p1, v1, :cond_5

    .line 112
    :goto_2
    return-object v1

    .line 113
    :cond_5
    move-object v0, v2

    .line 114
    :goto_3
    check-cast p1, Landroid/graphics/drawable/Drawable;

    .line 116
    invoke-static {p1}, Lcoil3/x;->e(Landroid/graphics/drawable/Drawable;)Lcoil3/n;

    .line 119
    move-result-object p1

    .line 120
    iget-boolean v0, v0, Lkotlin/jvm/internal/Ref$BooleanRef;->a:Z

    .line 122
    new-instance v1, Lcoil3/decode/i;

    .line 124
    invoke-direct {v1, p1, v0}, Lcoil3/decode/i;-><init>(Lcoil3/n;Z)V

    .line 127
    return-object v1
.end method
