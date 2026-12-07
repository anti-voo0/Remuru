.class public Lcom/google/android/material/shape/c0;
.super Ljava/lang/Object;
.source "StateListSizeChange.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/shape/c0$a;,
        Lcom/google/android/material/shape/c0$b;,
        Lcom/google/android/material/shape/c0$c;
    }
.end annotation


# static fields
.field private static final e:I = 0xa


# instance fields
.field a:I

.field private b:Lcom/google/android/material/shape/c0$a;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field c:[[I
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field d:[Lcom/google/android/material/shape/c0$a;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/16 v0, 0xa

    .line 6
    new-array v1, v0, [[I

    .line 8
    iput-object v1, p0, Lcom/google/android/material/shape/c0;->c:[[I

    .line 10
    new-array v0, v0, [Lcom/google/android/material/shape/c0$a;

    .line 12
    iput-object v0, p0, Lcom/google/android/material/shape/c0;->d:[Lcom/google/android/material/shape/c0$a;

    .line 14
    return-void
.end method

.method private a([ILcom/google/android/material/shape/c0$a;)V
    .locals 2
    .param p1    # [I
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Lcom/google/android/material/shape/c0$a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/shape/c0;->a:I

    .line 3
    if-eqz v0, :cond_0

    .line 5
    array-length v1, p1

    .line 6
    if-nez v1, :cond_1

    .line 8
    :cond_0
    iput-object p2, p0, Lcom/google/android/material/shape/c0;->b:Lcom/google/android/material/shape/c0$a;

    .line 10
    :cond_1
    iget-object v1, p0, Lcom/google/android/material/shape/c0;->c:[[I

    .line 12
    array-length v1, v1

    .line 13
    if-lt v0, v1, :cond_2

    .line 15
    add-int/lit8 v1, v0, 0xa

    .line 17
    invoke-direct {p0, v0, v1}, Lcom/google/android/material/shape/c0;->g(II)V

    .line 20
    :cond_2
    iget-object v0, p0, Lcom/google/android/material/shape/c0;->c:[[I

    .line 22
    iget v1, p0, Lcom/google/android/material/shape/c0;->a:I

    .line 24
    aput-object p1, v0, v1

    .line 26
    iget-object p1, p0, Lcom/google/android/material/shape/c0;->d:[Lcom/google/android/material/shape/c0$a;

    .line 28
    aput-object p2, p1, v1

    .line 30
    add-int/lit8 v1, v1, 0x1

    .line 32
    iput v1, p0, Lcom/google/android/material/shape/c0;->a:I

    .line 34
    return-void
.end method

.method public static b(Landroid/content/Context;Landroid/content/res/TypedArray;I)Lcom/google/android/material/shape/c0;
    .locals 5
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroid/content/res/TypedArray;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/i1;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 5
    move-result p1

    .line 6
    const/4 p2, 0x0

    .line 7
    if-nez p1, :cond_0

    .line 9
    return-object p2

    .line 10
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getResourceTypeName(I)Ljava/lang/String;

    .line 17
    move-result-object v0

    .line 18
    const-string v1, "xml"

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_1

    .line 26
    return-object p2

    .line 27
    :cond_1
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    .line 34
    move-result-object p1
    :try_end_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    :try_start_1
    new-instance v0, Lcom/google/android/material/shape/c0;

    .line 37
    invoke-direct {v0}, Lcom/google/android/material/shape/c0;-><init>()V

    .line 40
    invoke-static {p1}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    .line 43
    move-result-object v1

    .line 44
    :goto_0
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 47
    move-result v2

    .line 48
    const/4 v3, 0x2

    .line 49
    if-eq v2, v3, :cond_2

    .line 51
    const/4 v4, 0x1

    .line 52
    if-eq v2, v4, :cond_2

    .line 54
    goto :goto_0

    .line 55
    :cond_2
    if-ne v2, v3, :cond_4

    .line 57
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 60
    move-result-object v2

    .line 61
    const-string v3, "selector"

    .line 63
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    move-result v2

    .line 67
    if-eqz v2, :cond_3

    .line 69
    invoke-virtual {p0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 72
    move-result-object v2

    .line 73
    invoke-direct {v0, p0, p1, v1, v2}, Lcom/google/android/material/shape/c0;->j(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 76
    goto :goto_1

    .line 77
    :catchall_0
    move-exception p0

    .line 78
    goto :goto_2

    .line 79
    :cond_3
    :goto_1
    :try_start_2
    invoke-interface {p1}, Landroid/content/res/XmlResourceParser;->close()V
    :try_end_2
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_2 .. :try_end_2} :catch_0

    .line 82
    return-object v0

    .line 83
    :cond_4
    :try_start_3
    new-instance p0, Lorg/xmlpull/v1/XmlPullParserException;

    .line 85
    const-string v0, "No start tag found"

    .line 87
    invoke-direct {p0, v0}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    .line 90
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 91
    :goto_2
    if-eqz p1, :cond_5

    .line 93
    :try_start_4
    invoke-interface {p1}, Landroid/content/res/XmlResourceParser;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 96
    goto :goto_3

    .line 97
    :catchall_1
    move-exception p1

    .line 98
    :try_start_5
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 101
    :cond_5
    :goto_3
    throw p0
    :try_end_5
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_5 .. :try_end_5} :catch_0
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_5 .. :try_end_5} :catch_0

    .line 102
    :catch_0
    return-object p2
.end method

.method private e(Landroid/content/res/TypedArray;ILcom/google/android/material/shape/c0$b;)Lcom/google/android/material/shape/c0$b;
    .locals 2
    .param p1    # Landroid/content/res/TypedArray;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Lcom/google/android/material/shape/c0$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    .line 4
    move-result-object p2

    .line 5
    if-nez p2, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget v0, p2, Landroid/util/TypedValue;->type:I

    .line 10
    const/4 v1, 0x5

    .line 11
    if-ne v0, v1, :cond_1

    .line 13
    new-instance p3, Lcom/google/android/material/shape/c0$b;

    .line 15
    sget-object v0, Lcom/google/android/material/shape/c0$c;->PIXELS:Lcom/google/android/material/shape/c0$c;

    .line 17
    iget p2, p2, Landroid/util/TypedValue;->data:I

    .line 19
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getResources()Landroid/content/res/Resources;

    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 26
    move-result-object p1

    .line 27
    invoke-static {p2, p1}, Landroid/util/TypedValue;->complexToDimensionPixelSize(ILandroid/util/DisplayMetrics;)I

    .line 30
    move-result p1

    .line 31
    int-to-float p1, p1

    .line 32
    invoke-direct {p3, v0, p1}, Lcom/google/android/material/shape/c0$b;-><init>(Lcom/google/android/material/shape/c0$c;F)V

    .line 35
    return-object p3

    .line 36
    :cond_1
    const/4 p1, 0x6

    .line 37
    if-ne v0, p1, :cond_2

    .line 39
    new-instance p1, Lcom/google/android/material/shape/c0$b;

    .line 41
    sget-object p3, Lcom/google/android/material/shape/c0$c;->PERCENT:Lcom/google/android/material/shape/c0$c;

    .line 43
    const/high16 v0, 0x3f800000    # 1.0f

    .line 45
    invoke-virtual {p2, v0, v0}, Landroid/util/TypedValue;->getFraction(FF)F

    .line 48
    move-result p2

    .line 49
    invoke-direct {p1, p3, p2}, Lcom/google/android/material/shape/c0$b;-><init>(Lcom/google/android/material/shape/c0$c;F)V

    .line 52
    return-object p1

    .line 53
    :cond_2
    :goto_0
    return-object p3
.end method

.method private g(II)V
    .locals 3

    .prologue
    .line 1
    new-array v0, p2, [[I

    .line 3
    iget-object v1, p0, Lcom/google/android/material/shape/c0;->c:[[I

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-static {v1, v2, v0, v2, p1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 9
    iput-object v0, p0, Lcom/google/android/material/shape/c0;->c:[[I

    .line 11
    new-array p2, p2, [Lcom/google/android/material/shape/c0$a;

    .line 13
    iget-object v0, p0, Lcom/google/android/material/shape/c0;->d:[Lcom/google/android/material/shape/c0$a;

    .line 15
    invoke-static {v0, v2, p2, v2, p1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 18
    iput-object p2, p0, Lcom/google/android/material/shape/c0;->d:[Lcom/google/android/material/shape/c0$a;

    .line 20
    return-void
.end method

.method private h([I)I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/c0;->c:[[I

    .line 3
    const/4 v1, 0x0

    .line 4
    :goto_0
    iget v2, p0, Lcom/google/android/material/shape/c0;->a:I

    .line 6
    if-ge v1, v2, :cond_1

    .line 8
    aget-object v2, v0, v1

    .line 10
    invoke-static {v2, p1}, Landroid/util/StateSet;->stateSetMatches([I[I)Z

    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_0

    .line 16
    return v1

    .line 17
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 p1, -0x1

    .line 21
    return p1
.end method

.method private j(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)V
    .locals 11
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Lorg/xmlpull/v1/XmlPullParser;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Landroid/util/AttributeSet;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Landroid/content/res/Resources$Theme;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;,
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    add-int/2addr v0, v1

    .line 7
    :cond_0
    :goto_0
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 10
    move-result v2

    .line 11
    if-eq v2, v1, :cond_7

    .line 13
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 16
    move-result v3

    .line 17
    if-ge v3, v0, :cond_1

    .line 19
    const/4 v4, 0x3

    .line 20
    if-eq v2, v4, :cond_7

    .line 22
    :cond_1
    const/4 v4, 0x2

    .line 23
    if-ne v2, v4, :cond_0

    .line 25
    if-gt v3, v0, :cond_0

    .line 27
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 30
    move-result-object v2

    .line 31
    const-string v3, "item"

    .line 33
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    move-result v2

    .line 37
    if-nez v2, :cond_2

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 43
    move-result-object v2

    .line 44
    const/4 v3, 0x0

    .line 45
    if-nez p4, :cond_3

    .line 47
    sget-object v4, Lk5/a$o;->td:[I

    .line 49
    invoke-virtual {v2, p3, v4}, Landroid/content/res/Resources;->obtainAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 52
    move-result-object v2

    .line 53
    goto :goto_1

    .line 54
    :cond_3
    sget-object v2, Lk5/a$o;->td:[I

    .line 56
    invoke-virtual {p4, p3, v2, v3, v3}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 59
    move-result-object v2

    .line 60
    :goto_1
    sget v4, Lk5/a$o;->ud:I

    .line 62
    const/4 v5, 0x0

    .line 63
    invoke-direct {p0, v2, v4, v5}, Lcom/google/android/material/shape/c0;->e(Landroid/content/res/TypedArray;ILcom/google/android/material/shape/c0$b;)Lcom/google/android/material/shape/c0$b;

    .line 66
    move-result-object v4

    .line 67
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    .line 70
    invoke-interface {p3}, Landroid/util/AttributeSet;->getAttributeCount()I

    .line 73
    move-result v2

    .line 74
    new-array v5, v2, [I

    .line 76
    move v6, v3

    .line 77
    move v7, v6

    .line 78
    :goto_2
    if-ge v6, v2, :cond_6

    .line 80
    invoke-interface {p3, v6}, Landroid/util/AttributeSet;->getAttributeNameResource(I)I

    .line 83
    move-result v8

    .line 84
    sget v9, Lk5/a$c;->Cf:I

    .line 86
    if-eq v8, v9, :cond_5

    .line 88
    add-int/lit8 v9, v7, 0x1

    .line 90
    invoke-interface {p3, v6, v3}, Landroid/util/AttributeSet;->getAttributeBooleanValue(IZ)Z

    .line 93
    move-result v10

    .line 94
    if-eqz v10, :cond_4

    .line 96
    goto :goto_3

    .line 97
    :cond_4
    neg-int v8, v8

    .line 98
    :goto_3
    aput v8, v5, v7

    .line 100
    move v7, v9

    .line 101
    :cond_5
    add-int/lit8 v6, v6, 0x1

    .line 103
    goto :goto_2

    .line 104
    :cond_6
    invoke-static {v5, v7}, Landroid/util/StateSet;->trimStateSet([II)[I

    .line 107
    move-result-object v2

    .line 108
    new-instance v3, Lcom/google/android/material/shape/c0$a;

    .line 110
    invoke-direct {v3, v4}, Lcom/google/android/material/shape/c0$a;-><init>(Lcom/google/android/material/shape/c0$b;)V

    .line 113
    invoke-direct {p0, v2, v3}, Lcom/google/android/material/shape/c0;->a([ILcom/google/android/material/shape/c0$a;)V

    .line 116
    goto :goto_0

    .line 117
    :cond_7
    return-void
.end method


# virtual methods
.method public c()Lcom/google/android/material/shape/c0$a;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/c0;->b:Lcom/google/android/material/shape/c0$a;

    .line 3
    return-object v0
.end method

.method public d(I)I
    .locals 5
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    neg-int v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    iget v2, p0, Lcom/google/android/material/shape/c0;->a:I

    .line 5
    if-ge v1, v2, :cond_2

    .line 7
    iget-object v2, p0, Lcom/google/android/material/shape/c0;->d:[Lcom/google/android/material/shape/c0$a;

    .line 9
    aget-object v2, v2, v1

    .line 11
    iget-object v2, v2, Lcom/google/android/material/shape/c0$a;->a:Lcom/google/android/material/shape/c0$b;

    .line 13
    iget-object v3, v2, Lcom/google/android/material/shape/c0$b;->a:Lcom/google/android/material/shape/c0$c;

    .line 15
    sget-object v4, Lcom/google/android/material/shape/c0$c;->PIXELS:Lcom/google/android/material/shape/c0$c;

    .line 17
    if-ne v3, v4, :cond_0

    .line 19
    int-to-float v0, v0

    .line 20
    iget v2, v2, Lcom/google/android/material/shape/c0$b;->b:F

    .line 22
    invoke-static {v0, v2}, Ljava/lang/Math;->max(FF)F

    .line 25
    move-result v0

    .line 26
    :goto_1
    float-to-int v0, v0

    .line 27
    goto :goto_2

    .line 28
    :cond_0
    sget-object v4, Lcom/google/android/material/shape/c0$c;->PERCENT:Lcom/google/android/material/shape/c0$c;

    .line 30
    if-ne v3, v4, :cond_1

    .line 32
    int-to-float v0, v0

    .line 33
    int-to-float v3, p1

    .line 34
    iget v2, v2, Lcom/google/android/material/shape/c0$b;->b:F

    .line 36
    mul-float/2addr v3, v2

    .line 37
    invoke-static {v0, v3}, Ljava/lang/Math;->max(FF)F

    .line 40
    move-result v0

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    :goto_2
    add-int/lit8 v1, v1, 0x1

    .line 44
    goto :goto_0

    .line 45
    :cond_2
    return v0
.end method

.method public f([I)Lcom/google/android/material/shape/c0$a;
    .locals 1
    .param p1    # [I
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/shape/c0;->h([I)I

    .line 4
    move-result p1

    .line 5
    if-gez p1, :cond_0

    .line 7
    sget-object p1, Landroid/util/StateSet;->WILD_CARD:[I

    .line 9
    invoke-direct {p0, p1}, Lcom/google/android/material/shape/c0;->h([I)I

    .line 12
    move-result p1

    .line 13
    :cond_0
    if-gez p1, :cond_1

    .line 15
    iget-object p1, p0, Lcom/google/android/material/shape/c0;->b:Lcom/google/android/material/shape/c0$a;

    .line 17
    return-object p1

    .line 18
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/shape/c0;->d:[Lcom/google/android/material/shape/c0$a;

    .line 20
    aget-object p1, v0, p1

    .line 22
    return-object p1
.end method

.method public i()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/shape/c0;->a:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-le v0, v1, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method
