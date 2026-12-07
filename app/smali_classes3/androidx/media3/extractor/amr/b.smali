.class public final Landroidx/media3/extractor/amr/b;
.super Ljava/lang/Object;
.source "AmrExtractor.java"

# interfaces
.implements Landroidx/media3/extractor/s;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/extractor/amr/b$a;
    }
.end annotation


# static fields
.field private static final A:[I

.field private static final B:[B

.field private static final C:[B

.field private static final D:I = 0x14

.field private static final E:I = 0x3e80

.field private static final F:I = 0x1f40

.field private static final G:I = 0x4e20

.field public static final v:Landroidx/media3/extractor/x;

.field public static final w:I = 0x1

.field public static final x:I = 0x2

.field public static final y:I = 0x4

.field private static final z:[I


# instance fields
.field private final d:[B

.field private final e:I

.field private final f:Landroidx/media3/extractor/a1;

.field private g:Z

.field private h:J

.field private i:I

.field private j:I

.field private k:J

.field private l:I

.field private m:I

.field private n:J

.field private o:Landroidx/media3/extractor/u;

.field private p:Landroidx/media3/extractor/a1;

.field private q:Landroidx/media3/extractor/a1;

.field private r:Landroidx/media3/extractor/s0;

.field private s:Z

.field private t:J

.field private u:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x10

    .line 3
    new-instance v1, Landroidx/media3/extractor/amr/a;

    .line 5
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 8
    sput-object v1, Landroidx/media3/extractor/amr/b;->v:Landroidx/media3/extractor/x;

    .line 10
    new-array v1, v0, [I

    .line 12
    fill-array-data v1, :array_0

    .line 15
    sput-object v1, Landroidx/media3/extractor/amr/b;->z:[I

    .line 17
    new-array v0, v0, [I

    .line 19
    fill-array-data v0, :array_1

    .line 22
    sput-object v0, Landroidx/media3/extractor/amr/b;->A:[I

    .line 24
    const-string v0, "#!AMR\n"

    .line 26
    invoke-static {v0}, Landroidx/media3/common/util/r1;->Y0(Ljava/lang/String;)[B

    .line 29
    move-result-object v0

    .line 30
    sput-object v0, Landroidx/media3/extractor/amr/b;->B:[B

    .line 32
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 34
    const-string v1, "#!AMR-WB\n"

    .line 36
    invoke-virtual {v1, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 39
    move-result-object v0

    .line 40
    sput-object v0, Landroidx/media3/extractor/amr/b;->C:[B

    .line 42
    return-void

    .line 12
    :array_0
    .array-data 4
        0xd
        0xe
        0x10
        0x12
        0x14
        0x15
        0x1b
        0x20
        0x6
        0x7
        0x6
        0x6
        0x1
        0x1
        0x1
        0x1
    .end array-data

    .line 19
    :array_1
    .array-data 4
        0x12
        0x18
        0x21
        0x25
        0x29
        0x2f
        0x33
        0x3b
        0x3d
        0x6
        0x1
        0x1
        0x1
        0x1
        0x1
        0x1
    .end array-data
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Landroidx/media3/extractor/amr/b;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 v0, p1, 0x2

    if-eqz v0, :cond_0

    or-int/lit8 p1, p1, 0x1

    .line 3
    :cond_0
    iput p1, p0, Landroidx/media3/extractor/amr/b;->e:I

    const/4 p1, 0x1

    .line 4
    new-array p1, p1, [B

    iput-object p1, p0, Landroidx/media3/extractor/amr/b;->d:[B

    const/4 p1, -0x1

    .line 5
    iput p1, p0, Landroidx/media3/extractor/amr/b;->l:I

    .line 6
    new-instance p1, Landroidx/media3/extractor/o;

    invoke-direct {p1}, Landroidx/media3/extractor/o;-><init>()V

    iput-object p1, p0, Landroidx/media3/extractor/amr/b;->f:Landroidx/media3/extractor/a1;

    .line 7
    iput-object p1, p0, Landroidx/media3/extractor/amr/b;->q:Landroidx/media3/extractor/a1;

    return-void
.end method

.method public static g()[Landroidx/media3/extractor/s;
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    new-instance v1, Landroidx/media3/extractor/amr/b;

    .line 4
    invoke-direct {v1, v0}, Landroidx/media3/extractor/amr/b;-><init>(I)V

    .line 7
    const/4 v2, 0x1

    .line 8
    new-array v2, v2, [Landroidx/media3/extractor/s;

    .line 10
    aput-object v1, v2, v0

    .line 12
    return-object v2
.end method

.method static h()[B
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/extractor/amr/b;->B:[B

    .line 3
    array-length v1, v0

    .line 4
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 7
    move-result-object v0

    .line 8
    return-object v0
.end method

.method static i()[B
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/extractor/amr/b;->C:[B

    .line 3
    array-length v1, v0

    .line 4
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 7
    move-result-object v0

    .line 8
    return-object v0
.end method

.method private j()V
    .locals 1
    .annotation runtime Lxc/d;
        value = {
            "extractorOutput",
            "realTrackOutput"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/amr/b;->p:Landroidx/media3/extractor/a1;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iget-object v0, p0, Landroidx/media3/extractor/amr/b;->o:Landroidx/media3/extractor/u;

    .line 8
    invoke-static {v0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    return-void
.end method

.method static k(I)I
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/extractor/amr/b;->z:[I

    .line 3
    aget p0, v0, p0

    .line 5
    return p0
.end method

.method static l(I)I
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/extractor/amr/b;->A:[I

    .line 3
    aget p0, v0, p0

    .line 5
    return p0
.end method

.method private static m(IJ)I
    .locals 4

    .prologue
    .line 1
    int-to-long v0, p0

    .line 2
    const-wide/32 v2, 0x7a1200

    .line 5
    mul-long/2addr v0, v2

    .line 6
    div-long/2addr v0, p1

    .line 7
    long-to-int p0, v0

    .line 8
    return p0
.end method

.method private n(JZ)Landroidx/media3/extractor/s0;
    .locals 11

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/amr/b;->l:I

    .line 3
    const-wide/16 v1, 0x4e20

    .line 5
    invoke-static {v0, v1, v2}, Landroidx/media3/extractor/amr/b;->m(IJ)I

    .line 8
    move-result v8

    .line 9
    new-instance v3, Landroidx/media3/extractor/j;

    .line 11
    iget-wide v6, p0, Landroidx/media3/extractor/amr/b;->k:J

    .line 13
    iget v9, p0, Landroidx/media3/extractor/amr/b;->l:I

    .line 15
    move-wide v4, p1

    .line 16
    move v10, p3

    .line 17
    invoke-direct/range {v3 .. v10}, Landroidx/media3/extractor/j;-><init>(JJIIZ)V

    .line 20
    return-object v3
.end method

.method private o(I)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/extractor/amr/b;->r(I)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 9
    const-string v1, "Illegal AMR "

    .line 11
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    iget-boolean v1, p0, Landroidx/media3/extractor/amr/b;->g:Z

    .line 16
    if-eqz v1, :cond_0

    .line 18
    const-string v1, "WB"

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const-string v1, "NB"

    .line 23
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    const-string v1, " frame type "

    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 34
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    move-result-object p1

    .line 38
    const/4 v0, 0x0

    .line 39
    invoke-static {p1, v0}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 42
    move-result-object p1

    .line 43
    throw p1

    .line 44
    :cond_1
    iget-boolean v0, p0, Landroidx/media3/extractor/amr/b;->g:Z

    .line 46
    if-eqz v0, :cond_2

    .line 48
    sget-object v0, Landroidx/media3/extractor/amr/b;->A:[I

    .line 50
    aget p1, v0, p1

    .line 52
    return p1

    .line 53
    :cond_2
    sget-object v0, Landroidx/media3/extractor/amr/b;->z:[I

    .line 55
    aget p1, v0, p1

    .line 57
    return p1
.end method

.method private p(I)Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/extractor/amr/b;->g:Z

    .line 3
    if-nez v0, :cond_1

    .line 5
    const/16 v0, 0xc

    .line 7
    if-lt p1, v0, :cond_0

    .line 9
    const/16 v0, 0xe

    .line 11
    if-le p1, v0, :cond_1

    .line 13
    :cond_0
    const/4 p1, 0x1

    .line 14
    return p1

    .line 15
    :cond_1
    const/4 p1, 0x0

    .line 16
    return p1
.end method

.method private q(JJ)Z
    .locals 0

    .prologue
    .line 1
    sub-long/2addr p3, p1

    .line 2
    invoke-static {p3, p4}, Ljava/lang/Math;->abs(J)J

    .line 5
    move-result-wide p1

    .line 6
    const-wide/16 p3, 0x4e20

    .line 8
    cmp-long p1, p1, p3

    .line 10
    if-gez p1, :cond_0

    .line 12
    const/4 p1, 0x1

    .line 13
    return p1

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    return p1
.end method

.method private r(I)Z
    .locals 1

    .prologue
    .line 1
    if-ltz p1, :cond_1

    .line 3
    const/16 v0, 0xf

    .line 5
    if-gt p1, v0, :cond_1

    .line 7
    invoke-direct {p0, p1}, Landroidx/media3/extractor/amr/b;->s(I)Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    invoke-direct {p0, p1}, Landroidx/media3/extractor/amr/b;->p(I)Z

    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_1

    .line 19
    :cond_0
    const/4 p1, 0x1

    .line 20
    return p1

    .line 21
    :cond_1
    const/4 p1, 0x0

    .line 22
    return p1
.end method

.method private s(I)Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/extractor/amr/b;->g:Z

    .line 3
    if-eqz v0, :cond_1

    .line 5
    const/16 v0, 0xa

    .line 7
    if-lt p1, v0, :cond_0

    .line 9
    const/16 v0, 0xd

    .line 11
    if-le p1, v0, :cond_1

    .line 13
    :cond_0
    const/4 p1, 0x1

    .line 14
    return p1

    .line 15
    :cond_1
    const/4 p1, 0x0

    .line 16
    return p1
.end method

.method private t()V
    .locals 7
    .annotation runtime Lxc/m;
        value = {
            "realTrackOutput"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/extractor/amr/b;->u:Z

    .line 3
    if-nez v0, :cond_4

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Landroidx/media3/extractor/amr/b;->u:Z

    .line 8
    iget-boolean v1, p0, Landroidx/media3/extractor/amr/b;->g:Z

    .line 10
    const-string v2, "audio/amr-wb"

    .line 12
    if-eqz v1, :cond_0

    .line 14
    move-object v3, v2

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const-string v3, "audio/amr"

    .line 18
    :goto_0
    if-eqz v1, :cond_1

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    const-string v2, "audio/3gpp"

    .line 23
    :goto_1
    if-eqz v1, :cond_2

    .line 25
    const/16 v4, 0x3e80

    .line 27
    goto :goto_2

    .line 28
    :cond_2
    const/16 v4, 0x1f40

    .line 30
    :goto_2
    if-eqz v1, :cond_3

    .line 32
    sget-object v1, Landroidx/media3/extractor/amr/b;->A:[I

    .line 34
    const/16 v5, 0x8

    .line 36
    aget v1, v1, v5

    .line 38
    goto :goto_3

    .line 39
    :cond_3
    sget-object v1, Landroidx/media3/extractor/amr/b;->z:[I

    .line 41
    const/4 v5, 0x7

    .line 42
    aget v1, v1, v5

    .line 44
    :goto_3
    iget-object v5, p0, Landroidx/media3/extractor/amr/b;->p:Landroidx/media3/extractor/a1;

    .line 46
    new-instance v6, Landroidx/media3/common/m0$b;

    .line 48
    invoke-direct {v6}, Landroidx/media3/common/m0$b;-><init>()V

    .line 51
    invoke-virtual {v6, v3}, Landroidx/media3/common/m0$b;->X(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 54
    invoke-virtual {v6, v2}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 57
    invoke-virtual {v6, v1}, Landroidx/media3/common/m0$b;->p0(I)Landroidx/media3/common/m0$b;

    .line 60
    invoke-virtual {v6, v0}, Landroidx/media3/common/m0$b;->U(I)Landroidx/media3/common/m0$b;

    .line 63
    invoke-virtual {v6, v4}, Landroidx/media3/common/m0$b;->B0(I)Landroidx/media3/common/m0$b;

    .line 66
    invoke-virtual {v6}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 69
    move-result-object v0

    .line 70
    invoke-interface {v5, v0}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 73
    :cond_4
    return-void
.end method

.method private u(JI)V
    .locals 8
    .annotation runtime Lxc/m;
        value = {
            "extractorOutput",
            "realTrackOutput"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, Landroidx/media3/extractor/amr/b;->r:Landroidx/media3/extractor/s0;

    .line 5
    if-eqz v2, :cond_0

    .line 7
    goto :goto_2

    .line 8
    :cond_0
    iget v2, p0, Landroidx/media3/extractor/amr/b;->e:I

    .line 10
    and-int/lit8 v3, v2, 0x4

    .line 12
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 17
    if-eqz v3, :cond_1

    .line 19
    new-instance p1, Landroidx/media3/extractor/n0;

    .line 21
    iget-wide p2, p0, Landroidx/media3/extractor/amr/b;->k:J

    .line 23
    new-array v2, v1, [J

    .line 25
    aput-wide p2, v2, v0

    .line 27
    new-array p2, v1, [J

    .line 29
    const-wide/16 v6, 0x0

    .line 31
    aput-wide v6, p2, v0

    .line 33
    invoke-direct {p1, v2, p2, v4, v5}, Landroidx/media3/extractor/n0;-><init>([J[JJ)V

    .line 36
    iput-object p1, p0, Landroidx/media3/extractor/amr/b;->r:Landroidx/media3/extractor/s0;

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    and-int/lit8 v3, v2, 0x1

    .line 41
    if-eqz v3, :cond_5

    .line 43
    iget v3, p0, Landroidx/media3/extractor/amr/b;->l:I

    .line 45
    const/4 v6, -0x1

    .line 46
    if-eq v3, v6, :cond_2

    .line 48
    iget v7, p0, Landroidx/media3/extractor/amr/b;->i:I

    .line 50
    if-eq v3, v7, :cond_2

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    iget v3, p0, Landroidx/media3/extractor/amr/b;->m:I

    .line 55
    const/16 v4, 0x14

    .line 57
    if-ge v3, v4, :cond_3

    .line 59
    if-ne p3, v6, :cond_6

    .line 61
    :cond_3
    and-int/lit8 p3, v2, 0x2

    .line 63
    if-eqz p3, :cond_4

    .line 65
    move v0, v1

    .line 66
    :cond_4
    invoke-direct {p0, p1, p2, v0}, Landroidx/media3/extractor/amr/b;->n(JZ)Landroidx/media3/extractor/s0;

    .line 69
    move-result-object p1

    .line 70
    iput-object p1, p0, Landroidx/media3/extractor/amr/b;->r:Landroidx/media3/extractor/s0;

    .line 72
    iget-object p2, p0, Landroidx/media3/extractor/amr/b;->p:Landroidx/media3/extractor/a1;

    .line 74
    invoke-interface {p1}, Landroidx/media3/extractor/s0;->k()J

    .line 77
    move-result-wide v0

    .line 78
    invoke-interface {p2, v0, v1}, Landroidx/media3/extractor/a1;->c(J)V

    .line 81
    goto :goto_1

    .line 82
    :cond_5
    :goto_0
    new-instance p1, Landroidx/media3/extractor/s0$b;

    .line 84
    invoke-direct {p1, v4, v5}, Landroidx/media3/extractor/s0$b;-><init>(J)V

    .line 87
    iput-object p1, p0, Landroidx/media3/extractor/amr/b;->r:Landroidx/media3/extractor/s0;

    .line 89
    :cond_6
    :goto_1
    iget-object p1, p0, Landroidx/media3/extractor/amr/b;->r:Landroidx/media3/extractor/s0;

    .line 91
    if-eqz p1, :cond_7

    .line 93
    iget-object p2, p0, Landroidx/media3/extractor/amr/b;->o:Landroidx/media3/extractor/u;

    .line 95
    invoke-interface {p2, p1}, Landroidx/media3/extractor/u;->t(Landroidx/media3/extractor/s0;)V

    .line 98
    :cond_7
    :goto_2
    return-void
.end method

.method private static v(Landroidx/media3/extractor/t;[B)Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/extractor/t;->o()V

    .line 4
    array-length v0, p1

    .line 5
    new-array v0, v0, [B

    .line 7
    const/4 v1, 0x0

    .line 8
    array-length v2, p1

    .line 9
    invoke-interface {p0, v0, v1, v2}, Landroidx/media3/extractor/t;->j([BII)V

    .line 12
    invoke-static {v0, p1}, Ljava/util/Arrays;->equals([B[B)Z

    .line 15
    move-result p0

    .line 16
    return p0
.end method

.method private w(Landroidx/media3/extractor/t;)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/media3/extractor/t;->o()V

    .line 4
    iget-object v0, p0, Landroidx/media3/extractor/amr/b;->d:[B

    .line 6
    const/4 v1, 0x1

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-interface {p1, v0, v2, v1}, Landroidx/media3/extractor/t;->j([BII)V

    .line 11
    iget-object p1, p0, Landroidx/media3/extractor/amr/b;->d:[B

    .line 13
    aget-byte p1, p1, v2

    .line 15
    and-int/lit16 v0, p1, 0x83

    .line 17
    if-gtz v0, :cond_0

    .line 19
    shr-int/lit8 p1, p1, 0x3

    .line 21
    and-int/lit8 p1, p1, 0xf

    .line 23
    invoke-direct {p0, p1}, Landroidx/media3/extractor/amr/b;->o(I)I

    .line 26
    move-result p1

    .line 27
    return p1

    .line 28
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 30
    const-string v1, "Invalid padding bits for frame header "

    .line 32
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 35
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    move-result-object p1

    .line 42
    const/4 v0, 0x0

    .line 43
    invoke-static {p1, v0}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 46
    move-result-object p1

    .line 47
    throw p1
.end method

.method private x(Landroidx/media3/extractor/t;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/extractor/amr/b;->B:[B

    .line 3
    invoke-static {p1, v0}, Landroidx/media3/extractor/amr/b;->v(Landroidx/media3/extractor/t;[B)Z

    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    iput-boolean v2, p0, Landroidx/media3/extractor/amr/b;->g:Z

    .line 13
    array-length v0, v0

    .line 14
    invoke-interface {p1, v0}, Landroidx/media3/extractor/t;->r(I)V

    .line 17
    return v3

    .line 18
    :cond_0
    sget-object v0, Landroidx/media3/extractor/amr/b;->C:[B

    .line 20
    invoke-static {p1, v0}, Landroidx/media3/extractor/amr/b;->v(Landroidx/media3/extractor/t;[B)Z

    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_1

    .line 26
    iput-boolean v3, p0, Landroidx/media3/extractor/amr/b;->g:Z

    .line 28
    array-length v0, v0

    .line 29
    invoke-interface {p1, v0}, Landroidx/media3/extractor/t;->r(I)V

    .line 32
    return v3

    .line 33
    :cond_1
    return v2
.end method

.method private y(Landroidx/media3/extractor/t;)I
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Lxc/m;
        value = {
            "realTrackOutput"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/amr/b;->j:I

    .line 3
    const-wide/16 v1, 0x4e20

    .line 5
    const/4 v3, 0x1

    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, -0x1

    .line 8
    if-nez v0, :cond_3

    .line 10
    :try_start_0
    invoke-direct {p0, p1}, Landroidx/media3/extractor/amr/b;->w(Landroidx/media3/extractor/t;)I

    .line 13
    move-result v0

    .line 14
    iput v0, p0, Landroidx/media3/extractor/amr/b;->i:I
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    iput v0, p0, Landroidx/media3/extractor/amr/b;->j:I

    .line 18
    iget v0, p0, Landroidx/media3/extractor/amr/b;->l:I

    .line 20
    if-ne v0, v5, :cond_0

    .line 22
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 25
    move-result-wide v6

    .line 26
    iput-wide v6, p0, Landroidx/media3/extractor/amr/b;->k:J

    .line 28
    iget v0, p0, Landroidx/media3/extractor/amr/b;->i:I

    .line 30
    iput v0, p0, Landroidx/media3/extractor/amr/b;->l:I

    .line 32
    :cond_0
    iget v0, p0, Landroidx/media3/extractor/amr/b;->l:I

    .line 34
    iget v6, p0, Landroidx/media3/extractor/amr/b;->i:I

    .line 36
    if-ne v0, v6, :cond_1

    .line 38
    iget v0, p0, Landroidx/media3/extractor/amr/b;->m:I

    .line 40
    add-int/2addr v0, v3

    .line 41
    iput v0, p0, Landroidx/media3/extractor/amr/b;->m:I

    .line 43
    :cond_1
    iget-object v0, p0, Landroidx/media3/extractor/amr/b;->r:Landroidx/media3/extractor/s0;

    .line 45
    instance-of v6, v0, Landroidx/media3/extractor/n0;

    .line 47
    if-eqz v6, :cond_3

    .line 49
    check-cast v0, Landroidx/media3/extractor/n0;

    .line 51
    iget-wide v6, p0, Landroidx/media3/extractor/amr/b;->n:J

    .line 53
    iget-wide v8, p0, Landroidx/media3/extractor/amr/b;->h:J

    .line 55
    add-long/2addr v6, v8

    .line 56
    add-long/2addr v6, v1

    .line 57
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 60
    move-result-wide v8

    .line 61
    iget v10, p0, Landroidx/media3/extractor/amr/b;->i:I

    .line 63
    int-to-long v10, v10

    .line 64
    add-long/2addr v8, v10

    .line 65
    const-wide/32 v10, 0x186a0

    .line 68
    invoke-virtual {v0, v6, v7, v10, v11}, Landroidx/media3/extractor/n0;->l(JJ)Z

    .line 71
    move-result v10

    .line 72
    if-nez v10, :cond_2

    .line 74
    invoke-virtual {v0, v6, v7, v8, v9}, Landroidx/media3/extractor/n0;->c(JJ)V

    .line 77
    :cond_2
    iget-boolean v0, p0, Landroidx/media3/extractor/amr/b;->s:Z

    .line 79
    if-eqz v0, :cond_3

    .line 81
    iget-wide v8, p0, Landroidx/media3/extractor/amr/b;->t:J

    .line 83
    invoke-direct {p0, v6, v7, v8, v9}, Landroidx/media3/extractor/amr/b;->q(JJ)Z

    .line 86
    move-result v0

    .line 87
    if-eqz v0, :cond_3

    .line 89
    iput-boolean v4, p0, Landroidx/media3/extractor/amr/b;->s:Z

    .line 91
    iget-object v0, p0, Landroidx/media3/extractor/amr/b;->p:Landroidx/media3/extractor/a1;

    .line 93
    iput-object v0, p0, Landroidx/media3/extractor/amr/b;->q:Landroidx/media3/extractor/a1;

    .line 95
    :cond_3
    iget-object v0, p0, Landroidx/media3/extractor/amr/b;->q:Landroidx/media3/extractor/a1;

    .line 97
    iget v6, p0, Landroidx/media3/extractor/amr/b;->j:I

    .line 99
    invoke-interface {v0, p1, v6, v3}, Landroidx/media3/extractor/a1;->f(Landroidx/media3/common/b0;IZ)I

    .line 102
    move-result p1

    .line 103
    if-ne p1, v5, :cond_4

    .line 105
    :catch_0
    return v5

    .line 106
    :cond_4
    iget v0, p0, Landroidx/media3/extractor/amr/b;->j:I

    .line 108
    sub-int/2addr v0, p1

    .line 109
    iput v0, p0, Landroidx/media3/extractor/amr/b;->j:I

    .line 111
    if-lez v0, :cond_5

    .line 113
    return v4

    .line 114
    :cond_5
    iget-object v5, p0, Landroidx/media3/extractor/amr/b;->q:Landroidx/media3/extractor/a1;

    .line 116
    iget-wide v6, p0, Landroidx/media3/extractor/amr/b;->n:J

    .line 118
    iget-wide v8, p0, Landroidx/media3/extractor/amr/b;->h:J

    .line 120
    add-long/2addr v6, v8

    .line 121
    iget v9, p0, Landroidx/media3/extractor/amr/b;->i:I

    .line 123
    const/4 v11, 0x0

    .line 124
    const/4 v8, 0x1

    .line 125
    const/4 v10, 0x0

    .line 126
    invoke-interface/range {v5 .. v11}, Landroidx/media3/extractor/a1;->g(JIIILandroidx/media3/extractor/a1$a;)V

    .line 129
    iget-wide v5, p0, Landroidx/media3/extractor/amr/b;->h:J

    .line 131
    add-long/2addr v5, v1

    .line 132
    iput-wide v5, p0, Landroidx/media3/extractor/amr/b;->h:J

    .line 134
    return v4
.end method


# virtual methods
.method public a(JJ)V
    .locals 3

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    iput-wide v0, p0, Landroidx/media3/extractor/amr/b;->h:J

    .line 5
    const/4 v2, 0x0

    .line 6
    iput v2, p0, Landroidx/media3/extractor/amr/b;->i:I

    .line 8
    iput v2, p0, Landroidx/media3/extractor/amr/b;->j:I

    .line 10
    iput-wide p3, p0, Landroidx/media3/extractor/amr/b;->t:J

    .line 12
    iget-object p3, p0, Landroidx/media3/extractor/amr/b;->r:Landroidx/media3/extractor/s0;

    .line 14
    instance-of p4, p3, Landroidx/media3/extractor/n0;

    .line 16
    if-eqz p4, :cond_1

    .line 18
    check-cast p3, Landroidx/media3/extractor/n0;

    .line 20
    invoke-virtual {p3, p1, p2}, Landroidx/media3/extractor/n0;->a(J)J

    .line 23
    move-result-wide p1

    .line 24
    iput-wide p1, p0, Landroidx/media3/extractor/amr/b;->n:J

    .line 26
    iget-wide p3, p0, Landroidx/media3/extractor/amr/b;->t:J

    .line 28
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/media3/extractor/amr/b;->q(JJ)Z

    .line 31
    move-result p1

    .line 32
    if-nez p1, :cond_0

    .line 34
    const/4 p1, 0x1

    .line 35
    iput-boolean p1, p0, Landroidx/media3/extractor/amr/b;->s:Z

    .line 37
    iget-object p1, p0, Landroidx/media3/extractor/amr/b;->f:Landroidx/media3/extractor/a1;

    .line 39
    iput-object p1, p0, Landroidx/media3/extractor/amr/b;->q:Landroidx/media3/extractor/a1;

    .line 41
    :cond_0
    return-void

    .line 42
    :cond_1
    cmp-long p4, p1, v0

    .line 44
    if-eqz p4, :cond_2

    .line 46
    instance-of p4, p3, Landroidx/media3/extractor/j;

    .line 48
    if-eqz p4, :cond_2

    .line 50
    check-cast p3, Landroidx/media3/extractor/j;

    .line 52
    invoke-virtual {p3, p1, p2}, Landroidx/media3/extractor/j;->l(J)J

    .line 55
    move-result-wide p1

    .line 56
    iput-wide p1, p0, Landroidx/media3/extractor/amr/b;->n:J

    .line 58
    return-void

    .line 59
    :cond_2
    iput-wide v0, p0, Landroidx/media3/extractor/amr/b;->n:J

    .line 61
    return-void
.end method

.method public d(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;)I
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/extractor/amr/b;->j()V

    .line 4
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 7
    move-result-wide v0

    .line 8
    const-wide/16 v2, 0x0

    .line 10
    cmp-long p2, v0, v2

    .line 12
    if-nez p2, :cond_1

    .line 14
    invoke-direct {p0, p1}, Landroidx/media3/extractor/amr/b;->x(Landroidx/media3/extractor/t;)Z

    .line 17
    move-result p2

    .line 18
    if-eqz p2, :cond_0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const-string p1, "Could not find AMR header."

    .line 23
    const/4 p2, 0x0

    .line 24
    invoke-static {p1, p2}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 27
    move-result-object p1

    .line 28
    throw p1

    .line 29
    :cond_1
    :goto_0
    invoke-direct {p0}, Landroidx/media3/extractor/amr/b;->t()V

    .line 32
    invoke-direct {p0, p1}, Landroidx/media3/extractor/amr/b;->y(Landroidx/media3/extractor/t;)I

    .line 35
    move-result p2

    .line 36
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getLength()J

    .line 39
    move-result-wide v0

    .line 40
    invoke-direct {p0, v0, v1, p2}, Landroidx/media3/extractor/amr/b;->u(JI)V

    .line 43
    const/4 p1, -0x1

    .line 44
    if-ne p2, p1, :cond_2

    .line 46
    iget-object p1, p0, Landroidx/media3/extractor/amr/b;->r:Landroidx/media3/extractor/s0;

    .line 48
    instance-of v0, p1, Landroidx/media3/extractor/n0;

    .line 50
    if-eqz v0, :cond_2

    .line 52
    iget-wide v0, p0, Landroidx/media3/extractor/amr/b;->n:J

    .line 54
    iget-wide v2, p0, Landroidx/media3/extractor/amr/b;->h:J

    .line 56
    add-long/2addr v0, v2

    .line 57
    check-cast p1, Landroidx/media3/extractor/n0;

    .line 59
    invoke-virtual {p1, v0, v1}, Landroidx/media3/extractor/n0;->m(J)V

    .line 62
    iget-object p1, p0, Landroidx/media3/extractor/amr/b;->o:Landroidx/media3/extractor/u;

    .line 64
    iget-object v2, p0, Landroidx/media3/extractor/amr/b;->r:Landroidx/media3/extractor/s0;

    .line 66
    invoke-interface {p1, v2}, Landroidx/media3/extractor/u;->t(Landroidx/media3/extractor/s0;)V

    .line 69
    iget-object p1, p0, Landroidx/media3/extractor/amr/b;->p:Landroidx/media3/extractor/a1;

    .line 71
    invoke-interface {p1, v0, v1}, Landroidx/media3/extractor/a1;->c(J)V

    .line 74
    :cond_2
    return p2
.end method

.method public e(Landroidx/media3/extractor/t;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/extractor/amr/b;->x(Landroidx/media3/extractor/t;)Z

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public f(Landroidx/media3/extractor/u;)V
    .locals 2

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/extractor/amr/b;->o:Landroidx/media3/extractor/u;

    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x1

    .line 5
    invoke-interface {p1, v0, v1}, Landroidx/media3/extractor/u;->b(II)Landroidx/media3/extractor/a1;

    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Landroidx/media3/extractor/amr/b;->p:Landroidx/media3/extractor/a1;

    .line 11
    iput-object v0, p0, Landroidx/media3/extractor/amr/b;->q:Landroidx/media3/extractor/a1;

    .line 13
    invoke-interface {p1}, Landroidx/media3/extractor/u;->o()V

    .line 16
    return-void
.end method

.method public release()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method
