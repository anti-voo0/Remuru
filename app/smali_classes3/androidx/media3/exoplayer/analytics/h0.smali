.class public final synthetic Landroidx/media3/exoplayer/analytics/h0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/media3/common/util/b0$a;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/analytics/b$b;

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:Z


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/analytics/b$b;IIZ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/analytics/h0;->a:Landroidx/media3/exoplayer/analytics/b$b;

    .line 6
    iput p2, p0, Landroidx/media3/exoplayer/analytics/h0;->b:I

    .line 8
    iput p3, p0, Landroidx/media3/exoplayer/analytics/h0;->c:I

    .line 10
    iput-boolean p4, p0, Landroidx/media3/exoplayer/analytics/h0;->d:Z

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/h0;->a:Landroidx/media3/exoplayer/analytics/b$b;

    .line 3
    iget v1, p0, Landroidx/media3/exoplayer/analytics/h0;->b:I

    .line 5
    iget v2, p0, Landroidx/media3/exoplayer/analytics/h0;->c:I

    .line 7
    iget-boolean v3, p0, Landroidx/media3/exoplayer/analytics/h0;->d:Z

    .line 9
    check-cast p1, Landroidx/media3/exoplayer/analytics/b;

    .line 11
    invoke-interface {p1, v0, v1, v2, v3}, Landroidx/media3/exoplayer/analytics/b;->q0(Landroidx/media3/exoplayer/analytics/b$b;IIZ)V

    .line 14
    return-void
.end method
