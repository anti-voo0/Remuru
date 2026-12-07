.class final Landroidx/media3/exoplayer/a5$e$a$a;
.super Ljava/lang/Object;
.source "MetadataRetrieverInternal.java"

# interfaces
.implements Landroidx/media3/exoplayer/source/s0$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/a5$e$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/a5$e$a$a$a;
    }
.end annotation


# instance fields
.field private final a:Landroidx/media3/exoplayer/a5$e$a$a$a;

.field private final b:Landroidx/media3/exoplayer/upstream/b;

.field private c:Z

.field final synthetic d:Landroidx/media3/exoplayer/a5$e$a;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/a5$e$a;)V
    .locals 3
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
    iput-object p1, p0, Landroidx/media3/exoplayer/a5$e$a$a;->d:Landroidx/media3/exoplayer/a5$e$a;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance p1, Landroidx/media3/exoplayer/a5$e$a$a$a;

    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-direct {p1, p0, v0}, Landroidx/media3/exoplayer/a5$e$a$a$a;-><init>(Landroidx/media3/exoplayer/a5$e$a$a;Landroidx/media3/exoplayer/a5$a;)V

    .line 12
    iput-object p1, p0, Landroidx/media3/exoplayer/a5$e$a$a;->a:Landroidx/media3/exoplayer/a5$e$a$a$a;

    .line 14
    new-instance p1, Landroidx/media3/exoplayer/upstream/i;

    .line 16
    const/4 v0, 0x0

    .line 17
    const/4 v1, 0x1

    .line 18
    const/high16 v2, 0x10000

    .line 20
    invoke-direct {p1, v1, v2, v0}, Landroidx/media3/exoplayer/upstream/i;-><init>(ZII)V

    .line 23
    iput-object p1, p0, Landroidx/media3/exoplayer/a5$e$a$a;->b:Landroidx/media3/exoplayer/upstream/b;

    .line 25
    return-void
.end method


# virtual methods
.method public G(Landroidx/media3/exoplayer/source/s0;Landroidx/media3/common/o4;)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/a5$e$a$a;->d:Landroidx/media3/exoplayer/a5$e$a;

    .line 3
    invoke-static {v0, p2}, Landroidx/media3/exoplayer/a5$e$a;->b(Landroidx/media3/exoplayer/a5$e$a;Landroidx/media3/common/o4;)Landroidx/media3/common/o4;

    .line 6
    iget-boolean v0, p0, Landroidx/media3/exoplayer/a5$e$a$a;->c:Z

    .line 8
    if-eqz v0, :cond_0

    .line 10
    return-void

    .line 11
    :cond_0
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Landroidx/media3/exoplayer/a5$e$a$a;->c:Z

    .line 14
    iget-object v0, p0, Landroidx/media3/exoplayer/a5$e$a$a;->d:Landroidx/media3/exoplayer/a5$e$a;

    .line 16
    new-instance v1, Landroidx/media3/exoplayer/source/s0$b;

    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-virtual {p2, v2}, Landroidx/media3/common/o4;->v(I)Ljava/lang/Object;

    .line 22
    move-result-object p2

    .line 23
    invoke-direct {v1, p2}, Landroidx/media3/exoplayer/source/s0$b;-><init>(Ljava/lang/Object;)V

    .line 26
    iget-object p2, p0, Landroidx/media3/exoplayer/a5$e$a$a;->b:Landroidx/media3/exoplayer/upstream/b;

    .line 28
    const-wide/16 v2, 0x0

    .line 30
    invoke-interface {p1, v1, p2, v2, v3}, Landroidx/media3/exoplayer/source/s0;->D(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/upstream/b;J)Landroidx/media3/exoplayer/source/r0;

    .line 33
    move-result-object p1

    .line 34
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/a5$e$a;->d(Landroidx/media3/exoplayer/a5$e$a;Landroidx/media3/exoplayer/source/r0;)Landroidx/media3/exoplayer/source/r0;

    .line 37
    iget-object p1, p0, Landroidx/media3/exoplayer/a5$e$a$a;->d:Landroidx/media3/exoplayer/a5$e$a;

    .line 39
    invoke-static {p1}, Landroidx/media3/exoplayer/a5$e$a;->c(Landroidx/media3/exoplayer/a5$e$a;)Landroidx/media3/exoplayer/source/r0;

    .line 42
    move-result-object p1

    .line 43
    iget-object p2, p0, Landroidx/media3/exoplayer/a5$e$a$a;->a:Landroidx/media3/exoplayer/a5$e$a$a$a;

    .line 45
    invoke-interface {p1, p2, v2, v3}, Landroidx/media3/exoplayer/source/r0;->v(Landroidx/media3/exoplayer/source/r0$a;J)V

    .line 48
    return-void
.end method
