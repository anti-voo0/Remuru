.class public Landroidx/media3/exoplayer/image/f;
.super Landroidx/media3/exoplayer/b;
.source "ImageRenderer.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/image/f$a;,
        Landroidx/media3/exoplayer/image/f$b;
    }
.end annotation


# static fields
.field private static final Q1:J = 0x7530L

.field private static final Y:Ljava/lang/String;

.field private static final Z:I = 0x0

.field private static final p0:I = 0x2

.field private static final p1:I = 0x3


# instance fields
.field private A:I

.field private B:I

.field private C:Landroidx/media3/common/m0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private D:Landroidx/media3/exoplayer/image/c;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private E:Landroidx/media3/decoder/DecoderInputBuffer;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private F:Landroidx/media3/exoplayer/image/ImageOutput;

.field private G:Landroidx/media3/exoplayer/image/d;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private H:Landroid/graphics/Bitmap;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private I:Z

.field private L:Landroidx/media3/exoplayer/image/f$b;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private M:Landroidx/media3/exoplayer/image/f$b;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private Q:I

.field private X:Z

.field private final s:Landroidx/media3/exoplayer/image/c$a;

.field private final t:Landroidx/media3/decoder/DecoderInputBuffer;

.field private final u:Ljava/util/ArrayDeque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayDeque<",
            "Landroidx/media3/exoplayer/image/f$a;",
            ">;"
        }
    .end annotation
.end field

.field private v:Z

.field private w:Z

.field private x:Landroidx/media3/exoplayer/image/f$a;

.field private y:J

.field private z:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "ImageRenderer"

    sput-object v0, Landroidx/media3/exoplayer/image/f;->Y:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroidx/media3/exoplayer/image/c$a;Landroidx/media3/exoplayer/image/ImageOutput;)V
    .locals 1
    .param p2    # Landroidx/media3/exoplayer/image/ImageOutput;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/b;-><init>(I)V

    .line 5
    iput-object p1, p0, Landroidx/media3/exoplayer/image/f;->s:Landroidx/media3/exoplayer/image/c$a;

    .line 7
    if-nez p2, :cond_0

    .line 9
    sget-object p2, Landroidx/media3/exoplayer/image/ImageOutput;->a:Landroidx/media3/exoplayer/image/ImageOutput;

    .line 11
    :cond_0
    iput-object p2, p0, Landroidx/media3/exoplayer/image/f;->F:Landroidx/media3/exoplayer/image/ImageOutput;

    .line 13
    invoke-static {}, Landroidx/media3/decoder/DecoderInputBuffer;->t()Landroidx/media3/decoder/DecoderInputBuffer;

    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Landroidx/media3/exoplayer/image/f;->t:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 19
    sget-object p1, Landroidx/media3/exoplayer/image/f$a;->c:Landroidx/media3/exoplayer/image/f$a;

    .line 21
    iput-object p1, p0, Landroidx/media3/exoplayer/image/f;->x:Landroidx/media3/exoplayer/image/f$a;

    .line 23
    new-instance p1, Ljava/util/ArrayDeque;

    .line 25
    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    .line 28
    iput-object p1, p0, Landroidx/media3/exoplayer/image/f;->u:Ljava/util/ArrayDeque;

    .line 30
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 35
    iput-wide p1, p0, Landroidx/media3/exoplayer/image/f;->z:J

    .line 37
    iput-wide p1, p0, Landroidx/media3/exoplayer/image/f;->y:J

    .line 39
    const/4 p1, 0x0

    .line 40
    iput p1, p0, Landroidx/media3/exoplayer/image/f;->A:I

    .line 42
    const/4 p1, 0x1

    .line 43
    iput p1, p0, Landroidx/media3/exoplayer/image/f;->B:I

    .line 45
    return-void
.end method

