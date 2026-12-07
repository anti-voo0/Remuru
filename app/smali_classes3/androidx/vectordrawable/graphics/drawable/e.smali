.class public Landroidx/vectordrawable/graphics/drawable/e;
.super Ljava/lang/Object;
.source "AnimatorInflaterCompat.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/vectordrawable/graphics/drawable/e$a;
    }
.end annotation


# static fields
.field private static final a:Ljava/lang/String;

.field private static final b:I = 0x0

.field private static final c:I = 0x64

.field private static final d:I = 0x0

.field private static final e:I = 0x1

.field private static final f:I = 0x2

.field private static final g:I = 0x3

.field private static final h:I = 0x4


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "AnimatorInflater"

    sput-object v0, Landroidx/vectordrawable/graphics/drawable/e;->a:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method private static a(Landroid/content/Context;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Lorg/xmlpull/v1/XmlPullParser;F)Landroid/animation/Animator;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;,
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p3}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    .line 4
    move-result-object v4

    .line 5
    const/4 v5, 0x0

    .line 6
    const/4 v6, 0x0

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move-object v3, p3

    .line 11
    move v7, p4

    .line 12
    invoke-static/range {v0 .. v7}, Landroidx/vectordrawable/graphics/drawable/e;->b(Landroid/content/Context;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/animation/AnimatorSet;IF)Landroid/animation/Animator;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method private static b(Landroid/content/Context;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/animation/AnimatorSet;IF)Landroid/animation/Animator;
    .locals 13
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;,
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v8, p5

    .line 3
    invoke-interface/range {p3 .. p3}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 6
    move-result v9

    .line 7
    const/4 v0, 0x0

    .line 8
    move-object v6, v0

    .line 9
    move-object v10, v6

    .line 10
    :cond_0
    :goto_0
    invoke-interface/range {p3 .. p3}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x3

    .line 15
    const/4 v11, 0x0

    .line 16
    if-ne v0, v1, :cond_1

    .line 18
    invoke-interface/range {p3 .. p3}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 21
    move-result v1

    .line 22
    if-le v1, v9, :cond_a

    .line 24
    :cond_1
    const/4 v7, 0x1

    .line 25
    if-eq v0, v7, :cond_a

    .line 27
    const/4 v1, 0x2

    .line 28
    if-eq v0, v1, :cond_2

    .line 30
    goto :goto_0

    .line 31
    :cond_2
    invoke-interface/range {p3 .. p3}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 34
    move-result-object v12

    .line 35
    const-string v0, "objectAnimator"

    .line 37
    invoke-virtual {v12, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_3

    .line 43
    move-object v0, p0

    .line 44
    move-object v1, p1

    .line 45
    move-object v2, p2

    .line 46
    move-object/from16 v5, p3

    .line 48
    move-object/from16 v3, p4

    .line 50
    move/from16 v4, p7

    .line 52
    invoke-static/range {v0 .. v5}, Landroidx/vectordrawable/graphics/drawable/e;->n(Landroid/content/Context;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;FLorg/xmlpull/v1/XmlPullParser;)Landroid/animation/ObjectAnimator;

    .line 55
    move-result-object v6

    .line 56
    move-object/from16 v3, p3

    .line 58
    goto/16 :goto_2

    .line 60
    :cond_3
    const-string v0, "animator"

    .line 62
    invoke-virtual {v12, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    move-result v0

    .line 66
    if-eqz v0, :cond_4

    .line 68
    const/4 v4, 0x0

    .line 69
    move-object v0, p0

    .line 70
    move-object v1, p1

    .line 71
    move-object v2, p2

    .line 72
    move-object/from16 v6, p3

    .line 74
    move-object/from16 v3, p4

    .line 76
    move/from16 v5, p7

    .line 78
    invoke-static/range {v0 .. v6}, Landroidx/vectordrawable/graphics/drawable/e;->l(Landroid/content/Context;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;Landroid/animation/ValueAnimator;FLorg/xmlpull/v1/XmlPullParser;)Landroid/animation/ValueAnimator;

    .line 81
    move-result-object v4

    .line 82
    move-object v3, v6

    .line 83
    move-object v6, v4

    .line 84
    goto :goto_2

    .line 85
    :cond_4
    move-object/from16 v3, p3

    .line 87
    const-string v0, "set"

    .line 89
    invoke-virtual {v12, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    move-result v0

    .line 93
    if-eqz v0, :cond_6

    .line 95
    new-instance v5, Landroid/animation/AnimatorSet;

    .line 97
    invoke-direct {v5}, Landroid/animation/AnimatorSet;-><init>()V

    .line 100
    sget-object v0, Landroidx/vectordrawable/graphics/drawable/a;->a0:[I

    .line 102
    move-object/from16 v4, p4

    .line 104
    invoke-static {p1, p2, v4, v0}, Landroidx/core/content/res/n;->s(Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 107
    move-result-object v12

    .line 108
    const-string v0, "ordering"

    .line 110
    invoke-static {v3, v0}, Landroidx/core/content/res/n;->r(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 113
    move-result v0

    .line 114
    if-nez v0, :cond_5

    .line 116
    move v6, v11

    .line 117
    move-object v0, p0

    .line 118
    move-object v1, p1

    .line 119
    move-object v2, p2

    .line 120
    move/from16 v7, p7

    .line 122
    goto :goto_1

    .line 123
    :cond_5
    invoke-virtual {v12, v11, v11}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 126
    move-result v0

    .line 127
    move v6, v0

    .line 128
    move-object v1, p1

    .line 129
    move-object v2, p2

    .line 130
    move/from16 v7, p7

    .line 132
    move-object v0, p0

    .line 133
    :goto_1
    invoke-static/range {v0 .. v7}, Landroidx/vectordrawable/graphics/drawable/e;->b(Landroid/content/Context;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/animation/AnimatorSet;IF)Landroid/animation/Animator;

    .line 136
    invoke-virtual {v12}, Landroid/content/res/TypedArray;->recycle()V

    .line 139
    move-object v6, v5

    .line 140
    goto :goto_2

    .line 141
    :cond_6
    const-string v4, "propertyValuesHolder"

    .line 143
    invoke-virtual {v12, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 146
    move-result v4

    .line 147
    if-eqz v4, :cond_9

    .line 149
    invoke-static {v3}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    .line 152
    move-result-object v4

    .line 153
    invoke-static {p0, p1, p2, v3, v4}, Landroidx/vectordrawable/graphics/drawable/e;->p(Landroid/content/Context;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;)[Landroid/animation/PropertyValuesHolder;

    .line 156
    move-result-object v4

    .line 157
    if-eqz v4, :cond_7

    .line 159
    instance-of v5, v6, Landroid/animation/ValueAnimator;

    .line 161
    if-eqz v5, :cond_7

    .line 163
    move-object v5, v6

    .line 164
    check-cast v5, Landroid/animation/ValueAnimator;

    .line 166
    invoke-virtual {v5, v4}, Landroid/animation/ValueAnimator;->setValues([Landroid/animation/PropertyValuesHolder;)V

    .line 169
    :cond_7
    move v11, v7

    .line 170
    :goto_2
    if-eqz v8, :cond_0

    .line 172
    if-nez v11, :cond_0

    .line 174
    if-nez v10, :cond_8

    .line 176
    new-instance v10, Ljava/util/ArrayList;

    .line 178
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 181
    :cond_8
    invoke-virtual {v10, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 184
    goto/16 :goto_0

    .line 186
    :cond_9
    new-instance p0, Ljava/lang/RuntimeException;

    .line 188
    new-instance p1, Ljava/lang/StringBuilder;

    .line 190
    const-string p2, "Unknown animator name: "

    .line 192
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 195
    invoke-interface {v3}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 198
    move-result-object p2

    .line 199
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 202
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 205
    move-result-object p1

    .line 206
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 209
    throw p0

    .line 210
    :cond_a
    if-eqz v8, :cond_d

    .line 212
    if-eqz v10, :cond_d

    .line 214
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 217
    move-result p0

    .line 218
    new-array p0, p0, [Landroid/animation/Animator;

    .line 220
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 223
    move-result p1

    .line 224
    move p2, v11

    .line 225
    :goto_3
    if-ge p2, p1, :cond_b

    .line 227
    invoke-virtual {v10, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 230
    move-result-object v0

    .line 231
    add-int/lit8 p2, p2, 0x1

    .line 233
    check-cast v0, Landroid/animation/Animator;

    .line 235
    add-int/lit8 v1, v11, 0x1

    .line 237
    aput-object v0, p0, v11

    .line 239
    move v11, v1

    .line 240
    goto :goto_3

    .line 241
    :cond_b
    if-nez p6, :cond_c

    .line 243
    invoke-virtual {v8, p0}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 246
    return-object v6

    .line 247
    :cond_c
    invoke-virtual {v8, p0}, Landroid/animation/AnimatorSet;->playSequentially([Landroid/animation/Animator;)V

    .line 250
    :cond_d
    return-object v6
.end method

.method private static c(Landroid/animation/Keyframe;F)Landroid/animation/Keyframe;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/animation/Keyframe;->getType()Ljava/lang/Class;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    invoke-static {p1}, Landroid/animation/Keyframe;->ofFloat(F)Landroid/animation/Keyframe;

    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-virtual {p0}, Landroid/animation/Keyframe;->getType()Ljava/lang/Class;

    .line 17
    move-result-object p0

    .line 18
    sget-object v0, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 20
    if-ne p0, v0, :cond_1

    .line 22
    invoke-static {p1}, Landroid/animation/Keyframe;->ofInt(F)Landroid/animation/Keyframe;

    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :cond_1
    invoke-static {p1}, Landroid/animation/Keyframe;->ofObject(F)Landroid/animation/Keyframe;

    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method

.method private static d([Landroid/animation/Keyframe;FII)V
    .locals 2

    .prologue
    .line 1
    sub-int v0, p3, p2

    .line 3
    add-int/lit8 v0, v0, 0x2

    .line 5
    int-to-float v0, v0

    .line 6
    div-float/2addr p1, v0

    .line 7
    :goto_0
    if-gt p2, p3, :cond_0

    .line 9
    aget-object v0, p0, p2

    .line 11
    add-int/lit8 v1, p2, -0x1

    .line 13
    aget-object v1, p0, v1

    .line 15
    invoke-virtual {v1}, Landroid/animation/Keyframe;->getFraction()F

    .line 18
    move-result v1

    .line 19
    add-float/2addr v1, p1

    .line 20
    invoke-virtual {v0, v1}, Landroid/animation/Keyframe;->setFraction(F)V

    .line 23
    add-int/lit8 p2, p2, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-void
.end method

.method private static e(Landroid/content/res/TypedArray;IIILjava/lang/String;)Landroid/animation/PropertyValuesHolder;
    .locals 11

    .prologue
    const/4 v0, 0x2

    .line 1
    invoke-virtual {p0, p2}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    move-result-object v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v1, :cond_0

    move v4, v2

    goto :goto_0

    :cond_0
    move v4, v3

    :goto_0
    if-eqz v4, :cond_1

    .line 2
    iget v1, v1, Landroid/util/TypedValue;->type:I

    goto :goto_1

    :cond_1
    move v1, v3

    .line 3
    :goto_1
    invoke-virtual {p0, p3}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    move-result-object v5

    if-eqz v5, :cond_2

    move v6, v2

    goto :goto_2

    :cond_2
    move v6, v3

    :goto_2
    if-eqz v6, :cond_3

    .line 4
    iget v5, v5, Landroid/util/TypedValue;->type:I

    goto :goto_3

    :cond_3
    move v5, v3

    :goto_3
    const/4 v7, 0x4

    const/4 v8, 0x3

    if-ne p1, v7, :cond_7

    if-eqz v4, :cond_4

    .line 5
    invoke-static {v1}, Landroidx/vectordrawable/graphics/drawable/e;->h(I)Z

    move-result p1

    if-nez p1, :cond_5

    :cond_4
    if-eqz v6, :cond_6

    invoke-static {v5}, Landroidx/vectordrawable/graphics/drawable/e;->h(I)Z

    move-result p1

    if-eqz p1, :cond_6

    :cond_5
    move p1, v8

    goto :goto_4

    :cond_6
    move p1, v3

    :cond_7
    :goto_4
    if-nez p1, :cond_8

    move v7, v2

    goto :goto_5

    :cond_8
    move v7, v3

    :goto_5
    const/4 v9, 0x0

    if-ne p1, v0, :cond_e

    .line 6
    invoke-virtual {p0, p2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p1

    .line 7
    invoke-virtual {p0, p3}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p0

    .line 8
    invoke-static {p1}, Landroidx/core/graphics/r;->d(Ljava/lang/String;)[Landroidx/core/graphics/r$b;

    move-result-object p2

    .line 9
    invoke-static {p0}, Landroidx/core/graphics/r;->d(Ljava/lang/String;)[Landroidx/core/graphics/r$b;

    move-result-object p3

    if-nez p2, :cond_9

    if-eqz p3, :cond_d

    :cond_9
    if-eqz p2, :cond_c

    .line 10
    new-instance v0, Landroidx/vectordrawable/graphics/drawable/e$a;

    .line 11
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    if-eqz p3, :cond_b

    .line 12
    invoke-static {p2, p3}, Landroidx/core/graphics/r;->b([Landroidx/core/graphics/r$b;[Landroidx/core/graphics/r$b;)Z

    move-result v1

    if-eqz v1, :cond_a

    .line 13
    filled-new-array {p2, p3}, [Ljava/lang/Object;

    move-result-object p0

    invoke-static {p4, v0, p0}, Landroid/animation/PropertyValuesHolder;->ofObject(Ljava/lang/String;Landroid/animation/TypeEvaluator;[Ljava/lang/Object;)Landroid/animation/PropertyValuesHolder;

    move-result-object p0

    return-object p0

    .line 14
    :cond_a
    new-instance p2, Landroid/view/InflateException;

    const-string p3, " Can\'t morph from "

    const-string p4, " to "

    .line 15
    invoke-static {p3, p1, p4, p0}, Landroidx/camera/core/impl/utils/m;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    .line 16
    invoke-direct {p2, p0}, Landroid/view/InflateException;-><init>(Ljava/lang/String;)V

    throw p2

    .line 17
    :cond_b
    filled-new-array {p2}, [Ljava/lang/Object;

    move-result-object p0

    invoke-static {p4, v0, p0}, Landroid/animation/PropertyValuesHolder;->ofObject(Ljava/lang/String;Landroid/animation/TypeEvaluator;[Ljava/lang/Object;)Landroid/animation/PropertyValuesHolder;

    move-result-object p0

    return-object p0

    :cond_c
    if-eqz p3, :cond_d

    .line 18
    new-instance p0, Landroidx/vectordrawable/graphics/drawable/e$a;

    .line 19
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 20
    filled-new-array {p3}, [Ljava/lang/Object;

    move-result-object p1

    invoke-static {p4, p0, p1}, Landroid/animation/PropertyValuesHolder;->ofObject(Ljava/lang/String;Landroid/animation/TypeEvaluator;[Ljava/lang/Object;)Landroid/animation/PropertyValuesHolder;

    move-result-object p0

    return-object p0

    :cond_d
    return-object v9

    :cond_e
    if-ne p1, v8, :cond_f

    .line 21
    invoke-static {}, Landroidx/vectordrawable/graphics/drawable/f;->a()Landroidx/vectordrawable/graphics/drawable/f;

    move-result-object p1

    goto :goto_6

    :cond_f
    move-object p1, v9

    :goto_6
    const/4 v8, 0x5

    const/4 v10, 0x0

    if-eqz v7, :cond_15

    if-eqz v4, :cond_13

    if-ne v1, v8, :cond_10

    .line 22
    invoke-virtual {p0, p2, v10}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    goto :goto_7

    .line 23
    :cond_10
    invoke-virtual {p0, p2, v10}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result p2

    :goto_7
    if-eqz v6, :cond_12

    if-ne v5, v8, :cond_11

    .line 24
    invoke-virtual {p0, p3, v10}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p0

    goto :goto_8

    .line 25
    :cond_11
    invoke-virtual {p0, p3, v10}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result p0

    .line 26
    :goto_8
    new-array p3, v0, [F

    aput p2, p3, v3

    aput p0, p3, v2

    invoke-static {p4, p3}, Landroid/animation/PropertyValuesHolder;->ofFloat(Ljava/lang/String;[F)Landroid/animation/PropertyValuesHolder;

    move-result-object p0

    :goto_9
    move-object v9, p0

    goto/16 :goto_e

    .line 27
    :cond_12
    new-array p0, v2, [F

    aput p2, p0, v3

    invoke-static {p4, p0}, Landroid/animation/PropertyValuesHolder;->ofFloat(Ljava/lang/String;[F)Landroid/animation/PropertyValuesHolder;

    move-result-object p0

    goto :goto_9

    :cond_13
    if-ne v5, v8, :cond_14

    .line 28
    invoke-virtual {p0, p3, v10}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p0

    goto :goto_a

    .line 29
    :cond_14
    invoke-virtual {p0, p3, v10}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result p0

    .line 30
    :goto_a
    new-array p2, v2, [F

    aput p0, p2, v3

    invoke-static {p4, p2}, Landroid/animation/PropertyValuesHolder;->ofFloat(Ljava/lang/String;[F)Landroid/animation/PropertyValuesHolder;

    move-result-object p0

    goto :goto_9

    :cond_15
    if-eqz v4, :cond_1b

    if-ne v1, v8, :cond_16

    .line 31
    invoke-virtual {p0, p2, v10}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    float-to-int p2, p2

    goto :goto_b

    .line 32
    :cond_16
    invoke-static {v1}, Landroidx/vectordrawable/graphics/drawable/e;->h(I)Z

    move-result v0

    if-eqz v0, :cond_17

    .line 33
    invoke-virtual {p0, p2, v3}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    goto :goto_b

    .line 34
    :cond_17
    invoke-virtual {p0, p2, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    :goto_b
    if-eqz v6, :cond_1a

    if-ne v5, v8, :cond_18

    .line 35
    invoke-virtual {p0, p3, v10}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p0

    float-to-int p0, p0

    goto :goto_c

    .line 36
    :cond_18
    invoke-static {v5}, Landroidx/vectordrawable/graphics/drawable/e;->h(I)Z

    move-result v0

    if-eqz v0, :cond_19

    .line 37
    invoke-virtual {p0, p3, v3}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p0

    goto :goto_c

    .line 38
    :cond_19
    invoke-virtual {p0, p3, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p0

    .line 39
    :goto_c
    filled-new-array {p2, p0}, [I

    move-result-object p0

    invoke-static {p4, p0}, Landroid/animation/PropertyValuesHolder;->ofInt(Ljava/lang/String;[I)Landroid/animation/PropertyValuesHolder;

    move-result-object v9

    goto :goto_e

    .line 40
    :cond_1a
    filled-new-array {p2}, [I

    move-result-object p0

    invoke-static {p4, p0}, Landroid/animation/PropertyValuesHolder;->ofInt(Ljava/lang/String;[I)Landroid/animation/PropertyValuesHolder;

    move-result-object v9

    goto :goto_e

    :cond_1b
    if-eqz v6, :cond_1e

    if-ne v5, v8, :cond_1c

    .line 41
    invoke-virtual {p0, p3, v10}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p0

    float-to-int p0, p0

    goto :goto_d

    .line 42
    :cond_1c
    invoke-static {v5}, Landroidx/vectordrawable/graphics/drawable/e;->h(I)Z

    move-result p2

    if-eqz p2, :cond_1d

    .line 43
    invoke-virtual {p0, p3, v3}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p0

    goto :goto_d

    .line 44
    :cond_1d
    invoke-virtual {p0, p3, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p0

    .line 45
    :goto_d
    filled-new-array {p0}, [I

    move-result-object p0

    invoke-static {p4, p0}, Landroid/animation/PropertyValuesHolder;->ofInt(Ljava/lang/String;[I)Landroid/animation/PropertyValuesHolder;

    move-result-object v9

    :cond_1e
    :goto_e
    if-eqz v9, :cond_1f

    if-eqz p1, :cond_1f

    .line 46
    invoke-virtual {v9, p1}, Landroid/animation/PropertyValuesHolder;->setEvaluator(Landroid/animation/TypeEvaluator;)V

    :cond_1f
    return-object v9
.end method

.method private static f(Landroid/content/res/TypedArray;II)I
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x1

    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz p1, :cond_0

    .line 9
    move v2, v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v2, v1

    .line 12
    :goto_0
    if-eqz v2, :cond_1

    .line 14
    iget p1, p1, Landroid/util/TypedValue;->type:I

    .line 16
    goto :goto_1

    .line 17
    :cond_1
    move p1, v1

    .line 18
    :goto_1
    invoke-virtual {p0, p2}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    .line 21
    move-result-object p0

    .line 22
    if-eqz p0, :cond_2

    .line 24
    goto :goto_2

    .line 25
    :cond_2
    move v0, v1

    .line 26
    :goto_2
    if-eqz v0, :cond_3

    .line 28
    iget p0, p0, Landroid/util/TypedValue;->type:I

    .line 30
    goto :goto_3

    .line 31
    :cond_3
    move p0, v1

    .line 32
    :goto_3
    if-eqz v2, :cond_4

    .line 34
    invoke-static {p1}, Landroidx/vectordrawable/graphics/drawable/e;->h(I)Z

    .line 37
    move-result p1

    .line 38
    if-nez p1, :cond_5

    .line 40
    :cond_4
    if-eqz v0, :cond_6

    .line 42
    invoke-static {p0}, Landroidx/vectordrawable/graphics/drawable/e;->h(I)Z

    .line 45
    move-result p0

    .line 46
    if-eqz p0, :cond_6

    .line 48
    :cond_5
    const/4 p0, 0x3

    .line 49
    return p0

    .line 50
    :cond_6
    return v1
.end method

.method private static g(Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;Lorg/xmlpull/v1/XmlPullParser;)I
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/vectordrawable/graphics/drawable/a;->h0:[I

    .line 3
    invoke-static {p0, p1, p2, v0}, Landroidx/core/content/res/n;->s(Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 6
    move-result-object p0

    .line 7
    const-string p1, "value"

    .line 9
    const/4 p2, 0x0

    .line 10
    invoke-static {p0, p3, p1, p2}, Landroidx/core/content/res/n;->t(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;I)Landroid/util/TypedValue;

    .line 13
    move-result-object p1

    .line 14
    if-eqz p1, :cond_0

    .line 16
    iget p1, p1, Landroid/util/TypedValue;->type:I

    .line 18
    invoke-static {p1}, Landroidx/vectordrawable/graphics/drawable/e;->h(I)Z

    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_0

    .line 24
    const/4 p2, 0x3

    .line 25
    :cond_0
    invoke-virtual {p0}, Landroid/content/res/TypedArray;->recycle()V

    .line 28
    return p2
.end method

.method private static h(I)Z
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x1c

    .line 3
    if-lt p0, v0, :cond_0

    .line 5
    const/16 v0, 0x1f

    .line 7
    if-gt p0, v0, :cond_0

    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public static i(Landroid/content/Context;I)Landroid/animation/Animator;
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/b;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/content/res/Resources$NotFoundException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroid/animation/AnimatorInflater;->loadAnimator(Landroid/content/Context;I)Landroid/animation/Animator;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static j(Landroid/content/Context;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;I)Landroid/animation/Animator;
    .locals 1
    .param p3    # I
        .annotation build Landroidx/annotation/b;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/content/res/Resources$NotFoundException;
        }
    .end annotation

    .prologue
    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 3
    invoke-static {p0, p1, p2, p3, v0}, Landroidx/vectordrawable/graphics/drawable/e;->k(Landroid/content/Context;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;IF)Landroid/animation/Animator;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static k(Landroid/content/Context;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;IF)Landroid/animation/Animator;
    .locals 2
    .param p3    # I
        .annotation build Landroidx/annotation/b;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/content/res/Resources$NotFoundException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "Can\'t load animation resource ID #0x"

    .line 3
    const/4 v1, 0x0

    .line 4
    :try_start_0
    invoke-virtual {p1, p3}, Landroid/content/res/Resources;->getAnimation(I)Landroid/content/res/XmlResourceParser;

    .line 7
    move-result-object v1

    .line 8
    invoke-static {p0, p1, p2, v1, p4}, Landroidx/vectordrawable/graphics/drawable/e;->a(Landroid/content/Context;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Lorg/xmlpull/v1/XmlPullParser;F)Landroid/animation/Animator;

    .line 11
    move-result-object p0
    :try_end_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    invoke-interface {v1}, Landroid/content/res/XmlResourceParser;->close()V

    .line 15
    return-object p0

    .line 16
    :catchall_0
    move-exception p0

    .line 17
    goto :goto_2

    .line 18
    :catch_0
    move-exception p0

    .line 19
    goto :goto_0

    .line 20
    :catch_1
    move-exception p0

    .line 21
    goto :goto_1

    .line 22
    :goto_0
    :try_start_1
    new-instance p1, Landroid/content/res/Resources$NotFoundException;

    .line 24
    new-instance p2, Ljava/lang/StringBuilder;

    .line 26
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 29
    invoke-static {p3}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 32
    move-result-object p3

    .line 33
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    move-result-object p2

    .line 40
    invoke-direct {p1, p2}, Landroid/content/res/Resources$NotFoundException;-><init>(Ljava/lang/String;)V

    .line 43
    invoke-virtual {p1, p0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 46
    throw p1

    .line 47
    :goto_1
    new-instance p1, Landroid/content/res/Resources$NotFoundException;

    .line 49
    new-instance p2, Ljava/lang/StringBuilder;

    .line 51
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 54
    invoke-static {p3}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 57
    move-result-object p3

    .line 58
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    move-result-object p2

    .line 65
    invoke-direct {p1, p2}, Landroid/content/res/Resources$NotFoundException;-><init>(Ljava/lang/String;)V

    .line 68
    invoke-virtual {p1, p0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 71
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 72
    :goto_2
    if-eqz v1, :cond_0

    .line 74
    invoke-interface {v1}, Landroid/content/res/XmlResourceParser;->close()V

    .line 77
    :cond_0
    throw p0
.end method

.method private static l(Landroid/content/Context;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;Landroid/animation/ValueAnimator;FLorg/xmlpull/v1/XmlPullParser;)Landroid/animation/ValueAnimator;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/content/res/Resources$NotFoundException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/vectordrawable/graphics/drawable/a;->R:[I

    .line 3
    invoke-static {p1, p2, p3, v0}, Landroidx/core/content/res/n;->s(Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Landroidx/vectordrawable/graphics/drawable/a;->m0:[I

    .line 9
    invoke-static {p1, p2, p3, v1}, Landroidx/core/content/res/n;->s(Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 12
    move-result-object p1

    .line 13
    if-nez p4, :cond_0

    .line 15
    new-instance p4, Landroid/animation/ValueAnimator;

    .line 17
    invoke-direct {p4}, Landroid/animation/ValueAnimator;-><init>()V

    .line 20
    :cond_0
    invoke-static {p4, v0, p1, p5, p6}, Landroidx/vectordrawable/graphics/drawable/e;->q(Landroid/animation/ValueAnimator;Landroid/content/res/TypedArray;Landroid/content/res/TypedArray;FLorg/xmlpull/v1/XmlPullParser;)V

    .line 23
    const-string p2, "interpolator"

    .line 25
    invoke-static {p6, p2}, Landroidx/core/content/res/n;->r(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 28
    move-result p2

    .line 29
    const/4 p3, 0x0

    .line 30
    if-nez p2, :cond_1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    invoke-virtual {v0, p3, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 36
    move-result p3

    .line 37
    :goto_0
    if-lez p3, :cond_2

    .line 39
    invoke-static {p0, p3}, Landroidx/vectordrawable/graphics/drawable/d;->b(Landroid/content/Context;I)Landroid/view/animation/Interpolator;

    .line 42
    move-result-object p0

    .line 43
    invoke-virtual {p4, p0}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 46
    :cond_2
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 49
    if-eqz p1, :cond_3

    .line 51
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 54
    :cond_3
    return-object p4
.end method

.method private static m(Landroid/content/Context;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;ILorg/xmlpull/v1/XmlPullParser;)Landroid/animation/Keyframe;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;,
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/vectordrawable/graphics/drawable/a;->h0:[I

    .line 3
    invoke-static {p1, p2, p3, v0}, Landroidx/core/content/res/n;->s(Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 6
    move-result-object p1

    .line 7
    const/high16 p2, -0x40800000    # -1.0f

    .line 9
    const-string p3, "fraction"

    .line 11
    const/4 v0, 0x3

    .line 12
    invoke-static {p1, p5, p3, v0, p2}, Landroidx/core/content/res/n;->j(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;IF)F

    .line 15
    move-result p2

    .line 16
    const-string p3, "value"

    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-static {p1, p5, p3, v1}, Landroidx/core/content/res/n;->t(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;I)Landroid/util/TypedValue;

    .line 22
    move-result-object v2

    .line 23
    const/4 v3, 0x1

    .line 24
    if-eqz v2, :cond_0

    .line 26
    move v4, v3

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v4, v1

    .line 29
    :goto_0
    const/4 v5, 0x4

    .line 30
    if-ne p4, v5, :cond_2

    .line 32
    if-eqz v4, :cond_1

    .line 34
    iget p4, v2, Landroid/util/TypedValue;->type:I

    .line 36
    invoke-static {p4}, Landroidx/vectordrawable/graphics/drawable/e;->h(I)Z

    .line 39
    move-result p4

    .line 40
    if-eqz p4, :cond_1

    .line 42
    move p4, v0

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    move p4, v1

    .line 45
    :cond_2
    :goto_1
    if-eqz v4, :cond_7

    .line 47
    if-eqz p4, :cond_5

    .line 49
    if-eq p4, v3, :cond_3

    .line 51
    if-eq p4, v0, :cond_3

    .line 53
    const/4 p2, 0x0

    .line 54
    goto :goto_4

    .line 55
    :cond_3
    invoke-static {p5, p3}, Landroidx/core/content/res/n;->r(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 58
    move-result p3

    .line 59
    if-nez p3, :cond_4

    .line 61
    move p3, v1

    .line 62
    goto :goto_2

    .line 63
    :cond_4
    invoke-virtual {p1, v1, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 66
    move-result p3

    .line 67
    :goto_2
    invoke-static {p2, p3}, Landroid/animation/Keyframe;->ofInt(FI)Landroid/animation/Keyframe;

    .line 70
    move-result-object p2

    .line 71
    goto :goto_4

    .line 72
    :cond_5
    invoke-static {p5, p3}, Landroidx/core/content/res/n;->r(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 75
    move-result p3

    .line 76
    const/4 p4, 0x0

    .line 77
    if-nez p3, :cond_6

    .line 79
    goto :goto_3

    .line 80
    :cond_6
    invoke-virtual {p1, v1, p4}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 83
    move-result p4

    .line 84
    :goto_3
    invoke-static {p2, p4}, Landroid/animation/Keyframe;->ofFloat(FF)Landroid/animation/Keyframe;

    .line 87
    move-result-object p2

    .line 88
    goto :goto_4

    .line 89
    :cond_7
    if-nez p4, :cond_8

    .line 91
    invoke-static {p2}, Landroid/animation/Keyframe;->ofFloat(F)Landroid/animation/Keyframe;

    .line 94
    move-result-object p2

    .line 95
    goto :goto_4

    .line 96
    :cond_8
    invoke-static {p2}, Landroid/animation/Keyframe;->ofInt(F)Landroid/animation/Keyframe;

    .line 99
    move-result-object p2

    .line 100
    :goto_4
    const-string p3, "interpolator"

    .line 102
    invoke-static {p5, p3}, Landroidx/core/content/res/n;->r(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 105
    move-result p3

    .line 106
    if-nez p3, :cond_9

    .line 108
    goto :goto_5

    .line 109
    :cond_9
    invoke-virtual {p1, v3, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 112
    move-result v1

    .line 113
    :goto_5
    if-lez v1, :cond_a

    .line 115
    invoke-static {p0, v1}, Landroidx/vectordrawable/graphics/drawable/d;->b(Landroid/content/Context;I)Landroid/view/animation/Interpolator;

    .line 118
    move-result-object p0

    .line 119
    invoke-virtual {p2, p0}, Landroid/animation/Keyframe;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 122
    :cond_a
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 125
    return-object p2
.end method

.method private static n(Landroid/content/Context;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;FLorg/xmlpull/v1/XmlPullParser;)Landroid/animation/ObjectAnimator;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/content/res/Resources$NotFoundException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v4, Landroid/animation/ObjectAnimator;

    .line 3
    invoke-direct {v4}, Landroid/animation/ObjectAnimator;-><init>()V

    .line 6
    move-object v0, p0

    .line 7
    move-object v1, p1

    .line 8
    move-object v2, p2

    .line 9
    move-object v3, p3

    .line 10
    move v5, p4

    .line 11
    move-object v6, p5

    .line 12
    invoke-static/range {v0 .. v6}, Landroidx/vectordrawable/graphics/drawable/e;->l(Landroid/content/Context;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;Landroid/animation/ValueAnimator;FLorg/xmlpull/v1/XmlPullParser;)Landroid/animation/ValueAnimator;

    .line 15
    return-object v4
.end method

.method private static o(Landroid/content/Context;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;I)Landroid/animation/PropertyValuesHolder;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;,
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move-object v1, v0

    .line 3
    :goto_0
    invoke-interface {p3}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 6
    move-result v2

    .line 7
    const/4 v3, 0x3

    .line 8
    if-eq v2, v3, :cond_4

    .line 10
    const/4 v4, 0x1

    .line 11
    if-eq v2, v4, :cond_4

    .line 13
    invoke-interface {p3}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 16
    move-result-object v2

    .line 17
    const-string v3, "keyframe"

    .line 19
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_3

    .line 25
    const/4 v2, 0x4

    .line 26
    if-ne p5, v2, :cond_0

    .line 28
    invoke-static {p3}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    .line 31
    move-result-object p5

    .line 32
    invoke-static {p1, p2, p5, p3}, Landroidx/vectordrawable/graphics/drawable/e;->g(Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;Lorg/xmlpull/v1/XmlPullParser;)I

    .line 35
    move-result p5

    .line 36
    :cond_0
    move v6, p5

    .line 37
    invoke-static {p3}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    .line 40
    move-result-object v5

    .line 41
    move-object v2, p0

    .line 42
    move-object v3, p1

    .line 43
    move-object v4, p2

    .line 44
    move-object v7, p3

    .line 45
    invoke-static/range {v2 .. v7}, Landroidx/vectordrawable/graphics/drawable/e;->m(Landroid/content/Context;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;ILorg/xmlpull/v1/XmlPullParser;)Landroid/animation/Keyframe;

    .line 48
    move-result-object p0

    .line 49
    if-eqz p0, :cond_2

    .line 51
    if-nez v1, :cond_1

    .line 53
    new-instance v1, Ljava/util/ArrayList;

    .line 55
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 58
    :cond_1
    invoke-virtual {v1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 61
    :cond_2
    invoke-interface {v7}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 64
    move p5, v6

    .line 65
    goto :goto_1

    .line 66
    :cond_3
    move-object v2, p0

    .line 67
    move-object v4, p2

    .line 68
    move-object v7, p3

    .line 69
    :goto_1
    move-object p0, v2

    .line 70
    move-object p2, v4

    .line 71
    move-object p3, v7

    .line 72
    goto :goto_0

    .line 73
    :cond_4
    if-eqz v1, :cond_10

    .line 75
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 78
    move-result p0

    .line 79
    if-lez p0, :cond_10

    .line 81
    const/4 p1, 0x0

    .line 82
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 85
    move-result-object p2

    .line 86
    check-cast p2, Landroid/animation/Keyframe;

    .line 88
    add-int/lit8 p3, p0, -0x1

    .line 90
    invoke-virtual {v1, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 93
    move-result-object p3

    .line 94
    check-cast p3, Landroid/animation/Keyframe;

    .line 96
    invoke-virtual {p3}, Landroid/animation/Keyframe;->getFraction()F

    .line 99
    move-result v0

    .line 100
    const/high16 v2, 0x3f800000    # 1.0f

    .line 102
    cmpg-float v4, v0, v2

    .line 104
    const/4 v5, 0x0

    .line 105
    if-gez v4, :cond_6

    .line 107
    cmpg-float v0, v0, v5

    .line 109
    if-gez v0, :cond_5

    .line 111
    invoke-virtual {p3, v2}, Landroid/animation/Keyframe;->setFraction(F)V

    .line 114
    goto :goto_2

    .line 115
    :cond_5
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 118
    move-result v0

    .line 119
    invoke-static {p3, v2}, Landroidx/vectordrawable/graphics/drawable/e;->c(Landroid/animation/Keyframe;F)Landroid/animation/Keyframe;

    .line 122
    move-result-object p3

    .line 123
    invoke-virtual {v1, v0, p3}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 126
    add-int/lit8 p0, p0, 0x1

    .line 128
    :cond_6
    :goto_2
    invoke-virtual {p2}, Landroid/animation/Keyframe;->getFraction()F

    .line 131
    move-result p3

    .line 132
    cmpl-float v0, p3, v5

    .line 134
    if-eqz v0, :cond_8

    .line 136
    cmpg-float p3, p3, v5

    .line 138
    if-gez p3, :cond_7

    .line 140
    invoke-virtual {p2, v5}, Landroid/animation/Keyframe;->setFraction(F)V

    .line 143
    goto :goto_3

    .line 144
    :cond_7
    invoke-static {p2, v5}, Landroidx/vectordrawable/graphics/drawable/e;->c(Landroid/animation/Keyframe;F)Landroid/animation/Keyframe;

    .line 147
    move-result-object p2

    .line 148
    invoke-virtual {v1, p1, p2}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 151
    add-int/lit8 p0, p0, 0x1

    .line 153
    :cond_8
    :goto_3
    new-array p2, p0, [Landroid/animation/Keyframe;

    .line 155
    invoke-virtual {v1, p2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 158
    :goto_4
    if-ge p1, p0, :cond_e

    .line 160
    aget-object p3, p2, p1

    .line 162
    invoke-virtual {p3}, Landroid/animation/Keyframe;->getFraction()F

    .line 165
    move-result v0

    .line 166
    cmpg-float v0, v0, v5

    .line 168
    if-gez v0, :cond_d

    .line 170
    if-nez p1, :cond_9

    .line 172
    invoke-virtual {p3, v5}, Landroid/animation/Keyframe;->setFraction(F)V

    .line 175
    goto :goto_7

    .line 176
    :cond_9
    add-int/lit8 v0, p0, -0x1

    .line 178
    if-ne p1, v0, :cond_a

    .line 180
    invoke-virtual {p3, v2}, Landroid/animation/Keyframe;->setFraction(F)V

    .line 183
    goto :goto_7

    .line 184
    :cond_a
    add-int/lit8 p3, p1, 0x1

    .line 186
    move v1, p1

    .line 187
    :goto_5
    if-ge p3, v0, :cond_c

    .line 189
    aget-object v4, p2, p3

    .line 191
    invoke-virtual {v4}, Landroid/animation/Keyframe;->getFraction()F

    .line 194
    move-result v4

    .line 195
    cmpl-float v4, v4, v5

    .line 197
    if-ltz v4, :cond_b

    .line 199
    goto :goto_6

    .line 200
    :cond_b
    add-int/lit8 v1, p3, 0x1

    .line 202
    move v8, v1

    .line 203
    move v1, p3

    .line 204
    move p3, v8

    .line 205
    goto :goto_5

    .line 206
    :cond_c
    :goto_6
    add-int/lit8 p3, v1, 0x1

    .line 208
    aget-object p3, p2, p3

    .line 210
    invoke-virtual {p3}, Landroid/animation/Keyframe;->getFraction()F

    .line 213
    move-result p3

    .line 214
    add-int/lit8 v0, p1, -0x1

    .line 216
    aget-object v0, p2, v0

    .line 218
    invoke-virtual {v0}, Landroid/animation/Keyframe;->getFraction()F

    .line 221
    move-result v0

    .line 222
    sub-float/2addr p3, v0

    .line 223
    invoke-static {p2, p3, p1, v1}, Landroidx/vectordrawable/graphics/drawable/e;->d([Landroid/animation/Keyframe;FII)V

    .line 226
    :cond_d
    :goto_7
    add-int/lit8 p1, p1, 0x1

    .line 228
    goto :goto_4

    .line 229
    :cond_e
    invoke-static {p4, p2}, Landroid/animation/PropertyValuesHolder;->ofKeyframe(Ljava/lang/String;[Landroid/animation/Keyframe;)Landroid/animation/PropertyValuesHolder;

    .line 232
    move-result-object p0

    .line 233
    if-ne p5, v3, :cond_f

    .line 235
    invoke-static {}, Landroidx/vectordrawable/graphics/drawable/f;->a()Landroidx/vectordrawable/graphics/drawable/f;

    .line 238
    move-result-object p1

    .line 239
    invoke-virtual {p0, p1}, Landroid/animation/PropertyValuesHolder;->setEvaluator(Landroid/animation/TypeEvaluator;)V

    .line 242
    :cond_f
    return-object p0

    .line 243
    :cond_10
    return-object v0
.end method

.method private static p(Landroid/content/Context;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;)[Landroid/animation/PropertyValuesHolder;
    .locals 13
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;,
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v3, p3

    .line 3
    const/4 v6, 0x0

    .line 4
    move-object v7, v6

    .line 5
    :goto_0
    invoke-interface {v3}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    .line 8
    move-result v0

    .line 9
    const/4 v8, 0x0

    .line 10
    const/4 v1, 0x3

    .line 11
    if-eq v0, v1, :cond_6

    .line 13
    const/4 v9, 0x1

    .line 14
    if-eq v0, v9, :cond_6

    .line 16
    const/4 v2, 0x2

    .line 17
    if-eq v0, v2, :cond_0

    .line 19
    invoke-interface {v3}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-interface {v3}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 26
    move-result-object v0

    .line 27
    const-string v4, "propertyValuesHolder"

    .line 29
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_5

    .line 35
    sget-object v0, Landroidx/vectordrawable/graphics/drawable/a;->c0:[I

    .line 37
    move-object/from16 v10, p4

    .line 39
    invoke-static {p1, p2, v10, v0}, Landroidx/core/content/res/n;->s(Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 42
    move-result-object v11

    .line 43
    const-string v0, "propertyName"

    .line 45
    invoke-static {v11, v3, v0, v1}, Landroidx/core/content/res/n;->m(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;I)Ljava/lang/String;

    .line 48
    move-result-object v4

    .line 49
    const-string v0, "valueType"

    .line 51
    invoke-static {v3, v0}, Landroidx/core/content/res/n;->r(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 54
    move-result v0

    .line 55
    const/4 v1, 0x4

    .line 56
    if-nez v0, :cond_1

    .line 58
    :goto_1
    move-object v0, p0

    .line 59
    move-object v2, p2

    .line 60
    move v5, v1

    .line 61
    move-object v1, p1

    .line 62
    goto :goto_2

    .line 63
    :cond_1
    invoke-virtual {v11, v2, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 66
    move-result v1

    .line 67
    goto :goto_1

    .line 68
    :goto_2
    invoke-static/range {v0 .. v5}, Landroidx/vectordrawable/graphics/drawable/e;->o(Landroid/content/Context;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;I)Landroid/animation/PropertyValuesHolder;

    .line 71
    move-result-object v12

    .line 72
    move v1, v5

    .line 73
    if-nez v12, :cond_2

    .line 75
    invoke-static {v11, v1, v8, v9, v4}, Landroidx/vectordrawable/graphics/drawable/e;->e(Landroid/content/res/TypedArray;IIILjava/lang/String;)Landroid/animation/PropertyValuesHolder;

    .line 78
    move-result-object v12

    .line 79
    :cond_2
    if-eqz v12, :cond_4

    .line 81
    if-nez v7, :cond_3

    .line 83
    new-instance v7, Ljava/util/ArrayList;

    .line 85
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 88
    :cond_3
    invoke-virtual {v7, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 91
    :cond_4
    invoke-virtual {v11}, Landroid/content/res/TypedArray;->recycle()V

    .line 94
    goto :goto_3

    .line 95
    :cond_5
    move-object/from16 v10, p4

    .line 97
    :goto_3
    invoke-interface/range {p3 .. p3}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 100
    move-object/from16 v3, p3

    .line 102
    goto :goto_0

    .line 103
    :cond_6
    if-eqz v7, :cond_8

    .line 105
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 108
    move-result p0

    .line 109
    new-array p1, p0, [Landroid/animation/PropertyValuesHolder;

    .line 111
    :goto_4
    if-ge v8, p0, :cond_7

    .line 113
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 116
    move-result-object p2

    .line 117
    check-cast p2, Landroid/animation/PropertyValuesHolder;

    .line 119
    aput-object p2, p1, v8

    .line 121
    add-int/lit8 v8, v8, 0x1

    .line 123
    goto :goto_4

    .line 124
    :cond_7
    return-object p1

    .line 125
    :cond_8
    return-object v6
.end method

.method private static q(Landroid/animation/ValueAnimator;Landroid/content/res/TypedArray;Landroid/content/res/TypedArray;FLorg/xmlpull/v1/XmlPullParser;)V
    .locals 11

    .prologue
    .line 1
    const/16 v0, 0x12c

    .line 3
    const-string v1, "duration"

    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-static {p1, p4, v1, v2, v0}, Landroidx/core/content/res/n;->k(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;II)I

    .line 9
    move-result v0

    .line 10
    int-to-long v0, v0

    .line 11
    const-string v3, "startOffset"

    .line 13
    invoke-static {p4, v3}, Landroidx/core/content/res/n;->r(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 16
    move-result v3

    .line 17
    const/4 v4, 0x0

    .line 18
    if-nez v3, :cond_0

    .line 20
    move v3, v4

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v3, 0x2

    .line 23
    invoke-virtual {p1, v3, v4}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 26
    move-result v3

    .line 27
    :goto_0
    int-to-long v5, v3

    .line 28
    const-string v3, "valueType"

    .line 30
    invoke-static {p4, v3}, Landroidx/core/content/res/n;->r(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 33
    move-result v3

    .line 34
    const/4 v7, 0x4

    .line 35
    if-nez v3, :cond_1

    .line 37
    move v3, v7

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const/4 v3, 0x7

    .line 40
    invoke-virtual {p1, v3, v7}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 43
    move-result v3

    .line 44
    :goto_1
    const-string v8, "http://schemas.android.com/apk/res/android"

    .line 46
    const-string v9, "valueFrom"

    .line 48
    invoke-interface {p4, v8, v9}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 51
    move-result-object v9

    .line 52
    if-eqz v9, :cond_3

    .line 54
    const-string v9, "valueTo"

    .line 56
    invoke-interface {p4, v8, v9}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 59
    move-result-object v8

    .line 60
    if-eqz v8, :cond_3

    .line 62
    const/4 v8, 0x6

    .line 63
    const/4 v9, 0x5

    .line 64
    if-ne v3, v7, :cond_2

    .line 66
    invoke-static {p1, v9, v8}, Landroidx/vectordrawable/graphics/drawable/e;->f(Landroid/content/res/TypedArray;II)I

    .line 69
    move-result v3

    .line 70
    :cond_2
    const-string v10, ""

    .line 72
    invoke-static {p1, v3, v9, v8, v10}, Landroidx/vectordrawable/graphics/drawable/e;->e(Landroid/content/res/TypedArray;IIILjava/lang/String;)Landroid/animation/PropertyValuesHolder;

    .line 75
    move-result-object v8

    .line 76
    if-eqz v8, :cond_3

    .line 78
    filled-new-array {v8}, [Landroid/animation/PropertyValuesHolder;

    .line 81
    move-result-object v8

    .line 82
    invoke-virtual {p0, v8}, Landroid/animation/ValueAnimator;->setValues([Landroid/animation/PropertyValuesHolder;)V

    .line 85
    :cond_3
    invoke-virtual {p0, v0, v1}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 88
    invoke-virtual {p0, v5, v6}, Landroid/animation/ValueAnimator;->setStartDelay(J)V

    .line 91
    const-string v0, "repeatCount"

    .line 93
    invoke-static {p4, v0}, Landroidx/core/content/res/n;->r(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 96
    move-result v0

    .line 97
    if-nez v0, :cond_4

    .line 99
    goto :goto_2

    .line 100
    :cond_4
    const/4 v0, 0x3

    .line 101
    invoke-virtual {p1, v0, v4}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 104
    move-result v4

    .line 105
    :goto_2
    invoke-virtual {p0, v4}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 108
    const-string v0, "repeatMode"

    .line 110
    invoke-static {p4, v0}, Landroidx/core/content/res/n;->r(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 113
    move-result v0

    .line 114
    if-nez v0, :cond_5

    .line 116
    goto :goto_3

    .line 117
    :cond_5
    invoke-virtual {p1, v7, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 120
    move-result v2

    .line 121
    :goto_3
    invoke-virtual {p0, v2}, Landroid/animation/ValueAnimator;->setRepeatMode(I)V

    .line 124
    if-eqz p2, :cond_6

    .line 126
    invoke-static {p0, p2, v3, p3, p4}, Landroidx/vectordrawable/graphics/drawable/e;->r(Landroid/animation/ValueAnimator;Landroid/content/res/TypedArray;IFLorg/xmlpull/v1/XmlPullParser;)V

    .line 129
    :cond_6
    return-void
.end method

.method private static r(Landroid/animation/ValueAnimator;Landroid/content/res/TypedArray;IFLorg/xmlpull/v1/XmlPullParser;)V
    .locals 5

    .prologue
    .line 1
    check-cast p0, Landroid/animation/ObjectAnimator;

    .line 3
    const-string v0, "pathData"

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-static {p1, p4, v0, v1}, Landroidx/core/content/res/n;->m(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;I)Ljava/lang/String;

    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_3

    .line 12
    const-string v1, "propertyXName"

    .line 14
    const/4 v2, 0x2

    .line 15
    invoke-static {p1, p4, v1, v2}, Landroidx/core/content/res/n;->m(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;I)Ljava/lang/String;

    .line 18
    move-result-object v1

    .line 19
    const-string v3, "propertyYName"

    .line 21
    const/4 v4, 0x3

    .line 22
    invoke-static {p1, p4, v3, v4}, Landroidx/core/content/res/n;->m(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;I)Ljava/lang/String;

    .line 25
    move-result-object p4

    .line 26
    if-eq p2, v2, :cond_0

    .line 28
    const/4 v2, 0x4

    .line 29
    :cond_0
    if-nez v1, :cond_2

    .line 31
    if-eqz p4, :cond_1

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    new-instance p0, Landroid/view/InflateException;

    .line 36
    new-instance p2, Ljava/lang/StringBuilder;

    .line 38
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 41
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getPositionDescription()Ljava/lang/String;

    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    const-string p1, " propertyXName or propertyYName is needed for PathData"

    .line 50
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    move-result-object p1

    .line 57
    invoke-direct {p0, p1}, Landroid/view/InflateException;-><init>(Ljava/lang/String;)V

    .line 60
    throw p0

    .line 61
    :cond_2
    :goto_0
    invoke-static {v0}, Landroidx/core/graphics/r;->e(Ljava/lang/String;)Landroid/graphics/Path;

    .line 64
    move-result-object p1

    .line 65
    const/high16 p2, 0x3f000000    # 0.5f

    .line 67
    mul-float/2addr p3, p2

    .line 68
    invoke-static {p1, p0, p3, v1, p4}, Landroidx/vectordrawable/graphics/drawable/e;->s(Landroid/graphics/Path;Landroid/animation/ObjectAnimator;FLjava/lang/String;Ljava/lang/String;)V

    .line 71
    return-void

    .line 72
    :cond_3
    const-string p2, "propertyName"

    .line 74
    const/4 p3, 0x0

    .line 75
    invoke-static {p1, p4, p2, p3}, Landroidx/core/content/res/n;->m(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;I)Ljava/lang/String;

    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {p0, p1}, Landroid/animation/ObjectAnimator;->setPropertyName(Ljava/lang/String;)V

    .line 82
    return-void
.end method

.method private static s(Landroid/graphics/Path;Landroid/animation/ObjectAnimator;FLjava/lang/String;Ljava/lang/String;)V
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move-object/from16 v2, p3

    .line 7
    move-object/from16 v3, p4

    .line 9
    new-instance v4, Landroid/graphics/PathMeasure;

    .line 11
    const/4 v5, 0x0

    .line 12
    invoke-direct {v4, v0, v5}, Landroid/graphics/PathMeasure;-><init>(Landroid/graphics/Path;Z)V

    .line 15
    new-instance v6, Ljava/util/ArrayList;

    .line 17
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 20
    const/4 v7, 0x0

    .line 21
    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 24
    move-result-object v8

    .line 25
    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 28
    move v8, v7

    .line 29
    :cond_0
    invoke-virtual {v4}, Landroid/graphics/PathMeasure;->getLength()F

    .line 32
    move-result v9

    .line 33
    add-float/2addr v8, v9

    .line 34
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 37
    move-result-object v9

    .line 38
    invoke-virtual {v6, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 41
    invoke-virtual {v4}, Landroid/graphics/PathMeasure;->nextContour()Z

    .line 44
    move-result v9

    .line 45
    if-nez v9, :cond_0

    .line 47
    new-instance v4, Landroid/graphics/PathMeasure;

    .line 49
    invoke-direct {v4, v0, v5}, Landroid/graphics/PathMeasure;-><init>(Landroid/graphics/Path;Z)V

    .line 52
    div-float v0, v8, p2

    .line 54
    float-to-int v0, v0

    .line 55
    const/4 v9, 0x1

    .line 56
    add-int/2addr v0, v9

    .line 57
    const/16 v10, 0x64

    .line 59
    invoke-static {v10, v0}, Ljava/lang/Math;->min(II)I

    .line 62
    move-result v0

    .line 63
    new-array v10, v0, [F

    .line 65
    new-array v11, v0, [F

    .line 67
    const/4 v12, 0x2

    .line 68
    new-array v12, v12, [F

    .line 70
    add-int/lit8 v13, v0, -0x1

    .line 72
    int-to-float v13, v13

    .line 73
    div-float/2addr v8, v13

    .line 74
    move v13, v5

    .line 75
    move v14, v13

    .line 76
    :goto_0
    const/4 v15, 0x0

    .line 77
    if-ge v13, v0, :cond_2

    .line 79
    invoke-virtual {v6, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 82
    move-result-object v16

    .line 83
    check-cast v16, Ljava/lang/Float;

    .line 85
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Float;->floatValue()F

    .line 88
    move-result v16

    .line 89
    move/from16 v17, v5

    .line 91
    sub-float v5, v7, v16

    .line 93
    invoke-virtual {v4, v5, v12, v15}, Landroid/graphics/PathMeasure;->getPosTan(F[F[F)Z

    .line 96
    aget v5, v12, v17

    .line 98
    aput v5, v10, v13

    .line 100
    aget v5, v12, v9

    .line 102
    aput v5, v11, v13

    .line 104
    add-float/2addr v7, v8

    .line 105
    add-int/lit8 v5, v14, 0x1

    .line 107
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 110
    move-result v15

    .line 111
    if-ge v5, v15, :cond_1

    .line 113
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 116
    move-result-object v15

    .line 117
    check-cast v15, Ljava/lang/Float;

    .line 119
    invoke-virtual {v15}, Ljava/lang/Float;->floatValue()F

    .line 122
    move-result v15

    .line 123
    cmpl-float v15, v7, v15

    .line 125
    if-lez v15, :cond_1

    .line 127
    invoke-virtual {v4}, Landroid/graphics/PathMeasure;->nextContour()Z

    .line 130
    move v14, v5

    .line 131
    :cond_1
    add-int/lit8 v13, v13, 0x1

    .line 133
    move/from16 v5, v17

    .line 135
    goto :goto_0

    .line 136
    :cond_2
    if-eqz v2, :cond_3

    .line 138
    invoke-static {v2, v10}, Landroid/animation/PropertyValuesHolder;->ofFloat(Ljava/lang/String;[F)Landroid/animation/PropertyValuesHolder;

    .line 141
    move-result-object v0

    .line 142
    goto :goto_1

    .line 143
    :cond_3
    move-object v0, v15

    .line 144
    :goto_1
    if-eqz v3, :cond_4

    .line 146
    invoke-static {v3, v11}, Landroid/animation/PropertyValuesHolder;->ofFloat(Ljava/lang/String;[F)Landroid/animation/PropertyValuesHolder;

    .line 149
    move-result-object v15

    .line 150
    :cond_4
    if-nez v0, :cond_5

    .line 152
    filled-new-array {v15}, [Landroid/animation/PropertyValuesHolder;

    .line 155
    move-result-object v0

    .line 156
    invoke-virtual {v1, v0}, Landroid/animation/ValueAnimator;->setValues([Landroid/animation/PropertyValuesHolder;)V

    .line 159
    return-void

    .line 160
    :cond_5
    if-nez v15, :cond_6

    .line 162
    filled-new-array {v0}, [Landroid/animation/PropertyValuesHolder;

    .line 165
    move-result-object v0

    .line 166
    invoke-virtual {v1, v0}, Landroid/animation/ValueAnimator;->setValues([Landroid/animation/PropertyValuesHolder;)V

    .line 169
    return-void

    .line 170
    :cond_6
    filled-new-array {v0, v15}, [Landroid/animation/PropertyValuesHolder;

    .line 173
    move-result-object v0

    .line 174
    invoke-virtual {v1, v0}, Landroid/animation/ValueAnimator;->setValues([Landroid/animation/PropertyValuesHolder;)V

    .line 177
    return-void
.end method
