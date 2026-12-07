.class Lcom/google/android/material/textfield/w$a;
.super Landroid/animation/AnimatorListenerAdapter;
.source "IndicatorViewController.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/textfield/w;->W(IIZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:I

.field final synthetic b:Landroid/widget/TextView;

.field final synthetic c:I

.field final synthetic d:Landroid/widget/TextView;

.field final synthetic e:Lcom/google/android/material/textfield/w;


# direct methods
.method constructor <init>(Lcom/google/android/material/textfield/w;ILandroid/widget/TextView;ILandroid/widget/TextView;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010,
            0x1010,
            0x1010,
            0x1010
        }
        names = {
            null,
            null,
            null,
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/textfield/w$a;->e:Lcom/google/android/material/textfield/w;

    .line 3
    iput p2, p0, Lcom/google/android/material/textfield/w$a;->a:I

    .line 5
    iput-object p3, p0, Lcom/google/android/material/textfield/w$a;->b:Landroid/widget/TextView;

    .line 7
    iput p4, p0, Lcom/google/android/material/textfield/w$a;->c:I

    .line 9
    iput-object p5, p0, Lcom/google/android/material/textfield/w$a;->d:Landroid/widget/TextView;

    .line 11
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 14
    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 2

    .prologue
    .line 1
    iget-object p1, p0, Lcom/google/android/material/textfield/w$a;->e:Lcom/google/android/material/textfield/w;

    .line 3
    iget v0, p0, Lcom/google/android/material/textfield/w$a;->a:I

    .line 5
    invoke-static {p1, v0}, Lcom/google/android/material/textfield/w;->a(Lcom/google/android/material/textfield/w;I)I

    .line 8
    iget-object p1, p0, Lcom/google/android/material/textfield/w$a;->e:Lcom/google/android/material/textfield/w;

    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-static {p1, v0}, Lcom/google/android/material/textfield/w;->b(Lcom/google/android/material/textfield/w;Landroid/animation/Animator;)Landroid/animation/Animator;

    .line 14
    iget-object p1, p0, Lcom/google/android/material/textfield/w$a;->b:Landroid/widget/TextView;

    .line 16
    if-eqz p1, :cond_0

    .line 18
    const/4 v1, 0x4

    .line 19
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 22
    iget p1, p0, Lcom/google/android/material/textfield/w$a;->c:I

    .line 24
    const/4 v1, 0x1

    .line 25
    if-ne p1, v1, :cond_0

    .line 27
    iget-object p1, p0, Lcom/google/android/material/textfield/w$a;->e:Lcom/google/android/material/textfield/w;

    .line 29
    invoke-static {p1}, Lcom/google/android/material/textfield/w;->c(Lcom/google/android/material/textfield/w;)Landroid/widget/TextView;

    .line 32
    move-result-object p1

    .line 33
    if-eqz p1, :cond_0

    .line 35
    iget-object p1, p0, Lcom/google/android/material/textfield/w$a;->e:Lcom/google/android/material/textfield/w;

    .line 37
    invoke-static {p1}, Lcom/google/android/material/textfield/w;->c(Lcom/google/android/material/textfield/w;)Landroid/widget/TextView;

    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 44
    :cond_0
    iget-object p1, p0, Lcom/google/android/material/textfield/w$a;->d:Landroid/widget/TextView;

    .line 46
    if-eqz p1, :cond_1

    .line 48
    const/4 v0, 0x0

    .line 49
    invoke-virtual {p1, v0}, Landroid/view/View;->setTranslationY(F)V

    .line 52
    iget-object p1, p0, Lcom/google/android/material/textfield/w$a;->d:Landroid/widget/TextView;

    .line 54
    const/high16 v0, 0x3f800000    # 1.0f

    .line 56
    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 59
    :cond_1
    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 1

    .prologue
    .line 1
    iget-object p1, p0, Lcom/google/android/material/textfield/w$a;->d:Landroid/widget/TextView;

    .line 3
    if-eqz p1, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 9
    iget-object p1, p0, Lcom/google/android/material/textfield/w$a;->d:Landroid/widget/TextView;

    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 15
    :cond_0
    return-void
.end method
