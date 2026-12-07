.class public Lcom/google/android/material/shape/r;
.super Ljava/lang/Object;
.source "ShapeAppearanceModel.java"

# interfaces
.implements Lcom/google/android/material/shape/q;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/shape/r$b;,
        Lcom/google/android/material/shape/r$c;
    }
.end annotation


# static fields
.field public static final m:I = 0x4

.field public static final n:I = 0x1

.field public static final o:I = 0x2

.field public static final p:I = 0x4

.field public static final q:I = 0x8

.field public static final r:Lcom/google/android/material/shape/e;


# instance fields
.field a:Lcom/google/android/material/shape/f;

.field b:Lcom/google/android/material/shape/f;

.field c:Lcom/google/android/material/shape/f;

.field d:Lcom/google/android/material/shape/f;

.field e:Lcom/google/android/material/shape/e;

.field f:Lcom/google/android/material/shape/e;

.field g:Lcom/google/android/material/shape/e;

.field h:Lcom/google/android/material/shape/e;

.field i:Lcom/google/android/material/shape/h;

.field j:Lcom/google/android/material/shape/h;

.field k:Lcom/google/android/material/shape/h;

.field l:Lcom/google/android/material/shape/h;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/shape/o;

    .line 3
    const/high16 v1, 0x3f000000    # 0.5f

    .line 5
    invoke-direct {v0, v1}, Lcom/google/android/material/shape/o;-><init>(F)V

    .line 8
    sput-object v0, Lcom/google/android/material/shape/r;->r:Lcom/google/android/material/shape/e;

    .line 10
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .prologue
    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    new-instance v0, Lcom/google/android/material/shape/p;

    invoke-direct {v0}, Lcom/google/android/material/shape/p;-><init>()V

    .line 17
    iput-object v0, p0, Lcom/google/android/material/shape/r;->a:Lcom/google/android/material/shape/f;

    .line 18
    new-instance v0, Lcom/google/android/material/shape/p;

    invoke-direct {v0}, Lcom/google/android/material/shape/p;-><init>()V

    .line 19
    iput-object v0, p0, Lcom/google/android/material/shape/r;->b:Lcom/google/android/material/shape/f;

    .line 20
    new-instance v0, Lcom/google/android/material/shape/p;

    invoke-direct {v0}, Lcom/google/android/material/shape/p;-><init>()V

    .line 21
    iput-object v0, p0, Lcom/google/android/material/shape/r;->c:Lcom/google/android/material/shape/f;

    .line 22
    new-instance v0, Lcom/google/android/material/shape/p;

    invoke-direct {v0}, Lcom/google/android/material/shape/p;-><init>()V

    .line 23
    iput-object v0, p0, Lcom/google/android/material/shape/r;->d:Lcom/google/android/material/shape/f;

    .line 24
    new-instance v0, Lcom/google/android/material/shape/a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/google/android/material/shape/a;-><init>(F)V

    iput-object v0, p0, Lcom/google/android/material/shape/r;->e:Lcom/google/android/material/shape/e;

    .line 25
    new-instance v0, Lcom/google/android/material/shape/a;

    invoke-direct {v0, v1}, Lcom/google/android/material/shape/a;-><init>(F)V

    iput-object v0, p0, Lcom/google/android/material/shape/r;->f:Lcom/google/android/material/shape/e;

    .line 26
    new-instance v0, Lcom/google/android/material/shape/a;

    invoke-direct {v0, v1}, Lcom/google/android/material/shape/a;-><init>(F)V

    iput-object v0, p0, Lcom/google/android/material/shape/r;->g:Lcom/google/android/material/shape/e;

    .line 27
    new-instance v0, Lcom/google/android/material/shape/a;

    invoke-direct {v0, v1}, Lcom/google/android/material/shape/a;-><init>(F)V

    iput-object v0, p0, Lcom/google/android/material/shape/r;->h:Lcom/google/android/material/shape/e;

    .line 28
    new-instance v0, Lcom/google/android/material/shape/h;

    invoke-direct {v0}, Lcom/google/android/material/shape/h;-><init>()V

    .line 29
    iput-object v0, p0, Lcom/google/android/material/shape/r;->i:Lcom/google/android/material/shape/h;

    .line 30
    new-instance v0, Lcom/google/android/material/shape/h;

    invoke-direct {v0}, Lcom/google/android/material/shape/h;-><init>()V

    .line 31
    iput-object v0, p0, Lcom/google/android/material/shape/r;->j:Lcom/google/android/material/shape/h;

    .line 32
    new-instance v0, Lcom/google/android/material/shape/h;

    invoke-direct {v0}, Lcom/google/android/material/shape/h;-><init>()V

    .line 33
    iput-object v0, p0, Lcom/google/android/material/shape/r;->k:Lcom/google/android/material/shape/h;

    .line 34
    new-instance v0, Lcom/google/android/material/shape/h;

    invoke-direct {v0}, Lcom/google/android/material/shape/h;-><init>()V

    .line 35
    iput-object v0, p0, Lcom/google/android/material/shape/r;->l:Lcom/google/android/material/shape/h;

    return-void
