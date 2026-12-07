.class Landroidx/constraintlayout/motion/widget/n;
.super Ljava/lang/Object;
.source "MotionConstrainedPoint.java"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Comparable<",
        "Landroidx/constraintlayout/motion/widget/n;",
        ">;"
    }
.end annotation


# static fields
.field public static final D:Ljava/lang/String;

.field public static final E:Z = false

.field static final F:I = 0x1

.field static final G:I = 0x2

.field static H:[Ljava/lang/String;


# instance fields
.field private A:F

.field private B:F

.field private C:I

.field public a:F

.field b:I

.field c:I

.field d:Ljava/util/LinkedHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedHashMap<",
            "Ljava/lang/String;",
            "Landroidx/constraintlayout/widget/a;",
            ">;"
        }
    .end annotation
.end field

.field e:I

.field f:[D

.field g:[D

.field private h:F

.field private i:Z

.field private j:F

.field private k:F

.field private l:F

.field private m:F

.field private n:F

.field private o:F

.field private p:F

.field private q:F

.field private r:F

.field private s:F

.field private t:Landroidx/constraintlayout/core/motion/utils/d;

.field private u:I

.field private v:F

.field private w:F

.field private x:F

.field private y:F

.field private z:F


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .prologue
    const-string v0, "MotionPaths"

    sput-object v0, Landroidx/constraintlayout/motion/widget/n;->D:Ljava/lang/String;

    .line 1
    const-string v4, "height"

    .line 3
    const-string v5, "pathRotate"

    .line 5
    const-string v0, "position"

    .line 7
    const-string v1, "x"

    .line 9
    const-string v2, "y"

    .line 11
    const-string v3, "width"

    .line 13
    filled-new-array/range {v0 .. v5}, [Ljava/lang/String;

    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Landroidx/constraintlayout/motion/widget/n;->H:[Ljava/lang/String;

    .line 19
    return-void
.end method

.method constructor <init>()V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Landroidx/constraintlayout/motion/widget/n;->a:F

    .line 7
    const/4 v1, 0x0

    .line 8
    iput v1, p0, Landroidx/constraintlayout/motion/widget/n;->b:I

    .line 10
    new-instance v2, Ljava/util/LinkedHashMap;

    .line 12
    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 15
    iput-object v2, p0, Landroidx/constraintlayout/motion/widget/n;->d:Ljava/util/LinkedHashMap;

    .line 17
    iput v1, p0, Landroidx/constraintlayout/motion/widget/n;->e:I

    .line 19
    const/16 v2, 0x12

    .line 21
    new-array v3, v2, [D

    .line 23
    iput-object v3, p0, Landroidx/constraintlayout/motion/widget/n;->f:[D

    .line 25
    new-array v2, v2, [D

    .line 27
    iput-object v2, p0, Landroidx/constraintlayout/motion/widget/n;->g:[D

    .line 29
    const/high16 v2, 0x3f800000    # 1.0f

    .line 31
    iput v2, p0, Landroidx/constraintlayout/motion/widget/n;->h:F

    .line 33
    iput-boolean v1, p0, Landroidx/constraintlayout/motion/widget/n;->i:Z

    .line 35
    iput v0, p0, Landroidx/constraintlayout/motion/widget/n;->j:F

    .line 37
    iput v0, p0, Landroidx/constraintlayout/motion/widget/n;->k:F

    .line 39
    iput v0, p0, Landroidx/constraintlayout/motion/widget/n;->l:F

    .line 41
    iput v2, p0, Landroidx/constraintlayout/motion/widget/n;->m:F

    .line 43
    iput v2, p0, Landroidx/constraintlayout/motion/widget/n;->n:F

    .line 45
    const/high16 v2, 0x7fc00000    # Float.NaN

    .line 47
    iput v2, p0, Landroidx/constraintlayout/motion/widget/n;->o:F

    .line 49
    iput v2, p0, Landroidx/constraintlayout/motion/widget/n;->p:F

    .line 51
    iput v0, p0, Landroidx/constraintlayout/motion/widget/n;->q:F

    .line 53
    iput v0, p0, Landroidx/constraintlayout/motion/widget/n;->r:F

    .line 55
    iput v0, p0, Landroidx/constraintlayout/motion/widget/n;->s:F

    .line 57
    iput v1, p0, Landroidx/constraintlayout/motion/widget/n;->u:I

    .line 59
    iput v2, p0, Landroidx/constraintlayout/motion/widget/n;->A:F

    .line 61
    iput v2, p0, Landroidx/constraintlayout/motion/widget/n;->B:F

    .line 63
    const/4 v0, -0x1

    .line 64
    iput v0, p0, Landroidx/constraintlayout/motion/widget/n;->C:I

    .line 66
    return-void
.end method

.method private e(FF)Z
    .locals 3

    .prologue
    .line 1
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-nez v0, :cond_2

    .line 9
    invoke-static {p2}, Ljava/lang/Float;->isNaN(F)Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sub-float/2addr p1, p2

    .line 17
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 20
    move-result p1

    .line 21
    const p2, 0x358637bd    # 1.0E-6f

    .line 24
    cmpl-float p1, p1, p2

    .line 26
    if-lez p1, :cond_1

    .line 28
    return v2

    .line 29
    :cond_1
    return v1

    .line 30
    :cond_2
    :goto_0
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 33
    move-result p1

    .line 34
    invoke-static {p2}, Ljava/lang/Float;->isNaN(F)Z

    .line 37
    move-result p2

    .line 38
    if-eq p1, p2, :cond_3

    .line 40
    return v2

    .line 41
    :cond_3
    return v1
.end method


# virtual methods
.method public a(Ljava/util/HashMap;I)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Landroidx/constraintlayout/motion/utils/d;",
            ">;I)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 5
    move-result-object v1

    .line 6
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 9
    move-result-object v1

    .line 10
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_1f

    .line 16
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    move-result-object v2

    .line 20
    check-cast v2, Ljava/lang/String;

    .line 22
    invoke-virtual {p1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    move-result-object v3

    .line 26
    check-cast v3, Landroidx/constraintlayout/motion/utils/d;

    .line 28
    if-nez v3, :cond_1

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    const/high16 v4, 0x3f800000    # 1.0f

    .line 36
    const/4 v5, 0x0

    .line 37
    const/4 v6, -0x1

    .line 38
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 41
    move-result v7

    .line 42
    sparse-switch v7, :sswitch_data_0

    .line 45
    goto/16 :goto_1

    .line 47
    :sswitch_0
    const-string v7, "alpha"

    .line 49
    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    move-result v7

    .line 53
    if-nez v7, :cond_2

    .line 55
    goto/16 :goto_1

    .line 57
    :cond_2
    const/16 v6, 0xd

    .line 59
    goto/16 :goto_1

    .line 61
    :sswitch_1
    const-string v7, "transitionPathRotate"

    .line 63
    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    move-result v7

    .line 67
    if-nez v7, :cond_3

    .line 69
    goto/16 :goto_1

    .line 71
    :cond_3
    const/16 v6, 0xc

    .line 73
    goto/16 :goto_1

    .line 75
    :sswitch_2
    const-string v7, "elevation"

    .line 77
    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 80
    move-result v7

    .line 81
    if-nez v7, :cond_4

    .line 83
    goto/16 :goto_1

    .line 85
    :cond_4
    const/16 v6, 0xb

    .line 87
    goto/16 :goto_1

    .line 89
    :sswitch_3
    const-string v7, "rotation"

    .line 91
    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 94
    move-result v7

    .line 95
    if-nez v7, :cond_5

    .line 97
    goto/16 :goto_1

    .line 99
    :cond_5
    const/16 v6, 0xa

    .line 101
    goto/16 :goto_1

    .line 103
    :sswitch_4
    const-string v7, "transformPivotY"

    .line 105
    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 108
    move-result v7

    .line 109
    if-nez v7, :cond_6

    .line 111
    goto/16 :goto_1

    .line 113
    :cond_6
    const/16 v6, 0x9

    .line 115
    goto/16 :goto_1

    .line 117
    :sswitch_5
    const-string v7, "transformPivotX"

    .line 119
    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 122
    move-result v7

    .line 123
    if-nez v7, :cond_7

    .line 125
    goto/16 :goto_1

    .line 127
    :cond_7
    const/16 v6, 0x8

    .line 129
    goto/16 :goto_1

    .line 131
    :sswitch_6
    const-string v7, "scaleY"

    .line 133
    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 136
    move-result v7

    .line 137
    if-nez v7, :cond_8

    .line 139
    goto :goto_1

    .line 140
    :cond_8
    const/4 v6, 0x7

    .line 141
    goto :goto_1

    .line 142
    :sswitch_7
    const-string v7, "scaleX"

    .line 144
    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 147
    move-result v7

    .line 148
    if-nez v7, :cond_9

    .line 150
    goto :goto_1

    .line 151
    :cond_9
    const/4 v6, 0x6

    .line 152
    goto :goto_1

    .line 153
    :sswitch_8
    const-string v7, "progress"

    .line 155
    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 158
    move-result v7

    .line 159
    if-nez v7, :cond_a

    .line 161
    goto :goto_1

    .line 162
    :cond_a
    const/4 v6, 0x5

    .line 163
    goto :goto_1

    .line 164
    :sswitch_9
    const-string v7, "translationZ"

    .line 166
    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 169
    move-result v7

    .line 170
    if-nez v7, :cond_b

    .line 172
    goto :goto_1

    .line 173
    :cond_b
    const/4 v6, 0x4

    .line 174
    goto :goto_1

    .line 175
    :sswitch_a
    const-string v7, "translationY"

    .line 177
    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 180
    move-result v7

    .line 181
    if-nez v7, :cond_c

    .line 183
    goto :goto_1

    .line 184
    :cond_c
    const/4 v6, 0x3

    .line 185
    goto :goto_1

    .line 186
    :sswitch_b
    const-string v7, "translationX"

    .line 188
    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 191
    move-result v7

    .line 192
    if-nez v7, :cond_d

    .line 194
    goto :goto_1

    .line 195
    :cond_d
    const/4 v6, 0x2

    .line 196
    goto :goto_1

    .line 197
    :sswitch_c
    const-string v7, "rotationY"

    .line 199
    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 202
    move-result v7

    .line 203
    if-nez v7, :cond_e

    .line 205
    goto :goto_1

    .line 206
    :cond_e
    move v6, v0

    .line 207
    goto :goto_1

    .line 208
    :sswitch_d
    const-string v7, "rotationX"

    .line 210
    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 213
    move-result v7

    .line 214
    if-nez v7, :cond_f

    .line 216
    goto :goto_1

    .line 217
    :cond_f
    const/4 v6, 0x0

    .line 218
    :goto_1
    packed-switch v6, :pswitch_data_0

    .line 221
    const-string v4, "CUSTOM"

    .line 223
    invoke-virtual {v2, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 226
    move-result v4

    .line 227
    if-eqz v4, :cond_0

    .line 229
    const-string v4, ","

    .line 231
    invoke-virtual {v2, v4}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 234
    move-result-object v2

    .line 235
    aget-object v2, v2, v0

    .line 237
    iget-object v4, p0, Landroidx/constraintlayout/motion/widget/n;->d:Ljava/util/LinkedHashMap;

    .line 239
    invoke-virtual {v4, v2}, Ljava/util/AbstractMap;->containsKey(Ljava/lang/Object;)Z

    .line 242
    move-result v4

    .line 243
    if-eqz v4, :cond_0

    .line 245
    iget-object v4, p0, Landroidx/constraintlayout/motion/widget/n;->d:Ljava/util/LinkedHashMap;

    .line 247
    invoke-virtual {v4, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 250
    move-result-object v2

    .line 251
    check-cast v2, Landroidx/constraintlayout/widget/a;

    .line 253
    instance-of v4, v3, Landroidx/constraintlayout/motion/utils/d$b;

    .line 255
    if-eqz v4, :cond_10

    .line 257
    check-cast v3, Landroidx/constraintlayout/motion/utils/d$b;

    .line 259
    invoke-virtual {v3, p2, v2}, Landroidx/constraintlayout/motion/utils/d$b;->n(ILandroidx/constraintlayout/widget/a;)V

    .line 262
    goto/16 :goto_0

    .line 264
    :cond_10
    invoke-virtual {v2}, Landroidx/constraintlayout/widget/a;->k()F

    .line 267
    invoke-virtual {v3}, Landroidx/constraintlayout/core/motion/utils/o;->toString()Ljava/lang/String;

    .line 270
    goto/16 :goto_0

    .line 272
    :pswitch_0
    iget v2, p0, Landroidx/constraintlayout/motion/widget/n;->h:F

    .line 274
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 277
    move-result v2

    .line 278
    if-eqz v2, :cond_11

    .line 280
    goto :goto_2

    .line 281
    :cond_11
    iget v4, p0, Landroidx/constraintlayout/motion/widget/n;->h:F

    .line 283
    :goto_2
    invoke-virtual {v3, p2, v4}, Landroidx/constraintlayout/core/motion/utils/o;->g(IF)V

    .line 286
    goto/16 :goto_0

    .line 288
    :pswitch_1
    iget v2, p0, Landroidx/constraintlayout/motion/widget/n;->A:F

    .line 290
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 293
    move-result v2

    .line 294
    if-eqz v2, :cond_12

    .line 296
    goto :goto_3

    .line 297
    :cond_12
    iget v5, p0, Landroidx/constraintlayout/motion/widget/n;->A:F

    .line 299
    :goto_3
    invoke-virtual {v3, p2, v5}, Landroidx/constraintlayout/core/motion/utils/o;->g(IF)V

    .line 302
    goto/16 :goto_0

    .line 304
    :pswitch_2
    iget v2, p0, Landroidx/constraintlayout/motion/widget/n;->j:F

    .line 306
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 309
    move-result v2

    .line 310
    if-eqz v2, :cond_13

    .line 312
    goto :goto_4

    .line 313
    :cond_13
    iget v5, p0, Landroidx/constraintlayout/motion/widget/n;->j:F

    .line 315
    :goto_4
    invoke-virtual {v3, p2, v5}, Landroidx/constraintlayout/core/motion/utils/o;->g(IF)V

    .line 318
    goto/16 :goto_0

    .line 320
    :pswitch_3
    iget v2, p0, Landroidx/constraintlayout/motion/widget/n;->k:F

    .line 322
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 325
    move-result v2

    .line 326
    if-eqz v2, :cond_14

    .line 328
    goto :goto_5

    .line 329
    :cond_14
    iget v5, p0, Landroidx/constraintlayout/motion/widget/n;->k:F

    .line 331
    :goto_5
    invoke-virtual {v3, p2, v5}, Landroidx/constraintlayout/core/motion/utils/o;->g(IF)V

    .line 334
    goto/16 :goto_0

    .line 336
    :pswitch_4
    iget v2, p0, Landroidx/constraintlayout/motion/widget/n;->p:F

    .line 338
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 341
    move-result v2

    .line 342
    if-eqz v2, :cond_15

    .line 344
    goto :goto_6

    .line 345
    :cond_15
    iget v5, p0, Landroidx/constraintlayout/motion/widget/n;->p:F

    .line 347
    :goto_6
    invoke-virtual {v3, p2, v5}, Landroidx/constraintlayout/core/motion/utils/o;->g(IF)V

    .line 350
    goto/16 :goto_0

    .line 352
    :pswitch_5
    iget v2, p0, Landroidx/constraintlayout/motion/widget/n;->o:F

    .line 354
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 357
    move-result v2

    .line 358
    if-eqz v2, :cond_16

    .line 360
    goto :goto_7

    .line 361
    :cond_16
    iget v5, p0, Landroidx/constraintlayout/motion/widget/n;->o:F

    .line 363
    :goto_7
    invoke-virtual {v3, p2, v5}, Landroidx/constraintlayout/core/motion/utils/o;->g(IF)V

    .line 366
    goto/16 :goto_0

    .line 368
    :pswitch_6
    iget v2, p0, Landroidx/constraintlayout/motion/widget/n;->n:F

    .line 370
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 373
    move-result v2

    .line 374
    if-eqz v2, :cond_17

    .line 376
    goto :goto_8

    .line 377
    :cond_17
    iget v4, p0, Landroidx/constraintlayout/motion/widget/n;->n:F

    .line 379
    :goto_8
    invoke-virtual {v3, p2, v4}, Landroidx/constraintlayout/core/motion/utils/o;->g(IF)V

    .line 382
    goto/16 :goto_0

    .line 384
    :pswitch_7
    iget v2, p0, Landroidx/constraintlayout/motion/widget/n;->m:F

    .line 386
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 389
    move-result v2

    .line 390
    if-eqz v2, :cond_18

    .line 392
    goto :goto_9

    .line 393
    :cond_18
    iget v4, p0, Landroidx/constraintlayout/motion/widget/n;->m:F

    .line 395
    :goto_9
    invoke-virtual {v3, p2, v4}, Landroidx/constraintlayout/core/motion/utils/o;->g(IF)V

    .line 398
    goto/16 :goto_0

    .line 400
    :pswitch_8
    iget v2, p0, Landroidx/constraintlayout/motion/widget/n;->B:F

    .line 402
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 405
    move-result v2

    .line 406
    if-eqz v2, :cond_19

    .line 408
    goto :goto_a

    .line 409
    :cond_19
    iget v5, p0, Landroidx/constraintlayout/motion/widget/n;->B:F

    .line 411
    :goto_a
    invoke-virtual {v3, p2, v5}, Landroidx/constraintlayout/core/motion/utils/o;->g(IF)V

    .line 414
    goto/16 :goto_0

    .line 416
    :pswitch_9
    iget v2, p0, Landroidx/constraintlayout/motion/widget/n;->s:F

    .line 418
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 421
    move-result v2

    .line 422
    if-eqz v2, :cond_1a

    .line 424
    goto :goto_b

    .line 425
    :cond_1a
    iget v5, p0, Landroidx/constraintlayout/motion/widget/n;->s:F

    .line 427
    :goto_b
    invoke-virtual {v3, p2, v5}, Landroidx/constraintlayout/core/motion/utils/o;->g(IF)V

    .line 430
    goto/16 :goto_0

    .line 432
    :pswitch_a
    iget v2, p0, Landroidx/constraintlayout/motion/widget/n;->r:F

    .line 434
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 437
    move-result v2

    .line 438
    if-eqz v2, :cond_1b

    .line 440
    goto :goto_c

    .line 441
    :cond_1b
    iget v5, p0, Landroidx/constraintlayout/motion/widget/n;->r:F

    .line 443
    :goto_c
    invoke-virtual {v3, p2, v5}, Landroidx/constraintlayout/core/motion/utils/o;->g(IF)V

    .line 446
    goto/16 :goto_0

    .line 448
    :pswitch_b
    iget v2, p0, Landroidx/constraintlayout/motion/widget/n;->q:F

    .line 450
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 453
    move-result v2

    .line 454
    if-eqz v2, :cond_1c

    .line 456
    goto :goto_d

    .line 457
    :cond_1c
    iget v5, p0, Landroidx/constraintlayout/motion/widget/n;->q:F

    .line 459
    :goto_d
    invoke-virtual {v3, p2, v5}, Landroidx/constraintlayout/core/motion/utils/o;->g(IF)V

    .line 462
    goto/16 :goto_0

    .line 464
    :pswitch_c
    iget v2, p0, Landroidx/constraintlayout/motion/widget/n;->a:F

    .line 466
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 469
    move-result v2

    .line 470
    if-eqz v2, :cond_1d

    .line 472
    goto :goto_e

    .line 473
    :cond_1d
    iget v5, p0, Landroidx/constraintlayout/motion/widget/n;->a:F

    .line 475
    :goto_e
    invoke-virtual {v3, p2, v5}, Landroidx/constraintlayout/core/motion/utils/o;->g(IF)V

    .line 478
    goto/16 :goto_0

    .line 480
    :pswitch_d
    iget v2, p0, Landroidx/constraintlayout/motion/widget/n;->l:F

    .line 482
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 485
    move-result v2

    .line 486
    if-eqz v2, :cond_1e

    .line 488
    goto :goto_f

    .line 489
    :cond_1e
    iget v5, p0, Landroidx/constraintlayout/motion/widget/n;->l:F

    .line 491
    :goto_f
    invoke-virtual {v3, p2, v5}, Landroidx/constraintlayout/core/motion/utils/o;->g(IF)V

    .line 494
    goto/16 :goto_0

    .line 496
    :cond_1f
    return-void

    .line 42
    :sswitch_data_0
    .sparse-switch
        -0x4a771f66 -> :sswitch_d
        -0x4a771f65 -> :sswitch_c
        -0x490b9c39 -> :sswitch_b
        -0x490b9c38 -> :sswitch_a
        -0x490b9c37 -> :sswitch_9
        -0x3bab3dd3 -> :sswitch_8
        -0x3621dfb2 -> :sswitch_7
        -0x3621dfb1 -> :sswitch_6
        -0x2d5a2d1e -> :sswitch_5
        -0x2d5a2d1d -> :sswitch_4
        -0x266f082 -> :sswitch_3
        -0x42d1a3 -> :sswitch_2
        0x2382115 -> :sswitch_1
        0x589b15e -> :sswitch_0
    .end sparse-switch

    .line 218
    :pswitch_data_0
    .packed-switch 0x0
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

.method public b(Landroid/view/View;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 4
    move-result v0

    .line 5
    iput v0, p0, Landroidx/constraintlayout/motion/widget/n;->c:I

    .line 7
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    const/4 v0, 0x0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getAlpha()F

    .line 18
    move-result v0

    .line 19
    :goto_0
    iput v0, p0, Landroidx/constraintlayout/motion/widget/n;->h:F

    .line 21
    const/4 v0, 0x0

    .line 22
    iput-boolean v0, p0, Landroidx/constraintlayout/motion/widget/n;->i:Z

    .line 24
    invoke-virtual {p1}, Landroid/view/View;->getElevation()F

    .line 27
    move-result v0

    .line 28
    iput v0, p0, Landroidx/constraintlayout/motion/widget/n;->j:F

    .line 30
    invoke-virtual {p1}, Landroid/view/View;->getRotation()F

    .line 33
    move-result v0

    .line 34
    iput v0, p0, Landroidx/constraintlayout/motion/widget/n;->k:F

    .line 36
    invoke-virtual {p1}, Landroid/view/View;->getRotationX()F

    .line 39
    move-result v0

    .line 40
    iput v0, p0, Landroidx/constraintlayout/motion/widget/n;->l:F

    .line 42
    invoke-virtual {p1}, Landroid/view/View;->getRotationY()F

    .line 45
    move-result v0

    .line 46
    iput v0, p0, Landroidx/constraintlayout/motion/widget/n;->a:F

    .line 48
    invoke-virtual {p1}, Landroid/view/View;->getScaleX()F

    .line 51
    move-result v0

    .line 52
    iput v0, p0, Landroidx/constraintlayout/motion/widget/n;->m:F

    .line 54
    invoke-virtual {p1}, Landroid/view/View;->getScaleY()F

    .line 57
    move-result v0

    .line 58
    iput v0, p0, Landroidx/constraintlayout/motion/widget/n;->n:F

    .line 60
    invoke-virtual {p1}, Landroid/view/View;->getPivotX()F

    .line 63
    move-result v0

    .line 64
    iput v0, p0, Landroidx/constraintlayout/motion/widget/n;->o:F

    .line 66
    invoke-virtual {p1}, Landroid/view/View;->getPivotY()F

    .line 69
    move-result v0

    .line 70
    iput v0, p0, Landroidx/constraintlayout/motion/widget/n;->p:F

    .line 72
    invoke-virtual {p1}, Landroid/view/View;->getTranslationX()F

    .line 75
    move-result v0

    .line 76
    iput v0, p0, Landroidx/constraintlayout/motion/widget/n;->q:F

    .line 78
    invoke-virtual {p1}, Landroid/view/View;->getTranslationY()F

    .line 81
    move-result v0

    .line 82
    iput v0, p0, Landroidx/constraintlayout/motion/widget/n;->r:F

    .line 84
    invoke-virtual {p1}, Landroid/view/View;->getTranslationZ()F

    .line 87
    move-result p1

    .line 88
    iput p1, p0, Landroidx/constraintlayout/motion/widget/n;->s:F

    .line 90
    return-void
.end method

.method public c(Landroidx/constraintlayout/widget/e$a;)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/constraintlayout/widget/e$a;->c:Landroidx/constraintlayout/widget/e$d;

    .line 3
    iget v1, v0, Landroidx/constraintlayout/widget/e$d;->c:I

    .line 5
    iput v1, p0, Landroidx/constraintlayout/motion/widget/n;->b:I

    .line 7
    iget v2, v0, Landroidx/constraintlayout/widget/e$d;->b:I

    .line 9
    iput v2, p0, Landroidx/constraintlayout/motion/widget/n;->c:I

    .line 11
    if-eqz v2, :cond_0

    .line 13
    if-nez v1, :cond_0

    .line 15
    const/4 v0, 0x0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget v0, v0, Landroidx/constraintlayout/widget/e$d;->d:F

    .line 19
    :goto_0
    iput v0, p0, Landroidx/constraintlayout/motion/widget/n;->h:F

    .line 21
    iget-object v0, p1, Landroidx/constraintlayout/widget/e$a;->f:Landroidx/constraintlayout/widget/e$e;

    .line 23
    iget-boolean v1, v0, Landroidx/constraintlayout/widget/e$e;->m:Z

    .line 25
    iput-boolean v1, p0, Landroidx/constraintlayout/motion/widget/n;->i:Z

    .line 27
    iget v1, v0, Landroidx/constraintlayout/widget/e$e;->n:F

    .line 29
    iput v1, p0, Landroidx/constraintlayout/motion/widget/n;->j:F

    .line 31
    iget v1, v0, Landroidx/constraintlayout/widget/e$e;->b:F

    .line 33
    iput v1, p0, Landroidx/constraintlayout/motion/widget/n;->k:F

    .line 35
    iget v1, v0, Landroidx/constraintlayout/widget/e$e;->c:F

    .line 37
    iput v1, p0, Landroidx/constraintlayout/motion/widget/n;->l:F

    .line 39
    iget v1, v0, Landroidx/constraintlayout/widget/e$e;->d:F

    .line 41
    iput v1, p0, Landroidx/constraintlayout/motion/widget/n;->a:F

    .line 43
    iget v1, v0, Landroidx/constraintlayout/widget/e$e;->e:F

    .line 45
    iput v1, p0, Landroidx/constraintlayout/motion/widget/n;->m:F

    .line 47
    iget v1, v0, Landroidx/constraintlayout/widget/e$e;->f:F

    .line 49
    iput v1, p0, Landroidx/constraintlayout/motion/widget/n;->n:F

    .line 51
    iget v1, v0, Landroidx/constraintlayout/widget/e$e;->g:F

    .line 53
    iput v1, p0, Landroidx/constraintlayout/motion/widget/n;->o:F

    .line 55
    iget v1, v0, Landroidx/constraintlayout/widget/e$e;->h:F

    .line 57
    iput v1, p0, Landroidx/constraintlayout/motion/widget/n;->p:F

    .line 59
    iget v1, v0, Landroidx/constraintlayout/widget/e$e;->j:F

    .line 61
    iput v1, p0, Landroidx/constraintlayout/motion/widget/n;->q:F

    .line 63
    iget v1, v0, Landroidx/constraintlayout/widget/e$e;->k:F

    .line 65
    iput v1, p0, Landroidx/constraintlayout/motion/widget/n;->r:F

    .line 67
    iget v0, v0, Landroidx/constraintlayout/widget/e$e;->l:F

    .line 69
    iput v0, p0, Landroidx/constraintlayout/motion/widget/n;->s:F

    .line 71
    iget-object v0, p1, Landroidx/constraintlayout/widget/e$a;->d:Landroidx/constraintlayout/widget/e$c;

    .line 73
    iget-object v0, v0, Landroidx/constraintlayout/widget/e$c;->d:Ljava/lang/String;

    .line 75
    invoke-static {v0}, Landroidx/constraintlayout/core/motion/utils/d;->c(Ljava/lang/String;)Landroidx/constraintlayout/core/motion/utils/d;

    .line 78
    move-result-object v0

    .line 79
    iput-object v0, p0, Landroidx/constraintlayout/motion/widget/n;->t:Landroidx/constraintlayout/core/motion/utils/d;

    .line 81
    iget-object v0, p1, Landroidx/constraintlayout/widget/e$a;->d:Landroidx/constraintlayout/widget/e$c;

    .line 83
    iget v1, v0, Landroidx/constraintlayout/widget/e$c;->i:F

    .line 85
    iput v1, p0, Landroidx/constraintlayout/motion/widget/n;->A:F

    .line 87
    iget v1, v0, Landroidx/constraintlayout/widget/e$c;->f:I

    .line 89
    iput v1, p0, Landroidx/constraintlayout/motion/widget/n;->u:I

    .line 91
    iget v0, v0, Landroidx/constraintlayout/widget/e$c;->b:I

    .line 93
    iput v0, p0, Landroidx/constraintlayout/motion/widget/n;->C:I

    .line 95
    iget-object v0, p1, Landroidx/constraintlayout/widget/e$a;->c:Landroidx/constraintlayout/widget/e$d;

    .line 97
    iget v0, v0, Landroidx/constraintlayout/widget/e$d;->e:F

    .line 99
    iput v0, p0, Landroidx/constraintlayout/motion/widget/n;->B:F

    .line 101
    iget-object v0, p1, Landroidx/constraintlayout/widget/e$a;->g:Ljava/util/HashMap;

    .line 103
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 106
    move-result-object v0

    .line 107
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 110
    move-result-object v0

    .line 111
    :cond_1
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 114
    move-result v1

    .line 115
    if-eqz v1, :cond_2

    .line 117
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 120
    move-result-object v1

    .line 121
    check-cast v1, Ljava/lang/String;

    .line 123
    iget-object v2, p1, Landroidx/constraintlayout/widget/e$a;->g:Ljava/util/HashMap;

    .line 125
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    move-result-object v2

    .line 129
    check-cast v2, Landroidx/constraintlayout/widget/a;

    .line 131
    invoke-virtual {v2}, Landroidx/constraintlayout/widget/a;->n()Z

    .line 134
    move-result v3

    .line 135
    if-eqz v3, :cond_1

    .line 137
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/n;->d:Ljava/util/LinkedHashMap;

    .line 139
    invoke-virtual {v3, v1, v2}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    goto :goto_1

    .line 143
    :cond_2
    return-void
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Landroidx/constraintlayout/motion/widget/n;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/motion/widget/n;->d(Landroidx/constraintlayout/motion/widget/n;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public d(Landroidx/constraintlayout/motion/widget/n;)I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/motion/widget/n;->v:F

    .line 3
    iget p1, p1, Landroidx/constraintlayout/motion/widget/n;->v:F

    .line 5
    invoke-static {v0, p1}, Ljava/lang/Float;->compare(FF)I

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method f(Landroidx/constraintlayout/motion/widget/n;Ljava/util/HashSet;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/constraintlayout/motion/widget/n;",
            "Ljava/util/HashSet<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/motion/widget/n;->h:F

    .line 3
    iget v1, p1, Landroidx/constraintlayout/motion/widget/n;->h:F

    .line 5
    invoke-direct {p0, v0, v1}, Landroidx/constraintlayout/motion/widget/n;->e(FF)Z

    .line 8
    move-result v0

    .line 9
    const-string v1, "alpha"

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-virtual {p2, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 16
    :cond_0
    iget v0, p0, Landroidx/constraintlayout/motion/widget/n;->j:F

    .line 18
    iget v2, p1, Landroidx/constraintlayout/motion/widget/n;->j:F

    .line 20
    invoke-direct {p0, v0, v2}, Landroidx/constraintlayout/motion/widget/n;->e(FF)Z

    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 26
    const-string v0, "elevation"

    .line 28
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 31
    :cond_1
    iget v0, p0, Landroidx/constraintlayout/motion/widget/n;->c:I

    .line 33
    iget v2, p1, Landroidx/constraintlayout/motion/widget/n;->c:I

    .line 35
    if-eq v0, v2, :cond_3

    .line 37
    iget v3, p0, Landroidx/constraintlayout/motion/widget/n;->b:I

    .line 39
    if-nez v3, :cond_3

    .line 41
    if-eqz v0, :cond_2

    .line 43
    if-nez v2, :cond_3

    .line 45
    :cond_2
    invoke-virtual {p2, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 48
    :cond_3
    iget v0, p0, Landroidx/constraintlayout/motion/widget/n;->k:F

    .line 50
    iget v1, p1, Landroidx/constraintlayout/motion/widget/n;->k:F

    .line 52
    invoke-direct {p0, v0, v1}, Landroidx/constraintlayout/motion/widget/n;->e(FF)Z

    .line 55
    move-result v0

    .line 56
    if-eqz v0, :cond_4

    .line 58
    const-string v0, "rotation"

    .line 60
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 63
    :cond_4
    iget v0, p0, Landroidx/constraintlayout/motion/widget/n;->A:F

    .line 65
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 68
    move-result v0

    .line 69
    if-eqz v0, :cond_5

    .line 71
    iget v0, p1, Landroidx/constraintlayout/motion/widget/n;->A:F

    .line 73
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 76
    move-result v0

    .line 77
    if-nez v0, :cond_6

    .line 79
    :cond_5
    const-string v0, "transitionPathRotate"

    .line 81
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 84
    :cond_6
    iget v0, p0, Landroidx/constraintlayout/motion/widget/n;->B:F

    .line 86
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 89
    move-result v0

    .line 90
    if-eqz v0, :cond_7

    .line 92
    iget v0, p1, Landroidx/constraintlayout/motion/widget/n;->B:F

    .line 94
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 97
    move-result v0

    .line 98
    if-nez v0, :cond_8

    .line 100
    :cond_7
    const-string v0, "progress"

    .line 102
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 105
    :cond_8
    iget v0, p0, Landroidx/constraintlayout/motion/widget/n;->l:F

    .line 107
    iget v1, p1, Landroidx/constraintlayout/motion/widget/n;->l:F

    .line 109
    invoke-direct {p0, v0, v1}, Landroidx/constraintlayout/motion/widget/n;->e(FF)Z

    .line 112
    move-result v0

    .line 113
    if-eqz v0, :cond_9

    .line 115
    const-string v0, "rotationX"

    .line 117
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 120
    :cond_9
    iget v0, p0, Landroidx/constraintlayout/motion/widget/n;->a:F

    .line 122
    iget v1, p1, Landroidx/constraintlayout/motion/widget/n;->a:F

    .line 124
    invoke-direct {p0, v0, v1}, Landroidx/constraintlayout/motion/widget/n;->e(FF)Z

    .line 127
    move-result v0

    .line 128
    if-eqz v0, :cond_a

    .line 130
    const-string v0, "rotationY"

    .line 132
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 135
    :cond_a
    iget v0, p0, Landroidx/constraintlayout/motion/widget/n;->o:F

    .line 137
    iget v1, p1, Landroidx/constraintlayout/motion/widget/n;->o:F

    .line 139
    invoke-direct {p0, v0, v1}, Landroidx/constraintlayout/motion/widget/n;->e(FF)Z

    .line 142
    move-result v0

    .line 143
    if-eqz v0, :cond_b

    .line 145
    const-string v0, "transformPivotX"

    .line 147
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 150
    :cond_b
    iget v0, p0, Landroidx/constraintlayout/motion/widget/n;->p:F

    .line 152
    iget v1, p1, Landroidx/constraintlayout/motion/widget/n;->p:F

    .line 154
    invoke-direct {p0, v0, v1}, Landroidx/constraintlayout/motion/widget/n;->e(FF)Z

    .line 157
    move-result v0

    .line 158
    if-eqz v0, :cond_c

    .line 160
    const-string v0, "transformPivotY"

    .line 162
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 165
    :cond_c
    iget v0, p0, Landroidx/constraintlayout/motion/widget/n;->m:F

    .line 167
    iget v1, p1, Landroidx/constraintlayout/motion/widget/n;->m:F

    .line 169
    invoke-direct {p0, v0, v1}, Landroidx/constraintlayout/motion/widget/n;->e(FF)Z

    .line 172
    move-result v0

    .line 173
    if-eqz v0, :cond_d

    .line 175
    const-string v0, "scaleX"

    .line 177
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 180
    :cond_d
    iget v0, p0, Landroidx/constraintlayout/motion/widget/n;->n:F

    .line 182
    iget v1, p1, Landroidx/constraintlayout/motion/widget/n;->n:F

    .line 184
    invoke-direct {p0, v0, v1}, Landroidx/constraintlayout/motion/widget/n;->e(FF)Z

    .line 187
    move-result v0

    .line 188
    if-eqz v0, :cond_e

    .line 190
    const-string v0, "scaleY"

    .line 192
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 195
    :cond_e
    iget v0, p0, Landroidx/constraintlayout/motion/widget/n;->q:F

    .line 197
    iget v1, p1, Landroidx/constraintlayout/motion/widget/n;->q:F

    .line 199
    invoke-direct {p0, v0, v1}, Landroidx/constraintlayout/motion/widget/n;->e(FF)Z

    .line 202
    move-result v0

    .line 203
    if-eqz v0, :cond_f

    .line 205
    const-string v0, "translationX"

    .line 207
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 210
    :cond_f
    iget v0, p0, Landroidx/constraintlayout/motion/widget/n;->r:F

    .line 212
    iget v1, p1, Landroidx/constraintlayout/motion/widget/n;->r:F

    .line 214
    invoke-direct {p0, v0, v1}, Landroidx/constraintlayout/motion/widget/n;->e(FF)Z

    .line 217
    move-result v0

    .line 218
    if-eqz v0, :cond_10

    .line 220
    const-string v0, "translationY"

    .line 222
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 225
    :cond_10
    iget v0, p0, Landroidx/constraintlayout/motion/widget/n;->s:F

    .line 227
    iget p1, p1, Landroidx/constraintlayout/motion/widget/n;->s:F

    .line 229
    invoke-direct {p0, v0, p1}, Landroidx/constraintlayout/motion/widget/n;->e(FF)Z

    .line 232
    move-result p1

    .line 233
    if-eqz p1, :cond_11

    .line 235
    const-string p1, "translationZ"

    .line 237
    invoke-virtual {p2, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 240
    :cond_11
    return-void
.end method

.method g(Landroidx/constraintlayout/motion/widget/n;[Z[Ljava/lang/String;)V
    .locals 3

    .prologue
    .line 1
    const/4 p3, 0x0

    .line 2
    aget-boolean v0, p2, p3

    .line 4
    iget v1, p0, Landroidx/constraintlayout/motion/widget/n;->v:F

    .line 6
    iget v2, p1, Landroidx/constraintlayout/motion/widget/n;->v:F

    .line 8
    invoke-direct {p0, v1, v2}, Landroidx/constraintlayout/motion/widget/n;->e(FF)Z

    .line 11
    move-result v1

    .line 12
    or-int/2addr v0, v1

    .line 13
    aput-boolean v0, p2, p3

    .line 15
    const/4 p3, 0x1

    .line 16
    aget-boolean v0, p2, p3

    .line 18
    iget v1, p0, Landroidx/constraintlayout/motion/widget/n;->w:F

    .line 20
    iget v2, p1, Landroidx/constraintlayout/motion/widget/n;->w:F

    .line 22
    invoke-direct {p0, v1, v2}, Landroidx/constraintlayout/motion/widget/n;->e(FF)Z

    .line 25
    move-result v1

    .line 26
    or-int/2addr v0, v1

    .line 27
    aput-boolean v0, p2, p3

    .line 29
    const/4 p3, 0x2

    .line 30
    aget-boolean v0, p2, p3

    .line 32
    iget v1, p0, Landroidx/constraintlayout/motion/widget/n;->x:F

    .line 34
    iget v2, p1, Landroidx/constraintlayout/motion/widget/n;->x:F

    .line 36
    invoke-direct {p0, v1, v2}, Landroidx/constraintlayout/motion/widget/n;->e(FF)Z

    .line 39
    move-result v1

    .line 40
    or-int/2addr v0, v1

    .line 41
    aput-boolean v0, p2, p3

    .line 43
    const/4 p3, 0x3

    .line 44
    aget-boolean v0, p2, p3

    .line 46
    iget v1, p0, Landroidx/constraintlayout/motion/widget/n;->y:F

    .line 48
    iget v2, p1, Landroidx/constraintlayout/motion/widget/n;->y:F

    .line 50
    invoke-direct {p0, v1, v2}, Landroidx/constraintlayout/motion/widget/n;->e(FF)Z

    .line 53
    move-result v1

    .line 54
    or-int/2addr v0, v1

    .line 55
    aput-boolean v0, p2, p3

    .line 57
    const/4 p3, 0x4

    .line 58
    aget-boolean v0, p2, p3

    .line 60
    iget v1, p0, Landroidx/constraintlayout/motion/widget/n;->z:F

    .line 62
    iget p1, p1, Landroidx/constraintlayout/motion/widget/n;->z:F

    .line 64
    invoke-direct {p0, v1, p1}, Landroidx/constraintlayout/motion/widget/n;->e(FF)Z

    .line 67
    move-result p1

    .line 68
    or-int/2addr p1, v0

    .line 69
    aput-boolean p1, p2, p3

    .line 71
    return-void
.end method

.method h([D[I)V
    .locals 22

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p2

    .line 5
    iget v2, v0, Landroidx/constraintlayout/motion/widget/n;->v:F

    .line 7
    iget v3, v0, Landroidx/constraintlayout/motion/widget/n;->w:F

    .line 9
    iget v4, v0, Landroidx/constraintlayout/motion/widget/n;->x:F

    .line 11
    iget v5, v0, Landroidx/constraintlayout/motion/widget/n;->y:F

    .line 13
    iget v6, v0, Landroidx/constraintlayout/motion/widget/n;->z:F

    .line 15
    iget v7, v0, Landroidx/constraintlayout/motion/widget/n;->h:F

    .line 17
    iget v8, v0, Landroidx/constraintlayout/motion/widget/n;->j:F

    .line 19
    iget v9, v0, Landroidx/constraintlayout/motion/widget/n;->k:F

    .line 21
    iget v10, v0, Landroidx/constraintlayout/motion/widget/n;->l:F

    .line 23
    iget v11, v0, Landroidx/constraintlayout/motion/widget/n;->a:F

    .line 25
    iget v12, v0, Landroidx/constraintlayout/motion/widget/n;->m:F

    .line 27
    iget v13, v0, Landroidx/constraintlayout/motion/widget/n;->n:F

    .line 29
    iget v14, v0, Landroidx/constraintlayout/motion/widget/n;->o:F

    .line 31
    iget v15, v0, Landroidx/constraintlayout/motion/widget/n;->p:F

    .line 33
    move/from16 v16, v2

    .line 35
    iget v2, v0, Landroidx/constraintlayout/motion/widget/n;->q:F

    .line 37
    move/from16 v17, v2

    .line 39
    iget v2, v0, Landroidx/constraintlayout/motion/widget/n;->r:F

    .line 41
    move/from16 v18, v2

    .line 43
    iget v2, v0, Landroidx/constraintlayout/motion/widget/n;->s:F

    .line 45
    move/from16 v19, v2

    .line 47
    iget v2, v0, Landroidx/constraintlayout/motion/widget/n;->A:F

    .line 49
    const/16 v0, 0x12

    .line 51
    move/from16 v20, v2

    .line 53
    new-array v2, v0, [F

    .line 55
    const/16 v21, 0x0

    .line 57
    aput v16, v2, v21

    .line 59
    const/16 v16, 0x1

    .line 61
    aput v3, v2, v16

    .line 63
    const/4 v3, 0x2

    .line 64
    aput v4, v2, v3

    .line 66
    const/4 v3, 0x3

    .line 67
    aput v5, v2, v3

    .line 69
    const/4 v3, 0x4

    .line 70
    aput v6, v2, v3

    .line 72
    const/4 v3, 0x5

    .line 73
    aput v7, v2, v3

    .line 75
    const/4 v3, 0x6

    .line 76
    aput v8, v2, v3

    .line 78
    const/4 v3, 0x7

    .line 79
    aput v9, v2, v3

    .line 81
    const/16 v3, 0x8

    .line 83
    aput v10, v2, v3

    .line 85
    const/16 v3, 0x9

    .line 87
    aput v11, v2, v3

    .line 89
    const/16 v3, 0xa

    .line 91
    aput v12, v2, v3

    .line 93
    const/16 v3, 0xb

    .line 95
    aput v13, v2, v3

    .line 97
    const/16 v3, 0xc

    .line 99
    aput v14, v2, v3

    .line 101
    const/16 v3, 0xd

    .line 103
    aput v15, v2, v3

    .line 105
    const/16 v3, 0xe

    .line 107
    aput v17, v2, v3

    .line 109
    const/16 v3, 0xf

    .line 111
    aput v18, v2, v3

    .line 113
    const/16 v3, 0x10

    .line 115
    aput v19, v2, v3

    .line 117
    const/16 v3, 0x11

    .line 119
    aput v20, v2, v3

    .line 121
    move/from16 v3, v21

    .line 123
    :goto_0
    array-length v4, v1

    .line 124
    if-ge v3, v4, :cond_1

    .line 126
    aget v4, v1, v3

    .line 128
    if-ge v4, v0, :cond_0

    .line 130
    add-int/lit8 v5, v21, 0x1

    .line 132
    aget v4, v2, v4

    .line 134
    float-to-double v6, v4

    .line 135
    aput-wide v6, p1, v21

    .line 137
    move/from16 v21, v5

    .line 139
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 141
    goto :goto_0

    .line 142
    :cond_1
    return-void
.end method

.method i(Ljava/lang/String;[DI)I
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/n;->d:Ljava/util/LinkedHashMap;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/constraintlayout/widget/a;

    .line 9
    invoke-virtual {p1}, Landroidx/constraintlayout/widget/a;->p()I

    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    if-ne v0, v1, :cond_0

    .line 16
    invoke-virtual {p1}, Landroidx/constraintlayout/widget/a;->k()F

    .line 19
    move-result p1

    .line 20
    float-to-double v2, p1

    .line 21
    aput-wide v2, p2, p3

    .line 23
    return v1

    .line 24
    :cond_0
    invoke-virtual {p1}, Landroidx/constraintlayout/widget/a;->p()I

    .line 27
    move-result v0

    .line 28
    new-array v1, v0, [F

    .line 30
    invoke-virtual {p1, v1}, Landroidx/constraintlayout/widget/a;->l([F)V

    .line 33
    const/4 p1, 0x0

    .line 34
    :goto_0
    if-ge p1, v0, :cond_1

    .line 36
    add-int/lit8 v2, p3, 0x1

    .line 38
    aget v3, v1, p1

    .line 40
    float-to-double v3, v3

    .line 41
    aput-wide v3, p2, p3

    .line 43
    add-int/lit8 p1, p1, 0x1

    .line 45
    move p3, v2

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    return v0
.end method

.method j(Ljava/lang/String;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/n;->d:Ljava/util/LinkedHashMap;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/constraintlayout/widget/a;

    .line 9
    invoke-virtual {p1}, Landroidx/constraintlayout/widget/a;->p()I

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method k(Ljava/lang/String;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/n;->d:Ljava/util/LinkedHashMap;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/AbstractMap;->containsKey(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method l(FFFF)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/motion/widget/n;->w:F

    .line 3
    iput p2, p0, Landroidx/constraintlayout/motion/widget/n;->x:F

    .line 5
    iput p3, p0, Landroidx/constraintlayout/motion/widget/n;->y:F

    .line 7
    iput p4, p0, Landroidx/constraintlayout/motion/widget/n;->z:F

    .line 9
    return-void
.end method

.method public m(Landroid/graphics/Rect;Landroid/view/View;IF)V
    .locals 3

    .prologue
    .line 1
    iget v0, p1, Landroid/graphics/Rect;->left:I

    .line 3
    int-to-float v0, v0

    .line 4
    iget v1, p1, Landroid/graphics/Rect;->top:I

    .line 6
    int-to-float v1, v1

    .line 7
    invoke-virtual {p1}, Landroid/graphics/Rect;->width()I

    .line 10
    move-result v2

    .line 11
    int-to-float v2, v2

    .line 12
    invoke-virtual {p1}, Landroid/graphics/Rect;->height()I

    .line 15
    move-result p1

    .line 16
    int-to-float p1, p1

    .line 17
    invoke-virtual {p0, v0, v1, v2, p1}, Landroidx/constraintlayout/motion/widget/n;->l(FFFF)V

    .line 20
    invoke-virtual {p0, p2}, Landroidx/constraintlayout/motion/widget/n;->b(Landroid/view/View;)V

    .line 23
    const/high16 p1, 0x7fc00000    # Float.NaN

    .line 25
    iput p1, p0, Landroidx/constraintlayout/motion/widget/n;->o:F

    .line 27
    iput p1, p0, Landroidx/constraintlayout/motion/widget/n;->p:F

    .line 29
    const/4 p1, 0x1

    .line 30
    const/high16 p2, 0x42b40000    # 90.0f

    .line 32
    if-eq p3, p1, :cond_1

    .line 34
    const/4 p1, 0x2

    .line 35
    if-eq p3, p1, :cond_0

    .line 37
    return-void

    .line 38
    :cond_0
    add-float/2addr p4, p2

    .line 39
    iput p4, p0, Landroidx/constraintlayout/motion/widget/n;->k:F

    .line 41
    return-void

    .line 42
    :cond_1
    sub-float/2addr p4, p2

    .line 43
    iput p4, p0, Landroidx/constraintlayout/motion/widget/n;->k:F

    .line 45
    return-void
.end method

.method public n(Landroid/graphics/Rect;Landroidx/constraintlayout/widget/e;II)V
    .locals 3

    .prologue
    .line 1
    iget v0, p1, Landroid/graphics/Rect;->left:I

    .line 3
    int-to-float v0, v0

    .line 4
    iget v1, p1, Landroid/graphics/Rect;->top:I

    .line 6
    int-to-float v1, v1

    .line 7
    invoke-virtual {p1}, Landroid/graphics/Rect;->width()I

    .line 10
    move-result v2

    .line 11
    int-to-float v2, v2

    .line 12
    invoke-virtual {p1}, Landroid/graphics/Rect;->height()I

    .line 15
    move-result p1

    .line 16
    int-to-float p1, p1

    .line 17
    invoke-virtual {p0, v0, v1, v2, p1}, Landroidx/constraintlayout/motion/widget/n;->l(FFFF)V

    .line 20
    invoke-virtual {p2, p4}, Landroidx/constraintlayout/widget/e;->q0(I)Landroidx/constraintlayout/widget/e$a;

    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/motion/widget/n;->c(Landroidx/constraintlayout/widget/e$a;)V

    .line 27
    const/4 p1, 0x1

    .line 28
    const/high16 p2, 0x42b40000    # 90.0f

    .line 30
    if-eq p3, p1, :cond_2

    .line 32
    const/4 p1, 0x2

    .line 33
    if-eq p3, p1, :cond_0

    .line 35
    const/4 p1, 0x3

    .line 36
    if-eq p3, p1, :cond_2

    .line 38
    const/4 p1, 0x4

    .line 39
    if-eq p3, p1, :cond_0

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    iget p1, p0, Landroidx/constraintlayout/motion/widget/n;->k:F

    .line 44
    add-float/2addr p1, p2

    .line 45
    iput p1, p0, Landroidx/constraintlayout/motion/widget/n;->k:F

    .line 47
    const/high16 p2, 0x43340000    # 180.0f

    .line 49
    cmpl-float p2, p1, p2

    .line 51
    if-lez p2, :cond_1

    .line 53
    const/high16 p2, 0x43b40000    # 360.0f

    .line 55
    sub-float/2addr p1, p2

    .line 56
    iput p1, p0, Landroidx/constraintlayout/motion/widget/n;->k:F

    .line 58
    :cond_1
    :goto_0
    return-void

    .line 59
    :cond_2
    iget p1, p0, Landroidx/constraintlayout/motion/widget/n;->k:F

    .line 61
    sub-float/2addr p1, p2

    .line 62
    iput p1, p0, Landroidx/constraintlayout/motion/widget/n;->k:F

    .line 64
    return-void
.end method

.method public o(Landroid/view/View;)V
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getX()F

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getY()F

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 12
    move-result v2

    .line 13
    int-to-float v2, v2

    .line 14
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 17
    move-result v3

    .line 18
    int-to-float v3, v3

    .line 19
    invoke-virtual {p0, v0, v1, v2, v3}, Landroidx/constraintlayout/motion/widget/n;->l(FFFF)V

    .line 22
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/motion/widget/n;->b(Landroid/view/View;)V

    .line 25
    return-void
.end method