.method private A0(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/image/f;->B:I

    .line 3
    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    .line 6
    move-result p1

    .line 7
    iput p1, p0, Landroidx/media3/exoplayer/image/f;->B:I

    .line 9
    return-void
.end method

.method private B0(JLandroidx/media3/decoder/DecoderInputBuffer;)V
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p3}, Landroidx/media3/decoder/a;->j()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 8
    iput-boolean v1, p0, Landroidx/media3/exoplayer/image/f;->I:Z

    .line 10
    return-void

    .line 11
    :cond_0
    new-instance v0, Landroidx/media3/exoplayer/image/f$b;

    .line 13
    iget v2, p0, Landroidx/media3/exoplayer/image/f;->Q:I

    .line 15
    iget-wide v3, p3, Landroidx/media3/decoder/DecoderInputBuffer;->f:J

    .line 17
    invoke-direct {v0, v2, v3, v4}, Landroidx/media3/exoplayer/image/f$b;-><init>(IJ)V

    .line 20
    iput-object v0, p0, Landroidx/media3/exoplayer/image/f;->M:Landroidx/media3/exoplayer/image/f$b;

    .line 22
    add-int/2addr v2, v1

    .line 23
    iput v2, p0, Landroidx/media3/exoplayer/image/f;->Q:I

    .line 25
    iget-boolean p3, p0, Landroidx/media3/exoplayer/image/f;->I:Z

    .line 27
    if-nez p3, :cond_5

    .line 29
    invoke-virtual {v0}, Landroidx/media3/exoplayer/image/f$b;->a()J

    .line 32
    move-result-wide v2

    .line 33
    const-wide/16 v4, 0x7530

    .line 35
    sub-long v6, v2, v4

    .line 37
    cmp-long p3, v6, p1

    .line 39
    const/4 v0, 0x0

    .line 40
    if-gtz p3, :cond_1

    .line 42
    add-long/2addr v4, v2

    .line 43
    cmp-long p3, p1, v4

    .line 45
    if-gtz p3, :cond_1

    .line 47
    move p3, v1

    .line 48
    goto :goto_0

    .line 49
    :cond_1
    move p3, v0

    .line 50
    :goto_0
    iget-object v4, p0, Landroidx/media3/exoplayer/image/f;->L:Landroidx/media3/exoplayer/image/f$b;

    .line 52
    if-eqz v4, :cond_2

    .line 54
    invoke-virtual {v4}, Landroidx/media3/exoplayer/image/f$b;->a()J

    .line 57
    move-result-wide v4

    .line 58
    cmp-long v4, v4, p1

    .line 60
    if-gtz v4, :cond_2

    .line 62
    cmp-long p1, p1, v2

    .line 64
    if-gez p1, :cond_2

    .line 66
    move p1, v1

    .line 67
    goto :goto_1

    .line 68
    :cond_2
    move p1, v0

    .line 69
    :goto_1
    iget-object p2, p0, Landroidx/media3/exoplayer/image/f;->M:Landroidx/media3/exoplayer/image/f$b;

    .line 71
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    invoke-direct {p0, p2}, Landroidx/media3/exoplayer/image/f;->z0(Landroidx/media3/exoplayer/image/f$b;)Z

    .line 77
    move-result p2

    .line 78
    if-nez p3, :cond_4

    .line 80
    if-nez p1, :cond_4

    .line 82
    if-eqz p2, :cond_3

    .line 84
    goto :goto_2

    .line 85
    :cond_3
    move v1, v0

    .line 86
    :cond_4
    :goto_2
    iput-boolean v1, p0, Landroidx/media3/exoplayer/image/f;->I:Z

    .line 88
    if-eqz p1, :cond_5

    .line 90
    if-nez p3, :cond_5

    .line 92
    return-void

    .line 93
    :cond_5
    iget-object p1, p0, Landroidx/media3/exoplayer/image/f;->M:Landroidx/media3/exoplayer/image/f$b;

    .line 95
    iput-object p1, p0, Landroidx/media3/exoplayer/image/f;->L:Landroidx/media3/exoplayer/image/f$b;

    .line 97
    const/4 p1, 0x0

    .line 98
    iput-object p1, p0, Landroidx/media3/exoplayer/image/f;->M:Landroidx/media3/exoplayer/image/f$b;

    .line 100
    return-void
.end method

.method private C0()Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/image/f;->X:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/image/f;->C:Landroidx/media3/common/m0;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/image/f;->u0(Landroidx/media3/common/m0;)Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_2

    .line 18
    iget-object v0, p0, Landroidx/media3/exoplayer/image/f;->D:Landroidx/media3/exoplayer/image/c;

    .line 20
    if-eqz v0, :cond_1

    .line 22
    invoke-interface {v0}, Landroidx/media3/decoder/d;->release()V

    .line 25
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/image/f;->s:Landroidx/media3/exoplayer/image/c$a;

    .line 27
    invoke-interface {v0}, Landroidx/media3/exoplayer/image/c$a;->b()Landroidx/media3/exoplayer/image/c;

    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Landroidx/media3/exoplayer/image/f;->D:Landroidx/media3/exoplayer/image/c;

    .line 33
    const/4 v0, 0x0

    .line 34
    iput-boolean v0, p0, Landroidx/media3/exoplayer/image/f;->X:Z

    .line 36
    return v1

    .line 37
    :cond_2
    new-instance v0, Landroidx/media3/exoplayer/image/ImageDecoderException;

    .line 39
    const-string v1, "Provided decoder factory can\'t create decoder for format."

    .line 41
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 44
    iget-object v1, p0, Landroidx/media3/exoplayer/image/f;->C:Landroidx/media3/common/m0;

    .line 46
    const/16 v2, 0xfa5

    .line 48
    invoke-virtual {p0, v0, v1, v2}, Landroidx/media3/exoplayer/b;->T(Ljava/lang/Throwable;Landroidx/media3/common/m0;I)Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 51
    move-result-object v0

    .line 52
    throw v0
.end method

.method private E0(J)V
    .locals 2

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/exoplayer/image/f;->y:J

    .line 3
    :goto_0
    iget-object v0, p0, Landroidx/media3/exoplayer/image/f;->u:Ljava/util/ArrayDeque;

    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/media3/exoplayer/image/f;->u:Ljava/util/ArrayDeque;

    .line 13
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Landroidx/media3/exoplayer/image/f$a;

    .line 19
    iget-wide v0, v0, Landroidx/media3/exoplayer/image/f$a;->a:J

    .line 21
    cmp-long v0, p1, v0

    .line 23
    if-ltz v0, :cond_0

    .line 25
    iget-object v0, p0, Landroidx/media3/exoplayer/image/f;->u:Ljava/util/ArrayDeque;

    .line 27
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->removeFirst()Ljava/lang/Object;

    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Landroidx/media3/exoplayer/image/f$a;

    .line 33
    iput-object v0, p0, Landroidx/media3/exoplayer/image/f;->x:Landroidx/media3/exoplayer/image/f$a;

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    return-void
.end method

.method private G0()V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/media3/exoplayer/image/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 4
    const/4 v1, 0x0

    .line 5
    iput v1, p0, Landroidx/media3/exoplayer/image/f;->A:I

    .line 7
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    iput-wide v1, p0, Landroidx/media3/exoplayer/image/f;->z:J

    .line 14
    iget-object v1, p0, Landroidx/media3/exoplayer/image/f;->D:Landroidx/media3/exoplayer/image/c;

    .line 16
    if-eqz v1, :cond_0

    .line 18
    invoke-interface {v1}, Landroidx/media3/decoder/d;->release()V

    .line 21
    iput-object v0, p0, Landroidx/media3/exoplayer/image/f;->D:Landroidx/media3/exoplayer/image/c;

    .line 23
    :cond_0
    return-void
.end method

