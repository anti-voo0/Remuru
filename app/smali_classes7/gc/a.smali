.class public final Lgc/a;
.super Ljava/lang/Object;
.source "hostnames.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0012\n\u0002\u0008\u0007\u001a\u0013\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u00020\u0000\u00a2\u0006\u0004\u0008\u0001\u0010\u0002\u001a\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a)\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u001a7\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u001a\u0017\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "",
        "e",
        "(Ljava/lang/String;)Ljava/lang/String;",
        "",
        "a",
        "(Ljava/lang/String;)Z",
        "input",
        "",
        "pos",
        "limit",
        "Ljava/net/InetAddress;",
        "c",
        "(Ljava/lang/String;II)Ljava/net/InetAddress;",
        "",
        "address",
        "addressOffset",
        "b",
        "(Ljava/lang/String;II[BI)Z",
        "d",
        "([B)Ljava/lang/String;",
        "okhttp"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private static final a(Ljava/lang/String;)Z
    .locals 10

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    move v2, v1

    .line 7
    :goto_0
    if-ge v2, v0, :cond_3

    .line 9
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    .line 12
    move-result v4

    .line 13
    const/16 v3, 0x1f

    .line 15
    invoke-static {v4, v3}, Lkotlin/jvm/internal/Intrinsics;->t(II)I

    .line 18
    move-result v3

    .line 19
    const/4 v9, 0x1

    .line 20
    if-lez v3, :cond_2

    .line 22
    const/16 v3, 0x7f

    .line 24
    invoke-static {v4, v3}, Lkotlin/jvm/internal/Intrinsics;->t(II)I

    .line 27
    move-result v3

    .line 28
    if-ltz v3, :cond_0

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    const/4 v7, 0x6

    .line 32
    const/4 v8, 0x0

    .line 33
    const-string v3, " #%/:?@[\\]"

    .line 35
    const/4 v5, 0x0

    .line 36
    const/4 v6, 0x0

    .line 37
    invoke-static/range {v3 .. v8}, Lkotlin/text/StringsKt;->I3(Ljava/lang/CharSequence;CIZILjava/lang/Object;)I

    .line 40
    move-result v3

    .line 41
    const/4 v4, -0x1

    .line 42
    if-eq v3, v4, :cond_1

    .line 44
    return v9

    .line 45
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 47
    goto :goto_0

    .line 48
    :cond_2
    :goto_1
    return v9

    .line 49
    :cond_3
    return v1
.end method

