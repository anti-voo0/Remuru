.class public final Lcom/google/android/material/timepicker/g;
.super Landroidx/fragment/app/o;
.source "MaterialTimePicker.java"

# interfaces
.implements Lcom/google/android/material/timepicker/TimePickerView$d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/timepicker/g$a;,
        Lcom/google/android/material/timepicker/g$b;
    }
.end annotation


# static fields
.field static final A:Ljava/lang/String;

.field static final B:Ljava/lang/String;

.field static final C:Ljava/lang/String;

.field static final D:Ljava/lang/String;

.field static final E:Ljava/lang/String;

.field static final F:Ljava/lang/String;

.field static final G:Ljava/lang/String;

.field static final H:Ljava/lang/String;

.field public static final x:I = 0x0

.field public static final y:I = 0x1

.field static final z:Ljava/lang/String;


# instance fields
.field private final a:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Landroid/view/View$OnClickListener;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Landroid/view/View$OnClickListener;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Landroid/content/DialogInterface$OnCancelListener;",
            ">;"
        }
    .end annotation
.end field

.field private final d:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Landroid/content/DialogInterface$OnDismissListener;",
            ">;"
        }
    .end annotation
.end field

.field private e:Lcom/google/android/material/timepicker/TimePickerView;

.field private f:Landroid/view/ViewStub;

.field private g:Lcom/google/android/material/timepicker/j;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private h:Lcom/google/android/material/timepicker/p;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private i:Lcom/google/android/material/timepicker/l;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private j:I
    .annotation build Landroidx/annotation/v;
    .end annotation
.end field

.field private k:I
    .annotation build Landroidx/annotation/v;
    .end annotation
.end field

.field private l:I
    .annotation build Landroidx/annotation/g1;
    .end annotation
.end field

.field private m:Ljava/lang/CharSequence;

.field private n:I
    .annotation build Landroidx/annotation/g1;
    .end annotation
.end field

.field private o:Ljava/lang/CharSequence;

.field private p:I
    .annotation build Landroidx/annotation/g1;
    .end annotation
.end field

.field private q:Ljava/lang/CharSequence;

.field private r:Lcom/google/android/material/button/MaterialButton;

.field private s:Landroid/widget/Button;

.field private t:Landroid/widget/Button;

.field private u:I

.field private v:Lcom/google/android/material/timepicker/TimeModel;

.field private w:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "TIME_PICKER_INPUT_MODE"

    sput-object v0, Lcom/google/android/material/timepicker/g;->A:Ljava/lang/String;

    const-string v0, "TIME_PICKER_TITLE_RES"

    sput-object v0, Lcom/google/android/material/timepicker/g;->B:Ljava/lang/String;

    const-string v0, "TIME_PICKER_TITLE_TEXT"

    sput-object v0, Lcom/google/android/material/timepicker/g;->C:Ljava/lang/String;

    const-string v0, "TIME_PICKER_POSITIVE_BUTTON_TEXT_RES"

    sput-object v0, Lcom/google/android/material/timepicker/g;->D:Ljava/lang/String;

    const-string v0, "TIME_PICKER_POSITIVE_BUTTON_TEXT"

    sput-object v0, Lcom/google/android/material/timepicker/g;->E:Ljava/lang/String;

    const-string v0, "TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES"

    sput-object v0, Lcom/google/android/material/timepicker/g;->F:Ljava/lang/String;

    const-string v0, "TIME_PICKER_NEGATIVE_BUTTON_TEXT"

    sput-object v0, Lcom/google/android/material/timepicker/g;->G:Ljava/lang/String;

    const-string v0, "TIME_PICKER_OVERRIDE_THEME_RES_ID"

    sput-object v0, Lcom/google/android/material/timepicker/g;->H:Ljava/lang/String;

    const-string v0, "TIME_PICKER_TIME_MODEL"

    sput-object v0, Lcom/google/android/material/timepicker/g;->z:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/o;-><init>()V

    .line 4
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 6
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 9
    iput-object v0, p0, Lcom/google/android/material/timepicker/g;->a:Ljava/util/Set;

    .line 11
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 13
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 16
    iput-object v0, p0, Lcom/google/android/material/timepicker/g;->b:Ljava/util/Set;

    .line 18
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 20
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 23
    iput-object v0, p0, Lcom/google/android/material/timepicker/g;->c:Ljava/util/Set;

    .line 25
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 27
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 30
    iput-object v0, p0, Lcom/google/android/material/timepicker/g;->d:Ljava/util/Set;

    .line 32
    const/4 v0, 0x0

    .line 33
    iput v0, p0, Lcom/google/android/material/timepicker/g;->l:I

    .line 35
    iput v0, p0, Lcom/google/android/material/timepicker/g;->n:I

    .line 37
    iput v0, p0, Lcom/google/android/material/timepicker/g;->p:I

    .line 39
    iput v0, p0, Lcom/google/android/material/timepicker/g;->u:I

    .line 41
    iput v0, p0, Lcom/google/android/material/timepicker/g;->w:I

    .line 43
    return-void
.end method

