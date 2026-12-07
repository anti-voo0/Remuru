.class final Lcom/google/crypto/tink/shaded/protobuf/r2;
.super Ljava/lang/Object;
.source "MessageSchema.java"

# interfaces
.implements Lcom/google/crypto/tink/shaded/protobuf/o3;


# annotations
.annotation runtime Lcom/google/crypto/tink/shaded/protobuf/y;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/google/crypto/tink/shaded/protobuf/o3<",
        "TT;>;"
    }
.end annotation


# static fields
.field private static final A:I = 0x100

.field private static final B:I = 0x200

.field private static final C:I = 0x400

.field private static final D:I = 0x800

.field private static final E:I = 0x1000

.field static final F:I = 0x33

.field private static final G:Lsun/misc/Unsafe;

.field private static final r:I = 0x3

.field private static final s:I = 0x14

.field private static final t:I = 0xfffff

.field private static final u:I = 0xff00000

.field private static final v:I = 0x10000000

.field private static final w:I = 0x20000000

.field private static final x:I = -0x80000000

.field private static final y:I = 0xfffff

.field private static final z:[I


# instance fields
.field private final a:[I

.field private final b:[Ljava/lang/Object;

.field private final c:I

.field private final d:I

.field private final e:Lcom/google/crypto/tink/shaded/protobuf/o2;

.field private final f:Z

.field private final g:Z

.field private final h:Lcom/google/crypto/tink/shaded/protobuf/h3;

.field private final i:Z

.field private final j:[I

.field private final k:I

.field private final l:I

.field private final m:Lcom/google/crypto/tink/shaded/protobuf/y2;

.field private final n:Lcom/google/crypto/tink/shaded/protobuf/a2;

.field private final o:Lcom/google/crypto/tink/shaded/protobuf/n4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/crypto/tink/shaded/protobuf/n4<",
            "**>;"
        }
    .end annotation
.end field

.field private final p:Lcom/google/crypto/tink/shaded/protobuf/v0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/crypto/tink/shaded/protobuf/v0<",
            "*>;"
        }
    .end annotation
.end field

.field private final q:Lcom/google/crypto/tink/shaded/protobuf/j2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [I

    .line 4
    sput-object v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->z:[I

    .line 6
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/s4;->T()Lsun/misc/Unsafe;

    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->G:Lsun/misc/Unsafe;

    .line 12
    return-void
.end method

.method private constructor <init>([I[Ljava/lang/Object;IILcom/google/crypto/tink/shaded/protobuf/o2;Lcom/google/crypto/tink/shaded/protobuf/h3;Z[IIILcom/google/crypto/tink/shaded/protobuf/y2;Lcom/google/crypto/tink/shaded/protobuf/a2;Lcom/google/crypto/tink/shaded/protobuf/n4;Lcom/google/crypto/tink/shaded/protobuf/v0;Lcom/google/crypto/tink/shaded/protobuf/j2;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "buffer",
            "objects",
            "minFieldNumber",
            "maxFieldNumber",
            "defaultInstance",
            "syntax",
            "useCachedSizeField",
            "intArray",
            "checkInitialized",
            "mapFieldPositions",
            "newInstanceSchema",
            "listFieldSchema",
            "unknownFieldSchema",
            "extensionSchema",
            "mapFieldSchema"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([I[",
            "Ljava/lang/Object;",
            "II",
            "Lcom/google/crypto/tink/shaded/protobuf/o2;",
            "Lcom/google/crypto/tink/shaded/protobuf/h3;",
            "Z[III",
            "Lcom/google/crypto/tink/shaded/protobuf/y2;",
            "Lcom/google/crypto/tink/shaded/protobuf/a2;",
            "Lcom/google/crypto/tink/shaded/protobuf/n4<",
            "**>;",
            "Lcom/google/crypto/tink/shaded/protobuf/v0<",
            "*>;",
            "Lcom/google/crypto/tink/shaded/protobuf/j2;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 6
    iput-object p2, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->b:[Ljava/lang/Object;

    .line 8
    iput p3, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->c:I

    .line 10
    iput p4, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->d:I

    .line 12
    instance-of p1, p5, Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 14
    iput-boolean p1, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->g:Z

    .line 16
    iput-object p6, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->h:Lcom/google/crypto/tink/shaded/protobuf/h3;

    .line 18
    if-eqz p14, :cond_0

    .line 20
    invoke-virtual {p14, p5}, Lcom/google/crypto/tink/shaded/protobuf/v0;->e(Lcom/google/crypto/tink/shaded/protobuf/o2;)Z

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
    iput-boolean p1, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->f:Z

    .line 31
    iput-boolean p7, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->i:Z

    .line 33
    iput-object p8, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->j:[I

    .line 35
    iput p9, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->k:I

    .line 37
    iput p10, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->l:I

    .line 39
    iput-object p11, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->m:Lcom/google/crypto/tink/shaded/protobuf/y2;

    .line 41
    iput-object p12, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 43
    iput-object p13, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->o:Lcom/google/crypto/tink/shaded/protobuf/n4;

    .line 45
    iput-object p14, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->p:Lcom/google/crypto/tink/shaded/protobuf/v0;

    .line 47
    iput-object p5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->e:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 49
    move-object p1, p15

    .line 50
    iput-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->q:Lcom/google/crypto/tink/shaded/protobuf/j2;

    .line 52
    return-void
.end method

.method private A(Ljava/lang/Object;I)Z
    .locals 7
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "message",
            "pos"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;I)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->i0(I)I

    .line 4
    move-result v0

    .line 5
    const v1, 0xfffff

    .line 8
    and-int v2, v0, v1

    .line 10
    int-to-long v2, v2

    .line 11
    const-wide/32 v4, 0xfffff

    .line 14
    cmp-long v4, v2, v4

    .line 16
    const/4 v5, 0x0

    .line 17
    const/4 v6, 0x1

    .line 18
    if-nez v4, :cond_11

    .line 20
    invoke-direct {p0, p2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->v0(I)I

    .line 23
    move-result p2

    .line 24
    and-int v0, p2, v1

    .line 26
    int-to-long v0, v0

    .line 27
    invoke-static {p2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u0(I)I

    .line 30
    move-result p2

    .line 31
    const-wide/16 v2, 0x0

    .line 33
    packed-switch p2, :pswitch_data_0

    .line 36
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 38
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 41
    throw p1

    .line 42
    :pswitch_0
    invoke-static {p1, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 45
    move-result-object p1

    .line 46
    if-eqz p1, :cond_0

    .line 48
    return v6

    .line 49
    :cond_0
    return v5

    .line 50
    :pswitch_1
    invoke-static {p1, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/s4;->N(Ljava/lang/Object;J)J

    .line 53
    move-result-wide p1

    .line 54
    cmp-long p1, p1, v2

    .line 56
    if-eqz p1, :cond_1

    .line 58
    return v6

    .line 59
    :cond_1
    return v5

    .line 60
    :pswitch_2
    invoke-static {p1, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

    .line 63
    move-result p1

    .line 64
    if-eqz p1, :cond_2

    .line 66
    return v6

    .line 67
    :cond_2
    return v5

    .line 68
    :pswitch_3
    invoke-static {p1, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/s4;->N(Ljava/lang/Object;J)J

    .line 71
    move-result-wide p1

    .line 72
    cmp-long p1, p1, v2

    .line 74
    if-eqz p1, :cond_3

    .line 76
    return v6

    .line 77
    :cond_3
    return v5

    .line 78
    :pswitch_4
    invoke-static {p1, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

    .line 81
    move-result p1

    .line 82
    if-eqz p1, :cond_4

    .line 84
    return v6

    .line 85
    :cond_4
    return v5

    .line 86
    :pswitch_5
    invoke-static {p1, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

    .line 89
    move-result p1

    .line 90
    if-eqz p1, :cond_5

    .line 92
    return v6

    .line 93
    :cond_5
    return v5

    .line 94
    :pswitch_6
    invoke-static {p1, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

    .line 97
    move-result p1

    .line 98
    if-eqz p1, :cond_6

    .line 100
    return v6

    .line 101
    :cond_6
    return v5

    .line 102
    :pswitch_7
    sget-object p2, Lcom/google/crypto/tink/shaded/protobuf/u;->f:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 104
    invoke-static {p1, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 107
    move-result-object p1

    .line 108
    invoke-virtual {p2, p1}, Lcom/google/crypto/tink/shaded/protobuf/u;->equals(Ljava/lang/Object;)Z

    .line 111
    move-result p1

    .line 112
    xor-int/2addr p1, v6

    .line 113
    return p1

    .line 114
    :pswitch_8
    invoke-static {p1, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 117
    move-result-object p1

    .line 118
    if-eqz p1, :cond_7

    .line 120
    return v6

    .line 121
    :cond_7
    return v5

    .line 122
    :pswitch_9
    invoke-static {p1, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 125
    move-result-object p1

    .line 126
    instance-of p2, p1, Ljava/lang/String;

    .line 128
    if-eqz p2, :cond_8

    .line 130
    check-cast p1, Ljava/lang/String;

    .line 132
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 135
    move-result p1

    .line 136
    xor-int/2addr p1, v6

    .line 137
    return p1

    .line 138
    :cond_8
    instance-of p2, p1, Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 140
    if-eqz p2, :cond_9

    .line 142
    sget-object p2, Lcom/google/crypto/tink/shaded/protobuf/u;->f:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 144
    invoke-virtual {p2, p1}, Lcom/google/crypto/tink/shaded/protobuf/u;->equals(Ljava/lang/Object;)Z

    .line 147
    move-result p1

    .line 148
    xor-int/2addr p1, v6

    .line 149
    return p1

    .line 150
    :cond_9
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 152
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 155
    throw p1

    .line 156
    :pswitch_a
    invoke-static {p1, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/s4;->w(Ljava/lang/Object;J)Z

    .line 159
    move-result p1

    .line 160
    return p1

    .line 161
    :pswitch_b
    invoke-static {p1, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

    .line 164
    move-result p1

    .line 165
    if-eqz p1, :cond_a

    .line 167
    return v6

    .line 168
    :cond_a
    return v5

    .line 169
    :pswitch_c
    invoke-static {p1, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/s4;->N(Ljava/lang/Object;J)J

    .line 172
    move-result-wide p1

    .line 173
    cmp-long p1, p1, v2

    .line 175
    if-eqz p1, :cond_b

    .line 177
    return v6

    .line 178
    :cond_b
    return v5

    .line 179
    :pswitch_d
    invoke-static {p1, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

    .line 182
    move-result p1

    .line 183
    if-eqz p1, :cond_c

    .line 185
    return v6

    .line 186
    :cond_c
    return v5

    .line 187
    :pswitch_e
    invoke-static {p1, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/s4;->N(Ljava/lang/Object;J)J

    .line 190
    move-result-wide p1

    .line 191
    cmp-long p1, p1, v2

    .line 193
    if-eqz p1, :cond_d

    .line 195
    return v6

    .line 196
    :cond_d
    return v5

    .line 197
    :pswitch_f
    invoke-static {p1, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/s4;->N(Ljava/lang/Object;J)J

    .line 200
    move-result-wide p1

    .line 201
    cmp-long p1, p1, v2

    .line 203
    if-eqz p1, :cond_e

    .line 205
    return v6

    .line 206
    :cond_e
    return v5

    .line 207
    :pswitch_10
    invoke-static {p1, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/s4;->H(Ljava/lang/Object;J)F

    .line 210
    move-result p1

    .line 211
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 214
    move-result p1

    .line 215
    if-eqz p1, :cond_f

    .line 217
    return v6

    .line 218
    :cond_f
    return v5

    .line 219
    :pswitch_11
    invoke-static {p1, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/s4;->F(Ljava/lang/Object;J)D

    .line 222
    move-result-wide p1

    .line 223
    invoke-static {p1, p2}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 226
    move-result-wide p1

    .line 227
    cmp-long p1, p1, v2

    .line 229
    if-eqz p1, :cond_10

    .line 231
    return v6

    .line 232
    :cond_10
    return v5

    .line 233
    :cond_11
    ushr-int/lit8 p2, v0, 0x14

    .line 235
    shl-int p2, v6, p2

    .line 237
    invoke-static {p1, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

    .line 240
    move-result p1

    .line 241
    and-int/2addr p1, p2

    .line 242
    if-eqz p1, :cond_12

    .line 244
    return v6

    .line 245
    :cond_12
    return v5

    .line 33
    nop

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

.method private A0(Lcom/google/crypto/tink/shaded/protobuf/n4;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/y4;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "schema",
            "message",
            "writer"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<UT:",
            "Ljava/lang/Object;",
            "UB:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/google/crypto/tink/shaded/protobuf/n4<",
            "TUT;TUB;>;TT;",
            "Lcom/google/crypto/tink/shaded/protobuf/y4;",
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
    invoke-virtual {p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/n4;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/n4;->u(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/y4;)V

    .line 8
    return-void
.end method

.method private B(Ljava/lang/Object;IIII)Z
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "message",
            "pos",
            "presenceFieldOffset",
            "presenceField",
            "presenceMask"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;IIII)Z"
        }
    .end annotation

    .prologue
    .line 1
    const v0, 0xfffff

    .line 4
    if-ne p3, v0, :cond_0

    .line 6
    invoke-direct {p0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 9
    move-result p1

    .line 10
    return p1

    .line 11
    :cond_0
    and-int p1, p4, p5

    .line 13
    if-eqz p1, :cond_1

    .line 15
    const/4 p1, 0x1

    .line 16
    return p1

    .line 17
    :cond_1
    const/4 p1, 0x0

    .line 18
    return p1
.end method

.method private static C(Ljava/lang/Object;ILcom/google/crypto/tink/shaded/protobuf/o3;)Z
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "message",
            "typeAndOffset",
            "schema"
        }
    .end annotation

    .prologue
    .line 1
    const v0, 0xfffff

    .line 4
    and-int/2addr p1, v0

    .line 5
    int-to-long v0, p1

    .line 6
    invoke-static {p0, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p2, p0}, Lcom/google/crypto/tink/shaded/protobuf/o3;->b(Ljava/lang/Object;)Z

    .line 13
    move-result p0

    .line 14
    return p0
.end method

.method private static D(I)Z
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "value"
        }
    .end annotation

    .prologue
    .line 1
    const/high16 v0, -0x80000000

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

.method private E(Ljava/lang/Object;II)Z
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "message",
            "typeAndOffset",
            "pos"
        }
    .end annotation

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
    invoke-static {p1, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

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
    invoke-direct {p0, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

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
    invoke-interface {p2, v2}, Lcom/google/crypto/tink/shaded/protobuf/o3;->b(Ljava/lang/Object;)Z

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
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "message",
            "typeAndOffset",
            "pos"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;II)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->q:Lcom/google/crypto/tink/shaded/protobuf/j2;

    .line 3
    const v1, 0xfffff

    .line 6
    and-int/2addr p2, v1

    .line 7
    int-to-long v1, p2

    .line 8
    invoke-static {p1, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 11
    move-result-object p1

    .line 12
    invoke-interface {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/j2;->g(Ljava/lang/Object;)Ljava/util/Map;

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
    invoke-direct {p0, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->t(I)Ljava/lang/Object;

    .line 28
    move-result-object p2

    .line 29
    iget-object p3, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->q:Lcom/google/crypto/tink/shaded/protobuf/j2;

    .line 31
    invoke-interface {p3, p2}, Lcom/google/crypto/tink/shaded/protobuf/j2;->b(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/h2$b;

    .line 34
    move-result-object p2

    .line 35
    iget-object p2, p2, Lcom/google/crypto/tink/shaded/protobuf/h2$b;->c:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 37
    invoke-virtual {p2}, Lcom/google/crypto/tink/shaded/protobuf/w4$b;->a()Lcom/google/crypto/tink/shaded/protobuf/w4$c;

    .line 40
    move-result-object p2

    .line 41
    sget-object p3, Lcom/google/crypto/tink/shaded/protobuf/w4$c;->MESSAGE:Lcom/google/crypto/tink/shaded/protobuf/w4$c;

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
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/i3;->a()Lcom/google/crypto/tink/shaded/protobuf/i3;

    .line 72
    move-result-object p2

    .line 73
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {p2, v0}, Lcom/google/crypto/tink/shaded/protobuf/i3;->i(Ljava/lang/Class;)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 80
    move-result-object p2

    .line 81
    :cond_3
    invoke-interface {p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/o3;->b(Ljava/lang/Object;)Z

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

.method private static G(Ljava/lang/Object;)Z
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "message"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    const/4 p0, 0x0

    .line 4
    return p0

    .line 5
    :cond_0
    instance-of v0, p0, Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 7
    if-eqz v0, :cond_1

    .line 9
    check-cast p0, Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 11
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/k1;->d9()Z

    .line 14
    move-result p0

    .line 15
    return p0

    .line 16
    :cond_1
    const/4 p0, 0x1

    .line 17
    return p0
.end method

.method private H(Ljava/lang/Object;Ljava/lang/Object;I)Z
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "message",
            "other",
            "pos"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;I)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->i0(I)I

    .line 4
    move-result p3

    .line 5
    const v0, 0xfffff

    .line 8
    and-int/2addr p3, v0

    .line 9
    int-to-long v0, p3

    .line 10
    invoke-static {p1, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

    .line 13
    move-result p1

    .line 14
    invoke-static {p2, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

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

.method private I(Ljava/lang/Object;II)Z
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "message",
            "fieldNumber",
            "pos"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;II)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->i0(I)I

    .line 4
    move-result p3

    .line 5
    const v0, 0xfffff

    .line 8
    and-int/2addr p3, v0

    .line 9
    int-to-long v0, p3

    .line 10
    invoke-static {p1, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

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

.method private static J(I)Z
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "value"
        }
    .end annotation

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

.method private static K(Ljava/lang/Object;J)J
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "message",
            "offset"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;J)J"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->N(Ljava/lang/Object;J)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method private L(Lcom/google/crypto/tink/shaded/protobuf/n4;Lcom/google/crypto/tink/shaded/protobuf/v0;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/m3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V
    .locals 17
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "unknownFieldSchema",
            "extensionSchema",
            "message",
            "reader",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<UT:",
            "Ljava/lang/Object;",
            "UB:",
            "Ljava/lang/Object;",
            "ET::",
            "Lcom/google/crypto/tink/shaded/protobuf/e1$c<",
            "TET;>;>(",
            "Lcom/google/crypto/tink/shaded/protobuf/n4<",
            "TUT;TUB;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/v0<",
            "TET;>;TT;",
            "Lcom/google/crypto/tink/shaded/protobuf/m3;",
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
    move-object/from16 v1, p0

    move-object/from16 v4, p5

    const/4 v0, 0x0

    const/4 v5, 0x0

    .line 1
    :goto_0
    :try_start_0
    invoke-interface/range {p4 .. p4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->m()I

    move-result v2

    .line 2
    invoke-direct {v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->g0(I)I

    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_14

    const/4 v9, 0x0

    if-gez v3, :cond_9

    const v3, 0x7fffffff

    if-ne v2, v3, :cond_2

    .line 3
    iget v0, v1, Lcom/google/crypto/tink/shaded/protobuf/r2;->k:I

    move-object v4, v5

    :goto_1
    iget v2, v1, Lcom/google/crypto/tink/shaded/protobuf/r2;->l:I

    if-ge v0, v2, :cond_0

    .line 4
    iget-object v2, v1, Lcom/google/crypto/tink/shaded/protobuf/r2;->j:[I

    aget v3, v2, v0

    move-object/from16 v6, p3

    move-object/from16 v5, p1

    move-object/from16 v2, p3

    .line 5
    invoke-direct/range {v1 .. v6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->p(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/n4;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v10, v1

    move-object v1, v2

    move-object v6, v5

    add-int/lit8 v0, v0, 0x1

    move-object v1, v10

    goto :goto_1

    :cond_0
    move-object/from16 v6, p1

    move-object v10, v1

    move-object/from16 v1, p3

    if-eqz v4, :cond_1

    .line 6
    invoke-virtual {v6, v1, v4}, Lcom/google/crypto/tink/shaded/protobuf/n4;->o(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_1
    move-object v1, v10

    goto/16 :goto_24

    :cond_2
    move-object/from16 v6, p1

    move-object v10, v1

    move-object/from16 v1, p3

    .line 7
    :try_start_1
    iget-boolean v3, v10, Lcom/google/crypto/tink/shaded/protobuf/r2;->f:Z

    if-nez v3, :cond_3

    move-object/from16 v7, p2

    const/4 v3, 0x0

    goto :goto_2

    .line 8
    :cond_3
    iget-object v3, v10, Lcom/google/crypto/tink/shaded/protobuf/r2;->e:Lcom/google/crypto/tink/shaded/protobuf/o2;

    move-object/from16 v7, p2

    invoke-virtual {v7, v4, v3, v2}, Lcom/google/crypto/tink/shaded/protobuf/v0;->b(Lcom/google/crypto/tink/shaded/protobuf/u0;Lcom/google/crypto/tink/shaded/protobuf/o2;I)Ljava/lang/Object;

    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_5

    move-object v3, v2

    :goto_2
    if-eqz v3, :cond_5

    if-nez v0, :cond_4

    .line 9
    :try_start_2
    invoke-virtual/range {p2 .. p3}, Lcom/google/crypto/tink/shaded/protobuf/v0;->d(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/e1;

    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :cond_4
    move-object v2, v5

    move-object v5, v0

    move-object v0, v7

    move-object v7, v6

    move-object v6, v2

    move-object/from16 v2, p4

    goto :goto_3

    :catchall_0
    move-exception v0

    move-object v2, v1

    move-object v12, v6

    move-object v1, v10

    goto/16 :goto_26

    .line 10
    :goto_3
    :try_start_3
    invoke-virtual/range {v0 .. v7}, Lcom/google/crypto/tink/shaded/protobuf/v0;->g(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/m3;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/u0;Lcom/google/crypto/tink/shaded/protobuf/e1;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/n4;)Ljava/lang/Object;

    move-result-object v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    move-object v6, v4

    move-object v0, v5

    move-object v5, v7

    move-object v4, v2

    move-object v2, v1

    move-object v5, v3

    move-object v4, v6

    move-object v1, v10

    goto :goto_0

    :catchall_1
    move-exception v0

    move-object v2, v1

    move-object v11, v6

    move-object v5, v7

    :goto_4
    move-object v12, v5

    move-object v1, v10

    :goto_5
    move-object v5, v11

    goto/16 :goto_26

    :cond_5
    move-object v2, v1

    move-object v11, v5

    move-object v5, v6

    move-object v6, v4

    move-object/from16 v4, p4

    .line 11
    :try_start_4
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    if-nez v11, :cond_6

    .line 12
    :try_start_5
    invoke-virtual {v5, v2}, Lcom/google/crypto/tink/shaded/protobuf/n4;->f(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    move-object v11, v1

    goto :goto_6

    :catchall_2
    move-exception v0

    goto :goto_4

    .line 13
    :cond_6
    :goto_6
    :try_start_6
    invoke-virtual {v5, v11, v4, v9}, Lcom/google/crypto/tink/shaded/protobuf/n4;->m(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/m3;I)Z

    move-result v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    if-eqz v1, :cond_7

    move-object v4, v6

    move-object v1, v10

    move-object v5, v11

    goto/16 :goto_0

    .line 14
    :cond_7
    iget v0, v10, Lcom/google/crypto/tink/shaded/protobuf/r2;->k:I

    move-object v4, v11

    :goto_7
    iget v1, v10, Lcom/google/crypto/tink/shaded/protobuf/r2;->l:I

    if-ge v0, v1, :cond_8

    .line 15
    iget-object v1, v10, Lcom/google/crypto/tink/shaded/protobuf/r2;->j:[I

    aget v3, v1, v0

    move-object/from16 v6, p3

    move-object v1, v10

    .line 16
    invoke-direct/range {v1 .. v6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->p(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/n4;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v7, v2

    add-int/lit8 v0, v0, 0x1

    goto :goto_7

    :cond_8
    move-object v7, v2

    move-object v1, v10

    if-eqz v4, :cond_13

    .line 17
    invoke-virtual {v5, v7, v4}, Lcom/google/crypto/tink/shaded/protobuf/n4;->o(Ljava/lang/Object;Ljava/lang/Object;)V

    goto/16 :goto_24

    :catchall_3
    move-exception v0

    move-object v7, v2

    move-object v1, v10

    move-object v12, v5

    goto :goto_5

    :catchall_4
    move-exception v0

    move-object v7, v2

    goto :goto_a

    :goto_8
    move-object v12, v5

    :goto_9
    move-object v2, v7

    goto :goto_5

    :catchall_5
    move-exception v0

    move-object v7, v1

    move-object v11, v5

    move-object v5, v6

    :goto_a
    move-object v1, v10

    goto :goto_8

    :cond_9
    move-object/from16 v7, p3

    move-object v6, v4

    move-object v11, v5

    move-object/from16 v5, p1

    move-object/from16 v4, p4

    .line 18
    :try_start_7
    invoke-direct {v1, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->v0(I)I

    move-result v10
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_6

    .line 19
    :try_start_8
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u0(I)I

    move-result v12

    packed-switch v12, :pswitch_data_0

    if-nez v11, :cond_a

    .line 20
    invoke-virtual {v5, v7}, Lcom/google/crypto/tink/shaded/protobuf/n4;->f(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v11, v2

    goto :goto_c

    :catchall_6
    move-exception v0

    goto :goto_8

    :catch_0
    move-object v12, v5

    :catch_1
    move-object v2, v7

    :catch_2
    :goto_b
    move-object v5, v11

    goto/16 :goto_21

    .line 21
    :cond_a
    :goto_c
    invoke-virtual {v5, v11, v4, v9}, Lcom/google/crypto/tink/shaded/protobuf/n4;->m(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/m3;I)Z

    move-result v2
    :try_end_8
    .catch Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_8 .. :try_end_8} :catch_0
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    if-nez v2, :cond_c

    .line 22
    iget v0, v1, Lcom/google/crypto/tink/shaded/protobuf/r2;->k:I

    move-object v4, v11

    :goto_d
    iget v2, v1, Lcom/google/crypto/tink/shaded/protobuf/r2;->l:I

    if-ge v0, v2, :cond_b

    .line 23
    iget-object v2, v1, Lcom/google/crypto/tink/shaded/protobuf/r2;->j:[I

    aget v3, v2, v0

    move-object/from16 v6, p3

    move-object v2, v7

    .line 24
    invoke-direct/range {v1 .. v6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->p(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/n4;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v12, v5

    add-int/lit8 v0, v0, 0x1

    goto :goto_d

    :cond_b
    move-object v12, v5

    if-eqz v4, :cond_13

    .line 25
    invoke-virtual {v12, v7, v4}, Lcom/google/crypto/tink/shaded/protobuf/n4;->o(Ljava/lang/Object;Ljava/lang/Object;)V

    goto/16 :goto_24

    :cond_c
    move-object v12, v5

    :goto_e
    move-object v2, v7

    :goto_f
    move-object v5, v11

    goto/16 :goto_25

    :pswitch_0
    move-object v12, v5

    .line 26
    :try_start_9
    invoke-direct {v1, v7, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->R(Ljava/lang/Object;II)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 27
    invoke-direct {v1, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    move-result-object v10

    .line 28
    invoke-interface {v4, v5, v10, v6}, Lcom/google/crypto/tink/shaded/protobuf/m3;->J(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    .line 29
    invoke-direct {v1, v7, v2, v3, v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->t0(Ljava/lang/Object;IILjava/lang/Object;)V

    goto :goto_e

    :catchall_7
    move-exception v0

    goto :goto_9

    :pswitch_1
    move-object v12, v5

    .line 30
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v13

    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->F()J

    move-result-wide v15

    invoke-static/range {v15 .. v16}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    .line 31
    invoke-static {v7, v13, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/s4;->t0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 32
    invoke-direct {v1, v7, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->p0(Ljava/lang/Object;II)V

    goto :goto_e

    :pswitch_2
    move-object v12, v5

    .line 33
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v13

    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->e()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    .line 34
    invoke-static {v7, v13, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/s4;->t0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 35
    invoke-direct {v1, v7, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->p0(Ljava/lang/Object;II)V

    goto :goto_e

    :pswitch_3
    move-object v12, v5

    .line 36
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v13

    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->b()J

    move-result-wide v15

    invoke-static/range {v15 .. v16}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    .line 37
    invoke-static {v7, v13, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/s4;->t0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 38
    invoke-direct {v1, v7, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->p0(Ljava/lang/Object;II)V

    goto :goto_e

    :pswitch_4
    move-object v12, v5

    .line 39
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v13

    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->H()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    .line 40
    invoke-static {v7, v13, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/s4;->t0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 41
    invoke-direct {v1, v7, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->p0(Ljava/lang/Object;II)V

    goto :goto_e

    :pswitch_5
    move-object v12, v5

    .line 42
    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->d()I

    move-result v5

    .line 43
    invoke-direct {v1, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->s(I)Lcom/google/crypto/tink/shaded/protobuf/r1$e;

    move-result-object v13

    if-eqz v13, :cond_e

    .line 44
    invoke-interface {v13, v5}, Lcom/google/crypto/tink/shaded/protobuf/r1$e;->a(I)Z

    move-result v13

    if-eqz v13, :cond_d

    goto :goto_10

    .line 45
    :cond_d
    invoke-static {v7, v2, v5, v11, v12}, Lcom/google/crypto/tink/shaded/protobuf/q3;->O(Ljava/lang/Object;IILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/n4;)Ljava/lang/Object;

    move-result-object v5

    move-object v2, v7

    goto/16 :goto_25

    .line 46
    :cond_e
    :goto_10
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v13

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v7, v13, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/s4;->t0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 47
    invoke-direct {v1, v7, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->p0(Ljava/lang/Object;II)V

    goto/16 :goto_e

    :pswitch_6
    move-object v12, v5

    .line 48
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v13

    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->c()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    .line 49
    invoke-static {v7, v13, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/s4;->t0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 50
    invoke-direct {v1, v7, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->p0(Ljava/lang/Object;II)V

    goto/16 :goto_e

    :pswitch_7
    move-object v12, v5

    .line 51
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v13

    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->g()Lcom/google/crypto/tink/shaded/protobuf/u;

    move-result-object v5

    invoke-static {v7, v13, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/s4;->t0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 52
    invoke-direct {v1, v7, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->p0(Ljava/lang/Object;II)V

    goto/16 :goto_e

    :pswitch_8
    move-object v12, v5

    .line 53
    invoke-direct {v1, v7, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->R(Ljava/lang/Object;II)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 54
    invoke-direct {v1, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    move-result-object v10

    .line 55
    invoke-interface {v4, v5, v10, v6}, Lcom/google/crypto/tink/shaded/protobuf/m3;->Q(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    .line 56
    invoke-direct {v1, v7, v2, v3, v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->t0(Ljava/lang/Object;IILjava/lang/Object;)V

    goto/16 :goto_e

    :pswitch_9
    move-object v12, v5

    .line 57
    invoke-direct {v1, v7, v10, v4}, Lcom/google/crypto/tink/shaded/protobuf/r2;->l0(Ljava/lang/Object;ILcom/google/crypto/tink/shaded/protobuf/m3;)V

    .line 58
    invoke-direct {v1, v7, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->p0(Ljava/lang/Object;II)V

    goto/16 :goto_e

    :pswitch_a
    move-object v12, v5

    .line 59
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v13

    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->w()Z

    move-result v5

    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    .line 60
    invoke-static {v7, v13, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/s4;->t0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 61
    invoke-direct {v1, v7, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->p0(Ljava/lang/Object;II)V

    goto/16 :goto_e

    :pswitch_b
    move-object v12, v5

    .line 62
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v13

    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->E()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    .line 63
    invoke-static {v7, v13, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/s4;->t0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 64
    invoke-direct {v1, v7, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->p0(Ljava/lang/Object;II)V

    goto/16 :goto_e

    :pswitch_c
    move-object v12, v5

    .line 65
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v13

    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->u()J

    move-result-wide v15

    invoke-static/range {v15 .. v16}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    .line 66
    invoke-static {v7, v13, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/s4;->t0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 67
    invoke-direct {v1, v7, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->p0(Ljava/lang/Object;II)V

    goto/16 :goto_e

    :pswitch_d
    move-object v12, v5

    .line 68
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v13

    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->B()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    .line 69
    invoke-static {v7, v13, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/s4;->t0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 70
    invoke-direct {v1, v7, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->p0(Ljava/lang/Object;II)V

    goto/16 :goto_e

    :pswitch_e
    move-object v12, v5

    .line 71
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v13

    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->i()J

    move-result-wide v15

    invoke-static/range {v15 .. v16}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    .line 72
    invoke-static {v7, v13, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/s4;->t0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 73
    invoke-direct {v1, v7, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->p0(Ljava/lang/Object;II)V

    goto/16 :goto_e

    :pswitch_f
    move-object v12, v5

    .line 74
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v13

    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->t()J

    move-result-wide v15

    invoke-static/range {v15 .. v16}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    .line 75
    invoke-static {v7, v13, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/s4;->t0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 76
    invoke-direct {v1, v7, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->p0(Ljava/lang/Object;II)V

    goto/16 :goto_e

    :pswitch_10
    move-object v12, v5

    .line 77
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v13

    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->readFloat()F

    move-result v5

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    .line 78
    invoke-static {v7, v13, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/s4;->t0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 79
    invoke-direct {v1, v7, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->p0(Ljava/lang/Object;II)V

    goto/16 :goto_e

    :pswitch_11
    move-object v12, v5

    .line 80
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v13

    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->readDouble()D

    move-result-wide v15

    invoke-static/range {v15 .. v16}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v5

    .line 81
    invoke-static {v7, v13, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/s4;->t0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 82
    invoke-direct {v1, v7, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->p0(Ljava/lang/Object;II)V
    :try_end_9
    .catch Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_9 .. :try_end_9} :catch_1
    .catchall {:try_start_9 .. :try_end_9} :catchall_7

    goto/16 :goto_e

    :pswitch_12
    move-object v12, v5

    .line 83
    :try_start_a
    invoke-direct {v1, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->t(I)Ljava/lang/Object;

    move-result-object v4

    move-object v5, v6

    move-object v2, v7

    move-object/from16 v6, p4

    invoke-direct/range {v1 .. v6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->M(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/u0;Lcom/google/crypto/tink/shaded/protobuf/m3;)V
    :try_end_a
    .catch Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_a .. :try_end_a} :catch_3
    .catchall {:try_start_a .. :try_end_a} :catchall_8

    move-object/from16 v2, p3

    move-object/from16 v4, p4

    move-object/from16 v6, p5

    goto/16 :goto_f

    :catchall_8
    move-exception v0

    move-object/from16 v2, p3

    goto/16 :goto_5

    :catch_3
    move-object/from16 v2, p3

    move-object/from16 v4, p4

    move-object/from16 v6, p5

    goto/16 :goto_b

    :pswitch_13
    move-object v12, v5

    .line 84
    :try_start_b
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v4

    .line 85
    invoke-direct {v1, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    move-result-object v6
    :try_end_b
    .catch Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_b .. :try_end_b} :catch_3
    .catchall {:try_start_b .. :try_end_b} :catchall_a

    move-object/from16 v2, p3

    move-object/from16 v7, p5

    move-wide v3, v4

    move-object/from16 v5, p4

    .line 86
    :try_start_c
    invoke-direct/range {v1 .. v7}, Lcom/google/crypto/tink/shaded/protobuf/r2;->j0(Ljava/lang/Object;JLcom/google/crypto/tink/shaded/protobuf/m3;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V
    :try_end_c
    .catch Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_c .. :try_end_c} :catch_4
    .catchall {:try_start_c .. :try_end_c} :catchall_9

    move-object v7, v1

    move-object v1, v2

    move-object v13, v5

    :goto_11
    move-object/from16 v6, p5

    move-object v2, v1

    :goto_12
    move-object v1, v7

    move-object v4, v13

    goto/16 :goto_f

    :catchall_9
    move-exception v0

    move-object v7, v1

    move-object v1, v2

    :goto_13
    move-object v1, v7

    goto/16 :goto_5

    :catch_4
    move-object/from16 v6, p5

    move-object v4, v5

    goto/16 :goto_b

    :catchall_a
    move-exception v0

    move-object v7, v1

    move-object/from16 v1, p3

    :goto_14
    move-object v2, v1

    goto :goto_13

    :pswitch_14
    move-object v12, v7

    move-object v7, v1

    move-object v1, v12

    move-object v13, v4

    move-object v12, v5

    .line 87
    :try_start_d
    iget-object v2, v7, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 88
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v3

    invoke-interface {v2, v1, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/a2;->c(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v2

    .line 89
    invoke-interface {v13, v2}, Lcom/google/crypto/tink/shaded/protobuf/m3;->a(Ljava/util/List;)V

    goto :goto_11

    :catchall_b
    move-exception v0

    goto :goto_14

    :catch_5
    move-object/from16 v6, p5

    move-object v2, v1

    :goto_15
    move-object v1, v7

    move-object v5, v11

    :goto_16
    move-object v4, v13

    goto/16 :goto_21

    :pswitch_15
    move-object v12, v7

    move-object v7, v1

    move-object v1, v12

    move-object v13, v4

    move-object v12, v5

    .line 90
    iget-object v2, v7, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 91
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v3

    invoke-interface {v2, v1, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/a2;->c(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v2

    .line 92
    invoke-interface {v13, v2}, Lcom/google/crypto/tink/shaded/protobuf/m3;->h(Ljava/util/List;)V

    goto :goto_11

    :pswitch_16
    move-object v12, v7

    move-object v7, v1

    move-object v1, v12

    move-object v13, v4

    move-object v12, v5

    .line 93
    iget-object v2, v7, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 94
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v3

    invoke-interface {v2, v1, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/a2;->c(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v2

    .line 95
    invoke-interface {v13, v2}, Lcom/google/crypto/tink/shaded/protobuf/m3;->j(Ljava/util/List;)V

    goto :goto_11

    :pswitch_17
    move-object v12, v7

    move-object v7, v1

    move-object v1, v12

    move-object v13, v4

    move-object v12, v5

    .line 96
    iget-object v2, v7, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 97
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v3

    invoke-interface {v2, v1, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/a2;->c(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v2

    .line 98
    invoke-interface {v13, v2}, Lcom/google/crypto/tink/shaded/protobuf/m3;->v(Ljava/util/List;)V
    :try_end_d
    .catch Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_d .. :try_end_d} :catch_5
    .catchall {:try_start_d .. :try_end_d} :catchall_b

    goto :goto_11

    :pswitch_18
    move-object v12, v7

    move-object v7, v1

    move-object v1, v12

    move-object v13, v4

    move-object v12, v5

    .line 99
    :try_start_e
    iget-object v4, v7, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 100
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v5

    invoke-interface {v4, v1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/a2;->c(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v4

    .line 101
    invoke-interface {v13, v4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->z(Ljava/util/List;)V

    move-object v5, v4

    .line 102
    invoke-direct {v7, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->s(I)Lcom/google/crypto/tink/shaded/protobuf/r1$e;

    move-result-object v4
    :try_end_e
    .catch Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_e .. :try_end_e} :catch_7
    .catchall {:try_start_e .. :try_end_e} :catchall_d

    move-object v3, v5

    move-object v5, v11

    move-object v6, v12

    .line 103
    :try_start_f
    invoke-static/range {v1 .. v6}, Lcom/google/crypto/tink/shaded/protobuf/q3;->C(Ljava/lang/Object;ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/r1$e;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/n4;)Ljava/lang/Object;

    move-result-object v5
    :try_end_f
    .catch Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_f .. :try_end_f} :catch_6
    .catchall {:try_start_f .. :try_end_f} :catchall_c

    move-object v2, v1

    move-object/from16 v12, p1

    :goto_17
    move-object/from16 v6, p5

    move-object v1, v7

    move-object v4, v13

    goto/16 :goto_25

    :catchall_c
    move-exception v0

    move-object v2, v1

    :goto_18
    move-object/from16 v12, p1

    :goto_19
    move-object v1, v7

    goto/16 :goto_26

    :catch_6
    :goto_1a
    move-object/from16 v12, p1

    :goto_1b
    move-object/from16 v6, p5

    move-object v2, v1

    :goto_1c
    move-object v1, v7

    goto :goto_16

    :catchall_d
    move-exception v0

    move-object v2, v1

    move-object v5, v11

    goto :goto_18

    :catch_7
    move-object v5, v11

    goto :goto_1a

    :pswitch_19
    move-object v13, v4

    move-object v2, v7

    move-object v5, v11

    move-object v7, v1

    .line 104
    :try_start_10
    iget-object v1, v7, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 105
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v3

    invoke-interface {v1, v2, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/a2;->c(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    .line 106
    invoke-interface {v13, v1}, Lcom/google/crypto/tink/shaded/protobuf/m3;->D(Ljava/util/List;)V

    :goto_1d
    move-object/from16 v12, p1

    move-object/from16 v6, p5

    move-object v11, v5

    goto/16 :goto_12

    :catchall_e
    move-exception v0

    goto :goto_18

    :catch_8
    move-object/from16 v12, p1

    :goto_1e
    move-object/from16 v6, p5

    goto :goto_1c

    :pswitch_1a
    move-object v13, v4

    move-object v2, v7

    move-object v5, v11

    move-object v7, v1

    .line 107
    iget-object v1, v7, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 108
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v3

    invoke-interface {v1, v2, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/a2;->c(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    .line 109
    invoke-interface {v13, v1}, Lcom/google/crypto/tink/shaded/protobuf/m3;->f(Ljava/util/List;)V

    goto :goto_1d

    :pswitch_1b
    move-object v13, v4

    move-object v2, v7

    move-object v5, v11

    move-object v7, v1

    .line 110
    iget-object v1, v7, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 111
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v3

    invoke-interface {v1, v2, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/a2;->c(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    .line 112
    invoke-interface {v13, v1}, Lcom/google/crypto/tink/shaded/protobuf/m3;->l(Ljava/util/List;)V

    goto :goto_1d

    :pswitch_1c
    move-object v13, v4

    move-object v2, v7

    move-object v5, v11

    move-object v7, v1

    .line 113
    iget-object v1, v7, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 114
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v3

    invoke-interface {v1, v2, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/a2;->c(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    .line 115
    invoke-interface {v13, v1}, Lcom/google/crypto/tink/shaded/protobuf/m3;->C(Ljava/util/List;)V

    goto :goto_1d

    :pswitch_1d
    move-object v13, v4

    move-object v2, v7

    move-object v5, v11

    move-object v7, v1

    .line 116
    iget-object v1, v7, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 117
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v3

    invoke-interface {v1, v2, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/a2;->c(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    .line 118
    invoke-interface {v13, v1}, Lcom/google/crypto/tink/shaded/protobuf/m3;->k(Ljava/util/List;)V

    goto :goto_1d

    :pswitch_1e
    move-object v13, v4

    move-object v2, v7

    move-object v5, v11

    move-object v7, v1

    .line 119
    iget-object v1, v7, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 120
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v3

    invoke-interface {v1, v2, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/a2;->c(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    .line 121
    invoke-interface {v13, v1}, Lcom/google/crypto/tink/shaded/protobuf/m3;->x(Ljava/util/List;)V

    goto :goto_1d

    :pswitch_1f
    move-object v13, v4

    move-object v2, v7

    move-object v5, v11

    move-object v7, v1

    .line 122
    iget-object v1, v7, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 123
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v3

    invoke-interface {v1, v2, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/a2;->c(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    .line 124
    invoke-interface {v13, v1}, Lcom/google/crypto/tink/shaded/protobuf/m3;->y(Ljava/util/List;)V

    goto :goto_1d

    :pswitch_20
    move-object v13, v4

    move-object v2, v7

    move-object v5, v11

    move-object v7, v1

    .line 125
    iget-object v1, v7, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 126
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v3

    invoke-interface {v1, v2, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/a2;->c(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    .line 127
    invoke-interface {v13, v1}, Lcom/google/crypto/tink/shaded/protobuf/m3;->o(Ljava/util/List;)V

    goto/16 :goto_1d

    :pswitch_21
    move-object v13, v4

    move-object v2, v7

    move-object v5, v11

    move-object v7, v1

    .line 128
    iget-object v1, v7, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 129
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v3

    invoke-interface {v1, v2, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/a2;->c(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    .line 130
    invoke-interface {v13, v1}, Lcom/google/crypto/tink/shaded/protobuf/m3;->s(Ljava/util/List;)V

    goto/16 :goto_1d

    :pswitch_22
    move-object v13, v4

    move-object v2, v7

    move-object v5, v11

    move-object v7, v1

    .line 131
    iget-object v1, v7, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 132
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v3

    invoke-interface {v1, v2, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/a2;->c(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    .line 133
    invoke-interface {v13, v1}, Lcom/google/crypto/tink/shaded/protobuf/m3;->a(Ljava/util/List;)V

    goto/16 :goto_1d

    :pswitch_23
    move-object v13, v4

    move-object v2, v7

    move-object v5, v11

    move-object v7, v1

    .line 134
    iget-object v1, v7, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 135
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v3

    invoke-interface {v1, v2, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/a2;->c(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    .line 136
    invoke-interface {v13, v1}, Lcom/google/crypto/tink/shaded/protobuf/m3;->h(Ljava/util/List;)V

    goto/16 :goto_1d

    :pswitch_24
    move-object v13, v4

    move-object v2, v7

    move-object v5, v11

    move-object v7, v1

    .line 137
    iget-object v1, v7, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 138
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v3

    invoke-interface {v1, v2, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/a2;->c(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    .line 139
    invoke-interface {v13, v1}, Lcom/google/crypto/tink/shaded/protobuf/m3;->j(Ljava/util/List;)V

    goto/16 :goto_1d

    :pswitch_25
    move-object v13, v4

    move-object v2, v7

    move-object v5, v11

    move-object v7, v1

    .line 140
    iget-object v1, v7, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 141
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v3

    invoke-interface {v1, v2, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/a2;->c(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    .line 142
    invoke-interface {v13, v1}, Lcom/google/crypto/tink/shaded/protobuf/m3;->v(Ljava/util/List;)V
    :try_end_10
    .catch Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_10 .. :try_end_10} :catch_8
    .catchall {:try_start_10 .. :try_end_10} :catchall_e

    goto/16 :goto_1d

    :pswitch_26
    move-object v5, v7

    move-object v7, v1

    move v1, v2

    move-object v2, v5

    move-object v13, v4

    move-object v5, v11

    .line 143
    :try_start_11
    iget-object v4, v7, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 144
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v10

    invoke-interface {v4, v2, v10, v11}, Lcom/google/crypto/tink/shaded/protobuf/a2;->c(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v4

    .line 145
    invoke-interface {v13, v4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->z(Ljava/util/List;)V

    move-object v6, v4

    .line 146
    invoke-direct {v7, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->s(I)Lcom/google/crypto/tink/shaded/protobuf/r1$e;

    move-result-object v4
    :try_end_11
    .catch Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_11 .. :try_end_11} :catch_a
    .catchall {:try_start_11 .. :try_end_11} :catchall_10

    move-object v3, v2

    move v2, v1

    move-object v1, v3

    move-object v3, v6

    move-object/from16 v6, p1

    .line 147
    :try_start_12
    invoke-static/range {v1 .. v6}, Lcom/google/crypto/tink/shaded/protobuf/q3;->C(Ljava/lang/Object;ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/r1$e;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/n4;)Ljava/lang/Object;

    move-result-object v5
    :try_end_12
    .catch Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_12 .. :try_end_12} :catch_9
    .catchall {:try_start_12 .. :try_end_12} :catchall_f

    move-object v2, v1

    move-object v12, v6

    goto/16 :goto_17

    :catchall_f
    move-exception v0

    move-object v2, v1

    move-object v11, v5

    move-object v12, v6

    goto/16 :goto_19

    :catch_9
    move-object v11, v5

    move-object v12, v6

    goto/16 :goto_1b

    :catchall_10
    move-exception v0

    move-object/from16 v12, p1

    move-object v11, v5

    goto/16 :goto_19

    :catch_a
    move-object/from16 v12, p1

    move-object v11, v5

    goto/16 :goto_1e

    :pswitch_27
    move-object v13, v4

    move-object v12, v5

    move-object v2, v7

    move-object v7, v1

    .line 148
    :try_start_13
    iget-object v1, v7, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 149
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v3

    invoke-interface {v1, v2, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/a2;->c(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    .line 150
    invoke-interface {v13, v1}, Lcom/google/crypto/tink/shaded/protobuf/m3;->D(Ljava/util/List;)V

    :goto_1f
    move-object/from16 v6, p5

    goto/16 :goto_12

    :catchall_11
    move-exception v0

    goto/16 :goto_13

    :catch_b
    move-object/from16 v6, p5

    goto/16 :goto_15

    :pswitch_28
    move-object v13, v4

    move-object v12, v5

    move-object v2, v7

    move-object v7, v1

    .line 151
    iget-object v1, v7, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 152
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v3

    invoke-interface {v1, v2, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/a2;->c(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    .line 153
    invoke-interface {v13, v1}, Lcom/google/crypto/tink/shaded/protobuf/m3;->r(Ljava/util/List;)V
    :try_end_13
    .catch Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_13 .. :try_end_13} :catch_b
    .catchall {:try_start_13 .. :try_end_13} :catchall_11

    goto :goto_1f

    :pswitch_29
    move-object v13, v4

    move-object v12, v5

    move-object v2, v7

    move-object v7, v1

    .line 154
    :try_start_14
    invoke-direct {v7, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    move-result-object v5
    :try_end_14
    .catch Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_14 .. :try_end_14} :catch_c
    .catchall {:try_start_14 .. :try_end_14} :catchall_11

    move-object/from16 v6, p5

    move v3, v10

    .line 155
    :try_start_15
    invoke-direct/range {v1 .. v6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->k0(Ljava/lang/Object;ILcom/google/crypto/tink/shaded/protobuf/m3;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    goto/16 :goto_f

    :catchall_12
    move-exception v0

    goto/16 :goto_5

    :catch_c
    move-object/from16 v6, p5

    move-object v1, v7

    move-object v4, v13

    goto/16 :goto_b

    :pswitch_2a
    move-object v12, v5

    move-object v2, v7

    move v5, v10

    .line 156
    invoke-direct {v1, v2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/r2;->m0(Ljava/lang/Object;ILcom/google/crypto/tink/shaded/protobuf/m3;)V

    goto/16 :goto_f

    :pswitch_2b
    move-object v12, v5

    move-object v2, v7

    move v5, v10

    .line 157
    iget-object v3, v1, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 158
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v13

    invoke-interface {v3, v2, v13, v14}, Lcom/google/crypto/tink/shaded/protobuf/a2;->c(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v3

    .line 159
    invoke-interface {v4, v3}, Lcom/google/crypto/tink/shaded/protobuf/m3;->f(Ljava/util/List;)V

    goto/16 :goto_f

    :pswitch_2c
    move-object v12, v5

    move-object v2, v7

    move v5, v10

    .line 160
    iget-object v3, v1, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 161
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v13

    invoke-interface {v3, v2, v13, v14}, Lcom/google/crypto/tink/shaded/protobuf/a2;->c(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v3

    .line 162
    invoke-interface {v4, v3}, Lcom/google/crypto/tink/shaded/protobuf/m3;->l(Ljava/util/List;)V

    goto/16 :goto_f

    :pswitch_2d
    move-object v12, v5

    move-object v2, v7

    move v5, v10

    .line 163
    iget-object v3, v1, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 164
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v13

    invoke-interface {v3, v2, v13, v14}, Lcom/google/crypto/tink/shaded/protobuf/a2;->c(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v3

    .line 165
    invoke-interface {v4, v3}, Lcom/google/crypto/tink/shaded/protobuf/m3;->C(Ljava/util/List;)V

    goto/16 :goto_f

    :pswitch_2e
    move-object v12, v5

    move-object v2, v7

    move v5, v10

    .line 166
    iget-object v3, v1, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 167
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v13

    invoke-interface {v3, v2, v13, v14}, Lcom/google/crypto/tink/shaded/protobuf/a2;->c(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v3

    .line 168
    invoke-interface {v4, v3}, Lcom/google/crypto/tink/shaded/protobuf/m3;->k(Ljava/util/List;)V

    goto/16 :goto_f

    :pswitch_2f
    move-object v12, v5

    move-object v2, v7

    move v5, v10

    .line 169
    iget-object v3, v1, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 170
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v13

    invoke-interface {v3, v2, v13, v14}, Lcom/google/crypto/tink/shaded/protobuf/a2;->c(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v3

    .line 171
    invoke-interface {v4, v3}, Lcom/google/crypto/tink/shaded/protobuf/m3;->x(Ljava/util/List;)V

    goto/16 :goto_f

    :pswitch_30
    move-object v12, v5

    move-object v2, v7

    move v5, v10

    .line 172
    iget-object v3, v1, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 173
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v13

    invoke-interface {v3, v2, v13, v14}, Lcom/google/crypto/tink/shaded/protobuf/a2;->c(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v3

    .line 174
    invoke-interface {v4, v3}, Lcom/google/crypto/tink/shaded/protobuf/m3;->y(Ljava/util/List;)V

    goto/16 :goto_f

    :pswitch_31
    move-object v12, v5

    move-object v2, v7

    move v5, v10

    .line 175
    iget-object v3, v1, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 176
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v13

    invoke-interface {v3, v2, v13, v14}, Lcom/google/crypto/tink/shaded/protobuf/a2;->c(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v3

    .line 177
    invoke-interface {v4, v3}, Lcom/google/crypto/tink/shaded/protobuf/m3;->o(Ljava/util/List;)V

    goto/16 :goto_f

    :pswitch_32
    move-object v12, v5

    move-object v2, v7

    move v5, v10

    .line 178
    iget-object v3, v1, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 179
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v13

    invoke-interface {v3, v2, v13, v14}, Lcom/google/crypto/tink/shaded/protobuf/a2;->c(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v3

    .line 180
    invoke-interface {v4, v3}, Lcom/google/crypto/tink/shaded/protobuf/m3;->s(Ljava/util/List;)V

    goto/16 :goto_f

    :pswitch_33
    move-object v12, v5

    move-object v2, v7

    .line 181
    invoke-direct {v1, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->Q(Ljava/lang/Object;I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 182
    invoke-direct {v1, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    move-result-object v7

    .line 183
    invoke-interface {v4, v5, v7, v6}, Lcom/google/crypto/tink/shaded/protobuf/m3;->J(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    .line 184
    invoke-direct {v1, v2, v3, v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->s0(Ljava/lang/Object;ILjava/lang/Object;)V

    goto/16 :goto_f

    :pswitch_34
    move-object v12, v5

    move-object v2, v7

    move v5, v10

    .line 185
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v13

    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->F()J

    move-result-wide v8

    invoke-static {v2, v13, v14, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/s4;->r0(Ljava/lang/Object;JJ)V

    .line 186
    invoke-direct {v1, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->o0(Ljava/lang/Object;I)V

    goto/16 :goto_f

    :pswitch_35
    move-object v12, v5

    move-object v2, v7

    move v5, v10

    .line 187
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v8

    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->e()I

    move-result v5

    invoke-static {v2, v8, v9, v5}, Lcom/google/crypto/tink/shaded/protobuf/s4;->o0(Ljava/lang/Object;JI)V

    .line 188
    invoke-direct {v1, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->o0(Ljava/lang/Object;I)V

    goto/16 :goto_f

    :pswitch_36
    move-object v12, v5

    move-object v2, v7

    move v5, v10

    .line 189
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v8

    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->b()J

    move-result-wide v13

    invoke-static {v2, v8, v9, v13, v14}, Lcom/google/crypto/tink/shaded/protobuf/s4;->r0(Ljava/lang/Object;JJ)V

    .line 190
    invoke-direct {v1, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->o0(Ljava/lang/Object;I)V

    goto/16 :goto_f

    :pswitch_37
    move-object v12, v5

    move-object v2, v7

    move v5, v10

    .line 191
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v8

    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->H()I

    move-result v5

    invoke-static {v2, v8, v9, v5}, Lcom/google/crypto/tink/shaded/protobuf/s4;->o0(Ljava/lang/Object;JI)V

    .line 192
    invoke-direct {v1, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->o0(Ljava/lang/Object;I)V

    goto/16 :goto_f

    :pswitch_38
    move v8, v2

    move-object v12, v5

    move-object v2, v7

    move v5, v10

    .line 193
    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->d()I

    move-result v9

    .line 194
    invoke-direct {v1, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->s(I)Lcom/google/crypto/tink/shaded/protobuf/r1$e;

    move-result-object v13

    if-eqz v13, :cond_10

    .line 195
    invoke-interface {v13, v9}, Lcom/google/crypto/tink/shaded/protobuf/r1$e;->a(I)Z

    move-result v13

    if-eqz v13, :cond_f

    goto :goto_20

    .line 196
    :cond_f
    invoke-static {v2, v8, v9, v11, v12}, Lcom/google/crypto/tink/shaded/protobuf/q3;->O(Ljava/lang/Object;IILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/n4;)Ljava/lang/Object;

    move-result-object v5

    goto/16 :goto_25

    .line 197
    :cond_10
    :goto_20
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v13

    invoke-static {v2, v13, v14, v9}, Lcom/google/crypto/tink/shaded/protobuf/s4;->o0(Ljava/lang/Object;JI)V

    .line 198
    invoke-direct {v1, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->o0(Ljava/lang/Object;I)V

    goto/16 :goto_f

    :pswitch_39
    move-object v12, v5

    move-object v2, v7

    move v5, v10

    .line 199
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v8

    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->c()I

    move-result v5

    invoke-static {v2, v8, v9, v5}, Lcom/google/crypto/tink/shaded/protobuf/s4;->o0(Ljava/lang/Object;JI)V

    .line 200
    invoke-direct {v1, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->o0(Ljava/lang/Object;I)V

    goto/16 :goto_f

    :pswitch_3a
    move-object v12, v5

    move-object v2, v7

    move v5, v10

    .line 201
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v8

    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->g()Lcom/google/crypto/tink/shaded/protobuf/u;

    move-result-object v5

    invoke-static {v2, v8, v9, v5}, Lcom/google/crypto/tink/shaded/protobuf/s4;->t0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 202
    invoke-direct {v1, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->o0(Ljava/lang/Object;I)V

    goto/16 :goto_f

    :pswitch_3b
    move-object v12, v5

    move-object v2, v7

    .line 203
    invoke-direct {v1, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->Q(Ljava/lang/Object;I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 204
    invoke-direct {v1, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    move-result-object v8

    .line 205
    invoke-interface {v4, v5, v8, v6}, Lcom/google/crypto/tink/shaded/protobuf/m3;->Q(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    .line 206
    invoke-direct {v1, v2, v3, v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->s0(Ljava/lang/Object;ILjava/lang/Object;)V

    goto/16 :goto_f

    :pswitch_3c
    move-object v12, v5

    move-object v2, v7

    move v5, v10

    .line 207
    invoke-direct {v1, v2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/r2;->l0(Ljava/lang/Object;ILcom/google/crypto/tink/shaded/protobuf/m3;)V

    .line 208
    invoke-direct {v1, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->o0(Ljava/lang/Object;I)V

    goto/16 :goto_f

    :pswitch_3d
    move-object v12, v5

    move-object v2, v7

    move v5, v10

    .line 209
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v8

    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->w()Z

    move-result v5

    invoke-static {v2, v8, v9, v5}, Lcom/google/crypto/tink/shaded/protobuf/s4;->a0(Ljava/lang/Object;JZ)V

    .line 210
    invoke-direct {v1, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->o0(Ljava/lang/Object;I)V

    goto/16 :goto_f

    :pswitch_3e
    move-object v12, v5

    move-object v2, v7

    move v5, v10

    .line 211
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v8

    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->E()I

    move-result v5

    invoke-static {v2, v8, v9, v5}, Lcom/google/crypto/tink/shaded/protobuf/s4;->o0(Ljava/lang/Object;JI)V

    .line 212
    invoke-direct {v1, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->o0(Ljava/lang/Object;I)V

    goto/16 :goto_f

    :pswitch_3f
    move-object v12, v5

    move-object v2, v7

    move v5, v10

    .line 213
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v8

    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->u()J

    move-result-wide v13

    invoke-static {v2, v8, v9, v13, v14}, Lcom/google/crypto/tink/shaded/protobuf/s4;->r0(Ljava/lang/Object;JJ)V

    .line 214
    invoke-direct {v1, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->o0(Ljava/lang/Object;I)V

    goto/16 :goto_f

    :pswitch_40
    move-object v12, v5

    move-object v2, v7

    move v5, v10

    .line 215
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v8

    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->B()I

    move-result v5

    invoke-static {v2, v8, v9, v5}, Lcom/google/crypto/tink/shaded/protobuf/s4;->o0(Ljava/lang/Object;JI)V

    .line 216
    invoke-direct {v1, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->o0(Ljava/lang/Object;I)V

    goto/16 :goto_f

    :pswitch_41
    move-object v12, v5

    move-object v2, v7

    move v5, v10

    .line 217
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v8

    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->i()J

    move-result-wide v13

    invoke-static {v2, v8, v9, v13, v14}, Lcom/google/crypto/tink/shaded/protobuf/s4;->r0(Ljava/lang/Object;JJ)V

    .line 218
    invoke-direct {v1, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->o0(Ljava/lang/Object;I)V

    goto/16 :goto_f

    :pswitch_42
    move-object v12, v5

    move-object v2, v7

    move v5, v10

    .line 219
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v8

    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->t()J

    move-result-wide v13

    invoke-static {v2, v8, v9, v13, v14}, Lcom/google/crypto/tink/shaded/protobuf/s4;->r0(Ljava/lang/Object;JJ)V

    .line 220
    invoke-direct {v1, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->o0(Ljava/lang/Object;I)V

    goto/16 :goto_f

    :pswitch_43
    move-object v12, v5

    move-object v2, v7

    move v5, v10

    .line 221
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v8

    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->readFloat()F

    move-result v5

    invoke-static {v2, v8, v9, v5}, Lcom/google/crypto/tink/shaded/protobuf/s4;->l0(Ljava/lang/Object;JF)V

    .line 222
    invoke-direct {v1, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->o0(Ljava/lang/Object;I)V

    goto/16 :goto_f

    :pswitch_44
    move-object v12, v5

    move-object v2, v7

    move v5, v10

    .line 223
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->W(I)J

    move-result-wide v8

    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->readDouble()D

    move-result-wide v13

    invoke-static {v2, v8, v9, v13, v14}, Lcom/google/crypto/tink/shaded/protobuf/s4;->j0(Ljava/lang/Object;JD)V

    .line 224
    invoke-direct {v1, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->o0(Ljava/lang/Object;I)V
    :try_end_15
    .catch Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_15 .. :try_end_15} :catch_2
    .catchall {:try_start_15 .. :try_end_15} :catchall_12

    goto/16 :goto_f

    .line 225
    :goto_21
    :try_start_16
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-nez v5, :cond_11

    .line 226
    invoke-virtual {v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/n4;->f(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    move-object v5, v3

    :cond_11
    const/4 v7, 0x0

    goto :goto_22

    :catchall_13
    move-exception v0

    goto :goto_26

    .line 227
    :goto_22
    invoke-virtual {v12, v5, v4, v7}, Lcom/google/crypto/tink/shaded/protobuf/n4;->m(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/m3;I)Z

    move-result v3
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_13

    if-nez v3, :cond_14

    .line 228
    iget v0, v1, Lcom/google/crypto/tink/shaded/protobuf/r2;->k:I

    move-object v4, v5

    :goto_23
    iget v3, v1, Lcom/google/crypto/tink/shaded/protobuf/r2;->l:I

    if-ge v0, v3, :cond_12

    .line 229
    iget-object v3, v1, Lcom/google/crypto/tink/shaded/protobuf/r2;->j:[I

    aget v3, v3, v0

    move-object/from16 v6, p3

    move-object v5, v12

    .line 230
    invoke-direct/range {v1 .. v6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->p(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/n4;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    add-int/lit8 v0, v0, 0x1

    goto :goto_23

    :cond_12
    if-eqz v4, :cond_13

    .line 231
    invoke-virtual {v12, v2, v4}, Lcom/google/crypto/tink/shaded/protobuf/n4;->o(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_13
    :goto_24
    return-void

    :cond_14
    :goto_25
    move-object v4, v6

    goto/16 :goto_0

    :catchall_14
    move-exception v0

    move-object/from16 v12, p1

    move-object/from16 v2, p3

    move-object v11, v5

    .line 232
    :goto_26
    iget v3, v1, Lcom/google/crypto/tink/shaded/protobuf/r2;->k:I

    move v7, v3

    move-object v4, v5

    :goto_27
    iget v3, v1, Lcom/google/crypto/tink/shaded/protobuf/r2;->l:I

    if-ge v7, v3, :cond_15

    .line 233
    iget-object v3, v1, Lcom/google/crypto/tink/shaded/protobuf/r2;->j:[I

    aget v3, v3, v7

    move-object/from16 v6, p3

    move-object v5, v12

    .line 234
    invoke-direct/range {v1 .. v6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->p(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/n4;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    add-int/lit8 v7, v7, 0x1

    move-object/from16 v1, p0

    goto :goto_27

    :cond_15
    move-object v5, v12

    if-eqz v4, :cond_16

    .line 235
    invoke-virtual {v5, v2, v4}, Lcom/google/crypto/tink/shaded/protobuf/n4;->o(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 236
    :cond_16
    throw v0

    .line 19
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

.method private final M(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/u0;Lcom/google/crypto/tink/shaded/protobuf/m3;)V
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "message",
            "pos",
            "mapDefaultEntry",
            "extensionRegistry",
            "reader"
        }
    .end annotation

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
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            "Lcom/google/crypto/tink/shaded/protobuf/m3;",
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
    invoke-direct {p0, p2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->v0(I)I

    .line 4
    move-result p2

    .line 5
    const v0, 0xfffff

    .line 8
    and-int/2addr p2, v0

    .line 9
    int-to-long v0, p2

    .line 10
    invoke-static {p1, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 13
    move-result-object p2

    .line 14
    if-nez p2, :cond_0

    .line 16
    iget-object p2, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->q:Lcom/google/crypto/tink/shaded/protobuf/j2;

    .line 18
    invoke-interface {p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/j2;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    move-result-object p2

    .line 22
    invoke-static {p1, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->t0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object v2, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->q:Lcom/google/crypto/tink/shaded/protobuf/j2;

    .line 28
    invoke-interface {v2, p2}, Lcom/google/crypto/tink/shaded/protobuf/j2;->h(Ljava/lang/Object;)Z

    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_1

    .line 34
    iget-object v2, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->q:Lcom/google/crypto/tink/shaded/protobuf/j2;

    .line 36
    invoke-interface {v2, p3}, Lcom/google/crypto/tink/shaded/protobuf/j2;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    move-result-object v2

    .line 40
    iget-object v3, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->q:Lcom/google/crypto/tink/shaded/protobuf/j2;

    .line 42
    invoke-interface {v3, v2, p2}, Lcom/google/crypto/tink/shaded/protobuf/j2;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    invoke-static {p1, v0, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->t0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 48
    move-object p2, v2

    .line 49
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->q:Lcom/google/crypto/tink/shaded/protobuf/j2;

    .line 51
    invoke-interface {p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/j2;->e(Ljava/lang/Object;)Ljava/util/Map;

    .line 54
    move-result-object p1

    .line 55
    iget-object p2, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->q:Lcom/google/crypto/tink/shaded/protobuf/j2;

    .line 57
    invoke-interface {p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/j2;->b(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/h2$b;

    .line 60
    move-result-object p2

    .line 61
    invoke-interface {p5, p1, p2, p4}, Lcom/google/crypto/tink/shaded/protobuf/m3;->M(Ljava/util/Map;Lcom/google/crypto/tink/shaded/protobuf/h2$b;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    .line 64
    return-void
.end method

.method private N(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 5
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "targetParent",
            "sourceParent",
            "pos"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;I)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    invoke-direct {p0, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->v0(I)I

    .line 11
    move-result v0

    .line 12
    const v1, 0xfffff

    .line 15
    and-int/2addr v0, v1

    .line 16
    int-to-long v0, v0

    .line 17
    sget-object v2, Lcom/google/crypto/tink/shaded/protobuf/r2;->G:Lsun/misc/Unsafe;

    .line 19
    invoke-virtual {v2, p2, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 22
    move-result-object v3

    .line 23
    if-eqz v3, :cond_4

    .line 25
    invoke-direct {p0, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 28
    move-result-object p2

    .line 29
    invoke-direct {p0, p1, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 32
    move-result v4

    .line 33
    if-nez v4, :cond_2

    .line 35
    invoke-static {v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->G(Ljava/lang/Object;)Z

    .line 38
    move-result v4

    .line 39
    if-nez v4, :cond_1

    .line 41
    invoke-virtual {v2, p1, v0, v1, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-interface {p2}, Lcom/google/crypto/tink/shaded/protobuf/o3;->e()Ljava/lang/Object;

    .line 48
    move-result-object v4

    .line 49
    invoke-interface {p2, v4, v3}, Lcom/google/crypto/tink/shaded/protobuf/o3;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 52
    invoke-virtual {v2, p1, v0, v1, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 55
    :goto_0
    invoke-direct {p0, p1, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->o0(Ljava/lang/Object;I)V

    .line 58
    return-void

    .line 59
    :cond_2
    invoke-virtual {v2, p1, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 62
    move-result-object p3

    .line 63
    invoke-static {p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->G(Ljava/lang/Object;)Z

    .line 66
    move-result v4

    .line 67
    if-nez v4, :cond_3

    .line 69
    invoke-interface {p2}, Lcom/google/crypto/tink/shaded/protobuf/o3;->e()Ljava/lang/Object;

    .line 72
    move-result-object v4

    .line 73
    invoke-interface {p2, v4, p3}, Lcom/google/crypto/tink/shaded/protobuf/o3;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 76
    invoke-virtual {v2, p1, v0, v1, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 79
    move-object p3, v4

    .line 80
    :cond_3
    invoke-interface {p2, p3, v3}, Lcom/google/crypto/tink/shaded/protobuf/o3;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 83
    return-void

    .line 84
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 86
    new-instance v0, Ljava/lang/StringBuilder;

    .line 88
    const-string v1, "Source subfield "

    .line 90
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 93
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 95
    aget p3, v1, p3

    .line 97
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 100
    const-string p3, " is present but null: "

    .line 102
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 108
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 111
    move-result-object p2

    .line 112
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 115
    throw p1
.end method

.method private O(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "targetParent",
            "sourceParent",
            "pos"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;I)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 3
    aget v0, v0, p3

    .line 5
    invoke-direct {p0, p2, v0, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 11
    return-void

    .line 12
    :cond_0
    invoke-direct {p0, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->v0(I)I

    .line 15
    move-result v1

    .line 16
    const v2, 0xfffff

    .line 19
    and-int/2addr v1, v2

    .line 20
    int-to-long v1, v1

    .line 21
    sget-object v3, Lcom/google/crypto/tink/shaded/protobuf/r2;->G:Lsun/misc/Unsafe;

    .line 23
    invoke-virtual {v3, p2, v1, v2}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 26
    move-result-object v4

    .line 27
    if-eqz v4, :cond_4

    .line 29
    invoke-direct {p0, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 32
    move-result-object p2

    .line 33
    invoke-direct {p0, p1, v0, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 36
    move-result v5

    .line 37
    if-nez v5, :cond_2

    .line 39
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/r2;->G(Ljava/lang/Object;)Z

    .line 42
    move-result v5

    .line 43
    if-nez v5, :cond_1

    .line 45
    invoke-virtual {v3, p1, v1, v2, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 48
    goto :goto_0

    .line 49
    :cond_1
    invoke-interface {p2}, Lcom/google/crypto/tink/shaded/protobuf/o3;->e()Ljava/lang/Object;

    .line 52
    move-result-object v5

    .line 53
    invoke-interface {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/o3;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 56
    invoke-virtual {v3, p1, v1, v2, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 59
    :goto_0
    invoke-direct {p0, p1, v0, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->p0(Ljava/lang/Object;II)V

    .line 62
    return-void

    .line 63
    :cond_2
    invoke-virtual {v3, p1, v1, v2}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 66
    move-result-object p3

    .line 67
    invoke-static {p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->G(Ljava/lang/Object;)Z

    .line 70
    move-result v0

    .line 71
    if-nez v0, :cond_3

    .line 73
    invoke-interface {p2}, Lcom/google/crypto/tink/shaded/protobuf/o3;->e()Ljava/lang/Object;

    .line 76
    move-result-object v0

    .line 77
    invoke-interface {p2, v0, p3}, Lcom/google/crypto/tink/shaded/protobuf/o3;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 80
    invoke-virtual {v3, p1, v1, v2, v0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 83
    move-object p3, v0

    .line 84
    :cond_3
    invoke-interface {p2, p3, v4}, Lcom/google/crypto/tink/shaded/protobuf/o3;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 87
    return-void

    .line 88
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 90
    new-instance v0, Ljava/lang/StringBuilder;

    .line 92
    const-string v1, "Source subfield "

    .line 94
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 97
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 99
    aget p3, v1, p3

    .line 101
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 104
    const-string p3, " is present but null: "

    .line 106
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 112
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    move-result-object p2

    .line 116
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 119
    throw p1
.end method

.method private P(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 5
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "message",
            "other",
            "pos"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;I)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->v0(I)I

    .line 4
    move-result v0

    .line 5
    const v1, 0xfffff

    .line 8
    and-int/2addr v1, v0

    .line 9
    int-to-long v1, v1

    .line 10
    iget-object v3, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 12
    aget v3, v3, p3

    .line 14
    invoke-static {v0}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u0(I)I

    .line 17
    move-result v0

    .line 18
    packed-switch v0, :pswitch_data_0

    .line 21
    goto/16 :goto_0

    .line 23
    :pswitch_0
    invoke-direct {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->O(Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 26
    return-void

    .line 27
    :pswitch_1
    invoke-direct {p0, p2, v3, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 33
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 36
    move-result-object p2

    .line 37
    invoke-static {p1, v1, v2, p2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->t0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 40
    invoke-direct {p0, p1, v3, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->p0(Ljava/lang/Object;II)V

    .line 43
    return-void

    .line 44
    :pswitch_2
    invoke-direct {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->O(Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 47
    return-void

    .line 48
    :pswitch_3
    invoke-direct {p0, p2, v3, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_0

    .line 54
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 57
    move-result-object p2

    .line 58
    invoke-static {p1, v1, v2, p2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->t0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 61
    invoke-direct {p0, p1, v3, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->p0(Ljava/lang/Object;II)V

    .line 64
    return-void

    .line 65
    :pswitch_4
    iget-object p3, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->q:Lcom/google/crypto/tink/shaded/protobuf/j2;

    .line 67
    invoke-static {p3, p1, p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/q3;->I(Lcom/google/crypto/tink/shaded/protobuf/j2;Ljava/lang/Object;Ljava/lang/Object;J)V

    .line 70
    return-void

    .line 71
    :pswitch_5
    iget-object p3, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 73
    invoke-interface {p3, p1, p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/a2;->a(Ljava/lang/Object;Ljava/lang/Object;J)V

    .line 76
    return-void

    .line 77
    :pswitch_6
    invoke-direct {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->N(Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 80
    return-void

    .line 81
    :pswitch_7
    invoke-direct {p0, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_0

    .line 87
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->N(Ljava/lang/Object;J)J

    .line 90
    move-result-wide v3

    .line 91
    invoke-static {p1, v1, v2, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/s4;->r0(Ljava/lang/Object;JJ)V

    .line 94
    invoke-direct {p0, p1, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->o0(Ljava/lang/Object;I)V

    .line 97
    return-void

    .line 98
    :pswitch_8
    invoke-direct {p0, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 101
    move-result v0

    .line 102
    if-eqz v0, :cond_0

    .line 104
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

    .line 107
    move-result p2

    .line 108
    invoke-static {p1, v1, v2, p2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->o0(Ljava/lang/Object;JI)V

    .line 111
    invoke-direct {p0, p1, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->o0(Ljava/lang/Object;I)V

    .line 114
    return-void

    .line 115
    :pswitch_9
    invoke-direct {p0, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 118
    move-result v0

    .line 119
    if-eqz v0, :cond_0

    .line 121
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->N(Ljava/lang/Object;J)J

    .line 124
    move-result-wide v3

    .line 125
    invoke-static {p1, v1, v2, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/s4;->r0(Ljava/lang/Object;JJ)V

    .line 128
    invoke-direct {p0, p1, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->o0(Ljava/lang/Object;I)V

    .line 131
    return-void

    .line 132
    :pswitch_a
    invoke-direct {p0, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 135
    move-result v0

    .line 136
    if-eqz v0, :cond_0

    .line 138
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

    .line 141
    move-result p2

    .line 142
    invoke-static {p1, v1, v2, p2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->o0(Ljava/lang/Object;JI)V

    .line 145
    invoke-direct {p0, p1, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->o0(Ljava/lang/Object;I)V

    .line 148
    return-void

    .line 149
    :pswitch_b
    invoke-direct {p0, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 152
    move-result v0

    .line 153
    if-eqz v0, :cond_0

    .line 155
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

    .line 158
    move-result p2

    .line 159
    invoke-static {p1, v1, v2, p2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->o0(Ljava/lang/Object;JI)V

    .line 162
    invoke-direct {p0, p1, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->o0(Ljava/lang/Object;I)V

    .line 165
    return-void

    .line 166
    :pswitch_c
    invoke-direct {p0, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 169
    move-result v0

    .line 170
    if-eqz v0, :cond_0

    .line 172
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

    .line 175
    move-result p2

    .line 176
    invoke-static {p1, v1, v2, p2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->o0(Ljava/lang/Object;JI)V

    .line 179
    invoke-direct {p0, p1, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->o0(Ljava/lang/Object;I)V

    .line 182
    return-void

    .line 183
    :pswitch_d
    invoke-direct {p0, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 186
    move-result v0

    .line 187
    if-eqz v0, :cond_0

    .line 189
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 192
    move-result-object p2

    .line 193
    invoke-static {p1, v1, v2, p2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->t0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 196
    invoke-direct {p0, p1, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->o0(Ljava/lang/Object;I)V

    .line 199
    return-void

    .line 200
    :pswitch_e
    invoke-direct {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->N(Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 203
    return-void

    .line 204
    :pswitch_f
    invoke-direct {p0, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 207
    move-result v0

    .line 208
    if-eqz v0, :cond_0

    .line 210
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 213
    move-result-object p2

    .line 214
    invoke-static {p1, v1, v2, p2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->t0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 217
    invoke-direct {p0, p1, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->o0(Ljava/lang/Object;I)V

    .line 220
    return-void

    .line 221
    :pswitch_10
    invoke-direct {p0, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 224
    move-result v0

    .line 225
    if-eqz v0, :cond_0

    .line 227
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->w(Ljava/lang/Object;J)Z

    .line 230
    move-result p2

    .line 231
    invoke-static {p1, v1, v2, p2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->a0(Ljava/lang/Object;JZ)V

    .line 234
    invoke-direct {p0, p1, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->o0(Ljava/lang/Object;I)V

    .line 237
    return-void

    .line 238
    :pswitch_11
    invoke-direct {p0, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 241
    move-result v0

    .line 242
    if-eqz v0, :cond_0

    .line 244
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

    .line 247
    move-result p2

    .line 248
    invoke-static {p1, v1, v2, p2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->o0(Ljava/lang/Object;JI)V

    .line 251
    invoke-direct {p0, p1, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->o0(Ljava/lang/Object;I)V

    .line 254
    return-void

    .line 255
    :pswitch_12
    invoke-direct {p0, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 258
    move-result v0

    .line 259
    if-eqz v0, :cond_0

    .line 261
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->N(Ljava/lang/Object;J)J

    .line 264
    move-result-wide v3

    .line 265
    invoke-static {p1, v1, v2, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/s4;->r0(Ljava/lang/Object;JJ)V

    .line 268
    invoke-direct {p0, p1, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->o0(Ljava/lang/Object;I)V

    .line 271
    return-void

    .line 272
    :pswitch_13
    invoke-direct {p0, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 275
    move-result v0

    .line 276
    if-eqz v0, :cond_0

    .line 278
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

    .line 281
    move-result p2

    .line 282
    invoke-static {p1, v1, v2, p2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->o0(Ljava/lang/Object;JI)V

    .line 285
    invoke-direct {p0, p1, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->o0(Ljava/lang/Object;I)V

    .line 288
    return-void

    .line 289
    :pswitch_14
    invoke-direct {p0, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 292
    move-result v0

    .line 293
    if-eqz v0, :cond_0

    .line 295
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->N(Ljava/lang/Object;J)J

    .line 298
    move-result-wide v3

    .line 299
    invoke-static {p1, v1, v2, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/s4;->r0(Ljava/lang/Object;JJ)V

    .line 302
    invoke-direct {p0, p1, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->o0(Ljava/lang/Object;I)V

    .line 305
    return-void

    .line 306
    :pswitch_15
    invoke-direct {p0, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 309
    move-result v0

    .line 310
    if-eqz v0, :cond_0

    .line 312
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->N(Ljava/lang/Object;J)J

    .line 315
    move-result-wide v3

    .line 316
    invoke-static {p1, v1, v2, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/s4;->r0(Ljava/lang/Object;JJ)V

    .line 319
    invoke-direct {p0, p1, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->o0(Ljava/lang/Object;I)V

    .line 322
    return-void

    .line 323
    :pswitch_16
    invoke-direct {p0, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 326
    move-result v0

    .line 327
    if-eqz v0, :cond_0

    .line 329
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->H(Ljava/lang/Object;J)F

    .line 332
    move-result p2

    .line 333
    invoke-static {p1, v1, v2, p2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->l0(Ljava/lang/Object;JF)V

    .line 336
    invoke-direct {p0, p1, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->o0(Ljava/lang/Object;I)V

    .line 339
    return-void

    .line 340
    :pswitch_17
    invoke-direct {p0, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 343
    move-result v0

    .line 344
    if-eqz v0, :cond_0

    .line 346
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->F(Ljava/lang/Object;J)D

    .line 349
    move-result-wide v3

    .line 350
    invoke-static {p1, v1, v2, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/s4;->j0(Ljava/lang/Object;JD)V

    .line 353
    invoke-direct {p0, p1, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->o0(Ljava/lang/Object;I)V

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

.method private Q(Ljava/lang/Object;I)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "message",
            "pos"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;I)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->v0(I)I

    .line 8
    move-result v1

    .line 9
    const v2, 0xfffff

    .line 12
    and-int/2addr v1, v2

    .line 13
    int-to-long v1, v1

    .line 14
    invoke-direct {p0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 17
    move-result p2

    .line 18
    if-nez p2, :cond_0

    .line 20
    invoke-interface {v0}, Lcom/google/crypto/tink/shaded/protobuf/o3;->e()Ljava/lang/Object;

    .line 23
    move-result-object p1

    .line 24
    return-object p1

    .line 25
    :cond_0
    sget-object p2, Lcom/google/crypto/tink/shaded/protobuf/r2;->G:Lsun/misc/Unsafe;

    .line 27
    invoke-virtual {p2, p1, v1, v2}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 30
    move-result-object p1

    .line 31
    invoke-static {p1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->G(Ljava/lang/Object;)Z

    .line 34
    move-result p2

    .line 35
    if-eqz p2, :cond_1

    .line 37
    return-object p1

    .line 38
    :cond_1
    invoke-interface {v0}, Lcom/google/crypto/tink/shaded/protobuf/o3;->e()Ljava/lang/Object;

    .line 41
    move-result-object p2

    .line 42
    if-eqz p1, :cond_2

    .line 44
    invoke-interface {v0, p2, p1}, Lcom/google/crypto/tink/shaded/protobuf/o3;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 47
    :cond_2
    return-object p2
.end method

.method private R(Ljava/lang/Object;II)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "message",
            "fieldNumber",
            "pos"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;II)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 8
    move-result p2

    .line 9
    if-nez p2, :cond_0

    .line 11
    invoke-interface {v0}, Lcom/google/crypto/tink/shaded/protobuf/o3;->e()Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    sget-object p2, Lcom/google/crypto/tink/shaded/protobuf/r2;->G:Lsun/misc/Unsafe;

    .line 18
    invoke-direct {p0, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->v0(I)I

    .line 21
    move-result p3

    .line 22
    const v1, 0xfffff

    .line 25
    and-int/2addr p3, v1

    .line 26
    int-to-long v1, p3

    .line 27
    invoke-virtual {p2, p1, v1, v2}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 30
    move-result-object p1

    .line 31
    invoke-static {p1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->G(Ljava/lang/Object;)Z

    .line 34
    move-result p2

    .line 35
    if-eqz p2, :cond_1

    .line 37
    return-object p1

    .line 38
    :cond_1
    invoke-interface {v0}, Lcom/google/crypto/tink/shaded/protobuf/o3;->e()Ljava/lang/Object;

    .line 41
    move-result-object p2

    .line 42
    if-eqz p1, :cond_2

    .line 44
    invoke-interface {v0, p2, p1}, Lcom/google/crypto/tink/shaded/protobuf/o3;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 47
    :cond_2
    return-object p2
.end method

.method static S(Ljava/lang/Class;Lcom/google/crypto/tink/shaded/protobuf/m2;Lcom/google/crypto/tink/shaded/protobuf/y2;Lcom/google/crypto/tink/shaded/protobuf/a2;Lcom/google/crypto/tink/shaded/protobuf/n4;Lcom/google/crypto/tink/shaded/protobuf/v0;Lcom/google/crypto/tink/shaded/protobuf/j2;)Lcom/google/crypto/tink/shaded/protobuf/r2;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "messageClass",
            "messageInfo",
            "newInstanceSchema",
            "listFieldSchema",
            "unknownFieldSchema",
            "extensionSchema",
            "mapFieldSchema"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/m2;",
            "Lcom/google/crypto/tink/shaded/protobuf/y2;",
            "Lcom/google/crypto/tink/shaded/protobuf/a2;",
            "Lcom/google/crypto/tink/shaded/protobuf/n4<",
            "**>;",
            "Lcom/google/crypto/tink/shaded/protobuf/v0<",
            "*>;",
            "Lcom/google/crypto/tink/shaded/protobuf/j2;",
            ")",
            "Lcom/google/crypto/tink/shaded/protobuf/r2<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of p0, p1, Lcom/google/crypto/tink/shaded/protobuf/l3;

    .line 3
    if-eqz p0, :cond_0

    .line 5
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/l3;

    .line 7
    invoke-static/range {p1 .. p6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->U(Lcom/google/crypto/tink/shaded/protobuf/l3;Lcom/google/crypto/tink/shaded/protobuf/y2;Lcom/google/crypto/tink/shaded/protobuf/a2;Lcom/google/crypto/tink/shaded/protobuf/n4;Lcom/google/crypto/tink/shaded/protobuf/v0;Lcom/google/crypto/tink/shaded/protobuf/j2;)Lcom/google/crypto/tink/shaded/protobuf/r2;

    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/a4;

    .line 14
    invoke-static/range {p1 .. p6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->T(Lcom/google/crypto/tink/shaded/protobuf/a4;Lcom/google/crypto/tink/shaded/protobuf/y2;Lcom/google/crypto/tink/shaded/protobuf/a2;Lcom/google/crypto/tink/shaded/protobuf/n4;Lcom/google/crypto/tink/shaded/protobuf/v0;Lcom/google/crypto/tink/shaded/protobuf/j2;)Lcom/google/crypto/tink/shaded/protobuf/r2;

    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method static T(Lcom/google/crypto/tink/shaded/protobuf/a4;Lcom/google/crypto/tink/shaded/protobuf/y2;Lcom/google/crypto/tink/shaded/protobuf/a2;Lcom/google/crypto/tink/shaded/protobuf/n4;Lcom/google/crypto/tink/shaded/protobuf/v0;Lcom/google/crypto/tink/shaded/protobuf/j2;)Lcom/google/crypto/tink/shaded/protobuf/r2;
    .locals 20
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "messageInfo",
            "newInstanceSchema",
            "listFieldSchema",
            "unknownFieldSchema",
            "extensionSchema",
            "mapFieldSchema"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/google/crypto/tink/shaded/protobuf/a4;",
            "Lcom/google/crypto/tink/shaded/protobuf/y2;",
            "Lcom/google/crypto/tink/shaded/protobuf/a2;",
            "Lcom/google/crypto/tink/shaded/protobuf/n4<",
            "**>;",
            "Lcom/google/crypto/tink/shaded/protobuf/v0<",
            "*>;",
            "Lcom/google/crypto/tink/shaded/protobuf/j2;",
            ")",
            "Lcom/google/crypto/tink/shaded/protobuf/r2<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual/range {p0 .. p0}, Lcom/google/crypto/tink/shaded/protobuf/a4;->d()[Lcom/google/crypto/tink/shaded/protobuf/z0;

    .line 4
    move-result-object v0

    .line 5
    array-length v1, v0

    .line 6
    const/4 v2, 0x0

    .line 7
    if-nez v1, :cond_0

    .line 9
    move v7, v2

    .line 10
    move v8, v7

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    aget-object v1, v0, v2

    .line 14
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/z0;->o()I

    .line 17
    move-result v1

    .line 18
    array-length v3, v0

    .line 19
    add-int/lit8 v3, v3, -0x1

    .line 21
    aget-object v3, v0, v3

    .line 23
    invoke-virtual {v3}, Lcom/google/crypto/tink/shaded/protobuf/z0;->o()I

    .line 26
    move-result v3

    .line 27
    move v7, v1

    .line 28
    move v8, v3

    .line 29
    :goto_0
    array-length v1, v0

    .line 30
    mul-int/lit8 v3, v1, 0x3

    .line 32
    new-array v5, v3, [I

    .line 34
    mul-int/lit8 v1, v1, 0x2

    .line 36
    new-array v6, v1, [Ljava/lang/Object;

    .line 38
    array-length v1, v0

    .line 39
    move v3, v2

    .line 40
    move v4, v3

    .line 41
    move v9, v4

    .line 42
    :goto_1
    const/16 v10, 0x31

    .line 44
    const/16 v11, 0x12

    .line 46
    if-ge v3, v1, :cond_3

    .line 48
    aget-object v12, v0, v3

    .line 50
    invoke-virtual {v12}, Lcom/google/crypto/tink/shaded/protobuf/z0;->w()Lcom/google/crypto/tink/shaded/protobuf/f1;

    .line 53
    move-result-object v13

    .line 54
    sget-object v14, Lcom/google/crypto/tink/shaded/protobuf/f1;->MAP:Lcom/google/crypto/tink/shaded/protobuf/f1;

    .line 56
    if-ne v13, v14, :cond_1

    .line 58
    add-int/lit8 v4, v4, 0x1

    .line 60
    goto :goto_2

    .line 61
    :cond_1
    invoke-virtual {v12}, Lcom/google/crypto/tink/shaded/protobuf/z0;->w()Lcom/google/crypto/tink/shaded/protobuf/f1;

    .line 64
    move-result-object v13

    .line 65
    invoke-virtual {v13}, Lcom/google/crypto/tink/shaded/protobuf/f1;->id()I

    .line 68
    move-result v13

    .line 69
    if-lt v13, v11, :cond_2

    .line 71
    invoke-virtual {v12}, Lcom/google/crypto/tink/shaded/protobuf/z0;->w()Lcom/google/crypto/tink/shaded/protobuf/f1;

    .line 74
    move-result-object v11

    .line 75
    invoke-virtual {v11}, Lcom/google/crypto/tink/shaded/protobuf/f1;->id()I

    .line 78
    move-result v11

    .line 79
    if-gt v11, v10, :cond_2

    .line 81
    add-int/lit8 v9, v9, 0x1

    .line 83
    :cond_2
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 85
    goto :goto_1

    .line 86
    :cond_3
    const/4 v1, 0x0

    .line 87
    if-lez v4, :cond_4

    .line 89
    new-array v3, v4, [I

    .line 91
    goto :goto_3

    .line 92
    :cond_4
    move-object v3, v1

    .line 93
    :goto_3
    if-lez v9, :cond_5

    .line 95
    new-array v1, v9, [I

    .line 97
    :cond_5
    invoke-virtual/range {p0 .. p0}, Lcom/google/crypto/tink/shaded/protobuf/a4;->c()[I

    .line 100
    move-result-object v4

    .line 101
    if-nez v4, :cond_6

    .line 103
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/r2;->z:[I

    .line 105
    :cond_6
    move v9, v2

    .line 106
    move v12, v9

    .line 107
    move v13, v12

    .line 108
    move v14, v13

    .line 109
    move v15, v14

    .line 110
    :goto_4
    array-length v2, v0

    .line 111
    if-ge v9, v2, :cond_a

    .line 113
    aget-object v2, v0, v9

    .line 115
    invoke-virtual {v2}, Lcom/google/crypto/tink/shaded/protobuf/z0;->o()I

    .line 118
    move-result v10

    .line 119
    invoke-static {v2, v5, v12, v6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->r0(Lcom/google/crypto/tink/shaded/protobuf/z0;[II[Ljava/lang/Object;)V

    .line 122
    array-length v11, v4

    .line 123
    if-ge v13, v11, :cond_7

    .line 125
    aget v11, v4, v13

    .line 127
    if-ne v11, v10, :cond_7

    .line 129
    add-int/lit8 v10, v13, 0x1

    .line 131
    aput v12, v4, v13

    .line 133
    move v13, v10

    .line 134
    :cond_7
    invoke-virtual {v2}, Lcom/google/crypto/tink/shaded/protobuf/z0;->w()Lcom/google/crypto/tink/shaded/protobuf/f1;

    .line 137
    move-result-object v10

    .line 138
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/f1;->MAP:Lcom/google/crypto/tink/shaded/protobuf/f1;

    .line 140
    if-ne v10, v11, :cond_9

    .line 142
    add-int/lit8 v2, v14, 0x1

    .line 144
    aput v12, v3, v14

    .line 146
    move v14, v2

    .line 147
    :cond_8
    move/from16 v17, v12

    .line 149
    goto :goto_5

    .line 150
    :cond_9
    invoke-virtual {v2}, Lcom/google/crypto/tink/shaded/protobuf/z0;->w()Lcom/google/crypto/tink/shaded/protobuf/f1;

    .line 153
    move-result-object v10

    .line 154
    invoke-virtual {v10}, Lcom/google/crypto/tink/shaded/protobuf/f1;->id()I

    .line 157
    move-result v10

    .line 158
    const/16 v11, 0x12

    .line 160
    if-lt v10, v11, :cond_8

    .line 162
    invoke-virtual {v2}, Lcom/google/crypto/tink/shaded/protobuf/z0;->w()Lcom/google/crypto/tink/shaded/protobuf/f1;

    .line 165
    move-result-object v10

    .line 166
    invoke-virtual {v10}, Lcom/google/crypto/tink/shaded/protobuf/f1;->id()I

    .line 169
    move-result v10

    .line 170
    const/16 v11, 0x31

    .line 172
    if-gt v10, v11, :cond_8

    .line 174
    add-int/lit8 v10, v15, 0x1

    .line 176
    invoke-virtual {v2}, Lcom/google/crypto/tink/shaded/protobuf/z0;->n()Ljava/lang/reflect/Field;

    .line 179
    move-result-object v2

    .line 180
    move/from16 v17, v12

    .line 182
    invoke-static {v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Z(Ljava/lang/reflect/Field;)J

    .line 185
    move-result-wide v11

    .line 186
    long-to-int v2, v11

    .line 187
    aput v2, v1, v15

    .line 189
    move v15, v10

    .line 190
    :goto_5
    add-int/lit8 v9, v9, 0x1

    .line 192
    add-int/lit8 v12, v17, 0x3

    .line 194
    const/16 v10, 0x31

    .line 196
    const/16 v11, 0x12

    .line 198
    goto :goto_4

    .line 199
    :cond_a
    if-nez v3, :cond_b

    .line 201
    sget-object v3, Lcom/google/crypto/tink/shaded/protobuf/r2;->z:[I

    .line 203
    :cond_b
    if-nez v1, :cond_c

    .line 205
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/r2;->z:[I

    .line 207
    :cond_c
    array-length v0, v4

    .line 208
    array-length v2, v3

    .line 209
    add-int/2addr v0, v2

    .line 210
    array-length v2, v1

    .line 211
    add-int/2addr v0, v2

    .line 212
    new-array v12, v0, [I

    .line 214
    array-length v0, v4

    .line 215
    const/4 v2, 0x0

    .line 216
    invoke-static {v4, v2, v12, v2, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 219
    array-length v0, v4

    .line 220
    array-length v9, v3

    .line 221
    invoke-static {v3, v2, v12, v0, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 224
    array-length v0, v4

    .line 225
    array-length v9, v3

    .line 226
    add-int/2addr v0, v9

    .line 227
    array-length v9, v1

    .line 228
    invoke-static {v1, v2, v12, v0, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 231
    new-instance v0, Lcom/google/crypto/tink/shaded/protobuf/r2;

    .line 233
    invoke-virtual/range {p0 .. p0}, Lcom/google/crypto/tink/shaded/protobuf/a4;->b()Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 236
    move-result-object v9

    .line 237
    invoke-virtual/range {p0 .. p0}, Lcom/google/crypto/tink/shaded/protobuf/a4;->i()Lcom/google/crypto/tink/shaded/protobuf/h3;

    .line 240
    move-result-object v10

    .line 241
    array-length v13, v4

    .line 242
    array-length v1, v4

    .line 243
    array-length v2, v3

    .line 244
    add-int v14, v1, v2

    .line 246
    const/4 v11, 0x1

    .line 247
    move-object/from16 v15, p1

    .line 249
    move-object/from16 v16, p2

    .line 251
    move-object/from16 v17, p3

    .line 253
    move-object/from16 v18, p4

    .line 255
    move-object/from16 v19, p5

    .line 257
    move-object v4, v0

    .line 258
    invoke-direct/range {v4 .. v19}, Lcom/google/crypto/tink/shaded/protobuf/r2;-><init>([I[Ljava/lang/Object;IILcom/google/crypto/tink/shaded/protobuf/o2;Lcom/google/crypto/tink/shaded/protobuf/h3;Z[IIILcom/google/crypto/tink/shaded/protobuf/y2;Lcom/google/crypto/tink/shaded/protobuf/a2;Lcom/google/crypto/tink/shaded/protobuf/n4;Lcom/google/crypto/tink/shaded/protobuf/v0;Lcom/google/crypto/tink/shaded/protobuf/j2;)V

    .line 261
    return-object v4
.end method

.method static U(Lcom/google/crypto/tink/shaded/protobuf/l3;Lcom/google/crypto/tink/shaded/protobuf/y2;Lcom/google/crypto/tink/shaded/protobuf/a2;Lcom/google/crypto/tink/shaded/protobuf/n4;Lcom/google/crypto/tink/shaded/protobuf/v0;Lcom/google/crypto/tink/shaded/protobuf/j2;)Lcom/google/crypto/tink/shaded/protobuf/r2;
    .locals 33
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "messageInfo",
            "newInstanceSchema",
            "listFieldSchema",
            "unknownFieldSchema",
            "extensionSchema",
            "mapFieldSchema"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/google/crypto/tink/shaded/protobuf/l3;",
            "Lcom/google/crypto/tink/shaded/protobuf/y2;",
            "Lcom/google/crypto/tink/shaded/protobuf/a2;",
            "Lcom/google/crypto/tink/shaded/protobuf/n4<",
            "**>;",
            "Lcom/google/crypto/tink/shaded/protobuf/v0<",
            "*>;",
            "Lcom/google/crypto/tink/shaded/protobuf/j2;",
            ")",
            "Lcom/google/crypto/tink/shaded/protobuf/r2<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual/range {p0 .. p0}, Lcom/google/crypto/tink/shaded/protobuf/l3;->d()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    .line 13
    move-result v3

    .line 14
    const v5, 0xd800

    .line 17
    if-lt v3, v5, :cond_0

    .line 19
    const/4 v3, 0x1

    .line 20
    :goto_0
    add-int/lit8 v6, v3, 0x1

    .line 22
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    .line 25
    move-result v3

    .line 26
    if-lt v3, v5, :cond_1

    .line 28
    move v3, v6

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v6, 0x1

    .line 31
    :cond_1
    add-int/lit8 v3, v6, 0x1

    .line 33
    invoke-virtual {v0, v6}, Ljava/lang/String;->charAt(I)C

    .line 36
    move-result v6

    .line 37
    if-lt v6, v5, :cond_3

    .line 39
    and-int/lit16 v6, v6, 0x1fff

    .line 41
    const/16 v8, 0xd

    .line 43
    :goto_1
    add-int/lit8 v9, v3, 0x1

    .line 45
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    .line 48
    move-result v3

    .line 49
    if-lt v3, v5, :cond_2

    .line 51
    and-int/lit16 v3, v3, 0x1fff

    .line 53
    shl-int/2addr v3, v8

    .line 54
    or-int/2addr v6, v3

    .line 55
    add-int/lit8 v8, v8, 0xd

    .line 57
    move v3, v9

    .line 58
    goto :goto_1

    .line 59
    :cond_2
    shl-int/2addr v3, v8

    .line 60
    or-int/2addr v6, v3

    .line 61
    move v3, v9

    .line 62
    :cond_3
    if-nez v6, :cond_4

    .line 64
    sget-object v6, Lcom/google/crypto/tink/shaded/protobuf/r2;->z:[I

    .line 66
    move v8, v2

    .line 67
    move v10, v8

    .line 68
    move v11, v10

    .line 69
    move v12, v11

    .line 70
    move v15, v12

    .line 71
    move/from16 v17, v15

    .line 73
    move-object/from16 v16, v6

    .line 75
    move/from16 v6, v17

    .line 77
    goto/16 :goto_a

    .line 79
    :cond_4
    add-int/lit8 v6, v3, 0x1

    .line 81
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    .line 84
    move-result v3

    .line 85
    if-lt v3, v5, :cond_6

    .line 87
    and-int/lit16 v3, v3, 0x1fff

    .line 89
    const/16 v8, 0xd

    .line 91
    :goto_2
    add-int/lit8 v9, v6, 0x1

    .line 93
    invoke-virtual {v0, v6}, Ljava/lang/String;->charAt(I)C

    .line 96
    move-result v6

    .line 97
    if-lt v6, v5, :cond_5

    .line 99
    and-int/lit16 v6, v6, 0x1fff

    .line 101
    shl-int/2addr v6, v8

    .line 102
    or-int/2addr v3, v6

    .line 103
    add-int/lit8 v8, v8, 0xd

    .line 105
    move v6, v9

    .line 106
    goto :goto_2

    .line 107
    :cond_5
    shl-int/2addr v6, v8

    .line 108
    or-int/2addr v3, v6

    .line 109
    move v6, v9

    .line 110
    :cond_6
    add-int/lit8 v8, v6, 0x1

    .line 112
    invoke-virtual {v0, v6}, Ljava/lang/String;->charAt(I)C

    .line 115
    move-result v6

    .line 116
    if-lt v6, v5, :cond_8

    .line 118
    and-int/lit16 v6, v6, 0x1fff

    .line 120
    const/16 v9, 0xd

    .line 122
    :goto_3
    add-int/lit8 v10, v8, 0x1

    .line 124
    invoke-virtual {v0, v8}, Ljava/lang/String;->charAt(I)C

    .line 127
    move-result v8

    .line 128
    if-lt v8, v5, :cond_7

    .line 130
    and-int/lit16 v8, v8, 0x1fff

    .line 132
    shl-int/2addr v8, v9

    .line 133
    or-int/2addr v6, v8

    .line 134
    add-int/lit8 v9, v9, 0xd

    .line 136
    move v8, v10

    .line 137
    goto :goto_3

    .line 138
    :cond_7
    shl-int/2addr v8, v9

    .line 139
    or-int/2addr v6, v8

    .line 140
    move v8, v10

    .line 141
    :cond_8
    add-int/lit8 v9, v8, 0x1

    .line 143
    invoke-virtual {v0, v8}, Ljava/lang/String;->charAt(I)C

    .line 146
    move-result v8

    .line 147
    if-lt v8, v5, :cond_a

    .line 149
    and-int/lit16 v8, v8, 0x1fff

    .line 151
    const/16 v10, 0xd

    .line 153
    :goto_4
    add-int/lit8 v11, v9, 0x1

    .line 155
    invoke-virtual {v0, v9}, Ljava/lang/String;->charAt(I)C

    .line 158
    move-result v9

    .line 159
    if-lt v9, v5, :cond_9

    .line 161
    and-int/lit16 v9, v9, 0x1fff

    .line 163
    shl-int/2addr v9, v10

    .line 164
    or-int/2addr v8, v9

    .line 165
    add-int/lit8 v10, v10, 0xd

    .line 167
    move v9, v11

    .line 168
    goto :goto_4

    .line 169
    :cond_9
    shl-int/2addr v9, v10

    .line 170
    or-int/2addr v8, v9

    .line 171
    move v9, v11

    .line 172
    :cond_a
    add-int/lit8 v10, v9, 0x1

    .line 174
    invoke-virtual {v0, v9}, Ljava/lang/String;->charAt(I)C

    .line 177
    move-result v9

    .line 178
    if-lt v9, v5, :cond_c

    .line 180
    and-int/lit16 v9, v9, 0x1fff

    .line 182
    const/16 v11, 0xd

    .line 184
    :goto_5
    add-int/lit8 v12, v10, 0x1

    .line 186
    invoke-virtual {v0, v10}, Ljava/lang/String;->charAt(I)C

    .line 189
    move-result v10

    .line 190
    if-lt v10, v5, :cond_b

    .line 192
    and-int/lit16 v10, v10, 0x1fff

    .line 194
    shl-int/2addr v10, v11

    .line 195
    or-int/2addr v9, v10

    .line 196
    add-int/lit8 v11, v11, 0xd

    .line 198
    move v10, v12

    .line 199
    goto :goto_5

    .line 200
    :cond_b
    shl-int/2addr v10, v11

    .line 201
    or-int/2addr v9, v10

    .line 202
    move v10, v12

    .line 203
    :cond_c
    add-int/lit8 v11, v10, 0x1

    .line 205
    invoke-virtual {v0, v10}, Ljava/lang/String;->charAt(I)C

    .line 208
    move-result v10

    .line 209
    if-lt v10, v5, :cond_e

    .line 211
    and-int/lit16 v10, v10, 0x1fff

    .line 213
    const/16 v12, 0xd

    .line 215
    :goto_6
    add-int/lit8 v13, v11, 0x1

    .line 217
    invoke-virtual {v0, v11}, Ljava/lang/String;->charAt(I)C

    .line 220
    move-result v11

    .line 221
    if-lt v11, v5, :cond_d

    .line 223
    and-int/lit16 v11, v11, 0x1fff

    .line 225
    shl-int/2addr v11, v12

    .line 226
    or-int/2addr v10, v11

    .line 227
    add-int/lit8 v12, v12, 0xd

    .line 229
    move v11, v13

    .line 230
    goto :goto_6

    .line 231
    :cond_d
    shl-int/2addr v11, v12

    .line 232
    or-int/2addr v10, v11

    .line 233
    move v11, v13

    .line 234
    :cond_e
    add-int/lit8 v12, v11, 0x1

    .line 236
    invoke-virtual {v0, v11}, Ljava/lang/String;->charAt(I)C

    .line 239
    move-result v11

    .line 240
    if-lt v11, v5, :cond_10

    .line 242
    and-int/lit16 v11, v11, 0x1fff

    .line 244
    const/16 v13, 0xd

    .line 246
    :goto_7
    add-int/lit8 v14, v12, 0x1

    .line 248
    invoke-virtual {v0, v12}, Ljava/lang/String;->charAt(I)C

    .line 251
    move-result v12

    .line 252
    if-lt v12, v5, :cond_f

    .line 254
    and-int/lit16 v12, v12, 0x1fff

    .line 256
    shl-int/2addr v12, v13

    .line 257
    or-int/2addr v11, v12

    .line 258
    add-int/lit8 v13, v13, 0xd

    .line 260
    move v12, v14

    .line 261
    goto :goto_7

    .line 262
    :cond_f
    shl-int/2addr v12, v13

    .line 263
    or-int/2addr v11, v12

    .line 264
    move v12, v14

    .line 265
    :cond_10
    add-int/lit8 v13, v12, 0x1

    .line 267
    invoke-virtual {v0, v12}, Ljava/lang/String;->charAt(I)C

    .line 270
    move-result v12

    .line 271
    if-lt v12, v5, :cond_12

    .line 273
    and-int/lit16 v12, v12, 0x1fff

    .line 275
    const/16 v14, 0xd

    .line 277
    :goto_8
    add-int/lit8 v15, v13, 0x1

    .line 279
    invoke-virtual {v0, v13}, Ljava/lang/String;->charAt(I)C

    .line 282
    move-result v13

    .line 283
    if-lt v13, v5, :cond_11

    .line 285
    and-int/lit16 v13, v13, 0x1fff

    .line 287
    shl-int/2addr v13, v14

    .line 288
    or-int/2addr v12, v13

    .line 289
    add-int/lit8 v14, v14, 0xd

    .line 291
    move v13, v15

    .line 292
    goto :goto_8

    .line 293
    :cond_11
    shl-int/2addr v13, v14

    .line 294
    or-int/2addr v12, v13

    .line 295
    move v13, v15

    .line 296
    :cond_12
    add-int/lit8 v14, v13, 0x1

    .line 298
    invoke-virtual {v0, v13}, Ljava/lang/String;->charAt(I)C

    .line 301
    move-result v13

    .line 302
    if-lt v13, v5, :cond_14

    .line 304
    and-int/lit16 v13, v13, 0x1fff

    .line 306
    const/16 v15, 0xd

    .line 308
    :goto_9
    add-int/lit8 v16, v14, 0x1

    .line 310
    invoke-virtual {v0, v14}, Ljava/lang/String;->charAt(I)C

    .line 313
    move-result v14

    .line 314
    if-lt v14, v5, :cond_13

    .line 316
    and-int/lit16 v14, v14, 0x1fff

    .line 318
    shl-int/2addr v14, v15

    .line 319
    or-int/2addr v13, v14

    .line 320
    add-int/lit8 v15, v15, 0xd

    .line 322
    move/from16 v14, v16

    .line 324
    goto :goto_9

    .line 325
    :cond_13
    shl-int/2addr v14, v15

    .line 326
    or-int/2addr v13, v14

    .line 327
    move/from16 v14, v16

    .line 329
    :cond_14
    add-int v15, v13, v11

    .line 331
    add-int/2addr v15, v12

    .line 332
    new-array v12, v15, [I

    .line 334
    mul-int/lit8 v15, v3, 0x2

    .line 336
    add-int/2addr v15, v6

    .line 337
    move v6, v11

    .line 338
    move v11, v8

    .line 339
    move v8, v6

    .line 340
    move v6, v3

    .line 341
    move-object/from16 v16, v12

    .line 343
    move/from16 v17, v13

    .line 345
    move v3, v14

    .line 346
    move v12, v9

    .line 347
    :goto_a
    sget-object v9, Lcom/google/crypto/tink/shaded/protobuf/r2;->G:Lsun/misc/Unsafe;

    .line 349
    invoke-virtual/range {p0 .. p0}, Lcom/google/crypto/tink/shaded/protobuf/l3;->c()[Ljava/lang/Object;

    .line 352
    move-result-object v13

    .line 353
    invoke-virtual/range {p0 .. p0}, Lcom/google/crypto/tink/shaded/protobuf/l3;->b()Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 356
    move-result-object v14

    .line 357
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 360
    move-result-object v14

    .line 361
    mul-int/lit8 v2, v10, 0x3

    .line 363
    new-array v2, v2, [I

    .line 365
    const/4 v7, 0x2

    .line 366
    mul-int/2addr v10, v7

    .line 367
    new-array v10, v10, [Ljava/lang/Object;

    .line 369
    add-int v8, v17, v8

    .line 371
    move/from16 v23, v8

    .line 373
    move/from16 v22, v17

    .line 375
    const/4 v4, 0x0

    .line 376
    const/16 v20, 0x0

    .line 378
    :goto_b
    if-ge v3, v1, :cond_35

    .line 380
    add-int/lit8 v24, v3, 0x1

    .line 382
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    .line 385
    move-result v3

    .line 386
    if-lt v3, v5, :cond_16

    .line 388
    and-int/lit16 v3, v3, 0x1fff

    .line 390
    move/from16 v7, v24

    .line 392
    const/16 v24, 0xd

    .line 394
    :goto_c
    add-int/lit8 v26, v7, 0x1

    .line 396
    invoke-virtual {v0, v7}, Ljava/lang/String;->charAt(I)C

    .line 399
    move-result v7

    .line 400
    if-lt v7, v5, :cond_15

    .line 402
    and-int/lit16 v7, v7, 0x1fff

    .line 404
    shl-int v7, v7, v24

    .line 406
    or-int/2addr v3, v7

    .line 407
    add-int/lit8 v24, v24, 0xd

    .line 409
    move/from16 v7, v26

    .line 411
    goto :goto_c

    .line 412
    :cond_15
    shl-int v7, v7, v24

    .line 414
    or-int/2addr v3, v7

    .line 415
    move/from16 v7, v26

    .line 417
    goto :goto_d

    .line 418
    :cond_16
    move/from16 v7, v24

    .line 420
    :goto_d
    add-int/lit8 v24, v7, 0x1

    .line 422
    invoke-virtual {v0, v7}, Ljava/lang/String;->charAt(I)C

    .line 425
    move-result v7

    .line 426
    if-lt v7, v5, :cond_18

    .line 428
    and-int/lit16 v7, v7, 0x1fff

    .line 430
    move/from16 v5, v24

    .line 432
    const/16 v24, 0xd

    .line 434
    :goto_e
    add-int/lit8 v27, v5, 0x1

    .line 436
    invoke-virtual {v0, v5}, Ljava/lang/String;->charAt(I)C

    .line 439
    move-result v5

    .line 440
    move/from16 v28, v1

    .line 442
    const v1, 0xd800

    .line 445
    if-lt v5, v1, :cond_17

    .line 447
    and-int/lit16 v1, v5, 0x1fff

    .line 449
    shl-int v1, v1, v24

    .line 451
    or-int/2addr v7, v1

    .line 452
    add-int/lit8 v24, v24, 0xd

    .line 454
    move/from16 v5, v27

    .line 456
    move/from16 v1, v28

    .line 458
    goto :goto_e

    .line 459
    :cond_17
    shl-int v1, v5, v24

    .line 461
    or-int/2addr v7, v1

    .line 462
    move/from16 v1, v27

    .line 464
    goto :goto_f

    .line 465
    :cond_18
    move/from16 v28, v1

    .line 467
    move/from16 v1, v24

    .line 469
    :goto_f
    and-int/lit16 v5, v7, 0xff

    .line 471
    move-object/from16 v24, v2

    .line 473
    and-int/lit16 v2, v7, 0x400

    .line 475
    if-eqz v2, :cond_19

    .line 477
    add-int/lit8 v2, v20, 0x1

    .line 479
    aput v4, v16, v20

    .line 481
    move/from16 v20, v2

    .line 483
    :cond_19
    const/16 v2, 0x33

    .line 485
    move/from16 v30, v3

    .line 487
    if-lt v5, v2, :cond_22

    .line 489
    add-int/lit8 v2, v1, 0x1

    .line 491
    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    .line 494
    move-result v1

    .line 495
    const v3, 0xd800

    .line 498
    if-lt v1, v3, :cond_1b

    .line 500
    and-int/lit16 v1, v1, 0x1fff

    .line 502
    const/16 v31, 0xd

    .line 504
    :goto_10
    add-int/lit8 v32, v2, 0x1

    .line 506
    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    .line 509
    move-result v2

    .line 510
    if-lt v2, v3, :cond_1a

    .line 512
    and-int/lit16 v2, v2, 0x1fff

    .line 514
    shl-int v2, v2, v31

    .line 516
    or-int/2addr v1, v2

    .line 517
    add-int/lit8 v31, v31, 0xd

    .line 519
    move/from16 v2, v32

    .line 521
    const v3, 0xd800

    .line 524
    goto :goto_10

    .line 525
    :cond_1a
    shl-int v2, v2, v31

    .line 527
    or-int/2addr v1, v2

    .line 528
    move/from16 v2, v32

    .line 530
    :cond_1b
    add-int/lit8 v3, v5, -0x33

    .line 532
    move/from16 v31, v1

    .line 534
    const/16 v1, 0x9

    .line 536
    if-eq v3, v1, :cond_1c

    .line 538
    const/16 v1, 0x11

    .line 540
    if-ne v3, v1, :cond_1d

    .line 542
    :cond_1c
    move/from16 v27, v2

    .line 544
    const/4 v2, 0x2

    .line 545
    const/4 v3, 0x1

    .line 546
    goto :goto_12

    .line 547
    :cond_1d
    const/16 v1, 0xc

    .line 549
    if-ne v3, v1, :cond_1e

    .line 551
    invoke-virtual/range {p0 .. p0}, Lcom/google/crypto/tink/shaded/protobuf/l3;->i()Lcom/google/crypto/tink/shaded/protobuf/h3;

    .line 554
    move-result-object v1

    .line 555
    sget-object v3, Lcom/google/crypto/tink/shaded/protobuf/h3;->PROTO2:Lcom/google/crypto/tink/shaded/protobuf/h3;

    .line 557
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 560
    move-result v1

    .line 561
    if-nez v1, :cond_1f

    .line 563
    and-int/lit16 v1, v7, 0x800

    .line 565
    if-eqz v1, :cond_1e

    .line 567
    goto :goto_11

    .line 568
    :cond_1e
    move/from16 v27, v2

    .line 570
    const/4 v2, 0x2

    .line 571
    const/4 v3, 0x1

    .line 572
    goto :goto_13

    .line 573
    :cond_1f
    :goto_11
    const/4 v1, 0x3

    .line 574
    move/from16 v27, v2

    .line 576
    const/4 v2, 0x2

    .line 577
    const/4 v3, 0x1

    .line 578
    invoke-static {v4, v1, v2, v3}, Landroidx/datastore/preferences/protobuf/n2;->a(IIII)I

    .line 581
    move-result v1

    .line 582
    add-int/lit8 v21, v15, 0x1

    .line 584
    aget-object v15, v13, v15

    .line 586
    aput-object v15, v10, v1

    .line 588
    move/from16 v15, v21

    .line 590
    goto :goto_13

    .line 591
    :goto_12
    const/4 v1, 0x3

    .line 592
    invoke-static {v4, v1, v2, v3}, Landroidx/datastore/preferences/protobuf/n2;->a(IIII)I

    .line 595
    move-result v1

    .line 596
    add-int/lit8 v3, v15, 0x1

    .line 598
    aget-object v15, v13, v15

    .line 600
    aput-object v15, v10, v1

    .line 602
    move v15, v3

    .line 603
    :goto_13
    mul-int/lit8 v1, v31, 0x2

    .line 605
    aget-object v2, v13, v1

    .line 607
    instance-of v3, v2, Ljava/lang/reflect/Field;

    .line 609
    if-eqz v3, :cond_20

    .line 611
    check-cast v2, Ljava/lang/reflect/Field;

    .line 613
    goto :goto_14

    .line 614
    :cond_20
    check-cast v2, Ljava/lang/String;

    .line 616
    invoke-static {v14, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->n0(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 619
    move-result-object v2

    .line 620
    aput-object v2, v13, v1

    .line 622
    :goto_14
    invoke-virtual {v9, v2}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 625
    move-result-wide v2

    .line 626
    long-to-int v2, v2

    .line 627
    add-int/lit8 v1, v1, 0x1

    .line 629
    aget-object v3, v13, v1

    .line 631
    move/from16 v29, v1

    .line 633
    instance-of v1, v3, Ljava/lang/reflect/Field;

    .line 635
    if-eqz v1, :cond_21

    .line 637
    check-cast v3, Ljava/lang/reflect/Field;

    .line 639
    :goto_15
    move/from16 v29, v2

    .line 641
    goto :goto_16

    .line 642
    :cond_21
    check-cast v3, Ljava/lang/String;

    .line 644
    invoke-static {v14, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->n0(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 647
    move-result-object v3

    .line 648
    aput-object v3, v13, v29

    .line 650
    goto :goto_15

    .line 651
    :goto_16
    invoke-virtual {v9, v3}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 654
    move-result-wide v1

    .line 655
    long-to-int v1, v1

    .line 656
    move/from16 v21, v8

    .line 658
    move/from16 v3, v27

    .line 660
    move/from16 v2, v29

    .line 662
    const/16 v25, 0x2

    .line 664
    move/from16 v27, v6

    .line 666
    move v8, v7

    .line 667
    move v7, v15

    .line 668
    move v6, v1

    .line 669
    const/4 v1, 0x0

    .line 670
    goto/16 :goto_23

    .line 672
    :cond_22
    add-int/lit8 v2, v15, 0x1

    .line 674
    aget-object v3, v13, v15

    .line 676
    check-cast v3, Ljava/lang/String;

    .line 678
    invoke-static {v14, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->n0(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 681
    move-result-object v3

    .line 682
    move/from16 v31, v2

    .line 684
    const/16 v2, 0x9

    .line 686
    if-eq v5, v2, :cond_23

    .line 688
    const/16 v2, 0x11

    .line 690
    if-ne v5, v2, :cond_24

    .line 692
    :cond_23
    move/from16 v27, v6

    .line 694
    move/from16 v21, v8

    .line 696
    const/4 v6, 0x1

    .line 697
    const/4 v8, 0x2

    .line 698
    goto/16 :goto_1b

    .line 700
    :cond_24
    const/16 v2, 0x1b

    .line 702
    if-eq v5, v2, :cond_25

    .line 704
    const/16 v2, 0x31

    .line 706
    if-ne v5, v2, :cond_26

    .line 708
    :cond_25
    move/from16 v27, v6

    .line 710
    move/from16 v21, v8

    .line 712
    const/4 v6, 0x1

    .line 713
    const/4 v8, 0x2

    .line 714
    goto/16 :goto_1a

    .line 716
    :cond_26
    const/16 v2, 0xc

    .line 718
    if-eq v5, v2, :cond_2b

    .line 720
    const/16 v2, 0x1e

    .line 722
    if-eq v5, v2, :cond_2b

    .line 724
    const/16 v2, 0x2c

    .line 726
    if-ne v5, v2, :cond_27

    .line 728
    goto :goto_18

    .line 729
    :cond_27
    const/16 v2, 0x32

    .line 731
    if-ne v5, v2, :cond_29

    .line 733
    add-int/lit8 v2, v22, 0x1

    .line 735
    aput v4, v16, v22

    .line 737
    div-int/lit8 v22, v4, 0x3

    .line 739
    const/16 v25, 0x2

    .line 741
    mul-int/lit8 v22, v22, 0x2

    .line 743
    add-int/lit8 v27, v15, 0x2

    .line 745
    aget-object v29, v13, v31

    .line 747
    aput-object v29, v10, v22

    .line 749
    move/from16 v29, v2

    .line 751
    and-int/lit16 v2, v7, 0x800

    .line 753
    if-eqz v2, :cond_28

    .line 755
    add-int/lit8 v22, v22, 0x1

    .line 757
    add-int/lit8 v2, v15, 0x3

    .line 759
    aget-object v15, v13, v27

    .line 761
    aput-object v15, v10, v22

    .line 763
    move/from16 v27, v6

    .line 765
    move/from16 v21, v8

    .line 767
    move/from16 v22, v29

    .line 769
    :goto_17
    move v8, v7

    .line 770
    goto :goto_1d

    .line 771
    :cond_28
    move/from16 v21, v8

    .line 773
    move/from16 v2, v27

    .line 775
    move/from16 v22, v29

    .line 777
    move/from16 v27, v6

    .line 779
    goto :goto_17

    .line 780
    :cond_29
    move/from16 v27, v6

    .line 782
    :cond_2a
    move/from16 v21, v8

    .line 784
    const/4 v6, 0x1

    .line 785
    goto :goto_1c

    .line 786
    :cond_2b
    :goto_18
    invoke-virtual/range {p0 .. p0}, Lcom/google/crypto/tink/shaded/protobuf/l3;->i()Lcom/google/crypto/tink/shaded/protobuf/h3;

    .line 789
    move-result-object v2

    .line 790
    move/from16 v27, v6

    .line 792
    sget-object v6, Lcom/google/crypto/tink/shaded/protobuf/h3;->PROTO2:Lcom/google/crypto/tink/shaded/protobuf/h3;

    .line 794
    if-eq v2, v6, :cond_2c

    .line 796
    and-int/lit16 v2, v7, 0x800

    .line 798
    if-eqz v2, :cond_2a

    .line 800
    :cond_2c
    const/4 v2, 0x3

    .line 801
    move/from16 v21, v8

    .line 803
    const/4 v6, 0x1

    .line 804
    const/4 v8, 0x2

    .line 805
    invoke-static {v4, v2, v8, v6}, Landroidx/datastore/preferences/protobuf/n2;->a(IIII)I

    .line 808
    move-result v2

    .line 809
    add-int/lit8 v15, v15, 0x2

    .line 811
    aget-object v25, v13, v31

    .line 813
    aput-object v25, v10, v2

    .line 815
    :goto_19
    move v8, v7

    .line 816
    move v2, v15

    .line 817
    goto :goto_1d

    .line 818
    :goto_1a
    const/4 v2, 0x3

    .line 819
    invoke-static {v4, v2, v8, v6}, Landroidx/datastore/preferences/protobuf/n2;->a(IIII)I

    .line 822
    move-result v2

    .line 823
    add-int/lit8 v15, v15, 0x2

    .line 825
    aget-object v25, v13, v31

    .line 827
    aput-object v25, v10, v2

    .line 829
    goto :goto_19

    .line 830
    :goto_1b
    const/4 v2, 0x3

    .line 831
    invoke-static {v4, v2, v8, v6}, Landroidx/datastore/preferences/protobuf/n2;->a(IIII)I

    .line 834
    move-result v2

    .line 835
    invoke-virtual {v3}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    .line 838
    move-result-object v8

    .line 839
    aput-object v8, v10, v2

    .line 841
    :goto_1c
    move v8, v7

    .line 842
    move/from16 v2, v31

    .line 844
    :goto_1d
    invoke-virtual {v9, v3}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 847
    move-result-wide v6

    .line 848
    long-to-int v3, v6

    .line 849
    and-int/lit16 v6, v8, 0x1000

    .line 851
    if-eqz v6, :cond_30

    .line 853
    const/16 v6, 0x11

    .line 855
    if-gt v5, v6, :cond_30

    .line 857
    add-int/lit8 v6, v1, 0x1

    .line 859
    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    .line 862
    move-result v1

    .line 863
    const v7, 0xd800

    .line 866
    if-lt v1, v7, :cond_2e

    .line 868
    and-int/lit16 v1, v1, 0x1fff

    .line 870
    const/16 v26, 0xd

    .line 872
    :goto_1e
    add-int/lit8 v29, v6, 0x1

    .line 874
    invoke-virtual {v0, v6}, Ljava/lang/String;->charAt(I)C

    .line 877
    move-result v6

    .line 878
    if-lt v6, v7, :cond_2d

    .line 880
    and-int/lit16 v6, v6, 0x1fff

    .line 882
    shl-int v6, v6, v26

    .line 884
    or-int/2addr v1, v6

    .line 885
    add-int/lit8 v26, v26, 0xd

    .line 887
    move/from16 v6, v29

    .line 889
    goto :goto_1e

    .line 890
    :cond_2d
    shl-int v6, v6, v26

    .line 892
    or-int/2addr v1, v6

    .line 893
    :goto_1f
    const/16 v25, 0x2

    .line 895
    goto :goto_20

    .line 896
    :cond_2e
    move/from16 v29, v6

    .line 898
    goto :goto_1f

    .line 899
    :goto_20
    mul-int/lit8 v6, v27, 0x2

    .line 901
    div-int/lit8 v26, v1, 0x20

    .line 903
    add-int v26, v26, v6

    .line 905
    aget-object v6, v13, v26

    .line 907
    instance-of v7, v6, Ljava/lang/reflect/Field;

    .line 909
    if-eqz v7, :cond_2f

    .line 911
    check-cast v6, Ljava/lang/reflect/Field;

    .line 913
    goto :goto_21

    .line 914
    :cond_2f
    check-cast v6, Ljava/lang/String;

    .line 916
    invoke-static {v14, v6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->n0(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 919
    move-result-object v6

    .line 920
    aput-object v6, v13, v26

    .line 922
    :goto_21
    invoke-virtual {v9, v6}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 925
    move-result-wide v6

    .line 926
    long-to-int v6, v6

    .line 927
    rem-int/lit8 v1, v1, 0x20

    .line 929
    goto :goto_22

    .line 930
    :cond_30
    const/16 v25, 0x2

    .line 932
    const v6, 0xfffff

    .line 935
    move/from16 v29, v1

    .line 937
    const/4 v1, 0x0

    .line 938
    :goto_22
    const/16 v7, 0x12

    .line 940
    if-lt v5, v7, :cond_31

    .line 942
    const/16 v7, 0x31

    .line 944
    if-gt v5, v7, :cond_31

    .line 946
    add-int/lit8 v7, v23, 0x1

    .line 948
    aput v3, v16, v23

    .line 950
    move/from16 v23, v7

    .line 952
    :cond_31
    move v7, v2

    .line 953
    move v2, v3

    .line 954
    move/from16 v3, v29

    .line 956
    :goto_23
    add-int/lit8 v26, v4, 0x1

    .line 958
    aput v30, v24, v4

    .line 960
    add-int/lit8 v29, v4, 0x2

    .line 962
    and-int/lit16 v15, v8, 0x200

    .line 964
    if-eqz v15, :cond_32

    .line 966
    const/high16 v15, 0x20000000

    .line 968
    goto :goto_24

    .line 969
    :cond_32
    const/4 v15, 0x0

    .line 970
    :goto_24
    move-object/from16 v31, v0

    .line 972
    and-int/lit16 v0, v8, 0x100

    .line 974
    if-eqz v0, :cond_33

    .line 976
    const/high16 v0, 0x10000000

    .line 978
    goto :goto_25

    .line 979
    :cond_33
    const/4 v0, 0x0

    .line 980
    :goto_25
    or-int/2addr v0, v15

    .line 981
    and-int/lit16 v8, v8, 0x800

    .line 983
    if-eqz v8, :cond_34

    .line 985
    const/high16 v8, -0x80000000

    .line 987
    goto :goto_26

    .line 988
    :cond_34
    const/4 v8, 0x0

    .line 989
    :goto_26
    or-int/2addr v0, v8

    .line 990
    shl-int/lit8 v5, v5, 0x14

    .line 992
    or-int/2addr v0, v5

    .line 993
    or-int/2addr v0, v2

    .line 994
    aput v0, v24, v26

    .line 996
    add-int/lit8 v4, v4, 0x3

    .line 998
    shl-int/lit8 v0, v1, 0x14

    .line 1000
    or-int/2addr v0, v6

    .line 1001
    aput v0, v24, v29

    .line 1003
    move v15, v7

    .line 1004
    move/from16 v8, v21

    .line 1006
    move-object/from16 v2, v24

    .line 1008
    move/from16 v7, v25

    .line 1010
    move/from16 v6, v27

    .line 1012
    move/from16 v1, v28

    .line 1014
    move-object/from16 v0, v31

    .line 1016
    const v5, 0xd800

    .line 1019
    goto/16 :goto_b

    .line 1021
    :cond_35
    move-object/from16 v24, v2

    .line 1023
    move/from16 v21, v8

    .line 1025
    new-instance v8, Lcom/google/crypto/tink/shaded/protobuf/r2;

    .line 1027
    invoke-virtual/range {p0 .. p0}, Lcom/google/crypto/tink/shaded/protobuf/l3;->b()Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 1030
    move-result-object v13

    .line 1031
    invoke-virtual/range {p0 .. p0}, Lcom/google/crypto/tink/shaded/protobuf/l3;->i()Lcom/google/crypto/tink/shaded/protobuf/h3;

    .line 1034
    move-result-object v14

    .line 1035
    const/4 v15, 0x0

    .line 1036
    move-object/from16 v19, p1

    .line 1038
    move-object/from16 v20, p2

    .line 1040
    move-object/from16 v22, p4

    .line 1042
    move-object/from16 v23, p5

    .line 1044
    move/from16 v18, v21

    .line 1046
    move-object/from16 v9, v24

    .line 1048
    move-object/from16 v21, p3

    .line 1050
    invoke-direct/range {v8 .. v23}, Lcom/google/crypto/tink/shaded/protobuf/r2;-><init>([I[Ljava/lang/Object;IILcom/google/crypto/tink/shaded/protobuf/o2;Lcom/google/crypto/tink/shaded/protobuf/h3;Z[IIILcom/google/crypto/tink/shaded/protobuf/y2;Lcom/google/crypto/tink/shaded/protobuf/a2;Lcom/google/crypto/tink/shaded/protobuf/n4;Lcom/google/crypto/tink/shaded/protobuf/v0;Lcom/google/crypto/tink/shaded/protobuf/j2;)V

    .line 1053
    return-object v8
.end method

.method private V(I)I
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "pos"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 3
    aget p1, v0, p1

    .line 5
    return p1
.end method

.method private static W(I)J
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "value"
        }
    .end annotation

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

.method private static X(Ljava/lang/Object;J)Z
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "message",
            "offset"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;J)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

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

.method private static Y(Ljava/lang/Object;J)D
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "message",
            "offset"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;J)D"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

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

.method private static Z(Ljava/lang/Object;J)F
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "message",
            "offset"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;J)F"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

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

.method private static a0(Ljava/lang/Object;J)I
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "message",
            "offset"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;J)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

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

.method private static b0(Ljava/lang/Object;J)J
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "message",
            "offset"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;J)J"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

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

.method private c0(Ljava/lang/Object;[BIIIJLcom/google/crypto/tink/shaded/protobuf/l$b;)I
    .locals 9
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "message",
            "data",
            "position",
            "limit",
            "bufferPosition",
            "fieldOffset",
            "registers"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(TT;[BIIIJ",
            "Lcom/google/crypto/tink/shaded/protobuf/l$b;",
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
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/r2;->G:Lsun/misc/Unsafe;

    .line 4
    invoke-direct {p0, p5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->t(I)Ljava/lang/Object;

    .line 7
    move-result-object v5

    .line 8
    invoke-virtual {v4, p1, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 11
    move-result-object v6

    .line 12
    iget-object v7, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->q:Lcom/google/crypto/tink/shaded/protobuf/j2;

    .line 14
    invoke-interface {v7, v6}, Lcom/google/crypto/tink/shaded/protobuf/j2;->h(Ljava/lang/Object;)Z

    .line 17
    move-result v7

    .line 18
    if-eqz v7, :cond_0

    .line 20
    iget-object v7, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->q:Lcom/google/crypto/tink/shaded/protobuf/j2;

    .line 22
    invoke-interface {v7, v5}, Lcom/google/crypto/tink/shaded/protobuf/j2;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    move-result-object v7

    .line 26
    iget-object v8, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->q:Lcom/google/crypto/tink/shaded/protobuf/j2;

    .line 28
    invoke-interface {v8, v7, v6}, Lcom/google/crypto/tink/shaded/protobuf/j2;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    invoke-virtual {v4, p1, v2, v3, v7}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 34
    move-object v6, v7

    .line 35
    :cond_0
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->q:Lcom/google/crypto/tink/shaded/protobuf/j2;

    .line 37
    invoke-interface {v1, v5}, Lcom/google/crypto/tink/shaded/protobuf/j2;->b(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/h2$b;

    .line 40
    move-result-object v4

    .line 41
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->q:Lcom/google/crypto/tink/shaded/protobuf/j2;

    .line 43
    invoke-interface {v1, v6}, Lcom/google/crypto/tink/shaded/protobuf/j2;->e(Ljava/lang/Object;)Ljava/util/Map;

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
    invoke-direct/range {v0 .. v6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->l([BIILcom/google/crypto/tink/shaded/protobuf/h2$b;Ljava/util/Map;Lcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 56
    move-result v1

    .line 57
    return v1
.end method

.method private e0(Ljava/lang/Object;[BIIIIIIIJILcom/google/crypto/tink/shaded/protobuf/l$b;)I
    .locals 16
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "message",
            "data",
            "position",
            "limit",
            "tag",
            "number",
            "wireType",
            "typeAndOffset",
            "fieldType",
            "fieldOffset",
            "bufferPosition",
            "registers"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;[BIIIIIIIJI",
            "Lcom/google/crypto/tink/shaded/protobuf/l$b;",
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

    move/from16 v9, p6

    move/from16 v3, p7

    move-wide/from16 v4, p10

    move/from16 v10, p12

    .line 1
    sget-object v6, Lcom/google/crypto/tink/shaded/protobuf/r2;->G:Lsun/misc/Unsafe;

    .line 2
    iget-object v7, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    add-int/lit8 v8, v10, 0x2

    aget v7, v7, v8

    const v8, 0xfffff

    and-int/2addr v7, v8

    int-to-long v7, v7

    const/4 v11, 0x2

    const/4 v12, 0x5

    const/4 v13, 0x1

    packed-switch p9, :pswitch_data_0

    :cond_0
    move/from16 v2, p3

    goto/16 :goto_4

    :pswitch_0
    const/4 v4, 0x3

    if-ne v3, v4, :cond_0

    move/from16 v11, p5

    .line 3
    invoke-direct {v0, v1, v9, v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->R(Ljava/lang/Object;II)Ljava/lang/Object;

    move-result-object v2

    and-int/lit8 v3, v11, -0x8

    or-int/lit8 v7, v3, 0x4

    .line 4
    invoke-direct {v0, v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    move-result-object v3

    move-object/from16 v4, p2

    move/from16 v5, p3

    move/from16 v6, p4

    move-object/from16 v8, p13

    .line 5
    invoke-static/range {v2 .. v8}, Lcom/google/crypto/tink/shaded/protobuf/l;->O(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;[BIIILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    move-result v3

    .line 6
    invoke-direct {v0, v1, v9, v10, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->t0(Ljava/lang/Object;IILjava/lang/Object;)V

    return v3

    :pswitch_1
    move-object/from16 v12, p2

    move/from16 v2, p3

    move-object/from16 v13, p13

    if-nez v3, :cond_7

    .line 7
    invoke-static {v12, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/l;->M([BILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    move-result v2

    .line 8
    iget-wide v10, v13, Lcom/google/crypto/tink/shaded/protobuf/l$b;->b:J

    invoke-static {v10, v11}, Lcom/google/crypto/tink/shaded/protobuf/z;->d(J)J

    move-result-wide v10

    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    invoke-virtual {v6, v1, v4, v5, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 9
    invoke-virtual {v6, v1, v7, v8, v9}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v2

    :pswitch_2
    move-object/from16 v12, p2

    move/from16 v2, p3

    move-object/from16 v13, p13

    if-nez v3, :cond_7

    .line 10
    invoke-static {v12, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/l;->J([BILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    move-result v2

    .line 11
    iget v3, v13, Lcom/google/crypto/tink/shaded/protobuf/l$b;->a:I

    invoke-static {v3}, Lcom/google/crypto/tink/shaded/protobuf/z;->c(I)I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v6, v1, v4, v5, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 12
    invoke-virtual {v6, v1, v7, v8, v9}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v2

    :pswitch_3
    move-object/from16 v12, p2

    move/from16 v2, p3

    move/from16 v11, p5

    move-object/from16 v13, p13

    if-nez v3, :cond_7

    .line 13
    invoke-static {v12, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/l;->J([BILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    move-result v2

    .line 14
    iget v3, v13, Lcom/google/crypto/tink/shaded/protobuf/l$b;->a:I

    .line 15
    invoke-direct {v0, v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->s(I)Lcom/google/crypto/tink/shaded/protobuf/r1$e;

    move-result-object v10

    if-eqz v10, :cond_2

    .line 16
    invoke-interface {v10, v3}, Lcom/google/crypto/tink/shaded/protobuf/r1$e;->a(I)Z

    move-result v10

    if-eqz v10, :cond_1

    goto :goto_0

    .line 17
    :cond_1
    invoke-static {v1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->v(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/o4;

    move-result-object v1

    int-to-long v3, v3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    invoke-virtual {v1, v11, v3}, Lcom/google/crypto/tink/shaded/protobuf/o4;->r(ILjava/lang/Object;)V

    return v2

    .line 18
    :cond_2
    :goto_0
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v6, v1, v4, v5, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 19
    invoke-virtual {v6, v1, v7, v8, v9}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v2

    :pswitch_4
    move-object/from16 v12, p2

    move/from16 v2, p3

    move-object/from16 v13, p13

    if-ne v3, v11, :cond_7

    .line 20
    invoke-static {v12, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/l;->c([BILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    move-result v2

    .line 21
    iget-object v3, v13, Lcom/google/crypto/tink/shaded/protobuf/l$b;->c:Ljava/lang/Object;

    invoke-virtual {v6, v1, v4, v5, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 22
    invoke-virtual {v6, v1, v7, v8, v9}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v2

    :pswitch_5
    move-object/from16 v12, p2

    move/from16 v2, p3

    move-object/from16 v13, p13

    if-ne v3, v11, :cond_7

    .line 23
    invoke-direct {v0, v1, v9, v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->R(Ljava/lang/Object;II)Ljava/lang/Object;

    move-result-object v2

    .line 24
    invoke-direct {v0, v10}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    move-result-object v3

    move/from16 v5, p3

    move/from16 v6, p4

    move-object v4, v12

    move-object v7, v13

    .line 25
    invoke-static/range {v2 .. v7}, Lcom/google/crypto/tink/shaded/protobuf/l;->P(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;[BIILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    move-result v3

    .line 26
    invoke-direct {v0, v1, v9, v10, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->t0(Ljava/lang/Object;IILjava/lang/Object;)V

    return v3

    :pswitch_6
    move-object/from16 v10, p2

    move/from16 v2, p3

    move-object/from16 v12, p13

    if-ne v3, v11, :cond_7

    .line 27
    invoke-static {v10, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/l;->J([BILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    move-result v2

    .line 28
    iget v3, v12, Lcom/google/crypto/tink/shaded/protobuf/l$b;->a:I

    if-nez v3, :cond_3

    .line 29
    const-string v3, ""

    invoke-virtual {v6, v1, v4, v5, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    goto :goto_2

    :cond_3
    const/high16 v11, 0x20000000

    and-int v11, p8, v11

    if-eqz v11, :cond_5

    add-int v11, v2, v3

    .line 30
    invoke-static {v10, v2, v11}, Lcom/google/crypto/tink/shaded/protobuf/t4;->u([BII)Z

    move-result v11

    if-eqz v11, :cond_4

    goto :goto_1

    .line 31
    :cond_4
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->e()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    move-result-object v1

    throw v1

    .line 32
    :cond_5
    :goto_1
    new-instance v11, Ljava/lang/String;

    sget-object v12, Lcom/google/crypto/tink/shaded/protobuf/r1;->b:Ljava/nio/charset/Charset;

    invoke-direct {v11, v10, v2, v3, v12}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 33
    invoke-virtual {v6, v1, v4, v5, v11}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    add-int/2addr v2, v3

    .line 34
    :goto_2
    invoke-virtual {v6, v1, v7, v8, v9}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v2

    :pswitch_7
    move-object/from16 v10, p2

    move/from16 v2, p3

    move-object/from16 v12, p13

    if-nez v3, :cond_7

    .line 35
    invoke-static {v10, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/l;->M([BILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    move-result v2

    .line 36
    iget-wide v10, v12, Lcom/google/crypto/tink/shaded/protobuf/l$b;->b:J

    const-wide/16 v14, 0x0

    cmp-long v3, v10, v14

    if-eqz v3, :cond_6

    goto :goto_3

    :cond_6
    const/4 v13, 0x0

    :goto_3
    invoke-static {v13}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    invoke-virtual {v6, v1, v4, v5, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 37
    invoke-virtual {v6, v1, v7, v8, v9}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v2

    :pswitch_8
    move-object/from16 v10, p2

    move/from16 v2, p3

    if-ne v3, v12, :cond_7

    .line 38
    invoke-static/range {p2 .. p3}, Lcom/google/crypto/tink/shaded/protobuf/l;->i([BI)I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v6, v1, v4, v5, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    add-int/lit8 v2, v2, 0x4

    .line 39
    invoke-virtual {v6, v1, v7, v8, v9}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v2

    :pswitch_9
    move-object/from16 v10, p2

    move/from16 v2, p3

    if-ne v3, v13, :cond_7

    .line 40
    invoke-static/range {p2 .. p3}, Lcom/google/crypto/tink/shaded/protobuf/l;->k([BI)J

    move-result-wide v10

    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    invoke-virtual {v6, v1, v4, v5, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    add-int/lit8 v2, v2, 0x8

    .line 41
    invoke-virtual {v6, v1, v7, v8, v9}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v2

    :pswitch_a
    move-object/from16 v10, p2

    move/from16 v2, p3

    move-object/from16 v12, p13

    if-nez v3, :cond_7

    .line 42
    invoke-static {v10, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/l;->J([BILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    move-result v2

    .line 43
    iget v3, v12, Lcom/google/crypto/tink/shaded/protobuf/l$b;->a:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v6, v1, v4, v5, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 44
    invoke-virtual {v6, v1, v7, v8, v9}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v2

    :pswitch_b
    move-object/from16 v10, p2

    move/from16 v2, p3

    move-object/from16 v12, p13

    if-nez v3, :cond_7

    .line 45
    invoke-static {v10, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/l;->M([BILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    move-result v2

    .line 46
    iget-wide v10, v12, Lcom/google/crypto/tink/shaded/protobuf/l$b;->b:J

    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    invoke-virtual {v6, v1, v4, v5, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 47
    invoke-virtual {v6, v1, v7, v8, v9}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v2

    :pswitch_c
    move-object/from16 v10, p2

    move/from16 v2, p3

    if-ne v3, v12, :cond_7

    .line 48
    invoke-static/range {p2 .. p3}, Lcom/google/crypto/tink/shaded/protobuf/l;->m([BI)F

    move-result v3

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {v6, v1, v4, v5, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    add-int/lit8 v2, v2, 0x4

    .line 49
    invoke-virtual {v6, v1, v7, v8, v9}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v2

    :pswitch_d
    move-object/from16 v10, p2

    move/from16 v2, p3

    if-ne v3, v13, :cond_7

    .line 50
    invoke-static/range {p2 .. p3}, Lcom/google/crypto/tink/shaded/protobuf/l;->e([BI)D

    move-result-wide v10

    invoke-static {v10, v11}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v3

    invoke-virtual {v6, v1, v4, v5, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    add-int/lit8 v2, v2, 0x8

    .line 51
    invoke-virtual {v6, v1, v7, v8, v9}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    :cond_7
    :goto_4
    return v2

    .line 2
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

.method private f0(Ljava/lang/Object;[BIIIIIIJIJLcom/google/crypto/tink/shaded/protobuf/l$b;)I
    .locals 8
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "message",
            "data",
            "position",
            "limit",
            "tag",
            "number",
            "wireType",
            "bufferPosition",
            "typeAndOffset",
            "fieldType",
            "fieldOffset",
            "registers"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;[BIIIIIIJIJ",
            "Lcom/google/crypto/tink/shaded/protobuf/l$b;",
            ")I"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    move/from16 v1, p8

    move-wide/from16 v2, p12

    .line 1
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/r2;->G:Lsun/misc/Unsafe;

    invoke-virtual {v4, p1, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/google/crypto/tink/shaded/protobuf/r1$l;

    .line 2
    invoke-interface {v5}, Lcom/google/crypto/tink/shaded/protobuf/r1$l;->b0()Z

    move-result v6

    const/4 v7, 0x2

    if-nez v6, :cond_1

    .line 3
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v6

    if-nez v6, :cond_0

    const/16 v6, 0xa

    goto :goto_0

    :cond_0
    mul-int/2addr v6, v7

    .line 4
    :goto_0
    invoke-interface {v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/r1$l;->a(I)Lcom/google/crypto/tink/shaded/protobuf/r1$l;

    move-result-object v5

    .line 5
    invoke-virtual {v4, p1, v2, v3, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    :cond_1
    move-object v6, v5

    const/4 v2, 0x1

    const/4 v3, 0x5

    packed-switch p11, :pswitch_data_0

    goto/16 :goto_2

    :pswitch_0
    const/4 p1, 0x3

    if-ne p7, p1, :cond_d

    .line 6
    invoke-direct {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    move-result-object p6

    move-object/from16 p8, p2

    move/from16 p9, p3

    move/from16 p10, p4

    move p7, p5

    move-object/from16 p12, p14

    move-object/from16 p11, v6

    .line 7
    invoke-static/range {p6 .. p12}, Lcom/google/crypto/tink/shaded/protobuf/l;->p(Lcom/google/crypto/tink/shaded/protobuf/o3;I[BIILcom/google/crypto/tink/shaded/protobuf/r1$l;Lcom/google/crypto/tink/shaded/protobuf/l$b;)I

    move-result p1

    return p1

    :pswitch_1
    move-object/from16 p1, p14

    if-ne p7, v7, :cond_2

    .line 8
    invoke-static {p2, p3, v6, p1}, Lcom/google/crypto/tink/shaded/protobuf/l;->y([BILcom/google/crypto/tink/shaded/protobuf/r1$l;Lcom/google/crypto/tink/shaded/protobuf/l$b;)I

    move-result p1

    return p1

    :cond_2
    if-nez p7, :cond_d

    move-object/from16 p11, p1

    move-object p7, p2

    move/from16 p8, p3

    move/from16 p9, p4

    move p6, p5

    move-object/from16 p10, v6

    .line 9
    invoke-static/range {p6 .. p11}, Lcom/google/crypto/tink/shaded/protobuf/l;->C(I[BIILcom/google/crypto/tink/shaded/protobuf/r1$l;Lcom/google/crypto/tink/shaded/protobuf/l$b;)I

    move-result p1

    return p1

    :pswitch_2
    move-object/from16 p1, p14

    if-ne p7, v7, :cond_3

    .line 10
    invoke-static {p2, p3, v6, p1}, Lcom/google/crypto/tink/shaded/protobuf/l;->x([BILcom/google/crypto/tink/shaded/protobuf/r1$l;Lcom/google/crypto/tink/shaded/protobuf/l$b;)I

    move-result p1

    return p1

    :cond_3
    if-nez p7, :cond_d

    move-object/from16 p11, p1

    move-object p7, p2

    move/from16 p8, p3

    move/from16 p9, p4

    move p6, p5

    move-object/from16 p10, v6

    .line 11
    invoke-static/range {p6 .. p11}, Lcom/google/crypto/tink/shaded/protobuf/l;->B(I[BIILcom/google/crypto/tink/shaded/protobuf/r1$l;Lcom/google/crypto/tink/shaded/protobuf/l$b;)I

    move-result p1

    return p1

    :pswitch_3
    move-object/from16 v2, p14

    if-ne p7, v7, :cond_4

    .line 12
    invoke-static {p2, p3, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/l;->z([BILcom/google/crypto/tink/shaded/protobuf/r1$l;Lcom/google/crypto/tink/shaded/protobuf/l$b;)I

    move-result p2

    goto :goto_1

    :cond_4
    if-nez p7, :cond_d

    move-object v3, p2

    move v4, p3

    move v5, p4

    move-object v7, v2

    move v2, p5

    .line 13
    invoke-static/range {v2 .. v7}, Lcom/google/crypto/tink/shaded/protobuf/l;->K(I[BIILcom/google/crypto/tink/shaded/protobuf/r1$l;Lcom/google/crypto/tink/shaded/protobuf/l$b;)I

    move-result p2

    .line 14
    :goto_1
    invoke-direct {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->s(I)Lcom/google/crypto/tink/shaded/protobuf/r1$e;

    move-result-object p3

    const/4 p4, 0x0

    iget-object p5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->o:Lcom/google/crypto/tink/shaded/protobuf/n4;

    move-object p7, p1

    move-object/from16 p10, p3

    move-object/from16 p11, p4

    move-object/from16 p12, p5

    move/from16 p8, p6

    move-object/from16 p9, v6

    .line 15
    invoke-static/range {p7 .. p12}, Lcom/google/crypto/tink/shaded/protobuf/q3;->C(Ljava/lang/Object;ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/r1$e;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/n4;)Ljava/lang/Object;

    return p2

    :pswitch_4
    if-ne p7, v7, :cond_d

    move-object p7, p2

    move/from16 p8, p3

    move/from16 p9, p4

    move p6, p5

    move-object/from16 p11, p14

    move-object/from16 p10, v6

    .line 16
    invoke-static/range {p6 .. p11}, Lcom/google/crypto/tink/shaded/protobuf/l;->d(I[BIILcom/google/crypto/tink/shaded/protobuf/r1$l;Lcom/google/crypto/tink/shaded/protobuf/l$b;)I

    move-result p1

    return p1

    :pswitch_5
    if-ne p7, v7, :cond_d

    .line 17
    invoke-direct {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    move-result-object p6

    move-object/from16 p8, p2

    move/from16 p9, p3

    move/from16 p10, p4

    move p7, p5

    move-object/from16 p12, p14

    move-object/from16 p11, v6

    .line 18
    invoke-static/range {p6 .. p12}, Lcom/google/crypto/tink/shaded/protobuf/l;->r(Lcom/google/crypto/tink/shaded/protobuf/o3;I[BIILcom/google/crypto/tink/shaded/protobuf/r1$l;Lcom/google/crypto/tink/shaded/protobuf/l$b;)I

    move-result p1

    return p1

    :pswitch_6
    if-ne p7, v7, :cond_d

    const-wide/32 v0, 0x20000000

    and-long v0, p9, v0

    const-wide/16 v2, 0x0

    cmp-long p1, v0, v2

    if-nez p1, :cond_5

    move-object p7, p2

    move/from16 p8, p3

    move/from16 p9, p4

    move p6, p5

    move-object/from16 p11, p14

    move-object/from16 p10, v6

    .line 19
    invoke-static/range {p6 .. p11}, Lcom/google/crypto/tink/shaded/protobuf/l;->E(I[BIILcom/google/crypto/tink/shaded/protobuf/r1$l;Lcom/google/crypto/tink/shaded/protobuf/l$b;)I

    move-result p1

    return p1

    :cond_5
    move-object p7, p2

    move/from16 p8, p3

    move/from16 p9, p4

    move p6, p5

    move-object/from16 p11, p14

    move-object/from16 p10, v6

    .line 20
    invoke-static/range {p6 .. p11}, Lcom/google/crypto/tink/shaded/protobuf/l;->F(I[BIILcom/google/crypto/tink/shaded/protobuf/r1$l;Lcom/google/crypto/tink/shaded/protobuf/l$b;)I

    move-result p1

    return p1

    :pswitch_7
    move-object/from16 p1, p14

    if-ne p7, v7, :cond_6

    .line 21
    invoke-static {p2, p3, v6, p1}, Lcom/google/crypto/tink/shaded/protobuf/l;->s([BILcom/google/crypto/tink/shaded/protobuf/r1$l;Lcom/google/crypto/tink/shaded/protobuf/l$b;)I

    move-result p1

    return p1

    :cond_6
    if-nez p7, :cond_d

    move-object/from16 p11, p1

    move-object p7, p2

    move/from16 p8, p3

    move/from16 p9, p4

    move p6, p5

    move-object/from16 p10, v6

    .line 22
    invoke-static/range {p6 .. p11}, Lcom/google/crypto/tink/shaded/protobuf/l;->b(I[BIILcom/google/crypto/tink/shaded/protobuf/r1$l;Lcom/google/crypto/tink/shaded/protobuf/l$b;)I

    move-result p1

    return p1

    :pswitch_8
    move-object/from16 v2, p14

    if-ne p7, v7, :cond_7

    .line 23
    invoke-static {p2, p3, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/l;->u([BILcom/google/crypto/tink/shaded/protobuf/r1$l;Lcom/google/crypto/tink/shaded/protobuf/l$b;)I

    move-result p1

    return p1

    :cond_7
    if-ne p7, v3, :cond_d

    move-object p7, p2

    move/from16 p8, p3

    move/from16 p9, p4

    move p6, p5

    move-object/from16 p11, v2

    move-object/from16 p10, v6

    .line 24
    invoke-static/range {p6 .. p11}, Lcom/google/crypto/tink/shaded/protobuf/l;->j(I[BIILcom/google/crypto/tink/shaded/protobuf/r1$l;Lcom/google/crypto/tink/shaded/protobuf/l$b;)I

    move-result p1

    return p1

    :pswitch_9
    move-object/from16 p1, p14

    if-ne p7, v7, :cond_8

    .line 25
    invoke-static {p2, p3, v6, p1}, Lcom/google/crypto/tink/shaded/protobuf/l;->v([BILcom/google/crypto/tink/shaded/protobuf/r1$l;Lcom/google/crypto/tink/shaded/protobuf/l$b;)I

    move-result p1

    return p1

    :cond_8
    if-ne p7, v2, :cond_d

    move-object/from16 p11, p1

    move-object p7, p2

    move/from16 p8, p3

    move/from16 p9, p4

    move p6, p5

    move-object/from16 p10, v6

    .line 26
    invoke-static/range {p6 .. p11}, Lcom/google/crypto/tink/shaded/protobuf/l;->l(I[BIILcom/google/crypto/tink/shaded/protobuf/r1$l;Lcom/google/crypto/tink/shaded/protobuf/l$b;)I

    move-result p1

    return p1

    :pswitch_a
    move-object/from16 p1, p14

    if-ne p7, v7, :cond_9

    .line 27
    invoke-static {p2, p3, v6, p1}, Lcom/google/crypto/tink/shaded/protobuf/l;->z([BILcom/google/crypto/tink/shaded/protobuf/r1$l;Lcom/google/crypto/tink/shaded/protobuf/l$b;)I

    move-result p1

    return p1

    :cond_9
    if-nez p7, :cond_d

    move-object/from16 p11, p1

    move-object p7, p2

    move/from16 p8, p3

    move/from16 p9, p4

    move p6, p5

    move-object/from16 p10, v6

    .line 28
    invoke-static/range {p6 .. p11}, Lcom/google/crypto/tink/shaded/protobuf/l;->K(I[BIILcom/google/crypto/tink/shaded/protobuf/r1$l;Lcom/google/crypto/tink/shaded/protobuf/l$b;)I

    move-result p1

    return p1

    :pswitch_b
    move-object/from16 p1, p14

    if-ne p7, v7, :cond_a

    .line 29
    invoke-static {p2, p3, v6, p1}, Lcom/google/crypto/tink/shaded/protobuf/l;->A([BILcom/google/crypto/tink/shaded/protobuf/r1$l;Lcom/google/crypto/tink/shaded/protobuf/l$b;)I

    move-result p1

    return p1

    :cond_a
    if-nez p7, :cond_d

    move-object/from16 p11, p1

    move-object p7, p2

    move/from16 p8, p3

    move/from16 p9, p4

    move p6, p5

    move-object/from16 p10, v6

    .line 30
    invoke-static/range {p6 .. p11}, Lcom/google/crypto/tink/shaded/protobuf/l;->N(I[BIILcom/google/crypto/tink/shaded/protobuf/r1$l;Lcom/google/crypto/tink/shaded/protobuf/l$b;)I

    move-result p1

    return p1

    :pswitch_c
    move-object/from16 v2, p14

    if-ne p7, v7, :cond_b

    .line 31
    invoke-static {p2, p3, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/l;->w([BILcom/google/crypto/tink/shaded/protobuf/r1$l;Lcom/google/crypto/tink/shaded/protobuf/l$b;)I

    move-result p1

    return p1

    :cond_b
    if-ne p7, v3, :cond_d

    move-object p7, p2

    move/from16 p8, p3

    move/from16 p9, p4

    move p6, p5

    move-object/from16 p11, v2

    move-object/from16 p10, v6

    .line 32
    invoke-static/range {p6 .. p11}, Lcom/google/crypto/tink/shaded/protobuf/l;->n(I[BIILcom/google/crypto/tink/shaded/protobuf/r1$l;Lcom/google/crypto/tink/shaded/protobuf/l$b;)I

    move-result p1

    return p1

    :pswitch_d
    move-object/from16 p1, p14

    if-ne p7, v7, :cond_c

    .line 33
    invoke-static {p2, p3, v6, p1}, Lcom/google/crypto/tink/shaded/protobuf/l;->t([BILcom/google/crypto/tink/shaded/protobuf/r1$l;Lcom/google/crypto/tink/shaded/protobuf/l$b;)I

    move-result p1

    return p1

    :cond_c
    if-ne p7, v2, :cond_d

    move-object/from16 p11, p1

    move-object p7, p2

    move/from16 p8, p3

    move/from16 p9, p4

    move p6, p5

    move-object/from16 p10, v6

    .line 34
    invoke-static/range {p6 .. p11}, Lcom/google/crypto/tink/shaded/protobuf/l;->f(I[BIILcom/google/crypto/tink/shaded/protobuf/r1$l;Lcom/google/crypto/tink/shaded/protobuf/l$b;)I

    move-result p1

    return p1

    :cond_d
    :goto_2
    return p3

    .line 5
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

.method private g0(I)I
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "number"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->c:I

    .line 3
    if-lt p1, v0, :cond_0

    .line 5
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->d:I

    .line 7
    if-gt p1, v0, :cond_0

    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-direct {p0, p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/r2;->q0(II)I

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

.method private h0(II)I
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x10
        }
        names = {
            "number",
            "min"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->c:I

    .line 3
    if-lt p1, v0, :cond_0

    .line 5
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->d:I

    .line 7
    if-gt p1, v0, :cond_0

    .line 9
    invoke-direct {p0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->q0(II)I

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

.method private i(Ljava/lang/Object;Ljava/lang/Object;I)Z
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "message",
            "other",
            "pos"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;I)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 4
    move-result p1

    .line 5
    invoke-direct {p0, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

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

.method private i0(I)I
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "pos"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 3
    add-int/lit8 p1, p1, 0x2

    .line 5
    aget p1, v0, p1

    .line 7
    return p1
.end method

.method private static j(Ljava/lang/Object;J)Z
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "message",
            "offset"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;J)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->w(Ljava/lang/Object;J)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private j0(Ljava/lang/Object;JLcom/google/crypto/tink/shaded/protobuf/m3;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "message",
            "offset",
            "reader",
            "schema",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "J",
            "Lcom/google/crypto/tink/shaded/protobuf/m3;",
            "Lcom/google/crypto/tink/shaded/protobuf/o3<",
            "TE;>;",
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
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 3
    invoke-interface {v0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/a2;->c(Ljava/lang/Object;J)Ljava/util/List;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p4, p1, p5, p6}, Lcom/google/crypto/tink/shaded/protobuf/m3;->T(Ljava/util/List;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    .line 10
    return-void
.end method

.method private static k(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "message"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/crypto/tink/shaded/protobuf/r2;->G(Ljava/lang/Object;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 10
    const-string v1, "Mutating immutable message: "

    .line 12
    invoke-static {v1, p0}, Landroidx/compose/runtime/d0;->a(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    .line 15
    move-result-object p0

    .line 16
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 19
    throw v0
.end method

.method private k0(Ljava/lang/Object;ILcom/google/crypto/tink/shaded/protobuf/m3;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "message",
            "typeAndOffset",
            "reader",
            "schema",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "I",
            "Lcom/google/crypto/tink/shaded/protobuf/m3;",
            "Lcom/google/crypto/tink/shaded/protobuf/o3<",
            "TE;>;",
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
    const v0, 0xfffff

    .line 4
    and-int/2addr p2, v0

    .line 5
    int-to-long v0, p2

    .line 6
    iget-object p2, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 8
    invoke-interface {p2, p1, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/a2;->c(Ljava/lang/Object;J)Ljava/util/List;

    .line 11
    move-result-object p1

    .line 12
    invoke-interface {p3, p1, p4, p5}, Lcom/google/crypto/tink/shaded/protobuf/m3;->N(Ljava/util/List;Lcom/google/crypto/tink/shaded/protobuf/o3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    .line 15
    return-void
.end method

.method private l([BIILcom/google/crypto/tink/shaded/protobuf/h2$b;Ljava/util/Map;Lcom/google/crypto/tink/shaded/protobuf/l$b;)I
    .locals 10
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "data",
            "position",
            "limit",
            "metadata",
            "target",
            "registers"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">([BII",
            "Lcom/google/crypto/tink/shaded/protobuf/h2$b<",
            "TK;TV;>;",
            "Ljava/util/Map<",
            "TK;TV;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/l$b;",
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
    invoke-static {p1, p2, v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->J([BILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 6
    move-result p2

    .line 7
    iget v0, v6, Lcom/google/crypto/tink/shaded/protobuf/l$b;->a:I

    .line 9
    if-ltz v0, :cond_6

    .line 11
    sub-int v1, p3, p2

    .line 13
    if-gt v0, v1, :cond_6

    .line 15
    add-int v7, p2, v0

    .line 17
    iget-object v0, p4, Lcom/google/crypto/tink/shaded/protobuf/h2$b;->b:Ljava/lang/Object;

    .line 19
    iget-object v1, p4, Lcom/google/crypto/tink/shaded/protobuf/h2$b;->d:Ljava/lang/Object;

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
    invoke-static {p2, p1, v0, v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->I(I[BILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 34
    move-result v0

    .line 35
    iget p2, v6, Lcom/google/crypto/tink/shaded/protobuf/l$b;->a:I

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
    iget-object v0, p4, Lcom/google/crypto/tink/shaded/protobuf/h2$b;->c:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 51
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/w4$b;->b()I

    .line 54
    move-result v0

    .line 55
    if-ne v1, v0, :cond_3

    .line 57
    iget-object v4, p4, Lcom/google/crypto/tink/shaded/protobuf/h2$b;->c:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 59
    iget-object p2, p4, Lcom/google/crypto/tink/shaded/protobuf/h2$b;->d:Ljava/lang/Object;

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
    invoke-direct/range {v0 .. v6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->m([BIILcom/google/crypto/tink/shaded/protobuf/w4$b;Ljava/lang/Class;Lcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 71
    move-result p2

    .line 72
    iget-object v9, v6, Lcom/google/crypto/tink/shaded/protobuf/l$b;->c:Ljava/lang/Object;

    .line 74
    goto :goto_0

    .line 75
    :cond_2
    iget-object v0, p4, Lcom/google/crypto/tink/shaded/protobuf/h2$b;->a:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 77
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/w4$b;->b()I

    .line 80
    move-result v0

    .line 81
    if-ne v1, v0, :cond_3

    .line 83
    iget-object v4, p4, Lcom/google/crypto/tink/shaded/protobuf/h2$b;->a:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 85
    const/4 v5, 0x0

    .line 86
    move-object v0, p0

    .line 87
    move-object v1, p1

    .line 88
    move v3, p3

    .line 89
    invoke-direct/range {v0 .. v6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->m([BIILcom/google/crypto/tink/shaded/protobuf/w4$b;Ljava/lang/Class;Lcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 92
    move-result p2

    .line 93
    iget-object v8, v6, Lcom/google/crypto/tink/shaded/protobuf/l$b;->c:Ljava/lang/Object;

    .line 95
    goto :goto_0

    .line 96
    :cond_3
    :goto_1
    invoke-static {p2, p1, v2, p3, v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->R(I[BIILcom/google/crypto/tink/shaded/protobuf/l$b;)I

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
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->i()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 110
    move-result-object p1

    .line 111
    throw p1

    .line 112
    :cond_6
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->n()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 115
    move-result-object p1

    .line 116
    throw p1
.end method

.method private l0(Ljava/lang/Object;ILcom/google/crypto/tink/shaded/protobuf/m3;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "message",
            "typeAndOffset",
            "reader"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->z(I)Z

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
    invoke-interface {p3}, Lcom/google/crypto/tink/shaded/protobuf/m3;->I()Ljava/lang/String;

    .line 15
    move-result-object p2

    .line 16
    invoke-static {p1, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->t0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 19
    return-void

    .line 20
    :cond_0
    iget-boolean v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->g:Z

    .line 22
    if-eqz v0, :cond_1

    .line 24
    and-int/2addr p2, v1

    .line 25
    int-to-long v0, p2

    .line 26
    invoke-interface {p3}, Lcom/google/crypto/tink/shaded/protobuf/m3;->G()Ljava/lang/String;

    .line 29
    move-result-object p2

    .line 30
    invoke-static {p1, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->t0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 33
    return-void

    .line 34
    :cond_1
    and-int/2addr p2, v1

    .line 35
    int-to-long v0, p2

    .line 36
    invoke-interface {p3}, Lcom/google/crypto/tink/shaded/protobuf/m3;->g()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 39
    move-result-object p2

    .line 40
    invoke-static {p1, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->t0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 43
    return-void
.end method

.method private m([BIILcom/google/crypto/tink/shaded/protobuf/w4$b;Ljava/lang/Class;Lcom/google/crypto/tink/shaded/protobuf/l$b;)I
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "data",
            "position",
            "limit",
            "fieldType",
            "messageType",
            "registers"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([BII",
            "Lcom/google/crypto/tink/shaded/protobuf/w4$b;",
            "Ljava/lang/Class<",
            "*>;",
            "Lcom/google/crypto/tink/shaded/protobuf/l$b;",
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
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/r2$a;->a:[I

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
    invoke-static {p1, p2, p6}, Lcom/google/crypto/tink/shaded/protobuf/l;->G([BILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 23
    move-result p1

    .line 24
    return p1

    .line 25
    :pswitch_1
    invoke-static {p1, p2, p6}, Lcom/google/crypto/tink/shaded/protobuf/l;->M([BILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 28
    move-result p1

    .line 29
    iget-wide p2, p6, Lcom/google/crypto/tink/shaded/protobuf/l$b;->b:J

    .line 31
    invoke-static {p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/z;->d(J)J

    .line 34
    move-result-wide p2

    .line 35
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 38
    move-result-object p2

    .line 39
    iput-object p2, p6, Lcom/google/crypto/tink/shaded/protobuf/l$b;->c:Ljava/lang/Object;

    .line 41
    return p1

    .line 42
    :pswitch_2
    invoke-static {p1, p2, p6}, Lcom/google/crypto/tink/shaded/protobuf/l;->J([BILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 45
    move-result p1

    .line 46
    iget p2, p6, Lcom/google/crypto/tink/shaded/protobuf/l$b;->a:I

    .line 48
    invoke-static {p2}, Lcom/google/crypto/tink/shaded/protobuf/z;->c(I)I

    .line 51
    move-result p2

    .line 52
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    move-result-object p2

    .line 56
    iput-object p2, p6, Lcom/google/crypto/tink/shaded/protobuf/l$b;->c:Ljava/lang/Object;

    .line 58
    return p1

    .line 59
    :pswitch_3
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/i3;->a()Lcom/google/crypto/tink/shaded/protobuf/i3;

    .line 62
    move-result-object p4

    .line 63
    invoke-virtual {p4, p5}, Lcom/google/crypto/tink/shaded/protobuf/i3;->i(Ljava/lang/Class;)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 66
    move-result-object p4

    .line 67
    invoke-static {p4, p1, p2, p3, p6}, Lcom/google/crypto/tink/shaded/protobuf/l;->q(Lcom/google/crypto/tink/shaded/protobuf/o3;[BIILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 70
    move-result p1

    .line 71
    return p1

    .line 72
    :pswitch_4
    invoke-static {p1, p2, p6}, Lcom/google/crypto/tink/shaded/protobuf/l;->M([BILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 75
    move-result p1

    .line 76
    iget-wide p2, p6, Lcom/google/crypto/tink/shaded/protobuf/l$b;->b:J

    .line 78
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 81
    move-result-object p2

    .line 82
    iput-object p2, p6, Lcom/google/crypto/tink/shaded/protobuf/l$b;->c:Ljava/lang/Object;

    .line 84
    return p1

    .line 85
    :pswitch_5
    invoke-static {p1, p2, p6}, Lcom/google/crypto/tink/shaded/protobuf/l;->J([BILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 88
    move-result p1

    .line 89
    iget p2, p6, Lcom/google/crypto/tink/shaded/protobuf/l$b;->a:I

    .line 91
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 94
    move-result-object p2

    .line 95
    iput-object p2, p6, Lcom/google/crypto/tink/shaded/protobuf/l$b;->c:Ljava/lang/Object;

    .line 97
    return p1

    .line 98
    :pswitch_6
    invoke-static {p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/l;->m([BI)F

    .line 101
    move-result p1

    .line 102
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 105
    move-result-object p1

    .line 106
    iput-object p1, p6, Lcom/google/crypto/tink/shaded/protobuf/l$b;->c:Ljava/lang/Object;

    .line 108
    add-int/lit8 p2, p2, 0x4

    .line 110
    return p2

    .line 111
    :pswitch_7
    invoke-static {p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/l;->k([BI)J

    .line 114
    move-result-wide p3

    .line 115
    invoke-static {p3, p4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 118
    move-result-object p1

    .line 119
    iput-object p1, p6, Lcom/google/crypto/tink/shaded/protobuf/l$b;->c:Ljava/lang/Object;

    .line 121
    add-int/lit8 p2, p2, 0x8

    .line 123
    return p2

    .line 124
    :pswitch_8
    invoke-static {p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/l;->i([BI)I

    .line 127
    move-result p1

    .line 128
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 131
    move-result-object p1

    .line 132
    iput-object p1, p6, Lcom/google/crypto/tink/shaded/protobuf/l$b;->c:Ljava/lang/Object;

    .line 134
    add-int/lit8 p2, p2, 0x4

    .line 136
    return p2

    .line 137
    :pswitch_9
    invoke-static {p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/l;->e([BI)D

    .line 140
    move-result-wide p3

    .line 141
    invoke-static {p3, p4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 144
    move-result-object p1

    .line 145
    iput-object p1, p6, Lcom/google/crypto/tink/shaded/protobuf/l$b;->c:Ljava/lang/Object;

    .line 147
    add-int/lit8 p2, p2, 0x8

    .line 149
    return p2

    .line 150
    :pswitch_a
    invoke-static {p1, p2, p6}, Lcom/google/crypto/tink/shaded/protobuf/l;->c([BILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 153
    move-result p1

    .line 154
    return p1

    .line 155
    :pswitch_b
    invoke-static {p1, p2, p6}, Lcom/google/crypto/tink/shaded/protobuf/l;->M([BILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 158
    move-result p1

    .line 159
    iget-wide p2, p6, Lcom/google/crypto/tink/shaded/protobuf/l$b;->b:J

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
    iput-object p2, p6, Lcom/google/crypto/tink/shaded/protobuf/l$b;->c:Ljava/lang/Object;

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

.method private m0(Ljava/lang/Object;ILcom/google/crypto/tink/shaded/protobuf/m3;)V
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "message",
            "typeAndOffset",
            "reader"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->z(I)Z

    .line 4
    move-result v0

    .line 5
    const v1, 0xfffff

    .line 8
    if-eqz v0, :cond_0

    .line 10
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 12
    and-int/2addr p2, v1

    .line 13
    int-to-long v1, p2

    .line 14
    invoke-interface {v0, p1, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/a2;->c(Ljava/lang/Object;J)Ljava/util/List;

    .line 17
    move-result-object p1

    .line 18
    invoke-interface {p3, p1}, Lcom/google/crypto/tink/shaded/protobuf/m3;->A(Ljava/util/List;)V

    .line 21
    return-void

    .line 22
    :cond_0
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 24
    and-int/2addr p2, v1

    .line 25
    int-to-long v1, p2

    .line 26
    invoke-interface {v0, p1, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/a2;->c(Ljava/lang/Object;J)Ljava/util/List;

    .line 29
    move-result-object p1

    .line 30
    invoke-interface {p3, p1}, Lcom/google/crypto/tink/shaded/protobuf/m3;->n(Ljava/util/List;)V

    .line 33
    return-void
.end method

.method private static n(Ljava/lang/Object;J)D
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "message",
            "offset"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;J)D"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->F(Ljava/lang/Object;J)D

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method private static n0(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;
    .locals 5
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "messageClass",
            "fieldName"
        }
    .end annotation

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

.method private o(Ljava/lang/Object;Ljava/lang/Object;I)Z
    .locals 7
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "message",
            "other",
            "pos"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;I)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->v0(I)I

    .line 4
    move-result v0

    .line 5
    const v1, 0xfffff

    .line 8
    and-int/2addr v1, v0

    .line 9
    int-to-long v1, v1

    .line 10
    invoke-static {v0}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u0(I)I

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
    invoke-direct {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->H(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 23
    move-result p3

    .line 24
    if-eqz p3, :cond_0

    .line 26
    invoke-static {p1, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 29
    move-result-object p1

    .line 30
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 33
    move-result-object p2

    .line 34
    invoke-static {p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/q3;->L(Ljava/lang/Object;Ljava/lang/Object;)Z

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
    invoke-static {p1, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 45
    move-result-object p1

    .line 46
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 49
    move-result-object p2

    .line 50
    invoke-static {p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/q3;->L(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 53
    move-result p1

    .line 54
    return p1

    .line 55
    :pswitch_2
    invoke-static {p1, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 58
    move-result-object p1

    .line 59
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 62
    move-result-object p2

    .line 63
    invoke-static {p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/q3;->L(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 66
    move-result p1

    .line 67
    return p1

    .line 68
    :pswitch_3
    invoke-direct {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 71
    move-result p3

    .line 72
    if-eqz p3, :cond_1

    .line 74
    invoke-static {p1, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 77
    move-result-object p1

    .line 78
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 81
    move-result-object p2

    .line 82
    invoke-static {p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/q3;->L(Ljava/lang/Object;Ljava/lang/Object;)Z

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
    invoke-direct {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 93
    move-result p3

    .line 94
    if-eqz p3, :cond_2

    .line 96
    invoke-static {p1, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->N(Ljava/lang/Object;J)J

    .line 99
    move-result-wide v5

    .line 100
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->N(Ljava/lang/Object;J)J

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
    invoke-direct {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 113
    move-result p3

    .line 114
    if-eqz p3, :cond_3

    .line 116
    invoke-static {p1, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

    .line 119
    move-result p1

    .line 120
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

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
    invoke-direct {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 131
    move-result p3

    .line 132
    if-eqz p3, :cond_4

    .line 134
    invoke-static {p1, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->N(Ljava/lang/Object;J)J

    .line 137
    move-result-wide v5

    .line 138
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->N(Ljava/lang/Object;J)J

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
    invoke-direct {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 151
    move-result p3

    .line 152
    if-eqz p3, :cond_5

    .line 154
    invoke-static {p1, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

    .line 157
    move-result p1

    .line 158
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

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
    invoke-direct {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 169
    move-result p3

    .line 170
    if-eqz p3, :cond_6

    .line 172
    invoke-static {p1, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

    .line 175
    move-result p1

    .line 176
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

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
    invoke-direct {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 187
    move-result p3

    .line 188
    if-eqz p3, :cond_7

    .line 190
    invoke-static {p1, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

    .line 193
    move-result p1

    .line 194
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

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
    invoke-direct {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 205
    move-result p3

    .line 206
    if-eqz p3, :cond_8

    .line 208
    invoke-static {p1, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 211
    move-result-object p1

    .line 212
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 215
    move-result-object p2

    .line 216
    invoke-static {p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/q3;->L(Ljava/lang/Object;Ljava/lang/Object;)Z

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
    invoke-direct {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 227
    move-result p3

    .line 228
    if-eqz p3, :cond_9

    .line 230
    invoke-static {p1, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 233
    move-result-object p1

    .line 234
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 237
    move-result-object p2

    .line 238
    invoke-static {p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/q3;->L(Ljava/lang/Object;Ljava/lang/Object;)Z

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
    invoke-direct {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 249
    move-result p3

    .line 250
    if-eqz p3, :cond_a

    .line 252
    invoke-static {p1, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 255
    move-result-object p1

    .line 256
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 259
    move-result-object p2

    .line 260
    invoke-static {p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/q3;->L(Ljava/lang/Object;Ljava/lang/Object;)Z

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
    invoke-direct {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 271
    move-result p3

    .line 272
    if-eqz p3, :cond_b

    .line 274
    invoke-static {p1, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->w(Ljava/lang/Object;J)Z

    .line 277
    move-result p1

    .line 278
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->w(Ljava/lang/Object;J)Z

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
    invoke-direct {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 289
    move-result p3

    .line 290
    if-eqz p3, :cond_c

    .line 292
    invoke-static {p1, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

    .line 295
    move-result p1

    .line 296
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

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
    invoke-direct {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 307
    move-result p3

    .line 308
    if-eqz p3, :cond_d

    .line 310
    invoke-static {p1, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->N(Ljava/lang/Object;J)J

    .line 313
    move-result-wide v5

    .line 314
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->N(Ljava/lang/Object;J)J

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
    invoke-direct {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 327
    move-result p3

    .line 328
    if-eqz p3, :cond_e

    .line 330
    invoke-static {p1, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

    .line 333
    move-result p1

    .line 334
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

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
    invoke-direct {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 345
    move-result p3

    .line 346
    if-eqz p3, :cond_f

    .line 348
    invoke-static {p1, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->N(Ljava/lang/Object;J)J

    .line 351
    move-result-wide v5

    .line 352
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->N(Ljava/lang/Object;J)J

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
    invoke-direct {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 365
    move-result p3

    .line 366
    if-eqz p3, :cond_10

    .line 368
    invoke-static {p1, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->N(Ljava/lang/Object;J)J

    .line 371
    move-result-wide v5

    .line 372
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->N(Ljava/lang/Object;J)J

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
    invoke-direct {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 385
    move-result p3

    .line 386
    if-eqz p3, :cond_11

    .line 388
    invoke-static {p1, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->H(Ljava/lang/Object;J)F

    .line 391
    move-result p1

    .line 392
    invoke-static {p1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 395
    move-result p1

    .line 396
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->H(Ljava/lang/Object;J)F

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
    invoke-direct {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->i(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 411
    move-result p3

    .line 412
    if-eqz p3, :cond_12

    .line 414
    invoke-static {p1, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->F(Ljava/lang/Object;J)D

    .line 417
    move-result-wide v5

    .line 418
    invoke-static {v5, v6}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 421
    move-result-wide v5

    .line 422
    invoke-static {p2, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->F(Ljava/lang/Object;J)D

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

.method private o0(Ljava/lang/Object;I)V
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "message",
            "pos"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;I)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->i0(I)I

    .line 4
    move-result p2

    .line 5
    const v0, 0xfffff

    .line 8
    and-int/2addr v0, p2

    .line 9
    int-to-long v0, v0

    .line 10
    const-wide/32 v2, 0xfffff

    .line 13
    cmp-long v2, v0, v2

    .line 15
    if-nez v2, :cond_0

    .line 17
    return-void

    .line 18
    :cond_0
    ushr-int/lit8 p2, p2, 0x14

    .line 20
    const/4 v2, 0x1

    .line 21
    shl-int p2, v2, p2

    .line 23
    invoke-static {p1, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

    .line 26
    move-result v2

    .line 27
    or-int/2addr p2, v2

    .line 28
    invoke-static {p1, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->o0(Ljava/lang/Object;JI)V

    .line 31
    return-void
.end method

.method private p(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/n4;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "message",
            "pos",
            "unknownFields",
            "unknownFieldSchema",
            "containerMessage"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<UT:",
            "Ljava/lang/Object;",
            "UB:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "ITUB;",
            "Lcom/google/crypto/tink/shaded/protobuf/n4<",
            "TUT;TUB;>;",
            "Ljava/lang/Object;",
            ")TUB;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 3
    aget v3, v0, p2

    .line 5
    invoke-direct {p0, p2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->v0(I)I

    .line 8
    move-result v0

    .line 9
    const v1, 0xfffff

    .line 12
    and-int/2addr v0, v1

    .line 13
    int-to-long v0, v0

    .line 14
    invoke-static {p1, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 17
    move-result-object p1

    .line 18
    if-nez p1, :cond_0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-direct {p0, p2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->s(I)Lcom/google/crypto/tink/shaded/protobuf/r1$e;

    .line 24
    move-result-object v5

    .line 25
    if-nez v5, :cond_1

    .line 27
    :goto_0
    return-object p3

    .line 28
    :cond_1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->q:Lcom/google/crypto/tink/shaded/protobuf/j2;

    .line 30
    invoke-interface {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/j2;->e(Ljava/lang/Object;)Ljava/util/Map;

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
    move-object v8, p5

    .line 39
    invoke-direct/range {v1 .. v8}, Lcom/google/crypto/tink/shaded/protobuf/r2;->q(IILjava/util/Map;Lcom/google/crypto/tink/shaded/protobuf/r1$e;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/n4;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    move-result-object p1

    .line 43
    return-object p1
.end method

.method private p0(Ljava/lang/Object;II)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "message",
            "fieldNumber",
            "pos"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;II)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->i0(I)I

    .line 4
    move-result p3

    .line 5
    const v0, 0xfffff

    .line 8
    and-int/2addr p3, v0

    .line 9
    int-to-long v0, p3

    .line 10
    invoke-static {p1, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->o0(Ljava/lang/Object;JI)V

    .line 13
    return-void
.end method

.method private q(IILjava/util/Map;Lcom/google/crypto/tink/shaded/protobuf/r1$e;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/n4;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "pos",
            "number",
            "mapData",
            "enumVerifier",
            "unknownFields",
            "unknownFieldSchema",
            "containerMessage"
        }
    .end annotation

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
            "Lcom/google/crypto/tink/shaded/protobuf/r1$e;",
            "TUB;",
            "Lcom/google/crypto/tink/shaded/protobuf/n4<",
            "TUT;TUB;>;",
            "Ljava/lang/Object;",
            ")TUB;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->q:Lcom/google/crypto/tink/shaded/protobuf/j2;

    .line 3
    invoke-direct {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->t(I)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/j2;->b(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/h2$b;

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
    invoke-interface {p4, v1}, Lcom/google/crypto/tink/shaded/protobuf/r1$e;->a(I)Z

    .line 44
    move-result v1

    .line 45
    if-nez v1, :cond_0

    .line 47
    if-nez p5, :cond_1

    .line 49
    invoke-virtual {p6, p7}, Lcom/google/crypto/tink/shaded/protobuf/n4;->f(Ljava/lang/Object;)Ljava/lang/Object;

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
    invoke-static {p1, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/h2;->b(Lcom/google/crypto/tink/shaded/protobuf/h2$b;Ljava/lang/Object;Ljava/lang/Object;)I

    .line 64
    move-result v1

    .line 65
    invoke-static {v1}, Lcom/google/crypto/tink/shaded/protobuf/u;->a0(I)Lcom/google/crypto/tink/shaded/protobuf/u$h;

    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/u$h;->b()Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;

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
    invoke-static {v2, p1, v3, v0}, Lcom/google/crypto/tink/shaded/protobuf/h2;->l(Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;Lcom/google/crypto/tink/shaded/protobuf/h2$b;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 84
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/u$h;->a()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 87
    move-result-object v0

    .line 88
    invoke-virtual {p6, p5, p2, v0}, Lcom/google/crypto/tink/shaded/protobuf/n4;->d(Ljava/lang/Object;ILcom/google/crypto/tink/shaded/protobuf/u;)V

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

.method private q0(II)I
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x0
        }
        names = {
            "number",
            "min"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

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
    iget-object v3, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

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

.method private static r(Ljava/lang/Object;J)F
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "message",
            "offset"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;J)F"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->H(Ljava/lang/Object;J)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static r0(Lcom/google/crypto/tink/shaded/protobuf/z0;[II[Ljava/lang/Object;)V
    .locals 8
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "fi",
            "buffer",
            "bufferIndex",
            "objects"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z0;->s()Lcom/google/crypto/tink/shaded/protobuf/c3;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z0;->w()Lcom/google/crypto/tink/shaded/protobuf/f1;

    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v2}, Lcom/google/crypto/tink/shaded/protobuf/f1;->id()I

    .line 15
    move-result v2

    .line 16
    add-int/lit8 v2, v2, 0x33

    .line 18
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/c3;->c()Ljava/lang/reflect/Field;

    .line 21
    move-result-object v3

    .line 22
    invoke-static {v3}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Z(Ljava/lang/reflect/Field;)J

    .line 25
    move-result-wide v3

    .line 26
    long-to-int v3, v3

    .line 27
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/c3;->a()Ljava/lang/reflect/Field;

    .line 30
    move-result-object v0

    .line 31
    invoke-static {v0}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Z(Ljava/lang/reflect/Field;)J

    .line 34
    move-result-wide v4

    .line 35
    :goto_0
    long-to-int v0, v4

    .line 36
    move v4, v1

    .line 37
    goto :goto_2

    .line 38
    :cond_0
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z0;->w()Lcom/google/crypto/tink/shaded/protobuf/f1;

    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z0;->n()Ljava/lang/reflect/Field;

    .line 45
    move-result-object v2

    .line 46
    invoke-static {v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Z(Ljava/lang/reflect/Field;)J

    .line 49
    move-result-wide v2

    .line 50
    long-to-int v3, v2

    .line 51
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/f1;->id()I

    .line 54
    move-result v2

    .line 55
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/f1;->e()Z

    .line 58
    move-result v4

    .line 59
    if-nez v4, :cond_2

    .line 61
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/f1;->f()Z

    .line 64
    move-result v0

    .line 65
    if-nez v0, :cond_2

    .line 67
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z0;->u()Ljava/lang/reflect/Field;

    .line 70
    move-result-object v0

    .line 71
    if-nez v0, :cond_1

    .line 73
    const v0, 0xfffff

    .line 76
    goto :goto_1

    .line 77
    :cond_1
    invoke-static {v0}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Z(Ljava/lang/reflect/Field;)J

    .line 80
    move-result-wide v4

    .line 81
    long-to-int v0, v4

    .line 82
    :goto_1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z0;->v()I

    .line 85
    move-result v4

    .line 86
    invoke-static {v4}, Ljava/lang/Integer;->numberOfTrailingZeros(I)I

    .line 89
    move-result v4

    .line 90
    goto :goto_2

    .line 91
    :cond_2
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z0;->l()Ljava/lang/reflect/Field;

    .line 94
    move-result-object v0

    .line 95
    if-nez v0, :cond_3

    .line 97
    move v0, v1

    .line 98
    move v4, v0

    .line 99
    goto :goto_2

    .line 100
    :cond_3
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z0;->l()Ljava/lang/reflect/Field;

    .line 103
    move-result-object v0

    .line 104
    invoke-static {v0}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Z(Ljava/lang/reflect/Field;)J

    .line 107
    move-result-wide v4

    .line 108
    goto :goto_0

    .line 109
    :goto_2
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z0;->o()I

    .line 112
    move-result v5

    .line 113
    aput v5, p1, p2

    .line 115
    add-int/lit8 v5, p2, 0x1

    .line 117
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z0;->x()Z

    .line 120
    move-result v6

    .line 121
    if-eqz v6, :cond_4

    .line 123
    const/high16 v6, 0x20000000

    .line 125
    goto :goto_3

    .line 126
    :cond_4
    move v6, v1

    .line 127
    :goto_3
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z0;->z()Z

    .line 130
    move-result v7

    .line 131
    if-eqz v7, :cond_5

    .line 133
    const/high16 v1, 0x10000000

    .line 135
    :cond_5
    or-int/2addr v1, v6

    .line 136
    shl-int/lit8 v2, v2, 0x14

    .line 138
    or-int/2addr v1, v2

    .line 139
    or-int/2addr v1, v3

    .line 140
    aput v1, p1, v5

    .line 142
    add-int/lit8 v1, p2, 0x2

    .line 144
    shl-int/lit8 v2, v4, 0x14

    .line 146
    or-int/2addr v0, v2

    .line 147
    aput v0, p1, v1

    .line 149
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z0;->r()Ljava/lang/Class;

    .line 152
    move-result-object p1

    .line 153
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z0;->q()Ljava/lang/Object;

    .line 156
    move-result-object v0

    .line 157
    const/4 v1, 0x3

    .line 158
    const/4 v2, 0x2

    .line 159
    const/4 v3, 0x1

    .line 160
    if-eqz v0, :cond_7

    .line 162
    div-int/2addr p2, v1

    .line 163
    mul-int/2addr p2, v2

    .line 164
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z0;->q()Ljava/lang/Object;

    .line 167
    move-result-object v0

    .line 168
    aput-object v0, p3, p2

    .line 170
    if-eqz p1, :cond_6

    .line 172
    add-int/2addr p2, v3

    .line 173
    aput-object p1, p3, p2

    .line 175
    return-void

    .line 176
    :cond_6
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z0;->m()Lcom/google/crypto/tink/shaded/protobuf/r1$e;

    .line 179
    move-result-object p1

    .line 180
    if-eqz p1, :cond_9

    .line 182
    add-int/2addr p2, v3

    .line 183
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z0;->m()Lcom/google/crypto/tink/shaded/protobuf/r1$e;

    .line 186
    move-result-object p0

    .line 187
    aput-object p0, p3, p2

    .line 189
    return-void

    .line 190
    :cond_7
    if-eqz p1, :cond_8

    .line 192
    invoke-static {p2, v1, v2, v3}, Landroidx/datastore/preferences/protobuf/n2;->a(IIII)I

    .line 195
    move-result p0

    .line 196
    aput-object p1, p3, p0

    .line 198
    return-void

    .line 199
    :cond_8
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z0;->m()Lcom/google/crypto/tink/shaded/protobuf/r1$e;

    .line 202
    move-result-object p1

    .line 203
    if-eqz p1, :cond_9

    .line 205
    invoke-static {p2, v1, v2, v3}, Landroidx/datastore/preferences/protobuf/n2;->a(IIII)I

    .line 208
    move-result p1

    .line 209
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z0;->m()Lcom/google/crypto/tink/shaded/protobuf/r1$e;

    .line 212
    move-result-object p0

    .line 213
    aput-object p0, p3, p1

    .line 215
    :cond_9
    return-void
.end method

.method private s(I)Lcom/google/crypto/tink/shaded/protobuf/r1$e;
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "pos"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->b:[Ljava/lang/Object;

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
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/r1$e;

    .line 14
    return-object p1
.end method

.method private s0(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "message",
            "pos",
            "field"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;I",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->G:Lsun/misc/Unsafe;

    .line 3
    invoke-direct {p0, p2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->v0(I)I

    .line 6
    move-result v1

    .line 7
    const v2, 0xfffff

    .line 10
    and-int/2addr v1, v2

    .line 11
    int-to-long v1, v1

    .line 12
    invoke-virtual {v0, p1, v1, v2, p3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 15
    invoke-direct {p0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->o0(Ljava/lang/Object;I)V

    .line 18
    return-void
.end method

.method private t(I)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "pos"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->b:[Ljava/lang/Object;

    .line 3
    div-int/lit8 p1, p1, 0x3

    .line 5
    mul-int/lit8 p1, p1, 0x2

    .line 7
    aget-object p1, v0, p1

    .line 9
    return-object p1
.end method

.method private t0(Ljava/lang/Object;IILjava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "message",
            "fieldNumber",
            "pos",
            "field"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;II",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->G:Lsun/misc/Unsafe;

    .line 3
    invoke-direct {p0, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->v0(I)I

    .line 6
    move-result v1

    .line 7
    const v2, 0xfffff

    .line 10
    and-int/2addr v1, v2

    .line 11
    int-to-long v1, v1

    .line 12
    invoke-virtual {v0, p1, v1, v2, p4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 15
    invoke-direct {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->p0(Ljava/lang/Object;II)V

    .line 18
    return-void
.end method

.method private u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "pos"
        }
    .end annotation

    .prologue
    .line 1
    div-int/lit8 p1, p1, 0x3

    .line 3
    mul-int/lit8 p1, p1, 0x2

    .line 5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->b:[Ljava/lang/Object;

    .line 7
    aget-object v0, v0, p1

    .line 9
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    return-object v0

    .line 14
    :cond_0
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/i3;->a()Lcom/google/crypto/tink/shaded/protobuf/i3;

    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->b:[Ljava/lang/Object;

    .line 20
    add-int/lit8 v2, p1, 0x1

    .line 22
    aget-object v1, v1, v2

    .line 24
    check-cast v1, Ljava/lang/Class;

    .line 26
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/i3;->i(Ljava/lang/Class;)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 29
    move-result-object v0

    .line 30
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->b:[Ljava/lang/Object;

    .line 32
    aput-object v0, v1, p1

    .line 34
    return-object v0
.end method

.method private static u0(I)I
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "value"
        }
    .end annotation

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

.method static v(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/o4;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "message"
        }
    .end annotation

    .prologue
    .line 1
    check-cast p0, Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 3
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/k1;->unknownFields:Lcom/google/crypto/tink/shaded/protobuf/o4;

    .line 5
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/o4;->c()Lcom/google/crypto/tink/shaded/protobuf/o4;

    .line 8
    move-result-object v1

    .line 9
    if-ne v0, v1, :cond_0

    .line 11
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/o4;->o()Lcom/google/crypto/tink/shaded/protobuf/o4;

    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/k1;->unknownFields:Lcom/google/crypto/tink/shaded/protobuf/o4;

    .line 17
    :cond_0
    return-object v0
.end method

.method private v0(I)I
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "pos"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 3
    add-int/lit8 p1, p1, 0x1

    .line 5
    aget p1, v0, p1

    .line 7
    return p1
.end method

.method private w0(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/y4;)V
    .locals 18
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "message",
            "writer"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/google/crypto/tink/shaded/protobuf/y4;",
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
    move-object/from16 v6, p2

    .line 7
    iget-boolean v2, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->f:Z

    .line 9
    if-eqz v2, :cond_0

    .line 11
    iget-object v2, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->p:Lcom/google/crypto/tink/shaded/protobuf/v0;

    .line 13
    invoke-virtual {v2, v1}, Lcom/google/crypto/tink/shaded/protobuf/v0;->c(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v2}, Lcom/google/crypto/tink/shaded/protobuf/e1;->C()Z

    .line 20
    move-result v3

    .line 21
    if-nez v3, :cond_0

    .line 23
    invoke-virtual {v2}, Lcom/google/crypto/tink/shaded/protobuf/e1;->I()Ljava/util/Iterator;

    .line 26
    move-result-object v2

    .line 27
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    move-result-object v3

    .line 31
    check-cast v3, Ljava/util/Map$Entry;

    .line 33
    move-object v8, v2

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v3, 0x0

    .line 36
    const/4 v8, 0x0

    .line 37
    :goto_0
    iget-object v2, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 39
    array-length v9, v2

    .line 40
    sget-object v10, Lcom/google/crypto/tink/shaded/protobuf/r2;->G:Lsun/misc/Unsafe;

    .line 42
    const v11, 0xfffff

    .line 45
    move v4, v11

    .line 46
    const/4 v2, 0x0

    .line 47
    const/4 v5, 0x0

    .line 48
    :goto_1
    if-ge v2, v9, :cond_9

    .line 50
    invoke-direct {v0, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->v0(I)I

    .line 53
    move-result v13

    .line 54
    iget-object v14, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 56
    aget v14, v14, v2

    .line 58
    invoke-static {v13}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u0(I)I

    .line 61
    move-result v15

    .line 62
    const/16 v7, 0x11

    .line 64
    if-gt v15, v7, :cond_3

    .line 66
    iget-object v7, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 68
    add-int/lit8 v16, v2, 0x2

    .line 70
    aget v7, v7, v16

    .line 72
    const/16 v16, 0x1

    .line 74
    and-int v12, v7, v11

    .line 76
    if-eq v12, v4, :cond_2

    .line 78
    if-ne v12, v11, :cond_1

    .line 80
    const/4 v5, 0x0

    .line 81
    goto :goto_2

    .line 82
    :cond_1
    int-to-long v4, v12

    .line 83
    invoke-virtual {v10, v1, v4, v5}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 86
    move-result v4

    .line 87
    move v5, v4

    .line 88
    :goto_2
    move v4, v12

    .line 89
    :cond_2
    ushr-int/lit8 v7, v7, 0x14

    .line 91
    shl-int v7, v16, v7

    .line 93
    move/from16 v17, v7

    .line 95
    move-object v7, v3

    .line 96
    move v3, v4

    .line 97
    move v4, v5

    .line 98
    move/from16 v5, v17

    .line 100
    goto :goto_3

    .line 101
    :cond_3
    const/16 v16, 0x1

    .line 103
    move-object v7, v3

    .line 104
    move v3, v4

    .line 105
    move v4, v5

    .line 106
    const/4 v5, 0x0

    .line 107
    :goto_3
    if-eqz v7, :cond_5

    .line 109
    iget-object v12, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->p:Lcom/google/crypto/tink/shaded/protobuf/v0;

    .line 111
    invoke-virtual {v12, v7}, Lcom/google/crypto/tink/shaded/protobuf/v0;->a(Ljava/util/Map$Entry;)I

    .line 114
    move-result v12

    .line 115
    if-gt v12, v14, :cond_5

    .line 117
    iget-object v12, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->p:Lcom/google/crypto/tink/shaded/protobuf/v0;

    .line 119
    invoke-virtual {v12, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/v0;->j(Lcom/google/crypto/tink/shaded/protobuf/y4;Ljava/util/Map$Entry;)V

    .line 122
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 125
    move-result v7

    .line 126
    if-eqz v7, :cond_4

    .line 128
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 131
    move-result-object v7

    .line 132
    check-cast v7, Ljava/util/Map$Entry;

    .line 134
    goto :goto_3

    .line 135
    :cond_4
    const/4 v7, 0x0

    .line 136
    goto :goto_3

    .line 137
    :cond_5
    and-int v12, v13, v11

    .line 139
    int-to-long v12, v12

    .line 140
    packed-switch v15, :pswitch_data_0

    .line 143
    :cond_6
    :goto_4
    const/4 v15, 0x0

    .line 144
    goto/16 :goto_7

    .line 146
    :pswitch_0
    invoke-direct {v0, v1, v14, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 149
    move-result v5

    .line 150
    if-eqz v5, :cond_6

    .line 152
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 155
    move-result-object v5

    .line 156
    invoke-direct {v0, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 159
    move-result-object v12

    .line 160
    invoke-interface {v6, v14, v5, v12}, Lcom/google/crypto/tink/shaded/protobuf/y4;->O(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;)V

    .line 163
    goto :goto_4

    .line 164
    :pswitch_1
    invoke-direct {v0, v1, v14, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 167
    move-result v5

    .line 168
    if-eqz v5, :cond_6

    .line 170
    invoke-static {v1, v12, v13}, Lcom/google/crypto/tink/shaded/protobuf/r2;->b0(Ljava/lang/Object;J)J

    .line 173
    move-result-wide v12

    .line 174
    invoke-interface {v6, v14, v12, v13}, Lcom/google/crypto/tink/shaded/protobuf/y4;->k(IJ)V

    .line 177
    goto :goto_4

    .line 178
    :pswitch_2
    invoke-direct {v0, v1, v14, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 181
    move-result v5

    .line 182
    if-eqz v5, :cond_6

    .line 184
    invoke-static {v1, v12, v13}, Lcom/google/crypto/tink/shaded/protobuf/r2;->a0(Ljava/lang/Object;J)I

    .line 187
    move-result v5

    .line 188
    invoke-interface {v6, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/y4;->M(II)V

    .line 191
    goto :goto_4

    .line 192
    :pswitch_3
    invoke-direct {v0, v1, v14, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 195
    move-result v5

    .line 196
    if-eqz v5, :cond_6

    .line 198
    invoke-static {v1, v12, v13}, Lcom/google/crypto/tink/shaded/protobuf/r2;->b0(Ljava/lang/Object;J)J

    .line 201
    move-result-wide v12

    .line 202
    invoke-interface {v6, v14, v12, v13}, Lcom/google/crypto/tink/shaded/protobuf/y4;->y(IJ)V

    .line 205
    goto :goto_4

    .line 206
    :pswitch_4
    invoke-direct {v0, v1, v14, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 209
    move-result v5

    .line 210
    if-eqz v5, :cond_6

    .line 212
    invoke-static {v1, v12, v13}, Lcom/google/crypto/tink/shaded/protobuf/r2;->a0(Ljava/lang/Object;J)I

    .line 215
    move-result v5

    .line 216
    invoke-interface {v6, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/y4;->q(II)V

    .line 219
    goto :goto_4

    .line 220
    :pswitch_5
    invoke-direct {v0, v1, v14, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 223
    move-result v5

    .line 224
    if-eqz v5, :cond_6

    .line 226
    invoke-static {v1, v12, v13}, Lcom/google/crypto/tink/shaded/protobuf/r2;->a0(Ljava/lang/Object;J)I

    .line 229
    move-result v5

    .line 230
    invoke-interface {v6, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/y4;->K(II)V

    .line 233
    goto :goto_4

    .line 234
    :pswitch_6
    invoke-direct {v0, v1, v14, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 237
    move-result v5

    .line 238
    if-eqz v5, :cond_6

    .line 240
    invoke-static {v1, v12, v13}, Lcom/google/crypto/tink/shaded/protobuf/r2;->a0(Ljava/lang/Object;J)I

    .line 243
    move-result v5

    .line 244
    invoke-interface {v6, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/y4;->l(II)V

    .line 247
    goto :goto_4

    .line 248
    :pswitch_7
    invoke-direct {v0, v1, v14, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 251
    move-result v5

    .line 252
    if-eqz v5, :cond_6

    .line 254
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 257
    move-result-object v5

    .line 258
    check-cast v5, Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 260
    invoke-interface {v6, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/y4;->S(ILcom/google/crypto/tink/shaded/protobuf/u;)V

    .line 263
    goto :goto_4

    .line 264
    :pswitch_8
    invoke-direct {v0, v1, v14, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 267
    move-result v5

    .line 268
    if-eqz v5, :cond_6

    .line 270
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 273
    move-result-object v5

    .line 274
    invoke-direct {v0, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 277
    move-result-object v12

    .line 278
    invoke-interface {v6, v14, v5, v12}, Lcom/google/crypto/tink/shaded/protobuf/y4;->Q(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;)V

    .line 281
    goto/16 :goto_4

    .line 283
    :pswitch_9
    invoke-direct {v0, v1, v14, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 286
    move-result v5

    .line 287
    if-eqz v5, :cond_6

    .line 289
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 292
    move-result-object v5

    .line 293
    invoke-direct {v0, v14, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->z0(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/y4;)V

    .line 296
    goto/16 :goto_4

    .line 298
    :pswitch_a
    invoke-direct {v0, v1, v14, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 301
    move-result v5

    .line 302
    if-eqz v5, :cond_6

    .line 304
    invoke-static {v1, v12, v13}, Lcom/google/crypto/tink/shaded/protobuf/r2;->X(Ljava/lang/Object;J)Z

    .line 307
    move-result v5

    .line 308
    invoke-interface {v6, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/y4;->p(IZ)V

    .line 311
    goto/16 :goto_4

    .line 313
    :pswitch_b
    invoke-direct {v0, v1, v14, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 316
    move-result v5

    .line 317
    if-eqz v5, :cond_6

    .line 319
    invoke-static {v1, v12, v13}, Lcom/google/crypto/tink/shaded/protobuf/r2;->a0(Ljava/lang/Object;J)I

    .line 322
    move-result v5

    .line 323
    invoke-interface {v6, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/y4;->c(II)V

    .line 326
    goto/16 :goto_4

    .line 328
    :pswitch_c
    invoke-direct {v0, v1, v14, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 331
    move-result v5

    .line 332
    if-eqz v5, :cond_6

    .line 334
    invoke-static {v1, v12, v13}, Lcom/google/crypto/tink/shaded/protobuf/r2;->b0(Ljava/lang/Object;J)J

    .line 337
    move-result-wide v12

    .line 338
    invoke-interface {v6, v14, v12, v13}, Lcom/google/crypto/tink/shaded/protobuf/y4;->n(IJ)V

    .line 341
    goto/16 :goto_4

    .line 343
    :pswitch_d
    invoke-direct {v0, v1, v14, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 346
    move-result v5

    .line 347
    if-eqz v5, :cond_6

    .line 349
    invoke-static {v1, v12, v13}, Lcom/google/crypto/tink/shaded/protobuf/r2;->a0(Ljava/lang/Object;J)I

    .line 352
    move-result v5

    .line 353
    invoke-interface {v6, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/y4;->h(II)V

    .line 356
    goto/16 :goto_4

    .line 358
    :pswitch_e
    invoke-direct {v0, v1, v14, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 361
    move-result v5

    .line 362
    if-eqz v5, :cond_6

    .line 364
    invoke-static {v1, v12, v13}, Lcom/google/crypto/tink/shaded/protobuf/r2;->b0(Ljava/lang/Object;J)J

    .line 367
    move-result-wide v12

    .line 368
    invoke-interface {v6, v14, v12, v13}, Lcom/google/crypto/tink/shaded/protobuf/y4;->f(IJ)V

    .line 371
    goto/16 :goto_4

    .line 373
    :pswitch_f
    invoke-direct {v0, v1, v14, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 376
    move-result v5

    .line 377
    if-eqz v5, :cond_6

    .line 379
    invoke-static {v1, v12, v13}, Lcom/google/crypto/tink/shaded/protobuf/r2;->b0(Ljava/lang/Object;J)J

    .line 382
    move-result-wide v12

    .line 383
    invoke-interface {v6, v14, v12, v13}, Lcom/google/crypto/tink/shaded/protobuf/y4;->F(IJ)V

    .line 386
    goto/16 :goto_4

    .line 388
    :pswitch_10
    invoke-direct {v0, v1, v14, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 391
    move-result v5

    .line 392
    if-eqz v5, :cond_6

    .line 394
    invoke-static {v1, v12, v13}, Lcom/google/crypto/tink/shaded/protobuf/r2;->Z(Ljava/lang/Object;J)F

    .line 397
    move-result v5

    .line 398
    invoke-interface {v6, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/y4;->J(IF)V

    .line 401
    goto/16 :goto_4

    .line 403
    :pswitch_11
    invoke-direct {v0, v1, v14, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 406
    move-result v5

    .line 407
    if-eqz v5, :cond_6

    .line 409
    invoke-static {v1, v12, v13}, Lcom/google/crypto/tink/shaded/protobuf/r2;->Y(Ljava/lang/Object;J)D

    .line 412
    move-result-wide v12

    .line 413
    invoke-interface {v6, v14, v12, v13}, Lcom/google/crypto/tink/shaded/protobuf/y4;->B(ID)V

    .line 416
    goto/16 :goto_4

    .line 418
    :pswitch_12
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 421
    move-result-object v5

    .line 422
    invoke-direct {v0, v6, v14, v5, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->y0(Lcom/google/crypto/tink/shaded/protobuf/y4;ILjava/lang/Object;I)V

    .line 425
    goto/16 :goto_4

    .line 427
    :pswitch_13
    iget-object v5, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 429
    aget v5, v5, v2

    .line 431
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 434
    move-result-object v12

    .line 435
    check-cast v12, Ljava/util/List;

    .line 437
    invoke-direct {v0, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 440
    move-result-object v13

    .line 441
    invoke-static {v5, v12, v6, v13}, Lcom/google/crypto/tink/shaded/protobuf/q3;->h0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Lcom/google/crypto/tink/shaded/protobuf/o3;)V

    .line 444
    goto/16 :goto_4

    .line 446
    :pswitch_14
    iget-object v5, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 448
    aget v5, v5, v2

    .line 450
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 453
    move-result-object v12

    .line 454
    check-cast v12, Ljava/util/List;

    .line 456
    move/from16 v14, v16

    .line 458
    invoke-static {v5, v12, v6, v14}, Lcom/google/crypto/tink/shaded/protobuf/q3;->x0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 461
    goto/16 :goto_4

    .line 463
    :pswitch_15
    move/from16 v14, v16

    .line 465
    iget-object v5, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 467
    aget v5, v5, v2

    .line 469
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 472
    move-result-object v12

    .line 473
    check-cast v12, Ljava/util/List;

    .line 475
    invoke-static {v5, v12, v6, v14}, Lcom/google/crypto/tink/shaded/protobuf/q3;->v0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 478
    goto/16 :goto_4

    .line 480
    :pswitch_16
    move/from16 v14, v16

    .line 482
    iget-object v5, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 484
    aget v5, v5, v2

    .line 486
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 489
    move-result-object v12

    .line 490
    check-cast v12, Ljava/util/List;

    .line 492
    invoke-static {v5, v12, v6, v14}, Lcom/google/crypto/tink/shaded/protobuf/q3;->t0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 495
    goto/16 :goto_4

    .line 497
    :pswitch_17
    move/from16 v14, v16

    .line 499
    iget-object v5, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 501
    aget v5, v5, v2

    .line 503
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 506
    move-result-object v12

    .line 507
    check-cast v12, Ljava/util/List;

    .line 509
    invoke-static {v5, v12, v6, v14}, Lcom/google/crypto/tink/shaded/protobuf/q3;->r0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 512
    goto/16 :goto_4

    .line 514
    :pswitch_18
    move/from16 v14, v16

    .line 516
    iget-object v5, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 518
    aget v5, v5, v2

    .line 520
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 523
    move-result-object v12

    .line 524
    check-cast v12, Ljava/util/List;

    .line 526
    invoke-static {v5, v12, v6, v14}, Lcom/google/crypto/tink/shaded/protobuf/q3;->Z(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 529
    goto/16 :goto_4

    .line 531
    :pswitch_19
    move/from16 v14, v16

    .line 533
    iget-object v5, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 535
    aget v5, v5, v2

    .line 537
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 540
    move-result-object v12

    .line 541
    check-cast v12, Ljava/util/List;

    .line 543
    invoke-static {v5, v12, v6, v14}, Lcom/google/crypto/tink/shaded/protobuf/q3;->C0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 546
    goto/16 :goto_4

    .line 548
    :pswitch_1a
    move/from16 v14, v16

    .line 550
    iget-object v5, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 552
    aget v5, v5, v2

    .line 554
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 557
    move-result-object v12

    .line 558
    check-cast v12, Ljava/util/List;

    .line 560
    invoke-static {v5, v12, v6, v14}, Lcom/google/crypto/tink/shaded/protobuf/q3;->T(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 563
    goto/16 :goto_4

    .line 565
    :pswitch_1b
    move/from16 v14, v16

    .line 567
    iget-object v5, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 569
    aget v5, v5, v2

    .line 571
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 574
    move-result-object v12

    .line 575
    check-cast v12, Ljava/util/List;

    .line 577
    invoke-static {v5, v12, v6, v14}, Lcom/google/crypto/tink/shaded/protobuf/q3;->b0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 580
    goto/16 :goto_4

    .line 582
    :pswitch_1c
    move/from16 v14, v16

    .line 584
    iget-object v5, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 586
    aget v5, v5, v2

    .line 588
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 591
    move-result-object v12

    .line 592
    check-cast v12, Ljava/util/List;

    .line 594
    invoke-static {v5, v12, v6, v14}, Lcom/google/crypto/tink/shaded/protobuf/q3;->d0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 597
    goto/16 :goto_4

    .line 599
    :pswitch_1d
    move/from16 v14, v16

    .line 601
    iget-object v5, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 603
    aget v5, v5, v2

    .line 605
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 608
    move-result-object v12

    .line 609
    check-cast v12, Ljava/util/List;

    .line 611
    invoke-static {v5, v12, v6, v14}, Lcom/google/crypto/tink/shaded/protobuf/q3;->j0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 614
    goto/16 :goto_4

    .line 616
    :pswitch_1e
    move/from16 v14, v16

    .line 618
    iget-object v5, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 620
    aget v5, v5, v2

    .line 622
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 625
    move-result-object v12

    .line 626
    check-cast v12, Ljava/util/List;

    .line 628
    invoke-static {v5, v12, v6, v14}, Lcom/google/crypto/tink/shaded/protobuf/q3;->E0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 631
    goto/16 :goto_4

    .line 633
    :pswitch_1f
    move/from16 v14, v16

    .line 635
    iget-object v5, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 637
    aget v5, v5, v2

    .line 639
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 642
    move-result-object v12

    .line 643
    check-cast v12, Ljava/util/List;

    .line 645
    invoke-static {v5, v12, v6, v14}, Lcom/google/crypto/tink/shaded/protobuf/q3;->l0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 648
    goto/16 :goto_4

    .line 650
    :pswitch_20
    move/from16 v14, v16

    .line 652
    iget-object v5, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 654
    aget v5, v5, v2

    .line 656
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 659
    move-result-object v12

    .line 660
    check-cast v12, Ljava/util/List;

    .line 662
    invoke-static {v5, v12, v6, v14}, Lcom/google/crypto/tink/shaded/protobuf/q3;->f0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 665
    goto/16 :goto_4

    .line 667
    :pswitch_21
    move/from16 v14, v16

    .line 669
    iget-object v5, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 671
    aget v5, v5, v2

    .line 673
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 676
    move-result-object v12

    .line 677
    check-cast v12, Ljava/util/List;

    .line 679
    invoke-static {v5, v12, v6, v14}, Lcom/google/crypto/tink/shaded/protobuf/q3;->X(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 682
    goto/16 :goto_4

    .line 684
    :pswitch_22
    iget-object v5, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 686
    aget v5, v5, v2

    .line 688
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 691
    move-result-object v12

    .line 692
    check-cast v12, Ljava/util/List;

    .line 694
    const/4 v14, 0x0

    .line 695
    invoke-static {v5, v12, v6, v14}, Lcom/google/crypto/tink/shaded/protobuf/q3;->x0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 698
    :goto_5
    move v15, v14

    .line 699
    goto/16 :goto_7

    .line 701
    :pswitch_23
    const/4 v14, 0x0

    .line 702
    iget-object v5, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 704
    aget v5, v5, v2

    .line 706
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 709
    move-result-object v12

    .line 710
    check-cast v12, Ljava/util/List;

    .line 712
    invoke-static {v5, v12, v6, v14}, Lcom/google/crypto/tink/shaded/protobuf/q3;->v0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 715
    goto :goto_5

    .line 716
    :pswitch_24
    const/4 v14, 0x0

    .line 717
    iget-object v5, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 719
    aget v5, v5, v2

    .line 721
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 724
    move-result-object v12

    .line 725
    check-cast v12, Ljava/util/List;

    .line 727
    invoke-static {v5, v12, v6, v14}, Lcom/google/crypto/tink/shaded/protobuf/q3;->t0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 730
    goto :goto_5

    .line 731
    :pswitch_25
    const/4 v14, 0x0

    .line 732
    iget-object v5, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 734
    aget v5, v5, v2

    .line 736
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 739
    move-result-object v12

    .line 740
    check-cast v12, Ljava/util/List;

    .line 742
    invoke-static {v5, v12, v6, v14}, Lcom/google/crypto/tink/shaded/protobuf/q3;->r0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 745
    goto :goto_5

    .line 746
    :pswitch_26
    const/4 v14, 0x0

    .line 747
    iget-object v5, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 749
    aget v5, v5, v2

    .line 751
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 754
    move-result-object v12

    .line 755
    check-cast v12, Ljava/util/List;

    .line 757
    invoke-static {v5, v12, v6, v14}, Lcom/google/crypto/tink/shaded/protobuf/q3;->Z(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 760
    goto :goto_5

    .line 761
    :pswitch_27
    const/4 v14, 0x0

    .line 762
    iget-object v5, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 764
    aget v5, v5, v2

    .line 766
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 769
    move-result-object v12

    .line 770
    check-cast v12, Ljava/util/List;

    .line 772
    invoke-static {v5, v12, v6, v14}, Lcom/google/crypto/tink/shaded/protobuf/q3;->C0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 775
    goto :goto_5

    .line 776
    :pswitch_28
    iget-object v5, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 778
    aget v5, v5, v2

    .line 780
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 783
    move-result-object v12

    .line 784
    check-cast v12, Ljava/util/List;

    .line 786
    invoke-static {v5, v12, v6}, Lcom/google/crypto/tink/shaded/protobuf/q3;->V(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;)V

    .line 789
    goto/16 :goto_4

    .line 791
    :pswitch_29
    iget-object v5, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 793
    aget v5, v5, v2

    .line 795
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 798
    move-result-object v12

    .line 799
    check-cast v12, Ljava/util/List;

    .line 801
    invoke-direct {v0, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 804
    move-result-object v13

    .line 805
    invoke-static {v5, v12, v6, v13}, Lcom/google/crypto/tink/shaded/protobuf/q3;->p0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Lcom/google/crypto/tink/shaded/protobuf/o3;)V

    .line 808
    goto/16 :goto_4

    .line 810
    :pswitch_2a
    iget-object v5, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 812
    aget v5, v5, v2

    .line 814
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 817
    move-result-object v12

    .line 818
    check-cast v12, Ljava/util/List;

    .line 820
    invoke-static {v5, v12, v6}, Lcom/google/crypto/tink/shaded/protobuf/q3;->A0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;)V

    .line 823
    goto/16 :goto_4

    .line 825
    :pswitch_2b
    iget-object v5, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 827
    aget v5, v5, v2

    .line 829
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 832
    move-result-object v12

    .line 833
    check-cast v12, Ljava/util/List;

    .line 835
    const/4 v15, 0x0

    .line 836
    invoke-static {v5, v12, v6, v15}, Lcom/google/crypto/tink/shaded/protobuf/q3;->T(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 839
    goto/16 :goto_7

    .line 841
    :pswitch_2c
    const/4 v15, 0x0

    .line 842
    iget-object v5, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 844
    aget v5, v5, v2

    .line 846
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 849
    move-result-object v12

    .line 850
    check-cast v12, Ljava/util/List;

    .line 852
    invoke-static {v5, v12, v6, v15}, Lcom/google/crypto/tink/shaded/protobuf/q3;->b0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 855
    goto/16 :goto_7

    .line 857
    :pswitch_2d
    const/4 v15, 0x0

    .line 858
    iget-object v5, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 860
    aget v5, v5, v2

    .line 862
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 865
    move-result-object v12

    .line 866
    check-cast v12, Ljava/util/List;

    .line 868
    invoke-static {v5, v12, v6, v15}, Lcom/google/crypto/tink/shaded/protobuf/q3;->d0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 871
    goto/16 :goto_7

    .line 873
    :pswitch_2e
    const/4 v15, 0x0

    .line 874
    iget-object v5, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 876
    aget v5, v5, v2

    .line 878
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 881
    move-result-object v12

    .line 882
    check-cast v12, Ljava/util/List;

    .line 884
    invoke-static {v5, v12, v6, v15}, Lcom/google/crypto/tink/shaded/protobuf/q3;->j0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 887
    goto/16 :goto_7

    .line 889
    :pswitch_2f
    const/4 v15, 0x0

    .line 890
    iget-object v5, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 892
    aget v5, v5, v2

    .line 894
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 897
    move-result-object v12

    .line 898
    check-cast v12, Ljava/util/List;

    .line 900
    invoke-static {v5, v12, v6, v15}, Lcom/google/crypto/tink/shaded/protobuf/q3;->E0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 903
    goto/16 :goto_7

    .line 905
    :pswitch_30
    const/4 v15, 0x0

    .line 906
    iget-object v5, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 908
    aget v5, v5, v2

    .line 910
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 913
    move-result-object v12

    .line 914
    check-cast v12, Ljava/util/List;

    .line 916
    invoke-static {v5, v12, v6, v15}, Lcom/google/crypto/tink/shaded/protobuf/q3;->l0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 919
    goto/16 :goto_7

    .line 921
    :pswitch_31
    const/4 v15, 0x0

    .line 922
    iget-object v5, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 924
    aget v5, v5, v2

    .line 926
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 929
    move-result-object v12

    .line 930
    check-cast v12, Ljava/util/List;

    .line 932
    invoke-static {v5, v12, v6, v15}, Lcom/google/crypto/tink/shaded/protobuf/q3;->f0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 935
    goto/16 :goto_7

    .line 937
    :pswitch_32
    const/4 v15, 0x0

    .line 938
    iget-object v5, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 940
    aget v5, v5, v2

    .line 942
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 945
    move-result-object v12

    .line 946
    check-cast v12, Ljava/util/List;

    .line 948
    invoke-static {v5, v12, v6, v15}, Lcom/google/crypto/tink/shaded/protobuf/q3;->X(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 951
    goto/16 :goto_7

    .line 953
    :pswitch_33
    const/4 v15, 0x0

    .line 954
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    .line 957
    move-result v5

    .line 958
    if-eqz v5, :cond_8

    .line 960
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 963
    move-result-object v5

    .line 964
    invoke-direct {v0, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 967
    move-result-object v12

    .line 968
    invoke-interface {v6, v14, v5, v12}, Lcom/google/crypto/tink/shaded/protobuf/y4;->O(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;)V

    .line 971
    goto/16 :goto_7

    .line 973
    :pswitch_34
    const/4 v15, 0x0

    .line 974
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    .line 977
    move-result v5

    .line 978
    if-eqz v5, :cond_7

    .line 980
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 983
    move-result-wide v12

    .line 984
    invoke-interface {v6, v14, v12, v13}, Lcom/google/crypto/tink/shaded/protobuf/y4;->k(IJ)V

    .line 987
    :cond_7
    :goto_6
    move-object/from16 v0, p0

    .line 989
    goto/16 :goto_7

    .line 991
    :pswitch_35
    const/4 v15, 0x0

    .line 992
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    .line 995
    move-result v5

    .line 996
    if-eqz v5, :cond_7

    .line 998
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1001
    move-result v0

    .line 1002
    invoke-interface {v6, v14, v0}, Lcom/google/crypto/tink/shaded/protobuf/y4;->M(II)V

    .line 1005
    goto :goto_6

    .line 1006
    :pswitch_36
    const/4 v15, 0x0

    .line 1007
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    .line 1010
    move-result v5

    .line 1011
    if-eqz v5, :cond_7

    .line 1013
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1016
    move-result-wide v12

    .line 1017
    invoke-interface {v6, v14, v12, v13}, Lcom/google/crypto/tink/shaded/protobuf/y4;->y(IJ)V

    .line 1020
    goto :goto_6

    .line 1021
    :pswitch_37
    const/4 v15, 0x0

    .line 1022
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    .line 1025
    move-result v5

    .line 1026
    if-eqz v5, :cond_7

    .line 1028
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1031
    move-result v0

    .line 1032
    invoke-interface {v6, v14, v0}, Lcom/google/crypto/tink/shaded/protobuf/y4;->q(II)V

    .line 1035
    goto :goto_6

    .line 1036
    :pswitch_38
    const/4 v15, 0x0

    .line 1037
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    .line 1040
    move-result v5

    .line 1041
    if-eqz v5, :cond_7

    .line 1043
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1046
    move-result v0

    .line 1047
    invoke-interface {v6, v14, v0}, Lcom/google/crypto/tink/shaded/protobuf/y4;->K(II)V

    .line 1050
    goto :goto_6

    .line 1051
    :pswitch_39
    const/4 v15, 0x0

    .line 1052
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    .line 1055
    move-result v5

    .line 1056
    if-eqz v5, :cond_7

    .line 1058
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1061
    move-result v0

    .line 1062
    invoke-interface {v6, v14, v0}, Lcom/google/crypto/tink/shaded/protobuf/y4;->l(II)V

    .line 1065
    goto :goto_6

    .line 1066
    :pswitch_3a
    const/4 v15, 0x0

    .line 1067
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    .line 1070
    move-result v5

    .line 1071
    if-eqz v5, :cond_7

    .line 1073
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1076
    move-result-object v0

    .line 1077
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 1079
    invoke-interface {v6, v14, v0}, Lcom/google/crypto/tink/shaded/protobuf/y4;->S(ILcom/google/crypto/tink/shaded/protobuf/u;)V

    .line 1082
    goto :goto_6

    .line 1083
    :pswitch_3b
    const/4 v15, 0x0

    .line 1084
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    .line 1087
    move-result v5

    .line 1088
    if-eqz v5, :cond_8

    .line 1090
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1093
    move-result-object v5

    .line 1094
    invoke-direct {v0, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 1097
    move-result-object v12

    .line 1098
    invoke-interface {v6, v14, v5, v12}, Lcom/google/crypto/tink/shaded/protobuf/y4;->Q(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;)V

    .line 1101
    goto/16 :goto_7

    .line 1103
    :pswitch_3c
    const/4 v15, 0x0

    .line 1104
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    .line 1107
    move-result v5

    .line 1108
    if-eqz v5, :cond_8

    .line 1110
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1113
    move-result-object v5

    .line 1114
    invoke-direct {v0, v14, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->z0(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/y4;)V

    .line 1117
    goto/16 :goto_7

    .line 1119
    :pswitch_3d
    const/4 v15, 0x0

    .line 1120
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    .line 1123
    move-result v5

    .line 1124
    if-eqz v5, :cond_7

    .line 1126
    invoke-static {v1, v12, v13}, Lcom/google/crypto/tink/shaded/protobuf/s4;->w(Ljava/lang/Object;J)Z

    .line 1129
    move-result v0

    .line 1130
    invoke-interface {v6, v14, v0}, Lcom/google/crypto/tink/shaded/protobuf/y4;->p(IZ)V

    .line 1133
    goto/16 :goto_6

    .line 1135
    :pswitch_3e
    const/4 v15, 0x0

    .line 1136
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    .line 1139
    move-result v5

    .line 1140
    if-eqz v5, :cond_7

    .line 1142
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1145
    move-result v0

    .line 1146
    invoke-interface {v6, v14, v0}, Lcom/google/crypto/tink/shaded/protobuf/y4;->c(II)V

    .line 1149
    goto/16 :goto_6

    .line 1151
    :pswitch_3f
    const/4 v15, 0x0

    .line 1152
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    .line 1155
    move-result v5

    .line 1156
    if-eqz v5, :cond_7

    .line 1158
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1161
    move-result-wide v12

    .line 1162
    invoke-interface {v6, v14, v12, v13}, Lcom/google/crypto/tink/shaded/protobuf/y4;->n(IJ)V

    .line 1165
    goto/16 :goto_6

    .line 1167
    :pswitch_40
    const/4 v15, 0x0

    .line 1168
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    .line 1171
    move-result v5

    .line 1172
    if-eqz v5, :cond_7

    .line 1174
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1177
    move-result v0

    .line 1178
    invoke-interface {v6, v14, v0}, Lcom/google/crypto/tink/shaded/protobuf/y4;->h(II)V

    .line 1181
    goto/16 :goto_6

    .line 1183
    :pswitch_41
    const/4 v15, 0x0

    .line 1184
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    .line 1187
    move-result v5

    .line 1188
    if-eqz v5, :cond_7

    .line 1190
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1193
    move-result-wide v12

    .line 1194
    invoke-interface {v6, v14, v12, v13}, Lcom/google/crypto/tink/shaded/protobuf/y4;->f(IJ)V

    .line 1197
    goto/16 :goto_6

    .line 1199
    :pswitch_42
    const/4 v15, 0x0

    .line 1200
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    .line 1203
    move-result v5

    .line 1204
    if-eqz v5, :cond_7

    .line 1206
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1209
    move-result-wide v12

    .line 1210
    invoke-interface {v6, v14, v12, v13}, Lcom/google/crypto/tink/shaded/protobuf/y4;->F(IJ)V

    .line 1213
    goto/16 :goto_6

    .line 1215
    :pswitch_43
    const/4 v15, 0x0

    .line 1216
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    .line 1219
    move-result v5

    .line 1220
    if-eqz v5, :cond_7

    .line 1222
    invoke-static {v1, v12, v13}, Lcom/google/crypto/tink/shaded/protobuf/s4;->H(Ljava/lang/Object;J)F

    .line 1225
    move-result v0

    .line 1226
    invoke-interface {v6, v14, v0}, Lcom/google/crypto/tink/shaded/protobuf/y4;->J(IF)V

    .line 1229
    goto/16 :goto_6

    .line 1231
    :pswitch_44
    const/4 v15, 0x0

    .line 1232
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    .line 1235
    move-result v5

    .line 1236
    if-eqz v5, :cond_8

    .line 1238
    invoke-static {v1, v12, v13}, Lcom/google/crypto/tink/shaded/protobuf/s4;->F(Ljava/lang/Object;J)D

    .line 1241
    move-result-wide v12

    .line 1242
    invoke-interface {v6, v14, v12, v13}, Lcom/google/crypto/tink/shaded/protobuf/y4;->B(ID)V

    .line 1245
    :cond_8
    :goto_7
    add-int/lit8 v2, v2, 0x3

    .line 1247
    move v5, v4

    .line 1248
    move v4, v3

    .line 1249
    move-object v3, v7

    .line 1250
    goto/16 :goto_1

    .line 1252
    :cond_9
    :goto_8
    if-eqz v3, :cond_b

    .line 1254
    iget-object v2, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->p:Lcom/google/crypto/tink/shaded/protobuf/v0;

    .line 1256
    invoke-virtual {v2, v6, v3}, Lcom/google/crypto/tink/shaded/protobuf/v0;->j(Lcom/google/crypto/tink/shaded/protobuf/y4;Ljava/util/Map$Entry;)V

    .line 1259
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 1262
    move-result v2

    .line 1263
    if-eqz v2, :cond_a

    .line 1265
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1268
    move-result-object v2

    .line 1269
    check-cast v2, Ljava/util/Map$Entry;

    .line 1271
    move-object v3, v2

    .line 1272
    goto :goto_8

    .line 1273
    :cond_a
    const/4 v3, 0x0

    .line 1274
    goto :goto_8

    .line 1275
    :cond_b
    iget-object v2, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->o:Lcom/google/crypto/tink/shaded/protobuf/n4;

    .line 1277
    invoke-direct {v0, v2, v1, v6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A0(Lcom/google/crypto/tink/shaded/protobuf/n4;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/y4;)V

    .line 1280
    return-void

    .line 140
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

.method private x(Lcom/google/crypto/tink/shaded/protobuf/n4;Ljava/lang/Object;)I
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "schema",
            "message"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<UT:",
            "Ljava/lang/Object;",
            "UB:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/google/crypto/tink/shaded/protobuf/n4<",
            "TUT;TUB;>;TT;)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/n4;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/n4;->h(Ljava/lang/Object;)I

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method private x0(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/y4;)V
    .locals 10
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "message",
            "writer"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/google/crypto/tink/shaded/protobuf/y4;",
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
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->o:Lcom/google/crypto/tink/shaded/protobuf/n4;

    .line 3
    invoke-direct {p0, v0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A0(Lcom/google/crypto/tink/shaded/protobuf/n4;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/y4;)V

    .line 6
    iget-boolean v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->f:Z

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->p:Lcom/google/crypto/tink/shaded/protobuf/v0;

    .line 13
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/v0;->c(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/e1;->C()Z

    .line 20
    move-result v2

    .line 21
    if-nez v2, :cond_0

    .line 23
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/e1;->r()Ljava/util/Iterator;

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
    iget-object v3, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 38
    array-length v3, v3

    .line 39
    add-int/lit8 v3, v3, -0x3

    .line 41
    :goto_1
    if-ltz v3, :cond_4

    .line 43
    invoke-direct {p0, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->v0(I)I

    .line 46
    move-result v4

    .line 47
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 49
    aget v5, v5, v3

    .line 51
    :goto_2
    if-eqz v2, :cond_2

    .line 53
    iget-object v6, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->p:Lcom/google/crypto/tink/shaded/protobuf/v0;

    .line 55
    invoke-virtual {v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/v0;->a(Ljava/util/Map$Entry;)I

    .line 58
    move-result v6

    .line 59
    if-le v6, v5, :cond_2

    .line 61
    iget-object v6, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->p:Lcom/google/crypto/tink/shaded/protobuf/v0;

    .line 63
    invoke-virtual {v6, p2, v2}, Lcom/google/crypto/tink/shaded/protobuf/v0;->j(Lcom/google/crypto/tink/shaded/protobuf/y4;Ljava/util/Map$Entry;)V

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
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u0(I)I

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
    invoke-direct {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 98
    move-result v6

    .line 99
    if-eqz v6, :cond_3

    .line 101
    and-int/2addr v4, v9

    .line 102
    int-to-long v6, v4

    .line 103
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 106
    move-result-object v4

    .line 107
    invoke-direct {p0, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 110
    move-result-object v6

    .line 111
    invoke-interface {p2, v5, v4, v6}, Lcom/google/crypto/tink/shaded/protobuf/y4;->O(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;)V

    .line 114
    goto/16 :goto_3

    .line 116
    :pswitch_1
    invoke-direct {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 119
    move-result v6

    .line 120
    if-eqz v6, :cond_3

    .line 122
    and-int/2addr v4, v9

    .line 123
    int-to-long v6, v4

    .line 124
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/r2;->b0(Ljava/lang/Object;J)J

    .line 127
    move-result-wide v6

    .line 128
    invoke-interface {p2, v5, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/y4;->k(IJ)V

    .line 131
    goto/16 :goto_3

    .line 133
    :pswitch_2
    invoke-direct {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 136
    move-result v6

    .line 137
    if-eqz v6, :cond_3

    .line 139
    and-int/2addr v4, v9

    .line 140
    int-to-long v6, v4

    .line 141
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/r2;->a0(Ljava/lang/Object;J)I

    .line 144
    move-result v4

    .line 145
    invoke-interface {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/y4;->M(II)V

    .line 148
    goto/16 :goto_3

    .line 150
    :pswitch_3
    invoke-direct {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 153
    move-result v6

    .line 154
    if-eqz v6, :cond_3

    .line 156
    and-int/2addr v4, v9

    .line 157
    int-to-long v6, v4

    .line 158
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/r2;->b0(Ljava/lang/Object;J)J

    .line 161
    move-result-wide v6

    .line 162
    invoke-interface {p2, v5, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/y4;->y(IJ)V

    .line 165
    goto/16 :goto_3

    .line 167
    :pswitch_4
    invoke-direct {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 170
    move-result v6

    .line 171
    if-eqz v6, :cond_3

    .line 173
    and-int/2addr v4, v9

    .line 174
    int-to-long v6, v4

    .line 175
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/r2;->a0(Ljava/lang/Object;J)I

    .line 178
    move-result v4

    .line 179
    invoke-interface {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/y4;->q(II)V

    .line 182
    goto/16 :goto_3

    .line 184
    :pswitch_5
    invoke-direct {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 187
    move-result v6

    .line 188
    if-eqz v6, :cond_3

    .line 190
    and-int/2addr v4, v9

    .line 191
    int-to-long v6, v4

    .line 192
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/r2;->a0(Ljava/lang/Object;J)I

    .line 195
    move-result v4

    .line 196
    invoke-interface {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/y4;->K(II)V

    .line 199
    goto/16 :goto_3

    .line 201
    :pswitch_6
    invoke-direct {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 204
    move-result v6

    .line 205
    if-eqz v6, :cond_3

    .line 207
    and-int/2addr v4, v9

    .line 208
    int-to-long v6, v4

    .line 209
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/r2;->a0(Ljava/lang/Object;J)I

    .line 212
    move-result v4

    .line 213
    invoke-interface {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/y4;->l(II)V

    .line 216
    goto/16 :goto_3

    .line 218
    :pswitch_7
    invoke-direct {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 221
    move-result v6

    .line 222
    if-eqz v6, :cond_3

    .line 224
    and-int/2addr v4, v9

    .line 225
    int-to-long v6, v4

    .line 226
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 229
    move-result-object v4

    .line 230
    check-cast v4, Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 232
    invoke-interface {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/y4;->S(ILcom/google/crypto/tink/shaded/protobuf/u;)V

    .line 235
    goto/16 :goto_3

    .line 237
    :pswitch_8
    invoke-direct {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 240
    move-result v6

    .line 241
    if-eqz v6, :cond_3

    .line 243
    and-int/2addr v4, v9

    .line 244
    int-to-long v6, v4

    .line 245
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 248
    move-result-object v4

    .line 249
    invoke-direct {p0, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 252
    move-result-object v6

    .line 253
    invoke-interface {p2, v5, v4, v6}, Lcom/google/crypto/tink/shaded/protobuf/y4;->Q(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;)V

    .line 256
    goto/16 :goto_3

    .line 258
    :pswitch_9
    invoke-direct {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 261
    move-result v6

    .line 262
    if-eqz v6, :cond_3

    .line 264
    and-int/2addr v4, v9

    .line 265
    int-to-long v6, v4

    .line 266
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 269
    move-result-object v4

    .line 270
    invoke-direct {p0, v5, v4, p2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->z0(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/y4;)V

    .line 273
    goto/16 :goto_3

    .line 275
    :pswitch_a
    invoke-direct {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 278
    move-result v6

    .line 279
    if-eqz v6, :cond_3

    .line 281
    and-int/2addr v4, v9

    .line 282
    int-to-long v6, v4

    .line 283
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/r2;->X(Ljava/lang/Object;J)Z

    .line 286
    move-result v4

    .line 287
    invoke-interface {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/y4;->p(IZ)V

    .line 290
    goto/16 :goto_3

    .line 292
    :pswitch_b
    invoke-direct {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 295
    move-result v6

    .line 296
    if-eqz v6, :cond_3

    .line 298
    and-int/2addr v4, v9

    .line 299
    int-to-long v6, v4

    .line 300
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/r2;->a0(Ljava/lang/Object;J)I

    .line 303
    move-result v4

    .line 304
    invoke-interface {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/y4;->c(II)V

    .line 307
    goto/16 :goto_3

    .line 309
    :pswitch_c
    invoke-direct {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 312
    move-result v6

    .line 313
    if-eqz v6, :cond_3

    .line 315
    and-int/2addr v4, v9

    .line 316
    int-to-long v6, v4

    .line 317
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/r2;->b0(Ljava/lang/Object;J)J

    .line 320
    move-result-wide v6

    .line 321
    invoke-interface {p2, v5, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/y4;->n(IJ)V

    .line 324
    goto/16 :goto_3

    .line 326
    :pswitch_d
    invoke-direct {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 329
    move-result v6

    .line 330
    if-eqz v6, :cond_3

    .line 332
    and-int/2addr v4, v9

    .line 333
    int-to-long v6, v4

    .line 334
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/r2;->a0(Ljava/lang/Object;J)I

    .line 337
    move-result v4

    .line 338
    invoke-interface {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/y4;->h(II)V

    .line 341
    goto/16 :goto_3

    .line 343
    :pswitch_e
    invoke-direct {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 346
    move-result v6

    .line 347
    if-eqz v6, :cond_3

    .line 349
    and-int/2addr v4, v9

    .line 350
    int-to-long v6, v4

    .line 351
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/r2;->b0(Ljava/lang/Object;J)J

    .line 354
    move-result-wide v6

    .line 355
    invoke-interface {p2, v5, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/y4;->f(IJ)V

    .line 358
    goto/16 :goto_3

    .line 360
    :pswitch_f
    invoke-direct {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 363
    move-result v6

    .line 364
    if-eqz v6, :cond_3

    .line 366
    and-int/2addr v4, v9

    .line 367
    int-to-long v6, v4

    .line 368
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/r2;->b0(Ljava/lang/Object;J)J

    .line 371
    move-result-wide v6

    .line 372
    invoke-interface {p2, v5, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/y4;->F(IJ)V

    .line 375
    goto/16 :goto_3

    .line 377
    :pswitch_10
    invoke-direct {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 380
    move-result v6

    .line 381
    if-eqz v6, :cond_3

    .line 383
    and-int/2addr v4, v9

    .line 384
    int-to-long v6, v4

    .line 385
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/r2;->Z(Ljava/lang/Object;J)F

    .line 388
    move-result v4

    .line 389
    invoke-interface {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/y4;->J(IF)V

    .line 392
    goto/16 :goto_3

    .line 394
    :pswitch_11
    invoke-direct {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 397
    move-result v6

    .line 398
    if-eqz v6, :cond_3

    .line 400
    and-int/2addr v4, v9

    .line 401
    int-to-long v6, v4

    .line 402
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/r2;->Y(Ljava/lang/Object;J)D

    .line 405
    move-result-wide v6

    .line 406
    invoke-interface {p2, v5, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/y4;->B(ID)V

    .line 409
    goto/16 :goto_3

    .line 411
    :pswitch_12
    and-int/2addr v4, v9

    .line 412
    int-to-long v6, v4

    .line 413
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 416
    move-result-object v4

    .line 417
    invoke-direct {p0, p2, v5, v4, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->y0(Lcom/google/crypto/tink/shaded/protobuf/y4;ILjava/lang/Object;I)V

    .line 420
    goto/16 :goto_3

    .line 422
    :pswitch_13
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 424
    aget v5, v5, v3

    .line 426
    and-int/2addr v4, v9

    .line 427
    int-to-long v6, v4

    .line 428
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 431
    move-result-object v4

    .line 432
    check-cast v4, Ljava/util/List;

    .line 434
    invoke-direct {p0, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 437
    move-result-object v6

    .line 438
    invoke-static {v5, v4, p2, v6}, Lcom/google/crypto/tink/shaded/protobuf/q3;->h0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Lcom/google/crypto/tink/shaded/protobuf/o3;)V

    .line 441
    goto/16 :goto_3

    .line 443
    :pswitch_14
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 445
    aget v5, v5, v3

    .line 447
    and-int/2addr v4, v9

    .line 448
    int-to-long v6, v4

    .line 449
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 452
    move-result-object v4

    .line 453
    check-cast v4, Ljava/util/List;

    .line 455
    invoke-static {v5, v4, p2, v8}, Lcom/google/crypto/tink/shaded/protobuf/q3;->x0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 458
    goto/16 :goto_3

    .line 460
    :pswitch_15
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 462
    aget v5, v5, v3

    .line 464
    and-int/2addr v4, v9

    .line 465
    int-to-long v6, v4

    .line 466
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 469
    move-result-object v4

    .line 470
    check-cast v4, Ljava/util/List;

    .line 472
    invoke-static {v5, v4, p2, v8}, Lcom/google/crypto/tink/shaded/protobuf/q3;->v0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 475
    goto/16 :goto_3

    .line 477
    :pswitch_16
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 479
    aget v5, v5, v3

    .line 481
    and-int/2addr v4, v9

    .line 482
    int-to-long v6, v4

    .line 483
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 486
    move-result-object v4

    .line 487
    check-cast v4, Ljava/util/List;

    .line 489
    invoke-static {v5, v4, p2, v8}, Lcom/google/crypto/tink/shaded/protobuf/q3;->t0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 492
    goto/16 :goto_3

    .line 494
    :pswitch_17
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 496
    aget v5, v5, v3

    .line 498
    and-int/2addr v4, v9

    .line 499
    int-to-long v6, v4

    .line 500
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 503
    move-result-object v4

    .line 504
    check-cast v4, Ljava/util/List;

    .line 506
    invoke-static {v5, v4, p2, v8}, Lcom/google/crypto/tink/shaded/protobuf/q3;->r0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 509
    goto/16 :goto_3

    .line 511
    :pswitch_18
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 513
    aget v5, v5, v3

    .line 515
    and-int/2addr v4, v9

    .line 516
    int-to-long v6, v4

    .line 517
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 520
    move-result-object v4

    .line 521
    check-cast v4, Ljava/util/List;

    .line 523
    invoke-static {v5, v4, p2, v8}, Lcom/google/crypto/tink/shaded/protobuf/q3;->Z(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 526
    goto/16 :goto_3

    .line 528
    :pswitch_19
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 530
    aget v5, v5, v3

    .line 532
    and-int/2addr v4, v9

    .line 533
    int-to-long v6, v4

    .line 534
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 537
    move-result-object v4

    .line 538
    check-cast v4, Ljava/util/List;

    .line 540
    invoke-static {v5, v4, p2, v8}, Lcom/google/crypto/tink/shaded/protobuf/q3;->C0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 543
    goto/16 :goto_3

    .line 545
    :pswitch_1a
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 547
    aget v5, v5, v3

    .line 549
    and-int/2addr v4, v9

    .line 550
    int-to-long v6, v4

    .line 551
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 554
    move-result-object v4

    .line 555
    check-cast v4, Ljava/util/List;

    .line 557
    invoke-static {v5, v4, p2, v8}, Lcom/google/crypto/tink/shaded/protobuf/q3;->T(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 560
    goto/16 :goto_3

    .line 562
    :pswitch_1b
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 564
    aget v5, v5, v3

    .line 566
    and-int/2addr v4, v9

    .line 567
    int-to-long v6, v4

    .line 568
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 571
    move-result-object v4

    .line 572
    check-cast v4, Ljava/util/List;

    .line 574
    invoke-static {v5, v4, p2, v8}, Lcom/google/crypto/tink/shaded/protobuf/q3;->b0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 577
    goto/16 :goto_3

    .line 579
    :pswitch_1c
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 581
    aget v5, v5, v3

    .line 583
    and-int/2addr v4, v9

    .line 584
    int-to-long v6, v4

    .line 585
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 588
    move-result-object v4

    .line 589
    check-cast v4, Ljava/util/List;

    .line 591
    invoke-static {v5, v4, p2, v8}, Lcom/google/crypto/tink/shaded/protobuf/q3;->d0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 594
    goto/16 :goto_3

    .line 596
    :pswitch_1d
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 598
    aget v5, v5, v3

    .line 600
    and-int/2addr v4, v9

    .line 601
    int-to-long v6, v4

    .line 602
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 605
    move-result-object v4

    .line 606
    check-cast v4, Ljava/util/List;

    .line 608
    invoke-static {v5, v4, p2, v8}, Lcom/google/crypto/tink/shaded/protobuf/q3;->j0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 611
    goto/16 :goto_3

    .line 613
    :pswitch_1e
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 615
    aget v5, v5, v3

    .line 617
    and-int/2addr v4, v9

    .line 618
    int-to-long v6, v4

    .line 619
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 622
    move-result-object v4

    .line 623
    check-cast v4, Ljava/util/List;

    .line 625
    invoke-static {v5, v4, p2, v8}, Lcom/google/crypto/tink/shaded/protobuf/q3;->E0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 628
    goto/16 :goto_3

    .line 630
    :pswitch_1f
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 632
    aget v5, v5, v3

    .line 634
    and-int/2addr v4, v9

    .line 635
    int-to-long v6, v4

    .line 636
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 639
    move-result-object v4

    .line 640
    check-cast v4, Ljava/util/List;

    .line 642
    invoke-static {v5, v4, p2, v8}, Lcom/google/crypto/tink/shaded/protobuf/q3;->l0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 645
    goto/16 :goto_3

    .line 647
    :pswitch_20
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 649
    aget v5, v5, v3

    .line 651
    and-int/2addr v4, v9

    .line 652
    int-to-long v6, v4

    .line 653
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 656
    move-result-object v4

    .line 657
    check-cast v4, Ljava/util/List;

    .line 659
    invoke-static {v5, v4, p2, v8}, Lcom/google/crypto/tink/shaded/protobuf/q3;->f0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 662
    goto/16 :goto_3

    .line 664
    :pswitch_21
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 666
    aget v5, v5, v3

    .line 668
    and-int/2addr v4, v9

    .line 669
    int-to-long v6, v4

    .line 670
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 673
    move-result-object v4

    .line 674
    check-cast v4, Ljava/util/List;

    .line 676
    invoke-static {v5, v4, p2, v8}, Lcom/google/crypto/tink/shaded/protobuf/q3;->X(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 679
    goto/16 :goto_3

    .line 681
    :pswitch_22
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 683
    aget v5, v5, v3

    .line 685
    and-int/2addr v4, v9

    .line 686
    int-to-long v8, v4

    .line 687
    invoke-static {p1, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 690
    move-result-object v4

    .line 691
    check-cast v4, Ljava/util/List;

    .line 693
    invoke-static {v5, v4, p2, v7}, Lcom/google/crypto/tink/shaded/protobuf/q3;->x0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 696
    goto/16 :goto_3

    .line 698
    :pswitch_23
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 700
    aget v5, v5, v3

    .line 702
    and-int/2addr v4, v9

    .line 703
    int-to-long v8, v4

    .line 704
    invoke-static {p1, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 707
    move-result-object v4

    .line 708
    check-cast v4, Ljava/util/List;

    .line 710
    invoke-static {v5, v4, p2, v7}, Lcom/google/crypto/tink/shaded/protobuf/q3;->v0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 713
    goto/16 :goto_3

    .line 715
    :pswitch_24
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 717
    aget v5, v5, v3

    .line 719
    and-int/2addr v4, v9

    .line 720
    int-to-long v8, v4

    .line 721
    invoke-static {p1, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 724
    move-result-object v4

    .line 725
    check-cast v4, Ljava/util/List;

    .line 727
    invoke-static {v5, v4, p2, v7}, Lcom/google/crypto/tink/shaded/protobuf/q3;->t0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 730
    goto/16 :goto_3

    .line 732
    :pswitch_25
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 734
    aget v5, v5, v3

    .line 736
    and-int/2addr v4, v9

    .line 737
    int-to-long v8, v4

    .line 738
    invoke-static {p1, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 741
    move-result-object v4

    .line 742
    check-cast v4, Ljava/util/List;

    .line 744
    invoke-static {v5, v4, p2, v7}, Lcom/google/crypto/tink/shaded/protobuf/q3;->r0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 747
    goto/16 :goto_3

    .line 749
    :pswitch_26
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 751
    aget v5, v5, v3

    .line 753
    and-int/2addr v4, v9

    .line 754
    int-to-long v8, v4

    .line 755
    invoke-static {p1, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 758
    move-result-object v4

    .line 759
    check-cast v4, Ljava/util/List;

    .line 761
    invoke-static {v5, v4, p2, v7}, Lcom/google/crypto/tink/shaded/protobuf/q3;->Z(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 764
    goto/16 :goto_3

    .line 766
    :pswitch_27
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 768
    aget v5, v5, v3

    .line 770
    and-int/2addr v4, v9

    .line 771
    int-to-long v8, v4

    .line 772
    invoke-static {p1, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 775
    move-result-object v4

    .line 776
    check-cast v4, Ljava/util/List;

    .line 778
    invoke-static {v5, v4, p2, v7}, Lcom/google/crypto/tink/shaded/protobuf/q3;->C0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 781
    goto/16 :goto_3

    .line 783
    :pswitch_28
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 785
    aget v5, v5, v3

    .line 787
    and-int/2addr v4, v9

    .line 788
    int-to-long v6, v4

    .line 789
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 792
    move-result-object v4

    .line 793
    check-cast v4, Ljava/util/List;

    .line 795
    invoke-static {v5, v4, p2}, Lcom/google/crypto/tink/shaded/protobuf/q3;->V(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;)V

    .line 798
    goto/16 :goto_3

    .line 800
    :pswitch_29
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 802
    aget v5, v5, v3

    .line 804
    and-int/2addr v4, v9

    .line 805
    int-to-long v6, v4

    .line 806
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 809
    move-result-object v4

    .line 810
    check-cast v4, Ljava/util/List;

    .line 812
    invoke-direct {p0, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 815
    move-result-object v6

    .line 816
    invoke-static {v5, v4, p2, v6}, Lcom/google/crypto/tink/shaded/protobuf/q3;->p0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Lcom/google/crypto/tink/shaded/protobuf/o3;)V

    .line 819
    goto/16 :goto_3

    .line 821
    :pswitch_2a
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 823
    aget v5, v5, v3

    .line 825
    and-int/2addr v4, v9

    .line 826
    int-to-long v6, v4

    .line 827
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 830
    move-result-object v4

    .line 831
    check-cast v4, Ljava/util/List;

    .line 833
    invoke-static {v5, v4, p2}, Lcom/google/crypto/tink/shaded/protobuf/q3;->A0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;)V

    .line 836
    goto/16 :goto_3

    .line 838
    :pswitch_2b
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 840
    aget v5, v5, v3

    .line 842
    and-int/2addr v4, v9

    .line 843
    int-to-long v8, v4

    .line 844
    invoke-static {p1, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 847
    move-result-object v4

    .line 848
    check-cast v4, Ljava/util/List;

    .line 850
    invoke-static {v5, v4, p2, v7}, Lcom/google/crypto/tink/shaded/protobuf/q3;->T(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 853
    goto/16 :goto_3

    .line 855
    :pswitch_2c
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 857
    aget v5, v5, v3

    .line 859
    and-int/2addr v4, v9

    .line 860
    int-to-long v8, v4

    .line 861
    invoke-static {p1, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 864
    move-result-object v4

    .line 865
    check-cast v4, Ljava/util/List;

    .line 867
    invoke-static {v5, v4, p2, v7}, Lcom/google/crypto/tink/shaded/protobuf/q3;->b0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 870
    goto/16 :goto_3

    .line 872
    :pswitch_2d
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 874
    aget v5, v5, v3

    .line 876
    and-int/2addr v4, v9

    .line 877
    int-to-long v8, v4

    .line 878
    invoke-static {p1, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 881
    move-result-object v4

    .line 882
    check-cast v4, Ljava/util/List;

    .line 884
    invoke-static {v5, v4, p2, v7}, Lcom/google/crypto/tink/shaded/protobuf/q3;->d0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 887
    goto/16 :goto_3

    .line 889
    :pswitch_2e
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 891
    aget v5, v5, v3

    .line 893
    and-int/2addr v4, v9

    .line 894
    int-to-long v8, v4

    .line 895
    invoke-static {p1, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 898
    move-result-object v4

    .line 899
    check-cast v4, Ljava/util/List;

    .line 901
    invoke-static {v5, v4, p2, v7}, Lcom/google/crypto/tink/shaded/protobuf/q3;->j0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 904
    goto/16 :goto_3

    .line 906
    :pswitch_2f
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 908
    aget v5, v5, v3

    .line 910
    and-int/2addr v4, v9

    .line 911
    int-to-long v8, v4

    .line 912
    invoke-static {p1, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 915
    move-result-object v4

    .line 916
    check-cast v4, Ljava/util/List;

    .line 918
    invoke-static {v5, v4, p2, v7}, Lcom/google/crypto/tink/shaded/protobuf/q3;->E0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 921
    goto/16 :goto_3

    .line 923
    :pswitch_30
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 925
    aget v5, v5, v3

    .line 927
    and-int/2addr v4, v9

    .line 928
    int-to-long v8, v4

    .line 929
    invoke-static {p1, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 932
    move-result-object v4

    .line 933
    check-cast v4, Ljava/util/List;

    .line 935
    invoke-static {v5, v4, p2, v7}, Lcom/google/crypto/tink/shaded/protobuf/q3;->l0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 938
    goto/16 :goto_3

    .line 940
    :pswitch_31
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 942
    aget v5, v5, v3

    .line 944
    and-int/2addr v4, v9

    .line 945
    int-to-long v8, v4

    .line 946
    invoke-static {p1, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 949
    move-result-object v4

    .line 950
    check-cast v4, Ljava/util/List;

    .line 952
    invoke-static {v5, v4, p2, v7}, Lcom/google/crypto/tink/shaded/protobuf/q3;->f0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 955
    goto/16 :goto_3

    .line 957
    :pswitch_32
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 959
    aget v5, v5, v3

    .line 961
    and-int/2addr v4, v9

    .line 962
    int-to-long v8, v4

    .line 963
    invoke-static {p1, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 966
    move-result-object v4

    .line 967
    check-cast v4, Ljava/util/List;

    .line 969
    invoke-static {v5, v4, p2, v7}, Lcom/google/crypto/tink/shaded/protobuf/q3;->X(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y4;Z)V

    .line 972
    goto/16 :goto_3

    .line 974
    :pswitch_33
    invoke-direct {p0, p1, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 977
    move-result v6

    .line 978
    if-eqz v6, :cond_3

    .line 980
    and-int/2addr v4, v9

    .line 981
    int-to-long v6, v4

    .line 982
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 985
    move-result-object v4

    .line 986
    invoke-direct {p0, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 989
    move-result-object v6

    .line 990
    invoke-interface {p2, v5, v4, v6}, Lcom/google/crypto/tink/shaded/protobuf/y4;->O(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;)V

    .line 993
    goto/16 :goto_3

    .line 995
    :pswitch_34
    invoke-direct {p0, p1, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 998
    move-result v6

    .line 999
    if-eqz v6, :cond_3

    .line 1001
    and-int/2addr v4, v9

    .line 1002
    int-to-long v6, v4

    .line 1003
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->N(Ljava/lang/Object;J)J

    .line 1006
    move-result-wide v6

    .line 1007
    invoke-interface {p2, v5, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/y4;->k(IJ)V

    .line 1010
    goto/16 :goto_3

    .line 1012
    :pswitch_35
    invoke-direct {p0, p1, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 1015
    move-result v6

    .line 1016
    if-eqz v6, :cond_3

    .line 1018
    and-int/2addr v4, v9

    .line 1019
    int-to-long v6, v4

    .line 1020
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

    .line 1023
    move-result v4

    .line 1024
    invoke-interface {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/y4;->M(II)V

    .line 1027
    goto/16 :goto_3

    .line 1029
    :pswitch_36
    invoke-direct {p0, p1, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 1032
    move-result v6

    .line 1033
    if-eqz v6, :cond_3

    .line 1035
    and-int/2addr v4, v9

    .line 1036
    int-to-long v6, v4

    .line 1037
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->N(Ljava/lang/Object;J)J

    .line 1040
    move-result-wide v6

    .line 1041
    invoke-interface {p2, v5, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/y4;->y(IJ)V

    .line 1044
    goto/16 :goto_3

    .line 1046
    :pswitch_37
    invoke-direct {p0, p1, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 1049
    move-result v6

    .line 1050
    if-eqz v6, :cond_3

    .line 1052
    and-int/2addr v4, v9

    .line 1053
    int-to-long v6, v4

    .line 1054
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

    .line 1057
    move-result v4

    .line 1058
    invoke-interface {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/y4;->q(II)V

    .line 1061
    goto/16 :goto_3

    .line 1063
    :pswitch_38
    invoke-direct {p0, p1, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 1066
    move-result v6

    .line 1067
    if-eqz v6, :cond_3

    .line 1069
    and-int/2addr v4, v9

    .line 1070
    int-to-long v6, v4

    .line 1071
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

    .line 1074
    move-result v4

    .line 1075
    invoke-interface {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/y4;->K(II)V

    .line 1078
    goto/16 :goto_3

    .line 1080
    :pswitch_39
    invoke-direct {p0, p1, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 1083
    move-result v6

    .line 1084
    if-eqz v6, :cond_3

    .line 1086
    and-int/2addr v4, v9

    .line 1087
    int-to-long v6, v4

    .line 1088
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

    .line 1091
    move-result v4

    .line 1092
    invoke-interface {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/y4;->l(II)V

    .line 1095
    goto/16 :goto_3

    .line 1097
    :pswitch_3a
    invoke-direct {p0, p1, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 1100
    move-result v6

    .line 1101
    if-eqz v6, :cond_3

    .line 1103
    and-int/2addr v4, v9

    .line 1104
    int-to-long v6, v4

    .line 1105
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1108
    move-result-object v4

    .line 1109
    check-cast v4, Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 1111
    invoke-interface {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/y4;->S(ILcom/google/crypto/tink/shaded/protobuf/u;)V

    .line 1114
    goto/16 :goto_3

    .line 1116
    :pswitch_3b
    invoke-direct {p0, p1, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 1119
    move-result v6

    .line 1120
    if-eqz v6, :cond_3

    .line 1122
    and-int/2addr v4, v9

    .line 1123
    int-to-long v6, v4

    .line 1124
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1127
    move-result-object v4

    .line 1128
    invoke-direct {p0, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 1131
    move-result-object v6

    .line 1132
    invoke-interface {p2, v5, v4, v6}, Lcom/google/crypto/tink/shaded/protobuf/y4;->Q(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;)V

    .line 1135
    goto/16 :goto_3

    .line 1137
    :pswitch_3c
    invoke-direct {p0, p1, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 1140
    move-result v6

    .line 1141
    if-eqz v6, :cond_3

    .line 1143
    and-int/2addr v4, v9

    .line 1144
    int-to-long v6, v4

    .line 1145
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1148
    move-result-object v4

    .line 1149
    invoke-direct {p0, v5, v4, p2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->z0(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/y4;)V

    .line 1152
    goto/16 :goto_3

    .line 1154
    :pswitch_3d
    invoke-direct {p0, p1, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 1157
    move-result v6

    .line 1158
    if-eqz v6, :cond_3

    .line 1160
    and-int/2addr v4, v9

    .line 1161
    int-to-long v6, v4

    .line 1162
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->w(Ljava/lang/Object;J)Z

    .line 1165
    move-result v4

    .line 1166
    invoke-interface {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/y4;->p(IZ)V

    .line 1169
    goto/16 :goto_3

    .line 1171
    :pswitch_3e
    invoke-direct {p0, p1, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 1174
    move-result v6

    .line 1175
    if-eqz v6, :cond_3

    .line 1177
    and-int/2addr v4, v9

    .line 1178
    int-to-long v6, v4

    .line 1179
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

    .line 1182
    move-result v4

    .line 1183
    invoke-interface {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/y4;->c(II)V

    .line 1186
    goto :goto_3

    .line 1187
    :pswitch_3f
    invoke-direct {p0, p1, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 1190
    move-result v6

    .line 1191
    if-eqz v6, :cond_3

    .line 1193
    and-int/2addr v4, v9

    .line 1194
    int-to-long v6, v4

    .line 1195
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->N(Ljava/lang/Object;J)J

    .line 1198
    move-result-wide v6

    .line 1199
    invoke-interface {p2, v5, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/y4;->n(IJ)V

    .line 1202
    goto :goto_3

    .line 1203
    :pswitch_40
    invoke-direct {p0, p1, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 1206
    move-result v6

    .line 1207
    if-eqz v6, :cond_3

    .line 1209
    and-int/2addr v4, v9

    .line 1210
    int-to-long v6, v4

    .line 1211
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

    .line 1214
    move-result v4

    .line 1215
    invoke-interface {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/y4;->h(II)V

    .line 1218
    goto :goto_3

    .line 1219
    :pswitch_41
    invoke-direct {p0, p1, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 1222
    move-result v6

    .line 1223
    if-eqz v6, :cond_3

    .line 1225
    and-int/2addr v4, v9

    .line 1226
    int-to-long v6, v4

    .line 1227
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->N(Ljava/lang/Object;J)J

    .line 1230
    move-result-wide v6

    .line 1231
    invoke-interface {p2, v5, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/y4;->f(IJ)V

    .line 1234
    goto :goto_3

    .line 1235
    :pswitch_42
    invoke-direct {p0, p1, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 1238
    move-result v6

    .line 1239
    if-eqz v6, :cond_3

    .line 1241
    and-int/2addr v4, v9

    .line 1242
    int-to-long v6, v4

    .line 1243
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->N(Ljava/lang/Object;J)J

    .line 1246
    move-result-wide v6

    .line 1247
    invoke-interface {p2, v5, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/y4;->F(IJ)V

    .line 1250
    goto :goto_3

    .line 1251
    :pswitch_43
    invoke-direct {p0, p1, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 1254
    move-result v6

    .line 1255
    if-eqz v6, :cond_3

    .line 1257
    and-int/2addr v4, v9

    .line 1258
    int-to-long v6, v4

    .line 1259
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->H(Ljava/lang/Object;J)F

    .line 1262
    move-result v4

    .line 1263
    invoke-interface {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/y4;->J(IF)V

    .line 1266
    goto :goto_3

    .line 1267
    :pswitch_44
    invoke-direct {p0, p1, v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 1270
    move-result v6

    .line 1271
    if-eqz v6, :cond_3

    .line 1273
    and-int/2addr v4, v9

    .line 1274
    int-to-long v6, v4

    .line 1275
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->F(Ljava/lang/Object;J)D

    .line 1278
    move-result-wide v6

    .line 1279
    invoke-interface {p2, v5, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/y4;->B(ID)V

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
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->p:Lcom/google/crypto/tink/shaded/protobuf/v0;

    .line 1290
    invoke-virtual {p1, p2, v2}, Lcom/google/crypto/tink/shaded/protobuf/v0;->j(Lcom/google/crypto/tink/shaded/protobuf/y4;Ljava/util/Map$Entry;)V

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

.method private static y(Ljava/lang/Object;J)I
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "message",
            "offset"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;J)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private y0(Lcom/google/crypto/tink/shaded/protobuf/y4;ILjava/lang/Object;I)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "writer",
            "number",
            "mapField",
            "pos"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/google/crypto/tink/shaded/protobuf/y4;",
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
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->q:Lcom/google/crypto/tink/shaded/protobuf/j2;

    .line 5
    invoke-direct {p0, p4}, Lcom/google/crypto/tink/shaded/protobuf/r2;->t(I)Ljava/lang/Object;

    .line 8
    move-result-object p4

    .line 9
    invoke-interface {v0, p4}, Lcom/google/crypto/tink/shaded/protobuf/j2;->b(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/h2$b;

    .line 12
    move-result-object p4

    .line 13
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->q:Lcom/google/crypto/tink/shaded/protobuf/j2;

    .line 15
    invoke-interface {v0, p3}, Lcom/google/crypto/tink/shaded/protobuf/j2;->g(Ljava/lang/Object;)Ljava/util/Map;

    .line 18
    move-result-object p3

    .line 19
    invoke-interface {p1, p2, p4, p3}, Lcom/google/crypto/tink/shaded/protobuf/y4;->N(ILcom/google/crypto/tink/shaded/protobuf/h2$b;Ljava/util/Map;)V

    .line 22
    :cond_0
    return-void
.end method

.method private static z(I)Z
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "value"
        }
    .end annotation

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

.method private z0(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/y4;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "fieldNumber",
            "value",
            "writer"
        }
    .end annotation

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
    invoke-interface {p3, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/y4;->e(ILjava/lang/String;)V

    .line 10
    return-void

    .line 11
    :cond_0
    check-cast p2, Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 13
    invoke-interface {p3, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/y4;->S(ILcom/google/crypto/tink/shaded/protobuf/u;)V

    .line 16
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "message",
            "other"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->k(Ljava/lang/Object;)V

    .line 4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    const/4 v0, 0x0

    .line 8
    :goto_0
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 10
    array-length v1, v1

    .line 11
    if-ge v0, v1, :cond_0

    .line 13
    invoke-direct {p0, p1, p2, v0}, Lcom/google/crypto/tink/shaded/protobuf/r2;->P(Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 16
    add-int/lit8 v0, v0, 0x3

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->o:Lcom/google/crypto/tink/shaded/protobuf/n4;

    .line 21
    invoke-static {v0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/q3;->J(Lcom/google/crypto/tink/shaded/protobuf/n4;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 24
    iget-boolean v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->f:Z

    .line 26
    if-eqz v0, :cond_1

    .line 28
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->p:Lcom/google/crypto/tink/shaded/protobuf/v0;

    .line 30
    invoke-static {v0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/q3;->H(Lcom/google/crypto/tink/shaded/protobuf/v0;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 33
    :cond_1
    return-void
.end method

.method public final b(Ljava/lang/Object;)Z
    .locals 14
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "message"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation

    .prologue
    .line 1
    const v0, 0xfffff

    .line 4
    const/4 v1, 0x0

    .line 5
    move v3, v0

    .line 6
    move v2, v1

    .line 7
    move v4, v2

    .line 8
    :goto_0
    iget v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->k:I

    .line 10
    const/4 v6, 0x1

    .line 11
    if-ge v2, v5, :cond_8

    .line 13
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->j:[I

    .line 15
    aget v9, v5, v2

    .line 17
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 19
    aget v5, v5, v9

    .line 21
    invoke-direct {p0, v9}, Lcom/google/crypto/tink/shaded/protobuf/r2;->v0(I)I

    .line 24
    move-result v13

    .line 25
    iget-object v7, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 27
    add-int/lit8 v8, v9, 0x2

    .line 29
    aget v7, v7, v8

    .line 31
    and-int v8, v7, v0

    .line 33
    ushr-int/lit8 v7, v7, 0x14

    .line 35
    shl-int v12, v6, v7

    .line 37
    if-eq v8, v3, :cond_1

    .line 39
    if-eq v8, v0, :cond_0

    .line 41
    sget-object v3, Lcom/google/crypto/tink/shaded/protobuf/r2;->G:Lsun/misc/Unsafe;

    .line 43
    int-to-long v6, v8

    .line 44
    invoke-virtual {v3, p1, v6, v7}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 47
    move-result v4

    .line 48
    :cond_0
    move v11, v4

    .line 49
    move v10, v8

    .line 50
    goto :goto_1

    .line 51
    :cond_1
    move v10, v3

    .line 52
    move v11, v4

    .line 53
    :goto_1
    invoke-static {v13}, Lcom/google/crypto/tink/shaded/protobuf/r2;->J(I)Z

    .line 56
    move-result v3

    .line 57
    move-object v7, p0

    .line 58
    move-object v8, p1

    .line 59
    if-eqz v3, :cond_2

    .line 61
    invoke-direct/range {v7 .. v12}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    .line 64
    move-result p1

    .line 65
    if-nez p1, :cond_2

    .line 67
    return v1

    .line 68
    :cond_2
    invoke-static {v13}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u0(I)I

    .line 71
    move-result p1

    .line 72
    const/16 v3, 0x9

    .line 74
    if-eq p1, v3, :cond_6

    .line 76
    const/16 v3, 0x11

    .line 78
    if-eq p1, v3, :cond_6

    .line 80
    const/16 v3, 0x1b

    .line 82
    if-eq p1, v3, :cond_5

    .line 84
    const/16 v3, 0x3c

    .line 86
    if-eq p1, v3, :cond_4

    .line 88
    const/16 v3, 0x44

    .line 90
    if-eq p1, v3, :cond_4

    .line 92
    const/16 v3, 0x31

    .line 94
    if-eq p1, v3, :cond_5

    .line 96
    const/16 v3, 0x32

    .line 98
    if-eq p1, v3, :cond_3

    .line 100
    goto :goto_2

    .line 101
    :cond_3
    invoke-direct {p0, v8, v13, v9}, Lcom/google/crypto/tink/shaded/protobuf/r2;->F(Ljava/lang/Object;II)Z

    .line 104
    move-result p1

    .line 105
    if-nez p1, :cond_7

    .line 107
    return v1

    .line 108
    :cond_4
    invoke-direct {p0, v8, v5, v9}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 111
    move-result p1

    .line 112
    if-eqz p1, :cond_7

    .line 114
    invoke-direct {p0, v9}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 117
    move-result-object p1

    .line 118
    invoke-static {v8, v13, p1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->C(Ljava/lang/Object;ILcom/google/crypto/tink/shaded/protobuf/o3;)Z

    .line 121
    move-result p1

    .line 122
    if-nez p1, :cond_7

    .line 124
    return v1

    .line 125
    :cond_5
    invoke-direct {p0, v8, v13, v9}, Lcom/google/crypto/tink/shaded/protobuf/r2;->E(Ljava/lang/Object;II)Z

    .line 128
    move-result p1

    .line 129
    if-nez p1, :cond_7

    .line 131
    return v1

    .line 132
    :cond_6
    invoke-direct/range {v7 .. v12}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    .line 135
    move-result p1

    .line 136
    if-eqz p1, :cond_7

    .line 138
    invoke-direct {p0, v9}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 141
    move-result-object p1

    .line 142
    invoke-static {v8, v13, p1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->C(Ljava/lang/Object;ILcom/google/crypto/tink/shaded/protobuf/o3;)Z

    .line 145
    move-result p1

    .line 146
    if-nez p1, :cond_7

    .line 148
    return v1

    .line 149
    :cond_7
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 151
    move-object p1, v8

    .line 152
    move v3, v10

    .line 153
    move v4, v11

    .line 154
    goto/16 :goto_0

    .line 156
    :cond_8
    move-object v7, p0

    .line 157
    move-object v8, p1

    .line 158
    iget-boolean p1, v7, Lcom/google/crypto/tink/shaded/protobuf/r2;->f:Z

    .line 160
    if-eqz p1, :cond_9

    .line 162
    iget-object p1, v7, Lcom/google/crypto/tink/shaded/protobuf/r2;->p:Lcom/google/crypto/tink/shaded/protobuf/v0;

    .line 164
    invoke-virtual {p1, v8}, Lcom/google/crypto/tink/shaded/protobuf/v0;->c(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 167
    move-result-object p1

    .line 168
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/e1;->E()Z

    .line 171
    move-result p1

    .line 172
    if-nez p1, :cond_9

    .line 174
    return v1

    .line 175
    :cond_9
    return v6
.end method

.method public c(Ljava/lang/Object;)V
    .locals 7
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "message"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->G(Ljava/lang/Object;)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto/16 :goto_2

    .line 9
    :cond_0
    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 11
    if-eqz v0, :cond_1

    .line 13
    move-object v0, p1

    .line 14
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 16
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/k1;->N6()V

    .line 19
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/k1;->K6()V

    .line 22
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/k1;->f9()V

    .line 25
    :cond_1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 27
    array-length v0, v0

    .line 28
    const/4 v1, 0x0

    .line 29
    :goto_0
    if-ge v1, v0, :cond_5

    .line 31
    invoke-direct {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->v0(I)I

    .line 34
    move-result v2

    .line 35
    const v3, 0xfffff

    .line 38
    and-int/2addr v3, v2

    .line 39
    int-to-long v3, v3

    .line 40
    invoke-static {v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u0(I)I

    .line 43
    move-result v2

    .line 44
    const/16 v5, 0x9

    .line 46
    if-eq v2, v5, :cond_3

    .line 48
    const/16 v5, 0x3c

    .line 50
    if-eq v2, v5, :cond_2

    .line 52
    const/16 v5, 0x44

    .line 54
    if-eq v2, v5, :cond_2

    .line 56
    packed-switch v2, :pswitch_data_0

    .line 59
    goto :goto_1

    .line 60
    :pswitch_0
    sget-object v2, Lcom/google/crypto/tink/shaded/protobuf/r2;->G:Lsun/misc/Unsafe;

    .line 62
    invoke-virtual {v2, p1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 65
    move-result-object v5

    .line 66
    if-eqz v5, :cond_4

    .line 68
    iget-object v6, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->q:Lcom/google/crypto/tink/shaded/protobuf/j2;

    .line 70
    invoke-interface {v6, v5}, Lcom/google/crypto/tink/shaded/protobuf/j2;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    move-result-object v5

    .line 74
    invoke-virtual {v2, p1, v3, v4, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 77
    goto :goto_1

    .line 78
    :pswitch_1
    iget-object v2, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->n:Lcom/google/crypto/tink/shaded/protobuf/a2;

    .line 80
    invoke-interface {v2, p1, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/a2;->b(Ljava/lang/Object;J)V

    .line 83
    goto :goto_1

    .line 84
    :cond_2
    iget-object v2, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 86
    aget v2, v2, v1

    .line 88
    invoke-direct {p0, p1, v2, v1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    .line 91
    move-result v2

    .line 92
    if-eqz v2, :cond_4

    .line 94
    invoke-direct {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 97
    move-result-object v2

    .line 98
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/r2;->G:Lsun/misc/Unsafe;

    .line 100
    invoke-virtual {v5, p1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 103
    move-result-object v3

    .line 104
    invoke-interface {v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/o3;->c(Ljava/lang/Object;)V

    .line 107
    goto :goto_1

    .line 108
    :cond_3
    :pswitch_2
    invoke-direct {p0, p1, v1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->A(Ljava/lang/Object;I)Z

    .line 111
    move-result v2

    .line 112
    if-eqz v2, :cond_4

    .line 114
    invoke-direct {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 117
    move-result-object v2

    .line 118
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/r2;->G:Lsun/misc/Unsafe;

    .line 120
    invoke-virtual {v5, p1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 123
    move-result-object v3

    .line 124
    invoke-interface {v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/o3;->c(Ljava/lang/Object;)V

    .line 127
    :cond_4
    :goto_1
    add-int/lit8 v1, v1, 0x3

    .line 129
    goto :goto_0

    .line 130
    :cond_5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->o:Lcom/google/crypto/tink/shaded/protobuf/n4;

    .line 132
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/n4;->j(Ljava/lang/Object;)V

    .line 135
    iget-boolean v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->f:Z

    .line 137
    if-eqz v0, :cond_6

    .line 139
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->p:Lcom/google/crypto/tink/shaded/protobuf/v0;

    .line 141
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/v0;->f(Ljava/lang/Object;)V

    .line 144
    :cond_6
    :goto_2
    return-void

    .line 56
    :pswitch_data_0
    .packed-switch 0x11
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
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

.method public d(Ljava/lang/Object;)I
    .locals 17
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "message"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)I"
        }
    .end annotation

    .prologue
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    .line 1
    sget-object v6, Lcom/google/crypto/tink/shaded/protobuf/r2;->G:Lsun/misc/Unsafe;

    const/4 v7, 0x0

    const v8, 0xfffff

    move v2, v7

    move v4, v2

    move v9, v4

    move v3, v8

    .line 2
    :goto_0
    iget-object v5, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    array-length v5, v5

    if-ge v2, v5, :cond_17

    .line 3
    invoke-direct {v0, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->v0(I)I

    move-result v5

    .line 4
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u0(I)I

    move-result v10

    .line 5
    iget-object v11, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    aget v12, v11, v2

    add-int/lit8 v13, v2, 0x2

    .line 6
    aget v11, v11, v13

    and-int v13, v11, v8

    const/16 v14, 0x11

    const/4 v15, 0x1

    if-gt v10, v14, :cond_2

    if-eq v13, v3, :cond_1

    if-ne v13, v8, :cond_0

    move v4, v7

    goto :goto_1

    :cond_0
    int-to-long v3, v13

    .line 7
    invoke-virtual {v6, v1, v3, v4}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v3

    move v4, v3

    :goto_1
    move v3, v13

    :cond_1
    ushr-int/lit8 v11, v11, 0x14

    shl-int v11, v15, v11

    goto :goto_2

    :cond_2
    move v11, v7

    :goto_2
    and-int/2addr v5, v8

    move/from16 v16, v9

    int-to-long v8, v5

    .line 8
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/f1;->DOUBLE_LIST_PACKED:Lcom/google/crypto/tink/shaded/protobuf/f1;

    .line 9
    invoke-virtual {v5}, Lcom/google/crypto/tink/shaded/protobuf/f1;->id()I

    move-result v5

    if-lt v10, v5, :cond_3

    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/f1;->SINT64_LIST_PACKED:Lcom/google/crypto/tink/shaded/protobuf/f1;

    .line 10
    invoke-virtual {v5}, Lcom/google/crypto/tink/shaded/protobuf/f1;->id()I

    move-result v5

    if-gt v10, v5, :cond_3

    goto :goto_3

    :cond_3
    move v13, v7

    :goto_3
    const/4 v5, 0x0

    const-wide/16 v14, 0x0

    packed-switch v10, :pswitch_data_0

    goto/16 :goto_c

    .line 11
    :pswitch_0
    invoke-direct {v0, v1, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_16

    .line 12
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 13
    invoke-direct {v0, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    move-result-object v8

    .line 14
    invoke-static {v12, v5, v8}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->t0(ILcom/google/crypto/tink/shaded/protobuf/o2;Lcom/google/crypto/tink/shaded/protobuf/o3;)I

    move-result v5

    :goto_4
    add-int v9, v16, v5

    goto/16 :goto_d

    .line 15
    :pswitch_1
    invoke-direct {v0, v1, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_16

    .line 16
    invoke-static {v1, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/r2;->b0(Ljava/lang/Object;J)J

    move-result-wide v8

    invoke-static {v12, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->T0(IJ)I

    move-result v5

    :goto_5
    add-int v9, v5, v16

    goto/16 :goto_d

    .line 17
    :pswitch_2
    invoke-direct {v0, v1, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_16

    .line 18
    invoke-static {v1, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/r2;->a0(Ljava/lang/Object;J)I

    move-result v5

    invoke-static {v12, v5}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->R0(II)I

    move-result v5

    goto :goto_5

    .line 19
    :pswitch_3
    invoke-direct {v0, v1, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_16

    .line 20
    invoke-static {v12, v14, v15}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->P0(IJ)I

    move-result v5

    goto :goto_5

    .line 21
    :pswitch_4
    invoke-direct {v0, v1, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_16

    .line 22
    invoke-static {v12, v7}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->N0(II)I

    move-result v5

    goto :goto_5

    .line 23
    :pswitch_5
    invoke-direct {v0, v1, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_16

    .line 24
    invoke-static {v1, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/r2;->a0(Ljava/lang/Object;J)I

    move-result v5

    invoke-static {v12, v5}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->k0(II)I

    move-result v5

    goto :goto_5

    .line 25
    :pswitch_6
    invoke-direct {v0, v1, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_16

    .line 26
    invoke-static {v1, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/r2;->a0(Ljava/lang/Object;J)I

    move-result v5

    invoke-static {v12, v5}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->Y0(II)I

    move-result v5

    goto :goto_5

    .line 27
    :pswitch_7
    invoke-direct {v0, v1, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_16

    .line 28
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 29
    invoke-static {v12, v5}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->g0(ILcom/google/crypto/tink/shaded/protobuf/u;)I

    move-result v5

    goto :goto_5

    .line 30
    :pswitch_8
    invoke-direct {v0, v1, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_16

    .line 31
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    .line 32
    invoke-direct {v0, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    move-result-object v8

    invoke-static {v12, v5, v8}, Lcom/google/crypto/tink/shaded/protobuf/q3;->p(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;)I

    move-result v5

    goto :goto_4

    .line 33
    :pswitch_9
    invoke-direct {v0, v1, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_16

    .line 34
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    .line 35
    instance-of v8, v5, Lcom/google/crypto/tink/shaded/protobuf/u;

    if-eqz v8, :cond_4

    .line 36
    check-cast v5, Lcom/google/crypto/tink/shaded/protobuf/u;

    invoke-static {v12, v5}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->g0(ILcom/google/crypto/tink/shaded/protobuf/u;)I

    move-result v5

    :goto_6
    add-int v5, v5, v16

    move v9, v5

    goto/16 :goto_d

    .line 37
    :cond_4
    check-cast v5, Ljava/lang/String;

    invoke-static {v12, v5}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->V0(ILjava/lang/String;)I

    move-result v5

    goto :goto_6

    .line 38
    :pswitch_a
    invoke-direct {v0, v1, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_16

    const/4 v5, 0x1

    .line 39
    invoke-static {v12, v5}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->a0(IZ)I

    move-result v5

    goto/16 :goto_5

    .line 40
    :pswitch_b
    invoke-direct {v0, v1, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_16

    .line 41
    invoke-static {v12, v7}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->m0(II)I

    move-result v5

    goto/16 :goto_5

    .line 42
    :pswitch_c
    invoke-direct {v0, v1, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_16

    .line 43
    invoke-static {v12, v14, v15}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->o0(IJ)I

    move-result v5

    goto/16 :goto_5

    .line 44
    :pswitch_d
    invoke-direct {v0, v1, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_16

    .line 45
    invoke-static {v1, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/r2;->a0(Ljava/lang/Object;J)I

    move-result v5

    invoke-static {v12, v5}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->w0(II)I

    move-result v5

    goto/16 :goto_5

    .line 46
    :pswitch_e
    invoke-direct {v0, v1, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_16

    .line 47
    invoke-static {v1, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/r2;->b0(Ljava/lang/Object;J)J

    move-result-wide v8

    invoke-static {v12, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->a1(IJ)I

    move-result v5

    goto/16 :goto_5

    .line 48
    :pswitch_f
    invoke-direct {v0, v1, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_16

    .line 49
    invoke-static {v1, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/r2;->b0(Ljava/lang/Object;J)J

    move-result-wide v8

    invoke-static {v12, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->y0(IJ)I

    move-result v5

    goto/16 :goto_5

    .line 50
    :pswitch_10
    invoke-direct {v0, v1, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v8

    if-eqz v8, :cond_16

    .line 51
    invoke-static {v12, v5}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->q0(IF)I

    move-result v5

    goto/16 :goto_5

    .line 52
    :pswitch_11
    invoke-direct {v0, v1, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_16

    const-wide/16 v8, 0x0

    .line 53
    invoke-static {v12, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->i0(ID)I

    move-result v5

    goto/16 :goto_5

    .line 54
    :pswitch_12
    iget-object v5, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->q:Lcom/google/crypto/tink/shaded/protobuf/j2;

    .line 55
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v8

    invoke-direct {v0, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->t(I)Ljava/lang/Object;

    move-result-object v9

    .line 56
    invoke-interface {v5, v12, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/j2;->d(ILjava/lang/Object;Ljava/lang/Object;)I

    move-result v5

    goto/16 :goto_4

    .line 57
    :pswitch_13
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 58
    invoke-direct {v0, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    move-result-object v8

    .line 59
    invoke-static {v12, v5, v8}, Lcom/google/crypto/tink/shaded/protobuf/q3;->k(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/o3;)I

    move-result v5

    goto/16 :goto_4

    .line 60
    :pswitch_14
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 61
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/q3;->v(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_16

    .line 62
    iget-boolean v8, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->i:Z

    if-eqz v8, :cond_5

    int-to-long v8, v13

    .line 63
    invoke-virtual {v6, v1, v8, v9, v5}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 64
    :cond_5
    invoke-static {v12}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->X0(I)I

    move-result v8

    .line 65
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->Z0(I)I

    move-result v9

    :goto_7
    add-int/2addr v9, v8

    add-int/2addr v9, v5

    add-int v9, v9, v16

    goto/16 :goto_d

    .line 66
    :pswitch_15
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 67
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/q3;->t(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_16

    .line 68
    iget-boolean v8, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->i:Z

    if-eqz v8, :cond_6

    int-to-long v8, v13

    .line 69
    invoke-virtual {v6, v1, v8, v9, v5}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 70
    :cond_6
    invoke-static {v12}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->X0(I)I

    move-result v8

    .line 71
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->Z0(I)I

    move-result v9

    goto :goto_7

    .line 72
    :pswitch_16
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 73
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/q3;->i(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_16

    .line 74
    iget-boolean v8, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->i:Z

    if-eqz v8, :cond_7

    int-to-long v8, v13

    .line 75
    invoke-virtual {v6, v1, v8, v9, v5}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 76
    :cond_7
    invoke-static {v12}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->X0(I)I

    move-result v8

    .line 77
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->Z0(I)I

    move-result v9

    goto :goto_7

    .line 78
    :pswitch_17
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 79
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/q3;->g(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_16

    .line 80
    iget-boolean v8, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->i:Z

    if-eqz v8, :cond_8

    int-to-long v8, v13

    .line 81
    invoke-virtual {v6, v1, v8, v9, v5}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 82
    :cond_8
    invoke-static {v12}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->X0(I)I

    move-result v8

    .line 83
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->Z0(I)I

    move-result v9

    goto :goto_7

    .line 84
    :pswitch_18
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 85
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/q3;->e(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_16

    .line 86
    iget-boolean v8, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->i:Z

    if-eqz v8, :cond_9

    int-to-long v8, v13

    .line 87
    invoke-virtual {v6, v1, v8, v9, v5}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 88
    :cond_9
    invoke-static {v12}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->X0(I)I

    move-result v8

    .line 89
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->Z0(I)I

    move-result v9

    goto :goto_7

    .line 90
    :pswitch_19
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 91
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/q3;->y(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_16

    .line 92
    iget-boolean v8, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->i:Z

    if-eqz v8, :cond_a

    int-to-long v8, v13

    .line 93
    invoke-virtual {v6, v1, v8, v9, v5}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 94
    :cond_a
    invoke-static {v12}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->X0(I)I

    move-result v8

    .line 95
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->Z0(I)I

    move-result v9

    goto/16 :goto_7

    .line 96
    :pswitch_1a
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 97
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/q3;->b(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_16

    .line 98
    iget-boolean v8, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->i:Z

    if-eqz v8, :cond_b

    int-to-long v8, v13

    .line 99
    invoke-virtual {v6, v1, v8, v9, v5}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 100
    :cond_b
    invoke-static {v12}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->X0(I)I

    move-result v8

    .line 101
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->Z0(I)I

    move-result v9

    goto/16 :goto_7

    .line 102
    :pswitch_1b
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 103
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/q3;->g(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_16

    .line 104
    iget-boolean v8, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->i:Z

    if-eqz v8, :cond_c

    int-to-long v8, v13

    .line 105
    invoke-virtual {v6, v1, v8, v9, v5}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 106
    :cond_c
    invoke-static {v12}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->X0(I)I

    move-result v8

    .line 107
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->Z0(I)I

    move-result v9

    goto/16 :goto_7

    .line 108
    :pswitch_1c
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 109
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/q3;->i(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_16

    .line 110
    iget-boolean v8, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->i:Z

    if-eqz v8, :cond_d

    int-to-long v8, v13

    .line 111
    invoke-virtual {v6, v1, v8, v9, v5}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 112
    :cond_d
    invoke-static {v12}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->X0(I)I

    move-result v8

    .line 113
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->Z0(I)I

    move-result v9

    goto/16 :goto_7

    .line 114
    :pswitch_1d
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 115
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/q3;->m(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_16

    .line 116
    iget-boolean v8, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->i:Z

    if-eqz v8, :cond_e

    int-to-long v8, v13

    .line 117
    invoke-virtual {v6, v1, v8, v9, v5}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 118
    :cond_e
    invoke-static {v12}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->X0(I)I

    move-result v8

    .line 119
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->Z0(I)I

    move-result v9

    goto/16 :goto_7

    .line 120
    :pswitch_1e
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 121
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/q3;->A(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_16

    .line 122
    iget-boolean v8, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->i:Z

    if-eqz v8, :cond_f

    int-to-long v8, v13

    .line 123
    invoke-virtual {v6, v1, v8, v9, v5}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 124
    :cond_f
    invoke-static {v12}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->X0(I)I

    move-result v8

    .line 125
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->Z0(I)I

    move-result v9

    goto/16 :goto_7

    .line 126
    :pswitch_1f
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 127
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/q3;->o(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_16

    .line 128
    iget-boolean v8, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->i:Z

    if-eqz v8, :cond_10

    int-to-long v8, v13

    .line 129
    invoke-virtual {v6, v1, v8, v9, v5}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 130
    :cond_10
    invoke-static {v12}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->X0(I)I

    move-result v8

    .line 131
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->Z0(I)I

    move-result v9

    goto/16 :goto_7

    .line 132
    :pswitch_20
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 133
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/q3;->g(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_16

    .line 134
    iget-boolean v8, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->i:Z

    if-eqz v8, :cond_11

    int-to-long v8, v13

    .line 135
    invoke-virtual {v6, v1, v8, v9, v5}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 136
    :cond_11
    invoke-static {v12}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->X0(I)I

    move-result v8

    .line 137
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->Z0(I)I

    move-result v9

    goto/16 :goto_7

    .line 138
    :pswitch_21
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 139
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/q3;->i(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_16

    .line 140
    iget-boolean v8, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->i:Z

    if-eqz v8, :cond_12

    int-to-long v8, v13

    .line 141
    invoke-virtual {v6, v1, v8, v9, v5}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 142
    :cond_12
    invoke-static {v12}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->X0(I)I

    move-result v8

    .line 143
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->Z0(I)I

    move-result v9

    goto/16 :goto_7

    .line 144
    :pswitch_22
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 145
    invoke-static {v12, v5, v7}, Lcom/google/crypto/tink/shaded/protobuf/q3;->u(ILjava/util/List;Z)I

    move-result v5

    goto/16 :goto_4

    .line 146
    :pswitch_23
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 147
    invoke-static {v12, v5, v7}, Lcom/google/crypto/tink/shaded/protobuf/q3;->s(ILjava/util/List;Z)I

    move-result v5

    goto/16 :goto_4

    .line 148
    :pswitch_24
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 149
    invoke-static {v12, v5, v7}, Lcom/google/crypto/tink/shaded/protobuf/q3;->h(ILjava/util/List;Z)I

    move-result v5

    goto/16 :goto_4

    .line 150
    :pswitch_25
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 151
    invoke-static {v12, v5, v7}, Lcom/google/crypto/tink/shaded/protobuf/q3;->f(ILjava/util/List;Z)I

    move-result v5

    goto/16 :goto_4

    .line 152
    :pswitch_26
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 153
    invoke-static {v12, v5, v7}, Lcom/google/crypto/tink/shaded/protobuf/q3;->d(ILjava/util/List;Z)I

    move-result v5

    goto/16 :goto_4

    .line 154
    :pswitch_27
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 155
    invoke-static {v12, v5, v7}, Lcom/google/crypto/tink/shaded/protobuf/q3;->x(ILjava/util/List;Z)I

    move-result v5

    goto/16 :goto_4

    .line 156
    :pswitch_28
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 157
    invoke-static {v12, v5}, Lcom/google/crypto/tink/shaded/protobuf/q3;->c(ILjava/util/List;)I

    move-result v5

    goto/16 :goto_4

    .line 158
    :pswitch_29
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-direct {v0, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    move-result-object v8

    .line 159
    invoke-static {v12, v5, v8}, Lcom/google/crypto/tink/shaded/protobuf/q3;->r(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/o3;)I

    move-result v5

    goto/16 :goto_4

    .line 160
    :pswitch_2a
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v12, v5}, Lcom/google/crypto/tink/shaded/protobuf/q3;->w(ILjava/util/List;)I

    move-result v5

    goto/16 :goto_4

    .line 161
    :pswitch_2b
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 162
    invoke-static {v12, v5, v7}, Lcom/google/crypto/tink/shaded/protobuf/q3;->a(ILjava/util/List;Z)I

    move-result v5

    goto/16 :goto_4

    .line 163
    :pswitch_2c
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 164
    invoke-static {v12, v5, v7}, Lcom/google/crypto/tink/shaded/protobuf/q3;->f(ILjava/util/List;Z)I

    move-result v5

    goto/16 :goto_4

    .line 165
    :pswitch_2d
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 166
    invoke-static {v12, v5, v7}, Lcom/google/crypto/tink/shaded/protobuf/q3;->h(ILjava/util/List;Z)I

    move-result v5

    goto/16 :goto_4

    .line 167
    :pswitch_2e
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 168
    invoke-static {v12, v5, v7}, Lcom/google/crypto/tink/shaded/protobuf/q3;->l(ILjava/util/List;Z)I

    move-result v5

    goto/16 :goto_4

    .line 169
    :pswitch_2f
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 170
    invoke-static {v12, v5, v7}, Lcom/google/crypto/tink/shaded/protobuf/q3;->z(ILjava/util/List;Z)I

    move-result v5

    goto/16 :goto_4

    .line 171
    :pswitch_30
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 172
    invoke-static {v12, v5, v7}, Lcom/google/crypto/tink/shaded/protobuf/q3;->n(ILjava/util/List;Z)I

    move-result v5

    goto/16 :goto_4

    .line 173
    :pswitch_31
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 174
    invoke-static {v12, v5, v7}, Lcom/google/crypto/tink/shaded/protobuf/q3;->f(ILjava/util/List;Z)I

    move-result v5

    goto/16 :goto_4

    .line 175
    :pswitch_32
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 176
    invoke-static {v12, v5, v7}, Lcom/google/crypto/tink/shaded/protobuf/q3;->h(ILjava/util/List;Z)I

    move-result v5

    goto/16 :goto_4

    :pswitch_33
    move v5, v11

    .line 177
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_16

    .line 178
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 179
    invoke-direct {v0, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    move-result-object v8

    .line 180
    invoke-static {v12, v5, v8}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->t0(ILcom/google/crypto/tink/shaded/protobuf/o2;Lcom/google/crypto/tink/shaded/protobuf/o3;)I

    move-result v5

    goto/16 :goto_4

    :pswitch_34
    move v5, v11

    .line 181
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_13

    .line 182
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    move-result-wide v8

    invoke-static {v12, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->T0(IJ)I

    move-result v0

    :goto_8
    add-int v9, v0, v16

    :goto_9
    move-object/from16 v0, p0

    goto/16 :goto_d

    :cond_13
    move-object/from16 v0, p0

    goto/16 :goto_c

    :pswitch_35
    move v5, v11

    .line 183
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_13

    .line 184
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v0

    invoke-static {v12, v0}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->R0(II)I

    move-result v0

    goto :goto_8

    :pswitch_36
    move v5, v11

    .line 185
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_14

    .line 186
    invoke-static {v12, v14, v15}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->P0(IJ)I

    move-result v0

    :goto_a
    add-int v9, v0, v16

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    goto/16 :goto_d

    :cond_14
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    goto/16 :goto_c

    :pswitch_37
    move v5, v11

    .line 187
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_14

    .line 188
    invoke-static {v12, v7}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->N0(II)I

    move-result v0

    goto :goto_a

    :pswitch_38
    move v5, v11

    .line 189
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_13

    .line 190
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v0

    invoke-static {v12, v0}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->k0(II)I

    move-result v0

    goto :goto_8

    :pswitch_39
    move v5, v11

    .line 191
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_13

    .line 192
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v0

    invoke-static {v12, v0}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->Y0(II)I

    move-result v0

    goto :goto_8

    :pswitch_3a
    move v5, v11

    .line 193
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_13

    .line 194
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 195
    invoke-static {v12, v0}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->g0(ILcom/google/crypto/tink/shaded/protobuf/u;)I

    move-result v0

    goto :goto_8

    :pswitch_3b
    move v5, v11

    .line 196
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_16

    .line 197
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    .line 198
    invoke-direct {v0, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    move-result-object v8

    invoke-static {v12, v5, v8}, Lcom/google/crypto/tink/shaded/protobuf/q3;->p(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;)I

    move-result v5

    goto/16 :goto_4

    :pswitch_3c
    move v5, v11

    .line 199
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_13

    .line 200
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v0

    .line 201
    instance-of v5, v0, Lcom/google/crypto/tink/shaded/protobuf/u;

    if-eqz v5, :cond_15

    .line 202
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/u;

    invoke-static {v12, v0}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->g0(ILcom/google/crypto/tink/shaded/protobuf/u;)I

    move-result v0

    :goto_b
    add-int v0, v0, v16

    move v9, v0

    goto/16 :goto_9

    .line 203
    :cond_15
    check-cast v0, Ljava/lang/String;

    invoke-static {v12, v0}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->V0(ILjava/lang/String;)I

    move-result v0

    goto :goto_b

    :pswitch_3d
    move v5, v11

    .line 204
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_14

    const/4 v5, 0x1

    .line 205
    invoke-static {v12, v5}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->a0(IZ)I

    move-result v0

    goto/16 :goto_a

    :pswitch_3e
    move v5, v11

    .line 206
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_14

    .line 207
    invoke-static {v12, v7}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->m0(II)I

    move-result v0

    goto/16 :goto_a

    :pswitch_3f
    move v5, v11

    .line 208
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_14

    .line 209
    invoke-static {v12, v14, v15}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->o0(IJ)I

    move-result v0

    goto/16 :goto_a

    :pswitch_40
    move v5, v11

    .line 210
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_13

    .line 211
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v0

    invoke-static {v12, v0}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->w0(II)I

    move-result v0

    goto/16 :goto_8

    :pswitch_41
    move v5, v11

    .line 212
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_13

    .line 213
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    move-result-wide v8

    invoke-static {v12, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->a1(IJ)I

    move-result v0

    goto/16 :goto_8

    :pswitch_42
    move v5, v11

    .line 214
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_13

    .line 215
    invoke-virtual {v6, v1, v8, v9}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    move-result-wide v8

    invoke-static {v12, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->y0(IJ)I

    move-result v0

    goto/16 :goto_8

    :pswitch_43
    move v8, v5

    move v5, v11

    .line 216
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_14

    .line 217
    invoke-static {v12, v8}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->q0(IF)I

    move-result v0

    goto/16 :goto_a

    :pswitch_44
    move v5, v11

    .line 218
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->B(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_16

    const-wide/16 v8, 0x0

    .line 219
    invoke-static {v12, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->i0(ID)I

    move-result v5

    goto/16 :goto_5

    :cond_16
    :goto_c
    move/from16 v9, v16

    :goto_d
    add-int/lit8 v2, v2, 0x3

    const v8, 0xfffff

    goto/16 :goto_0

    :cond_17
    move/from16 v16, v9

    .line 220
    iget-object v2, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->o:Lcom/google/crypto/tink/shaded/protobuf/n4;

    invoke-direct {v0, v2, v1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->x(Lcom/google/crypto/tink/shaded/protobuf/n4;Ljava/lang/Object;)I

    move-result v2

    add-int v9, v16, v2

    .line 221
    iget-boolean v2, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->f:Z

    if-eqz v2, :cond_18

    .line 222
    iget-object v2, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->p:Lcom/google/crypto/tink/shaded/protobuf/v0;

    invoke-virtual {v2, v1}, Lcom/google/crypto/tink/shaded/protobuf/v0;->c(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/e1;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/e1;->z()I

    move-result v1

    add-int/2addr v9, v1

    :cond_18
    return v9

    .line 10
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

.method d0(Ljava/lang/Object;[BIIILcom/google/crypto/tink/shaded/protobuf/l$b;)I
    .locals 26
    .annotation build Lcom/google/crypto/tink/shaded/protobuf/x;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "message",
            "data",
            "position",
            "limit",
            "endDelimited",
            "registers"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;[BIII",
            "Lcom/google/crypto/tink/shaded/protobuf/l$b;",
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
    move-object/from16 v2, p2

    .line 7
    move/from16 v4, p4

    .line 9
    move/from16 v15, p5

    .line 11
    move-object/from16 v7, p6

    .line 13
    invoke-static {v1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->k(Ljava/lang/Object;)V

    .line 16
    sget-object v9, Lcom/google/crypto/tink/shaded/protobuf/r2;->G:Lsun/misc/Unsafe;

    .line 18
    const/16 v16, 0x0

    .line 20
    const/4 v11, -0x1

    .line 21
    move/from16 v3, p3

    .line 23
    move v5, v11

    .line 24
    move/from16 v6, v16

    .line 26
    move v12, v6

    .line 27
    move v13, v12

    .line 28
    const v8, 0xfffff

    .line 31
    :goto_0
    if-ge v3, v4, :cond_20

    .line 33
    add-int/lit8 v13, v3, 0x1

    .line 35
    aget-byte v3, v2, v3

    .line 37
    if-gez v3, :cond_0

    .line 39
    invoke-static {v3, v2, v13, v7}, Lcom/google/crypto/tink/shaded/protobuf/l;->I(I[BILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 42
    move-result v13

    .line 43
    iget v3, v7, Lcom/google/crypto/tink/shaded/protobuf/l$b;->a:I

    .line 45
    :cond_0
    move/from16 v25, v13

    .line 47
    move v13, v3

    .line 48
    move/from16 v3, v25

    .line 50
    ushr-int/lit8 v14, v13, 0x3

    .line 52
    and-int/lit8 v7, v13, 0x7

    .line 54
    const v17, 0xfffff

    .line 57
    const/4 v10, 0x3

    .line 58
    if-le v14, v5, :cond_1

    .line 60
    div-int/2addr v6, v10

    .line 61
    invoke-direct {v0, v14, v6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->h0(II)I

    .line 64
    move-result v5

    .line 65
    goto :goto_1

    .line 66
    :cond_1
    invoke-direct {v0, v14}, Lcom/google/crypto/tink/shaded/protobuf/r2;->g0(I)I

    .line 69
    move-result v5

    .line 70
    :goto_1
    if-ne v5, v11, :cond_2

    .line 72
    move v2, v3

    .line 73
    move/from16 v17, v8

    .line 75
    move-object/from16 v24, v9

    .line 77
    move/from16 v19, v11

    .line 79
    move v5, v13

    .line 80
    move v9, v14

    .line 81
    move/from16 v11, v16

    .line 83
    move-object/from16 v13, p6

    .line 85
    :goto_2
    move-object v8, v0

    .line 86
    goto/16 :goto_1c

    .line 88
    :cond_2
    iget-object v6, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 90
    add-int/lit8 v18, v5, 0x1

    .line 92
    aget v6, v6, v18

    .line 94
    move/from16 v18, v11

    .line 96
    invoke-static {v6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u0(I)I

    .line 99
    move-result v11

    .line 100
    and-int v10, v6, v17

    .line 102
    move/from16 v19, v3

    .line 104
    int-to-long v2, v10

    .line 105
    const/16 v10, 0x11

    .line 107
    move-wide/from16 v20, v2

    .line 109
    if-gt v11, v10, :cond_13

    .line 111
    iget-object v3, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 113
    add-int/lit8 v10, v5, 0x2

    .line 115
    aget v3, v3, v10

    .line 117
    ushr-int/lit8 v10, v3, 0x14

    .line 119
    const/4 v2, 0x1

    .line 120
    shl-int v10, v2, v10

    .line 122
    and-int v3, v3, v17

    .line 124
    move/from16 v22, v10

    .line 126
    if-eq v3, v8, :cond_5

    .line 128
    move/from16 v10, v17

    .line 130
    if-eq v8, v10, :cond_3

    .line 132
    move/from16 v23, v3

    .line 134
    int-to-long v2, v8

    .line 135
    invoke-virtual {v9, v1, v2, v3, v12}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 138
    move/from16 v2, v23

    .line 140
    goto :goto_3

    .line 141
    :cond_3
    move v2, v3

    .line 142
    :goto_3
    if-ne v2, v10, :cond_4

    .line 144
    move v3, v11

    .line 145
    move/from16 v8, v16

    .line 147
    goto :goto_4

    .line 148
    :cond_4
    move v3, v11

    .line 149
    int-to-long v10, v2

    .line 150
    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 153
    move-result v8

    .line 154
    :goto_4
    move v10, v2

    .line 155
    move v12, v8

    .line 156
    goto :goto_5

    .line 157
    :cond_5
    move v3, v11

    .line 158
    move v10, v8

    .line 159
    :goto_5
    const/4 v2, 0x5

    .line 160
    packed-switch v3, :pswitch_data_0

    .line 163
    move-object/from16 v8, p6

    .line 165
    move v11, v5

    .line 166
    :goto_6
    move-object v4, v9

    .line 167
    move/from16 p3, v10

    .line 169
    move/from16 v10, v19

    .line 171
    move-object/from16 v9, p2

    .line 173
    goto/16 :goto_15

    .line 175
    :pswitch_0
    const/4 v2, 0x3

    .line 176
    if-ne v7, v2, :cond_6

    .line 178
    invoke-direct {v0, v1, v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->Q(Ljava/lang/Object;I)Ljava/lang/Object;

    .line 181
    move-result-object v2

    .line 182
    shl-int/lit8 v3, v14, 0x3

    .line 184
    or-int/lit8 v7, v3, 0x4

    .line 186
    invoke-direct {v0, v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 189
    move-result-object v3

    .line 190
    move-object/from16 v8, p6

    .line 192
    move v6, v4

    .line 193
    move v11, v5

    .line 194
    move/from16 v5, v19

    .line 196
    move-object/from16 v4, p2

    .line 198
    invoke-static/range {v2 .. v8}, Lcom/google/crypto/tink/shaded/protobuf/l;->O(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;[BIIILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 201
    move-result v3

    .line 202
    move-object/from16 v25, v4

    .line 204
    move-object v4, v2

    .line 205
    move-object v2, v8

    .line 206
    move-object/from16 v8, v25

    .line 208
    invoke-direct {v0, v1, v11, v4}, Lcom/google/crypto/tink/shaded/protobuf/r2;->s0(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 211
    or-int v12, v12, v22

    .line 213
    move/from16 v4, p4

    .line 215
    move-object v7, v2

    .line 216
    move-object v2, v8

    .line 217
    move v8, v10

    .line 218
    move v6, v11

    .line 219
    move v5, v14

    .line 220
    move/from16 v11, v18

    .line 222
    goto/16 :goto_0

    .line 224
    :cond_6
    move v11, v5

    .line 225
    move-object/from16 v8, p6

    .line 227
    goto :goto_6

    .line 228
    :pswitch_1
    move-object/from16 v8, p2

    .line 230
    move-object/from16 v2, p6

    .line 232
    move v11, v5

    .line 233
    move/from16 v3, v19

    .line 235
    if-nez v7, :cond_7

    .line 237
    invoke-static {v8, v3, v2}, Lcom/google/crypto/tink/shaded/protobuf/l;->M([BILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 240
    move-result v7

    .line 241
    iget-wide v3, v2, Lcom/google/crypto/tink/shaded/protobuf/l$b;->b:J

    .line 243
    invoke-static {v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/z;->d(J)J

    .line 246
    move-result-wide v5

    .line 247
    move-object v3, v2

    .line 248
    move-object v2, v1

    .line 249
    move-object v1, v9

    .line 250
    move-object v9, v3

    .line 251
    move-wide/from16 v3, v20

    .line 253
    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    .line 256
    move-object/from16 v25, v2

    .line 258
    move-object v2, v1

    .line 259
    move-object/from16 v1, v25

    .line 261
    or-int v12, v12, v22

    .line 263
    move/from16 v4, p4

    .line 265
    move v3, v7

    .line 266
    :goto_7
    move-object v7, v9

    .line 267
    move v6, v11

    .line 268
    move v5, v14

    .line 269
    move/from16 v11, v18

    .line 271
    move-object v9, v2

    .line 272
    move-object v2, v8

    .line 273
    :goto_8
    move v8, v10

    .line 274
    goto/16 :goto_0

    .line 276
    :cond_7
    move-object/from16 v25, v9

    .line 278
    move-object v9, v2

    .line 279
    move-object/from16 v2, v25

    .line 281
    :cond_8
    move-object/from16 p3, v9

    .line 283
    move-object v9, v8

    .line 284
    move-object/from16 v8, p3

    .line 286
    move-object v4, v2

    .line 287
    move/from16 p3, v10

    .line 289
    move v10, v3

    .line 290
    goto/16 :goto_15

    .line 292
    :pswitch_2
    move-object/from16 v8, p2

    .line 294
    move v11, v5

    .line 295
    move-object v2, v9

    .line 296
    move/from16 v3, v19

    .line 298
    move-wide/from16 v4, v20

    .line 300
    move-object/from16 v9, p6

    .line 302
    if-nez v7, :cond_8

    .line 304
    invoke-static {v8, v3, v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->J([BILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 307
    move-result v3

    .line 308
    iget v6, v9, Lcom/google/crypto/tink/shaded/protobuf/l$b;->a:I

    .line 310
    invoke-static {v6}, Lcom/google/crypto/tink/shaded/protobuf/z;->c(I)I

    .line 313
    move-result v6

    .line 314
    invoke-virtual {v2, v1, v4, v5, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 317
    :goto_9
    or-int v12, v12, v22

    .line 319
    :goto_a
    move/from16 v4, p4

    .line 321
    goto :goto_7

    .line 322
    :pswitch_3
    move-object/from16 v8, p2

    .line 324
    move v11, v5

    .line 325
    move-object v2, v9

    .line 326
    move/from16 v3, v19

    .line 328
    move-wide/from16 v4, v20

    .line 330
    move-object/from16 v9, p6

    .line 332
    if-nez v7, :cond_8

    .line 334
    invoke-static {v8, v3, v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->J([BILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 337
    move-result v3

    .line 338
    iget v7, v9, Lcom/google/crypto/tink/shaded/protobuf/l$b;->a:I

    .line 340
    move/from16 p3, v3

    .line 342
    invoke-direct {v0, v11}, Lcom/google/crypto/tink/shaded/protobuf/r2;->s(I)Lcom/google/crypto/tink/shaded/protobuf/r1$e;

    .line 345
    move-result-object v3

    .line 346
    invoke-static {v6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->D(I)Z

    .line 349
    move-result v6

    .line 350
    if-eqz v6, :cond_a

    .line 352
    if-eqz v3, :cond_a

    .line 354
    invoke-interface {v3, v7}, Lcom/google/crypto/tink/shaded/protobuf/r1$e;->a(I)Z

    .line 357
    move-result v3

    .line 358
    if-eqz v3, :cond_9

    .line 360
    goto :goto_c

    .line 361
    :cond_9
    invoke-static {v1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->v(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/o4;

    .line 364
    move-result-object v3

    .line 365
    int-to-long v4, v7

    .line 366
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 369
    move-result-object v4

    .line 370
    invoke-virtual {v3, v13, v4}, Lcom/google/crypto/tink/shaded/protobuf/o4;->r(ILjava/lang/Object;)V

    .line 373
    :goto_b
    move/from16 v3, p3

    .line 375
    goto :goto_a

    .line 376
    :cond_a
    :goto_c
    invoke-virtual {v2, v1, v4, v5, v7}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 379
    or-int v12, v12, v22

    .line 381
    goto :goto_b

    .line 382
    :pswitch_4
    move-object/from16 v8, p2

    .line 384
    move v11, v5

    .line 385
    move-object v2, v9

    .line 386
    move/from16 v3, v19

    .line 388
    move-wide/from16 v4, v20

    .line 390
    const/4 v6, 0x2

    .line 391
    move-object/from16 v9, p6

    .line 393
    if-ne v7, v6, :cond_8

    .line 395
    invoke-static {v8, v3, v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->c([BILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 398
    move-result v3

    .line 399
    iget-object v6, v9, Lcom/google/crypto/tink/shaded/protobuf/l$b;->c:Ljava/lang/Object;

    .line 401
    invoke-virtual {v2, v1, v4, v5, v6}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 404
    goto :goto_9

    .line 405
    :pswitch_5
    move-object/from16 v8, p2

    .line 407
    move v11, v5

    .line 408
    move-object v2, v9

    .line 409
    move/from16 v3, v19

    .line 411
    const/4 v6, 0x2

    .line 412
    move-object/from16 v9, p6

    .line 414
    if-ne v7, v6, :cond_b

    .line 416
    move-object v4, v1

    .line 417
    invoke-direct {v0, v4, v11}, Lcom/google/crypto/tink/shaded/protobuf/r2;->Q(Ljava/lang/Object;I)Ljava/lang/Object;

    .line 420
    move-result-object v1

    .line 421
    move-object v5, v2

    .line 422
    invoke-direct {v0, v11}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 425
    move-result-object v2

    .line 426
    move-object v6, v4

    .line 427
    move v4, v3

    .line 428
    move-object v3, v8

    .line 429
    move-object v8, v6

    .line 430
    move-object v6, v9

    .line 431
    move-object v9, v5

    .line 432
    move/from16 v5, p4

    .line 434
    invoke-static/range {v1 .. v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->P(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o3;[BIILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 437
    move-result v2

    .line 438
    move-object v4, v1

    .line 439
    move-object v1, v3

    .line 440
    move-object v3, v6

    .line 441
    invoke-direct {v0, v8, v11, v4}, Lcom/google/crypto/tink/shaded/protobuf/r2;->s0(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 444
    or-int v12, v12, v22

    .line 446
    move/from16 v4, p4

    .line 448
    move-object v7, v3

    .line 449
    move v6, v11

    .line 450
    move v5, v14

    .line 451
    move/from16 v11, v18

    .line 453
    move v3, v2

    .line 454
    move-object v2, v1

    .line 455
    move-object v1, v8

    .line 456
    goto/16 :goto_8

    .line 458
    :cond_b
    move-object/from16 v25, v8

    .line 460
    move-object v8, v1

    .line 461
    move-object/from16 v1, v25

    .line 463
    move-object/from16 v25, v9

    .line 465
    move-object v9, v2

    .line 466
    move v2, v3

    .line 467
    move-object/from16 v3, v25

    .line 469
    move-object v4, v9

    .line 470
    move/from16 p3, v10

    .line 472
    move-object v9, v1

    .line 473
    move v10, v2

    .line 474
    :goto_d
    move-object v1, v8

    .line 475
    move-object v8, v3

    .line 476
    goto/16 :goto_15

    .line 478
    :pswitch_6
    move-object/from16 v3, p6

    .line 480
    move-object v8, v1

    .line 481
    move v11, v5

    .line 482
    move/from16 p3, v10

    .line 484
    move/from16 v2, v19

    .line 486
    move-wide/from16 v4, v20

    .line 488
    const/4 v10, 0x2

    .line 489
    move-object/from16 v1, p2

    .line 491
    if-ne v7, v10, :cond_d

    .line 493
    invoke-static {v6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->z(I)Z

    .line 496
    move-result v6

    .line 497
    if-eqz v6, :cond_c

    .line 499
    invoke-static {v1, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/l;->G([BILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 502
    move-result v2

    .line 503
    goto :goto_e

    .line 504
    :cond_c
    invoke-static {v1, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/l;->D([BILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 507
    move-result v2

    .line 508
    :goto_e
    iget-object v6, v3, Lcom/google/crypto/tink/shaded/protobuf/l$b;->c:Ljava/lang/Object;

    .line 510
    invoke-virtual {v9, v8, v4, v5, v6}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 513
    :goto_f
    or-int v12, v12, v22

    .line 515
    move/from16 v4, p4

    .line 517
    move-object v7, v3

    .line 518
    move v6, v11

    .line 519
    move v5, v14

    .line 520
    move/from16 v11, v18

    .line 522
    move v3, v2

    .line 523
    move-object v2, v1

    .line 524
    move-object v1, v8

    .line 525
    :goto_10
    move/from16 v8, p3

    .line 527
    goto/16 :goto_0

    .line 529
    :cond_d
    move v10, v2

    .line 530
    :cond_e
    move-object v4, v9

    .line 531
    move-object v9, v1

    .line 532
    goto :goto_d

    .line 533
    :pswitch_7
    move-object/from16 v3, p6

    .line 535
    move-object v8, v1

    .line 536
    move v11, v5

    .line 537
    move/from16 p3, v10

    .line 539
    move/from16 v2, v19

    .line 541
    move-wide/from16 v4, v20

    .line 543
    move-object/from16 v1, p2

    .line 545
    if-nez v7, :cond_d

    .line 547
    invoke-static {v1, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/l;->M([BILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 550
    move-result v2

    .line 551
    iget-wide v6, v3, Lcom/google/crypto/tink/shaded/protobuf/l$b;->b:J

    .line 553
    const-wide/16 v19, 0x0

    .line 555
    cmp-long v6, v6, v19

    .line 557
    if-eqz v6, :cond_f

    .line 559
    const/4 v6, 0x1

    .line 560
    goto :goto_11

    .line 561
    :cond_f
    move/from16 v6, v16

    .line 563
    :goto_11
    invoke-static {v8, v4, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/s4;->a0(Ljava/lang/Object;JZ)V

    .line 566
    goto :goto_f

    .line 567
    :pswitch_8
    move-object/from16 v3, p6

    .line 569
    move-object v8, v1

    .line 570
    move v11, v5

    .line 571
    move/from16 p3, v10

    .line 573
    move/from16 v10, v19

    .line 575
    move-wide/from16 v4, v20

    .line 577
    move-object/from16 v1, p2

    .line 579
    if-ne v7, v2, :cond_e

    .line 581
    invoke-static {v1, v10}, Lcom/google/crypto/tink/shaded/protobuf/l;->i([BI)I

    .line 584
    move-result v2

    .line 585
    invoke-virtual {v9, v8, v4, v5, v2}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 588
    add-int/lit8 v2, v10, 0x4

    .line 590
    goto :goto_f

    .line 591
    :pswitch_9
    move-object/from16 v3, p6

    .line 593
    move-object v8, v1

    .line 594
    move v11, v5

    .line 595
    move/from16 p3, v10

    .line 597
    move/from16 v10, v19

    .line 599
    move-wide/from16 v4, v20

    .line 601
    const/4 v2, 0x1

    .line 602
    move-object/from16 v1, p2

    .line 604
    if-ne v7, v2, :cond_10

    .line 606
    move-wide/from16 v20, v4

    .line 608
    invoke-static {v1, v10}, Lcom/google/crypto/tink/shaded/protobuf/l;->k([BI)J

    .line 611
    move-result-wide v5

    .line 612
    move-object v2, v9

    .line 613
    move-object v9, v1

    .line 614
    move-object v1, v2

    .line 615
    move-object v2, v8

    .line 616
    move-object v8, v3

    .line 617
    move-wide/from16 v3, v20

    .line 619
    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    .line 622
    move-object/from16 v25, v2

    .line 624
    move-object v2, v1

    .line 625
    move-object/from16 v1, v25

    .line 627
    add-int/lit8 v3, v10, 0x8

    .line 629
    or-int v12, v12, v22

    .line 631
    move-object v4, v9

    .line 632
    move-object v9, v2

    .line 633
    move-object v2, v4

    .line 634
    move/from16 v4, p4

    .line 636
    :goto_12
    move-object v7, v8

    .line 637
    move v6, v11

    .line 638
    move v5, v14

    .line 639
    move/from16 v11, v18

    .line 641
    goto :goto_10

    .line 642
    :cond_10
    move-object v2, v9

    .line 643
    move-object v9, v1

    .line 644
    move-object v1, v8

    .line 645
    move-object v8, v3

    .line 646
    :cond_11
    move-object v4, v2

    .line 647
    goto/16 :goto_15

    .line 649
    :pswitch_a
    move-object/from16 v8, p6

    .line 651
    move v11, v5

    .line 652
    move-object v2, v9

    .line 653
    move/from16 p3, v10

    .line 655
    move/from16 v10, v19

    .line 657
    move-wide/from16 v3, v20

    .line 659
    move-object/from16 v9, p2

    .line 661
    if-nez v7, :cond_11

    .line 663
    invoke-static {v9, v10, v8}, Lcom/google/crypto/tink/shaded/protobuf/l;->J([BILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 666
    move-result v5

    .line 667
    iget v6, v8, Lcom/google/crypto/tink/shaded/protobuf/l$b;->a:I

    .line 669
    invoke-virtual {v2, v1, v3, v4, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 672
    or-int v12, v12, v22

    .line 674
    move-object v3, v9

    .line 675
    move-object v9, v2

    .line 676
    move-object v2, v3

    .line 677
    move/from16 v4, p4

    .line 679
    move v3, v5

    .line 680
    goto :goto_12

    .line 681
    :pswitch_b
    move-object/from16 v8, p6

    .line 683
    move v11, v5

    .line 684
    move-object v2, v9

    .line 685
    move/from16 p3, v10

    .line 687
    move/from16 v10, v19

    .line 689
    move-wide/from16 v3, v20

    .line 691
    move-object/from16 v9, p2

    .line 693
    if-nez v7, :cond_11

    .line 695
    invoke-static {v9, v10, v8}, Lcom/google/crypto/tink/shaded/protobuf/l;->M([BILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 698
    move-result v7

    .line 699
    iget-wide v5, v8, Lcom/google/crypto/tink/shaded/protobuf/l$b;->b:J

    .line 701
    move-object/from16 v25, v2

    .line 703
    move-object v2, v1

    .line 704
    move-object/from16 v1, v25

    .line 706
    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    .line 709
    move-object v4, v1

    .line 710
    move-object v1, v2

    .line 711
    or-int v12, v12, v22

    .line 713
    move v3, v7

    .line 714
    :goto_13
    move-object v7, v8

    .line 715
    move-object v2, v9

    .line 716
    move v6, v11

    .line 717
    move v5, v14

    .line 718
    move/from16 v11, v18

    .line 720
    move/from16 v8, p3

    .line 722
    move-object v9, v4

    .line 723
    move/from16 v4, p4

    .line 725
    goto/16 :goto_0

    .line 727
    :pswitch_c
    move-object/from16 v8, p6

    .line 729
    move v11, v5

    .line 730
    move-object v4, v9

    .line 731
    move/from16 p3, v10

    .line 733
    move/from16 v10, v19

    .line 735
    move-wide/from16 v5, v20

    .line 737
    move-object/from16 v9, p2

    .line 739
    if-ne v7, v2, :cond_12

    .line 741
    invoke-static {v9, v10}, Lcom/google/crypto/tink/shaded/protobuf/l;->i([BI)I

    .line 744
    move-result v2

    .line 745
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 748
    move-result v2

    .line 749
    invoke-static {v1, v5, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/s4;->l0(Ljava/lang/Object;JF)V

    .line 752
    add-int/lit8 v3, v10, 0x4

    .line 754
    :goto_14
    or-int v12, v12, v22

    .line 756
    goto :goto_13

    .line 757
    :pswitch_d
    move-object/from16 v8, p6

    .line 759
    move v11, v5

    .line 760
    move-object v4, v9

    .line 761
    move/from16 p3, v10

    .line 763
    move/from16 v10, v19

    .line 765
    move-wide/from16 v5, v20

    .line 767
    const/4 v2, 0x1

    .line 768
    move-object/from16 v9, p2

    .line 770
    if-ne v7, v2, :cond_12

    .line 772
    invoke-static {v9, v10}, Lcom/google/crypto/tink/shaded/protobuf/l;->k([BI)J

    .line 775
    move-result-wide v2

    .line 776
    invoke-static {v2, v3}, Ljava/lang/Double;->longBitsToDouble(J)D

    .line 779
    move-result-wide v2

    .line 780
    invoke-static {v1, v5, v6, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/s4;->j0(Ljava/lang/Object;JD)V

    .line 783
    add-int/lit8 v3, v10, 0x8

    .line 785
    goto :goto_14

    .line 786
    :cond_12
    :goto_15
    move/from16 v17, p3

    .line 788
    move-object/from16 v24, v4

    .line 790
    move v2, v10

    .line 791
    move v5, v13

    .line 792
    move v9, v14

    .line 793
    move/from16 v19, v18

    .line 795
    move-object v13, v8

    .line 796
    goto/16 :goto_2

    .line 798
    :cond_13
    move-object v4, v9

    .line 799
    move v3, v11

    .line 800
    move/from16 v17, v12

    .line 802
    move/from16 v10, v19

    .line 804
    move-object/from16 v9, p2

    .line 806
    move v11, v5

    .line 807
    move v5, v13

    .line 808
    move-wide/from16 v12, v20

    .line 810
    const/16 v2, 0x1b

    .line 812
    if-ne v3, v2, :cond_17

    .line 814
    const/4 v2, 0x2

    .line 815
    if-ne v7, v2, :cond_16

    .line 817
    invoke-virtual {v4, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 820
    move-result-object v2

    .line 821
    check-cast v2, Lcom/google/crypto/tink/shaded/protobuf/r1$l;

    .line 823
    invoke-interface {v2}, Lcom/google/crypto/tink/shaded/protobuf/r1$l;->b0()Z

    .line 826
    move-result v3

    .line 827
    if-nez v3, :cond_15

    .line 829
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 832
    move-result v3

    .line 833
    if-nez v3, :cond_14

    .line 835
    const/16 v3, 0xa

    .line 837
    goto :goto_16

    .line 838
    :cond_14
    mul-int/lit8 v3, v3, 0x2

    .line 840
    :goto_16
    invoke-interface {v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/r1$l;->a(I)Lcom/google/crypto/tink/shaded/protobuf/r1$l;

    .line 843
    move-result-object v2

    .line 844
    invoke-virtual {v4, v1, v12, v13, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 847
    :cond_15
    move-object v6, v2

    .line 848
    invoke-direct {v0, v11}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u(I)Lcom/google/crypto/tink/shaded/protobuf/o3;

    .line 851
    move-result-object v1

    .line 852
    move-object/from16 v7, p6

    .line 854
    move v2, v5

    .line 855
    move-object v3, v9

    .line 856
    move/from16 v5, p4

    .line 858
    move-object v9, v4

    .line 859
    move v4, v10

    .line 860
    invoke-static/range {v1 .. v7}, Lcom/google/crypto/tink/shaded/protobuf/l;->r(Lcom/google/crypto/tink/shaded/protobuf/o3;I[BIILcom/google/crypto/tink/shaded/protobuf/r1$l;Lcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 863
    move-result v1

    .line 864
    move v5, v2

    .line 865
    move-object/from16 v2, p2

    .line 867
    move/from16 v4, p4

    .line 869
    move v3, v1

    .line 870
    move v13, v5

    .line 871
    move v6, v11

    .line 872
    move v5, v14

    .line 873
    move/from16 v12, v17

    .line 875
    move/from16 v11, v18

    .line 877
    move-object/from16 v1, p1

    .line 879
    goto/16 :goto_0

    .line 881
    :cond_16
    move-object v9, v4

    .line 882
    move v13, v5

    .line 883
    move-object/from16 v24, v9

    .line 885
    move v3, v10

    .line 886
    move v10, v14

    .line 887
    move/from16 v19, v18

    .line 889
    move/from16 v18, v17

    .line 891
    move/from16 v17, v8

    .line 893
    goto/16 :goto_1b

    .line 895
    :cond_17
    move-object v9, v4

    .line 896
    move v4, v10

    .line 897
    const/16 v1, 0x31

    .line 899
    if-gt v3, v1, :cond_19

    .line 901
    move-object v1, v9

    .line 902
    int-to-long v9, v6

    .line 903
    move-object/from16 v2, p2

    .line 905
    move-object/from16 v24, v1

    .line 907
    move v6, v14

    .line 908
    move/from16 v19, v18

    .line 910
    move-object/from16 v1, p1

    .line 912
    move-object/from16 v14, p6

    .line 914
    move/from16 v18, v17

    .line 916
    move/from16 v17, v8

    .line 918
    move v8, v11

    .line 919
    move v11, v3

    .line 920
    move v3, v4

    .line 921
    move/from16 v4, p4

    .line 923
    invoke-direct/range {v0 .. v14}, Lcom/google/crypto/tink/shaded/protobuf/r2;->f0(Ljava/lang/Object;[BIIIIIIJIJLcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 926
    move-result v7

    .line 927
    move v13, v5

    .line 928
    move v9, v6

    .line 929
    move v11, v8

    .line 930
    if-eq v7, v3, :cond_18

    .line 932
    move-object/from16 v0, p0

    .line 934
    move-object/from16 v1, p1

    .line 936
    move-object/from16 v2, p2

    .line 938
    move/from16 v4, p4

    .line 940
    move v3, v7

    .line 941
    move v5, v9

    .line 942
    move v6, v11

    .line 943
    move/from16 v8, v17

    .line 945
    move/from16 v12, v18

    .line 947
    :goto_17
    move/from16 v11, v19

    .line 949
    move-object/from16 v9, v24

    .line 951
    move-object/from16 v7, p6

    .line 953
    goto/16 :goto_0

    .line 955
    :cond_18
    move-object/from16 v8, p0

    .line 957
    move v2, v7

    .line 958
    :goto_18
    move v5, v13

    .line 959
    move/from16 v12, v18

    .line 961
    move-object/from16 v13, p6

    .line 963
    goto/16 :goto_1c

    .line 965
    :cond_19
    move-object/from16 v24, v9

    .line 967
    move-wide/from16 v20, v12

    .line 969
    move v10, v14

    .line 970
    move/from16 v19, v18

    .line 972
    move v9, v3

    .line 973
    move v3, v4

    .line 974
    move v13, v5

    .line 975
    move/from16 v18, v17

    .line 977
    move/from16 v17, v8

    .line 979
    const/16 v0, 0x32

    .line 981
    if-ne v9, v0, :cond_1c

    .line 983
    const/4 v2, 0x2

    .line 984
    if-ne v7, v2, :cond_1b

    .line 986
    move-object/from16 v0, p0

    .line 988
    move-object/from16 v1, p1

    .line 990
    move-object/from16 v2, p2

    .line 992
    move/from16 v4, p4

    .line 994
    move-object/from16 v8, p6

    .line 996
    move v5, v11

    .line 997
    move-wide/from16 v6, v20

    .line 999
    invoke-direct/range {v0 .. v8}, Lcom/google/crypto/tink/shaded/protobuf/r2;->c0(Ljava/lang/Object;[BIIIJLcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 1002
    move-result v6

    .line 1003
    if-eq v6, v3, :cond_1a

    .line 1005
    move-object/from16 v0, p0

    .line 1007
    move-object/from16 v1, p1

    .line 1009
    move-object/from16 v2, p2

    .line 1011
    move/from16 v4, p4

    .line 1013
    move-object/from16 v7, p6

    .line 1015
    move v3, v6

    .line 1016
    move v5, v10

    .line 1017
    move v6, v11

    .line 1018
    move/from16 v8, v17

    .line 1020
    move/from16 v12, v18

    .line 1022
    move/from16 v11, v19

    .line 1024
    :goto_19
    move-object/from16 v9, v24

    .line 1026
    goto/16 :goto_0

    .line 1028
    :cond_1a
    move-object/from16 v8, p0

    .line 1030
    move v2, v6

    .line 1031
    :goto_1a
    move v9, v10

    .line 1032
    goto :goto_18

    .line 1033
    :cond_1b
    :goto_1b
    move-object/from16 v8, p0

    .line 1035
    move v2, v3

    .line 1036
    goto :goto_1a

    .line 1037
    :cond_1c
    move-object/from16 v0, p0

    .line 1039
    move-object/from16 v1, p1

    .line 1041
    move-object/from16 v2, p2

    .line 1043
    move/from16 v4, p4

    .line 1045
    move v8, v6

    .line 1046
    move v6, v10

    .line 1047
    move v12, v11

    .line 1048
    move v5, v13

    .line 1049
    move-wide/from16 v10, v20

    .line 1051
    move-object/from16 v13, p6

    .line 1053
    invoke-direct/range {v0 .. v13}, Lcom/google/crypto/tink/shaded/protobuf/r2;->e0(Ljava/lang/Object;[BIIIIIIIJILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 1056
    move-result v7

    .line 1057
    move-object v8, v0

    .line 1058
    move v9, v6

    .line 1059
    move v11, v12

    .line 1060
    if-eq v7, v3, :cond_1d

    .line 1062
    move-object/from16 v1, p1

    .line 1064
    move-object/from16 v2, p2

    .line 1066
    move/from16 v4, p4

    .line 1068
    move v3, v7

    .line 1069
    move-object v0, v8

    .line 1070
    move v6, v11

    .line 1071
    move-object v7, v13

    .line 1072
    move/from16 v8, v17

    .line 1074
    move/from16 v12, v18

    .line 1076
    move/from16 v11, v19

    .line 1078
    move v13, v5

    .line 1079
    move v5, v9

    .line 1080
    goto :goto_19

    .line 1081
    :cond_1d
    move v2, v7

    .line 1082
    move/from16 v12, v18

    .line 1084
    :goto_1c
    if-ne v5, v15, :cond_1e

    .line 1086
    if-eqz v15, :cond_1e

    .line 1088
    move-object/from16 v6, p1

    .line 1090
    move/from16 v7, p4

    .line 1092
    move v9, v2

    .line 1093
    move v13, v5

    .line 1094
    :goto_1d
    move/from16 v0, v17

    .line 1096
    const v10, 0xfffff

    .line 1099
    goto/16 :goto_20

    .line 1101
    :cond_1e
    iget-boolean v0, v8, Lcom/google/crypto/tink/shaded/protobuf/r2;->f:Z

    .line 1103
    if-eqz v0, :cond_1f

    .line 1105
    iget-object v0, v13, Lcom/google/crypto/tink/shaded/protobuf/l$b;->d:Lcom/google/crypto/tink/shaded/protobuf/u0;

    .line 1107
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/u0;->d()Lcom/google/crypto/tink/shaded/protobuf/u0;

    .line 1110
    move-result-object v1

    .line 1111
    if-eq v0, v1, :cond_1f

    .line 1113
    move v0, v5

    .line 1114
    iget-object v5, v8, Lcom/google/crypto/tink/shaded/protobuf/r2;->e:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 1116
    iget-object v6, v8, Lcom/google/crypto/tink/shaded/protobuf/r2;->o:Lcom/google/crypto/tink/shaded/protobuf/n4;

    .line 1118
    move-object/from16 v4, p1

    .line 1120
    move-object/from16 v1, p2

    .line 1122
    move/from16 v3, p4

    .line 1124
    move-object v7, v13

    .line 1125
    invoke-static/range {v0 .. v7}, Lcom/google/crypto/tink/shaded/protobuf/l;->h(I[BIILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o2;Lcom/google/crypto/tink/shaded/protobuf/n4;Lcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 1128
    move-result v2

    .line 1129
    move-object v6, v4

    .line 1130
    move/from16 v7, p4

    .line 1132
    :goto_1e
    move v5, v0

    .line 1133
    move v3, v2

    .line 1134
    goto :goto_1f

    .line 1135
    :cond_1f
    move-object/from16 v6, p1

    .line 1137
    invoke-static {v6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->v(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/o4;

    .line 1140
    move-result-object v4

    .line 1141
    move-object/from16 v1, p2

    .line 1143
    move/from16 v3, p4

    .line 1145
    move v0, v5

    .line 1146
    move-object/from16 v5, p6

    .line 1148
    invoke-static/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/l;->H(I[BIILcom/google/crypto/tink/shaded/protobuf/o4;Lcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 1151
    move-result v2

    .line 1152
    move v7, v3

    .line 1153
    goto :goto_1e

    .line 1154
    :goto_1f
    move-object/from16 v2, p2

    .line 1156
    move v13, v5

    .line 1157
    move-object v1, v6

    .line 1158
    move v4, v7

    .line 1159
    move-object v0, v8

    .line 1160
    move v5, v9

    .line 1161
    move v6, v11

    .line 1162
    move/from16 v8, v17

    .line 1164
    goto/16 :goto_17

    .line 1166
    :cond_20
    move-object v6, v1

    .line 1167
    move v7, v4

    .line 1168
    move/from16 v17, v8

    .line 1170
    move-object/from16 v24, v9

    .line 1172
    move/from16 v18, v12

    .line 1174
    move-object v8, v0

    .line 1175
    move v9, v3

    .line 1176
    goto :goto_1d

    .line 1177
    :goto_20
    if-eq v0, v10, :cond_21

    .line 1179
    int-to-long v0, v0

    .line 1180
    move-object/from16 v2, v24

    .line 1182
    invoke-virtual {v2, v6, v0, v1, v12}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 1185
    :cond_21
    iget v0, v8, Lcom/google/crypto/tink/shaded/protobuf/r2;->k:I

    .line 1187
    const/4 v1, 0x0

    .line 1188
    move v10, v0

    .line 1189
    move-object v3, v1

    .line 1190
    :goto_21
    iget v0, v8, Lcom/google/crypto/tink/shaded/protobuf/r2;->l:I

    .line 1192
    if-ge v10, v0, :cond_22

    .line 1194
    iget-object v0, v8, Lcom/google/crypto/tink/shaded/protobuf/r2;->j:[I

    .line 1196
    aget v2, v0, v10

    .line 1198
    iget-object v4, v8, Lcom/google/crypto/tink/shaded/protobuf/r2;->o:Lcom/google/crypto/tink/shaded/protobuf/n4;

    .line 1200
    move-object/from16 v5, p1

    .line 1202
    move-object v1, v6

    .line 1203
    move-object v0, v8

    .line 1204
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->p(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/n4;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1207
    move-result-object v2

    .line 1208
    move-object v3, v2

    .line 1209
    check-cast v3, Lcom/google/crypto/tink/shaded/protobuf/o4;

    .line 1211
    add-int/lit8 v10, v10, 0x1

    .line 1213
    goto :goto_21

    .line 1214
    :cond_22
    move-object v1, v6

    .line 1215
    move-object v0, v8

    .line 1216
    if-eqz v3, :cond_23

    .line 1218
    iget-object v2, v0, Lcom/google/crypto/tink/shaded/protobuf/r2;->o:Lcom/google/crypto/tink/shaded/protobuf/n4;

    .line 1220
    invoke-virtual {v2, v1, v3}, Lcom/google/crypto/tink/shaded/protobuf/n4;->o(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1223
    :cond_23
    if-nez v15, :cond_25

    .line 1225
    if-ne v9, v7, :cond_24

    .line 1227
    goto :goto_22

    .line 1228
    :cond_24
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->i()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 1231
    move-result-object v1

    .line 1232
    throw v1

    .line 1233
    :cond_25
    if-gt v9, v7, :cond_26

    .line 1235
    if-ne v13, v15, :cond_26

    .line 1237
    :goto_22
    return v9

    .line 1238
    :cond_26
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->i()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 1241
    move-result-object v1

    .line 1242
    throw v1

    .line 160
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

.method public e()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->m:Lcom/google/crypto/tink/shaded/protobuf/y2;

    .line 3
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->e:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 5
    invoke-interface {v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/y2;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public equals(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "message",
            "other"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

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
    invoke-direct {p0, p1, p2, v2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->o(Ljava/lang/Object;Ljava/lang/Object;I)Z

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
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->o:Lcom/google/crypto/tink/shaded/protobuf/n4;

    .line 20
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/n4;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    move-result-object v0

    .line 24
    iget-object v2, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->o:Lcom/google/crypto/tink/shaded/protobuf/n4;

    .line 26
    invoke-virtual {v2, p2}, Lcom/google/crypto/tink/shaded/protobuf/n4;->g(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget-boolean v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->f:Z

    .line 39
    if-eqz v0, :cond_3

    .line 41
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->p:Lcom/google/crypto/tink/shaded/protobuf/v0;

    .line 43
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/v0;->c(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 46
    move-result-object p1

    .line 47
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->p:Lcom/google/crypto/tink/shaded/protobuf/v0;

    .line 49
    invoke-virtual {v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/v0;->c(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/e1;

    .line 52
    move-result-object p2

    .line 53
    invoke-virtual {p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/e1;->equals(Ljava/lang/Object;)Z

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

.method public f(Ljava/lang/Object;[BIILcom/google/crypto/tink/shaded/protobuf/l$b;)V
    .locals 7
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "message",
            "data",
            "position",
            "limit",
            "registers"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;[BII",
            "Lcom/google/crypto/tink/shaded/protobuf/l$b;",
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
    const/4 v5, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move v3, p3

    .line 6
    move v4, p4

    .line 7
    move-object v6, p5

    .line 8
    invoke-virtual/range {v0 .. v6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->d0(Ljava/lang/Object;[BIIILcom/google/crypto/tink/shaded/protobuf/l$b;)I

    .line 11
    return-void
.end method

.method public g(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/m3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "message",
            "reader",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/google/crypto/tink/shaded/protobuf/m3;",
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
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-static {p1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->k(Ljava/lang/Object;)V

    .line 7
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->o:Lcom/google/crypto/tink/shaded/protobuf/n4;

    .line 9
    iget-object v2, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->p:Lcom/google/crypto/tink/shaded/protobuf/v0;

    .line 11
    move-object v0, p0

    .line 12
    move-object v3, p1

    .line 13
    move-object v4, p2

    .line 14
    move-object v5, p3

    .line 15
    invoke-direct/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/r2;->L(Lcom/google/crypto/tink/shaded/protobuf/n4;Lcom/google/crypto/tink/shaded/protobuf/v0;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/m3;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    .line 18
    return-void
.end method

.method public h(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/y4;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "message",
            "writer"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/google/crypto/tink/shaded/protobuf/y4;",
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
    invoke-interface {p2}, Lcom/google/crypto/tink/shaded/protobuf/y4;->D()Lcom/google/crypto/tink/shaded/protobuf/y4$a;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/y4$a;->DESCENDING:Lcom/google/crypto/tink/shaded/protobuf/y4$a;

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    invoke-direct {p0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->x0(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/y4;)V

    .line 12
    return-void

    .line 13
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/r2;->w0(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/y4;)V

    .line 16
    return-void
.end method

.method public hashCode(Ljava/lang/Object;)I
    .locals 8
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "message"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)I"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    array-length v0, v0

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    if-ge v1, v0, :cond_2

    .line 2
    invoke-direct {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->v0(I)I

    move-result v3

    .line 3
    iget-object v4, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    aget v4, v4, v1

    const v5, 0xfffff

    and-int/2addr v5, v3

    int-to-long v5, v5

    .line 4
    invoke-static {v3}, Lcom/google/crypto/tink/shaded/protobuf/r2;->u0(I)I

    move-result v3

    const/16 v7, 0x25

    packed-switch v3, :pswitch_data_0

    goto/16 :goto_4

    .line 5
    :pswitch_0
    invoke-direct {p0, p1, v4, v1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v3

    if-eqz v3, :cond_1

    .line 6
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v3

    mul-int/lit8 v2, v2, 0x35

    .line 7
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    :goto_1
    add-int/2addr v3, v2

    move v2, v3

    goto/16 :goto_4

    .line 8
    :pswitch_1
    invoke-direct {p0, p1, v4, v1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v3

    if-eqz v3, :cond_1

    mul-int/lit8 v2, v2, 0x35

    .line 9
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->b0(Ljava/lang/Object;J)J

    move-result-wide v3

    invoke-static {v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/r1;->s(J)I

    move-result v3

    goto :goto_1

    .line 10
    :pswitch_2
    invoke-direct {p0, p1, v4, v1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v3

    if-eqz v3, :cond_1

    mul-int/lit8 v2, v2, 0x35

    .line 11
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->a0(Ljava/lang/Object;J)I

    move-result v3

    :goto_2
    add-int/2addr v2, v3

    goto/16 :goto_4

    .line 12
    :pswitch_3
    invoke-direct {p0, p1, v4, v1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v3

    if-eqz v3, :cond_1

    mul-int/lit8 v2, v2, 0x35

    .line 13
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->b0(Ljava/lang/Object;J)J

    move-result-wide v3

    invoke-static {v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/r1;->s(J)I

    move-result v3

    goto :goto_1

    .line 14
    :pswitch_4
    invoke-direct {p0, p1, v4, v1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v3

    if-eqz v3, :cond_1

    mul-int/lit8 v2, v2, 0x35

    .line 15
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->a0(Ljava/lang/Object;J)I

    move-result v3

    goto :goto_2

    .line 16
    :pswitch_5
    invoke-direct {p0, p1, v4, v1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v3

    if-eqz v3, :cond_1

    mul-int/lit8 v2, v2, 0x35

    .line 17
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->a0(Ljava/lang/Object;J)I

    move-result v3

    goto :goto_2

    .line 18
    :pswitch_6
    invoke-direct {p0, p1, v4, v1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v3

    if-eqz v3, :cond_1

    mul-int/lit8 v2, v2, 0x35

    .line 19
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->a0(Ljava/lang/Object;J)I

    move-result v3

    goto :goto_2

    .line 20
    :pswitch_7
    invoke-direct {p0, p1, v4, v1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v3

    if-eqz v3, :cond_1

    mul-int/lit8 v2, v2, 0x35

    .line 21
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    goto :goto_1

    .line 22
    :pswitch_8
    invoke-direct {p0, p1, v4, v1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v3

    if-eqz v3, :cond_1

    .line 23
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v3

    mul-int/lit8 v2, v2, 0x35

    .line 24
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    goto :goto_1

    .line 25
    :pswitch_9
    invoke-direct {p0, p1, v4, v1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v3

    if-eqz v3, :cond_1

    mul-int/lit8 v2, v2, 0x35

    .line 26
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    move-result v3

    goto/16 :goto_1

    .line 27
    :pswitch_a
    invoke-direct {p0, p1, v4, v1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v3

    if-eqz v3, :cond_1

    mul-int/lit8 v2, v2, 0x35

    .line 28
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->X(Ljava/lang/Object;J)Z

    move-result v3

    invoke-static {v3}, Lcom/google/crypto/tink/shaded/protobuf/r1;->k(Z)I

    move-result v3

    goto/16 :goto_1

    .line 29
    :pswitch_b
    invoke-direct {p0, p1, v4, v1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v3

    if-eqz v3, :cond_1

    mul-int/lit8 v2, v2, 0x35

    .line 30
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->a0(Ljava/lang/Object;J)I

    move-result v3

    goto/16 :goto_2

    .line 31
    :pswitch_c
    invoke-direct {p0, p1, v4, v1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v3

    if-eqz v3, :cond_1

    mul-int/lit8 v2, v2, 0x35

    .line 32
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->b0(Ljava/lang/Object;J)J

    move-result-wide v3

    invoke-static {v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/r1;->s(J)I

    move-result v3

    goto/16 :goto_1

    .line 33
    :pswitch_d
    invoke-direct {p0, p1, v4, v1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v3

    if-eqz v3, :cond_1

    mul-int/lit8 v2, v2, 0x35

    .line 34
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->a0(Ljava/lang/Object;J)I

    move-result v3

    goto/16 :goto_2

    .line 35
    :pswitch_e
    invoke-direct {p0, p1, v4, v1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v3

    if-eqz v3, :cond_1

    mul-int/lit8 v2, v2, 0x35

    .line 36
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->b0(Ljava/lang/Object;J)J

    move-result-wide v3

    invoke-static {v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/r1;->s(J)I

    move-result v3

    goto/16 :goto_1

    .line 37
    :pswitch_f
    invoke-direct {p0, p1, v4, v1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v3

    if-eqz v3, :cond_1

    mul-int/lit8 v2, v2, 0x35

    .line 38
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->b0(Ljava/lang/Object;J)J

    move-result-wide v3

    invoke-static {v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/r1;->s(J)I

    move-result v3

    goto/16 :goto_1

    .line 39
    :pswitch_10
    invoke-direct {p0, p1, v4, v1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v3

    if-eqz v3, :cond_1

    mul-int/lit8 v2, v2, 0x35

    .line 40
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->Z(Ljava/lang/Object;J)F

    move-result v3

    invoke-static {v3}, Ljava/lang/Float;->floatToIntBits(F)I

    move-result v3

    goto/16 :goto_1

    .line 41
    :pswitch_11
    invoke-direct {p0, p1, v4, v1}, Lcom/google/crypto/tink/shaded/protobuf/r2;->I(Ljava/lang/Object;II)Z

    move-result v3

    if-eqz v3, :cond_1

    mul-int/lit8 v2, v2, 0x35

    .line 42
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/r2;->Y(Ljava/lang/Object;J)D

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Double;->doubleToLongBits(D)J

    move-result-wide v3

    invoke-static {v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/r1;->s(J)I

    move-result v3

    goto/16 :goto_1

    :pswitch_12
    mul-int/lit8 v2, v2, 0x35

    .line 43
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    goto/16 :goto_1

    :pswitch_13
    mul-int/lit8 v2, v2, 0x35

    .line 44
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    goto/16 :goto_1

    .line 45
    :pswitch_14
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v3

    if-eqz v3, :cond_0

    .line 46
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v7

    :cond_0
    :goto_3
    mul-int/lit8 v2, v2, 0x35

    add-int/2addr v2, v7

    goto/16 :goto_4

    :pswitch_15
    mul-int/lit8 v2, v2, 0x35

    .line 47
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/s4;->N(Ljava/lang/Object;J)J

    move-result-wide v3

    invoke-static {v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/r1;->s(J)I

    move-result v3

    goto/16 :goto_1

    :pswitch_16
    mul-int/lit8 v2, v2, 0x35

    .line 48
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

    move-result v3

    goto/16 :goto_2

    :pswitch_17
    mul-int/lit8 v2, v2, 0x35

    .line 49
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/s4;->N(Ljava/lang/Object;J)J

    move-result-wide v3

    invoke-static {v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/r1;->s(J)I

    move-result v3

    goto/16 :goto_1

    :pswitch_18
    mul-int/lit8 v2, v2, 0x35

    .line 50
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

    move-result v3

    goto/16 :goto_2

    :pswitch_19
    mul-int/lit8 v2, v2, 0x35

    .line 51
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

    move-result v3

    goto/16 :goto_2

    :pswitch_1a
    mul-int/lit8 v2, v2, 0x35

    .line 52
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

    move-result v3

    goto/16 :goto_2

    :pswitch_1b
    mul-int/lit8 v2, v2, 0x35

    .line 53
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    goto/16 :goto_1

    .line 54
    :pswitch_1c
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v3

    if-eqz v3, :cond_0

    .line 55
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v7

    goto :goto_3

    :pswitch_1d
    mul-int/lit8 v2, v2, 0x35

    .line 56
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/s4;->Q(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    move-result v3

    goto/16 :goto_1

    :pswitch_1e
    mul-int/lit8 v2, v2, 0x35

    .line 57
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/s4;->w(Ljava/lang/Object;J)Z

    move-result v3

    invoke-static {v3}, Lcom/google/crypto/tink/shaded/protobuf/r1;->k(Z)I

    move-result v3

    goto/16 :goto_1

    :pswitch_1f
    mul-int/lit8 v2, v2, 0x35

    .line 58
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

    move-result v3

    goto/16 :goto_2

    :pswitch_20
    mul-int/lit8 v2, v2, 0x35

    .line 59
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/s4;->N(Ljava/lang/Object;J)J

    move-result-wide v3

    invoke-static {v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/r1;->s(J)I

    move-result v3

    goto/16 :goto_1

    :pswitch_21
    mul-int/lit8 v2, v2, 0x35

    .line 60
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/s4;->K(Ljava/lang/Object;J)I

    move-result v3

    goto/16 :goto_2

    :pswitch_22
    mul-int/lit8 v2, v2, 0x35

    .line 61
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/s4;->N(Ljava/lang/Object;J)J

    move-result-wide v3

    invoke-static {v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/r1;->s(J)I

    move-result v3

    goto/16 :goto_1

    :pswitch_23
    mul-int/lit8 v2, v2, 0x35

    .line 62
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/s4;->N(Ljava/lang/Object;J)J

    move-result-wide v3

    invoke-static {v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/r1;->s(J)I

    move-result v3

    goto/16 :goto_1

    :pswitch_24
    mul-int/lit8 v2, v2, 0x35

    .line 63
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/s4;->H(Ljava/lang/Object;J)F

    move-result v3

    invoke-static {v3}, Ljava/lang/Float;->floatToIntBits(F)I

    move-result v3

    goto/16 :goto_1

    :pswitch_25
    mul-int/lit8 v2, v2, 0x35

    .line 64
    invoke-static {p1, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/s4;->F(Ljava/lang/Object;J)D

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Double;->doubleToLongBits(D)J

    move-result-wide v3

    .line 65
    invoke-static {v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/r1;->s(J)I

    move-result v3

    goto/16 :goto_1

    :cond_1
    :goto_4
    add-int/lit8 v1, v1, 0x3

    goto/16 :goto_0

    :cond_2
    mul-int/lit8 v2, v2, 0x35

    .line 66
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->o:Lcom/google/crypto/tink/shaded/protobuf/n4;

    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/n4;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v2

    .line 67
    iget-boolean v1, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->f:Z

    if-eqz v1, :cond_3

    mul-int/lit8 v0, v0, 0x35

    .line 68
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->p:Lcom/google/crypto/tink/shaded/protobuf/v0;

    invoke-virtual {v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/v0;->c(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/e1;

    move-result-object p1

    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/e1;->hashCode()I

    move-result p1

    add-int/2addr v0, p1

    :cond_3
    return v0

    .line 4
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

.method w()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/r2;->a:[I

    .line 3
    array-length v0, v0

    .line 4
    mul-int/lit8 v0, v0, 0x3

    .line 6
    return v0
.end method
