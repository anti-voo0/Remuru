.class public final Landroidx/media3/exoplayer/audio/g1;
.super Landroidx/media3/common/audio/q;
.source "ChannelMappingAudioProcessor.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private i:[I
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private j:[I
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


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
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/g1;->j:[I

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 9
    move-result v1

    .line 10
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    .line 13
    move-result v2

    .line 14
    sub-int v3, v2, v1

    .line 16
    iget-object v4, p0, Landroidx/media3/common/audio/q;->b:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 18
    iget v4, v4, Landroidx/media3/common/audio/AudioProcessor$a;->d:I

    .line 20
    div-int/2addr v3, v4

    .line 21
    iget-object v4, p0, Landroidx/media3/common/audio/q;->c:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 23
    iget v4, v4, Landroidx/media3/common/audio/AudioProcessor$a;->d:I

    .line 25
    mul-int/2addr v3, v4

    .line 26
    invoke-virtual {p0, v3}, Landroidx/media3/common/audio/q;->n(I)Ljava/nio/ByteBuffer;

    .line 29
    move-result-object v3

    .line 30
    :goto_0
    if-ge v1, v2, :cond_7

    .line 32
    array-length v4, v0

    .line 33
    const/4 v5, 0x0

    .line 34
    :goto_1
    if-ge v5, v4, :cond_6

    .line 36
    aget v6, v0, v5

    .line 38
    iget-object v7, p0, Landroidx/media3/common/audio/q;->b:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 40
    iget v7, v7, Landroidx/media3/common/audio/AudioProcessor$a;->c:I

    .line 42
    invoke-static {v7}, Landroidx/media3/common/util/r1;->j0(I)I

    .line 45
    move-result v7

    .line 46
    mul-int/2addr v7, v6

    .line 47
    add-int/2addr v7, v1

    .line 48
    iget-object v6, p0, Landroidx/media3/common/audio/q;->b:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 50
    iget v6, v6, Landroidx/media3/common/audio/AudioProcessor$a;->c:I

    .line 52
    const/4 v8, 0x2

    .line 53
    if-eq v6, v8, :cond_5

    .line 55
    const/4 v8, 0x3

    .line 56
    if-eq v6, v8, :cond_4

    .line 58
    const/4 v8, 0x4

    .line 59
    if-eq v6, v8, :cond_3

    .line 61
    const/16 v8, 0x15

    .line 63
    if-eq v6, v8, :cond_2

    .line 65
    const/16 v8, 0x16

    .line 67
    if-eq v6, v8, :cond_1

    .line 69
    const/high16 v8, 0x10000000

    .line 71
    if-eq v6, v8, :cond_5

    .line 73
    const/high16 v8, 0x50000000

    .line 75
    if-eq v6, v8, :cond_2

    .line 77
    const/high16 v8, 0x60000000

    .line 79
    if-eq v6, v8, :cond_1

    .line 81
    const/high16 v8, 0x70000000

    .line 83
    if-ne v6, v8, :cond_0

    .line 85
    invoke-virtual {p1, v7}, Ljava/nio/ByteBuffer;->getDouble(I)D

    .line 88
    move-result-wide v6

    .line 89
    invoke-virtual {v3, v6, v7}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    .line 92
    goto :goto_2

    .line 93
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 95
    new-instance v0, Ljava/lang/StringBuilder;

    .line 97
    const-string v1, "Unexpected encoding: "

    .line 99
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 102
    iget-object v1, p0, Landroidx/media3/common/audio/q;->b:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 104
    iget v1, v1, Landroidx/media3/common/audio/AudioProcessor$a;->c:I

    .line 106
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 109
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 112
    move-result-object v0

    .line 113
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 116
    throw p1

    .line 117
    :cond_1
    invoke-virtual {p1, v7}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 120
    move-result v6

    .line 121
    invoke-virtual {v3, v6}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 124
    goto :goto_2

    .line 125
    :cond_2
    invoke-static {p1, v7}, Landroidx/media3/common/util/r1;->B0(Ljava/nio/ByteBuffer;I)I

    .line 128
    move-result v6

    .line 129
    invoke-static {v3, v6}, Landroidx/media3/common/util/r1;->d2(Ljava/nio/ByteBuffer;I)V

    .line 132
    goto :goto_2

    .line 133
    :cond_3
    invoke-virtual {p1, v7}, Ljava/nio/ByteBuffer;->getFloat(I)F

    .line 136
    move-result v6

    .line 137
    invoke-virtual {v3, v6}, Ljava/nio/ByteBuffer;->putFloat(F)Ljava/nio/ByteBuffer;

    .line 140
    goto :goto_2

    .line 141
    :cond_4
    invoke-virtual {p1, v7}, Ljava/nio/ByteBuffer;->get(I)B

    .line 144
    move-result v6

    .line 145
    invoke-virtual {v3, v6}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 148
    goto :goto_2

    .line 149
    :cond_5
    invoke-virtual {p1, v7}, Ljava/nio/ByteBuffer;->getShort(I)S

    .line 152
    move-result v6

    .line 153
    invoke-virtual {v3, v6}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 156
    :goto_2
    add-int/lit8 v5, v5, 0x1

    .line 158
    goto :goto_1

    .line 159
    :cond_6
    iget-object v4, p0, Landroidx/media3/common/audio/q;->b:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 161
    iget v4, v4, Landroidx/media3/common/audio/AudioProcessor$a;->d:I

    .line 163
    add-int/2addr v1, v4

    .line 164
    goto/16 :goto_0

    .line 166
    :cond_7
    invoke-virtual {p1, v2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 169
    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 172
    return-void
.end method

.method public i(Landroidx/media3/common/audio/AudioProcessor$a;)Landroidx/media3/common/audio/AudioProcessor$a;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/audio/AudioProcessor$UnhandledAudioFormatException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/g1;->i:[I

    .line 3
    if-nez v0, :cond_0

    .line 5
    sget-object p1, Landroidx/media3/common/audio/AudioProcessor$a;->e:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 7
    return-object p1

    .line 8
    :cond_0
    iget v1, p1, Landroidx/media3/common/audio/AudioProcessor$a;->c:I

    .line 10
    invoke-static {v1}, Landroidx/media3/common/util/r1;->p1(I)Z

    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_6

    .line 16
    iget v1, p1, Landroidx/media3/common/audio/AudioProcessor$a;->b:I

    .line 18
    array-length v2, v0

    .line 19
    const/4 v3, 0x0

    .line 20
    const/4 v4, 0x1

    .line 21
    if-eq v1, v2, :cond_1

    .line 23
    move v1, v4

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    move v1, v3

    .line 26
    :goto_0
    move v2, v3

    .line 27
    :goto_1
    array-length v5, v0

    .line 28
    if-ge v2, v5, :cond_4

    .line 30
    aget v5, v0, v2

    .line 32
    iget v6, p1, Landroidx/media3/common/audio/AudioProcessor$a;->b:I

    .line 34
    if-ge v5, v6, :cond_3

    .line 36
    if-eq v5, v2, :cond_2

    .line 38
    move v5, v4

    .line 39
    goto :goto_2

    .line 40
    :cond_2
    move v5, v3

    .line 41
    :goto_2
    or-int/2addr v1, v5

    .line 42
    add-int/lit8 v2, v2, 0x1

    .line 44
    goto :goto_1

    .line 45
    :cond_3
    new-instance v1, Landroidx/media3/common/audio/AudioProcessor$UnhandledAudioFormatException;

    .line 47
    new-instance v2, Ljava/lang/StringBuilder;

    .line 49
    const-string v3, "Channel map ("

    .line 51
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 54
    invoke-static {v0}, Ljava/util/Arrays;->toString([I)Ljava/lang/String;

    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    const-string v0, ") trying to access non-existent input channel."

    .line 63
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    move-result-object v0

    .line 70
    invoke-direct {v1, v0, p1}, Landroidx/media3/common/audio/AudioProcessor$UnhandledAudioFormatException;-><init>(Ljava/lang/String;Landroidx/media3/common/audio/AudioProcessor$a;)V

    .line 73
    throw v1

    .line 74
    :cond_4
    if-eqz v1, :cond_5

    .line 76
    new-instance v1, Landroidx/media3/common/audio/AudioProcessor$a;

    .line 78
    iget v2, p1, Landroidx/media3/common/audio/AudioProcessor$a;->a:I

    .line 80
    array-length v0, v0

    .line 81
    iget p1, p1, Landroidx/media3/common/audio/AudioProcessor$a;->c:I

    .line 83
    invoke-direct {v1, v2, v0, p1}, Landroidx/media3/common/audio/AudioProcessor$a;-><init>(III)V

    .line 86
    return-object v1

    .line 87
    :cond_5
    sget-object p1, Landroidx/media3/common/audio/AudioProcessor$a;->e:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 89
    return-object p1

    .line 90
    :cond_6
    new-instance v0, Landroidx/media3/common/audio/AudioProcessor$UnhandledAudioFormatException;

    .line 92
    invoke-direct {v0, p1}, Landroidx/media3/common/audio/AudioProcessor$UnhandledAudioFormatException;-><init>(Landroidx/media3/common/audio/AudioProcessor$a;)V

    .line 95
    throw v0
.end method

.method protected k(Landroidx/media3/common/audio/AudioProcessor$b;)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/g1;->i:[I

    .line 3
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/g1;->j:[I

    .line 5
    return-void
.end method

.method protected m()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/g1;->j:[I

    .line 4
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/g1;->i:[I

    .line 6
    return-void
.end method

.method public o([I)V
    .locals 0
    .param p1    # [I
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/g1;->i:[I

    .line 3
    return-void
.end method
