.class public final Landroidx/media3/exoplayer/offline/DownloadHelper;
.super Ljava/lang/Object;
.source "DownloadHelper.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/offline/DownloadHelper$d;,
        Landroidx/media3/exoplayer/offline/DownloadHelper$c;,
        Landroidx/media3/exoplayer/offline/DownloadHelper$e;,
        Landroidx/media3/exoplayer/offline/DownloadHelper$b;,
        Landroidx/media3/exoplayer/offline/DownloadHelper$f;,
        Landroidx/media3/exoplayer/offline/DownloadHelper$g;,
        Landroidx/media3/exoplayer/offline/DownloadHelper$LiveContentUnsupportedException;
    }
.end annotation


# static fields
.field public static final r:Landroidx/media3/exoplayer/trackselection/o$e;

.field public static final s:Landroidx/media3/exoplayer/trackselection/o$e;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field private static final t:I = 0x0

.field private static final u:I = 0x1

.field private static final v:I = 0x2

.field private static final w:Ljava/lang/String;


# instance fields
.field private final a:Landroidx/media3/common/z0$h;

.field private final b:Landroidx/media3/exoplayer/source/s0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final c:I

.field private final d:Landroidx/media3/exoplayer/trackselection/o;

.field private final e:Landroidx/media3/exoplayer/j5;

.field private final f:Z

.field private final g:Landroid/util/SparseIntArray;

.field private final h:Landroid/os/Handler;

.field private final i:Landroidx/media3/common/o4$d;

.field private j:Z

.field private k:Z

.field private l:Landroidx/media3/exoplayer/offline/DownloadHelper$b;

.field private m:Landroidx/media3/exoplayer/offline/DownloadHelper$f;

