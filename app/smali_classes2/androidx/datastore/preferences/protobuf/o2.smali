.class final Landroidx/datastore/preferences/protobuf/o2;
.super Ljava/lang/Object;
.source "MessageSchema.java"

# interfaces
.implements Landroidx/datastore/preferences/protobuf/n3;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Landroidx/datastore/preferences/protobuf/n3<",
        "TT;>;"
    }
.end annotation


# static fields
.field private static final r:I = 0x3

.field private static final s:I = 0x14

.field private static final t:I = 0xfffff

.field private static final u:I = 0xff00000

.field private static final v:I = 0x10000000

.field private static final w:I = 0x20000000

.field private static final x:[I

.field static final y:I = 0x33

.field private static final z:Lsun/misc/Unsafe;


# instance fields
.field private final a:[I

.field private final b:[Ljava/lang/Object;

.field private final c:I

.field private final d:I

.field private final e:Landroidx/datastore/preferences/protobuf/i2;

.field private final f:Z

.field private final g:Z

.field private final h:Z

.field private final i:Z

.field private final j:[I

.field private final k:I

.field private final l:I

.field private final m:Landroidx/datastore/preferences/protobuf/v2;

.field private final n:Landroidx/datastore/preferences/protobuf/w1;

.field private final o:Landroidx/datastore/preferences/protobuf/m4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/datastore/preferences/protobuf/m4<",
            "**>;"
        }
    .end annotation
.end field

.field private final p:Landroidx/datastore/preferences/protobuf/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/datastore/preferences/protobuf/t0<",
            "*>;"
        }
    .end annotation
.end field

.field private final q:Landroidx/datastore/preferences/protobuf/d2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [I

    .line 4
    sput-object v0, Landroidx/datastore/preferences/protobuf/o2;->x:[I

    .line 6
    invoke-static {}, Landroidx/datastore/preferences/protobuf/q4;->R()Lsun/misc/Unsafe;

    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Landroidx/datastore/preferences/protobuf/o2;->z:Lsun/misc/Unsafe;

    .line 12
    return-void
.end method

.method private constructor <init>([I[Ljava/lang/Object;IILandroidx/datastore/preferences/protobuf/i2;ZZ[IIILandroidx/datastore/preferences/protobuf/v2;Landroidx/datastore/preferences/protobuf/w1;Landroidx/datastore/preferences/protobuf/m4;Landroidx/datastore/preferences/protobuf/t0;Landroidx/datastore/preferences/protobuf/d2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([I[",
            "Ljava/lang/Object;",
            "II",
            "Landroidx/datastore/preferences/protobuf/i2;",
            "ZZ[III",
            "Landroidx/datastore/preferences/protobuf/v2;",
            "Landroidx/datastore/preferences/protobuf/w1;",
            "Landroidx/datastore/preferences/protobuf/m4<",
            "**>;",
            "Landroidx/datastore/preferences/protobuf/t0<",
            "*>;",
            "Landroidx/datastore/preferences/protobuf/d2;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 6
    iput-object p2, p0, Landroidx/datastore/preferences/protobuf/o2;->b:[Ljava/lang/Object;

    .line 8
    iput p3, p0, Landroidx/datastore/preferences/protobuf/o2;->c:I

    .line 10
    iput p4, p0, Landroidx/datastore/preferences/protobuf/o2;->d:I

    .line 12
    instance-of p1, p5, Landroidx/datastore/preferences/protobuf/i1;

    .line 14
    iput-boolean p1, p0, Landroidx/datastore/preferences/protobuf/o2;->g:Z

    .line 16
    iput-boolean p6, p0, Landroidx/datastore/preferences/protobuf/o2;->h:Z

    .line 18
    if-eqz p14, :cond_0

    .line 20
    invoke-virtual {p14, p5}, Landroidx/datastore/preferences/protobuf/t0;->e(Landroidx/datastore/preferences/protobuf/i2;)Z

    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_0

    .line 26
    const/4 p1, 0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 p1, 0x0

    .line 29
    :goto_0
    iput-boolean p1, p0, Landroidx/datastore/preferences/protobuf/o2;->f:Z

    .line 31
    iput-boolean p7, p0, Landroidx/datastore/preferences/protobuf/o2;->i:Z

    .line 33
    iput-object p8, p0, Landroidx/datastore/preferences/protobuf/o2;->j:[I

    .line 35
    iput p9, p0, Landroidx/datastore/preferences/protobuf/o2;->k:I

    .line 37
    iput p10, p0, Landroidx/datastore/preferences/protobuf/o2;->l:I

    .line 39
    iput-object p11, p0, Landroidx/datastore/preferences/protobuf/o2;->m:Landroidx/datastore/preferences/protobuf/v2;

    .line 41
    iput-object p12, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 43
    iput-object p13, p0, Landroidx/datastore/preferences/protobuf/o2;->o:Landroidx/datastore/preferences/protobuf/m4;

    .line 45
    iput-object p14, p0, Landroidx/datastore/preferences/protobuf/o2;->p:Landroidx/datastore/preferences/protobuf/t0;

    .line 47
    iput-object p5, p0, Landroidx/datastore/preferences/protobuf/o2;->e:Landroidx/datastore/preferences/protobuf/i2;

    .line 49
    move-object p1, p15

    .line 50
    iput-object p1, p0, Landroidx/datastore/preferences/protobuf/o2;->q:Landroidx/datastore/preferences/protobuf/d2;

    .line 52
    return-void
.end method

.method private static A(I)Z
    .locals 1

    .prologue
    .line 1
    const/high16 v0, 0x20000000

    .line 3
    and-int/2addr p0, v0

    .line 4
    if-eqz p0, :cond_0

    .line 6
    const/4 p0, 0x1

    .line 7
    return p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method private B(Ljava/lang/Object;I)Z
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;I)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/datastore/preferences/protobuf/o2;->h:Z

    .line 3
    const v1, 0xfffff

    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v3, 0x1

    .line 8
    if-eqz v0, :cond_11

    .line 10
    invoke-direct {p0, p2}, Landroidx/datastore/preferences/protobuf/o2;->s0(I)I

    .line 13
    move-result p2

    .line 14
    and-int v0, p2, v1

    .line 16
    int-to-long v0, v0

    .line 17
    invoke-static {p2}, Landroidx/datastore/preferences/protobuf/o2;->r0(I)I

    .line 20
    move-result p2

    .line 21
    const-wide/16 v4, 0x0

    .line 23
    packed-switch p2, :pswitch_data_0

    .line 26
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 28
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 31
    throw p1

    .line 32
    :pswitch_0
    invoke-static {p1, v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 35
    move-result-object p1

    .line 36
    if-eqz p1, :cond_0

    .line 38
    return v3

    .line 39
    :cond_0
    return v2

    .line 40
    :pswitch_1
    invoke-static {p1, v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 43
    move-result-wide p1

    .line 44
    cmp-long p1, p1, v4

    .line 46
    if-eqz p1, :cond_1

    .line 48
    return v3

    .line 49
    :cond_1
    return v2

    .line 50
    :pswitch_2
    invoke-static {p1, v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 53
    move-result p1

    .line 54
    if-eqz p1, :cond_2

    .line 56
    return v3

    .line 57
    :cond_2
    return v2

    .line 58
    :pswitch_3
    invoke-static {p1, v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 61
    move-result-wide p1

    .line 62
    cmp-long p1, p1, v4

    .line 64
    if-eqz p1, :cond_3

    .line 66
    return v3

    .line 67
    :cond_3
    return v2

    .line 68
    :pswitch_4
    invoke-static {p1, v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 71
    move-result p1

    .line 72
    if-eqz p1, :cond_4

    .line 74
    return v3

    .line 75
    :cond_4
    return v2

    .line 76
    :pswitch_5
    invoke-static {p1, v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 79
    move-result p1

    .line 80
    if-eqz p1, :cond_5

    .line 82
    return v3

    .line 83
    :cond_5
    return v2

    .line 84
    :pswitch_6
    invoke-static {p1, v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 87
    move-result p1

    .line 88
    if-eqz p1, :cond_6

    .line 90
    return v3

    .line 91
    :cond_6
    return v2

    .line 92
    :pswitch_7
    sget-object p2, Landroidx/datastore/preferences/protobuf/w;->e:Landroidx/datastore/preferences/protobuf/w;

    .line 94
    invoke-static {p1, v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 97
    move-result-object p1

    .line 98
    invoke-virtual {p2, p1}, Landroidx/datastore/preferences/protobuf/w;->equals(Ljava/lang/Object;)Z

    .line 101
    move-result p1

    .line 102
    xor-int/2addr p1, v3

    .line 103
    return p1

    .line 104
    :pswitch_8
    invoke-static {p1, v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 107
    move-result-object p1

    .line 108
    if-eqz p1, :cond_7

    .line 110
    return v3

    .line 111
    :cond_7
    return v2

    .line 112
    :pswitch_9
    invoke-static {p1, v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 115
    move-result-object p1

    .line 116
    instance-of p2, p1, Ljava/lang/String;

    .line 118
    if-eqz p2, :cond_8

    .line 120
    check-cast p1, Ljava/lang/String;

    .line 122
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 125
    move-result p1

    .line 126
    xor-int/2addr p1, v3

    .line 127
    return p1

    .line 128
    :cond_8
    instance-of p2, p1, Landroidx/datastore/preferences/protobuf/w;

    .line 130
    if-eqz p2, :cond_9

    .line 132
    sget-object p2, Landroidx/datastore/preferences/protobuf/w;->e:Landroidx/datastore/preferences/protobuf/w;

    .line 134
    invoke-virtual {p2, p1}, Landroidx/datastore/preferences/protobuf/w;->equals(Ljava/lang/Object;)Z

    .line 137
    move-result p1

    .line 138
    xor-int/2addr p1, v3

    .line 139
    return p1

    .line 140
    :cond_9
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 142
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 145
    throw p1

    .line 146
    :pswitch_a
    invoke-static {p1, v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->u(Ljava/lang/Object;J)Z

    .line 149
    move-result p1

    .line 150
    return p1

    .line 151
    :pswitch_b
    invoke-static {p1, v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 154
    move-result p1

    .line 155
    if-eqz p1, :cond_a

    .line 157
    return v3

    .line 158
    :cond_a
    return v2

    .line 159
    :pswitch_c
    invoke-static {p1, v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 162
    move-result-wide p1

    .line 163
    cmp-long p1, p1, v4

    .line 165
    if-eqz p1, :cond_b

    .line 167
    return v3

    .line 168
    :cond_b
    return v2

    .line 169
    :pswitch_d
    invoke-static {p1, v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 172
    move-result p1

    .line 173
    if-eqz p1, :cond_c

    .line 175
    return v3

    .line 176
    :cond_c
    return v2

    .line 177
    :pswitch_e
    invoke-static {p1, v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 180
    move-result-wide p1

    .line 181
    cmp-long p1, p1, v4

    .line 183
    if-eqz p1, :cond_d

    .line 185
    return v3

    .line 186
    :cond_d
    return v2

    .line 187
    :pswitch_f
    invoke-static {p1, v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 190
    move-result-wide p1

    .line 191
    cmp-long p1, p1, v4

    .line 193
    if-eqz p1, :cond_e

    .line 195
    return v3

    .line 196
    :cond_e
    return v2

    .line 197
    :pswitch_10
    invoke-static {p1, v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->F(Ljava/lang/Object;J)F

    .line 200
    move-result p1

    .line 201
    const/4 p2, 0x0

    .line 202
    cmpl-float p1, p1, p2

    .line 204
    if-eqz p1, :cond_f

    .line 206
    return v3

    .line 207
    :cond_f
    return v2

    .line 208
    :pswitch_11
    invoke-static {p1, v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->D(Ljava/lang/Object;J)D

    .line 211
    move-result-wide p1

    .line 212
    const-wide/16 v0, 0x0

    .line 214
    cmpl-double p1, p1, v0

    .line 216
    if-eqz p1, :cond_10

    .line 218
    return v3

    .line 219
    :cond_10
    return v2

    .line 220
    :cond_11
    invoke-direct {p0, p2}, Landroidx/datastore/preferences/protobuf/o2;->h0(I)I

    .line 223
    move-result p2

    .line 224
    ushr-int/lit8 v0, p2, 0x14

    .line 226
    shl-int v0, v3, v0

    .line 228
    and-int/2addr p2, v1

    .line 229
    int-to-long v4, p2

    .line 230
    invoke-static {p1, v4, v5}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 233
    move-result p1

    .line 234
    and-int/2addr p1, v0

    .line 235
    if-eqz p1, :cond_12

    .line 237
    return v3

    .line 238
    :cond_12
    return v2

    .line 23
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_11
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

.method private C(Ljava/lang/Object;III)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;III)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/datastore/preferences/protobuf/o2;->h:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-direct {p0, p1, p2}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    and-int p1, p3, p4

    .line 12
    if-eqz p1, :cond_1

    .line 14
    const/4 p1, 0x1

    .line 15
    return p1

    .line 16
    :cond_1
    const/4 p1, 0x0

    .line 17
    return p1
.end method

.method private static D(Ljava/lang/Object;ILandroidx/datastore/preferences/protobuf/n3;)Z
    .locals 2

    .prologue
    .line 1
    const v0, 0xfffff

    .line 4
    and-int/2addr p1, v0

    .line 5
    int-to-long v0, p1

    .line 6
    invoke-static {p0, v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p2, p0}, Landroidx/datastore/preferences/protobuf/n3;->b(Ljava/lang/Object;)Z

    .line 13
    move-result p0

    .line 14
    return p0
.end method

.method private E(Ljava/lang/Object;II)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<N:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "II)Z"
        }
    .end annotation

    .prologue
    .line 1
    const v0, 0xfffff

    .line 4
    and-int/2addr p2, v0

    .line 5
    int-to-long v0, p2

    .line 6
    invoke-static {p1, v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Ljava/util/List;

    .line 12
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 15
    move-result p2

    .line 16
    const/4 v0, 0x1

    .line 17
    if-eqz p2, :cond_0

    .line 19
    return v0

    .line 20
    :cond_0
    invoke-direct {p0, p3}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 23
    move-result-object p2

    .line 24
    const/4 p3, 0x0

    .line 25
    move v1, p3

    .line 26
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 29
    move-result v2

    .line 30
    if-ge v1, v2, :cond_2

    .line 32
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 35
    move-result-object v2

    .line 36
    invoke-interface {p2, v2}, Landroidx/datastore/preferences/protobuf/n3;->b(Ljava/lang/Object;)Z

    .line 39
    move-result v2

    .line 40
    if-nez v2, :cond_1

    .line 42
    return p3

    .line 43
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 45
    goto :goto_0

    .line 46
    :cond_2
    return v0
.end method

.method private F(Ljava/lang/Object;II)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;II)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/o2;->q:Landroidx/datastore/preferences/protobuf/d2;

    .line 3
    const v1, 0xfffff

    .line 6
    and-int/2addr p2, v1

    .line 7
    int-to-long v1, p2

    .line 8
    invoke-static {p1, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 11
    move-result-object p1

    .line 12
    invoke-interface {v0, p1}, Landroidx/datastore/preferences/protobuf/d2;->g(Ljava/lang/Object;)Ljava/util/Map;

    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Ljava/util/HashMap;

    .line 18
    invoke-virtual {p1}, Ljava/util/HashMap;->isEmpty()Z

    .line 21
    move-result p2

    .line 22
    if-eqz p2, :cond_0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-direct {p0, p3}, Landroidx/datastore/preferences/protobuf/o2;->s(I)Ljava/lang/Object;

    .line 28
    move-result-object p2

    .line 29
    iget-object p3, p0, Landroidx/datastore/preferences/protobuf/o2;->q:Landroidx/datastore/preferences/protobuf/d2;

    .line 31
    invoke-interface {p3, p2}, Landroidx/datastore/preferences/protobuf/d2;->b(Ljava/lang/Object;)Landroidx/datastore/preferences/protobuf/b2$b;

    .line 34
    move-result-object p2

    .line 35
    iget-object p2, p2, Landroidx/datastore/preferences/protobuf/b2$b;->c:Landroidx/datastore/preferences/protobuf/u4$b;

    .line 37
    invoke-virtual {p2}, Landroidx/datastore/preferences/protobuf/u4$b;->a()Landroidx/datastore/preferences/protobuf/u4$c;

    .line 40
    move-result-object p2

    .line 41
    sget-object p3, Landroidx/datastore/preferences/protobuf/u4$c;->MESSAGE:Landroidx/datastore/preferences/protobuf/u4$c;

    .line 43
    if-eq p2, p3, :cond_1

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    check-cast p1, Ljava/util/LinkedHashMap;

    .line 48
    invoke-virtual {p1}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 51
    move-result-object p1

    .line 52
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 55
    move-result-object p1

    .line 56
    const/4 p2, 0x0

    .line 57
    :cond_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 60
    move-result p3

    .line 61
    if-eqz p3, :cond_4

    .line 63
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 66
    move-result-object p3

    .line 67
    if-nez p2, :cond_3

    .line 69
    invoke-static {}, Landroidx/datastore/preferences/protobuf/g3;->a()Landroidx/datastore/preferences/protobuf/g3;

    .line 72
    move-result-object p2

    .line 73
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {p2, v0}, Landroidx/datastore/preferences/protobuf/g3;->i(Ljava/lang/Class;)Landroidx/datastore/preferences/protobuf/n3;

    .line 80
    move-result-object p2

    .line 81
    :cond_3
    invoke-interface {p2, p3}, Landroidx/datastore/preferences/protobuf/n3;->b(Ljava/lang/Object;)Z

    .line 84
    move-result p3

    .line 85
    if-nez p3, :cond_2

    .line 87
    const/4 p1, 0x0

    .line 88
    return p1

    .line 89
    :cond_4
    :goto_0
    const/4 p1, 0x1

    .line 90
    return p1
.end method

.method private G(Ljava/lang/Object;Ljava/lang/Object;I)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;I)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p3}, Landroidx/datastore/preferences/protobuf/o2;->h0(I)I

    .line 4
    move-result p3

    .line 5
    const v0, 0xfffff

    .line 8
    and-int/2addr p3, v0

    .line 9
    int-to-long v0, p3

    .line 10
    invoke-static {p1, v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 13
    move-result p1

    .line 14
    invoke-static {p2, v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 17
    move-result p2

    .line 18
    if-ne p1, p2, :cond_0

    .line 20
    const/4 p1, 0x1

    .line 21
    return p1

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    return p1
.end method

.method private H(Ljava/lang/Object;II)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;II)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p3}, Landroidx/datastore/preferences/protobuf/o2;->h0(I)I

    .line 4
    move-result p3

    .line 5
    const v0, 0xfffff

    .line 8
    and-int/2addr p3, v0

    .line 9
    int-to-long v0, p3

    .line 10
    invoke-static {p1, v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 13
    move-result p1

    .line 14
    if-ne p1, p2, :cond_0

    .line 16
    const/4 p1, 0x1

    .line 17
    return p1

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    return p1
.end method

.method private static I(I)Z
    .locals 1

    .prologue
    .line 1
    const/high16 v0, 0x10000000

    .line 3
    and-int/2addr p0, v0

    .line 4
    if-eqz p0, :cond_0

    .line 6
    const/4 p0, 0x1

    .line 7
    return p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method private static J(Ljava/lang/Object;J)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "J)",
            "Ljava/util/List<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/util/List;

    .line 7
    return-object p0
.end method

.method private static K(Ljava/lang/Object;J)J
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;J)J"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method private L(Landroidx/datastore/preferences/protobuf/m4;Landroidx/datastore/preferences/protobuf/t0;Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/l3;Landroidx/datastore/preferences/protobuf/s0;)V
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<UT:",
            "Ljava/lang/Object;",
            "UB:",
            "Ljava/lang/Object;",
            "ET::",
            "Landroidx/datastore/preferences/protobuf/c1$c<",
            "TET;>;>(",
            "Landroidx/datastore/preferences/protobuf/m4<",
            "TUT;TUB;>;",
            "Landroidx/datastore/preferences/protobuf/t0<",
            "TET;>;TT;",
            "Landroidx/datastore/preferences/protobuf/l3;",
            "Landroidx/datastore/preferences/protobuf/s0;",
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
    move-object/from16 v9, p3

    .line 3
    move-object/from16 v5, p5

    .line 5
    const/4 v0, 0x0

    .line 6
    move-object v7, v0

    .line 7
    move-object v10, v7

    .line 8
    :cond_0
    :goto_0
    :try_start_0
    invoke-interface/range {p4 .. p4}, Landroidx/datastore/preferences/protobuf/l3;->m()I

    .line 11
    move-result v2

    .line 12
    invoke-direct {p0, v2}, Landroidx/datastore/preferences/protobuf/o2;->f0(I)I

    .line 15
    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 16
    if-gez v3, :cond_9

    .line 18
    const v3, 0x7fffffff

    .line 21
    if-ne v2, v3, :cond_2

    .line 23
    iget v0, p0, Landroidx/datastore/preferences/protobuf/o2;->k:I

    .line 25
    :goto_1
    iget v2, p0, Landroidx/datastore/preferences/protobuf/o2;->l:I

    .line 27
    if-ge v0, v2, :cond_1

    .line 29
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->j:[I

    .line 31
    aget v2, v2, v0

    .line 33
    invoke-direct {p0, v9, v2, v7, p1}, Landroidx/datastore/preferences/protobuf/o2;->o(Ljava/lang/Object;ILjava/lang/Object;Landroidx/datastore/preferences/protobuf/m4;)Ljava/lang/Object;

    .line 36
    move-result-object v7

    .line 37
    add-int/lit8 v0, v0, 0x1

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    if-eqz v7, :cond_15

    .line 42
    :goto_2
    invoke-virtual {p1, v9, v7}, Landroidx/datastore/preferences/protobuf/m4;->o(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 45
    goto/16 :goto_13

    .line 47
    :cond_2
    :try_start_1
    iget-boolean v3, p0, Landroidx/datastore/preferences/protobuf/o2;->f:Z

    .line 49
    if-nez v3, :cond_3

    .line 51
    move-object/from16 v4, p2

    .line 53
    move-object v2, v0

    .line 54
    goto :goto_3

    .line 55
    :cond_3
    iget-object v3, p0, Landroidx/datastore/preferences/protobuf/o2;->e:Landroidx/datastore/preferences/protobuf/i2;

    .line 57
    move-object/from16 v4, p2

    .line 59
    invoke-virtual {v4, v5, v3, v2}, Landroidx/datastore/preferences/protobuf/t0;->b(Landroidx/datastore/preferences/protobuf/s0;Landroidx/datastore/preferences/protobuf/i2;I)Ljava/lang/Object;

    .line 62
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 63
    :goto_3
    if-eqz v2, :cond_5

    .line 65
    if-nez v10, :cond_4

    .line 67
    :try_start_2
    invoke-virtual/range {p2 .. p3}, Landroidx/datastore/preferences/protobuf/t0;->d(Ljava/lang/Object;)Landroidx/datastore/preferences/protobuf/c1;

    .line 70
    move-result-object v10
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 71
    :cond_4
    move-object v3, v4

    .line 72
    move-object v4, v2

    .line 73
    move-object v2, v3

    .line 74
    move-object v8, p1

    .line 75
    move-object/from16 v3, p4

    .line 77
    move-object v6, v10

    .line 78
    goto :goto_4

    .line 79
    :catchall_0
    move-exception v0

    .line 80
    goto/16 :goto_14

    .line 82
    :goto_4
    :try_start_3
    invoke-virtual/range {v2 .. v8}, Landroidx/datastore/preferences/protobuf/t0;->g(Landroidx/datastore/preferences/protobuf/l3;Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/s0;Landroidx/datastore/preferences/protobuf/c1;Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/m4;)Ljava/lang/Object;

    .line 85
    move-result-object v7
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 86
    move-object v4, v3

    .line 87
    move-object v10, v6

    .line 88
    goto :goto_0

    .line 89
    :catchall_1
    move-exception v0

    .line 90
    move-object v11, v7

    .line 91
    goto/16 :goto_14

    .line 93
    :cond_5
    move-object/from16 v4, p4

    .line 95
    move-object v11, v7

    .line 96
    :try_start_4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    if-nez v11, :cond_6

    .line 101
    invoke-virtual {p1, v9}, Landroidx/datastore/preferences/protobuf/m4;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    move-result-object v7
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 105
    goto :goto_6

    .line 106
    :catchall_2
    move-exception v0

    .line 107
    :goto_5
    move-object v7, v11

    .line 108
    goto/16 :goto_14

    .line 110
    :cond_6
    move-object v7, v11

    .line 111
    :goto_6
    :try_start_5
    invoke-virtual {p1, v7, v4}, Landroidx/datastore/preferences/protobuf/m4;->m(Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/l3;)Z

    .line 114
    move-result v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 115
    if-eqz v2, :cond_7

    .line 117
    goto :goto_0

    .line 118
    :cond_7
    iget v0, p0, Landroidx/datastore/preferences/protobuf/o2;->k:I

    .line 120
    :goto_7
    iget v2, p0, Landroidx/datastore/preferences/protobuf/o2;->l:I

    .line 122
    if-ge v0, v2, :cond_8

    .line 124
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->j:[I

    .line 126
    aget v2, v2, v0

    .line 128
    invoke-direct {p0, v9, v2, v7, p1}, Landroidx/datastore/preferences/protobuf/o2;->o(Ljava/lang/Object;ILjava/lang/Object;Landroidx/datastore/preferences/protobuf/m4;)Ljava/lang/Object;

    .line 131
    move-result-object v7

    .line 132
    add-int/lit8 v0, v0, 0x1

    .line 134
    goto :goto_7

    .line 135
    :cond_8
    if-eqz v7, :cond_15

    .line 137
    goto :goto_2

    .line 138
    :cond_9
    move-object/from16 v4, p4

    .line 140
    move-object v11, v7

    .line 141
    :try_start_6
    invoke-direct {p0, v3}, Landroidx/datastore/preferences/protobuf/o2;->s0(I)I

    .line 144
    move-result v6
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 145
    :try_start_7
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->r0(I)I

    .line 148
    move-result v7

    .line 149
    packed-switch v7, :pswitch_data_0

    .line 152
    if-nez v11, :cond_a

    .line 154
    invoke-virtual {p1}, Landroidx/datastore/preferences/protobuf/m4;->n()Ljava/lang/Object;

    .line 157
    move-result-object v7
    :try_end_7
    .catch Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 158
    goto :goto_9

    .line 159
    :catch_0
    :goto_8
    move-object v7, v11

    .line 160
    goto/16 :goto_11

    .line 162
    :cond_a
    move-object v7, v11

    .line 163
    :goto_9
    :try_start_8
    invoke-virtual {p1, v7, v4}, Landroidx/datastore/preferences/protobuf/m4;->m(Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/l3;)Z

    .line 166
    move-result v2
    :try_end_8
    .catch Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_8 .. :try_end_8} :catch_5
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 167
    if-nez v2, :cond_0

    .line 169
    iget v0, p0, Landroidx/datastore/preferences/protobuf/o2;->k:I

    .line 171
    :goto_a
    iget v2, p0, Landroidx/datastore/preferences/protobuf/o2;->l:I

    .line 173
    if-ge v0, v2, :cond_b

    .line 175
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->j:[I

    .line 177
    aget v2, v2, v0

    .line 179
    invoke-direct {p0, v9, v2, v7, p1}, Landroidx/datastore/preferences/protobuf/o2;->o(Ljava/lang/Object;ILjava/lang/Object;Landroidx/datastore/preferences/protobuf/m4;)Ljava/lang/Object;

    .line 182
    move-result-object v7

    .line 183
    add-int/lit8 v0, v0, 0x1

    .line 185
    goto :goto_a

    .line 186
    :cond_b
    if-eqz v7, :cond_15

    .line 188
    goto/16 :goto_2

    .line 190
    :pswitch_0
    :try_start_9
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 193
    move-result-wide v6

    .line 194
    invoke-direct {p0, v3}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 197
    move-result-object v12

    .line 198
    invoke-interface {v4, v12, v5}, Landroidx/datastore/preferences/protobuf/l3;->J(Landroidx/datastore/preferences/protobuf/n3;Landroidx/datastore/preferences/protobuf/s0;)Ljava/lang/Object;

    .line 201
    move-result-object v12

    .line 202
    invoke-static {v9, v6, v7, v12}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 205
    invoke-direct {p0, v9, v2, v3}, Landroidx/datastore/preferences/protobuf/o2;->o0(Ljava/lang/Object;II)V

    .line 208
    goto/16 :goto_10

    .line 210
    :pswitch_1
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 213
    move-result-wide v6

    .line 214
    invoke-interface {v4}, Landroidx/datastore/preferences/protobuf/l3;->F()J

    .line 217
    move-result-wide v12

    .line 218
    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 221
    move-result-object v12

    .line 222
    invoke-static {v9, v6, v7, v12}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 225
    invoke-direct {p0, v9, v2, v3}, Landroidx/datastore/preferences/protobuf/o2;->o0(Ljava/lang/Object;II)V

    .line 228
    goto/16 :goto_10

    .line 230
    :pswitch_2
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 233
    move-result-wide v6

    .line 234
    invoke-interface {v4}, Landroidx/datastore/preferences/protobuf/l3;->e()I

    .line 237
    move-result v12

    .line 238
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 241
    move-result-object v12

    .line 242
    invoke-static {v9, v6, v7, v12}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 245
    invoke-direct {p0, v9, v2, v3}, Landroidx/datastore/preferences/protobuf/o2;->o0(Ljava/lang/Object;II)V

    .line 248
    goto/16 :goto_10

    .line 250
    :pswitch_3
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 253
    move-result-wide v6

    .line 254
    invoke-interface {v4}, Landroidx/datastore/preferences/protobuf/l3;->b()J

    .line 257
    move-result-wide v12

    .line 258
    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 261
    move-result-object v12

    .line 262
    invoke-static {v9, v6, v7, v12}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 265
    invoke-direct {p0, v9, v2, v3}, Landroidx/datastore/preferences/protobuf/o2;->o0(Ljava/lang/Object;II)V

    .line 268
    goto/16 :goto_10

    .line 270
    :pswitch_4
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 273
    move-result-wide v6

    .line 274
    invoke-interface {v4}, Landroidx/datastore/preferences/protobuf/l3;->H()I

    .line 277
    move-result v12

    .line 278
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 281
    move-result-object v12

    .line 282
    invoke-static {v9, v6, v7, v12}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 285
    invoke-direct {p0, v9, v2, v3}, Landroidx/datastore/preferences/protobuf/o2;->o0(Ljava/lang/Object;II)V

    .line 288
    goto/16 :goto_10

    .line 290
    :pswitch_5
    invoke-interface {v4}, Landroidx/datastore/preferences/protobuf/l3;->d()I

    .line 293
    move-result v7

    .line 294
    invoke-direct {p0, v3}, Landroidx/datastore/preferences/protobuf/o2;->r(I)Landroidx/datastore/preferences/protobuf/p1$e;

    .line 297
    move-result-object v12

    .line 298
    if-eqz v12, :cond_d

    .line 300
    invoke-interface {v12, v7}, Landroidx/datastore/preferences/protobuf/p1$e;->a(I)Z

    .line 303
    move-result v12

    .line 304
    if-eqz v12, :cond_c

    .line 306
    goto :goto_b

    .line 307
    :cond_c
    invoke-static {v2, v7, v11, p1}, Landroidx/datastore/preferences/protobuf/p3;->Q(IILjava/lang/Object;Landroidx/datastore/preferences/protobuf/m4;)Ljava/lang/Object;

    .line 310
    move-result-object v7

    .line 311
    goto/16 :goto_0

    .line 313
    :cond_d
    :goto_b
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 316
    move-result-wide v12

    .line 317
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 320
    move-result-object v6

    .line 321
    invoke-static {v9, v12, v13, v6}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 324
    invoke-direct {p0, v9, v2, v3}, Landroidx/datastore/preferences/protobuf/o2;->o0(Ljava/lang/Object;II)V

    .line 327
    goto/16 :goto_10

    .line 329
    :pswitch_6
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 332
    move-result-wide v6

    .line 333
    invoke-interface {v4}, Landroidx/datastore/preferences/protobuf/l3;->c()I

    .line 336
    move-result v12

    .line 337
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 340
    move-result-object v12

    .line 341
    invoke-static {v9, v6, v7, v12}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 344
    invoke-direct {p0, v9, v2, v3}, Landroidx/datastore/preferences/protobuf/o2;->o0(Ljava/lang/Object;II)V

    .line 347
    goto/16 :goto_10

    .line 349
    :pswitch_7
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 352
    move-result-wide v6

    .line 353
    invoke-interface {v4}, Landroidx/datastore/preferences/protobuf/l3;->g()Landroidx/datastore/preferences/protobuf/w;

    .line 356
    move-result-object v12

    .line 357
    invoke-static {v9, v6, v7, v12}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 360
    invoke-direct {p0, v9, v2, v3}, Landroidx/datastore/preferences/protobuf/o2;->o0(Ljava/lang/Object;II)V

    .line 363
    goto/16 :goto_10

    .line 365
    :pswitch_8
    invoke-direct {p0, v9, v2, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 368
    move-result v7

    .line 369
    if-eqz v7, :cond_e

    .line 371
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 374
    move-result-wide v12

    .line 375
    invoke-static {v9, v12, v13}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 378
    move-result-object v7

    .line 379
    invoke-direct {p0, v3}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 382
    move-result-object v12

    .line 383
    invoke-interface {v4, v12, v5}, Landroidx/datastore/preferences/protobuf/l3;->M(Landroidx/datastore/preferences/protobuf/n3;Landroidx/datastore/preferences/protobuf/s0;)Ljava/lang/Object;

    .line 386
    move-result-object v12

    .line 387
    invoke-static {v7, v12}, Landroidx/datastore/preferences/protobuf/p1;->v(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 390
    move-result-object v7

    .line 391
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 394
    move-result-wide v12

    .line 395
    invoke-static {v9, v12, v13, v7}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 398
    goto :goto_c

    .line 399
    :cond_e
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 402
    move-result-wide v6

    .line 403
    invoke-direct {p0, v3}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 406
    move-result-object v12

    .line 407
    invoke-interface {v4, v12, v5}, Landroidx/datastore/preferences/protobuf/l3;->M(Landroidx/datastore/preferences/protobuf/n3;Landroidx/datastore/preferences/protobuf/s0;)Ljava/lang/Object;

    .line 410
    move-result-object v12

    .line 411
    invoke-static {v9, v6, v7, v12}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 414
    invoke-direct {p0, v9, v3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 417
    :goto_c
    invoke-direct {p0, v9, v2, v3}, Landroidx/datastore/preferences/protobuf/o2;->o0(Ljava/lang/Object;II)V

    .line 420
    goto/16 :goto_10

    .line 422
    :pswitch_9
    invoke-direct {p0, v9, v6, v4}, Landroidx/datastore/preferences/protobuf/o2;->k0(Ljava/lang/Object;ILandroidx/datastore/preferences/protobuf/l3;)V

    .line 425
    invoke-direct {p0, v9, v2, v3}, Landroidx/datastore/preferences/protobuf/o2;->o0(Ljava/lang/Object;II)V

    .line 428
    goto/16 :goto_10

    .line 430
    :pswitch_a
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 433
    move-result-wide v6

    .line 434
    invoke-interface {v4}, Landroidx/datastore/preferences/protobuf/l3;->w()Z

    .line 437
    move-result v12

    .line 438
    invoke-static {v12}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 441
    move-result-object v12

    .line 442
    invoke-static {v9, v6, v7, v12}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 445
    invoke-direct {p0, v9, v2, v3}, Landroidx/datastore/preferences/protobuf/o2;->o0(Ljava/lang/Object;II)V

    .line 448
    goto/16 :goto_10

    .line 450
    :pswitch_b
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 453
    move-result-wide v6

    .line 454
    invoke-interface {v4}, Landroidx/datastore/preferences/protobuf/l3;->E()I

    .line 457
    move-result v12

    .line 458
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 461
    move-result-object v12

    .line 462
    invoke-static {v9, v6, v7, v12}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 465
    invoke-direct {p0, v9, v2, v3}, Landroidx/datastore/preferences/protobuf/o2;->o0(Ljava/lang/Object;II)V

    .line 468
    goto/16 :goto_10

    .line 470
    :pswitch_c
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 473
    move-result-wide v6

    .line 474
    invoke-interface {v4}, Landroidx/datastore/preferences/protobuf/l3;->u()J

    .line 477
    move-result-wide v12

    .line 478
    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 481
    move-result-object v12

    .line 482
    invoke-static {v9, v6, v7, v12}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 485
    invoke-direct {p0, v9, v2, v3}, Landroidx/datastore/preferences/protobuf/o2;->o0(Ljava/lang/Object;II)V

    .line 488
    goto/16 :goto_10

    .line 490
    :pswitch_d
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 493
    move-result-wide v6

    .line 494
    invoke-interface {v4}, Landroidx/datastore/preferences/protobuf/l3;->B()I

    .line 497
    move-result v12

    .line 498
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 501
    move-result-object v12

    .line 502
    invoke-static {v9, v6, v7, v12}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 505
    invoke-direct {p0, v9, v2, v3}, Landroidx/datastore/preferences/protobuf/o2;->o0(Ljava/lang/Object;II)V

    .line 508
    goto/16 :goto_10

    .line 510
    :pswitch_e
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 513
    move-result-wide v6

    .line 514
    invoke-interface {v4}, Landroidx/datastore/preferences/protobuf/l3;->i()J

    .line 517
    move-result-wide v12

    .line 518
    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 521
    move-result-object v12

    .line 522
    invoke-static {v9, v6, v7, v12}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 525
    invoke-direct {p0, v9, v2, v3}, Landroidx/datastore/preferences/protobuf/o2;->o0(Ljava/lang/Object;II)V

    .line 528
    goto/16 :goto_10

    .line 530
    :pswitch_f
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 533
    move-result-wide v6

    .line 534
    invoke-interface {v4}, Landroidx/datastore/preferences/protobuf/l3;->t()J

    .line 537
    move-result-wide v12

    .line 538
    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 541
    move-result-object v12

    .line 542
    invoke-static {v9, v6, v7, v12}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 545
    invoke-direct {p0, v9, v2, v3}, Landroidx/datastore/preferences/protobuf/o2;->o0(Ljava/lang/Object;II)V

    .line 548
    goto/16 :goto_10

    .line 550
    :pswitch_10
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 553
    move-result-wide v6

    .line 554
    invoke-interface {v4}, Landroidx/datastore/preferences/protobuf/l3;->readFloat()F

    .line 557
    move-result v12

    .line 558
    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 561
    move-result-object v12

    .line 562
    invoke-static {v9, v6, v7, v12}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 565
    invoke-direct {p0, v9, v2, v3}, Landroidx/datastore/preferences/protobuf/o2;->o0(Ljava/lang/Object;II)V

    .line 568
    goto/16 :goto_10

    .line 570
    :pswitch_11
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 573
    move-result-wide v6

    .line 574
    invoke-interface {v4}, Landroidx/datastore/preferences/protobuf/l3;->readDouble()D

    .line 577
    move-result-wide v12

    .line 578
    invoke-static {v12, v13}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 581
    move-result-object v12

    .line 582
    invoke-static {v9, v6, v7, v12}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 585
    invoke-direct {p0, v9, v2, v3}, Landroidx/datastore/preferences/protobuf/o2;->o0(Ljava/lang/Object;II)V
    :try_end_9
    .catch Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_9 .. :try_end_9} :catch_0
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 588
    goto/16 :goto_10

    .line 590
    :pswitch_12
    :try_start_a
    invoke-direct {p0, v3}, Landroidx/datastore/preferences/protobuf/o2;->s(I)Ljava/lang/Object;

    .line 593
    move-result-object v4

    .line 594
    move-object v1, p0

    .line 595
    move-object/from16 v6, p4

    .line 597
    move-object v2, v9

    .line 598
    invoke-direct/range {v1 .. v6}, Landroidx/datastore/preferences/protobuf/o2;->M(Ljava/lang/Object;ILjava/lang/Object;Landroidx/datastore/preferences/protobuf/s0;Landroidx/datastore/preferences/protobuf/l3;)V

    .line 601
    move-object/from16 v9, p3

    .line 603
    move-object/from16 v4, p4

    .line 605
    :goto_d
    move-object/from16 v5, p5

    .line 607
    goto/16 :goto_10

    .line 609
    :catchall_3
    move-exception v0

    .line 610
    move-object/from16 v9, p3

    .line 612
    goto/16 :goto_5

    .line 614
    :catch_1
    move-object/from16 v9, p3

    .line 616
    move-object/from16 v4, p4

    .line 618
    :catch_2
    move-object/from16 v5, p5

    .line 620
    goto/16 :goto_8

    .line 622
    :pswitch_13
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 625
    move-result-wide v4

    .line 626
    invoke-direct {p0, v3}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 629
    move-result-object v6
    :try_end_a
    .catch Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_a .. :try_end_a} :catch_1
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 630
    move-object v1, p0

    .line 631
    move-object/from16 v2, p3

    .line 633
    move-object/from16 v7, p5

    .line 635
    move-wide v3, v4

    .line 636
    move-object/from16 v5, p4

    .line 638
    :try_start_b
    invoke-direct/range {v1 .. v7}, Landroidx/datastore/preferences/protobuf/o2;->i0(Ljava/lang/Object;JLandroidx/datastore/preferences/protobuf/l3;Landroidx/datastore/preferences/protobuf/n3;Landroidx/datastore/preferences/protobuf/s0;)V
    :try_end_b
    .catch Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_b .. :try_end_b} :catch_3
    .catchall {:try_start_b .. :try_end_b} :catchall_4

    .line 641
    move-object v9, v2

    .line 642
    move-object v4, v5

    .line 643
    goto :goto_d

    .line 644
    :catchall_4
    move-exception v0

    .line 645
    move-object v9, v2

    .line 646
    goto/16 :goto_5

    .line 648
    :catch_3
    move-object v9, v2

    .line 649
    move-object v4, v5

    .line 650
    move-object v7, v11

    .line 651
    move-object/from16 v5, p5

    .line 653
    goto/16 :goto_11

    .line 655
    :pswitch_14
    :try_start_c
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 657
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 660
    move-result-wide v5

    .line 661
    invoke-virtual {v2, v9, v5, v6}, Landroidx/datastore/preferences/protobuf/w1;->e(Ljava/lang/Object;J)Ljava/util/List;

    .line 664
    move-result-object v2

    .line 665
    invoke-interface {v4, v2}, Landroidx/datastore/preferences/protobuf/l3;->a(Ljava/util/List;)V

    .line 668
    goto :goto_d

    .line 669
    :pswitch_15
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 671
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 674
    move-result-wide v5

    .line 675
    invoke-virtual {v2, v9, v5, v6}, Landroidx/datastore/preferences/protobuf/w1;->e(Ljava/lang/Object;J)Ljava/util/List;

    .line 678
    move-result-object v2

    .line 679
    invoke-interface {v4, v2}, Landroidx/datastore/preferences/protobuf/l3;->h(Ljava/util/List;)V

    .line 682
    goto :goto_d

    .line 683
    :pswitch_16
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 685
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 688
    move-result-wide v5

    .line 689
    invoke-virtual {v2, v9, v5, v6}, Landroidx/datastore/preferences/protobuf/w1;->e(Ljava/lang/Object;J)Ljava/util/List;

    .line 692
    move-result-object v2

    .line 693
    invoke-interface {v4, v2}, Landroidx/datastore/preferences/protobuf/l3;->j(Ljava/util/List;)V

    .line 696
    goto :goto_d

    .line 697
    :pswitch_17
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 699
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 702
    move-result-wide v5

    .line 703
    invoke-virtual {v2, v9, v5, v6}, Landroidx/datastore/preferences/protobuf/w1;->e(Ljava/lang/Object;J)Ljava/util/List;

    .line 706
    move-result-object v2

    .line 707
    invoke-interface {v4, v2}, Landroidx/datastore/preferences/protobuf/l3;->v(Ljava/util/List;)V

    .line 710
    goto :goto_d

    .line 711
    :pswitch_18
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 713
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 716
    move-result-wide v6

    .line 717
    invoke-virtual {v5, v9, v6, v7}, Landroidx/datastore/preferences/protobuf/w1;->e(Ljava/lang/Object;J)Ljava/util/List;

    .line 720
    move-result-object v5

    .line 721
    invoke-interface {v4, v5}, Landroidx/datastore/preferences/protobuf/l3;->z(Ljava/util/List;)V

    .line 724
    invoke-direct {p0, v3}, Landroidx/datastore/preferences/protobuf/o2;->r(I)Landroidx/datastore/preferences/protobuf/p1$e;

    .line 727
    move-result-object v3

    .line 728
    invoke-static {v2, v5, v3, v11, p1}, Landroidx/datastore/preferences/protobuf/p3;->C(ILjava/util/List;Landroidx/datastore/preferences/protobuf/p1$e;Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/m4;)Ljava/lang/Object;

    .line 731
    move-result-object v7

    .line 732
    :goto_e
    move-object/from16 v5, p5

    .line 734
    goto/16 :goto_0

    .line 736
    :pswitch_19
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 738
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 741
    move-result-wide v5

    .line 742
    invoke-virtual {v2, v9, v5, v6}, Landroidx/datastore/preferences/protobuf/w1;->e(Ljava/lang/Object;J)Ljava/util/List;

    .line 745
    move-result-object v2

    .line 746
    invoke-interface {v4, v2}, Landroidx/datastore/preferences/protobuf/l3;->D(Ljava/util/List;)V

    .line 749
    goto/16 :goto_d

    .line 751
    :pswitch_1a
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 753
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 756
    move-result-wide v5

    .line 757
    invoke-virtual {v2, v9, v5, v6}, Landroidx/datastore/preferences/protobuf/w1;->e(Ljava/lang/Object;J)Ljava/util/List;

    .line 760
    move-result-object v2

    .line 761
    invoke-interface {v4, v2}, Landroidx/datastore/preferences/protobuf/l3;->f(Ljava/util/List;)V

    .line 764
    goto/16 :goto_d

    .line 766
    :pswitch_1b
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 768
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 771
    move-result-wide v5

    .line 772
    invoke-virtual {v2, v9, v5, v6}, Landroidx/datastore/preferences/protobuf/w1;->e(Ljava/lang/Object;J)Ljava/util/List;

    .line 775
    move-result-object v2

    .line 776
    invoke-interface {v4, v2}, Landroidx/datastore/preferences/protobuf/l3;->l(Ljava/util/List;)V

    .line 779
    goto/16 :goto_d

    .line 781
    :pswitch_1c
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 783
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 786
    move-result-wide v5

    .line 787
    invoke-virtual {v2, v9, v5, v6}, Landroidx/datastore/preferences/protobuf/w1;->e(Ljava/lang/Object;J)Ljava/util/List;

    .line 790
    move-result-object v2

    .line 791
    invoke-interface {v4, v2}, Landroidx/datastore/preferences/protobuf/l3;->C(Ljava/util/List;)V

    .line 794
    goto/16 :goto_d

    .line 796
    :pswitch_1d
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 798
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 801
    move-result-wide v5

    .line 802
    invoke-virtual {v2, v9, v5, v6}, Landroidx/datastore/preferences/protobuf/w1;->e(Ljava/lang/Object;J)Ljava/util/List;

    .line 805
    move-result-object v2

    .line 806
    invoke-interface {v4, v2}, Landroidx/datastore/preferences/protobuf/l3;->k(Ljava/util/List;)V

    .line 809
    goto/16 :goto_d

    .line 811
    :pswitch_1e
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 813
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 816
    move-result-wide v5

    .line 817
    invoke-virtual {v2, v9, v5, v6}, Landroidx/datastore/preferences/protobuf/w1;->e(Ljava/lang/Object;J)Ljava/util/List;

    .line 820
    move-result-object v2

    .line 821
    invoke-interface {v4, v2}, Landroidx/datastore/preferences/protobuf/l3;->x(Ljava/util/List;)V

    .line 824
    goto/16 :goto_d

    .line 826
    :pswitch_1f
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 828
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 831
    move-result-wide v5

    .line 832
    invoke-virtual {v2, v9, v5, v6}, Landroidx/datastore/preferences/protobuf/w1;->e(Ljava/lang/Object;J)Ljava/util/List;

    .line 835
    move-result-object v2

    .line 836
    invoke-interface {v4, v2}, Landroidx/datastore/preferences/protobuf/l3;->y(Ljava/util/List;)V

    .line 839
    goto/16 :goto_d

    .line 841
    :pswitch_20
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 843
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 846
    move-result-wide v5

    .line 847
    invoke-virtual {v2, v9, v5, v6}, Landroidx/datastore/preferences/protobuf/w1;->e(Ljava/lang/Object;J)Ljava/util/List;

    .line 850
    move-result-object v2

    .line 851
    invoke-interface {v4, v2}, Landroidx/datastore/preferences/protobuf/l3;->o(Ljava/util/List;)V

    .line 854
    goto/16 :goto_d

    .line 856
    :pswitch_21
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 858
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 861
    move-result-wide v5

    .line 862
    invoke-virtual {v2, v9, v5, v6}, Landroidx/datastore/preferences/protobuf/w1;->e(Ljava/lang/Object;J)Ljava/util/List;

    .line 865
    move-result-object v2

    .line 866
    invoke-interface {v4, v2}, Landroidx/datastore/preferences/protobuf/l3;->s(Ljava/util/List;)V

    .line 869
    goto/16 :goto_d

    .line 871
    :pswitch_22
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 873
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 876
    move-result-wide v5

    .line 877
    invoke-virtual {v2, v9, v5, v6}, Landroidx/datastore/preferences/protobuf/w1;->e(Ljava/lang/Object;J)Ljava/util/List;

    .line 880
    move-result-object v2

    .line 881
    invoke-interface {v4, v2}, Landroidx/datastore/preferences/protobuf/l3;->a(Ljava/util/List;)V

    .line 884
    goto/16 :goto_d

    .line 886
    :pswitch_23
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 888
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 891
    move-result-wide v5

    .line 892
    invoke-virtual {v2, v9, v5, v6}, Landroidx/datastore/preferences/protobuf/w1;->e(Ljava/lang/Object;J)Ljava/util/List;

    .line 895
    move-result-object v2

    .line 896
    invoke-interface {v4, v2}, Landroidx/datastore/preferences/protobuf/l3;->h(Ljava/util/List;)V

    .line 899
    goto/16 :goto_d

    .line 901
    :pswitch_24
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 903
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 906
    move-result-wide v5

    .line 907
    invoke-virtual {v2, v9, v5, v6}, Landroidx/datastore/preferences/protobuf/w1;->e(Ljava/lang/Object;J)Ljava/util/List;

    .line 910
    move-result-object v2

    .line 911
    invoke-interface {v4, v2}, Landroidx/datastore/preferences/protobuf/l3;->j(Ljava/util/List;)V

    .line 914
    goto/16 :goto_d

    .line 916
    :pswitch_25
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 918
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 921
    move-result-wide v5

    .line 922
    invoke-virtual {v2, v9, v5, v6}, Landroidx/datastore/preferences/protobuf/w1;->e(Ljava/lang/Object;J)Ljava/util/List;

    .line 925
    move-result-object v2

    .line 926
    invoke-interface {v4, v2}, Landroidx/datastore/preferences/protobuf/l3;->v(Ljava/util/List;)V

    .line 929
    goto/16 :goto_d

    .line 931
    :pswitch_26
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 933
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 936
    move-result-wide v6

    .line 937
    invoke-virtual {v5, v9, v6, v7}, Landroidx/datastore/preferences/protobuf/w1;->e(Ljava/lang/Object;J)Ljava/util/List;

    .line 940
    move-result-object v5

    .line 941
    invoke-interface {v4, v5}, Landroidx/datastore/preferences/protobuf/l3;->z(Ljava/util/List;)V

    .line 944
    invoke-direct {p0, v3}, Landroidx/datastore/preferences/protobuf/o2;->r(I)Landroidx/datastore/preferences/protobuf/p1$e;

    .line 947
    move-result-object v3

    .line 948
    invoke-static {v2, v5, v3, v11, p1}, Landroidx/datastore/preferences/protobuf/p3;->C(ILjava/util/List;Landroidx/datastore/preferences/protobuf/p1$e;Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/m4;)Ljava/lang/Object;

    .line 951
    move-result-object v7

    .line 952
    goto/16 :goto_e

    .line 954
    :pswitch_27
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 956
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 959
    move-result-wide v5

    .line 960
    invoke-virtual {v2, v9, v5, v6}, Landroidx/datastore/preferences/protobuf/w1;->e(Ljava/lang/Object;J)Ljava/util/List;

    .line 963
    move-result-object v2

    .line 964
    invoke-interface {v4, v2}, Landroidx/datastore/preferences/protobuf/l3;->D(Ljava/util/List;)V

    .line 967
    goto/16 :goto_d

    .line 969
    :pswitch_28
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 971
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 974
    move-result-wide v5

    .line 975
    invoke-virtual {v2, v9, v5, v6}, Landroidx/datastore/preferences/protobuf/w1;->e(Ljava/lang/Object;J)Ljava/util/List;

    .line 978
    move-result-object v2

    .line 979
    invoke-interface {v4, v2}, Landroidx/datastore/preferences/protobuf/l3;->r(Ljava/util/List;)V

    .line 982
    goto/16 :goto_d

    .line 984
    :pswitch_29
    invoke-direct {p0, v3}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 987
    move-result-object v5
    :try_end_c
    .catch Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_c .. :try_end_c} :catch_2
    .catchall {:try_start_c .. :try_end_c} :catchall_2

    .line 988
    move-object v1, p0

    .line 989
    move v3, v6

    .line 990
    move-object v2, v9

    .line 991
    move-object/from16 v6, p5

    .line 993
    :try_start_d
    invoke-direct/range {v1 .. v6}, Landroidx/datastore/preferences/protobuf/o2;->j0(Ljava/lang/Object;ILandroidx/datastore/preferences/protobuf/l3;Landroidx/datastore/preferences/protobuf/n3;Landroidx/datastore/preferences/protobuf/s0;)V
    :try_end_d
    .catch Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_d .. :try_end_d} :catch_4
    .catchall {:try_start_d .. :try_end_d} :catchall_4

    .line 996
    move-object v9, v2

    .line 997
    move-object v5, v6

    .line 998
    goto/16 :goto_10

    .line 1000
    :catch_4
    move-object v9, v2

    .line 1001
    move-object v5, v6

    .line 1002
    goto/16 :goto_8

    .line 1004
    :pswitch_2a
    :try_start_e
    invoke-direct {p0, v9, v6, v4}, Landroidx/datastore/preferences/protobuf/o2;->l0(Ljava/lang/Object;ILandroidx/datastore/preferences/protobuf/l3;)V

    .line 1007
    goto/16 :goto_10

    .line 1009
    :pswitch_2b
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 1011
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 1014
    move-result-wide v6

    .line 1015
    invoke-virtual {v2, v9, v6, v7}, Landroidx/datastore/preferences/protobuf/w1;->e(Ljava/lang/Object;J)Ljava/util/List;

    .line 1018
    move-result-object v2

    .line 1019
    invoke-interface {v4, v2}, Landroidx/datastore/preferences/protobuf/l3;->f(Ljava/util/List;)V

    .line 1022
    goto/16 :goto_10

    .line 1024
    :pswitch_2c
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 1026
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 1029
    move-result-wide v6

    .line 1030
    invoke-virtual {v2, v9, v6, v7}, Landroidx/datastore/preferences/protobuf/w1;->e(Ljava/lang/Object;J)Ljava/util/List;

    .line 1033
    move-result-object v2

    .line 1034
    invoke-interface {v4, v2}, Landroidx/datastore/preferences/protobuf/l3;->l(Ljava/util/List;)V

    .line 1037
    goto/16 :goto_10

    .line 1039
    :pswitch_2d
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 1041
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 1044
    move-result-wide v6

    .line 1045
    invoke-virtual {v2, v9, v6, v7}, Landroidx/datastore/preferences/protobuf/w1;->e(Ljava/lang/Object;J)Ljava/util/List;

    .line 1048
    move-result-object v2

    .line 1049
    invoke-interface {v4, v2}, Landroidx/datastore/preferences/protobuf/l3;->C(Ljava/util/List;)V

    .line 1052
    goto/16 :goto_10

    .line 1054
    :pswitch_2e
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 1056
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 1059
    move-result-wide v6

    .line 1060
    invoke-virtual {v2, v9, v6, v7}, Landroidx/datastore/preferences/protobuf/w1;->e(Ljava/lang/Object;J)Ljava/util/List;

    .line 1063
    move-result-object v2

    .line 1064
    invoke-interface {v4, v2}, Landroidx/datastore/preferences/protobuf/l3;->k(Ljava/util/List;)V

    .line 1067
    goto/16 :goto_10

    .line 1069
    :pswitch_2f
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 1071
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 1074
    move-result-wide v6

    .line 1075
    invoke-virtual {v2, v9, v6, v7}, Landroidx/datastore/preferences/protobuf/w1;->e(Ljava/lang/Object;J)Ljava/util/List;

    .line 1078
    move-result-object v2

    .line 1079
    invoke-interface {v4, v2}, Landroidx/datastore/preferences/protobuf/l3;->x(Ljava/util/List;)V

    .line 1082
    goto/16 :goto_10

    .line 1084
    :pswitch_30
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 1086
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 1089
    move-result-wide v6

    .line 1090
    invoke-virtual {v2, v9, v6, v7}, Landroidx/datastore/preferences/protobuf/w1;->e(Ljava/lang/Object;J)Ljava/util/List;

    .line 1093
    move-result-object v2

    .line 1094
    invoke-interface {v4, v2}, Landroidx/datastore/preferences/protobuf/l3;->y(Ljava/util/List;)V

    .line 1097
    goto/16 :goto_10

    .line 1099
    :pswitch_31
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 1101
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 1104
    move-result-wide v6

    .line 1105
    invoke-virtual {v2, v9, v6, v7}, Landroidx/datastore/preferences/protobuf/w1;->e(Ljava/lang/Object;J)Ljava/util/List;

    .line 1108
    move-result-object v2

    .line 1109
    invoke-interface {v4, v2}, Landroidx/datastore/preferences/protobuf/l3;->o(Ljava/util/List;)V

    .line 1112
    goto/16 :goto_10

    .line 1114
    :pswitch_32
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 1116
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 1119
    move-result-wide v6

    .line 1120
    invoke-virtual {v2, v9, v6, v7}, Landroidx/datastore/preferences/protobuf/w1;->e(Ljava/lang/Object;J)Ljava/util/List;

    .line 1123
    move-result-object v2

    .line 1124
    invoke-interface {v4, v2}, Landroidx/datastore/preferences/protobuf/l3;->s(Ljava/util/List;)V

    .line 1127
    goto/16 :goto_10

    .line 1129
    :pswitch_33
    invoke-direct {p0, v9, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1132
    move-result v2

    .line 1133
    if-eqz v2, :cond_f

    .line 1135
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 1138
    move-result-wide v12

    .line 1139
    invoke-static {v9, v12, v13}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1142
    move-result-object v2

    .line 1143
    invoke-direct {p0, v3}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 1146
    move-result-object v3

    .line 1147
    invoke-interface {v4, v3, v5}, Landroidx/datastore/preferences/protobuf/l3;->J(Landroidx/datastore/preferences/protobuf/n3;Landroidx/datastore/preferences/protobuf/s0;)Ljava/lang/Object;

    .line 1150
    move-result-object v3

    .line 1151
    invoke-static {v2, v3}, Landroidx/datastore/preferences/protobuf/p1;->v(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1154
    move-result-object v2

    .line 1155
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 1158
    move-result-wide v6

    .line 1159
    invoke-static {v9, v6, v7, v2}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 1162
    goto/16 :goto_10

    .line 1164
    :cond_f
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 1167
    move-result-wide v6

    .line 1168
    invoke-direct {p0, v3}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 1171
    move-result-object v2

    .line 1172
    invoke-interface {v4, v2, v5}, Landroidx/datastore/preferences/protobuf/l3;->J(Landroidx/datastore/preferences/protobuf/n3;Landroidx/datastore/preferences/protobuf/s0;)Ljava/lang/Object;

    .line 1175
    move-result-object v2

    .line 1176
    invoke-static {v9, v6, v7, v2}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 1179
    invoke-direct {p0, v9, v3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 1182
    goto/16 :goto_10

    .line 1184
    :pswitch_34
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 1187
    move-result-wide v6

    .line 1188
    invoke-interface {v4}, Landroidx/datastore/preferences/protobuf/l3;->F()J

    .line 1191
    move-result-wide v12

    .line 1192
    invoke-static {v9, v6, v7, v12, v13}, Landroidx/datastore/preferences/protobuf/q4;->o0(Ljava/lang/Object;JJ)V

    .line 1195
    invoke-direct {p0, v9, v3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 1198
    goto/16 :goto_10

    .line 1200
    :pswitch_35
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 1203
    move-result-wide v6

    .line 1204
    invoke-interface {v4}, Landroidx/datastore/preferences/protobuf/l3;->e()I

    .line 1207
    move-result v2

    .line 1208
    invoke-static {v9, v6, v7, v2}, Landroidx/datastore/preferences/protobuf/q4;->l0(Ljava/lang/Object;JI)V

    .line 1211
    invoke-direct {p0, v9, v3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 1214
    goto/16 :goto_10

    .line 1216
    :pswitch_36
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 1219
    move-result-wide v6

    .line 1220
    invoke-interface {v4}, Landroidx/datastore/preferences/protobuf/l3;->b()J

    .line 1223
    move-result-wide v12

    .line 1224
    invoke-static {v9, v6, v7, v12, v13}, Landroidx/datastore/preferences/protobuf/q4;->o0(Ljava/lang/Object;JJ)V

    .line 1227
    invoke-direct {p0, v9, v3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 1230
    goto/16 :goto_10

    .line 1232
    :pswitch_37
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 1235
    move-result-wide v6

    .line 1236
    invoke-interface {v4}, Landroidx/datastore/preferences/protobuf/l3;->H()I

    .line 1239
    move-result v2

    .line 1240
    invoke-static {v9, v6, v7, v2}, Landroidx/datastore/preferences/protobuf/q4;->l0(Ljava/lang/Object;JI)V

    .line 1243
    invoke-direct {p0, v9, v3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 1246
    goto/16 :goto_10

    .line 1248
    :pswitch_38
    invoke-interface {v4}, Landroidx/datastore/preferences/protobuf/l3;->d()I

    .line 1251
    move-result v7

    .line 1252
    invoke-direct {p0, v3}, Landroidx/datastore/preferences/protobuf/o2;->r(I)Landroidx/datastore/preferences/protobuf/p1$e;

    .line 1255
    move-result-object v12

    .line 1256
    if-eqz v12, :cond_11

    .line 1258
    invoke-interface {v12, v7}, Landroidx/datastore/preferences/protobuf/p1$e;->a(I)Z

    .line 1261
    move-result v12

    .line 1262
    if-eqz v12, :cond_10

    .line 1264
    goto :goto_f

    .line 1265
    :cond_10
    invoke-static {v2, v7, v11, p1}, Landroidx/datastore/preferences/protobuf/p3;->Q(IILjava/lang/Object;Landroidx/datastore/preferences/protobuf/m4;)Ljava/lang/Object;

    .line 1268
    move-result-object v7

    .line 1269
    goto/16 :goto_0

    .line 1271
    :cond_11
    :goto_f
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 1274
    move-result-wide v12

    .line 1275
    invoke-static {v9, v12, v13, v7}, Landroidx/datastore/preferences/protobuf/q4;->l0(Ljava/lang/Object;JI)V

    .line 1278
    invoke-direct {p0, v9, v3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 1281
    goto/16 :goto_10

    .line 1283
    :pswitch_39
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 1286
    move-result-wide v6

    .line 1287
    invoke-interface {v4}, Landroidx/datastore/preferences/protobuf/l3;->c()I

    .line 1290
    move-result v2

    .line 1291
    invoke-static {v9, v6, v7, v2}, Landroidx/datastore/preferences/protobuf/q4;->l0(Ljava/lang/Object;JI)V

    .line 1294
    invoke-direct {p0, v9, v3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 1297
    goto/16 :goto_10

    .line 1299
    :pswitch_3a
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 1302
    move-result-wide v6

    .line 1303
    invoke-interface {v4}, Landroidx/datastore/preferences/protobuf/l3;->g()Landroidx/datastore/preferences/protobuf/w;

    .line 1306
    move-result-object v2

    .line 1307
    invoke-static {v9, v6, v7, v2}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 1310
    invoke-direct {p0, v9, v3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 1313
    goto/16 :goto_10

    .line 1315
    :pswitch_3b
    invoke-direct {p0, v9, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1318
    move-result v2

    .line 1319
    if-eqz v2, :cond_12

    .line 1321
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 1324
    move-result-wide v12

    .line 1325
    invoke-static {v9, v12, v13}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1328
    move-result-object v2

    .line 1329
    invoke-direct {p0, v3}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 1332
    move-result-object v3

    .line 1333
    invoke-interface {v4, v3, v5}, Landroidx/datastore/preferences/protobuf/l3;->M(Landroidx/datastore/preferences/protobuf/n3;Landroidx/datastore/preferences/protobuf/s0;)Ljava/lang/Object;

    .line 1336
    move-result-object v3

    .line 1337
    invoke-static {v2, v3}, Landroidx/datastore/preferences/protobuf/p1;->v(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1340
    move-result-object v2

    .line 1341
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 1344
    move-result-wide v6

    .line 1345
    invoke-static {v9, v6, v7, v2}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 1348
    goto/16 :goto_10

    .line 1350
    :cond_12
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 1353
    move-result-wide v6

    .line 1354
    invoke-direct {p0, v3}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 1357
    move-result-object v2

    .line 1358
    invoke-interface {v4, v2, v5}, Landroidx/datastore/preferences/protobuf/l3;->M(Landroidx/datastore/preferences/protobuf/n3;Landroidx/datastore/preferences/protobuf/s0;)Ljava/lang/Object;

    .line 1361
    move-result-object v2

    .line 1362
    invoke-static {v9, v6, v7, v2}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 1365
    invoke-direct {p0, v9, v3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 1368
    goto/16 :goto_10

    .line 1370
    :pswitch_3c
    invoke-direct {p0, v9, v6, v4}, Landroidx/datastore/preferences/protobuf/o2;->k0(Ljava/lang/Object;ILandroidx/datastore/preferences/protobuf/l3;)V

    .line 1373
    invoke-direct {p0, v9, v3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 1376
    goto/16 :goto_10

    .line 1378
    :pswitch_3d
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 1381
    move-result-wide v6

    .line 1382
    invoke-interface {v4}, Landroidx/datastore/preferences/protobuf/l3;->w()Z

    .line 1385
    move-result v2

    .line 1386
    invoke-static {v9, v6, v7, v2}, Landroidx/datastore/preferences/protobuf/q4;->X(Ljava/lang/Object;JZ)V

    .line 1389
    invoke-direct {p0, v9, v3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 1392
    goto :goto_10

    .line 1393
    :pswitch_3e
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 1396
    move-result-wide v6

    .line 1397
    invoke-interface {v4}, Landroidx/datastore/preferences/protobuf/l3;->E()I

    .line 1400
    move-result v2

    .line 1401
    invoke-static {v9, v6, v7, v2}, Landroidx/datastore/preferences/protobuf/q4;->l0(Ljava/lang/Object;JI)V

    .line 1404
    invoke-direct {p0, v9, v3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 1407
    goto :goto_10

    .line 1408
    :pswitch_3f
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 1411
    move-result-wide v6

    .line 1412
    invoke-interface {v4}, Landroidx/datastore/preferences/protobuf/l3;->u()J

    .line 1415
    move-result-wide v12

    .line 1416
    invoke-static {v9, v6, v7, v12, v13}, Landroidx/datastore/preferences/protobuf/q4;->o0(Ljava/lang/Object;JJ)V

    .line 1419
    invoke-direct {p0, v9, v3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 1422
    goto :goto_10

    .line 1423
    :pswitch_40
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 1426
    move-result-wide v6

    .line 1427
    invoke-interface {v4}, Landroidx/datastore/preferences/protobuf/l3;->B()I

    .line 1430
    move-result v2

    .line 1431
    invoke-static {v9, v6, v7, v2}, Landroidx/datastore/preferences/protobuf/q4;->l0(Ljava/lang/Object;JI)V

    .line 1434
    invoke-direct {p0, v9, v3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 1437
    goto :goto_10

    .line 1438
    :pswitch_41
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 1441
    move-result-wide v6

    .line 1442
    invoke-interface {v4}, Landroidx/datastore/preferences/protobuf/l3;->i()J

    .line 1445
    move-result-wide v12

    .line 1446
    invoke-static {v9, v6, v7, v12, v13}, Landroidx/datastore/preferences/protobuf/q4;->o0(Ljava/lang/Object;JJ)V

    .line 1449
    invoke-direct {p0, v9, v3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 1452
    goto :goto_10

    .line 1453
    :pswitch_42
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 1456
    move-result-wide v6

    .line 1457
    invoke-interface {v4}, Landroidx/datastore/preferences/protobuf/l3;->t()J

    .line 1460
    move-result-wide v12

    .line 1461
    invoke-static {v9, v6, v7, v12, v13}, Landroidx/datastore/preferences/protobuf/q4;->o0(Ljava/lang/Object;JJ)V

    .line 1464
    invoke-direct {p0, v9, v3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 1467
    goto :goto_10

    .line 1468
    :pswitch_43
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 1471
    move-result-wide v6

    .line 1472
    invoke-interface {v4}, Landroidx/datastore/preferences/protobuf/l3;->readFloat()F

    .line 1475
    move-result v2

    .line 1476
    invoke-static {v9, v6, v7, v2}, Landroidx/datastore/preferences/protobuf/q4;->i0(Ljava/lang/Object;JF)V

    .line 1479
    invoke-direct {p0, v9, v3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 1482
    goto :goto_10

    .line 1483
    :pswitch_44
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->U(I)J

    .line 1486
    move-result-wide v6

    .line 1487
    invoke-interface {v4}, Landroidx/datastore/preferences/protobuf/l3;->readDouble()D

    .line 1490
    move-result-wide v12

    .line 1491
    invoke-static {v9, v6, v7, v12, v13}, Landroidx/datastore/preferences/protobuf/q4;->g0(Ljava/lang/Object;JD)V

    .line 1494
    invoke-direct {p0, v9, v3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V
    :try_end_e
    .catch Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_e .. :try_end_e} :catch_0
    .catchall {:try_start_e .. :try_end_e} :catchall_2

    .line 1497
    :goto_10
    move-object v7, v11

    .line 1498
    goto/16 :goto_0

    .line 1500
    :catch_5
    :goto_11
    :try_start_f
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1503
    if-nez v7, :cond_13

    .line 1505
    invoke-virtual {p1, v9}, Landroidx/datastore/preferences/protobuf/m4;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1508
    move-result-object v2

    .line 1509
    move-object v7, v2

    .line 1510
    :cond_13
    invoke-virtual {p1, v7, v4}, Landroidx/datastore/preferences/protobuf/m4;->m(Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/l3;)Z

    .line 1513
    move-result v2
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_0

    .line 1514
    if-nez v2, :cond_0

    .line 1516
    iget v0, p0, Landroidx/datastore/preferences/protobuf/o2;->k:I

    .line 1518
    :goto_12
    iget v2, p0, Landroidx/datastore/preferences/protobuf/o2;->l:I

    .line 1520
    if-ge v0, v2, :cond_14

    .line 1522
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->j:[I

    .line 1524
    aget v2, v2, v0

    .line 1526
    invoke-direct {p0, v9, v2, v7, p1}, Landroidx/datastore/preferences/protobuf/o2;->o(Ljava/lang/Object;ILjava/lang/Object;Landroidx/datastore/preferences/protobuf/m4;)Ljava/lang/Object;

    .line 1529
    move-result-object v7

    .line 1530
    add-int/lit8 v0, v0, 0x1

    .line 1532
    goto :goto_12

    .line 1533
    :cond_14
    if-eqz v7, :cond_15

    .line 1535
    goto/16 :goto_2

    .line 1537
    :cond_15
    :goto_13
    return-void

    .line 1538
    :goto_14
    iget v2, p0, Landroidx/datastore/preferences/protobuf/o2;->k:I

    .line 1540
    :goto_15
    iget v3, p0, Landroidx/datastore/preferences/protobuf/o2;->l:I

    .line 1542
    if-ge v2, v3, :cond_16

    .line 1544
    iget-object v3, p0, Landroidx/datastore/preferences/protobuf/o2;->j:[I

    .line 1546
    aget v3, v3, v2

    .line 1548
    invoke-direct {p0, v9, v3, v7, p1}, Landroidx/datastore/preferences/protobuf/o2;->o(Ljava/lang/Object;ILjava/lang/Object;Landroidx/datastore/preferences/protobuf/m4;)Ljava/lang/Object;

    .line 1551
    move-result-object v7

    .line 1552
    add-int/lit8 v2, v2, 0x1

    .line 1554
    goto :goto_15

    .line 1555
    :cond_16
    if-eqz v7, :cond_17

    .line 1557
    invoke-virtual {p1, v9, v7}, Landroidx/datastore/preferences/protobuf/m4;->o(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1560
    :cond_17
    throw v0

    .line 149
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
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

.method private final M(Ljava/lang/Object;ILjava/lang/Object;Landroidx/datastore/preferences/protobuf/s0;Landroidx/datastore/preferences/protobuf/l3;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "I",
            "Ljava/lang/Object;",
            "Landroidx/datastore/preferences/protobuf/s0;",
            "Landroidx/datastore/preferences/protobuf/l3;",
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
    invoke-direct {p0, p2}, Landroidx/datastore/preferences/protobuf/o2;->s0(I)I

    .line 4
    move-result p2

    .line 5
    const v0, 0xfffff

    .line 8
    and-int/2addr p2, v0

    .line 9
    int-to-long v0, p2

    .line 10
    invoke-static {p1, v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 13
    move-result-object p2

    .line 14
    if-nez p2, :cond_0

    .line 16
    iget-object p2, p0, Landroidx/datastore/preferences/protobuf/o2;->q:Landroidx/datastore/preferences/protobuf/d2;

    .line 18
    invoke-interface {p2, p3}, Landroidx/datastore/preferences/protobuf/d2;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    move-result-object p2

    .line 22
    invoke-static {p1, v0, v1, p2}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->q:Landroidx/datastore/preferences/protobuf/d2;

    .line 28
    invoke-interface {v2, p2}, Landroidx/datastore/preferences/protobuf/d2;->h(Ljava/lang/Object;)Z

    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_1

    .line 34
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->q:Landroidx/datastore/preferences/protobuf/d2;

    .line 36
    invoke-interface {v2, p3}, Landroidx/datastore/preferences/protobuf/d2;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    move-result-object v2

    .line 40
    iget-object v3, p0, Landroidx/datastore/preferences/protobuf/o2;->q:Landroidx/datastore/preferences/protobuf/d2;

    .line 42
    invoke-interface {v3, v2, p2}, Landroidx/datastore/preferences/protobuf/d2;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    invoke-static {p1, v0, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 48
    move-object p2, v2

    .line 49
    :cond_1
    :goto_0
    iget-object p1, p0, Landroidx/datastore/preferences/protobuf/o2;->q:Landroidx/datastore/preferences/protobuf/d2;

    .line 51
    invoke-interface {p1, p2}, Landroidx/datastore/preferences/protobuf/d2;->e(Ljava/lang/Object;)Ljava/util/Map;

    .line 54
    move-result-object p1

    .line 55
    iget-object p2, p0, Landroidx/datastore/preferences/protobuf/o2;->q:Landroidx/datastore/preferences/protobuf/d2;

    .line 57
    invoke-interface {p2, p3}, Landroidx/datastore/preferences/protobuf/d2;->b(Ljava/lang/Object;)Landroidx/datastore/preferences/protobuf/b2$b;

    .line 60
    move-result-object p2

    .line 61
    invoke-interface {p5, p1, p2, p4}, Landroidx/datastore/preferences/protobuf/l3;->Q(Ljava/util/Map;Landroidx/datastore/preferences/protobuf/b2$b;Landroidx/datastore/preferences/protobuf/s0;)V

    .line 64
    return-void
.end method

.method private N(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;I)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p3}, Landroidx/datastore/preferences/protobuf/o2;->s0(I)I

    .line 4
    move-result v0

    .line 5
    const v1, 0xfffff

    .line 8
    and-int/2addr v0, v1

    .line 9
    int-to-long v0, v0

    .line 10
    invoke-direct {p0, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 13
    move-result v2

    .line 14
    if-nez v2, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-static {p1, v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 20
    move-result-object v2

    .line 21
    invoke-static {p2, v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 24
    move-result-object p2

    .line 25
    if-eqz v2, :cond_1

    .line 27
    if-eqz p2, :cond_1

    .line 29
    invoke-static {v2, p2}, Landroidx/datastore/preferences/protobuf/p1;->v(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    move-result-object p2

    .line 33
    invoke-static {p1, v0, v1, p2}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 36
    invoke-direct {p0, p1, p3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 39
    return-void

    .line 40
    :cond_1
    if-eqz p2, :cond_2

    .line 42
    invoke-static {p1, v0, v1, p2}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 45
    invoke-direct {p0, p1, p3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 48
    :cond_2
    :goto_0
    return-void
.end method

.method private O(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;I)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p3}, Landroidx/datastore/preferences/protobuf/o2;->s0(I)I

    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 7
    aget v1, v1, p3

    .line 9
    const v2, 0xfffff

    .line 12
    and-int/2addr v0, v2

    .line 13
    int-to-long v2, v0

    .line 14
    invoke-direct {p0, p2, v1, p3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-static {p1, v2, v3}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 24
    move-result-object v0

    .line 25
    invoke-static {p2, v2, v3}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 28
    move-result-object p2

    .line 29
    if-eqz v0, :cond_1

    .line 31
    if-eqz p2, :cond_1

    .line 33
    invoke-static {v0, p2}, Landroidx/datastore/preferences/protobuf/p1;->v(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    move-result-object p2

    .line 37
    invoke-static {p1, v2, v3, p2}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 40
    invoke-direct {p0, p1, v1, p3}, Landroidx/datastore/preferences/protobuf/o2;->o0(Ljava/lang/Object;II)V

    .line 43
    return-void

    .line 44
    :cond_1
    if-eqz p2, :cond_2

    .line 46
    invoke-static {p1, v2, v3, p2}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 49
    invoke-direct {p0, p1, v1, p3}, Landroidx/datastore/preferences/protobuf/o2;->o0(Ljava/lang/Object;II)V

    .line 52
    :cond_2
    :goto_0
    return-void
.end method

.method private P(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;I)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p3}, Landroidx/datastore/preferences/protobuf/o2;->s0(I)I

    .line 4
    move-result v0

    .line 5
    const v1, 0xfffff

    .line 8
    and-int/2addr v1, v0

    .line 9
    int-to-long v1, v1

    .line 10
    iget-object v3, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 12
    aget v3, v3, p3

    .line 14
    invoke-static {v0}, Landroidx/datastore/preferences/protobuf/o2;->r0(I)I

    .line 17
    move-result v0

    .line 18
    packed-switch v0, :pswitch_data_0

    .line 21
    goto/16 :goto_0

    .line 23
    :pswitch_0
    invoke-direct {p0, p1, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->O(Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 26
    return-void

    .line 27
    :pswitch_1
    invoke-direct {p0, p2, v3, p3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 33
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 36
    move-result-object p2

    .line 37
    invoke-static {p1, v1, v2, p2}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 40
    invoke-direct {p0, p1, v3, p3}, Landroidx/datastore/preferences/protobuf/o2;->o0(Ljava/lang/Object;II)V

    .line 43
    return-void

    .line 44
    :pswitch_2
    invoke-direct {p0, p1, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->O(Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 47
    return-void

    .line 48
    :pswitch_3
    invoke-direct {p0, p2, v3, p3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_0

    .line 54
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 57
    move-result-object p2

    .line 58
    invoke-static {p1, v1, v2, p2}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 61
    invoke-direct {p0, p1, v3, p3}, Landroidx/datastore/preferences/protobuf/o2;->o0(Ljava/lang/Object;II)V

    .line 64
    return-void

    .line 65
    :pswitch_4
    iget-object p3, p0, Landroidx/datastore/preferences/protobuf/o2;->q:Landroidx/datastore/preferences/protobuf/d2;

    .line 67
    invoke-static {p3, p1, p2, v1, v2}, Landroidx/datastore/preferences/protobuf/p3;->I(Landroidx/datastore/preferences/protobuf/d2;Ljava/lang/Object;Ljava/lang/Object;J)V

    .line 70
    return-void

    .line 71
    :pswitch_5
    iget-object p3, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 73
    invoke-virtual {p3, p1, p2, v1, v2}, Landroidx/datastore/preferences/protobuf/w1;->d(Ljava/lang/Object;Ljava/lang/Object;J)V

    .line 76
    return-void

    .line 77
    :pswitch_6
    invoke-direct {p0, p1, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->N(Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 80
    return-void

    .line 81
    :pswitch_7
    invoke-direct {p0, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_0

    .line 87
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 90
    move-result-wide v3

    .line 91
    invoke-static {p1, v1, v2, v3, v4}, Landroidx/datastore/preferences/protobuf/q4;->o0(Ljava/lang/Object;JJ)V

    .line 94
    invoke-direct {p0, p1, p3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 97
    return-void

    .line 98
    :pswitch_8
    invoke-direct {p0, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 101
    move-result v0

    .line 102
    if-eqz v0, :cond_0

    .line 104
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 107
    move-result p2

    .line 108
    invoke-static {p1, v1, v2, p2}, Landroidx/datastore/preferences/protobuf/q4;->l0(Ljava/lang/Object;JI)V

    .line 111
    invoke-direct {p0, p1, p3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 114
    return-void

    .line 115
    :pswitch_9
    invoke-direct {p0, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 118
    move-result v0

    .line 119
    if-eqz v0, :cond_0

    .line 121
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 124
    move-result-wide v3

    .line 125
    invoke-static {p1, v1, v2, v3, v4}, Landroidx/datastore/preferences/protobuf/q4;->o0(Ljava/lang/Object;JJ)V

    .line 128
    invoke-direct {p0, p1, p3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 131
    return-void

    .line 132
    :pswitch_a
    invoke-direct {p0, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 135
    move-result v0

    .line 136
    if-eqz v0, :cond_0

    .line 138
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 141
    move-result p2

    .line 142
    invoke-static {p1, v1, v2, p2}, Landroidx/datastore/preferences/protobuf/q4;->l0(Ljava/lang/Object;JI)V

    .line 145
    invoke-direct {p0, p1, p3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 148
    return-void

    .line 149
    :pswitch_b
    invoke-direct {p0, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 152
    move-result v0

    .line 153
    if-eqz v0, :cond_0

    .line 155
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 158
    move-result p2

    .line 159
    invoke-static {p1, v1, v2, p2}, Landroidx/datastore/preferences/protobuf/q4;->l0(Ljava/lang/Object;JI)V

    .line 162
    invoke-direct {p0, p1, p3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 165
    return-void

    .line 166
    :pswitch_c
    invoke-direct {p0, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 169
    move-result v0

    .line 170
    if-eqz v0, :cond_0

    .line 172
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 175
    move-result p2

    .line 176
    invoke-static {p1, v1, v2, p2}, Landroidx/datastore/preferences/protobuf/q4;->l0(Ljava/lang/Object;JI)V

    .line 179
    invoke-direct {p0, p1, p3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 182
    return-void

    .line 183
    :pswitch_d
    invoke-direct {p0, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 186
    move-result v0

    .line 187
    if-eqz v0, :cond_0

    .line 189
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 192
    move-result-object p2

    .line 193
    invoke-static {p1, v1, v2, p2}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 196
    invoke-direct {p0, p1, p3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 199
    return-void

    .line 200
    :pswitch_e
    invoke-direct {p0, p1, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->N(Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 203
    return-void

    .line 204
    :pswitch_f
    invoke-direct {p0, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 207
    move-result v0

    .line 208
    if-eqz v0, :cond_0

    .line 210
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 213
    move-result-object p2

    .line 214
    invoke-static {p1, v1, v2, p2}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 217
    invoke-direct {p0, p1, p3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 220
    return-void

    .line 221
    :pswitch_10
    invoke-direct {p0, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 224
    move-result v0

    .line 225
    if-eqz v0, :cond_0

    .line 227
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->u(Ljava/lang/Object;J)Z

    .line 230
    move-result p2

    .line 231
    invoke-static {p1, v1, v2, p2}, Landroidx/datastore/preferences/protobuf/q4;->X(Ljava/lang/Object;JZ)V

    .line 234
    invoke-direct {p0, p1, p3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 237
    return-void

    .line 238
    :pswitch_11
    invoke-direct {p0, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 241
    move-result v0

    .line 242
    if-eqz v0, :cond_0

    .line 244
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 247
    move-result p2

    .line 248
    invoke-static {p1, v1, v2, p2}, Landroidx/datastore/preferences/protobuf/q4;->l0(Ljava/lang/Object;JI)V

    .line 251
    invoke-direct {p0, p1, p3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 254
    return-void

    .line 255
    :pswitch_12
    invoke-direct {p0, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 258
    move-result v0

    .line 259
    if-eqz v0, :cond_0

    .line 261
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 264
    move-result-wide v3

    .line 265
    invoke-static {p1, v1, v2, v3, v4}, Landroidx/datastore/preferences/protobuf/q4;->o0(Ljava/lang/Object;JJ)V

    .line 268
    invoke-direct {p0, p1, p3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 271
    return-void

    .line 272
    :pswitch_13
    invoke-direct {p0, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 275
    move-result v0

    .line 276
    if-eqz v0, :cond_0

    .line 278
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 281
    move-result p2

    .line 282
    invoke-static {p1, v1, v2, p2}, Landroidx/datastore/preferences/protobuf/q4;->l0(Ljava/lang/Object;JI)V

    .line 285
    invoke-direct {p0, p1, p3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 288
    return-void

    .line 289
    :pswitch_14
    invoke-direct {p0, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 292
    move-result v0

    .line 293
    if-eqz v0, :cond_0

    .line 295
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 298
    move-result-wide v3

    .line 299
    invoke-static {p1, v1, v2, v3, v4}, Landroidx/datastore/preferences/protobuf/q4;->o0(Ljava/lang/Object;JJ)V

    .line 302
    invoke-direct {p0, p1, p3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 305
    return-void

    .line 306
    :pswitch_15
    invoke-direct {p0, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 309
    move-result v0

    .line 310
    if-eqz v0, :cond_0

    .line 312
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 315
    move-result-wide v3

    .line 316
    invoke-static {p1, v1, v2, v3, v4}, Landroidx/datastore/preferences/protobuf/q4;->o0(Ljava/lang/Object;JJ)V

    .line 319
    invoke-direct {p0, p1, p3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 322
    return-void

    .line 323
    :pswitch_16
    invoke-direct {p0, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 326
    move-result v0

    .line 327
    if-eqz v0, :cond_0

    .line 329
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->F(Ljava/lang/Object;J)F

    .line 332
    move-result p2

    .line 333
    invoke-static {p1, v1, v2, p2}, Landroidx/datastore/preferences/protobuf/q4;->i0(Ljava/lang/Object;JF)V

    .line 336
    invoke-direct {p0, p1, p3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 339
    return-void

    .line 340
    :pswitch_17
    invoke-direct {p0, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 343
    move-result v0

    .line 344
    if-eqz v0, :cond_0

    .line 346
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->D(Ljava/lang/Object;J)D

    .line 349
    move-result-wide v3

    .line 350
    invoke-static {p1, v1, v2, v3, v4}, Landroidx/datastore/preferences/protobuf/q4;->g0(Ljava/lang/Object;JD)V

    .line 353
    invoke-direct {p0, p1, p3}, Landroidx/datastore/preferences/protobuf/o2;->n0(Ljava/lang/Object;I)V

    .line 356
    :cond_0
    :goto_0
    return-void

    .line 18
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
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
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method static Q(Ljava/lang/Class;Landroidx/datastore/preferences/protobuf/g2;Landroidx/datastore/preferences/protobuf/v2;Landroidx/datastore/preferences/protobuf/w1;Landroidx/datastore/preferences/protobuf/m4;Landroidx/datastore/preferences/protobuf/t0;Landroidx/datastore/preferences/protobuf/d2;)Landroidx/datastore/preferences/protobuf/o2;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Landroidx/datastore/preferences/protobuf/g2;",
            "Landroidx/datastore/preferences/protobuf/v2;",
            "Landroidx/datastore/preferences/protobuf/w1;",
            "Landroidx/datastore/preferences/protobuf/m4<",
            "**>;",
            "Landroidx/datastore/preferences/protobuf/t0<",
            "*>;",
            "Landroidx/datastore/preferences/protobuf/d2;",
            ")",
            "Landroidx/datastore/preferences/protobuf/o2<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of p0, p1, Landroidx/datastore/preferences/protobuf/k3;

    .line 3
    if-eqz p0, :cond_0

    .line 5
    check-cast p1, Landroidx/datastore/preferences/protobuf/k3;

    .line 7
    invoke-static/range {p1 .. p6}, Landroidx/datastore/preferences/protobuf/o2;->S(Landroidx/datastore/preferences/protobuf/k3;Landroidx/datastore/preferences/protobuf/v2;Landroidx/datastore/preferences/protobuf/w1;Landroidx/datastore/preferences/protobuf/m4;Landroidx/datastore/preferences/protobuf/t0;Landroidx/datastore/preferences/protobuf/d2;)Landroidx/datastore/preferences/protobuf/o2;

    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    check-cast p1, Landroidx/datastore/preferences/protobuf/z3;

    .line 14
    invoke-static/range {p1 .. p6}, Landroidx/datastore/preferences/protobuf/o2;->R(Landroidx/datastore/preferences/protobuf/z3;Landroidx/datastore/preferences/protobuf/v2;Landroidx/datastore/preferences/protobuf/w1;Landroidx/datastore/preferences/protobuf/m4;Landroidx/datastore/preferences/protobuf/t0;Landroidx/datastore/preferences/protobuf/d2;)Landroidx/datastore/preferences/protobuf/o2;

    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method static R(Landroidx/datastore/preferences/protobuf/z3;Landroidx/datastore/preferences/protobuf/v2;Landroidx/datastore/preferences/protobuf/w1;Landroidx/datastore/preferences/protobuf/m4;Landroidx/datastore/preferences/protobuf/t0;Landroidx/datastore/preferences/protobuf/d2;)Landroidx/datastore/preferences/protobuf/o2;
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/datastore/preferences/protobuf/z3;",
            "Landroidx/datastore/preferences/protobuf/v2;",
            "Landroidx/datastore/preferences/protobuf/w1;",
            "Landroidx/datastore/preferences/protobuf/m4<",
            "**>;",
            "Landroidx/datastore/preferences/protobuf/t0<",
            "*>;",
            "Landroidx/datastore/preferences/protobuf/d2;",
            ")",
            "Landroidx/datastore/preferences/protobuf/o2<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual/range {p0 .. p0}, Landroidx/datastore/preferences/protobuf/z3;->i()Landroidx/datastore/preferences/protobuf/f3;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/datastore/preferences/protobuf/f3;->PROTO3:Landroidx/datastore/preferences/protobuf/f3;

    .line 7
    const/4 v2, 0x1

    .line 8
    const/4 v3, 0x0

    .line 9
    if-ne v0, v1, :cond_0

    .line 11
    move v10, v2

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v10, v3

    .line 14
    :goto_0
    invoke-virtual/range {p0 .. p0}, Landroidx/datastore/preferences/protobuf/z3;->d()[Landroidx/datastore/preferences/protobuf/x0;

    .line 17
    move-result-object v0

    .line 18
    array-length v1, v0

    .line 19
    if-nez v1, :cond_1

    .line 21
    move v7, v3

    .line 22
    move v8, v7

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    aget-object v1, v0, v3

    .line 26
    invoke-virtual {v1}, Landroidx/datastore/preferences/protobuf/x0;->o()I

    .line 29
    move-result v1

    .line 30
    array-length v4, v0

    .line 31
    sub-int/2addr v4, v2

    .line 32
    aget-object v2, v0, v4

    .line 34
    invoke-virtual {v2}, Landroidx/datastore/preferences/protobuf/x0;->o()I

    .line 37
    move-result v2

    .line 38
    move v7, v1

    .line 39
    move v8, v2

    .line 40
    :goto_1
    array-length v1, v0

    .line 41
    mul-int/lit8 v2, v1, 0x3

    .line 43
    new-array v5, v2, [I

    .line 45
    mul-int/lit8 v1, v1, 0x2

    .line 47
    new-array v6, v1, [Ljava/lang/Object;

    .line 49
    array-length v1, v0

    .line 50
    move v2, v3

    .line 51
    move v4, v2

    .line 52
    move v9, v4

    .line 53
    :goto_2
    const/16 v11, 0x31

    .line 55
    const/16 v12, 0x12

    .line 57
    if-ge v2, v1, :cond_4

    .line 59
    aget-object v13, v0, v2

    .line 61
    invoke-virtual {v13}, Landroidx/datastore/preferences/protobuf/x0;->w()Landroidx/datastore/preferences/protobuf/d1;

    .line 64
    move-result-object v14

    .line 65
    sget-object v15, Landroidx/datastore/preferences/protobuf/d1;->MAP:Landroidx/datastore/preferences/protobuf/d1;

    .line 67
    if-ne v14, v15, :cond_2

    .line 69
    add-int/lit8 v4, v4, 0x1

    .line 71
    goto :goto_3

    .line 72
    :cond_2
    invoke-virtual {v13}, Landroidx/datastore/preferences/protobuf/x0;->w()Landroidx/datastore/preferences/protobuf/d1;

    .line 75
    move-result-object v14

    .line 76
    invoke-virtual {v14}, Landroidx/datastore/preferences/protobuf/d1;->id()I

    .line 79
    move-result v14

    .line 80
    if-lt v14, v12, :cond_3

    .line 82
    invoke-virtual {v13}, Landroidx/datastore/preferences/protobuf/x0;->w()Landroidx/datastore/preferences/protobuf/d1;

    .line 85
    move-result-object v12

    .line 86
    invoke-virtual {v12}, Landroidx/datastore/preferences/protobuf/d1;->id()I

    .line 89
    move-result v12

    .line 90
    if-gt v12, v11, :cond_3

    .line 92
    add-int/lit8 v9, v9, 0x1

    .line 94
    :cond_3
    :goto_3
    add-int/lit8 v2, v2, 0x1

    .line 96
    goto :goto_2

    .line 97
    :cond_4
    const/4 v1, 0x0

    .line 98
    if-lez v4, :cond_5

    .line 100
    new-array v2, v4, [I

    .line 102
    goto :goto_4

    .line 103
    :cond_5
    move-object v2, v1

    .line 104
    :goto_4
    if-lez v9, :cond_6

    .line 106
    new-array v1, v9, [I

    .line 108
    :cond_6
    invoke-virtual/range {p0 .. p0}, Landroidx/datastore/preferences/protobuf/z3;->c()[I

    .line 111
    move-result-object v4

    .line 112
    if-nez v4, :cond_7

    .line 114
    sget-object v4, Landroidx/datastore/preferences/protobuf/o2;->x:[I

    .line 116
    :cond_7
    move v9, v3

    .line 117
    move v13, v9

    .line 118
    move v14, v13

    .line 119
    move v15, v14

    .line 120
    move/from16 v16, v15

    .line 122
    :goto_5
    array-length v3, v0

    .line 123
    if-ge v9, v3, :cond_b

    .line 125
    aget-object v3, v0, v9

    .line 127
    invoke-virtual {v3}, Landroidx/datastore/preferences/protobuf/x0;->o()I

    .line 130
    move-result v11

    .line 131
    invoke-static {v3, v5, v13, v10, v6}, Landroidx/datastore/preferences/protobuf/o2;->q0(Landroidx/datastore/preferences/protobuf/x0;[IIZ[Ljava/lang/Object;)V

    .line 134
    array-length v12, v4

    .line 135
    if-ge v14, v12, :cond_8

    .line 137
    aget v12, v4, v14

    .line 139
    if-ne v12, v11, :cond_8

    .line 141
    add-int/lit8 v11, v14, 0x1

    .line 143
    aput v13, v4, v14

    .line 145
    move v14, v11

    .line 146
    :cond_8
    invoke-virtual {v3}, Landroidx/datastore/preferences/protobuf/x0;->w()Landroidx/datastore/preferences/protobuf/d1;

    .line 149
    move-result-object v11

    .line 150
    sget-object v12, Landroidx/datastore/preferences/protobuf/d1;->MAP:Landroidx/datastore/preferences/protobuf/d1;

    .line 152
    if-ne v11, v12, :cond_a

    .line 154
    add-int/lit8 v3, v15, 0x1

    .line 156
    aput v13, v2, v15

    .line 158
    move v15, v3

    .line 159
    :cond_9
    move/from16 v18, v13

    .line 161
    goto :goto_6

    .line 162
    :cond_a
    invoke-virtual {v3}, Landroidx/datastore/preferences/protobuf/x0;->w()Landroidx/datastore/preferences/protobuf/d1;

    .line 165
    move-result-object v11

    .line 166
    invoke-virtual {v11}, Landroidx/datastore/preferences/protobuf/d1;->id()I

    .line 169
    move-result v11

    .line 170
    const/16 v12, 0x12

    .line 172
    if-lt v11, v12, :cond_9

    .line 174
    invoke-virtual {v3}, Landroidx/datastore/preferences/protobuf/x0;->w()Landroidx/datastore/preferences/protobuf/d1;

    .line 177
    move-result-object v11

    .line 178
    invoke-virtual {v11}, Landroidx/datastore/preferences/protobuf/d1;->id()I

    .line 181
    move-result v11

    .line 182
    const/16 v12, 0x31

    .line 184
    if-gt v11, v12, :cond_9

    .line 186
    add-int/lit8 v11, v16, 0x1

    .line 188
    invoke-virtual {v3}, Landroidx/datastore/preferences/protobuf/x0;->n()Ljava/lang/reflect/Field;

    .line 191
    move-result-object v3

    .line 192
    move/from16 v18, v13

    .line 194
    invoke-static {v3}, Landroidx/datastore/preferences/protobuf/q4;->W(Ljava/lang/reflect/Field;)J

    .line 197
    move-result-wide v12

    .line 198
    long-to-int v3, v12

    .line 199
    aput v3, v1, v16

    .line 201
    move/from16 v16, v11

    .line 203
    :goto_6
    add-int/lit8 v9, v9, 0x1

    .line 205
    add-int/lit8 v13, v18, 0x3

    .line 207
    const/16 v11, 0x31

    .line 209
    const/16 v12, 0x12

    .line 211
    goto :goto_5

    .line 212
    :cond_b
    if-nez v2, :cond_c

    .line 214
    sget-object v2, Landroidx/datastore/preferences/protobuf/o2;->x:[I

    .line 216
    :cond_c
    if-nez v1, :cond_d

    .line 218
    sget-object v1, Landroidx/datastore/preferences/protobuf/o2;->x:[I

    .line 220
    :cond_d
    array-length v0, v4

    .line 221
    array-length v3, v2

    .line 222
    add-int/2addr v0, v3

    .line 223
    array-length v3, v1

    .line 224
    add-int/2addr v0, v3

    .line 225
    new-array v12, v0, [I

    .line 227
    array-length v0, v4

    .line 228
    const/4 v3, 0x0

    .line 229
    invoke-static {v4, v3, v12, v3, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 232
    array-length v0, v4

    .line 233
    array-length v9, v2

    .line 234
    invoke-static {v2, v3, v12, v0, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 237
    array-length v0, v4

    .line 238
    array-length v9, v2

    .line 239
    add-int/2addr v0, v9

    .line 240
    array-length v9, v1

    .line 241
    invoke-static {v1, v3, v12, v0, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 244
    new-instance v0, Landroidx/datastore/preferences/protobuf/o2;

    .line 246
    invoke-virtual/range {p0 .. p0}, Landroidx/datastore/preferences/protobuf/z3;->b()Landroidx/datastore/preferences/protobuf/i2;

    .line 249
    move-result-object v9

    .line 250
    array-length v13, v4

    .line 251
    array-length v1, v4

    .line 252
    array-length v2, v2

    .line 253
    add-int v14, v1, v2

    .line 255
    const/4 v11, 0x1

    .line 256
    move-object/from16 v15, p1

    .line 258
    move-object/from16 v16, p2

    .line 260
    move-object/from16 v17, p3

    .line 262
    move-object/from16 v18, p4

    .line 264
    move-object/from16 v19, p5

    .line 266
    move-object v4, v0

    .line 267
    invoke-direct/range {v4 .. v19}, Landroidx/datastore/preferences/protobuf/o2;-><init>([I[Ljava/lang/Object;IILandroidx/datastore/preferences/protobuf/i2;ZZ[IIILandroidx/datastore/preferences/protobuf/v2;Landroidx/datastore/preferences/protobuf/w1;Landroidx/datastore/preferences/protobuf/m4;Landroidx/datastore/preferences/protobuf/t0;Landroidx/datastore/preferences/protobuf/d2;)V

    .line 270
    return-object v4
.end method

.method static S(Landroidx/datastore/preferences/protobuf/k3;Landroidx/datastore/preferences/protobuf/v2;Landroidx/datastore/preferences/protobuf/w1;Landroidx/datastore/preferences/protobuf/m4;Landroidx/datastore/preferences/protobuf/t0;Landroidx/datastore/preferences/protobuf/d2;)Landroidx/datastore/preferences/protobuf/o2;
    .locals 36
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/datastore/preferences/protobuf/k3;",
            "Landroidx/datastore/preferences/protobuf/v2;",
            "Landroidx/datastore/preferences/protobuf/w1;",
            "Landroidx/datastore/preferences/protobuf/m4<",
            "**>;",
            "Landroidx/datastore/preferences/protobuf/t0<",
            "*>;",
            "Landroidx/datastore/preferences/protobuf/d2;",
            ")",
            "Landroidx/datastore/preferences/protobuf/o2<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual/range {p0 .. p0}, Landroidx/datastore/preferences/protobuf/k3;->i()Landroidx/datastore/preferences/protobuf/f3;

    move-result-object v0

    sget-object v1, Landroidx/datastore/preferences/protobuf/f3;->PROTO3:Landroidx/datastore/preferences/protobuf/f3;

    const/4 v2, 0x0

    if-ne v0, v1, :cond_0

    const/4 v10, 0x1

    goto :goto_0

    :cond_0
    move v10, v2

    .line 2
    :goto_0
    invoke-virtual/range {p0 .. p0}, Landroidx/datastore/preferences/protobuf/k3;->d()Ljava/lang/String;

    move-result-object v0

    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    .line 4
    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v4

    const v6, 0xd800

    if-lt v4, v6, :cond_2

    and-int/lit16 v4, v4, 0x1fff

    const/4 v7, 0x1

    const/16 v8, 0xd

    :goto_1
    add-int/lit8 v9, v7, 0x1

    .line 5
    invoke-virtual {v0, v7}, Ljava/lang/String;->charAt(I)C

    move-result v7

    if-lt v7, v6, :cond_1

    and-int/lit16 v7, v7, 0x1fff

    shl-int/2addr v7, v8

    or-int/2addr v4, v7

    add-int/lit8 v8, v8, 0xd

    move v7, v9

    goto :goto_1

    :cond_1
    shl-int/2addr v7, v8

    or-int/2addr v4, v7

    goto :goto_2

    :cond_2
    const/4 v9, 0x1

    :goto_2
    add-int/lit8 v7, v9, 0x1

    .line 6
    invoke-virtual {v0, v9}, Ljava/lang/String;->charAt(I)C

    move-result v8

    if-lt v8, v6, :cond_4

    and-int/lit16 v8, v8, 0x1fff

    const/16 v9, 0xd

    :goto_3
    add-int/lit8 v11, v7, 0x1

    .line 7
    invoke-virtual {v0, v7}, Ljava/lang/String;->charAt(I)C

    move-result v7

    if-lt v7, v6, :cond_3

    and-int/lit16 v7, v7, 0x1fff

    shl-int/2addr v7, v9

    or-int/2addr v8, v7

    add-int/lit8 v9, v9, 0xd

    move v7, v11

    goto :goto_3

    :cond_3
    shl-int/2addr v7, v9

    or-int/2addr v8, v7

    move v7, v11

    :cond_4
    if-nez v8, :cond_5

    .line 8
    sget-object v8, Landroidx/datastore/preferences/protobuf/o2;->x:[I

    move v9, v2

    move v11, v9

    move v13, v11

    move v14, v13

    move v15, v14

    move-object v12, v8

    move v8, v15

    goto/16 :goto_c

    :cond_5
    add-int/lit8 v8, v7, 0x1

    .line 9
    invoke-virtual {v0, v7}, Ljava/lang/String;->charAt(I)C

    move-result v7

    if-lt v7, v6, :cond_7

    and-int/lit16 v7, v7, 0x1fff

    const/16 v9, 0xd

    :goto_4
    add-int/lit8 v11, v8, 0x1

    .line 10
    invoke-virtual {v0, v8}, Ljava/lang/String;->charAt(I)C

    move-result v8

    if-lt v8, v6, :cond_6

    and-int/lit16 v8, v8, 0x1fff

    shl-int/2addr v8, v9

    or-int/2addr v7, v8

    add-int/lit8 v9, v9, 0xd

    move v8, v11

    goto :goto_4

    :cond_6
    shl-int/2addr v8, v9

    or-int/2addr v7, v8

    move v8, v11

    :cond_7
    add-int/lit8 v9, v8, 0x1

    .line 11
    invoke-virtual {v0, v8}, Ljava/lang/String;->charAt(I)C

    move-result v8

    if-lt v8, v6, :cond_9

    and-int/lit16 v8, v8, 0x1fff

    const/16 v11, 0xd

    :goto_5
    add-int/lit8 v12, v9, 0x1

    .line 12
    invoke-virtual {v0, v9}, Ljava/lang/String;->charAt(I)C

    move-result v9

    if-lt v9, v6, :cond_8

    and-int/lit16 v9, v9, 0x1fff

    shl-int/2addr v9, v11

    or-int/2addr v8, v9

    add-int/lit8 v11, v11, 0xd

    move v9, v12

    goto :goto_5

    :cond_8
    shl-int/2addr v9, v11

    or-int/2addr v8, v9

    move v9, v12

    :cond_9
    add-int/lit8 v11, v9, 0x1

    .line 13
    invoke-virtual {v0, v9}, Ljava/lang/String;->charAt(I)C

    move-result v9

    if-lt v9, v6, :cond_b

    and-int/lit16 v9, v9, 0x1fff

    const/16 v12, 0xd

    :goto_6
    add-int/lit8 v13, v11, 0x1

    .line 14
    invoke-virtual {v0, v11}, Ljava/lang/String;->charAt(I)C

    move-result v11

    if-lt v11, v6, :cond_a

    and-int/lit16 v11, v11, 0x1fff

    shl-int/2addr v11, v12

    or-int/2addr v9, v11

    add-int/lit8 v12, v12, 0xd

    move v11, v13

    goto :goto_6

    :cond_a
    shl-int/2addr v11, v12

    or-int/2addr v9, v11

    move v11, v13

    :cond_b
    add-int/lit8 v12, v11, 0x1

    .line 15
    invoke-virtual {v0, v11}, Ljava/lang/String;->charAt(I)C

    move-result v11

    if-lt v11, v6, :cond_d

    and-int/lit16 v11, v11, 0x1fff

    const/16 v13, 0xd

    :goto_7
    add-int/lit8 v14, v12, 0x1

    .line 16
    invoke-virtual {v0, v12}, Ljava/lang/String;->charAt(I)C

    move-result v12

    if-lt v12, v6, :cond_c

    and-int/lit16 v12, v12, 0x1fff

    shl-int/2addr v12, v13

    or-int/2addr v11, v12

    add-int/lit8 v13, v13, 0xd

    move v12, v14

    goto :goto_7

    :cond_c
    shl-int/2addr v12, v13

    or-int/2addr v11, v12

    move v12, v14

    :cond_d
    add-int/lit8 v13, v12, 0x1

    .line 17
    invoke-virtual {v0, v12}, Ljava/lang/String;->charAt(I)C

    move-result v12

    if-lt v12, v6, :cond_f

    and-int/lit16 v12, v12, 0x1fff

    const/16 v14, 0xd

    :goto_8
    add-int/lit8 v15, v13, 0x1

    .line 18
    invoke-virtual {v0, v13}, Ljava/lang/String;->charAt(I)C

    move-result v13

    if-lt v13, v6, :cond_e

    and-int/lit16 v13, v13, 0x1fff

    shl-int/2addr v13, v14

    or-int/2addr v12, v13

    add-int/lit8 v14, v14, 0xd

    move v13, v15

    goto :goto_8

    :cond_e
    shl-int/2addr v13, v14

    or-int/2addr v12, v13

    move v13, v15

    :cond_f
    add-int/lit8 v14, v13, 0x1

    .line 19
    invoke-virtual {v0, v13}, Ljava/lang/String;->charAt(I)C

    move-result v13

    if-lt v13, v6, :cond_11

    and-int/lit16 v13, v13, 0x1fff

    const/16 v15, 0xd

    :goto_9
    add-int/lit8 v16, v14, 0x1

    .line 20
    invoke-virtual {v0, v14}, Ljava/lang/String;->charAt(I)C

    move-result v14

    if-lt v14, v6, :cond_10

    and-int/lit16 v14, v14, 0x1fff

    shl-int/2addr v14, v15

    or-int/2addr v13, v14

    add-int/lit8 v15, v15, 0xd

    move/from16 v14, v16

    goto :goto_9

    :cond_10
    shl-int/2addr v14, v15

    or-int/2addr v13, v14

    move/from16 v14, v16

    :cond_11
    add-int/lit8 v15, v14, 0x1

    .line 21
    invoke-virtual {v0, v14}, Ljava/lang/String;->charAt(I)C

    move-result v14

    if-lt v14, v6, :cond_13

    and-int/lit16 v14, v14, 0x1fff

    const/16 v16, 0xd

    :goto_a
    add-int/lit8 v17, v15, 0x1

    .line 22
    invoke-virtual {v0, v15}, Ljava/lang/String;->charAt(I)C

    move-result v15

    if-lt v15, v6, :cond_12

    and-int/lit16 v15, v15, 0x1fff

    shl-int v15, v15, v16

    or-int/2addr v14, v15

    add-int/lit8 v16, v16, 0xd

    move/from16 v15, v17

    goto :goto_a

    :cond_12
    shl-int v15, v15, v16

    or-int/2addr v14, v15

    move/from16 v15, v17

    :cond_13
    add-int/lit8 v16, v15, 0x1

    .line 23
    invoke-virtual {v0, v15}, Ljava/lang/String;->charAt(I)C

    move-result v15

    if-lt v15, v6, :cond_15

    and-int/lit16 v15, v15, 0x1fff

    move/from16 v2, v16

    const/16 v16, 0xd

    :goto_b
    add-int/lit8 v18, v2, 0x1

    .line 24
    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v2

    if-lt v2, v6, :cond_14

    and-int/lit16 v2, v2, 0x1fff

    shl-int v2, v2, v16

    or-int/2addr v15, v2

    add-int/lit8 v16, v16, 0xd

    move/from16 v2, v18

    goto :goto_b

    :cond_14
    shl-int v2, v2, v16

    or-int/2addr v15, v2

    move/from16 v16, v18

    :cond_15
    add-int v2, v15, v13

    add-int/2addr v2, v14

    .line 25
    new-array v2, v2, [I

    mul-int/lit8 v14, v7, 0x2

    add-int/2addr v14, v8

    move v8, v11

    move v11, v12

    move-object v12, v2

    move v2, v7

    move/from16 v7, v16

    .line 26
    :goto_c
    sget-object v5, Landroidx/datastore/preferences/protobuf/o2;->z:Lsun/misc/Unsafe;

    .line 27
    invoke-virtual/range {p0 .. p0}, Landroidx/datastore/preferences/protobuf/k3;->c()[Ljava/lang/Object;

    move-result-object v18

    .line 28
    invoke-virtual/range {p0 .. p0}, Landroidx/datastore/preferences/protobuf/k3;->b()Landroidx/datastore/preferences/protobuf/i2;

    move-result-object v19

    invoke-virtual/range {v19 .. v19}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    mul-int/lit8 v6, v11, 0x3

    .line 29
    new-array v6, v6, [I

    move/from16 v21, v2

    const/4 v2, 0x2

    mul-int/2addr v11, v2

    .line 30
    new-array v11, v11, [Ljava/lang/Object;

    add-int/2addr v13, v15

    move/from16 v25, v13

    move/from16 v24, v15

    const/4 v2, 0x0

    const/16 v22, 0x0

    :goto_d
    if-ge v7, v1, :cond_34

    add-int/lit8 v26, v7, 0x1

    .line 31
    invoke-virtual {v0, v7}, Ljava/lang/String;->charAt(I)C

    move-result v7

    move/from16 v27, v1

    const v1, 0xd800

    if-lt v7, v1, :cond_17

    and-int/lit16 v7, v7, 0x1fff

    move/from16 v1, v26

    const/16 v26, 0xd

    :goto_e
    add-int/lit8 v28, v1, 0x1

    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    move-result v1

    move/from16 v29, v4

    const v4, 0xd800

    if-lt v1, v4, :cond_16

    and-int/lit16 v1, v1, 0x1fff

    shl-int v1, v1, v26

    or-int/2addr v7, v1

    add-int/lit8 v26, v26, 0xd

    move/from16 v1, v28

    move/from16 v4, v29

    goto :goto_e

    :cond_16
    shl-int v1, v1, v26

    or-int/2addr v7, v1

    move/from16 v1, v28

    goto :goto_f

    :cond_17
    move/from16 v29, v4

    move/from16 v1, v26

    :goto_f
    add-int/lit8 v4, v1, 0x1

    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    move-result v1

    move/from16 v26, v4

    const v4, 0xd800

    if-lt v1, v4, :cond_19

    and-int/lit16 v1, v1, 0x1fff

    move/from16 v4, v26

    const/16 v26, 0xd

    :goto_10
    add-int/lit8 v28, v4, 0x1

    .line 34
    invoke-virtual {v0, v4}, Ljava/lang/String;->charAt(I)C

    move-result v4

    move/from16 v30, v1

    const v1, 0xd800

    if-lt v4, v1, :cond_18

    and-int/lit16 v1, v4, 0x1fff

    shl-int v1, v1, v26

    or-int v1, v30, v1

    add-int/lit8 v26, v26, 0xd

    move/from16 v4, v28

    goto :goto_10

    :cond_18
    shl-int v1, v4, v26

    or-int v1, v30, v1

    move/from16 v4, v28

    goto :goto_11

    :cond_19
    move/from16 v4, v26

    :goto_11
    move-object/from16 v26, v6

    and-int/lit16 v6, v1, 0xff

    move/from16 v28, v7

    and-int/lit16 v7, v1, 0x400

    if-eqz v7, :cond_1a

    add-int/lit8 v7, v22, 0x1

    .line 35
    aput v2, v12, v22

    move/from16 v22, v7

    :cond_1a
    const/16 v7, 0x33

    move/from16 v32, v8

    if-lt v6, v7, :cond_23

    add-int/lit8 v7, v4, 0x1

    .line 36
    invoke-virtual {v0, v4}, Ljava/lang/String;->charAt(I)C

    move-result v4

    const v8, 0xd800

    if-lt v4, v8, :cond_1c

    and-int/lit16 v4, v4, 0x1fff

    const/16 v33, 0xd

    :goto_12
    add-int/lit8 v34, v7, 0x1

    .line 37
    invoke-virtual {v0, v7}, Ljava/lang/String;->charAt(I)C

    move-result v7

    if-lt v7, v8, :cond_1b

    and-int/lit16 v7, v7, 0x1fff

    shl-int v7, v7, v33

    or-int/2addr v4, v7

    add-int/lit8 v33, v33, 0xd

    move/from16 v7, v34

    const v8, 0xd800

    goto :goto_12

    :cond_1b
    shl-int v7, v7, v33

    or-int/2addr v4, v7

    move/from16 v7, v34

    :cond_1c
    add-int/lit8 v8, v6, -0x33

    move/from16 v33, v4

    const/16 v4, 0x9

    if-eq v8, v4, :cond_1d

    const/16 v4, 0x11

    if-ne v8, v4, :cond_1e

    :cond_1d
    move/from16 v30, v7

    const/4 v7, 0x2

    const/4 v8, 0x1

    goto :goto_14

    :cond_1e
    const/16 v4, 0xc

    if-ne v8, v4, :cond_20

    and-int/lit8 v4, v29, 0x1

    const/4 v8, 0x1

    if-ne v4, v8, :cond_1f

    const/4 v4, 0x3

    move/from16 v30, v7

    const/4 v7, 0x2

    .line 38
    invoke-static {v2, v4, v7, v8}, Landroidx/datastore/preferences/protobuf/n2;->a(IIII)I

    move-result v4

    add-int/lit8 v20, v14, 0x1

    aget-object v14, v18, v14

    aput-object v14, v11, v4

    move/from16 v14, v20

    goto :goto_15

    :cond_1f
    :goto_13
    move/from16 v30, v7

    const/4 v7, 0x2

    goto :goto_15

    :cond_20
    const/4 v8, 0x1

    goto :goto_13

    :goto_14
    const/4 v4, 0x3

    .line 39
    invoke-static {v2, v4, v7, v8}, Landroidx/datastore/preferences/protobuf/n2;->a(IIII)I

    move-result v4

    add-int/lit8 v8, v14, 0x1

    aget-object v14, v18, v14

    aput-object v14, v11, v4

    move v14, v8

    :goto_15
    mul-int/lit8 v4, v33, 0x2

    .line 40
    aget-object v7, v18, v4

    .line 41
    instance-of v8, v7, Ljava/lang/reflect/Field;

    if-eqz v8, :cond_21

    .line 42
    check-cast v7, Ljava/lang/reflect/Field;

    goto :goto_16

    .line 43
    :cond_21
    check-cast v7, Ljava/lang/String;

    invoke-static {v3, v7}, Landroidx/datastore/preferences/protobuf/o2;->m0(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v7

    .line 44
    aput-object v7, v18, v4

    .line 45
    :goto_16
    invoke-virtual {v5, v7}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    move-result-wide v7

    long-to-int v7, v7

    add-int/lit8 v4, v4, 0x1

    .line 46
    aget-object v8, v18, v4

    move/from16 v31, v4

    .line 47
    instance-of v4, v8, Ljava/lang/reflect/Field;

    if-eqz v4, :cond_22

    .line 48
    check-cast v8, Ljava/lang/reflect/Field;

    :goto_17
    move v4, v7

    goto :goto_18

    .line 49
    :cond_22
    check-cast v8, Ljava/lang/String;

    invoke-static {v3, v8}, Landroidx/datastore/preferences/protobuf/o2;->m0(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v8

    .line 50
    aput-object v8, v18, v31

    goto :goto_17

    .line 51
    :goto_18
    invoke-virtual {v5, v8}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    move-result-wide v7

    long-to-int v7, v7

    move/from16 v20, v10

    move v8, v14

    move/from16 v31, v30

    const/4 v14, 0x1

    const/16 v23, 0x2

    move/from16 v30, v9

    move v9, v7

    move v7, v4

    const/4 v4, 0x0

    goto/16 :goto_24

    :cond_23
    add-int/lit8 v7, v14, 0x1

    .line 52
    aget-object v8, v18, v14

    check-cast v8, Ljava/lang/String;

    invoke-static {v3, v8}, Landroidx/datastore/preferences/protobuf/o2;->m0(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v8

    move/from16 v33, v7

    const/16 v7, 0x9

    if-eq v6, v7, :cond_24

    const/16 v7, 0x11

    if-ne v6, v7, :cond_25

    :cond_24
    move/from16 v30, v9

    move/from16 v20, v10

    const/4 v9, 0x1

    const/4 v10, 0x2

    goto/16 :goto_1c

    :cond_25
    const/16 v7, 0x1b

    if-eq v6, v7, :cond_26

    const/16 v7, 0x31

    if-ne v6, v7, :cond_27

    :cond_26
    move/from16 v30, v9

    move/from16 v20, v10

    const/4 v9, 0x1

    const/4 v10, 0x2

    goto/16 :goto_1b

    :cond_27
    const/16 v7, 0xc

    if-eq v6, v7, :cond_2b

    const/16 v7, 0x1e

    if-eq v6, v7, :cond_2b

    const/16 v7, 0x2c

    if-ne v6, v7, :cond_28

    goto :goto_19

    :cond_28
    const/16 v7, 0x32

    if-ne v6, v7, :cond_2a

    add-int/lit8 v7, v24, 0x1

    .line 53
    aput v2, v12, v24

    .line 54
    div-int/lit8 v24, v2, 0x3

    const/16 v23, 0x2

    mul-int/lit8 v24, v24, 0x2

    add-int/lit8 v30, v14, 0x2

    aget-object v31, v18, v33

    aput-object v31, v11, v24

    move/from16 v31, v7

    and-int/lit16 v7, v1, 0x800

    if-eqz v7, :cond_29

    add-int/lit8 v24, v24, 0x1

    add-int/lit8 v7, v14, 0x3

    .line 55
    aget-object v14, v18, v30

    aput-object v14, v11, v24

    move/from16 v30, v9

    move/from16 v20, v10

    move/from16 v24, v31

    goto :goto_1e

    :cond_29
    move/from16 v20, v10

    move/from16 v7, v30

    move/from16 v24, v31

    move/from16 v30, v9

    goto :goto_1e

    :cond_2a
    move/from16 v30, v9

    move/from16 v20, v10

    const/4 v9, 0x1

    goto :goto_1d

    :cond_2b
    :goto_19
    and-int/lit8 v7, v29, 0x1

    move/from16 v30, v9

    const/4 v9, 0x1

    if-ne v7, v9, :cond_2c

    const/4 v7, 0x3

    move/from16 v20, v10

    const/4 v10, 0x2

    .line 56
    invoke-static {v2, v7, v10, v9}, Landroidx/datastore/preferences/protobuf/n2;->a(IIII)I

    move-result v7

    add-int/lit8 v14, v14, 0x2

    aget-object v23, v18, v33

    aput-object v23, v11, v7

    :goto_1a
    move v7, v14

    goto :goto_1e

    :cond_2c
    move/from16 v20, v10

    goto :goto_1d

    :goto_1b
    const/4 v7, 0x3

    .line 57
    invoke-static {v2, v7, v10, v9}, Landroidx/datastore/preferences/protobuf/n2;->a(IIII)I

    move-result v7

    add-int/lit8 v14, v14, 0x2

    aget-object v23, v18, v33

    aput-object v23, v11, v7

    goto :goto_1a

    :goto_1c
    const/4 v7, 0x3

    .line 58
    invoke-static {v2, v7, v10, v9}, Landroidx/datastore/preferences/protobuf/n2;->a(IIII)I

    move-result v7

    invoke-virtual {v8}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    move-result-object v10

    aput-object v10, v11, v7

    :goto_1d
    move/from16 v7, v33

    .line 59
    :goto_1e
    invoke-virtual {v5, v8}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    move-result-wide v9

    long-to-int v8, v9

    and-int/lit8 v9, v29, 0x1

    const/4 v14, 0x1

    if-ne v9, v14, :cond_30

    const/16 v9, 0x11

    if-gt v6, v9, :cond_30

    add-int/lit8 v9, v4, 0x1

    .line 60
    invoke-virtual {v0, v4}, Ljava/lang/String;->charAt(I)C

    move-result v4

    const v10, 0xd800

    if-lt v4, v10, :cond_2e

    and-int/lit16 v4, v4, 0x1fff

    const/16 v19, 0xd

    :goto_1f
    add-int/lit8 v31, v9, 0x1

    .line 61
    invoke-virtual {v0, v9}, Ljava/lang/String;->charAt(I)C

    move-result v9

    if-lt v9, v10, :cond_2d

    and-int/lit16 v9, v9, 0x1fff

    shl-int v9, v9, v19

    or-int/2addr v4, v9

    add-int/lit8 v19, v19, 0xd

    move/from16 v9, v31

    goto :goto_1f

    :cond_2d
    shl-int v9, v9, v19

    or-int/2addr v4, v9

    :goto_20
    const/16 v23, 0x2

    goto :goto_21

    :cond_2e
    move/from16 v31, v9

    goto :goto_20

    :goto_21
    mul-int/lit8 v9, v21, 0x2

    .line 62
    div-int/lit8 v19, v4, 0x20

    add-int v19, v19, v9

    .line 63
    aget-object v9, v18, v19

    .line 64
    instance-of v10, v9, Ljava/lang/reflect/Field;

    if-eqz v10, :cond_2f

    .line 65
    check-cast v9, Ljava/lang/reflect/Field;

    goto :goto_22

    .line 66
    :cond_2f
    check-cast v9, Ljava/lang/String;

    invoke-static {v3, v9}, Landroidx/datastore/preferences/protobuf/o2;->m0(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v9

    .line 67
    aput-object v9, v18, v19

    .line 68
    :goto_22
    invoke-virtual {v5, v9}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    move-result-wide v9

    long-to-int v9, v9

    .line 69
    rem-int/lit8 v4, v4, 0x20

    goto :goto_23

    :cond_30
    const/16 v23, 0x2

    move/from16 v31, v4

    const/4 v4, 0x0

    const/4 v9, 0x0

    :goto_23
    const/16 v10, 0x12

    if-lt v6, v10, :cond_31

    const/16 v10, 0x31

    if-gt v6, v10, :cond_31

    add-int/lit8 v10, v25, 0x1

    .line 70
    aput v8, v12, v25

    move/from16 v25, v8

    move v8, v7

    move/from16 v7, v25

    move/from16 v25, v10

    goto :goto_24

    :cond_31
    move/from16 v35, v8

    move v8, v7

    move/from16 v7, v35

    :goto_24
    add-int/lit8 v10, v2, 0x1

    .line 71
    aput v28, v26, v2

    add-int/lit8 v19, v2, 0x2

    and-int/lit16 v14, v1, 0x200

    if-eqz v14, :cond_32

    const/high16 v14, 0x20000000

    goto :goto_25

    :cond_32
    const/4 v14, 0x0

    :goto_25
    and-int/lit16 v1, v1, 0x100

    if-eqz v1, :cond_33

    const/high16 v1, 0x10000000

    goto :goto_26

    :cond_33
    const/4 v1, 0x0

    :goto_26
    or-int/2addr v1, v14

    shl-int/lit8 v6, v6, 0x14

    or-int/2addr v1, v6

    or-int/2addr v1, v7

    .line 72
    aput v1, v26, v10

    add-int/lit8 v2, v2, 0x3

    shl-int/lit8 v1, v4, 0x14

    or-int/2addr v1, v9

    .line 73
    aput v1, v26, v19

    move v14, v8

    move/from16 v10, v20

    move-object/from16 v6, v26

    move/from16 v1, v27

    move/from16 v4, v29

    move/from16 v9, v30

    move/from16 v7, v31

    move/from16 v8, v32

    goto/16 :goto_d

    :cond_34
    move-object/from16 v26, v6

    move/from16 v32, v8

    move/from16 v30, v9

    move/from16 v20, v10

    .line 74
    new-instance v4, Landroidx/datastore/preferences/protobuf/o2;

    .line 75
    invoke-virtual/range {p0 .. p0}, Landroidx/datastore/preferences/protobuf/k3;->b()Landroidx/datastore/preferences/protobuf/i2;

    move-result-object v9

    move-object v6, v11

    const/4 v11, 0x0

    move-object/from16 v16, p2

    move-object/from16 v17, p3

    move-object/from16 v18, p4

    move-object/from16 v19, p5

    move v14, v13

    move v13, v15

    move-object/from16 v5, v26

    move/from16 v7, v30

    move-object/from16 v15, p1

    invoke-direct/range {v4 .. v19}, Landroidx/datastore/preferences/protobuf/o2;-><init>([I[Ljava/lang/Object;IILandroidx/datastore/preferences/protobuf/i2;ZZ[IIILandroidx/datastore/preferences/protobuf/v2;Landroidx/datastore/preferences/protobuf/w1;Landroidx/datastore/preferences/protobuf/m4;Landroidx/datastore/preferences/protobuf/t0;Landroidx/datastore/preferences/protobuf/d2;)V

    return-object v4
.end method

.method private T(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 3
    aget p1, v0, p1

    .line 5
    return p1
.end method

.method private static U(I)J
    .locals 2

    .prologue
    .line 1
    const v0, 0xfffff

    .line 4
    and-int/2addr p0, v0

    .line 5
    int-to-long v0, p0

    .line 6
    return-wide v0
.end method

.method private static V(Ljava/lang/Object;J)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;J)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Boolean;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static W(Ljava/lang/Object;J)D
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;J)D"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Double;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Double;->doubleValue()D

    .line 10
    move-result-wide p0

    .line 11
    return-wide p0
.end method

.method private static X(Ljava/lang/Object;J)F
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;J)F"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Float;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static Y(Ljava/lang/Object;J)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;J)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Integer;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static Z(Ljava/lang/Object;J)J
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;J)J"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Long;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 10
    move-result-wide p0

    .line 11
    return-wide p0
.end method

.method private a0(Ljava/lang/Object;[BIIIJLandroidx/datastore/preferences/protobuf/l$b;)I
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(TT;[BIIIJ",
            "Landroidx/datastore/preferences/protobuf/l$b;",
            ")I"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-wide v2, p6

    .line 2
    sget-object v4, Landroidx/datastore/preferences/protobuf/o2;->z:Lsun/misc/Unsafe;

    .line 4
    invoke-direct {p0, p5}, Landroidx/datastore/preferences/protobuf/o2;->s(I)Ljava/lang/Object;

    .line 7
    move-result-object v5

    .line 8
    invoke-virtual {v4, p1, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 11
    move-result-object v6

    .line 12
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->q:Landroidx/datastore/preferences/protobuf/d2;

    .line 14
    invoke-interface {v7, v6}, Landroidx/datastore/preferences/protobuf/d2;->h(Ljava/lang/Object;)Z

    .line 17
    move-result v7

    .line 18
    if-eqz v7, :cond_0

    .line 20
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->q:Landroidx/datastore/preferences/protobuf/d2;

    .line 22
    invoke-interface {v7, v5}, Landroidx/datastore/preferences/protobuf/d2;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    move-result-object v7

    .line 26
    iget-object v8, p0, Landroidx/datastore/preferences/protobuf/o2;->q:Landroidx/datastore/preferences/protobuf/d2;

    .line 28
    invoke-interface {v8, v7, v6}, Landroidx/datastore/preferences/protobuf/d2;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    invoke-virtual {v4, p1, v2, v3, v7}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 34
    move-object v6, v7

    .line 35
    :cond_0
    iget-object v1, p0, Landroidx/datastore/preferences/protobuf/o2;->q:Landroidx/datastore/preferences/protobuf/d2;

    .line 37
    invoke-interface {v1, v5}, Landroidx/datastore/preferences/protobuf/d2;->b(Ljava/lang/Object;)Landroidx/datastore/preferences/protobuf/b2$b;

    .line 40
    move-result-object v4

    .line 41
    iget-object v1, p0, Landroidx/datastore/preferences/protobuf/o2;->q:Landroidx/datastore/preferences/protobuf/d2;

    .line 43
    invoke-interface {v1, v6}, Landroidx/datastore/preferences/protobuf/d2;->e(Ljava/lang/Object;)Ljava/util/Map;

    .line 46
    move-result-object v5

    .line 47
    move-object v0, p0

    .line 48
    move-object v1, p2

    .line 49
    move v2, p3

    .line 50
    move v3, p4

    .line 51
    move-object/from16 v6, p8

    .line 53
    invoke-direct/range {v0 .. v6}, Landroidx/datastore/preferences/protobuf/o2;->k([BIILandroidx/datastore/preferences/protobuf/b2$b;Ljava/util/Map;Landroidx/datastore/preferences/protobuf/l$b;)I

    .line 56
    move-result v1

    .line 57
    return v1
.end method

.method private b0(Ljava/lang/Object;[BIIIIIIIJILandroidx/datastore/preferences/protobuf/l$b;)I
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;[BIIIIIIIJI",
            "Landroidx/datastore/preferences/protobuf/l$b;",
            ")I"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move/from16 v2, p5

    .line 7
    move/from16 v8, p6

    .line 9
    move/from16 v3, p7

    .line 11
    move-wide/from16 v9, p10

    .line 13
    move/from16 v4, p12

    .line 15
    sget-object v11, Landroidx/datastore/preferences/protobuf/o2;->z:Lsun/misc/Unsafe;

    .line 17
    iget-object v5, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 19
    add-int/lit8 v6, v4, 0x2

    .line 21
    aget v5, v5, v6

    .line 23
    const v6, 0xfffff

    .line 26
    and-int/2addr v5, v6

    .line 27
    int-to-long v12, v5

    .line 28
    const/4 v5, 0x2

    .line 29
    const/4 v6, 0x5

    .line 30
    const/4 v14, 0x0

    .line 31
    const/4 v7, 0x1

    .line 32
    packed-switch p9, :pswitch_data_0

    .line 35
    :cond_0
    move/from16 v15, p3

    .line 37
    goto/16 :goto_6

    .line 39
    :pswitch_0
    const/4 v5, 0x3

    .line 40
    if-ne v3, v5, :cond_0

    .line 42
    and-int/lit8 v2, v2, -0x8

    .line 44
    or-int/lit8 v6, v2, 0x4

    .line 46
    invoke-direct {v0, v4}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 49
    move-result-object v2

    .line 50
    move-object/from16 v3, p2

    .line 52
    move/from16 v4, p3

    .line 54
    move/from16 v5, p4

    .line 56
    move-object/from16 v7, p13

    .line 58
    invoke-static/range {v2 .. v7}, Landroidx/datastore/preferences/protobuf/l;->n(Landroidx/datastore/preferences/protobuf/n3;[BIIILandroidx/datastore/preferences/protobuf/l$b;)I

    .line 61
    move-result v2

    .line 62
    move-object v6, v7

    .line 63
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 66
    move-result v3

    .line 67
    if-ne v3, v8, :cond_1

    .line 69
    invoke-virtual {v11, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 72
    move-result-object v14

    .line 73
    :cond_1
    if-nez v14, :cond_2

    .line 75
    iget-object v3, v6, Landroidx/datastore/preferences/protobuf/l$b;->c:Ljava/lang/Object;

    .line 77
    invoke-virtual {v11, v1, v9, v10, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 80
    goto :goto_0

    .line 81
    :cond_2
    iget-object v3, v6, Landroidx/datastore/preferences/protobuf/l$b;->c:Ljava/lang/Object;

    .line 83
    invoke-static {v14, v3}, Landroidx/datastore/preferences/protobuf/p1;->v(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    move-result-object v3

    .line 87
    invoke-virtual {v11, v1, v9, v10, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 90
    :goto_0
    invoke-virtual {v11, v1, v12, v13, v8}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 93
    return v2

    .line 94
    :pswitch_1
    move-object/from16 v7, p2

    .line 96
    move/from16 v15, p3

    .line 98
    move-object/from16 v6, p13

    .line 100
    if-nez v3, :cond_b

    .line 102
    invoke-static {v7, v15, v6}, Landroidx/datastore/preferences/protobuf/l;->L([BILandroidx/datastore/preferences/protobuf/l$b;)I

    .line 105
    move-result v2

    .line 106
    iget-wide v3, v6, Landroidx/datastore/preferences/protobuf/l$b;->b:J

    .line 108
    invoke-static {v3, v4}, Landroidx/datastore/preferences/protobuf/z;->c(J)J

    .line 111
    move-result-wide v3

    .line 112
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 115
    move-result-object v3

    .line 116
    invoke-virtual {v11, v1, v9, v10, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 119
    invoke-virtual {v11, v1, v12, v13, v8}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 122
    return v2

    .line 123
    :pswitch_2
    move-object/from16 v7, p2

    .line 125
    move/from16 v15, p3

    .line 127
    move-object/from16 v6, p13

    .line 129
    if-nez v3, :cond_b

    .line 131
    invoke-static {v7, v15, v6}, Landroidx/datastore/preferences/protobuf/l;->I([BILandroidx/datastore/preferences/protobuf/l$b;)I

    .line 134
    move-result v2

    .line 135
    iget v3, v6, Landroidx/datastore/preferences/protobuf/l$b;->a:I

    .line 137
    invoke-static {v3}, Landroidx/datastore/preferences/protobuf/z;->b(I)I

    .line 140
    move-result v3

    .line 141
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 144
    move-result-object v3

    .line 145
    invoke-virtual {v11, v1, v9, v10, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 148
    invoke-virtual {v11, v1, v12, v13, v8}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 151
    return v2

    .line 152
    :pswitch_3
    move-object/from16 v7, p2

    .line 154
    move/from16 v15, p3

    .line 156
    move-object/from16 v6, p13

    .line 158
    if-nez v3, :cond_b

    .line 160
    invoke-static {v7, v15, v6}, Landroidx/datastore/preferences/protobuf/l;->I([BILandroidx/datastore/preferences/protobuf/l$b;)I

    .line 163
    move-result v3

    .line 164
    iget v5, v6, Landroidx/datastore/preferences/protobuf/l$b;->a:I

    .line 166
    invoke-direct {v0, v4}, Landroidx/datastore/preferences/protobuf/o2;->r(I)Landroidx/datastore/preferences/protobuf/p1$e;

    .line 169
    move-result-object v4

    .line 170
    if-eqz v4, :cond_4

    .line 172
    invoke-interface {v4, v5}, Landroidx/datastore/preferences/protobuf/p1$e;->a(I)Z

    .line 175
    move-result v4

    .line 176
    if-eqz v4, :cond_3

    .line 178
    goto :goto_1

    .line 179
    :cond_3
    invoke-static {v1}, Landroidx/datastore/preferences/protobuf/o2;->u(Ljava/lang/Object;)Landroidx/datastore/preferences/protobuf/n4;

    .line 182
    move-result-object v1

    .line 183
    int-to-long v4, v5

    .line 184
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 187
    move-result-object v4

    .line 188
    invoke-virtual {v1, v2, v4}, Landroidx/datastore/preferences/protobuf/n4;->r(ILjava/lang/Object;)V

    .line 191
    return v3

    .line 192
    :cond_4
    :goto_1
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 195
    move-result-object v2

    .line 196
    invoke-virtual {v11, v1, v9, v10, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 199
    invoke-virtual {v11, v1, v12, v13, v8}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 202
    return v3

    .line 203
    :pswitch_4
    move-object/from16 v7, p2

    .line 205
    move/from16 v15, p3

    .line 207
    move-object/from16 v6, p13

    .line 209
    if-ne v3, v5, :cond_b

    .line 211
    invoke-static {v7, v15, v6}, Landroidx/datastore/preferences/protobuf/l;->b([BILandroidx/datastore/preferences/protobuf/l$b;)I

    .line 214
    move-result v2

    .line 215
    iget-object v3, v6, Landroidx/datastore/preferences/protobuf/l$b;->c:Ljava/lang/Object;

    .line 217
    invoke-virtual {v11, v1, v9, v10, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 220
    invoke-virtual {v11, v1, v12, v13, v8}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 223
    return v2

    .line 224
    :pswitch_5
    move-object/from16 v7, p2

    .line 226
    move/from16 v15, p3

    .line 228
    move-object/from16 v6, p13

    .line 230
    if-ne v3, v5, :cond_b

    .line 232
    invoke-direct {v0, v4}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 235
    move-result-object v2

    .line 236
    move/from16 v5, p4

    .line 238
    invoke-static {v2, v7, v15, v5, v6}, Landroidx/datastore/preferences/protobuf/l;->p(Landroidx/datastore/preferences/protobuf/n3;[BIILandroidx/datastore/preferences/protobuf/l$b;)I

    .line 241
    move-result v2

    .line 242
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 245
    move-result v3

    .line 246
    if-ne v3, v8, :cond_5

    .line 248
    invoke-virtual {v11, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 251
    move-result-object v14

    .line 252
    :cond_5
    if-nez v14, :cond_6

    .line 254
    iget-object v3, v6, Landroidx/datastore/preferences/protobuf/l$b;->c:Ljava/lang/Object;

    .line 256
    invoke-virtual {v11, v1, v9, v10, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 259
    goto :goto_2

    .line 260
    :cond_6
    iget-object v3, v6, Landroidx/datastore/preferences/protobuf/l$b;->c:Ljava/lang/Object;

    .line 262
    invoke-static {v14, v3}, Landroidx/datastore/preferences/protobuf/p1;->v(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 265
    move-result-object v3

    .line 266
    invoke-virtual {v11, v1, v9, v10, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 269
    :goto_2
    invoke-virtual {v11, v1, v12, v13, v8}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 272
    return v2

    .line 273
    :pswitch_6
    move-object/from16 v7, p2

    .line 275
    move/from16 v15, p3

    .line 277
    move-object/from16 v6, p13

    .line 279
    if-ne v3, v5, :cond_b

    .line 281
    invoke-static {v7, v15, v6}, Landroidx/datastore/preferences/protobuf/l;->I([BILandroidx/datastore/preferences/protobuf/l$b;)I

    .line 284
    move-result v2

    .line 285
    iget v3, v6, Landroidx/datastore/preferences/protobuf/l$b;->a:I

    .line 287
    if-nez v3, :cond_7

    .line 289
    const-string v3, ""

    .line 291
    invoke-virtual {v11, v1, v9, v10, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 294
    goto :goto_4

    .line 295
    :cond_7
    const/high16 v4, 0x20000000

    .line 297
    and-int v4, p8, v4

    .line 299
    if-eqz v4, :cond_9

    .line 301
    add-int v4, v2, v3

    .line 303
    invoke-static {v7, v2, v4}, Landroidx/datastore/preferences/protobuf/r4;->u([BII)Z

    .line 306
    move-result v4

    .line 307
    if-eqz v4, :cond_8

    .line 309
    goto :goto_3

    .line 310
    :cond_8
    invoke-static {}, Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;->d()Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;

    .line 313
    move-result-object v1

    .line 314
    throw v1

    .line 315
    :cond_9
    :goto_3
    new-instance v4, Ljava/lang/String;

    .line 317
    sget-object v5, Landroidx/datastore/preferences/protobuf/p1;->a:Ljava/nio/charset/Charset;

    .line 319
    invoke-direct {v4, v7, v2, v3, v5}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 322
    invoke-virtual {v11, v1, v9, v10, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 325
    add-int/2addr v2, v3

    .line 326
    :goto_4
    invoke-virtual {v11, v1, v12, v13, v8}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 329
    return v2

    .line 330
    :pswitch_7
    move-object/from16 v2, p2

    .line 332
    move/from16 v15, p3

    .line 334
    move-object/from16 v6, p13

    .line 336
    if-nez v3, :cond_b

    .line 338
    invoke-static {v2, v15, v6}, Landroidx/datastore/preferences/protobuf/l;->L([BILandroidx/datastore/preferences/protobuf/l$b;)I

    .line 341
    move-result v2

    .line 342
    iget-wide v3, v6, Landroidx/datastore/preferences/protobuf/l$b;->b:J

    .line 344
    const-wide/16 v5, 0x0

    .line 346
    cmp-long v3, v3, v5

    .line 348
    if-eqz v3, :cond_a

    .line 350
    goto :goto_5

    .line 351
    :cond_a
    const/4 v7, 0x0

    .line 352
    :goto_5
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 355
    move-result-object v3

    .line 356
    invoke-virtual {v11, v1, v9, v10, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 359
    invoke-virtual {v11, v1, v12, v13, v8}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 362
    return v2

    .line 363
    :pswitch_8
    move-object/from16 v2, p2

    .line 365
    move/from16 v15, p3

    .line 367
    if-ne v3, v6, :cond_b

    .line 369
    invoke-static/range {p2 .. p3}, Landroidx/datastore/preferences/protobuf/l;->h([BI)I

    .line 372
    move-result v2

    .line 373
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 376
    move-result-object v2

    .line 377
    invoke-virtual {v11, v1, v9, v10, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 380
    add-int/lit8 v2, v15, 0x4

    .line 382
    invoke-virtual {v11, v1, v12, v13, v8}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 385
    return v2

    .line 386
    :pswitch_9
    move-object/from16 v2, p2

    .line 388
    move/from16 v15, p3

    .line 390
    if-ne v3, v7, :cond_b

    .line 392
    invoke-static/range {p2 .. p3}, Landroidx/datastore/preferences/protobuf/l;->j([BI)J

    .line 395
    move-result-wide v2

    .line 396
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 399
    move-result-object v2

    .line 400
    invoke-virtual {v11, v1, v9, v10, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 403
    add-int/lit8 v2, v15, 0x8

    .line 405
    invoke-virtual {v11, v1, v12, v13, v8}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 408
    return v2

    .line 409
    :pswitch_a
    move-object/from16 v2, p2

    .line 411
    move/from16 v15, p3

    .line 413
    move-object/from16 v6, p13

    .line 415
    if-nez v3, :cond_b

    .line 417
    invoke-static {v2, v15, v6}, Landroidx/datastore/preferences/protobuf/l;->I([BILandroidx/datastore/preferences/protobuf/l$b;)I

    .line 420
    move-result v2

    .line 421
    iget v3, v6, Landroidx/datastore/preferences/protobuf/l$b;->a:I

    .line 423
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 426
    move-result-object v3

    .line 427
    invoke-virtual {v11, v1, v9, v10, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 430
    invoke-virtual {v11, v1, v12, v13, v8}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 433
    return v2

    .line 434
    :pswitch_b
    move-object/from16 v2, p2

    .line 436
    move/from16 v15, p3

    .line 438
    move-object/from16 v6, p13

    .line 440
    if-nez v3, :cond_b

    .line 442
    invoke-static {v2, v15, v6}, Landroidx/datastore/preferences/protobuf/l;->L([BILandroidx/datastore/preferences/protobuf/l$b;)I

    .line 445
    move-result v2

    .line 446
    iget-wide v3, v6, Landroidx/datastore/preferences/protobuf/l$b;->b:J

    .line 448
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 451
    move-result-object v3

    .line 452
    invoke-virtual {v11, v1, v9, v10, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 455
    invoke-virtual {v11, v1, v12, v13, v8}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 458
    return v2

    .line 459
    :pswitch_c
    move-object/from16 v2, p2

    .line 461
    move/from16 v15, p3

    .line 463
    if-ne v3, v6, :cond_b

    .line 465
    invoke-static/range {p2 .. p3}, Landroidx/datastore/preferences/protobuf/l;->l([BI)F

    .line 468
    move-result v2

    .line 469
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 472
    move-result-object v2

    .line 473
    invoke-virtual {v11, v1, v9, v10, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 476
    add-int/lit8 v2, v15, 0x4

    .line 478
    invoke-virtual {v11, v1, v12, v13, v8}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 481
    return v2

    .line 482
    :pswitch_d
    move-object/from16 v2, p2

    .line 484
    move/from16 v15, p3

    .line 486
    if-ne v3, v7, :cond_b

    .line 488
    invoke-static/range {p2 .. p3}, Landroidx/datastore/preferences/protobuf/l;->d([BI)D

    .line 491
    move-result-wide v2

    .line 492
    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 495
    move-result-object v2

    .line 496
    invoke-virtual {v11, v1, v9, v10, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 499
    add-int/lit8 v2, v15, 0x8

    .line 501
    invoke-virtual {v11, v1, v12, v13, v8}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 504
    return v2

    .line 505
    :cond_b
    :goto_6
    return v15

    .line 32
    nop

    :pswitch_data_0
    .packed-switch 0x33
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_a
        :pswitch_3
        :pswitch_8
        :pswitch_9
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private d0(Ljava/lang/Object;[BIILandroidx/datastore/preferences/protobuf/l$b;)I
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;[BII",
            "Landroidx/datastore/preferences/protobuf/l$b;",
            ")I"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v7, p2

    .line 5
    move/from16 v8, p4

    .line 7
    move-object/from16 v13, p5

    .line 9
    sget-object v1, Landroidx/datastore/preferences/protobuf/o2;->z:Lsun/misc/Unsafe;

    .line 11
    const/4 v15, -0x1

    .line 12
    const/16 v16, 0x0

    .line 14
    move/from16 v2, p3

    .line 16
    move v3, v15

    .line 17
    move/from16 v4, v16

    .line 19
    :goto_0
    if-ge v2, v8, :cond_12

    .line 21
    add-int/lit8 v5, v2, 0x1

    .line 23
    aget-byte v2, v7, v2

    .line 25
    if-gez v2, :cond_0

    .line 27
    invoke-static {v2, v7, v5, v13}, Landroidx/datastore/preferences/protobuf/l;->H(I[BILandroidx/datastore/preferences/protobuf/l$b;)I

    .line 30
    move-result v5

    .line 31
    iget v2, v13, Landroidx/datastore/preferences/protobuf/l$b;->a:I

    .line 33
    :cond_0
    move v9, v5

    .line 34
    move v5, v2

    .line 35
    ushr-int/lit8 v10, v5, 0x3

    .line 37
    and-int/lit8 v2, v5, 0x7

    .line 39
    if-le v10, v3, :cond_1

    .line 41
    div-int/lit8 v4, v4, 0x3

    .line 43
    invoke-direct {v0, v10, v4}, Landroidx/datastore/preferences/protobuf/o2;->g0(II)I

    .line 46
    move-result v3

    .line 47
    :goto_1
    move v12, v3

    .line 48
    goto :goto_2

    .line 49
    :cond_1
    invoke-direct {v0, v10}, Landroidx/datastore/preferences/protobuf/o2;->f0(I)I

    .line 52
    move-result v3

    .line 53
    goto :goto_1

    .line 54
    :goto_2
    if-ne v12, v15, :cond_2

    .line 56
    move-object v15, v1

    .line 57
    move v2, v9

    .line 58
    move v6, v10

    .line 59
    move/from16 v7, v16

    .line 61
    move v10, v5

    .line 62
    goto/16 :goto_12

    .line 64
    :cond_2
    iget-object v3, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 66
    add-int/lit8 v4, v12, 0x1

    .line 68
    aget v3, v3, v4

    .line 70
    invoke-static {v3}, Landroidx/datastore/preferences/protobuf/o2;->r0(I)I

    .line 73
    move-result v11

    .line 74
    const v4, 0xfffff

    .line 77
    and-int/2addr v4, v3

    .line 78
    move/from16 p3, v5

    .line 80
    int-to-long v4, v4

    .line 81
    const/16 v6, 0x11

    .line 83
    const/4 v14, 0x2

    .line 84
    if-gt v11, v6, :cond_8

    .line 86
    const/4 v15, 0x5

    .line 87
    packed-switch v11, :pswitch_data_0

    .line 90
    move-object v15, v1

    .line 91
    :goto_3
    move v3, v9

    .line 92
    move v9, v10

    .line 93
    move v5, v12

    .line 94
    move/from16 v10, p3

    .line 96
    goto/16 :goto_11

    .line 98
    :pswitch_0
    if-nez v2, :cond_3

    .line 100
    invoke-static {v7, v9, v13}, Landroidx/datastore/preferences/protobuf/l;->L([BILandroidx/datastore/preferences/protobuf/l$b;)I

    .line 103
    move-result v9

    .line 104
    iget-wide v2, v13, Landroidx/datastore/preferences/protobuf/l$b;->b:J

    .line 106
    invoke-static {v2, v3}, Landroidx/datastore/preferences/protobuf/z;->c(J)J

    .line 109
    move-result-wide v2

    .line 110
    move-wide/from16 v19, v4

    .line 112
    move-wide v5, v2

    .line 113
    move-wide/from16 v3, v19

    .line 115
    move-object/from16 v2, p1

    .line 117
    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    .line 120
    :goto_4
    move-object v4, v1

    .line 121
    move-object v1, v2

    .line 122
    move-object v1, v4

    .line 123
    move v2, v9

    .line 124
    :goto_5
    move v3, v10

    .line 125
    move v4, v12

    .line 126
    :goto_6
    const/4 v15, -0x1

    .line 127
    goto :goto_0

    .line 128
    :cond_3
    move-object v4, v1

    .line 129
    move-object/from16 v1, p1

    .line 131
    :cond_4
    move-object v15, v4

    .line 132
    goto :goto_3

    .line 133
    :pswitch_1
    move-wide v5, v4

    .line 134
    move-object v4, v1

    .line 135
    move-object/from16 v1, p1

    .line 137
    if-nez v2, :cond_4

    .line 139
    invoke-static {v7, v9, v13}, Landroidx/datastore/preferences/protobuf/l;->I([BILandroidx/datastore/preferences/protobuf/l$b;)I

    .line 142
    move-result v2

    .line 143
    iget v3, v13, Landroidx/datastore/preferences/protobuf/l$b;->a:I

    .line 145
    invoke-static {v3}, Landroidx/datastore/preferences/protobuf/z;->b(I)I

    .line 148
    move-result v3

    .line 149
    invoke-virtual {v4, v1, v5, v6, v3}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 152
    :goto_7
    move-object v1, v4

    .line 153
    goto :goto_5

    .line 154
    :pswitch_2
    move-wide v5, v4

    .line 155
    move-object v4, v1

    .line 156
    move-object/from16 v1, p1

    .line 158
    if-nez v2, :cond_4

    .line 160
    invoke-static {v7, v9, v13}, Landroidx/datastore/preferences/protobuf/l;->I([BILandroidx/datastore/preferences/protobuf/l$b;)I

    .line 163
    move-result v2

    .line 164
    iget v3, v13, Landroidx/datastore/preferences/protobuf/l$b;->a:I

    .line 166
    invoke-virtual {v4, v1, v5, v6, v3}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 169
    goto :goto_7

    .line 170
    :pswitch_3
    move-wide v5, v4

    .line 171
    move-object v4, v1

    .line 172
    move-object/from16 v1, p1

    .line 174
    if-ne v2, v14, :cond_4

    .line 176
    invoke-static {v7, v9, v13}, Landroidx/datastore/preferences/protobuf/l;->b([BILandroidx/datastore/preferences/protobuf/l$b;)I

    .line 179
    move-result v2

    .line 180
    iget-object v3, v13, Landroidx/datastore/preferences/protobuf/l$b;->c:Ljava/lang/Object;

    .line 182
    invoke-virtual {v4, v1, v5, v6, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 185
    goto :goto_7

    .line 186
    :pswitch_4
    move-wide v5, v4

    .line 187
    move-object v4, v1

    .line 188
    move-object/from16 v1, p1

    .line 190
    if-ne v2, v14, :cond_4

    .line 192
    invoke-direct {v0, v12}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 195
    move-result-object v2

    .line 196
    invoke-static {v2, v7, v9, v8, v13}, Landroidx/datastore/preferences/protobuf/l;->p(Landroidx/datastore/preferences/protobuf/n3;[BIILandroidx/datastore/preferences/protobuf/l$b;)I

    .line 199
    move-result v2

    .line 200
    invoke-virtual {v4, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 203
    move-result-object v3

    .line 204
    if-nez v3, :cond_5

    .line 206
    iget-object v3, v13, Landroidx/datastore/preferences/protobuf/l$b;->c:Ljava/lang/Object;

    .line 208
    invoke-virtual {v4, v1, v5, v6, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 211
    goto :goto_7

    .line 212
    :cond_5
    iget-object v9, v13, Landroidx/datastore/preferences/protobuf/l$b;->c:Ljava/lang/Object;

    .line 214
    invoke-static {v3, v9}, Landroidx/datastore/preferences/protobuf/p1;->v(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 217
    move-result-object v3

    .line 218
    invoke-virtual {v4, v1, v5, v6, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 221
    goto :goto_7

    .line 222
    :pswitch_5
    move-wide v5, v4

    .line 223
    move-object v4, v1

    .line 224
    move-object/from16 v1, p1

    .line 226
    if-ne v2, v14, :cond_4

    .line 228
    const/high16 v2, 0x20000000

    .line 230
    and-int/2addr v2, v3

    .line 231
    if-nez v2, :cond_6

    .line 233
    invoke-static {v7, v9, v13}, Landroidx/datastore/preferences/protobuf/l;->C([BILandroidx/datastore/preferences/protobuf/l$b;)I

    .line 236
    move-result v2

    .line 237
    goto :goto_8

    .line 238
    :cond_6
    invoke-static {v7, v9, v13}, Landroidx/datastore/preferences/protobuf/l;->F([BILandroidx/datastore/preferences/protobuf/l$b;)I

    .line 241
    move-result v2

    .line 242
    :goto_8
    iget-object v3, v13, Landroidx/datastore/preferences/protobuf/l$b;->c:Ljava/lang/Object;

    .line 244
    invoke-virtual {v4, v1, v5, v6, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 247
    goto :goto_7

    .line 248
    :pswitch_6
    move-wide v14, v4

    .line 249
    move-object v4, v1

    .line 250
    move-object/from16 v1, p1

    .line 252
    if-nez v2, :cond_4

    .line 254
    invoke-static {v7, v9, v13}, Landroidx/datastore/preferences/protobuf/l;->L([BILandroidx/datastore/preferences/protobuf/l$b;)I

    .line 257
    move-result v2

    .line 258
    iget-wide v6, v13, Landroidx/datastore/preferences/protobuf/l$b;->b:J

    .line 260
    const-wide/16 v17, 0x0

    .line 262
    cmp-long v3, v6, v17

    .line 264
    if-eqz v3, :cond_7

    .line 266
    const/4 v6, 0x1

    .line 267
    goto :goto_9

    .line 268
    :cond_7
    move/from16 v6, v16

    .line 270
    :goto_9
    invoke-static {v1, v14, v15, v6}, Landroidx/datastore/preferences/protobuf/q4;->X(Ljava/lang/Object;JZ)V

    .line 273
    move-object/from16 v7, p2

    .line 275
    goto :goto_7

    .line 276
    :pswitch_7
    move-wide v5, v4

    .line 277
    move-object v4, v1

    .line 278
    move-object/from16 v1, p1

    .line 280
    move-object/from16 v7, p2

    .line 282
    if-ne v2, v15, :cond_4

    .line 284
    invoke-static {v7, v9}, Landroidx/datastore/preferences/protobuf/l;->h([BI)I

    .line 287
    move-result v2

    .line 288
    invoke-virtual {v4, v1, v5, v6, v2}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 291
    :goto_a
    add-int/lit8 v2, v9, 0x4

    .line 293
    goto/16 :goto_7

    .line 295
    :pswitch_8
    move-wide v5, v4

    .line 296
    const/4 v3, 0x1

    .line 297
    move-object v4, v1

    .line 298
    move-object/from16 v1, p1

    .line 300
    if-ne v2, v3, :cond_4

    .line 302
    move-wide v14, v5

    .line 303
    invoke-static {v7, v9}, Landroidx/datastore/preferences/protobuf/l;->j([BI)J

    .line 306
    move-result-wide v5

    .line 307
    move-object v2, v1

    .line 308
    move-object v1, v4

    .line 309
    move-wide v3, v14

    .line 310
    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    .line 313
    move-object v4, v1

    .line 314
    move-object v1, v2

    .line 315
    :goto_b
    add-int/lit8 v2, v9, 0x8

    .line 317
    goto/16 :goto_7

    .line 319
    :pswitch_9
    move-wide v14, v4

    .line 320
    move-object v4, v1

    .line 321
    move-object/from16 v1, p1

    .line 323
    if-nez v2, :cond_4

    .line 325
    invoke-static {v7, v9, v13}, Landroidx/datastore/preferences/protobuf/l;->I([BILandroidx/datastore/preferences/protobuf/l$b;)I

    .line 328
    move-result v2

    .line 329
    iget v3, v13, Landroidx/datastore/preferences/protobuf/l$b;->a:I

    .line 331
    invoke-virtual {v4, v1, v14, v15, v3}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 334
    goto/16 :goto_7

    .line 336
    :pswitch_a
    move-wide v14, v4

    .line 337
    move-object v4, v1

    .line 338
    move-object/from16 v1, p1

    .line 340
    if-nez v2, :cond_4

    .line 342
    invoke-static {v7, v9, v13}, Landroidx/datastore/preferences/protobuf/l;->L([BILandroidx/datastore/preferences/protobuf/l$b;)I

    .line 345
    move-result v9

    .line 346
    iget-wide v5, v13, Landroidx/datastore/preferences/protobuf/l$b;->b:J

    .line 348
    move-object v2, v1

    .line 349
    move-object v1, v4

    .line 350
    move-wide v3, v14

    .line 351
    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    .line 354
    goto/16 :goto_4

    .line 356
    :pswitch_b
    move-wide v5, v4

    .line 357
    move-object v4, v1

    .line 358
    move-object/from16 v1, p1

    .line 360
    if-ne v2, v15, :cond_4

    .line 362
    invoke-static {v7, v9}, Landroidx/datastore/preferences/protobuf/l;->h([BI)I

    .line 365
    move-result v2

    .line 366
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 369
    move-result v2

    .line 370
    invoke-static {v1, v5, v6, v2}, Landroidx/datastore/preferences/protobuf/q4;->i0(Ljava/lang/Object;JF)V

    .line 373
    goto :goto_a

    .line 374
    :pswitch_c
    move-wide v5, v4

    .line 375
    const/4 v3, 0x1

    .line 376
    move-object v4, v1

    .line 377
    move-object/from16 v1, p1

    .line 379
    if-ne v2, v3, :cond_4

    .line 381
    invoke-static {v7, v9}, Landroidx/datastore/preferences/protobuf/l;->j([BI)J

    .line 384
    move-result-wide v2

    .line 385
    invoke-static {v2, v3}, Ljava/lang/Double;->longBitsToDouble(J)D

    .line 388
    move-result-wide v2

    .line 389
    invoke-static {v1, v5, v6, v2, v3}, Landroidx/datastore/preferences/protobuf/q4;->g0(Ljava/lang/Object;JD)V

    .line 392
    goto :goto_b

    .line 393
    :cond_8
    move-wide v5, v4

    .line 394
    move-object v4, v1

    .line 395
    move-object/from16 v1, p1

    .line 397
    const/16 v15, 0x1b

    .line 399
    if-ne v11, v15, :cond_b

    .line 401
    if-ne v2, v14, :cond_4

    .line 403
    invoke-virtual {v4, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 406
    move-result-object v2

    .line 407
    check-cast v2, Landroidx/datastore/preferences/protobuf/p1$k;

    .line 409
    invoke-interface {v2}, Landroidx/datastore/preferences/protobuf/p1$k;->b0()Z

    .line 412
    move-result v3

    .line 413
    if-nez v3, :cond_a

    .line 415
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 418
    move-result v3

    .line 419
    if-nez v3, :cond_9

    .line 421
    const/16 v3, 0xa

    .line 423
    goto :goto_c

    .line 424
    :cond_9
    mul-int/lit8 v3, v3, 0x2

    .line 426
    :goto_c
    invoke-interface {v2, v3}, Landroidx/datastore/preferences/protobuf/p1$k;->a(I)Landroidx/datastore/preferences/protobuf/p1$k;

    .line 429
    move-result-object v2

    .line 430
    invoke-virtual {v4, v1, v5, v6, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 433
    :cond_a
    move-object v6, v2

    .line 434
    invoke-direct {v0, v12}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 437
    move-result-object v1

    .line 438
    move/from16 v2, p3

    .line 440
    move-object v15, v4

    .line 441
    move-object v3, v7

    .line 442
    move v5, v8

    .line 443
    move v4, v9

    .line 444
    move-object v7, v13

    .line 445
    invoke-static/range {v1 .. v7}, Landroidx/datastore/preferences/protobuf/l;->q(Landroidx/datastore/preferences/protobuf/n3;I[BIILandroidx/datastore/preferences/protobuf/p1$k;Landroidx/datastore/preferences/protobuf/l$b;)I

    .line 448
    move-result v2

    .line 449
    move-object/from16 v7, p2

    .line 451
    move/from16 v8, p4

    .line 453
    move-object/from16 v13, p5

    .line 455
    move v3, v10

    .line 456
    move v4, v12

    .line 457
    :goto_d
    move-object v1, v15

    .line 458
    goto/16 :goto_6

    .line 460
    :cond_b
    move/from16 v1, p3

    .line 462
    move-object v15, v4

    .line 463
    move v4, v9

    .line 464
    const/16 v7, 0x31

    .line 466
    if-gt v11, v7, :cond_d

    .line 468
    move-wide/from16 v19, v5

    .line 470
    move v5, v12

    .line 471
    move-wide/from16 v12, v19

    .line 473
    move v6, v10

    .line 474
    int-to-long v9, v3

    .line 475
    move-object/from16 v14, p5

    .line 477
    move v7, v2

    .line 478
    move v3, v4

    .line 479
    move v8, v5

    .line 480
    move-object/from16 v2, p2

    .line 482
    move/from16 v4, p4

    .line 484
    move v5, v1

    .line 485
    move-object/from16 v1, p1

    .line 487
    invoke-direct/range {v0 .. v14}, Landroidx/datastore/preferences/protobuf/o2;->e0(Ljava/lang/Object;[BIIIIIIJIJLandroidx/datastore/preferences/protobuf/l$b;)I

    .line 490
    move-result v7

    .line 491
    move v4, v3

    .line 492
    move v10, v5

    .line 493
    move v9, v6

    .line 494
    move v5, v8

    .line 495
    if-eq v7, v4, :cond_c

    .line 497
    move-object/from16 v0, p0

    .line 499
    move/from16 v8, p4

    .line 501
    move-object/from16 v13, p5

    .line 503
    move v4, v5

    .line 504
    move v2, v7

    .line 505
    move v3, v9

    .line 506
    :goto_e
    move-object v1, v15

    .line 507
    const/4 v15, -0x1

    .line 508
    move-object/from16 v7, p2

    .line 510
    goto/16 :goto_0

    .line 512
    :cond_c
    move v2, v7

    .line 513
    move v6, v9

    .line 514
    :goto_f
    move v7, v5

    .line 515
    goto/16 :goto_12

    .line 517
    :cond_d
    move-wide/from16 v19, v5

    .line 519
    move v5, v12

    .line 520
    move-wide/from16 v12, v19

    .line 522
    move v7, v2

    .line 523
    move v9, v10

    .line 524
    move v10, v1

    .line 525
    const/16 v0, 0x32

    .line 527
    if-ne v11, v0, :cond_10

    .line 529
    if-ne v7, v14, :cond_f

    .line 531
    move-object/from16 v0, p0

    .line 533
    move-object/from16 v1, p1

    .line 535
    move-object/from16 v2, p2

    .line 537
    move-object/from16 v8, p5

    .line 539
    move v3, v4

    .line 540
    move-wide v6, v12

    .line 541
    move/from16 v4, p4

    .line 543
    invoke-direct/range {v0 .. v8}, Landroidx/datastore/preferences/protobuf/o2;->a0(Ljava/lang/Object;[BIIIJLandroidx/datastore/preferences/protobuf/l$b;)I

    .line 546
    move-result v6

    .line 547
    if-eq v6, v3, :cond_e

    .line 549
    move-object/from16 v0, p0

    .line 551
    move-object/from16 v7, p2

    .line 553
    move/from16 v8, p4

    .line 555
    move-object/from16 v13, p5

    .line 557
    move v4, v5

    .line 558
    move v2, v6

    .line 559
    move v3, v9

    .line 560
    goto :goto_d

    .line 561
    :cond_e
    move v7, v5

    .line 562
    move v2, v6

    .line 563
    :goto_10
    move v6, v9

    .line 564
    goto :goto_12

    .line 565
    :cond_f
    move v3, v4

    .line 566
    :goto_11
    move v2, v3

    .line 567
    move v7, v5

    .line 568
    goto :goto_10

    .line 569
    :cond_10
    move-object/from16 v0, p0

    .line 571
    move-object/from16 v1, p1

    .line 573
    move-object/from16 v2, p2

    .line 575
    move v8, v3

    .line 576
    move v3, v4

    .line 577
    move v6, v9

    .line 578
    move v9, v11

    .line 579
    move/from16 v4, p4

    .line 581
    move-wide/from16 v19, v12

    .line 583
    move-object/from16 v13, p5

    .line 585
    move v12, v5

    .line 586
    move v5, v10

    .line 587
    move-wide/from16 v10, v19

    .line 589
    invoke-direct/range {v0 .. v13}, Landroidx/datastore/preferences/protobuf/o2;->b0(Ljava/lang/Object;[BIIIIIIIJILandroidx/datastore/preferences/protobuf/l$b;)I

    .line 592
    move-result v7

    .line 593
    move v10, v5

    .line 594
    move v5, v12

    .line 595
    if-eq v7, v3, :cond_11

    .line 597
    move-object/from16 v0, p0

    .line 599
    move/from16 v8, p4

    .line 601
    move-object/from16 v13, p5

    .line 603
    move v4, v5

    .line 604
    move v3, v6

    .line 605
    move v2, v7

    .line 606
    goto :goto_e

    .line 607
    :cond_11
    move v2, v7

    .line 608
    goto :goto_f

    .line 609
    :goto_12
    invoke-static/range {p1 .. p1}, Landroidx/datastore/preferences/protobuf/o2;->u(Ljava/lang/Object;)Landroidx/datastore/preferences/protobuf/n4;

    .line 612
    move-result-object v4

    .line 613
    move-object/from16 v1, p2

    .line 615
    move/from16 v3, p4

    .line 617
    move-object/from16 v5, p5

    .line 619
    move v0, v10

    .line 620
    invoke-static/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/l;->G(I[BIILandroidx/datastore/preferences/protobuf/n4;Landroidx/datastore/preferences/protobuf/l$b;)I

    .line 623
    move-result v2

    .line 624
    move-object/from16 v0, p0

    .line 626
    move-object/from16 v13, p5

    .line 628
    move v8, v3

    .line 629
    move v3, v6

    .line 630
    move v4, v7

    .line 631
    goto :goto_e

    .line 632
    :cond_12
    move v4, v8

    .line 633
    if-ne v2, v4, :cond_13

    .line 635
    return v2

    .line 636
    :cond_13
    invoke-static {}, Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;->h()Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;

    .line 639
    move-result-object v0

    .line 640
    throw v0

    .line 87
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_9
        :pswitch_2
        :pswitch_7
        :pswitch_8
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private e0(Ljava/lang/Object;[BIIIIIIJIJLandroidx/datastore/preferences/protobuf/l$b;)I
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;[BIIIIIIJIJ",
            "Landroidx/datastore/preferences/protobuf/l$b;",
            ")I"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move/from16 v1, p8

    .line 3
    move-wide/from16 v2, p12

    .line 5
    sget-object v4, Landroidx/datastore/preferences/protobuf/o2;->z:Lsun/misc/Unsafe;

    .line 7
    invoke-virtual {v4, p1, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 10
    move-result-object v5

    .line 11
    check-cast v5, Landroidx/datastore/preferences/protobuf/p1$k;

    .line 13
    invoke-interface {v5}, Landroidx/datastore/preferences/protobuf/p1$k;->b0()Z

    .line 16
    move-result v6

    .line 17
    const/4 v7, 0x2

    .line 18
    if-nez v6, :cond_1

    .line 20
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 23
    move-result v6

    .line 24
    if-nez v6, :cond_0

    .line 26
    const/16 v6, 0xa

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    mul-int/2addr v6, v7

    .line 30
    :goto_0
    invoke-interface {v5, v6}, Landroidx/datastore/preferences/protobuf/p1$k;->a(I)Landroidx/datastore/preferences/protobuf/p1$k;

    .line 33
    move-result-object v5

    .line 34
    invoke-virtual {v4, p1, v2, v3, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 37
    :cond_1
    move-object v6, v5

    .line 38
    const/4 v2, 0x1

    .line 39
    const/4 v3, 0x5

    .line 40
    packed-switch p11, :pswitch_data_0

    .line 43
    goto/16 :goto_2

    .line 45
    :pswitch_0
    const/4 p1, 0x3

    .line 46
    if-ne p7, p1, :cond_f

    .line 48
    invoke-direct {p0, v1}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 51
    move-result-object p6

    .line 52
    move-object/from16 p8, p2

    .line 54
    move/from16 p9, p3

    .line 56
    move/from16 p10, p4

    .line 58
    move p7, p5

    .line 59
    move-object/from16 p12, p14

    .line 61
    move-object/from16 p11, v6

    .line 63
    invoke-static/range {p6 .. p12}, Landroidx/datastore/preferences/protobuf/l;->o(Landroidx/datastore/preferences/protobuf/n3;I[BIILandroidx/datastore/preferences/protobuf/p1$k;Landroidx/datastore/preferences/protobuf/l$b;)I

    .line 66
    move-result p1

    .line 67
    return p1

    .line 68
    :pswitch_1
    move-object/from16 p1, p14

    .line 70
    if-ne p7, v7, :cond_2

    .line 72
    invoke-static {p2, p3, v6, p1}, Landroidx/datastore/preferences/protobuf/l;->x([BILandroidx/datastore/preferences/protobuf/p1$k;Landroidx/datastore/preferences/protobuf/l$b;)I

    .line 75
    move-result p1

    .line 76
    return p1

    .line 77
    :cond_2
    if-nez p7, :cond_f

    .line 79
    move-object/from16 p11, p1

    .line 81
    move-object p7, p2

    .line 82
    move/from16 p8, p3

    .line 84
    move/from16 p9, p4

    .line 86
    move p6, p5

    .line 87
    move-object/from16 p10, v6

    .line 89
    invoke-static/range {p6 .. p11}, Landroidx/datastore/preferences/protobuf/l;->B(I[BIILandroidx/datastore/preferences/protobuf/p1$k;Landroidx/datastore/preferences/protobuf/l$b;)I

    .line 92
    move-result p1

    .line 93
    return p1

    .line 94
    :pswitch_2
    move-object/from16 p1, p14

    .line 96
    if-ne p7, v7, :cond_3

    .line 98
    invoke-static {p2, p3, v6, p1}, Landroidx/datastore/preferences/protobuf/l;->w([BILandroidx/datastore/preferences/protobuf/p1$k;Landroidx/datastore/preferences/protobuf/l$b;)I

    .line 101
    move-result p1

    .line 102
    return p1

    .line 103
    :cond_3
    if-nez p7, :cond_f

    .line 105
    move-object/from16 p11, p1

    .line 107
    move-object p7, p2

    .line 108
    move/from16 p8, p3

    .line 110
    move/from16 p9, p4

    .line 112
    move p6, p5

    .line 113
    move-object/from16 p10, v6

    .line 115
    invoke-static/range {p6 .. p11}, Landroidx/datastore/preferences/protobuf/l;->A(I[BIILandroidx/datastore/preferences/protobuf/p1$k;Landroidx/datastore/preferences/protobuf/l$b;)I

    .line 118
    move-result p1

    .line 119
    return p1

    .line 120
    :pswitch_3
    move-object/from16 v2, p14

    .line 122
    if-ne p7, v7, :cond_4

    .line 124
    invoke-static {p2, p3, v6, v2}, Landroidx/datastore/preferences/protobuf/l;->y([BILandroidx/datastore/preferences/protobuf/p1$k;Landroidx/datastore/preferences/protobuf/l$b;)I

    .line 127
    move-result p2

    .line 128
    goto :goto_1

    .line 129
    :cond_4
    if-nez p7, :cond_f

    .line 131
    move-object v3, p2

    .line 132
    move v4, p3

    .line 133
    move v5, p4

    .line 134
    move-object v7, v2

    .line 135
    move v2, p5

    .line 136
    invoke-static/range {v2 .. v7}, Landroidx/datastore/preferences/protobuf/l;->J(I[BIILandroidx/datastore/preferences/protobuf/p1$k;Landroidx/datastore/preferences/protobuf/l$b;)I

    .line 139
    move-result p2

    .line 140
    :goto_1
    check-cast p1, Landroidx/datastore/preferences/protobuf/i1;

    .line 142
    iget-object p3, p1, Landroidx/datastore/preferences/protobuf/i1;->unknownFields:Landroidx/datastore/preferences/protobuf/n4;

    .line 144
    invoke-static {}, Landroidx/datastore/preferences/protobuf/n4;->e()Landroidx/datastore/preferences/protobuf/n4;

    .line 147
    move-result-object p4

    .line 148
    if-ne p3, p4, :cond_5

    .line 150
    const/4 p3, 0x0

    .line 151
    :cond_5
    invoke-direct {p0, v1}, Landroidx/datastore/preferences/protobuf/o2;->r(I)Landroidx/datastore/preferences/protobuf/p1$e;

    .line 154
    move-result-object p4

    .line 155
    iget-object p5, p0, Landroidx/datastore/preferences/protobuf/o2;->o:Landroidx/datastore/preferences/protobuf/m4;

    .line 157
    invoke-static {p6, v6, p4, p3, p5}, Landroidx/datastore/preferences/protobuf/p3;->C(ILjava/util/List;Landroidx/datastore/preferences/protobuf/p1$e;Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/m4;)Ljava/lang/Object;

    .line 160
    move-result-object p3

    .line 161
    check-cast p3, Landroidx/datastore/preferences/protobuf/n4;

    .line 163
    if-eqz p3, :cond_6

    .line 165
    iput-object p3, p1, Landroidx/datastore/preferences/protobuf/i1;->unknownFields:Landroidx/datastore/preferences/protobuf/n4;

    .line 167
    :cond_6
    return p2

    .line 168
    :pswitch_4
    if-ne p7, v7, :cond_f

    .line 170
    move-object p7, p2

    .line 171
    move/from16 p8, p3

    .line 173
    move/from16 p9, p4

    .line 175
    move p6, p5

    .line 176
    move-object/from16 p11, p14

    .line 178
    move-object/from16 p10, v6

    .line 180
    invoke-static/range {p6 .. p11}, Landroidx/datastore/preferences/protobuf/l;->c(I[BIILandroidx/datastore/preferences/protobuf/p1$k;Landroidx/datastore/preferences/protobuf/l$b;)I

    .line 183
    move-result p1

    .line 184
    return p1

    .line 185
    :pswitch_5
    if-ne p7, v7, :cond_f

    .line 187
    invoke-direct {p0, v1}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 190
    move-result-object p6

    .line 191
    move-object/from16 p8, p2

    .line 193
    move/from16 p9, p3

    .line 195
    move/from16 p10, p4

    .line 197
    move p7, p5

    .line 198
    move-object/from16 p12, p14

    .line 200
    move-object/from16 p11, v6

    .line 202
    invoke-static/range {p6 .. p12}, Landroidx/datastore/preferences/protobuf/l;->q(Landroidx/datastore/preferences/protobuf/n3;I[BIILandroidx/datastore/preferences/protobuf/p1$k;Landroidx/datastore/preferences/protobuf/l$b;)I

    .line 205
    move-result p1

    .line 206
    return p1

    .line 207
    :pswitch_6
    if-ne p7, v7, :cond_f

    .line 209
    const-wide/32 v0, 0x20000000

    .line 212
    and-long v0, p9, v0

    .line 214
    const-wide/16 v2, 0x0

    .line 216
    cmp-long p1, v0, v2

    .line 218
    if-nez p1, :cond_7

    .line 220
    move-object p7, p2

    .line 221
    move/from16 p8, p3

    .line 223
    move/from16 p9, p4

    .line 225
    move p6, p5

    .line 226
    move-object/from16 p11, p14

    .line 228
    move-object/from16 p10, v6

    .line 230
    invoke-static/range {p6 .. p11}, Landroidx/datastore/preferences/protobuf/l;->D(I[BIILandroidx/datastore/preferences/protobuf/p1$k;Landroidx/datastore/preferences/protobuf/l$b;)I

    .line 233
    move-result p1

    .line 234
    return p1

    .line 235
    :cond_7
    move-object p7, p2

    .line 236
    move/from16 p8, p3

    .line 238
    move/from16 p9, p4

    .line 240
    move p6, p5

    .line 241
    move-object/from16 p11, p14

    .line 243
    move-object/from16 p10, v6

    .line 245
    invoke-static/range {p6 .. p11}, Landroidx/datastore/preferences/protobuf/l;->E(I[BIILandroidx/datastore/preferences/protobuf/p1$k;Landroidx/datastore/preferences/protobuf/l$b;)I

    .line 248
    move-result p1

    .line 249
    return p1

    .line 250
    :pswitch_7
    move-object/from16 p1, p14

    .line 252
    if-ne p7, v7, :cond_8

    .line 254
    invoke-static {p2, p3, v6, p1}, Landroidx/datastore/preferences/protobuf/l;->r([BILandroidx/datastore/preferences/protobuf/p1$k;Landroidx/datastore/preferences/protobuf/l$b;)I

    .line 257
    move-result p1

    .line 258
    return p1

    .line 259
    :cond_8
    if-nez p7, :cond_f

    .line 261
    move-object/from16 p11, p1

    .line 263
    move-object p7, p2

    .line 264
    move/from16 p8, p3

    .line 266
    move/from16 p9, p4

    .line 268
    move p6, p5

    .line 269
    move-object/from16 p10, v6

    .line 271
    invoke-static/range {p6 .. p11}, Landroidx/datastore/preferences/protobuf/l;->a(I[BIILandroidx/datastore/preferences/protobuf/p1$k;Landroidx/datastore/preferences/protobuf/l$b;)I

    .line 274
    move-result p1

    .line 275
    return p1

    .line 276
    :pswitch_8
    move-object/from16 v2, p14

    .line 278
    if-ne p7, v7, :cond_9

    .line 280
    invoke-static {p2, p3, v6, v2}, Landroidx/datastore/preferences/protobuf/l;->t([BILandroidx/datastore/preferences/protobuf/p1$k;Landroidx/datastore/preferences/protobuf/l$b;)I

    .line 283
    move-result p1

    .line 284
    return p1

    .line 285
    :cond_9
    if-ne p7, v3, :cond_f

    .line 287
    move-object p7, p2

    .line 288
    move/from16 p8, p3

    .line 290
    move/from16 p9, p4

    .line 292
    move p6, p5

    .line 293
    move-object/from16 p11, v2

    .line 295
    move-object/from16 p10, v6

    .line 297
    invoke-static/range {p6 .. p11}, Landroidx/datastore/preferences/protobuf/l;->i(I[BIILandroidx/datastore/preferences/protobuf/p1$k;Landroidx/datastore/preferences/protobuf/l$b;)I

    .line 300
    move-result p1

    .line 301
    return p1

    .line 302
    :pswitch_9
    move-object/from16 p1, p14

    .line 304
    if-ne p7, v7, :cond_a

    .line 306
    invoke-static {p2, p3, v6, p1}, Landroidx/datastore/preferences/protobuf/l;->u([BILandroidx/datastore/preferences/protobuf/p1$k;Landroidx/datastore/preferences/protobuf/l$b;)I

    .line 309
    move-result p1

    .line 310
    return p1

    .line 311
    :cond_a
    if-ne p7, v2, :cond_f

    .line 313
    move-object/from16 p11, p1

    .line 315
    move-object p7, p2

    .line 316
    move/from16 p8, p3

    .line 318
    move/from16 p9, p4

    .line 320
    move p6, p5

    .line 321
    move-object/from16 p10, v6

    .line 323
    invoke-static/range {p6 .. p11}, Landroidx/datastore/preferences/protobuf/l;->k(I[BIILandroidx/datastore/preferences/protobuf/p1$k;Landroidx/datastore/preferences/protobuf/l$b;)I

    .line 326
    move-result p1

    .line 327
    return p1

    .line 328
    :pswitch_a
    move-object/from16 p1, p14

    .line 330
    if-ne p7, v7, :cond_b

    .line 332
    invoke-static {p2, p3, v6, p1}, Landroidx/datastore/preferences/protobuf/l;->y([BILandroidx/datastore/preferences/protobuf/p1$k;Landroidx/datastore/preferences/protobuf/l$b;)I

    .line 335
    move-result p1

    .line 336
    return p1

    .line 337
    :cond_b
    if-nez p7, :cond_f

    .line 339
    move-object/from16 p11, p1

    .line 341
    move-object p7, p2

    .line 342
    move/from16 p8, p3

    .line 344
    move/from16 p9, p4

    .line 346
    move p6, p5

    .line 347
    move-object/from16 p10, v6

    .line 349
    invoke-static/range {p6 .. p11}, Landroidx/datastore/preferences/protobuf/l;->J(I[BIILandroidx/datastore/preferences/protobuf/p1$k;Landroidx/datastore/preferences/protobuf/l$b;)I

    .line 352
    move-result p1

    .line 353
    return p1

    .line 354
    :pswitch_b
    move-object/from16 p1, p14

    .line 356
    if-ne p7, v7, :cond_c

    .line 358
    invoke-static {p2, p3, v6, p1}, Landroidx/datastore/preferences/protobuf/l;->z([BILandroidx/datastore/preferences/protobuf/p1$k;Landroidx/datastore/preferences/protobuf/l$b;)I

    .line 361
    move-result p1

    .line 362
    return p1

    .line 363
    :cond_c
    if-nez p7, :cond_f

    .line 365
    move-object/from16 p11, p1

    .line 367
    move-object p7, p2

    .line 368
    move/from16 p8, p3

    .line 370
    move/from16 p9, p4

    .line 372
    move p6, p5

    .line 373
    move-object/from16 p10, v6

    .line 375
    invoke-static/range {p6 .. p11}, Landroidx/datastore/preferences/protobuf/l;->M(I[BIILandroidx/datastore/preferences/protobuf/p1$k;Landroidx/datastore/preferences/protobuf/l$b;)I

    .line 378
    move-result p1

    .line 379
    return p1

    .line 380
    :pswitch_c
    move-object/from16 v2, p14

    .line 382
    if-ne p7, v7, :cond_d

    .line 384
    invoke-static {p2, p3, v6, v2}, Landroidx/datastore/preferences/protobuf/l;->v([BILandroidx/datastore/preferences/protobuf/p1$k;Landroidx/datastore/preferences/protobuf/l$b;)I

    .line 387
    move-result p1

    .line 388
    return p1

    .line 389
    :cond_d
    if-ne p7, v3, :cond_f

    .line 391
    move-object p7, p2

    .line 392
    move/from16 p8, p3

    .line 394
    move/from16 p9, p4

    .line 396
    move p6, p5

    .line 397
    move-object/from16 p11, v2

    .line 399
    move-object/from16 p10, v6

    .line 401
    invoke-static/range {p6 .. p11}, Landroidx/datastore/preferences/protobuf/l;->m(I[BIILandroidx/datastore/preferences/protobuf/p1$k;Landroidx/datastore/preferences/protobuf/l$b;)I

    .line 404
    move-result p1

    .line 405
    return p1

    .line 406
    :pswitch_d
    move-object/from16 p1, p14

    .line 408
    if-ne p7, v7, :cond_e

    .line 410
    invoke-static {p2, p3, v6, p1}, Landroidx/datastore/preferences/protobuf/l;->s([BILandroidx/datastore/preferences/protobuf/p1$k;Landroidx/datastore/preferences/protobuf/l$b;)I

    .line 413
    move-result p1

    .line 414
    return p1

    .line 415
    :cond_e
    if-ne p7, v2, :cond_f

    .line 417
    move-object/from16 p11, p1

    .line 419
    move-object p7, p2

    .line 420
    move/from16 p8, p3

    .line 422
    move/from16 p9, p4

    .line 424
    move p6, p5

    .line 425
    move-object/from16 p10, v6

    .line 427
    invoke-static/range {p6 .. p11}, Landroidx/datastore/preferences/protobuf/l;->e(I[BIILandroidx/datastore/preferences/protobuf/p1$k;Landroidx/datastore/preferences/protobuf/l$b;)I

    .line 430
    move-result p1

    .line 431
    return p1

    .line 432
    :cond_f
    :goto_2
    return p3

    .line 40
    :pswitch_data_0
    .packed-switch 0x12
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_a
        :pswitch_3
        :pswitch_8
        :pswitch_9
        :pswitch_2
        :pswitch_1
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_a
        :pswitch_3
        :pswitch_8
        :pswitch_9
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private f0(I)I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/datastore/preferences/protobuf/o2;->c:I

    .line 3
    if-lt p1, v0, :cond_0

    .line 5
    iget v0, p0, Landroidx/datastore/preferences/protobuf/o2;->d:I

    .line 7
    if-gt p1, v0, :cond_0

    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-direct {p0, p1, v0}, Landroidx/datastore/preferences/protobuf/o2;->p0(II)I

    .line 13
    move-result p1

    .line 14
    return p1

    .line 15
    :cond_0
    const/4 p1, -0x1

    .line 16
    return p1
.end method

.method private g0(II)I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/datastore/preferences/protobuf/o2;->c:I

    .line 3
    if-lt p1, v0, :cond_0

    .line 5
    iget v0, p0, Landroidx/datastore/preferences/protobuf/o2;->d:I

    .line 7
    if-gt p1, v0, :cond_0

    .line 9
    invoke-direct {p0, p1, p2}, Landroidx/datastore/preferences/protobuf/o2;->p0(II)I

    .line 12
    move-result p1

    .line 13
    return p1

    .line 14
    :cond_0
    const/4 p1, -0x1

    .line 15
    return p1
.end method

.method private h0(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 3
    add-int/lit8 p1, p1, 0x2

    .line 5
    aget p1, v0, p1

    .line 7
    return p1
.end method

.method private i(Ljava/lang/Object;Ljava/lang/Object;I)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;I)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 4
    move-result p1

    .line 5
    invoke-direct {p0, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 8
    move-result p2

    .line 9
    if-ne p1, p2, :cond_0

    .line 11
    const/4 p1, 0x1

    .line 12
    return p1

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method

.method private i0(Ljava/lang/Object;JLandroidx/datastore/preferences/protobuf/l3;Landroidx/datastore/preferences/protobuf/n3;Landroidx/datastore/preferences/protobuf/s0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "J",
            "Landroidx/datastore/preferences/protobuf/l3;",
            "Landroidx/datastore/preferences/protobuf/n3<",
            "TE;>;",
            "Landroidx/datastore/preferences/protobuf/s0;",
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
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 3
    invoke-virtual {v0, p1, p2, p3}, Landroidx/datastore/preferences/protobuf/w1;->e(Ljava/lang/Object;J)Ljava/util/List;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p4, p1, p5, p6}, Landroidx/datastore/preferences/protobuf/l3;->R(Ljava/util/List;Landroidx/datastore/preferences/protobuf/n3;Landroidx/datastore/preferences/protobuf/s0;)V

    .line 10
    return-void
.end method

.method private static j(Ljava/lang/Object;J)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;J)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/datastore/preferences/protobuf/q4;->u(Ljava/lang/Object;J)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private j0(Ljava/lang/Object;ILandroidx/datastore/preferences/protobuf/l3;Landroidx/datastore/preferences/protobuf/n3;Landroidx/datastore/preferences/protobuf/s0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "I",
            "Landroidx/datastore/preferences/protobuf/l3;",
            "Landroidx/datastore/preferences/protobuf/n3<",
            "TE;>;",
            "Landroidx/datastore/preferences/protobuf/s0;",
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
    const v0, 0xfffff

    .line 4
    and-int/2addr p2, v0

    .line 5
    int-to-long v0, p2

    .line 6
    iget-object p2, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 8
    invoke-virtual {p2, p1, v0, v1}, Landroidx/datastore/preferences/protobuf/w1;->e(Ljava/lang/Object;J)Ljava/util/List;

    .line 11
    move-result-object p1

    .line 12
    invoke-interface {p3, p1, p4, p5}, Landroidx/datastore/preferences/protobuf/l3;->N(Ljava/util/List;Landroidx/datastore/preferences/protobuf/n3;Landroidx/datastore/preferences/protobuf/s0;)V

    .line 15
    return-void
.end method

.method private k([BIILandroidx/datastore/preferences/protobuf/b2$b;Ljava/util/Map;Landroidx/datastore/preferences/protobuf/l$b;)I
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">([BII",
            "Landroidx/datastore/preferences/protobuf/b2$b<",
            "TK;TV;>;",
            "Ljava/util/Map<",
            "TK;TV;>;",
            "Landroidx/datastore/preferences/protobuf/l$b;",
            ")I"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v6, p6

    .line 3
    invoke-static {p1, p2, v6}, Landroidx/datastore/preferences/protobuf/l;->I([BILandroidx/datastore/preferences/protobuf/l$b;)I

    .line 6
    move-result p2

    .line 7
    iget v0, v6, Landroidx/datastore/preferences/protobuf/l$b;->a:I

    .line 9
    if-ltz v0, :cond_6

    .line 11
    sub-int v1, p3, p2

    .line 13
    if-gt v0, v1, :cond_6

    .line 15
    add-int v7, p2, v0

    .line 17
    iget-object v0, p4, Landroidx/datastore/preferences/protobuf/b2$b;->b:Ljava/lang/Object;

    .line 19
    iget-object v1, p4, Landroidx/datastore/preferences/protobuf/b2$b;->d:Ljava/lang/Object;

    .line 21
    move-object v8, v0

    .line 22
    move-object v9, v1

    .line 23
    :goto_0
    if-ge p2, v7, :cond_4

    .line 25
    add-int/lit8 v0, p2, 0x1

    .line 27
    aget-byte p2, p1, p2

    .line 29
    if-gez p2, :cond_0

    .line 31
    invoke-static {p2, p1, v0, v6}, Landroidx/datastore/preferences/protobuf/l;->H(I[BILandroidx/datastore/preferences/protobuf/l$b;)I

    .line 34
    move-result v0

    .line 35
    iget p2, v6, Landroidx/datastore/preferences/protobuf/l$b;->a:I

    .line 37
    :cond_0
    move v2, v0

    .line 38
    ushr-int/lit8 v0, p2, 0x3

    .line 40
    and-int/lit8 v1, p2, 0x7

    .line 42
    const/4 v3, 0x1

    .line 43
    if-eq v0, v3, :cond_2

    .line 45
    const/4 v3, 0x2

    .line 46
    if-eq v0, v3, :cond_1

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    iget-object v0, p4, Landroidx/datastore/preferences/protobuf/b2$b;->c:Landroidx/datastore/preferences/protobuf/u4$b;

    .line 51
    invoke-virtual {v0}, Landroidx/datastore/preferences/protobuf/u4$b;->b()I

    .line 54
    move-result v0

    .line 55
    if-ne v1, v0, :cond_3

    .line 57
    iget-object v4, p4, Landroidx/datastore/preferences/protobuf/b2$b;->c:Landroidx/datastore/preferences/protobuf/u4$b;

    .line 59
    iget-object p2, p4, Landroidx/datastore/preferences/protobuf/b2$b;->d:Ljava/lang/Object;

    .line 61
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    move-result-object v5

    .line 65
    move-object v0, p0

    .line 66
    move-object v1, p1

    .line 67
    move v3, p3

    .line 68
    invoke-direct/range {v0 .. v6}, Landroidx/datastore/preferences/protobuf/o2;->l([BIILandroidx/datastore/preferences/protobuf/u4$b;Ljava/lang/Class;Landroidx/datastore/preferences/protobuf/l$b;)I

    .line 71
    move-result p2

    .line 72
    iget-object v9, v6, Landroidx/datastore/preferences/protobuf/l$b;->c:Ljava/lang/Object;

    .line 74
    goto :goto_0

    .line 75
    :cond_2
    iget-object v0, p4, Landroidx/datastore/preferences/protobuf/b2$b;->a:Landroidx/datastore/preferences/protobuf/u4$b;

    .line 77
    invoke-virtual {v0}, Landroidx/datastore/preferences/protobuf/u4$b;->b()I

    .line 80
    move-result v0

    .line 81
    if-ne v1, v0, :cond_3

    .line 83
    iget-object v4, p4, Landroidx/datastore/preferences/protobuf/b2$b;->a:Landroidx/datastore/preferences/protobuf/u4$b;

    .line 85
    const/4 v5, 0x0

    .line 86
    move-object v0, p0

    .line 87
    move-object v1, p1

    .line 88
    move v3, p3

    .line 89
    invoke-direct/range {v0 .. v6}, Landroidx/datastore/preferences/protobuf/o2;->l([BIILandroidx/datastore/preferences/protobuf/u4$b;Ljava/lang/Class;Landroidx/datastore/preferences/protobuf/l$b;)I

    .line 92
    move-result p2

    .line 93
    iget-object v8, v6, Landroidx/datastore/preferences/protobuf/l$b;->c:Ljava/lang/Object;

    .line 95
    goto :goto_0

    .line 96
    :cond_3
    :goto_1
    invoke-static {p2, p1, v2, p3, v6}, Landroidx/datastore/preferences/protobuf/l;->N(I[BIILandroidx/datastore/preferences/protobuf/l$b;)I

    .line 99
    move-result p2

    .line 100
    goto :goto_0

    .line 101
    :cond_4
    if-ne p2, v7, :cond_5

    .line 103
    invoke-interface {p5, v8, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    return v7

    .line 107
    :cond_5
    invoke-static {}, Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;->h()Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;

    .line 110
    move-result-object p1

    .line 111
    throw p1

    .line 112
    :cond_6
    invoke-static {}, Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;->l()Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;

    .line 115
    move-result-object p1

    .line 116
    throw p1
.end method

.method private k0(Ljava/lang/Object;ILandroidx/datastore/preferences/protobuf/l3;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p2}, Landroidx/datastore/preferences/protobuf/o2;->A(I)Z

    .line 4
    move-result v0

    .line 5
    const v1, 0xfffff

    .line 8
    if-eqz v0, :cond_0

    .line 10
    and-int/2addr p2, v1

    .line 11
    int-to-long v0, p2

    .line 12
    invoke-interface {p3}, Landroidx/datastore/preferences/protobuf/l3;->I()Ljava/lang/String;

    .line 15
    move-result-object p2

    .line 16
    invoke-static {p1, v0, v1, p2}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 19
    return-void

    .line 20
    :cond_0
    iget-boolean v0, p0, Landroidx/datastore/preferences/protobuf/o2;->g:Z

    .line 22
    if-eqz v0, :cond_1

    .line 24
    and-int/2addr p2, v1

    .line 25
    int-to-long v0, p2

    .line 26
    invoke-interface {p3}, Landroidx/datastore/preferences/protobuf/l3;->G()Ljava/lang/String;

    .line 29
    move-result-object p2

    .line 30
    invoke-static {p1, v0, v1, p2}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 33
    return-void

    .line 34
    :cond_1
    and-int/2addr p2, v1

    .line 35
    int-to-long v0, p2

    .line 36
    invoke-interface {p3}, Landroidx/datastore/preferences/protobuf/l3;->g()Landroidx/datastore/preferences/protobuf/w;

    .line 39
    move-result-object p2

    .line 40
    invoke-static {p1, v0, v1, p2}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 43
    return-void
.end method

.method private l([BIILandroidx/datastore/preferences/protobuf/u4$b;Ljava/lang/Class;Landroidx/datastore/preferences/protobuf/l$b;)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([BII",
            "Landroidx/datastore/preferences/protobuf/u4$b;",
            "Ljava/lang/Class<",
            "*>;",
            "Landroidx/datastore/preferences/protobuf/l$b;",
            ")I"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/datastore/preferences/protobuf/o2$a;->a:[I

    .line 3
    invoke-virtual {p4}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result p4

    .line 7
    aget p4, v0, p4

    .line 9
    packed-switch p4, :pswitch_data_0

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
    invoke-static {p1, p2, p6}, Landroidx/datastore/preferences/protobuf/l;->F([BILandroidx/datastore/preferences/protobuf/l$b;)I

    .line 23
    move-result p1

    .line 24
    return p1

    .line 25
    :pswitch_1
    invoke-static {p1, p2, p6}, Landroidx/datastore/preferences/protobuf/l;->L([BILandroidx/datastore/preferences/protobuf/l$b;)I

    .line 28
    move-result p1

    .line 29
    iget-wide p2, p6, Landroidx/datastore/preferences/protobuf/l$b;->b:J

    .line 31
    invoke-static {p2, p3}, Landroidx/datastore/preferences/protobuf/z;->c(J)J

    .line 34
    move-result-wide p2

    .line 35
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 38
    move-result-object p2

    .line 39
    iput-object p2, p6, Landroidx/datastore/preferences/protobuf/l$b;->c:Ljava/lang/Object;

    .line 41
    return p1

    .line 42
    :pswitch_2
    invoke-static {p1, p2, p6}, Landroidx/datastore/preferences/protobuf/l;->I([BILandroidx/datastore/preferences/protobuf/l$b;)I

    .line 45
    move-result p1

    .line 46
    iget p2, p6, Landroidx/datastore/preferences/protobuf/l$b;->a:I

    .line 48
    invoke-static {p2}, Landroidx/datastore/preferences/protobuf/z;->b(I)I

    .line 51
    move-result p2

    .line 52
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    move-result-object p2

    .line 56
    iput-object p2, p6, Landroidx/datastore/preferences/protobuf/l$b;->c:Ljava/lang/Object;

    .line 58
    return p1

    .line 59
    :pswitch_3
    invoke-static {}, Landroidx/datastore/preferences/protobuf/g3;->a()Landroidx/datastore/preferences/protobuf/g3;

    .line 62
    move-result-object p4

    .line 63
    invoke-virtual {p4, p5}, Landroidx/datastore/preferences/protobuf/g3;->i(Ljava/lang/Class;)Landroidx/datastore/preferences/protobuf/n3;

    .line 66
    move-result-object p4

    .line 67
    invoke-static {p4, p1, p2, p3, p6}, Landroidx/datastore/preferences/protobuf/l;->p(Landroidx/datastore/preferences/protobuf/n3;[BIILandroidx/datastore/preferences/protobuf/l$b;)I

    .line 70
    move-result p1

    .line 71
    return p1

    .line 72
    :pswitch_4
    invoke-static {p1, p2, p6}, Landroidx/datastore/preferences/protobuf/l;->L([BILandroidx/datastore/preferences/protobuf/l$b;)I

    .line 75
    move-result p1

    .line 76
    iget-wide p2, p6, Landroidx/datastore/preferences/protobuf/l$b;->b:J

    .line 78
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 81
    move-result-object p2

    .line 82
    iput-object p2, p6, Landroidx/datastore/preferences/protobuf/l$b;->c:Ljava/lang/Object;

    .line 84
    return p1

    .line 85
    :pswitch_5
    invoke-static {p1, p2, p6}, Landroidx/datastore/preferences/protobuf/l;->I([BILandroidx/datastore/preferences/protobuf/l$b;)I

    .line 88
    move-result p1

    .line 89
    iget p2, p6, Landroidx/datastore/preferences/protobuf/l$b;->a:I

    .line 91
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 94
    move-result-object p2

    .line 95
    iput-object p2, p6, Landroidx/datastore/preferences/protobuf/l$b;->c:Ljava/lang/Object;

    .line 97
    return p1

    .line 98
    :pswitch_6
    invoke-static {p1, p2}, Landroidx/datastore/preferences/protobuf/l;->l([BI)F

    .line 101
    move-result p1

    .line 102
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 105
    move-result-object p1

    .line 106
    iput-object p1, p6, Landroidx/datastore/preferences/protobuf/l$b;->c:Ljava/lang/Object;

    .line 108
    add-int/lit8 p2, p2, 0x4

    .line 110
    return p2

    .line 111
    :pswitch_7
    invoke-static {p1, p2}, Landroidx/datastore/preferences/protobuf/l;->j([BI)J

    .line 114
    move-result-wide p3

    .line 115
    invoke-static {p3, p4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 118
    move-result-object p1

    .line 119
    iput-object p1, p6, Landroidx/datastore/preferences/protobuf/l$b;->c:Ljava/lang/Object;

    .line 121
    add-int/lit8 p2, p2, 0x8

    .line 123
    return p2

    .line 124
    :pswitch_8
    invoke-static {p1, p2}, Landroidx/datastore/preferences/protobuf/l;->h([BI)I

    .line 127
    move-result p1

    .line 128
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 131
    move-result-object p1

    .line 132
    iput-object p1, p6, Landroidx/datastore/preferences/protobuf/l$b;->c:Ljava/lang/Object;

    .line 134
    add-int/lit8 p2, p2, 0x4

    .line 136
    return p2

    .line 137
    :pswitch_9
    invoke-static {p1, p2}, Landroidx/datastore/preferences/protobuf/l;->d([BI)D

    .line 140
    move-result-wide p3

    .line 141
    invoke-static {p3, p4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 144
    move-result-object p1

    .line 145
    iput-object p1, p6, Landroidx/datastore/preferences/protobuf/l$b;->c:Ljava/lang/Object;

    .line 147
    add-int/lit8 p2, p2, 0x8

    .line 149
    return p2

    .line 150
    :pswitch_a
    invoke-static {p1, p2, p6}, Landroidx/datastore/preferences/protobuf/l;->b([BILandroidx/datastore/preferences/protobuf/l$b;)I

    .line 153
    move-result p1

    .line 154
    return p1

    .line 155
    :pswitch_b
    invoke-static {p1, p2, p6}, Landroidx/datastore/preferences/protobuf/l;->L([BILandroidx/datastore/preferences/protobuf/l$b;)I

    .line 158
    move-result p1

    .line 159
    iget-wide p2, p6, Landroidx/datastore/preferences/protobuf/l$b;->b:J

    .line 161
    const-wide/16 p4, 0x0

    .line 163
    cmp-long p2, p2, p4

    .line 165
    if-eqz p2, :cond_0

    .line 167
    const/4 p2, 0x1

    .line 168
    goto :goto_0

    .line 169
    :cond_0
    const/4 p2, 0x0

    .line 170
    :goto_0
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 173
    move-result-object p2

    .line 174
    iput-object p2, p6, Landroidx/datastore/preferences/protobuf/l$b;->c:Ljava/lang/Object;

    .line 176
    return p1

    .line 9
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_8
        :pswitch_7
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_4
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private l0(Ljava/lang/Object;ILandroidx/datastore/preferences/protobuf/l3;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p2}, Landroidx/datastore/preferences/protobuf/o2;->A(I)Z

    .line 4
    move-result v0

    .line 5
    const v1, 0xfffff

    .line 8
    if-eqz v0, :cond_0

    .line 10
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 12
    and-int/2addr p2, v1

    .line 13
    int-to-long v1, p2

    .line 14
    invoke-virtual {v0, p1, v1, v2}, Landroidx/datastore/preferences/protobuf/w1;->e(Ljava/lang/Object;J)Ljava/util/List;

    .line 17
    move-result-object p1

    .line 18
    invoke-interface {p3, p1}, Landroidx/datastore/preferences/protobuf/l3;->A(Ljava/util/List;)V

    .line 21
    return-void

    .line 22
    :cond_0
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 24
    and-int/2addr p2, v1

    .line 25
    int-to-long v1, p2

    .line 26
    invoke-virtual {v0, p1, v1, v2}, Landroidx/datastore/preferences/protobuf/w1;->e(Ljava/lang/Object;J)Ljava/util/List;

    .line 29
    move-result-object p1

    .line 30
    invoke-interface {p3, p1}, Landroidx/datastore/preferences/protobuf/l3;->n(Ljava/util/List;)V

    .line 33
    return-void
.end method

.method private static m(Ljava/lang/Object;J)D
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;J)D"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/datastore/preferences/protobuf/q4;->D(Ljava/lang/Object;J)D

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method private static m0(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/reflect/Field;"
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 4
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/NoSuchFieldException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-object p0

    .line 6
    :catch_0
    invoke-virtual {p0}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    .line 9
    move-result-object v0

    .line 10
    array-length v1, v0

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    if-ge v2, v1, :cond_1

    .line 14
    aget-object v3, v0, v2

    .line 16
    invoke-virtual {v3}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    .line 19
    move-result-object v4

    .line 20
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    move-result v4

    .line 24
    if-eqz v4, :cond_0

    .line 26
    return-object v3

    .line 27
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    new-instance v1, Ljava/lang/RuntimeException;

    .line 32
    const-string v2, "Field "

    .line 34
    const-string v3, " for "

    .line 36
    invoke-static {v2, p1, v3}, Landroidx/appcompat/view/g;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    move-result-object p1

    .line 40
    const-string v2, " not found. Known fields are "

    .line 42
    invoke-static {p0, p1, v2}, Landroidx/datastore/preferences/protobuf/m2;->a(Ljava/lang/Class;Ljava/lang/StringBuilder;Ljava/lang/String;)V

    .line 45
    invoke-static {v0}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 48
    move-result-object p0

    .line 49
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    move-result-object p0

    .line 56
    invoke-direct {v1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 59
    throw v1
.end method

.method private n(Ljava/lang/Object;Ljava/lang/Object;I)Z
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;I)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p3}, Landroidx/datastore/preferences/protobuf/o2;->s0(I)I

    .line 4
    move-result v0

    .line 5
    const v1, 0xfffff

    .line 8
    and-int/2addr v1, v0

    .line 9
    int-to-long v1, v1

    .line 10
    invoke-static {v0}, Landroidx/datastore/preferences/protobuf/o2;->r0(I)I

    .line 13
    move-result v0

    .line 14
    const/4 v3, 0x0

    .line 15
    const/4 v4, 0x1

    .line 16
    packed-switch v0, :pswitch_data_0

    .line 19
    return v4

    .line 20
    :pswitch_0
    invoke-direct {p0, p1, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->G(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 23
    move-result p3

    .line 24
    if-eqz p3, :cond_0

    .line 26
    invoke-static {p1, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 29
    move-result-object p1

    .line 30
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 33
    move-result-object p2

    .line 34
    invoke-static {p1, p2}, Landroidx/datastore/preferences/protobuf/p3;->N(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 37
    move-result p1

    .line 38
    if-eqz p1, :cond_0

    .line 40
    return v4

    .line 41
    :cond_0
    return v3

    .line 42
    :pswitch_1
    invoke-static {p1, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 45
    move-result-object p1

    .line 46
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 49
    move-result-object p2

    .line 50
    invoke-static {p1, p2}, Landroidx/datastore/preferences/protobuf/p3;->N(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 53
    move-result p1

    .line 54
    return p1

    .line 55
    :pswitch_2
    invoke-static {p1, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 58
    move-result-object p1

    .line 59
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 62
    move-result-object p2

    .line 63
    invoke-static {p1, p2}, Landroidx/datastore/preferences/protobuf/p3;->N(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 66
    move-result p1

    .line 67
    return p1

    .line 68
    :pswitch_3
    invoke-direct {p0, p1, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 71
    move-result p3

    .line 72
    if-eqz p3, :cond_1

    .line 74
    invoke-static {p1, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 77
    move-result-object p1

    .line 78
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 81
    move-result-object p2

    .line 82
    invoke-static {p1, p2}, Landroidx/datastore/preferences/protobuf/p3;->N(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 85
    move-result p1

    .line 86
    if-eqz p1, :cond_1

    .line 88
    return v4

    .line 89
    :cond_1
    return v3

    .line 90
    :pswitch_4
    invoke-direct {p0, p1, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 93
    move-result p3

    .line 94
    if-eqz p3, :cond_2

    .line 96
    invoke-static {p1, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 99
    move-result-wide v5

    .line 100
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 103
    move-result-wide p1

    .line 104
    cmp-long p1, v5, p1

    .line 106
    if-nez p1, :cond_2

    .line 108
    return v4

    .line 109
    :cond_2
    return v3

    .line 110
    :pswitch_5
    invoke-direct {p0, p1, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 113
    move-result p3

    .line 114
    if-eqz p3, :cond_3

    .line 116
    invoke-static {p1, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 119
    move-result p1

    .line 120
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 123
    move-result p2

    .line 124
    if-ne p1, p2, :cond_3

    .line 126
    return v4

    .line 127
    :cond_3
    return v3

    .line 128
    :pswitch_6
    invoke-direct {p0, p1, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 131
    move-result p3

    .line 132
    if-eqz p3, :cond_4

    .line 134
    invoke-static {p1, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 137
    move-result-wide v5

    .line 138
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 141
    move-result-wide p1

    .line 142
    cmp-long p1, v5, p1

    .line 144
    if-nez p1, :cond_4

    .line 146
    return v4

    .line 147
    :cond_4
    return v3

    .line 148
    :pswitch_7
    invoke-direct {p0, p1, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 151
    move-result p3

    .line 152
    if-eqz p3, :cond_5

    .line 154
    invoke-static {p1, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 157
    move-result p1

    .line 158
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 161
    move-result p2

    .line 162
    if-ne p1, p2, :cond_5

    .line 164
    return v4

    .line 165
    :cond_5
    return v3

    .line 166
    :pswitch_8
    invoke-direct {p0, p1, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 169
    move-result p3

    .line 170
    if-eqz p3, :cond_6

    .line 172
    invoke-static {p1, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 175
    move-result p1

    .line 176
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 179
    move-result p2

    .line 180
    if-ne p1, p2, :cond_6

    .line 182
    return v4

    .line 183
    :cond_6
    return v3

    .line 184
    :pswitch_9
    invoke-direct {p0, p1, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 187
    move-result p3

    .line 188
    if-eqz p3, :cond_7

    .line 190
    invoke-static {p1, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 193
    move-result p1

    .line 194
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 197
    move-result p2

    .line 198
    if-ne p1, p2, :cond_7

    .line 200
    return v4

    .line 201
    :cond_7
    return v3

    .line 202
    :pswitch_a
    invoke-direct {p0, p1, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 205
    move-result p3

    .line 206
    if-eqz p3, :cond_8

    .line 208
    invoke-static {p1, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 211
    move-result-object p1

    .line 212
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 215
    move-result-object p2

    .line 216
    invoke-static {p1, p2}, Landroidx/datastore/preferences/protobuf/p3;->N(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 219
    move-result p1

    .line 220
    if-eqz p1, :cond_8

    .line 222
    return v4

    .line 223
    :cond_8
    return v3

    .line 224
    :pswitch_b
    invoke-direct {p0, p1, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 227
    move-result p3

    .line 228
    if-eqz p3, :cond_9

    .line 230
    invoke-static {p1, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 233
    move-result-object p1

    .line 234
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 237
    move-result-object p2

    .line 238
    invoke-static {p1, p2}, Landroidx/datastore/preferences/protobuf/p3;->N(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 241
    move-result p1

    .line 242
    if-eqz p1, :cond_9

    .line 244
    return v4

    .line 245
    :cond_9
    return v3

    .line 246
    :pswitch_c
    invoke-direct {p0, p1, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 249
    move-result p3

    .line 250
    if-eqz p3, :cond_a

    .line 252
    invoke-static {p1, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 255
    move-result-object p1

    .line 256
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 259
    move-result-object p2

    .line 260
    invoke-static {p1, p2}, Landroidx/datastore/preferences/protobuf/p3;->N(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 263
    move-result p1

    .line 264
    if-eqz p1, :cond_a

    .line 266
    return v4

    .line 267
    :cond_a
    return v3

    .line 268
    :pswitch_d
    invoke-direct {p0, p1, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 271
    move-result p3

    .line 272
    if-eqz p3, :cond_b

    .line 274
    invoke-static {p1, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->u(Ljava/lang/Object;J)Z

    .line 277
    move-result p1

    .line 278
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->u(Ljava/lang/Object;J)Z

    .line 281
    move-result p2

    .line 282
    if-ne p1, p2, :cond_b

    .line 284
    return v4

    .line 285
    :cond_b
    return v3

    .line 286
    :pswitch_e
    invoke-direct {p0, p1, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 289
    move-result p3

    .line 290
    if-eqz p3, :cond_c

    .line 292
    invoke-static {p1, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 295
    move-result p1

    .line 296
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 299
    move-result p2

    .line 300
    if-ne p1, p2, :cond_c

    .line 302
    return v4

    .line 303
    :cond_c
    return v3

    .line 304
    :pswitch_f
    invoke-direct {p0, p1, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 307
    move-result p3

    .line 308
    if-eqz p3, :cond_d

    .line 310
    invoke-static {p1, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 313
    move-result-wide v5

    .line 314
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 317
    move-result-wide p1

    .line 318
    cmp-long p1, v5, p1

    .line 320
    if-nez p1, :cond_d

    .line 322
    return v4

    .line 323
    :cond_d
    return v3

    .line 324
    :pswitch_10
    invoke-direct {p0, p1, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 327
    move-result p3

    .line 328
    if-eqz p3, :cond_e

    .line 330
    invoke-static {p1, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 333
    move-result p1

    .line 334
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 337
    move-result p2

    .line 338
    if-ne p1, p2, :cond_e

    .line 340
    return v4

    .line 341
    :cond_e
    return v3

    .line 342
    :pswitch_11
    invoke-direct {p0, p1, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 345
    move-result p3

    .line 346
    if-eqz p3, :cond_f

    .line 348
    invoke-static {p1, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 351
    move-result-wide v5

    .line 352
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 355
    move-result-wide p1

    .line 356
    cmp-long p1, v5, p1

    .line 358
    if-nez p1, :cond_f

    .line 360
    return v4

    .line 361
    :cond_f
    return v3

    .line 362
    :pswitch_12
    invoke-direct {p0, p1, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 365
    move-result p3

    .line 366
    if-eqz p3, :cond_10

    .line 368
    invoke-static {p1, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 371
    move-result-wide v5

    .line 372
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 375
    move-result-wide p1

    .line 376
    cmp-long p1, v5, p1

    .line 378
    if-nez p1, :cond_10

    .line 380
    return v4

    .line 381
    :cond_10
    return v3

    .line 382
    :pswitch_13
    invoke-direct {p0, p1, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 385
    move-result p3

    .line 386
    if-eqz p3, :cond_11

    .line 388
    invoke-static {p1, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->F(Ljava/lang/Object;J)F

    .line 391
    move-result p1

    .line 392
    invoke-static {p1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 395
    move-result p1

    .line 396
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->F(Ljava/lang/Object;J)F

    .line 399
    move-result p2

    .line 400
    invoke-static {p2}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 403
    move-result p2

    .line 404
    if-ne p1, p2, :cond_11

    .line 406
    return v4

    .line 407
    :cond_11
    return v3

    .line 408
    :pswitch_14
    invoke-direct {p0, p1, p2, p3}, Landroidx/datastore/preferences/protobuf/o2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 411
    move-result p3

    .line 412
    if-eqz p3, :cond_12

    .line 414
    invoke-static {p1, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->D(Ljava/lang/Object;J)D

    .line 417
    move-result-wide v5

    .line 418
    invoke-static {v5, v6}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 421
    move-result-wide v5

    .line 422
    invoke-static {p2, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->D(Ljava/lang/Object;J)D

    .line 425
    move-result-wide p1

    .line 426
    invoke-static {p1, p2}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 429
    move-result-wide p1

    .line 430
    cmp-long p1, v5, p1

    .line 432
    if-nez p1, :cond_12

    .line 434
    return v4

    .line 435
    :cond_12
    return v3

    .line 16
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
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
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method private n0(Ljava/lang/Object;I)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;I)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/datastore/preferences/protobuf/o2;->h:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    invoke-direct {p0, p2}, Landroidx/datastore/preferences/protobuf/o2;->h0(I)I

    .line 9
    move-result p2

    .line 10
    ushr-int/lit8 v0, p2, 0x14

    .line 12
    const/4 v1, 0x1

    .line 13
    shl-int v0, v1, v0

    .line 15
    const v1, 0xfffff

    .line 18
    and-int/2addr p2, v1

    .line 19
    int-to-long v1, p2

    .line 20
    invoke-static {p1, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 23
    move-result p2

    .line 24
    or-int/2addr p2, v0

    .line 25
    invoke-static {p1, v1, v2, p2}, Landroidx/datastore/preferences/protobuf/q4;->l0(Ljava/lang/Object;JI)V

    .line 28
    return-void
.end method

.method private final o(Ljava/lang/Object;ILjava/lang/Object;Landroidx/datastore/preferences/protobuf/m4;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<UT:",
            "Ljava/lang/Object;",
            "UB:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "ITUB;",
            "Landroidx/datastore/preferences/protobuf/m4<",
            "TUT;TUB;>;)TUB;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 3
    aget v3, v0, p2

    .line 5
    invoke-direct {p0, p2}, Landroidx/datastore/preferences/protobuf/o2;->s0(I)I

    .line 8
    move-result v0

    .line 9
    const v1, 0xfffff

    .line 12
    and-int/2addr v0, v1

    .line 13
    int-to-long v0, v0

    .line 14
    invoke-static {p1, v0, v1}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 17
    move-result-object p1

    .line 18
    if-nez p1, :cond_0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-direct {p0, p2}, Landroidx/datastore/preferences/protobuf/o2;->r(I)Landroidx/datastore/preferences/protobuf/p1$e;

    .line 24
    move-result-object v5

    .line 25
    if-nez v5, :cond_1

    .line 27
    :goto_0
    return-object p3

    .line 28
    :cond_1
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/o2;->q:Landroidx/datastore/preferences/protobuf/d2;

    .line 30
    invoke-interface {v0, p1}, Landroidx/datastore/preferences/protobuf/d2;->e(Ljava/lang/Object;)Ljava/util/Map;

    .line 33
    move-result-object v4

    .line 34
    move-object v1, p0

    .line 35
    move v2, p2

    .line 36
    move-object v6, p3

    .line 37
    move-object v7, p4

    .line 38
    invoke-direct/range {v1 .. v7}, Landroidx/datastore/preferences/protobuf/o2;->p(IILjava/util/Map;Landroidx/datastore/preferences/protobuf/p1$e;Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/m4;)Ljava/lang/Object;

    .line 41
    move-result-object p1

    .line 42
    return-object p1
.end method

.method private o0(Ljava/lang/Object;II)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;II)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p3}, Landroidx/datastore/preferences/protobuf/o2;->h0(I)I

    .line 4
    move-result p3

    .line 5
    const v0, 0xfffff

    .line 8
    and-int/2addr p3, v0

    .line 9
    int-to-long v0, p3

    .line 10
    invoke-static {p1, v0, v1, p2}, Landroidx/datastore/preferences/protobuf/q4;->l0(Ljava/lang/Object;JI)V

    .line 13
    return-void
.end method

.method private final p(IILjava/util/Map;Landroidx/datastore/preferences/protobuf/p1$e;Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/m4;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            "UT:",
            "Ljava/lang/Object;",
            "UB:",
            "Ljava/lang/Object;",
            ">(II",
            "Ljava/util/Map<",
            "TK;TV;>;",
            "Landroidx/datastore/preferences/protobuf/p1$e;",
            "TUB;",
            "Landroidx/datastore/preferences/protobuf/m4<",
            "TUT;TUB;>;)TUB;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/o2;->q:Landroidx/datastore/preferences/protobuf/d2;

    .line 3
    invoke-direct {p0, p1}, Landroidx/datastore/preferences/protobuf/o2;->s(I)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/datastore/preferences/protobuf/d2;->b(Ljava/lang/Object;)Landroidx/datastore/preferences/protobuf/b2$b;

    .line 10
    move-result-object p1

    .line 11
    invoke-interface {p3}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 14
    move-result-object p3

    .line 15
    invoke-interface {p3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 18
    move-result-object p3

    .line 19
    :cond_0
    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_2

    .line 25
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Ljava/util/Map$Entry;

    .line 31
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Ljava/lang/Integer;

    .line 37
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 40
    move-result v1

    .line 41
    invoke-interface {p4, v1}, Landroidx/datastore/preferences/protobuf/p1$e;->a(I)Z

    .line 44
    move-result v1

    .line 45
    if-nez v1, :cond_0

    .line 47
    if-nez p5, :cond_1

    .line 49
    invoke-virtual {p6}, Landroidx/datastore/preferences/protobuf/m4;->n()Ljava/lang/Object;

    .line 52
    move-result-object p5

    .line 53
    :cond_1
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 56
    move-result-object v1

    .line 57
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 60
    move-result-object v2

    .line 61
    invoke-static {p1, v1, v2}, Landroidx/datastore/preferences/protobuf/b2;->b(Landroidx/datastore/preferences/protobuf/b2$b;Ljava/lang/Object;Ljava/lang/Object;)I

    .line 64
    move-result v1

    .line 65
    invoke-static {v1}, Landroidx/datastore/preferences/protobuf/w;->T(I)Landroidx/datastore/preferences/protobuf/w$h;

    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v1}, Landroidx/datastore/preferences/protobuf/w$h;->b()Landroidx/datastore/preferences/protobuf/CodedOutputStream;

    .line 72
    move-result-object v2

    .line 73
    :try_start_0
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 76
    move-result-object v3

    .line 77
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 80
    move-result-object v0

    .line 81
    invoke-static {v2, p1, v3, v0}, Landroidx/datastore/preferences/protobuf/b2;->l(Landroidx/datastore/preferences/protobuf/CodedOutputStream;Landroidx/datastore/preferences/protobuf/b2$b;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 84
    invoke-virtual {v1}, Landroidx/datastore/preferences/protobuf/w$h;->a()Landroidx/datastore/preferences/protobuf/w;

    .line 87
    move-result-object v0

    .line 88
    invoke-virtual {p6, p5, p2, v0}, Landroidx/datastore/preferences/protobuf/m4;->d(Ljava/lang/Object;ILandroidx/datastore/preferences/protobuf/w;)V

    .line 91
    invoke-interface {p3}, Ljava/util/Iterator;->remove()V

    .line 94
    goto :goto_0

    .line 95
    :catch_0
    move-exception p1

    .line 96
    new-instance p2, Ljava/lang/RuntimeException;

    .line 98
    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 101
    throw p2

    .line 102
    :cond_2
    return-object p5
.end method

.method private p0(II)I
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 3
    array-length v0, v0

    .line 4
    div-int/lit8 v0, v0, 0x3

    .line 6
    add-int/lit8 v0, v0, -0x1

    .line 8
    :goto_0
    if-gt p2, v0, :cond_2

    .line 10
    add-int v1, v0, p2

    .line 12
    ushr-int/lit8 v1, v1, 0x1

    .line 14
    mul-int/lit8 v2, v1, 0x3

    .line 16
    iget-object v3, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 18
    aget v3, v3, v2

    .line 20
    if-ne p1, v3, :cond_0

    .line 22
    return v2

    .line 23
    :cond_0
    if-ge p1, v3, :cond_1

    .line 25
    add-int/lit8 v1, v1, -0x1

    .line 27
    move v0, v1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 31
    move p2, v1

    .line 32
    goto :goto_0

    .line 33
    :cond_2
    const/4 p1, -0x1

    .line 34
    return p1
.end method

.method private static q(Ljava/lang/Object;J)F
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;J)F"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/datastore/preferences/protobuf/q4;->F(Ljava/lang/Object;J)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static q0(Landroidx/datastore/preferences/protobuf/x0;[IIZ[Ljava/lang/Object;)V
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/datastore/preferences/protobuf/x0;->s()Landroidx/datastore/preferences/protobuf/a3;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {p0}, Landroidx/datastore/preferences/protobuf/x0;->w()Landroidx/datastore/preferences/protobuf/d1;

    .line 11
    move-result-object p3

    .line 12
    invoke-virtual {p3}, Landroidx/datastore/preferences/protobuf/d1;->id()I

    .line 15
    move-result p3

    .line 16
    add-int/lit8 p3, p3, 0x33

    .line 18
    invoke-virtual {v0}, Landroidx/datastore/preferences/protobuf/a3;->c()Ljava/lang/reflect/Field;

    .line 21
    move-result-object v2

    .line 22
    invoke-static {v2}, Landroidx/datastore/preferences/protobuf/q4;->W(Ljava/lang/reflect/Field;)J

    .line 25
    move-result-wide v2

    .line 26
    long-to-int v2, v2

    .line 27
    invoke-virtual {v0}, Landroidx/datastore/preferences/protobuf/a3;->a()Ljava/lang/reflect/Field;

    .line 30
    move-result-object v0

    .line 31
    invoke-static {v0}, Landroidx/datastore/preferences/protobuf/q4;->W(Ljava/lang/reflect/Field;)J

    .line 34
    move-result-wide v3

    .line 35
    long-to-int v0, v3

    .line 36
    :goto_0
    move v3, v2

    .line 37
    move v2, v0

    .line 38
    move v0, v1

    .line 39
    goto :goto_1

    .line 40
    :cond_0
    invoke-virtual {p0}, Landroidx/datastore/preferences/protobuf/x0;->w()Landroidx/datastore/preferences/protobuf/d1;

    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {p0}, Landroidx/datastore/preferences/protobuf/x0;->n()Ljava/lang/reflect/Field;

    .line 47
    move-result-object v2

    .line 48
    invoke-static {v2}, Landroidx/datastore/preferences/protobuf/q4;->W(Ljava/lang/reflect/Field;)J

    .line 51
    move-result-wide v2

    .line 52
    long-to-int v2, v2

    .line 53
    invoke-virtual {v0}, Landroidx/datastore/preferences/protobuf/d1;->id()I

    .line 56
    move-result v3

    .line 57
    if-nez p3, :cond_1

    .line 59
    invoke-virtual {v0}, Landroidx/datastore/preferences/protobuf/d1;->e()Z

    .line 62
    move-result p3

    .line 63
    if-nez p3, :cond_1

    .line 65
    invoke-virtual {v0}, Landroidx/datastore/preferences/protobuf/d1;->f()Z

    .line 68
    move-result p3

    .line 69
    if-nez p3, :cond_1

    .line 71
    invoke-virtual {p0}, Landroidx/datastore/preferences/protobuf/x0;->u()Ljava/lang/reflect/Field;

    .line 74
    move-result-object p3

    .line 75
    invoke-static {p3}, Landroidx/datastore/preferences/protobuf/q4;->W(Ljava/lang/reflect/Field;)J

    .line 78
    move-result-wide v4

    .line 79
    long-to-int v0, v4

    .line 80
    invoke-virtual {p0}, Landroidx/datastore/preferences/protobuf/x0;->v()I

    .line 83
    move-result p3

    .line 84
    invoke-static {p3}, Ljava/lang/Integer;->numberOfTrailingZeros(I)I

    .line 87
    move-result p3

    .line 88
    move v7, v0

    .line 89
    move v0, p3

    .line 90
    move p3, v3

    .line 91
    move v3, v2

    .line 92
    move v2, v7

    .line 93
    goto :goto_1

    .line 94
    :cond_1
    invoke-virtual {p0}, Landroidx/datastore/preferences/protobuf/x0;->l()Ljava/lang/reflect/Field;

    .line 97
    move-result-object p3

    .line 98
    if-nez p3, :cond_2

    .line 100
    move v0, v1

    .line 101
    move p3, v3

    .line 102
    move v3, v2

    .line 103
    move v2, v0

    .line 104
    goto :goto_1

    .line 105
    :cond_2
    invoke-virtual {p0}, Landroidx/datastore/preferences/protobuf/x0;->l()Ljava/lang/reflect/Field;

    .line 108
    move-result-object p3

    .line 109
    invoke-static {p3}, Landroidx/datastore/preferences/protobuf/q4;->W(Ljava/lang/reflect/Field;)J

    .line 112
    move-result-wide v4

    .line 113
    long-to-int v0, v4

    .line 114
    move p3, v3

    .line 115
    goto :goto_0

    .line 116
    :goto_1
    invoke-virtual {p0}, Landroidx/datastore/preferences/protobuf/x0;->o()I

    .line 119
    move-result v4

    .line 120
    aput v4, p1, p2

    .line 122
    add-int/lit8 v4, p2, 0x1

    .line 124
    invoke-virtual {p0}, Landroidx/datastore/preferences/protobuf/x0;->x()Z

    .line 127
    move-result v5

    .line 128
    if-eqz v5, :cond_3

    .line 130
    const/high16 v5, 0x20000000

    .line 132
    goto :goto_2

    .line 133
    :cond_3
    move v5, v1

    .line 134
    :goto_2
    invoke-virtual {p0}, Landroidx/datastore/preferences/protobuf/x0;->z()Z

    .line 137
    move-result v6

    .line 138
    if-eqz v6, :cond_4

    .line 140
    const/high16 v1, 0x10000000

    .line 142
    :cond_4
    or-int/2addr v1, v5

    .line 143
    shl-int/lit8 p3, p3, 0x14

    .line 145
    or-int/2addr p3, v1

    .line 146
    or-int/2addr p3, v3

    .line 147
    aput p3, p1, v4

    .line 149
    add-int/lit8 p3, p2, 0x2

    .line 151
    shl-int/lit8 v0, v0, 0x14

    .line 153
    or-int/2addr v0, v2

    .line 154
    aput v0, p1, p3

    .line 156
    invoke-virtual {p0}, Landroidx/datastore/preferences/protobuf/x0;->r()Ljava/lang/Class;

    .line 159
    move-result-object p1

    .line 160
    invoke-virtual {p0}, Landroidx/datastore/preferences/protobuf/x0;->q()Ljava/lang/Object;

    .line 163
    move-result-object p3

    .line 164
    const/4 v0, 0x3

    .line 165
    const/4 v1, 0x2

    .line 166
    const/4 v2, 0x1

    .line 167
    if-eqz p3, :cond_6

    .line 169
    div-int/2addr p2, v0

    .line 170
    mul-int/2addr p2, v1

    .line 171
    invoke-virtual {p0}, Landroidx/datastore/preferences/protobuf/x0;->q()Ljava/lang/Object;

    .line 174
    move-result-object p3

    .line 175
    aput-object p3, p4, p2

    .line 177
    if-eqz p1, :cond_5

    .line 179
    add-int/2addr p2, v2

    .line 180
    aput-object p1, p4, p2

    .line 182
    return-void

    .line 183
    :cond_5
    invoke-virtual {p0}, Landroidx/datastore/preferences/protobuf/x0;->m()Landroidx/datastore/preferences/protobuf/p1$e;

    .line 186
    move-result-object p1

    .line 187
    if-eqz p1, :cond_8

    .line 189
    add-int/2addr p2, v2

    .line 190
    invoke-virtual {p0}, Landroidx/datastore/preferences/protobuf/x0;->m()Landroidx/datastore/preferences/protobuf/p1$e;

    .line 193
    move-result-object p0

    .line 194
    aput-object p0, p4, p2

    .line 196
    return-void

    .line 197
    :cond_6
    if-eqz p1, :cond_7

    .line 199
    invoke-static {p2, v0, v1, v2}, Landroidx/datastore/preferences/protobuf/n2;->a(IIII)I

    .line 202
    move-result p0

    .line 203
    aput-object p1, p4, p0

    .line 205
    return-void

    .line 206
    :cond_7
    invoke-virtual {p0}, Landroidx/datastore/preferences/protobuf/x0;->m()Landroidx/datastore/preferences/protobuf/p1$e;

    .line 209
    move-result-object p1

    .line 210
    if-eqz p1, :cond_8

    .line 212
    invoke-static {p2, v0, v1, v2}, Landroidx/datastore/preferences/protobuf/n2;->a(IIII)I

    .line 215
    move-result p1

    .line 216
    invoke-virtual {p0}, Landroidx/datastore/preferences/protobuf/x0;->m()Landroidx/datastore/preferences/protobuf/p1$e;

    .line 219
    move-result-object p0

    .line 220
    aput-object p0, p4, p1

    .line 222
    :cond_8
    return-void
.end method

.method private r(I)Landroidx/datastore/preferences/protobuf/p1$e;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/o2;->b:[Ljava/lang/Object;

    .line 3
    const/4 v1, 0x3

    .line 4
    const/4 v2, 0x2

    .line 5
    const/4 v3, 0x1

    .line 6
    invoke-static {p1, v1, v2, v3}, Landroidx/datastore/preferences/protobuf/n2;->a(IIII)I

    .line 9
    move-result p1

    .line 10
    aget-object p1, v0, p1

    .line 12
    check-cast p1, Landroidx/datastore/preferences/protobuf/p1$e;

    .line 14
    return-object p1
.end method

.method private static r0(I)I
    .locals 1

    .prologue
    .line 1
    const/high16 v0, 0xff00000

    .line 3
    and-int/2addr p0, v0

    .line 4
    ushr-int/lit8 p0, p0, 0x14

    .line 6
    return p0
.end method

.method private s(I)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/o2;->b:[Ljava/lang/Object;

    .line 3
    div-int/lit8 p1, p1, 0x3

    .line 5
    mul-int/lit8 p1, p1, 0x2

    .line 7
    aget-object p1, v0, p1

    .line 9
    return-object p1
.end method

.method private s0(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 3
    add-int/lit8 p1, p1, 0x1

    .line 5
    aget p1, v0, p1

    .line 7
    return p1
.end method

.method private t(I)Landroidx/datastore/preferences/protobuf/n3;
    .locals 3

    .prologue
    .line 1
    div-int/lit8 p1, p1, 0x3

    .line 3
    mul-int/lit8 p1, p1, 0x2

    .line 5
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/o2;->b:[Ljava/lang/Object;

    .line 7
    aget-object v0, v0, p1

    .line 9
    check-cast v0, Landroidx/datastore/preferences/protobuf/n3;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    return-object v0

    .line 14
    :cond_0
    invoke-static {}, Landroidx/datastore/preferences/protobuf/g3;->a()Landroidx/datastore/preferences/protobuf/g3;

    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Landroidx/datastore/preferences/protobuf/o2;->b:[Ljava/lang/Object;

    .line 20
    add-int/lit8 v2, p1, 0x1

    .line 22
    aget-object v1, v1, v2

    .line 24
    check-cast v1, Ljava/lang/Class;

    .line 26
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/g3;->i(Ljava/lang/Class;)Landroidx/datastore/preferences/protobuf/n3;

    .line 29
    move-result-object v0

    .line 30
    iget-object v1, p0, Landroidx/datastore/preferences/protobuf/o2;->b:[Ljava/lang/Object;

    .line 32
    aput-object v0, v1, p1

    .line 34
    return-object v0
.end method

.method private t0(Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/w4;)V
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Landroidx/datastore/preferences/protobuf/w4;",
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
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move-object/from16 v2, p2

    .line 7
    iget-boolean v3, v0, Landroidx/datastore/preferences/protobuf/o2;->f:Z

    .line 9
    if-eqz v3, :cond_0

    .line 11
    iget-object v3, v0, Landroidx/datastore/preferences/protobuf/o2;->p:Landroidx/datastore/preferences/protobuf/t0;

    .line 13
    invoke-virtual {v3, v1}, Landroidx/datastore/preferences/protobuf/t0;->c(Ljava/lang/Object;)Landroidx/datastore/preferences/protobuf/c1;

    .line 16
    move-result-object v3

    .line 17
    invoke-virtual {v3}, Landroidx/datastore/preferences/protobuf/c1;->C()Z

    .line 20
    move-result v5

    .line 21
    if-nez v5, :cond_0

    .line 23
    invoke-virtual {v3}, Landroidx/datastore/preferences/protobuf/c1;->H()Ljava/util/Iterator;

    .line 26
    move-result-object v3

    .line 27
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    move-result-object v5

    .line 31
    check-cast v5, Ljava/util/Map$Entry;

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v3, 0x0

    .line 35
    const/4 v5, 0x0

    .line 36
    :goto_0
    iget-object v6, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 38
    array-length v6, v6

    .line 39
    sget-object v7, Landroidx/datastore/preferences/protobuf/o2;->z:Lsun/misc/Unsafe;

    .line 41
    const/4 v9, -0x1

    .line 42
    const/4 v10, 0x0

    .line 43
    const/4 v11, 0x0

    .line 44
    :goto_1
    if-ge v10, v6, :cond_7

    .line 46
    invoke-direct {v0, v10}, Landroidx/datastore/preferences/protobuf/o2;->s0(I)I

    .line 49
    move-result v12

    .line 50
    iget-object v13, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 52
    aget v13, v13, v10

    .line 54
    invoke-static {v12}, Landroidx/datastore/preferences/protobuf/o2;->r0(I)I

    .line 57
    move-result v14

    .line 58
    iget-boolean v15, v0, Landroidx/datastore/preferences/protobuf/o2;->h:Z

    .line 60
    const v16, 0xfffff

    .line 63
    if-nez v15, :cond_2

    .line 65
    const/16 v15, 0x11

    .line 67
    if-gt v14, v15, :cond_2

    .line 69
    iget-object v15, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 71
    add-int/lit8 v17, v10, 0x2

    .line 73
    aget v15, v15, v17

    .line 75
    and-int v8, v15, v16

    .line 77
    move-object/from16 v18, v5

    .line 79
    const/16 v19, 0x1

    .line 81
    if-eq v8, v9, :cond_1

    .line 83
    int-to-long v4, v8

    .line 84
    invoke-virtual {v7, v1, v4, v5}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 87
    move-result v11

    .line 88
    move v9, v8

    .line 89
    :cond_1
    ushr-int/lit8 v4, v15, 0x14

    .line 91
    shl-int v4, v19, v4

    .line 93
    move-object/from16 v5, v18

    .line 95
    goto :goto_2

    .line 96
    :cond_2
    move-object/from16 v18, v5

    .line 98
    const/16 v19, 0x1

    .line 100
    move-object/from16 v5, v18

    .line 102
    const/4 v4, 0x0

    .line 103
    :goto_2
    if-eqz v5, :cond_4

    .line 105
    iget-object v8, v0, Landroidx/datastore/preferences/protobuf/o2;->p:Landroidx/datastore/preferences/protobuf/t0;

    .line 107
    invoke-virtual {v8, v5}, Landroidx/datastore/preferences/protobuf/t0;->a(Ljava/util/Map$Entry;)I

    .line 110
    move-result v8

    .line 111
    if-gt v8, v13, :cond_4

    .line 113
    iget-object v8, v0, Landroidx/datastore/preferences/protobuf/o2;->p:Landroidx/datastore/preferences/protobuf/t0;

    .line 115
    invoke-virtual {v8, v2, v5}, Landroidx/datastore/preferences/protobuf/t0;->j(Landroidx/datastore/preferences/protobuf/w4;Ljava/util/Map$Entry;)V

    .line 118
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 121
    move-result v5

    .line 122
    if-eqz v5, :cond_3

    .line 124
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 127
    move-result-object v5

    .line 128
    check-cast v5, Ljava/util/Map$Entry;

    .line 130
    goto :goto_2

    .line 131
    :cond_3
    const/4 v5, 0x0

    .line 132
    goto :goto_2

    .line 133
    :cond_4
    and-int v8, v12, v16

    .line 135
    move-object v12, v3

    .line 136
    move v15, v4

    .line 137
    int-to-long v3, v8

    .line 138
    packed-switch v14, :pswitch_data_0

    .line 141
    :cond_5
    :goto_3
    const/4 v14, 0x0

    .line 142
    goto/16 :goto_5

    .line 144
    :pswitch_0
    invoke-direct {v0, v1, v13, v10}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 147
    move-result v8

    .line 148
    if-eqz v8, :cond_5

    .line 150
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 153
    move-result-object v3

    .line 154
    invoke-direct {v0, v10}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 157
    move-result-object v4

    .line 158
    invoke-interface {v2, v13, v3, v4}, Landroidx/datastore/preferences/protobuf/w4;->R(ILjava/lang/Object;Landroidx/datastore/preferences/protobuf/n3;)V

    .line 161
    goto :goto_3

    .line 162
    :pswitch_1
    invoke-direct {v0, v1, v13, v10}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 165
    move-result v8

    .line 166
    if-eqz v8, :cond_5

    .line 168
    invoke-static {v1, v3, v4}, Landroidx/datastore/preferences/protobuf/o2;->Z(Ljava/lang/Object;J)J

    .line 171
    move-result-wide v3

    .line 172
    invoke-interface {v2, v13, v3, v4}, Landroidx/datastore/preferences/protobuf/w4;->k(IJ)V

    .line 175
    goto :goto_3

    .line 176
    :pswitch_2
    invoke-direct {v0, v1, v13, v10}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 179
    move-result v8

    .line 180
    if-eqz v8, :cond_5

    .line 182
    invoke-static {v1, v3, v4}, Landroidx/datastore/preferences/protobuf/o2;->Y(Ljava/lang/Object;J)I

    .line 185
    move-result v3

    .line 186
    invoke-interface {v2, v13, v3}, Landroidx/datastore/preferences/protobuf/w4;->M(II)V

    .line 189
    goto :goto_3

    .line 190
    :pswitch_3
    invoke-direct {v0, v1, v13, v10}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 193
    move-result v8

    .line 194
    if-eqz v8, :cond_5

    .line 196
    invoke-static {v1, v3, v4}, Landroidx/datastore/preferences/protobuf/o2;->Z(Ljava/lang/Object;J)J

    .line 199
    move-result-wide v3

    .line 200
    invoke-interface {v2, v13, v3, v4}, Landroidx/datastore/preferences/protobuf/w4;->y(IJ)V

    .line 203
    goto :goto_3

    .line 204
    :pswitch_4
    invoke-direct {v0, v1, v13, v10}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 207
    move-result v8

    .line 208
    if-eqz v8, :cond_5

    .line 210
    invoke-static {v1, v3, v4}, Landroidx/datastore/preferences/protobuf/o2;->Y(Ljava/lang/Object;J)I

    .line 213
    move-result v3

    .line 214
    invoke-interface {v2, v13, v3}, Landroidx/datastore/preferences/protobuf/w4;->q(II)V

    .line 217
    goto :goto_3

    .line 218
    :pswitch_5
    invoke-direct {v0, v1, v13, v10}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 221
    move-result v8

    .line 222
    if-eqz v8, :cond_5

    .line 224
    invoke-static {v1, v3, v4}, Landroidx/datastore/preferences/protobuf/o2;->Y(Ljava/lang/Object;J)I

    .line 227
    move-result v3

    .line 228
    invoke-interface {v2, v13, v3}, Landroidx/datastore/preferences/protobuf/w4;->K(II)V

    .line 231
    goto :goto_3

    .line 232
    :pswitch_6
    invoke-direct {v0, v1, v13, v10}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 235
    move-result v8

    .line 236
    if-eqz v8, :cond_5

    .line 238
    invoke-static {v1, v3, v4}, Landroidx/datastore/preferences/protobuf/o2;->Y(Ljava/lang/Object;J)I

    .line 241
    move-result v3

    .line 242
    invoke-interface {v2, v13, v3}, Landroidx/datastore/preferences/protobuf/w4;->l(II)V

    .line 245
    goto :goto_3

    .line 246
    :pswitch_7
    invoke-direct {v0, v1, v13, v10}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 249
    move-result v8

    .line 250
    if-eqz v8, :cond_5

    .line 252
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 255
    move-result-object v3

    .line 256
    check-cast v3, Landroidx/datastore/preferences/protobuf/w;

    .line 258
    invoke-interface {v2, v13, v3}, Landroidx/datastore/preferences/protobuf/w4;->N(ILandroidx/datastore/preferences/protobuf/w;)V

    .line 261
    goto :goto_3

    .line 262
    :pswitch_8
    invoke-direct {v0, v1, v13, v10}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 265
    move-result v8

    .line 266
    if-eqz v8, :cond_5

    .line 268
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 271
    move-result-object v3

    .line 272
    invoke-direct {v0, v10}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 275
    move-result-object v4

    .line 276
    invoke-interface {v2, v13, v3, v4}, Landroidx/datastore/preferences/protobuf/w4;->O(ILjava/lang/Object;Landroidx/datastore/preferences/protobuf/n3;)V

    .line 279
    goto/16 :goto_3

    .line 281
    :pswitch_9
    invoke-direct {v0, v1, v13, v10}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 284
    move-result v8

    .line 285
    if-eqz v8, :cond_5

    .line 287
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 290
    move-result-object v3

    .line 291
    invoke-direct {v0, v13, v3, v2}, Landroidx/datastore/preferences/protobuf/o2;->x0(ILjava/lang/Object;Landroidx/datastore/preferences/protobuf/w4;)V

    .line 294
    goto/16 :goto_3

    .line 296
    :pswitch_a
    invoke-direct {v0, v1, v13, v10}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 299
    move-result v8

    .line 300
    if-eqz v8, :cond_5

    .line 302
    invoke-static {v1, v3, v4}, Landroidx/datastore/preferences/protobuf/o2;->V(Ljava/lang/Object;J)Z

    .line 305
    move-result v3

    .line 306
    invoke-interface {v2, v13, v3}, Landroidx/datastore/preferences/protobuf/w4;->p(IZ)V

    .line 309
    goto/16 :goto_3

    .line 311
    :pswitch_b
    invoke-direct {v0, v1, v13, v10}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 314
    move-result v8

    .line 315
    if-eqz v8, :cond_5

    .line 317
    invoke-static {v1, v3, v4}, Landroidx/datastore/preferences/protobuf/o2;->Y(Ljava/lang/Object;J)I

    .line 320
    move-result v3

    .line 321
    invoke-interface {v2, v13, v3}, Landroidx/datastore/preferences/protobuf/w4;->c(II)V

    .line 324
    goto/16 :goto_3

    .line 326
    :pswitch_c
    invoke-direct {v0, v1, v13, v10}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 329
    move-result v8

    .line 330
    if-eqz v8, :cond_5

    .line 332
    invoke-static {v1, v3, v4}, Landroidx/datastore/preferences/protobuf/o2;->Z(Ljava/lang/Object;J)J

    .line 335
    move-result-wide v3

    .line 336
    invoke-interface {v2, v13, v3, v4}, Landroidx/datastore/preferences/protobuf/w4;->n(IJ)V

    .line 339
    goto/16 :goto_3

    .line 341
    :pswitch_d
    invoke-direct {v0, v1, v13, v10}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 344
    move-result v8

    .line 345
    if-eqz v8, :cond_5

    .line 347
    invoke-static {v1, v3, v4}, Landroidx/datastore/preferences/protobuf/o2;->Y(Ljava/lang/Object;J)I

    .line 350
    move-result v3

    .line 351
    invoke-interface {v2, v13, v3}, Landroidx/datastore/preferences/protobuf/w4;->h(II)V

    .line 354
    goto/16 :goto_3

    .line 356
    :pswitch_e
    invoke-direct {v0, v1, v13, v10}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 359
    move-result v8

    .line 360
    if-eqz v8, :cond_5

    .line 362
    invoke-static {v1, v3, v4}, Landroidx/datastore/preferences/protobuf/o2;->Z(Ljava/lang/Object;J)J

    .line 365
    move-result-wide v3

    .line 366
    invoke-interface {v2, v13, v3, v4}, Landroidx/datastore/preferences/protobuf/w4;->f(IJ)V

    .line 369
    goto/16 :goto_3

    .line 371
    :pswitch_f
    invoke-direct {v0, v1, v13, v10}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 374
    move-result v8

    .line 375
    if-eqz v8, :cond_5

    .line 377
    invoke-static {v1, v3, v4}, Landroidx/datastore/preferences/protobuf/o2;->Z(Ljava/lang/Object;J)J

    .line 380
    move-result-wide v3

    .line 381
    invoke-interface {v2, v13, v3, v4}, Landroidx/datastore/preferences/protobuf/w4;->F(IJ)V

    .line 384
    goto/16 :goto_3

    .line 386
    :pswitch_10
    invoke-direct {v0, v1, v13, v10}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 389
    move-result v8

    .line 390
    if-eqz v8, :cond_5

    .line 392
    invoke-static {v1, v3, v4}, Landroidx/datastore/preferences/protobuf/o2;->X(Ljava/lang/Object;J)F

    .line 395
    move-result v3

    .line 396
    invoke-interface {v2, v13, v3}, Landroidx/datastore/preferences/protobuf/w4;->J(IF)V

    .line 399
    goto/16 :goto_3

    .line 401
    :pswitch_11
    invoke-direct {v0, v1, v13, v10}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 404
    move-result v8

    .line 405
    if-eqz v8, :cond_5

    .line 407
    invoke-static {v1, v3, v4}, Landroidx/datastore/preferences/protobuf/o2;->W(Ljava/lang/Object;J)D

    .line 410
    move-result-wide v3

    .line 411
    invoke-interface {v2, v13, v3, v4}, Landroidx/datastore/preferences/protobuf/w4;->B(ID)V

    .line 414
    goto/16 :goto_3

    .line 416
    :pswitch_12
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 419
    move-result-object v3

    .line 420
    invoke-direct {v0, v2, v13, v3, v10}, Landroidx/datastore/preferences/protobuf/o2;->w0(Landroidx/datastore/preferences/protobuf/w4;ILjava/lang/Object;I)V

    .line 423
    goto/16 :goto_3

    .line 425
    :pswitch_13
    iget-object v8, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 427
    aget v8, v8, v10

    .line 429
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 432
    move-result-object v3

    .line 433
    check-cast v3, Ljava/util/List;

    .line 435
    invoke-direct {v0, v10}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 438
    move-result-object v4

    .line 439
    invoke-static {v8, v3, v2, v4}, Landroidx/datastore/preferences/protobuf/p3;->i0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Landroidx/datastore/preferences/protobuf/n3;)V

    .line 442
    goto/16 :goto_3

    .line 444
    :pswitch_14
    iget-object v8, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 446
    aget v8, v8, v10

    .line 448
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 451
    move-result-object v3

    .line 452
    check-cast v3, Ljava/util/List;

    .line 454
    move/from16 v13, v19

    .line 456
    invoke-static {v8, v3, v2, v13}, Landroidx/datastore/preferences/protobuf/p3;->y0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 459
    goto/16 :goto_3

    .line 461
    :pswitch_15
    move/from16 v13, v19

    .line 463
    iget-object v8, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 465
    aget v8, v8, v10

    .line 467
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 470
    move-result-object v3

    .line 471
    check-cast v3, Ljava/util/List;

    .line 473
    invoke-static {v8, v3, v2, v13}, Landroidx/datastore/preferences/protobuf/p3;->w0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 476
    goto/16 :goto_3

    .line 478
    :pswitch_16
    move/from16 v13, v19

    .line 480
    iget-object v8, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 482
    aget v8, v8, v10

    .line 484
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 487
    move-result-object v3

    .line 488
    check-cast v3, Ljava/util/List;

    .line 490
    invoke-static {v8, v3, v2, v13}, Landroidx/datastore/preferences/protobuf/p3;->u0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 493
    goto/16 :goto_3

    .line 495
    :pswitch_17
    move/from16 v13, v19

    .line 497
    iget-object v8, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 499
    aget v8, v8, v10

    .line 501
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 504
    move-result-object v3

    .line 505
    check-cast v3, Ljava/util/List;

    .line 507
    invoke-static {v8, v3, v2, v13}, Landroidx/datastore/preferences/protobuf/p3;->s0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 510
    goto/16 :goto_3

    .line 512
    :pswitch_18
    move/from16 v13, v19

    .line 514
    iget-object v8, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 516
    aget v8, v8, v10

    .line 518
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 521
    move-result-object v3

    .line 522
    check-cast v3, Ljava/util/List;

    .line 524
    invoke-static {v8, v3, v2, v13}, Landroidx/datastore/preferences/protobuf/p3;->a0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 527
    goto/16 :goto_3

    .line 529
    :pswitch_19
    move/from16 v13, v19

    .line 531
    iget-object v8, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 533
    aget v8, v8, v10

    .line 535
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 538
    move-result-object v3

    .line 539
    check-cast v3, Ljava/util/List;

    .line 541
    invoke-static {v8, v3, v2, v13}, Landroidx/datastore/preferences/protobuf/p3;->D0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 544
    goto/16 :goto_3

    .line 546
    :pswitch_1a
    move/from16 v13, v19

    .line 548
    iget-object v8, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 550
    aget v8, v8, v10

    .line 552
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 555
    move-result-object v3

    .line 556
    check-cast v3, Ljava/util/List;

    .line 558
    invoke-static {v8, v3, v2, v13}, Landroidx/datastore/preferences/protobuf/p3;->U(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 561
    goto/16 :goto_3

    .line 563
    :pswitch_1b
    move/from16 v13, v19

    .line 565
    iget-object v8, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 567
    aget v8, v8, v10

    .line 569
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 572
    move-result-object v3

    .line 573
    check-cast v3, Ljava/util/List;

    .line 575
    invoke-static {v8, v3, v2, v13}, Landroidx/datastore/preferences/protobuf/p3;->c0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 578
    goto/16 :goto_3

    .line 580
    :pswitch_1c
    move/from16 v13, v19

    .line 582
    iget-object v8, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 584
    aget v8, v8, v10

    .line 586
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 589
    move-result-object v3

    .line 590
    check-cast v3, Ljava/util/List;

    .line 592
    invoke-static {v8, v3, v2, v13}, Landroidx/datastore/preferences/protobuf/p3;->e0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 595
    goto/16 :goto_3

    .line 597
    :pswitch_1d
    move/from16 v13, v19

    .line 599
    iget-object v8, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 601
    aget v8, v8, v10

    .line 603
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 606
    move-result-object v3

    .line 607
    check-cast v3, Ljava/util/List;

    .line 609
    invoke-static {v8, v3, v2, v13}, Landroidx/datastore/preferences/protobuf/p3;->k0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 612
    goto/16 :goto_3

    .line 614
    :pswitch_1e
    move/from16 v13, v19

    .line 616
    iget-object v8, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 618
    aget v8, v8, v10

    .line 620
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 623
    move-result-object v3

    .line 624
    check-cast v3, Ljava/util/List;

    .line 626
    invoke-static {v8, v3, v2, v13}, Landroidx/datastore/preferences/protobuf/p3;->F0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 629
    goto/16 :goto_3

    .line 631
    :pswitch_1f
    move/from16 v13, v19

    .line 633
    iget-object v8, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 635
    aget v8, v8, v10

    .line 637
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 640
    move-result-object v3

    .line 641
    check-cast v3, Ljava/util/List;

    .line 643
    invoke-static {v8, v3, v2, v13}, Landroidx/datastore/preferences/protobuf/p3;->m0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 646
    goto/16 :goto_3

    .line 648
    :pswitch_20
    move/from16 v13, v19

    .line 650
    iget-object v8, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 652
    aget v8, v8, v10

    .line 654
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 657
    move-result-object v3

    .line 658
    check-cast v3, Ljava/util/List;

    .line 660
    invoke-static {v8, v3, v2, v13}, Landroidx/datastore/preferences/protobuf/p3;->g0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 663
    goto/16 :goto_3

    .line 665
    :pswitch_21
    move/from16 v13, v19

    .line 667
    iget-object v8, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 669
    aget v8, v8, v10

    .line 671
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 674
    move-result-object v3

    .line 675
    check-cast v3, Ljava/util/List;

    .line 677
    invoke-static {v8, v3, v2, v13}, Landroidx/datastore/preferences/protobuf/p3;->Y(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 680
    goto/16 :goto_3

    .line 682
    :pswitch_22
    iget-object v8, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 684
    aget v8, v8, v10

    .line 686
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 689
    move-result-object v3

    .line 690
    check-cast v3, Ljava/util/List;

    .line 692
    const/4 v13, 0x0

    .line 693
    invoke-static {v8, v3, v2, v13}, Landroidx/datastore/preferences/protobuf/p3;->y0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 696
    :goto_4
    move v14, v13

    .line 697
    goto/16 :goto_5

    .line 699
    :pswitch_23
    const/4 v13, 0x0

    .line 700
    iget-object v8, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 702
    aget v8, v8, v10

    .line 704
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 707
    move-result-object v3

    .line 708
    check-cast v3, Ljava/util/List;

    .line 710
    invoke-static {v8, v3, v2, v13}, Landroidx/datastore/preferences/protobuf/p3;->w0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 713
    goto :goto_4

    .line 714
    :pswitch_24
    const/4 v13, 0x0

    .line 715
    iget-object v8, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 717
    aget v8, v8, v10

    .line 719
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 722
    move-result-object v3

    .line 723
    check-cast v3, Ljava/util/List;

    .line 725
    invoke-static {v8, v3, v2, v13}, Landroidx/datastore/preferences/protobuf/p3;->u0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 728
    goto :goto_4

    .line 729
    :pswitch_25
    const/4 v13, 0x0

    .line 730
    iget-object v8, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 732
    aget v8, v8, v10

    .line 734
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 737
    move-result-object v3

    .line 738
    check-cast v3, Ljava/util/List;

    .line 740
    invoke-static {v8, v3, v2, v13}, Landroidx/datastore/preferences/protobuf/p3;->s0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 743
    goto :goto_4

    .line 744
    :pswitch_26
    const/4 v13, 0x0

    .line 745
    iget-object v8, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 747
    aget v8, v8, v10

    .line 749
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 752
    move-result-object v3

    .line 753
    check-cast v3, Ljava/util/List;

    .line 755
    invoke-static {v8, v3, v2, v13}, Landroidx/datastore/preferences/protobuf/p3;->a0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 758
    goto :goto_4

    .line 759
    :pswitch_27
    const/4 v13, 0x0

    .line 760
    iget-object v8, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 762
    aget v8, v8, v10

    .line 764
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 767
    move-result-object v3

    .line 768
    check-cast v3, Ljava/util/List;

    .line 770
    invoke-static {v8, v3, v2, v13}, Landroidx/datastore/preferences/protobuf/p3;->D0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 773
    goto :goto_4

    .line 774
    :pswitch_28
    iget-object v8, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 776
    aget v8, v8, v10

    .line 778
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 781
    move-result-object v3

    .line 782
    check-cast v3, Ljava/util/List;

    .line 784
    invoke-static {v8, v3, v2}, Landroidx/datastore/preferences/protobuf/p3;->W(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;)V

    .line 787
    goto/16 :goto_3

    .line 789
    :pswitch_29
    iget-object v8, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 791
    aget v8, v8, v10

    .line 793
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 796
    move-result-object v3

    .line 797
    check-cast v3, Ljava/util/List;

    .line 799
    invoke-direct {v0, v10}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 802
    move-result-object v4

    .line 803
    invoke-static {v8, v3, v2, v4}, Landroidx/datastore/preferences/protobuf/p3;->q0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Landroidx/datastore/preferences/protobuf/n3;)V

    .line 806
    goto/16 :goto_3

    .line 808
    :pswitch_2a
    iget-object v8, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 810
    aget v8, v8, v10

    .line 812
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 815
    move-result-object v3

    .line 816
    check-cast v3, Ljava/util/List;

    .line 818
    invoke-static {v8, v3, v2}, Landroidx/datastore/preferences/protobuf/p3;->B0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;)V

    .line 821
    goto/16 :goto_3

    .line 823
    :pswitch_2b
    iget-object v8, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 825
    aget v8, v8, v10

    .line 827
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 830
    move-result-object v3

    .line 831
    check-cast v3, Ljava/util/List;

    .line 833
    const/4 v14, 0x0

    .line 834
    invoke-static {v8, v3, v2, v14}, Landroidx/datastore/preferences/protobuf/p3;->U(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 837
    goto/16 :goto_5

    .line 839
    :pswitch_2c
    const/4 v14, 0x0

    .line 840
    iget-object v8, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 842
    aget v8, v8, v10

    .line 844
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 847
    move-result-object v3

    .line 848
    check-cast v3, Ljava/util/List;

    .line 850
    invoke-static {v8, v3, v2, v14}, Landroidx/datastore/preferences/protobuf/p3;->c0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 853
    goto/16 :goto_5

    .line 855
    :pswitch_2d
    const/4 v14, 0x0

    .line 856
    iget-object v8, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 858
    aget v8, v8, v10

    .line 860
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 863
    move-result-object v3

    .line 864
    check-cast v3, Ljava/util/List;

    .line 866
    invoke-static {v8, v3, v2, v14}, Landroidx/datastore/preferences/protobuf/p3;->e0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 869
    goto/16 :goto_5

    .line 871
    :pswitch_2e
    const/4 v14, 0x0

    .line 872
    iget-object v8, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 874
    aget v8, v8, v10

    .line 876
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 879
    move-result-object v3

    .line 880
    check-cast v3, Ljava/util/List;

    .line 882
    invoke-static {v8, v3, v2, v14}, Landroidx/datastore/preferences/protobuf/p3;->k0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 885
    goto/16 :goto_5

    .line 887
    :pswitch_2f
    const/4 v14, 0x0

    .line 888
    iget-object v8, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 890
    aget v8, v8, v10

    .line 892
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 895
    move-result-object v3

    .line 896
    check-cast v3, Ljava/util/List;

    .line 898
    invoke-static {v8, v3, v2, v14}, Landroidx/datastore/preferences/protobuf/p3;->F0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 901
    goto/16 :goto_5

    .line 903
    :pswitch_30
    const/4 v14, 0x0

    .line 904
    iget-object v8, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 906
    aget v8, v8, v10

    .line 908
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 911
    move-result-object v3

    .line 912
    check-cast v3, Ljava/util/List;

    .line 914
    invoke-static {v8, v3, v2, v14}, Landroidx/datastore/preferences/protobuf/p3;->m0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 917
    goto/16 :goto_5

    .line 919
    :pswitch_31
    const/4 v14, 0x0

    .line 920
    iget-object v8, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 922
    aget v8, v8, v10

    .line 924
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 927
    move-result-object v3

    .line 928
    check-cast v3, Ljava/util/List;

    .line 930
    invoke-static {v8, v3, v2, v14}, Landroidx/datastore/preferences/protobuf/p3;->g0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 933
    goto/16 :goto_5

    .line 935
    :pswitch_32
    const/4 v14, 0x0

    .line 936
    iget-object v8, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 938
    aget v8, v8, v10

    .line 940
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 943
    move-result-object v3

    .line 944
    check-cast v3, Ljava/util/List;

    .line 946
    invoke-static {v8, v3, v2, v14}, Landroidx/datastore/preferences/protobuf/p3;->Y(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 949
    goto/16 :goto_5

    .line 951
    :pswitch_33
    const/4 v14, 0x0

    .line 952
    and-int v8, v11, v15

    .line 954
    if-eqz v8, :cond_6

    .line 956
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 959
    move-result-object v3

    .line 960
    invoke-direct {v0, v10}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 963
    move-result-object v4

    .line 964
    invoke-interface {v2, v13, v3, v4}, Landroidx/datastore/preferences/protobuf/w4;->R(ILjava/lang/Object;Landroidx/datastore/preferences/protobuf/n3;)V

    .line 967
    goto/16 :goto_5

    .line 969
    :pswitch_34
    const/4 v14, 0x0

    .line 970
    and-int v8, v11, v15

    .line 972
    if-eqz v8, :cond_6

    .line 974
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 977
    move-result-wide v3

    .line 978
    invoke-interface {v2, v13, v3, v4}, Landroidx/datastore/preferences/protobuf/w4;->k(IJ)V

    .line 981
    goto/16 :goto_5

    .line 983
    :pswitch_35
    const/4 v14, 0x0

    .line 984
    and-int v8, v11, v15

    .line 986
    if-eqz v8, :cond_6

    .line 988
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 991
    move-result v3

    .line 992
    invoke-interface {v2, v13, v3}, Landroidx/datastore/preferences/protobuf/w4;->M(II)V

    .line 995
    goto/16 :goto_5

    .line 997
    :pswitch_36
    const/4 v14, 0x0

    .line 998
    and-int v8, v11, v15

    .line 1000
    if-eqz v8, :cond_6

    .line 1002
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1005
    move-result-wide v3

    .line 1006
    invoke-interface {v2, v13, v3, v4}, Landroidx/datastore/preferences/protobuf/w4;->y(IJ)V

    .line 1009
    goto/16 :goto_5

    .line 1011
    :pswitch_37
    const/4 v14, 0x0

    .line 1012
    and-int v8, v11, v15

    .line 1014
    if-eqz v8, :cond_6

    .line 1016
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1019
    move-result v3

    .line 1020
    invoke-interface {v2, v13, v3}, Landroidx/datastore/preferences/protobuf/w4;->q(II)V

    .line 1023
    goto/16 :goto_5

    .line 1025
    :pswitch_38
    const/4 v14, 0x0

    .line 1026
    and-int v8, v11, v15

    .line 1028
    if-eqz v8, :cond_6

    .line 1030
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1033
    move-result v3

    .line 1034
    invoke-interface {v2, v13, v3}, Landroidx/datastore/preferences/protobuf/w4;->K(II)V

    .line 1037
    goto/16 :goto_5

    .line 1039
    :pswitch_39
    const/4 v14, 0x0

    .line 1040
    and-int v8, v11, v15

    .line 1042
    if-eqz v8, :cond_6

    .line 1044
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1047
    move-result v3

    .line 1048
    invoke-interface {v2, v13, v3}, Landroidx/datastore/preferences/protobuf/w4;->l(II)V

    .line 1051
    goto/16 :goto_5

    .line 1053
    :pswitch_3a
    const/4 v14, 0x0

    .line 1054
    and-int v8, v11, v15

    .line 1056
    if-eqz v8, :cond_6

    .line 1058
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1061
    move-result-object v3

    .line 1062
    check-cast v3, Landroidx/datastore/preferences/protobuf/w;

    .line 1064
    invoke-interface {v2, v13, v3}, Landroidx/datastore/preferences/protobuf/w4;->N(ILandroidx/datastore/preferences/protobuf/w;)V

    .line 1067
    goto/16 :goto_5

    .line 1069
    :pswitch_3b
    const/4 v14, 0x0

    .line 1070
    and-int v8, v11, v15

    .line 1072
    if-eqz v8, :cond_6

    .line 1074
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1077
    move-result-object v3

    .line 1078
    invoke-direct {v0, v10}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 1081
    move-result-object v4

    .line 1082
    invoke-interface {v2, v13, v3, v4}, Landroidx/datastore/preferences/protobuf/w4;->O(ILjava/lang/Object;Landroidx/datastore/preferences/protobuf/n3;)V

    .line 1085
    goto/16 :goto_5

    .line 1087
    :pswitch_3c
    const/4 v14, 0x0

    .line 1088
    and-int v8, v11, v15

    .line 1090
    if-eqz v8, :cond_6

    .line 1092
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1095
    move-result-object v3

    .line 1096
    invoke-direct {v0, v13, v3, v2}, Landroidx/datastore/preferences/protobuf/o2;->x0(ILjava/lang/Object;Landroidx/datastore/preferences/protobuf/w4;)V

    .line 1099
    goto/16 :goto_5

    .line 1101
    :pswitch_3d
    const/4 v14, 0x0

    .line 1102
    and-int v8, v11, v15

    .line 1104
    if-eqz v8, :cond_6

    .line 1106
    invoke-static {v1, v3, v4}, Landroidx/datastore/preferences/protobuf/q4;->u(Ljava/lang/Object;J)Z

    .line 1109
    move-result v3

    .line 1110
    invoke-interface {v2, v13, v3}, Landroidx/datastore/preferences/protobuf/w4;->p(IZ)V

    .line 1113
    goto :goto_5

    .line 1114
    :pswitch_3e
    const/4 v14, 0x0

    .line 1115
    and-int v8, v11, v15

    .line 1117
    if-eqz v8, :cond_6

    .line 1119
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1122
    move-result v3

    .line 1123
    invoke-interface {v2, v13, v3}, Landroidx/datastore/preferences/protobuf/w4;->c(II)V

    .line 1126
    goto :goto_5

    .line 1127
    :pswitch_3f
    const/4 v14, 0x0

    .line 1128
    and-int v8, v11, v15

    .line 1130
    if-eqz v8, :cond_6

    .line 1132
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1135
    move-result-wide v3

    .line 1136
    invoke-interface {v2, v13, v3, v4}, Landroidx/datastore/preferences/protobuf/w4;->n(IJ)V

    .line 1139
    goto :goto_5

    .line 1140
    :pswitch_40
    const/4 v14, 0x0

    .line 1141
    and-int v8, v11, v15

    .line 1143
    if-eqz v8, :cond_6

    .line 1145
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1148
    move-result v3

    .line 1149
    invoke-interface {v2, v13, v3}, Landroidx/datastore/preferences/protobuf/w4;->h(II)V

    .line 1152
    goto :goto_5

    .line 1153
    :pswitch_41
    const/4 v14, 0x0

    .line 1154
    and-int v8, v11, v15

    .line 1156
    if-eqz v8, :cond_6

    .line 1158
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1161
    move-result-wide v3

    .line 1162
    invoke-interface {v2, v13, v3, v4}, Landroidx/datastore/preferences/protobuf/w4;->f(IJ)V

    .line 1165
    goto :goto_5

    .line 1166
    :pswitch_42
    const/4 v14, 0x0

    .line 1167
    and-int v8, v11, v15

    .line 1169
    if-eqz v8, :cond_6

    .line 1171
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1174
    move-result-wide v3

    .line 1175
    invoke-interface {v2, v13, v3, v4}, Landroidx/datastore/preferences/protobuf/w4;->F(IJ)V

    .line 1178
    goto :goto_5

    .line 1179
    :pswitch_43
    const/4 v14, 0x0

    .line 1180
    and-int v8, v11, v15

    .line 1182
    if-eqz v8, :cond_6

    .line 1184
    invoke-static {v1, v3, v4}, Landroidx/datastore/preferences/protobuf/q4;->F(Ljava/lang/Object;J)F

    .line 1187
    move-result v3

    .line 1188
    invoke-interface {v2, v13, v3}, Landroidx/datastore/preferences/protobuf/w4;->J(IF)V

    .line 1191
    goto :goto_5

    .line 1192
    :pswitch_44
    const/4 v14, 0x0

    .line 1193
    and-int v8, v11, v15

    .line 1195
    if-eqz v8, :cond_6

    .line 1197
    invoke-static {v1, v3, v4}, Landroidx/datastore/preferences/protobuf/q4;->D(Ljava/lang/Object;J)D

    .line 1200
    move-result-wide v3

    .line 1201
    invoke-interface {v2, v13, v3, v4}, Landroidx/datastore/preferences/protobuf/w4;->B(ID)V

    .line 1204
    :cond_6
    :goto_5
    add-int/lit8 v10, v10, 0x3

    .line 1206
    move-object v3, v12

    .line 1207
    goto/16 :goto_1

    .line 1209
    :cond_7
    move-object v12, v3

    .line 1210
    move-object/from16 v18, v5

    .line 1212
    :goto_6
    if-eqz v5, :cond_9

    .line 1214
    iget-object v3, v0, Landroidx/datastore/preferences/protobuf/o2;->p:Landroidx/datastore/preferences/protobuf/t0;

    .line 1216
    invoke-virtual {v3, v2, v5}, Landroidx/datastore/preferences/protobuf/t0;->j(Landroidx/datastore/preferences/protobuf/w4;Ljava/util/Map$Entry;)V

    .line 1219
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 1222
    move-result v3

    .line 1223
    if-eqz v3, :cond_8

    .line 1225
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1228
    move-result-object v3

    .line 1229
    check-cast v3, Ljava/util/Map$Entry;

    .line 1231
    move-object v5, v3

    .line 1232
    goto :goto_6

    .line 1233
    :cond_8
    const/4 v5, 0x0

    .line 1234
    goto :goto_6

    .line 1235
    :cond_9
    iget-object v3, v0, Landroidx/datastore/preferences/protobuf/o2;->o:Landroidx/datastore/preferences/protobuf/m4;

    .line 1237
    invoke-direct {v0, v3, v1, v2}, Landroidx/datastore/preferences/protobuf/o2;->y0(Landroidx/datastore/preferences/protobuf/m4;Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/w4;)V

    .line 1240
    return-void

    .line 138
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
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

.method static u(Ljava/lang/Object;)Landroidx/datastore/preferences/protobuf/n4;
    .locals 2

    .prologue
    .line 1
    check-cast p0, Landroidx/datastore/preferences/protobuf/i1;

    .line 3
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/i1;->unknownFields:Landroidx/datastore/preferences/protobuf/n4;

    .line 5
    invoke-static {}, Landroidx/datastore/preferences/protobuf/n4;->e()Landroidx/datastore/preferences/protobuf/n4;

    .line 8
    move-result-object v1

    .line 9
    if-ne v0, v1, :cond_0

    .line 11
    invoke-static {}, Landroidx/datastore/preferences/protobuf/n4;->p()Landroidx/datastore/preferences/protobuf/n4;

    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Landroidx/datastore/preferences/protobuf/i1;->unknownFields:Landroidx/datastore/preferences/protobuf/n4;

    .line 17
    :cond_0
    return-object v0
.end method

.method private u0(Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/w4;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Landroidx/datastore/preferences/protobuf/w4;",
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
    iget-boolean v0, p0, Landroidx/datastore/preferences/protobuf/o2;->f:Z

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/o2;->p:Landroidx/datastore/preferences/protobuf/t0;

    .line 8
    invoke-virtual {v0, p1}, Landroidx/datastore/preferences/protobuf/t0;->c(Ljava/lang/Object;)Landroidx/datastore/preferences/protobuf/c1;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Landroidx/datastore/preferences/protobuf/c1;->C()Z

    .line 15
    move-result v2

    .line 16
    if-nez v2, :cond_0

    .line 18
    invoke-virtual {v0}, Landroidx/datastore/preferences/protobuf/c1;->H()Ljava/util/Iterator;

    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Ljava/util/Map$Entry;

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move-object v0, v1

    .line 30
    move-object v2, v0

    .line 31
    :goto_0
    iget-object v3, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 33
    array-length v3, v3

    .line 34
    const/4 v4, 0x0

    .line 35
    move v5, v4

    .line 36
    :goto_1
    if-ge v5, v3, :cond_4

    .line 38
    invoke-direct {p0, v5}, Landroidx/datastore/preferences/protobuf/o2;->s0(I)I

    .line 41
    move-result v6

    .line 42
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 44
    aget v7, v7, v5

    .line 46
    :goto_2
    if-eqz v2, :cond_2

    .line 48
    iget-object v8, p0, Landroidx/datastore/preferences/protobuf/o2;->p:Landroidx/datastore/preferences/protobuf/t0;

    .line 50
    invoke-virtual {v8, v2}, Landroidx/datastore/preferences/protobuf/t0;->a(Ljava/util/Map$Entry;)I

    .line 53
    move-result v8

    .line 54
    if-gt v8, v7, :cond_2

    .line 56
    iget-object v8, p0, Landroidx/datastore/preferences/protobuf/o2;->p:Landroidx/datastore/preferences/protobuf/t0;

    .line 58
    invoke-virtual {v8, p2, v2}, Landroidx/datastore/preferences/protobuf/t0;->j(Landroidx/datastore/preferences/protobuf/w4;Ljava/util/Map$Entry;)V

    .line 61
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 64
    move-result v2

    .line 65
    if-eqz v2, :cond_1

    .line 67
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 70
    move-result-object v2

    .line 71
    check-cast v2, Ljava/util/Map$Entry;

    .line 73
    goto :goto_2

    .line 74
    :cond_1
    move-object v2, v1

    .line 75
    goto :goto_2

    .line 76
    :cond_2
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->r0(I)I

    .line 79
    move-result v8

    .line 80
    const/4 v9, 0x1

    .line 81
    const v10, 0xfffff

    .line 84
    packed-switch v8, :pswitch_data_0

    .line 87
    goto/16 :goto_3

    .line 89
    :pswitch_0
    invoke-direct {p0, p1, v7, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 92
    move-result v8

    .line 93
    if-eqz v8, :cond_3

    .line 95
    and-int/2addr v6, v10

    .line 96
    int-to-long v8, v6

    .line 97
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 100
    move-result-object v6

    .line 101
    invoke-direct {p0, v5}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 104
    move-result-object v8

    .line 105
    invoke-interface {p2, v7, v6, v8}, Landroidx/datastore/preferences/protobuf/w4;->R(ILjava/lang/Object;Landroidx/datastore/preferences/protobuf/n3;)V

    .line 108
    goto/16 :goto_3

    .line 110
    :pswitch_1
    invoke-direct {p0, p1, v7, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 113
    move-result v8

    .line 114
    if-eqz v8, :cond_3

    .line 116
    and-int/2addr v6, v10

    .line 117
    int-to-long v8, v6

    .line 118
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/o2;->Z(Ljava/lang/Object;J)J

    .line 121
    move-result-wide v8

    .line 122
    invoke-interface {p2, v7, v8, v9}, Landroidx/datastore/preferences/protobuf/w4;->k(IJ)V

    .line 125
    goto/16 :goto_3

    .line 127
    :pswitch_2
    invoke-direct {p0, p1, v7, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 130
    move-result v8

    .line 131
    if-eqz v8, :cond_3

    .line 133
    and-int/2addr v6, v10

    .line 134
    int-to-long v8, v6

    .line 135
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/o2;->Y(Ljava/lang/Object;J)I

    .line 138
    move-result v6

    .line 139
    invoke-interface {p2, v7, v6}, Landroidx/datastore/preferences/protobuf/w4;->M(II)V

    .line 142
    goto/16 :goto_3

    .line 144
    :pswitch_3
    invoke-direct {p0, p1, v7, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 147
    move-result v8

    .line 148
    if-eqz v8, :cond_3

    .line 150
    and-int/2addr v6, v10

    .line 151
    int-to-long v8, v6

    .line 152
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/o2;->Z(Ljava/lang/Object;J)J

    .line 155
    move-result-wide v8

    .line 156
    invoke-interface {p2, v7, v8, v9}, Landroidx/datastore/preferences/protobuf/w4;->y(IJ)V

    .line 159
    goto/16 :goto_3

    .line 161
    :pswitch_4
    invoke-direct {p0, p1, v7, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 164
    move-result v8

    .line 165
    if-eqz v8, :cond_3

    .line 167
    and-int/2addr v6, v10

    .line 168
    int-to-long v8, v6

    .line 169
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/o2;->Y(Ljava/lang/Object;J)I

    .line 172
    move-result v6

    .line 173
    invoke-interface {p2, v7, v6}, Landroidx/datastore/preferences/protobuf/w4;->q(II)V

    .line 176
    goto/16 :goto_3

    .line 178
    :pswitch_5
    invoke-direct {p0, p1, v7, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 181
    move-result v8

    .line 182
    if-eqz v8, :cond_3

    .line 184
    and-int/2addr v6, v10

    .line 185
    int-to-long v8, v6

    .line 186
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/o2;->Y(Ljava/lang/Object;J)I

    .line 189
    move-result v6

    .line 190
    invoke-interface {p2, v7, v6}, Landroidx/datastore/preferences/protobuf/w4;->K(II)V

    .line 193
    goto/16 :goto_3

    .line 195
    :pswitch_6
    invoke-direct {p0, p1, v7, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 198
    move-result v8

    .line 199
    if-eqz v8, :cond_3

    .line 201
    and-int/2addr v6, v10

    .line 202
    int-to-long v8, v6

    .line 203
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/o2;->Y(Ljava/lang/Object;J)I

    .line 206
    move-result v6

    .line 207
    invoke-interface {p2, v7, v6}, Landroidx/datastore/preferences/protobuf/w4;->l(II)V

    .line 210
    goto/16 :goto_3

    .line 212
    :pswitch_7
    invoke-direct {p0, p1, v7, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 215
    move-result v8

    .line 216
    if-eqz v8, :cond_3

    .line 218
    and-int/2addr v6, v10

    .line 219
    int-to-long v8, v6

    .line 220
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 223
    move-result-object v6

    .line 224
    check-cast v6, Landroidx/datastore/preferences/protobuf/w;

    .line 226
    invoke-interface {p2, v7, v6}, Landroidx/datastore/preferences/protobuf/w4;->N(ILandroidx/datastore/preferences/protobuf/w;)V

    .line 229
    goto/16 :goto_3

    .line 231
    :pswitch_8
    invoke-direct {p0, p1, v7, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 234
    move-result v8

    .line 235
    if-eqz v8, :cond_3

    .line 237
    and-int/2addr v6, v10

    .line 238
    int-to-long v8, v6

    .line 239
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 242
    move-result-object v6

    .line 243
    invoke-direct {p0, v5}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 246
    move-result-object v8

    .line 247
    invoke-interface {p2, v7, v6, v8}, Landroidx/datastore/preferences/protobuf/w4;->O(ILjava/lang/Object;Landroidx/datastore/preferences/protobuf/n3;)V

    .line 250
    goto/16 :goto_3

    .line 252
    :pswitch_9
    invoke-direct {p0, p1, v7, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 255
    move-result v8

    .line 256
    if-eqz v8, :cond_3

    .line 258
    and-int/2addr v6, v10

    .line 259
    int-to-long v8, v6

    .line 260
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 263
    move-result-object v6

    .line 264
    invoke-direct {p0, v7, v6, p2}, Landroidx/datastore/preferences/protobuf/o2;->x0(ILjava/lang/Object;Landroidx/datastore/preferences/protobuf/w4;)V

    .line 267
    goto/16 :goto_3

    .line 269
    :pswitch_a
    invoke-direct {p0, p1, v7, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 272
    move-result v8

    .line 273
    if-eqz v8, :cond_3

    .line 275
    and-int/2addr v6, v10

    .line 276
    int-to-long v8, v6

    .line 277
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/o2;->V(Ljava/lang/Object;J)Z

    .line 280
    move-result v6

    .line 281
    invoke-interface {p2, v7, v6}, Landroidx/datastore/preferences/protobuf/w4;->p(IZ)V

    .line 284
    goto/16 :goto_3

    .line 286
    :pswitch_b
    invoke-direct {p0, p1, v7, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 289
    move-result v8

    .line 290
    if-eqz v8, :cond_3

    .line 292
    and-int/2addr v6, v10

    .line 293
    int-to-long v8, v6

    .line 294
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/o2;->Y(Ljava/lang/Object;J)I

    .line 297
    move-result v6

    .line 298
    invoke-interface {p2, v7, v6}, Landroidx/datastore/preferences/protobuf/w4;->c(II)V

    .line 301
    goto/16 :goto_3

    .line 303
    :pswitch_c
    invoke-direct {p0, p1, v7, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 306
    move-result v8

    .line 307
    if-eqz v8, :cond_3

    .line 309
    and-int/2addr v6, v10

    .line 310
    int-to-long v8, v6

    .line 311
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/o2;->Z(Ljava/lang/Object;J)J

    .line 314
    move-result-wide v8

    .line 315
    invoke-interface {p2, v7, v8, v9}, Landroidx/datastore/preferences/protobuf/w4;->n(IJ)V

    .line 318
    goto/16 :goto_3

    .line 320
    :pswitch_d
    invoke-direct {p0, p1, v7, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 323
    move-result v8

    .line 324
    if-eqz v8, :cond_3

    .line 326
    and-int/2addr v6, v10

    .line 327
    int-to-long v8, v6

    .line 328
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/o2;->Y(Ljava/lang/Object;J)I

    .line 331
    move-result v6

    .line 332
    invoke-interface {p2, v7, v6}, Landroidx/datastore/preferences/protobuf/w4;->h(II)V

    .line 335
    goto/16 :goto_3

    .line 337
    :pswitch_e
    invoke-direct {p0, p1, v7, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 340
    move-result v8

    .line 341
    if-eqz v8, :cond_3

    .line 343
    and-int/2addr v6, v10

    .line 344
    int-to-long v8, v6

    .line 345
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/o2;->Z(Ljava/lang/Object;J)J

    .line 348
    move-result-wide v8

    .line 349
    invoke-interface {p2, v7, v8, v9}, Landroidx/datastore/preferences/protobuf/w4;->f(IJ)V

    .line 352
    goto/16 :goto_3

    .line 354
    :pswitch_f
    invoke-direct {p0, p1, v7, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 357
    move-result v8

    .line 358
    if-eqz v8, :cond_3

    .line 360
    and-int/2addr v6, v10

    .line 361
    int-to-long v8, v6

    .line 362
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/o2;->Z(Ljava/lang/Object;J)J

    .line 365
    move-result-wide v8

    .line 366
    invoke-interface {p2, v7, v8, v9}, Landroidx/datastore/preferences/protobuf/w4;->F(IJ)V

    .line 369
    goto/16 :goto_3

    .line 371
    :pswitch_10
    invoke-direct {p0, p1, v7, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 374
    move-result v8

    .line 375
    if-eqz v8, :cond_3

    .line 377
    and-int/2addr v6, v10

    .line 378
    int-to-long v8, v6

    .line 379
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/o2;->X(Ljava/lang/Object;J)F

    .line 382
    move-result v6

    .line 383
    invoke-interface {p2, v7, v6}, Landroidx/datastore/preferences/protobuf/w4;->J(IF)V

    .line 386
    goto/16 :goto_3

    .line 388
    :pswitch_11
    invoke-direct {p0, p1, v7, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 391
    move-result v8

    .line 392
    if-eqz v8, :cond_3

    .line 394
    and-int/2addr v6, v10

    .line 395
    int-to-long v8, v6

    .line 396
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/o2;->W(Ljava/lang/Object;J)D

    .line 399
    move-result-wide v8

    .line 400
    invoke-interface {p2, v7, v8, v9}, Landroidx/datastore/preferences/protobuf/w4;->B(ID)V

    .line 403
    goto/16 :goto_3

    .line 405
    :pswitch_12
    and-int/2addr v6, v10

    .line 406
    int-to-long v8, v6

    .line 407
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 410
    move-result-object v6

    .line 411
    invoke-direct {p0, p2, v7, v6, v5}, Landroidx/datastore/preferences/protobuf/o2;->w0(Landroidx/datastore/preferences/protobuf/w4;ILjava/lang/Object;I)V

    .line 414
    goto/16 :goto_3

    .line 416
    :pswitch_13
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 418
    aget v7, v7, v5

    .line 420
    and-int/2addr v6, v10

    .line 421
    int-to-long v8, v6

    .line 422
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 425
    move-result-object v6

    .line 426
    check-cast v6, Ljava/util/List;

    .line 428
    invoke-direct {p0, v5}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 431
    move-result-object v8

    .line 432
    invoke-static {v7, v6, p2, v8}, Landroidx/datastore/preferences/protobuf/p3;->i0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Landroidx/datastore/preferences/protobuf/n3;)V

    .line 435
    goto/16 :goto_3

    .line 437
    :pswitch_14
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 439
    aget v7, v7, v5

    .line 441
    and-int/2addr v6, v10

    .line 442
    int-to-long v10, v6

    .line 443
    invoke-static {p1, v10, v11}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 446
    move-result-object v6

    .line 447
    check-cast v6, Ljava/util/List;

    .line 449
    invoke-static {v7, v6, p2, v9}, Landroidx/datastore/preferences/protobuf/p3;->y0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 452
    goto/16 :goto_3

    .line 454
    :pswitch_15
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 456
    aget v7, v7, v5

    .line 458
    and-int/2addr v6, v10

    .line 459
    int-to-long v10, v6

    .line 460
    invoke-static {p1, v10, v11}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 463
    move-result-object v6

    .line 464
    check-cast v6, Ljava/util/List;

    .line 466
    invoke-static {v7, v6, p2, v9}, Landroidx/datastore/preferences/protobuf/p3;->w0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 469
    goto/16 :goto_3

    .line 471
    :pswitch_16
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 473
    aget v7, v7, v5

    .line 475
    and-int/2addr v6, v10

    .line 476
    int-to-long v10, v6

    .line 477
    invoke-static {p1, v10, v11}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 480
    move-result-object v6

    .line 481
    check-cast v6, Ljava/util/List;

    .line 483
    invoke-static {v7, v6, p2, v9}, Landroidx/datastore/preferences/protobuf/p3;->u0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 486
    goto/16 :goto_3

    .line 488
    :pswitch_17
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 490
    aget v7, v7, v5

    .line 492
    and-int/2addr v6, v10

    .line 493
    int-to-long v10, v6

    .line 494
    invoke-static {p1, v10, v11}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 497
    move-result-object v6

    .line 498
    check-cast v6, Ljava/util/List;

    .line 500
    invoke-static {v7, v6, p2, v9}, Landroidx/datastore/preferences/protobuf/p3;->s0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 503
    goto/16 :goto_3

    .line 505
    :pswitch_18
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 507
    aget v7, v7, v5

    .line 509
    and-int/2addr v6, v10

    .line 510
    int-to-long v10, v6

    .line 511
    invoke-static {p1, v10, v11}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 514
    move-result-object v6

    .line 515
    check-cast v6, Ljava/util/List;

    .line 517
    invoke-static {v7, v6, p2, v9}, Landroidx/datastore/preferences/protobuf/p3;->a0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 520
    goto/16 :goto_3

    .line 522
    :pswitch_19
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 524
    aget v7, v7, v5

    .line 526
    and-int/2addr v6, v10

    .line 527
    int-to-long v10, v6

    .line 528
    invoke-static {p1, v10, v11}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 531
    move-result-object v6

    .line 532
    check-cast v6, Ljava/util/List;

    .line 534
    invoke-static {v7, v6, p2, v9}, Landroidx/datastore/preferences/protobuf/p3;->D0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 537
    goto/16 :goto_3

    .line 539
    :pswitch_1a
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 541
    aget v7, v7, v5

    .line 543
    and-int/2addr v6, v10

    .line 544
    int-to-long v10, v6

    .line 545
    invoke-static {p1, v10, v11}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 548
    move-result-object v6

    .line 549
    check-cast v6, Ljava/util/List;

    .line 551
    invoke-static {v7, v6, p2, v9}, Landroidx/datastore/preferences/protobuf/p3;->U(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 554
    goto/16 :goto_3

    .line 556
    :pswitch_1b
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 558
    aget v7, v7, v5

    .line 560
    and-int/2addr v6, v10

    .line 561
    int-to-long v10, v6

    .line 562
    invoke-static {p1, v10, v11}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 565
    move-result-object v6

    .line 566
    check-cast v6, Ljava/util/List;

    .line 568
    invoke-static {v7, v6, p2, v9}, Landroidx/datastore/preferences/protobuf/p3;->c0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 571
    goto/16 :goto_3

    .line 573
    :pswitch_1c
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 575
    aget v7, v7, v5

    .line 577
    and-int/2addr v6, v10

    .line 578
    int-to-long v10, v6

    .line 579
    invoke-static {p1, v10, v11}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 582
    move-result-object v6

    .line 583
    check-cast v6, Ljava/util/List;

    .line 585
    invoke-static {v7, v6, p2, v9}, Landroidx/datastore/preferences/protobuf/p3;->e0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 588
    goto/16 :goto_3

    .line 590
    :pswitch_1d
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 592
    aget v7, v7, v5

    .line 594
    and-int/2addr v6, v10

    .line 595
    int-to-long v10, v6

    .line 596
    invoke-static {p1, v10, v11}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 599
    move-result-object v6

    .line 600
    check-cast v6, Ljava/util/List;

    .line 602
    invoke-static {v7, v6, p2, v9}, Landroidx/datastore/preferences/protobuf/p3;->k0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 605
    goto/16 :goto_3

    .line 607
    :pswitch_1e
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 609
    aget v7, v7, v5

    .line 611
    and-int/2addr v6, v10

    .line 612
    int-to-long v10, v6

    .line 613
    invoke-static {p1, v10, v11}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 616
    move-result-object v6

    .line 617
    check-cast v6, Ljava/util/List;

    .line 619
    invoke-static {v7, v6, p2, v9}, Landroidx/datastore/preferences/protobuf/p3;->F0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 622
    goto/16 :goto_3

    .line 624
    :pswitch_1f
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 626
    aget v7, v7, v5

    .line 628
    and-int/2addr v6, v10

    .line 629
    int-to-long v10, v6

    .line 630
    invoke-static {p1, v10, v11}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 633
    move-result-object v6

    .line 634
    check-cast v6, Ljava/util/List;

    .line 636
    invoke-static {v7, v6, p2, v9}, Landroidx/datastore/preferences/protobuf/p3;->m0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 639
    goto/16 :goto_3

    .line 641
    :pswitch_20
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 643
    aget v7, v7, v5

    .line 645
    and-int/2addr v6, v10

    .line 646
    int-to-long v10, v6

    .line 647
    invoke-static {p1, v10, v11}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 650
    move-result-object v6

    .line 651
    check-cast v6, Ljava/util/List;

    .line 653
    invoke-static {v7, v6, p2, v9}, Landroidx/datastore/preferences/protobuf/p3;->g0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 656
    goto/16 :goto_3

    .line 658
    :pswitch_21
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 660
    aget v7, v7, v5

    .line 662
    and-int/2addr v6, v10

    .line 663
    int-to-long v10, v6

    .line 664
    invoke-static {p1, v10, v11}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 667
    move-result-object v6

    .line 668
    check-cast v6, Ljava/util/List;

    .line 670
    invoke-static {v7, v6, p2, v9}, Landroidx/datastore/preferences/protobuf/p3;->Y(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 673
    goto/16 :goto_3

    .line 675
    :pswitch_22
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 677
    aget v7, v7, v5

    .line 679
    and-int/2addr v6, v10

    .line 680
    int-to-long v8, v6

    .line 681
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 684
    move-result-object v6

    .line 685
    check-cast v6, Ljava/util/List;

    .line 687
    invoke-static {v7, v6, p2, v4}, Landroidx/datastore/preferences/protobuf/p3;->y0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 690
    goto/16 :goto_3

    .line 692
    :pswitch_23
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 694
    aget v7, v7, v5

    .line 696
    and-int/2addr v6, v10

    .line 697
    int-to-long v8, v6

    .line 698
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 701
    move-result-object v6

    .line 702
    check-cast v6, Ljava/util/List;

    .line 704
    invoke-static {v7, v6, p2, v4}, Landroidx/datastore/preferences/protobuf/p3;->w0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 707
    goto/16 :goto_3

    .line 709
    :pswitch_24
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 711
    aget v7, v7, v5

    .line 713
    and-int/2addr v6, v10

    .line 714
    int-to-long v8, v6

    .line 715
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 718
    move-result-object v6

    .line 719
    check-cast v6, Ljava/util/List;

    .line 721
    invoke-static {v7, v6, p2, v4}, Landroidx/datastore/preferences/protobuf/p3;->u0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 724
    goto/16 :goto_3

    .line 726
    :pswitch_25
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 728
    aget v7, v7, v5

    .line 730
    and-int/2addr v6, v10

    .line 731
    int-to-long v8, v6

    .line 732
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 735
    move-result-object v6

    .line 736
    check-cast v6, Ljava/util/List;

    .line 738
    invoke-static {v7, v6, p2, v4}, Landroidx/datastore/preferences/protobuf/p3;->s0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 741
    goto/16 :goto_3

    .line 743
    :pswitch_26
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 745
    aget v7, v7, v5

    .line 747
    and-int/2addr v6, v10

    .line 748
    int-to-long v8, v6

    .line 749
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 752
    move-result-object v6

    .line 753
    check-cast v6, Ljava/util/List;

    .line 755
    invoke-static {v7, v6, p2, v4}, Landroidx/datastore/preferences/protobuf/p3;->a0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 758
    goto/16 :goto_3

    .line 760
    :pswitch_27
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 762
    aget v7, v7, v5

    .line 764
    and-int/2addr v6, v10

    .line 765
    int-to-long v8, v6

    .line 766
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 769
    move-result-object v6

    .line 770
    check-cast v6, Ljava/util/List;

    .line 772
    invoke-static {v7, v6, p2, v4}, Landroidx/datastore/preferences/protobuf/p3;->D0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 775
    goto/16 :goto_3

    .line 777
    :pswitch_28
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 779
    aget v7, v7, v5

    .line 781
    and-int/2addr v6, v10

    .line 782
    int-to-long v8, v6

    .line 783
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 786
    move-result-object v6

    .line 787
    check-cast v6, Ljava/util/List;

    .line 789
    invoke-static {v7, v6, p2}, Landroidx/datastore/preferences/protobuf/p3;->W(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;)V

    .line 792
    goto/16 :goto_3

    .line 794
    :pswitch_29
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 796
    aget v7, v7, v5

    .line 798
    and-int/2addr v6, v10

    .line 799
    int-to-long v8, v6

    .line 800
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 803
    move-result-object v6

    .line 804
    check-cast v6, Ljava/util/List;

    .line 806
    invoke-direct {p0, v5}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 809
    move-result-object v8

    .line 810
    invoke-static {v7, v6, p2, v8}, Landroidx/datastore/preferences/protobuf/p3;->q0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Landroidx/datastore/preferences/protobuf/n3;)V

    .line 813
    goto/16 :goto_3

    .line 815
    :pswitch_2a
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 817
    aget v7, v7, v5

    .line 819
    and-int/2addr v6, v10

    .line 820
    int-to-long v8, v6

    .line 821
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 824
    move-result-object v6

    .line 825
    check-cast v6, Ljava/util/List;

    .line 827
    invoke-static {v7, v6, p2}, Landroidx/datastore/preferences/protobuf/p3;->B0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;)V

    .line 830
    goto/16 :goto_3

    .line 832
    :pswitch_2b
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 834
    aget v7, v7, v5

    .line 836
    and-int/2addr v6, v10

    .line 837
    int-to-long v8, v6

    .line 838
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 841
    move-result-object v6

    .line 842
    check-cast v6, Ljava/util/List;

    .line 844
    invoke-static {v7, v6, p2, v4}, Landroidx/datastore/preferences/protobuf/p3;->U(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 847
    goto/16 :goto_3

    .line 849
    :pswitch_2c
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 851
    aget v7, v7, v5

    .line 853
    and-int/2addr v6, v10

    .line 854
    int-to-long v8, v6

    .line 855
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 858
    move-result-object v6

    .line 859
    check-cast v6, Ljava/util/List;

    .line 861
    invoke-static {v7, v6, p2, v4}, Landroidx/datastore/preferences/protobuf/p3;->c0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 864
    goto/16 :goto_3

    .line 866
    :pswitch_2d
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 868
    aget v7, v7, v5

    .line 870
    and-int/2addr v6, v10

    .line 871
    int-to-long v8, v6

    .line 872
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 875
    move-result-object v6

    .line 876
    check-cast v6, Ljava/util/List;

    .line 878
    invoke-static {v7, v6, p2, v4}, Landroidx/datastore/preferences/protobuf/p3;->e0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 881
    goto/16 :goto_3

    .line 883
    :pswitch_2e
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 885
    aget v7, v7, v5

    .line 887
    and-int/2addr v6, v10

    .line 888
    int-to-long v8, v6

    .line 889
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 892
    move-result-object v6

    .line 893
    check-cast v6, Ljava/util/List;

    .line 895
    invoke-static {v7, v6, p2, v4}, Landroidx/datastore/preferences/protobuf/p3;->k0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 898
    goto/16 :goto_3

    .line 900
    :pswitch_2f
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 902
    aget v7, v7, v5

    .line 904
    and-int/2addr v6, v10

    .line 905
    int-to-long v8, v6

    .line 906
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 909
    move-result-object v6

    .line 910
    check-cast v6, Ljava/util/List;

    .line 912
    invoke-static {v7, v6, p2, v4}, Landroidx/datastore/preferences/protobuf/p3;->F0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 915
    goto/16 :goto_3

    .line 917
    :pswitch_30
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 919
    aget v7, v7, v5

    .line 921
    and-int/2addr v6, v10

    .line 922
    int-to-long v8, v6

    .line 923
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 926
    move-result-object v6

    .line 927
    check-cast v6, Ljava/util/List;

    .line 929
    invoke-static {v7, v6, p2, v4}, Landroidx/datastore/preferences/protobuf/p3;->m0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 932
    goto/16 :goto_3

    .line 934
    :pswitch_31
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 936
    aget v7, v7, v5

    .line 938
    and-int/2addr v6, v10

    .line 939
    int-to-long v8, v6

    .line 940
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 943
    move-result-object v6

    .line 944
    check-cast v6, Ljava/util/List;

    .line 946
    invoke-static {v7, v6, p2, v4}, Landroidx/datastore/preferences/protobuf/p3;->g0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 949
    goto/16 :goto_3

    .line 951
    :pswitch_32
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 953
    aget v7, v7, v5

    .line 955
    and-int/2addr v6, v10

    .line 956
    int-to-long v8, v6

    .line 957
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 960
    move-result-object v6

    .line 961
    check-cast v6, Ljava/util/List;

    .line 963
    invoke-static {v7, v6, p2, v4}, Landroidx/datastore/preferences/protobuf/p3;->Y(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 966
    goto/16 :goto_3

    .line 968
    :pswitch_33
    invoke-direct {p0, p1, v5}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 971
    move-result v8

    .line 972
    if-eqz v8, :cond_3

    .line 974
    and-int/2addr v6, v10

    .line 975
    int-to-long v8, v6

    .line 976
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 979
    move-result-object v6

    .line 980
    invoke-direct {p0, v5}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 983
    move-result-object v8

    .line 984
    invoke-interface {p2, v7, v6, v8}, Landroidx/datastore/preferences/protobuf/w4;->R(ILjava/lang/Object;Landroidx/datastore/preferences/protobuf/n3;)V

    .line 987
    goto/16 :goto_3

    .line 989
    :pswitch_34
    invoke-direct {p0, p1, v5}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 992
    move-result v8

    .line 993
    if-eqz v8, :cond_3

    .line 995
    and-int/2addr v6, v10

    .line 996
    int-to-long v8, v6

    .line 997
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 1000
    move-result-wide v8

    .line 1001
    invoke-interface {p2, v7, v8, v9}, Landroidx/datastore/preferences/protobuf/w4;->k(IJ)V

    .line 1004
    goto/16 :goto_3

    .line 1006
    :pswitch_35
    invoke-direct {p0, p1, v5}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1009
    move-result v8

    .line 1010
    if-eqz v8, :cond_3

    .line 1012
    and-int/2addr v6, v10

    .line 1013
    int-to-long v8, v6

    .line 1014
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 1017
    move-result v6

    .line 1018
    invoke-interface {p2, v7, v6}, Landroidx/datastore/preferences/protobuf/w4;->M(II)V

    .line 1021
    goto/16 :goto_3

    .line 1023
    :pswitch_36
    invoke-direct {p0, p1, v5}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1026
    move-result v8

    .line 1027
    if-eqz v8, :cond_3

    .line 1029
    and-int/2addr v6, v10

    .line 1030
    int-to-long v8, v6

    .line 1031
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 1034
    move-result-wide v8

    .line 1035
    invoke-interface {p2, v7, v8, v9}, Landroidx/datastore/preferences/protobuf/w4;->y(IJ)V

    .line 1038
    goto/16 :goto_3

    .line 1040
    :pswitch_37
    invoke-direct {p0, p1, v5}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1043
    move-result v8

    .line 1044
    if-eqz v8, :cond_3

    .line 1046
    and-int/2addr v6, v10

    .line 1047
    int-to-long v8, v6

    .line 1048
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 1051
    move-result v6

    .line 1052
    invoke-interface {p2, v7, v6}, Landroidx/datastore/preferences/protobuf/w4;->q(II)V

    .line 1055
    goto/16 :goto_3

    .line 1057
    :pswitch_38
    invoke-direct {p0, p1, v5}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1060
    move-result v8

    .line 1061
    if-eqz v8, :cond_3

    .line 1063
    and-int/2addr v6, v10

    .line 1064
    int-to-long v8, v6

    .line 1065
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 1068
    move-result v6

    .line 1069
    invoke-interface {p2, v7, v6}, Landroidx/datastore/preferences/protobuf/w4;->K(II)V

    .line 1072
    goto/16 :goto_3

    .line 1074
    :pswitch_39
    invoke-direct {p0, p1, v5}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1077
    move-result v8

    .line 1078
    if-eqz v8, :cond_3

    .line 1080
    and-int/2addr v6, v10

    .line 1081
    int-to-long v8, v6

    .line 1082
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 1085
    move-result v6

    .line 1086
    invoke-interface {p2, v7, v6}, Landroidx/datastore/preferences/protobuf/w4;->l(II)V

    .line 1089
    goto/16 :goto_3

    .line 1091
    :pswitch_3a
    invoke-direct {p0, p1, v5}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1094
    move-result v8

    .line 1095
    if-eqz v8, :cond_3

    .line 1097
    and-int/2addr v6, v10

    .line 1098
    int-to-long v8, v6

    .line 1099
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1102
    move-result-object v6

    .line 1103
    check-cast v6, Landroidx/datastore/preferences/protobuf/w;

    .line 1105
    invoke-interface {p2, v7, v6}, Landroidx/datastore/preferences/protobuf/w4;->N(ILandroidx/datastore/preferences/protobuf/w;)V

    .line 1108
    goto/16 :goto_3

    .line 1110
    :pswitch_3b
    invoke-direct {p0, p1, v5}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1113
    move-result v8

    .line 1114
    if-eqz v8, :cond_3

    .line 1116
    and-int/2addr v6, v10

    .line 1117
    int-to-long v8, v6

    .line 1118
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1121
    move-result-object v6

    .line 1122
    invoke-direct {p0, v5}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 1125
    move-result-object v8

    .line 1126
    invoke-interface {p2, v7, v6, v8}, Landroidx/datastore/preferences/protobuf/w4;->O(ILjava/lang/Object;Landroidx/datastore/preferences/protobuf/n3;)V

    .line 1129
    goto/16 :goto_3

    .line 1131
    :pswitch_3c
    invoke-direct {p0, p1, v5}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1134
    move-result v8

    .line 1135
    if-eqz v8, :cond_3

    .line 1137
    and-int/2addr v6, v10

    .line 1138
    int-to-long v8, v6

    .line 1139
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1142
    move-result-object v6

    .line 1143
    invoke-direct {p0, v7, v6, p2}, Landroidx/datastore/preferences/protobuf/o2;->x0(ILjava/lang/Object;Landroidx/datastore/preferences/protobuf/w4;)V

    .line 1146
    goto/16 :goto_3

    .line 1148
    :pswitch_3d
    invoke-direct {p0, p1, v5}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1151
    move-result v8

    .line 1152
    if-eqz v8, :cond_3

    .line 1154
    and-int/2addr v6, v10

    .line 1155
    int-to-long v8, v6

    .line 1156
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->u(Ljava/lang/Object;J)Z

    .line 1159
    move-result v6

    .line 1160
    invoke-interface {p2, v7, v6}, Landroidx/datastore/preferences/protobuf/w4;->p(IZ)V

    .line 1163
    goto/16 :goto_3

    .line 1165
    :pswitch_3e
    invoke-direct {p0, p1, v5}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1168
    move-result v8

    .line 1169
    if-eqz v8, :cond_3

    .line 1171
    and-int/2addr v6, v10

    .line 1172
    int-to-long v8, v6

    .line 1173
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 1176
    move-result v6

    .line 1177
    invoke-interface {p2, v7, v6}, Landroidx/datastore/preferences/protobuf/w4;->c(II)V

    .line 1180
    goto :goto_3

    .line 1181
    :pswitch_3f
    invoke-direct {p0, p1, v5}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1184
    move-result v8

    .line 1185
    if-eqz v8, :cond_3

    .line 1187
    and-int/2addr v6, v10

    .line 1188
    int-to-long v8, v6

    .line 1189
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 1192
    move-result-wide v8

    .line 1193
    invoke-interface {p2, v7, v8, v9}, Landroidx/datastore/preferences/protobuf/w4;->n(IJ)V

    .line 1196
    goto :goto_3

    .line 1197
    :pswitch_40
    invoke-direct {p0, p1, v5}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1200
    move-result v8

    .line 1201
    if-eqz v8, :cond_3

    .line 1203
    and-int/2addr v6, v10

    .line 1204
    int-to-long v8, v6

    .line 1205
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 1208
    move-result v6

    .line 1209
    invoke-interface {p2, v7, v6}, Landroidx/datastore/preferences/protobuf/w4;->h(II)V

    .line 1212
    goto :goto_3

    .line 1213
    :pswitch_41
    invoke-direct {p0, p1, v5}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1216
    move-result v8

    .line 1217
    if-eqz v8, :cond_3

    .line 1219
    and-int/2addr v6, v10

    .line 1220
    int-to-long v8, v6

    .line 1221
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 1224
    move-result-wide v8

    .line 1225
    invoke-interface {p2, v7, v8, v9}, Landroidx/datastore/preferences/protobuf/w4;->f(IJ)V

    .line 1228
    goto :goto_3

    .line 1229
    :pswitch_42
    invoke-direct {p0, p1, v5}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1232
    move-result v8

    .line 1233
    if-eqz v8, :cond_3

    .line 1235
    and-int/2addr v6, v10

    .line 1236
    int-to-long v8, v6

    .line 1237
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 1240
    move-result-wide v8

    .line 1241
    invoke-interface {p2, v7, v8, v9}, Landroidx/datastore/preferences/protobuf/w4;->F(IJ)V

    .line 1244
    goto :goto_3

    .line 1245
    :pswitch_43
    invoke-direct {p0, p1, v5}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1248
    move-result v8

    .line 1249
    if-eqz v8, :cond_3

    .line 1251
    and-int/2addr v6, v10

    .line 1252
    int-to-long v8, v6

    .line 1253
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->F(Ljava/lang/Object;J)F

    .line 1256
    move-result v6

    .line 1257
    invoke-interface {p2, v7, v6}, Landroidx/datastore/preferences/protobuf/w4;->J(IF)V

    .line 1260
    goto :goto_3

    .line 1261
    :pswitch_44
    invoke-direct {p0, p1, v5}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1264
    move-result v8

    .line 1265
    if-eqz v8, :cond_3

    .line 1267
    and-int/2addr v6, v10

    .line 1268
    int-to-long v8, v6

    .line 1269
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->D(Ljava/lang/Object;J)D

    .line 1272
    move-result-wide v8

    .line 1273
    invoke-interface {p2, v7, v8, v9}, Landroidx/datastore/preferences/protobuf/w4;->B(ID)V

    .line 1276
    :cond_3
    :goto_3
    add-int/lit8 v5, v5, 0x3

    .line 1278
    goto/16 :goto_1

    .line 1280
    :cond_4
    :goto_4
    if-eqz v2, :cond_6

    .line 1282
    iget-object v3, p0, Landroidx/datastore/preferences/protobuf/o2;->p:Landroidx/datastore/preferences/protobuf/t0;

    .line 1284
    invoke-virtual {v3, p2, v2}, Landroidx/datastore/preferences/protobuf/t0;->j(Landroidx/datastore/preferences/protobuf/w4;Ljava/util/Map$Entry;)V

    .line 1287
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 1290
    move-result v2

    .line 1291
    if-eqz v2, :cond_5

    .line 1293
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1296
    move-result-object v2

    .line 1297
    check-cast v2, Ljava/util/Map$Entry;

    .line 1299
    goto :goto_4

    .line 1300
    :cond_5
    move-object v2, v1

    .line 1301
    goto :goto_4

    .line 1302
    :cond_6
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/o2;->o:Landroidx/datastore/preferences/protobuf/m4;

    .line 1304
    invoke-direct {p0, v0, p1, p2}, Landroidx/datastore/preferences/protobuf/o2;->y0(Landroidx/datastore/preferences/protobuf/m4;Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/w4;)V

    .line 1307
    return-void

    .line 84
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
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

.method private v0(Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/w4;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Landroidx/datastore/preferences/protobuf/w4;",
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
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/o2;->o:Landroidx/datastore/preferences/protobuf/m4;

    .line 3
    invoke-direct {p0, v0, p1, p2}, Landroidx/datastore/preferences/protobuf/o2;->y0(Landroidx/datastore/preferences/protobuf/m4;Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/w4;)V

    .line 6
    iget-boolean v0, p0, Landroidx/datastore/preferences/protobuf/o2;->f:Z

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/o2;->p:Landroidx/datastore/preferences/protobuf/t0;

    .line 13
    invoke-virtual {v0, p1}, Landroidx/datastore/preferences/protobuf/t0;->c(Ljava/lang/Object;)Landroidx/datastore/preferences/protobuf/c1;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroidx/datastore/preferences/protobuf/c1;->C()Z

    .line 20
    move-result v2

    .line 21
    if-nez v2, :cond_0

    .line 23
    invoke-virtual {v0}, Landroidx/datastore/preferences/protobuf/c1;->r()Ljava/util/Iterator;

    .line 26
    move-result-object v0

    .line 27
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    move-result-object v2

    .line 31
    check-cast v2, Ljava/util/Map$Entry;

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move-object v0, v1

    .line 35
    move-object v2, v0

    .line 36
    :goto_0
    iget-object v3, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 38
    array-length v3, v3

    .line 39
    add-int/lit8 v3, v3, -0x3

    .line 41
    :goto_1
    if-ltz v3, :cond_4

    .line 43
    invoke-direct {p0, v3}, Landroidx/datastore/preferences/protobuf/o2;->s0(I)I

    .line 46
    move-result v4

    .line 47
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 49
    aget v5, v5, v3

    .line 51
    :goto_2
    if-eqz v2, :cond_2

    .line 53
    iget-object v6, p0, Landroidx/datastore/preferences/protobuf/o2;->p:Landroidx/datastore/preferences/protobuf/t0;

    .line 55
    invoke-virtual {v6, v2}, Landroidx/datastore/preferences/protobuf/t0;->a(Ljava/util/Map$Entry;)I

    .line 58
    move-result v6

    .line 59
    if-le v6, v5, :cond_2

    .line 61
    iget-object v6, p0, Landroidx/datastore/preferences/protobuf/o2;->p:Landroidx/datastore/preferences/protobuf/t0;

    .line 63
    invoke-virtual {v6, p2, v2}, Landroidx/datastore/preferences/protobuf/t0;->j(Landroidx/datastore/preferences/protobuf/w4;Ljava/util/Map$Entry;)V

    .line 66
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 69
    move-result v2

    .line 70
    if-eqz v2, :cond_1

    .line 72
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 75
    move-result-object v2

    .line 76
    check-cast v2, Ljava/util/Map$Entry;

    .line 78
    goto :goto_2

    .line 79
    :cond_1
    move-object v2, v1

    .line 80
    goto :goto_2

    .line 81
    :cond_2
    invoke-static {v4}, Landroidx/datastore/preferences/protobuf/o2;->r0(I)I

    .line 84
    move-result v6

    .line 85
    const/4 v7, 0x0

    .line 86
    const/4 v8, 0x1

    .line 87
    const v9, 0xfffff

    .line 90
    packed-switch v6, :pswitch_data_0

    .line 93
    goto/16 :goto_3

    .line 95
    :pswitch_0
    invoke-direct {p0, p1, v5, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 98
    move-result v6

    .line 99
    if-eqz v6, :cond_3

    .line 101
    and-int/2addr v4, v9

    .line 102
    int-to-long v6, v4

    .line 103
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 106
    move-result-object v4

    .line 107
    invoke-direct {p0, v3}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 110
    move-result-object v6

    .line 111
    invoke-interface {p2, v5, v4, v6}, Landroidx/datastore/preferences/protobuf/w4;->R(ILjava/lang/Object;Landroidx/datastore/preferences/protobuf/n3;)V

    .line 114
    goto/16 :goto_3

    .line 116
    :pswitch_1
    invoke-direct {p0, p1, v5, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 119
    move-result v6

    .line 120
    if-eqz v6, :cond_3

    .line 122
    and-int/2addr v4, v9

    .line 123
    int-to-long v6, v4

    .line 124
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/o2;->Z(Ljava/lang/Object;J)J

    .line 127
    move-result-wide v6

    .line 128
    invoke-interface {p2, v5, v6, v7}, Landroidx/datastore/preferences/protobuf/w4;->k(IJ)V

    .line 131
    goto/16 :goto_3

    .line 133
    :pswitch_2
    invoke-direct {p0, p1, v5, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 136
    move-result v6

    .line 137
    if-eqz v6, :cond_3

    .line 139
    and-int/2addr v4, v9

    .line 140
    int-to-long v6, v4

    .line 141
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/o2;->Y(Ljava/lang/Object;J)I

    .line 144
    move-result v4

    .line 145
    invoke-interface {p2, v5, v4}, Landroidx/datastore/preferences/protobuf/w4;->M(II)V

    .line 148
    goto/16 :goto_3

    .line 150
    :pswitch_3
    invoke-direct {p0, p1, v5, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 153
    move-result v6

    .line 154
    if-eqz v6, :cond_3

    .line 156
    and-int/2addr v4, v9

    .line 157
    int-to-long v6, v4

    .line 158
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/o2;->Z(Ljava/lang/Object;J)J

    .line 161
    move-result-wide v6

    .line 162
    invoke-interface {p2, v5, v6, v7}, Landroidx/datastore/preferences/protobuf/w4;->y(IJ)V

    .line 165
    goto/16 :goto_3

    .line 167
    :pswitch_4
    invoke-direct {p0, p1, v5, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 170
    move-result v6

    .line 171
    if-eqz v6, :cond_3

    .line 173
    and-int/2addr v4, v9

    .line 174
    int-to-long v6, v4

    .line 175
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/o2;->Y(Ljava/lang/Object;J)I

    .line 178
    move-result v4

    .line 179
    invoke-interface {p2, v5, v4}, Landroidx/datastore/preferences/protobuf/w4;->q(II)V

    .line 182
    goto/16 :goto_3

    .line 184
    :pswitch_5
    invoke-direct {p0, p1, v5, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 187
    move-result v6

    .line 188
    if-eqz v6, :cond_3

    .line 190
    and-int/2addr v4, v9

    .line 191
    int-to-long v6, v4

    .line 192
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/o2;->Y(Ljava/lang/Object;J)I

    .line 195
    move-result v4

    .line 196
    invoke-interface {p2, v5, v4}, Landroidx/datastore/preferences/protobuf/w4;->K(II)V

    .line 199
    goto/16 :goto_3

    .line 201
    :pswitch_6
    invoke-direct {p0, p1, v5, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 204
    move-result v6

    .line 205
    if-eqz v6, :cond_3

    .line 207
    and-int/2addr v4, v9

    .line 208
    int-to-long v6, v4

    .line 209
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/o2;->Y(Ljava/lang/Object;J)I

    .line 212
    move-result v4

    .line 213
    invoke-interface {p2, v5, v4}, Landroidx/datastore/preferences/protobuf/w4;->l(II)V

    .line 216
    goto/16 :goto_3

    .line 218
    :pswitch_7
    invoke-direct {p0, p1, v5, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 221
    move-result v6

    .line 222
    if-eqz v6, :cond_3

    .line 224
    and-int/2addr v4, v9

    .line 225
    int-to-long v6, v4

    .line 226
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 229
    move-result-object v4

    .line 230
    check-cast v4, Landroidx/datastore/preferences/protobuf/w;

    .line 232
    invoke-interface {p2, v5, v4}, Landroidx/datastore/preferences/protobuf/w4;->N(ILandroidx/datastore/preferences/protobuf/w;)V

    .line 235
    goto/16 :goto_3

    .line 237
    :pswitch_8
    invoke-direct {p0, p1, v5, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 240
    move-result v6

    .line 241
    if-eqz v6, :cond_3

    .line 243
    and-int/2addr v4, v9

    .line 244
    int-to-long v6, v4

    .line 245
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 248
    move-result-object v4

    .line 249
    invoke-direct {p0, v3}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 252
    move-result-object v6

    .line 253
    invoke-interface {p2, v5, v4, v6}, Landroidx/datastore/preferences/protobuf/w4;->O(ILjava/lang/Object;Landroidx/datastore/preferences/protobuf/n3;)V

    .line 256
    goto/16 :goto_3

    .line 258
    :pswitch_9
    invoke-direct {p0, p1, v5, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 261
    move-result v6

    .line 262
    if-eqz v6, :cond_3

    .line 264
    and-int/2addr v4, v9

    .line 265
    int-to-long v6, v4

    .line 266
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 269
    move-result-object v4

    .line 270
    invoke-direct {p0, v5, v4, p2}, Landroidx/datastore/preferences/protobuf/o2;->x0(ILjava/lang/Object;Landroidx/datastore/preferences/protobuf/w4;)V

    .line 273
    goto/16 :goto_3

    .line 275
    :pswitch_a
    invoke-direct {p0, p1, v5, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 278
    move-result v6

    .line 279
    if-eqz v6, :cond_3

    .line 281
    and-int/2addr v4, v9

    .line 282
    int-to-long v6, v4

    .line 283
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/o2;->V(Ljava/lang/Object;J)Z

    .line 286
    move-result v4

    .line 287
    invoke-interface {p2, v5, v4}, Landroidx/datastore/preferences/protobuf/w4;->p(IZ)V

    .line 290
    goto/16 :goto_3

    .line 292
    :pswitch_b
    invoke-direct {p0, p1, v5, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 295
    move-result v6

    .line 296
    if-eqz v6, :cond_3

    .line 298
    and-int/2addr v4, v9

    .line 299
    int-to-long v6, v4

    .line 300
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/o2;->Y(Ljava/lang/Object;J)I

    .line 303
    move-result v4

    .line 304
    invoke-interface {p2, v5, v4}, Landroidx/datastore/preferences/protobuf/w4;->c(II)V

    .line 307
    goto/16 :goto_3

    .line 309
    :pswitch_c
    invoke-direct {p0, p1, v5, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 312
    move-result v6

    .line 313
    if-eqz v6, :cond_3

    .line 315
    and-int/2addr v4, v9

    .line 316
    int-to-long v6, v4

    .line 317
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/o2;->Z(Ljava/lang/Object;J)J

    .line 320
    move-result-wide v6

    .line 321
    invoke-interface {p2, v5, v6, v7}, Landroidx/datastore/preferences/protobuf/w4;->n(IJ)V

    .line 324
    goto/16 :goto_3

    .line 326
    :pswitch_d
    invoke-direct {p0, p1, v5, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 329
    move-result v6

    .line 330
    if-eqz v6, :cond_3

    .line 332
    and-int/2addr v4, v9

    .line 333
    int-to-long v6, v4

    .line 334
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/o2;->Y(Ljava/lang/Object;J)I

    .line 337
    move-result v4

    .line 338
    invoke-interface {p2, v5, v4}, Landroidx/datastore/preferences/protobuf/w4;->h(II)V

    .line 341
    goto/16 :goto_3

    .line 343
    :pswitch_e
    invoke-direct {p0, p1, v5, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 346
    move-result v6

    .line 347
    if-eqz v6, :cond_3

    .line 349
    and-int/2addr v4, v9

    .line 350
    int-to-long v6, v4

    .line 351
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/o2;->Z(Ljava/lang/Object;J)J

    .line 354
    move-result-wide v6

    .line 355
    invoke-interface {p2, v5, v6, v7}, Landroidx/datastore/preferences/protobuf/w4;->f(IJ)V

    .line 358
    goto/16 :goto_3

    .line 360
    :pswitch_f
    invoke-direct {p0, p1, v5, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 363
    move-result v6

    .line 364
    if-eqz v6, :cond_3

    .line 366
    and-int/2addr v4, v9

    .line 367
    int-to-long v6, v4

    .line 368
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/o2;->Z(Ljava/lang/Object;J)J

    .line 371
    move-result-wide v6

    .line 372
    invoke-interface {p2, v5, v6, v7}, Landroidx/datastore/preferences/protobuf/w4;->F(IJ)V

    .line 375
    goto/16 :goto_3

    .line 377
    :pswitch_10
    invoke-direct {p0, p1, v5, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 380
    move-result v6

    .line 381
    if-eqz v6, :cond_3

    .line 383
    and-int/2addr v4, v9

    .line 384
    int-to-long v6, v4

    .line 385
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/o2;->X(Ljava/lang/Object;J)F

    .line 388
    move-result v4

    .line 389
    invoke-interface {p2, v5, v4}, Landroidx/datastore/preferences/protobuf/w4;->J(IF)V

    .line 392
    goto/16 :goto_3

    .line 394
    :pswitch_11
    invoke-direct {p0, p1, v5, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 397
    move-result v6

    .line 398
    if-eqz v6, :cond_3

    .line 400
    and-int/2addr v4, v9

    .line 401
    int-to-long v6, v4

    .line 402
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/o2;->W(Ljava/lang/Object;J)D

    .line 405
    move-result-wide v6

    .line 406
    invoke-interface {p2, v5, v6, v7}, Landroidx/datastore/preferences/protobuf/w4;->B(ID)V

    .line 409
    goto/16 :goto_3

    .line 411
    :pswitch_12
    and-int/2addr v4, v9

    .line 412
    int-to-long v6, v4

    .line 413
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 416
    move-result-object v4

    .line 417
    invoke-direct {p0, p2, v5, v4, v3}, Landroidx/datastore/preferences/protobuf/o2;->w0(Landroidx/datastore/preferences/protobuf/w4;ILjava/lang/Object;I)V

    .line 420
    goto/16 :goto_3

    .line 422
    :pswitch_13
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 424
    aget v5, v5, v3

    .line 426
    and-int/2addr v4, v9

    .line 427
    int-to-long v6, v4

    .line 428
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 431
    move-result-object v4

    .line 432
    check-cast v4, Ljava/util/List;

    .line 434
    invoke-direct {p0, v3}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 437
    move-result-object v6

    .line 438
    invoke-static {v5, v4, p2, v6}, Landroidx/datastore/preferences/protobuf/p3;->i0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Landroidx/datastore/preferences/protobuf/n3;)V

    .line 441
    goto/16 :goto_3

    .line 443
    :pswitch_14
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 445
    aget v5, v5, v3

    .line 447
    and-int/2addr v4, v9

    .line 448
    int-to-long v6, v4

    .line 449
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 452
    move-result-object v4

    .line 453
    check-cast v4, Ljava/util/List;

    .line 455
    invoke-static {v5, v4, p2, v8}, Landroidx/datastore/preferences/protobuf/p3;->y0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 458
    goto/16 :goto_3

    .line 460
    :pswitch_15
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 462
    aget v5, v5, v3

    .line 464
    and-int/2addr v4, v9

    .line 465
    int-to-long v6, v4

    .line 466
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 469
    move-result-object v4

    .line 470
    check-cast v4, Ljava/util/List;

    .line 472
    invoke-static {v5, v4, p2, v8}, Landroidx/datastore/preferences/protobuf/p3;->w0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 475
    goto/16 :goto_3

    .line 477
    :pswitch_16
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 479
    aget v5, v5, v3

    .line 481
    and-int/2addr v4, v9

    .line 482
    int-to-long v6, v4

    .line 483
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 486
    move-result-object v4

    .line 487
    check-cast v4, Ljava/util/List;

    .line 489
    invoke-static {v5, v4, p2, v8}, Landroidx/datastore/preferences/protobuf/p3;->u0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 492
    goto/16 :goto_3

    .line 494
    :pswitch_17
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 496
    aget v5, v5, v3

    .line 498
    and-int/2addr v4, v9

    .line 499
    int-to-long v6, v4

    .line 500
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 503
    move-result-object v4

    .line 504
    check-cast v4, Ljava/util/List;

    .line 506
    invoke-static {v5, v4, p2, v8}, Landroidx/datastore/preferences/protobuf/p3;->s0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 509
    goto/16 :goto_3

    .line 511
    :pswitch_18
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 513
    aget v5, v5, v3

    .line 515
    and-int/2addr v4, v9

    .line 516
    int-to-long v6, v4

    .line 517
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 520
    move-result-object v4

    .line 521
    check-cast v4, Ljava/util/List;

    .line 523
    invoke-static {v5, v4, p2, v8}, Landroidx/datastore/preferences/protobuf/p3;->a0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 526
    goto/16 :goto_3

    .line 528
    :pswitch_19
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 530
    aget v5, v5, v3

    .line 532
    and-int/2addr v4, v9

    .line 533
    int-to-long v6, v4

    .line 534
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 537
    move-result-object v4

    .line 538
    check-cast v4, Ljava/util/List;

    .line 540
    invoke-static {v5, v4, p2, v8}, Landroidx/datastore/preferences/protobuf/p3;->D0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 543
    goto/16 :goto_3

    .line 545
    :pswitch_1a
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 547
    aget v5, v5, v3

    .line 549
    and-int/2addr v4, v9

    .line 550
    int-to-long v6, v4

    .line 551
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 554
    move-result-object v4

    .line 555
    check-cast v4, Ljava/util/List;

    .line 557
    invoke-static {v5, v4, p2, v8}, Landroidx/datastore/preferences/protobuf/p3;->U(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 560
    goto/16 :goto_3

    .line 562
    :pswitch_1b
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 564
    aget v5, v5, v3

    .line 566
    and-int/2addr v4, v9

    .line 567
    int-to-long v6, v4

    .line 568
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 571
    move-result-object v4

    .line 572
    check-cast v4, Ljava/util/List;

    .line 574
    invoke-static {v5, v4, p2, v8}, Landroidx/datastore/preferences/protobuf/p3;->c0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 577
    goto/16 :goto_3

    .line 579
    :pswitch_1c
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 581
    aget v5, v5, v3

    .line 583
    and-int/2addr v4, v9

    .line 584
    int-to-long v6, v4

    .line 585
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 588
    move-result-object v4

    .line 589
    check-cast v4, Ljava/util/List;

    .line 591
    invoke-static {v5, v4, p2, v8}, Landroidx/datastore/preferences/protobuf/p3;->e0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 594
    goto/16 :goto_3

    .line 596
    :pswitch_1d
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 598
    aget v5, v5, v3

    .line 600
    and-int/2addr v4, v9

    .line 601
    int-to-long v6, v4

    .line 602
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 605
    move-result-object v4

    .line 606
    check-cast v4, Ljava/util/List;

    .line 608
    invoke-static {v5, v4, p2, v8}, Landroidx/datastore/preferences/protobuf/p3;->k0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 611
    goto/16 :goto_3

    .line 613
    :pswitch_1e
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 615
    aget v5, v5, v3

    .line 617
    and-int/2addr v4, v9

    .line 618
    int-to-long v6, v4

    .line 619
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 622
    move-result-object v4

    .line 623
    check-cast v4, Ljava/util/List;

    .line 625
    invoke-static {v5, v4, p2, v8}, Landroidx/datastore/preferences/protobuf/p3;->F0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 628
    goto/16 :goto_3

    .line 630
    :pswitch_1f
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 632
    aget v5, v5, v3

    .line 634
    and-int/2addr v4, v9

    .line 635
    int-to-long v6, v4

    .line 636
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 639
    move-result-object v4

    .line 640
    check-cast v4, Ljava/util/List;

    .line 642
    invoke-static {v5, v4, p2, v8}, Landroidx/datastore/preferences/protobuf/p3;->m0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 645
    goto/16 :goto_3

    .line 647
    :pswitch_20
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 649
    aget v5, v5, v3

    .line 651
    and-int/2addr v4, v9

    .line 652
    int-to-long v6, v4

    .line 653
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 656
    move-result-object v4

    .line 657
    check-cast v4, Ljava/util/List;

    .line 659
    invoke-static {v5, v4, p2, v8}, Landroidx/datastore/preferences/protobuf/p3;->g0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 662
    goto/16 :goto_3

    .line 664
    :pswitch_21
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 666
    aget v5, v5, v3

    .line 668
    and-int/2addr v4, v9

    .line 669
    int-to-long v6, v4

    .line 670
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 673
    move-result-object v4

    .line 674
    check-cast v4, Ljava/util/List;

    .line 676
    invoke-static {v5, v4, p2, v8}, Landroidx/datastore/preferences/protobuf/p3;->Y(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 679
    goto/16 :goto_3

    .line 681
    :pswitch_22
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 683
    aget v5, v5, v3

    .line 685
    and-int/2addr v4, v9

    .line 686
    int-to-long v8, v4

    .line 687
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 690
    move-result-object v4

    .line 691
    check-cast v4, Ljava/util/List;

    .line 693
    invoke-static {v5, v4, p2, v7}, Landroidx/datastore/preferences/protobuf/p3;->y0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 696
    goto/16 :goto_3

    .line 698
    :pswitch_23
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 700
    aget v5, v5, v3

    .line 702
    and-int/2addr v4, v9

    .line 703
    int-to-long v8, v4

    .line 704
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 707
    move-result-object v4

    .line 708
    check-cast v4, Ljava/util/List;

    .line 710
    invoke-static {v5, v4, p2, v7}, Landroidx/datastore/preferences/protobuf/p3;->w0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 713
    goto/16 :goto_3

    .line 715
    :pswitch_24
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 717
    aget v5, v5, v3

    .line 719
    and-int/2addr v4, v9

    .line 720
    int-to-long v8, v4

    .line 721
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 724
    move-result-object v4

    .line 725
    check-cast v4, Ljava/util/List;

    .line 727
    invoke-static {v5, v4, p2, v7}, Landroidx/datastore/preferences/protobuf/p3;->u0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 730
    goto/16 :goto_3

    .line 732
    :pswitch_25
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 734
    aget v5, v5, v3

    .line 736
    and-int/2addr v4, v9

    .line 737
    int-to-long v8, v4

    .line 738
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 741
    move-result-object v4

    .line 742
    check-cast v4, Ljava/util/List;

    .line 744
    invoke-static {v5, v4, p2, v7}, Landroidx/datastore/preferences/protobuf/p3;->s0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 747
    goto/16 :goto_3

    .line 749
    :pswitch_26
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 751
    aget v5, v5, v3

    .line 753
    and-int/2addr v4, v9

    .line 754
    int-to-long v8, v4

    .line 755
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 758
    move-result-object v4

    .line 759
    check-cast v4, Ljava/util/List;

    .line 761
    invoke-static {v5, v4, p2, v7}, Landroidx/datastore/preferences/protobuf/p3;->a0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 764
    goto/16 :goto_3

    .line 766
    :pswitch_27
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 768
    aget v5, v5, v3

    .line 770
    and-int/2addr v4, v9

    .line 771
    int-to-long v8, v4

    .line 772
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 775
    move-result-object v4

    .line 776
    check-cast v4, Ljava/util/List;

    .line 778
    invoke-static {v5, v4, p2, v7}, Landroidx/datastore/preferences/protobuf/p3;->D0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 781
    goto/16 :goto_3

    .line 783
    :pswitch_28
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 785
    aget v5, v5, v3

    .line 787
    and-int/2addr v4, v9

    .line 788
    int-to-long v6, v4

    .line 789
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 792
    move-result-object v4

    .line 793
    check-cast v4, Ljava/util/List;

    .line 795
    invoke-static {v5, v4, p2}, Landroidx/datastore/preferences/protobuf/p3;->W(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;)V

    .line 798
    goto/16 :goto_3

    .line 800
    :pswitch_29
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 802
    aget v5, v5, v3

    .line 804
    and-int/2addr v4, v9

    .line 805
    int-to-long v6, v4

    .line 806
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 809
    move-result-object v4

    .line 810
    check-cast v4, Ljava/util/List;

    .line 812
    invoke-direct {p0, v3}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 815
    move-result-object v6

    .line 816
    invoke-static {v5, v4, p2, v6}, Landroidx/datastore/preferences/protobuf/p3;->q0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Landroidx/datastore/preferences/protobuf/n3;)V

    .line 819
    goto/16 :goto_3

    .line 821
    :pswitch_2a
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 823
    aget v5, v5, v3

    .line 825
    and-int/2addr v4, v9

    .line 826
    int-to-long v6, v4

    .line 827
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 830
    move-result-object v4

    .line 831
    check-cast v4, Ljava/util/List;

    .line 833
    invoke-static {v5, v4, p2}, Landroidx/datastore/preferences/protobuf/p3;->B0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;)V

    .line 836
    goto/16 :goto_3

    .line 838
    :pswitch_2b
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 840
    aget v5, v5, v3

    .line 842
    and-int/2addr v4, v9

    .line 843
    int-to-long v8, v4

    .line 844
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 847
    move-result-object v4

    .line 848
    check-cast v4, Ljava/util/List;

    .line 850
    invoke-static {v5, v4, p2, v7}, Landroidx/datastore/preferences/protobuf/p3;->U(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 853
    goto/16 :goto_3

    .line 855
    :pswitch_2c
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 857
    aget v5, v5, v3

    .line 859
    and-int/2addr v4, v9

    .line 860
    int-to-long v8, v4

    .line 861
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 864
    move-result-object v4

    .line 865
    check-cast v4, Ljava/util/List;

    .line 867
    invoke-static {v5, v4, p2, v7}, Landroidx/datastore/preferences/protobuf/p3;->c0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 870
    goto/16 :goto_3

    .line 872
    :pswitch_2d
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 874
    aget v5, v5, v3

    .line 876
    and-int/2addr v4, v9

    .line 877
    int-to-long v8, v4

    .line 878
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 881
    move-result-object v4

    .line 882
    check-cast v4, Ljava/util/List;

    .line 884
    invoke-static {v5, v4, p2, v7}, Landroidx/datastore/preferences/protobuf/p3;->e0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 887
    goto/16 :goto_3

    .line 889
    :pswitch_2e
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 891
    aget v5, v5, v3

    .line 893
    and-int/2addr v4, v9

    .line 894
    int-to-long v8, v4

    .line 895
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 898
    move-result-object v4

    .line 899
    check-cast v4, Ljava/util/List;

    .line 901
    invoke-static {v5, v4, p2, v7}, Landroidx/datastore/preferences/protobuf/p3;->k0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 904
    goto/16 :goto_3

    .line 906
    :pswitch_2f
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 908
    aget v5, v5, v3

    .line 910
    and-int/2addr v4, v9

    .line 911
    int-to-long v8, v4

    .line 912
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 915
    move-result-object v4

    .line 916
    check-cast v4, Ljava/util/List;

    .line 918
    invoke-static {v5, v4, p2, v7}, Landroidx/datastore/preferences/protobuf/p3;->F0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 921
    goto/16 :goto_3

    .line 923
    :pswitch_30
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 925
    aget v5, v5, v3

    .line 927
    and-int/2addr v4, v9

    .line 928
    int-to-long v8, v4

    .line 929
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 932
    move-result-object v4

    .line 933
    check-cast v4, Ljava/util/List;

    .line 935
    invoke-static {v5, v4, p2, v7}, Landroidx/datastore/preferences/protobuf/p3;->m0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 938
    goto/16 :goto_3

    .line 940
    :pswitch_31
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 942
    aget v5, v5, v3

    .line 944
    and-int/2addr v4, v9

    .line 945
    int-to-long v8, v4

    .line 946
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 949
    move-result-object v4

    .line 950
    check-cast v4, Ljava/util/List;

    .line 952
    invoke-static {v5, v4, p2, v7}, Landroidx/datastore/preferences/protobuf/p3;->g0(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 955
    goto/16 :goto_3

    .line 957
    :pswitch_32
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 959
    aget v5, v5, v3

    .line 961
    and-int/2addr v4, v9

    .line 962
    int-to-long v8, v4

    .line 963
    invoke-static {p1, v8, v9}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 966
    move-result-object v4

    .line 967
    check-cast v4, Ljava/util/List;

    .line 969
    invoke-static {v5, v4, p2, v7}, Landroidx/datastore/preferences/protobuf/p3;->Y(ILjava/util/List;Landroidx/datastore/preferences/protobuf/w4;Z)V

    .line 972
    goto/16 :goto_3

    .line 974
    :pswitch_33
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 977
    move-result v6

    .line 978
    if-eqz v6, :cond_3

    .line 980
    and-int/2addr v4, v9

    .line 981
    int-to-long v6, v4

    .line 982
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 985
    move-result-object v4

    .line 986
    invoke-direct {p0, v3}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 989
    move-result-object v6

    .line 990
    invoke-interface {p2, v5, v4, v6}, Landroidx/datastore/preferences/protobuf/w4;->R(ILjava/lang/Object;Landroidx/datastore/preferences/protobuf/n3;)V

    .line 993
    goto/16 :goto_3

    .line 995
    :pswitch_34
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 998
    move-result v6

    .line 999
    if-eqz v6, :cond_3

    .line 1001
    and-int/2addr v4, v9

    .line 1002
    int-to-long v6, v4

    .line 1003
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 1006
    move-result-wide v6

    .line 1007
    invoke-interface {p2, v5, v6, v7}, Landroidx/datastore/preferences/protobuf/w4;->k(IJ)V

    .line 1010
    goto/16 :goto_3

    .line 1012
    :pswitch_35
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1015
    move-result v6

    .line 1016
    if-eqz v6, :cond_3

    .line 1018
    and-int/2addr v4, v9

    .line 1019
    int-to-long v6, v4

    .line 1020
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 1023
    move-result v4

    .line 1024
    invoke-interface {p2, v5, v4}, Landroidx/datastore/preferences/protobuf/w4;->M(II)V

    .line 1027
    goto/16 :goto_3

    .line 1029
    :pswitch_36
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1032
    move-result v6

    .line 1033
    if-eqz v6, :cond_3

    .line 1035
    and-int/2addr v4, v9

    .line 1036
    int-to-long v6, v4

    .line 1037
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 1040
    move-result-wide v6

    .line 1041
    invoke-interface {p2, v5, v6, v7}, Landroidx/datastore/preferences/protobuf/w4;->y(IJ)V

    .line 1044
    goto/16 :goto_3

    .line 1046
    :pswitch_37
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1049
    move-result v6

    .line 1050
    if-eqz v6, :cond_3

    .line 1052
    and-int/2addr v4, v9

    .line 1053
    int-to-long v6, v4

    .line 1054
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 1057
    move-result v4

    .line 1058
    invoke-interface {p2, v5, v4}, Landroidx/datastore/preferences/protobuf/w4;->q(II)V

    .line 1061
    goto/16 :goto_3

    .line 1063
    :pswitch_38
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1066
    move-result v6

    .line 1067
    if-eqz v6, :cond_3

    .line 1069
    and-int/2addr v4, v9

    .line 1070
    int-to-long v6, v4

    .line 1071
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 1074
    move-result v4

    .line 1075
    invoke-interface {p2, v5, v4}, Landroidx/datastore/preferences/protobuf/w4;->K(II)V

    .line 1078
    goto/16 :goto_3

    .line 1080
    :pswitch_39
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1083
    move-result v6

    .line 1084
    if-eqz v6, :cond_3

    .line 1086
    and-int/2addr v4, v9

    .line 1087
    int-to-long v6, v4

    .line 1088
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 1091
    move-result v4

    .line 1092
    invoke-interface {p2, v5, v4}, Landroidx/datastore/preferences/protobuf/w4;->l(II)V

    .line 1095
    goto/16 :goto_3

    .line 1097
    :pswitch_3a
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1100
    move-result v6

    .line 1101
    if-eqz v6, :cond_3

    .line 1103
    and-int/2addr v4, v9

    .line 1104
    int-to-long v6, v4

    .line 1105
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1108
    move-result-object v4

    .line 1109
    check-cast v4, Landroidx/datastore/preferences/protobuf/w;

    .line 1111
    invoke-interface {p2, v5, v4}, Landroidx/datastore/preferences/protobuf/w4;->N(ILandroidx/datastore/preferences/protobuf/w;)V

    .line 1114
    goto/16 :goto_3

    .line 1116
    :pswitch_3b
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1119
    move-result v6

    .line 1120
    if-eqz v6, :cond_3

    .line 1122
    and-int/2addr v4, v9

    .line 1123
    int-to-long v6, v4

    .line 1124
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1127
    move-result-object v4

    .line 1128
    invoke-direct {p0, v3}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 1131
    move-result-object v6

    .line 1132
    invoke-interface {p2, v5, v4, v6}, Landroidx/datastore/preferences/protobuf/w4;->O(ILjava/lang/Object;Landroidx/datastore/preferences/protobuf/n3;)V

    .line 1135
    goto/16 :goto_3

    .line 1137
    :pswitch_3c
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1140
    move-result v6

    .line 1141
    if-eqz v6, :cond_3

    .line 1143
    and-int/2addr v4, v9

    .line 1144
    int-to-long v6, v4

    .line 1145
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1148
    move-result-object v4

    .line 1149
    invoke-direct {p0, v5, v4, p2}, Landroidx/datastore/preferences/protobuf/o2;->x0(ILjava/lang/Object;Landroidx/datastore/preferences/protobuf/w4;)V

    .line 1152
    goto/16 :goto_3

    .line 1154
    :pswitch_3d
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1157
    move-result v6

    .line 1158
    if-eqz v6, :cond_3

    .line 1160
    and-int/2addr v4, v9

    .line 1161
    int-to-long v6, v4

    .line 1162
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->u(Ljava/lang/Object;J)Z

    .line 1165
    move-result v4

    .line 1166
    invoke-interface {p2, v5, v4}, Landroidx/datastore/preferences/protobuf/w4;->p(IZ)V

    .line 1169
    goto/16 :goto_3

    .line 1171
    :pswitch_3e
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1174
    move-result v6

    .line 1175
    if-eqz v6, :cond_3

    .line 1177
    and-int/2addr v4, v9

    .line 1178
    int-to-long v6, v4

    .line 1179
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 1182
    move-result v4

    .line 1183
    invoke-interface {p2, v5, v4}, Landroidx/datastore/preferences/protobuf/w4;->c(II)V

    .line 1186
    goto :goto_3

    .line 1187
    :pswitch_3f
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1190
    move-result v6

    .line 1191
    if-eqz v6, :cond_3

    .line 1193
    and-int/2addr v4, v9

    .line 1194
    int-to-long v6, v4

    .line 1195
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 1198
    move-result-wide v6

    .line 1199
    invoke-interface {p2, v5, v6, v7}, Landroidx/datastore/preferences/protobuf/w4;->n(IJ)V

    .line 1202
    goto :goto_3

    .line 1203
    :pswitch_40
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1206
    move-result v6

    .line 1207
    if-eqz v6, :cond_3

    .line 1209
    and-int/2addr v4, v9

    .line 1210
    int-to-long v6, v4

    .line 1211
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 1214
    move-result v4

    .line 1215
    invoke-interface {p2, v5, v4}, Landroidx/datastore/preferences/protobuf/w4;->h(II)V

    .line 1218
    goto :goto_3

    .line 1219
    :pswitch_41
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1222
    move-result v6

    .line 1223
    if-eqz v6, :cond_3

    .line 1225
    and-int/2addr v4, v9

    .line 1226
    int-to-long v6, v4

    .line 1227
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 1230
    move-result-wide v6

    .line 1231
    invoke-interface {p2, v5, v6, v7}, Landroidx/datastore/preferences/protobuf/w4;->f(IJ)V

    .line 1234
    goto :goto_3

    .line 1235
    :pswitch_42
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1238
    move-result v6

    .line 1239
    if-eqz v6, :cond_3

    .line 1241
    and-int/2addr v4, v9

    .line 1242
    int-to-long v6, v4

    .line 1243
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 1246
    move-result-wide v6

    .line 1247
    invoke-interface {p2, v5, v6, v7}, Landroidx/datastore/preferences/protobuf/w4;->F(IJ)V

    .line 1250
    goto :goto_3

    .line 1251
    :pswitch_43
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1254
    move-result v6

    .line 1255
    if-eqz v6, :cond_3

    .line 1257
    and-int/2addr v4, v9

    .line 1258
    int-to-long v6, v4

    .line 1259
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->F(Ljava/lang/Object;J)F

    .line 1262
    move-result v4

    .line 1263
    invoke-interface {p2, v5, v4}, Landroidx/datastore/preferences/protobuf/w4;->J(IF)V

    .line 1266
    goto :goto_3

    .line 1267
    :pswitch_44
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1270
    move-result v6

    .line 1271
    if-eqz v6, :cond_3

    .line 1273
    and-int/2addr v4, v9

    .line 1274
    int-to-long v6, v4

    .line 1275
    invoke-static {p1, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->D(Ljava/lang/Object;J)D

    .line 1278
    move-result-wide v6

    .line 1279
    invoke-interface {p2, v5, v6, v7}, Landroidx/datastore/preferences/protobuf/w4;->B(ID)V

    .line 1282
    :cond_3
    :goto_3
    add-int/lit8 v3, v3, -0x3

    .line 1284
    goto/16 :goto_1

    .line 1286
    :cond_4
    :goto_4
    if-eqz v2, :cond_6

    .line 1288
    iget-object p1, p0, Landroidx/datastore/preferences/protobuf/o2;->p:Landroidx/datastore/preferences/protobuf/t0;

    .line 1290
    invoke-virtual {p1, p2, v2}, Landroidx/datastore/preferences/protobuf/t0;->j(Landroidx/datastore/preferences/protobuf/w4;Ljava/util/Map$Entry;)V

    .line 1293
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 1296
    move-result p1

    .line 1297
    if-eqz p1, :cond_5

    .line 1299
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1302
    move-result-object p1

    .line 1303
    check-cast p1, Ljava/util/Map$Entry;

    .line 1305
    move-object v2, p1

    .line 1306
    goto :goto_4

    .line 1307
    :cond_5
    move-object v2, v1

    .line 1308
    goto :goto_4

    .line 1309
    :cond_6
    return-void

    .line 90
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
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

.method private w(Ljava/lang/Object;)I
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)I"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    sget-object v2, Landroidx/datastore/preferences/protobuf/o2;->z:Lsun/misc/Unsafe;

    .line 7
    const/4 v4, -0x1

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v6, 0x0

    .line 10
    const/4 v7, 0x0

    .line 11
    :goto_0
    iget-object v8, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 13
    array-length v8, v8

    .line 14
    if-ge v5, v8, :cond_15

    .line 16
    invoke-direct {v0, v5}, Landroidx/datastore/preferences/protobuf/o2;->s0(I)I

    .line 19
    move-result v8

    .line 20
    iget-object v9, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 22
    aget v9, v9, v5

    .line 24
    invoke-static {v8}, Landroidx/datastore/preferences/protobuf/o2;->r0(I)I

    .line 27
    move-result v10

    .line 28
    const/16 v11, 0x11

    .line 30
    const/4 v12, 0x1

    .line 31
    const v13, 0xfffff

    .line 34
    if-gt v10, v11, :cond_0

    .line 36
    iget-object v11, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 38
    add-int/lit8 v14, v5, 0x2

    .line 40
    aget v11, v11, v14

    .line 42
    and-int v14, v11, v13

    .line 44
    ushr-int/lit8 v15, v11, 0x14

    .line 46
    shl-int v15, v12, v15

    .line 48
    move/from16 v16, v13

    .line 50
    if-eq v14, v4, :cond_2

    .line 52
    int-to-long v12, v14

    .line 53
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 56
    move-result v7

    .line 57
    move v4, v14

    .line 58
    goto :goto_2

    .line 59
    :cond_0
    move/from16 v16, v13

    .line 61
    iget-boolean v11, v0, Landroidx/datastore/preferences/protobuf/o2;->i:Z

    .line 63
    if-eqz v11, :cond_1

    .line 65
    sget-object v11, Landroidx/datastore/preferences/protobuf/d1;->DOUBLE_LIST_PACKED:Landroidx/datastore/preferences/protobuf/d1;

    .line 67
    invoke-virtual {v11}, Landroidx/datastore/preferences/protobuf/d1;->id()I

    .line 70
    move-result v11

    .line 71
    if-lt v10, v11, :cond_1

    .line 73
    sget-object v11, Landroidx/datastore/preferences/protobuf/d1;->SINT64_LIST_PACKED:Landroidx/datastore/preferences/protobuf/d1;

    .line 75
    invoke-virtual {v11}, Landroidx/datastore/preferences/protobuf/d1;->id()I

    .line 78
    move-result v11

    .line 79
    if-gt v10, v11, :cond_1

    .line 81
    iget-object v11, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 83
    add-int/lit8 v12, v5, 0x2

    .line 85
    aget v11, v11, v12

    .line 87
    and-int v11, v11, v16

    .line 89
    :goto_1
    const/4 v15, 0x0

    .line 90
    goto :goto_2

    .line 91
    :cond_1
    const/4 v11, 0x0

    .line 92
    goto :goto_1

    .line 93
    :cond_2
    :goto_2
    and-int v8, v8, v16

    .line 95
    int-to-long v12, v8

    .line 96
    move v14, v4

    .line 97
    const/4 v8, 0x0

    .line 98
    const-wide/16 v3, 0x0

    .line 100
    packed-switch v10, :pswitch_data_0

    .line 103
    goto :goto_4

    .line 104
    :pswitch_0
    invoke-direct {v0, v1, v9, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 107
    move-result v3

    .line 108
    if-eqz v3, :cond_3

    .line 110
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 113
    move-result-object v3

    .line 114
    check-cast v3, Landroidx/datastore/preferences/protobuf/i2;

    .line 116
    invoke-direct {v0, v5}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 119
    move-result-object v4

    .line 120
    invoke-static {v9, v3, v4}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->t0(ILandroidx/datastore/preferences/protobuf/i2;Landroidx/datastore/preferences/protobuf/n3;)I

    .line 123
    move-result v3

    .line 124
    :goto_3
    add-int/2addr v6, v3

    .line 125
    :cond_3
    :goto_4
    const/4 v10, 0x0

    .line 126
    goto/16 :goto_9

    .line 128
    :pswitch_1
    invoke-direct {v0, v1, v9, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 131
    move-result v3

    .line 132
    if-eqz v3, :cond_3

    .line 134
    invoke-static {v1, v12, v13}, Landroidx/datastore/preferences/protobuf/o2;->Z(Ljava/lang/Object;J)J

    .line 137
    move-result-wide v3

    .line 138
    invoke-static {v9, v3, v4}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->T0(IJ)I

    .line 141
    move-result v3

    .line 142
    :goto_5
    add-int/2addr v6, v3

    .line 143
    goto :goto_4

    .line 144
    :pswitch_2
    invoke-direct {v0, v1, v9, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 147
    move-result v3

    .line 148
    if-eqz v3, :cond_3

    .line 150
    invoke-static {v1, v12, v13}, Landroidx/datastore/preferences/protobuf/o2;->Y(Ljava/lang/Object;J)I

    .line 153
    move-result v3

    .line 154
    invoke-static {v9, v3}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->R0(II)I

    .line 157
    move-result v3

    .line 158
    goto :goto_5

    .line 159
    :pswitch_3
    invoke-direct {v0, v1, v9, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 162
    move-result v8

    .line 163
    if-eqz v8, :cond_3

    .line 165
    invoke-static {v9, v3, v4}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->P0(IJ)I

    .line 168
    move-result v3

    .line 169
    goto :goto_5

    .line 170
    :pswitch_4
    invoke-direct {v0, v1, v9, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 173
    move-result v3

    .line 174
    if-eqz v3, :cond_3

    .line 176
    const/4 v8, 0x0

    .line 177
    invoke-static {v9, v8}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->N0(II)I

    .line 180
    move-result v3

    .line 181
    goto :goto_5

    .line 182
    :pswitch_5
    invoke-direct {v0, v1, v9, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 185
    move-result v3

    .line 186
    if-eqz v3, :cond_3

    .line 188
    invoke-static {v1, v12, v13}, Landroidx/datastore/preferences/protobuf/o2;->Y(Ljava/lang/Object;J)I

    .line 191
    move-result v3

    .line 192
    invoke-static {v9, v3}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->k0(II)I

    .line 195
    move-result v3

    .line 196
    goto :goto_5

    .line 197
    :pswitch_6
    invoke-direct {v0, v1, v9, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 200
    move-result v3

    .line 201
    if-eqz v3, :cond_3

    .line 203
    invoke-static {v1, v12, v13}, Landroidx/datastore/preferences/protobuf/o2;->Y(Ljava/lang/Object;J)I

    .line 206
    move-result v3

    .line 207
    invoke-static {v9, v3}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->Y0(II)I

    .line 210
    move-result v3

    .line 211
    goto :goto_5

    .line 212
    :pswitch_7
    invoke-direct {v0, v1, v9, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 215
    move-result v3

    .line 216
    if-eqz v3, :cond_3

    .line 218
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 221
    move-result-object v3

    .line 222
    check-cast v3, Landroidx/datastore/preferences/protobuf/w;

    .line 224
    invoke-static {v9, v3}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->g0(ILandroidx/datastore/preferences/protobuf/w;)I

    .line 227
    move-result v3

    .line 228
    goto :goto_5

    .line 229
    :pswitch_8
    invoke-direct {v0, v1, v9, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 232
    move-result v3

    .line 233
    if-eqz v3, :cond_3

    .line 235
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 238
    move-result-object v3

    .line 239
    invoke-direct {v0, v5}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 242
    move-result-object v4

    .line 243
    invoke-static {v9, v3, v4}, Landroidx/datastore/preferences/protobuf/p3;->p(ILjava/lang/Object;Landroidx/datastore/preferences/protobuf/n3;)I

    .line 246
    move-result v3

    .line 247
    goto :goto_3

    .line 248
    :pswitch_9
    invoke-direct {v0, v1, v9, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 251
    move-result v3

    .line 252
    if-eqz v3, :cond_3

    .line 254
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 257
    move-result-object v3

    .line 258
    instance-of v4, v3, Landroidx/datastore/preferences/protobuf/w;

    .line 260
    if-eqz v4, :cond_4

    .line 262
    check-cast v3, Landroidx/datastore/preferences/protobuf/w;

    .line 264
    invoke-static {v9, v3}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->g0(ILandroidx/datastore/preferences/protobuf/w;)I

    .line 267
    move-result v3

    .line 268
    :goto_6
    add-int/2addr v3, v6

    .line 269
    move v6, v3

    .line 270
    goto/16 :goto_4

    .line 272
    :cond_4
    check-cast v3, Ljava/lang/String;

    .line 274
    invoke-static {v9, v3}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->V0(ILjava/lang/String;)I

    .line 277
    move-result v3

    .line 278
    goto :goto_6

    .line 279
    :pswitch_a
    invoke-direct {v0, v1, v9, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 282
    move-result v3

    .line 283
    if-eqz v3, :cond_3

    .line 285
    const/4 v3, 0x1

    .line 286
    invoke-static {v9, v3}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->a0(IZ)I

    .line 289
    move-result v3

    .line 290
    goto/16 :goto_5

    .line 292
    :pswitch_b
    invoke-direct {v0, v1, v9, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 295
    move-result v3

    .line 296
    if-eqz v3, :cond_3

    .line 298
    const/4 v8, 0x0

    .line 299
    invoke-static {v9, v8}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->m0(II)I

    .line 302
    move-result v3

    .line 303
    goto/16 :goto_5

    .line 305
    :pswitch_c
    invoke-direct {v0, v1, v9, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 308
    move-result v8

    .line 309
    if-eqz v8, :cond_3

    .line 311
    invoke-static {v9, v3, v4}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->o0(IJ)I

    .line 314
    move-result v3

    .line 315
    goto/16 :goto_5

    .line 317
    :pswitch_d
    invoke-direct {v0, v1, v9, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 320
    move-result v3

    .line 321
    if-eqz v3, :cond_3

    .line 323
    invoke-static {v1, v12, v13}, Landroidx/datastore/preferences/protobuf/o2;->Y(Ljava/lang/Object;J)I

    .line 326
    move-result v3

    .line 327
    invoke-static {v9, v3}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->w0(II)I

    .line 330
    move-result v3

    .line 331
    goto/16 :goto_5

    .line 333
    :pswitch_e
    invoke-direct {v0, v1, v9, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 336
    move-result v3

    .line 337
    if-eqz v3, :cond_3

    .line 339
    invoke-static {v1, v12, v13}, Landroidx/datastore/preferences/protobuf/o2;->Z(Ljava/lang/Object;J)J

    .line 342
    move-result-wide v3

    .line 343
    invoke-static {v9, v3, v4}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->a1(IJ)I

    .line 346
    move-result v3

    .line 347
    goto/16 :goto_5

    .line 349
    :pswitch_f
    invoke-direct {v0, v1, v9, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 352
    move-result v3

    .line 353
    if-eqz v3, :cond_3

    .line 355
    invoke-static {v1, v12, v13}, Landroidx/datastore/preferences/protobuf/o2;->Z(Ljava/lang/Object;J)J

    .line 358
    move-result-wide v3

    .line 359
    invoke-static {v9, v3, v4}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->y0(IJ)I

    .line 362
    move-result v3

    .line 363
    goto/16 :goto_5

    .line 365
    :pswitch_10
    invoke-direct {v0, v1, v9, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 368
    move-result v3

    .line 369
    if-eqz v3, :cond_3

    .line 371
    invoke-static {v9, v8}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->q0(IF)I

    .line 374
    move-result v3

    .line 375
    goto/16 :goto_5

    .line 377
    :pswitch_11
    invoke-direct {v0, v1, v9, v5}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 380
    move-result v3

    .line 381
    if-eqz v3, :cond_3

    .line 383
    const-wide/16 v3, 0x0

    .line 385
    invoke-static {v9, v3, v4}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->i0(ID)I

    .line 388
    move-result v3

    .line 389
    goto/16 :goto_5

    .line 391
    :pswitch_12
    iget-object v3, v0, Landroidx/datastore/preferences/protobuf/o2;->q:Landroidx/datastore/preferences/protobuf/d2;

    .line 393
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 396
    move-result-object v4

    .line 397
    invoke-direct {v0, v5}, Landroidx/datastore/preferences/protobuf/o2;->s(I)Ljava/lang/Object;

    .line 400
    move-result-object v8

    .line 401
    invoke-interface {v3, v9, v4, v8}, Landroidx/datastore/preferences/protobuf/d2;->d(ILjava/lang/Object;Ljava/lang/Object;)I

    .line 404
    move-result v3

    .line 405
    goto/16 :goto_3

    .line 407
    :pswitch_13
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 410
    move-result-object v3

    .line 411
    check-cast v3, Ljava/util/List;

    .line 413
    invoke-direct {v0, v5}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 416
    move-result-object v4

    .line 417
    invoke-static {v9, v3, v4}, Landroidx/datastore/preferences/protobuf/p3;->k(ILjava/util/List;Landroidx/datastore/preferences/protobuf/n3;)I

    .line 420
    move-result v3

    .line 421
    goto/16 :goto_3

    .line 423
    :pswitch_14
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 426
    move-result-object v3

    .line 427
    check-cast v3, Ljava/util/List;

    .line 429
    invoke-static {v3}, Landroidx/datastore/preferences/protobuf/p3;->v(Ljava/util/List;)I

    .line 432
    move-result v3

    .line 433
    if-lez v3, :cond_3

    .line 435
    iget-boolean v4, v0, Landroidx/datastore/preferences/protobuf/o2;->i:Z

    .line 437
    if-eqz v4, :cond_5

    .line 439
    int-to-long v10, v11

    .line 440
    invoke-virtual {v2, v1, v10, v11, v3}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 443
    :cond_5
    invoke-static {v9}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->X0(I)I

    .line 446
    move-result v4

    .line 447
    invoke-static {v3, v4, v3, v6}, Landroidx/datastore/preferences/protobuf/l2;->a(IIII)I

    .line 450
    move-result v6

    .line 451
    goto/16 :goto_4

    .line 453
    :pswitch_15
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 456
    move-result-object v3

    .line 457
    check-cast v3, Ljava/util/List;

    .line 459
    invoke-static {v3}, Landroidx/datastore/preferences/protobuf/p3;->t(Ljava/util/List;)I

    .line 462
    move-result v3

    .line 463
    if-lez v3, :cond_3

    .line 465
    iget-boolean v4, v0, Landroidx/datastore/preferences/protobuf/o2;->i:Z

    .line 467
    if-eqz v4, :cond_6

    .line 469
    int-to-long v10, v11

    .line 470
    invoke-virtual {v2, v1, v10, v11, v3}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 473
    :cond_6
    invoke-static {v9}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->X0(I)I

    .line 476
    move-result v4

    .line 477
    invoke-static {v3, v4, v3, v6}, Landroidx/datastore/preferences/protobuf/l2;->a(IIII)I

    .line 480
    move-result v6

    .line 481
    goto/16 :goto_4

    .line 483
    :pswitch_16
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 486
    move-result-object v3

    .line 487
    check-cast v3, Ljava/util/List;

    .line 489
    invoke-static {v3}, Landroidx/datastore/preferences/protobuf/p3;->i(Ljava/util/List;)I

    .line 492
    move-result v3

    .line 493
    if-lez v3, :cond_3

    .line 495
    iget-boolean v4, v0, Landroidx/datastore/preferences/protobuf/o2;->i:Z

    .line 497
    if-eqz v4, :cond_7

    .line 499
    int-to-long v10, v11

    .line 500
    invoke-virtual {v2, v1, v10, v11, v3}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 503
    :cond_7
    invoke-static {v9}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->X0(I)I

    .line 506
    move-result v4

    .line 507
    invoke-static {v3, v4, v3, v6}, Landroidx/datastore/preferences/protobuf/l2;->a(IIII)I

    .line 510
    move-result v6

    .line 511
    goto/16 :goto_4

    .line 513
    :pswitch_17
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 516
    move-result-object v3

    .line 517
    check-cast v3, Ljava/util/List;

    .line 519
    invoke-static {v3}, Landroidx/datastore/preferences/protobuf/p3;->g(Ljava/util/List;)I

    .line 522
    move-result v3

    .line 523
    if-lez v3, :cond_3

    .line 525
    iget-boolean v4, v0, Landroidx/datastore/preferences/protobuf/o2;->i:Z

    .line 527
    if-eqz v4, :cond_8

    .line 529
    int-to-long v10, v11

    .line 530
    invoke-virtual {v2, v1, v10, v11, v3}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 533
    :cond_8
    invoke-static {v9}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->X0(I)I

    .line 536
    move-result v4

    .line 537
    invoke-static {v3, v4, v3, v6}, Landroidx/datastore/preferences/protobuf/l2;->a(IIII)I

    .line 540
    move-result v6

    .line 541
    goto/16 :goto_4

    .line 543
    :pswitch_18
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 546
    move-result-object v3

    .line 547
    check-cast v3, Ljava/util/List;

    .line 549
    invoke-static {v3}, Landroidx/datastore/preferences/protobuf/p3;->e(Ljava/util/List;)I

    .line 552
    move-result v3

    .line 553
    if-lez v3, :cond_3

    .line 555
    iget-boolean v4, v0, Landroidx/datastore/preferences/protobuf/o2;->i:Z

    .line 557
    if-eqz v4, :cond_9

    .line 559
    int-to-long v10, v11

    .line 560
    invoke-virtual {v2, v1, v10, v11, v3}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 563
    :cond_9
    invoke-static {v9}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->X0(I)I

    .line 566
    move-result v4

    .line 567
    invoke-static {v3, v4, v3, v6}, Landroidx/datastore/preferences/protobuf/l2;->a(IIII)I

    .line 570
    move-result v6

    .line 571
    goto/16 :goto_4

    .line 573
    :pswitch_19
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 576
    move-result-object v3

    .line 577
    check-cast v3, Ljava/util/List;

    .line 579
    invoke-static {v3}, Landroidx/datastore/preferences/protobuf/p3;->y(Ljava/util/List;)I

    .line 582
    move-result v3

    .line 583
    if-lez v3, :cond_3

    .line 585
    iget-boolean v4, v0, Landroidx/datastore/preferences/protobuf/o2;->i:Z

    .line 587
    if-eqz v4, :cond_a

    .line 589
    int-to-long v10, v11

    .line 590
    invoke-virtual {v2, v1, v10, v11, v3}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 593
    :cond_a
    invoke-static {v9}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->X0(I)I

    .line 596
    move-result v4

    .line 597
    invoke-static {v3, v4, v3, v6}, Landroidx/datastore/preferences/protobuf/l2;->a(IIII)I

    .line 600
    move-result v6

    .line 601
    goto/16 :goto_4

    .line 603
    :pswitch_1a
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 606
    move-result-object v3

    .line 607
    check-cast v3, Ljava/util/List;

    .line 609
    invoke-static {v3}, Landroidx/datastore/preferences/protobuf/p3;->b(Ljava/util/List;)I

    .line 612
    move-result v3

    .line 613
    if-lez v3, :cond_3

    .line 615
    iget-boolean v4, v0, Landroidx/datastore/preferences/protobuf/o2;->i:Z

    .line 617
    if-eqz v4, :cond_b

    .line 619
    int-to-long v10, v11

    .line 620
    invoke-virtual {v2, v1, v10, v11, v3}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 623
    :cond_b
    invoke-static {v9}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->X0(I)I

    .line 626
    move-result v4

    .line 627
    invoke-static {v3, v4, v3, v6}, Landroidx/datastore/preferences/protobuf/l2;->a(IIII)I

    .line 630
    move-result v6

    .line 631
    goto/16 :goto_4

    .line 633
    :pswitch_1b
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 636
    move-result-object v3

    .line 637
    check-cast v3, Ljava/util/List;

    .line 639
    invoke-static {v3}, Landroidx/datastore/preferences/protobuf/p3;->g(Ljava/util/List;)I

    .line 642
    move-result v3

    .line 643
    if-lez v3, :cond_3

    .line 645
    iget-boolean v4, v0, Landroidx/datastore/preferences/protobuf/o2;->i:Z

    .line 647
    if-eqz v4, :cond_c

    .line 649
    int-to-long v10, v11

    .line 650
    invoke-virtual {v2, v1, v10, v11, v3}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 653
    :cond_c
    invoke-static {v9}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->X0(I)I

    .line 656
    move-result v4

    .line 657
    invoke-static {v3, v4, v3, v6}, Landroidx/datastore/preferences/protobuf/l2;->a(IIII)I

    .line 660
    move-result v6

    .line 661
    goto/16 :goto_4

    .line 663
    :pswitch_1c
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 666
    move-result-object v3

    .line 667
    check-cast v3, Ljava/util/List;

    .line 669
    invoke-static {v3}, Landroidx/datastore/preferences/protobuf/p3;->i(Ljava/util/List;)I

    .line 672
    move-result v3

    .line 673
    if-lez v3, :cond_3

    .line 675
    iget-boolean v4, v0, Landroidx/datastore/preferences/protobuf/o2;->i:Z

    .line 677
    if-eqz v4, :cond_d

    .line 679
    int-to-long v10, v11

    .line 680
    invoke-virtual {v2, v1, v10, v11, v3}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 683
    :cond_d
    invoke-static {v9}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->X0(I)I

    .line 686
    move-result v4

    .line 687
    invoke-static {v3, v4, v3, v6}, Landroidx/datastore/preferences/protobuf/l2;->a(IIII)I

    .line 690
    move-result v6

    .line 691
    goto/16 :goto_4

    .line 693
    :pswitch_1d
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 696
    move-result-object v3

    .line 697
    check-cast v3, Ljava/util/List;

    .line 699
    invoke-static {v3}, Landroidx/datastore/preferences/protobuf/p3;->m(Ljava/util/List;)I

    .line 702
    move-result v3

    .line 703
    if-lez v3, :cond_3

    .line 705
    iget-boolean v4, v0, Landroidx/datastore/preferences/protobuf/o2;->i:Z

    .line 707
    if-eqz v4, :cond_e

    .line 709
    int-to-long v10, v11

    .line 710
    invoke-virtual {v2, v1, v10, v11, v3}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 713
    :cond_e
    invoke-static {v9}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->X0(I)I

    .line 716
    move-result v4

    .line 717
    invoke-static {v3, v4, v3, v6}, Landroidx/datastore/preferences/protobuf/l2;->a(IIII)I

    .line 720
    move-result v6

    .line 721
    goto/16 :goto_4

    .line 723
    :pswitch_1e
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 726
    move-result-object v3

    .line 727
    check-cast v3, Ljava/util/List;

    .line 729
    invoke-static {v3}, Landroidx/datastore/preferences/protobuf/p3;->A(Ljava/util/List;)I

    .line 732
    move-result v3

    .line 733
    if-lez v3, :cond_3

    .line 735
    iget-boolean v4, v0, Landroidx/datastore/preferences/protobuf/o2;->i:Z

    .line 737
    if-eqz v4, :cond_f

    .line 739
    int-to-long v10, v11

    .line 740
    invoke-virtual {v2, v1, v10, v11, v3}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 743
    :cond_f
    invoke-static {v9}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->X0(I)I

    .line 746
    move-result v4

    .line 747
    invoke-static {v3, v4, v3, v6}, Landroidx/datastore/preferences/protobuf/l2;->a(IIII)I

    .line 750
    move-result v6

    .line 751
    goto/16 :goto_4

    .line 753
    :pswitch_1f
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 756
    move-result-object v3

    .line 757
    check-cast v3, Ljava/util/List;

    .line 759
    invoke-static {v3}, Landroidx/datastore/preferences/protobuf/p3;->o(Ljava/util/List;)I

    .line 762
    move-result v3

    .line 763
    if-lez v3, :cond_3

    .line 765
    iget-boolean v4, v0, Landroidx/datastore/preferences/protobuf/o2;->i:Z

    .line 767
    if-eqz v4, :cond_10

    .line 769
    int-to-long v10, v11

    .line 770
    invoke-virtual {v2, v1, v10, v11, v3}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 773
    :cond_10
    invoke-static {v9}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->X0(I)I

    .line 776
    move-result v4

    .line 777
    invoke-static {v3, v4, v3, v6}, Landroidx/datastore/preferences/protobuf/l2;->a(IIII)I

    .line 780
    move-result v6

    .line 781
    goto/16 :goto_4

    .line 783
    :pswitch_20
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 786
    move-result-object v3

    .line 787
    check-cast v3, Ljava/util/List;

    .line 789
    invoke-static {v3}, Landroidx/datastore/preferences/protobuf/p3;->g(Ljava/util/List;)I

    .line 792
    move-result v3

    .line 793
    if-lez v3, :cond_3

    .line 795
    iget-boolean v4, v0, Landroidx/datastore/preferences/protobuf/o2;->i:Z

    .line 797
    if-eqz v4, :cond_11

    .line 799
    int-to-long v10, v11

    .line 800
    invoke-virtual {v2, v1, v10, v11, v3}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 803
    :cond_11
    invoke-static {v9}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->X0(I)I

    .line 806
    move-result v4

    .line 807
    invoke-static {v3, v4, v3, v6}, Landroidx/datastore/preferences/protobuf/l2;->a(IIII)I

    .line 810
    move-result v6

    .line 811
    goto/16 :goto_4

    .line 813
    :pswitch_21
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 816
    move-result-object v3

    .line 817
    check-cast v3, Ljava/util/List;

    .line 819
    invoke-static {v3}, Landroidx/datastore/preferences/protobuf/p3;->i(Ljava/util/List;)I

    .line 822
    move-result v3

    .line 823
    if-lez v3, :cond_3

    .line 825
    iget-boolean v4, v0, Landroidx/datastore/preferences/protobuf/o2;->i:Z

    .line 827
    if-eqz v4, :cond_12

    .line 829
    int-to-long v10, v11

    .line 830
    invoke-virtual {v2, v1, v10, v11, v3}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 833
    :cond_12
    invoke-static {v9}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->X0(I)I

    .line 836
    move-result v4

    .line 837
    invoke-static {v3, v4, v3, v6}, Landroidx/datastore/preferences/protobuf/l2;->a(IIII)I

    .line 840
    move-result v6

    .line 841
    goto/16 :goto_4

    .line 843
    :pswitch_22
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 846
    move-result-object v3

    .line 847
    check-cast v3, Ljava/util/List;

    .line 849
    const/4 v8, 0x0

    .line 850
    invoke-static {v9, v3, v8}, Landroidx/datastore/preferences/protobuf/p3;->u(ILjava/util/List;Z)I

    .line 853
    move-result v3

    .line 854
    :goto_7
    add-int/2addr v6, v3

    .line 855
    move v10, v8

    .line 856
    goto/16 :goto_9

    .line 858
    :pswitch_23
    const/4 v8, 0x0

    .line 859
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 862
    move-result-object v3

    .line 863
    check-cast v3, Ljava/util/List;

    .line 865
    invoke-static {v9, v3, v8}, Landroidx/datastore/preferences/protobuf/p3;->s(ILjava/util/List;Z)I

    .line 868
    move-result v3

    .line 869
    goto :goto_7

    .line 870
    :pswitch_24
    const/4 v8, 0x0

    .line 871
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 874
    move-result-object v3

    .line 875
    check-cast v3, Ljava/util/List;

    .line 877
    invoke-static {v9, v3, v8}, Landroidx/datastore/preferences/protobuf/p3;->h(ILjava/util/List;Z)I

    .line 880
    move-result v3

    .line 881
    goto :goto_7

    .line 882
    :pswitch_25
    const/4 v8, 0x0

    .line 883
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 886
    move-result-object v3

    .line 887
    check-cast v3, Ljava/util/List;

    .line 889
    invoke-static {v9, v3, v8}, Landroidx/datastore/preferences/protobuf/p3;->f(ILjava/util/List;Z)I

    .line 892
    move-result v3

    .line 893
    goto :goto_7

    .line 894
    :pswitch_26
    const/4 v8, 0x0

    .line 895
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 898
    move-result-object v3

    .line 899
    check-cast v3, Ljava/util/List;

    .line 901
    invoke-static {v9, v3, v8}, Landroidx/datastore/preferences/protobuf/p3;->d(ILjava/util/List;Z)I

    .line 904
    move-result v3

    .line 905
    goto :goto_7

    .line 906
    :pswitch_27
    const/4 v8, 0x0

    .line 907
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 910
    move-result-object v3

    .line 911
    check-cast v3, Ljava/util/List;

    .line 913
    invoke-static {v9, v3, v8}, Landroidx/datastore/preferences/protobuf/p3;->x(ILjava/util/List;Z)I

    .line 916
    move-result v3

    .line 917
    goto/16 :goto_3

    .line 919
    :pswitch_28
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 922
    move-result-object v3

    .line 923
    check-cast v3, Ljava/util/List;

    .line 925
    invoke-static {v9, v3}, Landroidx/datastore/preferences/protobuf/p3;->c(ILjava/util/List;)I

    .line 928
    move-result v3

    .line 929
    goto/16 :goto_3

    .line 931
    :pswitch_29
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 934
    move-result-object v3

    .line 935
    check-cast v3, Ljava/util/List;

    .line 937
    invoke-direct {v0, v5}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 940
    move-result-object v4

    .line 941
    invoke-static {v9, v3, v4}, Landroidx/datastore/preferences/protobuf/p3;->r(ILjava/util/List;Landroidx/datastore/preferences/protobuf/n3;)I

    .line 944
    move-result v3

    .line 945
    goto/16 :goto_3

    .line 947
    :pswitch_2a
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 950
    move-result-object v3

    .line 951
    check-cast v3, Ljava/util/List;

    .line 953
    invoke-static {v9, v3}, Landroidx/datastore/preferences/protobuf/p3;->w(ILjava/util/List;)I

    .line 956
    move-result v3

    .line 957
    goto/16 :goto_3

    .line 959
    :pswitch_2b
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 962
    move-result-object v3

    .line 963
    check-cast v3, Ljava/util/List;

    .line 965
    const/4 v8, 0x0

    .line 966
    invoke-static {v9, v3, v8}, Landroidx/datastore/preferences/protobuf/p3;->a(ILjava/util/List;Z)I

    .line 969
    move-result v3

    .line 970
    goto :goto_7

    .line 971
    :pswitch_2c
    const/4 v8, 0x0

    .line 972
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 975
    move-result-object v3

    .line 976
    check-cast v3, Ljava/util/List;

    .line 978
    invoke-static {v9, v3, v8}, Landroidx/datastore/preferences/protobuf/p3;->f(ILjava/util/List;Z)I

    .line 981
    move-result v3

    .line 982
    goto/16 :goto_7

    .line 984
    :pswitch_2d
    const/4 v8, 0x0

    .line 985
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 988
    move-result-object v3

    .line 989
    check-cast v3, Ljava/util/List;

    .line 991
    invoke-static {v9, v3, v8}, Landroidx/datastore/preferences/protobuf/p3;->h(ILjava/util/List;Z)I

    .line 994
    move-result v3

    .line 995
    goto/16 :goto_7

    .line 997
    :pswitch_2e
    const/4 v8, 0x0

    .line 998
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1001
    move-result-object v3

    .line 1002
    check-cast v3, Ljava/util/List;

    .line 1004
    invoke-static {v9, v3, v8}, Landroidx/datastore/preferences/protobuf/p3;->l(ILjava/util/List;Z)I

    .line 1007
    move-result v3

    .line 1008
    goto/16 :goto_7

    .line 1010
    :pswitch_2f
    const/4 v8, 0x0

    .line 1011
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1014
    move-result-object v3

    .line 1015
    check-cast v3, Ljava/util/List;

    .line 1017
    invoke-static {v9, v3, v8}, Landroidx/datastore/preferences/protobuf/p3;->z(ILjava/util/List;Z)I

    .line 1020
    move-result v3

    .line 1021
    goto/16 :goto_7

    .line 1023
    :pswitch_30
    const/4 v8, 0x0

    .line 1024
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1027
    move-result-object v3

    .line 1028
    check-cast v3, Ljava/util/List;

    .line 1030
    invoke-static {v9, v3, v8}, Landroidx/datastore/preferences/protobuf/p3;->n(ILjava/util/List;Z)I

    .line 1033
    move-result v3

    .line 1034
    goto/16 :goto_7

    .line 1036
    :pswitch_31
    const/4 v8, 0x0

    .line 1037
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1040
    move-result-object v3

    .line 1041
    check-cast v3, Ljava/util/List;

    .line 1043
    invoke-static {v9, v3, v8}, Landroidx/datastore/preferences/protobuf/p3;->f(ILjava/util/List;Z)I

    .line 1046
    move-result v3

    .line 1047
    goto/16 :goto_7

    .line 1049
    :pswitch_32
    const/4 v8, 0x0

    .line 1050
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1053
    move-result-object v3

    .line 1054
    check-cast v3, Ljava/util/List;

    .line 1056
    invoke-static {v9, v3, v8}, Landroidx/datastore/preferences/protobuf/p3;->h(ILjava/util/List;Z)I

    .line 1059
    move-result v3

    .line 1060
    goto/16 :goto_3

    .line 1062
    :pswitch_33
    and-int v3, v7, v15

    .line 1064
    if-eqz v3, :cond_3

    .line 1066
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1069
    move-result-object v3

    .line 1070
    check-cast v3, Landroidx/datastore/preferences/protobuf/i2;

    .line 1072
    invoke-direct {v0, v5}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 1075
    move-result-object v4

    .line 1076
    invoke-static {v9, v3, v4}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->t0(ILandroidx/datastore/preferences/protobuf/i2;Landroidx/datastore/preferences/protobuf/n3;)I

    .line 1079
    move-result v3

    .line 1080
    goto/16 :goto_3

    .line 1082
    :pswitch_34
    and-int v3, v7, v15

    .line 1084
    if-eqz v3, :cond_3

    .line 1086
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1089
    move-result-wide v3

    .line 1090
    invoke-static {v9, v3, v4}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->T0(IJ)I

    .line 1093
    move-result v3

    .line 1094
    goto/16 :goto_5

    .line 1096
    :pswitch_35
    and-int v3, v7, v15

    .line 1098
    if-eqz v3, :cond_3

    .line 1100
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1103
    move-result v3

    .line 1104
    invoke-static {v9, v3}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->R0(II)I

    .line 1107
    move-result v3

    .line 1108
    goto/16 :goto_5

    .line 1110
    :pswitch_36
    and-int v10, v7, v15

    .line 1112
    if-eqz v10, :cond_3

    .line 1114
    invoke-static {v9, v3, v4}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->P0(IJ)I

    .line 1117
    move-result v3

    .line 1118
    goto/16 :goto_5

    .line 1120
    :pswitch_37
    and-int v3, v7, v15

    .line 1122
    if-eqz v3, :cond_3

    .line 1124
    const/4 v8, 0x0

    .line 1125
    invoke-static {v9, v8}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->N0(II)I

    .line 1128
    move-result v3

    .line 1129
    goto/16 :goto_5

    .line 1131
    :pswitch_38
    and-int v3, v7, v15

    .line 1133
    if-eqz v3, :cond_3

    .line 1135
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1138
    move-result v3

    .line 1139
    invoke-static {v9, v3}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->k0(II)I

    .line 1142
    move-result v3

    .line 1143
    goto/16 :goto_5

    .line 1145
    :pswitch_39
    and-int v3, v7, v15

    .line 1147
    if-eqz v3, :cond_3

    .line 1149
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1152
    move-result v3

    .line 1153
    invoke-static {v9, v3}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->Y0(II)I

    .line 1156
    move-result v3

    .line 1157
    goto/16 :goto_5

    .line 1159
    :pswitch_3a
    and-int v3, v7, v15

    .line 1161
    if-eqz v3, :cond_3

    .line 1163
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1166
    move-result-object v3

    .line 1167
    check-cast v3, Landroidx/datastore/preferences/protobuf/w;

    .line 1169
    invoke-static {v9, v3}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->g0(ILandroidx/datastore/preferences/protobuf/w;)I

    .line 1172
    move-result v3

    .line 1173
    goto/16 :goto_5

    .line 1175
    :pswitch_3b
    and-int v3, v7, v15

    .line 1177
    if-eqz v3, :cond_3

    .line 1179
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1182
    move-result-object v3

    .line 1183
    invoke-direct {v0, v5}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 1186
    move-result-object v4

    .line 1187
    invoke-static {v9, v3, v4}, Landroidx/datastore/preferences/protobuf/p3;->p(ILjava/lang/Object;Landroidx/datastore/preferences/protobuf/n3;)I

    .line 1190
    move-result v3

    .line 1191
    goto/16 :goto_3

    .line 1193
    :pswitch_3c
    and-int v3, v7, v15

    .line 1195
    if-eqz v3, :cond_3

    .line 1197
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1200
    move-result-object v3

    .line 1201
    instance-of v4, v3, Landroidx/datastore/preferences/protobuf/w;

    .line 1203
    if-eqz v4, :cond_13

    .line 1205
    check-cast v3, Landroidx/datastore/preferences/protobuf/w;

    .line 1207
    invoke-static {v9, v3}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->g0(ILandroidx/datastore/preferences/protobuf/w;)I

    .line 1210
    move-result v3

    .line 1211
    goto/16 :goto_6

    .line 1213
    :cond_13
    check-cast v3, Ljava/lang/String;

    .line 1215
    invoke-static {v9, v3}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->V0(ILjava/lang/String;)I

    .line 1218
    move-result v3

    .line 1219
    goto/16 :goto_6

    .line 1221
    :pswitch_3d
    and-int v3, v7, v15

    .line 1223
    if-eqz v3, :cond_3

    .line 1225
    const/4 v3, 0x1

    .line 1226
    invoke-static {v9, v3}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->a0(IZ)I

    .line 1229
    move-result v3

    .line 1230
    goto/16 :goto_5

    .line 1232
    :pswitch_3e
    and-int v3, v7, v15

    .line 1234
    if-eqz v3, :cond_3

    .line 1236
    const/4 v10, 0x0

    .line 1237
    invoke-static {v9, v10}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->m0(II)I

    .line 1240
    move-result v3

    .line 1241
    :goto_8
    add-int/2addr v6, v3

    .line 1242
    goto :goto_9

    .line 1243
    :pswitch_3f
    const/4 v10, 0x0

    .line 1244
    and-int v8, v7, v15

    .line 1246
    if-eqz v8, :cond_14

    .line 1248
    invoke-static {v9, v3, v4}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->o0(IJ)I

    .line 1251
    move-result v3

    .line 1252
    goto :goto_8

    .line 1253
    :pswitch_40
    const/4 v10, 0x0

    .line 1254
    and-int v3, v7, v15

    .line 1256
    if-eqz v3, :cond_14

    .line 1258
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1261
    move-result v3

    .line 1262
    invoke-static {v9, v3}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->w0(II)I

    .line 1265
    move-result v3

    .line 1266
    goto :goto_8

    .line 1267
    :pswitch_41
    const/4 v10, 0x0

    .line 1268
    and-int v3, v7, v15

    .line 1270
    if-eqz v3, :cond_14

    .line 1272
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1275
    move-result-wide v3

    .line 1276
    invoke-static {v9, v3, v4}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->a1(IJ)I

    .line 1279
    move-result v3

    .line 1280
    goto :goto_8

    .line 1281
    :pswitch_42
    const/4 v10, 0x0

    .line 1282
    and-int v3, v7, v15

    .line 1284
    if-eqz v3, :cond_14

    .line 1286
    invoke-virtual {v2, v1, v12, v13}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1289
    move-result-wide v3

    .line 1290
    invoke-static {v9, v3, v4}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->y0(IJ)I

    .line 1293
    move-result v3

    .line 1294
    goto :goto_8

    .line 1295
    :pswitch_43
    const/4 v10, 0x0

    .line 1296
    and-int v3, v7, v15

    .line 1298
    if-eqz v3, :cond_14

    .line 1300
    invoke-static {v9, v8}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->q0(IF)I

    .line 1303
    move-result v3

    .line 1304
    goto :goto_8

    .line 1305
    :pswitch_44
    const/4 v10, 0x0

    .line 1306
    and-int v3, v7, v15

    .line 1308
    if-eqz v3, :cond_14

    .line 1310
    const-wide/16 v3, 0x0

    .line 1312
    invoke-static {v9, v3, v4}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->i0(ID)I

    .line 1315
    move-result v3

    .line 1316
    goto :goto_8

    .line 1317
    :cond_14
    :goto_9
    add-int/lit8 v5, v5, 0x3

    .line 1319
    move v4, v14

    .line 1320
    goto/16 :goto_0

    .line 1322
    :cond_15
    iget-object v2, v0, Landroidx/datastore/preferences/protobuf/o2;->o:Landroidx/datastore/preferences/protobuf/m4;

    .line 1324
    invoke-direct {v0, v2, v1}, Landroidx/datastore/preferences/protobuf/o2;->y(Landroidx/datastore/preferences/protobuf/m4;Ljava/lang/Object;)I

    .line 1327
    move-result v2

    .line 1328
    add-int/2addr v6, v2

    .line 1329
    iget-boolean v2, v0, Landroidx/datastore/preferences/protobuf/o2;->f:Z

    .line 1331
    if-eqz v2, :cond_16

    .line 1333
    iget-object v2, v0, Landroidx/datastore/preferences/protobuf/o2;->p:Landroidx/datastore/preferences/protobuf/t0;

    .line 1335
    invoke-virtual {v2, v1}, Landroidx/datastore/preferences/protobuf/t0;->c(Ljava/lang/Object;)Landroidx/datastore/preferences/protobuf/c1;

    .line 1338
    move-result-object v1

    .line 1339
    invoke-virtual {v1}, Landroidx/datastore/preferences/protobuf/c1;->z()I

    .line 1342
    move-result v1

    .line 1343
    add-int/2addr v6, v1

    .line 1344
    :cond_16
    return v6

    .line 100
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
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

.method private w0(Landroidx/datastore/preferences/protobuf/w4;ILjava/lang/Object;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/datastore/preferences/protobuf/w4;",
            "I",
            "Ljava/lang/Object;",
            "I)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p3, :cond_0

    .line 3
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/o2;->q:Landroidx/datastore/preferences/protobuf/d2;

    .line 5
    invoke-direct {p0, p4}, Landroidx/datastore/preferences/protobuf/o2;->s(I)Ljava/lang/Object;

    .line 8
    move-result-object p4

    .line 9
    invoke-interface {v0, p4}, Landroidx/datastore/preferences/protobuf/d2;->b(Ljava/lang/Object;)Landroidx/datastore/preferences/protobuf/b2$b;

    .line 12
    move-result-object p4

    .line 13
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/o2;->q:Landroidx/datastore/preferences/protobuf/d2;

    .line 15
    invoke-interface {v0, p3}, Landroidx/datastore/preferences/protobuf/d2;->g(Ljava/lang/Object;)Ljava/util/Map;

    .line 18
    move-result-object p3

    .line 19
    invoke-interface {p1, p2, p4, p3}, Landroidx/datastore/preferences/protobuf/w4;->P(ILandroidx/datastore/preferences/protobuf/b2$b;Ljava/util/Map;)V

    .line 22
    :cond_0
    return-void
.end method

.method private x(Ljava/lang/Object;)I
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)I"
        }
    .end annotation

    .prologue
    .line 1
    move-object v0, p1

    .line 2
    sget-object v1, Landroidx/datastore/preferences/protobuf/o2;->z:Lsun/misc/Unsafe;

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    move v4, v3

    .line 7
    :goto_0
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 9
    array-length v5, v5

    .line 10
    if-ge v3, v5, :cond_12

    .line 12
    invoke-direct {p0, v3}, Landroidx/datastore/preferences/protobuf/o2;->s0(I)I

    .line 15
    move-result v5

    .line 16
    invoke-static {v5}, Landroidx/datastore/preferences/protobuf/o2;->r0(I)I

    .line 19
    move-result v6

    .line 20
    iget-object v7, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 22
    aget v7, v7, v3

    .line 24
    const v8, 0xfffff

    .line 27
    and-int/2addr v5, v8

    .line 28
    int-to-long v9, v5

    .line 29
    sget-object v5, Landroidx/datastore/preferences/protobuf/d1;->DOUBLE_LIST_PACKED:Landroidx/datastore/preferences/protobuf/d1;

    .line 31
    invoke-virtual {v5}, Landroidx/datastore/preferences/protobuf/d1;->id()I

    .line 34
    move-result v5

    .line 35
    if-lt v6, v5, :cond_0

    .line 37
    sget-object v5, Landroidx/datastore/preferences/protobuf/d1;->SINT64_LIST_PACKED:Landroidx/datastore/preferences/protobuf/d1;

    .line 39
    invoke-virtual {v5}, Landroidx/datastore/preferences/protobuf/d1;->id()I

    .line 42
    move-result v5

    .line 43
    if-gt v6, v5, :cond_0

    .line 45
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 47
    add-int/lit8 v11, v3, 0x2

    .line 49
    aget v5, v5, v11

    .line 51
    and-int/2addr v5, v8

    .line 52
    goto :goto_1

    .line 53
    :cond_0
    move v5, v2

    .line 54
    :goto_1
    const/4 v8, 0x0

    .line 55
    const/4 v13, 0x1

    .line 56
    const-wide/16 v11, 0x0

    .line 58
    packed-switch v6, :pswitch_data_0

    .line 61
    goto/16 :goto_5

    .line 63
    :pswitch_0
    invoke-direct {p0, p1, v7, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 66
    move-result v5

    .line 67
    if-eqz v5, :cond_11

    .line 69
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 72
    move-result-object v5

    .line 73
    check-cast v5, Landroidx/datastore/preferences/protobuf/i2;

    .line 75
    invoke-direct {p0, v3}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 78
    move-result-object v6

    .line 79
    invoke-static {v7, v5, v6}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->t0(ILandroidx/datastore/preferences/protobuf/i2;Landroidx/datastore/preferences/protobuf/n3;)I

    .line 82
    move-result v5

    .line 83
    :goto_2
    add-int/2addr v4, v5

    .line 84
    goto/16 :goto_5

    .line 86
    :pswitch_1
    invoke-direct {p0, p1, v7, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 89
    move-result v5

    .line 90
    if-eqz v5, :cond_11

    .line 92
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/o2;->Z(Ljava/lang/Object;J)J

    .line 95
    move-result-wide v5

    .line 96
    invoke-static {v7, v5, v6}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->T0(IJ)I

    .line 99
    move-result v5

    .line 100
    :goto_3
    add-int/2addr v4, v5

    .line 101
    goto/16 :goto_5

    .line 103
    :pswitch_2
    invoke-direct {p0, p1, v7, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 106
    move-result v5

    .line 107
    if-eqz v5, :cond_11

    .line 109
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/o2;->Y(Ljava/lang/Object;J)I

    .line 112
    move-result v5

    .line 113
    invoke-static {v7, v5}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->R0(II)I

    .line 116
    move-result v5

    .line 117
    goto :goto_3

    .line 118
    :pswitch_3
    invoke-direct {p0, p1, v7, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 121
    move-result v5

    .line 122
    if-eqz v5, :cond_11

    .line 124
    invoke-static {v7, v11, v12}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->P0(IJ)I

    .line 127
    move-result v5

    .line 128
    goto :goto_3

    .line 129
    :pswitch_4
    invoke-direct {p0, p1, v7, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 132
    move-result v5

    .line 133
    if-eqz v5, :cond_11

    .line 135
    invoke-static {v7, v2}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->N0(II)I

    .line 138
    move-result v5

    .line 139
    goto :goto_3

    .line 140
    :pswitch_5
    invoke-direct {p0, p1, v7, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 143
    move-result v5

    .line 144
    if-eqz v5, :cond_11

    .line 146
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/o2;->Y(Ljava/lang/Object;J)I

    .line 149
    move-result v5

    .line 150
    invoke-static {v7, v5}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->k0(II)I

    .line 153
    move-result v5

    .line 154
    goto :goto_3

    .line 155
    :pswitch_6
    invoke-direct {p0, p1, v7, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 158
    move-result v5

    .line 159
    if-eqz v5, :cond_11

    .line 161
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/o2;->Y(Ljava/lang/Object;J)I

    .line 164
    move-result v5

    .line 165
    invoke-static {v7, v5}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->Y0(II)I

    .line 168
    move-result v5

    .line 169
    goto :goto_3

    .line 170
    :pswitch_7
    invoke-direct {p0, p1, v7, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 173
    move-result v5

    .line 174
    if-eqz v5, :cond_11

    .line 176
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 179
    move-result-object v5

    .line 180
    check-cast v5, Landroidx/datastore/preferences/protobuf/w;

    .line 182
    invoke-static {v7, v5}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->g0(ILandroidx/datastore/preferences/protobuf/w;)I

    .line 185
    move-result v5

    .line 186
    goto :goto_3

    .line 187
    :pswitch_8
    invoke-direct {p0, p1, v7, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 190
    move-result v5

    .line 191
    if-eqz v5, :cond_11

    .line 193
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 196
    move-result-object v5

    .line 197
    invoke-direct {p0, v3}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 200
    move-result-object v6

    .line 201
    invoke-static {v7, v5, v6}, Landroidx/datastore/preferences/protobuf/p3;->p(ILjava/lang/Object;Landroidx/datastore/preferences/protobuf/n3;)I

    .line 204
    move-result v5

    .line 205
    goto :goto_2

    .line 206
    :pswitch_9
    invoke-direct {p0, p1, v7, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 209
    move-result v5

    .line 210
    if-eqz v5, :cond_11

    .line 212
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 215
    move-result-object v5

    .line 216
    instance-of v6, v5, Landroidx/datastore/preferences/protobuf/w;

    .line 218
    if-eqz v6, :cond_1

    .line 220
    check-cast v5, Landroidx/datastore/preferences/protobuf/w;

    .line 222
    invoke-static {v7, v5}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->g0(ILandroidx/datastore/preferences/protobuf/w;)I

    .line 225
    move-result v5

    .line 226
    :goto_4
    add-int/2addr v5, v4

    .line 227
    move v4, v5

    .line 228
    goto/16 :goto_5

    .line 230
    :cond_1
    check-cast v5, Ljava/lang/String;

    .line 232
    invoke-static {v7, v5}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->V0(ILjava/lang/String;)I

    .line 235
    move-result v5

    .line 236
    goto :goto_4

    .line 237
    :pswitch_a
    invoke-direct {p0, p1, v7, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 240
    move-result v5

    .line 241
    if-eqz v5, :cond_11

    .line 243
    invoke-static {v7, v13}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->a0(IZ)I

    .line 246
    move-result v5

    .line 247
    goto/16 :goto_3

    .line 249
    :pswitch_b
    invoke-direct {p0, p1, v7, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 252
    move-result v5

    .line 253
    if-eqz v5, :cond_11

    .line 255
    invoke-static {v7, v2}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->m0(II)I

    .line 258
    move-result v5

    .line 259
    goto/16 :goto_3

    .line 261
    :pswitch_c
    invoke-direct {p0, p1, v7, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 264
    move-result v5

    .line 265
    if-eqz v5, :cond_11

    .line 267
    invoke-static {v7, v11, v12}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->o0(IJ)I

    .line 270
    move-result v5

    .line 271
    goto/16 :goto_3

    .line 273
    :pswitch_d
    invoke-direct {p0, p1, v7, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 276
    move-result v5

    .line 277
    if-eqz v5, :cond_11

    .line 279
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/o2;->Y(Ljava/lang/Object;J)I

    .line 282
    move-result v5

    .line 283
    invoke-static {v7, v5}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->w0(II)I

    .line 286
    move-result v5

    .line 287
    goto/16 :goto_3

    .line 289
    :pswitch_e
    invoke-direct {p0, p1, v7, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 292
    move-result v5

    .line 293
    if-eqz v5, :cond_11

    .line 295
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/o2;->Z(Ljava/lang/Object;J)J

    .line 298
    move-result-wide v5

    .line 299
    invoke-static {v7, v5, v6}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->a1(IJ)I

    .line 302
    move-result v5

    .line 303
    goto/16 :goto_3

    .line 305
    :pswitch_f
    invoke-direct {p0, p1, v7, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 308
    move-result v5

    .line 309
    if-eqz v5, :cond_11

    .line 311
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/o2;->Z(Ljava/lang/Object;J)J

    .line 314
    move-result-wide v5

    .line 315
    invoke-static {v7, v5, v6}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->y0(IJ)I

    .line 318
    move-result v5

    .line 319
    goto/16 :goto_3

    .line 321
    :pswitch_10
    invoke-direct {p0, p1, v7, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 324
    move-result v5

    .line 325
    if-eqz v5, :cond_11

    .line 327
    invoke-static {v7, v8}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->q0(IF)I

    .line 330
    move-result v5

    .line 331
    goto/16 :goto_3

    .line 333
    :pswitch_11
    invoke-direct {p0, p1, v7, v3}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 336
    move-result v5

    .line 337
    if-eqz v5, :cond_11

    .line 339
    const-wide/16 v5, 0x0

    .line 341
    invoke-static {v7, v5, v6}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->i0(ID)I

    .line 344
    move-result v5

    .line 345
    goto/16 :goto_3

    .line 347
    :pswitch_12
    iget-object v5, p0, Landroidx/datastore/preferences/protobuf/o2;->q:Landroidx/datastore/preferences/protobuf/d2;

    .line 349
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 352
    move-result-object v6

    .line 353
    invoke-direct {p0, v3}, Landroidx/datastore/preferences/protobuf/o2;->s(I)Ljava/lang/Object;

    .line 356
    move-result-object v8

    .line 357
    invoke-interface {v5, v7, v6, v8}, Landroidx/datastore/preferences/protobuf/d2;->d(ILjava/lang/Object;Ljava/lang/Object;)I

    .line 360
    move-result v5

    .line 361
    goto/16 :goto_2

    .line 363
    :pswitch_13
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 366
    move-result-object v5

    .line 367
    check-cast v5, Ljava/util/List;

    .line 369
    invoke-direct {p0, v3}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 372
    move-result-object v6

    .line 373
    invoke-static {v7, v5, v6}, Landroidx/datastore/preferences/protobuf/p3;->k(ILjava/util/List;Landroidx/datastore/preferences/protobuf/n3;)I

    .line 376
    move-result v5

    .line 377
    goto/16 :goto_2

    .line 379
    :pswitch_14
    invoke-virtual {v1, p1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 382
    move-result-object v6

    .line 383
    check-cast v6, Ljava/util/List;

    .line 385
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/p3;->v(Ljava/util/List;)I

    .line 388
    move-result v6

    .line 389
    if-lez v6, :cond_11

    .line 391
    iget-boolean v8, p0, Landroidx/datastore/preferences/protobuf/o2;->i:Z

    .line 393
    if-eqz v8, :cond_2

    .line 395
    int-to-long v8, v5

    .line 396
    invoke-virtual {v1, p1, v8, v9, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 399
    :cond_2
    invoke-static {v7}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->X0(I)I

    .line 402
    move-result v5

    .line 403
    invoke-static {v6, v5, v6, v4}, Landroidx/datastore/preferences/protobuf/l2;->a(IIII)I

    .line 406
    move-result v4

    .line 407
    goto/16 :goto_5

    .line 409
    :pswitch_15
    invoke-virtual {v1, p1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 412
    move-result-object v6

    .line 413
    check-cast v6, Ljava/util/List;

    .line 415
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/p3;->t(Ljava/util/List;)I

    .line 418
    move-result v6

    .line 419
    if-lez v6, :cond_11

    .line 421
    iget-boolean v8, p0, Landroidx/datastore/preferences/protobuf/o2;->i:Z

    .line 423
    if-eqz v8, :cond_3

    .line 425
    int-to-long v8, v5

    .line 426
    invoke-virtual {v1, p1, v8, v9, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 429
    :cond_3
    invoke-static {v7}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->X0(I)I

    .line 432
    move-result v5

    .line 433
    invoke-static {v6, v5, v6, v4}, Landroidx/datastore/preferences/protobuf/l2;->a(IIII)I

    .line 436
    move-result v4

    .line 437
    goto/16 :goto_5

    .line 439
    :pswitch_16
    invoke-virtual {v1, p1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 442
    move-result-object v6

    .line 443
    check-cast v6, Ljava/util/List;

    .line 445
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/p3;->i(Ljava/util/List;)I

    .line 448
    move-result v6

    .line 449
    if-lez v6, :cond_11

    .line 451
    iget-boolean v8, p0, Landroidx/datastore/preferences/protobuf/o2;->i:Z

    .line 453
    if-eqz v8, :cond_4

    .line 455
    int-to-long v8, v5

    .line 456
    invoke-virtual {v1, p1, v8, v9, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 459
    :cond_4
    invoke-static {v7}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->X0(I)I

    .line 462
    move-result v5

    .line 463
    invoke-static {v6, v5, v6, v4}, Landroidx/datastore/preferences/protobuf/l2;->a(IIII)I

    .line 466
    move-result v4

    .line 467
    goto/16 :goto_5

    .line 469
    :pswitch_17
    invoke-virtual {v1, p1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 472
    move-result-object v6

    .line 473
    check-cast v6, Ljava/util/List;

    .line 475
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/p3;->g(Ljava/util/List;)I

    .line 478
    move-result v6

    .line 479
    if-lez v6, :cond_11

    .line 481
    iget-boolean v8, p0, Landroidx/datastore/preferences/protobuf/o2;->i:Z

    .line 483
    if-eqz v8, :cond_5

    .line 485
    int-to-long v8, v5

    .line 486
    invoke-virtual {v1, p1, v8, v9, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 489
    :cond_5
    invoke-static {v7}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->X0(I)I

    .line 492
    move-result v5

    .line 493
    invoke-static {v6, v5, v6, v4}, Landroidx/datastore/preferences/protobuf/l2;->a(IIII)I

    .line 496
    move-result v4

    .line 497
    goto/16 :goto_5

    .line 499
    :pswitch_18
    invoke-virtual {v1, p1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 502
    move-result-object v6

    .line 503
    check-cast v6, Ljava/util/List;

    .line 505
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/p3;->e(Ljava/util/List;)I

    .line 508
    move-result v6

    .line 509
    if-lez v6, :cond_11

    .line 511
    iget-boolean v8, p0, Landroidx/datastore/preferences/protobuf/o2;->i:Z

    .line 513
    if-eqz v8, :cond_6

    .line 515
    int-to-long v8, v5

    .line 516
    invoke-virtual {v1, p1, v8, v9, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 519
    :cond_6
    invoke-static {v7}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->X0(I)I

    .line 522
    move-result v5

    .line 523
    invoke-static {v6, v5, v6, v4}, Landroidx/datastore/preferences/protobuf/l2;->a(IIII)I

    .line 526
    move-result v4

    .line 527
    goto/16 :goto_5

    .line 529
    :pswitch_19
    invoke-virtual {v1, p1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 532
    move-result-object v6

    .line 533
    check-cast v6, Ljava/util/List;

    .line 535
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/p3;->y(Ljava/util/List;)I

    .line 538
    move-result v6

    .line 539
    if-lez v6, :cond_11

    .line 541
    iget-boolean v8, p0, Landroidx/datastore/preferences/protobuf/o2;->i:Z

    .line 543
    if-eqz v8, :cond_7

    .line 545
    int-to-long v8, v5

    .line 546
    invoke-virtual {v1, p1, v8, v9, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 549
    :cond_7
    invoke-static {v7}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->X0(I)I

    .line 552
    move-result v5

    .line 553
    invoke-static {v6, v5, v6, v4}, Landroidx/datastore/preferences/protobuf/l2;->a(IIII)I

    .line 556
    move-result v4

    .line 557
    goto/16 :goto_5

    .line 559
    :pswitch_1a
    invoke-virtual {v1, p1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 562
    move-result-object v6

    .line 563
    check-cast v6, Ljava/util/List;

    .line 565
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/p3;->b(Ljava/util/List;)I

    .line 568
    move-result v6

    .line 569
    if-lez v6, :cond_11

    .line 571
    iget-boolean v8, p0, Landroidx/datastore/preferences/protobuf/o2;->i:Z

    .line 573
    if-eqz v8, :cond_8

    .line 575
    int-to-long v8, v5

    .line 576
    invoke-virtual {v1, p1, v8, v9, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 579
    :cond_8
    invoke-static {v7}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->X0(I)I

    .line 582
    move-result v5

    .line 583
    invoke-static {v6, v5, v6, v4}, Landroidx/datastore/preferences/protobuf/l2;->a(IIII)I

    .line 586
    move-result v4

    .line 587
    goto/16 :goto_5

    .line 589
    :pswitch_1b
    invoke-virtual {v1, p1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 592
    move-result-object v6

    .line 593
    check-cast v6, Ljava/util/List;

    .line 595
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/p3;->g(Ljava/util/List;)I

    .line 598
    move-result v6

    .line 599
    if-lez v6, :cond_11

    .line 601
    iget-boolean v8, p0, Landroidx/datastore/preferences/protobuf/o2;->i:Z

    .line 603
    if-eqz v8, :cond_9

    .line 605
    int-to-long v8, v5

    .line 606
    invoke-virtual {v1, p1, v8, v9, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 609
    :cond_9
    invoke-static {v7}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->X0(I)I

    .line 612
    move-result v5

    .line 613
    invoke-static {v6, v5, v6, v4}, Landroidx/datastore/preferences/protobuf/l2;->a(IIII)I

    .line 616
    move-result v4

    .line 617
    goto/16 :goto_5

    .line 619
    :pswitch_1c
    invoke-virtual {v1, p1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 622
    move-result-object v6

    .line 623
    check-cast v6, Ljava/util/List;

    .line 625
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/p3;->i(Ljava/util/List;)I

    .line 628
    move-result v6

    .line 629
    if-lez v6, :cond_11

    .line 631
    iget-boolean v8, p0, Landroidx/datastore/preferences/protobuf/o2;->i:Z

    .line 633
    if-eqz v8, :cond_a

    .line 635
    int-to-long v8, v5

    .line 636
    invoke-virtual {v1, p1, v8, v9, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 639
    :cond_a
    invoke-static {v7}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->X0(I)I

    .line 642
    move-result v5

    .line 643
    invoke-static {v6, v5, v6, v4}, Landroidx/datastore/preferences/protobuf/l2;->a(IIII)I

    .line 646
    move-result v4

    .line 647
    goto/16 :goto_5

    .line 649
    :pswitch_1d
    invoke-virtual {v1, p1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 652
    move-result-object v6

    .line 653
    check-cast v6, Ljava/util/List;

    .line 655
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/p3;->m(Ljava/util/List;)I

    .line 658
    move-result v6

    .line 659
    if-lez v6, :cond_11

    .line 661
    iget-boolean v8, p0, Landroidx/datastore/preferences/protobuf/o2;->i:Z

    .line 663
    if-eqz v8, :cond_b

    .line 665
    int-to-long v8, v5

    .line 666
    invoke-virtual {v1, p1, v8, v9, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 669
    :cond_b
    invoke-static {v7}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->X0(I)I

    .line 672
    move-result v5

    .line 673
    invoke-static {v6, v5, v6, v4}, Landroidx/datastore/preferences/protobuf/l2;->a(IIII)I

    .line 676
    move-result v4

    .line 677
    goto/16 :goto_5

    .line 679
    :pswitch_1e
    invoke-virtual {v1, p1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 682
    move-result-object v6

    .line 683
    check-cast v6, Ljava/util/List;

    .line 685
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/p3;->A(Ljava/util/List;)I

    .line 688
    move-result v6

    .line 689
    if-lez v6, :cond_11

    .line 691
    iget-boolean v8, p0, Landroidx/datastore/preferences/protobuf/o2;->i:Z

    .line 693
    if-eqz v8, :cond_c

    .line 695
    int-to-long v8, v5

    .line 696
    invoke-virtual {v1, p1, v8, v9, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 699
    :cond_c
    invoke-static {v7}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->X0(I)I

    .line 702
    move-result v5

    .line 703
    invoke-static {v6, v5, v6, v4}, Landroidx/datastore/preferences/protobuf/l2;->a(IIII)I

    .line 706
    move-result v4

    .line 707
    goto/16 :goto_5

    .line 709
    :pswitch_1f
    invoke-virtual {v1, p1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 712
    move-result-object v6

    .line 713
    check-cast v6, Ljava/util/List;

    .line 715
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/p3;->o(Ljava/util/List;)I

    .line 718
    move-result v6

    .line 719
    if-lez v6, :cond_11

    .line 721
    iget-boolean v8, p0, Landroidx/datastore/preferences/protobuf/o2;->i:Z

    .line 723
    if-eqz v8, :cond_d

    .line 725
    int-to-long v8, v5

    .line 726
    invoke-virtual {v1, p1, v8, v9, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 729
    :cond_d
    invoke-static {v7}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->X0(I)I

    .line 732
    move-result v5

    .line 733
    invoke-static {v6, v5, v6, v4}, Landroidx/datastore/preferences/protobuf/l2;->a(IIII)I

    .line 736
    move-result v4

    .line 737
    goto/16 :goto_5

    .line 739
    :pswitch_20
    invoke-virtual {v1, p1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 742
    move-result-object v6

    .line 743
    check-cast v6, Ljava/util/List;

    .line 745
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/p3;->g(Ljava/util/List;)I

    .line 748
    move-result v6

    .line 749
    if-lez v6, :cond_11

    .line 751
    iget-boolean v8, p0, Landroidx/datastore/preferences/protobuf/o2;->i:Z

    .line 753
    if-eqz v8, :cond_e

    .line 755
    int-to-long v8, v5

    .line 756
    invoke-virtual {v1, p1, v8, v9, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 759
    :cond_e
    invoke-static {v7}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->X0(I)I

    .line 762
    move-result v5

    .line 763
    invoke-static {v6, v5, v6, v4}, Landroidx/datastore/preferences/protobuf/l2;->a(IIII)I

    .line 766
    move-result v4

    .line 767
    goto/16 :goto_5

    .line 769
    :pswitch_21
    invoke-virtual {v1, p1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 772
    move-result-object v6

    .line 773
    check-cast v6, Ljava/util/List;

    .line 775
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/p3;->i(Ljava/util/List;)I

    .line 778
    move-result v6

    .line 779
    if-lez v6, :cond_11

    .line 781
    iget-boolean v8, p0, Landroidx/datastore/preferences/protobuf/o2;->i:Z

    .line 783
    if-eqz v8, :cond_f

    .line 785
    int-to-long v8, v5

    .line 786
    invoke-virtual {v1, p1, v8, v9, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 789
    :cond_f
    invoke-static {v7}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->X0(I)I

    .line 792
    move-result v5

    .line 793
    invoke-static {v6, v5, v6, v4}, Landroidx/datastore/preferences/protobuf/l2;->a(IIII)I

    .line 796
    move-result v4

    .line 797
    goto/16 :goto_5

    .line 799
    :pswitch_22
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 802
    move-result-object v5

    .line 803
    check-cast v5, Ljava/util/List;

    .line 805
    invoke-static {v7, v5, v2}, Landroidx/datastore/preferences/protobuf/p3;->u(ILjava/util/List;Z)I

    .line 808
    move-result v5

    .line 809
    goto/16 :goto_2

    .line 811
    :pswitch_23
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 814
    move-result-object v5

    .line 815
    check-cast v5, Ljava/util/List;

    .line 817
    invoke-static {v7, v5, v2}, Landroidx/datastore/preferences/protobuf/p3;->s(ILjava/util/List;Z)I

    .line 820
    move-result v5

    .line 821
    goto/16 :goto_2

    .line 823
    :pswitch_24
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 826
    move-result-object v5

    .line 827
    check-cast v5, Ljava/util/List;

    .line 829
    invoke-static {v7, v5, v2}, Landroidx/datastore/preferences/protobuf/p3;->h(ILjava/util/List;Z)I

    .line 832
    move-result v5

    .line 833
    goto/16 :goto_2

    .line 835
    :pswitch_25
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 838
    move-result-object v5

    .line 839
    check-cast v5, Ljava/util/List;

    .line 841
    invoke-static {v7, v5, v2}, Landroidx/datastore/preferences/protobuf/p3;->f(ILjava/util/List;Z)I

    .line 844
    move-result v5

    .line 845
    goto/16 :goto_2

    .line 847
    :pswitch_26
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 850
    move-result-object v5

    .line 851
    check-cast v5, Ljava/util/List;

    .line 853
    invoke-static {v7, v5, v2}, Landroidx/datastore/preferences/protobuf/p3;->d(ILjava/util/List;Z)I

    .line 856
    move-result v5

    .line 857
    goto/16 :goto_2

    .line 859
    :pswitch_27
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 862
    move-result-object v5

    .line 863
    check-cast v5, Ljava/util/List;

    .line 865
    invoke-static {v7, v5, v2}, Landroidx/datastore/preferences/protobuf/p3;->x(ILjava/util/List;Z)I

    .line 868
    move-result v5

    .line 869
    goto/16 :goto_2

    .line 871
    :pswitch_28
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 874
    move-result-object v5

    .line 875
    check-cast v5, Ljava/util/List;

    .line 877
    invoke-static {v7, v5}, Landroidx/datastore/preferences/protobuf/p3;->c(ILjava/util/List;)I

    .line 880
    move-result v5

    .line 881
    goto/16 :goto_2

    .line 883
    :pswitch_29
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 886
    move-result-object v5

    .line 887
    check-cast v5, Ljava/util/List;

    .line 889
    invoke-direct {p0, v3}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 892
    move-result-object v6

    .line 893
    invoke-static {v7, v5, v6}, Landroidx/datastore/preferences/protobuf/p3;->r(ILjava/util/List;Landroidx/datastore/preferences/protobuf/n3;)I

    .line 896
    move-result v5

    .line 897
    goto/16 :goto_2

    .line 899
    :pswitch_2a
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 902
    move-result-object v5

    .line 903
    check-cast v5, Ljava/util/List;

    .line 905
    invoke-static {v7, v5}, Landroidx/datastore/preferences/protobuf/p3;->w(ILjava/util/List;)I

    .line 908
    move-result v5

    .line 909
    goto/16 :goto_2

    .line 911
    :pswitch_2b
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 914
    move-result-object v5

    .line 915
    check-cast v5, Ljava/util/List;

    .line 917
    invoke-static {v7, v5, v2}, Landroidx/datastore/preferences/protobuf/p3;->a(ILjava/util/List;Z)I

    .line 920
    move-result v5

    .line 921
    goto/16 :goto_2

    .line 923
    :pswitch_2c
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 926
    move-result-object v5

    .line 927
    check-cast v5, Ljava/util/List;

    .line 929
    invoke-static {v7, v5, v2}, Landroidx/datastore/preferences/protobuf/p3;->f(ILjava/util/List;Z)I

    .line 932
    move-result v5

    .line 933
    goto/16 :goto_2

    .line 935
    :pswitch_2d
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 938
    move-result-object v5

    .line 939
    check-cast v5, Ljava/util/List;

    .line 941
    invoke-static {v7, v5, v2}, Landroidx/datastore/preferences/protobuf/p3;->h(ILjava/util/List;Z)I

    .line 944
    move-result v5

    .line 945
    goto/16 :goto_2

    .line 947
    :pswitch_2e
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 950
    move-result-object v5

    .line 951
    check-cast v5, Ljava/util/List;

    .line 953
    invoke-static {v7, v5, v2}, Landroidx/datastore/preferences/protobuf/p3;->l(ILjava/util/List;Z)I

    .line 956
    move-result v5

    .line 957
    goto/16 :goto_2

    .line 959
    :pswitch_2f
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 962
    move-result-object v5

    .line 963
    check-cast v5, Ljava/util/List;

    .line 965
    invoke-static {v7, v5, v2}, Landroidx/datastore/preferences/protobuf/p3;->z(ILjava/util/List;Z)I

    .line 968
    move-result v5

    .line 969
    goto/16 :goto_2

    .line 971
    :pswitch_30
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 974
    move-result-object v5

    .line 975
    check-cast v5, Ljava/util/List;

    .line 977
    invoke-static {v7, v5, v2}, Landroidx/datastore/preferences/protobuf/p3;->n(ILjava/util/List;Z)I

    .line 980
    move-result v5

    .line 981
    goto/16 :goto_2

    .line 983
    :pswitch_31
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 986
    move-result-object v5

    .line 987
    check-cast v5, Ljava/util/List;

    .line 989
    invoke-static {v7, v5, v2}, Landroidx/datastore/preferences/protobuf/p3;->f(ILjava/util/List;Z)I

    .line 992
    move-result v5

    .line 993
    goto/16 :goto_2

    .line 995
    :pswitch_32
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 998
    move-result-object v5

    .line 999
    check-cast v5, Ljava/util/List;

    .line 1001
    invoke-static {v7, v5, v2}, Landroidx/datastore/preferences/protobuf/p3;->h(ILjava/util/List;Z)I

    .line 1004
    move-result v5

    .line 1005
    goto/16 :goto_2

    .line 1007
    :pswitch_33
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1010
    move-result v5

    .line 1011
    if-eqz v5, :cond_11

    .line 1013
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1016
    move-result-object v5

    .line 1017
    check-cast v5, Landroidx/datastore/preferences/protobuf/i2;

    .line 1019
    invoke-direct {p0, v3}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 1022
    move-result-object v6

    .line 1023
    invoke-static {v7, v5, v6}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->t0(ILandroidx/datastore/preferences/protobuf/i2;Landroidx/datastore/preferences/protobuf/n3;)I

    .line 1026
    move-result v5

    .line 1027
    goto/16 :goto_2

    .line 1029
    :pswitch_34
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1032
    move-result v5

    .line 1033
    if-eqz v5, :cond_11

    .line 1035
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 1038
    move-result-wide v5

    .line 1039
    invoke-static {v7, v5, v6}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->T0(IJ)I

    .line 1042
    move-result v5

    .line 1043
    goto/16 :goto_3

    .line 1045
    :pswitch_35
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1048
    move-result v5

    .line 1049
    if-eqz v5, :cond_11

    .line 1051
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 1054
    move-result v5

    .line 1055
    invoke-static {v7, v5}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->R0(II)I

    .line 1058
    move-result v5

    .line 1059
    goto/16 :goto_3

    .line 1061
    :pswitch_36
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1064
    move-result v5

    .line 1065
    if-eqz v5, :cond_11

    .line 1067
    invoke-static {v7, v11, v12}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->P0(IJ)I

    .line 1070
    move-result v5

    .line 1071
    goto/16 :goto_3

    .line 1073
    :pswitch_37
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1076
    move-result v5

    .line 1077
    if-eqz v5, :cond_11

    .line 1079
    invoke-static {v7, v2}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->N0(II)I

    .line 1082
    move-result v5

    .line 1083
    goto/16 :goto_3

    .line 1085
    :pswitch_38
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1088
    move-result v5

    .line 1089
    if-eqz v5, :cond_11

    .line 1091
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 1094
    move-result v5

    .line 1095
    invoke-static {v7, v5}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->k0(II)I

    .line 1098
    move-result v5

    .line 1099
    goto/16 :goto_3

    .line 1101
    :pswitch_39
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1104
    move-result v5

    .line 1105
    if-eqz v5, :cond_11

    .line 1107
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 1110
    move-result v5

    .line 1111
    invoke-static {v7, v5}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->Y0(II)I

    .line 1114
    move-result v5

    .line 1115
    goto/16 :goto_3

    .line 1117
    :pswitch_3a
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1120
    move-result v5

    .line 1121
    if-eqz v5, :cond_11

    .line 1123
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1126
    move-result-object v5

    .line 1127
    check-cast v5, Landroidx/datastore/preferences/protobuf/w;

    .line 1129
    invoke-static {v7, v5}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->g0(ILandroidx/datastore/preferences/protobuf/w;)I

    .line 1132
    move-result v5

    .line 1133
    goto/16 :goto_3

    .line 1135
    :pswitch_3b
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1138
    move-result v5

    .line 1139
    if-eqz v5, :cond_11

    .line 1141
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1144
    move-result-object v5

    .line 1145
    invoke-direct {p0, v3}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 1148
    move-result-object v6

    .line 1149
    invoke-static {v7, v5, v6}, Landroidx/datastore/preferences/protobuf/p3;->p(ILjava/lang/Object;Landroidx/datastore/preferences/protobuf/n3;)I

    .line 1152
    move-result v5

    .line 1153
    goto/16 :goto_2

    .line 1155
    :pswitch_3c
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1158
    move-result v5

    .line 1159
    if-eqz v5, :cond_11

    .line 1161
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1164
    move-result-object v5

    .line 1165
    instance-of v6, v5, Landroidx/datastore/preferences/protobuf/w;

    .line 1167
    if-eqz v6, :cond_10

    .line 1169
    check-cast v5, Landroidx/datastore/preferences/protobuf/w;

    .line 1171
    invoke-static {v7, v5}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->g0(ILandroidx/datastore/preferences/protobuf/w;)I

    .line 1174
    move-result v5

    .line 1175
    goto/16 :goto_4

    .line 1177
    :cond_10
    check-cast v5, Ljava/lang/String;

    .line 1179
    invoke-static {v7, v5}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->V0(ILjava/lang/String;)I

    .line 1182
    move-result v5

    .line 1183
    goto/16 :goto_4

    .line 1185
    :pswitch_3d
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1188
    move-result v5

    .line 1189
    if-eqz v5, :cond_11

    .line 1191
    invoke-static {v7, v13}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->a0(IZ)I

    .line 1194
    move-result v5

    .line 1195
    goto/16 :goto_3

    .line 1197
    :pswitch_3e
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1200
    move-result v5

    .line 1201
    if-eqz v5, :cond_11

    .line 1203
    invoke-static {v7, v2}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->m0(II)I

    .line 1206
    move-result v5

    .line 1207
    goto/16 :goto_3

    .line 1209
    :pswitch_3f
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1212
    move-result v5

    .line 1213
    if-eqz v5, :cond_11

    .line 1215
    invoke-static {v7, v11, v12}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->o0(IJ)I

    .line 1218
    move-result v5

    .line 1219
    goto/16 :goto_3

    .line 1221
    :pswitch_40
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1224
    move-result v5

    .line 1225
    if-eqz v5, :cond_11

    .line 1227
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 1230
    move-result v5

    .line 1231
    invoke-static {v7, v5}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->w0(II)I

    .line 1234
    move-result v5

    .line 1235
    goto/16 :goto_3

    .line 1237
    :pswitch_41
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1240
    move-result v5

    .line 1241
    if-eqz v5, :cond_11

    .line 1243
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 1246
    move-result-wide v5

    .line 1247
    invoke-static {v7, v5, v6}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->a1(IJ)I

    .line 1250
    move-result v5

    .line 1251
    goto/16 :goto_3

    .line 1253
    :pswitch_42
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1256
    move-result v5

    .line 1257
    if-eqz v5, :cond_11

    .line 1259
    invoke-static {p1, v9, v10}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 1262
    move-result-wide v5

    .line 1263
    invoke-static {v7, v5, v6}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->y0(IJ)I

    .line 1266
    move-result v5

    .line 1267
    goto/16 :goto_3

    .line 1269
    :pswitch_43
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1272
    move-result v5

    .line 1273
    if-eqz v5, :cond_11

    .line 1275
    invoke-static {v7, v8}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->q0(IF)I

    .line 1278
    move-result v5

    .line 1279
    goto/16 :goto_3

    .line 1281
    :pswitch_44
    invoke-direct {p0, p1, v3}, Landroidx/datastore/preferences/protobuf/o2;->B(Ljava/lang/Object;I)Z

    .line 1284
    move-result v5

    .line 1285
    if-eqz v5, :cond_11

    .line 1287
    const-wide/16 v5, 0x0

    .line 1289
    invoke-static {v7, v5, v6}, Landroidx/datastore/preferences/protobuf/CodedOutputStream;->i0(ID)I

    .line 1292
    move-result v5

    .line 1293
    goto/16 :goto_3

    .line 1295
    :cond_11
    :goto_5
    add-int/lit8 v3, v3, 0x3

    .line 1297
    goto/16 :goto_0

    .line 1299
    :cond_12
    iget-object v1, p0, Landroidx/datastore/preferences/protobuf/o2;->o:Landroidx/datastore/preferences/protobuf/m4;

    .line 1301
    invoke-direct {p0, v1, p1}, Landroidx/datastore/preferences/protobuf/o2;->y(Landroidx/datastore/preferences/protobuf/m4;Ljava/lang/Object;)I

    .line 1304
    move-result v0

    .line 1305
    add-int/2addr v4, v0

    .line 1306
    return v4

    .line 58
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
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

.method private x0(ILjava/lang/Object;Landroidx/datastore/preferences/protobuf/w4;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p2, Ljava/lang/String;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p2, Ljava/lang/String;

    .line 7
    invoke-interface {p3, p1, p2}, Landroidx/datastore/preferences/protobuf/w4;->e(ILjava/lang/String;)V

    .line 10
    return-void

    .line 11
    :cond_0
    check-cast p2, Landroidx/datastore/preferences/protobuf/w;

    .line 13
    invoke-interface {p3, p1, p2}, Landroidx/datastore/preferences/protobuf/w4;->N(ILandroidx/datastore/preferences/protobuf/w;)V

    .line 16
    return-void
.end method

.method private y(Landroidx/datastore/preferences/protobuf/m4;Ljava/lang/Object;)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<UT:",
            "Ljava/lang/Object;",
            "UB:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/datastore/preferences/protobuf/m4<",
            "TUT;TUB;>;TT;)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroidx/datastore/preferences/protobuf/m4;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p1, p2}, Landroidx/datastore/preferences/protobuf/m4;->h(Ljava/lang/Object;)I

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method private y0(Landroidx/datastore/preferences/protobuf/m4;Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/w4;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<UT:",
            "Ljava/lang/Object;",
            "UB:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/datastore/preferences/protobuf/m4<",
            "TUT;TUB;>;TT;",
            "Landroidx/datastore/preferences/protobuf/w4;",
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
    invoke-virtual {p1, p2}, Landroidx/datastore/preferences/protobuf/m4;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p1, p2, p3}, Landroidx/datastore/preferences/protobuf/m4;->t(Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/w4;)V

    .line 8
    return-void
.end method

.method private static z(Ljava/lang/Object;J)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;J)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method


# virtual methods
.method public a(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    const/4 v0, 0x0

    .line 5
    :goto_0
    iget-object v1, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 7
    array-length v1, v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 10
    invoke-direct {p0, p1, p2, v0}, Landroidx/datastore/preferences/protobuf/o2;->P(Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 13
    add-int/lit8 v0, v0, 0x3

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-boolean v0, p0, Landroidx/datastore/preferences/protobuf/o2;->h:Z

    .line 18
    if-nez v0, :cond_1

    .line 20
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/o2;->o:Landroidx/datastore/preferences/protobuf/m4;

    .line 22
    invoke-static {v0, p1, p2}, Landroidx/datastore/preferences/protobuf/p3;->J(Landroidx/datastore/preferences/protobuf/m4;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 25
    iget-boolean v0, p0, Landroidx/datastore/preferences/protobuf/o2;->f:Z

    .line 27
    if-eqz v0, :cond_1

    .line 29
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/o2;->p:Landroidx/datastore/preferences/protobuf/t0;

    .line 31
    invoke-static {v0, p1, p2}, Landroidx/datastore/preferences/protobuf/p3;->H(Landroidx/datastore/preferences/protobuf/t0;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 34
    :cond_1
    return-void
.end method

.method public final b(Ljava/lang/Object;)Z
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation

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
    iget v4, p0, Landroidx/datastore/preferences/protobuf/o2;->k:I

    .line 7
    const/4 v5, 0x1

    .line 8
    if-ge v2, v4, :cond_8

    .line 10
    iget-object v4, p0, Landroidx/datastore/preferences/protobuf/o2;->j:[I

    .line 12
    aget v4, v4, v2

    .line 14
    iget-object v6, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 16
    aget v6, v6, v4

    .line 18
    invoke-direct {p0, v4}, Landroidx/datastore/preferences/protobuf/o2;->s0(I)I

    .line 21
    move-result v7

    .line 22
    iget-boolean v8, p0, Landroidx/datastore/preferences/protobuf/o2;->h:Z

    .line 24
    if-nez v8, :cond_0

    .line 26
    iget-object v8, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 28
    add-int/lit8 v9, v4, 0x2

    .line 30
    aget v8, v8, v9

    .line 32
    const v9, 0xfffff

    .line 35
    and-int/2addr v9, v8

    .line 36
    ushr-int/lit8 v8, v8, 0x14

    .line 38
    shl-int/2addr v5, v8

    .line 39
    if-eq v9, v0, :cond_1

    .line 41
    sget-object v0, Landroidx/datastore/preferences/protobuf/o2;->z:Lsun/misc/Unsafe;

    .line 43
    int-to-long v10, v9

    .line 44
    invoke-virtual {v0, p1, v10, v11}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 47
    move-result v3

    .line 48
    move v0, v9

    .line 49
    goto :goto_1

    .line 50
    :cond_0
    move v5, v1

    .line 51
    :cond_1
    :goto_1
    invoke-static {v7}, Landroidx/datastore/preferences/protobuf/o2;->I(I)Z

    .line 54
    move-result v8

    .line 55
    if-eqz v8, :cond_2

    .line 57
    invoke-direct {p0, p1, v4, v3, v5}, Landroidx/datastore/preferences/protobuf/o2;->C(Ljava/lang/Object;III)Z

    .line 60
    move-result v8

    .line 61
    if-nez v8, :cond_2

    .line 63
    return v1

    .line 64
    :cond_2
    invoke-static {v7}, Landroidx/datastore/preferences/protobuf/o2;->r0(I)I

    .line 67
    move-result v8

    .line 68
    const/16 v9, 0x9

    .line 70
    if-eq v8, v9, :cond_6

    .line 72
    const/16 v9, 0x11

    .line 74
    if-eq v8, v9, :cond_6

    .line 76
    const/16 v5, 0x1b

    .line 78
    if-eq v8, v5, :cond_5

    .line 80
    const/16 v5, 0x3c

    .line 82
    if-eq v8, v5, :cond_4

    .line 84
    const/16 v5, 0x44

    .line 86
    if-eq v8, v5, :cond_4

    .line 88
    const/16 v5, 0x31

    .line 90
    if-eq v8, v5, :cond_5

    .line 92
    const/16 v5, 0x32

    .line 94
    if-eq v8, v5, :cond_3

    .line 96
    goto :goto_2

    .line 97
    :cond_3
    invoke-direct {p0, p1, v7, v4}, Landroidx/datastore/preferences/protobuf/o2;->F(Ljava/lang/Object;II)Z

    .line 100
    move-result v4

    .line 101
    if-nez v4, :cond_7

    .line 103
    return v1

    .line 104
    :cond_4
    invoke-direct {p0, p1, v6, v4}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 107
    move-result v5

    .line 108
    if-eqz v5, :cond_7

    .line 110
    invoke-direct {p0, v4}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 113
    move-result-object v4

    .line 114
    invoke-static {p1, v7, v4}, Landroidx/datastore/preferences/protobuf/o2;->D(Ljava/lang/Object;ILandroidx/datastore/preferences/protobuf/n3;)Z

    .line 117
    move-result v4

    .line 118
    if-nez v4, :cond_7

    .line 120
    return v1

    .line 121
    :cond_5
    invoke-direct {p0, p1, v7, v4}, Landroidx/datastore/preferences/protobuf/o2;->E(Ljava/lang/Object;II)Z

    .line 124
    move-result v4

    .line 125
    if-nez v4, :cond_7

    .line 127
    return v1

    .line 128
    :cond_6
    invoke-direct {p0, p1, v4, v3, v5}, Landroidx/datastore/preferences/protobuf/o2;->C(Ljava/lang/Object;III)Z

    .line 131
    move-result v5

    .line 132
    if-eqz v5, :cond_7

    .line 134
    invoke-direct {p0, v4}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    .line 137
    move-result-object v4

    .line 138
    invoke-static {p1, v7, v4}, Landroidx/datastore/preferences/protobuf/o2;->D(Ljava/lang/Object;ILandroidx/datastore/preferences/protobuf/n3;)Z

    .line 141
    move-result v4

    .line 142
    if-nez v4, :cond_7

    .line 144
    return v1

    .line 145
    :cond_7
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 147
    goto/16 :goto_0

    .line 149
    :cond_8
    iget-boolean v0, p0, Landroidx/datastore/preferences/protobuf/o2;->f:Z

    .line 151
    if-eqz v0, :cond_9

    .line 153
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/o2;->p:Landroidx/datastore/preferences/protobuf/t0;

    .line 155
    invoke-virtual {v0, p1}, Landroidx/datastore/preferences/protobuf/t0;->c(Ljava/lang/Object;)Landroidx/datastore/preferences/protobuf/c1;

    .line 158
    move-result-object p1

    .line 159
    invoke-virtual {p1}, Landroidx/datastore/preferences/protobuf/c1;->E()Z

    .line 162
    move-result p1

    .line 163
    if-nez p1, :cond_9

    .line 165
    return v1

    .line 166
    :cond_9
    return v5
.end method

.method public c(Ljava/lang/Object;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/datastore/preferences/protobuf/o2;->k:I

    .line 3
    :goto_0
    iget v1, p0, Landroidx/datastore/preferences/protobuf/o2;->l:I

    .line 5
    if-ge v0, v1, :cond_1

    .line 7
    iget-object v1, p0, Landroidx/datastore/preferences/protobuf/o2;->j:[I

    .line 9
    aget v1, v1, v0

    .line 11
    invoke-direct {p0, v1}, Landroidx/datastore/preferences/protobuf/o2;->s0(I)I

    .line 14
    move-result v1

    .line 15
    const v2, 0xfffff

    .line 18
    and-int/2addr v1, v2

    .line 19
    int-to-long v1, v1

    .line 20
    invoke-static {p1, v1, v2}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 23
    move-result-object v3

    .line 24
    if-nez v3, :cond_0

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    iget-object v4, p0, Landroidx/datastore/preferences/protobuf/o2;->q:Landroidx/datastore/preferences/protobuf/d2;

    .line 29
    invoke-interface {v4, v3}, Landroidx/datastore/preferences/protobuf/d2;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    move-result-object v3

    .line 33
    invoke-static {p1, v1, v2, v3}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 36
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/o2;->j:[I

    .line 41
    array-length v0, v0

    .line 42
    :goto_2
    if-ge v1, v0, :cond_2

    .line 44
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->n:Landroidx/datastore/preferences/protobuf/w1;

    .line 46
    iget-object v3, p0, Landroidx/datastore/preferences/protobuf/o2;->j:[I

    .line 48
    aget v3, v3, v1

    .line 50
    int-to-long v3, v3

    .line 51
    invoke-virtual {v2, p1, v3, v4}, Landroidx/datastore/preferences/protobuf/w1;->c(Ljava/lang/Object;J)V

    .line 54
    add-int/lit8 v1, v1, 0x1

    .line 56
    goto :goto_2

    .line 57
    :cond_2
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/o2;->o:Landroidx/datastore/preferences/protobuf/m4;

    .line 59
    invoke-virtual {v0, p1}, Landroidx/datastore/preferences/protobuf/m4;->j(Ljava/lang/Object;)V

    .line 62
    iget-boolean v0, p0, Landroidx/datastore/preferences/protobuf/o2;->f:Z

    .line 64
    if-eqz v0, :cond_3

    .line 66
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/o2;->p:Landroidx/datastore/preferences/protobuf/t0;

    .line 68
    invoke-virtual {v0, p1}, Landroidx/datastore/preferences/protobuf/t0;->f(Ljava/lang/Object;)V

    .line 71
    :cond_3
    return-void
.end method

.method c0(Ljava/lang/Object;[BIIILandroidx/datastore/preferences/protobuf/l$b;)I
    .locals 24
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;[BIII",
            "Landroidx/datastore/preferences/protobuf/l$b;",
            ")I"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move/from16 v4, p4

    move-object/from16 v7, p6

    .line 1
    sget-object v8, Landroidx/datastore/preferences/protobuf/o2;->z:Lsun/misc/Unsafe;

    const/4 v9, -0x1

    const/16 v16, 0x0

    move/from16 v3, p3

    move v5, v9

    move v10, v5

    move/from16 v6, v16

    move v11, v6

    move v12, v11

    :goto_0
    if-ge v3, v4, :cond_1f

    add-int/lit8 v12, v3, 0x1

    .line 2
    aget-byte v3, v2, v3

    if-gez v3, :cond_0

    .line 3
    invoke-static {v3, v2, v12, v7}, Landroidx/datastore/preferences/protobuf/l;->H(I[BILandroidx/datastore/preferences/protobuf/l$b;)I

    move-result v12

    .line 4
    iget v3, v7, Landroidx/datastore/preferences/protobuf/l$b;->a:I

    :cond_0
    move/from16 v22, v12

    move v12, v3

    move/from16 v3, v22

    ushr-int/lit8 v13, v12, 0x3

    and-int/lit8 v7, v12, 0x7

    const/4 v14, 0x3

    if-le v13, v5, :cond_1

    .line 5
    div-int/2addr v6, v14

    invoke-direct {v0, v13, v6}, Landroidx/datastore/preferences/protobuf/o2;->g0(II)I

    move-result v5

    goto :goto_1

    .line 6
    :cond_1
    invoke-direct {v0, v13}, Landroidx/datastore/preferences/protobuf/o2;->f0(I)I

    move-result v5

    :goto_1
    if-ne v5, v9, :cond_2

    move/from16 v14, p5

    move v2, v3

    move-object/from16 v18, v8

    move v15, v9

    move v5, v12

    move/from16 v20, v13

    move/from16 v8, v16

    move-object/from16 v13, p6

    :goto_2
    move-object v9, v0

    goto/16 :goto_19

    .line 7
    :cond_2
    iget-object v6, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    add-int/lit8 v17, v5, 0x1

    aget v6, v6, v17

    .line 8
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->r0(I)I

    move-result v14

    const v17, 0xfffff

    and-int v9, v6, v17

    move/from16 v19, v12

    move/from16 v20, v13

    int-to-long v12, v9

    const/16 v9, 0x11

    if-gt v14, v9, :cond_12

    .line 9
    iget-object v9, v0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    add-int/lit8 v21, v5, 0x2

    aget v9, v9, v21

    ushr-int/lit8 v21, v9, 0x14

    const/4 v2, 0x1

    shl-int v21, v2, v21

    and-int v9, v9, v17

    if-eq v9, v10, :cond_4

    const/4 v15, -0x1

    move/from16 v17, v3

    if-eq v10, v15, :cond_3

    int-to-long v2, v10

    .line 10
    invoke-virtual {v8, v1, v2, v3, v11}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    :cond_3
    int-to-long v2, v9

    .line 11
    invoke-virtual {v8, v1, v2, v3}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v2

    move v11, v2

    move v10, v9

    goto :goto_3

    :cond_4
    move/from16 v17, v3

    const/4 v15, -0x1

    :goto_3
    const/4 v2, 0x5

    packed-switch v14, :pswitch_data_0

    move-object/from16 v14, p2

    move v9, v5

    move-object v3, v8

    move/from16 p3, v10

    move/from16 v10, v17

    move/from16 v5, v19

    move v8, v4

    :goto_4
    move/from16 v17, v11

    goto/16 :goto_12

    :pswitch_0
    const/4 v2, 0x3

    if-ne v7, v2, :cond_6

    shl-int/lit8 v2, v20, 0x3

    or-int/lit8 v6, v2, 0x4

    .line 12
    invoke-direct {v0, v5}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    move-result-object v2

    move-object/from16 v3, p2

    move-object/from16 v7, p6

    move v9, v5

    move v5, v4

    move/from16 v4, v17

    .line 13
    invoke-static/range {v2 .. v7}, Landroidx/datastore/preferences/protobuf/l;->n(Landroidx/datastore/preferences/protobuf/n3;[BIIILandroidx/datastore/preferences/protobuf/l$b;)I

    move-result v2

    move-object v14, v3

    move-object v3, v7

    and-int v4, v11, v21

    if-nez v4, :cond_5

    .line 14
    iget-object v4, v3, Landroidx/datastore/preferences/protobuf/l$b;->c:Ljava/lang/Object;

    invoke-virtual {v8, v1, v12, v13, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    goto :goto_5

    .line 15
    :cond_5
    invoke-virtual {v8, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v4

    iget-object v5, v3, Landroidx/datastore/preferences/protobuf/l$b;->c:Ljava/lang/Object;

    .line 16
    invoke-static {v4, v5}, Landroidx/datastore/preferences/protobuf/p1;->v(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    .line 17
    invoke-virtual {v8, v1, v12, v13, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    :goto_5
    or-int v11, v11, v21

    move/from16 v4, p4

    move-object v7, v3

    move v6, v9

    move v9, v15

    move/from16 v12, v19

    move/from16 v5, v20

    :goto_6
    move v3, v2

    move-object v2, v14

    goto/16 :goto_0

    :cond_6
    move-object/from16 v14, p2

    move-object/from16 v3, p6

    move v9, v5

    move-object v3, v8

    move/from16 p3, v10

    move/from16 v10, v17

    move/from16 v5, v19

    move/from16 v8, p4

    goto :goto_4

    :pswitch_1
    move-object/from16 v14, p2

    move-object/from16 v3, p6

    move v9, v5

    move/from16 v4, v17

    if-nez v7, :cond_7

    .line 18
    invoke-static {v14, v4, v3}, Landroidx/datastore/preferences/protobuf/l;->L([BILandroidx/datastore/preferences/protobuf/l$b;)I

    move-result v7

    .line 19
    iget-wide v4, v3, Landroidx/datastore/preferences/protobuf/l$b;->b:J

    .line 20
    invoke-static {v4, v5}, Landroidx/datastore/preferences/protobuf/z;->c(J)J

    move-result-wide v5

    move-wide/from16 v22, v12

    move-object v13, v3

    move-wide/from16 v3, v22

    move-object v2, v1

    move-object v1, v8

    move/from16 v8, p4

    .line 21
    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    move-object v3, v1

    move-object v1, v2

    or-int v11, v11, v21

    move v4, v8

    move v6, v9

    move-object v2, v14

    move v9, v15

    move/from16 v12, v19

    :goto_7
    move/from16 v5, v20

    move-object v8, v3

    move v3, v7

    move-object v7, v13

    goto/16 :goto_0

    :cond_7
    move-object v13, v3

    move-object v3, v8

    move/from16 v8, p4

    :cond_8
    move/from16 p3, v10

    move/from16 v17, v11

    move/from16 v5, v19

    :goto_8
    move v10, v4

    goto/16 :goto_12

    :pswitch_2
    move-object/from16 v14, p2

    move v9, v5

    move-object v3, v8

    move-wide v5, v12

    move-object/from16 v13, p6

    move v8, v4

    move/from16 v4, v17

    if-nez v7, :cond_8

    .line 22
    invoke-static {v14, v4, v13}, Landroidx/datastore/preferences/protobuf/l;->I([BILandroidx/datastore/preferences/protobuf/l$b;)I

    move-result v2

    .line 23
    iget v4, v13, Landroidx/datastore/preferences/protobuf/l$b;->a:I

    .line 24
    invoke-static {v4}, Landroidx/datastore/preferences/protobuf/z;->b(I)I

    move-result v4

    .line 25
    invoke-virtual {v3, v1, v5, v6, v4}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    or-int v11, v11, v21

    move v4, v8

    move v6, v9

    move-object v7, v13

    move v9, v15

    move/from16 v12, v19

    :goto_9
    move/from16 v5, v20

    move-object v8, v3

    goto :goto_6

    :pswitch_3
    move-object/from16 v14, p2

    move v9, v5

    move-object v3, v8

    move-wide v5, v12

    move-object/from16 v13, p6

    move v8, v4

    move/from16 v4, v17

    if-nez v7, :cond_8

    .line 26
    invoke-static {v14, v4, v13}, Landroidx/datastore/preferences/protobuf/l;->I([BILandroidx/datastore/preferences/protobuf/l$b;)I

    move-result v2

    .line 27
    iget v4, v13, Landroidx/datastore/preferences/protobuf/l$b;->a:I

    .line 28
    invoke-direct {v0, v9}, Landroidx/datastore/preferences/protobuf/o2;->r(I)Landroidx/datastore/preferences/protobuf/p1$e;

    move-result-object v7

    if-eqz v7, :cond_9

    .line 29
    invoke-interface {v7, v4}, Landroidx/datastore/preferences/protobuf/p1$e;->a(I)Z

    move-result v7

    if-eqz v7, :cond_a

    :cond_9
    move/from16 v12, v19

    goto :goto_c

    .line 30
    :cond_a
    invoke-static {v1}, Landroidx/datastore/preferences/protobuf/o2;->u(Ljava/lang/Object;)Landroidx/datastore/preferences/protobuf/n4;

    move-result-object v5

    int-to-long v6, v4

    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    move/from16 v12, v19

    invoke-virtual {v5, v12, v4}, Landroidx/datastore/preferences/protobuf/n4;->r(ILjava/lang/Object;)V

    :goto_a
    move v4, v8

    move v6, v9

    move-object v7, v13

    :goto_b
    move v9, v15

    goto :goto_9

    .line 31
    :goto_c
    invoke-virtual {v3, v1, v5, v6, v4}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    :goto_d
    or-int v11, v11, v21

    goto :goto_a

    :pswitch_4
    move-object/from16 v14, p2

    move v9, v5

    move-object v3, v8

    move-wide v5, v12

    move/from16 v12, v19

    const/4 v2, 0x2

    move-object/from16 v13, p6

    move v8, v4

    move/from16 v4, v17

    if-ne v7, v2, :cond_b

    .line 32
    invoke-static {v14, v4, v13}, Landroidx/datastore/preferences/protobuf/l;->b([BILandroidx/datastore/preferences/protobuf/l$b;)I

    move-result v2

    .line 33
    iget-object v4, v13, Landroidx/datastore/preferences/protobuf/l$b;->c:Ljava/lang/Object;

    invoke-virtual {v3, v1, v5, v6, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    goto :goto_d

    :cond_b
    move/from16 p3, v10

    move/from16 v17, v11

    move v5, v12

    goto/16 :goto_8

    :pswitch_5
    move-object/from16 v14, p2

    move v9, v5

    move-object v3, v8

    move-wide v5, v12

    move/from16 v12, v19

    const/4 v2, 0x2

    move-object/from16 v13, p6

    move v8, v4

    move/from16 v4, v17

    if-ne v7, v2, :cond_b

    .line 34
    invoke-direct {v0, v9}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    move-result-object v2

    .line 35
    invoke-static {v2, v14, v4, v8, v13}, Landroidx/datastore/preferences/protobuf/l;->p(Landroidx/datastore/preferences/protobuf/n3;[BIILandroidx/datastore/preferences/protobuf/l$b;)I

    move-result v2

    and-int v4, v11, v21

    if-nez v4, :cond_c

    .line 36
    iget-object v4, v13, Landroidx/datastore/preferences/protobuf/l$b;->c:Ljava/lang/Object;

    invoke-virtual {v3, v1, v5, v6, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    goto :goto_d

    .line 37
    :cond_c
    invoke-virtual {v3, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v4

    iget-object v7, v13, Landroidx/datastore/preferences/protobuf/l$b;->c:Ljava/lang/Object;

    .line 38
    invoke-static {v4, v7}, Landroidx/datastore/preferences/protobuf/p1;->v(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    .line 39
    invoke-virtual {v3, v1, v5, v6, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    goto :goto_d

    :pswitch_6
    move-object/from16 v14, p2

    move v9, v5

    move-object v3, v8

    move/from16 p3, v10

    const/4 v2, 0x2

    move v8, v4

    move/from16 v4, v17

    move/from16 v17, v11

    move-wide v10, v12

    move/from16 v12, v19

    move-object/from16 v13, p6

    if-ne v7, v2, :cond_e

    const/high16 v2, 0x20000000

    and-int/2addr v2, v6

    if-nez v2, :cond_d

    .line 40
    invoke-static {v14, v4, v13}, Landroidx/datastore/preferences/protobuf/l;->C([BILandroidx/datastore/preferences/protobuf/l$b;)I

    move-result v2

    goto :goto_e

    .line 41
    :cond_d
    invoke-static {v14, v4, v13}, Landroidx/datastore/preferences/protobuf/l;->F([BILandroidx/datastore/preferences/protobuf/l$b;)I

    move-result v2

    .line 42
    :goto_e
    iget-object v4, v13, Landroidx/datastore/preferences/protobuf/l$b;->c:Ljava/lang/Object;

    invoke-virtual {v3, v1, v10, v11, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    :goto_f
    or-int v11, v17, v21

    move/from16 v10, p3

    goto/16 :goto_a

    :cond_e
    move v10, v4

    :cond_f
    move v5, v12

    goto/16 :goto_12

    :pswitch_7
    move-object/from16 v14, p2

    move v9, v5

    move-object v3, v8

    move/from16 p3, v10

    move v8, v4

    move/from16 v4, v17

    move/from16 v17, v11

    move-wide v10, v12

    move/from16 v12, v19

    move-object/from16 v13, p6

    if-nez v7, :cond_e

    .line 43
    invoke-static {v14, v4, v13}, Landroidx/datastore/preferences/protobuf/l;->L([BILandroidx/datastore/preferences/protobuf/l$b;)I

    move-result v2

    .line 44
    iget-wide v4, v13, Landroidx/datastore/preferences/protobuf/l$b;->b:J

    const-wide/16 v6, 0x0

    cmp-long v4, v4, v6

    if-eqz v4, :cond_10

    const/4 v4, 0x1

    goto :goto_10

    :cond_10
    move/from16 v4, v16

    :goto_10
    invoke-static {v1, v10, v11, v4}, Landroidx/datastore/preferences/protobuf/q4;->X(Ljava/lang/Object;JZ)V

    goto :goto_f

    :pswitch_8
    move-object/from16 v14, p2

    move v9, v5

    move-object v3, v8

    move/from16 p3, v10

    move v8, v4

    move/from16 v4, v17

    move/from16 v17, v11

    move-wide v10, v12

    move/from16 v12, v19

    move-object/from16 v13, p6

    if-ne v7, v2, :cond_e

    .line 45
    invoke-static {v14, v4}, Landroidx/datastore/preferences/protobuf/l;->h([BI)I

    move-result v2

    invoke-virtual {v3, v1, v10, v11, v2}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    add-int/lit8 v2, v4, 0x4

    goto :goto_f

    :pswitch_9
    move-object/from16 v14, p2

    move v9, v5

    move-object v3, v8

    move/from16 p3, v10

    const/4 v2, 0x1

    move v8, v4

    move/from16 v4, v17

    move/from16 v17, v11

    move-wide v10, v12

    move/from16 v12, v19

    move-object/from16 v13, p6

    if-ne v7, v2, :cond_e

    .line 46
    invoke-static {v14, v4}, Landroidx/datastore/preferences/protobuf/l;->j([BI)J

    move-result-wide v5

    move-object v2, v1

    move-object v1, v3

    move-wide/from16 v22, v10

    move v10, v4

    move-wide/from16 v3, v22

    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    move-object v3, v1

    move-object v1, v2

    add-int/lit8 v2, v10, 0x8

    goto :goto_f

    :pswitch_a
    move-object/from16 v14, p2

    move v9, v5

    move-object v3, v8

    move/from16 p3, v10

    move-wide v5, v12

    move/from16 v10, v17

    move/from16 v12, v19

    move-object/from16 v13, p6

    move v8, v4

    move/from16 v17, v11

    if-nez v7, :cond_f

    .line 47
    invoke-static {v14, v10, v13}, Landroidx/datastore/preferences/protobuf/l;->I([BILandroidx/datastore/preferences/protobuf/l$b;)I

    move-result v2

    .line 48
    iget v4, v13, Landroidx/datastore/preferences/protobuf/l$b;->a:I

    invoke-virtual {v3, v1, v5, v6, v4}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto/16 :goto_f

    :pswitch_b
    move-object/from16 v14, p2

    move v9, v5

    move-object v3, v8

    move/from16 p3, v10

    move-wide v5, v12

    move/from16 v10, v17

    move/from16 v12, v19

    move-object/from16 v13, p6

    move v8, v4

    move/from16 v17, v11

    if-nez v7, :cond_f

    .line 49
    invoke-static {v14, v10, v13}, Landroidx/datastore/preferences/protobuf/l;->L([BILandroidx/datastore/preferences/protobuf/l$b;)I

    move-result v7

    move-wide v10, v5

    .line 50
    iget-wide v5, v13, Landroidx/datastore/preferences/protobuf/l$b;->b:J

    move-object v2, v1

    move-object v1, v3

    move-wide v3, v10

    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    move-object v3, v1

    move-object v1, v2

    or-int v11, v17, v21

    move/from16 v10, p3

    move v4, v8

    move v6, v9

    move-object v2, v14

    move v9, v15

    goto/16 :goto_7

    :pswitch_c
    move-object/from16 v14, p2

    move v9, v5

    move-object v3, v8

    move/from16 p3, v10

    move/from16 v10, v17

    move/from16 v5, v19

    move v8, v4

    move/from16 v17, v11

    if-ne v7, v2, :cond_11

    .line 51
    invoke-static {v14, v10}, Landroidx/datastore/preferences/protobuf/l;->h([BI)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    .line 52
    invoke-static {v1, v12, v13, v2}, Landroidx/datastore/preferences/protobuf/q4;->i0(Ljava/lang/Object;JF)V

    add-int/lit8 v2, v10, 0x4

    :goto_11
    or-int v11, v17, v21

    move/from16 v10, p3

    move-object/from16 v7, p6

    move v12, v5

    move v4, v8

    move v6, v9

    goto/16 :goto_b

    :pswitch_d
    move-object/from16 v14, p2

    move v9, v5

    move-object v3, v8

    move/from16 p3, v10

    move/from16 v10, v17

    move/from16 v5, v19

    const/4 v2, 0x1

    move v8, v4

    move/from16 v17, v11

    if-ne v7, v2, :cond_11

    .line 53
    invoke-static {v14, v10}, Landroidx/datastore/preferences/protobuf/l;->j([BI)J

    move-result-wide v6

    invoke-static {v6, v7}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v6

    .line 54
    invoke-static {v1, v12, v13, v6, v7}, Landroidx/datastore/preferences/protobuf/q4;->g0(Ljava/lang/Object;JD)V

    add-int/lit8 v2, v10, 0x8

    goto :goto_11

    :cond_11
    :goto_12
    move/from16 v14, p5

    move-object/from16 v13, p6

    move-object/from16 v18, v3

    move v8, v9

    move v2, v10

    move/from16 v11, v17

    move/from16 v10, p3

    goto/16 :goto_2

    :cond_12
    move v9, v4

    move v4, v3

    move-object v3, v8

    move v8, v9

    move v9, v5

    move/from16 v5, v19

    const/4 v15, -0x1

    const/16 v2, 0x1b

    if-ne v14, v2, :cond_16

    const/4 v2, 0x2

    if-ne v7, v2, :cond_15

    .line 55
    invoke-virtual {v3, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/datastore/preferences/protobuf/p1$k;

    .line 56
    invoke-interface {v2}, Landroidx/datastore/preferences/protobuf/p1$k;->b0()Z

    move-result v6

    if-nez v6, :cond_14

    .line 57
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v6

    if-nez v6, :cond_13

    const/16 v6, 0xa

    goto :goto_13

    :cond_13
    mul-int/lit8 v6, v6, 0x2

    .line 58
    :goto_13
    invoke-interface {v2, v6}, Landroidx/datastore/preferences/protobuf/p1$k;->a(I)Landroidx/datastore/preferences/protobuf/p1$k;

    move-result-object v2

    .line 59
    invoke-virtual {v3, v1, v12, v13, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    :cond_14
    move-object v6, v2

    .line 60
    invoke-direct {v0, v9}, Landroidx/datastore/preferences/protobuf/o2;->t(I)Landroidx/datastore/preferences/protobuf/n3;

    move-result-object v1

    move-object/from16 v7, p6

    move v2, v5

    move v5, v8

    move-object v8, v3

    move-object/from16 v3, p2

    .line 61
    invoke-static/range {v1 .. v7}, Landroidx/datastore/preferences/protobuf/l;->q(Landroidx/datastore/preferences/protobuf/n3;I[BIILandroidx/datastore/preferences/protobuf/p1$k;Landroidx/datastore/preferences/protobuf/l$b;)I

    move-result v1

    move v5, v2

    move-object/from16 v2, p2

    move/from16 v4, p4

    move v3, v1

    move v12, v5

    move v6, v9

    move v9, v15

    move/from16 v5, v20

    move-object/from16 v1, p1

    goto/16 :goto_0

    :cond_15
    move-object/from16 v18, v3

    move v12, v5

    move v8, v9

    move/from16 p3, v10

    move/from16 v17, v11

    goto/16 :goto_18

    :cond_16
    move-object v8, v3

    const/16 v1, 0x31

    if-gt v14, v1, :cond_18

    move-object v3, v8

    move v8, v9

    move v1, v10

    int-to-long v9, v6

    move-object/from16 v2, p2

    move/from16 p3, v1

    move-object/from16 v18, v3

    move v3, v4

    move/from16 v17, v11

    move v11, v14

    move/from16 v6, v20

    move-object/from16 v1, p1

    move/from16 v4, p4

    move-object/from16 v14, p6

    .line 62
    invoke-direct/range {v0 .. v14}, Landroidx/datastore/preferences/protobuf/o2;->e0(Ljava/lang/Object;[BIIIIIIJIJLandroidx/datastore/preferences/protobuf/l$b;)I

    move-result v7

    move v4, v3

    move v12, v5

    if-eq v7, v4, :cond_17

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move/from16 v10, p3

    move/from16 v4, p4

    move v3, v7

    move v6, v8

    move v9, v15

    move/from16 v11, v17

    move-object/from16 v8, v18

    move/from16 v5, v20

    move-object/from16 v7, p6

    goto/16 :goto_0

    :cond_17
    move-object/from16 v9, p0

    move/from16 v10, p3

    move/from16 v14, p5

    move-object/from16 v13, p6

    move v2, v7

    :goto_14
    move v5, v12

    :goto_15
    move/from16 v11, v17

    goto/16 :goto_19

    :cond_18
    move-object/from16 v18, v8

    move v8, v9

    move/from16 p3, v10

    move/from16 v17, v11

    move-wide v10, v12

    move v9, v14

    move v12, v5

    const/16 v0, 0x32

    if-ne v9, v0, :cond_1b

    const/4 v2, 0x2

    if-ne v7, v2, :cond_1a

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move v3, v4

    move v5, v8

    move-wide v6, v10

    move/from16 v4, p4

    move-object/from16 v8, p6

    .line 63
    invoke-direct/range {v0 .. v8}, Landroidx/datastore/preferences/protobuf/o2;->a0(Ljava/lang/Object;[BIIIJLandroidx/datastore/preferences/protobuf/l$b;)I

    move-result v6

    move v4, v3

    move v8, v5

    if-eq v6, v4, :cond_19

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move/from16 v10, p3

    move/from16 v4, p4

    move-object/from16 v7, p6

    move v3, v6

    move v6, v8

    :goto_16
    move v9, v15

    move/from16 v11, v17

    :goto_17
    move-object/from16 v8, v18

    move/from16 v5, v20

    goto/16 :goto_0

    :cond_19
    move-object/from16 v9, p0

    move/from16 v10, p3

    move/from16 v14, p5

    move-object/from16 v13, p6

    move v2, v6

    goto :goto_14

    :cond_1a
    :goto_18
    move-object/from16 v9, p0

    move/from16 v10, p3

    move/from16 v14, p5

    move-object/from16 v13, p6

    move v2, v4

    goto :goto_14

    :cond_1b
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v13, p6

    move v3, v4

    move v5, v12

    move/from16 v4, p4

    move v12, v8

    move v8, v6

    move/from16 v6, v20

    .line 64
    invoke-direct/range {v0 .. v13}, Landroidx/datastore/preferences/protobuf/o2;->b0(Ljava/lang/Object;[BIIIIIIIJILandroidx/datastore/preferences/protobuf/l$b;)I

    move-result v7

    move-object v9, v0

    move v4, v3

    move v8, v12

    if-eq v7, v4, :cond_1c

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move/from16 v10, p3

    move/from16 v4, p4

    move v12, v5

    move v3, v7

    move v6, v8

    move-object v0, v9

    move-object v7, v13

    goto :goto_16

    :cond_1c
    move/from16 v10, p3

    move/from16 v14, p5

    move v2, v7

    goto/16 :goto_15

    :goto_19
    if-ne v5, v14, :cond_1d

    if-eqz v14, :cond_1d

    move-object/from16 v6, p1

    move/from16 v4, p4

    move v3, v2

    move v12, v5

    goto/16 :goto_1c

    .line 65
    :cond_1d
    iget-boolean v0, v9, Landroidx/datastore/preferences/protobuf/o2;->f:Z

    if-eqz v0, :cond_1e

    iget-object v0, v13, Landroidx/datastore/preferences/protobuf/l$b;->d:Landroidx/datastore/preferences/protobuf/s0;

    .line 66
    invoke-static {}, Landroidx/datastore/preferences/protobuf/s0;->d()Landroidx/datastore/preferences/protobuf/s0;

    move-result-object v1

    if-eq v0, v1, :cond_1e

    move v12, v5

    .line 67
    iget-object v5, v9, Landroidx/datastore/preferences/protobuf/o2;->e:Landroidx/datastore/preferences/protobuf/i2;

    iget-object v6, v9, Landroidx/datastore/preferences/protobuf/o2;->o:Landroidx/datastore/preferences/protobuf/m4;

    move-object/from16 v4, p1

    move-object/from16 v1, p2

    move/from16 v3, p4

    move v0, v12

    move-object v7, v13

    invoke-static/range {v0 .. v7}, Landroidx/datastore/preferences/protobuf/l;->g(I[BIILjava/lang/Object;Landroidx/datastore/preferences/protobuf/i2;Landroidx/datastore/preferences/protobuf/m4;Landroidx/datastore/preferences/protobuf/l$b;)I

    move-result v2

    move-object v6, v4

    move/from16 v4, p4

    :goto_1a
    move v5, v0

    move v3, v2

    goto :goto_1b

    :cond_1e
    move-object/from16 v6, p1

    .line 68
    invoke-static {v6}, Landroidx/datastore/preferences/protobuf/o2;->u(Ljava/lang/Object;)Landroidx/datastore/preferences/protobuf/n4;

    move-result-object v4

    move-object/from16 v1, p2

    move/from16 v3, p4

    move v0, v5

    move-object/from16 v5, p6

    .line 69
    invoke-static/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/l;->G(I[BIILandroidx/datastore/preferences/protobuf/n4;Landroidx/datastore/preferences/protobuf/l$b;)I

    move-result v2

    move v4, v3

    goto :goto_1a

    :goto_1b
    move-object/from16 v2, p2

    move-object/from16 v7, p6

    move v12, v5

    move-object v1, v6

    move v6, v8

    move-object v0, v9

    move v9, v15

    goto/16 :goto_17

    :cond_1f
    move/from16 v14, p5

    move-object v6, v1

    move-object/from16 v18, v8

    move v15, v9

    move/from16 p3, v10

    move/from16 v17, v11

    move-object v9, v0

    :goto_1c
    if-eq v10, v15, :cond_20

    int-to-long v0, v10

    move-object/from16 v8, v18

    .line 70
    invoke-virtual {v8, v6, v0, v1, v11}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 71
    :cond_20
    iget v0, v9, Landroidx/datastore/preferences/protobuf/o2;->k:I

    const/4 v1, 0x0

    :goto_1d
    iget v2, v9, Landroidx/datastore/preferences/protobuf/o2;->l:I

    if-ge v0, v2, :cond_21

    .line 72
    iget-object v2, v9, Landroidx/datastore/preferences/protobuf/o2;->j:[I

    aget v2, v2, v0

    iget-object v5, v9, Landroidx/datastore/preferences/protobuf/o2;->o:Landroidx/datastore/preferences/protobuf/m4;

    .line 73
    invoke-direct {v9, v6, v2, v1, v5}, Landroidx/datastore/preferences/protobuf/o2;->o(Ljava/lang/Object;ILjava/lang/Object;Landroidx/datastore/preferences/protobuf/m4;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/datastore/preferences/protobuf/n4;

    add-int/lit8 v0, v0, 0x1

    goto :goto_1d

    :cond_21
    if-eqz v1, :cond_22

    .line 74
    iget-object v0, v9, Landroidx/datastore/preferences/protobuf/o2;->o:Landroidx/datastore/preferences/protobuf/m4;

    .line 75
    invoke-virtual {v0, v6, v1}, Landroidx/datastore/preferences/protobuf/m4;->o(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_22
    if-nez v14, :cond_24

    if-ne v3, v4, :cond_23

    goto :goto_1e

    .line 76
    :cond_23
    invoke-static {}, Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;->h()Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;

    move-result-object v0

    throw v0

    :cond_24
    if-gt v3, v4, :cond_25

    if-ne v12, v14, :cond_25

    :goto_1e
    return v3

    .line 77
    :cond_25
    invoke-static {}, Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;->h()Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;

    move-result-object v0

    throw v0

    .line 11
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_a
        :pswitch_3
        :pswitch_8
        :pswitch_9
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public d(Ljava/lang/Object;)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)I"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/datastore/preferences/protobuf/o2;->h:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-direct {p0, p1}, Landroidx/datastore/preferences/protobuf/o2;->x(Ljava/lang/Object;)I

    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    invoke-direct {p0, p1}, Landroidx/datastore/preferences/protobuf/o2;->w(Ljava/lang/Object;)I

    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public e()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/o2;->m:Landroidx/datastore/preferences/protobuf/v2;

    .line 3
    iget-object v1, p0, Landroidx/datastore/preferences/protobuf/o2;->e:Landroidx/datastore/preferences/protobuf/i2;

    .line 5
    invoke-interface {v0, v1}, Landroidx/datastore/preferences/protobuf/v2;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public equals(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 3
    array-length v0, v0

    .line 4
    const/4 v1, 0x0

    .line 5
    move v2, v1

    .line 6
    :goto_0
    if-ge v2, v0, :cond_1

    .line 8
    invoke-direct {p0, p1, p2, v2}, Landroidx/datastore/preferences/protobuf/o2;->n(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 11
    move-result v3

    .line 12
    if-nez v3, :cond_0

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    add-int/lit8 v2, v2, 0x3

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/o2;->o:Landroidx/datastore/preferences/protobuf/m4;

    .line 20
    invoke-virtual {v0, p1}, Landroidx/datastore/preferences/protobuf/m4;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    move-result-object v0

    .line 24
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->o:Landroidx/datastore/preferences/protobuf/m4;

    .line 26
    invoke-virtual {v2, p2}, Landroidx/datastore/preferences/protobuf/m4;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_2

    .line 36
    :goto_1
    return v1

    .line 37
    :cond_2
    iget-boolean v0, p0, Landroidx/datastore/preferences/protobuf/o2;->f:Z

    .line 39
    if-eqz v0, :cond_3

    .line 41
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/o2;->p:Landroidx/datastore/preferences/protobuf/t0;

    .line 43
    invoke-virtual {v0, p1}, Landroidx/datastore/preferences/protobuf/t0;->c(Ljava/lang/Object;)Landroidx/datastore/preferences/protobuf/c1;

    .line 46
    move-result-object p1

    .line 47
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/o2;->p:Landroidx/datastore/preferences/protobuf/t0;

    .line 49
    invoke-virtual {v0, p2}, Landroidx/datastore/preferences/protobuf/t0;->c(Ljava/lang/Object;)Landroidx/datastore/preferences/protobuf/c1;

    .line 52
    move-result-object p2

    .line 53
    invoke-virtual {p1, p2}, Landroidx/datastore/preferences/protobuf/c1;->equals(Ljava/lang/Object;)Z

    .line 56
    move-result p1

    .line 57
    return p1

    .line 58
    :cond_3
    const/4 p1, 0x1

    .line 59
    return p1
.end method

.method public f(Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/w4;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Landroidx/datastore/preferences/protobuf/w4;",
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
    invoke-interface {p2}, Landroidx/datastore/preferences/protobuf/w4;->D()Landroidx/datastore/preferences/protobuf/w4$a;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/datastore/preferences/protobuf/w4$a;->DESCENDING:Landroidx/datastore/preferences/protobuf/w4$a;

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    invoke-direct {p0, p1, p2}, Landroidx/datastore/preferences/protobuf/o2;->v0(Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/w4;)V

    .line 12
    return-void

    .line 13
    :cond_0
    iget-boolean v0, p0, Landroidx/datastore/preferences/protobuf/o2;->h:Z

    .line 15
    if-eqz v0, :cond_1

    .line 17
    invoke-direct {p0, p1, p2}, Landroidx/datastore/preferences/protobuf/o2;->u0(Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/w4;)V

    .line 20
    return-void

    .line 21
    :cond_1
    invoke-direct {p0, p1, p2}, Landroidx/datastore/preferences/protobuf/o2;->t0(Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/w4;)V

    .line 24
    return-void
.end method

.method public g(Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/l3;Landroidx/datastore/preferences/protobuf/s0;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Landroidx/datastore/preferences/protobuf/l3;",
            "Landroidx/datastore/preferences/protobuf/s0;",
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
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iget-object v1, p0, Landroidx/datastore/preferences/protobuf/o2;->o:Landroidx/datastore/preferences/protobuf/m4;

    .line 6
    iget-object v2, p0, Landroidx/datastore/preferences/protobuf/o2;->p:Landroidx/datastore/preferences/protobuf/t0;

    .line 8
    move-object v0, p0

    .line 9
    move-object v3, p1

    .line 10
    move-object v4, p2

    .line 11
    move-object v5, p3

    .line 12
    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/o2;->L(Landroidx/datastore/preferences/protobuf/m4;Landroidx/datastore/preferences/protobuf/t0;Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/l3;Landroidx/datastore/preferences/protobuf/s0;)V

    .line 15
    return-void
.end method

.method public h(Ljava/lang/Object;[BIILandroidx/datastore/preferences/protobuf/l$b;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;[BII",
            "Landroidx/datastore/preferences/protobuf/l$b;",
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
    iget-boolean v0, p0, Landroidx/datastore/preferences/protobuf/o2;->h:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-direct/range {p0 .. p5}, Landroidx/datastore/preferences/protobuf/o2;->d0(Ljava/lang/Object;[BIILandroidx/datastore/preferences/protobuf/l$b;)I

    .line 8
    return-void

    .line 9
    :cond_0
    const/4 v6, 0x0

    .line 10
    move-object v1, p0

    .line 11
    move-object v2, p1

    .line 12
    move-object v3, p2

    .line 13
    move v4, p3

    .line 14
    move v5, p4

    .line 15
    move-object v7, p5

    .line 16
    invoke-virtual/range {v1 .. v7}, Landroidx/datastore/preferences/protobuf/o2;->c0(Ljava/lang/Object;[BIIILandroidx/datastore/preferences/protobuf/l$b;)I

    .line 19
    return-void
.end method

.method public hashCode(Ljava/lang/Object;)I
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)I"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 3
    array-length v0, v0

    .line 4
    const/4 v1, 0x0

    .line 5
    move v2, v1

    .line 6
    :goto_0
    if-ge v1, v0, :cond_2

    .line 8
    invoke-direct {p0, v1}, Landroidx/datastore/preferences/protobuf/o2;->s0(I)I

    .line 11
    move-result v3

    .line 12
    iget-object v4, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 14
    aget v4, v4, v1

    .line 16
    const v5, 0xfffff

    .line 19
    and-int/2addr v5, v3

    .line 20
    int-to-long v5, v5

    .line 21
    invoke-static {v3}, Landroidx/datastore/preferences/protobuf/o2;->r0(I)I

    .line 24
    move-result v3

    .line 25
    const/16 v7, 0x25

    .line 27
    packed-switch v3, :pswitch_data_0

    .line 30
    goto/16 :goto_4

    .line 32
    :pswitch_0
    invoke-direct {p0, p1, v4, v1}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_1

    .line 38
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 41
    move-result-object v3

    .line 42
    mul-int/lit8 v2, v2, 0x35

    .line 44
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 47
    move-result v3

    .line 48
    :goto_1
    add-int/2addr v3, v2

    .line 49
    move v2, v3

    .line 50
    goto/16 :goto_4

    .line 52
    :pswitch_1
    invoke-direct {p0, p1, v4, v1}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 55
    move-result v3

    .line 56
    if-eqz v3, :cond_1

    .line 58
    mul-int/lit8 v2, v2, 0x35

    .line 60
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/o2;->Z(Ljava/lang/Object;J)J

    .line 63
    move-result-wide v3

    .line 64
    invoke-static {v3, v4}, Landroidx/datastore/preferences/protobuf/p1;->s(J)I

    .line 67
    move-result v3

    .line 68
    goto :goto_1

    .line 69
    :pswitch_2
    invoke-direct {p0, p1, v4, v1}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 72
    move-result v3

    .line 73
    if-eqz v3, :cond_1

    .line 75
    mul-int/lit8 v2, v2, 0x35

    .line 77
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/o2;->Y(Ljava/lang/Object;J)I

    .line 80
    move-result v3

    .line 81
    :goto_2
    add-int/2addr v2, v3

    .line 82
    goto/16 :goto_4

    .line 84
    :pswitch_3
    invoke-direct {p0, p1, v4, v1}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 87
    move-result v3

    .line 88
    if-eqz v3, :cond_1

    .line 90
    mul-int/lit8 v2, v2, 0x35

    .line 92
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/o2;->Z(Ljava/lang/Object;J)J

    .line 95
    move-result-wide v3

    .line 96
    invoke-static {v3, v4}, Landroidx/datastore/preferences/protobuf/p1;->s(J)I

    .line 99
    move-result v3

    .line 100
    goto :goto_1

    .line 101
    :pswitch_4
    invoke-direct {p0, p1, v4, v1}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 104
    move-result v3

    .line 105
    if-eqz v3, :cond_1

    .line 107
    mul-int/lit8 v2, v2, 0x35

    .line 109
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/o2;->Y(Ljava/lang/Object;J)I

    .line 112
    move-result v3

    .line 113
    goto :goto_2

    .line 114
    :pswitch_5
    invoke-direct {p0, p1, v4, v1}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 117
    move-result v3

    .line 118
    if-eqz v3, :cond_1

    .line 120
    mul-int/lit8 v2, v2, 0x35

    .line 122
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/o2;->Y(Ljava/lang/Object;J)I

    .line 125
    move-result v3

    .line 126
    goto :goto_2

    .line 127
    :pswitch_6
    invoke-direct {p0, p1, v4, v1}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 130
    move-result v3

    .line 131
    if-eqz v3, :cond_1

    .line 133
    mul-int/lit8 v2, v2, 0x35

    .line 135
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/o2;->Y(Ljava/lang/Object;J)I

    .line 138
    move-result v3

    .line 139
    goto :goto_2

    .line 140
    :pswitch_7
    invoke-direct {p0, p1, v4, v1}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 143
    move-result v3

    .line 144
    if-eqz v3, :cond_1

    .line 146
    mul-int/lit8 v2, v2, 0x35

    .line 148
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 151
    move-result-object v3

    .line 152
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 155
    move-result v3

    .line 156
    goto :goto_1

    .line 157
    :pswitch_8
    invoke-direct {p0, p1, v4, v1}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 160
    move-result v3

    .line 161
    if-eqz v3, :cond_1

    .line 163
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 166
    move-result-object v3

    .line 167
    mul-int/lit8 v2, v2, 0x35

    .line 169
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 172
    move-result v3

    .line 173
    goto :goto_1

    .line 174
    :pswitch_9
    invoke-direct {p0, p1, v4, v1}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 177
    move-result v3

    .line 178
    if-eqz v3, :cond_1

    .line 180
    mul-int/lit8 v2, v2, 0x35

    .line 182
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 185
    move-result-object v3

    .line 186
    check-cast v3, Ljava/lang/String;

    .line 188
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 191
    move-result v3

    .line 192
    goto/16 :goto_1

    .line 194
    :pswitch_a
    invoke-direct {p0, p1, v4, v1}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 197
    move-result v3

    .line 198
    if-eqz v3, :cond_1

    .line 200
    mul-int/lit8 v2, v2, 0x35

    .line 202
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/o2;->V(Ljava/lang/Object;J)Z

    .line 205
    move-result v3

    .line 206
    invoke-static {v3}, Landroidx/datastore/preferences/protobuf/p1;->k(Z)I

    .line 209
    move-result v3

    .line 210
    goto/16 :goto_1

    .line 212
    :pswitch_b
    invoke-direct {p0, p1, v4, v1}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 215
    move-result v3

    .line 216
    if-eqz v3, :cond_1

    .line 218
    mul-int/lit8 v2, v2, 0x35

    .line 220
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/o2;->Y(Ljava/lang/Object;J)I

    .line 223
    move-result v3

    .line 224
    goto/16 :goto_2

    .line 226
    :pswitch_c
    invoke-direct {p0, p1, v4, v1}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 229
    move-result v3

    .line 230
    if-eqz v3, :cond_1

    .line 232
    mul-int/lit8 v2, v2, 0x35

    .line 234
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/o2;->Z(Ljava/lang/Object;J)J

    .line 237
    move-result-wide v3

    .line 238
    invoke-static {v3, v4}, Landroidx/datastore/preferences/protobuf/p1;->s(J)I

    .line 241
    move-result v3

    .line 242
    goto/16 :goto_1

    .line 244
    :pswitch_d
    invoke-direct {p0, p1, v4, v1}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 247
    move-result v3

    .line 248
    if-eqz v3, :cond_1

    .line 250
    mul-int/lit8 v2, v2, 0x35

    .line 252
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/o2;->Y(Ljava/lang/Object;J)I

    .line 255
    move-result v3

    .line 256
    goto/16 :goto_2

    .line 258
    :pswitch_e
    invoke-direct {p0, p1, v4, v1}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 261
    move-result v3

    .line 262
    if-eqz v3, :cond_1

    .line 264
    mul-int/lit8 v2, v2, 0x35

    .line 266
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/o2;->Z(Ljava/lang/Object;J)J

    .line 269
    move-result-wide v3

    .line 270
    invoke-static {v3, v4}, Landroidx/datastore/preferences/protobuf/p1;->s(J)I

    .line 273
    move-result v3

    .line 274
    goto/16 :goto_1

    .line 276
    :pswitch_f
    invoke-direct {p0, p1, v4, v1}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 279
    move-result v3

    .line 280
    if-eqz v3, :cond_1

    .line 282
    mul-int/lit8 v2, v2, 0x35

    .line 284
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/o2;->Z(Ljava/lang/Object;J)J

    .line 287
    move-result-wide v3

    .line 288
    invoke-static {v3, v4}, Landroidx/datastore/preferences/protobuf/p1;->s(J)I

    .line 291
    move-result v3

    .line 292
    goto/16 :goto_1

    .line 294
    :pswitch_10
    invoke-direct {p0, p1, v4, v1}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 297
    move-result v3

    .line 298
    if-eqz v3, :cond_1

    .line 300
    mul-int/lit8 v2, v2, 0x35

    .line 302
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/o2;->X(Ljava/lang/Object;J)F

    .line 305
    move-result v3

    .line 306
    invoke-static {v3}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 309
    move-result v3

    .line 310
    goto/16 :goto_1

    .line 312
    :pswitch_11
    invoke-direct {p0, p1, v4, v1}, Landroidx/datastore/preferences/protobuf/o2;->H(Ljava/lang/Object;II)Z

    .line 315
    move-result v3

    .line 316
    if-eqz v3, :cond_1

    .line 318
    mul-int/lit8 v2, v2, 0x35

    .line 320
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/o2;->W(Ljava/lang/Object;J)D

    .line 323
    move-result-wide v3

    .line 324
    invoke-static {v3, v4}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 327
    move-result-wide v3

    .line 328
    invoke-static {v3, v4}, Landroidx/datastore/preferences/protobuf/p1;->s(J)I

    .line 331
    move-result v3

    .line 332
    goto/16 :goto_1

    .line 334
    :pswitch_12
    mul-int/lit8 v2, v2, 0x35

    .line 336
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 339
    move-result-object v3

    .line 340
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 343
    move-result v3

    .line 344
    goto/16 :goto_1

    .line 346
    :pswitch_13
    mul-int/lit8 v2, v2, 0x35

    .line 348
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 351
    move-result-object v3

    .line 352
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 355
    move-result v3

    .line 356
    goto/16 :goto_1

    .line 358
    :pswitch_14
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 361
    move-result-object v3

    .line 362
    if-eqz v3, :cond_0

    .line 364
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 367
    move-result v7

    .line 368
    :cond_0
    :goto_3
    mul-int/lit8 v2, v2, 0x35

    .line 370
    add-int/2addr v2, v7

    .line 371
    goto/16 :goto_4

    .line 373
    :pswitch_15
    mul-int/lit8 v2, v2, 0x35

    .line 375
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 378
    move-result-wide v3

    .line 379
    invoke-static {v3, v4}, Landroidx/datastore/preferences/protobuf/p1;->s(J)I

    .line 382
    move-result v3

    .line 383
    goto/16 :goto_1

    .line 385
    :pswitch_16
    mul-int/lit8 v2, v2, 0x35

    .line 387
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 390
    move-result v3

    .line 391
    goto/16 :goto_2

    .line 393
    :pswitch_17
    mul-int/lit8 v2, v2, 0x35

    .line 395
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 398
    move-result-wide v3

    .line 399
    invoke-static {v3, v4}, Landroidx/datastore/preferences/protobuf/p1;->s(J)I

    .line 402
    move-result v3

    .line 403
    goto/16 :goto_1

    .line 405
    :pswitch_18
    mul-int/lit8 v2, v2, 0x35

    .line 407
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 410
    move-result v3

    .line 411
    goto/16 :goto_2

    .line 413
    :pswitch_19
    mul-int/lit8 v2, v2, 0x35

    .line 415
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 418
    move-result v3

    .line 419
    goto/16 :goto_2

    .line 421
    :pswitch_1a
    mul-int/lit8 v2, v2, 0x35

    .line 423
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 426
    move-result v3

    .line 427
    goto/16 :goto_2

    .line 429
    :pswitch_1b
    mul-int/lit8 v2, v2, 0x35

    .line 431
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 434
    move-result-object v3

    .line 435
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 438
    move-result v3

    .line 439
    goto/16 :goto_1

    .line 441
    :pswitch_1c
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 444
    move-result-object v3

    .line 445
    if-eqz v3, :cond_0

    .line 447
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 450
    move-result v7

    .line 451
    goto :goto_3

    .line 452
    :pswitch_1d
    mul-int/lit8 v2, v2, 0x35

    .line 454
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 457
    move-result-object v3

    .line 458
    check-cast v3, Ljava/lang/String;

    .line 460
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 463
    move-result v3

    .line 464
    goto/16 :goto_1

    .line 466
    :pswitch_1e
    mul-int/lit8 v2, v2, 0x35

    .line 468
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/q4;->u(Ljava/lang/Object;J)Z

    .line 471
    move-result v3

    .line 472
    invoke-static {v3}, Landroidx/datastore/preferences/protobuf/p1;->k(Z)I

    .line 475
    move-result v3

    .line 476
    goto/16 :goto_1

    .line 478
    :pswitch_1f
    mul-int/lit8 v2, v2, 0x35

    .line 480
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 483
    move-result v3

    .line 484
    goto/16 :goto_2

    .line 486
    :pswitch_20
    mul-int/lit8 v2, v2, 0x35

    .line 488
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 491
    move-result-wide v3

    .line 492
    invoke-static {v3, v4}, Landroidx/datastore/preferences/protobuf/p1;->s(J)I

    .line 495
    move-result v3

    .line 496
    goto/16 :goto_1

    .line 498
    :pswitch_21
    mul-int/lit8 v2, v2, 0x35

    .line 500
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/q4;->I(Ljava/lang/Object;J)I

    .line 503
    move-result v3

    .line 504
    goto/16 :goto_2

    .line 506
    :pswitch_22
    mul-int/lit8 v2, v2, 0x35

    .line 508
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 511
    move-result-wide v3

    .line 512
    invoke-static {v3, v4}, Landroidx/datastore/preferences/protobuf/p1;->s(J)I

    .line 515
    move-result v3

    .line 516
    goto/16 :goto_1

    .line 518
    :pswitch_23
    mul-int/lit8 v2, v2, 0x35

    .line 520
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/q4;->L(Ljava/lang/Object;J)J

    .line 523
    move-result-wide v3

    .line 524
    invoke-static {v3, v4}, Landroidx/datastore/preferences/protobuf/p1;->s(J)I

    .line 527
    move-result v3

    .line 528
    goto/16 :goto_1

    .line 530
    :pswitch_24
    mul-int/lit8 v2, v2, 0x35

    .line 532
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/q4;->F(Ljava/lang/Object;J)F

    .line 535
    move-result v3

    .line 536
    invoke-static {v3}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 539
    move-result v3

    .line 540
    goto/16 :goto_1

    .line 542
    :pswitch_25
    mul-int/lit8 v2, v2, 0x35

    .line 544
    invoke-static {p1, v5, v6}, Landroidx/datastore/preferences/protobuf/q4;->D(Ljava/lang/Object;J)D

    .line 547
    move-result-wide v3

    .line 548
    invoke-static {v3, v4}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 551
    move-result-wide v3

    .line 552
    invoke-static {v3, v4}, Landroidx/datastore/preferences/protobuf/p1;->s(J)I

    .line 555
    move-result v3

    .line 556
    goto/16 :goto_1

    .line 558
    :cond_1
    :goto_4
    add-int/lit8 v1, v1, 0x3

    .line 560
    goto/16 :goto_0

    .line 562
    :cond_2
    mul-int/lit8 v2, v2, 0x35

    .line 564
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/o2;->o:Landroidx/datastore/preferences/protobuf/m4;

    .line 566
    invoke-virtual {v0, p1}, Landroidx/datastore/preferences/protobuf/m4;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 569
    move-result-object v0

    .line 570
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 573
    move-result v0

    .line 574
    add-int/2addr v0, v2

    .line 575
    iget-boolean v1, p0, Landroidx/datastore/preferences/protobuf/o2;->f:Z

    .line 577
    if-eqz v1, :cond_3

    .line 579
    mul-int/lit8 v0, v0, 0x35

    .line 581
    iget-object v1, p0, Landroidx/datastore/preferences/protobuf/o2;->p:Landroidx/datastore/preferences/protobuf/t0;

    .line 583
    invoke-virtual {v1, p1}, Landroidx/datastore/preferences/protobuf/t0;->c(Ljava/lang/Object;)Landroidx/datastore/preferences/protobuf/c1;

    .line 586
    move-result-object p1

    .line 587
    invoke-virtual {p1}, Landroidx/datastore/preferences/protobuf/c1;->hashCode()I

    .line 590
    move-result p1

    .line 591
    add-int/2addr v0, p1

    .line 592
    :cond_3
    return v0

    .line 27
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_12
        :pswitch_11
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

.method v()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/o2;->a:[I

    .line 3
    array-length v0, v0

    .line 4
    mul-int/lit8 v0, v0, 0x3

    .line 6
    return v0
.end method
