.class public final Lu7/b;
.super Ljava/lang/Object;
.source "NtpPacket.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lu7/b$a;,
        Lu7/b$b;,
        Lu7/b$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0005\n\u0002\u0008\u0006\n\u0002\u0010\u0006\n\u0002\u0008\u0018\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0011\u0008\u0080\u0008\u0018\u00002\u00020\u0001:\u0003\u001e\u0012\u001dBg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\u0008\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\u000c\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0015\u0010\u0013J\u0010\u0010\u0016\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0016\u0010\u0013J\u0010\u0010\u0017\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0017\u0010\u0013J\u0010\u0010\u0018\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0018\u0010\u0013J\u0010\u0010\u0019\u001a\u00020\tH\u00c6\u0003\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\tH\u00c6\u0003\u00a2\u0006\u0004\u0008\u001b\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\tH\u00c6\u0003\u00a2\u0006\u0004\u0008\u001c\u0010\u001aJ\u0010\u0010\u001d\u001a\u00020\tH\u00c6\u0003\u00a2\u0006\u0004\u0008\u001d\u0010\u001aJ\u0010\u0010\u001e\u001a\u00020\tH\u00c6\u0003\u00a2\u0006\u0004\u0008\u001e\u0010\u001aJ\u0010\u0010\u001f\u001a\u00020\tH\u00c6\u0003\u00a2\u0006\u0004\u0008\u001f\u0010\u001aJ\u0088\u0001\u0010 \u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00022\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000b\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\t2\u0008\u0008\u0002\u0010\r\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\tH\u00c6\u0001\u00a2\u0006\u0004\u0008 \u0010!J\u0010\u0010#\u001a\u00020\"H\u00d6\u0001\u00a2\u0006\u0004\u0008#\u0010$J\u0010\u0010&\u001a\u00020%H\u00d6\u0001\u00a2\u0006\u0004\u0008&\u0010\'J\u001a\u0010*\u001a\u00020)2\u0008\u0010(\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u0008*\u0010+R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010,\u001a\u0004\u0008-\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001d\u0010,\u001a\u0004\u0008.\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010,\u001a\u0004\u0008/\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001f\u0010,\u001a\u0004\u00080\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010,\u001a\u0004\u00081\u0010\u0013R\u0017\u0010\u0008\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010,\u001a\u0004\u00082\u0010\u0013R\u0017\u0010\n\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0016\u00103\u001a\u0004\u00084\u0010\u001aR\u0017\u0010\u000b\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0017\u00103\u001a\u0004\u00085\u0010\u001aR\u0017\u0010\u000c\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0018\u00103\u001a\u0004\u00086\u0010\u001aR\u0017\u0010\r\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0019\u00103\u001a\u0004\u00087\u0010\u001aR\u0017\u0010\u000e\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001b\u00103\u001a\u0004\u00088\u0010\u001aR\u0017\u0010\u000f\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001c\u00103\u001a\u0004\u00089\u0010\u001a\u00a8\u0006:"
    }
    d2 = {
        "Lu7/b;",
        "",
        "",
        "warningLeapSecond",
        "protocolVersion",
        "protocolMode",
        "stratum",
        "maximumPollIntervalPowerOfTwo",
        "precisionPowerOfTwo",
        "",
        "rootDelaySeconds",
        "rootDispersionSeconds",
        "referenceTimeSecondsSince1900",
        "originateTimeSecondsSince1900",
        "receiveTimeSecondsSince1900",
        "transmitTimeSecondsSince1900",
        "<init>",
        "(BBBBBBDDDDDD)V",
        "a",
        "()B",
        "e",
        "f",
        "g",
        "h",
        "i",
        "j",
        "()D",
        "k",
        "l",
        "b",
        "c",
        "d",
        "m",
        "(BBBBBBDDDDDD)Lu7/b;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "",
        "hashCode",
        "()I",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "B",
        "z",
        "s",
        "r",
        "x",
        "o",
        "q",
        "D",
        "v",
        "w",
        "u",
        "p",
        "t",
        "y",
        "kronos-java"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final a:B

.field private final b:B

.field private final c:B

.field private final d:B

.field private final e:B

.field private final f:B

.field private final g:D

.field private final h:D

.field private final i:D

.field private final j:D

.field private final k:D

.field private final l:D


# direct methods
.method public constructor <init>(BBBBBBDDDDDD)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-byte p1, p0, Lu7/b;->a:B

    .line 6
    iput-byte p2, p0, Lu7/b;->b:B

    .line 8
    iput-byte p3, p0, Lu7/b;->c:B

    .line 10
    iput-byte p4, p0, Lu7/b;->d:B

    .line 12
    iput-byte p5, p0, Lu7/b;->e:B

    .line 14
    iput-byte p6, p0, Lu7/b;->f:B

    .line 16
    iput-wide p7, p0, Lu7/b;->g:D

    .line 18
    iput-wide p9, p0, Lu7/b;->h:D

    .line 20
    iput-wide p11, p0, Lu7/b;->i:D

    .line 22
    iput-wide p13, p0, Lu7/b;->j:D

    .line 24
    move-wide p1, p15

    .line 25
    iput-wide p1, p0, Lu7/b;->k:D

    .line 27
    move-wide/from16 p1, p17

    .line 29
    iput-wide p1, p0, Lu7/b;->l:D

    .line 31
    return-void
.end method

.method public static n(Lu7/b;BBBBBBDDDDDDILjava/lang/Object;)Lu7/b;
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p19

    .line 5
    and-int/lit8 v2, v1, 0x1

    .line 7
    if-eqz v2, :cond_0

    .line 9
    iget-byte v2, v0, Lu7/b;->a:B

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move/from16 v2, p1

    .line 14
    :goto_0
    and-int/lit8 v3, v1, 0x2

    .line 16
    if-eqz v3, :cond_1

    .line 18
    iget-byte v3, v0, Lu7/b;->b:B

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move/from16 v3, p2

    .line 23
    :goto_1
    and-int/lit8 v4, v1, 0x4

    .line 25
    if-eqz v4, :cond_2

    .line 27
    iget-byte v4, v0, Lu7/b;->c:B

    .line 29
    goto :goto_2

    .line 30
    :cond_2
    move/from16 v4, p3

    .line 32
    :goto_2
    and-int/lit8 v5, v1, 0x8

    .line 34
    if-eqz v5, :cond_3

    .line 36
    iget-byte v5, v0, Lu7/b;->d:B

    .line 38
    goto :goto_3

    .line 39
    :cond_3
    move/from16 v5, p4

    .line 41
    :goto_3
    and-int/lit8 v6, v1, 0x10

    .line 43
    if-eqz v6, :cond_4

    .line 45
    iget-byte v6, v0, Lu7/b;->e:B

    .line 47
    goto :goto_4

    .line 48
    :cond_4
    move/from16 v6, p5

    .line 50
    :goto_4
    and-int/lit8 v7, v1, 0x20

    .line 52
    if-eqz v7, :cond_5

    .line 54
    iget-byte v7, v0, Lu7/b;->f:B

    .line 56
    goto :goto_5

    .line 57
    :cond_5
    move/from16 v7, p6

    .line 59
    :goto_5
    and-int/lit8 v8, v1, 0x40

    .line 61
    if-eqz v8, :cond_6

    .line 63
    iget-wide v8, v0, Lu7/b;->g:D

    .line 65
    goto :goto_6

    .line 66
    :cond_6
    move-wide/from16 v8, p7

    .line 68
    :goto_6
    and-int/lit16 v10, v1, 0x80

    .line 70
    if-eqz v10, :cond_7

    .line 72
    iget-wide v10, v0, Lu7/b;->h:D

    .line 74
    goto :goto_7

    .line 75
    :cond_7
    move-wide/from16 v10, p9

    .line 77
    :goto_7
    and-int/lit16 v12, v1, 0x100

    .line 79
    if-eqz v12, :cond_8

    .line 81
    iget-wide v12, v0, Lu7/b;->i:D

    .line 83
    goto :goto_8

    .line 84
    :cond_8
    move-wide/from16 v12, p11

    .line 86
    :goto_8
    and-int/lit16 v14, v1, 0x200

    .line 88
    if-eqz v14, :cond_9

    .line 90
    iget-wide v14, v0, Lu7/b;->j:D

    .line 92
    goto :goto_9

    .line 93
    :cond_9
    move-wide/from16 v14, p13

    .line 95
    :goto_9
    move/from16 p1, v2

    .line 97
    and-int/lit16 v2, v1, 0x400

    .line 99
    move/from16 p2, v3

    .line 101
    if-eqz v2, :cond_a

    .line 103
    iget-wide v2, v0, Lu7/b;->k:D

    .line 105
    goto :goto_a

    .line 106
    :cond_a
    move-wide/from16 v2, p15

    .line 108
    :goto_a
    and-int/lit16 v1, v1, 0x800

    .line 110
    move-wide/from16 p15, v2

    .line 112
    if-eqz v1, :cond_b

    .line 114
    iget-wide v1, v0, Lu7/b;->l:D

    .line 116
    goto :goto_b

    .line 117
    :cond_b
    move-wide/from16 v1, p17

    .line 119
    :goto_b
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 122
    new-instance v0, Lu7/b;

    .line 124
    move-object/from16 p0, v0

    .line 126
    move-wide/from16 p17, v1

    .line 128
    move/from16 p3, v4

    .line 130
    move/from16 p4, v5

    .line 132
    move/from16 p5, v6

    .line 134
    move/from16 p6, v7

    .line 136
    move-wide/from16 p7, v8

    .line 138
    move-wide/from16 p9, v10

    .line 140
    move-wide/from16 p11, v12

    .line 142
    move-wide/from16 p13, v14

    .line 144
    invoke-direct/range {p0 .. p18}, Lu7/b;-><init>(BBBBBBDDDDDD)V

    .line 147
    return-object v0
.end method


# virtual methods
.method public final a()B
    .locals 1

    .prologue
    .line 1
    iget-byte v0, p0, Lu7/b;->a:B

    .line 3
    return v0
.end method

.method public final b()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lu7/b;->j:D

    .line 3
    return-wide v0
.end method

.method public final c()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lu7/b;->k:D

    .line 3
    return-wide v0
.end method

.method public final d()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lu7/b;->l:D

    .line 3
    return-wide v0
.end method

.method public final e()B
    .locals 1

    .prologue
    .line 1
    iget-byte v0, p0, Lu7/b;->b:B

    .line 3
    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lu7/b;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lu7/b;

    .line 13
    iget-byte v1, p0, Lu7/b;->a:B

    .line 15
    iget-byte v3, p1, Lu7/b;->a:B

    .line 17
    if-eq v1, v3, :cond_2

    .line 19
    return v2

    .line 20
    :cond_2
    iget-byte v1, p0, Lu7/b;->b:B

    .line 22
    iget-byte v3, p1, Lu7/b;->b:B

    .line 24
    if-eq v1, v3, :cond_3

    .line 26
    return v2

    .line 27
    :cond_3
    iget-byte v1, p0, Lu7/b;->c:B

    .line 29
    iget-byte v3, p1, Lu7/b;->c:B

    .line 31
    if-eq v1, v3, :cond_4

    .line 33
    return v2

    .line 34
    :cond_4
    iget-byte v1, p0, Lu7/b;->d:B

    .line 36
    iget-byte v3, p1, Lu7/b;->d:B

    .line 38
    if-eq v1, v3, :cond_5

    .line 40
    return v2

    .line 41
    :cond_5
    iget-byte v1, p0, Lu7/b;->e:B

    .line 43
    iget-byte v3, p1, Lu7/b;->e:B

    .line 45
    if-eq v1, v3, :cond_6

    .line 47
    return v2

    .line 48
    :cond_6
    iget-byte v1, p0, Lu7/b;->f:B

    .line 50
    iget-byte v3, p1, Lu7/b;->f:B

    .line 52
    if-eq v1, v3, :cond_7

    .line 54
    return v2

    .line 55
    :cond_7
    iget-wide v3, p0, Lu7/b;->g:D

    .line 57
    iget-wide v5, p1, Lu7/b;->g:D

    .line 59
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Double;->compare(DD)I

    .line 62
    move-result v1

    .line 63
    if-eqz v1, :cond_8

    .line 65
    return v2

    .line 66
    :cond_8
    iget-wide v3, p0, Lu7/b;->h:D

    .line 68
    iget-wide v5, p1, Lu7/b;->h:D

    .line 70
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Double;->compare(DD)I

    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_9

    .line 76
    return v2

    .line 77
    :cond_9
    iget-wide v3, p0, Lu7/b;->i:D

    .line 79
    iget-wide v5, p1, Lu7/b;->i:D

    .line 81
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Double;->compare(DD)I

    .line 84
    move-result v1

    .line 85
    if-eqz v1, :cond_a

    .line 87
    return v2

    .line 88
    :cond_a
    iget-wide v3, p0, Lu7/b;->j:D

    .line 90
    iget-wide v5, p1, Lu7/b;->j:D

    .line 92
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Double;->compare(DD)I

    .line 95
    move-result v1

    .line 96
    if-eqz v1, :cond_b

    .line 98
    return v2

    .line 99
    :cond_b
    iget-wide v3, p0, Lu7/b;->k:D

    .line 101
    iget-wide v5, p1, Lu7/b;->k:D

    .line 103
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Double;->compare(DD)I

    .line 106
    move-result v1

    .line 107
    if-eqz v1, :cond_c

    .line 109
    return v2

    .line 110
    :cond_c
    iget-wide v3, p0, Lu7/b;->l:D

    .line 112
    iget-wide v5, p1, Lu7/b;->l:D

    .line 114
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Double;->compare(DD)I

    .line 117
    move-result p1

    .line 118
    if-eqz p1, :cond_d

    .line 120
    return v2

    .line 121
    :cond_d
    return v0
.end method

.method public final f()B
    .locals 1

    .prologue
    .line 1
    iget-byte v0, p0, Lu7/b;->c:B

    .line 3
    return v0
.end method

.method public final g()B
    .locals 1

    .prologue
    .line 1
    iget-byte v0, p0, Lu7/b;->d:B

    .line 3
    return v0
.end method

.method public final h()B
    .locals 1

    .prologue
    .line 1
    iget-byte v0, p0, Lu7/b;->e:B

    .line 3
    return v0
.end method

.method public hashCode()I
    .locals 5

    .prologue
    .line 1
    iget-byte v0, p0, Lu7/b;->a:B

    .line 3
    invoke-static {v0}, Ljava/lang/Byte;->hashCode(B)I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-byte v2, p0, Lu7/b;->b:B

    .line 12
    invoke-static {v2}, Ljava/lang/Byte;->hashCode(B)I

    .line 15
    move-result v2

    .line 16
    add-int/2addr v2, v0

    .line 17
    mul-int/2addr v2, v1

    .line 18
    iget-byte v0, p0, Lu7/b;->c:B

    .line 20
    invoke-static {v0}, Ljava/lang/Byte;->hashCode(B)I

    .line 23
    move-result v0

    .line 24
    add-int/2addr v0, v2

    .line 25
    mul-int/2addr v0, v1

    .line 26
    iget-byte v2, p0, Lu7/b;->d:B

    .line 28
    invoke-static {v2}, Ljava/lang/Byte;->hashCode(B)I

    .line 31
    move-result v2

    .line 32
    add-int/2addr v2, v0

    .line 33
    mul-int/2addr v2, v1

    .line 34
    iget-byte v0, p0, Lu7/b;->e:B

    .line 36
    invoke-static {v0}, Ljava/lang/Byte;->hashCode(B)I

    .line 39
    move-result v0

    .line 40
    add-int/2addr v0, v2

    .line 41
    mul-int/2addr v0, v1

    .line 42
    iget-byte v2, p0, Lu7/b;->f:B

    .line 44
    invoke-static {v2}, Ljava/lang/Byte;->hashCode(B)I

    .line 47
    move-result v2

    .line 48
    add-int/2addr v2, v0

    .line 49
    mul-int/2addr v2, v1

    .line 50
    iget-wide v3, p0, Lu7/b;->g:D

    .line 52
    invoke-static {v3, v4, v2, v1}, Landroidx/compose/ui/graphics/colorspace/l0;->a(DII)I

    .line 55
    move-result v0

    .line 56
    iget-wide v2, p0, Lu7/b;->h:D

    .line 58
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/ui/graphics/colorspace/l0;->a(DII)I

    .line 61
    move-result v0

    .line 62
    iget-wide v2, p0, Lu7/b;->i:D

    .line 64
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/ui/graphics/colorspace/l0;->a(DII)I

    .line 67
    move-result v0

    .line 68
    iget-wide v2, p0, Lu7/b;->j:D

    .line 70
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/ui/graphics/colorspace/l0;->a(DII)I

    .line 73
    move-result v0

    .line 74
    iget-wide v2, p0, Lu7/b;->k:D

    .line 76
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/ui/graphics/colorspace/l0;->a(DII)I

    .line 79
    move-result v0

    .line 80
    iget-wide v1, p0, Lu7/b;->l:D

    .line 82
    invoke-static {v1, v2}, Ljava/lang/Double;->hashCode(D)I

    .line 85
    move-result v1

    .line 86
    add-int/2addr v1, v0

    .line 87
    return v1
.end method

.method public final i()B
    .locals 1

    .prologue
    .line 1
    iget-byte v0, p0, Lu7/b;->f:B

    .line 3
    return v0
.end method

.method public final j()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lu7/b;->g:D

    .line 3
    return-wide v0
.end method

.method public final k()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lu7/b;->h:D

    .line 3
    return-wide v0
.end method

.method public final l()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lu7/b;->i:D

    .line 3
    return-wide v0
.end method

.method public final m(BBBBBBDDDDDD)Lu7/b;
    .locals 19
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lu7/b;

    .line 3
    move/from16 v1, p1

    .line 5
    move/from16 v2, p2

    .line 7
    move/from16 v3, p3

    .line 9
    move/from16 v4, p4

    .line 11
    move/from16 v5, p5

    .line 13
    move/from16 v6, p6

    .line 15
    move-wide/from16 v7, p7

    .line 17
    move-wide/from16 v9, p9

    .line 19
    move-wide/from16 v11, p11

    .line 21
    move-wide/from16 v13, p13

    .line 23
    move-wide/from16 v15, p15

    .line 25
    move-wide/from16 v17, p17

    .line 27
    invoke-direct/range {v0 .. v18}, Lu7/b;-><init>(BBBBBBDDDDDD)V

    .line 30
    return-object v0
.end method

.method public final o()B
    .locals 1

    .prologue
    .line 1
    iget-byte v0, p0, Lu7/b;->e:B

    .line 3
    return v0
.end method

.method public final p()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lu7/b;->j:D

    .line 3
    return-wide v0
.end method

.method public final q()B
    .locals 1

    .prologue
    .line 1
    iget-byte v0, p0, Lu7/b;->f:B

    .line 3
    return v0
.end method

.method public final r()B
    .locals 1

    .prologue
    .line 1
    iget-byte v0, p0, Lu7/b;->c:B

    .line 3
    return v0
.end method

.method public final s()B
    .locals 1

    .prologue
    .line 1
    iget-byte v0, p0, Lu7/b;->b:B

    .line 3
    return v0
.end method

.method public final t()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lu7/b;->k:D

    .line 3
    return-wide v0
.end method

.method public toString()Ljava/lang/String;
    .locals 23
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-byte v1, v0, Lu7/b;->a:B

    .line 5
    iget-byte v2, v0, Lu7/b;->b:B

    .line 7
    iget-byte v3, v0, Lu7/b;->c:B

    .line 9
    iget-byte v4, v0, Lu7/b;->d:B

    .line 11
    iget-byte v5, v0, Lu7/b;->e:B

    .line 13
    iget-byte v6, v0, Lu7/b;->f:B

    .line 15
    iget-wide v7, v0, Lu7/b;->g:D

    .line 17
    iget-wide v9, v0, Lu7/b;->h:D

    .line 19
    iget-wide v11, v0, Lu7/b;->i:D

    .line 21
    iget-wide v13, v0, Lu7/b;->j:D

    .line 23
    move-wide v15, v13

    .line 24
    iget-wide v13, v0, Lu7/b;->k:D

    .line 26
    move-wide/from16 v17, v13

    .line 28
    iget-wide v13, v0, Lu7/b;->l:D

    .line 30
    const-string v0, "NtpPacket(warningLeapSecond="

    .line 32
    move-wide/from16 v19, v15

    .line 34
    const-string v15, ", protocolVersion="

    .line 36
    move-wide/from16 v21, v13

    .line 38
    const-string v13, ", protocolMode="

    .line 40
    invoke-static {v0, v1, v15, v2, v13}, Landroidx/camera/camera2/internal/i1;->a(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    move-result-object v0

    .line 44
    const-string v1, ", stratum="

    .line 46
    const-string v2, ", maximumPollIntervalPowerOfTwo="

    .line 48
    invoke-static {v0, v3, v1, v4, v2}, Landroidx/compose/ui/spatial/d;->a(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 51
    const-string v1, ", precisionPowerOfTwo="

    .line 53
    const-string v2, ", rootDelaySeconds="

    .line 55
    invoke-static {v0, v5, v1, v6, v2}, Landroidx/compose/ui/spatial/d;->a(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 58
    invoke-virtual {v0, v7, v8}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 61
    const-string v1, ", rootDispersionSeconds="

    .line 63
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    invoke-virtual {v0, v9, v10}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 69
    const-string v1, ", referenceTimeSecondsSince1900="

    .line 71
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    invoke-virtual {v0, v11, v12}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 77
    const-string v1, ", originateTimeSecondsSince1900="

    .line 79
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    move-wide/from16 v1, v19

    .line 84
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 87
    const-string v1, ", receiveTimeSecondsSince1900="

    .line 89
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    move-wide/from16 v1, v17

    .line 94
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 97
    const-string v1, ", transmitTimeSecondsSince1900="

    .line 99
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    move-wide/from16 v1, v21

    .line 104
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 107
    const-string v1, ")"

    .line 109
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    move-result-object v0

    .line 116
    return-object v0
.end method

.method public final u()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lu7/b;->i:D

    .line 3
    return-wide v0
.end method

.method public final v()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lu7/b;->g:D

    .line 3
    return-wide v0
.end method

.method public final w()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lu7/b;->h:D

    .line 3
    return-wide v0
.end method

.method public final x()B
    .locals 1

    .prologue
    .line 1
    iget-byte v0, p0, Lu7/b;->d:B

    .line 3
    return v0
.end method

.method public final y()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lu7/b;->l:D

    .line 3
    return-wide v0
.end method

.method public final z()B
    .locals 1

    .prologue
    .line 1
    iget-byte v0, p0, Lu7/b;->a:B

    .line 3
    return v0
.end method
