.class public Landroidx/media3/common/u0;
.super Ljava/lang/Object;
.source "FrameInfo.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field public final a:Landroidx/media3/common/m0;

.field public final b:J


# direct methods
.method public constructor <init>(Landroidx/media3/common/m0;J)V
    .locals 5

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iget-object v0, p1, Landroidx/media3/common/m0;->F:Landroidx/media3/common/a0;

    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v0, :cond_0

    .line 10
    move v0, v2

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move v0, v1

    .line 13
    :goto_0
    const-string v3, "format colorInfo must be set"

    .line 15
    invoke-static {v0, v3}, Lcom/google/common/base/j0;->e(ZLjava/lang/Object;)V

    .line 18
    iget v0, p1, Landroidx/media3/common/m0;->w:I

    .line 20
    if-lez v0, :cond_1

    .line 22
    move v3, v2

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move v3, v1

    .line 25
    :goto_1
    const-string v4, "format width must be positive, but is: %s"

    .line 27
    invoke-static {v3, v4, v0}, Lcom/google/common/base/j0;->k(ZLjava/lang/String;I)V

    .line 30
    iget v0, p1, Landroidx/media3/common/m0;->x:I

    .line 32
    if-lez v0, :cond_2

    .line 34
    move v1, v2

    .line 35
    :cond_2
    const-string v2, "format height must be positive, but is: %s"

    .line 37
    invoke-static {v1, v2, v0}, Lcom/google/common/base/j0;->k(ZLjava/lang/String;I)V

    .line 40
    iput-object p1, p0, Landroidx/media3/common/u0;->a:Landroidx/media3/common/m0;

    .line 42
    iput-wide p2, p0, Landroidx/media3/common/u0;->b:J

    .line 44
    return-void
.end method
