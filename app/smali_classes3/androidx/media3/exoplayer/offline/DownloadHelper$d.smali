.class public final Landroidx/media3/exoplayer/offline/DownloadHelper$d;
.super Ljava/lang/Object;
.source "DownloadHelper.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/offline/DownloadHelper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation


# instance fields
.field private a:Landroidx/media3/datasource/o$a;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private b:Landroidx/media3/exoplayer/m5;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private c:Landroidx/media3/common/t4;

.field private d:Landroidx/media3/exoplayer/drm/r;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private e:Lcom/google/common/base/s0;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/base/s0<",
            "Landroidx/media3/exoplayer/util/c;",
            ">;"
        }
    .end annotation
.end field

.field private f:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    sget-object v0, Landroidx/media3/exoplayer/offline/DownloadHelper;->r:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 6
    iput-object v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->c:Landroidx/media3/common/t4;

    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->e:Lcom/google/common/base/s0;

    .line 11
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/offline/DownloadHelper;
    .locals 9

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {v0}, Landroidx/media3/exoplayer/offline/DownloadHelper;->f(Landroidx/media3/common/z0$h;)Z

    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-nez v0, :cond_1

    .line 13
    iget-object v2, p0, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->a:Landroidx/media3/datasource/o$a;

    .line 15
    if-eqz v2, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v2, v1

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const/4 v2, 0x1

    .line 21
    :goto_1
    invoke-static {v2}, Lcom/google/common/base/j0;->d(Z)V

    .line 24
    new-instance v3, Landroidx/media3/exoplayer/offline/DownloadHelper;

    .line 26
    const/4 v2, 0x0

    .line 27
    if-eqz v0, :cond_2

    .line 29
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->a:Landroidx/media3/datasource/o$a;

    .line 31
    if-nez v0, :cond_2

    .line 33
    move-object v5, v2

    .line 34
    goto :goto_2

    .line 35
    :cond_2
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->a:Landroidx/media3/datasource/o$a;

    .line 37
    iget-object v4, p0, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->d:Landroidx/media3/exoplayer/drm/r;

    .line 39
    iget-object v5, p0, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->e:Lcom/google/common/base/s0;

    .line 41
    invoke-static {p1, v0, v4, v5}, Landroidx/media3/exoplayer/offline/DownloadHelper;->g(Landroidx/media3/common/z0;Landroidx/media3/datasource/o$a;Landroidx/media3/exoplayer/drm/r;Lcom/google/common/base/s0;)Landroidx/media3/exoplayer/source/s0;

    .line 44
    move-result-object v0

    .line 45
    move-object v5, v0

    .line 46
    :goto_2
    iget-object v6, p0, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->c:Landroidx/media3/common/t4;

    .line 48
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->b:Landroidx/media3/exoplayer/m5;

    .line 50
    if-eqz v0, :cond_3

    .line 52
    new-instance v1, Landroidx/media3/exoplayer/j$b;

    .line 54
    invoke-direct {v1, v0}, Landroidx/media3/exoplayer/j$b;-><init>(Landroidx/media3/exoplayer/m5;)V

    .line 57
    invoke-virtual {v1}, Landroidx/media3/exoplayer/j$b;->d()Landroidx/media3/exoplayer/j;

    .line 60
    move-result-object v0

    .line 61
    :goto_3
    move-object v7, v0

    .line 62
    goto :goto_4

    .line 63
    :cond_3
    new-instance v0, Landroidx/media3/exoplayer/offline/DownloadHelper$g;

    .line 65
    new-array v1, v1, [Landroidx/media3/exoplayer/i5;

    .line 67
    invoke-direct {v0, v1, v2}, Landroidx/media3/exoplayer/offline/DownloadHelper$g;-><init>([Landroidx/media3/exoplayer/i5;Landroidx/media3/exoplayer/offline/DownloadHelper$a;)V

    .line 70
    goto :goto_3

    .line 71
    :goto_4
    iget-boolean v8, p0, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->f:Z

    .line 73
    move-object v4, p1

    .line 74
    invoke-direct/range {v3 .. v8}, Landroidx/media3/exoplayer/offline/DownloadHelper;-><init>(Landroidx/media3/common/z0;Landroidx/media3/exoplayer/source/s0;Landroidx/media3/common/t4;Landroidx/media3/exoplayer/j5;Z)V

    .line 77
    return-object v3
.end method

.method public b(Landroidx/media3/exoplayer/source/s0;)Landroidx/media3/exoplayer/offline/DownloadHelper;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/offline/DownloadHelper;

    .line 3
    invoke-interface {p1}, Landroidx/media3/exoplayer/source/s0;->b()Landroidx/media3/common/z0;

    .line 6
    move-result-object v1

    .line 7
    iget-object v3, p0, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->c:Landroidx/media3/common/t4;

    .line 9
    iget-object v2, p0, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->b:Landroidx/media3/exoplayer/m5;

    .line 11
    if-eqz v2, :cond_0

    .line 13
    new-instance v4, Landroidx/media3/exoplayer/j$b;

    .line 15
    invoke-direct {v4, v2}, Landroidx/media3/exoplayer/j$b;-><init>(Landroidx/media3/exoplayer/m5;)V

    .line 18
    invoke-virtual {v4}, Landroidx/media3/exoplayer/j$b;->d()Landroidx/media3/exoplayer/j;

    .line 21
    move-result-object v2

    .line 22
    :goto_0
    move-object v4, v2

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    new-instance v2, Landroidx/media3/exoplayer/offline/DownloadHelper$g;

    .line 26
    const/4 v4, 0x0

    .line 27
    new-array v4, v4, [Landroidx/media3/exoplayer/i5;

    .line 29
    const/4 v5, 0x0

    .line 30
    invoke-direct {v2, v4, v5}, Landroidx/media3/exoplayer/offline/DownloadHelper$g;-><init>([Landroidx/media3/exoplayer/i5;Landroidx/media3/exoplayer/offline/DownloadHelper$a;)V

    .line 33
    goto :goto_0

    .line 34
    :goto_1
    iget-boolean v5, p0, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->f:Z

    .line 36
    move-object v2, p1

    .line 37
    invoke-direct/range {v0 .. v5}, Landroidx/media3/exoplayer/offline/DownloadHelper;-><init>(Landroidx/media3/common/z0;Landroidx/media3/exoplayer/source/s0;Landroidx/media3/common/t4;Landroidx/media3/exoplayer/j5;Z)V

    .line 40
    return-object v0
.end method

.method public c(Landroidx/media3/datasource/o$a;)Landroidx/media3/exoplayer/offline/DownloadHelper$d;
    .locals 0
    .param p1    # Landroidx/media3/datasource/o$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->a:Landroidx/media3/datasource/o$a;

    .line 3
    return-object p0
.end method

.method public d(Z)Landroidx/media3/exoplayer/offline/DownloadHelper$d;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->f:Z

    .line 3
    return-object p0
.end method

.method public e(Landroidx/media3/exoplayer/drm/r;)Landroidx/media3/exoplayer/offline/DownloadHelper$d;
    .locals 0
    .param p1    # Landroidx/media3/exoplayer/drm/r;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->d:Landroidx/media3/exoplayer/drm/r;

    .line 3
    return-object p0
.end method

.method public f(Lcom/google/common/base/s0;)Landroidx/media3/exoplayer/offline/DownloadHelper$d;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/base/s0<",
            "Landroidx/media3/exoplayer/util/c;",
            ">;)",
            "Landroidx/media3/exoplayer/offline/DownloadHelper$d;"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->e:Lcom/google/common/base/s0;

    .line 3
    return-object p0
.end method

.method public g(Landroidx/media3/exoplayer/m5;)Landroidx/media3/exoplayer/offline/DownloadHelper$d;
    .locals 0
    .param p1    # Landroidx/media3/exoplayer/m5;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->b:Landroidx/media3/exoplayer/m5;

    .line 3
    return-object p0
.end method

.method public h(Landroidx/media3/common/t4;)Landroidx/media3/exoplayer/offline/DownloadHelper$d;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->c:Landroidx/media3/common/t4;

    .line 3
    return-object p0
.end method
