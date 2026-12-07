.class final Landroidx/media3/exoplayer/c5;
.super Ljava/lang/Object;
.source "PlaybackInfo.java"


# static fields
.field private static final u:Landroidx/media3/exoplayer/source/s0$b;


# instance fields
.field public final a:Landroidx/media3/common/o4;

.field public final b:Landroidx/media3/exoplayer/source/s0$b;

.field public final c:J

.field public final d:J

.field public final e:I

.field public final f:Landroidx/media3/exoplayer/ExoPlaybackException;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field public final g:Z

.field public final h:Landroidx/media3/exoplayer/source/f2;

.field public final i:Landroidx/media3/exoplayer/trackselection/f0;

.field public final j:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/common/g1;",
            ">;"
        }
    .end annotation
.end field

.field public final k:Landroidx/media3/exoplayer/source/s0$b;

.field public final l:Z

.field public final m:I

.field public final n:I

.field public final o:Landroidx/media3/common/l1;

.field public final p:Z

.field public volatile q:J

.field public volatile r:J

.field public volatile s:J

.field public volatile t:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/s0$b;

    .line 3
    new-instance v1, Ljava/lang/Object;

    .line 5
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 8
    invoke-direct {v0, v1}, Landroidx/media3/exoplayer/source/s0$b;-><init>(Ljava/lang/Object;)V

    .line 11
    sput-object v0, Landroidx/media3/exoplayer/c5;->u:Landroidx/media3/exoplayer/source/s0$b;

    .line 13
    return-void
.end method

.method public constructor <init>(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;JJILandroidx/media3/exoplayer/ExoPlaybackException;ZLandroidx/media3/exoplayer/source/f2;Landroidx/media3/exoplayer/trackselection/f0;Ljava/util/List;Landroidx/media3/exoplayer/source/s0$b;ZIILandroidx/media3/common/l1;JJJJZ)V
    .locals 0
    .param p8    # Landroidx/media3/exoplayer/ExoPlaybackException;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/o4;",
            "Landroidx/media3/exoplayer/source/s0$b;",
            "JJI",
            "Landroidx/media3/exoplayer/ExoPlaybackException;",
            "Z",
            "Landroidx/media3/exoplayer/source/f2;",
            "Landroidx/media3/exoplayer/trackselection/f0;",
            "Ljava/util/List<",
            "Landroidx/media3/common/g1;",
            ">;",
            "Landroidx/media3/exoplayer/source/s0$b;",
            "ZII",
            "Landroidx/media3/common/l1;",
            "JJJJZ)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/c5;->a:Landroidx/media3/common/o4;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/c5;->b:Landroidx/media3/exoplayer/source/s0$b;

    .line 8
    iput-wide p3, p0, Landroidx/media3/exoplayer/c5;->c:J

    .line 10
    iput-wide p5, p0, Landroidx/media3/exoplayer/c5;->d:J

    .line 12
    iput p7, p0, Landroidx/media3/exoplayer/c5;->e:I

    .line 14
    iput-object p8, p0, Landroidx/media3/exoplayer/c5;->f:Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 16
    iput-boolean p9, p0, Landroidx/media3/exoplayer/c5;->g:Z

    .line 18
    iput-object p10, p0, Landroidx/media3/exoplayer/c5;->h:Landroidx/media3/exoplayer/source/f2;

    .line 20
    iput-object p11, p0, Landroidx/media3/exoplayer/c5;->i:Landroidx/media3/exoplayer/trackselection/f0;

    .line 22
    iput-object p12, p0, Landroidx/media3/exoplayer/c5;->j:Ljava/util/List;

    .line 24
    iput-object p13, p0, Landroidx/media3/exoplayer/c5;->k:Landroidx/media3/exoplayer/source/s0$b;

    .line 26
    iput-boolean p14, p0, Landroidx/media3/exoplayer/c5;->l:Z

    .line 28
    iput p15, p0, Landroidx/media3/exoplayer/c5;->m:I

    .line 30
    move/from16 p1, p16

    .line 32
    iput p1, p0, Landroidx/media3/exoplayer/c5;->n:I

    .line 34
    move-object/from16 p1, p17

    .line 36
    iput-object p1, p0, Landroidx/media3/exoplayer/c5;->o:Landroidx/media3/common/l1;

    .line 38
    move-wide/from16 p1, p18

    .line 40
    iput-wide p1, p0, Landroidx/media3/exoplayer/c5;->q:J

    .line 42
    move-wide/from16 p1, p20

    .line 44
    iput-wide p1, p0, Landroidx/media3/exoplayer/c5;->r:J

    .line 46
    move-wide/from16 p1, p22

    .line 48
    iput-wide p1, p0, Landroidx/media3/exoplayer/c5;->s:J

    .line 50
    move-wide/from16 p1, p24

    .line 52
    iput-wide p1, p0, Landroidx/media3/exoplayer/c5;->t:J

    .line 54
    move/from16 p1, p26

    .line 56
    iput-boolean p1, p0, Landroidx/media3/exoplayer/c5;->p:Z

    .line 58
    return-void
.end method

