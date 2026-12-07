.class Landroidx/media3/exoplayer/source/preload/c1$e;
.super Ljava/lang/Object;
.source "PreloadMediaSource.java"

# interfaces
.implements Landroidx/media3/exoplayer/source/r0$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/preload/c1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "e"
.end annotation


# instance fields
.field private final a:J

.field private b:Z

.field private c:I

.field private d:Ljava/lang/Runnable;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private e:Z

.field final synthetic f:Landroidx/media3/exoplayer/source/preload/c1;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/source/preload/c1;J)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010,
            0x0
        }
        names = {
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->f:Landroidx/media3/exoplayer/source/preload/c1;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-wide p2, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->a:J

    .line 8
    const/4 p1, -0x1

    .line 9
    iput p1, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->c:I

    .line 11
    return-void
.end method

.method public static a(Landroidx/media3/exoplayer/source/preload/c1$e;Landroidx/media3/exoplayer/source/r0;)V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->f:Landroidx/media3/exoplayer/source/preload/c1;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/source/preload/c1;->a1(Landroidx/media3/exoplayer/source/preload/c1;)Landroid/util/Pair;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_3

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->f:Landroidx/media3/exoplayer/source/preload/c1;

    .line 11
    invoke-static {v0}, Landroidx/media3/exoplayer/source/preload/c1;->g1(Landroidx/media3/exoplayer/source/preload/c1;)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-object v0, p1

    .line 19
    check-cast v0, Landroidx/media3/exoplayer/source/preload/w0;

    .line 21
    iget-boolean v1, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->b:Z

    .line 23
    if-eqz v1, :cond_2

    .line 25
    invoke-interface {p1}, Landroidx/media3/exoplayer/source/r0;->d()J

    .line 28
    move-result-wide v1

    .line 29
    const-wide/high16 v3, -0x8000000000000000L

    .line 31
    cmp-long p1, v1, v3

    .line 33
    if-nez p1, :cond_1

    .line 35
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/c1$e;->g()V

    .line 38
    return-void

    .line 39
    :cond_1
    iget-object p1, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->f:Landroidx/media3/exoplayer/source/preload/c1;

    .line 41
    invoke-static {p1}, Landroidx/media3/exoplayer/source/preload/c1;->e1(Landroidx/media3/exoplayer/source/preload/c1;)Landroidx/media3/exoplayer/source/preload/c1$d;

    .line 44
    move-result-object p1

    .line 45
    iget-object v3, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->f:Landroidx/media3/exoplayer/source/preload/c1;

    .line 47
    iget-wide v4, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->a:J

    .line 49
    sub-long/2addr v1, v4

    .line 50
    invoke-interface {p1, v3, v1, v2}, Landroidx/media3/exoplayer/source/preload/c1$d;->f(Landroidx/media3/exoplayer/source/preload/c1;J)Z

    .line 53
    move-result p1

    .line 54
    if-nez p1, :cond_2

    .line 56
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->f:Landroidx/media3/exoplayer/source/preload/c1;

    .line 58
    invoke-static {p0}, Landroidx/media3/exoplayer/source/preload/c1;->f1(Landroidx/media3/exoplayer/source/preload/c1;)V

    .line 61
    return-void

    .line 62
    :cond_2
    iget-object p1, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->f:Landroidx/media3/exoplayer/source/preload/c1;

    .line 64
    invoke-static {p1}, Landroidx/media3/exoplayer/source/preload/c1;->a1(Landroidx/media3/exoplayer/source/preload/c1;)Landroid/util/Pair;

    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 73
    check-cast p1, Landroidx/media3/exoplayer/source/preload/c1$c;

    .line 75
    const/4 v1, -0x1

    .line 76
    iput v1, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->c:I

    .line 78
    iget-object p1, p1, Landroidx/media3/exoplayer/source/preload/c1$c;->a:Landroidx/media3/exoplayer/source/s0$b;

    .line 80
    invoke-direct {p0, v0, p1}, Landroidx/media3/exoplayer/source/preload/c1$e;->e(Landroidx/media3/exoplayer/source/r0;Landroidx/media3/exoplayer/source/s0$b;)V

    .line 83
    :cond_3
    :goto_0
    return-void
.end method

.method public static synthetic b(Landroidx/media3/exoplayer/source/preload/c1$e;Landroidx/media3/exoplayer/source/r0;Landroidx/media3/exoplayer/source/s0$b;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/source/preload/c1$e;->e(Landroidx/media3/exoplayer/source/r0;Landroidx/media3/exoplayer/source/s0$b;)V

    .line 4
    return-void
.end method

.method public static c(Landroidx/media3/exoplayer/source/preload/c1$e;Landroidx/media3/exoplayer/source/r0;)V
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->f:Landroidx/media3/exoplayer/source/preload/c1;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/source/preload/c1;->a1(Landroidx/media3/exoplayer/source/preload/c1;)Landroid/util/Pair;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_3

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->f:Landroidx/media3/exoplayer/source/preload/c1;

    .line 11
    invoke-static {v0}, Landroidx/media3/exoplayer/source/preload/c1;->g1(Landroidx/media3/exoplayer/source/preload/c1;)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    goto/16 :goto_1

    .line 19
    :cond_0
    move-object v1, p1

    .line 20
    check-cast v1, Landroidx/media3/exoplayer/source/preload/w0;

    .line 22
    iget-object v0, v1, Landroidx/media3/exoplayer/source/preload/w0;->a:Landroidx/media3/exoplayer/source/r0;

    .line 24
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/r0;->p()Landroidx/media3/exoplayer/source/f2;

    .line 27
    move-result-object v2

    .line 28
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->f:Landroidx/media3/exoplayer/source/preload/c1;

    .line 30
    invoke-static {v0}, Landroidx/media3/exoplayer/source/preload/c1;->a1(Landroidx/media3/exoplayer/source/preload/c1;)Landroid/util/Pair;

    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 39
    check-cast v0, Landroidx/media3/exoplayer/source/preload/c1$c;

    .line 41
    iget-object v6, v0, Landroidx/media3/exoplayer/source/preload/c1$c;->a:Landroidx/media3/exoplayer/source/s0$b;

    .line 43
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->f:Landroidx/media3/exoplayer/source/preload/c1;

    .line 45
    invoke-static {v0}, Landroidx/media3/exoplayer/source/preload/c1;->X0(Landroidx/media3/exoplayer/source/preload/c1;)Landroidx/media3/exoplayer/trackselection/e0;

    .line 48
    move-result-object v0

    .line 49
    iget-object v3, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->f:Landroidx/media3/exoplayer/source/preload/c1;

    .line 51
    invoke-static {v3}, Landroidx/media3/exoplayer/source/preload/c1;->h1(Landroidx/media3/exoplayer/source/preload/c1;)[Landroidx/media3/exoplayer/i5;

    .line 54
    move-result-object v3

    .line 55
    iget-object v4, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->f:Landroidx/media3/exoplayer/source/preload/c1;

    .line 57
    invoke-static {v4}, Landroidx/media3/exoplayer/source/preload/c1;->c1(Landroidx/media3/exoplayer/source/preload/c1;)Landroidx/media3/common/o4;

    .line 60
    move-result-object v4

    .line 61
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    invoke-virtual {v0, v3, v2, v6, v4}, Landroidx/media3/exoplayer/trackselection/e0;->k([Landroidx/media3/exoplayer/i5;Landroidx/media3/exoplayer/source/f2;Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/common/o4;)Landroidx/media3/exoplayer/trackselection/f0;

    .line 67
    move-result-object v0
    :try_end_0
    .catch Landroidx/media3/exoplayer/ExoPlaybackException; {:try_start_0 .. :try_end_0} :catch_0

    .line 68
    goto :goto_0

    .line 69
    :catch_0
    move-exception v0

    .line 70
    const-string v3, "PreloadMediaSource"

    .line 72
    const-string v4, "Failed to select tracks"

    .line 74
    invoke-static {v3, v4, v0}, Landroidx/media3/common/util/c0;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 77
    const/4 v0, 0x0

    .line 78
    :goto_0
    if-nez v0, :cond_1

    .line 80
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->f:Landroidx/media3/exoplayer/source/preload/c1;

    .line 82
    invoke-static {p0}, Landroidx/media3/exoplayer/source/preload/c1;->f1(Landroidx/media3/exoplayer/source/preload/c1;)V

    .line 85
    goto :goto_1

    .line 86
    :cond_1
    iget-object v3, v0, Landroidx/media3/exoplayer/trackselection/f0;->c:[Landroidx/media3/exoplayer/trackselection/v;

    .line 88
    iget-wide v4, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->a:J

    .line 90
    invoke-virtual {v1, v3, v4, v5}, Landroidx/media3/exoplayer/source/preload/w0;->r([Landroidx/media3/exoplayer/trackselection/v;J)J

    .line 93
    iget-object v3, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->f:Landroidx/media3/exoplayer/source/preload/c1;

    .line 95
    invoke-static {v3}, Landroidx/media3/exoplayer/source/preload/c1;->e1(Landroidx/media3/exoplayer/source/preload/c1;)Landroidx/media3/exoplayer/source/preload/c1$d;

    .line 98
    move-result-object v3

    .line 99
    iget-object v4, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->f:Landroidx/media3/exoplayer/source/preload/c1;

    .line 101
    invoke-interface {v3, v4}, Landroidx/media3/exoplayer/source/preload/c1$d;->b(Landroidx/media3/exoplayer/source/preload/c1;)Z

    .line 104
    move-result v3

    .line 105
    if-nez v3, :cond_2

    .line 107
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->f:Landroidx/media3/exoplayer/source/preload/c1;

    .line 109
    invoke-static {p0}, Landroidx/media3/exoplayer/source/preload/c1;->f1(Landroidx/media3/exoplayer/source/preload/c1;)V

    .line 112
    goto :goto_1

    .line 113
    :cond_2
    iget-object v3, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->f:Landroidx/media3/exoplayer/source/preload/c1;

    .line 115
    invoke-static {v3}, Landroidx/media3/exoplayer/source/preload/c1;->d1(Landroidx/media3/exoplayer/source/preload/c1;)Landroidx/media3/exoplayer/v3;

    .line 118
    move-result-object v9

    .line 119
    iget-object v3, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->f:Landroidx/media3/exoplayer/source/preload/c1;

    .line 121
    invoke-static {v3}, Landroidx/media3/exoplayer/source/preload/c1;->Y0(Landroidx/media3/exoplayer/source/preload/c1;)Landroidx/media3/exoplayer/analytics/j4;

    .line 124
    move-result-object v4

    .line 125
    iget-object v3, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->f:Landroidx/media3/exoplayer/source/preload/c1;

    .line 127
    invoke-static {v3}, Landroidx/media3/exoplayer/source/preload/c1;->c1(Landroidx/media3/exoplayer/source/preload/c1;)Landroidx/media3/common/o4;

    .line 130
    move-result-object v5

    .line 131
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 134
    invoke-interface {p1}, Landroidx/media3/exoplayer/source/r0;->d()J

    .line 137
    move-result-wide v7

    .line 138
    move-object v3, p0

    .line 139
    invoke-direct/range {v3 .. v8}, Landroidx/media3/exoplayer/source/preload/c1$e;->d(Landroidx/media3/exoplayer/analytics/j4;Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;J)Landroidx/media3/exoplayer/v3$a;

    .line 142
    move-result-object p0

    .line 143
    iget-object p1, v0, Landroidx/media3/exoplayer/trackselection/f0;->c:[Landroidx/media3/exoplayer/trackselection/v;

    .line 145
    invoke-interface {v9, p0, v2, p1}, Landroidx/media3/exoplayer/v3;->p(Landroidx/media3/exoplayer/v3$a;Landroidx/media3/exoplayer/source/f2;[Landroidx/media3/exoplayer/trackselection/v;)V

    .line 148
    const/4 p0, -0x1

    .line 149
    iput p0, v3, Landroidx/media3/exoplayer/source/preload/c1$e;->c:I

    .line 151
    invoke-direct {v3, v1, v6}, Landroidx/media3/exoplayer/source/preload/c1$e;->e(Landroidx/media3/exoplayer/source/r0;Landroidx/media3/exoplayer/source/s0$b;)V

    .line 154
    :cond_3
    :goto_1
    return-void
.end method

.method private d(Landroidx/media3/exoplayer/analytics/j4;Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;J)Landroidx/media3/exoplayer/v3$a;
    .locals 15

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/v3$a;

    .line 3
    const-wide v11, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    const-wide v13, -0x7fffffffffffffffL    # -4.9E-324

    .line 13
    const-wide/16 v4, 0x0

    .line 15
    const/high16 v8, 0x3f800000    # 1.0f

    .line 17
    const/4 v9, 0x0

    .line 18
    const/4 v10, 0x0

    .line 19
    move-object/from16 v1, p1

    .line 21
    move-object/from16 v2, p2

    .line 23
    move-object/from16 v3, p3

    .line 25
    move-wide/from16 v6, p4

    .line 27
    invoke-direct/range {v0 .. v14}, Landroidx/media3/exoplayer/v3$a;-><init>(Landroidx/media3/exoplayer/analytics/j4;Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;JJFZZJJ)V

    .line 30
    return-object v0
.end method

.method private e(Landroidx/media3/exoplayer/source/r0;Landroidx/media3/exoplayer/source/s0$b;)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->f:Landroidx/media3/exoplayer/source/preload/c1;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/source/preload/c1;->a1(Landroidx/media3/exoplayer/source/preload/c1;)Landroid/util/Pair;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->f:Landroidx/media3/exoplayer/source/preload/c1;

    .line 11
    invoke-static {v0}, Landroidx/media3/exoplayer/source/preload/c1;->a1(Landroidx/media3/exoplayer/source/preload/c1;)Landroid/util/Pair;

    .line 14
    move-result-object v0

    .line 15
    iget-object v0, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 17
    if-eq v0, p1, :cond_1

    .line 19
    :cond_0
    move-object v1, p0

    .line 20
    goto/16 :goto_3

    .line 22
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->d:Ljava/lang/Runnable;

    .line 24
    if-eqz v0, :cond_2

    .line 26
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->f:Landroidx/media3/exoplayer/source/preload/c1;

    .line 28
    invoke-static {v0}, Landroidx/media3/exoplayer/source/preload/c1;->W0(Landroidx/media3/exoplayer/source/preload/c1;)Landroidx/media3/common/util/x;

    .line 31
    move-result-object v0

    .line 32
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->d:Ljava/lang/Runnable;

    .line 34
    invoke-interface {v0, v1}, Landroidx/media3/common/util/x;->i(Ljava/lang/Runnable;)V

    .line 37
    const/4 v0, 0x0

    .line 38
    iput-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->d:Ljava/lang/Runnable;

    .line 40
    :cond_2
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->f:Landroidx/media3/exoplayer/source/preload/c1;

    .line 42
    invoke-static {v0}, Landroidx/media3/exoplayer/source/preload/c1;->b1(Landroidx/media3/exoplayer/source/preload/c1;)Landroidx/media3/exoplayer/analytics/j4;

    .line 45
    move-result-object v2

    .line 46
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->f:Landroidx/media3/exoplayer/source/preload/c1;

    .line 48
    invoke-static {v0}, Landroidx/media3/exoplayer/source/preload/c1;->c1(Landroidx/media3/exoplayer/source/preload/c1;)Landroidx/media3/common/o4;

    .line 51
    move-result-object v3

    .line 52
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->b:Z

    .line 57
    if-eqz v0, :cond_3

    .line 59
    invoke-interface {p1}, Landroidx/media3/exoplayer/source/r0;->d()J

    .line 62
    move-result-wide v0

    .line 63
    :goto_0
    move-object v4, p2

    .line 64
    move-wide v5, v0

    .line 65
    move-object v1, p0

    .line 66
    goto :goto_1

    .line 67
    :cond_3
    const-wide/16 v0, 0x0

    .line 69
    goto :goto_0

    .line 70
    :goto_1
    invoke-direct/range {v1 .. v6}, Landroidx/media3/exoplayer/source/preload/c1$e;->d(Landroidx/media3/exoplayer/analytics/j4;Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;J)Landroidx/media3/exoplayer/v3$a;

    .line 73
    move-result-object p2

    .line 74
    iget-object v0, v1, Landroidx/media3/exoplayer/source/preload/c1$e;->f:Landroidx/media3/exoplayer/source/preload/c1;

    .line 76
    invoke-static {v0}, Landroidx/media3/exoplayer/source/preload/c1;->d1(Landroidx/media3/exoplayer/source/preload/c1;)Landroidx/media3/exoplayer/v3;

    .line 79
    move-result-object v0

    .line 80
    invoke-interface {v0, p2}, Landroidx/media3/exoplayer/v3;->h(Landroidx/media3/exoplayer/v3$a;)Z

    .line 83
    move-result p2

    .line 84
    const/4 v0, -0x1

    .line 85
    if-eqz p2, :cond_4

    .line 87
    iput v0, v1, Landroidx/media3/exoplayer/source/preload/c1$e;->c:I

    .line 89
    new-instance p2, Landroidx/media3/exoplayer/w3$b;

    .line 91
    invoke-direct {p2}, Landroidx/media3/exoplayer/w3$b;-><init>()V

    .line 94
    iget-wide v2, v1, Landroidx/media3/exoplayer/source/preload/c1$e;->a:J

    .line 96
    invoke-virtual {p2, v2, v3}, Landroidx/media3/exoplayer/w3$b;->f(J)Landroidx/media3/exoplayer/w3$b;

    .line 99
    invoke-virtual {p2}, Landroidx/media3/exoplayer/w3$b;->d()Landroidx/media3/exoplayer/w3;

    .line 102
    move-result-object p2

    .line 103
    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/source/r0;->f(Landroidx/media3/exoplayer/w3;)Z

    .line 106
    iget-boolean p2, v1, Landroidx/media3/exoplayer/source/preload/c1$e;->b:Z

    .line 108
    if-eqz p2, :cond_7

    .line 110
    invoke-interface {p1}, Landroidx/media3/exoplayer/source/r0;->d()J

    .line 113
    move-result-wide p1

    .line 114
    const-wide/high16 v2, -0x8000000000000000L

    .line 116
    cmp-long p1, p1, v2

    .line 118
    if-nez p1, :cond_7

    .line 120
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/c1$e;->g()V

    .line 123
    return-void

    .line 124
    :cond_4
    iget p2, v1, Landroidx/media3/exoplayer/source/preload/c1$e;->c:I

    .line 126
    if-eq p2, v0, :cond_5

    .line 128
    const/16 v2, 0xa

    .line 130
    if-ge p2, v2, :cond_5

    .line 132
    add-int/lit8 p2, p2, 0x1

    .line 134
    iput p2, v1, Landroidx/media3/exoplayer/source/preload/c1$e;->c:I

    .line 136
    goto :goto_2

    .line 137
    :cond_5
    iget-object p2, v1, Landroidx/media3/exoplayer/source/preload/c1$e;->f:Landroidx/media3/exoplayer/source/preload/c1;

    .line 139
    invoke-static {p2}, Landroidx/media3/exoplayer/source/preload/c1;->e1(Landroidx/media3/exoplayer/source/preload/c1;)Landroidx/media3/exoplayer/source/preload/c1$d;

    .line 142
    move-result-object p2

    .line 143
    iget-object v2, v1, Landroidx/media3/exoplayer/source/preload/c1$e;->f:Landroidx/media3/exoplayer/source/preload/c1;

    .line 145
    invoke-interface {p2, v2}, Landroidx/media3/exoplayer/source/preload/c1$d;->c(Landroidx/media3/exoplayer/source/preload/c1;)Z

    .line 148
    move-result p2

    .line 149
    if-eqz p2, :cond_6

    .line 151
    const/4 p2, 0x0

    .line 152
    iput p2, v1, Landroidx/media3/exoplayer/source/preload/c1$e;->c:I

    .line 154
    goto :goto_2

    .line 155
    :cond_6
    iput v0, v1, Landroidx/media3/exoplayer/source/preload/c1$e;->c:I

    .line 157
    :goto_2
    new-instance p2, Landroidx/media3/exoplayer/source/preload/d1;

    .line 159
    invoke-direct {p2, p0, p1, v4}, Landroidx/media3/exoplayer/source/preload/d1;-><init>(Landroidx/media3/exoplayer/source/preload/c1$e;Landroidx/media3/exoplayer/source/r0;Landroidx/media3/exoplayer/source/s0$b;)V

    .line 162
    iput-object p2, v1, Landroidx/media3/exoplayer/source/preload/c1$e;->d:Ljava/lang/Runnable;

    .line 164
    iget-object p1, v1, Landroidx/media3/exoplayer/source/preload/c1$e;->f:Landroidx/media3/exoplayer/source/preload/c1;

    .line 166
    invoke-static {p1}, Landroidx/media3/exoplayer/source/preload/c1;->W0(Landroidx/media3/exoplayer/source/preload/c1;)Landroidx/media3/common/util/x;

    .line 169
    move-result-object p1

    .line 170
    iget-object p2, v1, Landroidx/media3/exoplayer/source/preload/c1$e;->d:Ljava/lang/Runnable;

    .line 172
    const-wide/16 v2, 0x64

    .line 174
    invoke-interface {p1, p2, v2, v3}, Landroidx/media3/common/util/x;->m(Ljava/lang/Runnable;J)Z

    .line 177
    :cond_7
    :goto_3
    return-void
.end method

.method private g()V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->e:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->f:Landroidx/media3/exoplayer/source/preload/c1;

    .line 7
    invoke-static {v0}, Landroidx/media3/exoplayer/source/preload/c1;->e1(Landroidx/media3/exoplayer/source/preload/c1;)Landroidx/media3/exoplayer/source/preload/c1$d;

    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->f:Landroidx/media3/exoplayer/source/preload/c1;

    .line 13
    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/source/preload/c1$d;->a(Landroidx/media3/exoplayer/source/preload/c1;)V

    .line 16
    const/4 v0, 0x1

    .line 17
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->e:Z

    .line 19
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->f:Landroidx/media3/exoplayer/source/preload/c1;

    .line 21
    invoke-static {v0}, Landroidx/media3/exoplayer/source/preload/c1;->f1(Landroidx/media3/exoplayer/source/preload/c1;)V

    .line 24
    return-void
.end method


# virtual methods
.method public f(Landroidx/media3/exoplayer/source/r0;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->f:Landroidx/media3/exoplayer/source/preload/c1;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/source/preload/c1;->W0(Landroidx/media3/exoplayer/source/preload/c1;)Landroidx/media3/common/util/x;

    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Landroidx/media3/exoplayer/source/preload/f1;

    .line 9
    invoke-direct {v1, p0, p1}, Landroidx/media3/exoplayer/source/preload/f1;-><init>(Landroidx/media3/exoplayer/source/preload/c1$e;Landroidx/media3/exoplayer/source/r0;)V

    .line 12
    invoke-interface {v0, v1}, Landroidx/media3/common/util/x;->l(Ljava/lang/Runnable;)Z

    .line 15
    return-void
.end method

.method public h(Landroidx/media3/exoplayer/source/r0;)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->b:Z

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1$e;->f:Landroidx/media3/exoplayer/source/preload/c1;

    .line 6
    invoke-static {v0}, Landroidx/media3/exoplayer/source/preload/c1;->W0(Landroidx/media3/exoplayer/source/preload/c1;)Landroidx/media3/common/util/x;

    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Landroidx/media3/exoplayer/source/preload/e1;

    .line 12
    invoke-direct {v1, p0, p1}, Landroidx/media3/exoplayer/source/preload/e1;-><init>(Landroidx/media3/exoplayer/source/preload/c1$e;Landroidx/media3/exoplayer/source/r0;)V

    .line 15
    invoke-interface {v0, v1}, Landroidx/media3/common/util/x;->l(Ljava/lang/Runnable;)Z

    .line 18
    return-void
.end method

.method public bridge synthetic m(Landroidx/media3/exoplayer/source/r1;)V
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
    check-cast p1, Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/preload/c1$e;->f(Landroidx/media3/exoplayer/source/r0;)V

    .line 6
    return-void
.end method
