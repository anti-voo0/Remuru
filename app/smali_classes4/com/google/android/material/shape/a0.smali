.class public Lcom/google/android/material/shape/a0;
.super Ljava/lang/Object;
.source "StateListCornerSize.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation


# static fields
.field private static final e:I = 0xa


# instance fields
.field a:I

.field private b:Lcom/google/android/material/shape/e;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field c:[[I
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field d:[Lcom/google/android/material/shape/e;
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
    iput-object v1, p0, Lcom/google/android/material/shape/a0;->c:[[I

    .line 10
    new-array v0, v0, [Lcom/google/android/material/shape/e;

    .line 12
    iput-object v0, p0, Lcom/google/android/material/shape/a0;->d:[Lcom/google/android/material/shape/e;

    .line 14
    return-void
.end method

.method private a([ILcom/google/android/material/shape/e;)V
    .locals 2
    .param p1    # [I
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Lcom/google/android/material/shape/e;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/shape/a0;->a:I

    .line 3
    if-eqz v0, :cond_0

    .line 5
    array-length v1, p1

    .line 6
    if-nez v1, :cond_1

    .line 8
    :cond_0
    iput-object p2, p0, Lcom/google/android/material/shape/a0;->b:Lcom/google/android/material/shape/e;

    .line 10
    :cond_1
    iget-object v1, p0, Lcom/google/android/material/shape/a0;->c:[[I

    .line 12
    array-length v1, v1

    .line 13
    if-lt v0, v1, :cond_2

    .line 15
    add-int/lit8 v1, v0, 0xa

    .line 17
    invoke-direct {p0, v0, v1}, Lcom/google/android/material/shape/a0;->f(II)V

    .line 20
    :cond_2
    iget-object v0, p0, Lcom/google/android/material/shape/a0;->c:[[I

    .line 22
    iget v1, p0, Lcom/google/android/material/shape/a0;->a:I

    .line 24
    aput-object p1, v0, v1

    .line 26
    iget-object p1, p0, Lcom/google/android/material/shape/a0;->d:[Lcom/google/android/material/shape/e;

    .line 28
    aput-object p2, p1, v1

    .line 30
    add-int/lit8 v1, v1, 0x1

    .line 32
    iput v1, p0, Lcom/google/android/material/shape/a0;->a:I

    .line 34
    return-void
.end method

.method public static b(Landroid/content/Context;Landroid/content/res/TypedArray;ILcom/google/android/material/shape/e;)Lcom/google/android/material/shape/a0;
    .locals 4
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
    .param p3    # Lcom/google/android/material/shape/e;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 5
    move-result v0

    .line 6
    if-nez v0, :cond_0

    .line 8
    invoke-static {p1, p2, p3}, Lcom/google/android/material/shape/r;->v(Landroid/content/res/TypedArray;ILcom/google/android/material/shape/e;)Lcom/google/android/material/shape/e;

    .line 11
    move-result-object p0

    .line 12
    invoke-static {p0}, Lcom/google/android/material/shape/a0;->c(Lcom/google/android/material/shape/e;)Lcom/google/android/material/shape/a0;

    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1, v0}, Landroid/content/res/Resources;->getResourceTypeName(I)Ljava/lang/String;

    .line 24
    move-result-object v1

    .line 25
    const-string v2, "xml"

    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    move-result v1

    .line 31
    if-nez v1, :cond_1

    .line 33
    invoke-static {p1, p2, p3}, Lcom/google/android/material/shape/r;->v(Landroid/content/res/TypedArray;ILcom/google/android/material/shape/e;)Lcom/google/android/material/shape/e;

    .line 36
    move-result-object p0

    .line 37
    invoke-static {p0}, Lcom/google/android/material/shape/a0;->c(Lcom/google/android/material/shape/e;)Lcom/google/android/material/shape/a0;

    .line 40
    move-result-object p0

    .line 41
    return-object p0

    .line 42
    :cond_1
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    .line 49
    move-result-object p1
    :try_end_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    :try_start_1
    new-instance p2, Lcom/google/android/material/shape/a0;

    .line 52
    invoke-direct {p2}, Lcom/google/android/material/shape/a0;-><init>()V

    .line 55
    invoke-static {p1}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    .line 58
    move-result-object v0

    .line 59
    :goto_0
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 62
    move-result v1

    .line 63
    const/4 v2, 0x2

    .line 64
    if-eq v1, v2, :cond_2

    .line 66
    const/4 v3, 0x1

    .line 67
    if-eq v1, v3, :cond_2

    .line 69
    goto :goto_0

    .line 70
    :cond_2
    if-ne v1, v2, :cond_4

    .line 72
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 75
    move-result-object v1

    .line 76
    const-string v2, "selector"

    .line 78
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    move-result v1

    .line 82
    if-eqz v1, :cond_3

    .line 84
    invoke-virtual {p0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 87
    move-result-object v1

    .line 88
    invoke-direct {p2, p0, p1, v0, v1}, Lcom/google/android/material/shape/a0;->i(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 91
    goto :goto_1

    .line 92
    :catchall_0
    move-exception p0

    .line 93
    goto :goto_2

    .line 94
    :cond_3
    :goto_1
    :try_start_2
    invoke-interface {p1}, Landroid/content/res/XmlResourceParser;->close()V
    :try_end_2
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_2 .. :try_end_2} :catch_0

    .line 97
    return-object p2

    .line 98
    :cond_4
    :try_start_3
    new-instance p0, Lorg/xmlpull/v1/XmlPullParserException;

    .line 100
    const-string p2, "No start tag found"

    .line 102
    invoke-direct {p0, p2}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    .line 105
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 106
    :goto_2
    if-eqz p1, :cond_5

    .line 108
    :try_start_4
    invoke-interface {p1}, Landroid/content/res/XmlResourceParser;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 111
    goto :goto_3

    .line 112
    :catchall_1
    move-exception p1

    .line 113
    :try_start_5
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 116
    :cond_5
    :goto_3
    throw p0
    :try_end_5
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_5 .. :try_end_5} :catch_0
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_5 .. :try_end_5} :catch_0

    .line 117
    :catch_0
    invoke-static {p3}, Lcom/google/android/material/shape/a0;->c(Lcom/google/android/material/shape/e;)Lcom/google/android/material/shape/a0;

    .line 120
    move-result-object p0

    .line 121
    return-object p0
.end method

.method public static c(Lcom/google/android/material/shape/e;)Lcom/google/android/material/shape/a0;
    .locals 2
    .param p0    # Lcom/google/android/material/shape/e;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/shape/a0;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/shape/a0;-><init>()V

    .line 6
    sget-object v1, Landroid/util/StateSet;->WILD_CARD:[I

    .line 8
    invoke-direct {v0, v1, p0}, Lcom/google/android/material/shape/a0;->a([ILcom/google/android/material/shape/e;)V

    .line 11
    return-object v0
.end method

.method private f(II)V
    .locals 3

    .prologue
    .line 1
    new-array v0, p2, [[I

    .line 3
    iget-object v1, p0, Lcom/google/android/material/shape/a0;->c:[[I

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-static {v1, v2, v0, v2, p1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 9
    iput-object v0, p0, Lcom/google/android/material/shape/a0;->c:[[I

    .line 11
    new-array p2, p2, [Lcom/google/android/material/shape/e;

    .line 13
    iget-object v0, p0, Lcom/google/android/material/shape/a0;->d:[Lcom/google/android/material/shape/e;

    .line 15
    invoke-static {v0, v2, p2, v2, p1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 18
    iput-object p2, p0, Lcom/google/android/material/shape/a0;->d:[Lcom/google/android/material/shape/e;

    .line 20
    return-void
.end method

.method private g([I)I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/a0;->c:[[I

    .line 3
    const/4 v1, 0x0

    .line 4
    :goto_0
    iget v2, p0, Lcom/google/android/material/shape/a0;->a:I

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

.method private i(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)V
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
    sget-object v4, Lk5/a$o;->Gb:[I

    .line 49
    invoke-virtual {v2, p3, v4}, Landroid/content/res/Resources;->obtainAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 52
    move-result-object v2

    .line 53
    goto :goto_1

    .line 54
    :cond_3
    sget-object v2, Lk5/a$o;->Gb:[I

    .line 56
    invoke-virtual {p4, p3, v2, v3, v3}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 59
    move-result-object v2

    .line 60
    :goto_1
    sget v4, Lk5/a$o;->Mb:I

    .line 62
    new-instance v5, Lcom/google/android/material/shape/a;

    .line 64
    const/4 v6, 0x0

    .line 65
    invoke-direct {v5, v6}, Lcom/google/android/material/shape/a;-><init>(F)V

    .line 68
    invoke-static {v2, v4, v5}, Lcom/google/android/material/shape/r;->v(Landroid/content/res/TypedArray;ILcom/google/android/material/shape/e;)Lcom/google/android/material/shape/e;

    .line 71
    move-result-object v4

    .line 72
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    .line 75
    invoke-interface {p3}, Landroid/util/AttributeSet;->getAttributeCount()I

    .line 78
    move-result v2

    .line 79
    new-array v5, v2, [I

    .line 81
    move v6, v3

    .line 82
    move v7, v6

    .line 83
    :goto_2
    if-ge v6, v2, :cond_6

    .line 85
    invoke-interface {p3, v6}, Landroid/util/AttributeSet;->getAttributeNameResource(I)I

    .line 88
    move-result v8

    .line 89
    sget v9, Lk5/a$c;->q3:I

    .line 91
    if-eq v8, v9, :cond_5

    .line 93
    add-int/lit8 v9, v7, 0x1

    .line 95
    invoke-interface {p3, v6, v3}, Landroid/util/AttributeSet;->getAttributeBooleanValue(IZ)Z

    .line 98
    move-result v10

    .line 99
    if-eqz v10, :cond_4

    .line 101
    goto :goto_3

    .line 102
    :cond_4
    neg-int v8, v8

    .line 103
    :goto_3
    aput v8, v5, v7

    .line 105
    move v7, v9

    .line 106
    :cond_5
    add-int/lit8 v6, v6, 0x1

    .line 108
    goto :goto_2

    .line 109
    :cond_6
    invoke-static {v5, v7}, Landroid/util/StateSet;->trimStateSet([II)[I

    .line 112
    move-result-object v2

    .line 113
    invoke-direct {p0, v2, v4}, Lcom/google/android/material/shape/a0;->a([ILcom/google/android/material/shape/e;)V

    .line 116
    goto :goto_0

    .line 117
    :cond_7
    return-void
.end method


# virtual methods
.method public d([I)Lcom/google/android/material/shape/e;
    .locals 1
    .param p1    # [I
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/shape/a0;->g([I)I

    .line 4
    move-result p1

    .line 5
    if-gez p1, :cond_0

    .line 7
    sget-object p1, Landroid/util/StateSet;->WILD_CARD:[I

    .line 9
    invoke-direct {p0, p1}, Lcom/google/android/material/shape/a0;->g([I)I

    .line 12
    move-result p1

    .line 13
    :cond_0
    if-gez p1, :cond_1

    .line 15
    iget-object p1, p0, Lcom/google/android/material/shape/a0;->b:Lcom/google/android/material/shape/e;

    .line 17
    return-object p1

    .line 18
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/shape/a0;->d:[Lcom/google/android/material/shape/e;

    .line 20
    aget-object p1, v0, p1

    .line 22
    return-object p1
.end method

.method public e()Lcom/google/android/material/shape/e;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/a0;->b:Lcom/google/android/material/shape/e;

    .line 3
    return-object v0
.end method

.method public h()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/shape/a0;->a:I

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

.method public j(Lcom/google/android/material/shape/r$c;)Lcom/google/android/material/shape/a0;
    .locals 5
    .param p1    # Lcom/google/android/material/shape/r$c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/shape/a0;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/shape/a0;-><init>()V

    .line 6
    iget v1, p0, Lcom/google/android/material/shape/a0;->a:I

    .line 8
    iput v1, v0, Lcom/google/android/material/shape/a0;->a:I

    .line 10
    iget-object v1, p0, Lcom/google/android/material/shape/a0;->c:[[I

    .line 12
    array-length v1, v1

    .line 13
    new-array v1, v1, [[I

    .line 15
    iput-object v1, v0, Lcom/google/android/material/shape/a0;->c:[[I

    .line 17
    iget-object v2, p0, Lcom/google/android/material/shape/a0;->c:[[I

    .line 19
    array-length v3, v2

    .line 20
    const/4 v4, 0x0

    .line 21
    invoke-static {v2, v4, v1, v4, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 24
    iget-object v1, p0, Lcom/google/android/material/shape/a0;->d:[Lcom/google/android/material/shape/e;

    .line 26
    array-length v1, v1

    .line 27
    new-array v1, v1, [Lcom/google/android/material/shape/e;

    .line 29
    iput-object v1, v0, Lcom/google/android/material/shape/a0;->d:[Lcom/google/android/material/shape/e;

    .line 31
    :goto_0
    iget v1, p0, Lcom/google/android/material/shape/a0;->a:I

    .line 33
    if-ge v4, v1, :cond_0

    .line 35
    iget-object v1, v0, Lcom/google/android/material/shape/a0;->d:[Lcom/google/android/material/shape/e;

    .line 37
    iget-object v2, p0, Lcom/google/android/material/shape/a0;->d:[Lcom/google/android/material/shape/e;

    .line 39
    aget-object v2, v2, v4

    .line 41
    invoke-interface {p1, v2}, Lcom/google/android/material/shape/r$c;->a(Lcom/google/android/material/shape/e;)Lcom/google/android/material/shape/e;

    .line 44
    move-result-object v2

    .line 45
    aput-object v2, v1, v4

    .line 47
    add-int/lit8 v4, v4, 0x1

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    return-object v0
.end method
