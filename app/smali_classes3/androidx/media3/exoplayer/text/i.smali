.class public final Landroidx/media3/exoplayer/text/i;
.super Landroidx/media3/exoplayer/b;
.source "TextRenderer.java"

# interfaces
.implements Landroid/os/Handler$Callback;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# static fields
.field private static final X:Ljava/lang/String;

.field private static final Y:I = 0x0

.field private static final Z:I = 0x1

.field private static final p0:I = 0x2

.field private static final p1:I = 0x1


# instance fields
.field private A:Landroidx/media3/extractor/text/o;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private B:Landroidx/media3/extractor/text/o;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private C:I

.field private final D:Landroid/os/Handler;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final E:Landroidx/media3/exoplayer/text/h;

.field private final F:Landroidx/media3/exoplayer/s3;

.field private G:Z

.field private H:Z

.field private I:Landroidx/media3/common/m0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private L:J

.field private M:J

.field private Q:Z

.field private final s:Landroidx/media3/extractor/text/a;

.field private final t:Landroidx/media3/decoder/DecoderInputBuffer;

.field private u:Landroidx/media3/exoplayer/text/a;

.field private final v:Landroidx/media3/exoplayer/text/g;

.field private w:Z

.field private x:I

.field private y:Landroidx/media3/extractor/text/k;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private z:Landroidx/media3/extractor/text/n;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "TextRenderer"

    sput-object v0, Landroidx/media3/exoplayer/text/i;->X:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroidx/media3/exoplayer/text/h;Landroid/os/Looper;)V
    .locals 1
    .param p2    # Landroid/os/Looper;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/exoplayer/text/g;->a:Landroidx/media3/exoplayer/text/g;

    invoke-direct {p0, p1, p2, v0}, Landroidx/media3/exoplayer/text/i;-><init>(Landroidx/media3/exoplayer/text/h;Landroid/os/Looper;Landroidx/media3/exoplayer/text/g;)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/exoplayer/text/h;Landroid/os/Looper;Landroidx/media3/exoplayer/text/g;)V
    .locals 1
    .param p2    # Landroid/os/Looper;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    const/4 v0, 0x3

    .line 2
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/b;-><init>(I)V

    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/text/i;->E:Landroidx/media3/exoplayer/text/h;

    if-nez p2, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    .line 5
    :cond_0
    new-instance p1, Landroid/os/Handler;

    invoke-direct {p1, p2, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 6
    :goto_0
    iput-object p1, p0, Landroidx/media3/exoplayer/text/i;->D:Landroid/os/Handler;

    .line 7
    iput-object p3, p0, Landroidx/media3/exoplayer/text/i;->v:Landroidx/media3/exoplayer/text/g;

    .line 8
    new-instance p1, Landroidx/media3/extractor/text/a;

    .line 9
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 10
    iput-object p1, p0, Landroidx/media3/exoplayer/text/i;->s:Landroidx/media3/extractor/text/a;

    .line 11
    new-instance p1, Landroidx/media3/decoder/DecoderInputBuffer;

    const/4 p2, 0x1

    const/4 p3, 0x0

    .line 12
    invoke-direct {p1, p2, p3}, Landroidx/media3/decoder/DecoderInputBuffer;-><init>(II)V

    .line 13
    iput-object p1, p0, Landroidx/media3/exoplayer/text/i;->t:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 14
    new-instance p1, Landroidx/media3/exoplayer/s3;

    .line 15
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 16
    iput-object p1, p0, Landroidx/media3/exoplayer/text/i;->F:Landroidx/media3/exoplayer/s3;

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 17
    iput-wide p1, p0, Landroidx/media3/exoplayer/text/i;->M:J

    .line 18
    iput-wide p1, p0, Landroidx/media3/exoplayer/text/i;->L:J

    .line 19
    iput-boolean p3, p0, Landroidx/media3/exoplayer/text/i;->Q:Z

    return-void
.end method

.method private A0(Landroidx/media3/extractor/text/SubtitleDecoderException;)V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "Subtitle decoding failed. streamFormat="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/media3/exoplayer/text/i;->I:Landroidx/media3/common/m0;

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 16
    move-result-object v0

    .line 17
    const-string v1, "TextRenderer"

    .line 19
    invoke-static {v1, v0, p1}, Landroidx/media3/common/util/c0;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 22
    invoke-direct {p0}, Landroidx/media3/exoplayer/text/i;->v0()V

    .line 25
    invoke-direct {p0}, Landroidx/media3/exoplayer/text/i;->K0()V

    .line 28
    return-void
.end method

.method private static B0(Landroidx/media3/extractor/text/j;J)Z
    .locals 4
    .param p0    # Landroidx/media3/extractor/text/j;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    invoke-interface {p0}, Landroidx/media3/extractor/text/j;->b()I

    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 9
    invoke-interface {p0}, Landroidx/media3/extractor/text/j;->b()I

    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    sub-int/2addr v0, v1

    .line 15
    invoke-interface {p0, v0}, Landroidx/media3/extractor/text/j;->a(I)J

    .line 18
    move-result-wide v2

    .line 19
    cmp-long p0, v2, p1

    .line 21
    if-lez p0, :cond_0

    .line 23
    return v1

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
    return p0
.end method

.method private C0()V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/text/i;->w:Z

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/text/i;->v:Landroidx/media3/exoplayer/text/g;

    .line 6
    iget-object v1, p0, Landroidx/media3/exoplayer/text/i;->I:Landroidx/media3/common/m0;

    .line 8
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/text/g;->b(Landroidx/media3/common/m0;)Landroidx/media3/extractor/text/k;

    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Landroidx/media3/exoplayer/text/i;->y:Landroidx/media3/extractor/text/k;

    .line 17
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->Z()J

    .line 20
    move-result-wide v1

    .line 21
    invoke-interface {v0, v1, v2}, Landroidx/media3/decoder/d;->c(J)V

    .line 24
    return-void
.end method

.method private D0(Landroidx/media3/common/text/e;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/text/i;->E:Landroidx/media3/exoplayer/text/h;

    .line 3
    iget-object v1, p1, Landroidx/media3/common/text/e;->a:Lcom/google/common/collect/k6;

    .line 5
    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/text/h;->s(Ljava/util/List;)V

    .line 8
    iget-object v0, p0, Landroidx/media3/exoplayer/text/i;->E:Landroidx/media3/exoplayer/text/h;

    .line 10
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/text/h;->x(Landroidx/media3/common/text/e;)V

    .line 13
    return-void
.end method

.method private static E0(Landroidx/media3/common/m0;)Z
    .locals 1
    .annotation runtime Lmd/e;
    .end annotation

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 3
    const-string v0, "application/x-media3-cues"

    .line 5
    invoke-static {p0, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method private F0(J)Z
    .locals 7
    .annotation runtime Lxc/m;
        value = {
            "this.cuesResolver"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/text/i;->G:Z

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/text/i;->F:Landroidx/media3/exoplayer/s3;

    .line 9
    iget-object v2, p0, Landroidx/media3/exoplayer/text/i;->t:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 11
    invoke-virtual {p0, v0, v2, v1}, Landroidx/media3/exoplayer/b;->r0(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;I)I

    .line 14
    move-result v0

    .line 15
    const/4 v2, -0x4

    .line 16
    if-eq v0, v2, :cond_1

    .line 18
    :goto_0
    return v1

    .line 19
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/text/i;->t:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 21
    invoke-virtual {v0}, Landroidx/media3/decoder/a;->j()Z

    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_2

    .line 27
    const/4 p1, 0x1

    .line 28
    iput-boolean p1, p0, Landroidx/media3/exoplayer/text/i;->G:Z

    .line 30
    return v1

    .line 31
    :cond_2
    iget-object v0, p0, Landroidx/media3/exoplayer/text/i;->t:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 33
    invoke-virtual {v0}, Landroidx/media3/decoder/DecoderInputBuffer;->r()V

    .line 36
    iget-object v0, p0, Landroidx/media3/exoplayer/text/i;->t:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 38
    iget-object v0, v0, Landroidx/media3/decoder/DecoderInputBuffer;->d:Ljava/nio/ByteBuffer;

    .line 40
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    iget-object v1, p0, Landroidx/media3/exoplayer/text/i;->s:Landroidx/media3/extractor/text/a;

    .line 45
    iget-object v2, p0, Landroidx/media3/exoplayer/text/i;->t:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 47
    iget-wide v2, v2, Landroidx/media3/decoder/DecoderInputBuffer;->f:J

    .line 49
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->array()[B

    .line 52
    move-result-object v4

    .line 53
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->arrayOffset()I

    .line 56
    move-result v5

    .line 57
    invoke-virtual {v0}, Ljava/nio/Buffer;->limit()I

    .line 60
    move-result v6

    .line 61
    invoke-virtual/range {v1 .. v6}, Landroidx/media3/extractor/text/a;->a(J[BII)Landroidx/media3/extractor/text/d;

    .line 64
    move-result-object v0

    .line 65
    iget-object v1, p0, Landroidx/media3/exoplayer/text/i;->t:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 67
    invoke-virtual {v1}, Landroidx/media3/decoder/DecoderInputBuffer;->f()V

    .line 70
    iget-object v1, p0, Landroidx/media3/exoplayer/text/i;->u:Landroidx/media3/exoplayer/text/a;

    .line 72
    invoke-interface {v1, v0, p1, p2}, Landroidx/media3/exoplayer/text/a;->d(Landroidx/media3/extractor/text/d;J)Z

    .line 75
    move-result p1

    .line 76
    return p1
.end method

.method private G0()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/media3/exoplayer/text/i;->z:Landroidx/media3/extractor/text/n;

    .line 4
    const/4 v1, -0x1

    .line 5
    iput v1, p0, Landroidx/media3/exoplayer/text/i;->C:I

    .line 7
    iget-object v1, p0, Landroidx/media3/exoplayer/text/i;->A:Landroidx/media3/extractor/text/o;

    .line 9
    if-eqz v1, :cond_0

    .line 11
    invoke-virtual {v1}, Landroidx/media3/decoder/e;->p()V

    .line 14
    iput-object v0, p0, Landroidx/media3/exoplayer/text/i;->A:Landroidx/media3/extractor/text/o;

    .line 16
    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/text/i;->B:Landroidx/media3/extractor/text/o;

    .line 18
    if-eqz v1, :cond_1

    .line 20
    invoke-virtual {v1}, Landroidx/media3/decoder/e;->p()V

    .line 23
    iput-object v0, p0, Landroidx/media3/exoplayer/text/i;->B:Landroidx/media3/extractor/text/o;

    .line 25
    :cond_1
    return-void
.end method

.method private H0()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/text/i;->G0()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/text/i;->y:Landroidx/media3/extractor/text/k;

    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-interface {v0}, Landroidx/media3/decoder/d;->release()V

    .line 12
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, Landroidx/media3/exoplayer/text/i;->y:Landroidx/media3/extractor/text/k;

    .line 15
    const/4 v0, 0x0

    .line 16
    iput v0, p0, Landroidx/media3/exoplayer/text/i;->x:I

    .line 18
    return-void
.end method

.method private I0(J)V
    .locals 6
    .annotation runtime Lxc/m;
        value = {
            "this.cuesResolver"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/text/i;->F0(J)Z

    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/text/i;->u:Landroidx/media3/exoplayer/text/a;

    .line 7
    iget-wide v2, p0, Landroidx/media3/exoplayer/text/i;->L:J

    .line 9
    invoke-interface {v1, v2, v3}, Landroidx/media3/exoplayer/text/a;->b(J)J

    .line 12
    move-result-wide v1

    .line 13
    const-wide/high16 v3, -0x8000000000000000L

    .line 15
    cmp-long v3, v1, v3

    .line 17
    const/4 v4, 0x1

    .line 18
    if-nez v3, :cond_0

    .line 20
    iget-boolean v5, p0, Landroidx/media3/exoplayer/text/i;->G:Z

    .line 22
    if-eqz v5, :cond_0

    .line 24
    if-nez v0, :cond_0

    .line 26
    iput-boolean v4, p0, Landroidx/media3/exoplayer/text/i;->H:Z

    .line 28
    :cond_0
    if-eqz v3, :cond_1

    .line 30
    cmp-long v1, v1, p1

    .line 32
    if-gtz v1, :cond_1

    .line 34
    move v0, v4

    .line 35
    :cond_1
    if-eqz v0, :cond_2

    .line 37
    iget-object v0, p0, Landroidx/media3/exoplayer/text/i;->u:Landroidx/media3/exoplayer/text/a;

    .line 39
    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/text/a;->a(J)Lcom/google/common/collect/k6;

    .line 42
    move-result-object v0

    .line 43
    iget-object v1, p0, Landroidx/media3/exoplayer/text/i;->u:Landroidx/media3/exoplayer/text/a;

    .line 45
    invoke-interface {v1, p1, p2}, Landroidx/media3/exoplayer/text/a;->e(J)J

    .line 48
    move-result-wide v1

    .line 49
    new-instance v3, Landroidx/media3/common/text/e;

    .line 51
    invoke-direct {p0, v1, v2}, Landroidx/media3/exoplayer/text/i;->z0(J)J

    .line 54
    move-result-wide v4

    .line 55
    invoke-direct {v3, v0, v4, v5}, Landroidx/media3/common/text/e;-><init>(Ljava/util/List;J)V

    .line 58
    invoke-direct {p0, v3}, Landroidx/media3/exoplayer/text/i;->M0(Landroidx/media3/common/text/e;)V

    .line 61
    iget-object v0, p0, Landroidx/media3/exoplayer/text/i;->u:Landroidx/media3/exoplayer/text/a;

    .line 63
    invoke-interface {v0, v1, v2}, Landroidx/media3/exoplayer/text/a;->c(J)V

    .line 66
    :cond_2
    iput-wide p1, p0, Landroidx/media3/exoplayer/text/i;->L:J

    .line 68
    return-void
.end method

.method private J0(J)V
    .locals 10

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/exoplayer/text/i;->L:J

    .line 3
    iget-object v0, p0, Landroidx/media3/exoplayer/text/i;->B:Landroidx/media3/extractor/text/o;

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/text/i;->y:Landroidx/media3/extractor/text/k;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-interface {v0, p1, p2}, Landroidx/media3/extractor/text/k;->f(J)V

    .line 15
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/text/i;->y:Landroidx/media3/extractor/text/k;

    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    invoke-interface {v0}, Landroidx/media3/decoder/d;->a()Ljava/lang/Object;

    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Landroidx/media3/extractor/text/o;

    .line 26
    iput-object v0, p0, Landroidx/media3/exoplayer/text/i;->B:Landroidx/media3/extractor/text/o;
    :try_end_0
    .catch Landroidx/media3/extractor/text/SubtitleDecoderException; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    goto :goto_0

    .line 29
    :catch_0
    move-exception p1

    .line 30
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/text/i;->A0(Landroidx/media3/extractor/text/SubtitleDecoderException;)V

    .line 33
    return-void

    .line 34
    :cond_0
    :goto_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->getState()I

    .line 37
    move-result v0

    .line 38
    const/4 v1, 0x2

    .line 39
    if-eq v0, v1, :cond_1

    .line 41
    goto/16 :goto_7

    .line 43
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/text/i;->A:Landroidx/media3/extractor/text/o;

    .line 45
    const/4 v2, 0x0

    .line 46
    const/4 v3, 0x1

    .line 47
    if-eqz v0, :cond_2

    .line 49
    invoke-direct {p0}, Landroidx/media3/exoplayer/text/i;->y0()J

    .line 52
    move-result-wide v4

    .line 53
    move v0, v2

    .line 54
    :goto_1
    cmp-long v4, v4, p1

    .line 56
    if-gtz v4, :cond_3

    .line 58
    iget v0, p0, Landroidx/media3/exoplayer/text/i;->C:I

    .line 60
    add-int/2addr v0, v3

    .line 61
    iput v0, p0, Landroidx/media3/exoplayer/text/i;->C:I

    .line 63
    invoke-direct {p0}, Landroidx/media3/exoplayer/text/i;->y0()J

    .line 66
    move-result-wide v4

    .line 67
    move v0, v3

    .line 68
    goto :goto_1

    .line 69
    :cond_2
    move v0, v2

    .line 70
    :cond_3
    iget-object v4, p0, Landroidx/media3/exoplayer/text/i;->B:Landroidx/media3/extractor/text/o;

    .line 72
    const/4 v5, 0x0

    .line 73
    if-eqz v4, :cond_7

    .line 75
    invoke-virtual {v4}, Landroidx/media3/decoder/a;->j()Z

    .line 78
    move-result v6

    .line 79
    if-eqz v6, :cond_5

    .line 81
    if-nez v0, :cond_7

    .line 83
    invoke-direct {p0}, Landroidx/media3/exoplayer/text/i;->y0()J

    .line 86
    move-result-wide v6

    .line 87
    const-wide v8, 0x7fffffffffffffffL

    .line 92
    cmp-long v4, v6, v8

    .line 94
    if-nez v4, :cond_7

    .line 96
    iget v4, p0, Landroidx/media3/exoplayer/text/i;->x:I

    .line 98
    if-ne v4, v1, :cond_4

    .line 100
    invoke-direct {p0}, Landroidx/media3/exoplayer/text/i;->K0()V

    .line 103
    goto :goto_2

    .line 104
    :cond_4
    invoke-direct {p0}, Landroidx/media3/exoplayer/text/i;->G0()V

    .line 107
    iput-boolean v3, p0, Landroidx/media3/exoplayer/text/i;->H:Z

    .line 109
    goto :goto_2

    .line 110
    :cond_5
    iget-wide v6, v4, Landroidx/media3/decoder/e;->b:J

    .line 112
    cmp-long v6, v6, p1

    .line 114
    if-gtz v6, :cond_7

    .line 116
    iget-object v0, p0, Landroidx/media3/exoplayer/text/i;->A:Landroidx/media3/extractor/text/o;

    .line 118
    if-eqz v0, :cond_6

    .line 120
    invoke-virtual {v0}, Landroidx/media3/decoder/e;->p()V

    .line 123
    :cond_6
    invoke-virtual {v4, p1, p2}, Landroidx/media3/extractor/text/o;->c(J)I

    .line 126
    move-result v0

    .line 127
    iput v0, p0, Landroidx/media3/exoplayer/text/i;->C:I

    .line 129
    iput-object v4, p0, Landroidx/media3/exoplayer/text/i;->A:Landroidx/media3/extractor/text/o;

    .line 131
    iput-object v5, p0, Landroidx/media3/exoplayer/text/i;->B:Landroidx/media3/extractor/text/o;

    .line 133
    move v0, v3

    .line 134
    :cond_7
    :goto_2
    if-eqz v0, :cond_8

    .line 136
    iget-object v0, p0, Landroidx/media3/exoplayer/text/i;->A:Landroidx/media3/extractor/text/o;

    .line 138
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 141
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/text/i;->x0(J)J

    .line 144
    move-result-wide v6

    .line 145
    invoke-direct {p0, v6, v7}, Landroidx/media3/exoplayer/text/i;->z0(J)J

    .line 148
    move-result-wide v6

    .line 149
    new-instance v0, Landroidx/media3/common/text/e;

    .line 151
    iget-object v4, p0, Landroidx/media3/exoplayer/text/i;->A:Landroidx/media3/extractor/text/o;

    .line 153
    invoke-virtual {v4, p1, p2}, Landroidx/media3/extractor/text/o;->d(J)Ljava/util/List;

    .line 156
    move-result-object p1

    .line 157
    invoke-direct {v0, p1, v6, v7}, Landroidx/media3/common/text/e;-><init>(Ljava/util/List;J)V

    .line 160
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/text/i;->M0(Landroidx/media3/common/text/e;)V

    .line 163
    :cond_8
    iget p1, p0, Landroidx/media3/exoplayer/text/i;->x:I

    .line 165
    if-ne p1, v1, :cond_9

    .line 167
    goto/16 :goto_7

    .line 169
    :cond_9
    :goto_3
    :try_start_1
    iget-boolean p1, p0, Landroidx/media3/exoplayer/text/i;->G:Z

    .line 171
    if-nez p1, :cond_10

    .line 173
    iget-object p1, p0, Landroidx/media3/exoplayer/text/i;->z:Landroidx/media3/extractor/text/n;

    .line 175
    if-nez p1, :cond_b

    .line 177
    iget-object p1, p0, Landroidx/media3/exoplayer/text/i;->y:Landroidx/media3/extractor/text/k;

    .line 179
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 182
    invoke-interface {p1}, Landroidx/media3/decoder/d;->d()Ljava/lang/Object;

    .line 185
    move-result-object p1

    .line 186
    check-cast p1, Landroidx/media3/extractor/text/n;

    .line 188
    if-nez p1, :cond_a

    .line 190
    goto :goto_7

    .line 191
    :cond_a
    iput-object p1, p0, Landroidx/media3/exoplayer/text/i;->z:Landroidx/media3/extractor/text/n;

    .line 193
    goto :goto_4

    .line 194
    :catch_1
    move-exception p1

    .line 195
    goto :goto_6

    .line 196
    :cond_b
    :goto_4
    iget p2, p0, Landroidx/media3/exoplayer/text/i;->x:I

    .line 198
    if-ne p2, v3, :cond_c

    .line 200
    const/4 p2, 0x4

    .line 201
    invoke-virtual {p1, p2}, Landroidx/media3/decoder/a;->o(I)V

    .line 204
    iget-object p2, p0, Landroidx/media3/exoplayer/text/i;->y:Landroidx/media3/extractor/text/k;

    .line 206
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 209
    invoke-interface {p2, p1}, Landroidx/media3/decoder/d;->b(Ljava/lang/Object;)V

    .line 212
    iput-object v5, p0, Landroidx/media3/exoplayer/text/i;->z:Landroidx/media3/extractor/text/n;

    .line 214
    iput v1, p0, Landroidx/media3/exoplayer/text/i;->x:I

    .line 216
    return-void

    .line 217
    :cond_c
    iget-object p2, p0, Landroidx/media3/exoplayer/text/i;->F:Landroidx/media3/exoplayer/s3;

    .line 219
    invoke-virtual {p0, p2, p1, v2}, Landroidx/media3/exoplayer/b;->r0(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;I)I

    .line 222
    move-result p2

    .line 223
    const/4 v0, -0x4

    .line 224
    if-ne p2, v0, :cond_f

    .line 226
    invoke-virtual {p1}, Landroidx/media3/decoder/a;->j()Z

    .line 229
    move-result p2

    .line 230
    if-eqz p2, :cond_d

    .line 232
    iput-boolean v3, p0, Landroidx/media3/exoplayer/text/i;->G:Z

    .line 234
    iput-boolean v2, p0, Landroidx/media3/exoplayer/text/i;->w:Z

    .line 236
    goto :goto_5

    .line 237
    :cond_d
    iget-object p2, p0, Landroidx/media3/exoplayer/text/i;->F:Landroidx/media3/exoplayer/s3;

    .line 239
    iget-object p2, p2, Landroidx/media3/exoplayer/s3;->b:Landroidx/media3/common/m0;

    .line 241
    if-nez p2, :cond_e

    .line 243
    goto :goto_7

    .line 244
    :cond_e
    iget-wide v6, p2, Landroidx/media3/common/m0;->u:J

    .line 246
    iput-wide v6, p1, Landroidx/media3/extractor/text/n;->m:J

    .line 248
    invoke-virtual {p1}, Landroidx/media3/decoder/DecoderInputBuffer;->r()V

    .line 251
    iget-boolean p2, p0, Landroidx/media3/exoplayer/text/i;->w:Z

    .line 253
    invoke-virtual {p1}, Landroidx/media3/decoder/a;->l()Z

    .line 256
    move-result v0

    .line 257
    xor-int/2addr v0, v3

    .line 258
    and-int/2addr p2, v0

    .line 259
    iput-boolean p2, p0, Landroidx/media3/exoplayer/text/i;->w:Z

    .line 261
    :goto_5
    iget-boolean p2, p0, Landroidx/media3/exoplayer/text/i;->w:Z

    .line 263
    if-nez p2, :cond_9

    .line 265
    iget-object p2, p0, Landroidx/media3/exoplayer/text/i;->y:Landroidx/media3/extractor/text/k;

    .line 267
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 270
    invoke-interface {p2, p1}, Landroidx/media3/decoder/d;->b(Ljava/lang/Object;)V

    .line 273
    iput-object v5, p0, Landroidx/media3/exoplayer/text/i;->z:Landroidx/media3/extractor/text/n;
    :try_end_1
    .catch Landroidx/media3/extractor/text/SubtitleDecoderException; {:try_start_1 .. :try_end_1} :catch_1

    .line 275
    goto :goto_3

    .line 276
    :cond_f
    const/4 p1, -0x3

    .line 277
    if-ne p2, p1, :cond_9

    .line 279
    goto :goto_7

    .line 280
    :goto_6
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/text/i;->A0(Landroidx/media3/extractor/text/SubtitleDecoderException;)V

    .line 283
    :cond_10
    :goto_7
    return-void
.end method

.method private K0()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/text/i;->H0()V

    .line 4
    invoke-direct {p0}, Landroidx/media3/exoplayer/text/i;->C0()V

    .line 7
    return-void
.end method

.method private M0(Landroidx/media3/common/text/e;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/text/i;->D:Landroid/os/Handler;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 13
    return-void

    .line 14
    :cond_0
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/text/i;->D0(Landroidx/media3/common/text/e;)V

    .line 17
    return-void
.end method

.method private u0()V
    .locals 4
    .annotation runtime Lxc/m;
        value = {
            "streamFormat"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/text/i;->Q:Z

    .line 3
    if-nez v0, :cond_1

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/text/i;->I:Landroidx/media3/common/m0;

    .line 7
    iget-object v0, v0, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 9
    const-string v1, "application/cea-608"

    .line 11
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 17
    iget-object v0, p0, Landroidx/media3/exoplayer/text/i;->I:Landroidx/media3/common/m0;

    .line 19
    iget-object v0, v0, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 21
    const-string v1, "application/x-mp4-cea-608"

    .line 23
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_1

    .line 29
    iget-object v0, p0, Landroidx/media3/exoplayer/text/i;->I:Landroidx/media3/common/m0;

    .line 31
    iget-object v0, v0, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 33
    const-string v1, "application/cea-708"

    .line 35
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_0

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/4 v0, 0x0

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 45
    :goto_1
    iget-object v1, p0, Landroidx/media3/exoplayer/text/i;->I:Landroidx/media3/common/m0;

    .line 47
    iget-object v1, v1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 49
    const-string v2, "application/x-media3-cues"

    .line 51
    const-string v3, "Legacy decoding is disabled, can\'t handle %s samples (expected %s)."

    .line 53
    invoke-static {v0, v3, v1, v2}, Lcom/google/common/base/j0;->B0(ZLjava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 56
    return-void
.end method

.method private v0()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/text/e;

    .line 3
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    .line 6
    move-result-object v1

    .line 7
    iget-wide v2, p0, Landroidx/media3/exoplayer/text/i;->L:J

    .line 9
    invoke-direct {p0, v2, v3}, Landroidx/media3/exoplayer/text/i;->z0(J)J

    .line 12
    move-result-wide v2

    .line 13
    invoke-direct {v0, v1, v2, v3}, Landroidx/media3/common/text/e;-><init>(Ljava/util/List;J)V

    .line 16
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/text/i;->M0(Landroidx/media3/common/text/e;)V

    .line 19
    return-void
.end method

.method private x0(J)J
    .locals 1
    .annotation runtime Lmd/e;
    .end annotation

    .annotation runtime Lxc/m;
        value = {
            "subtitle"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/text/i;->A:Landroidx/media3/extractor/text/o;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/media3/extractor/text/o;->c(J)I

    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_2

    .line 9
    iget-object p2, p0, Landroidx/media3/exoplayer/text/i;->A:Landroidx/media3/extractor/text/o;

    .line 11
    invoke-virtual {p2}, Landroidx/media3/extractor/text/o;->b()I

    .line 14
    move-result p2

    .line 15
    if-nez p2, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p2, -0x1

    .line 19
    if-ne p1, p2, :cond_1

    .line 21
    iget-object p1, p0, Landroidx/media3/exoplayer/text/i;->A:Landroidx/media3/extractor/text/o;

    .line 23
    invoke-virtual {p1}, Landroidx/media3/extractor/text/o;->b()I

    .line 26
    move-result p2

    .line 27
    add-int/lit8 p2, p2, -0x1

    .line 29
    invoke-virtual {p1, p2}, Landroidx/media3/extractor/text/o;->a(I)J

    .line 32
    move-result-wide p1

    .line 33
    return-wide p1

    .line 34
    :cond_1
    iget-object p2, p0, Landroidx/media3/exoplayer/text/i;->A:Landroidx/media3/extractor/text/o;

    .line 36
    add-int/lit8 p1, p1, -0x1

    .line 38
    invoke-virtual {p2, p1}, Landroidx/media3/extractor/text/o;->a(I)J

    .line 41
    move-result-wide p1

    .line 42
    return-wide p1

    .line 43
    :cond_2
    :goto_0
    iget-object p1, p0, Landroidx/media3/exoplayer/text/i;->A:Landroidx/media3/extractor/text/o;

    .line 45
    iget-wide p1, p1, Landroidx/media3/decoder/e;->b:J

    .line 47
    return-wide p1
.end method

.method private y0()J
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/text/i;->C:I

    .line 3
    const/4 v1, -0x1

    .line 4
    const-wide v2, 0x7fffffffffffffffL

    .line 9
    if-ne v0, v1, :cond_0

    .line 11
    return-wide v2

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/text/i;->A:Landroidx/media3/extractor/text/o;

    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    iget v0, p0, Landroidx/media3/exoplayer/text/i;->C:I

    .line 19
    iget-object v1, p0, Landroidx/media3/exoplayer/text/i;->A:Landroidx/media3/extractor/text/o;

    .line 21
    invoke-virtual {v1}, Landroidx/media3/extractor/text/o;->b()I

    .line 24
    move-result v1

    .line 25
    if-lt v0, v1, :cond_1

    .line 27
    return-wide v2

    .line 28
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/text/i;->A:Landroidx/media3/extractor/text/o;

    .line 30
    iget v1, p0, Landroidx/media3/exoplayer/text/i;->C:I

    .line 32
    invoke-virtual {v0, v1}, Landroidx/media3/extractor/text/o;->a(I)J

    .line 35
    move-result-wide v0

    .line 36
    return-wide v0
.end method

.method private z0(J)J
    .locals 2
    .annotation runtime Lmd/e;
    .end annotation

    .prologue
    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    cmp-long v0, p1, v0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    const/4 v0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 16
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->d0()J

    .line 19
    move-result-wide v0

    .line 20
    sub-long/2addr p1, v0

    .line 21
    return-wide p1
.end method


# virtual methods
.method public L0(J)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->s()Z

    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 8
    iput-wide p1, p0, Landroidx/media3/exoplayer/text/i;->M:J

    .line 10
    return-void
.end method

.method public a(Landroidx/media3/common/m0;)I
    .locals 2

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/media3/exoplayer/text/i;->E0(Landroidx/media3/common/m0;)Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_2

    .line 8
    iget-object v0, p0, Landroidx/media3/exoplayer/text/i;->v:Landroidx/media3/exoplayer/text/g;

    .line 10
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/text/g;->a(Landroidx/media3/common/m0;)Z

    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object p1, p1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 19
    invoke-static {p1}, Landroidx/media3/common/h1;->v(Ljava/lang/String;)Z

    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_1

    .line 25
    const/4 p1, 0x1

    .line 26
    invoke-static {p1, v1, v1, v1}, Landroidx/media3/exoplayer/i5;->l(IIII)I

    .line 29
    move-result p1

    .line 30
    return p1

    .line 31
    :cond_1
    invoke-static {v1, v1, v1, v1}, Landroidx/media3/exoplayer/i5;->l(IIII)I

    .line 34
    move-result p1

    .line 35
    return p1

    .line 36
    :cond_2
    :goto_0
    iget p1, p1, Landroidx/media3/common/m0;->Q:I

    .line 38
    if-nez p1, :cond_3

    .line 40
    const/4 p1, 0x4

    .line 41
    goto :goto_1

    .line 42
    :cond_3
    const/4 p1, 0x2

    .line 43
    :goto_1
    invoke-static {p1, v1, v1, v1}, Landroidx/media3/exoplayer/i5;->l(IIII)I

    .line 46
    move-result p1

    .line 47
    return p1
.end method

.method public b()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/text/i;->H:Z

    .line 3
    return v0
.end method

.method public f(JJ)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->s()Z

    .line 4
    move-result p3

    .line 5
    if-eqz p3, :cond_0

    .line 7
    iget-wide p3, p0, Landroidx/media3/exoplayer/text/i;->M:J

    .line 9
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 14
    cmp-long v0, p3, v0

    .line 16
    if-eqz v0, :cond_0

    .line 18
    cmp-long p3, p1, p3

    .line 20
    if-ltz p3, :cond_0

    .line 22
    invoke-direct {p0}, Landroidx/media3/exoplayer/text/i;->G0()V

    .line 25
    const/4 p3, 0x1

    .line 26
    iput-boolean p3, p0, Landroidx/media3/exoplayer/text/i;->H:Z

    .line 28
    :cond_0
    iget-boolean p3, p0, Landroidx/media3/exoplayer/text/i;->H:Z

    .line 30
    if-eqz p3, :cond_1

    .line 32
    return-void

    .line 33
    :cond_1
    iget-object p3, p0, Landroidx/media3/exoplayer/text/i;->I:Landroidx/media3/common/m0;

    .line 35
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    iget-object p3, p3, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 40
    const-string p4, "application/x-media3-cues"

    .line 42
    invoke-static {p3, p4}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 45
    move-result p3

    .line 46
    if-eqz p3, :cond_2

    .line 48
    iget-object p3, p0, Landroidx/media3/exoplayer/text/i;->u:Landroidx/media3/exoplayer/text/a;

    .line 50
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/text/i;->I0(J)V

    .line 56
    return-void

    .line 57
    :cond_2
    invoke-direct {p0}, Landroidx/media3/exoplayer/text/i;->u0()V

    .line 60
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/text/i;->J0(J)V

    .line 63
    return-void
.end method

.method protected g0()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/media3/exoplayer/text/i;->I:Landroidx/media3/common/m0;

    .line 4
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 9
    iput-wide v0, p0, Landroidx/media3/exoplayer/text/i;->M:J

    .line 11
    invoke-direct {p0}, Landroidx/media3/exoplayer/text/i;->v0()V

    .line 14
    iput-wide v0, p0, Landroidx/media3/exoplayer/text/i;->L:J

    .line 16
    iget-object v0, p0, Landroidx/media3/exoplayer/text/i;->y:Landroidx/media3/extractor/text/k;

    .line 18
    if-eqz v0, :cond_0

    .line 20
    invoke-direct {p0}, Landroidx/media3/exoplayer/text/i;->H0()V

    .line 23
    :cond_0
    return-void
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "TextRenderer"

    .line 3
    return-object v0
.end method

.method public handleMessage(Landroid/os/Message;)Z
    .locals 2

    .prologue
    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 8
    check-cast p1, Landroidx/media3/common/text/e;

    .line 10
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/text/i;->D0(Landroidx/media3/common/text/e;)V

    .line 13
    return v1

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 16
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 19
    throw p1
.end method

.method public isReady()Z
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/text/i;->I:Landroidx/media3/common/m0;

    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    iget-object v0, v0, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 12
    const-string v2, "application/x-media3-cues"

    .line 14
    invoke-static {v0, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    move-result v0

    .line 18
    const/4 v2, 0x0

    .line 19
    if-eqz v0, :cond_2

    .line 21
    iget-object v0, p0, Landroidx/media3/exoplayer/text/i;->u:Landroidx/media3/exoplayer/text/a;

    .line 23
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    iget-wide v3, p0, Landroidx/media3/exoplayer/text/i;->L:J

    .line 28
    invoke-interface {v0, v3, v4}, Landroidx/media3/exoplayer/text/a;->b(J)J

    .line 31
    move-result-wide v3

    .line 32
    const-wide/high16 v5, -0x8000000000000000L

    .line 34
    cmp-long v0, v3, v5

    .line 36
    if-eqz v0, :cond_1

    .line 38
    return v1

    .line 39
    :cond_1
    :try_start_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->K()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    return v1

    .line 43
    :catch_0
    return v2

    .line 44
    :cond_2
    iget-boolean v0, p0, Landroidx/media3/exoplayer/text/i;->H:Z

    .line 46
    if-nez v0, :cond_4

    .line 48
    iget-boolean v0, p0, Landroidx/media3/exoplayer/text/i;->G:Z

    .line 50
    if-eqz v0, :cond_3

    .line 52
    iget-object v0, p0, Landroidx/media3/exoplayer/text/i;->A:Landroidx/media3/extractor/text/o;

    .line 54
    iget-wide v3, p0, Landroidx/media3/exoplayer/text/i;->L:J

    .line 56
    invoke-static {v0, v3, v4}, Landroidx/media3/exoplayer/text/i;->B0(Landroidx/media3/extractor/text/j;J)Z

    .line 59
    move-result v0

    .line 60
    if-nez v0, :cond_3

    .line 62
    iget-object v0, p0, Landroidx/media3/exoplayer/text/i;->B:Landroidx/media3/extractor/text/o;

    .line 64
    iget-wide v3, p0, Landroidx/media3/exoplayer/text/i;->L:J

    .line 66
    invoke-static {v0, v3, v4}, Landroidx/media3/exoplayer/text/i;->B0(Landroidx/media3/extractor/text/j;J)Z

    .line 69
    move-result v0

    .line 70
    if-nez v0, :cond_3

    .line 72
    iget-object v0, p0, Landroidx/media3/exoplayer/text/i;->z:Landroidx/media3/extractor/text/n;

    .line 74
    if-nez v0, :cond_4

    .line 76
    :cond_3
    return v1

    .line 77
    :cond_4
    return v2
.end method

.method protected j0(JZZ)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/exoplayer/text/i;->L:J

    .line 3
    iget-object p1, p0, Landroidx/media3/exoplayer/text/i;->u:Landroidx/media3/exoplayer/text/a;

    .line 5
    if-eqz p1, :cond_0

    .line 7
    invoke-interface {p1}, Landroidx/media3/exoplayer/text/a;->clear()V

    .line 10
    :cond_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/text/i;->v0()V

    .line 13
    const/4 p1, 0x0

    .line 14
    iput-boolean p1, p0, Landroidx/media3/exoplayer/text/i;->G:Z

    .line 16
    iput-boolean p1, p0, Landroidx/media3/exoplayer/text/i;->H:Z

    .line 18
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 23
    iput-wide p1, p0, Landroidx/media3/exoplayer/text/i;->M:J

    .line 25
    iget-object p1, p0, Landroidx/media3/exoplayer/text/i;->I:Landroidx/media3/common/m0;

    .line 27
    if-eqz p1, :cond_2

    .line 29
    invoke-static {p1}, Landroidx/media3/exoplayer/text/i;->E0(Landroidx/media3/common/m0;)Z

    .line 32
    move-result p1

    .line 33
    if-nez p1, :cond_2

    .line 35
    iget p1, p0, Landroidx/media3/exoplayer/text/i;->x:I

    .line 37
    if-eqz p1, :cond_1

    .line 39
    invoke-direct {p0}, Landroidx/media3/exoplayer/text/i;->K0()V

    .line 42
    return-void

    .line 43
    :cond_1
    invoke-direct {p0}, Landroidx/media3/exoplayer/text/i;->G0()V

    .line 46
    iget-object p1, p0, Landroidx/media3/exoplayer/text/i;->y:Landroidx/media3/extractor/text/k;

    .line 48
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    invoke-interface {p1}, Landroidx/media3/decoder/d;->flush()V

    .line 54
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->Z()J

    .line 57
    move-result-wide p2

    .line 58
    invoke-interface {p1, p2, p3}, Landroidx/media3/decoder/d;->c(J)V

    .line 61
    :cond_2
    return-void
.end method

.method protected p0([Landroidx/media3/common/m0;JJLandroidx/media3/exoplayer/source/s0$b;)V
    .locals 0

    .prologue
    .line 1
    const/4 p2, 0x0

    .line 2
    aget-object p1, p1, p2

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/text/i;->I:Landroidx/media3/common/m0;

    .line 6
    invoke-static {p1}, Landroidx/media3/exoplayer/text/i;->E0(Landroidx/media3/common/m0;)Z

    .line 9
    move-result p1

    .line 10
    const/4 p2, 0x1

    .line 11
    if-nez p1, :cond_1

    .line 13
    invoke-direct {p0}, Landroidx/media3/exoplayer/text/i;->u0()V

    .line 16
    iget-object p1, p0, Landroidx/media3/exoplayer/text/i;->y:Landroidx/media3/extractor/text/k;

    .line 18
    if-eqz p1, :cond_0

    .line 20
    iput p2, p0, Landroidx/media3/exoplayer/text/i;->x:I

    .line 22
    return-void

    .line 23
    :cond_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/text/i;->C0()V

    .line 26
    return-void

    .line 27
    :cond_1
    iget-object p1, p0, Landroidx/media3/exoplayer/text/i;->I:Landroidx/media3/common/m0;

    .line 29
    iget p1, p1, Landroidx/media3/common/m0;->N:I

    .line 31
    if-ne p1, p2, :cond_2

    .line 33
    new-instance p1, Landroidx/media3/exoplayer/text/e;

    .line 35
    invoke-direct {p1}, Landroidx/media3/exoplayer/text/e;-><init>()V

    .line 38
    goto :goto_0

    .line 39
    :cond_2
    new-instance p1, Landroidx/media3/exoplayer/text/f;

    .line 41
    invoke-direct {p1}, Landroidx/media3/exoplayer/text/f;-><init>()V

    .line 44
    :goto_0
    iput-object p1, p0, Landroidx/media3/exoplayer/text/i;->u:Landroidx/media3/exoplayer/text/a;

    .line 46
    return-void
.end method

.method public w0(Z)V
    .locals 0
    .annotation build Landroidx/media3/common/util/u;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/text/i;->Q:Z

    .line 3
    return-void
.end method
