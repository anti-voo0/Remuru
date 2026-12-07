.class public Lcom/google/android/material/focus/FocusRingDrawable;
.super Landroid/graphics/drawable/DrawableWrapper;
.source "FocusRingDrawable.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/focus/FocusRingDrawable$c;
    }
.end annotation


# static fields
.field private static final p:Z = false

.field private static final q:Landroid/graphics/drawable/Drawable;

.field private static final r:[I

.field private static final s:Landroid/animation/TimeInterpolator;

.field private static final t:I = 0x12c

.field private static final u:Landroid/util/FloatProperty;
    .annotation build Landroidx/annotation/x0;
        value = 0x18
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/FloatProperty<",
            "Lcom/google/android/material/focus/FocusRingDrawable;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final a:Landroid/graphics/Paint;

.field private final b:Landroid/graphics/RectF;

.field private final c:Landroid/graphics/Rect;

.field private final d:Landroid/graphics/Path;

.field private final e:Landroid/graphics/Path;

.field private final f:Landroid/graphics/Matrix;

.field private final g:Lcom/google/android/material/shape/s;

.field private h:Ljava/lang/ref/WeakReference;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/google/android/material/shape/k;",
            ">;"
        }
    .end annotation
.end field

.field private i:F

.field private j:Landroid/animation/ObjectAnimator;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private k:F

.field private l:Z

.field private m:Z

.field private n:Z

