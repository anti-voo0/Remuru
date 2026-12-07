.class Landroidx/media3/exoplayer/source/preload/p$c;
.super Ljava/lang/Object;
.source "DefaultPreloadManager.java"

# interfaces
.implements Landroidx/media3/exoplayer/source/preload/h0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/preload/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "c"
.end annotation


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Lcom/google/common/base/s0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/base/s0<",
            "Landroidx/media3/exoplayer/source/o;",
            ">;"
        }
    .end annotation
.end field

.field private c:Landroidx/media3/datasource/cache/Cache;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private d:Landroidx/media3/datasource/o$a;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method private constructor <init>(Landroid/content/Context;)V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/p$c;->a:Landroid/content/Context;

    .line 4
    new-instance v0, Landroidx/media3/exoplayer/source/preload/w;

    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/source/preload/w;-><init>(Landroid/content/Context;)V

    .line 5
    invoke-static {v0}, Lcom/google/common/base/t0;->b(Lcom/google/common/base/s0;)Lcom/google/common/base/s0;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/p$c;->b:Lcom/google/common/base/s0;

    return-void
.end method

.method synthetic constructor <init>(Landroid/content/Context;Landroidx/media3/exoplayer/source/preload/p$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/preload/p$c;-><init>(Landroid/content/Context;)V

    return-void
.end method

.method public static synthetic c(Landroid/content/Context;)Landroidx/media3/exoplayer/source/o;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/o;

    .line 3
    invoke-direct {v0, p0}, Landroidx/media3/exoplayer/source/o;-><init>(Landroid/content/Context;)V

    .line 6
    return-object v0
.end method


# virtual methods
.method public bridge synthetic a(Landroidx/media3/datasource/o$a;)Landroidx/media3/exoplayer/source/preload/h0;
    .locals 0
    .param p1    # Landroidx/media3/datasource/o$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/preload/p$c;->f(Landroidx/media3/datasource/o$a;)Landroidx/media3/exoplayer/source/preload/p$c;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic b(Landroidx/media3/datasource/cache/Cache;)Landroidx/media3/exoplayer/source/preload/h0;
    .locals 0
    .param p1    # Landroidx/media3/datasource/cache/Cache;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/preload/p$c;->e(Landroidx/media3/datasource/cache/Cache;)Landroidx/media3/exoplayer/source/preload/p$c;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public d()Landroidx/media3/exoplayer/source/s0$a;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/p$c;->b:Lcom/google/common/base/s0;

    .line 3
    invoke-interface {v0}, Lcom/google/common/base/s0;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/media3/exoplayer/source/o;

    .line 9
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/p$c;->d:Landroidx/media3/datasource/o$a;

    .line 11
    if-eqz v1, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance v1, Landroidx/media3/datasource/w$a;

    .line 16
    iget-object v2, p0, Landroidx/media3/exoplayer/source/preload/p$c;->a:Landroid/content/Context;

    .line 18
    invoke-direct {v1, v2}, Landroidx/media3/datasource/w$a;-><init>(Landroid/content/Context;)V

    .line 21
    :goto_0
    iget-object v2, p0, Landroidx/media3/exoplayer/source/preload/p$c;->c:Landroidx/media3/datasource/cache/Cache;

    .line 23
    if-eqz v2, :cond_1

    .line 25
    new-instance v3, Landroidx/media3/datasource/cache/a$d;

    .line 27
    invoke-direct {v3}, Landroidx/media3/datasource/cache/a$d;-><init>()V

    .line 30
    invoke-virtual {v3, v1}, Landroidx/media3/datasource/cache/a$d;->p(Landroidx/media3/datasource/o$a;)Landroidx/media3/datasource/cache/a$d;

    .line 33
    invoke-virtual {v3, v2}, Landroidx/media3/datasource/cache/a$d;->j(Landroidx/media3/datasource/cache/Cache;)Landroidx/media3/datasource/cache/a$d;

    .line 36
    const/4 v1, 0x0

    .line 37
    invoke-virtual {v3, v1}, Landroidx/media3/datasource/cache/a$d;->m(Landroidx/media3/datasource/n$a;)Landroidx/media3/datasource/cache/a$d;

    .line 40
    invoke-virtual {v0, v3}, Landroidx/media3/exoplayer/source/o;->w(Landroidx/media3/datasource/o$a;)Landroidx/media3/exoplayer/source/o;

    .line 43
    return-object v0

    .line 44
    :cond_1
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/source/o;->w(Landroidx/media3/datasource/o$a;)Landroidx/media3/exoplayer/source/o;

    .line 47
    return-object v0
.end method

.method public e(Landroidx/media3/datasource/cache/Cache;)Landroidx/media3/exoplayer/source/preload/p$c;
    .locals 0
    .param p1    # Landroidx/media3/datasource/cache/Cache;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/p$c;->c:Landroidx/media3/datasource/cache/Cache;

    .line 3
    return-object p0
.end method

.method public f(Landroidx/media3/datasource/o$a;)Landroidx/media3/exoplayer/source/preload/p$c;
    .locals 0
    .param p1    # Landroidx/media3/datasource/o$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/p$c;->d:Landroidx/media3/datasource/o$a;

    .line 3
    return-object p0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/preload/p$c;->d()Landroidx/media3/exoplayer/source/s0$a;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
