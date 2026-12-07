.class final Lcom/google/crypto/tink/shaded/protobuf/m$b;
.super Lcom/google/crypto/tink/shaded/protobuf/m;
.source "BinaryReader.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/crypto/tink/shaded/protobuf/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "b"
.end annotation


# instance fields
.field private final e:Z

.field private final f:[B

.field private g:I

.field private final h:I

.field private i:I

.field private j:I

.field private k:I


# direct methods
.method public constructor <init>(Ljava/nio/ByteBuffer;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "bytebuf",
            "bufferIsImmutable"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->e:Z

    .line 6
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->array()[B

    .line 9
    move-result-object p2

    .line 10
    iput-object p2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->f:[B

    .line 12
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->arrayOffset()I

    .line 15
    move-result p2

    .line 16
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 19
    move-result v0

    .line 20
    add-int/2addr v0, p2

    .line 21
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 23
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h:I

    .line 25
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->arrayOffset()I

    .line 28
    move-result p2

    .line 29
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    .line 32
    move-result p1

    .line 33
    add-int/2addr p1, p2

    .line 34
    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->i:I

    .line 36
    return-void
.end method

.method private W()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 3
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->i:I

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method private X()B
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 3
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->i:I

    .line 5
    if-eq v0, v1, :cond_0

    .line 7
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->f:[B

    .line 9
    add-int/lit8 v2, v0, 0x1

    .line 11
    iput v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 13
    aget-byte v0, v1, v0

    .line 15
    return v0

    .line 16
    :cond_0
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->n()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 19
    move-result-object v0

    .line 20
    throw v0
.end method

.method private Y(Lcom/google/crypto/tink/shaded/protobuf/w4$b;Ljava/lang/Class;Lcom/google/crypto/tink/shaded/protobuf/u0;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "fieldType",
            "messageType",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/crypto/tink/shaded/protobuf/w4$b;",
            "Ljava/lang/Class<",
            "*>;",
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/m$a;->a:[I

    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 9
    packed-switch p1, :pswitch_data_0

    .line 12
    new-instance p1, Ljava/lang/RuntimeException;

    .line 14
    const-string p2, "unsupported field type."

    .line 16
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 19
    throw p1

    .line 20
    :pswitch_0
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->i()J

    .line 23
    move-result-wide p1

    .line 24
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 27
    move-result-object p1

    .line 28
    return-object p1

    .line 29
    :pswitch_1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->c()I

    .line 32
    move-result p1

    .line 33
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 36
    move-result-object p1

    .line 37
    return-object p1

    .line 38
    :pswitch_2
    const/4 p1, 0x1

    .line 39
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->f0(Z)Ljava/lang/String;

    .line 42
    move-result-object p1

    .line 43
    return-object p1

    .line 44
    :pswitch_3
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->F()J

    .line 47
    move-result-wide p1

    .line 48
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 51
    move-result-object p1

    .line 52
    return-object p1

    .line 53
    :pswitch_4
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->e()I

    .line 56
    move-result p1

    .line 57
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 60
    move-result-object p1

    .line 61
    return-object p1

    .line 62
    :pswitch_5
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->b()J

    .line 65
    move-result-wide p1

    .line 66
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 69
    move-result-object p1

    .line 70
    return-object p1

    .line 71
    :pswitch_6
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->H()I

    .line 74
    move-result p1

    .line 75
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 78
    move-result-object p1

    .line 79
    return-object p1

    .line 80
    :pswitch_7
    invoke-virtual {p0, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->R(Ljava/lang/Class;Lcom/google/crypto/tink/shaded/protobuf/u0;)Ljava/lang/Object;

    .line 83
    move-result-object p1

    .line 84
    return-object p1

    .line 85
    :pswitch_8
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->t()J

    .line 88
    move-result-wide p1

    .line 89
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 92
    move-result-object p1

    .line 93
    return-object p1

    .line 94
    :pswitch_9
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->B()I

    .line 97
    move-result p1

    .line 98
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 101
    move-result-object p1

    .line 102
    return-object p1

    .line 103
    :pswitch_a
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->readFloat()F

    .line 106
    move-result p1

    .line 107
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 110
    move-result-object p1

    .line 111
    return-object p1

    .line 112
    :pswitch_b
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->u()J

    .line 115
    move-result-wide p1

    .line 116
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 119
    move-result-object p1

    .line 120
    return-object p1

    .line 121
    :pswitch_c
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->E()I

    .line 124
    move-result p1

    .line 125
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 128
    move-result-object p1

    .line 129
    return-object p1

    .line 130
    :pswitch_d
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->d()I

    .line 133
    move-result p1

    .line 134
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 137
    move-result-object p1

    .line 138
    return-object p1

    .line 139
    :pswitch_e
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->readDouble()D

    .line 142
    move-result-wide p1

    .line 143
    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 146
    move-result-object p1

    .line 147
    return-object p1

    .line 148
    :pswitch_f
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 151
    move-result-object p1

    .line 152
    return-object p1

    .line 153
    :pswitch_10
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->w()Z

    .line 156
    move-result p1

    .line 157
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 160
    move-result-object p1

    .line 161
    return-object p1

    .line 9
    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private Z(Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "schema",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/google/crypto/tink/shaded/protobuf/o3<",
            "TT;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/google/crypto/tink/shaded/protobuf/o3;->e()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->J(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    .line 8
    invoke-interface {p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/o3;->c(Ljava/lang/Object;)V

    .line 11
    return-object v0
.end method

.method private a0()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->k0(I)V

    .line 5
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->b0()I

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method private b0()I
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 3
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->f:[B

    .line 5
    add-int/lit8 v2, v0, 0x4

    .line 7
    iput v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 9
    aget-byte v2, v1, v0

    .line 11
    and-int/lit16 v2, v2, 0xff

    .line 13
    add-int/lit8 v3, v0, 0x1

    .line 15
    aget-byte v3, v1, v3

    .line 17
    and-int/lit16 v3, v3, 0xff

    .line 19
    shl-int/lit8 v3, v3, 0x8

    .line 21
    or-int/2addr v2, v3

    .line 22
    add-int/lit8 v3, v0, 0x2

    .line 24
    aget-byte v3, v1, v3

    .line 26
    and-int/lit16 v3, v3, 0xff

    .line 28
    shl-int/lit8 v3, v3, 0x10

    .line 30
    or-int/2addr v2, v3

    .line 31
    add-int/lit8 v0, v0, 0x3

    .line 33
    aget-byte v0, v1, v0

    .line 35
    and-int/lit16 v0, v0, 0xff

    .line 37
    shl-int/lit8 v0, v0, 0x18

    .line 39
    or-int/2addr v0, v2

    .line 40
    return v0
.end method

.method private c0()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->k0(I)V

    .line 6
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->d0()J

    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method

.method private d0()J
    .locals 9

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 3
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->f:[B

    .line 5
    add-int/lit8 v2, v0, 0x8

    .line 7
    iput v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 9
    aget-byte v2, v1, v0

    .line 11
    int-to-long v2, v2

    .line 12
    const-wide/16 v4, 0xff

    .line 14
    and-long/2addr v2, v4

    .line 15
    add-int/lit8 v6, v0, 0x1

    .line 17
    aget-byte v6, v1, v6

    .line 19
    int-to-long v6, v6

    .line 20
    and-long/2addr v6, v4

    .line 21
    const/16 v8, 0x8

    .line 23
    shl-long/2addr v6, v8

    .line 24
    or-long/2addr v2, v6

    .line 25
    add-int/lit8 v6, v0, 0x2

    .line 27
    aget-byte v6, v1, v6

    .line 29
    int-to-long v6, v6

    .line 30
    and-long/2addr v6, v4

    .line 31
    const/16 v8, 0x10

    .line 33
    shl-long/2addr v6, v8

    .line 34
    or-long/2addr v2, v6

    .line 35
    add-int/lit8 v6, v0, 0x3

    .line 37
    aget-byte v6, v1, v6

    .line 39
    int-to-long v6, v6

    .line 40
    and-long/2addr v6, v4

    .line 41
    const/16 v8, 0x18

    .line 43
    shl-long/2addr v6, v8

    .line 44
    or-long/2addr v2, v6

    .line 45
    add-int/lit8 v6, v0, 0x4

    .line 47
    aget-byte v6, v1, v6

    .line 49
    int-to-long v6, v6

    .line 50
    and-long/2addr v6, v4

    .line 51
    const/16 v8, 0x20

    .line 53
    shl-long/2addr v6, v8

    .line 54
    or-long/2addr v2, v6

    .line 55
    add-int/lit8 v6, v0, 0x5

    .line 57
    aget-byte v6, v1, v6

    .line 59
    int-to-long v6, v6

    .line 60
    and-long/2addr v6, v4

    .line 61
    const/16 v8, 0x28

    .line 63
    shl-long/2addr v6, v8

    .line 64
    or-long/2addr v2, v6

    .line 65
    add-int/lit8 v6, v0, 0x6

    .line 67
    aget-byte v6, v1, v6

    .line 69
    int-to-long v6, v6

    .line 70
    and-long/2addr v6, v4

    .line 71
    const/16 v8, 0x30

    .line 73
    shl-long/2addr v6, v8

    .line 74
    or-long/2addr v2, v6

    .line 75
    add-int/lit8 v0, v0, 0x7

    .line 77
    aget-byte v0, v1, v0

    .line 79
    int-to-long v0, v0

    .line 80
    and-long/2addr v0, v4

    .line 81
    const/16 v4, 0x38

    .line 83
    shl-long/2addr v0, v4

    .line 84
    or-long/2addr v0, v2

    .line 85
    return-wide v0
.end method

.method private e0(Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "schema",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/google/crypto/tink/shaded/protobuf/o3<",
            "TT;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/google/crypto/tink/shaded/protobuf/o3;->e()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->Q(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    .line 8
    invoke-interface {p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/o3;->c(Ljava/lang/Object;)V

    .line 11
    return-object v0
.end method

.method private h0()I
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 3
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->i:I

    .line 5
    if-eq v1, v0, :cond_8

    .line 7
    iget-object v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->f:[B

    .line 9
    add-int/lit8 v3, v0, 0x1

    .line 11
    aget-byte v4, v2, v0

    .line 13
    if-ltz v4, :cond_0

    .line 15
    iput v3, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 17
    return v4

    .line 18
    :cond_0
    sub-int/2addr v1, v3

    .line 19
    const/16 v5, 0x9

    .line 21
    if-ge v1, v5, :cond_1

    .line 23
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j0()J

    .line 26
    move-result-wide v0

    .line 27
    long-to-int v0, v0

    .line 28
    return v0

    .line 29
    :cond_1
    add-int/lit8 v1, v0, 0x2

    .line 31
    aget-byte v3, v2, v3

    .line 33
    shl-int/lit8 v3, v3, 0x7

    .line 35
    xor-int/2addr v3, v4

    .line 36
    if-gez v3, :cond_2

    .line 38
    xor-int/lit8 v0, v3, -0x80

    .line 40
    goto :goto_2

    .line 41
    :cond_2
    add-int/lit8 v4, v0, 0x3

    .line 43
    aget-byte v1, v2, v1

    .line 45
    shl-int/lit8 v1, v1, 0xe

    .line 47
    xor-int/2addr v1, v3

    .line 48
    if-ltz v1, :cond_3

    .line 50
    xor-int/lit16 v0, v1, 0x3f80

    .line 52
    :goto_0
    move v1, v4

    .line 53
    goto :goto_2

    .line 54
    :cond_3
    add-int/lit8 v3, v0, 0x4

    .line 56
    aget-byte v4, v2, v4

    .line 58
    shl-int/lit8 v4, v4, 0x15

    .line 60
    xor-int/2addr v1, v4

    .line 61
    if-gez v1, :cond_4

    .line 63
    const v0, -0x1fc080

    .line 66
    xor-int/2addr v0, v1

    .line 67
    :goto_1
    move v1, v3

    .line 68
    goto :goto_2

    .line 69
    :cond_4
    add-int/lit8 v4, v0, 0x5

    .line 71
    aget-byte v3, v2, v3

    .line 73
    shl-int/lit8 v5, v3, 0x1c

    .line 75
    xor-int/2addr v1, v5

    .line 76
    const v5, 0xfe03f80

    .line 79
    xor-int/2addr v1, v5

    .line 80
    if-gez v3, :cond_6

    .line 82
    add-int/lit8 v3, v0, 0x6

    .line 84
    aget-byte v4, v2, v4

    .line 86
    if-gez v4, :cond_7

    .line 88
    add-int/lit8 v4, v0, 0x7

    .line 90
    aget-byte v3, v2, v3

    .line 92
    if-gez v3, :cond_6

    .line 94
    add-int/lit8 v3, v0, 0x8

    .line 96
    aget-byte v4, v2, v4

    .line 98
    if-gez v4, :cond_7

    .line 100
    add-int/lit8 v4, v0, 0x9

    .line 102
    aget-byte v3, v2, v3

    .line 104
    if-gez v3, :cond_6

    .line 106
    add-int/lit8 v0, v0, 0xa

    .line 108
    aget-byte v2, v2, v4

    .line 110
    if-ltz v2, :cond_5

    .line 112
    move v6, v1

    .line 113
    move v1, v0

    .line 114
    move v0, v6

    .line 115
    goto :goto_2

    .line 116
    :cond_5
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->g()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 119
    move-result-object v0

    .line 120
    throw v0

    .line 121
    :cond_6
    move v0, v1

    .line 122
    goto :goto_0

    .line 123
    :cond_7
    move v0, v1

    .line 124
    goto :goto_1

    .line 125
    :goto_2
    iput v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 127
    return v0

    .line 128
    :cond_8
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->n()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 131
    move-result-object v0

    .line 132
    throw v0
.end method

.method private j0()J
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    :goto_0
    const/16 v3, 0x40

    .line 6
    if-ge v2, v3, :cond_1

    .line 8
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->X()B

    .line 11
    move-result v3

    .line 12
    and-int/lit8 v4, v3, 0x7f

    .line 14
    int-to-long v4, v4

    .line 15
    shl-long/2addr v4, v2

    .line 16
    or-long/2addr v0, v4

    .line 17
    and-int/lit16 v3, v3, 0x80

    .line 19
    if-nez v3, :cond_0

    .line 21
    return-wide v0

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x7

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->g()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 28
    move-result-object v0

    .line 29
    throw v0
.end method

.method private k0(I)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "size"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    if-ltz p1, :cond_0

    .line 3
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->i:I

    .line 5
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 7
    sub-int/2addr v0, v1

    .line 8
    if-gt p1, v0, :cond_0

    .line 10
    return-void

    .line 11
    :cond_0
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->n()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 14
    move-result-object p1

    .line 15
    throw p1
.end method

.method private l0(I)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "expectedPosition"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->n()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 9
    move-result-object p1

    .line 10
    throw p1
.end method

.method private m0(I)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "requiredWireType"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 3
    and-int/lit8 v0, v0, 0x7

    .line 5
    if-ne v0, p1, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 11
    move-result-object p1

    .line 12
    throw p1
.end method

.method private n0(I)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "size"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->k0(I)V

    .line 4
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 6
    add-int/2addr v0, p1

    .line 7
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 9
    return-void
.end method

.method private o0()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->k:I

    .line 3
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 5
    ushr-int/lit8 v1, v1, 0x3

    .line 7
    shl-int/lit8 v1, v1, 0x3

    .line 9
    or-int/lit8 v1, v1, 0x4

    .line 11
    iput v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->k:I

    .line 13
    :cond_0
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->m()I

    .line 16
    move-result v1

    .line 17
    const v2, 0x7fffffff

    .line 20
    if-eq v1, v2, :cond_1

    .line 22
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->q()Z

    .line 25
    move-result v1

    .line 26
    if-nez v1, :cond_0

    .line 28
    :cond_1
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 30
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->k:I

    .line 32
    if-ne v1, v2, :cond_2

    .line 34
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->k:I

    .line 36
    return-void

    .line 37
    :cond_2
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->i()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 40
    move-result-object v0

    .line 41
    throw v0
.end method

.method private p0()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->i:I

    .line 3
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 5
    sub-int/2addr v0, v1

    .line 6
    const/16 v2, 0xa

    .line 8
    if-lt v0, v2, :cond_1

    .line 10
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->f:[B

    .line 12
    const/4 v3, 0x0

    .line 13
    :goto_0
    if-ge v3, v2, :cond_1

    .line 15
    add-int/lit8 v4, v1, 0x1

    .line 17
    aget-byte v1, v0, v1

    .line 19
    if-ltz v1, :cond_0

    .line 21
    iput v4, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 23
    return-void

    .line 24
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 26
    move v1, v4

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->q0()V

    .line 31
    return-void
.end method

.method private q0()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    const/16 v1, 0xa

    .line 4
    if-ge v0, v1, :cond_1

    .line 6
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->X()B

    .line 9
    move-result v1

    .line 10
    if-ltz v1, :cond_0

    .line 12
    return-void

    .line 13
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->g()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 19
    move-result-object v0

    .line 20
    throw v0
.end method

.method private r0(I)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "bytes"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->k0(I)V

    .line 4
    and-int/lit8 p1, p1, 0x3

    .line 6
    if-nez p1, :cond_0

    .line 8
    return-void

    .line 9
    :cond_0
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->i()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 12
    move-result-object p1

    .line 13
    throw p1
.end method

.method private s0(I)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "bytes"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->k0(I)V

    .line 4
    and-int/lit8 p1, p1, 0x7

    .line 6
    if-nez p1, :cond_0

    .line 8
    return-void

    .line 9
    :cond_0
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->i()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 12
    move-result-object p1

    .line 13
    throw p1
.end method


# virtual methods
.method public A(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "target"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g0(Ljava/util/List;Z)V

    .line 5
    return-void
.end method

.method public B()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->m0(I)V

    .line 5
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public C(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "target"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/f2;

    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_3

    .line 7
    move-object v0, p1

    .line 8
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/f2;

    .line 10
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 12
    and-int/lit8 p1, p1, 0x7

    .line 14
    if-eq p1, v2, :cond_1

    .line 16
    if-ne p1, v1, :cond_0

    .line 18
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 21
    move-result p1

    .line 22
    invoke-direct {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->s0(I)V

    .line 25
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 27
    add-int/2addr v1, p1

    .line 28
    :goto_0
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 30
    if-ge p1, v1, :cond_6

    .line 32
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->d0()J

    .line 35
    move-result-wide v2

    .line 36
    invoke-virtual {v0, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/f2;->H(J)V

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 43
    move-result-object p1

    .line 44
    throw p1

    .line 45
    :cond_1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->u()J

    .line 48
    move-result-wide v1

    .line 49
    invoke-virtual {v0, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/f2;->H(J)V

    .line 52
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->W()Z

    .line 55
    move-result p1

    .line 56
    if-eqz p1, :cond_2

    .line 58
    goto :goto_2

    .line 59
    :cond_2
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 61
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 64
    move-result v1

    .line 65
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 67
    if-eq v1, v2, :cond_1

    .line 69
    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 71
    return-void

    .line 72
    :cond_3
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 74
    and-int/lit8 v0, v0, 0x7

    .line 76
    if-eq v0, v2, :cond_5

    .line 78
    if-ne v0, v1, :cond_4

    .line 80
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 83
    move-result v0

    .line 84
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->s0(I)V

    .line 87
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 89
    add-int/2addr v1, v0

    .line 90
    :goto_1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 92
    if-ge v0, v1, :cond_6

    .line 94
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->d0()J

    .line 97
    move-result-wide v2

    .line 98
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 101
    move-result-object v0

    .line 102
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 105
    goto :goto_1

    .line 106
    :cond_4
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 109
    move-result-object p1

    .line 110
    throw p1

    .line 111
    :cond_5
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->u()J

    .line 114
    move-result-wide v0

    .line 115
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 118
    move-result-object v0

    .line 119
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 122
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->W()Z

    .line 125
    move-result v0

    .line 126
    if-eqz v0, :cond_7

    .line 128
    :cond_6
    :goto_2
    return-void

    .line 129
    :cond_7
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 131
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 134
    move-result v1

    .line 135
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 137
    if-eq v1, v2, :cond_5

    .line 139
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 141
    return-void
.end method

.method public D(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "target"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/q1;

    .line 3
    const/4 v1, 0x2

    .line 4
    if-eqz v0, :cond_3

    .line 6
    move-object v0, p1

    .line 7
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/q1;

    .line 9
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 11
    and-int/lit8 p1, p1, 0x7

    .line 13
    if-eqz p1, :cond_1

    .line 15
    if-ne p1, v1, :cond_0

    .line 17
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 20
    move-result p1

    .line 21
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 23
    add-int/2addr v1, p1

    .line 24
    :goto_0
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 26
    if-ge p1, v1, :cond_6

    .line 28
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 31
    move-result p1

    .line 32
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/q1;->d0(I)V

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 39
    move-result-object p1

    .line 40
    throw p1

    .line 41
    :cond_1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->c()I

    .line 44
    move-result p1

    .line 45
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/q1;->d0(I)V

    .line 48
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->W()Z

    .line 51
    move-result p1

    .line 52
    if-eqz p1, :cond_2

    .line 54
    goto :goto_2

    .line 55
    :cond_2
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 57
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 60
    move-result v1

    .line 61
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 63
    if-eq v1, v2, :cond_1

    .line 65
    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 67
    return-void

    .line 68
    :cond_3
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 70
    and-int/lit8 v0, v0, 0x7

    .line 72
    if-eqz v0, :cond_5

    .line 74
    if-ne v0, v1, :cond_4

    .line 76
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 79
    move-result v0

    .line 80
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 82
    add-int/2addr v1, v0

    .line 83
    :goto_1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 85
    if-ge v0, v1, :cond_6

    .line 87
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 90
    move-result v0

    .line 91
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 94
    move-result-object v0

    .line 95
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 98
    goto :goto_1

    .line 99
    :cond_4
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 102
    move-result-object p1

    .line 103
    throw p1

    .line 104
    :cond_5
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->c()I

    .line 107
    move-result v0

    .line 108
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 111
    move-result-object v0

    .line 112
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 115
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->W()Z

    .line 118
    move-result v0

    .line 119
    if-eqz v0, :cond_7

    .line 121
    :cond_6
    :goto_2
    return-void

    .line 122
    :cond_7
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 124
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 127
    move-result v1

    .line 128
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 130
    if-eq v1, v2, :cond_5

    .line 132
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 134
    return-void
.end method

.method public E()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x5

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->m0(I)V

    .line 5
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->a0()I

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public F()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->m0(I)V

    .line 5
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->i0()J

    .line 8
    move-result-wide v0

    .line 9
    invoke-static {v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->d(J)J

    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method

.method public G()Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->f0(Z)Ljava/lang/String;

    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public H()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x5

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->m0(I)V

    .line 5
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->a0()I

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public I()Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->f0(Z)Ljava/lang/String;

    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public J(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "target",
            "schema",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;",
            "Lcom/google/crypto/tink/shaded/protobuf/o3<",
            "TT;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->k:I

    .line 3
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 5
    ushr-int/lit8 v1, v1, 0x3

    .line 7
    shl-int/lit8 v1, v1, 0x3

    .line 9
    or-int/lit8 v1, v1, 0x4

    .line 11
    iput v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->k:I

    .line 13
    :try_start_0
    invoke-interface {p2, p1, p0, p3}, Lcom/google/crypto/tink/shaded/protobuf/o3;->g(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/m3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    .line 16
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 18
    iget p2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->k:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    if-ne p1, p2, :cond_0

    .line 22
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->k:I

    .line 24
    return-void

    .line 25
    :cond_0
    :try_start_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->i()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 28
    move-result-object p1

    .line 29
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->k:I

    .line 33
    throw p1
.end method

.method public K(Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "schema",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/google/crypto/tink/shaded/protobuf/o3<",
            "TT;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->m0(I)V

    .line 5
    invoke-direct {p0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->Z(Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public L(Ljava/lang/Class;Lcom/google/crypto/tink/shaded/protobuf/u0;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "clazz",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->m0(I)V

    .line 5
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/i3;->a()Lcom/google/crypto/tink/shaded/protobuf/i3;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/i3;->i(Ljava/lang/Class;)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 12
    move-result-object p1

    .line 13
    invoke-interface {p1}, Lcom/google/crypto/tink/shaded/protobuf/o3;->e()Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p0, v0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->J(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    .line 20
    invoke-interface {p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/o3;->c(Ljava/lang/Object;)V

    .line 23
    return-object v0
.end method

.method public M(Ljava/util/Map;Lcom/google/crypto/tink/shaded/protobuf/h2$b;Lcom/google/crypto/tink/shaded/protobuf/u0;)V
    .locals 7
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "target",
            "metadata",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/Map<",
            "TK;TV;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/h2$b<",
            "TK;TV;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->m0(I)V

    .line 5
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 8
    move-result v1

    .line 9
    invoke-direct {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->k0(I)V

    .line 12
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->i:I

    .line 14
    iget v3, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 16
    add-int/2addr v3, v1

    .line 17
    iput v3, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->i:I

    .line 19
    :try_start_0
    iget-object v1, p2, Lcom/google/crypto/tink/shaded/protobuf/h2$b;->b:Ljava/lang/Object;

    .line 21
    iget-object v3, p2, Lcom/google/crypto/tink/shaded/protobuf/h2$b;->d:Ljava/lang/Object;

    .line 23
    :goto_0
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->m()I

    .line 26
    move-result v4

    .line 27
    const v5, 0x7fffffff

    .line 30
    if-ne v4, v5, :cond_0

    .line 32
    invoke-interface {p1, v1, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    iput v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->i:I

    .line 37
    return-void

    .line 38
    :catchall_0
    move-exception p1

    .line 39
    goto :goto_1

    .line 40
    :cond_0
    const/4 v5, 0x1

    .line 41
    const-string v6, "Unable to parse map entry."

    .line 43
    if-eq v4, v5, :cond_3

    .line 45
    if-eq v4, v0, :cond_2

    .line 47
    :try_start_1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->q()Z

    .line 50
    move-result v4

    .line 51
    if-eqz v4, :cond_1

    .line 53
    goto :goto_0

    .line 54
    :cond_1
    new-instance v4, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 56
    invoke-direct {v4, v6}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;-><init>(Ljava/lang/String;)V

    .line 59
    throw v4

    .line 60
    :cond_2
    iget-object v4, p2, Lcom/google/crypto/tink/shaded/protobuf/h2$b;->c:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 62
    iget-object v5, p2, Lcom/google/crypto/tink/shaded/protobuf/h2$b;->d:Ljava/lang/Object;

    .line 64
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    move-result-object v5

    .line 68
    invoke-direct {p0, v4, v5, p3}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->Y(Lcom/google/crypto/tink/shaded/protobuf/w4$b;Ljava/lang/Class;Lcom/google/crypto/tink/shaded/protobuf/u0;)Ljava/lang/Object;

    .line 71
    move-result-object v3

    .line 72
    goto :goto_0

    .line 73
    :cond_3
    iget-object v4, p2, Lcom/google/crypto/tink/shaded/protobuf/h2$b;->a:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 75
    const/4 v5, 0x0

    .line 76
    invoke-direct {p0, v4, v5, v5}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->Y(Lcom/google/crypto/tink/shaded/protobuf/w4$b;Ljava/lang/Class;Lcom/google/crypto/tink/shaded/protobuf/u0;)Ljava/lang/Object;

    .line 79
    move-result-object v1
    :try_end_1
    .catch Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 80
    goto :goto_0

    .line 81
    :catch_0
    :try_start_2
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->q()Z

    .line 84
    move-result v4

    .line 85
    if-eqz v4, :cond_4

    .line 87
    goto :goto_0

    .line 88
    :cond_4
    new-instance p1, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 90
    invoke-direct {p1, v6}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;-><init>(Ljava/lang/String;)V

    .line 93
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 94
    :goto_1
    iput v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->i:I

    .line 96
    throw p1
.end method

.method public N(Ljava/util/List;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "target",
            "schema",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/List<",
            "TT;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/o3<",
            "TT;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 3
    and-int/lit8 v1, v0, 0x7

    .line 5
    const/4 v2, 0x2

    .line 6
    if-ne v1, v2, :cond_2

    .line 8
    :cond_0
    invoke-direct {p0, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->e0(Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)Ljava/lang/Object;

    .line 11
    move-result-object v1

    .line 12
    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->W()Z

    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 21
    return-void

    .line 22
    :cond_1
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 24
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 27
    move-result v2

    .line 28
    if-eq v2, v0, :cond_0

    .line 30
    iput v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 32
    return-void

    .line 33
    :cond_2
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 36
    move-result-object p1

    .line 37
    throw p1
.end method

.method public O(Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "schema",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/google/crypto/tink/shaded/protobuf/o3<",
            "TT;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->m0(I)V

    .line 5
    invoke-direct {p0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->e0(Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public P(Ljava/util/List;Ljava/lang/Class;Lcom/google/crypto/tink/shaded/protobuf/u0;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "target",
            "targetType",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/List<",
            "TT;>;",
            "Ljava/lang/Class<",
            "TT;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/i3;->a()Lcom/google/crypto/tink/shaded/protobuf/i3;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/i3;->i(Ljava/lang/Class;)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->N(Ljava/util/List;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    .line 12
    return-void
.end method

.method public Q(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "target",
            "schema",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;",
            "Lcom/google/crypto/tink/shaded/protobuf/o3<",
            "TT;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 4
    move-result v0

    .line 5
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->k0(I)V

    .line 8
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->i:I

    .line 10
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 12
    add-int/2addr v2, v0

    .line 13
    iput v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->i:I

    .line 15
    :try_start_0
    invoke-interface {p2, p1, p0, p3}, Lcom/google/crypto/tink/shaded/protobuf/o3;->g(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/m3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    .line 18
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    if-ne p1, v2, :cond_0

    .line 22
    iput v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->i:I

    .line 24
    return-void

    .line 25
    :cond_0
    :try_start_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->i()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 28
    move-result-object p1

    .line 29
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    iput v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->i:I

    .line 33
    throw p1
.end method

.method public R(Ljava/lang/Class;Lcom/google/crypto/tink/shaded/protobuf/u0;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "clazz",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->m0(I)V

    .line 5
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/i3;->a()Lcom/google/crypto/tink/shaded/protobuf/i3;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/i3;->i(Ljava/lang/Class;)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 12
    move-result-object p1

    .line 13
    invoke-interface {p1}, Lcom/google/crypto/tink/shaded/protobuf/o3;->e()Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p0, v0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->Q(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    .line 20
    invoke-interface {p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/o3;->c(Ljava/lang/Object;)V

    .line 23
    return-object v0
.end method

.method public S(Ljava/util/List;Ljava/lang/Class;Lcom/google/crypto/tink/shaded/protobuf/u0;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "target",
            "targetType",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/List<",
            "TT;>;",
            "Ljava/lang/Class<",
            "TT;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/i3;->a()Lcom/google/crypto/tink/shaded/protobuf/i3;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/i3;->i(Ljava/lang/Class;)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->T(Ljava/util/List;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    .line 12
    return-void
.end method

.method public T(Ljava/util/List;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "target",
            "schema",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/List<",
            "TT;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/o3<",
            "TT;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 3
    and-int/lit8 v1, v0, 0x7

    .line 5
    const/4 v2, 0x3

    .line 6
    if-ne v1, v2, :cond_2

    .line 8
    :cond_0
    invoke-direct {p0, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->Z(Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)Ljava/lang/Object;

    .line 11
    move-result-object v1

    .line 12
    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->W()Z

    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 21
    return-void

    .line 22
    :cond_1
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 24
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 27
    move-result v2

    .line 28
    if-eq v2, v0, :cond_0

    .line 30
    iput v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 32
    return-void

    .line 33
    :cond_2
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 36
    move-result-object p1

    .line 37
    throw p1
.end method

.method public U()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 3
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h:I

    .line 5
    sub-int/2addr v0, v1

    .line 6
    return v0
.end method

.method public a(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "target"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/f2;

    .line 3
    const/4 v1, 0x2

    .line 4
    if-eqz v0, :cond_3

    .line 6
    move-object v0, p1

    .line 7
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/f2;

    .line 9
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 11
    and-int/lit8 p1, p1, 0x7

    .line 13
    if-eqz p1, :cond_1

    .line 15
    if-ne p1, v1, :cond_0

    .line 17
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 20
    move-result p1

    .line 21
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 23
    add-int/2addr v1, p1

    .line 24
    :goto_0
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 26
    if-ge p1, v1, :cond_6

    .line 28
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->i0()J

    .line 31
    move-result-wide v2

    .line 32
    invoke-static {v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/z;->d(J)J

    .line 35
    move-result-wide v2

    .line 36
    invoke-virtual {v0, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/f2;->H(J)V

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 43
    move-result-object p1

    .line 44
    throw p1

    .line 45
    :cond_1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->F()J

    .line 48
    move-result-wide v1

    .line 49
    invoke-virtual {v0, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/f2;->H(J)V

    .line 52
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->W()Z

    .line 55
    move-result p1

    .line 56
    if-eqz p1, :cond_2

    .line 58
    goto :goto_2

    .line 59
    :cond_2
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 61
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 64
    move-result v1

    .line 65
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 67
    if-eq v1, v2, :cond_1

    .line 69
    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 71
    return-void

    .line 72
    :cond_3
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 74
    and-int/lit8 v0, v0, 0x7

    .line 76
    if-eqz v0, :cond_5

    .line 78
    if-ne v0, v1, :cond_4

    .line 80
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 83
    move-result v0

    .line 84
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 86
    add-int/2addr v1, v0

    .line 87
    :goto_1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 89
    if-ge v0, v1, :cond_6

    .line 91
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->i0()J

    .line 94
    move-result-wide v2

    .line 95
    invoke-static {v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/z;->d(J)J

    .line 98
    move-result-wide v2

    .line 99
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 102
    move-result-object v0

    .line 103
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 106
    goto :goto_1

    .line 107
    :cond_4
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 110
    move-result-object p1

    .line 111
    throw p1

    .line 112
    :cond_5
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->F()J

    .line 115
    move-result-wide v0

    .line 116
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 119
    move-result-object v0

    .line 120
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 123
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->W()Z

    .line 126
    move-result v0

    .line 127
    if-eqz v0, :cond_7

    .line 129
    :cond_6
    :goto_2
    return-void

    .line 130
    :cond_7
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 132
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 135
    move-result v1

    .line 136
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 138
    if-eq v1, v2, :cond_5

    .line 140
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 142
    return-void
.end method

.method public b()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->m0(I)V

    .line 5
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->c0()J

    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public c()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->m0(I)V

    .line 5
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public d()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->m0(I)V

    .line 5
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public e()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->m0(I)V

    .line 5
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 8
    move-result v0

    .line 9
    invoke-static {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->c(I)I

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public f(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "target"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/q;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v3, 0x2

    .line 6
    if-eqz v0, :cond_5

    .line 8
    move-object v0, p1

    .line 9
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/q;

    .line 11
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 13
    and-int/lit8 p1, p1, 0x7

    .line 15
    if-eqz p1, :cond_3

    .line 17
    if-ne p1, v3, :cond_2

    .line 19
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 22
    move-result p1

    .line 23
    iget v3, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 25
    add-int/2addr v3, p1

    .line 26
    :goto_0
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 28
    if-ge p1, v3, :cond_1

    .line 30
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_0

    .line 36
    move p1, v2

    .line 37
    goto :goto_1

    .line 38
    :cond_0
    move p1, v1

    .line 39
    :goto_1
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/q;->C(Z)V

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    invoke-direct {p0, v3}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->l0(I)V

    .line 46
    return-void

    .line 47
    :cond_2
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 50
    move-result-object p1

    .line 51
    throw p1

    .line 52
    :cond_3
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->w()Z

    .line 55
    move-result p1

    .line 56
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/q;->C(Z)V

    .line 59
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->W()Z

    .line 62
    move-result p1

    .line 63
    if-eqz p1, :cond_4

    .line 65
    goto :goto_4

    .line 66
    :cond_4
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 68
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 71
    move-result v1

    .line 72
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 74
    if-eq v1, v2, :cond_3

    .line 76
    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 78
    return-void

    .line 79
    :cond_5
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 81
    and-int/lit8 v0, v0, 0x7

    .line 83
    if-eqz v0, :cond_9

    .line 85
    if-ne v0, v3, :cond_8

    .line 87
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 90
    move-result v0

    .line 91
    iget v3, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 93
    add-int/2addr v3, v0

    .line 94
    :goto_2
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 96
    if-ge v0, v3, :cond_7

    .line 98
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 101
    move-result v0

    .line 102
    if-eqz v0, :cond_6

    .line 104
    move v0, v2

    .line 105
    goto :goto_3

    .line 106
    :cond_6
    move v0, v1

    .line 107
    :goto_3
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 110
    move-result-object v0

    .line 111
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 114
    goto :goto_2

    .line 115
    :cond_7
    invoke-direct {p0, v3}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->l0(I)V

    .line 118
    return-void

    .line 119
    :cond_8
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 122
    move-result-object p1

    .line 123
    throw p1

    .line 124
    :cond_9
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->w()Z

    .line 127
    move-result v0

    .line 128
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 131
    move-result-object v0

    .line 132
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 135
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->W()Z

    .line 138
    move-result v0

    .line 139
    if-eqz v0, :cond_a

    .line 141
    :goto_4
    return-void

    .line 142
    :cond_a
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 144
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 147
    move-result v1

    .line 148
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 150
    if-eq v1, v2, :cond_9

    .line 152
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 154
    return-void
.end method

.method public f0(Z)Ljava/lang/String;
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "requireUtf8"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->m0(I)V

    .line 5
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    const-string p1, ""

    .line 13
    return-object p1

    .line 14
    :cond_0
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->k0(I)V

    .line 17
    if-eqz p1, :cond_2

    .line 19
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->f:[B

    .line 21
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 23
    add-int v2, v1, v0

    .line 25
    invoke-static {p1, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/t4;->u([BII)Z

    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->e()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 35
    move-result-object p1

    .line 36
    throw p1

    .line 37
    :cond_2
    :goto_0
    new-instance p1, Ljava/lang/String;

    .line 39
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->f:[B

    .line 41
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 43
    sget-object v3, Lcom/google/crypto/tink/shaded/protobuf/r1;->b:Ljava/nio/charset/Charset;

    .line 45
    invoke-direct {p1, v1, v2, v0, v3}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 48
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 50
    add-int/2addr v1, v0

    .line 51
    iput v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 53
    return-object p1
.end method

.method public g()Lcom/google/crypto/tink/shaded/protobuf/u;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->m0(I)V

    .line 5
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/u;->f:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 13
    return-object v0

    .line 14
    :cond_0
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->k0(I)V

    .line 17
    iget-boolean v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->e:Z

    .line 19
    if-eqz v1, :cond_1

    .line 21
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->f:[B

    .line 23
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 25
    invoke-static {v1, v2, v0}, Lcom/google/crypto/tink/shaded/protobuf/u;->G0([BII)Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 28
    move-result-object v1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->f:[B

    .line 32
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 34
    invoke-static {v1, v2, v0}, Lcom/google/crypto/tink/shaded/protobuf/u;->x([BII)Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 37
    move-result-object v1

    .line 38
    :goto_0
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 40
    add-int/2addr v2, v0

    .line 41
    iput v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 43
    return-object v1
.end method

.method public g0(Ljava/util/List;Z)V
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "target",
            "requireUtf8"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;Z)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 3
    and-int/lit8 v0, v0, 0x7

    .line 5
    const/4 v1, 0x2

    .line 6
    if-ne v0, v1, :cond_4

    .line 8
    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/z1;

    .line 10
    if-eqz v0, :cond_2

    .line 12
    if-nez p2, :cond_2

    .line 14
    move-object v0, p1

    .line 15
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/z1;

    .line 17
    :cond_0
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 20
    move-result-object p1

    .line 21
    invoke-interface {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/z1;->p2(Lcom/google/crypto/tink/shaded/protobuf/u;)V

    .line 24
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->W()Z

    .line 27
    move-result p1

    .line 28
    if-eqz p1, :cond_1

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 33
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 36
    move-result p2

    .line 37
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 39
    if-eq p2, v1, :cond_0

    .line 41
    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 43
    return-void

    .line 44
    :cond_2
    invoke-virtual {p0, p2}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->f0(Z)Ljava/lang/String;

    .line 47
    move-result-object v0

    .line 48
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 51
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->W()Z

    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_3

    .line 57
    :goto_0
    return-void

    .line 58
    :cond_3
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 60
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 63
    move-result v1

    .line 64
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 66
    if-eq v1, v2, :cond_2

    .line 68
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 70
    return-void

    .line 71
    :cond_4
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 74
    move-result-object p1

    .line 75
    throw p1
.end method

.method public getTag()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 3
    return v0
.end method

.method public h(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "target"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/q1;

    .line 3
    const/4 v1, 0x2

    .line 4
    if-eqz v0, :cond_3

    .line 6
    move-object v0, p1

    .line 7
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/q1;

    .line 9
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 11
    and-int/lit8 p1, p1, 0x7

    .line 13
    if-eqz p1, :cond_1

    .line 15
    if-ne p1, v1, :cond_0

    .line 17
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 20
    move-result p1

    .line 21
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 23
    add-int/2addr v1, p1

    .line 24
    :goto_0
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 26
    if-ge p1, v1, :cond_6

    .line 28
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 31
    move-result p1

    .line 32
    invoke-static {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->c(I)I

    .line 35
    move-result p1

    .line 36
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/q1;->d0(I)V

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 43
    move-result-object p1

    .line 44
    throw p1

    .line 45
    :cond_1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->e()I

    .line 48
    move-result p1

    .line 49
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/q1;->d0(I)V

    .line 52
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->W()Z

    .line 55
    move-result p1

    .line 56
    if-eqz p1, :cond_2

    .line 58
    goto :goto_2

    .line 59
    :cond_2
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 61
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 64
    move-result v1

    .line 65
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 67
    if-eq v1, v2, :cond_1

    .line 69
    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 71
    return-void

    .line 72
    :cond_3
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 74
    and-int/lit8 v0, v0, 0x7

    .line 76
    if-eqz v0, :cond_5

    .line 78
    if-ne v0, v1, :cond_4

    .line 80
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 83
    move-result v0

    .line 84
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 86
    add-int/2addr v1, v0

    .line 87
    :goto_1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 89
    if-ge v0, v1, :cond_6

    .line 91
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 94
    move-result v0

    .line 95
    invoke-static {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->c(I)I

    .line 98
    move-result v0

    .line 99
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 102
    move-result-object v0

    .line 103
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 106
    goto :goto_1

    .line 107
    :cond_4
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 110
    move-result-object p1

    .line 111
    throw p1

    .line 112
    :cond_5
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->e()I

    .line 115
    move-result v0

    .line 116
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 119
    move-result-object v0

    .line 120
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 123
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->W()Z

    .line 126
    move-result v0

    .line 127
    if-eqz v0, :cond_7

    .line 129
    :cond_6
    :goto_2
    return-void

    .line 130
    :cond_7
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 132
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 135
    move-result v1

    .line 136
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 138
    if-eq v1, v2, :cond_5

    .line 140
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 142
    return-void
.end method

.method public i()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->m0(I)V

    .line 5
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->i0()J

    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public i0()J
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 3
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->i:I

    .line 5
    if-eq v1, v0, :cond_b

    .line 7
    iget-object v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->f:[B

    .line 9
    add-int/lit8 v3, v0, 0x1

    .line 11
    aget-byte v4, v2, v0

    .line 13
    if-ltz v4, :cond_0

    .line 15
    iput v3, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 17
    int-to-long v0, v4

    .line 18
    return-wide v0

    .line 19
    :cond_0
    sub-int/2addr v1, v3

    .line 20
    const/16 v5, 0x9

    .line 22
    if-ge v1, v5, :cond_1

    .line 24
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j0()J

    .line 27
    move-result-wide v0

    .line 28
    return-wide v0

    .line 29
    :cond_1
    add-int/lit8 v1, v0, 0x2

    .line 31
    aget-byte v3, v2, v3

    .line 33
    shl-int/lit8 v3, v3, 0x7

    .line 35
    xor-int/2addr v3, v4

    .line 36
    if-gez v3, :cond_2

    .line 38
    xor-int/lit8 v0, v3, -0x80

    .line 40
    int-to-long v2, v0

    .line 41
    goto/16 :goto_2

    .line 43
    :cond_2
    add-int/lit8 v4, v0, 0x3

    .line 45
    aget-byte v1, v2, v1

    .line 47
    shl-int/lit8 v1, v1, 0xe

    .line 49
    xor-int/2addr v1, v3

    .line 50
    if-ltz v1, :cond_3

    .line 52
    xor-int/lit16 v0, v1, 0x3f80

    .line 54
    int-to-long v2, v0

    .line 55
    move v1, v4

    .line 56
    goto/16 :goto_2

    .line 58
    :cond_3
    add-int/lit8 v3, v0, 0x4

    .line 60
    aget-byte v4, v2, v4

    .line 62
    shl-int/lit8 v4, v4, 0x15

    .line 64
    xor-int/2addr v1, v4

    .line 65
    if-gez v1, :cond_4

    .line 67
    const v0, -0x1fc080

    .line 70
    xor-int/2addr v0, v1

    .line 71
    int-to-long v0, v0

    .line 72
    move-wide v10, v0

    .line 73
    move v1, v3

    .line 74
    move-wide v2, v10

    .line 75
    goto/16 :goto_2

    .line 77
    :cond_4
    int-to-long v4, v1

    .line 78
    add-int/lit8 v1, v0, 0x5

    .line 80
    aget-byte v3, v2, v3

    .line 82
    int-to-long v6, v3

    .line 83
    const/16 v3, 0x1c

    .line 85
    shl-long/2addr v6, v3

    .line 86
    xor-long v3, v4, v6

    .line 88
    const-wide/16 v5, 0x0

    .line 90
    cmp-long v7, v3, v5

    .line 92
    if-ltz v7, :cond_5

    .line 94
    const-wide/32 v5, 0xfe03f80

    .line 97
    :goto_0
    xor-long v2, v3, v5

    .line 99
    goto :goto_2

    .line 100
    :cond_5
    add-int/lit8 v7, v0, 0x6

    .line 102
    aget-byte v1, v2, v1

    .line 104
    int-to-long v8, v1

    .line 105
    const/16 v1, 0x23

    .line 107
    shl-long/2addr v8, v1

    .line 108
    xor-long/2addr v3, v8

    .line 109
    cmp-long v1, v3, v5

    .line 111
    if-gez v1, :cond_6

    .line 113
    const-wide v0, -0x7f01fc080L

    .line 118
    :goto_1
    xor-long v2, v3, v0

    .line 120
    move v1, v7

    .line 121
    goto :goto_2

    .line 122
    :cond_6
    add-int/lit8 v1, v0, 0x7

    .line 124
    aget-byte v7, v2, v7

    .line 126
    int-to-long v7, v7

    .line 127
    const/16 v9, 0x2a

    .line 129
    shl-long/2addr v7, v9

    .line 130
    xor-long/2addr v3, v7

    .line 131
    cmp-long v7, v3, v5

    .line 133
    if-ltz v7, :cond_7

    .line 135
    const-wide v5, 0x3f80fe03f80L

    .line 140
    goto :goto_0

    .line 141
    :cond_7
    add-int/lit8 v7, v0, 0x8

    .line 143
    aget-byte v1, v2, v1

    .line 145
    int-to-long v8, v1

    .line 146
    const/16 v1, 0x31

    .line 148
    shl-long/2addr v8, v1

    .line 149
    xor-long/2addr v3, v8

    .line 150
    cmp-long v1, v3, v5

    .line 152
    if-gez v1, :cond_8

    .line 154
    const-wide v0, -0x1fc07f01fc080L

    .line 159
    goto :goto_1

    .line 160
    :cond_8
    add-int/lit8 v1, v0, 0x9

    .line 162
    aget-byte v7, v2, v7

    .line 164
    int-to-long v7, v7

    .line 165
    const/16 v9, 0x38

    .line 167
    shl-long/2addr v7, v9

    .line 168
    xor-long/2addr v3, v7

    .line 169
    const-wide v7, 0xfe03f80fe03f80L

    .line 174
    xor-long/2addr v3, v7

    .line 175
    cmp-long v7, v3, v5

    .line 177
    if-gez v7, :cond_9

    .line 179
    add-int/lit8 v0, v0, 0xa

    .line 181
    aget-byte v1, v2, v1

    .line 183
    int-to-long v1, v1

    .line 184
    cmp-long v1, v1, v5

    .line 186
    if-ltz v1, :cond_a

    .line 188
    move v1, v0

    .line 189
    :cond_9
    move-wide v2, v3

    .line 190
    goto :goto_2

    .line 191
    :cond_a
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->g()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 194
    move-result-object v0

    .line 195
    throw v0

    .line 196
    :goto_2
    iput v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 198
    return-wide v2

    .line 199
    :cond_b
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->n()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 202
    move-result-object v0

    .line 203
    throw v0
.end method

.method public j(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "target"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/f2;

    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_3

    .line 7
    move-object v0, p1

    .line 8
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/f2;

    .line 10
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 12
    and-int/lit8 p1, p1, 0x7

    .line 14
    if-eq p1, v2, :cond_1

    .line 16
    if-ne p1, v1, :cond_0

    .line 18
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 21
    move-result p1

    .line 22
    invoke-direct {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->s0(I)V

    .line 25
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 27
    add-int/2addr v1, p1

    .line 28
    :goto_0
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 30
    if-ge p1, v1, :cond_6

    .line 32
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->d0()J

    .line 35
    move-result-wide v2

    .line 36
    invoke-virtual {v0, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/f2;->H(J)V

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 43
    move-result-object p1

    .line 44
    throw p1

    .line 45
    :cond_1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->b()J

    .line 48
    move-result-wide v1

    .line 49
    invoke-virtual {v0, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/f2;->H(J)V

    .line 52
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->W()Z

    .line 55
    move-result p1

    .line 56
    if-eqz p1, :cond_2

    .line 58
    goto :goto_2

    .line 59
    :cond_2
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 61
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 64
    move-result v1

    .line 65
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 67
    if-eq v1, v2, :cond_1

    .line 69
    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 71
    return-void

    .line 72
    :cond_3
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 74
    and-int/lit8 v0, v0, 0x7

    .line 76
    if-eq v0, v2, :cond_5

    .line 78
    if-ne v0, v1, :cond_4

    .line 80
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 83
    move-result v0

    .line 84
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->s0(I)V

    .line 87
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 89
    add-int/2addr v1, v0

    .line 90
    :goto_1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 92
    if-ge v0, v1, :cond_6

    .line 94
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->d0()J

    .line 97
    move-result-wide v2

    .line 98
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 101
    move-result-object v0

    .line 102
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 105
    goto :goto_1

    .line 106
    :cond_4
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 109
    move-result-object p1

    .line 110
    throw p1

    .line 111
    :cond_5
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->b()J

    .line 114
    move-result-wide v0

    .line 115
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 118
    move-result-object v0

    .line 119
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 122
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->W()Z

    .line 125
    move-result v0

    .line 126
    if-eqz v0, :cond_7

    .line 128
    :cond_6
    :goto_2
    return-void

    .line 129
    :cond_7
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 131
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 134
    move-result v1

    .line 135
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 137
    if-eq v1, v2, :cond_5

    .line 139
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 141
    return-void
.end method

.method public k(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "target"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/q1;

    .line 3
    const/4 v1, 0x2

    .line 4
    if-eqz v0, :cond_4

    .line 6
    move-object v0, p1

    .line 7
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/q1;

    .line 9
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 11
    and-int/lit8 p1, p1, 0x7

    .line 13
    if-eqz p1, :cond_2

    .line 15
    if-ne p1, v1, :cond_1

    .line 17
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 20
    move-result p1

    .line 21
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 23
    add-int/2addr v1, p1

    .line 24
    :goto_0
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 26
    if-ge p1, v1, :cond_0

    .line 28
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 31
    move-result p1

    .line 32
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/q1;->d0(I)V

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-direct {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->l0(I)V

    .line 39
    return-void

    .line 40
    :cond_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 43
    move-result-object p1

    .line 44
    throw p1

    .line 45
    :cond_2
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->B()I

    .line 48
    move-result p1

    .line 49
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/q1;->d0(I)V

    .line 52
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->W()Z

    .line 55
    move-result p1

    .line 56
    if-eqz p1, :cond_3

    .line 58
    goto :goto_2

    .line 59
    :cond_3
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 61
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 64
    move-result v1

    .line 65
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 67
    if-eq v1, v2, :cond_2

    .line 69
    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 71
    return-void

    .line 72
    :cond_4
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 74
    and-int/lit8 v0, v0, 0x7

    .line 76
    if-eqz v0, :cond_7

    .line 78
    if-ne v0, v1, :cond_6

    .line 80
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 83
    move-result v0

    .line 84
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 86
    add-int/2addr v1, v0

    .line 87
    :goto_1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 89
    if-ge v0, v1, :cond_5

    .line 91
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 94
    move-result v0

    .line 95
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    move-result-object v0

    .line 99
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 102
    goto :goto_1

    .line 103
    :cond_5
    invoke-direct {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->l0(I)V

    .line 106
    return-void

    .line 107
    :cond_6
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 110
    move-result-object p1

    .line 111
    throw p1

    .line 112
    :cond_7
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->B()I

    .line 115
    move-result v0

    .line 116
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 119
    move-result-object v0

    .line 120
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 123
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->W()Z

    .line 126
    move-result v0

    .line 127
    if-eqz v0, :cond_8

    .line 129
    :goto_2
    return-void

    .line 130
    :cond_8
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 132
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 135
    move-result v1

    .line 136
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 138
    if-eq v1, v2, :cond_7

    .line 140
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 142
    return-void
.end method

.method public l(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "target"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/q1;

    .line 3
    const/4 v1, 0x5

    .line 4
    const/4 v2, 0x2

    .line 5
    if-eqz v0, :cond_4

    .line 7
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/q1;

    .line 9
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 11
    and-int/lit8 v0, v0, 0x7

    .line 13
    if-eq v0, v2, :cond_3

    .line 15
    if-ne v0, v1, :cond_2

    .line 17
    :cond_0
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->E()I

    .line 20
    move-result v0

    .line 21
    invoke-virtual {p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/q1;->d0(I)V

    .line 24
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->W()Z

    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 30
    goto :goto_2

    .line 31
    :cond_1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 33
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 36
    move-result v1

    .line 37
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 39
    if-eq v1, v2, :cond_0

    .line 41
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 43
    return-void

    .line 44
    :cond_2
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 47
    move-result-object p1

    .line 48
    throw p1

    .line 49
    :cond_3
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 52
    move-result v0

    .line 53
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->r0(I)V

    .line 56
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 58
    add-int/2addr v1, v0

    .line 59
    :goto_0
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 61
    if-ge v0, v1, :cond_9

    .line 63
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->b0()I

    .line 66
    move-result v0

    .line 67
    invoke-virtual {p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/q1;->d0(I)V

    .line 70
    goto :goto_0

    .line 71
    :cond_4
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 73
    and-int/lit8 v0, v0, 0x7

    .line 75
    if-eq v0, v2, :cond_8

    .line 77
    if-ne v0, v1, :cond_7

    .line 79
    :cond_5
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->E()I

    .line 82
    move-result v0

    .line 83
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 86
    move-result-object v0

    .line 87
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 90
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->W()Z

    .line 93
    move-result v0

    .line 94
    if-eqz v0, :cond_6

    .line 96
    goto :goto_2

    .line 97
    :cond_6
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 99
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 102
    move-result v1

    .line 103
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 105
    if-eq v1, v2, :cond_5

    .line 107
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 109
    return-void

    .line 110
    :cond_7
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 113
    move-result-object p1

    .line 114
    throw p1

    .line 115
    :cond_8
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 118
    move-result v0

    .line 119
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->r0(I)V

    .line 122
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 124
    add-int/2addr v1, v0

    .line 125
    :goto_1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 127
    if-ge v0, v1, :cond_9

    .line 129
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->b0()I

    .line 132
    move-result v0

    .line 133
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 136
    move-result-object v0

    .line 137
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 140
    goto :goto_1

    .line 141
    :cond_9
    :goto_2
    return-void
.end method

.method public m()I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->W()Z

    .line 4
    move-result v0

    .line 5
    const v1, 0x7fffffff

    .line 8
    if-eqz v0, :cond_0

    .line 10
    return v1

    .line 11
    :cond_0
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 14
    move-result v0

    .line 15
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 17
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->k:I

    .line 19
    if-ne v0, v2, :cond_1

    .line 21
    return v1

    .line 22
    :cond_1
    ushr-int/lit8 v0, v0, 0x3

    .line 24
    return v0
.end method

.method public n(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "target"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g0(Ljava/util/List;Z)V

    .line 5
    return-void
.end method

.method public o(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "target"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/g1;

    .line 3
    const/4 v1, 0x5

    .line 4
    const/4 v2, 0x2

    .line 5
    if-eqz v0, :cond_4

    .line 7
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/g1;

    .line 9
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 11
    and-int/lit8 v0, v0, 0x7

    .line 13
    if-eq v0, v2, :cond_3

    .line 15
    if-ne v0, v1, :cond_2

    .line 17
    :cond_0
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->readFloat()F

    .line 20
    move-result v0

    .line 21
    invoke-virtual {p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/g1;->P(F)V

    .line 24
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->W()Z

    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 30
    goto/16 :goto_2

    .line 32
    :cond_1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 34
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 37
    move-result v1

    .line 38
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 40
    if-eq v1, v2, :cond_0

    .line 42
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 44
    return-void

    .line 45
    :cond_2
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 48
    move-result-object p1

    .line 49
    throw p1

    .line 50
    :cond_3
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 53
    move-result v0

    .line 54
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->r0(I)V

    .line 57
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 59
    add-int/2addr v1, v0

    .line 60
    :goto_0
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 62
    if-ge v0, v1, :cond_9

    .line 64
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->b0()I

    .line 67
    move-result v0

    .line 68
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 71
    move-result v0

    .line 72
    invoke-virtual {p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/g1;->P(F)V

    .line 75
    goto :goto_0

    .line 76
    :cond_4
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 78
    and-int/lit8 v0, v0, 0x7

    .line 80
    if-eq v0, v2, :cond_8

    .line 82
    if-ne v0, v1, :cond_7

    .line 84
    :cond_5
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->readFloat()F

    .line 87
    move-result v0

    .line 88
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 91
    move-result-object v0

    .line 92
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 95
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->W()Z

    .line 98
    move-result v0

    .line 99
    if-eqz v0, :cond_6

    .line 101
    goto :goto_2

    .line 102
    :cond_6
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 104
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 107
    move-result v1

    .line 108
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 110
    if-eq v1, v2, :cond_5

    .line 112
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 114
    return-void

    .line 115
    :cond_7
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 118
    move-result-object p1

    .line 119
    throw p1

    .line 120
    :cond_8
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 123
    move-result v0

    .line 124
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->r0(I)V

    .line 127
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 129
    add-int/2addr v1, v0

    .line 130
    :goto_1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 132
    if-ge v0, v1, :cond_9

    .line 134
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->b0()I

    .line 137
    move-result v0

    .line 138
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 141
    move-result v0

    .line 142
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 145
    move-result-object v0

    .line 146
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 149
    goto :goto_1

    .line 150
    :cond_9
    :goto_2
    return-void
.end method

.method public q()Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->W()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_6

    .line 7
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 9
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->k:I

    .line 11
    if-ne v0, v1, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    and-int/lit8 v0, v0, 0x7

    .line 16
    const/4 v1, 0x1

    .line 17
    if-eqz v0, :cond_5

    .line 19
    if-eq v0, v1, :cond_4

    .line 21
    const/4 v2, 0x2

    .line 22
    if-eq v0, v2, :cond_3

    .line 24
    const/4 v2, 0x3

    .line 25
    if-eq v0, v2, :cond_2

    .line 27
    const/4 v2, 0x5

    .line 28
    if-ne v0, v2, :cond_1

    .line 30
    const/4 v0, 0x4

    .line 31
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->n0(I)V

    .line 34
    return v1

    .line 35
    :cond_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 38
    move-result-object v0

    .line 39
    throw v0

    .line 40
    :cond_2
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->o0()V

    .line 43
    return v1

    .line 44
    :cond_3
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 47
    move-result v0

    .line 48
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->n0(I)V

    .line 51
    return v1

    .line 52
    :cond_4
    const/16 v0, 0x8

    .line 54
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->n0(I)V

    .line 57
    return v1

    .line 58
    :cond_5
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->p0()V

    .line 61
    return v1

    .line 62
    :cond_6
    :goto_0
    const/4 v0, 0x0

    .line 63
    return v0
.end method

.method public r(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "target"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/google/crypto/tink/shaded/protobuf/u;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 3
    and-int/lit8 v0, v0, 0x7

    .line 5
    const/4 v1, 0x2

    .line 6
    if-ne v0, v1, :cond_2

    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 11
    move-result-object v0

    .line 12
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->W()Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 21
    return-void

    .line 22
    :cond_1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 24
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 27
    move-result v1

    .line 28
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 30
    if-eq v1, v2, :cond_0

    .line 32
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 34
    return-void

    .line 35
    :cond_2
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 38
    move-result-object p1

    .line 39
    throw p1
.end method

.method public readDouble()D
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->m0(I)V

    .line 5
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->c0()J

    .line 8
    move-result-wide v0

    .line 9
    invoke-static {v0, v1}, Ljava/lang/Double;->longBitsToDouble(J)D

    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method

.method public readFloat()F
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x5

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->m0(I)V

    .line 5
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->a0()I

    .line 8
    move-result v0

    .line 9
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public s(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "target"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Double;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/e0;

    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_3

    .line 7
    move-object v0, p1

    .line 8
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/e0;

    .line 10
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 12
    and-int/lit8 p1, p1, 0x7

    .line 14
    if-eq p1, v2, :cond_1

    .line 16
    if-ne p1, v1, :cond_0

    .line 18
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 21
    move-result p1

    .line 22
    invoke-direct {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->s0(I)V

    .line 25
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 27
    add-int/2addr v1, p1

    .line 28
    :goto_0
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 30
    if-ge p1, v1, :cond_6

    .line 32
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->d0()J

    .line 35
    move-result-wide v2

    .line 36
    invoke-static {v2, v3}, Ljava/lang/Double;->longBitsToDouble(J)D

    .line 39
    move-result-wide v2

    .line 40
    invoke-virtual {v0, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/e0;->L(D)V

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 47
    move-result-object p1

    .line 48
    throw p1

    .line 49
    :cond_1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->readDouble()D

    .line 52
    move-result-wide v1

    .line 53
    invoke-virtual {v0, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/e0;->L(D)V

    .line 56
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->W()Z

    .line 59
    move-result p1

    .line 60
    if-eqz p1, :cond_2

    .line 62
    goto :goto_2

    .line 63
    :cond_2
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 65
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 68
    move-result v1

    .line 69
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 71
    if-eq v1, v2, :cond_1

    .line 73
    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 75
    return-void

    .line 76
    :cond_3
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 78
    and-int/lit8 v0, v0, 0x7

    .line 80
    if-eq v0, v2, :cond_5

    .line 82
    if-ne v0, v1, :cond_4

    .line 84
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 87
    move-result v0

    .line 88
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->s0(I)V

    .line 91
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 93
    add-int/2addr v1, v0

    .line 94
    :goto_1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 96
    if-ge v0, v1, :cond_6

    .line 98
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->d0()J

    .line 101
    move-result-wide v2

    .line 102
    invoke-static {v2, v3}, Ljava/lang/Double;->longBitsToDouble(J)D

    .line 105
    move-result-wide v2

    .line 106
    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 109
    move-result-object v0

    .line 110
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 113
    goto :goto_1

    .line 114
    :cond_4
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 117
    move-result-object p1

    .line 118
    throw p1

    .line 119
    :cond_5
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->readDouble()D

    .line 122
    move-result-wide v0

    .line 123
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 126
    move-result-object v0

    .line 127
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 130
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->W()Z

    .line 133
    move-result v0

    .line 134
    if-eqz v0, :cond_7

    .line 136
    :cond_6
    :goto_2
    return-void

    .line 137
    :cond_7
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 139
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 142
    move-result v1

    .line 143
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 145
    if-eq v1, v2, :cond_5

    .line 147
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 149
    return-void
.end method

.method public t()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->m0(I)V

    .line 5
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->i0()J

    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public u()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->m0(I)V

    .line 5
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->c0()J

    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public v(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "target"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/q1;

    .line 3
    const/4 v1, 0x5

    .line 4
    const/4 v2, 0x2

    .line 5
    if-eqz v0, :cond_4

    .line 7
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/q1;

    .line 9
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 11
    and-int/lit8 v0, v0, 0x7

    .line 13
    if-eq v0, v2, :cond_3

    .line 15
    if-ne v0, v1, :cond_2

    .line 17
    :cond_0
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->H()I

    .line 20
    move-result v0

    .line 21
    invoke-virtual {p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/q1;->d0(I)V

    .line 24
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->W()Z

    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 30
    goto :goto_2

    .line 31
    :cond_1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 33
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 36
    move-result v1

    .line 37
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 39
    if-eq v1, v2, :cond_0

    .line 41
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 43
    return-void

    .line 44
    :cond_2
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 47
    move-result-object p1

    .line 48
    throw p1

    .line 49
    :cond_3
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 52
    move-result v0

    .line 53
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->r0(I)V

    .line 56
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 58
    add-int/2addr v1, v0

    .line 59
    :goto_0
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 61
    if-ge v0, v1, :cond_9

    .line 63
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->b0()I

    .line 66
    move-result v0

    .line 67
    invoke-virtual {p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/q1;->d0(I)V

    .line 70
    goto :goto_0

    .line 71
    :cond_4
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 73
    and-int/lit8 v0, v0, 0x7

    .line 75
    if-eq v0, v2, :cond_8

    .line 77
    if-ne v0, v1, :cond_7

    .line 79
    :cond_5
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->H()I

    .line 82
    move-result v0

    .line 83
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 86
    move-result-object v0

    .line 87
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 90
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->W()Z

    .line 93
    move-result v0

    .line 94
    if-eqz v0, :cond_6

    .line 96
    goto :goto_2

    .line 97
    :cond_6
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 99
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 102
    move-result v1

    .line 103
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 105
    if-eq v1, v2, :cond_5

    .line 107
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 109
    return-void

    .line 110
    :cond_7
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 113
    move-result-object p1

    .line 114
    throw p1

    .line 115
    :cond_8
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 118
    move-result v0

    .line 119
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->r0(I)V

    .line 122
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 124
    add-int/2addr v1, v0

    .line 125
    :goto_1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 127
    if-ge v0, v1, :cond_9

    .line 129
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->b0()I

    .line 132
    move-result v0

    .line 133
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 136
    move-result-object v0

    .line 137
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 140
    goto :goto_1

    .line 141
    :cond_9
    :goto_2
    return-void
.end method

.method public w()Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->m0(I)V

    .line 5
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    const/4 v0, 0x1

    .line 12
    :cond_0
    return v0
.end method

.method public x(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "target"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/f2;

    .line 3
    const/4 v1, 0x2

    .line 4
    if-eqz v0, :cond_4

    .line 6
    move-object v0, p1

    .line 7
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/f2;

    .line 9
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 11
    and-int/lit8 p1, p1, 0x7

    .line 13
    if-eqz p1, :cond_2

    .line 15
    if-ne p1, v1, :cond_1

    .line 17
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 20
    move-result p1

    .line 21
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 23
    add-int/2addr v1, p1

    .line 24
    :goto_0
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 26
    if-ge p1, v1, :cond_0

    .line 28
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->i0()J

    .line 31
    move-result-wide v2

    .line 32
    invoke-virtual {v0, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/f2;->H(J)V

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-direct {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->l0(I)V

    .line 39
    return-void

    .line 40
    :cond_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 43
    move-result-object p1

    .line 44
    throw p1

    .line 45
    :cond_2
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->i()J

    .line 48
    move-result-wide v1

    .line 49
    invoke-virtual {v0, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/f2;->H(J)V

    .line 52
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->W()Z

    .line 55
    move-result p1

    .line 56
    if-eqz p1, :cond_3

    .line 58
    goto :goto_2

    .line 59
    :cond_3
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 61
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 64
    move-result v1

    .line 65
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 67
    if-eq v1, v2, :cond_2

    .line 69
    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 71
    return-void

    .line 72
    :cond_4
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 74
    and-int/lit8 v0, v0, 0x7

    .line 76
    if-eqz v0, :cond_7

    .line 78
    if-ne v0, v1, :cond_6

    .line 80
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 83
    move-result v0

    .line 84
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 86
    add-int/2addr v1, v0

    .line 87
    :goto_1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 89
    if-ge v0, v1, :cond_5

    .line 91
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->i0()J

    .line 94
    move-result-wide v2

    .line 95
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 98
    move-result-object v0

    .line 99
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 102
    goto :goto_1

    .line 103
    :cond_5
    invoke-direct {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->l0(I)V

    .line 106
    return-void

    .line 107
    :cond_6
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 110
    move-result-object p1

    .line 111
    throw p1

    .line 112
    :cond_7
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->i()J

    .line 115
    move-result-wide v0

    .line 116
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 119
    move-result-object v0

    .line 120
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 123
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->W()Z

    .line 126
    move-result v0

    .line 127
    if-eqz v0, :cond_8

    .line 129
    :goto_2
    return-void

    .line 130
    :cond_8
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 132
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 135
    move-result v1

    .line 136
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 138
    if-eq v1, v2, :cond_7

    .line 140
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 142
    return-void
.end method

.method public y(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "target"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/f2;

    .line 3
    const/4 v1, 0x2

    .line 4
    if-eqz v0, :cond_4

    .line 6
    move-object v0, p1

    .line 7
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/f2;

    .line 9
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 11
    and-int/lit8 p1, p1, 0x7

    .line 13
    if-eqz p1, :cond_2

    .line 15
    if-ne p1, v1, :cond_1

    .line 17
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 20
    move-result p1

    .line 21
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 23
    add-int/2addr v1, p1

    .line 24
    :goto_0
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 26
    if-ge p1, v1, :cond_0

    .line 28
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->i0()J

    .line 31
    move-result-wide v2

    .line 32
    invoke-virtual {v0, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/f2;->H(J)V

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-direct {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->l0(I)V

    .line 39
    return-void

    .line 40
    :cond_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 43
    move-result-object p1

    .line 44
    throw p1

    .line 45
    :cond_2
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->t()J

    .line 48
    move-result-wide v1

    .line 49
    invoke-virtual {v0, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/f2;->H(J)V

    .line 52
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->W()Z

    .line 55
    move-result p1

    .line 56
    if-eqz p1, :cond_3

    .line 58
    goto :goto_2

    .line 59
    :cond_3
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 61
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 64
    move-result v1

    .line 65
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 67
    if-eq v1, v2, :cond_2

    .line 69
    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 71
    return-void

    .line 72
    :cond_4
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 74
    and-int/lit8 v0, v0, 0x7

    .line 76
    if-eqz v0, :cond_7

    .line 78
    if-ne v0, v1, :cond_6

    .line 80
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 83
    move-result v0

    .line 84
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 86
    add-int/2addr v1, v0

    .line 87
    :goto_1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 89
    if-ge v0, v1, :cond_5

    .line 91
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->i0()J

    .line 94
    move-result-wide v2

    .line 95
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 98
    move-result-object v0

    .line 99
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 102
    goto :goto_1

    .line 103
    :cond_5
    invoke-direct {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->l0(I)V

    .line 106
    return-void

    .line 107
    :cond_6
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 110
    move-result-object p1

    .line 111
    throw p1

    .line 112
    :cond_7
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->t()J

    .line 115
    move-result-wide v0

    .line 116
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 119
    move-result-object v0

    .line 120
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 123
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->W()Z

    .line 126
    move-result v0

    .line 127
    if-eqz v0, :cond_8

    .line 129
    :goto_2
    return-void

    .line 130
    :cond_8
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 132
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 135
    move-result v1

    .line 136
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 138
    if-eq v1, v2, :cond_7

    .line 140
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 142
    return-void
.end method

.method public z(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "target"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/q1;

    .line 3
    const/4 v1, 0x2

    .line 4
    if-eqz v0, :cond_3

    .line 6
    move-object v0, p1

    .line 7
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/q1;

    .line 9
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 11
    and-int/lit8 p1, p1, 0x7

    .line 13
    if-eqz p1, :cond_1

    .line 15
    if-ne p1, v1, :cond_0

    .line 17
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 20
    move-result p1

    .line 21
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 23
    add-int/2addr v1, p1

    .line 24
    :goto_0
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 26
    if-ge p1, v1, :cond_6

    .line 28
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 31
    move-result p1

    .line 32
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/q1;->d0(I)V

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 39
    move-result-object p1

    .line 40
    throw p1

    .line 41
    :cond_1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->d()I

    .line 44
    move-result p1

    .line 45
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/q1;->d0(I)V

    .line 48
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->W()Z

    .line 51
    move-result p1

    .line 52
    if-eqz p1, :cond_2

    .line 54
    goto :goto_2

    .line 55
    :cond_2
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 57
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 60
    move-result v1

    .line 61
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 63
    if-eq v1, v2, :cond_1

    .line 65
    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 67
    return-void

    .line 68
    :cond_3
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 70
    and-int/lit8 v0, v0, 0x7

    .line 72
    if-eqz v0, :cond_5

    .line 74
    if-ne v0, v1, :cond_4

    .line 76
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 79
    move-result v0

    .line 80
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 82
    add-int/2addr v1, v0

    .line 83
    :goto_1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 85
    if-ge v0, v1, :cond_6

    .line 87
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 90
    move-result v0

    .line 91
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 94
    move-result-object v0

    .line 95
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 98
    goto :goto_1

    .line 99
    :cond_4
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 102
    move-result-object p1

    .line 103
    throw p1

    .line 104
    :cond_5
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->d()I

    .line 107
    move-result v0

    .line 108
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 111
    move-result-object v0

    .line 112
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 115
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->W()Z

    .line 118
    move-result v0

    .line 119
    if-eqz v0, :cond_7

    .line 121
    :cond_6
    :goto_2
    return-void

    .line 122
    :cond_7
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 124
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m$b;->h0()I

    .line 127
    move-result v1

    .line 128
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->j:I

    .line 130
    if-eq v1, v2, :cond_5

    .line 132
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m$b;->g:I

    .line 134
    return-void
.end method
