.class final Landroidx/datastore/preferences/protobuf/r4$e;
.super Landroidx/datastore/preferences/protobuf/r4$b;
.source "Utf8.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/datastore/preferences/protobuf/r4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "e"
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method static p()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/datastore/preferences/protobuf/q4;->S()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-static {}, Landroidx/datastore/preferences/protobuf/q4;->T()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0
.end method

.method private static q(JI)I
    .locals 10

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/datastore/preferences/protobuf/r4$e;->s(JI)I

    .line 4
    move-result v0

    .line 5
    int-to-long v1, v0

    .line 6
    add-long/2addr p0, v1

    .line 7
    sub-int/2addr p2, v0

    .line 8
    :cond_0
    :goto_0
    const/4 v0, 0x0

    .line 9
    move v1, v0

    .line 10
    :goto_1
    const-wide/16 v2, 0x1

    .line 12
    if-lez p2, :cond_2

    .line 14
    add-long v4, p0, v2

    .line 16
    invoke-static {p0, p1}, Landroidx/datastore/preferences/protobuf/q4;->y(J)B

    .line 19
    move-result v1

    .line 20
    if-ltz v1, :cond_1

    .line 22
    add-int/lit8 p2, p2, -0x1

    .line 24
    move-wide p0, v4

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    move-wide p0, v4

    .line 27
    :cond_2
    if-nez p2, :cond_3

    .line 29
    return v0

    .line 30
    :cond_3
    add-int/lit8 v0, p2, -0x1

    .line 32
    const/16 v4, -0x20

    .line 34
    const/4 v5, -0x1

    .line 35
    const/16 v6, -0x41

    .line 37
    if-ge v1, v4, :cond_7

    .line 39
    if-nez v0, :cond_4

    .line 41
    return v1

    .line 42
    :cond_4
    add-int/lit8 p2, p2, -0x2

    .line 44
    const/16 v0, -0x3e

    .line 46
    if-lt v1, v0, :cond_6

    .line 48
    add-long/2addr v2, p0

    .line 49
    invoke-static {p0, p1}, Landroidx/datastore/preferences/protobuf/q4;->y(J)B

    .line 52
    move-result p0

    .line 53
    if-le p0, v6, :cond_5

    .line 55
    goto :goto_2

    .line 56
    :cond_5
    move-wide p0, v2

    .line 57
    goto :goto_0

    .line 58
    :cond_6
    :goto_2
    return v5

    .line 59
    :cond_7
    const/16 v7, -0x10

    .line 61
    const-wide/16 v8, 0x2

    .line 63
    if-ge v1, v7, :cond_c

    .line 65
    const/4 v7, 0x2

    .line 66
    if-ge v0, v7, :cond_8

    .line 68
    invoke-static {p0, p1, v1, v0}, Landroidx/datastore/preferences/protobuf/r4$e;->u(JII)I

    .line 71
    move-result p0

    .line 72
    return p0

    .line 73
    :cond_8
    add-int/lit8 p2, p2, -0x3

    .line 75
    add-long/2addr v2, p0

    .line 76
    invoke-static {p0, p1}, Landroidx/datastore/preferences/protobuf/q4;->y(J)B

    .line 79
    move-result v0

    .line 80
    if-gt v0, v6, :cond_b

    .line 82
    const/16 v7, -0x60

    .line 84
    if-ne v1, v4, :cond_9

    .line 86
    if-lt v0, v7, :cond_b

    .line 88
    :cond_9
    const/16 v4, -0x13

    .line 90
    if-ne v1, v4, :cond_a

    .line 92
    if-ge v0, v7, :cond_b

    .line 94
    :cond_a
    add-long/2addr p0, v8

    .line 95
    invoke-static {v2, v3}, Landroidx/datastore/preferences/protobuf/q4;->y(J)B

    .line 98
    move-result v0

    .line 99
    if-le v0, v6, :cond_0

    .line 101
    :cond_b
    return v5

    .line 102
    :cond_c
    const/4 v4, 0x3

    .line 103
    if-ge v0, v4, :cond_d

    .line 105
    invoke-static {p0, p1, v1, v0}, Landroidx/datastore/preferences/protobuf/r4$e;->u(JII)I

    .line 108
    move-result p0

    .line 109
    return p0

    .line 110
    :cond_d
    add-int/lit8 p2, p2, -0x4

    .line 112
    add-long/2addr v2, p0

    .line 113
    invoke-static {p0, p1}, Landroidx/datastore/preferences/protobuf/q4;->y(J)B

    .line 116
    move-result v0

    .line 117
    if-gt v0, v6, :cond_e

    .line 119
    shl-int/lit8 v1, v1, 0x1c

    .line 121
    add-int/lit8 v0, v0, 0x70

    .line 123
    add-int/2addr v0, v1

    .line 124
    shr-int/lit8 v0, v0, 0x1e

    .line 126
    if-nez v0, :cond_e

    .line 128
    add-long/2addr v8, p0

    .line 129
    invoke-static {v2, v3}, Landroidx/datastore/preferences/protobuf/q4;->y(J)B

    .line 132
    move-result v0

    .line 133
    if-gt v0, v6, :cond_e

    .line 135
    const-wide/16 v0, 0x3

    .line 137
    add-long/2addr p0, v0

    .line 138
    invoke-static {v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->y(J)B

    .line 141
    move-result v0

    .line 142
    if-le v0, v6, :cond_0

    .line 144
    :cond_e
    return v5
.end method

.method private static r([BJI)I
    .locals 10

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/datastore/preferences/protobuf/r4$e;->t([BJI)I

    .line 4
    move-result v0

    .line 5
    sub-int/2addr p3, v0

    .line 6
    int-to-long v0, v0

    .line 7
    add-long/2addr p1, v0

    .line 8
    :cond_0
    :goto_0
    const/4 v0, 0x0

    .line 9
    move v1, v0

    .line 10
    :goto_1
    const-wide/16 v2, 0x1

    .line 12
    if-lez p3, :cond_2

    .line 14
    add-long v4, p1, v2

    .line 16
    invoke-static {p0, p1, p2}, Landroidx/datastore/preferences/protobuf/q4;->A([BJ)B

    .line 19
    move-result v1

    .line 20
    if-ltz v1, :cond_1

    .line 22
    add-int/lit8 p3, p3, -0x1

    .line 24
    move-wide p1, v4

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    move-wide p1, v4

    .line 27
    :cond_2
    if-nez p3, :cond_3

    .line 29
    return v0

    .line 30
    :cond_3
    add-int/lit8 v0, p3, -0x1

    .line 32
    const/16 v4, -0x20

    .line 34
    const/4 v5, -0x1

    .line 35
    const/16 v6, -0x41

    .line 37
    if-ge v1, v4, :cond_7

    .line 39
    if-nez v0, :cond_4

    .line 41
    return v1

    .line 42
    :cond_4
    add-int/lit8 p3, p3, -0x2

    .line 44
    const/16 v0, -0x3e

    .line 46
    if-lt v1, v0, :cond_6

    .line 48
    add-long/2addr v2, p1

    .line 49
    invoke-static {p0, p1, p2}, Landroidx/datastore/preferences/protobuf/q4;->A([BJ)B

    .line 52
    move-result p1

    .line 53
    if-le p1, v6, :cond_5

    .line 55
    goto :goto_2

    .line 56
    :cond_5
    move-wide p1, v2

    .line 57
    goto :goto_0

    .line 58
    :cond_6
    :goto_2
    return v5

    .line 59
    :cond_7
    const/16 v7, -0x10

    .line 61
    const-wide/16 v8, 0x2

    .line 63
    if-ge v1, v7, :cond_c

    .line 65
    const/4 v7, 0x2

    .line 66
    if-ge v0, v7, :cond_8

    .line 68
    invoke-static {p0, v1, p1, p2, v0}, Landroidx/datastore/preferences/protobuf/r4$e;->v([BIJI)I

    .line 71
    move-result p0

    .line 72
    return p0

    .line 73
    :cond_8
    add-int/lit8 p3, p3, -0x3

    .line 75
    add-long/2addr v2, p1

    .line 76
    invoke-static {p0, p1, p2}, Landroidx/datastore/preferences/protobuf/q4;->A([BJ)B

    .line 79
    move-result v0

    .line 80
    if-gt v0, v6, :cond_b

    .line 82
    const/16 v7, -0x60

    .line 84
    if-ne v1, v4, :cond_9

    .line 86
    if-lt v0, v7, :cond_b

    .line 88
    :cond_9
    const/16 v4, -0x13

    .line 90
    if-ne v1, v4, :cond_a

    .line 92
    if-ge v0, v7, :cond_b

    .line 94
    :cond_a
    add-long/2addr p1, v8

    .line 95
    invoke-static {p0, v2, v3}, Landroidx/datastore/preferences/protobuf/q4;->A([BJ)B

    .line 98
    move-result v0

    .line 99
    if-le v0, v6, :cond_0

    .line 101
    :cond_b
    return v5

    .line 102
    :cond_c
    const/4 v4, 0x3

    .line 103
    if-ge v0, v4, :cond_d

    .line 105
    invoke-static {p0, v1, p1, p2, v0}, Landroidx/datastore/preferences/protobuf/r4$e;->v([BIJI)I

    .line 108
    move-result p0

    .line 109
    return p0

    .line 110
    :cond_d
    add-int/lit8 p3, p3, -0x4

    .line 112
    add-long/2addr v2, p1

    .line 113
    invoke-static {p0, p1, p2}, Landroidx/datastore/preferences/protobuf/q4;->A([BJ)B

    .line 116
    move-result v0

    .line 117
    if-gt v0, v6, :cond_e

    .line 119
    shl-int/lit8 v1, v1, 0x1c

    .line 121
    add-int/lit8 v0, v0, 0x70

    .line 123
    add-int/2addr v0, v1

    .line 124
    shr-int/lit8 v0, v0, 0x1e

    .line 126
    if-nez v0, :cond_e

    .line 128
    add-long/2addr v8, p1

    .line 129
    invoke-static {p0, v2, v3}, Landroidx/datastore/preferences/protobuf/q4;->A([BJ)B

    .line 132
    move-result v0

    .line 133
    if-gt v0, v6, :cond_e

    .line 135
    const-wide/16 v0, 0x3

    .line 137
    add-long/2addr p1, v0

    .line 138
    invoke-static {p0, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->A([BJ)B

    .line 141
    move-result v0

    .line 142
    if-le v0, v6, :cond_0

    .line 144
    :cond_e
    return v5
.end method

.method private static s(JI)I
    .locals 6

    .prologue
    .line 1
    const/16 v0, 0x10

    .line 3
    if-ge p2, v0, :cond_0

    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    long-to-int v0, p0

    .line 8
    and-int/lit8 v0, v0, 0x7

    .line 10
    const/16 v1, 0x8

    .line 12
    rsub-int/lit8 v0, v0, 0x8

    .line 14
    move v2, v0

    .line 15
    :goto_0
    if-lez v2, :cond_2

    .line 17
    const-wide/16 v3, 0x1

    .line 19
    add-long/2addr v3, p0

    .line 20
    invoke-static {p0, p1}, Landroidx/datastore/preferences/protobuf/q4;->y(J)B

    .line 23
    move-result p0

    .line 24
    if-gez p0, :cond_1

    .line 26
    sub-int/2addr v0, v2

    .line 27
    return v0

    .line 28
    :cond_1
    add-int/lit8 v2, v2, -0x1

    .line 30
    move-wide p0, v3

    .line 31
    goto :goto_0

    .line 32
    :cond_2
    sub-int v0, p2, v0

    .line 34
    :goto_1
    if-lt v0, v1, :cond_3

    .line 36
    invoke-static {p0, p1}, Landroidx/datastore/preferences/protobuf/q4;->K(J)J

    .line 39
    move-result-wide v2

    .line 40
    const-wide v4, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 45
    and-long/2addr v2, v4

    .line 46
    const-wide/16 v4, 0x0

    .line 48
    cmp-long v2, v2, v4

    .line 50
    if-nez v2, :cond_3

    .line 52
    const-wide/16 v2, 0x8

    .line 54
    add-long/2addr p0, v2

    .line 55
    add-int/lit8 v0, v0, -0x8

    .line 57
    goto :goto_1

    .line 58
    :cond_3
    sub-int/2addr p2, v0

    .line 59
    return p2
.end method

.method private static t([BJI)I
    .locals 4

    .prologue
    .line 1
    const/16 v0, 0x10

    .line 3
    const/4 v1, 0x0

    .line 4
    if-ge p3, v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    :goto_0
    if-ge v1, p3, :cond_2

    .line 9
    const-wide/16 v2, 0x1

    .line 11
    add-long/2addr v2, p1

    .line 12
    invoke-static {p0, p1, p2}, Landroidx/datastore/preferences/protobuf/q4;->A([BJ)B

    .line 15
    move-result p1

    .line 16
    if-gez p1, :cond_1

    .line 18
    return v1

    .line 19
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 21
    move-wide p1, v2

    .line 22
    goto :goto_0

    .line 23
    :cond_2
    return p3
.end method

.method private static u(JII)I
    .locals 2

    .prologue
    .line 1
    if-eqz p3, :cond_2

    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p3, v0, :cond_1

    .line 6
    const/4 v0, 0x2

    .line 7
    if-ne p3, v0, :cond_0

    .line 9
    invoke-static {p0, p1}, Landroidx/datastore/preferences/protobuf/q4;->y(J)B

    .line 12
    move-result p3

    .line 13
    const-wide/16 v0, 0x1

    .line 15
    add-long/2addr p0, v0

    .line 16
    invoke-static {p0, p1}, Landroidx/datastore/preferences/protobuf/q4;->y(J)B

    .line 19
    move-result p0

    .line 20
    invoke-static {p2, p3, p0}, Landroidx/datastore/preferences/protobuf/r4;->b(III)I

    .line 23
    move-result p0

    .line 24
    return p0

    .line 25
    :cond_0
    new-instance p0, Ljava/lang/AssertionError;

    .line 27
    invoke-direct {p0}, Ljava/lang/AssertionError;-><init>()V

    .line 30
    throw p0

    .line 31
    :cond_1
    invoke-static {p0, p1}, Landroidx/datastore/preferences/protobuf/q4;->y(J)B

    .line 34
    move-result p0

    .line 35
    invoke-static {p2, p0}, Landroidx/datastore/preferences/protobuf/r4;->a(II)I

    .line 38
    move-result p0

    .line 39
    return p0

    .line 40
    :cond_2
    invoke-static {p2}, Landroidx/datastore/preferences/protobuf/r4;->d(I)I

    .line 43
    move-result p0

    .line 44
    return p0
.end method

.method private static v([BIJI)I
    .locals 2

    .prologue
    .line 1
    if-eqz p4, :cond_2

    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p4, v0, :cond_1

    .line 6
    const/4 v0, 0x2

    .line 7
    if-ne p4, v0, :cond_0

    .line 9
    invoke-static {p0, p2, p3}, Landroidx/datastore/preferences/protobuf/q4;->A([BJ)B

    .line 12
    move-result p4

    .line 13
    const-wide/16 v0, 0x1

    .line 15
    add-long/2addr p2, v0

    .line 16
    invoke-static {p0, p2, p3}, Landroidx/datastore/preferences/protobuf/q4;->A([BJ)B

    .line 19
    move-result p0

    .line 20
    invoke-static {p1, p4, p0}, Landroidx/datastore/preferences/protobuf/r4;->b(III)I

    .line 23
    move-result p0

    .line 24
    return p0

    .line 25
    :cond_0
    new-instance p0, Ljava/lang/AssertionError;

    .line 27
    invoke-direct {p0}, Ljava/lang/AssertionError;-><init>()V

    .line 30
    throw p0

    .line 31
    :cond_1
    invoke-static {p0, p2, p3}, Landroidx/datastore/preferences/protobuf/q4;->A([BJ)B

    .line 34
    move-result p0

    .line 35
    invoke-static {p1, p0}, Landroidx/datastore/preferences/protobuf/r4;->a(II)I

    .line 38
    move-result p0

    .line 39
    return p0

    .line 40
    :cond_2
    invoke-static {p1}, Landroidx/datastore/preferences/protobuf/r4;->d(I)I

    .line 43
    move-result p0

    .line 44
    return p0
.end method


# virtual methods
.method b([BII)Ljava/lang/String;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .prologue
    .line 1
    or-int v0, p2, p3

    .line 3
    array-length v1, p1

    .line 4
    sub-int/2addr v1, p2

    .line 5
    sub-int/2addr v1, p3

    .line 6
    or-int/2addr v0, v1

    .line 7
    if-ltz v0, :cond_9

    .line 9
    add-int v0, p2, p3

    .line 11
    new-array v5, p3, [C

    .line 13
    const/4 p3, 0x0

    .line 14
    move v1, p3

    .line 15
    :goto_0
    if-ge p2, v0, :cond_0

    .line 17
    int-to-long v2, p2

    .line 18
    invoke-static {p1, v2, v3}, Landroidx/datastore/preferences/protobuf/q4;->A([BJ)B

    .line 21
    move-result v2

    .line 22
    if-ltz v2, :cond_0

    .line 24
    add-int/lit8 p2, p2, 0x1

    .line 26
    add-int/lit8 v3, v1, 0x1

    .line 28
    int-to-char v2, v2

    .line 29
    aput-char v2, v5, v1

    .line 31
    move v1, v3

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move v6, v1

    .line 34
    :goto_1
    if-ge p2, v0, :cond_8

    .line 36
    add-int/lit8 v1, p2, 0x1

    .line 38
    int-to-long v2, p2

    .line 39
    invoke-static {p1, v2, v3}, Landroidx/datastore/preferences/protobuf/q4;->A([BJ)B

    .line 42
    move-result v2

    .line 43
    if-ltz v2, :cond_2

    .line 45
    add-int/lit8 p2, v6, 0x1

    .line 47
    int-to-char v2, v2

    .line 48
    aput-char v2, v5, v6

    .line 50
    :goto_2
    if-ge v1, v0, :cond_1

    .line 52
    int-to-long v2, v1

    .line 53
    invoke-static {p1, v2, v3}, Landroidx/datastore/preferences/protobuf/q4;->A([BJ)B

    .line 56
    move-result v2

    .line 57
    if-ltz v2, :cond_1

    .line 59
    add-int/lit8 v1, v1, 0x1

    .line 61
    add-int/lit8 v3, p2, 0x1

    .line 63
    int-to-char v2, v2

    .line 64
    aput-char v2, v5, p2

    .line 66
    move p2, v3

    .line 67
    goto :goto_2

    .line 68
    :cond_1
    move v6, p2

    .line 69
    move p2, v1

    .line 70
    goto :goto_1

    .line 71
    :cond_2
    invoke-static {v2}, Landroidx/datastore/preferences/protobuf/r4$a;->d(B)Z

    .line 74
    move-result v3

    .line 75
    if-eqz v3, :cond_4

    .line 77
    if-ge v1, v0, :cond_3

    .line 79
    add-int/lit8 p2, p2, 0x2

    .line 81
    int-to-long v3, v1

    .line 82
    invoke-static {p1, v3, v4}, Landroidx/datastore/preferences/protobuf/q4;->A([BJ)B

    .line 85
    move-result v1

    .line 86
    add-int/lit8 v3, v6, 0x1

    .line 88
    invoke-static {v2, v1, v5, v6}, Landroidx/datastore/preferences/protobuf/r4$a;->e(BB[CI)V

    .line 91
    move v6, v3

    .line 92
    goto :goto_1

    .line 93
    :cond_3
    invoke-static {}, Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;->d()Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;

    .line 96
    move-result-object p1

    .line 97
    throw p1

    .line 98
    :cond_4
    invoke-static {v2}, Landroidx/datastore/preferences/protobuf/r4$a;->f(B)Z

    .line 101
    move-result v3

    .line 102
    if-eqz v3, :cond_6

    .line 104
    add-int/lit8 v3, v0, -0x1

    .line 106
    if-ge v1, v3, :cond_5

    .line 108
    add-int/lit8 v3, p2, 0x2

    .line 110
    int-to-long v7, v1

    .line 111
    invoke-static {p1, v7, v8}, Landroidx/datastore/preferences/protobuf/q4;->A([BJ)B

    .line 114
    move-result v1

    .line 115
    add-int/lit8 p2, p2, 0x3

    .line 117
    int-to-long v3, v3

    .line 118
    invoke-static {p1, v3, v4}, Landroidx/datastore/preferences/protobuf/q4;->A([BJ)B

    .line 121
    move-result v3

    .line 122
    add-int/lit8 v4, v6, 0x1

    .line 124
    invoke-static {v2, v1, v3, v5, v6}, Landroidx/datastore/preferences/protobuf/r4$a;->g(BBB[CI)V

    .line 127
    move v6, v4

    .line 128
    goto :goto_1

    .line 129
    :cond_5
    invoke-static {}, Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;->d()Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;

    .line 132
    move-result-object p1

    .line 133
    throw p1

    .line 134
    :cond_6
    add-int/lit8 v3, v0, -0x2

    .line 136
    if-ge v1, v3, :cond_7

    .line 138
    add-int/lit8 v3, p2, 0x2

    .line 140
    int-to-long v7, v1

    .line 141
    invoke-static {p1, v7, v8}, Landroidx/datastore/preferences/protobuf/q4;->A([BJ)B

    .line 144
    move-result v1

    .line 145
    add-int/lit8 v4, p2, 0x3

    .line 147
    int-to-long v7, v3

    .line 148
    invoke-static {p1, v7, v8}, Landroidx/datastore/preferences/protobuf/q4;->A([BJ)B

    .line 151
    move-result v3

    .line 152
    add-int/lit8 p2, p2, 0x4

    .line 154
    int-to-long v7, v4

    .line 155
    invoke-static {p1, v7, v8}, Landroidx/datastore/preferences/protobuf/q4;->A([BJ)B

    .line 158
    move-result v4

    .line 159
    move v9, v2

    .line 160
    move v2, v1

    .line 161
    move v1, v9

    .line 162
    invoke-static/range {v1 .. v6}, Landroidx/datastore/preferences/protobuf/r4$a;->a(BBBB[CI)V

    .line 165
    add-int/lit8 v6, v6, 0x2

    .line 167
    goto/16 :goto_1

    .line 169
    :cond_7
    invoke-static {}, Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;->d()Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;

    .line 172
    move-result-object p1

    .line 173
    throw p1

    .line 174
    :cond_8
    new-instance p1, Ljava/lang/String;

    .line 176
    invoke-direct {p1, v5, p3, v6}, Ljava/lang/String;-><init>([CII)V

    .line 179
    return-object p1

    .line 180
    :cond_9
    new-instance v0, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 182
    array-length p1, p1

    .line 183
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 186
    move-result-object p1

    .line 187
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 190
    move-result-object p2

    .line 191
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 194
    move-result-object p3

    .line 195
    filled-new-array {p1, p2, p3}, [Ljava/lang/Object;

    .line 198
    move-result-object p1

    .line 199
    const-string p2, "buffer length=%d, index=%d, size=%d"

    .line 201
    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 204
    move-result-object p1

    .line 205
    invoke-direct {v0, p1}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 208
    throw v0
.end method

.method d(Ljava/nio/ByteBuffer;II)Ljava/lang/String;
    .locals 20
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .prologue
    .line 1
    move/from16 v0, p2

    .line 3
    move/from16 v1, p3

    .line 5
    or-int v2, v0, v1

    .line 7
    invoke-virtual/range {p1 .. p1}, Ljava/nio/Buffer;->limit()I

    .line 10
    move-result v3

    .line 11
    sub-int/2addr v3, v0

    .line 12
    sub-int/2addr v3, v1

    .line 13
    or-int/2addr v2, v3

    .line 14
    if-ltz v2, :cond_9

    .line 16
    invoke-static/range {p1 .. p1}, Landroidx/datastore/preferences/protobuf/q4;->i(Ljava/nio/ByteBuffer;)J

    .line 19
    move-result-wide v2

    .line 20
    int-to-long v4, v0

    .line 21
    add-long/2addr v2, v4

    .line 22
    int-to-long v4, v1

    .line 23
    add-long/2addr v4, v2

    .line 24
    new-array v10, v1, [C

    .line 26
    const/4 v0, 0x0

    .line 27
    move v1, v0

    .line 28
    :goto_0
    cmp-long v6, v2, v4

    .line 30
    const-wide/16 v12, 0x1

    .line 32
    if-gez v6, :cond_0

    .line 34
    invoke-static {v2, v3}, Landroidx/datastore/preferences/protobuf/q4;->y(J)B

    .line 37
    move-result v6

    .line 38
    if-ltz v6, :cond_0

    .line 40
    add-long/2addr v2, v12

    .line 41
    add-int/lit8 v7, v1, 0x1

    .line 43
    int-to-char v6, v6

    .line 44
    aput-char v6, v10, v1

    .line 46
    move v1, v7

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    move v11, v1

    .line 49
    :goto_1
    cmp-long v1, v2, v4

    .line 51
    if-gez v1, :cond_8

    .line 53
    add-long v6, v2, v12

    .line 55
    move-wide v7, v6

    .line 56
    invoke-static {v2, v3}, Landroidx/datastore/preferences/protobuf/q4;->y(J)B

    .line 59
    move-result v6

    .line 60
    if-ltz v6, :cond_2

    .line 62
    add-int/lit8 v1, v11, 0x1

    .line 64
    int-to-char v2, v6

    .line 65
    aput-char v2, v10, v11

    .line 67
    move-wide v6, v7

    .line 68
    :goto_2
    cmp-long v2, v6, v4

    .line 70
    if-gez v2, :cond_1

    .line 72
    invoke-static {v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->y(J)B

    .line 75
    move-result v2

    .line 76
    if-ltz v2, :cond_1

    .line 78
    add-long/2addr v6, v12

    .line 79
    add-int/lit8 v3, v1, 0x1

    .line 81
    int-to-char v2, v2

    .line 82
    aput-char v2, v10, v1

    .line 84
    move v1, v3

    .line 85
    goto :goto_2

    .line 86
    :cond_1
    move v11, v1

    .line 87
    move-wide v2, v6

    .line 88
    goto :goto_1

    .line 89
    :cond_2
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/r4$a;->d(B)Z

    .line 92
    move-result v1

    .line 93
    const-wide/16 v14, 0x2

    .line 95
    if-eqz v1, :cond_4

    .line 97
    cmp-long v1, v7, v4

    .line 99
    if-gez v1, :cond_3

    .line 101
    add-long/2addr v2, v14

    .line 102
    invoke-static {v7, v8}, Landroidx/datastore/preferences/protobuf/q4;->y(J)B

    .line 105
    move-result v1

    .line 106
    add-int/lit8 v7, v11, 0x1

    .line 108
    invoke-static {v6, v1, v10, v11}, Landroidx/datastore/preferences/protobuf/r4$a;->e(BB[CI)V

    .line 111
    move v11, v7

    .line 112
    goto :goto_1

    .line 113
    :cond_3
    invoke-static {}, Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;->d()Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;

    .line 116
    move-result-object v0

    .line 117
    throw v0

    .line 118
    :cond_4
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/r4$a;->f(B)Z

    .line 121
    move-result v1

    .line 122
    const-wide/16 v16, 0x3

    .line 124
    if-eqz v1, :cond_6

    .line 126
    sub-long v18, v4, v12

    .line 128
    cmp-long v1, v7, v18

    .line 130
    if-gez v1, :cond_5

    .line 132
    add-long/2addr v14, v2

    .line 133
    invoke-static {v7, v8}, Landroidx/datastore/preferences/protobuf/q4;->y(J)B

    .line 136
    move-result v1

    .line 137
    add-long v2, v2, v16

    .line 139
    invoke-static {v14, v15}, Landroidx/datastore/preferences/protobuf/q4;->y(J)B

    .line 142
    move-result v7

    .line 143
    add-int/lit8 v8, v11, 0x1

    .line 145
    invoke-static {v6, v1, v7, v10, v11}, Landroidx/datastore/preferences/protobuf/r4$a;->g(BBB[CI)V

    .line 148
    move v11, v8

    .line 149
    goto :goto_1

    .line 150
    :cond_5
    invoke-static {}, Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;->d()Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;

    .line 153
    move-result-object v0

    .line 154
    throw v0

    .line 155
    :cond_6
    sub-long v18, v4, v14

    .line 157
    cmp-long v1, v7, v18

    .line 159
    if-gez v1, :cond_7

    .line 161
    add-long/2addr v14, v2

    .line 162
    invoke-static {v7, v8}, Landroidx/datastore/preferences/protobuf/q4;->y(J)B

    .line 165
    move-result v7

    .line 166
    add-long v16, v2, v16

    .line 168
    invoke-static {v14, v15}, Landroidx/datastore/preferences/protobuf/q4;->y(J)B

    .line 171
    move-result v8

    .line 172
    const-wide/16 v14, 0x4

    .line 174
    add-long/2addr v2, v14

    .line 175
    invoke-static/range {v16 .. v17}, Landroidx/datastore/preferences/protobuf/q4;->y(J)B

    .line 178
    move-result v9

    .line 179
    invoke-static/range {v6 .. v11}, Landroidx/datastore/preferences/protobuf/r4$a;->a(BBBB[CI)V

    .line 182
    add-int/lit8 v11, v11, 0x2

    .line 184
    goto/16 :goto_1

    .line 186
    :cond_7
    invoke-static {}, Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;->d()Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;

    .line 189
    move-result-object v0

    .line 190
    throw v0

    .line 191
    :cond_8
    new-instance v1, Ljava/lang/String;

    .line 193
    invoke-direct {v1, v10, v0, v11}, Ljava/lang/String;-><init>([CII)V

    .line 196
    return-object v1

    .line 197
    :cond_9
    new-instance v2, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 199
    invoke-virtual/range {p1 .. p1}, Ljava/nio/Buffer;->limit()I

    .line 202
    move-result v3

    .line 203
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 206
    move-result-object v3

    .line 207
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 210
    move-result-object v0

    .line 211
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 214
    move-result-object v1

    .line 215
    filled-new-array {v3, v0, v1}, [Ljava/lang/Object;

    .line 218
    move-result-object v0

    .line 219
    const-string v1, "buffer limit=%d, index=%d, limit=%d"

    .line 221
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 224
    move-result-object v0

    .line 225
    invoke-direct {v2, v0}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 228
    throw v2
.end method

.method e(Ljava/lang/CharSequence;[BII)I
    .locals 23

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    move-object/from16 v1, p2

    .line 5
    move/from16 v2, p3

    .line 7
    move/from16 v3, p4

    .line 9
    int-to-long v4, v2

    .line 10
    int-to-long v6, v3

    .line 11
    add-long/2addr v6, v4

    .line 12
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 15
    move-result v8

    .line 16
    const-string v9, " at index "

    .line 18
    const-string v10, "Failed writing "

    .line 20
    if-gt v8, v3, :cond_c

    .line 22
    array-length v11, v1

    .line 23
    sub-int/2addr v11, v3

    .line 24
    if-lt v11, v2, :cond_c

    .line 26
    const/4 v2, 0x0

    .line 27
    :goto_0
    const-wide/16 v11, 0x1

    .line 29
    const/16 v3, 0x80

    .line 31
    if-ge v2, v8, :cond_0

    .line 33
    invoke-interface {v0, v2}, Ljava/lang/CharSequence;->charAt(I)C

    .line 36
    move-result v13

    .line 37
    if-ge v13, v3, :cond_0

    .line 39
    add-long/2addr v11, v4

    .line 40
    int-to-byte v3, v13

    .line 41
    invoke-static {v1, v4, v5, v3}, Landroidx/datastore/preferences/protobuf/q4;->d0([BJB)V

    .line 44
    add-int/lit8 v2, v2, 0x1

    .line 46
    move-wide v4, v11

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    if-ne v2, v8, :cond_1

    .line 50
    long-to-int v0, v4

    .line 51
    return v0

    .line 52
    :cond_1
    :goto_1
    if-ge v2, v8, :cond_b

    .line 54
    invoke-interface {v0, v2}, Ljava/lang/CharSequence;->charAt(I)C

    .line 57
    move-result v13

    .line 58
    if-ge v13, v3, :cond_2

    .line 60
    cmp-long v14, v4, v6

    .line 62
    if-gez v14, :cond_2

    .line 64
    add-long v14, v4, v11

    .line 66
    int-to-byte v13, v13

    .line 67
    invoke-static {v1, v4, v5, v13}, Landroidx/datastore/preferences/protobuf/q4;->d0([BJB)V

    .line 70
    move-wide/from16 v19, v6

    .line 72
    move-wide/from16 p3, v11

    .line 74
    move-wide v4, v14

    .line 75
    goto/16 :goto_4

    .line 77
    :cond_2
    const/16 v14, 0x800

    .line 79
    const-wide/16 v15, 0x2

    .line 81
    if-ge v13, v14, :cond_3

    .line 83
    sub-long v17, v6, v15

    .line 85
    cmp-long v14, v4, v17

    .line 87
    if-gtz v14, :cond_3

    .line 89
    move-wide/from16 p3, v11

    .line 91
    add-long v11, v4, p3

    .line 93
    ushr-int/lit8 v14, v13, 0x6

    .line 95
    or-int/lit16 v14, v14, 0x3c0

    .line 97
    int-to-byte v14, v14

    .line 98
    invoke-static {v1, v4, v5, v14}, Landroidx/datastore/preferences/protobuf/q4;->d0([BJB)V

    .line 101
    add-long/2addr v4, v15

    .line 102
    and-int/lit8 v13, v13, 0x3f

    .line 104
    or-int/2addr v13, v3

    .line 105
    int-to-byte v13, v13

    .line 106
    invoke-static {v1, v11, v12, v13}, Landroidx/datastore/preferences/protobuf/q4;->d0([BJB)V

    .line 109
    move-wide/from16 v19, v6

    .line 111
    goto/16 :goto_4

    .line 113
    :cond_3
    move-wide/from16 p3, v11

    .line 115
    const v11, 0xdfff

    .line 118
    const v12, 0xd800

    .line 121
    const-wide/16 v17, 0x3

    .line 123
    if-lt v13, v12, :cond_5

    .line 125
    if-ge v11, v13, :cond_4

    .line 127
    goto :goto_2

    .line 128
    :cond_4
    move-wide/from16 v19, v6

    .line 130
    goto :goto_3

    .line 131
    :cond_5
    :goto_2
    sub-long v19, v6, v17

    .line 133
    cmp-long v14, v4, v19

    .line 135
    if-gtz v14, :cond_4

    .line 137
    add-long v11, v4, p3

    .line 139
    ushr-int/lit8 v14, v13, 0xc

    .line 141
    or-int/lit16 v14, v14, 0x1e0

    .line 143
    int-to-byte v14, v14

    .line 144
    invoke-static {v1, v4, v5, v14}, Landroidx/datastore/preferences/protobuf/q4;->d0([BJB)V

    .line 147
    add-long v14, v4, v15

    .line 149
    ushr-int/lit8 v16, v13, 0x6

    .line 151
    move-wide/from16 v19, v6

    .line 153
    and-int/lit8 v6, v16, 0x3f

    .line 155
    or-int/2addr v6, v3

    .line 156
    int-to-byte v6, v6

    .line 157
    invoke-static {v1, v11, v12, v6}, Landroidx/datastore/preferences/protobuf/q4;->d0([BJB)V

    .line 160
    add-long v4, v4, v17

    .line 162
    and-int/lit8 v6, v13, 0x3f

    .line 164
    or-int/2addr v6, v3

    .line 165
    int-to-byte v6, v6

    .line 166
    invoke-static {v1, v14, v15, v6}, Landroidx/datastore/preferences/protobuf/q4;->d0([BJB)V

    .line 169
    goto :goto_4

    .line 170
    :goto_3
    const-wide/16 v6, 0x4

    .line 172
    sub-long v21, v19, v6

    .line 174
    cmp-long v14, v4, v21

    .line 176
    if-gtz v14, :cond_8

    .line 178
    add-int/lit8 v11, v2, 0x1

    .line 180
    if-eq v11, v8, :cond_7

    .line 182
    invoke-interface {v0, v11}, Ljava/lang/CharSequence;->charAt(I)C

    .line 185
    move-result v2

    .line 186
    invoke-static {v13, v2}, Ljava/lang/Character;->isSurrogatePair(CC)Z

    .line 189
    move-result v12

    .line 190
    if-eqz v12, :cond_6

    .line 192
    invoke-static {v13, v2}, Ljava/lang/Character;->toCodePoint(CC)I

    .line 195
    move-result v2

    .line 196
    add-long v12, v4, p3

    .line 198
    ushr-int/lit8 v14, v2, 0x12

    .line 200
    or-int/lit16 v14, v14, 0xf0

    .line 202
    int-to-byte v14, v14

    .line 203
    invoke-static {v1, v4, v5, v14}, Landroidx/datastore/preferences/protobuf/q4;->d0([BJB)V

    .line 206
    add-long v14, v4, v15

    .line 208
    ushr-int/lit8 v16, v2, 0xc

    .line 210
    move-wide/from16 v21, v6

    .line 212
    and-int/lit8 v6, v16, 0x3f

    .line 214
    or-int/2addr v6, v3

    .line 215
    int-to-byte v6, v6

    .line 216
    invoke-static {v1, v12, v13, v6}, Landroidx/datastore/preferences/protobuf/q4;->d0([BJB)V

    .line 219
    add-long v6, v4, v17

    .line 221
    ushr-int/lit8 v12, v2, 0x6

    .line 223
    and-int/lit8 v12, v12, 0x3f

    .line 225
    or-int/2addr v12, v3

    .line 226
    int-to-byte v12, v12

    .line 227
    invoke-static {v1, v14, v15, v12}, Landroidx/datastore/preferences/protobuf/q4;->d0([BJB)V

    .line 230
    add-long v4, v4, v21

    .line 232
    and-int/lit8 v2, v2, 0x3f

    .line 234
    or-int/2addr v2, v3

    .line 235
    int-to-byte v2, v2

    .line 236
    invoke-static {v1, v6, v7, v2}, Landroidx/datastore/preferences/protobuf/q4;->d0([BJB)V

    .line 239
    move v2, v11

    .line 240
    :goto_4
    add-int/lit8 v2, v2, 0x1

    .line 242
    move-wide/from16 v11, p3

    .line 244
    move-wide/from16 v6, v19

    .line 246
    goto/16 :goto_1

    .line 248
    :cond_6
    move v2, v11

    .line 249
    :cond_7
    new-instance v0, Landroidx/datastore/preferences/protobuf/r4$d;

    .line 251
    add-int/lit8 v2, v2, -0x1

    .line 253
    invoke-direct {v0, v2, v8}, Landroidx/datastore/preferences/protobuf/r4$d;-><init>(II)V

    .line 256
    throw v0

    .line 257
    :cond_8
    if-gt v12, v13, :cond_a

    .line 259
    if-gt v13, v11, :cond_a

    .line 261
    add-int/lit8 v1, v2, 0x1

    .line 263
    if-eq v1, v8, :cond_9

    .line 265
    invoke-interface {v0, v1}, Ljava/lang/CharSequence;->charAt(I)C

    .line 268
    move-result v0

    .line 269
    invoke-static {v13, v0}, Ljava/lang/Character;->isSurrogatePair(CC)Z

    .line 272
    move-result v0

    .line 273
    if-nez v0, :cond_a

    .line 275
    :cond_9
    new-instance v0, Landroidx/datastore/preferences/protobuf/r4$d;

    .line 277
    invoke-direct {v0, v2, v8}, Landroidx/datastore/preferences/protobuf/r4$d;-><init>(II)V

    .line 280
    throw v0

    .line 281
    :cond_a
    new-instance v0, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 283
    new-instance v1, Ljava/lang/StringBuilder;

    .line 285
    invoke-direct {v1, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 288
    invoke-virtual {v1, v13}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 291
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 294
    invoke-virtual {v1, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 297
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 300
    move-result-object v1

    .line 301
    invoke-direct {v0, v1}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 304
    throw v0

    .line 305
    :cond_b
    long-to-int v0, v4

    .line 306
    return v0

    .line 307
    :cond_c
    new-instance v1, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 309
    new-instance v4, Ljava/lang/StringBuilder;

    .line 311
    invoke-direct {v4, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 314
    add-int/lit8 v8, v8, -0x1

    .line 316
    invoke-interface {v0, v8}, Ljava/lang/CharSequence;->charAt(I)C

    .line 319
    move-result v0

    .line 320
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 323
    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 326
    add-int v0, v2, v3

    .line 328
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 331
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 334
    move-result-object v0

    .line 335
    invoke-direct {v1, v0}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 338
    throw v1
.end method

.method h(Ljava/lang/CharSequence;Ljava/nio/ByteBuffer;)V
    .locals 26

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    move-object/from16 v1, p2

    .line 5
    invoke-static {v1}, Landroidx/datastore/preferences/protobuf/q4;->i(Ljava/nio/ByteBuffer;)J

    .line 8
    move-result-wide v2

    .line 9
    invoke-virtual {v1}, Ljava/nio/Buffer;->position()I

    .line 12
    move-result v4

    .line 13
    int-to-long v4, v4

    .line 14
    add-long/2addr v4, v2

    .line 15
    invoke-virtual {v1}, Ljava/nio/Buffer;->limit()I

    .line 18
    move-result v6

    .line 19
    int-to-long v6, v6

    .line 20
    add-long/2addr v6, v2

    .line 21
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 24
    move-result v8

    .line 25
    int-to-long v9, v8

    .line 26
    sub-long v11, v6, v4

    .line 28
    cmp-long v9, v9, v11

    .line 30
    const-string v10, " at index "

    .line 32
    const-string v11, "Failed writing "

    .line 34
    if-gtz v9, :cond_c

    .line 36
    const/4 v9, 0x0

    .line 37
    :goto_0
    const-wide/16 v12, 0x1

    .line 39
    const/16 v14, 0x80

    .line 41
    if-ge v9, v8, :cond_0

    .line 43
    invoke-interface {v0, v9}, Ljava/lang/CharSequence;->charAt(I)C

    .line 46
    move-result v15

    .line 47
    if-ge v15, v14, :cond_0

    .line 49
    add-long/2addr v12, v4

    .line 50
    int-to-byte v14, v15

    .line 51
    invoke-static {v4, v5, v14}, Landroidx/datastore/preferences/protobuf/q4;->b0(JB)V

    .line 54
    add-int/lit8 v9, v9, 0x1

    .line 56
    move-wide v4, v12

    .line 57
    goto :goto_0

    .line 58
    :cond_0
    if-ne v9, v8, :cond_1

    .line 60
    sub-long/2addr v4, v2

    .line 61
    long-to-int v0, v4

    .line 62
    invoke-virtual {v1, v0}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 65
    return-void

    .line 66
    :cond_1
    :goto_1
    if-ge v9, v8, :cond_b

    .line 68
    invoke-interface {v0, v9}, Ljava/lang/CharSequence;->charAt(I)C

    .line 71
    move-result v15

    .line 72
    if-ge v15, v14, :cond_2

    .line 74
    cmp-long v16, v4, v6

    .line 76
    if-gez v16, :cond_2

    .line 78
    add-long v16, v4, v12

    .line 80
    int-to-byte v15, v15

    .line 81
    invoke-static {v4, v5, v15}, Landroidx/datastore/preferences/protobuf/q4;->b0(JB)V

    .line 84
    move-wide/from16 v22, v2

    .line 86
    move-wide/from16 v24, v6

    .line 88
    move v2, v14

    .line 89
    move-wide/from16 v4, v16

    .line 91
    move-wide/from16 v16, v12

    .line 93
    goto/16 :goto_5

    .line 95
    :cond_2
    move-wide/from16 v16, v12

    .line 97
    const/16 v12, 0x800

    .line 99
    const-wide/16 v18, 0x2

    .line 101
    if-ge v15, v12, :cond_3

    .line 103
    sub-long v12, v6, v18

    .line 105
    cmp-long v12, v4, v12

    .line 107
    if-gtz v12, :cond_3

    .line 109
    add-long v12, v4, v16

    .line 111
    ushr-int/lit8 v14, v15, 0x6

    .line 113
    or-int/lit16 v14, v14, 0x3c0

    .line 115
    int-to-byte v14, v14

    .line 116
    invoke-static {v4, v5, v14}, Landroidx/datastore/preferences/protobuf/q4;->b0(JB)V

    .line 119
    add-long v4, v4, v18

    .line 121
    and-int/lit8 v14, v15, 0x3f

    .line 123
    const/16 v15, 0x80

    .line 125
    or-int/2addr v14, v15

    .line 126
    int-to-byte v14, v14

    .line 127
    invoke-static {v12, v13, v14}, Landroidx/datastore/preferences/protobuf/q4;->b0(JB)V

    .line 130
    move-wide/from16 v22, v2

    .line 132
    move-wide/from16 v24, v6

    .line 134
    :goto_2
    const/16 v2, 0x80

    .line 136
    goto/16 :goto_5

    .line 138
    :cond_3
    const v12, 0xdfff

    .line 141
    const v13, 0xd800

    .line 144
    const-wide/16 v20, 0x3

    .line 146
    if-lt v15, v13, :cond_5

    .line 148
    if-ge v12, v15, :cond_4

    .line 150
    goto :goto_3

    .line 151
    :cond_4
    move-wide/from16 v22, v2

    .line 153
    move-wide/from16 v24, v6

    .line 155
    goto :goto_4

    .line 156
    :cond_5
    :goto_3
    sub-long v22, v6, v20

    .line 158
    cmp-long v14, v4, v22

    .line 160
    if-gtz v14, :cond_4

    .line 162
    add-long v12, v4, v16

    .line 164
    ushr-int/lit8 v14, v15, 0xc

    .line 166
    or-int/lit16 v14, v14, 0x1e0

    .line 168
    int-to-byte v14, v14

    .line 169
    invoke-static {v4, v5, v14}, Landroidx/datastore/preferences/protobuf/q4;->b0(JB)V

    .line 172
    move-wide/from16 v22, v2

    .line 174
    add-long v2, v4, v18

    .line 176
    ushr-int/lit8 v14, v15, 0x6

    .line 178
    and-int/lit8 v14, v14, 0x3f

    .line 180
    move-wide/from16 v24, v6

    .line 182
    const/16 v6, 0x80

    .line 184
    or-int/lit16 v7, v14, 0x80

    .line 186
    int-to-byte v7, v7

    .line 187
    invoke-static {v12, v13, v7}, Landroidx/datastore/preferences/protobuf/q4;->b0(JB)V

    .line 190
    add-long v4, v4, v20

    .line 192
    and-int/lit8 v7, v15, 0x3f

    .line 194
    or-int/2addr v7, v6

    .line 195
    int-to-byte v6, v7

    .line 196
    invoke-static {v2, v3, v6}, Landroidx/datastore/preferences/protobuf/q4;->b0(JB)V

    .line 199
    goto :goto_2

    .line 200
    :goto_4
    const-wide/16 v2, 0x4

    .line 202
    sub-long v6, v24, v2

    .line 204
    cmp-long v6, v4, v6

    .line 206
    if-gtz v6, :cond_8

    .line 208
    add-int/lit8 v6, v9, 0x1

    .line 210
    if-eq v6, v8, :cond_7

    .line 212
    invoke-interface {v0, v6}, Ljava/lang/CharSequence;->charAt(I)C

    .line 215
    move-result v7

    .line 216
    invoke-static {v15, v7}, Ljava/lang/Character;->isSurrogatePair(CC)Z

    .line 219
    move-result v9

    .line 220
    if-eqz v9, :cond_6

    .line 222
    invoke-static {v15, v7}, Ljava/lang/Character;->toCodePoint(CC)I

    .line 225
    move-result v7

    .line 226
    add-long v12, v4, v16

    .line 228
    ushr-int/lit8 v9, v7, 0x12

    .line 230
    or-int/lit16 v9, v9, 0xf0

    .line 232
    int-to-byte v9, v9

    .line 233
    invoke-static {v4, v5, v9}, Landroidx/datastore/preferences/protobuf/q4;->b0(JB)V

    .line 236
    add-long v14, v4, v18

    .line 238
    ushr-int/lit8 v9, v7, 0xc

    .line 240
    and-int/lit8 v9, v9, 0x3f

    .line 242
    move-wide/from16 v18, v2

    .line 244
    const/16 v2, 0x80

    .line 246
    or-int/lit16 v3, v9, 0x80

    .line 248
    int-to-byte v3, v3

    .line 249
    invoke-static {v12, v13, v3}, Landroidx/datastore/preferences/protobuf/q4;->b0(JB)V

    .line 252
    add-long v12, v4, v20

    .line 254
    ushr-int/lit8 v3, v7, 0x6

    .line 256
    and-int/lit8 v3, v3, 0x3f

    .line 258
    or-int/2addr v3, v2

    .line 259
    int-to-byte v3, v3

    .line 260
    invoke-static {v14, v15, v3}, Landroidx/datastore/preferences/protobuf/q4;->b0(JB)V

    .line 263
    add-long v4, v4, v18

    .line 265
    and-int/lit8 v3, v7, 0x3f

    .line 267
    or-int/2addr v3, v2

    .line 268
    int-to-byte v3, v3

    .line 269
    invoke-static {v12, v13, v3}, Landroidx/datastore/preferences/protobuf/q4;->b0(JB)V

    .line 272
    move v9, v6

    .line 273
    :goto_5
    add-int/lit8 v9, v9, 0x1

    .line 275
    move v14, v2

    .line 276
    move-wide/from16 v12, v16

    .line 278
    move-wide/from16 v2, v22

    .line 280
    move-wide/from16 v6, v24

    .line 282
    goto/16 :goto_1

    .line 284
    :cond_6
    move v9, v6

    .line 285
    :cond_7
    new-instance v0, Landroidx/datastore/preferences/protobuf/r4$d;

    .line 287
    add-int/lit8 v9, v9, -0x1

    .line 289
    invoke-direct {v0, v9, v8}, Landroidx/datastore/preferences/protobuf/r4$d;-><init>(II)V

    .line 292
    throw v0

    .line 293
    :cond_8
    if-gt v13, v15, :cond_a

    .line 295
    if-gt v15, v12, :cond_a

    .line 297
    add-int/lit8 v1, v9, 0x1

    .line 299
    if-eq v1, v8, :cond_9

    .line 301
    invoke-interface {v0, v1}, Ljava/lang/CharSequence;->charAt(I)C

    .line 304
    move-result v0

    .line 305
    invoke-static {v15, v0}, Ljava/lang/Character;->isSurrogatePair(CC)Z

    .line 308
    move-result v0

    .line 309
    if-nez v0, :cond_a

    .line 311
    :cond_9
    new-instance v0, Landroidx/datastore/preferences/protobuf/r4$d;

    .line 313
    invoke-direct {v0, v9, v8}, Landroidx/datastore/preferences/protobuf/r4$d;-><init>(II)V

    .line 316
    throw v0

    .line 317
    :cond_a
    new-instance v0, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 319
    new-instance v1, Ljava/lang/StringBuilder;

    .line 321
    invoke-direct {v1, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 324
    invoke-virtual {v1, v15}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 327
    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 330
    invoke-virtual {v1, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 333
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 336
    move-result-object v1

    .line 337
    invoke-direct {v0, v1}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 340
    throw v0

    .line 341
    :cond_b
    move-wide/from16 v22, v2

    .line 343
    sub-long v4, v4, v22

    .line 345
    long-to-int v0, v4

    .line 346
    invoke-virtual {v1, v0}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 349
    return-void

    .line 350
    :cond_c
    new-instance v2, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 352
    new-instance v3, Ljava/lang/StringBuilder;

    .line 354
    invoke-direct {v3, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 357
    add-int/lit8 v8, v8, -0x1

    .line 359
    invoke-interface {v0, v8}, Ljava/lang/CharSequence;->charAt(I)C

    .line 362
    move-result v0

    .line 363
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 366
    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 369
    invoke-virtual {v1}, Ljava/nio/Buffer;->limit()I

    .line 372
    move-result v0

    .line 373
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 376
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 379
    move-result-object v0

    .line 380
    invoke-direct {v2, v0}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 383
    throw v2
.end method

.method l(I[BII)I
    .locals 10

    .prologue
    .line 1
    or-int v0, p3, p4

    .line 3
    array-length v1, p2

    .line 4
    sub-int/2addr v1, p4

    .line 5
    or-int/2addr v0, v1

    .line 6
    if-ltz v0, :cond_11

    .line 8
    int-to-long v0, p3

    .line 9
    int-to-long p3, p4

    .line 10
    if-eqz p1, :cond_10

    .line 12
    cmp-long v2, v0, p3

    .line 14
    if-ltz v2, :cond_0

    .line 16
    return p1

    .line 17
    :cond_0
    int-to-byte v2, p1

    .line 18
    const/16 v3, -0x20

    .line 20
    const/4 v4, -0x1

    .line 21
    const/16 v5, -0x41

    .line 23
    const-wide/16 v6, 0x1

    .line 25
    if-ge v2, v3, :cond_3

    .line 27
    const/16 p1, -0x3e

    .line 29
    if-lt v2, p1, :cond_2

    .line 31
    add-long/2addr v6, v0

    .line 32
    invoke-static {p2, v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->A([BJ)B

    .line 35
    move-result p1

    .line 36
    if-le p1, v5, :cond_1

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    move-wide v0, v6

    .line 40
    goto/16 :goto_3

    .line 42
    :cond_2
    :goto_0
    return v4

    .line 43
    :cond_3
    const/16 v8, -0x10

    .line 45
    if-ge v2, v8, :cond_a

    .line 47
    shr-int/lit8 p1, p1, 0x8

    .line 49
    not-int p1, p1

    .line 50
    int-to-byte p1, p1

    .line 51
    if-nez p1, :cond_5

    .line 53
    add-long v8, v0, v6

    .line 55
    invoke-static {p2, v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->A([BJ)B

    .line 58
    move-result p1

    .line 59
    cmp-long v0, v8, p3

    .line 61
    if-ltz v0, :cond_4

    .line 63
    invoke-static {v2, p1}, Landroidx/datastore/preferences/protobuf/r4;->a(II)I

    .line 66
    move-result p1

    .line 67
    return p1

    .line 68
    :cond_4
    move-wide v0, v8

    .line 69
    :cond_5
    if-gt p1, v5, :cond_9

    .line 71
    const/16 v8, -0x60

    .line 73
    if-ne v2, v3, :cond_6

    .line 75
    if-lt p1, v8, :cond_9

    .line 77
    :cond_6
    const/16 v3, -0x13

    .line 79
    if-ne v2, v3, :cond_7

    .line 81
    if-ge p1, v8, :cond_9

    .line 83
    :cond_7
    add-long v2, v0, v6

    .line 85
    invoke-static {p2, v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->A([BJ)B

    .line 88
    move-result p1

    .line 89
    if-le p1, v5, :cond_8

    .line 91
    goto :goto_1

    .line 92
    :cond_8
    move-wide v0, v2

    .line 93
    goto :goto_3

    .line 94
    :cond_9
    :goto_1
    return v4

    .line 95
    :cond_a
    shr-int/lit8 v3, p1, 0x8

    .line 97
    not-int v3, v3

    .line 98
    int-to-byte v3, v3

    .line 99
    if-nez v3, :cond_c

    .line 101
    add-long v8, v0, v6

    .line 103
    invoke-static {p2, v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->A([BJ)B

    .line 106
    move-result v3

    .line 107
    cmp-long p1, v8, p3

    .line 109
    if-ltz p1, :cond_b

    .line 111
    invoke-static {v2, v3}, Landroidx/datastore/preferences/protobuf/r4;->a(II)I

    .line 114
    move-result p1

    .line 115
    return p1

    .line 116
    :cond_b
    const/4 p1, 0x0

    .line 117
    move-wide v0, v8

    .line 118
    goto :goto_2

    .line 119
    :cond_c
    shr-int/lit8 p1, p1, 0x10

    .line 121
    int-to-byte p1, p1

    .line 122
    :goto_2
    if-nez p1, :cond_e

    .line 124
    add-long v8, v0, v6

    .line 126
    invoke-static {p2, v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->A([BJ)B

    .line 129
    move-result p1

    .line 130
    cmp-long v0, v8, p3

    .line 132
    if-ltz v0, :cond_d

    .line 134
    invoke-static {v2, v3, p1}, Landroidx/datastore/preferences/protobuf/r4;->b(III)I

    .line 137
    move-result p1

    .line 138
    return p1

    .line 139
    :cond_d
    move-wide v0, v8

    .line 140
    :cond_e
    if-gt v3, v5, :cond_f

    .line 142
    shl-int/lit8 v2, v2, 0x1c

    .line 144
    add-int/lit8 v3, v3, 0x70

    .line 146
    add-int/2addr v3, v2

    .line 147
    shr-int/lit8 v2, v3, 0x1e

    .line 149
    if-nez v2, :cond_f

    .line 151
    if-gt p1, v5, :cond_f

    .line 153
    add-long v2, v0, v6

    .line 155
    invoke-static {p2, v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->A([BJ)B

    .line 158
    move-result p1

    .line 159
    if-le p1, v5, :cond_8

    .line 161
    :cond_f
    return v4

    .line 162
    :cond_10
    :goto_3
    sub-long/2addr p3, v0

    .line 163
    long-to-int p1, p3

    .line 164
    invoke-static {p2, v0, v1, p1}, Landroidx/datastore/preferences/protobuf/r4$e;->r([BJI)I

    .line 167
    move-result p1

    .line 168
    return p1

    .line 169
    :cond_11
    new-instance p1, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 171
    array-length p2, p2

    .line 172
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 175
    move-result-object p2

    .line 176
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 179
    move-result-object p3

    .line 180
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 183
    move-result-object p4

    .line 184
    filled-new-array {p2, p3, p4}, [Ljava/lang/Object;

    .line 187
    move-result-object p2

    .line 188
    const-string p3, "Array length=%d, index=%d, limit=%d"

    .line 190
    invoke-static {p3, p2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 193
    move-result-object p2

    .line 194
    invoke-direct {p1, p2}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 197
    throw p1
.end method

.method o(ILjava/nio/ByteBuffer;II)I
    .locals 9

    .prologue
    .line 1
    or-int v0, p3, p4

    .line 3
    invoke-virtual {p2}, Ljava/nio/Buffer;->limit()I

    .line 6
    move-result v1

    .line 7
    sub-int/2addr v1, p4

    .line 8
    or-int/2addr v0, v1

    .line 9
    if-ltz v0, :cond_10

    .line 11
    invoke-static {p2}, Landroidx/datastore/preferences/protobuf/q4;->i(Ljava/nio/ByteBuffer;)J

    .line 14
    move-result-wide v0

    .line 15
    int-to-long v2, p3

    .line 16
    add-long/2addr v0, v2

    .line 17
    sub-int/2addr p4, p3

    .line 18
    int-to-long p2, p4

    .line 19
    add-long/2addr p2, v0

    .line 20
    if-eqz p1, :cond_f

    .line 22
    cmp-long p4, v0, p2

    .line 24
    if-ltz p4, :cond_0

    .line 26
    return p1

    .line 27
    :cond_0
    int-to-byte p4, p1

    .line 28
    const/16 v2, -0x20

    .line 30
    const/4 v3, -0x1

    .line 31
    const/16 v4, -0x41

    .line 33
    const-wide/16 v5, 0x1

    .line 35
    if-ge p4, v2, :cond_3

    .line 37
    const/16 p1, -0x3e

    .line 39
    if-lt p4, p1, :cond_2

    .line 41
    add-long/2addr v5, v0

    .line 42
    invoke-static {v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->y(J)B

    .line 45
    move-result p1

    .line 46
    if-le p1, v4, :cond_1

    .line 48
    goto :goto_0

    .line 49
    :cond_1
    move-wide v0, v5

    .line 50
    goto/16 :goto_2

    .line 52
    :cond_2
    :goto_0
    return v3

    .line 53
    :cond_3
    const/16 v7, -0x10

    .line 55
    if-ge p4, v7, :cond_9

    .line 57
    shr-int/lit8 p1, p1, 0x8

    .line 59
    not-int p1, p1

    .line 60
    int-to-byte p1, p1

    .line 61
    if-nez p1, :cond_5

    .line 63
    add-long v7, v0, v5

    .line 65
    invoke-static {v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->y(J)B

    .line 68
    move-result p1

    .line 69
    cmp-long v0, v7, p2

    .line 71
    if-ltz v0, :cond_4

    .line 73
    invoke-static {p4, p1}, Landroidx/datastore/preferences/protobuf/r4;->a(II)I

    .line 76
    move-result p1

    .line 77
    return p1

    .line 78
    :cond_4
    move-wide v0, v7

    .line 79
    :cond_5
    if-gt p1, v4, :cond_8

    .line 81
    const/16 v7, -0x60

    .line 83
    if-ne p4, v2, :cond_6

    .line 85
    if-lt p1, v7, :cond_8

    .line 87
    :cond_6
    const/16 v2, -0x13

    .line 89
    if-ne p4, v2, :cond_7

    .line 91
    if-ge p1, v7, :cond_8

    .line 93
    :cond_7
    add-long/2addr v5, v0

    .line 94
    invoke-static {v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->y(J)B

    .line 97
    move-result p1

    .line 98
    if-le p1, v4, :cond_1

    .line 100
    :cond_8
    return v3

    .line 101
    :cond_9
    shr-int/lit8 v2, p1, 0x8

    .line 103
    not-int v2, v2

    .line 104
    int-to-byte v2, v2

    .line 105
    if-nez v2, :cond_b

    .line 107
    add-long v7, v0, v5

    .line 109
    invoke-static {v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->y(J)B

    .line 112
    move-result v2

    .line 113
    cmp-long p1, v7, p2

    .line 115
    if-ltz p1, :cond_a

    .line 117
    invoke-static {p4, v2}, Landroidx/datastore/preferences/protobuf/r4;->a(II)I

    .line 120
    move-result p1

    .line 121
    return p1

    .line 122
    :cond_a
    const/4 p1, 0x0

    .line 123
    move-wide v0, v7

    .line 124
    goto :goto_1

    .line 125
    :cond_b
    shr-int/lit8 p1, p1, 0x10

    .line 127
    int-to-byte p1, p1

    .line 128
    :goto_1
    if-nez p1, :cond_d

    .line 130
    add-long v7, v0, v5

    .line 132
    invoke-static {v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->y(J)B

    .line 135
    move-result p1

    .line 136
    cmp-long v0, v7, p2

    .line 138
    if-ltz v0, :cond_c

    .line 140
    invoke-static {p4, v2, p1}, Landroidx/datastore/preferences/protobuf/r4;->b(III)I

    .line 143
    move-result p1

    .line 144
    return p1

    .line 145
    :cond_c
    move-wide v0, v7

    .line 146
    :cond_d
    if-gt v2, v4, :cond_e

    .line 148
    shl-int/lit8 p4, p4, 0x1c

    .line 150
    add-int/lit8 v2, v2, 0x70

    .line 152
    add-int/2addr v2, p4

    .line 153
    shr-int/lit8 p4, v2, 0x1e

    .line 155
    if-nez p4, :cond_e

    .line 157
    if-gt p1, v4, :cond_e

    .line 159
    add-long/2addr v5, v0

    .line 160
    invoke-static {v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->y(J)B

    .line 163
    move-result p1

    .line 164
    if-le p1, v4, :cond_1

    .line 166
    :cond_e
    return v3

    .line 167
    :cond_f
    :goto_2
    sub-long/2addr p2, v0

    .line 168
    long-to-int p1, p2

    .line 169
    invoke-static {v0, v1, p1}, Landroidx/datastore/preferences/protobuf/r4$e;->q(JI)I

    .line 172
    move-result p1

    .line 173
    return p1

    .line 174
    :cond_10
    new-instance p1, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 176
    invoke-virtual {p2}, Ljava/nio/Buffer;->limit()I

    .line 179
    move-result p2

    .line 180
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 183
    move-result-object p2

    .line 184
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 187
    move-result-object p3

    .line 188
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 191
    move-result-object p4

    .line 192
    filled-new-array {p2, p3, p4}, [Ljava/lang/Object;

    .line 195
    move-result-object p2

    .line 196
    const-string p3, "buffer limit=%d, index=%d, limit=%d"

    .line 198
    invoke-static {p3, p2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 201
    move-result-object p2

    .line 202
    invoke-direct {p1, p2}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 205
    throw p1
.end method
