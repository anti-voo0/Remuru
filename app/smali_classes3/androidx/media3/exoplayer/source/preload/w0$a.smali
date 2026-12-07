.class Landroidx/media3/exoplayer/source/preload/w0$a;
.super Ljava/lang/Object;
.source "PreloadMediaPeriod.java"

# interfaces
.implements Landroidx/media3/exoplayer/source/r0$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/media3/exoplayer/source/preload/w0;->q(J)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/media3/exoplayer/source/preload/w0;


# direct methods
.method constructor <init>(Landroidx/media3/exoplayer/source/preload/w0;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/w0$a;->a:Landroidx/media3/exoplayer/source/preload/w0;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/exoplayer/source/r0;)V
    .locals 1

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/source/preload/w0$a;->a:Landroidx/media3/exoplayer/source/preload/w0;

    .line 3
    invoke-static {p1}, Landroidx/media3/exoplayer/source/preload/w0;->b(Landroidx/media3/exoplayer/source/preload/w0;)Landroidx/media3/exoplayer/source/r0$a;

    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/w0$a;->a:Landroidx/media3/exoplayer/source/preload/w0;

    .line 12
    invoke-interface {p1, v0}, Landroidx/media3/exoplayer/source/r1$a;->m(Landroidx/media3/exoplayer/source/r1;)V

    .line 15
    return-void
.end method

.method public h(Landroidx/media3/exoplayer/source/r0;)V
    .locals 1

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/source/preload/w0$a;->a:Landroidx/media3/exoplayer/source/preload/w0;

    .line 3
    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p1, Landroidx/media3/exoplayer/source/preload/w0;->b:Z

    .line 6
    invoke-static {p1}, Landroidx/media3/exoplayer/source/preload/w0;->b(Landroidx/media3/exoplayer/source/preload/w0;)Landroidx/media3/exoplayer/source/r0$a;

    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/w0$a;->a:Landroidx/media3/exoplayer/source/preload/w0;

    .line 15
    invoke-interface {p1, v0}, Landroidx/media3/exoplayer/source/r0$a;->h(Landroidx/media3/exoplayer/source/r0;)V

    .line 18
    return-void
.end method

.method public bridge synthetic m(Landroidx/media3/exoplayer/source/r1;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/preload/w0$a;->a(Landroidx/media3/exoplayer/source/r0;)V

    .line 6
    return-void
.end method
