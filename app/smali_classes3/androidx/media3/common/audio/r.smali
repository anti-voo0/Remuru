.class public final Landroidx/media3/common/audio/r;
.super Landroidx/media3/common/audio/q;
.source "ChannelMixingAudioProcessor.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final i:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Landroidx/media3/common/audio/s;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/audio/q;-><init>()V

    .line 4
    new-instance v0, Landroid/util/SparseArray;

    .line 6
    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/media3/common/audio/r;->i:Landroid/util/SparseArray;

    .line 11
    return-void
.end method


# virtual methods
.method public c(Ljava/nio/ByteBuffer;)V
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/audio/r;->i:Landroid/util/SparseArray;

    .line 3
    iget-object v1, p0, Landroidx/media3/common/audio/q;->b:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 5
    iget v1, v1, Landroidx/media3/common/audio/AudioProcessor$a;->b:I

    .line 7
    invoke-virtual {v0, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 10
    move-result-object v0

    .line 11
    move-object v5, v0

    .line 12
    check-cast v5, Landroidx/media3/common/audio/s;

    .line 14
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 20
    move-result v0

    .line 21
    iget-object v1, p0, Landroidx/media3/common/audio/q;->b:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 23
    iget v1, v1, Landroidx/media3/common/audio/AudioProcessor$a;->d:I

    .line 25
    div-int v6, v0, v1

    .line 27
    iget-object v0, p0, Landroidx/media3/common/audio/q;->c:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 29
    iget v0, v0, Landroidx/media3/common/audio/AudioProcessor$a;->d:I

    .line 31
    mul-int/2addr v0, v6

    .line 32
    invoke-virtual {p0, v0}, Landroidx/media3/common/audio/q;->n(I)Ljava/nio/ByteBuffer;

    .line 35
    move-result-object v3

    .line 36
    iget-object v2, p0, Landroidx/media3/common/audio/q;->b:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 38
    iget-object v4, p0, Landroidx/media3/common/audio/q;->c:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 40
    const/4 v7, 0x0

    .line 41
    const/4 v8, 0x1

    .line 42
    move-object v1, p1

    .line 43
    invoke-static/range {v1 .. v8}, Landroidx/media3/common/audio/n;->f(Ljava/nio/ByteBuffer;Landroidx/media3/common/audio/AudioProcessor$a;Ljava/nio/ByteBuffer;Landroidx/media3/common/audio/AudioProcessor$a;Landroidx/media3/common/audio/s;IZZ)Ljava/nio/ByteBuffer;

    .line 46
    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 49
    return-void
.end method

.method protected i(Landroidx/media3/common/audio/AudioProcessor$a;)Landroidx/media3/common/audio/AudioProcessor$a;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/audio/AudioProcessor$UnhandledAudioFormatException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/media3/common/audio/n;->a(Landroidx/media3/common/audio/AudioProcessor$a;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 7
    iget-object v0, p0, Landroidx/media3/common/audio/r;->i:Landroid/util/SparseArray;

    .line 9
    iget v1, p1, Landroidx/media3/common/audio/AudioProcessor$a;->b:I

    .line 11
    invoke-virtual {v0, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroidx/media3/common/audio/s;

    .line 17
    if-eqz v0, :cond_1

    .line 19
    invoke-virtual {v0}, Landroidx/media3/common/audio/s;->m()Z

    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 25
    sget-object p1, Landroidx/media3/common/audio/AudioProcessor$a;->e:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 27
    return-object p1

    .line 28
    :cond_0
    new-instance v1, Landroidx/media3/common/audio/AudioProcessor$a;

    .line 30
    iget v2, p1, Landroidx/media3/common/audio/AudioProcessor$a;->a:I

    .line 32
    invoke-virtual {v0}, Landroidx/media3/common/audio/s;->j()I

    .line 35
    move-result v0

    .line 36
    iget p1, p1, Landroidx/media3/common/audio/AudioProcessor$a;->c:I

    .line 38
    invoke-direct {v1, v2, v0, p1}, Landroidx/media3/common/audio/AudioProcessor$a;-><init>(III)V

    .line 41
    return-object v1

    .line 42
    :cond_1
    new-instance v0, Landroidx/media3/common/audio/AudioProcessor$UnhandledAudioFormatException;

    .line 44
    const-string v1, "No mixing matrix for input channel count"

    .line 46
    invoke-direct {v0, v1, p1}, Landroidx/media3/common/audio/AudioProcessor$UnhandledAudioFormatException;-><init>(Ljava/lang/String;Landroidx/media3/common/audio/AudioProcessor$a;)V

    .line 49
    throw v0

    .line 50
    :cond_2
    new-instance v0, Landroidx/media3/common/audio/AudioProcessor$UnhandledAudioFormatException;

    .line 52
    invoke-direct {v0, p1}, Landroidx/media3/common/audio/AudioProcessor$UnhandledAudioFormatException;-><init>(Landroidx/media3/common/audio/AudioProcessor$a;)V

    .line 55
    throw v0
.end method

.method public o(Landroidx/media3/common/audio/s;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/common/audio/s;->h()I

    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Landroidx/media3/common/audio/r;->i:Landroid/util/SparseArray;

    .line 7
    invoke-virtual {v1, v0, p1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 10
    return-void
.end method
