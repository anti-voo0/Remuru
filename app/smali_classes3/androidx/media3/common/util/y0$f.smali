.class final Landroidx/media3/common/util/y0$f;
.super Ljava/lang/Object;
.source "StuckPlayerDetector.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/common/util/y0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "f"
.end annotation


# instance fields
.field private final a:I

.field private b:I

.field private c:Z

.field private d:J

.field final synthetic e:Landroidx/media3/common/util/y0;


# direct methods
.method public constructor <init>(Landroidx/media3/common/util/y0;I)V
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
    iput-object p1, p0, Landroidx/media3/common/util/y0$f;->e:Landroidx/media3/common/util/y0;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput p2, p0, Landroidx/media3/common/util/y0$f;->a:I

    .line 8
    return-void
.end method


# virtual methods
.method public a()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/util/y0$f;->e:Landroidx/media3/common/util/y0;

    .line 3
    invoke-static {v0}, Landroidx/media3/common/util/y0;->c(Landroidx/media3/common/util/y0;)Landroidx/media3/common/m1;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/media3/common/m1;->M1()I

    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, Landroidx/media3/common/util/y0$f;->e:Landroidx/media3/common/util/y0;

    .line 13
    invoke-static {v1}, Landroidx/media3/common/util/y0;->c(Landroidx/media3/common/util/y0;)Landroidx/media3/common/m1;

    .line 16
    move-result-object v1

    .line 17
    invoke-interface {v1}, Landroidx/media3/common/m1;->p0()Z

    .line 20
    move-result v1

    .line 21
    const/4 v2, 0x4

    .line 22
    if-eqz v1, :cond_3

    .line 24
    iget-object v1, p0, Landroidx/media3/common/util/y0$f;->e:Landroidx/media3/common/util/y0;

    .line 26
    invoke-static {v1}, Landroidx/media3/common/util/y0;->c(Landroidx/media3/common/util/y0;)Landroidx/media3/common/m1;

    .line 29
    move-result-object v1

    .line 30
    invoke-interface {v1}, Landroidx/media3/common/m1;->getPlaybackState()I

    .line 33
    move-result v1

    .line 34
    const/4 v3, 0x1

    .line 35
    if-eq v1, v3, :cond_3

    .line 37
    iget-object v1, p0, Landroidx/media3/common/util/y0$f;->e:Landroidx/media3/common/util/y0;

    .line 39
    invoke-static {v1}, Landroidx/media3/common/util/y0;->c(Landroidx/media3/common/util/y0;)Landroidx/media3/common/m1;

    .line 42
    move-result-object v1

    .line 43
    invoke-interface {v1}, Landroidx/media3/common/m1;->getPlaybackState()I

    .line 46
    move-result v1

    .line 47
    if-eq v1, v2, :cond_3

    .line 49
    if-eqz v0, :cond_3

    .line 51
    if-ne v0, v3, :cond_0

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    iget-object v1, p0, Landroidx/media3/common/util/y0$f;->e:Landroidx/media3/common/util/y0;

    .line 56
    invoke-static {v1}, Landroidx/media3/common/util/y0;->f(Landroidx/media3/common/util/y0;)Landroidx/media3/common/util/k;

    .line 59
    move-result-object v1

    .line 60
    invoke-interface {v1}, Landroidx/media3/common/util/k;->elapsedRealtime()J

    .line 63
    move-result-wide v4

    .line 64
    iget-boolean v1, p0, Landroidx/media3/common/util/y0$f;->c:Z

    .line 66
    if-eqz v1, :cond_2

    .line 68
    iget v1, p0, Landroidx/media3/common/util/y0$f;->b:I

    .line 70
    if-ne v1, v0, :cond_2

    .line 72
    iget-wide v0, p0, Landroidx/media3/common/util/y0$f;->d:J

    .line 74
    sub-long/2addr v4, v0

    .line 75
    iget v0, p0, Landroidx/media3/common/util/y0$f;->a:I

    .line 77
    int-to-long v0, v0

    .line 78
    cmp-long v0, v4, v0

    .line 80
    if-ltz v0, :cond_1

    .line 82
    iget-object v0, p0, Landroidx/media3/common/util/y0$f;->e:Landroidx/media3/common/util/y0;

    .line 84
    invoke-static {v0}, Landroidx/media3/common/util/y0;->g(Landroidx/media3/common/util/y0;)Landroidx/media3/common/util/y0$b;

    .line 87
    move-result-object v0

    .line 88
    new-instance v1, Landroidx/media3/common/util/StuckPlayerException;

    .line 90
    iget v3, p0, Landroidx/media3/common/util/y0$f;->a:I

    .line 92
    invoke-direct {v1, v2, v3}, Landroidx/media3/common/util/StuckPlayerException;-><init>(II)V

    .line 95
    invoke-interface {v0, v1}, Landroidx/media3/common/util/y0$b;->D(Landroidx/media3/common/util/StuckPlayerException;)V

    .line 98
    :cond_1
    return-void

    .line 99
    :cond_2
    iput-boolean v3, p0, Landroidx/media3/common/util/y0$f;->c:Z

    .line 101
    iput-wide v4, p0, Landroidx/media3/common/util/y0$f;->d:J

    .line 103
    iput v0, p0, Landroidx/media3/common/util/y0$f;->b:I

    .line 105
    iget-object v0, p0, Landroidx/media3/common/util/y0$f;->e:Landroidx/media3/common/util/y0;

    .line 107
    invoke-static {v0}, Landroidx/media3/common/util/y0;->d(Landroidx/media3/common/util/y0;)Landroidx/media3/common/util/x;

    .line 110
    move-result-object v0

    .line 111
    invoke-interface {v0, v2}, Landroidx/media3/common/util/x;->p(I)V

    .line 114
    iget-object v0, p0, Landroidx/media3/common/util/y0$f;->e:Landroidx/media3/common/util/y0;

    .line 116
    invoke-static {v0}, Landroidx/media3/common/util/y0;->d(Landroidx/media3/common/util/y0;)Landroidx/media3/common/util/x;

    .line 119
    move-result-object v0

    .line 120
    iget v1, p0, Landroidx/media3/common/util/y0$f;->a:I

    .line 122
    invoke-interface {v0, v2, v1}, Landroidx/media3/common/util/x;->a(II)Z

    .line 125
    return-void

    .line 126
    :cond_3
    :goto_0
    iget-boolean v0, p0, Landroidx/media3/common/util/y0$f;->c:Z

    .line 128
    if-eqz v0, :cond_4

    .line 130
    iget-object v0, p0, Landroidx/media3/common/util/y0$f;->e:Landroidx/media3/common/util/y0;

    .line 132
    invoke-static {v0}, Landroidx/media3/common/util/y0;->d(Landroidx/media3/common/util/y0;)Landroidx/media3/common/util/x;

    .line 135
    move-result-object v0

    .line 136
    invoke-interface {v0, v2}, Landroidx/media3/common/util/x;->p(I)V

    .line 139
    :cond_4
    const/4 v0, 0x0

    .line 140
    iput-boolean v0, p0, Landroidx/media3/common/util/y0$f;->c:Z

    .line 142
    return-void
.end method