.method private H0(Landroidx/media3/exoplayer/image/ImageOutput;)V
    .locals 0
    .param p1    # Landroidx/media3/exoplayer/image/ImageOutput;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    sget-object p1, Landroidx/media3/exoplayer/image/ImageOutput;->a:Landroidx/media3/exoplayer/image/ImageOutput;

    .line 5
    :cond_0
    iput-object p1, p0, Landroidx/media3/exoplayer/image/f;->F:Landroidx/media3/exoplayer/image/ImageOutput;

    .line 7
    return-void
.end method

.method private I0()Z
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->getState()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v3, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 10
    move v0, v3

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move v0, v2

    .line 13
    :goto_0
    iget v1, p0, Landroidx/media3/exoplayer/image/f;->B:I

    .line 15
    if-eqz v1, :cond_3

    .line 17
    if-eq v1, v3, :cond_2

    .line 19
    const/4 v0, 0x3

    .line 20
    if-ne v1, v0, :cond_1

    .line 22
    return v2

    .line 23
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 25
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 28
    throw v0

    .line 29
    :cond_2
    return v3

    .line 30
    :cond_3
    return v0
.end method

.method private u0(Landroidx/media3/common/m0;)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/image/f;->s:Landroidx/media3/exoplayer/image/c$a;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/image/c$a;->a(Landroidx/media3/common/m0;)I

    .line 6
    move-result p1

    .line 7
    const/4 v0, 0x4

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-static {v0, v1, v1, v1}, Landroidx/media3/exoplayer/i5;->l(IIII)I

    .line 12
    move-result v0

    .line 13
    if-eq p1, v0, :cond_1

    .line 15
    const/4 v0, 0x3

    .line 16
    invoke-static {v0, v1, v1, v1}, Landroidx/media3/exoplayer/i5;->l(IIII)I

    .line 19
    move-result v0

    .line 20
    if-ne p1, v0, :cond_0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return v1

    .line 24
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 25
    return p1
.end method

.method private v0(I)Landroid/graphics/Bitmap;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/image/f;->H:Landroid/graphics/Bitmap;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/image/f;->H:Landroid/graphics/Bitmap;

    .line 8
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 11
    move-result v0

    .line 12
    iget-object v1, p0, Landroidx/media3/exoplayer/image/f;->C:Landroidx/media3/common/m0;

    .line 14
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    iget v1, v1, Landroidx/media3/common/m0;->O:I

    .line 19
    div-int/2addr v0, v1

    .line 20
    iget-object v1, p0, Landroidx/media3/exoplayer/image/f;->H:Landroid/graphics/Bitmap;

    .line 22
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 25
    move-result v1

    .line 26
    iget-object v2, p0, Landroidx/media3/exoplayer/image/f;->C:Landroidx/media3/common/m0;

    .line 28
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    iget v2, v2, Landroidx/media3/common/m0;->P:I

    .line 33
    div-int/2addr v1, v2

    .line 34
    iget-object v2, p0, Landroidx/media3/exoplayer/image/f;->C:Landroidx/media3/common/m0;

    .line 36
    iget v2, v2, Landroidx/media3/common/m0;->O:I

    .line 38
    rem-int v3, p1, v2

    .line 40
    mul-int/2addr v3, v0

    .line 41
    div-int/2addr p1, v2

    .line 42
    mul-int/2addr p1, v1

    .line 43
    iget-object v2, p0, Landroidx/media3/exoplayer/image/f;->H:Landroid/graphics/Bitmap;

    .line 45
    invoke-static {v2, v3, p1, v0, v1}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;

    .line 48
    move-result-object p1

    .line 49
    return-object p1
.end method

