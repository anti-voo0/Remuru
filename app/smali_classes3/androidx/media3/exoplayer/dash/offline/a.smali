.class public final synthetic Landroidx/media3/exoplayer/dash/offline/a;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/google/common/base/s0;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/dash/offline/c;

.field public final synthetic b:Landroidx/media3/datasource/o;

.field public final synthetic c:I

.field public final synthetic d:Landroidx/media3/exoplayer/dash/manifest/j;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/dash/offline/c;Landroidx/media3/datasource/o;ILandroidx/media3/exoplayer/dash/manifest/j;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/offline/a;->a:Landroidx/media3/exoplayer/dash/offline/c;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/dash/offline/a;->b:Landroidx/media3/datasource/o;

    .line 8
    iput p3, p0, Landroidx/media3/exoplayer/dash/offline/a;->c:I

    .line 10
    iput-object p4, p0, Landroidx/media3/exoplayer/dash/offline/a;->d:Landroidx/media3/exoplayer/dash/manifest/j;

    .line 12
    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/offline/a;->a:Landroidx/media3/exoplayer/dash/offline/c;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/dash/offline/a;->b:Landroidx/media3/datasource/o;

    .line 5
    iget v2, p0, Landroidx/media3/exoplayer/dash/offline/a;->c:I

    .line 7
    iget-object v3, p0, Landroidx/media3/exoplayer/dash/offline/a;->d:Landroidx/media3/exoplayer/dash/manifest/j;

    .line 9
    invoke-static {v0, v1, v2, v3}, Landroidx/media3/exoplayer/dash/offline/c;->m(Landroidx/media3/exoplayer/dash/offline/c;Landroidx/media3/datasource/o;ILandroidx/media3/exoplayer/dash/manifest/j;)Landroidx/media3/common/util/u0;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method
