.class Landroidx/media3/exoplayer/source/preload/p$b$a;
.super Ljava/lang/Object;
.source "DefaultPreloadManager.java"

# interfaces
.implements Landroidx/media3/exoplayer/source/preload/h0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/media3/exoplayer/source/preload/p$b;->z(Landroidx/media3/exoplayer/source/s0$a;)Landroidx/media3/exoplayer/source/preload/p$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/media3/exoplayer/source/s0$a;

.field final synthetic b:Landroidx/media3/exoplayer/source/preload/p$b;


# direct methods
.method constructor <init>(Landroidx/media3/exoplayer/source/preload/p$b;Landroidx/media3/exoplayer/source/s0$a;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010
        }
        names = {
            null,
            null
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/p$b$a;->b:Landroidx/media3/exoplayer/source/preload/p$b;

    .line 3
    iput-object p2, p0, Landroidx/media3/exoplayer/source/preload/p$b$a;->a:Landroidx/media3/exoplayer/source/s0$a;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/datasource/o$a;)Landroidx/media3/exoplayer/source/preload/h0;
    .locals 0
    .param p1    # Landroidx/media3/datasource/o$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method public b(Landroidx/media3/datasource/cache/Cache;)Landroidx/media3/exoplayer/source/preload/h0;
    .locals 0
    .param p1    # Landroidx/media3/datasource/cache/Cache;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method public c()Landroidx/media3/exoplayer/source/s0$a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/p$b$a;->a:Landroidx/media3/exoplayer/source/s0$a;

    .line 3
    return-object v0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/preload/p$b$a;->c()Landroidx/media3/exoplayer/source/s0$a;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
