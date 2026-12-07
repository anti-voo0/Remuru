.class public interface abstract Landroidx/media3/exoplayer/audio/AudioSink;
.super Ljava/lang/Object;
.source "AudioSink.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/audio/AudioSink$c;,
        Landroidx/media3/exoplayer/audio/AudioSink$d;,
        Landroidx/media3/exoplayer/audio/AudioSink$UnexpectedDiscontinuityException;,
        Landroidx/media3/exoplayer/audio/AudioSink$WriteException;,
        Landroidx/media3/exoplayer/audio/AudioSink$InitializationException;,
        Landroidx/media3/exoplayer/audio/AudioSink$ConfigurationException;,
        Landroidx/media3/exoplayer/audio/AudioSink$a;,
        Landroidx/media3/exoplayer/audio/AudioSink$b;
    }
.end annotation


# static fields
.field public static final a:I = 0x2

.field public static final b:I = 0x1

.field public static final c:I = 0x0

.field public static final d:J = -0x8000000000000000L

.field public static final e:I = 0x0

.field public static final f:I = 0x1

.field public static final g:I = 0x2


# virtual methods
.method public A(Landroidx/media3/exoplayer/audio/AudioOutputProvider;)V
    .locals 1

    .prologue
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 3
    const-string v0, "AudioSink doesn\'t support setAudioOutputProvider"

    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method public abstract B(Ljava/nio/ByteBuffer;JI)Z
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/audio/AudioSink$InitializationException;,
            Landroidx/media3/exoplayer/audio/AudioSink$WriteException;
        }
    .end annotation
.end method

.method public abstract C()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/audio/AudioSink$WriteException;
        }
    .end annotation
.end method

.method public abstract D(Z)J
.end method

.method public E(J)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public abstract F()V
.end method

.method public abstract a(Landroidx/media3/common/m0;)Z
.end method

.method public abstract b()Z
.end method

.method public abstract c(Landroidx/media3/common/l1;)V
.end method

.method public abstract d()Landroidx/media3/common/l1;
.end method

.method public e(Landroidx/media3/exoplayer/analytics/j4;)V
    .locals 0
    .param p1    # Landroidx/media3/exoplayer/analytics/j4;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    return-void
.end method

.method public abstract f()Landroidx/media3/common/h;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end method

.method public abstract flush()V
.end method

.method public abstract g(F)V
.end method

.method public h(Landroidx/media3/common/util/k;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public i(Landroid/media/AudioDeviceInfo;)V
    .locals 0
    .param p1    # Landroid/media/AudioDeviceInfo;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    return-void
.end method

.method public j(I)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public k(II)V
    .locals 0
    .annotation build Landroidx/annotation/x0;
        value = 0x1d
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public abstract l(Landroidx/media3/common/h;)V
.end method

.method public abstract m()Z
.end method

.method public abstract n(Landroidx/media3/common/m;)V
.end method

.method public abstract o(I)V
.end method

.method public abstract p()J
.end method

.method public abstract pause()V
.end method

.method public abstract play()V
.end method

.method public abstract q(Landroidx/media3/exoplayer/audio/AudioSink$b;)V
.end method

.method public r(I)V
    .locals 0
    .annotation build Landroidx/annotation/x0;
        value = 0x1d
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public release()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public abstract reset()V
.end method

.method public abstract s()V
.end method

.method public abstract t(Z)V
.end method

.method public abstract u(Landroidx/media3/common/m0;I[I)V
    .param p3    # [I
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/audio/AudioSink$ConfigurationException;
        }
    .end annotation
.end method

.method public abstract v()V
.end method

.method public w()Landroidx/media3/exoplayer/audio/e;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public abstract x(Landroidx/media3/common/m0;)I
.end method

.method public y(Landroidx/media3/common/m0;)Landroidx/media3/exoplayer/audio/q;
    .locals 0

    .prologue
    .line 1
    sget-object p1, Landroidx/media3/exoplayer/audio/q;->d:Landroidx/media3/exoplayer/audio/q;

    .line 3
    return-object p1
.end method

.method public abstract z()Z
.end method
