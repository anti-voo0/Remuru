.class public final Landroidx/media3/common/audio/c0;
.super Ljava/lang/Object;
.source "SonicAudioProcessor.java"

# interfaces
.implements Landroidx/media3/common/audio/AudioProcessor;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# static fields
.field public static final q:I = -0x1

.field private static final r:F = 1.0E-4f

.field private static final s:I = 0x400


# instance fields
.field private final b:Z

.field private c:I

.field private d:F

.field private e:F

.field private f:Landroidx/media3/common/audio/AudioProcessor$a;

.field private g:Landroidx/media3/common/audio/AudioProcessor$a;

.field private h:Landroidx/media3/common/audio/AudioProcessor$a;

.field private i:Landroidx/media3/common/audio/AudioProcessor$a;

.field private j:Z

.field private k:Landroidx/media3/common/audio/b0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private l:Ljava/nio/ByteBuffer;

.field private m:Ljava/nio/ByteBuffer;

.field private n:J

.field private o:J

.field private p:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Landroidx/media3/common/audio/c0;-><init>(Z)V

    return-void
.end method

.method constructor <init>(Z)V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/high16 v0, 0x3f800000    # 1.0f

    .line 3
    iput v0, p0, Landroidx/media3/common/audio/c0;->d:F

    .line 4
    iput v0, p0, Landroidx/media3/common/audio/c0;->e:F

    .line 5
    sget-object v0, Landroidx/media3/common/audio/AudioProcessor$a;->e:Landroidx/media3/common/audio/AudioProcessor$a;

    iput-object v0, p0, Landroidx/media3/common/audio/c0;->f:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 6
    iput-object v0, p0, Landroidx/media3/common/audio/c0;->g:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 7
    iput-object v0, p0, Landroidx/media3/common/audio/c0;->h:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 8
    iput-object v0, p0, Landroidx/media3/common/audio/c0;->i:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 9
    sget-object v0, Landroidx/media3/common/audio/AudioProcessor;->a:Ljava/nio/ByteBuffer;

    iput-object v0, p0, Landroidx/media3/common/audio/c0;->l:Ljava/nio/ByteBuffer;

    .line 10
    iput-object v0, p0, Landroidx/media3/common/audio/c0;->m:Ljava/nio/ByteBuffer;

    const/4 v0, -0x1

    .line 11
    iput v0, p0, Landroidx/media3/common/audio/c0;->c:I

    .line 12
    iput-boolean p1, p0, Landroidx/media3/common/audio/c0;->b:Z

    return-void
.end method

.method private a()Z
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/audio/c0;->d:F

    .line 3
    const/high16 v1, 0x3f800000    # 1.0f

    .line 5
    sub-float/2addr v0, v1

    .line 6
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 9
    move-result v0

    .line 10
    const v2, 0x38d1b717    # 1.0E-4f

    .line 13
    cmpg-float v0, v0, v2

    .line 15
    if-gez v0, :cond_0

    .line 17
    iget v0, p0, Landroidx/media3/common/audio/c0;->e:F

    .line 19
    sub-float/2addr v0, v1

    .line 20
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 23
    move-result v0

    .line 24
    cmpg-float v0, v0, v2

    .line 26
    if-gez v0, :cond_0

    .line 28
    iget-object v0, p0, Landroidx/media3/common/audio/c0;->g:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 30
    iget v0, v0, Landroidx/media3/common/audio/AudioProcessor$a;->a:I

    .line 32
    iget-object v1, p0, Landroidx/media3/common/audio/c0;->f:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 34
    iget v1, v1, Landroidx/media3/common/audio/AudioProcessor$a;->a:I

    .line 36
    if-ne v0, v1, :cond_0

    .line 38
    const/4 v0, 0x1

    .line 39
    return v0

    .line 40
    :cond_0
    const/4 v0, 0x0

    .line 41
    return v0
.end method


# virtual methods
.method public b()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/common/audio/c0;->p:Z

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-object v0, p0, Landroidx/media3/common/audio/c0;->k:Landroidx/media3/common/audio/b0;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {v0}, Landroidx/media3/common/audio/b0;->t()I

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_1

    .line 15
    :cond_0
    const/4 v0, 0x1

    .line 16
    return v0

    .line 17
    :cond_1
    const/4 v0, 0x0

    .line 18
    return v0
.end method

