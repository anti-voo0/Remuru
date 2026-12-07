.class public final Landroidx/media3/extractor/wav/b;
.super Ljava/lang/Object;
.source "WavExtractor.java"

# interfaces
.implements Landroidx/media3/extractor/s;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/extractor/wav/b$b;,
        Landroidx/media3/extractor/wav/b$a;,
        Landroidx/media3/extractor/wav/b$c;
    }
.end annotation


# static fields
.field private static final k:Ljava/lang/String;

.field private static final l:I = 0xa

.field public static final m:Landroidx/media3/extractor/x;

.field private static final n:I = 0x0

.field private static final o:I = 0x1

.field private static final p:I = 0x2

.field private static final q:I = 0x3

.field private static final r:I = 0x4


# instance fields
.field private d:Landroidx/media3/extractor/u;

.field private e:Landroidx/media3/extractor/a1;

.field private f:I

.field private g:J

.field private h:Landroidx/media3/extractor/wav/b$b;

.field private i:I

.field private j:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "WavExtractor"

    sput-object v0, Landroidx/media3/extractor/wav/b;->k:Ljava/lang/String;

    .line 1
    new-instance v0, Landroidx/media3/extractor/wav/a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/media3/extractor/wav/b;->m:Landroidx/media3/extractor/x;

    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Landroidx/media3/extractor/wav/b;->f:I

    .line 7
    const-wide/16 v0, -0x1

    .line 9
    iput-wide v0, p0, Landroidx/media3/extractor/wav/b;->g:J

    .line 11
    const/4 v2, -0x1

    .line 12
    iput v2, p0, Landroidx/media3/extractor/wav/b;->i:I

    .line 14
    iput-wide v0, p0, Landroidx/media3/extractor/wav/b;->j:J

    .line 16
    return-void
.end method

