.class final Landroidx/media3/common/util/y0$d;
.super Ljava/lang/Object;
.source "StuckPlayerDetector.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/common/util/y0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "d"
.end annotation


# instance fields
.field private final a:I

.field private b:Ljava/lang/Object;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private c:I

.field private d:I

.field private e:J

.field private f:Z

.field private g:J

.field final synthetic h:Landroidx/media3/common/util/y0;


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
    iput-object p1, p0, Landroidx/media3/common/util/y0$d;->h:Landroidx/media3/common/util/y0;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput p2, p0, Landroidx/media3/common/util/y0$d;->a:I

    .line 8
    return-void
.end method


# virtual methods
.method public a()V
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/util/y0$d;->h:Landroidx/media3/common/util/y0;

    .line 3
    invoke-static {v0}, Landroidx/media3/common/util/y0;->c(Landroidx/media3/common/util/y0;)Landroidx/media3/common/m1;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/media3/common/m1;->l()Z

    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x2

    .line 12
    if-nez v0, :cond_1

    .line 14
    iget-boolean v0, p0, Landroidx/media3/common/util/y0$d;->f:Z

    .line 16
    if-eqz v0, :cond_0

    .line 18
    iget-object v0, p0, Landroidx/media3/common/util/y0$d;->h:Landroidx/media3/common/util/y0;

    .line 20
    invoke-static {v0}, Landroidx/media3/common/util/y0;->d(Landroidx/media3/common/util/y0;)Landroidx/media3/common/util/x;

    .line 23
    move-result-object v0

    .line 24
    invoke-interface {v0, v1}, Landroidx/media3/common/util/x;->p(I)V

    .line 27
    :cond_0
    const/4 v0, 0x0

    .line 28
    iput-boolean v0, p0, Landroidx/media3/common/util/y0$d;->f:Z

    .line 30
    return-void

    .line 31
    :cond_1
    iget-object v0, p0, Landroidx/media3/common/util/y0$d;->h:Landroidx/media3/common/util/y0;

    .line 33
    invoke-static {v0}, Landroidx/media3/common/util/y0;->c(Landroidx/media3/common/util/y0;)Landroidx/media3/common/m1;

    .line 36
    move-result-object v0

    .line 37
    invoke-interface {v0}, Landroidx/media3/common/m1;->N1()Landroidx/media3/common/o4;

    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, Landroidx/media3/common/o4;->z()Z

    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_2

    .line 47
    const/4 v2, 0x0

    .line 48
    goto :goto_0

    .line 49
    :cond_2
    iget-object v2, p0, Landroidx/media3/common/util/y0$d;->h:Landroidx/media3/common/util/y0;

    .line 51
    invoke-static {v2}, Landroidx/media3/common/util/y0;->c(Landroidx/media3/common/util/y0;)Landroidx/media3/common/m1;

    .line 54
    move-result-object v2

    .line 55
    invoke-interface {v2}, Landroidx/media3/common/m1;->x0()I

    .line 58
    move-result v2

    .line 59
    invoke-virtual {v0, v2}, Landroidx/media3/common/o4;->v(I)Ljava/lang/Object;

    .line 62
    move-result-object v2

    .line 63
    :goto_0
    iget-object v3, p0, Landroidx/media3/common/util/y0$d;->h:Landroidx/media3/common/util/y0;

    .line 65
    invoke-static {v3}, Landroidx/media3/common/util/y0;->c(Landroidx/media3/common/util/y0;)Landroidx/media3/common/m1;

    .line 68
    move-result-object v3

    .line 69
    invoke-interface {v3}, Landroidx/media3/common/m1;->a0()I

    .line 72
    move-result v3

    .line 73
    iget-object v4, p0, Landroidx/media3/common/util/y0$d;->h:Landroidx/media3/common/util/y0;

    .line 75
    invoke-static {v4}, Landroidx/media3/common/util/y0;->c(Landroidx/media3/common/util/y0;)Landroidx/media3/common/m1;

    .line 78
    move-result-object v4

    .line 79
    invoke-interface {v4}, Landroidx/media3/common/m1;->C0()I

    .line 82
    move-result v4

    .line 83
    iget-object v5, p0, Landroidx/media3/common/util/y0$d;->h:Landroidx/media3/common/util/y0;

    .line 85
    invoke-static {v5}, Landroidx/media3/common/util/y0;->c(Landroidx/media3/common/util/y0;)Landroidx/media3/common/m1;

    .line 88
    move-result-object v5

    .line 89
    invoke-interface {v5}, Landroidx/media3/common/m1;->b1()J

    .line 92
    move-result-wide v5

    .line 93
    if-eqz v2, :cond_3

    .line 95
    const/4 v7, -0x1

    .line 96
    if-ne v3, v7, :cond_3

    .line 98
    iget-object v7, p0, Landroidx/media3/common/util/y0$d;->h:Landroidx/media3/common/util/y0;

    .line 100
    invoke-static {v7}, Landroidx/media3/common/util/y0;->e(Landroidx/media3/common/util/y0;)Landroidx/media3/common/o4$b;

    .line 103
    move-result-object v7

    .line 104
    invoke-virtual {v0, v2, v7}, Landroidx/media3/common/o4;->o(Ljava/lang/Object;Landroidx/media3/common/o4$b;)Landroidx/media3/common/o4$b;

    .line 107
    move-result-object v0

    .line 108
    iget-wide v7, v0, Landroidx/media3/common/o4$b;->e:J

    .line 110
    invoke-static {v7, v8}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 113
    move-result-wide v7

    .line 114
    sub-long/2addr v5, v7

    .line 115
    :cond_3
    iget-object v0, p0, Landroidx/media3/common/util/y0$d;->h:Landroidx/media3/common/util/y0;

    .line 117
    invoke-static {v0}, Landroidx/media3/common/util/y0;->f(Landroidx/media3/common/util/y0;)Landroidx/media3/common/util/k;

    .line 120
    move-result-object v0

    .line 121
    invoke-interface {v0}, Landroidx/media3/common/util/k;->elapsedRealtime()J

    .line 124
    move-result-wide v7

    .line 125
    iget-boolean v0, p0, Landroidx/media3/common/util/y0$d;->f:Z

    .line 127
    if-eqz v0, :cond_5

    .line 129
    iget-object v0, p0, Landroidx/media3/common/util/y0$d;->b:Ljava/lang/Object;

    .line 131
    invoke-static {v2, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 134
    move-result v0

    .line 135
    if-eqz v0, :cond_5

    .line 137
    iget v0, p0, Landroidx/media3/common/util/y0$d;->c:I

    .line 139
    if-ne v3, v0, :cond_5

    .line 141
    iget v0, p0, Landroidx/media3/common/util/y0$d;->d:I

    .line 143
    if-ne v4, v0, :cond_5

    .line 145
    iget-wide v9, p0, Landroidx/media3/common/util/y0$d;->e:J

    .line 147
    cmp-long v0, v5, v9

    .line 149
    if-nez v0, :cond_5

    .line 151
    iget-wide v2, p0, Landroidx/media3/common/util/y0$d;->g:J

    .line 153
    sub-long/2addr v7, v2

    .line 154
    iget v0, p0, Landroidx/media3/common/util/y0$d;->a:I

    .line 156
    int-to-long v2, v0

    .line 157
    cmp-long v0, v7, v2

    .line 159
    if-ltz v0, :cond_4

    .line 161
    iget-object v0, p0, Landroidx/media3/common/util/y0$d;->h:Landroidx/media3/common/util/y0;

    .line 163
    invoke-static {v0}, Landroidx/media3/common/util/y0;->g(Landroidx/media3/common/util/y0;)Landroidx/media3/common/util/y0$b;

    .line 166
    move-result-object v0

    .line 167
    new-instance v2, Landroidx/media3/common/util/StuckPlayerException;

    .line 169
    iget v3, p0, Landroidx/media3/common/util/y0$d;->a:I

    .line 171
    invoke-direct {v2, v1, v3}, Landroidx/media3/common/util/StuckPlayerException;-><init>(II)V

    .line 174
    invoke-interface {v0, v2}, Landroidx/media3/common/util/y0$b;->D(Landroidx/media3/common/util/StuckPlayerException;)V

    .line 177
    :cond_4
    return-void

    .line 178
    :cond_5
    const/4 v0, 0x1

    .line 179
    iput-boolean v0, p0, Landroidx/media3/common/util/y0$d;->f:Z

    .line 181
    iput-wide v7, p0, Landroidx/media3/common/util/y0$d;->g:J

    .line 183
    iput-object v2, p0, Landroidx/media3/common/util/y0$d;->b:Ljava/lang/Object;

    .line 185
    iput v3, p0, Landroidx/media3/common/util/y0$d;->c:I

    .line 187
    iput v4, p0, Landroidx/media3/common/util/y0$d;->d:I

    .line 189
    iput-wide v5, p0, Landroidx/media3/common/util/y0$d;->e:J

    .line 191
    iget-object v0, p0, Landroidx/media3/common/util/y0$d;->h:Landroidx/media3/common/util/y0;

    .line 193
    invoke-static {v0}, Landroidx/media3/common/util/y0;->d(Landroidx/media3/common/util/y0;)Landroidx/media3/common/util/x;

    .line 196
    move-result-object v0

    .line 197
    invoke-interface {v0, v1}, Landroidx/media3/common/util/x;->p(I)V

    .line 200
    iget-object v0, p0, Landroidx/media3/common/util/y0$d;->h:Landroidx/media3/common/util/y0;

    .line 202
    invoke-static {v0}, Landroidx/media3/common/util/y0;->d(Landroidx/media3/common/util/y0;)Landroidx/media3/common/util/x;

    .line 205
    move-result-object v0

    .line 206
    iget v2, p0, Landroidx/media3/common/util/y0$d;->a:I

    .line 208
    invoke-interface {v0, v1, v2}, Landroidx/media3/common/util/x;->a(II)Z

    .line 211
    return-void
.end method
