.class public final Landroidx/media3/common/util/s0;
.super Ljava/lang/Object;
.source "ParsableByteArray.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation runtime Ly5/b;
.end annotation


# static fields
.field public static final d:I = 0x110000

.field private static final e:[C

.field private static final f:[C

.field private static final g:Lcom/google/common/collect/y6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/y6<",
            "Ljava/nio/charset/Charset;",
            ">;"
        }
    .end annotation
.end field

.field private static final h:Ljava/util/concurrent/atomic/AtomicBoolean;


# instance fields
.field private a:[B

.field private b:I

.field private c:I


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [C

    .line 4
    fill-array-data v0, :array_0

    .line 7
    sput-object v0, Landroidx/media3/common/util/s0;->e:[C

    .line 9
    const/4 v0, 0x1

    .line 10
    new-array v0, v0, [C

    .line 12
    const/16 v1, 0xa

    .line 14
    const/4 v2, 0x0

    .line 15
    aput-char v1, v0, v2

    .line 17
    sput-object v0, Landroidx/media3/common/util/s0;->f:[C

    .line 19
    sget-object v0, Ljava/nio/charset/StandardCharsets;->US_ASCII:Ljava/nio/charset/Charset;

    .line 21
    sget-object v1, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 23
    sget-object v2, Ljava/nio/charset/StandardCharsets;->UTF_16:Ljava/nio/charset/Charset;

    .line 25
    sget-object v3, Ljava/nio/charset/StandardCharsets;->UTF_16BE:Ljava/nio/charset/Charset;

    .line 27
    sget-object v4, Ljava/nio/charset/StandardCharsets;->UTF_16LE:Ljava/nio/charset/Charset;

    .line 29
    invoke-static {v0, v1, v2, v3, v4}, Lcom/google/common/collect/y6;->T(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/y6;

    .line 32
    move-result-object v0

    .line 33
    sput-object v0, Landroidx/media3/common/util/s0;->g:Lcom/google/common/collect/y6;

    .line 35
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 37
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    .line 40
    sput-object v0, Landroidx/media3/common/util/s0;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 42
    return-void

    .line 4
    :array_0
    .array-data 2
        0xds
        0xas
    .end array-data
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget-object v0, Landroidx/media3/common/util/r1;->f:[B

    iput-object v0, p0, Landroidx/media3/common/util/s0;->a:[B

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    .prologue
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-array v0, p1, [B

    iput-object v0, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 5
    iput p1, p0, Landroidx/media3/common/util/s0;->c:I

    return-void
.end method

.method public constructor <init>([B)V
    .locals 0

    .prologue
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    iput-object p1, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 8
    array-length p1, p1

    iput p1, p0, Landroidx/media3/common/util/s0;->c:I

    return-void
.end method

.method public constructor <init>([BI)V
    .locals 0

    .prologue
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    iput-object p1, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 11
    iput p2, p0, Landroidx/media3/common/util/s0;->c:I

    return-void
.end method

.method private static c(IIII)I
    .locals 2

    .prologue
    .line 1
    and-int/lit8 p0, p0, 0x7

    .line 3
    shl-int/lit8 p0, p0, 0x2

    .line 5
    and-int/lit8 v0, p1, 0x30

    .line 7
    shr-int/lit8 v0, v0, 0x4

    .line 9
    or-int/2addr p0, v0

    .line 10
    int-to-long v0, p0

    .line 11
    invoke-static {v0, v1}, Lcom/google/common/primitives/u;->a(J)B

    .line 14
    move-result p0

    .line 15
    int-to-byte p1, p1

    .line 16
    and-int/lit8 p1, p1, 0xf

    .line 18
    shl-int/lit8 p1, p1, 0x4

    .line 20
    int-to-byte p2, p2

    .line 21
    and-int/lit8 v0, p2, 0x3c

    .line 23
    shr-int/lit8 v0, v0, 0x2

    .line 25
    or-int/2addr p1, v0

    .line 26
    int-to-long v0, p1

    .line 27
    invoke-static {v0, v1}, Lcom/google/common/primitives/u;->a(J)B

    .line 30
    move-result p1

    .line 31
    and-int/lit8 p2, p2, 0x3

    .line 33
    shl-int/lit8 p2, p2, 0x6

    .line 35
    int-to-byte p3, p3

    .line 36
    and-int/lit8 p3, p3, 0x3f

    .line 38
    or-int/2addr p2, p3

    .line 39
    int-to-long p2, p2

    .line 40
    invoke-static {p2, p3}, Lcom/google/common/primitives/u;->a(J)B

    .line 43
    move-result p2

    .line 44
    const/4 p3, 0x0

    .line 45
    invoke-static {p3, p0, p1, p2}, Lcom/google/common/primitives/l;->l(BBBB)I

    .line 48
    move-result p0

    .line 49
    return p0
.end method

.method private e(Ljava/nio/charset/Charset;)I
    .locals 4

    .prologue
    .line 1
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 3
    invoke-virtual {p1, v0}, Ljava/nio/charset/Charset;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_3

    .line 9
    sget-object v0, Ljava/nio/charset/StandardCharsets;->US_ASCII:Ljava/nio/charset/Charset;

    .line 11
    invoke-virtual {p1, v0}, Ljava/nio/charset/Charset;->equals(Ljava/lang/Object;)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_16:Ljava/nio/charset/Charset;

    .line 20
    invoke-virtual {p1, v0}, Ljava/nio/charset/Charset;->equals(Ljava/lang/Object;)Z

    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_2

    .line 26
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_16LE:Ljava/nio/charset/Charset;

    .line 28
    invoke-virtual {p1, v0}, Ljava/nio/charset/Charset;->equals(Ljava/lang/Object;)Z

    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_2

    .line 34
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_16BE:Ljava/nio/charset/Charset;

    .line 36
    invoke-virtual {p1, v0}, Ljava/nio/charset/Charset;->equals(Ljava/lang/Object;)Z

    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_1

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 45
    new-instance v1, Ljava/lang/StringBuilder;

    .line 47
    const-string v2, "Unsupported charset: "

    .line 49
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 52
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 55
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    move-result-object p1

    .line 59
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 62
    throw v0

    .line 63
    :cond_2
    :goto_0
    const/4 v0, 0x2

    .line 64
    goto :goto_2

    .line 65
    :cond_3
    :goto_1
    const/4 v0, 0x1

    .line 66
    :goto_2
    iget v1, p0, Landroidx/media3/common/util/s0;->b:I

    .line 68
    :goto_3
    iget v2, p0, Landroidx/media3/common/util/s0;->c:I

    .line 70
    add-int/lit8 v3, v0, -0x1

    .line 72
    sub-int v3, v2, v3

    .line 74
    if-ge v1, v3, :cond_9

    .line 76
    sget-object v2, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 78
    invoke-virtual {p1, v2}, Ljava/nio/charset/Charset;->equals(Ljava/lang/Object;)Z

    .line 81
    move-result v2

    .line 82
    if-nez v2, :cond_4

    .line 84
    sget-object v2, Ljava/nio/charset/StandardCharsets;->US_ASCII:Ljava/nio/charset/Charset;

    .line 86
    invoke-virtual {p1, v2}, Ljava/nio/charset/Charset;->equals(Ljava/lang/Object;)Z

    .line 89
    move-result v2

    .line 90
    if-eqz v2, :cond_5

    .line 92
    :cond_4
    iget-object v2, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 94
    aget-byte v2, v2, v1

    .line 96
    invoke-static {v2}, Landroidx/media3/common/util/r1;->r1(I)Z

    .line 99
    move-result v2

    .line 100
    if-eqz v2, :cond_5

    .line 102
    goto :goto_4

    .line 103
    :cond_5
    sget-object v2, Ljava/nio/charset/StandardCharsets;->UTF_16:Ljava/nio/charset/Charset;

    .line 105
    invoke-virtual {p1, v2}, Ljava/nio/charset/Charset;->equals(Ljava/lang/Object;)Z

    .line 108
    move-result v2

    .line 109
    if-nez v2, :cond_6

    .line 111
    sget-object v2, Ljava/nio/charset/StandardCharsets;->UTF_16BE:Ljava/nio/charset/Charset;

    .line 113
    invoke-virtual {p1, v2}, Ljava/nio/charset/Charset;->equals(Ljava/lang/Object;)Z

    .line 116
    move-result v2

    .line 117
    if-eqz v2, :cond_7

    .line 119
    :cond_6
    iget-object v2, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 121
    aget-byte v3, v2, v1

    .line 123
    if-nez v3, :cond_7

    .line 125
    add-int/lit8 v3, v1, 0x1

    .line 127
    aget-byte v2, v2, v3

    .line 129
    invoke-static {v2}, Landroidx/media3/common/util/r1;->r1(I)Z

    .line 132
    move-result v2

    .line 133
    if-eqz v2, :cond_7

    .line 135
    goto :goto_4

    .line 136
    :cond_7
    sget-object v2, Ljava/nio/charset/StandardCharsets;->UTF_16LE:Ljava/nio/charset/Charset;

    .line 138
    invoke-virtual {p1, v2}, Ljava/nio/charset/Charset;->equals(Ljava/lang/Object;)Z

    .line 141
    move-result v2

    .line 142
    if-eqz v2, :cond_8

    .line 144
    iget-object v2, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 146
    add-int/lit8 v3, v1, 0x1

    .line 148
    aget-byte v3, v2, v3

    .line 150
    if-nez v3, :cond_8

    .line 152
    aget-byte v2, v2, v1

    .line 154
    invoke-static {v2}, Landroidx/media3/common/util/r1;->r1(I)Z

    .line 157
    move-result v2

    .line 158
    if-eqz v2, :cond_8

    .line 160
    :goto_4
    return v1

    .line 161
    :cond_8
    add-int/2addr v1, v0

    .line 162
    goto :goto_3

    .line 163
    :cond_9
    return v2
.end method

.method private static h(Ljava/nio/charset/Charset;)I
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/common/util/s0;->g:Lcom/google/common/collect/y6;

    .line 3
    invoke-virtual {v0, p0}, Lcom/google/common/collect/g6;->contains(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    const-string v1, "Unsupported charset: %s"

    .line 9
    invoke-static {v0, v1, p0}, Lcom/google/common/base/j0;->u(ZLjava/lang/String;Ljava/lang/Object;)V

    .line 12
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 14
    invoke-virtual {p0, v0}, Ljava/nio/charset/Charset;->equals(Ljava/lang/Object;)Z

    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_1

    .line 20
    sget-object v0, Ljava/nio/charset/StandardCharsets;->US_ASCII:Ljava/nio/charset/Charset;

    .line 22
    invoke-virtual {p0, v0}, Ljava/nio/charset/Charset;->equals(Ljava/lang/Object;)Z

    .line 25
    move-result p0

    .line 26
    if-eqz p0, :cond_0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 p0, 0x2

    .line 30
    return p0

    .line 31
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 32
    return p0
.end method

.method private static i(B)Z
    .locals 1

    .prologue
    .line 1
    and-int/lit16 p0, p0, 0xc0

    .line 3
    const/16 v0, 0x80

    .line 5
    if-ne p0, v0, :cond_0

    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method private k(I)V
    .locals 3

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/common/util/s0;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 9
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->a()I

    .line 12
    move-result v0

    .line 13
    if-lt v0, p1, :cond_0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 18
    const-string v1, "bytesNeeded= "

    .line 20
    const-string v2, ", bytesLeft="

    .line 22
    invoke-static {v1, p1, v2}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->a()I

    .line 29
    move-result v1

    .line 30
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 33
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    move-result-object p1

    .line 37
    invoke-direct {v0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 40
    throw v0

    .line 41
    :cond_1
    :goto_0
    return-void
.end method

.method public static k0(Z)V
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/common/util/s0;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 6
    return-void
.end method

.method private m(Ljava/nio/ByteOrder;I)C
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Landroidx/media3/common/util/s0;->k(I)V

    .line 5
    sget-object v0, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    .line 7
    if-ne p1, v0, :cond_0

    .line 9
    iget-object p1, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 11
    iget v0, p0, Landroidx/media3/common/util/s0;->b:I

    .line 13
    add-int v1, v0, p2

    .line 15
    aget-byte v1, p1, v1

    .line 17
    add-int/2addr v0, p2

    .line 18
    add-int/lit8 v0, v0, 0x1

    .line 20
    aget-byte p1, p1, v0

    .line 22
    invoke-static {v1, p1}, Lcom/google/common/primitives/c;->l(BB)C

    .line 25
    move-result p1

    .line 26
    return p1

    .line 27
    :cond_0
    iget-object p1, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 29
    iget v0, p0, Landroidx/media3/common/util/s0;->b:I

    .line 31
    add-int v1, v0, p2

    .line 33
    add-int/lit8 v1, v1, 0x1

    .line 35
    aget-byte v1, p1, v1

    .line 37
    add-int/2addr v0, p2

    .line 38
    aget-byte p1, p1, v0

    .line 40
    invoke-static {v1, p1}, Lcom/google/common/primitives/c;->l(BB)C

    .line 43
    move-result p1

    .line 44
    return p1
.end method

.method private n0(Ljava/nio/charset/Charset;)V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/common/util/s0;->e:[C

    .line 3
    invoke-direct {p0, p1, v0}, Landroidx/media3/common/util/s0;->x(Ljava/nio/charset/Charset;[C)C

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0xd

    .line 9
    if-ne v0, v1, :cond_0

    .line 11
    sget-object v0, Landroidx/media3/common/util/s0;->f:[C

    .line 13
    invoke-direct {p0, p1, v0}, Landroidx/media3/common/util/s0;->x(Ljava/nio/charset/Charset;[C)C

    .line 16
    :cond_0
    return-void
.end method

.method private p(Ljava/nio/charset/Charset;)I
    .locals 6

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/common/util/s0;->g:Lcom/google/common/collect/y6;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/common/collect/g6;->contains(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    const-string v1, "Unsupported charset: %s"

    .line 9
    invoke-static {v0, v1, p1}, Lcom/google/common/base/j0;->u(ZLjava/lang/String;Ljava/lang/Object;)V

    .line 12
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->a()I

    .line 15
    move-result v0

    .line 16
    invoke-static {p1}, Landroidx/media3/common/util/s0;->h(Ljava/nio/charset/Charset;)I

    .line 19
    move-result v1

    .line 20
    if-lt v0, v1, :cond_9

    .line 22
    sget-object v0, Ljava/nio/charset/StandardCharsets;->US_ASCII:Ljava/nio/charset/Charset;

    .line 24
    invoke-virtual {p1, v0}, Ljava/nio/charset/Charset;->equals(Ljava/lang/Object;)Z

    .line 27
    move-result v0

    .line 28
    const/4 v1, 0x1

    .line 29
    const/4 v2, 0x0

    .line 30
    if-eqz v0, :cond_1

    .line 32
    iget-object p1, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 34
    iget v0, p0, Landroidx/media3/common/util/s0;->b:I

    .line 36
    aget-byte p1, p1, v0

    .line 38
    and-int/lit16 v0, p1, 0x80

    .line 40
    if-eqz v0, :cond_0

    .line 42
    return v2

    .line 43
    :cond_0
    and-int/lit16 p1, p1, 0xff

    .line 45
    goto/16 :goto_2

    .line 47
    :cond_1
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 49
    invoke-virtual {p1, v0}, Ljava/nio/charset/Charset;->equals(Ljava/lang/Object;)Z

    .line 52
    move-result v0

    .line 53
    const/4 v3, 0x4

    .line 54
    const/4 v4, 0x2

    .line 55
    if-eqz v0, :cond_6

    .line 57
    invoke-direct {p0}, Landroidx/media3/common/util/s0;->t()B

    .line 60
    move-result p1

    .line 61
    if-eq p1, v1, :cond_5

    .line 63
    if-eq p1, v4, :cond_4

    .line 65
    const/4 v0, 0x3

    .line 66
    if-eq p1, v0, :cond_3

    .line 68
    if-eq p1, v3, :cond_2

    .line 70
    return v2

    .line 71
    :cond_2
    iget-object v1, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 73
    iget v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 75
    aget-byte v3, v1, v2

    .line 77
    add-int/lit8 v4, v2, 0x1

    .line 79
    aget-byte v4, v1, v4

    .line 81
    add-int/lit8 v5, v2, 0x2

    .line 83
    aget-byte v5, v1, v5

    .line 85
    add-int/2addr v2, v0

    .line 86
    aget-byte v0, v1, v2

    .line 88
    invoke-static {v3, v4, v5, v0}, Landroidx/media3/common/util/s0;->c(IIII)I

    .line 91
    move-result v0

    .line 92
    :goto_0
    move v1, p1

    .line 93
    move p1, v0

    .line 94
    goto :goto_2

    .line 95
    :cond_3
    iget-object v0, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 97
    iget v1, p0, Landroidx/media3/common/util/s0;->b:I

    .line 99
    aget-byte v3, v0, v1

    .line 101
    and-int/lit8 v3, v3, 0xf

    .line 103
    add-int/lit8 v5, v1, 0x1

    .line 105
    aget-byte v5, v0, v5

    .line 107
    add-int/2addr v1, v4

    .line 108
    aget-byte v0, v0, v1

    .line 110
    invoke-static {v2, v3, v5, v0}, Landroidx/media3/common/util/s0;->c(IIII)I

    .line 113
    move-result v0

    .line 114
    goto :goto_0

    .line 115
    :cond_4
    iget-object v0, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 117
    iget v3, p0, Landroidx/media3/common/util/s0;->b:I

    .line 119
    aget-byte v4, v0, v3

    .line 121
    add-int/2addr v3, v1

    .line 122
    aget-byte v0, v0, v3

    .line 124
    invoke-static {v2, v2, v4, v0}, Landroidx/media3/common/util/s0;->c(IIII)I

    .line 127
    move-result v0

    .line 128
    goto :goto_0

    .line 129
    :cond_5
    iget-object v0, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 131
    iget v1, p0, Landroidx/media3/common/util/s0;->b:I

    .line 133
    aget-byte v0, v0, v1

    .line 135
    and-int/lit16 v0, v0, 0xff

    .line 137
    goto :goto_0

    .line 138
    :cond_6
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_16LE:Ljava/nio/charset/Charset;

    .line 140
    invoke-virtual {p1, v0}, Ljava/nio/charset/Charset;->equals(Ljava/lang/Object;)Z

    .line 143
    move-result p1

    .line 144
    if-eqz p1, :cond_7

    .line 146
    sget-object p1, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 148
    goto :goto_1

    .line 149
    :cond_7
    sget-object p1, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    .line 151
    :goto_1
    invoke-direct {p0, p1, v2}, Landroidx/media3/common/util/s0;->m(Ljava/nio/ByteOrder;I)C

    .line 154
    move-result v0

    .line 155
    invoke-static {v0}, Ljava/lang/Character;->isHighSurrogate(C)Z

    .line 158
    move-result v1

    .line 159
    if-eqz v1, :cond_8

    .line 161
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->a()I

    .line 164
    move-result v1

    .line 165
    if-lt v1, v3, :cond_8

    .line 167
    invoke-direct {p0, p1, v4}, Landroidx/media3/common/util/s0;->m(Ljava/nio/ByteOrder;I)C

    .line 170
    move-result p1

    .line 171
    invoke-static {v0, p1}, Ljava/lang/Character;->toCodePoint(CC)I

    .line 174
    move-result p1

    .line 175
    move v1, v3

    .line 176
    goto :goto_2

    .line 177
    :cond_8
    move p1, v0

    .line 178
    move v1, v4

    .line 179
    :goto_2
    shl-int/lit8 p1, p1, 0x8

    .line 181
    or-int/2addr p1, v1

    .line 182
    return p1

    .line 183
    :cond_9
    new-instance p1, Ljava/lang/IndexOutOfBoundsException;

    .line 185
    new-instance v0, Ljava/lang/StringBuilder;

    .line 187
    const-string v1, "position="

    .line 189
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 192
    iget v1, p0, Landroidx/media3/common/util/s0;->b:I

    .line 194
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 197
    const-string v1, ", limit="

    .line 199
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 202
    iget v1, p0, Landroidx/media3/common/util/s0;->c:I

    .line 204
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 207
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 210
    move-result-object v0

    .line 211
    invoke-direct {p1, v0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 214
    throw p1
.end method

.method private t()B
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 3
    iget v1, p0, Landroidx/media3/common/util/s0;->b:I

    .line 5
    aget-byte v0, v0, v1

    .line 7
    and-int/lit16 v1, v0, 0x80

    .line 9
    const/4 v2, 0x1

    .line 10
    if-nez v1, :cond_0

    .line 12
    return v2

    .line 13
    :cond_0
    const/16 v1, 0xe0

    .line 15
    and-int/2addr v0, v1

    .line 16
    const/16 v3, 0xc0

    .line 18
    const/4 v4, 0x2

    .line 19
    if-ne v0, v3, :cond_1

    .line 21
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->a()I

    .line 24
    move-result v0

    .line 25
    if-lt v0, v4, :cond_1

    .line 27
    iget-object v0, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 29
    iget v3, p0, Landroidx/media3/common/util/s0;->b:I

    .line 31
    add-int/2addr v3, v2

    .line 32
    aget-byte v0, v0, v3

    .line 34
    invoke-static {v0}, Landroidx/media3/common/util/s0;->i(B)Z

    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_1

    .line 40
    return v4

    .line 41
    :cond_1
    iget-object v0, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 43
    iget v3, p0, Landroidx/media3/common/util/s0;->b:I

    .line 45
    aget-byte v0, v0, v3

    .line 47
    const/16 v3, 0xf0

    .line 49
    and-int/2addr v0, v3

    .line 50
    const/4 v5, 0x3

    .line 51
    if-ne v0, v1, :cond_2

    .line 53
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->a()I

    .line 56
    move-result v0

    .line 57
    if-lt v0, v5, :cond_2

    .line 59
    iget-object v0, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 61
    iget v1, p0, Landroidx/media3/common/util/s0;->b:I

    .line 63
    add-int/2addr v1, v2

    .line 64
    aget-byte v0, v0, v1

    .line 66
    invoke-static {v0}, Landroidx/media3/common/util/s0;->i(B)Z

    .line 69
    move-result v0

    .line 70
    if-eqz v0, :cond_2

    .line 72
    iget-object v0, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 74
    iget v1, p0, Landroidx/media3/common/util/s0;->b:I

    .line 76
    add-int/2addr v1, v4

    .line 77
    aget-byte v0, v0, v1

    .line 79
    invoke-static {v0}, Landroidx/media3/common/util/s0;->i(B)Z

    .line 82
    move-result v0

    .line 83
    if-eqz v0, :cond_2

    .line 85
    return v5

    .line 86
    :cond_2
    iget-object v0, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 88
    iget v1, p0, Landroidx/media3/common/util/s0;->b:I

    .line 90
    aget-byte v0, v0, v1

    .line 92
    and-int/lit16 v0, v0, 0xf8

    .line 94
    if-ne v0, v3, :cond_3

    .line 96
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->a()I

    .line 99
    move-result v0

    .line 100
    const/4 v1, 0x4

    .line 101
    if-lt v0, v1, :cond_3

    .line 103
    iget-object v0, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 105
    iget v3, p0, Landroidx/media3/common/util/s0;->b:I

    .line 107
    add-int/2addr v3, v2

    .line 108
    aget-byte v0, v0, v3

    .line 110
    invoke-static {v0}, Landroidx/media3/common/util/s0;->i(B)Z

    .line 113
    move-result v0

    .line 114
    if-eqz v0, :cond_3

    .line 116
    iget-object v0, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 118
    iget v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 120
    add-int/2addr v2, v4

    .line 121
    aget-byte v0, v0, v2

    .line 123
    invoke-static {v0}, Landroidx/media3/common/util/s0;->i(B)Z

    .line 126
    move-result v0

    .line 127
    if-eqz v0, :cond_3

    .line 129
    iget-object v0, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 131
    iget v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 133
    add-int/2addr v2, v5

    .line 134
    aget-byte v0, v0, v2

    .line 136
    invoke-static {v0}, Landroidx/media3/common/util/s0;->i(B)Z

    .line 139
    move-result v0

    .line 140
    if-eqz v0, :cond_3

    .line 142
    return v1

    .line 143
    :cond_3
    const/4 v0, 0x0

    .line 144
    return v0
.end method

.method private x(Ljava/nio/charset/Charset;[C)C
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->a()I

    .line 4
    move-result v0

    .line 5
    invoke-static {p1}, Landroidx/media3/common/util/s0;->h(Ljava/nio/charset/Charset;)I

    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-ge v0, v1, :cond_0

    .line 12
    return v2

    .line 13
    :cond_0
    invoke-direct {p0, p1}, Landroidx/media3/common/util/s0;->p(Ljava/nio/charset/Charset;)I

    .line 16
    move-result p1

    .line 17
    if-nez p1, :cond_1

    .line 19
    return v2

    .line 20
    :cond_1
    ushr-int/lit8 v0, p1, 0x8

    .line 22
    int-to-long v0, v0

    .line 23
    invoke-static {v0, v1}, Lcom/google/common/primitives/w;->a(J)I

    .line 26
    move-result v0

    .line 27
    invoke-static {v0}, Ljava/lang/Character;->isSupplementaryCodePoint(I)Z

    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_2

    .line 33
    return v2

    .line 34
    :cond_2
    int-to-long v0, v0

    .line 35
    invoke-static {v0, v1}, Lcom/google/common/primitives/c;->e(J)C

    .line 38
    move-result v0

    .line 39
    invoke-static {p2, v0}, Lcom/google/common/primitives/c;->i([CC)Z

    .line 42
    move-result p2

    .line 43
    if-eqz p2, :cond_3

    .line 45
    iget p2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 47
    and-int/lit16 p1, p1, 0xff

    .line 49
    int-to-long v1, p1

    .line 50
    invoke-static {v1, v2}, Lcom/google/common/primitives/l;->e(J)I

    .line 53
    move-result p1

    .line 54
    add-int/2addr p1, p2

    .line 55
    iput p1, p0, Landroidx/media3/common/util/s0;->b:I

    .line 57
    return v0

    .line 58
    :cond_3
    return v2
.end method


# virtual methods
.method public A()F
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public B()I
    .locals 6

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-direct {p0, v0}, Landroidx/media3/common/util/s0;->k(I)V

    .line 5
    iget-object v1, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 7
    iget v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 9
    add-int/lit8 v3, v2, 0x1

    .line 11
    iput v3, p0, Landroidx/media3/common/util/s0;->b:I

    .line 13
    aget-byte v4, v1, v2

    .line 15
    and-int/lit16 v4, v4, 0xff

    .line 17
    shl-int/lit8 v4, v4, 0x18

    .line 19
    add-int/lit8 v5, v2, 0x2

    .line 21
    iput v5, p0, Landroidx/media3/common/util/s0;->b:I

    .line 23
    aget-byte v3, v1, v3

    .line 25
    and-int/lit16 v3, v3, 0xff

    .line 27
    shl-int/lit8 v3, v3, 0x10

    .line 29
    or-int/2addr v3, v4

    .line 30
    add-int/lit8 v4, v2, 0x3

    .line 32
    iput v4, p0, Landroidx/media3/common/util/s0;->b:I

    .line 34
    aget-byte v5, v1, v5

    .line 36
    and-int/lit16 v5, v5, 0xff

    .line 38
    shl-int/lit8 v5, v5, 0x8

    .line 40
    or-int/2addr v3, v5

    .line 41
    add-int/2addr v2, v0

    .line 42
    iput v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 44
    aget-byte v0, v1, v4

    .line 46
    and-int/lit16 v0, v0, 0xff

    .line 48
    or-int/2addr v0, v3

    .line 49
    return v0
.end method

.method public C()I
    .locals 6

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-direct {p0, v0}, Landroidx/media3/common/util/s0;->k(I)V

    .line 5
    iget-object v1, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 7
    iget v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 9
    add-int/lit8 v3, v2, 0x1

    .line 11
    iput v3, p0, Landroidx/media3/common/util/s0;->b:I

    .line 13
    aget-byte v4, v1, v2

    .line 15
    and-int/lit16 v4, v4, 0xff

    .line 17
    shl-int/lit8 v4, v4, 0x18

    .line 19
    shr-int/lit8 v4, v4, 0x8

    .line 21
    add-int/lit8 v5, v2, 0x2

    .line 23
    iput v5, p0, Landroidx/media3/common/util/s0;->b:I

    .line 25
    aget-byte v3, v1, v3

    .line 27
    and-int/lit16 v3, v3, 0xff

    .line 29
    shl-int/lit8 v3, v3, 0x8

    .line 31
    or-int/2addr v3, v4

    .line 32
    add-int/2addr v2, v0

    .line 33
    iput v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 35
    aget-byte v0, v1, v5

    .line 37
    and-int/lit16 v0, v0, 0xff

    .line 39
    or-int/2addr v0, v3

    .line 40
    return v0
.end method

.method public D()Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 3
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->E(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public E(Ljava/nio/charset/Charset;)Ljava/lang/String;
    .locals 3
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/common/util/s0;->g:Lcom/google/common/collect/y6;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/common/collect/g6;->contains(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    const-string v1, "Unsupported charset: %s"

    .line 9
    invoke-static {v0, v1, p1}, Lcom/google/common/base/j0;->u(ZLjava/lang/String;Ljava/lang/Object;)V

    .line 12
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->a()I

    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 18
    const/4 p1, 0x0

    .line 19
    return-object p1

    .line 20
    :cond_0
    sget-object v0, Ljava/nio/charset/StandardCharsets;->US_ASCII:Ljava/nio/charset/Charset;

    .line 22
    invoke-virtual {p1, v0}, Ljava/nio/charset/Charset;->equals(Ljava/lang/Object;)Z

    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_1

    .line 28
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->e0()Ljava/nio/charset/Charset;

    .line 31
    :cond_1
    invoke-direct {p0, p1}, Landroidx/media3/common/util/s0;->e(Ljava/nio/charset/Charset;)I

    .line 34
    move-result v0

    .line 35
    iget v1, p0, Landroidx/media3/common/util/s0;->b:I

    .line 37
    sub-int/2addr v0, v1

    .line 38
    invoke-virtual {p0, v0, p1}, Landroidx/media3/common/util/s0;->S(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 41
    move-result-object v0

    .line 42
    iget v1, p0, Landroidx/media3/common/util/s0;->b:I

    .line 44
    iget v2, p0, Landroidx/media3/common/util/s0;->c:I

    .line 46
    if-ne v1, v2, :cond_2

    .line 48
    return-object v0

    .line 49
    :cond_2
    invoke-direct {p0, p1}, Landroidx/media3/common/util/s0;->n0(Ljava/nio/charset/Charset;)V

    .line 52
    return-object v0
.end method

.method public F()I
    .locals 6

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-direct {p0, v0}, Landroidx/media3/common/util/s0;->k(I)V

    .line 5
    iget-object v1, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 7
    iget v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 9
    add-int/lit8 v3, v2, 0x1

    .line 11
    iput v3, p0, Landroidx/media3/common/util/s0;->b:I

    .line 13
    aget-byte v4, v1, v2

    .line 15
    and-int/lit16 v4, v4, 0xff

    .line 17
    add-int/lit8 v5, v2, 0x2

    .line 19
    iput v5, p0, Landroidx/media3/common/util/s0;->b:I

    .line 21
    aget-byte v3, v1, v3

    .line 23
    and-int/lit16 v3, v3, 0xff

    .line 25
    shl-int/lit8 v3, v3, 0x8

    .line 27
    or-int/2addr v3, v4

    .line 28
    add-int/lit8 v4, v2, 0x3

    .line 30
    iput v4, p0, Landroidx/media3/common/util/s0;->b:I

    .line 32
    aget-byte v5, v1, v5

    .line 34
    and-int/lit16 v5, v5, 0xff

    .line 36
    shl-int/lit8 v5, v5, 0x10

    .line 38
    or-int/2addr v3, v5

    .line 39
    add-int/2addr v2, v0

    .line 40
    iput v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 42
    aget-byte v0, v1, v4

    .line 44
    and-int/lit16 v0, v0, 0xff

    .line 46
    shl-int/lit8 v0, v0, 0x18

    .line 48
    or-int/2addr v0, v3

    .line 49
    return v0
.end method

.method public G()I
    .locals 6

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-direct {p0, v0}, Landroidx/media3/common/util/s0;->k(I)V

    .line 5
    iget-object v1, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 7
    iget v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 9
    add-int/lit8 v3, v2, 0x1

    .line 11
    iput v3, p0, Landroidx/media3/common/util/s0;->b:I

    .line 13
    aget-byte v4, v1, v2

    .line 15
    and-int/lit16 v4, v4, 0xff

    .line 17
    add-int/lit8 v5, v2, 0x2

    .line 19
    iput v5, p0, Landroidx/media3/common/util/s0;->b:I

    .line 21
    aget-byte v3, v1, v3

    .line 23
    and-int/lit16 v3, v3, 0xff

    .line 25
    shl-int/lit8 v3, v3, 0x8

    .line 27
    or-int/2addr v3, v4

    .line 28
    add-int/2addr v2, v0

    .line 29
    iput v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 31
    aget-byte v0, v1, v5

    .line 33
    and-int/lit16 v0, v0, 0xff

    .line 35
    shl-int/lit8 v0, v0, 0x10

    .line 37
    or-int/2addr v0, v3

    .line 38
    return v0
.end method

.method public H()J
    .locals 11

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    invoke-direct {p0, v0}, Landroidx/media3/common/util/s0;->k(I)V

    .line 6
    iget-object v1, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 8
    iget v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 10
    add-int/lit8 v3, v2, 0x1

    .line 12
    iput v3, p0, Landroidx/media3/common/util/s0;->b:I

    .line 14
    aget-byte v4, v1, v2

    .line 16
    int-to-long v4, v4

    .line 17
    const-wide/16 v6, 0xff

    .line 19
    and-long/2addr v4, v6

    .line 20
    add-int/lit8 v8, v2, 0x2

    .line 22
    iput v8, p0, Landroidx/media3/common/util/s0;->b:I

    .line 24
    aget-byte v3, v1, v3

    .line 26
    int-to-long v9, v3

    .line 27
    and-long/2addr v9, v6

    .line 28
    shl-long/2addr v9, v0

    .line 29
    or-long v3, v4, v9

    .line 31
    add-int/lit8 v5, v2, 0x3

    .line 33
    iput v5, p0, Landroidx/media3/common/util/s0;->b:I

    .line 35
    aget-byte v8, v1, v8

    .line 37
    int-to-long v8, v8

    .line 38
    and-long/2addr v8, v6

    .line 39
    const/16 v10, 0x10

    .line 41
    shl-long/2addr v8, v10

    .line 42
    or-long/2addr v3, v8

    .line 43
    add-int/lit8 v8, v2, 0x4

    .line 45
    iput v8, p0, Landroidx/media3/common/util/s0;->b:I

    .line 47
    aget-byte v5, v1, v5

    .line 49
    int-to-long v9, v5

    .line 50
    and-long/2addr v9, v6

    .line 51
    const/16 v5, 0x18

    .line 53
    shl-long/2addr v9, v5

    .line 54
    or-long/2addr v3, v9

    .line 55
    add-int/lit8 v5, v2, 0x5

    .line 57
    iput v5, p0, Landroidx/media3/common/util/s0;->b:I

    .line 59
    aget-byte v8, v1, v8

    .line 61
    int-to-long v8, v8

    .line 62
    and-long/2addr v8, v6

    .line 63
    const/16 v10, 0x20

    .line 65
    shl-long/2addr v8, v10

    .line 66
    or-long/2addr v3, v8

    .line 67
    add-int/lit8 v8, v2, 0x6

    .line 69
    iput v8, p0, Landroidx/media3/common/util/s0;->b:I

    .line 71
    aget-byte v5, v1, v5

    .line 73
    int-to-long v9, v5

    .line 74
    and-long/2addr v9, v6

    .line 75
    const/16 v5, 0x28

    .line 77
    shl-long/2addr v9, v5

    .line 78
    or-long/2addr v3, v9

    .line 79
    add-int/lit8 v5, v2, 0x7

    .line 81
    iput v5, p0, Landroidx/media3/common/util/s0;->b:I

    .line 83
    aget-byte v8, v1, v8

    .line 85
    int-to-long v8, v8

    .line 86
    and-long/2addr v8, v6

    .line 87
    const/16 v10, 0x30

    .line 89
    shl-long/2addr v8, v10

    .line 90
    or-long/2addr v3, v8

    .line 91
    add-int/2addr v2, v0

    .line 92
    iput v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 94
    aget-byte v0, v1, v5

    .line 96
    int-to-long v0, v0

    .line 97
    and-long/2addr v0, v6

    .line 98
    const/16 v2, 0x38

    .line 100
    shl-long/2addr v0, v2

    .line 101
    or-long/2addr v0, v3

    .line 102
    return-wide v0
.end method

.method public I()S
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Landroidx/media3/common/util/s0;->k(I)V

    .line 5
    iget-object v1, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 7
    iget v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 9
    add-int/lit8 v3, v2, 0x1

    .line 11
    iput v3, p0, Landroidx/media3/common/util/s0;->b:I

    .line 13
    aget-byte v4, v1, v2

    .line 15
    and-int/lit16 v4, v4, 0xff

    .line 17
    add-int/2addr v2, v0

    .line 18
    iput v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 20
    aget-byte v0, v1, v3

    .line 22
    and-int/lit16 v0, v0, 0xff

    .line 24
    shl-int/lit8 v0, v0, 0x8

    .line 26
    or-int/2addr v0, v4

    .line 27
    int-to-short v0, v0

    .line 28
    return v0
.end method

.method public J()J
    .locals 11

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-direct {p0, v0}, Landroidx/media3/common/util/s0;->k(I)V

    .line 5
    iget-object v1, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 7
    iget v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 9
    add-int/lit8 v3, v2, 0x1

    .line 11
    iput v3, p0, Landroidx/media3/common/util/s0;->b:I

    .line 13
    aget-byte v4, v1, v2

    .line 15
    int-to-long v4, v4

    .line 16
    const-wide/16 v6, 0xff

    .line 18
    and-long/2addr v4, v6

    .line 19
    add-int/lit8 v8, v2, 0x2

    .line 21
    iput v8, p0, Landroidx/media3/common/util/s0;->b:I

    .line 23
    aget-byte v3, v1, v3

    .line 25
    int-to-long v9, v3

    .line 26
    and-long/2addr v9, v6

    .line 27
    const/16 v3, 0x8

    .line 29
    shl-long/2addr v9, v3

    .line 30
    or-long v3, v4, v9

    .line 32
    add-int/lit8 v5, v2, 0x3

    .line 34
    iput v5, p0, Landroidx/media3/common/util/s0;->b:I

    .line 36
    aget-byte v8, v1, v8

    .line 38
    int-to-long v8, v8

    .line 39
    and-long/2addr v8, v6

    .line 40
    const/16 v10, 0x10

    .line 42
    shl-long/2addr v8, v10

    .line 43
    or-long/2addr v3, v8

    .line 44
    add-int/2addr v2, v0

    .line 45
    iput v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 47
    aget-byte v0, v1, v5

    .line 49
    int-to-long v0, v0

    .line 50
    and-long/2addr v0, v6

    .line 51
    const/16 v2, 0x18

    .line 53
    shl-long/2addr v0, v2

    .line 54
    or-long/2addr v0, v3

    .line 55
    return-wide v0
.end method

.method public K()I
    .locals 6

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-direct {p0, v0}, Landroidx/media3/common/util/s0;->k(I)V

    .line 5
    iget-object v1, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 7
    iget v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 9
    add-int/lit8 v3, v2, 0x1

    .line 11
    iput v3, p0, Landroidx/media3/common/util/s0;->b:I

    .line 13
    aget-byte v4, v1, v2

    .line 15
    and-int/lit16 v4, v4, 0xff

    .line 17
    add-int/lit8 v5, v2, 0x2

    .line 19
    iput v5, p0, Landroidx/media3/common/util/s0;->b:I

    .line 21
    aget-byte v3, v1, v3

    .line 23
    and-int/lit16 v3, v3, 0xff

    .line 25
    shl-int/lit8 v3, v3, 0x8

    .line 27
    or-int/2addr v3, v4

    .line 28
    add-int/2addr v2, v0

    .line 29
    iput v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 31
    aget-byte v0, v1, v5

    .line 33
    and-int/lit16 v0, v0, 0xff

    .line 35
    shl-int/lit8 v0, v0, 0x10

    .line 37
    or-int/2addr v0, v3

    .line 38
    return v0
.end method

.method public L()I
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->F()I

    .line 4
    move-result v0

    .line 5
    if-ltz v0, :cond_0

    .line 7
    return v0

    .line 8
    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 10
    const-string v2, "Top bit not zero: "

    .line 12
    invoke-static {v2, v0}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 15
    move-result-object v0

    .line 16
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    throw v1
.end method

.method public M()I
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Landroidx/media3/common/util/s0;->k(I)V

    .line 5
    iget-object v1, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 7
    iget v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 9
    add-int/lit8 v3, v2, 0x1

    .line 11
    iput v3, p0, Landroidx/media3/common/util/s0;->b:I

    .line 13
    aget-byte v4, v1, v2

    .line 15
    and-int/lit16 v4, v4, 0xff

    .line 17
    add-int/2addr v2, v0

    .line 18
    iput v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 20
    aget-byte v0, v1, v3

    .line 22
    and-int/lit16 v0, v0, 0xff

    .line 24
    shl-int/lit8 v0, v0, 0x8

    .line 26
    or-int/2addr v0, v4

    .line 27
    return v0
.end method

.method public N()J
    .locals 11

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    invoke-direct {p0, v0}, Landroidx/media3/common/util/s0;->k(I)V

    .line 6
    iget-object v1, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 8
    iget v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 10
    add-int/lit8 v3, v2, 0x1

    .line 12
    iput v3, p0, Landroidx/media3/common/util/s0;->b:I

    .line 14
    aget-byte v4, v1, v2

    .line 16
    int-to-long v4, v4

    .line 17
    const-wide/16 v6, 0xff

    .line 19
    and-long/2addr v4, v6

    .line 20
    const/16 v8, 0x38

    .line 22
    shl-long/2addr v4, v8

    .line 23
    add-int/lit8 v8, v2, 0x2

    .line 25
    iput v8, p0, Landroidx/media3/common/util/s0;->b:I

    .line 27
    aget-byte v3, v1, v3

    .line 29
    int-to-long v9, v3

    .line 30
    and-long/2addr v9, v6

    .line 31
    const/16 v3, 0x30

    .line 33
    shl-long/2addr v9, v3

    .line 34
    or-long v3, v4, v9

    .line 36
    add-int/lit8 v5, v2, 0x3

    .line 38
    iput v5, p0, Landroidx/media3/common/util/s0;->b:I

    .line 40
    aget-byte v8, v1, v8

    .line 42
    int-to-long v8, v8

    .line 43
    and-long/2addr v8, v6

    .line 44
    const/16 v10, 0x28

    .line 46
    shl-long/2addr v8, v10

    .line 47
    or-long/2addr v3, v8

    .line 48
    add-int/lit8 v8, v2, 0x4

    .line 50
    iput v8, p0, Landroidx/media3/common/util/s0;->b:I

    .line 52
    aget-byte v5, v1, v5

    .line 54
    int-to-long v9, v5

    .line 55
    and-long/2addr v9, v6

    .line 56
    const/16 v5, 0x20

    .line 58
    shl-long/2addr v9, v5

    .line 59
    or-long/2addr v3, v9

    .line 60
    add-int/lit8 v5, v2, 0x5

    .line 62
    iput v5, p0, Landroidx/media3/common/util/s0;->b:I

    .line 64
    aget-byte v8, v1, v8

    .line 66
    int-to-long v8, v8

    .line 67
    and-long/2addr v8, v6

    .line 68
    const/16 v10, 0x18

    .line 70
    shl-long/2addr v8, v10

    .line 71
    or-long/2addr v3, v8

    .line 72
    add-int/lit8 v8, v2, 0x6

    .line 74
    iput v8, p0, Landroidx/media3/common/util/s0;->b:I

    .line 76
    aget-byte v5, v1, v5

    .line 78
    int-to-long v9, v5

    .line 79
    and-long/2addr v9, v6

    .line 80
    const/16 v5, 0x10

    .line 82
    shl-long/2addr v9, v5

    .line 83
    or-long/2addr v3, v9

    .line 84
    add-int/lit8 v5, v2, 0x7

    .line 86
    iput v5, p0, Landroidx/media3/common/util/s0;->b:I

    .line 88
    aget-byte v8, v1, v8

    .line 90
    int-to-long v8, v8

    .line 91
    and-long/2addr v8, v6

    .line 92
    shl-long/2addr v8, v0

    .line 93
    or-long/2addr v3, v8

    .line 94
    add-int/2addr v2, v0

    .line 95
    iput v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 97
    aget-byte v0, v1, v5

    .line 99
    int-to-long v0, v0

    .line 100
    and-long/2addr v0, v6

    .line 101
    or-long/2addr v0, v3

    .line 102
    return-wide v0
.end method

.method public O()Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->y(C)Ljava/lang/String;

    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public P(I)Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/common/util/s0;->k(I)V

    .line 4
    if-nez p1, :cond_0

    .line 6
    const-string p1, ""

    .line 8
    return-object p1

    .line 9
    :cond_0
    iget v0, p0, Landroidx/media3/common/util/s0;->b:I

    .line 11
    add-int v1, v0, p1

    .line 13
    add-int/lit8 v1, v1, -0x1

    .line 15
    iget v2, p0, Landroidx/media3/common/util/s0;->c:I

    .line 17
    if-ge v1, v2, :cond_1

    .line 19
    iget-object v2, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 21
    aget-byte v1, v2, v1

    .line 23
    if-nez v1, :cond_1

    .line 25
    add-int/lit8 v1, p1, -0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    move v1, p1

    .line 29
    :goto_0
    iget-object v2, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 31
    invoke-static {v2, v0, v1}, Landroidx/media3/common/util/r1;->X([BII)Ljava/lang/String;

    .line 34
    move-result-object v0

    .line 35
    iget v1, p0, Landroidx/media3/common/util/s0;->b:I

    .line 37
    add-int/2addr v1, p1

    .line 38
    iput v1, p0, Landroidx/media3/common/util/s0;->b:I

    .line 40
    return-object v0
.end method

.method public Q()S
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Landroidx/media3/common/util/s0;->k(I)V

    .line 5
    iget-object v1, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 7
    iget v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 9
    add-int/lit8 v3, v2, 0x1

    .line 11
    iput v3, p0, Landroidx/media3/common/util/s0;->b:I

    .line 13
    aget-byte v4, v1, v2

    .line 15
    and-int/lit16 v4, v4, 0xff

    .line 17
    shl-int/lit8 v4, v4, 0x8

    .line 19
    add-int/2addr v2, v0

    .line 20
    iput v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 22
    aget-byte v0, v1, v3

    .line 24
    and-int/lit16 v0, v0, 0xff

    .line 26
    or-int/2addr v0, v4

    .line 27
    int-to-short v0, v0

    .line 28
    return v0
.end method

.method public R(I)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 3
    invoke-virtual {p0, p1, v0}, Landroidx/media3/common/util/s0;->S(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public S(ILjava/nio/charset/Charset;)Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/common/util/s0;->k(I)V

    .line 4
    new-instance v0, Ljava/lang/String;

    .line 6
    iget-object v1, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 8
    iget v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 10
    invoke-direct {v0, v1, v2, p1, p2}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 13
    iget p2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 15
    add-int/2addr p2, p1

    .line 16
    iput p2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 18
    return-object v0
.end method

.method public T()I
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->U()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->U()I

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->U()I

    .line 12
    move-result v2

    .line 13
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->U()I

    .line 16
    move-result v3

    .line 17
    shl-int/lit8 v0, v0, 0x15

    .line 19
    shl-int/lit8 v1, v1, 0xe

    .line 21
    or-int/2addr v0, v1

    .line 22
    shl-int/lit8 v1, v2, 0x7

    .line 24
    or-int/2addr v0, v1

    .line 25
    or-int/2addr v0, v3

    .line 26
    return v0
.end method

.method public U()I
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Landroidx/media3/common/util/s0;->k(I)V

    .line 5
    iget-object v0, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 7
    iget v1, p0, Landroidx/media3/common/util/s0;->b:I

    .line 9
    add-int/lit8 v2, v1, 0x1

    .line 11
    iput v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 13
    aget-byte v0, v0, v1

    .line 15
    and-int/lit16 v0, v0, 0xff

    .line 17
    return v0
.end method

.method public V()I
    .locals 6

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-direct {p0, v0}, Landroidx/media3/common/util/s0;->k(I)V

    .line 5
    iget-object v1, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 7
    iget v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 9
    add-int/lit8 v3, v2, 0x1

    .line 11
    iput v3, p0, Landroidx/media3/common/util/s0;->b:I

    .line 13
    aget-byte v4, v1, v2

    .line 15
    and-int/lit16 v4, v4, 0xff

    .line 17
    shl-int/lit8 v4, v4, 0x8

    .line 19
    add-int/lit8 v5, v2, 0x2

    .line 21
    iput v5, p0, Landroidx/media3/common/util/s0;->b:I

    .line 23
    aget-byte v1, v1, v3

    .line 25
    and-int/lit16 v1, v1, 0xff

    .line 27
    or-int/2addr v1, v4

    .line 28
    add-int/2addr v2, v0

    .line 29
    iput v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 31
    return v1
.end method

.method public W()J
    .locals 11

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-direct {p0, v0}, Landroidx/media3/common/util/s0;->k(I)V

    .line 5
    iget-object v1, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 7
    iget v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 9
    add-int/lit8 v3, v2, 0x1

    .line 11
    iput v3, p0, Landroidx/media3/common/util/s0;->b:I

    .line 13
    aget-byte v4, v1, v2

    .line 15
    int-to-long v4, v4

    .line 16
    const-wide/16 v6, 0xff

    .line 18
    and-long/2addr v4, v6

    .line 19
    const/16 v8, 0x18

    .line 21
    shl-long/2addr v4, v8

    .line 22
    add-int/lit8 v8, v2, 0x2

    .line 24
    iput v8, p0, Landroidx/media3/common/util/s0;->b:I

    .line 26
    aget-byte v3, v1, v3

    .line 28
    int-to-long v9, v3

    .line 29
    and-long/2addr v9, v6

    .line 30
    const/16 v3, 0x10

    .line 32
    shl-long/2addr v9, v3

    .line 33
    or-long v3, v4, v9

    .line 35
    add-int/lit8 v5, v2, 0x3

    .line 37
    iput v5, p0, Landroidx/media3/common/util/s0;->b:I

    .line 39
    aget-byte v8, v1, v8

    .line 41
    int-to-long v8, v8

    .line 42
    and-long/2addr v8, v6

    .line 43
    const/16 v10, 0x8

    .line 45
    shl-long/2addr v8, v10

    .line 46
    or-long/2addr v3, v8

    .line 47
    add-int/2addr v2, v0

    .line 48
    iput v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 50
    aget-byte v0, v1, v5

    .line 52
    int-to-long v0, v0

    .line 53
    and-long/2addr v0, v6

    .line 54
    or-long/2addr v0, v3

    .line 55
    return-wide v0
.end method

.method public X()I
    .locals 6

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-direct {p0, v0}, Landroidx/media3/common/util/s0;->k(I)V

    .line 5
    iget-object v1, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 7
    iget v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 9
    add-int/lit8 v3, v2, 0x1

    .line 11
    iput v3, p0, Landroidx/media3/common/util/s0;->b:I

    .line 13
    aget-byte v4, v1, v2

    .line 15
    and-int/lit16 v4, v4, 0xff

    .line 17
    shl-int/lit8 v4, v4, 0x10

    .line 19
    add-int/lit8 v5, v2, 0x2

    .line 21
    iput v5, p0, Landroidx/media3/common/util/s0;->b:I

    .line 23
    aget-byte v3, v1, v3

    .line 25
    and-int/lit16 v3, v3, 0xff

    .line 27
    shl-int/lit8 v3, v3, 0x8

    .line 29
    or-int/2addr v3, v4

    .line 30
    add-int/2addr v2, v0

    .line 31
    iput v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 33
    aget-byte v0, v1, v5

    .line 35
    and-int/lit16 v0, v0, 0xff

    .line 37
    or-int/2addr v0, v3

    .line 38
    return v0
.end method

.method public Y()I
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 4
    move-result v0

    .line 5
    if-ltz v0, :cond_0

    .line 7
    return v0

    .line 8
    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 10
    const-string v2, "Top bit not zero: "

    .line 12
    invoke-static {v2, v0}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 15
    move-result-object v0

    .line 16
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    throw v1
.end method

.method public Z()I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->a0()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Lcom/google/common/primitives/l;->e(J)I

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public a()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/util/s0;->c:I

    .line 3
    iget v1, p0, Landroidx/media3/common/util/s0;->b:I

    .line 5
    sub-int/2addr v0, v1

    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public a0()J
    .locals 10

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    move-wide v3, v0

    .line 5
    :goto_0
    const/16 v5, 0x9

    .line 7
    if-ge v2, v5, :cond_2

    .line 9
    iget v5, p0, Landroidx/media3/common/util/s0;->b:I

    .line 11
    iget v6, p0, Landroidx/media3/common/util/s0;->c:I

    .line 13
    if-eq v5, v6, :cond_1

    .line 15
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->U()I

    .line 18
    move-result v5

    .line 19
    int-to-long v5, v5

    .line 20
    const-wide/16 v7, 0x7f

    .line 22
    and-long/2addr v7, v5

    .line 23
    mul-int/lit8 v9, v2, 0x7

    .line 25
    shl-long/2addr v7, v9

    .line 26
    or-long/2addr v3, v7

    .line 27
    const-wide/16 v7, 0x80

    .line 29
    and-long/2addr v5, v7

    .line 30
    cmp-long v5, v5, v0

    .line 32
    if-nez v5, :cond_0

    .line 34
    return-wide v3

    .line 35
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 40
    const-string v1, "Attempting to read a byte over the limit."

    .line 42
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    throw v0

    .line 46
    :cond_2
    return-wide v3
.end method

.method public b()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 3
    array-length v0, v0

    .line 4
    return v0
.end method

.method public b0()J
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->N()J

    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0x0

    .line 7
    cmp-long v2, v0, v2

    .line 9
    if-ltz v2, :cond_0

    .line 11
    return-wide v0

    .line 12
    :cond_0
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 14
    const-string v3, "Top bit not zero: "

    .line 16
    invoke-static {v3, v0, v1}, Landroidx/camera/camera2/internal/u;->a(Ljava/lang/String;J)Ljava/lang/String;

    .line 19
    move-result-object v0

    .line 20
    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    throw v2
.end method

.method public c0()I
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Landroidx/media3/common/util/s0;->k(I)V

    .line 5
    iget-object v1, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 7
    iget v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 9
    add-int/lit8 v3, v2, 0x1

    .line 11
    iput v3, p0, Landroidx/media3/common/util/s0;->b:I

    .line 13
    aget-byte v4, v1, v2

    .line 15
    and-int/lit16 v4, v4, 0xff

    .line 17
    shl-int/lit8 v4, v4, 0x8

    .line 19
    add-int/2addr v2, v0

    .line 20
    iput v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 22
    aget-byte v0, v1, v3

    .line 24
    and-int/lit16 v0, v0, 0xff

    .line 26
    or-int/2addr v0, v4

    .line 27
    return v0
.end method

.method public d(I)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 3
    array-length v1, v0

    .line 4
    if-le p1, v1, :cond_0

    .line 6
    invoke-static {v0, p1}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 12
    :cond_0
    return-void
.end method

.method public d0()J
    .locals 11

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Landroidx/media3/common/util/s0;->k(I)V

    .line 5
    iget-object v1, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 7
    iget v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 9
    aget-byte v1, v1, v2

    .line 11
    int-to-long v1, v1

    .line 12
    const/4 v3, 0x7

    .line 13
    move v4, v3

    .line 14
    :goto_0
    const/4 v5, 0x6

    .line 15
    if-ltz v4, :cond_2

    .line 17
    shl-int v6, v0, v4

    .line 19
    int-to-long v7, v6

    .line 20
    and-long/2addr v7, v1

    .line 21
    const-wide/16 v9, 0x0

    .line 23
    cmp-long v7, v7, v9

    .line 25
    if-nez v7, :cond_1

    .line 27
    if-ge v4, v5, :cond_0

    .line 29
    sub-int/2addr v6, v0

    .line 30
    int-to-long v6, v6

    .line 31
    and-long/2addr v1, v6

    .line 32
    sub-int/2addr v3, v4

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    if-ne v4, v3, :cond_2

    .line 36
    move v3, v0

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    add-int/lit8 v4, v4, -0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_2
    const/4 v3, 0x0

    .line 42
    :goto_1
    if-eqz v3, :cond_5

    .line 44
    invoke-direct {p0, v3}, Landroidx/media3/common/util/s0;->k(I)V

    .line 47
    :goto_2
    if-ge v0, v3, :cond_4

    .line 49
    iget-object v4, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 51
    iget v6, p0, Landroidx/media3/common/util/s0;->b:I

    .line 53
    add-int/2addr v6, v0

    .line 54
    aget-byte v4, v4, v6

    .line 56
    and-int/lit16 v6, v4, 0xc0

    .line 58
    const/16 v7, 0x80

    .line 60
    if-ne v6, v7, :cond_3

    .line 62
    shl-long/2addr v1, v5

    .line 63
    and-int/lit8 v4, v4, 0x3f

    .line 65
    int-to-long v6, v4

    .line 66
    or-long/2addr v1, v6

    .line 67
    add-int/lit8 v0, v0, 0x1

    .line 69
    goto :goto_2

    .line 70
    :cond_3
    new-instance v0, Ljava/lang/NumberFormatException;

    .line 72
    const-string v3, "Invalid UTF-8 sequence continuation byte: "

    .line 74
    invoke-static {v3, v1, v2}, Landroidx/camera/camera2/internal/u;->a(Ljava/lang/String;J)Ljava/lang/String;

    .line 77
    move-result-object v1

    .line 78
    invoke-direct {v0, v1}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 81
    throw v0

    .line 82
    :cond_4
    iget v0, p0, Landroidx/media3/common/util/s0;->b:I

    .line 84
    add-int/2addr v0, v3

    .line 85
    iput v0, p0, Landroidx/media3/common/util/s0;->b:I

    .line 87
    return-wide v1

    .line 88
    :cond_5
    new-instance v0, Ljava/lang/NumberFormatException;

    .line 90
    const-string v3, "Invalid UTF-8 sequence first byte: "

    .line 92
    invoke-static {v3, v1, v2}, Landroidx/camera/camera2/internal/u;->a(Ljava/lang/String;J)Ljava/lang/String;

    .line 95
    move-result-object v1

    .line 96
    invoke-direct {v0, v1}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 99
    throw v0
.end method

.method public e0()Ljava/nio/charset/Charset;
    .locals 7
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->a()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x3

    .line 6
    if-lt v0, v1, :cond_0

    .line 8
    iget-object v0, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 10
    iget v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 12
    aget-byte v3, v0, v2

    .line 14
    const/16 v4, -0x11

    .line 16
    if-ne v3, v4, :cond_0

    .line 18
    add-int/lit8 v3, v2, 0x1

    .line 20
    aget-byte v3, v0, v3

    .line 22
    const/16 v4, -0x45

    .line 24
    if-ne v3, v4, :cond_0

    .line 26
    add-int/lit8 v3, v2, 0x2

    .line 28
    aget-byte v0, v0, v3

    .line 30
    const/16 v3, -0x41

    .line 32
    if-ne v0, v3, :cond_0

    .line 34
    add-int/2addr v2, v1

    .line 35
    iput v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 37
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 39
    return-object v0

    .line 40
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->a()I

    .line 43
    move-result v0

    .line 44
    const/4 v1, 0x2

    .line 45
    if-lt v0, v1, :cond_2

    .line 47
    iget-object v0, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 49
    iget v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 51
    aget-byte v3, v0, v2

    .line 53
    const/4 v4, -0x1

    .line 54
    const/4 v5, -0x2

    .line 55
    if-ne v3, v5, :cond_1

    .line 57
    add-int/lit8 v6, v2, 0x1

    .line 59
    aget-byte v6, v0, v6

    .line 61
    if-ne v6, v4, :cond_1

    .line 63
    add-int/2addr v2, v1

    .line 64
    iput v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 66
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_16BE:Ljava/nio/charset/Charset;

    .line 68
    return-object v0

    .line 69
    :cond_1
    if-ne v3, v4, :cond_2

    .line 71
    add-int/lit8 v3, v2, 0x1

    .line 73
    aget-byte v0, v0, v3

    .line 75
    if-ne v0, v5, :cond_2

    .line 77
    add-int/2addr v2, v1

    .line 78
    iput v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 80
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_16LE:Ljava/nio/charset/Charset;

    .line 82
    return-object v0

    .line 83
    :cond_2
    const/4 v0, 0x0

    .line 84
    return-object v0
.end method

.method public f()[B
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 3
    return-object v0
.end method

.method public f0(I)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 3
    array-length v1, v0

    .line 4
    if-ge v1, p1, :cond_0

    .line 6
    new-array v0, p1, [B

    .line 8
    :cond_0
    invoke-virtual {p0, v0, p1}, Landroidx/media3/common/util/s0;->h0([BI)V

    .line 11
    return-void
.end method

.method public g()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/util/s0;->b:I

    .line 3
    return v0
.end method

.method public g0([B)V
    .locals 1

    .prologue
    .line 1
    array-length v0, p1

    .line 2
    invoke-virtual {p0, p1, v0}, Landroidx/media3/common/util/s0;->h0([BI)V

    .line 5
    return-void
.end method

.method public h0([BI)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 3
    iput p2, p0, Landroidx/media3/common/util/s0;->c:I

    .line 5
    const/4 p1, 0x0

    .line 6
    iput p1, p0, Landroidx/media3/common/util/s0;->b:I

    .line 8
    return-void
.end method

.method public i0(I)V
    .locals 1

    .prologue
    .line 1
    if-ltz p1, :cond_0

    .line 3
    iget-object v0, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 5
    array-length v0, v0

    .line 6
    if-gt p1, v0, :cond_0

    .line 8
    const/4 v0, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 14
    iput p1, p0, Landroidx/media3/common/util/s0;->c:I

    .line 16
    return-void
.end method

.method public j()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/util/s0;->c:I

    .line 3
    return v0
.end method

.method public j0(I)V
    .locals 1

    .prologue
    .line 1
    if-ltz p1, :cond_0

    .line 3
    iget v0, p0, Landroidx/media3/common/util/s0;->c:I

    .line 5
    if-gt p1, v0, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 13
    iput p1, p0, Landroidx/media3/common/util/s0;->b:I

    .line 15
    return-void
.end method

.method public l()C
    .locals 2

    .prologue
    .line 1
    sget-object v0, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {p0, v0, v1}, Landroidx/media3/common/util/s0;->m(Ljava/nio/ByteOrder;I)C

    .line 7
    move-result v0

    .line 8
    return v0
.end method

.method public l0(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/util/s0;->b:I

    .line 3
    add-int/2addr v0, p1

    .line 4
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 7
    return-void
.end method

.method public m0()V
    .locals 1

    .prologue
    .line 1
    :goto_0
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->U()I

    .line 4
    move-result v0

    .line 5
    and-int/lit16 v0, v0, 0x80

    .line 7
    if-eqz v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    return-void
.end method

.method public n(Ljava/nio/charset/Charset;)C
    .locals 3
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/common/util/s0;->g:Lcom/google/common/collect/y6;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/common/collect/g6;->contains(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    const-string v1, "Unsupported charset: %s"

    .line 9
    invoke-static {v0, v1, p1}, Lcom/google/common/base/j0;->u(ZLjava/lang/String;Ljava/lang/Object;)V

    .line 12
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->a()I

    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x0

    .line 17
    if-nez v0, :cond_0

    .line 19
    return v1

    .line 20
    :cond_0
    sget-object v0, Ljava/nio/charset/StandardCharsets;->US_ASCII:Ljava/nio/charset/Charset;

    .line 22
    invoke-virtual {p1, v0}, Ljava/nio/charset/Charset;->equals(Ljava/lang/Object;)Z

    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 28
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->r()I

    .line 31
    move-result p1

    .line 32
    :goto_0
    int-to-char p1, p1

    .line 33
    return p1

    .line 34
    :cond_1
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 36
    invoke-virtual {p1, v0}, Ljava/nio/charset/Charset;->equals(Ljava/lang/Object;)Z

    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_3

    .line 42
    iget-object p1, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 44
    iget v0, p0, Landroidx/media3/common/util/s0;->b:I

    .line 46
    aget-byte p1, p1, v0

    .line 48
    and-int/lit16 p1, p1, 0x80

    .line 50
    if-nez p1, :cond_2

    .line 52
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->r()I

    .line 55
    move-result p1

    .line 56
    goto :goto_0

    .line 57
    :cond_2
    return v1

    .line 58
    :cond_3
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->a()I

    .line 61
    move-result v0

    .line 62
    const/4 v2, 0x2

    .line 63
    if-ge v0, v2, :cond_4

    .line 65
    return v1

    .line 66
    :cond_4
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_16LE:Ljava/nio/charset/Charset;

    .line 68
    invoke-virtual {p1, v0}, Ljava/nio/charset/Charset;->equals(Ljava/lang/Object;)Z

    .line 71
    move-result p1

    .line 72
    if-eqz p1, :cond_5

    .line 74
    sget-object p1, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 76
    goto :goto_1

    .line 77
    :cond_5
    sget-object p1, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    .line 79
    :goto_1
    invoke-direct {p0, p1, v1}, Landroidx/media3/common/util/s0;->m(Ljava/nio/ByteOrder;I)C

    .line 82
    move-result p1

    .line 83
    return p1
.end method

.method public o(Ljava/nio/charset/Charset;)I
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/common/util/s0;->p(Ljava/nio/charset/Charset;)I

    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    ushr-int/lit8 p1, p1, 0x8

    .line 9
    int-to-long v0, p1

    .line 10
    invoke-static {v0, v1}, Lcom/google/common/primitives/l;->e(J)I

    .line 13
    move-result p1

    .line 14
    return p1

    .line 15
    :cond_0
    const/high16 p1, 0x110000

    .line 17
    return p1
.end method

.method public q()I
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->a()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x4

    .line 6
    if-lt v0, v1, :cond_0

    .line 8
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 11
    move-result v0

    .line 12
    iget v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 14
    sub-int/2addr v2, v1

    .line 15
    iput v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 17
    return v0

    .line 18
    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 20
    new-instance v1, Ljava/lang/StringBuilder;

    .line 22
    const-string v2, "position="

    .line 24
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 27
    iget v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 32
    const-string v2, ", limit="

    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    iget v2, p0, Landroidx/media3/common/util/s0;->c:I

    .line 39
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 42
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    move-result-object v1

    .line 46
    invoke-direct {v0, v1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 49
    throw v0
.end method

.method public r()I
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Landroidx/media3/common/util/s0;->k(I)V

    .line 5
    iget-object v0, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 7
    iget v1, p0, Landroidx/media3/common/util/s0;->b:I

    .line 9
    aget-byte v0, v0, v1

    .line 11
    and-int/lit16 v0, v0, 0xff

    .line 13
    return v0
.end method

.method public s()I
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->a()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x3

    .line 6
    if-lt v0, v1, :cond_0

    .line 8
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->X()I

    .line 11
    move-result v0

    .line 12
    iget v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 14
    sub-int/2addr v2, v1

    .line 15
    iput v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 17
    return v0

    .line 18
    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 20
    new-instance v1, Ljava/lang/StringBuilder;

    .line 22
    const-string v2, "position="

    .line 24
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 27
    iget v2, p0, Landroidx/media3/common/util/s0;->b:I

    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 32
    const-string v2, ", limit="

    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    iget v2, p0, Landroidx/media3/common/util/s0;->c:I

    .line 39
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 42
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    move-result-object v1

    .line 46
    invoke-direct {v0, v1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 49
    throw v0
.end method

.method public u(Landroidx/media3/common/util/r0;I)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/common/util/r0;->a:[B

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1, p2}, Landroidx/media3/common/util/s0;->w([BII)V

    .line 7
    invoke-virtual {p1, v1}, Landroidx/media3/common/util/r0;->q(I)V

    .line 10
    return-void
.end method

.method public v(Ljava/nio/ByteBuffer;I)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p2}, Landroidx/media3/common/util/s0;->k(I)V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 6
    iget v1, p0, Landroidx/media3/common/util/s0;->b:I

    .line 8
    invoke-virtual {p1, v0, v1, p2}, Ljava/nio/ByteBuffer;->put([BII)Ljava/nio/ByteBuffer;

    .line 11
    iget p1, p0, Landroidx/media3/common/util/s0;->b:I

    .line 13
    add-int/2addr p1, p2

    .line 14
    iput p1, p0, Landroidx/media3/common/util/s0;->b:I

    .line 16
    return-void
.end method

.method public w([BII)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p3}, Landroidx/media3/common/util/s0;->k(I)V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 6
    iget v1, p0, Landroidx/media3/common/util/s0;->b:I

    .line 8
    invoke-static {v0, v1, p1, p2, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 11
    iget p1, p0, Landroidx/media3/common/util/s0;->b:I

    .line 13
    add-int/2addr p1, p3

    .line 14
    iput p1, p0, Landroidx/media3/common/util/s0;->b:I

    .line 16
    return-void
.end method

.method public y(C)Ljava/lang/String;
    .locals 3
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->a()I

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const/4 p1, 0x0

    .line 8
    return-object p1

    .line 9
    :cond_0
    iget v0, p0, Landroidx/media3/common/util/s0;->b:I

    .line 11
    :goto_0
    iget v1, p0, Landroidx/media3/common/util/s0;->c:I

    .line 13
    if-ge v0, v1, :cond_1

    .line 15
    iget-object v1, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 17
    aget-byte v1, v1, v0

    .line 19
    if-eq v1, p1, :cond_1

    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    iget-object p1, p0, Landroidx/media3/common/util/s0;->a:[B

    .line 26
    iget v1, p0, Landroidx/media3/common/util/s0;->b:I

    .line 28
    sub-int v2, v0, v1

    .line 30
    invoke-static {p1, v1, v2}, Landroidx/media3/common/util/r1;->X([BII)Ljava/lang/String;

    .line 33
    move-result-object p1

    .line 34
    iput v0, p0, Landroidx/media3/common/util/s0;->b:I

    .line 36
    iget v1, p0, Landroidx/media3/common/util/s0;->c:I

    .line 38
    if-ge v0, v1, :cond_2

    .line 40
    add-int/lit8 v0, v0, 0x1

    .line 42
    iput v0, p0, Landroidx/media3/common/util/s0;->b:I

    .line 44
    :cond_2
    return-object p1
.end method

.method public z()D
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->N()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Ljava/lang/Double;->longBitsToDouble(J)D

    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method