.method public static k(Landroidx/media3/exoplayer/trackselection/f0;)Landroidx/media3/exoplayer/c5;
    .locals 27

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/c5;

    .line 3
    sget-object v1, Landroidx/media3/common/o4;->a:Landroidx/media3/common/o4;

    .line 5
    sget-object v2, Landroidx/media3/exoplayer/c5;->u:Landroidx/media3/exoplayer/source/s0$b;

    .line 7
    sget-object v10, Landroidx/media3/exoplayer/source/f2;->e:Landroidx/media3/exoplayer/source/f2;

    .line 9
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    .line 12
    move-result-object v12

    .line 13
    sget-object v17, Landroidx/media3/common/l1;->d:Landroidx/media3/common/l1;

    .line 15
    const-wide/16 v24, 0x0

    .line 17
    const/16 v26, 0x0

    .line 19
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 24
    const-wide/16 v5, 0x0

    .line 26
    const/4 v7, 0x1

    .line 27
    const/4 v8, 0x0

    .line 28
    const/4 v9, 0x0

    .line 29
    const/4 v14, 0x0

    .line 30
    const/4 v15, 0x1

    .line 31
    const/16 v16, 0x0

    .line 33
    const-wide/16 v18, 0x0

    .line 35
    const-wide/16 v20, 0x0

    .line 37
    const-wide/16 v22, 0x0

    .line 39
    move-object v13, v2

    .line 40
    move-object/from16 v11, p0

    .line 42
    invoke-direct/range {v0 .. v26}, Landroidx/media3/exoplayer/c5;-><init>(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;JJILandroidx/media3/exoplayer/ExoPlaybackException;ZLandroidx/media3/exoplayer/source/f2;Landroidx/media3/exoplayer/trackselection/f0;Ljava/util/List;Landroidx/media3/exoplayer/source/s0$b;ZIILandroidx/media3/common/l1;JJJJZ)V

    .line 45
    return-object v0
.end method

.method public static l()Landroidx/media3/exoplayer/source/s0$b;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/exoplayer/c5;->u:Landroidx/media3/exoplayer/source/s0$b;

    .line 3
    return-object v0
.end method


# virtual methods
.method public a()Landroidx/media3/exoplayer/c5;
    .locals 31
    .annotation build Landroidx/annotation/j;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/c5;

    .line 5
    iget-object v2, v0, Landroidx/media3/exoplayer/c5;->a:Landroidx/media3/common/o4;

    .line 7
    iget-object v3, v0, Landroidx/media3/exoplayer/c5;->b:Landroidx/media3/exoplayer/source/s0$b;

    .line 9
    iget-wide v4, v0, Landroidx/media3/exoplayer/c5;->c:J

    .line 11
    iget-wide v6, v0, Landroidx/media3/exoplayer/c5;->d:J

    .line 13
    iget v8, v0, Landroidx/media3/exoplayer/c5;->e:I

    .line 15
    iget-object v9, v0, Landroidx/media3/exoplayer/c5;->f:Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 17
    iget-boolean v10, v0, Landroidx/media3/exoplayer/c5;->g:Z

    .line 19
    iget-object v11, v0, Landroidx/media3/exoplayer/c5;->h:Landroidx/media3/exoplayer/source/f2;

    .line 21
    iget-object v12, v0, Landroidx/media3/exoplayer/c5;->i:Landroidx/media3/exoplayer/trackselection/f0;

    .line 23
    iget-object v13, v0, Landroidx/media3/exoplayer/c5;->j:Ljava/util/List;

    .line 25
    iget-object v14, v0, Landroidx/media3/exoplayer/c5;->k:Landroidx/media3/exoplayer/source/s0$b;

    .line 27
    iget-boolean v15, v0, Landroidx/media3/exoplayer/c5;->l:Z

    .line 29
    move-object/from16 v16, v1

    .line 31
    iget v1, v0, Landroidx/media3/exoplayer/c5;->m:I

    .line 33
    move/from16 v17, v1

    .line 35
    iget v1, v0, Landroidx/media3/exoplayer/c5;->n:I

    .line 37
    move/from16 v18, v1

    .line 39
    iget-object v1, v0, Landroidx/media3/exoplayer/c5;->o:Landroidx/media3/common/l1;

    .line 41
    move-object/from16 v20, v1

    .line 43
    move-object/from16 v19, v2

    .line 45
    iget-wide v1, v0, Landroidx/media3/exoplayer/c5;->q:J

    .line 47
    move-wide/from16 v21, v1

    .line 49
    iget-wide v1, v0, Landroidx/media3/exoplayer/c5;->r:J

    .line 51
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c5;->m()J

    .line 54
    move-result-wide v23

    .line 55
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 58
    move-result-wide v25

    .line 59
    move-wide/from16 v27, v1

    .line 61
    iget-boolean v1, v0, Landroidx/media3/exoplayer/c5;->p:Z

    .line 63
    move-object/from16 v2, v19

    .line 65
    move-wide/from16 v29, v27

    .line 67
    move/from16 v27, v1

    .line 69
    move-object/from16 v1, v16

    .line 71
    move/from16 v16, v17

    .line 73
    move/from16 v17, v18

    .line 75
    move-object/from16 v18, v20

    .line 77
    move-wide/from16 v19, v21

    .line 79
    move-wide/from16 v21, v29

    .line 81
    invoke-direct/range {v1 .. v27}, Landroidx/media3/exoplayer/c5;-><init>(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;JJILandroidx/media3/exoplayer/ExoPlaybackException;ZLandroidx/media3/exoplayer/source/f2;Landroidx/media3/exoplayer/trackselection/f0;Ljava/util/List;Landroidx/media3/exoplayer/source/s0$b;ZIILandroidx/media3/common/l1;JJJJZ)V

    .line 84
    move-object/from16 v16, v1

    .line 86
    return-object v16
.end method