.method public c(Ljava/nio/ByteBuffer;)V
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/media3/common/audio/c0;->k:Landroidx/media3/common/audio/b0;

    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 16
    move-result v1

    .line 17
    iget-wide v2, p0, Landroidx/media3/common/audio/c0;->n:J

    .line 19
    int-to-long v4, v1

    .line 20
    add-long/2addr v2, v4

    .line 21
    iput-wide v2, p0, Landroidx/media3/common/audio/c0;->n:J

    .line 23
    invoke-virtual {v0, p1}, Landroidx/media3/common/audio/b0;->z(Ljava/nio/ByteBuffer;)V

    .line 26
    return-void
.end method

.method public d()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/audio/c0;->k:Landroidx/media3/common/audio/b0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/media3/common/audio/b0;->y()V

    .line 8
    :cond_0
    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p0, Landroidx/media3/common/audio/c0;->p:Z

    .line 11
    return-void
.end method

.method public e()Ljava/nio/ByteBuffer;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/audio/c0;->k:Landroidx/media3/common/audio/b0;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {v0}, Landroidx/media3/common/audio/b0;->t()I

    .line 8
    move-result v1

    .line 9
    if-lez v1, :cond_1

    .line 11
    iget-object v2, p0, Landroidx/media3/common/audio/c0;->l:Ljava/nio/ByteBuffer;

    .line 13
    invoke-virtual {v2}, Ljava/nio/Buffer;->capacity()I

    .line 16
    move-result v2

    .line 17
    if-ge v2, v1, :cond_0

    .line 19
    invoke-static {v1}, Ljava/nio/ByteBuffer;->allocateDirect(I)Ljava/nio/ByteBuffer;

    .line 22
    move-result-object v2

    .line 23
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 30
    move-result-object v2

    .line 31
    iput-object v2, p0, Landroidx/media3/common/audio/c0;->l:Ljava/nio/ByteBuffer;

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    iget-object v2, p0, Landroidx/media3/common/audio/c0;->l:Ljava/nio/ByteBuffer;

    .line 36
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    .line 39
    :goto_0
    iget-object v2, p0, Landroidx/media3/common/audio/c0;->l:Ljava/nio/ByteBuffer;

    .line 41
    invoke-virtual {v0, v2}, Landroidx/media3/common/audio/b0;->s(Ljava/nio/ByteBuffer;)V

    .line 44
    iget-object v0, p0, Landroidx/media3/common/audio/c0;->l:Ljava/nio/ByteBuffer;

    .line 46
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 49
    iget-wide v2, p0, Landroidx/media3/common/audio/c0;->o:J

    .line 51
    int-to-long v0, v1

    .line 52
    add-long/2addr v2, v0

    .line 53
    iput-wide v2, p0, Landroidx/media3/common/audio/c0;->o:J

    .line 55
    iget-object v0, p0, Landroidx/media3/common/audio/c0;->l:Ljava/nio/ByteBuffer;

    .line 57
    iput-object v0, p0, Landroidx/media3/common/audio/c0;->m:Ljava/nio/ByteBuffer;

    .line 59
    :cond_1
    iget-object v0, p0, Landroidx/media3/common/audio/c0;->m:Ljava/nio/ByteBuffer;

    .line 61
    sget-object v1, Landroidx/media3/common/audio/AudioProcessor;->a:Ljava/nio/ByteBuffer;

    .line 63
    iput-object v1, p0, Landroidx/media3/common/audio/c0;->m:Ljava/nio/ByteBuffer;

    .line 65
    return-object v0
.end method

