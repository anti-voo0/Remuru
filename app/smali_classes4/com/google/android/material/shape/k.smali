.class public Lcom/google/android/material/shape/k;
.super Landroid/graphics/drawable/Drawable;
.source "MaterialShapeDrawable.java"

# interfaces
.implements Landroidx/core/graphics/drawable/i;
.implements Lcom/google/android/material/shape/v;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/shape/k$e;,
        Lcom/google/android/material/shape/k$d;,
        Lcom/google/android/material/shape/k$f;,
        Lcom/google/android/material/shape/k$c;
    }
.end annotation


# static fields
.field private static final F:Ljava/lang/String;

.field private static final G:F = 0.75f

.field private static final H:F = 0.25f

.field static final I:Lcom/google/android/material/shape/r;

.field public static final L:I = 0x0

.field public static final M:I = 0x1

.field public static final Q:I = 0x2

.field private static final X:Landroid/graphics/Paint;

.field private static final Y:[Lcom/google/android/material/shape/k$f;


# instance fields
.field private A:Landroidx/dynamicanimation/animation/o;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field B:[Landroidx/dynamicanimation/animation/n;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private C:[F
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private D:[F
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private E:Lcom/google/android/material/shape/k$e;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final a:Lcom/google/android/material/shape/r$c;

.field private b:Lcom/google/android/material/shape/k$d;

.field private final c:[Lcom/google/android/material/shape/t$j;

.field private final d:[Lcom/google/android/material/shape/t$j;

.field private final e:Ljava/util/BitSet;

.field private f:Z

.field private g:Z

.field private final h:Landroid/graphics/Matrix;

.field private final i:Landroid/graphics/Path;

.field private final j:Landroid/graphics/Path;

.field private final k:Landroid/graphics/RectF;

.field private final l:Landroid/graphics/RectF;

.field private final m:Landroid/graphics/Region;

.field private final n:Landroid/graphics/Region;

.field private final o:Landroid/graphics/Paint;

.field private final p:Landroid/graphics/Paint;

.field private final q:Lcom/google/android/material/shadow/b;

.field private final r:Lcom/google/android/material/shape/s$b;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private final s:Lcom/google/android/material/shape/s;

.field private t:Landroid/graphics/PorterDuffColorFilter;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private u:Landroid/graphics/PorterDuffColorFilter;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private v:I

.field private final w:Landroid/graphics/RectF;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private x:Z

.field private y:Z

.field private z:Lcom/google/android/material/shape/r;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    const-string v0, "k"

    sput-object v0, Lcom/google/android/material/shape/k;->F:Ljava/lang/String;

    .line 1
    new-instance v0, Lcom/google/android/material/shape/r$b;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/shape/r$b;-><init>()V

    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, v2, v1}, Lcom/google/android/material/shape/r$b;->q(IF)Lcom/google/android/material/shape/r$b;

    .line 11
    invoke-virtual {v0}, Lcom/google/android/material/shape/r$b;->m()Lcom/google/android/material/shape/r;

    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/google/android/material/shape/k;->I:Lcom/google/android/material/shape/r;

    .line 17
    new-instance v0, Landroid/graphics/Paint;

    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 23
    sput-object v0, Lcom/google/android/material/shape/k;->X:Landroid/graphics/Paint;

    .line 25
    const/4 v1, -0x1

    .line 26
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 29
    new-instance v1, Landroid/graphics/PorterDuffXfermode;

    .line 31
    sget-object v3, Landroid/graphics/PorterDuff$Mode;->DST_OUT:Landroid/graphics/PorterDuff$Mode;

    .line 33
    invoke-direct {v1, v3}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    .line 36
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 39
    const/4 v0, 0x4

    .line 40
    new-array v0, v0, [Lcom/google/android/material/shape/k$f;

    .line 42
    sput-object v0, Lcom/google/android/material/shape/k;->Y:[Lcom/google/android/material/shape/k$f;

    .line 44
    :goto_0
    sget-object v0, Lcom/google/android/material/shape/k;->Y:[Lcom/google/android/material/shape/k$f;

    .line 46
    array-length v1, v0

    .line 47
    if-ge v2, v1, :cond_0

    .line 49
    new-instance v1, Lcom/google/android/material/shape/k$f;

    .line 51
    invoke-direct {v1, v2}, Lcom/google/android/material/shape/k$f;-><init>(I)V

    .line 54
    aput-object v1, v0, v2

    .line 56
    add-int/lit8 v2, v2, 0x1

    .line 58
    goto :goto_0

    .line 59
    :cond_0
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/shape/r;

    invoke-direct {v0}, Lcom/google/android/material/shape/r;-><init>()V

    invoke-direct {p0, v0}, Lcom/google/android/material/shape/k;-><init>(Lcom/google/android/material/shape/r;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/f;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param

    .prologue
    const/4 v0, 0x0

    .line 31
    invoke-static {p1, p2, p3, p4, v0}, Lcom/google/android/material/shape/r;->l(Landroid/content/Context;Landroid/util/AttributeSet;III)Lcom/google/android/material/shape/r$b;

    move-result-object p1

    .line 32
    invoke-virtual {p1}, Lcom/google/android/material/shape/r$b;->m()Lcom/google/android/material/shape/r;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/google/android/material/shape/k;-><init>(Lcom/google/android/material/shape/r;)V

    return-void
.end method

.method protected constructor <init>(Lcom/google/android/material/shape/k$d;)V
    .locals 5
    .param p1    # Lcom/google/android/material/shape/k$d;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 5
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    .line 6
    new-instance v0, Lcom/google/android/material/shape/k$a;

    invoke-direct {v0, p0}, Lcom/google/android/material/shape/k$a;-><init>(Lcom/google/android/material/shape/k;)V

    iput-object v0, p0, Lcom/google/android/material/shape/k;->a:Lcom/google/android/material/shape/r$c;

    const/4 v0, 0x4

    .line 7
    new-array v1, v0, [Lcom/google/android/material/shape/t$j;

    iput-object v1, p0, Lcom/google/android/material/shape/k;->c:[Lcom/google/android/material/shape/t$j;

    .line 8
    new-array v1, v0, [Lcom/google/android/material/shape/t$j;

    iput-object v1, p0, Lcom/google/android/material/shape/k;->d:[Lcom/google/android/material/shape/t$j;

    .line 9
    new-instance v1, Ljava/util/BitSet;

    const/16 v2, 0x8

    invoke-direct {v1, v2}, Ljava/util/BitSet;-><init>(I)V

    iput-object v1, p0, Lcom/google/android/material/shape/k;->e:Ljava/util/BitSet;

    .line 10
    new-instance v1, Landroid/graphics/Matrix;

    invoke-direct {v1}, Landroid/graphics/Matrix;-><init>()V

    iput-object v1, p0, Lcom/google/android/material/shape/k;->h:Landroid/graphics/Matrix;

    .line 11
    new-instance v1, Landroid/graphics/Path;

    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    iput-object v1, p0, Lcom/google/android/material/shape/k;->i:Landroid/graphics/Path;

    .line 12
    new-instance v1, Landroid/graphics/Path;

    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    iput-object v1, p0, Lcom/google/android/material/shape/k;->j:Landroid/graphics/Path;

    .line 13
    new-instance v1, Landroid/graphics/RectF;

    invoke-direct {v1}, Landroid/graphics/RectF;-><init>()V

    iput-object v1, p0, Lcom/google/android/material/shape/k;->k:Landroid/graphics/RectF;

    .line 14
    new-instance v1, Landroid/graphics/RectF;

    invoke-direct {v1}, Landroid/graphics/RectF;-><init>()V

    iput-object v1, p0, Lcom/google/android/material/shape/k;->l:Landroid/graphics/RectF;

    .line 15
    new-instance v1, Landroid/graphics/Region;

    invoke-direct {v1}, Landroid/graphics/Region;-><init>()V

    iput-object v1, p0, Lcom/google/android/material/shape/k;->m:Landroid/graphics/Region;

    .line 16
    new-instance v1, Landroid/graphics/Region;

    invoke-direct {v1}, Landroid/graphics/Region;-><init>()V

    iput-object v1, p0, Lcom/google/android/material/shape/k;->n:Landroid/graphics/Region;

    .line 17
    new-instance v1, Landroid/graphics/Paint;

    const/4 v2, 0x1

    invoke-direct {v1, v2}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v1, p0, Lcom/google/android/material/shape/k;->o:Landroid/graphics/Paint;

    .line 18
    new-instance v3, Landroid/graphics/Paint;

    invoke-direct {v3, v2}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v3, p0, Lcom/google/android/material/shape/k;->p:Landroid/graphics/Paint;

    .line 19
    new-instance v4, Lcom/google/android/material/shadow/b;

    invoke-direct {v4}, Lcom/google/android/material/shadow/b;-><init>()V

    iput-object v4, p0, Lcom/google/android/material/shape/k;->q:Lcom/google/android/material/shadow/b;

    .line 20
    invoke-static {}, Lcom/google/android/material/shape/s;->m()Lcom/google/android/material/shape/s;

    move-result-object v4

    iput-object v4, p0, Lcom/google/android/material/shape/k;->s:Lcom/google/android/material/shape/s;

    .line 21
    new-instance v4, Landroid/graphics/RectF;

    invoke-direct {v4}, Landroid/graphics/RectF;-><init>()V

    iput-object v4, p0, Lcom/google/android/material/shape/k;->w:Landroid/graphics/RectF;

    .line 22
    iput-boolean v2, p0, Lcom/google/android/material/shape/k;->x:Z

    .line 23
    iput-boolean v2, p0, Lcom/google/android/material/shape/k;->y:Z

    .line 24
    new-array v0, v0, [Landroidx/dynamicanimation/animation/n;

    iput-object v0, p0, Lcom/google/android/material/shape/k;->B:[Landroidx/dynamicanimation/animation/n;

    .line 25
    iput-object p1, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 26
    sget-object p1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v3, p1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 27
    sget-object p1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v1, p1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 28
    invoke-direct {p0}, Lcom/google/android/material/shape/k;->j1()Z

    .line 29
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getState()[I

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/google/android/material/shape/k;->f1([I)Z

    .line 30
    new-instance p1, Lcom/google/android/material/shape/k$b;

    invoke-direct {p1, p0}, Lcom/google/android/material/shape/k$b;-><init>(Lcom/google/android/material/shape/k;)V

    iput-object p1, p0, Lcom/google/android/material/shape/k;->r:Lcom/google/android/material/shape/s$b;

    return-void
.end method

.method public constructor <init>(Lcom/google/android/material/shape/q;)V
    .locals 2
    .param p1    # Lcom/google/android/material/shape/q;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 4
    new-instance v0, Lcom/google/android/material/shape/k$d;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Lcom/google/android/material/shape/k$d;-><init>(Lcom/google/android/material/shape/q;Ln5/a;)V

    invoke-direct {p0, v0}, Lcom/google/android/material/shape/k;-><init>(Lcom/google/android/material/shape/k$d;)V

    return-void
.end method

.method public constructor <init>(Lcom/google/android/material/shape/r;)V
    .locals 2
    .param p1    # Lcom/google/android/material/shape/r;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 3
    new-instance v0, Lcom/google/android/material/shape/k$d;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Lcom/google/android/material/shape/k$d;-><init>(Lcom/google/android/material/shape/q;Ln5/a;)V

    invoke-direct {p0, v0}, Lcom/google/android/material/shape/k;-><init>(Lcom/google/android/material/shape/k$d;)V

    return-void
.end method

.method public constructor <init>(Lcom/google/android/material/shape/u;)V
    .locals 0
    .param p1    # Lcom/google/android/material/shape/u;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0, p1}, Lcom/google/android/material/shape/k;-><init>(Lcom/google/android/material/shape/r;)V

    return-void
.end method

.method private A(Landroid/graphics/Canvas;Landroid/graphics/Paint;Landroid/graphics/Path;Lcom/google/android/material/shape/r;[FLandroid/graphics/RectF;)V
    .locals 0
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/Paint;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Landroid/graphics/Path;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Lcom/google/android/material/shape/r;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p5    # [F
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p6    # Landroid/graphics/RectF;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p6, p4, p5}, Lcom/google/android/material/shape/k;->p(Landroid/graphics/RectF;Lcom/google/android/material/shape/r;[F)F

    .line 4
    move-result p4

    .line 5
    const/4 p5, 0x0

    .line 6
    cmpl-float p5, p4, p5

    .line 8
    if-ltz p5, :cond_0

    .line 10
    iget-object p3, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 12
    iget p3, p3, Lcom/google/android/material/shape/k$d;->k:F

    .line 14
    mul-float/2addr p4, p3

    .line 15
    invoke-virtual {p1, p6, p4, p4, p2}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 18
    return-void

    .line 19
    :cond_0
    invoke-virtual {p1, p3, p2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 22
    return-void
.end method

.method private F()Landroid/graphics/RectF;
    .locals 2
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->l:Landroid/graphics/RectF;

    .line 3
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->E()Landroid/graphics/RectF;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Landroid/graphics/RectF;->set(Landroid/graphics/RectF;)V

    .line 10
    invoke-direct {p0}, Lcom/google/android/material/shape/k;->b0()F

    .line 13
    move-result v0

    .line 14
    iget-object v1, p0, Lcom/google/android/material/shape/k;->l:Landroid/graphics/RectF;

    .line 16
    invoke-virtual {v1, v0, v0}, Landroid/graphics/RectF;->inset(FF)V

    .line 19
    iget-object v0, p0, Lcom/google/android/material/shape/k;->l:Landroid/graphics/RectF;

    .line 21
    return-object v0
.end method

.method private U0(Lcom/google/android/material/shape/b0;)V
    .locals 2
    .param p1    # Lcom/google/android/material/shape/b0;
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
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget-object v1, v0, Lcom/google/android/material/shape/k$d;->a:Lcom/google/android/material/shape/q;

    .line 5
    if-eq v1, p1, :cond_0

    .line 7
    iput-object p1, v0, Lcom/google/android/material/shape/k$d;->a:Lcom/google/android/material/shape/q;

    .line 9
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 12
    move-result-object p1

    .line 13
    const/4 v0, 0x1

    .line 14
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/shape/k;->h1([IZ)V

    .line 17
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->invalidateSelf()V

    .line 20
    :cond_0
    return-void
.end method

.method static synthetic b(Lcom/google/android/material/shape/k;)F
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/shape/k;->b0()F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private b0()F
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/shape/k;->l0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/google/android/material/shape/k;->p:Landroid/graphics/Paint;

    .line 9
    invoke-virtual {v0}, Landroid/graphics/Paint;->getStrokeWidth()F

    .line 12
    move-result v0

    .line 13
    const/high16 v1, 0x40000000    # 2.0f

    .line 15
    div-float/2addr v0, v1

    .line 16
    return v0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return v0
.end method

.method static synthetic c(Lcom/google/android/material/shape/k;)Ljava/util/BitSet;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/shape/k;->e:Ljava/util/BitSet;

    .line 3
    return-object p0
.end method

.method static synthetic d(Lcom/google/android/material/shape/k;)[Lcom/google/android/material/shape/t$j;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/shape/k;->c:[Lcom/google/android/material/shape/t$j;

    .line 3
    return-object p0
.end method

.method static synthetic e(Lcom/google/android/material/shape/k;)[Lcom/google/android/material/shape/t$j;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/shape/k;->d:[Lcom/google/android/material/shape/t$j;

    .line 3
    return-object p0
.end method

.method private e1()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/shape/k;->j0()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 7
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->s0()Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0

    .line 16
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 17
    return v0
.end method

.method private f1([I)Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget-object v0, v0, Lcom/google/android/material/shape/k$d;->d:Landroid/content/res/ColorStateList;

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 8
    iget-object v0, p0, Lcom/google/android/material/shape/k;->o:Landroid/graphics/Paint;

    .line 10
    invoke-virtual {v0}, Landroid/graphics/Paint;->getColor()I

    .line 13
    move-result v0

    .line 14
    iget-object v2, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 16
    iget-object v2, v2, Lcom/google/android/material/shape/k$d;->d:Landroid/content/res/ColorStateList;

    .line 18
    invoke-virtual {v2, p1, v0}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 21
    move-result v2

    .line 22
    if-eq v0, v2, :cond_0

    .line 24
    iget-object v0, p0, Lcom/google/android/material/shape/k;->o:Landroid/graphics/Paint;

    .line 26
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 29
    move v0, v1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    :goto_0
    iget-object v2, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 34
    iget-object v2, v2, Lcom/google/android/material/shape/k$d;->e:Landroid/content/res/ColorStateList;

    .line 36
    if-eqz v2, :cond_1

    .line 38
    iget-object v2, p0, Lcom/google/android/material/shape/k;->p:Landroid/graphics/Paint;

    .line 40
    invoke-virtual {v2}, Landroid/graphics/Paint;->getColor()I

    .line 43
    move-result v2

    .line 44
    iget-object v3, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 46
    iget-object v3, v3, Lcom/google/android/material/shape/k$d;->e:Landroid/content/res/ColorStateList;

    .line 48
    invoke-virtual {v3, p1, v2}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 51
    move-result p1

    .line 52
    if-eq v2, p1, :cond_1

    .line 54
    iget-object v0, p0, Lcom/google/android/material/shape/k;->p:Landroid/graphics/Paint;

    .line 56
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 59
    return v1

    .line 60
    :cond_1
    return v0
.end method

.method static synthetic g(Lcom/google/android/material/shape/k;)[F
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/shape/k;->C:[F

    .line 3
    return-object p0
.end method

.method private g1([I)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/shape/k;->h1([IZ)V

    .line 5
    return-void
.end method

.method static synthetic h(Lcom/google/android/material/shape/k;)Lcom/google/android/material/shape/k$e;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/shape/k;->E:Lcom/google/android/material/shape/k$e;

    .line 3
    return-object p0
.end method

.method private h1([IZ)V
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->E()Landroid/graphics/RectF;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 7
    iget-object v1, v1, Lcom/google/android/material/shape/k$d;->a:Lcom/google/android/material/shape/q;

    .line 9
    invoke-interface {v1}, Lcom/google/android/material/shape/q;->f()Z

    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_8

    .line 15
    invoke-virtual {v0}, Landroid/graphics/RectF;->isEmpty()Z

    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 21
    goto :goto_3

    .line 22
    :cond_0
    iget-object v1, p0, Lcom/google/android/material/shape/k;->A:Landroidx/dynamicanimation/animation/o;

    .line 24
    const/4 v2, 0x1

    .line 25
    const/4 v3, 0x0

    .line 26
    if-nez v1, :cond_1

    .line 28
    move v1, v2

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    move v1, v3

    .line 31
    :goto_0
    or-int/2addr p2, v1

    .line 32
    iget-object v1, p0, Lcom/google/android/material/shape/k;->C:[F

    .line 34
    const/4 v4, 0x4

    .line 35
    if-nez v1, :cond_2

    .line 37
    new-array v1, v4, [F

    .line 39
    iput-object v1, p0, Lcom/google/android/material/shape/k;->C:[F

    .line 41
    :cond_2
    iget-object v1, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 43
    iget-object v1, v1, Lcom/google/android/material/shape/k$d;->a:Lcom/google/android/material/shape/q;

    .line 45
    invoke-interface {v1, p1}, Lcom/google/android/material/shape/q;->b([I)Lcom/google/android/material/shape/r;

    .line 48
    move-result-object p1

    .line 49
    iget-object v1, p0, Lcom/google/android/material/shape/k;->C:[F

    .line 51
    invoke-static {v1}, Lp5/a;->a([F)Z

    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_3

    .line 57
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->E()Landroid/graphics/RectF;

    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {p1, v1}, Lcom/google/android/material/shape/r;->E(Landroid/graphics/RectF;)Z

    .line 64
    move-result v1

    .line 65
    if-eqz v1, :cond_3

    .line 67
    move v1, v2

    .line 68
    goto :goto_1

    .line 69
    :cond_3
    move v1, v3

    .line 70
    :goto_1
    iput-boolean v1, p0, Lcom/google/android/material/shape/k;->y:Z

    .line 72
    if-nez v1, :cond_4

    .line 74
    iput-boolean v2, p0, Lcom/google/android/material/shape/k;->f:Z

    .line 76
    iput-boolean v2, p0, Lcom/google/android/material/shape/k;->g:Z

    .line 78
    :cond_4
    :goto_2
    if-ge v3, v4, :cond_7

    .line 80
    iget-object v1, p0, Lcom/google/android/material/shape/k;->s:Lcom/google/android/material/shape/s;

    .line 82
    invoke-virtual {v1, v3, p1}, Lcom/google/android/material/shape/s;->h(ILcom/google/android/material/shape/r;)Lcom/google/android/material/shape/e;

    .line 85
    move-result-object v1

    .line 86
    invoke-interface {v1, v0}, Lcom/google/android/material/shape/e;->a(Landroid/graphics/RectF;)F

    .line 89
    move-result v1

    .line 90
    if-eqz p2, :cond_5

    .line 92
    iget-object v2, p0, Lcom/google/android/material/shape/k;->C:[F

    .line 94
    aput v1, v2, v3

    .line 96
    :cond_5
    iget-object v2, p0, Lcom/google/android/material/shape/k;->B:[Landroidx/dynamicanimation/animation/n;

    .line 98
    aget-object v2, v2, v3

    .line 100
    if-eqz v2, :cond_6

    .line 102
    invoke-virtual {v2, v1}, Landroidx/dynamicanimation/animation/n;->C(F)V

    .line 105
    if-eqz p2, :cond_6

    .line 107
    iget-object v1, p0, Lcom/google/android/material/shape/k;->B:[Landroidx/dynamicanimation/animation/n;

    .line 109
    aget-object v1, v1, v3

    .line 111
    invoke-virtual {v1}, Landroidx/dynamicanimation/animation/n;->H()V

    .line 114
    :cond_6
    add-int/lit8 v3, v3, 0x1

    .line 116
    goto :goto_2

    .line 117
    :cond_7
    if-eqz p2, :cond_8

    .line 119
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->invalidateSelf()V

    .line 122
    :cond_8
    :goto_3
    return-void
.end method

.method static synthetic i(Lcom/google/android/material/shape/k;Z)Z
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/shape/k;->f:Z

    .line 3
    return p1
.end method

.method private i1()V
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->f()Lcom/google/android/material/shape/r;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/google/android/material/shape/k;->a:Lcom/google/android/material/shape/r$c;

    .line 7
    invoke-virtual {v0, v1}, Lcom/google/android/material/shape/r;->G(Lcom/google/android/material/shape/r$c;)Lcom/google/android/material/shape/r;

    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/google/android/material/shape/k;->z:Lcom/google/android/material/shape/r;

    .line 13
    iget-object v0, p0, Lcom/google/android/material/shape/k;->C:[F

    .line 15
    if-nez v0, :cond_0

    .line 17
    const/4 v0, 0x0

    .line 18
    iput-object v0, p0, Lcom/google/android/material/shape/k;->D:[F

    .line 20
    return-void

    .line 21
    :cond_0
    iget-object v1, p0, Lcom/google/android/material/shape/k;->D:[F

    .line 23
    if-nez v1, :cond_1

    .line 25
    array-length v0, v0

    .line 26
    new-array v0, v0, [F

    .line 28
    iput-object v0, p0, Lcom/google/android/material/shape/k;->D:[F

    .line 30
    :cond_1
    invoke-direct {p0}, Lcom/google/android/material/shape/k;->b0()F

    .line 33
    move-result v0

    .line 34
    const/4 v1, 0x0

    .line 35
    :goto_0
    iget-object v2, p0, Lcom/google/android/material/shape/k;->C:[F

    .line 37
    array-length v3, v2

    .line 38
    if-ge v1, v3, :cond_2

    .line 40
    iget-object v3, p0, Lcom/google/android/material/shape/k;->D:[F

    .line 42
    aget v2, v2, v1

    .line 44
    sub-float/2addr v2, v0

    .line 45
    const/4 v4, 0x0

    .line 46
    invoke-static {v4, v2}, Ljava/lang/Math;->max(FF)F

    .line 49
    move-result v2

    .line 50
    aput v2, v3, v1

    .line 52
    add-int/lit8 v1, v1, 0x1

    .line 54
    goto :goto_0

    .line 55
    :cond_2
    return-void
.end method

.method static synthetic j(Lcom/google/android/material/shape/k;Z)Z
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/shape/k;->g:Z

    .line 3
    return p1
.end method

.method private j0()Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget v1, v0, Lcom/google/android/material/shape/k$d;->q:I

    .line 5
    const/4 v2, 0x1

    .line 6
    if-eq v1, v2, :cond_1

    .line 8
    iget v0, v0, Lcom/google/android/material/shape/k$d;->r:I

    .line 10
    if-lez v0, :cond_1

    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq v1, v0, :cond_0

    .line 15
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->x0()Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 21
    :cond_0
    return v2

    .line 22
    :cond_1
    const/4 v0, 0x0

    .line 23
    return v0
.end method

.method private j1()Z
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->t:Landroid/graphics/PorterDuffColorFilter;

    .line 3
    iget-object v1, p0, Lcom/google/android/material/shape/k;->u:Landroid/graphics/PorterDuffColorFilter;

    .line 5
    iget-object v2, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 7
    iget-object v3, v2, Lcom/google/android/material/shape/k$d;->g:Landroid/content/res/ColorStateList;

    .line 9
    iget-object v2, v2, Lcom/google/android/material/shape/k$d;->h:Landroid/graphics/PorterDuff$Mode;

    .line 11
    iget-object v4, p0, Lcom/google/android/material/shape/k;->o:Landroid/graphics/Paint;

    .line 13
    const/4 v5, 0x1

    .line 14
    invoke-direct {p0, v3, v2, v4, v5}, Lcom/google/android/material/shape/k;->s(Landroid/content/res/ColorStateList;Landroid/graphics/PorterDuff$Mode;Landroid/graphics/Paint;Z)Landroid/graphics/PorterDuffColorFilter;

    .line 17
    move-result-object v2

    .line 18
    iput-object v2, p0, Lcom/google/android/material/shape/k;->t:Landroid/graphics/PorterDuffColorFilter;

    .line 20
    iget-object v2, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 22
    iget-object v3, v2, Lcom/google/android/material/shape/k$d;->f:Landroid/content/res/ColorStateList;

    .line 24
    iget-object v2, v2, Lcom/google/android/material/shape/k$d;->h:Landroid/graphics/PorterDuff$Mode;

    .line 26
    iget-object v4, p0, Lcom/google/android/material/shape/k;->p:Landroid/graphics/Paint;

    .line 28
    const/4 v6, 0x0

    .line 29
    invoke-direct {p0, v3, v2, v4, v6}, Lcom/google/android/material/shape/k;->s(Landroid/content/res/ColorStateList;Landroid/graphics/PorterDuff$Mode;Landroid/graphics/Paint;Z)Landroid/graphics/PorterDuffColorFilter;

    .line 32
    move-result-object v2

    .line 33
    iput-object v2, p0, Lcom/google/android/material/shape/k;->u:Landroid/graphics/PorterDuffColorFilter;

    .line 35
    iget-object v2, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 37
    iget-boolean v3, v2, Lcom/google/android/material/shape/k$d;->u:Z

    .line 39
    if-eqz v3, :cond_0

    .line 41
    iget-object v3, p0, Lcom/google/android/material/shape/k;->q:Lcom/google/android/material/shadow/b;

    .line 43
    iget-object v2, v2, Lcom/google/android/material/shape/k$d;->g:Landroid/content/res/ColorStateList;

    .line 45
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 48
    move-result-object v4

    .line 49
    invoke-virtual {v2, v4, v6}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 52
    move-result v2

    .line 53
    invoke-virtual {v3, v2}, Lcom/google/android/material/shadow/b;->e(I)V

    .line 56
    :cond_0
    iget-object v2, p0, Lcom/google/android/material/shape/k;->t:Landroid/graphics/PorterDuffColorFilter;

    .line 58
    invoke-static {v0, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 61
    move-result v0

    .line 62
    if-eqz v0, :cond_2

    .line 64
    iget-object v0, p0, Lcom/google/android/material/shape/k;->u:Landroid/graphics/PorterDuffColorFilter;

    .line 66
    invoke-static {v1, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 69
    move-result v0

    .line 70
    if-nez v0, :cond_1

    .line 72
    goto :goto_0

    .line 73
    :cond_1
    return v6

    .line 74
    :cond_2
    :goto_0
    return v5
.end method

.method private k(Landroid/graphics/Paint;Z)Landroid/graphics/PorterDuffColorFilter;
    .locals 1
    .param p1    # Landroid/graphics/Paint;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    invoke-virtual {p1}, Landroid/graphics/Paint;->getColor()I

    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1}, Lcom/google/android/material/shape/k;->t(I)I

    .line 10
    move-result p2

    .line 11
    iput p2, p0, Lcom/google/android/material/shape/k;->v:I

    .line 13
    if-eq p2, p1, :cond_0

    .line 15
    new-instance p1, Landroid/graphics/PorterDuffColorFilter;

    .line 17
    sget-object v0, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 19
    invoke-direct {p1, p2, v0}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 22
    return-object p1

    .line 23
    :cond_0
    const/4 p1, 0x0

    .line 24
    return-object p1
.end method

.method private k0()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget-object v0, v0, Lcom/google/android/material/shape/k$d;->v:Landroid/graphics/Paint$Style;

    .line 5
    sget-object v1, Landroid/graphics/Paint$Style;->FILL_AND_STROKE:Landroid/graphics/Paint$Style;

    .line 7
    if-eq v0, v1, :cond_1

    .line 9
    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 11
    if-ne v0, v1, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0

    .line 16
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 17
    return v0
.end method

.method private k1()V
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->i0()F

    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 7
    const/high16 v2, 0x3f400000    # 0.75f

    .line 9
    mul-float/2addr v2, v0

    .line 10
    float-to-double v2, v2

    .line 11
    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    .line 14
    move-result-wide v2

    .line 15
    double-to-int v2, v2

    .line 16
    iput v2, v1, Lcom/google/android/material/shape/k$d;->r:I

    .line 18
    iget-object v1, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 20
    const/high16 v2, 0x3e800000    # 0.25f

    .line 22
    mul-float/2addr v0, v2

    .line 23
    float-to-double v2, v0

    .line 24
    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    .line 27
    move-result-wide v2

    .line 28
    double-to-int v0, v2

    .line 29
    iput v0, v1, Lcom/google/android/material/shape/k$d;->s:I

    .line 31
    invoke-direct {p0}, Lcom/google/android/material/shape/k;->j1()Z

    .line 34
    invoke-direct {p0}, Lcom/google/android/material/shape/k;->e1()Z

    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_0

    .line 40
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->invalidateSelf()V

    .line 43
    return-void

    .line 44
    :cond_0
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 47
    return-void
.end method

.method private l(Landroid/graphics/RectF;Landroid/graphics/Path;)V
    .locals 4
    .param p1    # Landroid/graphics/RectF;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/Path;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/shape/k;->m(Landroid/graphics/RectF;Landroid/graphics/Path;)V

    .line 4
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 6
    iget v0, v0, Lcom/google/android/material/shape/k$d;->j:F

    .line 8
    const/high16 v1, 0x3f800000    # 1.0f

    .line 10
    cmpl-float v0, v0, v1

    .line 12
    if-eqz v0, :cond_0

    .line 14
    iget-object v0, p0, Lcom/google/android/material/shape/k;->h:Landroid/graphics/Matrix;

    .line 16
    invoke-virtual {v0}, Landroid/graphics/Matrix;->reset()V

    .line 19
    iget-object v0, p0, Lcom/google/android/material/shape/k;->h:Landroid/graphics/Matrix;

    .line 21
    iget-object v1, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 23
    iget v1, v1, Lcom/google/android/material/shape/k$d;->j:F

    .line 25
    invoke-virtual {p1}, Landroid/graphics/RectF;->width()F

    .line 28
    move-result v2

    .line 29
    const/high16 v3, 0x40000000    # 2.0f

    .line 31
    div-float/2addr v2, v3

    .line 32
    invoke-virtual {p1}, Landroid/graphics/RectF;->height()F

    .line 35
    move-result p1

    .line 36
    div-float/2addr p1, v3

    .line 37
    invoke-virtual {v0, v1, v1, v2, p1}, Landroid/graphics/Matrix;->setScale(FFFF)V

    .line 40
    iget-object p1, p0, Lcom/google/android/material/shape/k;->h:Landroid/graphics/Matrix;

    .line 42
    invoke-virtual {p2, p1}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    .line 45
    :cond_0
    iget-object p1, p0, Lcom/google/android/material/shape/k;->w:Landroid/graphics/RectF;

    .line 47
    const/4 v0, 0x1

    .line 48
    invoke-virtual {p2, p1, v0}, Landroid/graphics/Path;->computeBounds(Landroid/graphics/RectF;Z)V

    .line 51
    return-void
.end method

.method private l0()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget-object v0, v0, Lcom/google/android/material/shape/k$d;->v:Landroid/graphics/Paint$Style;

    .line 5
    sget-object v1, Landroid/graphics/Paint$Style;->FILL_AND_STROKE:Landroid/graphics/Paint$Style;

    .line 7
    if-eq v0, v1, :cond_0

    .line 9
    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 11
    if-ne v0, v1, :cond_1

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/shape/k;->p:Landroid/graphics/Paint;

    .line 15
    invoke-virtual {v0}, Landroid/graphics/Paint;->getStrokeWidth()F

    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x0

    .line 20
    cmpl-float v0, v0, v1

    .line 22
    if-lez v0, :cond_1

    .line 24
    const/4 v0, 0x1

    .line 25
    return v0

    .line 26
    :cond_1
    const/4 v0, 0x0

    .line 27
    return v0
.end method

.method private n0()V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 4
    return-void
.end method

.method private o0()Z
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->B:[Landroidx/dynamicanimation/animation/n;

    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    :goto_0
    if-ge v3, v1, :cond_1

    .line 8
    aget-object v4, v0, v3

    .line 10
    if-eqz v4, :cond_0

    .line 12
    invoke-virtual {v4}, Landroidx/dynamicanimation/animation/h;->m()Z

    .line 15
    move-result v4

    .line 16
    if-eqz v4, :cond_0

    .line 18
    const/4 v0, 0x1

    .line 19
    return v0

    .line 20
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    return v2
.end method

.method private p(Landroid/graphics/RectF;Lcom/google/android/material/shape/r;[F)F
    .locals 0
    .param p1    # Landroid/graphics/RectF;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Lcom/google/android/material/shape/r;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # [F
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-nez p3, :cond_0

    .line 3
    invoke-virtual {p2, p1}, Lcom/google/android/material/shape/r;->E(Landroid/graphics/RectF;)Z

    .line 6
    move-result p3

    .line 7
    if-eqz p3, :cond_1

    .line 9
    invoke-virtual {p2}, Lcom/google/android/material/shape/r;->A()Lcom/google/android/material/shape/e;

    .line 12
    move-result-object p2

    .line 13
    invoke-interface {p2, p1}, Lcom/google/android/material/shape/e;->a(Landroid/graphics/RectF;)F

    .line 16
    move-result p1

    .line 17
    return p1

    .line 18
    :cond_0
    iget-boolean p1, p0, Lcom/google/android/material/shape/k;->y:Z

    .line 20
    if-eqz p1, :cond_1

    .line 22
    const/4 p1, 0x0

    .line 23
    aget p1, p3, p1

    .line 25
    return p1

    .line 26
    :cond_1
    const/high16 p1, -0x40800000    # -1.0f

    .line 28
    return p1
.end method

.method private q()V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->s:Lcom/google/android/material/shape/s;

    .line 3
    iget-object v1, p0, Lcom/google/android/material/shape/k;->z:Lcom/google/android/material/shape/r;

    .line 5
    iget-object v2, p0, Lcom/google/android/material/shape/k;->D:[F

    .line 7
    iget-object v3, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 9
    iget v3, v3, Lcom/google/android/material/shape/k$d;->k:F

    .line 11
    invoke-direct {p0}, Lcom/google/android/material/shape/k;->F()Landroid/graphics/RectF;

    .line 14
    move-result-object v4

    .line 15
    const/4 v5, 0x0

    .line 16
    iget-object v6, p0, Lcom/google/android/material/shape/k;->j:Landroid/graphics/Path;

    .line 18
    invoke-virtual/range {v0 .. v6}, Lcom/google/android/material/shape/s;->f(Lcom/google/android/material/shape/r;[FFLandroid/graphics/RectF;Lcom/google/android/material/shape/s$b;Landroid/graphics/Path;)V

    .line 21
    return-void
.end method

.method private r(Landroid/content/res/ColorStateList;Landroid/graphics/PorterDuff$Mode;Z)Landroid/graphics/PorterDuffColorFilter;
    .locals 2
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/PorterDuff$Mode;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p1, v0, v1}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 9
    move-result p1

    .line 10
    if-eqz p3, :cond_0

    .line 12
    invoke-virtual {p0, p1}, Lcom/google/android/material/shape/k;->t(I)I

    .line 15
    move-result p1

    .line 16
    :cond_0
    iput p1, p0, Lcom/google/android/material/shape/k;->v:I

    .line 18
    new-instance p3, Landroid/graphics/PorterDuffColorFilter;

    .line 20
    invoke-direct {p3, p1, p2}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 23
    return-object p3
.end method

.method private s(Landroid/content/res/ColorStateList;Landroid/graphics/PorterDuff$Mode;Landroid/graphics/Paint;Z)Landroid/graphics/PorterDuffColorFilter;
    .locals 0
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/PorterDuff$Mode;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Landroid/graphics/Paint;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    if-nez p2, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2, p4}, Lcom/google/android/material/shape/k;->r(Landroid/content/res/ColorStateList;Landroid/graphics/PorterDuff$Mode;Z)Landroid/graphics/PorterDuffColorFilter;

    .line 9
    move-result-object p1

    .line 10
    return-object p1

    .line 11
    :cond_1
    :goto_0
    invoke-direct {p0, p3, p4}, Lcom/google/android/material/shape/k;->k(Landroid/graphics/Paint;Z)Landroid/graphics/PorterDuffColorFilter;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public static u(Landroid/content/Context;)Lcom/google/android/material/shape/k;
    .locals 2
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p0, v1, v0}, Lcom/google/android/material/shape/k;->w(Landroid/content/Context;FLandroid/content/res/ColorStateList;)Lcom/google/android/material/shape/k;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private u0(Landroid/graphics/Canvas;)V
    .locals 7
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/shape/k;->j0()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 11
    invoke-direct {p0, p1}, Lcom/google/android/material/shape/k;->w0(Landroid/graphics/Canvas;)V

    .line 14
    iget-boolean v0, p0, Lcom/google/android/material/shape/k;->x:Z

    .line 16
    if-nez v0, :cond_1

    .line 18
    invoke-direct {p0, p1}, Lcom/google/android/material/shape/k;->x(Landroid/graphics/Canvas;)V

    .line 21
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 24
    return-void

    .line 25
    :cond_1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, Lcom/google/android/material/shape/k;->w:Landroid/graphics/RectF;

    .line 31
    invoke-virtual {v1}, Landroid/graphics/RectF;->width()F

    .line 34
    move-result v1

    .line 35
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 38
    move-result v2

    .line 39
    int-to-float v2, v2

    .line 40
    sub-float/2addr v1, v2

    .line 41
    float-to-int v1, v1

    .line 42
    iget-object v2, p0, Lcom/google/android/material/shape/k;->w:Landroid/graphics/RectF;

    .line 44
    invoke-virtual {v2}, Landroid/graphics/RectF;->height()F

    .line 47
    move-result v2

    .line 48
    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    .line 51
    move-result v3

    .line 52
    int-to-float v3, v3

    .line 53
    sub-float/2addr v2, v3

    .line 54
    float-to-int v2, v2

    .line 55
    if-ltz v1, :cond_2

    .line 57
    if-ltz v2, :cond_2

    .line 59
    iget-object v3, p0, Lcom/google/android/material/shape/k;->w:Landroid/graphics/RectF;

    .line 61
    invoke-virtual {v3}, Landroid/graphics/RectF;->width()F

    .line 64
    move-result v3

    .line 65
    float-to-int v3, v3

    .line 66
    iget-object v4, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 68
    iget v4, v4, Lcom/google/android/material/shape/k$d;->r:I

    .line 70
    const/4 v5, 0x2

    .line 71
    invoke-static {v4, v5, v3, v1}, Landroidx/compose/runtime/composer/gapbuffer/b;->a(IIII)I

    .line 74
    move-result v3

    .line 75
    iget-object v4, p0, Lcom/google/android/material/shape/k;->w:Landroid/graphics/RectF;

    .line 77
    invoke-virtual {v4}, Landroid/graphics/RectF;->height()F

    .line 80
    move-result v4

    .line 81
    float-to-int v4, v4

    .line 82
    iget-object v6, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 84
    iget v6, v6, Lcom/google/android/material/shape/k$d;->r:I

    .line 86
    invoke-static {v6, v5, v4, v2}, Landroidx/compose/runtime/composer/gapbuffer/b;->a(IIII)I

    .line 89
    move-result v4

    .line 90
    sget-object v5, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 92
    invoke-static {v3, v4, v5}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 95
    move-result-object v3

    .line 96
    new-instance v4, Landroid/graphics/Canvas;

    .line 98
    invoke-direct {v4, v3}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 101
    iget v5, v0, Landroid/graphics/Rect;->left:I

    .line 103
    iget-object v6, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 105
    iget v6, v6, Lcom/google/android/material/shape/k$d;->r:I

    .line 107
    sub-int/2addr v5, v6

    .line 108
    sub-int/2addr v5, v1

    .line 109
    int-to-float v1, v5

    .line 110
    iget v0, v0, Landroid/graphics/Rect;->top:I

    .line 112
    sub-int/2addr v0, v6

    .line 113
    sub-int/2addr v0, v2

    .line 114
    int-to-float v0, v0

    .line 115
    neg-float v2, v1

    .line 116
    neg-float v5, v0

    .line 117
    invoke-virtual {v4, v2, v5}, Landroid/graphics/Canvas;->translate(FF)V

    .line 120
    invoke-direct {p0, v4}, Lcom/google/android/material/shape/k;->x(Landroid/graphics/Canvas;)V

    .line 123
    const/4 v2, 0x0

    .line 124
    invoke-virtual {p1, v3, v1, v0, v2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 127
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->recycle()V

    .line 130
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 133
    return-void

    .line 134
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 136
    const-string v0, "Invalid shadow bounds. Check that the treatments result in a valid path. extra width: "

    .line 138
    const-string v3, " extra height: "

    .line 140
    const-string v4, " path bounds: "

    .line 142
    invoke-static {v0, v1, v3, v2, v4}, Landroidx/camera/camera2/internal/i1;->a(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    move-result-object v0

    .line 146
    iget-object v1, p0, Lcom/google/android/material/shape/k;->w:Landroid/graphics/RectF;

    .line 148
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 151
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 154
    move-result-object v0

    .line 155
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 158
    throw p1
.end method

.method public static v(Landroid/content/Context;F)Lcom/google/android/material/shape/k;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, p1, v0}, Lcom/google/android/material/shape/k;->w(Landroid/content/Context;FLandroid/content/res/ColorStateList;)Lcom/google/android/material/shape/k;

    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method private static v0(II)I
    .locals 1

    .prologue
    .line 1
    ushr-int/lit8 v0, p1, 0x7

    .line 3
    add-int/2addr p1, v0

    .line 4
    mul-int/2addr p1, p0

    .line 5
    ushr-int/lit8 p0, p1, 0x8

    .line 7
    return p0
.end method

.method public static w(Landroid/content/Context;FLandroid/content/res/ColorStateList;)Lcom/google/android/material/shape/k;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/content/res/ColorStateList;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    if-nez p2, :cond_0

    .line 3
    sget p2, Lk5/a$c;->s2:I

    .line 5
    const-class v0, Lcom/google/android/material/shape/k;

    .line 7
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 10
    move-result-object v0

    .line 11
    invoke-static {p0, p2, v0}, Lcom/google/android/material/color/u;->c(Landroid/content/Context;ILjava/lang/String;)I

    .line 14
    move-result p2

    .line 15
    invoke-static {p2}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 18
    move-result-object p2

    .line 19
    :cond_0
    new-instance v0, Lcom/google/android/material/shape/k;

    .line 21
    invoke-direct {v0}, Lcom/google/android/material/shape/k;-><init>()V

    .line 24
    invoke-virtual {v0, p0}, Lcom/google/android/material/shape/k;->m0(Landroid/content/Context;)V

    .line 27
    invoke-virtual {v0, p2}, Lcom/google/android/material/shape/k;->D0(Landroid/content/res/ColorStateList;)V

    .line 30
    invoke-virtual {v0, p1}, Lcom/google/android/material/shape/k;->C0(F)V

    .line 33
    return-object v0
.end method

.method private w0(Landroid/graphics/Canvas;)V
    .locals 2
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->U()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->V()I

    .line 8
    move-result v1

    .line 9
    int-to-float v0, v0

    .line 10
    int-to-float v1, v1

    .line 11
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->translate(FF)V

    .line 14
    return-void
.end method

.method private x(Landroid/graphics/Canvas;)V
    .locals 4
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->e:Ljava/util/BitSet;

    .line 3
    invoke-virtual {v0}, Ljava/util/BitSet;->cardinality()I

    .line 6
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 8
    iget v0, v0, Lcom/google/android/material/shape/k$d;->s:I

    .line 10
    if-eqz v0, :cond_0

    .line 12
    iget-object v0, p0, Lcom/google/android/material/shape/k;->i:Landroid/graphics/Path;

    .line 14
    iget-object v1, p0, Lcom/google/android/material/shape/k;->q:Lcom/google/android/material/shadow/b;

    .line 16
    invoke-virtual {v1}, Lcom/google/android/material/shadow/b;->d()Landroid/graphics/Paint;

    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    :goto_0
    const/4 v1, 0x4

    .line 25
    if-ge v0, v1, :cond_1

    .line 27
    iget-object v1, p0, Lcom/google/android/material/shape/k;->c:[Lcom/google/android/material/shape/t$j;

    .line 29
    aget-object v1, v1, v0

    .line 31
    iget-object v2, p0, Lcom/google/android/material/shape/k;->q:Lcom/google/android/material/shadow/b;

    .line 33
    iget-object v3, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 35
    iget v3, v3, Lcom/google/android/material/shape/k$d;->r:I

    .line 37
    invoke-virtual {v1, v2, v3, p1}, Lcom/google/android/material/shape/t$j;->b(Lcom/google/android/material/shadow/b;ILandroid/graphics/Canvas;)V

    .line 40
    iget-object v1, p0, Lcom/google/android/material/shape/k;->d:[Lcom/google/android/material/shape/t$j;

    .line 42
    aget-object v1, v1, v0

    .line 44
    iget-object v2, p0, Lcom/google/android/material/shape/k;->q:Lcom/google/android/material/shadow/b;

    .line 46
    iget-object v3, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 48
    iget v3, v3, Lcom/google/android/material/shape/k$d;->r:I

    .line 50
    invoke-virtual {v1, v2, v3, p1}, Lcom/google/android/material/shape/t$j;->b(Lcom/google/android/material/shadow/b;ILandroid/graphics/Canvas;)V

    .line 53
    add-int/lit8 v0, v0, 0x1

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    iget-boolean v0, p0, Lcom/google/android/material/shape/k;->x:Z

    .line 58
    if-eqz v0, :cond_2

    .line 60
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->U()I

    .line 63
    move-result v0

    .line 64
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->V()I

    .line 67
    move-result v1

    .line 68
    neg-int v2, v0

    .line 69
    int-to-float v2, v2

    .line 70
    neg-int v3, v1

    .line 71
    int-to-float v3, v3

    .line 72
    invoke-virtual {p1, v2, v3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 75
    iget-object v2, p0, Lcom/google/android/material/shape/k;->i:Landroid/graphics/Path;

    .line 77
    sget-object v3, Lcom/google/android/material/shape/k;->X:Landroid/graphics/Paint;

    .line 79
    invoke-virtual {p1, v2, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 82
    int-to-float v0, v0

    .line 83
    int-to-float v1, v1

    .line 84
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->translate(FF)V

    .line 87
    :cond_2
    return-void
.end method

.method private y(Landroid/graphics/Canvas;)V
    .locals 7
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v2, p0, Lcom/google/android/material/shape/k;->o:Landroid/graphics/Paint;

    .line 3
    iget-object v3, p0, Lcom/google/android/material/shape/k;->i:Landroid/graphics/Path;

    .line 5
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 7
    iget-object v0, v0, Lcom/google/android/material/shape/k$d;->a:Lcom/google/android/material/shape/q;

    .line 9
    invoke-interface {v0}, Lcom/google/android/material/shape/q;->d()Lcom/google/android/material/shape/r;

    .line 12
    move-result-object v4

    .line 13
    iget-object v5, p0, Lcom/google/android/material/shape/k;->C:[F

    .line 15
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->E()Landroid/graphics/RectF;

    .line 18
    move-result-object v6

    .line 19
    move-object v0, p0

    .line 20
    move-object v1, p1

    .line 21
    invoke-direct/range {v0 .. v6}, Lcom/google/android/material/shape/k;->A(Landroid/graphics/Canvas;Landroid/graphics/Paint;Landroid/graphics/Path;Lcom/google/android/material/shape/r;[FLandroid/graphics/RectF;)V

    .line 24
    return-void
.end method


# virtual methods
.method public A0(Landroidx/dynamicanimation/animation/o;)V
    .locals 4
    .param p1    # Landroidx/dynamicanimation/animation/o;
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
    iget-object v0, p0, Lcom/google/android/material/shape/k;->A:Landroidx/dynamicanimation/animation/o;

    .line 3
    if-eq v0, p1, :cond_2

    .line 5
    iput-object p1, p0, Lcom/google/android/material/shape/k;->A:Landroidx/dynamicanimation/animation/o;

    .line 7
    const/4 v0, 0x0

    .line 8
    :goto_0
    iget-object v1, p0, Lcom/google/android/material/shape/k;->B:[Landroidx/dynamicanimation/animation/n;

    .line 10
    array-length v2, v1

    .line 11
    if-ge v0, v2, :cond_1

    .line 13
    aget-object v2, v1, v0

    .line 15
    if-nez v2, :cond_0

    .line 17
    new-instance v2, Landroidx/dynamicanimation/animation/n;

    .line 19
    sget-object v3, Lcom/google/android/material/shape/k;->Y:[Lcom/google/android/material/shape/k$f;

    .line 21
    aget-object v3, v3, v0

    .line 23
    invoke-direct {v2, p0, v3}, Landroidx/dynamicanimation/animation/n;-><init>(Ljava/lang/Object;Landroidx/dynamicanimation/animation/j;)V

    .line 26
    aput-object v2, v1, v0

    .line 28
    :cond_0
    iget-object v1, p0, Lcom/google/android/material/shape/k;->B:[Landroidx/dynamicanimation/animation/n;

    .line 30
    aget-object v1, v1, v0

    .line 32
    new-instance v2, Landroidx/dynamicanimation/animation/o;

    .line 34
    invoke-direct {v2}, Landroidx/dynamicanimation/animation/o;-><init>()V

    .line 37
    invoke-virtual {p1}, Landroidx/dynamicanimation/animation/o;->c()F

    .line 40
    move-result v3

    .line 41
    invoke-virtual {v2, v3}, Landroidx/dynamicanimation/animation/o;->g(F)Landroidx/dynamicanimation/animation/o;

    .line 44
    invoke-virtual {p1}, Landroidx/dynamicanimation/animation/o;->e()F

    .line 47
    move-result v3

    .line 48
    invoke-virtual {v2, v3}, Landroidx/dynamicanimation/animation/o;->i(F)Landroidx/dynamicanimation/animation/o;

    .line 51
    invoke-virtual {v1, v2}, Landroidx/dynamicanimation/animation/n;->G(Landroidx/dynamicanimation/animation/o;)Landroidx/dynamicanimation/animation/n;

    .line 54
    add-int/lit8 v0, v0, 0x1

    .line 56
    goto :goto_0

    .line 57
    :cond_1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 60
    move-result-object p1

    .line 61
    const/4 v0, 0x1

    .line 62
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/shape/k;->h1([IZ)V

    .line 65
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->invalidateSelf()V

    .line 68
    :cond_2
    return-void
.end method

.method protected B(Landroid/graphics/Canvas;)V
    .locals 7
    .param p1    # Landroid/graphics/Canvas;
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
    iget-object v2, p0, Lcom/google/android/material/shape/k;->p:Landroid/graphics/Paint;

    .line 3
    iget-object v3, p0, Lcom/google/android/material/shape/k;->j:Landroid/graphics/Path;

    .line 5
    iget-object v4, p0, Lcom/google/android/material/shape/k;->z:Lcom/google/android/material/shape/r;

    .line 7
    iget-object v5, p0, Lcom/google/android/material/shape/k;->D:[F

    .line 9
    invoke-direct {p0}, Lcom/google/android/material/shape/k;->F()Landroid/graphics/RectF;

    .line 12
    move-result-object v6

    .line 13
    move-object v0, p0

    .line 14
    move-object v1, p1

    .line 15
    invoke-direct/range {v0 .. v6}, Lcom/google/android/material/shape/k;->A(Landroid/graphics/Canvas;Landroid/graphics/Paint;Landroid/graphics/Path;Lcom/google/android/material/shape/r;[FLandroid/graphics/RectF;)V

    .line 18
    return-void
.end method

.method public B0(Z)V
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->s:Lcom/google/android/material/shape/s;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/shape/s;->p(Z)V

    .line 6
    return-void
.end method

.method public C()F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->C:[F

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v1, 0x2

    .line 6
    aget v0, v0, v1

    .line 8
    return v0

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 11
    iget-object v0, v0, Lcom/google/android/material/shape/k$d;->a:Lcom/google/android/material/shape/q;

    .line 13
    invoke-interface {v0}, Lcom/google/android/material/shape/q;->d()Lcom/google/android/material/shape/r;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/google/android/material/shape/r;->s()Lcom/google/android/material/shape/e;

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->E()Landroid/graphics/RectF;

    .line 24
    move-result-object v1

    .line 25
    invoke-interface {v0, v1}, Lcom/google/android/material/shape/e;->a(Landroid/graphics/RectF;)F

    .line 28
    move-result v0

    .line 29
    return v0
.end method

.method public C0(F)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget v1, v0, Lcom/google/android/material/shape/k$d;->o:F

    .line 5
    cmpl-float v1, v1, p1

    .line 7
    if-eqz v1, :cond_0

    .line 9
    iput p1, v0, Lcom/google/android/material/shape/k$d;->o:F

    .line 11
    invoke-direct {p0}, Lcom/google/android/material/shape/k;->k1()V

    .line 14
    :cond_0
    return-void
.end method

.method public D()F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->C:[F

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v1, 0x1

    .line 6
    aget v0, v0, v1

    .line 8
    return v0

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 11
    iget-object v0, v0, Lcom/google/android/material/shape/k$d;->a:Lcom/google/android/material/shape/q;

    .line 13
    invoke-interface {v0}, Lcom/google/android/material/shape/q;->d()Lcom/google/android/material/shape/r;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/google/android/material/shape/r;->u()Lcom/google/android/material/shape/e;

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->E()Landroid/graphics/RectF;

    .line 24
    move-result-object v1

    .line 25
    invoke-interface {v0, v1}, Lcom/google/android/material/shape/e;->a(Landroid/graphics/RectF;)F

    .line 28
    move-result v0

    .line 29
    return v0
.end method

.method public D0(Landroid/content/res/ColorStateList;)V
    .locals 2
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget-object v1, v0, Lcom/google/android/material/shape/k$d;->d:Landroid/content/res/ColorStateList;

    .line 5
    if-eq v1, p1, :cond_0

    .line 7
    iput-object p1, v0, Lcom/google/android/material/shape/k$d;->d:Landroid/content/res/ColorStateList;

    .line 9
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0, p1}, Lcom/google/android/material/shape/k;->onStateChange([I)Z

    .line 16
    :cond_0
    return-void
.end method

.method protected E()Landroid/graphics/RectF;
    .locals 2
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->k:Landroid/graphics/RectF;

    .line 3
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    .line 10
    iget-object v0, p0, Lcom/google/android/material/shape/k;->k:Landroid/graphics/RectF;

    .line 12
    return-object v0
.end method

.method public E0(F)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget v1, v0, Lcom/google/android/material/shape/k$d;->k:F

    .line 5
    cmpl-float v1, v1, p1

    .line 7
    if-eqz v1, :cond_0

    .line 9
    iput p1, v0, Lcom/google/android/material/shape/k$d;->k:F

    .line 11
    const/4 p1, 0x1

    .line 12
    iput-boolean p1, p0, Lcom/google/android/material/shape/k;->f:Z

    .line 14
    iput-boolean p1, p0, Lcom/google/android/material/shape/k;->g:Z

    .line 16
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->invalidateSelf()V

    .line 19
    :cond_0
    return-void
.end method

.method public F0(Lcom/google/android/material/shape/k$e;)V
    .locals 0
    .param p1    # Lcom/google/android/material/shape/k$e;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/shape/k;->E:Lcom/google/android/material/shape/k$e;

    .line 3
    return-void
.end method

.method public G()F
    .locals 8
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->C:[F

    .line 3
    const/high16 v1, 0x40000000    # 2.0f

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    const/4 v4, 0x2

    .line 8
    const/4 v5, 0x3

    .line 9
    if-eqz v0, :cond_0

    .line 11
    aget v5, v0, v5

    .line 13
    aget v4, v0, v4

    .line 15
    add-float/2addr v5, v4

    .line 16
    aget v3, v0, v3

    .line 18
    sub-float/2addr v5, v3

    .line 19
    aget v0, v0, v2

    .line 21
    sub-float/2addr v5, v0

    .line 22
    div-float/2addr v5, v1

    .line 23
    return v5

    .line 24
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->E()Landroid/graphics/RectF;

    .line 27
    move-result-object v0

    .line 28
    iget-object v6, p0, Lcom/google/android/material/shape/k;->s:Lcom/google/android/material/shape/s;

    .line 30
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->f()Lcom/google/android/material/shape/r;

    .line 33
    move-result-object v7

    .line 34
    invoke-virtual {v6, v5, v7}, Lcom/google/android/material/shape/s;->h(ILcom/google/android/material/shape/r;)Lcom/google/android/material/shape/e;

    .line 37
    move-result-object v5

    .line 38
    invoke-interface {v5, v0}, Lcom/google/android/material/shape/e;->a(Landroid/graphics/RectF;)F

    .line 41
    move-result v5

    .line 42
    iget-object v6, p0, Lcom/google/android/material/shape/k;->s:Lcom/google/android/material/shape/s;

    .line 44
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->f()Lcom/google/android/material/shape/r;

    .line 47
    move-result-object v7

    .line 48
    invoke-virtual {v6, v4, v7}, Lcom/google/android/material/shape/s;->h(ILcom/google/android/material/shape/r;)Lcom/google/android/material/shape/e;

    .line 51
    move-result-object v4

    .line 52
    invoke-interface {v4, v0}, Lcom/google/android/material/shape/e;->a(Landroid/graphics/RectF;)F

    .line 55
    move-result v4

    .line 56
    add-float/2addr v4, v5

    .line 57
    iget-object v5, p0, Lcom/google/android/material/shape/k;->s:Lcom/google/android/material/shape/s;

    .line 59
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->f()Lcom/google/android/material/shape/r;

    .line 62
    move-result-object v6

    .line 63
    invoke-virtual {v5, v3, v6}, Lcom/google/android/material/shape/s;->h(ILcom/google/android/material/shape/r;)Lcom/google/android/material/shape/e;

    .line 66
    move-result-object v3

    .line 67
    invoke-interface {v3, v0}, Lcom/google/android/material/shape/e;->a(Landroid/graphics/RectF;)F

    .line 70
    move-result v3

    .line 71
    sub-float/2addr v4, v3

    .line 72
    iget-object v3, p0, Lcom/google/android/material/shape/k;->s:Lcom/google/android/material/shape/s;

    .line 74
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->f()Lcom/google/android/material/shape/r;

    .line 77
    move-result-object v5

    .line 78
    invoke-virtual {v3, v2, v5}, Lcom/google/android/material/shape/s;->h(ILcom/google/android/material/shape/r;)Lcom/google/android/material/shape/e;

    .line 81
    move-result-object v2

    .line 82
    invoke-interface {v2, v0}, Lcom/google/android/material/shape/e;->a(Landroid/graphics/RectF;)F

    .line 85
    move-result v0

    .line 86
    sub-float/2addr v4, v0

    .line 87
    div-float/2addr v4, v1

    .line 88
    return v4
.end method

.method public G0(IIII)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget-object v1, v0, Lcom/google/android/material/shape/k$d;->i:Landroid/graphics/Rect;

    .line 5
    if-nez v1, :cond_0

    .line 7
    new-instance v1, Landroid/graphics/Rect;

    .line 9
    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    .line 12
    iput-object v1, v0, Lcom/google/android/material/shape/k$d;->i:Landroid/graphics/Rect;

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 16
    iget-object v0, v0, Lcom/google/android/material/shape/k$d;->i:Landroid/graphics/Rect;

    .line 18
    invoke-virtual {v0, p1, p2, p3, p4}, Landroid/graphics/Rect;->set(IIII)V

    .line 21
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->invalidateSelf()V

    .line 24
    return-void
.end method

.method public H()Landroidx/dynamicanimation/animation/o;
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->A:Landroidx/dynamicanimation/animation/o;

    .line 3
    return-object v0
.end method

.method public H0(Landroid/graphics/Paint$Style;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iput-object p1, v0, Lcom/google/android/material/shape/k$d;->v:Landroid/graphics/Paint$Style;

    .line 5
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 8
    return-void
.end method

.method public I()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget v0, v0, Lcom/google/android/material/shape/k$d;->o:F

    .line 5
    return v0
.end method

.method public I0(F)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget v1, v0, Lcom/google/android/material/shape/k$d;->n:F

    .line 5
    cmpl-float v1, v1, p1

    .line 7
    if-eqz v1, :cond_0

    .line 9
    iput p1, v0, Lcom/google/android/material/shape/k$d;->n:F

    .line 11
    invoke-direct {p0}, Lcom/google/android/material/shape/k;->k1()V

    .line 14
    :cond_0
    return-void
.end method

.method public J()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget-object v0, v0, Lcom/google/android/material/shape/k$d;->d:Landroid/content/res/ColorStateList;

    .line 5
    return-object v0
.end method

.method public J0(F)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget v1, v0, Lcom/google/android/material/shape/k$d;->j:F

    .line 5
    cmpl-float v1, v1, p1

    .line 7
    if-eqz v1, :cond_0

    .line 9
    iput p1, v0, Lcom/google/android/material/shape/k$d;->j:F

    .line 11
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->invalidateSelf()V

    .line 14
    :cond_0
    return-void
.end method

.method public K()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget v0, v0, Lcom/google/android/material/shape/k$d;->k:F

    .line 5
    return v0
.end method

.method public K0(Z)V
    .locals 0
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/shape/k;->x:Z

    .line 3
    return-void
.end method

.method public L()Landroid/graphics/Paint$Style;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget-object v0, v0, Lcom/google/android/material/shape/k$d;->v:Landroid/graphics/Paint$Style;

    .line 5
    return-object v0
.end method

.method public L0(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->q:Lcom/google/android/material/shadow/b;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/shadow/b;->e(I)V

    .line 6
    iget-object p1, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p1, Lcom/google/android/material/shape/k$d;->u:Z

    .line 11
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 14
    return-void
.end method

.method public M()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget v0, v0, Lcom/google/android/material/shape/k$d;->n:F

    .line 5
    return v0
.end method

.method public M0(I)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget v1, v0, Lcom/google/android/material/shape/k$d;->t:I

    .line 5
    if-eq v1, p1, :cond_0

    .line 7
    iput p1, v0, Lcom/google/android/material/shape/k$d;->t:I

    .line 9
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 12
    :cond_0
    return-void
.end method

.method public N()Landroid/graphics/Path;
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->i:Landroid/graphics/Path;

    .line 3
    return-object v0
.end method

.method public N0(I)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget v1, v0, Lcom/google/android/material/shape/k$d;->q:I

    .line 5
    if-eq v1, p1, :cond_0

    .line 7
    iput p1, v0, Lcom/google/android/material/shape/k$d;->q:I

    .line 9
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 12
    :cond_0
    return-void
.end method

.method public O(IILandroid/graphics/Path;)V
    .locals 2
    .param p3    # Landroid/graphics/Path;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/graphics/RectF;

    .line 3
    int-to-float p1, p1

    .line 4
    int-to-float p2, p2

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {v0, v1, v1, p1, p2}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 9
    invoke-virtual {p0, v0, p3}, Lcom/google/android/material/shape/k;->m(Landroid/graphics/RectF;Landroid/graphics/Path;)V

    .line 12
    return-void
.end method

.method public O0(I)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    int-to-float p1, p1

    .line 2
    invoke-virtual {p0, p1}, Lcom/google/android/material/shape/k;->C0(F)V

    .line 5
    return-void
.end method

.method public P()I
    .locals 1
    .annotation build Landroidx/annotation/l;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/shape/k;->v:I

    .line 3
    return v0
.end method

.method public P0(Z)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    xor-int/lit8 p1, p1, 0x1

    .line 3
    invoke-virtual {p0, p1}, Lcom/google/android/material/shape/k;->N0(I)V

    .line 6
    return-void
.end method

.method public Q()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget v0, v0, Lcom/google/android/material/shape/k$d;->j:F

    .line 5
    return v0
.end method

.method public Q0(I)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iput p1, v0, Lcom/google/android/material/shape/k$d;->r:I

    .line 5
    return-void
.end method

.method public R()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget v0, v0, Lcom/google/android/material/shape/k$d;->t:I

    .line 5
    return v0
.end method

.method public R0(I)V
    .locals 2
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget v1, v0, Lcom/google/android/material/shape/k$d;->s:I

    .line 5
    if-eq v1, p1, :cond_0

    .line 7
    iput p1, v0, Lcom/google/android/material/shape/k$d;->s:I

    .line 9
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 12
    :cond_0
    return-void
.end method

.method public S()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget v0, v0, Lcom/google/android/material/shape/k$d;->q:I

    .line 5
    return v0
.end method

.method public S0(Lcom/google/android/material/shape/q;)V
    .locals 1
    .param p1    # Lcom/google/android/material/shape/q;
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
    instance-of v0, p1, Lcom/google/android/material/shape/r;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Lcom/google/android/material/shape/r;

    .line 7
    invoke-virtual {p0, p1}, Lcom/google/android/material/shape/k;->n(Lcom/google/android/material/shape/r;)V

    .line 10
    return-void

    .line 11
    :cond_0
    check-cast p1, Lcom/google/android/material/shape/b0;

    .line 13
    invoke-direct {p0, p1}, Lcom/google/android/material/shape/k;->U0(Lcom/google/android/material/shape/b0;)V

    .line 16
    return-void
.end method

.method public T()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->I()F

    .line 4
    move-result v0

    .line 5
    float-to-int v0, v0

    .line 6
    return v0
.end method

.method public T0(Lcom/google/android/material/shape/u;)V
    .locals 0
    .param p1    # Lcom/google/android/material/shape/u;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/material/shape/k;->n(Lcom/google/android/material/shape/r;)V

    .line 4
    return-void
.end method

.method public U()I
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget v1, v0, Lcom/google/android/material/shape/k$d;->s:I

    .line 5
    int-to-double v1, v1

    .line 6
    iget v0, v0, Lcom/google/android/material/shape/k$d;->t:I

    .line 8
    int-to-double v3, v0

    .line 9
    invoke-static {v3, v4}, Ljava/lang/Math;->toRadians(D)D

    .line 12
    move-result-wide v3

    .line 13
    invoke-static {v3, v4}, Ljava/lang/Math;->sin(D)D

    .line 16
    move-result-wide v3

    .line 17
    mul-double/2addr v3, v1

    .line 18
    double-to-int v0, v3

    .line 19
    return v0
.end method

.method public V()I
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget v1, v0, Lcom/google/android/material/shape/k$d;->s:I

    .line 5
    int-to-double v1, v1

    .line 6
    iget v0, v0, Lcom/google/android/material/shape/k$d;->t:I

    .line 8
    int-to-double v3, v0

    .line 9
    invoke-static {v3, v4}, Ljava/lang/Math;->toRadians(D)D

    .line 12
    move-result-wide v3

    .line 13
    invoke-static {v3, v4}, Ljava/lang/Math;->cos(D)D

    .line 16
    move-result-wide v3

    .line 17
    mul-double/2addr v3, v1

    .line 18
    double-to-int v0, v3

    .line 19
    return v0
.end method

.method public V0(FI)V
    .locals 0
    .param p2    # I
        .annotation build Landroidx/annotation/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/material/shape/k;->a1(F)V

    .line 4
    invoke-static {p2}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p0, p1}, Lcom/google/android/material/shape/k;->X0(Landroid/content/res/ColorStateList;)V

    .line 11
    return-void
.end method

.method public W()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget v0, v0, Lcom/google/android/material/shape/k$d;->r:I

    .line 5
    return v0
.end method

.method public W0(FLandroid/content/res/ColorStateList;)V
    .locals 0
    .param p2    # Landroid/content/res/ColorStateList;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/material/shape/k;->a1(F)V

    .line 4
    invoke-virtual {p0, p2}, Lcom/google/android/material/shape/k;->X0(Landroid/content/res/ColorStateList;)V

    .line 7
    return-void
.end method

.method public X()I
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget v0, v0, Lcom/google/android/material/shape/k$d;->s:I

    .line 5
    return v0
.end method

.method public X0(Landroid/content/res/ColorStateList;)V
    .locals 2
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget-object v1, v0, Lcom/google/android/material/shape/k$d;->e:Landroid/content/res/ColorStateList;

    .line 5
    if-eq v1, p1, :cond_0

    .line 7
    iput-object p1, v0, Lcom/google/android/material/shape/k$d;->e:Landroid/content/res/ColorStateList;

    .line 9
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0, p1}, Lcom/google/android/material/shape/k;->onStateChange([I)Z

    .line 16
    :cond_0
    return-void
.end method

.method public Y()Lcom/google/android/material/shape/u;
    .locals 2
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->f()Lcom/google/android/material/shape/r;

    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lcom/google/android/material/shape/u;

    .line 7
    if-eqz v1, :cond_0

    .line 9
    check-cast v0, Lcom/google/android/material/shape/u;

    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return-object v0
.end method

.method public Y0(I)V
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/google/android/material/shape/k;->Z0(Landroid/content/res/ColorStateList;)V

    .line 8
    return-void
.end method

.method public Z()Lcom/google/android/material/shape/b0;
    .locals 2
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget-object v0, v0, Lcom/google/android/material/shape/k$d;->a:Lcom/google/android/material/shape/q;

    .line 5
    instance-of v1, v0, Lcom/google/android/material/shape/b0;

    .line 7
    if-eqz v1, :cond_0

    .line 9
    check-cast v0, Lcom/google/android/material/shape/b0;

    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return-object v0
.end method

.method public Z0(Landroid/content/res/ColorStateList;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iput-object p1, v0, Lcom/google/android/material/shape/k$d;->f:Landroid/content/res/ColorStateList;

    .line 5
    invoke-direct {p0}, Lcom/google/android/material/shape/k;->j1()Z

    .line 8
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 11
    return-void
.end method

.method public a0()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget-object v0, v0, Lcom/google/android/material/shape/k$d;->e:Landroid/content/res/ColorStateList;

    .line 5
    return-object v0
.end method

.method public a1(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iput p1, v0, Lcom/google/android/material/shape/k$d;->l:F

    .line 5
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->invalidateSelf()V

    .line 8
    return-void
.end method

.method public b1(F)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget v1, v0, Lcom/google/android/material/shape/k$d;->p:F

    .line 5
    cmpl-float v1, v1, p1

    .line 7
    if-eqz v1, :cond_0

    .line 9
    iput p1, v0, Lcom/google/android/material/shape/k$d;->p:F

    .line 11
    invoke-direct {p0}, Lcom/google/android/material/shape/k;->k1()V

    .line 14
    :cond_0
    return-void
.end method

.method public c0()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget-object v0, v0, Lcom/google/android/material/shape/k$d;->f:Landroid/content/res/ColorStateList;

    .line 5
    return-object v0
.end method

.method public c1(Z)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget-boolean v1, v0, Lcom/google/android/material/shape/k$d;->u:Z

    .line 5
    if-eq v1, p1, :cond_0

    .line 7
    iput-boolean p1, v0, Lcom/google/android/material/shape/k$d;->u:Z

    .line 9
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->invalidateSelf()V

    .line 12
    :cond_0
    return-void
.end method

.method public d0()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget v0, v0, Lcom/google/android/material/shape/k$d;->l:F

    .line 5
    return v0
.end method

.method public d1(F)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->I()F

    .line 4
    move-result v0

    .line 5
    sub-float/2addr p1, v0

    .line 6
    invoke-virtual {p0, p1}, Lcom/google/android/material/shape/k;->b1(F)V

    .line 9
    return-void
.end method

.method public draw(Landroid/graphics/Canvas;)V
    .locals 6
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->o:Landroid/graphics/Paint;

    .line 3
    iget-object v1, p0, Lcom/google/android/material/shape/k;->t:Landroid/graphics/PorterDuffColorFilter;

    .line 5
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 8
    iget-object v0, p0, Lcom/google/android/material/shape/k;->o:Landroid/graphics/Paint;

    .line 10
    invoke-virtual {v0}, Landroid/graphics/Paint;->getAlpha()I

    .line 13
    move-result v0

    .line 14
    iget-object v1, p0, Lcom/google/android/material/shape/k;->o:Landroid/graphics/Paint;

    .line 16
    iget-object v2, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 18
    iget v2, v2, Lcom/google/android/material/shape/k$d;->m:I

    .line 20
    invoke-static {v0, v2}, Lcom/google/android/material/shape/k;->v0(II)I

    .line 23
    move-result v2

    .line 24
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 27
    iget-object v1, p0, Lcom/google/android/material/shape/k;->p:Landroid/graphics/Paint;

    .line 29
    iget-object v2, p0, Lcom/google/android/material/shape/k;->u:Landroid/graphics/PorterDuffColorFilter;

    .line 31
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 34
    iget-object v1, p0, Lcom/google/android/material/shape/k;->p:Landroid/graphics/Paint;

    .line 36
    iget-object v2, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 38
    iget v2, v2, Lcom/google/android/material/shape/k$d;->l:F

    .line 40
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 43
    iget-object v1, p0, Lcom/google/android/material/shape/k;->p:Landroid/graphics/Paint;

    .line 45
    invoke-virtual {v1}, Landroid/graphics/Paint;->getAlpha()I

    .line 48
    move-result v1

    .line 49
    iget-object v2, p0, Lcom/google/android/material/shape/k;->p:Landroid/graphics/Paint;

    .line 51
    iget-object v3, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 53
    iget v3, v3, Lcom/google/android/material/shape/k$d;->m:I

    .line 55
    invoke-static {v1, v3}, Lcom/google/android/material/shape/k;->v0(II)I

    .line 58
    move-result v3

    .line 59
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 62
    invoke-direct {p0}, Lcom/google/android/material/shape/k;->e1()Z

    .line 65
    move-result v2

    .line 66
    invoke-direct {p0}, Lcom/google/android/material/shape/k;->k0()Z

    .line 69
    move-result v3

    .line 70
    const/4 v4, 0x0

    .line 71
    if-eqz v3, :cond_2

    .line 73
    iget-boolean v3, p0, Lcom/google/android/material/shape/k;->f:Z

    .line 75
    if-eqz v3, :cond_1

    .line 77
    if-eqz v2, :cond_0

    .line 79
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->E()Landroid/graphics/RectF;

    .line 82
    move-result-object v3

    .line 83
    iget-object v5, p0, Lcom/google/android/material/shape/k;->i:Landroid/graphics/Path;

    .line 85
    invoke-direct {p0, v3, v5}, Lcom/google/android/material/shape/k;->l(Landroid/graphics/RectF;Landroid/graphics/Path;)V

    .line 88
    :cond_0
    iput-boolean v4, p0, Lcom/google/android/material/shape/k;->f:Z

    .line 90
    :cond_1
    invoke-direct {p0, p1}, Lcom/google/android/material/shape/k;->u0(Landroid/graphics/Canvas;)V

    .line 93
    invoke-direct {p0, p1}, Lcom/google/android/material/shape/k;->y(Landroid/graphics/Canvas;)V

    .line 96
    :cond_2
    invoke-direct {p0}, Lcom/google/android/material/shape/k;->l0()Z

    .line 99
    move-result v3

    .line 100
    if-eqz v3, :cond_5

    .line 102
    iget-boolean v3, p0, Lcom/google/android/material/shape/k;->g:Z

    .line 104
    if-eqz v3, :cond_4

    .line 106
    invoke-direct {p0}, Lcom/google/android/material/shape/k;->i1()V

    .line 109
    if-eqz v2, :cond_3

    .line 111
    invoke-direct {p0}, Lcom/google/android/material/shape/k;->q()V

    .line 114
    :cond_3
    iput-boolean v4, p0, Lcom/google/android/material/shape/k;->g:Z

    .line 116
    :cond_4
    invoke-virtual {p0, p1}, Lcom/google/android/material/shape/k;->B(Landroid/graphics/Canvas;)V

    .line 119
    :cond_5
    iget-object p1, p0, Lcom/google/android/material/shape/k;->o:Landroid/graphics/Paint;

    .line 121
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 124
    iget-object p1, p0, Lcom/google/android/material/shape/k;->p:Landroid/graphics/Paint;

    .line 126
    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 129
    return-void
.end method

.method public e0()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget-object v0, v0, Lcom/google/android/material/shape/k$d;->g:Landroid/content/res/ColorStateList;

    .line 5
    return-object v0
.end method

.method public f()Lcom/google/android/material/shape/r;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget-object v0, v0, Lcom/google/android/material/shape/k$d;->a:Lcom/google/android/material/shape/q;

    .line 5
    invoke-interface {v0}, Lcom/google/android/material/shape/q;->d()Lcom/google/android/material/shape/r;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public f0()F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->C:[F

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v1, 0x3

    .line 6
    aget v0, v0, v1

    .line 8
    return v0

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 11
    iget-object v0, v0, Lcom/google/android/material/shape/k$d;->a:Lcom/google/android/material/shape/q;

    .line 13
    invoke-interface {v0}, Lcom/google/android/material/shape/q;->d()Lcom/google/android/material/shape/r;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/google/android/material/shape/r;->A()Lcom/google/android/material/shape/e;

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->E()Landroid/graphics/RectF;

    .line 24
    move-result-object v1

    .line 25
    invoke-interface {v0, v1}, Lcom/google/android/material/shape/e;->a(Landroid/graphics/RectF;)F

    .line 28
    move-result v0

    .line 29
    return v0
.end method

.method public g0()F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->C:[F

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v1, 0x0

    .line 6
    aget v0, v0, v1

    .line 8
    return v0

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 11
    iget-object v0, v0, Lcom/google/android/material/shape/k$d;->a:Lcom/google/android/material/shape/q;

    .line 13
    invoke-interface {v0}, Lcom/google/android/material/shape/q;->d()Lcom/google/android/material/shape/r;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/google/android/material/shape/r;->C()Lcom/google/android/material/shape/e;

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->E()Landroid/graphics/RectF;

    .line 24
    move-result-object v1

    .line 25
    invoke-interface {v0, v1}, Lcom/google/android/material/shape/e;->a(Landroid/graphics/RectF;)F

    .line 28
    move-result v0

    .line 29
    return v0
.end method

.method public getAlpha()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget v0, v0, Lcom/google/android/material/shape/k$d;->m:I

    .line 5
    return v0
.end method

.method public getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    return-object v0
.end method

.method public getOpacity()I
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x3

    .line 2
    return v0
.end method

.method public getOutline(Landroid/graphics/Outline;)V
    .locals 3
    .param p1    # Landroid/graphics/Outline;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget v0, v0, Lcom/google/android/material/shape/k$d;->q:I

    .line 5
    const/4 v1, 0x2

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->E()Landroid/graphics/RectF;

    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroid/graphics/RectF;->isEmpty()Z

    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_1

    .line 19
    :goto_0
    return-void

    .line 20
    :cond_1
    iget-object v1, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 22
    iget-object v1, v1, Lcom/google/android/material/shape/k$d;->a:Lcom/google/android/material/shape/q;

    .line 24
    invoke-interface {v1}, Lcom/google/android/material/shape/q;->d()Lcom/google/android/material/shape/r;

    .line 27
    move-result-object v1

    .line 28
    iget-object v2, p0, Lcom/google/android/material/shape/k;->C:[F

    .line 30
    invoke-direct {p0, v0, v1, v2}, Lcom/google/android/material/shape/k;->p(Landroid/graphics/RectF;Lcom/google/android/material/shape/r;[F)F

    .line 33
    move-result v1

    .line 34
    const/4 v2, 0x0

    .line 35
    cmpl-float v2, v1, v2

    .line 37
    if-ltz v2, :cond_2

    .line 39
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 42
    move-result-object v0

    .line 43
    iget-object v2, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 45
    iget v2, v2, Lcom/google/android/material/shape/k$d;->k:F

    .line 47
    mul-float/2addr v1, v2

    .line 48
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Outline;->setRoundRect(Landroid/graphics/Rect;F)V

    .line 51
    return-void

    .line 52
    :cond_2
    iget-boolean v1, p0, Lcom/google/android/material/shape/k;->f:Z

    .line 54
    if-eqz v1, :cond_3

    .line 56
    iget-object v1, p0, Lcom/google/android/material/shape/k;->i:Landroid/graphics/Path;

    .line 58
    invoke-direct {p0, v0, v1}, Lcom/google/android/material/shape/k;->l(Landroid/graphics/RectF;Landroid/graphics/Path;)V

    .line 61
    const/4 v0, 0x0

    .line 62
    iput-boolean v0, p0, Lcom/google/android/material/shape/k;->f:Z

    .line 64
    :cond_3
    iget-object v0, p0, Lcom/google/android/material/shape/k;->i:Landroid/graphics/Path;

    .line 66
    invoke-static {p1, v0}, Lcom/google/android/material/drawable/d;->l(Landroid/graphics/Outline;Landroid/graphics/Path;)V

    .line 69
    return-void
.end method

.method public getPadding(Landroid/graphics/Rect;)Z
    .locals 1
    .param p1    # Landroid/graphics/Rect;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget-object v0, v0, Lcom/google/android/material/shape/k$d;->i:Landroid/graphics/Rect;

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p1, v0}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    .line 10
    const/4 p1, 0x1

    .line 11
    return p1

    .line 12
    :cond_0
    invoke-super {p0, p1}, Landroid/graphics/drawable/Drawable;->getPadding(Landroid/graphics/Rect;)Z

    .line 15
    move-result p1

    .line 16
    return p1
.end method

.method public getTransparentRegion()Landroid/graphics/Region;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/google/android/material/shape/k;->m:Landroid/graphics/Region;

    .line 7
    invoke-virtual {v1, v0}, Landroid/graphics/Region;->set(Landroid/graphics/Rect;)Z

    .line 10
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->E()Landroid/graphics/RectF;

    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Lcom/google/android/material/shape/k;->i:Landroid/graphics/Path;

    .line 16
    invoke-direct {p0, v0, v1}, Lcom/google/android/material/shape/k;->l(Landroid/graphics/RectF;Landroid/graphics/Path;)V

    .line 19
    iget-object v0, p0, Lcom/google/android/material/shape/k;->n:Landroid/graphics/Region;

    .line 21
    iget-object v1, p0, Lcom/google/android/material/shape/k;->i:Landroid/graphics/Path;

    .line 23
    iget-object v2, p0, Lcom/google/android/material/shape/k;->m:Landroid/graphics/Region;

    .line 25
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Region;->setPath(Landroid/graphics/Path;Landroid/graphics/Region;)Z

    .line 28
    iget-object v0, p0, Lcom/google/android/material/shape/k;->m:Landroid/graphics/Region;

    .line 30
    iget-object v1, p0, Lcom/google/android/material/shape/k;->n:Landroid/graphics/Region;

    .line 32
    sget-object v2, Landroid/graphics/Region$Op;->DIFFERENCE:Landroid/graphics/Region$Op;

    .line 34
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Region;->op(Landroid/graphics/Region;Landroid/graphics/Region$Op;)Z

    .line 37
    iget-object v0, p0, Lcom/google/android/material/shape/k;->m:Landroid/graphics/Region;

    .line 39
    return-object v0
.end method

.method public h0()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget v0, v0, Lcom/google/android/material/shape/k$d;->p:F

    .line 5
    return v0
.end method

.method public i0()F
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->I()F

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->h0()F

    .line 8
    move-result v1

    .line 9
    add-float/2addr v1, v0

    .line 10
    return v1
.end method

.method public invalidateSelf()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/google/android/material/shape/k;->f:Z

    .line 4
    iput-boolean v0, p0, Lcom/google/android/material/shape/k;->g:Z

    .line 6
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 9
    return-void
.end method

.method public isStateful()Z
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_5

    .line 7
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 9
    iget-object v0, v0, Lcom/google/android/material/shape/k$d;->g:Landroid/content/res/ColorStateList;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->isStateful()Z

    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_5

    .line 19
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 21
    iget-object v0, v0, Lcom/google/android/material/shape/k$d;->f:Landroid/content/res/ColorStateList;

    .line 23
    if-eqz v0, :cond_1

    .line 25
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->isStateful()Z

    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_5

    .line 31
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 33
    iget-object v0, v0, Lcom/google/android/material/shape/k$d;->e:Landroid/content/res/ColorStateList;

    .line 35
    if-eqz v0, :cond_2

    .line 37
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->isStateful()Z

    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_5

    .line 43
    :cond_2
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 45
    iget-object v0, v0, Lcom/google/android/material/shape/k$d;->d:Landroid/content/res/ColorStateList;

    .line 47
    if-eqz v0, :cond_3

    .line 49
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->isStateful()Z

    .line 52
    move-result v0

    .line 53
    if-nez v0, :cond_5

    .line 55
    :cond_3
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 57
    iget-object v0, v0, Lcom/google/android/material/shape/k$d;->a:Lcom/google/android/material/shape/q;

    .line 59
    invoke-interface {v0}, Lcom/google/android/material/shape/q;->f()Z

    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_4

    .line 65
    goto :goto_0

    .line 66
    :cond_4
    const/4 v0, 0x0

    .line 67
    return v0

    .line 68
    :cond_5
    :goto_0
    const/4 v0, 0x1

    .line 69
    return v0
.end method

.method protected final m(Landroid/graphics/RectF;Landroid/graphics/Path;)V
    .locals 7
    .param p1    # Landroid/graphics/RectF;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/Path;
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
    iget-object v0, p0, Lcom/google/android/material/shape/k;->s:Lcom/google/android/material/shape/s;

    .line 3
    iget-object v1, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 5
    iget-object v1, v1, Lcom/google/android/material/shape/k$d;->a:Lcom/google/android/material/shape/q;

    .line 7
    invoke-interface {v1}, Lcom/google/android/material/shape/q;->d()Lcom/google/android/material/shape/r;

    .line 10
    move-result-object v1

    .line 11
    iget-object v2, p0, Lcom/google/android/material/shape/k;->C:[F

    .line 13
    iget-object v3, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 15
    iget v3, v3, Lcom/google/android/material/shape/k$d;->k:F

    .line 17
    iget-object v5, p0, Lcom/google/android/material/shape/k;->r:Lcom/google/android/material/shape/s$b;

    .line 19
    move-object v4, p1

    .line 20
    move-object v6, p2

    .line 21
    invoke-virtual/range {v0 .. v6}, Lcom/google/android/material/shape/s;->f(Lcom/google/android/material/shape/r;[FFLandroid/graphics/RectF;Lcom/google/android/material/shape/s$b;Landroid/graphics/Path;)V

    .line 24
    return-void
.end method

.method public m0(Landroid/content/Context;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    new-instance v1, Ln5/a;

    .line 5
    invoke-direct {v1, p1}, Ln5/a;-><init>(Landroid/content/Context;)V

    .line 8
    iput-object v1, v0, Lcom/google/android/material/shape/k$d;->b:Ln5/a;

    .line 10
    invoke-direct {p0}, Lcom/google/android/material/shape/k;->k1()V

    .line 13
    return-void
.end method

.method public mutate()Landroid/graphics/drawable/Drawable;
    .locals 2
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/shape/k$d;

    .line 3
    iget-object v1, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 5
    invoke-direct {v0, v1}, Lcom/google/android/material/shape/k$d;-><init>(Lcom/google/android/material/shape/k$d;)V

    .line 8
    iput-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 10
    return-object p0
.end method

.method public n(Lcom/google/android/material/shape/r;)V
    .locals 1
    .param p1    # Lcom/google/android/material/shape/r;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iput-object p1, v0, Lcom/google/android/material/shape/k$d;->a:Lcom/google/android/material/shape/q;

    .line 5
    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, Lcom/google/android/material/shape/k;->C:[F

    .line 8
    iput-object p1, p0, Lcom/google/android/material/shape/k;->D:[F

    .line 10
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->invalidateSelf()V

    .line 13
    return-void
.end method

.method public o()F
    .locals 3
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->E()Landroid/graphics/RectF;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 7
    iget-object v1, v1, Lcom/google/android/material/shape/k$d;->a:Lcom/google/android/material/shape/q;

    .line 9
    invoke-interface {v1}, Lcom/google/android/material/shape/q;->d()Lcom/google/android/material/shape/r;

    .line 12
    move-result-object v1

    .line 13
    iget-object v2, p0, Lcom/google/android/material/shape/k;->C:[F

    .line 15
    invoke-direct {p0, v0, v1, v2}, Lcom/google/android/material/shape/k;->p(Landroid/graphics/RectF;Lcom/google/android/material/shape/r;[F)F

    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x0

    .line 20
    cmpl-float v1, v0, v1

    .line 22
    if-ltz v1, :cond_0

    .line 24
    iget-object v1, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 26
    iget v1, v1, Lcom/google/android/material/shape/k$d;->k:F

    .line 28
    mul-float/2addr v0, v1

    .line 29
    :cond_0
    return v0
.end method

.method protected onBoundsChange(Landroid/graphics/Rect;)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/google/android/material/shape/k;->f:Z

    .line 4
    iput-boolean v0, p0, Lcom/google/android/material/shape/k;->g:Z

    .line 6
    invoke-super {p0, p1}, Landroid/graphics/drawable/Drawable;->onBoundsChange(Landroid/graphics/Rect;)V

    .line 9
    iget-object v1, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 11
    iget-object v1, v1, Lcom/google/android/material/shape/k$d;->a:Lcom/google/android/material/shape/q;

    .line 13
    invoke-interface {v1}, Lcom/google/android/material/shape/q;->f()Z

    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 19
    invoke-virtual {p1}, Landroid/graphics/Rect;->isEmpty()Z

    .line 22
    move-result p1

    .line 23
    if-nez p1, :cond_0

    .line 25
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 28
    move-result-object p1

    .line 29
    invoke-direct {p0}, Lcom/google/android/material/shape/k;->o0()Z

    .line 32
    move-result v1

    .line 33
    xor-int/2addr v0, v1

    .line 34
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/shape/k;->h1([IZ)V

    .line 37
    :cond_0
    return-void
.end method

.method protected onStateChange([I)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget-object v0, v0, Lcom/google/android/material/shape/k$d;->a:Lcom/google/android/material/shape/q;

    .line 5
    invoke-interface {v0}, Lcom/google/android/material/shape/q;->f()Z

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 12
    invoke-direct {p0, p1, v1}, Lcom/google/android/material/shape/k;->h1([IZ)V

    .line 15
    :cond_0
    invoke-direct {p0, p1}, Lcom/google/android/material/shape/k;->f1([I)Z

    .line 18
    move-result p1

    .line 19
    invoke-direct {p0}, Lcom/google/android/material/shape/k;->j1()Z

    .line 22
    move-result v0

    .line 23
    if-nez p1, :cond_1

    .line 25
    if-eqz v0, :cond_2

    .line 27
    :cond_1
    const/4 v1, 0x1

    .line 28
    :cond_2
    if-eqz v1, :cond_3

    .line 30
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->invalidateSelf()V

    .line 33
    :cond_3
    return v1
.end method

.method public p0()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget-object v0, v0, Lcom/google/android/material/shape/k$d;->b:Ln5/a;

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {v0}, Ln5/a;->l()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0
.end method

.method public q0()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget-object v0, v0, Lcom/google/android/material/shape/k$d;->b:Ln5/a;

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public r0(II)Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->getTransparentRegion()Landroid/graphics/Region;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, Landroid/graphics/Region;->contains(II)Z

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public s0()Z
    .locals 2
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget-object v0, v0, Lcom/google/android/material/shape/k$d;->a:Lcom/google/android/material/shape/q;

    .line 5
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v0, v1}, Lcom/google/android/material/shape/q;->b([I)Lcom/google/android/material/shape/r;

    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->E()Landroid/graphics/RectF;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Lcom/google/android/material/shape/r;->E(Landroid/graphics/RectF;)Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 23
    iget-object v0, p0, Lcom/google/android/material/shape/k;->C:[F

    .line 25
    if-eqz v0, :cond_0

    .line 27
    iget-boolean v0, p0, Lcom/google/android/material/shape/k;->y:Z

    .line 29
    if-eqz v0, :cond_1

    .line 31
    :cond_0
    const/4 v0, 0x1

    .line 32
    return v0

    .line 33
    :cond_1
    const/4 v0, 0x0

    .line 34
    return v0
.end method

.method public setAlpha(I)V
    .locals 2
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
            to = 0xffL
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget v1, v0, Lcom/google/android/material/shape/k$d;->m:I

    .line 5
    if-eq v1, p1, :cond_0

    .line 7
    iput p1, v0, Lcom/google/android/material/shape/k$d;->m:I

    .line 9
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 12
    :cond_0
    return-void
.end method

.method public setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 1
    .param p1    # Landroid/graphics/ColorFilter;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iput-object p1, v0, Lcom/google/android/material/shape/k$d;->c:Landroid/graphics/ColorFilter;

    .line 5
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 8
    return-void
.end method

.method public setTint(I)V
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/google/android/material/shape/k;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 8
    return-void
.end method

.method public setTintList(Landroid/content/res/ColorStateList;)V
    .locals 1
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iput-object p1, v0, Lcom/google/android/material/shape/k$d;->g:Landroid/content/res/ColorStateList;

    .line 5
    invoke-direct {p0}, Lcom/google/android/material/shape/k;->j1()Z

    .line 8
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 11
    return-void
.end method

.method public setTintMode(Landroid/graphics/PorterDuff$Mode;)V
    .locals 2
    .param p1    # Landroid/graphics/PorterDuff$Mode;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget-object v1, v0, Lcom/google/android/material/shape/k$d;->h:Landroid/graphics/PorterDuff$Mode;

    .line 5
    if-eq v1, p1, :cond_0

    .line 7
    iput-object p1, v0, Lcom/google/android/material/shape/k$d;->h:Landroid/graphics/PorterDuff$Mode;

    .line 9
    invoke-direct {p0}, Lcom/google/android/material/shape/k;->j1()Z

    .line 12
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 15
    :cond_0
    return-void
.end method

.method protected t(I)I
    .locals 2
    .param p1    # I
        .annotation build Landroidx/annotation/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->i0()F

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->M()F

    .line 8
    move-result v1

    .line 9
    add-float/2addr v1, v0

    .line 10
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 12
    iget-object v0, v0, Lcom/google/android/material/shape/k$d;->b:Ln5/a;

    .line 14
    if-eqz v0, :cond_0

    .line 16
    invoke-virtual {v0, p1, v1}, Ln5/a;->e(IF)I

    .line 19
    move-result p1

    .line 20
    :cond_0
    return p1
.end method

.method public t0()Z
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget v0, v0, Lcom/google/android/material/shape/k$d;->q:I

    .line 5
    if-eqz v0, :cond_1

    .line 7
    const/4 v1, 0x2

    .line 8
    if-ne v0, v1, :cond_0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0

    .line 13
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 14
    return v0
.end method

.method public x0()Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/shape/k;->s0()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/google/android/material/shape/k;->i:Landroid/graphics/Path;

    .line 9
    invoke-virtual {v0}, Landroid/graphics/Path;->isConvex()Z

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 15
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 17
    const/16 v1, 0x1d

    .line 19
    if-ge v0, v1, :cond_0

    .line 21
    const/4 v0, 0x1

    .line 22
    return v0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    return v0
.end method

.method public y0(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget-object v0, v0, Lcom/google/android/material/shape/k$d;->a:Lcom/google/android/material/shape/q;

    .line 5
    invoke-interface {v0, p1}, Lcom/google/android/material/shape/q;->a(F)Lcom/google/android/material/shape/r;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Lcom/google/android/material/shape/k;->n(Lcom/google/android/material/shape/r;)V

    .line 12
    return-void
.end method

.method protected z(Landroid/graphics/Canvas;Landroid/graphics/Paint;Landroid/graphics/Path;Landroid/graphics/RectF;)V
    .locals 8
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/Paint;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Landroid/graphics/Path;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Landroid/graphics/RectF;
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
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget-object v0, v0, Lcom/google/android/material/shape/k$d;->a:Lcom/google/android/material/shape/q;

    .line 5
    invoke-interface {v0}, Lcom/google/android/material/shape/q;->d()Lcom/google/android/material/shape/r;

    .line 8
    move-result-object v5

    .line 9
    iget-object v6, p0, Lcom/google/android/material/shape/k;->C:[F

    .line 11
    move-object v1, p0

    .line 12
    move-object v2, p1

    .line 13
    move-object v3, p2

    .line 14
    move-object v4, p3

    .line 15
    move-object v7, p4

    .line 16
    invoke-direct/range {v1 .. v7}, Lcom/google/android/material/shape/k;->A(Landroid/graphics/Canvas;Landroid/graphics/Paint;Landroid/graphics/Path;Lcom/google/android/material/shape/r;[FLandroid/graphics/RectF;)V

    .line 19
    return-void
.end method

.method public z0(Lcom/google/android/material/shape/e;)V
    .locals 1
    .param p1    # Lcom/google/android/material/shape/e;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/k;->b:Lcom/google/android/material/shape/k$d;

    .line 3
    iget-object v0, v0, Lcom/google/android/material/shape/k$d;->a:Lcom/google/android/material/shape/q;

    .line 5
    invoke-interface {v0, p1}, Lcom/google/android/material/shape/q;->c(Lcom/google/android/material/shape/e;)Lcom/google/android/material/shape/r;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Lcom/google/android/material/shape/k;->n(Lcom/google/android/material/shape/r;)V

    .line 12
    return-void
.end method
