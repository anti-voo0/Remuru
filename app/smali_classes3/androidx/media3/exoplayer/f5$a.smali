.class Landroidx/media3/exoplayer/f5$a;
.super Landroidx/media3/exoplayer/source/a0;
.source "PlaylistTimeline.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/media3/exoplayer/f5;->P(Landroidx/media3/exoplayer/source/s1;)Landroidx/media3/exoplayer/f5;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field private final f:Landroidx/media3/common/o4$d;

.field final synthetic g:Landroidx/media3/exoplayer/f5;


# direct methods
.method constructor <init>(Landroidx/media3/exoplayer/f5;Landroidx/media3/common/o4;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x0
        }
        names = {
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/f5$a;->g:Landroidx/media3/exoplayer/f5;

    .line 3
    invoke-direct {p0, p2}, Landroidx/media3/exoplayer/source/a0;-><init>(Landroidx/media3/common/o4;)V

    .line 6
    new-instance p1, Landroidx/media3/common/o4$d;

    .line 8
    invoke-direct {p1}, Landroidx/media3/common/o4$d;-><init>()V

    .line 11
    iput-object p1, p0, Landroidx/media3/exoplayer/f5$a;->f:Landroidx/media3/common/o4$d;

    .line 13
    return-void
.end method


# virtual methods
.method public n(ILandroidx/media3/common/o4$b;Z)Landroidx/media3/common/o4$b;
    .locals 10

    .prologue
    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/media3/exoplayer/source/a0;->n(ILandroidx/media3/common/o4$b;Z)Landroidx/media3/common/o4$b;

    .line 4
    move-result-object v0

    .line 5
    iget p1, v0, Landroidx/media3/common/o4$b;->c:I

    .line 7
    iget-object p3, p0, Landroidx/media3/exoplayer/f5$a;->f:Landroidx/media3/common/o4$d;

    .line 9
    const-wide/16 v1, 0x0

    .line 11
    invoke-virtual {p0, p1, p3, v1, v2}, Landroidx/media3/exoplayer/source/a0;->x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;

    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Landroidx/media3/common/o4$d;->j()Z

    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 21
    iget-object v1, p2, Landroidx/media3/common/o4$b;->a:Ljava/lang/Object;

    .line 23
    iget-object v2, p2, Landroidx/media3/common/o4$b;->b:Ljava/lang/Object;

    .line 25
    iget v3, p2, Landroidx/media3/common/o4$b;->c:I

    .line 27
    iget-wide v4, p2, Landroidx/media3/common/o4$b;->d:J

    .line 29
    iget-wide v6, p2, Landroidx/media3/common/o4$b;->e:J

    .line 31
    sget-object v8, Landroidx/media3/common/b;->l:Landroidx/media3/common/b;

    .line 33
    const/4 v9, 0x1

    .line 34
    invoke-virtual/range {v0 .. v9}, Landroidx/media3/common/o4$b;->x(Ljava/lang/Object;Ljava/lang/Object;IJJLandroidx/media3/common/b;Z)Landroidx/media3/common/o4$b;

    .line 37
    return-object v0

    .line 38
    :cond_0
    const/4 p1, 0x1

    .line 39
    iput-boolean p1, v0, Landroidx/media3/common/o4$b;->f:Z

    .line 41
    return-object v0
.end method
