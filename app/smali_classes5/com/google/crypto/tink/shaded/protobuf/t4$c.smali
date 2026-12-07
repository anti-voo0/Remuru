.class final Lcom/google/crypto/tink/shaded/protobuf/t4$c;
.super Lcom/google/crypto/tink/shaded/protobuf/t4$b;
.source "Utf8.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/crypto/tink/shaded/protobuf/t4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "c"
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

.method private static p([BII)I
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "bytes",
            "index",
            "limit"
        }
    .end annotation

    .prologue
    .line 1
    :goto_0
    if-ge p1, p2, :cond_0

    .line 3
    aget-byte v0, p0, p1

    .line 5
    if-ltz v0, :cond_0

    .line 7
    add-int/lit8 p1, p1, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    if-lt p1, p2, :cond_1

    .line 12
    const/4 p0, 0x0

    .line 13
    return p0

    .line 14
    :cond_1
    invoke-static {p0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/t4$c;->q([BII)I

    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method private static q([BII)I
    .locals 7
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "bytes",
            "index",
            "limit"
        }
    .end annotation

    .prologue
    .line 1
    :cond_0
    :goto_0
    if-lt p1, p2, :cond_1

    .line 3
    const/4 p0, 0x0

    .line 4
    return p0

    .line 5
    :cond_1
    add-int/lit8 v0, p1, 0x1

    .line 7
    aget-byte v1, p0, p1

    .line 9
    if-gez v1, :cond_c

    .line 11
    const/16 v2, -0x20

    .line 13
    const/4 v3, -0x1

    .line 14
    const/16 v4, -0x41

    .line 16
    if-ge v1, v2, :cond_4

    .line 18
    if-lt v0, p2, :cond_2

    .line 20
    return v1

    .line 21
    :cond_2
    const/16 v2, -0x3e

    .line 23
    if-lt v1, v2, :cond_3

    .line 25
    add-int/lit8 p1, p1, 0x2

    .line 27
    aget-byte v0, p0, v0

    .line 29
    if-le v0, v4, :cond_0

    .line 31
    :cond_3
    return v3

    .line 32
    :cond_4
    const/16 v5, -0x10

    .line 34
    if-ge v1, v5, :cond_9

    .line 36
    add-int/lit8 v5, p2, -0x1

    .line 38
    if-lt v0, v5, :cond_5

    .line 40
    invoke-static {p0, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/t4;->c([BII)I

    .line 43
    move-result p0

    .line 44
    return p0

    .line 45
    :cond_5
    add-int/lit8 v5, p1, 0x2

    .line 47
    aget-byte v0, p0, v0

    .line 49
    if-gt v0, v4, :cond_8

    .line 51
    const/16 v6, -0x60

    .line 53
    if-ne v1, v2, :cond_6

    .line 55
    if-lt v0, v6, :cond_8

    .line 57
    :cond_6
    const/16 v2, -0x13

    .line 59
    if-ne v1, v2, :cond_7

    .line 61
    if-ge v0, v6, :cond_8

    .line 63
    :cond_7
    add-int/lit8 p1, p1, 0x3

    .line 65
    aget-byte v0, p0, v5

    .line 67
    if-le v0, v4, :cond_0

    .line 69
    :cond_8
    return v3

    .line 70
    :cond_9
    add-int/lit8 v2, p2, -0x2

    .line 72
    if-lt v0, v2, :cond_a

    .line 74
    invoke-static {p0, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/t4;->c([BII)I

    .line 77
    move-result p0

    .line 78
    return p0

    .line 79
    :cond_a
    add-int/lit8 v2, p1, 0x2

    .line 81
    aget-byte v0, p0, v0

    .line 83
    if-gt v0, v4, :cond_b

    .line 85
    shl-int/lit8 v1, v1, 0x1c

    .line 87
    add-int/lit8 v0, v0, 0x70

    .line 89
    add-int/2addr v0, v1

    .line 90
    shr-int/lit8 v0, v0, 0x1e

    .line 92
    if-nez v0, :cond_b

    .line 94
    add-int/lit8 v0, p1, 0x3

    .line 96
    aget-byte v1, p0, v2

    .line 98
    if-gt v1, v4, :cond_b

    .line 100
    add-int/lit8 p1, p1, 0x4

    .line 102
    aget-byte v0, p0, v0

    .line 104
    if-le v0, v4, :cond_0

    .line 106
    :cond_b
    return v3

    .line 107
    :cond_c
    move p1, v0

    .line 108
    goto :goto_0
.end method


# virtual methods
.method b([BII)Ljava/lang/String;
    .locals 7
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "bytes",
            "index",
            "size"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;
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
    aget-byte v2, p1, p2

    .line 19
    if-ltz v2, :cond_0

    .line 21
    add-int/lit8 p2, p2, 0x1

    .line 23
    add-int/lit8 v3, v1, 0x1

    .line 25
    int-to-char v2, v2

    .line 26
    aput-char v2, v5, v1

    .line 28
    move v1, v3

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move v6, v1

    .line 31
    :goto_1
    if-ge p2, v0, :cond_8

    .line 33
    add-int/lit8 v1, p2, 0x1

    .line 35
    move v2, v1

    .line 36
    aget-byte v1, p1, p2

    .line 38
    if-ltz v1, :cond_2

    .line 40
    add-int/lit8 p2, v6, 0x1

    .line 42
    int-to-char v1, v1

    .line 43
    aput-char v1, v5, v6

    .line 45
    move v1, v2

    .line 46
    :goto_2
    if-ge v1, v0, :cond_1

    .line 48
    aget-byte v2, p1, v1

    .line 50
    if-ltz v2, :cond_1

    .line 52
    add-int/lit8 v1, v1, 0x1

    .line 54
    add-int/lit8 v3, p2, 0x1

    .line 56
    int-to-char v2, v2

    .line 57
    aput-char v2, v5, p2

    .line 59
    move p2, v3

    .line 60
    goto :goto_2

    .line 61
    :cond_1
    move v6, p2

    .line 62
    move p2, v1

    .line 63
    goto :goto_1

    .line 64
    :cond_2
    invoke-static {v1}, Lcom/google/crypto/tink/shaded/protobuf/t4$a;->d(B)Z

    .line 67
    move-result v3

    .line 68
    if-eqz v3, :cond_4

    .line 70
    if-ge v2, v0, :cond_3

    .line 72
    add-int/lit8 p2, p2, 0x2

    .line 74
    aget-byte v2, p1, v2

    .line 76
    add-int/lit8 v3, v6, 0x1

    .line 78
    invoke-static {v1, v2, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/t4$a;->e(BB[CI)V

    .line 81
    move v6, v3

    .line 82
    goto :goto_1

    .line 83
    :cond_3
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->e()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 86
    move-result-object p1

    .line 87
    throw p1

    .line 88
    :cond_4
    invoke-static {v1}, Lcom/google/crypto/tink/shaded/protobuf/t4$a;->f(B)Z

    .line 91
    move-result v3

    .line 92
    if-eqz v3, :cond_6

    .line 94
    add-int/lit8 v3, v0, -0x1

    .line 96
    if-ge v2, v3, :cond_5

    .line 98
    add-int/lit8 v3, p2, 0x2

    .line 100
    aget-byte v2, p1, v2

    .line 102
    add-int/lit8 p2, p2, 0x3

    .line 104
    aget-byte v3, p1, v3

    .line 106
    add-int/lit8 v4, v6, 0x1

    .line 108
    invoke-static {v1, v2, v3, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/t4$a;->g(BBB[CI)V

    .line 111
    move v6, v4

    .line 112
    goto :goto_1

    .line 113
    :cond_5
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->e()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 116
    move-result-object p1

    .line 117
    throw p1

    .line 118
    :cond_6
    add-int/lit8 v3, v0, -0x2

    .line 120
    if-ge v2, v3, :cond_7

    .line 122
    add-int/lit8 v3, p2, 0x2

    .line 124
    aget-byte v2, p1, v2

    .line 126
    add-int/lit8 v4, p2, 0x3

    .line 128
    aget-byte v3, p1, v3

    .line 130
    add-int/lit8 p2, p2, 0x4

    .line 132
    aget-byte v4, p1, v4

    .line 134
    invoke-static/range {v1 .. v6}, Lcom/google/crypto/tink/shaded/protobuf/t4$a;->a(BBBB[CI)V

    .line 137
    add-int/lit8 v6, v6, 0x2

    .line 139
    goto :goto_1

    .line 140
    :cond_7
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->e()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 143
    move-result-object p1

    .line 144
    throw p1

    .line 145
    :cond_8
    new-instance p1, Ljava/lang/String;

    .line 147
    invoke-direct {p1, v5, p3, v6}, Ljava/lang/String;-><init>([CII)V

    .line 150
    return-object p1

    .line 151
    :cond_9
    new-instance v0, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 153
    array-length p1, p1

    .line 154
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 157
    move-result-object p1

    .line 158
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 161
    move-result-object p2

    .line 162
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 165
    move-result-object p3

    .line 166
    filled-new-array {p1, p2, p3}, [Ljava/lang/Object;

    .line 169
    move-result-object p1

    .line 170
    const-string p2, "buffer length=%d, index=%d, size=%d"

    .line 172
    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 175
    move-result-object p1

    .line 176
    invoke-direct {v0, p1}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 179
    throw v0
.end method

.method d(Ljava/nio/ByteBuffer;II)Ljava/lang/String;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "buffer",
            "index",
            "size"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/t4$b;->c(Ljava/nio/ByteBuffer;II)Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method e(Ljava/lang/String;[BII)I
    .locals 7
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "in",
            "out",
            "offset",
            "length"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 4
    move-result v0

    .line 5
    add-int/2addr p4, p3

    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    const/16 v2, 0x80

    .line 9
    if-ge v1, v0, :cond_0

    .line 11
    add-int v3, v1, p3

    .line 13
    if-ge v3, p4, :cond_0

    .line 15
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    .line 18
    move-result v4

    .line 19
    if-ge v4, v2, :cond_0

    .line 21
    int-to-byte v2, v4

    .line 22
    aput-byte v2, p2, v3

    .line 24
    add-int/lit8 v1, v1, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    if-ne v1, v0, :cond_1

    .line 29
    add-int/2addr p3, v0

    .line 30
    return p3

    .line 31
    :cond_1
    add-int/2addr p3, v1

    .line 32
    :goto_1
    if-ge v1, v0, :cond_b

    .line 34
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    .line 37
    move-result v3

    .line 38
    if-ge v3, v2, :cond_2

    .line 40
    if-ge p3, p4, :cond_2

    .line 42
    add-int/lit8 v4, p3, 0x1

    .line 44
    int-to-byte v3, v3

    .line 45
    aput-byte v3, p2, p3

    .line 47
    move p3, v4

    .line 48
    goto/16 :goto_2

    .line 50
    :cond_2
    const/16 v4, 0x800

    .line 52
    if-ge v3, v4, :cond_3

    .line 54
    add-int/lit8 v4, p4, -0x2

    .line 56
    if-gt p3, v4, :cond_3

    .line 58
    add-int/lit8 v4, p3, 0x1

    .line 60
    ushr-int/lit8 v5, v3, 0x6

    .line 62
    or-int/lit16 v5, v5, 0x3c0

    .line 64
    int-to-byte v5, v5

    .line 65
    aput-byte v5, p2, p3

    .line 67
    add-int/lit8 p3, p3, 0x2

    .line 69
    and-int/lit8 v3, v3, 0x3f

    .line 71
    or-int/2addr v3, v2

    .line 72
    int-to-byte v3, v3

    .line 73
    aput-byte v3, p2, v4

    .line 75
    goto :goto_2

    .line 76
    :cond_3
    const v4, 0xdfff

    .line 79
    const v5, 0xd800

    .line 82
    if-lt v3, v5, :cond_4

    .line 84
    if-ge v4, v3, :cond_5

    .line 86
    :cond_4
    add-int/lit8 v6, p4, -0x3

    .line 88
    if-gt p3, v6, :cond_5

    .line 90
    add-int/lit8 v4, p3, 0x1

    .line 92
    ushr-int/lit8 v5, v3, 0xc

    .line 94
    or-int/lit16 v5, v5, 0x1e0

    .line 96
    int-to-byte v5, v5

    .line 97
    aput-byte v5, p2, p3

    .line 99
    add-int/lit8 v5, p3, 0x2

    .line 101
    ushr-int/lit8 v6, v3, 0x6

    .line 103
    and-int/lit8 v6, v6, 0x3f

    .line 105
    or-int/2addr v6, v2

    .line 106
    int-to-byte v6, v6

    .line 107
    aput-byte v6, p2, v4

    .line 109
    add-int/lit8 p3, p3, 0x3

    .line 111
    and-int/lit8 v3, v3, 0x3f

    .line 113
    or-int/2addr v3, v2

    .line 114
    int-to-byte v3, v3

    .line 115
    aput-byte v3, p2, v5

    .line 117
    goto :goto_2

    .line 118
    :cond_5
    add-int/lit8 v6, p4, -0x4

    .line 120
    if-gt p3, v6, :cond_8

    .line 122
    add-int/lit8 v4, v1, 0x1

    .line 124
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 127
    move-result v5

    .line 128
    if-eq v4, v5, :cond_7

    .line 130
    invoke-virtual {p1, v4}, Ljava/lang/String;->charAt(I)C

    .line 133
    move-result v1

    .line 134
    invoke-static {v3, v1}, Ljava/lang/Character;->isSurrogatePair(CC)Z

    .line 137
    move-result v5

    .line 138
    if-eqz v5, :cond_6

    .line 140
    invoke-static {v3, v1}, Ljava/lang/Character;->toCodePoint(CC)I

    .line 143
    move-result v1

    .line 144
    add-int/lit8 v3, p3, 0x1

    .line 146
    ushr-int/lit8 v5, v1, 0x12

    .line 148
    or-int/lit16 v5, v5, 0xf0

    .line 150
    int-to-byte v5, v5

    .line 151
    aput-byte v5, p2, p3

    .line 153
    add-int/lit8 v5, p3, 0x2

    .line 155
    ushr-int/lit8 v6, v1, 0xc

    .line 157
    and-int/lit8 v6, v6, 0x3f

    .line 159
    or-int/2addr v6, v2

    .line 160
    int-to-byte v6, v6

    .line 161
    aput-byte v6, p2, v3

    .line 163
    add-int/lit8 v3, p3, 0x3

    .line 165
    ushr-int/lit8 v6, v1, 0x6

    .line 167
    and-int/lit8 v6, v6, 0x3f

    .line 169
    or-int/2addr v6, v2

    .line 170
    int-to-byte v6, v6

    .line 171
    aput-byte v6, p2, v5

    .line 173
    add-int/lit8 p3, p3, 0x4

    .line 175
    and-int/lit8 v1, v1, 0x3f

    .line 177
    or-int/2addr v1, v2

    .line 178
    int-to-byte v1, v1

    .line 179
    aput-byte v1, p2, v3

    .line 181
    move v1, v4

    .line 182
    :goto_2
    add-int/lit8 v1, v1, 0x1

    .line 184
    goto/16 :goto_1

    .line 186
    :cond_6
    move v1, v4

    .line 187
    :cond_7
    new-instance p1, Lcom/google/crypto/tink/shaded/protobuf/t4$d;

    .line 189
    add-int/lit8 v1, v1, -0x1

    .line 191
    invoke-direct {p1, v1, v0}, Lcom/google/crypto/tink/shaded/protobuf/t4$d;-><init>(II)V

    .line 194
    throw p1

    .line 195
    :cond_8
    if-gt v5, v3, :cond_a

    .line 197
    if-gt v3, v4, :cond_a

    .line 199
    add-int/lit8 p2, v1, 0x1

    .line 201
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 204
    move-result p4

    .line 205
    if-eq p2, p4, :cond_9

    .line 207
    invoke-virtual {p1, p2}, Ljava/lang/String;->charAt(I)C

    .line 210
    move-result p1

    .line 211
    invoke-static {v3, p1}, Ljava/lang/Character;->isSurrogatePair(CC)Z

    .line 214
    move-result p1

    .line 215
    if-nez p1, :cond_a

    .line 217
    :cond_9
    new-instance p1, Lcom/google/crypto/tink/shaded/protobuf/t4$d;

    .line 219
    invoke-direct {p1, v1, v0}, Lcom/google/crypto/tink/shaded/protobuf/t4$d;-><init>(II)V

    .line 222
    throw p1

    .line 223
    :cond_a
    new-instance p1, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 225
    new-instance p2, Ljava/lang/StringBuilder;

    .line 227
    const-string p4, "Failed writing "

    .line 229
    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 232
    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 235
    const-string p4, " at index "

    .line 237
    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 240
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 243
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 246
    move-result-object p2

    .line 247
    invoke-direct {p1, p2}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 250
    throw p1

    .line 251
    :cond_b
    return p3
.end method

.method h(Ljava/lang/String;Ljava/nio/ByteBuffer;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "in",
            "out"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/t4$b;->g(Ljava/lang/String;Ljava/nio/ByteBuffer;)V

    .line 4
    return-void
.end method

.method l(I[BII)I
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "state",
            "bytes",
            "index",
            "limit"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_f

    .line 3
    if-lt p3, p4, :cond_0

    .line 5
    return p1

    .line 6
    :cond_0
    int-to-byte v0, p1

    .line 7
    const/16 v1, -0x20

    .line 9
    const/4 v2, -0x1

    .line 10
    const/16 v3, -0x41

    .line 12
    if-ge v0, v1, :cond_3

    .line 14
    const/16 p1, -0x3e

    .line 16
    if-lt v0, p1, :cond_2

    .line 18
    add-int/lit8 p1, p3, 0x1

    .line 20
    aget-byte p3, p2, p3

    .line 22
    if-le p3, v3, :cond_1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    move p3, p1

    .line 26
    goto/16 :goto_2

    .line 28
    :cond_2
    :goto_0
    return v2

    .line 29
    :cond_3
    const/16 v4, -0x10

    .line 31
    if-ge v0, v4, :cond_9

    .line 33
    shr-int/lit8 p1, p1, 0x8

    .line 35
    not-int p1, p1

    .line 36
    int-to-byte p1, p1

    .line 37
    if-nez p1, :cond_5

    .line 39
    add-int/lit8 p1, p3, 0x1

    .line 41
    aget-byte p3, p2, p3

    .line 43
    if-lt p1, p4, :cond_4

    .line 45
    invoke-static {v0, p3}, Lcom/google/crypto/tink/shaded/protobuf/t4;->a(II)I

    .line 48
    move-result p1

    .line 49
    return p1

    .line 50
    :cond_4
    move v5, p3

    .line 51
    move p3, p1

    .line 52
    move p1, v5

    .line 53
    :cond_5
    if-gt p1, v3, :cond_8

    .line 55
    const/16 v4, -0x60

    .line 57
    if-ne v0, v1, :cond_6

    .line 59
    if-lt p1, v4, :cond_8

    .line 61
    :cond_6
    const/16 v1, -0x13

    .line 63
    if-ne v0, v1, :cond_7

    .line 65
    if-ge p1, v4, :cond_8

    .line 67
    :cond_7
    add-int/lit8 p1, p3, 0x1

    .line 69
    aget-byte p3, p2, p3

    .line 71
    if-le p3, v3, :cond_1

    .line 73
    :cond_8
    return v2

    .line 74
    :cond_9
    shr-int/lit8 v1, p1, 0x8

    .line 76
    not-int v1, v1

    .line 77
    int-to-byte v1, v1

    .line 78
    if-nez v1, :cond_b

    .line 80
    add-int/lit8 p1, p3, 0x1

    .line 82
    aget-byte v1, p2, p3

    .line 84
    if-lt p1, p4, :cond_a

    .line 86
    invoke-static {v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/t4;->a(II)I

    .line 89
    move-result p1

    .line 90
    return p1

    .line 91
    :cond_a
    const/4 p3, 0x0

    .line 92
    goto :goto_1

    .line 93
    :cond_b
    shr-int/lit8 p1, p1, 0x10

    .line 95
    int-to-byte p1, p1

    .line 96
    move v5, p3

    .line 97
    move p3, p1

    .line 98
    move p1, v5

    .line 99
    :goto_1
    if-nez p3, :cond_d

    .line 101
    add-int/lit8 p3, p1, 0x1

    .line 103
    aget-byte p1, p2, p1

    .line 105
    if-lt p3, p4, :cond_c

    .line 107
    invoke-static {v0, v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/t4;->b(III)I

    .line 110
    move-result p1

    .line 111
    return p1

    .line 112
    :cond_c
    move v5, p3

    .line 113
    move p3, p1

    .line 114
    move p1, v5

    .line 115
    :cond_d
    if-gt v1, v3, :cond_e

    .line 117
    shl-int/lit8 v0, v0, 0x1c

    .line 119
    add-int/lit8 v1, v1, 0x70

    .line 121
    add-int/2addr v1, v0

    .line 122
    shr-int/lit8 v0, v1, 0x1e

    .line 124
    if-nez v0, :cond_e

    .line 126
    if-gt p3, v3, :cond_e

    .line 128
    add-int/lit8 p3, p1, 0x1

    .line 130
    aget-byte p1, p2, p1

    .line 132
    if-le p1, v3, :cond_f

    .line 134
    :cond_e
    return v2

    .line 135
    :cond_f
    :goto_2
    invoke-static {p2, p3, p4}, Lcom/google/crypto/tink/shaded/protobuf/t4$c;->p([BII)I

    .line 138
    move-result p1

    .line 139
    return p1
.end method

.method o(ILjava/nio/ByteBuffer;II)I
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "state",
            "buffer",
            "index",
            "limit"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/google/crypto/tink/shaded/protobuf/t4$b;->n(ILjava/nio/ByteBuffer;II)I

    .line 4
    move-result p1

    .line 5
    return p1
.end method