.method private D(Landroid/os/Bundle;)V
    .locals 3
    .param p1    # Landroid/os/Bundle;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    return-void

    .line 4
    :cond_0
    const-string v0, "TIME_PICKER_TIME_MODEL"

    .line 6
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/google/android/material/timepicker/TimeModel;

    .line 12
    iput-object v0, p0, Lcom/google/android/material/timepicker/g;->v:Lcom/google/android/material/timepicker/TimeModel;

    .line 14
    if-nez v0, :cond_1

    .line 16
    new-instance v0, Lcom/google/android/material/timepicker/TimeModel;

    .line 18
    invoke-direct {v0}, Lcom/google/android/material/timepicker/TimeModel;-><init>()V

    .line 21
    iput-object v0, p0, Lcom/google/android/material/timepicker/g;->v:Lcom/google/android/material/timepicker/TimeModel;

    .line 23
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 26
    move-result-object v0

    .line 27
    sget v1, Lk5/a$d;->c:I

    .line 29
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 32
    move-result v0

    .line 33
    const/4 v1, 0x1

    .line 34
    const/4 v2, 0x0

    .line 35
    if-nez v0, :cond_3

    .line 37
    iget-object v0, p0, Lcom/google/android/material/timepicker/g;->v:Lcom/google/android/material/timepicker/TimeModel;

    .line 39
    iget v0, v0, Lcom/google/android/material/timepicker/TimeModel;->a:I

    .line 41
    if-ne v0, v1, :cond_2

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    move v1, v2

    .line 45
    :cond_3
    :goto_0
    const-string v0, "TIME_PICKER_INPUT_MODE"

    .line 47
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 50
    move-result v0

    .line 51
    iput v0, p0, Lcom/google/android/material/timepicker/g;->u:I

    .line 53
    const-string v0, "TIME_PICKER_TITLE_RES"

    .line 55
    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 58
    move-result v0

    .line 59
    iput v0, p0, Lcom/google/android/material/timepicker/g;->l:I

    .line 61
    const-string v0, "TIME_PICKER_TITLE_TEXT"

    .line 63
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 66
    move-result-object v0

    .line 67
    iput-object v0, p0, Lcom/google/android/material/timepicker/g;->m:Ljava/lang/CharSequence;

    .line 69
    const-string v0, "TIME_PICKER_POSITIVE_BUTTON_TEXT_RES"

    .line 71
    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 74
    move-result v0

    .line 75
    iput v0, p0, Lcom/google/android/material/timepicker/g;->n:I

    .line 77
    const-string v0, "TIME_PICKER_POSITIVE_BUTTON_TEXT"

    .line 79
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 82
    move-result-object v0

    .line 83
    iput-object v0, p0, Lcom/google/android/material/timepicker/g;->o:Ljava/lang/CharSequence;

    .line 85
    const-string v0, "TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES"

    .line 87
    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 90
    move-result v0

    .line 91
    iput v0, p0, Lcom/google/android/material/timepicker/g;->p:I

    .line 93
    const-string v0, "TIME_PICKER_NEGATIVE_BUTTON_TEXT"

    .line 95
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 98
    move-result-object v0

    .line 99
    iput-object v0, p0, Lcom/google/android/material/timepicker/g;->q:Ljava/lang/CharSequence;

    .line 101
    const-string v0, "TIME_PICKER_OVERRIDE_THEME_RES_ID"

    .line 103
    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 106
    move-result p1

    .line 107
    iput p1, p0, Lcom/google/android/material/timepicker/g;->w:I

    .line 109
    return-void
.end method

.method private H()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/g;->t:Landroid/widget/Button;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isCancelable()Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    const/4 v1, 0x0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/16 v1, 0x8

    .line 15
    :goto_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 18
    :cond_1
    return-void
.end method

