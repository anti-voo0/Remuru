.class public Lcom/google/android/material/shape/b0;
.super Ljava/lang/Object;
.source "StateListShapeAppearanceModel.java"

# interfaces
.implements Lcom/google/android/material/shape/q;


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/shape/b0$b;
    }
.end annotation


# static fields
.field private static final i:I = 0xa


# instance fields
.field final a:I

.field final b:Lcom/google/android/material/shape/r;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field final c:[[I
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field final d:[Lcom/google/android/material/shape/r;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field final e:Lcom/google/android/material/shape/a0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field final f:Lcom/google/android/material/shape/a0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field final g:Lcom/google/android/material/shape/a0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field final h:Lcom/google/android/material/shape/a0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method private constructor <init>(Lcom/google/android/material/shape/b0$b;)V
    .locals 1
    .param p1    # Lcom/google/android/material/shape/b0$b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {p1}, Lcom/google/android/material/shape/b0$b;->b(Lcom/google/android/material/shape/b0$b;)I

    move-result v0

    iput v0, p0, Lcom/google/android/material/shape/b0;->a:I

    .line 4
    invoke-static {p1}, Lcom/google/android/material/shape/b0$b;->c(Lcom/google/android/material/shape/b0$b;)Lcom/google/android/material/shape/r;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/material/shape/b0;->b:Lcom/google/android/material/shape/r;

    .line 5
    invoke-static {p1}, Lcom/google/android/material/shape/b0$b;->d(Lcom/google/android/material/shape/b0$b;)[[I

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/material/shape/b0;->c:[[I

    .line 6
    invoke-static {p1}, Lcom/google/android/material/shape/b0$b;->e(Lcom/google/android/material/shape/b0$b;)[Lcom/google/android/material/shape/r;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/material/shape/b0;->d:[Lcom/google/android/material/shape/r;

    .line 7
    invoke-static {p1}, Lcom/google/android/material/shape/b0$b;->f(Lcom/google/android/material/shape/b0$b;)Lcom/google/android/material/shape/a0;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/material/shape/b0;->e:Lcom/google/android/material/shape/a0;

    .line 8
    invoke-static {p1}, Lcom/google/android/material/shape/b0$b;->g(Lcom/google/android/material/shape/b0$b;)Lcom/google/android/material/shape/a0;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/material/shape/b0;->f:Lcom/google/android/material/shape/a0;

    .line 9
    invoke-static {p1}, Lcom/google/android/material/shape/b0$b;->h(Lcom/google/android/material/shape/b0$b;)Lcom/google/android/material/shape/a0;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/material/shape/b0;->g:Lcom/google/android/material/shape/a0;

    .line 10
    invoke-static {p1}, Lcom/google/android/material/shape/b0$b;->a(Lcom/google/android/material/shape/b0$b;)Lcom/google/android/material/shape/a0;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/material/shape/b0;->h:Lcom/google/android/material/shape/a0;

    return-void
.end method

.method synthetic constructor <init>(Lcom/google/android/material/shape/b0$b;Lcom/google/android/material/shape/b0$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/shape/b0;-><init>(Lcom/google/android/material/shape/b0$b;)V

    return-void
.end method

.method static synthetic g(Lcom/google/android/material/shape/b0$b;Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;,
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/google/android/material/shape/b0;->l(Lcom/google/android/material/shape/b0$b;Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)V

    .line 4
    return-void
.end method

.method public static h(Landroid/content/Context;Landroid/content/res/TypedArray;I)Lcom/google/android/material/shape/b0;
    .locals 2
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
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_1

    .line 26
    return-object p2

    .line 27
    :cond_1
    new-instance v0, Lcom/google/android/material/shape/b0$b;

    .line 29
    invoke-direct {v0, p0, p1, p2}, Lcom/google/android/material/shape/b0$b;-><init>(Landroid/content/Context;ILcom/google/android/material/shape/b0$a;)V

    .line 32
    invoke-virtual {v0}, Lcom/google/android/material/shape/b0$b;->j()Lcom/google/android/material/shape/b0;

    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method private k([I)I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/b0;->c:[[I

    .line 3
    const/4 v1, 0x0

    .line 4
    :goto_0
    iget v2, p0, Lcom/google/android/material/shape/b0;->a:I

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

.method private static l(Lcom/google/android/material/shape/b0$b;Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)V
    .locals 11
    .param p0    # Lcom/google/android/material/shape/b0$b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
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
    sget-object v4, Lk5/a$o;->P7:[I

    .line 49
    invoke-virtual {v2, p3, v4}, Landroid/content/res/Resources;->obtainAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 52
    move-result-object v2

    .line 53
    goto :goto_1

    .line 54
    :cond_3
    sget-object v2, Lk5/a$o;->P7:[I

    .line 56
    invoke-virtual {p4, p3, v2, v3, v3}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 59
    move-result-object v2

    .line 60
    :goto_1
    sget v4, Lk5/a$o;->Q7:I

    .line 62
    invoke-virtual {v2, v4, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 65
    move-result v4

    .line 66
    sget v5, Lk5/a$o;->R7:I

    .line 68
    invoke-virtual {v2, v5, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 71
    move-result v5

    .line 72
    invoke-static {p1, v4, v5}, Lcom/google/android/material/shape/r;->h(Landroid/content/Context;II)Lcom/google/android/material/shape/r$b;

    .line 75
    move-result-object v4

    .line 76
    invoke-virtual {v4}, Lcom/google/android/material/shape/r$b;->m()Lcom/google/android/material/shape/r;

    .line 79
    move-result-object v4

    .line 80
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    .line 83
    invoke-interface {p3}, Landroid/util/AttributeSet;->getAttributeCount()I

    .line 86
    move-result v2

    .line 87
    new-array v5, v2, [I

    .line 89
    move v6, v3

    .line 90
    move v7, v6

    .line 91
    :goto_2
    if-ge v6, v2, :cond_6

    .line 93
    invoke-interface {p3, v6}, Landroid/util/AttributeSet;->getAttributeNameResource(I)I

    .line 96
    move-result v8

    .line 97
    sget v9, Lk5/a$c;->hb:I

    .line 99
    if-eq v8, v9, :cond_5

    .line 101
    sget v9, Lk5/a$c;->sb:I

    .line 103
    if-eq v8, v9, :cond_5

    .line 105
    add-int/lit8 v9, v7, 0x1

    .line 107
    invoke-interface {p3, v6, v3}, Landroid/util/AttributeSet;->getAttributeBooleanValue(IZ)Z

    .line 110
    move-result v10

    .line 111
    if-eqz v10, :cond_4

    .line 113
    goto :goto_3

    .line 114
    :cond_4
    neg-int v8, v8

    .line 115
    :goto_3
    aput v8, v5, v7

    .line 117
    move v7, v9

    .line 118
    :cond_5
    add-int/lit8 v6, v6, 0x1

    .line 120
    goto :goto_2

    .line 121
    :cond_6
    invoke-static {v5, v7}, Landroid/util/StateSet;->trimStateSet([II)[I

    .line 124
    move-result-object v2

    .line 125
    invoke-virtual {p0, v2, v4}, Lcom/google/android/material/shape/b0$b;->i([ILcom/google/android/material/shape/r;)Lcom/google/android/material/shape/b0$b;

    .line 128
    goto :goto_0

    .line 129
    :cond_7
    return-void
.end method

.method public static m(I)I
    .locals 1

    .prologue
    .line 1
    and-int/lit8 v0, p0, 0x5

    .line 3
    and-int/lit8 p0, p0, 0xa

    .line 5
    shl-int/lit8 v0, v0, 0x1

    .line 7
    shr-int/lit8 p0, p0, 0x1

    .line 9
    or-int/2addr p0, v0

    .line 10
    return p0
.end method


# virtual methods
.method public a(F)Lcom/google/android/material/shape/r;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/shape/b0;->d()Lcom/google/android/material/shape/r;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/google/android/material/shape/r;->a(F)Lcom/google/android/material/shape/r;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public b([I)Lcom/google/android/material/shape/r;
    .locals 2
    .param p1    # [I
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/shape/b0;->k([I)I

    .line 4
    move-result v0

    .line 5
    if-gez v0, :cond_0

    .line 7
    sget-object v0, Landroid/util/StateSet;->WILD_CARD:[I

    .line 9
    invoke-direct {p0, v0}, Lcom/google/android/material/shape/b0;->k([I)I

    .line 12
    move-result v0

    .line 13
    :cond_0
    iget-object v1, p0, Lcom/google/android/material/shape/b0;->e:Lcom/google/android/material/shape/a0;

    .line 15
    if-nez v1, :cond_1

    .line 17
    iget-object v1, p0, Lcom/google/android/material/shape/b0;->f:Lcom/google/android/material/shape/a0;

    .line 19
    if-nez v1, :cond_1

    .line 21
    iget-object v1, p0, Lcom/google/android/material/shape/b0;->g:Lcom/google/android/material/shape/a0;

    .line 23
    if-nez v1, :cond_1

    .line 25
    iget-object v1, p0, Lcom/google/android/material/shape/b0;->h:Lcom/google/android/material/shape/a0;

    .line 27
    if-nez v1, :cond_1

    .line 29
    iget-object p1, p0, Lcom/google/android/material/shape/b0;->d:[Lcom/google/android/material/shape/r;

    .line 31
    aget-object p1, p1, v0

    .line 33
    return-object p1

    .line 34
    :cond_1
    iget-object v1, p0, Lcom/google/android/material/shape/b0;->d:[Lcom/google/android/material/shape/r;

    .line 36
    aget-object v0, v1, v0

    .line 38
    invoke-virtual {v0}, Lcom/google/android/material/shape/r;->F()Lcom/google/android/material/shape/r$b;

    .line 41
    move-result-object v0

    .line 42
    iget-object v1, p0, Lcom/google/android/material/shape/b0;->e:Lcom/google/android/material/shape/a0;

    .line 44
    if-eqz v1, :cond_2

    .line 46
    invoke-virtual {v1, p1}, Lcom/google/android/material/shape/a0;->d([I)Lcom/google/android/material/shape/e;

    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v0, v1}, Lcom/google/android/material/shape/r$b;->M(Lcom/google/android/material/shape/e;)Lcom/google/android/material/shape/r$b;

    .line 53
    :cond_2
    iget-object v1, p0, Lcom/google/android/material/shape/b0;->f:Lcom/google/android/material/shape/a0;

    .line 55
    if-eqz v1, :cond_3

    .line 57
    invoke-virtual {v1, p1}, Lcom/google/android/material/shape/a0;->d([I)Lcom/google/android/material/shape/e;

    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v0, v1}, Lcom/google/android/material/shape/r$b;->R(Lcom/google/android/material/shape/e;)Lcom/google/android/material/shape/r$b;

    .line 64
    :cond_3
    iget-object v1, p0, Lcom/google/android/material/shape/b0;->g:Lcom/google/android/material/shape/a0;

    .line 66
    if-eqz v1, :cond_4

    .line 68
    invoke-virtual {v1, p1}, Lcom/google/android/material/shape/a0;->d([I)Lcom/google/android/material/shape/e;

    .line 71
    move-result-object v1

    .line 72
    invoke-virtual {v0, v1}, Lcom/google/android/material/shape/r$b;->y(Lcom/google/android/material/shape/e;)Lcom/google/android/material/shape/r$b;

    .line 75
    :cond_4
    iget-object v1, p0, Lcom/google/android/material/shape/b0;->h:Lcom/google/android/material/shape/a0;

    .line 77
    if-eqz v1, :cond_5

    .line 79
    invoke-virtual {v1, p1}, Lcom/google/android/material/shape/a0;->d([I)Lcom/google/android/material/shape/e;

    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {v0, p1}, Lcom/google/android/material/shape/r$b;->D(Lcom/google/android/material/shape/e;)Lcom/google/android/material/shape/r$b;

    .line 86
    :cond_5
    invoke-virtual {v0}, Lcom/google/android/material/shape/r$b;->m()Lcom/google/android/material/shape/r;

    .line 89
    move-result-object p1

    .line 90
    return-object p1
.end method

.method public c(Lcom/google/android/material/shape/e;)Lcom/google/android/material/shape/r;
    .locals 1
    .param p1    # Lcom/google/android/material/shape/e;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/shape/b0;->d()Lcom/google/android/material/shape/r;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/google/android/material/shape/r;->c(Lcom/google/android/material/shape/e;)Lcom/google/android/material/shape/r;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public d()Lcom/google/android/material/shape/r;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lcom/google/android/material/shape/b0;->i(Z)Lcom/google/android/material/shape/r;

    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public e()[Lcom/google/android/material/shape/r;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/b0;->d:[Lcom/google/android/material/shape/r;

    .line 3
    return-object v0
.end method

.method public f()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/shape/b0;->a:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-gt v0, v1, :cond_4

    .line 6
    iget-object v0, p0, Lcom/google/android/material/shape/b0;->e:Lcom/google/android/material/shape/a0;

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-virtual {v0}, Lcom/google/android/material/shape/a0;->h()Z

    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_4

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/shape/b0;->f:Lcom/google/android/material/shape/a0;

    .line 18
    if-eqz v0, :cond_1

    .line 20
    invoke-virtual {v0}, Lcom/google/android/material/shape/a0;->h()Z

    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_4

    .line 26
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/shape/b0;->g:Lcom/google/android/material/shape/a0;

    .line 28
    if-eqz v0, :cond_2

    .line 30
    invoke-virtual {v0}, Lcom/google/android/material/shape/a0;->h()Z

    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_4

    .line 36
    :cond_2
    iget-object v0, p0, Lcom/google/android/material/shape/b0;->h:Lcom/google/android/material/shape/a0;

    .line 38
    if-eqz v0, :cond_3

    .line 40
    invoke-virtual {v0}, Lcom/google/android/material/shape/a0;->h()Z

    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_3

    .line 46
    goto :goto_0

    .line 47
    :cond_3
    const/4 v0, 0x0

    .line 48
    return v0

    .line 49
    :cond_4
    :goto_0
    return v1
.end method

.method public i(Z)Lcom/google/android/material/shape/r;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_5

    .line 3
    iget-object p1, p0, Lcom/google/android/material/shape/b0;->e:Lcom/google/android/material/shape/a0;

    .line 5
    if-nez p1, :cond_0

    .line 7
    iget-object p1, p0, Lcom/google/android/material/shape/b0;->f:Lcom/google/android/material/shape/a0;

    .line 9
    if-nez p1, :cond_0

    .line 11
    iget-object p1, p0, Lcom/google/android/material/shape/b0;->g:Lcom/google/android/material/shape/a0;

    .line 13
    if-nez p1, :cond_0

    .line 15
    iget-object p1, p0, Lcom/google/android/material/shape/b0;->h:Lcom/google/android/material/shape/a0;

    .line 17
    if-nez p1, :cond_0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object p1, p0, Lcom/google/android/material/shape/b0;->b:Lcom/google/android/material/shape/r;

    .line 22
    invoke-virtual {p1}, Lcom/google/android/material/shape/r;->F()Lcom/google/android/material/shape/r$b;

    .line 25
    move-result-object p1

    .line 26
    iget-object v0, p0, Lcom/google/android/material/shape/b0;->e:Lcom/google/android/material/shape/a0;

    .line 28
    if-eqz v0, :cond_1

    .line 30
    invoke-virtual {v0}, Lcom/google/android/material/shape/a0;->e()Lcom/google/android/material/shape/e;

    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {p1, v0}, Lcom/google/android/material/shape/r$b;->M(Lcom/google/android/material/shape/e;)Lcom/google/android/material/shape/r$b;

    .line 37
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/shape/b0;->f:Lcom/google/android/material/shape/a0;

    .line 39
    if-eqz v0, :cond_2

    .line 41
    invoke-virtual {v0}, Lcom/google/android/material/shape/a0;->e()Lcom/google/android/material/shape/e;

    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p1, v0}, Lcom/google/android/material/shape/r$b;->R(Lcom/google/android/material/shape/e;)Lcom/google/android/material/shape/r$b;

    .line 48
    :cond_2
    iget-object v0, p0, Lcom/google/android/material/shape/b0;->g:Lcom/google/android/material/shape/a0;

    .line 50
    if-eqz v0, :cond_3

    .line 52
    invoke-virtual {v0}, Lcom/google/android/material/shape/a0;->e()Lcom/google/android/material/shape/e;

    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {p1, v0}, Lcom/google/android/material/shape/r$b;->y(Lcom/google/android/material/shape/e;)Lcom/google/android/material/shape/r$b;

    .line 59
    :cond_3
    iget-object v0, p0, Lcom/google/android/material/shape/b0;->h:Lcom/google/android/material/shape/a0;

    .line 61
    if-eqz v0, :cond_4

    .line 63
    invoke-virtual {v0}, Lcom/google/android/material/shape/a0;->e()Lcom/google/android/material/shape/e;

    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {p1, v0}, Lcom/google/android/material/shape/r$b;->D(Lcom/google/android/material/shape/e;)Lcom/google/android/material/shape/r$b;

    .line 70
    :cond_4
    invoke-virtual {p1}, Lcom/google/android/material/shape/r$b;->m()Lcom/google/android/material/shape/r;

    .line 73
    move-result-object p1

    .line 74
    return-object p1

    .line 75
    :cond_5
    :goto_0
    iget-object p1, p0, Lcom/google/android/material/shape/b0;->b:Lcom/google/android/material/shape/r;

    .line 77
    return-object p1
.end method

.method public j()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/shape/b0;->a:I

    .line 3
    return v0
.end method

.method public n()Lcom/google/android/material/shape/b0$b;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/shape/b0$b;

    .line 3
    invoke-direct {v0, p0}, Lcom/google/android/material/shape/b0$b;-><init>(Lcom/google/android/material/shape/b0;)V

    .line 6
    return-object v0
.end method

.method public o(Lcom/google/android/material/shape/r$c;)Lcom/google/android/material/shape/b0;
    .locals 1
    .param p1    # Lcom/google/android/material/shape/r$c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/shape/b0;->n()Lcom/google/android/material/shape/b0$b;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/google/android/material/shape/b0$b;->n(Lcom/google/android/material/shape/r$c;)Lcom/google/android/material/shape/b0$b;

    .line 8
    invoke-virtual {v0}, Lcom/google/android/material/shape/b0$b;->j()Lcom/google/android/material/shape/b0;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method
