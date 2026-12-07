.class public final Landroidx/media3/common/IllegalSeekPositionException;
.super Ljava/lang/IllegalStateException;
.source "IllegalSeekPositionException.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field public final a:Landroidx/media3/common/o4;

.field public final b:I

.field public final c:J


# direct methods
.method public constructor <init>(Landroidx/media3/common/o4;IJ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/common/IllegalSeekPositionException;->a:Landroidx/media3/common/o4;

    .line 6
    iput p2, p0, Landroidx/media3/common/IllegalSeekPositionException;->b:I

    .line 8
    iput-wide p3, p0, Landroidx/media3/common/IllegalSeekPositionException;->c:J

    .line 10
    return-void
.end method
