.class public final Landroidx/media3/exoplayer/ExoPlaybackException;
.super Landroidx/media3/common/PlaybackException;
.source "ExoPlaybackException.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/ExoPlaybackException$a;
    }
.end annotation


# static fields
.field public static final W2:I = 0x0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end field

.field public static final X2:I = 0x1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end field

.field public static final Y2:I = 0x2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end field

.field public static final Z2:I = 0x3
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end field


# instance fields
.field public final P2:I
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end field

.field public final Q2:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end field

.field public final R2:I
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end field

.field public final S2:Landroidx/media3/common/m0;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end field

.field public final T2:I
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end field

.field public final U2:Landroidx/media3/exoplayer/source/s0$b;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end field

.field final V2:Z


# direct methods
.method private constructor <init>(ILjava/lang/Throwable;I)V
    .locals 11

    .prologue
    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x0

    const/4 v6, -0x1

    const/4 v7, 0x0

    const/4 v8, 0x4

    move-object v0, p0

    move v1, p1

    move-object v2, p2

    move v4, p3

    .line 1
    invoke-direct/range {v0 .. v10}, Landroidx/media3/exoplayer/ExoPlaybackException;-><init>(ILjava/lang/Throwable;Ljava/lang/String;ILjava/lang/String;ILandroidx/media3/common/m0;ILandroidx/media3/exoplayer/source/s0$b;Z)V

    return-void
.end method

.method private constructor <init>(ILjava/lang/Throwable;Ljava/lang/String;ILjava/lang/String;ILandroidx/media3/common/m0;ILandroidx/media3/exoplayer/source/s0$b;Z)V
    .locals 13
    .param p2    # Ljava/lang/Throwable;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p7    # Landroidx/media3/common/m0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p9    # Landroidx/media3/exoplayer/source/s0$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    move v0, p1

    move-object/from16 v1, p3

    move-object/from16 v2, p5

    move/from16 v3, p6

    move-object/from16 v4, p7

    move/from16 v5, p8

    .line 2
    invoke-static/range {v0 .. v5}, Landroidx/media3/exoplayer/ExoPlaybackException;->r(ILjava/lang/String;Ljava/lang/String;ILandroidx/media3/common/m0;I)Ljava/lang/String;

    move-result-object v1

    .line 3
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v10

    move-object v0, p0

    move v4, p1

    move-object v2, p2

    move/from16 v3, p4

    move-object/from16 v5, p5

    move/from16 v6, p6

    move-object/from16 v7, p7

    move/from16 v8, p8

    move-object/from16 v9, p9

    move/from16 v12, p10

    .line 4
    invoke-direct/range {v0 .. v12}, Landroidx/media3/exoplayer/ExoPlaybackException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;IILjava/lang/String;ILandroidx/media3/common/m0;ILandroidx/media3/exoplayer/source/s0$b;JZ)V

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;Ljava/lang/Throwable;IILjava/lang/String;ILandroidx/media3/common/m0;ILandroidx/media3/exoplayer/source/s0$b;JZ)V
    .locals 8
    .param p2    # Ljava/lang/Throwable;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p7    # Landroidx/media3/common/m0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p9    # Landroidx/media3/exoplayer/source/s0$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    move/from16 v0, p12

    .line 5
    sget-object v5, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move v4, p3

    move-wide/from16 v6, p10

    invoke-direct/range {v1 .. v7}, Landroidx/media3/common/PlaybackException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILandroid/os/Bundle;J)V

    const/4 p1, 0x0

    const/4 p3, 0x1

    if-eqz v0, :cond_1

    if-ne p4, p3, :cond_0

    goto :goto_0

    :cond_0
    move v2, p1

    goto :goto_1

    :cond_1
    :goto_0
    move v2, p3

    .line 6
    :goto_1
    invoke-static {v2}, Lcom/google/common/base/j0;->d(Z)V

    if-nez p2, :cond_2

    const/4 p2, 0x3

    if-ne p4, p2, :cond_3

    :cond_2
    move p1, p3

    .line 7
    :cond_3
    invoke-static {p1}, Lcom/google/common/base/j0;->d(Z)V

    .line 8
    iput p4, p0, Landroidx/media3/exoplayer/ExoPlaybackException;->P2:I

    .line 9
    iput-object p5, p0, Landroidx/media3/exoplayer/ExoPlaybackException;->Q2:Ljava/lang/String;

    .line 10
    iput p6, p0, Landroidx/media3/exoplayer/ExoPlaybackException;->R2:I

    .line 11
    iput-object p7, p0, Landroidx/media3/exoplayer/ExoPlaybackException;->S2:Landroidx/media3/common/m0;

    move/from16 p1, p8

    .line 12
    iput p1, p0, Landroidx/media3/exoplayer/ExoPlaybackException;->T2:I

    move-object/from16 p1, p9

    .line 13
    iput-object p1, p0, Landroidx/media3/exoplayer/ExoPlaybackException;->U2:Landroidx/media3/exoplayer/source/s0$b;

    .line 14
    iput-boolean v0, p0, Landroidx/media3/exoplayer/ExoPlaybackException;->V2:Z

    return-void