.method private w0(JJ)Z
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/image/ImageDecoderException;,
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v1, p0, Landroidx/media3/exoplayer/image/f;->H:Landroid/graphics/Bitmap;

    .line 3
    const/4 v8, 0x0

    .line 4
    if-eqz v1, :cond_0

    .line 6
    iget-object v1, p0, Landroidx/media3/exoplayer/image/f;->L:Landroidx/media3/exoplayer/image/f$b;

    .line 8
    if-nez v1, :cond_0

    .line 10
    goto/16 :goto_2

    .line 12
    :cond_0
    iget v1, p0, Landroidx/media3/exoplayer/image/f;->B:I

    .line 14
    if-nez v1, :cond_1

    .line 16
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->getState()I

    .line 19
    move-result v1

    .line 20
    const/4 v2, 0x2

    .line 21
    if-eq v1, v2, :cond_1

    .line 23
    goto/16 :goto_2

    .line 25
    :cond_1
    iget-object v1, p0, Landroidx/media3/exoplayer/image/f;->H:Landroid/graphics/Bitmap;

    .line 27
    const/4 v9, 0x3

    .line 28
    const/4 v10, 0x1

    .line 29
    if-nez v1, :cond_5

    .line 31
    iget-object v1, p0, Landroidx/media3/exoplayer/image/f;->D:Landroidx/media3/exoplayer/image/c;

    .line 33
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    iget-object v1, p0, Landroidx/media3/exoplayer/image/f;->D:Landroidx/media3/exoplayer/image/c;

    .line 38
    invoke-interface {v1}, Landroidx/media3/exoplayer/image/c;->a()Landroidx/media3/exoplayer/image/e;

    .line 41
    move-result-object v1

    .line 42
    if-nez v1, :cond_2

    .line 44
    goto/16 :goto_2

    .line 46
    :cond_2
    invoke-virtual {v1}, Landroidx/media3/decoder/a;->j()Z

    .line 49
    move-result v2

    .line 50
    if-eqz v2, :cond_4

    .line 52
    iget v2, p0, Landroidx/media3/exoplayer/image/f;->A:I

    .line 54
    if-ne v2, v9, :cond_3

    .line 56
    invoke-direct {p0}, Landroidx/media3/exoplayer/image/f;->G0()V

    .line 59
    iget-object v1, p0, Landroidx/media3/exoplayer/image/f;->C:Landroidx/media3/common/m0;

    .line 61
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    invoke-direct {p0}, Landroidx/media3/exoplayer/image/f;->C0()Z

    .line 67
    return v8

    .line 68
    :cond_3
    invoke-virtual {v1}, Landroidx/media3/decoder/e;->p()V

    .line 71
    iget-object v1, p0, Landroidx/media3/exoplayer/image/f;->u:Ljava/util/ArrayDeque;

    .line 73
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 76
    move-result v1

    .line 77
    if-eqz v1, :cond_d

    .line 79
    iput-boolean v10, p0, Landroidx/media3/exoplayer/image/f;->w:Z

    .line 81
    return v8

    .line 82
    :cond_4
    iget-object v2, v1, Landroidx/media3/exoplayer/image/e;->e:Landroid/graphics/Bitmap;

    .line 84
    const-string v3, "Non-EOS buffer came back from the decoder without bitmap."

    .line 86
    invoke-static {v2, v3}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    iget-object v2, v1, Landroidx/media3/exoplayer/image/e;->e:Landroid/graphics/Bitmap;

    .line 91
    iput-object v2, p0, Landroidx/media3/exoplayer/image/f;->H:Landroid/graphics/Bitmap;

    .line 93
    invoke-virtual {v1}, Landroidx/media3/decoder/e;->p()V

    .line 96
    :cond_5
    iget-boolean v1, p0, Landroidx/media3/exoplayer/image/f;->I:Z

    .line 98
    if-eqz v1, :cond_d

    .line 100
    iget-object v1, p0, Landroidx/media3/exoplayer/image/f;->H:Landroid/graphics/Bitmap;

    .line 102
    if-eqz v1, :cond_d

    .line 104
    iget-object v1, p0, Landroidx/media3/exoplayer/image/f;->L:Landroidx/media3/exoplayer/image/f$b;

    .line 106
    if-eqz v1, :cond_d

    .line 108
    iget-object v1, p0, Landroidx/media3/exoplayer/image/f;->C:Landroidx/media3/common/m0;

    .line 110
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 113
    iget-object v1, p0, Landroidx/media3/exoplayer/image/f;->C:Landroidx/media3/common/m0;

    .line 115
    iget v2, v1, Landroidx/media3/common/m0;->O:I

    .line 117
    if-ne v2, v10, :cond_6

    .line 119
    iget v3, v1, Landroidx/media3/common/m0;->P:I

    .line 121
    if-eq v3, v10, :cond_7

    .line 123
    :cond_6
    const/4 v3, -0x1

    .line 124
    if-eq v2, v3, :cond_7

    .line 126
    iget v1, v1, Landroidx/media3/common/m0;->P:I

    .line 128
    if-eq v1, v3, :cond_7

    .line 130
    move v11, v10

    .line 131
    goto :goto_0

    .line 132
    :cond_7
    move v11, v8

    .line 133
    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/image/f;->L:Landroidx/media3/exoplayer/image/f$b;

    .line 135
    invoke-virtual {v1}, Landroidx/media3/exoplayer/image/f$b;->d()Z

    .line 138
    move-result v1

    .line 139
    if-nez v1, :cond_9

    .line 141
    iget-object v1, p0, Landroidx/media3/exoplayer/image/f;->L:Landroidx/media3/exoplayer/image/f$b;

    .line 143
    if-eqz v11, :cond_8

    .line 145
    invoke-virtual {v1}, Landroidx/media3/exoplayer/image/f$b;->c()I

    .line 148
    move-result v2

    .line 149
    invoke-direct {p0, v2}, Landroidx/media3/exoplayer/image/f;->v0(I)Landroid/graphics/Bitmap;

    .line 152
    move-result-object v2

    .line 153
    goto :goto_1

    .line 154
    :cond_8
    iget-object v2, p0, Landroidx/media3/exoplayer/image/f;->H:Landroid/graphics/Bitmap;

    .line 156
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 159
    :goto_1
    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/image/f$b;->e(Landroid/graphics/Bitmap;)V

    .line 162
    :cond_9
    iget-object v1, p0, Landroidx/media3/exoplayer/image/f;->L:Landroidx/media3/exoplayer/image/f$b;

    .line 164
    invoke-virtual {v1}, Landroidx/media3/exoplayer/image/f$b;->b()Landroid/graphics/Bitmap;

    .line 167
    move-result-object v5

    .line 168
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 171
    iget-object v1, p0, Landroidx/media3/exoplayer/image/f;->L:Landroidx/media3/exoplayer/image/f$b;

    .line 173
    invoke-virtual {v1}, Landroidx/media3/exoplayer/image/f$b;->a()J

    .line 176
    move-result-wide v6

    .line 177
    move-object v0, p0

    .line 178
    move-wide v1, p1

    .line 179
    move-wide v3, p3

    .line 180
    invoke-virtual/range {v0 .. v7}, Landroidx/media3/exoplayer/image/f;->F0(JJLandroid/graphics/Bitmap;J)Z

    .line 183
    move-result v1

    .line 184
    if-nez v1, :cond_a

    .line 186
    goto :goto_2

    .line 187
    :cond_a
    iget-object v1, p0, Landroidx/media3/exoplayer/image/f;->L:Landroidx/media3/exoplayer/image/f$b;

    .line 189
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 192
    invoke-virtual {v1}, Landroidx/media3/exoplayer/image/f$b;->a()J

    .line 195
    move-result-wide v1

    .line 196
    invoke-direct {p0, v1, v2}, Landroidx/media3/exoplayer/image/f;->E0(J)V

    .line 199
    iput v9, p0, Landroidx/media3/exoplayer/image/f;->B:I

    .line 201
    const/4 v1, 0x0

    .line 202
    if-eqz v11, :cond_b

    .line 204
    iget-object v2, p0, Landroidx/media3/exoplayer/image/f;->L:Landroidx/media3/exoplayer/image/f$b;

    .line 206
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 209
    invoke-virtual {v2}, Landroidx/media3/exoplayer/image/f$b;->c()I

    .line 212
    move-result v2

    .line 213
    iget-object v3, p0, Landroidx/media3/exoplayer/image/f;->C:Landroidx/media3/common/m0;

    .line 215
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 218
    iget v3, v3, Landroidx/media3/common/m0;->P:I

    .line 220
    iget-object v4, p0, Landroidx/media3/exoplayer/image/f;->C:Landroidx/media3/common/m0;

    .line 222
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 225
    iget v4, v4, Landroidx/media3/common/m0;->O:I

    .line 227
    mul-int/2addr v3, v4

    .line 228
    sub-int/2addr v3, v10

    .line 229
    if-ne v2, v3, :cond_c

    .line 231
    :cond_b
    iput-object v1, p0, Landroidx/media3/exoplayer/image/f;->H:Landroid/graphics/Bitmap;

    .line 233
    :cond_c
    iget-object v2, p0, Landroidx/media3/exoplayer/image/f;->M:Landroidx/media3/exoplayer/image/f$b;

    .line 235
    iput-object v2, p0, Landroidx/media3/exoplayer/image/f;->L:Landroidx/media3/exoplayer/image/f$b;

    .line 237
    iput-object v1, p0, Landroidx/media3/exoplayer/image/f;->M:Landroidx/media3/exoplayer/image/f$b;

    .line 239
    return v10

    .line 240
    :cond_d
    :goto_2
    return v8
