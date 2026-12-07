.class final Lorg/objectweb/asm/t;
.super Lorg/objectweb/asm/s;
.source "MethodWriter.java"


# static fields
.field static final d0:I = 0x0

.field static final e0:I = 0x1

.field static final f0:I = 0x2

.field static final g0:I = 0x3

.field static final h0:I = 0x4

.field private static final i0:I

.field private static final j0:[I


# instance fields
.field private final A:[I

.field private final B:I

.field private C:Lorg/objectweb/asm/b;

.field private D:Lorg/objectweb/asm/b;

.field private E:I

.field private F:[Lorg/objectweb/asm/b;

.field private G:I

.field private H:[Lorg/objectweb/asm/b;

.field private I:Lorg/objectweb/asm/b;

.field private J:Lorg/objectweb/asm/b;

.field private K:Lorg/objectweb/asm/d;

.field private L:I

.field private M:Lorg/objectweb/asm/d;

.field private N:Lorg/objectweb/asm/c;

.field private final O:I

.field private P:Lorg/objectweb/asm/r;

.field private Q:Lorg/objectweb/asm/r;

.field private R:Lorg/objectweb/asm/r;

.field private S:I

.field private T:I

.field private U:I

.field private V:I

.field private W:[I

.field private X:[I

.field private Y:Z

.field private Z:Z

.field private a0:I

.field private b0:I

.field private c0:I

.field private final d:Lorg/objectweb/asm/a0;

.field private final e:I

.field private final f:I

.field private final g:Ljava/lang/String;

.field private final h:I

.field private final i:Ljava/lang/String;

.field private j:I

.field private k:I

.field private final l:Lorg/objectweb/asm/d;

.field private m:Lorg/objectweb/asm/q;

.field private n:Lorg/objectweb/asm/q;

.field private o:I

.field private p:Lorg/objectweb/asm/d;

.field private q:I

.field private r:Lorg/objectweb/asm/d;

.field private s:I

.field private t:Lorg/objectweb/asm/d;

.field private u:I

.field private v:Lorg/objectweb/asm/d;

.field private w:Lorg/objectweb/asm/b;

.field private x:Lorg/objectweb/asm/b;

.field private y:Lorg/objectweb/asm/c;

.field private final z:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0xca

    .line 3
    new-array v0, v0, [I

    .line 5
    fill-array-data v0, :array_0

    .line 8
    sput-object v0, Lorg/objectweb/asm/t;->j0:[I

    .line 10
    return-void

    .line 5
    :array_0
    .array-data 4
        0x0
        0x1
        0x1
        0x1
        0x1
        0x1
        0x1
        0x1
        0x1
        0x2
        0x2
        0x1
        0x1
        0x1
        0x2
        0x2
        0x1
        0x1
        0x1
        0x0
        0x0
        0x1
        0x2
        0x1
        0x2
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
        0x0
        -0x1
        0x0
        -0x1
        0x0
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x2
        -0x1
        -0x2
        -0x1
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
        -0x3
        -0x4
        -0x3
        -0x4
        -0x3
        -0x3
        -0x3
        -0x3
        -0x1
        -0x2
        0x1
        0x1
        0x1
        0x2
        0x2
        0x2
        0x0
        -0x1
        -0x2
        -0x1
        -0x2
        -0x1
        -0x2
        -0x1
        -0x2
        -0x1
        -0x2
        -0x1
        -0x2
        -0x1
        -0x2
        -0x1
        -0x2
        -0x1
        -0x2
        -0x1
        -0x2
        0x0
        0x0
        0x0
        0x0
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x2
        -0x1
        -0x2
        -0x1
        -0x2
        0x0
        0x1
        0x0
        0x1
        -0x1
        -0x1
        0x0
        0x0
        0x1
        0x1
        -0x1
        0x0
        -0x1
        0x0
        0x0
        0x0
        -0x3
        -0x1
        -0x1
        -0x3
        -0x3
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x2
        -0x2
        -0x2
        -0x2
        -0x2
        -0x2
        -0x2
        -0x2
        0x0
        0x1
        0x0
        -0x1
        -0x1
        -0x1
        -0x2
        -0x1
        -0x2
        -0x1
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
        0x1
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        -0x1
        -0x1
        0x0
        0x0
        -0x1
        -0x1
        0x0
        0x0
    .end array-data
.end method

.method constructor <init>(Lorg/objectweb/asm/a0;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;I)V
    .locals 2

    .prologue
    .line 1
    const/high16 v0, 0x90000

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {p0, v0, v1}, Lorg/objectweb/asm/s;-><init>(ILorg/objectweb/asm/s;)V

    .line 7
    new-instance v0, Lorg/objectweb/asm/d;

    .line 9
    invoke-direct {v0}, Lorg/objectweb/asm/d;-><init>()V

    .line 12
    iput-object v0, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 14
    iput-object p1, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 16
    const-string v0, "<init>"

    .line 18
    invoke-virtual {v0, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 24
    const/high16 v0, 0x40000

    .line 26
    or-int/2addr v0, p2

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v0, p2

    .line 29
    :goto_0
    iput v0, p0, Lorg/objectweb/asm/t;->e:I

    .line 31
    invoke-virtual {p1, p3}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 34
    move-result v0

    .line 35
    iput v0, p0, Lorg/objectweb/asm/t;->f:I

    .line 37
    iput-object p3, p0, Lorg/objectweb/asm/t;->g:Ljava/lang/String;

    .line 39
    invoke-virtual {p1, p4}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 42
    move-result p3

    .line 43
    iput p3, p0, Lorg/objectweb/asm/t;->h:I

    .line 45
    iput-object p4, p0, Lorg/objectweb/asm/t;->i:Ljava/lang/String;

    .line 47
    const/4 p3, 0x0

    .line 48
    if-nez p5, :cond_1

    .line 50
    move p5, p3

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    invoke-virtual {p1, p5}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 55
    move-result p5

    .line 56
    :goto_1
    iput p5, p0, Lorg/objectweb/asm/t;->B:I

    .line 58
    if-eqz p6, :cond_2

    .line 60
    array-length p5, p6

    .line 61
    if-lez p5, :cond_2

    .line 63
    array-length p5, p6

    .line 64
    iput p5, p0, Lorg/objectweb/asm/t;->z:I

    .line 66
    new-array p5, p5, [I

    .line 68
    iput-object p5, p0, Lorg/objectweb/asm/t;->A:[I

    .line 70
    :goto_2
    iget p5, p0, Lorg/objectweb/asm/t;->z:I

    .line 72
    if-ge p3, p5, :cond_3

    .line 74
    iget-object p5, p0, Lorg/objectweb/asm/t;->A:[I

    .line 76
    aget-object v0, p6, p3

    .line 78
    invoke-virtual {p1, v0}, Lorg/objectweb/asm/a0;->e(Ljava/lang/String;)Lorg/objectweb/asm/z;

    .line 81
    move-result-object v0

    .line 82
    iget v0, v0, Lorg/objectweb/asm/z;->a:I

    .line 84
    aput v0, p5, p3

    .line 86
    add-int/lit8 p3, p3, 0x1

    .line 88
    goto :goto_2

    .line 89
    :cond_2
    iput p3, p0, Lorg/objectweb/asm/t;->z:I

    .line 91
    iput-object v1, p0, Lorg/objectweb/asm/t;->A:[I

    .line 93
    :cond_3
    iput p7, p0, Lorg/objectweb/asm/t;->O:I

    .line 95
    if-eqz p7, :cond_5

    .line 97
    invoke-static {p4}, Lorg/objectweb/asm/b0;->g(Ljava/lang/String;)I

    .line 100
    move-result p1

    .line 101
    shr-int/lit8 p1, p1, 0x2

    .line 103
    and-int/lit8 p2, p2, 0x8

    .line 105
    if-eqz p2, :cond_4

    .line 107
    add-int/lit8 p1, p1, -0x1

    .line 109
    :cond_4
    iput p1, p0, Lorg/objectweb/asm/t;->k:I

    .line 111
    iput p1, p0, Lorg/objectweb/asm/t;->U:I

    .line 113
    new-instance p1, Lorg/objectweb/asm/r;

    .line 115
    invoke-direct {p1}, Lorg/objectweb/asm/r;-><init>()V

    .line 118
    iput-object p1, p0, Lorg/objectweb/asm/t;->P:Lorg/objectweb/asm/r;

    .line 120
    invoke-virtual {p0, p1}, Lorg/objectweb/asm/t;->o(Lorg/objectweb/asm/r;)V

    .line 123
    :cond_5
    return-void
.end method

.method private G(ILorg/objectweb/asm/r;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/t;->R:Lorg/objectweb/asm/r;

    .line 3
    new-instance v1, Lorg/objectweb/asm/l;

    .line 5
    iget-object v2, v0, Lorg/objectweb/asm/r;->m:Lorg/objectweb/asm/l;

    .line 7
    invoke-direct {v1, p1, p2, v2}, Lorg/objectweb/asm/l;-><init>(ILorg/objectweb/asm/r;Lorg/objectweb/asm/l;)V

    .line 10
    iput-object v1, v0, Lorg/objectweb/asm/r;->m:Lorg/objectweb/asm/l;

    .line 12
    return-void
.end method

.method private J()V
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/t;->m:Lorg/objectweb/asm/q;

    .line 3
    :goto_0
    const-string v1, "java/lang/Throwable"

    .line 5
    if-eqz v0, :cond_2

    .line 7
    iget-object v2, v0, Lorg/objectweb/asm/q;->e:Ljava/lang/String;

    .line 9
    if-nez v2, :cond_0

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    move-object v1, v2

    .line 13
    :goto_1
    iget-object v2, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 15
    invoke-static {v2, v1}, Lorg/objectweb/asm/o;->g(Lorg/objectweb/asm/a0;Ljava/lang/String;)I

    .line 18
    move-result v1

    .line 19
    iget-object v2, v0, Lorg/objectweb/asm/q;->c:Lorg/objectweb/asm/r;

    .line 21
    invoke-virtual {v2}, Lorg/objectweb/asm/r;->e()Lorg/objectweb/asm/r;

    .line 24
    move-result-object v2

    .line 25
    iget-short v3, v2, Lorg/objectweb/asm/r;->b:S

    .line 27
    or-int/lit8 v3, v3, 0x2

    .line 29
    int-to-short v3, v3

    .line 30
    iput-short v3, v2, Lorg/objectweb/asm/r;->b:S

    .line 32
    iget-object v3, v0, Lorg/objectweb/asm/q;->a:Lorg/objectweb/asm/r;

    .line 34
    invoke-virtual {v3}, Lorg/objectweb/asm/r;->e()Lorg/objectweb/asm/r;

    .line 37
    move-result-object v3

    .line 38
    iget-object v4, v0, Lorg/objectweb/asm/q;->b:Lorg/objectweb/asm/r;

    .line 40
    invoke-virtual {v4}, Lorg/objectweb/asm/r;->e()Lorg/objectweb/asm/r;

    .line 43
    move-result-object v4

    .line 44
    :goto_2
    if-eq v3, v4, :cond_1

    .line 46
    new-instance v5, Lorg/objectweb/asm/l;

    .line 48
    iget-object v6, v3, Lorg/objectweb/asm/r;->m:Lorg/objectweb/asm/l;

    .line 50
    invoke-direct {v5, v1, v2, v6}, Lorg/objectweb/asm/l;-><init>(ILorg/objectweb/asm/r;Lorg/objectweb/asm/l;)V

    .line 53
    iput-object v5, v3, Lorg/objectweb/asm/r;->m:Lorg/objectweb/asm/l;

    .line 55
    iget-object v3, v3, Lorg/objectweb/asm/r;->l:Lorg/objectweb/asm/r;

    .line 57
    goto :goto_2

    .line 58
    :cond_1
    iget-object v0, v0, Lorg/objectweb/asm/q;->f:Lorg/objectweb/asm/q;

    .line 60
    goto :goto_0

    .line 61
    :cond_2
    iget-object v0, p0, Lorg/objectweb/asm/t;->P:Lorg/objectweb/asm/r;

    .line 63
    iget-object v0, v0, Lorg/objectweb/asm/r;->k:Lorg/objectweb/asm/o;

    .line 65
    iget-object v2, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 67
    iget v3, p0, Lorg/objectweb/asm/t;->e:I

    .line 69
    iget-object v4, p0, Lorg/objectweb/asm/t;->i:Ljava/lang/String;

    .line 71
    iget v5, p0, Lorg/objectweb/asm/t;->k:I

    .line 73
    invoke-virtual {v0, v2, v3, v4, v5}, Lorg/objectweb/asm/o;->u(Lorg/objectweb/asm/a0;ILjava/lang/String;I)V

    .line 76
    invoke-virtual {v0, p0}, Lorg/objectweb/asm/o;->a(Lorg/objectweb/asm/t;)V

    .line 79
    iget-object v0, p0, Lorg/objectweb/asm/t;->P:Lorg/objectweb/asm/r;

    .line 81
    sget-object v2, Lorg/objectweb/asm/r;->B:Lorg/objectweb/asm/r;

    .line 83
    iput-object v2, v0, Lorg/objectweb/asm/r;->n:Lorg/objectweb/asm/r;

    .line 85
    const/4 v2, 0x0

    .line 86
    move v3, v2

    .line 87
    :goto_3
    sget-object v4, Lorg/objectweb/asm/r;->B:Lorg/objectweb/asm/r;

    .line 89
    if-eq v0, v4, :cond_6

    .line 91
    iget-object v4, v0, Lorg/objectweb/asm/r;->n:Lorg/objectweb/asm/r;

    .line 93
    const/4 v5, 0x0

    .line 94
    iput-object v5, v0, Lorg/objectweb/asm/r;->n:Lorg/objectweb/asm/r;

    .line 96
    iget-short v5, v0, Lorg/objectweb/asm/r;->b:S

    .line 98
    or-int/lit8 v5, v5, 0x8

    .line 100
    int-to-short v5, v5

    .line 101
    iput-short v5, v0, Lorg/objectweb/asm/r;->b:S

    .line 103
    iget-object v5, v0, Lorg/objectweb/asm/r;->k:Lorg/objectweb/asm/o;

    .line 105
    invoke-virtual {v5}, Lorg/objectweb/asm/o;->j()I

    .line 108
    move-result v5

    .line 109
    iget-short v6, v0, Lorg/objectweb/asm/r;->i:S

    .line 111
    add-int/2addr v5, v6

    .line 112
    if-le v5, v3, :cond_3

    .line 114
    move v3, v5

    .line 115
    :cond_3
    iget-object v5, v0, Lorg/objectweb/asm/r;->m:Lorg/objectweb/asm/l;

    .line 117
    :goto_4
    if-eqz v5, :cond_5

    .line 119
    iget-object v6, v5, Lorg/objectweb/asm/l;->b:Lorg/objectweb/asm/r;

    .line 121
    invoke-virtual {v6}, Lorg/objectweb/asm/r;->e()Lorg/objectweb/asm/r;

    .line 124
    move-result-object v6

    .line 125
    iget-object v7, v0, Lorg/objectweb/asm/r;->k:Lorg/objectweb/asm/o;

    .line 127
    iget-object v8, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 129
    iget-object v9, v6, Lorg/objectweb/asm/r;->k:Lorg/objectweb/asm/o;

    .line 131
    iget v10, v5, Lorg/objectweb/asm/l;->a:I

    .line 133
    invoke-virtual {v7, v8, v9, v10}, Lorg/objectweb/asm/o;->m(Lorg/objectweb/asm/a0;Lorg/objectweb/asm/o;I)Z

    .line 136
    move-result v7

    .line 137
    if-eqz v7, :cond_4

    .line 139
    iget-object v7, v6, Lorg/objectweb/asm/r;->n:Lorg/objectweb/asm/r;

    .line 141
    if-nez v7, :cond_4

    .line 143
    iput-object v4, v6, Lorg/objectweb/asm/r;->n:Lorg/objectweb/asm/r;

    .line 145
    move-object v4, v6

    .line 146
    :cond_4
    iget-object v5, v5, Lorg/objectweb/asm/l;->c:Lorg/objectweb/asm/l;

    .line 148
    goto :goto_4

    .line 149
    :cond_5
    move-object v0, v4

    .line 150
    goto :goto_3

    .line 151
    :cond_6
    iget-object v0, p0, Lorg/objectweb/asm/t;->P:Lorg/objectweb/asm/r;

    .line 153
    :goto_5
    if-eqz v0, :cond_b

    .line 155
    iget-short v4, v0, Lorg/objectweb/asm/r;->b:S

    .line 157
    const/16 v5, 0xa

    .line 159
    and-int/2addr v4, v5

    .line 160
    if-ne v4, v5, :cond_7

    .line 162
    iget-object v4, v0, Lorg/objectweb/asm/r;->k:Lorg/objectweb/asm/o;

    .line 164
    invoke-virtual {v4, p0}, Lorg/objectweb/asm/o;->a(Lorg/objectweb/asm/t;)V

    .line 167
    :cond_7
    iget-short v4, v0, Lorg/objectweb/asm/r;->b:S

    .line 169
    and-int/lit8 v4, v4, 0x8

    .line 171
    if-nez v4, :cond_a

    .line 173
    iget-object v4, v0, Lorg/objectweb/asm/r;->l:Lorg/objectweb/asm/r;

    .line 175
    iget v5, v0, Lorg/objectweb/asm/r;->e:I

    .line 177
    if-nez v4, :cond_8

    .line 179
    iget-object v6, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 181
    iget v6, v6, Lorg/objectweb/asm/d;->b:I

    .line 183
    goto :goto_6

    .line 184
    :cond_8
    iget v6, v4, Lorg/objectweb/asm/r;->e:I

    .line 186
    :goto_6
    const/4 v7, 0x1

    .line 187
    sub-int/2addr v6, v7

    .line 188
    if-lt v6, v5, :cond_a

    .line 190
    move v8, v5

    .line 191
    :goto_7
    if-ge v8, v6, :cond_9

    .line 193
    iget-object v9, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 195
    iget-object v9, v9, Lorg/objectweb/asm/d;->a:[B

    .line 197
    aput-byte v2, v9, v8

    .line 199
    add-int/lit8 v8, v8, 0x1

    .line 201
    goto :goto_7

    .line 202
    :cond_9
    iget-object v8, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 204
    iget-object v8, v8, Lorg/objectweb/asm/d;->a:[B

    .line 206
    const/16 v9, -0x41

    .line 208
    aput-byte v9, v8, v6

    .line 210
    invoke-virtual {p0, v5, v2, v7}, Lorg/objectweb/asm/t;->W(III)I

    .line 213
    iget-object v5, p0, Lorg/objectweb/asm/t;->X:[I

    .line 215
    iget-object v6, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 217
    const/high16 v8, 0x800000

    .line 219
    invoke-virtual {v6, v1}, Lorg/objectweb/asm/a0;->I(Ljava/lang/String;)I

    .line 222
    move-result v6

    .line 223
    or-int/2addr v6, v8

    .line 224
    const/4 v8, 0x3

    .line 225
    aput v6, v5, v8

    .line 227
    invoke-virtual {p0}, Lorg/objectweb/asm/t;->V()V

    .line 230
    iget-object v5, p0, Lorg/objectweb/asm/t;->m:Lorg/objectweb/asm/q;

    .line 232
    invoke-static {v5, v0, v4}, Lorg/objectweb/asm/q;->d(Lorg/objectweb/asm/q;Lorg/objectweb/asm/r;Lorg/objectweb/asm/r;)Lorg/objectweb/asm/q;

    .line 235
    move-result-object v4

    .line 236
    iput-object v4, p0, Lorg/objectweb/asm/t;->m:Lorg/objectweb/asm/q;

    .line 238
    invoke-static {v3, v7}, Ljava/lang/Math;->max(II)I

    .line 241
    move-result v3

    .line 242
    :cond_a
    iget-object v0, v0, Lorg/objectweb/asm/r;->l:Lorg/objectweb/asm/r;

    .line 244
    goto :goto_5

    .line 245
    :cond_b
    iput v3, p0, Lorg/objectweb/asm/t;->j:I

    .line 247
    return-void
.end method

.method private K()V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/t;->m:Lorg/objectweb/asm/q;

    .line 3
    :goto_0
    const v1, 0x7fffffff

    .line 6
    if-eqz v0, :cond_2

    .line 8
    iget-object v2, v0, Lorg/objectweb/asm/q;->c:Lorg/objectweb/asm/r;

    .line 10
    iget-object v3, v0, Lorg/objectweb/asm/q;->a:Lorg/objectweb/asm/r;

    .line 12
    iget-object v4, v0, Lorg/objectweb/asm/q;->b:Lorg/objectweb/asm/r;

    .line 14
    :goto_1
    if-eq v3, v4, :cond_1

    .line 16
    iget-short v5, v3, Lorg/objectweb/asm/r;->b:S

    .line 18
    and-int/lit8 v5, v5, 0x10

    .line 20
    if-nez v5, :cond_0

    .line 22
    new-instance v5, Lorg/objectweb/asm/l;

    .line 24
    iget-object v6, v3, Lorg/objectweb/asm/r;->m:Lorg/objectweb/asm/l;

    .line 26
    invoke-direct {v5, v1, v2, v6}, Lorg/objectweb/asm/l;-><init>(ILorg/objectweb/asm/r;Lorg/objectweb/asm/l;)V

    .line 29
    iput-object v5, v3, Lorg/objectweb/asm/r;->m:Lorg/objectweb/asm/l;

    .line 31
    goto :goto_2

    .line 32
    :cond_0
    iget-object v5, v3, Lorg/objectweb/asm/r;->m:Lorg/objectweb/asm/l;

    .line 34
    iget-object v5, v5, Lorg/objectweb/asm/l;->c:Lorg/objectweb/asm/l;

    .line 36
    new-instance v6, Lorg/objectweb/asm/l;

    .line 38
    iget-object v7, v5, Lorg/objectweb/asm/l;->c:Lorg/objectweb/asm/l;

    .line 40
    invoke-direct {v6, v1, v2, v7}, Lorg/objectweb/asm/l;-><init>(ILorg/objectweb/asm/r;Lorg/objectweb/asm/l;)V

    .line 43
    iput-object v6, v5, Lorg/objectweb/asm/l;->c:Lorg/objectweb/asm/l;

    .line 45
    :goto_2
    iget-object v3, v3, Lorg/objectweb/asm/r;->l:Lorg/objectweb/asm/r;

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    iget-object v0, v0, Lorg/objectweb/asm/q;->f:Lorg/objectweb/asm/q;

    .line 50
    goto :goto_0

    .line 51
    :cond_2
    iget-boolean v0, p0, Lorg/objectweb/asm/t;->Y:Z

    .line 53
    const/4 v2, 0x1

    .line 54
    if-eqz v0, :cond_7

    .line 56
    iget-object v0, p0, Lorg/objectweb/asm/t;->P:Lorg/objectweb/asm/r;

    .line 58
    invoke-virtual {v0, v2}, Lorg/objectweb/asm/r;->g(S)V

    .line 61
    move v0, v2

    .line 62
    move v3, v0

    .line 63
    :goto_3
    if-gt v0, v3, :cond_5

    .line 65
    iget-object v4, p0, Lorg/objectweb/asm/t;->P:Lorg/objectweb/asm/r;

    .line 67
    :goto_4
    if-eqz v4, :cond_4

    .line 69
    iget-short v5, v4, Lorg/objectweb/asm/r;->b:S

    .line 71
    and-int/lit8 v5, v5, 0x10

    .line 73
    if-eqz v5, :cond_3

    .line 75
    iget-short v5, v4, Lorg/objectweb/asm/r;->j:S

    .line 77
    if-ne v5, v0, :cond_3

    .line 79
    iget-object v5, v4, Lorg/objectweb/asm/r;->m:Lorg/objectweb/asm/l;

    .line 81
    iget-object v5, v5, Lorg/objectweb/asm/l;->c:Lorg/objectweb/asm/l;

    .line 83
    iget-object v5, v5, Lorg/objectweb/asm/l;->b:Lorg/objectweb/asm/r;

    .line 85
    iget-short v6, v5, Lorg/objectweb/asm/r;->j:S

    .line 87
    if-nez v6, :cond_3

    .line 89
    add-int/lit8 v3, v3, 0x1

    .line 91
    int-to-short v3, v3

    .line 92
    invoke-virtual {v5, v3}, Lorg/objectweb/asm/r;->g(S)V

    .line 95
    :cond_3
    iget-object v4, v4, Lorg/objectweb/asm/r;->l:Lorg/objectweb/asm/r;

    .line 97
    goto :goto_4

    .line 98
    :cond_4
    add-int/lit8 v0, v0, 0x1

    .line 100
    int-to-short v0, v0

    .line 101
    goto :goto_3

    .line 102
    :cond_5
    iget-object v0, p0, Lorg/objectweb/asm/t;->P:Lorg/objectweb/asm/r;

    .line 104
    :goto_5
    if-eqz v0, :cond_7

    .line 106
    iget-short v3, v0, Lorg/objectweb/asm/r;->b:S

    .line 108
    and-int/lit8 v3, v3, 0x10

    .line 110
    if-eqz v3, :cond_6

    .line 112
    iget-object v3, v0, Lorg/objectweb/asm/r;->m:Lorg/objectweb/asm/l;

    .line 114
    iget-object v3, v3, Lorg/objectweb/asm/l;->c:Lorg/objectweb/asm/l;

    .line 116
    iget-object v3, v3, Lorg/objectweb/asm/l;->b:Lorg/objectweb/asm/r;

    .line 118
    invoke-virtual {v3, v0}, Lorg/objectweb/asm/r;->d(Lorg/objectweb/asm/r;)V

    .line 121
    :cond_6
    iget-object v0, v0, Lorg/objectweb/asm/r;->l:Lorg/objectweb/asm/r;

    .line 123
    goto :goto_5

    .line 124
    :cond_7
    iget-object v0, p0, Lorg/objectweb/asm/t;->P:Lorg/objectweb/asm/r;

    .line 126
    sget-object v3, Lorg/objectweb/asm/r;->B:Lorg/objectweb/asm/r;

    .line 128
    iput-object v3, v0, Lorg/objectweb/asm/r;->n:Lorg/objectweb/asm/r;

    .line 130
    iget v3, p0, Lorg/objectweb/asm/t;->j:I

    .line 132
    :cond_8
    sget-object v4, Lorg/objectweb/asm/r;->B:Lorg/objectweb/asm/r;

    .line 134
    if-eq v0, v4, :cond_d

    .line 136
    iget-object v4, v0, Lorg/objectweb/asm/r;->n:Lorg/objectweb/asm/r;

    .line 138
    iget-short v5, v0, Lorg/objectweb/asm/r;->g:S

    .line 140
    iget-short v6, v0, Lorg/objectweb/asm/r;->i:S

    .line 142
    add-int/2addr v6, v5

    .line 143
    if-le v6, v3, :cond_9

    .line 145
    move v3, v6

    .line 146
    :cond_9
    iget-object v6, v0, Lorg/objectweb/asm/r;->m:Lorg/objectweb/asm/l;

    .line 148
    iget-short v0, v0, Lorg/objectweb/asm/r;->b:S

    .line 150
    and-int/lit8 v0, v0, 0x10

    .line 152
    if-eqz v0, :cond_a

    .line 154
    iget-object v6, v6, Lorg/objectweb/asm/l;->c:Lorg/objectweb/asm/l;

    .line 156
    :cond_a
    move-object v0, v4

    .line 157
    :goto_6
    if-eqz v6, :cond_8

    .line 159
    iget-object v4, v6, Lorg/objectweb/asm/l;->b:Lorg/objectweb/asm/r;

    .line 161
    iget-object v7, v4, Lorg/objectweb/asm/r;->n:Lorg/objectweb/asm/r;

    .line 163
    if-nez v7, :cond_c

    .line 165
    iget v7, v6, Lorg/objectweb/asm/l;->a:I

    .line 167
    if-ne v7, v1, :cond_b

    .line 169
    move v7, v2

    .line 170
    goto :goto_7

    .line 171
    :cond_b
    add-int/2addr v7, v5

    .line 172
    :goto_7
    int-to-short v7, v7

    .line 173
    iput-short v7, v4, Lorg/objectweb/asm/r;->g:S

    .line 175
    iput-object v0, v4, Lorg/objectweb/asm/r;->n:Lorg/objectweb/asm/r;

    .line 177
    move-object v0, v4

    .line 178
    :cond_c
    iget-object v6, v6, Lorg/objectweb/asm/l;->c:Lorg/objectweb/asm/l;

    .line 180
    goto :goto_6

    .line 181
    :cond_d
    iput v3, p0, Lorg/objectweb/asm/t;->j:I

    .line 183
    return-void
.end method

.method private M()V
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Lorg/objectweb/asm/t;->O:I

    .line 3
    const/4 v1, 0x4

    .line 4
    const/4 v2, 0x0

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    new-instance v0, Lorg/objectweb/asm/r;

    .line 9
    invoke-direct {v0}, Lorg/objectweb/asm/r;-><init>()V

    .line 12
    new-instance v1, Lorg/objectweb/asm/o;

    .line 14
    invoke-direct {v1, v0}, Lorg/objectweb/asm/o;-><init>(Lorg/objectweb/asm/r;)V

    .line 17
    iput-object v1, v0, Lorg/objectweb/asm/r;->k:Lorg/objectweb/asm/o;

    .line 19
    iget-object v1, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 21
    iget-object v3, v1, Lorg/objectweb/asm/d;->a:[B

    .line 23
    iget v1, v1, Lorg/objectweb/asm/d;->b:I

    .line 25
    invoke-virtual {v0, v3, v1}, Lorg/objectweb/asm/r;->j([BI)Z

    .line 28
    iget-object v1, p0, Lorg/objectweb/asm/t;->Q:Lorg/objectweb/asm/r;

    .line 30
    iput-object v0, v1, Lorg/objectweb/asm/r;->l:Lorg/objectweb/asm/r;

    .line 32
    iput-object v0, p0, Lorg/objectweb/asm/t;->Q:Lorg/objectweb/asm/r;

    .line 34
    iput-object v2, p0, Lorg/objectweb/asm/t;->R:Lorg/objectweb/asm/r;

    .line 36
    return-void

    .line 37
    :cond_0
    const/4 v1, 0x1

    .line 38
    if-ne v0, v1, :cond_1

    .line 40
    iget-object v0, p0, Lorg/objectweb/asm/t;->R:Lorg/objectweb/asm/r;

    .line 42
    iget v1, p0, Lorg/objectweb/asm/t;->T:I

    .line 44
    int-to-short v1, v1

    .line 45
    iput-short v1, v0, Lorg/objectweb/asm/r;->i:S

    .line 47
    iput-object v2, p0, Lorg/objectweb/asm/t;->R:Lorg/objectweb/asm/r;

    .line 49
    :cond_1
    return-void
.end method

.method private P(II)V
    .locals 3

    .prologue
    .line 1
    :goto_0
    if-ge p1, p2, :cond_0

    .line 3
    iget-object v0, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 5
    iget-object v1, p0, Lorg/objectweb/asm/t;->X:[I

    .line 7
    aget v1, v1, p1

    .line 9
    iget-object v2, p0, Lorg/objectweb/asm/t;->v:Lorg/objectweb/asm/d;

    .line 11
    invoke-static {v0, v1, v2}, Lorg/objectweb/asm/o;->s(Lorg/objectweb/asm/a0;ILorg/objectweb/asm/d;)V

    .line 14
    add-int/lit8 p1, p1, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    return-void
.end method

.method private Q()V
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Lorg/objectweb/asm/t;->X:[I

    .line 5
    const/4 v2, 0x1

    .line 6
    aget v3, v1, v2

    .line 8
    const/4 v4, 0x2

    .line 9
    aget v1, v1, v4

    .line 11
    iget-object v4, v0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 13
    invoke-virtual {v4}, Lorg/objectweb/asm/a0;->R()I

    .line 16
    move-result v4

    .line 17
    const/16 v5, 0x32

    .line 19
    const/4 v6, 0x0

    .line 20
    const/4 v7, 0x3

    .line 21
    if-ge v4, v5, :cond_0

    .line 23
    iget-object v2, v0, Lorg/objectweb/asm/t;->v:Lorg/objectweb/asm/d;

    .line 25
    iget-object v4, v0, Lorg/objectweb/asm/t;->X:[I

    .line 27
    aget v4, v4, v6

    .line 29
    invoke-virtual {v2, v4}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v2, v3}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 36
    add-int/2addr v3, v7

    .line 37
    invoke-direct {v0, v7, v3}, Lorg/objectweb/asm/t;->P(II)V

    .line 40
    iget-object v2, v0, Lorg/objectweb/asm/t;->v:Lorg/objectweb/asm/d;

    .line 42
    invoke-virtual {v2, v1}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 45
    add-int/2addr v1, v3

    .line 46
    invoke-direct {v0, v3, v1}, Lorg/objectweb/asm/t;->P(II)V

    .line 49
    return-void

    .line 50
    :cond_0
    iget v4, v0, Lorg/objectweb/asm/t;->u:I

    .line 52
    if-nez v4, :cond_1

    .line 54
    iget-object v4, v0, Lorg/objectweb/asm/t;->X:[I

    .line 56
    aget v4, v4, v6

    .line 58
    goto :goto_0

    .line 59
    :cond_1
    iget-object v4, v0, Lorg/objectweb/asm/t;->X:[I

    .line 61
    aget v4, v4, v6

    .line 63
    iget-object v5, v0, Lorg/objectweb/asm/t;->W:[I

    .line 65
    aget v5, v5, v6

    .line 67
    sub-int/2addr v4, v5

    .line 68
    sub-int/2addr v4, v2

    .line 69
    :goto_0
    iget-object v5, v0, Lorg/objectweb/asm/t;->W:[I

    .line 71
    aget v5, v5, v2

    .line 73
    sub-int v8, v3, v5

    .line 75
    const/16 v9, 0xf8

    .line 77
    const/16 v10, 0xfc

    .line 79
    const/16 v11, 0xf7

    .line 81
    const/16 v12, 0x40

    .line 83
    const/16 v13, 0xff

    .line 85
    const/16 v14, 0xfb

    .line 87
    if-nez v1, :cond_3

    .line 89
    packed-switch v8, :pswitch_data_0

    .line 92
    goto :goto_1

    .line 93
    :pswitch_0
    move v2, v10

    .line 94
    goto :goto_2

    .line 95
    :pswitch_1
    if-ge v4, v12, :cond_2

    .line 97
    move v2, v6

    .line 98
    goto :goto_2

    .line 99
    :cond_2
    move v2, v14

    .line 100
    goto :goto_2

    .line 101
    :pswitch_2
    move v2, v9

    .line 102
    goto :goto_2

    .line 103
    :cond_3
    if-nez v8, :cond_5

    .line 105
    if-ne v1, v2, :cond_5

    .line 107
    const/16 v2, 0x3f

    .line 109
    if-ge v4, v2, :cond_4

    .line 111
    move v2, v12

    .line 112
    goto :goto_2

    .line 113
    :cond_4
    move v2, v11

    .line 114
    goto :goto_2

    .line 115
    :cond_5
    :goto_1
    move v2, v13

    .line 116
    :goto_2
    if-eq v2, v13, :cond_7

    .line 118
    move v15, v7

    .line 119
    :goto_3
    if-ge v6, v5, :cond_7

    .line 121
    if-ge v6, v3, :cond_7

    .line 123
    move/from16 v16, v7

    .line 125
    iget-object v7, v0, Lorg/objectweb/asm/t;->X:[I

    .line 127
    aget v7, v7, v15

    .line 129
    iget-object v13, v0, Lorg/objectweb/asm/t;->W:[I

    .line 131
    aget v13, v13, v15

    .line 133
    if-eq v7, v13, :cond_6

    .line 135
    const/16 v2, 0xff

    .line 137
    goto :goto_4

    .line 138
    :cond_6
    add-int/lit8 v15, v15, 0x1

    .line 140
    add-int/lit8 v6, v6, 0x1

    .line 142
    move/from16 v7, v16

    .line 144
    const/16 v13, 0xff

    .line 146
    goto :goto_3

    .line 147
    :cond_7
    move/from16 v16, v7

    .line 149
    :goto_4
    if-eqz v2, :cond_d

    .line 151
    if-eq v2, v12, :cond_c

    .line 153
    if-eq v2, v11, :cond_b

    .line 155
    if-eq v2, v9, :cond_a

    .line 157
    if-eq v2, v14, :cond_9

    .line 159
    if-eq v2, v10, :cond_8

    .line 161
    iget-object v2, v0, Lorg/objectweb/asm/t;->v:Lorg/objectweb/asm/d;

    .line 163
    const/16 v5, 0xff

    .line 165
    invoke-virtual {v2, v5}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 168
    move-result-object v2

    .line 169
    invoke-virtual {v2, v4}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 172
    move-result-object v2

    .line 173
    invoke-virtual {v2, v3}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 176
    add-int/lit8 v3, v3, 0x3

    .line 178
    move/from16 v2, v16

    .line 180
    invoke-direct {v0, v2, v3}, Lorg/objectweb/asm/t;->P(II)V

    .line 183
    iget-object v2, v0, Lorg/objectweb/asm/t;->v:Lorg/objectweb/asm/d;

    .line 185
    invoke-virtual {v2, v1}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 188
    add-int/2addr v1, v3

    .line 189
    invoke-direct {v0, v3, v1}, Lorg/objectweb/asm/t;->P(II)V

    .line 192
    return-void

    .line 193
    :cond_8
    move/from16 v2, v16

    .line 195
    iget-object v1, v0, Lorg/objectweb/asm/t;->v:Lorg/objectweb/asm/d;

    .line 197
    add-int/2addr v8, v14

    .line 198
    invoke-virtual {v1, v8}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 201
    move-result-object v1

    .line 202
    invoke-virtual {v1, v4}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 205
    add-int/2addr v5, v2

    .line 206
    add-int/2addr v3, v2

    .line 207
    invoke-direct {v0, v5, v3}, Lorg/objectweb/asm/t;->P(II)V

    .line 210
    return-void

    .line 211
    :cond_9
    iget-object v1, v0, Lorg/objectweb/asm/t;->v:Lorg/objectweb/asm/d;

    .line 213
    invoke-virtual {v1, v14}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 216
    move-result-object v1

    .line 217
    invoke-virtual {v1, v4}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 220
    return-void

    .line 221
    :cond_a
    iget-object v1, v0, Lorg/objectweb/asm/t;->v:Lorg/objectweb/asm/d;

    .line 223
    add-int/2addr v8, v14

    .line 224
    invoke-virtual {v1, v8}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 227
    move-result-object v1

    .line 228
    invoke-virtual {v1, v4}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 231
    return-void

    .line 232
    :cond_b
    iget-object v1, v0, Lorg/objectweb/asm/t;->v:Lorg/objectweb/asm/d;

    .line 234
    invoke-virtual {v1, v11}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 237
    move-result-object v1

    .line 238
    invoke-virtual {v1, v4}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 241
    add-int/lit8 v1, v3, 0x3

    .line 243
    add-int/lit8 v3, v3, 0x4

    .line 245
    invoke-direct {v0, v1, v3}, Lorg/objectweb/asm/t;->P(II)V

    .line 248
    return-void

    .line 249
    :cond_c
    iget-object v1, v0, Lorg/objectweb/asm/t;->v:Lorg/objectweb/asm/d;

    .line 251
    add-int/2addr v4, v12

    .line 252
    invoke-virtual {v1, v4}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 255
    add-int/lit8 v1, v3, 0x3

    .line 257
    add-int/lit8 v3, v3, 0x4

    .line 259
    invoke-direct {v0, v1, v3}, Lorg/objectweb/asm/t;->P(II)V

    .line 262
    return-void

    .line 263
    :cond_d
    iget-object v1, v0, Lorg/objectweb/asm/t;->v:Lorg/objectweb/asm/d;

    .line 265
    invoke-virtual {v1, v4}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 268
    return-void

    .line 89
    :pswitch_data_0
    .packed-switch -0x3
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method private R(Ljava/lang/Object;)V
    .locals 2

    .prologue
    .line 1
    instance-of v0, p1, Ljava/lang/Integer;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Lorg/objectweb/asm/t;->v:Lorg/objectweb/asm/d;

    .line 7
    check-cast p1, Ljava/lang/Integer;

    .line 9
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 12
    move-result p1

    .line 13
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 16
    return-void

    .line 17
    :cond_0
    instance-of v0, p1, Ljava/lang/String;

    .line 19
    if-eqz v0, :cond_1

    .line 21
    iget-object v0, p0, Lorg/objectweb/asm/t;->v:Lorg/objectweb/asm/d;

    .line 23
    const/4 v1, 0x7

    .line 24
    invoke-virtual {v0, v1}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 27
    move-result-object v0

    .line 28
    iget-object v1, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 30
    check-cast p1, Ljava/lang/String;

    .line 32
    invoke-virtual {v1, p1}, Lorg/objectweb/asm/a0;->e(Ljava/lang/String;)Lorg/objectweb/asm/z;

    .line 35
    move-result-object p1

    .line 36
    iget p1, p1, Lorg/objectweb/asm/z;->a:I

    .line 38
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 41
    return-void

    .line 42
    :cond_1
    iget-object v0, p0, Lorg/objectweb/asm/t;->v:Lorg/objectweb/asm/d;

    .line 44
    const/16 v1, 0x8

    .line 46
    invoke-virtual {v0, v1}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 49
    move-result-object v0

    .line 50
    check-cast p1, Lorg/objectweb/asm/r;

    .line 52
    iget p1, p1, Lorg/objectweb/asm/r;->e:I

    .line 54
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 57
    return-void
.end method

.method private X(Lorg/objectweb/asm/r;[Lorg/objectweb/asm/r;)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/t;->R:Lorg/objectweb/asm/r;

    .line 3
    if-eqz v0, :cond_2

    .line 5
    iget v1, p0, Lorg/objectweb/asm/t;->O:I

    .line 7
    const/4 v2, 0x4

    .line 8
    const/4 v3, 0x0

    .line 9
    if-ne v1, v2, :cond_0

    .line 11
    iget-object v0, v0, Lorg/objectweb/asm/r;->k:Lorg/objectweb/asm/o;

    .line 13
    const/16 v1, 0xab

    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-virtual {v0, v1, v3, v2, v2}, Lorg/objectweb/asm/o;->d(IILorg/objectweb/asm/z;Lorg/objectweb/asm/a0;)V

    .line 19
    invoke-direct {p0, v3, p1}, Lorg/objectweb/asm/t;->G(ILorg/objectweb/asm/r;)V

    .line 22
    invoke-virtual {p1}, Lorg/objectweb/asm/r;->e()Lorg/objectweb/asm/r;

    .line 25
    move-result-object p1

    .line 26
    iget-short v0, p1, Lorg/objectweb/asm/r;->b:S

    .line 28
    or-int/lit8 v0, v0, 0x2

    .line 30
    int-to-short v0, v0

    .line 31
    iput-short v0, p1, Lorg/objectweb/asm/r;->b:S

    .line 33
    array-length p1, p2

    .line 34
    move v0, v3

    .line 35
    :goto_0
    if-ge v0, p1, :cond_1

    .line 37
    aget-object v1, p2, v0

    .line 39
    invoke-direct {p0, v3, v1}, Lorg/objectweb/asm/t;->G(ILorg/objectweb/asm/r;)V

    .line 42
    invoke-virtual {v1}, Lorg/objectweb/asm/r;->e()Lorg/objectweb/asm/r;

    .line 45
    move-result-object v1

    .line 46
    iget-short v2, v1, Lorg/objectweb/asm/r;->b:S

    .line 48
    or-int/lit8 v2, v2, 0x2

    .line 50
    int-to-short v2, v2

    .line 51
    iput-short v2, v1, Lorg/objectweb/asm/r;->b:S

    .line 53
    add-int/lit8 v0, v0, 0x1

    .line 55
    goto :goto_0

    .line 56
    :cond_0
    const/4 v0, 0x1

    .line 57
    if-ne v1, v0, :cond_1

    .line 59
    iget v1, p0, Lorg/objectweb/asm/t;->S:I

    .line 61
    sub-int/2addr v1, v0

    .line 62
    iput v1, p0, Lorg/objectweb/asm/t;->S:I

    .line 64
    invoke-direct {p0, v1, p1}, Lorg/objectweb/asm/t;->G(ILorg/objectweb/asm/r;)V

    .line 67
    array-length p1, p2

    .line 68
    :goto_1
    if-ge v3, p1, :cond_1

    .line 70
    aget-object v0, p2, v3

    .line 72
    iget v1, p0, Lorg/objectweb/asm/t;->S:I

    .line 74
    invoke-direct {p0, v1, v0}, Lorg/objectweb/asm/t;->G(ILorg/objectweb/asm/r;)V

    .line 77
    add-int/lit8 v3, v3, 0x1

    .line 79
    goto :goto_1

    .line 80
    :cond_1
    invoke-direct {p0}, Lorg/objectweb/asm/t;->M()V

    .line 83
    :cond_2
    return-void
.end method


# virtual methods
.method public varargs A(IILorg/objectweb/asm/r;[Lorg/objectweb/asm/r;)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 3
    iget v1, v0, Lorg/objectweb/asm/d;->b:I

    .line 5
    iput v1, p0, Lorg/objectweb/asm/t;->a0:I

    .line 7
    const/16 v1, 0xaa

    .line 9
    invoke-virtual {v0, v1}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 15
    iget v1, v1, Lorg/objectweb/asm/d;->b:I

    .line 17
    rem-int/lit8 v1, v1, 0x4

    .line 19
    rsub-int/lit8 v1, v1, 0x4

    .line 21
    rem-int/lit8 v1, v1, 0x4

    .line 23
    const/4 v2, 0x0

    .line 24
    const/4 v3, 0x0

    .line 25
    invoke-virtual {v0, v2, v3, v1}, Lorg/objectweb/asm/d;->h([BII)Lorg/objectweb/asm/d;

    .line 28
    iget-object v0, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 30
    iget v1, p0, Lorg/objectweb/asm/t;->a0:I

    .line 32
    const/4 v2, 0x1

    .line 33
    invoke-virtual {p3, v0, v1, v2}, Lorg/objectweb/asm/r;->i(Lorg/objectweb/asm/d;IZ)V

    .line 36
    iget-object v0, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 38
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/d;->i(I)Lorg/objectweb/asm/d;

    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1, p2}, Lorg/objectweb/asm/d;->i(I)Lorg/objectweb/asm/d;

    .line 45
    array-length p1, p4

    .line 46
    :goto_0
    if-ge v3, p1, :cond_0

    .line 48
    aget-object p2, p4, v3

    .line 50
    iget-object v0, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 52
    iget v1, p0, Lorg/objectweb/asm/t;->a0:I

    .line 54
    invoke-virtual {p2, v0, v1, v2}, Lorg/objectweb/asm/r;->i(Lorg/objectweb/asm/d;IZ)V

    .line 57
    add-int/lit8 v3, v3, 0x1

    .line 59
    goto :goto_0

    .line 60
    :cond_0
    invoke-direct {p0, p3, p4}, Lorg/objectweb/asm/t;->X(Lorg/objectweb/asm/r;[Lorg/objectweb/asm/r;)V

    .line 63
    return-void
.end method

.method public B(ILorg/objectweb/asm/c0;Ljava/lang/String;Z)Lorg/objectweb/asm/a;
    .locals 1

    .prologue
    .line 1
    if-eqz p4, :cond_0

    .line 3
    iget-object p4, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 5
    iget-object v0, p0, Lorg/objectweb/asm/t;->w:Lorg/objectweb/asm/b;

    .line 7
    invoke-static {p4, p1, p2, p3, v0}, Lorg/objectweb/asm/b;->i(Lorg/objectweb/asm/a0;ILorg/objectweb/asm/c0;Ljava/lang/String;Lorg/objectweb/asm/b;)Lorg/objectweb/asm/b;

    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, Lorg/objectweb/asm/t;->w:Lorg/objectweb/asm/b;

    .line 13
    return-object p1

    .line 14
    :cond_0
    iget-object p4, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 16
    iget-object v0, p0, Lorg/objectweb/asm/t;->x:Lorg/objectweb/asm/b;

    .line 18
    invoke-static {p4, p1, p2, p3, v0}, Lorg/objectweb/asm/b;->i(Lorg/objectweb/asm/a0;ILorg/objectweb/asm/c0;Ljava/lang/String;Lorg/objectweb/asm/b;)Lorg/objectweb/asm/b;

    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Lorg/objectweb/asm/t;->x:Lorg/objectweb/asm/b;

    .line 24
    return-object p1
.end method

.method public C(Lorg/objectweb/asm/r;Lorg/objectweb/asm/r;Lorg/objectweb/asm/r;Ljava/lang/String;)V
    .locals 6

    .prologue
    .line 1
    new-instance v0, Lorg/objectweb/asm/q;

    .line 3
    if-eqz p4, :cond_0

    .line 5
    iget-object v1, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 7
    invoke-virtual {v1, p4}, Lorg/objectweb/asm/a0;->e(Ljava/lang/String;)Lorg/objectweb/asm/z;

    .line 10
    move-result-object v1

    .line 11
    iget v1, v1, Lorg/objectweb/asm/z;->a:I

    .line 13
    :goto_0
    move-object v2, p2

    .line 14
    move-object v3, p3

    .line 15
    move-object v5, p4

    .line 16
    move v4, v1

    .line 17
    move-object v1, p1

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    const/4 v1, 0x0

    .line 20
    goto :goto_0

    .line 21
    :goto_1
    invoke-direct/range {v0 .. v5}, Lorg/objectweb/asm/q;-><init>(Lorg/objectweb/asm/r;Lorg/objectweb/asm/r;Lorg/objectweb/asm/r;ILjava/lang/String;)V

    .line 24
    iget-object p1, p0, Lorg/objectweb/asm/t;->m:Lorg/objectweb/asm/q;

    .line 26
    if-nez p1, :cond_1

    .line 28
    iput-object v0, p0, Lorg/objectweb/asm/t;->m:Lorg/objectweb/asm/q;

    .line 30
    goto :goto_2

    .line 31
    :cond_1
    iget-object p1, p0, Lorg/objectweb/asm/t;->n:Lorg/objectweb/asm/q;

    .line 33
    iput-object v0, p1, Lorg/objectweb/asm/q;->f:Lorg/objectweb/asm/q;

    .line 35
    :goto_2
    iput-object v0, p0, Lorg/objectweb/asm/t;->n:Lorg/objectweb/asm/q;

    .line 37
    return-void
.end method

.method public D(ILorg/objectweb/asm/c0;Ljava/lang/String;Z)Lorg/objectweb/asm/a;
    .locals 1

    .prologue
    .line 1
    if-eqz p4, :cond_0

    .line 3
    iget-object p4, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 5
    iget-object v0, p0, Lorg/objectweb/asm/t;->I:Lorg/objectweb/asm/b;

    .line 7
    invoke-static {p4, p1, p2, p3, v0}, Lorg/objectweb/asm/b;->i(Lorg/objectweb/asm/a0;ILorg/objectweb/asm/c0;Ljava/lang/String;Lorg/objectweb/asm/b;)Lorg/objectweb/asm/b;

    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, Lorg/objectweb/asm/t;->I:Lorg/objectweb/asm/b;

    .line 13
    return-object p1

    .line 14
    :cond_0
    iget-object p4, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 16
    iget-object v0, p0, Lorg/objectweb/asm/t;->J:Lorg/objectweb/asm/b;

    .line 18
    invoke-static {p4, p1, p2, p3, v0}, Lorg/objectweb/asm/b;->i(Lorg/objectweb/asm/a0;ILorg/objectweb/asm/c0;Ljava/lang/String;Lorg/objectweb/asm/b;)Lorg/objectweb/asm/b;

    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Lorg/objectweb/asm/t;->J:Lorg/objectweb/asm/b;

    .line 24
    return-object p1
.end method

.method public E(ILjava/lang/String;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 3
    iget v0, v0, Lorg/objectweb/asm/d;->b:I

    .line 5
    iput v0, p0, Lorg/objectweb/asm/t;->a0:I

    .line 7
    iget-object v0, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 9
    invoke-virtual {v0, p2}, Lorg/objectweb/asm/a0;->e(Ljava/lang/String;)Lorg/objectweb/asm/z;

    .line 12
    move-result-object p2

    .line 13
    iget-object v0, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 15
    iget v1, p2, Lorg/objectweb/asm/z;->a:I

    .line 17
    invoke-virtual {v0, p1, v1}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 20
    iget-object v0, p0, Lorg/objectweb/asm/t;->R:Lorg/objectweb/asm/r;

    .line 22
    if-eqz v0, :cond_3

    .line 24
    iget v1, p0, Lorg/objectweb/asm/t;->O:I

    .line 26
    const/4 v2, 0x4

    .line 27
    if-eq v1, v2, :cond_2

    .line 29
    const/4 v2, 0x3

    .line 30
    if-ne v1, v2, :cond_0

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/16 p2, 0xbb

    .line 35
    if-ne p1, p2, :cond_3

    .line 37
    iget p1, p0, Lorg/objectweb/asm/t;->S:I

    .line 39
    add-int/lit8 p1, p1, 0x1

    .line 41
    iget p2, p0, Lorg/objectweb/asm/t;->T:I

    .line 43
    if-le p1, p2, :cond_1

    .line 45
    iput p1, p0, Lorg/objectweb/asm/t;->T:I

    .line 47
    :cond_1
    iput p1, p0, Lorg/objectweb/asm/t;->S:I

    .line 49
    return-void

    .line 50
    :cond_2
    :goto_0
    iget-object v0, v0, Lorg/objectweb/asm/r;->k:Lorg/objectweb/asm/o;

    .line 52
    iget v1, p0, Lorg/objectweb/asm/t;->a0:I

    .line 54
    iget-object v2, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 56
    invoke-virtual {v0, p1, v1, p2, v2}, Lorg/objectweb/asm/o;->d(IILorg/objectweb/asm/z;Lorg/objectweb/asm/a0;)V

    .line 59
    :cond_3
    return-void
.end method

.method public F(II)V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 3
    iget v1, v0, Lorg/objectweb/asm/d;->b:I

    .line 5
    iput v1, p0, Lorg/objectweb/asm/t;->a0:I

    .line 7
    const/16 v1, 0xa9

    .line 9
    const/16 v2, 0x36

    .line 11
    const/4 v3, 0x4

    .line 12
    if-ge p2, v3, :cond_1

    .line 14
    if-eq p1, v1, :cond_1

    .line 16
    if-ge p1, v2, :cond_0

    .line 18
    add-int/lit8 v4, p1, -0x15

    .line 20
    shl-int/lit8 v4, v4, 0x2

    .line 22
    add-int/lit8 v4, v4, 0x1a

    .line 24
    :goto_0
    add-int/2addr v4, p2

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    add-int/lit8 v4, p1, -0x36

    .line 28
    shl-int/lit8 v4, v4, 0x2

    .line 30
    add-int/lit8 v4, v4, 0x3b

    .line 32
    goto :goto_0

    .line 33
    :goto_1
    invoke-virtual {v0, v4}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 36
    goto :goto_2

    .line 37
    :cond_1
    const/16 v4, 0x100

    .line 39
    if-lt p2, v4, :cond_2

    .line 41
    const/16 v4, 0xc4

    .line 43
    invoke-virtual {v0, v4}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0, p1, p2}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    invoke-virtual {v0, p1, p2}, Lorg/objectweb/asm/d;->c(II)Lorg/objectweb/asm/d;

    .line 54
    :goto_2
    iget-object v0, p0, Lorg/objectweb/asm/t;->R:Lorg/objectweb/asm/r;

    .line 56
    if-eqz v0, :cond_7

    .line 58
    iget v4, p0, Lorg/objectweb/asm/t;->O:I

    .line 60
    if-eq v4, v3, :cond_6

    .line 62
    const/4 v5, 0x3

    .line 63
    if-ne v4, v5, :cond_3

    .line 65
    goto :goto_3

    .line 66
    :cond_3
    if-ne p1, v1, :cond_4

    .line 68
    iget-short v1, v0, Lorg/objectweb/asm/r;->b:S

    .line 70
    or-int/lit8 v1, v1, 0x40

    .line 72
    int-to-short v1, v1

    .line 73
    iput-short v1, v0, Lorg/objectweb/asm/r;->b:S

    .line 75
    iget v1, p0, Lorg/objectweb/asm/t;->S:I

    .line 77
    int-to-short v1, v1

    .line 78
    iput-short v1, v0, Lorg/objectweb/asm/r;->h:S

    .line 80
    invoke-direct {p0}, Lorg/objectweb/asm/t;->M()V

    .line 83
    goto :goto_4

    .line 84
    :cond_4
    iget v0, p0, Lorg/objectweb/asm/t;->S:I

    .line 86
    sget-object v1, Lorg/objectweb/asm/t;->j0:[I

    .line 88
    aget v1, v1, p1

    .line 90
    add-int/2addr v0, v1

    .line 91
    iget v1, p0, Lorg/objectweb/asm/t;->T:I

    .line 93
    if-le v0, v1, :cond_5

    .line 95
    iput v0, p0, Lorg/objectweb/asm/t;->T:I

    .line 97
    :cond_5
    iput v0, p0, Lorg/objectweb/asm/t;->S:I

    .line 99
    goto :goto_4

    .line 100
    :cond_6
    :goto_3
    iget-object v0, v0, Lorg/objectweb/asm/r;->k:Lorg/objectweb/asm/o;

    .line 102
    const/4 v1, 0x0

    .line 103
    invoke-virtual {v0, p1, p2, v1, v1}, Lorg/objectweb/asm/o;->d(IILorg/objectweb/asm/z;Lorg/objectweb/asm/a0;)V

    .line 106
    :cond_7
    :goto_4
    iget v0, p0, Lorg/objectweb/asm/t;->O:I

    .line 108
    if-eqz v0, :cond_a

    .line 110
    const/16 v1, 0x16

    .line 112
    if-eq p1, v1, :cond_9

    .line 114
    const/16 v1, 0x18

    .line 116
    if-eq p1, v1, :cond_9

    .line 118
    const/16 v1, 0x37

    .line 120
    if-eq p1, v1, :cond_9

    .line 122
    const/16 v1, 0x39

    .line 124
    if-ne p1, v1, :cond_8

    .line 126
    goto :goto_5

    .line 127
    :cond_8
    add-int/lit8 p2, p2, 0x1

    .line 129
    goto :goto_6

    .line 130
    :cond_9
    :goto_5
    add-int/lit8 p2, p2, 0x2

    .line 132
    :goto_6
    iget v1, p0, Lorg/objectweb/asm/t;->k:I

    .line 134
    if-le p2, v1, :cond_a

    .line 136
    iput p2, p0, Lorg/objectweb/asm/t;->k:I

    .line 138
    :cond_a
    if-lt p1, v2, :cond_b

    .line 140
    if-ne v0, v3, :cond_b

    .line 142
    iget-object p1, p0, Lorg/objectweb/asm/t;->m:Lorg/objectweb/asm/q;

    .line 144
    if-eqz p1, :cond_b

    .line 146
    new-instance p1, Lorg/objectweb/asm/r;

    .line 148
    invoke-direct {p1}, Lorg/objectweb/asm/r;-><init>()V

    .line 151
    invoke-virtual {p0, p1}, Lorg/objectweb/asm/t;->o(Lorg/objectweb/asm/r;)V

    .line 154
    :cond_b
    return-void
.end method

.method H(Lorg/objectweb/asm/e;ZZIII)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 3
    invoke-virtual {v0}, Lorg/objectweb/asm/a0;->S()Lorg/objectweb/asm/e;

    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-ne p1, v0, :cond_7

    .line 10
    iget v0, p0, Lorg/objectweb/asm/t;->h:I

    .line 12
    if-ne p4, v0, :cond_7

    .line 14
    iget p4, p0, Lorg/objectweb/asm/t;->B:I

    .line 16
    if-ne p5, p4, :cond_7

    .line 18
    iget p4, p0, Lorg/objectweb/asm/t;->e:I

    .line 20
    const/high16 p5, 0x20000

    .line 22
    and-int/2addr p4, p5

    .line 23
    const/4 p5, 0x1

    .line 24
    if-eqz p4, :cond_0

    .line 26
    move p4, p5

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move p4, v1

    .line 29
    :goto_0
    if-eq p3, p4, :cond_1

    .line 31
    goto :goto_3

    .line 32
    :cond_1
    iget-object p3, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 34
    invoke-virtual {p3}, Lorg/objectweb/asm/a0;->R()I

    .line 37
    move-result p3

    .line 38
    const/16 p4, 0x31

    .line 40
    if-ge p3, p4, :cond_2

    .line 42
    iget p3, p0, Lorg/objectweb/asm/t;->e:I

    .line 44
    and-int/lit16 p3, p3, 0x1000

    .line 46
    if-eqz p3, :cond_2

    .line 48
    move p3, p5

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    move p3, v1

    .line 51
    :goto_1
    if-eq p2, p3, :cond_3

    .line 53
    return v1

    .line 54
    :cond_3
    if-nez p6, :cond_4

    .line 56
    iget p1, p0, Lorg/objectweb/asm/t;->z:I

    .line 58
    if-eqz p1, :cond_6

    .line 60
    return v1

    .line 61
    :cond_4
    invoke-virtual {p1, p6}, Lorg/objectweb/asm/e;->P(I)I

    .line 64
    move-result p2

    .line 65
    iget p3, p0, Lorg/objectweb/asm/t;->z:I

    .line 67
    if-ne p2, p3, :cond_6

    .line 69
    add-int/lit8 p6, p6, 0x2

    .line 71
    move p2, v1

    .line 72
    :goto_2
    iget p3, p0, Lorg/objectweb/asm/t;->z:I

    .line 74
    if-ge p2, p3, :cond_6

    .line 76
    invoke-virtual {p1, p6}, Lorg/objectweb/asm/e;->P(I)I

    .line 79
    move-result p3

    .line 80
    iget-object p4, p0, Lorg/objectweb/asm/t;->A:[I

    .line 82
    aget p4, p4, p2

    .line 84
    if-eq p3, p4, :cond_5

    .line 86
    return v1

    .line 87
    :cond_5
    add-int/lit8 p6, p6, 0x2

    .line 89
    add-int/lit8 p2, p2, 0x1

    .line 91
    goto :goto_2

    .line 92
    :cond_6
    return p5

    .line 93
    :cond_7
    :goto_3
    return v1
.end method

.method final I(Lorg/objectweb/asm/c$a;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/t;->N:Lorg/objectweb/asm/c;

    .line 3
    invoke-virtual {p1, v0}, Lorg/objectweb/asm/c$a;->b(Lorg/objectweb/asm/c;)V

    .line 6
    iget-object v0, p0, Lorg/objectweb/asm/t;->y:Lorg/objectweb/asm/c;

    .line 8
    invoke-virtual {p1, v0}, Lorg/objectweb/asm/c$a;->b(Lorg/objectweb/asm/c;)V

    .line 11
    return-void
.end method

.method L()I
    .locals 8

    .prologue
    .line 1
    iget v0, p0, Lorg/objectweb/asm/t;->b0:I

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget v0, p0, Lorg/objectweb/asm/t;->c0:I

    .line 7
    add-int/lit8 v0, v0, 0x6

    .line 9
    return v0

    .line 10
    :cond_0
    iget-object v0, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 12
    iget v0, v0, Lorg/objectweb/asm/d;->b:I

    .line 14
    const/16 v1, 0x8

    .line 16
    if-lez v0, :cond_a

    .line 18
    const v2, 0xffff

    .line 21
    if-gt v0, v2, :cond_9

    .line 23
    iget-object v0, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 25
    const-string v2, "Code"

    .line 27
    invoke-virtual {v0, v2}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 30
    iget-object v0, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 32
    iget v0, v0, Lorg/objectweb/asm/d;->b:I

    .line 34
    add-int/lit8 v0, v0, 0x10

    .line 36
    iget-object v2, p0, Lorg/objectweb/asm/t;->m:Lorg/objectweb/asm/q;

    .line 38
    invoke-static {v2}, Lorg/objectweb/asm/q;->b(Lorg/objectweb/asm/q;)I

    .line 41
    move-result v2

    .line 42
    add-int/2addr v0, v2

    .line 43
    add-int/2addr v0, v1

    .line 44
    iget-object v2, p0, Lorg/objectweb/asm/t;->v:Lorg/objectweb/asm/d;

    .line 46
    if-eqz v2, :cond_3

    .line 48
    iget-object v2, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 50
    invoke-virtual {v2}, Lorg/objectweb/asm/a0;->R()I

    .line 53
    move-result v2

    .line 54
    const/16 v3, 0x32

    .line 56
    if-lt v2, v3, :cond_1

    .line 58
    const/4 v2, 0x1

    .line 59
    goto :goto_0

    .line 60
    :cond_1
    const/4 v2, 0x0

    .line 61
    :goto_0
    iget-object v3, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 63
    if-eqz v2, :cond_2

    .line 65
    const-string v2, "StackMapTable"

    .line 67
    goto :goto_1

    .line 68
    :cond_2
    const-string v2, "StackMap"

    .line 70
    :goto_1
    invoke-virtual {v3, v2}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 73
    iget-object v2, p0, Lorg/objectweb/asm/t;->v:Lorg/objectweb/asm/d;

    .line 75
    iget v2, v2, Lorg/objectweb/asm/d;->b:I

    .line 77
    add-int/2addr v2, v1

    .line 78
    add-int/2addr v0, v2

    .line 79
    :cond_3
    iget-object v2, p0, Lorg/objectweb/asm/t;->p:Lorg/objectweb/asm/d;

    .line 81
    if-eqz v2, :cond_4

    .line 83
    iget-object v2, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 85
    const-string v3, "LineNumberTable"

    .line 87
    invoke-virtual {v2, v3}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 90
    iget-object v2, p0, Lorg/objectweb/asm/t;->p:Lorg/objectweb/asm/d;

    .line 92
    iget v2, v2, Lorg/objectweb/asm/d;->b:I

    .line 94
    add-int/2addr v2, v1

    .line 95
    add-int/2addr v0, v2

    .line 96
    :cond_4
    iget-object v2, p0, Lorg/objectweb/asm/t;->r:Lorg/objectweb/asm/d;

    .line 98
    if-eqz v2, :cond_5

    .line 100
    iget-object v2, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 102
    const-string v3, "LocalVariableTable"

    .line 104
    invoke-virtual {v2, v3}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 107
    iget-object v2, p0, Lorg/objectweb/asm/t;->r:Lorg/objectweb/asm/d;

    .line 109
    iget v2, v2, Lorg/objectweb/asm/d;->b:I

    .line 111
    add-int/2addr v2, v1

    .line 112
    add-int/2addr v0, v2

    .line 113
    :cond_5
    iget-object v2, p0, Lorg/objectweb/asm/t;->t:Lorg/objectweb/asm/d;

    .line 115
    if-eqz v2, :cond_6

    .line 117
    iget-object v2, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 119
    const-string v3, "LocalVariableTypeTable"

    .line 121
    invoke-virtual {v2, v3}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 124
    iget-object v2, p0, Lorg/objectweb/asm/t;->t:Lorg/objectweb/asm/d;

    .line 126
    iget v2, v2, Lorg/objectweb/asm/d;->b:I

    .line 128
    add-int/2addr v2, v1

    .line 129
    add-int/2addr v0, v2

    .line 130
    :cond_6
    iget-object v2, p0, Lorg/objectweb/asm/t;->w:Lorg/objectweb/asm/b;

    .line 132
    if-eqz v2, :cond_7

    .line 134
    const-string v3, "RuntimeVisibleTypeAnnotations"

    .line 136
    invoke-virtual {v2, v3}, Lorg/objectweb/asm/b;->f(Ljava/lang/String;)I

    .line 139
    move-result v2

    .line 140
    add-int/2addr v0, v2

    .line 141
    :cond_7
    iget-object v2, p0, Lorg/objectweb/asm/t;->x:Lorg/objectweb/asm/b;

    .line 143
    if-eqz v2, :cond_8

    .line 145
    const-string v3, "RuntimeInvisibleTypeAnnotations"

    .line 147
    invoke-virtual {v2, v3}, Lorg/objectweb/asm/b;->f(Ljava/lang/String;)I

    .line 150
    move-result v2

    .line 151
    add-int/2addr v0, v2

    .line 152
    :cond_8
    iget-object v2, p0, Lorg/objectweb/asm/t;->y:Lorg/objectweb/asm/c;

    .line 154
    if-eqz v2, :cond_b

    .line 156
    iget-object v3, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 158
    iget-object v4, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 160
    move-object v5, v4

    .line 161
    iget-object v4, v5, Lorg/objectweb/asm/d;->a:[B

    .line 163
    iget v5, v5, Lorg/objectweb/asm/d;->b:I

    .line 165
    iget v6, p0, Lorg/objectweb/asm/t;->j:I

    .line 167
    iget v7, p0, Lorg/objectweb/asm/t;->k:I

    .line 169
    invoke-virtual/range {v2 .. v7}, Lorg/objectweb/asm/c;->c(Lorg/objectweb/asm/a0;[BIII)I

    .line 172
    move-result v2

    .line 173
    add-int/2addr v0, v2

    .line 174
    goto :goto_2

    .line 175
    :cond_9
    new-instance v0, Lorg/objectweb/asm/MethodTooLargeException;

    .line 177
    iget-object v1, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 179
    invoke-virtual {v1}, Lorg/objectweb/asm/a0;->O()Ljava/lang/String;

    .line 182
    move-result-object v1

    .line 183
    iget-object v2, p0, Lorg/objectweb/asm/t;->g:Ljava/lang/String;

    .line 185
    iget-object v3, p0, Lorg/objectweb/asm/t;->i:Ljava/lang/String;

    .line 187
    iget-object v4, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 189
    iget v4, v4, Lorg/objectweb/asm/d;->b:I

    .line 191
    invoke-direct {v0, v1, v2, v3, v4}, Lorg/objectweb/asm/MethodTooLargeException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 194
    throw v0

    .line 195
    :cond_a
    move v0, v1

    .line 196
    :cond_b
    :goto_2
    iget v2, p0, Lorg/objectweb/asm/t;->z:I

    .line 198
    if-lez v2, :cond_c

    .line 200
    iget-object v2, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 202
    const-string v3, "Exceptions"

    .line 204
    invoke-virtual {v2, v3}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 207
    const/4 v2, 0x2

    .line 208
    iget v3, p0, Lorg/objectweb/asm/t;->z:I

    .line 210
    invoke-static {v3, v2, v1, v0}, Landroidx/compose/runtime/composer/gapbuffer/b;->a(IIII)I

    .line 213
    move-result v0

    .line 214
    :cond_c
    iget-object v1, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 216
    iget v2, p0, Lorg/objectweb/asm/t;->e:I

    .line 218
    iget v3, p0, Lorg/objectweb/asm/t;->B:I

    .line 220
    invoke-static {v1, v2, v3}, Lorg/objectweb/asm/c;->b(Lorg/objectweb/asm/a0;II)I

    .line 223
    move-result v1

    .line 224
    add-int/2addr v0, v1

    .line 225
    iget-object v1, p0, Lorg/objectweb/asm/t;->C:Lorg/objectweb/asm/b;

    .line 227
    iget-object v2, p0, Lorg/objectweb/asm/t;->D:Lorg/objectweb/asm/b;

    .line 229
    iget-object v3, p0, Lorg/objectweb/asm/t;->I:Lorg/objectweb/asm/b;

    .line 231
    iget-object v4, p0, Lorg/objectweb/asm/t;->J:Lorg/objectweb/asm/b;

    .line 233
    invoke-static {v1, v2, v3, v4}, Lorg/objectweb/asm/b;->g(Lorg/objectweb/asm/b;Lorg/objectweb/asm/b;Lorg/objectweb/asm/b;Lorg/objectweb/asm/b;)I

    .line 236
    move-result v1

    .line 237
    add-int/2addr v0, v1

    .line 238
    iget-object v1, p0, Lorg/objectweb/asm/t;->F:[Lorg/objectweb/asm/b;

    .line 240
    if-eqz v1, :cond_e

    .line 242
    iget v2, p0, Lorg/objectweb/asm/t;->E:I

    .line 244
    if-nez v2, :cond_d

    .line 246
    array-length v2, v1

    .line 247
    :cond_d
    const-string v3, "RuntimeVisibleParameterAnnotations"

    .line 249
    invoke-static {v3, v1, v2}, Lorg/objectweb/asm/b;->h(Ljava/lang/String;[Lorg/objectweb/asm/b;I)I

    .line 252
    move-result v1

    .line 253
    add-int/2addr v0, v1

    .line 254
    :cond_e
    iget-object v1, p0, Lorg/objectweb/asm/t;->H:[Lorg/objectweb/asm/b;

    .line 256
    if-eqz v1, :cond_10

    .line 258
    iget v2, p0, Lorg/objectweb/asm/t;->G:I

    .line 260
    if-nez v2, :cond_f

    .line 262
    array-length v2, v1

    .line 263
    :cond_f
    const-string v3, "RuntimeInvisibleParameterAnnotations"

    .line 265
    invoke-static {v3, v1, v2}, Lorg/objectweb/asm/b;->h(Ljava/lang/String;[Lorg/objectweb/asm/b;I)I

    .line 268
    move-result v1

    .line 269
    add-int/2addr v0, v1

    .line 270
    :cond_10
    iget-object v1, p0, Lorg/objectweb/asm/t;->K:Lorg/objectweb/asm/d;

    .line 272
    if-eqz v1, :cond_11

    .line 274
    iget-object v1, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 276
    const-string v2, "AnnotationDefault"

    .line 278
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 281
    iget-object v1, p0, Lorg/objectweb/asm/t;->K:Lorg/objectweb/asm/d;

    .line 283
    iget v1, v1, Lorg/objectweb/asm/d;->b:I

    .line 285
    add-int/lit8 v1, v1, 0x6

    .line 287
    add-int/2addr v0, v1

    .line 288
    :cond_11
    iget-object v1, p0, Lorg/objectweb/asm/t;->M:Lorg/objectweb/asm/d;

    .line 290
    if-eqz v1, :cond_12

    .line 292
    iget-object v1, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 294
    const-string v2, "MethodParameters"

    .line 296
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 299
    iget-object v1, p0, Lorg/objectweb/asm/t;->M:Lorg/objectweb/asm/d;

    .line 301
    iget v1, v1, Lorg/objectweb/asm/d;->b:I

    .line 303
    add-int/lit8 v1, v1, 0x7

    .line 305
    add-int/2addr v0, v1

    .line 306
    :cond_12
    iget-object v1, p0, Lorg/objectweb/asm/t;->N:Lorg/objectweb/asm/c;

    .line 308
    if-eqz v1, :cond_13

    .line 310
    iget-object v2, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 312
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/c;->a(Lorg/objectweb/asm/a0;)I

    .line 315
    move-result v1

    .line 316
    add-int/2addr v0, v1

    .line 317
    :cond_13
    return v0
.end method

.method N()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lorg/objectweb/asm/t;->Z:Z

    .line 3
    return v0
.end method

.method O()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lorg/objectweb/asm/t;->u:I

    .line 3
    if-lez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method S(Lorg/objectweb/asm/d;)V
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v6, p1

    .line 5
    iget-object v1, v0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 7
    invoke-virtual {v1}, Lorg/objectweb/asm/a0;->R()I

    .line 10
    move-result v1

    .line 11
    const/16 v2, 0x31

    .line 13
    const/4 v8, 0x0

    .line 14
    const/4 v9, 0x1

    .line 15
    if-ge v1, v2, :cond_0

    .line 17
    move v1, v9

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v1, v8

    .line 20
    :goto_0
    if-eqz v1, :cond_1

    .line 22
    const/16 v2, 0x1000

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move v2, v8

    .line 26
    :goto_1
    iget v3, v0, Lorg/objectweb/asm/t;->e:I

    .line 28
    not-int v2, v2

    .line 29
    and-int/2addr v2, v3

    .line 30
    invoke-virtual {v6, v2}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 33
    move-result-object v2

    .line 34
    iget v3, v0, Lorg/objectweb/asm/t;->f:I

    .line 36
    invoke-virtual {v2, v3}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 39
    move-result-object v2

    .line 40
    iget v3, v0, Lorg/objectweb/asm/t;->h:I

    .line 42
    invoke-virtual {v2, v3}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 45
    iget v2, v0, Lorg/objectweb/asm/t;->b0:I

    .line 47
    if-eqz v2, :cond_2

    .line 49
    iget-object v1, v0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 51
    invoke-virtual {v1}, Lorg/objectweb/asm/a0;->S()Lorg/objectweb/asm/e;

    .line 54
    move-result-object v1

    .line 55
    iget-object v1, v1, Lorg/objectweb/asm/e;->c:[B

    .line 57
    iget v2, v0, Lorg/objectweb/asm/t;->b0:I

    .line 59
    iget v3, v0, Lorg/objectweb/asm/t;->c0:I

    .line 61
    invoke-virtual {v6, v1, v2, v3}, Lorg/objectweb/asm/d;->h([BII)Lorg/objectweb/asm/d;

    .line 64
    return-void

    .line 65
    :cond_2
    iget-object v2, v0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 67
    iget v2, v2, Lorg/objectweb/asm/d;->b:I

    .line 69
    if-lez v2, :cond_3

    .line 71
    move v2, v9

    .line 72
    goto :goto_2

    .line 73
    :cond_3
    move v2, v8

    .line 74
    :goto_2
    iget v3, v0, Lorg/objectweb/asm/t;->z:I

    .line 76
    if-lez v3, :cond_4

    .line 78
    add-int/lit8 v2, v2, 0x1

    .line 80
    :cond_4
    iget v3, v0, Lorg/objectweb/asm/t;->e:I

    .line 82
    and-int/lit16 v4, v3, 0x1000

    .line 84
    if-eqz v4, :cond_5

    .line 86
    if-eqz v1, :cond_5

    .line 88
    add-int/lit8 v2, v2, 0x1

    .line 90
    :cond_5
    iget v1, v0, Lorg/objectweb/asm/t;->B:I

    .line 92
    if-eqz v1, :cond_6

    .line 94
    add-int/lit8 v2, v2, 0x1

    .line 96
    :cond_6
    const/high16 v1, 0x20000

    .line 98
    and-int/2addr v1, v3

    .line 99
    if-eqz v1, :cond_7

    .line 101
    add-int/lit8 v2, v2, 0x1

    .line 103
    :cond_7
    iget-object v1, v0, Lorg/objectweb/asm/t;->C:Lorg/objectweb/asm/b;

    .line 105
    if-eqz v1, :cond_8

    .line 107
    add-int/lit8 v2, v2, 0x1

    .line 109
    :cond_8
    iget-object v1, v0, Lorg/objectweb/asm/t;->D:Lorg/objectweb/asm/b;

    .line 111
    if-eqz v1, :cond_9

    .line 113
    add-int/lit8 v2, v2, 0x1

    .line 115
    :cond_9
    iget-object v1, v0, Lorg/objectweb/asm/t;->F:[Lorg/objectweb/asm/b;

    .line 117
    if-eqz v1, :cond_a

    .line 119
    add-int/lit8 v2, v2, 0x1

    .line 121
    :cond_a
    iget-object v1, v0, Lorg/objectweb/asm/t;->H:[Lorg/objectweb/asm/b;

    .line 123
    if-eqz v1, :cond_b

    .line 125
    add-int/lit8 v2, v2, 0x1

    .line 127
    :cond_b
    iget-object v1, v0, Lorg/objectweb/asm/t;->I:Lorg/objectweb/asm/b;

    .line 129
    if-eqz v1, :cond_c

    .line 131
    add-int/lit8 v2, v2, 0x1

    .line 133
    :cond_c
    iget-object v1, v0, Lorg/objectweb/asm/t;->J:Lorg/objectweb/asm/b;

    .line 135
    if-eqz v1, :cond_d

    .line 137
    add-int/lit8 v2, v2, 0x1

    .line 139
    :cond_d
    iget-object v1, v0, Lorg/objectweb/asm/t;->K:Lorg/objectweb/asm/d;

    .line 141
    if-eqz v1, :cond_e

    .line 143
    add-int/lit8 v2, v2, 0x1

    .line 145
    :cond_e
    iget-object v1, v0, Lorg/objectweb/asm/t;->M:Lorg/objectweb/asm/d;

    .line 147
    if-eqz v1, :cond_f

    .line 149
    add-int/lit8 v2, v2, 0x1

    .line 151
    :cond_f
    iget-object v1, v0, Lorg/objectweb/asm/t;->N:Lorg/objectweb/asm/c;

    .line 153
    if-eqz v1, :cond_10

    .line 155
    invoke-virtual {v1}, Lorg/objectweb/asm/c;->d()I

    .line 158
    move-result v1

    .line 159
    add-int/2addr v2, v1

    .line 160
    :cond_10
    invoke-virtual {v6, v2}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 163
    iget-object v1, v0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 165
    iget v1, v1, Lorg/objectweb/asm/d;->b:I

    .line 167
    if-lez v1, :cond_20

    .line 169
    add-int/lit8 v1, v1, 0xa

    .line 171
    iget-object v2, v0, Lorg/objectweb/asm/t;->m:Lorg/objectweb/asm/q;

    .line 173
    invoke-static {v2}, Lorg/objectweb/asm/q;->b(Lorg/objectweb/asm/q;)I

    .line 176
    move-result v2

    .line 177
    add-int/2addr v1, v2

    .line 178
    iget-object v2, v0, Lorg/objectweb/asm/t;->v:Lorg/objectweb/asm/d;

    .line 180
    if-eqz v2, :cond_11

    .line 182
    iget v2, v2, Lorg/objectweb/asm/d;->b:I

    .line 184
    add-int/lit8 v2, v2, 0x8

    .line 186
    add-int/2addr v1, v2

    .line 187
    move v2, v9

    .line 188
    goto :goto_3

    .line 189
    :cond_11
    move v2, v8

    .line 190
    :goto_3
    iget-object v3, v0, Lorg/objectweb/asm/t;->p:Lorg/objectweb/asm/d;

    .line 192
    if-eqz v3, :cond_12

    .line 194
    iget v3, v3, Lorg/objectweb/asm/d;->b:I

    .line 196
    add-int/lit8 v3, v3, 0x8

    .line 198
    add-int/2addr v1, v3

    .line 199
    add-int/lit8 v2, v2, 0x1

    .line 201
    :cond_12
    iget-object v3, v0, Lorg/objectweb/asm/t;->r:Lorg/objectweb/asm/d;

    .line 203
    if-eqz v3, :cond_13

    .line 205
    iget v3, v3, Lorg/objectweb/asm/d;->b:I

    .line 207
    add-int/lit8 v3, v3, 0x8

    .line 209
    add-int/2addr v1, v3

    .line 210
    add-int/lit8 v2, v2, 0x1

    .line 212
    :cond_13
    iget-object v3, v0, Lorg/objectweb/asm/t;->t:Lorg/objectweb/asm/d;

    .line 214
    if-eqz v3, :cond_14

    .line 216
    iget v3, v3, Lorg/objectweb/asm/d;->b:I

    .line 218
    add-int/lit8 v3, v3, 0x8

    .line 220
    add-int/2addr v1, v3

    .line 221
    add-int/lit8 v2, v2, 0x1

    .line 223
    :cond_14
    iget-object v3, v0, Lorg/objectweb/asm/t;->w:Lorg/objectweb/asm/b;

    .line 225
    const-string v4, "RuntimeVisibleTypeAnnotations"

    .line 227
    if-eqz v3, :cond_15

    .line 229
    invoke-virtual {v3, v4}, Lorg/objectweb/asm/b;->f(Ljava/lang/String;)I

    .line 232
    move-result v3

    .line 233
    add-int/2addr v1, v3

    .line 234
    add-int/lit8 v2, v2, 0x1

    .line 236
    :cond_15
    iget-object v3, v0, Lorg/objectweb/asm/t;->x:Lorg/objectweb/asm/b;

    .line 238
    const-string v5, "RuntimeInvisibleTypeAnnotations"

    .line 240
    if-eqz v3, :cond_16

    .line 242
    invoke-virtual {v3, v5}, Lorg/objectweb/asm/b;->f(Ljava/lang/String;)I

    .line 245
    move-result v3

    .line 246
    add-int/2addr v1, v3

    .line 247
    add-int/lit8 v2, v2, 0x1

    .line 249
    :cond_16
    iget-object v10, v0, Lorg/objectweb/asm/t;->y:Lorg/objectweb/asm/c;

    .line 251
    if-eqz v10, :cond_17

    .line 253
    iget-object v11, v0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 255
    iget-object v3, v0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 257
    iget-object v12, v3, Lorg/objectweb/asm/d;->a:[B

    .line 259
    iget v13, v3, Lorg/objectweb/asm/d;->b:I

    .line 261
    iget v14, v0, Lorg/objectweb/asm/t;->j:I

    .line 263
    iget v15, v0, Lorg/objectweb/asm/t;->k:I

    .line 265
    invoke-virtual/range {v10 .. v15}, Lorg/objectweb/asm/c;->c(Lorg/objectweb/asm/a0;[BIII)I

    .line 268
    move-result v3

    .line 269
    add-int/2addr v1, v3

    .line 270
    iget-object v3, v0, Lorg/objectweb/asm/t;->y:Lorg/objectweb/asm/c;

    .line 272
    invoke-virtual {v3}, Lorg/objectweb/asm/c;->d()I

    .line 275
    move-result v3

    .line 276
    add-int/2addr v2, v3

    .line 277
    :cond_17
    iget-object v3, v0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 279
    const-string v7, "Code"

    .line 281
    invoke-virtual {v3, v7}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 284
    move-result v3

    .line 285
    invoke-virtual {v6, v3}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 288
    move-result-object v3

    .line 289
    invoke-virtual {v3, v1}, Lorg/objectweb/asm/d;->i(I)Lorg/objectweb/asm/d;

    .line 292
    move-result-object v1

    .line 293
    iget v3, v0, Lorg/objectweb/asm/t;->j:I

    .line 295
    invoke-virtual {v1, v3}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 298
    move-result-object v1

    .line 299
    iget v3, v0, Lorg/objectweb/asm/t;->k:I

    .line 301
    invoke-virtual {v1, v3}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 304
    move-result-object v1

    .line 305
    iget-object v3, v0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 307
    iget v3, v3, Lorg/objectweb/asm/d;->b:I

    .line 309
    invoke-virtual {v1, v3}, Lorg/objectweb/asm/d;->i(I)Lorg/objectweb/asm/d;

    .line 312
    move-result-object v1

    .line 313
    iget-object v3, v0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 315
    iget-object v7, v3, Lorg/objectweb/asm/d;->a:[B

    .line 317
    iget v3, v3, Lorg/objectweb/asm/d;->b:I

    .line 319
    invoke-virtual {v1, v7, v8, v3}, Lorg/objectweb/asm/d;->h([BII)Lorg/objectweb/asm/d;

    .line 322
    iget-object v1, v0, Lorg/objectweb/asm/t;->m:Lorg/objectweb/asm/q;

    .line 324
    invoke-static {v1, v6}, Lorg/objectweb/asm/q;->c(Lorg/objectweb/asm/q;Lorg/objectweb/asm/d;)V

    .line 327
    invoke-virtual {v6, v2}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 330
    iget-object v1, v0, Lorg/objectweb/asm/t;->v:Lorg/objectweb/asm/d;

    .line 332
    if-eqz v1, :cond_1a

    .line 334
    iget-object v1, v0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 336
    invoke-virtual {v1}, Lorg/objectweb/asm/a0;->R()I

    .line 339
    move-result v1

    .line 340
    const/16 v2, 0x32

    .line 342
    if-lt v1, v2, :cond_18

    .line 344
    move v1, v9

    .line 345
    goto :goto_4

    .line 346
    :cond_18
    move v1, v8

    .line 347
    :goto_4
    iget-object v2, v0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 349
    if-eqz v1, :cond_19

    .line 351
    const-string v1, "StackMapTable"

    .line 353
    goto :goto_5

    .line 354
    :cond_19
    const-string v1, "StackMap"

    .line 356
    :goto_5
    invoke-virtual {v2, v1}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 359
    move-result v1

    .line 360
    invoke-virtual {v6, v1}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 363
    move-result-object v1

    .line 364
    iget-object v2, v0, Lorg/objectweb/asm/t;->v:Lorg/objectweb/asm/d;

    .line 366
    iget v2, v2, Lorg/objectweb/asm/d;->b:I

    .line 368
    add-int/lit8 v2, v2, 0x2

    .line 370
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/d;->i(I)Lorg/objectweb/asm/d;

    .line 373
    move-result-object v1

    .line 374
    iget v2, v0, Lorg/objectweb/asm/t;->u:I

    .line 376
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 379
    move-result-object v1

    .line 380
    iget-object v2, v0, Lorg/objectweb/asm/t;->v:Lorg/objectweb/asm/d;

    .line 382
    iget-object v3, v2, Lorg/objectweb/asm/d;->a:[B

    .line 384
    iget v2, v2, Lorg/objectweb/asm/d;->b:I

    .line 386
    invoke-virtual {v1, v3, v8, v2}, Lorg/objectweb/asm/d;->h([BII)Lorg/objectweb/asm/d;

    .line 389
    :cond_1a
    iget-object v1, v0, Lorg/objectweb/asm/t;->p:Lorg/objectweb/asm/d;

    .line 391
    if-eqz v1, :cond_1b

    .line 393
    iget-object v1, v0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 395
    const-string v2, "LineNumberTable"

    .line 397
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 400
    move-result v1

    .line 401
    invoke-virtual {v6, v1}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 404
    move-result-object v1

    .line 405
    iget-object v2, v0, Lorg/objectweb/asm/t;->p:Lorg/objectweb/asm/d;

    .line 407
    iget v2, v2, Lorg/objectweb/asm/d;->b:I

    .line 409
    add-int/lit8 v2, v2, 0x2

    .line 411
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/d;->i(I)Lorg/objectweb/asm/d;

    .line 414
    move-result-object v1

    .line 415
    iget v2, v0, Lorg/objectweb/asm/t;->o:I

    .line 417
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 420
    move-result-object v1

    .line 421
    iget-object v2, v0, Lorg/objectweb/asm/t;->p:Lorg/objectweb/asm/d;

    .line 423
    iget-object v3, v2, Lorg/objectweb/asm/d;->a:[B

    .line 425
    iget v2, v2, Lorg/objectweb/asm/d;->b:I

    .line 427
    invoke-virtual {v1, v3, v8, v2}, Lorg/objectweb/asm/d;->h([BII)Lorg/objectweb/asm/d;

    .line 430
    :cond_1b
    iget-object v1, v0, Lorg/objectweb/asm/t;->r:Lorg/objectweb/asm/d;

    .line 432
    if-eqz v1, :cond_1c

    .line 434
    iget-object v1, v0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 436
    const-string v2, "LocalVariableTable"

    .line 438
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 441
    move-result v1

    .line 442
    invoke-virtual {v6, v1}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 445
    move-result-object v1

    .line 446
    iget-object v2, v0, Lorg/objectweb/asm/t;->r:Lorg/objectweb/asm/d;

    .line 448
    iget v2, v2, Lorg/objectweb/asm/d;->b:I

    .line 450
    add-int/lit8 v2, v2, 0x2

    .line 452
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/d;->i(I)Lorg/objectweb/asm/d;

    .line 455
    move-result-object v1

    .line 456
    iget v2, v0, Lorg/objectweb/asm/t;->q:I

    .line 458
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 461
    move-result-object v1

    .line 462
    iget-object v2, v0, Lorg/objectweb/asm/t;->r:Lorg/objectweb/asm/d;

    .line 464
    iget-object v3, v2, Lorg/objectweb/asm/d;->a:[B

    .line 466
    iget v2, v2, Lorg/objectweb/asm/d;->b:I

    .line 468
    invoke-virtual {v1, v3, v8, v2}, Lorg/objectweb/asm/d;->h([BII)Lorg/objectweb/asm/d;

    .line 471
    :cond_1c
    iget-object v1, v0, Lorg/objectweb/asm/t;->t:Lorg/objectweb/asm/d;

    .line 473
    if-eqz v1, :cond_1d

    .line 475
    iget-object v1, v0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 477
    const-string v2, "LocalVariableTypeTable"

    .line 479
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 482
    move-result v1

    .line 483
    invoke-virtual {v6, v1}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 486
    move-result-object v1

    .line 487
    iget-object v2, v0, Lorg/objectweb/asm/t;->t:Lorg/objectweb/asm/d;

    .line 489
    iget v2, v2, Lorg/objectweb/asm/d;->b:I

    .line 491
    add-int/lit8 v2, v2, 0x2

    .line 493
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/d;->i(I)Lorg/objectweb/asm/d;

    .line 496
    move-result-object v1

    .line 497
    iget v2, v0, Lorg/objectweb/asm/t;->s:I

    .line 499
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 502
    move-result-object v1

    .line 503
    iget-object v2, v0, Lorg/objectweb/asm/t;->t:Lorg/objectweb/asm/d;

    .line 505
    iget-object v3, v2, Lorg/objectweb/asm/d;->a:[B

    .line 507
    iget v2, v2, Lorg/objectweb/asm/d;->b:I

    .line 509
    invoke-virtual {v1, v3, v8, v2}, Lorg/objectweb/asm/d;->h([BII)Lorg/objectweb/asm/d;

    .line 512
    :cond_1d
    iget-object v1, v0, Lorg/objectweb/asm/t;->w:Lorg/objectweb/asm/b;

    .line 514
    if-eqz v1, :cond_1e

    .line 516
    iget-object v2, v0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 518
    invoke-virtual {v2, v4}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 521
    move-result v2

    .line 522
    invoke-virtual {v1, v2, v6}, Lorg/objectweb/asm/b;->k(ILorg/objectweb/asm/d;)V

    .line 525
    :cond_1e
    iget-object v1, v0, Lorg/objectweb/asm/t;->x:Lorg/objectweb/asm/b;

    .line 527
    if-eqz v1, :cond_1f

    .line 529
    iget-object v2, v0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 531
    invoke-virtual {v2, v5}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 534
    move-result v2

    .line 535
    invoke-virtual {v1, v2, v6}, Lorg/objectweb/asm/b;->k(ILorg/objectweb/asm/d;)V

    .line 538
    :cond_1f
    iget-object v1, v0, Lorg/objectweb/asm/t;->y:Lorg/objectweb/asm/c;

    .line 540
    if-eqz v1, :cond_20

    .line 542
    iget-object v2, v0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 544
    iget-object v3, v0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 546
    iget-object v4, v3, Lorg/objectweb/asm/d;->a:[B

    .line 548
    iget v3, v3, Lorg/objectweb/asm/d;->b:I

    .line 550
    iget v5, v0, Lorg/objectweb/asm/t;->j:I

    .line 552
    iget v6, v0, Lorg/objectweb/asm/t;->k:I

    .line 554
    move-object v7, v4

    .line 555
    move v4, v3

    .line 556
    move-object v3, v7

    .line 557
    move-object/from16 v7, p1

    .line 559
    invoke-virtual/range {v1 .. v7}, Lorg/objectweb/asm/c;->j(Lorg/objectweb/asm/a0;[BIIILorg/objectweb/asm/d;)V

    .line 562
    move-object v6, v7

    .line 563
    :cond_20
    iget v1, v0, Lorg/objectweb/asm/t;->z:I

    .line 565
    if-lez v1, :cond_21

    .line 567
    iget-object v1, v0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 569
    const-string v2, "Exceptions"

    .line 571
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 574
    move-result v1

    .line 575
    invoke-virtual {v6, v1}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 578
    move-result-object v1

    .line 579
    iget v2, v0, Lorg/objectweb/asm/t;->z:I

    .line 581
    mul-int/lit8 v2, v2, 0x2

    .line 583
    add-int/lit8 v2, v2, 0x2

    .line 585
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/d;->i(I)Lorg/objectweb/asm/d;

    .line 588
    move-result-object v1

    .line 589
    iget v2, v0, Lorg/objectweb/asm/t;->z:I

    .line 591
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 594
    iget-object v1, v0, Lorg/objectweb/asm/t;->A:[I

    .line 596
    array-length v2, v1

    .line 597
    move v3, v8

    .line 598
    :goto_6
    if-ge v3, v2, :cond_21

    .line 600
    aget v4, v1, v3

    .line 602
    invoke-virtual {v6, v4}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 605
    add-int/lit8 v3, v3, 0x1

    .line 607
    goto :goto_6

    .line 608
    :cond_21
    iget-object v1, v0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 610
    iget v2, v0, Lorg/objectweb/asm/t;->e:I

    .line 612
    iget v3, v0, Lorg/objectweb/asm/t;->B:I

    .line 614
    invoke-static {v1, v2, v3, v6}, Lorg/objectweb/asm/c;->h(Lorg/objectweb/asm/a0;IILorg/objectweb/asm/d;)V

    .line 617
    iget-object v1, v0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 619
    iget-object v2, v0, Lorg/objectweb/asm/t;->C:Lorg/objectweb/asm/b;

    .line 621
    iget-object v3, v0, Lorg/objectweb/asm/t;->D:Lorg/objectweb/asm/b;

    .line 623
    iget-object v4, v0, Lorg/objectweb/asm/t;->I:Lorg/objectweb/asm/b;

    .line 625
    iget-object v5, v0, Lorg/objectweb/asm/t;->J:Lorg/objectweb/asm/b;

    .line 627
    invoke-static/range {v1 .. v6}, Lorg/objectweb/asm/b;->l(Lorg/objectweb/asm/a0;Lorg/objectweb/asm/b;Lorg/objectweb/asm/b;Lorg/objectweb/asm/b;Lorg/objectweb/asm/b;Lorg/objectweb/asm/d;)V

    .line 630
    iget-object v1, v0, Lorg/objectweb/asm/t;->F:[Lorg/objectweb/asm/b;

    .line 632
    if-eqz v1, :cond_23

    .line 634
    iget-object v1, v0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 636
    const-string v2, "RuntimeVisibleParameterAnnotations"

    .line 638
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 641
    move-result v1

    .line 642
    iget-object v2, v0, Lorg/objectweb/asm/t;->F:[Lorg/objectweb/asm/b;

    .line 644
    iget v3, v0, Lorg/objectweb/asm/t;->E:I

    .line 646
    if-nez v3, :cond_22

    .line 648
    array-length v3, v2

    .line 649
    :cond_22
    invoke-static {v1, v2, v3, v6}, Lorg/objectweb/asm/b;->m(I[Lorg/objectweb/asm/b;ILorg/objectweb/asm/d;)V

    .line 652
    :cond_23
    iget-object v1, v0, Lorg/objectweb/asm/t;->H:[Lorg/objectweb/asm/b;

    .line 654
    if-eqz v1, :cond_25

    .line 656
    iget-object v1, v0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 658
    const-string v2, "RuntimeInvisibleParameterAnnotations"

    .line 660
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 663
    move-result v1

    .line 664
    iget-object v2, v0, Lorg/objectweb/asm/t;->H:[Lorg/objectweb/asm/b;

    .line 666
    iget v3, v0, Lorg/objectweb/asm/t;->G:I

    .line 668
    if-nez v3, :cond_24

    .line 670
    array-length v3, v2

    .line 671
    :cond_24
    invoke-static {v1, v2, v3, v6}, Lorg/objectweb/asm/b;->m(I[Lorg/objectweb/asm/b;ILorg/objectweb/asm/d;)V

    .line 674
    :cond_25
    iget-object v1, v0, Lorg/objectweb/asm/t;->K:Lorg/objectweb/asm/d;

    .line 676
    if-eqz v1, :cond_26

    .line 678
    iget-object v1, v0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 680
    const-string v2, "AnnotationDefault"

    .line 682
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 685
    move-result v1

    .line 686
    invoke-virtual {v6, v1}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 689
    move-result-object v1

    .line 690
    iget-object v2, v0, Lorg/objectweb/asm/t;->K:Lorg/objectweb/asm/d;

    .line 692
    iget v2, v2, Lorg/objectweb/asm/d;->b:I

    .line 694
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/d;->i(I)Lorg/objectweb/asm/d;

    .line 697
    move-result-object v1

    .line 698
    iget-object v2, v0, Lorg/objectweb/asm/t;->K:Lorg/objectweb/asm/d;

    .line 700
    iget-object v3, v2, Lorg/objectweb/asm/d;->a:[B

    .line 702
    iget v2, v2, Lorg/objectweb/asm/d;->b:I

    .line 704
    invoke-virtual {v1, v3, v8, v2}, Lorg/objectweb/asm/d;->h([BII)Lorg/objectweb/asm/d;

    .line 707
    :cond_26
    iget-object v1, v0, Lorg/objectweb/asm/t;->M:Lorg/objectweb/asm/d;

    .line 709
    if-eqz v1, :cond_27

    .line 711
    iget-object v1, v0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 713
    const-string v2, "MethodParameters"

    .line 715
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 718
    move-result v1

    .line 719
    invoke-virtual {v6, v1}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 722
    move-result-object v1

    .line 723
    iget-object v2, v0, Lorg/objectweb/asm/t;->M:Lorg/objectweb/asm/d;

    .line 725
    iget v2, v2, Lorg/objectweb/asm/d;->b:I

    .line 727
    add-int/2addr v2, v9

    .line 728
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/d;->i(I)Lorg/objectweb/asm/d;

    .line 731
    move-result-object v1

    .line 732
    iget v2, v0, Lorg/objectweb/asm/t;->L:I

    .line 734
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 737
    move-result-object v1

    .line 738
    iget-object v2, v0, Lorg/objectweb/asm/t;->M:Lorg/objectweb/asm/d;

    .line 740
    iget-object v3, v2, Lorg/objectweb/asm/d;->a:[B

    .line 742
    iget v2, v2, Lorg/objectweb/asm/d;->b:I

    .line 744
    invoke-virtual {v1, v3, v8, v2}, Lorg/objectweb/asm/d;->h([BII)Lorg/objectweb/asm/d;

    .line 747
    :cond_27
    iget-object v1, v0, Lorg/objectweb/asm/t;->N:Lorg/objectweb/asm/c;

    .line 749
    if-eqz v1, :cond_28

    .line 751
    iget-object v2, v0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 753
    invoke-virtual {v1, v2, v6}, Lorg/objectweb/asm/c;->i(Lorg/objectweb/asm/a0;Lorg/objectweb/asm/d;)V

    .line 756
    :cond_28
    return-void
.end method

.method T(II)V
    .locals 0

    .prologue
    .line 1
    add-int/lit8 p1, p1, 0x6

    .line 3
    iput p1, p0, Lorg/objectweb/asm/t;->b0:I

    .line 5
    add-int/lit8 p2, p2, -0x6

    .line 7
    iput p2, p0, Lorg/objectweb/asm/t;->c0:I

    .line 9
    return-void
.end method

.method U(II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/t;->X:[I

    .line 3
    aput p2, v0, p1

    .line 5
    return-void
.end method

.method V()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/t;->W:[I

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-object v0, p0, Lorg/objectweb/asm/t;->v:Lorg/objectweb/asm/d;

    .line 7
    if-nez v0, :cond_0

    .line 9
    new-instance v0, Lorg/objectweb/asm/d;

    .line 11
    invoke-direct {v0}, Lorg/objectweb/asm/d;-><init>()V

    .line 14
    iput-object v0, p0, Lorg/objectweb/asm/t;->v:Lorg/objectweb/asm/d;

    .line 16
    :cond_0
    invoke-direct {p0}, Lorg/objectweb/asm/t;->Q()V

    .line 19
    iget v0, p0, Lorg/objectweb/asm/t;->u:I

    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 23
    iput v0, p0, Lorg/objectweb/asm/t;->u:I

    .line 25
    :cond_1
    iget-object v0, p0, Lorg/objectweb/asm/t;->X:[I

    .line 27
    iput-object v0, p0, Lorg/objectweb/asm/t;->W:[I

    .line 29
    const/4 v0, 0x0

    .line 30
    iput-object v0, p0, Lorg/objectweb/asm/t;->X:[I

    .line 32
    return-void
.end method

.method W(III)I
    .locals 2

    .prologue
    .line 1
    add-int/lit8 v0, p2, 0x3

    .line 3
    add-int/2addr v0, p3

    .line 4
    iget-object v1, p0, Lorg/objectweb/asm/t;->X:[I

    .line 6
    if-eqz v1, :cond_0

    .line 8
    array-length v1, v1

    .line 9
    if-ge v1, v0, :cond_1

    .line 11
    :cond_0
    new-array v0, v0, [I

    .line 13
    iput-object v0, p0, Lorg/objectweb/asm/t;->X:[I

    .line 15
    :cond_1
    iget-object v0, p0, Lorg/objectweb/asm/t;->X:[I

    .line 17
    const/4 v1, 0x0

    .line 18
    aput p1, v0, v1

    .line 20
    const/4 p1, 0x1

    .line 21
    aput p2, v0, p1

    .line 23
    const/4 p1, 0x2

    .line 24
    aput p3, v0, p1

    .line 26
    const/4 p1, 0x3

    .line 27
    return p1
.end method

.method public a(IZ)V
    .locals 0

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    iput p1, p0, Lorg/objectweb/asm/t;->E:I

    .line 5
    return-void

    .line 6
    :cond_0
    iput p1, p0, Lorg/objectweb/asm/t;->G:I

    .line 8
    return-void
.end method

.method public b(Ljava/lang/String;Z)Lorg/objectweb/asm/a;
    .locals 1

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    iget-object p2, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 5
    iget-object v0, p0, Lorg/objectweb/asm/t;->C:Lorg/objectweb/asm/b;

    .line 7
    invoke-static {p2, p1, v0}, Lorg/objectweb/asm/b;->j(Lorg/objectweb/asm/a0;Ljava/lang/String;Lorg/objectweb/asm/b;)Lorg/objectweb/asm/b;

    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, Lorg/objectweb/asm/t;->C:Lorg/objectweb/asm/b;

    .line 13
    return-object p1

    .line 14
    :cond_0
    iget-object p2, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 16
    iget-object v0, p0, Lorg/objectweb/asm/t;->D:Lorg/objectweb/asm/b;

    .line 18
    invoke-static {p2, p1, v0}, Lorg/objectweb/asm/b;->j(Lorg/objectweb/asm/a0;Ljava/lang/String;Lorg/objectweb/asm/b;)Lorg/objectweb/asm/b;

    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Lorg/objectweb/asm/t;->D:Lorg/objectweb/asm/b;

    .line 24
    return-object p1
.end method

.method public c()Lorg/objectweb/asm/a;
    .locals 5

    .prologue
    .line 1
    new-instance v0, Lorg/objectweb/asm/d;

    .line 3
    invoke-direct {v0}, Lorg/objectweb/asm/d;-><init>()V

    .line 6
    iput-object v0, p0, Lorg/objectweb/asm/t;->K:Lorg/objectweb/asm/d;

    .line 8
    new-instance v1, Lorg/objectweb/asm/b;

    .line 10
    iget-object v2, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x0

    .line 14
    invoke-direct {v1, v2, v3, v0, v4}, Lorg/objectweb/asm/b;-><init>(Lorg/objectweb/asm/a0;ZLorg/objectweb/asm/d;Lorg/objectweb/asm/b;)V

    .line 17
    return-object v1
.end method

.method public d(Lorg/objectweb/asm/c;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iget-object v0, p0, Lorg/objectweb/asm/t;->N:Lorg/objectweb/asm/c;

    .line 6
    iput-object v0, p1, Lorg/objectweb/asm/c;->c:Lorg/objectweb/asm/c;

    .line 8
    iput-object p1, p0, Lorg/objectweb/asm/t;->N:Lorg/objectweb/asm/c;

    .line 10
    return-void
.end method

.method public e()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public f()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public g(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 3
    iget v0, v0, Lorg/objectweb/asm/d;->b:I

    .line 5
    iput v0, p0, Lorg/objectweb/asm/t;->a0:I

    .line 7
    iget-object v0, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 9
    invoke-virtual {v0, p2, p3, p4}, Lorg/objectweb/asm/a0;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lorg/objectweb/asm/z;

    .line 12
    move-result-object p2

    .line 13
    iget-object p3, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 15
    iget v0, p2, Lorg/objectweb/asm/z;->a:I

    .line 17
    invoke-virtual {p3, p1, v0}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 20
    iget-object p3, p0, Lorg/objectweb/asm/t;->R:Lorg/objectweb/asm/r;

    .line 22
    if-eqz p3, :cond_a

    .line 24
    iget v0, p0, Lorg/objectweb/asm/t;->O:I

    .line 26
    const/4 v1, 0x4

    .line 27
    const/4 v2, 0x0

    .line 28
    if-eq v0, v1, :cond_9

    .line 30
    const/4 v1, 0x3

    .line 31
    if-ne v0, v1, :cond_0

    .line 33
    goto :goto_2

    .line 34
    :cond_0
    invoke-virtual {p4, v2}, Ljava/lang/String;->charAt(I)C

    .line 37
    move-result p2

    .line 38
    const/4 p3, -0x2

    .line 39
    const/4 p4, 0x1

    .line 40
    const/16 v0, 0x4a

    .line 42
    const/16 v1, 0x44

    .line 44
    packed-switch p1, :pswitch_data_0

    .line 47
    iget p1, p0, Lorg/objectweb/asm/t;->S:I

    .line 49
    if-eq p2, v1, :cond_1

    .line 51
    if-ne p2, v0, :cond_2

    .line 53
    :cond_1
    const/4 p3, -0x3

    .line 54
    :cond_2
    :goto_0
    add-int/2addr p1, p3

    .line 55
    goto :goto_1

    .line 56
    :pswitch_0
    iget p1, p0, Lorg/objectweb/asm/t;->S:I

    .line 58
    if-eq p2, v1, :cond_3

    .line 60
    if-ne p2, v0, :cond_4

    .line 62
    :cond_3
    move v2, p4

    .line 63
    :cond_4
    add-int/2addr p1, v2

    .line 64
    goto :goto_1

    .line 65
    :pswitch_1
    iget p1, p0, Lorg/objectweb/asm/t;->S:I

    .line 67
    if-eq p2, v1, :cond_2

    .line 69
    if-ne p2, v0, :cond_5

    .line 71
    goto :goto_0

    .line 72
    :cond_5
    const/4 p3, -0x1

    .line 73
    goto :goto_0

    .line 74
    :pswitch_2
    iget p1, p0, Lorg/objectweb/asm/t;->S:I

    .line 76
    if-eq p2, v1, :cond_6

    .line 78
    if-ne p2, v0, :cond_7

    .line 80
    :cond_6
    const/4 p4, 0x2

    .line 81
    :cond_7
    add-int/2addr p1, p4

    .line 82
    :goto_1
    iget p2, p0, Lorg/objectweb/asm/t;->T:I

    .line 84
    if-le p1, p2, :cond_8

    .line 86
    iput p1, p0, Lorg/objectweb/asm/t;->T:I

    .line 88
    :cond_8
    iput p1, p0, Lorg/objectweb/asm/t;->S:I

    .line 90
    return-void

    .line 91
    :cond_9
    :goto_2
    iget-object p3, p3, Lorg/objectweb/asm/r;->k:Lorg/objectweb/asm/o;

    .line 93
    iget-object p4, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 95
    invoke-virtual {p3, p1, v2, p2, p4}, Lorg/objectweb/asm/o;->d(IILorg/objectweb/asm/z;Lorg/objectweb/asm/a0;)V

    .line 98
    :cond_a
    return-void

    .line 44
    :pswitch_data_0
    .packed-switch 0xb2
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public h(II[Ljava/lang/Object;I[Ljava/lang/Object;)V
    .locals 11

    .prologue
    .line 1
    iget v1, p0, Lorg/objectweb/asm/t;->O:I

    .line 3
    const/4 v3, 0x4

    .line 4
    if-ne v1, v3, :cond_0

    .line 6
    goto/16 :goto_3

    .line 8
    :cond_0
    const/4 v6, 0x1

    .line 9
    const/4 v4, -0x1

    .line 10
    const/4 v7, 0x2

    .line 11
    const/4 v5, 0x3

    .line 12
    const/4 v8, 0x0

    .line 13
    if-ne v1, v5, :cond_3

    .line 15
    iget-object v1, p0, Lorg/objectweb/asm/t;->R:Lorg/objectweb/asm/r;

    .line 17
    iget-object v3, v1, Lorg/objectweb/asm/r;->k:Lorg/objectweb/asm/o;

    .line 19
    if-nez v3, :cond_1

    .line 21
    new-instance v0, Lorg/objectweb/asm/k;

    .line 23
    invoke-direct {v0, v1}, Lorg/objectweb/asm/o;-><init>(Lorg/objectweb/asm/r;)V

    .line 26
    iput-object v0, v1, Lorg/objectweb/asm/r;->k:Lorg/objectweb/asm/o;

    .line 28
    iget-object v1, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 30
    iget v3, p0, Lorg/objectweb/asm/t;->e:I

    .line 32
    iget-object v4, p0, Lorg/objectweb/asm/t;->i:Ljava/lang/String;

    .line 34
    invoke-virtual {v0, v1, v3, v4, p2}, Lorg/objectweb/asm/o;->u(Lorg/objectweb/asm/a0;ILjava/lang/String;I)V

    .line 37
    iget-object v0, p0, Lorg/objectweb/asm/t;->R:Lorg/objectweb/asm/r;

    .line 39
    iget-object v0, v0, Lorg/objectweb/asm/r;->k:Lorg/objectweb/asm/o;

    .line 41
    invoke-virtual {v0, p0}, Lorg/objectweb/asm/o;->a(Lorg/objectweb/asm/t;)V

    .line 44
    move v1, p4

    .line 45
    goto/16 :goto_a

    .line 47
    :cond_1
    if-ne p1, v4, :cond_2

    .line 49
    iget-object v1, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 51
    move v2, p2

    .line 52
    move v4, p4

    .line 53
    move-object/from16 v5, p5

    .line 55
    move-object v0, v3

    .line 56
    move-object v3, p3

    .line 57
    invoke-virtual/range {v0 .. v5}, Lorg/objectweb/asm/o;->t(Lorg/objectweb/asm/a0;I[Ljava/lang/Object;I[Ljava/lang/Object;)V

    .line 60
    move v1, v4

    .line 61
    goto :goto_0

    .line 62
    :cond_2
    move v1, p4

    .line 63
    :goto_0
    iget-object v0, p0, Lorg/objectweb/asm/t;->R:Lorg/objectweb/asm/r;

    .line 65
    iget-object v0, v0, Lorg/objectweb/asm/r;->k:Lorg/objectweb/asm/o;

    .line 67
    invoke-virtual {v0, p0}, Lorg/objectweb/asm/o;->a(Lorg/objectweb/asm/t;)V

    .line 70
    goto/16 :goto_a

    .line 72
    :cond_3
    move v1, p4

    .line 73
    if-ne p1, v4, :cond_7

    .line 75
    iget-object v0, p0, Lorg/objectweb/asm/t;->W:[I

    .line 77
    if-nez v0, :cond_4

    .line 79
    iget-object v0, p0, Lorg/objectweb/asm/t;->i:Ljava/lang/String;

    .line 81
    invoke-static {v0}, Lorg/objectweb/asm/b0;->g(Ljava/lang/String;)I

    .line 84
    move-result v0

    .line 85
    shr-int/2addr v0, v7

    .line 86
    new-instance v3, Lorg/objectweb/asm/o;

    .line 88
    new-instance v4, Lorg/objectweb/asm/r;

    .line 90
    invoke-direct {v4}, Lorg/objectweb/asm/r;-><init>()V

    .line 93
    invoke-direct {v3, v4}, Lorg/objectweb/asm/o;-><init>(Lorg/objectweb/asm/r;)V

    .line 96
    iget-object v4, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 98
    iget v9, p0, Lorg/objectweb/asm/t;->e:I

    .line 100
    iget-object v10, p0, Lorg/objectweb/asm/t;->i:Ljava/lang/String;

    .line 102
    invoke-virtual {v3, v4, v9, v10, v0}, Lorg/objectweb/asm/o;->u(Lorg/objectweb/asm/a0;ILjava/lang/String;I)V

    .line 105
    invoke-virtual {v3, p0}, Lorg/objectweb/asm/o;->a(Lorg/objectweb/asm/t;)V

    .line 108
    :cond_4
    iput p2, p0, Lorg/objectweb/asm/t;->U:I

    .line 110
    iget-object v0, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 112
    iget v0, v0, Lorg/objectweb/asm/d;->b:I

    .line 114
    invoke-virtual {p0, v0, p2, p4}, Lorg/objectweb/asm/t;->W(III)I

    .line 117
    move v0, v8

    .line 118
    :goto_1
    if-ge v0, p2, :cond_5

    .line 120
    iget-object v3, p0, Lorg/objectweb/asm/t;->X:[I

    .line 122
    add-int/lit8 v4, v5, 0x1

    .line 124
    iget-object v9, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 126
    aget-object v10, p3, v0

    .line 128
    invoke-static {v9, v10}, Lorg/objectweb/asm/o;->e(Lorg/objectweb/asm/a0;Ljava/lang/Object;)I

    .line 131
    move-result v9

    .line 132
    aput v9, v3, v5

    .line 134
    add-int/lit8 v0, v0, 0x1

    .line 136
    move v5, v4

    .line 137
    goto :goto_1

    .line 138
    :cond_5
    move v0, v8

    .line 139
    :goto_2
    if-ge v0, v1, :cond_6

    .line 141
    iget-object v2, p0, Lorg/objectweb/asm/t;->X:[I

    .line 143
    add-int/lit8 v3, v5, 0x1

    .line 145
    iget-object v4, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 147
    aget-object v9, p5, v0

    .line 149
    invoke-static {v4, v9}, Lorg/objectweb/asm/o;->e(Lorg/objectweb/asm/a0;Ljava/lang/Object;)I

    .line 152
    move-result v4

    .line 153
    aput v4, v2, v5

    .line 155
    add-int/lit8 v0, v0, 0x1

    .line 157
    move v5, v3

    .line 158
    goto :goto_2

    .line 159
    :cond_6
    invoke-virtual {p0}, Lorg/objectweb/asm/t;->V()V

    .line 162
    goto/16 :goto_a

    .line 164
    :cond_7
    iget-object v4, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 166
    invoke-virtual {v4}, Lorg/objectweb/asm/a0;->R()I

    .line 169
    move-result v4

    .line 170
    const/16 v9, 0x32

    .line 172
    if-lt v4, v9, :cond_18

    .line 174
    iget-object v4, p0, Lorg/objectweb/asm/t;->v:Lorg/objectweb/asm/d;

    .line 176
    if-nez v4, :cond_8

    .line 178
    new-instance v4, Lorg/objectweb/asm/d;

    .line 180
    invoke-direct {v4}, Lorg/objectweb/asm/d;-><init>()V

    .line 183
    iput-object v4, p0, Lorg/objectweb/asm/t;->v:Lorg/objectweb/asm/d;

    .line 185
    iget-object v4, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 187
    iget v4, v4, Lorg/objectweb/asm/d;->b:I

    .line 189
    goto :goto_4

    .line 190
    :cond_8
    iget-object v4, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 192
    iget v4, v4, Lorg/objectweb/asm/d;->b:I

    .line 194
    iget v9, p0, Lorg/objectweb/asm/t;->V:I

    .line 196
    sub-int/2addr v4, v9

    .line 197
    sub-int/2addr v4, v6

    .line 198
    if-gez v4, :cond_a

    .line 200
    if-ne p1, v5, :cond_9

    .line 202
    :goto_3
    return-void

    .line 203
    :cond_9
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 205
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 208
    throw v0

    .line 209
    :cond_a
    :goto_4
    if-eqz p1, :cond_11

    .line 211
    if-eq p1, v6, :cond_10

    .line 213
    const/16 v9, 0xfb

    .line 215
    if-eq p1, v7, :cond_f

    .line 217
    const/16 v2, 0x40

    .line 219
    if-eq p1, v5, :cond_d

    .line 221
    if-ne p1, v3, :cond_c

    .line 223
    if-ge v4, v2, :cond_b

    .line 225
    iget-object v0, p0, Lorg/objectweb/asm/t;->v:Lorg/objectweb/asm/d;

    .line 227
    add-int/2addr v4, v2

    .line 228
    invoke-virtual {v0, v4}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 231
    goto :goto_5

    .line 232
    :cond_b
    iget-object v0, p0, Lorg/objectweb/asm/t;->v:Lorg/objectweb/asm/d;

    .line 234
    const/16 v2, 0xf7

    .line 236
    invoke-virtual {v0, v2}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 239
    move-result-object v0

    .line 240
    invoke-virtual {v0, v4}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 243
    :goto_5
    aget-object v0, p5, v8

    .line 245
    invoke-direct {p0, v0}, Lorg/objectweb/asm/t;->R(Ljava/lang/Object;)V

    .line 248
    goto/16 :goto_9

    .line 250
    :cond_c
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 252
    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 255
    throw v0

    .line 256
    :cond_d
    if-ge v4, v2, :cond_e

    .line 258
    iget-object v0, p0, Lorg/objectweb/asm/t;->v:Lorg/objectweb/asm/d;

    .line 260
    invoke-virtual {v0, v4}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 263
    goto :goto_9

    .line 264
    :cond_e
    iget-object v0, p0, Lorg/objectweb/asm/t;->v:Lorg/objectweb/asm/d;

    .line 266
    invoke-virtual {v0, v9}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 269
    move-result-object v0

    .line 270
    invoke-virtual {v0, v4}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 273
    goto :goto_9

    .line 274
    :cond_f
    iget v0, p0, Lorg/objectweb/asm/t;->U:I

    .line 276
    sub-int/2addr v0, p2

    .line 277
    iput v0, p0, Lorg/objectweb/asm/t;->U:I

    .line 279
    iget-object v0, p0, Lorg/objectweb/asm/t;->v:Lorg/objectweb/asm/d;

    .line 281
    sub-int/2addr v9, p2

    .line 282
    invoke-virtual {v0, v9}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 285
    move-result-object v0

    .line 286
    invoke-virtual {v0, v4}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 289
    goto :goto_9

    .line 290
    :cond_10
    iget v0, p0, Lorg/objectweb/asm/t;->U:I

    .line 292
    add-int/2addr v0, p2

    .line 293
    iput v0, p0, Lorg/objectweb/asm/t;->U:I

    .line 295
    iget-object v0, p0, Lorg/objectweb/asm/t;->v:Lorg/objectweb/asm/d;

    .line 297
    add-int/lit16 v3, p2, 0xfb

    .line 299
    invoke-virtual {v0, v3}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 302
    move-result-object v0

    .line 303
    invoke-virtual {v0, v4}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 306
    move v0, v8

    .line 307
    :goto_6
    if-ge v0, p2, :cond_13

    .line 309
    aget-object v3, p3, v0

    .line 311
    invoke-direct {p0, v3}, Lorg/objectweb/asm/t;->R(Ljava/lang/Object;)V

    .line 314
    add-int/lit8 v0, v0, 0x1

    .line 316
    goto :goto_6

    .line 317
    :cond_11
    iput p2, p0, Lorg/objectweb/asm/t;->U:I

    .line 319
    iget-object v0, p0, Lorg/objectweb/asm/t;->v:Lorg/objectweb/asm/d;

    .line 321
    const/16 v3, 0xff

    .line 323
    invoke-virtual {v0, v3}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 326
    move-result-object v0

    .line 327
    invoke-virtual {v0, v4}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 330
    move-result-object v0

    .line 331
    invoke-virtual {v0, p2}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 334
    move v0, v8

    .line 335
    :goto_7
    if-ge v0, p2, :cond_12

    .line 337
    aget-object v3, p3, v0

    .line 339
    invoke-direct {p0, v3}, Lorg/objectweb/asm/t;->R(Ljava/lang/Object;)V

    .line 342
    add-int/lit8 v0, v0, 0x1

    .line 344
    goto :goto_7

    .line 345
    :cond_12
    iget-object v0, p0, Lorg/objectweb/asm/t;->v:Lorg/objectweb/asm/d;

    .line 347
    invoke-virtual {v0, p4}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 350
    move v0, v8

    .line 351
    :goto_8
    if-ge v0, v1, :cond_13

    .line 353
    aget-object v2, p5, v0

    .line 355
    invoke-direct {p0, v2}, Lorg/objectweb/asm/t;->R(Ljava/lang/Object;)V

    .line 358
    add-int/lit8 v0, v0, 0x1

    .line 360
    goto :goto_8

    .line 361
    :cond_13
    :goto_9
    iget-object v0, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 363
    iget v0, v0, Lorg/objectweb/asm/d;->b:I

    .line 365
    iput v0, p0, Lorg/objectweb/asm/t;->V:I

    .line 367
    iget v0, p0, Lorg/objectweb/asm/t;->u:I

    .line 369
    add-int/2addr v0, v6

    .line 370
    iput v0, p0, Lorg/objectweb/asm/t;->u:I

    .line 372
    :goto_a
    iget v0, p0, Lorg/objectweb/asm/t;->O:I

    .line 374
    if-ne v0, v7, :cond_17

    .line 376
    iput v1, p0, Lorg/objectweb/asm/t;->S:I

    .line 378
    :goto_b
    if-ge v8, v1, :cond_16

    .line 380
    aget-object v0, p5, v8

    .line 382
    sget-object v2, Lorg/objectweb/asm/w;->D0:Ljava/lang/Integer;

    .line 384
    if-eq v0, v2, :cond_14

    .line 386
    sget-object v2, Lorg/objectweb/asm/w;->C0:Ljava/lang/Integer;

    .line 388
    if-ne v0, v2, :cond_15

    .line 390
    :cond_14
    iget v0, p0, Lorg/objectweb/asm/t;->S:I

    .line 392
    add-int/2addr v0, v6

    .line 393
    iput v0, p0, Lorg/objectweb/asm/t;->S:I

    .line 395
    :cond_15
    add-int/lit8 v8, v8, 0x1

    .line 397
    goto :goto_b

    .line 398
    :cond_16
    iget v0, p0, Lorg/objectweb/asm/t;->S:I

    .line 400
    iget v2, p0, Lorg/objectweb/asm/t;->T:I

    .line 402
    if-le v0, v2, :cond_17

    .line 404
    iput v0, p0, Lorg/objectweb/asm/t;->T:I

    .line 406
    :cond_17
    iget v0, p0, Lorg/objectweb/asm/t;->j:I

    .line 408
    invoke-static {v0, p4}, Ljava/lang/Math;->max(II)I

    .line 411
    move-result v0

    .line 412
    iput v0, p0, Lorg/objectweb/asm/t;->j:I

    .line 414
    iget v0, p0, Lorg/objectweb/asm/t;->k:I

    .line 416
    iget v1, p0, Lorg/objectweb/asm/t;->U:I

    .line 418
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 421
    move-result v0

    .line 422
    iput v0, p0, Lorg/objectweb/asm/t;->k:I

    .line 424
    return-void

    .line 425
    :cond_18
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 427
    const-string v1, "Class versions V1_5 or less must use F_NEW frames."

    .line 429
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 432
    throw v0
.end method

.method public i(II)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 3
    iget v1, v0, Lorg/objectweb/asm/d;->b:I

    .line 5
    iput v1, p0, Lorg/objectweb/asm/t;->a0:I

    .line 7
    const/16 v1, 0xff

    .line 9
    const/16 v2, 0x84

    .line 11
    if-gt p1, v1, :cond_1

    .line 13
    const/16 v1, 0x7f

    .line 15
    if-gt p2, v1, :cond_1

    .line 17
    const/16 v1, -0x80

    .line 19
    if-ge p2, v1, :cond_0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {v0, v2}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0, p1, p2}, Lorg/objectweb/asm/d;->c(II)Lorg/objectweb/asm/d;

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    :goto_0
    const/16 v1, 0xc4

    .line 32
    invoke-virtual {v0, v1}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0, v2, p1}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 39
    invoke-virtual {v0, p2}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 42
    :goto_1
    iget-object p2, p0, Lorg/objectweb/asm/t;->R:Lorg/objectweb/asm/r;

    .line 44
    if-eqz p2, :cond_3

    .line 46
    iget v0, p0, Lorg/objectweb/asm/t;->O:I

    .line 48
    const/4 v1, 0x4

    .line 49
    if-eq v0, v1, :cond_2

    .line 51
    const/4 v1, 0x3

    .line 52
    if-ne v0, v1, :cond_3

    .line 54
    :cond_2
    iget-object p2, p2, Lorg/objectweb/asm/r;->k:Lorg/objectweb/asm/o;

    .line 56
    const/4 v0, 0x0

    .line 57
    invoke-virtual {p2, v2, p1, v0, v0}, Lorg/objectweb/asm/o;->d(IILorg/objectweb/asm/z;Lorg/objectweb/asm/a0;)V

    .line 60
    :cond_3
    iget p2, p0, Lorg/objectweb/asm/t;->O:I

    .line 62
    if-eqz p2, :cond_4

    .line 64
    add-int/lit8 p1, p1, 0x1

    .line 66
    iget p2, p0, Lorg/objectweb/asm/t;->k:I

    .line 68
    if-le p1, p2, :cond_4

    .line 70
    iput p1, p0, Lorg/objectweb/asm/t;->k:I

    .line 72
    :cond_4
    return-void
.end method

.method public j(I)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 3
    iget v1, v0, Lorg/objectweb/asm/d;->b:I

    .line 5
    iput v1, p0, Lorg/objectweb/asm/t;->a0:I

    .line 7
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 10
    iget-object v0, p0, Lorg/objectweb/asm/t;->R:Lorg/objectweb/asm/r;

    .line 12
    if-eqz v0, :cond_5

    .line 14
    iget v1, p0, Lorg/objectweb/asm/t;->O:I

    .line 16
    const/4 v2, 0x4

    .line 17
    if-eq v1, v2, :cond_2

    .line 19
    const/4 v2, 0x3

    .line 20
    if-ne v1, v2, :cond_0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget v0, p0, Lorg/objectweb/asm/t;->S:I

    .line 25
    sget-object v1, Lorg/objectweb/asm/t;->j0:[I

    .line 27
    aget v1, v1, p1

    .line 29
    add-int/2addr v0, v1

    .line 30
    iget v1, p0, Lorg/objectweb/asm/t;->T:I

    .line 32
    if-le v0, v1, :cond_1

    .line 34
    iput v0, p0, Lorg/objectweb/asm/t;->T:I

    .line 36
    :cond_1
    iput v0, p0, Lorg/objectweb/asm/t;->S:I

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    :goto_0
    iget-object v0, v0, Lorg/objectweb/asm/r;->k:Lorg/objectweb/asm/o;

    .line 41
    const/4 v1, 0x0

    .line 42
    const/4 v2, 0x0

    .line 43
    invoke-virtual {v0, p1, v1, v2, v2}, Lorg/objectweb/asm/o;->d(IILorg/objectweb/asm/z;Lorg/objectweb/asm/a0;)V

    .line 46
    :goto_1
    const/16 v0, 0xac

    .line 48
    if-lt p1, v0, :cond_3

    .line 50
    const/16 v0, 0xb1

    .line 52
    if-le p1, v0, :cond_4

    .line 54
    :cond_3
    const/16 v0, 0xbf

    .line 56
    if-ne p1, v0, :cond_5

    .line 58
    :cond_4
    invoke-direct {p0}, Lorg/objectweb/asm/t;->M()V

    .line 61
    :cond_5
    return-void
.end method

.method public k(ILorg/objectweb/asm/c0;Ljava/lang/String;Z)Lorg/objectweb/asm/a;
    .locals 1

    .prologue
    .line 1
    const v0, -0xffff01

    .line 4
    if-eqz p4, :cond_0

    .line 6
    iget-object p4, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 8
    and-int/2addr p1, v0

    .line 9
    iget v0, p0, Lorg/objectweb/asm/t;->a0:I

    .line 11
    shl-int/lit8 v0, v0, 0x8

    .line 13
    or-int/2addr p1, v0

    .line 14
    iget-object v0, p0, Lorg/objectweb/asm/t;->w:Lorg/objectweb/asm/b;

    .line 16
    invoke-static {p4, p1, p2, p3, v0}, Lorg/objectweb/asm/b;->i(Lorg/objectweb/asm/a0;ILorg/objectweb/asm/c0;Ljava/lang/String;Lorg/objectweb/asm/b;)Lorg/objectweb/asm/b;

    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Lorg/objectweb/asm/t;->w:Lorg/objectweb/asm/b;

    .line 22
    return-object p1

    .line 23
    :cond_0
    iget-object p4, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 25
    and-int/2addr p1, v0

    .line 26
    iget v0, p0, Lorg/objectweb/asm/t;->a0:I

    .line 28
    shl-int/lit8 v0, v0, 0x8

    .line 30
    or-int/2addr p1, v0

    .line 31
    iget-object v0, p0, Lorg/objectweb/asm/t;->x:Lorg/objectweb/asm/b;

    .line 33
    invoke-static {p4, p1, p2, p3, v0}, Lorg/objectweb/asm/b;->i(Lorg/objectweb/asm/a0;ILorg/objectweb/asm/c0;Ljava/lang/String;Lorg/objectweb/asm/b;)Lorg/objectweb/asm/b;

    .line 36
    move-result-object p1

    .line 37
    iput-object p1, p0, Lorg/objectweb/asm/t;->x:Lorg/objectweb/asm/b;

    .line 39
    return-object p1
.end method

.method public l(II)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 3
    iget v1, v0, Lorg/objectweb/asm/d;->b:I

    .line 5
    iput v1, p0, Lorg/objectweb/asm/t;->a0:I

    .line 7
    const/16 v1, 0x11

    .line 9
    if-ne p1, v1, :cond_0

    .line 11
    invoke-virtual {v0, p1, p2}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {v0, p1, p2}, Lorg/objectweb/asm/d;->c(II)Lorg/objectweb/asm/d;

    .line 18
    :goto_0
    iget-object v0, p0, Lorg/objectweb/asm/t;->R:Lorg/objectweb/asm/r;

    .line 20
    if-eqz v0, :cond_4

    .line 22
    iget v1, p0, Lorg/objectweb/asm/t;->O:I

    .line 24
    const/4 v2, 0x4

    .line 25
    if-eq v1, v2, :cond_3

    .line 27
    const/4 v2, 0x3

    .line 28
    if-ne v1, v2, :cond_1

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    const/16 p2, 0xbc

    .line 33
    if-eq p1, p2, :cond_4

    .line 35
    iget p1, p0, Lorg/objectweb/asm/t;->S:I

    .line 37
    add-int/lit8 p1, p1, 0x1

    .line 39
    iget p2, p0, Lorg/objectweb/asm/t;->T:I

    .line 41
    if-le p1, p2, :cond_2

    .line 43
    iput p1, p0, Lorg/objectweb/asm/t;->T:I

    .line 45
    :cond_2
    iput p1, p0, Lorg/objectweb/asm/t;->S:I

    .line 47
    return-void

    .line 48
    :cond_3
    :goto_1
    iget-object v0, v0, Lorg/objectweb/asm/r;->k:Lorg/objectweb/asm/o;

    .line 50
    const/4 v1, 0x0

    .line 51
    invoke-virtual {v0, p1, p2, v1, v1}, Lorg/objectweb/asm/o;->d(IILorg/objectweb/asm/z;Lorg/objectweb/asm/a0;)V

    .line 54
    :cond_4
    return-void
.end method

.method public varargs m(Ljava/lang/String;Ljava/lang/String;Lorg/objectweb/asm/p;[Ljava/lang/Object;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 3
    iget v0, v0, Lorg/objectweb/asm/d;->b:I

    .line 5
    iput v0, p0, Lorg/objectweb/asm/t;->a0:I

    .line 7
    iget-object v0, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 9
    invoke-virtual {v0, p1, p2, p3, p4}, Lorg/objectweb/asm/a0;->o(Ljava/lang/String;Ljava/lang/String;Lorg/objectweb/asm/p;[Ljava/lang/Object;)Lorg/objectweb/asm/z;

    .line 12
    move-result-object p1

    .line 13
    iget-object p2, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 15
    iget p3, p1, Lorg/objectweb/asm/z;->a:I

    .line 17
    const/16 p4, 0xba

    .line 19
    invoke-virtual {p2, p4, p3}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 22
    iget-object p2, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 24
    const/4 p3, 0x0

    .line 25
    invoke-virtual {p2, p3}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 28
    iget-object p2, p0, Lorg/objectweb/asm/t;->R:Lorg/objectweb/asm/r;

    .line 30
    if-eqz p2, :cond_3

    .line 32
    iget v0, p0, Lorg/objectweb/asm/t;->O:I

    .line 34
    const/4 v1, 0x4

    .line 35
    if-eq v0, v1, :cond_2

    .line 37
    const/4 v1, 0x3

    .line 38
    if-ne v0, v1, :cond_0

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-virtual {p1}, Lorg/objectweb/asm/z;->a()I

    .line 44
    move-result p1

    .line 45
    and-int/lit8 p2, p1, 0x3

    .line 47
    shr-int/lit8 p1, p1, 0x2

    .line 49
    sub-int/2addr p2, p1

    .line 50
    add-int/lit8 p2, p2, 0x1

    .line 52
    iget p1, p0, Lorg/objectweb/asm/t;->S:I

    .line 54
    add-int/2addr p1, p2

    .line 55
    iget p2, p0, Lorg/objectweb/asm/t;->T:I

    .line 57
    if-le p1, p2, :cond_1

    .line 59
    iput p1, p0, Lorg/objectweb/asm/t;->T:I

    .line 61
    :cond_1
    iput p1, p0, Lorg/objectweb/asm/t;->S:I

    .line 63
    return-void

    .line 64
    :cond_2
    :goto_0
    iget-object p2, p2, Lorg/objectweb/asm/r;->k:Lorg/objectweb/asm/o;

    .line 66
    iget-object v0, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 68
    invoke-virtual {p2, p4, p3, p1, v0}, Lorg/objectweb/asm/o;->d(IILorg/objectweb/asm/z;Lorg/objectweb/asm/a0;)V

    .line 71
    :cond_3
    return-void
.end method

.method public n(ILorg/objectweb/asm/r;)V
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 3
    iget v1, v0, Lorg/objectweb/asm/d;->b:I

    .line 5
    iput v1, p0, Lorg/objectweb/asm/t;->a0:I

    .line 7
    const/16 v2, 0xc8

    .line 9
    if-lt p1, v2, :cond_0

    .line 11
    add-int/lit8 v3, p1, -0x21

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v3, p1

    .line 15
    :goto_0
    iget-short v4, p2, Lorg/objectweb/asm/r;->b:S

    .line 17
    const/4 v5, 0x4

    .line 18
    and-int/2addr v4, v5

    .line 19
    const/4 v6, 0x1

    .line 20
    const/16 v7, 0xa8

    .line 22
    const/16 v8, 0xa7

    .line 24
    const/4 v9, 0x0

    .line 25
    if-eqz v4, :cond_4

    .line 27
    iget v4, p2, Lorg/objectweb/asm/r;->e:I

    .line 29
    sub-int/2addr v4, v1

    .line 30
    const/16 v1, -0x8000

    .line 32
    if-ge v4, v1, :cond_4

    .line 34
    if-ne v3, v8, :cond_1

    .line 36
    invoke-virtual {v0, v2}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    if-ne v3, v7, :cond_2

    .line 42
    const/16 p1, 0xc9

    .line 44
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 47
    :goto_1
    move p1, v9

    .line 48
    goto :goto_3

    .line 49
    :cond_2
    const/16 p1, 0xc6

    .line 51
    if-lt v3, p1, :cond_3

    .line 53
    xor-int/lit8 p1, v3, 0x1

    .line 55
    goto :goto_2

    .line 56
    :cond_3
    add-int/lit8 p1, v3, 0x1

    .line 58
    xor-int/2addr p1, v6

    .line 59
    sub-int/2addr p1, v6

    .line 60
    :goto_2
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 63
    iget-object p1, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 65
    const/16 v0, 0x8

    .line 67
    invoke-virtual {p1, v0}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 70
    iget-object p1, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 72
    const/16 v0, 0xdc

    .line 74
    invoke-virtual {p1, v0}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 77
    iput-boolean v6, p0, Lorg/objectweb/asm/t;->Z:Z

    .line 79
    move p1, v6

    .line 80
    :goto_3
    iget-object v0, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 82
    iget v1, v0, Lorg/objectweb/asm/d;->b:I

    .line 84
    sub-int/2addr v1, v6

    .line 85
    invoke-virtual {p2, v0, v1, v6}, Lorg/objectweb/asm/r;->i(Lorg/objectweb/asm/d;IZ)V

    .line 88
    goto :goto_5

    .line 89
    :cond_4
    if-eq v3, p1, :cond_5

    .line 91
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 94
    iget-object p1, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 96
    iget v0, p1, Lorg/objectweb/asm/d;->b:I

    .line 98
    sub-int/2addr v0, v6

    .line 99
    invoke-virtual {p2, p1, v0, v6}, Lorg/objectweb/asm/r;->i(Lorg/objectweb/asm/d;IZ)V

    .line 102
    goto :goto_4

    .line 103
    :cond_5
    invoke-virtual {v0, v3}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 106
    iget-object p1, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 108
    iget v0, p1, Lorg/objectweb/asm/d;->b:I

    .line 110
    sub-int/2addr v0, v6

    .line 111
    invoke-virtual {p2, p1, v0, v9}, Lorg/objectweb/asm/r;->i(Lorg/objectweb/asm/d;IZ)V

    .line 114
    :goto_4
    move p1, v9

    .line 115
    :goto_5
    iget-object v0, p0, Lorg/objectweb/asm/t;->R:Lorg/objectweb/asm/r;

    .line 117
    if-eqz v0, :cond_e

    .line 119
    iget v1, p0, Lorg/objectweb/asm/t;->O:I

    .line 121
    const/4 v2, 0x2

    .line 122
    const/4 v4, 0x0

    .line 123
    if-ne v1, v5, :cond_6

    .line 125
    iget-object v0, v0, Lorg/objectweb/asm/r;->k:Lorg/objectweb/asm/o;

    .line 127
    invoke-virtual {v0, v3, v9, v4, v4}, Lorg/objectweb/asm/o;->d(IILorg/objectweb/asm/z;Lorg/objectweb/asm/a0;)V

    .line 130
    invoke-virtual {p2}, Lorg/objectweb/asm/r;->e()Lorg/objectweb/asm/r;

    .line 133
    move-result-object v0

    .line 134
    iget-short v1, v0, Lorg/objectweb/asm/r;->b:S

    .line 136
    or-int/2addr v1, v2

    .line 137
    int-to-short v1, v1

    .line 138
    iput-short v1, v0, Lorg/objectweb/asm/r;->b:S

    .line 140
    invoke-direct {p0, v9, p2}, Lorg/objectweb/asm/t;->G(ILorg/objectweb/asm/r;)V

    .line 143
    if-eq v3, v8, :cond_b

    .line 145
    new-instance v4, Lorg/objectweb/asm/r;

    .line 147
    invoke-direct {v4}, Lorg/objectweb/asm/r;-><init>()V

    .line 150
    goto :goto_6

    .line 151
    :cond_6
    const/4 v5, 0x3

    .line 152
    if-ne v1, v5, :cond_7

    .line 154
    iget-object p2, v0, Lorg/objectweb/asm/r;->k:Lorg/objectweb/asm/o;

    .line 156
    invoke-virtual {p2, v3, v9, v4, v4}, Lorg/objectweb/asm/o;->d(IILorg/objectweb/asm/z;Lorg/objectweb/asm/a0;)V

    .line 159
    goto :goto_6

    .line 160
    :cond_7
    if-ne v1, v2, :cond_8

    .line 162
    iget p2, p0, Lorg/objectweb/asm/t;->S:I

    .line 164
    sget-object v0, Lorg/objectweb/asm/t;->j0:[I

    .line 166
    aget v0, v0, v3

    .line 168
    add-int/2addr p2, v0

    .line 169
    iput p2, p0, Lorg/objectweb/asm/t;->S:I

    .line 171
    goto :goto_6

    .line 172
    :cond_8
    if-ne v3, v7, :cond_a

    .line 174
    iget-short v1, p2, Lorg/objectweb/asm/r;->b:S

    .line 176
    and-int/lit8 v4, v1, 0x20

    .line 178
    if-nez v4, :cond_9

    .line 180
    or-int/lit8 v1, v1, 0x20

    .line 182
    int-to-short v1, v1

    .line 183
    iput-short v1, p2, Lorg/objectweb/asm/r;->b:S

    .line 185
    iput-boolean v6, p0, Lorg/objectweb/asm/t;->Y:Z

    .line 187
    :cond_9
    iget-short v1, v0, Lorg/objectweb/asm/r;->b:S

    .line 189
    or-int/lit8 v1, v1, 0x10

    .line 191
    int-to-short v1, v1

    .line 192
    iput-short v1, v0, Lorg/objectweb/asm/r;->b:S

    .line 194
    iget v0, p0, Lorg/objectweb/asm/t;->S:I

    .line 196
    add-int/2addr v0, v6

    .line 197
    invoke-direct {p0, v0, p2}, Lorg/objectweb/asm/t;->G(ILorg/objectweb/asm/r;)V

    .line 200
    new-instance v4, Lorg/objectweb/asm/r;

    .line 202
    invoke-direct {v4}, Lorg/objectweb/asm/r;-><init>()V

    .line 205
    goto :goto_6

    .line 206
    :cond_a
    iget v0, p0, Lorg/objectweb/asm/t;->S:I

    .line 208
    sget-object v1, Lorg/objectweb/asm/t;->j0:[I

    .line 210
    aget v1, v1, v3

    .line 212
    add-int/2addr v0, v1

    .line 213
    iput v0, p0, Lorg/objectweb/asm/t;->S:I

    .line 215
    invoke-direct {p0, v0, p2}, Lorg/objectweb/asm/t;->G(ILorg/objectweb/asm/r;)V

    .line 218
    :cond_b
    :goto_6
    if-eqz v4, :cond_d

    .line 220
    if-eqz p1, :cond_c

    .line 222
    iget-short p1, v4, Lorg/objectweb/asm/r;->b:S

    .line 224
    or-int/2addr p1, v2

    .line 225
    int-to-short p1, p1

    .line 226
    iput-short p1, v4, Lorg/objectweb/asm/r;->b:S

    .line 228
    :cond_c
    invoke-virtual {p0, v4}, Lorg/objectweb/asm/t;->o(Lorg/objectweb/asm/r;)V

    .line 231
    :cond_d
    if-ne v3, v8, :cond_e

    .line 233
    invoke-direct {p0}, Lorg/objectweb/asm/t;->M()V

    .line 236
    :cond_e
    return-void
.end method

.method public o(Lorg/objectweb/asm/r;)V
    .locals 6

    .prologue
    .line 1
    iget-boolean v0, p0, Lorg/objectweb/asm/t;->Z:Z

    .line 3
    iget-object v1, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 5
    iget-object v2, v1, Lorg/objectweb/asm/d;->a:[B

    .line 7
    iget v1, v1, Lorg/objectweb/asm/d;->b:I

    .line 9
    invoke-virtual {p1, v2, v1}, Lorg/objectweb/asm/r;->j([BI)Z

    .line 12
    move-result v1

    .line 13
    or-int/2addr v0, v1

    .line 14
    iput-boolean v0, p0, Lorg/objectweb/asm/t;->Z:Z

    .line 16
    iget-short v0, p1, Lorg/objectweb/asm/r;->b:S

    .line 18
    and-int/lit8 v1, v0, 0x1

    .line 20
    if-eqz v1, :cond_0

    .line 22
    goto/16 :goto_0

    .line 24
    :cond_0
    iget v1, p0, Lorg/objectweb/asm/t;->O:I

    .line 26
    const/4 v2, 0x4

    .line 27
    const/4 v3, 0x0

    .line 28
    const/4 v4, 0x2

    .line 29
    if-ne v1, v2, :cond_5

    .line 31
    iget-object v1, p0, Lorg/objectweb/asm/t;->R:Lorg/objectweb/asm/r;

    .line 33
    if-eqz v1, :cond_2

    .line 35
    iget v2, p1, Lorg/objectweb/asm/r;->e:I

    .line 37
    iget v5, v1, Lorg/objectweb/asm/r;->e:I

    .line 39
    if-ne v2, v5, :cond_1

    .line 41
    iget-short v2, v1, Lorg/objectweb/asm/r;->b:S

    .line 43
    and-int/2addr v0, v4

    .line 44
    or-int/2addr v0, v2

    .line 45
    int-to-short v0, v0

    .line 46
    iput-short v0, v1, Lorg/objectweb/asm/r;->b:S

    .line 48
    iget-object v0, v1, Lorg/objectweb/asm/r;->k:Lorg/objectweb/asm/o;

    .line 50
    iput-object v0, p1, Lorg/objectweb/asm/r;->k:Lorg/objectweb/asm/o;

    .line 52
    return-void

    .line 53
    :cond_1
    invoke-direct {p0, v3, p1}, Lorg/objectweb/asm/t;->G(ILorg/objectweb/asm/r;)V

    .line 56
    :cond_2
    iget-object v0, p0, Lorg/objectweb/asm/t;->Q:Lorg/objectweb/asm/r;

    .line 58
    if-eqz v0, :cond_4

    .line 60
    iget v1, p1, Lorg/objectweb/asm/r;->e:I

    .line 62
    iget v2, v0, Lorg/objectweb/asm/r;->e:I

    .line 64
    if-ne v1, v2, :cond_3

    .line 66
    iget-short v1, v0, Lorg/objectweb/asm/r;->b:S

    .line 68
    iget-short v2, p1, Lorg/objectweb/asm/r;->b:S

    .line 70
    and-int/2addr v2, v4

    .line 71
    or-int/2addr v1, v2

    .line 72
    int-to-short v1, v1

    .line 73
    iput-short v1, v0, Lorg/objectweb/asm/r;->b:S

    .line 75
    iget-object v1, v0, Lorg/objectweb/asm/r;->k:Lorg/objectweb/asm/o;

    .line 77
    iput-object v1, p1, Lorg/objectweb/asm/r;->k:Lorg/objectweb/asm/o;

    .line 79
    iput-object v0, p0, Lorg/objectweb/asm/t;->R:Lorg/objectweb/asm/r;

    .line 81
    return-void

    .line 82
    :cond_3
    iput-object p1, v0, Lorg/objectweb/asm/r;->l:Lorg/objectweb/asm/r;

    .line 84
    :cond_4
    iput-object p1, p0, Lorg/objectweb/asm/t;->Q:Lorg/objectweb/asm/r;

    .line 86
    iput-object p1, p0, Lorg/objectweb/asm/t;->R:Lorg/objectweb/asm/r;

    .line 88
    new-instance v0, Lorg/objectweb/asm/o;

    .line 90
    invoke-direct {v0, p1}, Lorg/objectweb/asm/o;-><init>(Lorg/objectweb/asm/r;)V

    .line 93
    iput-object v0, p1, Lorg/objectweb/asm/r;->k:Lorg/objectweb/asm/o;

    .line 95
    return-void

    .line 96
    :cond_5
    const/4 v0, 0x3

    .line 97
    if-ne v1, v0, :cond_7

    .line 99
    iget-object v0, p0, Lorg/objectweb/asm/t;->R:Lorg/objectweb/asm/r;

    .line 101
    if-nez v0, :cond_6

    .line 103
    iput-object p1, p0, Lorg/objectweb/asm/t;->R:Lorg/objectweb/asm/r;

    .line 105
    return-void

    .line 106
    :cond_6
    iget-object v0, v0, Lorg/objectweb/asm/r;->k:Lorg/objectweb/asm/o;

    .line 108
    iput-object p1, v0, Lorg/objectweb/asm/o;->a:Lorg/objectweb/asm/r;

    .line 110
    return-void

    .line 111
    :cond_7
    const/4 v0, 0x1

    .line 112
    if-ne v1, v0, :cond_a

    .line 114
    iget-object v0, p0, Lorg/objectweb/asm/t;->R:Lorg/objectweb/asm/r;

    .line 116
    if-eqz v0, :cond_8

    .line 118
    iget v1, p0, Lorg/objectweb/asm/t;->T:I

    .line 120
    int-to-short v1, v1

    .line 121
    iput-short v1, v0, Lorg/objectweb/asm/r;->i:S

    .line 123
    iget v0, p0, Lorg/objectweb/asm/t;->S:I

    .line 125
    invoke-direct {p0, v0, p1}, Lorg/objectweb/asm/t;->G(ILorg/objectweb/asm/r;)V

    .line 128
    :cond_8
    iput-object p1, p0, Lorg/objectweb/asm/t;->R:Lorg/objectweb/asm/r;

    .line 130
    iput v3, p0, Lorg/objectweb/asm/t;->S:I

    .line 132
    iput v3, p0, Lorg/objectweb/asm/t;->T:I

    .line 134
    iget-object v0, p0, Lorg/objectweb/asm/t;->Q:Lorg/objectweb/asm/r;

    .line 136
    if-eqz v0, :cond_9

    .line 138
    iput-object p1, v0, Lorg/objectweb/asm/r;->l:Lorg/objectweb/asm/r;

    .line 140
    :cond_9
    iput-object p1, p0, Lorg/objectweb/asm/t;->Q:Lorg/objectweb/asm/r;

    .line 142
    return-void

    .line 143
    :cond_a
    if-ne v1, v4, :cond_b

    .line 145
    iget-object v0, p0, Lorg/objectweb/asm/t;->R:Lorg/objectweb/asm/r;

    .line 147
    if-nez v0, :cond_b

    .line 149
    iput-object p1, p0, Lorg/objectweb/asm/t;->R:Lorg/objectweb/asm/r;

    .line 151
    :cond_b
    :goto_0
    return-void
.end method

.method public p(Ljava/lang/Object;)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 3
    iget v0, v0, Lorg/objectweb/asm/d;->b:I

    .line 5
    iput v0, p0, Lorg/objectweb/asm/t;->a0:I

    .line 7
    iget-object v0, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 9
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/a0;->d(Ljava/lang/Object;)Lorg/objectweb/asm/z;

    .line 12
    move-result-object p1

    .line 13
    iget v0, p1, Lorg/objectweb/asm/z;->a:I

    .line 15
    iget v1, p1, Lorg/objectweb/asm/z;->b:I

    .line 17
    const/4 v2, 0x5

    .line 18
    const/4 v3, 0x1

    .line 19
    const/4 v4, 0x0

    .line 20
    if-eq v1, v2, :cond_1

    .line 22
    const/4 v2, 0x6

    .line 23
    if-eq v1, v2, :cond_1

    .line 25
    const/16 v2, 0x11

    .line 27
    if-ne v1, v2, :cond_0

    .line 29
    iget-object v1, p1, Lorg/objectweb/asm/z;->e:Ljava/lang/String;

    .line 31
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    .line 34
    move-result v1

    .line 35
    const/16 v2, 0x4a

    .line 37
    if-eq v1, v2, :cond_1

    .line 39
    const/16 v2, 0x44

    .line 41
    if-ne v1, v2, :cond_0

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    move v1, v4

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    :goto_0
    move v1, v3

    .line 47
    :goto_1
    const/16 v2, 0x12

    .line 49
    if-eqz v1, :cond_2

    .line 51
    iget-object v5, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 53
    const/16 v6, 0x14

    .line 55
    invoke-virtual {v5, v6, v0}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 58
    goto :goto_2

    .line 59
    :cond_2
    const/16 v5, 0x100

    .line 61
    if-lt v0, v5, :cond_3

    .line 63
    iget-object v5, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 65
    const/16 v6, 0x13

    .line 67
    invoke-virtual {v5, v6, v0}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 70
    goto :goto_2

    .line 71
    :cond_3
    iget-object v5, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 73
    invoke-virtual {v5, v2, v0}, Lorg/objectweb/asm/d;->c(II)Lorg/objectweb/asm/d;

    .line 76
    :goto_2
    iget-object v0, p0, Lorg/objectweb/asm/t;->R:Lorg/objectweb/asm/r;

    .line 78
    if-eqz v0, :cond_8

    .line 80
    iget v5, p0, Lorg/objectweb/asm/t;->O:I

    .line 82
    const/4 v6, 0x4

    .line 83
    if-eq v5, v6, :cond_7

    .line 85
    const/4 v6, 0x3

    .line 86
    if-ne v5, v6, :cond_4

    .line 88
    goto :goto_3

    .line 89
    :cond_4
    iget p1, p0, Lorg/objectweb/asm/t;->S:I

    .line 91
    if-eqz v1, :cond_5

    .line 93
    const/4 v3, 0x2

    .line 94
    :cond_5
    add-int/2addr p1, v3

    .line 95
    iget v0, p0, Lorg/objectweb/asm/t;->T:I

    .line 97
    if-le p1, v0, :cond_6

    .line 99
    iput p1, p0, Lorg/objectweb/asm/t;->T:I

    .line 101
    :cond_6
    iput p1, p0, Lorg/objectweb/asm/t;->S:I

    .line 103
    return-void

    .line 104
    :cond_7
    :goto_3
    iget-object v0, v0, Lorg/objectweb/asm/r;->k:Lorg/objectweb/asm/o;

    .line 106
    iget-object v1, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 108
    invoke-virtual {v0, v2, v4, p1, v1}, Lorg/objectweb/asm/o;->d(IILorg/objectweb/asm/z;Lorg/objectweb/asm/a0;)V

    .line 111
    :cond_8
    return-void
.end method

.method public q(ILorg/objectweb/asm/r;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/t;->p:Lorg/objectweb/asm/d;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Lorg/objectweb/asm/d;

    .line 7
    invoke-direct {v0}, Lorg/objectweb/asm/d;-><init>()V

    .line 10
    iput-object v0, p0, Lorg/objectweb/asm/t;->p:Lorg/objectweb/asm/d;

    .line 12
    :cond_0
    iget v0, p0, Lorg/objectweb/asm/t;->o:I

    .line 14
    add-int/lit8 v0, v0, 0x1

    .line 16
    iput v0, p0, Lorg/objectweb/asm/t;->o:I

    .line 18
    iget-object v0, p0, Lorg/objectweb/asm/t;->p:Lorg/objectweb/asm/d;

    .line 20
    iget p2, p2, Lorg/objectweb/asm/r;->e:I

    .line 22
    invoke-virtual {v0, p2}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 25
    iget-object p2, p0, Lorg/objectweb/asm/t;->p:Lorg/objectweb/asm/d;

    .line 27
    invoke-virtual {p2, p1}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 30
    return-void
.end method

.method public r(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/objectweb/asm/r;Lorg/objectweb/asm/r;I)V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p3, :cond_1

    .line 4
    iget-object v1, p0, Lorg/objectweb/asm/t;->t:Lorg/objectweb/asm/d;

    .line 6
    if-nez v1, :cond_0

    .line 8
    new-instance v1, Lorg/objectweb/asm/d;

    .line 10
    invoke-direct {v1}, Lorg/objectweb/asm/d;-><init>()V

    .line 13
    iput-object v1, p0, Lorg/objectweb/asm/t;->t:Lorg/objectweb/asm/d;

    .line 15
    :cond_0
    iget v1, p0, Lorg/objectweb/asm/t;->s:I

    .line 17
    add-int/2addr v1, v0

    .line 18
    iput v1, p0, Lorg/objectweb/asm/t;->s:I

    .line 20
    iget-object v1, p0, Lorg/objectweb/asm/t;->t:Lorg/objectweb/asm/d;

    .line 22
    iget v2, p4, Lorg/objectweb/asm/r;->e:I

    .line 24
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 27
    move-result-object v1

    .line 28
    iget v2, p5, Lorg/objectweb/asm/r;->e:I

    .line 30
    iget v3, p4, Lorg/objectweb/asm/r;->e:I

    .line 32
    sub-int/2addr v2, v3

    .line 33
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 36
    move-result-object v1

    .line 37
    iget-object v2, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 39
    invoke-virtual {v2, p1}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 42
    move-result v2

    .line 43
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 46
    move-result-object v1

    .line 47
    iget-object v2, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 49
    invoke-virtual {v2, p3}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 52
    move-result p3

    .line 53
    invoke-virtual {v1, p3}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 56
    move-result-object p3

    .line 57
    invoke-virtual {p3, p6}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 60
    :cond_1
    iget-object p3, p0, Lorg/objectweb/asm/t;->r:Lorg/objectweb/asm/d;

    .line 62
    if-nez p3, :cond_2

    .line 64
    new-instance p3, Lorg/objectweb/asm/d;

    .line 66
    invoke-direct {p3}, Lorg/objectweb/asm/d;-><init>()V

    .line 69
    iput-object p3, p0, Lorg/objectweb/asm/t;->r:Lorg/objectweb/asm/d;

    .line 71
    :cond_2
    iget p3, p0, Lorg/objectweb/asm/t;->q:I

    .line 73
    add-int/2addr p3, v0

    .line 74
    iput p3, p0, Lorg/objectweb/asm/t;->q:I

    .line 76
    iget-object p3, p0, Lorg/objectweb/asm/t;->r:Lorg/objectweb/asm/d;

    .line 78
    iget v1, p4, Lorg/objectweb/asm/r;->e:I

    .line 80
    invoke-virtual {p3, v1}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 83
    move-result-object p3

    .line 84
    iget p5, p5, Lorg/objectweb/asm/r;->e:I

    .line 86
    iget p4, p4, Lorg/objectweb/asm/r;->e:I

    .line 88
    sub-int/2addr p5, p4

    .line 89
    invoke-virtual {p3, p5}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 92
    move-result-object p3

    .line 93
    iget-object p4, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 95
    invoke-virtual {p4, p1}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 98
    move-result p1

    .line 99
    invoke-virtual {p3, p1}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 102
    move-result-object p1

    .line 103
    iget-object p3, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 105
    invoke-virtual {p3, p2}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 108
    move-result p3

    .line 109
    invoke-virtual {p1, p3}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 112
    move-result-object p1

    .line 113
    invoke-virtual {p1, p6}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 116
    iget p1, p0, Lorg/objectweb/asm/t;->O:I

    .line 118
    if-eqz p1, :cond_5

    .line 120
    const/4 p1, 0x0

    .line 121
    invoke-virtual {p2, p1}, Ljava/lang/String;->charAt(I)C

    .line 124
    move-result p1

    .line 125
    const/16 p2, 0x4a

    .line 127
    if-eq p1, p2, :cond_3

    .line 129
    const/16 p2, 0x44

    .line 131
    if-ne p1, p2, :cond_4

    .line 133
    :cond_3
    const/4 v0, 0x2

    .line 134
    :cond_4
    add-int/2addr p6, v0

    .line 135
    iget p1, p0, Lorg/objectweb/asm/t;->k:I

    .line 137
    if-le p6, p1, :cond_5

    .line 139
    iput p6, p0, Lorg/objectweb/asm/t;->k:I

    .line 141
    :cond_5
    return-void
.end method

.method public s(ILorg/objectweb/asm/c0;[Lorg/objectweb/asm/r;[Lorg/objectweb/asm/r;[ILjava/lang/String;Z)Lorg/objectweb/asm/a;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Lorg/objectweb/asm/d;

    .line 3
    invoke-direct {v0}, Lorg/objectweb/asm/d;-><init>()V

    .line 6
    ushr-int/lit8 p1, p1, 0x18

    .line 8
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 11
    array-length p1, p3

    .line 12
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 15
    const/4 p1, 0x0

    .line 16
    move v1, p1

    .line 17
    :goto_0
    array-length v2, p3

    .line 18
    if-ge v1, v2, :cond_0

    .line 20
    aget-object v2, p3, v1

    .line 22
    iget v2, v2, Lorg/objectweb/asm/r;->e:I

    .line 24
    invoke-virtual {v0, v2}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 27
    aget-object v2, p4, v1

    .line 29
    iget v2, v2, Lorg/objectweb/asm/r;->e:I

    .line 31
    aget-object v3, p3, v1

    .line 33
    iget v3, v3, Lorg/objectweb/asm/r;->e:I

    .line 35
    sub-int/2addr v2, v3

    .line 36
    invoke-virtual {v0, v2}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 39
    aget v2, p5, v1

    .line 41
    invoke-virtual {v0, v2}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 44
    add-int/lit8 v1, v1, 0x1

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    invoke-static {p2, v0}, Lorg/objectweb/asm/c0;->e(Lorg/objectweb/asm/c0;Lorg/objectweb/asm/d;)V

    .line 50
    iget-object p2, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 52
    invoke-virtual {p2, p6}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 55
    move-result p2

    .line 56
    invoke-virtual {v0, p2}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 59
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 62
    const/4 p1, 0x1

    .line 63
    if-eqz p7, :cond_1

    .line 65
    new-instance p2, Lorg/objectweb/asm/b;

    .line 67
    iget-object p3, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 69
    iget-object p4, p0, Lorg/objectweb/asm/t;->w:Lorg/objectweb/asm/b;

    .line 71
    invoke-direct {p2, p3, p1, v0, p4}, Lorg/objectweb/asm/b;-><init>(Lorg/objectweb/asm/a0;ZLorg/objectweb/asm/d;Lorg/objectweb/asm/b;)V

    .line 74
    iput-object p2, p0, Lorg/objectweb/asm/t;->w:Lorg/objectweb/asm/b;

    .line 76
    return-object p2

    .line 77
    :cond_1
    new-instance p2, Lorg/objectweb/asm/b;

    .line 79
    iget-object p3, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 81
    iget-object p4, p0, Lorg/objectweb/asm/t;->x:Lorg/objectweb/asm/b;

    .line 83
    invoke-direct {p2, p3, p1, v0, p4}, Lorg/objectweb/asm/b;-><init>(Lorg/objectweb/asm/a0;ZLorg/objectweb/asm/d;Lorg/objectweb/asm/b;)V

    .line 86
    iput-object p2, p0, Lorg/objectweb/asm/t;->x:Lorg/objectweb/asm/b;

    .line 88
    return-object p2
.end method

.method public t(Lorg/objectweb/asm/r;[I[Lorg/objectweb/asm/r;)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 3
    iget v1, v0, Lorg/objectweb/asm/d;->b:I

    .line 5
    iput v1, p0, Lorg/objectweb/asm/t;->a0:I

    .line 7
    const/16 v1, 0xab

    .line 9
    invoke-virtual {v0, v1}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 15
    iget v1, v1, Lorg/objectweb/asm/d;->b:I

    .line 17
    rem-int/lit8 v1, v1, 0x4

    .line 19
    rsub-int/lit8 v1, v1, 0x4

    .line 21
    rem-int/lit8 v1, v1, 0x4

    .line 23
    const/4 v2, 0x0

    .line 24
    const/4 v3, 0x0

    .line 25
    invoke-virtual {v0, v2, v3, v1}, Lorg/objectweb/asm/d;->h([BII)Lorg/objectweb/asm/d;

    .line 28
    iget-object v0, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 30
    iget v1, p0, Lorg/objectweb/asm/t;->a0:I

    .line 32
    const/4 v2, 0x1

    .line 33
    invoke-virtual {p1, v0, v1, v2}, Lorg/objectweb/asm/r;->i(Lorg/objectweb/asm/d;IZ)V

    .line 36
    iget-object v0, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 38
    array-length v1, p3

    .line 39
    invoke-virtual {v0, v1}, Lorg/objectweb/asm/d;->i(I)Lorg/objectweb/asm/d;

    .line 42
    :goto_0
    array-length v0, p3

    .line 43
    if-ge v3, v0, :cond_0

    .line 45
    iget-object v0, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 47
    aget v1, p2, v3

    .line 49
    invoke-virtual {v0, v1}, Lorg/objectweb/asm/d;->i(I)Lorg/objectweb/asm/d;

    .line 52
    aget-object v0, p3, v3

    .line 54
    iget-object v1, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 56
    iget v4, p0, Lorg/objectweb/asm/t;->a0:I

    .line 58
    invoke-virtual {v0, v1, v4, v2}, Lorg/objectweb/asm/r;->i(Lorg/objectweb/asm/d;IZ)V

    .line 61
    add-int/lit8 v3, v3, 0x1

    .line 63
    goto :goto_0

    .line 64
    :cond_0
    invoke-direct {p0, p1, p3}, Lorg/objectweb/asm/t;->X(Lorg/objectweb/asm/r;[Lorg/objectweb/asm/r;)V

    .line 67
    return-void
.end method

.method public u(II)V
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lorg/objectweb/asm/t;->O:I

    .line 3
    const/4 v1, 0x4

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    invoke-direct {p0}, Lorg/objectweb/asm/t;->J()V

    .line 9
    return-void

    .line 10
    :cond_0
    const/4 v1, 0x1

    .line 11
    if-ne v0, v1, :cond_1

    .line 13
    invoke-direct {p0}, Lorg/objectweb/asm/t;->K()V

    .line 16
    return-void

    .line 17
    :cond_1
    const/4 v1, 0x2

    .line 18
    if-ne v0, v1, :cond_2

    .line 20
    iget p1, p0, Lorg/objectweb/asm/t;->T:I

    .line 22
    iput p1, p0, Lorg/objectweb/asm/t;->j:I

    .line 24
    return-void

    .line 25
    :cond_2
    iput p1, p0, Lorg/objectweb/asm/t;->j:I

    .line 27
    iput p2, p0, Lorg/objectweb/asm/t;->k:I

    .line 29
    return-void
.end method

.method public w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 3
    iget v0, v0, Lorg/objectweb/asm/d;->b:I

    .line 5
    iput v0, p0, Lorg/objectweb/asm/t;->a0:I

    .line 7
    iget-object v0, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 9
    invoke-virtual {v0, p2, p3, p4, p5}, Lorg/objectweb/asm/a0;->x(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lorg/objectweb/asm/z;

    .line 12
    move-result-object p2

    .line 13
    const/4 p3, 0x0

    .line 14
    const/16 p4, 0xb9

    .line 16
    if-ne p1, p4, :cond_0

    .line 18
    iget-object p5, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 20
    iget v0, p2, Lorg/objectweb/asm/z;->a:I

    .line 22
    invoke-virtual {p5, p4, v0}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 25
    invoke-virtual {p2}, Lorg/objectweb/asm/z;->a()I

    .line 28
    move-result p4

    .line 29
    shr-int/lit8 p4, p4, 0x2

    .line 31
    invoke-virtual {p5, p4, p3}, Lorg/objectweb/asm/d;->c(II)Lorg/objectweb/asm/d;

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    iget-object p4, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 37
    iget p5, p2, Lorg/objectweb/asm/z;->a:I

    .line 39
    invoke-virtual {p4, p1, p5}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 42
    :goto_0
    iget-object p4, p0, Lorg/objectweb/asm/t;->R:Lorg/objectweb/asm/r;

    .line 44
    if-eqz p4, :cond_5

    .line 46
    iget p5, p0, Lorg/objectweb/asm/t;->O:I

    .line 48
    const/4 v0, 0x4

    .line 49
    if-eq p5, v0, :cond_4

    .line 51
    const/4 v0, 0x3

    .line 52
    if-ne p5, v0, :cond_1

    .line 54
    goto :goto_2

    .line 55
    :cond_1
    invoke-virtual {p2}, Lorg/objectweb/asm/z;->a()I

    .line 58
    move-result p2

    .line 59
    and-int/lit8 p3, p2, 0x3

    .line 61
    shr-int/lit8 p2, p2, 0x2

    .line 63
    sub-int/2addr p3, p2

    .line 64
    const/16 p2, 0xb8

    .line 66
    if-ne p1, p2, :cond_2

    .line 68
    iget p1, p0, Lorg/objectweb/asm/t;->S:I

    .line 70
    add-int/2addr p1, p3

    .line 71
    add-int/lit8 p1, p1, 0x1

    .line 73
    goto :goto_1

    .line 74
    :cond_2
    iget p1, p0, Lorg/objectweb/asm/t;->S:I

    .line 76
    add-int/2addr p1, p3

    .line 77
    :goto_1
    iget p2, p0, Lorg/objectweb/asm/t;->T:I

    .line 79
    if-le p1, p2, :cond_3

    .line 81
    iput p1, p0, Lorg/objectweb/asm/t;->T:I

    .line 83
    :cond_3
    iput p1, p0, Lorg/objectweb/asm/t;->S:I

    .line 85
    return-void

    .line 86
    :cond_4
    :goto_2
    iget-object p4, p4, Lorg/objectweb/asm/r;->k:Lorg/objectweb/asm/o;

    .line 88
    iget-object p5, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 90
    invoke-virtual {p4, p1, p3, p2, p5}, Lorg/objectweb/asm/o;->d(IILorg/objectweb/asm/z;Lorg/objectweb/asm/a0;)V

    .line 93
    :cond_5
    return-void
.end method

.method public x(Ljava/lang/String;I)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 3
    iget v0, v0, Lorg/objectweb/asm/d;->b:I

    .line 5
    iput v0, p0, Lorg/objectweb/asm/t;->a0:I

    .line 7
    iget-object v0, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 9
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/a0;->e(Ljava/lang/String;)Lorg/objectweb/asm/z;

    .line 12
    move-result-object p1

    .line 13
    iget-object v0, p0, Lorg/objectweb/asm/t;->l:Lorg/objectweb/asm/d;

    .line 15
    iget v1, p1, Lorg/objectweb/asm/z;->a:I

    .line 17
    const/16 v2, 0xc5

    .line 19
    invoke-virtual {v0, v2, v1}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 22
    invoke-virtual {v0, p2}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 25
    iget-object v0, p0, Lorg/objectweb/asm/t;->R:Lorg/objectweb/asm/r;

    .line 27
    if-eqz v0, :cond_2

    .line 29
    iget v1, p0, Lorg/objectweb/asm/t;->O:I

    .line 31
    const/4 v3, 0x4

    .line 32
    if-eq v1, v3, :cond_1

    .line 34
    const/4 v3, 0x3

    .line 35
    if-ne v1, v3, :cond_0

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget p1, p0, Lorg/objectweb/asm/t;->S:I

    .line 40
    rsub-int/lit8 p2, p2, 0x1

    .line 42
    add-int/2addr p2, p1

    .line 43
    iput p2, p0, Lorg/objectweb/asm/t;->S:I

    .line 45
    return-void

    .line 46
    :cond_1
    :goto_0
    iget-object v0, v0, Lorg/objectweb/asm/r;->k:Lorg/objectweb/asm/o;

    .line 48
    iget-object v1, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 50
    invoke-virtual {v0, v2, p2, p1, v1}, Lorg/objectweb/asm/o;->d(IILorg/objectweb/asm/z;Lorg/objectweb/asm/a0;)V

    .line 53
    :cond_2
    return-void
.end method

.method public y(Ljava/lang/String;I)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/t;->M:Lorg/objectweb/asm/d;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Lorg/objectweb/asm/d;

    .line 7
    invoke-direct {v0}, Lorg/objectweb/asm/d;-><init>()V

    .line 10
    iput-object v0, p0, Lorg/objectweb/asm/t;->M:Lorg/objectweb/asm/d;

    .line 12
    :cond_0
    iget v0, p0, Lorg/objectweb/asm/t;->L:I

    .line 14
    add-int/lit8 v0, v0, 0x1

    .line 16
    iput v0, p0, Lorg/objectweb/asm/t;->L:I

    .line 18
    iget-object v0, p0, Lorg/objectweb/asm/t;->M:Lorg/objectweb/asm/d;

    .line 20
    if-nez p1, :cond_1

    .line 22
    const/4 p1, 0x0

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    iget-object v1, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 26
    invoke-virtual {v1, p1}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 29
    move-result p1

    .line 30
    :goto_0
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1, p2}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 37
    return-void
.end method

.method public z(ILjava/lang/String;Z)Lorg/objectweb/asm/a;
    .locals 2

    .prologue
    .line 1
    if-eqz p3, :cond_1

    .line 3
    iget-object p3, p0, Lorg/objectweb/asm/t;->F:[Lorg/objectweb/asm/b;

    .line 5
    if-nez p3, :cond_0

    .line 7
    iget-object p3, p0, Lorg/objectweb/asm/t;->i:Ljava/lang/String;

    .line 9
    invoke-static {p3}, Lorg/objectweb/asm/b0;->d(Ljava/lang/String;)[Lorg/objectweb/asm/b0;

    .line 12
    move-result-object p3

    .line 13
    array-length p3, p3

    .line 14
    new-array p3, p3, [Lorg/objectweb/asm/b;

    .line 16
    iput-object p3, p0, Lorg/objectweb/asm/t;->F:[Lorg/objectweb/asm/b;

    .line 18
    :cond_0
    iget-object p3, p0, Lorg/objectweb/asm/t;->F:[Lorg/objectweb/asm/b;

    .line 20
    iget-object v0, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 22
    aget-object v1, p3, p1

    .line 24
    invoke-static {v0, p2, v1}, Lorg/objectweb/asm/b;->j(Lorg/objectweb/asm/a0;Ljava/lang/String;Lorg/objectweb/asm/b;)Lorg/objectweb/asm/b;

    .line 27
    move-result-object p2

    .line 28
    aput-object p2, p3, p1

    .line 30
    return-object p2

    .line 31
    :cond_1
    iget-object p3, p0, Lorg/objectweb/asm/t;->H:[Lorg/objectweb/asm/b;

    .line 33
    if-nez p3, :cond_2

    .line 35
    iget-object p3, p0, Lorg/objectweb/asm/t;->i:Ljava/lang/String;

    .line 37
    invoke-static {p3}, Lorg/objectweb/asm/b0;->d(Ljava/lang/String;)[Lorg/objectweb/asm/b0;

    .line 40
    move-result-object p3

    .line 41
    array-length p3, p3

    .line 42
    new-array p3, p3, [Lorg/objectweb/asm/b;

    .line 44
    iput-object p3, p0, Lorg/objectweb/asm/t;->H:[Lorg/objectweb/asm/b;

    .line 46
    :cond_2
    iget-object p3, p0, Lorg/objectweb/asm/t;->H:[Lorg/objectweb/asm/b;

    .line 48
    iget-object v0, p0, Lorg/objectweb/asm/t;->d:Lorg/objectweb/asm/a0;

    .line 50
    aget-object v1, p3, p1

    .line 52
    invoke-static {v0, p2, v1}, Lorg/objectweb/asm/b;->j(Lorg/objectweb/asm/a0;Ljava/lang/String;Lorg/objectweb/asm/b;)Lorg/objectweb/asm/b;

    .line 55
    move-result-object p2

    .line 56
    aput-object p2, p3, p1

    .line 58
    return-object p2
.end method
