.class final Landroidx/media3/extractor/mp3/l;
.super Ljava/lang/Object;
.source "XingSeeker.java"

# interfaces
.implements Landroidx/media3/extractor/mp3/i;


# static fields
.field private static final h:Ljava/lang/String;


# instance fields
.field private final a:J

.field private final b:I

.field private final c:J

.field private final d:I

.field private final e:J

.field private final f:J

.field private final g:[J
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "XingSeeker"

    sput-object v0, Landroidx/media3/extractor/mp3/l;->h:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>(JIJIJ[J)V
    .locals 0
    .param p9    # [J
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/media3/extractor/mp3/l;->a:J

    .line 6
    iput p3, p0, Landroidx/media3/extractor/mp3/l;->b:I

    .line 8
    iput-wide p4, p0, Landroidx/media3/extractor/mp3/l;->c:J

    .line 10
    iput p6, p0, Landroidx/media3/extractor/mp3/l;->d:I

    .line 12
    iput-wide p7, p0, Landroidx/media3/extractor/mp3/l;->e:J

    .line 14
    iput-object p9, p0, Landroidx/media3/extractor/mp3/l;->g:[J

    .line 16
    const-wide/16 p3, -0x1

    .line 18
    cmp-long p5, p7, p3

    .line 20
    if-nez p5, :cond_0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    add-long p3, p1, p7

    .line 25
    :goto_0
    iput-wide p3, p0, Landroidx/media3/extractor/mp3/l;->f:J

    .line 27
    return-void
.end method

.method public static c(Landroidx/media3/extractor/mp3/k;JJ)Landroidx/media3/extractor/mp3/l;
    .locals 10
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/extractor/mp3/k;->a()J

    .line 4
    move-result-wide v4

    .line 5
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    cmp-long v0, v4, v0

    .line 12
    if-nez v0, :cond_0

    .line 14
    const/4 p0, 0x0

    .line 15
    return-object p0

    .line 16
    :cond_0
    iget-wide v0, p0, Landroidx/media3/extractor/mp3/k;->c:J

    .line 18
    const-wide/16 v2, -0x1

    .line 20
    cmp-long v6, v0, v2

    .line 22
    if-eqz v6, :cond_1

    .line 24
    cmp-long v2, p3, v2

    .line 26
    if-eqz v2, :cond_1

    .line 28
    add-long v2, p1, v0

    .line 30
    cmp-long v2, v2, p3

    .line 32
    if-eqz v2, :cond_1

    .line 34
    sub-long/2addr p3, p1

    .line 35
    const-string v0, "Data size mismatch between stream ("

    .line 37
    const-string v1, ") and Xing frame ("

    .line 39
    invoke-static {v0, p3, p4, v1}, Landroidx/compose/runtime/snapshots/p0;->a(Ljava/lang/String;JLjava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    move-result-object v0

    .line 43
    iget-wide v1, p0, Landroidx/media3/extractor/mp3/k;->c:J

    .line 45
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 48
    const-string v1, "), using smaller value."

    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    move-result-object v0

    .line 57
    const-string v1, "XingSeeker"

    .line 59
    invoke-static {v1, v0}, Landroidx/media3/common/util/c0;->h(Ljava/lang/String;Ljava/lang/String;)V

    .line 62
    iget-wide v0, p0, Landroidx/media3/extractor/mp3/k;->c:J

    .line 64
    invoke-static {v0, v1, p3, p4}, Ljava/lang/Math;->min(JJ)J

    .line 67
    move-result-wide v0

    .line 68
    :cond_1
    move-wide v7, v0

    .line 69
    new-instance v0, Landroidx/media3/extractor/mp3/l;

    .line 71
    iget-object p3, p0, Landroidx/media3/extractor/mp3/k;->a:Landroidx/media3/extractor/o0$a;

    .line 73
    iget v3, p3, Landroidx/media3/extractor/o0$a;->c:I

    .line 75
    iget v6, p3, Landroidx/media3/extractor/o0$a;->f:I

    .line 77
    iget-object v9, p0, Landroidx/media3/extractor/mp3/k;->g:[J

    .line 79
    move-wide v1, p1

    .line 80
    invoke-direct/range {v0 .. v9}, Landroidx/media3/extractor/mp3/l;-><init>(JIJIJ[J)V

    .line 83
    return-object v0
.end method

.method private l(I)J
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/mp3/l;->c:J

    .line 3
    int-to-long v2, p1

    .line 4
    mul-long/2addr v0, v2

    .line 5
    const-wide/16 v2, 0x64

    .line 7
    div-long/2addr v0, v2

    .line 8
    return-wide v0
.end method


# virtual methods
.method public a(J)J
    .locals 11

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/mp3/l;->a:J

    .line 3
    sub-long/2addr p1, v0

    .line 4
    invoke-virtual {p0}, Landroidx/media3/extractor/mp3/l;->d()Z

    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_3

    .line 10
    iget v0, p0, Landroidx/media3/extractor/mp3/l;->b:I

    .line 12
    int-to-long v0, v0

    .line 13
    cmp-long v0, p1, v0

    .line 15
    if-gtz v0, :cond_0

    .line 17
    goto :goto_2

    .line 18
    :cond_0
    iget-object v0, p0, Landroidx/media3/extractor/mp3/l;->g:[J

    .line 20
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    long-to-double p1, p1

    .line 24
    const-wide/high16 v1, 0x4070000000000000L    # 256.0

    .line 26
    mul-double/2addr p1, v1

    .line 27
    iget-wide v1, p0, Landroidx/media3/extractor/mp3/l;->e:J

    .line 29
    long-to-double v1, v1

    .line 30
    div-double/2addr p1, v1

    .line 31
    double-to-long v1, p1

    .line 32
    const/4 v3, 0x1

    .line 33
    invoke-static {v0, v1, v2, v3, v3}, Landroidx/media3/common/util/r1;->n([JJZZ)I

    .line 36
    move-result v1

    .line 37
    invoke-direct {p0, v1}, Landroidx/media3/extractor/mp3/l;->l(I)J

    .line 40
    move-result-wide v2

    .line 41
    aget-wide v4, v0, v1

    .line 43
    add-int/lit8 v6, v1, 0x1

    .line 45
    invoke-direct {p0, v6}, Landroidx/media3/extractor/mp3/l;->l(I)J

    .line 48
    move-result-wide v7

    .line 49
    const/16 v9, 0x63

    .line 51
    if-ne v1, v9, :cond_1

    .line 53
    const-wide/16 v0, 0x100

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    aget-wide v9, v0, v6

    .line 58
    move-wide v0, v9

    .line 59
    :goto_0
    cmp-long v6, v4, v0

    .line 61
    if-nez v6, :cond_2

    .line 63
    const-wide/16 p1, 0x0

    .line 65
    goto :goto_1

    .line 66
    :cond_2
    long-to-double v9, v4

    .line 67
    sub-double/2addr p1, v9

    .line 68
    sub-long/2addr v0, v4

    .line 69
    long-to-double v0, v0

    .line 70
    div-double/2addr p1, v0

    .line 71
    :goto_1
    sub-long/2addr v7, v2

    .line 72
    long-to-double v0, v7

    .line 73
    mul-double/2addr p1, v0

    .line 74
    invoke-static {p1, p2}, Ljava/lang/Math;->round(D)J

    .line 77
    move-result-wide p1

    .line 78
    add-long/2addr p1, v2

    .line 79
    return-wide p1

    .line 80
    :cond_3
    :goto_2
    const-wide/16 p1, 0x0

    .line 82
    return-wide p1
.end method

.method public b(J)Landroidx/media3/extractor/s0$a;
    .locals 20

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-virtual {v0}, Landroidx/media3/extractor/mp3/l;->d()Z

    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 9
    new-instance v1, Landroidx/media3/extractor/s0$a;

    .line 11
    new-instance v2, Landroidx/media3/extractor/t0;

    .line 13
    iget-wide v3, v0, Landroidx/media3/extractor/mp3/l;->a:J

    .line 15
    iget v5, v0, Landroidx/media3/extractor/mp3/l;->b:I

    .line 17
    int-to-long v5, v5

    .line 18
    add-long/2addr v3, v5

    .line 19
    const-wide/16 v5, 0x0

    .line 21
    invoke-direct {v2, v5, v6, v3, v4}, Landroidx/media3/extractor/t0;-><init>(JJ)V

    .line 24
    invoke-direct {v1, v2, v2}, Landroidx/media3/extractor/s0$a;-><init>(Landroidx/media3/extractor/t0;Landroidx/media3/extractor/t0;)V

    .line 27
    return-object v1

    .line 28
    :cond_0
    const-wide/16 v9, 0x0

    .line 30
    iget-wide v11, v0, Landroidx/media3/extractor/mp3/l;->c:J

    .line 32
    move-wide/from16 v7, p1

    .line 34
    invoke-static/range {v7 .. v12}, Landroidx/media3/common/util/r1;->y(JJJ)J

    .line 37
    move-result-wide v1

    .line 38
    long-to-double v3, v1

    .line 39
    const-wide/high16 v5, 0x4059000000000000L    # 100.0

    .line 41
    mul-double/2addr v3, v5

    .line 42
    iget-wide v7, v0, Landroidx/media3/extractor/mp3/l;->c:J

    .line 44
    long-to-double v7, v7

    .line 45
    div-double/2addr v3, v7

    .line 46
    const-wide/16 v7, 0x0

    .line 48
    cmpg-double v9, v3, v7

    .line 50
    const-wide/high16 v10, 0x4070000000000000L    # 256.0

    .line 52
    if-gtz v9, :cond_1

    .line 54
    goto :goto_1

    .line 55
    :cond_1
    cmpl-double v5, v3, v5

    .line 57
    if-ltz v5, :cond_2

    .line 59
    move-wide v7, v10

    .line 60
    goto :goto_1

    .line 61
    :cond_2
    double-to-int v5, v3

    .line 62
    iget-object v6, v0, Landroidx/media3/extractor/mp3/l;->g:[J

    .line 64
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    aget-wide v7, v6, v5

    .line 69
    long-to-double v14, v7

    .line 70
    const/16 v7, 0x63

    .line 72
    if-ne v5, v7, :cond_3

    .line 74
    move-wide v12, v10

    .line 75
    goto :goto_0

    .line 76
    :cond_3
    add-int/lit8 v7, v5, 0x1

    .line 78
    aget-wide v7, v6, v7

    .line 80
    long-to-double v6, v7

    .line 81
    move-wide v12, v6

    .line 82
    :goto_0
    int-to-double v5, v5

    .line 83
    sub-double v16, v3, v5

    .line 85
    move-wide/from16 v18, v14

    .line 87
    invoke-static/range {v12 .. v19}, Lb0/f;->a(DDDD)D

    .line 90
    move-result-wide v7

    .line 91
    :goto_1
    div-double/2addr v7, v10

    .line 92
    iget-wide v3, v0, Landroidx/media3/extractor/mp3/l;->e:J

    .line 94
    long-to-double v3, v3

    .line 95
    mul-double/2addr v7, v3

    .line 96
    invoke-static {v7, v8}, Ljava/lang/Math;->round(D)J

    .line 99
    move-result-wide v9

    .line 100
    iget v3, v0, Landroidx/media3/extractor/mp3/l;->b:I

    .line 102
    int-to-long v11, v3

    .line 103
    iget-wide v3, v0, Landroidx/media3/extractor/mp3/l;->e:J

    .line 105
    const-wide/16 v5, 0x1

    .line 107
    sub-long v13, v3, v5

    .line 109
    invoke-static/range {v9 .. v14}, Landroidx/media3/common/util/r1;->y(JJJ)J

    .line 112
    move-result-wide v3

    .line 113
    new-instance v5, Landroidx/media3/extractor/s0$a;

    .line 115
    new-instance v6, Landroidx/media3/extractor/t0;

    .line 117
    iget-wide v7, v0, Landroidx/media3/extractor/mp3/l;->a:J

    .line 119
    add-long/2addr v7, v3

    .line 120
    invoke-direct {v6, v1, v2, v7, v8}, Landroidx/media3/extractor/t0;-><init>(JJ)V

    .line 123
    invoke-direct {v5, v6, v6}, Landroidx/media3/extractor/s0$a;-><init>(Landroidx/media3/extractor/t0;Landroidx/media3/extractor/t0;)V

    .line 126
    return-object v5
.end method

.method public d()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mp3/l;->g:[J

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public f()J
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/mp3/l;->a:J

    .line 3
    iget v2, p0, Landroidx/media3/extractor/mp3/l;->b:I

    .line 5
    int-to-long v2, v2

    .line 6
    add-long/2addr v0, v2

    .line 7
    return-wide v0
.end method

.method public h()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/mp3/l;->f:J

    .line 3
    return-wide v0
.end method

.method public j()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/mp3/l;->d:I

    .line 3
    return v0
.end method

.method public k()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/mp3/l;->c:J

    .line 3
    return-wide v0
.end method