.end method

.method private x0(J)Z
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/image/ImageDecoderException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/image/f;->I:Z

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/image/f;->L:Landroidx/media3/exoplayer/image/f$b;

    .line 8
    if-eqz v0, :cond_0

    .line 10
    goto/16 :goto_2

    .line 12
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->X()Landroidx/media3/exoplayer/s3;

    .line 15
    move-result-object v0

    .line 16
    iget-object v2, p0, Landroidx/media3/exoplayer/image/f;->D:Landroidx/media3/exoplayer/image/c;

    .line 18
    if-eqz v2, :cond_d

    .line 20
    iget v3, p0, Landroidx/media3/exoplayer/image/f;->A:I

    .line 22
    const/4 v4, 0x3

    .line 23
    if-eq v3, v4, :cond_d

    .line 25
    iget-boolean v3, p0, Landroidx/media3/exoplayer/image/f;->v:Z

    .line 27
    if-eqz v3, :cond_1

    .line 29
    goto/16 :goto_2

    .line 31
    :cond_1
    iget-object v3, p0, Landroidx/media3/exoplayer/image/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 33
    if-nez v3, :cond_2

    .line 35
    invoke-interface {v2}, Landroidx/media3/decoder/d;->d()Ljava/lang/Object;

    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Landroidx/media3/decoder/DecoderInputBuffer;

    .line 41
    iput-object v2, p0, Landroidx/media3/exoplayer/image/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 43
    if-nez v2, :cond_2

    .line 45
    goto/16 :goto_2

    .line 47
    :cond_2
    iget v2, p0, Landroidx/media3/exoplayer/image/f;->A:I

    .line 49
    const/4 v3, 0x2

    .line 50
    const/4 v5, 0x0

    .line 51
    if-ne v2, v3, :cond_3

    .line 53
    iget-object p1, p0, Landroidx/media3/exoplayer/image/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 55
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    iget-object p1, p0, Landroidx/media3/exoplayer/image/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 60
    const/4 p2, 0x4

    .line 61
    invoke-virtual {p1, p2}, Landroidx/media3/decoder/a;->o(I)V

    .line 64
    iget-object p1, p0, Landroidx/media3/exoplayer/image/f;->D:Landroidx/media3/exoplayer/image/c;

    .line 66
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    iget-object p2, p0, Landroidx/media3/exoplayer/image/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 71
    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/image/c;->e(Landroidx/media3/decoder/DecoderInputBuffer;)V

    .line 74
    iput-object v5, p0, Landroidx/media3/exoplayer/image/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 76
    iput v4, p0, Landroidx/media3/exoplayer/image/f;->A:I

    .line 78
    return v1

    .line 79
    :cond_3
    iget-object v2, p0, Landroidx/media3/exoplayer/image/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 81
    invoke-virtual {p0, v0, v2, v1}, Landroidx/media3/exoplayer/b;->r0(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;I)I

    .line 84
    move-result v2

    .line 85
    const/4 v4, -0x5

    .line 86
    const/4 v6, 0x1

    .line 87
    if-eq v2, v4, :cond_c

    .line 89
    const/4 v0, -0x4

    .line 90
    if-eq v2, v0, :cond_5

    .line 92
    const/4 p1, -0x3

    .line 93
    if-ne v2, p1, :cond_4

    .line 95
    goto/16 :goto_2

    .line 97
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 99
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 102
    throw p1

    .line 103
    :cond_5
    iget-object v0, p0, Landroidx/media3/exoplayer/image/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 105
    invoke-virtual {v0}, Landroidx/media3/decoder/DecoderInputBuffer;->r()V

    .line 108
    iget-object v0, p0, Landroidx/media3/exoplayer/image/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 110
    iget-object v0, v0, Landroidx/media3/decoder/DecoderInputBuffer;->d:Ljava/nio/ByteBuffer;

    .line 112
    if-eqz v0, :cond_6

    .line 114
    invoke-virtual {v0}, Ljava/nio/Buffer;->remaining()I

    .line 117
    move-result v0

    .line 118
    if-gtz v0, :cond_7

    .line 120
    :cond_6
    iget-object v0, p0, Landroidx/media3/exoplayer/image/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 122
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 125
    invoke-virtual {v0}, Landroidx/media3/decoder/a;->j()Z

    .line 128
    move-result v0

    .line 129
    if-eqz v0, :cond_8

    .line 131
    :cond_7
    move v0, v6

    .line 132
    goto :goto_0

    .line 133
    :cond_8
    move v0, v1

    .line 134
    :goto_0
    if-eqz v0, :cond_9

    .line 136
    iget-object v2, p0, Landroidx/media3/exoplayer/image/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 138
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 141
    iget-object v3, p0, Landroidx/media3/exoplayer/image/f;->C:Landroidx/media3/common/m0;

    .line 143
    iput-object v3, v2, Landroidx/media3/decoder/DecoderInputBuffer;->b:Landroidx/media3/common/m0;

    .line 145
    iget-object v2, p0, Landroidx/media3/exoplayer/image/f;->D:Landroidx/media3/exoplayer/image/c;

    .line 147
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 150
    iget-object v3, p0, Landroidx/media3/exoplayer/image/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 152
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 155
    invoke-interface {v2, v3}, Landroidx/media3/exoplayer/image/c;->e(Landroidx/media3/decoder/DecoderInputBuffer;)V

    .line 158
    iput v1, p0, Landroidx/media3/exoplayer/image/f;->Q:I

    .line 160
    :cond_9
    iget-object v2, p0, Landroidx/media3/exoplayer/image/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 162
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 165
    invoke-direct {p0, p1, p2, v2}, Landroidx/media3/exoplayer/image/f;->B0(JLandroidx/media3/decoder/DecoderInputBuffer;)V

    .line 168
    iget-object p1, p0, Landroidx/media3/exoplayer/image/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 170
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 173
    invoke-virtual {p1}, Landroidx/media3/decoder/a;->j()Z

    .line 176
    move-result p1

    .line 177
    if-eqz p1, :cond_a

    .line 179
    iput-boolean v6, p0, Landroidx/media3/exoplayer/image/f;->v:Z

    .line 181
    iput-object v5, p0, Landroidx/media3/exoplayer/image/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 183
    return v1

    .line 184
    :cond_a
    iget-wide p1, p0, Landroidx/media3/exoplayer/image/f;->z:J

    .line 186
    iget-object v1, p0, Landroidx/media3/exoplayer/image/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 188
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 191
    iget-wide v1, v1, Landroidx/media3/decoder/DecoderInputBuffer;->f:J

    .line 193
    invoke-static {p1, p2, v1, v2}, Ljava/lang/Math;->max(JJ)J

    .line 196
    move-result-wide p1

    .line 197
    iput-wide p1, p0, Landroidx/media3/exoplayer/image/f;->z:J

    .line 199
    if-eqz v0, :cond_b

    .line 201
    iput-object v5, p0, Landroidx/media3/exoplayer/image/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 203
    goto :goto_1

    .line 204
    :cond_b
    iget-object p1, p0, Landroidx/media3/exoplayer/image/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 206
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 209
    invoke-virtual {p1}, Landroidx/media3/decoder/DecoderInputBuffer;->f()V

    .line 212
    :goto_1
    iget-boolean p1, p0, Landroidx/media3/exoplayer/image/f;->I:Z

    .line 214
    xor-int/2addr p1, v6

    .line 215
    return p1

    .line 216
    :cond_c
    iget-object p1, v0, Landroidx/media3/exoplayer/s3;->b:Landroidx/media3/common/m0;

    .line 218
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 221
    iput-object p1, p0, Landroidx/media3/exoplayer/image/f;->C:Landroidx/media3/common/m0;

    .line 223
    iput-boolean v6, p0, Landroidx/media3/exoplayer/image/f;->X:Z

    .line 225
    iput v3, p0, Landroidx/media3/exoplayer/image/f;->A:I

    .line 227
    return v6

    .line 228
    :cond_d
    :goto_2
    return v1