.method public b(Z)Landroidx/media3/exoplayer/c5;
    .locals 28
    .annotation build Landroidx/annotation/j;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/c5;

    .line 5
    iget-object v2, v0, Landroidx/media3/exoplayer/c5;->a:Landroidx/media3/common/o4;

    .line 7
    iget-object v3, v0, Landroidx/media3/exoplayer/c5;->b:Landroidx/media3/exoplayer/source/s0$b;

    .line 9
    iget-wide v4, v0, Landroidx/media3/exoplayer/c5;->c:J

    .line 11
    iget-wide v6, v0, Landroidx/media3/exoplayer/c5;->d:J

    .line 13
    iget v8, v0, Landroidx/media3/exoplayer/c5;->e:I

    .line 15
    iget-object v9, v0, Landroidx/media3/exoplayer/c5;->f:Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 17
    iget-object v11, v0, Landroidx/media3/exoplayer/c5;->h:Landroidx/media3/exoplayer/source/f2;

    .line 19
    iget-object v12, v0, Landroidx/media3/exoplayer/c5;->i:Landroidx/media3/exoplayer/trackselection/f0;

    .line 21
    iget-object v13, v0, Landroidx/media3/exoplayer/c5;->j:Ljava/util/List;

    .line 23
    iget-object v14, v0, Landroidx/media3/exoplayer/c5;->k:Landroidx/media3/exoplayer/source/s0$b;

    .line 25
    iget-boolean v15, v0, Landroidx/media3/exoplayer/c5;->l:Z

    .line 27
    iget v10, v0, Landroidx/media3/exoplayer/c5;->m:I

    .line 29
    move-object/from16 v16, v1

    .line 31
    iget v1, v0, Landroidx/media3/exoplayer/c5;->n:I

    .line 33
    move/from16 v17, v1

    .line 35
    iget-object v1, v0, Landroidx/media3/exoplayer/c5;->o:Landroidx/media3/common/l1;

    .line 37
    move-object/from16 v19, v1

    .line 39
    move-object/from16 v18, v2

    .line 41
    iget-wide v1, v0, Landroidx/media3/exoplayer/c5;->q:J

    .line 43
    move-wide/from16 v20, v1

    .line 45
    iget-wide v1, v0, Landroidx/media3/exoplayer/c5;->r:J

    .line 47
    move-wide/from16 v22, v1

    .line 49
    iget-wide v1, v0, Landroidx/media3/exoplayer/c5;->s:J

    .line 51
    move-wide/from16 v24, v1

    .line 53
    iget-wide v1, v0, Landroidx/media3/exoplayer/c5;->t:J

    .line 55
    move-wide/from16 v26, v1

    .line 57
    iget-boolean v1, v0, Landroidx/media3/exoplayer/c5;->p:Z

    .line 59
    move-object/from16 v2, v18

    .line 61
    move-object/from16 v18, v19

    .line 63
    move-wide/from16 v19, v20

    .line 65
    move-wide/from16 v21, v22

    .line 67
    move-wide/from16 v23, v24

    .line 69
    move-wide/from16 v25, v26

    .line 71
    move/from16 v27, v1

    .line 73
    move-object/from16 v1, v16

    .line 75
    move/from16 v16, v10

    .line 77
    move/from16 v10, p1

    .line 79
    invoke-direct/range {v1 .. v27}, Landroidx/media3/exoplayer/c5;-><init>(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;JJILandroidx/media3/exoplayer/ExoPlaybackException;ZLandroidx/media3/exoplayer/source/f2;Landroidx/media3/exoplayer/trackselection/f0;Ljava/util/List;Landroidx/media3/exoplayer/source/s0$b;ZIILandroidx/media3/common/l1;JJJJZ)V

    .line 82
    move-object/from16 v16, v1

    .line 84
    return-object v16
.end method

