.class public abstract Landroidx/media3/exoplayer/audio/h1;
.super Landroidx/media3/exoplayer/b;
.source "DecoderAudioRenderer.java"

# interfaces
.implements Landroidx/media3/exoplayer/x3;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/audio/h1$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T::",
        "Landroidx/media3/decoder/d<",
        "Landroidx/media3/decoder/DecoderInputBuffer;",
        "+",
        "Landroidx/media3/decoder/h;",
        "+",
        "Landroidx/media3/decoder/DecoderException;",
        ">;>",
        "Landroidx/media3/exoplayer/b;",
        "Landroidx/media3/exoplayer/x3;"
    }
.end annotation


# static fields
.field private static final A2:I = 0x1

.field private static final B2:I = 0x2

.field private static final C2:I = 0xa

.field private static final y2:Ljava/lang/String;

.field private static final z2:I


# instance fields
.field private A:Landroidx/media3/decoder/d;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field private B:Landroidx/media3/decoder/DecoderInputBuffer;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private C:Landroidx/media3/decoder/h;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private D:Landroidx/media3/exoplayer/drm/DrmSession;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private E:Landroidx/media3/exoplayer/drm/DrmSession;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private F:I

.field private G:Z

.field private H:Z

.field private I:J

.field private L:Z

.field private M:Z

.field private Q:Z

.field private Q1:Z

.field private X:J

