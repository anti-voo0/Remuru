.class public interface abstract Landroidx/media3/common/a5;
.super Ljava/lang/Object;
.source "VideoGraph.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/common/a5$b;,
        Landroidx/media3/common/a5$a;
    }
.end annotation


# virtual methods
.method public abstract b()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/VideoFrameProcessingException;
        }
    .end annotation
.end method

.method public abstract c(I)Z
.end method

.method public abstract d(ILjava/lang/Runnable;)V
.end method

.method public abstract e()V
.end method

.method public abstract f(Landroidx/media3/common/k4;)V
    .param p1    # Landroidx/media3/common/k4;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
.end method

.method public abstract flush()V
.end method

.method public abstract g(I)Landroid/view/Surface;
.end method

.method public abstract h(J)V
.end method

.method public abstract i(ILandroidx/media3/common/i1;)V
.end method

.method public abstract j(Landroidx/media3/common/y4;)V
.end method

.method public abstract k(I)V
.end method

.method public abstract l(IILandroidx/media3/common/m0;Ljava/util/List;J)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Landroidx/media3/common/m0;",
            "Ljava/util/List<",
            "Landroidx/media3/common/f0;",
            ">;J)V"
        }
    .end annotation
.end method

.method public abstract m(ILandroid/graphics/Bitmap;Landroidx/media3/common/util/e1;)Z
.end method

.method public abstract n(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/common/f0;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract o()Z
.end method

.method public abstract p(I)I
.end method

.method public abstract q(I)V
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/VideoFrameProcessingException;
        }
    .end annotation
.end method

.method public abstract r(IIJ)Z
.end method

.method public abstract release()V
.end method