.method public c(Landroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/c5;
    .locals 28
    .annotation build Landroidx/annotation/j;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/c5;

    .line 5
    iget-object v2, v0, Landroidx/media3/exoplayer/c5;->a:Landroidx/media3/common/o4;

    .line 7
    iget-object v3, v0, Landroidx/media3/exoplayer/c5;->b:Landroidx/media3/exoplayer/source/s0$b;

    .line 9
    iget-wide v4, v0, Landroidx/media3/exoplayer/c5;->c:J

    .line 11
    iget-wide v6, v0, Landroidx/media3/exoplayer/c5;->d:J

    .line 13
    iget v8, v0, Landroidx/media3/exoplayer/c5;->e:I

    .line 15
    iget-object v9, v0, Landroidx/media3/exoplayer/c5;->f:Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 17
    iget-boolean v10, v0, Landroidx/media3/exoplayer/c5;->g:Z

    .line 19
    iget-object v11, v0, Landroidx/media3/exoplayer/c5;->h:Landroidx/media3/exoplayer/source/f2;

    .line 21
    iget-object v12, v0, Landroidx/media3/exoplayer/c5;->i:Landroidx/media3/exoplayer/trackselection/f0;

    .line 23
    iget-object v13, v0, Landroidx/media3/exoplayer/c5;->j:Ljava/util/List;

    .line 25
    iget-boolean v15, v0, Landroidx/media3/exoplayer/c5;->l:Z

    .line 27
    iget v14, v0, Landroidx/media3/exoplayer/c5;->m:I

    .line 29
    move-object/from16 v16, v1

    .line 31
    iget v1, v0, Landroidx/media3/exoplayer/c5;->n:I

    .line 33
    move/from16 v17, v1

    .line 35
    iget-object v1, v0, Landroidx/media3/exoplayer/c5;->o:Landroidx/media3/common/l1;

    .line 37
    move-object/from16 v19, v1

    .line 39
    move-object/from16 v18, v2

    .line 41
    iget-wide v1, v0, Landroidx/media3/exoplayer/c5;->q:J

    .line 43
    move-wide/from16 v20, v1

    .line 45
    iget-wide v1, v0, Landroidx/media3/exoplayer/c5;->r:J

    .line 47
    move-wide/from16 v22, v1

    .line 49
    iget-wide v1, v0, Landroidx/media3/exoplayer/c5;->s:J

    .line 51
    move-wide/from16 v24, v1

    .line 53
    iget-wide v1, v0, Landroidx/media3/exoplayer/c5;->t:J

    .line 55
    move-wide/from16 v26, v1

    .line 57
    iget-boolean v1, v0, Landroidx/media3/exoplayer/c5;->p:Z

    .line 59
    move-object/from16 v2, v18

    .line 61
    move-object/from16 v18, v19

    .line 63
    move-wide/from16 v19, v20

    .line 65
    move-wide/from16 v21, v22

    .line 67
    move-wide/from16 v23, v24

    .line 69
    move-wide/from16 v25, v26

    .line 71
    move/from16 v27, v1

    .line 73
    move-object/from16 v1, v16

    .line 75
    move/from16 v16, v14

    .line 77
    move-object/from16 v14, p1

    .line 79
    invoke-direct/range {v1 .. v27}, Landroidx/media3/exoplayer/c5;-><init>(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;JJILandroidx/media3/exoplayer/ExoPlaybackException;ZLandroidx/media3/exoplayer/source/f2;Landroidx/media3/exoplayer/trackselection/f0;Ljava/util/List;Landroidx/media3/exoplayer/source/s0$b;ZIILandroidx/media3/common/l1;JJJJZ)V

    .line 82
    move-object/from16 v16, v1

    .line 84
    return-object v16
.end method

.method public d(Landroidx/media3/exoplayer/source/s0$b;JJJJLandroidx/media3/exoplayer/source/f2;Landroidx/media3/exoplayer/trackselection/f0;Ljava/util/List;)Landroidx/media3/exoplayer/c5;
    .locals 28
    .annotation build Landroidx/annotation/j;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/source/s0$b;",
            "JJJJ",
            "Landroidx/media3/exoplayer/source/f2;",
            "Landroidx/media3/exoplayer/trackselection/f0;",
            "Ljava/util/List<",
            "Landroidx/media3/common/g1;",
            ">;)",
            "Landroidx/media3/exoplayer/c5;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/c5;

    .line 5
    iget-object v2, v0, Landroidx/media3/exoplayer/c5;->a:Landroidx/media3/common/o4;

    .line 7
    iget v8, v0, Landroidx/media3/exoplayer/c5;->e:I

    .line 9
    iget-object v9, v0, Landroidx/media3/exoplayer/c5;->f:Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 11
    iget-boolean v10, v0, Landroidx/media3/exoplayer/c5;->g:Z

    .line 13
    iget-object v14, v0, Landroidx/media3/exoplayer/c5;->k:Landroidx/media3/exoplayer/source/s0$b;

    .line 15
    iget-boolean v15, v0, Landroidx/media3/exoplayer/c5;->l:Z

    .line 17
    iget v3, v0, Landroidx/media3/exoplayer/c5;->m:I

    .line 19
    iget v4, v0, Landroidx/media3/exoplayer/c5;->n:I

    .line 21
    iget-object v5, v0, Landroidx/media3/exoplayer/c5;->o:Landroidx/media3/common/l1;

    .line 23
    iget-wide v6, v0, Landroidx/media3/exoplayer/c5;->q:J

    .line 25
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 28
    move-result-wide v25

    .line 29
    iget-boolean v11, v0, Landroidx/media3/exoplayer/c5;->p:Z

    .line 31
    move-wide/from16 v23, p2

    .line 33
    move-wide/from16 v21, p8

    .line 35
    move-object/from16 v12, p11

    .line 37
    move-object/from16 v13, p12

    .line 39
    move/from16 v16, v3

    .line 41
    move/from16 v17, v4

    .line 43
    move-object/from16 v18, v5

    .line 45
    move-wide/from16 v19, v6

    .line 47
    move/from16 v27, v11

    .line 49
    move-object/from16 v3, p1

    .line 51
    move-wide/from16 v4, p4

    .line 53
    move-wide/from16 v6, p6

    .line 55
    move-object/from16 v11, p10

    .line 57
    invoke-direct/range {v1 .. v27}, Landroidx/media3/exoplayer/c5;-><init>(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;JJILandroidx/media3/exoplayer/ExoPlaybackException;ZLandroidx/media3/exoplayer/source/f2;Landroidx/media3/exoplayer/trackselection/f0;Ljava/util/List;Landroidx/media3/exoplayer/source/s0$b;ZIILandroidx/media3/common/l1;JJJJZ)V

    .line 60
    return-object v1
.end method

.method public e(ZII)Landroidx/media3/exoplayer/c5;
    .locals 28
    .annotation build Landroidx/annotation/j;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/c5;

    .line 5
    iget-object v2, v0, Landroidx/media3/exoplayer/c5;->a:Landroidx/media3/common/o4;

    .line 7
    iget-object v3, v0, Landroidx/media3/exoplayer/c5;->b:Landroidx/media3/exoplayer/source/s0$b;

    .line 9
    iget-wide v4, v0, Landroidx/media3/exoplayer/c5;->c:J

    .line 11
    iget-wide v6, v0, Landroidx/media3/exoplayer/c5;->d:J

    .line 13
    iget v8, v0, Landroidx/media3/exoplayer/c5;->e:I

    .line 15
    iget-object v9, v0, Landroidx/media3/exoplayer/c5;->f:Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 17
    iget-boolean v10, v0, Landroidx/media3/exoplayer/c5;->g:Z

    .line 19
    iget-object v11, v0, Landroidx/media3/exoplayer/c5;->h:Landroidx/media3/exoplayer/source/f2;

    .line 21
    iget-object v12, v0, Landroidx/media3/exoplayer/c5;->i:Landroidx/media3/exoplayer/trackselection/f0;

    .line 23
    iget-object v13, v0, Landroidx/media3/exoplayer/c5;->j:Ljava/util/List;

    .line 25
    iget-object v14, v0, Landroidx/media3/exoplayer/c5;->k:Landroidx/media3/exoplayer/source/s0$b;

    .line 27
    iget-object v15, v0, Landroidx/media3/exoplayer/c5;->o:Landroidx/media3/common/l1;

    .line 29
    move-object/from16 v16, v1

    .line 31
    move-object/from16 v17, v2

    .line 33
    iget-wide v1, v0, Landroidx/media3/exoplayer/c5;->q:J

    .line 35
    move-wide/from16 v19, v1

    .line 37
    iget-wide v1, v0, Landroidx/media3/exoplayer/c5;->r:J

    .line 39
    move-wide/from16 v21, v1

    .line 41
    iget-wide v1, v0, Landroidx/media3/exoplayer/c5;->s:J

    .line 43
    move-wide/from16 v23, v1

    .line 45
    iget-wide v1, v0, Landroidx/media3/exoplayer/c5;->t:J

    .line 47
    move-wide/from16 v25, v1

    .line 49
    iget-boolean v1, v0, Landroidx/media3/exoplayer/c5;->p:Z

    .line 51
    move/from16 v27, v1

    .line 53
    move-object/from16 v18, v15

    .line 55
    move-object/from16 v1, v16

    .line 57
    move-object/from16 v2, v17

    .line 59
    move/from16 v15, p1

    .line 61
    move/from16 v16, p2

    .line 63
    move/from16 v17, p3

    .line 65
    invoke-direct/range {v1 .. v27}, Landroidx/media3/exoplayer/c5;-><init>(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;JJILandroidx/media3/exoplayer/ExoPlaybackException;ZLandroidx/media3/exoplayer/source/f2;Landroidx/media3/exoplayer/trackselection/f0;Ljava/util/List;Landroidx/media3/exoplayer/source/s0$b;ZIILandroidx/media3/common/l1;JJJJZ)V

    .line 68
    move-object/from16 v16, v1

    .line 70
    return-object v16
.end method

.method public f(Landroidx/media3/exoplayer/ExoPlaybackException;)Landroidx/media3/exoplayer/c5;
    .locals 28
    .param p1    # Landroidx/media3/exoplayer/ExoPlaybackException;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/j;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/c5;

    .line 5
    iget-object v2, v0, Landroidx/media3/exoplayer/c5;->a:Landroidx/media3/common/o4;

    .line 7
    iget-object v3, v0, Landroidx/media3/exoplayer/c5;->b:Landroidx/media3/exoplayer/source/s0$b;

    .line 9
    iget-wide v4, v0, Landroidx/media3/exoplayer/c5;->c:J

    .line 11
    iget-wide v6, v0, Landroidx/media3/exoplayer/c5;->d:J

    .line 13
    iget v8, v0, Landroidx/media3/exoplayer/c5;->e:I

    .line 15
    iget-boolean v10, v0, Landroidx/media3/exoplayer/c5;->g:Z

    .line 17
    iget-object v11, v0, Landroidx/media3/exoplayer/c5;->h:Landroidx/media3/exoplayer/source/f2;

    .line 19
    iget-object v12, v0, Landroidx/media3/exoplayer/c5;->i:Landroidx/media3/exoplayer/trackselection/f0;

    .line 21
    iget-object v13, v0, Landroidx/media3/exoplayer/c5;->j:Ljava/util/List;

    .line 23
    iget-object v14, v0, Landroidx/media3/exoplayer/c5;->k:Landroidx/media3/exoplayer/source/s0$b;

    .line 25
    iget-boolean v15, v0, Landroidx/media3/exoplayer/c5;->l:Z

    .line 27
    iget v9, v0, Landroidx/media3/exoplayer/c5;->m:I

    .line 29
    move-object/from16 v16, v1

    .line 31
    iget v1, v0, Landroidx/media3/exoplayer/c5;->n:I

    .line 33
    move/from16 v17, v1

    .line 35
    iget-object v1, v0, Landroidx/media3/exoplayer/c5;->o:Landroidx/media3/common/l1;

    .line 37
    move-object/from16 v19, v1

    .line 39
    move-object/from16 v18, v2

    .line 41
    iget-wide v1, v0, Landroidx/media3/exoplayer/c5;->q:J

    .line 43
    move-wide/from16 v20, v1

    .line 45
    iget-wide v1, v0, Landroidx/media3/exoplayer/c5;->r:J

    .line 47
    move-wide/from16 v22, v1

    .line 49
    iget-wide v1, v0, Landroidx/media3/exoplayer/c5;->s:J

    .line 51
    move-wide/from16 v24, v1

    .line 53
    iget-wide v1, v0, Landroidx/media3/exoplayer/c5;->t:J

    .line 55
    move-wide/from16 v26, v1

    .line 57
    iget-boolean v1, v0, Landroidx/media3/exoplayer/c5;->p:Z

    .line 59
    move-object/from16 v2, v18

    .line 61
    move-object/from16 v18, v19

    .line 63
    move-wide/from16 v19, v20

    .line 65
    move-wide/from16 v21, v22

    .line 67
    move-wide/from16 v23, v24

    .line 69
    move-wide/from16 v25, v26

    .line 71
    move/from16 v27, v1

    .line 73
    move-object/from16 v1, v16

    .line 75
    move/from16 v16, v9

    .line 77
    move-object/from16 v9, p1

    .line 79
    invoke-direct/range {v1 .. v27}, Landroidx/media3/exoplayer/c5;-><init>(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;JJILandroidx/media3/exoplayer/ExoPlaybackException;ZLandroidx/media3/exoplayer/source/f2;Landroidx/media3/exoplayer/trackselection/f0;Ljava/util/List;Landroidx/media3/exoplayer/source/s0$b;ZIILandroidx/media3/common/l1;JJJJZ)V

    .line 82
    move-object/from16 v16, v1

    .line 84
    return-object v16
.end method

.method public g(Landroidx/media3/common/l1;)Landroidx/media3/exoplayer/c5;
    .locals 30
    .annotation build Landroidx/annotation/j;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/c5;

    .line 5
    iget-object v2, v0, Landroidx/media3/exoplayer/c5;->a:Landroidx/media3/common/o4;

    .line 7
    iget-object v3, v0, Landroidx/media3/exoplayer/c5;->b:Landroidx/media3/exoplayer/source/s0$b;

    .line 9
    iget-wide v4, v0, Landroidx/media3/exoplayer/c5;->c:J

    .line 11
    iget-wide v6, v0, Landroidx/media3/exoplayer/c5;->d:J

    .line 13
    iget v8, v0, Landroidx/media3/exoplayer/c5;->e:I

    .line 15
    iget-object v9, v0, Landroidx/media3/exoplayer/c5;->f:Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 17
    iget-boolean v10, v0, Landroidx/media3/exoplayer/c5;->g:Z

    .line 19
    iget-object v11, v0, Landroidx/media3/exoplayer/c5;->h:Landroidx/media3/exoplayer/source/f2;

    .line 21
    iget-object v12, v0, Landroidx/media3/exoplayer/c5;->i:Landroidx/media3/exoplayer/trackselection/f0;

    .line 23
    iget-object v13, v0, Landroidx/media3/exoplayer/c5;->j:Ljava/util/List;

    .line 25
    iget-object v14, v0, Landroidx/media3/exoplayer/c5;->k:Landroidx/media3/exoplayer/source/s0$b;

    .line 27
    iget-boolean v15, v0, Landroidx/media3/exoplayer/c5;->l:Z

    .line 29
    move-object/from16 v16, v1

    .line 31
    iget v1, v0, Landroidx/media3/exoplayer/c5;->m:I

    .line 33
    move/from16 v17, v1

    .line 35
    iget v1, v0, Landroidx/media3/exoplayer/c5;->n:I

    .line 37
    move/from16 v19, v1

    .line 39
    move-object/from16 v18, v2

    .line 41
    iget-wide v1, v0, Landroidx/media3/exoplayer/c5;->q:J

    .line 43
    move-wide/from16 v20, v1

    .line 45
    iget-wide v1, v0, Landroidx/media3/exoplayer/c5;->r:J

    .line 47
    move-wide/from16 v22, v1

    .line 49
    iget-wide v1, v0, Landroidx/media3/exoplayer/c5;->s:J

    .line 51
    move-wide/from16 v24, v1

    .line 53
    iget-wide v1, v0, Landroidx/media3/exoplayer/c5;->t:J

    .line 55
    move-wide/from16 v26, v1

    .line 57
    iget-boolean v1, v0, Landroidx/media3/exoplayer/c5;->p:Z

    .line 59
    move-wide/from16 v28, v26

    .line 61
    move/from16 v27, v1

    .line 63
    move-object/from16 v1, v16

    .line 65
    move/from16 v16, v17

    .line 67
    move/from16 v17, v19

    .line 69
    move-wide/from16 v19, v20

    .line 71
    move-wide/from16 v21, v22

    .line 73
    move-wide/from16 v23, v24

    .line 75
    move-wide/from16 v25, v28

    .line 77
    move-object/from16 v2, v18

    .line 79
    move-object/from16 v18, p1

    .line 81
    invoke-direct/range {v1 .. v27}, Landroidx/media3/exoplayer/c5;-><init>(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;JJILandroidx/media3/exoplayer/ExoPlaybackException;ZLandroidx/media3/exoplayer/source/f2;Landroidx/media3/exoplayer/trackselection/f0;Ljava/util/List;Landroidx/media3/exoplayer/source/s0$b;ZIILandroidx/media3/common/l1;JJJJZ)V

    .line 84
    move-object/from16 v16, v1

    .line 86
    return-object v16
.end method

.method public h(I)Landroidx/media3/exoplayer/c5;
    .locals 28
    .annotation build Landroidx/annotation/j;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/c5;

    .line 5
    iget-object v2, v0, Landroidx/media3/exoplayer/c5;->a:Landroidx/media3/common/o4;

    .line 7
    iget-object v3, v0, Landroidx/media3/exoplayer/c5;->b:Landroidx/media3/exoplayer/source/s0$b;

    .line 9
    iget-wide v4, v0, Landroidx/media3/exoplayer/c5;->c:J

    .line 11
    iget-wide v6, v0, Landroidx/media3/exoplayer/c5;->d:J

    .line 13
    iget-object v9, v0, Landroidx/media3/exoplayer/c5;->f:Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 15
    iget-boolean v10, v0, Landroidx/media3/exoplayer/c5;->g:Z

    .line 17
    iget-object v11, v0, Landroidx/media3/exoplayer/c5;->h:Landroidx/media3/exoplayer/source/f2;

    .line 19
    iget-object v12, v0, Landroidx/media3/exoplayer/c5;->i:Landroidx/media3/exoplayer/trackselection/f0;

    .line 21
    iget-object v13, v0, Landroidx/media3/exoplayer/c5;->j:Ljava/util/List;

    .line 23
    iget-object v14, v0, Landroidx/media3/exoplayer/c5;->k:Landroidx/media3/exoplayer/source/s0$b;

    .line 25
    iget-boolean v15, v0, Landroidx/media3/exoplayer/c5;->l:Z

    .line 27
    iget v8, v0, Landroidx/media3/exoplayer/c5;->m:I

    .line 29
    move-object/from16 v16, v1

    .line 31
    iget v1, v0, Landroidx/media3/exoplayer/c5;->n:I

    .line 33
    move/from16 v17, v1

    .line 35
    iget-object v1, v0, Landroidx/media3/exoplayer/c5;->o:Landroidx/media3/common/l1;

    .line 37
    move-object/from16 v19, v1

    .line 39
    move-object/from16 v18, v2

    .line 41
    iget-wide v1, v0, Landroidx/media3/exoplayer/c5;->q:J

    .line 43
    move-wide/from16 v20, v1

    .line 45
    iget-wide v1, v0, Landroidx/media3/exoplayer/c5;->r:J

    .line 47
    move-wide/from16 v22, v1

    .line 49
    iget-wide v1, v0, Landroidx/media3/exoplayer/c5;->s:J

    .line 51
    move-wide/from16 v24, v1

    .line 53
    iget-wide v1, v0, Landroidx/media3/exoplayer/c5;->t:J

    .line 55
    move-wide/from16 v26, v1

    .line 57
    iget-boolean v1, v0, Landroidx/media3/exoplayer/c5;->p:Z

    .line 59
    move-object/from16 v2, v18

    .line 61
    move-object/from16 v18, v19

    .line 63
    move-wide/from16 v19, v20

    .line 65
    move-wide/from16 v21, v22

    .line 67
    move-wide/from16 v23, v24

    .line 69
    move-wide/from16 v25, v26

    .line 71
    move/from16 v27, v1

    .line 73
    move-object/from16 v1, v16

    .line 75
    move/from16 v16, v8

    .line 77
    move/from16 v8, p1

    .line 79
    invoke-direct/range {v1 .. v27}, Landroidx/media3/exoplayer/c5;-><init>(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;JJILandroidx/media3/exoplayer/ExoPlaybackException;ZLandroidx/media3/exoplayer/source/f2;Landroidx/media3/exoplayer/trackselection/f0;Ljava/util/List;Landroidx/media3/exoplayer/source/s0$b;ZIILandroidx/media3/common/l1;JJJJZ)V

    .line 82
    move-object/from16 v16, v1

    .line 84
    return-object v16
.end method

.method public i(Z)Landroidx/media3/exoplayer/c5;
    .locals 30
    .annotation build Landroidx/annotation/j;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/c5;

    .line 5
    iget-object v2, v0, Landroidx/media3/exoplayer/c5;->a:Landroidx/media3/common/o4;

    .line 7
    iget-object v3, v0, Landroidx/media3/exoplayer/c5;->b:Landroidx/media3/exoplayer/source/s0$b;

    .line 9
    iget-wide v4, v0, Landroidx/media3/exoplayer/c5;->c:J

    .line 11
    iget-wide v6, v0, Landroidx/media3/exoplayer/c5;->d:J

    .line 13
    iget v8, v0, Landroidx/media3/exoplayer/c5;->e:I

    .line 15
    iget-object v9, v0, Landroidx/media3/exoplayer/c5;->f:Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 17
    iget-boolean v10, v0, Landroidx/media3/exoplayer/c5;->g:Z

    .line 19
    iget-object v11, v0, Landroidx/media3/exoplayer/c5;->h:Landroidx/media3/exoplayer/source/f2;

    .line 21
    iget-object v12, v0, Landroidx/media3/exoplayer/c5;->i:Landroidx/media3/exoplayer/trackselection/f0;

    .line 23
    iget-object v13, v0, Landroidx/media3/exoplayer/c5;->j:Ljava/util/List;

    .line 25
    iget-object v14, v0, Landroidx/media3/exoplayer/c5;->k:Landroidx/media3/exoplayer/source/s0$b;

    .line 27
    iget-boolean v15, v0, Landroidx/media3/exoplayer/c5;->l:Z

    .line 29
    move-object/from16 v16, v1

    .line 31
    iget v1, v0, Landroidx/media3/exoplayer/c5;->m:I

    .line 33
    move/from16 v17, v1

    .line 35
    iget v1, v0, Landroidx/media3/exoplayer/c5;->n:I

    .line 37
    move/from16 v18, v1

    .line 39
    iget-object v1, v0, Landroidx/media3/exoplayer/c5;->o:Landroidx/media3/common/l1;

    .line 41
    move-object/from16 v20, v1

    .line 43
    move-object/from16 v19, v2

    .line 45
    iget-wide v1, v0, Landroidx/media3/exoplayer/c5;->q:J

    .line 47
    move-wide/from16 v21, v1

    .line 49
    iget-wide v1, v0, Landroidx/media3/exoplayer/c5;->r:J

    .line 51
    move-wide/from16 v23, v1

    .line 53
    iget-wide v1, v0, Landroidx/media3/exoplayer/c5;->s:J

    .line 55
    move-wide/from16 v25, v1

    .line 57
    iget-wide v1, v0, Landroidx/media3/exoplayer/c5;->t:J

    .line 59
    move/from16 v27, p1

    .line 61
    move-wide/from16 v28, v1

    .line 63
    move-object/from16 v1, v16

    .line 65
    move/from16 v16, v17

    .line 67
    move/from16 v17, v18

    .line 69
    move-object/from16 v2, v19

    .line 71
    move-object/from16 v18, v20

    .line 73
    move-wide/from16 v19, v21

    .line 75
    move-wide/from16 v21, v23

    .line 77
    move-wide/from16 v23, v25

    .line 79
    move-wide/from16 v25, v28

    .line 81
    invoke-direct/range {v1 .. v27}, Landroidx/media3/exoplayer/c5;-><init>(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;JJILandroidx/media3/exoplayer/ExoPlaybackException;ZLandroidx/media3/exoplayer/source/f2;Landroidx/media3/exoplayer/trackselection/f0;Ljava/util/List;Landroidx/media3/exoplayer/source/s0$b;ZIILandroidx/media3/common/l1;JJJJZ)V

    .line 84
    move-object/from16 v16, v1

    .line 86
    return-object v16
.end method

.method public j(Landroidx/media3/common/o4;)Landroidx/media3/exoplayer/c5;
    .locals 30
    .annotation build Landroidx/annotation/j;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/c5;

    .line 5
    iget-object v3, v0, Landroidx/media3/exoplayer/c5;->b:Landroidx/media3/exoplayer/source/s0$b;

    .line 7
    iget-wide v4, v0, Landroidx/media3/exoplayer/c5;->c:J

    .line 9
    iget-wide v6, v0, Landroidx/media3/exoplayer/c5;->d:J

    .line 11
    iget v8, v0, Landroidx/media3/exoplayer/c5;->e:I

    .line 13
    iget-object v9, v0, Landroidx/media3/exoplayer/c5;->f:Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 15
    iget-boolean v10, v0, Landroidx/media3/exoplayer/c5;->g:Z

    .line 17
    iget-object v11, v0, Landroidx/media3/exoplayer/c5;->h:Landroidx/media3/exoplayer/source/f2;

    .line 19
    iget-object v12, v0, Landroidx/media3/exoplayer/c5;->i:Landroidx/media3/exoplayer/trackselection/f0;

    .line 21
    iget-object v13, v0, Landroidx/media3/exoplayer/c5;->j:Ljava/util/List;

    .line 23
    iget-object v14, v0, Landroidx/media3/exoplayer/c5;->k:Landroidx/media3/exoplayer/source/s0$b;

    .line 25
    iget-boolean v15, v0, Landroidx/media3/exoplayer/c5;->l:Z

    .line 27
    iget v2, v0, Landroidx/media3/exoplayer/c5;->m:I

    .line 29
    move-object/from16 v16, v1

    .line 31
    iget v1, v0, Landroidx/media3/exoplayer/c5;->n:I

    .line 33
    move/from16 v17, v1

    .line 35
    iget-object v1, v0, Landroidx/media3/exoplayer/c5;->o:Landroidx/media3/common/l1;

    .line 37
    move-object/from16 v19, v1

    .line 39
    move/from16 v18, v2

    .line 41
    iget-wide v1, v0, Landroidx/media3/exoplayer/c5;->q:J

    .line 43
    move-wide/from16 v20, v1

    .line 45
    iget-wide v1, v0, Landroidx/media3/exoplayer/c5;->r:J

    .line 47
    move-wide/from16 v22, v1

    .line 49
    iget-wide v1, v0, Landroidx/media3/exoplayer/c5;->s:J

    .line 51
    move-wide/from16 v24, v1

    .line 53
    iget-wide v1, v0, Landroidx/media3/exoplayer/c5;->t:J

    .line 55
    move-wide/from16 v26, v1

    .line 57
    iget-boolean v1, v0, Landroidx/media3/exoplayer/c5;->p:Z

    .line 59
    move-wide/from16 v28, v26

    .line 61
    move/from16 v27, v1

    .line 63
    move-object/from16 v1, v16

    .line 65
    move/from16 v16, v18

    .line 67
    move-object/from16 v18, v19

    .line 69
    move-wide/from16 v19, v20

    .line 71
    move-wide/from16 v21, v22

    .line 73
    move-wide/from16 v23, v24

    .line 75
    move-wide/from16 v25, v28

    .line 77
    move-object/from16 v2, p1

    .line 79
    invoke-direct/range {v1 .. v27}, Landroidx/media3/exoplayer/c5;-><init>(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;JJILandroidx/media3/exoplayer/ExoPlaybackException;ZLandroidx/media3/exoplayer/source/f2;Landroidx/media3/exoplayer/trackselection/f0;Ljava/util/List;Landroidx/media3/exoplayer/source/s0$b;ZIILandroidx/media3/common/l1;JJJJZ)V

    .line 82
    move-object/from16 v16, v1

    .line 84
    return-object v16
.end method

.method public m()J
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c5;->n()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-wide v0, p0, Landroidx/media3/exoplayer/c5;->s:J

    .line 9
    return-wide v0

    .line 10
    :cond_0
    iget-wide v0, p0, Landroidx/media3/exoplayer/c5;->t:J

    .line 12
    iget-wide v2, p0, Landroidx/media3/exoplayer/c5;->s:J

    .line 14
    iget-wide v4, p0, Landroidx/media3/exoplayer/c5;->t:J

    .line 16
    cmp-long v4, v0, v4

    .line 18
    if-nez v4, :cond_0

    .line 20
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 23
    move-result-wide v4

    .line 24
    sub-long/2addr v4, v0

    .line 25
    invoke-static {v2, v3}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 28
    move-result-wide v0

    .line 29
    long-to-float v2, v4

    .line 30
    iget-object v3, p0, Landroidx/media3/exoplayer/c5;->o:Landroidx/media3/common/l1;

    .line 32
    iget v3, v3, Landroidx/media3/common/l1;->a:F

    .line 34
    mul-float/2addr v2, v3

    .line 35
    float-to-long v2, v2

    .line 36
    add-long/2addr v0, v2

    .line 37
    invoke-static {v0, v1}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 40
    move-result-wide v0

    .line 41
    return-wide v0
.end method

.method public n()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/c5;->e:I

    .line 3
    const/4 v1, 0x3

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    iget-boolean v0, p0, Landroidx/media3/exoplayer/c5;->l:Z

    .line 8
    if-eqz v0, :cond_0

    .line 10
    iget v0, p0, Landroidx/media3/exoplayer/c5;->n:I

    .line 12
    if-nez v0, :cond_0

    .line 14
    const/4 v0, 0x1

    .line 15
    return v0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    return v0
.end method

.method public o(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/exoplayer/c5;->s:J

    .line 3
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 6
    move-result-wide p1

    .line 7
    iput-wide p1, p0, Landroidx/media3/exoplayer/c5;->t:J

    .line 9
    return-void
.end method
