.class public final Landroidx/media3/exoplayer/source/chunk/i$a;
.super Ljava/lang/Object;
.source "ChunkSampleStream.java"

# interfaces
.implements Landroidx/media3/exoplayer/source/q1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/chunk/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final a:Landroidx/media3/exoplayer/source/chunk/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/media3/exoplayer/source/chunk/i<",
            "TT;>;"
        }
    .end annotation
.end field

.field private final b:Landroidx/media3/exoplayer/source/p1;

.field private final c:I

.field private d:Z

.field final synthetic e:Landroidx/media3/exoplayer/source/chunk/i;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/source/chunk/i;Landroidx/media3/exoplayer/source/chunk/i;Landroidx/media3/exoplayer/source/p1;I)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x0,
            0x0,
            0x0
        }
        names = {
            null,
            null,
            null,
            null
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/source/chunk/i<",
            "TT;>;",
            "Landroidx/media3/exoplayer/source/p1;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/chunk/i$a;->e:Landroidx/media3/exoplayer/source/chunk/i;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/source/chunk/i$a;->a:Landroidx/media3/exoplayer/source/chunk/i;

    .line 8
    iput-object p3, p0, Landroidx/media3/exoplayer/source/chunk/i$a;->b:Landroidx/media3/exoplayer/source/p1;

    .line 10
    iput p4, p0, Landroidx/media3/exoplayer/source/chunk/i$a;->c:I

    .line 12
    return-void
.end method

.method private a()V
    .locals 8

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/chunk/i$a;->d:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i$a;->e:Landroidx/media3/exoplayer/source/chunk/i;

    .line 7
    invoke-static {v0}, Landroidx/media3/exoplayer/source/chunk/i;->C(Landroidx/media3/exoplayer/source/chunk/i;)Landroidx/media3/exoplayer/source/a1$a;

    .line 10
    move-result-object v1

    .line 11
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i$a;->e:Landroidx/media3/exoplayer/source/chunk/i;

    .line 13
    invoke-static {v0}, Landroidx/media3/exoplayer/source/chunk/i;->z(Landroidx/media3/exoplayer/source/chunk/i;)[I

    .line 16
    move-result-object v0

    .line 17
    iget v2, p0, Landroidx/media3/exoplayer/source/chunk/i$a;->c:I

    .line 19
    aget v2, v0, v2

    .line 21
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i$a;->e:Landroidx/media3/exoplayer/source/chunk/i;

    .line 23
    invoke-static {v0}, Landroidx/media3/exoplayer/source/chunk/i;->A(Landroidx/media3/exoplayer/source/chunk/i;)[Landroidx/media3/common/m0;

    .line 26
    move-result-object v0

    .line 27
    iget v3, p0, Landroidx/media3/exoplayer/source/chunk/i$a;->c:I

    .line 29
    aget-object v3, v0, v3

    .line 31
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i$a;->e:Landroidx/media3/exoplayer/source/chunk/i;

    .line 33
    invoke-static {v0}, Landroidx/media3/exoplayer/source/chunk/i;->B(Landroidx/media3/exoplayer/source/chunk/i;)J

    .line 36
    move-result-wide v6

    .line 37
    const/4 v4, 0x0

    .line 38
    const/4 v5, 0x0

    .line 39
    invoke-virtual/range {v1 .. v7}, Landroidx/media3/exoplayer/source/a1$a;->j(ILandroidx/media3/common/m0;ILjava/lang/Object;J)V

    .line 42
    const/4 v0, 0x1

    .line 43
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/chunk/i$a;->d:Z

    .line 45
    :cond_0
    return-void
.end method


# virtual methods
.method public b()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public c()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i$a;->e:Landroidx/media3/exoplayer/source/chunk/i;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/source/chunk/i;->y(Landroidx/media3/exoplayer/source/chunk/i;)[Z

    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Landroidx/media3/exoplayer/source/chunk/i$a;->c:I

    .line 9
    aget-boolean v0, v0, v1

    .line 11
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 14
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i$a;->e:Landroidx/media3/exoplayer/source/chunk/i;

    .line 16
    invoke-static {v0}, Landroidx/media3/exoplayer/source/chunk/i;->y(Landroidx/media3/exoplayer/source/chunk/i;)[Z

    .line 19
    move-result-object v0

    .line 20
    iget v1, p0, Landroidx/media3/exoplayer/source/chunk/i$a;->c:I

    .line 22
    const/4 v2, 0x0

    .line 23
    aput-boolean v2, v0, v1

    .line 25
    return-void
.end method

.method public isReady()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i$a;->e:Landroidx/media3/exoplayer/source/chunk/i;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/chunk/i;->M()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i$a;->b:Landroidx/media3/exoplayer/source/p1;

    .line 11
    iget-object v1, p0, Landroidx/media3/exoplayer/source/chunk/i$a;->e:Landroidx/media3/exoplayer/source/chunk/i;

    .line 13
    iget-boolean v1, v1, Landroidx/media3/exoplayer/source/chunk/i;->z:Z

    .line 15
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/source/p1;->Q(Z)Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    const/4 v0, 0x1

    .line 22
    return v0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    return v0
.end method

.method public o(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;I)I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i$a;->e:Landroidx/media3/exoplayer/source/chunk/i;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/chunk/i;->M()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i$a;->e:Landroidx/media3/exoplayer/source/chunk/i;

    .line 12
    invoke-static {v0}, Landroidx/media3/exoplayer/source/chunk/i;->t(Landroidx/media3/exoplayer/source/chunk/i;)Landroidx/media3/exoplayer/source/chunk/a;

    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_1

    .line 18
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i$a;->e:Landroidx/media3/exoplayer/source/chunk/i;

    .line 20
    invoke-static {v0}, Landroidx/media3/exoplayer/source/chunk/i;->t(Landroidx/media3/exoplayer/source/chunk/i;)Landroidx/media3/exoplayer/source/chunk/a;

    .line 23
    move-result-object v0

    .line 24
    iget v1, p0, Landroidx/media3/exoplayer/source/chunk/i$a;->c:I

    .line 26
    add-int/lit8 v1, v1, 0x1

    .line 28
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/source/chunk/a;->i(I)I

    .line 31
    move-result v0

    .line 32
    iget-object v1, p0, Landroidx/media3/exoplayer/source/chunk/i$a;->b:Landroidx/media3/exoplayer/source/p1;

    .line 34
    invoke-virtual {v1}, Landroidx/media3/exoplayer/source/p1;->H()I

    .line 37
    move-result v1

    .line 38
    if-gt v0, v1, :cond_1

    .line 40
    :goto_0
    const/4 p1, -0x3

    .line 41
    return p1

    .line 42
    :cond_1
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/chunk/i$a;->a()V

    .line 45
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i$a;->b:Landroidx/media3/exoplayer/source/p1;

    .line 47
    iget-object v1, p0, Landroidx/media3/exoplayer/source/chunk/i$a;->e:Landroidx/media3/exoplayer/source/chunk/i;

    .line 49
    iget-boolean v1, v1, Landroidx/media3/exoplayer/source/chunk/i;->z:Z

    .line 51
    invoke-virtual {v0, p1, p2, p3, v1}, Landroidx/media3/exoplayer/source/p1;->X(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;IZ)I

    .line 54
    move-result p1

    .line 55
    return p1
.end method

.method public r(J)I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i$a;->e:Landroidx/media3/exoplayer/source/chunk/i;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/chunk/i;->M()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i$a;->b:Landroidx/media3/exoplayer/source/p1;

    .line 13
    iget-object v1, p0, Landroidx/media3/exoplayer/source/chunk/i$a;->e:Landroidx/media3/exoplayer/source/chunk/i;

    .line 15
    iget-boolean v1, v1, Landroidx/media3/exoplayer/source/chunk/i;->z:Z

    .line 17
    invoke-virtual {v0, p1, p2, v1}, Landroidx/media3/exoplayer/source/p1;->J(JZ)I

    .line 20
    move-result p1

    .line 21
    iget-object p2, p0, Landroidx/media3/exoplayer/source/chunk/i$a;->e:Landroidx/media3/exoplayer/source/chunk/i;

    .line 23
    invoke-static {p2}, Landroidx/media3/exoplayer/source/chunk/i;->t(Landroidx/media3/exoplayer/source/chunk/i;)Landroidx/media3/exoplayer/source/chunk/a;

    .line 26
    move-result-object p2

    .line 27
    if-eqz p2, :cond_1

    .line 29
    iget-object p2, p0, Landroidx/media3/exoplayer/source/chunk/i$a;->e:Landroidx/media3/exoplayer/source/chunk/i;

    .line 31
    invoke-static {p2}, Landroidx/media3/exoplayer/source/chunk/i;->t(Landroidx/media3/exoplayer/source/chunk/i;)Landroidx/media3/exoplayer/source/chunk/a;

    .line 34
    move-result-object p2

    .line 35
    iget v0, p0, Landroidx/media3/exoplayer/source/chunk/i$a;->c:I

    .line 37
    add-int/lit8 v0, v0, 0x1

    .line 39
    invoke-virtual {p2, v0}, Landroidx/media3/exoplayer/source/chunk/a;->i(I)I

    .line 42
    move-result p2

    .line 43
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i$a;->b:Landroidx/media3/exoplayer/source/p1;

    .line 45
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/p1;->H()I

    .line 48
    move-result v0

    .line 49
    sub-int/2addr p2, v0

    .line 50
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 53
    move-result p1

    .line 54
    :cond_1
    iget-object p2, p0, Landroidx/media3/exoplayer/source/chunk/i$a;->b:Landroidx/media3/exoplayer/source/p1;

    .line 56
    invoke-virtual {p2, p1}, Landroidx/media3/exoplayer/source/p1;->k0(I)V

    .line 59
    if-lez p1, :cond_2

    .line 61
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/chunk/i$a;->a()V

    .line 64
    :cond_2
    return p1
.end method
