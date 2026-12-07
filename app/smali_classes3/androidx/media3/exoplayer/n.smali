.class final Landroidx/media3/exoplayer/n;
.super Ljava/lang/Object;
.source "DefaultSuitableOutputChecker.java"

# interfaces
.implements Landroidx/media3/exoplayer/h6;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/n$c;,
        Landroidx/media3/exoplayer/n$b;
    }
.end annotation


# instance fields
.field private final a:Landroidx/media3/exoplayer/h6;


# direct methods
.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 6
    const/16 v1, 0x23

    .line 8
    if-lt v0, v1, :cond_0

    .line 10
    new-instance v0, Landroidx/media3/exoplayer/n$c;

    .line 12
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 15
    iput-object v0, p0, Landroidx/media3/exoplayer/n;->a:Landroidx/media3/exoplayer/h6;

    .line 17
    return-void

    .line 18
    :cond_0
    new-instance v0, Landroidx/media3/exoplayer/n$b;

    .line 20
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 23
    iput-object v0, p0, Landroidx/media3/exoplayer/n;->a:Landroidx/media3/exoplayer/h6;

    .line 25
    return-void
.end method


# virtual methods
.method public a()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/n;->a:Landroidx/media3/exoplayer/h6;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/h6;->a()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public b(Landroidx/media3/exoplayer/h6$a;Landroid/content/Context;Landroid/os/Looper;Landroid/os/Looper;Landroidx/media3/common/util/k;)V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/n;->a:Landroidx/media3/exoplayer/h6;

    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move-object v3, p3

    .line 6
    move-object v4, p4

    .line 7
    move-object v5, p5

    .line 8
    invoke-interface/range {v0 .. v5}, Landroidx/media3/exoplayer/h6;->b(Landroidx/media3/exoplayer/h6$a;Landroid/content/Context;Landroid/os/Looper;Landroid/os/Looper;Landroidx/media3/common/util/k;)V

    .line 11
    return-void
.end method

.method public e()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/n;->a:Landroidx/media3/exoplayer/h6;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/h6;->e()V

    .line 6
    return-void
.end method