.field private o:Lcom/google/android/material/focus/FocusRingDrawable$c;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroid/graphics/drawable/ColorDrawable;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 7
    sput-object v0, Lcom/google/android/material/focus/FocusRingDrawable;->q:Landroid/graphics/drawable/Drawable;

    .line 9
    const v0, 0x101009c

    .line 12
    const v1, 0x101009d

    .line 15
    filled-new-array {v0, v1}, [I

    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lcom/google/android/material/focus/FocusRingDrawable;->r:[I

    .line 21
    new-instance v0, Landroid/view/animation/OvershootInterpolator;

    .line 23
    const/high16 v1, 0x40800000    # 4.0f

    .line 25
    invoke-direct {v0, v1}, Landroid/view/animation/OvershootInterpolator;-><init>(F)V

    .line 28
    sput-object v0, Lcom/google/android/material/focus/FocusRingDrawable;->s:Landroid/animation/TimeInterpolator;

    .line 30
    new-instance v0, Lcom/google/android/material/focus/FocusRingDrawable$a;

    .line 32
    const-string v1, "interpolation"

    .line 34
    invoke-direct {v0, v1}, Landroid/util/FloatProperty;-><init>(Ljava/lang/String;)V

    .line 37
    sput-object v0, Lcom/google/android/material/focus/FocusRingDrawable;->u:Landroid/util/FloatProperty;

    .line 39
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .prologue
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Landroid/graphics/drawable/DrawableWrapper;-><init>(Landroid/graphics/drawable/Drawable;)V

    .line 3
    new-instance v1, Landroid/graphics/Paint;

    const/4 v2, 0x1

    invoke-direct {v1, v2}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v1, p0, Lcom/google/android/material/focus/FocusRingDrawable;->a:Landroid/graphics/Paint;

    .line 4
    new-instance v1, Landroid/graphics/RectF;

    invoke-direct {v1}, Landroid/graphics/RectF;-><init>()V

    iput-object v1, p0, Lcom/google/android/material/focus/FocusRingDrawable;->b:Landroid/graphics/RectF;

    .line 5
    new-instance v1, Landroid/graphics/Rect;

    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    iput-object v1, p0, Lcom/google/android/material/focus/FocusRingDrawable;->c:Landroid/graphics/Rect;

    .line 6
    new-instance v1, Landroid/graphics/Path;

    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    iput-object v1, p0, Lcom/google/android/material/focus/FocusRingDrawable;->d:Landroid/graphics/Path;

    .line 7
    new-instance v1, Landroid/graphics/Path;

    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    iput-object v1, p0, Lcom/google/android/material/focus/FocusRingDrawable;->e:Landroid/graphics/Path;

    .line 8
    new-instance v1, Landroid/graphics/Matrix;

    invoke-direct {v1}, Landroid/graphics/Matrix;-><init>()V

    iput-object v1, p0, Lcom/google/android/material/focus/FocusRingDrawable;->f:Landroid/graphics/Matrix;

    .line 9
    invoke-static {}, Lcom/google/android/material/shape/s;->m()Lcom/google/android/material/shape/s;

    move-result-object v1

    iput-object v1, p0, Lcom/google/android/material/focus/FocusRingDrawable;->g:Lcom/google/android/material/shape/s;

    const/high16 v1, -0x40800000    # -1.0f

    .line 10
    iput v1, p0, Lcom/google/android/material/focus/FocusRingDrawable;->i:F

    const/high16 v1, 0x3f800000    # 1.0f

    .line 11
    iput v1, p0, Lcom/google/android/material/focus/FocusRingDrawable;->k:F

    const/4 v1, 0x0

    .line 12
    iput-boolean v1, p0, Lcom/google/android/material/focus/FocusRingDrawable;->m:Z

    .line 13
    iput-boolean v1, p0, Lcom/google/android/material/focus/FocusRingDrawable;->n:Z

    .line 14
    new-instance v1, Lcom/google/android/material/focus/FocusRingDrawable$c;

    invoke-direct {v1, v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;-><init>(Lcom/google/android/material/focus/FocusRingDrawable$c;)V

    iput-object v1, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/graphics/drawable/Drawable;)V
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/drawable/Drawable;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 15
    invoke-direct {p0, p2}, Landroid/graphics/drawable/DrawableWrapper;-><init>(Landroid/graphics/drawable/Drawable;)V

    .line 16
    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->a:Landroid/graphics/Paint;

    .line 17
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->b:Landroid/graphics/RectF;

    .line 18
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->c:Landroid/graphics/Rect;

    .line 19
    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->d:Landroid/graphics/Path;

    .line 20
    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->e:Landroid/graphics/Path;

    .line 21
    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->f:Landroid/graphics/Matrix;

    .line 22
    invoke-static {}, Lcom/google/android/material/shape/s;->m()Lcom/google/android/material/shape/s;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->g:Lcom/google/android/material/shape/s;

    const/high16 v0, -0x40800000    # -1.0f

    .line 23
    iput v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->i:F

    const/high16 v0, 0x3f800000    # 1.0f

    .line 24
    iput v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->k:F

    const/4 v0, 0x0

    .line 25
    iput-boolean v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->m:Z

    .line 26
    iput-boolean v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->n:Z

    .line 27
    new-instance v0, Lcom/google/android/material/focus/FocusRingDrawable$c;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/google/android/material/focus/FocusRingDrawable$c;-><init>(Lcom/google/android/material/focus/FocusRingDrawable$c;)V

    iput-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    if-eqz p2, :cond_0

    .line 28
    invoke-virtual {p2}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    move-result-object p2

    iput-object p2, v0, Lcom/google/android/material/focus/FocusRingDrawable$c;->a:Landroid/graphics/drawable/Drawable$ConstantState;

    .line 29
    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/google/android/material/focus/FocusRingDrawable;->F(Landroid/content/res/Resources$Theme;)V

    return-void
.end method

.method private constructor <init>(Lcom/google/android/material/focus/FocusRingDrawable$c;Landroid/content/res/Resources;)V
    .locals 2
    .param p1    # Lcom/google/android/material/focus/FocusRingDrawable$c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/content/res/Resources;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    const/4 v0, 0x0

    .line 30
    invoke-direct {p0, v0}, Landroid/graphics/drawable/DrawableWrapper;-><init>(Landroid/graphics/drawable/Drawable;)V

    .line 31
    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->a:Landroid/graphics/Paint;

    .line 32
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->b:Landroid/graphics/RectF;

    .line 33
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->c:Landroid/graphics/Rect;

    .line 34
    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->d:Landroid/graphics/Path;

    .line 35
    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->e:Landroid/graphics/Path;

    .line 36
    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->f:Landroid/graphics/Matrix;

    .line 37
    invoke-static {}, Lcom/google/android/material/shape/s;->m()Lcom/google/android/material/shape/s;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->g:Lcom/google/android/material/shape/s;

    const/high16 v0, -0x40800000    # -1.0f

    .line 38
    iput v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->i:F

    const/high16 v0, 0x3f800000    # 1.0f

    .line 39
    iput v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->k:F

    const/4 v0, 0x0

    .line 40
    iput-boolean v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->m:Z

    .line 41
    iput-boolean v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->n:Z

    .line 42
    new-instance v0, Lcom/google/android/material/focus/FocusRingDrawable$c;

    invoke-direct {v0, p1}, Lcom/google/android/material/focus/FocusRingDrawable$c;-><init>(Lcom/google/android/material/focus/FocusRingDrawable$c;)V

    iput-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 43
    iget-object p1, v0, Lcom/google/android/material/focus/FocusRingDrawable$c;->a:Landroid/graphics/drawable/Drawable$ConstantState;

    if-eqz p1, :cond_1

    if-eqz p2, :cond_0

    .line 44
    invoke-virtual {p1, p2}, Landroid/graphics/drawable/Drawable$ConstantState;->newDrawable(Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    goto :goto_0

    .line 45
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable$ConstantState;->newDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    .line 46
    :goto_0
    invoke-virtual {p0, p1}, Landroid/graphics/drawable/DrawableWrapper;->setDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 47
    :cond_1
    invoke-direct {p0}, Lcom/google/android/material/focus/FocusRingDrawable;->e0()V

    return-void
.end method

.method synthetic constructor <init>(Lcom/google/android/material/focus/FocusRingDrawable$c;Landroid/content/res/Resources;Lcom/google/android/material/focus/FocusRingDrawable$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/google/android/material/focus/FocusRingDrawable;-><init>(Lcom/google/android/material/focus/FocusRingDrawable$c;Landroid/content/res/Resources;)V

    return-void
.end method

.method private B()Landroid/graphics/Path;
    .locals 2
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->e:Landroid/graphics/Path;

    .line 3
    invoke-virtual {v0}, Landroid/graphics/Path;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->e:Landroid/graphics/Path;

    .line 11
    return-object v0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->h:Ljava/lang/ref/WeakReference;

    .line 14
    if-eqz v0, :cond_1

    .line 16
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_1

    .line 22
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->h:Ljava/lang/ref/WeakReference;

    .line 24
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lcom/google/android/material/shape/k;

    .line 30
    invoke-virtual {v0}, Lcom/google/android/material/shape/k;->N()Landroid/graphics/Path;

    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Landroid/graphics/Path;->isEmpty()Z

    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_1

    .line 40
    return-object v0

    .line 41
    :cond_1
    const/4 v0, 0x0

    .line 42
    return-object v0
.end method

.method private C(Landroid/content/res/TypedArray;I)I
    .locals 3
    .param p2    # I
        .annotation build Landroidx/annotation/i1;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getType(I)I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    const/high16 v2, -0x80000000

    .line 8
    if-ne v0, v1, :cond_0

    .line 10
    invoke-virtual {p1, p2, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 13
    move-result p1

    .line 14
    return p1

    .line 15
    :cond_0
    return v2
.end method

.method private D(Landroid/content/res/TypedArray;I)I
    .locals 2
    .param p2    # I
        .annotation build Landroidx/annotation/i1;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getType(I)I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    new-instance v0, Landroid/util/TypedValue;

    .line 10
    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    .line 13
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getValue(ILandroid/util/TypedValue;)Z

    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 19
    iget p1, v0, Landroid/util/TypedValue;->data:I

    .line 21
    return p1

    .line 22
    :cond_0
    const/high16 p1, -0x80000000

    .line 24
    return p1
.end method

.method private E(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)V
    .locals 4
    .param p1    # Landroid/content/res/Resources;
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
    const/4 v1, 0x0

    .line 6
    :cond_0
    :goto_0
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 9
    move-result v2

    .line 10
    const/4 v3, 0x1

    .line 11
    if-eq v2, v3, :cond_2

    .line 13
    const/4 v3, 0x3

    .line 14
    if-ne v2, v3, :cond_1

    .line 16
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 19
    move-result v3

    .line 20
    if-le v3, v0, :cond_2

    .line 22
    :cond_1
    const/4 v3, 0x2

    .line 23
    if-ne v2, v3, :cond_0

    .line 25
    invoke-static {p1, p2, p3, p4}, Landroid/graphics/drawable/Drawable;->createFromXmlInner(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;

    .line 28
    move-result-object v1

    .line 29
    goto :goto_0

    .line 30
    :cond_2
    if-eqz v1, :cond_3

    .line 32
    invoke-virtual {p0, v1}, Landroid/graphics/drawable/DrawableWrapper;->setDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 35
    iget-object p1, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 37
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    .line 40
    move-result-object p2

    .line 41
    iput-object p2, p1, Lcom/google/android/material/focus/FocusRingDrawable$c;->a:Landroid/graphics/drawable/Drawable$ConstantState;

    .line 43
    return-void

    .line 44
    :cond_3
    sget-object p1, Lcom/google/android/material/focus/FocusRingDrawable;->q:Landroid/graphics/drawable/Drawable;

    .line 46
    invoke-virtual {p0, p1}, Landroid/graphics/drawable/DrawableWrapper;->setDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 49
    iget-object p2, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 51
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    .line 54
    move-result-object p1

    .line 55
    iput-object p1, p2, Lcom/google/android/material/focus/FocusRingDrawable$c;->a:Landroid/graphics/drawable/Drawable$ConstantState;

    .line 57
    return-void
.end method

.method private F(Landroid/content/res/Resources$Theme;)V
    .locals 1
    .param p1    # Landroid/content/res/Resources$Theme;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    sget-object v0, Lk5/a$o;->s4:[I

    .line 3
    invoke-virtual {p1, v0}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0, v0, p1}, Lcom/google/android/material/focus/FocusRingDrawable;->g0(Landroid/content/res/TypedArray;Landroid/content/res/Resources$Theme;)V

    .line 10
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 13
    invoke-direct {p0}, Lcom/google/android/material/focus/FocusRingDrawable;->e0()V

    .line 16
    return-void
.end method

.method public static H(Landroid/content/Context;Landroid/graphics/drawable/LayerDrawable;)Lcom/google/android/material/focus/FocusRingDrawable;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroid/graphics/drawable/LayerDrawable;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, p1, v0}, Lcom/google/android/material/focus/FocusRingDrawable;->I(Landroid/content/Context;Landroid/graphics/drawable/LayerDrawable;Lcom/google/android/material/shape/k;)Lcom/google/android/material/focus/FocusRingDrawable;

    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static I(Landroid/content/Context;Landroid/graphics/drawable/LayerDrawable;Lcom/google/android/material/shape/k;)Lcom/google/android/material/focus/FocusRingDrawable;
    .locals 2
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroid/graphics/drawable/LayerDrawable;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Lcom/google/android/material/shape/k;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/android/material/focus/FocusRingDrawable;->Z(Landroid/content/Context;)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const/4 p0, 0x0

    .line 8
    return-object p0

    .line 9
    :cond_0
    new-instance v0, Lcom/google/android/material/focus/FocusRingDrawable;

    .line 11
    sget-object v1, Lcom/google/android/material/focus/FocusRingDrawable;->q:Landroid/graphics/drawable/Drawable;

    .line 13
    invoke-direct {v0, p0, v1}, Lcom/google/android/material/focus/FocusRingDrawable;-><init>(Landroid/content/Context;Landroid/graphics/drawable/Drawable;)V

    .line 16
    if-eqz p2, :cond_1

    .line 18
    invoke-virtual {v0, p2}, Lcom/google/android/material/focus/FocusRingDrawable;->T(Lcom/google/android/material/shape/k;)V

    .line 21
    :cond_1
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/LayerDrawable;->addLayer(Landroid/graphics/drawable/Drawable;)I

    .line 24
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 27
    return-object v0
.end method

.method private J(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->j:Landroid/animation/ObjectAnimator;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroid/animation/Animator;->cancel()V

    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->j:Landroid/animation/ObjectAnimator;

    .line 11
    :cond_0
    if-eqz p1, :cond_1

    .line 13
    invoke-direct {p0}, Lcom/google/android/material/focus/FocusRingDrawable;->j()Landroid/animation/ObjectAnimator;

    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Lcom/google/android/material/focus/FocusRingDrawable;->j:Landroid/animation/ObjectAnimator;

    .line 19
    invoke-virtual {p1}, Landroid/animation/ObjectAnimator;->start()V

    .line 22
    return-void

    .line 23
    :cond_1
    const/high16 p1, 0x3f800000    # 1.0f

    .line 25
    iput p1, p0, Lcom/google/android/material/focus/FocusRingDrawable;->k:F

    .line 27
    return-void
.end method

.method private K(ILandroid/content/res/Resources$Theme;ILandroid/content/res/TypedArray;II)I
    .locals 1
    .param p2    # Landroid/content/res/Resources$Theme;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/i1;
        .end annotation
    .end param
    .param p4    # Landroid/content/res/TypedArray;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p5    # I
        .annotation build Landroidx/annotation/i1;
        .end annotation
    .end param

    .prologue
    .line 1
    const/high16 v0, -0x80000000

    .line 3
    if-eq p1, v0, :cond_0

    .line 5
    return p1

    .line 6
    :cond_0
    if-eq p3, v0, :cond_1

    .line 8
    new-instance p1, Landroid/util/TypedValue;

    .line 10
    invoke-direct {p1}, Landroid/util/TypedValue;-><init>()V

    .line 13
    const/4 v0, 0x1

    .line 14
    invoke-virtual {p2, p3, p1, v0}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 17
    move-result p2

    .line 18
    if-eqz p2, :cond_1

    .line 20
    iget p1, p1, Landroid/util/TypedValue;->data:I

    .line 22
    return p1

    .line 23
    :cond_1
    invoke-virtual {p4, p5, p6}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 26
    move-result p1

    .line 27
    return p1
.end method

.method private L(FLandroid/content/res/Resources$Theme;ILandroid/content/res/TypedArray;II)F
    .locals 2
    .param p2    # Landroid/content/res/Resources$Theme;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/i1;
        .end annotation
    .end param
    .param p4    # Landroid/content/res/TypedArray;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p5    # I
        .annotation build Landroidx/annotation/i1;
        .end annotation
    .end param
    .param p6    # I
        .annotation build Landroidx/annotation/q;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return p1

    .line 8
    :cond_0
    invoke-virtual {p2}, Landroid/content/res/Resources$Theme;->getResources()Landroid/content/res/Resources;

    .line 11
    move-result-object p1

    .line 12
    int-to-float v0, p3

    .line 13
    const/4 v1, 0x1

    .line 14
    cmpl-float v0, v0, v1

    .line 16
    if-eqz v0, :cond_1

    .line 18
    new-instance v0, Landroid/util/TypedValue;

    .line 20
    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    .line 23
    const/4 v1, 0x1

    .line 24
    invoke-virtual {p2, p3, v0, v1}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 27
    move-result p2

    .line 28
    if-eqz p2, :cond_1

    .line 30
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {v0, p1}, Landroid/util/TypedValue;->getDimension(Landroid/util/DisplayMetrics;)F

    .line 37
    move-result p1

    .line 38
    return p1

    .line 39
    :cond_1
    const/high16 p2, 0x7fc00000    # Float.NaN

    .line 41
    invoke-virtual {p4, p5, p2}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 44
    move-result p3

    .line 45
    invoke-static {p3}, Ljava/lang/Float;->isNaN(F)Z

    .line 48
    move-result p4

    .line 49
    if-nez p4, :cond_2

    .line 51
    return p3

    .line 52
    :cond_2
    if-nez p6, :cond_3

    .line 54
    return p2

    .line 55
    :cond_3
    invoke-virtual {p1, p6}, Landroid/content/res/Resources;->getDimension(I)F

    .line 58
    move-result p1

    .line 59
    return p1
.end method

.method private static Z(Landroid/content/Context;)Z
    .locals 2
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 4
    move-result-object p0

    .line 5
    sget v0, Lk5/a$c;->F5:I

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-static {p0, v0, v1}, Lcom/google/android/material/resources/b;->d(Landroid/content/res/Resources$Theme;IZ)Z

    .line 11
    move-result p0

    .line 12
    if-eqz p0, :cond_0

    .line 14
    const/4 p0, 0x1

    .line 15
    return p0

    .line 16
    :cond_0
    return v1
.end method

.method static synthetic a(Lcom/google/android/material/focus/FocusRingDrawable;)F
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->k:F

    .line 3
    return p0
.end method

.method private a0(Landroid/graphics/drawable/Drawable;)Lcom/google/android/material/shape/q;
    .locals 1
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroid/graphics/drawable/ShapeDrawable;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Landroid/graphics/drawable/ShapeDrawable;

    .line 7
    invoke-direct {p0, p1}, Lcom/google/android/material/focus/FocusRingDrawable;->c0(Landroid/graphics/drawable/ShapeDrawable;)Lcom/google/android/material/shape/q;

    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    instance-of v0, p1, Landroid/graphics/drawable/GradientDrawable;

    .line 14
    if-eqz v0, :cond_1

    .line 16
    check-cast p1, Landroid/graphics/drawable/GradientDrawable;

    .line 18
    invoke-direct {p0, p1}, Lcom/google/android/material/focus/FocusRingDrawable;->b0(Landroid/graphics/drawable/GradientDrawable;)Lcom/google/android/material/shape/q;

    .line 21
    move-result-object p1

    .line 22
    return-object p1

    .line 23
    :cond_1
    const/4 p1, 0x0

    .line 24
    return-object p1
.end method

.method static synthetic b(Lcom/google/android/material/focus/FocusRingDrawable;F)F
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/focus/FocusRingDrawable;->k:F

    .line 3
    return p1
.end method

.method private b0(Landroid/graphics/drawable/GradientDrawable;)Lcom/google/android/material/shape/q;
    .locals 3
    .param p1    # Landroid/graphics/drawable/GradientDrawable;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/focus/FocusRingDrawable;->o(Landroid/graphics/drawable/GradientDrawable;)[F

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    new-instance p1, Lcom/google/android/material/shape/r$b;

    .line 9
    invoke-direct {p1}, Lcom/google/android/material/shape/r$b;-><init>()V

    .line 12
    const/4 v1, 0x0

    .line 13
    aget v1, v0, v1

    .line 15
    const/4 v2, 0x1

    .line 16
    aget v2, v0, v2

    .line 18
    invoke-static {v1, v2}, Ljava/lang/Math;->min(FF)F

    .line 21
    move-result v1

    .line 22
    invoke-virtual {p1, v1}, Lcom/google/android/material/shape/r$b;->L(F)Lcom/google/android/material/shape/r$b;

    .line 25
    const/4 v1, 0x2

    .line 26
    aget v1, v0, v1

    .line 28
    const/4 v2, 0x3

    .line 29
    aget v2, v0, v2

    .line 31
    invoke-static {v1, v2}, Ljava/lang/Math;->min(FF)F

    .line 34
    move-result v1

    .line 35
    invoke-virtual {p1, v1}, Lcom/google/android/material/shape/r$b;->Q(F)Lcom/google/android/material/shape/r$b;

    .line 38
    const/4 v1, 0x4

    .line 39
    aget v1, v0, v1

    .line 41
    const/4 v2, 0x5

    .line 42
    aget v2, v0, v2

    .line 44
    invoke-static {v1, v2}, Ljava/lang/Math;->min(FF)F

    .line 47
    move-result v1

    .line 48
    invoke-virtual {p1, v1}, Lcom/google/android/material/shape/r$b;->C(F)Lcom/google/android/material/shape/r$b;

    .line 51
    const/4 v1, 0x6

    .line 52
    aget v1, v0, v1

    .line 54
    const/4 v2, 0x7

    .line 55
    aget v0, v0, v2

    .line 57
    invoke-static {v1, v0}, Ljava/lang/Math;->min(FF)F

    .line 60
    move-result v0

    .line 61
    invoke-virtual {p1, v0}, Lcom/google/android/material/shape/r$b;->x(F)Lcom/google/android/material/shape/r$b;

    .line 64
    invoke-virtual {p1}, Lcom/google/android/material/shape/r$b;->m()Lcom/google/android/material/shape/r;

    .line 67
    move-result-object p1

    .line 68
    return-object p1

    .line 69
    :cond_0
    invoke-direct {p0, p1}, Lcom/google/android/material/focus/FocusRingDrawable;->p(Landroid/graphics/drawable/GradientDrawable;)F

    .line 72
    move-result p1

    .line 73
    const/4 v0, 0x0

    .line 74
    cmpl-float v0, p1, v0

    .line 76
    if-lez v0, :cond_1

    .line 78
    new-instance v0, Lcom/google/android/material/shape/r$b;

    .line 80
    invoke-direct {v0}, Lcom/google/android/material/shape/r$b;-><init>()V

    .line 83
    invoke-virtual {v0, p1}, Lcom/google/android/material/shape/r$b;->o(F)Lcom/google/android/material/shape/r$b;

    .line 86
    invoke-virtual {v0}, Lcom/google/android/material/shape/r$b;->m()Lcom/google/android/material/shape/r;

    .line 89
    move-result-object p1

    .line 90
    return-object p1

    .line 91
    :cond_1
    const/4 p1, 0x0

    .line 92
    return-object p1
.end method

.method static synthetic c()[I
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/material/focus/FocusRingDrawable;->r:[I

    .line 3
    return-object v0
.end method

.method private c0(Landroid/graphics/drawable/ShapeDrawable;)Lcom/google/android/material/shape/q;
    .locals 2
    .param p1    # Landroid/graphics/drawable/ShapeDrawable;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/graphics/Outline;

    .line 3
    invoke-direct {v0}, Landroid/graphics/Outline;-><init>()V

    .line 6
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/ShapeDrawable;->getOutline(Landroid/graphics/Outline;)V

    .line 9
    invoke-virtual {v0}, Landroid/graphics/Outline;->getRadius()F

    .line 12
    move-result p1

    .line 13
    const/4 v1, 0x0

    .line 14
    cmpl-float p1, p1, v1

    .line 16
    if-lez p1, :cond_0

    .line 18
    new-instance p1, Lcom/google/android/material/shape/r$b;

    .line 20
    invoke-direct {p1}, Lcom/google/android/material/shape/r$b;-><init>()V

    .line 23
    invoke-virtual {v0}, Landroid/graphics/Outline;->getRadius()F

    .line 26
    move-result v0

    .line 27
    invoke-virtual {p1, v0}, Lcom/google/android/material/shape/r$b;->o(F)Lcom/google/android/material/shape/r$b;

    .line 30
    invoke-virtual {p1}, Lcom/google/android/material/shape/r$b;->m()Lcom/google/android/material/shape/r;

    .line 33
    move-result-object p1

    .line 34
    return-object p1

    .line 35
    :cond_0
    const/4 p1, 0x0

    .line 36
    return-object p1
.end method

.method private d(Landroid/graphics/RectF;)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->C(Lcom/google/android/material/focus/FocusRingDrawable$c;)Landroid/graphics/Rect;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 11
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->C(Lcom/google/android/material/focus/FocusRingDrawable$c;)Landroid/graphics/Rect;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p1, v0}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    .line 18
    return-void

    .line 19
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->h:Ljava/lang/ref/WeakReference;

    .line 21
    if-eqz v0, :cond_1

    .line 23
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_1

    .line 29
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->h:Ljava/lang/ref/WeakReference;

    .line 31
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Lcom/google/android/material/shape/k;

    .line 37
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {p1, v0}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    .line 44
    return-void

    .line 45
    :cond_1
    invoke-virtual {p0}, Landroid/graphics/drawable/DrawableWrapper;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 48
    move-result-object v0

    .line 49
    instance-of v0, v0, Landroid/graphics/drawable/RippleDrawable;

    .line 51
    if-eqz v0, :cond_3

    .line 53
    invoke-virtual {p0}, Landroid/graphics/drawable/DrawableWrapper;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 56
    move-result-object v0

    .line 57
    check-cast v0, Landroid/graphics/drawable/RippleDrawable;

    .line 59
    iget-object v1, p0, Lcom/google/android/material/focus/FocusRingDrawable;->c:Landroid/graphics/Rect;

    .line 61
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/RippleDrawable;->getHotspotBounds(Landroid/graphics/Rect;)V

    .line 64
    invoke-virtual {v0}, Landroid/graphics/drawable/RippleDrawable;->getRadius()I

    .line 67
    move-result v0

    .line 68
    if-lez v0, :cond_2

    .line 70
    iget-object v1, p0, Lcom/google/android/material/focus/FocusRingDrawable;->c:Landroid/graphics/Rect;

    .line 72
    invoke-virtual {v1}, Landroid/graphics/Rect;->width()I

    .line 75
    move-result v1

    .line 76
    div-int/lit8 v1, v1, 0x2

    .line 78
    sub-int/2addr v1, v0

    .line 79
    const/4 v2, 0x0

    .line 80
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 83
    move-result v1

    .line 84
    iget-object v3, p0, Lcom/google/android/material/focus/FocusRingDrawable;->c:Landroid/graphics/Rect;

    .line 86
    invoke-virtual {v3}, Landroid/graphics/Rect;->height()I

    .line 89
    move-result v3

    .line 90
    div-int/lit8 v3, v3, 0x2

    .line 92
    sub-int/2addr v3, v0

    .line 93
    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    .line 96
    move-result v0

    .line 97
    iget-object v2, p0, Lcom/google/android/material/focus/FocusRingDrawable;->c:Landroid/graphics/Rect;

    .line 99
    invoke-virtual {v2, v1, v0}, Landroid/graphics/Rect;->inset(II)V

    .line 102
    :cond_2
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->c:Landroid/graphics/Rect;

    .line 104
    invoke-virtual {p1, v0}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    .line 107
    return-void

    .line 108
    :cond_3
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 111
    move-result-object v0

    .line 112
    invoke-virtual {p1, v0}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    .line 115
    return-void
.end method

.method private e()F
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->m(Lcom/google/android/material/focus/FocusRingDrawable$c;)F

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 9
    invoke-static {v1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->q(Lcom/google/android/material/focus/FocusRingDrawable$c;)F

    .line 12
    move-result v1

    .line 13
    add-float/2addr v0, v1

    .line 14
    iget-object v1, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 16
    invoke-static {v1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->e(Lcom/google/android/material/focus/FocusRingDrawable$c;)F

    .line 19
    move-result v1

    .line 20
    const/high16 v2, 0x40000000    # 2.0f

    .line 22
    div-float/2addr v1, v2

    .line 23
    iget v2, p0, Lcom/google/android/material/focus/FocusRingDrawable;->k:F

    .line 25
    mul-float/2addr v1, v2

    .line 26
    add-float/2addr v1, v0

    .line 27
    return v1
.end method

.method private e0()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->a:Landroid/graphics/Paint;

    .line 3
    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 5
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 8
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 10
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->Q(Lcom/google/android/material/focus/FocusRingDrawable$c;)F

    .line 13
    move-result v0

    .line 14
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 20
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->a:Landroid/graphics/Paint;

    .line 22
    iget-object v1, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 24
    invoke-static {v1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->Q(Lcom/google/android/material/focus/FocusRingDrawable$c;)F

    .line 27
    move-result v1

    .line 28
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 31
    :cond_0
    return-void
.end method

.method private f(F)F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->Q(Lcom/google/android/material/focus/FocusRingDrawable$c;)F

    .line 6
    move-result v0

    .line 7
    const/high16 v1, 0x40000000    # 2.0f

    .line 9
    div-float/2addr v0, v1

    .line 10
    sub-float/2addr p1, v0

    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    .line 15
    move-result p1

    .line 16
    return p1
.end method

.method private f0(Lcom/google/android/material/shape/q;)V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->b:Landroid/graphics/RectF;

    .line 3
    invoke-direct {p0, v0}, Lcom/google/android/material/focus/FocusRingDrawable;->d(Landroid/graphics/RectF;)V

    .line 6
    sget-object v0, Lcom/google/android/material/focus/FocusRingDrawable;->r:[I

    .line 8
    invoke-interface {p1, v0}, Lcom/google/android/material/shape/q;->b([I)Lcom/google/android/material/shape/r;

    .line 11
    move-result-object v2

    .line 12
    iget-object p1, p0, Lcom/google/android/material/focus/FocusRingDrawable;->b:Landroid/graphics/RectF;

    .line 14
    invoke-virtual {v2, p1}, Lcom/google/android/material/shape/r;->E(Landroid/graphics/RectF;)Z

    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_0

    .line 20
    invoke-direct {p0}, Lcom/google/android/material/focus/FocusRingDrawable;->g()F

    .line 23
    move-result p1

    .line 24
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->b:Landroid/graphics/RectF;

    .line 26
    invoke-virtual {v0, p1, p1}, Landroid/graphics/RectF;->inset(FF)V

    .line 29
    invoke-virtual {v2}, Lcom/google/android/material/shape/r;->A()Lcom/google/android/material/shape/e;

    .line 32
    move-result-object p1

    .line 33
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->b:Landroid/graphics/RectF;

    .line 35
    invoke-interface {p1, v0}, Lcom/google/android/material/shape/e;->a(Landroid/graphics/RectF;)F

    .line 38
    move-result p1

    .line 39
    iput p1, p0, Lcom/google/android/material/focus/FocusRingDrawable;->i:F

    .line 41
    iget-object p1, p0, Lcom/google/android/material/focus/FocusRingDrawable;->e:Landroid/graphics/Path;

    .line 43
    invoke-virtual {p1}, Landroid/graphics/Path;->reset()V

    .line 46
    return-void

    .line 47
    :cond_0
    iget-object v1, p0, Lcom/google/android/material/focus/FocusRingDrawable;->g:Lcom/google/android/material/shape/s;

    .line 49
    iget-object v5, p0, Lcom/google/android/material/focus/FocusRingDrawable;->b:Landroid/graphics/RectF;

    .line 51
    iget-object v7, p0, Lcom/google/android/material/focus/FocusRingDrawable;->e:Landroid/graphics/Path;

    .line 53
    const/4 v3, 0x0

    .line 54
    const/high16 v4, 0x3f800000    # 1.0f

    .line 56
    const/4 v6, 0x0

    .line 57
    invoke-virtual/range {v1 .. v7}, Lcom/google/android/material/shape/s;->f(Lcom/google/android/material/shape/r;[FFLandroid/graphics/RectF;Lcom/google/android/material/shape/s$b;Landroid/graphics/Path;)V

    .line 60
    const/high16 p1, -0x40800000    # -1.0f

    .line 62
    iput p1, p0, Lcom/google/android/material/focus/FocusRingDrawable;->i:F

    .line 64
    return-void
.end method

.method private g()F
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->m(Lcom/google/android/material/focus/FocusRingDrawable$c;)F

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 9
    invoke-static {v1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->Q(Lcom/google/android/material/focus/FocusRingDrawable$c;)F

    .line 12
    move-result v1

    .line 13
    const/high16 v2, 0x40000000    # 2.0f

    .line 15
    div-float/2addr v1, v2

    .line 16
    iget v2, p0, Lcom/google/android/material/focus/FocusRingDrawable;->k:F

    .line 18
    mul-float/2addr v1, v2

    .line 19
    add-float/2addr v1, v0

    .line 20
    return v1
.end method

.method private g0(Landroid/content/res/TypedArray;Landroid/content/res/Resources$Theme;)V
    .locals 9
    .param p1    # Landroid/content/res/TypedArray;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/content/res/Resources$Theme;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->a(Lcom/google/android/material/focus/FocusRingDrawable$c;)I

    .line 6
    move-result v0

    .line 7
    const/high16 v1, -0x80000000

    .line 9
    if-eq v0, v1, :cond_1

    .line 11
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 13
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->a(Lcom/google/android/material/focus/FocusRingDrawable$c;)I

    .line 16
    move-result v0

    .line 17
    invoke-static {p2, v0}, Lcom/google/android/material/resources/b;->b(Landroid/content/res/Resources$Theme;I)Landroid/util/TypedValue;

    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_1

    .line 23
    iget-object v2, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 25
    iget v0, v0, Landroid/util/TypedValue;->data:I

    .line 27
    const/4 v3, 0x1

    .line 28
    if-eqz v0, :cond_0

    .line 30
    move v0, v3

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v0, 0x0

    .line 33
    :goto_0
    invoke-static {v2, v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->z(Lcom/google/android/material/focus/FocusRingDrawable$c;Z)Z

    .line 36
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 38
    invoke-static {v0, v3}, Lcom/google/android/material/focus/FocusRingDrawable$c;->F(Lcom/google/android/material/focus/FocusRingDrawable$c;Z)Z

    .line 41
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 43
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->E(Lcom/google/android/material/focus/FocusRingDrawable$c;)Z

    .line 46
    move-result v0

    .line 47
    if-nez v0, :cond_2

    .line 49
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 51
    sget v2, Lk5/a$c;->F5:I

    .line 53
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->w(Lcom/google/android/material/focus/FocusRingDrawable$c;)Z

    .line 56
    move-result v3

    .line 57
    invoke-static {p2, v2, v3}, Lcom/google/android/material/resources/b;->d(Landroid/content/res/Resources$Theme;IZ)Z

    .line 60
    move-result v2

    .line 61
    invoke-static {v0, v2}, Lcom/google/android/material/focus/FocusRingDrawable$c;->z(Lcom/google/android/material/focus/FocusRingDrawable$c;Z)Z

    .line 64
    :cond_2
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 66
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->w(Lcom/google/android/material/focus/FocusRingDrawable$c;)Z

    .line 69
    move-result v0

    .line 70
    if-nez v0, :cond_3

    .line 72
    move-object v2, p0

    .line 73
    goto/16 :goto_2

    .line 75
    :cond_3
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 77
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->I(Lcom/google/android/material/focus/FocusRingDrawable$c;)I

    .line 80
    move-result v3

    .line 81
    iget-object v2, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 83
    invoke-static {v2}, Lcom/google/android/material/focus/FocusRingDrawable$c;->G(Lcom/google/android/material/focus/FocusRingDrawable$c;)I

    .line 86
    move-result v5

    .line 87
    sget v7, Lk5/a$o;->y4:I

    .line 89
    const/high16 v8, -0x1000000

    .line 91
    move-object v2, p0

    .line 92
    move-object v6, p1

    .line 93
    move-object v4, p2

    .line 94
    invoke-direct/range {v2 .. v8}, Lcom/google/android/material/focus/FocusRingDrawable;->K(ILandroid/content/res/Resources$Theme;ILandroid/content/res/TypedArray;II)I

    .line 97
    move-result p1

    .line 98
    invoke-static {v0, p1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->J(Lcom/google/android/material/focus/FocusRingDrawable$c;I)I

    .line 101
    iget-object p1, v2, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 103
    invoke-static {p1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->M(Lcom/google/android/material/focus/FocusRingDrawable$c;)I

    .line 106
    move-result v3

    .line 107
    iget-object p2, v2, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 109
    invoke-static {p2}, Lcom/google/android/material/focus/FocusRingDrawable$c;->K(Lcom/google/android/material/focus/FocusRingDrawable$c;)I

    .line 112
    move-result v5

    .line 113
    sget v7, Lk5/a$o;->u4:I

    .line 115
    const/4 v8, -0x1

    .line 116
    invoke-direct/range {v2 .. v8}, Lcom/google/android/material/focus/FocusRingDrawable;->K(ILandroid/content/res/Resources$Theme;ILandroid/content/res/TypedArray;II)I

    .line 119
    move-result p2

    .line 120
    invoke-static {p1, p2}, Lcom/google/android/material/focus/FocusRingDrawable$c;->N(Lcom/google/android/material/focus/FocusRingDrawable$c;I)I

    .line 123
    iget-object p1, v2, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 125
    invoke-static {p1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->Q(Lcom/google/android/material/focus/FocusRingDrawable$c;)F

    .line 128
    move-result v3

    .line 129
    iget-object p2, v2, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 131
    invoke-static {p2}, Lcom/google/android/material/focus/FocusRingDrawable$c;->O(Lcom/google/android/material/focus/FocusRingDrawable$c;)I

    .line 134
    move-result v5

    .line 135
    sget v7, Lk5/a$o;->z4:I

    .line 137
    sget v8, Lk5/a$f;->Bg:I

    .line 139
    invoke-direct/range {v2 .. v8}, Lcom/google/android/material/focus/FocusRingDrawable;->L(FLandroid/content/res/Resources$Theme;ILandroid/content/res/TypedArray;II)F

    .line 142
    move-result p2

    .line 143
    invoke-static {p1, p2}, Lcom/google/android/material/focus/FocusRingDrawable$c;->R(Lcom/google/android/material/focus/FocusRingDrawable$c;F)F

    .line 146
    iget-object p1, v2, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 148
    invoke-static {p1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->e(Lcom/google/android/material/focus/FocusRingDrawable$c;)F

    .line 151
    move-result v3

    .line 152
    iget-object p2, v2, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 154
    invoke-static {p2}, Lcom/google/android/material/focus/FocusRingDrawable$c;->b(Lcom/google/android/material/focus/FocusRingDrawable$c;)I

    .line 157
    move-result v5

    .line 158
    sget v7, Lk5/a$o;->w4:I

    .line 160
    sget v8, Lk5/a$f;->Ag:I

    .line 162
    invoke-direct/range {v2 .. v8}, Lcom/google/android/material/focus/FocusRingDrawable;->L(FLandroid/content/res/Resources$Theme;ILandroid/content/res/TypedArray;II)F

    .line 165
    move-result p2

    .line 166
    invoke-static {p1, p2}, Lcom/google/android/material/focus/FocusRingDrawable$c;->f(Lcom/google/android/material/focus/FocusRingDrawable$c;F)F

    .line 169
    iget-object p1, v2, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 171
    invoke-static {p1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->i(Lcom/google/android/material/focus/FocusRingDrawable$c;)F

    .line 174
    move-result v3

    .line 175
    iget-object p2, v2, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 177
    invoke-static {p2}, Lcom/google/android/material/focus/FocusRingDrawable$c;->g(Lcom/google/android/material/focus/FocusRingDrawable$c;)I

    .line 180
    move-result v5

    .line 181
    sget v7, Lk5/a$o;->A4:I

    .line 183
    const/4 v8, 0x0

    .line 184
    invoke-direct/range {v2 .. v8}, Lcom/google/android/material/focus/FocusRingDrawable;->L(FLandroid/content/res/Resources$Theme;ILandroid/content/res/TypedArray;II)F

    .line 187
    move-result p2

    .line 188
    invoke-static {p1, p2}, Lcom/google/android/material/focus/FocusRingDrawable$c;->j(Lcom/google/android/material/focus/FocusRingDrawable$c;F)F

    .line 191
    iget-object p1, v2, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 193
    invoke-static {p1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->m(Lcom/google/android/material/focus/FocusRingDrawable$c;)F

    .line 196
    move-result v3

    .line 197
    iget-object p2, v2, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 199
    invoke-static {p2}, Lcom/google/android/material/focus/FocusRingDrawable$c;->k(Lcom/google/android/material/focus/FocusRingDrawable$c;)I

    .line 202
    move-result v5

    .line 203
    sget v7, Lk5/a$o;->x4:I

    .line 205
    invoke-direct/range {v2 .. v8}, Lcom/google/android/material/focus/FocusRingDrawable;->L(FLandroid/content/res/Resources$Theme;ILandroid/content/res/TypedArray;II)F

    .line 208
    move-result p2

    .line 209
    invoke-static {p1, p2}, Lcom/google/android/material/focus/FocusRingDrawable$c;->n(Lcom/google/android/material/focus/FocusRingDrawable$c;F)F

    .line 212
    iget-object p1, v2, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 214
    invoke-static {p1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->m(Lcom/google/android/material/focus/FocusRingDrawable$c;)F

    .line 217
    move-result p1

    .line 218
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 221
    move-result p1

    .line 222
    if-eqz p1, :cond_4

    .line 224
    iget-object p1, v2, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 226
    const/4 p2, 0x0

    .line 227
    invoke-static {p1, p2}, Lcom/google/android/material/focus/FocusRingDrawable$c;->n(Lcom/google/android/material/focus/FocusRingDrawable$c;F)F

    .line 230
    :cond_4
    iget-object p1, v2, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 232
    invoke-static {p1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->q(Lcom/google/android/material/focus/FocusRingDrawable$c;)F

    .line 235
    move-result v3

    .line 236
    iget-object p2, v2, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 238
    invoke-static {p2}, Lcom/google/android/material/focus/FocusRingDrawable$c;->o(Lcom/google/android/material/focus/FocusRingDrawable$c;)I

    .line 241
    move-result v5

    .line 242
    sget v7, Lk5/a$o;->v4:I

    .line 244
    sget v8, Lk5/a$f;->zg:I

    .line 246
    invoke-direct/range {v2 .. v8}, Lcom/google/android/material/focus/FocusRingDrawable;->L(FLandroid/content/res/Resources$Theme;ILandroid/content/res/TypedArray;II)F

    .line 249
    move-result p2

    .line 250
    invoke-static {p1, p2}, Lcom/google/android/material/focus/FocusRingDrawable$c;->r(Lcom/google/android/material/focus/FocusRingDrawable$c;F)F

    .line 253
    iget-object p1, v2, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 255
    invoke-static {p1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->u(Lcom/google/android/material/focus/FocusRingDrawable$c;)I

    .line 258
    move-result p1

    .line 259
    if-eq p1, v1, :cond_5

    .line 261
    iget-object p1, v2, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 263
    invoke-static {p1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->u(Lcom/google/android/material/focus/FocusRingDrawable$c;)I

    .line 266
    move-result p2

    .line 267
    invoke-static {v4, p2}, Lcom/google/android/material/shape/r;->n(Landroid/content/res/Resources$Theme;I)Lcom/google/android/material/shape/r$b;

    .line 270
    move-result-object p2

    .line 271
    invoke-virtual {p2}, Lcom/google/android/material/shape/r$b;->m()Lcom/google/android/material/shape/r;

    .line 274
    move-result-object p2

    .line 275
    invoke-static {p1, p2}, Lcom/google/android/material/focus/FocusRingDrawable$c;->y(Lcom/google/android/material/focus/FocusRingDrawable$c;Lcom/google/android/material/shape/q;)Lcom/google/android/material/shape/q;

    .line 278
    return-void

    .line 279
    :cond_5
    iget-object p1, v2, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 281
    invoke-static {p1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->s(Lcom/google/android/material/focus/FocusRingDrawable$c;)I

    .line 284
    move-result p1

    .line 285
    if-eq p1, v1, :cond_6

    .line 287
    iget-object p1, v2, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 289
    invoke-static {p1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->s(Lcom/google/android/material/focus/FocusRingDrawable$c;)I

    .line 292
    move-result p1

    .line 293
    goto :goto_1

    .line 294
    :cond_6
    sget p1, Lk5/a$c;->N5:I

    .line 296
    :goto_1
    invoke-static {v4, p1}, Lcom/google/android/material/resources/b;->b(Landroid/content/res/Resources$Theme;I)Landroid/util/TypedValue;

    .line 299
    move-result-object p1

    .line 300
    if-eqz p1, :cond_7

    .line 302
    iget-object p2, v2, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 304
    iget p1, p1, Landroid/util/TypedValue;->resourceId:I

    .line 306
    invoke-static {v4, p1}, Lcom/google/android/material/shape/r;->n(Landroid/content/res/Resources$Theme;I)Lcom/google/android/material/shape/r$b;

    .line 309
    move-result-object p1

    .line 310
    invoke-virtual {p1}, Lcom/google/android/material/shape/r$b;->m()Lcom/google/android/material/shape/r;

    .line 313
    move-result-object p1

    .line 314
    invoke-static {p2, p1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->y(Lcom/google/android/material/focus/FocusRingDrawable$c;Lcom/google/android/material/shape/q;)Lcom/google/android/material/shape/q;

    .line 317
    :cond_7
    :goto_2
    return-void
.end method

.method private h()F
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->i(Lcom/google/android/material/focus/FocusRingDrawable$c;)F

    .line 6
    move-result v0

    .line 7
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 15
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->i(Lcom/google/android/material/focus/FocusRingDrawable$c;)F

    .line 18
    move-result v0

    .line 19
    return v0

    .line 20
    :cond_0
    iget v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->i:F

    .line 22
    const/4 v1, 0x0

    .line 23
    cmpl-float v2, v0, v1

    .line 25
    if-ltz v2, :cond_1

    .line 27
    return v0

    .line 28
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->h:Ljava/lang/ref/WeakReference;

    .line 30
    if-eqz v0, :cond_2

    .line 32
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_2

    .line 38
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->h:Ljava/lang/ref/WeakReference;

    .line 40
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Lcom/google/android/material/shape/k;

    .line 46
    invoke-virtual {v0}, Lcom/google/android/material/shape/k;->o()F

    .line 49
    move-result v0

    .line 50
    cmpl-float v2, v0, v1

    .line 52
    if-ltz v2, :cond_2

    .line 54
    iget-object v2, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 56
    invoke-static {v2}, Lcom/google/android/material/focus/FocusRingDrawable$c;->Q(Lcom/google/android/material/focus/FocusRingDrawable$c;)F

    .line 59
    move-result v2

    .line 60
    const/high16 v3, 0x40000000    # 2.0f

    .line 62
    div-float/2addr v2, v3

    .line 63
    sub-float/2addr v0, v2

    .line 64
    invoke-static {v1, v0}, Ljava/lang/Math;->max(FF)F

    .line 67
    move-result v0

    .line 68
    return v0

    .line 69
    :cond_2
    invoke-virtual {p0}, Landroid/graphics/drawable/DrawableWrapper;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 72
    move-result-object v0

    .line 73
    instance-of v2, v0, Landroid/graphics/drawable/RippleDrawable;

    .line 75
    if-eqz v2, :cond_3

    .line 77
    check-cast v0, Landroid/graphics/drawable/RippleDrawable;

    .line 79
    invoke-virtual {v0}, Landroid/graphics/drawable/RippleDrawable;->getRadius()I

    .line 82
    move-result v0

    .line 83
    if-ltz v0, :cond_3

    .line 85
    int-to-float v0, v0

    .line 86
    return v0

    .line 87
    :cond_3
    return v1
.end method

.method private h0(Landroid/content/res/TypedArray;)V
    .locals 4
    .param p1    # Landroid/content/res/TypedArray;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 3
    sget v1, Lk5/a$o;->t4:I

    .line 5
    invoke-direct {p0, p1, v1}, Lcom/google/android/material/focus/FocusRingDrawable;->D(Landroid/content/res/TypedArray;I)I

    .line 8
    move-result v1

    .line 9
    invoke-static {v0, v1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->d(Lcom/google/android/material/focus/FocusRingDrawable$c;I)I

    .line 12
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 14
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->a(Lcom/google/android/material/focus/FocusRingDrawable$c;)I

    .line 17
    move-result v0

    .line 18
    const/high16 v1, -0x80000000

    .line 20
    if-ne v0, v1, :cond_0

    .line 22
    sget v0, Lk5/a$o;->t4:I

    .line 24
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 30
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 32
    sget v2, Lk5/a$o;->t4:I

    .line 34
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->w(Lcom/google/android/material/focus/FocusRingDrawable$c;)Z

    .line 37
    move-result v3

    .line 38
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 41
    move-result v2

    .line 42
    invoke-static {v0, v2}, Lcom/google/android/material/focus/FocusRingDrawable$c;->z(Lcom/google/android/material/focus/FocusRingDrawable$c;Z)Z

    .line 45
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 47
    const/4 v2, 0x1

    .line 48
    invoke-static {v0, v2}, Lcom/google/android/material/focus/FocusRingDrawable$c;->F(Lcom/google/android/material/focus/FocusRingDrawable$c;Z)Z

    .line 51
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 53
    sget v2, Lk5/a$o;->y4:I

    .line 55
    invoke-direct {p0, p1, v2}, Lcom/google/android/material/focus/FocusRingDrawable;->D(Landroid/content/res/TypedArray;I)I

    .line 58
    move-result v2

    .line 59
    invoke-static {v0, v2}, Lcom/google/android/material/focus/FocusRingDrawable$c;->H(Lcom/google/android/material/focus/FocusRingDrawable$c;I)I

    .line 62
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 64
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->G(Lcom/google/android/material/focus/FocusRingDrawable$c;)I

    .line 67
    move-result v0

    .line 68
    if-ne v0, v1, :cond_1

    .line 70
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 72
    sget v2, Lk5/a$o;->y4:I

    .line 74
    invoke-virtual {p1, v2, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 77
    move-result v2

    .line 78
    invoke-static {v0, v2}, Lcom/google/android/material/focus/FocusRingDrawable$c;->J(Lcom/google/android/material/focus/FocusRingDrawable$c;I)I

    .line 81
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 83
    sget v2, Lk5/a$o;->u4:I

    .line 85
    invoke-direct {p0, p1, v2}, Lcom/google/android/material/focus/FocusRingDrawable;->D(Landroid/content/res/TypedArray;I)I

    .line 88
    move-result v2

    .line 89
    invoke-static {v0, v2}, Lcom/google/android/material/focus/FocusRingDrawable$c;->L(Lcom/google/android/material/focus/FocusRingDrawable$c;I)I

    .line 92
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 94
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->K(Lcom/google/android/material/focus/FocusRingDrawable$c;)I

    .line 97
    move-result v0

    .line 98
    if-ne v0, v1, :cond_2

    .line 100
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 102
    sget v2, Lk5/a$o;->u4:I

    .line 104
    invoke-virtual {p1, v2, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 107
    move-result v2

    .line 108
    invoke-static {v0, v2}, Lcom/google/android/material/focus/FocusRingDrawable$c;->N(Lcom/google/android/material/focus/FocusRingDrawable$c;I)I

    .line 111
    :cond_2
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 113
    sget v2, Lk5/a$o;->z4:I

    .line 115
    invoke-direct {p0, p1, v2}, Lcom/google/android/material/focus/FocusRingDrawable;->D(Landroid/content/res/TypedArray;I)I

    .line 118
    move-result v2

    .line 119
    invoke-static {v0, v2}, Lcom/google/android/material/focus/FocusRingDrawable$c;->P(Lcom/google/android/material/focus/FocusRingDrawable$c;I)I

    .line 122
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 124
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->O(Lcom/google/android/material/focus/FocusRingDrawable$c;)I

    .line 127
    move-result v0

    .line 128
    const/high16 v2, 0x7fc00000    # Float.NaN

    .line 130
    if-ne v0, v1, :cond_3

    .line 132
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 134
    sget v3, Lk5/a$o;->z4:I

    .line 136
    invoke-virtual {p1, v3, v2}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 139
    move-result v3

    .line 140
    invoke-static {v0, v3}, Lcom/google/android/material/focus/FocusRingDrawable$c;->R(Lcom/google/android/material/focus/FocusRingDrawable$c;F)F

    .line 143
    :cond_3
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 145
    sget v3, Lk5/a$o;->w4:I

    .line 147
    invoke-direct {p0, p1, v3}, Lcom/google/android/material/focus/FocusRingDrawable;->D(Landroid/content/res/TypedArray;I)I

    .line 150
    move-result v3

    .line 151
    invoke-static {v0, v3}, Lcom/google/android/material/focus/FocusRingDrawable$c;->c(Lcom/google/android/material/focus/FocusRingDrawable$c;I)I

    .line 154
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 156
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->b(Lcom/google/android/material/focus/FocusRingDrawable$c;)I

    .line 159
    move-result v0

    .line 160
    if-ne v0, v1, :cond_4

    .line 162
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 164
    sget v3, Lk5/a$o;->w4:I

    .line 166
    invoke-virtual {p1, v3, v2}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 169
    move-result v3

    .line 170
    invoke-static {v0, v3}, Lcom/google/android/material/focus/FocusRingDrawable$c;->f(Lcom/google/android/material/focus/FocusRingDrawable$c;F)F

    .line 173
    :cond_4
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 175
    sget v3, Lk5/a$o;->w4:I

    .line 177
    invoke-direct {p0, p1, v3}, Lcom/google/android/material/focus/FocusRingDrawable;->D(Landroid/content/res/TypedArray;I)I

    .line 180
    move-result v3

    .line 181
    invoke-static {v0, v3}, Lcom/google/android/material/focus/FocusRingDrawable$c;->c(Lcom/google/android/material/focus/FocusRingDrawable$c;I)I

    .line 184
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 186
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->b(Lcom/google/android/material/focus/FocusRingDrawable$c;)I

    .line 189
    move-result v0

    .line 190
    if-ne v0, v1, :cond_5

    .line 192
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 194
    sget v3, Lk5/a$o;->w4:I

    .line 196
    invoke-virtual {p1, v3, v2}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 199
    move-result v3

    .line 200
    invoke-static {v0, v3}, Lcom/google/android/material/focus/FocusRingDrawable$c;->f(Lcom/google/android/material/focus/FocusRingDrawable$c;F)F

    .line 203
    :cond_5
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 205
    sget v3, Lk5/a$o;->A4:I

    .line 207
    invoke-direct {p0, p1, v3}, Lcom/google/android/material/focus/FocusRingDrawable;->D(Landroid/content/res/TypedArray;I)I

    .line 210
    move-result v3

    .line 211
    invoke-static {v0, v3}, Lcom/google/android/material/focus/FocusRingDrawable$c;->h(Lcom/google/android/material/focus/FocusRingDrawable$c;I)I

    .line 214
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 216
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->g(Lcom/google/android/material/focus/FocusRingDrawable$c;)I

    .line 219
    move-result v0

    .line 220
    if-ne v0, v1, :cond_6

    .line 222
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 224
    sget v3, Lk5/a$o;->A4:I

    .line 226
    invoke-virtual {p1, v3, v2}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 229
    move-result v3

    .line 230
    invoke-static {v0, v3}, Lcom/google/android/material/focus/FocusRingDrawable$c;->j(Lcom/google/android/material/focus/FocusRingDrawable$c;F)F

    .line 233
    :cond_6
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 235
    sget v3, Lk5/a$o;->x4:I

    .line 237
    invoke-direct {p0, p1, v3}, Lcom/google/android/material/focus/FocusRingDrawable;->D(Landroid/content/res/TypedArray;I)I

    .line 240
    move-result v3

    .line 241
    invoke-static {v0, v3}, Lcom/google/android/material/focus/FocusRingDrawable$c;->l(Lcom/google/android/material/focus/FocusRingDrawable$c;I)I

    .line 244
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 246
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->k(Lcom/google/android/material/focus/FocusRingDrawable$c;)I

    .line 249
    move-result v0

    .line 250
    if-ne v0, v1, :cond_7

    .line 252
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 254
    sget v3, Lk5/a$o;->x4:I

    .line 256
    invoke-virtual {p1, v3, v2}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 259
    move-result v3

    .line 260
    invoke-static {v0, v3}, Lcom/google/android/material/focus/FocusRingDrawable$c;->n(Lcom/google/android/material/focus/FocusRingDrawable$c;F)F

    .line 263
    :cond_7
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 265
    sget v3, Lk5/a$o;->v4:I

    .line 267
    invoke-direct {p0, p1, v3}, Lcom/google/android/material/focus/FocusRingDrawable;->D(Landroid/content/res/TypedArray;I)I

    .line 270
    move-result v3

    .line 271
    invoke-static {v0, v3}, Lcom/google/android/material/focus/FocusRingDrawable$c;->p(Lcom/google/android/material/focus/FocusRingDrawable$c;I)I

    .line 274
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 276
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->o(Lcom/google/android/material/focus/FocusRingDrawable$c;)I

    .line 279
    move-result v0

    .line 280
    if-ne v0, v1, :cond_8

    .line 282
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 284
    sget v1, Lk5/a$o;->v4:I

    .line 286
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 289
    move-result v1

    .line 290
    invoke-static {v0, v1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->r(Lcom/google/android/material/focus/FocusRingDrawable$c;F)F

    .line 293
    :cond_8
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 295
    sget v1, Lk5/a$o;->B4:I

    .line 297
    invoke-direct {p0, p1, v1}, Lcom/google/android/material/focus/FocusRingDrawable;->D(Landroid/content/res/TypedArray;I)I

    .line 300
    move-result v1

    .line 301
    invoke-static {v0, v1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->t(Lcom/google/android/material/focus/FocusRingDrawable$c;I)I

    .line 304
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 306
    sget v1, Lk5/a$o;->B4:I

    .line 308
    invoke-direct {p0, p1, v1}, Lcom/google/android/material/focus/FocusRingDrawable;->C(Landroid/content/res/TypedArray;I)I

    .line 311
    move-result p1

    .line 312
    invoke-static {v0, p1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->v(Lcom/google/android/material/focus/FocusRingDrawable$c;I)I

    .line 315
    return-void
.end method

.method private i()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->x(Lcom/google/android/material/focus/FocusRingDrawable$c;)Lcom/google/android/material/shape/q;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 11
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->x(Lcom/google/android/material/focus/FocusRingDrawable$c;)Lcom/google/android/material/shape/q;

    .line 14
    move-result-object v0

    .line 15
    invoke-direct {p0, v0}, Lcom/google/android/material/focus/FocusRingDrawable;->f0(Lcom/google/android/material/shape/q;)V

    .line 18
    return-void

    .line 19
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/focus/FocusRingDrawable;->d0()Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 25
    return-void

    .line 26
    :cond_1
    const/high16 v0, -0x40800000    # -1.0f

    .line 28
    iput v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->i:F

    .line 30
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->e:Landroid/graphics/Path;

    .line 32
    invoke-virtual {v0}, Landroid/graphics/Path;->reset()V

    .line 35
    return-void
.end method

.method public static i0(Landroid/content/Context;Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/android/material/focus/FocusRingDrawable;->Z(Landroid/content/Context;)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance v0, Lcom/google/android/material/focus/FocusRingDrawable;

    .line 10
    invoke-direct {v0, p0, p1}, Lcom/google/android/material/focus/FocusRingDrawable;-><init>(Landroid/content/Context;Landroid/graphics/drawable/Drawable;)V

    .line 13
    return-object v0
.end method

.method private j()Landroid/animation/ObjectAnimator;
    .locals 3
    .annotation build Landroidx/annotation/x0;
        value = 0x18
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/material/focus/FocusRingDrawable;->u:Landroid/util/FloatProperty;

    .line 3
    const/4 v1, 0x2

    .line 4
    new-array v1, v1, [F

    .line 6
    fill-array-data v1, :array_0

    .line 9
    invoke-static {p0, v0, v1}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 12
    move-result-object v0

    .line 13
    const-wide/16 v1, 0x12c

    .line 15
    invoke-virtual {v0, v1, v2}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 18
    sget-object v1, Lcom/google/android/material/focus/FocusRingDrawable;->s:Landroid/animation/TimeInterpolator;

    .line 20
    invoke-virtual {v0, v1}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 23
    new-instance v1, Lcom/google/android/material/focus/FocusRingDrawable$b;

    .line 25
    invoke-direct {v1, p0}, Lcom/google/android/material/focus/FocusRingDrawable$b;-><init>(Lcom/google/android/material/focus/FocusRingDrawable;)V

    .line 28
    invoke-virtual {v0, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 31
    return-object v0

    .line 6
    nop

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method private k(Landroid/graphics/Canvas;Landroid/graphics/Path;FFI)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->b:Landroid/graphics/RectF;

    .line 3
    invoke-direct {p0, v0}, Lcom/google/android/material/focus/FocusRingDrawable;->d(Landroid/graphics/RectF;)V

    .line 6
    const/high16 v0, 0x40000000    # 2.0f

    .line 8
    mul-float/2addr p3, v0

    .line 9
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->b:Landroid/graphics/RectF;

    .line 11
    invoke-virtual {v0}, Landroid/graphics/RectF;->width()F

    .line 14
    move-result v0

    .line 15
    div-float v0, p3, v0

    .line 17
    const/high16 v1, 0x3f800000    # 1.0f

    .line 19
    sub-float v0, v1, v0

    .line 21
    iget-object v2, p0, Lcom/google/android/material/focus/FocusRingDrawable;->b:Landroid/graphics/RectF;

    .line 23
    invoke-virtual {v2}, Landroid/graphics/RectF;->height()F

    .line 26
    move-result v2

    .line 27
    div-float/2addr p3, v2

    .line 28
    sub-float/2addr v1, p3

    .line 29
    iget-object p3, p0, Lcom/google/android/material/focus/FocusRingDrawable;->f:Landroid/graphics/Matrix;

    .line 31
    invoke-virtual {p3}, Landroid/graphics/Matrix;->reset()V

    .line 34
    iget-object p3, p0, Lcom/google/android/material/focus/FocusRingDrawable;->f:Landroid/graphics/Matrix;

    .line 36
    iget-object v2, p0, Lcom/google/android/material/focus/FocusRingDrawable;->b:Landroid/graphics/RectF;

    .line 38
    invoke-virtual {v2}, Landroid/graphics/RectF;->centerX()F

    .line 41
    move-result v2

    .line 42
    iget-object v3, p0, Lcom/google/android/material/focus/FocusRingDrawable;->b:Landroid/graphics/RectF;

    .line 44
    invoke-virtual {v3}, Landroid/graphics/RectF;->centerY()F

    .line 47
    move-result v3

    .line 48
    invoke-virtual {p3, v0, v1, v2, v3}, Landroid/graphics/Matrix;->postScale(FFFF)Z

    .line 51
    iget-object p3, p0, Lcom/google/android/material/focus/FocusRingDrawable;->f:Landroid/graphics/Matrix;

    .line 53
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->d:Landroid/graphics/Path;

    .line 55
    invoke-virtual {p2, p3, v0}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;Landroid/graphics/Path;)V

    .line 58
    iget-object p2, p0, Lcom/google/android/material/focus/FocusRingDrawable;->a:Landroid/graphics/Paint;

    .line 60
    iget p3, p0, Lcom/google/android/material/focus/FocusRingDrawable;->k:F

    .line 62
    mul-float/2addr p4, p3

    .line 63
    invoke-virtual {p2, p4}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 66
    iget-object p2, p0, Lcom/google/android/material/focus/FocusRingDrawable;->a:Landroid/graphics/Paint;

    .line 68
    invoke-virtual {p2, p5}, Landroid/graphics/Paint;->setColor(I)V

    .line 71
    iget-object p2, p0, Lcom/google/android/material/focus/FocusRingDrawable;->d:Landroid/graphics/Path;

    .line 73
    iget-object p3, p0, Lcom/google/android/material/focus/FocusRingDrawable;->a:Landroid/graphics/Paint;

    .line 75
    invoke-virtual {p1, p2, p3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 78
    return-void
.end method

.method private l(Landroid/graphics/Canvas;FFFI)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->b:Landroid/graphics/RectF;

    .line 3
    invoke-direct {p0, v0}, Lcom/google/android/material/focus/FocusRingDrawable;->d(Landroid/graphics/RectF;)V

    .line 6
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->b:Landroid/graphics/RectF;

    .line 8
    invoke-virtual {v0, p3, p3}, Landroid/graphics/RectF;->inset(FF)V

    .line 11
    iget-object p3, p0, Lcom/google/android/material/focus/FocusRingDrawable;->a:Landroid/graphics/Paint;

    .line 13
    iget v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->k:F

    .line 15
    mul-float/2addr p4, v0

    .line 16
    invoke-virtual {p3, p4}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 19
    iget-object p3, p0, Lcom/google/android/material/focus/FocusRingDrawable;->a:Landroid/graphics/Paint;

    .line 21
    invoke-virtual {p3, p5}, Landroid/graphics/Paint;->setColor(I)V

    .line 24
    iget-object p3, p0, Lcom/google/android/material/focus/FocusRingDrawable;->b:Landroid/graphics/RectF;

    .line 26
    iget-object p4, p0, Lcom/google/android/material/focus/FocusRingDrawable;->a:Landroid/graphics/Paint;

    .line 28
    invoke-virtual {p1, p3, p2, p2, p4}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 31
    return-void
.end method

.method public static m(Landroid/graphics/drawable/Drawable;)Lcom/google/android/material/focus/FocusRingDrawable;
    .locals 3
    .param p0    # Landroid/graphics/drawable/Drawable;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Lcom/google/android/material/focus/FocusRingDrawable;

    .line 7
    return-object p0

    .line 8
    :cond_0
    instance-of v0, p0, Landroid/graphics/drawable/DrawableWrapper;

    .line 10
    if-eqz v0, :cond_1

    .line 12
    move-object v0, p0

    .line 13
    check-cast v0, Landroid/graphics/drawable/DrawableWrapper;

    .line 15
    invoke-virtual {v0}, Landroid/graphics/drawable/DrawableWrapper;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 18
    move-result-object v0

    .line 19
    instance-of v1, v0, Lcom/google/android/material/focus/FocusRingDrawable;

    .line 21
    if-eqz v1, :cond_1

    .line 23
    check-cast v0, Lcom/google/android/material/focus/FocusRingDrawable;

    .line 25
    return-object v0

    .line 26
    :cond_1
    instance-of v0, p0, Landroid/graphics/drawable/LayerDrawable;

    .line 28
    if-eqz v0, :cond_3

    .line 30
    check-cast p0, Landroid/graphics/drawable/LayerDrawable;

    .line 32
    const/4 v0, 0x0

    .line 33
    :goto_0
    invoke-virtual {p0}, Landroid/graphics/drawable/LayerDrawable;->getNumberOfLayers()I

    .line 36
    move-result v1

    .line 37
    if-ge v0, v1, :cond_3

    .line 39
    invoke-virtual {p0, v0}, Landroid/graphics/drawable/LayerDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 42
    move-result-object v1

    .line 43
    instance-of v2, v1, Lcom/google/android/material/focus/FocusRingDrawable;

    .line 45
    if-eqz v2, :cond_2

    .line 47
    check-cast v1, Lcom/google/android/material/focus/FocusRingDrawable;

    .line 49
    return-object v1

    .line 50
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 52
    goto :goto_0

    .line 53
    :cond_3
    const/4 p0, 0x0

    .line 54
    return-object p0
.end method

.method public static n(Landroid/graphics/drawable/Drawable;)Lcom/google/android/material/focus/FocusRingDrawable;
    .locals 1
    .param p0    # Landroid/graphics/drawable/Drawable;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    if-eqz p0, :cond_1

    .line 3
    invoke-static {p0}, Lcom/google/android/material/focus/FocusRingDrawable;->m(Landroid/graphics/drawable/Drawable;)Lcom/google/android/material/focus/FocusRingDrawable;

    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 13
    invoke-static {p0}, Lcom/google/android/material/focus/FocusRingDrawable;->m(Landroid/graphics/drawable/Drawable;)Lcom/google/android/material/focus/FocusRingDrawable;

    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 19
    return-object p0
.end method

.method private o(Landroid/graphics/drawable/GradientDrawable;)[F
    .locals 0
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation build Landroidx/annotation/x0;
        api = 0x18
    .end annotation

    .prologue
    .line 1
    :try_start_0
    invoke-virtual {p1}, Landroid/graphics/drawable/GradientDrawable;->getCornerRadii()[F

    .line 4
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-object p1

    .line 6
    :catch_0
    const/4 p1, 0x0

    .line 7
    return-object p1
.end method

.method private p(Landroid/graphics/drawable/GradientDrawable;)F
    .locals 0
    .annotation build Landroidx/annotation/x0;
        api = 0x18
    .end annotation

    .prologue
    .line 1
    :try_start_0
    invoke-virtual {p1}, Landroid/graphics/drawable/GradientDrawable;->getCornerRadius()F

    .line 4
    move-result p1
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return p1

    .line 6
    :catch_0
    const/high16 p1, -0x40800000    # -1.0f

    .line 8
    return p1
.end method


# virtual methods
.method public A()[I
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->A(Lcom/google/android/material/focus/FocusRingDrawable$c;)[I

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public G()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->w(Lcom/google/android/material/focus/FocusRingDrawable$c;)Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public M(IIII)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->C(Lcom/google/android/material/focus/FocusRingDrawable$c;)Landroid/graphics/Rect;

    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 11
    new-instance v1, Landroid/graphics/Rect;

    .line 13
    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    .line 16
    invoke-static {v0, v1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->D(Lcom/google/android/material/focus/FocusRingDrawable$c;Landroid/graphics/Rect;)Landroid/graphics/Rect;

    .line 19
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 21
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->C(Lcom/google/android/material/focus/FocusRingDrawable$c;)Landroid/graphics/Rect;

    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1, p2, p3, p4}, Landroid/graphics/Rect;->set(IIII)V

    .line 28
    return-void
.end method

.method public N(Landroid/graphics/Rect;)V
    .locals 1
    .param p1    # Landroid/graphics/Rect;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 3
    invoke-static {v0, p1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->D(Lcom/google/android/material/focus/FocusRingDrawable$c;Landroid/graphics/Rect;)Landroid/graphics/Rect;

    .line 6
    return-void
.end method

.method public O(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 3
    invoke-static {v0, p1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->z(Lcom/google/android/material/focus/FocusRingDrawable$c;Z)Z

    .line 6
    return-void
.end method

.method public P(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 3
    invoke-static {v0, p1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->r(Lcom/google/android/material/focus/FocusRingDrawable$c;F)F

    .line 6
    return-void
.end method

.method public Q(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 3
    invoke-static {v0, p1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->N(Lcom/google/android/material/focus/FocusRingDrawable$c;I)I

    .line 6
    return-void
.end method

.method public R(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 3
    invoke-static {v0, p1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->f(Lcom/google/android/material/focus/FocusRingDrawable$c;F)F

    .line 6
    return-void
.end method

.method public S(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 3
    invoke-static {v0, p1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->n(Lcom/google/android/material/focus/FocusRingDrawable$c;F)F

    .line 6
    return-void
.end method

.method public T(Lcom/google/android/material/shape/k;)V
    .locals 1
    .param p1    # Lcom/google/android/material/shape/k;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 3
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 6
    iput-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->h:Ljava/lang/ref/WeakReference;

    .line 8
    return-void
.end method

.method public U(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 3
    invoke-static {v0, p1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->J(Lcom/google/android/material/focus/FocusRingDrawable$c;I)I

    .line 6
    return-void
.end method

.method public V(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 3
    invoke-static {v0, p1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->R(Lcom/google/android/material/focus/FocusRingDrawable$c;F)F

    .line 6
    return-void
.end method

.method public W(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 3
    invoke-static {v0, p1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->j(Lcom/google/android/material/focus/FocusRingDrawable$c;F)F

    .line 6
    return-void
.end method

.method public X(Lcom/google/android/material/shape/q;)V
    .locals 1
    .param p1    # Lcom/google/android/material/shape/q;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 3
    invoke-static {v0, p1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->y(Lcom/google/android/material/focus/FocusRingDrawable$c;Lcom/google/android/material/shape/q;)Lcom/google/android/material/shape/q;

    .line 6
    return-void
.end method

.method public Y([I)V
    .locals 1
    .param p1    # [I
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 3
    invoke-static {v0, p1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->B(Lcom/google/android/material/focus/FocusRingDrawable$c;[I)[I

    .line 6
    return-void
.end method

.method public applyTheme(Landroid/content/res/Resources$Theme;)V
    .locals 0
    .param p1    # Landroid/content/res/Resources$Theme;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroid/graphics/drawable/DrawableWrapper;->applyTheme(Landroid/content/res/Resources$Theme;)V

    .line 4
    invoke-direct {p0, p1}, Lcom/google/android/material/focus/FocusRingDrawable;->F(Landroid/content/res/Resources$Theme;)V

    .line 7
    return-void
.end method

.method public canApplyTheme()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public d0()Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/DrawableWrapper;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Lcom/google/android/material/focus/FocusRingDrawable;->a0(Landroid/graphics/drawable/Drawable;)Lcom/google/android/material/shape/q;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-direct {p0, v0}, Lcom/google/android/material/focus/FocusRingDrawable;->f0(Lcom/google/android/material/shape/q;)V

    .line 14
    const/4 v0, 0x1

    .line 15
    return v0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    return v0
.end method

.method public draw(Landroid/graphics/Canvas;)V
    .locals 11
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroid/graphics/drawable/DrawableWrapper;->draw(Landroid/graphics/Canvas;)V

    .line 4
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 6
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->w(Lcom/google/android/material/focus/FocusRingDrawable$c;)Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_2

    .line 12
    iget-boolean v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->m:Z

    .line 14
    if-nez v0, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-direct {p0}, Lcom/google/android/material/focus/FocusRingDrawable;->g()F

    .line 20
    move-result v4

    .line 21
    invoke-direct {p0}, Lcom/google/android/material/focus/FocusRingDrawable;->e()F

    .line 24
    move-result v8

    .line 25
    invoke-direct {p0}, Lcom/google/android/material/focus/FocusRingDrawable;->B()Landroid/graphics/Path;

    .line 28
    move-result-object v3

    .line 29
    if-eqz v3, :cond_1

    .line 31
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 33
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->e(Lcom/google/android/material/focus/FocusRingDrawable$c;)F

    .line 36
    move-result v9

    .line 37
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 39
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->M(Lcom/google/android/material/focus/FocusRingDrawable$c;)I

    .line 42
    move-result v10

    .line 43
    move-object v5, p0

    .line 44
    move-object v6, p1

    .line 45
    move-object v7, v3

    .line 46
    invoke-direct/range {v5 .. v10}, Lcom/google/android/material/focus/FocusRingDrawable;->k(Landroid/graphics/Canvas;Landroid/graphics/Path;FFI)V

    .line 49
    move-object v1, v5

    .line 50
    move-object v2, v6

    .line 51
    iget-object p1, v1, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 53
    invoke-static {p1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->Q(Lcom/google/android/material/focus/FocusRingDrawable$c;)F

    .line 56
    move-result v5

    .line 57
    iget-object p1, v1, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 59
    invoke-static {p1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->I(Lcom/google/android/material/focus/FocusRingDrawable$c;)I

    .line 62
    move-result v6

    .line 63
    invoke-direct/range {v1 .. v6}, Lcom/google/android/material/focus/FocusRingDrawable;->k(Landroid/graphics/Canvas;Landroid/graphics/Path;FFI)V

    .line 66
    return-void

    .line 67
    :cond_1
    move-object v1, p0

    .line 68
    move-object v2, p1

    .line 69
    invoke-direct {p0}, Lcom/google/android/material/focus/FocusRingDrawable;->h()F

    .line 72
    move-result v3

    .line 73
    invoke-direct {p0, v3}, Lcom/google/android/material/focus/FocusRingDrawable;->f(F)F

    .line 76
    move-result v7

    .line 77
    iget-object p1, v1, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 79
    invoke-static {p1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->e(Lcom/google/android/material/focus/FocusRingDrawable$c;)F

    .line 82
    move-result v9

    .line 83
    iget-object p1, v1, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 85
    invoke-static {p1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->M(Lcom/google/android/material/focus/FocusRingDrawable$c;)I

    .line 88
    move-result v10

    .line 89
    move-object v5, v1

    .line 90
    move-object v6, v2

    .line 91
    invoke-direct/range {v5 .. v10}, Lcom/google/android/material/focus/FocusRingDrawable;->l(Landroid/graphics/Canvas;FFFI)V

    .line 94
    iget-object p1, v1, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 96
    invoke-static {p1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->Q(Lcom/google/android/material/focus/FocusRingDrawable$c;)F

    .line 99
    move-result v5

    .line 100
    iget-object p1, v1, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 102
    invoke-static {p1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->I(Lcom/google/android/material/focus/FocusRingDrawable$c;)I

    .line 105
    move-result v6

    .line 106
    invoke-direct/range {v1 .. v6}, Lcom/google/android/material/focus/FocusRingDrawable;->l(Landroid/graphics/Canvas;FFFI)V

    .line 109
    :cond_2
    :goto_0
    return-void
.end method

.method public getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;
    .locals 2
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->S()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 11
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getChangingConfigurations()I

    .line 14
    move-result v1

    .line 15
    iput v1, v0, Lcom/google/android/material/focus/FocusRingDrawable$c;->b:I

    .line 17
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 19
    return-object v0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    return-object v0
.end method

.method public hasFocusStateSpecified()Z
    .locals 1

    .prologue
    .line 1
    :try_start_0
    invoke-super {p0}, Landroid/graphics/drawable/DrawableWrapper;->hasFocusStateSpecified()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 7
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 9
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->w(Lcom/google/android/material/focus/FocusRingDrawable$c;)Z

    .line 12
    move-result v0
    :try_end_0
    .catch Ljava/lang/NoSuchMethodError; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    return v0

    .line 18
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 19
    return v0

    .line 20
    :catch_0
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 22
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->w(Lcom/google/android/material/focus/FocusRingDrawable$c;)Z

    .line 25
    move-result v0

    .line 26
    return v0
.end method

.method public inflate(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;)V
    .locals 1
    .param p1    # Landroid/content/res/Resources;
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
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lorg/xmlpull/v1/XmlPullParserException;
        }
    .end annotation

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/google/android/material/focus/FocusRingDrawable;->inflate(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)V

    return-void
.end method

.method public inflate(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)V
    .locals 2
    .param p1    # Landroid/content/res/Resources;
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
            Ljava/io/IOException;,
            Lorg/xmlpull/v1/XmlPullParserException;
        }
    .end annotation

    .prologue
    .line 2
    invoke-super {p0, p1, p2, p3, p4}, Landroid/graphics/drawable/DrawableWrapper;->inflate(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)V

    if-eqz p4, :cond_0

    .line 3
    sget-object v0, Lk5/a$o;->s4:[I

    const/4 v1, 0x0

    invoke-virtual {p4, p3, v0, v1, v1}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v0

    goto :goto_0

    .line 4
    :cond_0
    sget-object v0, Lk5/a$o;->s4:[I

    invoke-virtual {p1, p3, v0}, Landroid/content/res/Resources;->obtainAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object v0

    .line 5
    :goto_0
    invoke-direct {p0, v0}, Lcom/google/android/material/focus/FocusRingDrawable;->h0(Landroid/content/res/TypedArray;)V

    .line 6
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 7
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/google/android/material/focus/FocusRingDrawable;->E(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)V

    return-void
.end method

.method public isProjected()Z
    .locals 1
    .annotation build Landroidx/annotation/x0;
        api = 0x1d
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/DrawableWrapper;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-static {v0}, Lcom/google/android/material/focus/a;->a(Landroid/graphics/drawable/Drawable;)Z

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

.method public isStateful()Z
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Landroid/graphics/drawable/DrawableWrapper;->isStateful()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 7
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 9
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->w(Lcom/google/android/material/focus/FocusRingDrawable$c;)Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    return v0

    .line 18
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 19
    return v0
.end method

.method public jumpToCurrentState()V
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Landroid/graphics/drawable/DrawableWrapper;->jumpToCurrentState()V

    .line 4
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->j:Landroid/animation/ObjectAnimator;

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {v0}, Landroid/animation/Animator;->end()V

    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->j:Landroid/animation/ObjectAnimator;

    .line 14
    :cond_0
    return-void
.end method

.method public mutate()Landroid/graphics/drawable/Drawable;
    .locals 2
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->n:Z

    .line 3
    if-nez v0, :cond_1

    .line 5
    invoke-super {p0}, Landroid/graphics/drawable/DrawableWrapper;->mutate()Landroid/graphics/drawable/Drawable;

    .line 8
    move-result-object v0

    .line 9
    if-ne v0, p0, :cond_1

    .line 11
    new-instance v0, Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 13
    iget-object v1, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 15
    invoke-direct {v0, v1}, Lcom/google/android/material/focus/FocusRingDrawable$c;-><init>(Lcom/google/android/material/focus/FocusRingDrawable$c;)V

    .line 18
    iput-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 20
    invoke-virtual {p0}, Landroid/graphics/drawable/DrawableWrapper;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_0

    .line 26
    iget-object v1, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 28
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    .line 31
    move-result-object v0

    .line 32
    iput-object v0, v1, Lcom/google/android/material/focus/FocusRingDrawable$c;->a:Landroid/graphics/drawable/Drawable$ConstantState;

    .line 34
    :cond_0
    const/4 v0, 0x1

    .line 35
    iput-boolean v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->n:Z

    .line 37
    :cond_1
    return-object p0
.end method

.method protected onBoundsChange(Landroid/graphics/Rect;)V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroid/graphics/drawable/DrawableWrapper;->onBoundsChange(Landroid/graphics/Rect;)V

    .line 4
    iget-object p1, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 6
    invoke-static {p1}, Lcom/google/android/material/focus/FocusRingDrawable$c;->w(Lcom/google/android/material/focus/FocusRingDrawable$c;)Z

    .line 9
    move-result p1

    .line 10
    if-nez p1, :cond_0

    .line 12
    return-void

    .line 13
    :cond_0
    invoke-direct {p0}, Lcom/google/android/material/focus/FocusRingDrawable;->i()V

    .line 16
    return-void
.end method

.method protected onStateChange([I)Z
    .locals 5
    .param p1    # [I
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->w(Lcom/google/android/material/focus/FocusRingDrawable$c;)Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 10
    iput-boolean v1, p0, Lcom/google/android/material/focus/FocusRingDrawable;->m:Z

    .line 12
    invoke-super {p0, p1}, Landroid/graphics/drawable/DrawableWrapper;->onStateChange([I)Z

    .line 15
    move-result p1

    .line 16
    return p1

    .line 17
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 19
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->A(Lcom/google/android/material/focus/FocusRingDrawable$c;)[I

    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0, p1}, Landroid/util/StateSet;->stateSetMatches([I[I)Z

    .line 26
    move-result v0

    .line 27
    iget-boolean v2, p0, Lcom/google/android/material/focus/FocusRingDrawable;->m:Z

    .line 29
    const/4 v3, 0x1

    .line 30
    if-eq v2, v0, :cond_1

    .line 32
    move v2, v3

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    move v2, v1

    .line 35
    :goto_0
    iput-boolean v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->m:Z

    .line 37
    if-eqz v2, :cond_2

    .line 39
    array-length v4, p1

    .line 40
    if-lez v4, :cond_2

    .line 42
    iget-boolean v4, p0, Lcom/google/android/material/focus/FocusRingDrawable;->l:Z

    .line 44
    if-nez v4, :cond_2

    .line 46
    invoke-direct {p0, v0}, Lcom/google/android/material/focus/FocusRingDrawable;->J(Z)V

    .line 49
    :cond_2
    array-length v0, p1

    .line 50
    if-nez v0, :cond_3

    .line 52
    move v0, v3

    .line 53
    goto :goto_1

    .line 54
    :cond_3
    move v0, v1

    .line 55
    :goto_1
    iput-boolean v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->l:Z

    .line 57
    invoke-super {p0, p1}, Landroid/graphics/drawable/DrawableWrapper;->onStateChange([I)Z

    .line 60
    move-result p1

    .line 61
    if-nez p1, :cond_5

    .line 63
    if-eqz v2, :cond_4

    .line 65
    goto :goto_2

    .line 66
    :cond_4
    return v1

    .line 67
    :cond_5
    :goto_2
    return v3
.end method

.method public q()Landroid/graphics/Rect;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->C(Lcom/google/android/material/focus/FocusRingDrawable$c;)Landroid/graphics/Rect;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public r()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->q(Lcom/google/android/material/focus/FocusRingDrawable$c;)F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public s()I
    .locals 1
    .annotation build Landroidx/annotation/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->M(Lcom/google/android/material/focus/FocusRingDrawable$c;)I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public t()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->e(Lcom/google/android/material/focus/FocusRingDrawable$c;)F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public u()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->m(Lcom/google/android/material/focus/FocusRingDrawable$c;)F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public v()Lcom/google/android/material/shape/k;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->h:Ljava/lang/ref/WeakReference;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/google/android/material/shape/k;

    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return-object v0
.end method

.method public w()I
    .locals 1
    .annotation build Landroidx/annotation/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->I(Lcom/google/android/material/focus/FocusRingDrawable$c;)I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public x()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->Q(Lcom/google/android/material/focus/FocusRingDrawable$c;)F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public y()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->i(Lcom/google/android/material/focus/FocusRingDrawable$c;)F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public z()Lcom/google/android/material/shape/q;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable;->o:Lcom/google/android/material/focus/FocusRingDrawable$c;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/focus/FocusRingDrawable$c;->x(Lcom/google/android/material/focus/FocusRingDrawable$c;)Lcom/google/android/material/shape/q;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