.field private n:[Landroidx/media3/exoplayer/source/f2;

.field private o:[Landroidx/media3/exoplayer/trackselection/y$a;

.field private p:[[Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[[",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/trackselection/v;",
            ">;"
        }
    .end annotation
.end field

.field private q:[[Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[[",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/trackselection/v;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const-string v0, "DownloadHelper"

    sput-object v0, Landroidx/media3/exoplayer/offline/DownloadHelper;->w:Ljava/lang/String;

    .line 1
    sget-object v0, Landroidx/media3/exoplayer/trackselection/o$e;->P0:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/trackselection/o$e;->V()Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->E1(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->y1(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 15
    invoke-virtual {v0}, Landroidx/media3/exoplayer/trackselection/o$e$a;->a1()Landroidx/media3/exoplayer/trackselection/o$e;

    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Landroidx/media3/exoplayer/offline/DownloadHelper;->r:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 21
    sput-object v0, Landroidx/media3/exoplayer/offline/DownloadHelper;->s:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 23
    return-void
.end method

.method public constructor <init>(Landroidx/media3/common/z0;Landroidx/media3/exoplayer/source/s0;Landroidx/media3/common/t4;Landroidx/media3/exoplayer/j5;)V
    .locals 6
    .param p2    # Landroidx/media3/exoplayer/source/s0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    .line 1
    invoke-direct/range {v0 .. v5}, Landroidx/media3/exoplayer/offline/DownloadHelper;-><init>(Landroidx/media3/common/z0;Landroidx/media3/exoplayer/source/s0;Landroidx/media3/common/t4;Landroidx/media3/exoplayer/j5;Z)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/common/z0;Landroidx/media3/exoplayer/source/s0;Landroidx/media3/common/t4;Landroidx/media3/exoplayer/j5;Z)V
    .locals 0
    .param p2    # Landroidx/media3/exoplayer/source/s0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iget-object p1, p1, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    iput-object p1, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->a:Landroidx/media3/common/z0$h;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->b:Landroidx/media3/exoplayer/source/s0;

    if-nez p2, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    .line 7
    :cond_0
    instance-of p1, p2, Landroidx/media3/exoplayer/source/k1;

    if-eqz p1, :cond_1

    const/4 p1, 0x1

    goto :goto_0

    :cond_1
    const/4 p1, 0x2

    .line 8
    :goto_0
    iput p1, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->c:I

    .line 9
    new-instance p1, Landroidx/media3/exoplayer/trackselection/o;

    new-instance p2, Landroidx/media3/exoplayer/offline/DownloadHelper$c$a;

    .line 10
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 11
    invoke-direct {p1, p3, p2}, Landroidx/media3/exoplayer/trackselection/o;-><init>(Landroidx/media3/common/t4;Landroidx/media3/exoplayer/trackselection/v$b;)V

    iput-object p1, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->d:Landroidx/media3/exoplayer/trackselection/o;

    .line 12
    iput-object p4, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->e:Landroidx/media3/exoplayer/j5;

    .line 13
    iput-boolean p5, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->f:Z

    .line 14
    new-instance p2, Landroid/util/SparseIntArray;

    invoke-direct {p2}, Landroid/util/SparseIntArray;-><init>()V

    iput-object p2, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->g:Landroid/util/SparseIntArray;

    .line 15
    new-instance p2, Landroidx/media3/exoplayer/offline/i;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    new-instance p3, Landroidx/media3/exoplayer/offline/DownloadHelper$e;

    .line 16
    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    .line 17
    invoke-virtual {p1, p2, p3}, Landroidx/media3/exoplayer/trackselection/e0;->e(Landroidx/media3/exoplayer/trackselection/e0$b;Landroidx/media3/exoplayer/upstream/d;)V

    const/4 p1, 0x0

    .line 18
    invoke-static {p1}, Landroidx/media3/common/util/r1;->M(Landroid/os/Handler$Callback;)Landroid/os/Handler;

    move-result-object p1

    .line 19
    iput-object p1, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->h:Landroid/os/Handler;

    .line 20
    new-instance p1, Landroidx/media3/common/o4$d;

    invoke-direct {p1}, Landroidx/media3/common/o4$d;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->i:Landroidx/media3/common/o4$d;

    return-void
.end method

.method public static A(Landroidx/media3/common/z0;Landroidx/media3/common/t4;Landroidx/media3/exoplayer/m5;Landroidx/media3/datasource/o$a;)Landroidx/media3/exoplayer/offline/DownloadHelper;
    .locals 1
    .param p2    # Landroidx/media3/exoplayer/m5;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Landroidx/media3/datasource/o$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 3
    invoke-direct {v0}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;-><init>()V

    .line 6
    invoke-virtual {v0, p3}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->c(Landroidx/media3/datasource/o$a;)Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 9
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->h(Landroidx/media3/common/t4;)Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 12
    invoke-virtual {v0, p2}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->g(Landroidx/media3/exoplayer/m5;)Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 15
    invoke-virtual {v0, p0}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->a(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/offline/DownloadHelper;

    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public static B(Landroidx/media3/common/z0;Landroidx/media3/common/t4;Landroidx/media3/exoplayer/m5;Landroidx/media3/datasource/o$a;Landroidx/media3/exoplayer/drm/r;)Landroidx/media3/exoplayer/offline/DownloadHelper;
    .locals 1
    .param p2    # Landroidx/media3/exoplayer/m5;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Landroidx/media3/datasource/o$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p4    # Landroidx/media3/exoplayer/drm/r;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 3
    invoke-direct {v0}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;-><init>()V

    .line 6
    invoke-virtual {v0, p3}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->c(Landroidx/media3/datasource/o$a;)Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 9
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->h(Landroidx/media3/common/t4;)Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 12
    invoke-virtual {v0, p2}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->g(Landroidx/media3/exoplayer/m5;)Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 15
    invoke-virtual {v0, p4}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->e(Landroidx/media3/exoplayer/drm/r;)Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 18
    invoke-virtual {v0, p0}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->a(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/offline/DownloadHelper;

    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static C(Landroidx/media3/common/z0;Landroidx/media3/common/t4;Landroidx/media3/exoplayer/m5;Landroidx/media3/datasource/o$a;Landroidx/media3/exoplayer/drm/r;Z)Landroidx/media3/exoplayer/offline/DownloadHelper;
    .locals 1
    .param p2    # Landroidx/media3/exoplayer/m5;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Landroidx/media3/datasource/o$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p4    # Landroidx/media3/exoplayer/drm/r;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 3
    invoke-direct {v0}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;-><init>()V

    .line 6
    invoke-virtual {v0, p3}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->c(Landroidx/media3/datasource/o$a;)Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 9
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->h(Landroidx/media3/common/t4;)Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 12
    invoke-virtual {v0, p2}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->g(Landroidx/media3/exoplayer/m5;)Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 15
    invoke-virtual {v0, p4}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->e(Landroidx/media3/exoplayer/drm/r;)Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 18
    invoke-virtual {v0, p5}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->d(Z)Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 21
    invoke-virtual {v0, p0}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->a(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/offline/DownloadHelper;

    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public static D(Landroidx/media3/common/z0;Landroidx/media3/common/t4;Landroidx/media3/exoplayer/m5;Landroidx/media3/datasource/o$a;Z)Landroidx/media3/exoplayer/offline/DownloadHelper;
    .locals 1
    .param p2    # Landroidx/media3/exoplayer/m5;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Landroidx/media3/datasource/o$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 3
    invoke-direct {v0}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;-><init>()V

    .line 6
    invoke-virtual {v0, p3}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->c(Landroidx/media3/datasource/o$a;)Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 9
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->h(Landroidx/media3/common/t4;)Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 12
    invoke-virtual {v0, p2}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->g(Landroidx/media3/exoplayer/m5;)Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 15
    invoke-virtual {v0, p4}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->d(Z)Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 18
    invoke-virtual {v0, p0}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->a(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/offline/DownloadHelper;

    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static E(Landroid/content/Context;)Landroidx/media3/exoplayer/trackselection/o$e;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    sget-object p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->r:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 3
    return-object p0
.end method

.method private J(Ljava/lang/String;[B)Landroidx/media3/exoplayer/offline/DownloadRequest$b;
    .locals 7
    .param p2    # [B
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/offline/DownloadRequest$b;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->a:Landroidx/media3/common/z0$h;

    .line 5
    iget-object v2, v1, Landroidx/media3/common/z0$h;->a:Landroid/net/Uri;

    .line 7
    invoke-direct {v0, p1, v2}, Landroidx/media3/exoplayer/offline/DownloadRequest$b;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 10
    iget-object p1, v1, Landroidx/media3/common/z0$h;->b:Ljava/lang/String;

    .line 12
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/offline/DownloadRequest$b;->f(Ljava/lang/String;)Landroidx/media3/exoplayer/offline/DownloadRequest$b;

    .line 15
    iget-object p1, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->a:Landroidx/media3/common/z0$h;

    .line 17
    iget-object p1, p1, Landroidx/media3/common/z0$h;->c:Landroidx/media3/common/z0$f;

    .line 19
    if-eqz p1, :cond_0

    .line 21
    invoke-virtual {p1}, Landroidx/media3/common/z0$f;->d()[B

    .line 24
    move-result-object p1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p1, 0x0

    .line 27
    :goto_0
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/offline/DownloadRequest$b;->e([B)Landroidx/media3/exoplayer/offline/DownloadRequest$b;

    .line 30
    iget-object p1, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->a:Landroidx/media3/common/z0$h;

    .line 32
    iget-object p1, p1, Landroidx/media3/common/z0$h;->f:Ljava/lang/String;

    .line 34
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/offline/DownloadRequest$b;->c(Ljava/lang/String;)Landroidx/media3/exoplayer/offline/DownloadRequest$b;

    .line 37
    invoke-virtual {v0, p2}, Landroidx/media3/exoplayer/offline/DownloadRequest$b;->d([B)Landroidx/media3/exoplayer/offline/DownloadRequest$b;

    .line 40
    iget p1, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->c:I

    .line 42
    const/4 p2, 0x2

    .line 43
    if-ne p1, p2, :cond_3

    .line 45
    invoke-direct {p0}, Landroidx/media3/exoplayer/offline/DownloadHelper;->p()V

    .line 48
    new-instance p1, Ljava/util/ArrayList;

    .line 50
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 53
    new-instance p2, Ljava/util/ArrayList;

    .line 55
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 58
    iget-object v1, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->p:[[Ljava/util/List;

    .line 60
    array-length v1, v1

    .line 61
    const/4 v2, 0x0

    .line 62
    move v3, v2

    .line 63
    :goto_1
    if-ge v3, v1, :cond_2

    .line 65
    invoke-virtual {p2}, Ljava/util/ArrayList;->clear()V

    .line 68
    iget-object v4, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->p:[[Ljava/util/List;

    .line 70
    aget-object v4, v4, v3

    .line 72
    array-length v4, v4

    .line 73
    move v5, v2

    .line 74
    :goto_2
    if-ge v5, v4, :cond_1

    .line 76
    iget-object v6, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->p:[[Ljava/util/List;

    .line 78
    aget-object v6, v6, v3

    .line 80
    aget-object v6, v6, v5

    .line 82
    invoke-virtual {p2, v6}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 85
    add-int/lit8 v5, v5, 0x1

    .line 87
    goto :goto_2

    .line 88
    :cond_1
    iget-object v4, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->m:Landroidx/media3/exoplayer/offline/DownloadHelper$f;

    .line 90
    iget-object v4, v4, Landroidx/media3/exoplayer/offline/DownloadHelper$f;->j:[Landroidx/media3/exoplayer/source/r0;

    .line 92
    aget-object v4, v4, v3

    .line 94
    invoke-interface {v4, p2}, Landroidx/media3/exoplayer/source/r0;->i(Ljava/util/List;)Ljava/util/List;

    .line 97
    move-result-object v4

    .line 98
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 101
    add-int/lit8 v3, v3, 0x1

    .line 103
    goto :goto_1

    .line 104
    :cond_2
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/offline/DownloadRequest$b;->g(Ljava/util/List;)Landroidx/media3/exoplayer/offline/DownloadRequest$b;

    .line 107
    :cond_3
    return-object v0
.end method

.method private static Q(Landroidx/media3/common/z0$h;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/z0$h;->a:Landroid/net/Uri;

    .line 3
    iget-object p0, p0, Landroidx/media3/common/z0$h;->b:Ljava/lang/String;

    .line 5
    invoke-static {v0, p0}, Landroidx/media3/common/util/r1;->i1(Landroid/net/Uri;Ljava/lang/String;)I

    .line 8
    move-result p0

    .line 9
    const/4 v0, 0x4

    .line 10
    if-ne p0, v0, :cond_0

    .line 12
    const/4 p0, 0x1

    .line 13
    return p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0
.end method

.method private static synthetic R()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private static S(ILandroidx/media3/exoplayer/trackselection/f0;)V
    .locals 9

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "Track selections changed, period index: "

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 11
    const-string p0, ", tracks ["

    .line 13
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    move-result-object p0

    .line 20
    const-string v0, "DownloadHelper"

    .line 22
    invoke-static {v0, p0}, Landroidx/media3/common/util/c0;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    iget-object p0, p1, Landroidx/media3/exoplayer/trackselection/f0;->d:Landroidx/media3/common/x4;

    .line 27
    invoke-virtual {p0}, Landroidx/media3/common/x4;->c()Lcom/google/common/collect/k6;

    .line 30
    move-result-object p0

    .line 31
    const/4 p1, 0x0

    .line 32
    move v1, p1

    .line 33
    :goto_0
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->size()I

    .line 36
    move-result v2

    .line 37
    if-ge v1, v2, :cond_2

    .line 39
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 42
    move-result-object v2

    .line 43
    check-cast v2, Landroidx/media3/common/x4$a;

    .line 45
    const-string v3, "  group ["

    .line 47
    invoke-static {v0, v3}, Landroidx/media3/common/util/c0;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    move v3, p1

    .line 51
    :goto_1
    iget v4, v2, Landroidx/media3/common/x4$a;->a:I

    .line 53
    if-ge v3, v4, :cond_1

    .line 55
    invoke-virtual {v2, v3}, Landroidx/media3/common/x4$a;->l(I)Z

    .line 58
    move-result v4

    .line 59
    if-eqz v4, :cond_0

    .line 61
    const-string v4, "[X]"

    .line 63
    goto :goto_2

    .line 64
    :cond_0
    const-string v4, "[ ]"

    .line 66
    :goto_2
    invoke-virtual {v2, v3}, Landroidx/media3/common/x4$a;->f(I)I

    .line 69
    move-result v5

    .line 70
    invoke-static {v5}, Landroidx/media3/common/util/r1;->A0(I)Ljava/lang/String;

    .line 73
    move-result-object v5

    .line 74
    const-string v6, "    "

    .line 76
    const-string v7, " Track:"

    .line 78
    const-string v8, ", "

    .line 80
    invoke-static {v6, v4, v7, v3, v8}, Landroidx/constraintlayout/widget/f;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    move-result-object v4

    .line 84
    invoke-virtual {v2, v3}, Landroidx/media3/common/x4$a;->e(I)Landroidx/media3/common/m0;

    .line 87
    move-result-object v6

    .line 88
    invoke-static {v6}, Landroidx/media3/common/m0;->l(Landroidx/media3/common/m0;)Ljava/lang/String;

    .line 91
    move-result-object v6

    .line 92
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    const-string v6, ", supported="

    .line 97
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    move-result-object v4

    .line 107
    invoke-static {v0, v4}, Landroidx/media3/common/util/c0;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 110
    add-int/lit8 v3, v3, 0x1

    .line 112
    goto :goto_1

    .line 113
    :cond_1
    const-string v2, "  ]"

    .line 115
    invoke-static {v0, v2}, Landroidx/media3/common/util/c0;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 118
    add-int/lit8 v1, v1, 0x1

    .line 120
    goto :goto_0

    .line 121
    :cond_2
    const-string p0, "]"

    .line 123
    invoke-static {v0, p0}, Landroidx/media3/common/util/c0;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 126
    return-void
.end method

.method private T(Ljava/io/IOException;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->h:Landroid/os/Handler;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    new-instance v1, Landroidx/media3/exoplayer/offline/g;

    .line 8
    invoke-direct {v1, p0, p1}, Landroidx/media3/exoplayer/offline/g;-><init>(Landroidx/media3/exoplayer/offline/DownloadHelper;Ljava/io/IOException;)V

    .line 11
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 14
    return-void
.end method

.method private U()V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->m:Landroidx/media3/exoplayer/offline/DownloadHelper$f;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->m:Landroidx/media3/exoplayer/offline/DownloadHelper$f;

    .line 8
    iget-object v0, v0, Landroidx/media3/exoplayer/offline/DownloadHelper$f;->j:[Landroidx/media3/exoplayer/source/r0;

    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->m:Landroidx/media3/exoplayer/offline/DownloadHelper$f;

    .line 15
    iget-object v0, v0, Landroidx/media3/exoplayer/offline/DownloadHelper$f;->h:Landroidx/media3/common/o4;

    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    iget v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->c:I

    .line 22
    const/4 v1, 0x2

    .line 23
    const/4 v2, 0x0

    .line 24
    const/4 v3, 0x1

    .line 25
    if-ne v0, v1, :cond_3

    .line 27
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->m:Landroidx/media3/exoplayer/offline/DownloadHelper$f;

    .line 29
    iget-object v0, v0, Landroidx/media3/exoplayer/offline/DownloadHelper$f;->j:[Landroidx/media3/exoplayer/source/r0;

    .line 31
    array-length v0, v0

    .line 32
    iget-object v4, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->e:Landroidx/media3/exoplayer/j5;

    .line 34
    invoke-interface {v4}, Landroidx/media3/exoplayer/j5;->size()I

    .line 37
    move-result v4

    .line 38
    new-array v5, v1, [I

    .line 40
    aput v4, v5, v3

    .line 42
    aput v0, v5, v2

    .line 44
    const-class v6, Ljava/util/List;

    .line 46
    invoke-static {v6, v5}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 49
    move-result-object v5

    .line 50
    check-cast v5, [[Ljava/util/List;

    .line 52
    iput-object v5, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->p:[[Ljava/util/List;

    .line 54
    new-array v1, v1, [I

    .line 56
    aput v4, v1, v3

    .line 58
    aput v0, v1, v2

    .line 60
    invoke-static {v6, v1}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 63
    move-result-object v1

    .line 64
    check-cast v1, [[Ljava/util/List;

    .line 66
    iput-object v1, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->q:[[Ljava/util/List;

    .line 68
    move v1, v2

    .line 69
    :goto_0
    if-ge v1, v0, :cond_1

    .line 71
    move v5, v2

    .line 72
    :goto_1
    if-ge v5, v4, :cond_0

    .line 74
    iget-object v6, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->p:[[Ljava/util/List;

    .line 76
    aget-object v6, v6, v1

    .line 78
    new-instance v7, Ljava/util/ArrayList;

    .line 80
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 83
    aput-object v7, v6, v5

    .line 85
    iget-object v6, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->q:[[Ljava/util/List;

    .line 87
    aget-object v6, v6, v1

    .line 89
    iget-object v7, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->p:[[Ljava/util/List;

    .line 91
    aget-object v7, v7, v1

    .line 93
    aget-object v7, v7, v5

    .line 95
    invoke-static {v7}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 98
    move-result-object v7

    .line 99
    aput-object v7, v6, v5

    .line 101
    add-int/lit8 v5, v5, 0x1

    .line 103
    goto :goto_1

    .line 104
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 106
    goto :goto_0

    .line 107
    :cond_1
    new-array v1, v0, [Landroidx/media3/exoplayer/source/f2;

    .line 109
    iput-object v1, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->n:[Landroidx/media3/exoplayer/source/f2;

    .line 111
    new-array v1, v0, [Landroidx/media3/exoplayer/trackselection/y$a;

    .line 113
    iput-object v1, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->o:[Landroidx/media3/exoplayer/trackselection/y$a;

    .line 115
    :goto_2
    if-ge v2, v0, :cond_2

    .line 117
    iget-object v1, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->n:[Landroidx/media3/exoplayer/source/f2;

    .line 119
    iget-object v4, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->m:Landroidx/media3/exoplayer/offline/DownloadHelper$f;

    .line 121
    iget-object v4, v4, Landroidx/media3/exoplayer/offline/DownloadHelper$f;->j:[Landroidx/media3/exoplayer/source/r0;

    .line 123
    aget-object v4, v4, v2

    .line 125
    invoke-interface {v4}, Landroidx/media3/exoplayer/source/r0;->p()Landroidx/media3/exoplayer/source/f2;

    .line 128
    move-result-object v4

    .line 129
    aput-object v4, v1, v2

    .line 131
    invoke-direct {p0, v2}, Landroidx/media3/exoplayer/offline/DownloadHelper;->b0(I)Landroidx/media3/exoplayer/trackselection/f0;

    .line 134
    move-result-object v1

    .line 135
    iget-object v4, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->d:Landroidx/media3/exoplayer/trackselection/o;

    .line 137
    iget-object v1, v1, Landroidx/media3/exoplayer/trackselection/f0;->e:Ljava/lang/Object;

    .line 139
    invoke-virtual {v4, v1}, Landroidx/media3/exoplayer/trackselection/y;->i(Ljava/lang/Object;)V

    .line 142
    iget-object v1, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->o:[Landroidx/media3/exoplayer/trackselection/y$a;

    .line 144
    iget-object v4, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->d:Landroidx/media3/exoplayer/trackselection/o;

    .line 146
    invoke-virtual {v4}, Landroidx/media3/exoplayer/trackselection/y;->o()Landroidx/media3/exoplayer/trackselection/y$a;

    .line 149
    move-result-object v4

    .line 150
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 153
    aput-object v4, v1, v2

    .line 155
    add-int/lit8 v2, v2, 0x1

    .line 157
    goto :goto_2

    .line 158
    :cond_2
    invoke-direct {p0}, Landroidx/media3/exoplayer/offline/DownloadHelper;->c0()V

    .line 161
    move v2, v3

    .line 162
    goto :goto_4

    .line 163
    :cond_3
    if-ne v0, v3, :cond_4

    .line 165
    move v0, v3

    .line 166
    goto :goto_3

    .line 167
    :cond_4
    move v0, v2

    .line 168
    :goto_3
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 171
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->m:Landroidx/media3/exoplayer/offline/DownloadHelper$f;

    .line 173
    iget-object v0, v0, Landroidx/media3/exoplayer/offline/DownloadHelper$f;->i:Landroidx/media3/extractor/s0;

    .line 175
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 178
    iput-boolean v3, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->j:Z

    .line 180
    :goto_4
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->h:Landroid/os/Handler;

    .line 182
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 185
    new-instance v1, Landroidx/media3/exoplayer/offline/f;

    .line 187
    invoke-direct {v1, p0, v2}, Landroidx/media3/exoplayer/offline/f;-><init>(Landroidx/media3/exoplayer/offline/DownloadHelper;Z)V

    .line 190
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 193
    return-void
.end method

.method private V(Landroidx/media3/exoplayer/offline/DownloadRequest$b;JJ)V
    .locals 7

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/offline/DownloadHelper;->q()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->m:Landroidx/media3/exoplayer/offline/DownloadHelper$f;

    .line 6
    iget-object v1, v0, Landroidx/media3/exoplayer/offline/DownloadHelper$f;->h:Landroidx/media3/common/o4;

    .line 8
    new-instance v2, Landroidx/media3/common/o4$d;

    .line 10
    invoke-direct {v2}, Landroidx/media3/common/o4$d;-><init>()V

    .line 13
    new-instance v3, Landroidx/media3/common/o4$b;

    .line 15
    invoke-direct {v3}, Landroidx/media3/common/o4$b;-><init>()V

    .line 18
    const/4 v4, 0x0

    .line 19
    invoke-static {p2, p3}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 22
    move-result-wide v5

    .line 23
    invoke-virtual/range {v1 .. v6}, Landroidx/media3/common/o4;->s(Landroidx/media3/common/o4$d;Landroidx/media3/common/o4$b;IJ)Landroid/util/Pair;

    .line 26
    move-result-object p2

    .line 27
    iget-object p2, p2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 29
    check-cast p2, Ljava/lang/Long;

    .line 31
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 34
    move-result-wide p2

    .line 35
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 40
    cmp-long v2, p4, v0

    .line 42
    if-eqz v2, :cond_0

    .line 44
    invoke-static {p4, p5}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 47
    move-result-wide p4

    .line 48
    add-long/2addr p4, p2

    .line 49
    iget-wide v2, v3, Landroidx/media3/common/o4$b;->d:J

    .line 51
    cmp-long v4, v2, v0

    .line 53
    if-eqz v4, :cond_1

    .line 55
    const-wide/16 v4, 0x1

    .line 57
    sub-long/2addr v2, v4

    .line 58
    invoke-static {p4, p5, v2, v3}, Ljava/lang/Math;->min(JJ)J

    .line 61
    move-result-wide p4

    .line 62
    goto :goto_0

    .line 63
    :cond_0
    move-wide p4, v0

    .line 64
    :cond_1
    :goto_0
    iget-object v2, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->m:Landroidx/media3/exoplayer/offline/DownloadHelper$f;

    .line 66
    iget-object v2, v2, Landroidx/media3/exoplayer/offline/DownloadHelper$f;->i:Landroidx/media3/extractor/s0;

    .line 68
    invoke-interface {v2}, Landroidx/media3/extractor/s0;->d()Z

    .line 71
    move-result v3

    .line 72
    if-eqz v3, :cond_4

    .line 74
    invoke-interface {v2, p2, p3}, Landroidx/media3/extractor/s0;->b(J)Landroidx/media3/extractor/s0$a;

    .line 77
    move-result-object v3

    .line 78
    iget-object v3, v3, Landroidx/media3/extractor/s0$a;->a:Landroidx/media3/extractor/t0;

    .line 80
    iget-wide v3, v3, Landroidx/media3/extractor/t0;->b:J

    .line 82
    cmp-long v0, p4, v0

    .line 84
    const-wide/16 v5, -0x1

    .line 86
    if-eqz v0, :cond_3

    .line 88
    invoke-interface {v2, p4, p5}, Landroidx/media3/extractor/s0;->b(J)Landroidx/media3/extractor/s0$a;

    .line 91
    move-result-object v0

    .line 92
    iget-object v0, v0, Landroidx/media3/extractor/s0$a;->b:Landroidx/media3/extractor/t0;

    .line 94
    iget-wide v0, v0, Landroidx/media3/extractor/t0;->b:J

    .line 96
    cmp-long p2, p2, p4

    .line 98
    if-eqz p2, :cond_2

    .line 100
    cmp-long p2, v3, v0

    .line 102
    if-nez p2, :cond_2

    .line 104
    goto :goto_1

    .line 105
    :cond_2
    sub-long v5, v0, v3

    .line 107
    :cond_3
    :goto_1
    invoke-virtual {p1, v3, v4, v5, v6}, Landroidx/media3/exoplayer/offline/DownloadRequest$b;->b(JJ)Landroidx/media3/exoplayer/offline/DownloadRequest$b;

    .line 110
    return-void

    .line 111
    :cond_4
    const-string p1, "DownloadHelper"

    .line 113
    const-string p2, "Cannot set download byte range for progressive stream that is unseekable"

    .line 115
    invoke-static {p1, p2}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 118
    return-void
.end method

.method private W(Landroidx/media3/exoplayer/offline/DownloadRequest$b;JJ)V
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->c:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_1

    .line 6
    const/4 v1, 0x2

    .line 7
    if-eq v0, v1, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    invoke-direct/range {p0 .. p5}, Landroidx/media3/exoplayer/offline/DownloadHelper;->X(Landroidx/media3/exoplayer/offline/DownloadRequest$b;JJ)V

    .line 13
    return-void

    .line 14
    :cond_1
    invoke-direct/range {p0 .. p5}, Landroidx/media3/exoplayer/offline/DownloadHelper;->V(Landroidx/media3/exoplayer/offline/DownloadRequest$b;JJ)V

    .line 17
    return-void
.end method

.method private X(Landroidx/media3/exoplayer/offline/DownloadRequest$b;JJ)V
    .locals 5

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/offline/DownloadHelper;->p()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->m:Landroidx/media3/exoplayer/offline/DownloadHelper$f;

    .line 6
    iget-object v0, v0, Landroidx/media3/exoplayer/offline/DownloadHelper$f;->h:Landroidx/media3/common/o4;

    .line 8
    new-instance v1, Landroidx/media3/common/o4$d;

    .line 10
    invoke-direct {v1}, Landroidx/media3/common/o4$d;-><init>()V

    .line 13
    const-wide/16 v2, 0x0

    .line 15
    const/4 v4, 0x0

    .line 16
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/media3/common/o4;->x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;

    .line 19
    move-result-object v0

    .line 20
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 25
    cmp-long v3, p2, v1

    .line 27
    if-nez v3, :cond_0

    .line 29
    iget-wide p2, v0, Landroidx/media3/common/o4$d;->l:J

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-static {p2, p3}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 35
    move-result-wide p2

    .line 36
    :goto_0
    iget-wide v3, v0, Landroidx/media3/common/o4$d;->m:J

    .line 38
    cmp-long v0, p4, v1

    .line 40
    if-nez v0, :cond_1

    .line 42
    move-wide p4, v3

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    invoke-static {p4, p5}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 47
    move-result-wide p4

    .line 48
    :goto_1
    cmp-long v0, v3, v1

    .line 50
    if-eqz v0, :cond_2

    .line 52
    invoke-static {p2, p3, v3, v4}, Ljava/lang/Math;->min(JJ)J

    .line 55
    move-result-wide p2

    .line 56
    sub-long/2addr v3, p2

    .line 57
    invoke-static {p4, p5, v3, v4}, Ljava/lang/Math;->min(JJ)J

    .line 60
    move-result-wide p4

    .line 61
    :cond_2
    invoke-virtual {p1, p2, p3, p4, p5}, Landroidx/media3/exoplayer/offline/DownloadRequest$b;->h(JJ)Landroidx/media3/exoplayer/offline/DownloadRequest$b;

    .line 64
    return-void
.end method

.method public static synthetic a()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public static b(Landroidx/media3/exoplayer/offline/DownloadHelper;Ljava/io/IOException;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->l:Landroidx/media3/exoplayer/offline/DownloadHelper$b;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-interface {v0, p0, p1}, Landroidx/media3/exoplayer/offline/DownloadHelper$b;->b(Landroidx/media3/exoplayer/offline/DownloadHelper;Ljava/io/IOException;)V

    .line 9
    return-void
.end method

.method private b0(I)Landroidx/media3/exoplayer/trackselection/f0;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .annotation runtime Lxc/m;
        value = {
            "trackGroupArrays",
            "trackSelectionsByPeriodAndRenderer",
            "mediaPreparer",
            "mediaPreparer.timeline"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->d:Landroidx/media3/exoplayer/trackselection/o;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->e:Landroidx/media3/exoplayer/j5;

    .line 5
    invoke-interface {v1}, Landroidx/media3/exoplayer/j5;->a()[Landroidx/media3/exoplayer/i5;

    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->n:[Landroidx/media3/exoplayer/source/f2;

    .line 11
    aget-object v2, v2, p1

    .line 13
    new-instance v3, Landroidx/media3/exoplayer/source/s0$b;

    .line 15
    iget-object v4, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->m:Landroidx/media3/exoplayer/offline/DownloadHelper$f;

    .line 17
    iget-object v4, v4, Landroidx/media3/exoplayer/offline/DownloadHelper$f;->h:Landroidx/media3/common/o4;

    .line 19
    invoke-virtual {v4, p1}, Landroidx/media3/common/o4;->v(I)Ljava/lang/Object;

    .line 22
    move-result-object v4

    .line 23
    invoke-direct {v3, v4}, Landroidx/media3/exoplayer/source/s0$b;-><init>(Ljava/lang/Object;)V

    .line 26
    iget-object v4, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->m:Landroidx/media3/exoplayer/offline/DownloadHelper$f;

    .line 28
    iget-object v4, v4, Landroidx/media3/exoplayer/offline/DownloadHelper$f;->h:Landroidx/media3/common/o4;

    .line 30
    invoke-virtual {v0, v1, v2, v3, v4}, Landroidx/media3/exoplayer/trackselection/y;->k([Landroidx/media3/exoplayer/i5;Landroidx/media3/exoplayer/source/f2;Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/common/o4;)Landroidx/media3/exoplayer/trackselection/f0;

    .line 33
    move-result-object v0

    .line 34
    const/4 v1, 0x0

    .line 35
    move v2, v1

    .line 36
    :goto_0
    iget v3, v0, Landroidx/media3/exoplayer/trackselection/f0;->a:I

    .line 38
    if-ge v2, v3, :cond_6

    .line 40
    iget-object v3, v0, Landroidx/media3/exoplayer/trackselection/f0;->c:[Landroidx/media3/exoplayer/trackselection/v;

    .line 42
    aget-object v3, v3, v2

    .line 44
    if-nez v3, :cond_0

    .line 46
    goto/16 :goto_5

    .line 48
    :cond_0
    iget-object v4, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->p:[[Ljava/util/List;

    .line 50
    aget-object v4, v4, p1

    .line 52
    aget-object v4, v4, v2

    .line 54
    move v5, v1

    .line 55
    :goto_1
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 58
    move-result v6

    .line 59
    if-ge v5, v6, :cond_5

    .line 61
    invoke-interface {v4, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 64
    move-result-object v6

    .line 65
    check-cast v6, Landroidx/media3/exoplayer/trackselection/v;

    .line 67
    invoke-interface {v6}, Landroidx/media3/exoplayer/trackselection/b0;->i()Landroidx/media3/common/q4;

    .line 70
    move-result-object v7

    .line 71
    invoke-interface {v3}, Landroidx/media3/exoplayer/trackselection/b0;->i()Landroidx/media3/common/q4;

    .line 74
    move-result-object v8

    .line 75
    invoke-virtual {v7, v8}, Landroidx/media3/common/q4;->equals(Ljava/lang/Object;)Z

    .line 78
    move-result v7

    .line 79
    if-eqz v7, :cond_4

    .line 81
    iget-object v7, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->g:Landroid/util/SparseIntArray;

    .line 83
    invoke-virtual {v7}, Landroid/util/SparseIntArray;->clear()V

    .line 86
    move v7, v1

    .line 87
    :goto_2
    invoke-interface {v6}, Landroidx/media3/exoplayer/trackselection/b0;->length()I

    .line 90
    move-result v8

    .line 91
    if-ge v7, v8, :cond_1

    .line 93
    iget-object v8, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->g:Landroid/util/SparseIntArray;

    .line 95
    invoke-interface {v6, v7}, Landroidx/media3/exoplayer/trackselection/b0;->d(I)I

    .line 98
    move-result v9

    .line 99
    invoke-virtual {v8, v9, v1}, Landroid/util/SparseIntArray;->put(II)V

    .line 102
    add-int/lit8 v7, v7, 0x1

    .line 104
    goto :goto_2

    .line 105
    :cond_1
    move v7, v1

    .line 106
    :goto_3
    invoke-interface {v3}, Landroidx/media3/exoplayer/trackselection/b0;->length()I

    .line 109
    move-result v8

    .line 110
    if-ge v7, v8, :cond_2

    .line 112
    iget-object v8, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->g:Landroid/util/SparseIntArray;

    .line 114
    invoke-interface {v3, v7}, Landroidx/media3/exoplayer/trackselection/b0;->d(I)I

    .line 117
    move-result v9

    .line 118
    invoke-virtual {v8, v9, v1}, Landroid/util/SparseIntArray;->put(II)V

    .line 121
    add-int/lit8 v7, v7, 0x1

    .line 123
    goto :goto_3

    .line 124
    :cond_2
    iget-object v3, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->g:Landroid/util/SparseIntArray;

    .line 126
    invoke-virtual {v3}, Landroid/util/SparseIntArray;->size()I

    .line 129
    move-result v3

    .line 130
    new-array v3, v3, [I

    .line 132
    move v7, v1

    .line 133
    :goto_4
    iget-object v8, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->g:Landroid/util/SparseIntArray;

    .line 135
    invoke-virtual {v8}, Landroid/util/SparseIntArray;->size()I

    .line 138
    move-result v8

    .line 139
    if-ge v7, v8, :cond_3

    .line 141
    iget-object v8, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->g:Landroid/util/SparseIntArray;

    .line 143
    invoke-virtual {v8, v7}, Landroid/util/SparseIntArray;->keyAt(I)I

    .line 146
    move-result v8

    .line 147
    aput v8, v3, v7

    .line 149
    add-int/lit8 v7, v7, 0x1

    .line 151
    goto :goto_4

    .line 152
    :cond_3
    new-instance v7, Landroidx/media3/exoplayer/offline/DownloadHelper$c;

    .line 154
    invoke-interface {v6}, Landroidx/media3/exoplayer/trackselection/b0;->i()Landroidx/media3/common/q4;

    .line 157
    move-result-object v6

    .line 158
    invoke-direct {v7, v6, v3, v1}, Landroidx/media3/exoplayer/trackselection/c;-><init>(Landroidx/media3/common/q4;[II)V

    .line 161
    invoke-interface {v4, v5, v7}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 164
    goto :goto_5

    .line 165
    :cond_4
    add-int/lit8 v5, v5, 0x1

    .line 167
    goto :goto_1

    .line 168
    :cond_5
    invoke-interface {v4, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 171
    :goto_5
    add-int/lit8 v2, v2, 0x1

    .line 173
    goto/16 :goto_0

    .line 175
    :cond_6
    iget-boolean v1, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->f:Z

    .line 177
    if-eqz v1, :cond_7

    .line 179
    invoke-static {p1, v0}, Landroidx/media3/exoplayer/offline/DownloadHelper;->S(ILandroidx/media3/exoplayer/trackselection/f0;)V

    .line 182
    :cond_7
    return-object v0
.end method

.method public static synthetic c(Landroidx/media3/exoplayer/drm/r;Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/drm/r;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method private c0()V
    .locals 1
    .annotation runtime Lxc/m;
        value = {
            "trackGroupArrays",
            "mappedTrackInfos",
            "trackSelectionsByPeriodAndRenderer",
            "immutableTrackSelectionsByPeriodAndRenderer",
            "mediaPreparer",
            "mediaPreparer.timeline",
            "mediaPreparer.mediaPeriods"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->j:Z

    .line 4
    iput-boolean v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->k:Z

    .line 6
    return-void
.end method

.method public static d(Landroidx/media3/exoplayer/offline/DownloadHelper;Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->l:Landroidx/media3/exoplayer/offline/DownloadHelper$b;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-interface {v0, p0, p1}, Landroidx/media3/exoplayer/offline/DownloadHelper$b;->a(Landroidx/media3/exoplayer/offline/DownloadHelper;Z)V

    .line 9
    return-void
.end method

.method private d0()V
    .locals 1
    .annotation runtime Lxc/m;
        value = {
            "mediaPreparer",
            "mediaPreparer.timeline",
            "mediaPreparer.seekMap",
            "mediaPreparer.mediaPeriods"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->j:Z

    .line 4
    return-void
.end method

.method public static synthetic e(Landroidx/media3/exoplayer/offline/DownloadHelper;Landroidx/media3/exoplayer/offline/DownloadHelper$b;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-interface {p1, p0, v0}, Landroidx/media3/exoplayer/offline/DownloadHelper$b;->a(Landroidx/media3/exoplayer/offline/DownloadHelper;Z)V

    .line 8
    return-void
.end method

.method static synthetic f(Landroidx/media3/common/z0$h;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/exoplayer/offline/DownloadHelper;->Q(Landroidx/media3/common/z0$h;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic g(Landroidx/media3/common/z0;Landroidx/media3/datasource/o$a;Landroidx/media3/exoplayer/drm/r;Lcom/google/common/base/s0;)Landroidx/media3/exoplayer/source/s0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/media3/exoplayer/offline/DownloadHelper;->u(Landroidx/media3/common/z0;Landroidx/media3/datasource/o$a;Landroidx/media3/exoplayer/drm/r;Lcom/google/common/base/s0;)Landroidx/media3/exoplayer/source/s0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic h(Landroidx/media3/exoplayer/offline/DownloadHelper;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/offline/DownloadHelper;->U()V

    .line 4
    return-void
.end method

.method static synthetic i(Landroidx/media3/exoplayer/offline/DownloadHelper;Ljava/io/IOException;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/offline/DownloadHelper;->T(Ljava/io/IOException;)V

    .line 4
    return-void
.end method

.method private n(ILandroidx/media3/common/t4;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .annotation runtime Lxc/m;
        value = {
            "trackGroupArrays",
            "trackSelectionsByPeriodAndRenderer",
            "mediaPreparer",
            "mediaPreparer.timeline"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->d:Landroidx/media3/exoplayer/trackselection/o;

    .line 3
    invoke-virtual {v0, p2}, Landroidx/media3/exoplayer/trackselection/o;->m(Landroidx/media3/common/t4;)V

    .line 6
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/offline/DownloadHelper;->b0(I)Landroidx/media3/exoplayer/trackselection/f0;

    .line 9
    iget-object v0, p2, Landroidx/media3/common/t4;->H:Lcom/google/common/collect/m6;

    .line 11
    invoke-virtual {v0}, Lcom/google/common/collect/m6;->G()Lcom/google/common/collect/g6;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/google/common/collect/g6;->l()Lcom/google/common/collect/mb;

    .line 18
    move-result-object v0

    .line 19
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 25
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Landroidx/media3/common/r4;

    .line 31
    iget-object v2, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->d:Landroidx/media3/exoplayer/trackselection/o;

    .line 33
    invoke-virtual {p2}, Landroidx/media3/common/t4;->M()Landroidx/media3/common/t4$c;

    .line 36
    move-result-object v3

    .line 37
    invoke-virtual {v3, v1}, Landroidx/media3/common/t4$c;->i0(Landroidx/media3/common/r4;)Landroidx/media3/common/t4$c;

    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v1}, Landroidx/media3/common/t4$c;->K()Landroidx/media3/common/t4;

    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v2, v1}, Landroidx/media3/exoplayer/trackselection/o;->m(Landroidx/media3/common/t4;)V

    .line 48
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/offline/DownloadHelper;->b0(I)Landroidx/media3/exoplayer/trackselection/f0;

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    return-void
.end method

.method private o()V
    .locals 1
    .annotation runtime Lxc/d;
        value = {
            "mediaPreparer",
            "mediaPreparer.timeline",
            "mediaPreparer.mediaPeriods"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->c:I

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 11
    iget-boolean v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->j:Z

    .line 13
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 16
    return-void
.end method

.method private p()V
    .locals 2
    .annotation runtime Lxc/d;
        value = {
            "trackGroupArrays",
            "mappedTrackInfos",
            "trackSelectionsByPeriodAndRenderer",
            "immutableTrackSelectionsByPeriodAndRenderer",
            "mediaPreparer",
            "mediaPreparer.timeline",
            "mediaPreparer.mediaPeriods"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->c:I

    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 12
    iget-boolean v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->j:Z

    .line 14
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 17
    iget-boolean v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->k:Z

    .line 19
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 22
    return-void
.end method

.method private q()V
    .locals 2
    .annotation runtime Lxc/d;
        value = {
            "mediaPreparer",
            "mediaPreparer.timeline",
            "mediaPreparer.seekMap",
            "mediaPreparer.mediaPeriods"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->c:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v1, 0x0

    .line 8
    :goto_0
    invoke-static {v1}, Lcom/google/common/base/j0;->g0(Z)V

    .line 11
    iget-boolean v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->j:Z

    .line 13
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 16
    return-void
.end method

.method public static s(Landroidx/media3/exoplayer/offline/DownloadRequest;Landroidx/media3/datasource/o$a;)Landroidx/media3/exoplayer/source/s0;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, p1, v0}, Landroidx/media3/exoplayer/offline/DownloadHelper;->t(Landroidx/media3/exoplayer/offline/DownloadRequest;Landroidx/media3/datasource/o$a;Landroidx/media3/exoplayer/drm/r;)Landroidx/media3/exoplayer/source/s0;

    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static t(Landroidx/media3/exoplayer/offline/DownloadRequest;Landroidx/media3/datasource/o$a;Landroidx/media3/exoplayer/drm/r;)Landroidx/media3/exoplayer/source/s0;
    .locals 1
    .param p2    # Landroidx/media3/exoplayer/drm/r;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/offline/DownloadRequest;->d()Landroidx/media3/common/z0;

    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-static {p0, p1, p2, v0}, Landroidx/media3/exoplayer/offline/DownloadHelper;->u(Landroidx/media3/common/z0;Landroidx/media3/datasource/o$a;Landroidx/media3/exoplayer/drm/r;Lcom/google/common/base/s0;)Landroidx/media3/exoplayer/source/s0;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static u(Landroidx/media3/common/z0;Landroidx/media3/datasource/o$a;Landroidx/media3/exoplayer/drm/r;Lcom/google/common/base/s0;)Landroidx/media3/exoplayer/source/s0;
    .locals 2
    .param p2    # Landroidx/media3/exoplayer/drm/r;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Lcom/google/common/base/s0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/z0;",
            "Landroidx/media3/datasource/o$a;",
            "Landroidx/media3/exoplayer/drm/r;",
            "Lcom/google/common/base/s0<",
            "Landroidx/media3/exoplayer/util/c;",
            ">;)",
            "Landroidx/media3/exoplayer/source/s0;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {v0}, Landroidx/media3/exoplayer/offline/DownloadHelper;->Q(Landroidx/media3/common/z0$h;)Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 12
    new-instance v0, Landroidx/media3/exoplayer/source/k1$b;

    .line 14
    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/source/k1$b;-><init>(Landroidx/media3/datasource/o$a;)V

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance v0, Landroidx/media3/exoplayer/source/o;

    .line 20
    sget-object v1, Landroidx/media3/extractor/x;->a:Landroidx/media3/extractor/x;

    .line 22
    invoke-direct {v0, p1, v1}, Landroidx/media3/exoplayer/source/o;-><init>(Landroidx/media3/datasource/o$a;Landroidx/media3/extractor/x;)V

    .line 25
    :goto_0
    if-eqz p3, :cond_1

    .line 27
    invoke-interface {v0, p3}, Landroidx/media3/exoplayer/source/s0$a;->i(Lcom/google/common/base/s0;)Landroidx/media3/exoplayer/source/s0$a;

    .line 30
    :cond_1
    if-eqz p2, :cond_2

    .line 32
    new-instance p1, Landroidx/media3/exoplayer/offline/e;

    .line 34
    invoke-direct {p1, p2}, Landroidx/media3/exoplayer/offline/e;-><init>(Landroidx/media3/exoplayer/drm/r;)V

    .line 37
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/s0$a;->d(Landroidx/media3/exoplayer/drm/t;)Landroidx/media3/exoplayer/source/s0$a;

    .line 40
    :cond_2
    invoke-interface {v0, p0}, Landroidx/media3/exoplayer/source/s0$a;->h(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/source/s0;

    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method

.method public static v(Landroid/content/Context;Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/offline/DownloadHelper;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object p0, p1, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {p0}, Landroidx/media3/exoplayer/offline/DownloadHelper;->Q(Landroidx/media3/common/z0$h;)Z

    .line 9
    move-result p0

    .line 10
    invoke-static {p0}, Lcom/google/common/base/j0;->d(Z)V

    .line 13
    new-instance p0, Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 15
    invoke-direct {p0}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;-><init>()V

    .line 18
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->a(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/offline/DownloadHelper;

    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static w(Landroid/content/Context;Landroidx/media3/common/z0;Landroidx/media3/datasource/o$a;)Landroidx/media3/exoplayer/offline/DownloadHelper;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    new-instance p0, Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 3
    invoke-direct {p0}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;-><init>()V

    .line 6
    invoke-virtual {p0, p2}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->c(Landroidx/media3/datasource/o$a;)Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 9
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->a(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/offline/DownloadHelper;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static x(Landroid/content/Context;Landroidx/media3/common/z0;Landroidx/media3/datasource/o$a;Z)Landroidx/media3/exoplayer/offline/DownloadHelper;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    new-instance p0, Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 3
    invoke-direct {p0}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;-><init>()V

    .line 6
    invoke-virtual {p0, p2}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->c(Landroidx/media3/datasource/o$a;)Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 9
    invoke-virtual {p0, p3}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->d(Z)Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 12
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->a(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/offline/DownloadHelper;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static y(Landroid/content/Context;Landroidx/media3/common/z0;Landroidx/media3/exoplayer/m5;Landroidx/media3/datasource/o$a;)Landroidx/media3/exoplayer/offline/DownloadHelper;
    .locals 0
    .param p2    # Landroidx/media3/exoplayer/m5;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Landroidx/media3/datasource/o$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    new-instance p0, Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 3
    invoke-direct {p0}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;-><init>()V

    .line 6
    invoke-virtual {p0, p3}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->c(Landroidx/media3/datasource/o$a;)Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 9
    invoke-virtual {p0, p2}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->g(Landroidx/media3/exoplayer/m5;)Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 12
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->a(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/offline/DownloadHelper;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static z(Landroid/content/Context;Landroidx/media3/common/z0;Landroidx/media3/exoplayer/m5;Landroidx/media3/datasource/o$a;Z)Landroidx/media3/exoplayer/offline/DownloadHelper;
    .locals 0
    .param p2    # Landroidx/media3/exoplayer/m5;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Landroidx/media3/datasource/o$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    new-instance p0, Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 3
    invoke-direct {p0}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;-><init>()V

    .line 6
    invoke-virtual {p0, p3}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->c(Landroidx/media3/datasource/o$a;)Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 9
    invoke-virtual {p0, p2}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->g(Landroidx/media3/exoplayer/m5;)Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 12
    invoke-virtual {p0, p4}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->d(Z)Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 15
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->a(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/offline/DownloadHelper;

    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method


# virtual methods
.method public F(Ljava/lang/String;[B)Landroidx/media3/exoplayer/offline/DownloadRequest;
    .locals 0
    .param p2    # [B
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/offline/DownloadHelper;->J(Ljava/lang/String;[B)Landroidx/media3/exoplayer/offline/DownloadRequest$b;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Landroidx/media3/exoplayer/offline/DownloadRequest$b;->a()Landroidx/media3/exoplayer/offline/DownloadRequest;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public G(Ljava/lang/String;[BJJ)Landroidx/media3/exoplayer/offline/DownloadRequest;
    .locals 0
    .param p2    # [B
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/offline/DownloadHelper;->J(Ljava/lang/String;[B)Landroidx/media3/exoplayer/offline/DownloadRequest$b;

    .line 4
    move-result-object p2

    .line 5
    invoke-direct {p0}, Landroidx/media3/exoplayer/offline/DownloadHelper;->o()V

    .line 8
    move-object p1, p0

    .line 9
    invoke-direct/range {p1 .. p6}, Landroidx/media3/exoplayer/offline/DownloadHelper;->W(Landroidx/media3/exoplayer/offline/DownloadRequest$b;JJ)V

    .line 12
    invoke-virtual {p2}, Landroidx/media3/exoplayer/offline/DownloadRequest$b;->a()Landroidx/media3/exoplayer/offline/DownloadRequest;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public H([B)Landroidx/media3/exoplayer/offline/DownloadRequest;
    .locals 1
    .param p1    # [B
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->a:Landroidx/media3/common/z0$h;

    .line 3
    iget-object v0, v0, Landroidx/media3/common/z0$h;->a:Landroid/net/Uri;

    .line 5
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0, p1}, Landroidx/media3/exoplayer/offline/DownloadHelper;->F(Ljava/lang/String;[B)Landroidx/media3/exoplayer/offline/DownloadRequest;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public I([BJJ)Landroidx/media3/exoplayer/offline/DownloadRequest;
    .locals 8
    .param p1    # [B
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->a:Landroidx/media3/common/z0$h;

    .line 3
    iget-object v0, v0, Landroidx/media3/common/z0$h;->a:Landroid/net/Uri;

    .line 5
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 8
    move-result-object v2

    .line 9
    move-object v1, p0

    .line 10
    move-object v3, p1

    .line 11
    move-wide v4, p2

    .line 12
    move-wide v6, p4

    .line 13
    invoke-virtual/range {v1 .. v7}, Landroidx/media3/exoplayer/offline/DownloadHelper;->G(Ljava/lang/String;[BJJ)Landroidx/media3/exoplayer/offline/DownloadRequest;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public K()Ljava/lang/Object;
    .locals 5
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->c:I

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return-object v1

    .line 7
    :cond_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/offline/DownloadHelper;->o()V

    .line 10
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->m:Landroidx/media3/exoplayer/offline/DownloadHelper$f;

    .line 12
    iget-object v0, v0, Landroidx/media3/exoplayer/offline/DownloadHelper$f;->h:Landroidx/media3/common/o4;

    .line 14
    invoke-virtual {v0}, Landroidx/media3/common/o4;->y()I

    .line 17
    move-result v0

    .line 18
    if-lez v0, :cond_1

    .line 20
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->m:Landroidx/media3/exoplayer/offline/DownloadHelper$f;

    .line 22
    iget-object v0, v0, Landroidx/media3/exoplayer/offline/DownloadHelper$f;->h:Landroidx/media3/common/o4;

    .line 24
    iget-object v1, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->i:Landroidx/media3/common/o4$d;

    .line 26
    const-wide/16 v2, 0x0

    .line 28
    const/4 v4, 0x0

    .line 29
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/media3/common/o4;->x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;

    .line 32
    move-result-object v0

    .line 33
    iget-object v0, v0, Landroidx/media3/common/o4$d;->d:Ljava/lang/Object;

    .line 35
    return-object v0

    .line 36
    :cond_1
    return-object v1
.end method

.method public L(I)Landroidx/media3/exoplayer/trackselection/y$a;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/offline/DownloadHelper;->p()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->o:[Landroidx/media3/exoplayer/trackselection/y$a;

    .line 6
    aget-object p1, v0, p1

    .line 8
    return-object p1
.end method

.method public M()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->c:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/offline/DownloadHelper;->o()V

    .line 10
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->m:Landroidx/media3/exoplayer/offline/DownloadHelper$f;

    .line 12
    iget-object v0, v0, Landroidx/media3/exoplayer/offline/DownloadHelper$f;->j:[Landroidx/media3/exoplayer/source/r0;

    .line 14
    array-length v0, v0

    .line 15
    return v0
.end method

.method public N(I)Landroidx/media3/exoplayer/source/f2;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/offline/DownloadHelper;->p()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->n:[Landroidx/media3/exoplayer/source/f2;

    .line 6
    aget-object p1, v0, p1

    .line 8
    return-object p1
.end method

.method public O(II)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/trackselection/v;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/offline/DownloadHelper;->p()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->q:[[Ljava/util/List;

    .line 6
    aget-object p1, v0, p1

    .line 8
    aget-object p1, p1, p2

    .line 10
    return-object p1
.end method

.method public P(I)Landroidx/media3/common/x4;
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/offline/DownloadHelper;->p()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->o:[Landroidx/media3/exoplayer/trackselection/y$a;

    .line 6
    aget-object v0, v0, p1

    .line 8
    iget-object v1, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->q:[[Ljava/util/List;

    .line 10
    aget-object p1, v1, p1

    .line 12
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/trackselection/d0;->b(Landroidx/media3/exoplayer/trackselection/y$a;[Ljava/util/List;)Landroidx/media3/common/x4;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public Y(Landroidx/media3/exoplayer/offline/DownloadHelper$b;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->l:Landroidx/media3/exoplayer/offline/DownloadHelper$b;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 11
    iput-object p1, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->l:Landroidx/media3/exoplayer/offline/DownloadHelper$b;

    .line 13
    iget v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->c:I

    .line 15
    if-eqz v0, :cond_1

    .line 17
    new-instance p1, Landroidx/media3/exoplayer/offline/DownloadHelper$f;

    .line 19
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->b:Landroidx/media3/exoplayer/source/s0;

    .line 21
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    invoke-direct {p1, v0, p0}, Landroidx/media3/exoplayer/offline/DownloadHelper$f;-><init>(Landroidx/media3/exoplayer/source/s0;Landroidx/media3/exoplayer/offline/DownloadHelper;)V

    .line 27
    iput-object p1, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->m:Landroidx/media3/exoplayer/offline/DownloadHelper$f;

    .line 29
    return-void

    .line 30
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->h:Landroid/os/Handler;

    .line 32
    new-instance v1, Landroidx/media3/exoplayer/offline/h;

    .line 34
    invoke-direct {v1, p0, p1}, Landroidx/media3/exoplayer/offline/h;-><init>(Landroidx/media3/exoplayer/offline/DownloadHelper;Landroidx/media3/exoplayer/offline/DownloadHelper$b;)V

    .line 37
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 40
    return-void
.end method

.method public Z()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->m:Landroidx/media3/exoplayer/offline/DownloadHelper$f;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/media3/exoplayer/offline/DownloadHelper$f;->e()V

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->d:Landroidx/media3/exoplayer/trackselection/o;

    .line 10
    invoke-virtual {v0}, Landroidx/media3/exoplayer/trackselection/o;->j()V

    .line 13
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->e:Landroidx/media3/exoplayer/j5;

    .line 15
    invoke-interface {v0}, Landroidx/media3/exoplayer/j5;->release()V

    .line 18
    return-void
.end method

.method public a0(ILandroidx/media3/common/t4;)V
    .locals 0

    .prologue
    .line 1
    :try_start_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/offline/DownloadHelper;->p()V

    .line 4
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/offline/DownloadHelper;->r(I)V

    .line 7
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/offline/DownloadHelper;->n(ILandroidx/media3/common/t4;)V
    :try_end_0
    .catch Landroidx/media3/exoplayer/ExoPlaybackException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    return-void

    .line 11
    :catch_0
    move-exception p1

    .line 12
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 14
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    .line 17
    throw p2
.end method

.method public varargs j([Ljava/lang/String;)V
    .locals 8

    .prologue
    .line 1
    :try_start_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/offline/DownloadHelper;->p()V

    .line 4
    sget-object v0, Landroidx/media3/exoplayer/offline/DownloadHelper;->r:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/trackselection/o$e;->V()Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->W(Z)Landroidx/media3/common/t4$c;

    .line 14
    iget-object v2, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->e:Landroidx/media3/exoplayer/j5;

    .line 16
    invoke-interface {v2}, Landroidx/media3/exoplayer/j5;->a()[Landroidx/media3/exoplayer/i5;

    .line 19
    move-result-object v2

    .line 20
    array-length v3, v2

    .line 21
    const/4 v4, 0x0

    .line 22
    move v5, v4

    .line 23
    :goto_0
    if-ge v5, v3, :cond_1

    .line 25
    aget-object v6, v2, v5

    .line 27
    invoke-interface {v6}, Landroidx/media3/exoplayer/i5;->h()I

    .line 30
    move-result v6

    .line 31
    if-eq v6, v1, :cond_0

    .line 33
    move v7, v1

    .line 34
    goto :goto_1

    .line 35
    :cond_0
    move v7, v4

    .line 36
    :goto_1
    invoke-virtual {v0, v6, v7}, Landroidx/media3/exoplayer/trackselection/o$e$a;->E0(IZ)Landroidx/media3/common/t4$c;

    .line 39
    add-int/lit8 v5, v5, 0x1

    .line 41
    goto :goto_0

    .line 42
    :catch_0
    move-exception p1

    .line 43
    goto :goto_4

    .line 44
    :cond_1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/offline/DownloadHelper;->M()I

    .line 47
    move-result v1

    .line 48
    array-length v2, p1

    .line 49
    move v3, v4

    .line 50
    :goto_2
    if-ge v3, v2, :cond_3

    .line 52
    aget-object v5, p1, v3

    .line 54
    invoke-virtual {v0, v5}, Landroidx/media3/exoplayer/trackselection/o$e$a;->k0(Ljava/lang/String;)Landroidx/media3/common/t4$c;

    .line 57
    invoke-virtual {v0}, Landroidx/media3/exoplayer/trackselection/o$e$a;->a1()Landroidx/media3/exoplayer/trackselection/o$e;

    .line 60
    move-result-object v5

    .line 61
    move v6, v4

    .line 62
    :goto_3
    if-ge v6, v1, :cond_2

    .line 64
    invoke-direct {p0, v6, v5}, Landroidx/media3/exoplayer/offline/DownloadHelper;->n(ILandroidx/media3/common/t4;)V
    :try_end_0
    .catch Landroidx/media3/exoplayer/ExoPlaybackException; {:try_start_0 .. :try_end_0} :catch_0

    .line 67
    add-int/lit8 v6, v6, 0x1

    .line 69
    goto :goto_3

    .line 70
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 72
    goto :goto_2

    .line 73
    :cond_3
    return-void

    .line 74
    :goto_4
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 76
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    .line 79
    throw v0
.end method

.method public varargs k(Z[Ljava/lang/String;)V
    .locals 7

    .prologue
    .line 1
    :try_start_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/offline/DownloadHelper;->p()V

    .line 4
    sget-object v0, Landroidx/media3/exoplayer/offline/DownloadHelper;->r:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/trackselection/o$e;->V()Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->D0(Z)Landroidx/media3/common/t4$c;

    .line 13
    const/4 p1, 0x1

    .line 14
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->W(Z)Landroidx/media3/common/t4$c;

    .line 17
    iget-object v1, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->e:Landroidx/media3/exoplayer/j5;

    .line 19
    invoke-interface {v1}, Landroidx/media3/exoplayer/j5;->a()[Landroidx/media3/exoplayer/i5;

    .line 22
    move-result-object v1

    .line 23
    array-length v2, v1

    .line 24
    const/4 v3, 0x0

    .line 25
    move v4, v3

    .line 26
    :goto_0
    if-ge v4, v2, :cond_1

    .line 28
    aget-object v5, v1, v4

    .line 30
    invoke-interface {v5}, Landroidx/media3/exoplayer/i5;->h()I

    .line 33
    move-result v5

    .line 34
    const/4 v6, 0x3

    .line 35
    if-eq v5, v6, :cond_0

    .line 37
    move v6, p1

    .line 38
    goto :goto_1

    .line 39
    :cond_0
    move v6, v3

    .line 40
    :goto_1
    invoke-virtual {v0, v5, v6}, Landroidx/media3/exoplayer/trackselection/o$e$a;->E0(IZ)Landroidx/media3/common/t4$c;

    .line 43
    add-int/lit8 v4, v4, 0x1

    .line 45
    goto :goto_0

    .line 46
    :catch_0
    move-exception p1

    .line 47
    goto :goto_4

    .line 48
    :cond_1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/offline/DownloadHelper;->M()I

    .line 51
    move-result p1

    .line 52
    array-length v1, p2

    .line 53
    move v2, v3

    .line 54
    :goto_2
    if-ge v2, v1, :cond_3

    .line 56
    aget-object v4, p2, v2

    .line 58
    invoke-virtual {v0, v4}, Landroidx/media3/exoplayer/trackselection/o$e$a;->q0(Ljava/lang/String;)Landroidx/media3/common/t4$c;

    .line 61
    invoke-virtual {v0}, Landroidx/media3/exoplayer/trackselection/o$e$a;->a1()Landroidx/media3/exoplayer/trackselection/o$e;

    .line 64
    move-result-object v4

    .line 65
    move v5, v3

    .line 66
    :goto_3
    if-ge v5, p1, :cond_2

    .line 68
    invoke-direct {p0, v5, v4}, Landroidx/media3/exoplayer/offline/DownloadHelper;->n(ILandroidx/media3/common/t4;)V
    :try_end_0
    .catch Landroidx/media3/exoplayer/ExoPlaybackException; {:try_start_0 .. :try_end_0} :catch_0

    .line 71
    add-int/lit8 v5, v5, 0x1

    .line 73
    goto :goto_3

    .line 74
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 76
    goto :goto_2

    .line 77
    :cond_3
    return-void

    .line 78
    :goto_4
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 80
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    .line 83
    throw p2
.end method

.method public l(ILandroidx/media3/common/t4;)V
    .locals 0

    .prologue
    .line 1
    :try_start_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/offline/DownloadHelper;->p()V

    .line 4
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/offline/DownloadHelper;->n(ILandroidx/media3/common/t4;)V
    :try_end_0
    .catch Landroidx/media3/exoplayer/ExoPlaybackException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return-void

    .line 8
    :catch_0
    move-exception p1

    .line 9
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 11
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    .line 14
    throw p2
.end method

.method public m(IILandroidx/media3/exoplayer/trackselection/o$e;Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Landroidx/media3/exoplayer/trackselection/o$e;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/trackselection/o$g;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/offline/DownloadHelper;->p()V

    .line 4
    invoke-virtual {p3}, Landroidx/media3/exoplayer/trackselection/o$e;->V()Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 7
    move-result-object p3

    .line 8
    const/4 v0, 0x0

    .line 9
    move v1, v0

    .line 10
    :goto_0
    iget-object v2, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->o:[Landroidx/media3/exoplayer/trackselection/y$a;

    .line 12
    aget-object v2, v2, p1

    .line 14
    invoke-virtual {v2}, Landroidx/media3/exoplayer/trackselection/y$a;->d()I

    .line 17
    move-result v2

    .line 18
    if-ge v1, v2, :cond_1

    .line 20
    if-eq v1, p2, :cond_0

    .line 22
    const/4 v2, 0x1

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    move v2, v0

    .line 25
    :goto_1
    invoke-virtual {p3, v1, v2}, Landroidx/media3/exoplayer/trackselection/o$e$a;->k2(IZ)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 28
    add-int/lit8 v1, v1, 0x1

    .line 30
    goto :goto_0

    .line 31
    :catch_0
    move-exception p1

    .line 32
    goto :goto_3

    .line 33
    :cond_1
    invoke-interface {p4}, Ljava/util/List;->isEmpty()Z

    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_2

    .line 39
    invoke-virtual {p3}, Landroidx/media3/exoplayer/trackselection/o$e$a;->a1()Landroidx/media3/exoplayer/trackselection/o$e;

    .line 42
    move-result-object p2

    .line 43
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/offline/DownloadHelper;->n(ILandroidx/media3/common/t4;)V

    .line 46
    return-void

    .line 47
    :cond_2
    iget-object v1, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->o:[Landroidx/media3/exoplayer/trackselection/y$a;

    .line 49
    aget-object v1, v1, p1

    .line 51
    invoke-virtual {v1, p2}, Landroidx/media3/exoplayer/trackselection/y$a;->h(I)Landroidx/media3/exoplayer/source/f2;

    .line 54
    move-result-object v1

    .line 55
    :goto_2
    invoke-interface {p4}, Ljava/util/List;->size()I

    .line 58
    move-result v2

    .line 59
    if-ge v0, v2, :cond_3

    .line 61
    invoke-interface {p4, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 64
    move-result-object v2

    .line 65
    check-cast v2, Landroidx/media3/exoplayer/trackselection/o$g;

    .line 67
    invoke-virtual {p3, p2, v1, v2}, Landroidx/media3/exoplayer/trackselection/o$e$a;->n2(ILandroidx/media3/exoplayer/source/f2;Landroidx/media3/exoplayer/trackselection/o$g;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 70
    invoke-virtual {p3}, Landroidx/media3/exoplayer/trackselection/o$e$a;->a1()Landroidx/media3/exoplayer/trackselection/o$e;

    .line 73
    move-result-object v2

    .line 74
    invoke-direct {p0, p1, v2}, Landroidx/media3/exoplayer/offline/DownloadHelper;->n(ILandroidx/media3/common/t4;)V
    :try_end_0
    .catch Landroidx/media3/exoplayer/ExoPlaybackException; {:try_start_0 .. :try_end_0} :catch_0

    .line 77
    add-int/lit8 v0, v0, 0x1

    .line 79
    goto :goto_2

    .line 80
    :cond_3
    return-void

    .line 81
    :goto_3
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 83
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    .line 86
    throw p2
.end method

.method public r(I)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/offline/DownloadHelper;->p()V

    .line 4
    const/4 v0, 0x0

    .line 5
    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->e:Landroidx/media3/exoplayer/j5;

    .line 7
    invoke-interface {v1}, Landroidx/media3/exoplayer/j5;->size()I

    .line 10
    move-result v1

    .line 11
    if-ge v0, v1, :cond_0

    .line 13
    iget-object v1, p0, Landroidx/media3/exoplayer/offline/DownloadHelper;->p:[[Ljava/util/List;

    .line 15
    aget-object v1, v1, p1

    .line 17
    aget-object v1, v1, v0

    .line 19
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 22
    add-int/lit8 v0, v0, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return-void
.end method
