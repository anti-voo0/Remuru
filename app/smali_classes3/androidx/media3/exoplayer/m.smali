.class public Landroidx/media3/exoplayer/m;
.super Ljava/lang/Object;
.source "DefaultRenderersFactory.java"

# interfaces
.implements Landroidx/media3/exoplayer/m5;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/m$a;
    }
.end annotation


# static fields
.field public static final n:J = 0x1388L

.field public static final o:I = 0x0

.field public static final p:I = 0x1

.field public static final q:I = 0x2

.field public static final r:I = 0x32

.field private static final s:I = 0x4

.field private static final t:Ljava/lang/String;


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Landroidx/media3/exoplayer/mediacodec/m;

.field private c:I

.field private d:J

.field private e:Z

.field private f:Landroidx/media3/exoplayer/mediacodec/h0;

.field private g:Z

.field private h:Z

.field private i:Z

.field private j:Z

.field private k:J

.field private l:Z

.field private m:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "DefaultRenderersFactory"

    sput-object v0, Landroidx/media3/exoplayer/m;->t:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/m;->a:Landroid/content/Context;

    .line 6
    new-instance v0, Landroidx/media3/exoplayer/mediacodec/m;

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p1, v1, v1}, Landroidx/media3/exoplayer/mediacodec/m;-><init>(Landroid/content/Context;Lcom/google/common/base/s0;Lcom/google/common/base/s0;)V

    .line 12
    iput-object v0, p0, Landroidx/media3/exoplayer/m;->b:Landroidx/media3/exoplayer/mediacodec/m;

    .line 14
    const/4 p1, 0x0

    .line 15
    iput p1, p0, Landroidx/media3/exoplayer/m;->c:I

    .line 17
    const-wide/16 v0, 0x1388

    .line 19
    iput-wide v0, p0, Landroidx/media3/exoplayer/m;->d:J

    .line 21
    sget-object p1, Landroidx/media3/exoplayer/mediacodec/h0;->a:Landroidx/media3/exoplayer/mediacodec/h0;

    .line 23
    iput-object p1, p0, Landroidx/media3/exoplayer/m;->f:Landroidx/media3/exoplayer/mediacodec/h0;

    .line 25
    const/4 p1, 0x1

    .line 26
    iput-boolean p1, p0, Landroidx/media3/exoplayer/m;->j:Z

    .line 28
    const-wide/16 v0, 0x3a98

    .line 30
    iput-wide v0, p0, Landroidx/media3/exoplayer/m;->k:J

    .line 32
    return-void
.end method


# virtual methods
.method public A(Z)Landroidx/media3/exoplayer/m;
    .locals 0
    .annotation build Landroidx/media3/common/util/u;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/m;->m:Z

    .line 3
    return-object p0
.end method

.method public final B(I)Landroidx/media3/exoplayer/m;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/exoplayer/m;->c:I

    .line 3
    return-object p0
.end method

.method public final C(Landroidx/media3/exoplayer/mediacodec/h0;)Landroidx/media3/exoplayer/m;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/m;->f:Landroidx/media3/exoplayer/mediacodec/h0;

    .line 3
    return-object p0
.end method

.method public a(Landroidx/media3/exoplayer/h5;Landroid/os/Handler;Landroidx/media3/exoplayer/video/r0;Landroidx/media3/exoplayer/audio/f0;Landroidx/media3/exoplayer/text/h;Landroidx/media3/exoplayer/metadata/b;)Landroidx/media3/exoplayer/h5;
    .locals 10
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/media3/exoplayer/h5;->h()I

    .line 4
    move-result p4

    .line 5
    const/4 p5, 0x2

    .line 6
    if-ne p4, p5, :cond_0

    .line 8
    iget-object v2, p0, Landroidx/media3/exoplayer/m;->a:Landroid/content/Context;

    .line 10
    iget v3, p0, Landroidx/media3/exoplayer/m;->c:I

    .line 12
    iget-object v4, p0, Landroidx/media3/exoplayer/m;->f:Landroidx/media3/exoplayer/mediacodec/h0;

    .line 14
    iget-boolean v5, p0, Landroidx/media3/exoplayer/m;->e:Z

    .line 16
    iget-wide v8, p0, Landroidx/media3/exoplayer/m;->d:J

    .line 18
    move-object v0, p0

    .line 19
    move-object v1, p1

    .line 20
    move-object v6, p2

    .line 21
    move-object v7, p3

    .line 22
    invoke-virtual/range {v0 .. v9}, Landroidx/media3/exoplayer/m;->j(Landroidx/media3/exoplayer/h5;Landroid/content/Context;ILandroidx/media3/exoplayer/mediacodec/h0;ZLandroid/os/Handler;Landroidx/media3/exoplayer/video/r0;J)Landroidx/media3/exoplayer/h5;

    .line 25
    move-result-object p1

    .line 26
    return-object p1

    .line 27
    :cond_0
    const/4 p1, 0x0

    .line 28
    return-object p1
.end method