.method public static synthetic g()[Landroidx/media3/extractor/s;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/extractor/wav/b;

    .line 3
    invoke-direct {v0}, Landroidx/media3/extractor/wav/b;-><init>()V

    .line 6
    const/4 v1, 0x1

    .line 7
    new-array v1, v1, [Landroidx/media3/extractor/s;

    .line 9
    const/4 v2, 0x0

    .line 10
    aput-object v0, v1, v2

    .line 12
    return-object v1
.end method

.method private h()V
    .locals 1
    .annotation runtime Lxc/d;
        value = {
            "extractorOutput",
            "trackOutput"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/wav/b;->e:Landroidx/media3/extractor/a1;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iget-object v0, p0, Landroidx/media3/extractor/wav/b;->d:Landroidx/media3/extractor/u;

    .line 8
    invoke-static {v0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    return-void
.end method

.method private i(Landroidx/media3/extractor/t;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0x0

    .line 7
    cmp-long v0, v0, v2

    .line 9
    const/4 v1, 0x1

    .line 10
    if-nez v0, :cond_0

    .line 12
    move v0, v1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 18
    iget v0, p0, Landroidx/media3/extractor/wav/b;->i:I

    .line 20
    const/4 v2, -0x1

    .line 21
    if-eq v0, v2, :cond_1

    .line 23
    invoke-interface {p1, v0}, Landroidx/media3/extractor/t;->r(I)V

    .line 26
    const/4 p1, 0x4

    .line 27
    iput p1, p0, Landroidx/media3/extractor/wav/b;->f:I

    .line 29
    return-void

    .line 30
    :cond_1
    invoke-static {p1}, Landroidx/media3/extractor/wav/d;->a(Landroidx/media3/extractor/t;)Z

    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_2

    .line 36
    invoke-interface {p1}, Landroidx/media3/extractor/t;->p()J

    .line 39
    move-result-wide v2

    .line 40
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 43
    move-result-wide v4

    .line 44
    sub-long/2addr v2, v4

    .line 45
    long-to-int v0, v2

    .line 46
    invoke-interface {p1, v0}, Landroidx/media3/extractor/t;->r(I)V

    .line 49
    iput v1, p0, Landroidx/media3/extractor/wav/b;->f:I

    .line 51
    return-void

    .line 52
    :cond_2
    const-string p1, "Unsupported or unrecognized wav file type."

    .line 54
    const/4 v0, 0x0

    .line 55
    invoke-static {p1, v0}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 58
    move-result-object p1

    .line 59
    throw p1
.end method

.method private j(Landroidx/media3/extractor/t;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Lxc/m;
        value = {
            "extractorOutput",
            "trackOutput"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/media3/extractor/wav/d;->b(Landroidx/media3/extractor/t;)Landroidx/media3/extractor/wav/c;

    .line 4
    move-result-object v3

    .line 5
    iget p1, v3, Landroidx/media3/extractor/wav/c;->a:I

    .line 7
    const/16 v0, 0x11

    .line 9
    if-ne p1, v0, :cond_0

    .line 11
    new-instance p1, Landroidx/media3/extractor/wav/b$a;

    .line 13
    iget-object v0, p0, Landroidx/media3/extractor/wav/b;->d:Landroidx/media3/extractor/u;

    .line 15
    iget-object v1, p0, Landroidx/media3/extractor/wav/b;->e:Landroidx/media3/extractor/a1;

    .line 17
    invoke-direct {p1, v0, v1, v3}, Landroidx/media3/extractor/wav/b$a;-><init>(Landroidx/media3/extractor/u;Landroidx/media3/extractor/a1;Landroidx/media3/extractor/wav/c;)V

    .line 20
    iput-object p1, p0, Landroidx/media3/extractor/wav/b;->h:Landroidx/media3/extractor/wav/b$b;

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v0, 0x6

    .line 24
    if-ne p1, v0, :cond_1

    .line 26
    new-instance v0, Landroidx/media3/extractor/wav/b$c;

    .line 28
    iget-object v1, p0, Landroidx/media3/extractor/wav/b;->d:Landroidx/media3/extractor/u;

    .line 30
    iget-object v2, p0, Landroidx/media3/extractor/wav/b;->e:Landroidx/media3/extractor/a1;

    .line 32
    const-string v4, "audio/g711-alaw"

    .line 34
    const/4 v5, -0x1

    .line 35
    invoke-direct/range {v0 .. v5}, Landroidx/media3/extractor/wav/b$c;-><init>(Landroidx/media3/extractor/u;Landroidx/media3/extractor/a1;Landroidx/media3/extractor/wav/c;Ljava/lang/String;I)V

    .line 38
    iput-object v0, p0, Landroidx/media3/extractor/wav/b;->h:Landroidx/media3/extractor/wav/b$b;

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    const/4 v0, 0x7

    .line 42
    if-ne p1, v0, :cond_2

    .line 44
    new-instance v0, Landroidx/media3/extractor/wav/b$c;

    .line 46
    iget-object v1, p0, Landroidx/media3/extractor/wav/b;->d:Landroidx/media3/extractor/u;

    .line 48
    iget-object v2, p0, Landroidx/media3/extractor/wav/b;->e:Landroidx/media3/extractor/a1;

    .line 50
    const-string v4, "audio/g711-mlaw"

    .line 52
    const/4 v5, -0x1

    .line 53
    invoke-direct/range {v0 .. v5}, Landroidx/media3/extractor/wav/b$c;-><init>(Landroidx/media3/extractor/u;Landroidx/media3/extractor/a1;Landroidx/media3/extractor/wav/c;Ljava/lang/String;I)V

    .line 56
    iput-object v0, p0, Landroidx/media3/extractor/wav/b;->h:Landroidx/media3/extractor/wav/b$b;

    .line 58
    goto :goto_0

    .line 59
    :cond_2
    iget v0, v3, Landroidx/media3/extractor/wav/c;->f:I

    .line 61
    invoke-static {p1, v0}, Landroidx/media3/extractor/f1;->a(II)I

    .line 64
    move-result v5

    .line 65
    if-eqz v5, :cond_3

    .line 67
    new-instance v0, Landroidx/media3/extractor/wav/b$c;

    .line 69
    iget-object v1, p0, Landroidx/media3/extractor/wav/b;->d:Landroidx/media3/extractor/u;

    .line 71
    iget-object v2, p0, Landroidx/media3/extractor/wav/b;->e:Landroidx/media3/extractor/a1;

    .line 73
    const-string v4, "audio/raw"

    .line 75
    invoke-direct/range {v0 .. v5}, Landroidx/media3/extractor/wav/b$c;-><init>(Landroidx/media3/extractor/u;Landroidx/media3/extractor/a1;Landroidx/media3/extractor/wav/c;Ljava/lang/String;I)V

    .line 78
    iput-object v0, p0, Landroidx/media3/extractor/wav/b;->h:Landroidx/media3/extractor/wav/b$b;

    .line 80
    :goto_0
    const/4 p1, 0x3

    .line 81
    iput p1, p0, Landroidx/media3/extractor/wav/b;->f:I

    .line 83
    return-void

    .line 84
    :cond_3
    new-instance p1, Ljava/lang/StringBuilder;

    .line 86
    const-string v0, "Unsupported WAV format type: "

    .line 88
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 91
    iget v0, v3, Landroidx/media3/extractor/wav/c;->a:I

    .line 93
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 96
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    move-result-object p1

    .line 100
    invoke-static {p1}, Landroidx/media3/common/ParserException;->f(Ljava/lang/String;)Landroidx/media3/common/ParserException;

    .line 103
    move-result-object p1

    .line 104
    throw p1
.end method

.method private k(Landroidx/media3/extractor/t;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/media3/extractor/wav/d;->c(Landroidx/media3/extractor/t;)J

    .line 4
    move-result-wide v0

    .line 5
    iput-wide v0, p0, Landroidx/media3/extractor/wav/b;->g:J

    .line 7
    const/4 p1, 0x2

    .line 8
    iput p1, p0, Landroidx/media3/extractor/wav/b;->f:I

    .line 10
    return-void
.end method

.method private l(Landroidx/media3/extractor/t;)I
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/wav/b;->j:J

    .line 3
    const-wide/16 v2, -0x1

    .line 5
    cmp-long v0, v0, v2

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    const/4 v0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move v0, v1

    .line 13
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 16
    iget-wide v2, p0, Landroidx/media3/extractor/wav/b;->j:J

    .line 18
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 21
    move-result-wide v4

    .line 22
    sub-long/2addr v2, v4

    .line 23
    iget-object v0, p0, Landroidx/media3/extractor/wav/b;->h:Landroidx/media3/extractor/wav/b$b;

    .line 25
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    invoke-interface {v0, p1, v2, v3}, Landroidx/media3/extractor/wav/b$b;->a(Landroidx/media3/extractor/t;J)Z

    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_1

    .line 34
    const/4 p1, -0x1

    .line 35
    return p1

    .line 36
    :cond_1
    return v1
.end method

.method private m(Landroidx/media3/extractor/t;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/media3/extractor/wav/d;->e(Landroidx/media3/extractor/t;)Landroid/util/Pair;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 7
    check-cast v1, Ljava/lang/Long;

    .line 9
    invoke-virtual {v1}, Ljava/lang/Long;->intValue()I

    .line 12
    move-result v1

    .line 13
    iput v1, p0, Landroidx/media3/extractor/wav/b;->i:I

    .line 15
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 17
    check-cast v0, Ljava/lang/Long;

    .line 19
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 22
    move-result-wide v0

    .line 23
    iget-wide v2, p0, Landroidx/media3/extractor/wav/b;->g:J

    .line 25
    const-wide/16 v4, -0x1

    .line 27
    cmp-long v6, v2, v4

    .line 29
    if-eqz v6, :cond_0

    .line 31
    const-wide v6, 0xffffffffL

    .line 36
    cmp-long v6, v0, v6

    .line 38
    if-nez v6, :cond_0

    .line 40
    move-wide v0, v2

    .line 41
    :cond_0
    iget v2, p0, Landroidx/media3/extractor/wav/b;->i:I

    .line 43
    int-to-long v2, v2

    .line 44
    add-long/2addr v2, v0

    .line 45
    iput-wide v2, p0, Landroidx/media3/extractor/wav/b;->j:J

    .line 47
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getLength()J

    .line 50
    move-result-wide v0

    .line 51
    cmp-long p1, v0, v4

    .line 53
    if-eqz p1, :cond_1

    .line 55
    iget-wide v2, p0, Landroidx/media3/extractor/wav/b;->j:J

    .line 57
    cmp-long p1, v2, v0

    .line 59
    if-lez p1, :cond_1

    .line 61
    new-instance p1, Ljava/lang/StringBuilder;

    .line 63
    const-string v2, "Data exceeds input length: "

    .line 65
    invoke-direct {p1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 68
    iget-wide v2, p0, Landroidx/media3/extractor/wav/b;->j:J

    .line 70
    invoke-virtual {p1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 73
    const-string v2, ", "

    .line 75
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    invoke-virtual {p1, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 81
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    move-result-object p1

    .line 85
    const-string v2, "WavExtractor"

    .line 87
    invoke-static {v2, p1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 90
    iput-wide v0, p0, Landroidx/media3/extractor/wav/b;->j:J

    .line 92
    :cond_1
    iget-object p1, p0, Landroidx/media3/extractor/wav/b;->h:Landroidx/media3/extractor/wav/b$b;

    .line 94
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 97
    iget v0, p0, Landroidx/media3/extractor/wav/b;->i:I

    .line 99
    iget-wide v1, p0, Landroidx/media3/extractor/wav/b;->j:J

    .line 101
    invoke-interface {p1, v0, v1, v2}, Landroidx/media3/extractor/wav/b$b;->b(IJ)V

    .line 104
    const/4 p1, 0x4

    .line 105
    iput p1, p0, Landroidx/media3/extractor/wav/b;->f:I

    .line 107
    return-void
.end method


# virtual methods
.method public a(JJ)V
    .locals 2

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmp-long p1, p1, v0

    .line 5
    if-nez p1, :cond_0

    .line 7
    const/4 p1, 0x0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p1, 0x4

    .line 10
    :goto_0
    iput p1, p0, Landroidx/media3/extractor/wav/b;->f:I

    .line 12
    iget-object p1, p0, Landroidx/media3/extractor/wav/b;->h:Landroidx/media3/extractor/wav/b$b;

    .line 14
    if-eqz p1, :cond_1

    .line 16
    invoke-interface {p1, p3, p4}, Landroidx/media3/extractor/wav/b$b;->c(J)V

    .line 19
    :cond_1
    return-void
.end method

.method public d(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/extractor/wav/b;->h()V

    .line 4
    iget p2, p0, Landroidx/media3/extractor/wav/b;->f:I

    .line 6
    const/4 v0, 0x0

    .line 7
    if-eqz p2, :cond_4

    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq p2, v1, :cond_3

    .line 12
    const/4 v1, 0x2

    .line 13
    if-eq p2, v1, :cond_2

    .line 15
    const/4 v1, 0x3

    .line 16
    if-eq p2, v1, :cond_1

    .line 18
    const/4 v0, 0x4

    .line 19
    if-ne p2, v0, :cond_0

    .line 21
    invoke-direct {p0, p1}, Landroidx/media3/extractor/wav/b;->l(Landroidx/media3/extractor/t;)I

    .line 24
    move-result p1

    .line 25
    return p1

    .line 26
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 28
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 31
    throw p1

    .line 32
    :cond_1
    invoke-direct {p0, p1}, Landroidx/media3/extractor/wav/b;->m(Landroidx/media3/extractor/t;)V

    .line 35
    return v0

    .line 36
    :cond_2
    invoke-direct {p0, p1}, Landroidx/media3/extractor/wav/b;->j(Landroidx/media3/extractor/t;)V

    .line 39
    return v0

    .line 40
    :cond_3
    invoke-direct {p0, p1}, Landroidx/media3/extractor/wav/b;->k(Landroidx/media3/extractor/t;)V

    .line 43
    return v0

    .line 44
    :cond_4
    invoke-direct {p0, p1}, Landroidx/media3/extractor/wav/b;->i(Landroidx/media3/extractor/t;)V

    .line 47
    return v0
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
    invoke-static {p1}, Landroidx/media3/extractor/wav/d;->a(Landroidx/media3/extractor/t;)Z

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public f(Landroidx/media3/extractor/u;)V
    .locals 2

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/extractor/wav/b;->d:Landroidx/media3/extractor/u;

    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x1

    .line 5
    invoke-interface {p1, v0, v1}, Landroidx/media3/extractor/u;->b(II)Landroidx/media3/extractor/a1;

    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Landroidx/media3/extractor/wav/b;->e:Landroidx/media3/extractor/a1;

    .line 11
    invoke-interface {p1}, Landroidx/media3/extractor/u;->o()V

    .line 14
    return-void
.end method

.method public release()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method