.end method

.method public static l(Ljava/lang/String;)Landroidx/media3/exoplayer/ExoPlaybackException;
    .locals 11
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 3
    const/4 v9, 0x0

    .line 4
    const/4 v10, 0x0

    .line 5
    const/4 v1, 0x3

    .line 6
    const/4 v2, 0x0

    .line 7
    const/16 v4, 0x3e9

    .line 9
    const/4 v5, 0x0

    .line 10
    const/4 v6, -0x1

    .line 11
    const/4 v7, 0x0

    .line 12
    const/4 v8, 0x4

    .line 13
    move-object v3, p0

    .line 14
    invoke-direct/range {v0 .. v10}, Landroidx/media3/exoplayer/ExoPlaybackException;-><init>(ILjava/lang/Throwable;Ljava/lang/String;ILjava/lang/String;ILandroidx/media3/common/m0;ILandroidx/media3/exoplayer/source/s0$b;Z)V

    .line 17
    return-object v0
.end method

.method public static m(Ljava/lang/Throwable;Ljava/lang/String;ILandroidx/media3/common/m0;ILandroidx/media3/exoplayer/source/s0$b;ZI)Landroidx/media3/exoplayer/ExoPlaybackException;
    .locals 11
    .param p3    # Landroidx/media3/common/m0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p5    # Landroidx/media3/exoplayer/source/s0$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 3
    if-nez p3, :cond_0

    .line 5
    const/4 p4, 0x4

    .line 6
    :cond_0
    move v8, p4

    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v3, 0x0

    .line 9
    move-object v2, p0

    .line 10
    move-object v5, p1

    .line 11
    move v6, p2

    .line 12
    move-object v7, p3

    .line 13
    move-object/from16 v9, p5

    .line 15
    move/from16 v10, p6

    .line 17
    move/from16 v4, p7

    .line 19
    invoke-direct/range {v0 .. v10}, Landroidx/media3/exoplayer/ExoPlaybackException;-><init>(ILjava/lang/Throwable;Ljava/lang/String;ILjava/lang/String;ILandroidx/media3/common/m0;ILandroidx/media3/exoplayer/source/s0$b;Z)V

    .line 22
    return-object v0
.end method

.method public static n(Ljava/lang/Throwable;Ljava/lang/String;ILandroidx/media3/common/m0;IZI)Landroidx/media3/exoplayer/ExoPlaybackException;
    .locals 8
    .param p3    # Landroidx/media3/common/m0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    const/4 v5, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-object v1, p1

    .line 4
    move v2, p2

    .line 5
    move-object v3, p3

    .line 6
    move v4, p4

    .line 7
    move v6, p5

    .line 8
    move v7, p6

    .line 9
    invoke-static/range {v0 .. v7}, Landroidx/media3/exoplayer/ExoPlaybackException;->m(Ljava/lang/Throwable;Ljava/lang/String;ILandroidx/media3/common/m0;ILandroidx/media3/exoplayer/source/s0$b;ZI)Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static o(Ljava/io/IOException;I)Landroidx/media3/exoplayer/ExoPlaybackException;
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1, p0, p1}, Landroidx/media3/exoplayer/ExoPlaybackException;-><init>(ILjava/lang/Throwable;I)V

    .line 7
    return-object v0
.end method

.method public static p(Ljava/lang/RuntimeException;)Landroidx/media3/exoplayer/ExoPlaybackException;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x3e8

    .line 3
    invoke-static {p0, v0}, Landroidx/media3/exoplayer/ExoPlaybackException;->q(Ljava/lang/RuntimeException;I)Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static q(Ljava/lang/RuntimeException;I)Landroidx/media3/exoplayer/ExoPlaybackException;
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1, p0, p1}, Landroidx/media3/exoplayer/ExoPlaybackException;-><init>(ILjava/lang/Throwable;I)V

    .line 7
    return-object v0
.end method

