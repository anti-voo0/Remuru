.class public final Landroidx/media3/common/audio/a0;
.super Landroidx/media3/common/audio/q;
.source "GainProcessor.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/common/audio/a0$a;
    }
.end annotation


# instance fields
.field private final i:Landroidx/media3/common/audio/a0$a;

.field private j:J


# direct methods
.method public constructor <init>(Landroidx/media3/common/audio/a0$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/audio/q;-><init>()V

    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    iput-object p1, p0, Landroidx/media3/common/audio/a0;->i:Landroidx/media3/common/audio/a0$a;

    .line 9
    return-void
.end method


# virtual methods
.method public c(Ljava/nio/ByteBuffer;)V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/audio/q;->b:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 3
    sget-object v1, Landroidx/media3/common/audio/AudioProcessor$a;->e:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 5
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    xor-int/2addr v0, v1

    .line 11
    const-string v2, "Audio processor must be configured and flushed before calling queueInput()."

    .line 13
    invoke-static {v0, v2}, Lcom/google/common/base/j0;->h0(ZLjava/lang/Object;)V

    .line 16
    invoke-virtual {p1}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_0

    .line 22
    return-void

    .line 23
    :cond_0
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 26
    move-result v0

    .line 27
    iget-object v2, p0, Landroidx/media3/common/audio/q;->b:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 29
    iget v2, v2, Landroidx/media3/common/audio/AudioProcessor$a;->d:I

    .line 31
    rem-int/2addr v0, v2

    .line 32
    const/4 v2, 0x0

    .line 33
    if-nez v0, :cond_1

    .line 35
    move v0, v1

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    move v0, v2

    .line 38
    :goto_0
    const-string v3, "Queued an incomplete frame."

    .line 40
    invoke-static {v0, v3}, Lcom/google/common/base/j0;->e(ZLjava/lang/Object;)V

    .line 43
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 46
    move-result v0

    .line 47
    invoke-virtual {p0, v0}, Landroidx/media3/common/audio/q;->n(I)Ljava/nio/ByteBuffer;

    .line 50
    move-result-object v0

    .line 51
    :goto_1
    invoke-virtual {p1}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 54
    move-result v3

    .line 55
    if-eqz v3, :cond_8

    .line 57
    iget-object v3, p0, Landroidx/media3/common/audio/a0;->i:Landroidx/media3/common/audio/a0$a;

    .line 59
    iget-wide v4, p0, Landroidx/media3/common/audio/a0;->j:J

    .line 61
    iget-object v6, p0, Landroidx/media3/common/audio/q;->b:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 63
    iget v6, v6, Landroidx/media3/common/audio/AudioProcessor$a;->a:I

    .line 65
    invoke-interface {v3, v4, v5, v6}, Landroidx/media3/common/audio/a0$a;->a(JI)F

    .line 68
    move-result v3

    .line 69
    const/high16 v4, 0x3f800000    # 1.0f

    .line 71
    cmpl-float v4, v3, v4

    .line 73
    if-nez v4, :cond_4

    .line 75
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    .line 78
    move-result v3

    .line 79
    iget-object v4, p0, Landroidx/media3/common/audio/a0;->i:Landroidx/media3/common/audio/a0$a;

    .line 81
    iget-wide v5, p0, Landroidx/media3/common/audio/a0;->j:J

    .line 83
    iget-object v7, p0, Landroidx/media3/common/audio/q;->b:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 85
    iget v7, v7, Landroidx/media3/common/audio/AudioProcessor$a;->a:I

    .line 87
    invoke-interface {v4, v5, v6, v7}, Landroidx/media3/common/audio/a0$a;->b(JI)J

    .line 90
    move-result-wide v4

    .line 91
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 96
    cmp-long v6, v4, v6

    .line 98
    if-eqz v6, :cond_2

    .line 100
    move v6, v1

    .line 101
    goto :goto_2

    .line 102
    :cond_2
    move v6, v2

    .line 103
    :goto_2
    const-string v7, "Expected a valid end boundary for unity region."

    .line 105
    invoke-static {v6, v7}, Lcom/google/common/base/j0;->h0(ZLjava/lang/Object;)V

    .line 108
    const-wide/high16 v6, -0x8000000000000000L

    .line 110
    cmp-long v6, v4, v6

    .line 112
    if-eqz v6, :cond_3

    .line 114
    iget-wide v6, p0, Landroidx/media3/common/audio/a0;->j:J

    .line 116
    sub-long/2addr v4, v6

    .line 117
    iget-object v6, p0, Landroidx/media3/common/audio/q;->b:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 119
    iget v6, v6, Landroidx/media3/common/audio/AudioProcessor$a;->d:I

    .line 121
    int-to-long v6, v6

    .line 122
    mul-long/2addr v4, v6

    .line 123
    long-to-int v4, v4

    .line 124
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 127
    move-result v5

    .line 128
    add-int/2addr v5, v4

    .line 129
    invoke-static {v3, v5}, Ljava/lang/Math;->min(II)I

    .line 132
    move-result v4

    .line 133
    invoke-virtual {p1, v4}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 136
    :cond_3
    iget-wide v4, p0, Landroidx/media3/common/audio/a0;->j:J

    .line 138
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 141
    move-result v6

    .line 142
    iget-object v7, p0, Landroidx/media3/common/audio/q;->b:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 144
    iget v7, v7, Landroidx/media3/common/audio/AudioProcessor$a;->d:I

    .line 146
    div-int/2addr v6, v7

    .line 147
    int-to-long v6, v6

    .line 148
    add-long/2addr v4, v6

    .line 149
    iput-wide v4, p0, Landroidx/media3/common/audio/a0;->j:J

    .line 151
    invoke-virtual {v0, p1}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 154
    invoke-virtual {p1, v3}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 157
    goto :goto_1

    .line 158
    :cond_4
    move v4, v2

    .line 159
    :goto_3
    iget-object v5, p0, Landroidx/media3/common/audio/q;->b:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 161
    iget v6, v5, Landroidx/media3/common/audio/AudioProcessor$a;->b:I

    .line 163
    if-ge v4, v6, :cond_7

    .line 165
    iget v5, v5, Landroidx/media3/common/audio/AudioProcessor$a;->c:I

    .line 167
    const/4 v6, 0x2

    .line 168
    if-eq v5, v6, :cond_6

    .line 170
    const/4 v6, 0x4

    .line 171
    if-ne v5, v6, :cond_5

    .line 173
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->getFloat()F

    .line 176
    move-result v5

    .line 177
    mul-float/2addr v5, v3

    .line 178
    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->putFloat(F)Ljava/nio/ByteBuffer;

    .line 181
    goto :goto_4

    .line 182
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 184
    new-instance v0, Ljava/lang/StringBuilder;

    .line 186
    const-string v1, "Unexpected PCM encoding: "

    .line 188
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 191
    iget-object v1, p0, Landroidx/media3/common/audio/q;->b:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 193
    iget v1, v1, Landroidx/media3/common/audio/AudioProcessor$a;->c:I

    .line 195
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 198
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 201
    move-result-object v0

    .line 202
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 205
    throw p1

    .line 206
    :cond_6
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->getShort()S

    .line 209
    move-result v5

    .line 210
    int-to-float v5, v5

    .line 211
    mul-float/2addr v5, v3

    .line 212
    float-to-int v5, v5

    .line 213
    int-to-short v5, v5

    .line 214
    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 217
    :goto_4
    add-int/lit8 v4, v4, 0x1

    .line 219
    goto :goto_3

    .line 220
    :cond_7
    iget-wide v3, p0, Landroidx/media3/common/audio/a0;->j:J

    .line 222
    const-wide/16 v5, 0x1

    .line 224
    add-long/2addr v3, v5

    .line 225
    iput-wide v3, p0, Landroidx/media3/common/audio/a0;->j:J

    .line 227
    goto/16 :goto_1

    .line 229
    :cond_8
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 232
    return-void
.end method

.method public i(Landroidx/media3/common/audio/AudioProcessor$a;)Landroidx/media3/common/audio/AudioProcessor$a;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/audio/AudioProcessor$UnhandledAudioFormatException;
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget v0, p1, Landroidx/media3/common/audio/AudioProcessor$a;->c:I

    .line 3
    const/4 v1, 0x2

    .line 4
    if-eq v0, v1, :cond_1

    .line 6
    const/4 v1, 0x4

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, Landroidx/media3/common/audio/AudioProcessor$UnhandledAudioFormatException;

    .line 12
    const-string v1, "Invalid PCM encoding. Expected 16 bit PCM or float PCM."

    .line 14
    invoke-direct {v0, v1, p1}, Landroidx/media3/common/audio/AudioProcessor$UnhandledAudioFormatException;-><init>(Ljava/lang/String;Landroidx/media3/common/audio/AudioProcessor$a;)V

    .line 17
    throw v0

    .line 18
    :cond_1
    :goto_0
    return-object p1
.end method

.method public isActive()Z
    .locals 4

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/media3/common/audio/q;->isActive()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/media3/common/audio/q;->b:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 9
    sget-object v1, Landroidx/media3/common/audio/AudioProcessor$a;->e:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 11
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 17
    iget-object v0, p0, Landroidx/media3/common/audio/a0;->i:Landroidx/media3/common/audio/a0$a;

    .line 19
    iget-object v1, p0, Landroidx/media3/common/audio/q;->b:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 21
    iget v1, v1, Landroidx/media3/common/audio/AudioProcessor$a;->a:I

    .line 23
    const-wide/16 v2, 0x0

    .line 25
    invoke-interface {v0, v2, v3, v1}, Landroidx/media3/common/audio/a0$a;->b(JI)J

    .line 28
    move-result-wide v0

    .line 29
    const-wide/high16 v2, -0x8000000000000000L

    .line 31
    cmp-long v0, v0, v2

    .line 33
    if-eqz v0, :cond_0

    .line 35
    const/4 v0, 0x1

    .line 36
    return v0

    .line 37
    :cond_0
    const/4 v0, 0x0

    .line 38
    return v0
.end method

.method public k(Landroidx/media3/common/audio/AudioProcessor$b;)V
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p1, Landroidx/media3/common/audio/AudioProcessor$b;->a:J

    .line 3
    iget-object p1, p0, Landroidx/media3/common/audio/q;->b:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 5
    iget p1, p1, Landroidx/media3/common/audio/AudioProcessor$a;->a:I

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/media3/common/util/r1;->R(JI)J

    .line 10
    move-result-wide v0

    .line 11
    iput-wide v0, p0, Landroidx/media3/common/audio/a0;->j:J

    .line 13
    return-void
.end method

.method public m()V
    .locals 2

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    iput-wide v0, p0, Landroidx/media3/common/audio/a0;->j:J

    .line 5
    return-void
.end method
