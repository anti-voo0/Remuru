.class public final Landroidx/media3/extractor/ts/e0;
.super Ljava/lang/Object;
.source "SectionReader.java"

# interfaces
.implements Landroidx/media3/extractor/ts/m0;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# static fields
.field private static final j:I = 0x3

.field private static final k:I = 0x20

.field private static final l:I = 0x1002


# instance fields
.field private final d:Landroidx/media3/extractor/ts/d0;

.field private final e:Landroidx/media3/common/util/s0;

.field private f:I

.field private g:I

.field private h:Z

.field private i:Z


# direct methods
.method public constructor <init>(Landroidx/media3/extractor/ts/d0;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/extractor/ts/e0;->d:Landroidx/media3/extractor/ts/d0;

    .line 6
    new-instance p1, Landroidx/media3/common/util/s0;

    .line 8
    const/16 v0, 0x20

    .line 10
    invoke-direct {p1, v0}, Landroidx/media3/common/util/s0;-><init>(I)V

    .line 13
    iput-object p1, p0, Landroidx/media3/extractor/ts/e0;->e:Landroidx/media3/common/util/s0;

    .line 15
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/common/util/s0;I)V
    .locals 6

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    and-int/2addr p2, v0

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz p2, :cond_0

    .line 6
    move p2, v0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move p2, v1

    .line 9
    :goto_0
    const/4 v2, -0x1

    .line 10
    if-eqz p2, :cond_1

    .line 12
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->U()I

    .line 15
    move-result v3

    .line 16
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->g()I

    .line 19
    move-result v4

    .line 20
    add-int/2addr v4, v3

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    move v4, v2

    .line 23
    :goto_1
    iget-boolean v3, p0, Landroidx/media3/extractor/ts/e0;->i:Z

    .line 25
    if-eqz v3, :cond_3

    .line 27
    if-nez p2, :cond_2

    .line 29
    goto/16 :goto_5

    .line 31
    :cond_2
    iput-boolean v1, p0, Landroidx/media3/extractor/ts/e0;->i:Z

    .line 33
    invoke-virtual {p1, v4}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 36
    iput v1, p0, Landroidx/media3/extractor/ts/e0;->g:I

    .line 38
    :cond_3
    :goto_2
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->a()I

    .line 41
    move-result p2

    .line 42
    if-lez p2, :cond_9

    .line 44
    iget p2, p0, Landroidx/media3/extractor/ts/e0;->g:I

    .line 46
    const/4 v3, 0x3

    .line 47
    if-ge p2, v3, :cond_6

    .line 49
    if-nez p2, :cond_4

    .line 51
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->U()I

    .line 54
    move-result p2

    .line 55
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->g()I

    .line 58
    move-result v4

    .line 59
    sub-int/2addr v4, v0

    .line 60
    invoke-virtual {p1, v4}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 63
    const/16 v4, 0xff

    .line 65
    if-ne p2, v4, :cond_4

    .line 67
    iput-boolean v0, p0, Landroidx/media3/extractor/ts/e0;->i:Z

    .line 69
    return-void

    .line 70
    :cond_4
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->a()I

    .line 73
    move-result p2

    .line 74
    iget v4, p0, Landroidx/media3/extractor/ts/e0;->g:I

    .line 76
    rsub-int/lit8 v4, v4, 0x3

    .line 78
    invoke-static {p2, v4}, Ljava/lang/Math;->min(II)I

    .line 81
    move-result p2

    .line 82
    iget-object v4, p0, Landroidx/media3/extractor/ts/e0;->e:Landroidx/media3/common/util/s0;

    .line 84
    invoke-virtual {v4}, Landroidx/media3/common/util/s0;->f()[B

    .line 87
    move-result-object v4

    .line 88
    iget v5, p0, Landroidx/media3/extractor/ts/e0;->g:I

    .line 90
    invoke-virtual {p1, v4, v5, p2}, Landroidx/media3/common/util/s0;->w([BII)V

    .line 93
    iget v4, p0, Landroidx/media3/extractor/ts/e0;->g:I

    .line 95
    add-int/2addr v4, p2

    .line 96
    iput v4, p0, Landroidx/media3/extractor/ts/e0;->g:I

    .line 98
    if-ne v4, v3, :cond_3

    .line 100
    iget-object p2, p0, Landroidx/media3/extractor/ts/e0;->e:Landroidx/media3/common/util/s0;

    .line 102
    invoke-virtual {p2, v1}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 105
    iget-object p2, p0, Landroidx/media3/extractor/ts/e0;->e:Landroidx/media3/common/util/s0;

    .line 107
    invoke-virtual {p2, v3}, Landroidx/media3/common/util/s0;->i0(I)V

    .line 110
    iget-object p2, p0, Landroidx/media3/extractor/ts/e0;->e:Landroidx/media3/common/util/s0;

    .line 112
    invoke-virtual {p2, v0}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 115
    iget-object p2, p0, Landroidx/media3/extractor/ts/e0;->e:Landroidx/media3/common/util/s0;

    .line 117
    invoke-virtual {p2}, Landroidx/media3/common/util/s0;->U()I

    .line 120
    move-result p2

    .line 121
    iget-object v4, p0, Landroidx/media3/extractor/ts/e0;->e:Landroidx/media3/common/util/s0;

    .line 123
    invoke-virtual {v4}, Landroidx/media3/common/util/s0;->U()I

    .line 126
    move-result v4

    .line 127
    and-int/lit16 v5, p2, 0x80

    .line 129
    if-eqz v5, :cond_5

    .line 131
    move v5, v0

    .line 132
    goto :goto_3

    .line 133
    :cond_5
    move v5, v1

    .line 134
    :goto_3
    iput-boolean v5, p0, Landroidx/media3/extractor/ts/e0;->h:Z

    .line 136
    and-int/lit8 p2, p2, 0xf

    .line 138
    shl-int/lit8 p2, p2, 0x8

    .line 140
    or-int/2addr p2, v4

    .line 141
    add-int/2addr p2, v3

    .line 142
    iput p2, p0, Landroidx/media3/extractor/ts/e0;->f:I

    .line 144
    iget-object p2, p0, Landroidx/media3/extractor/ts/e0;->e:Landroidx/media3/common/util/s0;

    .line 146
    invoke-virtual {p2}, Landroidx/media3/common/util/s0;->b()I

    .line 149
    move-result p2

    .line 150
    iget v3, p0, Landroidx/media3/extractor/ts/e0;->f:I

    .line 152
    if-ge p2, v3, :cond_3

    .line 154
    iget-object p2, p0, Landroidx/media3/extractor/ts/e0;->e:Landroidx/media3/common/util/s0;

    .line 156
    invoke-virtual {p2}, Landroidx/media3/common/util/s0;->b()I

    .line 159
    move-result p2

    .line 160
    mul-int/lit8 p2, p2, 0x2

    .line 162
    invoke-static {v3, p2}, Ljava/lang/Math;->max(II)I

    .line 165
    move-result p2

    .line 166
    const/16 v3, 0x1002

    .line 168
    invoke-static {v3, p2}, Ljava/lang/Math;->min(II)I

    .line 171
    move-result p2

    .line 172
    iget-object v3, p0, Landroidx/media3/extractor/ts/e0;->e:Landroidx/media3/common/util/s0;

    .line 174
    invoke-virtual {v3, p2}, Landroidx/media3/common/util/s0;->d(I)V

    .line 177
    goto/16 :goto_2

    .line 179
    :cond_6
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->a()I

    .line 182
    move-result p2

    .line 183
    iget v3, p0, Landroidx/media3/extractor/ts/e0;->f:I

    .line 185
    iget v4, p0, Landroidx/media3/extractor/ts/e0;->g:I

    .line 187
    sub-int/2addr v3, v4

    .line 188
    invoke-static {p2, v3}, Ljava/lang/Math;->min(II)I

    .line 191
    move-result p2

    .line 192
    iget-object v3, p0, Landroidx/media3/extractor/ts/e0;->e:Landroidx/media3/common/util/s0;

    .line 194
    invoke-virtual {v3}, Landroidx/media3/common/util/s0;->f()[B

    .line 197
    move-result-object v3

    .line 198
    iget v4, p0, Landroidx/media3/extractor/ts/e0;->g:I

    .line 200
    invoke-virtual {p1, v3, v4, p2}, Landroidx/media3/common/util/s0;->w([BII)V

    .line 203
    iget v3, p0, Landroidx/media3/extractor/ts/e0;->g:I

    .line 205
    add-int/2addr v3, p2

    .line 206
    iput v3, p0, Landroidx/media3/extractor/ts/e0;->g:I

    .line 208
    iget p2, p0, Landroidx/media3/extractor/ts/e0;->f:I

    .line 210
    if-ne v3, p2, :cond_3

    .line 212
    iget-boolean v3, p0, Landroidx/media3/extractor/ts/e0;->h:Z

    .line 214
    if-eqz v3, :cond_8

    .line 216
    iget-object p2, p0, Landroidx/media3/extractor/ts/e0;->e:Landroidx/media3/common/util/s0;

    .line 218
    invoke-virtual {p2}, Landroidx/media3/common/util/s0;->f()[B

    .line 221
    move-result-object p2

    .line 222
    iget v3, p0, Landroidx/media3/extractor/ts/e0;->f:I

    .line 224
    invoke-static {p2, v1, v3, v2}, Landroidx/media3/common/util/r1;->G([BIII)I

    .line 227
    move-result p2

    .line 228
    if-eqz p2, :cond_7

    .line 230
    iput-boolean v0, p0, Landroidx/media3/extractor/ts/e0;->i:Z

    .line 232
    return-void

    .line 233
    :cond_7
    iget-object p2, p0, Landroidx/media3/extractor/ts/e0;->e:Landroidx/media3/common/util/s0;

    .line 235
    iget v3, p0, Landroidx/media3/extractor/ts/e0;->f:I

    .line 237
    add-int/lit8 v3, v3, -0x4

    .line 239
    invoke-virtual {p2, v3}, Landroidx/media3/common/util/s0;->i0(I)V

    .line 242
    goto :goto_4

    .line 243
    :cond_8
    iget-object v3, p0, Landroidx/media3/extractor/ts/e0;->e:Landroidx/media3/common/util/s0;

    .line 245
    invoke-virtual {v3, p2}, Landroidx/media3/common/util/s0;->i0(I)V

    .line 248
    :goto_4
    iget-object p2, p0, Landroidx/media3/extractor/ts/e0;->e:Landroidx/media3/common/util/s0;

    .line 250
    invoke-virtual {p2, v1}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 253
    iget-object p2, p0, Landroidx/media3/extractor/ts/e0;->d:Landroidx/media3/extractor/ts/d0;

    .line 255
    iget-object v3, p0, Landroidx/media3/extractor/ts/e0;->e:Landroidx/media3/common/util/s0;

    .line 257
    invoke-interface {p2, v3}, Landroidx/media3/extractor/ts/d0;->a(Landroidx/media3/common/util/s0;)V

    .line 260
    iput v1, p0, Landroidx/media3/extractor/ts/e0;->g:I

    .line 262
    goto/16 :goto_2

    .line 264
    :cond_9
    :goto_5
    return-void
.end method

.method public b()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/extractor/ts/e0;->i:Z

    .line 4
    return-void
.end method

.method public c(Landroidx/media3/common/util/c1;Landroidx/media3/extractor/u;Landroidx/media3/extractor/ts/m0$e;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/ts/e0;->d:Landroidx/media3/extractor/ts/d0;

    .line 3
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/extractor/ts/d0;->c(Landroidx/media3/common/util/c1;Landroidx/media3/extractor/u;Landroidx/media3/extractor/ts/m0$e;)V

    .line 6
    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Landroidx/media3/extractor/ts/e0;->i:Z

    .line 9
    return-void
.end method