.method public f(Landroidx/media3/common/audio/AudioProcessor$b;)V
    .locals 10

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/audio/c0;->isActive()Z

    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p1, :cond_2

    .line 8
    iget-object p1, p0, Landroidx/media3/common/audio/c0;->f:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 10
    iput-object p1, p0, Landroidx/media3/common/audio/c0;->h:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 12
    iget-object v1, p0, Landroidx/media3/common/audio/c0;->g:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 14
    iput-object v1, p0, Landroidx/media3/common/audio/c0;->i:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 16
    iget-boolean v2, p0, Landroidx/media3/common/audio/c0;->j:Z

    .line 18
    if-eqz v2, :cond_1

    .line 20
    new-instance v3, Landroidx/media3/common/audio/b0;

    .line 22
    iget v4, p1, Landroidx/media3/common/audio/AudioProcessor$a;->a:I

    .line 24
    iget v5, p1, Landroidx/media3/common/audio/AudioProcessor$a;->b:I

    .line 26
    iget v6, p0, Landroidx/media3/common/audio/c0;->d:F

    .line 28
    iget v7, p0, Landroidx/media3/common/audio/c0;->e:F

    .line 30
    iget v8, v1, Landroidx/media3/common/audio/AudioProcessor$a;->a:I

    .line 32
    iget p1, p1, Landroidx/media3/common/audio/AudioProcessor$a;->c:I

    .line 34
    const/4 v1, 0x4

    .line 35
    if-ne p1, v1, :cond_0

    .line 37
    const/4 p1, 0x1

    .line 38
    move v9, p1

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    move v9, v0

    .line 41
    :goto_0
    invoke-direct/range {v3 .. v9}, Landroidx/media3/common/audio/b0;-><init>(IIFFIZ)V

    .line 44
    iput-object v3, p0, Landroidx/media3/common/audio/c0;->k:Landroidx/media3/common/audio/b0;

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    iget-object p1, p0, Landroidx/media3/common/audio/c0;->k:Landroidx/media3/common/audio/b0;

    .line 49
    if-eqz p1, :cond_2

    .line 51
    invoke-virtual {p1}, Landroidx/media3/common/audio/b0;->o()V

    .line 54
    :cond_2
    :goto_1
    sget-object p1, Landroidx/media3/common/audio/AudioProcessor;->a:Ljava/nio/ByteBuffer;

    .line 56
    iput-object p1, p0, Landroidx/media3/common/audio/c0;->m:Ljava/nio/ByteBuffer;

    .line 58
    const-wide/16 v1, 0x0

    .line 60
    iput-wide v1, p0, Landroidx/media3/common/audio/c0;->n:J

    .line 62
    iput-wide v1, p0, Landroidx/media3/common/audio/c0;->o:J

    .line 64
    iput-boolean v0, p0, Landroidx/media3/common/audio/c0;->p:Z

    .line 66
    return-void
.end method

.method public g(Landroidx/media3/common/audio/AudioProcessor$a;)Landroidx/media3/common/audio/AudioProcessor$a;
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
    invoke-direct {v0, p1}, Landroidx/media3/common/audio/AudioProcessor$UnhandledAudioFormatException;-><init>(Landroidx/media3/common/audio/AudioProcessor$a;)V

    .line 15
    throw v0

    .line 16
    :cond_1
    :goto_0
    iget v0, p0, Landroidx/media3/common/audio/c0;->c:I

    .line 18
    const/4 v1, -0x1

    .line 19
    if-ne v0, v1, :cond_2

    .line 21
    iget v0, p1, Landroidx/media3/common/audio/AudioProcessor$a;->a:I

    .line 23
    :cond_2
    iput-object p1, p0, Landroidx/media3/common/audio/c0;->f:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 25
    new-instance v1, Landroidx/media3/common/audio/AudioProcessor$a;

    .line 27
    iget v2, p1, Landroidx/media3/common/audio/AudioProcessor$a;->b:I

    .line 29
    iget p1, p1, Landroidx/media3/common/audio/AudioProcessor$a;->c:I

    .line 31
    invoke-direct {v1, v0, v2, p1}, Landroidx/media3/common/audio/AudioProcessor$a;-><init>(III)V

    .line 34
    iput-object v1, p0, Landroidx/media3/common/audio/c0;->g:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 36
    const/4 p1, 0x1

    .line 37
    iput-boolean p1, p0, Landroidx/media3/common/audio/c0;->j:Z

    .line 39
    return-object v1
.end method

.method public h(J)J
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/media3/common/audio/c0;->j(J)J

    .line 4
    move-result-wide p1

    .line 5
    return-wide p1
.end method