.end method

.method private constructor <init>(Lcom/google/android/material/shape/r$b;)V
    .locals 1
    .param p1    # Lcom/google/android/material/shape/r$b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {p1}, Lcom/google/android/material/shape/r$b;->a(Lcom/google/android/material/shape/r$b;)Lcom/google/android/material/shape/f;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/material/shape/r;->a:Lcom/google/android/material/shape/f;

    .line 4
    invoke-static {p1}, Lcom/google/android/material/shape/r$b;->e(Lcom/google/android/material/shape/r$b;)Lcom/google/android/material/shape/f;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/material/shape/r;->b:Lcom/google/android/material/shape/f;

    .line 5
    invoke-static {p1}, Lcom/google/android/material/shape/r$b;->f(Lcom/google/android/material/shape/r$b;)Lcom/google/android/material/shape/f;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/material/shape/r;->c:Lcom/google/android/material/shape/f;

    .line 6
    invoke-static {p1}, Lcom/google/android/material/shape/r$b;->g(Lcom/google/android/material/shape/r$b;)Lcom/google/android/material/shape/f;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/material/shape/r;->d:Lcom/google/android/material/shape/f;

    .line 7
    invoke-static {p1}, Lcom/google/android/material/shape/r$b;->h(Lcom/google/android/material/shape/r$b;)Lcom/google/android/material/shape/e;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/material/shape/r;->e:Lcom/google/android/material/shape/e;

    .line 8
    invoke-static {p1}, Lcom/google/android/material/shape/r$b;->i(Lcom/google/android/material/shape/r$b;)Lcom/google/android/material/shape/e;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/material/shape/r;->f:Lcom/google/android/material/shape/e;

    .line 9
    invoke-static {p1}, Lcom/google/android/material/shape/r$b;->j(Lcom/google/android/material/shape/r$b;)Lcom/google/android/material/shape/e;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/material/shape/r;->g:Lcom/google/android/material/shape/e;

    .line 10
    invoke-static {p1}, Lcom/google/android/material/shape/r$b;->k(Lcom/google/android/material/shape/r$b;)Lcom/google/android/material/shape/e;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/material/shape/r;->h:Lcom/google/android/material/shape/e;

    .line 11
    invoke-static {p1}, Lcom/google/android/material/shape/r$b;->l(Lcom/google/android/material/shape/r$b;)Lcom/google/android/material/shape/h;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/material/shape/r;->i:Lcom/google/android/material/shape/h;

    .line 12
    invoke-static {p1}, Lcom/google/android/material/shape/r$b;->b(Lcom/google/android/material/shape/r$b;)Lcom/google/android/material/shape/h;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/material/shape/r;->j:Lcom/google/android/material/shape/h;

    .line 13
    invoke-static {p1}, Lcom/google/android/material/shape/r$b;->c(Lcom/google/android/material/shape/r$b;)Lcom/google/android/material/shape/h;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/material/shape/r;->k:Lcom/google/android/material/shape/h;

    .line 14
    invoke-static {p1}, Lcom/google/android/material/shape/r$b;->d(Lcom/google/android/material/shape/r$b;)Lcom/google/android/material/shape/h;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/material/shape/r;->l:Lcom/google/android/material/shape/h;

    return-void
.end method

