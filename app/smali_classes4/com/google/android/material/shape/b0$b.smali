.class public final Lcom/google/android/material/shape/b0$b;
.super Ljava/lang/Object;
.source "StateListShapeAppearanceModel.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/shape/b0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private a:I

.field private b:Lcom/google/android/material/shape/r;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private c:[[I
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private d:[Lcom/google/android/material/shape/r;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private e:Lcom/google/android/material/shape/a0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private f:Lcom/google/android/material/shape/a0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private g:Lcom/google/android/material/shape/a0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private h:Lcom/google/android/material/shape/a0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method private constructor <init>(Landroid/content/Context;I)V
    .locals 4
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/o1;
        .end annotation
    .end param

    .prologue
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    invoke-direct {p0}, Lcom/google/android/material/shape/b0$b;->l()V

    .line 18
    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    move-result-object p2
    :try_end_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    :try_start_1
    invoke-static {p2}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    move-result-object v0

    .line 20
    :goto_0
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    move-result v1

    const/4 v2, 0x2

    if-eq v1, v2, :cond_0

    const/4 v3, 0x1

    if-eq v1, v3, :cond_0

    goto :goto_0

    :cond_0
    if-ne v1, v2, :cond_2

    .line 21
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    move-result-object v1

    .line 22
    const-string v2, "selector"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 23
    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v1

    invoke-static {p0, p1, p2, v0, v1}, Lcom/google/android/material/shape/b0;->g(Lcom/google/android/material/shape/b0$b;Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    .line 24
    :cond_1
    :goto_1
    :try_start_2
    invoke-interface {p2}, Landroid/content/res/XmlResourceParser;->close()V
    :try_end_2
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_2 .. :try_end_2} :catch_0

    return-void

    .line 25
    :cond_2
    :try_start_3
    new-instance p1, Lorg/xmlpull/v1/XmlPullParserException;

    const-string v0, "No start tag found"

    invoke-direct {p1, v0}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :goto_2
    if-eqz p2, :cond_3

    .line 26
    :try_start_4
    invoke-interface {p2}, Landroid/content/res/XmlResourceParser;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    goto :goto_3

    :catchall_1
    move-exception p2

    :try_start_5
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_3
    :goto_3
    throw p1
    :try_end_5
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_5 .. :try_end_5} :catch_0
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_5 .. :try_end_5} :catch_0

    .line 27
    :catch_0
    invoke-direct {p0}, Lcom/google/android/material/shape/b0$b;->l()V

    return-void
.end method

.method synthetic constructor <init>(Landroid/content/Context;ILcom/google/android/material/shape/b0$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/google/android/material/shape/b0$b;-><init>(Landroid/content/Context;I)V

    return-void
.end method

.method public constructor <init>(Lcom/google/android/material/shape/b0;)V
    .locals 4
    .param p1    # Lcom/google/android/material/shape/b0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iget v0, p1, Lcom/google/android/material/shape/b0;->a:I

    iput v0, p0, Lcom/google/android/material/shape/b0$b;->a:I

    .line 4
    iget-object v1, p1, Lcom/google/android/material/shape/b0;->b:Lcom/google/android/material/shape/r;

    iput-object v1, p0, Lcom/google/android/material/shape/b0$b;->b:Lcom/google/android/material/shape/r;

    .line 5
    iget-object v1, p1, Lcom/google/android/material/shape/b0;->c:[[I

    array-length v2, v1

    new-array v2, v2, [[I

    iput-object v2, p0, Lcom/google/android/material/shape/b0$b;->c:[[I

    .line 6
    iget-object v3, p1, Lcom/google/android/material/shape/b0;->d:[Lcom/google/android/material/shape/r;

    array-length v3, v3

    new-array v3, v3, [Lcom/google/android/material/shape/r;

    iput-object v3, p0, Lcom/google/android/material/shape/b0$b;->d:[Lcom/google/android/material/shape/r;

    const/4 v3, 0x0

    .line 7
    invoke-static {v1, v3, v2, v3, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 8
    iget-object v0, p1, Lcom/google/android/material/shape/b0;->d:[Lcom/google/android/material/shape/r;

    iget-object v1, p0, Lcom/google/android/material/shape/b0$b;->d:[Lcom/google/android/material/shape/r;

    iget v2, p0, Lcom/google/android/material/shape/b0$b;->a:I

    invoke-static {v0, v3, v1, v3, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 9
    iget-object v0, p1, Lcom/google/android/material/shape/b0;->e:Lcom/google/android/material/shape/a0;

    iput-object v0, p0, Lcom/google/android/material/shape/b0$b;->e:Lcom/google/android/material/shape/a0;

    .line 10
    iget-object v0, p1, Lcom/google/android/material/shape/b0;->f:Lcom/google/android/material/shape/a0;

    iput-object v0, p0, Lcom/google/android/material/shape/b0$b;->f:Lcom/google/android/material/shape/a0;

    .line 11
    iget-object v0, p1, Lcom/google/android/material/shape/b0;->g:Lcom/google/android/material/shape/a0;

    iput-object v0, p0, Lcom/google/android/material/shape/b0$b;->g:Lcom/google/android/material/shape/a0;

    .line 12
    iget-object p1, p1, Lcom/google/android/material/shape/b0;->h:Lcom/google/android/material/shape/a0;

    iput-object p1, p0, Lcom/google/android/material/shape/b0$b;->h:Lcom/google/android/material/shape/a0;

    return-void
.end method

.method public constructor <init>(Lcom/google/android/material/shape/r;)V
    .locals 1
    .param p1    # Lcom/google/android/material/shape/r;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    invoke-direct {p0}, Lcom/google/android/material/shape/b0$b;->l()V

    .line 15
    sget-object v0, Landroid/util/StateSet;->WILD_CARD:[I

    invoke-virtual {p0, v0, p1}, Lcom/google/android/material/shape/b0$b;->i([ILcom/google/android/material/shape/r;)Lcom/google/android/material/shape/b0$b;

    return-void
.end method

.method static synthetic a(Lcom/google/android/material/shape/b0$b;)Lcom/google/android/material/shape/a0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/shape/b0$b;->h:Lcom/google/android/material/shape/a0;

    .line 3
    return-object p0
.end method

.method static synthetic b(Lcom/google/android/material/shape/b0$b;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/material/shape/b0$b;->a:I

    .line 3
    return p0
.end method

.method static synthetic c(Lcom/google/android/material/shape/b0$b;)Lcom/google/android/material/shape/r;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/shape/b0$b;->b:Lcom/google/android/material/shape/r;

    .line 3
    return-object p0
.end method

.method static synthetic d(Lcom/google/android/material/shape/b0$b;)[[I
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/shape/b0$b;->c:[[I

    .line 3
    return-object p0
.end method

.method static synthetic e(Lcom/google/android/material/shape/b0$b;)[Lcom/google/android/material/shape/r;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/shape/b0$b;->d:[Lcom/google/android/material/shape/r;

    .line 3
    return-object p0
.end method

.method static synthetic f(Lcom/google/android/material/shape/b0$b;)Lcom/google/android/material/shape/a0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/shape/b0$b;->e:Lcom/google/android/material/shape/a0;

    .line 3
    return-object p0
.end method

.method static synthetic g(Lcom/google/android/material/shape/b0$b;)Lcom/google/android/material/shape/a0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/shape/b0$b;->f:Lcom/google/android/material/shape/a0;

    .line 3
    return-object p0
.end method

.method static synthetic h(Lcom/google/android/material/shape/b0$b;)Lcom/google/android/material/shape/a0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/shape/b0$b;->g:Lcom/google/android/material/shape/a0;

    .line 3
    return-object p0
.end method

.method private k(II)V
    .locals 3

    .prologue
    .line 1
    new-array v0, p2, [[I

    .line 3
    iget-object v1, p0, Lcom/google/android/material/shape/b0$b;->c:[[I

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-static {v1, v2, v0, v2, p1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 9
    iput-object v0, p0, Lcom/google/android/material/shape/b0$b;->c:[[I

    .line 11
    new-array p2, p2, [Lcom/google/android/material/shape/r;

    .line 13
    iget-object v0, p0, Lcom/google/android/material/shape/b0$b;->d:[Lcom/google/android/material/shape/r;

    .line 15
    invoke-static {v0, v2, p2, v2, p1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 18
    iput-object p2, p0, Lcom/google/android/material/shape/b0$b;->d:[Lcom/google/android/material/shape/r;

    .line 20
    return-void
.end method

.method private l()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/shape/r;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/shape/r;-><init>()V

    .line 6
    iput-object v0, p0, Lcom/google/android/material/shape/b0$b;->b:Lcom/google/android/material/shape/r;

    .line 8
    const/16 v0, 0xa

    .line 10
    new-array v1, v0, [[I

    .line 12
    iput-object v1, p0, Lcom/google/android/material/shape/b0$b;->c:[[I

    .line 14
    new-array v0, v0, [Lcom/google/android/material/shape/r;

    .line 16
    iput-object v0, p0, Lcom/google/android/material/shape/b0$b;->d:[Lcom/google/android/material/shape/r;

    .line 18
    return-void
.end method


# virtual methods
.method public i([ILcom/google/android/material/shape/r;)Lcom/google/android/material/shape/b0$b;
    .locals 2
    .param p1    # [I
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Lcom/google/android/material/shape/r;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/shape/b0$b;->a:I

    .line 3
    if-eqz v0, :cond_0

    .line 5
    array-length v1, p1

    .line 6
    if-nez v1, :cond_1

    .line 8
    :cond_0
    iput-object p2, p0, Lcom/google/android/material/shape/b0$b;->b:Lcom/google/android/material/shape/r;

    .line 10
    :cond_1
    iget-object v1, p0, Lcom/google/android/material/shape/b0$b;->c:[[I

    .line 12
    array-length v1, v1

    .line 13
    if-lt v0, v1, :cond_2

    .line 15
    add-int/lit8 v1, v0, 0xa

    .line 17
    invoke-direct {p0, v0, v1}, Lcom/google/android/material/shape/b0$b;->k(II)V

    .line 20
    :cond_2
    iget-object v0, p0, Lcom/google/android/material/shape/b0$b;->c:[[I

    .line 22
    iget v1, p0, Lcom/google/android/material/shape/b0$b;->a:I

    .line 24
    aput-object p1, v0, v1

    .line 26
    iget-object p1, p0, Lcom/google/android/material/shape/b0$b;->d:[Lcom/google/android/material/shape/r;

    .line 28
    aput-object p2, p1, v1

    .line 30
    add-int/lit8 v1, v1, 0x1

    .line 32
    iput v1, p0, Lcom/google/android/material/shape/b0$b;->a:I

    .line 34
    return-object p0
.end method

.method public j()Lcom/google/android/material/shape/b0;
    .locals 2
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/shape/b0$b;->a:I

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return-object v1

    .line 7
    :cond_0
    new-instance v0, Lcom/google/android/material/shape/b0;

    .line 9
    invoke-direct {v0, p0, v1}, Lcom/google/android/material/shape/b0;-><init>(Lcom/google/android/material/shape/b0$b;Lcom/google/android/material/shape/b0$a;)V

    .line 12
    return-object v0
.end method

.method public m(Lcom/google/android/material/shape/a0;I)Lcom/google/android/material/shape/b0$b;
    .locals 1
    .param p1    # Lcom/google/android/material/shape/a0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p2, v0}, Lcom/google/android/material/shape/r;->p(II)Z

    .line 5
    move-result v0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    iput-object p1, p0, Lcom/google/android/material/shape/b0$b;->e:Lcom/google/android/material/shape/a0;

    .line 10
    :cond_0
    const/4 v0, 0x2

    .line 11
    invoke-static {p2, v0}, Lcom/google/android/material/shape/r;->p(II)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 17
    iput-object p1, p0, Lcom/google/android/material/shape/b0$b;->f:Lcom/google/android/material/shape/a0;

    .line 19
    :cond_1
    const/4 v0, 0x4

    .line 20
    invoke-static {p2, v0}, Lcom/google/android/material/shape/r;->p(II)Z

    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_2

    .line 26
    iput-object p1, p0, Lcom/google/android/material/shape/b0$b;->g:Lcom/google/android/material/shape/a0;

    .line 28
    :cond_2
    const/16 v0, 0x8

    .line 30
    invoke-static {p2, v0}, Lcom/google/android/material/shape/r;->p(II)Z

    .line 33
    move-result p2

    .line 34
    if-eqz p2, :cond_3

    .line 36
    iput-object p1, p0, Lcom/google/android/material/shape/b0$b;->h:Lcom/google/android/material/shape/a0;

    .line 38
    :cond_3
    return-object p0
.end method

.method public n(Lcom/google/android/material/shape/r$c;)Lcom/google/android/material/shape/b0$b;
    .locals 3
    .param p1    # Lcom/google/android/material/shape/r$c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/b0$b;->d:[Lcom/google/android/material/shape/r;

    .line 3
    array-length v0, v0

    .line 4
    new-array v0, v0, [Lcom/google/android/material/shape/r;

    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    iget v2, p0, Lcom/google/android/material/shape/b0$b;->a:I

    .line 9
    if-ge v1, v2, :cond_0

    .line 11
    iget-object v2, p0, Lcom/google/android/material/shape/b0$b;->d:[Lcom/google/android/material/shape/r;

    .line 13
    aget-object v2, v2, v1

    .line 15
    invoke-virtual {v2, p1}, Lcom/google/android/material/shape/r;->G(Lcom/google/android/material/shape/r$c;)Lcom/google/android/material/shape/r;

    .line 18
    move-result-object v2

    .line 19
    aput-object v2, v0, v1

    .line 21
    add-int/lit8 v1, v1, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iput-object v0, p0, Lcom/google/android/material/shape/b0$b;->d:[Lcom/google/android/material/shape/r;

    .line 26
    iget-object v0, p0, Lcom/google/android/material/shape/b0$b;->e:Lcom/google/android/material/shape/a0;

    .line 28
    if-eqz v0, :cond_1

    .line 30
    invoke-virtual {v0, p1}, Lcom/google/android/material/shape/a0;->j(Lcom/google/android/material/shape/r$c;)Lcom/google/android/material/shape/a0;

    .line 33
    move-result-object v0

    .line 34
    iput-object v0, p0, Lcom/google/android/material/shape/b0$b;->e:Lcom/google/android/material/shape/a0;

    .line 36
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/shape/b0$b;->f:Lcom/google/android/material/shape/a0;

    .line 38
    if-eqz v0, :cond_2

    .line 40
    invoke-virtual {v0, p1}, Lcom/google/android/material/shape/a0;->j(Lcom/google/android/material/shape/r$c;)Lcom/google/android/material/shape/a0;

    .line 43
    move-result-object v0

    .line 44
    iput-object v0, p0, Lcom/google/android/material/shape/b0$b;->f:Lcom/google/android/material/shape/a0;

    .line 46
    :cond_2
    iget-object v0, p0, Lcom/google/android/material/shape/b0$b;->g:Lcom/google/android/material/shape/a0;

    .line 48
    if-eqz v0, :cond_3

    .line 50
    invoke-virtual {v0, p1}, Lcom/google/android/material/shape/a0;->j(Lcom/google/android/material/shape/r$c;)Lcom/google/android/material/shape/a0;

    .line 53
    move-result-object v0

    .line 54
    iput-object v0, p0, Lcom/google/android/material/shape/b0$b;->g:Lcom/google/android/material/shape/a0;

    .line 56
    :cond_3
    iget-object v0, p0, Lcom/google/android/material/shape/b0$b;->h:Lcom/google/android/material/shape/a0;

    .line 58
    if-eqz v0, :cond_4

    .line 60
    invoke-virtual {v0, p1}, Lcom/google/android/material/shape/a0;->j(Lcom/google/android/material/shape/r$c;)Lcom/google/android/material/shape/a0;

    .line 63
    move-result-object p1

    .line 64
    iput-object p1, p0, Lcom/google/android/material/shape/b0$b;->h:Lcom/google/android/material/shape/a0;

    .line 66
    :cond_4
    return-object p0
.end method
