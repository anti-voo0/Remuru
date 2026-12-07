.class final Landroidx/media3/extractor/mp3/k;
.super Ljava/lang/Object;
.source "XingFrame.java"


# instance fields
.field public final a:Landroidx/media3/extractor/o0$a;

.field public final b:J

.field public final c:J

.field public final d:Landroidx/media3/extractor/mp3/h;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field public final e:I

.field public final f:I

.field public final g:[J
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method private constructor <init>(Landroidx/media3/extractor/o0$a;JJ[JLandroidx/media3/extractor/mp3/h;II)V
    .locals 1
    .param p6    # [J
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p7    # Landroidx/media3/extractor/mp3/h;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/media3/extractor/o0$a;

    .line 6
    invoke-direct {v0, p1}, Landroidx/media3/extractor/o0$a;-><init>(Landroidx/media3/extractor/o0$a;)V

    .line 9
    iput-object v0, p0, Landroidx/media3/extractor/mp3/k;->a:Landroidx/media3/extractor/o0$a;

    .line 11
    iput-wide p2, p0, Landroidx/media3/extractor/mp3/k;->b:J

    .line 13
    iput-wide p4, p0, Landroidx/media3/extractor/mp3/k;->c:J

    .line 15
    iput-object p6, p0, Landroidx/media3/extractor/mp3/k;->g:[J

    .line 17
    iput-object p7, p0, Landroidx/media3/extractor/mp3/k;->d:Landroidx/media3/extractor/mp3/h;

    .line 19
    iput p8, p0, Landroidx/media3/extractor/mp3/k;->e:I

    .line 21
    iput p9, p0, Landroidx/media3/extractor/mp3/k;->f:I

    .line 23
    return-void
.end method

.method public static c(Landroidx/media3/extractor/o0$a;Landroidx/media3/common/util/s0;)Landroidx/media3/extractor/mp3/k;
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->B()I

    .line 6
    move-result v1

    .line 7
    and-int/lit8 v2, v1, 0x1

    .line 9
    const/4 v3, -0x1

    .line 10
    if-eqz v2, :cond_0

    .line 12
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->Y()I

    .line 15
    move-result v2

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move v2, v3

    .line 18
    :goto_0
    and-int/lit8 v4, v1, 0x2

    .line 20
    if-eqz v4, :cond_1

    .line 22
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->W()J

    .line 25
    move-result-wide v4

    .line 26
    :goto_1
    move-wide v10, v4

    .line 27
    goto :goto_2

    .line 28
    :cond_1
    const-wide/16 v4, -0x1

    .line 30
    goto :goto_1

    .line 31
    :goto_2
    and-int/lit8 v4, v1, 0x4

    .line 33
    const/4 v5, 0x0

    .line 34
    const/4 v6, 0x4

    .line 35
    if-ne v4, v6, :cond_3

    .line 37
    const/16 v4, 0x64

    .line 39
    new-array v7, v4, [J

    .line 41
    const/4 v8, 0x0

    .line 42
    :goto_3
    if-ge v8, v4, :cond_2

    .line 44
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    .line 47
    move-result v9

    .line 48
    int-to-long v12, v9

    .line 49
    aput-wide v12, v7, v8

    .line 51
    add-int/lit8 v8, v8, 0x1

    .line 53
    goto :goto_3

    .line 54
    :cond_2
    move-object v12, v7

    .line 55
    goto :goto_4

    .line 56
    :cond_3
    move-object v12, v5

    .line 57
    :goto_4
    and-int/lit8 v1, v1, 0x8

    .line 59
    if-eqz v1, :cond_4

    .line 61
    invoke-virtual {v0, v6}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 64
    :cond_4
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->a()I

    .line 67
    move-result v1

    .line 68
    const/16 v4, 0x18

    .line 70
    if-lt v1, v4, :cond_5

    .line 72
    const/16 v1, 0xb

    .line 74
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 77
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->A()F

    .line 80
    move-result v1

    .line 81
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->c0()I

    .line 84
    move-result v3

    .line 85
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->c0()I

    .line 88
    move-result v4

    .line 89
    invoke-static {v1, v3, v4}, Landroidx/media3/extractor/mp3/h;->d(FII)Landroidx/media3/extractor/mp3/h;

    .line 92
    move-result-object v5

    .line 93
    const/4 v1, 0x2

    .line 94
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 97
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->X()I

    .line 100
    move-result v0

    .line 101
    const v1, 0xfff000

    .line 104
    and-int/2addr v1, v0

    .line 105
    shr-int/lit8 v3, v1, 0xc

    .line 107
    and-int/lit16 v0, v0, 0xfff

    .line 109
    move v15, v0

    .line 110
    move v14, v3

    .line 111
    :goto_5
    move-object v13, v5

    .line 112
    goto :goto_6

    .line 113
    :cond_5
    move v14, v3

    .line 114
    move v15, v14

    .line 115
    goto :goto_5

    .line 116
    :goto_6
    new-instance v6, Landroidx/media3/extractor/mp3/k;

    .line 118
    int-to-long v8, v2

    .line 119
    move-object/from16 v7, p0

    .line 121
    invoke-direct/range {v6 .. v15}, Landroidx/media3/extractor/mp3/k;-><init>(Landroidx/media3/extractor/o0$a;JJ[JLandroidx/media3/extractor/mp3/h;II)V

    .line 124
    return-object v6
.end method


# virtual methods
.method public a()J
    .locals 5

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/mp3/k;->b:J

    .line 3
    const-wide/16 v2, -0x1

    .line 5
    cmp-long v2, v0, v2

    .line 7
    if-eqz v2, :cond_1

    .line 9
    const-wide/16 v2, 0x0

    .line 11
    cmp-long v2, v0, v2

    .line 13
    if-nez v2, :cond_0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v2, p0, Landroidx/media3/extractor/mp3/k;->a:Landroidx/media3/extractor/o0$a;

    .line 18
    iget v3, v2, Landroidx/media3/extractor/o0$a;->g:I

    .line 20
    int-to-long v3, v3

    .line 21
    mul-long/2addr v0, v3

    .line 22
    const-wide/16 v3, 0x1

    .line 24
    sub-long/2addr v0, v3

    .line 25
    iget v2, v2, Landroidx/media3/extractor/o0$a;->d:I

    .line 27
    invoke-static {v0, v1, v2}, Landroidx/media3/common/util/r1;->k2(JI)J

    .line 30
    move-result-wide v0

    .line 31
    return-wide v0

    .line 32
    :cond_1
    :goto_0
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 37
    return-wide v0
.end method

.method public b()Landroidx/media3/common/g1;
    .locals 4
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mp3/k;->d:Landroidx/media3/extractor/mp3/h;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v1, Landroidx/media3/common/g1;

    .line 7
    const/4 v2, 0x1

    .line 8
    new-array v2, v2, [Landroidx/media3/common/g1$a;

    .line 10
    const/4 v3, 0x0

    .line 11
    aput-object v0, v2, v3

    .line 13
    invoke-direct {v1, v2}, Landroidx/media3/common/g1;-><init>([Landroidx/media3/common/g1$a;)V

    .line 16
    return-object v1

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return-object v0
.end method
