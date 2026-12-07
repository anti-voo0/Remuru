.class public final synthetic Landroidx/dynamicanimation/animation/f;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/animation/ValueAnimator$DurationScaleChangeListener;


# instance fields
.field public final synthetic a:Landroidx/dynamicanimation/animation/c$d;


# direct methods
.method public synthetic constructor <init>(Landroidx/dynamicanimation/animation/c$d;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/dynamicanimation/animation/f;->a:Landroidx/dynamicanimation/animation/c$d;

    .line 6
    return-void
.end method


# virtual methods
.method public final onChanged(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/dynamicanimation/animation/f;->a:Landroidx/dynamicanimation/animation/c$d;

    .line 3
    iget-object v0, v0, Landroidx/dynamicanimation/animation/c$d;->b:Landroidx/dynamicanimation/animation/c;

    .line 5
    iput p1, v0, Landroidx/dynamicanimation/animation/c;->h:F

    .line 7
    return-void
.end method