.method private static r(ILjava/lang/String;Ljava/lang/String;ILandroidx/media3/common/m0;I)Ljava/lang/String;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p4    # Landroidx/media3/common/m0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p0, :cond_2

    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p0, v0, :cond_1

    .line 6
    const/4 p2, 0x3

    .line 7
    if-eq p0, p2, :cond_0

    .line 9
    const-string p0, "Unexpected runtime error"

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const-string p0, "Remote error"

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    new-instance p0, Ljava/lang/StringBuilder;

    .line 17
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    const-string p2, " error, index="

    .line 25
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    invoke-virtual {p0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 31
    const-string p2, ", format="

    .line 33
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    invoke-virtual {p0, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 39
    const-string p2, ", format_supported="

    .line 41
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    invoke-static {p5}, Landroidx/media3/common/util/r1;->A0(I)Ljava/lang/String;

    .line 47
    move-result-object p2

    .line 48
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    move-result-object p0

    .line 55
    goto :goto_0

    .line 56
    :cond_2
    const-string p0, "Source error"

    .line 58
    :goto_0
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 61
    move-result p2

    .line 62
    if-nez p2, :cond_3

    .line 64
    const-string p2, ": "

    .line 66
    invoke-static {p0, p2, p1}, Landroidx/camera/core/impl/utils/i;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 69
    move-result-object p0

    .line 70
    :cond_3
    return-object p0
.end method


# virtual methods
.method public d(Landroidx/media3/common/PlaybackException;)Z
    .locals 3
    .param p1    # Landroidx/media3/common/PlaybackException;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/PlaybackException;->d(Landroidx/media3/common/PlaybackException;)Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    invoke-static {p1}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    check-cast p1, Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 14
    iget v0, p0, Landroidx/media3/exoplayer/ExoPlaybackException;->P2:I

    .line 16
    iget v2, p1, Landroidx/media3/exoplayer/ExoPlaybackException;->P2:I

    .line 18
    if-ne v0, v2, :cond_1

    .line 20
    iget-object v0, p0, Landroidx/media3/exoplayer/ExoPlaybackException;->Q2:Ljava/lang/String;

    .line 22
    iget-object v2, p1, Landroidx/media3/exoplayer/ExoPlaybackException;->Q2:Ljava/lang/String;

    .line 24
    invoke-static {v0, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 30
    iget v0, p0, Landroidx/media3/exoplayer/ExoPlaybackException;->R2:I

    .line 32
    iget v2, p1, Landroidx/media3/exoplayer/ExoPlaybackException;->R2:I

    .line 34
    if-ne v0, v2, :cond_1

    .line 36
    iget-object v0, p0, Landroidx/media3/exoplayer/ExoPlaybackException;->S2:Landroidx/media3/common/m0;

    .line 38
    iget-object v2, p1, Landroidx/media3/exoplayer/ExoPlaybackException;->S2:Landroidx/media3/common/m0;

    .line 40
    invoke-static {v0, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_1

    .line 46
    iget v0, p0, Landroidx/media3/exoplayer/ExoPlaybackException;->T2:I

    .line 48
    iget v2, p1, Landroidx/media3/exoplayer/ExoPlaybackException;->T2:I

    .line 50
    if-ne v0, v2, :cond_1

    .line 52
    iget-object v0, p0, Landroidx/media3/exoplayer/ExoPlaybackException;->U2:Landroidx/media3/exoplayer/source/s0$b;

    .line 54
    iget-object v2, p1, Landroidx/media3/exoplayer/ExoPlaybackException;->U2:Landroidx/media3/exoplayer/source/s0$b;

    .line 56
    invoke-static {v0, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_1

    .line 62
    iget-boolean v0, p0, Landroidx/media3/exoplayer/ExoPlaybackException;->V2:Z

    .line 64
    iget-boolean p1, p1, Landroidx/media3/exoplayer/ExoPlaybackException;->V2:Z

    .line 66
    if-ne v0, p1, :cond_1

    .line 68
    const/4 p1, 0x1

    .line 69
    return p1

    .line 70
    :cond_1
    return v1
.end method

.method k(Landroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/ExoPlaybackException;
    .locals 13
    .param p1    # Landroidx/media3/exoplayer/source/s0$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/j;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 3
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 6
    move-result-object v1

    .line 7
    invoke-static {v1}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 13
    move-result-object v2

    .line 14
    iget v3, p0, Landroidx/media3/common/PlaybackException;->a:I

    .line 16
    iget v4, p0, Landroidx/media3/exoplayer/ExoPlaybackException;->P2:I

    .line 18
    iget-object v5, p0, Landroidx/media3/exoplayer/ExoPlaybackException;->Q2:Ljava/lang/String;

    .line 20
    iget v6, p0, Landroidx/media3/exoplayer/ExoPlaybackException;->R2:I

    .line 22
    iget-object v7, p0, Landroidx/media3/exoplayer/ExoPlaybackException;->S2:Landroidx/media3/common/m0;

    .line 24
    iget v8, p0, Landroidx/media3/exoplayer/ExoPlaybackException;->T2:I

    .line 26
    iget-wide v10, p0, Landroidx/media3/common/PlaybackException;->b:J

    .line 28
    iget-boolean v12, p0, Landroidx/media3/exoplayer/ExoPlaybackException;->V2:Z

    .line 30
    move-object v9, p1

    .line 31
    invoke-direct/range {v0 .. v12}, Landroidx/media3/exoplayer/ExoPlaybackException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;IILjava/lang/String;ILandroidx/media3/common/m0;ILandroidx/media3/exoplayer/source/s0$b;JZ)V

    .line 34
    return-object v0
.end method

.method public s()Ljava/lang/Exception;
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/ExoPlaybackException;->P2:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v1, 0x0

    .line 8
    :goto_0
    invoke-static {v1}, Lcom/google/common/base/j0;->g0(Z)V

    .line 11
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    check-cast v0, Ljava/lang/Exception;

    .line 20
    return-object v0
.end method

.method public t()Ljava/io/IOException;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/ExoPlaybackException;->P2:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 11
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    check-cast v0, Ljava/io/IOException;

    .line 20
    return-object v0
.end method

.method public u()Ljava/lang/RuntimeException;
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/ExoPlaybackException;->P2:I

    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 12
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    check-cast v0, Ljava/lang/RuntimeException;

    .line 21
    return-object v0
.end method
