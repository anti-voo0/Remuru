.class public final synthetic Landroidx/media3/exoplayer/video/g0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/video/r0$a;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:J

.field public final synthetic d:J


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/video/r0$a;Ljava/lang/String;JJ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/video/g0;->a:Landroidx/media3/exoplayer/video/r0$a;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/video/g0;->b:Ljava/lang/String;

    .line 8
    iput-wide p3, p0, Landroidx/media3/exoplayer/video/g0;->c:J

    .line 10
    iput-wide p5, p0, Landroidx/media3/exoplayer/video/g0;->d:J

    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/g0;->a:Landroidx/media3/exoplayer/video/r0$a;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/video/g0;->b:Ljava/lang/String;

    .line 5
    iget-wide v2, p0, Landroidx/media3/exoplayer/video/g0;->c:J

    .line 7
    iget-wide v4, p0, Landroidx/media3/exoplayer/video/g0;->d:J

    .line 9
    invoke-static/range {v0 .. v5}, Landroidx/media3/exoplayer/video/r0$a;->a(Landroidx/media3/exoplayer/video/r0$a;Ljava/lang/String;JJ)V

    .line 12
    return-void
.end method
