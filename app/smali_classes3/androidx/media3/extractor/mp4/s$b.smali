.class final Landroidx/media3/extractor/mp4/s$b;
.super Ljava/lang/Object;
.source "Mp4Extractor.java"

# interfaces
.implements Landroidx/media3/extractor/z0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/extractor/mp4/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "b"
.end annotation


# instance fields
.field private final a:J

.field private final b:[Landroidx/media3/extractor/mp4/s$c;

.field private final c:I


# direct methods
.method public constructor <init>(J[Landroidx/media3/extractor/mp4/s$c;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/media3/extractor/mp4/s$b;->a:J

    .line 6
    iput-object p3, p0, Landroidx/media3/extractor/mp4/s$b;->b:[Landroidx/media3/extractor/mp4/s$c;

    .line 8
    iput p4, p0, Landroidx/media3/extractor/mp4/s$b;->c:I

    .line 10
    return-void
.end method


# virtual methods
.method public b(J)Landroidx/media3/extractor/s0$a;
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Landroidx/media3/extractor/mp4/s$b;->i(JI)Landroidx/media3/extractor/s0$a;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public d()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public e(I)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public i(JI)Landroidx/media3/extractor/s0$a;
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-wide/from16 v1, p1

    .line 5
    move/from16 v3, p3

    .line 7
    iget-object v4, v0, Landroidx/media3/extractor/mp4/s$b;->b:[Landroidx/media3/extractor/mp4/s$c;

    .line 9
    array-length v5, v4

    .line 10
    if-nez v5, :cond_0

    .line 12
    new-instance v1, Landroidx/media3/extractor/s0$a;

    .line 14
    sget-object v2, Landroidx/media3/extractor/t0;->c:Landroidx/media3/extractor/t0;

    .line 16
    invoke-direct {v1, v2, v2}, Landroidx/media3/extractor/s0$a;-><init>(Landroidx/media3/extractor/t0;Landroidx/media3/extractor/t0;)V

    .line 19
    return-object v1

    .line 20
    :cond_0
    const/4 v5, -0x1

    .line 21
    if-eq v3, v5, :cond_1

    .line 23
    move v6, v3

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget v6, v0, Landroidx/media3/extractor/mp4/s$b;->c:I

    .line 27
    :goto_0
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 32
    const-wide/16 v9, -0x1

    .line 34
    if-eq v6, v5, :cond_3

    .line 36
    aget-object v4, v4, v6

    .line 38
    iget-object v4, v4, Landroidx/media3/extractor/mp4/s$c;->b:Landroidx/media3/extractor/mp4/b0;

    .line 40
    invoke-static {v4, v1, v2}, Landroidx/media3/extractor/mp4/s;->m(Landroidx/media3/extractor/mp4/b0;J)I

    .line 43
    move-result v6

    .line 44
    if-ne v6, v5, :cond_2

    .line 46
    new-instance v1, Landroidx/media3/extractor/s0$a;

    .line 48
    sget-object v2, Landroidx/media3/extractor/t0;->c:Landroidx/media3/extractor/t0;

    .line 50
    invoke-direct {v1, v2, v2}, Landroidx/media3/extractor/s0$a;-><init>(Landroidx/media3/extractor/t0;Landroidx/media3/extractor/t0;)V

    .line 53
    return-object v1

    .line 54
    :cond_2
    iget-object v11, v4, Landroidx/media3/extractor/mp4/b0;->f:[J

    .line 56
    aget-wide v12, v11, v6

    .line 58
    iget-object v11, v4, Landroidx/media3/extractor/mp4/b0;->c:[J

    .line 60
    aget-wide v14, v11, v6

    .line 62
    cmp-long v11, v12, v1

    .line 64
    if-gez v11, :cond_4

    .line 66
    iget v11, v4, Landroidx/media3/extractor/mp4/b0;->b:I

    .line 68
    add-int/lit8 v11, v11, -0x1

    .line 70
    if-ge v6, v11, :cond_4

    .line 72
    invoke-virtual {v4, v1, v2}, Landroidx/media3/extractor/mp4/b0;->b(J)I

    .line 75
    move-result v1

    .line 76
    if-eq v1, v5, :cond_4

    .line 78
    if-eq v1, v6, :cond_4

    .line 80
    iget-object v2, v4, Landroidx/media3/extractor/mp4/b0;->f:[J

    .line 82
    aget-wide v9, v2, v1

    .line 84
    iget-object v2, v4, Landroidx/media3/extractor/mp4/b0;->c:[J

    .line 86
    aget-wide v1, v2, v1

    .line 88
    goto :goto_1

    .line 89
    :cond_3
    const-wide v14, 0x7fffffffffffffffL

    .line 94
    move-wide v12, v1

    .line 95
    :cond_4
    move-wide v1, v9

    .line 96
    move-wide v9, v7

    .line 97
    :goto_1
    if-ne v3, v5, :cond_7

    .line 99
    const/4 v3, 0x0

    .line 100
    :goto_2
    iget-object v4, v0, Landroidx/media3/extractor/mp4/s$b;->b:[Landroidx/media3/extractor/mp4/s$c;

    .line 102
    array-length v5, v4

    .line 103
    if-ge v3, v5, :cond_7

    .line 105
    iget v5, v0, Landroidx/media3/extractor/mp4/s$b;->c:I

    .line 107
    if-eq v3, v5, :cond_6

    .line 109
    aget-object v4, v4, v3

    .line 111
    iget-object v4, v4, Landroidx/media3/extractor/mp4/s$c;->b:Landroidx/media3/extractor/mp4/b0;

    .line 113
    invoke-static {v4, v12, v13, v14, v15}, Landroidx/media3/extractor/mp4/s;->n(Landroidx/media3/extractor/mp4/b0;JJ)J

    .line 116
    move-result-wide v5

    .line 117
    cmp-long v11, v9, v7

    .line 119
    if-eqz v11, :cond_5

    .line 121
    invoke-static {v4, v9, v10, v1, v2}, Landroidx/media3/extractor/mp4/s;->n(Landroidx/media3/extractor/mp4/b0;JJ)J

    .line 124
    move-result-wide v1

    .line 125
    :cond_5
    move-wide v14, v5

    .line 126
    :cond_6
    add-int/lit8 v3, v3, 0x1

    .line 128
    goto :goto_2

    .line 129
    :cond_7
    new-instance v3, Landroidx/media3/extractor/t0;

    .line 131
    invoke-direct {v3, v12, v13, v14, v15}, Landroidx/media3/extractor/t0;-><init>(JJ)V

    .line 134
    cmp-long v4, v9, v7

    .line 136
    if-nez v4, :cond_8

    .line 138
    new-instance v1, Landroidx/media3/extractor/s0$a;

    .line 140
    invoke-direct {v1, v3, v3}, Landroidx/media3/extractor/s0$a;-><init>(Landroidx/media3/extractor/t0;Landroidx/media3/extractor/t0;)V

    .line 143
    return-object v1

    .line 144
    :cond_8
    new-instance v4, Landroidx/media3/extractor/t0;

    .line 146
    invoke-direct {v4, v9, v10, v1, v2}, Landroidx/media3/extractor/t0;-><init>(JJ)V

    .line 149
    new-instance v1, Landroidx/media3/extractor/s0$a;

    .line 151
    invoke-direct {v1, v3, v4}, Landroidx/media3/extractor/s0$a;-><init>(Landroidx/media3/extractor/t0;Landroidx/media3/extractor/t0;)V

    .line 154
    return-object v1
.end method

.method public k()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/mp4/s$b;->a:J

    .line 3
    return-wide v0
.end method
