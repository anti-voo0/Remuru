.class public final synthetic Landroidx/media3/exoplayer/audio/w;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/audio/f0$a;

.field public final synthetic b:I

.field public final synthetic c:J

.field public final synthetic d:J


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/audio/f0$a;IJJ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/w;->a:Landroidx/media3/exoplayer/audio/f0$a;

    .line 6
    iput p2, p0, Landroidx/media3/exoplayer/audio/w;->b:I

    .line 8
    iput-wide p3, p0, Landroidx/media3/exoplayer/audio/w;->c:J

    .line 10
    iput-wide p5, p0, Landroidx/media3/exoplayer/audio/w;->d:J

    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w;->a:Landroidx/media3/exoplayer/audio/f0$a;

    .line 3
    iget v1, p0, Landroidx/media3/exoplayer/audio/w;->b:I

    .line 5
    iget-wide v2, p0, Landroidx/media3/exoplayer/audio/w;->c:J

    .line 7
    iget-wide v4, p0, Landroidx/media3/exoplayer/audio/w;->d:J

    .line 9
    invoke-static/range {v0 .. v5}, Landroidx/media3/exoplayer/audio/f0$a;->b(Landroidx/media3/exoplayer/audio/f0$a;IJJ)V

    .line 12
    return-void
.end method