.method public b(Landroid/os/Handler;Landroidx/media3/exoplayer/video/r0;Landroidx/media3/exoplayer/audio/f0;Landroidx/media3/exoplayer/text/h;Landroidx/media3/exoplayer/metadata/b;)[Landroidx/media3/exoplayer/h5;
    .locals 10

    .prologue
    .line 1
    new-instance v5, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 6
    iget-object v1, p0, Landroidx/media3/exoplayer/m;->a:Landroid/content/Context;

    .line 8
    iget v2, p0, Landroidx/media3/exoplayer/m;->c:I

    .line 10
    iget-object v3, p0, Landroidx/media3/exoplayer/m;->f:Landroidx/media3/exoplayer/mediacodec/h0;

    .line 12
    iget-boolean v4, p0, Landroidx/media3/exoplayer/m;->e:Z

    .line 14
    iget-wide v7, p0, Landroidx/media3/exoplayer/m;->d:J

    .line 16
    move-object v0, p0

    .line 17
    move-object v6, p2

    .line 18
    move-object v9, v5

    .line 19
    move-object v5, p1

    .line 20
    invoke-virtual/range {v0 .. v9}, Landroidx/media3/exoplayer/m;->l(Landroid/content/Context;ILandroidx/media3/exoplayer/mediacodec/h0;ZLandroid/os/Handler;Landroidx/media3/exoplayer/video/r0;JLjava/util/ArrayList;)V

    .line 23
    move-object v8, v9

    .line 24
    iget-object p1, v0, Landroidx/media3/exoplayer/m;->a:Landroid/content/Context;

    .line 26
    iget-boolean p2, v0, Landroidx/media3/exoplayer/m;->g:Z

    .line 28
    iget-boolean v1, v0, Landroidx/media3/exoplayer/m;->h:Z

    .line 30
    invoke-virtual {p0, p1, p2, v1}, Landroidx/media3/exoplayer/m;->d(Landroid/content/Context;ZZ)Landroidx/media3/exoplayer/audio/AudioSink;

    .line 33
    move-result-object p1

    .line 34
    iget-object v1, v0, Landroidx/media3/exoplayer/m;->a:Landroid/content/Context;

    .line 36
    iget v2, v0, Landroidx/media3/exoplayer/m;->c:I

    .line 38
    iget-object v3, v0, Landroidx/media3/exoplayer/m;->f:Landroidx/media3/exoplayer/mediacodec/h0;

    .line 40
    iget-boolean v4, v0, Landroidx/media3/exoplayer/m;->e:Z

    .line 42
    move-object v7, p3

    .line 43
    move-object v6, v5

    .line 44
    move-object v5, p1

    .line 45
    invoke-virtual/range {v0 .. v8}, Landroidx/media3/exoplayer/m;->c(Landroid/content/Context;ILandroidx/media3/exoplayer/mediacodec/h0;ZLandroidx/media3/exoplayer/audio/AudioSink;Landroid/os/Handler;Landroidx/media3/exoplayer/audio/f0;Ljava/util/ArrayList;)V

    .line 48
    move-object v5, v8

    .line 49
    iget-object v1, v0, Landroidx/media3/exoplayer/m;->a:Landroid/content/Context;

    .line 51
    invoke-virtual {v6}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 54
    move-result-object v3

    .line 55
    iget v4, v0, Landroidx/media3/exoplayer/m;->c:I

    .line 57
    move-object v2, p4

    .line 58
    invoke-virtual/range {v0 .. v5}, Landroidx/media3/exoplayer/m;->k(Landroid/content/Context;Landroidx/media3/exoplayer/text/h;Landroid/os/Looper;ILjava/util/ArrayList;)V

    .line 61
    iget-object v1, v0, Landroidx/media3/exoplayer/m;->a:Landroid/content/Context;

    .line 63
    invoke-virtual {v6}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 66
    move-result-object v3

    .line 67
    iget v4, v0, Landroidx/media3/exoplayer/m;->c:I

    .line 69
    move-object v2, p5

    .line 70
    invoke-virtual/range {v0 .. v5}, Landroidx/media3/exoplayer/m;->h(Landroid/content/Context;Landroidx/media3/exoplayer/metadata/b;Landroid/os/Looper;ILjava/util/ArrayList;)V

    .line 73
    iget-object p1, v0, Landroidx/media3/exoplayer/m;->a:Landroid/content/Context;

    .line 75
    iget p2, v0, Landroidx/media3/exoplayer/m;->c:I

    .line 77
    invoke-virtual {p0, p1, p2, v5}, Landroidx/media3/exoplayer/m;->e(Landroid/content/Context;ILjava/util/ArrayList;)V

    .line 80
    iget-object p1, v0, Landroidx/media3/exoplayer/m;->a:Landroid/content/Context;

    .line 82
    invoke-virtual {p0, p1, v5}, Landroidx/media3/exoplayer/m;->f(Landroid/content/Context;Ljava/util/ArrayList;)V

    .line 85
    const/4 p1, 0x0

    .line 86
    new-array p1, p1, [Landroidx/media3/exoplayer/h5;

    .line 88
    invoke-virtual {v5, p1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 91
    move-result-object p1

    .line 92
    check-cast p1, [Landroidx/media3/exoplayer/h5;

    .line 94
    return-object p1
.end method

.method protected c(Landroid/content/Context;ILandroidx/media3/exoplayer/mediacodec/h0;ZLandroidx/media3/exoplayer/audio/AudioSink;Landroid/os/Handler;Landroidx/media3/exoplayer/audio/f0;Ljava/util/ArrayList;)V
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "I",
            "Landroidx/media3/exoplayer/mediacodec/h0;",
            "Z",
            "Landroidx/media3/exoplayer/audio/AudioSink;",
            "Landroid/os/Handler;",
            "Landroidx/media3/exoplayer/audio/f0;",
            "Ljava/util/ArrayList<",
            "Landroidx/media3/exoplayer/h5;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    move/from16 v0, p2

    .line 3
    move-object/from16 v9, p8

    .line 5
    const-string v10, "DefaultRenderersFactory"

    .line 7
    const-class v11, Landroidx/media3/exoplayer/audio/AudioSink;

    .line 9
    const-class v12, Landroidx/media3/exoplayer/audio/f0;

    .line 11
    const-class v13, Landroid/os/Handler;

    .line 13
    new-instance v1, Landroidx/media3/exoplayer/audio/w1;

    .line 15
    invoke-virtual {p0}, Landroidx/media3/exoplayer/m;->t()Landroidx/media3/exoplayer/mediacodec/u$b;

    .line 18
    move-result-object v3

    .line 19
    move-object v2, p1

    .line 20
    move-object/from16 v4, p3

    .line 22
    move/from16 v5, p4

    .line 24
    move-object/from16 v8, p5

    .line 26
    move-object/from16 v6, p6

    .line 28
    move-object/from16 v7, p7

    .line 30
    invoke-direct/range {v1 .. v8}, Landroidx/media3/exoplayer/audio/w1;-><init>(Landroid/content/Context;Landroidx/media3/exoplayer/mediacodec/u$b;Landroidx/media3/exoplayer/mediacodec/h0;ZLandroid/os/Handler;Landroidx/media3/exoplayer/audio/f0;Landroidx/media3/exoplayer/audio/AudioSink;)V

    .line 33
    invoke-virtual {v9, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 36
    if-nez v0, :cond_0

    .line 38
    goto/16 :goto_f

    .line 40
    :cond_0
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 43
    move-result v1

    .line 44
    const/4 v3, 0x2

    .line 45
    if-ne v0, v3, :cond_1

    .line 47
    add-int/lit8 v1, v1, -0x1

    .line 49
    :cond_1
    :try_start_0
    const-string v0, "androidx.media3.decoder.midi.MidiRenderer"

    .line 51
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 54
    move-result-object v0

    .line 55
    const-class v3, Landroid/content/Context;

    .line 57
    filled-new-array {v3, v13, v12, v11}, [Ljava/lang/Class;

    .line 60
    move-result-object v3

    .line 61
    invoke-virtual {v0, v3}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 64
    move-result-object v0

    .line 65
    filled-new-array {p1, v6, v7, v8}, [Ljava/lang/Object;

    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {v0, p1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    move-result-object p1

    .line 73
    check-cast p1, Landroidx/media3/exoplayer/h5;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 75
    add-int/lit8 v0, v1, 0x1

    .line 77
    :try_start_1
    invoke-virtual {v9, v1, p1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 80
    const-string p1, "Loaded MidiRenderer."

    .line 82
    invoke-static {v10, p1}, Landroidx/media3/common/util/c0;->h(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/ClassNotFoundException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 85
    goto :goto_2

    .line 86
    :catch_0
    move-exception v0

    .line 87
    move-object p1, v0

    .line 88
    goto :goto_0

    .line 89
    :catch_1
    move v1, v0

    .line 90
    goto :goto_1

    .line 91
    :goto_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 93
    const-string v1, "Error instantiating MIDI extension"

    .line 95
    invoke-direct {v0, v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 98
    throw v0

    .line 99
    :catch_2
    :goto_1
    move v0, v1

    .line 100
    :goto_2
    :try_start_2
    const-string p1, "androidx.media3.decoder.opus.LibopusAudioRenderer"

    .line 102
    invoke-static {p1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 105
    move-result-object p1

    .line 106
    filled-new-array {v13, v12, v11}, [Ljava/lang/Class;

    .line 109
    move-result-object v1

    .line 110
    invoke-virtual {p1, v1}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 113
    move-result-object p1

    .line 114
    filled-new-array {v6, v7, v8}, [Ljava/lang/Object;

    .line 117
    move-result-object v1

    .line 118
    invoke-virtual {p1, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    move-result-object p1

    .line 122
    check-cast p1, Landroidx/media3/exoplayer/h5;
    :try_end_2
    .catch Ljava/lang/ClassNotFoundException; {:try_start_2 .. :try_end_2} :catch_5
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_3

    .line 124
    add-int/lit8 v1, v0, 0x1

    .line 126
    :try_start_3
    invoke-virtual {v9, v0, p1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 129
    const-string p1, "Loaded LibopusAudioRenderer."

    .line 131
    invoke-static {v10, p1}, Landroidx/media3/common/util/c0;->h(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_3
    .catch Ljava/lang/ClassNotFoundException; {:try_start_3 .. :try_end_3} :catch_4
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    .line 134
    goto :goto_5

    .line 135
    :catch_3
    move-exception v0

    .line 136
    move-object p1, v0

    .line 137
    goto :goto_3

    .line 138
    :catch_4
    move v0, v1

    .line 139
    goto :goto_4

    .line 140
    :goto_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 142
    const-string v1, "Error instantiating Opus extension"

    .line 144
    invoke-direct {v0, v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 147
    throw v0

    .line 148
    :catch_5
    :goto_4
    move v1, v0

    .line 149
    :goto_5
    :try_start_4
    const-string p1, "androidx.media3.decoder.flac.LibflacAudioRenderer"

    .line 151
    invoke-static {p1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 154
    move-result-object p1

    .line 155
    filled-new-array {v13, v12, v11}, [Ljava/lang/Class;

    .line 158
    move-result-object v0

    .line 159
    invoke-virtual {p1, v0}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 162
    move-result-object p1

    .line 163
    filled-new-array {v6, v7, v8}, [Ljava/lang/Object;

    .line 166
    move-result-object v0

    .line 167
    invoke-virtual {p1, v0}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 170
    move-result-object p1

    .line 171
    check-cast p1, Landroidx/media3/exoplayer/h5;
    :try_end_4
    .catch Ljava/lang/ClassNotFoundException; {:try_start_4 .. :try_end_4} :catch_8
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_6

    .line 173
    add-int/lit8 v0, v1, 0x1

    .line 175
    :try_start_5
    invoke-virtual {v9, v1, p1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 178
    const-string p1, "Loaded LibflacAudioRenderer."

    .line 180
    invoke-static {v10, p1}, Landroidx/media3/common/util/c0;->h(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_5
    .catch Ljava/lang/ClassNotFoundException; {:try_start_5 .. :try_end_5} :catch_7
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_6

    .line 183
    goto :goto_8

    .line 184
    :catch_6
    move-exception v0

    .line 185
    move-object p1, v0

    .line 186
    goto :goto_6

    .line 187
    :catch_7
    move v1, v0

    .line 188
    goto :goto_7

    .line 189
    :goto_6
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 191
    const-string v1, "Error instantiating FLAC extension"

    .line 193
    invoke-direct {v0, v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 196
    throw v0

    .line 197
    :catch_8
    :goto_7
    move v0, v1

    .line 198
    :goto_8
    :try_start_6
    const-string p1, "androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer"

    .line 200
    invoke-static {p1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 203
    move-result-object p1

    .line 204
    filled-new-array {v13, v12, v11}, [Ljava/lang/Class;

    .line 207
    move-result-object v1

    .line 208
    invoke-virtual {p1, v1}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 211
    move-result-object p1

    .line 212
    filled-new-array {v6, v7, v8}, [Ljava/lang/Object;

    .line 215
    move-result-object v1

    .line 216
    invoke-virtual {p1, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 219
    move-result-object p1

    .line 220
    check-cast p1, Landroidx/media3/exoplayer/h5;
    :try_end_6
    .catch Ljava/lang/ClassNotFoundException; {:try_start_6 .. :try_end_6} :catch_b
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_9

    .line 222
    add-int/lit8 v1, v0, 0x1

    .line 224
    :try_start_7
    invoke-virtual {v9, v0, p1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 227
    const-string p1, "Loaded FfmpegAudioRenderer."

    .line 229
    invoke-static {v10, p1}, Landroidx/media3/common/util/c0;->h(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_7
    .catch Ljava/lang/ClassNotFoundException; {:try_start_7 .. :try_end_7} :catch_a
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_9

    .line 232
    goto :goto_b

    .line 233
    :catch_9
    move-exception v0

    .line 234
    move-object p1, v0

    .line 235
    goto :goto_9

    .line 236
    :catch_a
    move v0, v1

    .line 237
    goto :goto_a

    .line 238
    :goto_9
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 240
    const-string v1, "Error instantiating FFmpeg extension"

    .line 242
    invoke-direct {v0, v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 245
    throw v0

    .line 246
    :catch_b
    :goto_a
    move v1, v0

    .line 247
    :goto_b
    :try_start_8
    const-string p1, "androidx.media3.decoder.iamf.IamfAudioRenderer$Builder"

    .line 249
    invoke-static {p1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 252
    move-result-object p1

    .line 253
    filled-new-array {v11}, [Ljava/lang/Class;

    .line 256
    move-result-object v0

    .line 257
    invoke-virtual {p1, v0}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 260
    move-result-object v0

    .line 261
    filled-new-array {v8}, [Ljava/lang/Object;

    .line 264
    move-result-object v2

    .line 265
    invoke-virtual {v0, v2}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 268
    move-result-object v0

    .line 269
    const-string v2, "setEventHandlerAndListener"

    .line 271
    filled-new-array {v13, v12}, [Ljava/lang/Class;

    .line 274
    move-result-object v3

    .line 275
    invoke-virtual {p1, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 278
    move-result-object v2

    .line 279
    filled-new-array/range {p6 .. p7}, [Ljava/lang/Object;

    .line 282
    move-result-object v3

    .line 283
    invoke-virtual {v2, v0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 286
    const-string v2, "build"

    .line 288
    const/4 v3, 0x0

    .line 289
    invoke-virtual {p1, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 292
    move-result-object p1

    .line 293
    invoke-virtual {p1, v0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 296
    move-result-object p1

    .line 297
    check-cast p1, Landroidx/media3/exoplayer/h5;

    .line 299
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_8
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_8 .. :try_end_8} :catch_e
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_c

    .line 302
    add-int/lit8 v0, v1, 0x1

    .line 304
    :try_start_9
    invoke-virtual {v9, v1, p1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 307
    const-string p1, "Loaded IamfAudioRenderer."

    .line 309
    invoke-static {v10, p1}, Landroidx/media3/common/util/c0;->h(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_9
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_9 .. :try_end_9} :catch_d
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_c

    .line 312
    goto :goto_e

    .line 313
    :catch_c
    move-exception v0

    .line 314
    move-object p1, v0

    .line 315
    goto :goto_c

    .line 316
    :catch_d
    move v1, v0

    .line 317
    goto :goto_d

    .line 318
    :goto_c
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 320
    const-string v1, "Error instantiating IAMF extension"

    .line 322
    invoke-direct {v0, v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 325
    throw v0

    .line 326
    :catch_e
    :goto_d
    move v0, v1

    .line 327
    :goto_e
    :try_start_a
    const-string p1, "androidx.media3.decoder.mpegh.MpeghAudioRenderer"

    .line 329
    invoke-static {p1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 332
    move-result-object p1

    .line 333
    filled-new-array {v13, v12, v11}, [Ljava/lang/Class;

    .line 336
    move-result-object v1

    .line 337
    invoke-virtual {p1, v1}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 340
    move-result-object p1

    .line 341
    filled-new-array {v6, v7, v8}, [Ljava/lang/Object;

    .line 344
    move-result-object v1

    .line 345
    invoke-virtual {p1, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 348
    move-result-object p1

    .line 349
    check-cast p1, Landroidx/media3/exoplayer/h5;

    .line 351
    invoke-virtual {v9, v0, p1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 354
    const-string p1, "Loaded MpeghAudioRenderer."

    .line 356
    invoke-static {v10, p1}, Landroidx/media3/common/util/c0;->h(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_a
    .catch Ljava/lang/ClassNotFoundException; {:try_start_a .. :try_end_a} :catch_10
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_f

    .line 359
    goto :goto_f

    .line 360
    :catch_f
    move-exception v0

    .line 361
    move-object p1, v0

    .line 362
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 364
    const-string v1, "Error instantiating MPEG-H extension"

    .line 366
    invoke-direct {v0, v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 369
    throw v0

    .line 370
    :catch_10
    :goto_f
    return-void
.end method

.method protected d(Landroid/content/Context;ZZ)Landroidx/media3/exoplayer/audio/AudioSink;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/audio/o1$g;

    .line 3
    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/audio/o1$g;-><init>(Landroid/content/Context;)V

    .line 6
    invoke-virtual {v0, p2}, Landroidx/media3/exoplayer/audio/o1$g;->q(Z)Landroidx/media3/exoplayer/audio/o1$g;

    .line 9
    invoke-virtual {v0, p3}, Landroidx/media3/exoplayer/audio/o1$g;->o(Z)Landroidx/media3/exoplayer/audio/o1$g;

    .line 12
    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/o1$g;->g()Landroidx/media3/exoplayer/audio/o1;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method protected e(Landroid/content/Context;ILjava/util/ArrayList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "I",
            "Ljava/util/ArrayList<",
            "Landroidx/media3/exoplayer/h5;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance p1, Landroidx/media3/exoplayer/video/spherical/b;

    .line 3
    invoke-direct {p1}, Landroidx/media3/exoplayer/video/spherical/b;-><init>()V

    .line 6
    invoke-virtual {p3, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 9
    return-void
.end method

.method protected f(Landroid/content/Context;Ljava/util/ArrayList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/ArrayList<",
            "Landroidx/media3/exoplayer/h5;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p2}, Landroidx/media3/exoplayer/m;->g(Ljava/util/ArrayList;)V

    .line 4
    return-void
.end method

.method protected g(Ljava/util/ArrayList;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroidx/media3/exoplayer/h5;",
            ">;)V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/image/f;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/m;->a:Landroid/content/Context;

    .line 5
    invoke-virtual {p0, v1}, Landroidx/media3/exoplayer/m;->u(Landroid/content/Context;)Landroidx/media3/exoplayer/image/c$a;

    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-direct {v0, v1, v2}, Landroidx/media3/exoplayer/image/f;-><init>(Landroidx/media3/exoplayer/image/c$a;Landroidx/media3/exoplayer/image/ImageOutput;)V

    .line 13
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 16
    return-void
.end method

.method protected h(Landroid/content/Context;Landroidx/media3/exoplayer/metadata/b;Landroid/os/Looper;ILjava/util/ArrayList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroidx/media3/exoplayer/metadata/b;",
            "Landroid/os/Looper;",
            "I",
            "Ljava/util/ArrayList<",
            "Landroidx/media3/exoplayer/h5;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    :goto_0
    const/4 p4, 0x4

    .line 3
    if-ge p1, p4, :cond_0

    .line 5
    new-instance p4, Landroidx/media3/exoplayer/metadata/c;

    .line 7
    invoke-direct {p4, p2, p3}, Landroidx/media3/exoplayer/metadata/c;-><init>(Landroidx/media3/exoplayer/metadata/b;Landroid/os/Looper;)V

    .line 10
    invoke-virtual {p5, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    add-int/lit8 p1, p1, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    return-void
.end method

.method protected i(Landroid/content/Context;Landroid/os/Handler;ILjava/util/ArrayList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroid/os/Handler;",
            "I",
            "Ljava/util/ArrayList<",
            "Landroidx/media3/exoplayer/h5;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method protected j(Landroidx/media3/exoplayer/h5;Landroid/content/Context;ILandroidx/media3/exoplayer/mediacodec/h0;ZLandroid/os/Handler;Landroidx/media3/exoplayer/video/r0;J)Landroidx/media3/exoplayer/h5;
    .locals 0
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-boolean p3, p0, Landroidx/media3/exoplayer/m;->i:Z

    .line 3
    if-eqz p3, :cond_1

    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    move-result-object p1

    .line 9
    const-class p3, Landroidx/media3/exoplayer/video/k;

    .line 11
    if-ne p1, p3, :cond_1

    .line 13
    new-instance p1, Landroidx/media3/exoplayer/video/k$d;

    .line 15
    invoke-direct {p1, p2}, Landroidx/media3/exoplayer/video/k$d;-><init>(Landroid/content/Context;)V

    .line 18
    invoke-virtual {p0}, Landroidx/media3/exoplayer/m;->t()Landroidx/media3/exoplayer/mediacodec/u$b;

    .line 21
    move-result-object p2

    .line 22
    invoke-virtual {p1, p2}, Landroidx/media3/exoplayer/video/k$d;->u(Landroidx/media3/exoplayer/mediacodec/u$b;)Landroidx/media3/exoplayer/video/k$d;

    .line 25
    invoke-virtual {p1, p4}, Landroidx/media3/exoplayer/video/k$d;->A(Landroidx/media3/exoplayer/mediacodec/h0;)Landroidx/media3/exoplayer/video/k$d;

    .line 28
    invoke-virtual {p1, p8, p9}, Landroidx/media3/exoplayer/video/k$d;->s(J)Landroidx/media3/exoplayer/video/k$d;

    .line 31
    invoke-virtual {p1, p5}, Landroidx/media3/exoplayer/video/k$d;->v(Z)Landroidx/media3/exoplayer/video/k$d;

    .line 34
    invoke-virtual {p1, p6}, Landroidx/media3/exoplayer/video/k$d;->x(Landroid/os/Handler;)Landroidx/media3/exoplayer/video/k$d;

    .line 37
    invoke-virtual {p1, p7}, Landroidx/media3/exoplayer/video/k$d;->y(Landroidx/media3/exoplayer/video/r0;)Landroidx/media3/exoplayer/video/k$d;

    .line 40
    const/16 p2, 0x32

    .line 42
    invoke-virtual {p1, p2}, Landroidx/media3/exoplayer/video/k$d;->z(I)Landroidx/media3/exoplayer/video/k$d;

    .line 45
    iget-boolean p2, p0, Landroidx/media3/exoplayer/m;->j:Z

    .line 47
    invoke-virtual {p1, p2}, Landroidx/media3/exoplayer/video/k$d;->r(Z)Landroidx/media3/exoplayer/video/k$d;

    .line 50
    iget-wide p2, p0, Landroidx/media3/exoplayer/m;->k:J

    .line 52
    invoke-virtual {p1, p2, p3}, Landroidx/media3/exoplayer/video/k$d;->q(J)Landroidx/media3/exoplayer/video/k$d;

    .line 55
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 57
    const/16 p3, 0x22

    .line 59
    if-lt p2, p3, :cond_0

    .line 61
    iget-boolean p2, p0, Landroidx/media3/exoplayer/m;->l:Z

    .line 63
    invoke-virtual {p1, p2}, Landroidx/media3/exoplayer/video/k$d;->p(Z)Landroidx/media3/exoplayer/video/k$d;

    .line 66
    :cond_0
    invoke-virtual {p1}, Landroidx/media3/exoplayer/video/k$d;->o()Landroidx/media3/exoplayer/video/k;

    .line 69
    move-result-object p1

    .line 70
    return-object p1

    .line 71
    :cond_1
    const/4 p1, 0x0

    .line 72
    return-object p1
.end method

.method protected k(Landroid/content/Context;Landroidx/media3/exoplayer/text/h;Landroid/os/Looper;ILjava/util/ArrayList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroidx/media3/exoplayer/text/h;",
            "Landroid/os/Looper;",
            "I",
            "Ljava/util/ArrayList<",
            "Landroidx/media3/exoplayer/h5;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance p1, Landroidx/media3/exoplayer/text/i;

    .line 3
    invoke-direct {p1, p2, p3}, Landroidx/media3/exoplayer/text/i;-><init>(Landroidx/media3/exoplayer/text/h;Landroid/os/Looper;)V

    .line 6
    invoke-virtual {p5, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 9
    return-void
.end method

.method protected l(Landroid/content/Context;ILandroidx/media3/exoplayer/mediacodec/h0;ZLandroid/os/Handler;Landroidx/media3/exoplayer/video/r0;JLjava/util/ArrayList;)V
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "I",
            "Landroidx/media3/exoplayer/mediacodec/h0;",
            "Z",
            "Landroid/os/Handler;",
            "Landroidx/media3/exoplayer/video/r0;",
            "J",
            "Ljava/util/ArrayList<",
            "Landroidx/media3/exoplayer/h5;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    move/from16 v0, p2

    .line 3
    move-object/from16 v1, p5

    .line 5
    move-object/from16 v2, p6

    .line 7
    move-object/from16 v3, p9

    .line 9
    const-string v4, "DefaultRenderersFactory"

    .line 11
    sget-object v5, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 13
    const-class v6, Landroidx/media3/exoplayer/video/r0;

    .line 15
    const-class v7, Landroid/os/Handler;

    .line 17
    sget-object v8, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 19
    new-instance v9, Landroidx/media3/exoplayer/video/k$d;

    .line 21
    move-object v10, p1

    .line 22
    invoke-direct {v9, p1}, Landroidx/media3/exoplayer/video/k$d;-><init>(Landroid/content/Context;)V

    .line 25
    invoke-virtual {p0}, Landroidx/media3/exoplayer/m;->t()Landroidx/media3/exoplayer/mediacodec/u$b;

    .line 28
    move-result-object v10

    .line 29
    invoke-virtual {v9, v10}, Landroidx/media3/exoplayer/video/k$d;->u(Landroidx/media3/exoplayer/mediacodec/u$b;)Landroidx/media3/exoplayer/video/k$d;

    .line 32
    move-object/from16 v10, p3

    .line 34
    invoke-virtual {v9, v10}, Landroidx/media3/exoplayer/video/k$d;->A(Landroidx/media3/exoplayer/mediacodec/h0;)Landroidx/media3/exoplayer/video/k$d;

    .line 37
    move-wide/from16 v10, p7

    .line 39
    invoke-virtual {v9, v10, v11}, Landroidx/media3/exoplayer/video/k$d;->s(J)Landroidx/media3/exoplayer/video/k$d;

    .line 42
    move/from16 v12, p4

    .line 44
    invoke-virtual {v9, v12}, Landroidx/media3/exoplayer/video/k$d;->v(Z)Landroidx/media3/exoplayer/video/k$d;

    .line 47
    invoke-virtual {v9, v1}, Landroidx/media3/exoplayer/video/k$d;->x(Landroid/os/Handler;)Landroidx/media3/exoplayer/video/k$d;

    .line 50
    invoke-virtual {v9, v2}, Landroidx/media3/exoplayer/video/k$d;->y(Landroidx/media3/exoplayer/video/r0;)Landroidx/media3/exoplayer/video/k$d;

    .line 53
    const/16 v12, 0x32

    .line 55
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 58
    move-result-object v13

    .line 59
    invoke-virtual {v9, v12}, Landroidx/media3/exoplayer/video/k$d;->z(I)Landroidx/media3/exoplayer/video/k$d;

    .line 62
    iget-boolean v12, p0, Landroidx/media3/exoplayer/m;->j:Z

    .line 64
    invoke-virtual {v9, v12}, Landroidx/media3/exoplayer/video/k$d;->r(Z)Landroidx/media3/exoplayer/video/k$d;

    .line 67
    iget-wide v10, p0, Landroidx/media3/exoplayer/m;->k:J

    .line 69
    invoke-virtual {v9, v10, v11}, Landroidx/media3/exoplayer/video/k$d;->q(J)Landroidx/media3/exoplayer/video/k$d;

    .line 72
    iget-boolean v10, p0, Landroidx/media3/exoplayer/m;->m:Z

    .line 74
    invoke-virtual {v9, v10}, Landroidx/media3/exoplayer/video/k$d;->w(Z)Landroidx/media3/exoplayer/video/k$d;

    .line 77
    sget v10, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 79
    const/16 v11, 0x22

    .line 81
    if-lt v10, v11, :cond_0

    .line 83
    iget-boolean v10, p0, Landroidx/media3/exoplayer/m;->l:Z

    .line 85
    invoke-virtual {v9, v10}, Landroidx/media3/exoplayer/video/k$d;->p(Z)Landroidx/media3/exoplayer/video/k$d;

    .line 88
    :cond_0
    invoke-virtual {v9}, Landroidx/media3/exoplayer/video/k$d;->o()Landroidx/media3/exoplayer/video/k;

    .line 91
    move-result-object v9

    .line 92
    invoke-virtual {v3, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 95
    if-nez v0, :cond_1

    .line 97
    goto/16 :goto_6

    .line 99
    :cond_1
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 102
    move-result v9

    .line 103
    const/4 v10, 0x2

    .line 104
    if-ne v0, v10, :cond_2

    .line 106
    add-int/lit8 v9, v9, -0x1

    .line 108
    :cond_2
    :try_start_0
    const-string v0, "androidx.media3.decoder.vp9.LibvpxVideoRenderer"

    .line 110
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 113
    move-result-object v0

    .line 114
    filled-new-array {v8, v7, v6, v5}, [Ljava/lang/Class;

    .line 117
    move-result-object v10

    .line 118
    invoke-virtual {v0, v10}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 121
    move-result-object v0

    .line 122
    invoke-static/range {p7 .. p8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 125
    move-result-object v10

    .line 126
    filled-new-array {v10, v1, v2, v13}, [Ljava/lang/Object;

    .line 129
    move-result-object v10

    .line 130
    invoke-virtual {v0, v10}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 133
    move-result-object v0

    .line 134
    check-cast v0, Landroidx/media3/exoplayer/h5;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 136
    add-int/lit8 v10, v9, 0x1

    .line 138
    :try_start_1
    invoke-virtual {v3, v9, v0}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 141
    const-string v0, "Loaded LibvpxVideoRenderer."

    .line 143
    invoke-static {v4, v0}, Landroidx/media3/common/util/c0;->h(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/ClassNotFoundException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 146
    goto :goto_2

    .line 147
    :catch_0
    move-exception v0

    .line 148
    goto :goto_0

    .line 149
    :catch_1
    move v9, v10

    .line 150
    goto :goto_1

    .line 151
    :goto_0
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 153
    const-string v2, "Error instantiating VP9 extension"

    .line 155
    invoke-direct {v1, v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 158
    throw v1

    .line 159
    :catch_2
    :goto_1
    move v10, v9

    .line 160
    :goto_2
    :try_start_2
    const-string v0, "androidx.media3.decoder.av1.Libdav1dVideoRenderer"

    .line 162
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 165
    move-result-object v0

    .line 166
    filled-new-array {v8, v7, v6, v5}, [Ljava/lang/Class;

    .line 169
    move-result-object v9

    .line 170
    invoke-virtual {v0, v9}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 173
    move-result-object v0

    .line 174
    invoke-static/range {p7 .. p8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 177
    move-result-object v9

    .line 178
    filled-new-array {v9, v1, v2, v13}, [Ljava/lang/Object;

    .line 181
    move-result-object v9

    .line 182
    invoke-virtual {v0, v9}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 185
    move-result-object v0

    .line 186
    check-cast v0, Landroidx/media3/exoplayer/h5;
    :try_end_2
    .catch Ljava/lang/ClassNotFoundException; {:try_start_2 .. :try_end_2} :catch_5
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_3

    .line 188
    add-int/lit8 v9, v10, 0x1

    .line 190
    :try_start_3
    invoke-virtual {v3, v10, v0}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 193
    const-string v0, "Loaded Libdav1dVideoRenderer."

    .line 195
    invoke-static {v4, v0}, Landroidx/media3/common/util/c0;->h(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_3
    .catch Ljava/lang/ClassNotFoundException; {:try_start_3 .. :try_end_3} :catch_4
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    .line 198
    goto :goto_5

    .line 199
    :catch_3
    move-exception v0

    .line 200
    goto :goto_3

    .line 201
    :catch_4
    move v10, v9

    .line 202
    goto :goto_4

    .line 203
    :goto_3
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 205
    const-string v2, "Error instantiating AV1 extension"

    .line 207
    invoke-direct {v1, v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 210
    throw v1

    .line 211
    :catch_5
    :goto_4
    move v9, v10

    .line 212
    :goto_5
    :try_start_4
    const-string v0, "androidx.media3.decoder.ffmpeg.ExperimentalFfmpegVideoRenderer"

    .line 214
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 217
    move-result-object v0

    .line 218
    filled-new-array {v8, v7, v6, v5}, [Ljava/lang/Class;

    .line 221
    move-result-object v5

    .line 222
    invoke-virtual {v0, v5}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 225
    move-result-object v0

    .line 226
    invoke-static/range {p7 .. p8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 229
    move-result-object v5

    .line 230
    filled-new-array {v5, v1, v2, v13}, [Ljava/lang/Object;

    .line 233
    move-result-object v1

    .line 234
    invoke-virtual {v0, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 237
    move-result-object v0

    .line 238
    check-cast v0, Landroidx/media3/exoplayer/h5;

    .line 240
    invoke-virtual {v3, v9, v0}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 243
    const-string v0, "Loaded FfmpegVideoRenderer."

    .line 245
    invoke-static {v4, v0}, Landroidx/media3/common/util/c0;->h(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_4
    .catch Ljava/lang/ClassNotFoundException; {:try_start_4 .. :try_end_4} :catch_7
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_6

    .line 248
    goto :goto_6

    .line 249
    :catch_6
    move-exception v0

    .line 250
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 252
    const-string v2, "Error instantiating FFmpeg extension"

    .line 254
    invoke-direct {v1, v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 257
    throw v1

    .line 258
    :catch_7
    :goto_6
    return-void
.end method

.method public m(Z)Landroidx/media3/exoplayer/m;
    .locals 0
    .annotation build Landroidx/annotation/x0;
        value = 0x22
    .end annotation

    .annotation build Landroidx/media3/common/util/u;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/m;->l:Z

    .line 3
    return-object p0
.end method

.method public final n(Z)Landroidx/media3/exoplayer/m;
    .locals 0
    .annotation build Landroidx/media3/common/util/u;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/m;->i:Z

    .line 3
    return-object p0
.end method

.method public final o(J)Landroidx/media3/exoplayer/m;
    .locals 0
    .annotation build Landroidx/media3/common/util/u;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/exoplayer/m;->k:J

    .line 3
    return-object p0
.end method

.method public final p(Z)Landroidx/media3/exoplayer/m;
    .locals 1
    .annotation build Landroidx/media3/common/util/u;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/m;->b:Landroidx/media3/exoplayer/mediacodec/m;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/mediacodec/m;->c(Z)Landroidx/media3/exoplayer/mediacodec/m;

    .line 6
    return-object p0
.end method

.method public final q(Z)Landroidx/media3/exoplayer/m;
    .locals 0
    .annotation build Landroidx/media3/common/util/u;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/m;->j:Z

    .line 3
    return-object p0
.end method

.method public final r()Landroidx/media3/exoplayer/m;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/m;->b:Landroidx/media3/exoplayer/mediacodec/m;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/mediacodec/m;->d()Landroidx/media3/exoplayer/mediacodec/m;

    .line 6
    return-object p0
.end method

.method public final s()Landroidx/media3/exoplayer/m;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/m;->b:Landroidx/media3/exoplayer/mediacodec/m;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/mediacodec/m;->e()Landroidx/media3/exoplayer/mediacodec/m;

    .line 6
    return-object p0
.end method

.method protected t()Landroidx/media3/exoplayer/mediacodec/u$b;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/m;->b:Landroidx/media3/exoplayer/mediacodec/m;

    .line 3
    return-object v0
.end method

.method protected u(Landroid/content/Context;)Landroidx/media3/exoplayer/image/c$a;
    .locals 1
    .annotation build Ly5/g;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/image/a$b;

    .line 3
    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/image/a$b;-><init>(Landroid/content/Context;)V

    .line 6
    return-object v0
.end method

.method public final v(J)Landroidx/media3/exoplayer/m;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/exoplayer/m;->d:J

    .line 3
    return-object p0
.end method

.method public final w(Z)Landroidx/media3/exoplayer/m;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/m;->g:Z

    .line 3
    return-object p0
.end method

.method public final x(Z)Landroidx/media3/exoplayer/m;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/m;->h:Z

    .line 3
    return-object p0
.end method

.method public final y(Z)Landroidx/media3/exoplayer/m;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/m;->h:Z

    .line 3
    return-object p0
.end method

.method public final z(Z)Landroidx/media3/exoplayer/m;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/m;->e:Z

    .line 3
    return-object p0
.end method
