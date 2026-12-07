.class final Landroidx/media3/extractor/ogg/h;
.super Landroidx/media3/extractor/ogg/i;
.source "OpusReader.java"


# static fields
.field private static final s:[B

.field private static final t:[B


# instance fields
.field private r:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    new-array v1, v0, [B

    .line 5
    fill-array-data v1, :array_0

    .line 8
    sput-object v1, Landroidx/media3/extractor/ogg/h;->s:[B

    .line 10
    new-array v0, v0, [B

    .line 12
    fill-array-data v0, :array_1

    .line 15
    sput-object v0, Landroidx/media3/extractor/ogg/h;->t:[B

    .line 17
    return-void

    .line 5
    nop

    :array_0
    .array-data 1
        0x4ft
        0x70t
        0x75t
        0x73t
        0x48t
        0x65t
        0x61t
        0x64t
    .end array-data

    .line 12
    :array_1
    .array-data 1
        0x4ft
        0x70t
        0x75t
        0x73t
        0x54t
        0x61t
        0x67t
        0x73t
    .end array-data
.end method

.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/extractor/ogg/i;-><init>()V

    .line 4
    return-void
.end method

.method private static n(Landroidx/media3/common/util/s0;[B)Z
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->a()I

    .line 4
    move-result v0

    .line 5
    array-length v1, p1

    .line 6
    const/4 v2, 0x0

    .line 7
    if-ge v0, v1, :cond_0

    .line 9
    return v2

    .line 10
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    .line 13
    move-result v0

    .line 14
    array-length v1, p1

    .line 15
    new-array v1, v1, [B

    .line 17
    array-length v3, p1

    .line 18
    invoke-virtual {p0, v1, v2, v3}, Landroidx/media3/common/util/s0;->w([BII)V

    .line 21
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 24
    invoke-static {v1, p1}, Ljava/util/Arrays;->equals([B[B)Z

    .line 27
    move-result p0

    .line 28
    return p0
.end method

.method public static o(Landroidx/media3/common/util/s0;)Z
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/extractor/ogg/h;->s:[B

    .line 3
    invoke-static {p0, v0}, Landroidx/media3/extractor/ogg/h;->n(Landroidx/media3/common/util/s0;[B)Z

    .line 6
    move-result p0

    .line 7
    return p0
.end method


# virtual methods
.method protected f(Landroidx/media3/common/util/s0;)J
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->f()[B

    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Landroidx/media3/container/j;->e([B)J

    .line 8
    move-result-wide v0

    .line 9
    invoke-virtual {p0, v0, v1}, Landroidx/media3/extractor/ogg/i;->c(J)J

    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method

.method protected h(Landroidx/media3/common/util/s0;JLandroidx/media3/extractor/ogg/i$b;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .annotation runtime Lxc/e;
        expression = {
            "#3.format"
        }
        result = false
    .end annotation

    .prologue
    .line 1
    sget-object p2, Landroidx/media3/extractor/ogg/h;->s:[B

    .line 3
    invoke-static {p1, p2}, Landroidx/media3/extractor/ogg/h;->n(Landroidx/media3/common/util/s0;[B)Z

    .line 6
    move-result p2

    .line 7
    const/4 p3, 0x1

    .line 8
    if-eqz p2, :cond_1

    .line 10
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->f()[B

    .line 13
    move-result-object p2

    .line 14
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->j()I

    .line 17
    move-result p1

    .line 18
    invoke-static {p2, p1}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 21
    move-result-object p1

    .line 22
    invoke-static {p1}, Landroidx/media3/container/j;->c([B)I

    .line 25
    move-result p2

    .line 26
    invoke-static {p1}, Landroidx/media3/container/j;->a([B)Ljava/util/List;

    .line 29
    move-result-object p1

    .line 30
    iget-object v0, p4, Landroidx/media3/extractor/ogg/i$b;->a:Landroidx/media3/common/m0;

    .line 32
    if-eqz v0, :cond_0

    .line 34
    return p3

    .line 35
    :cond_0
    new-instance v0, Landroidx/media3/common/m0$b;

    .line 37
    invoke-direct {v0}, Landroidx/media3/common/m0$b;-><init>()V

    .line 40
    const-string v1, "audio/ogg"

    .line 42
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->X(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 45
    const-string v1, "audio/opus"

    .line 47
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 50
    invoke-virtual {v0, p2}, Landroidx/media3/common/m0$b;->U(I)Landroidx/media3/common/m0$b;

    .line 53
    const p2, 0xbb80

    .line 56
    invoke-virtual {v0, p2}, Landroidx/media3/common/m0$b;->B0(I)Landroidx/media3/common/m0$b;

    .line 59
    invoke-virtual {v0, p1}, Landroidx/media3/common/m0$b;->l0(Ljava/util/List;)Landroidx/media3/common/m0$b;

    .line 62
    invoke-virtual {v0}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 65
    move-result-object p1

    .line 66
    iput-object p1, p4, Landroidx/media3/extractor/ogg/i$b;->a:Landroidx/media3/common/m0;

    .line 68
    return p3

    .line 69
    :cond_1
    sget-object p2, Landroidx/media3/extractor/ogg/h;->t:[B

    .line 71
    invoke-static {p1, p2}, Landroidx/media3/extractor/ogg/h;->n(Landroidx/media3/common/util/s0;[B)Z

    .line 74
    move-result v0

    .line 75
    const/4 v1, 0x0

    .line 76
    if-eqz v0, :cond_4

    .line 78
    iget-object v0, p4, Landroidx/media3/extractor/ogg/i$b;->a:Landroidx/media3/common/m0;

    .line 80
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    iget-boolean v0, p0, Landroidx/media3/extractor/ogg/h;->r:Z

    .line 85
    if-eqz v0, :cond_2

    .line 87
    return p3

    .line 88
    :cond_2
    iput-boolean p3, p0, Landroidx/media3/extractor/ogg/h;->r:Z

    .line 90
    array-length p2, p2

    .line 91
    invoke-virtual {p1, p2}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 94
    invoke-static {p1, v1, v1}, Landroidx/media3/extractor/d1;->k(Landroidx/media3/common/util/s0;ZZ)Landroidx/media3/extractor/d1$a;

    .line 97
    move-result-object p1

    .line 98
    iget-object p1, p1, Landroidx/media3/extractor/d1$a;->b:[Ljava/lang/String;

    .line 100
    invoke-static {p1}, Lcom/google/common/collect/k6;->E([Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 103
    move-result-object p1

    .line 104
    invoke-static {p1}, Landroidx/media3/extractor/d1;->d(Ljava/util/List;)Landroidx/media3/common/g1;

    .line 107
    move-result-object p1

    .line 108
    if-nez p1, :cond_3

    .line 110
    return p3

    .line 111
    :cond_3
    iget-object p2, p4, Landroidx/media3/extractor/ogg/i$b;->a:Landroidx/media3/common/m0;

    .line 113
    invoke-virtual {p2}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 116
    move-result-object p2

    .line 117
    iget-object v0, p4, Landroidx/media3/extractor/ogg/i$b;->a:Landroidx/media3/common/m0;

    .line 119
    iget-object v0, v0, Landroidx/media3/common/m0;->l:Landroidx/media3/common/g1;

    .line 121
    invoke-virtual {p1, v0}, Landroidx/media3/common/g1;->b(Landroidx/media3/common/g1;)Landroidx/media3/common/g1;

    .line 124
    move-result-object p1

    .line 125
    invoke-virtual {p2, p1}, Landroidx/media3/common/m0$b;->s0(Landroidx/media3/common/g1;)Landroidx/media3/common/m0$b;

    .line 128
    invoke-virtual {p2}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 131
    move-result-object p1

    .line 132
    iput-object p1, p4, Landroidx/media3/extractor/ogg/i$b;->a:Landroidx/media3/common/m0;

    .line 134
    return p3

    .line 135
    :cond_4
    iget-object p1, p4, Landroidx/media3/extractor/ogg/i$b;->a:Landroidx/media3/common/m0;

    .line 137
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    return v1
.end method

.method protected l(Z)V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/extractor/ogg/i;->l(Z)V

    .line 4
    if-eqz p1, :cond_0

    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Landroidx/media3/extractor/ogg/h;->r:Z

    .line 9
    :cond_0
    return-void
.end method
