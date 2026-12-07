.class public final Landroidx/media3/common/util/g0;
.super Ljava/lang/Object;
.source "MediaFormatUtil.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# static fields
.field public static final a:Ljava/lang/String;

.field public static final b:Ljava/lang/String;

.field public static final c:Ljava/lang/String;

.field private static final d:I = 0x40000000


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "exo-pixel-width-height-ratio-float"

    sput-object v0, Landroidx/media3/common/util/g0;->a:Ljava/lang/String;

    const-string v0, "exo-pcm-encoding-int"

    sput-object v0, Landroidx/media3/common/util/g0;->b:Ljava/lang/String;

    const-string v0, "max-bitrate"

    sput-object v0, Landroidx/media3/common/util/g0;->c:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static a(Landroid/media/MediaFormat;)Landroidx/media3/common/m0;
    .locals 5
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "InlinedApi"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/m0$b;

    .line 3
    invoke-direct {v0}, Landroidx/media3/common/m0$b;-><init>()V

    .line 6
    const-string v1, "mime"

    .line 8
    invoke-virtual {p0, v1}, Landroid/media/MediaFormat;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 15
    const-string v1, "language"

    .line 17
    invoke-virtual {p0, v1}, Landroid/media/MediaFormat;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->o0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 24
    const-string v1, "max-bitrate"

    .line 26
    invoke-virtual {p0, v1}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 29
    move-result v2

    .line 30
    const/4 v3, -0x1

    .line 31
    if-eqz v2, :cond_0

    .line 33
    invoke-virtual {p0, v1}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 36
    move-result v1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    move v1, v3

    .line 39
    :goto_0
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->u0(I)Landroidx/media3/common/m0$b;

    .line 42
    const-string v1, "bitrate"

    .line 44
    invoke-virtual {p0, v1}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_1

    .line 50
    invoke-virtual {p0, v1}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 53
    move-result v1

    .line 54
    goto :goto_1

    .line 55
    :cond_1
    move v1, v3

    .line 56
    :goto_1
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->T(I)Landroidx/media3/common/m0$b;

    .line 59
    invoke-static {p0}, Landroidx/media3/common/util/g0;->d(Landroid/media/MediaFormat;)Ljava/lang/String;

    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->V(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 66
    const-string v1, "frame-rate"

    .line 68
    const/high16 v2, -0x40800000    # -1.0f

    .line 70
    invoke-static {p0, v1, v2}, Landroidx/media3/common/util/g0;->g(Landroid/media/MediaFormat;Ljava/lang/String;F)F

    .line 73
    move-result v1

    .line 74
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->g0(F)Landroidx/media3/common/m0$b;

    .line 77
    const-string v1, "width"

    .line 79
    invoke-virtual {p0, v1}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 82
    move-result v2

    .line 83
    if-eqz v2, :cond_2

    .line 85
    invoke-virtual {p0, v1}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 88
    move-result v1

    .line 89
    goto :goto_2

    .line 90
    :cond_2
    move v1, v3

    .line 91
    :goto_2
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->H0(I)Landroidx/media3/common/m0$b;

    .line 94
    const-string v1, "height"

    .line 96
    invoke-virtual {p0, v1}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 99
    move-result v2

    .line 100
    if-eqz v2, :cond_3

    .line 102
    invoke-virtual {p0, v1}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 105
    move-result v1

    .line 106
    goto :goto_3

    .line 107
    :cond_3
    move v1, v3

    .line 108
    :goto_3
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->i0(I)Landroidx/media3/common/m0$b;

    .line 111
    const/high16 v1, 0x3f800000    # 1.0f

    .line 113
    invoke-static {p0, v1}, Landroidx/media3/common/util/g0;->i(Landroid/media/MediaFormat;F)F

    .line 116
    move-result v1

    .line 117
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->v0(F)Landroidx/media3/common/m0$b;

    .line 120
    const-string v1, "max-input-size"

    .line 122
    invoke-virtual {p0, v1}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 125
    move-result v2

    .line 126
    if-eqz v2, :cond_4

    .line 128
    invoke-virtual {p0, v1}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 131
    move-result v1

    .line 132
    goto :goto_4

    .line 133
    :cond_4
    move v1, v3

    .line 134
    :goto_4
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->p0(I)Landroidx/media3/common/m0$b;

    .line 137
    const-string v1, "rotation-degrees"

    .line 139
    invoke-virtual {p0, v1}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 142
    move-result v2

    .line 143
    const/4 v4, 0x0

    .line 144
    if-eqz v2, :cond_5

    .line 146
    invoke-virtual {p0, v1}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 149
    move-result v1

    .line 150
    goto :goto_5

    .line 151
    :cond_5
    move v1, v4

    .line 152
    :goto_5
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->z0(I)Landroidx/media3/common/m0$b;

    .line 155
    invoke-static {p0}, Landroidx/media3/common/util/g0;->e(Landroid/media/MediaFormat;)Landroidx/media3/common/a0;

    .line 158
    move-result-object v1

    .line 159
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->W(Landroidx/media3/common/a0;)Landroidx/media3/common/m0$b;

    .line 162
    const-string v1, "sample-rate"

    .line 164
    invoke-virtual {p0, v1}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 167
    move-result v2

    .line 168
    if-eqz v2, :cond_6

    .line 170
    invoke-virtual {p0, v1}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 173
    move-result v1

    .line 174
    goto :goto_6

    .line 175
    :cond_6
    move v1, v3

    .line 176
    :goto_6
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->B0(I)Landroidx/media3/common/m0$b;

    .line 179
    const-string v1, "channel-count"

    .line 181
    invoke-virtual {p0, v1}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 184
    move-result v2

    .line 185
    if-eqz v2, :cond_7

    .line 187
    invoke-virtual {p0, v1}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 190
    move-result v1

    .line 191
    goto :goto_7

    .line 192
    :cond_7
    move v1, v3

    .line 193
    :goto_7
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->U(I)Landroidx/media3/common/m0$b;

    .line 196
    const-string v1, "pcm-encoding"

    .line 198
    invoke-virtual {p0, v1}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 201
    move-result v2

    .line 202
    if-eqz v2, :cond_8

    .line 204
    invoke-virtual {p0, v1}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 207
    move-result v3

    .line 208
    :cond_8
    invoke-virtual {v0, v3}, Landroidx/media3/common/m0$b;->t0(I)Landroidx/media3/common/m0$b;

    .line 211
    new-instance v1, Lcom/google/common/collect/k6$a;

    .line 213
    invoke-direct {v1}, Lcom/google/common/collect/k6$a;-><init>()V

    .line 216
    :goto_8
    new-instance v2, Ljava/lang/StringBuilder;

    .line 218
    const-string v3, "csd-"

    .line 220
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 223
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 226
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 229
    move-result-object v2

    .line 230
    invoke-virtual {p0, v2}, Landroid/media/MediaFormat;->getByteBuffer(Ljava/lang/String;)Ljava/nio/ByteBuffer;

    .line 233
    move-result-object v2

    .line 234
    if-nez v2, :cond_a

    .line 236
    invoke-virtual {v1}, Lcom/google/common/collect/k6$a;->n()Lcom/google/common/collect/k6;

    .line 239
    move-result-object v1

    .line 240
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->l0(Ljava/util/List;)Landroidx/media3/common/m0$b;

    .line 243
    const-string v1, "track-id"

    .line 245
    invoke-virtual {p0, v1}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 248
    move-result v2

    .line 249
    if-eqz v2, :cond_9

    .line 251
    invoke-virtual {p0, v1}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 254
    move-result p0

    .line 255
    invoke-virtual {v0, p0}, Landroidx/media3/common/m0$b;->j0(I)Landroidx/media3/common/m0$b;

    .line 258
    :cond_9
    invoke-virtual {v0}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 261
    move-result-object p0

    .line 262
    return-object p0

    .line 263
    :cond_a
    invoke-virtual {v2}, Ljava/nio/Buffer;->remaining()I

    .line 266
    move-result v3

    .line 267
    new-array v3, v3, [B

    .line 269
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    .line 272
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->rewind()Ljava/nio/Buffer;

    .line 275
    invoke-virtual {v1, v3}, Lcom/google/common/collect/k6$a;->j(Ljava/lang/Object;)Lcom/google/common/collect/k6$a;

    .line 278
    add-int/lit8 v4, v4, 0x1

    .line 280
    goto :goto_8
.end method

.method public static b(Landroidx/media3/common/m0;)Landroid/media/MediaFormat;
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "InlinedApi"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/media/MediaFormat;

    .line 3
    invoke-direct {v0}, Landroid/media/MediaFormat;-><init>()V

    .line 6
    iget v1, p0, Landroidx/media3/common/m0;->j:I

    .line 8
    const-string v2, "bitrate"

    .line 10
    invoke-static {v0, v2, v1}, Landroidx/media3/common/util/g0;->t(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    .line 13
    const-string v1, "max-bitrate"

    .line 15
    iget v2, p0, Landroidx/media3/common/m0;->i:I

    .line 17
    invoke-static {v0, v1, v2}, Landroidx/media3/common/util/g0;->t(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    .line 20
    const-string v1, "channel-count"

    .line 22
    iget v2, p0, Landroidx/media3/common/m0;->H:I

    .line 24
    invoke-static {v0, v1, v2}, Landroidx/media3/common/util/g0;->t(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    .line 27
    iget v1, p0, Landroidx/media3/common/m0;->H:I

    .line 29
    invoke-static {v1}, Landroidx/media3/common/util/r1;->d0(I)I

    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_0

    .line 35
    const-string v2, "channel-mask"

    .line 37
    invoke-virtual {v0, v2, v1}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 40
    :cond_0
    iget-object v1, p0, Landroidx/media3/common/m0;->F:Landroidx/media3/common/a0;

    .line 42
    invoke-static {v0, v1}, Landroidx/media3/common/util/g0;->r(Landroid/media/MediaFormat;Landroidx/media3/common/a0;)V

    .line 45
    const-string v1, "mime"

    .line 47
    iget-object v2, p0, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 49
    invoke-static {v0, v1, v2}, Landroidx/media3/common/util/g0;->w(Landroid/media/MediaFormat;Ljava/lang/String;Ljava/lang/String;)V

    .line 52
    const-string v1, "codecs-string"

    .line 54
    iget-object v2, p0, Landroidx/media3/common/m0;->k:Ljava/lang/String;

    .line 56
    invoke-static {v0, v1, v2}, Landroidx/media3/common/util/g0;->w(Landroid/media/MediaFormat;Ljava/lang/String;Ljava/lang/String;)V

    .line 59
    const-string v1, "frame-rate"

    .line 61
    iget v2, p0, Landroidx/media3/common/m0;->A:F

    .line 63
    invoke-static {v0, v1, v2}, Landroidx/media3/common/util/g0;->s(Landroid/media/MediaFormat;Ljava/lang/String;F)V

    .line 66
    const-string v1, "width"

    .line 68
    iget v2, p0, Landroidx/media3/common/m0;->w:I

    .line 70
    invoke-static {v0, v1, v2}, Landroidx/media3/common/util/g0;->t(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    .line 73
    const-string v1, "height"

    .line 75
    iget v2, p0, Landroidx/media3/common/m0;->x:I

    .line 77
    invoke-static {v0, v1, v2}, Landroidx/media3/common/util/g0;->t(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    .line 80
    iget-object v1, p0, Landroidx/media3/common/m0;->s:Ljava/util/List;

    .line 82
    invoke-static {v0, v1}, Landroidx/media3/common/util/g0;->y(Landroid/media/MediaFormat;Ljava/util/List;)V

    .line 85
    iget v1, p0, Landroidx/media3/common/m0;->J:I

    .line 87
    invoke-static {v0, v1}, Landroidx/media3/common/util/g0;->u(Landroid/media/MediaFormat;I)V

    .line 90
    const-string v1, "language"

    .line 92
    iget-object v2, p0, Landroidx/media3/common/m0;->d:Ljava/lang/String;

    .line 94
    invoke-static {v0, v1, v2}, Landroidx/media3/common/util/g0;->w(Landroid/media/MediaFormat;Ljava/lang/String;Ljava/lang/String;)V

    .line 97
    const-string v1, "max-input-size"

    .line 99
    iget v2, p0, Landroidx/media3/common/m0;->q:I

    .line 101
    invoke-static {v0, v1, v2}, Landroidx/media3/common/util/g0;->t(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    .line 104
    const-string v1, "sample-rate"

    .line 106
    iget v2, p0, Landroidx/media3/common/m0;->I:I

    .line 108
    invoke-static {v0, v1, v2}, Landroidx/media3/common/util/g0;->t(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    .line 111
    const-string v1, "caption-service-number"

    .line 113
    iget v2, p0, Landroidx/media3/common/m0;->M:I

    .line 115
    invoke-static {v0, v1, v2}, Landroidx/media3/common/util/g0;->t(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    .line 118
    const-string v1, "rotation-degrees"

    .line 120
    iget v2, p0, Landroidx/media3/common/m0;->B:I

    .line 122
    invoke-virtual {v0, v1, v2}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 125
    iget v1, p0, Landroidx/media3/common/m0;->e:I

    .line 127
    and-int/lit8 v2, v1, 0x4

    .line 129
    const-string v3, "is-autoselect"

    .line 131
    invoke-static {v0, v3, v2}, Landroidx/media3/common/util/g0;->x(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    .line 134
    and-int/lit8 v2, v1, 0x1

    .line 136
    const-string v3, "is-default"

    .line 138
    invoke-static {v0, v3, v2}, Landroidx/media3/common/util/g0;->x(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    .line 141
    and-int/lit8 v1, v1, 0x2

    .line 143
    const-string v2, "is-forced-subtitle"

    .line 145
    invoke-static {v0, v2, v1}, Landroidx/media3/common/util/g0;->x(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    .line 148
    const-string v1, "encoder-delay"

    .line 150
    iget v2, p0, Landroidx/media3/common/m0;->K:I

    .line 152
    invoke-virtual {v0, v1, v2}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 155
    const-string v1, "encoder-padding"

    .line 157
    iget v2, p0, Landroidx/media3/common/m0;->L:I

    .line 159
    invoke-virtual {v0, v1, v2}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 162
    iget v1, p0, Landroidx/media3/common/m0;->C:F

    .line 164
    invoke-static {v0, v1}, Landroidx/media3/common/util/g0;->v(Landroid/media/MediaFormat;F)V

    .line 167
    iget-object p0, p0, Landroidx/media3/common/m0;->a:Ljava/lang/String;

    .line 169
    if-eqz p0, :cond_1

    .line 171
    :try_start_0
    const-string v1, "track-id"

    .line 173
    invoke-static {p0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 176
    move-result p0

    .line 177
    invoke-virtual {v0, v1, p0}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 180
    :catch_0
    :cond_1
    return-object v0
.end method

.method public static c(Ljava/nio/ByteBuffer;)[B
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/nio/Buffer;->remaining()I

    .line 4
    move-result v0

    .line 5
    new-array v0, v0, [B

    .line 7
    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    .line 10
    return-object v0
.end method

.method private static d(Landroid/media/MediaFormat;)Ljava/lang/String;
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "InlinedApi"
        }
    .end annotation

    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const-string v0, "mime"

    .line 3
    invoke-virtual {p0, v0}, Landroid/media/MediaFormat;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    move-result-object v1

    .line 7
    const-string v2, "video/3gpp"

    .line 9
    invoke-static {v1, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    move-result v1

    .line 13
    const-string v2, "level"

    .line 15
    const-string v3, "profile"

    .line 17
    if-eqz v1, :cond_0

    .line 19
    invoke-virtual {p0, v3}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 25
    invoke-virtual {p0, v2}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_0

    .line 31
    invoke-virtual {p0, v3}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 34
    move-result v0

    .line 35
    invoke-virtual {p0, v2}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 38
    move-result p0

    .line 39
    invoke-static {v0, p0}, Landroidx/media3/common/util/m;->k(II)Ljava/lang/String;

    .line 42
    move-result-object p0

    .line 43
    return-object p0

    .line 44
    :cond_0
    invoke-virtual {p0, v0}, Landroid/media/MediaFormat;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 47
    move-result-object v0

    .line 48
    const-string v1, "video/dolby-vision"

    .line 50
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_1

    .line 56
    invoke-virtual {p0, v3}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_1

    .line 62
    invoke-virtual {p0, v2}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 65
    move-result v0

    .line 66
    if-eqz v0, :cond_1

    .line 68
    invoke-virtual {p0, v3}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 71
    move-result v0

    .line 72
    invoke-static {v0}, Landroidx/media3/common/util/m;->q(I)I

    .line 75
    move-result v0

    .line 76
    invoke-virtual {p0, v2}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 79
    move-result p0

    .line 80
    invoke-static {p0}, Landroidx/media3/common/util/m;->p(I)I

    .line 83
    move-result p0

    .line 84
    invoke-static {v0, p0}, Landroidx/media3/common/util/m;->i(II)Ljava/lang/String;

    .line 87
    move-result-object p0

    .line 88
    return-object p0

    .line 89
    :cond_1
    const-string v0, "codecs-string"

    .line 91
    invoke-virtual {p0, v0}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 94
    move-result v1

    .line 95
    if-eqz v1, :cond_2

    .line 97
    invoke-virtual {p0, v0}, Landroid/media/MediaFormat;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 100
    move-result-object p0

    .line 101
    return-object p0

    .line 102
    :cond_2
    const/4 p0, 0x0

    .line 103
    return-object p0
.end method

.method public static e(Landroid/media/MediaFormat;)Landroidx/media3/common/a0;
    .locals 6
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const-string v0, "color-standard"

    .line 3
    const/4 v1, -0x1

    .line 4
    invoke-static {p0, v0, v1}, Landroidx/media3/common/util/g0;->h(Landroid/media/MediaFormat;Ljava/lang/String;I)I

    .line 7
    move-result v0

    .line 8
    const-string v2, "color-range"

    .line 10
    invoke-virtual {p0, v2}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 13
    move-result v3

    .line 14
    if-eqz v3, :cond_0

    .line 16
    invoke-virtual {p0, v2}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 19
    move-result v2

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v2, v1

    .line 22
    :goto_0
    const-string v3, "color-transfer"

    .line 24
    invoke-virtual {p0, v3}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 27
    move-result v4

    .line 28
    if-eqz v4, :cond_1

    .line 30
    invoke-virtual {p0, v3}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 33
    move-result v3

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move v3, v1

    .line 36
    :goto_1
    const-string v4, "hdr-static-info"

    .line 38
    invoke-virtual {p0, v4}, Landroid/media/MediaFormat;->getByteBuffer(Ljava/lang/String;)Ljava/nio/ByteBuffer;

    .line 41
    move-result-object p0

    .line 42
    const/4 v4, 0x0

    .line 43
    if-eqz p0, :cond_2

    .line 45
    invoke-virtual {p0}, Ljava/nio/Buffer;->remaining()I

    .line 48
    move-result v5

    .line 49
    new-array v5, v5, [B

    .line 51
    invoke-virtual {p0, v5}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    .line 54
    goto :goto_2

    .line 55
    :cond_2
    move-object v5, v4

    .line 56
    :goto_2
    invoke-static {v0}, Landroidx/media3/common/util/g0;->n(I)Z

    .line 59
    move-result p0

    .line 60
    if-nez p0, :cond_3

    .line 62
    move v0, v1

    .line 63
    :cond_3
    invoke-static {v2}, Landroidx/media3/common/util/g0;->m(I)Z

    .line 66
    move-result p0

    .line 67
    if-nez p0, :cond_4

    .line 69
    move v2, v1

    .line 70
    :cond_4
    invoke-static {v3}, Landroidx/media3/common/util/g0;->o(I)Z

    .line 73
    move-result p0

    .line 74
    if-nez p0, :cond_5

    .line 76
    move v3, v1

    .line 77
    :cond_5
    if-ne v0, v1, :cond_7

    .line 79
    if-ne v2, v1, :cond_7

    .line 81
    if-ne v3, v1, :cond_7

    .line 83
    if-eqz v5, :cond_6

    .line 85
    goto :goto_3

    .line 86
    :cond_6
    return-object v4

    .line 87
    :cond_7
    :goto_3
    new-instance p0, Landroidx/media3/common/a0$b;

    .line 89
    invoke-direct {p0}, Landroidx/media3/common/a0$b;-><init>()V

    .line 92
    invoke-virtual {p0, v0}, Landroidx/media3/common/a0$b;->d(I)Landroidx/media3/common/a0$b;

    .line 95
    invoke-virtual {p0, v2}, Landroidx/media3/common/a0$b;->c(I)Landroidx/media3/common/a0$b;

    .line 98
    invoke-virtual {p0, v3}, Landroidx/media3/common/a0$b;->e(I)Landroidx/media3/common/a0$b;

    .line 101
    invoke-virtual {p0, v5}, Landroidx/media3/common/a0$b;->f([B)Landroidx/media3/common/a0$b;

    .line 104
    invoke-virtual {p0}, Landroidx/media3/common/a0$b;->a()Landroidx/media3/common/a0;

    .line 107
    move-result-object p0

    .line 108
    return-object p0
.end method

.method public static f(Landroid/media/MediaFormat;Ljava/lang/String;F)F
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0, p1}, Landroid/media/MediaFormat;->getFloat(Ljava/lang/String;)F

    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    return p2
.end method

.method public static g(Landroid/media/MediaFormat;Ljava/lang/String;F)F
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return p2

    .line 8
    :cond_0
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 10
    const/16 v0, 0x1d

    .line 12
    if-lt p2, v0, :cond_2

    .line 14
    invoke-static {p0, p1}, Landroidx/media3/common/util/f0;->a(Landroid/media/MediaFormat;Ljava/lang/String;)I

    .line 17
    move-result p2

    .line 18
    const/4 v0, 0x3

    .line 19
    if-ne p2, v0, :cond_1

    .line 21
    invoke-virtual {p0, p1}, Landroid/media/MediaFormat;->getFloat(Ljava/lang/String;)F

    .line 24
    move-result p0

    .line 25
    return p0

    .line 26
    :cond_1
    invoke-virtual {p0, p1}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 29
    move-result p0

    .line 30
    int-to-float p0, p0

    .line 31
    return p0

    .line 32
    :cond_2
    :try_start_0
    invoke-virtual {p0, p1}, Landroid/media/MediaFormat;->getFloat(Ljava/lang/String;)F

    .line 35
    move-result p0
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    return p0

    .line 37
    :catch_0
    invoke-virtual {p0, p1}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 40
    move-result p0

    .line 41
    int-to-float p0, p0

    .line 42
    return p0
.end method

.method public static h(Landroid/media/MediaFormat;Ljava/lang/String;I)I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0, p1}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    return p2
.end method

.method private static i(Landroid/media/MediaFormat;F)F
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "InlinedApi"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "sar-width"

    .line 3
    invoke-virtual {p0, v0}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 9
    const-string v1, "sar-height"

    .line 11
    invoke-virtual {p0, v1}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 17
    invoke-virtual {p0, v0}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 20
    move-result p1

    .line 21
    int-to-float p1, p1

    .line 22
    invoke-virtual {p0, v1}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 25
    move-result p0

    .line 26
    int-to-float p0, p0

    .line 27
    div-float/2addr p1, p0

    .line 28
    :cond_0
    return p1
.end method

.method public static j(Landroid/media/MediaFormat;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 1
    .param p2    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0, p1}, Landroid/media/MediaFormat;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    return-object p2
.end method

.method public static k(Landroid/media/MediaFormat;)Ljava/lang/Integer;
    .locals 2
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const-string v0, "time-lapse-enable"

    .line 3
    invoke-virtual {p0, v0}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 9
    invoke-virtual {p0, v0}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 12
    move-result v0

    .line 13
    if-lez v0, :cond_0

    .line 15
    const-string v0, "time-lapse-fps"

    .line 17
    invoke-virtual {p0, v0}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 23
    invoke-virtual {p0, v0}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 26
    move-result p0

    .line 27
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    move-result-object p0

    .line 31
    return-object p0

    .line 32
    :cond_0
    const/4 p0, 0x0

    .line 33
    return-object p0
.end method

.method public static l(Landroid/media/MediaFormat;)Z
    .locals 1

    .prologue
    .line 1
    const-string v0, "mime"

    .line 3
    invoke-virtual {p0, v0}, Landroid/media/MediaFormat;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Landroidx/media3/common/h1;->r(Ljava/lang/String;)Z

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static m(I)Z
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eq p0, v0, :cond_1

    .line 5
    if-eq p0, v1, :cond_1

    .line 7
    const/4 v0, -0x1

    .line 8
    if-ne p0, v0, :cond_0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0

    .line 13
    :cond_1
    :goto_0
    return v1
.end method

.method private static n(I)Z
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eq p0, v0, :cond_1

    .line 5
    if-eq p0, v1, :cond_1

    .line 7
    const/4 v0, 0x6

    .line 8
    if-eq p0, v0, :cond_1

    .line 10
    const/4 v0, -0x1

    .line 11
    if-ne p0, v0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0

    .line 16
    :cond_1
    :goto_0
    return v1
.end method

.method private static o(I)Z
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p0, v0, :cond_1

    .line 4
    const/4 v1, 0x3

    .line 5
    if-eq p0, v1, :cond_1

    .line 7
    const/4 v1, 0x2

    .line 8
    if-eq p0, v1, :cond_1

    .line 10
    const/4 v1, 0x6

    .line 11
    if-eq p0, v1, :cond_1

    .line 13
    const/4 v1, 0x7

    .line 14
    if-eq p0, v1, :cond_1

    .line 16
    const/4 v1, -0x1

    .line 17
    if-ne p0, v1, :cond_0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return p0

    .line 22
    :cond_1
    :goto_0
    return v0
.end method

.method public static p(Landroid/media/MediaFormat;)Z
    .locals 1

    .prologue
    .line 1
    const-string v0, "mime"

    .line 3
    invoke-virtual {p0, v0}, Landroid/media/MediaFormat;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Landroidx/media3/common/h1;->w(Ljava/lang/String;)Z

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static q(Landroid/media/MediaFormat;Ljava/lang/String;[B)V
    .locals 0
    .param p2    # [B
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    invoke-static {p2}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p0, p1, p2}, Landroid/media/MediaFormat;->setByteBuffer(Ljava/lang/String;Ljava/nio/ByteBuffer;)V

    .line 10
    :cond_0
    return-void
.end method

.method public static r(Landroid/media/MediaFormat;Landroidx/media3/common/a0;)V
    .locals 2
    .param p1    # Landroidx/media3/common/a0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    const-string v0, "color-transfer"

    .line 5
    iget v1, p1, Landroidx/media3/common/a0;->c:I

    .line 7
    invoke-static {p0, v0, v1}, Landroidx/media3/common/util/g0;->t(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    .line 10
    const-string v0, "color-standard"

    .line 12
    iget v1, p1, Landroidx/media3/common/a0;->a:I

    .line 14
    invoke-static {p0, v0, v1}, Landroidx/media3/common/util/g0;->t(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    .line 17
    const-string v0, "color-range"

    .line 19
    iget v1, p1, Landroidx/media3/common/a0;->b:I

    .line 21
    invoke-static {p0, v0, v1}, Landroidx/media3/common/util/g0;->t(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    .line 24
    const-string v0, "hdr-static-info"

    .line 26
    iget-object p1, p1, Landroidx/media3/common/a0;->d:[B

    .line 28
    invoke-static {p0, v0, p1}, Landroidx/media3/common/util/g0;->q(Landroid/media/MediaFormat;Ljava/lang/String;[B)V

    .line 31
    :cond_0
    return-void
.end method

.method public static s(Landroid/media/MediaFormat;Ljava/lang/String;F)V
    .locals 1

    .prologue
    .line 1
    const/high16 v0, -0x40800000    # -1.0f

    .line 3
    cmpl-float v0, p2, v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0, p1, p2}, Landroid/media/MediaFormat;->setFloat(Ljava/lang/String;F)V

    .line 10
    :cond_0
    return-void
.end method

.method public static t(Landroid/media/MediaFormat;Ljava/lang/String;I)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    if-eq p2, v0, :cond_0

    .line 4
    invoke-virtual {p0, p1, p2}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 7
    :cond_0
    return-void
.end method

.method private static u(Landroid/media/MediaFormat;I)V
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "InlinedApi"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    if-ne p1, v0, :cond_0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const-string v0, "exo-pcm-encoding-int"

    .line 7
    invoke-static {p0, v0, p1}, Landroidx/media3/common/util/g0;->t(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    .line 10
    if-eqz p1, :cond_1

    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p1, v0, :cond_2

    .line 15
    const/4 v0, 0x3

    .line 16
    if-eq p1, v0, :cond_2

    .line 18
    const/4 v0, 0x4

    .line 19
    if-eq p1, v0, :cond_2

    .line 21
    const/16 v0, 0x15

    .line 23
    if-eq p1, v0, :cond_2

    .line 25
    const/16 v0, 0x16

    .line 27
    if-eq p1, v0, :cond_2

    .line 29
    :goto_0
    return-void

    .line 30
    :cond_1
    const/4 v0, 0x0

    .line 31
    :cond_2
    const-string p1, "pcm-encoding"

    .line 33
    invoke-virtual {p0, p1, v0}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 36
    return-void
.end method

.method private static v(Landroid/media/MediaFormat;F)V
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "InlinedApi"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "exo-pixel-width-height-ratio-float"

    .line 3
    invoke-virtual {p0, v0, p1}, Landroid/media/MediaFormat;->setFloat(Ljava/lang/String;F)V

    .line 6
    const/high16 v0, 0x3f800000    # 1.0f

    .line 8
    cmpg-float v1, p1, v0

    .line 10
    const/high16 v2, 0x40000000    # 2.0f

    .line 12
    if-gez v1, :cond_0

    .line 14
    int-to-float v0, v2

    .line 15
    mul-float/2addr p1, v0

    .line 16
    float-to-int p1, p1

    .line 17
    move v3, v2

    .line 18
    move v2, p1

    .line 19
    move p1, v3

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    cmpl-float v0, p1, v0

    .line 23
    if-lez v0, :cond_1

    .line 25
    int-to-float v0, v2

    .line 26
    div-float/2addr v0, p1

    .line 27
    float-to-int p1, v0

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v2, 0x1

    .line 30
    move p1, v2

    .line 31
    :goto_0
    const-string v0, "sar-width"

    .line 33
    invoke-virtual {p0, v0, v2}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 36
    const-string v0, "sar-height"

    .line 38
    invoke-virtual {p0, v0, p1}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 41
    return-void
.end method

.method public static w(Landroid/media/MediaFormat;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .param p2    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    invoke-virtual {p0, p1, p2}, Landroid/media/MediaFormat;->setString(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    :cond_0
    return-void
.end method

.method private static x(Landroid/media/MediaFormat;Ljava/lang/String;I)V
    .locals 0

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    const/4 p2, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 p2, 0x0

    .line 6
    :goto_0
    invoke-virtual {p0, p1, p2}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 9
    return-void
.end method

.method public static y(Landroid/media/MediaFormat;Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/media/MediaFormat;",
            "Ljava/util/List<",
            "[B>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 5
    move-result v1

    .line 6
    if-ge v0, v1, :cond_0

    .line 8
    const-string v1, "csd-"

    .line 10
    invoke-static {v1, v0}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 13
    move-result-object v1

    .line 14
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object v2

    .line 18
    check-cast v2, [B

    .line 20
    invoke-static {v2}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {p0, v1, v2}, Landroid/media/MediaFormat;->setByteBuffer(Ljava/lang/String;Ljava/nio/ByteBuffer;)V

    .line 27
    add-int/lit8 v0, v0, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    return-void
.end method
