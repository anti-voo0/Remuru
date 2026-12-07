.class final Landroidx/core/content/res/g;
.super Ljava/lang/Object;
.source "GradientColorInflaterCompat.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/content/res/g$a;
    }
.end annotation


# static fields
.field private static final a:I = 0x0

.field private static final b:I = 0x1

.field private static final c:I = 0x2


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method private static a(Landroidx/core/content/res/g$a;IIZI)Landroidx/core/content/res/g$a;
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/l;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/l;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Landroidx/annotation/l;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    return-object p0

    .line 4
    :cond_0
    if-eqz p3, :cond_1

    .line 6
    new-instance p0, Landroidx/core/content/res/g$a;

    .line 8
    invoke-direct {p0, p1, p4, p2}, Landroidx/core/content/res/g$a;-><init>(III)V

    .line 11
    return-object p0

    .line 12
    :cond_1
    new-instance p0, Landroidx/core/content/res/g$a;

    .line 14
    invoke-direct {p0, p1, p2}, Landroidx/core/content/res/g$a;-><init>(II)V

    .line 17
    return-object p0
.end method

.method static b(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/content/res/Resources$Theme;)Landroid/graphics/Shader;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;,
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    .line 4
    move-result-object v0

    .line 5
    :goto_0
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x2

    .line 10
    if-eq v1, v2, :cond_0

    .line 12
    const/4 v3, 0x1

    .line 13
    if-eq v1, v3, :cond_0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    if-ne v1, v2, :cond_1

    .line 18
    invoke-static {p0, p1, v0, p2}, Landroidx/core/content/res/g;->c(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)Landroid/graphics/Shader;

    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_1
    new-instance p0, Lorg/xmlpull/v1/XmlPullParserException;

    .line 25
    const-string p1, "No start tag found"

    .line 27
    invoke-direct {p0, p1}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    .line 30
    throw p0
.end method

