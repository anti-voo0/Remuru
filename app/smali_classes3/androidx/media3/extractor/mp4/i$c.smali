.class final Landroidx/media3/extractor/mp4/i$c;
.super Ljava/lang/Object;
.source "FragmentedMp4Extractor.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/extractor/mp4/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "c"
.end annotation


# static fields
.field private static final n:I = 0x8


# instance fields
.field public final a:Landroidx/media3/extractor/a1;

.field public final b:Landroidx/media3/extractor/mp4/a0;

.field public final c:Landroidx/media3/common/util/s0;

.field public d:Landroidx/media3/extractor/mp4/b0;

.field public e:Landroidx/media3/extractor/mp4/c;

.field public f:I

.field public g:I

.field public h:I

.field public i:I

.field private final j:Landroidx/media3/common/m0;

.field private final k:Landroidx/media3/common/util/s0;

.field private final l:Landroidx/media3/common/util/s0;

.field private m:Z


# direct methods
.method public constructor <init>(Landroidx/media3/extractor/a1;Landroidx/media3/extractor/mp4/b0;Landroidx/media3/extractor/mp4/c;Landroidx/media3/common/m0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/extractor/mp4/i$c;->a:Landroidx/media3/extractor/a1;

    .line 6
    iput-object p2, p0, Landroidx/media3/extractor/mp4/i$c;->d:Landroidx/media3/extractor/mp4/b0;

    .line 8
    iput-object p3, p0, Landroidx/media3/extractor/mp4/i$c;->e:Landroidx/media3/extractor/mp4/c;

    .line 10
    iput-object p4, p0, Landroidx/media3/extractor/mp4/i$c;->j:Landroidx/media3/common/m0;

    .line 12
    new-instance p1, Landroidx/media3/extractor/mp4/a0;

    .line 14
    invoke-direct {p1}, Landroidx/media3/extractor/mp4/a0;-><init>()V

    .line 17
    iput-object p1, p0, Landroidx/media3/extractor/mp4/i$c;->b:Landroidx/media3/extractor/mp4/a0;

    .line 19
    new-instance p1, Landroidx/media3/common/util/s0;

    .line 21
    invoke-direct {p1}, Landroidx/media3/common/util/s0;-><init>()V

    .line 24
    iput-object p1, p0, Landroidx/media3/extractor/mp4/i$c;->c:Landroidx/media3/common/util/s0;

    .line 26
    new-instance p1, Landroidx/media3/common/util/s0;

    .line 28
    const/4 p4, 0x1

    .line 29
    invoke-direct {p1, p4}, Landroidx/media3/common/util/s0;-><init>(I)V

    .line 32
    iput-object p1, p0, Landroidx/media3/extractor/mp4/i$c;->k:Landroidx/media3/common/util/s0;

    .line 34
    new-instance p1, Landroidx/media3/common/util/s0;

    .line 36
    invoke-direct {p1}, Landroidx/media3/common/util/s0;-><init>()V

    .line 39
    iput-object p1, p0, Landroidx/media3/extractor/mp4/i$c;->l:Landroidx/media3/common/util/s0;

    .line 41
    invoke-virtual {p0, p2, p3}, Landroidx/media3/extractor/mp4/i$c;->j(Landroidx/media3/extractor/mp4/b0;Landroidx/media3/extractor/mp4/c;)V

    .line 44
    return-void
.end method

.method static synthetic a(Landroidx/media3/extractor/mp4/i$c;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/extractor/mp4/i$c;->m:Z

    .line 3
    return p0
.end method

.method static synthetic b(Landroidx/media3/extractor/mp4/i$c;Z)Z
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/extractor/mp4/i$c;->m:Z

    .line 3
    return p1
.end method


# virtual methods
.method public c()I
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/extractor/mp4/i$c;->m:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i$c;->d:Landroidx/media3/extractor/mp4/b0;

    .line 7
    iget-object v0, v0, Landroidx/media3/extractor/mp4/b0;->g:[I

    .line 9
    iget v1, p0, Landroidx/media3/extractor/mp4/i$c;->f:I

    .line 11
    aget v0, v0, v1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i$c;->b:Landroidx/media3/extractor/mp4/a0;

    .line 16
    iget-object v0, v0, Landroidx/media3/extractor/mp4/a0;->k:[Z

    .line 18
    iget v1, p0, Landroidx/media3/extractor/mp4/i$c;->f:I

    .line 20
    aget-boolean v0, v0, v1

    .line 22
    if-eqz v0, :cond_1

    .line 24
    const/4 v0, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 v0, 0x0

    .line 27
    :goto_0
    invoke-virtual {p0}, Landroidx/media3/extractor/mp4/i$c;->g()Landroidx/media3/extractor/mp4/z;

    .line 30
    move-result-object v1

    .line 31
    if-eqz v1, :cond_2

    .line 33
    const/high16 v1, 0x40000000    # 2.0f

    .line 35
    or-int/2addr v0, v1

    .line 36
    :cond_2
    return v0
.end method

.method public d()J
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/extractor/mp4/i$c;->m:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i$c;->d:Landroidx/media3/extractor/mp4/b0;

    .line 7
    iget-object v0, v0, Landroidx/media3/extractor/mp4/b0;->c:[J

    .line 9
    iget v1, p0, Landroidx/media3/extractor/mp4/i$c;->f:I

    .line 11
    aget-wide v1, v0, v1

    .line 13
    return-wide v1

    .line 14
    :cond_0
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i$c;->b:Landroidx/media3/extractor/mp4/a0;

    .line 16
    iget-object v0, v0, Landroidx/media3/extractor/mp4/a0;->g:[J

    .line 18
    iget v1, p0, Landroidx/media3/extractor/mp4/i$c;->h:I

    .line 20
    aget-wide v1, v0, v1

    .line 22
    return-wide v1
.end method

.method public e()J
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/extractor/mp4/i$c;->m:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i$c;->d:Landroidx/media3/extractor/mp4/b0;

    .line 7
    iget-object v0, v0, Landroidx/media3/extractor/mp4/b0;->f:[J

    .line 9
    iget v1, p0, Landroidx/media3/extractor/mp4/i$c;->f:I

    .line 11
    aget-wide v1, v0, v1

    .line 13
    return-wide v1

    .line 14
    :cond_0
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i$c;->b:Landroidx/media3/extractor/mp4/a0;

    .line 16
    iget v1, p0, Landroidx/media3/extractor/mp4/i$c;->f:I

    .line 18
    iget-object v0, v0, Landroidx/media3/extractor/mp4/a0;->j:[J

    .line 20
    aget-wide v1, v0, v1

    .line 22
    return-wide v1
.end method

.method public f()I
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/extractor/mp4/i$c;->m:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i$c;->d:Landroidx/media3/extractor/mp4/b0;

    .line 7
    iget-object v0, v0, Landroidx/media3/extractor/mp4/b0;->d:[I

    .line 9
    iget v1, p0, Landroidx/media3/extractor/mp4/i$c;->f:I

    .line 11
    aget v0, v0, v1

    .line 13
    return v0

    .line 14
    :cond_0
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i$c;->b:Landroidx/media3/extractor/mp4/a0;

    .line 16
    iget-object v0, v0, Landroidx/media3/extractor/mp4/a0;->i:[I

    .line 18
    iget v1, p0, Landroidx/media3/extractor/mp4/i$c;->f:I

    .line 20
    aget v0, v0, v1

    .line 22
    return v0
.end method

.method public g()Landroidx/media3/extractor/mp4/z;
    .locals 3
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/extractor/mp4/i$c;->m:Z

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return-object v1

    .line 7
    :cond_0
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i$c;->b:Landroidx/media3/extractor/mp4/a0;

    .line 9
    iget-object v0, v0, Landroidx/media3/extractor/mp4/a0;->a:Landroidx/media3/extractor/mp4/c;

    .line 11
    invoke-static {v0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    iget v0, v0, Landroidx/media3/extractor/mp4/c;->a:I

    .line 16
    iget-object v2, p0, Landroidx/media3/extractor/mp4/i$c;->b:Landroidx/media3/extractor/mp4/a0;

    .line 18
    iget-object v2, v2, Landroidx/media3/extractor/mp4/a0;->n:Landroidx/media3/extractor/mp4/z;

    .line 20
    if-eqz v2, :cond_1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    iget-object v2, p0, Landroidx/media3/extractor/mp4/i$c;->d:Landroidx/media3/extractor/mp4/b0;

    .line 25
    iget-object v2, v2, Landroidx/media3/extractor/mp4/b0;->a:Landroidx/media3/extractor/mp4/y;

    .line 27
    invoke-virtual {v2, v0}, Landroidx/media3/extractor/mp4/y;->c(I)Landroidx/media3/extractor/mp4/z;

    .line 30
    move-result-object v2

    .line 31
    :goto_0
    if-eqz v2, :cond_2

    .line 33
    iget-boolean v0, v2, Landroidx/media3/extractor/mp4/z;->a:Z

    .line 35
    if-eqz v0, :cond_2

    .line 37
    return-object v2

    .line 38
    :cond_2
    return-object v1
.end method

.method public h()Z
    .locals 5

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/mp4/i$c;->f:I

    .line 3
    const/4 v1, 0x1

    .line 4
    add-int/2addr v0, v1

    .line 5
    iput v0, p0, Landroidx/media3/extractor/mp4/i$c;->f:I

    .line 7
    iget-boolean v0, p0, Landroidx/media3/extractor/mp4/i$c;->m:Z

    .line 9
    const/4 v2, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 12
    return v2

    .line 13
    :cond_0
    iget v0, p0, Landroidx/media3/extractor/mp4/i$c;->g:I

    .line 15
    add-int/2addr v0, v1

    .line 16
    iput v0, p0, Landroidx/media3/extractor/mp4/i$c;->g:I

    .line 18
    iget-object v3, p0, Landroidx/media3/extractor/mp4/i$c;->b:Landroidx/media3/extractor/mp4/a0;

    .line 20
    iget-object v3, v3, Landroidx/media3/extractor/mp4/a0;->h:[I

    .line 22
    iget v4, p0, Landroidx/media3/extractor/mp4/i$c;->h:I

    .line 24
    aget v3, v3, v4

    .line 26
    if-ne v0, v3, :cond_1

    .line 28
    add-int/2addr v4, v1

    .line 29
    iput v4, p0, Landroidx/media3/extractor/mp4/i$c;->h:I

    .line 31
    iput v2, p0, Landroidx/media3/extractor/mp4/i$c;->g:I

    .line 33
    return v2

    .line 34
    :cond_1
    return v1
.end method

.method public i(II)I
    .locals 10

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/extractor/mp4/i$c;->g()Landroidx/media3/extractor/mp4/z;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    iget v2, v0, Landroidx/media3/extractor/mp4/z;->d:I

    .line 11
    if-eqz v2, :cond_1

    .line 13
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i$c;->b:Landroidx/media3/extractor/mp4/a0;

    .line 15
    iget-object v0, v0, Landroidx/media3/extractor/mp4/a0;->o:Landroidx/media3/common/util/s0;

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    iget-object v0, v0, Landroidx/media3/extractor/mp4/z;->e:[B

    .line 20
    invoke-static {v0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    check-cast v0, [B

    .line 25
    iget-object v2, p0, Landroidx/media3/extractor/mp4/i$c;->l:Landroidx/media3/common/util/s0;

    .line 27
    array-length v3, v0

    .line 28
    invoke-virtual {v2, v0, v3}, Landroidx/media3/common/util/s0;->h0([BI)V

    .line 31
    iget-object v2, p0, Landroidx/media3/extractor/mp4/i$c;->l:Landroidx/media3/common/util/s0;

    .line 33
    array-length v0, v0

    .line 34
    move-object v9, v2

    .line 35
    move v2, v0

    .line 36
    move-object v0, v9

    .line 37
    :goto_0
    iget-object v3, p0, Landroidx/media3/extractor/mp4/i$c;->b:Landroidx/media3/extractor/mp4/a0;

    .line 39
    iget v4, p0, Landroidx/media3/extractor/mp4/i$c;->f:I

    .line 41
    invoke-virtual {v3, v4}, Landroidx/media3/extractor/mp4/a0;->g(I)Z

    .line 44
    move-result v3

    .line 45
    const/4 v4, 0x1

    .line 46
    if-nez v3, :cond_3

    .line 48
    if-eqz p2, :cond_2

    .line 50
    goto :goto_1

    .line 51
    :cond_2
    move v5, v1

    .line 52
    goto :goto_2

    .line 53
    :cond_3
    :goto_1
    move v5, v4

    .line 54
    :goto_2
    iget-object v6, p0, Landroidx/media3/extractor/mp4/i$c;->k:Landroidx/media3/common/util/s0;

    .line 56
    invoke-virtual {v6}, Landroidx/media3/common/util/s0;->f()[B

    .line 59
    move-result-object v6

    .line 60
    if-eqz v5, :cond_4

    .line 62
    const/16 v7, 0x80

    .line 64
    goto :goto_3

    .line 65
    :cond_4
    move v7, v1

    .line 66
    :goto_3
    or-int/2addr v7, v2

    .line 67
    int-to-byte v7, v7

    .line 68
    aput-byte v7, v6, v1

    .line 70
    iget-object v6, p0, Landroidx/media3/extractor/mp4/i$c;->k:Landroidx/media3/common/util/s0;

    .line 72
    invoke-virtual {v6, v1}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 75
    iget-object v6, p0, Landroidx/media3/extractor/mp4/i$c;->a:Landroidx/media3/extractor/a1;

    .line 77
    iget-object v7, p0, Landroidx/media3/extractor/mp4/i$c;->k:Landroidx/media3/common/util/s0;

    .line 79
    invoke-interface {v6, v7, v4, v4}, Landroidx/media3/extractor/a1;->a(Landroidx/media3/common/util/s0;II)V

    .line 82
    iget-object v6, p0, Landroidx/media3/extractor/mp4/i$c;->a:Landroidx/media3/extractor/a1;

    .line 84
    invoke-interface {v6, v0, v2, v4}, Landroidx/media3/extractor/a1;->a(Landroidx/media3/common/util/s0;II)V

    .line 87
    if-nez v5, :cond_5

    .line 89
    add-int/2addr v2, v4

    .line 90
    return v2

    .line 91
    :cond_5
    const/4 v0, 0x6

    .line 92
    const/4 v5, 0x3

    .line 93
    const/4 v6, 0x2

    .line 94
    const/16 v7, 0x8

    .line 96
    if-nez v3, :cond_6

    .line 98
    iget-object v3, p0, Landroidx/media3/extractor/mp4/i$c;->c:Landroidx/media3/common/util/s0;

    .line 100
    invoke-virtual {v3, v7}, Landroidx/media3/common/util/s0;->f0(I)V

    .line 103
    iget-object v3, p0, Landroidx/media3/extractor/mp4/i$c;->c:Landroidx/media3/common/util/s0;

    .line 105
    invoke-virtual {v3}, Landroidx/media3/common/util/s0;->f()[B

    .line 108
    move-result-object v3

    .line 109
    aput-byte v1, v3, v1

    .line 111
    aput-byte v4, v3, v4

    .line 113
    shr-int/lit8 v1, p2, 0x8

    .line 115
    and-int/lit16 v1, v1, 0xff

    .line 117
    int-to-byte v1, v1

    .line 118
    aput-byte v1, v3, v6

    .line 120
    and-int/lit16 p2, p2, 0xff

    .line 122
    int-to-byte p2, p2

    .line 123
    aput-byte p2, v3, v5

    .line 125
    shr-int/lit8 p2, p1, 0x18

    .line 127
    and-int/lit16 p2, p2, 0xff

    .line 129
    int-to-byte p2, p2

    .line 130
    const/4 v1, 0x4

    .line 131
    aput-byte p2, v3, v1

    .line 133
    shr-int/lit8 p2, p1, 0x10

    .line 135
    and-int/lit16 p2, p2, 0xff

    .line 137
    int-to-byte p2, p2

    .line 138
    const/4 v1, 0x5

    .line 139
    aput-byte p2, v3, v1

    .line 141
    shr-int/lit8 p2, p1, 0x8

    .line 143
    and-int/lit16 p2, p2, 0xff

    .line 145
    int-to-byte p2, p2

    .line 146
    aput-byte p2, v3, v0

    .line 148
    and-int/lit16 p1, p1, 0xff

    .line 150
    int-to-byte p1, p1

    .line 151
    const/4 p2, 0x7

    .line 152
    aput-byte p1, v3, p2

    .line 154
    iget-object p1, p0, Landroidx/media3/extractor/mp4/i$c;->a:Landroidx/media3/extractor/a1;

    .line 156
    iget-object p2, p0, Landroidx/media3/extractor/mp4/i$c;->c:Landroidx/media3/common/util/s0;

    .line 158
    invoke-interface {p1, p2, v7, v4}, Landroidx/media3/extractor/a1;->a(Landroidx/media3/common/util/s0;II)V

    .line 161
    add-int/lit8 v2, v2, 0x9

    .line 163
    return v2

    .line 164
    :cond_6
    iget-object p1, p0, Landroidx/media3/extractor/mp4/i$c;->b:Landroidx/media3/extractor/mp4/a0;

    .line 166
    iget-object p1, p1, Landroidx/media3/extractor/mp4/a0;->o:Landroidx/media3/common/util/s0;

    .line 168
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->c0()I

    .line 171
    move-result v3

    .line 172
    const/4 v8, -0x2

    .line 173
    invoke-virtual {p1, v8}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 176
    mul-int/2addr v3, v0

    .line 177
    add-int/2addr v3, v6

    .line 178
    if-eqz p2, :cond_7

    .line 180
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i$c;->c:Landroidx/media3/common/util/s0;

    .line 182
    invoke-virtual {v0, v3}, Landroidx/media3/common/util/s0;->f0(I)V

    .line 185
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i$c;->c:Landroidx/media3/common/util/s0;

    .line 187
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->f()[B

    .line 190
    move-result-object v0

    .line 191
    invoke-virtual {p1, v0, v1, v3}, Landroidx/media3/common/util/s0;->w([BII)V

    .line 194
    aget-byte p1, v0, v6

    .line 196
    and-int/lit16 p1, p1, 0xff

    .line 198
    shl-int/2addr p1, v7

    .line 199
    aget-byte v1, v0, v5

    .line 201
    and-int/lit16 v1, v1, 0xff

    .line 203
    or-int/2addr p1, v1

    .line 204
    add-int/2addr p1, p2

    .line 205
    shr-int/lit8 p2, p1, 0x8

    .line 207
    and-int/lit16 p2, p2, 0xff

    .line 209
    int-to-byte p2, p2

    .line 210
    aput-byte p2, v0, v6

    .line 212
    and-int/lit16 p1, p1, 0xff

    .line 214
    int-to-byte p1, p1

    .line 215
    aput-byte p1, v0, v5

    .line 217
    iget-object p1, p0, Landroidx/media3/extractor/mp4/i$c;->c:Landroidx/media3/common/util/s0;

    .line 219
    :cond_7
    iget-object p2, p0, Landroidx/media3/extractor/mp4/i$c;->a:Landroidx/media3/extractor/a1;

    .line 221
    invoke-interface {p2, p1, v3, v4}, Landroidx/media3/extractor/a1;->a(Landroidx/media3/common/util/s0;II)V

    .line 224
    add-int/2addr v2, v4

    .line 225
    add-int/2addr v2, v3

    .line 226
    return v2
.end method

.method public j(Landroidx/media3/extractor/mp4/b0;Landroidx/media3/extractor/mp4/c;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/extractor/mp4/i$c;->d:Landroidx/media3/extractor/mp4/b0;

    .line 3
    iput-object p2, p0, Landroidx/media3/extractor/mp4/i$c;->e:Landroidx/media3/extractor/mp4/c;

    .line 5
    iget-object p1, p0, Landroidx/media3/extractor/mp4/i$c;->a:Landroidx/media3/extractor/a1;

    .line 7
    iget-object p2, p0, Landroidx/media3/extractor/mp4/i$c;->j:Landroidx/media3/common/m0;

    .line 9
    invoke-interface {p1, p2}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 12
    invoke-virtual {p0}, Landroidx/media3/extractor/mp4/i$c;->k()V

    .line 15
    return-void
.end method

.method public k()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i$c;->b:Landroidx/media3/extractor/mp4/a0;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/extractor/mp4/a0;->f()V

    .line 6
    const/4 v0, 0x0

    .line 7
    iput v0, p0, Landroidx/media3/extractor/mp4/i$c;->f:I

    .line 9
    iput v0, p0, Landroidx/media3/extractor/mp4/i$c;->h:I

    .line 11
    iput v0, p0, Landroidx/media3/extractor/mp4/i$c;->g:I

    .line 13
    iput v0, p0, Landroidx/media3/extractor/mp4/i$c;->i:I

    .line 15
    iput-boolean v0, p0, Landroidx/media3/extractor/mp4/i$c;->m:Z

    .line 17
    return-void
.end method

.method public l(J)V
    .locals 5

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/mp4/i$c;->f:I

    .line 3
    :goto_0
    iget-object v1, p0, Landroidx/media3/extractor/mp4/i$c;->b:Landroidx/media3/extractor/mp4/a0;

    .line 5
    iget v2, v1, Landroidx/media3/extractor/mp4/a0;->f:I

    .line 7
    if-ge v0, v2, :cond_1

    .line 9
    iget-object v2, v1, Landroidx/media3/extractor/mp4/a0;->j:[J

    .line 11
    aget-wide v3, v2, v0

    .line 13
    cmp-long v2, v3, p1

    .line 15
    if-gtz v2, :cond_1

    .line 17
    iget-object v1, v1, Landroidx/media3/extractor/mp4/a0;->k:[Z

    .line 19
    aget-boolean v1, v1, v0

    .line 21
    if-eqz v1, :cond_0

    .line 23
    iput v0, p0, Landroidx/media3/extractor/mp4/i$c;->i:I

    .line 25
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    return-void
.end method

.method public m()V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/extractor/mp4/i$c;->g()Landroidx/media3/extractor/mp4/z;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v1, p0, Landroidx/media3/extractor/mp4/i$c;->b:Landroidx/media3/extractor/mp4/a0;

    .line 10
    iget-object v1, v1, Landroidx/media3/extractor/mp4/a0;->o:Landroidx/media3/common/util/s0;

    .line 12
    iget v0, v0, Landroidx/media3/extractor/mp4/z;->d:I

    .line 14
    if-eqz v0, :cond_1

    .line 16
    invoke-virtual {v1, v0}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 19
    :cond_1
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i$c;->b:Landroidx/media3/extractor/mp4/a0;

    .line 21
    iget v2, p0, Landroidx/media3/extractor/mp4/i$c;->f:I

    .line 23
    invoke-virtual {v0, v2}, Landroidx/media3/extractor/mp4/a0;->g(I)Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_2

    .line 29
    invoke-virtual {v1}, Landroidx/media3/common/util/s0;->c0()I

    .line 32
    move-result v0

    .line 33
    mul-int/lit8 v0, v0, 0x6

    .line 35
    invoke-virtual {v1, v0}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 38
    :cond_2
    :goto_0
    return-void
.end method

.method public n(Landroidx/media3/common/DrmInitData;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i$c;->d:Landroidx/media3/extractor/mp4/b0;

    .line 3
    iget-object v0, v0, Landroidx/media3/extractor/mp4/b0;->a:Landroidx/media3/extractor/mp4/y;

    .line 5
    iget-object v1, p0, Landroidx/media3/extractor/mp4/i$c;->b:Landroidx/media3/extractor/mp4/a0;

    .line 7
    iget-object v1, v1, Landroidx/media3/extractor/mp4/a0;->a:Landroidx/media3/extractor/mp4/c;

    .line 9
    invoke-static {v1}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    iget v1, v1, Landroidx/media3/extractor/mp4/c;->a:I

    .line 14
    invoke-virtual {v0, v1}, Landroidx/media3/extractor/mp4/y;->c(I)Landroidx/media3/extractor/mp4/z;

    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_0

    .line 20
    iget-object v0, v0, Landroidx/media3/extractor/mp4/z;->b:Ljava/lang/String;

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    :goto_0
    invoke-virtual {p1, v0}, Landroidx/media3/common/DrmInitData;->g(Ljava/lang/String;)Landroidx/media3/common/DrmInitData;

    .line 27
    move-result-object p1

    .line 28
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i$c;->j:Landroidx/media3/common/m0;

    .line 30
    invoke-virtual {v0}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0, p1}, Landroidx/media3/common/m0$b;->d0(Landroidx/media3/common/DrmInitData;)Landroidx/media3/common/m0$b;

    .line 37
    invoke-virtual {v0}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 40
    move-result-object p1

    .line 41
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i$c;->a:Landroidx/media3/extractor/a1;

    .line 43
    invoke-interface {v0, p1}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 46
    return-void
.end method
