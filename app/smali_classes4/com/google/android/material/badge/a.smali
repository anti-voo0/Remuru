.class public Lcom/google/android/material/badge/a;
.super Landroid/graphics/drawable/Drawable;
.source "BadgeDrawable.java"

# interfaces
.implements Lcom/google/android/material/internal/z$b;


# annotations
.annotation build Landroidx/annotation/s0;
    markerClass = {
        Lcom/google/android/material/badge/d;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/badge/a$a;
    }
.end annotation


# static fields
.field static final A:I = -0x1

.field public static final B:I = -0x2

.field private static final C:F = 0.3f

.field private static final n:Ljava/lang/String;

.field public static final o:I = 0x800035

.field public static final p:I = 0x800033

.field public static final q:I = 0x800055
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final r:I = 0x800053
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field private static final s:I
    .annotation build Landroidx/annotation/h1;
    .end annotation
.end field

.field private static final t:I
    .annotation build Landroidx/annotation/f;
    .end annotation
.end field

.field static final u:Ljava/lang/String;

.field static final v:Ljava/lang/String;

.field static final w:I = 0x0

.field static final x:I = 0x1

.field public static final y:I = 0x0

.field public static final z:I = 0x1


# instance fields
.field private final a:Ljava/lang/ref/WeakReference;
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Lcom/google/android/material/shape/k;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private final c:Lcom/google/android/material/internal/z;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private final d:Landroid/graphics/Rect;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private final e:Lcom/google/android/material/badge/BadgeState;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private f:F

.field private g:F

.field private h:I

.field private i:F

.field private j:F

.field private k:F

.field private l:Ljava/lang/ref/WeakReference;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field private m:Ljava/lang/ref/WeakReference;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/widget/FrameLayout;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "+"

    sput-object v0, Lcom/google/android/material/badge/a;->u:Ljava/lang/String;

    const-string v0, "\u2026"

    sput-object v0, Lcom/google/android/material/badge/a;->v:Ljava/lang/String;

    const-string v0, "Badge"

    sput-object v0, Lcom/google/android/material/badge/a;->n:Ljava/lang/String;

    .line 1
    sget v0, Lk5/a$n;->Wi:I

    .line 3
    sput v0, Lcom/google/android/material/badge/a;->s:I

    .line 5
    sget v0, Lk5/a$c;->z:I

    .line 7
    sput v0, Lcom/google/android/material/badge/a;->t:I

    .line 9
    return-void
.end method

.method private constructor <init>(Landroid/content/Context;IIILcom/google/android/material/badge/BadgeState$State;)V
    .locals 8
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/o1;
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
    .param p5    # Lcom/google/android/material/badge/BadgeState$State;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    .line 4
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 6
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 9
    iput-object v0, p0, Lcom/google/android/material/badge/a;->a:Ljava/lang/ref/WeakReference;

    .line 11
    invoke-static {p1}, Lcom/google/android/material/internal/c0;->c(Landroid/content/Context;)V

    .line 14
    new-instance v0, Landroid/graphics/Rect;

    .line 16
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 19
    iput-object v0, p0, Lcom/google/android/material/badge/a;->d:Landroid/graphics/Rect;

    .line 21
    new-instance v0, Lcom/google/android/material/internal/z;

    .line 23
    invoke-direct {v0, p0}, Lcom/google/android/material/internal/z;-><init>(Lcom/google/android/material/internal/z$b;)V

    .line 26
    iput-object v0, p0, Lcom/google/android/material/badge/a;->c:Lcom/google/android/material/internal/z;

    .line 28
    invoke-virtual {v0}, Lcom/google/android/material/internal/z;->g()Landroid/text/TextPaint;

    .line 31
    move-result-object v0

    .line 32
    sget-object v1, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    .line 34
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 37
    new-instance v2, Lcom/google/android/material/badge/BadgeState;

    .line 39
    move-object v3, p1

    .line 40
    move v4, p2

    .line 41
    move v5, p3

    .line 42
    move v6, p4

    .line 43
    move-object v7, p5

    .line 44
    invoke-direct/range {v2 .. v7}, Lcom/google/android/material/badge/BadgeState;-><init>(Landroid/content/Context;IIILcom/google/android/material/badge/BadgeState$State;)V

    .line 47
    iput-object v2, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 49
    new-instance p1, Lcom/google/android/material/shape/k;

    .line 51
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->S()Z

    .line 54
    move-result p2

    .line 55
    if-eqz p2, :cond_0

    .line 57
    invoke-virtual {v2}, Lcom/google/android/material/badge/BadgeState;->o()I

    .line 60
    move-result p2

    .line 61
    goto :goto_0

    .line 62
    :cond_0
    invoke-virtual {v2}, Lcom/google/android/material/badge/BadgeState;->k()I

    .line 65
    move-result p2

    .line 66
    :goto_0
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->S()Z

    .line 69
    move-result p3

    .line 70
    if-eqz p3, :cond_1

    .line 72
    invoke-virtual {v2}, Lcom/google/android/material/badge/BadgeState;->n()I

    .line 75
    move-result p3

    .line 76
    goto :goto_1

    .line 77
    :cond_1
    invoke-virtual {v2}, Lcom/google/android/material/badge/BadgeState;->j()I

    .line 80
    move-result p3

    .line 81
    :goto_1
    invoke-static {v3, p2, p3}, Lcom/google/android/material/shape/r;->h(Landroid/content/Context;II)Lcom/google/android/material/shape/r$b;

    .line 84
    move-result-object p2

    .line 85
    invoke-virtual {p2}, Lcom/google/android/material/shape/r$b;->m()Lcom/google/android/material/shape/r;

    .line 88
    move-result-object p2

    .line 89
    invoke-direct {p1, p2}, Lcom/google/android/material/shape/k;-><init>(Lcom/google/android/material/shape/r;)V

    .line 92
    iput-object p1, p0, Lcom/google/android/material/badge/a;->b:Lcom/google/android/material/shape/k;

    .line 94
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->g0()V

    .line 97
    return-void
.end method

.method private A(F)F
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/badge/a;->f:F

    .line 3
    iget v1, p0, Lcom/google/android/material/badge/a;->j:F

    .line 5
    sub-float/2addr v0, v1

    .line 6
    add-float/2addr v0, p1

    .line 7
    return v0
.end method

