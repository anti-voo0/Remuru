.class public final Landroidx/media3/common/audio/g0;
.super Landroidx/media3/common/audio/q;
.source "ToInt16PcmAudioProcessor.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/audio/q;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public c(Ljava/nio/ByteBuffer;)V
    .locals 12

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    .line 8
    move-result v1

    .line 9
    sub-int v2, v1, v0

    .line 11
    iget-object v3, p0, Landroidx/media3/common/audio/q;->b:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 13
    iget v3, v3, Landroidx/media3/common/audio/AudioProcessor$a;->c:I

    .line 15
    const/high16 v4, 0x70000000

    .line 17
    const/high16 v5, 0x60000000

    .line 19
    const/high16 v6, 0x50000000

    .line 21
    const/high16 v7, 0x10000000

    .line 23
    const/16 v8, 0x16

    .line 25
    const/16 v9, 0x15

    .line 27
    const/4 v10, 0x4

    .line 28
    const/4 v11, 0x3

    .line 29
    if-eq v3, v11, :cond_2

    .line 31
    if-eq v3, v10, :cond_3

    .line 33
    if-eq v3, v9, :cond_1

    .line 35
    if-eq v3, v8, :cond_3

    .line 37
    if-eq v3, v7, :cond_4

    .line 39
    if-eq v3, v6, :cond_1

    .line 41
    if-eq v3, v5, :cond_3

    .line 43
    if-ne v3, v4, :cond_0

    .line 45
    div-int/lit8 v2, v2, 0x4

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 50
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 53
    throw p1

    .line 54
    :cond_1
    div-int/lit8 v2, v2, 0x3

    .line 56
    :cond_2
    mul-int/lit8 v2, v2, 0x2

    .line 58
    goto :goto_0

    .line 59
    :cond_3
    div-int/lit8 v2, v2, 0x2

    .line 61
    :cond_4
    :goto_0
    invoke-virtual {p0, v2}, Landroidx/media3/common/audio/q;->n(I)Ljava/nio/ByteBuffer;

    .line 64
    move-result-object v2

    .line 65
    iget-object v3, p0, Landroidx/media3/common/audio/q;->b:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 67
    iget v3, v3, Landroidx/media3/common/audio/AudioProcessor$a;->c:I

    .line 69
    if-eq v3, v11, :cond_c

    .line 71
    if-eq v3, v10, :cond_b

    .line 73
    if-eq v3, v9, :cond_a

    .line 75
    if-eq v3, v8, :cond_9

    .line 77
    if-eq v3, v7, :cond_8

    .line 79
    if-eq v3, v6, :cond_7

    .line 81
    if-eq v3, v5, :cond_6

    .line 83
    if-ne v3, v4, :cond_5

    .line 85
    :goto_1
    if-ge v0, v1, :cond_d

    .line 87
    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->getDouble(I)D

    .line 90
    move-result-wide v3

    .line 91
    const-wide/high16 v5, -0x4010000000000000L    # -1.0

    .line 93
    const-wide/high16 v7, 0x3ff0000000000000L    # 1.0

    .line 95
    invoke-static/range {v3 .. v8}, Landroidx/media3/common/util/r1;->v(DDD)D

    .line 98
    move-result-wide v3

    .line 99
    const-wide v5, 0x40dfffc000000000L    # 32767.0

    .line 104
    mul-double/2addr v3, v5

    .line 105
    double-to-int v3, v3

    .line 106
    int-to-short v3, v3

    .line 107
    and-int/lit16 v4, v3, 0xff

    .line 109
    int-to-byte v4, v4

    .line 110
    invoke-virtual {v2, v4}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 113
    shr-int/lit8 v3, v3, 0x8

    .line 115
    and-int/lit16 v3, v3, 0xff

    .line 117
    int-to-byte v3, v3

    .line 118
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 121
    add-int/lit8 v0, v0, 0x8

    .line 123
    goto :goto_1

    .line 124
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 126
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 129
    throw p1

    .line 130
    :cond_6
    :goto_2
    if-ge v0, v1, :cond_d

    .line 132
    add-int/lit8 v3, v0, 0x1

    .line 134
    invoke-virtual {p1, v3}, Ljava/nio/ByteBuffer;->get(I)B

    .line 137
    move-result v3

    .line 138
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 141
    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->get(I)B

    .line 144
    move-result v3

    .line 145
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 148
    add-int/lit8 v0, v0, 0x4

    .line 150
    goto :goto_2

    .line 151
    :cond_7
    :goto_3
    if-ge v0, v1, :cond_d

    .line 153
    add-int/lit8 v3, v0, 0x1

    .line 155
    invoke-virtual {p1, v3}, Ljava/nio/ByteBuffer;->get(I)B

    .line 158
    move-result v3

    .line 159
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 162
    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->get(I)B

    .line 165
    move-result v3

    .line 166
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 169
    add-int/lit8 v0, v0, 0x3

    .line 171
    goto :goto_3

    .line 172
    :cond_8
    :goto_4
    if-ge v0, v1, :cond_d

    .line 174
    add-int/lit8 v3, v0, 0x1

    .line 176
    invoke-virtual {p1, v3}, Ljava/nio/ByteBuffer;->get(I)B

    .line 179
    move-result v3

    .line 180
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 183
    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->get(I)B

    .line 186
    move-result v3

    .line 187
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 190
    add-int/lit8 v0, v0, 0x2

    .line 192
    goto :goto_4

    .line 193
    :cond_9
    :goto_5
    if-ge v0, v1, :cond_d

    .line 195
    add-int/lit8 v3, v0, 0x2

    .line 197
    invoke-virtual {p1, v3}, Ljava/nio/ByteBuffer;->get(I)B

    .line 200
    move-result v3

    .line 201
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 204
    add-int/lit8 v3, v0, 0x3

    .line 206
    invoke-virtual {p1, v3}, Ljava/nio/ByteBuffer;->get(I)B

    .line 209
    move-result v3

    .line 210
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 213
    add-int/lit8 v0, v0, 0x4

    .line 215
    goto :goto_5

    .line 216
    :cond_a
    :goto_6
    if-ge v0, v1, :cond_d

    .line 218
    add-int/lit8 v3, v0, 0x1

    .line 220
    invoke-virtual {p1, v3}, Ljava/nio/ByteBuffer;->get(I)B

    .line 223
    move-result v3

    .line 224
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 227
    add-int/lit8 v3, v0, 0x2

    .line 229
    invoke-virtual {p1, v3}, Ljava/nio/ByteBuffer;->get(I)B

    .line 232
    move-result v3

    .line 233
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 236
    add-int/lit8 v0, v0, 0x3

    .line 238
    goto :goto_6

    .line 239
    :cond_b
    :goto_7
    if-ge v0, v1, :cond_d

    .line 241
    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->getFloat(I)F

    .line 244
    move-result v3

    .line 245
    const/high16 v4, -0x40800000    # -1.0f

    .line 247
    const/high16 v5, 0x3f800000    # 1.0f

    .line 249
    invoke-static {v3, v4, v5}, Landroidx/media3/common/util/r1;->w(FFF)F

    .line 252
    move-result v3

    .line 253
    const v4, 0x46fffe00    # 32767.0f

    .line 256
    mul-float/2addr v3, v4

    .line 257
    float-to-int v3, v3

    .line 258
    int-to-short v3, v3

    .line 259
    and-int/lit16 v4, v3, 0xff

    .line 261
    int-to-byte v4, v4

    .line 262
    invoke-virtual {v2, v4}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 265
    shr-int/lit8 v3, v3, 0x8

    .line 267
    and-int/lit16 v3, v3, 0xff

    .line 269
    int-to-byte v3, v3

    .line 270
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 273
    add-int/lit8 v0, v0, 0x4

    .line 275
    goto :goto_7

    .line 276
    :cond_c
    :goto_8
    if-ge v0, v1, :cond_d

    .line 278
    const/4 v3, 0x0

    .line 279
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 282
    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->get(I)B

    .line 285
    move-result v3

    .line 286
    and-int/lit16 v3, v3, 0xff

    .line 288
    add-int/lit8 v3, v3, -0x80

    .line 290
    int-to-byte v3, v3

    .line 291
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 294
    add-int/lit8 v0, v0, 0x1

    .line 296
    goto :goto_8

    .line 297
    :cond_d
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    .line 300
    move-result v0

    .line 301
    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 304
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 307
    return-void
