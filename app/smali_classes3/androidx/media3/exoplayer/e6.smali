.class public final synthetic Landroidx/media3/exoplayer/e6;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/google/common/base/t;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/f6;

.field public final synthetic b:Z

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/f6;ZI)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/e6;->a:Landroidx/media3/exoplayer/f6;

    .line 6
    iput-boolean p2, p0, Landroidx/media3/exoplayer/e6;->b:Z

    .line 8
    iput p3, p0, Landroidx/media3/exoplayer/e6;->c:I

    .line 10
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/e6;->a:Landroidx/media3/exoplayer/f6;

    .line 3
    iget-boolean v1, p0, Landroidx/media3/exoplayer/e6;->b:Z

    .line 5
    iget v2, p0, Landroidx/media3/exoplayer/e6;->c:I

    .line 7
    check-cast p1, Landroidx/media3/exoplayer/f6$c;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/media3/exoplayer/f6;->j(Landroidx/media3/exoplayer/f6;ZILandroidx/media3/exoplayer/f6$c;)Landroidx/media3/exoplayer/f6$c;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
