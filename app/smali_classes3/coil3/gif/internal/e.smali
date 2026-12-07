.class public final Lcoil3/gif/internal/e;
.super Ljava/lang/Object;
.source "utils.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcoil3/gif/internal/e$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0001\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a/\u0010\t\u001a\u00020\u00082\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0001\u00a2\u0006\u0004\u0008\t\u0010\n\u001a/\u0010\u000c\u001a\u00020\u000b2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0000\u00a2\u0006\u0004\u0008\u000c\u0010\r\u001a\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u000eH\u0000\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\"\u0018\u0010\u0016\u001a\u00020\u0013*\u00020\u00128@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0017"
    }
    d2 = {
        "Lcoil3/gif/h;",
        "Landroid/graphics/PostProcessor;",
        "d",
        "(Lcoil3/gif/h;)Landroid/graphics/PostProcessor;",
        "Lkotlin/Function0;",
        "",
        "onStart",
        "onEnd",
        "Landroid/graphics/drawable/Animatable2$AnimationCallback;",
        "b",
        "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Landroid/graphics/drawable/Animatable2$AnimationCallback;",
        "Landroidx/vectordrawable/graphics/drawable/b$a;",
        "c",
        "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Landroidx/vectordrawable/graphics/drawable/b$a;",
        "Lokio/n;",
        "Ljava/nio/ByteBuffer;",
        "g",
        "(Lokio/n;)Ljava/nio/ByteBuffer;",
        "Lcoil3/gif/n;",
        "",
        "f",
        "(Lcoil3/gif/n;)I",
        "flag",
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
.method public static synthetic a(Lcoil3/gif/h;Landroid/graphics/Canvas;)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Lcoil3/gif/internal/e;->e(Lcoil3/gif/h;Landroid/graphics/Canvas;)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final b(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Landroid/graphics/drawable/Animatable2$AnimationCallback;
    .locals 1
    .param p0    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x17
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)",
            "Landroid/graphics/drawable/Animatable2$AnimationCallback;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcoil3/gif/internal/e$b;

    .line 3
    invoke-direct {v0, p0, p1}, Lcoil3/gif/internal/e$b;-><init>(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V

    .line 6
    return-object v0
.end method

.method public static final c(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Landroidx/vectordrawable/graphics/drawable/b$a;
    .locals 1
    .param p0    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/vectordrawable/graphics/drawable/b$a;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcoil3/gif/internal/e$c;

    .line 3
    invoke-direct {v0, p0, p1}, Lcoil3/gif/internal/e$c;-><init>(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V

    .line 6
    return-object v0
.end method

.method public static final d(Lcoil3/gif/h;)Landroid/graphics/PostProcessor;
    .locals 1
    .param p0    # Lcoil3/gif/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1c
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcoil3/gif/internal/d;

    .line 3
    invoke-direct {v0, p0}, Lcoil3/gif/internal/d;-><init>(Lcoil3/gif/h;)V

    .line 6
    return-object v0
.end method

.method private static final e(Lcoil3/gif/h;Landroid/graphics/Canvas;)I
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Lcoil3/gif/h;->a(Landroid/graphics/Canvas;)Lcoil3/gif/n;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcoil3/gif/internal/e;->f(Lcoil3/gif/n;)I

    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static final f(Lcoil3/gif/n;)I
    .locals 1
    .param p0    # Lcoil3/gif/n;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    sget-object v0, Lcoil3/gif/internal/e$a;->a:[I

    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result p0

    .line 7
    aget p0, v0, p0

    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p0, v0, :cond_2

    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p0, v0, :cond_1

    .line 15
    const/4 v0, 0x3

    .line 16
    if-ne p0, v0, :cond_0

    .line 18
    const/4 p0, -0x1

    .line 19
    return p0

    .line 20
    :cond_0
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    .line 22
    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 25
    throw p0

    .line 26
    :cond_1
    const/4 p0, -0x3

    .line 27
    return p0

    .line 28
    :cond_2
    const/4 p0, 0x0

    .line 29
    return p0
.end method

.method public static final g(Lokio/n;)Ljava/nio/ByteBuffer;
    .locals 2
    .param p0    # Lokio/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-wide v0, 0x7fffffffffffffffL

    .line 6
    invoke-interface {p0, v0, v1}, Lokio/n;->request(J)Z

    .line 9
    invoke-interface {p0}, Lokio/n;->getBuffer()Lokio/l;

    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lokio/l;->size()J

    .line 16
    move-result-wide v0

    .line 17
    long-to-int v0, v0

    .line 18
    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocateDirect(I)Ljava/nio/ByteBuffer;

    .line 21
    move-result-object v0

    .line 22
    :goto_0
    invoke-interface {p0}, Lokio/n;->getBuffer()Lokio/l;

    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Lokio/l;->c4()Z

    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_0

    .line 32
    invoke-interface {p0}, Lokio/n;->getBuffer()Lokio/l;

    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v1, v0}, Lokio/l;->read(Ljava/nio/ByteBuffer;)I

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 43
    return-object v0
.end method
