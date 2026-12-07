.class public interface abstract Landroidx/media3/exoplayer/video/VideoSink;
.super Ljava/lang/Object;
.source "VideoSink.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/video/VideoSink$a;,
        Landroidx/media3/exoplayer/video/VideoSink$b;,
        Landroidx/media3/exoplayer/video/VideoSink$d;,
        Landroidx/media3/exoplayer/video/VideoSink$c;,
        Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;
    }
.end annotation


# static fields
.field public static final a:I = 0x1

.field public static final b:I = 0x2

.field public static final c:I = 0x0

.field public static final d:I = 0x1

.field public static final e:I = 0x2


# virtual methods
.method public abstract A()V
.end method

.method public abstract B(Z)V
.end method

.method public abstract C(Z)V
.end method

.method public abstract b()Z
.end method

.method public abstract b0()Z
.end method

.method public abstract c()Landroid/view/Surface;
.end method

.method public abstract e()V
.end method

.method public abstract f(JJ)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;
        }
    .end annotation
.end method

.method public abstract g()V
.end method

.method public abstract h(Landroidx/media3/exoplayer/video/u;)V
.end method

.method public abstract l()V
.end method

.method public abstract m(Landroidx/media3/common/m0;)Z
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;
        }
    .end annotation
.end method

.method public abstract n()V
.end method

.method public abstract o(Landroid/view/Surface;Landroidx/media3/common/util/v0;)V
.end method

.method public abstract p()V
.end method

.method public abstract q(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/common/f0;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract r(F)V
    .param p1    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            fromInclusive = false
        .end annotation
    .end param
.end method

.method public abstract release()V
.end method

.method public abstract s()V
.end method

.method public abstract t(I)V
.end method

.method public abstract u(Landroid/graphics/Bitmap;Landroidx/media3/common/util/e1;)Z
.end method

.method public abstract v(Landroidx/media3/exoplayer/video/VideoSink$c;Ljava/util/concurrent/Executor;)V
.end method

.method public abstract w(ILandroidx/media3/common/m0;JILjava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroidx/media3/common/m0;",
            "JI",
            "Ljava/util/List<",
            "Landroidx/media3/common/f0;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract x(JLandroidx/media3/exoplayer/video/VideoSink$d;)Z
.end method

.method public abstract y(J)V
.end method

.method public abstract z(Z)Z
.end method
