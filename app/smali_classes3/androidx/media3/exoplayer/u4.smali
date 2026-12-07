.class public final synthetic Landroidx/media3/exoplayer/u4;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/v4$a;

.field public final synthetic b:Landroid/util/Pair;

.field public final synthetic c:Landroidx/media3/exoplayer/source/c0;

.field public final synthetic d:Landroidx/media3/exoplayer/source/g0;

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/v4$a;Landroid/util/Pair;Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/u4;->a:Landroidx/media3/exoplayer/v4$a;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/u4;->b:Landroid/util/Pair;

    .line 8
    iput-object p3, p0, Landroidx/media3/exoplayer/u4;->c:Landroidx/media3/exoplayer/source/c0;

    .line 10
    iput-object p4, p0, Landroidx/media3/exoplayer/u4;->d:Landroidx/media3/exoplayer/source/g0;

    .line 12
    iput p5, p0, Landroidx/media3/exoplayer/u4;->e:I

    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/u4;->a:Landroidx/media3/exoplayer/v4$a;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/u4;->b:Landroid/util/Pair;

    .line 5
    iget-object v2, p0, Landroidx/media3/exoplayer/u4;->c:Landroidx/media3/exoplayer/source/c0;

    .line 7
    iget-object v3, p0, Landroidx/media3/exoplayer/u4;->d:Landroidx/media3/exoplayer/source/g0;

    .line 9
    iget v4, p0, Landroidx/media3/exoplayer/u4;->e:I

    .line 11
    invoke-static {v0, v1, v2, v3, v4}, Landroidx/media3/exoplayer/v4$a;->I(Landroidx/media3/exoplayer/v4$a;Landroid/util/Pair;Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;I)V

    .line 14
    return-void
.end method
