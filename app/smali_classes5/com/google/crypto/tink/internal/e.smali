.class public final Lcom/google/crypto/tink/internal/e;
.super Ljava/lang/Object;
.source "Ed25519.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/crypto/tink/internal/e$b;,
        Lcom/google/crypto/tink/internal/e$a;,
        Lcom/google/crypto/tink/internal/e$c;,
        Lcom/google/crypto/tink/internal/e$e;,
        Lcom/google/crypto/tink/internal/e$d;
    }
.end annotation


# static fields
.field public static final a:I = 0x20

.field public static final b:I = 0x20

.field public static final c:I = 0x40

.field private static final d:Lcom/google/crypto/tink/internal/e$a;

.field private static final e:Lcom/google/crypto/tink/internal/e$c;

.field static final f:[B


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .prologue
    .line 1
    new-instance v0, Lcom/google/crypto/tink/internal/e$a;

    .line 3
    const/16 v1, 0xa

    .line 5
    new-array v2, v1, [J

    .line 7
    fill-array-data v2, :array_0

    .line 10
    new-array v3, v1, [J

    .line 12
    fill-array-data v3, :array_1

    .line 15
    new-array v4, v1, [J

    .line 17
    fill-array-data v4, :array_2

    .line 20
    invoke-direct {v0, v2, v3, v4}, Lcom/google/crypto/tink/internal/e$a;-><init>([J[J[J)V

    .line 23
    sput-object v0, Lcom/google/crypto/tink/internal/e;->d:Lcom/google/crypto/tink/internal/e$a;

    .line 25
    new-instance v0, Lcom/google/crypto/tink/internal/e$c;

    .line 27
    new-instance v2, Lcom/google/crypto/tink/internal/e$d;

    .line 29
    new-array v3, v1, [J

    .line 31
    fill-array-data v3, :array_3

    .line 34
    new-array v4, v1, [J

    .line 36
    fill-array-data v4, :array_4

    .line 39
    new-array v5, v1, [J

    .line 41
    fill-array-data v5, :array_5

    .line 44
    invoke-direct {v2, v3, v4, v5}, Lcom/google/crypto/tink/internal/e$d;-><init>([J[J[J)V

    .line 47
    new-array v1, v1, [J

    .line 49
    fill-array-data v1, :array_6

    .line 52
    invoke-direct {v0, v2, v1}, Lcom/google/crypto/tink/internal/e$c;-><init>(Lcom/google/crypto/tink/internal/e$d;[J)V

    .line 55
    sput-object v0, Lcom/google/crypto/tink/internal/e;->e:Lcom/google/crypto/tink/internal/e$c;

    .line 57
    const/16 v0, 0x20

    .line 59
    new-array v0, v0, [B

    .line 61
    fill-array-data v0, :array_7

    .line 64
    sput-object v0, Lcom/google/crypto/tink/internal/e;->f:[B

    .line 66
    return-void

    .line 7
    :array_0
    .array-data 8
        0x1
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
    .end array-data

    .line 12
    :array_1
    .array-data 8
        0x1
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
    .end array-data

    .line 17
    :array_2
    .array-data 8
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
    .end array-data

    .line 31
    :array_3
    .array-data 8
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
    .end array-data

    .line 36
    :array_4
    .array-data 8
        0x1
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
    .end array-data

    .line 41
    :array_5
    .array-data 8
        0x1
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
    .end array-data

    .line 49
    :array_6
    .array-data 8
        0x1
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
    .end array-data

    .line 61
    :array_7
    .array-data 1
        -0x13t
        -0x2dt
        -0xbt
        0x5ct
        0x1at
        0x63t
        0x12t
        0x58t
        -0x2at
        -0x64t
        -0x9t
        -0x5et
        -0x22t
        -0x7t
        -0x22t
        0x14t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x10t
    .end array-data
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static A([B[B[B)Z
    .locals 5
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x10,
            0x10
        }
        names = {
            "message",
            "signature",
            "publicKey"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/16 v2, 0x40

    .line 5
    if-eq v0, v2, :cond_0

    .line 7
    goto :goto_1

    .line 8
    :cond_0
    const/16 v0, 0x20

    .line 10
    invoke-static {p1, v0, v2}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 13
    move-result-object v2

    .line 14
    invoke-static {v2}, Lcom/google/crypto/tink/internal/e;->n([B)Z

    .line 17
    move-result v3

    .line 18
    if-nez v3, :cond_1

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    sget-object v3, Lcom/google/crypto/tink/subtle/u;->e:Lcom/google/crypto/tink/subtle/u;

    .line 23
    const-string v4, "SHA-512"

    .line 25
    invoke-virtual {v3, v4}, Lcom/google/crypto/tink/subtle/u;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 28
    move-result-object v3

    .line 29
    check-cast v3, Ljava/security/MessageDigest;

    .line 31
    invoke-virtual {v3, p1, v1, v0}, Ljava/security/MessageDigest;->update([BII)V

    .line 34
    invoke-virtual {v3, p2}, Ljava/security/MessageDigest;->update([B)V

    .line 37
    invoke-virtual {v3, p0}, Ljava/security/MessageDigest;->update([B)V

    .line 40
    invoke-virtual {v3}, Ljava/security/MessageDigest;->digest()[B

    .line 43
    move-result-object p0

    .line 44
    invoke-static {p0}, Lcom/google/crypto/tink/internal/e;->t([B)V

    .line 47
    invoke-static {p2}, Lcom/google/crypto/tink/internal/e$e;->b([B)Lcom/google/crypto/tink/internal/e$e;

    .line 50
    move-result-object p2

    .line 51
    invoke-static {p0, p2, v2}, Lcom/google/crypto/tink/internal/e;->f([BLcom/google/crypto/tink/internal/e$e;[B)Lcom/google/crypto/tink/internal/e$d;

    .line 54
    move-result-object p0

    .line 55
    invoke-virtual {p0}, Lcom/google/crypto/tink/internal/e$d;->c()[B

    .line 58
    move-result-object p0

    .line 59
    move p2, v1

    .line 60
    :goto_0
    if-ge p2, v0, :cond_3

    .line 62
    aget-byte v2, p0, p2

    .line 64
    aget-byte v3, p1, p2

    .line 66
    if-eq v2, v3, :cond_2

    .line 68
    :goto_1
    return v1

    .line 69
    :cond_2
    add-int/lit8 p2, p2, 0x1

    .line 71
    goto :goto_0

    .line 72
    :cond_3
    const/4 p0, 0x1

    .line 73
    return p0
.end method

.method static synthetic a([J)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/crypto/tink/internal/e;->k([J)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic b([J[J)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Lcom/google/crypto/tink/internal/e;->s([J[J)V

    .line 4
    return-void
.end method

.method static synthetic c([J)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/crypto/tink/internal/e;->m([J)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic d([J[J)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Lcom/google/crypto/tink/internal/e;->r([J[J)V

    .line 4
    return-void
.end method

.method private static e(Lcom/google/crypto/tink/internal/e$c;Lcom/google/crypto/tink/internal/e$e;Lcom/google/crypto/tink/internal/e$a;)V
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "partialXYZT",
            "extended",
            "cached"
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0xa

    .line 3
    new-array v0, v0, [J

    .line 5
    iget-object v1, p0, Lcom/google/crypto/tink/internal/e$c;->a:Lcom/google/crypto/tink/internal/e$d;

    .line 7
    iget-object v1, v1, Lcom/google/crypto/tink/internal/e$d;->a:[J

    .line 9
    iget-object v2, p1, Lcom/google/crypto/tink/internal/e$e;->a:Lcom/google/crypto/tink/internal/e$d;

    .line 11
    iget-object v3, v2, Lcom/google/crypto/tink/internal/e$d;->b:[J

    .line 13
    iget-object v2, v2, Lcom/google/crypto/tink/internal/e$d;->a:[J

    .line 15
    invoke-static {v1, v3, v2}, Lcom/google/crypto/tink/internal/i;->q([J[J[J)V

    .line 18
    iget-object v1, p0, Lcom/google/crypto/tink/internal/e$c;->a:Lcom/google/crypto/tink/internal/e$d;

    .line 20
    iget-object v1, v1, Lcom/google/crypto/tink/internal/e$d;->b:[J

    .line 22
    iget-object v2, p1, Lcom/google/crypto/tink/internal/e$e;->a:Lcom/google/crypto/tink/internal/e$d;

    .line 24
    iget-object v3, v2, Lcom/google/crypto/tink/internal/e$d;->b:[J

    .line 26
    iget-object v2, v2, Lcom/google/crypto/tink/internal/e$d;->a:[J

    .line 28
    invoke-static {v1, v3, v2}, Lcom/google/crypto/tink/internal/i;->o([J[J[J)V

    .line 31
    iget-object v1, p0, Lcom/google/crypto/tink/internal/e$c;->a:Lcom/google/crypto/tink/internal/e$d;

    .line 33
    iget-object v1, v1, Lcom/google/crypto/tink/internal/e$d;->b:[J

    .line 35
    iget-object v2, p2, Lcom/google/crypto/tink/internal/e$a;->b:[J

    .line 37
    invoke-static {v1, v1, v2}, Lcom/google/crypto/tink/internal/i;->f([J[J[J)V

    .line 40
    iget-object v1, p0, Lcom/google/crypto/tink/internal/e$c;->a:Lcom/google/crypto/tink/internal/e$d;

    .line 42
    iget-object v2, v1, Lcom/google/crypto/tink/internal/e$d;->c:[J

    .line 44
    iget-object v1, v1, Lcom/google/crypto/tink/internal/e$d;->a:[J

    .line 46
    iget-object v3, p2, Lcom/google/crypto/tink/internal/e$a;->a:[J

    .line 48
    invoke-static {v2, v1, v3}, Lcom/google/crypto/tink/internal/i;->f([J[J[J)V

    .line 51
    iget-object v1, p0, Lcom/google/crypto/tink/internal/e$c;->b:[J

    .line 53
    iget-object v2, p1, Lcom/google/crypto/tink/internal/e$e;->b:[J

    .line 55
    iget-object v3, p2, Lcom/google/crypto/tink/internal/e$a;->c:[J

    .line 57
    invoke-static {v1, v2, v3}, Lcom/google/crypto/tink/internal/i;->f([J[J[J)V

    .line 60
    iget-object v1, p0, Lcom/google/crypto/tink/internal/e$c;->a:Lcom/google/crypto/tink/internal/e$d;

    .line 62
    iget-object v1, v1, Lcom/google/crypto/tink/internal/e$d;->a:[J

    .line 64
    iget-object p1, p1, Lcom/google/crypto/tink/internal/e$e;->a:Lcom/google/crypto/tink/internal/e$d;

    .line 66
    iget-object p1, p1, Lcom/google/crypto/tink/internal/e$d;->c:[J

    .line 68
    invoke-virtual {p2, v1, p1}, Lcom/google/crypto/tink/internal/e$a;->b([J[J)V

    .line 71
    iget-object p1, p0, Lcom/google/crypto/tink/internal/e$c;->a:Lcom/google/crypto/tink/internal/e$d;

    .line 73
    iget-object p1, p1, Lcom/google/crypto/tink/internal/e$d;->a:[J

    .line 75
    invoke-static {v0, p1, p1}, Lcom/google/crypto/tink/internal/i;->q([J[J[J)V

    .line 78
    iget-object p1, p0, Lcom/google/crypto/tink/internal/e$c;->a:Lcom/google/crypto/tink/internal/e$d;

    .line 80
    iget-object p2, p1, Lcom/google/crypto/tink/internal/e$d;->a:[J

    .line 82
    iget-object v1, p1, Lcom/google/crypto/tink/internal/e$d;->c:[J

    .line 84
    iget-object p1, p1, Lcom/google/crypto/tink/internal/e$d;->b:[J

    .line 86
    invoke-static {p2, v1, p1}, Lcom/google/crypto/tink/internal/i;->o([J[J[J)V

    .line 89
    iget-object p1, p0, Lcom/google/crypto/tink/internal/e$c;->a:Lcom/google/crypto/tink/internal/e$d;

    .line 91
    iget-object p2, p1, Lcom/google/crypto/tink/internal/e$d;->b:[J

    .line 93
    iget-object p1, p1, Lcom/google/crypto/tink/internal/e$d;->c:[J

    .line 95
    invoke-static {p2, p1, p2}, Lcom/google/crypto/tink/internal/i;->q([J[J[J)V

    .line 98
    iget-object p1, p0, Lcom/google/crypto/tink/internal/e$c;->a:Lcom/google/crypto/tink/internal/e$d;

    .line 100
    iget-object p1, p1, Lcom/google/crypto/tink/internal/e$d;->c:[J

    .line 102
    iget-object p2, p0, Lcom/google/crypto/tink/internal/e$c;->b:[J

    .line 104
    invoke-static {p1, v0, p2}, Lcom/google/crypto/tink/internal/i;->q([J[J[J)V

    .line 107
    iget-object p0, p0, Lcom/google/crypto/tink/internal/e$c;->b:[J

    .line 109
    invoke-static {p0, v0, p0}, Lcom/google/crypto/tink/internal/i;->o([J[J[J)V

    .line 112
    return-void
.end method

.method private static f([BLcom/google/crypto/tink/internal/e$e;[B)Lcom/google/crypto/tink/internal/e$d;
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "a",
            "pointA",
            "b"
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    new-array v1, v0, [Lcom/google/crypto/tink/internal/e$b;

    .line 5
    new-instance v2, Lcom/google/crypto/tink/internal/e$b;

    .line 7
    invoke-direct {v2, p1}, Lcom/google/crypto/tink/internal/e$b;-><init>(Lcom/google/crypto/tink/internal/e$e;)V

    .line 10
    const/4 v3, 0x0

    .line 11
    aput-object v2, v1, v3

    .line 13
    new-instance v2, Lcom/google/crypto/tink/internal/e$c;

    .line 15
    invoke-direct {v2}, Lcom/google/crypto/tink/internal/e$c;-><init>()V

    .line 18
    iget-object p1, p1, Lcom/google/crypto/tink/internal/e$e;->a:Lcom/google/crypto/tink/internal/e$d;

    .line 20
    invoke-static {v2, p1}, Lcom/google/crypto/tink/internal/e;->g(Lcom/google/crypto/tink/internal/e$c;Lcom/google/crypto/tink/internal/e$d;)V

    .line 23
    new-instance p1, Lcom/google/crypto/tink/internal/e$e;

    .line 25
    invoke-direct {p1, v2}, Lcom/google/crypto/tink/internal/e$e;-><init>(Lcom/google/crypto/tink/internal/e$c;)V

    .line 28
    const/4 v3, 0x1

    .line 29
    :goto_0
    if-ge v3, v0, :cond_0

    .line 31
    add-int/lit8 v4, v3, -0x1

    .line 33
    aget-object v4, v1, v4

    .line 35
    invoke-static {v2, p1, v4}, Lcom/google/crypto/tink/internal/e;->e(Lcom/google/crypto/tink/internal/e$c;Lcom/google/crypto/tink/internal/e$e;Lcom/google/crypto/tink/internal/e$a;)V

    .line 38
    new-instance v4, Lcom/google/crypto/tink/internal/e$b;

    .line 40
    new-instance v5, Lcom/google/crypto/tink/internal/e$e;

    .line 42
    invoke-direct {v5, v2}, Lcom/google/crypto/tink/internal/e$e;-><init>(Lcom/google/crypto/tink/internal/e$c;)V

    .line 45
    invoke-direct {v4, v5}, Lcom/google/crypto/tink/internal/e$b;-><init>(Lcom/google/crypto/tink/internal/e$e;)V

    .line 48
    aput-object v4, v1, v3

    .line 50
    add-int/lit8 v3, v3, 0x1

    .line 52
    goto :goto_0

    .line 53
    :cond_0
    invoke-static {p0}, Lcom/google/crypto/tink/internal/e;->y([B)[B

    .line 56
    move-result-object p0

    .line 57
    invoke-static {p2}, Lcom/google/crypto/tink/internal/e;->y([B)[B

    .line 60
    move-result-object p1

    .line 61
    new-instance p2, Lcom/google/crypto/tink/internal/e$c;

    .line 63
    sget-object v0, Lcom/google/crypto/tink/internal/e;->e:Lcom/google/crypto/tink/internal/e$c;

    .line 65
    invoke-direct {p2, v0}, Lcom/google/crypto/tink/internal/e$c;-><init>(Lcom/google/crypto/tink/internal/e$c;)V

    .line 68
    new-instance v0, Lcom/google/crypto/tink/internal/e$e;

    .line 70
    invoke-direct {v0}, Lcom/google/crypto/tink/internal/e$e;-><init>()V

    .line 73
    const/16 v2, 0xff

    .line 75
    :goto_1
    if-ltz v2, :cond_2

    .line 77
    aget-byte v3, p0, v2

    .line 79
    if-nez v3, :cond_2

    .line 81
    aget-byte v3, p1, v2

    .line 83
    if-eqz v3, :cond_1

    .line 85
    goto :goto_2

    .line 86
    :cond_1
    add-int/lit8 v2, v2, -0x1

    .line 88
    goto :goto_1

    .line 89
    :cond_2
    :goto_2
    if-ltz v2, :cond_7

    .line 91
    new-instance v3, Lcom/google/crypto/tink/internal/e$d;

    .line 93
    invoke-direct {v3, p2}, Lcom/google/crypto/tink/internal/e$d;-><init>(Lcom/google/crypto/tink/internal/e$c;)V

    .line 96
    invoke-static {p2, v3}, Lcom/google/crypto/tink/internal/e;->g(Lcom/google/crypto/tink/internal/e$c;Lcom/google/crypto/tink/internal/e$d;)V

    .line 99
    aget-byte v3, p0, v2

    .line 101
    if-lez v3, :cond_3

    .line 103
    invoke-static {v0, p2}, Lcom/google/crypto/tink/internal/e$e;->a(Lcom/google/crypto/tink/internal/e$e;Lcom/google/crypto/tink/internal/e$c;)Lcom/google/crypto/tink/internal/e$e;

    .line 106
    aget-byte v3, p0, v2

    .line 108
    div-int/lit8 v3, v3, 0x2

    .line 110
    aget-object v3, v1, v3

    .line 112
    invoke-static {p2, v0, v3}, Lcom/google/crypto/tink/internal/e;->e(Lcom/google/crypto/tink/internal/e$c;Lcom/google/crypto/tink/internal/e$e;Lcom/google/crypto/tink/internal/e$a;)V

    .line 115
    goto :goto_3

    .line 116
    :cond_3
    if-gez v3, :cond_4

    .line 118
    invoke-static {v0, p2}, Lcom/google/crypto/tink/internal/e$e;->a(Lcom/google/crypto/tink/internal/e$e;Lcom/google/crypto/tink/internal/e$c;)Lcom/google/crypto/tink/internal/e$e;

    .line 121
    aget-byte v3, p0, v2

    .line 123
    neg-int v3, v3

    .line 124
    div-int/lit8 v3, v3, 0x2

    .line 126
    aget-object v3, v1, v3

    .line 128
    invoke-static {p2, v0, v3}, Lcom/google/crypto/tink/internal/e;->z(Lcom/google/crypto/tink/internal/e$c;Lcom/google/crypto/tink/internal/e$e;Lcom/google/crypto/tink/internal/e$a;)V

    .line 131
    :cond_4
    :goto_3
    aget-byte v3, p1, v2

    .line 133
    if-lez v3, :cond_5

    .line 135
    invoke-static {v0, p2}, Lcom/google/crypto/tink/internal/e$e;->a(Lcom/google/crypto/tink/internal/e$e;Lcom/google/crypto/tink/internal/e$c;)Lcom/google/crypto/tink/internal/e$e;

    .line 138
    sget-object v3, Lcom/google/crypto/tink/internal/f;->e:[Lcom/google/crypto/tink/internal/e$a;

    .line 140
    aget-byte v4, p1, v2

    .line 142
    div-int/lit8 v4, v4, 0x2

    .line 144
    aget-object v3, v3, v4

    .line 146
    invoke-static {p2, v0, v3}, Lcom/google/crypto/tink/internal/e;->e(Lcom/google/crypto/tink/internal/e$c;Lcom/google/crypto/tink/internal/e$e;Lcom/google/crypto/tink/internal/e$a;)V

    .line 149
    goto :goto_4

    .line 150
    :cond_5
    if-gez v3, :cond_6

    .line 152
    invoke-static {v0, p2}, Lcom/google/crypto/tink/internal/e$e;->a(Lcom/google/crypto/tink/internal/e$e;Lcom/google/crypto/tink/internal/e$c;)Lcom/google/crypto/tink/internal/e$e;

    .line 155
    sget-object v3, Lcom/google/crypto/tink/internal/f;->e:[Lcom/google/crypto/tink/internal/e$a;

    .line 157
    aget-byte v4, p1, v2

    .line 159
    neg-int v4, v4

    .line 160
    div-int/lit8 v4, v4, 0x2

    .line 162
    aget-object v3, v3, v4

    .line 164
    invoke-static {p2, v0, v3}, Lcom/google/crypto/tink/internal/e;->z(Lcom/google/crypto/tink/internal/e$c;Lcom/google/crypto/tink/internal/e$e;Lcom/google/crypto/tink/internal/e$a;)V

    .line 167
    :cond_6
    :goto_4
    add-int/lit8 v2, v2, -0x1

    .line 169
    goto :goto_2

    .line 170
    :cond_7
    new-instance p0, Lcom/google/crypto/tink/internal/e$d;

    .line 172
    invoke-direct {p0, p2}, Lcom/google/crypto/tink/internal/e$d;-><init>(Lcom/google/crypto/tink/internal/e$c;)V

    .line 175
    return-object p0
.end method

.method private static g(Lcom/google/crypto/tink/internal/e$c;Lcom/google/crypto/tink/internal/e$d;)V
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "partialXYZT",
            "p"
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0xa

    .line 3
    new-array v0, v0, [J

    .line 5
    iget-object v1, p0, Lcom/google/crypto/tink/internal/e$c;->a:Lcom/google/crypto/tink/internal/e$d;

    .line 7
    iget-object v1, v1, Lcom/google/crypto/tink/internal/e$d;->a:[J

    .line 9
    iget-object v2, p1, Lcom/google/crypto/tink/internal/e$d;->a:[J

    .line 11
    invoke-static {v1, v2}, Lcom/google/crypto/tink/internal/i;->l([J[J)V

    .line 14
    iget-object v1, p0, Lcom/google/crypto/tink/internal/e$c;->a:Lcom/google/crypto/tink/internal/e$d;

    .line 16
    iget-object v1, v1, Lcom/google/crypto/tink/internal/e$d;->c:[J

    .line 18
    iget-object v2, p1, Lcom/google/crypto/tink/internal/e$d;->b:[J

    .line 20
    invoke-static {v1, v2}, Lcom/google/crypto/tink/internal/i;->l([J[J)V

    .line 23
    iget-object v1, p0, Lcom/google/crypto/tink/internal/e$c;->b:[J

    .line 25
    iget-object v2, p1, Lcom/google/crypto/tink/internal/e$d;->c:[J

    .line 27
    invoke-static {v1, v2}, Lcom/google/crypto/tink/internal/i;->l([J[J)V

    .line 30
    iget-object v1, p0, Lcom/google/crypto/tink/internal/e$c;->b:[J

    .line 32
    invoke-static {v1, v1, v1}, Lcom/google/crypto/tink/internal/i;->q([J[J[J)V

    .line 35
    iget-object v1, p0, Lcom/google/crypto/tink/internal/e$c;->a:Lcom/google/crypto/tink/internal/e$d;

    .line 37
    iget-object v1, v1, Lcom/google/crypto/tink/internal/e$d;->b:[J

    .line 39
    iget-object v2, p1, Lcom/google/crypto/tink/internal/e$d;->a:[J

    .line 41
    iget-object p1, p1, Lcom/google/crypto/tink/internal/e$d;->b:[J

    .line 43
    invoke-static {v1, v2, p1}, Lcom/google/crypto/tink/internal/i;->q([J[J[J)V

    .line 46
    iget-object p1, p0, Lcom/google/crypto/tink/internal/e$c;->a:Lcom/google/crypto/tink/internal/e$d;

    .line 48
    iget-object p1, p1, Lcom/google/crypto/tink/internal/e$d;->b:[J

    .line 50
    invoke-static {v0, p1}, Lcom/google/crypto/tink/internal/i;->l([J[J)V

    .line 53
    iget-object p1, p0, Lcom/google/crypto/tink/internal/e$c;->a:Lcom/google/crypto/tink/internal/e$d;

    .line 55
    iget-object v1, p1, Lcom/google/crypto/tink/internal/e$d;->b:[J

    .line 57
    iget-object v2, p1, Lcom/google/crypto/tink/internal/e$d;->c:[J

    .line 59
    iget-object p1, p1, Lcom/google/crypto/tink/internal/e$d;->a:[J

    .line 61
    invoke-static {v1, v2, p1}, Lcom/google/crypto/tink/internal/i;->q([J[J[J)V

    .line 64
    iget-object p1, p0, Lcom/google/crypto/tink/internal/e$c;->a:Lcom/google/crypto/tink/internal/e$d;

    .line 66
    iget-object v1, p1, Lcom/google/crypto/tink/internal/e$d;->c:[J

    .line 68
    iget-object p1, p1, Lcom/google/crypto/tink/internal/e$d;->a:[J

    .line 70
    invoke-static {v1, v1, p1}, Lcom/google/crypto/tink/internal/i;->o([J[J[J)V

    .line 73
    iget-object p1, p0, Lcom/google/crypto/tink/internal/e$c;->a:Lcom/google/crypto/tink/internal/e$d;

    .line 75
    iget-object v1, p1, Lcom/google/crypto/tink/internal/e$d;->a:[J

    .line 77
    iget-object p1, p1, Lcom/google/crypto/tink/internal/e$d;->b:[J

    .line 79
    invoke-static {v1, v0, p1}, Lcom/google/crypto/tink/internal/i;->o([J[J[J)V

    .line 82
    iget-object p1, p0, Lcom/google/crypto/tink/internal/e$c;->b:[J

    .line 84
    iget-object p0, p0, Lcom/google/crypto/tink/internal/e$c;->a:Lcom/google/crypto/tink/internal/e$d;

    .line 86
    iget-object p0, p0, Lcom/google/crypto/tink/internal/e$d;->c:[J

    .line 88
    invoke-static {p1, p1, p0}, Lcom/google/crypto/tink/internal/i;->o([J[J[J)V

    .line 91
    return-void
.end method

.method private static h(Lcom/google/crypto/tink/internal/e$c;Lcom/google/crypto/tink/internal/e$e;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "partialXYZT",
            "p"
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p1, Lcom/google/crypto/tink/internal/e$e;->a:Lcom/google/crypto/tink/internal/e$d;

    .line 3
    invoke-static {p0, p1}, Lcom/google/crypto/tink/internal/e;->g(Lcom/google/crypto/tink/internal/e$c;Lcom/google/crypto/tink/internal/e$d;)V

    .line 6
    return-void
.end method

.method private static i(II)I
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "a",
            "b"
        }
    .end annotation

    .prologue
    .line 1
    xor-int/2addr p0, p1

    .line 2
    not-int p0, p0

    .line 3
    and-int/lit16 p0, p0, 0xff

    .line 5
    shl-int/lit8 p1, p0, 0x4

    .line 7
    and-int/2addr p0, p1

    .line 8
    shl-int/lit8 p1, p0, 0x2

    .line 10
    and-int/2addr p0, p1

    .line 11
    shl-int/lit8 p1, p0, 0x1

    .line 13
    and-int/2addr p0, p1

    .line 14
    shr-int/lit8 p0, p0, 0x7

    .line 16
    and-int/lit8 p0, p0, 0x1

    .line 18
    return p0
.end method

.method public static j([B)[B
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "privateKey"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/subtle/u;->e:Lcom/google/crypto/tink/subtle/u;

    .line 3
    const-string v1, "SHA-512"

    .line 5
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/subtle/u;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/security/MessageDigest;

    .line 11
    const/16 v1, 0x20

    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-virtual {v0, p0, v2, v1}, Ljava/security/MessageDigest;->update([BII)V

    .line 17
    invoke-virtual {v0}, Ljava/security/MessageDigest;->digest()[B

    .line 20
    move-result-object p0

    .line 21
    aget-byte v0, p0, v2

    .line 23
    and-int/lit16 v0, v0, 0xf8

    .line 25
    int-to-byte v0, v0

    .line 26
    aput-byte v0, p0, v2

    .line 28
    const/16 v0, 0x1f

    .line 30
    aget-byte v1, p0, v0

    .line 32
    and-int/lit8 v1, v1, 0x7f

    .line 34
    int-to-byte v1, v1

    .line 35
    aput-byte v1, p0, v0

    .line 37
    or-int/lit8 v1, v1, 0x40

    .line 39
    int-to-byte v1, v1

    .line 40
    aput-byte v1, p0, v0

    .line 42
    return-object p0
.end method

.method private static k([J)I
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "in"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/crypto/tink/internal/i;->a([J)[B

    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    aget-byte p0, p0, v0

    .line 8
    and-int/lit8 p0, p0, 0x1

    .line 10
    return p0
.end method

.method public static l()V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/internal/f;->a:[J

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 8
    const-string v1, "Could not initialize Ed25519."

    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    throw v0
.end method

.method private static m([J)Z
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "in"
        }
    .end annotation

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    const/4 v1, 0x1

    .line 3
    add-int/2addr v0, v1

    .line 4
    new-array v0, v0, [J

    .line 6
    array-length v2, p0

    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-static {p0, v3, v0, v3, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 11
    invoke-static {v0}, Lcom/google/crypto/tink/internal/i;->i([J)V

    .line 14
    invoke-static {v0}, Lcom/google/crypto/tink/internal/i;->a([J)[B

    .line 17
    move-result-object p0

    .line 18
    move v0, v3

    .line 19
    :goto_0
    const/16 v2, 0x20

    .line 21
    if-ge v0, v2, :cond_1

    .line 23
    aget-byte v2, p0, v0

    .line 25
    if-eqz v2, :cond_0

    .line 27
    return v1

    .line 28
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    return v3
.end method

.method private static n([B)Z
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "s"
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x1f

    .line 3
    :goto_0
    const/4 v1, 0x0

    .line 4
    if-ltz v0, :cond_2

    .line 6
    aget-byte v2, p0, v0

    .line 8
    and-int/lit16 v2, v2, 0xff

    .line 10
    sget-object v3, Lcom/google/crypto/tink/internal/e;->f:[B

    .line 12
    aget-byte v3, v3, v0

    .line 14
    and-int/lit16 v3, v3, 0xff

    .line 16
    if-eq v2, v3, :cond_1

    .line 18
    if-ge v2, v3, :cond_0

    .line 20
    const/4 p0, 0x1

    .line 21
    return p0

    .line 22
    :cond_0
    return v1

    .line 23
    :cond_1
    add-int/lit8 v0, v0, -0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_2
    return v1
.end method

.method private static o([BI)J
    .locals 5
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "in",
            "idx"
        }
    .end annotation

    .prologue
    .line 1
    aget-byte v0, p0, p1

    .line 3
    int-to-long v0, v0

    .line 4
    const-wide/16 v2, 0xff

    .line 6
    and-long/2addr v0, v2

    .line 7
    add-int/lit8 v2, p1, 0x1

    .line 9
    aget-byte v2, p0, v2

    .line 11
    and-int/lit16 v2, v2, 0xff

    .line 13
    int-to-long v2, v2

    .line 14
    const/16 v4, 0x8

    .line 16
    shl-long/2addr v2, v4

    .line 17
    or-long/2addr v0, v2

    .line 18
    add-int/lit8 p1, p1, 0x2

    .line 20
    aget-byte p0, p0, p1

    .line 22
    and-int/lit16 p0, p0, 0xff

    .line 24
    int-to-long p0, p0

    .line 25
    const/16 v2, 0x10

    .line 27
    shl-long/2addr p0, v2

    .line 28
    or-long/2addr p0, v0

    .line 29
    return-wide p0
.end method

.method private static p([BI)J
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "in",
            "idx"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Lcom/google/crypto/tink/internal/e;->o([BI)J

    .line 4
    move-result-wide v0

    .line 5
    add-int/lit8 p1, p1, 0x3

    .line 7
    aget-byte p0, p0, p1

    .line 9
    and-int/lit16 p0, p0, 0xff

    .line 11
    int-to-long p0, p0

    .line 12
    const/16 v2, 0x18

    .line 14
    shl-long/2addr p0, v2

    .line 15
    or-long/2addr p0, v0

    .line 16
    return-wide p0
.end method

.method private static q([B[B[B[B)V
    .locals 90
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "s",
            "a",
            "b",
            "c"
        }
    .end annotation

    .prologue
    move-object/from16 v0, p1

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    const/4 v3, 0x0

    .line 1
    invoke-static {v0, v3}, Lcom/google/crypto/tink/internal/e;->o([BI)J

    move-result-wide v4

    const-wide/32 v6, 0x1fffff

    and-long/2addr v4, v6

    const/4 v8, 0x2

    .line 2
    invoke-static {v0, v8}, Lcom/google/crypto/tink/internal/e;->p([BI)J

    move-result-wide v9

    const/4 v11, 0x5

    shr-long/2addr v9, v11

    and-long/2addr v9, v6

    .line 3
    invoke-static {v0, v11}, Lcom/google/crypto/tink/internal/e;->o([BI)J

    move-result-wide v12

    shr-long/2addr v12, v8

    and-long/2addr v12, v6

    const/4 v14, 0x7

    .line 4
    invoke-static {v0, v14}, Lcom/google/crypto/tink/internal/e;->p([BI)J

    move-result-wide v15

    shr-long/2addr v15, v14

    and-long/2addr v15, v6

    move-wide/from16 v17, v6

    const/16 v6, 0xa

    .line 5
    invoke-static {v0, v6}, Lcom/google/crypto/tink/internal/e;->p([BI)J

    move-result-wide v19

    const/4 v7, 0x4

    shr-long v19, v19, v7

    and-long v19, v19, v17

    move/from16 v21, v7

    const/16 v7, 0xd

    .line 6
    invoke-static {v0, v7}, Lcom/google/crypto/tink/internal/e;->o([BI)J

    move-result-wide v22

    const/16 v24, 0x1

    shr-long v22, v22, v24

    and-long v22, v22, v17

    const/16 v7, 0xf

    .line 7
    invoke-static {v0, v7}, Lcom/google/crypto/tink/internal/e;->p([BI)J

    move-result-wide v26

    const/16 v28, 0x6

    shr-long v26, v26, v28

    and-long v26, v26, v17

    const/16 v7, 0x12

    .line 8
    invoke-static {v0, v7}, Lcom/google/crypto/tink/internal/e;->o([BI)J

    move-result-wide v30

    const/16 v32, 0x3

    shr-long v30, v30, v32

    and-long v30, v30, v17

    const/16 v7, 0x15

    .line 9
    invoke-static {v0, v7}, Lcom/google/crypto/tink/internal/e;->o([BI)J

    move-result-wide v34

    and-long v34, v34, v17

    const/16 v7, 0x17

    .line 10
    invoke-static {v0, v7}, Lcom/google/crypto/tink/internal/e;->p([BI)J

    move-result-wide v37

    shr-long v37, v37, v11

    and-long v37, v37, v17

    const/16 v7, 0x1a

    .line 11
    invoke-static {v0, v7}, Lcom/google/crypto/tink/internal/e;->o([BI)J

    move-result-wide v40

    shr-long v40, v40, v8

    and-long v40, v40, v17

    const/16 v7, 0x1c

    .line 12
    invoke-static {v0, v7}, Lcom/google/crypto/tink/internal/e;->p([BI)J

    move-result-wide v42

    shr-long v42, v42, v14

    .line 13
    invoke-static {v1, v3}, Lcom/google/crypto/tink/internal/e;->o([BI)J

    move-result-wide v44

    and-long v44, v44, v17

    .line 14
    invoke-static {v1, v8}, Lcom/google/crypto/tink/internal/e;->p([BI)J

    move-result-wide v46

    shr-long v46, v46, v11

    and-long v46, v46, v17

    .line 15
    invoke-static {v1, v11}, Lcom/google/crypto/tink/internal/e;->o([BI)J

    move-result-wide v48

    shr-long v48, v48, v8

    and-long v48, v48, v17

    .line 16
    invoke-static {v1, v14}, Lcom/google/crypto/tink/internal/e;->p([BI)J

    move-result-wide v50

    shr-long v50, v50, v14

    and-long v50, v50, v17

    .line 17
    invoke-static {v1, v6}, Lcom/google/crypto/tink/internal/e;->p([BI)J

    move-result-wide v52

    shr-long v52, v52, v21

    and-long v52, v52, v17

    const/16 v0, 0xd

    .line 18
    invoke-static {v1, v0}, Lcom/google/crypto/tink/internal/e;->o([BI)J

    move-result-wide v54

    shr-long v54, v54, v24

    and-long v54, v54, v17

    const/16 v0, 0xf

    .line 19
    invoke-static {v1, v0}, Lcom/google/crypto/tink/internal/e;->p([BI)J

    move-result-wide v56

    shr-long v56, v56, v28

    and-long v56, v56, v17

    const/16 v0, 0x12

    .line 20
    invoke-static {v1, v0}, Lcom/google/crypto/tink/internal/e;->o([BI)J

    move-result-wide v58

    shr-long v58, v58, v32

    and-long v58, v58, v17

    const/16 v0, 0x15

    .line 21
    invoke-static {v1, v0}, Lcom/google/crypto/tink/internal/e;->o([BI)J

    move-result-wide v60

    and-long v60, v60, v17

    const/16 v0, 0x17

    .line 22
    invoke-static {v1, v0}, Lcom/google/crypto/tink/internal/e;->p([BI)J

    move-result-wide v62

    shr-long v62, v62, v11

    and-long v62, v62, v17

    const/16 v0, 0x1a

    .line 23
    invoke-static {v1, v0}, Lcom/google/crypto/tink/internal/e;->o([BI)J

    move-result-wide v64

    shr-long v64, v64, v8

    and-long v64, v64, v17

    const/16 v0, 0x1c

    .line 24
    invoke-static {v1, v0}, Lcom/google/crypto/tink/internal/e;->p([BI)J

    move-result-wide v0

    shr-long/2addr v0, v14

    .line 25
    invoke-static {v2, v3}, Lcom/google/crypto/tink/internal/e;->o([BI)J

    move-result-wide v66

    and-long v66, v66, v17

    .line 26
    invoke-static {v2, v8}, Lcom/google/crypto/tink/internal/e;->p([BI)J

    move-result-wide v68

    shr-long v68, v68, v11

    and-long v68, v68, v17

    .line 27
    invoke-static {v2, v11}, Lcom/google/crypto/tink/internal/e;->o([BI)J

    move-result-wide v70

    shr-long v70, v70, v8

    and-long v70, v70, v17

    .line 28
    invoke-static {v2, v14}, Lcom/google/crypto/tink/internal/e;->p([BI)J

    move-result-wide v72

    shr-long v72, v72, v14

    and-long v72, v72, v17

    .line 29
    invoke-static {v2, v6}, Lcom/google/crypto/tink/internal/e;->p([BI)J

    move-result-wide v74

    shr-long v74, v74, v21

    and-long v74, v74, v17

    const/16 v7, 0xd

    .line 30
    invoke-static {v2, v7}, Lcom/google/crypto/tink/internal/e;->o([BI)J

    move-result-wide v76

    shr-long v76, v76, v24

    and-long v76, v76, v17

    const/16 v7, 0xf

    .line 31
    invoke-static {v2, v7}, Lcom/google/crypto/tink/internal/e;->p([BI)J

    move-result-wide v78

    shr-long v78, v78, v28

    and-long v78, v78, v17

    const/16 v7, 0x12

    .line 32
    invoke-static {v2, v7}, Lcom/google/crypto/tink/internal/e;->o([BI)J

    move-result-wide v80

    shr-long v80, v80, v32

    and-long v80, v80, v17

    const/16 v7, 0x15

    .line 33
    invoke-static {v2, v7}, Lcom/google/crypto/tink/internal/e;->o([BI)J

    move-result-wide v82

    and-long v82, v82, v17

    const/16 v7, 0x17

    .line 34
    invoke-static {v2, v7}, Lcom/google/crypto/tink/internal/e;->p([BI)J

    move-result-wide v84

    shr-long v84, v84, v11

    and-long v84, v84, v17

    const/16 v7, 0x1a

    .line 35
    invoke-static {v2, v7}, Lcom/google/crypto/tink/internal/e;->o([BI)J

    move-result-wide v86

    shr-long v86, v86, v8

    and-long v17, v86, v17

    const/16 v7, 0x1c

    .line 36
    invoke-static {v2, v7}, Lcom/google/crypto/tink/internal/e;->p([BI)J

    move-result-wide v86

    shr-long v86, v86, v14

    mul-long v88, v4, v44

    add-long v88, v88, v66

    mul-long v66, v4, v46

    add-long v66, v66, v68

    mul-long v68, v9, v44

    add-long v68, v68, v66

    mul-long v66, v4, v48

    add-long v66, v66, v70

    mul-long v70, v9, v46

    add-long v70, v70, v66

    mul-long v66, v12, v44

    add-long v66, v66, v70

    mul-long v70, v4, v50

    add-long v70, v70, v72

    mul-long v72, v9, v48

    add-long v72, v72, v70

    mul-long v70, v12, v46

    add-long v70, v70, v72

    mul-long v72, v15, v44

    add-long v72, v72, v70

    mul-long v70, v4, v52

    add-long v70, v70, v74

    mul-long v74, v9, v50

    add-long v74, v74, v70

    mul-long v70, v12, v48

    add-long v70, v70, v74

    mul-long v74, v15, v46

    add-long v74, v74, v70

    mul-long v70, v19, v44

    add-long v70, v70, v74

    mul-long v74, v4, v54

    add-long v74, v74, v76

    mul-long v76, v9, v52

    add-long v76, v76, v74

    mul-long v74, v12, v50

    add-long v74, v74, v76

    mul-long v76, v15, v48

    add-long v76, v76, v74

    mul-long v74, v19, v46

    add-long v74, v74, v76

    mul-long v76, v22, v44

    add-long v76, v76, v74

    mul-long v74, v4, v56

    add-long v74, v74, v78

    mul-long v78, v9, v54

    add-long v78, v78, v74

    mul-long v74, v12, v52

    add-long v74, v74, v78

    mul-long v78, v15, v50

    add-long v78, v78, v74

    mul-long v74, v19, v48

    add-long v74, v74, v78

    mul-long v78, v22, v46

    add-long v78, v78, v74

    mul-long v74, v26, v44

    add-long v74, v74, v78

    mul-long v78, v4, v58

    add-long v78, v78, v80

    mul-long v80, v9, v56

    add-long v80, v80, v78

    mul-long v78, v12, v54

    add-long v78, v78, v80

    mul-long v80, v15, v52

    add-long v80, v80, v78

    mul-long v78, v19, v50

    add-long v78, v78, v80

    mul-long v80, v22, v48

    add-long v80, v80, v78

    mul-long v78, v26, v46

    add-long v78, v78, v80

    mul-long v80, v30, v44

    add-long v80, v80, v78

    mul-long v78, v4, v60

    add-long v78, v78, v82

    mul-long v82, v9, v58

    add-long v82, v82, v78

    mul-long v78, v12, v56

    add-long v78, v78, v82

    mul-long v82, v15, v54

    add-long v82, v82, v78

    mul-long v78, v19, v52

    add-long v78, v78, v82

    mul-long v82, v22, v50

    add-long v82, v82, v78

    mul-long v78, v26, v48

    add-long v78, v78, v82

    mul-long v82, v30, v46

    add-long v82, v82, v78

    mul-long v78, v34, v44

    add-long v78, v78, v82

    mul-long v82, v4, v62

    add-long v82, v82, v84

    mul-long v84, v9, v60

    add-long v84, v84, v82

    mul-long v82, v12, v58

    add-long v82, v82, v84

    mul-long v84, v15, v56

    add-long v84, v84, v82

    mul-long v82, v19, v54

    add-long v82, v82, v84

    mul-long v84, v22, v52

    add-long v84, v84, v82

    mul-long v82, v26, v50

    add-long v82, v82, v84

    mul-long v84, v30, v48

    add-long v84, v84, v82

    mul-long v82, v34, v46

    add-long v82, v82, v84

    mul-long v84, v37, v44

    add-long v84, v84, v82

    mul-long v82, v4, v64

    add-long v82, v82, v17

    mul-long v17, v9, v62

    add-long v17, v17, v82

    mul-long v82, v12, v60

    add-long v82, v82, v17

    mul-long v17, v15, v58

    add-long v17, v17, v82

    mul-long v82, v19, v56

    add-long v82, v82, v17

    mul-long v17, v22, v54

    add-long v17, v17, v82

    mul-long v82, v26, v52

    add-long v82, v82, v17

    mul-long v17, v30, v50

    add-long v17, v17, v82

    mul-long v82, v34, v48

    add-long v82, v82, v17

    mul-long v17, v37, v46

    add-long v17, v17, v82

    mul-long v82, v40, v44

    add-long v82, v82, v17

    mul-long/2addr v4, v0

    add-long v4, v4, v86

    mul-long v17, v9, v64

    add-long v17, v17, v4

    mul-long v4, v12, v62

    add-long v4, v4, v17

    mul-long v17, v15, v60

    add-long v17, v17, v4

    mul-long v4, v19, v58

    add-long v4, v4, v17

    mul-long v17, v22, v56

    add-long v17, v17, v4

    mul-long v4, v26, v54

    add-long v4, v4, v17

    mul-long v17, v30, v52

    add-long v17, v17, v4

    mul-long v4, v34, v50

    add-long v4, v4, v17

    mul-long v17, v37, v48

    add-long v17, v17, v4

    mul-long v4, v40, v46

    add-long v4, v4, v17

    mul-long v44, v44, v42

    add-long v44, v44, v4

    mul-long/2addr v9, v0

    mul-long v4, v12, v64

    add-long/2addr v4, v9

    mul-long v9, v15, v62

    add-long/2addr v9, v4

    mul-long v4, v19, v60

    add-long/2addr v4, v9

    mul-long v9, v22, v58

    add-long/2addr v9, v4

    mul-long v4, v26, v56

    add-long/2addr v4, v9

    mul-long v9, v30, v54

    add-long/2addr v9, v4

    mul-long v4, v34, v52

    add-long/2addr v4, v9

    mul-long v9, v37, v50

    add-long/2addr v9, v4

    mul-long v4, v40, v48

    add-long/2addr v4, v9

    mul-long v46, v46, v42

    add-long v46, v46, v4

    mul-long/2addr v12, v0

    mul-long v4, v15, v64

    add-long/2addr v4, v12

    mul-long v9, v19, v62

    add-long/2addr v9, v4

    mul-long v4, v22, v60

    add-long/2addr v4, v9

    mul-long v9, v26, v58

    add-long/2addr v9, v4

    mul-long v4, v30, v56

    add-long/2addr v4, v9

    mul-long v9, v34, v54

    add-long/2addr v9, v4

    mul-long v4, v37, v52

    add-long/2addr v4, v9

    mul-long v9, v40, v50

    add-long/2addr v9, v4

    mul-long v48, v48, v42

    add-long v48, v48, v9

    mul-long/2addr v15, v0

    mul-long v4, v19, v64

    add-long/2addr v4, v15

    mul-long v9, v22, v62

    add-long/2addr v9, v4

    mul-long v4, v26, v60

    add-long/2addr v4, v9

    mul-long v9, v30, v58

    add-long/2addr v9, v4

    mul-long v4, v34, v56

    add-long/2addr v4, v9

    mul-long v9, v37, v54

    add-long/2addr v9, v4

    mul-long v4, v40, v52

    add-long/2addr v4, v9

    mul-long v50, v50, v42

    add-long v50, v50, v4

    mul-long v19, v19, v0

    mul-long v4, v22, v64

    add-long v4, v4, v19

    mul-long v9, v26, v62

    add-long/2addr v9, v4

    mul-long v4, v30, v60

    add-long/2addr v4, v9

    mul-long v9, v34, v58

    add-long/2addr v9, v4

    mul-long v4, v37, v56

    add-long/2addr v4, v9

    mul-long v9, v40, v54

    add-long/2addr v9, v4

    mul-long v52, v52, v42

    add-long v52, v52, v9

    mul-long v22, v22, v0

    mul-long v4, v26, v64

    add-long v4, v4, v22

    mul-long v9, v30, v62

    add-long/2addr v9, v4

    mul-long v4, v34, v60

    add-long/2addr v4, v9

    mul-long v9, v37, v58

    add-long/2addr v9, v4

    mul-long v4, v40, v56

    add-long/2addr v4, v9

    mul-long v54, v54, v42

    add-long v54, v54, v4

    mul-long v26, v26, v0

    mul-long v4, v30, v64

    add-long v4, v4, v26

    mul-long v9, v34, v62

    add-long/2addr v9, v4

    mul-long v4, v37, v60

    add-long/2addr v4, v9

    mul-long v9, v40, v58

    add-long/2addr v9, v4

    mul-long v56, v56, v42

    add-long v56, v56, v9

    mul-long v30, v30, v0

    mul-long v4, v34, v64

    add-long v4, v4, v30

    mul-long v9, v37, v62

    add-long/2addr v9, v4

    mul-long v4, v40, v60

    add-long/2addr v4, v9

    mul-long v58, v58, v42

    add-long v58, v58, v4

    mul-long v34, v34, v0

    mul-long v4, v37, v64

    add-long v4, v4, v34

    mul-long v9, v40, v62

    add-long/2addr v9, v4

    mul-long v60, v60, v42

    add-long v60, v60, v9

    mul-long v37, v37, v0

    mul-long v4, v40, v64

    add-long v4, v4, v37

    mul-long v62, v62, v42

    add-long v62, v62, v4

    mul-long v40, v40, v0

    mul-long v64, v64, v42

    add-long v64, v64, v40

    mul-long v42, v42, v0

    const-wide/32 v0, 0x100000

    add-long v4, v88, v0

    const/16 v36, 0x15

    shr-long v4, v4, v36

    add-long v68, v68, v4

    shl-long v4, v4, v36

    sub-long v88, v88, v4

    add-long v4, v66, v0

    shr-long v4, v4, v36

    add-long v72, v72, v4

    shl-long v4, v4, v36

    sub-long v66, v66, v4

    add-long v4, v70, v0

    shr-long v4, v4, v36

    add-long v76, v76, v4

    shl-long v4, v4, v36

    sub-long v70, v70, v4

    add-long v4, v74, v0

    shr-long v4, v4, v36

    add-long v80, v80, v4

    shl-long v4, v4, v36

    sub-long v74, v74, v4

    add-long v4, v78, v0

    shr-long v4, v4, v36

    add-long v84, v84, v4

    shl-long v4, v4, v36

    sub-long v78, v78, v4

    add-long v4, v82, v0

    shr-long v4, v4, v36

    add-long v44, v44, v4

    shl-long v4, v4, v36

    sub-long v82, v82, v4

    add-long v4, v46, v0

    shr-long v4, v4, v36

    add-long v48, v48, v4

    shl-long v4, v4, v36

    sub-long v46, v46, v4

    add-long v4, v50, v0

    shr-long v4, v4, v36

    add-long v52, v52, v4

    shl-long v4, v4, v36

    sub-long v50, v50, v4

    add-long v4, v54, v0

    shr-long v4, v4, v36

    add-long v56, v56, v4

    shl-long v4, v4, v36

    sub-long v54, v54, v4

    add-long v4, v58, v0

    shr-long v4, v4, v36

    add-long v60, v60, v4

    shl-long v4, v4, v36

    sub-long v58, v58, v4

    add-long v4, v62, v0

    shr-long v4, v4, v36

    add-long v64, v64, v4

    shl-long v4, v4, v36

    sub-long v62, v62, v4

    add-long v4, v42, v0

    shr-long v4, v4, v36

    shl-long v9, v4, v36

    sub-long v42, v42, v9

    add-long v9, v68, v0

    shr-long v9, v9, v36

    add-long v66, v66, v9

    shl-long v9, v9, v36

    sub-long v68, v68, v9

    add-long v9, v72, v0

    shr-long v9, v9, v36

    add-long v70, v70, v9

    shl-long v9, v9, v36

    sub-long v72, v72, v9

    add-long v9, v76, v0

    shr-long v9, v9, v36

    add-long v74, v74, v9

    shl-long v9, v9, v36

    sub-long v76, v76, v9

    add-long v9, v80, v0

    shr-long v9, v9, v36

    add-long v78, v78, v9

    shl-long v9, v9, v36

    sub-long v80, v80, v9

    add-long v9, v84, v0

    shr-long v9, v9, v36

    add-long v82, v82, v9

    shl-long v9, v9, v36

    sub-long v84, v84, v9

    add-long v9, v44, v0

    shr-long v9, v9, v36

    add-long v46, v46, v9

    shl-long v9, v9, v36

    sub-long v44, v44, v9

    add-long v9, v48, v0

    shr-long v9, v9, v36

    add-long v50, v50, v9

    shl-long v9, v9, v36

    sub-long v48, v48, v9

    add-long v9, v52, v0

    shr-long v9, v9, v36

    add-long v54, v54, v9

    shl-long v9, v9, v36

    sub-long v52, v52, v9

    add-long v9, v56, v0

    shr-long v9, v9, v36

    add-long v58, v58, v9

    shl-long v9, v9, v36

    sub-long v56, v56, v9

    add-long v9, v60, v0

    shr-long v9, v9, v36

    add-long v62, v62, v9

    shl-long v9, v9, v36

    sub-long v60, v60, v9

    add-long v9, v64, v0

    shr-long v9, v9, v36

    add-long v42, v42, v9

    shl-long v9, v9, v36

    sub-long v64, v64, v9

    const-wide/32 v9, 0xa2c13

    mul-long v12, v4, v9

    add-long v12, v12, v44

    const-wide/32 v15, 0x72d18

    mul-long v17, v4, v15

    add-long v17, v17, v46

    const-wide/32 v19, 0x9fb67

    mul-long v22, v4, v19

    add-long v22, v22, v48

    const-wide/32 v26, 0xf39ad

    mul-long v30, v4, v26

    sub-long v50, v50, v30

    const-wide/32 v30, 0x215d1

    mul-long v34, v4, v30

    add-long v34, v34, v52

    const-wide/32 v37, 0xa6f7d

    mul-long v4, v4, v37

    sub-long v54, v54, v4

    mul-long v4, v42, v9

    add-long v4, v4, v82

    mul-long v40, v42, v15

    add-long v40, v40, v12

    mul-long v12, v42, v19

    add-long v12, v12, v17

    mul-long v17, v42, v26

    sub-long v22, v22, v17

    mul-long v17, v42, v30

    add-long v17, v17, v50

    mul-long v42, v42, v37

    sub-long v34, v34, v42

    mul-long v42, v64, v9

    add-long v42, v42, v84

    mul-long v44, v64, v15

    add-long v44, v44, v4

    mul-long v4, v64, v19

    add-long v4, v4, v40

    mul-long v40, v64, v26

    sub-long v12, v12, v40

    mul-long v40, v64, v30

    add-long v40, v40, v22

    mul-long v64, v64, v37

    sub-long v17, v17, v64

    mul-long v22, v62, v9

    add-long v22, v22, v78

    mul-long v46, v62, v15

    add-long v46, v46, v42

    mul-long v42, v62, v19

    add-long v42, v42, v44

    mul-long v44, v62, v26

    sub-long v4, v4, v44

    mul-long v44, v62, v30

    add-long v44, v44, v12

    mul-long v62, v62, v37

    sub-long v40, v40, v62

    mul-long v12, v60, v9

    add-long v12, v12, v80

    mul-long v48, v60, v15

    add-long v48, v48, v22

    mul-long v22, v60, v19

    add-long v22, v22, v46

    mul-long v46, v60, v26

    sub-long v42, v42, v46

    mul-long v46, v60, v30

    add-long v46, v46, v4

    mul-long v60, v60, v37

    sub-long v44, v44, v60

    mul-long v4, v58, v9

    add-long v4, v4, v74

    mul-long v50, v58, v15

    add-long v50, v50, v12

    mul-long v12, v58, v19

    add-long v12, v12, v48

    mul-long v48, v58, v26

    sub-long v22, v22, v48

    mul-long v48, v58, v30

    add-long v48, v48, v42

    mul-long v58, v58, v37

    sub-long v46, v46, v58

    add-long v42, v4, v0

    const/16 v36, 0x15

    shr-long v42, v42, v36

    add-long v50, v50, v42

    shl-long v42, v42, v36

    sub-long v4, v4, v42

    add-long v42, v12, v0

    shr-long v42, v42, v36

    add-long v22, v22, v42

    shl-long v42, v42, v36

    sub-long v12, v12, v42

    add-long v42, v48, v0

    shr-long v42, v42, v36

    add-long v46, v46, v42

    shl-long v42, v42, v36

    sub-long v48, v48, v42

    add-long v42, v44, v0

    shr-long v42, v42, v36

    add-long v40, v40, v42

    shl-long v42, v42, v36

    sub-long v44, v44, v42

    add-long v42, v17, v0

    shr-long v42, v42, v36

    add-long v34, v34, v42

    shl-long v42, v42, v36

    sub-long v17, v17, v42

    add-long v42, v54, v0

    shr-long v42, v42, v36

    add-long v56, v56, v42

    shl-long v42, v42, v36

    sub-long v54, v54, v42

    add-long v42, v50, v0

    shr-long v42, v42, v36

    add-long v12, v12, v42

    shl-long v42, v42, v36

    sub-long v50, v50, v42

    add-long v42, v22, v0

    shr-long v42, v42, v36

    add-long v48, v48, v42

    shl-long v42, v42, v36

    sub-long v22, v22, v42

    add-long v42, v46, v0

    shr-long v42, v42, v36

    add-long v44, v44, v42

    shl-long v42, v42, v36

    sub-long v46, v46, v42

    add-long v42, v40, v0

    shr-long v42, v42, v36

    add-long v17, v17, v42

    shl-long v42, v42, v36

    sub-long v40, v40, v42

    add-long v42, v34, v0

    shr-long v42, v42, v36

    add-long v54, v54, v42

    shl-long v42, v42, v36

    sub-long v34, v34, v42

    mul-long v42, v56, v9

    add-long v42, v42, v76

    mul-long v52, v56, v15

    add-long v52, v52, v4

    mul-long v4, v56, v19

    add-long v4, v4, v50

    mul-long v50, v56, v26

    sub-long v12, v12, v50

    mul-long v50, v56, v30

    add-long v50, v50, v22

    mul-long v56, v56, v37

    sub-long v48, v48, v56

    mul-long v22, v54, v9

    add-long v22, v22, v70

    mul-long v56, v54, v15

    add-long v56, v56, v42

    mul-long v42, v54, v19

    add-long v42, v42, v52

    mul-long v52, v54, v26

    sub-long v4, v4, v52

    mul-long v52, v54, v30

    add-long v52, v52, v12

    mul-long v54, v54, v37

    sub-long v50, v50, v54

    mul-long v12, v34, v9

    add-long v12, v12, v72

    mul-long v54, v34, v15

    add-long v54, v54, v22

    mul-long v22, v34, v19

    add-long v22, v22, v56

    mul-long v56, v34, v26

    sub-long v42, v42, v56

    mul-long v56, v34, v30

    add-long v56, v56, v4

    mul-long v34, v34, v37

    sub-long v52, v52, v34

    mul-long v4, v17, v9

    add-long v4, v4, v66

    mul-long v34, v17, v15

    add-long v34, v34, v12

    mul-long v12, v17, v19

    add-long v12, v12, v54

    mul-long v54, v17, v26

    sub-long v22, v22, v54

    mul-long v54, v17, v30

    add-long v54, v54, v42

    mul-long v17, v17, v37

    sub-long v56, v56, v17

    mul-long v17, v40, v9

    add-long v17, v17, v68

    mul-long v42, v40, v15

    add-long v42, v42, v4

    mul-long v4, v40, v19

    add-long v4, v4, v34

    mul-long v34, v40, v26

    sub-long v12, v12, v34

    mul-long v34, v40, v30

    add-long v34, v34, v22

    mul-long v40, v40, v37

    sub-long v54, v54, v40

    mul-long v22, v44, v9

    add-long v22, v22, v88

    mul-long v40, v44, v15

    add-long v40, v40, v17

    mul-long v17, v44, v19

    add-long v17, v17, v42

    mul-long v42, v44, v26

    sub-long v4, v4, v42

    mul-long v42, v44, v30

    add-long v42, v42, v12

    mul-long v44, v44, v37

    sub-long v34, v34, v44

    add-long v12, v22, v0

    const/16 v36, 0x15

    shr-long v12, v12, v36

    add-long v40, v40, v12

    shl-long v12, v12, v36

    sub-long v22, v22, v12

    add-long v12, v17, v0

    shr-long v12, v12, v36

    add-long/2addr v4, v12

    shl-long v12, v12, v36

    sub-long v17, v17, v12

    add-long v12, v42, v0

    shr-long v12, v12, v36

    add-long v34, v34, v12

    shl-long v12, v12, v36

    sub-long v42, v42, v12

    add-long v12, v54, v0

    shr-long v12, v12, v36

    add-long v56, v56, v12

    shl-long v12, v12, v36

    sub-long v54, v54, v12

    add-long v12, v52, v0

    shr-long v12, v12, v36

    add-long v50, v50, v12

    shl-long v12, v12, v36

    sub-long v52, v52, v12

    add-long v12, v48, v0

    shr-long v12, v12, v36

    add-long v46, v46, v12

    shl-long v12, v12, v36

    sub-long v48, v48, v12

    add-long v12, v40, v0

    shr-long v12, v12, v36

    add-long v17, v17, v12

    shl-long v12, v12, v36

    sub-long v40, v40, v12

    add-long v12, v4, v0

    shr-long v12, v12, v36

    add-long v42, v42, v12

    shl-long v12, v12, v36

    sub-long/2addr v4, v12

    add-long v12, v34, v0

    shr-long v12, v12, v36

    add-long v54, v54, v12

    shl-long v12, v12, v36

    sub-long v34, v34, v12

    add-long v12, v56, v0

    shr-long v12, v12, v36

    add-long v52, v52, v12

    shl-long v12, v12, v36

    sub-long v56, v56, v12

    add-long v12, v50, v0

    shr-long v12, v12, v36

    add-long v48, v48, v12

    shl-long v12, v12, v36

    sub-long v50, v50, v12

    add-long v0, v46, v0

    shr-long v0, v0, v36

    shl-long v12, v0, v36

    sub-long v46, v46, v12

    mul-long v12, v0, v9

    add-long v12, v12, v22

    mul-long v22, v0, v15

    add-long v22, v22, v40

    mul-long v40, v0, v19

    add-long v40, v40, v17

    mul-long v17, v0, v26

    sub-long v4, v4, v17

    mul-long v17, v0, v30

    add-long v17, v17, v42

    mul-long v0, v0, v37

    sub-long v34, v34, v0

    const/16 v36, 0x15

    shr-long v0, v12, v36

    add-long v22, v22, v0

    shl-long v0, v0, v36

    sub-long/2addr v12, v0

    shr-long v0, v22, v36

    add-long v40, v40, v0

    shl-long v0, v0, v36

    sub-long v22, v22, v0

    shr-long v0, v40, v36

    add-long/2addr v4, v0

    shl-long v0, v0, v36

    sub-long v40, v40, v0

    shr-long v0, v4, v36

    add-long v17, v17, v0

    shl-long v0, v0, v36

    sub-long/2addr v4, v0

    shr-long v0, v17, v36

    add-long v34, v34, v0

    shl-long v0, v0, v36

    sub-long v17, v17, v0

    shr-long v0, v34, v36

    add-long v54, v54, v0

    shl-long v0, v0, v36

    sub-long v34, v34, v0

    shr-long v0, v54, v36

    add-long v56, v56, v0

    shl-long v0, v0, v36

    sub-long v54, v54, v0

    shr-long v0, v56, v36

    add-long v52, v52, v0

    shl-long v0, v0, v36

    sub-long v56, v56, v0

    shr-long v0, v52, v36

    add-long v50, v50, v0

    shl-long v0, v0, v36

    sub-long v52, v52, v0

    shr-long v0, v50, v36

    add-long v48, v48, v0

    shl-long v0, v0, v36

    sub-long v50, v50, v0

    shr-long v0, v48, v36

    add-long v46, v46, v0

    shl-long v0, v0, v36

    sub-long v48, v48, v0

    shr-long v0, v46, v36

    shl-long v42, v0, v36

    sub-long v46, v46, v42

    mul-long/2addr v9, v0

    add-long/2addr v9, v12

    mul-long/2addr v15, v0

    add-long v15, v15, v22

    mul-long v19, v19, v0

    add-long v19, v19, v40

    mul-long v26, v26, v0

    sub-long v4, v4, v26

    mul-long v30, v30, v0

    add-long v30, v30, v17

    mul-long v0, v0, v37

    sub-long v34, v34, v0

    const/16 v36, 0x15

    shr-long v0, v9, v36

    add-long/2addr v15, v0

    shl-long v0, v0, v36

    sub-long/2addr v9, v0

    shr-long v0, v15, v36

    add-long v19, v19, v0

    shl-long v0, v0, v36

    sub-long/2addr v15, v0

    shr-long v0, v19, v36

    add-long/2addr v4, v0

    shl-long v0, v0, v36

    sub-long v19, v19, v0

    shr-long v0, v4, v36

    add-long v30, v30, v0

    shl-long v0, v0, v36

    sub-long/2addr v4, v0

    shr-long v0, v30, v36

    add-long v34, v34, v0

    shl-long v0, v0, v36

    sub-long v30, v30, v0

    shr-long v0, v34, v36

    add-long v54, v54, v0

    shl-long v0, v0, v36

    sub-long v34, v34, v0

    shr-long v0, v54, v36

    add-long v56, v56, v0

    shl-long v0, v0, v36

    sub-long v54, v54, v0

    shr-long v0, v56, v36

    add-long v52, v52, v0

    shl-long v0, v0, v36

    sub-long v56, v56, v0

    shr-long v0, v52, v36

    add-long v50, v50, v0

    shl-long v0, v0, v36

    sub-long v0, v52, v0

    shr-long v12, v50, v36

    add-long v48, v48, v12

    shl-long v12, v12, v36

    sub-long v50, v50, v12

    shr-long v12, v48, v36

    add-long v46, v46, v12

    shl-long v12, v12, v36

    sub-long v48, v48, v12

    long-to-int v2, v9

    int-to-byte v2, v2

    .line 37
    aput-byte v2, p0, v3

    const/16 v2, 0x8

    shr-long v2, v9, v2

    long-to-int v2, v2

    int-to-byte v2, v2

    .line 38
    aput-byte v2, p0, v24

    const/16 v2, 0x10

    shr-long v2, v9, v2

    shl-long v9, v15, v11

    or-long/2addr v2, v9

    long-to-int v2, v2

    int-to-byte v2, v2

    .line 39
    aput-byte v2, p0, v8

    shr-long v2, v15, v32

    long-to-int v2, v2

    int-to-byte v2, v2

    .line 40
    aput-byte v2, p0, v32

    const/16 v2, 0xb

    shr-long v2, v15, v2

    long-to-int v2, v2

    int-to-byte v2, v2

    .line 41
    aput-byte v2, p0, v21

    const/16 v2, 0x13

    shr-long v2, v15, v2

    shl-long v9, v19, v8

    or-long/2addr v2, v9

    long-to-int v2, v2

    int-to-byte v2, v2

    .line 42
    aput-byte v2, p0, v11

    shr-long v2, v19, v28

    long-to-int v2, v2

    int-to-byte v2, v2

    .line 43
    aput-byte v2, p0, v28

    const/16 v2, 0xe

    shr-long v2, v19, v2

    shl-long v9, v4, v14

    or-long/2addr v2, v9

    long-to-int v2, v2

    int-to-byte v2, v2

    .line 44
    aput-byte v2, p0, v14

    shr-long v2, v4, v24

    long-to-int v2, v2

    int-to-byte v2, v2

    const/16 v3, 0x8

    .line 45
    aput-byte v2, p0, v3

    const/16 v2, 0x9

    shr-long v2, v4, v2

    long-to-int v2, v2

    int-to-byte v2, v2

    const/16 v3, 0x9

    .line 46
    aput-byte v2, p0, v3

    const/16 v2, 0x11

    shr-long v2, v4, v2

    shl-long v4, v30, v21

    or-long/2addr v2, v4

    long-to-int v2, v2

    int-to-byte v2, v2

    .line 47
    aput-byte v2, p0, v6

    shr-long v2, v30, v21

    long-to-int v2, v2

    int-to-byte v2, v2

    const/16 v3, 0xb

    .line 48
    aput-byte v2, p0, v3

    const/16 v2, 0xc

    shr-long v2, v30, v2

    long-to-int v2, v2

    int-to-byte v2, v2

    const/16 v3, 0xc

    .line 49
    aput-byte v2, p0, v3

    const/16 v2, 0x14

    shr-long v2, v30, v2

    shl-long v4, v34, v24

    or-long/2addr v2, v4

    long-to-int v2, v2

    int-to-byte v2, v2

    const/16 v25, 0xd

    .line 50
    aput-byte v2, p0, v25

    shr-long v2, v34, v14

    long-to-int v2, v2

    int-to-byte v2, v2

    const/16 v3, 0xe

    .line 51
    aput-byte v2, p0, v3

    const/16 v29, 0xf

    shr-long v2, v34, v29

    shl-long v4, v54, v28

    or-long/2addr v2, v4

    long-to-int v2, v2

    int-to-byte v2, v2

    .line 52
    aput-byte v2, p0, v29

    shr-long v2, v54, v8

    long-to-int v2, v2

    int-to-byte v2, v2

    const/16 v3, 0x10

    .line 53
    aput-byte v2, p0, v3

    shr-long v2, v54, v6

    long-to-int v2, v2

    int-to-byte v2, v2

    const/16 v3, 0x11

    .line 54
    aput-byte v2, p0, v3

    const/16 v33, 0x12

    shr-long v2, v54, v33

    shl-long v4, v56, v32

    or-long/2addr v2, v4

    long-to-int v2, v2

    int-to-byte v2, v2

    .line 55
    aput-byte v2, p0, v33

    shr-long v2, v56, v11

    long-to-int v2, v2

    int-to-byte v2, v2

    const/16 v3, 0x13

    .line 56
    aput-byte v2, p0, v3

    const/16 v25, 0xd

    shr-long v2, v56, v25

    long-to-int v2, v2

    int-to-byte v2, v2

    const/16 v3, 0x14

    .line 57
    aput-byte v2, p0, v3

    long-to-int v2, v0

    int-to-byte v2, v2

    const/16 v36, 0x15

    .line 58
    aput-byte v2, p0, v36

    const/16 v2, 0x8

    shr-long v2, v0, v2

    long-to-int v2, v2

    int-to-byte v2, v2

    const/16 v3, 0x16

    .line 59
    aput-byte v2, p0, v3

    const/16 v2, 0x10

    shr-long/2addr v0, v2

    shl-long v2, v50, v11

    or-long/2addr v0, v2

    long-to-int v0, v0

    int-to-byte v0, v0

    const/16 v39, 0x17

    .line 60
    aput-byte v0, p0, v39

    shr-long v0, v50, v32

    long-to-int v0, v0

    int-to-byte v0, v0

    const/16 v1, 0x18

    .line 61
    aput-byte v0, p0, v1

    const/16 v0, 0xb

    shr-long v0, v50, v0

    long-to-int v0, v0

    int-to-byte v0, v0

    const/16 v1, 0x19

    .line 62
    aput-byte v0, p0, v1

    const/16 v0, 0x13

    shr-long v0, v50, v0

    shl-long v2, v48, v8

    or-long/2addr v0, v2

    long-to-int v0, v0

    int-to-byte v0, v0

    const/16 v1, 0x1a

    .line 63
    aput-byte v0, p0, v1

    shr-long v0, v48, v28

    long-to-int v0, v0

    int-to-byte v0, v0

    const/16 v1, 0x1b

    .line 64
    aput-byte v0, p0, v1

    const/16 v0, 0xe

    shr-long v0, v48, v0

    shl-long v2, v46, v14

    or-long/2addr v0, v2

    long-to-int v0, v0

    int-to-byte v0, v0

    const/16 v1, 0x1c

    .line 65
    aput-byte v0, p0, v1

    shr-long v0, v46, v24

    long-to-int v0, v0

    int-to-byte v0, v0

    const/16 v1, 0x1d

    .line 66
    aput-byte v0, p0, v1

    const/16 v0, 0x9

    shr-long v0, v46, v0

    long-to-int v0, v0

    int-to-byte v0, v0

    const/16 v1, 0x1e

    .line 67
    aput-byte v0, p0, v1

    const/16 v0, 0x11

    shr-long v0, v46, v0

    long-to-int v0, v0

    int-to-byte v0, v0

    const/16 v1, 0x1f

    .line 68
    aput-byte v0, p0, v1

    return-void
.end method

.method private static r([J[J)V
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "out",
            "in"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    array-length v1, p1

    .line 3
    if-ge v0, v1, :cond_0

    .line 5
    aget-wide v1, p1, v0

    .line 7
    neg-long v1, v1

    .line 8
    aput-wide v1, p0, v0

    .line 10
    add-int/lit8 v0, v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    return-void
.end method

.method private static s([J[J)V
    .locals 7
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "out",
            "in"
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0xa

    .line 3
    new-array v1, v0, [J

    .line 5
    new-array v2, v0, [J

    .line 7
    new-array v3, v0, [J

    .line 9
    invoke-static {v1, p1}, Lcom/google/crypto/tink/internal/i;->l([J[J)V

    .line 12
    invoke-static {v2, v1}, Lcom/google/crypto/tink/internal/i;->l([J[J)V

    .line 15
    invoke-static {v2, v2}, Lcom/google/crypto/tink/internal/i;->l([J[J)V

    .line 18
    invoke-static {v2, p1, v2}, Lcom/google/crypto/tink/internal/i;->f([J[J[J)V

    .line 21
    invoke-static {v1, v1, v2}, Lcom/google/crypto/tink/internal/i;->f([J[J[J)V

    .line 24
    invoke-static {v1, v1}, Lcom/google/crypto/tink/internal/i;->l([J[J)V

    .line 27
    invoke-static {v1, v2, v1}, Lcom/google/crypto/tink/internal/i;->f([J[J[J)V

    .line 30
    invoke-static {v2, v1}, Lcom/google/crypto/tink/internal/i;->l([J[J)V

    .line 33
    const/4 v4, 0x1

    .line 34
    move v5, v4

    .line 35
    :goto_0
    const/4 v6, 0x5

    .line 36
    if-ge v5, v6, :cond_0

    .line 38
    invoke-static {v2, v2}, Lcom/google/crypto/tink/internal/i;->l([J[J)V

    .line 41
    add-int/lit8 v5, v5, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    invoke-static {v1, v2, v1}, Lcom/google/crypto/tink/internal/i;->f([J[J[J)V

    .line 47
    invoke-static {v2, v1}, Lcom/google/crypto/tink/internal/i;->l([J[J)V

    .line 50
    move v5, v4

    .line 51
    :goto_1
    if-ge v5, v0, :cond_1

    .line 53
    invoke-static {v2, v2}, Lcom/google/crypto/tink/internal/i;->l([J[J)V

    .line 56
    add-int/lit8 v5, v5, 0x1

    .line 58
    goto :goto_1

    .line 59
    :cond_1
    invoke-static {v2, v2, v1}, Lcom/google/crypto/tink/internal/i;->f([J[J[J)V

    .line 62
    invoke-static {v3, v2}, Lcom/google/crypto/tink/internal/i;->l([J[J)V

    .line 65
    move v5, v4

    .line 66
    :goto_2
    const/16 v6, 0x14

    .line 68
    if-ge v5, v6, :cond_2

    .line 70
    invoke-static {v3, v3}, Lcom/google/crypto/tink/internal/i;->l([J[J)V

    .line 73
    add-int/lit8 v5, v5, 0x1

    .line 75
    goto :goto_2

    .line 76
    :cond_2
    invoke-static {v2, v3, v2}, Lcom/google/crypto/tink/internal/i;->f([J[J[J)V

    .line 79
    invoke-static {v2, v2}, Lcom/google/crypto/tink/internal/i;->l([J[J)V

    .line 82
    move v5, v4

    .line 83
    :goto_3
    if-ge v5, v0, :cond_3

    .line 85
    invoke-static {v2, v2}, Lcom/google/crypto/tink/internal/i;->l([J[J)V

    .line 88
    add-int/lit8 v5, v5, 0x1

    .line 90
    goto :goto_3

    .line 91
    :cond_3
    invoke-static {v1, v2, v1}, Lcom/google/crypto/tink/internal/i;->f([J[J[J)V

    .line 94
    invoke-static {v2, v1}, Lcom/google/crypto/tink/internal/i;->l([J[J)V

    .line 97
    move v0, v4

    .line 98
    :goto_4
    const/16 v5, 0x32

    .line 100
    if-ge v0, v5, :cond_4

    .line 102
    invoke-static {v2, v2}, Lcom/google/crypto/tink/internal/i;->l([J[J)V

    .line 105
    add-int/lit8 v0, v0, 0x1

    .line 107
    goto :goto_4

    .line 108
    :cond_4
    invoke-static {v2, v2, v1}, Lcom/google/crypto/tink/internal/i;->f([J[J[J)V

    .line 111
    invoke-static {v3, v2}, Lcom/google/crypto/tink/internal/i;->l([J[J)V

    .line 114
    move v0, v4

    .line 115
    :goto_5
    const/16 v6, 0x64

    .line 117
    if-ge v0, v6, :cond_5

    .line 119
    invoke-static {v3, v3}, Lcom/google/crypto/tink/internal/i;->l([J[J)V

    .line 122
    add-int/lit8 v0, v0, 0x1

    .line 124
    goto :goto_5

    .line 125
    :cond_5
    invoke-static {v2, v3, v2}, Lcom/google/crypto/tink/internal/i;->f([J[J[J)V

    .line 128
    invoke-static {v2, v2}, Lcom/google/crypto/tink/internal/i;->l([J[J)V

    .line 131
    :goto_6
    if-ge v4, v5, :cond_6

    .line 133
    invoke-static {v2, v2}, Lcom/google/crypto/tink/internal/i;->l([J[J)V

    .line 136
    add-int/lit8 v4, v4, 0x1

    .line 138
    goto :goto_6

    .line 139
    :cond_6
    invoke-static {v1, v2, v1}, Lcom/google/crypto/tink/internal/i;->f([J[J[J)V

    .line 142
    invoke-static {v1, v1}, Lcom/google/crypto/tink/internal/i;->l([J[J)V

    .line 145
    invoke-static {v1, v1}, Lcom/google/crypto/tink/internal/i;->l([J[J)V

    .line 148
    invoke-static {p0, v1, p1}, Lcom/google/crypto/tink/internal/i;->f([J[J[J)V

    .line 151
    return-void
.end method

.method private static t([B)V
    .locals 74
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "s"
        }
    .end annotation

    .prologue
    move-object/from16 v0, p0

    const/4 v1, 0x0

    .line 1
    invoke-static {v0, v1}, Lcom/google/crypto/tink/internal/e;->o([BI)J

    move-result-wide v1

    const-wide/32 v3, 0x1fffff

    and-long/2addr v1, v3

    const/4 v5, 0x2

    .line 2
    invoke-static {v0, v5}, Lcom/google/crypto/tink/internal/e;->p([BI)J

    move-result-wide v6

    const/4 v8, 0x5

    shr-long/2addr v6, v8

    and-long/2addr v6, v3

    .line 3
    invoke-static {v0, v8}, Lcom/google/crypto/tink/internal/e;->o([BI)J

    move-result-wide v9

    shr-long/2addr v9, v5

    and-long/2addr v9, v3

    const/4 v11, 0x7

    .line 4
    invoke-static {v0, v11}, Lcom/google/crypto/tink/internal/e;->p([BI)J

    move-result-wide v12

    shr-long/2addr v12, v11

    and-long/2addr v12, v3

    const/16 v14, 0xa

    .line 5
    invoke-static {v0, v14}, Lcom/google/crypto/tink/internal/e;->p([BI)J

    move-result-wide v15

    const/16 v17, 0x4

    shr-long v15, v15, v17

    and-long/2addr v15, v3

    move-wide/from16 v18, v3

    const/16 v3, 0xd

    .line 6
    invoke-static {v0, v3}, Lcom/google/crypto/tink/internal/e;->o([BI)J

    move-result-wide v20

    const/4 v4, 0x1

    shr-long v20, v20, v4

    and-long v20, v20, v18

    move/from16 v22, v3

    const/16 v3, 0xf

    .line 7
    invoke-static {v0, v3}, Lcom/google/crypto/tink/internal/e;->p([BI)J

    move-result-wide v23

    const/16 v25, 0x6

    shr-long v23, v23, v25

    and-long v23, v23, v18

    move/from16 v26, v3

    const/16 v3, 0x12

    .line 8
    invoke-static {v0, v3}, Lcom/google/crypto/tink/internal/e;->o([BI)J

    move-result-wide v27

    const/16 v29, 0x3

    shr-long v27, v27, v29

    and-long v27, v27, v18

    move/from16 v30, v3

    const/16 v3, 0x15

    .line 9
    invoke-static {v0, v3}, Lcom/google/crypto/tink/internal/e;->o([BI)J

    move-result-wide v31

    and-long v31, v31, v18

    move/from16 v33, v3

    const/16 v3, 0x17

    .line 10
    invoke-static {v0, v3}, Lcom/google/crypto/tink/internal/e;->p([BI)J

    move-result-wide v34

    shr-long v34, v34, v8

    and-long v34, v34, v18

    const/16 v3, 0x1a

    .line 11
    invoke-static {v0, v3}, Lcom/google/crypto/tink/internal/e;->o([BI)J

    move-result-wide v36

    shr-long v36, v36, v5

    and-long v36, v36, v18

    const/16 v3, 0x1c

    .line 12
    invoke-static {v0, v3}, Lcom/google/crypto/tink/internal/e;->p([BI)J

    move-result-wide v38

    shr-long v38, v38, v11

    and-long v38, v38, v18

    const/16 v3, 0x1f

    .line 13
    invoke-static {v0, v3}, Lcom/google/crypto/tink/internal/e;->p([BI)J

    move-result-wide v40

    shr-long v40, v40, v17

    and-long v40, v40, v18

    const/16 v3, 0x22

    .line 14
    invoke-static {v0, v3}, Lcom/google/crypto/tink/internal/e;->o([BI)J

    move-result-wide v42

    shr-long v42, v42, v4

    and-long v42, v42, v18

    const/16 v3, 0x24

    .line 15
    invoke-static {v0, v3}, Lcom/google/crypto/tink/internal/e;->p([BI)J

    move-result-wide v44

    shr-long v44, v44, v25

    and-long v44, v44, v18

    const/16 v3, 0x27

    .line 16
    invoke-static {v0, v3}, Lcom/google/crypto/tink/internal/e;->o([BI)J

    move-result-wide v46

    shr-long v46, v46, v29

    and-long v46, v46, v18

    const/16 v3, 0x2a

    .line 17
    invoke-static {v0, v3}, Lcom/google/crypto/tink/internal/e;->o([BI)J

    move-result-wide v48

    and-long v48, v48, v18

    const/16 v3, 0x2c

    .line 18
    invoke-static {v0, v3}, Lcom/google/crypto/tink/internal/e;->p([BI)J

    move-result-wide v50

    shr-long v50, v50, v8

    and-long v50, v50, v18

    const/16 v3, 0x2f

    .line 19
    invoke-static {v0, v3}, Lcom/google/crypto/tink/internal/e;->o([BI)J

    move-result-wide v52

    shr-long v52, v52, v5

    and-long v52, v52, v18

    const/16 v3, 0x31

    .line 20
    invoke-static {v0, v3}, Lcom/google/crypto/tink/internal/e;->p([BI)J

    move-result-wide v54

    shr-long v54, v54, v11

    and-long v54, v54, v18

    const/16 v3, 0x34

    .line 21
    invoke-static {v0, v3}, Lcom/google/crypto/tink/internal/e;->p([BI)J

    move-result-wide v56

    shr-long v56, v56, v17

    and-long v56, v56, v18

    const/16 v3, 0x37

    .line 22
    invoke-static {v0, v3}, Lcom/google/crypto/tink/internal/e;->o([BI)J

    move-result-wide v58

    shr-long v58, v58, v4

    and-long v58, v58, v18

    const/16 v3, 0x39

    .line 23
    invoke-static {v0, v3}, Lcom/google/crypto/tink/internal/e;->p([BI)J

    move-result-wide v60

    shr-long v60, v60, v25

    and-long v18, v60, v18

    const/16 v3, 0x3c

    .line 24
    invoke-static {v0, v3}, Lcom/google/crypto/tink/internal/e;->p([BI)J

    move-result-wide v60

    shr-long v60, v60, v29

    const-wide/32 v62, 0xa2c13

    mul-long v64, v60, v62

    add-long v64, v64, v38

    const-wide/32 v38, 0x72d18

    mul-long v66, v60, v38

    add-long v66, v66, v40

    const-wide/32 v40, 0x9fb67

    mul-long v68, v60, v40

    add-long v68, v68, v42

    const-wide/32 v42, 0xf39ad

    mul-long v70, v60, v42

    sub-long v44, v44, v70

    const-wide/32 v70, 0x215d1

    mul-long v72, v60, v70

    add-long v72, v72, v46

    const-wide/32 v46, 0xa6f7d

    mul-long v60, v60, v46

    sub-long v48, v48, v60

    mul-long v60, v18, v62

    add-long v60, v60, v36

    mul-long v36, v18, v38

    add-long v36, v36, v64

    mul-long v64, v18, v40

    add-long v64, v64, v66

    mul-long v66, v18, v42

    sub-long v68, v68, v66

    mul-long v66, v18, v70

    add-long v66, v66, v44

    mul-long v18, v18, v46

    sub-long v72, v72, v18

    mul-long v18, v58, v62

    add-long v18, v18, v34

    mul-long v34, v58, v38

    add-long v34, v34, v60

    mul-long v44, v58, v40

    add-long v44, v44, v36

    mul-long v36, v58, v42

    sub-long v64, v64, v36

    mul-long v36, v58, v70

    add-long v36, v36, v68

    mul-long v58, v58, v46

    sub-long v66, v66, v58

    mul-long v58, v56, v62

    add-long v58, v58, v31

    mul-long v31, v56, v38

    add-long v31, v31, v18

    mul-long v18, v56, v40

    add-long v18, v18, v34

    mul-long v34, v56, v42

    sub-long v44, v44, v34

    mul-long v34, v56, v70

    add-long v34, v34, v64

    mul-long v56, v56, v46

    sub-long v36, v36, v56

    mul-long v56, v54, v62

    add-long v56, v56, v27

    mul-long v27, v54, v38

    add-long v27, v27, v58

    mul-long v58, v54, v40

    add-long v58, v58, v31

    mul-long v31, v54, v42

    sub-long v18, v18, v31

    mul-long v31, v54, v70

    add-long v31, v31, v44

    mul-long v54, v54, v46

    sub-long v34, v34, v54

    mul-long v44, v52, v62

    add-long v44, v44, v23

    mul-long v23, v52, v38

    add-long v23, v23, v56

    mul-long v54, v52, v40

    add-long v54, v54, v27

    mul-long v27, v52, v42

    sub-long v58, v58, v27

    mul-long v27, v52, v70

    add-long v27, v27, v18

    mul-long v52, v52, v46

    sub-long v31, v31, v52

    const-wide/32 v18, 0x100000

    add-long v52, v44, v18

    shr-long v52, v52, v33

    add-long v23, v23, v52

    shl-long v52, v52, v33

    sub-long v44, v44, v52

    add-long v52, v54, v18

    shr-long v52, v52, v33

    add-long v58, v58, v52

    shl-long v52, v52, v33

    sub-long v54, v54, v52

    add-long v52, v27, v18

    shr-long v52, v52, v33

    add-long v31, v31, v52

    shl-long v52, v52, v33

    sub-long v27, v27, v52

    add-long v52, v34, v18

    shr-long v52, v52, v33

    add-long v36, v36, v52

    shl-long v52, v52, v33

    sub-long v34, v34, v52

    add-long v52, v66, v18

    shr-long v52, v52, v33

    add-long v72, v72, v52

    shl-long v52, v52, v33

    sub-long v66, v66, v52

    add-long v52, v48, v18

    shr-long v52, v52, v33

    add-long v50, v50, v52

    shl-long v52, v52, v33

    sub-long v48, v48, v52

    add-long v52, v23, v18

    shr-long v52, v52, v33

    add-long v54, v54, v52

    shl-long v52, v52, v33

    sub-long v23, v23, v52

    add-long v52, v58, v18

    shr-long v52, v52, v33

    add-long v27, v27, v52

    shl-long v52, v52, v33

    sub-long v58, v58, v52

    add-long v52, v31, v18

    shr-long v52, v52, v33

    add-long v34, v34, v52

    shl-long v52, v52, v33

    sub-long v31, v31, v52

    add-long v52, v36, v18

    shr-long v52, v52, v33

    add-long v66, v66, v52

    shl-long v52, v52, v33

    sub-long v36, v36, v52

    add-long v52, v72, v18

    shr-long v52, v52, v33

    add-long v48, v48, v52

    shl-long v52, v52, v33

    sub-long v72, v72, v52

    mul-long v52, v50, v62

    add-long v52, v52, v20

    mul-long v20, v50, v38

    add-long v20, v20, v44

    mul-long v44, v50, v40

    add-long v44, v44, v23

    mul-long v23, v50, v42

    sub-long v54, v54, v23

    mul-long v23, v50, v70

    add-long v23, v23, v58

    mul-long v50, v50, v46

    sub-long v27, v27, v50

    mul-long v50, v48, v62

    add-long v50, v50, v15

    mul-long v15, v48, v38

    add-long v15, v15, v52

    mul-long v52, v48, v40

    add-long v52, v52, v20

    mul-long v20, v48, v42

    sub-long v44, v44, v20

    mul-long v20, v48, v70

    add-long v20, v20, v54

    mul-long v48, v48, v46

    sub-long v23, v23, v48

    mul-long v48, v72, v62

    add-long v48, v48, v12

    mul-long v12, v72, v38

    add-long v12, v12, v50

    mul-long v50, v72, v40

    add-long v50, v50, v15

    mul-long v15, v72, v42

    sub-long v52, v52, v15

    mul-long v15, v72, v70

    add-long v15, v15, v44

    mul-long v72, v72, v46

    sub-long v20, v20, v72

    mul-long v44, v66, v62

    add-long v44, v44, v9

    mul-long v9, v66, v38

    add-long v9, v9, v48

    mul-long v48, v66, v40

    add-long v48, v48, v12

    mul-long v12, v66, v42

    sub-long v50, v50, v12

    mul-long v12, v66, v70

    add-long v12, v12, v52

    mul-long v66, v66, v46

    sub-long v15, v15, v66

    mul-long v52, v36, v62

    add-long v52, v52, v6

    mul-long v6, v36, v38

    add-long v6, v6, v44

    mul-long v44, v36, v40

    add-long v44, v44, v9

    mul-long v9, v36, v42

    sub-long v48, v48, v9

    mul-long v9, v36, v70

    add-long v9, v9, v50

    mul-long v36, v36, v46

    sub-long v12, v12, v36

    mul-long v36, v34, v62

    add-long v36, v36, v1

    mul-long v1, v34, v38

    add-long v1, v1, v52

    mul-long v50, v34, v40

    add-long v50, v50, v6

    mul-long v6, v34, v42

    sub-long v44, v44, v6

    mul-long v6, v34, v70

    add-long v6, v6, v48

    mul-long v34, v34, v46

    sub-long v9, v9, v34

    add-long v34, v36, v18

    shr-long v34, v34, v33

    add-long v1, v1, v34

    shl-long v34, v34, v33

    sub-long v36, v36, v34

    add-long v34, v50, v18

    shr-long v34, v34, v33

    add-long v44, v44, v34

    shl-long v34, v34, v33

    sub-long v50, v50, v34

    add-long v34, v6, v18

    shr-long v34, v34, v33

    add-long v9, v9, v34

    shl-long v34, v34, v33

    sub-long v6, v6, v34

    add-long v34, v12, v18

    shr-long v34, v34, v33

    add-long v15, v15, v34

    shl-long v34, v34, v33

    sub-long v12, v12, v34

    add-long v34, v20, v18

    shr-long v34, v34, v33

    add-long v23, v23, v34

    shl-long v34, v34, v33

    sub-long v20, v20, v34

    add-long v34, v27, v18

    shr-long v34, v34, v33

    add-long v31, v31, v34

    shl-long v34, v34, v33

    sub-long v27, v27, v34

    add-long v34, v1, v18

    shr-long v34, v34, v33

    add-long v50, v50, v34

    shl-long v34, v34, v33

    sub-long v1, v1, v34

    add-long v34, v44, v18

    shr-long v34, v34, v33

    add-long v6, v6, v34

    shl-long v34, v34, v33

    sub-long v44, v44, v34

    add-long v34, v9, v18

    shr-long v34, v34, v33

    add-long v12, v12, v34

    shl-long v34, v34, v33

    sub-long v9, v9, v34

    add-long v34, v15, v18

    shr-long v34, v34, v33

    add-long v20, v20, v34

    shl-long v34, v34, v33

    sub-long v15, v15, v34

    add-long v34, v23, v18

    shr-long v34, v34, v33

    add-long v27, v27, v34

    shl-long v34, v34, v33

    sub-long v23, v23, v34

    add-long v18, v31, v18

    shr-long v18, v18, v33

    shl-long v34, v18, v33

    sub-long v31, v31, v34

    mul-long v34, v18, v62

    add-long v34, v34, v36

    mul-long v36, v18, v38

    add-long v36, v36, v1

    mul-long v1, v18, v40

    add-long v1, v1, v50

    mul-long v48, v18, v42

    sub-long v44, v44, v48

    mul-long v48, v18, v70

    add-long v48, v48, v6

    mul-long v18, v18, v46

    sub-long v9, v9, v18

    shr-long v6, v34, v33

    add-long v36, v36, v6

    shl-long v6, v6, v33

    sub-long v34, v34, v6

    shr-long v6, v36, v33

    add-long/2addr v1, v6

    shl-long v6, v6, v33

    sub-long v36, v36, v6

    shr-long v6, v1, v33

    add-long v44, v44, v6

    shl-long v6, v6, v33

    sub-long/2addr v1, v6

    shr-long v6, v44, v33

    add-long v48, v48, v6

    shl-long v6, v6, v33

    sub-long v44, v44, v6

    shr-long v6, v48, v33

    add-long/2addr v9, v6

    shl-long v6, v6, v33

    sub-long v48, v48, v6

    shr-long v6, v9, v33

    add-long/2addr v12, v6

    shl-long v6, v6, v33

    sub-long/2addr v9, v6

    shr-long v6, v12, v33

    add-long/2addr v15, v6

    shl-long v6, v6, v33

    sub-long/2addr v12, v6

    shr-long v6, v15, v33

    add-long v20, v20, v6

    shl-long v6, v6, v33

    sub-long/2addr v15, v6

    shr-long v6, v20, v33

    add-long v23, v23, v6

    shl-long v6, v6, v33

    sub-long v20, v20, v6

    shr-long v6, v23, v33

    add-long v27, v27, v6

    shl-long v6, v6, v33

    sub-long v23, v23, v6

    shr-long v6, v27, v33

    add-long v31, v31, v6

    shl-long v6, v6, v33

    sub-long v27, v27, v6

    shr-long v6, v31, v33

    shl-long v18, v6, v33

    sub-long v31, v31, v18

    mul-long v62, v62, v6

    add-long v62, v62, v34

    mul-long v38, v38, v6

    add-long v38, v38, v36

    mul-long v40, v40, v6

    add-long v40, v40, v1

    mul-long v42, v42, v6

    sub-long v44, v44, v42

    mul-long v70, v70, v6

    add-long v70, v70, v48

    mul-long v6, v6, v46

    sub-long/2addr v9, v6

    shr-long v1, v62, v33

    add-long v38, v38, v1

    shl-long v1, v1, v33

    sub-long v1, v62, v1

    shr-long v6, v38, v33

    add-long v40, v40, v6

    shl-long v6, v6, v33

    sub-long v38, v38, v6

    shr-long v6, v40, v33

    add-long v44, v44, v6

    shl-long v6, v6, v33

    sub-long v40, v40, v6

    shr-long v6, v44, v33

    add-long v70, v70, v6

    shl-long v6, v6, v33

    sub-long v44, v44, v6

    shr-long v6, v70, v33

    add-long/2addr v9, v6

    shl-long v6, v6, v33

    sub-long v70, v70, v6

    shr-long v6, v9, v33

    add-long/2addr v12, v6

    shl-long v6, v6, v33

    sub-long/2addr v9, v6

    shr-long v6, v12, v33

    add-long/2addr v15, v6

    shl-long v6, v6, v33

    sub-long/2addr v12, v6

    shr-long v6, v15, v33

    add-long v20, v20, v6

    shl-long v6, v6, v33

    sub-long/2addr v15, v6

    shr-long v6, v20, v33

    add-long v23, v23, v6

    shl-long v6, v6, v33

    sub-long v6, v20, v6

    shr-long v18, v23, v33

    add-long v27, v27, v18

    shl-long v18, v18, v33

    sub-long v23, v23, v18

    shr-long v18, v27, v33

    add-long v31, v31, v18

    shl-long v18, v18, v33

    sub-long v27, v27, v18

    long-to-int v3, v1

    int-to-byte v3, v3

    const/16 v18, 0x0

    .line 25
    aput-byte v3, v0, v18

    move/from16 v18, v4

    const/16 v19, 0x8

    shr-long v3, v1, v19

    long-to-int v3, v3

    int-to-byte v3, v3

    .line 26
    aput-byte v3, v0, v18

    const/16 v3, 0x10

    shr-long/2addr v1, v3

    shl-long v20, v38, v8

    or-long v1, v1, v20

    long-to-int v1, v1

    int-to-byte v1, v1

    .line 27
    aput-byte v1, v0, v5

    shr-long v1, v38, v29

    long-to-int v1, v1

    int-to-byte v1, v1

    .line 28
    aput-byte v1, v0, v29

    const/16 v1, 0xb

    shr-long v1, v38, v1

    long-to-int v1, v1

    int-to-byte v1, v1

    .line 29
    aput-byte v1, v0, v17

    const/16 v1, 0x13

    shr-long v1, v38, v1

    shl-long v20, v40, v5

    or-long v1, v1, v20

    long-to-int v1, v1

    int-to-byte v1, v1

    .line 30
    aput-byte v1, v0, v8

    shr-long v1, v40, v25

    long-to-int v1, v1

    int-to-byte v1, v1

    .line 31
    aput-byte v1, v0, v25

    const/16 v1, 0xe

    shr-long v1, v40, v1

    shl-long v20, v44, v11

    or-long v1, v1, v20

    long-to-int v1, v1

    int-to-byte v1, v1

    .line 32
    aput-byte v1, v0, v11

    shr-long v1, v44, v18

    long-to-int v1, v1

    int-to-byte v1, v1

    .line 33
    aput-byte v1, v0, v19

    const/16 v1, 0x9

    shr-long v1, v44, v1

    long-to-int v1, v1

    int-to-byte v1, v1

    const/16 v2, 0x9

    .line 34
    aput-byte v1, v0, v2

    const/16 v1, 0x11

    shr-long v1, v44, v1

    shl-long v20, v70, v17

    or-long v1, v1, v20

    long-to-int v1, v1

    int-to-byte v1, v1

    .line 35
    aput-byte v1, v0, v14

    shr-long v1, v70, v17

    long-to-int v1, v1

    int-to-byte v1, v1

    const/16 v2, 0xb

    .line 36
    aput-byte v1, v0, v2

    const/16 v1, 0xc

    shr-long v1, v70, v1

    long-to-int v1, v1

    int-to-byte v1, v1

    const/16 v2, 0xc

    .line 37
    aput-byte v1, v0, v2

    const/16 v1, 0x14

    shr-long v1, v70, v1

    shl-long v20, v9, v18

    or-long v1, v1, v20

    long-to-int v1, v1

    int-to-byte v1, v1

    .line 38
    aput-byte v1, v0, v22

    shr-long v1, v9, v11

    long-to-int v1, v1

    int-to-byte v1, v1

    const/16 v2, 0xe

    .line 39
    aput-byte v1, v0, v2

    shr-long v1, v9, v26

    shl-long v9, v12, v25

    or-long/2addr v1, v9

    long-to-int v1, v1

    int-to-byte v1, v1

    .line 40
    aput-byte v1, v0, v26

    shr-long v1, v12, v5

    long-to-int v1, v1

    int-to-byte v1, v1

    .line 41
    aput-byte v1, v0, v3

    shr-long v1, v12, v14

    long-to-int v1, v1

    int-to-byte v1, v1

    const/16 v2, 0x11

    .line 42
    aput-byte v1, v0, v2

    shr-long v1, v12, v30

    shl-long v9, v15, v29

    or-long/2addr v1, v9

    long-to-int v1, v1

    int-to-byte v1, v1

    .line 43
    aput-byte v1, v0, v30

    shr-long v1, v15, v8

    long-to-int v1, v1

    int-to-byte v1, v1

    const/16 v2, 0x13

    .line 44
    aput-byte v1, v0, v2

    shr-long v1, v15, v22

    long-to-int v1, v1

    int-to-byte v1, v1

    const/16 v2, 0x14

    .line 45
    aput-byte v1, v0, v2

    long-to-int v1, v6

    int-to-byte v1, v1

    .line 46
    aput-byte v1, v0, v33

    shr-long v1, v6, v19

    long-to-int v1, v1

    int-to-byte v1, v1

    const/16 v2, 0x16

    .line 47
    aput-byte v1, v0, v2

    shr-long v1, v6, v3

    shl-long v3, v23, v8

    or-long/2addr v1, v3

    long-to-int v1, v1

    int-to-byte v1, v1

    const/16 v2, 0x17

    .line 48
    aput-byte v1, v0, v2

    shr-long v1, v23, v29

    long-to-int v1, v1

    int-to-byte v1, v1

    const/16 v2, 0x18

    .line 49
    aput-byte v1, v0, v2

    const/16 v1, 0xb

    shr-long v1, v23, v1

    long-to-int v1, v1

    int-to-byte v1, v1

    const/16 v2, 0x19

    .line 50
    aput-byte v1, v0, v2

    const/16 v1, 0x13

    shr-long v1, v23, v1

    shl-long v3, v27, v5

    or-long/2addr v1, v3

    long-to-int v1, v1

    int-to-byte v1, v1

    const/16 v2, 0x1a

    .line 51
    aput-byte v1, v0, v2

    shr-long v1, v27, v25

    long-to-int v1, v1

    int-to-byte v1, v1

    const/16 v2, 0x1b

    .line 52
    aput-byte v1, v0, v2

    const/16 v1, 0xe

    shr-long v1, v27, v1

    shl-long v3, v31, v11

    or-long/2addr v1, v3

    long-to-int v1, v1

    int-to-byte v1, v1

    const/16 v2, 0x1c

    .line 53
    aput-byte v1, v0, v2

    shr-long v1, v31, v18

    long-to-int v1, v1

    int-to-byte v1, v1

    const/16 v2, 0x1d

    .line 54
    aput-byte v1, v0, v2

    const/16 v1, 0x9

    shr-long v1, v31, v1

    long-to-int v1, v1

    int-to-byte v1, v1

    const/16 v2, 0x1e

    .line 55
    aput-byte v1, v0, v2

    const/16 v1, 0x11

    shr-long v1, v31, v1

    long-to-int v1, v1

    int-to-byte v1, v1

    const/16 v2, 0x1f

    .line 56
    aput-byte v1, v0, v2

    return-void
.end method

.method private static u([B)Lcom/google/crypto/tink/internal/e$d;
    .locals 8
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "a"
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x40

    .line 3
    new-array v1, v0, [B

    .line 5
    const/4 v2, 0x0

    .line 6
    move v3, v2

    .line 7
    :goto_0
    const/16 v4, 0x20

    .line 9
    const/4 v5, 0x1

    .line 10
    if-ge v3, v4, :cond_0

    .line 12
    mul-int/lit8 v4, v3, 0x2

    .line 14
    aget-byte v6, p0, v3

    .line 16
    and-int/lit8 v6, v6, 0xf

    .line 18
    int-to-byte v6, v6

    .line 19
    aput-byte v6, v1, v4

    .line 21
    add-int/2addr v4, v5

    .line 22
    aget-byte v5, p0, v3

    .line 24
    and-int/lit16 v5, v5, 0xff

    .line 26
    shr-int/lit8 v5, v5, 0x4

    .line 28
    and-int/lit8 v5, v5, 0xf

    .line 30
    int-to-byte v5, v5

    .line 31
    aput-byte v5, v1, v4

    .line 33
    add-int/lit8 v3, v3, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move p0, v2

    .line 37
    move v3, p0

    .line 38
    :goto_1
    const/16 v4, 0x3f

    .line 40
    if-ge p0, v4, :cond_1

    .line 42
    aget-byte v4, v1, p0

    .line 44
    add-int/2addr v4, v3

    .line 45
    int-to-byte v3, v4

    .line 46
    aput-byte v3, v1, p0

    .line 48
    add-int/lit8 v4, v3, 0x8

    .line 50
    shr-int/lit8 v4, v4, 0x4

    .line 52
    shl-int/lit8 v6, v4, 0x4

    .line 54
    sub-int/2addr v3, v6

    .line 55
    int-to-byte v3, v3

    .line 56
    aput-byte v3, v1, p0

    .line 58
    add-int/lit8 p0, p0, 0x1

    .line 60
    move v3, v4

    .line 61
    goto :goto_1

    .line 62
    :cond_1
    aget-byte p0, v1, v4

    .line 64
    add-int/2addr p0, v3

    .line 65
    int-to-byte p0, p0

    .line 66
    aput-byte p0, v1, v4

    .line 68
    new-instance p0, Lcom/google/crypto/tink/internal/e$c;

    .line 70
    sget-object v3, Lcom/google/crypto/tink/internal/e;->e:Lcom/google/crypto/tink/internal/e$c;

    .line 72
    invoke-direct {p0, v3}, Lcom/google/crypto/tink/internal/e$c;-><init>(Lcom/google/crypto/tink/internal/e$c;)V

    .line 75
    new-instance v3, Lcom/google/crypto/tink/internal/e$e;

    .line 77
    invoke-direct {v3}, Lcom/google/crypto/tink/internal/e$e;-><init>()V

    .line 80
    :goto_2
    if-ge v5, v0, :cond_2

    .line 82
    new-instance v4, Lcom/google/crypto/tink/internal/e$a;

    .line 84
    sget-object v6, Lcom/google/crypto/tink/internal/e;->d:Lcom/google/crypto/tink/internal/e$a;

    .line 86
    invoke-direct {v4, v6}, Lcom/google/crypto/tink/internal/e$a;-><init>(Lcom/google/crypto/tink/internal/e$a;)V

    .line 89
    div-int/lit8 v6, v5, 0x2

    .line 91
    aget-byte v7, v1, v5

    .line 93
    invoke-static {v4, v6, v7}, Lcom/google/crypto/tink/internal/e;->w(Lcom/google/crypto/tink/internal/e$a;IB)V

    .line 96
    invoke-static {v3, p0}, Lcom/google/crypto/tink/internal/e$e;->a(Lcom/google/crypto/tink/internal/e$e;Lcom/google/crypto/tink/internal/e$c;)Lcom/google/crypto/tink/internal/e$e;

    .line 99
    invoke-static {p0, v3, v4}, Lcom/google/crypto/tink/internal/e;->e(Lcom/google/crypto/tink/internal/e$c;Lcom/google/crypto/tink/internal/e$e;Lcom/google/crypto/tink/internal/e$a;)V

    .line 102
    add-int/lit8 v5, v5, 0x2

    .line 104
    goto :goto_2

    .line 105
    :cond_2
    new-instance v4, Lcom/google/crypto/tink/internal/e$d;

    .line 107
    invoke-direct {v4}, Lcom/google/crypto/tink/internal/e$d;-><init>()V

    .line 110
    invoke-static {v4, p0}, Lcom/google/crypto/tink/internal/e$d;->a(Lcom/google/crypto/tink/internal/e$d;Lcom/google/crypto/tink/internal/e$c;)Lcom/google/crypto/tink/internal/e$d;

    .line 113
    invoke-static {p0, v4}, Lcom/google/crypto/tink/internal/e;->g(Lcom/google/crypto/tink/internal/e$c;Lcom/google/crypto/tink/internal/e$d;)V

    .line 116
    invoke-static {v4, p0}, Lcom/google/crypto/tink/internal/e$d;->a(Lcom/google/crypto/tink/internal/e$d;Lcom/google/crypto/tink/internal/e$c;)Lcom/google/crypto/tink/internal/e$d;

    .line 119
    invoke-static {p0, v4}, Lcom/google/crypto/tink/internal/e;->g(Lcom/google/crypto/tink/internal/e$c;Lcom/google/crypto/tink/internal/e$d;)V

    .line 122
    invoke-static {v4, p0}, Lcom/google/crypto/tink/internal/e$d;->a(Lcom/google/crypto/tink/internal/e$d;Lcom/google/crypto/tink/internal/e$c;)Lcom/google/crypto/tink/internal/e$d;

    .line 125
    invoke-static {p0, v4}, Lcom/google/crypto/tink/internal/e;->g(Lcom/google/crypto/tink/internal/e$c;Lcom/google/crypto/tink/internal/e$d;)V

    .line 128
    invoke-static {v4, p0}, Lcom/google/crypto/tink/internal/e$d;->a(Lcom/google/crypto/tink/internal/e$d;Lcom/google/crypto/tink/internal/e$c;)Lcom/google/crypto/tink/internal/e$d;

    .line 131
    invoke-static {p0, v4}, Lcom/google/crypto/tink/internal/e;->g(Lcom/google/crypto/tink/internal/e$c;Lcom/google/crypto/tink/internal/e$d;)V

    .line 134
    :goto_3
    if-ge v2, v0, :cond_3

    .line 136
    new-instance v4, Lcom/google/crypto/tink/internal/e$a;

    .line 138
    sget-object v5, Lcom/google/crypto/tink/internal/e;->d:Lcom/google/crypto/tink/internal/e$a;

    .line 140
    invoke-direct {v4, v5}, Lcom/google/crypto/tink/internal/e$a;-><init>(Lcom/google/crypto/tink/internal/e$a;)V

    .line 143
    div-int/lit8 v5, v2, 0x2

    .line 145
    aget-byte v6, v1, v2

    .line 147
    invoke-static {v4, v5, v6}, Lcom/google/crypto/tink/internal/e;->w(Lcom/google/crypto/tink/internal/e$a;IB)V

    .line 150
    invoke-static {v3, p0}, Lcom/google/crypto/tink/internal/e$e;->a(Lcom/google/crypto/tink/internal/e$e;Lcom/google/crypto/tink/internal/e$c;)Lcom/google/crypto/tink/internal/e$e;

    .line 153
    invoke-static {p0, v3, v4}, Lcom/google/crypto/tink/internal/e;->e(Lcom/google/crypto/tink/internal/e$c;Lcom/google/crypto/tink/internal/e$e;Lcom/google/crypto/tink/internal/e$a;)V

    .line 156
    add-int/lit8 v2, v2, 0x2

    .line 158
    goto :goto_3

    .line 159
    :cond_3
    new-instance v0, Lcom/google/crypto/tink/internal/e$d;

    .line 161
    invoke-direct {v0, p0}, Lcom/google/crypto/tink/internal/e$d;-><init>(Lcom/google/crypto/tink/internal/e$c;)V

    .line 164
    invoke-virtual {v0}, Lcom/google/crypto/tink/internal/e$d;->b()Z

    .line 167
    move-result p0

    .line 168
    if-eqz p0, :cond_4

    .line 170
    return-object v0

    .line 171
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 173
    const-string v0, "arithmetic error in scalar multiplication"

    .line 175
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 178
    throw p0
.end method

.method public static v([B)[B
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "a"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/crypto/tink/internal/e;->u([B)Lcom/google/crypto/tink/internal/e$d;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/google/crypto/tink/internal/e$d;->c()[B

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method private static w(Lcom/google/crypto/tink/internal/e$a;IB)V
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "t",
            "pos",
            "b"
        }
    .end annotation

    .prologue
    .line 1
    and-int/lit16 v0, p2, 0xff

    .line 3
    const/4 v1, 0x7

    .line 4
    shr-int/2addr v0, v1

    .line 5
    neg-int v2, v0

    .line 6
    and-int/2addr v2, p2

    .line 7
    const/4 v3, 0x1

    .line 8
    shl-int/2addr v2, v3

    .line 9
    sub-int/2addr p2, v2

    .line 10
    sget-object v2, Lcom/google/crypto/tink/internal/f;->d:[[Lcom/google/crypto/tink/internal/e$a;

    .line 12
    aget-object v4, v2, p1

    .line 14
    const/4 v5, 0x0

    .line 15
    aget-object v4, v4, v5

    .line 17
    invoke-static {p2, v3}, Lcom/google/crypto/tink/internal/e;->i(II)I

    .line 20
    move-result v5

    .line 21
    invoke-virtual {p0, v4, v5}, Lcom/google/crypto/tink/internal/e$a;->a(Lcom/google/crypto/tink/internal/e$a;I)V

    .line 24
    aget-object v4, v2, p1

    .line 26
    aget-object v3, v4, v3

    .line 28
    const/4 v4, 0x2

    .line 29
    invoke-static {p2, v4}, Lcom/google/crypto/tink/internal/e;->i(II)I

    .line 32
    move-result v5

    .line 33
    invoke-virtual {p0, v3, v5}, Lcom/google/crypto/tink/internal/e$a;->a(Lcom/google/crypto/tink/internal/e$a;I)V

    .line 36
    aget-object v3, v2, p1

    .line 38
    aget-object v3, v3, v4

    .line 40
    const/4 v4, 0x3

    .line 41
    invoke-static {p2, v4}, Lcom/google/crypto/tink/internal/e;->i(II)I

    .line 44
    move-result v5

    .line 45
    invoke-virtual {p0, v3, v5}, Lcom/google/crypto/tink/internal/e$a;->a(Lcom/google/crypto/tink/internal/e$a;I)V

    .line 48
    aget-object v3, v2, p1

    .line 50
    aget-object v3, v3, v4

    .line 52
    const/4 v4, 0x4

    .line 53
    invoke-static {p2, v4}, Lcom/google/crypto/tink/internal/e;->i(II)I

    .line 56
    move-result v5

    .line 57
    invoke-virtual {p0, v3, v5}, Lcom/google/crypto/tink/internal/e$a;->a(Lcom/google/crypto/tink/internal/e$a;I)V

    .line 60
    aget-object v3, v2, p1

    .line 62
    aget-object v3, v3, v4

    .line 64
    const/4 v4, 0x5

    .line 65
    invoke-static {p2, v4}, Lcom/google/crypto/tink/internal/e;->i(II)I

    .line 68
    move-result v5

    .line 69
    invoke-virtual {p0, v3, v5}, Lcom/google/crypto/tink/internal/e$a;->a(Lcom/google/crypto/tink/internal/e$a;I)V

    .line 72
    aget-object v3, v2, p1

    .line 74
    aget-object v3, v3, v4

    .line 76
    const/4 v4, 0x6

    .line 77
    invoke-static {p2, v4}, Lcom/google/crypto/tink/internal/e;->i(II)I

    .line 80
    move-result v5

    .line 81
    invoke-virtual {p0, v3, v5}, Lcom/google/crypto/tink/internal/e$a;->a(Lcom/google/crypto/tink/internal/e$a;I)V

    .line 84
    aget-object v3, v2, p1

    .line 86
    aget-object v3, v3, v4

    .line 88
    invoke-static {p2, v1}, Lcom/google/crypto/tink/internal/e;->i(II)I

    .line 91
    move-result v4

    .line 92
    invoke-virtual {p0, v3, v4}, Lcom/google/crypto/tink/internal/e$a;->a(Lcom/google/crypto/tink/internal/e$a;I)V

    .line 95
    aget-object p1, v2, p1

    .line 97
    aget-object p1, p1, v1

    .line 99
    const/16 v1, 0x8

    .line 101
    invoke-static {p2, v1}, Lcom/google/crypto/tink/internal/e;->i(II)I

    .line 104
    move-result p2

    .line 105
    invoke-virtual {p0, p1, p2}, Lcom/google/crypto/tink/internal/e$a;->a(Lcom/google/crypto/tink/internal/e$a;I)V

    .line 108
    iget-object p1, p0, Lcom/google/crypto/tink/internal/e$a;->b:[J

    .line 110
    const/16 p2, 0xa

    .line 112
    invoke-static {p1, p2}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 115
    move-result-object p1

    .line 116
    iget-object v1, p0, Lcom/google/crypto/tink/internal/e$a;->a:[J

    .line 118
    invoke-static {v1, p2}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 121
    move-result-object v1

    .line 122
    iget-object v2, p0, Lcom/google/crypto/tink/internal/e$a;->c:[J

    .line 124
    invoke-static {v2, p2}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 127
    move-result-object p2

    .line 128
    invoke-static {p2, p2}, Lcom/google/crypto/tink/internal/e;->r([J[J)V

    .line 131
    new-instance v2, Lcom/google/crypto/tink/internal/e$a;

    .line 133
    invoke-direct {v2, p1, v1, p2}, Lcom/google/crypto/tink/internal/e$a;-><init>([J[J[J)V

    .line 136
    invoke-virtual {p0, v2, v0}, Lcom/google/crypto/tink/internal/e$a;->a(Lcom/google/crypto/tink/internal/e$a;I)V

    .line 139
    return-void
.end method

.method public static x([B[B[B)[B
    .locals 5
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x10,
            0x10
        }
        names = {
            "message",
            "publicKey",
            "hashedPrivateKey"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p0, v1, v0}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 6
    move-result-object p0

    .line 7
    sget-object v0, Lcom/google/crypto/tink/subtle/u;->e:Lcom/google/crypto/tink/subtle/u;

    .line 9
    const-string v2, "SHA-512"

    .line 11
    invoke-virtual {v0, v2}, Lcom/google/crypto/tink/subtle/u;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/security/MessageDigest;

    .line 17
    const/16 v2, 0x20

    .line 19
    invoke-virtual {v0, p2, v2, v2}, Ljava/security/MessageDigest;->update([BII)V

    .line 22
    invoke-virtual {v0, p0}, Ljava/security/MessageDigest;->update([B)V

    .line 25
    invoke-virtual {v0}, Ljava/security/MessageDigest;->digest()[B

    .line 28
    move-result-object v3

    .line 29
    invoke-static {v3}, Lcom/google/crypto/tink/internal/e;->t([B)V

    .line 32
    invoke-static {v3}, Lcom/google/crypto/tink/internal/e;->u([B)Lcom/google/crypto/tink/internal/e$d;

    .line 35
    move-result-object v4

    .line 36
    invoke-virtual {v4}, Lcom/google/crypto/tink/internal/e$d;->c()[B

    .line 39
    move-result-object v4

    .line 40
    invoke-static {v4, v1, v2}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v0}, Ljava/security/MessageDigest;->reset()V

    .line 47
    invoke-virtual {v0, v1}, Ljava/security/MessageDigest;->update([B)V

    .line 50
    invoke-virtual {v0, p1}, Ljava/security/MessageDigest;->update([B)V

    .line 53
    invoke-virtual {v0, p0}, Ljava/security/MessageDigest;->update([B)V

    .line 56
    invoke-virtual {v0}, Ljava/security/MessageDigest;->digest()[B

    .line 59
    move-result-object p0

    .line 60
    invoke-static {p0}, Lcom/google/crypto/tink/internal/e;->t([B)V

    .line 63
    new-array p1, v2, [B

    .line 65
    invoke-static {p1, p0, p2, v3}, Lcom/google/crypto/tink/internal/e;->q([B[B[B[B)V

    .line 68
    filled-new-array {v1, p1}, [[B

    .line 71
    move-result-object p0

    .line 72
    invoke-static {p0}, Lcom/google/crypto/tink/subtle/h;->d([[B)[B

    .line 75
    move-result-object p0

    .line 76
    return-object p0
.end method

.method private static y([B)[B
    .locals 10
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "a"
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x100

    .line 3
    new-array v1, v0, [B

    .line 5
    const/4 v2, 0x0

    .line 6
    move v3, v2

    .line 7
    :goto_0
    const/4 v4, 0x1

    .line 8
    if-ge v3, v0, :cond_0

    .line 10
    shr-int/lit8 v5, v3, 0x3

    .line 12
    aget-byte v5, p0, v5

    .line 14
    and-int/lit16 v5, v5, 0xff

    .line 16
    and-int/lit8 v6, v3, 0x7

    .line 18
    shr-int/2addr v5, v6

    .line 19
    and-int/2addr v4, v5

    .line 20
    int-to-byte v4, v4

    .line 21
    aput-byte v4, v1, v3

    .line 23
    add-int/lit8 v3, v3, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move p0, v2

    .line 27
    :goto_1
    if-ge p0, v0, :cond_5

    .line 29
    aget-byte v3, v1, p0

    .line 31
    if-eqz v3, :cond_4

    .line 33
    move v3, v4

    .line 34
    :goto_2
    const/4 v5, 0x6

    .line 35
    if-gt v3, v5, :cond_4

    .line 37
    add-int v5, p0, v3

    .line 39
    if-ge v5, v0, :cond_4

    .line 41
    aget-byte v6, v1, v5

    .line 43
    if-eqz v6, :cond_3

    .line 45
    aget-byte v7, v1, p0

    .line 47
    shl-int v8, v6, v3

    .line 49
    add-int/2addr v8, v7

    .line 50
    const/16 v9, 0xf

    .line 52
    if-gt v8, v9, :cond_1

    .line 54
    shl-int/2addr v6, v3

    .line 55
    add-int/2addr v7, v6

    .line 56
    int-to-byte v6, v7

    .line 57
    aput-byte v6, v1, p0

    .line 59
    aput-byte v2, v1, v5

    .line 61
    goto :goto_4

    .line 62
    :cond_1
    shl-int v8, v6, v3

    .line 64
    sub-int v8, v7, v8

    .line 66
    const/16 v9, -0xf

    .line 68
    if-lt v8, v9, :cond_4

    .line 70
    shl-int/2addr v6, v3

    .line 71
    sub-int/2addr v7, v6

    .line 72
    int-to-byte v6, v7

    .line 73
    aput-byte v6, v1, p0

    .line 75
    :goto_3
    if-ge v5, v0, :cond_3

    .line 77
    aget-byte v6, v1, v5

    .line 79
    if-nez v6, :cond_2

    .line 81
    aput-byte v4, v1, v5

    .line 83
    goto :goto_4

    .line 84
    :cond_2
    aput-byte v2, v1, v5

    .line 86
    add-int/lit8 v5, v5, 0x1

    .line 88
    goto :goto_3

    .line 89
    :cond_3
    :goto_4
    add-int/lit8 v3, v3, 0x1

    .line 91
    goto :goto_2

    .line 92
    :cond_4
    add-int/lit8 p0, p0, 0x1

    .line 94
    goto :goto_1

    .line 95
    :cond_5
    return-object v1
.end method

.method private static z(Lcom/google/crypto/tink/internal/e$c;Lcom/google/crypto/tink/internal/e$e;Lcom/google/crypto/tink/internal/e$a;)V
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "partialXYZT",
            "extended",
            "cached"
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0xa

    .line 3
    new-array v0, v0, [J

    .line 5
    iget-object v1, p0, Lcom/google/crypto/tink/internal/e$c;->a:Lcom/google/crypto/tink/internal/e$d;

    .line 7
    iget-object v1, v1, Lcom/google/crypto/tink/internal/e$d;->a:[J

    .line 9
    iget-object v2, p1, Lcom/google/crypto/tink/internal/e$e;->a:Lcom/google/crypto/tink/internal/e$d;

    .line 11
    iget-object v3, v2, Lcom/google/crypto/tink/internal/e$d;->b:[J

    .line 13
    iget-object v2, v2, Lcom/google/crypto/tink/internal/e$d;->a:[J

    .line 15
    invoke-static {v1, v3, v2}, Lcom/google/crypto/tink/internal/i;->q([J[J[J)V

    .line 18
    iget-object v1, p0, Lcom/google/crypto/tink/internal/e$c;->a:Lcom/google/crypto/tink/internal/e$d;

    .line 20
    iget-object v1, v1, Lcom/google/crypto/tink/internal/e$d;->b:[J

    .line 22
    iget-object v2, p1, Lcom/google/crypto/tink/internal/e$e;->a:Lcom/google/crypto/tink/internal/e$d;

    .line 24
    iget-object v3, v2, Lcom/google/crypto/tink/internal/e$d;->b:[J

    .line 26
    iget-object v2, v2, Lcom/google/crypto/tink/internal/e$d;->a:[J

    .line 28
    invoke-static {v1, v3, v2}, Lcom/google/crypto/tink/internal/i;->o([J[J[J)V

    .line 31
    iget-object v1, p0, Lcom/google/crypto/tink/internal/e$c;->a:Lcom/google/crypto/tink/internal/e$d;

    .line 33
    iget-object v1, v1, Lcom/google/crypto/tink/internal/e$d;->b:[J

    .line 35
    iget-object v2, p2, Lcom/google/crypto/tink/internal/e$a;->a:[J

    .line 37
    invoke-static {v1, v1, v2}, Lcom/google/crypto/tink/internal/i;->f([J[J[J)V

    .line 40
    iget-object v1, p0, Lcom/google/crypto/tink/internal/e$c;->a:Lcom/google/crypto/tink/internal/e$d;

    .line 42
    iget-object v2, v1, Lcom/google/crypto/tink/internal/e$d;->c:[J

    .line 44
    iget-object v1, v1, Lcom/google/crypto/tink/internal/e$d;->a:[J

    .line 46
    iget-object v3, p2, Lcom/google/crypto/tink/internal/e$a;->b:[J

    .line 48
    invoke-static {v2, v1, v3}, Lcom/google/crypto/tink/internal/i;->f([J[J[J)V

    .line 51
    iget-object v1, p0, Lcom/google/crypto/tink/internal/e$c;->b:[J

    .line 53
    iget-object v2, p1, Lcom/google/crypto/tink/internal/e$e;->b:[J

    .line 55
    iget-object v3, p2, Lcom/google/crypto/tink/internal/e$a;->c:[J

    .line 57
    invoke-static {v1, v2, v3}, Lcom/google/crypto/tink/internal/i;->f([J[J[J)V

    .line 60
    iget-object v1, p0, Lcom/google/crypto/tink/internal/e$c;->a:Lcom/google/crypto/tink/internal/e$d;

    .line 62
    iget-object v1, v1, Lcom/google/crypto/tink/internal/e$d;->a:[J

    .line 64
    iget-object p1, p1, Lcom/google/crypto/tink/internal/e$e;->a:Lcom/google/crypto/tink/internal/e$d;

    .line 66
    iget-object p1, p1, Lcom/google/crypto/tink/internal/e$d;->c:[J

    .line 68
    invoke-virtual {p2, v1, p1}, Lcom/google/crypto/tink/internal/e$a;->b([J[J)V

    .line 71
    iget-object p1, p0, Lcom/google/crypto/tink/internal/e$c;->a:Lcom/google/crypto/tink/internal/e$d;

    .line 73
    iget-object p1, p1, Lcom/google/crypto/tink/internal/e$d;->a:[J

    .line 75
    invoke-static {v0, p1, p1}, Lcom/google/crypto/tink/internal/i;->q([J[J[J)V

    .line 78
    iget-object p1, p0, Lcom/google/crypto/tink/internal/e$c;->a:Lcom/google/crypto/tink/internal/e$d;

    .line 80
    iget-object p2, p1, Lcom/google/crypto/tink/internal/e$d;->a:[J

    .line 82
    iget-object v1, p1, Lcom/google/crypto/tink/internal/e$d;->c:[J

    .line 84
    iget-object p1, p1, Lcom/google/crypto/tink/internal/e$d;->b:[J

    .line 86
    invoke-static {p2, v1, p1}, Lcom/google/crypto/tink/internal/i;->o([J[J[J)V

    .line 89
    iget-object p1, p0, Lcom/google/crypto/tink/internal/e$c;->a:Lcom/google/crypto/tink/internal/e$d;

    .line 91
    iget-object p2, p1, Lcom/google/crypto/tink/internal/e$d;->b:[J

    .line 93
    iget-object p1, p1, Lcom/google/crypto/tink/internal/e$d;->c:[J

    .line 95
    invoke-static {p2, p1, p2}, Lcom/google/crypto/tink/internal/i;->q([J[J[J)V

    .line 98
    iget-object p1, p0, Lcom/google/crypto/tink/internal/e$c;->a:Lcom/google/crypto/tink/internal/e$d;

    .line 100
    iget-object p1, p1, Lcom/google/crypto/tink/internal/e$d;->c:[J

    .line 102
    iget-object p2, p0, Lcom/google/crypto/tink/internal/e$c;->b:[J

    .line 104
    invoke-static {p1, v0, p2}, Lcom/google/crypto/tink/internal/i;->o([J[J[J)V

    .line 107
    iget-object p0, p0, Lcom/google/crypto/tink/internal/e$c;->b:[J

    .line 109
    invoke-static {p0, v0, p0}, Lcom/google/crypto/tink/internal/i;->q([J[J[J)V

    .line 112
    return-void
.end method