.method static c(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)Landroid/graphics/Shader;
    .locals 20
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lorg/xmlpull/v1/XmlPullParserException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    invoke-interface {v0}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 6
    move-result-object v1

    .line 7
    const-string v2, "gradient"

    .line 9
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_10

    .line 15
    sget-object v1, Lk1/a$j;->D:[I

    .line 17
    move-object/from16 v2, p0

    .line 19
    move-object/from16 v3, p2

    .line 21
    move-object/from16 v4, p3

    .line 23
    invoke-static {v2, v4, v3, v1}, Landroidx/core/content/res/n;->s(Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 26
    move-result-object v1

    .line 27
    sget v5, Lk1/a$j;->M:I

    .line 29
    const-string v6, "startX"

    .line 31
    invoke-static {v0, v6}, Landroidx/core/content/res/n;->r(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 34
    move-result v6

    .line 35
    const/4 v7, 0x0

    .line 36
    if-nez v6, :cond_0

    .line 38
    move v9, v7

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    invoke-virtual {v1, v5, v7}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 43
    move-result v5

    .line 44
    move v9, v5

    .line 45
    :goto_0
    sget v5, Lk1/a$j;->N:I

    .line 47
    const-string v6, "startY"

    .line 49
    invoke-static {v0, v6}, Landroidx/core/content/res/n;->r(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 52
    move-result v6

    .line 53
    if-nez v6, :cond_1

    .line 55
    move v10, v7

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    invoke-virtual {v1, v5, v7}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 60
    move-result v5

    .line 61
    move v10, v5

    .line 62
    :goto_1
    sget v5, Lk1/a$j;->O:I

    .line 64
    const-string v6, "endX"

    .line 66
    invoke-static {v0, v6}, Landroidx/core/content/res/n;->r(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 69
    move-result v6

    .line 70
    if-nez v6, :cond_2

    .line 72
    move v11, v7

    .line 73
    goto :goto_2

    .line 74
    :cond_2
    invoke-virtual {v1, v5, v7}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 77
    move-result v5

    .line 78
    move v11, v5

    .line 79
    :goto_2
    sget v5, Lk1/a$j;->P:I

    .line 81
    const-string v6, "endY"

    .line 83
    invoke-static {v0, v6}, Landroidx/core/content/res/n;->r(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 86
    move-result v6

    .line 87
    if-nez v6, :cond_3

    .line 89
    move v12, v7

    .line 90
    goto :goto_3

    .line 91
    :cond_3
    invoke-virtual {v1, v5, v7}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 94
    move-result v5

    .line 95
    move v12, v5

    .line 96
    :goto_3
    sget v5, Lk1/a$j;->H:I

    .line 98
    const-string v6, "centerX"

    .line 100
    invoke-static {v0, v6}, Landroidx/core/content/res/n;->r(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 103
    move-result v6

    .line 104
    if-nez v6, :cond_4

    .line 106
    move v14, v7

    .line 107
    goto :goto_4

    .line 108
    :cond_4
    invoke-virtual {v1, v5, v7}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 111
    move-result v5

    .line 112
    move v14, v5

    .line 113
    :goto_4
    sget v5, Lk1/a$j;->I:I

    .line 115
    const-string v6, "centerY"

    .line 117
    invoke-static {v0, v6}, Landroidx/core/content/res/n;->r(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 120
    move-result v6

    .line 121
    if-nez v6, :cond_5

    .line 123
    move v15, v7

    .line 124
    goto :goto_5

    .line 125
    :cond_5
    invoke-virtual {v1, v5, v7}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 128
    move-result v5

    .line 129
    move v15, v5

    .line 130
    :goto_5
    sget v5, Lk1/a$j;->G:I

    .line 132
    const-string v6, "type"

    .line 134
    invoke-static {v0, v6}, Landroidx/core/content/res/n;->r(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 137
    move-result v6

    .line 138
    const/4 v8, 0x0

    .line 139
    if-nez v6, :cond_6

    .line 141
    move v5, v8

    .line 142
    goto :goto_6

    .line 143
    :cond_6
    invoke-virtual {v1, v5, v8}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 146
    move-result v5

    .line 147
    :goto_6
    sget v6, Lk1/a$j;->E:I

    .line 149
    const-string v13, "startColor"

    .line 151
    invoke-static {v0, v13}, Landroidx/core/content/res/n;->r(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 154
    move-result v13

    .line 155
    if-nez v13, :cond_7

    .line 157
    move v6, v8

    .line 158
    goto :goto_7

    .line 159
    :cond_7
    invoke-virtual {v1, v6, v8}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 162
    move-result v6

    .line 163
    :goto_7
    const-string v13, "http://schemas.android.com/apk/res/android"

    .line 165
    const-string v7, "centerColor"

    .line 167
    invoke-interface {v0, v13, v7}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 170
    move-result-object v13

    .line 171
    if-eqz v13, :cond_8

    .line 173
    const/4 v13, 0x1

    .line 174
    goto :goto_8

    .line 175
    :cond_8
    const/4 v13, 0x0

    .line 176
    :goto_8
    sget v8, Lk1/a$j;->L:I

    .line 178
    invoke-static {v0, v7}, Landroidx/core/content/res/n;->r(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 181
    move-result v7

    .line 182
    if-nez v7, :cond_9

    .line 184
    const/4 v8, 0x0

    .line 185
    goto :goto_9

    .line 186
    :cond_9
    const/4 v7, 0x0

    .line 187
    invoke-virtual {v1, v8, v7}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 190
    move-result v8

    .line 191
    :goto_9
    sget v7, Lk1/a$j;->F:I

    .line 193
    const-string v2, "endColor"

    .line 195
    invoke-static {v0, v2}, Landroidx/core/content/res/n;->r(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 198
    move-result v2

    .line 199
    if-nez v2, :cond_a

    .line 201
    const/4 v7, 0x0

    .line 202
    goto :goto_a

    .line 203
    :cond_a
    const/4 v2, 0x0

    .line 204
    invoke-virtual {v1, v7, v2}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 207
    move-result v7

    .line 208
    :goto_a
    sget v2, Lk1/a$j;->K:I

    .line 210
    const-string v3, "tileMode"

    .line 212
    invoke-static {v0, v3}, Landroidx/core/content/res/n;->r(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 215
    move-result v3

    .line 216
    if-nez v3, :cond_b

    .line 218
    const/16 v17, 0x0

    .line 220
    goto :goto_b

    .line 221
    :cond_b
    const/4 v3, 0x0

    .line 222
    invoke-virtual {v1, v2, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 225
    move-result v2

    .line 226
    move/from16 v17, v2

    .line 228
    :goto_b
    sget v2, Lk1/a$j;->J:I

    .line 230
    const-string v3, "gradientRadius"

    .line 232
    invoke-static {v0, v3}, Landroidx/core/content/res/n;->r(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 235
    move-result v3

    .line 236
    if-nez v3, :cond_c

    .line 238
    const/4 v3, 0x0

    .line 239
    goto :goto_c

    .line 240
    :cond_c
    const/4 v3, 0x0

    .line 241
    invoke-virtual {v1, v2, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 244
    move-result v2

    .line 245
    move v3, v2

    .line 246
    :goto_c
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    .line 249
    invoke-static/range {p0 .. p3}, Landroidx/core/content/res/g;->d(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)Landroidx/core/content/res/g$a;

    .line 252
    move-result-object v0

    .line 253
    invoke-static {v0, v6, v7, v13, v8}, Landroidx/core/content/res/g;->a(Landroidx/core/content/res/g$a;IIZI)Landroidx/core/content/res/g$a;

    .line 256
    move-result-object v0

    .line 257
    const/4 v1, 0x1

    .line 258
    if-eq v5, v1, :cond_e

    .line 260
    const/4 v1, 0x2

    .line 261
    if-eq v5, v1, :cond_d

    .line 263
    new-instance v8, Landroid/graphics/LinearGradient;

    .line 265
    iget-object v13, v0, Landroidx/core/content/res/g$a;->a:[I

    .line 267
    iget-object v14, v0, Landroidx/core/content/res/g$a;->b:[F

    .line 269
    invoke-static/range {v17 .. v17}, Landroidx/core/content/res/g;->e(I)Landroid/graphics/Shader$TileMode;

    .line 272
    move-result-object v15

    .line 273
    invoke-direct/range {v8 .. v15}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 276
    return-object v8

    .line 277
    :cond_d
    new-instance v1, Landroid/graphics/SweepGradient;

    .line 279
    iget-object v2, v0, Landroidx/core/content/res/g$a;->a:[I

    .line 281
    iget-object v0, v0, Landroidx/core/content/res/g$a;->b:[F

    .line 283
    invoke-direct {v1, v14, v15, v2, v0}, Landroid/graphics/SweepGradient;-><init>(FF[I[F)V

    .line 286
    return-object v1

    .line 287
    :cond_e
    const/16 v16, 0x0

    .line 289
    cmpg-float v1, v3, v16

    .line 291
    if-lez v1, :cond_f

    .line 293
    new-instance v13, Landroid/graphics/RadialGradient;

    .line 295
    iget-object v1, v0, Landroidx/core/content/res/g$a;->a:[I

    .line 297
    iget-object v0, v0, Landroidx/core/content/res/g$a;->b:[F

    .line 299
    invoke-static/range {v17 .. v17}, Landroidx/core/content/res/g;->e(I)Landroid/graphics/Shader$TileMode;

    .line 302
    move-result-object v19

    .line 303
    move-object/from16 v18, v0

    .line 305
    move-object/from16 v17, v1

    .line 307
    move/from16 v16, v3

    .line 309
    invoke-direct/range {v13 .. v19}, Landroid/graphics/RadialGradient;-><init>(FFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 312
    return-object v13

    .line 313
    :cond_f
    new-instance v0, Lorg/xmlpull/v1/XmlPullParserException;

    .line 315
    const-string v1, "<gradient> tag requires \'gradientRadius\' attribute with radial type"

    .line 317
    invoke-direct {v0, v1}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    .line 320
    throw v0

    .line 321
    :cond_10
    new-instance v2, Lorg/xmlpull/v1/XmlPullParserException;

    .line 323
    new-instance v3, Ljava/lang/StringBuilder;

    .line 325
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 328
    invoke-interface {v0}, Lorg/xmlpull/v1/XmlPullParser;->getPositionDescription()Ljava/lang/String;

    .line 331
    move-result-object v0

    .line 332
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 335
    const-string v0, ": invalid gradient color tag "

    .line 337
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 340
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 343
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 346
    move-result-object v0

    .line 347
    invoke-direct {v2, v0}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    .line 350
    throw v2
.end method

.method private static d(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)Landroidx/core/content/res/g$a;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;,
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    add-int/2addr v0, v1

    .line 7
    new-instance v2, Ljava/util/ArrayList;

    .line 9
    const/16 v3, 0x14

    .line 11
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 14
    new-instance v4, Ljava/util/ArrayList;

    .line 16
    invoke-direct {v4, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 19
    :cond_0
    :goto_0
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 22
    move-result v3

    .line 23
    if-eq v3, v1, :cond_5

    .line 25
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 28
    move-result v5

    .line 29
    if-ge v5, v0, :cond_1

    .line 31
    const/4 v6, 0x3

    .line 32
    if-eq v3, v6, :cond_5

    .line 34
    :cond_1
    const/4 v6, 0x2

    .line 35
    if-eq v3, v6, :cond_2

    .line 37
    goto :goto_0

    .line 38
    :cond_2
    if-gt v5, v0, :cond_0

    .line 40
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 43
    move-result-object v3

    .line 44
    const-string v5, "item"

    .line 46
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    move-result v3

    .line 50
    if-nez v3, :cond_3

    .line 52
    goto :goto_0

    .line 53
    :cond_3
    sget-object v3, Lk1/a$j;->Q:[I

    .line 55
    invoke-static {p0, p3, p2, v3}, Landroidx/core/content/res/n;->s(Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 58
    move-result-object v3

    .line 59
    sget v5, Lk1/a$j;->R:I

    .line 61
    invoke-virtual {v3, v5}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 64
    move-result v5

    .line 65
    sget v6, Lk1/a$j;->S:I

    .line 67
    invoke-virtual {v3, v6}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 70
    move-result v6

    .line 71
    if-eqz v5, :cond_4

    .line 73
    if-eqz v6, :cond_4

    .line 75
    sget v5, Lk1/a$j;->R:I

    .line 77
    const/4 v6, 0x0

    .line 78
    invoke-virtual {v3, v5, v6}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 81
    move-result v5

    .line 82
    sget v6, Lk1/a$j;->S:I

    .line 84
    const/4 v7, 0x0

    .line 85
    invoke-virtual {v3, v6, v7}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 88
    move-result v6

    .line 89
    invoke-virtual {v3}, Landroid/content/res/TypedArray;->recycle()V

    .line 92
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 95
    move-result-object v3

    .line 96
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 99
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 102
    move-result-object v3

    .line 103
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 106
    goto :goto_0

    .line 107
    :cond_4
    new-instance p0, Lorg/xmlpull/v1/XmlPullParserException;

    .line 109
    new-instance p2, Ljava/lang/StringBuilder;

    .line 111
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 114
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getPositionDescription()Ljava/lang/String;

    .line 117
    move-result-object p1

    .line 118
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    const-string p1, ": <item> tag requires a \'color\' attribute and a \'offset\' attribute!"

    .line 123
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 129
    move-result-object p1

    .line 130
    invoke-direct {p0, p1}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    .line 133
    throw p0

    .line 134
    :cond_5
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 137
    move-result p0

    .line 138
    if-lez p0, :cond_6

    .line 140
    new-instance p0, Landroidx/core/content/res/g$a;

    .line 142
    invoke-direct {p0, v4, v2}, Landroidx/core/content/res/g$a;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 145
    return-object p0

    .line 146
    :cond_6
    const/4 p0, 0x0

    .line 147
    return-object p0
.end method

.method private static e(I)Landroid/graphics/Shader$TileMode;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p0, v0, :cond_1

    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p0, v0, :cond_0

    .line 7
    sget-object p0, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 9
    return-object p0

    .line 10
    :cond_0
    sget-object p0, Landroid/graphics/Shader$TileMode;->MIRROR:Landroid/graphics/Shader$TileMode;

    .line 12
    return-object p0

    .line 13
    :cond_1
    sget-object p0, Landroid/graphics/Shader$TileMode;->REPEAT:Landroid/graphics/Shader$TileMode;

    .line 15
    return-object p0
.end method
