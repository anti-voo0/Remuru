.class public final synthetic Landroidx/media3/exoplayer/k4;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/v4$a;

.field public final synthetic b:Landroid/util/Pair;

.field public final synthetic c:Landroidx/media3/exoplayer/source/c0;

.field public final synthetic d:Landroidx/media3/exoplayer/source/g0;

.field public final synthetic e:Ljava/io/IOException;

.field public final synthetic f:Z


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/v4$a;Landroid/util/Pair;Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;Ljava/io/IOException;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/k4;->a:Landroidx/media3/exoplayer/v4$a;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/k4;->b:Landroid/util/Pair;

    .line 8
    iput-object p3, p0, Landroidx/media3/exoplayer/k4;->c:Landroidx/media3/exoplayer/source/c0;

    .line 10
    iput-object p4, p0, Landroidx/media3/exoplayer/k4;->d:Landroidx/media3/exoplayer/source/g0;

    .line 12
    iput-object p5, p0, Landroidx/media3/exoplayer/k4;->e:Ljava/io/IOException;

    .line 14
    iput-boolean p6, p0, Landroidx/media3/exoplayer/k4;->f:Z

    .line 16
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/k4;->a:Landroidx/media3/exoplayer/v4$a;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/k4;->b:Landroid/util/Pair;

    .line 5
    iget-object v2, p0, Landroidx/media3/exoplayer/k4;->c:Landroidx/media3/exoplayer/source/c0;

    .line 7
    iget-object v3, p0, Landroidx/media3/exoplayer/k4;->d:Landroidx/media3/exoplayer/source/g0;

    .line 9
    iget-object v4, p0, Landroidx/media3/exoplayer/k4;->e:Ljava/io/IOException;

    .line 11
    iget-boolean v5, p0, Landroidx/media3/exoplayer/k4;->f:Z

    .line 13
    invoke-static/range {v0 .. v5}, Landroidx/media3/exoplayer/v4$a;->x(Landroidx/media3/exoplayer/v4$a;Landroid/util/Pair;Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;Ljava/io/IOException;Z)V

    .line 16
    return-void
.end method