.end method

.method private static y0(Landroidx/media3/exoplayer/image/ImageOutput;)Landroidx/media3/exoplayer/image/ImageOutput;
    .locals 0
    .param p0    # Landroidx/media3/exoplayer/image/ImageOutput;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    sget-object p0, Landroidx/media3/exoplayer/image/ImageOutput;->a:Landroidx/media3/exoplayer/image/ImageOutput;

    .line 5
    :cond_0
    return-object p0
.end method

.method private z0(Landroidx/media3/exoplayer/image/f$b;)Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/image/f;->C:Landroidx/media3/common/m0;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iget v0, v0, Landroidx/media3/common/m0;->O:I

    .line 8
    const/4 v1, 0x1

    .line 9
    const/4 v2, -0x1

    .line 10
    if-eq v0, v2, :cond_1

    .line 12
    iget-object v0, p0, Landroidx/media3/exoplayer/image/f;->C:Landroidx/media3/common/m0;

    .line 14
    iget v0, v0, Landroidx/media3/common/m0;->P:I

    .line 16
    if-eq v0, v2, :cond_1

    .line 18
    invoke-virtual {p1}, Landroidx/media3/exoplayer/image/f$b;->c()I

    .line 21
    move-result p1

    .line 22
    iget-object v0, p0, Landroidx/media3/exoplayer/image/f;->C:Landroidx/media3/common/m0;

    .line 24
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    iget v0, v0, Landroidx/media3/common/m0;->P:I

    .line 29
    iget-object v2, p0, Landroidx/media3/exoplayer/image/f;->C:Landroidx/media3/common/m0;

    .line 31
    iget v2, v2, Landroidx/media3/common/m0;->O:I

    .line 33
    mul-int/2addr v0, v2

    .line 34
    sub-int/2addr v0, v1

    .line 35
    if-ne p1, v0, :cond_0

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 p1, 0x0

    .line 39
    return p1

    .line 40
    :cond_1
    :goto_0
    return v1
.end method


