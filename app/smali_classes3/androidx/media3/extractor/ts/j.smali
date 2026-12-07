.class public final Landroidx/media3/extractor/ts/j;
.super Ljava/lang/Object;
.source "DefaultTsPayloadReaderFactory.java"

# interfaces
.implements Landroidx/media3/extractor/ts/m0$c;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/extractor/ts/j$a;
    }
.end annotation


# static fields
.field public static final c:I = 0x1

.field public static final d:I = 0x2

.field public static final e:I = 0x4

.field public static final f:I = 0x8

.field public static final g:I = 0x10

.field public static final h:I = 0x20

.field public static final i:I = 0x40

.field private static final j:I = 0x86


# instance fields
.field private final a:I

.field private final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/common/m0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Landroidx/media3/extractor/ts/j;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    .prologue
    .line 2
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Landroidx/media3/extractor/ts/j;-><init>(ILjava/util/List;)V

    return-void
.end method

.method public constructor <init>(ILjava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Landroidx/media3/common/m0;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/media3/extractor/ts/j;->a:I

    .line 5
    iput-object p2, p0, Landroidx/media3/extractor/ts/j;->b:Ljava/util/List;

    return-void
.end method

.method private c(Landroidx/media3/extractor/ts/m0$b;)Landroidx/media3/extractor/ts/g0;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/extractor/ts/g0;

    .line 3
    invoke-direct {p0, p1}, Landroidx/media3/extractor/ts/j;->e(Landroidx/media3/extractor/ts/m0$b;)Ljava/util/List;

    .line 6
    move-result-object p1

    .line 7
    const-string v1, "video/mp2t"

    .line 9
    invoke-direct {v0, p1, v1}, Landroidx/media3/extractor/ts/g0;-><init>(Ljava/util/List;Ljava/lang/String;)V

    .line 12
    return-object v0
.end method

.method private d(Landroidx/media3/extractor/ts/m0$b;)Landroidx/media3/extractor/ts/p0;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/extractor/ts/p0;

    .line 3
    invoke-direct {p0, p1}, Landroidx/media3/extractor/ts/j;->e(Landroidx/media3/extractor/ts/m0$b;)Ljava/util/List;

    .line 6
    move-result-object p1

    .line 7
    const-string v1, "video/mp2t"

    .line 9
    invoke-direct {v0, p1, v1}, Landroidx/media3/extractor/ts/p0;-><init>(Ljava/util/List;Ljava/lang/String;)V

    .line 12
    return-object v0
.end method

.method private e(Landroidx/media3/extractor/ts/m0$b;)Ljava/util/List;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/extractor/ts/m0$b;",
            ")",
            "Ljava/util/List<",
            "Landroidx/media3/common/m0;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    invoke-direct {p0, v0}, Landroidx/media3/extractor/ts/j;->f(I)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object p1, p0, Landroidx/media3/extractor/ts/j;->b:Ljava/util/List;

    .line 11
    return-object p1

    .line 12
    :cond_0
    new-instance v0, Landroidx/media3/common/util/s0;

    .line 14
    iget-object p1, p1, Landroidx/media3/extractor/ts/m0$b;->e:[B

    .line 16
    invoke-direct {v0, p1}, Landroidx/media3/common/util/s0;-><init>([B)V

    .line 19
    iget-object p1, p0, Landroidx/media3/extractor/ts/j;->b:Ljava/util/List;

    .line 21
    :goto_0
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->a()I

    .line 24
    move-result v1

    .line 25
    if-lez v1, :cond_6

    .line 27
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    .line 30
    move-result v1

    .line 31
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    .line 34
    move-result v2

    .line 35
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->g()I

    .line 38
    move-result v3

    .line 39
    add-int/2addr v3, v2

    .line 40
    const/16 v2, 0x86

    .line 42
    if-ne v1, v2, :cond_5

    .line 44
    new-instance p1, Ljava/util/ArrayList;

    .line 46
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 49
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    .line 52
    move-result v1

    .line 53
    and-int/lit8 v1, v1, 0x1f

    .line 55
    const/4 v2, 0x0

    .line 56
    move v4, v2

    .line 57
    :goto_1
    if-ge v4, v1, :cond_5

    .line 59
    sget-object v5, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 61
    const/4 v6, 0x3

    .line 62
    invoke-virtual {v0, v6, v5}, Landroidx/media3/common/util/s0;->S(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 65
    move-result-object v5

    .line 66
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    .line 69
    move-result v6

    .line 70
    and-int/lit16 v7, v6, 0x80

    .line 72
    const/4 v8, 0x1

    .line 73
    if-eqz v7, :cond_1

    .line 75
    move v7, v8

    .line 76
    goto :goto_2

    .line 77
    :cond_1
    move v7, v2

    .line 78
    :goto_2
    if-eqz v7, :cond_2

    .line 80
    and-int/lit8 v6, v6, 0x3f

    .line 82
    const-string v9, "application/cea-708"

    .line 84
    goto :goto_3

    .line 85
    :cond_2
    const-string v9, "application/cea-608"

    .line 87
    move v6, v8

    .line 88
    :goto_3
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    .line 91
    move-result v10

    .line 92
    int-to-byte v10, v10

    .line 93
    invoke-virtual {v0, v8}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 96
    if-eqz v7, :cond_4

    .line 98
    and-int/lit8 v7, v10, 0x40

    .line 100
    if-eqz v7, :cond_3

    .line 102
    goto :goto_4

    .line 103
    :cond_3
    move v8, v2

    .line 104
    :goto_4
    invoke-static {v8}, Landroidx/media3/common/util/m;->h(Z)Ljava/util/List;

    .line 107
    move-result-object v7

    .line 108
    goto :goto_5

    .line 109
    :cond_4
    const/4 v7, 0x0

    .line 110
    :goto_5
    new-instance v8, Landroidx/media3/common/m0$b;

    .line 112
    invoke-direct {v8}, Landroidx/media3/common/m0$b;-><init>()V

    .line 115
    invoke-virtual {v8, v9}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 118
    invoke-virtual {v8, v5}, Landroidx/media3/common/m0$b;->o0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 121
    invoke-virtual {v8, v6}, Landroidx/media3/common/m0$b;->R(I)Landroidx/media3/common/m0$b;

    .line 124
    invoke-virtual {v8, v7}, Landroidx/media3/common/m0$b;->l0(Ljava/util/List;)Landroidx/media3/common/m0$b;

    .line 127
    invoke-virtual {v8}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 130
    move-result-object v5

    .line 131
    invoke-virtual {p1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 134
    add-int/lit8 v4, v4, 0x1

    .line 136
    goto :goto_1

    .line 137
    :cond_5
    invoke-virtual {v0, v3}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 140
    goto :goto_0

    .line 141
    :cond_6
    return-object p1
.end method

.method private f(I)Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/ts/j;->a:I

    .line 3
    and-int/2addr p1, v0

    .line 4
    if-eqz p1, :cond_0

    .line 6
    const/4 p1, 0x1

    .line 7
    return p1

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    return p1
.end method


# virtual methods
.method public a(ILandroidx/media3/extractor/ts/m0$b;)Landroidx/media3/extractor/ts/m0;
    .locals 5
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    const-string v1, "video/mp2t"

    .line 4
    if-eq p1, v0, :cond_e

    .line 6
    const/4 v2, 0x3

    .line 7
    if-eq p1, v2, :cond_d

    .line 9
    const/4 v2, 0x4

    .line 10
    if-eq p1, v2, :cond_d

    .line 12
    const/16 v3, 0x15

    .line 14
    if-eq p1, v3, :cond_c

    .line 16
    const/16 v3, 0x1b

    .line 18
    const/4 v4, 0x0

    .line 19
    if-eq p1, v3, :cond_a

    .line 21
    const/16 v2, 0x24

    .line 23
    if-eq p1, v2, :cond_9

    .line 25
    const/16 v2, 0x2d

    .line 27
    if-eq p1, v2, :cond_8

    .line 29
    const/16 v2, 0x59

    .line 31
    if-eq p1, v2, :cond_7

    .line 33
    const/16 v2, 0xac

    .line 35
    if-eq p1, v2, :cond_6

    .line 37
    const/16 v2, 0x101

    .line 39
    if-eq p1, v2, :cond_5

    .line 41
    const/16 v2, 0x8a

    .line 43
    if-eq p1, v2, :cond_4

    .line 45
    const/16 v2, 0x8b

    .line 47
    if-eq p1, v2, :cond_3

    .line 49
    packed-switch p1, :pswitch_data_0

    .line 52
    packed-switch p1, :pswitch_data_1

    .line 55
    packed-switch p1, :pswitch_data_2

    .line 58
    return-object v4

    .line 59
    :pswitch_0
    const/16 p1, 0x10

    .line 61
    invoke-direct {p0, p1}, Landroidx/media3/extractor/ts/j;->f(I)Z

    .line 64
    move-result p1

    .line 65
    if-eqz p1, :cond_0

    .line 67
    return-object v4

    .line 68
    :cond_0
    new-instance p1, Landroidx/media3/extractor/ts/e0;

    .line 70
    new-instance p2, Landroidx/media3/extractor/ts/x;

    .line 72
    const-string v0, "application/x-scte35"

    .line 74
    invoke-direct {p2, v0, v1}, Landroidx/media3/extractor/ts/x;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 77
    invoke-direct {p1, p2}, Landroidx/media3/extractor/ts/e0;-><init>(Landroidx/media3/extractor/ts/d0;)V

    .line 80
    return-object p1

    .line 81
    :pswitch_1
    const/16 p1, 0x40

    .line 83
    invoke-direct {p0, p1}, Landroidx/media3/extractor/ts/j;->f(I)Z

    .line 86
    move-result p1

    .line 87
    if-nez p1, :cond_4

    .line 89
    return-object v4

    .line 90
    :pswitch_2
    new-instance p1, Landroidx/media3/extractor/ts/y;

    .line 92
    new-instance v0, Landroidx/media3/extractor/ts/c;

    .line 94
    iget-object v2, p2, Landroidx/media3/extractor/ts/m0$b;->b:Ljava/lang/String;

    .line 96
    invoke-virtual {p2}, Landroidx/media3/extractor/ts/m0$b;->a()I

    .line 99
    move-result p2

    .line 100
    invoke-direct {v0, v2, p2, v1}, Landroidx/media3/extractor/ts/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 103
    invoke-direct {p1, v0}, Landroidx/media3/extractor/ts/y;-><init>(Landroidx/media3/extractor/ts/m;)V

    .line 106
    return-object p1

    .line 107
    :pswitch_3
    invoke-direct {p0, v0}, Landroidx/media3/extractor/ts/j;->f(I)Z

    .line 110
    move-result p1

    .line 111
    if-eqz p1, :cond_1

    .line 113
    return-object v4

    .line 114
    :cond_1
    new-instance p1, Landroidx/media3/extractor/ts/y;

    .line 116
    new-instance v0, Landroidx/media3/extractor/ts/s;

    .line 118
    iget-object v2, p2, Landroidx/media3/extractor/ts/m0$b;->b:Ljava/lang/String;

    .line 120
    invoke-virtual {p2}, Landroidx/media3/extractor/ts/m0$b;->a()I

    .line 123
    move-result p2

    .line 124
    invoke-direct {v0, v2, p2, v1}, Landroidx/media3/extractor/ts/s;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 127
    invoke-direct {p1, v0}, Landroidx/media3/extractor/ts/y;-><init>(Landroidx/media3/extractor/ts/m;)V

    .line 130
    return-object p1

    .line 131
    :pswitch_4
    new-instance p1, Landroidx/media3/extractor/ts/y;

    .line 133
    new-instance v0, Landroidx/media3/extractor/ts/o;

    .line 135
    invoke-direct {p0, p2}, Landroidx/media3/extractor/ts/j;->d(Landroidx/media3/extractor/ts/m0$b;)Landroidx/media3/extractor/ts/p0;

    .line 138
    move-result-object p2

    .line 139
    invoke-direct {v0, p2, v1}, Landroidx/media3/extractor/ts/o;-><init>(Landroidx/media3/extractor/ts/p0;Ljava/lang/String;)V

    .line 142
    invoke-direct {p1, v0}, Landroidx/media3/extractor/ts/y;-><init>(Landroidx/media3/extractor/ts/m;)V

    .line 145
    return-object p1

    .line 146
    :pswitch_5
    invoke-direct {p0, v0}, Landroidx/media3/extractor/ts/j;->f(I)Z

    .line 149
    move-result p1

    .line 150
    if-eqz p1, :cond_2

    .line 152
    return-object v4

    .line 153
    :cond_2
    new-instance p1, Landroidx/media3/extractor/ts/y;

    .line 155
    new-instance v0, Landroidx/media3/extractor/ts/i;

    .line 157
    iget-object v2, p2, Landroidx/media3/extractor/ts/m0$b;->b:Ljava/lang/String;

    .line 159
    invoke-virtual {p2}, Landroidx/media3/extractor/ts/m0$b;->a()I

    .line 162
    move-result p2

    .line 163
    const/4 v3, 0x0

    .line 164
    invoke-direct {v0, v3, v2, p2, v1}, Landroidx/media3/extractor/ts/i;-><init>(ZLjava/lang/String;ILjava/lang/String;)V

    .line 167
    invoke-direct {p1, v0}, Landroidx/media3/extractor/ts/y;-><init>(Landroidx/media3/extractor/ts/m;)V

    .line 170
    return-object p1

    .line 171
    :cond_3
    new-instance p1, Landroidx/media3/extractor/ts/y;

    .line 173
    new-instance v0, Landroidx/media3/extractor/ts/k;

    .line 175
    iget-object v2, p2, Landroidx/media3/extractor/ts/m0$b;->b:Ljava/lang/String;

    .line 177
    invoke-virtual {p2}, Landroidx/media3/extractor/ts/m0$b;->a()I

    .line 180
    move-result p2

    .line 181
    const/16 v3, 0x1520

    .line 183
    invoke-direct {v0, v2, p2, v3, v1}, Landroidx/media3/extractor/ts/k;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 186
    invoke-direct {p1, v0}, Landroidx/media3/extractor/ts/y;-><init>(Landroidx/media3/extractor/ts/m;)V

    .line 189
    return-object p1

    .line 190
    :cond_4
    :pswitch_6
    new-instance p1, Landroidx/media3/extractor/ts/y;

    .line 192
    new-instance v0, Landroidx/media3/extractor/ts/k;

    .line 194
    iget-object v2, p2, Landroidx/media3/extractor/ts/m0$b;->b:Ljava/lang/String;

    .line 196
    invoke-virtual {p2}, Landroidx/media3/extractor/ts/m0$b;->a()I

    .line 199
    move-result p2

    .line 200
    const/16 v3, 0x1000

    .line 202
    invoke-direct {v0, v2, p2, v3, v1}, Landroidx/media3/extractor/ts/k;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 205
    invoke-direct {p1, v0}, Landroidx/media3/extractor/ts/y;-><init>(Landroidx/media3/extractor/ts/m;)V

    .line 208
    return-object p1

    .line 209
    :cond_5
    new-instance p1, Landroidx/media3/extractor/ts/e0;

    .line 211
    new-instance p2, Landroidx/media3/extractor/ts/x;

    .line 213
    const-string v0, "application/vnd.dvb.ait"

    .line 215
    invoke-direct {p2, v0, v1}, Landroidx/media3/extractor/ts/x;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 218
    invoke-direct {p1, p2}, Landroidx/media3/extractor/ts/e0;-><init>(Landroidx/media3/extractor/ts/d0;)V

    .line 221
    return-object p1

    .line 222
    :cond_6
    new-instance p1, Landroidx/media3/extractor/ts/y;

    .line 224
    new-instance v0, Landroidx/media3/extractor/ts/f;

    .line 226
    iget-object v2, p2, Landroidx/media3/extractor/ts/m0$b;->b:Ljava/lang/String;

    .line 228
    invoke-virtual {p2}, Landroidx/media3/extractor/ts/m0$b;->a()I

    .line 231
    move-result p2

    .line 232
    invoke-direct {v0, v2, p2, v1}, Landroidx/media3/extractor/ts/f;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 235
    invoke-direct {p1, v0}, Landroidx/media3/extractor/ts/y;-><init>(Landroidx/media3/extractor/ts/m;)V

    .line 238
    return-object p1

    .line 239
    :cond_7
    new-instance p1, Landroidx/media3/extractor/ts/y;

    .line 241
    new-instance v0, Landroidx/media3/extractor/ts/l;

    .line 243
    iget-object p2, p2, Landroidx/media3/extractor/ts/m0$b;->d:Ljava/util/List;

    .line 245
    invoke-direct {v0, p2, v1}, Landroidx/media3/extractor/ts/l;-><init>(Ljava/util/List;Ljava/lang/String;)V

    .line 248
    invoke-direct {p1, v0}, Landroidx/media3/extractor/ts/y;-><init>(Landroidx/media3/extractor/ts/m;)V

    .line 251
    return-object p1

    .line 252
    :cond_8
    new-instance p1, Landroidx/media3/extractor/ts/y;

    .line 254
    new-instance p2, Landroidx/media3/extractor/ts/u;

    .line 256
    invoke-direct {p2, v1}, Landroidx/media3/extractor/ts/u;-><init>(Ljava/lang/String;)V

    .line 259
    invoke-direct {p1, p2}, Landroidx/media3/extractor/ts/y;-><init>(Landroidx/media3/extractor/ts/m;)V

    .line 262
    return-object p1

    .line 263
    :cond_9
    new-instance p1, Landroidx/media3/extractor/ts/y;

    .line 265
    new-instance v0, Landroidx/media3/extractor/ts/q;

    .line 267
    invoke-direct {p0, p2}, Landroidx/media3/extractor/ts/j;->c(Landroidx/media3/extractor/ts/m0$b;)Landroidx/media3/extractor/ts/g0;

    .line 270
    move-result-object p2

    .line 271
    invoke-direct {v0, p2, v1}, Landroidx/media3/extractor/ts/q;-><init>(Landroidx/media3/extractor/ts/g0;Ljava/lang/String;)V

    .line 274
    invoke-direct {p1, v0}, Landroidx/media3/extractor/ts/y;-><init>(Landroidx/media3/extractor/ts/m;)V

    .line 277
    return-object p1

    .line 278
    :cond_a
    invoke-direct {p0, v2}, Landroidx/media3/extractor/ts/j;->f(I)Z

    .line 281
    move-result p1

    .line 282
    if-eqz p1, :cond_b

    .line 284
    return-object v4

    .line 285
    :cond_b
    new-instance p1, Landroidx/media3/extractor/ts/y;

    .line 287
    new-instance v0, Landroidx/media3/extractor/ts/p;

    .line 289
    invoke-direct {p0, p2}, Landroidx/media3/extractor/ts/j;->c(Landroidx/media3/extractor/ts/m0$b;)Landroidx/media3/extractor/ts/g0;

    .line 292
    move-result-object p2

    .line 293
    const/4 v2, 0x1

    .line 294
    invoke-direct {p0, v2}, Landroidx/media3/extractor/ts/j;->f(I)Z

    .line 297
    move-result v2

    .line 298
    const/16 v3, 0x8

    .line 300
    invoke-direct {p0, v3}, Landroidx/media3/extractor/ts/j;->f(I)Z

    .line 303
    move-result v3

    .line 304
    invoke-direct {v0, p2, v2, v3, v1}, Landroidx/media3/extractor/ts/p;-><init>(Landroidx/media3/extractor/ts/g0;ZZLjava/lang/String;)V

    .line 307
    invoke-direct {p1, v0}, Landroidx/media3/extractor/ts/y;-><init>(Landroidx/media3/extractor/ts/m;)V

    .line 310
    return-object p1

    .line 311
    :cond_c
    new-instance p1, Landroidx/media3/extractor/ts/y;

    .line 313
    new-instance p2, Landroidx/media3/extractor/ts/r;

    .line 315
    invoke-direct {p2, v1}, Landroidx/media3/extractor/ts/r;-><init>(Ljava/lang/String;)V

    .line 318
    invoke-direct {p1, p2}, Landroidx/media3/extractor/ts/y;-><init>(Landroidx/media3/extractor/ts/m;)V

    .line 321
    return-object p1

    .line 322
    :cond_d
    new-instance p1, Landroidx/media3/extractor/ts/y;

    .line 324
    new-instance v0, Landroidx/media3/extractor/ts/t;

    .line 326
    iget-object v2, p2, Landroidx/media3/extractor/ts/m0$b;->b:Ljava/lang/String;

    .line 328
    invoke-virtual {p2}, Landroidx/media3/extractor/ts/m0$b;->a()I

    .line 331
    move-result p2

    .line 332
    invoke-direct {v0, v2, p2, v1}, Landroidx/media3/extractor/ts/t;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 335
    invoke-direct {p1, v0}, Landroidx/media3/extractor/ts/y;-><init>(Landroidx/media3/extractor/ts/m;)V

    .line 338
    return-object p1

    .line 339
    :cond_e
    :pswitch_7
    new-instance p1, Landroidx/media3/extractor/ts/y;

    .line 341
    new-instance v0, Landroidx/media3/extractor/ts/n;

    .line 343
    invoke-direct {p0, p2}, Landroidx/media3/extractor/ts/j;->d(Landroidx/media3/extractor/ts/m0$b;)Landroidx/media3/extractor/ts/p0;

    .line 346
    move-result-object p2

    .line 347
    invoke-direct {v0, p2, v1}, Landroidx/media3/extractor/ts/n;-><init>(Landroidx/media3/extractor/ts/p0;Ljava/lang/String;)V

    .line 350
    invoke-direct {p1, v0}, Landroidx/media3/extractor/ts/y;-><init>(Landroidx/media3/extractor/ts/m;)V

    .line 353
    return-object p1

    .line 49
    nop

    :pswitch_data_0
    .packed-switch 0xf
        :pswitch_5
        :pswitch_4
        :pswitch_3
    .end packed-switch

    .line 52
    :pswitch_data_1
    .packed-switch 0x80
        :pswitch_7
        :pswitch_2
        :pswitch_1
    .end packed-switch

    .line 55
    :pswitch_data_2
    .packed-switch 0x86
        :pswitch_0
        :pswitch_2
        :pswitch_6
    .end packed-switch
.end method

.method public b()Landroid/util/SparseArray;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroid/util/SparseArray<",
            "Landroidx/media3/extractor/ts/m0;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/util/SparseArray;

    .line 3
    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    .line 6
    return-object v0
.end method
