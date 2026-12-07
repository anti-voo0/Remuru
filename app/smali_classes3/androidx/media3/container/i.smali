.class public final Landroidx/media3/container/i;
.super Ljava/lang/Object;
.source "ObuParser.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/container/i$d;,
        Landroidx/media3/container/i$c;,
        Landroidx/media3/container/i$b;,
        Landroidx/media3/container/i$e;
    }
.end annotation


# static fields
.field public static final a:I = 0x1

.field public static final b:I = 0x2

.field public static final c:I = 0x3

.field public static final d:I = 0x5

.field public static final e:I = 0x6

.field public static final f:I = 0xf


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method static synthetic a(Landroidx/media3/common/util/r0;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/container/i;->d(Landroidx/media3/common/util/r0;)V

    .line 4
    return-void
.end method

.method static synthetic b(Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/container/i$c;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/container/i;->f(Z)V

    .line 4
    return-void
.end method

.method private static c(Ljava/nio/ByteBuffer;)I
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    const/16 v2, 0x8

    .line 5
    if-ge v0, v2, :cond_1

    .line 7
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->get()B

    .line 10
    move-result v2

    .line 11
    and-int/lit8 v3, v2, 0x7f

    .line 13
    mul-int/lit8 v4, v0, 0x7

    .line 15
    shl-int/2addr v3, v4

    .line 16
    or-int/2addr v1, v3

    .line 17
    and-int/lit16 v2, v2, 0x80

    .line 19
    if-nez v2, :cond_0

    .line 21
    return v1

    .line 22
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return v1
.end method

.method private static d(Landroidx/media3/common/util/r0;)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-virtual {p0}, Landroidx/media3/common/util/r0;->g()Z

    .line 5
    move-result v1

    .line 6
    if-eqz v1, :cond_1

    .line 8
    const/16 v1, 0x20

    .line 10
    if-ge v0, v1, :cond_0

    .line 12
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/r0;->s(I)V

    .line 15
    :cond_0
    return-void

    .line 16
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 18
    goto :goto_0
.end method

.method public static e(Ljava/nio/ByteBuffer;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/nio/ByteBuffer;",
            ")",
            "Ljava/util/List<",
            "Landroidx/media3/container/i$d;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->asReadOnlyBuffer()Ljava/nio/ByteBuffer;

    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    :goto_0
    invoke-virtual {p0}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_3

    .line 16
    :try_start_0
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->get()B

    .line 19
    move-result v1

    .line 20
    shr-int/lit8 v2, v1, 0x3

    .line 22
    and-int/lit8 v2, v2, 0xf

    .line 24
    shr-int/lit8 v3, v1, 0x2

    .line 26
    and-int/lit8 v3, v3, 0x1

    .line 28
    if-eqz v3, :cond_0

    .line 30
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->get()B

    .line 33
    :cond_0
    shr-int/lit8 v1, v1, 0x1

    .line 35
    and-int/lit8 v1, v1, 0x1

    .line 37
    if-eqz v1, :cond_1

    .line 39
    invoke-static {p0}, Landroidx/media3/container/i;->c(Ljava/nio/ByteBuffer;)I

    .line 42
    move-result v1

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    invoke-virtual {p0}, Ljava/nio/Buffer;->remaining()I

    .line 47
    move-result v1
    :try_end_0
    .catch Ljava/nio/BufferUnderflowException; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    :goto_1
    invoke-virtual {p0}, Ljava/nio/Buffer;->position()I

    .line 51
    move-result v3

    .line 52
    add-int/2addr v3, v1

    .line 53
    invoke-virtual {p0}, Ljava/nio/Buffer;->limit()I

    .line 56
    move-result v4

    .line 57
    if-le v3, v4, :cond_2

    .line 59
    goto :goto_2

    .line 60
    :cond_2
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->duplicate()Ljava/nio/ByteBuffer;

    .line 63
    move-result-object v3

    .line 64
    invoke-virtual {p0}, Ljava/nio/Buffer;->position()I

    .line 67
    move-result v4

    .line 68
    add-int/2addr v4, v1

    .line 69
    invoke-virtual {v3, v4}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 72
    new-instance v4, Landroidx/media3/container/i$d;

    .line 74
    const/4 v5, 0x0

    .line 75
    invoke-direct {v4, v2, v3, v5}, Landroidx/media3/container/i$d;-><init>(ILjava/nio/ByteBuffer;Landroidx/media3/container/i$a;)V

    .line 78
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 81
    invoke-virtual {p0}, Ljava/nio/Buffer;->position()I

    .line 84
    move-result v2

    .line 85
    add-int/2addr v2, v1

    .line 86
    invoke-virtual {p0, v2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 89
    goto :goto_0

    .line 90
    :catch_0
    :cond_3
    :goto_2
    return-object v0
.end method

.method private static f(Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/container/i$c;
        }
    .end annotation

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    return-void

    .line 4
    :cond_0
    new-instance p0, Landroidx/media3/container/i$c;

    .line 6
    invoke-direct {p0}, Ljava/lang/Exception;-><init>()V

    .line 9
    throw p0
.end method