.method public i(J)J
    .locals 11

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/common/audio/c0;->o:J

    .line 3
    const-wide/16 v2, 0x400

    .line 5
    cmp-long v0, v0, v2

    .line 7
    if-ltz v0, :cond_1

    .line 9
    iget-wide v0, p0, Landroidx/media3/common/audio/c0;->n:J

    .line 11
    iget-object v2, p0, Landroidx/media3/common/audio/c0;->k:Landroidx/media3/common/audio/b0;

    .line 13
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    invoke-virtual {v2}, Landroidx/media3/common/audio/b0;->u()I

    .line 19
    move-result v2

    .line 20
    int-to-long v2, v2

    .line 21
    sub-long v6, v0, v2

    .line 23
    iget-object v0, p0, Landroidx/media3/common/audio/c0;->i:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 25
    iget v0, v0, Landroidx/media3/common/audio/AudioProcessor$a;->a:I

    .line 27
    iget-object v1, p0, Landroidx/media3/common/audio/c0;->h:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 29
    iget v1, v1, Landroidx/media3/common/audio/AudioProcessor$a;->a:I

    .line 31
    if-ne v0, v1, :cond_0

    .line 33
    iget-wide v8, p0, Landroidx/media3/common/audio/c0;->o:J

    .line 35
    sget-object v10, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 37
    move-wide v4, p1

    .line 38
    invoke-static/range {v4 .. v10}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 41
    move-result-wide p1

    .line 42
    return-wide p1

    .line 43
    :cond_0
    move-wide v4, p1

    .line 44
    int-to-long p1, v0

    .line 45
    mul-long v2, v6, p1

    .line 47
    iget-wide p1, p0, Landroidx/media3/common/audio/c0;->o:J

    .line 49
    int-to-long v0, v1

    .line 50
    mul-long/2addr p1, v0

    .line 51
    sget-object v6, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 53
    move-wide v0, v4

    .line 54
    move-wide v4, p1

    .line 55
    invoke-static/range {v0 .. v6}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 58
    move-result-wide p1

    .line 59
    return-wide p1

    .line 60
    :cond_1
    move-wide v4, p1

    .line 61
    iget p1, p0, Landroidx/media3/common/audio/c0;->d:F

    .line 63
    float-to-double p1, p1

    .line 64
    long-to-double v0, v4

    .line 65
    mul-double/2addr p1, v0

    .line 66
    double-to-long p1, p1

    .line 67
    return-wide p1
.end method

.method public isActive()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/audio/c0;->g:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 3
    iget v0, v0, Landroidx/media3/common/audio/AudioProcessor$a;->a:I

    .line 5
    const/4 v1, -0x1

    .line 6
    if-eq v0, v1, :cond_1

    .line 8
    iget-boolean v0, p0, Landroidx/media3/common/audio/c0;->b:Z

    .line 10
    if-nez v0, :cond_0

    .line 12
    invoke-direct {p0}, Landroidx/media3/common/audio/c0;->a()Z

    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_1

    .line 18
    :cond_0
    const/4 v0, 0x1

    .line 19
    return v0

    .line 20
    :cond_1
    const/4 v0, 0x0

    .line 21
    return v0
.end method

.method public j(J)J
    .locals 11

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/common/audio/c0;->o:J

    .line 3
    const-wide/16 v2, 0x400

    .line 5
    cmp-long v0, v0, v2

    .line 7
    if-ltz v0, :cond_1

    .line 9
    iget-wide v0, p0, Landroidx/media3/common/audio/c0;->n:J

    .line 11
    iget-object v2, p0, Landroidx/media3/common/audio/c0;->k:Landroidx/media3/common/audio/b0;

    .line 13
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    invoke-virtual {v2}, Landroidx/media3/common/audio/b0;->u()I

    .line 19
    move-result v2

    .line 20
    int-to-long v2, v2

    .line 21
    sub-long v8, v0, v2

    .line 23
    iget-object v0, p0, Landroidx/media3/common/audio/c0;->i:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 25
    iget v0, v0, Landroidx/media3/common/audio/AudioProcessor$a;->a:I

    .line 27
    iget-object v1, p0, Landroidx/media3/common/audio/c0;->h:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 29
    iget v1, v1, Landroidx/media3/common/audio/AudioProcessor$a;->a:I

    .line 31
    if-ne v0, v1, :cond_0

    .line 33
    iget-wide v6, p0, Landroidx/media3/common/audio/c0;->o:J

    .line 35
    sget-object v10, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 37
    move-wide v4, p1

    .line 38
    invoke-static/range {v4 .. v10}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 41
    move-result-wide p1

    .line 42
    return-wide p1

    .line 43
    :cond_0
    move-wide v4, p1

    .line 44
    iget-wide p1, p0, Landroidx/media3/common/audio/c0;->o:J

    .line 46
    int-to-long v1, v1

    .line 47
    mul-long v2, p1, v1

    .line 49
    int-to-long p1, v0

    .line 50
    mul-long/2addr v8, p1

    .line 51
    sget-object v6, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 53
    move-wide v0, v4

    .line 54
    move-wide v4, v8

    .line 55
    invoke-static/range {v0 .. v6}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 58
    move-result-wide p1

    .line 59
    return-wide p1

    .line 60
    :cond_1
    move-wide v4, p1

    .line 61
    long-to-double p1, v4

    .line 62
    iget v0, p0, Landroidx/media3/common/audio/c0;->d:F

    .line 64
    float-to-double v0, v0

    .line 65
    div-double/2addr p1, v0

    .line 66
    double-to-long p1, p1

    .line 67
    return-wide p1