.field private final Y:[J

.field private Z:I

.field private p0:Z

.field private p1:Z

.field private p2:J

.field private final s:Landroidx/media3/exoplayer/audio/f0$a;

.field private final t:Landroidx/media3/exoplayer/audio/AudioSink;

.field private final u:Landroidx/media3/decoder/DecoderInputBuffer;

.field private v:Landroidx/media3/exoplayer/e;

.field private w:Landroidx/media3/common/m0;

.field private w2:J

.field private x:I

.field private x2:J

.field private y:I

.field private z:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "DecoderAudioRenderer"

    sput-object v0, Landroidx/media3/exoplayer/audio/h1;->y2:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .prologue
    const/4 v0, 0x0

    .line 1
    new-array v0, v0, [Landroidx/media3/common/audio/AudioProcessor;

    const/4 v1, 0x0

    .line 2
    invoke-direct {p0, v1, v1, v1, v0}, Landroidx/media3/exoplayer/audio/h1;-><init>(Landroid/os/Handler;Landroidx/media3/exoplayer/audio/f0;Landroidx/media3/exoplayer/audio/e;[Landroidx/media3/common/audio/AudioProcessor;)V

    return-void
.end method

.method public constructor <init>(Landroid/os/Handler;Landroidx/media3/exoplayer/audio/f0;Landroidx/media3/exoplayer/audio/AudioSink;)V
    .locals 2
    .param p1    # Landroid/os/Handler;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p2    # Landroidx/media3/exoplayer/audio/f0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    const/4 v0, 0x1

    .line 10
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/b;-><init>(I)V

    .line 11
    new-instance v1, Landroidx/media3/exoplayer/audio/f0$a;

    invoke-direct {v1, p1, p2}, Landroidx/media3/exoplayer/audio/f0$a;-><init>(Landroid/os/Handler;Landroidx/media3/exoplayer/audio/f0;)V

    iput-object v1, p0, Landroidx/media3/exoplayer/audio/h1;->s:Landroidx/media3/exoplayer/audio/f0$a;

    .line 12
    iput-object p3, p0, Landroidx/media3/exoplayer/audio/h1;->t:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 13
    invoke-static {}, Landroidx/media3/decoder/DecoderInputBuffer;->t()Landroidx/media3/decoder/DecoderInputBuffer;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/audio/h1;->u:Landroidx/media3/decoder/DecoderInputBuffer;

    const/4 p1, 0x0

    .line 14
    iput p1, p0, Landroidx/media3/exoplayer/audio/h1;->F:I

    .line 15
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/h1;->H:Z

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 16
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/audio/h1;->O0(J)V

    const/16 p3, 0xa

    .line 17
    new-array p3, p3, [J

    iput-object p3, p0, Landroidx/media3/exoplayer/audio/h1;->Y:[J

    .line 18
    iput-wide p1, p0, Landroidx/media3/exoplayer/audio/h1;->p2:J

    .line 19
    iput-wide p1, p0, Landroidx/media3/exoplayer/audio/h1;->w2:J

    .line 20
    iput-wide p1, p0, Landroidx/media3/exoplayer/audio/h1;->x2:J

    return-void
.end method

.method public varargs constructor <init>(Landroid/os/Handler;Landroidx/media3/exoplayer/audio/f0;Landroidx/media3/exoplayer/audio/e;[Landroidx/media3/common/audio/AudioProcessor;)V
    .locals 2
    .param p1    # Landroid/os/Handler;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p2    # Landroidx/media3/exoplayer/audio/f0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 4
    new-instance v0, Landroidx/media3/exoplayer/audio/o1$g;

    invoke-direct {v0}, Landroidx/media3/exoplayer/audio/o1$g;-><init>()V

    sget-object v1, Landroidx/media3/exoplayer/audio/e;->i:Landroidx/media3/exoplayer/audio/e;

    .line 5
    invoke-static {p3, v1}, Lcom/google/common/base/b0;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Landroidx/media3/exoplayer/audio/e;

    .line 6
    invoke-virtual {v0, p3}, Landroidx/media3/exoplayer/audio/o1$g;->h(Landroidx/media3/exoplayer/audio/e;)Landroidx/media3/exoplayer/audio/o1$g;

    .line 7
    invoke-virtual {v0, p4}, Landroidx/media3/exoplayer/audio/o1$g;->l([Landroidx/media3/common/audio/AudioProcessor;)Landroidx/media3/exoplayer/audio/o1$g;

    .line 8
    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/o1$g;->g()Landroidx/media3/exoplayer/audio/o1;

    move-result-object p3

    .line 9
    invoke-direct {p0, p1, p2, p3}, Landroidx/media3/exoplayer/audio/h1;-><init>(Landroid/os/Handler;Landroidx/media3/exoplayer/audio/f0;Landroidx/media3/exoplayer/audio/AudioSink;)V

    return-void
.end method

.method public varargs constructor <init>(Landroid/os/Handler;Landroidx/media3/exoplayer/audio/f0;[Landroidx/media3/common/audio/AudioProcessor;)V
    .locals 1
    .param p1    # Landroid/os/Handler;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p2    # Landroidx/media3/exoplayer/audio/f0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, p1, p2, v0, p3}, Landroidx/media3/exoplayer/audio/h1;-><init>(Landroid/os/Handler;Landroidx/media3/exoplayer/audio/f0;Landroidx/media3/exoplayer/audio/e;[Landroidx/media3/common/audio/AudioProcessor;)V

    return-void
.end method

.method private A0()Z
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;,
            Landroidx/media3/decoder/DecoderException;,
            Landroidx/media3/exoplayer/audio/AudioSink$ConfigurationException;,
            Landroidx/media3/exoplayer/audio/AudioSink$InitializationException;,
            Landroidx/media3/exoplayer/audio/AudioSink$WriteException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->C:Landroidx/media3/decoder/h;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_2

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->A:Landroidx/media3/decoder/d;

    .line 8
    invoke-interface {v0}, Landroidx/media3/decoder/d;->a()Ljava/lang/Object;

    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroidx/media3/decoder/h;

    .line 14
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->C:Landroidx/media3/decoder/h;

    .line 16
    if-nez v0, :cond_0

    .line 18
    return v1

    .line 19
    :cond_0
    iget v0, v0, Landroidx/media3/decoder/e;->c:I

    .line 21
    if-lez v0, :cond_1

    .line 23
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/h1;->v:Landroidx/media3/exoplayer/e;

    .line 25
    iget v3, v2, Landroidx/media3/exoplayer/e;->f:I

    .line 27
    add-int/2addr v3, v0

    .line 28
    iput v3, v2, Landroidx/media3/exoplayer/e;->f:I

    .line 30
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->t:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 32
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioSink;->F()V

    .line 35
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->C:Landroidx/media3/decoder/h;

    .line 37
    invoke-virtual {v0}, Landroidx/media3/decoder/a;->k()Z

    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_2

    .line 43
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/h1;->L0()V

    .line 46
    :cond_2
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->C:Landroidx/media3/decoder/h;

    .line 48
    invoke-virtual {v0}, Landroidx/media3/decoder/a;->j()Z

    .line 51
    move-result v0

    .line 52
    const/4 v2, 0x0

    .line 53
    const/4 v3, 0x1

    .line 54
    if-eqz v0, :cond_4

    .line 56
    iget v0, p0, Landroidx/media3/exoplayer/audio/h1;->F:I

    .line 58
    const/4 v4, 0x2

    .line 59
    if-ne v0, v4, :cond_3

    .line 61
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/h1;->M0()V

    .line 64
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/h1;->H0()V

    .line 67
    iput-boolean v3, p0, Landroidx/media3/exoplayer/audio/h1;->H:Z

    .line 69
    return v1

    .line 70
    :cond_3
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->C:Landroidx/media3/decoder/h;

    .line 72
    invoke-virtual {v0}, Landroidx/media3/decoder/h;->p()V

    .line 75
    iput-object v2, p0, Landroidx/media3/exoplayer/audio/h1;->C:Landroidx/media3/decoder/h;

    .line 77
    :try_start_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/h1;->K0()V
    :try_end_0
    .catch Landroidx/media3/exoplayer/audio/AudioSink$WriteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 80
    return v1

    .line 81
    :catch_0
    move-exception v0

    .line 82
    iget-object v1, v0, Landroidx/media3/exoplayer/audio/AudioSink$WriteException;->c:Landroidx/media3/common/m0;

    .line 84
    iget-boolean v2, v0, Landroidx/media3/exoplayer/audio/AudioSink$WriteException;->b:Z

    .line 86
    const/16 v3, 0x138a

    .line 88
    invoke-virtual {p0, v0, v1, v2, v3}, Landroidx/media3/exoplayer/b;->U(Ljava/lang/Throwable;Landroidx/media3/common/m0;ZI)Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 91
    move-result-object v0

    .line 92
    throw v0

    .line 93
    :cond_4
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 98
    iput-wide v4, p0, Landroidx/media3/exoplayer/audio/h1;->x2:J

    .line 100
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/h1;->H:Z

    .line 102
    if-eqz v0, :cond_5

    .line 104
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->A:Landroidx/media3/decoder/d;

    .line 106
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/audio/h1;->E0(Landroidx/media3/decoder/d;)Landroidx/media3/common/m0;

    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {v0}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 113
    move-result-object v0

    .line 114
    iget v4, p0, Landroidx/media3/exoplayer/audio/h1;->x:I

    .line 116
    invoke-virtual {v0, v4}, Landroidx/media3/common/m0$b;->e0(I)Landroidx/media3/common/m0$b;

    .line 119
    iget v4, p0, Landroidx/media3/exoplayer/audio/h1;->y:I

    .line 121
    invoke-virtual {v0, v4}, Landroidx/media3/common/m0$b;->f0(I)Landroidx/media3/common/m0$b;

    .line 124
    iget-object v4, p0, Landroidx/media3/exoplayer/audio/h1;->w:Landroidx/media3/common/m0;

    .line 126
    iget-object v4, v4, Landroidx/media3/common/m0;->l:Landroidx/media3/common/g1;

    .line 128
    invoke-virtual {v0, v4}, Landroidx/media3/common/m0$b;->s0(Landroidx/media3/common/g1;)Landroidx/media3/common/m0$b;

    .line 131
    iget-object v4, p0, Landroidx/media3/exoplayer/audio/h1;->w:Landroidx/media3/common/m0;

    .line 133
    iget-object v4, v4, Landroidx/media3/common/m0;->m:Ljava/lang/Object;

    .line 135
    invoke-virtual {v0, v4}, Landroidx/media3/common/m0$b;->a0(Ljava/lang/Object;)Landroidx/media3/common/m0$b;

    .line 138
    iget-object v4, p0, Landroidx/media3/exoplayer/audio/h1;->w:Landroidx/media3/common/m0;

    .line 140
    iget-object v4, v4, Landroidx/media3/common/m0;->a:Ljava/lang/String;

    .line 142
    invoke-virtual {v0, v4}, Landroidx/media3/common/m0$b;->k0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 145
    iget-object v4, p0, Landroidx/media3/exoplayer/audio/h1;->w:Landroidx/media3/common/m0;

    .line 147
    iget-object v4, v4, Landroidx/media3/common/m0;->b:Ljava/lang/String;

    .line 149
    invoke-virtual {v0, v4}, Landroidx/media3/common/m0$b;->m0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 152
    iget-object v4, p0, Landroidx/media3/exoplayer/audio/h1;->w:Landroidx/media3/common/m0;

    .line 154
    iget-object v4, v4, Landroidx/media3/common/m0;->c:Ljava/util/List;

    .line 156
    invoke-virtual {v0, v4}, Landroidx/media3/common/m0$b;->n0(Ljava/util/List;)Landroidx/media3/common/m0$b;

    .line 159
    iget-object v4, p0, Landroidx/media3/exoplayer/audio/h1;->w:Landroidx/media3/common/m0;

    .line 161
    iget-object v4, v4, Landroidx/media3/common/m0;->d:Ljava/lang/String;

    .line 163
    invoke-virtual {v0, v4}, Landroidx/media3/common/m0$b;->o0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 166
    iget-object v4, p0, Landroidx/media3/exoplayer/audio/h1;->w:Landroidx/media3/common/m0;

    .line 168
    iget v4, v4, Landroidx/media3/common/m0;->e:I

    .line 170
    invoke-virtual {v0, v4}, Landroidx/media3/common/m0$b;->C0(I)Landroidx/media3/common/m0$b;

    .line 173
    iget-object v4, p0, Landroidx/media3/exoplayer/audio/h1;->w:Landroidx/media3/common/m0;

    .line 175
    iget v4, v4, Landroidx/media3/common/m0;->f:I

    .line 177
    invoke-virtual {v0, v4}, Landroidx/media3/common/m0$b;->y0(I)Landroidx/media3/common/m0$b;

    .line 180
    invoke-virtual {v0}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 183
    move-result-object v0

    .line 184
    iget-object v4, p0, Landroidx/media3/exoplayer/audio/h1;->t:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 186
    invoke-interface {v4, v0, v1, v2}, Landroidx/media3/exoplayer/audio/AudioSink;->u(Landroidx/media3/common/m0;I[I)V

    .line 189
    iput-boolean v1, p0, Landroidx/media3/exoplayer/audio/h1;->H:Z

    .line 191
    :cond_5
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->t:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 193
    iget-object v4, p0, Landroidx/media3/exoplayer/audio/h1;->C:Landroidx/media3/decoder/h;

    .line 195
    iget-object v5, v4, Landroidx/media3/decoder/h;->f:Ljava/nio/ByteBuffer;

    .line 197
    iget-wide v6, v4, Landroidx/media3/decoder/e;->b:J

    .line 199
    invoke-interface {v0, v5, v6, v7, v3}, Landroidx/media3/exoplayer/audio/AudioSink;->B(Ljava/nio/ByteBuffer;JI)Z

    .line 202
    move-result v0

    .line 203
    if-eqz v0, :cond_6

    .line 205
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->v:Landroidx/media3/exoplayer/e;

    .line 207
    iget v1, v0, Landroidx/media3/exoplayer/e;->e:I

    .line 209
    add-int/2addr v1, v3

    .line 210
    iput v1, v0, Landroidx/media3/exoplayer/e;->e:I

    .line 212
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->C:Landroidx/media3/decoder/h;

    .line 214
    invoke-virtual {v0}, Landroidx/media3/decoder/h;->p()V

    .line 217
    iput-object v2, p0, Landroidx/media3/exoplayer/audio/h1;->C:Landroidx/media3/decoder/h;

    .line 219
    return v3

    .line 220
    :cond_6
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->C:Landroidx/media3/decoder/h;

    .line 222
    iget-wide v2, v0, Landroidx/media3/decoder/e;->b:J

    .line 224
    iput-wide v2, p0, Landroidx/media3/exoplayer/audio/h1;->x2:J

    .line 226
    return v1
.end method

.method private B0()Z
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/decoder/DecoderException;,
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->A:Landroidx/media3/decoder/d;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_a

    .line 6
    iget v2, p0, Landroidx/media3/exoplayer/audio/h1;->F:I

    .line 8
    const/4 v3, 0x2

    .line 9
    if-eq v2, v3, :cond_a

    .line 11
    iget-boolean v2, p0, Landroidx/media3/exoplayer/audio/h1;->M:Z

    .line 13
    if-eqz v2, :cond_0

    .line 15
    goto/16 :goto_0

    .line 17
    :cond_0
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/h1;->B:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 19
    if-nez v2, :cond_1

    .line 21
    invoke-interface {v0}, Landroidx/media3/decoder/d;->d()Ljava/lang/Object;

    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroidx/media3/decoder/DecoderInputBuffer;

    .line 27
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->B:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 29
    if-nez v0, :cond_1

    .line 31
    goto/16 :goto_0

    .line 33
    :cond_1
    iget v0, p0, Landroidx/media3/exoplayer/audio/h1;->F:I

    .line 35
    const/4 v2, 0x0

    .line 36
    const/4 v4, 0x1

    .line 37
    if-ne v0, v4, :cond_2

    .line 39
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->B:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 41
    const/4 v4, 0x4

    .line 42
    invoke-virtual {v0, v4}, Landroidx/media3/decoder/a;->o(I)V

    .line 45
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->A:Landroidx/media3/decoder/d;

    .line 47
    iget-object v4, p0, Landroidx/media3/exoplayer/audio/h1;->B:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 49
    invoke-interface {v0, v4}, Landroidx/media3/decoder/d;->b(Ljava/lang/Object;)V

    .line 52
    iput-object v2, p0, Landroidx/media3/exoplayer/audio/h1;->B:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 54
    iput v3, p0, Landroidx/media3/exoplayer/audio/h1;->F:I

    .line 56
    return v1

    .line 57
    :cond_2
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->X()Landroidx/media3/exoplayer/s3;

    .line 60
    move-result-object v0

    .line 61
    iget-object v3, p0, Landroidx/media3/exoplayer/audio/h1;->B:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 63
    invoke-virtual {p0, v0, v3, v1}, Landroidx/media3/exoplayer/b;->r0(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;I)I

    .line 66
    move-result v3

    .line 67
    const/4 v5, -0x5

    .line 68
    if-eq v3, v5, :cond_9

    .line 70
    const/4 v0, -0x4

    .line 71
    if-eq v3, v0, :cond_4

    .line 73
    const/4 v0, -0x3

    .line 74
    if-ne v3, v0, :cond_3

    .line 76
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->i()Z

    .line 79
    move-result v0

    .line 80
    if-eqz v0, :cond_a

    .line 82
    iget-wide v2, p0, Landroidx/media3/exoplayer/audio/h1;->p2:J

    .line 84
    iput-wide v2, p0, Landroidx/media3/exoplayer/audio/h1;->w2:J

    .line 86
    return v1

    .line 87
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 89
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 92
    throw v0

    .line 93
    :cond_4
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->B:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 95
    invoke-virtual {v0}, Landroidx/media3/decoder/a;->j()Z

    .line 98
    move-result v0

    .line 99
    if-eqz v0, :cond_5

    .line 101
    iput-boolean v4, p0, Landroidx/media3/exoplayer/audio/h1;->M:Z

    .line 103
    iget-wide v3, p0, Landroidx/media3/exoplayer/audio/h1;->p2:J

    .line 105
    iput-wide v3, p0, Landroidx/media3/exoplayer/audio/h1;->w2:J

    .line 107
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->A:Landroidx/media3/decoder/d;

    .line 109
    iget-object v3, p0, Landroidx/media3/exoplayer/audio/h1;->B:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 111
    invoke-interface {v0, v3}, Landroidx/media3/decoder/d;->b(Ljava/lang/Object;)V

    .line 114
    iput-object v2, p0, Landroidx/media3/exoplayer/audio/h1;->B:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 116
    return v1

    .line 117
    :cond_5
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/h1;->z:Z

    .line 119
    if-nez v0, :cond_6

    .line 121
    iput-boolean v4, p0, Landroidx/media3/exoplayer/audio/h1;->z:Z

    .line 123
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->B:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 125
    const/high16 v1, 0x8000000

    .line 127
    invoke-virtual {v0, v1}, Landroidx/media3/decoder/a;->e(I)V

    .line 130
    :cond_6
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->B:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 132
    iget-wide v0, v0, Landroidx/media3/decoder/DecoderInputBuffer;->f:J

    .line 134
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/h1;->p2:J

    .line 136
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->i()Z

    .line 139
    move-result v0

    .line 140
    if-nez v0, :cond_7

    .line 142
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->B:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 144
    invoke-virtual {v0}, Landroidx/media3/decoder/a;->m()Z

    .line 147
    move-result v0

    .line 148
    if-eqz v0, :cond_8

    .line 150
    :cond_7
    iget-wide v0, p0, Landroidx/media3/exoplayer/audio/h1;->p2:J

    .line 152
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/h1;->w2:J

    .line 154
    :cond_8
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->B:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 156
    invoke-virtual {v0}, Landroidx/media3/decoder/DecoderInputBuffer;->r()V

    .line 159
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->B:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 161
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/h1;->w:Landroidx/media3/common/m0;

    .line 163
    iput-object v1, v0, Landroidx/media3/decoder/DecoderInputBuffer;->b:Landroidx/media3/common/m0;

    .line 165
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/h1;->A:Landroidx/media3/decoder/d;

    .line 167
    invoke-interface {v1, v0}, Landroidx/media3/decoder/d;->b(Ljava/lang/Object;)V

    .line 170
    iput-boolean v4, p0, Landroidx/media3/exoplayer/audio/h1;->G:Z

    .line 172
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->v:Landroidx/media3/exoplayer/e;

    .line 174
    iget v1, v0, Landroidx/media3/exoplayer/e;->c:I

    .line 176
    add-int/2addr v1, v4

    .line 177
    iput v1, v0, Landroidx/media3/exoplayer/e;->c:I

    .line 179
    iput-object v2, p0, Landroidx/media3/exoplayer/audio/h1;->B:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 181
    return v4

    .line 182
    :cond_9
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/audio/h1;->I0(Landroidx/media3/exoplayer/s3;)V

    .line 185
    return v4

    .line 186
    :cond_a
    :goto_0
    return v1
.end method

.method private C0()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/audio/h1;->F:I

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/h1;->M0()V

    .line 8
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/h1;->H0()V

    .line 11
    return-void

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->B:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 15
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/h1;->C:Landroidx/media3/decoder/h;

    .line 17
    if-eqz v1, :cond_1

    .line 19
    invoke-virtual {v1}, Landroidx/media3/decoder/h;->p()V

    .line 22
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->C:Landroidx/media3/decoder/h;

    .line 24
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->A:Landroidx/media3/decoder/d;

    .line 26
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    invoke-interface {v0}, Landroidx/media3/decoder/d;->flush()V

    .line 32
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->Z()J

    .line 35
    move-result-wide v1

    .line 36
    invoke-interface {v0, v1, v2}, Landroidx/media3/decoder/d;->c(J)V

    .line 39
    const/4 v0, 0x0

    .line 40
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/h1;->G:Z

    .line 42
    return-void
.end method

.method private H0()V
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->A:Landroidx/media3/decoder/d;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->E:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 8
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/audio/h1;->N0(Landroidx/media3/exoplayer/drm/DrmSession;)V

    .line 11
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->D:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 13
    if-eqz v0, :cond_2

    .line 15
    invoke-interface {v0}, Landroidx/media3/exoplayer/drm/DrmSession;->c()Landroidx/media3/decoder/b;

    .line 18
    move-result-object v0

    .line 19
    if-nez v0, :cond_3

    .line 21
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/h1;->D:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 23
    invoke-interface {v1}, Landroidx/media3/exoplayer/drm/DrmSession;->getError()Landroidx/media3/exoplayer/drm/DrmSession$DrmSessionException;

    .line 26
    move-result-object v1

    .line 27
    if-eqz v1, :cond_1

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    :goto_0
    return-void

    .line 31
    :cond_2
    const/4 v0, 0x0

    .line 32
    :cond_3
    :goto_1
    const/16 v1, 0xfa1

    .line 34
    :try_start_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 37
    move-result-wide v2

    .line 38
    const-string v4, "createAudioDecoder"

    .line 40
    invoke-static {v4}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 43
    iget-object v4, p0, Landroidx/media3/exoplayer/audio/h1;->w:Landroidx/media3/common/m0;

    .line 45
    invoke-virtual {p0, v4, v0}, Landroidx/media3/exoplayer/audio/h1;->z0(Landroidx/media3/common/m0;Landroidx/media3/decoder/b;)Landroidx/media3/decoder/d;

    .line 48
    move-result-object v0

    .line 49
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->A:Landroidx/media3/decoder/d;

    .line 51
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->Z()J

    .line 54
    move-result-wide v4

    .line 55
    invoke-interface {v0, v4, v5}, Landroidx/media3/decoder/d;->c(J)V

    .line 58
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 61
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 64
    move-result-wide v8

    .line 65
    iget-object v6, p0, Landroidx/media3/exoplayer/audio/h1;->s:Landroidx/media3/exoplayer/audio/f0$a;

    .line 67
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->A:Landroidx/media3/decoder/d;

    .line 69
    invoke-interface {v0}, Landroidx/media3/decoder/d;->getName()Ljava/lang/String;

    .line 72
    move-result-object v7

    .line 73
    sub-long v10, v8, v2

    .line 75
    invoke-virtual/range {v6 .. v11}, Landroidx/media3/exoplayer/audio/f0$a;->u(Ljava/lang/String;JJ)V

    .line 78
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->v:Landroidx/media3/exoplayer/e;

    .line 80
    iget v2, v0, Landroidx/media3/exoplayer/e;->a:I

    .line 82
    add-int/lit8 v2, v2, 0x1

    .line 84
    iput v2, v0, Landroidx/media3/exoplayer/e;->a:I
    :try_end_0
    .catch Landroidx/media3/decoder/DecoderException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_0

    .line 86
    return-void

    .line 87
    :catch_0
    move-exception v0

    .line 88
    goto :goto_2

    .line 89
    :catch_1
    move-exception v0

    .line 90
    goto :goto_3

    .line 91
    :goto_2
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/h1;->w:Landroidx/media3/common/m0;

    .line 93
    invoke-virtual {p0, v0, v2, v1}, Landroidx/media3/exoplayer/b;->T(Ljava/lang/Throwable;Landroidx/media3/common/m0;I)Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 96
    move-result-object v0

    .line 97
    throw v0

    .line 98
    :goto_3
    const-string v2, "DecoderAudioRenderer"

    .line 100
    const-string v3, "Audio codec error"

    .line 102
    invoke-static {v2, v3, v0}, Landroidx/media3/common/util/c0;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 105
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/h1;->s:Landroidx/media3/exoplayer/audio/f0$a;

    .line 107
    invoke-virtual {v2, v0}, Landroidx/media3/exoplayer/audio/f0$a;->o(Ljava/lang/Exception;)V

    .line 110
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/h1;->w:Landroidx/media3/common/m0;

    .line 112
    invoke-virtual {p0, v0, v2, v1}, Landroidx/media3/exoplayer/b;->T(Ljava/lang/Throwable;Landroidx/media3/common/m0;I)Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 115
    move-result-object v0

    .line 116
    throw v0
.end method

.method private I0(Landroidx/media3/exoplayer/s3;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v3, p1, Landroidx/media3/exoplayer/s3;->b:Landroidx/media3/common/m0;

    .line 3
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iget-object p1, p1, Landroidx/media3/exoplayer/s3;->a:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 8
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/h1;->P0(Landroidx/media3/exoplayer/drm/DrmSession;)V

    .line 11
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/h1;->w:Landroidx/media3/common/m0;

    .line 13
    iput-object v3, p0, Landroidx/media3/exoplayer/audio/h1;->w:Landroidx/media3/common/m0;

    .line 15
    iget p1, v3, Landroidx/media3/common/m0;->K:I

    .line 17
    iput p1, p0, Landroidx/media3/exoplayer/audio/h1;->x:I

    .line 19
    iget p1, v3, Landroidx/media3/common/m0;->L:I

    .line 21
    iput p1, p0, Landroidx/media3/exoplayer/audio/h1;->y:I

    .line 23
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/h1;->A:Landroidx/media3/decoder/d;

    .line 25
    if-nez p1, :cond_0

    .line 27
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/h1;->H0()V

    .line 30
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/h1;->s:Landroidx/media3/exoplayer/audio/f0$a;

    .line 32
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->w:Landroidx/media3/common/m0;

    .line 34
    const/4 v1, 0x0

    .line 35
    invoke-virtual {p1, v0, v1}, Landroidx/media3/exoplayer/audio/f0$a;->y(Landroidx/media3/common/m0;Landroidx/media3/exoplayer/f;)V

    .line 38
    return-void

    .line 39
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->E:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 41
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/h1;->D:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 43
    if-eq v0, v1, :cond_1

    .line 45
    new-instance v0, Landroidx/media3/exoplayer/f;

    .line 47
    invoke-interface {p1}, Landroidx/media3/decoder/d;->getName()Ljava/lang/String;

    .line 50
    move-result-object v1

    .line 51
    const/4 v4, 0x0

    .line 52
    const/16 v5, 0x80

    .line 54
    invoke-direct/range {v0 .. v5}, Landroidx/media3/exoplayer/f;-><init>(Ljava/lang/String;Landroidx/media3/common/m0;Landroidx/media3/common/m0;II)V

    .line 57
    goto :goto_0

    .line 58
    :cond_1
    invoke-interface {p1}, Landroidx/media3/decoder/d;->getName()Ljava/lang/String;

    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p0, p1, v2, v3}, Landroidx/media3/exoplayer/audio/h1;->y0(Ljava/lang/String;Landroidx/media3/common/m0;Landroidx/media3/common/m0;)Landroidx/media3/exoplayer/f;

    .line 65
    move-result-object v0

    .line 66
    :goto_0
    iget p1, v0, Landroidx/media3/exoplayer/f;->d:I

    .line 68
    if-nez p1, :cond_3

    .line 70
    iget-boolean p1, p0, Landroidx/media3/exoplayer/audio/h1;->G:Z

    .line 72
    const/4 v1, 0x1

    .line 73
    if-eqz p1, :cond_2

    .line 75
    iput v1, p0, Landroidx/media3/exoplayer/audio/h1;->F:I

    .line 77
    goto :goto_1

    .line 78
    :cond_2
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/h1;->M0()V

    .line 81
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/h1;->H0()V

    .line 84
    iput-boolean v1, p0, Landroidx/media3/exoplayer/audio/h1;->H:Z

    .line 86
    :cond_3
    :goto_1
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/h1;->s:Landroidx/media3/exoplayer/audio/f0$a;

    .line 88
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/h1;->w:Landroidx/media3/common/m0;

    .line 90
    invoke-virtual {p1, v1, v0}, Landroidx/media3/exoplayer/audio/f0$a;->y(Landroidx/media3/common/m0;Landroidx/media3/exoplayer/f;)V

    .line 93
    return-void
.end method

.method private K0()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/audio/AudioSink$WriteException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/h1;->Q:Z

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->t:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 6
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioSink;->C()V

    .line 9
    iget-wide v0, p0, Landroidx/media3/exoplayer/audio/h1;->w2:J

    .line 11
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/h1;->x2:J

    .line 13
    return-void
.end method

.method private L0()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->t:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioSink;->F()V

    .line 6
    iget v0, p0, Landroidx/media3/exoplayer/audio/h1;->Z:I

    .line 8
    if-eqz v0, :cond_0

    .line 10
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->Y:[J

    .line 12
    const/4 v1, 0x0

    .line 13
    aget-wide v2, v0, v1

    .line 15
    invoke-direct {p0, v2, v3}, Landroidx/media3/exoplayer/audio/h1;->O0(J)V

    .line 18
    iget v0, p0, Landroidx/media3/exoplayer/audio/h1;->Z:I

    .line 20
    const/4 v2, 0x1

    .line 21
    sub-int/2addr v0, v2

    .line 22
    iput v0, p0, Landroidx/media3/exoplayer/audio/h1;->Z:I

    .line 24
    iget-object v3, p0, Landroidx/media3/exoplayer/audio/h1;->Y:[J

    .line 26
    invoke-static {v3, v2, v3, v1, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 29
    :cond_0
    return-void
.end method

.method private M0()V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->B:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 4
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->C:Landroidx/media3/decoder/h;

    .line 6
    const/4 v1, 0x0

    .line 7
    iput v1, p0, Landroidx/media3/exoplayer/audio/h1;->F:I

    .line 9
    iput-boolean v1, p0, Landroidx/media3/exoplayer/audio/h1;->G:Z

    .line 11
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 16
    iput-wide v1, p0, Landroidx/media3/exoplayer/audio/h1;->p2:J

    .line 18
    iput-wide v1, p0, Landroidx/media3/exoplayer/audio/h1;->w2:J

    .line 20
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/h1;->A:Landroidx/media3/decoder/d;

    .line 22
    if-eqz v1, :cond_0

    .line 24
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/h1;->v:Landroidx/media3/exoplayer/e;

    .line 26
    iget v3, v2, Landroidx/media3/exoplayer/e;->b:I

    .line 28
    add-int/lit8 v3, v3, 0x1

    .line 30
    iput v3, v2, Landroidx/media3/exoplayer/e;->b:I

    .line 32
    invoke-interface {v1}, Landroidx/media3/decoder/d;->release()V

    .line 35
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/h1;->s:Landroidx/media3/exoplayer/audio/f0$a;

    .line 37
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/h1;->A:Landroidx/media3/decoder/d;

    .line 39
    invoke-interface {v2}, Landroidx/media3/decoder/d;->getName()Ljava/lang/String;

    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/audio/f0$a;->v(Ljava/lang/String;)V

    .line 46
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->A:Landroidx/media3/decoder/d;

    .line 48
    :cond_0
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/audio/h1;->N0(Landroidx/media3/exoplayer/drm/DrmSession;)V

    .line 51
    return-void
.end method

.method private N0(Landroidx/media3/exoplayer/drm/DrmSession;)V
    .locals 1
    .param p1    # Landroidx/media3/exoplayer/drm/DrmSession;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->D:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 3
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/drm/DrmSession;->b(Landroidx/media3/exoplayer/drm/DrmSession;Landroidx/media3/exoplayer/drm/DrmSession;)V

    .line 6
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/h1;->D:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 8
    return-void
.end method

.method private O0(J)V
    .locals 2

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/exoplayer/audio/h1;->X:J

    .line 3
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    cmp-long v0, p1, v0

    .line 10
    if-eqz v0, :cond_0

    .line 12
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->t:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 14
    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/audio/AudioSink;->E(J)V

    .line 17
    :cond_0
    return-void
.end method

.method private P0(Landroidx/media3/exoplayer/drm/DrmSession;)V
    .locals 1
    .param p1    # Landroidx/media3/exoplayer/drm/DrmSession;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->E:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 3
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/drm/DrmSession;->b(Landroidx/media3/exoplayer/drm/DrmSession;Landroidx/media3/exoplayer/drm/DrmSession;)V

    .line 6
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/h1;->E:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 8
    return-void
.end method

.method private S0()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->t:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 3
    invoke-virtual {p0}, Landroidx/media3/exoplayer/audio/h1;->b()Z

    .line 6
    move-result v1

    .line 7
    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/audio/AudioSink;->D(Z)J

    .line 10
    move-result-wide v0

    .line 11
    const-wide/high16 v2, -0x8000000000000000L

    .line 13
    cmp-long v2, v0, v2

    .line 15
    if-eqz v2, :cond_1

    .line 17
    iget-boolean v2, p0, Landroidx/media3/exoplayer/audio/h1;->L:Z

    .line 19
    if-eqz v2, :cond_0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-wide v2, p0, Landroidx/media3/exoplayer/audio/h1;->I:J

    .line 24
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 27
    move-result-wide v0

    .line 28
    :goto_0
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/h1;->I:J

    .line 30
    const/4 v0, 0x0

    .line 31
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/h1;->L:Z

    .line 33
    :cond_1
    return-void
.end method

.method static synthetic u0(Landroidx/media3/exoplayer/audio/h1;Z)Z
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/audio/h1;->p0:Z

    .line 3
    return p1
.end method

.method static synthetic v0(Landroidx/media3/exoplayer/audio/h1;Z)Z
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/audio/h1;->p1:Z

    .line 3
    return p1
.end method

.method static synthetic w0(Landroidx/media3/exoplayer/audio/h1;)Landroidx/media3/exoplayer/audio/f0$a;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/h1;->s:Landroidx/media3/exoplayer/audio/f0$a;

    .line 3
    return-object p0
.end method

.method static synthetic x0(Landroidx/media3/exoplayer/audio/h1;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->l0()V

    .line 4
    return-void
.end method


# virtual methods
.method protected D0(Landroidx/media3/decoder/d;)[I
    .locals 0
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)[I"
        }
    .end annotation

    .annotation build Ly5/g;
    .end annotation

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method protected abstract E0(Landroidx/media3/decoder/d;)Landroidx/media3/common/m0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Landroidx/media3/common/m0;"
        }
    .end annotation

    .annotation build Ly5/g;
    .end annotation
.end method

.method protected final F0(Landroidx/media3/common/m0;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->t:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/AudioSink;->x(Landroidx/media3/common/m0;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method protected final G0()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->w:Landroidx/media3/common/m0;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->f0()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->C:Landroidx/media3/decoder/h;

    .line 13
    if-eqz v0, :cond_1

    .line 15
    :cond_0
    const/4 v0, 0x1

    .line 16
    return v0

    .line 17
    :cond_1
    const/4 v0, 0x0

    .line 18
    return v0
.end method

.method protected J0()V
    .locals 1
    .annotation build Landroidx/annotation/i;
    .end annotation

    .annotation build Ly5/g;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/h1;->L:Z

    .line 4
    return-void
.end method

.method public N(JJ)J
    .locals 6

    .prologue
    .line 1
    iget-object p3, p0, Landroidx/media3/exoplayer/audio/h1;->t:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 3
    invoke-interface {p3}, Landroidx/media3/exoplayer/audio/AudioSink;->z()Z

    .line 6
    move-result p3

    .line 7
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    if-eqz p3, :cond_0

    .line 14
    iget-wide p3, p0, Landroidx/media3/exoplayer/audio/h1;->x2:J

    .line 16
    cmp-long p3, p3, v0

    .line 18
    if-eqz p3, :cond_0

    .line 20
    const/4 p3, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p3, 0x0

    .line 23
    :goto_0
    iget-boolean p4, p0, Landroidx/media3/exoplayer/audio/h1;->Q1:Z

    .line 25
    const-wide/16 v2, 0x2710

    .line 27
    if-nez p4, :cond_3

    .line 29
    if-nez p3, :cond_2

    .line 31
    iget-boolean p1, p0, Landroidx/media3/exoplayer/audio/h1;->Q:Z

    .line 33
    if-eqz p1, :cond_1

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    return-wide v2

    .line 37
    :cond_2
    :goto_1
    const-wide/32 p1, 0xf4240

    .line 40
    return-wide p1

    .line 41
    :cond_3
    iget-object p4, p0, Landroidx/media3/exoplayer/audio/h1;->t:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 43
    invoke-interface {p4}, Landroidx/media3/exoplayer/audio/AudioSink;->p()J

    .line 46
    move-result-wide v4

    .line 47
    iget-boolean p4, p0, Landroidx/media3/exoplayer/audio/h1;->p1:Z

    .line 49
    if-eqz p4, :cond_6

    .line 51
    if-eqz p3, :cond_6

    .line 53
    cmp-long p3, v4, v0

    .line 55
    if-nez p3, :cond_4

    .line 57
    goto :goto_3

    .line 58
    :cond_4
    iget-wide p3, p0, Landroidx/media3/exoplayer/audio/h1;->x2:J

    .line 60
    sub-long/2addr p3, p1

    .line 61
    invoke-static {v4, v5, p3, p4}, Ljava/lang/Math;->min(JJ)J

    .line 64
    move-result-wide p1

    .line 65
    long-to-float p1, p1

    .line 66
    invoke-virtual {p0}, Landroidx/media3/exoplayer/audio/h1;->d()Landroidx/media3/common/l1;

    .line 69
    move-result-object p2

    .line 70
    if-eqz p2, :cond_5

    .line 72
    invoke-virtual {p0}, Landroidx/media3/exoplayer/audio/h1;->d()Landroidx/media3/common/l1;

    .line 75
    move-result-object p2

    .line 76
    iget p2, p2, Landroidx/media3/common/l1;->a:F

    .line 78
    goto :goto_2

    .line 79
    :cond_5
    const/high16 p2, 0x3f800000    # 1.0f

    .line 81
    :goto_2
    div-float/2addr p1, p2

    .line 82
    const/high16 p2, 0x40000000    # 2.0f

    .line 84
    div-float/2addr p1, p2

    .line 85
    float-to-long p1, p1

    .line 86
    invoke-static {v2, v3, p1, p2}, Ljava/lang/Math;->max(JJ)J

    .line 89
    move-result-wide p1

    .line 90
    return-wide p1

    .line 91
    :cond_6
    :goto_3
    return-wide v2
.end method

.method protected final Q0(Landroidx/media3/common/m0;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->t:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/AudioSink;->a(Landroidx/media3/common/m0;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method protected abstract R0(Landroidx/media3/common/m0;)I
    .annotation build Ly5/g;
    .end annotation
.end method

.method public final a(Landroidx/media3/common/m0;)I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 3
    invoke-static {v0}, Landroidx/media3/common/h1;->r(Ljava/lang/String;)Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 10
    invoke-static {v1, v1, v1, v1}, Landroidx/media3/exoplayer/i5;->l(IIII)I

    .line 13
    move-result p1

    .line 14
    return p1

    .line 15
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/audio/h1;->R0(Landroidx/media3/common/m0;)I

    .line 18
    move-result p1

    .line 19
    const/4 v0, 0x2

    .line 20
    if-gt p1, v0, :cond_1

    .line 22
    invoke-static {p1, v1, v1, v1}, Landroidx/media3/exoplayer/i5;->l(IIII)I

    .line 25
    move-result p1

    .line 26
    return p1

    .line 27
    :cond_1
    const/16 v0, 0x8

    .line 29
    const/16 v1, 0x20

    .line 31
    invoke-static {p1, v0, v1}, Landroidx/media3/exoplayer/i5;->w(III)I

    .line 34
    move-result p1

    .line 35
    return p1
.end method

.method public b()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/h1;->Q:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->t:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 7
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioSink;->b()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0
.end method

.method public c(Landroidx/media3/common/l1;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->t:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/AudioSink;->c(Landroidx/media3/common/l1;)V

    .line 6
    return-void
.end method

.method public d()Landroidx/media3/common/l1;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->t:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioSink;->d()Landroidx/media3/common/l1;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public f(JJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean p1, p0, Landroidx/media3/exoplayer/audio/h1;->Q:Z

    .line 3
    const/16 p2, 0x138a

    .line 5
    if-eqz p1, :cond_0

    .line 7
    :try_start_0
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/h1;->t:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 9
    invoke-interface {p1}, Landroidx/media3/exoplayer/audio/AudioSink;->C()V

    .line 12
    iget-wide p3, p0, Landroidx/media3/exoplayer/audio/h1;->w2:J

    .line 14
    iput-wide p3, p0, Landroidx/media3/exoplayer/audio/h1;->x2:J
    :try_end_0
    .catch Landroidx/media3/exoplayer/audio/AudioSink$WriteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    return-void

    .line 17
    :catch_0
    move-exception p1

    .line 18
    iget-object p3, p1, Landroidx/media3/exoplayer/audio/AudioSink$WriteException;->c:Landroidx/media3/common/m0;

    .line 20
    iget-boolean p4, p1, Landroidx/media3/exoplayer/audio/AudioSink$WriteException;->b:Z

    .line 22
    invoke-virtual {p0, p1, p3, p4, p2}, Landroidx/media3/exoplayer/b;->U(Ljava/lang/Throwable;Landroidx/media3/common/m0;ZI)Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 25
    move-result-object p1

    .line 26
    throw p1

    .line 27
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/h1;->w:Landroidx/media3/common/m0;

    .line 29
    if-nez p1, :cond_2

    .line 31
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->X()Landroidx/media3/exoplayer/s3;

    .line 34
    move-result-object p1

    .line 35
    iget-object p3, p0, Landroidx/media3/exoplayer/audio/h1;->u:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 37
    invoke-virtual {p3}, Landroidx/media3/decoder/DecoderInputBuffer;->f()V

    .line 40
    iget-object p3, p0, Landroidx/media3/exoplayer/audio/h1;->u:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 42
    const/4 p4, 0x2

    .line 43
    invoke-virtual {p0, p1, p3, p4}, Landroidx/media3/exoplayer/b;->r0(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;I)I

    .line 46
    move-result p3

    .line 47
    const/4 p4, -0x5

    .line 48
    if-ne p3, p4, :cond_1

    .line 50
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/h1;->I0(Landroidx/media3/exoplayer/s3;)V

    .line 53
    goto :goto_0

    .line 54
    :cond_1
    const/4 p1, -0x4

    .line 55
    if-ne p3, p1, :cond_5

    .line 57
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/h1;->u:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 59
    invoke-virtual {p1}, Landroidx/media3/decoder/a;->j()Z

    .line 62
    move-result p1

    .line 63
    invoke-static {p1}, Lcom/google/common/base/j0;->g0(Z)V

    .line 66
    const/4 p1, 0x1

    .line 67
    iput-boolean p1, p0, Landroidx/media3/exoplayer/audio/h1;->M:Z

    .line 69
    :try_start_1
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/h1;->K0()V
    :try_end_1
    .catch Landroidx/media3/exoplayer/audio/AudioSink$WriteException; {:try_start_1 .. :try_end_1} :catch_1

    .line 72
    return-void

    .line 73
    :catch_1
    move-exception p1

    .line 74
    const/4 p3, 0x0

    .line 75
    invoke-virtual {p0, p1, p3, p2}, Landroidx/media3/exoplayer/b;->T(Ljava/lang/Throwable;Landroidx/media3/common/m0;I)Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 78
    move-result-object p1

    .line 79
    throw p1

    .line 80
    :cond_2
    :goto_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/h1;->H0()V

    .line 83
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/h1;->A:Landroidx/media3/decoder/d;

    .line 85
    if-eqz p1, :cond_5

    .line 87
    const/16 p1, 0x1389

    .line 89
    :try_start_2
    const-string p3, "drainAndFeed"

    .line 91
    invoke-static {p3}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 94
    :goto_1
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/h1;->A0()Z

    .line 97
    move-result p3

    .line 98
    if-eqz p3, :cond_3

    .line 100
    goto :goto_1

    .line 101
    :cond_3
    :goto_2
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/h1;->B0()Z

    .line 104
    move-result p3

    .line 105
    if-eqz p3, :cond_4

    .line 107
    goto :goto_2

    .line 108
    :cond_4
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_2
    .catch Landroidx/media3/decoder/DecoderException; {:try_start_2 .. :try_end_2} :catch_5
    .catch Landroidx/media3/exoplayer/audio/AudioSink$ConfigurationException; {:try_start_2 .. :try_end_2} :catch_4
    .catch Landroidx/media3/exoplayer/audio/AudioSink$InitializationException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Landroidx/media3/exoplayer/audio/AudioSink$WriteException; {:try_start_2 .. :try_end_2} :catch_2

    .line 111
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/h1;->v:Landroidx/media3/exoplayer/e;

    .line 113
    monitor-enter p1

    .line 114
    monitor-exit p1

    .line 115
    return-void

    .line 116
    :catch_2
    move-exception p1

    .line 117
    goto :goto_3

    .line 118
    :catch_3
    move-exception p2

    .line 119
    goto :goto_4

    .line 120
    :catch_4
    move-exception p2

    .line 121
    goto :goto_5

    .line 122
    :catch_5
    move-exception p1

    .line 123
    goto :goto_6

    .line 124
    :goto_3
    iget-object p3, p1, Landroidx/media3/exoplayer/audio/AudioSink$WriteException;->c:Landroidx/media3/common/m0;

    .line 126
    iget-boolean p4, p1, Landroidx/media3/exoplayer/audio/AudioSink$WriteException;->b:Z

    .line 128
    invoke-virtual {p0, p1, p3, p4, p2}, Landroidx/media3/exoplayer/b;->U(Ljava/lang/Throwable;Landroidx/media3/common/m0;ZI)Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 131
    move-result-object p1

    .line 132
    throw p1

    .line 133
    :goto_4
    iget-object p3, p2, Landroidx/media3/exoplayer/audio/AudioSink$InitializationException;->c:Landroidx/media3/common/m0;

    .line 135
    iget-boolean p4, p2, Landroidx/media3/exoplayer/audio/AudioSink$InitializationException;->b:Z

    .line 137
    invoke-virtual {p0, p2, p3, p4, p1}, Landroidx/media3/exoplayer/b;->U(Ljava/lang/Throwable;Landroidx/media3/common/m0;ZI)Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 140
    move-result-object p1

    .line 141
    throw p1

    .line 142
    :goto_5
    iget-object p3, p2, Landroidx/media3/exoplayer/audio/AudioSink$ConfigurationException;->a:Landroidx/media3/common/m0;

    .line 144
    invoke-virtual {p0, p2, p3, p1}, Landroidx/media3/exoplayer/b;->T(Ljava/lang/Throwable;Landroidx/media3/common/m0;I)Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 147
    move-result-object p1

    .line 148
    throw p1

    .line 149
    :goto_6
    const-string p2, "DecoderAudioRenderer"

    .line 151
    const-string p3, "Audio codec error"

    .line 153
    invoke-static {p2, p3, p1}, Landroidx/media3/common/util/c0;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 156
    iget-object p2, p0, Landroidx/media3/exoplayer/audio/h1;->s:Landroidx/media3/exoplayer/audio/f0$a;

    .line 158
    invoke-virtual {p2, p1}, Landroidx/media3/exoplayer/audio/f0$a;->o(Ljava/lang/Exception;)V

    .line 161
    iget-object p2, p0, Landroidx/media3/exoplayer/audio/h1;->w:Landroidx/media3/common/m0;

    .line 163
    const/16 p3, 0xfa3

    .line 165
    invoke-virtual {p0, p1, p2, p3}, Landroidx/media3/exoplayer/b;->T(Ljava/lang/Throwable;Landroidx/media3/common/m0;I)Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 168
    move-result-object p1

    .line 169
    throw p1

    .line 170
    :cond_5
    return-void
.end method

.method protected g0()V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->w:Landroidx/media3/common/m0;

    .line 4
    const/4 v1, 0x1

    .line 5
    iput-boolean v1, p0, Landroidx/media3/exoplayer/audio/h1;->H:Z

    .line 7
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    invoke-direct {p0, v1, v2}, Landroidx/media3/exoplayer/audio/h1;->O0(J)V

    .line 15
    const/4 v3, 0x0

    .line 16
    iput-boolean v3, p0, Landroidx/media3/exoplayer/audio/h1;->p0:Z

    .line 18
    iput-boolean v3, p0, Landroidx/media3/exoplayer/audio/h1;->p1:Z

    .line 20
    iput-wide v1, p0, Landroidx/media3/exoplayer/audio/h1;->x2:J

    .line 22
    :try_start_0
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/audio/h1;->P0(Landroidx/media3/exoplayer/drm/DrmSession;)V

    .line 25
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/h1;->M0()V

    .line 28
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->t:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 30
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioSink;->reset()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->s:Landroidx/media3/exoplayer/audio/f0$a;

    .line 35
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/h1;->v:Landroidx/media3/exoplayer/e;

    .line 37
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/audio/f0$a;->w(Landroidx/media3/exoplayer/e;)V

    .line 40
    return-void

    .line 41
    :catchall_0
    move-exception v0

    .line 42
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/h1;->s:Landroidx/media3/exoplayer/audio/f0$a;

    .line 44
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/h1;->v:Landroidx/media3/exoplayer/e;

    .line 46
    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/audio/f0$a;->w(Landroidx/media3/exoplayer/e;)V

    .line 49
    throw v0
.end method

.method protected h0(ZZ)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance p1, Landroidx/media3/exoplayer/e;

    .line 3
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/h1;->v:Landroidx/media3/exoplayer/e;

    .line 8
    iget-object p2, p0, Landroidx/media3/exoplayer/audio/h1;->s:Landroidx/media3/exoplayer/audio/f0$a;

    .line 10
    invoke-virtual {p2, p1}, Landroidx/media3/exoplayer/audio/f0$a;->x(Landroidx/media3/exoplayer/e;)V

    .line 13
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->W()Landroidx/media3/exoplayer/k5;

    .line 16
    move-result-object p1

    .line 17
    iget-boolean p1, p1, Landroidx/media3/exoplayer/k5;->b:Z

    .line 19
    if-eqz p1, :cond_0

    .line 21
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/h1;->t:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 23
    invoke-interface {p1}, Landroidx/media3/exoplayer/audio/AudioSink;->v()V

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/h1;->t:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 29
    invoke-interface {p1}, Landroidx/media3/exoplayer/audio/AudioSink;->s()V

    .line 32
    :goto_0
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/h1;->t:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 34
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->b0()Landroidx/media3/exoplayer/analytics/j4;

    .line 37
    move-result-object p2

    .line 38
    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/audio/AudioSink;->e(Landroidx/media3/exoplayer/analytics/j4;)V

    .line 41
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/h1;->t:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 43
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->V()Landroidx/media3/common/util/k;

    .line 46
    move-result-object p2

    .line 47
    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/audio/AudioSink;->h(Landroidx/media3/common/util/k;)V

    .line 50
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/h1;->t:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 52
    new-instance p2, Landroidx/media3/exoplayer/audio/h1$b;

    .line 54
    const/4 v0, 0x0

    .line 55
    invoke-direct {p2, p0, v0}, Landroidx/media3/exoplayer/audio/h1$b;-><init>(Landroidx/media3/exoplayer/audio/h1;Landroidx/media3/exoplayer/audio/h1$a;)V

    .line 58
    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/audio/AudioSink;->q(Landroidx/media3/exoplayer/audio/AudioSink$b;)V

    .line 61
    return-void
.end method

.method public isReady()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->t:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioSink;->z()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public j()J
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->getState()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/h1;->S0()V

    .line 11
    :cond_0
    iget-wide v0, p0, Landroidx/media3/exoplayer/audio/h1;->I:J

    .line 13
    return-wide v0
.end method

.method protected j0(JZZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object p3, p0, Landroidx/media3/exoplayer/audio/h1;->t:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 3
    invoke-interface {p3}, Landroidx/media3/exoplayer/audio/AudioSink;->flush()V

    .line 6
    iput-wide p1, p0, Landroidx/media3/exoplayer/audio/h1;->I:J

    .line 8
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 13
    iput-wide p1, p0, Landroidx/media3/exoplayer/audio/h1;->x2:J

    .line 15
    const/4 p1, 0x0

    .line 16
    iput-boolean p1, p0, Landroidx/media3/exoplayer/audio/h1;->p0:Z

    .line 18
    iput-boolean p1, p0, Landroidx/media3/exoplayer/audio/h1;->p1:Z

    .line 20
    const/4 p2, 0x1

    .line 21
    iput-boolean p2, p0, Landroidx/media3/exoplayer/audio/h1;->L:Z

    .line 23
    iput-boolean p1, p0, Landroidx/media3/exoplayer/audio/h1;->M:Z

    .line 25
    iput-boolean p1, p0, Landroidx/media3/exoplayer/audio/h1;->Q:Z

    .line 27
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/h1;->A:Landroidx/media3/decoder/d;

    .line 29
    if-eqz p1, :cond_0

    .line 31
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/h1;->C0()V

    .line 34
    :cond_0
    return-void
.end method

.method public n()Z
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/h1;->p0:Z

    .line 3
    const/4 v1, 0x0

    .line 4
    iput-boolean v1, p0, Landroidx/media3/exoplayer/audio/h1;->p0:Z

    .line 6
    return v0
.end method

.method protected n0()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->t:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioSink;->play()V

    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/h1;->Q1:Z

    .line 9
    return-void
.end method

.method public o(ILjava/lang/Object;)V
    .locals 1
    .param p2    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    if-eq p1, v0, :cond_7

    .line 4
    const/4 v0, 0x3

    .line 5
    if-eq p1, v0, :cond_6

    .line 7
    const/4 v0, 0x6

    .line 8
    if-eq p1, v0, :cond_5

    .line 10
    const/16 v0, 0xc

    .line 12
    if-eq p1, v0, :cond_4

    .line 14
    const/16 v0, 0x9

    .line 16
    if-eq p1, v0, :cond_3

    .line 18
    const/16 v0, 0xa

    .line 20
    if-eq p1, v0, :cond_2

    .line 22
    const/16 v0, 0x13

    .line 24
    if-eq p1, v0, :cond_1

    .line 26
    const/16 v0, 0x14

    .line 28
    if-eq p1, v0, :cond_0

    .line 30
    return-void

    .line 31
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/h1;->t:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 33
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    check-cast p2, Landroidx/media3/exoplayer/audio/AudioOutputProvider;

    .line 38
    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/audio/AudioSink;->A(Landroidx/media3/exoplayer/audio/AudioOutputProvider;)V

    .line 41
    return-void

    .line 42
    :cond_1
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/h1;->t:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 44
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    check-cast p2, Ljava/lang/Integer;

    .line 49
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 52
    move-result p2

    .line 53
    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/audio/AudioSink;->j(I)V

    .line 56
    return-void

    .line 57
    :cond_2
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/h1;->t:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 59
    check-cast p2, Ljava/lang/Integer;

    .line 61
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 64
    move-result p2

    .line 65
    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/audio/AudioSink;->o(I)V

    .line 68
    return-void

    .line 69
    :cond_3
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/h1;->t:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 71
    check-cast p2, Ljava/lang/Boolean;

    .line 73
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 76
    move-result p2

    .line 77
    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/audio/AudioSink;->t(Z)V

    .line 80
    return-void

    .line 81
    :cond_4
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/h1;->t:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 83
    check-cast p2, Landroid/media/AudioDeviceInfo;

    .line 85
    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/audio/AudioSink;->i(Landroid/media/AudioDeviceInfo;)V

    .line 88
    return-void

    .line 89
    :cond_5
    check-cast p2, Landroidx/media3/common/m;

    .line 91
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/h1;->t:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 93
    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/audio/AudioSink;->n(Landroidx/media3/common/m;)V

    .line 96
    return-void

    .line 97
    :cond_6
    check-cast p2, Landroidx/media3/common/h;

    .line 99
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/h1;->t:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 101
    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/audio/AudioSink;->l(Landroidx/media3/common/h;)V

    .line 104
    return-void

    .line 105
    :cond_7
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/h1;->t:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 107
    check-cast p2, Ljava/lang/Float;

    .line 109
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 112
    move-result p2

    .line 113
    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/audio/AudioSink;->g(F)V

    .line 116
    return-void
.end method

.method protected o0()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/h1;->S0()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h1;->t:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 6
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioSink;->pause()V

    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/h1;->Q1:Z

    .line 12
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/h1;->p1:Z

    .line 14
    return-void
.end method

.method protected p0([Landroidx/media3/common/m0;JJLandroidx/media3/exoplayer/source/s0$b;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Landroidx/media3/exoplayer/audio/h1;->z:Z

    .line 4
    iget-wide p1, p0, Landroidx/media3/exoplayer/audio/h1;->X:J

    .line 6
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 11
    cmp-long p1, p1, v0

    .line 13
    if-nez p1, :cond_0

    .line 15
    invoke-direct {p0, p4, p5}, Landroidx/media3/exoplayer/audio/h1;->O0(J)V

    .line 18
    return-void

    .line 19
    :cond_0
    iget p1, p0, Landroidx/media3/exoplayer/audio/h1;->Z:I

    .line 21
    iget-object p2, p0, Landroidx/media3/exoplayer/audio/h1;->Y:[J

    .line 23
    array-length p2, p2

    .line 24
    if-ne p1, p2, :cond_1

    .line 26
    new-instance p1, Ljava/lang/StringBuilder;

    .line 28
    const-string p2, "Too many stream changes, so dropping offset: "

    .line 30
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 33
    iget-object p2, p0, Landroidx/media3/exoplayer/audio/h1;->Y:[J

    .line 35
    iget p3, p0, Landroidx/media3/exoplayer/audio/h1;->Z:I

    .line 37
    add-int/lit8 p3, p3, -0x1

    .line 39
    aget-wide v0, p2, p3

    .line 41
    invoke-virtual {p1, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 44
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    move-result-object p1

    .line 48
    const-string p2, "DecoderAudioRenderer"

    .line 50
    invoke-static {p2, p1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 53
    goto :goto_0

    .line 54
    :cond_1
    add-int/lit8 p1, p1, 0x1

    .line 56
    iput p1, p0, Landroidx/media3/exoplayer/audio/h1;->Z:I

    .line 58
    :goto_0
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/h1;->Y:[J

    .line 60
    iget p2, p0, Landroidx/media3/exoplayer/audio/h1;->Z:I

    .line 62
    add-int/lit8 p2, p2, -0x1

    .line 64
    aput-wide p4, p1, p2

    .line 66
    return-void
.end method

.method protected y0(Ljava/lang/String;Landroidx/media3/common/m0;Landroidx/media3/common/m0;)Landroidx/media3/exoplayer/f;
    .locals 6
    .annotation build Ly5/g;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/f;

    .line 3
    const/4 v4, 0x0

    .line 4
    const/4 v5, 0x1

    .line 5
    move-object v1, p1

    .line 6
    move-object v2, p2

    .line 7
    move-object v3, p3

    .line 8
    invoke-direct/range {v0 .. v5}, Landroidx/media3/exoplayer/f;-><init>(Ljava/lang/String;Landroidx/media3/common/m0;Landroidx/media3/common/m0;II)V

    .line 11
    return-object v0
.end method

.method public z()Landroidx/media3/exoplayer/x3;
    .locals 0
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method protected abstract z0(Landroidx/media3/common/m0;Landroidx/media3/decoder/b;)Landroidx/media3/decoder/d;
    .param p2    # Landroidx/media3/decoder/b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/m0;",
            "Landroidx/media3/decoder/b;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/decoder/DecoderException;
        }
    .end annotation

    .annotation build Ly5/g;
    .end annotation
.end method
