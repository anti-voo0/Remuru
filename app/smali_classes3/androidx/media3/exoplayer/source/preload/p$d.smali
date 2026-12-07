.class final Landroidx/media3/exoplayer/source/preload/p$d;
.super Ljava/lang/Object;
.source "DefaultPreloadManager.java"

# interfaces
.implements Landroidx/media3/exoplayer/source/preload/l0$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/preload/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "d"
.end annotation


# instance fields
.field final synthetic a:Landroidx/media3/exoplayer/source/preload/p;


# direct methods
.method private constructor <init>(Landroidx/media3/exoplayer/source/preload/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/p$d;->a:Landroidx/media3/exoplayer/source/preload/p;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/source/preload/p;Landroidx/media3/exoplayer/source/preload/p$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/preload/p$d;-><init>(Landroidx/media3/exoplayer/source/preload/p;)V

    return-void
.end method

.method public static synthetic e(Landroidx/media3/exoplayer/source/preload/p$g;Landroidx/media3/exoplayer/source/preload/p$g;)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1, p0}, Landroidx/media3/exoplayer/source/preload/p$g;->equals(Ljava/lang/Object;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic f(Landroidx/media3/exoplayer/source/preload/p$g;Landroidx/media3/exoplayer/source/preload/p$g;)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1, p0}, Landroidx/media3/exoplayer/source/preload/p$g;->equals(Ljava/lang/Object;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic g(Landroidx/media3/exoplayer/source/preload/p$g;Landroidx/media3/exoplayer/source/preload/p$g;)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1, p0}, Landroidx/media3/exoplayer/source/preload/p$g;->equals(Ljava/lang/Object;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method


# virtual methods
.method public a(Landroidx/media3/common/z0;JJF)V
    .locals 0

    .prologue
    .line 1
    const/high16 p2, 0x42c80000    # 100.0f

    .line 3
    cmpl-float p2, p6, p2

    .line 5
    if-nez p2, :cond_1

    .line 7
    iget-object p2, p0, Landroidx/media3/exoplayer/source/preload/p$d;->a:Landroidx/media3/exoplayer/source/preload/p;

    .line 9
    invoke-virtual {p2, p1}, Landroidx/media3/exoplayer/source/preload/l;->v(Landroidx/media3/common/z0;)Ljava/lang/Object;

    .line 12
    move-result-object p2

    .line 13
    check-cast p2, Landroidx/media3/exoplayer/source/preload/p$g;

    .line 15
    if-eqz p2, :cond_1

    .line 17
    invoke-static {p2}, Landroidx/media3/exoplayer/source/preload/p$g;->a(Landroidx/media3/exoplayer/source/preload/p$g;)Z

    .line 20
    move-result p3

    .line 21
    if-nez p3, :cond_0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object p3, p0, Landroidx/media3/exoplayer/source/preload/p$d;->a:Landroidx/media3/exoplayer/source/preload/p;

    .line 26
    new-instance p4, Landroidx/media3/exoplayer/source/preload/y;

    .line 28
    invoke-direct {p4, p2}, Landroidx/media3/exoplayer/source/preload/y;-><init>(Landroidx/media3/exoplayer/source/preload/p$g;)V

    .line 31
    invoke-virtual {p3, p1, p4}, Landroidx/media3/exoplayer/source/preload/l;->B(Landroidx/media3/common/z0;Lcom/google/common/base/k0;)V

    .line 34
    :cond_1
    :goto_0
    return-void
.end method

.method public b(Landroidx/media3/common/z0;Ljava/io/IOException;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/p$d;->a:Landroidx/media3/exoplayer/source/preload/p;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/preload/l;->v(Landroidx/media3/common/z0;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/media3/exoplayer/source/preload/p$g;

    .line 9
    if-eqz v0, :cond_1

    .line 11
    invoke-static {v0}, Landroidx/media3/exoplayer/source/preload/p$g;->a(Landroidx/media3/exoplayer/source/preload/p$g;)Z

    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance v1, Landroidx/media3/exoplayer/source/preload/PreloadException;

    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-direct {v1, p1, v2, p2}, Landroidx/media3/exoplayer/source/preload/PreloadException;-><init>(Landroidx/media3/common/z0;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 24
    iget-object p2, p0, Landroidx/media3/exoplayer/source/preload/p$d;->a:Landroidx/media3/exoplayer/source/preload/p;

    .line 26
    new-instance v2, Landroidx/media3/exoplayer/source/preload/x;

    .line 28
    invoke-direct {v2, v0}, Landroidx/media3/exoplayer/source/preload/x;-><init>(Landroidx/media3/exoplayer/source/preload/p$g;)V

    .line 31
    invoke-virtual {p2, v1, p1, v2}, Landroidx/media3/exoplayer/source/preload/l;->D(Landroidx/media3/exoplayer/source/preload/PreloadException;Landroidx/media3/common/z0;Lcom/google/common/base/k0;)V

    .line 34
    :cond_1
    :goto_0
    return-void
.end method

.method public c(Landroidx/media3/common/z0;Ljava/io/IOException;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/p$d;->a:Landroidx/media3/exoplayer/source/preload/p;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/preload/l;->v(Landroidx/media3/common/z0;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/media3/exoplayer/source/preload/p$g;

    .line 9
    if-eqz v0, :cond_1

    .line 11
    invoke-static {v0}, Landroidx/media3/exoplayer/source/preload/p$g;->a(Landroidx/media3/exoplayer/source/preload/p$g;)Z

    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance v1, Landroidx/media3/exoplayer/source/preload/PreloadException;

    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-direct {v1, p1, v2, p2}, Landroidx/media3/exoplayer/source/preload/PreloadException;-><init>(Landroidx/media3/common/z0;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 24
    iget-object p2, p0, Landroidx/media3/exoplayer/source/preload/p$d;->a:Landroidx/media3/exoplayer/source/preload/p;

    .line 26
    new-instance v2, Landroidx/media3/exoplayer/source/preload/z;

    .line 28
    invoke-direct {v2, v0}, Landroidx/media3/exoplayer/source/preload/z;-><init>(Landroidx/media3/exoplayer/source/preload/p$g;)V

    .line 31
    invoke-virtual {p2, v1, p1, v2}, Landroidx/media3/exoplayer/source/preload/l;->D(Landroidx/media3/exoplayer/source/preload/PreloadException;Landroidx/media3/common/z0;Lcom/google/common/base/k0;)V

    .line 34
    :cond_1
    :goto_0
    return-void
.end method

.method public d(Landroidx/media3/common/z0;Landroidx/media3/common/z0;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/p$d;->a:Landroidx/media3/exoplayer/source/preload/p;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/preload/l;->v(Landroidx/media3/common/z0;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/media3/exoplayer/source/preload/p$g;

    .line 9
    if-eqz v0, :cond_1

    .line 11
    invoke-static {v0}, Landroidx/media3/exoplayer/source/preload/p$g;->a(Landroidx/media3/exoplayer/source/preload/p$g;)Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/p$d;->a:Landroidx/media3/exoplayer/source/preload/p;

    .line 20
    invoke-static {v0}, Landroidx/media3/exoplayer/source/preload/p;->Y(Landroidx/media3/exoplayer/source/preload/p;)Landroidx/media3/exoplayer/source/preload/c1$b;

    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0, p2}, Landroidx/media3/exoplayer/source/preload/c1$b;->j(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/source/preload/c1;

    .line 27
    move-result-object p2

    .line 28
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/p$d;->a:Landroidx/media3/exoplayer/source/preload/p;

    .line 30
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/source/preload/l;->F(Landroidx/media3/common/z0;Landroidx/media3/exoplayer/source/s0;)V

    .line 33
    :cond_1
    :goto_0
    return-void
.end method
