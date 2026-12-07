.class final Landroidx/media3/exoplayer/image/f$a;
.super Ljava/lang/Object;
.source "ImageRenderer.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/image/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# static fields
.field public static final c:Landroidx/media3/exoplayer/image/f$a;


# instance fields
.field public final a:J

.field public final b:J


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/image/f$a;

    .line 3
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    invoke-direct {v0, v1, v2, v1, v2}, Landroidx/media3/exoplayer/image/f$a;-><init>(JJ)V

    .line 11
    sput-object v0, Landroidx/media3/exoplayer/image/f$a;->c:Landroidx/media3/exoplayer/image/f$a;

    .line 13
    return-void
.end method

.method public constructor <init>(JJ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/media3/exoplayer/image/f$a;->a:J

    .line 6
    iput-wide p3, p0, Landroidx/media3/exoplayer/image/f$a;->b:J

    .line 8
    return-void
.end method
