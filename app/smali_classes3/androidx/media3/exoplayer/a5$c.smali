.class Landroidx/media3/exoplayer/a5$c;
.super Ljava/lang/Object;
.source "MetadataRetrieverInternal.java"

# interfaces
.implements Lcom/google/common/util/concurrent/e1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/media3/exoplayer/a5;->d()Lcom/google/common/util/concurrent/t1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/google/common/util/concurrent/e1<",
        "Landroidx/media3/common/o4;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Lcom/google/common/util/concurrent/m2;

.field final synthetic b:Landroidx/media3/exoplayer/a5;


# direct methods
.method constructor <init>(Landroidx/media3/exoplayer/a5;Lcom/google/common/util/concurrent/m2;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010
        }
        names = {
            null,
            null
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/a5$c;->b:Landroidx/media3/exoplayer/a5;

    .line 3
    iput-object p2, p0, Landroidx/media3/exoplayer/a5$c;->a:Lcom/google/common/util/concurrent/m2;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/common/o4;)V
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/common/o4;->z()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object p1, p0, Landroidx/media3/exoplayer/a5$c;->a:Lcom/google/common/util/concurrent/m2;

    .line 9
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 14
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p1, v0}, Lcom/google/common/util/concurrent/m2;->set(Ljava/lang/Object;)Z

    .line 21
    return-void

    .line 22
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/a5$c;->a:Lcom/google/common/util/concurrent/m2;

    .line 24
    new-instance v1, Landroidx/media3/common/o4$d;

    .line 26
    invoke-direct {v1}, Landroidx/media3/common/o4$d;-><init>()V

    .line 29
    const-wide/16 v2, 0x0

    .line 31
    const/4 v4, 0x0

    .line 32
    invoke-virtual {p1, v4, v1, v2, v3}, Landroidx/media3/common/o4;->x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;

    .line 35
    move-result-object p1

    .line 36
    iget-wide v1, p1, Landroidx/media3/common/o4$d;->m:J

    .line 38
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {v0, p1}, Lcom/google/common/util/concurrent/m2;->set(Ljava/lang/Object;)Z

    .line 45
    return-void
.end method

.method public onFailure(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/a5$c;->a:Lcom/google/common/util/concurrent/m2;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/common/util/concurrent/m2;->setException(Ljava/lang/Throwable;)Z

    .line 6
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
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
    check-cast p1, Landroidx/media3/common/o4;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/a5$c;->a(Landroidx/media3/common/o4;)V

    .line 6
    return-void
.end method
