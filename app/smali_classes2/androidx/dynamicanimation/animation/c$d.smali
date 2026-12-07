.class public Landroidx/dynamicanimation/animation/c$d;
.super Ljava/lang/Object;
.source "AnimationHandler.java"

# interfaces
.implements Landroidx/dynamicanimation/animation/c$e;


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation build Landroidx/annotation/m1;
.end annotation

.annotation build Landroidx/annotation/x0;
    api = 0x21
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/dynamicanimation/animation/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field a:Landroid/animation/ValueAnimator$DurationScaleChangeListener;

.field final synthetic b:Landroidx/dynamicanimation/animation/c;


# direct methods
.method public constructor <init>(Landroidx/dynamicanimation/animation/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/dynamicanimation/animation/c$d;->b:Landroidx/dynamicanimation/animation/c;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method

.method public static synthetic c(Landroidx/dynamicanimation/animation/c$d;F)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/dynamicanimation/animation/c$d;->b:Landroidx/dynamicanimation/animation/c;

    .line 3
    iput p1, p0, Landroidx/dynamicanimation/animation/c;->h:F

    .line 5
    return-void
.end method


# virtual methods
.method public a()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/dynamicanimation/animation/c$d;->a:Landroid/animation/ValueAnimator$DurationScaleChangeListener;

    .line 3
    invoke-static {v0}, Landroidx/dynamicanimation/animation/d;->a(Landroid/animation/ValueAnimator$DurationScaleChangeListener;)Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    iput-object v1, p0, Landroidx/dynamicanimation/animation/c$d;->a:Landroid/animation/ValueAnimator$DurationScaleChangeListener;

    .line 10
    return v0
.end method

.method public b()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/dynamicanimation/animation/c$d;->a:Landroid/animation/ValueAnimator$DurationScaleChangeListener;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/dynamicanimation/animation/f;

    .line 7
    invoke-direct {v0, p0}, Landroidx/dynamicanimation/animation/f;-><init>(Landroidx/dynamicanimation/animation/c$d;)V

    .line 10
    iput-object v0, p0, Landroidx/dynamicanimation/animation/c$d;->a:Landroid/animation/ValueAnimator$DurationScaleChangeListener;

    .line 12
    invoke-static {v0}, Landroidx/dynamicanimation/animation/e;->a(Landroid/animation/ValueAnimator$DurationScaleChangeListener;)Z

    .line 15
    move-result v0

    .line 16
    return v0

    .line 17
    :cond_0
    const/4 v0, 0x1

    .line 18
    return v0
.end method
