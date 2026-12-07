.class public final Landroidx/media3/extractor/n;
.super Ljava/lang/Object;
.source "DefaultExtractorsFactory.java"

# interfaces
.implements Landroidx/media3/extractor/x;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/extractor/n$a;
    }
.end annotation


# static fields
.field private static final t:[I

.field private static final u:Landroidx/media3/extractor/n$a;

.field private static final v:Landroidx/media3/extractor/n$a;


# instance fields
.field private b:Z

.field private c:Z

.field private d:I

.field private e:I

.field private f:I

.field private g:I

.field private h:I

.field private i:I

.field private j:I

.field private k:I

.field private l:I

.field private m:Lcom/google/common/collect/k6;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6<",
            "Landroidx/media3/common/m0;",
            ">;"
        }
    .end annotation
.end field

.field private n:I

.field private o:Z

.field private p:Landroidx/media3/extractor/text/q$a;

.field private q:I

.field private r:I

.field private s:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x15

    .line 3
    new-array v0, v0, [I

    .line 5
    fill-array-data v0, :array_0

    .line 8
    sput-object v0, Landroidx/media3/extractor/n;->t:[I

    .line 10
    new-instance v0, Landroidx/media3/extractor/n$a;

    .line 12
    new-instance v1, Landroidx/media3/extractor/l;

    .line 14
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 17
    invoke-direct {v0, v1}, Landroidx/media3/extractor/n$a;-><init>(Landroidx/media3/extractor/n$a$a;)V

    .line 20
    sput-object v0, Landroidx/media3/extractor/n;->u:Landroidx/media3/extractor/n$a;

    .line 22
    new-instance v0, Landroidx/media3/extractor/n$a;

    .line 24
    new-instance v1, Landroidx/media3/extractor/m;

    .line 26
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 29
    invoke-direct {v0, v1}, Landroidx/media3/extractor/n$a;-><init>(Landroidx/media3/extractor/n$a$a;)V

    .line 32
    sput-object v0, Landroidx/media3/extractor/n;->v:Landroidx/media3/extractor/n$a;

    .line 34
    return-void

    .line 5
    :array_0
    .array-data 4
        0x5
        0x4
        0xc
        0x8
        0x3
        0xa
        0x9
        0xb
        0x6
        0x2
        0x0
        0x1
        0x7
        0x10
        0xf
        0xe
        0x11
        0x12
        0x13
        0x14
        0x15
    .end array-data
.end method

.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x1

    .line 5
    iput v0, p0, Landroidx/media3/extractor/n;->k:I

    .line 7
    const v1, 0x1b8a0

    .line 10
    iput v1, p0, Landroidx/media3/extractor/n;->n:I

    .line 12
    new-instance v1, Landroidx/media3/extractor/text/g;

    .line 14
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 17
    iput-object v1, p0, Landroidx/media3/extractor/n;->p:Landroidx/media3/extractor/text/q$a;

    .line 19
    iput-boolean v0, p0, Landroidx/media3/extractor/n;->o:Z

    .line 21
    const/4 v0, 0x3

    .line 22
    iput v0, p0, Landroidx/media3/extractor/n;->q:I

    .line 24
    return-void
.end method

.method public static synthetic g()Ljava/lang/reflect/Constructor;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/media3/extractor/n;->l()Ljava/lang/reflect/Constructor;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic h()Ljava/lang/reflect/Constructor;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/media3/extractor/n;->m()Ljava/lang/reflect/Constructor;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private i(ILjava/util/List;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Landroidx/media3/extractor/s;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x0

    .line 3
    packed-switch p1, :pswitch_data_0

    .line 6
    :pswitch_0
    goto :goto_0

    .line 7
    :pswitch_1
    new-instance p1, Landroidx/media3/extractor/avif/a;

    .line 9
    invoke-direct {p1}, Landroidx/media3/extractor/avif/a;-><init>()V

    .line 12
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    return-void

    .line 16
    :pswitch_2
    new-instance p1, Landroidx/media3/extractor/heif/b;

    .line 18
    iget v0, p0, Landroidx/media3/extractor/n;->s:I

    .line 20
    invoke-direct {p1, v0}, Landroidx/media3/extractor/heif/b;-><init>(I)V

    .line 23
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 26
    return-void

    .line 27
    :pswitch_3
    new-instance p1, Landroidx/media3/extractor/bmp/a;

    .line 29
    invoke-direct {p1}, Landroidx/media3/extractor/bmp/a;-><init>()V

    .line 32
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 35
    return-void

    .line 36
    :pswitch_4
    new-instance p1, Landroidx/media3/extractor/webp/a;

    .line 38
    invoke-direct {p1}, Landroidx/media3/extractor/webp/a;-><init>()V

    .line 41
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 44
    return-void

    .line 45
    :pswitch_5
    new-instance p1, Landroidx/media3/extractor/png/a;

    .line 47
    invoke-direct {p1}, Landroidx/media3/extractor/png/a;-><init>()V

    .line 50
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 53
    return-void

    .line 54
    :pswitch_6
    new-instance p1, Landroidx/media3/extractor/avi/b;

    .line 56
    iget-boolean v0, p0, Landroidx/media3/extractor/n;->o:Z

    .line 58
    xor-int/lit8 v0, v0, 0x1

    .line 60
    iget-object v1, p0, Landroidx/media3/extractor/n;->p:Landroidx/media3/extractor/text/q$a;

    .line 62
    invoke-direct {p1, v0, v1}, Landroidx/media3/extractor/avi/b;-><init>(ILandroidx/media3/extractor/text/q$a;)V

    .line 65
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 68
    return-void

    .line 69
    :pswitch_7
    sget-object p1, Landroidx/media3/extractor/n;->v:Landroidx/media3/extractor/n$a;

    .line 71
    new-array v0, v1, [Ljava/lang/Object;

    .line 73
    invoke-virtual {p1, v0}, Landroidx/media3/extractor/n$a;->a([Ljava/lang/Object;)Landroidx/media3/extractor/s;

    .line 76
    move-result-object p1

    .line 77
    if-eqz p1, :cond_0

    .line 79
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 82
    :cond_0
    :goto_0
    return-void

    .line 83
    :pswitch_8
    new-instance p1, Landroidx/media3/extractor/jpeg/a;

    .line 85
    iget v0, p0, Landroidx/media3/extractor/n;->r:I

    .line 87
    invoke-direct {p1, v0}, Landroidx/media3/extractor/jpeg/a;-><init>(I)V

    .line 90
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 93
    return-void

    .line 94
    :pswitch_9
    new-instance p1, Landroidx/media3/extractor/wav/b;

    .line 96
    invoke-direct {p1}, Landroidx/media3/extractor/wav/b;-><init>()V

    .line 99
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 102
    return-void

    .line 103
    :pswitch_a
    iget-object p1, p0, Landroidx/media3/extractor/n;->m:Lcom/google/common/collect/k6;

    .line 105
    if-nez p1, :cond_1

    .line 107
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    .line 110
    move-result-object p1

    .line 111
    iput-object p1, p0, Landroidx/media3/extractor/n;->m:Lcom/google/common/collect/k6;

    .line 113
    :cond_1
    new-instance v0, Landroidx/media3/extractor/ts/l0;

    .line 115
    iget v1, p0, Landroidx/media3/extractor/n;->k:I

    .line 117
    iget-boolean p1, p0, Landroidx/media3/extractor/n;->o:Z

    .line 119
    xor-int/lit8 v2, p1, 0x1

    .line 121
    iget-object v3, p0, Landroidx/media3/extractor/n;->p:Landroidx/media3/extractor/text/q$a;

    .line 123
    new-instance v4, Landroidx/media3/common/util/c1;

    .line 125
    const-wide/16 v5, 0x0

    .line 127
    invoke-direct {v4, v5, v6}, Landroidx/media3/common/util/c1;-><init>(J)V

    .line 130
    new-instance v5, Landroidx/media3/extractor/ts/j;

    .line 132
    iget p1, p0, Landroidx/media3/extractor/n;->l:I

    .line 134
    iget-object v6, p0, Landroidx/media3/extractor/n;->m:Lcom/google/common/collect/k6;

    .line 136
    invoke-direct {v5, p1, v6}, Landroidx/media3/extractor/ts/j;-><init>(ILjava/util/List;)V

    .line 139
    iget v6, p0, Landroidx/media3/extractor/n;->n:I

    .line 141
    invoke-direct/range {v0 .. v6}, Landroidx/media3/extractor/ts/l0;-><init>(IILandroidx/media3/extractor/text/q$a;Landroidx/media3/common/util/c1;Landroidx/media3/extractor/ts/m0$c;I)V

    .line 144
    invoke-interface {p2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 147
    return-void

    .line 148
    :pswitch_b
    new-instance p1, Landroidx/media3/extractor/ts/c0;

    .line 150
    invoke-direct {p1}, Landroidx/media3/extractor/ts/c0;-><init>()V

    .line 153
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 156
    return-void

    .line 157
    :pswitch_c
    new-instance p1, Landroidx/media3/extractor/ogg/d;

    .line 159
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 162
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 165
    return-void

    .line 166
    :pswitch_d
    new-instance p1, Landroidx/media3/extractor/mp4/i;

    .line 168
    iget-object v0, p0, Landroidx/media3/extractor/n;->p:Landroidx/media3/extractor/text/q$a;

    .line 170
    iget v2, p0, Landroidx/media3/extractor/n;->i:I

    .line 172
    iget v3, p0, Landroidx/media3/extractor/n;->q:I

    .line 174
    invoke-static {v3}, Landroidx/media3/extractor/mp4/i;->l(I)I

    .line 177
    move-result v3

    .line 178
    or-int/2addr v2, v3

    .line 179
    iget-boolean v3, p0, Landroidx/media3/extractor/n;->o:Z

    .line 181
    if-eqz v3, :cond_2

    .line 183
    move v3, v1

    .line 184
    goto :goto_1

    .line 185
    :cond_2
    const/16 v3, 0x20

    .line 187
    :goto_1
    or-int/2addr v2, v3

    .line 188
    invoke-direct {p1, v0, v2}, Landroidx/media3/extractor/mp4/i;-><init>(Landroidx/media3/extractor/text/q$a;I)V

    .line 191
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 194
    new-instance p1, Landroidx/media3/extractor/mp4/s;

    .line 196
    iget-object v0, p0, Landroidx/media3/extractor/n;->p:Landroidx/media3/extractor/text/q$a;

    .line 198
    iget v2, p0, Landroidx/media3/extractor/n;->h:I

    .line 200
    iget v3, p0, Landroidx/media3/extractor/n;->q:I

    .line 202
    invoke-static {v3}, Landroidx/media3/extractor/mp4/s;->r(I)I

    .line 205
    move-result v3

    .line 206
    or-int/2addr v2, v3

    .line 207
    iget-boolean v3, p0, Landroidx/media3/extractor/n;->o:Z

    .line 209
    if-eqz v3, :cond_3

    .line 211
    goto :goto_2

    .line 212
    :cond_3
    const/16 v1, 0x10

    .line 214
    :goto_2
    or-int/2addr v1, v2

    .line 215
    invoke-direct {p1, v0, v1}, Landroidx/media3/extractor/mp4/s;-><init>(Landroidx/media3/extractor/text/q$a;I)V

    .line 218
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 221
    return-void

    .line 222
    :pswitch_e
    new-instance p1, Landroidx/media3/extractor/mp3/g;

    .line 224
    iget v2, p0, Landroidx/media3/extractor/n;->j:I

    .line 226
    iget-boolean v3, p0, Landroidx/media3/extractor/n;->b:Z

    .line 228
    or-int/2addr v2, v3

    .line 229
    iget-boolean v3, p0, Landroidx/media3/extractor/n;->c:Z

    .line 231
    if-eqz v3, :cond_4

    .line 233
    goto :goto_3

    .line 234
    :cond_4
    move v0, v1

    .line 235
    :goto_3
    or-int/2addr v0, v2

    .line 236
    invoke-direct {p1, v0}, Landroidx/media3/extractor/mp3/g;-><init>(I)V

    .line 239
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 242
    return-void

    .line 243
    :pswitch_f
    new-instance p1, Landroidx/media3/extractor/mkv/f;

    .line 245
    iget-object v2, p0, Landroidx/media3/extractor/n;->p:Landroidx/media3/extractor/text/q$a;

    .line 247
    iget v3, p0, Landroidx/media3/extractor/n;->g:I

    .line 249
    iget-boolean v4, p0, Landroidx/media3/extractor/n;->o:Z

    .line 251
    if-eqz v4, :cond_5

    .line 253
    move v0, v1

    .line 254
    :cond_5
    or-int/2addr v0, v3

    .line 255
    invoke-direct {p1, v2, v0}, Landroidx/media3/extractor/mkv/f;-><init>(Landroidx/media3/extractor/text/q$a;I)V

    .line 258
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 261
    return-void

    .line 262
    :pswitch_10
    new-instance p1, Landroidx/media3/extractor/flv/c;

    .line 264
    invoke-direct {p1}, Landroidx/media3/extractor/flv/c;-><init>()V

    .line 267
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 270
    return-void

    .line 271
    :pswitch_11
    sget-object p1, Landroidx/media3/extractor/n;->u:Landroidx/media3/extractor/n$a;

    .line 273
    iget v0, p0, Landroidx/media3/extractor/n;->f:I

    .line 275
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 278
    move-result-object v0

    .line 279
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 282
    move-result-object v0

    .line 283
    invoke-virtual {p1, v0}, Landroidx/media3/extractor/n$a;->a([Ljava/lang/Object;)Landroidx/media3/extractor/s;

    .line 286
    move-result-object p1

    .line 287
    if-eqz p1, :cond_6

    .line 289
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 292
    return-void

    .line 293
    :cond_6
    new-instance p1, Landroidx/media3/extractor/flac/e;

    .line 295
    iget v0, p0, Landroidx/media3/extractor/n;->f:I

    .line 297
    invoke-direct {p1, v0}, Landroidx/media3/extractor/flac/e;-><init>(I)V

    .line 300
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 303
    return-void

    .line 304
    :pswitch_12
    new-instance p1, Landroidx/media3/extractor/amr/b;

    .line 306
    iget v2, p0, Landroidx/media3/extractor/n;->e:I

    .line 308
    iget-boolean v3, p0, Landroidx/media3/extractor/n;->b:Z

    .line 310
    or-int/2addr v2, v3

    .line 311
    iget-boolean v3, p0, Landroidx/media3/extractor/n;->c:Z

    .line 313
    if-eqz v3, :cond_7

    .line 315
    goto :goto_4

    .line 316
    :cond_7
    move v0, v1

    .line 317
    :goto_4
    or-int/2addr v0, v2

    .line 318
    invoke-direct {p1, v0}, Landroidx/media3/extractor/amr/b;-><init>(I)V

    .line 321
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 324
    return-void

    .line 325
    :pswitch_13
    new-instance p1, Landroidx/media3/extractor/ts/h;

    .line 327
    iget v2, p0, Landroidx/media3/extractor/n;->d:I

    .line 329
    iget-boolean v3, p0, Landroidx/media3/extractor/n;->b:Z

    .line 331
    or-int/2addr v2, v3

    .line 332
    iget-boolean v3, p0, Landroidx/media3/extractor/n;->c:Z

    .line 334
    if-eqz v3, :cond_8

    .line 336
    goto :goto_5

    .line 337
    :cond_8
    move v0, v1

    .line 338
    :goto_5
    or-int/2addr v0, v2

    .line 339
    invoke-direct {p1, v0}, Landroidx/media3/extractor/ts/h;-><init>(I)V

    .line 342
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 345
    return-void

    .line 346
    :pswitch_14
    new-instance p1, Landroidx/media3/extractor/ts/e;

    .line 348
    invoke-direct {p1}, Landroidx/media3/extractor/ts/e;-><init>()V

    .line 351
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 354
    return-void

    .line 355
    :pswitch_15
    new-instance p1, Landroidx/media3/extractor/ts/b;

    .line 357
    invoke-direct {p1}, Landroidx/media3/extractor/ts/b;-><init>()V

    .line 360
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 363
    return-void

    .line 3
    nop

    :pswitch_data_0
    .packed-switch 0x0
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
        :pswitch_0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method private static l()Ljava/lang/reflect/Constructor;
    .locals 4
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/reflect/Constructor<",
            "+",
            "Landroidx/media3/extractor/s;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ClassNotFoundException;,
            Ljava/lang/NoSuchMethodException;,
            Ljava/lang/reflect/InvocationTargetException;,
            Ljava/lang/IllegalAccessException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 3
    const-string v1, "androidx.media3.decoder.flac.FlacLibrary"

    .line 5
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 8
    move-result-object v1

    .line 9
    const-string v2, "isAvailable"

    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-virtual {v1, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1, v3, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 26
    const-string v0, "androidx.media3.decoder.flac.FlacExtractor"

    .line 28
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 31
    move-result-object v0

    .line 32
    const-class v1, Landroidx/media3/extractor/s;

    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/Class;->asSubclass(Ljava/lang/Class;)Ljava/lang/Class;

    .line 37
    move-result-object v0

    .line 38
    sget-object v1, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 40
    filled-new-array {v1}, [Ljava/lang/Class;

    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 47
    move-result-object v0

    .line 48
    return-object v0

    .line 49
    :cond_0
    return-object v3
.end method

.method private static m()Ljava/lang/reflect/Constructor;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/reflect/Constructor<",
            "+",
            "Landroidx/media3/extractor/s;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ClassNotFoundException;,
            Ljava/lang/NoSuchMethodException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "androidx.media3.decoder.midi.MidiExtractor"

    .line 3
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 6
    move-result-object v0

    .line 7
    const-class v1, Landroidx/media3/extractor/s;

    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/Class;->asSubclass(Ljava/lang/Class;)Ljava/lang/Class;

    .line 12
    move-result-object v0

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method


# virtual methods
.method public declared-synchronized A(I)Landroidx/media3/extractor/n;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput p1, p0, Landroidx/media3/extractor/n;->l:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    monitor-exit p0

    .line 5
    return-object p0

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw p1
.end method

.method public declared-synchronized B(I)Landroidx/media3/extractor/n;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput p1, p0, Landroidx/media3/extractor/n;->k:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    monitor-exit p0

    .line 5
    return-object p0

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw p1
.end method

.method public declared-synchronized C(I)Landroidx/media3/extractor/n;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput p1, p0, Landroidx/media3/extractor/n;->n:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    monitor-exit p0

    .line 5
    return-object p0

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw p1
.end method

.method public declared-synchronized D(Ljava/util/List;)Landroidx/media3/extractor/n;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/common/m0;",
            ">;)",
            "Landroidx/media3/extractor/n;"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-static {p1}, Lcom/google/common/collect/k6;->z(Ljava/util/Collection;)Lcom/google/common/collect/k6;

    .line 5
    move-result-object p1

    .line 6
    iput-object p1, p0, Landroidx/media3/extractor/n;->m:Lcom/google/common/collect/k6;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    monitor-exit p0

    .line 9
    return-object p0

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 12
    throw p1
.end method

.method public bridge synthetic a(Landroidx/media3/extractor/text/q$a;)Landroidx/media3/extractor/x;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/extractor/n;->y(Landroidx/media3/extractor/text/q$a;)Landroidx/media3/extractor/n;

    .line 4
    return-object p0
.end method

.method public bridge synthetic b(I)Landroidx/media3/extractor/x;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/extractor/n;->j(I)Landroidx/media3/extractor/n;

    .line 4
    return-object p0
.end method

.method public bridge synthetic c(Z)Landroidx/media3/extractor/x;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/extractor/n;->k(Z)Landroidx/media3/extractor/n;

    .line 4
    return-object p0
.end method

.method public declared-synchronized d(Landroid/net/Uri;Ljava/util/Map;)[Landroidx/media3/extractor/s;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;)[",
            "Landroidx/media3/extractor/s;"
        }
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, Ljava/util/ArrayList;

    .line 4
    sget-object v1, Landroidx/media3/extractor/n;->t:[I

    .line 6
    array-length v2, v1

    .line 7
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 10
    invoke-static {p2}, Landroidx/media3/common/h0;->b(Ljava/util/Map;)I

    .line 13
    move-result p2

    .line 14
    const/4 v2, -0x1

    .line 15
    if-eq p2, v2, :cond_0

    .line 17
    invoke-direct {p0, p2, v0}, Landroidx/media3/extractor/n;->i(ILjava/util/List;)V

    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    goto :goto_2

    .line 23
    :cond_0
    :goto_0
    invoke-static {p1}, Landroidx/media3/common/h0;->c(Landroid/net/Uri;)I

    .line 26
    move-result p1

    .line 27
    if-eq p1, v2, :cond_1

    .line 29
    if-eq p1, p2, :cond_1

    .line 31
    invoke-direct {p0, p1, v0}, Landroidx/media3/extractor/n;->i(ILjava/util/List;)V

    .line 34
    :cond_1
    array-length v2, v1

    .line 35
    const/4 v3, 0x0

    .line 36
    move v4, v3

    .line 37
    :goto_1
    if-ge v4, v2, :cond_3

    .line 39
    aget v5, v1, v4

    .line 41
    if-eq v5, p2, :cond_2

    .line 43
    if-eq v5, p1, :cond_2

    .line 45
    invoke-direct {p0, v5, v0}, Landroidx/media3/extractor/n;->i(ILjava/util/List;)V

    .line 48
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 50
    goto :goto_1

    .line 51
    :cond_3
    new-array p1, v3, [Landroidx/media3/extractor/s;

    .line 53
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 56
    move-result-object p1

    .line 57
    check-cast p1, [Landroidx/media3/extractor/s;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    monitor-exit p0

    .line 60
    return-object p1

    .line 61
    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 62
    throw p1
.end method

.method public declared-synchronized e()[Landroidx/media3/extractor/s;
    .locals 2

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 4
    new-instance v1, Ljava/util/HashMap;

    .line 6
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 9
    invoke-virtual {p0, v0, v1}, Landroidx/media3/extractor/n;->d(Landroid/net/Uri;Ljava/util/Map;)[Landroidx/media3/extractor/s;

    .line 12
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    monitor-exit p0

    .line 14
    return-object v0

    .line 15
    :catchall_0
    move-exception v0

    .line 16
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 17
    throw v0
.end method

.method public declared-synchronized j(I)Landroidx/media3/extractor/n;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput p1, p0, Landroidx/media3/extractor/n;->q:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    monitor-exit p0

    .line 5
    return-object p0

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw p1
.end method

.method public declared-synchronized k(Z)Landroidx/media3/extractor/n;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-boolean p1, p0, Landroidx/media3/extractor/n;->o:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    monitor-exit p0

    .line 5
    return-object p0

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw p1
.end method

.method public declared-synchronized n(I)Landroidx/media3/extractor/n;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput p1, p0, Landroidx/media3/extractor/n;->d:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    monitor-exit p0

    .line 5
    return-object p0

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw p1
.end method

.method public declared-synchronized o(I)Landroidx/media3/extractor/n;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput p1, p0, Landroidx/media3/extractor/n;->e:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    monitor-exit p0

    .line 5
    return-object p0

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw p1
.end method

.method public declared-synchronized p(Z)Landroidx/media3/extractor/n;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-boolean p1, p0, Landroidx/media3/extractor/n;->c:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    monitor-exit p0

    .line 5
    return-object p0

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw p1
.end method

.method public declared-synchronized q(Z)Landroidx/media3/extractor/n;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-boolean p1, p0, Landroidx/media3/extractor/n;->b:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    monitor-exit p0

    .line 5
    return-object p0

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw p1
.end method

.method public declared-synchronized r(I)Landroidx/media3/extractor/n;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput p1, p0, Landroidx/media3/extractor/n;->f:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    monitor-exit p0

    .line 5
    return-object p0

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw p1
.end method

.method public declared-synchronized s(I)Landroidx/media3/extractor/n;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput p1, p0, Landroidx/media3/extractor/n;->i:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    monitor-exit p0

    .line 5
    return-object p0

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw p1
.end method

.method public declared-synchronized t(I)Landroidx/media3/extractor/n;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput p1, p0, Landroidx/media3/extractor/n;->s:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    monitor-exit p0

    .line 5
    return-object p0

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw p1
.end method

.method public declared-synchronized u(I)Landroidx/media3/extractor/n;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput p1, p0, Landroidx/media3/extractor/n;->r:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    monitor-exit p0

    .line 5
    return-object p0

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw p1
.end method

.method public declared-synchronized v(I)Landroidx/media3/extractor/n;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput p1, p0, Landroidx/media3/extractor/n;->g:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    monitor-exit p0

    .line 5
    return-object p0

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw p1
.end method

.method public declared-synchronized w(I)Landroidx/media3/extractor/n;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput p1, p0, Landroidx/media3/extractor/n;->j:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    monitor-exit p0

    .line 5
    return-object p0

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw p1
.end method

.method public declared-synchronized x(I)Landroidx/media3/extractor/n;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput p1, p0, Landroidx/media3/extractor/n;->h:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    monitor-exit p0

    .line 5
    return-object p0

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw p1
.end method

.method public declared-synchronized y(Landroidx/media3/extractor/text/q$a;)Landroidx/media3/extractor/n;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-object p1, p0, Landroidx/media3/extractor/n;->p:Landroidx/media3/extractor/text/q$a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    monitor-exit p0

    .line 5
    return-object p0

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw p1
.end method

.method public declared-synchronized z(Z)Landroidx/media3/extractor/n;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0, p1}, Landroidx/media3/extractor/n;->k(Z)Landroidx/media3/extractor/n;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    monitor-exit p0

    .line 6
    return-object p0

    .line 7
    :catchall_0
    move-exception p1

    .line 8
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 9
    throw p1
.end method
