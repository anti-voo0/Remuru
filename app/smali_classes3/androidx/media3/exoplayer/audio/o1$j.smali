.class final Landroidx/media3/exoplayer/audio/o1$j;
.super Ljava/lang/Object;
.source "DefaultAudioSink.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/audio/o1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "j"
.end annotation


# instance fields
.field public final a:Landroidx/media3/common/l1;

.field public final b:J

.field public final c:J

.field public d:J


# direct methods
.method private constructor <init>(Landroidx/media3/common/l1;JJ)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/o1$j;->a:Landroidx/media3/common/l1;

    .line 4
    iput-wide p2, p0, Landroidx/media3/exoplayer/audio/o1$j;->b:J

    .line 5
    iput-wide p4, p0, Landroidx/media3/exoplayer/audio/o1$j;->c:J

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/common/l1;JJLandroidx/media3/exoplayer/audio/o1$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p5}, Landroidx/media3/exoplayer/audio/o1$j;-><init>(Landroidx/media3/common/l1;JJ)V

    return-void
.end method
