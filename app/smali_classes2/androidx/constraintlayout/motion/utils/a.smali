.class public Landroidx/constraintlayout/motion/utils/a;
.super Ljava/lang/Object;
.source "CustomSupport.java"


# static fields
.field private static final a:Ljava/lang/String;

.field private static final b:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "CustomSupport"

    sput-object v0, Landroidx/constraintlayout/motion/utils/a;->a:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method private static a(I)I
    .locals 1

    .prologue
    .line 1
    shr-int/lit8 v0, p0, 0x1f

    .line 3
    not-int v0, v0

    .line 4
    and-int/2addr p0, v0

    .line 5
    add-int/lit16 p0, p0, -0xff

    .line 7
    shr-int/lit8 v0, p0, 0x1f

    .line 9
    and-int/2addr p0, v0

    .line 10
    add-int/lit16 p0, p0, 0xff

    .line 12
    return p0
.end method

.method public static b(Landroidx/constraintlayout/widget/a;Landroid/view/View;[F)V
    .locals 13

    .prologue
    .line 1
    const-string v0, "unable to interpolate strings "

    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    move-result-object v1

    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 9
    const-string v3, "set"

    .line 11
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    invoke-virtual {p0}, Landroidx/constraintlayout/widget/a;->h()Ljava/lang/String;

    .line 17
    move-result-object v3

    .line 18
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    move-result-object v2

    .line 25
    :try_start_0
    sget-object v3, Landroidx/constraintlayout/motion/utils/a$a;->a:[I

    .line 27
    invoke-virtual {p0}, Landroidx/constraintlayout/widget/a;->j()Landroidx/constraintlayout/widget/a$a;

    .line 30
    move-result-object v4

    .line 31
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 34
    move-result v4

    .line 35
    aget v3, v3, v4
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    const/4 v4, 0x3

    .line 38
    const/4 v5, 0x2

    .line 39
    sget-object v6, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 41
    sget-object v7, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 43
    const/4 v8, 0x1

    .line 44
    const-wide v9, 0x3fdd1745d1745d17L    # 0.45454545454545453

    .line 49
    const/4 v11, 0x0

    .line 50
    const/high16 v12, 0x437f0000    # 255.0f

    .line 52
    packed-switch v3, :pswitch_data_0

    .line 55
    goto/16 :goto_1

    .line 57
    :pswitch_0
    :try_start_1
    filled-new-array {v7}, [Ljava/lang/Class;

    .line 60
    move-result-object p0

    .line 61
    invoke-virtual {v1, v2, p0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 64
    move-result-object p0

    .line 65
    aget p2, p2, v11

    .line 67
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 70
    move-result-object p2

    .line 71
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 74
    move-result-object p2

    .line 75
    invoke-virtual {p0, p1, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    return-void

    .line 79
    :pswitch_1
    sget-object p0, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 81
    filled-new-array {p0}, [Ljava/lang/Class;

    .line 84
    move-result-object p0

    .line 85
    invoke-virtual {v1, v2, p0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 88
    move-result-object p0

    .line 89
    aget p2, p2, v11

    .line 91
    const/high16 v0, 0x3f000000    # 0.5f

    .line 93
    cmpl-float p2, p2, v0

    .line 95
    if-lez p2, :cond_0

    .line 97
    goto :goto_0

    .line 98
    :cond_0
    move v8, v11

    .line 99
    :goto_0
    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 102
    move-result-object p2

    .line 103
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 106
    move-result-object p2

    .line 107
    invoke-virtual {p0, p1, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    return-void

    .line 111
    :pswitch_2
    new-instance p2, Ljava/lang/RuntimeException;

    .line 113
    new-instance v1, Ljava/lang/StringBuilder;

    .line 115
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 118
    invoke-virtual {p0}, Landroidx/constraintlayout/widget/a;->h()Ljava/lang/String;

    .line 121
    move-result-object p0

    .line 122
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 128
    move-result-object p0

    .line 129
    invoke-direct {p2, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 132
    throw p2

    .line 133
    :pswitch_3
    filled-new-array {v6}, [Ljava/lang/Class;

    .line 136
    move-result-object p0

    .line 137
    invoke-virtual {v1, v2, p0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 140
    move-result-object p0

    .line 141
    aget v0, p2, v11

    .line 143
    float-to-double v0, v0

    .line 144
    invoke-static {v0, v1, v9, v10}, Ljava/lang/Math;->pow(DD)D

    .line 147
    move-result-wide v0

    .line 148
    double-to-float v0, v0

    .line 149
    mul-float/2addr v0, v12

    .line 150
    float-to-int v0, v0

    .line 151
    invoke-static {v0}, Landroidx/constraintlayout/motion/utils/a;->a(I)I

    .line 154
    move-result v0

    .line 155
    aget v1, p2, v8

    .line 157
    float-to-double v1, v1

    .line 158
    invoke-static {v1, v2, v9, v10}, Ljava/lang/Math;->pow(DD)D

    .line 161
    move-result-wide v1

    .line 162
    double-to-float v1, v1

    .line 163
    mul-float/2addr v1, v12

    .line 164
    float-to-int v1, v1

    .line 165
    invoke-static {v1}, Landroidx/constraintlayout/motion/utils/a;->a(I)I

    .line 168
    move-result v1

    .line 169
    aget v2, p2, v5

    .line 171
    float-to-double v2, v2

    .line 172
    invoke-static {v2, v3, v9, v10}, Ljava/lang/Math;->pow(DD)D

    .line 175
    move-result-wide v2

    .line 176
    double-to-float v2, v2

    .line 177
    mul-float/2addr v2, v12

    .line 178
    float-to-int v2, v2

    .line 179
    invoke-static {v2}, Landroidx/constraintlayout/motion/utils/a;->a(I)I

    .line 182
    move-result v2

    .line 183
    aget p2, p2, v4

    .line 185
    mul-float/2addr p2, v12

    .line 186
    float-to-int p2, p2

    .line 187
    invoke-static {p2}, Landroidx/constraintlayout/motion/utils/a;->a(I)I

    .line 190
    move-result p2

    .line 191
    shl-int/lit8 p2, p2, 0x18

    .line 193
    shl-int/lit8 v0, v0, 0x10

    .line 195
    or-int/2addr p2, v0

    .line 196
    shl-int/lit8 v0, v1, 0x8

    .line 198
    or-int/2addr p2, v0

    .line 199
    or-int/2addr p2, v2

    .line 200
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 203
    move-result-object p2

    .line 204
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 207
    move-result-object p2

    .line 208
    invoke-virtual {p0, p1, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 211
    return-void

    .line 212
    :pswitch_4
    const-class p0, Landroid/graphics/drawable/Drawable;

    .line 214
    filled-new-array {p0}, [Ljava/lang/Class;

    .line 217
    move-result-object p0

    .line 218
    invoke-virtual {v1, v2, p0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 221
    move-result-object p0

    .line 222
    aget v0, p2, v11

    .line 224
    float-to-double v0, v0

    .line 225
    invoke-static {v0, v1, v9, v10}, Ljava/lang/Math;->pow(DD)D

    .line 228
    move-result-wide v0

    .line 229
    double-to-float v0, v0

    .line 230
    mul-float/2addr v0, v12

    .line 231
    float-to-int v0, v0

    .line 232
    invoke-static {v0}, Landroidx/constraintlayout/motion/utils/a;->a(I)I

    .line 235
    move-result v0

    .line 236
    aget v1, p2, v8

    .line 238
    float-to-double v1, v1

    .line 239
    invoke-static {v1, v2, v9, v10}, Ljava/lang/Math;->pow(DD)D

    .line 242
    move-result-wide v1

    .line 243
    double-to-float v1, v1

    .line 244
    mul-float/2addr v1, v12

    .line 245
    float-to-int v1, v1

    .line 246
    invoke-static {v1}, Landroidx/constraintlayout/motion/utils/a;->a(I)I

    .line 249
    move-result v1

    .line 250
    aget v2, p2, v5

    .line 252
    float-to-double v2, v2

    .line 253
    invoke-static {v2, v3, v9, v10}, Ljava/lang/Math;->pow(DD)D

    .line 256
    move-result-wide v2

    .line 257
    double-to-float v2, v2

    .line 258
    mul-float/2addr v2, v12

    .line 259
    float-to-int v2, v2

    .line 260
    invoke-static {v2}, Landroidx/constraintlayout/motion/utils/a;->a(I)I

    .line 263
    move-result v2

    .line 264
    aget p2, p2, v4

    .line 266
    mul-float/2addr p2, v12

    .line 267
    float-to-int p2, p2

    .line 268
    invoke-static {p2}, Landroidx/constraintlayout/motion/utils/a;->a(I)I

    .line 271
    move-result p2

    .line 272
    shl-int/lit8 p2, p2, 0x18

    .line 274
    shl-int/lit8 v0, v0, 0x10

    .line 276
    or-int/2addr p2, v0

    .line 277
    shl-int/lit8 v0, v1, 0x8

    .line 279
    or-int/2addr p2, v0

    .line 280
    or-int/2addr p2, v2

    .line 281
    new-instance v0, Landroid/graphics/drawable/ColorDrawable;

    .line 283
    invoke-direct {v0}, Landroid/graphics/drawable/ColorDrawable;-><init>()V

    .line 286
    invoke-virtual {v0, p2}, Landroid/graphics/drawable/ColorDrawable;->setColor(I)V

    .line 289
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 292
    move-result-object p2

    .line 293
    invoke-virtual {p0, p1, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 296
    return-void

    .line 297
    :pswitch_5
    filled-new-array {v7}, [Ljava/lang/Class;

    .line 300
    move-result-object p0

    .line 301
    invoke-virtual {v1, v2, p0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 304
    move-result-object p0

    .line 305
    aget p2, p2, v11

    .line 307
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 310
    move-result-object p2

    .line 311
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 314
    move-result-object p2

    .line 315
    invoke-virtual {p0, p1, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 318
    return-void

    .line 319
    :pswitch_6
    filled-new-array {v6}, [Ljava/lang/Class;

    .line 322
    move-result-object p0

    .line 323
    invoke-virtual {v1, v2, p0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 326
    move-result-object p0

    .line 327
    aget p2, p2, v11

    .line 329
    float-to-int p2, p2

    .line 330
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 333
    move-result-object p2

    .line 334
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 337
    move-result-object p2

    .line 338
    invoke-virtual {p0, p1, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/NoSuchMethodException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_1 .. :try_end_1} :catch_0

    .line 341
    return-void

    .line 342
    :catch_0
    invoke-static {p1}, Landroidx/constraintlayout/motion/widget/c;->k(Landroid/view/View;)Ljava/lang/String;

    .line 345
    goto :goto_1

    .line 346
    :catch_1
    invoke-static {p1}, Landroidx/constraintlayout/motion/widget/c;->k(Landroid/view/View;)Ljava/lang/String;

    .line 349
    goto :goto_1

    .line 350
    :catch_2
    invoke-static {p1}, Landroidx/constraintlayout/motion/widget/c;->k(Landroid/view/View;)Ljava/lang/String;

    .line 353
    :goto_1
    return-void

    .line 52
    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
