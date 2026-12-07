.class Landroidx/media3/exoplayer/a5$a;
.super Ljava/lang/Object;
.source "MetadataRetrieverInternal.java"

# interfaces
.implements Lcom/google/common/util/concurrent/e1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/media3/exoplayer/a5;->f()Lcom/google/common/util/concurrent/t1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/google/common/util/concurrent/e1<",
        "Landroidx/media3/exoplayer/a5$d;",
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
    iput-object p1, p0, Landroidx/media3/exoplayer/a5$a;->b:Landroidx/media3/exoplayer/a5;

    .line 3
    iput-object p2, p0, Landroidx/media3/exoplayer/a5$a;->a:Lcom/google/common/util/concurrent/m2;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/exoplayer/a5$d;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/a5$a;->a:Lcom/google/common/util/concurrent/m2;

    .line 3
    iget-object p1, p1, Landroidx/media3/exoplayer/a5$d;->a:Landroidx/media3/exoplayer/source/f2;

    .line 5
    invoke-virtual {v0, p1}, Lcom/google/common/util/concurrent/m2;->set(Ljava/lang/Object;)Z

    .line 8
    return-void
.end method

.method public onFailure(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/a5$a;->a:Lcom/google/common/util/concurrent/m2;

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
    check-cast p1, Landroidx/media3/exoplayer/a5$d;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/a5$a;->a(Landroidx/media3/exoplayer/a5$d;)V

    .line 6
    return-void
.end method