.end method

.method public k()J
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/common/audio/c0;->n:J

    .line 3
    iget-object v2, p0, Landroidx/media3/common/audio/c0;->k:Landroidx/media3/common/audio/b0;

    .line 5
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-virtual {v2}, Landroidx/media3/common/audio/b0;->u()I

    .line 11
    move-result v2

    .line 12
    int-to-long v2, v2

    .line 13
    sub-long/2addr v0, v2

    .line 14
    return-wide v0
.end method

.method public l(I)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    if-eq p1, v0, :cond_1

    .line 4
    if-lez p1, :cond_0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    goto :goto_1

    .line 9
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 10
    :goto_1
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 13
    iput p1, p0, Landroidx/media3/common/audio/c0;->c:I

    .line 15
    return-void
.end method

.method public m(F)V
    .locals 2
    .param p1    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            fromInclusive = false
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float v0, p1, v0

    .line 4
    const/4 v1, 0x1

    .line 5
    if-lez v0, :cond_0

    .line 7
    move v0, v1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 13
    iget v0, p0, Landroidx/media3/common/audio/c0;->e:F

    .line 15
    cmpl-float v0, v0, p1

    .line 17
    if-eqz v0, :cond_1

    .line 19
    iput p1, p0, Landroidx/media3/common/audio/c0;->e:F

    .line 21
    iput-boolean v1, p0, Landroidx/media3/common/audio/c0;->j:Z

    .line 23
    :cond_1
    return-void
.end method

.method public n(F)V
    .locals 2
    .param p1    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            fromInclusive = false
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float v0, p1, v0

    .line 4
    const/4 v1, 0x1

    .line 5
    if-lez v0, :cond_0

    .line 7
    move v0, v1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 13
    iget v0, p0, Landroidx/media3/common/audio/c0;->d:F

    .line 15
    cmpl-float v0, v0, p1

    .line 17
    if-eqz v0, :cond_1

    .line 19
    iput p1, p0, Landroidx/media3/common/audio/c0;->d:F

    .line 21
    iput-boolean v1, p0, Landroidx/media3/common/audio/c0;->j:Z

    .line 23
    :cond_1
    return-void
.end method

.method public reset()V
    .locals 3

    .prologue
    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 3
    iput v0, p0, Landroidx/media3/common/audio/c0;->d:F

    .line 5
    iput v0, p0, Landroidx/media3/common/audio/c0;->e:F

    .line 7
    sget-object v0, Landroidx/media3/common/audio/AudioProcessor$a;->e:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 9
    iput-object v0, p0, Landroidx/media3/common/audio/c0;->f:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 11
    iput-object v0, p0, Landroidx/media3/common/audio/c0;->g:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 13
    iput-object v0, p0, Landroidx/media3/common/audio/c0;->h:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 15
    iput-object v0, p0, Landroidx/media3/common/audio/c0;->i:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 17
    sget-object v0, Landroidx/media3/common/audio/AudioProcessor;->a:Ljava/nio/ByteBuffer;

    .line 19
    iput-object v0, p0, Landroidx/media3/common/audio/c0;->l:Ljava/nio/ByteBuffer;

    .line 21
    iput-object v0, p0, Landroidx/media3/common/audio/c0;->m:Ljava/nio/ByteBuffer;

    .line 23
    const/4 v0, -0x1

    .line 24
    iput v0, p0, Landroidx/media3/common/audio/c0;->c:I

    .line 26
    const/4 v0, 0x0

    .line 27
    iput-boolean v0, p0, Landroidx/media3/common/audio/c0;->j:Z

    .line 29
    const/4 v1, 0x0

    .line 30
    iput-object v1, p0, Landroidx/media3/common/audio/c0;->k:Landroidx/media3/common/audio/b0;

    .line 32
    const-wide/16 v1, 0x0

    .line 34
    iput-wide v1, p0, Landroidx/media3/common/audio/c0;->n:J

    .line 36
    iput-wide v1, p0, Landroidx/media3/common/audio/c0;->o:J

    .line 38
    iput-boolean v0, p0, Landroidx/media3/common/audio/c0;->p:Z

    .line 40
    return-void
.end method