.method private E()Ljava/lang/String;
    .locals 4
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/badge/a;->h:I

    .line 3
    const/4 v1, -0x2

    .line 4
    if-eq v0, v1, :cond_2

    .line 6
    invoke-virtual {p0}, Lcom/google/android/material/badge/a;->D()I

    .line 9
    move-result v0

    .line 10
    iget v1, p0, Lcom/google/android/material/badge/a;->h:I

    .line 12
    if-gt v0, v1, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/badge/a;->a:Ljava/lang/ref/WeakReference;

    .line 17
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Landroid/content/Context;

    .line 23
    if-nez v0, :cond_1

    .line 25
    const-string v0, ""

    .line 27
    return-object v0

    .line 28
    :cond_1
    iget-object v1, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 30
    invoke-virtual {v1}, Lcom/google/android/material/badge/BadgeState;->z()Ljava/util/Locale;

    .line 33
    move-result-object v1

    .line 34
    sget v2, Lk5/a$m;->K0:I

    .line 36
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 39
    move-result-object v0

    .line 40
    iget v2, p0, Lcom/google/android/material/badge/a;->h:I

    .line 42
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    move-result-object v2

    .line 46
    const-string v3, "+"

    .line 48
    filled-new-array {v2, v3}, [Ljava/lang/Object;

    .line 51
    move-result-object v2

    .line 52
    invoke-static {v1, v0, v2}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 55
    move-result-object v0

    .line 56
    return-object v0

    .line 57
    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 59
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->z()Ljava/util/Locale;

    .line 62
    move-result-object v0

    .line 63
    invoke-static {v0}, Ljava/text/NumberFormat;->getInstance(Ljava/util/Locale;)Ljava/text/NumberFormat;

    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {p0}, Lcom/google/android/material/badge/a;->D()I

    .line 70
    move-result v1

    .line 71
    int-to-long v1, v1

    .line 72
    invoke-virtual {v0, v1, v2}, Ljava/text/NumberFormat;->format(J)Ljava/lang/String;

    .line 75
    move-result-object v0

    .line 76
    return-object v0
.end method

.method private F()Ljava/lang/String;
    .locals 4
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->s()I

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_3

    .line 10
    iget-object v0, p0, Lcom/google/android/material/badge/a;->a:Ljava/lang/ref/WeakReference;

    .line 12
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Landroid/content/Context;

    .line 18
    if-nez v0, :cond_0

    .line 20
    return-object v1

    .line 21
    :cond_0
    iget v1, p0, Lcom/google/android/material/badge/a;->h:I

    .line 23
    const/4 v2, -0x2

    .line 24
    if-eq v1, v2, :cond_2

    .line 26
    invoke-virtual {p0}, Lcom/google/android/material/badge/a;->D()I

    .line 29
    move-result v1

    .line 30
    iget v2, p0, Lcom/google/android/material/badge/a;->h:I

    .line 32
    if-gt v1, v2, :cond_1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    iget-object v1, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 37
    invoke-virtual {v1}, Lcom/google/android/material/badge/BadgeState;->p()I

    .line 40
    move-result v1

    .line 41
    iget v2, p0, Lcom/google/android/material/badge/a;->h:I

    .line 43
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 46
    move-result-object v2

    .line 47
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 54
    move-result-object v0

    .line 55
    return-object v0

    .line 56
    :cond_2
    :goto_0
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 59
    move-result-object v0

    .line 60
    iget-object v1, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 62
    invoke-virtual {v1}, Lcom/google/android/material/badge/BadgeState;->s()I

    .line 65
    move-result v1

    .line 66
    invoke-virtual {p0}, Lcom/google/android/material/badge/a;->D()I

    .line 69
    move-result v2

    .line 70
    invoke-virtual {p0}, Lcom/google/android/material/badge/a;->D()I

    .line 73
    move-result v3

    .line 74
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 77
    move-result-object v3

    .line 78
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 81
    move-result-object v3

    .line 82
    invoke-virtual {v0, v1, v2, v3}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 85
    move-result-object v0

    .line 86
    return-object v0

    .line 87
    :cond_3
    return-object v1
.end method

.method private G(FF)F
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/badge/a;->f:F

    .line 3
    iget v1, p0, Lcom/google/android/material/badge/a;->j:F

    .line 5
    add-float/2addr v0, v1

    .line 6
    sub-float/2addr v0, p1

    .line 7
    add-float/2addr v0, p2

    .line 8
    return v0
.end method

.method private J()Ljava/lang/String;
    .locals 4
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/badge/a;->I()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/google/android/material/badge/a;->B()I

    .line 8
    move-result v1

    .line 9
    const/4 v2, -0x2

    .line 10
    if-ne v1, v2, :cond_0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    if-eqz v0, :cond_2

    .line 15
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 18
    move-result v2

    .line 19
    if-le v2, v1, :cond_2

    .line 21
    iget-object v2, p0, Lcom/google/android/material/badge/a;->a:Ljava/lang/ref/WeakReference;

    .line 23
    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Landroid/content/Context;

    .line 29
    if-nez v2, :cond_1

    .line 31
    const-string v0, ""

    .line 33
    return-object v0

    .line 34
    :cond_1
    add-int/lit8 v1, v1, -0x1

    .line 36
    const/4 v3, 0x0

    .line 37
    invoke-virtual {v0, v3, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 40
    move-result-object v0

    .line 41
    sget v1, Lk5/a$m;->y:I

    .line 43
    invoke-virtual {v2, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 46
    move-result-object v1

    .line 47
    const-string v2, "\u2026"

    .line 49
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 52
    move-result-object v0

    .line 53
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 56
    move-result-object v0

    .line 57
    :cond_2
    :goto_0
    return-object v0
.end method

.method private K()Ljava/lang/CharSequence;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->q()Ljava/lang/CharSequence;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    return-object v0

    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/badge/a;->I()Ljava/lang/String;

    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method private L(F)F
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/badge/a;->g:F

    .line 3
    iget v1, p0, Lcom/google/android/material/badge/a;->k:F

    .line 5
    sub-float/2addr v0, v1

    .line 6
    add-float/2addr v0, p1

    .line 7
    return v0
.end method

.method private M()I
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->S()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 9
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->t()I

    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 16
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->u()I

    .line 19
    move-result v0

    .line 20
    :goto_0
    iget-object v1, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 22
    iget v1, v1, Lcom/google/android/material/badge/BadgeState;->k:I

    .line 24
    const/4 v2, 0x1

    .line 25
    if-ne v1, v2, :cond_2

    .line 27
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->S()Z

    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_1

    .line 33
    iget-object v1, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 35
    iget v1, v1, Lcom/google/android/material/badge/BadgeState;->j:I

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    iget-object v1, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 40
    iget v1, v1, Lcom/google/android/material/badge/BadgeState;->i:I

    .line 42
    :goto_1
    add-int/2addr v0, v1

    .line 43
    :cond_2
    iget-object v1, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 45
    invoke-virtual {v1}, Lcom/google/android/material/badge/BadgeState;->d()I

    .line 48
    move-result v1

    .line 49
    add-int/2addr v0, v1

    .line 50
    return v0
.end method

.method private static M0(Landroid/view/View;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroid/view/ViewGroup;

    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 11
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    .line 14
    return-void
.end method

.method private N()I
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->E()I

    .line 6
    move-result v0

    .line 7
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->S()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 15
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->D()I

    .line 18
    move-result v0

    .line 19
    iget-object v1, p0, Lcom/google/android/material/badge/a;->a:Ljava/lang/ref/WeakReference;

    .line 21
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Landroid/content/Context;

    .line 27
    if-eqz v1, :cond_0

    .line 29
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 36
    move-result-object v1

    .line 37
    iget v1, v1, Landroid/content/res/Configuration;->fontScale:F

    .line 39
    const/high16 v2, 0x3f800000    # 1.0f

    .line 41
    sub-float/2addr v1, v2

    .line 42
    const/4 v3, 0x0

    .line 43
    const v4, 0x3e99999a    # 0.3f

    .line 46
    invoke-static {v3, v2, v4, v2, v1}, Lcom/google/android/material/animation/c;->b(FFFFF)F

    .line 49
    move-result v1

    .line 50
    iget-object v2, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 52
    invoke-virtual {v2}, Lcom/google/android/material/badge/BadgeState;->v()I

    .line 55
    move-result v2

    .line 56
    sub-int v2, v0, v2

    .line 58
    invoke-static {v0, v2, v1}, Lcom/google/android/material/animation/c;->c(IIF)I

    .line 61
    move-result v0

    .line 62
    :cond_0
    iget-object v1, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 64
    iget v1, v1, Lcom/google/android/material/badge/BadgeState;->k:I

    .line 66
    if-nez v1, :cond_1

    .line 68
    iget v1, p0, Lcom/google/android/material/badge/a;->k:F

    .line 70
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 73
    move-result v1

    .line 74
    sub-int/2addr v0, v1

    .line 75
    :cond_1
    iget-object v1, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 77
    invoke-virtual {v1}, Lcom/google/android/material/badge/BadgeState;->e()I

    .line 80
    move-result v1

    .line 81
    add-int/2addr v0, v1

    .line 82
    return v0
.end method

.method private Q0()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->a:Ljava/lang/ref/WeakReference;

    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/content/Context;

    .line 9
    iget-object v1, p0, Lcom/google/android/material/badge/a;->l:Ljava/lang/ref/WeakReference;

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_0

    .line 14
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Landroid/view/View;

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object v1, v2

    .line 22
    :goto_0
    if-eqz v0, :cond_5

    .line 24
    if-nez v1, :cond_1

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    new-instance v0, Landroid/graphics/Rect;

    .line 29
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 32
    iget-object v3, p0, Lcom/google/android/material/badge/a;->d:Landroid/graphics/Rect;

    .line 34
    invoke-virtual {v0, v3}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    .line 37
    new-instance v3, Landroid/graphics/Rect;

    .line 39
    invoke-direct {v3}, Landroid/graphics/Rect;-><init>()V

    .line 42
    invoke-virtual {v1, v3}, Landroid/view/View;->getDrawingRect(Landroid/graphics/Rect;)V

    .line 45
    iget-object v4, p0, Lcom/google/android/material/badge/a;->m:Ljava/lang/ref/WeakReference;

    .line 47
    if-eqz v4, :cond_2

    .line 49
    invoke-virtual {v4}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 52
    move-result-object v2

    .line 53
    check-cast v2, Landroid/view/ViewGroup;

    .line 55
    :cond_2
    if-eqz v2, :cond_3

    .line 57
    invoke-virtual {v2, v1, v3}, Landroid/view/ViewGroup;->offsetDescendantRectToMyCoords(Landroid/view/View;Landroid/graphics/Rect;)V

    .line 60
    :cond_3
    invoke-direct {p0, v3, v1}, Lcom/google/android/material/badge/a;->d(Landroid/graphics/Rect;Landroid/view/View;)V

    .line 63
    iget-object v1, p0, Lcom/google/android/material/badge/a;->d:Landroid/graphics/Rect;

    .line 65
    iget v2, p0, Lcom/google/android/material/badge/a;->f:F

    .line 67
    iget v3, p0, Lcom/google/android/material/badge/a;->g:F

    .line 69
    iget v4, p0, Lcom/google/android/material/badge/a;->j:F

    .line 71
    iget v5, p0, Lcom/google/android/material/badge/a;->k:F

    .line 73
    invoke-static {v1, v2, v3, v4, v5}, Lcom/google/android/material/badge/c;->q(Landroid/graphics/Rect;FFFF)V

    .line 76
    iget v1, p0, Lcom/google/android/material/badge/a;->i:F

    .line 78
    const/high16 v2, -0x40800000    # -1.0f

    .line 80
    cmpl-float v2, v1, v2

    .line 82
    if-eqz v2, :cond_4

    .line 84
    iget-object v2, p0, Lcom/google/android/material/badge/a;->b:Lcom/google/android/material/shape/k;

    .line 86
    invoke-virtual {v2, v1}, Lcom/google/android/material/shape/k;->y0(F)V

    .line 89
    :cond_4
    iget-object v1, p0, Lcom/google/android/material/badge/a;->d:Landroid/graphics/Rect;

    .line 91
    invoke-virtual {v0, v1}, Landroid/graphics/Rect;->equals(Ljava/lang/Object;)Z

    .line 94
    move-result v0

    .line 95
    if-nez v0, :cond_5

    .line 97
    iget-object v0, p0, Lcom/google/android/material/badge/a;->b:Lcom/google/android/material/shape/k;

    .line 99
    iget-object v1, p0, Lcom/google/android/material/badge/a;->d:Landroid/graphics/Rect;

    .line 101
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 104
    :cond_5
    :goto_1
    return-void
.end method

.method private R0()V
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/badge/a;->B()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x2

    .line 6
    if-eq v0, v1, :cond_0

    .line 8
    invoke-virtual {p0}, Lcom/google/android/material/badge/a;->B()I

    .line 11
    move-result v0

    .line 12
    int-to-double v0, v0

    .line 13
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 15
    sub-double/2addr v0, v2

    .line 16
    const-wide/high16 v2, 0x4024000000000000L    # 10.0

    .line 18
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->pow(DD)D

    .line 21
    move-result-wide v0

    .line 22
    double-to-int v0, v0

    .line 23
    add-int/lit8 v0, v0, -0x1

    .line 25
    iput v0, p0, Lcom/google/android/material/badge/a;->h:I

    .line 27
    return-void

    .line 28
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/badge/a;->C()I

    .line 31
    move-result v0

    .line 32
    iput v0, p0, Lcom/google/android/material/badge/a;->h:I

    .line 34
    return-void
.end method

.method private S()Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/badge/a;->U()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 7
    invoke-virtual {p0}, Lcom/google/android/material/badge/a;->T()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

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

.method private V()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->c:Lcom/google/android/material/internal/z;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/internal/z;->g()Landroid/text/TextPaint;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0}, Lcom/google/android/material/badge/a;->getAlpha()I

    .line 10
    move-result v1

    .line 11
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 14
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 17
    return-void
.end method

.method private W()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->g()I

    .line 6
    move-result v0

    .line 7
    invoke-static {v0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/google/android/material/badge/a;->b:Lcom/google/android/material/shape/k;

    .line 13
    invoke-virtual {v1}, Lcom/google/android/material/shape/k;->J()Landroid/content/res/ColorStateList;

    .line 16
    move-result-object v1

    .line 17
    if-eq v1, v0, :cond_0

    .line 19
    iget-object v1, p0, Lcom/google/android/material/badge/a;->b:Lcom/google/android/material/shape/k;

    .line 21
    invoke-virtual {v1, v0}, Lcom/google/android/material/shape/k;->D0(Landroid/content/res/ColorStateList;)V

    .line 24
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 27
    :cond_0
    return-void
.end method

.method private X()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->c:Lcom/google/android/material/internal/z;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lcom/google/android/material/internal/z;->m(Z)V

    .line 7
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->Z()V

    .line 10
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->Q0()V

    .line 13
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 16
    return-void
.end method

.method private Y()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->l:Ljava/lang/ref/WeakReference;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_1

    .line 11
    iget-object v0, p0, Lcom/google/android/material/badge/a;->l:Ljava/lang/ref/WeakReference;

    .line 13
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Landroid/view/View;

    .line 19
    iget-object v1, p0, Lcom/google/android/material/badge/a;->m:Ljava/lang/ref/WeakReference;

    .line 21
    if-eqz v1, :cond_0

    .line 23
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Landroid/widget/FrameLayout;

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v1, 0x0

    .line 31
    :goto_0
    invoke-virtual {p0, v0, v1}, Lcom/google/android/material/badge/a;->P0(Landroid/view/View;Landroid/widget/FrameLayout;)V

    .line 34
    :cond_1
    return-void
.end method

.method private Z()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->a:Ljava/lang/ref/WeakReference;

    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/content/Context;

    .line 9
    if-nez v0, :cond_0

    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v1, p0, Lcom/google/android/material/badge/a;->b:Lcom/google/android/material/shape/k;

    .line 14
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->S()Z

    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_1

    .line 20
    iget-object v2, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 22
    invoke-virtual {v2}, Lcom/google/android/material/badge/BadgeState;->o()I

    .line 25
    move-result v2

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    iget-object v2, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 29
    invoke-virtual {v2}, Lcom/google/android/material/badge/BadgeState;->k()I

    .line 32
    move-result v2

    .line 33
    :goto_0
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->S()Z

    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_2

    .line 39
    iget-object v3, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 41
    invoke-virtual {v3}, Lcom/google/android/material/badge/BadgeState;->n()I

    .line 44
    move-result v3

    .line 45
    goto :goto_1

    .line 46
    :cond_2
    iget-object v3, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 48
    invoke-virtual {v3}, Lcom/google/android/material/badge/BadgeState;->j()I

    .line 51
    move-result v3

    .line 52
    :goto_1
    invoke-static {v0, v2, v3}, Lcom/google/android/material/shape/r;->h(Landroid/content/Context;II)Lcom/google/android/material/shape/r$b;

    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0}, Lcom/google/android/material/shape/r$b;->m()Lcom/google/android/material/shape/r;

    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v1, v0}, Lcom/google/android/material/shape/k;->n(Lcom/google/android/material/shape/r;)V

    .line 63
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 66
    return-void
.end method

.method private a0()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->a:Ljava/lang/ref/WeakReference;

    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/content/Context;

    .line 9
    if-nez v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance v1, Lcom/google/android/material/resources/d;

    .line 14
    iget-object v2, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 16
    invoke-virtual {v2}, Lcom/google/android/material/badge/BadgeState;->C()I

    .line 19
    move-result v2

    .line 20
    invoke-direct {v1, v0, v2}, Lcom/google/android/material/resources/d;-><init>(Landroid/content/Context;I)V

    .line 23
    iget-object v2, p0, Lcom/google/android/material/badge/a;->c:Lcom/google/android/material/internal/z;

    .line 25
    invoke-virtual {v2}, Lcom/google/android/material/internal/z;->e()Lcom/google/android/material/resources/d;

    .line 28
    move-result-object v2

    .line 29
    if-ne v2, v1, :cond_1

    .line 31
    :goto_0
    return-void

    .line 32
    :cond_1
    iget-object v2, p0, Lcom/google/android/material/badge/a;->c:Lcom/google/android/material/internal/z;

    .line 34
    invoke-virtual {v2, v1, v0}, Lcom/google/android/material/internal/z;->l(Lcom/google/android/material/resources/d;Landroid/content/Context;)V

    .line 37
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->b0()V

    .line 40
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->Q0()V

    .line 43
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 46
    return-void
.end method

.method private b(Landroid/view/View;)V
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/badge/a;->t()Landroid/widget/FrameLayout;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 10
    move-result-object v0

    .line 11
    :cond_0
    instance-of v1, v0, Landroid/view/View;

    .line 13
    if-eqz v1, :cond_1

    .line 15
    invoke-interface {v0}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    .line 18
    move-result-object v1

    .line 19
    instance-of v1, v1, Landroid/view/View;

    .line 21
    if-eqz v1, :cond_1

    .line 23
    invoke-interface {v0}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Landroid/view/View;

    .line 29
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/badge/a;->c(Landroid/view/View;Landroid/view/View;)V

    .line 32
    :cond_1
    return-void
.end method

.method private b0()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->c:Lcom/google/android/material/internal/z;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/internal/z;->g()Landroid/text/TextPaint;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 9
    invoke-virtual {v1}, Lcom/google/android/material/badge/BadgeState;->l()I

    .line 12
    move-result v1

    .line 13
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 16
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 19
    return-void
.end method

.method private c(Landroid/view/View;Landroid/view/View;)V
    .locals 7
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/badge/a;->t()Landroid/widget/FrameLayout;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Landroid/view/View;->getY()F

    .line 11
    move-result v0

    .line 12
    invoke-virtual {p1}, Landroid/view/View;->getX()F

    .line 15
    move-result v2

    .line 16
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 19
    move-result-object p1

    .line 20
    move v6, v0

    .line 21
    move-object v0, p1

    .line 22
    move p1, v6

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move p1, v1

    .line 25
    move v2, p1

    .line 26
    :goto_0
    instance-of v3, v0, Landroid/view/View;

    .line 28
    if-eqz v3, :cond_2

    .line 30
    if-eq v0, p2, :cond_2

    .line 32
    invoke-interface {v0}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    .line 35
    move-result-object v4

    .line 36
    instance-of v5, v4, Landroid/view/ViewGroup;

    .line 38
    if-eqz v5, :cond_2

    .line 40
    check-cast v4, Landroid/view/ViewGroup;

    .line 42
    invoke-virtual {v4}, Landroid/view/ViewGroup;->getClipChildren()Z

    .line 45
    move-result v4

    .line 46
    if-eqz v4, :cond_1

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    move-object v3, v0

    .line 50
    check-cast v3, Landroid/view/View;

    .line 52
    invoke-virtual {v3}, Landroid/view/View;->getY()F

    .line 55
    move-result v4

    .line 56
    add-float/2addr p1, v4

    .line 57
    invoke-virtual {v3}, Landroid/view/View;->getX()F

    .line 60
    move-result v3

    .line 61
    add-float/2addr v2, v3

    .line 62
    invoke-interface {v0}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    .line 65
    move-result-object v0

    .line 66
    goto :goto_0

    .line 67
    :cond_2
    :goto_1
    if-nez v3, :cond_3

    .line 69
    goto :goto_2

    .line 70
    :cond_3
    invoke-direct {p0, p1}, Lcom/google/android/material/badge/a;->L(F)F

    .line 73
    move-result p2

    .line 74
    invoke-direct {p0, v2}, Lcom/google/android/material/badge/a;->A(F)F

    .line 77
    move-result v3

    .line 78
    check-cast v0, Landroid/view/View;

    .line 80
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 83
    move-result v4

    .line 84
    int-to-float v4, v4

    .line 85
    invoke-direct {p0, v4, p1}, Lcom/google/android/material/badge/a;->r(FF)F

    .line 88
    move-result p1

    .line 89
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 92
    move-result v0

    .line 93
    int-to-float v0, v0

    .line 94
    invoke-direct {p0, v0, v2}, Lcom/google/android/material/badge/a;->G(FF)F

    .line 97
    move-result v0

    .line 98
    cmpg-float v2, p2, v1

    .line 100
    if-gez v2, :cond_4

    .line 102
    iget v2, p0, Lcom/google/android/material/badge/a;->g:F

    .line 104
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 107
    move-result p2

    .line 108
    add-float/2addr p2, v2

    .line 109
    iput p2, p0, Lcom/google/android/material/badge/a;->g:F

    .line 111
    :cond_4
    cmpg-float p2, v3, v1

    .line 113
    if-gez p2, :cond_5

    .line 115
    iget p2, p0, Lcom/google/android/material/badge/a;->f:F

    .line 117
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 120
    move-result v2

    .line 121
    add-float/2addr v2, p2

    .line 122
    iput v2, p0, Lcom/google/android/material/badge/a;->f:F

    .line 124
    :cond_5
    cmpl-float p2, p1, v1

    .line 126
    if-lez p2, :cond_6

    .line 128
    iget p2, p0, Lcom/google/android/material/badge/a;->g:F

    .line 130
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 133
    move-result p1

    .line 134
    sub-float/2addr p2, p1

    .line 135
    iput p2, p0, Lcom/google/android/material/badge/a;->g:F

    .line 137
    :cond_6
    cmpl-float p1, v0, v1

    .line 139
    if-lez p1, :cond_7

    .line 141
    iget p1, p0, Lcom/google/android/material/badge/a;->f:F

    .line 143
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 146
    move-result p2

    .line 147
    sub-float/2addr p1, p2

    .line 148
    iput p1, p0, Lcom/google/android/material/badge/a;->f:F

    .line 150
    :cond_7
    :goto_2
    return-void
.end method

.method private c0()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->R0()V

    .line 4
    iget-object v0, p0, Lcom/google/android/material/badge/a;->c:Lcom/google/android/material/internal/z;

    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-virtual {v0, v1}, Lcom/google/android/material/internal/z;->m(Z)V

    .line 10
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->Q0()V

    .line 13
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 16
    return-void
.end method

.method private d(Landroid/graphics/Rect;Landroid/view/View;)V
    .locals 5
    .param p1    # Landroid/graphics/Rect;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->S()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 9
    iget v0, v0, Lcom/google/android/material/badge/BadgeState;->d:F

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 14
    iget v0, v0, Lcom/google/android/material/badge/BadgeState;->c:F

    .line 16
    :goto_0
    iput v0, p0, Lcom/google/android/material/badge/a;->i:F

    .line 18
    const/high16 v1, -0x40800000    # -1.0f

    .line 20
    cmpl-float v1, v0, v1

    .line 22
    const/high16 v2, 0x40000000    # 2.0f

    .line 24
    if-eqz v1, :cond_1

    .line 26
    iput v0, p0, Lcom/google/android/material/badge/a;->j:F

    .line 28
    iput v0, p0, Lcom/google/android/material/badge/a;->k:F

    .line 30
    goto :goto_5

    .line 31
    :cond_1
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->S()Z

    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_2

    .line 37
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 39
    iget v0, v0, Lcom/google/android/material/badge/BadgeState;->g:F

    .line 41
    :goto_1
    div-float/2addr v0, v2

    .line 42
    goto :goto_2

    .line 43
    :cond_2
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 45
    iget v0, v0, Lcom/google/android/material/badge/BadgeState;->e:F

    .line 47
    goto :goto_1

    .line 48
    :goto_2
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 51
    move-result v0

    .line 52
    int-to-float v0, v0

    .line 53
    iput v0, p0, Lcom/google/android/material/badge/a;->j:F

    .line 55
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->S()Z

    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_3

    .line 61
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 63
    iget v0, v0, Lcom/google/android/material/badge/BadgeState;->h:F

    .line 65
    :goto_3
    div-float/2addr v0, v2

    .line 66
    goto :goto_4

    .line 67
    :cond_3
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 69
    iget v0, v0, Lcom/google/android/material/badge/BadgeState;->f:F

    .line 71
    goto :goto_3

    .line 72
    :goto_4
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 75
    move-result v0

    .line 76
    int-to-float v0, v0

    .line 77
    iput v0, p0, Lcom/google/android/material/badge/a;->k:F

    .line 79
    :goto_5
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->S()Z

    .line 82
    move-result v0

    .line 83
    if-eqz v0, :cond_4

    .line 85
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->n()Ljava/lang/String;

    .line 88
    move-result-object v0

    .line 89
    iget v1, p0, Lcom/google/android/material/badge/a;->j:F

    .line 91
    iget-object v3, p0, Lcom/google/android/material/badge/a;->c:Lcom/google/android/material/internal/z;

    .line 93
    invoke-virtual {v3, v0}, Lcom/google/android/material/internal/z;->h(Ljava/lang/String;)F

    .line 96
    move-result v3

    .line 97
    div-float/2addr v3, v2

    .line 98
    iget-object v4, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 100
    invoke-virtual {v4}, Lcom/google/android/material/badge/BadgeState;->i()I

    .line 103
    move-result v4

    .line 104
    int-to-float v4, v4

    .line 105
    add-float/2addr v3, v4

    .line 106
    invoke-static {v1, v3}, Ljava/lang/Math;->max(FF)F

    .line 109
    move-result v1

    .line 110
    iput v1, p0, Lcom/google/android/material/badge/a;->j:F

    .line 112
    iget v1, p0, Lcom/google/android/material/badge/a;->k:F

    .line 114
    iget-object v3, p0, Lcom/google/android/material/badge/a;->c:Lcom/google/android/material/internal/z;

    .line 116
    invoke-virtual {v3, v0}, Lcom/google/android/material/internal/z;->f(Ljava/lang/String;)F

    .line 119
    move-result v0

    .line 120
    div-float/2addr v0, v2

    .line 121
    iget-object v3, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 123
    invoke-virtual {v3}, Lcom/google/android/material/badge/BadgeState;->m()I

    .line 126
    move-result v3

    .line 127
    int-to-float v3, v3

    .line 128
    add-float/2addr v0, v3

    .line 129
    invoke-static {v1, v0}, Ljava/lang/Math;->max(FF)F

    .line 132
    move-result v0

    .line 133
    iput v0, p0, Lcom/google/android/material/badge/a;->k:F

    .line 135
    iget v1, p0, Lcom/google/android/material/badge/a;->j:F

    .line 137
    invoke-static {v1, v0}, Ljava/lang/Math;->max(FF)F

    .line 140
    move-result v0

    .line 141
    iput v0, p0, Lcom/google/android/material/badge/a;->j:F

    .line 143
    :cond_4
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->N()I

    .line 146
    move-result v0

    .line 147
    iget-object v1, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 149
    invoke-virtual {v1}, Lcom/google/android/material/badge/BadgeState;->h()I

    .line 152
    move-result v1

    .line 153
    const v3, 0x800053

    .line 156
    if-eq v1, v3, :cond_5

    .line 158
    const v4, 0x800055

    .line 161
    if-eq v1, v4, :cond_5

    .line 163
    iget v1, p1, Landroid/graphics/Rect;->top:I

    .line 165
    add-int/2addr v1, v0

    .line 166
    int-to-float v0, v1

    .line 167
    iput v0, p0, Lcom/google/android/material/badge/a;->g:F

    .line 169
    goto :goto_6

    .line 170
    :cond_5
    iget v1, p1, Landroid/graphics/Rect;->bottom:I

    .line 172
    sub-int/2addr v1, v0

    .line 173
    int-to-float v0, v1

    .line 174
    iput v0, p0, Lcom/google/android/material/badge/a;->g:F

    .line 176
    :goto_6
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->M()I

    .line 179
    move-result v0

    .line 180
    iget-object v1, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 182
    invoke-virtual {v1}, Lcom/google/android/material/badge/BadgeState;->h()I

    .line 185
    move-result v1

    .line 186
    const v4, 0x800033

    .line 189
    if-eq v1, v4, :cond_9

    .line 191
    if-eq v1, v3, :cond_9

    .line 193
    iget-object v1, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 195
    iget v1, v1, Lcom/google/android/material/badge/BadgeState;->l:I

    .line 197
    if-nez v1, :cond_7

    .line 199
    invoke-virtual {p2}, Landroid/view/View;->getLayoutDirection()I

    .line 202
    move-result v1

    .line 203
    if-nez v1, :cond_6

    .line 205
    iget p1, p1, Landroid/graphics/Rect;->right:I

    .line 207
    int-to-float p1, p1

    .line 208
    iget v1, p0, Lcom/google/android/material/badge/a;->j:F

    .line 210
    add-float/2addr p1, v1

    .line 211
    int-to-float v0, v0

    .line 212
    sub-float/2addr p1, v0

    .line 213
    goto :goto_7

    .line 214
    :cond_6
    iget p1, p1, Landroid/graphics/Rect;->left:I

    .line 216
    int-to-float p1, p1

    .line 217
    iget v1, p0, Lcom/google/android/material/badge/a;->j:F

    .line 219
    sub-float/2addr p1, v1

    .line 220
    int-to-float v0, v0

    .line 221
    add-float/2addr p1, v0

    .line 222
    goto :goto_7

    .line 223
    :cond_7
    invoke-virtual {p2}, Landroid/view/View;->getLayoutDirection()I

    .line 226
    move-result v1

    .line 227
    if-nez v1, :cond_8

    .line 229
    iget p1, p1, Landroid/graphics/Rect;->right:I

    .line 231
    int-to-float p1, p1

    .line 232
    iget v1, p0, Lcom/google/android/material/badge/a;->j:F

    .line 234
    sub-float/2addr p1, v1

    .line 235
    iget v1, p0, Lcom/google/android/material/badge/a;->k:F

    .line 237
    mul-float/2addr v1, v2

    .line 238
    int-to-float v0, v0

    .line 239
    sub-float/2addr v1, v0

    .line 240
    add-float/2addr p1, v1

    .line 241
    goto :goto_7

    .line 242
    :cond_8
    iget p1, p1, Landroid/graphics/Rect;->left:I

    .line 244
    int-to-float p1, p1

    .line 245
    iget v1, p0, Lcom/google/android/material/badge/a;->j:F

    .line 247
    add-float/2addr p1, v1

    .line 248
    iget v1, p0, Lcom/google/android/material/badge/a;->k:F

    .line 250
    mul-float/2addr v1, v2

    .line 251
    int-to-float v0, v0

    .line 252
    sub-float/2addr v1, v0

    .line 253
    sub-float/2addr p1, v1

    .line 254
    :goto_7
    iput p1, p0, Lcom/google/android/material/badge/a;->f:F

    .line 256
    goto :goto_9

    .line 257
    :cond_9
    iget-object v1, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 259
    iget v1, v1, Lcom/google/android/material/badge/BadgeState;->l:I

    .line 261
    if-nez v1, :cond_b

    .line 263
    invoke-virtual {p2}, Landroid/view/View;->getLayoutDirection()I

    .line 266
    move-result v1

    .line 267
    if-nez v1, :cond_a

    .line 269
    iget p1, p1, Landroid/graphics/Rect;->left:I

    .line 271
    int-to-float p1, p1

    .line 272
    iget v1, p0, Lcom/google/android/material/badge/a;->j:F

    .line 274
    add-float/2addr p1, v1

    .line 275
    iget v1, p0, Lcom/google/android/material/badge/a;->k:F

    .line 277
    mul-float/2addr v1, v2

    .line 278
    int-to-float v0, v0

    .line 279
    sub-float/2addr v1, v0

    .line 280
    sub-float/2addr p1, v1

    .line 281
    goto :goto_8

    .line 282
    :cond_a
    iget p1, p1, Landroid/graphics/Rect;->right:I

    .line 284
    int-to-float p1, p1

    .line 285
    iget v1, p0, Lcom/google/android/material/badge/a;->j:F

    .line 287
    sub-float/2addr p1, v1

    .line 288
    iget v1, p0, Lcom/google/android/material/badge/a;->k:F

    .line 290
    mul-float/2addr v1, v2

    .line 291
    int-to-float v0, v0

    .line 292
    sub-float/2addr v1, v0

    .line 293
    add-float/2addr p1, v1

    .line 294
    goto :goto_8

    .line 295
    :cond_b
    invoke-virtual {p2}, Landroid/view/View;->getLayoutDirection()I

    .line 298
    move-result v1

    .line 299
    if-nez v1, :cond_c

    .line 301
    iget p1, p1, Landroid/graphics/Rect;->left:I

    .line 303
    int-to-float p1, p1

    .line 304
    iget v1, p0, Lcom/google/android/material/badge/a;->j:F

    .line 306
    sub-float/2addr p1, v1

    .line 307
    int-to-float v0, v0

    .line 308
    add-float/2addr p1, v0

    .line 309
    goto :goto_8

    .line 310
    :cond_c
    iget p1, p1, Landroid/graphics/Rect;->right:I

    .line 312
    int-to-float p1, p1

    .line 313
    iget v1, p0, Lcom/google/android/material/badge/a;->j:F

    .line 315
    add-float/2addr p1, v1

    .line 316
    int-to-float v0, v0

    .line 317
    sub-float/2addr p1, v0

    .line 318
    :goto_8
    iput p1, p0, Lcom/google/android/material/badge/a;->f:F

    .line 320
    :goto_9
    iget-object p1, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 322
    invoke-virtual {p1}, Lcom/google/android/material/badge/BadgeState;->H()Z

    .line 325
    move-result p1

    .line 326
    if-eqz p1, :cond_d

    .line 328
    invoke-direct {p0, p2}, Lcom/google/android/material/badge/a;->b(Landroid/view/View;)V

    .line 331
    return-void

    .line 332
    :cond_d
    const/4 p1, 0x0

    .line 333
    invoke-direct {p0, p2, p1}, Lcom/google/android/material/badge/a;->c(Landroid/view/View;Landroid/view/View;)V

    .line 336
    return-void
.end method

.method private d0()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/badge/a;->U()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->X()V

    .line 10
    :cond_0
    return-void
.end method

.method private e0()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->X()V

    .line 4
    return-void
.end method

.method private f0()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->I()Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p0, v0, v1}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 11
    return-void
.end method

.method public static g(Landroid/content/Context;)Lcom/google/android/material/badge/a;
    .locals 6
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/badge/a;

    .line 3
    sget v3, Lcom/google/android/material/badge/a;->t:I

    .line 5
    sget v4, Lcom/google/android/material/badge/a;->s:I

    .line 7
    const/4 v5, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    move-object v1, p0

    .line 10
    invoke-direct/range {v0 .. v5}, Lcom/google/android/material/badge/a;-><init>(Landroid/content/Context;IIILcom/google/android/material/badge/BadgeState$State;)V

    .line 13
    return-object v0
.end method

.method private g0()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->Z()V

    .line 4
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->a0()V

    .line 7
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->c0()V

    .line 10
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->X()V

    .line 13
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->V()V

    .line 16
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->W()V

    .line 19
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->b0()V

    .line 22
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->Y()V

    .line 25
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->Q0()V

    .line 28
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->f0()V

    .line 31
    return-void
.end method

.method public static h(Landroid/content/Context;I)Lcom/google/android/material/badge/a;
    .locals 6
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # I
        .annotation build Landroidx/annotation/o1;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/badge/a;

    .line 3
    sget v3, Lcom/google/android/material/badge/a;->t:I

    .line 5
    sget v4, Lcom/google/android/material/badge/a;->s:I

    .line 7
    const/4 v5, 0x0

    .line 8
    move-object v1, p0

    .line 9
    move v2, p1

    .line 10
    invoke-direct/range {v0 .. v5}, Lcom/google/android/material/badge/a;-><init>(Landroid/content/Context;IIILcom/google/android/material/badge/BadgeState$State;)V

    .line 13
    return-object v0
.end method

.method static i(Landroid/content/Context;Lcom/google/android/material/badge/BadgeState$State;)Lcom/google/android/material/badge/a;
    .locals 6
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Lcom/google/android/material/badge/BadgeState$State;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/badge/a;

    .line 3
    sget v3, Lcom/google/android/material/badge/a;->t:I

    .line 5
    sget v4, Lcom/google/android/material/badge/a;->s:I

    .line 7
    const/4 v2, 0x0

    .line 8
    move-object v1, p0

    .line 9
    move-object v5, p1

    .line 10
    invoke-direct/range {v0 .. v5}, Lcom/google/android/material/badge/a;-><init>(Landroid/content/Context;IIILcom/google/android/material/badge/BadgeState$State;)V

    .line 13
    return-object v0
.end method

.method private j(Landroid/graphics/Canvas;)V
    .locals 5

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->n()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    new-instance v1, Landroid/graphics/Rect;

    .line 9
    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    .line 12
    iget-object v2, p0, Lcom/google/android/material/badge/a;->c:Lcom/google/android/material/internal/z;

    .line 14
    invoke-virtual {v2}, Lcom/google/android/material/internal/z;->g()Landroid/text/TextPaint;

    .line 17
    move-result-object v2

    .line 18
    const/4 v3, 0x0

    .line 19
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 22
    move-result v4

    .line 23
    invoke-virtual {v2, v0, v3, v4, v1}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    .line 26
    iget v2, p0, Lcom/google/android/material/badge/a;->g:F

    .line 28
    invoke-virtual {v1}, Landroid/graphics/Rect;->exactCenterY()F

    .line 31
    move-result v3

    .line 32
    sub-float/2addr v2, v3

    .line 33
    iget v3, p0, Lcom/google/android/material/badge/a;->f:F

    .line 35
    iget v1, v1, Landroid/graphics/Rect;->bottom:I

    .line 37
    if-gtz v1, :cond_0

    .line 39
    float-to-int v1, v2

    .line 40
    :goto_0
    int-to-float v1, v1

    .line 41
    goto :goto_1

    .line 42
    :cond_0
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 45
    move-result v1

    .line 46
    goto :goto_0

    .line 47
    :goto_1
    iget-object v2, p0, Lcom/google/android/material/badge/a;->c:Lcom/google/android/material/internal/z;

    .line 49
    invoke-virtual {v2}, Lcom/google/android/material/internal/z;->g()Landroid/text/TextPaint;

    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {p1, v0, v3, v1, v2}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 56
    :cond_1
    return-void
.end method

.method private n()Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/badge/a;->U()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->J()Ljava/lang/String;

    .line 10
    move-result-object v0

    .line 11
    return-object v0

    .line 12
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/badge/a;->T()Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 18
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->E()Ljava/lang/String;

    .line 21
    move-result-object v0

    .line 22
    return-object v0

    .line 23
    :cond_1
    const/4 v0, 0x0

    .line 24
    return-object v0
.end method

.method private r(FF)F
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/badge/a;->g:F

    .line 3
    iget v1, p0, Lcom/google/android/material/badge/a;->k:F

    .line 5
    add-float/2addr v0, v1

    .line 6
    sub-float/2addr v0, p1

    .line 7
    add-float/2addr v0, p2

    .line 8
    return v0
.end method

.method private u()Ljava/lang/CharSequence;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->r()Ljava/lang/CharSequence;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method


# virtual methods
.method public A0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->i()I

    .line 6
    move-result v0

    .line 7
    if-eq p1, v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 11
    invoke-virtual {v0, p1}, Lcom/google/android/material/badge/BadgeState;->Q(I)V

    .line 14
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->Q0()V

    .line 17
    :cond_0
    return-void
.end method

.method public B()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->w()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public B0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/badge/BadgeState;->d0(I)V

    .line 6
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->Q0()V

    .line 9
    return-void
.end method

.method public C()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->x()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public C0(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->w()I

    .line 6
    move-result v0

    .line 7
    if-eq v0, p1, :cond_0

    .line 9
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 11
    invoke-virtual {v0, p1}, Lcom/google/android/material/badge/BadgeState;->e0(I)V

    .line 14
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->c0()V

    .line 17
    :cond_0
    return-void
.end method

.method public D()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->F()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 11
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->y()I

    .line 14
    move-result v0

    .line 15
    return v0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    return v0
.end method

.method public D0(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->x()I

    .line 6
    move-result v0

    .line 7
    if-eq v0, p1, :cond_0

    .line 9
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 11
    invoke-virtual {v0, p1}, Lcom/google/android/material/badge/BadgeState;->f0(I)V

    .line 14
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->c0()V

    .line 17
    :cond_0
    return-void
.end method

.method public E0(I)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 5
    move-result p1

    .line 6
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 8
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->y()I

    .line 11
    move-result v0

    .line 12
    if-eq v0, p1, :cond_0

    .line 14
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 16
    invoke-virtual {v0, p1}, Lcom/google/android/material/badge/BadgeState;->g0(I)V

    .line 19
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->d0()V

    .line 22
    :cond_0
    return-void
.end method

.method public F0(Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->B()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 15
    invoke-virtual {v0, p1}, Lcom/google/android/material/badge/BadgeState;->i0(Ljava/lang/String;)V

    .line 18
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->X()V

    .line 21
    :cond_0
    return-void
.end method

.method public G0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/badge/BadgeState;->j0(I)V

    .line 6
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->a0()V

    .line 9
    return-void
.end method

.method H()Lcom/google/android/material/badge/BadgeState$State;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->A()Lcom/google/android/material/badge/BadgeState$State;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public H0(I)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/material/badge/a;->J0(I)V

    .line 4
    invoke-virtual {p0, p1}, Lcom/google/android/material/badge/a;->I0(I)V

    .line 7
    return-void
.end method

.method public I()Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->B()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public I0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/badge/BadgeState;->k0(I)V

    .line 6
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->Q0()V

    .line 9
    return-void
.end method

.method public J0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/badge/BadgeState;->l0(I)V

    .line 6
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->Q0()V

    .line 9
    return-void
.end method

.method public K0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->m()I

    .line 6
    move-result v0

    .line 7
    if-eq p1, v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 11
    invoke-virtual {v0, p1}, Lcom/google/android/material/badge/BadgeState;->U(I)V

    .line 14
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->Q0()V

    .line 17
    :cond_0
    return-void
.end method

.method public L0(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/badge/BadgeState;->m0(Z)V

    .line 6
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->f0()V

    .line 9
    return-void
.end method

.method public N0(Landroid/view/View;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/google/android/material/badge/a;->P0(Landroid/view/View;Landroid/widget/FrameLayout;)V

    .line 5
    return-void
.end method

.method public O()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->E()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public O0(Landroid/view/View;Landroid/view/ViewGroup;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/view/ViewGroup;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p2, Landroid/widget/FrameLayout;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p2, Landroid/widget/FrameLayout;

    .line 7
    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/badge/a;->P0(Landroid/view/View;Landroid/widget/FrameLayout;)V

    .line 10
    return-void

    .line 11
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 13
    const-string p2, "customBadgeParent must be a FrameLayout"

    .line 15
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 18
    throw p1
.end method

.method public P()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->D()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public P0(Landroid/view/View;Landroid/widget/FrameLayout;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/widget/FrameLayout;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 3
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 6
    iput-object v0, p0, Lcom/google/android/material/badge/a;->l:Ljava/lang/ref/WeakReference;

    .line 8
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 10
    invoke-direct {v0, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 13
    iput-object v0, p0, Lcom/google/android/material/badge/a;->m:Ljava/lang/ref/WeakReference;

    .line 15
    invoke-static {p1}, Lcom/google/android/material/badge/a;->M0(Landroid/view/View;)V

    .line 18
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->Q0()V

    .line 21
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 24
    return-void
.end method

.method public Q()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->E()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public R()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->m()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public T()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->G()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 11
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->F()Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    return v0
.end method

.method public U()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->G()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public a()V
    .locals 0
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 4
    return-void
.end method

.method public draw(Landroid/graphics/Canvas;)V
    .locals 1
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/graphics/Rect;->isEmpty()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 11
    invoke-virtual {p0}, Lcom/google/android/material/badge/a;->getAlpha()I

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 17
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/badge/a;->b:Lcom/google/android/material/shape/k;

    .line 26
    invoke-virtual {v0, p1}, Lcom/google/android/material/shape/k;->draw(Landroid/graphics/Canvas;)V

    .line 29
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->S()Z

    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_1

    .line 35
    invoke-direct {p0, p1}, Lcom/google/android/material/badge/a;->j(Landroid/graphics/Canvas;)V

    .line 38
    :cond_1
    :goto_0
    return-void
.end method

.method public e()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->F()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 11
    const/4 v1, -0x1

    .line 12
    invoke-virtual {v0, v1}, Lcom/google/android/material/badge/BadgeState;->g0(I)V

    .line 15
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->d0()V

    .line 18
    :cond_0
    return-void
.end method

.method public f()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->G()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {v0, v1}, Lcom/google/android/material/badge/BadgeState;->i0(Ljava/lang/String;)V

    .line 15
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->X()V

    .line 18
    :cond_0
    return-void
.end method

.method public getAlpha()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->f()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getIntrinsicHeight()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->d:Landroid/graphics/Rect;

    .line 3
    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getIntrinsicWidth()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->d:Landroid/graphics/Rect;

    .line 3
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getOpacity()I
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x3

    .line 2
    return v0
.end method

.method h0(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/badge/BadgeState;->K(I)V

    .line 6
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->Q0()V

    .line 9
    return-void
.end method

.method i0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/badge/BadgeState;->L(I)V

    .line 6
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->Q0()V

    .line 9
    return-void
.end method

.method public isStateful()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public j0(Z)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->H()Z

    .line 6
    move-result v0

    .line 7
    if-ne v0, p1, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 12
    invoke-virtual {v0, p1}, Lcom/google/android/material/badge/BadgeState;->N(Z)V

    .line 15
    iget-object p1, p0, Lcom/google/android/material/badge/a;->l:Ljava/lang/ref/WeakReference;

    .line 17
    if-eqz p1, :cond_1

    .line 19
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 22
    move-result-object p1

    .line 23
    if-eqz p1, :cond_1

    .line 25
    iget-object p1, p0, Lcom/google/android/material/badge/a;->l:Ljava/lang/ref/WeakReference;

    .line 27
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Landroid/view/View;

    .line 33
    invoke-direct {p0, p1}, Lcom/google/android/material/badge/a;->b(Landroid/view/View;)V

    .line 36
    :cond_1
    :goto_0
    return-void
.end method

.method k()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->d()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public k0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/badge/BadgeState;->O(I)V

    .line 6
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->W()V

    .line 9
    return-void
.end method

.method l()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->e()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public l0(I)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    iget v1, v0, Lcom/google/android/material/badge/BadgeState;->l:I

    .line 5
    if-eq v1, p1, :cond_0

    .line 7
    iput p1, v0, Lcom/google/android/material/badge/BadgeState;->l:I

    .line 9
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->Q0()V

    .line 12
    :cond_0
    return-void
.end method

.method public m()I
    .locals 1
    .annotation build Landroidx/annotation/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->b:Lcom/google/android/material/shape/k;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/shape/k;->J()Landroid/content/res/ColorStateList;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public m0(I)V
    .locals 1

    .prologue
    .line 1
    const v0, 0x800053

    .line 4
    if-eq p1, v0, :cond_0

    .line 6
    const v0, 0x800055

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 11
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->h()I

    .line 14
    move-result v0

    .line 15
    if-eq v0, p1, :cond_1

    .line 17
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 19
    invoke-virtual {v0, p1}, Lcom/google/android/material/badge/BadgeState;->P(I)V

    .line 22
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->Y()V

    .line 25
    :cond_1
    return-void
.end method

.method public n0(Ljava/util/Locale;)V
    .locals 1
    .param p1    # Ljava/util/Locale;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->z()Ljava/util/Locale;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1, v0}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 15
    invoke-virtual {v0, p1}, Lcom/google/android/material/badge/BadgeState;->h0(Ljava/util/Locale;)V

    .line 18
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 21
    :cond_0
    return-void
.end method

.method public o()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->h()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public o0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->c:Lcom/google/android/material/internal/z;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/internal/z;->g()Landroid/text/TextPaint;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/graphics/Paint;->getColor()I

    .line 10
    move-result v0

    .line 11
    if-eq v0, p1, :cond_0

    .line 13
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 15
    invoke-virtual {v0, p1}, Lcom/google/android/material/badge/BadgeState;->T(I)V

    .line 18
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->b0()V

    .line 21
    :cond_0
    return-void
.end method

.method public onStateChange([I)Z
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroid/graphics/drawable/Drawable;->onStateChange([I)Z

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public p()Ljava/util/Locale;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->z()Ljava/util/Locale;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public p0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/badge/BadgeState;->W(I)V

    .line 6
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->Z()V

    .line 9
    return-void
.end method

.method public q()I
    .locals 1
    .annotation build Landroidx/annotation/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->c:Lcom/google/android/material/internal/z;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/internal/z;->g()Landroid/text/TextPaint;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/graphics/Paint;->getColor()I

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public q0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/badge/BadgeState;->V(I)V

    .line 6
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->Z()V

    .line 9
    return-void
.end method

.method public r0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/badge/BadgeState;->S(I)V

    .line 6
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->Z()V

    .line 9
    return-void
.end method

.method public s()Ljava/lang/CharSequence;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const/4 v0, 0x0

    .line 8
    return-object v0

    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/badge/a;->U()Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 15
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->K()Ljava/lang/CharSequence;

    .line 18
    move-result-object v0

    .line 19
    return-object v0

    .line 20
    :cond_1
    invoke-virtual {p0}, Lcom/google/android/material/badge/a;->T()Z

    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_2

    .line 26
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->F()Ljava/lang/String;

    .line 29
    move-result-object v0

    .line 30
    return-object v0

    .line 31
    :cond_2
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 33
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->r()Ljava/lang/CharSequence;

    .line 36
    move-result-object v0

    .line 37
    return-object v0
.end method

.method public s0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/badge/BadgeState;->R(I)V

    .line 6
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->Z()V

    .line 9
    return-void
.end method

.method public setAlpha(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/badge/BadgeState;->M(I)V

    .line 6
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->V()V

    .line 9
    return-void
.end method

.method public setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public t()Landroid/widget/FrameLayout;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->m:Ljava/lang/ref/WeakReference;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroid/widget/FrameLayout;

    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return-object v0
.end method

.method public t0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/g1;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/badge/BadgeState;->X(I)V

    .line 6
    return-void
.end method

.method public u0(Ljava/lang/CharSequence;)V
    .locals 1
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/badge/BadgeState;->Y(Ljava/lang/CharSequence;)V

    .line 6
    return-void
.end method

.method public v()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->u()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public v0(Ljava/lang/CharSequence;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/badge/BadgeState;->Z(Ljava/lang/CharSequence;)V

    .line 6
    return-void
.end method

.method public w()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->t()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public w0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/t0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/badge/BadgeState;->a0(I)V

    .line 6
    return-void
.end method

.method public x()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->u()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public x0(I)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/material/badge/a;->z0(I)V

    .line 4
    invoke-virtual {p0, p1}, Lcom/google/android/material/badge/a;->y0(I)V

    .line 7
    return-void
.end method

.method public y()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->i()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public y0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/badge/BadgeState;->b0(I)V

    .line 6
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->Q0()V

    .line 9
    return-void
.end method

.method public z()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/badge/BadgeState;->v()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public z0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/badge/a;->e:Lcom/google/android/material/badge/BadgeState;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/badge/BadgeState;->c0(I)V

    .line 6
    invoke-direct {p0}, Lcom/google/android/material/badge/a;->Q0()V

    .line 9
    return-void
.end method
