.class public final Landroidx/media3/extractor/mkv/f$e;
.super Ljava/lang/Object;
.source "MatroskaExtractor.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/extractor/mkv/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1c
    name = "e"
.end annotation


# static fields
.field private static final d0:I = 0x0

.field private static final e0:I = 0xc350

.field private static final f0:I = 0x3e8

.field private static final g0:I = 0xc8


# instance fields
.field public A:I

.field public B:I

.field public C:I

.field public D:I

.field public E:I

.field public F:F

.field public G:F

.field public H:F

.field public I:F

.field public J:F

.field public K:F

.field public L:F

.field public M:F

.field public N:F

.field public O:F

.field public P:[B

.field public Q:I

.field public R:I

.field public S:I

.field public T:J

.field public U:J

.field public V:Landroidx/media3/extractor/b1;

.field public W:Z

.field public X:Z

.field public Y:Z

.field private Z:Ljava/lang/String;

.field public a:Z

.field public a0:Landroidx/media3/extractor/a1;

.field public b:Ljava/lang/String;

.field public b0:Landroidx/media3/common/m0;

.field public c:Ljava/lang/String;

.field public c0:I

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field private h:I

.field public i:Z

.field public j:[B

.field public k:Landroidx/media3/extractor/a1$a;

.field public l:[B

.field public m:Landroidx/media3/common/DrmInitData;

.field public n:I

.field public o:I

.field public p:I

.field public q:I

.field public r:I

.field public s:I

.field public t:I

.field public u:F

.field public v:F

.field public w:F

.field public x:[B

.field public y:I

.field public z:Z


# direct methods
.method protected constructor <init>()V
    .locals 5

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Landroidx/media3/extractor/mkv/f$e;->n:I

    .line 7
    iput v0, p0, Landroidx/media3/extractor/mkv/f$e;->o:I

    .line 9
    iput v0, p0, Landroidx/media3/extractor/mkv/f$e;->p:I

    .line 11
    iput v0, p0, Landroidx/media3/extractor/mkv/f$e;->q:I

    .line 13
    iput v0, p0, Landroidx/media3/extractor/mkv/f$e;->r:I

    .line 15
    const/4 v1, 0x0

    .line 16
    iput v1, p0, Landroidx/media3/extractor/mkv/f$e;->s:I

    .line 18
    iput v0, p0, Landroidx/media3/extractor/mkv/f$e;->t:I

    .line 20
    const/4 v2, 0x0

    .line 21
    iput v2, p0, Landroidx/media3/extractor/mkv/f$e;->u:F

    .line 23
    iput v2, p0, Landroidx/media3/extractor/mkv/f$e;->v:F

    .line 25
    iput v2, p0, Landroidx/media3/extractor/mkv/f$e;->w:F

    .line 27
    const/4 v2, 0x0

    .line 28
    iput-object v2, p0, Landroidx/media3/extractor/mkv/f$e;->x:[B

    .line 30
    iput v0, p0, Landroidx/media3/extractor/mkv/f$e;->y:I

    .line 32
    iput-boolean v1, p0, Landroidx/media3/extractor/mkv/f$e;->z:Z

    .line 34
    iput v0, p0, Landroidx/media3/extractor/mkv/f$e;->A:I

    .line 36
    iput v0, p0, Landroidx/media3/extractor/mkv/f$e;->B:I

    .line 38
    iput v0, p0, Landroidx/media3/extractor/mkv/f$e;->C:I

    .line 40
    const/16 v2, 0x3e8

    .line 42
    iput v2, p0, Landroidx/media3/extractor/mkv/f$e;->D:I

    .line 44
    const/16 v2, 0xc8

    .line 46
    iput v2, p0, Landroidx/media3/extractor/mkv/f$e;->E:I

    .line 48
    const/high16 v2, -0x40800000    # -1.0f

    .line 50
    iput v2, p0, Landroidx/media3/extractor/mkv/f$e;->F:F

    .line 52
    iput v2, p0, Landroidx/media3/extractor/mkv/f$e;->G:F

    .line 54
    iput v2, p0, Landroidx/media3/extractor/mkv/f$e;->H:F

    .line 56
    iput v2, p0, Landroidx/media3/extractor/mkv/f$e;->I:F

    .line 58
    iput v2, p0, Landroidx/media3/extractor/mkv/f$e;->J:F

    .line 60
    iput v2, p0, Landroidx/media3/extractor/mkv/f$e;->K:F

    .line 62
    iput v2, p0, Landroidx/media3/extractor/mkv/f$e;->L:F

    .line 64
    iput v2, p0, Landroidx/media3/extractor/mkv/f$e;->M:F

    .line 66
    iput v2, p0, Landroidx/media3/extractor/mkv/f$e;->N:F

    .line 68
    iput v2, p0, Landroidx/media3/extractor/mkv/f$e;->O:F

    .line 70
    const/4 v2, 0x1

    .line 71
    iput v2, p0, Landroidx/media3/extractor/mkv/f$e;->Q:I

    .line 73
    iput v0, p0, Landroidx/media3/extractor/mkv/f$e;->R:I

    .line 75
    const/16 v0, 0x1f40

    .line 77
    iput v0, p0, Landroidx/media3/extractor/mkv/f$e;->S:I

    .line 79
    const-wide/16 v3, 0x0

    .line 81
    iput-wide v3, p0, Landroidx/media3/extractor/mkv/f$e;->T:J

    .line 83
    iput-wide v3, p0, Landroidx/media3/extractor/mkv/f$e;->U:J

    .line 85
    iput-boolean v1, p0, Landroidx/media3/extractor/mkv/f$e;->W:Z

    .line 87
    iput-boolean v2, p0, Landroidx/media3/extractor/mkv/f$e;->Y:Z

    .line 89
    const-string v0, "eng"

    .line 91
    iput-object v0, p0, Landroidx/media3/extractor/mkv/f$e;->Z:Ljava/lang/String;

    .line 93
    return-void
.end method

.method static synthetic a(Landroidx/media3/extractor/mkv/f$e;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/extractor/mkv/f$e;->g()V

    .line 4
    return-void
.end method

.method static synthetic b(Landroidx/media3/extractor/mkv/f$e;Landroid/util/SparseArray;JJJ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p7}, Landroidx/media3/extractor/mkv/f$e;->l(Landroid/util/SparseArray;JJJ)V

    .line 4
    return-void
.end method

.method static synthetic c(Landroidx/media3/extractor/mkv/f$e;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/extractor/mkv/f$e;->h:I

    .line 3
    return p0
.end method

.method static synthetic d(Landroidx/media3/extractor/mkv/f$e;I)I
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/extractor/mkv/f$e;->h:I

    .line 3
    return p1
.end method

.method static synthetic e(Landroidx/media3/extractor/mkv/f$e;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/extractor/mkv/f$e;->Z:Ljava/lang/String;

    .line 3
    return-object p1
.end method

.method static synthetic f(Landroidx/media3/extractor/mkv/f$e;Z)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/extractor/mkv/f$e;->r(Z)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private g()V
    .locals 1
    .annotation runtime Lxc/d;
        value = {
            "output"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mkv/f$e;->a0:Landroidx/media3/extractor/a1;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    return-void
.end method

.method private static h(Ljava/util/List;JJJ)J
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/extractor/mkv/f$d$a;",
            ">;JJJ)J"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 6
    move-result v1

    .line 7
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    if-eqz v1, :cond_0

    .line 14
    return-wide v2

    .line 15
    :cond_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 18
    move-result v1

    .line 19
    const/16 v4, 0x14

    .line 21
    invoke-static {v1, v4}, Ljava/lang/Math;->min(II)I

    .line 24
    move-result v1

    .line 25
    const/4 v4, -0x1

    .line 26
    const-wide/16 v5, 0x0

    .line 28
    const/4 v7, 0x0

    .line 29
    move v8, v4

    .line 30
    :goto_0
    if-ge v7, v1, :cond_4

    .line 32
    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 35
    move-result-object v9

    .line 36
    check-cast v9, Landroidx/media3/extractor/mkv/f$d$a;

    .line 38
    invoke-static {v9}, Landroidx/media3/extractor/mkv/f$d$a;->c(Landroidx/media3/extractor/mkv/f$d$a;)J

    .line 41
    move-result-wide v10

    .line 42
    const-wide/32 v12, 0x989680

    .line 45
    cmp-long v10, v10, v12

    .line 47
    if-lez v10, :cond_1

    .line 49
    goto :goto_2

    .line 50
    :cond_1
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 53
    move-result v10

    .line 54
    add-int/lit8 v10, v10, -0x1

    .line 56
    if-ge v7, v10, :cond_2

    .line 58
    add-int/lit8 v10, v7, 0x1

    .line 60
    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 63
    move-result-object v10

    .line 64
    check-cast v10, Landroidx/media3/extractor/mkv/f$d$a;

    .line 66
    invoke-static {v10}, Landroidx/media3/extractor/mkv/f$d$a;->a(Landroidx/media3/extractor/mkv/f$d$a;)J

    .line 69
    move-result-wide v11

    .line 70
    invoke-static {v10}, Landroidx/media3/extractor/mkv/f$d$a;->b(Landroidx/media3/extractor/mkv/f$d$a;)J

    .line 73
    move-result-wide v13

    .line 74
    add-long/2addr v11, v13

    .line 75
    invoke-static {v9}, Landroidx/media3/extractor/mkv/f$d$a;->a(Landroidx/media3/extractor/mkv/f$d$a;)J

    .line 78
    move-result-wide v13

    .line 79
    invoke-static {v9}, Landroidx/media3/extractor/mkv/f$d$a;->b(Landroidx/media3/extractor/mkv/f$d$a;)J

    .line 82
    move-result-wide v15

    .line 83
    add-long/2addr v13, v15

    .line 84
    sub-long/2addr v11, v13

    .line 85
    invoke-static {v10}, Landroidx/media3/extractor/mkv/f$d$a;->c(Landroidx/media3/extractor/mkv/f$d$a;)J

    .line 88
    move-result-wide v13

    .line 89
    invoke-static {v9}, Landroidx/media3/extractor/mkv/f$d$a;->c(Landroidx/media3/extractor/mkv/f$d$a;)J

    .line 92
    move-result-wide v9

    .line 93
    sub-long/2addr v13, v9

    .line 94
    goto :goto_1

    .line 95
    :cond_2
    add-long v10, p3, p5

    .line 97
    invoke-static {v9}, Landroidx/media3/extractor/mkv/f$d$a;->a(Landroidx/media3/extractor/mkv/f$d$a;)J

    .line 100
    move-result-wide v12

    .line 101
    invoke-static {v9}, Landroidx/media3/extractor/mkv/f$d$a;->b(Landroidx/media3/extractor/mkv/f$d$a;)J

    .line 104
    move-result-wide v14

    .line 105
    add-long/2addr v12, v14

    .line 106
    sub-long v11, v10, v12

    .line 108
    invoke-static {v9}, Landroidx/media3/extractor/mkv/f$d$a;->c(Landroidx/media3/extractor/mkv/f$d$a;)J

    .line 111
    move-result-wide v9

    .line 112
    sub-long v13, p1, v9

    .line 114
    :goto_1
    const-wide/16 v9, 0x0

    .line 116
    cmp-long v9, v13, v9

    .line 118
    if-lez v9, :cond_3

    .line 120
    long-to-double v9, v11

    .line 121
    long-to-double v11, v13

    .line 122
    div-double/2addr v9, v11

    .line 123
    cmpl-double v11, v9, v5

    .line 125
    if-lez v11, :cond_3

    .line 127
    move v8, v7

    .line 128
    move-wide v5, v9

    .line 129
    :cond_3
    add-int/lit8 v7, v7, 0x1

    .line 131
    goto :goto_0

    .line 132
    :cond_4
    :goto_2
    if-ne v8, v4, :cond_5

    .line 134
    return-wide v2

    .line 135
    :cond_5
    invoke-interface {v0, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 138
    move-result-object v0

    .line 139
    check-cast v0, Landroidx/media3/extractor/mkv/f$d$a;

    .line 141
    invoke-static {v0}, Landroidx/media3/extractor/mkv/f$d$a;->c(Landroidx/media3/extractor/mkv/f$d$a;)J

    .line 144
    move-result-wide v0

    .line 145
    return-wide v0
.end method

.method private i(Ljava/lang/String;)[B
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .annotation runtime Lxc/d;
        value = {
            "codecPrivate"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mkv/f$e;->l:[B

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    const-string v1, "Missing CodecPrivate for codec "

    .line 10
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 13
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    move-result-object p1

    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-static {p1, v0}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 24
    move-result-object p1

    .line 25
    throw p1
.end method

.method private j()[B
    .locals 5
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/mkv/f$e;->F:F

    .line 3
    const/high16 v1, -0x40800000    # -1.0f

    .line 5
    cmpl-float v0, v0, v1

    .line 7
    if-eqz v0, :cond_1

    .line 9
    iget v0, p0, Landroidx/media3/extractor/mkv/f$e;->G:F

    .line 11
    cmpl-float v0, v0, v1

    .line 13
    if-eqz v0, :cond_1

    .line 15
    iget v0, p0, Landroidx/media3/extractor/mkv/f$e;->H:F

    .line 17
    cmpl-float v0, v0, v1

    .line 19
    if-eqz v0, :cond_1

    .line 21
    iget v0, p0, Landroidx/media3/extractor/mkv/f$e;->I:F

    .line 23
    cmpl-float v0, v0, v1

    .line 25
    if-eqz v0, :cond_1

    .line 27
    iget v0, p0, Landroidx/media3/extractor/mkv/f$e;->J:F

    .line 29
    cmpl-float v0, v0, v1

    .line 31
    if-eqz v0, :cond_1

    .line 33
    iget v0, p0, Landroidx/media3/extractor/mkv/f$e;->K:F

    .line 35
    cmpl-float v0, v0, v1

    .line 37
    if-eqz v0, :cond_1

    .line 39
    iget v0, p0, Landroidx/media3/extractor/mkv/f$e;->L:F

    .line 41
    cmpl-float v0, v0, v1

    .line 43
    if-eqz v0, :cond_1

    .line 45
    iget v0, p0, Landroidx/media3/extractor/mkv/f$e;->M:F

    .line 47
    cmpl-float v0, v0, v1

    .line 49
    if-eqz v0, :cond_1

    .line 51
    iget v0, p0, Landroidx/media3/extractor/mkv/f$e;->N:F

    .line 53
    cmpl-float v0, v0, v1

    .line 55
    if-eqz v0, :cond_1

    .line 57
    iget v0, p0, Landroidx/media3/extractor/mkv/f$e;->O:F

    .line 59
    cmpl-float v0, v0, v1

    .line 61
    if-nez v0, :cond_0

    .line 63
    goto :goto_0

    .line 64
    :cond_0
    const/16 v0, 0x19

    .line 66
    new-array v0, v0, [B

    .line 68
    invoke-static {v0}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 71
    move-result-object v1

    .line 72
    sget-object v2, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 74
    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 77
    move-result-object v1

    .line 78
    const/4 v2, 0x0

    .line 79
    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 82
    iget v2, p0, Landroidx/media3/extractor/mkv/f$e;->F:F

    .line 84
    const v3, 0x47435000    # 50000.0f

    .line 87
    mul-float/2addr v2, v3

    .line 88
    const/high16 v4, 0x3f000000    # 0.5f

    .line 90
    add-float/2addr v2, v4

    .line 91
    float-to-int v2, v2

    .line 92
    int-to-short v2, v2

    .line 93
    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 96
    iget v2, p0, Landroidx/media3/extractor/mkv/f$e;->G:F

    .line 98
    mul-float/2addr v2, v3

    .line 99
    add-float/2addr v2, v4

    .line 100
    float-to-int v2, v2

    .line 101
    int-to-short v2, v2

    .line 102
    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 105
    iget v2, p0, Landroidx/media3/extractor/mkv/f$e;->H:F

    .line 107
    mul-float/2addr v2, v3

    .line 108
    add-float/2addr v2, v4

    .line 109
    float-to-int v2, v2

    .line 110
    int-to-short v2, v2

    .line 111
    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 114
    iget v2, p0, Landroidx/media3/extractor/mkv/f$e;->I:F

    .line 116
    mul-float/2addr v2, v3

    .line 117
    add-float/2addr v2, v4

    .line 118
    float-to-int v2, v2

    .line 119
    int-to-short v2, v2

    .line 120
    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 123
    iget v2, p0, Landroidx/media3/extractor/mkv/f$e;->J:F

    .line 125
    mul-float/2addr v2, v3

    .line 126
    add-float/2addr v2, v4

    .line 127
    float-to-int v2, v2

    .line 128
    int-to-short v2, v2

    .line 129
    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 132
    iget v2, p0, Landroidx/media3/extractor/mkv/f$e;->K:F

    .line 134
    mul-float/2addr v2, v3

    .line 135
    add-float/2addr v2, v4

    .line 136
    float-to-int v2, v2

    .line 137
    int-to-short v2, v2

    .line 138
    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 141
    iget v2, p0, Landroidx/media3/extractor/mkv/f$e;->L:F

    .line 143
    mul-float/2addr v2, v3

    .line 144
    add-float/2addr v2, v4

    .line 145
    float-to-int v2, v2

    .line 146
    int-to-short v2, v2

    .line 147
    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 150
    iget v2, p0, Landroidx/media3/extractor/mkv/f$e;->M:F

    .line 152
    mul-float/2addr v2, v3

    .line 153
    add-float/2addr v2, v4

    .line 154
    float-to-int v2, v2

    .line 155
    int-to-short v2, v2

    .line 156
    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 159
    iget v2, p0, Landroidx/media3/extractor/mkv/f$e;->N:F

    .line 161
    add-float/2addr v2, v4

    .line 162
    float-to-int v2, v2

    .line 163
    int-to-short v2, v2

    .line 164
    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 167
    iget v2, p0, Landroidx/media3/extractor/mkv/f$e;->O:F

    .line 169
    add-float/2addr v2, v4

    .line 170
    float-to-int v2, v2

    .line 171
    int-to-short v2, v2

    .line 172
    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 175
    iget v2, p0, Landroidx/media3/extractor/mkv/f$e;->D:I

    .line 177
    int-to-short v2, v2

    .line 178
    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 181
    iget v2, p0, Landroidx/media3/extractor/mkv/f$e;->E:I

    .line 183
    int-to-short v2, v2

    .line 184
    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 187
    return-object v0

    .line 188
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 189
    return-object v0
.end method

.method private l(Landroid/util/SparseArray;JJJ)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Ljava/util/List<",
            "Landroidx/media3/extractor/mkv/f$d$a;",
            ">;>;JJJ)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget v2, p0, Landroidx/media3/extractor/mkv/f$e;->e:I

    .line 5
    const/4 v3, 0x2

    .line 6
    if-eq v2, v3, :cond_0

    .line 8
    goto :goto_1

    .line 9
    :cond_0
    iget v2, p0, Landroidx/media3/extractor/mkv/f$e;->d:I

    .line 11
    invoke-virtual {p1, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    move-object v2, p1

    .line 16
    check-cast v2, Ljava/util/List;

    .line 18
    if-eqz v2, :cond_3

    .line 20
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_1

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    move-wide v3, p2

    .line 28
    move-wide v5, p4

    .line 29
    move-wide v7, p6

    .line 30
    invoke-static/range {v2 .. v8}, Landroidx/media3/extractor/mkv/f$e;->h(Ljava/util/List;JJJ)J

    .line 33
    move-result-wide p1

    .line 34
    const-wide p3, -0x7fffffffffffffffL    # -4.9E-324

    .line 39
    cmp-long p3, p1, p3

    .line 41
    if-eqz p3, :cond_3

    .line 43
    iget-object p3, p0, Landroidx/media3/extractor/mkv/f$e;->b0:Landroidx/media3/common/m0;

    .line 45
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    iget-object p3, p3, Landroidx/media3/common/m0;->l:Landroidx/media3/common/g1;

    .line 50
    new-instance p4, Landroidx/media3/extractor/metadata/e;

    .line 52
    invoke-direct {p4, p1, p2}, Landroidx/media3/extractor/metadata/e;-><init>(J)V

    .line 55
    if-nez p3, :cond_2

    .line 57
    new-instance p1, Landroidx/media3/common/g1;

    .line 59
    new-array p2, v1, [Landroidx/media3/common/g1$a;

    .line 61
    aput-object p4, p2, v0

    .line 63
    invoke-direct {p1, p2}, Landroidx/media3/common/g1;-><init>([Landroidx/media3/common/g1$a;)V

    .line 66
    goto :goto_0

    .line 67
    :cond_2
    new-array p1, v1, [Landroidx/media3/common/g1$a;

    .line 69
    aput-object p4, p1, v0

    .line 71
    invoke-virtual {p3, p1}, Landroidx/media3/common/g1;->a([Landroidx/media3/common/g1$a;)Landroidx/media3/common/g1;

    .line 74
    move-result-object p1

    .line 75
    :goto_0
    iget-object p2, p0, Landroidx/media3/extractor/mkv/f$e;->b0:Landroidx/media3/common/m0;

    .line 77
    invoke-virtual {p2}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 80
    move-result-object p2

    .line 81
    invoke-virtual {p2, p1}, Landroidx/media3/common/m0$b;->s0(Landroidx/media3/common/g1;)Landroidx/media3/common/m0$b;

    .line 84
    invoke-virtual {p2}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 87
    move-result-object p1

    .line 88
    iput-object p1, p0, Landroidx/media3/extractor/mkv/f$e;->b0:Landroidx/media3/common/m0;

    .line 90
    :cond_3
    :goto_1
    return-void
.end method

.method private static n(Landroidx/media3/common/util/s0;)Landroid/util/Pair;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/util/s0;",
            ")",
            "Landroid/util/Pair<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "[B>;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x10

    .line 3
    const/4 v1, 0x0

    .line 4
    :try_start_0
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 7
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->J()J

    .line 10
    move-result-wide v2

    .line 11
    const-wide/32 v4, 0x58564944

    .line 14
    cmp-long v0, v2, v4

    .line 16
    if-nez v0, :cond_0

    .line 18
    new-instance p0, Landroid/util/Pair;

    .line 20
    const-string v0, "video/divx"

    .line 22
    invoke-direct {p0, v0, v1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 25
    return-object p0

    .line 26
    :cond_0
    const-wide/32 v4, 0x33363248

    .line 29
    cmp-long v0, v2, v4

    .line 31
    if-nez v0, :cond_1

    .line 33
    new-instance p0, Landroid/util/Pair;

    .line 35
    const-string v0, "video/3gpp"

    .line 37
    invoke-direct {p0, v0, v1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 40
    return-object p0

    .line 41
    :cond_1
    const-wide/32 v4, 0x31435657

    .line 44
    cmp-long v0, v2, v4

    .line 46
    if-nez v0, :cond_4

    .line 48
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    .line 51
    move-result v0

    .line 52
    add-int/lit8 v0, v0, 0x14

    .line 54
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->f()[B

    .line 57
    move-result-object p0

    .line 58
    :goto_0
    array-length v2, p0

    .line 59
    add-int/lit8 v2, v2, -0x4

    .line 61
    if-ge v0, v2, :cond_3

    .line 63
    aget-byte v2, p0, v0

    .line 65
    if-nez v2, :cond_2

    .line 67
    add-int/lit8 v2, v0, 0x1

    .line 69
    aget-byte v2, p0, v2

    .line 71
    if-nez v2, :cond_2

    .line 73
    add-int/lit8 v2, v0, 0x2

    .line 75
    aget-byte v2, p0, v2

    .line 77
    const/4 v3, 0x1

    .line 78
    if-ne v2, v3, :cond_2

    .line 80
    add-int/lit8 v2, v0, 0x3

    .line 82
    aget-byte v2, p0, v2

    .line 84
    const/16 v3, 0xf

    .line 86
    if-ne v2, v3, :cond_2

    .line 88
    array-length v2, p0

    .line 89
    invoke-static {p0, v0, v2}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 92
    move-result-object p0

    .line 93
    new-instance v0, Landroid/util/Pair;

    .line 95
    const-string v2, "video/wvc1"

    .line 97
    invoke-static {p0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 100
    move-result-object p0

    .line 101
    invoke-direct {v0, v2, p0}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 104
    return-object v0

    .line 105
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 107
    goto :goto_0

    .line 108
    :cond_3
    const-string p0, "Failed to find FourCC VC1 initialization data"

    .line 110
    invoke-static {p0, v1}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 113
    move-result-object p0

    .line 114
    throw p0
    :try_end_0
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 115
    :cond_4
    const-string p0, "MatroskaExtractor"

    .line 117
    const-string v0, "Unknown FourCC. Setting mimeType to video/x-unknown"

    .line 119
    invoke-static {p0, v0}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 122
    new-instance p0, Landroid/util/Pair;

    .line 124
    const-string v0, "video/x-unknown"

    .line 126
    invoke-direct {p0, v0, v1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 129
    return-object p0

    .line 130
    :catch_0
    const-string p0, "Error parsing FourCC private data"

    .line 132
    invoke-static {p0, v1}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 135
    move-result-object p0

    .line 136
    throw p0
.end method

.method private static o(Landroidx/media3/common/util/s0;)Z
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->M()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    const v2, 0xfffe

    .line 12
    const/4 v3, 0x0

    .line 13
    if-ne v0, v2, :cond_1

    .line 15
    const/16 v0, 0x18

    .line 17
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 20
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->N()J

    .line 23
    move-result-wide v4

    .line 24
    invoke-static {}, Landroidx/media3/extractor/mkv/f;->i()Ljava/util/UUID;

    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Ljava/util/UUID;->getMostSignificantBits()J

    .line 31
    move-result-wide v6

    .line 32
    cmp-long v0, v4, v6

    .line 34
    if-nez v0, :cond_1

    .line 36
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->N()J

    .line 39
    move-result-wide v4

    .line 40
    invoke-static {}, Landroidx/media3/extractor/mkv/f;->i()Ljava/util/UUID;

    .line 43
    move-result-object p0

    .line 44
    invoke-virtual {p0}, Ljava/util/UUID;->getLeastSignificantBits()J

    .line 47
    move-result-wide v6
    :try_end_0
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    cmp-long p0, v4, v6

    .line 50
    if-nez p0, :cond_1

    .line 52
    return v1

    .line 53
    :cond_1
    return v3

    .line 54
    :catch_0
    const-string p0, "Error parsing MS/ACM codec private"

    .line 56
    const/4 v0, 0x0

    .line 57
    invoke-static {p0, v0}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 60
    move-result-object p0

    .line 61
    throw p0
.end method

.method private static p([B)Ljava/util/List;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B)",
            "Ljava/util/List<",
            "[B>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "Error parsing vorbis codec private"

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    :try_start_0
    aget-byte v3, p0, v2

    .line 7
    const/4 v4, 0x2

    .line 8
    if-ne v3, v4, :cond_5

    .line 10
    const/4 v3, 0x1

    .line 11
    move v6, v2

    .line 12
    move v5, v3

    .line 13
    :goto_0
    aget-byte v7, p0, v5

    .line 15
    and-int/lit16 v8, v7, 0xff

    .line 17
    const/16 v9, 0xff

    .line 19
    if-ne v8, v9, :cond_0

    .line 21
    add-int/lit16 v6, v6, 0xff

    .line 23
    add-int/lit8 v5, v5, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    add-int/2addr v5, v3

    .line 27
    and-int/2addr v7, v9

    .line 28
    add-int/2addr v6, v7

    .line 29
    move v7, v2

    .line 30
    :goto_1
    aget-byte v8, p0, v5

    .line 32
    and-int/lit16 v10, v8, 0xff

    .line 34
    if-ne v10, v9, :cond_1

    .line 36
    add-int/lit16 v7, v7, 0xff

    .line 38
    add-int/lit8 v5, v5, 0x1

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    add-int/2addr v5, v3

    .line 42
    and-int/2addr v8, v9

    .line 43
    add-int/2addr v7, v8

    .line 44
    aget-byte v8, p0, v5

    .line 46
    if-ne v8, v3, :cond_4

    .line 48
    new-array v3, v6, [B

    .line 50
    invoke-static {p0, v5, v3, v2, v6}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 53
    add-int/2addr v5, v6

    .line 54
    aget-byte v6, p0, v5

    .line 56
    const/4 v8, 0x3

    .line 57
    if-ne v6, v8, :cond_3

    .line 59
    add-int/2addr v5, v7

    .line 60
    aget-byte v6, p0, v5

    .line 62
    const/4 v7, 0x5

    .line 63
    if-ne v6, v7, :cond_2

    .line 65
    array-length v6, p0

    .line 66
    sub-int/2addr v6, v5

    .line 67
    new-array v6, v6, [B

    .line 69
    array-length v7, p0

    .line 70
    sub-int/2addr v7, v5

    .line 71
    invoke-static {p0, v5, v6, v2, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 74
    new-instance p0, Ljava/util/ArrayList;

    .line 76
    invoke-direct {p0, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 79
    invoke-virtual {p0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 82
    invoke-virtual {p0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 85
    return-object p0

    .line 86
    :cond_2
    invoke-static {v0, v1}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 89
    move-result-object p0

    .line 90
    throw p0

    .line 91
    :cond_3
    invoke-static {v0, v1}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 94
    move-result-object p0

    .line 95
    throw p0

    .line 96
    :cond_4
    invoke-static {v0, v1}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 99
    move-result-object p0

    .line 100
    throw p0

    .line 101
    :cond_5
    invoke-static {v0, v1}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 104
    move-result-object p0

    .line 105
    throw p0
    :try_end_0
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 106
    :catch_0
    invoke-static {v0, v1}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 109
    move-result-object p0

    .line 110
    throw p0
.end method

.method private r(Z)Z
    .locals 2

    .prologue
    .line 1
    const-string v0, "A_OPUS"

    .line 3
    iget-object v1, p0, Landroidx/media3/extractor/mkv/f$e;->c:Ljava/lang/String;

    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    return p1

    .line 12
    :cond_0
    iget p1, p0, Landroidx/media3/extractor/mkv/f$e;->g:I

    .line 14
    if-lez p1, :cond_1

    .line 16
    const/4 p1, 0x1

    .line 17
    return p1

    .line 18
    :cond_1
    const/4 p1, 0x0

    .line 19
    return p1
.end method


# virtual methods
.method public k(I)V
    .locals 20
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .annotation runtime Lxc/m;
        value = {
            "codecId"
        }
    .end annotation

    .prologue
    move-object/from16 v0, p0

    const/16 v1, 0x18

    const/16 v2, 0x10

    .line 1
    iget-object v5, v0, Landroidx/media3/extractor/mkv/f$e;->c:Ljava/lang/String;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v7, "application/dvbsubs"

    const-string v8, "application/vobsub"

    const-string v9, "application/pgs"

    const-string v11, "text/x-ssa"

    const-string v12, "text/vtt"

    const-string v13, "application/x-subrip"

    const/4 v14, 0x3

    const/16 v3, 0x8

    const-string v6, ". Setting mimeType to audio/x-unknown"

    const-string v17, "audio/raw"

    const-string v15, "MatroskaExtractor"

    const-string v18, "audio/x-unknown"

    const/4 v4, 0x0

    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    move-result v19

    sparse-switch v19, :sswitch_data_0

    :goto_0
    const/4 v5, -0x1

    goto/16 :goto_1

    :sswitch_0
    const-string v10, "A_OPUS"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_0

    goto :goto_0

    :cond_0
    const/16 v5, 0x21

    goto/16 :goto_1

    :sswitch_1
    const-string v10, "A_FLAC"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1

    goto :goto_0

    :cond_1
    const/16 v5, 0x20

    goto/16 :goto_1

    :sswitch_2
    const-string v10, "A_EAC3"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_2

    goto :goto_0

    :cond_2
    const/16 v5, 0x1f

    goto/16 :goto_1

    :sswitch_3
    const-string v10, "V_MPEG2"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_3

    goto :goto_0

    :cond_3
    const/16 v5, 0x1e

    goto/16 :goto_1

    :sswitch_4
    const-string v10, "S_TEXT/UTF8"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_4

    goto :goto_0

    :cond_4
    const/16 v5, 0x1d

    goto/16 :goto_1

    :sswitch_5
    const-string v10, "S_TEXT/WEBVTT"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_5

    goto :goto_0

    :cond_5
    const/16 v5, 0x1c

    goto/16 :goto_1

    :sswitch_6
    const-string v10, "V_MPEGH/ISO/HEVC"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_6

    goto :goto_0

    :cond_6
    const/16 v5, 0x1b

    goto/16 :goto_1

    :sswitch_7
    const-string v10, "S_TEXT/SSA"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_7

    goto :goto_0

    :cond_7
    const/16 v5, 0x1a

    goto/16 :goto_1

    :sswitch_8
    const-string v10, "S_TEXT/ASS"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_8

    goto :goto_0

    :cond_8
    const/16 v5, 0x19

    goto/16 :goto_1

    :sswitch_9
    const-string v10, "A_PCM/INT/LIT"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_9

    goto/16 :goto_0

    :cond_9
    move v5, v1

    goto/16 :goto_1

    :sswitch_a
    const-string v10, "A_PCM/INT/BIG"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_a

    goto/16 :goto_0

    :cond_a
    const/16 v5, 0x17

    goto/16 :goto_1

    :sswitch_b
    const-string v10, "A_PCM/FLOAT/IEEE"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_b

    goto/16 :goto_0

    :cond_b
    const/16 v5, 0x16

    goto/16 :goto_1

    :sswitch_c
    const-string v10, "A_DTS/EXPRESS"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_c

    goto/16 :goto_0

    :cond_c
    const/16 v5, 0x15

    goto/16 :goto_1

    :sswitch_d
    const-string v10, "V_THEORA"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_d

    goto/16 :goto_0

    :cond_d
    const/16 v5, 0x14

    goto/16 :goto_1

    :sswitch_e
    const-string v10, "S_HDMV/PGS"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_e

    goto/16 :goto_0

    :cond_e
    const/16 v5, 0x13

    goto/16 :goto_1

    :sswitch_f
    const-string v10, "V_VP9"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_f

    goto/16 :goto_0

    :cond_f
    const/16 v5, 0x12

    goto/16 :goto_1

    :sswitch_10
    const-string v10, "V_VP8"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_10

    goto/16 :goto_0

    :cond_10
    const/16 v5, 0x11

    goto/16 :goto_1

    :sswitch_11
    const-string v10, "V_AV1"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_11

    goto/16 :goto_0

    :cond_11
    move v5, v2

    goto/16 :goto_1

    :sswitch_12
    const-string v10, "A_DTS"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_12

    goto/16 :goto_0

    :cond_12
    const/16 v5, 0xf

    goto/16 :goto_1

    :sswitch_13
    const-string v10, "A_AC3"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_13

    goto/16 :goto_0

    :cond_13
    const/16 v5, 0xe

    goto/16 :goto_1

    :sswitch_14
    const-string v10, "A_AAC"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_14

    goto/16 :goto_0

    :cond_14
    const/16 v5, 0xd

    goto/16 :goto_1

    :sswitch_15
    const-string v10, "A_DTS/LOSSLESS"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_15

    goto/16 :goto_0

    :cond_15
    const/16 v5, 0xc

    goto/16 :goto_1

    :sswitch_16
    const-string v10, "S_VOBSUB"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_16

    goto/16 :goto_0

    :cond_16
    const/16 v5, 0xb

    goto/16 :goto_1

    :sswitch_17
    const-string v10, "V_MPEG4/ISO/AVC"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_17

    goto/16 :goto_0

    :cond_17
    const/16 v5, 0xa

    goto/16 :goto_1

    :sswitch_18
    const-string v10, "V_MPEG4/ISO/ASP"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_18

    goto/16 :goto_0

    :cond_18
    const/16 v5, 0x9

    goto/16 :goto_1

    :sswitch_19
    const-string v10, "S_DVBSUB"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_19

    goto/16 :goto_0

    :cond_19
    move v5, v3

    goto/16 :goto_1

    :sswitch_1a
    const-string v10, "V_MS/VFW/FOURCC"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1a

    goto/16 :goto_0

    :cond_1a
    const/4 v5, 0x7

    goto :goto_1

    :sswitch_1b
    const-string v10, "A_MPEG/L3"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1b

    goto/16 :goto_0

    :cond_1b
    const/4 v5, 0x6

    goto :goto_1

    :sswitch_1c
    const-string v10, "A_MPEG/L2"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1c

    goto/16 :goto_0

    :cond_1c
    const/4 v5, 0x5

    goto :goto_1

    :sswitch_1d
    const-string v10, "A_VORBIS"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1d

    goto/16 :goto_0

    :cond_1d
    const/4 v5, 0x4

    goto :goto_1

    :sswitch_1e
    const-string v10, "A_TRUEHD"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1e

    goto/16 :goto_0

    :cond_1e
    move v5, v14

    goto :goto_1

    :sswitch_1f
    const-string v10, "A_MS/ACM"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1f

    goto/16 :goto_0

    :cond_1f
    const/4 v5, 0x2

    goto :goto_1

    :sswitch_20
    const-string v10, "V_MPEG4/ISO/SP"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_20

    goto/16 :goto_0

    :cond_20
    const/4 v5, 0x1

    goto :goto_1

    :sswitch_21
    const-string v10, "V_MPEG4/ISO/AP"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_21

    goto/16 :goto_0

    :cond_21
    const/4 v5, 0x0

    :goto_1
    packed-switch v5, :pswitch_data_0

    .line 2
    const-string v1, "Unrecognized codec identifier."

    invoke-static {v1, v4}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    .line 3
    :pswitch_0
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1, v14}, Ljava/util/ArrayList;-><init>(I)V

    .line 4
    iget-object v2, v0, Landroidx/media3/extractor/mkv/f$e;->c:Ljava/lang/String;

    invoke-direct {v0, v2}, Landroidx/media3/extractor/mkv/f$e;->i(Ljava/lang/String;)[B

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 5
    invoke-static {v3}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v2

    sget-object v5, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v2, v5}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v2

    iget-wide v14, v0, Landroidx/media3/extractor/mkv/f$e;->T:J

    invoke-virtual {v2, v14, v15}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v2

    .line 6
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 7
    invoke-static {v3}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v2

    invoke-virtual {v2, v5}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v2

    iget-wide v5, v0, Landroidx/media3/extractor/mkv/f$e;->U:J

    invoke-virtual {v2, v5, v6}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v2

    .line 8
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 9
    const-string v17, "audio/opus"

    const/16 v6, 0x1680

    move-object v2, v4

    const/4 v5, 0x0

    :goto_2
    const/4 v14, -0x1

    goto/16 :goto_11

    .line 10
    :pswitch_1
    iget-object v1, v0, Landroidx/media3/extractor/mkv/f$e;->c:Ljava/lang/String;

    invoke-direct {v0, v1}, Landroidx/media3/extractor/mkv/f$e;->i(Ljava/lang/String;)[B

    move-result-object v1

    invoke-static {v1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 11
    const-string v17, "audio/flac"

    :goto_3
    move-object v2, v4

    :goto_4
    const/4 v5, 0x0

    :goto_5
    const/4 v6, -0x1

    goto :goto_2

    .line 12
    :pswitch_2
    const-string v17, "audio/eac3"

    :goto_6
    move-object v1, v4

    move-object v2, v1

    goto :goto_4

    .line 13
    :pswitch_3
    const-string v17, "video/mpeg2"

    goto :goto_6

    :pswitch_4
    move-object v1, v4

    move-object v2, v1

    move-object/from16 v17, v13

    goto :goto_4

    :pswitch_5
    move-object v1, v4

    move-object v2, v1

    move-object/from16 v17, v12

    goto :goto_4

    .line 14
    :pswitch_6
    new-instance v1, Landroidx/media3/common/util/s0;

    iget-object v2, v0, Landroidx/media3/extractor/mkv/f$e;->c:Ljava/lang/String;

    invoke-direct {v0, v2}, Landroidx/media3/extractor/mkv/f$e;->i(Ljava/lang/String;)[B

    move-result-object v2

    invoke-direct {v1, v2}, Landroidx/media3/common/util/s0;-><init>([B)V

    invoke-static {v1}, Landroidx/media3/extractor/l0;->a(Landroidx/media3/common/util/s0;)Landroidx/media3/extractor/l0;

    move-result-object v1

    .line 15
    iget-object v2, v1, Landroidx/media3/extractor/l0;->a:Ljava/util/List;

    .line 16
    iget v3, v1, Landroidx/media3/extractor/l0;->b:I

    iput v3, v0, Landroidx/media3/extractor/mkv/f$e;->c0:I

    .line 17
    iget-object v1, v1, Landroidx/media3/extractor/l0;->p:Ljava/lang/String;

    .line 18
    const-string v17, "video/hevc"

    :goto_7
    move-object v5, v2

    move-object v2, v1

    move-object v1, v5

    goto :goto_4

    .line 19
    :pswitch_7
    invoke-static {}, Landroidx/media3/extractor/mkv/f;->j()[B

    move-result-object v1

    iget-object v2, v0, Landroidx/media3/extractor/mkv/f$e;->c:Ljava/lang/String;

    invoke-direct {v0, v2}, Landroidx/media3/extractor/mkv/f$e;->i(Ljava/lang/String;)[B

    move-result-object v2

    invoke-static {v1, v2}, Lcom/google/common/collect/k6;->M(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/k6;

    move-result-object v1

    move-object v2, v4

    move-object/from16 v17, v11

    goto :goto_4

    .line 20
    :pswitch_8
    iget v1, v0, Landroidx/media3/extractor/mkv/f$e;->R:I

    invoke-static {v1}, Landroidx/media3/common/util/r1;->H0(I)I

    move-result v14

    if-nez v14, :cond_22

    .line 21
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Unsupported little endian PCM bit depth: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v2, v0, Landroidx/media3/extractor/mkv/f$e;->R:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v15, v1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    :goto_8
    move-object v1, v4

    move-object v2, v1

    move-object/from16 v17, v18

    goto :goto_4

    :cond_22
    :goto_9
    move-object v1, v4

    move-object v2, v1

    const/4 v5, 0x0

    :goto_a
    const/4 v6, -0x1

    goto/16 :goto_11

    .line 22
    :pswitch_9
    iget v5, v0, Landroidx/media3/extractor/mkv/f$e;->R:I

    if-ne v5, v3, :cond_23

    goto :goto_9

    :cond_23
    if-ne v5, v2, :cond_24

    const/high16 v14, 0x10000000

    goto :goto_9

    :cond_24
    if-ne v5, v1, :cond_25

    const/high16 v14, 0x50000000

    goto :goto_9

    :cond_25
    const/16 v1, 0x20

    if-ne v5, v1, :cond_26

    const/high16 v14, 0x60000000

    goto :goto_9

    .line 23
    :cond_26
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Unsupported big endian PCM bit depth: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v2, v0, Landroidx/media3/extractor/mkv/f$e;->R:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v15, v1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_8

    .line 24
    :pswitch_a
    iget v1, v0, Landroidx/media3/extractor/mkv/f$e;->R:I

    const/16 v2, 0x20

    if-ne v1, v2, :cond_27

    move-object v1, v4

    move-object v2, v1

    const/4 v5, 0x0

    const/4 v6, -0x1

    const/4 v14, 0x4

    goto/16 :goto_11

    .line 25
    :cond_27
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Unsupported floating point PCM bit depth: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v2, v0, Landroidx/media3/extractor/mkv/f$e;->R:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v15, v1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_8

    .line 26
    :pswitch_b
    const-string v17, "video/x-unknown"

    goto/16 :goto_6

    :pswitch_c
    move-object v1, v4

    move-object v2, v1

    move-object/from16 v17, v9

    goto/16 :goto_4

    .line 27
    :pswitch_d
    iget-object v1, v0, Landroidx/media3/extractor/mkv/f$e;->l:[B

    if-nez v1, :cond_28

    move-object v1, v4

    goto :goto_b

    :cond_28
    invoke-static {v1}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    move-result-object v1

    .line 28
    :goto_b
    const-string v17, "video/x-vnd.on2.vp9"

    goto/16 :goto_3

    .line 29
    :pswitch_e
    const-string v17, "video/x-vnd.on2.vp8"

    goto/16 :goto_6

    .line 30
    :pswitch_f
    iget-object v1, v0, Landroidx/media3/extractor/mkv/f$e;->l:[B

    if-nez v1, :cond_29

    move-object v1, v4

    goto :goto_c

    :cond_29
    invoke-static {v1}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    move-result-object v1

    .line 31
    :goto_c
    const-string v17, "video/av01"

    goto/16 :goto_3

    :pswitch_10
    const/4 v1, 0x1

    .line 32
    iput-boolean v1, v0, Landroidx/media3/extractor/mkv/f$e;->W:Z

    .line 33
    const-string v17, "audio/vnd.dts"

    goto/16 :goto_6

    .line 34
    :pswitch_11
    const-string v17, "audio/ac3"

    goto/16 :goto_6

    .line 35
    :pswitch_12
    iget-object v1, v0, Landroidx/media3/extractor/mkv/f$e;->c:Ljava/lang/String;

    invoke-direct {v0, v1}, Landroidx/media3/extractor/mkv/f$e;->i(Ljava/lang/String;)[B

    move-result-object v1

    invoke-static {v1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 36
    iget-object v2, v0, Landroidx/media3/extractor/mkv/f$e;->l:[B

    invoke-static {v2}, Landroidx/media3/extractor/a;->f([B)Landroidx/media3/extractor/a$c;

    move-result-object v2

    .line 37
    iget v3, v2, Landroidx/media3/extractor/a$c;->a:I

    iput v3, v0, Landroidx/media3/extractor/mkv/f$e;->S:I

    .line 38
    iget v3, v2, Landroidx/media3/extractor/a$c;->b:I

    iput v3, v0, Landroidx/media3/extractor/mkv/f$e;->Q:I

    .line 39
    iget-object v2, v2, Landroidx/media3/extractor/a$c;->c:Ljava/lang/String;

    .line 40
    const-string v17, "audio/mp4a-latm"

    goto/16 :goto_4

    .line 41
    :pswitch_13
    const-string v17, "audio/vnd.dts.hd"

    goto/16 :goto_6

    .line 42
    :pswitch_14
    iget-object v1, v0, Landroidx/media3/extractor/mkv/f$e;->c:Ljava/lang/String;

    invoke-direct {v0, v1}, Landroidx/media3/extractor/mkv/f$e;->i(Ljava/lang/String;)[B

    move-result-object v1

    invoke-static {v1}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    move-result-object v1

    move-object v2, v4

    move-object/from16 v17, v8

    goto/16 :goto_4

    .line 43
    :pswitch_15
    new-instance v1, Landroidx/media3/common/util/s0;

    iget-object v2, v0, Landroidx/media3/extractor/mkv/f$e;->c:Ljava/lang/String;

    invoke-direct {v0, v2}, Landroidx/media3/extractor/mkv/f$e;->i(Ljava/lang/String;)[B

    move-result-object v2

    invoke-direct {v1, v2}, Landroidx/media3/common/util/s0;-><init>([B)V

    invoke-static {v1}, Landroidx/media3/extractor/d;->b(Landroidx/media3/common/util/s0;)Landroidx/media3/extractor/d;

    move-result-object v1

    .line 44
    iget-object v2, v1, Landroidx/media3/extractor/d;->a:Ljava/util/List;

    .line 45
    iget v3, v1, Landroidx/media3/extractor/d;->b:I

    iput v3, v0, Landroidx/media3/extractor/mkv/f$e;->c0:I

    .line 46
    iget-object v1, v1, Landroidx/media3/extractor/d;->l:Ljava/lang/String;

    .line 47
    const-string v17, "video/avc"

    goto/16 :goto_7

    :pswitch_16
    const/4 v1, 0x4

    .line 48
    new-array v2, v1, [B

    .line 49
    iget-object v3, v0, Landroidx/media3/extractor/mkv/f$e;->c:Ljava/lang/String;

    invoke-direct {v0, v3}, Landroidx/media3/extractor/mkv/f$e;->i(Ljava/lang/String;)[B

    move-result-object v3

    const/4 v5, 0x0

    invoke-static {v3, v5, v2, v5, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 50
    invoke-static {v2}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    move-result-object v1

    move-object v2, v4

    move-object/from16 v17, v7

    goto/16 :goto_5

    :pswitch_17
    const/4 v5, 0x0

    .line 51
    new-instance v1, Landroidx/media3/common/util/s0;

    iget-object v2, v0, Landroidx/media3/extractor/mkv/f$e;->c:Ljava/lang/String;

    .line 52
    invoke-direct {v0, v2}, Landroidx/media3/extractor/mkv/f$e;->i(Ljava/lang/String;)[B

    move-result-object v2

    invoke-direct {v1, v2}, Landroidx/media3/common/util/s0;-><init>([B)V

    invoke-static {v1}, Landroidx/media3/extractor/mkv/f$e;->n(Landroidx/media3/common/util/s0;)Landroid/util/Pair;

    move-result-object v1

    .line 53
    iget-object v2, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    move-object/from16 v17, v2

    check-cast v17, Ljava/lang/String;

    .line 54
    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    :goto_d
    move-object v2, v4

    goto/16 :goto_5

    :pswitch_18
    const/4 v5, 0x0

    .line 55
    const-string v17, "audio/mpeg"

    :goto_e
    move-object v1, v4

    move-object v2, v1

    const/16 v6, 0x1000

    goto/16 :goto_2

    :pswitch_19
    const/4 v5, 0x0

    .line 56
    const-string v17, "audio/mpeg-L2"

    goto :goto_e

    :pswitch_1a
    const/4 v5, 0x0

    .line 57
    iget-object v1, v0, Landroidx/media3/extractor/mkv/f$e;->c:Ljava/lang/String;

    invoke-direct {v0, v1}, Landroidx/media3/extractor/mkv/f$e;->i(Ljava/lang/String;)[B

    move-result-object v1

    invoke-static {v1}, Landroidx/media3/extractor/mkv/f$e;->p([B)Ljava/util/List;

    move-result-object v1

    .line 58
    const-string v17, "audio/vorbis"

    const/16 v6, 0x2000

    move-object v2, v4

    goto/16 :goto_2

    :pswitch_1b
    const/4 v5, 0x0

    .line 59
    new-instance v1, Landroidx/media3/extractor/b1;

    invoke-direct {v1}, Landroidx/media3/extractor/b1;-><init>()V

    iput-object v1, v0, Landroidx/media3/extractor/mkv/f$e;->V:Landroidx/media3/extractor/b1;

    .line 60
    const-string v17, "audio/true-hd"

    move-object v1, v4

    move-object v2, v1

    goto/16 :goto_5

    :pswitch_1c
    const/4 v5, 0x0

    .line 61
    new-instance v1, Landroidx/media3/common/util/s0;

    iget-object v2, v0, Landroidx/media3/extractor/mkv/f$e;->c:Ljava/lang/String;

    invoke-direct {v0, v2}, Landroidx/media3/extractor/mkv/f$e;->i(Ljava/lang/String;)[B

    move-result-object v2

    invoke-direct {v1, v2}, Landroidx/media3/common/util/s0;-><init>([B)V

    invoke-static {v1}, Landroidx/media3/extractor/mkv/f$e;->o(Landroidx/media3/common/util/s0;)Z

    move-result v1

    if-eqz v1, :cond_2b

    .line 62
    iget v1, v0, Landroidx/media3/extractor/mkv/f$e;->R:I

    invoke-static {v1}, Landroidx/media3/common/util/r1;->H0(I)I

    move-result v14

    if-nez v14, :cond_2a

    .line 63
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Unsupported PCM bit depth: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v2, v0, Landroidx/media3/extractor/mkv/f$e;->R:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v15, v1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    :goto_f
    move-object v1, v4

    move-object v2, v1

    move-object/from16 v17, v18

    goto/16 :goto_5

    :cond_2a
    move-object v1, v4

    move-object v2, v1

    goto/16 :goto_a

    .line 64
    :cond_2b
    const-string v1, "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown"

    invoke-static {v15, v1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_f

    :pswitch_1d
    const/4 v5, 0x0

    .line 65
    iget-object v1, v0, Landroidx/media3/extractor/mkv/f$e;->l:[B

    if-nez v1, :cond_2c

    move-object v1, v4

    goto :goto_10

    :cond_2c
    invoke-static {v1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 66
    :goto_10
    const-string v17, "video/mp4v-es"

    goto :goto_d

    .line 67
    :goto_11
    iget-object v3, v0, Landroidx/media3/extractor/mkv/f$e;->P:[B

    if-eqz v3, :cond_2d

    .line 68
    new-instance v3, Landroidx/media3/common/util/s0;

    iget-object v10, v0, Landroidx/media3/extractor/mkv/f$e;->P:[B

    invoke-direct {v3, v10}, Landroidx/media3/common/util/s0;-><init>([B)V

    .line 69
    invoke-static {v3}, Landroidx/media3/container/a;->a(Landroidx/media3/common/util/s0;)Landroidx/media3/container/a;

    move-result-object v3

    if-eqz v3, :cond_2d

    .line 70
    iget-object v2, v3, Landroidx/media3/container/a;->c:Ljava/lang/String;

    .line 71
    const-string v17, "video/dolby-vision"

    :cond_2d
    move-object/from16 v3, v17

    .line 72
    iget-boolean v10, v0, Landroidx/media3/extractor/mkv/f$e;->Y:Z

    .line 73
    iget-boolean v15, v0, Landroidx/media3/extractor/mkv/f$e;->X:Z

    if-eqz v15, :cond_2e

    const/16 v16, 0x2

    goto :goto_12

    :cond_2e
    move/from16 v16, v5

    :goto_12
    or-int v10, v10, v16

    .line 74
    new-instance v15, Landroidx/media3/common/m0$b;

    invoke-direct {v15}, Landroidx/media3/common/m0$b;-><init>()V

    .line 75
    invoke-static {v3}, Landroidx/media3/common/h1;->r(Ljava/lang/String;)Z

    move-result v16

    if-eqz v16, :cond_2f

    .line 76
    iget v4, v0, Landroidx/media3/extractor/mkv/f$e;->Q:I

    .line 77
    invoke-virtual {v15, v4}, Landroidx/media3/common/m0$b;->U(I)Landroidx/media3/common/m0$b;

    iget v4, v0, Landroidx/media3/extractor/mkv/f$e;->S:I

    .line 78
    invoke-virtual {v15, v4}, Landroidx/media3/common/m0$b;->B0(I)Landroidx/media3/common/m0$b;

    .line 79
    invoke-virtual {v15, v14}, Landroidx/media3/common/m0$b;->t0(I)Landroidx/media3/common/m0$b;

    goto/16 :goto_17

    .line 80
    :cond_2f
    invoke-static {v3}, Landroidx/media3/common/h1;->w(Ljava/lang/String;)Z

    move-result v14

    if-eqz v14, :cond_3b

    .line 81
    iget v7, v0, Landroidx/media3/extractor/mkv/f$e;->s:I

    if-nez v7, :cond_32

    .line 82
    iget v7, v0, Landroidx/media3/extractor/mkv/f$e;->q:I

    const/4 v8, -0x1

    if-ne v7, v8, :cond_30

    iget v7, v0, Landroidx/media3/extractor/mkv/f$e;->n:I

    :cond_30
    iput v7, v0, Landroidx/media3/extractor/mkv/f$e;->q:I

    .line 83
    iget v7, v0, Landroidx/media3/extractor/mkv/f$e;->r:I

    if-ne v7, v8, :cond_31

    iget v7, v0, Landroidx/media3/extractor/mkv/f$e;->o:I

    :cond_31
    iput v7, v0, Landroidx/media3/extractor/mkv/f$e;->r:I

    goto :goto_13

    :cond_32
    const/4 v8, -0x1

    .line 84
    :goto_13
    iget v7, v0, Landroidx/media3/extractor/mkv/f$e;->q:I

    if-eq v7, v8, :cond_33

    iget v9, v0, Landroidx/media3/extractor/mkv/f$e;->r:I

    if-eq v9, v8, :cond_33

    .line 85
    iget v11, v0, Landroidx/media3/extractor/mkv/f$e;->o:I

    mul-int/2addr v11, v7

    int-to-float v7, v11

    iget v11, v0, Landroidx/media3/extractor/mkv/f$e;->n:I

    mul-int/2addr v11, v9

    int-to-float v9, v11

    div-float/2addr v7, v9

    goto :goto_14

    :cond_33
    const/high16 v7, -0x40800000    # -1.0f

    .line 86
    :goto_14
    iget-boolean v9, v0, Landroidx/media3/extractor/mkv/f$e;->z:Z

    if-eqz v9, :cond_34

    .line 87
    invoke-direct {v0}, Landroidx/media3/extractor/mkv/f$e;->j()[B

    move-result-object v4

    .line 88
    new-instance v9, Landroidx/media3/common/a0$b;

    invoke-direct {v9}, Landroidx/media3/common/a0$b;-><init>()V

    iget v11, v0, Landroidx/media3/extractor/mkv/f$e;->A:I

    .line 89
    invoke-virtual {v9, v11}, Landroidx/media3/common/a0$b;->d(I)Landroidx/media3/common/a0$b;

    iget v11, v0, Landroidx/media3/extractor/mkv/f$e;->C:I

    .line 90
    invoke-virtual {v9, v11}, Landroidx/media3/common/a0$b;->c(I)Landroidx/media3/common/a0$b;

    iget v11, v0, Landroidx/media3/extractor/mkv/f$e;->B:I

    .line 91
    invoke-virtual {v9, v11}, Landroidx/media3/common/a0$b;->e(I)Landroidx/media3/common/a0$b;

    .line 92
    invoke-virtual {v9, v4}, Landroidx/media3/common/a0$b;->f([B)Landroidx/media3/common/a0$b;

    iget v4, v0, Landroidx/media3/extractor/mkv/f$e;->p:I

    .line 93
    invoke-virtual {v9, v4}, Landroidx/media3/common/a0$b;->g(I)Landroidx/media3/common/a0$b;

    iget v4, v0, Landroidx/media3/extractor/mkv/f$e;->p:I

    .line 94
    invoke-virtual {v9, v4}, Landroidx/media3/common/a0$b;->b(I)Landroidx/media3/common/a0$b;

    .line 95
    invoke-virtual {v9}, Landroidx/media3/common/a0$b;->a()Landroidx/media3/common/a0;

    move-result-object v4

    .line 96
    :cond_34
    iget-object v9, v0, Landroidx/media3/extractor/mkv/f$e;->b:Ljava/lang/String;

    if-eqz v9, :cond_35

    invoke-static {}, Landroidx/media3/extractor/mkv/f;->k()Ljava/util/Map;

    move-result-object v9

    iget-object v11, v0, Landroidx/media3/extractor/mkv/f$e;->b:Ljava/lang/String;

    invoke-interface {v9, v11}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_35

    .line 97
    invoke-static {}, Landroidx/media3/extractor/mkv/f;->k()Ljava/util/Map;

    move-result-object v8

    iget-object v9, v0, Landroidx/media3/extractor/mkv/f$e;->b:Ljava/lang/String;

    invoke-interface {v8, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Integer;

    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v8

    .line 98
    :cond_35
    iget v9, v0, Landroidx/media3/extractor/mkv/f$e;->t:I

    if-nez v9, :cond_3a

    iget v9, v0, Landroidx/media3/extractor/mkv/f$e;->u:F

    const/4 v11, 0x0

    .line 99
    invoke-static {v9, v11}, Ljava/lang/Float;->compare(FF)I

    move-result v9

    if-nez v9, :cond_3a

    iget v9, v0, Landroidx/media3/extractor/mkv/f$e;->v:F

    .line 100
    invoke-static {v9, v11}, Ljava/lang/Float;->compare(FF)I

    move-result v9

    if-nez v9, :cond_3a

    .line 101
    iget v9, v0, Landroidx/media3/extractor/mkv/f$e;->w:F

    invoke-static {v9, v11}, Ljava/lang/Float;->compare(FF)I

    move-result v9

    if-nez v9, :cond_36

    goto :goto_16

    .line 102
    :cond_36
    iget v5, v0, Landroidx/media3/extractor/mkv/f$e;->w:F

    const/high16 v9, 0x42b40000    # 90.0f

    invoke-static {v5, v9}, Ljava/lang/Float;->compare(FF)I

    move-result v5

    if-nez v5, :cond_37

    const/16 v5, 0x5a

    goto :goto_16

    .line 103
    :cond_37
    iget v5, v0, Landroidx/media3/extractor/mkv/f$e;->w:F

    const/high16 v9, -0x3ccc0000    # -180.0f

    invoke-static {v5, v9}, Ljava/lang/Float;->compare(FF)I

    move-result v5

    if-eqz v5, :cond_39

    iget v5, v0, Landroidx/media3/extractor/mkv/f$e;->w:F

    const/high16 v9, 0x43340000    # 180.0f

    .line 104
    invoke-static {v5, v9}, Ljava/lang/Float;->compare(FF)I

    move-result v5

    if-nez v5, :cond_38

    goto :goto_15

    .line 105
    :cond_38
    iget v5, v0, Landroidx/media3/extractor/mkv/f$e;->w:F

    const/high16 v9, -0x3d4c0000    # -90.0f

    invoke-static {v5, v9}, Ljava/lang/Float;->compare(FF)I

    move-result v5

    if-nez v5, :cond_3a

    const/16 v5, 0x10e

    goto :goto_16

    :cond_39
    :goto_15
    const/16 v5, 0xb4

    goto :goto_16

    :cond_3a
    move v5, v8

    .line 106
    :goto_16
    iget v8, v0, Landroidx/media3/extractor/mkv/f$e;->n:I

    .line 107
    invoke-virtual {v15, v8}, Landroidx/media3/common/m0$b;->H0(I)Landroidx/media3/common/m0$b;

    iget v8, v0, Landroidx/media3/extractor/mkv/f$e;->o:I

    .line 108
    invoke-virtual {v15, v8}, Landroidx/media3/common/m0$b;->i0(I)Landroidx/media3/common/m0$b;

    .line 109
    invoke-virtual {v15, v7}, Landroidx/media3/common/m0$b;->v0(F)Landroidx/media3/common/m0$b;

    .line 110
    invoke-virtual {v15, v5}, Landroidx/media3/common/m0$b;->z0(I)Landroidx/media3/common/m0$b;

    iget-object v5, v0, Landroidx/media3/extractor/mkv/f$e;->x:[B

    .line 111
    invoke-virtual {v15, v5}, Landroidx/media3/common/m0$b;->x0([B)Landroidx/media3/common/m0$b;

    iget v5, v0, Landroidx/media3/extractor/mkv/f$e;->y:I

    .line 112
    invoke-virtual {v15, v5}, Landroidx/media3/common/m0$b;->D0(I)Landroidx/media3/common/m0$b;

    .line 113
    invoke-virtual {v15, v4}, Landroidx/media3/common/m0$b;->W(Landroidx/media3/common/a0;)Landroidx/media3/common/m0$b;

    goto :goto_17

    .line 114
    :cond_3b
    invoke-virtual {v13, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_3d

    .line 115
    invoke-virtual {v11, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_3d

    .line 116
    invoke-virtual {v12, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_3d

    .line 117
    invoke-virtual {v8, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_3d

    .line 118
    invoke-virtual {v9, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_3d

    .line 119
    invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3c

    goto :goto_17

    .line 120
    :cond_3c
    const-string v1, "Unexpected MIME type."

    invoke-static {v1, v4}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    .line 121
    :cond_3d
    :goto_17
    iget-object v4, v0, Landroidx/media3/extractor/mkv/f$e;->b:Ljava/lang/String;

    if-eqz v4, :cond_3e

    invoke-static {}, Landroidx/media3/extractor/mkv/f;->k()Ljava/util/Map;

    move-result-object v4

    iget-object v5, v0, Landroidx/media3/extractor/mkv/f$e;->b:Ljava/lang/String;

    invoke-interface {v4, v5}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_3e

    .line 122
    iget-object v4, v0, Landroidx/media3/extractor/mkv/f$e;->b:Ljava/lang/String;

    invoke-virtual {v15, v4}, Landroidx/media3/common/m0$b;->m0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    :cond_3e
    move/from16 v4, p1

    .line 123
    invoke-virtual {v15, v4}, Landroidx/media3/common/m0$b;->j0(I)Landroidx/media3/common/m0$b;

    .line 124
    iget-boolean v4, v0, Landroidx/media3/extractor/mkv/f$e;->a:Z

    if-eqz v4, :cond_3f

    const-string v4, "video/webm"

    goto :goto_18

    :cond_3f
    const-string v4, "video/x-matroska"

    :goto_18
    invoke-virtual {v15, v4}, Landroidx/media3/common/m0$b;->X(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 125
    invoke-virtual {v15, v3}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 126
    invoke-virtual {v15, v6}, Landroidx/media3/common/m0$b;->p0(I)Landroidx/media3/common/m0$b;

    iget-object v3, v0, Landroidx/media3/extractor/mkv/f$e;->Z:Ljava/lang/String;

    .line 127
    invoke-virtual {v15, v3}, Landroidx/media3/common/m0$b;->o0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 128
    invoke-virtual {v15, v10}, Landroidx/media3/common/m0$b;->C0(I)Landroidx/media3/common/m0$b;

    .line 129
    invoke-virtual {v15, v1}, Landroidx/media3/common/m0$b;->l0(Ljava/util/List;)Landroidx/media3/common/m0$b;

    .line 130
    invoke-virtual {v15, v2}, Landroidx/media3/common/m0$b;->V(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    iget-object v1, v0, Landroidx/media3/extractor/mkv/f$e;->m:Landroidx/media3/common/DrmInitData;

    .line 131
    invoke-virtual {v15, v1}, Landroidx/media3/common/m0$b;->d0(Landroidx/media3/common/DrmInitData;)Landroidx/media3/common/m0$b;

    .line 132
    invoke-virtual {v15}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    move-result-object v1

    iput-object v1, v0, Landroidx/media3/extractor/mkv/f$e;->b0:Landroidx/media3/common/m0;

    return-void

    .line 1
    :sswitch_data_0
    .sparse-switch
        -0x7ce7f5de -> :sswitch_21
        -0x7ce7f3b0 -> :sswitch_20
        -0x76567dc0 -> :sswitch_1f
        -0x6a615338 -> :sswitch_1e
        -0x672350af -> :sswitch_1d
        -0x585f4fce -> :sswitch_1c
        -0x585f4fcd -> :sswitch_1b
        -0x51dc40b2 -> :sswitch_1a
        -0x37a9c464 -> :sswitch_19
        -0x2016c535 -> :sswitch_18
        -0x2016c4e5 -> :sswitch_17
        -0x19552dbd -> :sswitch_16
        -0x1538b2ba -> :sswitch_15
        0x3c02325 -> :sswitch_14
        0x3c02353 -> :sswitch_13
        0x3c030c5 -> :sswitch_12
        0x4e81333 -> :sswitch_11
        0x4e86155 -> :sswitch_10
        0x4e86156 -> :sswitch_f
        0x5e8da3e -> :sswitch_e
        0x1a8350d6 -> :sswitch_d
        0x2056f406 -> :sswitch_c
        0x25e26ee2 -> :sswitch_b
        0x2b45174d -> :sswitch_a
        0x2b453ce4 -> :sswitch_9
        0x2c0618eb -> :sswitch_8
        0x2c065c6b -> :sswitch_7
        0x32fdf009 -> :sswitch_6
        0x3e4ca2d8 -> :sswitch_5
        0x54c61e47 -> :sswitch_4
        0x6bd6c624 -> :sswitch_3
        0x7446132a -> :sswitch_2
        0x7446b0a6 -> :sswitch_1
        0x744ad97d -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1d
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_1d
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_10
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public m()V
    .locals 3
    .annotation runtime Lxc/m;
        value = {
            "output"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mkv/f$e;->V:Landroidx/media3/extractor/b1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v1, p0, Landroidx/media3/extractor/mkv/f$e;->a0:Landroidx/media3/extractor/a1;

    .line 7
    iget-object v2, p0, Landroidx/media3/extractor/mkv/f$e;->k:Landroidx/media3/extractor/a1$a;

    .line 9
    invoke-virtual {v0, v1, v2}, Landroidx/media3/extractor/b1;->a(Landroidx/media3/extractor/a1;Landroidx/media3/extractor/a1$a;)V

    .line 12
    :cond_0
    return-void
.end method

.method public q()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mkv/f$e;->V:Landroidx/media3/extractor/b1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/media3/extractor/b1;->b()V

    .line 8
    :cond_0
    return-void
.end method
