.class public Landroidx/vectordrawable/graphics/drawable/d;
.super Ljava/lang/Object;
.source "AnimationUtilsCompat.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method private static a(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)Landroid/view/animation/Interpolator;
    .locals 8
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Lorg/xmlpull/v1/XmlPullParser;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;,
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x3

    .line 4
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 7
    move-result v3

    .line 8
    const/4 v4, 0x0

    .line 9
    :goto_0
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 12
    move-result v5

    .line 13
    if-ne v5, v2, :cond_0

    .line 15
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 18
    move-result v6

    .line 19
    if-le v6, v3, :cond_c

    .line 21
    :cond_0
    if-eq v5, v1, :cond_c

    .line 23
    if-eq v5, v0, :cond_1

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    invoke-static {p1}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    .line 29
    move-result-object v4

    .line 30
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 33
    move-result-object v5

    .line 34
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    const/4 v6, -0x1

    .line 38
    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    .line 41
    move-result v7

    .line 42
    sparse-switch v7, :sswitch_data_0

    .line 45
    goto/16 :goto_1

    .line 47
    :sswitch_0
    const-string v7, "cycleInterpolator"

    .line 49
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    move-result v5

    .line 53
    if-nez v5, :cond_2

    .line 55
    goto/16 :goto_1

    .line 57
    :cond_2
    const/16 v6, 0x9

    .line 59
    goto/16 :goto_1

    .line 61
    :sswitch_1
    const-string v7, "accelerateDecelerateInterpolator"

    .line 63
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    move-result v5

    .line 67
    if-nez v5, :cond_3

    .line 69
    goto/16 :goto_1

    .line 71
    :cond_3
    const/16 v6, 0x8

    .line 73
    goto/16 :goto_1

    .line 75
    :sswitch_2
    const-string v7, "decelerateInterpolator"

    .line 77
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 80
    move-result v5

    .line 81
    if-nez v5, :cond_4

    .line 83
    goto :goto_1

    .line 84
    :cond_4
    const/4 v6, 0x7

    .line 85
    goto :goto_1

    .line 86
    :sswitch_3
    const-string v7, "anticipateOvershootInterpolator"

    .line 88
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 91
    move-result v5

    .line 92
    if-nez v5, :cond_5

    .line 94
    goto :goto_1

    .line 95
    :cond_5
    const/4 v6, 0x6

    .line 96
    goto :goto_1

    .line 97
    :sswitch_4
    const-string v7, "overshootInterpolator"

    .line 99
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 102
    move-result v5

    .line 103
    if-nez v5, :cond_6

    .line 105
    goto :goto_1

    .line 106
    :cond_6
    const/4 v6, 0x5

    .line 107
    goto :goto_1

    .line 108
    :sswitch_5
    const-string v7, "bounceInterpolator"

    .line 110
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 113
    move-result v5

    .line 114
    if-nez v5, :cond_7

    .line 116
    goto :goto_1

    .line 117
    :cond_7
    const/4 v6, 0x4

    .line 118
    goto :goto_1

    .line 119
    :sswitch_6
    const-string v7, "accelerateInterpolator"

    .line 121
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 124
    move-result v5

    .line 125
    if-nez v5, :cond_8

    .line 127
    goto :goto_1

    .line 128
    :cond_8
    move v6, v2

    .line 129
    goto :goto_1

    .line 130
    :sswitch_7
    const-string v7, "linearInterpolator"

    .line 132
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 135
    move-result v5

    .line 136
    if-nez v5, :cond_9

    .line 138
    goto :goto_1

    .line 139
    :cond_9
    move v6, v0

    .line 140
    goto :goto_1

    .line 141
    :sswitch_8
    const-string v7, "anticipateInterpolator"

    .line 143
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 146
    move-result v5

    .line 147
    if-nez v5, :cond_a

    .line 149
    goto :goto_1

    .line 150
    :cond_a
    move v6, v1

    .line 151
    goto :goto_1

    .line 152
    :sswitch_9
    const-string v7, "pathInterpolator"

    .line 154
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 157
    move-result v5

    .line 158
    if-nez v5, :cond_b

    .line 160
    goto :goto_1

    .line 161
    :cond_b
    const/4 v6, 0x0

    .line 162
    :goto_1
    packed-switch v6, :pswitch_data_0

    .line 165
    new-instance p0, Ljava/lang/RuntimeException;

    .line 167
    new-instance v0, Ljava/lang/StringBuilder;

    .line 169
    const-string v1, "Unknown interpolator name: "

    .line 171
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 174
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 177
    move-result-object p1

    .line 178
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 184
    move-result-object p1

    .line 185
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 188
    throw p0

    .line 189
    :pswitch_0
    new-instance v5, Landroid/view/animation/CycleInterpolator;

    .line 191
    invoke-direct {v5, p0, v4}, Landroid/view/animation/CycleInterpolator;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 194
    :goto_2
    move-object v4, v5

    .line 195
    goto/16 :goto_0

    .line 197
    :pswitch_1
    new-instance v4, Landroid/view/animation/AccelerateDecelerateInterpolator;

    .line 199
    invoke-direct {v4}, Landroid/view/animation/AccelerateDecelerateInterpolator;-><init>()V

    .line 202
    goto/16 :goto_0

    .line 204
    :pswitch_2
    new-instance v5, Landroid/view/animation/DecelerateInterpolator;

    .line 206
    invoke-direct {v5, p0, v4}, Landroid/view/animation/DecelerateInterpolator;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 209
    goto :goto_2

    .line 210
    :pswitch_3
    new-instance v5, Landroid/view/animation/AnticipateOvershootInterpolator;

    .line 212
    invoke-direct {v5, p0, v4}, Landroid/view/animation/AnticipateOvershootInterpolator;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 215
    goto :goto_2

    .line 216
    :pswitch_4
    new-instance v5, Landroid/view/animation/OvershootInterpolator;

    .line 218
    invoke-direct {v5, p0, v4}, Landroid/view/animation/OvershootInterpolator;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 221
    goto :goto_2

    .line 222
    :pswitch_5
    new-instance v4, Landroid/view/animation/BounceInterpolator;

    .line 224
    invoke-direct {v4}, Landroid/view/animation/BounceInterpolator;-><init>()V

    .line 227
    goto/16 :goto_0

    .line 229
    :pswitch_6
    new-instance v5, Landroid/view/animation/AccelerateInterpolator;

    .line 231
    invoke-direct {v5, p0, v4}, Landroid/view/animation/AccelerateInterpolator;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 234
    goto :goto_2

    .line 235
    :pswitch_7
    new-instance v4, Landroid/view/animation/LinearInterpolator;

    .line 237
    invoke-direct {v4}, Landroid/view/animation/LinearInterpolator;-><init>()V

    .line 240
    goto/16 :goto_0

    .line 242
    :pswitch_8
    new-instance v5, Landroid/view/animation/AnticipateInterpolator;

    .line 244
    invoke-direct {v5, p0, v4}, Landroid/view/animation/AnticipateInterpolator;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 247
    goto :goto_2

    .line 248
    :pswitch_9
    new-instance v5, Landroidx/vectordrawable/graphics/drawable/g;

    .line 250
    invoke-direct {v5, p0, v4, p1}, Landroidx/vectordrawable/graphics/drawable/g;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Lorg/xmlpull/v1/XmlPullParser;)V

    .line 253
    goto :goto_2

    .line 254
    :cond_c
    if-eqz v4, :cond_d

    .line 256
    return-object v4

    .line 257
    :cond_d
    new-instance p0, Ljava/lang/RuntimeException;

    .line 259
    const-string p1, "Failed to parse interpolator, no start tag found"

    .line 261
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 264
    throw p0

    .line 42
    :sswitch_data_0
    .sparse-switch
        -0x7f940e74 -> :sswitch_9
        -0x7e6a32af -> :sswitch_8
        -0x4a6a6374 -> :sswitch_7
        -0x37c84bbc -> :sswitch_6
        -0x1959f891 -> :sswitch_5
        0x47157032 -> :sswitch_4
        0x57bd66e8 -> :sswitch_3
        0x74facf23 -> :sswitch_2
        0x7861c260 -> :sswitch_1
        0x797d0ccd -> :sswitch_0
    .end sparse-switch

    .line 162
    :pswitch_data_0
    .packed-switch 0x0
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

.method public static b(Landroid/content/Context;I)Landroid/view/animation/Interpolator;
    .locals 0
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # I
        .annotation build Landroidx/annotation/a;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/content/res/Resources$NotFoundException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroid/view/animation/AnimationUtils;->loadInterpolator(Landroid/content/Context;I)Landroid/view/animation/Interpolator;

    .line 4
    move-result-object p0

    .line 5
    const-string p1, "Failed to parse interpolator, no start tag found"

    .line 7
    invoke-static {p0, p1}, Landroidx/core/util/o;->e(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    return-object p0
.end method
