.class public abstract Lcom/google/android/material/motion/a;
.super Ljava/lang/Object;
.source "MaterialBackAnimationHelper.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Landroid/view/View;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field private static final g:Ljava/lang/String;

.field private static final h:I = 0x12c

.field private static final i:I = 0x96

.field private static final j:I = 0x64


# instance fields
.field private final a:Landroid/animation/TimeInterpolator;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field protected final b:Landroid/view/View;
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TV;"
        }
    .end annotation
.end field

.field protected final c:I

.field protected final d:I

.field protected final e:I

.field private f:Landroidx/activity/m;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "MaterialBackHelper"

    sput-object v0, Lcom/google/android/material/motion/a;->g:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/view/View;)V
    .locals 4
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TV;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroid/view/animation/PathInterpolator;

    .line 6
    const/4 v1, 0x0

    .line 7
    const/high16 v2, 0x3f800000    # 1.0f

    .line 9
    const v3, 0x3dcccccd    # 0.1f

    .line 12
    invoke-direct {v0, v3, v3, v1, v2}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 15
    iput-object v0, p0, Lcom/google/android/material/motion/a;->a:Landroid/animation/TimeInterpolator;

    .line 17
    iput-object p1, p0, Lcom/google/android/material/motion/a;->b:Landroid/view/View;

    .line 19
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 22
    move-result-object p1

    .line 23
    sget v0, Lk5/a$c;->O9:I

    .line 25
    const/16 v1, 0x12c

    .line 27
    invoke-static {p1, v0, v1}, Lcom/google/android/material/resources/b;->h(Landroid/content/Context;II)I

    .line 30
    move-result v0

    .line 31
    iput v0, p0, Lcom/google/android/material/motion/a;->c:I

    .line 33
    sget v0, Lk5/a$c;->T9:I

    .line 35
    const/16 v1, 0x96

    .line 37
    invoke-static {p1, v0, v1}, Lcom/google/android/material/resources/b;->h(Landroid/content/Context;II)I

    .line 40
    move-result v0

    .line 41
    iput v0, p0, Lcom/google/android/material/motion/a;->d:I

    .line 43
    sget v0, Lk5/a$c;->S9:I

    .line 45
    const/16 v1, 0x64

    .line 47
    invoke-static {p1, v0, v1}, Lcom/google/android/material/resources/b;->h(Landroid/content/Context;II)I

    .line 50
    move-result p1

    .line 51
    iput p1, p0, Lcom/google/android/material/motion/a;->e:I

    .line 53
    return-void
.end method


# virtual methods
.method public a(F)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/motion/a;->a:Landroid/animation/TimeInterpolator;

    .line 3
    invoke-interface {v0, p1}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method protected b()Landroidx/activity/m;
    .locals 2
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/motion/a;->f:Landroidx/activity/m;

    .line 3
    const/4 v1, 0x0

    .line 4
    iput-object v1, p0, Lcom/google/android/material/motion/a;->f:Landroidx/activity/m;

    .line 6
    return-object v0
.end method

.method public c()Landroidx/activity/m;
    .locals 2
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/motion/a;->f:Landroidx/activity/m;

    .line 3
    const/4 v1, 0x0

    .line 4
    iput-object v1, p0, Lcom/google/android/material/motion/a;->f:Landroidx/activity/m;

    .line 6
    return-object v0
.end method

.method protected d(Landroidx/activity/m;)V
    .locals 0
    .param p1    # Landroidx/activity/m;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/motion/a;->f:Landroidx/activity/m;

    .line 3
    return-void
.end method

.method protected e(Landroidx/activity/m;)Landroidx/activity/m;
    .locals 1
    .param p1    # Landroidx/activity/m;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/motion/a;->f:Landroidx/activity/m;

    .line 3
    iput-object p1, p0, Lcom/google/android/material/motion/a;->f:Landroidx/activity/m;

    .line 5
    return-object v0
.end method