# virtual methods
.method protected D0()Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method protected F0(JJLandroid/graphics/Bitmap;J)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    sub-long p1, p6, p1

    .line 3
    invoke-direct {p0}, Landroidx/media3/exoplayer/image/f;->I0()Z

    .line 6
    move-result p3

    .line 7
    if-nez p3, :cond_1

    .line 9
    const-wide/16 p3, 0x7530

    .line 11
    cmp-long p1, p1, p3

    .line 13
    if-gez p1, :cond_0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return p1

    .line 18
    :cond_1
    :goto_0
    iget-object p1, p0, Landroidx/media3/exoplayer/image/f;->G:Landroidx/media3/exoplayer/image/d;

    .line 20
    if-eqz p1, :cond_2

    .line 22
    iget-object p2, p0, Landroidx/media3/exoplayer/image/f;->x:Landroidx/media3/exoplayer/image/f$a;

    .line 24
    iget-wide p2, p2, Landroidx/media3/exoplayer/image/f$a;->b:J

    .line 26
    sub-long p2, p6, p2

    .line 28
    iget-object p4, p0, Landroidx/media3/exoplayer/image/f;->C:Landroidx/media3/common/m0;

    .line 30
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    invoke-interface {p1, p2, p3, p4}, Landroidx/media3/exoplayer/image/d;->a(JLandroidx/media3/common/m0;)V

    .line 36
    :cond_2
    iget-object p1, p0, Landroidx/media3/exoplayer/image/f;->F:Landroidx/media3/exoplayer/image/ImageOutput;

    .line 38
    iget-object p2, p0, Landroidx/media3/exoplayer/image/f;->x:Landroidx/media3/exoplayer/image/f$a;

    .line 40
    iget-wide p2, p2, Landroidx/media3/exoplayer/image/f$a;->b:J

    .line 42
    sub-long/2addr p6, p2

    .line 43
    invoke-interface {p1, p6, p7, p5}, Landroidx/media3/exoplayer/image/ImageOutput;->onImageAvailable(JLandroid/graphics/Bitmap;)V

    .line 46
    const/4 p1, 0x1

    .line 47
    return p1
.end method

