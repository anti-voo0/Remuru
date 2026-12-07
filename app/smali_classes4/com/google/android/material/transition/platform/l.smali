.class public final Lcom/google/android/material/transition/platform/l;
.super Landroid/transition/Transition;
.source "MaterialContainerTransform.java"


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x15
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/transition/platform/l$e;,
        Lcom/google/android/material/transition/platform/l$h;,
        Lcom/google/android/material/transition/platform/l$f;,
        Lcom/google/android/material/transition/platform/l$d;,
        Lcom/google/android/material/transition/platform/l$c;,
        Lcom/google/android/material/transition/platform/l$g;
    }
.end annotation


# static fields
.field public static final A:I = 0x1

.field public static final B:I = 0x2

.field public static final C:I = 0x0

.field public static final D:I = 0x1

.field public static final E:I = 0x2

.field public static final F:I = 0x3

.field public static final G:I = 0x0

.field public static final H:I = 0x1

.field public static final I:I = 0x2

.field private static final L:Ljava/lang/String;

.field private static final M:Ljava/lang/String;

.field private static final Q:Ljava/lang/String;

.field private static final Q1:F = -1.0f

.field private static final X:[Ljava/lang/String;

.field private static final Y:Lcom/google/android/material/transition/platform/l$f;

.field private static final Z:Lcom/google/android/material/transition/platform/l$f;

.field private static final p0:Lcom/google/android/material/transition/platform/l$f;

.field private static final p1:Lcom/google/android/material/transition/platform/l$f;

.field public static final z:I


# instance fields
.field private a:Z

.field private b:Z

.field private c:Z

.field private d:Z

.field private e:I
    .annotation build Landroidx/annotation/d0;
    .end annotation
.end field

.field private f:I
    .annotation build Landroidx/annotation/d0;
    .end annotation
.end field

.field private g:I
    .annotation build Landroidx/annotation/d0;
    .end annotation
.end field

.field private h:I
    .annotation build Landroidx/annotation/l;
    .end annotation
.end field

.field private i:I
    .annotation build Landroidx/annotation/l;
    .end annotation
.end field

.field private j:I
    .annotation build Landroidx/annotation/l;
    .end annotation
.end field

.field private k:I
    .annotation build Landroidx/annotation/l;
    .end annotation
.end field

.field private l:I

.field private m:I

.field private n:I

.field private o:Landroid/view/View;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private p:Landroid/view/View;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private q:Lcom/google/android/material/shape/r;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private r:Lcom/google/android/material/shape/r;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private s:Lcom/google/android/material/transition/platform/l$e;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private t:Lcom/google/android/material/transition/platform/l$e;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private u:Lcom/google/android/material/transition/platform/l$e;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private v:Lcom/google/android/material/transition/platform/l$e;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private w:Z

.field private x:F

.field private y:F


# direct methods
.method static constructor <clinit>()V
    .locals 16

    .prologue
    const-string v0, "materialContainerTransition:shapeAppearance"

    sput-object v0, Lcom/google/android/material/transition/platform/l;->Q:Ljava/lang/String;

    const-string v0, "l"

    sput-object v0, Lcom/google/android/material/transition/platform/l;->L:Ljava/lang/String;

    const-string v0, "materialContainerTransition:bounds"

    sput-object v0, Lcom/google/android/material/transition/platform/l;->M:Ljava/lang/String;

    .line 1
    const-string v0, "materialContainerTransition:bounds"

    .line 3
    const-string v1, "materialContainerTransition:shapeAppearance"

    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lcom/google/android/material/transition/platform/l;->X:[Ljava/lang/String;

    .line 11
    new-instance v1, Lcom/google/android/material/transition/platform/l$f;

    .line 13
    new-instance v2, Lcom/google/android/material/transition/platform/l$e;

    .line 15
    const/high16 v0, 0x3e800000    # 0.25f

    .line 17
    const/4 v7, 0x0

    .line 18
    invoke-direct {v2, v7, v0}, Lcom/google/android/material/transition/platform/l$e;-><init>(FF)V

    .line 21
    new-instance v3, Lcom/google/android/material/transition/platform/l$e;

    .line 23
    const/high16 v0, 0x3f800000    # 1.0f

    .line 25
    invoke-direct {v3, v7, v0}, Lcom/google/android/material/transition/platform/l$e;-><init>(FF)V

    .line 28
    new-instance v4, Lcom/google/android/material/transition/platform/l$e;

    .line 30
    invoke-direct {v4, v7, v0}, Lcom/google/android/material/transition/platform/l$e;-><init>(FF)V

    .line 33
    new-instance v5, Lcom/google/android/material/transition/platform/l$e;

    .line 35
    const/high16 v6, 0x3f400000    # 0.75f

    .line 37
    invoke-direct {v5, v7, v6}, Lcom/google/android/material/transition/platform/l$e;-><init>(FF)V

    .line 40
    const/4 v6, 0x0

    .line 41
    invoke-direct/range {v1 .. v6}, Lcom/google/android/material/transition/platform/l$f;-><init>(Lcom/google/android/material/transition/platform/l$e;Lcom/google/android/material/transition/platform/l$e;Lcom/google/android/material/transition/platform/l$e;Lcom/google/android/material/transition/platform/l$e;Lcom/google/android/material/transition/platform/l$a;)V

    .line 44
    sput-object v1, Lcom/google/android/material/transition/platform/l;->Y:Lcom/google/android/material/transition/platform/l$f;

    .line 46
    new-instance v8, Lcom/google/android/material/transition/platform/l$f;

    .line 48
    new-instance v9, Lcom/google/android/material/transition/platform/l$e;

    .line 50
    const v1, 0x3f19999a    # 0.6f

    .line 53
    const v2, 0x3f666666    # 0.9f

    .line 56
    invoke-direct {v9, v1, v2}, Lcom/google/android/material/transition/platform/l$e;-><init>(FF)V

    .line 59
    new-instance v10, Lcom/google/android/material/transition/platform/l$e;

    .line 61
    invoke-direct {v10, v7, v0}, Lcom/google/android/material/transition/platform/l$e;-><init>(FF)V

    .line 64
    new-instance v11, Lcom/google/android/material/transition/platform/l$e;

    .line 66
    invoke-direct {v11, v7, v2}, Lcom/google/android/material/transition/platform/l$e;-><init>(FF)V

    .line 69
    new-instance v12, Lcom/google/android/material/transition/platform/l$e;

    .line 71
    const v3, 0x3e99999a    # 0.3f

    .line 74
    invoke-direct {v12, v3, v2}, Lcom/google/android/material/transition/platform/l$e;-><init>(FF)V

    .line 77
    const/4 v13, 0x0

    .line 78
    invoke-direct/range {v8 .. v13}, Lcom/google/android/material/transition/platform/l$f;-><init>(Lcom/google/android/material/transition/platform/l$e;Lcom/google/android/material/transition/platform/l$e;Lcom/google/android/material/transition/platform/l$e;Lcom/google/android/material/transition/platform/l$e;Lcom/google/android/material/transition/platform/l$a;)V

    .line 81
    sput-object v8, Lcom/google/android/material/transition/platform/l;->Z:Lcom/google/android/material/transition/platform/l$f;

    .line 83
    new-instance v9, Lcom/google/android/material/transition/platform/l$f;

    .line 85
    new-instance v10, Lcom/google/android/material/transition/platform/l$e;

    .line 87
    const v3, 0x3ecccccd    # 0.4f

    .line 90
    const v4, 0x3dcccccd    # 0.1f

    .line 93
    invoke-direct {v10, v4, v3}, Lcom/google/android/material/transition/platform/l$e;-><init>(FF)V

    .line 96
    new-instance v11, Lcom/google/android/material/transition/platform/l$e;

    .line 98
    invoke-direct {v11, v4, v0}, Lcom/google/android/material/transition/platform/l$e;-><init>(FF)V

    .line 101
    new-instance v12, Lcom/google/android/material/transition/platform/l$e;

    .line 103
    invoke-direct {v12, v4, v0}, Lcom/google/android/material/transition/platform/l$e;-><init>(FF)V

    .line 106
    new-instance v13, Lcom/google/android/material/transition/platform/l$e;

    .line 108
    invoke-direct {v13, v4, v2}, Lcom/google/android/material/transition/platform/l$e;-><init>(FF)V

    .line 111
    const/4 v14, 0x0

    .line 112
    invoke-direct/range {v9 .. v14}, Lcom/google/android/material/transition/platform/l$f;-><init>(Lcom/google/android/material/transition/platform/l$e;Lcom/google/android/material/transition/platform/l$e;Lcom/google/android/material/transition/platform/l$e;Lcom/google/android/material/transition/platform/l$e;Lcom/google/android/material/transition/platform/l$a;)V

    .line 115
    sput-object v9, Lcom/google/android/material/transition/platform/l;->p0:Lcom/google/android/material/transition/platform/l$f;

    .line 117
    new-instance v10, Lcom/google/android/material/transition/platform/l$f;

    .line 119
    new-instance v11, Lcom/google/android/material/transition/platform/l$e;

    .line 121
    invoke-direct {v11, v1, v2}, Lcom/google/android/material/transition/platform/l$e;-><init>(FF)V

    .line 124
    new-instance v12, Lcom/google/android/material/transition/platform/l$e;

    .line 126
    invoke-direct {v12, v7, v2}, Lcom/google/android/material/transition/platform/l$e;-><init>(FF)V

    .line 129
    new-instance v13, Lcom/google/android/material/transition/platform/l$e;

    .line 131
    invoke-direct {v13, v7, v2}, Lcom/google/android/material/transition/platform/l$e;-><init>(FF)V

    .line 134
    new-instance v14, Lcom/google/android/material/transition/platform/l$e;

    .line 136
    const v0, 0x3e4ccccd    # 0.2f

    .line 139
    invoke-direct {v14, v0, v2}, Lcom/google/android/material/transition/platform/l$e;-><init>(FF)V

    .line 142
    const/4 v15, 0x0

    .line 143
    invoke-direct/range {v10 .. v15}, Lcom/google/android/material/transition/platform/l$f;-><init>(Lcom/google/android/material/transition/platform/l$e;Lcom/google/android/material/transition/platform/l$e;Lcom/google/android/material/transition/platform/l$e;Lcom/google/android/material/transition/platform/l$e;Lcom/google/android/material/transition/platform/l$a;)V

    .line 146
    sput-object v10, Lcom/google/android/material/transition/platform/l;->p1:Lcom/google/android/material/transition/platform/l$f;

    .line 148
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Landroid/transition/Transition;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/google/android/material/transition/platform/l;->a:Z

    .line 3
    iput-boolean v0, p0, Lcom/google/android/material/transition/platform/l;->b:Z

    .line 4
    iput-boolean v0, p0, Lcom/google/android/material/transition/platform/l;->c:Z

    .line 5
    iput-boolean v0, p0, Lcom/google/android/material/transition/platform/l;->d:Z

    const v1, 0x1020002

    .line 6
    iput v1, p0, Lcom/google/android/material/transition/platform/l;->e:I

    const/4 v1, -0x1

    .line 7
    iput v1, p0, Lcom/google/android/material/transition/platform/l;->f:I

    .line 8
    iput v1, p0, Lcom/google/android/material/transition/platform/l;->g:I

    .line 9
    iput v0, p0, Lcom/google/android/material/transition/platform/l;->h:I

    .line 10
    iput v0, p0, Lcom/google/android/material/transition/platform/l;->i:I

    .line 11
    iput v0, p0, Lcom/google/android/material/transition/platform/l;->j:I

    const/high16 v1, 0x52000000

    .line 12
    iput v1, p0, Lcom/google/android/material/transition/platform/l;->k:I

    .line 13
    iput v0, p0, Lcom/google/android/material/transition/platform/l;->l:I

    .line 14
    iput v0, p0, Lcom/google/android/material/transition/platform/l;->m:I

    .line 15
    iput v0, p0, Lcom/google/android/material/transition/platform/l;->n:I

    .line 16
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1c

    if-lt v1, v2, :cond_0

    const/4 v0, 0x1

    :cond_0
    iput-boolean v0, p0, Lcom/google/android/material/transition/platform/l;->w:Z

    const/high16 v0, -0x40800000    # -1.0f

    .line 17
    iput v0, p0, Lcom/google/android/material/transition/platform/l;->x:F

    .line 18
    iput v0, p0, Lcom/google/android/material/transition/platform/l;->y:F

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Z)V
    .locals 4
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 19
    invoke-direct {p0}, Landroid/transition/Transition;-><init>()V

    const/4 v0, 0x0

    .line 20
    iput-boolean v0, p0, Lcom/google/android/material/transition/platform/l;->a:Z

    .line 21
    iput-boolean v0, p0, Lcom/google/android/material/transition/platform/l;->b:Z

    .line 22
    iput-boolean v0, p0, Lcom/google/android/material/transition/platform/l;->c:Z

    .line 23
    iput-boolean v0, p0, Lcom/google/android/material/transition/platform/l;->d:Z

    const v1, 0x1020002

    .line 24
    iput v1, p0, Lcom/google/android/material/transition/platform/l;->e:I

    const/4 v1, -0x1

    .line 25
    iput v1, p0, Lcom/google/android/material/transition/platform/l;->f:I

    .line 26
    iput v1, p0, Lcom/google/android/material/transition/platform/l;->g:I

    .line 27
    iput v0, p0, Lcom/google/android/material/transition/platform/l;->h:I

    .line 28
    iput v0, p0, Lcom/google/android/material/transition/platform/l;->i:I

    .line 29
    iput v0, p0, Lcom/google/android/material/transition/platform/l;->j:I

    const/high16 v1, 0x52000000

    .line 30
    iput v1, p0, Lcom/google/android/material/transition/platform/l;->k:I

    .line 31
    iput v0, p0, Lcom/google/android/material/transition/platform/l;->l:I

    .line 32
    iput v0, p0, Lcom/google/android/material/transition/platform/l;->m:I

    .line 33
    iput v0, p0, Lcom/google/android/material/transition/platform/l;->n:I

    .line 34
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1c

    const/4 v3, 0x1

    if-lt v1, v2, :cond_0

    move v0, v3

    :cond_0
    iput-boolean v0, p0, Lcom/google/android/material/transition/platform/l;->w:Z

    const/high16 v0, -0x40800000    # -1.0f

    .line 35
    iput v0, p0, Lcom/google/android/material/transition/platform/l;->x:F

    .line 36
    iput v0, p0, Lcom/google/android/material/transition/platform/l;->y:F

    .line 37
    invoke-direct {p0, p1, p2}, Lcom/google/android/material/transition/platform/l;->K(Landroid/content/Context;Z)V

    .line 38
    iput-boolean v3, p0, Lcom/google/android/material/transition/platform/l;->d:Z

    return-void
.end method

.method private B(ZLcom/google/android/material/transition/platform/l$f;Lcom/google/android/material/transition/platform/l$f;)Lcom/google/android/material/transition/platform/l$f;
    .locals 6

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    goto :goto_0

    .line 4
    :cond_0
    move-object p2, p3

    .line 5
    :goto_0
    new-instance v0, Lcom/google/android/material/transition/platform/l$f;

    .line 7
    iget-object p1, p0, Lcom/google/android/material/transition/platform/l;->s:Lcom/google/android/material/transition/platform/l$e;

    .line 9
    invoke-static {p2}, Lcom/google/android/material/transition/platform/l$f;->a(Lcom/google/android/material/transition/platform/l$f;)Lcom/google/android/material/transition/platform/l$e;

    .line 12
    move-result-object p3

    .line 13
    invoke-static {p1, p3}, Lcom/google/android/material/transition/platform/w;->e(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    move-result-object p1

    .line 17
    move-object v1, p1

    .line 18
    check-cast v1, Lcom/google/android/material/transition/platform/l$e;

    .line 20
    iget-object p1, p0, Lcom/google/android/material/transition/platform/l;->t:Lcom/google/android/material/transition/platform/l$e;

    .line 22
    invoke-static {p2}, Lcom/google/android/material/transition/platform/l$f;->b(Lcom/google/android/material/transition/platform/l$f;)Lcom/google/android/material/transition/platform/l$e;

    .line 25
    move-result-object p3

    .line 26
    if-eqz p1, :cond_1

    .line 28
    move-object v2, p1

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move-object v2, p3

    .line 31
    :goto_1
    iget-object p1, p0, Lcom/google/android/material/transition/platform/l;->u:Lcom/google/android/material/transition/platform/l$e;

    .line 33
    invoke-static {p2}, Lcom/google/android/material/transition/platform/l$f;->c(Lcom/google/android/material/transition/platform/l$f;)Lcom/google/android/material/transition/platform/l$e;

    .line 36
    move-result-object p3

    .line 37
    if-eqz p1, :cond_2

    .line 39
    move-object v3, p1

    .line 40
    goto :goto_2

    .line 41
    :cond_2
    move-object v3, p3

    .line 42
    :goto_2
    iget-object p1, p0, Lcom/google/android/material/transition/platform/l;->v:Lcom/google/android/material/transition/platform/l$e;

    .line 44
    invoke-static {p2}, Lcom/google/android/material/transition/platform/l$f;->d(Lcom/google/android/material/transition/platform/l$f;)Lcom/google/android/material/transition/platform/l$e;

    .line 47
    move-result-object p2

    .line 48
    if-eqz p1, :cond_3

    .line 50
    move-object v4, p1

    .line 51
    goto :goto_3

    .line 52
    :cond_3
    move-object v4, p2

    .line 53
    :goto_3
    const/4 v5, 0x0

    .line 54
    invoke-direct/range {v0 .. v5}, Lcom/google/android/material/transition/platform/l$f;-><init>(Lcom/google/android/material/transition/platform/l$e;Lcom/google/android/material/transition/platform/l$e;Lcom/google/android/material/transition/platform/l$e;Lcom/google/android/material/transition/platform/l$e;Lcom/google/android/material/transition/platform/l$a;)V

    .line 57
    return-object v0
.end method

.method private static D(Landroid/content/Context;)I
    .locals 2
    .annotation build Landroidx/annotation/h1;
    .end annotation

    .prologue
    .line 1
    sget v0, Lk5/a$c;->of:I

    .line 3
    filled-new-array {v0}, [I

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 10
    move-result-object p0

    .line 11
    const/4 v0, 0x0

    .line 12
    const/4 v1, -0x1

    .line 13
    invoke-virtual {p0, v0, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 16
    move-result v0

    .line 17
    invoke-virtual {p0}, Landroid/content/res/TypedArray;->recycle()V

    .line 20
    return v0
.end method

.method private H(Landroid/graphics/RectF;Landroid/graphics/RectF;)Z
    .locals 3
    .param p1    # Landroid/graphics/RectF;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/RectF;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/transition/platform/l;->l:I

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_2

    .line 7
    if-eq v0, v2, :cond_1

    .line 9
    const/4 p1, 0x2

    .line 10
    if-ne v0, p1, :cond_0

    .line 12
    return v1

    .line 13
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 15
    new-instance p2, Ljava/lang/StringBuilder;

    .line 17
    const-string v0, "Invalid transition direction: "

    .line 19
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 22
    iget v0, p0, Lcom/google/android/material/transition/platform/l;->l:I

    .line 24
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 27
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    move-result-object p2

    .line 31
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 34
    throw p1

    .line 35
    :cond_1
    return v2

    .line 36
    :cond_2
    invoke-static {p2}, Lcom/google/android/material/transition/platform/w;->b(Landroid/graphics/RectF;)F

    .line 39
    move-result p2

    .line 40
    invoke-static {p1}, Lcom/google/android/material/transition/platform/w;->b(Landroid/graphics/RectF;)F

    .line 43
    move-result p1

    .line 44
    cmpl-float p1, p2, p1

    .line 46
    if-lez p1, :cond_3

    .line 48
    return v2

    .line 49
    :cond_3
    return v1
.end method

.method private K(Landroid/content/Context;Z)V
    .locals 2

    .prologue
    .line 1
    sget v0, Lk5/a$c;->aa:I

    .line 3
    sget-object v1, Lcom/google/android/material/animation/c;->b:Landroid/animation/TimeInterpolator;

    .line 5
    invoke-static {p0, p1, v0, v1}, Lcom/google/android/material/transition/platform/w;->s(Landroid/transition/Transition;Landroid/content/Context;ILandroid/animation/TimeInterpolator;)Z

    .line 8
    if-eqz p2, :cond_0

    .line 10
    sget p2, Lk5/a$c;->K9:I

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    sget p2, Lk5/a$c;->Q9:I

    .line 15
    :goto_0
    invoke-static {p0, p1, p2}, Lcom/google/android/material/transition/platform/w;->r(Landroid/transition/Transition;Landroid/content/Context;I)Z

    .line 18
    iget-boolean p2, p0, Lcom/google/android/material/transition/platform/l;->c:Z

    .line 20
    if-nez p2, :cond_1

    .line 22
    sget p2, Lk5/a$c;->ha:I

    .line 24
    invoke-static {p0, p1, p2}, Lcom/google/android/material/transition/platform/w;->t(Landroid/transition/Transition;Landroid/content/Context;I)Z

    .line 27
    :cond_1
    return-void
.end method

.method static synthetic a(Lcom/google/android/material/transition/platform/l;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Lcom/google/android/material/transition/platform/l;->b:Z

    .line 3
    return p0
.end method

.method private b(Z)Lcom/google/android/material/transition/platform/l$f;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/transition/Transition;->getPathMotion()Landroid/transition/PathMotion;

    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Landroid/transition/ArcMotion;

    .line 7
    if-nez v1, :cond_1

    .line 9
    instance-of v0, v0, Lcom/google/android/material/transition/platform/k;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object v0, Lcom/google/android/material/transition/platform/l;->Y:Lcom/google/android/material/transition/platform/l$f;

    .line 16
    sget-object v1, Lcom/google/android/material/transition/platform/l;->Z:Lcom/google/android/material/transition/platform/l$f;

    .line 18
    invoke-direct {p0, p1, v0, v1}, Lcom/google/android/material/transition/platform/l;->B(ZLcom/google/android/material/transition/platform/l$f;Lcom/google/android/material/transition/platform/l$f;)Lcom/google/android/material/transition/platform/l$f;

    .line 21
    move-result-object p1

    .line 22
    return-object p1

    .line 23
    :cond_1
    :goto_0
    sget-object v0, Lcom/google/android/material/transition/platform/l;->p0:Lcom/google/android/material/transition/platform/l$f;

    .line 25
    sget-object v1, Lcom/google/android/material/transition/platform/l;->p1:Lcom/google/android/material/transition/platform/l$f;

    .line 27
    invoke-direct {p0, p1, v0, v1}, Lcom/google/android/material/transition/platform/l;->B(ZLcom/google/android/material/transition/platform/l$f;Lcom/google/android/material/transition/platform/l$f;)Lcom/google/android/material/transition/platform/l$f;

    .line 30
    move-result-object p1

    .line 31
    return-object p1
.end method

.method private static c(Landroid/view/View;Landroid/view/View;FF)Landroid/graphics/RectF;
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-static {p1}, Lcom/google/android/material/transition/platform/w;->h(Landroid/view/View;)Landroid/graphics/RectF;

    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0, p2, p3}, Landroid/graphics/RectF;->offset(FF)V

    .line 10
    return-object p0

    .line 11
    :cond_0
    new-instance p1, Landroid/graphics/RectF;

    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 16
    move-result p2

    .line 17
    int-to-float p2, p2

    .line 18
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 21
    move-result p0

    .line 22
    int-to-float p0, p0

    .line 23
    const/4 p3, 0x0

    .line 24
    invoke-direct {p1, p3, p3, p2, p0}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 27
    return-object p1
.end method

.method private static d(Landroid/view/View;Landroid/graphics/RectF;Lcom/google/android/material/shape/r;)Lcom/google/android/material/shape/r;
    .locals 0
    .param p0    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroid/graphics/RectF;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Lcom/google/android/material/shape/r;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p0, p2}, Lcom/google/android/material/transition/platform/l;->t(Landroid/view/View;Lcom/google/android/material/shape/r;)Lcom/google/android/material/shape/r;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0, p1}, Lcom/google/android/material/transition/platform/w;->c(Lcom/google/android/material/shape/r;Landroid/graphics/RectF;)Lcom/google/android/material/shape/r;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method private static e(Landroid/transition/TransitionValues;Landroid/view/View;ILcom/google/android/material/shape/r;)V
    .locals 2
    .param p0    # Landroid/transition/TransitionValues;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/d0;
        .end annotation
    .end param
    .param p3    # Lcom/google/android/material/shape/r;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    if-eq p2, v0, :cond_0

    .line 4
    iget-object p1, p0, Landroid/transition/TransitionValues;->view:Landroid/view/View;

    .line 6
    invoke-static {p1, p2}, Lcom/google/android/material/transition/platform/w;->g(Landroid/view/View;I)Landroid/view/View;

    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Landroid/transition/TransitionValues;->view:Landroid/view/View;

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    if-eqz p1, :cond_1

    .line 15
    iput-object p1, p0, Landroid/transition/TransitionValues;->view:Landroid/view/View;

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    iget-object p1, p0, Landroid/transition/TransitionValues;->view:Landroid/view/View;

    .line 20
    sget p2, Lk5/a$h;->m1:I

    .line 22
    invoke-virtual {p1, p2}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 25
    move-result-object p1

    .line 26
    instance-of p1, p1, Landroid/view/View;

    .line 28
    if-eqz p1, :cond_2

    .line 30
    iget-object p1, p0, Landroid/transition/TransitionValues;->view:Landroid/view/View;

    .line 32
    sget p2, Lk5/a$h;->m1:I

    .line 34
    invoke-virtual {p1, p2}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 37
    move-result-object p1

    .line 38
    check-cast p1, Landroid/view/View;

    .line 40
    iget-object p2, p0, Landroid/transition/TransitionValues;->view:Landroid/view/View;

    .line 42
    sget v0, Lk5/a$h;->m1:I

    .line 44
    const/4 v1, 0x0

    .line 45
    invoke-virtual {p2, v0, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 48
    iput-object p1, p0, Landroid/transition/TransitionValues;->view:Landroid/view/View;

    .line 50
    :cond_2
    :goto_0
    iget-object p1, p0, Landroid/transition/TransitionValues;->view:Landroid/view/View;

    .line 52
    invoke-virtual {p1}, Landroid/view/View;->isLaidOut()Z

    .line 55
    move-result p2

    .line 56
    if-nez p2, :cond_4

    .line 58
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 61
    move-result p2

    .line 62
    if-nez p2, :cond_4

    .line 64
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 67
    move-result p2

    .line 68
    if-eqz p2, :cond_3

    .line 70
    goto :goto_1

    .line 71
    :cond_3
    return-void

    .line 72
    :cond_4
    :goto_1
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 75
    move-result-object p2

    .line 76
    if-nez p2, :cond_5

    .line 78
    invoke-static {p1}, Lcom/google/android/material/transition/platform/w;->i(Landroid/view/View;)Landroid/graphics/RectF;

    .line 81
    move-result-object p2

    .line 82
    goto :goto_2

    .line 83
    :cond_5
    invoke-static {p1}, Lcom/google/android/material/transition/platform/w;->h(Landroid/view/View;)Landroid/graphics/RectF;

    .line 86
    move-result-object p2

    .line 87
    :goto_2
    iget-object v0, p0, Landroid/transition/TransitionValues;->values:Ljava/util/Map;

    .line 89
    const-string v1, "materialContainerTransition:bounds"

    .line 91
    invoke-interface {v0, v1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    iget-object p0, p0, Landroid/transition/TransitionValues;->values:Ljava/util/Map;

    .line 96
    invoke-static {p1, p2, p3}, Lcom/google/android/material/transition/platform/l;->d(Landroid/view/View;Landroid/graphics/RectF;Lcom/google/android/material/shape/r;)Lcom/google/android/material/shape/r;

    .line 99
    move-result-object p1

    .line 100
    const-string p2, "materialContainerTransition:shapeAppearance"

    .line 102
    invoke-interface {p0, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 105
    return-void
.end method

.method private static h(FLandroid/view/View;)F
    .locals 1

    .prologue
    .line 1
    const/high16 v0, -0x40800000    # -1.0f

    .line 3
    cmpl-float v0, p0, v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return p0

    .line 8
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getElevation()F

    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method private static t(Landroid/view/View;Lcom/google/android/material/shape/r;)Lcom/google/android/material/shape/r;
    .locals 2
    .param p0    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Lcom/google/android/material/shape/r;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    return-object p1

    .line 4
    :cond_0
    sget p1, Lk5/a$h;->m1:I

    .line 6
    invoke-virtual {p0, p1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 9
    move-result-object p1

    .line 10
    instance-of p1, p1, Lcom/google/android/material/shape/r;

    .line 12
    if-eqz p1, :cond_1

    .line 14
    sget p1, Lk5/a$h;->m1:I

    .line 16
    invoke-virtual {p0, p1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 19
    move-result-object p0

    .line 20
    check-cast p0, Lcom/google/android/material/shape/r;

    .line 22
    return-object p0

    .line 23
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 26
    move-result-object p1

    .line 27
    invoke-static {p1}, Lcom/google/android/material/transition/platform/l;->D(Landroid/content/Context;)I

    .line 30
    move-result v0

    .line 31
    const/4 v1, -0x1

    .line 32
    if-eq v0, v1, :cond_2

    .line 34
    const/4 p0, 0x0

    .line 35
    invoke-static {p1, v0, p0}, Lcom/google/android/material/shape/r;->h(Landroid/content/Context;II)Lcom/google/android/material/shape/r$b;

    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {p0}, Lcom/google/android/material/shape/r$b;->m()Lcom/google/android/material/shape/r;

    .line 42
    move-result-object p0

    .line 43
    return-object p0

    .line 44
    :cond_2
    instance-of p1, p0, Lcom/google/android/material/shape/v;

    .line 46
    if-eqz p1, :cond_3

    .line 48
    check-cast p0, Lcom/google/android/material/shape/v;

    .line 50
    invoke-interface {p0}, Lcom/google/android/material/shape/v;->f()Lcom/google/android/material/shape/r;

    .line 53
    move-result-object p0

    .line 54
    return-object p0

    .line 55
    :cond_3
    new-instance p0, Lcom/google/android/material/shape/r$b;

    .line 57
    invoke-direct {p0}, Lcom/google/android/material/shape/r$b;-><init>()V

    .line 60
    invoke-virtual {p0}, Lcom/google/android/material/shape/r$b;->m()Lcom/google/android/material/shape/r;

    .line 63
    move-result-object p0

    .line 64
    return-object p0
.end method


# virtual methods
.method public A()I
    .locals 1
    .annotation build Landroidx/annotation/d0;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/transition/platform/l;->f:I

    .line 3
    return v0
.end method

.method public C()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/transition/platform/l;->l:I

    .line 3
    return v0
.end method

.method public E()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/transition/platform/l;->a:Z

    .line 3
    return v0
.end method

.method public G()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/transition/platform/l;->w:Z

    .line 3
    return v0
.end method

.method public J()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/transition/platform/l;->b:Z

    .line 3
    return v0
.end method

.method public L(I)V
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/transition/platform/l;->h:I

    .line 3
    iput p1, p0, Lcom/google/android/material/transition/platform/l;->i:I

    .line 5
    iput p1, p0, Lcom/google/android/material/transition/platform/l;->j:I

    .line 7
    return-void
.end method

.method public M(I)V
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/transition/platform/l;->h:I

    .line 3
    return-void
.end method

.method public N(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/transition/platform/l;->a:Z

    .line 3
    return-void
.end method

.method public O(I)V
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/d0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/transition/platform/l;->e:I

    .line 3
    return-void
.end method

.method public P(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/transition/platform/l;->w:Z

    .line 3
    return-void
.end method

.method public Q(I)V
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/transition/platform/l;->j:I

    .line 3
    return-void
.end method

.method public R(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/transition/platform/l;->y:F

    .line 3
    return-void
.end method

.method public S(Lcom/google/android/material/shape/r;)V
    .locals 0
    .param p1    # Lcom/google/android/material/shape/r;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/transition/platform/l;->r:Lcom/google/android/material/shape/r;

    .line 3
    return-void
.end method

.method public T(Landroid/view/View;)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/transition/platform/l;->p:Landroid/view/View;

    .line 3
    return-void
.end method

.method public U(I)V
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/d0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/transition/platform/l;->g:I

    .line 3
    return-void
.end method

.method public V(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/transition/platform/l;->m:I

    .line 3
    return-void
.end method

.method public W(Lcom/google/android/material/transition/platform/l$e;)V
    .locals 0
    .param p1    # Lcom/google/android/material/transition/platform/l$e;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/transition/platform/l;->s:Lcom/google/android/material/transition/platform/l$e;

    .line 3
    return-void
.end method

.method public X(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/transition/platform/l;->n:I

    .line 3
    return-void
.end method

.method public Y(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/transition/platform/l;->b:Z

    .line 3
    return-void
.end method

.method public Z(Lcom/google/android/material/transition/platform/l$e;)V
    .locals 0
    .param p1    # Lcom/google/android/material/transition/platform/l$e;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/transition/platform/l;->u:Lcom/google/android/material/transition/platform/l$e;

    .line 3
    return-void
.end method

.method public a0(Lcom/google/android/material/transition/platform/l$e;)V
    .locals 0
    .param p1    # Lcom/google/android/material/transition/platform/l$e;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/transition/platform/l;->t:Lcom/google/android/material/transition/platform/l$e;

    .line 3
    return-void
.end method

.method public b0(I)V
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/transition/platform/l;->k:I

    .line 3
    return-void
.end method

.method public c0(Lcom/google/android/material/transition/platform/l$e;)V
    .locals 0
    .param p1    # Lcom/google/android/material/transition/platform/l$e;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/transition/platform/l;->v:Lcom/google/android/material/transition/platform/l$e;

    .line 3
    return-void
.end method

.method public captureEndValues(Landroid/transition/TransitionValues;)V
    .locals 3
    .param p1    # Landroid/transition/TransitionValues;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/transition/platform/l;->p:Landroid/view/View;

    .line 3
    iget v1, p0, Lcom/google/android/material/transition/platform/l;->g:I

    .line 5
    iget-object v2, p0, Lcom/google/android/material/transition/platform/l;->r:Lcom/google/android/material/shape/r;

    .line 7
    invoke-static {p1, v0, v1, v2}, Lcom/google/android/material/transition/platform/l;->e(Landroid/transition/TransitionValues;Landroid/view/View;ILcom/google/android/material/shape/r;)V

    .line 10
    return-void
.end method

.method public captureStartValues(Landroid/transition/TransitionValues;)V
    .locals 3
    .param p1    # Landroid/transition/TransitionValues;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/transition/platform/l;->o:Landroid/view/View;

    .line 3
    iget v1, p0, Lcom/google/android/material/transition/platform/l;->f:I

    .line 5
    iget-object v2, p0, Lcom/google/android/material/transition/platform/l;->q:Lcom/google/android/material/shape/r;

    .line 7
    invoke-static {p1, v0, v1, v2}, Lcom/google/android/material/transition/platform/l;->e(Landroid/transition/TransitionValues;Landroid/view/View;ILcom/google/android/material/shape/r;)V

    .line 10
    return-void
.end method

.method public createAnimator(Landroid/view/ViewGroup;Landroid/transition/TransitionValues;Landroid/transition/TransitionValues;)Landroid/animation/Animator;
    .locals 27
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/transition/TransitionValues;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Landroid/transition/TransitionValues;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v0, p2

    .line 5
    move-object/from16 v2, p3

    .line 7
    const/4 v3, 0x0

    .line 8
    if-eqz v0, :cond_6

    .line 10
    if-nez v2, :cond_0

    .line 12
    goto/16 :goto_2

    .line 14
    :cond_0
    iget-object v4, v0, Landroid/transition/TransitionValues;->values:Ljava/util/Map;

    .line 16
    const-string v5, "materialContainerTransition:bounds"

    .line 18
    invoke-interface {v4, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    move-result-object v4

    .line 22
    move-object v9, v4

    .line 23
    check-cast v9, Landroid/graphics/RectF;

    .line 25
    iget-object v4, v0, Landroid/transition/TransitionValues;->values:Ljava/util/Map;

    .line 27
    const-string v6, "materialContainerTransition:shapeAppearance"

    .line 29
    invoke-interface {v4, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    move-result-object v4

    .line 33
    move-object v10, v4

    .line 34
    check-cast v10, Lcom/google/android/material/shape/r;

    .line 36
    if-eqz v9, :cond_6

    .line 38
    if-nez v10, :cond_1

    .line 40
    goto/16 :goto_2

    .line 42
    :cond_1
    iget-object v4, v2, Landroid/transition/TransitionValues;->values:Ljava/util/Map;

    .line 44
    invoke-interface {v4, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    move-result-object v4

    .line 48
    move-object v13, v4

    .line 49
    check-cast v13, Landroid/graphics/RectF;

    .line 51
    iget-object v4, v2, Landroid/transition/TransitionValues;->values:Ljava/util/Map;

    .line 53
    invoke-interface {v4, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    move-result-object v4

    .line 57
    move-object v14, v4

    .line 58
    check-cast v14, Lcom/google/android/material/shape/r;

    .line 60
    if-eqz v13, :cond_6

    .line 62
    if-nez v14, :cond_2

    .line 64
    goto/16 :goto_2

    .line 66
    :cond_2
    iget-object v4, v0, Landroid/transition/TransitionValues;->view:Landroid/view/View;

    .line 68
    iget-object v12, v2, Landroid/transition/TransitionValues;->view:Landroid/view/View;

    .line 70
    invoke-virtual {v12}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 73
    move-result-object v0

    .line 74
    if-eqz v0, :cond_3

    .line 76
    move-object v0, v12

    .line 77
    goto :goto_0

    .line 78
    :cond_3
    move-object v0, v4

    .line 79
    :goto_0
    iget v2, v1, Lcom/google/android/material/transition/platform/l;->e:I

    .line 81
    invoke-virtual {v0}, Landroid/view/View;->getId()I

    .line 84
    move-result v5

    .line 85
    if-ne v2, v5, :cond_4

    .line 87
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 90
    move-result-object v2

    .line 91
    check-cast v2, Landroid/view/View;

    .line 93
    move-object v3, v0

    .line 94
    goto :goto_1

    .line 95
    :cond_4
    iget v2, v1, Lcom/google/android/material/transition/platform/l;->e:I

    .line 97
    invoke-static {v0, v2}, Lcom/google/android/material/transition/platform/w;->f(Landroid/view/View;I)Landroid/view/View;

    .line 100
    move-result-object v2

    .line 101
    :goto_1
    invoke-static {v2}, Lcom/google/android/material/transition/platform/w;->h(Landroid/view/View;)Landroid/graphics/RectF;

    .line 104
    move-result-object v5

    .line 105
    iget v6, v5, Landroid/graphics/RectF;->left:F

    .line 107
    neg-float v6, v6

    .line 108
    iget v5, v5, Landroid/graphics/RectF;->top:F

    .line 110
    neg-float v5, v5

    .line 111
    invoke-static {v2, v3, v6, v5}, Lcom/google/android/material/transition/platform/l;->c(Landroid/view/View;Landroid/view/View;FF)Landroid/graphics/RectF;

    .line 114
    move-result-object v3

    .line 115
    invoke-virtual {v9, v6, v5}, Landroid/graphics/RectF;->offset(FF)V

    .line 118
    invoke-virtual {v13, v6, v5}, Landroid/graphics/RectF;->offset(FF)V

    .line 121
    invoke-direct {v1, v9, v13}, Lcom/google/android/material/transition/platform/l;->H(Landroid/graphics/RectF;Landroid/graphics/RectF;)Z

    .line 124
    move-result v5

    .line 125
    iget-boolean v6, v1, Lcom/google/android/material/transition/platform/l;->d:Z

    .line 127
    if-nez v6, :cond_5

    .line 129
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 132
    move-result-object v0

    .line 133
    invoke-direct {v1, v0, v5}, Lcom/google/android/material/transition/platform/l;->K(Landroid/content/Context;Z)V

    .line 136
    :cond_5
    new-instance v6, Lcom/google/android/material/transition/platform/l$h;

    .line 138
    invoke-virtual {v1}, Landroid/transition/Transition;->getPathMotion()Landroid/transition/PathMotion;

    .line 141
    move-result-object v7

    .line 142
    iget v0, v1, Lcom/google/android/material/transition/platform/l;->x:F

    .line 144
    invoke-static {v0, v4}, Lcom/google/android/material/transition/platform/l;->h(FLandroid/view/View;)F

    .line 147
    move-result v11

    .line 148
    iget v0, v1, Lcom/google/android/material/transition/platform/l;->y:F

    .line 150
    invoke-static {v0, v12}, Lcom/google/android/material/transition/platform/l;->h(FLandroid/view/View;)F

    .line 153
    move-result v15

    .line 154
    iget v0, v1, Lcom/google/android/material/transition/platform/l;->h:I

    .line 156
    iget v8, v1, Lcom/google/android/material/transition/platform/l;->i:I

    .line 158
    move/from16 v16, v0

    .line 160
    iget v0, v1, Lcom/google/android/material/transition/platform/l;->j:I

    .line 162
    move/from16 v18, v0

    .line 164
    iget v0, v1, Lcom/google/android/material/transition/platform/l;->k:I

    .line 166
    move/from16 v19, v0

    .line 168
    iget-boolean v0, v1, Lcom/google/android/material/transition/platform/l;->w:Z

    .line 170
    move/from16 v21, v0

    .line 172
    iget v0, v1, Lcom/google/android/material/transition/platform/l;->m:I

    .line 174
    invoke-static {v0, v5}, Lcom/google/android/material/transition/platform/b;->a(IZ)Lcom/google/android/material/transition/platform/a;

    .line 177
    move-result-object v22

    .line 178
    iget v0, v1, Lcom/google/android/material/transition/platform/l;->n:I

    .line 180
    invoke-static {v0, v5, v9, v13}, Lcom/google/android/material/transition/platform/g;->a(IZLandroid/graphics/RectF;Landroid/graphics/RectF;)Lcom/google/android/material/transition/platform/f;

    .line 183
    move-result-object v23

    .line 184
    invoke-direct {v1, v5}, Lcom/google/android/material/transition/platform/l;->b(Z)Lcom/google/android/material/transition/platform/l$f;

    .line 187
    move-result-object v24

    .line 188
    iget-boolean v0, v1, Lcom/google/android/material/transition/platform/l;->a:Z

    .line 190
    const/16 v26, 0x0

    .line 192
    move/from16 v25, v0

    .line 194
    move/from16 v20, v5

    .line 196
    move/from16 v17, v8

    .line 198
    move-object v8, v4

    .line 199
    invoke-direct/range {v6 .. v26}, Lcom/google/android/material/transition/platform/l$h;-><init>(Landroid/transition/PathMotion;Landroid/view/View;Landroid/graphics/RectF;Lcom/google/android/material/shape/r;FLandroid/view/View;Landroid/graphics/RectF;Lcom/google/android/material/shape/r;FIIIIZZLcom/google/android/material/transition/platform/a;Lcom/google/android/material/transition/platform/f;Lcom/google/android/material/transition/platform/l$f;ZLcom/google/android/material/transition/platform/l$a;)V

    .line 202
    iget v0, v3, Landroid/graphics/RectF;->left:F

    .line 204
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 207
    move-result v0

    .line 208
    iget v5, v3, Landroid/graphics/RectF;->top:F

    .line 210
    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    .line 213
    move-result v5

    .line 214
    iget v7, v3, Landroid/graphics/RectF;->right:F

    .line 216
    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    .line 219
    move-result v7

    .line 220
    iget v3, v3, Landroid/graphics/RectF;->bottom:F

    .line 222
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 225
    move-result v3

    .line 226
    invoke-virtual {v6, v0, v5, v7, v3}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 229
    const/4 v0, 0x2

    .line 230
    new-array v0, v0, [F

    .line 232
    fill-array-data v0, :array_0

    .line 235
    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 238
    move-result-object v7

    .line 239
    new-instance v0, Lcom/google/android/material/transition/platform/l$a;

    .line 241
    invoke-direct {v0, v1, v6}, Lcom/google/android/material/transition/platform/l$a;-><init>(Lcom/google/android/material/transition/platform/l;Lcom/google/android/material/transition/platform/l$h;)V

    .line 244
    invoke-virtual {v7, v0}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 247
    new-instance v0, Lcom/google/android/material/transition/platform/l$b;

    .line 249
    move-object v3, v6

    .line 250
    move-object v5, v12

    .line 251
    invoke-direct/range {v0 .. v5}, Lcom/google/android/material/transition/platform/l$b;-><init>(Lcom/google/android/material/transition/platform/l;Landroid/view/View;Lcom/google/android/material/transition/platform/l$h;Landroid/view/View;Landroid/view/View;)V

    .line 254
    invoke-virtual {v1, v0}, Landroid/transition/Transition;->addListener(Landroid/transition/Transition$TransitionListener;)Landroid/transition/Transition;

    .line 257
    return-object v7

    .line 258
    :cond_6
    :goto_2
    return-object v3

    .line 232
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public d0(I)V
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/transition/platform/l;->i:I

    .line 3
    return-void
.end method

.method public e0(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/transition/platform/l;->x:F

    .line 3
    return-void
.end method

.method public f()I
    .locals 1
    .annotation build Landroidx/annotation/l;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/transition/platform/l;->h:I

    .line 3
    return v0
.end method

.method public f0(Lcom/google/android/material/shape/r;)V
    .locals 0
    .param p1    # Lcom/google/android/material/shape/r;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/transition/platform/l;->q:Lcom/google/android/material/shape/r;

    .line 3
    return-void
.end method

.method public g()I
    .locals 1
    .annotation build Landroidx/annotation/d0;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/transition/platform/l;->e:I

    .line 3
    return v0
.end method

.method public g0(Landroid/view/View;)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/transition/platform/l;->o:Landroid/view/View;

    .line 3
    return-void
.end method

.method public getTransitionProperties()[Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/material/transition/platform/l;->X:[Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public h0(I)V
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/d0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/transition/platform/l;->f:I

    .line 3
    return-void
.end method

.method public i()I
    .locals 1
    .annotation build Landroidx/annotation/l;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/transition/platform/l;->j:I

    .line 3
    return v0
.end method

.method public i0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/transition/platform/l;->l:I

    .line 3
    return-void
.end method

.method public j()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/transition/platform/l;->y:F

    .line 3
    return v0
.end method

.method public k()Lcom/google/android/material/shape/r;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/transition/platform/l;->r:Lcom/google/android/material/shape/r;

    .line 3
    return-object v0
.end method

.method public l()Landroid/view/View;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/transition/platform/l;->p:Landroid/view/View;

    .line 3
    return-object v0
.end method

.method public m()I
    .locals 1
    .annotation build Landroidx/annotation/d0;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/transition/platform/l;->g:I

    .line 3
    return v0
.end method

.method public n()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/transition/platform/l;->m:I

    .line 3
    return v0
.end method

.method public o()Lcom/google/android/material/transition/platform/l$e;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/transition/platform/l;->s:Lcom/google/android/material/transition/platform/l$e;

    .line 3
    return-object v0
.end method

.method public p()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/transition/platform/l;->n:I

    .line 3
    return v0
.end method

.method public q()Lcom/google/android/material/transition/platform/l$e;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/transition/platform/l;->u:Lcom/google/android/material/transition/platform/l$e;

    .line 3
    return-object v0
.end method

.method public r()Lcom/google/android/material/transition/platform/l$e;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/transition/platform/l;->t:Lcom/google/android/material/transition/platform/l$e;

    .line 3
    return-object v0
.end method

.method public s()I
    .locals 1
    .annotation build Landroidx/annotation/l;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/transition/platform/l;->k:I

    .line 3
    return v0
.end method

.method public setPathMotion(Landroid/transition/PathMotion;)V
    .locals 0
    .param p1    # Landroid/transition/PathMotion;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroid/transition/Transition;->setPathMotion(Landroid/transition/PathMotion;)V

    .line 4
    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lcom/google/android/material/transition/platform/l;->c:Z

    .line 7
    return-void
.end method

.method public u()Lcom/google/android/material/transition/platform/l$e;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/transition/platform/l;->v:Lcom/google/android/material/transition/platform/l$e;

    .line 3
    return-object v0
.end method

.method public v()I
    .locals 1
    .annotation build Landroidx/annotation/l;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/transition/platform/l;->i:I

    .line 3
    return v0
.end method

.method public w()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/transition/platform/l;->x:F

    .line 3
    return v0
.end method

.method public x()Lcom/google/android/material/shape/r;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/transition/platform/l;->q:Lcom/google/android/material/shape/r;

    .line 3
    return-object v0
.end method

.method public y()Landroid/view/View;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/transition/platform/l;->o:Landroid/view/View;

    .line 3
    return-object v0
.end method
