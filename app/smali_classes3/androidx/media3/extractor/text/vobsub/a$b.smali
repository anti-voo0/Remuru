.class final Landroidx/media3/extractor/text/vobsub/a$b;
.super Ljava/lang/Object;
.source "VobsubParser.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/extractor/text/vobsub/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/extractor/text/vobsub/a$b$a;
    }
.end annotation


# static fields
.field private static final l:I = 0x0

.field private static final m:I = 0x1

.field private static final n:I = 0x2

.field private static final o:I = 0x3

.field private static final p:I = 0x4

.field private static final q:I = 0x5

.field private static final r:I = 0x6

.field private static final s:I = 0xff


# instance fields
.field private final a:[I

.field private b:J

.field private c:J

.field private d:Z

.field private e:Z

.field private f:[I

.field private g:I

.field private h:I

.field private i:Landroid/graphics/Rect;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private j:I

.field private k:I


# direct methods
.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 9
    iput-wide v0, p0, Landroidx/media3/extractor/text/vobsub/a$b;->b:J

    .line 11
    iput-wide v0, p0, Landroidx/media3/extractor/text/vobsub/a$b;->c:J

    .line 13
    const/4 v0, 0x4

    .line 14
    new-array v0, v0, [I

    .line 16
    iput-object v0, p0, Landroidx/media3/extractor/text/vobsub/a$b;->a:[I

    .line 18
    const/4 v0, -0x1

    .line 19
    iput v0, p0, Landroidx/media3/extractor/text/vobsub/a$b;->j:I

    .line 21
    iput v0, p0, Landroidx/media3/extractor/text/vobsub/a$b;->k:I

    .line 23
    return-void
.end method

.method static synthetic a(Landroidx/media3/extractor/text/vobsub/a$b;Landroidx/media3/common/util/s0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/extractor/text/vobsub/a$b;->p(Landroidx/media3/common/util/s0;)V

    .line 4
    return-void
.end method

.method static synthetic b(Landroidx/media3/extractor/text/vobsub/a$b;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/text/vobsub/a$b;->c:J

    .line 3
    return-wide v0
.end method

.method static synthetic c(Landroidx/media3/extractor/text/vobsub/a$b;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/text/vobsub/a$b;->b:J

    .line 3
    return-wide v0
.end method

.method private static e([II)I
    .locals 1

    .prologue
    .line 1
    if-ltz p1, :cond_0

    .line 3
    array-length v0, p0

    .line 4
    if-ge p1, v0, :cond_0

    .line 6
    aget p0, p0, p1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    aget p0, p0, p1

    .line 12
    return p0
.end method

.method private static f(Ljava/lang/String;)I
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x10

    .line 3
    :try_start_0
    invoke-static {p0, v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 6
    move-result p0
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return p0

    .line 8
    :catch_0
    move-exception p0

    .line 9
    const-string v0, "VobsubParser"

    .line 11
    const-string v1, "Parsing color failed"

    .line 13
    invoke-static {v0, v1, p0}, Landroidx/media3/common/util/c0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 16
    const/4 p0, 0x0

    .line 17
    return p0
.end method

.method private g(JLandroidx/media3/common/util/s0;)Z
    .locals 3
    .annotation runtime Lxc/m;
        value = {
            "this.palette"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p3}, Landroidx/media3/common/util/s0;->U()I

    .line 4
    move-result v0

    .line 5
    const/16 v1, 0xff

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eq v0, v1, :cond_0

    .line 10
    const/4 v1, 0x1

    .line 11
    packed-switch v0, :pswitch_data_0

    .line 14
    const-string p1, "Unrecognized command: "

    .line 16
    const-string p2, "VobsubParser"

    .line 18
    invoke-static {p1, v0, p2}, Landroidx/media3/common/audio/g;->a(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    return v2

    .line 22
    :pswitch_0
    invoke-direct {p0, p3}, Landroidx/media3/extractor/text/vobsub/a$b;->k(Landroidx/media3/common/util/s0;)Z

    .line 25
    move-result p1

    .line 26
    return p1

    .line 27
    :pswitch_1
    invoke-direct {p0, p3}, Landroidx/media3/extractor/text/vobsub/a$b;->i(Landroidx/media3/common/util/s0;)Z

    .line 30
    move-result p1

    .line 31
    return p1

    .line 32
    :pswitch_2
    invoke-direct {p0, p3}, Landroidx/media3/extractor/text/vobsub/a$b;->h(Landroidx/media3/common/util/s0;)Z

    .line 35
    move-result p1

    .line 36
    return p1

    .line 37
    :pswitch_3
    invoke-direct {p0, p3}, Landroidx/media3/extractor/text/vobsub/a$b;->j(Landroidx/media3/common/util/s0;)Z

    .line 40
    move-result p1

    .line 41
    return p1

    .line 42
    :pswitch_4
    iput-wide p1, p0, Landroidx/media3/extractor/text/vobsub/a$b;->c:J

    .line 44
    return v1

    .line 45
    :pswitch_5
    iput-wide p1, p0, Landroidx/media3/extractor/text/vobsub/a$b;->b:J

    .line 47
    :pswitch_6
    return v1

    .line 48
    :cond_0
    return v2

    .line 11
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private h(Landroidx/media3/common/util/s0;)Z
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->a()I

    .line 4
    move-result v0

    .line 5
    const-string v1, "VobsubParser"

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x2

    .line 9
    if-ge v0, v3, :cond_0

    .line 11
    const-string p1, "Incomplete alpha command"

    .line 13
    invoke-static {v1, p1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    return v2

    .line 17
    :cond_0
    iget-boolean v0, p0, Landroidx/media3/extractor/text/vobsub/a$b;->e:Z

    .line 19
    if-nez v0, :cond_1

    .line 21
    const-string p1, "Ignoring alpha command before color command"

    .line 23
    invoke-static {v1, p1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 26
    return v2

    .line 27
    :cond_1
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->U()I

    .line 30
    move-result v0

    .line 31
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->U()I

    .line 34
    move-result p1

    .line 35
    iget-object v1, p0, Landroidx/media3/extractor/text/vobsub/a$b;->a:[I

    .line 37
    const/4 v4, 0x3

    .line 38
    aget v5, v1, v4

    .line 40
    shr-int/lit8 v6, v0, 0x4

    .line 42
    invoke-static {v5, v6}, Landroidx/media3/extractor/text/vobsub/a$b;->r(II)I

    .line 45
    move-result v5

    .line 46
    aput v5, v1, v4

    .line 48
    iget-object v1, p0, Landroidx/media3/extractor/text/vobsub/a$b;->a:[I

    .line 50
    aget v4, v1, v3

    .line 52
    and-int/lit8 v0, v0, 0xf

    .line 54
    invoke-static {v4, v0}, Landroidx/media3/extractor/text/vobsub/a$b;->r(II)I

    .line 57
    move-result v0

    .line 58
    aput v0, v1, v3

    .line 60
    iget-object v0, p0, Landroidx/media3/extractor/text/vobsub/a$b;->a:[I

    .line 62
    const/4 v1, 0x1

    .line 63
    aget v3, v0, v1

    .line 65
    shr-int/lit8 v4, p1, 0x4

    .line 67
    invoke-static {v3, v4}, Landroidx/media3/extractor/text/vobsub/a$b;->r(II)I

    .line 70
    move-result v3

    .line 71
    aput v3, v0, v1

    .line 73
    iget-object v0, p0, Landroidx/media3/extractor/text/vobsub/a$b;->a:[I

    .line 75
    aget v3, v0, v2

    .line 77
    and-int/lit8 p1, p1, 0xf

    .line 79
    invoke-static {v3, p1}, Landroidx/media3/extractor/text/vobsub/a$b;->r(II)I

    .line 82
    move-result p1

    .line 83
    aput p1, v0, v2

    .line 85
    return v1
.end method

.method private i(Landroidx/media3/common/util/s0;)Z
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->a()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x6

    .line 6
    if-ge v0, v1, :cond_0

    .line 8
    const-string p1, "VobsubParser"

    .line 10
    const-string v0, "Incomplete area command"

    .line 12
    invoke-static {p1, v0}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    const/4 p1, 0x0

    .line 16
    return p1

    .line 17
    :cond_0
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->U()I

    .line 20
    move-result v0

    .line 21
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->U()I

    .line 24
    move-result v1

    .line 25
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->U()I

    .line 28
    move-result v2

    .line 29
    shl-int/lit8 v0, v0, 0x4

    .line 31
    shr-int/lit8 v3, v1, 0x4

    .line 33
    or-int/2addr v0, v3

    .line 34
    and-int/lit8 v1, v1, 0xf

    .line 36
    shl-int/lit8 v1, v1, 0x8

    .line 38
    or-int/2addr v1, v2

    .line 39
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->U()I

    .line 42
    move-result v2

    .line 43
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->U()I

    .line 46
    move-result v3

    .line 47
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->U()I

    .line 50
    move-result p1

    .line 51
    shl-int/lit8 v2, v2, 0x4

    .line 53
    shr-int/lit8 v4, v3, 0x4

    .line 55
    or-int/2addr v2, v4

    .line 56
    and-int/lit8 v3, v3, 0xf

    .line 58
    shl-int/lit8 v3, v3, 0x8

    .line 60
    or-int/2addr p1, v3

    .line 61
    new-instance v3, Landroid/graphics/Rect;

    .line 63
    const/4 v4, 0x1

    .line 64
    add-int/2addr v1, v4

    .line 65
    add-int/2addr p1, v4

    .line 66
    invoke-direct {v3, v0, v2, v1, p1}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 69
    iput-object v3, p0, Landroidx/media3/extractor/text/vobsub/a$b;->i:Landroid/graphics/Rect;

    .line 71
    return v4
.end method

.method private j(Landroidx/media3/common/util/s0;)Z
    .locals 6
    .annotation runtime Lxc/m;
        value = {
            "this.palette"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->a()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x2

    .line 7
    if-ge v0, v2, :cond_0

    .line 9
    const-string p1, "VobsubParser"

    .line 11
    const-string v0, "Incomplete color command"

    .line 13
    invoke-static {p1, v0}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    return v1

    .line 17
    :cond_0
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->U()I

    .line 20
    move-result v0

    .line 21
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->U()I

    .line 24
    move-result p1

    .line 25
    iget-object v3, p0, Landroidx/media3/extractor/text/vobsub/a$b;->a:[I

    .line 27
    iget-object v4, p0, Landroidx/media3/extractor/text/vobsub/a$b;->f:[I

    .line 29
    shr-int/lit8 v5, v0, 0x4

    .line 31
    invoke-static {v4, v5}, Landroidx/media3/extractor/text/vobsub/a$b;->e([II)I

    .line 34
    move-result v4

    .line 35
    const/4 v5, 0x3

    .line 36
    aput v4, v3, v5

    .line 38
    iget-object v3, p0, Landroidx/media3/extractor/text/vobsub/a$b;->a:[I

    .line 40
    iget-object v4, p0, Landroidx/media3/extractor/text/vobsub/a$b;->f:[I

    .line 42
    and-int/lit8 v0, v0, 0xf

    .line 44
    invoke-static {v4, v0}, Landroidx/media3/extractor/text/vobsub/a$b;->e([II)I

    .line 47
    move-result v0

    .line 48
    aput v0, v3, v2

    .line 50
    iget-object v0, p0, Landroidx/media3/extractor/text/vobsub/a$b;->a:[I

    .line 52
    iget-object v2, p0, Landroidx/media3/extractor/text/vobsub/a$b;->f:[I

    .line 54
    shr-int/lit8 v3, p1, 0x4

    .line 56
    invoke-static {v2, v3}, Landroidx/media3/extractor/text/vobsub/a$b;->e([II)I

    .line 59
    move-result v2

    .line 60
    const/4 v3, 0x1

    .line 61
    aput v2, v0, v3

    .line 63
    iget-object v0, p0, Landroidx/media3/extractor/text/vobsub/a$b;->a:[I

    .line 65
    iget-object v2, p0, Landroidx/media3/extractor/text/vobsub/a$b;->f:[I

    .line 67
    and-int/lit8 p1, p1, 0xf

    .line 69
    invoke-static {v2, p1}, Landroidx/media3/extractor/text/vobsub/a$b;->e([II)I

    .line 72
    move-result p1

    .line 73
    aput p1, v0, v1

    .line 75
    iput-boolean v3, p0, Landroidx/media3/extractor/text/vobsub/a$b;->e:Z

    .line 77
    return v3
.end method

.method private k(Landroidx/media3/common/util/s0;)Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->a()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x4

    .line 6
    if-ge v0, v1, :cond_0

    .line 8
    const-string p1, "VobsubParser"

    .line 10
    const-string v0, "Incomplete offsets command"

    .line 12
    invoke-static {p1, v0}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    const/4 p1, 0x0

    .line 16
    return p1

    .line 17
    :cond_0
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->c0()I

    .line 20
    move-result v0

    .line 21
    iput v0, p0, Landroidx/media3/extractor/text/vobsub/a$b;->j:I

    .line 23
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->c0()I

    .line 26
    move-result p1

    .line 27
    iput p1, p0, Landroidx/media3/extractor/text/vobsub/a$b;->k:I

    .line 29
    const/4 p1, 0x1

    .line 30
    return p1
.end method

.method private l(Landroidx/media3/common/util/s0;I)Z
    .locals 6
    .annotation runtime Lxc/m;
        value = {
            "this.palette"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->a()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x4

    .line 6
    const/4 v2, 0x0

    .line 7
    if-ge v0, v1, :cond_0

    .line 9
    return v2

    .line 10
    :cond_0
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->g()I

    .line 13
    move-result v0

    .line 14
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->c0()I

    .line 17
    move-result v1

    .line 18
    mul-int/lit16 v1, v1, 0x2710

    .line 20
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->c0()I

    .line 23
    move-result v3

    .line 24
    add-int/2addr v3, p2

    .line 25
    const/4 p2, 0x1

    .line 26
    if-eq v3, v0, :cond_1

    .line 28
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->j()I

    .line 31
    move-result v0

    .line 32
    if-ge v3, v0, :cond_1

    .line 34
    move v2, p2

    .line 35
    :cond_1
    if-eqz v2, :cond_2

    .line 37
    move v0, v3

    .line 38
    goto :goto_0

    .line 39
    :cond_2
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->j()I

    .line 42
    move-result v0

    .line 43
    :goto_0
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->g()I

    .line 46
    move-result v4

    .line 47
    if-ge v4, v0, :cond_3

    .line 49
    if-eqz p2, :cond_3

    .line 51
    int-to-long v4, v1

    .line 52
    invoke-direct {p0, v4, v5, p1}, Landroidx/media3/extractor/text/vobsub/a$b;->g(JLandroidx/media3/common/util/s0;)Z

    .line 55
    move-result p2

    .line 56
    goto :goto_0

    .line 57
    :cond_3
    if-eqz v2, :cond_4

    .line 59
    invoke-virtual {p1, v3}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 62
    :cond_4
    return v2
.end method

.method private n(Landroidx/media3/common/util/r0;ZLandroid/graphics/Rect;[I)V
    .locals 9

    .prologue
    .line 1
    invoke-virtual {p3}, Landroid/graphics/Rect;->width()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p3}, Landroid/graphics/Rect;->height()I

    .line 8
    move-result p3

    .line 9
    xor-int/lit8 p2, p2, 0x1

    .line 11
    mul-int v1, p2, v0

    .line 13
    new-instance v2, Landroidx/media3/extractor/text/vobsub/a$b$a;

    .line 15
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 18
    const/4 v3, 0x0

    .line 19
    :goto_0
    move v4, v3

    .line 20
    :cond_0
    invoke-static {p1, v0, v2}, Landroidx/media3/extractor/text/vobsub/a$b;->o(Landroidx/media3/common/util/r0;ILandroidx/media3/extractor/text/vobsub/a$b$a;)V

    .line 23
    iget v5, v2, Landroidx/media3/extractor/text/vobsub/a$b$a;->b:I

    .line 25
    sub-int v6, v0, v4

    .line 27
    invoke-static {v5, v6}, Ljava/lang/Math;->min(II)I

    .line 30
    move-result v5

    .line 31
    if-lez v5, :cond_1

    .line 33
    add-int v6, v1, v5

    .line 35
    iget-object v7, p0, Landroidx/media3/extractor/text/vobsub/a$b;->a:[I

    .line 37
    iget v8, v2, Landroidx/media3/extractor/text/vobsub/a$b$a;->a:I

    .line 39
    aget v7, v7, v8

    .line 41
    invoke-static {p4, v1, v6, v7}, Ljava/util/Arrays;->fill([IIII)V

    .line 44
    add-int/2addr v4, v5

    .line 45
    move v1, v6

    .line 46
    :cond_1
    if-lt v4, v0, :cond_0

    .line 48
    add-int/lit8 p2, p2, 0x2

    .line 50
    if-lt p2, p3, :cond_2

    .line 52
    return-void

    .line 53
    :cond_2
    mul-int v1, p2, v0

    .line 55
    invoke-virtual {p1}, Landroidx/media3/common/util/r0;->c()V

    .line 58
    goto :goto_0
.end method

.method private static o(Landroidx/media3/common/util/r0;ILandroidx/media3/extractor/text/vobsub/a$b$a;)V
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    move v2, v0

    .line 4
    :goto_0
    const/4 v3, 0x4

    .line 5
    if-ge v2, v1, :cond_1

    .line 7
    const/16 v4, 0x40

    .line 9
    if-gt v1, v4, :cond_1

    .line 11
    invoke-virtual {p0}, Landroidx/media3/common/util/r0;->b()I

    .line 14
    move-result v4

    .line 15
    if-ge v4, v3, :cond_0

    .line 17
    const/4 p0, -0x1

    .line 18
    iput p0, p2, Landroidx/media3/extractor/text/vobsub/a$b$a;->a:I

    .line 20
    iput v0, p2, Landroidx/media3/extractor/text/vobsub/a$b$a;->b:I

    .line 22
    return-void

    .line 23
    :cond_0
    shl-int/lit8 v2, v2, 0x4

    .line 25
    invoke-virtual {p0, v3}, Landroidx/media3/common/util/r0;->h(I)I

    .line 28
    move-result v3

    .line 29
    or-int/2addr v2, v3

    .line 30
    shl-int/lit8 v1, v1, 0x2

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    and-int/lit8 p0, v2, 0x3

    .line 35
    iput p0, p2, Landroidx/media3/extractor/text/vobsub/a$b$a;->a:I

    .line 37
    if-ge v2, v3, :cond_2

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    shr-int/lit8 p1, v2, 0x2

    .line 42
    :goto_1
    iput p1, p2, Landroidx/media3/extractor/text/vobsub/a$b$a;->b:I

    .line 44
    return-void
.end method

.method private p(Landroidx/media3/common/util/s0;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/text/vobsub/a$b;->f:[I

    .line 3
    const-string v1, "VobsubParser"

    .line 5
    if-nez v0, :cond_0

    .line 7
    const-string p1, "Skipping SPU (no palette)"

    .line 9
    invoke-static {v1, p1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    return-void

    .line 13
    :cond_0
    iget-boolean v0, p0, Landroidx/media3/extractor/text/vobsub/a$b;->d:Z

    .line 15
    if-nez v0, :cond_1

    .line 17
    const-string p1, "Skipping SPU (no plane)"

    .line 19
    invoke-static {v1, p1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 22
    return-void

    .line 23
    :cond_1
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->g()I

    .line 26
    move-result v0

    .line 27
    add-int/lit8 v0, v0, -0x2

    .line 29
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->c0()I

    .line 32
    move-result v1

    .line 33
    add-int/2addr v1, v0

    .line 34
    invoke-virtual {p1, v1}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 37
    :cond_2
    invoke-direct {p0, p1, v0}, Landroidx/media3/extractor/text/vobsub/a$b;->l(Landroidx/media3/common/util/s0;I)Z

    .line 40
    move-result v1

    .line 41
    if-nez v1, :cond_2

    .line 43
    return-void
.end method

.method private static r(II)I
    .locals 1

    .prologue
    .line 1
    const v0, 0xffffff

    .line 4
    and-int/2addr p0, v0

    .line 5
    mul-int/lit8 p1, p1, 0x11

    .line 7
    shl-int/lit8 p1, p1, 0x18

    .line 9
    or-int/2addr p0, p1

    .line 10
    return p0
.end method


# virtual methods
.method public d(Landroidx/media3/common/util/s0;)Landroidx/media3/common/text/a;
    .locals 5
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/text/vobsub/a$b;->f:[I

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-boolean v0, p0, Landroidx/media3/extractor/text/vobsub/a$b;->d:Z

    .line 7
    if-eqz v0, :cond_1

    .line 9
    iget-boolean v0, p0, Landroidx/media3/extractor/text/vobsub/a$b;->e:Z

    .line 11
    if-eqz v0, :cond_1

    .line 13
    iget-object v0, p0, Landroidx/media3/extractor/text/vobsub/a$b;->i:Landroid/graphics/Rect;

    .line 15
    if-eqz v0, :cond_1

    .line 17
    iget v1, p0, Landroidx/media3/extractor/text/vobsub/a$b;->j:I

    .line 19
    const/4 v2, -0x1

    .line 20
    if-eq v1, v2, :cond_1

    .line 22
    iget v1, p0, Landroidx/media3/extractor/text/vobsub/a$b;->k:I

    .line 24
    if-eq v1, v2, :cond_1

    .line 26
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 29
    move-result v0

    .line 30
    const/4 v1, 0x2

    .line 31
    if-lt v0, v1, :cond_1

    .line 33
    iget-object v0, p0, Landroidx/media3/extractor/text/vobsub/a$b;->i:Landroid/graphics/Rect;

    .line 35
    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    .line 38
    move-result v0

    .line 39
    if-ge v0, v1, :cond_0

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    iget-object v0, p0, Landroidx/media3/extractor/text/vobsub/a$b;->i:Landroid/graphics/Rect;

    .line 44
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 47
    move-result v1

    .line 48
    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    .line 51
    move-result v2

    .line 52
    mul-int/2addr v2, v1

    .line 53
    new-array v1, v2, [I

    .line 55
    new-instance v2, Landroidx/media3/common/util/r0;

    .line 57
    invoke-direct {v2}, Landroidx/media3/common/util/r0;-><init>()V

    .line 60
    iget v3, p0, Landroidx/media3/extractor/text/vobsub/a$b;->j:I

    .line 62
    invoke-virtual {p1, v3}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 65
    invoke-virtual {v2, p1}, Landroidx/media3/common/util/r0;->n(Landroidx/media3/common/util/s0;)V

    .line 68
    const/4 v3, 0x1

    .line 69
    invoke-direct {p0, v2, v3, v0, v1}, Landroidx/media3/extractor/text/vobsub/a$b;->n(Landroidx/media3/common/util/r0;ZLandroid/graphics/Rect;[I)V

    .line 72
    iget v3, p0, Landroidx/media3/extractor/text/vobsub/a$b;->k:I

    .line 74
    invoke-virtual {p1, v3}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 77
    invoke-virtual {v2, p1}, Landroidx/media3/common/util/r0;->n(Landroidx/media3/common/util/s0;)V

    .line 80
    const/4 p1, 0x0

    .line 81
    invoke-direct {p0, v2, p1, v0, v1}, Landroidx/media3/extractor/text/vobsub/a$b;->n(Landroidx/media3/common/util/r0;ZLandroid/graphics/Rect;[I)V

    .line 84
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 87
    move-result v2

    .line 88
    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    .line 91
    move-result v3

    .line 92
    sget-object v4, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 94
    invoke-static {v1, v2, v3, v4}, Landroid/graphics/Bitmap;->createBitmap([IIILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 97
    move-result-object v1

    .line 98
    new-instance v2, Landroidx/media3/common/text/a$c;

    .line 100
    invoke-direct {v2}, Landroidx/media3/common/text/a$c;-><init>()V

    .line 103
    invoke-virtual {v2, v1}, Landroidx/media3/common/text/a$c;->s(Landroid/graphics/Bitmap;)Landroidx/media3/common/text/a$c;

    .line 106
    iget v1, v0, Landroid/graphics/Rect;->left:I

    .line 108
    int-to-float v1, v1

    .line 109
    iget v3, p0, Landroidx/media3/extractor/text/vobsub/a$b;->g:I

    .line 111
    int-to-float v3, v3

    .line 112
    div-float/2addr v1, v3

    .line 113
    invoke-virtual {v2, v1}, Landroidx/media3/common/text/a$c;->x(F)Landroidx/media3/common/text/a$c;

    .line 116
    invoke-virtual {v2, p1}, Landroidx/media3/common/text/a$c;->y(I)Landroidx/media3/common/text/a$c;

    .line 119
    iget v1, v0, Landroid/graphics/Rect;->top:I

    .line 121
    int-to-float v1, v1

    .line 122
    iget v3, p0, Landroidx/media3/extractor/text/vobsub/a$b;->h:I

    .line 124
    int-to-float v3, v3

    .line 125
    div-float/2addr v1, v3

    .line 126
    invoke-virtual {v2, v1, p1}, Landroidx/media3/common/text/a$c;->u(FI)Landroidx/media3/common/text/a$c;

    .line 129
    invoke-virtual {v2, p1}, Landroidx/media3/common/text/a$c;->v(I)Landroidx/media3/common/text/a$c;

    .line 132
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 135
    move-result p1

    .line 136
    int-to-float p1, p1

    .line 137
    iget v1, p0, Landroidx/media3/extractor/text/vobsub/a$b;->g:I

    .line 139
    int-to-float v1, v1

    .line 140
    div-float/2addr p1, v1

    .line 141
    invoke-virtual {v2, p1}, Landroidx/media3/common/text/a$c;->A(F)Landroidx/media3/common/text/a$c;

    .line 144
    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    .line 147
    move-result p1

    .line 148
    int-to-float p1, p1

    .line 149
    iget v0, p0, Landroidx/media3/extractor/text/vobsub/a$b;->h:I

    .line 151
    int-to-float v0, v0

    .line 152
    div-float/2addr p1, v0

    .line 153
    invoke-virtual {v2, p1}, Landroidx/media3/common/text/a$c;->t(F)Landroidx/media3/common/text/a$c;

    .line 156
    invoke-virtual {v2}, Landroidx/media3/common/text/a$c;->a()Landroidx/media3/common/text/a;

    .line 159
    move-result-object p1

    .line 160
    return-object p1

    .line 161
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 162
    return-object p1
.end method

.method public m(Ljava/lang/String;)V
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    const-string v0, "\\r?\\n"

    .line 7
    invoke-static {p1, v0}, Landroidx/media3/common/util/r1;->z2(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 10
    move-result-object p1

    .line 11
    array-length v0, p1

    .line 12
    const/4 v1, 0x0

    .line 13
    move v2, v1

    .line 14
    :goto_0
    if-ge v2, v0, :cond_3

    .line 16
    aget-object v3, p1, v2

    .line 18
    const-string v4, "palette: "

    .line 20
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 23
    move-result v4

    .line 24
    const/4 v5, -0x1

    .line 25
    if-eqz v4, :cond_0

    .line 27
    const/16 v4, 0x9

    .line 29
    invoke-virtual {v3, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 32
    move-result-object v3

    .line 33
    const-string v4, ","

    .line 35
    invoke-virtual {v3, v4, v5}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 38
    move-result-object v3

    .line 39
    array-length v4, v3

    .line 40
    new-array v4, v4, [I

    .line 42
    iput-object v4, p0, Landroidx/media3/extractor/text/vobsub/a$b;->f:[I

    .line 44
    move v4, v1

    .line 45
    :goto_1
    array-length v5, v3

    .line 46
    if-ge v4, v5, :cond_2

    .line 48
    iget-object v5, p0, Landroidx/media3/extractor/text/vobsub/a$b;->f:[I

    .line 50
    aget-object v6, v3, v4

    .line 52
    invoke-virtual {v6}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 55
    move-result-object v6

    .line 56
    invoke-static {v6}, Landroidx/media3/extractor/text/vobsub/a$b;->f(Ljava/lang/String;)I

    .line 59
    move-result v6

    .line 60
    aput v6, v5, v4

    .line 62
    add-int/lit8 v4, v4, 0x1

    .line 64
    goto :goto_1

    .line 65
    :cond_0
    const-string v4, "size: "

    .line 67
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 70
    move-result v4

    .line 71
    if-eqz v4, :cond_2

    .line 73
    const/4 v4, 0x6

    .line 74
    invoke-virtual {v3, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 77
    move-result-object v4

    .line 78
    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 81
    move-result-object v4

    .line 82
    const-string v6, "x"

    .line 84
    invoke-virtual {v4, v6, v5}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 87
    move-result-object v4

    .line 88
    array-length v5, v4

    .line 89
    const/4 v6, 0x2

    .line 90
    const-string v7, "VobsubParser"

    .line 92
    if-eq v5, v6, :cond_1

    .line 94
    new-instance v4, Ljava/lang/StringBuilder;

    .line 96
    const-string v5, "Ignoring malformed IDX size line: \'"

    .line 98
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 101
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    const-string v3, "\'"

    .line 106
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 112
    move-result-object v3

    .line 113
    invoke-static {v7, v3}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 116
    goto :goto_2

    .line 117
    :cond_1
    :try_start_0
    aget-object v3, v4, v1

    .line 119
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 122
    move-result v3

    .line 123
    iput v3, p0, Landroidx/media3/extractor/text/vobsub/a$b;->g:I

    .line 125
    const/4 v3, 0x1

    .line 126
    aget-object v4, v4, v3

    .line 128
    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 131
    move-result v4

    .line 132
    iput v4, p0, Landroidx/media3/extractor/text/vobsub/a$b;->h:I

    .line 134
    iput-boolean v3, p0, Landroidx/media3/extractor/text/vobsub/a$b;->d:Z
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 136
    goto :goto_2

    .line 137
    :catch_0
    move-exception v3

    .line 138
    const-string v4, "Parsing IDX failed"

    .line 140
    invoke-static {v7, v4, v3}, Landroidx/media3/common/util/c0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 143
    :cond_2
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 145
    goto/16 :goto_0

    .line 147
    :cond_3
    return-void
.end method

.method public q()V
    .locals 2

    .prologue
    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    iput-wide v0, p0, Landroidx/media3/extractor/text/vobsub/a$b;->b:J

    .line 8
    iput-wide v0, p0, Landroidx/media3/extractor/text/vobsub/a$b;->c:J

    .line 10
    const/4 v0, 0x0

    .line 11
    iput-boolean v0, p0, Landroidx/media3/extractor/text/vobsub/a$b;->e:Z

    .line 13
    const/4 v0, 0x0

    .line 14
    iput-object v0, p0, Landroidx/media3/extractor/text/vobsub/a$b;->i:Landroid/graphics/Rect;

    .line 16
    const/4 v0, -0x1

    .line 17
    iput v0, p0, Landroidx/media3/extractor/text/vobsub/a$b;->j:I

    .line 19
    iput v0, p0, Landroidx/media3/extractor/text/vobsub/a$b;->k:I

    .line 21
    return-void
.end method
