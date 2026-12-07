.class Lorg/objectweb/asm/o;
.super Ljava/lang/Object;
.source "Frame.java"


# static fields
.field private static final A:I = 0x9

.field private static final B:I = 0xa

.field private static final C:I = 0xb

.field private static final D:I = 0xc

.field private static final E:I = 0x6

.field private static final F:I = 0x4

.field private static final G:I = 0x2

.field private static final H:I = 0x14

.field private static final I:I = 0x1a

.field private static final J:I = 0x16

.field private static final K:I = 0x14

.field private static final L:I = -0x4000000

.field private static final M:I = 0x3c00000

.field private static final N:I = 0xfffff

.field private static final O:I = 0x4000000

.field private static final P:I = -0x4000000

.field private static final Q:I = 0x400000

.field private static final R:I = 0x800000

.field private static final S:I = 0xc00000

.field private static final T:I = 0x1000000

.field private static final U:I = 0x1400000

.field private static final V:I = 0x100000

.field private static final W:I = 0x400000

.field private static final X:I = 0x400009

.field private static final Y:I = 0x40000a

.field private static final Z:I = 0x40000b

.field private static final a0:I = 0x40000c

.field private static final b0:I = 0x400001

.field private static final c0:I = 0x400002

.field private static final d0:I = 0x400004

.field private static final e0:I = 0x400003

.field private static final f0:I = 0x400005

.field private static final g0:I = 0x400006

.field static final j:I = 0x0

.field static final k:I = 0x40

.field static final l:I = 0x80

.field static final m:I = 0xf7

.field static final n:I = 0xf8

.field static final o:I = 0xfb

.field static final p:I = 0xfc

.field static final q:I = 0xff

.field static final r:I = 0x0

.field static final s:I = 0x1

.field static final t:I = 0x2

.field static final u:I = 0x3

.field static final v:I = 0x4

.field static final w:I = 0x5

.field static final x:I = 0x6

.field static final y:I = 0x7

.field static final z:I = 0x8


# instance fields
.field a:Lorg/objectweb/asm/r;

