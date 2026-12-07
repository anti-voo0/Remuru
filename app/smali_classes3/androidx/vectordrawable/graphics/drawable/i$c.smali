.class Landroidx/vectordrawable/graphics/drawable/i$c;
.super Landroidx/vectordrawable/graphics/drawable/i$f;
.source "VectorDrawableCompat.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/vectordrawable/graphics/drawable/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "c"
.end annotation


# instance fields
.field private f:[I

.field g:Landroidx/core/content/res/d;

.field h:F

.field i:Landroidx/core/content/res/d;

.field j:F

.field k:F

.field l:F

.field m:F

.field n:F

.field o:Landroid/graphics/Paint$Cap;

.field p:Landroid/graphics/Paint$Join;

.field q:F


# direct methods
.method constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/vectordrawable/graphics/drawable/i$f;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->h:F

    const/high16 v1, 0x3f800000    # 1.0f

    .line 3
    iput v1, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->j:F

    .line 4
    iput v1, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->k:F

    .line 5
    iput v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->l:F

    .line 6
    iput v1, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->m:F

    .line 7
    iput v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->n:F

    .line 8
    sget-object v0, Landroid/graphics/Paint$Cap;->BUTT:Landroid/graphics/Paint$Cap;

    iput-object v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->o:Landroid/graphics/Paint$Cap;

    .line 9
    sget-object v0, Landroid/graphics/Paint$Join;->MITER:Landroid/graphics/Paint$Join;

    iput-object v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->p:Landroid/graphics/Paint$Join;

    const/high16 v0, 0x40800000    # 4.0f

    .line 10
    iput v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->q:F

    return-void
.end method

.method constructor <init>(Landroidx/vectordrawable/graphics/drawable/i$c;)V
    .locals 2

    .prologue
    .line 11
    invoke-direct {p0, p1}, Landroidx/vectordrawable/graphics/drawable/i$f;-><init>(Landroidx/vectordrawable/graphics/drawable/i$f;)V

    const/4 v0, 0x0

    .line 12
    iput v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->h:F

    const/high16 v1, 0x3f800000    # 1.0f

    .line 13
    iput v1, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->j:F

    .line 14
    iput v1, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->k:F

    .line 15
    iput v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->l:F

    .line 16
    iput v1, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->m:F

    .line 17
    iput v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->n:F

    .line 18
    sget-object v0, Landroid/graphics/Paint$Cap;->BUTT:Landroid/graphics/Paint$Cap;

    iput-object v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->o:Landroid/graphics/Paint$Cap;

    .line 19
    sget-object v0, Landroid/graphics/Paint$Join;->MITER:Landroid/graphics/Paint$Join;

    iput-object v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->p:Landroid/graphics/Paint$Join;

    const/high16 v0, 0x40800000    # 4.0f

    .line 20
    iput v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->q:F

    .line 21
    iget-object v0, p1, Landroidx/vectordrawable/graphics/drawable/i$c;->f:[I

    iput-object v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->f:[I

    .line 22
    iget-object v0, p1, Landroidx/vectordrawable/graphics/drawable/i$c;->g:Landroidx/core/content/res/d;

    iput-object v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->g:Landroidx/core/content/res/d;

    .line 23
    iget v0, p1, Landroidx/vectordrawable/graphics/drawable/i$c;->h:F

    iput v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->h:F

    .line 24
    iget v0, p1, Landroidx/vectordrawable/graphics/drawable/i$c;->j:F

    iput v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->j:F

    .line 25
    iget-object v0, p1, Landroidx/vectordrawable/graphics/drawable/i$c;->i:Landroidx/core/content/res/d;

    iput-object v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->i:Landroidx/core/content/res/d;

    .line 26
    iget v0, p1, Landroidx/vectordrawable/graphics/drawable/i$f;->c:I

    iput v0, p0, Landroidx/vectordrawable/graphics/drawable/i$f;->c:I

    .line 27
    iget v0, p1, Landroidx/vectordrawable/graphics/drawable/i$c;->k:F

    iput v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->k:F

    .line 28
    iget v0, p1, Landroidx/vectordrawable/graphics/drawable/i$c;->l:F

    iput v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->l:F

    .line 29
    iget v0, p1, Landroidx/vectordrawable/graphics/drawable/i$c;->m:F

    iput v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->m:F

    .line 30
    iget v0, p1, Landroidx/vectordrawable/graphics/drawable/i$c;->n:F

    iput v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->n:F

    .line 31
    iget-object v0, p1, Landroidx/vectordrawable/graphics/drawable/i$c;->o:Landroid/graphics/Paint$Cap;

    iput-object v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->o:Landroid/graphics/Paint$Cap;

    .line 32
    iget-object v0, p1, Landroidx/vectordrawable/graphics/drawable/i$c;->p:Landroid/graphics/Paint$Join;

    iput-object v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->p:Landroid/graphics/Paint$Join;

    .line 33
    iget p1, p1, Landroidx/vectordrawable/graphics/drawable/i$c;->q:F

    iput p1, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->q:F

    return-void
.end method

.method private i(ILandroid/graphics/Paint$Cap;)Landroid/graphics/Paint$Cap;
    .locals 1

    .prologue
    .line 1
    if-eqz p1, :cond_2

    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p1, v0, :cond_1

    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p1, v0, :cond_0

    .line 9
    return-object p2

    .line 10
    :cond_0
    sget-object p1, Landroid/graphics/Paint$Cap;->SQUARE:Landroid/graphics/Paint$Cap;

    .line 12
    return-object p1

    .line 13
    :cond_1
    sget-object p1, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    .line 15
    return-object p1

    .line 16
    :cond_2
    sget-object p1, Landroid/graphics/Paint$Cap;->BUTT:Landroid/graphics/Paint$Cap;

    .line 18
    return-object p1
.end method

.method private j(ILandroid/graphics/Paint$Join;)Landroid/graphics/Paint$Join;
    .locals 1

    .prologue
    .line 1
    if-eqz p1, :cond_2

    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p1, v0, :cond_1

    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p1, v0, :cond_0

    .line 9
    return-object p2

    .line 10
    :cond_0
    sget-object p1, Landroid/graphics/Paint$Join;->BEVEL:Landroid/graphics/Paint$Join;

    .line 12
    return-object p1

    .line 13
    :cond_1
    sget-object p1, Landroid/graphics/Paint$Join;->ROUND:Landroid/graphics/Paint$Join;

    .line 15
    return-object p1

    .line 16
    :cond_2
    sget-object p1, Landroid/graphics/Paint$Join;->MITER:Landroid/graphics/Paint$Join;

    .line 18
    return-object p1
.end method

.method private l(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;Landroid/content/res/Resources$Theme;)V
    .locals 7

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->f:[I

    .line 4
    const-string v0, "pathData"

    .line 6
    invoke-static {p2, v0}, Landroidx/core/content/res/n;->r(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 12
    return-void

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_1

    .line 20
    iput-object v0, p0, Landroidx/vectordrawable/graphics/drawable/i$f;->b:Ljava/lang/String;

    .line 22
    :cond_1
    const/4 v0, 0x2

    .line 23
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_2

    .line 29
    invoke-static {v0}, Landroidx/core/graphics/r;->d(Ljava/lang/String;)[Landroidx/core/graphics/r$b;

    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Landroidx/vectordrawable/graphics/drawable/i$f;->a:[Landroidx/core/graphics/r$b;

    .line 35
    :cond_2
    const/4 v5, 0x1

    .line 36
    const/4 v6, 0x0

    .line 37
    const-string v4, "fillColor"

    .line 39
    move-object v1, p1

    .line 40
    move-object v2, p2

    .line 41
    move-object v3, p3

    .line 42
    invoke-static/range {v1 .. v6}, Landroidx/core/content/res/n;->i(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;Landroid/content/res/Resources$Theme;Ljava/lang/String;II)Landroidx/core/content/res/d;

    .line 45
    move-result-object p1

    .line 46
    move-object v0, v1

    .line 47
    move-object v1, v2

    .line 48
    move-object v2, v3

    .line 49
    iput-object p1, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->i:Landroidx/core/content/res/d;

    .line 51
    iget p1, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->k:F

    .line 53
    const-string p2, "fillAlpha"

    .line 55
    invoke-static {v1, p2}, Landroidx/core/content/res/n;->r(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 58
    move-result p2

    .line 59
    if-nez p2, :cond_3

    .line 61
    goto :goto_0

    .line 62
    :cond_3
    const/16 p2, 0xc

    .line 64
    invoke-virtual {v0, p2, p1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 67
    move-result p1

    .line 68
    :goto_0
    iput p1, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->k:F

    .line 70
    const-string p1, "strokeLineCap"

    .line 72
    invoke-static {v1, p1}, Landroidx/core/content/res/n;->r(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 75
    move-result p1

    .line 76
    const/4 p2, -0x1

    .line 77
    if-nez p1, :cond_4

    .line 79
    move p1, p2

    .line 80
    goto :goto_1

    .line 81
    :cond_4
    const/16 p1, 0x8

    .line 83
    invoke-virtual {v0, p1, p2}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 86
    move-result p1

    .line 87
    :goto_1
    iget-object p3, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->o:Landroid/graphics/Paint$Cap;

    .line 89
    invoke-direct {p0, p1, p3}, Landroidx/vectordrawable/graphics/drawable/i$c;->i(ILandroid/graphics/Paint$Cap;)Landroid/graphics/Paint$Cap;

    .line 92
    move-result-object p1

    .line 93
    iput-object p1, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->o:Landroid/graphics/Paint$Cap;

    .line 95
    const-string p1, "strokeLineJoin"

    .line 97
    invoke-static {v1, p1}, Landroidx/core/content/res/n;->r(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 100
    move-result p1

    .line 101
    if-nez p1, :cond_5

    .line 103
    goto :goto_2

    .line 104
    :cond_5
    const/16 p1, 0x9

    .line 106
    invoke-virtual {v0, p1, p2}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 109
    move-result p2

    .line 110
    :goto_2
    iget-object p1, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->p:Landroid/graphics/Paint$Join;

    .line 112
    invoke-direct {p0, p2, p1}, Landroidx/vectordrawable/graphics/drawable/i$c;->j(ILandroid/graphics/Paint$Join;)Landroid/graphics/Paint$Join;

    .line 115
    move-result-object p1

    .line 116
    iput-object p1, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->p:Landroid/graphics/Paint$Join;

    .line 118
    iget p1, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->q:F

    .line 120
    const-string p2, "strokeMiterLimit"

    .line 122
    invoke-static {v1, p2}, Landroidx/core/content/res/n;->r(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 125
    move-result p2

    .line 126
    if-nez p2, :cond_6

    .line 128
    goto :goto_3

    .line 129
    :cond_6
    const/16 p2, 0xa

    .line 131
    invoke-virtual {v0, p2, p1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 134
    move-result p1

    .line 135
    :goto_3
    iput p1, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->q:F

    .line 137
    const/4 v4, 0x3

    .line 138
    const/4 v5, 0x0

    .line 139
    const-string v3, "strokeColor"

    .line 141
    invoke-static/range {v0 .. v5}, Landroidx/core/content/res/n;->i(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;Landroid/content/res/Resources$Theme;Ljava/lang/String;II)Landroidx/core/content/res/d;

    .line 144
    move-result-object p1

    .line 145
    iput-object p1, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->g:Landroidx/core/content/res/d;

    .line 147
    iget p1, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->j:F

    .line 149
    const-string p2, "strokeAlpha"

    .line 151
    invoke-static {v1, p2}, Landroidx/core/content/res/n;->r(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 154
    move-result p2

    .line 155
    if-nez p2, :cond_7

    .line 157
    goto :goto_4

    .line 158
    :cond_7
    const/16 p2, 0xb

    .line 160
    invoke-virtual {v0, p2, p1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 163
    move-result p1

    .line 164
    :goto_4
    iput p1, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->j:F

    .line 166
    iget p1, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->h:F

    .line 168
    const-string p2, "strokeWidth"

    .line 170
    invoke-static {v1, p2}, Landroidx/core/content/res/n;->r(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 173
    move-result p2

    .line 174
    if-nez p2, :cond_8

    .line 176
    goto :goto_5

    .line 177
    :cond_8
    const/4 p2, 0x4

    .line 178
    invoke-virtual {v0, p2, p1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 181
    move-result p1

    .line 182
    :goto_5
    iput p1, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->h:F

    .line 184
    iget p1, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->m:F

    .line 186
    const-string p2, "trimPathEnd"

    .line 188
    invoke-static {v1, p2}, Landroidx/core/content/res/n;->r(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 191
    move-result p2

    .line 192
    if-nez p2, :cond_9

    .line 194
    goto :goto_6

    .line 195
    :cond_9
    const/4 p2, 0x6

    .line 196
    invoke-virtual {v0, p2, p1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 199
    move-result p1

    .line 200
    :goto_6
    iput p1, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->m:F

    .line 202
    iget p1, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->n:F

    .line 204
    const-string p2, "trimPathOffset"

    .line 206
    invoke-static {v1, p2}, Landroidx/core/content/res/n;->r(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 209
    move-result p2

    .line 210
    if-nez p2, :cond_a

    .line 212
    goto :goto_7

    .line 213
    :cond_a
    const/4 p2, 0x7

    .line 214
    invoke-virtual {v0, p2, p1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 217
    move-result p1

    .line 218
    :goto_7
    iput p1, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->n:F

    .line 220
    iget p1, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->l:F

    .line 222
    const-string p2, "trimPathStart"

    .line 224
    invoke-static {v1, p2}, Landroidx/core/content/res/n;->r(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 227
    move-result p2

    .line 228
    if-nez p2, :cond_b

    .line 230
    goto :goto_8

    .line 231
    :cond_b
    const/4 p2, 0x5

    .line 232
    invoke-virtual {v0, p2, p1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 235
    move-result p1

    .line 236
    :goto_8
    iput p1, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->l:F

    .line 238
    iget p1, p0, Landroidx/vectordrawable/graphics/drawable/i$f;->c:I

    .line 240
    const-string p2, "fillType"

    .line 242
    invoke-static {v1, p2}, Landroidx/core/content/res/n;->r(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 245
    move-result p2

    .line 246
    if-nez p2, :cond_c

    .line 248
    goto :goto_9

    .line 249
    :cond_c
    const/16 p2, 0xd

    .line 251
    invoke-virtual {v0, p2, p1}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 254
    move-result p1

    .line 255
    :goto_9
    iput p1, p0, Landroidx/vectordrawable/graphics/drawable/i$f;->c:I

    .line 257
    return-void
.end method


# virtual methods
.method public a()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->i:Landroidx/core/content/res/d;

    .line 3
    invoke-virtual {v0}, Landroidx/core/content/res/d;->i()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 9
    iget-object v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->g:Landroidx/core/content/res/d;

    .line 11
    invoke-virtual {v0}, Landroidx/core/content/res/d;->i()Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    return v0

    .line 20
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 21
    return v0
.end method

.method public b([I)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->i:Landroidx/core/content/res/d;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/core/content/res/d;->j([I)Z

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->g:Landroidx/core/content/res/d;

    .line 9
    invoke-virtual {v1, p1}, Landroidx/core/content/res/d;->j([I)Z

    .line 12
    move-result p1

    .line 13
    or-int/2addr p1, v0

    .line 14
    return p1
.end method

.method public c(Landroid/content/res/Resources$Theme;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public d()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->f:[I

    .line 3
    if-eqz v0, :cond_0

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

.method getFillAlpha()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->k:F

    .line 3
    return v0
.end method

.method getFillColor()I
    .locals 1
    .annotation build Landroidx/annotation/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->i:Landroidx/core/content/res/d;

    .line 3
    invoke-virtual {v0}, Landroidx/core/content/res/d;->e()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method getStrokeAlpha()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->j:F

    .line 3
    return v0
.end method

.method getStrokeColor()I
    .locals 1
    .annotation build Landroidx/annotation/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->g:Landroidx/core/content/res/d;

    .line 3
    invoke-virtual {v0}, Landroidx/core/content/res/d;->e()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method getStrokeWidth()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->h:F

    .line 3
    return v0
.end method

.method getTrimPathEnd()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->m:F

    .line 3
    return v0
.end method

.method getTrimPathOffset()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->n:F

    .line 3
    return v0
.end method

.method getTrimPathStart()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->l:F

    .line 3
    return v0
.end method

.method public k(Landroid/content/res/Resources;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;Lorg/xmlpull/v1/XmlPullParser;)V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/vectordrawable/graphics/drawable/a;->t:[I

    .line 3
    invoke-static {p1, p3, p2, v0}, Landroidx/core/content/res/n;->s(Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p0, p1, p4, p3}, Landroidx/vectordrawable/graphics/drawable/i$c;->l(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;Landroid/content/res/Resources$Theme;)V

    .line 10
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 13
    return-void
.end method

.method setFillAlpha(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->k:F

    .line 3
    return-void
.end method

.method setFillColor(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->i:Landroidx/core/content/res/d;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/core/content/res/d;->k(I)V

    .line 6
    return-void
.end method

.method setStrokeAlpha(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->j:F

    .line 3
    return-void
.end method

.method setStrokeColor(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->g:Landroidx/core/content/res/d;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/core/content/res/d;->k(I)V

    .line 6
    return-void
.end method

.method setStrokeWidth(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->h:F

    .line 3
    return-void
.end method

.method setTrimPathEnd(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->m:F

    .line 3
    return-void
.end method

.method setTrimPathOffset(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->n:F

    .line 3
    return-void
.end method

.method setTrimPathStart(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/vectordrawable/graphics/drawable/i$c;->l:F

    .line 3
    return-void
.end method