.method private I(Lcom/google/android/material/button/MaterialButton;)V
    .locals 3

    .prologue
    .line 1
    if-eqz p1, :cond_2

    .line 3
    iget-object v0, p0, Lcom/google/android/material/timepicker/g;->e:Lcom/google/android/material/timepicker/TimePickerView;

    .line 5
    if-eqz v0, :cond_2

    .line 7
    iget-object v0, p0, Lcom/google/android/material/timepicker/g;->f:Landroid/view/ViewStub;

    .line 9
    if-nez v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/timepicker/g;->i:Lcom/google/android/material/timepicker/l;

    .line 14
    if-eqz v0, :cond_1

    .line 16
    invoke-interface {v0}, Lcom/google/android/material/timepicker/l;->c()V

    .line 19
    :cond_1
    iget v0, p0, Lcom/google/android/material/timepicker/g;->u:I

    .line 21
    iget-object v1, p0, Lcom/google/android/material/timepicker/g;->e:Lcom/google/android/material/timepicker/TimePickerView;

    .line 23
    iget-object v2, p0, Lcom/google/android/material/timepicker/g;->f:Landroid/view/ViewStub;

    .line 25
    invoke-direct {p0, v0, v1, v2}, Lcom/google/android/material/timepicker/g;->x(ILcom/google/android/material/timepicker/TimePickerView;Landroid/view/ViewStub;)Lcom/google/android/material/timepicker/l;

    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, Lcom/google/android/material/timepicker/g;->i:Lcom/google/android/material/timepicker/l;

    .line 31
    invoke-interface {v0}, Lcom/google/android/material/timepicker/l;->a()V

    .line 34
    iget-object v0, p0, Lcom/google/android/material/timepicker/g;->i:Lcom/google/android/material/timepicker/l;

    .line 36
    invoke-interface {v0}, Lcom/google/android/material/timepicker/l;->invalidate()V

    .line 39
    iget v0, p0, Lcom/google/android/material/timepicker/g;->u:I

    .line 41
    invoke-direct {p0, v0}, Lcom/google/android/material/timepicker/g;->u(I)Lcom/google/android/material/timepicker/g$b;

    .line 44
    move-result-object v0

    .line 45
    iget v1, v0, Lcom/google/android/material/timepicker/g$b;->a:I

    .line 47
    invoke-virtual {p1, v1}, Lcom/google/android/material/button/MaterialButton;->M0(I)V

    .line 50
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 53
    move-result-object v1

    .line 54
    iget v2, v0, Lcom/google/android/material/timepicker/g$b;->b:I

    .line 56
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {p1, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 63
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 66
    move-result-object v1

    .line 67
    iget v0, v0, Lcom/google/android/material/timepicker/g$b;->c:I

    .line 69
    invoke-virtual {v1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 72
    move-result-object v0

    .line 73
    invoke-static {p1, v0}, Landroidx/appcompat/widget/e2;->a(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 76
    const/4 v0, 0x4

    .line 77
    invoke-virtual {p1, v0}, Landroid/view/View;->sendAccessibilityEvent(I)V

    .line 80
    :cond_2
    :goto_0
    return-void
.end method

.method public static synthetic e(Lcom/google/android/material/timepicker/g;Landroid/view/ViewGroup;Landroid/view/View;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/g;->i:Lcom/google/android/material/timepicker/l;

    .line 3
    instance-of v1, v0, Lcom/google/android/material/timepicker/p;

    .line 5
    if-eqz v1, :cond_0

    .line 7
    check-cast v0, Lcom/google/android/material/timepicker/p;

    .line 9
    invoke-virtual {v0}, Lcom/google/android/material/timepicker/p;->u()Z

    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 15
    invoke-virtual {v0, p1}, Lcom/google/android/material/timepicker/p;->G(Landroid/view/View;)V

    .line 18
    invoke-virtual {v0}, Lcom/google/android/material/timepicker/p;->n()V

    .line 21
    return-void

    .line 22
    :cond_0
    iget-object p1, p0, Lcom/google/android/material/timepicker/g;->a:Ljava/util/Set;

    .line 24
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 27
    move-result-object p1

    .line 28
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_1

    .line 34
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Landroid/view/View$OnClickListener;

    .line 40
    invoke-interface {v0, p2}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->dismiss()V

    .line 47
    return-void
.end method

.method public static synthetic f(Lcom/google/android/material/timepicker/g;Landroid/view/View;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/g;->b:Ljava/util/Set;

    .line 3
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroid/view/View$OnClickListener;

    .line 19
    invoke-interface {v1, p1}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->dismiss()V

    .line 26
    return-void
.end method

.method public static synthetic g(Lcom/google/android/material/timepicker/g;Landroid/view/View;)V
    .locals 0

    .prologue
    .line 1
    iget p1, p0, Lcom/google/android/material/timepicker/g;->u:I

    .line 3
    if-nez p1, :cond_0

    .line 5
    const/4 p1, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 p1, 0x0

    .line 8
    :goto_0
    iput p1, p0, Lcom/google/android/material/timepicker/g;->u:I

    .line 10
    iget-object p1, p0, Lcom/google/android/material/timepicker/g;->r:Lcom/google/android/material/button/MaterialButton;

    .line 12
    invoke-direct {p0, p1}, Lcom/google/android/material/timepicker/g;->I(Lcom/google/android/material/button/MaterialButton;)V

    .line 15
    return-void
.end method

.method public static synthetic h(Lcom/google/android/material/timepicker/g;)V
    .locals 1

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/timepicker/g;->i:Lcom/google/android/material/timepicker/l;

    .line 3
    instance-of v0, p0, Lcom/google/android/material/timepicker/p;

    .line 5
    if-eqz v0, :cond_0

    .line 7
    check-cast p0, Lcom/google/android/material/timepicker/p;

    .line 9
    invoke-virtual {p0}, Lcom/google/android/material/timepicker/p;->y()V

    .line 12
    :cond_0
    return-void
.end method

.method static synthetic i(Lcom/google/android/material/timepicker/g$a;)Lcom/google/android/material/timepicker/g;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/android/material/timepicker/g;->y(Lcom/google/android/material/timepicker/g$a;)Lcom/google/android/material/timepicker/g;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private u(I)Lcom/google/android/material/timepicker/g$b;
    .locals 3

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    const/4 v0, 0x1

    .line 4
    if-ne p1, v0, :cond_0

    .line 6
    new-instance p1, Lcom/google/android/material/timepicker/g$b;

    .line 8
    iget v0, p0, Lcom/google/android/material/timepicker/g;->k:I

    .line 10
    sget v1, Lk5/a$m;->h0:I

    .line 12
    sget v2, Lk5/a$m;->i0:I

    .line 14
    invoke-direct {p1, v0, v1, v2}, Lcom/google/android/material/timepicker/g$b;-><init>(III)V

    .line 17
    return-object p1

    .line 18
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 20
    const-string v1, "no button data for mode: "

    .line 22
    invoke-static {v1, p1}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 25
    move-result-object p1

    .line 26
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 29
    throw v0

    .line 30
    :cond_1
    new-instance p1, Lcom/google/android/material/timepicker/g$b;

    .line 32
    iget v0, p0, Lcom/google/android/material/timepicker/g;->j:I

    .line 34
    sget v1, Lk5/a$m;->q0:I

    .line 36
    sget v2, Lk5/a$m;->r0:I

    .line 38
    invoke-direct {p1, v0, v1, v2}, Lcom/google/android/material/timepicker/g$b;-><init>(III)V

    .line 41
    return-object p1
.end method

.method private v()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/timepicker/g;->w:I

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return v0

    .line 6
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 9
    move-result-object v0

    .line 10
    sget v1, Lk5/a$c;->n9:I

    .line 12
    invoke-static {v0, v1}, Lcom/google/android/material/resources/b;->a(Landroid/content/Context;I)Landroid/util/TypedValue;

    .line 15
    move-result-object v0

    .line 16
    if-nez v0, :cond_1

    .line 18
    const/4 v0, 0x0

    .line 19
    return v0

    .line 20
    :cond_1
    iget v0, v0, Landroid/util/TypedValue;->data:I

    .line 22
    return v0
.end method

.method private x(ILcom/google/android/material/timepicker/TimePickerView;Landroid/view/ViewStub;)Lcom/google/android/material/timepicker/l;
    .locals 0
    .param p2    # Lcom/google/android/material/timepicker/TimePickerView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Landroid/view/ViewStub;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-nez p1, :cond_1

    .line 3
    iget-object p1, p0, Lcom/google/android/material/timepicker/g;->g:Lcom/google/android/material/timepicker/j;

    .line 5
    if-nez p1, :cond_0

    .line 7
    new-instance p1, Lcom/google/android/material/timepicker/j;

    .line 9
    iget-object p3, p0, Lcom/google/android/material/timepicker/g;->v:Lcom/google/android/material/timepicker/TimeModel;

    .line 11
    invoke-direct {p1, p2, p3}, Lcom/google/android/material/timepicker/j;-><init>(Lcom/google/android/material/timepicker/TimePickerView;Lcom/google/android/material/timepicker/TimeModel;)V

    .line 14
    :cond_0
    iput-object p1, p0, Lcom/google/android/material/timepicker/g;->g:Lcom/google/android/material/timepicker/j;

    .line 16
    return-object p1

    .line 17
    :cond_1
    iget-object p1, p0, Lcom/google/android/material/timepicker/g;->h:Lcom/google/android/material/timepicker/p;

    .line 19
    if-nez p1, :cond_2

    .line 21
    invoke-virtual {p3}, Landroid/view/ViewStub;->inflate()Landroid/view/View;

    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Landroid/widget/LinearLayout;

    .line 27
    new-instance p2, Lcom/google/android/material/timepicker/p;

    .line 29
    iget-object p3, p0, Lcom/google/android/material/timepicker/g;->v:Lcom/google/android/material/timepicker/TimeModel;

    .line 31
    invoke-direct {p2, p1, p3}, Lcom/google/android/material/timepicker/p;-><init>(Landroid/widget/LinearLayout;Lcom/google/android/material/timepicker/TimeModel;)V

    .line 34
    iput-object p2, p0, Lcom/google/android/material/timepicker/g;->h:Lcom/google/android/material/timepicker/p;

    .line 36
    :cond_2
    iget-object p1, p0, Lcom/google/android/material/timepicker/g;->h:Lcom/google/android/material/timepicker/p;

    .line 38
    invoke-virtual {p1}, Lcom/google/android/material/timepicker/p;->r()V

    .line 41
    iget-object p1, p0, Lcom/google/android/material/timepicker/g;->h:Lcom/google/android/material/timepicker/p;

    .line 43
    invoke-virtual {p1}, Lcom/google/android/material/timepicker/p;->q()V

    .line 46
    iget-object p1, p0, Lcom/google/android/material/timepicker/g;->h:Lcom/google/android/material/timepicker/p;

    .line 48
    return-object p1
.end method

.method private static y(Lcom/google/android/material/timepicker/g$a;)Lcom/google/android/material/timepicker/g;
    .locals 4
    .param p0    # Lcom/google/android/material/timepicker/g$a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/timepicker/g;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/timepicker/g;-><init>()V

    .line 6
    new-instance v1, Landroid/os/Bundle;

    .line 8
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 11
    invoke-static {p0}, Lcom/google/android/material/timepicker/g$a;->a(Lcom/google/android/material/timepicker/g$a;)Lcom/google/android/material/timepicker/TimeModel;

    .line 14
    move-result-object v2

    .line 15
    const-string v3, "TIME_PICKER_TIME_MODEL"

    .line 17
    invoke-virtual {v1, v3, v2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 20
    invoke-static {p0}, Lcom/google/android/material/timepicker/g$a;->b(Lcom/google/android/material/timepicker/g$a;)Ljava/lang/Integer;

    .line 23
    move-result-object v2

    .line 24
    if-eqz v2, :cond_0

    .line 26
    invoke-static {p0}, Lcom/google/android/material/timepicker/g$a;->b(Lcom/google/android/material/timepicker/g$a;)Ljava/lang/Integer;

    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 33
    move-result v2

    .line 34
    const-string v3, "TIME_PICKER_INPUT_MODE"

    .line 36
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 39
    :cond_0
    const-string v2, "TIME_PICKER_TITLE_RES"

    .line 41
    invoke-static {p0}, Lcom/google/android/material/timepicker/g$a;->c(Lcom/google/android/material/timepicker/g$a;)I

    .line 44
    move-result v3

    .line 45
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 48
    invoke-static {p0}, Lcom/google/android/material/timepicker/g$a;->d(Lcom/google/android/material/timepicker/g$a;)Ljava/lang/CharSequence;

    .line 51
    move-result-object v2

    .line 52
    if-eqz v2, :cond_1

    .line 54
    const-string v2, "TIME_PICKER_TITLE_TEXT"

    .line 56
    invoke-static {p0}, Lcom/google/android/material/timepicker/g$a;->d(Lcom/google/android/material/timepicker/g$a;)Ljava/lang/CharSequence;

    .line 59
    move-result-object v3

    .line 60
    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 63
    :cond_1
    const-string v2, "TIME_PICKER_POSITIVE_BUTTON_TEXT_RES"

    .line 65
    invoke-static {p0}, Lcom/google/android/material/timepicker/g$a;->e(Lcom/google/android/material/timepicker/g$a;)I

    .line 68
    move-result v3

    .line 69
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 72
    invoke-static {p0}, Lcom/google/android/material/timepicker/g$a;->f(Lcom/google/android/material/timepicker/g$a;)Ljava/lang/CharSequence;

    .line 75
    move-result-object v2

    .line 76
    if-eqz v2, :cond_2

    .line 78
    const-string v2, "TIME_PICKER_POSITIVE_BUTTON_TEXT"

    .line 80
    invoke-static {p0}, Lcom/google/android/material/timepicker/g$a;->f(Lcom/google/android/material/timepicker/g$a;)Ljava/lang/CharSequence;

    .line 83
    move-result-object v3

    .line 84
    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 87
    :cond_2
    const-string v2, "TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES"

    .line 89
    invoke-static {p0}, Lcom/google/android/material/timepicker/g$a;->g(Lcom/google/android/material/timepicker/g$a;)I

    .line 92
    move-result v3

    .line 93
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 96
    invoke-static {p0}, Lcom/google/android/material/timepicker/g$a;->h(Lcom/google/android/material/timepicker/g$a;)Ljava/lang/CharSequence;

    .line 99
    move-result-object v2

    .line 100
    if-eqz v2, :cond_3

    .line 102
    const-string v2, "TIME_PICKER_NEGATIVE_BUTTON_TEXT"

    .line 104
    invoke-static {p0}, Lcom/google/android/material/timepicker/g$a;->h(Lcom/google/android/material/timepicker/g$a;)Ljava/lang/CharSequence;

    .line 107
    move-result-object v3

    .line 108
    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 111
    :cond_3
    const-string v2, "TIME_PICKER_OVERRIDE_THEME_RES_ID"

    .line 113
    invoke-static {p0}, Lcom/google/android/material/timepicker/g$a;->i(Lcom/google/android/material/timepicker/g$a;)I

    .line 116
    move-result p0

    .line 117
    invoke-virtual {v1, v2, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 120
    invoke-virtual {v0, v1}, Landroidx/fragment/app/Fragment;->setArguments(Landroid/os/Bundle;)V

    .line 123
    return-object v0
.end method


# virtual methods
.method public A(Landroid/content/DialogInterface$OnDismissListener;)Z
    .locals 1
    .param p1    # Landroid/content/DialogInterface$OnDismissListener;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/g;->d:Ljava/util/Set;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public B(Landroid/view/View$OnClickListener;)Z
    .locals 1
    .param p1    # Landroid/view/View$OnClickListener;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/g;->b:Ljava/util/Set;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public C(Landroid/view/View$OnClickListener;)Z
    .locals 1
    .param p1    # Landroid/view/View$OnClickListener;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/g;->a:Ljava/util/Set;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method E(Lcom/google/android/material/timepicker/l;)V
    .locals 0
    .param p1    # Lcom/google/android/material/timepicker/l;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/timepicker/g;->i:Lcom/google/android/material/timepicker/l;

    .line 3
    return-void
.end method

.method public F(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
            to = 0x17L
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/g;->v:Lcom/google/android/material/timepicker/TimeModel;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/timepicker/TimeModel;->g(I)V

    .line 6
    iget-object p1, p0, Lcom/google/android/material/timepicker/g;->i:Lcom/google/android/material/timepicker/l;

    .line 8
    if-eqz p1, :cond_0

    .line 10
    invoke-interface {p1}, Lcom/google/android/material/timepicker/l;->invalidate()V

    .line 13
    :cond_0
    return-void
.end method

.method public G(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
            to = 0x3bL
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/g;->v:Lcom/google/android/material/timepicker/TimeModel;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/timepicker/TimeModel;->h(I)V

    .line 6
    iget-object p1, p0, Lcom/google/android/material/timepicker/g;->i:Lcom/google/android/material/timepicker/l;

    .line 8
    if-eqz p1, :cond_0

    .line 10
    invoke-interface {p1}, Lcom/google/android/material/timepicker/l;->invalidate()V

    .line 13
    :cond_0
    return-void
.end method

.method public b()V
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput v0, p0, Lcom/google/android/material/timepicker/g;->u:I

    .line 4
    iget-object v0, p0, Lcom/google/android/material/timepicker/g;->r:Lcom/google/android/material/button/MaterialButton;

    .line 6
    invoke-direct {p0, v0}, Lcom/google/android/material/timepicker/g;->I(Lcom/google/android/material/button/MaterialButton;)V

    .line 9
    iget-object v0, p0, Lcom/google/android/material/timepicker/g;->h:Lcom/google/android/material/timepicker/p;

    .line 11
    invoke-virtual {v0}, Lcom/google/android/material/timepicker/p;->y()V

    .line 14
    return-void
.end method

.method public j(Landroid/content/DialogInterface$OnCancelListener;)Z
    .locals 1
    .param p1    # Landroid/content/DialogInterface$OnCancelListener;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/g;->c:Ljava/util/Set;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public k(Landroid/content/DialogInterface$OnDismissListener;)Z
    .locals 1
    .param p1    # Landroid/content/DialogInterface$OnDismissListener;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/g;->d:Ljava/util/Set;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public l(Landroid/view/View$OnClickListener;)Z
    .locals 1
    .param p1    # Landroid/view/View$OnClickListener;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/g;->b:Ljava/util/Set;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public m(Landroid/view/View$OnClickListener;)Z
    .locals 1
    .param p1    # Landroid/view/View$OnClickListener;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/g;->a:Ljava/util/Set;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public n()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/g;->c:Ljava/util/Set;

    .line 3
    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 6
    return-void
.end method

.method public o()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/g;->d:Ljava/util/Set;

    .line 3
    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 6
    return-void
.end method

.method public final onCancel(Landroid/content/DialogInterface;)V
    .locals 2
    .param p1    # Landroid/content/DialogInterface;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/g;->c:Ljava/util/Set;

    .line 3
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroid/content/DialogInterface$OnCancelListener;

    .line 19
    invoke-interface {v1, p1}, Landroid/content/DialogInterface$OnCancelListener;->onCancel(Landroid/content/DialogInterface;)V

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onCancel(Landroid/content/DialogInterface;)V

    .line 26
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0
    .param p1    # Landroid/os/Bundle;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onCreate(Landroid/os/Bundle;)V

    .line 4
    if-nez p1, :cond_0

    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 9
    move-result-object p1

    .line 10
    :cond_0
    invoke-direct {p0, p1}, Lcom/google/android/material/timepicker/g;->D(Landroid/os/Bundle;)V

    .line 13
    return-void
.end method

.method public final onCreateDialog(Landroid/os/Bundle;)Landroid/app/Dialog;
    .locals 6
    .param p1    # Landroid/os/Bundle;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance p1, Landroid/app/Dialog;

    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0}, Lcom/google/android/material/timepicker/g;->v()I

    .line 10
    move-result v1

    .line 11
    invoke-direct {p1, v0, v1}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    .line 14
    invoke-virtual {p1}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Lcom/google/android/material/shape/k;

    .line 20
    sget v2, Lk5/a$c;->m9:I

    .line 22
    sget v3, Lk5/a$n;->Sk:I

    .line 24
    const/4 v4, 0x0

    .line 25
    invoke-direct {v1, v0, v4, v2, v3}, Lcom/google/android/material/shape/k;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 28
    sget-object v2, Lk5/a$o;->n8:[I

    .line 30
    sget v3, Lk5/a$c;->m9:I

    .line 32
    sget v5, Lk5/a$n;->Sk:I

    .line 34
    invoke-virtual {v0, v4, v2, v3, v5}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 37
    move-result-object v2

    .line 38
    sget v3, Lk5/a$o;->p8:I

    .line 40
    const/4 v4, 0x0

    .line 41
    invoke-virtual {v2, v3, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 44
    move-result v3

    .line 45
    iput v3, p0, Lcom/google/android/material/timepicker/g;->k:I

    .line 47
    sget v3, Lk5/a$o;->q8:I

    .line 49
    invoke-virtual {v2, v3, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 52
    move-result v3

    .line 53
    iput v3, p0, Lcom/google/android/material/timepicker/g;->j:I

    .line 55
    sget v3, Lk5/a$o;->o8:I

    .line 57
    invoke-virtual {v2, v3, v4}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 60
    move-result v3

    .line 61
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    .line 64
    invoke-virtual {v1, v0}, Lcom/google/android/material/shape/k;->m0(Landroid/content/Context;)V

    .line 67
    invoke-static {v3}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v1, v0}, Lcom/google/android/material/shape/k;->D0(Landroid/content/res/ColorStateList;)V

    .line 74
    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {v0, v1}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 81
    const/4 v2, 0x1

    .line 82
    invoke-virtual {v0, v2}, Landroid/view/Window;->requestFeature(I)Z

    .line 85
    const/4 v2, -0x2

    .line 86
    invoke-virtual {v0, v2, v2}, Landroid/view/Window;->setLayout(II)V

    .line 89
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 92
    move-result-object v0

    .line 93
    invoke-virtual {v0}, Landroid/view/View;->getElevation()F

    .line 96
    move-result v0

    .line 97
    invoke-virtual {v1, v0}, Lcom/google/android/material/shape/k;->C0(F)V

    .line 100
    return-object p1
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 0
    .param p1    # Landroid/view/LayoutInflater;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/view/ViewGroup;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Landroid/os/Bundle;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    sget p3, Lk5/a$k;->M:I

    .line 3
    invoke-virtual {p1, p3, p2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroid/view/ViewGroup;

    .line 9
    sget p2, Lk5/a$h;->P0:I

    .line 11
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 14
    move-result-object p2

    .line 15
    check-cast p2, Lcom/google/android/material/timepicker/TimePickerView;

    .line 17
    iput-object p2, p0, Lcom/google/android/material/timepicker/g;->e:Lcom/google/android/material/timepicker/TimePickerView;

    .line 19
    invoke-virtual {p2, p0}, Lcom/google/android/material/timepicker/TimePickerView;->n0(Lcom/google/android/material/timepicker/TimePickerView$d;)V

    .line 22
    sget p2, Lk5/a$h;->K0:I

    .line 24
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    move-result-object p2

    .line 28
    check-cast p2, Landroid/view/ViewStub;

    .line 30
    iput-object p2, p0, Lcom/google/android/material/timepicker/g;->f:Landroid/view/ViewStub;

    .line 32
    sget p2, Lk5/a$h;->N0:I

    .line 34
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 37
    move-result-object p2

    .line 38
    check-cast p2, Lcom/google/android/material/button/MaterialButton;

    .line 40
    iput-object p2, p0, Lcom/google/android/material/timepicker/g;->r:Lcom/google/android/material/button/MaterialButton;

    .line 42
    sget p2, Lk5/a$h;->O0:I

    .line 44
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 47
    move-result-object p2

    .line 48
    check-cast p2, Landroid/widget/Button;

    .line 50
    iput-object p2, p0, Lcom/google/android/material/timepicker/g;->s:Landroid/widget/Button;

    .line 52
    sget p2, Lk5/a$h;->L0:I

    .line 54
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 57
    move-result-object p2

    .line 58
    check-cast p2, Landroid/widget/Button;

    .line 60
    iput-object p2, p0, Lcom/google/android/material/timepicker/g;->t:Landroid/widget/Button;

    .line 62
    sget p2, Lk5/a$h;->k0:I

    .line 64
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 67
    move-result-object p2

    .line 68
    check-cast p2, Landroid/widget/TextView;

    .line 70
    iget p3, p0, Lcom/google/android/material/timepicker/g;->l:I

    .line 72
    if-eqz p3, :cond_0

    .line 74
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setText(I)V

    .line 77
    goto :goto_0

    .line 78
    :cond_0
    iget-object p3, p0, Lcom/google/android/material/timepicker/g;->m:Ljava/lang/CharSequence;

    .line 80
    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 83
    move-result p3

    .line 84
    if-nez p3, :cond_1

    .line 86
    iget-object p3, p0, Lcom/google/android/material/timepicker/g;->m:Ljava/lang/CharSequence;

    .line 88
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 91
    :cond_1
    :goto_0
    iget-object p2, p0, Lcom/google/android/material/timepicker/g;->r:Lcom/google/android/material/button/MaterialButton;

    .line 93
    invoke-direct {p0, p2}, Lcom/google/android/material/timepicker/g;->I(Lcom/google/android/material/button/MaterialButton;)V

    .line 96
    iget-object p2, p0, Lcom/google/android/material/timepicker/g;->s:Landroid/widget/Button;

    .line 98
    new-instance p3, Lcom/google/android/material/timepicker/c;

    .line 100
    invoke-direct {p3, p0, p1}, Lcom/google/android/material/timepicker/c;-><init>(Lcom/google/android/material/timepicker/g;Landroid/view/ViewGroup;)V

    .line 103
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 106
    iget p2, p0, Lcom/google/android/material/timepicker/g;->n:I

    .line 108
    if-eqz p2, :cond_2

    .line 110
    iget-object p3, p0, Lcom/google/android/material/timepicker/g;->s:Landroid/widget/Button;

    .line 112
    invoke-virtual {p3, p2}, Landroid/widget/TextView;->setText(I)V

    .line 115
    goto :goto_1

    .line 116
    :cond_2
    iget-object p2, p0, Lcom/google/android/material/timepicker/g;->o:Ljava/lang/CharSequence;

    .line 118
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 121
    move-result p2

    .line 122
    if-nez p2, :cond_3

    .line 124
    iget-object p2, p0, Lcom/google/android/material/timepicker/g;->s:Landroid/widget/Button;

    .line 126
    iget-object p3, p0, Lcom/google/android/material/timepicker/g;->o:Ljava/lang/CharSequence;

    .line 128
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 131
    :cond_3
    :goto_1
    iget-object p2, p0, Lcom/google/android/material/timepicker/g;->t:Landroid/widget/Button;

    .line 133
    new-instance p3, Lcom/google/android/material/timepicker/d;

    .line 135
    invoke-direct {p3, p0}, Lcom/google/android/material/timepicker/d;-><init>(Lcom/google/android/material/timepicker/g;)V

    .line 138
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 141
    iget p2, p0, Lcom/google/android/material/timepicker/g;->p:I

    .line 143
    if-eqz p2, :cond_4

    .line 145
    iget-object p3, p0, Lcom/google/android/material/timepicker/g;->t:Landroid/widget/Button;

    .line 147
    invoke-virtual {p3, p2}, Landroid/widget/TextView;->setText(I)V

    .line 150
    goto :goto_2

    .line 151
    :cond_4
    iget-object p2, p0, Lcom/google/android/material/timepicker/g;->q:Ljava/lang/CharSequence;

    .line 153
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 156
    move-result p2

    .line 157
    if-nez p2, :cond_5

    .line 159
    iget-object p2, p0, Lcom/google/android/material/timepicker/g;->t:Landroid/widget/Button;

    .line 161
    iget-object p3, p0, Lcom/google/android/material/timepicker/g;->q:Ljava/lang/CharSequence;

    .line 163
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 166
    :cond_5
    :goto_2
    invoke-direct {p0}, Lcom/google/android/material/timepicker/g;->H()V

    .line 169
    iget-object p2, p0, Lcom/google/android/material/timepicker/g;->r:Lcom/google/android/material/button/MaterialButton;

    .line 171
    new-instance p3, Lcom/google/android/material/timepicker/e;

    .line 173
    invoke-direct {p3, p0}, Lcom/google/android/material/timepicker/e;-><init>(Lcom/google/android/material/timepicker/g;)V

    .line 176
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 179
    return-object p1
.end method

.method public onDestroyView()V
    .locals 2

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/fragment/app/o;->onDestroyView()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/google/android/material/timepicker/g;->i:Lcom/google/android/material/timepicker/l;

    .line 7
    iput-object v0, p0, Lcom/google/android/material/timepicker/g;->g:Lcom/google/android/material/timepicker/j;

    .line 9
    iput-object v0, p0, Lcom/google/android/material/timepicker/g;->h:Lcom/google/android/material/timepicker/p;

    .line 11
    iget-object v1, p0, Lcom/google/android/material/timepicker/g;->e:Lcom/google/android/material/timepicker/TimePickerView;

    .line 13
    if-eqz v1, :cond_0

    .line 15
    invoke-virtual {v1, v0}, Lcom/google/android/material/timepicker/TimePickerView;->n0(Lcom/google/android/material/timepicker/TimePickerView$d;)V

    .line 18
    iput-object v0, p0, Lcom/google/android/material/timepicker/g;->e:Lcom/google/android/material/timepicker/TimePickerView;

    .line 20
    :cond_0
    return-void
.end method

.method public final onDismiss(Landroid/content/DialogInterface;)V
    .locals 2
    .param p1    # Landroid/content/DialogInterface;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/g;->d:Ljava/util/Set;

    .line 3
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroid/content/DialogInterface$OnDismissListener;

    .line 19
    invoke-interface {v1, p1}, Landroid/content/DialogInterface$OnDismissListener;->onDismiss(Landroid/content/DialogInterface;)V

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onDismiss(Landroid/content/DialogInterface;)V

    .line 26
    return-void
.end method

.method public onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 2
    .param p1    # Landroid/os/Bundle;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 4
    const-string v0, "TIME_PICKER_TIME_MODEL"

    .line 6
    iget-object v1, p0, Lcom/google/android/material/timepicker/g;->v:Lcom/google/android/material/timepicker/TimeModel;

    .line 8
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 11
    const-string v0, "TIME_PICKER_INPUT_MODE"

    .line 13
    iget v1, p0, Lcom/google/android/material/timepicker/g;->u:I

    .line 15
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 18
    const-string v0, "TIME_PICKER_TITLE_RES"

    .line 20
    iget v1, p0, Lcom/google/android/material/timepicker/g;->l:I

    .line 22
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 25
    const-string v0, "TIME_PICKER_TITLE_TEXT"

    .line 27
    iget-object v1, p0, Lcom/google/android/material/timepicker/g;->m:Ljava/lang/CharSequence;

    .line 29
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 32
    const-string v0, "TIME_PICKER_POSITIVE_BUTTON_TEXT_RES"

    .line 34
    iget v1, p0, Lcom/google/android/material/timepicker/g;->n:I

    .line 36
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 39
    const-string v0, "TIME_PICKER_POSITIVE_BUTTON_TEXT"

    .line 41
    iget-object v1, p0, Lcom/google/android/material/timepicker/g;->o:Ljava/lang/CharSequence;

    .line 43
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 46
    const-string v0, "TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES"

    .line 48
    iget v1, p0, Lcom/google/android/material/timepicker/g;->p:I

    .line 50
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 53
    const-string v0, "TIME_PICKER_NEGATIVE_BUTTON_TEXT"

    .line 55
    iget-object v1, p0, Lcom/google/android/material/timepicker/g;->q:Ljava/lang/CharSequence;

    .line 57
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 60
    const-string v0, "TIME_PICKER_OVERRIDE_THEME_RES_ID"

    .line 62
    iget v1, p0, Lcom/google/android/material/timepicker/g;->w:I

    .line 64
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 67
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/os/Bundle;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/fragment/app/Fragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 4
    iget-object p2, p0, Lcom/google/android/material/timepicker/g;->i:Lcom/google/android/material/timepicker/l;

    .line 6
    instance-of p2, p2, Lcom/google/android/material/timepicker/p;

    .line 8
    if-eqz p2, :cond_0

    .line 10
    new-instance p2, Lcom/google/android/material/timepicker/f;

    .line 12
    invoke-direct {p2, p0}, Lcom/google/android/material/timepicker/f;-><init>(Lcom/google/android/material/timepicker/g;)V

    .line 15
    const-wide/16 v0, 0x64

    .line 17
    invoke-virtual {p1, p2, v0, v1}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 20
    :cond_0
    return-void
.end method

.method public p()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/g;->b:Ljava/util/Set;

    .line 3
    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 6
    return-void
.end method

.method public q()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/g;->a:Ljava/util/Set;

    .line 3
    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 6
    return-void
.end method

.method public r()I
    .locals 1
    .annotation build Landroidx/annotation/g0;
        from = 0x0L
        to = 0x17L
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/g;->v:Lcom/google/android/material/timepicker/TimeModel;

    .line 3
    iget v0, v0, Lcom/google/android/material/timepicker/TimeModel;->b:I

    .line 5
    rem-int/lit8 v0, v0, 0x18

    .line 7
    return v0
.end method

.method public s()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/timepicker/g;->u:I

    .line 3
    return v0
.end method

.method public setCancelable(Z)V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->setCancelable(Z)V

    .line 4
    invoke-direct {p0}, Lcom/google/android/material/timepicker/g;->H()V

    .line 7
    return-void
.end method

.method public t()I
    .locals 1
    .annotation build Landroidx/annotation/g0;
        from = 0x0L
        to = 0x3bL
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/g;->v:Lcom/google/android/material/timepicker/TimeModel;

    .line 3
    iget v0, v0, Lcom/google/android/material/timepicker/TimeModel;->c:I

    .line 5
    return v0
.end method

.method w()Lcom/google/android/material/timepicker/j;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/g;->g:Lcom/google/android/material/timepicker/j;

    .line 3
    return-object v0
.end method

.method public z(Landroid/content/DialogInterface$OnCancelListener;)Z
    .locals 1
    .param p1    # Landroid/content/DialogInterface$OnCancelListener;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/g;->c:Ljava/util/Set;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method