.method public a(Landroidx/media3/common/m0;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/image/f;->s:Landroidx/media3/exoplayer/image/c$a;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/image/c$a;->a(Landroidx/media3/common/m0;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public b()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/image/f;->w:Z

    .line 3
    return v0
.end method

.method public f(JJ)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/image/f;->w:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/image/f;->C:Landroidx/media3/common/m0;

    .line 8
    if-nez v0, :cond_3

    .line 10
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->X()Landroidx/media3/exoplayer/s3;

    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Landroidx/media3/exoplayer/image/f;->t:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 16
    invoke-virtual {v1}, Landroidx/media3/decoder/DecoderInputBuffer;->f()V

    .line 19
    iget-object v1, p0, Landroidx/media3/exoplayer/image/f;->t:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 21
    const/4 v2, 0x2

    .line 22
    invoke-virtual {p0, v0, v1, v2}, Landroidx/media3/exoplayer/b;->r0(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;I)I

    .line 25
    move-result v1

    .line 26
    const/4 v2, -0x5

    .line 27
    const/4 v3, 0x1

    .line 28
    if-ne v1, v2, :cond_1

    .line 30
    iget-object v0, v0, Landroidx/media3/exoplayer/s3;->b:Landroidx/media3/common/m0;

    .line 32
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    iput-object v0, p0, Landroidx/media3/exoplayer/image/f;->C:Landroidx/media3/common/m0;

    .line 37
    iput-boolean v3, p0, Landroidx/media3/exoplayer/image/f;->X:Z

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const/4 p1, -0x4

    .line 41
    if-ne v1, p1, :cond_2

    .line 43
    iget-object p1, p0, Landroidx/media3/exoplayer/image/f;->t:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 45
    invoke-virtual {p1}, Landroidx/media3/decoder/a;->j()Z

    .line 48
    move-result p1

    .line 49
    invoke-static {p1}, Lcom/google/common/base/j0;->g0(Z)V

    .line 52
    iput-boolean v3, p0, Landroidx/media3/exoplayer/image/f;->v:Z

    .line 54
    iput-boolean v3, p0, Landroidx/media3/exoplayer/image/f;->w:Z

    .line 56
    :cond_2
    :goto_0
    return-void

    .line 57
    :cond_3
    :goto_1
    iget-object v0, p0, Landroidx/media3/exoplayer/image/f;->D:Landroidx/media3/exoplayer/image/c;

    .line 59
    if-nez v0, :cond_4

    .line 61
    invoke-direct {p0}, Landroidx/media3/exoplayer/image/f;->C0()Z

    .line 64
    :cond_4
    :try_start_0
    const-string v0, "drainAndFeedDecoder"

    .line 66
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 69
    :goto_2
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/image/f;->w0(JJ)Z

    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_5

    .line 75
    goto :goto_2

    .line 76
    :cond_5
    :goto_3
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/image/f;->x0(J)Z

    .line 79
    move-result p3

    .line 80
    if-eqz p3, :cond_6

    .line 82
    goto :goto_3

    .line 83
    :cond_6
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_0
    .catch Landroidx/media3/exoplayer/image/ImageDecoderException; {:try_start_0 .. :try_end_0} :catch_0

    .line 86
    return-void

    .line 87
    :catch_0
    move-exception p1

    .line 88
    const/4 p2, 0x0

    .line 89
    const/16 p3, 0xfa3

    .line 91
    invoke-virtual {p0, p1, p2, p3}, Landroidx/media3/exoplayer/b;->T(Ljava/lang/Throwable;Landroidx/media3/common/m0;I)Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 94
    move-result-object p1

    .line 95
    throw p1
.end method

.method protected g0()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/media3/exoplayer/image/f;->C:Landroidx/media3/common/m0;

    .line 4
    sget-object v0, Landroidx/media3/exoplayer/image/f$a;->c:Landroidx/media3/exoplayer/image/f$a;

    .line 6
    iput-object v0, p0, Landroidx/media3/exoplayer/image/f;->x:Landroidx/media3/exoplayer/image/f$a;

    .line 8
    iget-object v0, p0, Landroidx/media3/exoplayer/image/f;->u:Ljava/util/ArrayDeque;

    .line 10
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->clear()V

    .line 13
    invoke-direct {p0}, Landroidx/media3/exoplayer/image/f;->G0()V

    .line 16
    iget-object v0, p0, Landroidx/media3/exoplayer/image/f;->F:Landroidx/media3/exoplayer/image/ImageOutput;

    .line 18
    invoke-interface {v0}, Landroidx/media3/exoplayer/image/ImageOutput;->a()V

    .line 21
    return-void
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "ImageRenderer"

    .line 3
    return-object v0
.end method

.method protected h0(ZZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iput p2, p0, Landroidx/media3/exoplayer/image/f;->B:I

    .line 3
    return-void
.end method

.method public isReady()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/image/f;->B:I

    .line 3
    const/4 v1, 0x3

    .line 4
    if-eq v0, v1, :cond_1

    .line 6
    if-nez v0, :cond_0

    .line 8
    iget-boolean v0, p0, Landroidx/media3/exoplayer/image/f;->I:Z

    .line 10
    if-eqz v0, :cond_0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0

    .line 15
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 16
    return v0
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
    const/4 p1, 0x1

    .line 2
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/image/f;->A0(I)V

    .line 5
    const/4 p1, 0x0

    .line 6
    iput-boolean p1, p0, Landroidx/media3/exoplayer/image/f;->w:Z

    .line 8
    iput-boolean p1, p0, Landroidx/media3/exoplayer/image/f;->v:Z

    .line 10
    const/4 p2, 0x0

    .line 11
    iput-object p2, p0, Landroidx/media3/exoplayer/image/f;->H:Landroid/graphics/Bitmap;

    .line 13
    iput-object p2, p0, Landroidx/media3/exoplayer/image/f;->L:Landroidx/media3/exoplayer/image/f$b;

    .line 15
    iput-object p2, p0, Landroidx/media3/exoplayer/image/f;->M:Landroidx/media3/exoplayer/image/f$b;

    .line 17
    iput-boolean p1, p0, Landroidx/media3/exoplayer/image/f;->I:Z

    .line 19
    iput-object p2, p0, Landroidx/media3/exoplayer/image/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 21
    iget-object p1, p0, Landroidx/media3/exoplayer/image/f;->D:Landroidx/media3/exoplayer/image/c;

    .line 23
    if-eqz p1, :cond_0

    .line 25
    invoke-interface {p1}, Landroidx/media3/decoder/d;->flush()V

    .line 28
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/image/f;->u:Ljava/util/ArrayDeque;

    .line 30
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->clear()V

    .line 33
    return-void
.end method

.method protected k0()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/image/f;->G0()V

    .line 4
    return-void
.end method

.method protected m0()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/image/f;->G0()V

    .line 4
    const/4 v0, 0x1

    .line 5
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/image/f;->A0(I)V

    .line 8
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
    const/16 v0, 0xf

    .line 3
    if-eq p1, v0, :cond_1

    .line 5
    const/16 v0, 0x17

    .line 7
    if-eq p1, v0, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    check-cast p2, Landroidx/media3/exoplayer/image/d;

    .line 12
    iput-object p2, p0, Landroidx/media3/exoplayer/image/f;->G:Landroidx/media3/exoplayer/image/d;

    .line 14
    return-void

    .line 15
    :cond_1
    instance-of p1, p2, Landroidx/media3/exoplayer/image/ImageOutput;

    .line 17
    if-eqz p1, :cond_2

    .line 19
    check-cast p2, Landroidx/media3/exoplayer/image/ImageOutput;

    .line 21
    goto :goto_0

    .line 22
    :cond_2
    const/4 p2, 0x0

    .line 23
    :goto_0
    invoke-direct {p0, p2}, Landroidx/media3/exoplayer/image/f;->H0(Landroidx/media3/exoplayer/image/ImageOutput;)V

    .line 26
    return-void
.end method

.method protected p0([Landroidx/media3/common/m0;JJLandroidx/media3/exoplayer/source/s0$b;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/image/f;->x:Landroidx/media3/exoplayer/image/f$a;

    .line 3
    iget-wide p1, p1, Landroidx/media3/exoplayer/image/f$a;->b:J

    .line 5
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    cmp-long p1, p1, v0

    .line 12
    if-eqz p1, :cond_1

    .line 14
    iget-object p1, p0, Landroidx/media3/exoplayer/image/f;->u:Ljava/util/ArrayDeque;

    .line 16
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_0

    .line 22
    iget-wide p1, p0, Landroidx/media3/exoplayer/image/f;->z:J

    .line 24
    cmp-long p3, p1, v0

    .line 26
    if-eqz p3, :cond_1

    .line 28
    iget-wide v2, p0, Landroidx/media3/exoplayer/image/f;->y:J

    .line 30
    cmp-long p3, v2, v0

    .line 32
    if-eqz p3, :cond_0

    .line 34
    cmp-long p1, v2, p1

    .line 36
    if-ltz p1, :cond_0

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/image/f;->u:Ljava/util/ArrayDeque;

    .line 41
    new-instance p2, Landroidx/media3/exoplayer/image/f$a;

    .line 43
    iget-wide v0, p0, Landroidx/media3/exoplayer/image/f;->z:J

    .line 45
    invoke-direct {p2, v0, v1, p4, p5}, Landroidx/media3/exoplayer/image/f$a;-><init>(JJ)V

    .line 48
    invoke-virtual {p1, p2}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 51
    return-void

    .line 52
    :cond_1
    :goto_0
    new-instance p1, Landroidx/media3/exoplayer/image/f$a;

    .line 54
    invoke-direct {p1, v0, v1, p4, p5}, Landroidx/media3/exoplayer/image/f$a;-><init>(JJ)V

    .line 57
    iput-object p1, p0, Landroidx/media3/exoplayer/image/f;->x:Landroidx/media3/exoplayer/image/f$a;

    .line 59
    return-void
.end method
