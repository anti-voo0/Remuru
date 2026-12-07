.class public final Landroidx/media3/exoplayer/j$b;
.super Ljava/lang/Object;
.source "DefaultRendererCapabilitiesList.java"

# interfaces
.implements Landroidx/media3/exoplayer/j5$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final a:Landroidx/media3/exoplayer/m5;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Landroidx/media3/exoplayer/m;

    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/m;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Landroidx/media3/exoplayer/j$b;->a:Landroidx/media3/exoplayer/m5;

    return-void
.end method

.method public constructor <init>(Landroidx/media3/exoplayer/m5;)V
    .locals 0

    .prologue
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/j$b;->a:Landroidx/media3/exoplayer/m5;

    return-void
.end method

.method public static synthetic b(Landroidx/media3/common/g1;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic c(Landroidx/media3/common/text/e;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private static synthetic e(Landroidx/media3/common/text/e;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private static synthetic f(Landroidx/media3/common/g1;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method


# virtual methods
.method public bridge synthetic a()Landroidx/media3/exoplayer/j5;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/j$b;->d()Landroidx/media3/exoplayer/j;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public d()Landroidx/media3/exoplayer/j;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/j$b;->a:Landroidx/media3/exoplayer/m5;

    .line 3
    invoke-static {}, Landroidx/media3/common/util/r1;->L()Landroid/os/Handler;

    .line 6
    move-result-object v1

    .line 7
    new-instance v2, Landroidx/media3/exoplayer/j$b$a;

    .line 9
    invoke-direct {v2, p0}, Landroidx/media3/exoplayer/j$b$a;-><init>(Landroidx/media3/exoplayer/j$b;)V

    .line 12
    new-instance v3, Landroidx/media3/exoplayer/j$b$b;

    .line 14
    invoke-direct {v3, p0}, Landroidx/media3/exoplayer/j$b$b;-><init>(Landroidx/media3/exoplayer/j$b;)V

    .line 17
    new-instance v4, Landroidx/media3/exoplayer/k;

    .line 19
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 22
    new-instance v5, Landroidx/media3/exoplayer/l;

    .line 24
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 27
    invoke-interface/range {v0 .. v5}, Landroidx/media3/exoplayer/m5;->b(Landroid/os/Handler;Landroidx/media3/exoplayer/video/r0;Landroidx/media3/exoplayer/audio/f0;Landroidx/media3/exoplayer/text/h;Landroidx/media3/exoplayer/metadata/b;)[Landroidx/media3/exoplayer/h5;

    .line 30
    move-result-object v0

    .line 31
    new-instance v1, Landroidx/media3/exoplayer/j;

    .line 33
    const/4 v2, 0x0

    .line 34
    invoke-direct {v1, v0, v2}, Landroidx/media3/exoplayer/j;-><init>([Landroidx/media3/exoplayer/h5;Landroidx/media3/exoplayer/j$a;)V

    .line 37
    return-object v1
.end method