.end method

.method public i(Landroidx/media3/common/audio/AudioProcessor$a;)Landroidx/media3/common/audio/AudioProcessor$a;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/audio/AudioProcessor$UnhandledAudioFormatException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p1, Landroidx/media3/common/audio/AudioProcessor$a;->c:I

    .line 3
    const/4 v1, 0x3

    .line 4
    const/4 v2, 0x2

    .line 5
    if-eq v0, v1, :cond_1

    .line 7
    if-eq v0, v2, :cond_1

    .line 9
    const/high16 v1, 0x10000000

    .line 11
    if-eq v0, v1, :cond_1

    .line 13
    const/16 v1, 0x15

    .line 15
    if-eq v0, v1, :cond_1

    .line 17
    const/high16 v1, 0x50000000

    .line 19
    if-eq v0, v1, :cond_1

    .line 21
    const/16 v1, 0x16

    .line 23
    if-eq v0, v1, :cond_1

    .line 25
    const/high16 v1, 0x60000000

    .line 27
    if-eq v0, v1, :cond_1

    .line 29
    const/4 v1, 0x4

    .line 30
    if-eq v0, v1, :cond_1

    .line 32
    const/high16 v1, 0x70000000

    .line 34
    if-ne v0, v1, :cond_0

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    new-instance v0, Landroidx/media3/common/audio/AudioProcessor$UnhandledAudioFormatException;

    .line 39
    invoke-direct {v0, p1}, Landroidx/media3/common/audio/AudioProcessor$UnhandledAudioFormatException;-><init>(Landroidx/media3/common/audio/AudioProcessor$a;)V

    .line 42
    throw v0

    .line 43
    :cond_1
    :goto_0
    if-eq v0, v2, :cond_2

    .line 45
    new-instance v0, Landroidx/media3/common/audio/AudioProcessor$a;

    .line 47
    iget v1, p1, Landroidx/media3/common/audio/AudioProcessor$a;->a:I

    .line 49
    iget p1, p1, Landroidx/media3/common/audio/AudioProcessor$a;->b:I

    .line 51
    invoke-direct {v0, v1, p1, v2}, Landroidx/media3/common/audio/AudioProcessor$a;-><init>(III)V

    .line 54
    return-object v0

    .line 55
    :cond_2
    sget-object p1, Landroidx/media3/common/audio/AudioProcessor$a;->e:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 57
    return-object p1
.end method
