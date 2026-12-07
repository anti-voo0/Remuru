.class final Landroidx/media3/container/m$a;
.super Ljava/lang/Object;
.source "ReorderingBufferQueue.java"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/container/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Comparable<",
        "Landroidx/media3/container/m$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/common/util/s0;",
            ">;"
        }
    .end annotation
.end field

.field public b:J


# direct methods
.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 9
    iput-wide v0, p0, Landroidx/media3/container/m$a;->b:J

    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 16
    iput-object v0, p0, Landroidx/media3/container/m$a;->a:Ljava/util/List;

    .line 18
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/container/m$a;)I
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/container/m$a;->b:J

    .line 3
    iget-wide v2, p1, Landroidx/media3/container/m$a;->b:J

    .line 5
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Long;->compare(JJ)I

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public b(JLandroidx/media3/common/util/s0;)V
    .locals 2

    .prologue
    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    cmp-long v0, p1, v0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    const/4 v0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 16
    iget-object v0, p0, Landroidx/media3/container/m$a;->a:Ljava/util/List;

    .line 18
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 21
    move-result v0

    .line 22
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 25
    iput-wide p1, p0, Landroidx/media3/container/m$a;->b:J

    .line 27
    iget-object p1, p0, Landroidx/media3/container/m$a;->a:Ljava/util/List;

    .line 29
    invoke-interface {p1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 32
    return-void
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Landroidx/media3/container/m$a;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/media3/container/m$a;->a(Landroidx/media3/container/m$a;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method