.method synthetic constructor <init>(Lcom/google/android/material/shape/r$b;Lcom/google/android/material/shape/r$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/shape/r;-><init>(Lcom/google/android/material/shape/r$b;)V

    return-void
.end method

.method public static g()Lcom/google/android/material/shape/r$b;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/shape/r$b;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/shape/r$b;-><init>()V

    .line 6
    return-object v0
.end method

.method public static h(Landroid/content/Context;II)Lcom/google/android/material/shape/r$b;
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, p1, p2, v0}, Lcom/google/android/material/shape/r;->i(Landroid/content/Context;III)Lcom/google/android/material/shape/r$b;

    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method private static i(Landroid/content/Context;III)Lcom/google/android/material/shape/r$b;
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/shape/a;

    .line 3
    int-to-float p3, p3

    .line 4
    invoke-direct {v0, p3}, Lcom/google/android/material/shape/a;-><init>(F)V

    .line 7
    invoke-static {p0, p1, p2, v0}, Lcom/google/android/material/shape/r;->j(Landroid/content/Context;IILcom/google/android/material/shape/e;)Lcom/google/android/material/shape/r$b;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method private static j(Landroid/content/Context;IILcom/google/android/material/shape/e;)Lcom/google/android/material/shape/r$b;
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/h1;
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
    new-instance v0, Landroid/view/ContextThemeWrapper;

    .line 3
    invoke-direct {v0, p0, p1}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    .line 6
    if-eqz p2, :cond_0

    .line 8
    invoke-virtual {v0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 11
    move-result-object p0

    .line 12
    const/4 p1, 0x1

    .line 13
    invoke-virtual {p0, p2, p1}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 16
    :cond_0
    sget-object p0, Lk5/a$o;->Gb:[I

    .line 18
    invoke-virtual {v0, p0}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 21
    move-result-object p0

    .line 22
    invoke-static {p0, p3}, Lcom/google/android/material/shape/r;->o(Landroid/content/res/TypedArray;Lcom/google/android/material/shape/e;)Lcom/google/android/material/shape/r$b;

    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public static k(Landroid/content/Context;Landroid/util/AttributeSet;II)Lcom/google/android/material/shape/r$b;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/f;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, p1, p2, p3, v0}, Lcom/google/android/material/shape/r;->l(Landroid/content/Context;Landroid/util/AttributeSet;III)Lcom/google/android/material/shape/r$b;

    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static l(Landroid/content/Context;Landroid/util/AttributeSet;III)Lcom/google/android/material/shape/r$b;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/f;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/shape/a;

    .line 3
    int-to-float p4, p4

    .line 4
    invoke-direct {v0, p4}, Lcom/google/android/material/shape/a;-><init>(F)V

    .line 7
    invoke-static {p0, p1, p2, p3, v0}, Lcom/google/android/material/shape/r;->m(Landroid/content/Context;Landroid/util/AttributeSet;IILcom/google/android/material/shape/e;)Lcom/google/android/material/shape/r$b;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static m(Landroid/content/Context;Landroid/util/AttributeSet;IILcom/google/android/material/shape/e;)Lcom/google/android/material/shape/r$b;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/f;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param
    .param p4    # Lcom/google/android/material/shape/e;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lk5/a$o;->P7:[I

    .line 3
    invoke-virtual {p0, p1, v0, p2, p3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 6
    move-result-object p1

    .line 7
    sget p2, Lk5/a$o;->Q7:I

    .line 9
    const/4 p3, 0x0

    .line 10
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 13
    move-result p2

    .line 14
    sget v0, Lk5/a$o;->R7:I

    .line 16
    invoke-virtual {p1, v0, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 19
    move-result p3

    .line 20
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 23
    invoke-static {p0, p2, p3, p4}, Lcom/google/android/material/shape/r;->j(Landroid/content/Context;IILcom/google/android/material/shape/e;)Lcom/google/android/material/shape/r$b;

    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method

.method public static n(Landroid/content/res/Resources$Theme;I)Lcom/google/android/material/shape/r$b;
    .locals 1
    .param p0    # Landroid/content/res/Resources$Theme;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lk5/a$o;->Gb:[I

    .line 3
    invoke-virtual {p0, p1, v0}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    .line 6
    move-result-object p0

    .line 7
    new-instance p1, Lcom/google/android/material/shape/a;

    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-direct {p1, v0}, Lcom/google/android/material/shape/a;-><init>(F)V

    .line 13
    invoke-static {p0, p1}, Lcom/google/android/material/shape/r;->o(Landroid/content/res/TypedArray;Lcom/google/android/material/shape/e;)Lcom/google/android/material/shape/r$b;

    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method private static o(Landroid/content/res/TypedArray;Lcom/google/android/material/shape/e;)Lcom/google/android/material/shape/r$b;
    .locals 8
    .param p1    # Lcom/google/android/material/shape/e;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    :try_start_0
    sget v0, Lk5/a$o;->Hb:I

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 7
    move-result v0

    .line 8
    sget v1, Lk5/a$o;->Kb:I

    .line 10
    invoke-virtual {p0, v1, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 13
    move-result v1

    .line 14
    sget v2, Lk5/a$o;->Lb:I

    .line 16
    invoke-virtual {p0, v2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 19
    move-result v2

    .line 20
    sget v3, Lk5/a$o;->Jb:I

    .line 22
    invoke-virtual {p0, v3, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 25
    move-result v3

    .line 26
    sget v4, Lk5/a$o;->Ib:I

    .line 28
    invoke-virtual {p0, v4, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 31
    move-result v0

    .line 32
    sget v4, Lk5/a$o;->Mb:I

    .line 34
    invoke-static {p0, v4, p1}, Lcom/google/android/material/shape/r;->v(Landroid/content/res/TypedArray;ILcom/google/android/material/shape/e;)Lcom/google/android/material/shape/e;

    .line 37
    move-result-object p1

    .line 38
    sget v4, Lk5/a$o;->Pb:I

    .line 40
    invoke-static {p0, v4, p1}, Lcom/google/android/material/shape/r;->v(Landroid/content/res/TypedArray;ILcom/google/android/material/shape/e;)Lcom/google/android/material/shape/e;

    .line 43
    move-result-object v4

    .line 44
    sget v5, Lk5/a$o;->Qb:I

    .line 46
    invoke-static {p0, v5, p1}, Lcom/google/android/material/shape/r;->v(Landroid/content/res/TypedArray;ILcom/google/android/material/shape/e;)Lcom/google/android/material/shape/e;

    .line 49
    move-result-object v5

    .line 50
    sget v6, Lk5/a$o;->Ob:I

    .line 52
    invoke-static {p0, v6, p1}, Lcom/google/android/material/shape/r;->v(Landroid/content/res/TypedArray;ILcom/google/android/material/shape/e;)Lcom/google/android/material/shape/e;

    .line 55
    move-result-object v6

    .line 56
    sget v7, Lk5/a$o;->Nb:I

    .line 58
    invoke-static {p0, v7, p1}, Lcom/google/android/material/shape/r;->v(Landroid/content/res/TypedArray;ILcom/google/android/material/shape/e;)Lcom/google/android/material/shape/e;

    .line 61
    move-result-object p1

    .line 62
    new-instance v7, Lcom/google/android/material/shape/r$b;

    .line 64
    invoke-direct {v7}, Lcom/google/android/material/shape/r$b;-><init>()V

    .line 67
    invoke-virtual {v7, v1, v4}, Lcom/google/android/material/shape/r$b;->J(ILcom/google/android/material/shape/e;)Lcom/google/android/material/shape/r$b;

    .line 70
    invoke-virtual {v7, v2, v5}, Lcom/google/android/material/shape/r$b;->O(ILcom/google/android/material/shape/e;)Lcom/google/android/material/shape/r$b;

    .line 73
    invoke-virtual {v7, v3, v6}, Lcom/google/android/material/shape/r$b;->A(ILcom/google/android/material/shape/e;)Lcom/google/android/material/shape/r$b;

    .line 76
    invoke-virtual {v7, v0, p1}, Lcom/google/android/material/shape/r$b;->v(ILcom/google/android/material/shape/e;)Lcom/google/android/material/shape/r$b;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 79
    invoke-virtual {p0}, Landroid/content/res/TypedArray;->recycle()V

    .line 82
    return-object v7

    .line 83
    :catchall_0
    move-exception p1

    .line 84
    invoke-virtual {p0}, Landroid/content/res/TypedArray;->recycle()V

    .line 87
    throw p1
.end method

.method static p(II)Z
    .locals 0

    .prologue
    .line 1
    or-int/2addr p1, p0

    .line 2
    if-ne p1, p0, :cond_0

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0

    .line 6
    :cond_0
    const/4 p0, 0x0

    .line 7
    return p0
.end method

.method public static v(Landroid/content/res/TypedArray;ILcom/google/android/material/shape/e;)Lcom/google/android/material/shape/e;
    .locals 2
    .param p0    # Landroid/content/res/TypedArray;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Lcom/google/android/material/shape/e;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget v0, p1, Landroid/util/TypedValue;->type:I

    .line 10
    const/4 v1, 0x5

    .line 11
    if-ne v0, v1, :cond_1

    .line 13
    new-instance p2, Lcom/google/android/material/shape/a;

    .line 15
    iget p1, p1, Landroid/util/TypedValue;->data:I

    .line 17
    invoke-virtual {p0}, Landroid/content/res/TypedArray;->getResources()Landroid/content/res/Resources;

    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 24
    move-result-object p0

    .line 25
    invoke-static {p1, p0}, Landroid/util/TypedValue;->complexToDimensionPixelSize(ILandroid/util/DisplayMetrics;)I

    .line 28
    move-result p0

    .line 29
    int-to-float p0, p0

    .line 30
    invoke-direct {p2, p0}, Lcom/google/android/material/shape/a;-><init>(F)V

    .line 33
    return-object p2

    .line 34
    :cond_1
    const/4 p0, 0x6

    .line 35
    if-ne v0, p0, :cond_2

    .line 37
    new-instance p0, Lcom/google/android/material/shape/o;

    .line 39
    const/high16 p2, 0x3f800000    # 1.0f

    .line 41
    invoke-virtual {p1, p2, p2}, Landroid/util/TypedValue;->getFraction(FF)F

    .line 44
    move-result p1

    .line 45
    invoke-direct {p0, p1}, Lcom/google/android/material/shape/o;-><init>(F)V

    .line 48
    return-object p0

    .line 49
    :cond_2
    :goto_0
    return-object p2
.end method


# virtual methods
.method public A()Lcom/google/android/material/shape/e;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/r;->e:Lcom/google/android/material/shape/e;

    .line 3
    return-object v0
.end method

.method public B()Lcom/google/android/material/shape/f;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/r;->b:Lcom/google/android/material/shape/f;

    .line 3
    return-object v0
.end method

.method public C()Lcom/google/android/material/shape/e;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/r;->f:Lcom/google/android/material/shape/e;

    .line 3
    return-object v0
.end method

.method public D()Z
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/r;->b:Lcom/google/android/material/shape/f;

    .line 3
    instance-of v0, v0, Lcom/google/android/material/shape/p;

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/google/android/material/shape/r;->a:Lcom/google/android/material/shape/f;

    .line 9
    instance-of v0, v0, Lcom/google/android/material/shape/p;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    iget-object v0, p0, Lcom/google/android/material/shape/r;->c:Lcom/google/android/material/shape/f;

    .line 15
    instance-of v0, v0, Lcom/google/android/material/shape/p;

    .line 17
    if-eqz v0, :cond_0

    .line 19
    iget-object v0, p0, Lcom/google/android/material/shape/r;->d:Lcom/google/android/material/shape/f;

    .line 21
    instance-of v0, v0, Lcom/google/android/material/shape/p;

    .line 23
    if-eqz v0, :cond_0

    .line 25
    const/4 v0, 0x1

    .line 26
    return v0

    .line 27
    :cond_0
    const/4 v0, 0x0

    .line 28
    return v0
.end method

.method public E(Landroid/graphics/RectF;)Z
    .locals 5
    .param p1    # Landroid/graphics/RectF;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/r;->l:Lcom/google/android/material/shape/h;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    move-result-object v0

    .line 7
    const-class v1, Lcom/google/android/material/shape/h;

    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 12
    move-result v0

    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x1

    .line 15
    if-eqz v0, :cond_0

    .line 17
    iget-object v0, p0, Lcom/google/android/material/shape/r;->j:Lcom/google/android/material/shape/h;

    .line 19
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 29
    iget-object v0, p0, Lcom/google/android/material/shape/r;->i:Lcom/google/android/material/shape/h;

    .line 31
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_0

    .line 41
    iget-object v0, p0, Lcom/google/android/material/shape/r;->k:Lcom/google/android/material/shape/h;

    .line 43
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_0

    .line 53
    move v0, v3

    .line 54
    goto :goto_0

    .line 55
    :cond_0
    move v0, v2

    .line 56
    :goto_0
    iget-object v1, p0, Lcom/google/android/material/shape/r;->e:Lcom/google/android/material/shape/e;

    .line 58
    invoke-interface {v1, p1}, Lcom/google/android/material/shape/e;->a(Landroid/graphics/RectF;)F

    .line 61
    move-result v1

    .line 62
    iget-object v4, p0, Lcom/google/android/material/shape/r;->f:Lcom/google/android/material/shape/e;

    .line 64
    invoke-interface {v4, p1}, Lcom/google/android/material/shape/e;->a(Landroid/graphics/RectF;)F

    .line 67
    move-result v4

    .line 68
    cmpl-float v4, v4, v1

    .line 70
    if-nez v4, :cond_1

    .line 72
    iget-object v4, p0, Lcom/google/android/material/shape/r;->h:Lcom/google/android/material/shape/e;

    .line 74
    invoke-interface {v4, p1}, Lcom/google/android/material/shape/e;->a(Landroid/graphics/RectF;)F

    .line 77
    move-result v4

    .line 78
    cmpl-float v4, v4, v1

    .line 80
    if-nez v4, :cond_1

    .line 82
    iget-object v4, p0, Lcom/google/android/material/shape/r;->g:Lcom/google/android/material/shape/e;

    .line 84
    invoke-interface {v4, p1}, Lcom/google/android/material/shape/e;->a(Landroid/graphics/RectF;)F

    .line 87
    move-result p1

    .line 88
    cmpl-float p1, p1, v1

    .line 90
    if-nez p1, :cond_1

    .line 92
    move p1, v3

    .line 93
    goto :goto_1

    .line 94
    :cond_1
    move p1, v2

    .line 95
    :goto_1
    if-eqz v0, :cond_2

    .line 97
    if-eqz p1, :cond_2

    .line 99
    invoke-virtual {p0}, Lcom/google/android/material/shape/r;->D()Z

    .line 102
    move-result p1

    .line 103
    if-eqz p1, :cond_2

    .line 105
    return v3

    .line 106
    :cond_2
    return v2
.end method

.method public F()Lcom/google/android/material/shape/r$b;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/shape/r$b;

    .line 3
    invoke-direct {v0, p0}, Lcom/google/android/material/shape/r$b;-><init>(Lcom/google/android/material/shape/r;)V

    .line 6
    return-object v0
.end method

.method public G(Lcom/google/android/material/shape/r$c;)Lcom/google/android/material/shape/r;
    .locals 2
    .param p1    # Lcom/google/android/material/shape/r$c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/shape/r;->F()Lcom/google/android/material/shape/r$b;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/google/android/material/shape/r;->A()Lcom/google/android/material/shape/e;

    .line 8
    move-result-object v1

    .line 9
    invoke-interface {p1, v1}, Lcom/google/android/material/shape/r$c;->a(Lcom/google/android/material/shape/e;)Lcom/google/android/material/shape/e;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, Lcom/google/android/material/shape/r$b;->M(Lcom/google/android/material/shape/e;)Lcom/google/android/material/shape/r$b;

    .line 16
    invoke-virtual {p0}, Lcom/google/android/material/shape/r;->C()Lcom/google/android/material/shape/e;

    .line 19
    move-result-object v1

    .line 20
    invoke-interface {p1, v1}, Lcom/google/android/material/shape/r$c;->a(Lcom/google/android/material/shape/e;)Lcom/google/android/material/shape/e;

    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Lcom/google/android/material/shape/r$b;->R(Lcom/google/android/material/shape/e;)Lcom/google/android/material/shape/r$b;

    .line 27
    invoke-virtual {p0}, Lcom/google/android/material/shape/r;->s()Lcom/google/android/material/shape/e;

    .line 30
    move-result-object v1

    .line 31
    invoke-interface {p1, v1}, Lcom/google/android/material/shape/r$c;->a(Lcom/google/android/material/shape/e;)Lcom/google/android/material/shape/e;

    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0, v1}, Lcom/google/android/material/shape/r$b;->y(Lcom/google/android/material/shape/e;)Lcom/google/android/material/shape/r$b;

    .line 38
    invoke-virtual {p0}, Lcom/google/android/material/shape/r;->u()Lcom/google/android/material/shape/e;

    .line 41
    move-result-object v1

    .line 42
    invoke-interface {p1, v1}, Lcom/google/android/material/shape/r$c;->a(Lcom/google/android/material/shape/e;)Lcom/google/android/material/shape/e;

    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {v0, p1}, Lcom/google/android/material/shape/r$b;->D(Lcom/google/android/material/shape/e;)Lcom/google/android/material/shape/r$b;

    .line 49
    invoke-virtual {v0}, Lcom/google/android/material/shape/r$b;->m()Lcom/google/android/material/shape/r;

    .line 52
    move-result-object p1

    .line 53
    return-object p1
.end method

.method public a(F)Lcom/google/android/material/shape/r;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/shape/r;->F()Lcom/google/android/material/shape/r$b;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/google/android/material/shape/r$b;->o(F)Lcom/google/android/material/shape/r$b;

    .line 8
    invoke-virtual {v0}, Lcom/google/android/material/shape/r$b;->m()Lcom/google/android/material/shape/r;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public b([I)Lcom/google/android/material/shape/r;
    .locals 0
    .param p1    # [I
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    return-object p0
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
    invoke-virtual {p0}, Lcom/google/android/material/shape/r;->F()Lcom/google/android/material/shape/r$b;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/google/android/material/shape/r$b;->p(Lcom/google/android/material/shape/e;)Lcom/google/android/material/shape/r$b;

    .line 8
    invoke-virtual {v0}, Lcom/google/android/material/shape/r$b;->m()Lcom/google/android/material/shape/r;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public d()Lcom/google/android/material/shape/r;
    .locals 0
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method public e()[Lcom/google/android/material/shape/r;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    filled-new-array {p0}, [Lcom/google/android/material/shape/r;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public f()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public q()Lcom/google/android/material/shape/h;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/r;->k:Lcom/google/android/material/shape/h;

    .line 3
    return-object v0
.end method

.method public r()Lcom/google/android/material/shape/f;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/r;->d:Lcom/google/android/material/shape/f;

    .line 3
    return-object v0
.end method

.method public s()Lcom/google/android/material/shape/e;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/r;->h:Lcom/google/android/material/shape/e;

    .line 3
    return-object v0
.end method

.method public t()Lcom/google/android/material/shape/f;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/r;->c:Lcom/google/android/material/shape/f;

    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "["

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-virtual {p0}, Lcom/google/android/material/shape/r;->A()Lcom/google/android/material/shape/e;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 15
    const-string v1, ", "

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    invoke-virtual {p0}, Lcom/google/android/material/shape/r;->C()Lcom/google/android/material/shape/e;

    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    invoke-virtual {p0}, Lcom/google/android/material/shape/r;->u()Lcom/google/android/material/shape/e;

    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    invoke-virtual {p0}, Lcom/google/android/material/shape/r;->s()Lcom/google/android/material/shape/e;

    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 47
    const-string v1, "]"

    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    move-result-object v0

    .line 56
    return-object v0
.end method

.method public u()Lcom/google/android/material/shape/e;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/r;->g:Lcom/google/android/material/shape/e;

    .line 3
    return-object v0
.end method

.method public w()Lcom/google/android/material/shape/h;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/r;->l:Lcom/google/android/material/shape/h;

    .line 3
    return-object v0
.end method

.method public x()Lcom/google/android/material/shape/h;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/r;->j:Lcom/google/android/material/shape/h;

    .line 3
    return-object v0
.end method

.method public y()Lcom/google/android/material/shape/h;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/r;->i:Lcom/google/android/material/shape/h;

    .line 3
    return-object v0
.end method

.method public z()Lcom/google/android/material/shape/f;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/r;->a:Lcom/google/android/material/shape/f;

    .line 3
    return-object v0
.end method
