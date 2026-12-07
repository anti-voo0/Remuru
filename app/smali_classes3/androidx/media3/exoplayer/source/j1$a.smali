.class Landroidx/media3/exoplayer/source/j1$a;
.super Landroidx/media3/extractor/g0;
.source "ProgressiveMediaPeriod.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/media3/exoplayer/source/j1;->X()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic b:Landroidx/media3/exoplayer/source/j1;


# direct methods
.method constructor <init>(Landroidx/media3/exoplayer/source/j1;Landroidx/media3/extractor/s0;)V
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
    iput-object p1, p0, Landroidx/media3/exoplayer/source/j1$a;->b:Landroidx/media3/exoplayer/source/j1;

    .line 3
    invoke-direct {p0, p2}, Landroidx/media3/extractor/g0;-><init>(Landroidx/media3/extractor/s0;)V

    .line 6
    return-void
.end method


# virtual methods
.method public k()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1$a;->b:Landroidx/media3/exoplayer/source/j1;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/source/j1;->I(Landroidx/media3/exoplayer/source/j1;)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method