.method private static final b(Ljava/lang/String;II[BI)Z
    .locals 7

    .prologue
    .line 1
    move v0, p4

    .line 2
    :goto_0
    const/4 v1, 0x0

    .line 3
    if-ge p1, p2, :cond_8

    .line 5
    array-length v2, p3

    .line 6
    if-ne v0, v2, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    if-eq v0, p4, :cond_2

    .line 11
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 14
    move-result v2

    .line 15
    const/16 v3, 0x2e

    .line 17
    if-eq v2, v3, :cond_1

    .line 19
    return v1

    .line 20
    :cond_1
    add-int/lit8 p1, p1, 0x1

    .line 22
    :cond_2
    move v2, p1

    .line 23
    move v3, v1

    .line 24
    :goto_1
    if-ge v2, p2, :cond_6

    .line 26
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    .line 29
    move-result v4

    .line 30
    const/16 v5, 0x30

    .line 32
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->t(II)I

    .line 35
    move-result v6

    .line 36
    if-ltz v6, :cond_6

    .line 38
    const/16 v6, 0x39

    .line 40
    invoke-static {v4, v6}, Lkotlin/jvm/internal/Intrinsics;->t(II)I

    .line 43
    move-result v6

    .line 44
    if-lez v6, :cond_3

    .line 46
    goto :goto_2

    .line 47
    :cond_3
    if-nez v3, :cond_4

    .line 49
    if-eq p1, v2, :cond_4

    .line 51
    return v1

    .line 52
    :cond_4
    mul-int/lit8 v3, v3, 0xa

    .line 54
    add-int/2addr v3, v4

    .line 55
    sub-int/2addr v3, v5

    .line 56
    const/16 v4, 0xff

    .line 58
    if-le v3, v4, :cond_5

    .line 60
    return v1

    .line 61
    :cond_5
    add-int/lit8 v2, v2, 0x1

    .line 63
    goto :goto_1

    .line 64
    :cond_6
    :goto_2
    sub-int p1, v2, p1

    .line 66
    if-nez p1, :cond_7

    .line 68
    return v1

    .line 69
    :cond_7
    add-int/lit8 p1, v0, 0x1

    .line 71
    int-to-byte v1, v3

    .line 72
    aput-byte v1, p3, v0

    .line 74
    move v0, p1

    .line 75
    move p1, v2

    .line 76
    goto :goto_0

    .line 77
    :cond_8
    add-int/lit8 p4, p4, 0x4

    .line 79
    if-ne v0, p4, :cond_9

    .line 81
    const/4 p0, 0x1

    .line 82
    return p0

    .line 83
    :cond_9
    return v1
.end method

.method private static final c(Ljava/lang/String;II)Ljava/net/InetAddress;
    .locals 16

    .prologue
    .line 1
    move/from16 v6, p2

    .line 3
    const/16 v7, 0x10

    .line 5
    new-array v8, v7, [B

    .line 7
    const/4 v9, 0x0

    .line 8
    const/4 v10, -0x1

    .line 9
    move/from16 v2, p1

    .line 11
    move v11, v9

    .line 12
    move v12, v10

    .line 13
    move v13, v12

    .line 14
    :goto_0
    const/4 v14, 0x0

    .line 15
    if-ge v2, v6, :cond_b

    .line 17
    if-ne v11, v7, :cond_0

    .line 19
    return-object v14

    .line 20
    :cond_0
    add-int/lit8 v15, v2, 0x2

    .line 22
    if-gt v15, v6, :cond_3

    .line 24
    const/4 v4, 0x4

    .line 25
    const/4 v5, 0x0

    .line 26
    const-string v1, "::"

    .line 28
    const/4 v3, 0x0

    .line 29
    move-object/from16 v0, p0

    .line 31
    invoke-static/range {v0 .. v5}, Lkotlin/text/StringsKt;->I2(Ljava/lang/String;Ljava/lang/String;IZILjava/lang/Object;)Z

    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_3

    .line 37
    if-eq v12, v10, :cond_1

    .line 39
    return-object v14

    .line 40
    :cond_1
    add-int/lit8 v11, v11, 0x2

    .line 42
    if-ne v15, v6, :cond_2

    .line 44
    move v12, v11

    .line 45
    goto/16 :goto_4

    .line 47
    :cond_2
    move-object/from16 v0, p0

    .line 49
    move v12, v11

    .line 50
    move v13, v15

    .line 51
    goto :goto_1

    .line 52
    :cond_3
    if-eqz v11, :cond_4

    .line 54
    const/4 v4, 0x4

    .line 55
    const/4 v5, 0x0

    .line 56
    const-string v1, ":"

    .line 58
    const/4 v3, 0x0

    .line 59
    move-object/from16 v0, p0

    .line 61
    invoke-static/range {v0 .. v5}, Lkotlin/text/StringsKt;->I2(Ljava/lang/String;Ljava/lang/String;IZILjava/lang/Object;)Z

    .line 64
    move-result v1

    .line 65
    if-eqz v1, :cond_5

    .line 67
    add-int/lit8 v2, v2, 0x1

    .line 69
    :cond_4
    move-object/from16 v0, p0

    .line 71
    move v13, v2

    .line 72
    goto :goto_1

    .line 73
    :cond_5
    const/4 v4, 0x4

    .line 74
    const/4 v5, 0x0

    .line 75
    const-string v1, "."

    .line 77
    const/4 v3, 0x0

    .line 78
    move-object/from16 v0, p0

    .line 80
    invoke-static/range {v0 .. v5}, Lkotlin/text/StringsKt;->I2(Ljava/lang/String;Ljava/lang/String;IZILjava/lang/Object;)Z

    .line 83
    move-result v1

    .line 84
    if-eqz v1, :cond_7

    .line 86
    add-int/lit8 v1, v11, -0x2

    .line 88
    invoke-static {v0, v13, v6, v8, v1}, Lgc/a;->b(Ljava/lang/String;II[BI)Z

    .line 91
    move-result v0

    .line 92
    if-nez v0, :cond_6

    .line 94
    return-object v14

    .line 95
    :cond_6
    add-int/lit8 v11, v11, 0x2

    .line 97
    goto :goto_4

    .line 98
    :cond_7
    return-object v14

    .line 99
    :goto_1
    move v1, v9

    .line 100
    move v2, v13

    .line 101
    :goto_2
    if-ge v2, v6, :cond_8

    .line 103
    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    .line 106
    move-result v3

    .line 107
    invoke-static {v3}, Lgc/f;->R(C)I

    .line 110
    move-result v3

    .line 111
    if-eq v3, v10, :cond_8

    .line 113
    shl-int/lit8 v1, v1, 0x4

    .line 115
    add-int/2addr v1, v3

    .line 116
    add-int/lit8 v2, v2, 0x1

    .line 118
    goto :goto_2

    .line 119
    :cond_8
    sub-int v3, v2, v13

    .line 121
    if-eqz v3, :cond_a

    .line 123
    const/4 v4, 0x4

    .line 124
    if-le v3, v4, :cond_9

    .line 126
    goto :goto_3

    .line 127
    :cond_9
    add-int/lit8 v3, v11, 0x1

    .line 129
    ushr-int/lit8 v4, v1, 0x8

    .line 131
    and-int/lit16 v4, v4, 0xff

    .line 133
    int-to-byte v4, v4

    .line 134
    aput-byte v4, v8, v11

    .line 136
    add-int/lit8 v11, v11, 0x2

    .line 138
    and-int/lit16 v1, v1, 0xff

    .line 140
    int-to-byte v1, v1

    .line 141
    aput-byte v1, v8, v3

    .line 143
    goto/16 :goto_0

    .line 145
    :cond_a
    :goto_3
    return-object v14

    .line 146
    :cond_b
    :goto_4
    if-eq v11, v7, :cond_d

    .line 148
    if-ne v12, v10, :cond_c

    .line 150
    return-object v14

    .line 151
    :cond_c
    sub-int v0, v11, v12

    .line 153
    rsub-int/lit8 v1, v0, 0x10

    .line 155
    invoke-static {v8, v12, v8, v1, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 158
    sub-int/2addr v7, v11

    .line 159
    add-int/2addr v7, v12

    .line 160
    invoke-static {v8, v12, v7, v9}, Ljava/util/Arrays;->fill([BIIB)V

    .line 163
    :cond_d
    invoke-static {v8}, Ljava/net/InetAddress;->getByAddress([B)Ljava/net/InetAddress;

    .line 166
    move-result-object v0

    .line 167
    return-object v0
.end method

.method private static final d([B)Ljava/lang/String;
    .locals 8

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    move v2, v1

    .line 4
    move v3, v2

    .line 5
    :goto_0
    array-length v4, p0

    .line 6
    const/16 v5, 0x10

    .line 8
    if-ge v2, v4, :cond_2

    .line 10
    move v4, v2

    .line 11
    :goto_1
    if-ge v4, v5, :cond_0

    .line 13
    aget-byte v6, p0, v4

    .line 15
    if-nez v6, :cond_0

    .line 17
    add-int/lit8 v6, v4, 0x1

    .line 19
    aget-byte v6, p0, v6

    .line 21
    if-nez v6, :cond_0

    .line 23
    add-int/lit8 v4, v4, 0x2

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    sub-int v5, v4, v2

    .line 28
    if-le v5, v3, :cond_1

    .line 30
    const/4 v6, 0x4

    .line 31
    if-lt v5, v6, :cond_1

    .line 33
    move v0, v2

    .line 34
    move v3, v5

    .line 35
    :cond_1
    add-int/lit8 v2, v4, 0x2

    .line 37
    goto :goto_0

    .line 38
    :cond_2
    new-instance v2, Lokio/l;

    .line 40
    invoke-direct {v2}, Lokio/l;-><init>()V

    .line 43
    :cond_3
    :goto_2
    array-length v4, p0

    .line 44
    if-ge v1, v4, :cond_6

    .line 46
    const/16 v4, 0x3a

    .line 48
    if-ne v1, v0, :cond_4

    .line 50
    invoke-virtual {v2, v4}, Lokio/l;->p0(I)Lokio/l;

    .line 53
    add-int/2addr v1, v3

    .line 54
    if-ne v1, v5, :cond_3

    .line 56
    invoke-virtual {v2, v4}, Lokio/l;->p0(I)Lokio/l;

    .line 59
    goto :goto_2

    .line 60
    :cond_4
    if-lez v1, :cond_5

    .line 62
    invoke-virtual {v2, v4}, Lokio/l;->p0(I)Lokio/l;

    .line 65
    :cond_5
    aget-byte v4, p0, v1

    .line 67
    const/16 v6, 0xff

    .line 69
    invoke-static {v4, v6}, Lgc/f;->d(BI)I

    .line 72
    move-result v4

    .line 73
    shl-int/lit8 v4, v4, 0x8

    .line 75
    add-int/lit8 v7, v1, 0x1

    .line 77
    aget-byte v7, p0, v7

    .line 79
    and-int/2addr v6, v7

    .line 80
    or-int/2addr v4, v6

    .line 81
    int-to-long v6, v4

    .line 82
    invoke-virtual {v2, v6, v7}, Lokio/l;->t0(J)Lokio/l;

    .line 85
    add-int/lit8 v1, v1, 0x2

    .line 87
    goto :goto_2

    .line 88
    :cond_6
    invoke-virtual {v2}, Lokio/l;->r2()Ljava/lang/String;

    .line 91
    move-result-object p0

    .line 92
    return-object p0
.end method

.method public static final e(Ljava/lang/String;)Ljava/lang/String;
    .locals 4
    .param p0    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, ":"

    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x2

    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-static {p0, v0, v1, v2, v3}, Lkotlin/text/StringsKt;->n3(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_4

    .line 17
    const-string v0, "["

    .line 19
    invoke-static {p0, v0, v1, v2, v3}, Lkotlin/text/StringsKt;->J2(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 25
    const-string v0, "]"

    .line 27
    invoke-static {p0, v0, v1, v2, v3}, Lkotlin/text/StringsKt;->b2(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 33
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 36
    move-result v0

    .line 37
    const/4 v1, 0x1

    .line 38
    sub-int/2addr v0, v1

    .line 39
    invoke-static {p0, v1, v0}, Lgc/a;->c(Ljava/lang/String;II)Ljava/net/InetAddress;

    .line 42
    move-result-object v0

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 47
    move-result v0

    .line 48
    invoke-static {p0, v1, v0}, Lgc/a;->c(Ljava/lang/String;II)Ljava/net/InetAddress;

    .line 51
    move-result-object v0

    .line 52
    :goto_0
    if-nez v0, :cond_1

    .line 54
    return-object v3

    .line 55
    :cond_1
    invoke-virtual {v0}, Ljava/net/InetAddress;->getAddress()[B

    .line 58
    move-result-object v1

    .line 59
    array-length v2, v1

    .line 60
    const/16 v3, 0x10

    .line 62
    if-ne v2, v3, :cond_2

    .line 64
    invoke-static {v1}, Lgc/a;->d([B)Ljava/lang/String;

    .line 67
    move-result-object p0

    .line 68
    return-object p0

    .line 69
    :cond_2
    array-length v1, v1

    .line 70
    const/4 v2, 0x4

    .line 71
    if-ne v1, v2, :cond_3

    .line 73
    invoke-virtual {v0}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    .line 76
    move-result-object p0

    .line 77
    return-object p0

    .line 78
    :cond_3
    new-instance v0, Ljava/lang/AssertionError;

    .line 80
    const-string v1, "Invalid IPv6 address: \'"

    .line 82
    const/16 v2, 0x27

    .line 84
    invoke-static {v1, p0, v2}, La0/c;->a(Ljava/lang/String;Ljava/lang/String;C)Ljava/lang/String;

    .line 87
    move-result-object p0

    .line 88
    invoke-direct {v0, p0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 91
    throw v0

    .line 92
    :cond_4
    :try_start_0
    invoke-static {p0}, Ljava/net/IDN;->toASCII(Ljava/lang/String;)Ljava/lang/String;

    .line 95
    move-result-object p0

    .line 96
    const-string v0, "toASCII(host)"

    .line 98
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 103
    const-string v1, "US"

    .line 105
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 108
    invoke-virtual {p0, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 111
    move-result-object p0

    .line 112
    const-string v0, "this as java.lang.String).toLowerCase(locale)"

    .line 114
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 117
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 120
    move-result v0

    .line 121
    if-nez v0, :cond_5

    .line 123
    return-object v3

    .line 124
    :cond_5
    invoke-static {p0}, Lgc/a;->a(Ljava/lang/String;)Z

    .line 127
    move-result v0
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 128
    if-eqz v0, :cond_6

    .line 130
    return-object v3

    .line 131
    :cond_6
    return-object p0

    .line 132
    :catch_0
    return-object v3
.end method
