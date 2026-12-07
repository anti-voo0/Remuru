.class public final Landroidx/media3/exoplayer/trackselection/a0$a;
.super Ljava/lang/Object;
.source "RandomTrackSelection.java"

# interfaces
.implements Landroidx/media3/exoplayer/trackselection/v$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/trackselection/a0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private final a:Ljava/util/Random;


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/Random;

    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    iput-object v0, p0, Landroidx/media3/exoplayer/trackselection/a0$a;->a:Ljava/util/Random;

    return-void
.end method

.method public constructor <init>(I)V
    .locals 3

    .prologue
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/Random;

    int-to-long v1, p1

    invoke-direct {v0, v1, v2}, Ljava/util/Random;-><init>(J)V

    iput-object v0, p0, Landroidx/media3/exoplayer/trackselection/a0$a;->a:Ljava/util/Random;

    return-void
.end method

.method public static synthetic b(Landroidx/media3/exoplayer/trackselection/a0$a;Landroidx/media3/exoplayer/trackselection/v$a;)Landroidx/media3/exoplayer/trackselection/v;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    new-instance v0, Landroidx/media3/exoplayer/trackselection/a0;

    .line 6
    iget-object v1, p1, Landroidx/media3/exoplayer/trackselection/v$a;->a:Landroidx/media3/common/q4;

    .line 8
    iget-object v2, p1, Landroidx/media3/exoplayer/trackselection/v$a;->b:[I

    .line 10
    iget p1, p1, Landroidx/media3/exoplayer/trackselection/v$a;->c:I

    .line 12
    iget-object p0, p0, Landroidx/media3/exoplayer/trackselection/a0$a;->a:Ljava/util/Random;

    .line 14
    invoke-direct {v0, v1, v2, p1, p0}, Landroidx/media3/exoplayer/trackselection/a0;-><init>(Landroidx/media3/common/q4;[IILjava/util/Random;)V

    .line 17
    return-object v0
.end method


# virtual methods
.method public a([Landroidx/media3/exoplayer/trackselection/v$a;Landroidx/media3/exoplayer/upstream/d;Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/common/o4;)[Landroidx/media3/exoplayer/trackselection/v;
    .locals 0

    .prologue
    .line 1
    new-instance p2, Landroidx/media3/exoplayer/trackselection/z;

    .line 3
    invoke-direct {p2, p0}, Landroidx/media3/exoplayer/trackselection/z;-><init>(Landroidx/media3/exoplayer/trackselection/a0$a;)V

    .line 6
    invoke-static {p1, p2}, Landroidx/media3/exoplayer/trackselection/d0;->c([Landroidx/media3/exoplayer/trackselection/v$a;Landroidx/media3/exoplayer/trackselection/d0$a;)[Landroidx/media3/exoplayer/trackselection/v;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method