.field private b:[I

.field private c:[I

.field private d:[I

.field private e:[I

.field private f:S

.field private g:S

.field private h:I

.field private i:[I


# direct methods
.method constructor <init>(Lorg/objectweb/asm/r;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lorg/objectweb/asm/o;->a:Lorg/objectweb/asm/r;

    .line 6
    return-void
.end method

.method private b(I)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/o;->i:[I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x2

    .line 6
    new-array v0, v0, [I

    .line 8
    iput-object v0, p0, Lorg/objectweb/asm/o;->i:[I

    .line 10
    :cond_0
    iget-object v0, p0, Lorg/objectweb/asm/o;->i:[I

    .line 12
    array-length v0, v0

    .line 13
    iget v1, p0, Lorg/objectweb/asm/o;->h:I

    .line 15
    if-lt v1, v0, :cond_1

    .line 17
    add-int/lit8 v1, v1, 0x1

    .line 19
    mul-int/lit8 v2, v0, 0x2

    .line 21
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 24
    move-result v1

    .line 25
    new-array v1, v1, [I

    .line 27
    iget-object v2, p0, Lorg/objectweb/asm/o;->i:[I

    .line 29
    const/4 v3, 0x0

    .line 30
    invoke-static {v2, v3, v1, v3, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 33
    iput-object v1, p0, Lorg/objectweb/asm/o;->i:[I

    .line 35
    :cond_1
    iget-object v0, p0, Lorg/objectweb/asm/o;->i:[I

    .line 37
    iget v1, p0, Lorg/objectweb/asm/o;->h:I

    .line 39
    add-int/lit8 v2, v1, 0x1

    .line 41
    iput v2, p0, Lorg/objectweb/asm/o;->h:I

    .line 43
    aput p1, v0, v1

    .line 45
    return-void
.end method

.method static e(Lorg/objectweb/asm/a0;Ljava/lang/Object;)I
    .locals 1

    .prologue
    .line 1
    instance-of v0, p1, Ljava/lang/Integer;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Ljava/lang/Integer;

    .line 7
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 10
    move-result p0

    .line 11
    const/high16 p1, 0x400000

    .line 13
    or-int/2addr p0, p1

    .line 14
    return p0

    .line 15
    :cond_0
    instance-of v0, p1, Ljava/lang/String;

    .line 17
    if-eqz v0, :cond_1

    .line 19
    check-cast p1, Ljava/lang/String;

    .line 21
    invoke-static {p1}, Lorg/objectweb/asm/b0;->t(Ljava/lang/String;)Lorg/objectweb/asm/b0;

    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Lorg/objectweb/asm/b0;->j()Ljava/lang/String;

    .line 28
    move-result-object p1

    .line 29
    const/4 v0, 0x0

    .line 30
    invoke-static {p0, p1, v0}, Lorg/objectweb/asm/o;->f(Lorg/objectweb/asm/a0;Ljava/lang/String;I)I

    .line 33
    move-result p0

    .line 34
    return p0

    .line 35
    :cond_1
    check-cast p1, Lorg/objectweb/asm/r;

    .line 37
    iget p1, p1, Lorg/objectweb/asm/r;->e:I

    .line 39
    const-string v0, ""

    .line 41
    invoke-virtual {p0, v0, p1}, Lorg/objectweb/asm/a0;->K(Ljava/lang/String;I)I

    .line 44
    move-result p0

    .line 45
    const/high16 p1, 0xc00000

    .line 47
    or-int/2addr p0, p1

    .line 48
    return p0
.end method

.method private static f(Lorg/objectweb/asm/a0;Ljava/lang/String;I)I
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    invoke-virtual/range {p1 .. p2}, Ljava/lang/String;->charAt(I)C

    .line 8
    move-result v2

    .line 9
    const/16 v4, 0x46

    .line 11
    if-eq v2, v4, :cond_c

    .line 13
    const/high16 v5, 0x800000

    .line 15
    const/16 v6, 0x4c

    .line 17
    const/4 v7, 0x1

    .line 18
    if-eq v2, v6, :cond_b

    .line 20
    const v8, 0x400001

    .line 23
    const/16 v9, 0x53

    .line 25
    if-eq v2, v9, :cond_a

    .line 27
    const/16 v10, 0x56

    .line 29
    if-eq v2, v10, :cond_9

    .line 31
    const/16 v10, 0x49

    .line 33
    if-eq v2, v10, :cond_a

    .line 35
    const v11, 0x400004

    .line 38
    const/16 v12, 0x4a

    .line 40
    if-eq v2, v12, :cond_8

    .line 42
    const/16 v13, 0x5a

    .line 44
    if-eq v2, v13, :cond_a

    .line 46
    const v14, 0x400003

    .line 49
    const/16 v15, 0x5b

    .line 51
    if-eq v2, v15, :cond_0

    .line 53
    packed-switch v2, :pswitch_data_0

    .line 56
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 58
    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 61
    throw v0

    .line 62
    :pswitch_0
    return v14

    .line 63
    :cond_0
    add-int/lit8 v2, p2, 0x1

    .line 65
    const v16, 0x400002

    .line 68
    :goto_0
    invoke-virtual {v1, v2}, Ljava/lang/String;->charAt(I)C

    .line 71
    move-result v3

    .line 72
    if-ne v3, v15, :cond_1

    .line 74
    add-int/lit8 v2, v2, 0x1

    .line 76
    goto :goto_0

    .line 77
    :cond_1
    invoke-virtual {v1, v2}, Ljava/lang/String;->charAt(I)C

    .line 80
    move-result v3

    .line 81
    if-eq v3, v4, :cond_7

    .line 83
    if-eq v3, v6, :cond_6

    .line 85
    if-eq v3, v9, :cond_5

    .line 87
    if-eq v3, v13, :cond_4

    .line 89
    if-eq v3, v10, :cond_3

    .line 91
    if-eq v3, v12, :cond_2

    .line 93
    packed-switch v3, :pswitch_data_1

    .line 96
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 98
    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 101
    throw v0

    .line 102
    :pswitch_1
    move v3, v14

    .line 103
    goto :goto_1

    .line 104
    :pswitch_2
    const v3, 0x40000b

    .line 107
    goto :goto_1

    .line 108
    :pswitch_3
    const v3, 0x40000a

    .line 111
    goto :goto_1

    .line 112
    :cond_2
    move v3, v11

    .line 113
    goto :goto_1

    .line 114
    :cond_3
    move v3, v8

    .line 115
    goto :goto_1

    .line 116
    :cond_4
    const v3, 0x400009

    .line 119
    goto :goto_1

    .line 120
    :cond_5
    const v3, 0x40000c

    .line 123
    goto :goto_1

    .line 124
    :cond_6
    add-int/lit8 v3, v2, 0x1

    .line 126
    invoke-static {v1, v7, v3}, Landroidx/core/content/g;->a(Ljava/lang/String;II)Ljava/lang/String;

    .line 129
    move-result-object v1

    .line 130
    invoke-virtual {v0, v1}, Lorg/objectweb/asm/a0;->I(Ljava/lang/String;)I

    .line 133
    move-result v0

    .line 134
    or-int v3, v0, v5

    .line 136
    goto :goto_1

    .line 137
    :cond_7
    move/from16 v3, v16

    .line 139
    :goto_1
    sub-int v2, v2, p2

    .line 141
    shl-int/lit8 v0, v2, 0x1a

    .line 143
    or-int/2addr v0, v3

    .line 144
    return v0

    .line 145
    :cond_8
    return v11

    .line 146
    :cond_9
    const/4 v0, 0x0

    .line 147
    return v0

    .line 148
    :cond_a
    :pswitch_4
    return v8

    .line 149
    :cond_b
    add-int/lit8 v2, p2, 0x1

    .line 151
    invoke-static {v1, v7, v2}, Landroidx/core/content/g;->a(Ljava/lang/String;II)Ljava/lang/String;

    .line 154
    move-result-object v1

    .line 155
    invoke-virtual {v0, v1}, Lorg/objectweb/asm/a0;->I(Ljava/lang/String;)I

    .line 158
    move-result v0

    .line 159
    or-int/2addr v0, v5

    .line 160
    return v0

    .line 161
    :cond_c
    const v16, 0x400002

    .line 164
    return v16

    .line 53
    :pswitch_data_0
    .packed-switch 0x42
        :pswitch_4
        :pswitch_4
        :pswitch_0
    .end packed-switch

    .line 93
    :pswitch_data_1
    .packed-switch 0x42
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method static g(Lorg/objectweb/asm/a0;Ljava/lang/String;)I
    .locals 1

    .prologue
    .line 1
    const/high16 v0, 0x800000

    .line 3
    invoke-virtual {p0, p1}, Lorg/objectweb/asm/a0;->I(Ljava/lang/String;)I

    .line 6
    move-result p0

    .line 7
    or-int/2addr p0, v0

    .line 8
    return p0
.end method

.method private h(II)I
    .locals 8

    .prologue
    .line 1
    const/high16 v0, -0x4000000

    .line 3
    and-int/2addr v0, p1

    .line 4
    const/high16 v1, 0x3c00000

    .line 6
    and-int/2addr v1, p1

    .line 7
    const/high16 v2, 0x1000000

    .line 9
    const/high16 v3, 0x400000

    .line 11
    const v4, 0x400003

    .line 14
    const v5, 0x400004

    .line 17
    const/high16 v6, 0x100000

    .line 19
    const v7, 0xfffff

    .line 22
    if-ne v1, v2, :cond_2

    .line 24
    iget-object p2, p0, Lorg/objectweb/asm/o;->b:[I

    .line 26
    and-int v1, p1, v7

    .line 28
    aget p2, p2, v1

    .line 30
    add-int/2addr v0, p2

    .line 31
    and-int/2addr p1, v6

    .line 32
    if-eqz p1, :cond_1

    .line 34
    if-eq v0, v5, :cond_0

    .line 36
    if-ne v0, v4, :cond_1

    .line 38
    :cond_0
    return v3

    .line 39
    :cond_1
    return v0

    .line 40
    :cond_2
    const/high16 v2, 0x1400000

    .line 42
    if-ne v1, v2, :cond_5

    .line 44
    iget-object v1, p0, Lorg/objectweb/asm/o;->c:[I

    .line 46
    and-int v2, p1, v7

    .line 48
    sub-int/2addr p2, v2

    .line 49
    aget p2, v1, p2

    .line 51
    add-int/2addr v0, p2

    .line 52
    and-int/2addr p1, v6

    .line 53
    if-eqz p1, :cond_4

    .line 55
    if-eq v0, v5, :cond_3

    .line 57
    if-ne v0, v4, :cond_4

    .line 59
    :cond_3
    return v3

    .line 60
    :cond_4
    return v0

    .line 61
    :cond_5
    return p1
.end method

.method private i(Lorg/objectweb/asm/a0;I)I
    .locals 8

    .prologue
    .line 1
    const v0, 0x400006

    .line 4
    if-eq p2, v0, :cond_0

    .line 6
    const/high16 v1, -0x400000

    .line 8
    and-int/2addr v1, p2

    .line 9
    const/high16 v2, 0xc00000

    .line 11
    if-ne v1, v2, :cond_5

    .line 13
    :cond_0
    const/4 v1, 0x0

    .line 14
    :goto_0
    iget v2, p0, Lorg/objectweb/asm/o;->h:I

    .line 16
    if-ge v1, v2, :cond_5

    .line 18
    iget-object v2, p0, Lorg/objectweb/asm/o;->i:[I

    .line 20
    aget v2, v2, v1

    .line 22
    const/high16 v3, -0x4000000

    .line 24
    and-int/2addr v3, v2

    .line 25
    const/high16 v4, 0x3c00000

    .line 27
    and-int/2addr v4, v2

    .line 28
    const v5, 0xfffff

    .line 31
    and-int v6, v2, v5

    .line 33
    const/high16 v7, 0x1000000

    .line 35
    if-ne v4, v7, :cond_1

    .line 37
    iget-object v2, p0, Lorg/objectweb/asm/o;->b:[I

    .line 39
    aget v2, v2, v6

    .line 41
    :goto_1
    add-int/2addr v2, v3

    .line 42
    goto :goto_2

    .line 43
    :cond_1
    const/high16 v7, 0x1400000

    .line 45
    if-ne v4, v7, :cond_2

    .line 47
    iget-object v2, p0, Lorg/objectweb/asm/o;->c:[I

    .line 49
    array-length v4, v2

    .line 50
    sub-int/2addr v4, v6

    .line 51
    aget v2, v2, v4

    .line 53
    goto :goto_1

    .line 54
    :cond_2
    :goto_2
    if-ne p2, v2, :cond_4

    .line 56
    const/high16 v1, 0x800000

    .line 58
    if-ne p2, v0, :cond_3

    .line 60
    invoke-virtual {p1}, Lorg/objectweb/asm/a0;->O()Ljava/lang/String;

    .line 63
    move-result-object p2

    .line 64
    invoke-virtual {p1, p2}, Lorg/objectweb/asm/a0;->I(Ljava/lang/String;)I

    .line 67
    move-result p1

    .line 68
    :goto_3
    or-int/2addr p1, v1

    .line 69
    return p1

    .line 70
    :cond_3
    and-int/2addr p2, v5

    .line 71
    invoke-virtual {p1, p2}, Lorg/objectweb/asm/a0;->T(I)Lorg/objectweb/asm/z;

    .line 74
    move-result-object p2

    .line 75
    iget-object p2, p2, Lorg/objectweb/asm/z;->e:Ljava/lang/String;

    .line 77
    invoke-virtual {p1, p2}, Lorg/objectweb/asm/a0;->I(Ljava/lang/String;)I

    .line 80
    move-result p1

    .line 81
    goto :goto_3

    .line 82
    :cond_4
    add-int/lit8 v1, v1, 0x1

    .line 84
    goto :goto_0

    .line 85
    :cond_5
    return p2
.end method

.method private k(I)I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/o;->d:[I

    .line 3
    const/high16 v1, 0x1000000

    .line 5
    if-eqz v0, :cond_2

    .line 7
    array-length v2, v0

    .line 8
    if-lt p1, v2, :cond_0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    aget v2, v0, p1

    .line 13
    if-nez v2, :cond_1

    .line 15
    or-int/2addr v1, p1

    .line 16
    aput v1, v0, p1

    .line 18
    return v1

    .line 19
    :cond_1
    return v2

    .line 20
    :cond_2
    :goto_0
    or-int/2addr p1, v1

    .line 21
    return p1
.end method

.method private static l(Lorg/objectweb/asm/a0;I[II)Z
    .locals 11

    .prologue
    .line 1
    aget v0, p2, p3

    .line 3
    const/4 v1, 0x0

    .line 4
    if-ne v0, p1, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    const v2, 0x3ffffff

    .line 10
    and-int/2addr v2, p1

    .line 11
    const v3, 0x400005

    .line 14
    if-ne v2, v3, :cond_2

    .line 16
    if-ne v0, v3, :cond_1

    .line 18
    return v1

    .line 19
    :cond_1
    move p1, v3

    .line 20
    :cond_2
    const/4 v2, 0x1

    .line 21
    if-nez v0, :cond_3

    .line 23
    aput p1, p2, p3

    .line 25
    return v2

    .line 26
    :cond_3
    const/high16 v4, -0x4000000

    .line 28
    and-int v5, v0, v4

    .line 30
    const/high16 v6, 0x400000

    .line 32
    const/high16 v7, 0x3c00000

    .line 34
    const/high16 v8, 0x800000

    .line 36
    if-nez v5, :cond_7

    .line 38
    and-int v9, v0, v7

    .line 40
    if-ne v9, v8, :cond_4

    .line 42
    goto :goto_1

    .line 43
    :cond_4
    if-ne v0, v3, :cond_e

    .line 45
    and-int p0, p1, v4

    .line 47
    if-nez p0, :cond_6

    .line 49
    and-int p0, p1, v7

    .line 51
    if-ne p0, v8, :cond_5

    .line 53
    goto :goto_0

    .line 54
    :cond_5
    move p1, v6

    .line 55
    :cond_6
    :goto_0
    move v6, p1

    .line 56
    goto :goto_3

    .line 57
    :cond_7
    :goto_1
    if-ne p1, v3, :cond_8

    .line 59
    return v1

    .line 60
    :cond_8
    const/high16 v3, -0x400000

    .line 62
    and-int v9, p1, v3

    .line 64
    and-int/2addr v3, v0

    .line 65
    const-string v10, "java/lang/Object"

    .line 67
    if-ne v9, v3, :cond_a

    .line 69
    and-int v3, v0, v7

    .line 71
    if-ne v3, v8, :cond_9

    .line 73
    and-int v3, p1, v4

    .line 75
    or-int/2addr v3, v8

    .line 76
    const v4, 0xfffff

    .line 79
    and-int/2addr p1, v4

    .line 80
    and-int/2addr v4, v0

    .line 81
    invoke-virtual {p0, p1, v4}, Lorg/objectweb/asm/a0;->H(II)I

    .line 84
    move-result p0

    .line 85
    or-int v6, v3, p0

    .line 87
    goto :goto_3

    .line 88
    :cond_9
    and-int/2addr p1, v4

    .line 89
    add-int/2addr p1, v4

    .line 90
    or-int/2addr p1, v8

    .line 91
    invoke-virtual {p0, v10}, Lorg/objectweb/asm/a0;->I(Ljava/lang/String;)I

    .line 94
    move-result p0

    .line 95
    :goto_2
    or-int v6, p1, p0

    .line 97
    goto :goto_3

    .line 98
    :cond_a
    and-int v3, p1, v4

    .line 100
    if-nez v3, :cond_b

    .line 102
    and-int v9, p1, v7

    .line 104
    if-ne v9, v8, :cond_e

    .line 106
    :cond_b
    if-eqz v3, :cond_c

    .line 108
    and-int/2addr p1, v7

    .line 109
    if-eq p1, v8, :cond_c

    .line 111
    add-int/2addr v3, v4

    .line 112
    :cond_c
    if-eqz v5, :cond_d

    .line 114
    and-int p1, v0, v7

    .line 116
    if-eq p1, v8, :cond_d

    .line 118
    add-int/2addr v5, v4

    .line 119
    :cond_d
    invoke-static {v3, v5}, Ljava/lang/Math;->min(II)I

    .line 122
    move-result p1

    .line 123
    or-int/2addr p1, v8

    .line 124
    invoke-virtual {p0, v10}, Lorg/objectweb/asm/a0;->I(Ljava/lang/String;)I

    .line 127
    move-result p0

    .line 128
    goto :goto_2

    .line 129
    :cond_e
    :goto_3
    if-eq v6, v0, :cond_f

    .line 131
    aput v6, p2, p3

    .line 133
    return v2

    .line 134
    :cond_f
    return v1
.end method

.method private n()I
    .locals 2

    .prologue
    .line 1
    iget-short v0, p0, Lorg/objectweb/asm/o;->g:S

    .line 3
    if-lez v0, :cond_0

    .line 5
    iget-object v1, p0, Lorg/objectweb/asm/o;->e:[I

    .line 7
    add-int/lit8 v0, v0, -0x1

    .line 9
    int-to-short v0, v0

    .line 10
    iput-short v0, p0, Lorg/objectweb/asm/o;->g:S

    .line 12
    aget v0, v1, v0

    .line 14
    return v0

    .line 15
    :cond_0
    iget-short v0, p0, Lorg/objectweb/asm/o;->f:S

    .line 17
    add-int/lit8 v0, v0, -0x1

    .line 19
    int-to-short v0, v0

    .line 20
    iput-short v0, p0, Lorg/objectweb/asm/o;->f:S

    .line 22
    neg-int v0, v0

    .line 23
    const/high16 v1, 0x1400000

    .line 25
    or-int/2addr v0, v1

    .line 26
    return v0
.end method

.method private o(I)V
    .locals 2

    .prologue
    .line 1
    iget-short v0, p0, Lorg/objectweb/asm/o;->g:S

    .line 3
    if-lt v0, p1, :cond_0

    .line 5
    sub-int/2addr v0, p1

    .line 6
    int-to-short p1, v0

    .line 7
    iput-short p1, p0, Lorg/objectweb/asm/o;->g:S

    .line 9
    return-void

    .line 10
    :cond_0
    iget-short v1, p0, Lorg/objectweb/asm/o;->f:S

    .line 12
    sub-int/2addr p1, v0

    .line 13
    sub-int/2addr v1, p1

    .line 14
    int-to-short p1, v1

    .line 15
    iput-short p1, p0, Lorg/objectweb/asm/o;->f:S

    .line 17
    const/4 p1, 0x0

    .line 18
    iput-short p1, p0, Lorg/objectweb/asm/o;->g:S

    .line 20
    return-void
.end method

.method private p(Ljava/lang/String;)V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    .line 5
    move-result v0

    .line 6
    const/16 v1, 0x28

    .line 8
    const/4 v2, 0x1

    .line 9
    const/4 v3, 0x2

    .line 10
    if-ne v0, v1, :cond_0

    .line 12
    invoke-static {p1}, Lorg/objectweb/asm/b0;->g(Ljava/lang/String;)I

    .line 15
    move-result p1

    .line 16
    shr-int/2addr p1, v3

    .line 17
    sub-int/2addr p1, v2

    .line 18
    invoke-direct {p0, p1}, Lorg/objectweb/asm/o;->o(I)V

    .line 21
    return-void

    .line 22
    :cond_0
    const/16 p1, 0x4a

    .line 24
    if-eq v0, p1, :cond_2

    .line 26
    const/16 p1, 0x44

    .line 28
    if-ne v0, p1, :cond_1

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-direct {p0, v2}, Lorg/objectweb/asm/o;->o(I)V

    .line 34
    return-void

    .line 35
    :cond_2
    :goto_0
    invoke-direct {p0, v3}, Lorg/objectweb/asm/o;->o(I)V

    .line 38
    return-void
.end method

.method private q(I)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/o;->e:[I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/16 v0, 0xa

    .line 7
    new-array v0, v0, [I

    .line 9
    iput-object v0, p0, Lorg/objectweb/asm/o;->e:[I

    .line 11
    :cond_0
    iget-object v0, p0, Lorg/objectweb/asm/o;->e:[I

    .line 13
    array-length v0, v0

    .line 14
    iget-short v1, p0, Lorg/objectweb/asm/o;->g:S

    .line 16
    if-lt v1, v0, :cond_1

    .line 18
    add-int/lit8 v1, v1, 0x1

    .line 20
    mul-int/lit8 v2, v0, 0x2

    .line 22
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 25
    move-result v1

    .line 26
    new-array v1, v1, [I

    .line 28
    iget-object v2, p0, Lorg/objectweb/asm/o;->e:[I

    .line 30
    const/4 v3, 0x0

    .line 31
    invoke-static {v2, v3, v1, v3, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 34
    iput-object v1, p0, Lorg/objectweb/asm/o;->e:[I

    .line 36
    :cond_1
    iget-object v0, p0, Lorg/objectweb/asm/o;->e:[I

    .line 38
    iget-short v1, p0, Lorg/objectweb/asm/o;->g:S

    .line 40
    add-int/lit8 v2, v1, 0x1

    .line 42
    int-to-short v2, v2

    .line 43
    iput-short v2, p0, Lorg/objectweb/asm/o;->g:S

    .line 45
    aput p1, v0, v1

    .line 47
    iget-short p1, p0, Lorg/objectweb/asm/o;->f:S

    .line 49
    add-int/2addr p1, v2

    .line 50
    int-to-short p1, p1

    .line 51
    iget-object v0, p0, Lorg/objectweb/asm/o;->a:Lorg/objectweb/asm/r;

    .line 53
    iget-short v1, v0, Lorg/objectweb/asm/r;->i:S

    .line 55
    if-le p1, v1, :cond_2

    .line 57
    iput-short p1, v0, Lorg/objectweb/asm/r;->i:S

    .line 59
    :cond_2
    return-void
.end method

.method private r(Lorg/objectweb/asm/a0;Ljava/lang/String;)V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p2, v0}, Ljava/lang/String;->charAt(I)C

    .line 5
    move-result v1

    .line 6
    const/16 v2, 0x28

    .line 8
    if-ne v1, v2, :cond_0

    .line 10
    invoke-static {p2}, Lorg/objectweb/asm/b0;->y(Ljava/lang/String;)I

    .line 13
    move-result v0

    .line 14
    :cond_0
    invoke-static {p1, p2, v0}, Lorg/objectweb/asm/o;->f(Lorg/objectweb/asm/a0;Ljava/lang/String;I)I

    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_2

    .line 20
    invoke-direct {p0, p1}, Lorg/objectweb/asm/o;->q(I)V

    .line 23
    const p2, 0x400004

    .line 26
    if-eq p1, p2, :cond_1

    .line 28
    const p2, 0x400003

    .line 31
    if-ne p1, p2, :cond_2

    .line 33
    :cond_1
    const/high16 p1, 0x400000

    .line 35
    invoke-direct {p0, p1}, Lorg/objectweb/asm/o;->q(I)V

    .line 38
    :cond_2
    return-void
.end method

.method static s(Lorg/objectweb/asm/a0;ILorg/objectweb/asm/d;)V
    .locals 7

    .prologue
    .line 1
    const/high16 v0, -0x4000000

    .line 3
    and-int/2addr v0, p1

    .line 4
    shr-int/lit8 v0, v0, 0x1a

    .line 6
    const/4 v1, 0x7

    .line 7
    const/high16 v2, 0x800000

    .line 9
    const/high16 v3, 0x3c00000

    .line 11
    const v4, 0xfffff

    .line 14
    if-nez v0, :cond_3

    .line 16
    and-int v0, p1, v4

    .line 18
    and-int/2addr p1, v3

    .line 19
    const/high16 v3, 0x400000

    .line 21
    if-eq p1, v3, :cond_2

    .line 23
    if-eq p1, v2, :cond_1

    .line 25
    const/high16 v1, 0xc00000

    .line 27
    if-ne p1, v1, :cond_0

    .line 29
    const/16 p1, 0x8

    .line 31
    invoke-virtual {p2, p1}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p0, v0}, Lorg/objectweb/asm/a0;->T(I)Lorg/objectweb/asm/z;

    .line 38
    move-result-object p0

    .line 39
    iget-wide v0, p0, Lorg/objectweb/asm/z;->f:J

    .line 41
    long-to-int p0, v0

    .line 42
    invoke-virtual {p1, p0}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 45
    return-void

    .line 46
    :cond_0
    new-instance p0, Ljava/lang/AssertionError;

    .line 48
    invoke-direct {p0}, Ljava/lang/AssertionError;-><init>()V

    .line 51
    throw p0

    .line 52
    :cond_1
    invoke-virtual {p2, v1}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p0, v0}, Lorg/objectweb/asm/a0;->T(I)Lorg/objectweb/asm/z;

    .line 59
    move-result-object p2

    .line 60
    iget-object p2, p2, Lorg/objectweb/asm/z;->e:Ljava/lang/String;

    .line 62
    invoke-virtual {p0, p2}, Lorg/objectweb/asm/a0;->e(Ljava/lang/String;)Lorg/objectweb/asm/z;

    .line 65
    move-result-object p0

    .line 66
    iget p0, p0, Lorg/objectweb/asm/z;->a:I

    .line 68
    invoke-virtual {p1, p0}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 71
    return-void

    .line 72
    :cond_2
    invoke-virtual {p2, v0}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 75
    return-void

    .line 76
    :cond_3
    new-instance v5, Ljava/lang/StringBuilder;

    .line 78
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 81
    :goto_0
    add-int/lit8 v6, v0, -0x1

    .line 83
    if-lez v0, :cond_4

    .line 85
    const/16 v0, 0x5b

    .line 87
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 90
    move v0, v6

    .line 91
    goto :goto_0

    .line 92
    :cond_4
    and-int v0, p1, v3

    .line 94
    if-ne v0, v2, :cond_5

    .line 96
    const/16 v0, 0x4c

    .line 98
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 101
    and-int/2addr p1, v4

    .line 102
    invoke-virtual {p0, p1}, Lorg/objectweb/asm/a0;->T(I)Lorg/objectweb/asm/z;

    .line 105
    move-result-object p1

    .line 106
    iget-object p1, p1, Lorg/objectweb/asm/z;->e:Ljava/lang/String;

    .line 108
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    const/16 p1, 0x3b

    .line 113
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 116
    goto :goto_1

    .line 117
    :cond_5
    and-int/2addr p1, v4

    .line 118
    const/4 v0, 0x1

    .line 119
    if-eq p1, v0, :cond_9

    .line 121
    const/4 v0, 0x2

    .line 122
    if-eq p1, v0, :cond_8

    .line 124
    const/4 v0, 0x3

    .line 125
    if-eq p1, v0, :cond_7

    .line 127
    const/4 v0, 0x4

    .line 128
    if-eq p1, v0, :cond_6

    .line 130
    packed-switch p1, :pswitch_data_0

    .line 133
    new-instance p0, Ljava/lang/AssertionError;

    .line 135
    invoke-direct {p0}, Ljava/lang/AssertionError;-><init>()V

    .line 138
    throw p0

    .line 139
    :pswitch_0
    const/16 p1, 0x53

    .line 141
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 144
    goto :goto_1

    .line 145
    :pswitch_1
    const/16 p1, 0x43

    .line 147
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 150
    goto :goto_1

    .line 151
    :pswitch_2
    const/16 p1, 0x42

    .line 153
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 156
    goto :goto_1

    .line 157
    :pswitch_3
    const/16 p1, 0x5a

    .line 159
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 162
    goto :goto_1

    .line 163
    :cond_6
    const/16 p1, 0x4a

    .line 165
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 168
    goto :goto_1

    .line 169
    :cond_7
    const/16 p1, 0x44

    .line 171
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 174
    goto :goto_1

    .line 175
    :cond_8
    const/16 p1, 0x46

    .line 177
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 180
    goto :goto_1

    .line 181
    :cond_9
    const/16 p1, 0x49

    .line 183
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 186
    :goto_1
    invoke-virtual {p2, v1}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 189
    move-result-object p1

    .line 190
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 193
    move-result-object p2

    .line 194
    invoke-virtual {p0, p2}, Lorg/objectweb/asm/a0;->e(Ljava/lang/String;)Lorg/objectweb/asm/z;

    .line 197
    move-result-object p0

    .line 198
    iget p0, p0, Lorg/objectweb/asm/z;->a:I

    .line 200
    invoke-virtual {p1, p0}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 203
    return-void

    .line 130
    nop

    :pswitch_data_0
    .packed-switch 0x9
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private v(II)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/o;->d:[I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/16 v0, 0xa

    .line 7
    new-array v0, v0, [I

    .line 9
    iput-object v0, p0, Lorg/objectweb/asm/o;->d:[I

    .line 11
    :cond_0
    iget-object v0, p0, Lorg/objectweb/asm/o;->d:[I

    .line 13
    array-length v0, v0

    .line 14
    if-lt p1, v0, :cond_1

    .line 16
    add-int/lit8 v1, p1, 0x1

    .line 18
    mul-int/lit8 v2, v0, 0x2

    .line 20
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 23
    move-result v1

    .line 24
    new-array v1, v1, [I

    .line 26
    iget-object v2, p0, Lorg/objectweb/asm/o;->d:[I

    .line 28
    const/4 v3, 0x0

    .line 29
    invoke-static {v2, v3, v1, v3, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 32
    iput-object v1, p0, Lorg/objectweb/asm/o;->d:[I

    .line 34
    :cond_1
    iget-object v0, p0, Lorg/objectweb/asm/o;->d:[I

    .line 36
    aput p2, v0, p1

    .line 38
    return-void
.end method


# virtual methods
.method final a(Lorg/objectweb/asm/t;)V
    .locals 13

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/o;->b:[I

    .line 3
    const/4 v1, 0x0

    .line 4
    move v2, v1

    .line 5
    move v3, v2

    .line 6
    move v4, v3

    .line 7
    :goto_0
    array-length v5, v0

    .line 8
    const/4 v6, 0x2

    .line 9
    const v7, 0x400003

    .line 12
    const v8, 0x400004

    .line 15
    const/4 v9, 0x1

    .line 16
    if-ge v2, v5, :cond_3

    .line 18
    aget v5, v0, v2

    .line 20
    if-eq v5, v8, :cond_1

    .line 22
    if-ne v5, v7, :cond_0

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    move v6, v9

    .line 26
    :cond_1
    :goto_1
    add-int/2addr v2, v6

    .line 27
    const/high16 v6, 0x400000

    .line 29
    if-ne v5, v6, :cond_2

    .line 31
    add-int/lit8 v4, v4, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 36
    add-int/2addr v3, v4

    .line 37
    move v4, v1

    .line 38
    goto :goto_0

    .line 39
    :cond_3
    iget-object v2, p0, Lorg/objectweb/asm/o;->c:[I

    .line 41
    move v4, v1

    .line 42
    move v5, v4

    .line 43
    :goto_2
    array-length v10, v2

    .line 44
    if-ge v4, v10, :cond_6

    .line 46
    aget v10, v2, v4

    .line 48
    if-eq v10, v8, :cond_5

    .line 50
    if-ne v10, v7, :cond_4

    .line 52
    goto :goto_3

    .line 53
    :cond_4
    move v10, v9

    .line 54
    goto :goto_4

    .line 55
    :cond_5
    :goto_3
    move v10, v6

    .line 56
    :goto_4
    add-int/2addr v4, v10

    .line 57
    add-int/lit8 v5, v5, 0x1

    .line 59
    goto :goto_2

    .line 60
    :cond_6
    iget-object v4, p0, Lorg/objectweb/asm/o;->a:Lorg/objectweb/asm/r;

    .line 62
    iget v4, v4, Lorg/objectweb/asm/r;->e:I

    .line 64
    invoke-virtual {p1, v4, v3, v5}, Lorg/objectweb/asm/t;->W(III)I

    .line 67
    const/4 v4, 0x3

    .line 68
    move v10, v1

    .line 69
    :goto_5
    add-int/lit8 v11, v3, -0x1

    .line 71
    if-lez v3, :cond_9

    .line 73
    aget v3, v0, v10

    .line 75
    if-eq v3, v8, :cond_8

    .line 77
    if-ne v3, v7, :cond_7

    .line 79
    goto :goto_6

    .line 80
    :cond_7
    move v12, v9

    .line 81
    goto :goto_7

    .line 82
    :cond_8
    :goto_6
    move v12, v6

    .line 83
    :goto_7
    add-int/2addr v10, v12

    .line 84
    add-int/lit8 v12, v4, 0x1

    .line 86
    invoke-virtual {p1, v4, v3}, Lorg/objectweb/asm/t;->U(II)V

    .line 89
    move v3, v11

    .line 90
    move v4, v12

    .line 91
    goto :goto_5

    .line 92
    :cond_9
    :goto_8
    add-int/lit8 v0, v5, -0x1

    .line 94
    if-lez v5, :cond_c

    .line 96
    aget v3, v2, v1

    .line 98
    if-eq v3, v8, :cond_b

    .line 100
    if-ne v3, v7, :cond_a

    .line 102
    goto :goto_9

    .line 103
    :cond_a
    move v5, v9

    .line 104
    goto :goto_a

    .line 105
    :cond_b
    :goto_9
    move v5, v6

    .line 106
    :goto_a
    add-int/2addr v1, v5

    .line 107
    add-int/lit8 v5, v4, 0x1

    .line 109
    invoke-virtual {p1, v4, v3}, Lorg/objectweb/asm/t;->U(II)V

    .line 112
    move v4, v5

    .line 113
    move v5, v0

    .line 114
    goto :goto_8

    .line 115
    :cond_c
    invoke-virtual {p1}, Lorg/objectweb/asm/t;->V()V

    .line 118
    return-void
.end method

.method final c(Lorg/objectweb/asm/o;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p1, Lorg/objectweb/asm/o;->b:[I

    .line 3
    iput-object v0, p0, Lorg/objectweb/asm/o;->b:[I

    .line 5
    iget-object v0, p1, Lorg/objectweb/asm/o;->c:[I

    .line 7
    iput-object v0, p0, Lorg/objectweb/asm/o;->c:[I

    .line 9
    const/4 v0, 0x0

    .line 10
    iput-short v0, p0, Lorg/objectweb/asm/o;->f:S

    .line 12
    iget-object v0, p1, Lorg/objectweb/asm/o;->d:[I

    .line 14
    iput-object v0, p0, Lorg/objectweb/asm/o;->d:[I

    .line 16
    iget-object v0, p1, Lorg/objectweb/asm/o;->e:[I

    .line 18
    iput-object v0, p0, Lorg/objectweb/asm/o;->e:[I

    .line 20
    iget-short v0, p1, Lorg/objectweb/asm/o;->g:S

    .line 22
    iput-short v0, p0, Lorg/objectweb/asm/o;->g:S

    .line 24
    iget v0, p1, Lorg/objectweb/asm/o;->h:I

    .line 26
    iput v0, p0, Lorg/objectweb/asm/o;->h:I

    .line 28
    iget-object p1, p1, Lorg/objectweb/asm/o;->i:[I

    .line 30
    iput-object p1, p0, Lorg/objectweb/asm/o;->i:[I

    .line 32
    return-void
.end method

.method d(IILorg/objectweb/asm/z;Lorg/objectweb/asm/a0;)V
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p1

    .line 5
    move/from16 v2, p2

    .line 7
    move-object/from16 v3, p3

    .line 9
    move-object/from16 v4, p4

    .line 11
    const v5, 0x400005

    .line 14
    const v6, 0x400002

    .line 17
    const v8, 0x400001

    .line 20
    const v9, 0x400003

    .line 23
    const v10, 0x400004

    .line 26
    const/high16 v11, 0x400000

    .line 28
    packed-switch v1, :pswitch_data_0

    .line 31
    packed-switch v1, :pswitch_data_1

    .line 34
    const/high16 v13, 0x1400000

    .line 36
    const/high16 v14, 0x1000000

    .line 38
    const/high16 v15, 0x3c00000

    .line 40
    const/high16 v16, 0x800000

    .line 42
    const/4 v7, 0x2

    .line 43
    const/high16 v17, 0x100000

    .line 45
    const/4 v12, 0x1

    .line 46
    packed-switch v1, :pswitch_data_2

    .line 49
    const/4 v5, 0x3

    .line 50
    const/16 v13, 0x5b

    .line 52
    const/4 v14, 0x0

    .line 53
    const/4 v15, 0x4

    .line 54
    packed-switch v1, :pswitch_data_3

    .line 57
    packed-switch v1, :pswitch_data_4

    .line 60
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 62
    invoke-direct {v1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 65
    throw v1

    .line 66
    :pswitch_0
    invoke-direct {v0, v2}, Lorg/objectweb/asm/o;->o(I)V

    .line 69
    iget-object v1, v3, Lorg/objectweb/asm/z;->e:Ljava/lang/String;

    .line 71
    invoke-direct {v0, v4, v1}, Lorg/objectweb/asm/o;->r(Lorg/objectweb/asm/a0;Ljava/lang/String;)V

    .line 74
    return-void

    .line 75
    :pswitch_1
    iget-object v1, v3, Lorg/objectweb/asm/z;->e:Ljava/lang/String;

    .line 77
    invoke-direct {v0}, Lorg/objectweb/asm/o;->n()I

    .line 80
    invoke-virtual {v1, v14}, Ljava/lang/String;->charAt(I)C

    .line 83
    move-result v2

    .line 84
    if-ne v2, v13, :cond_0

    .line 86
    invoke-direct {v0, v4, v1}, Lorg/objectweb/asm/o;->r(Lorg/objectweb/asm/a0;Ljava/lang/String;)V

    .line 89
    return-void

    .line 90
    :cond_0
    invoke-virtual {v4, v1}, Lorg/objectweb/asm/a0;->I(Ljava/lang/String;)I

    .line 93
    move-result v1

    .line 94
    or-int v1, v1, v16

    .line 96
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;->q(I)V

    .line 99
    return-void

    .line 100
    :pswitch_2
    iget-object v1, v3, Lorg/objectweb/asm/z;->e:Ljava/lang/String;

    .line 102
    invoke-direct {v0}, Lorg/objectweb/asm/o;->n()I

    .line 105
    invoke-virtual {v1, v14}, Ljava/lang/String;->charAt(I)C

    .line 108
    move-result v2

    .line 109
    if-ne v2, v13, :cond_1

    .line 111
    const-string v2, "["

    .line 113
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 116
    move-result-object v1

    .line 117
    invoke-direct {v0, v4, v1}, Lorg/objectweb/asm/o;->r(Lorg/objectweb/asm/a0;Ljava/lang/String;)V

    .line 120
    return-void

    .line 121
    :cond_1
    const/high16 v2, 0x4800000

    .line 123
    invoke-virtual {v4, v1}, Lorg/objectweb/asm/a0;->I(Ljava/lang/String;)I

    .line 126
    move-result v1

    .line 127
    or-int/2addr v1, v2

    .line 128
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;->q(I)V

    .line 131
    return-void

    .line 132
    :pswitch_3
    invoke-direct {v0}, Lorg/objectweb/asm/o;->n()I

    .line 135
    packed-switch v2, :pswitch_data_5

    .line 138
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 140
    invoke-direct {v1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 143
    throw v1

    .line 144
    :pswitch_4
    const v1, 0x4400004

    .line 147
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;->q(I)V

    .line 150
    return-void

    .line 151
    :pswitch_5
    const v1, 0x4400001

    .line 154
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;->q(I)V

    .line 157
    return-void

    .line 158
    :pswitch_6
    const v1, 0x440000c

    .line 161
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;->q(I)V

    .line 164
    return-void

    .line 165
    :pswitch_7
    const v1, 0x440000a

    .line 168
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;->q(I)V

    .line 171
    return-void

    .line 172
    :pswitch_8
    const v1, 0x4400003

    .line 175
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;->q(I)V

    .line 178
    return-void

    .line 179
    :pswitch_9
    const v1, 0x4400002

    .line 182
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;->q(I)V

    .line 185
    return-void

    .line 186
    :pswitch_a
    const v1, 0x440000b

    .line 189
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;->q(I)V

    .line 192
    return-void

    .line 193
    :pswitch_b
    const v1, 0x4400009

    .line 196
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;->q(I)V

    .line 199
    return-void

    .line 200
    :pswitch_c
    iget-object v1, v3, Lorg/objectweb/asm/z;->e:Ljava/lang/String;

    .line 202
    invoke-virtual {v4, v1, v2}, Lorg/objectweb/asm/a0;->K(Ljava/lang/String;I)I

    .line 205
    move-result v1

    .line 206
    const/high16 v2, 0xc00000

    .line 208
    or-int/2addr v1, v2

    .line 209
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;->q(I)V

    .line 212
    return-void

    .line 213
    :pswitch_d
    iget-object v1, v3, Lorg/objectweb/asm/z;->e:Ljava/lang/String;

    .line 215
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;->p(Ljava/lang/String;)V

    .line 218
    iget-object v1, v3, Lorg/objectweb/asm/z;->e:Ljava/lang/String;

    .line 220
    invoke-direct {v0, v4, v1}, Lorg/objectweb/asm/o;->r(Lorg/objectweb/asm/a0;Ljava/lang/String;)V

    .line 223
    return-void

    .line 224
    :pswitch_e
    iget-object v2, v3, Lorg/objectweb/asm/z;->e:Ljava/lang/String;

    .line 226
    invoke-direct {v0, v2}, Lorg/objectweb/asm/o;->p(Ljava/lang/String;)V

    .line 229
    const/16 v2, 0xb8

    .line 231
    if-eq v1, v2, :cond_2

    .line 233
    invoke-direct {v0}, Lorg/objectweb/asm/o;->n()I

    .line 236
    move-result v2

    .line 237
    const/16 v5, 0xb7

    .line 239
    if-ne v1, v5, :cond_2

    .line 241
    iget-object v1, v3, Lorg/objectweb/asm/z;->d:Ljava/lang/String;

    .line 243
    invoke-virtual {v1, v14}, Ljava/lang/String;->charAt(I)C

    .line 246
    move-result v1

    .line 247
    const/16 v5, 0x3c

    .line 249
    if-ne v1, v5, :cond_2

    .line 251
    invoke-direct {v0, v2}, Lorg/objectweb/asm/o;->b(I)V

    .line 254
    :cond_2
    iget-object v1, v3, Lorg/objectweb/asm/z;->e:Ljava/lang/String;

    .line 256
    invoke-direct {v0, v4, v1}, Lorg/objectweb/asm/o;->r(Lorg/objectweb/asm/a0;Ljava/lang/String;)V

    .line 259
    return-void

    .line 260
    :pswitch_f
    iget-object v1, v3, Lorg/objectweb/asm/z;->e:Ljava/lang/String;

    .line 262
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;->p(Ljava/lang/String;)V

    .line 265
    invoke-direct {v0}, Lorg/objectweb/asm/o;->n()I

    .line 268
    return-void

    .line 269
    :pswitch_10
    invoke-direct {v0, v12}, Lorg/objectweb/asm/o;->o(I)V

    .line 272
    iget-object v1, v3, Lorg/objectweb/asm/z;->e:Ljava/lang/String;

    .line 274
    invoke-direct {v0, v4, v1}, Lorg/objectweb/asm/o;->r(Lorg/objectweb/asm/a0;Ljava/lang/String;)V

    .line 277
    return-void

    .line 278
    :pswitch_11
    iget-object v1, v3, Lorg/objectweb/asm/z;->e:Ljava/lang/String;

    .line 280
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;->p(Ljava/lang/String;)V

    .line 283
    return-void

    .line 284
    :pswitch_12
    iget-object v1, v3, Lorg/objectweb/asm/z;->e:Ljava/lang/String;

    .line 286
    invoke-direct {v0, v4, v1}, Lorg/objectweb/asm/o;->r(Lorg/objectweb/asm/a0;Ljava/lang/String;)V

    .line 289
    return-void

    .line 290
    :pswitch_13
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 292
    const-string v2, "JSR/RET are not supported with computeFrames option"

    .line 294
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 297
    throw v1

    .line 298
    :pswitch_14
    invoke-direct {v0, v15}, Lorg/objectweb/asm/o;->o(I)V

    .line 301
    invoke-direct {v0, v8}, Lorg/objectweb/asm/o;->q(I)V

    .line 304
    return-void

    .line 305
    :pswitch_15
    invoke-direct {v0, v12}, Lorg/objectweb/asm/o;->o(I)V

    .line 308
    invoke-direct {v0, v8}, Lorg/objectweb/asm/o;->q(I)V

    .line 311
    return-void

    .line 312
    :pswitch_16
    invoke-direct {v0, v12}, Lorg/objectweb/asm/o;->o(I)V

    .line 315
    invoke-direct {v0, v9}, Lorg/objectweb/asm/o;->q(I)V

    .line 318
    invoke-direct {v0, v11}, Lorg/objectweb/asm/o;->q(I)V

    .line 321
    return-void

    .line 322
    :pswitch_17
    invoke-direct {v0, v12}, Lorg/objectweb/asm/o;->o(I)V

    .line 325
    invoke-direct {v0, v6}, Lorg/objectweb/asm/o;->q(I)V

    .line 328
    return-void

    .line 329
    :pswitch_18
    invoke-direct {v0, v12}, Lorg/objectweb/asm/o;->o(I)V

    .line 332
    invoke-direct {v0, v10}, Lorg/objectweb/asm/o;->q(I)V

    .line 335
    invoke-direct {v0, v11}, Lorg/objectweb/asm/o;->q(I)V

    .line 338
    return-void

    .line 339
    :pswitch_19
    invoke-direct {v0, v2, v8}, Lorg/objectweb/asm/o;->v(II)V

    .line 342
    return-void

    .line 343
    :pswitch_1a
    invoke-direct {v0, v5}, Lorg/objectweb/asm/o;->o(I)V

    .line 346
    invoke-direct {v0, v10}, Lorg/objectweb/asm/o;->q(I)V

    .line 349
    invoke-direct {v0, v11}, Lorg/objectweb/asm/o;->q(I)V

    .line 352
    return-void

    .line 353
    :pswitch_1b
    invoke-direct {v0, v15}, Lorg/objectweb/asm/o;->o(I)V

    .line 356
    invoke-direct {v0, v9}, Lorg/objectweb/asm/o;->q(I)V

    .line 359
    invoke-direct {v0, v11}, Lorg/objectweb/asm/o;->q(I)V

    .line 362
    return-void

    .line 363
    :pswitch_1c
    invoke-direct {v0, v15}, Lorg/objectweb/asm/o;->o(I)V

    .line 366
    invoke-direct {v0, v10}, Lorg/objectweb/asm/o;->q(I)V

    .line 369
    invoke-direct {v0, v11}, Lorg/objectweb/asm/o;->q(I)V

    .line 372
    return-void

    .line 373
    :pswitch_1d
    invoke-direct {v0}, Lorg/objectweb/asm/o;->n()I

    .line 376
    move-result v1

    .line 377
    invoke-direct {v0}, Lorg/objectweb/asm/o;->n()I

    .line 380
    move-result v2

    .line 381
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;->q(I)V

    .line 384
    invoke-direct {v0, v2}, Lorg/objectweb/asm/o;->q(I)V

    .line 387
    return-void

    .line 388
    :pswitch_1e
    invoke-direct {v0}, Lorg/objectweb/asm/o;->n()I

    .line 391
    move-result v1

    .line 392
    invoke-direct {v0}, Lorg/objectweb/asm/o;->n()I

    .line 395
    move-result v2

    .line 396
    invoke-direct {v0}, Lorg/objectweb/asm/o;->n()I

    .line 399
    move-result v3

    .line 400
    invoke-direct {v0}, Lorg/objectweb/asm/o;->n()I

    .line 403
    move-result v4

    .line 404
    invoke-direct {v0, v2}, Lorg/objectweb/asm/o;->q(I)V

    .line 407
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;->q(I)V

    .line 410
    invoke-direct {v0, v4}, Lorg/objectweb/asm/o;->q(I)V

    .line 413
    invoke-direct {v0, v3}, Lorg/objectweb/asm/o;->q(I)V

    .line 416
    invoke-direct {v0, v2}, Lorg/objectweb/asm/o;->q(I)V

    .line 419
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;->q(I)V

    .line 422
    return-void

    .line 423
    :pswitch_1f
    invoke-direct {v0}, Lorg/objectweb/asm/o;->n()I

    .line 426
    move-result v1

    .line 427
    invoke-direct {v0}, Lorg/objectweb/asm/o;->n()I

    .line 430
    move-result v2

    .line 431
    invoke-direct {v0}, Lorg/objectweb/asm/o;->n()I

    .line 434
    move-result v3

    .line 435
    invoke-direct {v0, v2}, Lorg/objectweb/asm/o;->q(I)V

    .line 438
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;->q(I)V

    .line 441
    invoke-direct {v0, v3}, Lorg/objectweb/asm/o;->q(I)V

    .line 444
    invoke-direct {v0, v2}, Lorg/objectweb/asm/o;->q(I)V

    .line 447
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;->q(I)V

    .line 450
    return-void

    .line 451
    :pswitch_20
    invoke-direct {v0}, Lorg/objectweb/asm/o;->n()I

    .line 454
    move-result v1

    .line 455
    invoke-direct {v0}, Lorg/objectweb/asm/o;->n()I

    .line 458
    move-result v2

    .line 459
    invoke-direct {v0, v2}, Lorg/objectweb/asm/o;->q(I)V

    .line 462
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;->q(I)V

    .line 465
    invoke-direct {v0, v2}, Lorg/objectweb/asm/o;->q(I)V

    .line 468
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;->q(I)V

    .line 471
    return-void

    .line 472
    :pswitch_21
    invoke-direct {v0}, Lorg/objectweb/asm/o;->n()I

    .line 475
    move-result v1

    .line 476
    invoke-direct {v0}, Lorg/objectweb/asm/o;->n()I

    .line 479
    move-result v2

    .line 480
    invoke-direct {v0}, Lorg/objectweb/asm/o;->n()I

    .line 483
    move-result v3

    .line 484
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;->q(I)V

    .line 487
    invoke-direct {v0, v3}, Lorg/objectweb/asm/o;->q(I)V

    .line 490
    invoke-direct {v0, v2}, Lorg/objectweb/asm/o;->q(I)V

    .line 493
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;->q(I)V

    .line 496
    return-void

    .line 497
    :pswitch_22
    invoke-direct {v0}, Lorg/objectweb/asm/o;->n()I

    .line 500
    move-result v1

    .line 501
    invoke-direct {v0}, Lorg/objectweb/asm/o;->n()I

    .line 504
    move-result v2

    .line 505
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;->q(I)V

    .line 508
    invoke-direct {v0, v2}, Lorg/objectweb/asm/o;->q(I)V

    .line 511
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;->q(I)V

    .line 514
    return-void

    .line 515
    :pswitch_23
    invoke-direct {v0}, Lorg/objectweb/asm/o;->n()I

    .line 518
    move-result v1

    .line 519
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;->q(I)V

    .line 522
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;->q(I)V

    .line 525
    return-void

    .line 526
    :pswitch_24
    invoke-direct {v0, v7}, Lorg/objectweb/asm/o;->o(I)V

    .line 529
    return-void

    .line 530
    :pswitch_25
    invoke-direct {v0, v12}, Lorg/objectweb/asm/o;->o(I)V

    .line 533
    return-void

    .line 534
    :pswitch_26
    invoke-direct {v0, v15}, Lorg/objectweb/asm/o;->o(I)V

    .line 537
    return-void

    .line 538
    :pswitch_27
    invoke-direct {v0, v5}, Lorg/objectweb/asm/o;->o(I)V

    .line 541
    return-void

    .line 542
    :pswitch_28
    invoke-direct {v0, v12}, Lorg/objectweb/asm/o;->o(I)V

    .line 545
    invoke-direct {v0}, Lorg/objectweb/asm/o;->n()I

    .line 548
    move-result v1

    .line 549
    invoke-direct {v0, v2, v1}, Lorg/objectweb/asm/o;->v(II)V

    .line 552
    add-int/lit8 v1, v2, 0x1

    .line 554
    invoke-direct {v0, v1, v11}, Lorg/objectweb/asm/o;->v(II)V

    .line 557
    if-lez v2, :cond_a

    .line 559
    add-int/lit8 v1, v2, -0x1

    .line 561
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;->k(I)I

    .line 564
    move-result v2

    .line 565
    if-eq v2, v10, :cond_5

    .line 567
    if-ne v2, v9, :cond_3

    .line 569
    goto :goto_0

    .line 570
    :cond_3
    and-int v3, v2, v15

    .line 572
    if-eq v3, v14, :cond_4

    .line 574
    if-ne v3, v13, :cond_a

    .line 576
    :cond_4
    or-int v2, v2, v17

    .line 578
    invoke-direct {v0, v1, v2}, Lorg/objectweb/asm/o;->v(II)V

    .line 581
    return-void

    .line 582
    :cond_5
    :goto_0
    invoke-direct {v0, v1, v11}, Lorg/objectweb/asm/o;->v(II)V

    .line 585
    return-void

    .line 586
    :pswitch_29
    invoke-direct {v0}, Lorg/objectweb/asm/o;->n()I

    .line 589
    move-result v1

    .line 590
    invoke-direct {v0, v2, v1}, Lorg/objectweb/asm/o;->v(II)V

    .line 593
    if-lez v2, :cond_a

    .line 595
    add-int/lit8 v1, v2, -0x1

    .line 597
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;->k(I)I

    .line 600
    move-result v2

    .line 601
    if-eq v2, v10, :cond_8

    .line 603
    if-ne v2, v9, :cond_6

    .line 605
    goto :goto_1

    .line 606
    :cond_6
    and-int v3, v2, v15

    .line 608
    if-eq v3, v14, :cond_7

    .line 610
    if-ne v3, v13, :cond_a

    .line 612
    :cond_7
    or-int v2, v2, v17

    .line 614
    invoke-direct {v0, v1, v2}, Lorg/objectweb/asm/o;->v(II)V

    .line 617
    return-void

    .line 618
    :cond_8
    :goto_1
    invoke-direct {v0, v1, v11}, Lorg/objectweb/asm/o;->v(II)V

    .line 621
    return-void

    .line 622
    :pswitch_2a
    invoke-direct {v0, v12}, Lorg/objectweb/asm/o;->o(I)V

    .line 625
    invoke-direct {v0}, Lorg/objectweb/asm/o;->n()I

    .line 628
    move-result v1

    .line 629
    if-ne v1, v5, :cond_9

    .line 631
    goto :goto_2

    .line 632
    :cond_9
    const/high16 v2, -0x4000000

    .line 634
    add-int/2addr v1, v2

    .line 635
    :goto_2
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;->q(I)V

    .line 638
    return-void

    .line 639
    :pswitch_2b
    invoke-direct {v0, v7}, Lorg/objectweb/asm/o;->o(I)V

    .line 642
    invoke-direct {v0, v9}, Lorg/objectweb/asm/o;->q(I)V

    .line 645
    invoke-direct {v0, v11}, Lorg/objectweb/asm/o;->q(I)V

    .line 648
    return-void

    .line 649
    :pswitch_2c
    invoke-direct {v0, v7}, Lorg/objectweb/asm/o;->o(I)V

    .line 652
    invoke-direct {v0, v6}, Lorg/objectweb/asm/o;->q(I)V

    .line 655
    return-void

    .line 656
    :pswitch_2d
    invoke-direct {v0, v7}, Lorg/objectweb/asm/o;->o(I)V

    .line 659
    invoke-direct {v0, v10}, Lorg/objectweb/asm/o;->q(I)V

    .line 662
    invoke-direct {v0, v11}, Lorg/objectweb/asm/o;->q(I)V

    .line 665
    return-void

    .line 666
    :pswitch_2e
    invoke-direct {v0, v7}, Lorg/objectweb/asm/o;->o(I)V

    .line 669
    invoke-direct {v0, v8}, Lorg/objectweb/asm/o;->q(I)V

    .line 672
    return-void

    .line 673
    :pswitch_2f
    invoke-direct {v0, v2}, Lorg/objectweb/asm/o;->k(I)I

    .line 676
    move-result v1

    .line 677
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;->q(I)V

    .line 680
    return-void

    .line 681
    :pswitch_30
    const/high16 v16, 0x800000

    .line 683
    iget v1, v3, Lorg/objectweb/asm/z;->b:I

    .line 685
    packed-switch v1, :pswitch_data_6

    .line 688
    packed-switch v1, :pswitch_data_7

    .line 691
    new-instance v1, Ljava/lang/AssertionError;

    .line 693
    invoke-direct {v1}, Ljava/lang/AssertionError;-><init>()V

    .line 696
    throw v1

    .line 697
    :pswitch_31
    iget-object v1, v3, Lorg/objectweb/asm/z;->e:Ljava/lang/String;

    .line 699
    invoke-direct {v0, v4, v1}, Lorg/objectweb/asm/o;->r(Lorg/objectweb/asm/a0;Ljava/lang/String;)V

    .line 702
    return-void

    .line 703
    :pswitch_32
    const-string v1, "java/lang/invoke/MethodType"

    .line 705
    invoke-virtual {v4, v1}, Lorg/objectweb/asm/a0;->I(Ljava/lang/String;)I

    .line 708
    move-result v1

    .line 709
    or-int v1, v1, v16

    .line 711
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;->q(I)V

    .line 714
    return-void

    .line 715
    :pswitch_33
    const-string v1, "java/lang/invoke/MethodHandle"

    .line 717
    invoke-virtual {v4, v1}, Lorg/objectweb/asm/a0;->I(Ljava/lang/String;)I

    .line 720
    move-result v1

    .line 721
    or-int v1, v1, v16

    .line 723
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;->q(I)V

    .line 726
    return-void

    .line 727
    :pswitch_34
    const-string v1, "java/lang/String"

    .line 729
    invoke-virtual {v4, v1}, Lorg/objectweb/asm/a0;->I(Ljava/lang/String;)I

    .line 732
    move-result v1

    .line 733
    or-int v1, v1, v16

    .line 735
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;->q(I)V

    .line 738
    return-void

    .line 739
    :pswitch_35
    const-string v1, "java/lang/Class"

    .line 741
    invoke-virtual {v4, v1}, Lorg/objectweb/asm/a0;->I(Ljava/lang/String;)I

    .line 744
    move-result v1

    .line 745
    or-int v1, v1, v16

    .line 747
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;->q(I)V

    .line 750
    return-void

    .line 751
    :pswitch_36
    invoke-direct {v0, v9}, Lorg/objectweb/asm/o;->q(I)V

    .line 754
    invoke-direct {v0, v11}, Lorg/objectweb/asm/o;->q(I)V

    .line 757
    return-void

    .line 758
    :pswitch_37
    invoke-direct {v0, v10}, Lorg/objectweb/asm/o;->q(I)V

    .line 761
    invoke-direct {v0, v11}, Lorg/objectweb/asm/o;->q(I)V

    .line 764
    return-void

    .line 765
    :pswitch_38
    invoke-direct {v0, v6}, Lorg/objectweb/asm/o;->q(I)V

    .line 768
    return-void

    .line 769
    :pswitch_39
    invoke-direct {v0, v8}, Lorg/objectweb/asm/o;->q(I)V

    .line 772
    return-void

    .line 773
    :pswitch_3a
    invoke-direct {v0, v9}, Lorg/objectweb/asm/o;->q(I)V

    .line 776
    invoke-direct {v0, v11}, Lorg/objectweb/asm/o;->q(I)V

    .line 779
    return-void

    .line 780
    :pswitch_3b
    invoke-direct {v0, v6}, Lorg/objectweb/asm/o;->q(I)V

    .line 783
    return-void

    .line 784
    :pswitch_3c
    invoke-direct {v0, v10}, Lorg/objectweb/asm/o;->q(I)V

    .line 787
    invoke-direct {v0, v11}, Lorg/objectweb/asm/o;->q(I)V

    .line 790
    return-void

    .line 791
    :pswitch_3d
    invoke-direct {v0, v8}, Lorg/objectweb/asm/o;->q(I)V

    .line 794
    return-void

    .line 795
    :pswitch_3e
    invoke-direct {v0, v5}, Lorg/objectweb/asm/o;->q(I)V

    .line 798
    :cond_a
    :pswitch_3f
    return-void

    .line 28
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3d
        :pswitch_3d
        :pswitch_3d
        :pswitch_3d
        :pswitch_3d
        :pswitch_3d
        :pswitch_3c
        :pswitch_3c
        :pswitch_3b
        :pswitch_3b
        :pswitch_3b
        :pswitch_3a
        :pswitch_3a
        :pswitch_3d
        :pswitch_3d
        :pswitch_30
    .end packed-switch

    .line 31
    :pswitch_data_1
    .packed-switch 0x15
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_2f
    .end packed-switch

    .line 46
    :pswitch_data_2
    .packed-switch 0x2e
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_2e
        :pswitch_2e
        :pswitch_2e
        :pswitch_29
        :pswitch_28
        :pswitch_29
        :pswitch_28
        :pswitch_29
    .end packed-switch

    .line 54
    :pswitch_data_3
    .packed-switch 0x4f
        :pswitch_27
        :pswitch_26
        :pswitch_27
        :pswitch_26
        :pswitch_27
        :pswitch_27
        :pswitch_27
        :pswitch_27
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_2e
        :pswitch_1c
        :pswitch_2c
        :pswitch_1b
        :pswitch_2e
        :pswitch_1c
        :pswitch_2c
        :pswitch_1b
        :pswitch_2e
        :pswitch_1c
        :pswitch_2c
        :pswitch_1b
        :pswitch_2e
        :pswitch_1c
        :pswitch_2c
        :pswitch_1b
        :pswitch_2e
        :pswitch_1c
        :pswitch_2c
        :pswitch_1b
        :pswitch_3f
        :pswitch_3f
        :pswitch_3f
        :pswitch_3f
        :pswitch_2e
        :pswitch_1a
        :pswitch_2e
        :pswitch_1a
        :pswitch_2e
        :pswitch_1a
        :pswitch_2e
        :pswitch_1c
        :pswitch_2e
        :pswitch_1c
        :pswitch_2e
        :pswitch_1c
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_2e
        :pswitch_2c
        :pswitch_2b
        :pswitch_15
        :pswitch_18
        :pswitch_16
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_3f
        :pswitch_3f
        :pswitch_3f
        :pswitch_14
        :pswitch_2e
        :pswitch_2e
        :pswitch_14
        :pswitch_14
        :pswitch_25
        :pswitch_25
        :pswitch_25
        :pswitch_25
        :pswitch_25
        :pswitch_25
        :pswitch_24
        :pswitch_24
        :pswitch_24
        :pswitch_24
        :pswitch_24
        :pswitch_24
        :pswitch_24
        :pswitch_24
        :pswitch_3f
        :pswitch_13
        :pswitch_13
        :pswitch_25
        :pswitch_25
        :pswitch_25
        :pswitch_24
        :pswitch_25
        :pswitch_24
        :pswitch_25
        :pswitch_3f
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_e
        :pswitch_e
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_3
        :pswitch_2
        :pswitch_15
        :pswitch_25
        :pswitch_1
        :pswitch_15
        :pswitch_25
        :pswitch_25
    .end packed-switch

    .line 57
    :pswitch_data_4
    .packed-switch 0xc5
        :pswitch_0
        :pswitch_25
        :pswitch_25
    .end packed-switch

    .line 135
    :pswitch_data_5
    .packed-switch 0x4
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
    .end packed-switch

    .line 685
    :pswitch_data_6
    .packed-switch 0x3
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
    .end packed-switch

    .line 688
    :pswitch_data_7
    .packed-switch 0xf
        :pswitch_33
        :pswitch_32
        :pswitch_31
    .end packed-switch
.end method

.method final j()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/o;->c:[I

    .line 3
    array-length v0, v0

    .line 4
    return v0
.end method

.method final m(Lorg/objectweb/asm/a0;Lorg/objectweb/asm/o;I)Z
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/o;->b:[I

    .line 3
    array-length v0, v0

    .line 4
    iget-object v1, p0, Lorg/objectweb/asm/o;->c:[I

    .line 6
    array-length v1, v1

    .line 7
    iget-object v2, p2, Lorg/objectweb/asm/o;->b:[I

    .line 9
    const/4 v3, 0x1

    .line 10
    const/4 v4, 0x0

    .line 11
    if-nez v2, :cond_0

    .line 13
    new-array v2, v0, [I

    .line 15
    iput-object v2, p2, Lorg/objectweb/asm/o;->b:[I

    .line 17
    move v2, v3

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v2, v4

    .line 20
    :goto_0
    move v5, v4

    .line 21
    :goto_1
    if-ge v5, v0, :cond_4

    .line 23
    iget-object v6, p0, Lorg/objectweb/asm/o;->d:[I

    .line 25
    if-eqz v6, :cond_2

    .line 27
    array-length v7, v6

    .line 28
    if-ge v5, v7, :cond_2

    .line 30
    aget v6, v6, v5

    .line 32
    if-nez v6, :cond_1

    .line 34
    iget-object v6, p0, Lorg/objectweb/asm/o;->b:[I

    .line 36
    aget v6, v6, v5

    .line 38
    goto :goto_2

    .line 39
    :cond_1
    invoke-direct {p0, v6, v1}, Lorg/objectweb/asm/o;->h(II)I

    .line 42
    move-result v6

    .line 43
    goto :goto_2

    .line 44
    :cond_2
    iget-object v6, p0, Lorg/objectweb/asm/o;->b:[I

    .line 46
    aget v6, v6, v5

    .line 48
    :goto_2
    iget-object v7, p0, Lorg/objectweb/asm/o;->i:[I

    .line 50
    if-eqz v7, :cond_3

    .line 52
    invoke-direct {p0, p1, v6}, Lorg/objectweb/asm/o;->i(Lorg/objectweb/asm/a0;I)I

    .line 55
    move-result v6

    .line 56
    :cond_3
    iget-object v7, p2, Lorg/objectweb/asm/o;->b:[I

    .line 58
    invoke-static {p1, v6, v7, v5}, Lorg/objectweb/asm/o;->l(Lorg/objectweb/asm/a0;I[II)Z

    .line 61
    move-result v6

    .line 62
    or-int/2addr v2, v6

    .line 63
    add-int/lit8 v5, v5, 0x1

    .line 65
    goto :goto_1

    .line 66
    :cond_4
    if-lez p3, :cond_7

    .line 68
    move v1, v4

    .line 69
    :goto_3
    if-ge v1, v0, :cond_5

    .line 71
    iget-object v5, p0, Lorg/objectweb/asm/o;->b:[I

    .line 73
    aget v5, v5, v1

    .line 75
    iget-object v6, p2, Lorg/objectweb/asm/o;->b:[I

    .line 77
    invoke-static {p1, v5, v6, v1}, Lorg/objectweb/asm/o;->l(Lorg/objectweb/asm/a0;I[II)Z

    .line 80
    move-result v5

    .line 81
    or-int/2addr v2, v5

    .line 82
    add-int/lit8 v1, v1, 0x1

    .line 84
    goto :goto_3

    .line 85
    :cond_5
    iget-object v0, p2, Lorg/objectweb/asm/o;->c:[I

    .line 87
    if-nez v0, :cond_6

    .line 89
    new-array v0, v3, [I

    .line 91
    iput-object v0, p2, Lorg/objectweb/asm/o;->c:[I

    .line 93
    goto :goto_4

    .line 94
    :cond_6
    move v3, v2

    .line 95
    :goto_4
    iget-object p2, p2, Lorg/objectweb/asm/o;->c:[I

    .line 97
    invoke-static {p1, p3, p2, v4}, Lorg/objectweb/asm/o;->l(Lorg/objectweb/asm/a0;I[II)Z

    .line 100
    move-result p1

    .line 101
    or-int/2addr p1, v3

    .line 102
    return p1

    .line 103
    :cond_7
    iget-object p3, p0, Lorg/objectweb/asm/o;->c:[I

    .line 105
    array-length p3, p3

    .line 106
    iget-short v0, p0, Lorg/objectweb/asm/o;->f:S

    .line 108
    add-int/2addr p3, v0

    .line 109
    iget-object v0, p2, Lorg/objectweb/asm/o;->c:[I

    .line 111
    if-nez v0, :cond_8

    .line 113
    iget-short v0, p0, Lorg/objectweb/asm/o;->g:S

    .line 115
    add-int/2addr v0, p3

    .line 116
    new-array v0, v0, [I

    .line 118
    iput-object v0, p2, Lorg/objectweb/asm/o;->c:[I

    .line 120
    goto :goto_5

    .line 121
    :cond_8
    move v3, v2

    .line 122
    :goto_5
    move v0, v4

    .line 123
    :goto_6
    if-ge v0, p3, :cond_a

    .line 125
    iget-object v2, p0, Lorg/objectweb/asm/o;->c:[I

    .line 127
    aget v2, v2, v0

    .line 129
    iget-object v5, p0, Lorg/objectweb/asm/o;->i:[I

    .line 131
    if-eqz v5, :cond_9

    .line 133
    invoke-direct {p0, p1, v2}, Lorg/objectweb/asm/o;->i(Lorg/objectweb/asm/a0;I)I

    .line 136
    move-result v2

    .line 137
    :cond_9
    iget-object v5, p2, Lorg/objectweb/asm/o;->c:[I

    .line 139
    invoke-static {p1, v2, v5, v0}, Lorg/objectweb/asm/o;->l(Lorg/objectweb/asm/a0;I[II)Z

    .line 142
    move-result v2

    .line 143
    or-int/2addr v3, v2

    .line 144
    add-int/lit8 v0, v0, 0x1

    .line 146
    goto :goto_6

    .line 147
    :cond_a
    :goto_7
    iget-short v0, p0, Lorg/objectweb/asm/o;->g:S

    .line 149
    if-ge v4, v0, :cond_c

    .line 151
    iget-object v0, p0, Lorg/objectweb/asm/o;->e:[I

    .line 153
    aget v0, v0, v4

    .line 155
    invoke-direct {p0, v0, v1}, Lorg/objectweb/asm/o;->h(II)I

    .line 158
    move-result v0

    .line 159
    iget-object v2, p0, Lorg/objectweb/asm/o;->i:[I

    .line 161
    if-eqz v2, :cond_b

    .line 163
    invoke-direct {p0, p1, v0}, Lorg/objectweb/asm/o;->i(Lorg/objectweb/asm/a0;I)I

    .line 166
    move-result v0

    .line 167
    :cond_b
    iget-object v2, p2, Lorg/objectweb/asm/o;->c:[I

    .line 169
    add-int v5, p3, v4

    .line 171
    invoke-static {p1, v0, v2, v5}, Lorg/objectweb/asm/o;->l(Lorg/objectweb/asm/a0;I[II)Z

    .line 174
    move-result v0

    .line 175
    or-int/2addr v3, v0

    .line 176
    add-int/lit8 v4, v4, 0x1

    .line 178
    goto :goto_7

    .line 179
    :cond_c
    return v3
.end method

.method final t(Lorg/objectweb/asm/a0;I[Ljava/lang/Object;I[Ljava/lang/Object;)V
    .locals 7

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    move v2, v1

    .line 4
    :goto_0
    const/high16 v3, 0x400000

    .line 6
    if-ge v1, p2, :cond_2

    .line 8
    iget-object v4, p0, Lorg/objectweb/asm/o;->b:[I

    .line 10
    add-int/lit8 v5, v2, 0x1

    .line 12
    aget-object v6, p3, v1

    .line 14
    invoke-static {p1, v6}, Lorg/objectweb/asm/o;->e(Lorg/objectweb/asm/a0;Ljava/lang/Object;)I

    .line 17
    move-result v6

    .line 18
    aput v6, v4, v2

    .line 20
    aget-object v4, p3, v1

    .line 22
    sget-object v6, Lorg/objectweb/asm/w;->D0:Ljava/lang/Integer;

    .line 24
    if-eq v4, v6, :cond_1

    .line 26
    sget-object v6, Lorg/objectweb/asm/w;->C0:Ljava/lang/Integer;

    .line 28
    if-ne v4, v6, :cond_0

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    move v2, v5

    .line 32
    goto :goto_2

    .line 33
    :cond_1
    :goto_1
    iget-object v4, p0, Lorg/objectweb/asm/o;->b:[I

    .line 35
    add-int/lit8 v2, v2, 0x2

    .line 37
    aput v3, v4, v5

    .line 39
    :goto_2
    add-int/lit8 v1, v1, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_2
    :goto_3
    iget-object p2, p0, Lorg/objectweb/asm/o;->b:[I

    .line 44
    array-length p3, p2

    .line 45
    if-ge v2, p3, :cond_3

    .line 47
    add-int/lit8 p3, v2, 0x1

    .line 49
    aput v3, p2, v2

    .line 51
    move v2, p3

    .line 52
    goto :goto_3

    .line 53
    :cond_3
    move p2, v0

    .line 54
    move p3, p2

    .line 55
    :goto_4
    if-ge p2, p4, :cond_6

    .line 57
    aget-object v1, p5, p2

    .line 59
    sget-object v2, Lorg/objectweb/asm/w;->D0:Ljava/lang/Integer;

    .line 61
    if-eq v1, v2, :cond_4

    .line 63
    sget-object v2, Lorg/objectweb/asm/w;->C0:Ljava/lang/Integer;

    .line 65
    if-ne v1, v2, :cond_5

    .line 67
    :cond_4
    add-int/lit8 p3, p3, 0x1

    .line 69
    :cond_5
    add-int/lit8 p2, p2, 0x1

    .line 71
    goto :goto_4

    .line 72
    :cond_6
    add-int/2addr p3, p4

    .line 73
    new-array p2, p3, [I

    .line 75
    iput-object p2, p0, Lorg/objectweb/asm/o;->c:[I

    .line 77
    move p2, v0

    .line 78
    move p3, p2

    .line 79
    :goto_5
    if-ge p2, p4, :cond_9

    .line 81
    iget-object v1, p0, Lorg/objectweb/asm/o;->c:[I

    .line 83
    add-int/lit8 v2, p3, 0x1

    .line 85
    aget-object v4, p5, p2

    .line 87
    invoke-static {p1, v4}, Lorg/objectweb/asm/o;->e(Lorg/objectweb/asm/a0;Ljava/lang/Object;)I

    .line 90
    move-result v4

    .line 91
    aput v4, v1, p3

    .line 93
    aget-object v1, p5, p2

    .line 95
    sget-object v4, Lorg/objectweb/asm/w;->D0:Ljava/lang/Integer;

    .line 97
    if-eq v1, v4, :cond_8

    .line 99
    sget-object v4, Lorg/objectweb/asm/w;->C0:Ljava/lang/Integer;

    .line 101
    if-ne v1, v4, :cond_7

    .line 103
    goto :goto_6

    .line 104
    :cond_7
    move p3, v2

    .line 105
    goto :goto_7

    .line 106
    :cond_8
    :goto_6
    iget-object v1, p0, Lorg/objectweb/asm/o;->c:[I

    .line 108
    add-int/lit8 p3, p3, 0x2

    .line 110
    aput v3, v1, v2

    .line 112
    :goto_7
    add-int/lit8 p2, p2, 0x1

    .line 114
    goto :goto_5

    .line 115
    :cond_9
    iput-short v0, p0, Lorg/objectweb/asm/o;->g:S

    .line 117
    iput v0, p0, Lorg/objectweb/asm/o;->h:I

    .line 119
    return-void
.end method

.method final u(Lorg/objectweb/asm/a0;ILjava/lang/String;I)V
    .locals 8

    .prologue
    .line 1
    new-array v0, p4, [I

    .line 3
    iput-object v0, p0, Lorg/objectweb/asm/o;->b:[I

    .line 5
    const/4 v1, 0x0

    .line 6
    new-array v2, v1, [I

    .line 8
    iput-object v2, p0, Lorg/objectweb/asm/o;->c:[I

    .line 10
    and-int/lit8 v2, p2, 0x8

    .line 12
    if-nez v2, :cond_1

    .line 14
    const/high16 v2, 0x40000

    .line 16
    and-int/2addr p2, v2

    .line 17
    const/4 v2, 0x1

    .line 18
    if-nez p2, :cond_0

    .line 20
    invoke-virtual {p1}, Lorg/objectweb/asm/a0;->O()Ljava/lang/String;

    .line 23
    move-result-object p2

    .line 24
    invoke-virtual {p1, p2}, Lorg/objectweb/asm/a0;->I(Ljava/lang/String;)I

    .line 27
    move-result p2

    .line 28
    const/high16 v3, 0x800000

    .line 30
    or-int/2addr p2, v3

    .line 31
    aput p2, v0, v1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const p2, 0x400006

    .line 37
    aput p2, v0, v1

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    move v2, v1

    .line 41
    :goto_0
    invoke-static {p3}, Lorg/objectweb/asm/b0;->d(Ljava/lang/String;)[Lorg/objectweb/asm/b0;

    .line 44
    move-result-object p2

    .line 45
    array-length p3, p2

    .line 46
    move v0, v1

    .line 47
    :goto_1
    const/high16 v3, 0x400000

    .line 49
    if-ge v0, p3, :cond_4

    .line 51
    aget-object v4, p2, v0

    .line 53
    invoke-virtual {v4}, Lorg/objectweb/asm/b0;->j()Ljava/lang/String;

    .line 56
    move-result-object v4

    .line 57
    invoke-static {p1, v4, v1}, Lorg/objectweb/asm/o;->f(Lorg/objectweb/asm/a0;Ljava/lang/String;I)I

    .line 60
    move-result v4

    .line 61
    iget-object v5, p0, Lorg/objectweb/asm/o;->b:[I

    .line 63
    add-int/lit8 v6, v2, 0x1

    .line 65
    aput v4, v5, v2

    .line 67
    const v7, 0x400004

    .line 70
    if-eq v4, v7, :cond_3

    .line 72
    const v7, 0x400003

    .line 75
    if-ne v4, v7, :cond_2

    .line 77
    goto :goto_2

    .line 78
    :cond_2
    move v2, v6

    .line 79
    goto :goto_3

    .line 80
    :cond_3
    :goto_2
    add-int/lit8 v2, v2, 0x2

    .line 82
    aput v3, v5, v6

    .line 84
    :goto_3
    add-int/lit8 v0, v0, 0x1

    .line 86
    goto :goto_1

    .line 87
    :cond_4
    :goto_4
    if-ge v2, p4, :cond_5

    .line 89
    iget-object p1, p0, Lorg/objectweb/asm/o;->b:[I

    .line 91
    add-int/lit8 p2, v2, 0x1

    .line 93
    aput v3, p1, v2

    .line 95
    move v2, p2

    .line 96
    goto :goto_4

    .line 97
    :cond_5
    return-void
.end method
