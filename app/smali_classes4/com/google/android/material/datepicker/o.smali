.class public Lcom/google/android/material/datepicker/o;
.super Landroidx/fragment/app/o;
.source "MaterialDatePicker.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/datepicker/o$c;,
        Lcom/google/android/material/datepicker/o$d;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<S:",
        "Ljava/lang/Object;",
        ">",
        "Landroidx/fragment/app/o;"
    }
.end annotation


# static fields
.field static final A2:Ljava/lang/Object;

.field public static final B2:I = 0x0

.field public static final C2:I = 0x1

.field private static final E:Ljava/lang/String;

.field private static final F:Ljava/lang/String;

.field private static final G:Ljava/lang/String;

.field private static final H:Ljava/lang/String;

.field private static final I:Ljava/lang/String;

.field private static final L:Ljava/lang/String;

.field private static final M:Ljava/lang/String;

.field private static final Q:Ljava/lang/String;

.field private static final Q1:Ljava/lang/String;

.field private static final X:Ljava/lang/String;

.field private static final Y:Ljava/lang/String;

.field private static final Z:Ljava/lang/String;

.field private static final p0:Ljava/lang/String;

.field private static final p1:Ljava/lang/String;

.field private static final p2:Ljava/lang/String;

.field private static final w2:Ljava/lang/String;

.field private static final x2:Ljava/lang/String;

.field static final y2:Ljava/lang/Object;

.field static final z2:Ljava/lang/Object;


# instance fields
.field private A:Landroid/widget/Button;

.field private B:Z

.field private C:Ljava/lang/CharSequence;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private D:Ljava/lang/CharSequence;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final a:Ljava/util/LinkedHashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedHashSet<",
            "Lcom/google/android/material/datepicker/p<",
            "-TS;>;>;"
        }
    .end annotation
.end field

.field private final b:Ljava/util/LinkedHashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedHashSet<",
            "Landroid/view/View$OnClickListener;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Ljava/util/LinkedHashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedHashSet<",
            "Landroid/content/DialogInterface$OnCancelListener;",
            ">;"
        }
    .end annotation
.end field

.field private final d:Ljava/util/LinkedHashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedHashSet<",
            "Landroid/content/DialogInterface$OnDismissListener;",
            ">;"
        }
    .end annotation
.end field

.field private e:I
    .annotation build Landroidx/annotation/h1;
    .end annotation
.end field

.field private f:Lcom/google/android/material/datepicker/DateSelector;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/material/datepicker/DateSelector<",
            "TS;>;"
        }
    .end annotation
.end field

.field private g:Lcom/google/android/material/datepicker/w;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/material/datepicker/w<",
            "TS;>;"
        }
    .end annotation
.end field

.field private h:Lcom/google/android/material/datepicker/CalendarConstraints;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private i:Lcom/google/android/material/datepicker/DayViewDecorator;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private j:Lcom/google/android/material/datepicker/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/material/datepicker/j<",
            "TS;>;"
        }
    .end annotation
.end field

.field private k:I
    .annotation build Landroidx/annotation/g1;
    .end annotation
.end field

.field private l:Ljava/lang/CharSequence;

.field private m:Z

.field private n:I

.field private o:I
    .annotation build Landroidx/annotation/g1;
    .end annotation
.end field

.field private p:Ljava/lang/CharSequence;

.field private q:I
    .annotation build Landroidx/annotation/g1;
    .end annotation
.end field

.field private r:Ljava/lang/CharSequence;

.field private s:I
    .annotation build Landroidx/annotation/g1;
    .end annotation
.end field

.field private t:Ljava/lang/CharSequence;

.field private u:I
    .annotation build Landroidx/annotation/g1;
    .end annotation
.end field

.field private v:Ljava/lang/CharSequence;

.field private w:Landroid/widget/TextView;

.field private x:Landroid/widget/TextView;

.field private y:Lcom/google/android/material/internal/CheckableImageButton;

.field private z:Lcom/google/android/material/shape/k;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY"

    sput-object v0, Lcom/google/android/material/datepicker/o;->Q1:Ljava/lang/String;

    const-string v0, "NEGATIVE_BUTTON_TEXT_KEY"

    sput-object v0, Lcom/google/android/material/datepicker/o;->p0:Ljava/lang/String;

    const-string v0, "NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY"

    sput-object v0, Lcom/google/android/material/datepicker/o;->p1:Ljava/lang/String;

    const-string v0, "INPUT_MODE_KEY"

    sput-object v0, Lcom/google/android/material/datepicker/o;->p2:Ljava/lang/String;

    const-string v0, "OVERRIDE_THEME_RES_ID"

    sput-object v0, Lcom/google/android/material/datepicker/o;->E:Ljava/lang/String;

    const-string v0, "DATE_SELECTOR_KEY"

    sput-object v0, Lcom/google/android/material/datepicker/o;->F:Ljava/lang/String;

    const-string v0, "CALENDAR_CONSTRAINTS_KEY"

    sput-object v0, Lcom/google/android/material/datepicker/o;->G:Ljava/lang/String;

    const-string v0, "DAY_VIEW_DECORATOR_KEY"

    sput-object v0, Lcom/google/android/material/datepicker/o;->H:Ljava/lang/String;

    const-string v0, "TITLE_TEXT_RES_ID_KEY"

    sput-object v0, Lcom/google/android/material/datepicker/o;->I:Ljava/lang/String;

    const-string v0, "TITLE_TEXT_KEY"

    sput-object v0, Lcom/google/android/material/datepicker/o;->L:Ljava/lang/String;

    const-string v0, "POSITIVE_BUTTON_TEXT_RES_ID_KEY"

    sput-object v0, Lcom/google/android/material/datepicker/o;->M:Ljava/lang/String;

    const-string v0, "POSITIVE_BUTTON_TEXT_KEY"

    sput-object v0, Lcom/google/android/material/datepicker/o;->Q:Ljava/lang/String;

    const-string v0, "POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY"

    sput-object v0, Lcom/google/android/material/datepicker/o;->X:Ljava/lang/String;

    const-string v0, "POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY"

    sput-object v0, Lcom/google/android/material/datepicker/o;->Y:Ljava/lang/String;

    const-string v0, "NEGATIVE_BUTTON_TEXT_RES_ID_KEY"

    sput-object v0, Lcom/google/android/material/datepicker/o;->Z:Ljava/lang/String;

    const-string v0, "TEXT_INPUT_FRAGMENT_TAG"

    sput-object v0, Lcom/google/android/material/datepicker/o;->x2:Ljava/lang/String;

    const-string v0, "CALENDAR_FRAGMENT_TAG"

    sput-object v0, Lcom/google/android/material/datepicker/o;->w2:Ljava/lang/String;

    .line 1
    const-string v0, "CONFIRM_BUTTON_TAG"

    .line 3
    sput-object v0, Lcom/google/android/material/datepicker/o;->y2:Ljava/lang/Object;

    .line 5
    const-string v0, "CANCEL_BUTTON_TAG"

    .line 7
    sput-object v0, Lcom/google/android/material/datepicker/o;->z2:Ljava/lang/Object;

    .line 9
    const-string v0, "TOGGLE_BUTTON_TAG"

    .line 11
    sput-object v0, Lcom/google/android/material/datepicker/o;->A2:Ljava/lang/Object;

    .line 13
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
    iput-object v0, p0, Lcom/google/android/material/datepicker/o;->a:Ljava/util/LinkedHashSet;

    .line 11
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 13
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 16
    iput-object v0, p0, Lcom/google/android/material/datepicker/o;->b:Ljava/util/LinkedHashSet;

    .line 18
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 20
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 23
    iput-object v0, p0, Lcom/google/android/material/datepicker/o;->c:Ljava/util/LinkedHashSet;

    .line 25
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 27
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 30
    iput-object v0, p0, Lcom/google/android/material/datepicker/o;->d:Ljava/util/LinkedHashSet;

    .line 32
    return-void
.end method

.method static A(Landroid/content/Context;)Z
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    const v0, 0x101020d

    .line 4
    invoke-static {p0, v0}, Lcom/google/android/material/datepicker/o;->G(Landroid/content/Context;I)Z

    .line 7
    move-result p0

    .line 8
    return p0
.end method

.method private B()Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 8
    move-result-object v0

    .line 9
    iget v0, v0, Landroid/content/res/Configuration;->orientation:I

    .line 11
    const/4 v1, 0x2

    .line 12
    if-ne v0, v1, :cond_0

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

.method static C(Landroid/content/Context;)Z
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    sget v0, Lk5/a$c;->ra:I

    .line 3
    invoke-static {p0, v0}, Lcom/google/android/material/datepicker/o;->G(Landroid/content/Context;I)Z

    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method static D(Lcom/google/android/material/datepicker/o$c;)Lcom/google/android/material/datepicker/o;
    .locals 4
    .param p0    # Lcom/google/android/material/datepicker/o$c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<S:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/google/android/material/datepicker/o$c<",
            "TS;>;)",
            "Lcom/google/android/material/datepicker/o<",
            "TS;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/datepicker/o;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/datepicker/o;-><init>()V

    .line 6
    new-instance v1, Landroid/os/Bundle;

    .line 8
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 11
    iget v2, p0, Lcom/google/android/material/datepicker/o$c;->b:I

    .line 13
    const-string v3, "OVERRIDE_THEME_RES_ID"

    .line 15
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 18
    const-string v2, "DATE_SELECTOR_KEY"

    .line 20
    iget-object v3, p0, Lcom/google/android/material/datepicker/o$c;->a:Lcom/google/android/material/datepicker/DateSelector;

    .line 22
    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 25
    const-string v2, "CALENDAR_CONSTRAINTS_KEY"

    .line 27
    iget-object v3, p0, Lcom/google/android/material/datepicker/o$c;->c:Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 29
    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 32
    const-string v2, "DAY_VIEW_DECORATOR_KEY"

    .line 34
    iget-object v3, p0, Lcom/google/android/material/datepicker/o$c;->d:Lcom/google/android/material/datepicker/DayViewDecorator;

    .line 36
    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 39
    const-string v2, "TITLE_TEXT_RES_ID_KEY"

    .line 41
    iget v3, p0, Lcom/google/android/material/datepicker/o$c;->e:I

    .line 43
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 46
    const-string v2, "TITLE_TEXT_KEY"

    .line 48
    iget-object v3, p0, Lcom/google/android/material/datepicker/o$c;->f:Ljava/lang/CharSequence;

    .line 50
    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 53
    const-string v2, "INPUT_MODE_KEY"

    .line 55
    iget v3, p0, Lcom/google/android/material/datepicker/o$c;->p:I

    .line 57
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 60
    const-string v2, "POSITIVE_BUTTON_TEXT_RES_ID_KEY"

    .line 62
    iget v3, p0, Lcom/google/android/material/datepicker/o$c;->g:I

    .line 64
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 67
    const-string v2, "POSITIVE_BUTTON_TEXT_KEY"

    .line 69
    iget-object v3, p0, Lcom/google/android/material/datepicker/o$c;->h:Ljava/lang/CharSequence;

    .line 71
    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 74
    const-string v2, "POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY"

    .line 76
    iget v3, p0, Lcom/google/android/material/datepicker/o$c;->i:I

    .line 78
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 81
    const-string v2, "POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY"

    .line 83
    iget-object v3, p0, Lcom/google/android/material/datepicker/o$c;->j:Ljava/lang/CharSequence;

    .line 85
    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 88
    const-string v2, "NEGATIVE_BUTTON_TEXT_RES_ID_KEY"

    .line 90
    iget v3, p0, Lcom/google/android/material/datepicker/o$c;->k:I

    .line 92
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 95
    const-string v2, "NEGATIVE_BUTTON_TEXT_KEY"

    .line 97
    iget-object v3, p0, Lcom/google/android/material/datepicker/o$c;->l:Ljava/lang/CharSequence;

    .line 99
    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 102
    const-string v2, "NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY"

    .line 104
    iget v3, p0, Lcom/google/android/material/datepicker/o$c;->m:I

    .line 106
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 109
    const-string v2, "NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY"

    .line 111
    iget-object p0, p0, Lcom/google/android/material/datepicker/o$c;->n:Ljava/lang/CharSequence;

    .line 113
    invoke-virtual {v1, v2, p0}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 116
    invoke-virtual {v0, v1}, Landroidx/fragment/app/Fragment;->setArguments(Landroid/os/Bundle;)V

    .line 119
    return-object v0
.end method

.method static G(Landroid/content/Context;I)Z
    .locals 2
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    sget v0, Lk5/a$c;->J8:I

    .line 3
    const-class v1, Lcom/google/android/material/datepicker/j;

    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 8
    move-result-object v1

    .line 9
    invoke-static {p0, v0, v1}, Lcom/google/android/material/resources/b;->m(Landroid/content/Context;ILjava/lang/String;)Landroid/util/TypedValue;

    .line 12
    move-result-object v0

    .line 13
    iget v0, v0, Landroid/util/TypedValue;->data:I

    .line 15
    filled-new-array {p1}, [I

    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p0, v0, p1}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    .line 22
    move-result-object p0

    .line 23
    const/4 p1, 0x0

    .line 24
    invoke-virtual {p0, p1, p1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 27
    move-result p1

    .line 28
    invoke-virtual {p0}, Landroid/content/res/TypedArray;->recycle()V

    .line 31
    return p1
.end method

.method private L()V
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Lcom/google/android/material/datepicker/o;->y(Landroid/content/Context;)I

    .line 8
    move-result v0

    .line 9
    iget v1, p0, Lcom/google/android/material/datepicker/o;->n:I

    .line 11
    const/4 v2, 0x1

    .line 12
    if-ne v1, v2, :cond_0

    .line 14
    const-string v1, "TEXT_INPUT_FRAGMENT_TAG"

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const-string v1, "CALENDAR_FRAGMENT_TAG"

    .line 19
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getChildFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {v3, v1}, Landroidx/fragment/app/FragmentManager;->w0(Ljava/lang/String;)Landroidx/fragment/app/Fragment;

    .line 26
    move-result-object v3

    .line 27
    instance-of v4, v3, Lcom/google/android/material/datepicker/w;

    .line 29
    if-eqz v4, :cond_1

    .line 31
    check-cast v3, Lcom/google/android/material/datepicker/w;

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    const/4 v3, 0x0

    .line 35
    :goto_1
    if-nez v3, :cond_3

    .line 37
    iget v3, p0, Lcom/google/android/material/datepicker/o;->n:I

    .line 39
    if-ne v3, v2, :cond_2

    .line 41
    invoke-direct {p0}, Lcom/google/android/material/datepicker/o;->r()Lcom/google/android/material/datepicker/DateSelector;

    .line 44
    move-result-object v2

    .line 45
    iget-object v3, p0, Lcom/google/android/material/datepicker/o;->h:Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 47
    invoke-static {v2, v0, v3}, Lcom/google/android/material/datepicker/r;->i(Lcom/google/android/material/datepicker/DateSelector;ILcom/google/android/material/datepicker/CalendarConstraints;)Lcom/google/android/material/datepicker/r;

    .line 50
    move-result-object v3

    .line 51
    goto :goto_2

    .line 52
    :cond_2
    invoke-direct {p0}, Lcom/google/android/material/datepicker/o;->r()Lcom/google/android/material/datepicker/DateSelector;

    .line 55
    move-result-object v2

    .line 56
    iget-object v3, p0, Lcom/google/android/material/datepicker/o;->h:Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 58
    iget-object v4, p0, Lcom/google/android/material/datepicker/o;->i:Lcom/google/android/material/datepicker/DayViewDecorator;

    .line 60
    invoke-static {v2, v0, v3, v4}, Lcom/google/android/material/datepicker/j;->E(Lcom/google/android/material/datepicker/DateSelector;ILcom/google/android/material/datepicker/CalendarConstraints;Lcom/google/android/material/datepicker/DayViewDecorator;)Lcom/google/android/material/datepicker/j;

    .line 63
    move-result-object v3

    .line 64
    iput-object v3, p0, Lcom/google/android/material/datepicker/o;->j:Lcom/google/android/material/datepicker/j;

    .line 66
    :cond_3
    :goto_2
    iput-object v3, p0, Lcom/google/android/material/datepicker/o;->g:Lcom/google/android/material/datepicker/w;

    .line 68
    new-instance v0, Lcom/google/android/material/datepicker/o$b;

    .line 70
    invoke-direct {v0, p0}, Lcom/google/android/material/datepicker/o$b;-><init>(Lcom/google/android/material/datepicker/o;)V

    .line 73
    invoke-virtual {v3, v0}, Lcom/google/android/material/datepicker/w;->e(Lcom/google/android/material/datepicker/v;)Z

    .line 76
    invoke-direct {p0}, Lcom/google/android/material/datepicker/o;->P()V

    .line 79
    invoke-virtual {p0}, Lcom/google/android/material/datepicker/o;->u()Ljava/lang/String;

    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {p0, v0}, Lcom/google/android/material/datepicker/o;->O(Ljava/lang/String;)V

    .line 86
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getChildFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 89
    move-result-object v0

    .line 90
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->w()Landroidx/fragment/app/w0;

    .line 93
    move-result-object v0

    .line 94
    sget v2, Lk5/a$h;->d1:I

    .line 96
    iget-object v3, p0, Lcom/google/android/material/datepicker/o;->g:Lcom/google/android/material/datepicker/w;

    .line 98
    invoke-virtual {v0, v2, v3, v1}, Landroidx/fragment/app/w0;->D(ILandroidx/fragment/app/Fragment;Ljava/lang/String;)Landroidx/fragment/app/w0;

    .line 101
    invoke-virtual {v0}, Landroidx/fragment/app/w0;->s()V

    .line 104
    return-void
.end method

.method public static M()J
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Lcom/google/android/material/datepicker/Month;->d()Lcom/google/android/material/datepicker/Month;

    .line 4
    move-result-object v0

    .line 5
    iget-wide v0, v0, Lcom/google/android/material/datepicker/Month;->f:J

    .line 7
    return-wide v0
.end method

.method public static N()J
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Lcom/google/android/material/datepicker/z;->v()Ljava/util/Calendar;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/util/Calendar;->getTimeInMillis()J

    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method private P()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/o;->w:Landroid/widget/TextView;

    .line 3
    iget v1, p0, Lcom/google/android/material/datepicker/o;->n:I

    .line 5
    const/4 v2, 0x1

    .line 6
    if-ne v1, v2, :cond_0

    .line 8
    invoke-direct {p0}, Lcom/google/android/material/datepicker/o;->B()Z

    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 14
    iget-object v1, p0, Lcom/google/android/material/datepicker/o;->D:Ljava/lang/CharSequence;

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/google/android/material/datepicker/o;->C:Ljava/lang/CharSequence;

    .line 19
    :goto_0
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 22
    return-void
.end method

.method private Q(Lcom/google/android/material/internal/CheckableImageButton;)V
    .locals 2
    .param p1    # Lcom/google/android/material/internal/CheckableImageButton;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/datepicker/o;->n:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 9
    move-result-object p1

    .line 10
    sget v0, Lk5/a$m;->w1:I

    .line 12
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 15
    move-result-object p1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 20
    move-result-object p1

    .line 21
    sget v0, Lk5/a$m;->z1:I

    .line 23
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 26
    move-result-object p1

    .line 27
    :goto_0
    iget-object v0, p0, Lcom/google/android/material/datepicker/o;->y:Lcom/google/android/material/internal/CheckableImageButton;

    .line 29
    invoke-virtual {v0, p1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 32
    return-void
.end method

.method private R(Lcom/google/android/material/internal/CheckableImageButton;)V
    .locals 2
    .param p1    # Lcom/google/android/material/internal/CheckableImageButton;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/datepicker/o;->n:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 9
    move-result-object p1

    .line 10
    sget v0, Lk5/a$m;->x1:I

    .line 12
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 15
    move-result-object p1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 20
    move-result-object p1

    .line 21
    sget v0, Lk5/a$m;->A1:I

    .line 23
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 26
    move-result-object p1

    .line 27
    :goto_0
    iget-object v0, p0, Lcom/google/android/material/datepicker/o;->y:Lcom/google/android/material/internal/CheckableImageButton;

    .line 29
    invoke-static {v0, p1}, Landroidx/appcompat/widget/e2;->a(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 32
    return-void
.end method

.method public static synthetic e(Lcom/google/android/material/datepicker/o;Landroid/view/View;)V
    .locals 1

    .prologue
    .line 1
    iget-object p1, p0, Lcom/google/android/material/datepicker/o;->A:Landroid/widget/Button;

    .line 3
    invoke-direct {p0}, Lcom/google/android/material/datepicker/o;->r()Lcom/google/android/material/datepicker/DateSelector;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/google/android/material/datepicker/DateSelector;->I1()Z

    .line 10
    move-result v0

    .line 11
    invoke-virtual {p1, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 14
    iget-object p1, p0, Lcom/google/android/material/datepicker/o;->y:Lcom/google/android/material/internal/CheckableImageButton;

    .line 16
    invoke-virtual {p1}, Lcom/google/android/material/internal/CheckableImageButton;->toggle()V

    .line 19
    iget p1, p0, Lcom/google/android/material/datepicker/o;->n:I

    .line 21
    const/4 v0, 0x1

    .line 22
    if-ne p1, v0, :cond_0

    .line 24
    const/4 v0, 0x0

    .line 25
    :cond_0
    iput v0, p0, Lcom/google/android/material/datepicker/o;->n:I

    .line 27
    iget-object p1, p0, Lcom/google/android/material/datepicker/o;->y:Lcom/google/android/material/internal/CheckableImageButton;

    .line 29
    invoke-direct {p0, p1}, Lcom/google/android/material/datepicker/o;->Q(Lcom/google/android/material/internal/CheckableImageButton;)V

    .line 32
    iget-object p1, p0, Lcom/google/android/material/datepicker/o;->y:Lcom/google/android/material/internal/CheckableImageButton;

    .line 34
    invoke-direct {p0, p1}, Lcom/google/android/material/datepicker/o;->R(Lcom/google/android/material/internal/CheckableImageButton;)V

    .line 37
    invoke-direct {p0}, Lcom/google/android/material/datepicker/o;->L()V

    .line 40
    return-void
.end method

.method static synthetic f(Lcom/google/android/material/datepicker/o;)Lcom/google/android/material/datepicker/DateSelector;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/datepicker/o;->r()Lcom/google/android/material/datepicker/DateSelector;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic g(Lcom/google/android/material/datepicker/o;)Landroid/widget/Button;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/datepicker/o;->A:Landroid/widget/Button;

    .line 3
    return-object p0
.end method

.method private static p(Landroid/content/Context;)Landroid/graphics/drawable/Drawable;
    .locals 3
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/graphics/drawable/StateListDrawable;

    .line 3
    invoke-direct {v0}, Landroid/graphics/drawable/StateListDrawable;-><init>()V

    .line 6
    const v1, 0x10100a0

    .line 9
    filled-new-array {v1}, [I

    .line 12
    move-result-object v1

    .line 13
    sget v2, Lk5/a$g;->g0:I

    .line 15
    invoke-static {p0, v2}, Le/a;->b(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/graphics/drawable/StateListDrawable;->addState([ILandroid/graphics/drawable/Drawable;)V

    .line 22
    const/4 v1, 0x0

    .line 23
    new-array v1, v1, [I

    .line 25
    sget v2, Lk5/a$g;->i0:I

    .line 27
    invoke-static {p0, v2}, Le/a;->b(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {v0, v1, p0}, Landroid/graphics/drawable/StateListDrawable;->addState([ILandroid/graphics/drawable/Drawable;)V

    .line 34
    return-object v0
.end method

.method private q(Landroid/view/Window;)V
    .locals 10

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/datepicker/o;->B:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireView()Landroid/view/View;

    .line 9
    move-result-object v0

    .line 10
    sget v1, Lk5/a$h;->h0:I

    .line 12
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 15
    move-result-object v5

    .line 16
    invoke-static {v5}, Lcom/google/android/material/internal/g0;->j(Landroid/view/View;)Ljava/lang/Integer;

    .line 19
    move-result-object v0

    .line 20
    const/4 v1, 0x0

    .line 21
    const/4 v9, 0x1

    .line 22
    invoke-static {p1, v9, v0, v1}, Lcom/google/android/material/internal/e;->b(Landroid/view/Window;ZLjava/lang/Integer;Ljava/lang/Integer;)V

    .line 25
    invoke-virtual {v5}, Landroid/view/View;->getPaddingTop()I

    .line 28
    move-result v7

    .line 29
    invoke-virtual {v5}, Landroid/view/View;->getPaddingLeft()I

    .line 32
    move-result v6

    .line 33
    invoke-virtual {v5}, Landroid/view/View;->getPaddingRight()I

    .line 36
    move-result v8

    .line 37
    invoke-virtual {v5}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 40
    move-result-object p1

    .line 41
    iget v4, p1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 43
    new-instance v2, Lcom/google/android/material/datepicker/o$a;

    .line 45
    move-object v3, p0

    .line 46
    invoke-direct/range {v2 .. v8}, Lcom/google/android/material/datepicker/o$a;-><init>(Lcom/google/android/material/datepicker/o;ILandroid/view/View;III)V

    .line 49
    invoke-static {v5, v2}, Landroidx/core/view/y1;->l2(Landroid/view/View;Landroidx/core/view/d1;)V

    .line 52
    iput-boolean v9, v3, Lcom/google/android/material/datepicker/o;->B:Z

    .line 54
    return-void
.end method

.method private r()Lcom/google/android/material/datepicker/DateSelector;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/android/material/datepicker/DateSelector<",
            "TS;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/o;->f:Lcom/google/android/material/datepicker/DateSelector;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 8
    move-result-object v0

    .line 9
    const-string v1, "DATE_SELECTOR_KEY"

    .line 11
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lcom/google/android/material/datepicker/DateSelector;

    .line 17
    iput-object v0, p0, Lcom/google/android/material/datepicker/o;->f:Lcom/google/android/material/datepicker/DateSelector;

    .line 19
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/datepicker/o;->f:Lcom/google/android/material/datepicker/DateSelector;

    .line 21
    return-object v0
.end method

.method private static s(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
    .locals 3
    .param p0    # Ljava/lang/CharSequence;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    if-eqz p0, :cond_1

    .line 3
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    const-string v1, "\n"

    .line 9
    invoke-static {v0, v1}, Landroid/text/TextUtils;->split(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 12
    move-result-object v0

    .line 13
    array-length v1, v0

    .line 14
    const/4 v2, 0x1

    .line 15
    if-le v1, v2, :cond_0

    .line 17
    const/4 p0, 0x0

    .line 18
    aget-object p0, v0, p0

    .line 20
    :cond_0
    return-object p0

    .line 21
    :cond_1
    const/4 p0, 0x0

    .line 22
    return-object p0
.end method

.method private t()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/datepicker/o;->r()Lcom/google/android/material/datepicker/DateSelector;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v0, v1}, Lcom/google/android/material/datepicker/DateSelector;->G2(Landroid/content/Context;)Ljava/lang/String;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method private static w(Landroid/content/Context;)I
    .locals 4
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    move-result-object p0

    .line 5
    sget v0, Lk5/a$f;->jf:I

    .line 7
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    .line 10
    move-result v0

    .line 11
    invoke-static {}, Lcom/google/android/material/datepicker/Month;->d()Lcom/google/android/material/datepicker/Month;

    .line 14
    move-result-object v1

    .line 15
    iget v1, v1, Lcom/google/android/material/datepicker/Month;->d:I

    .line 17
    sget v2, Lk5/a$f;->pf:I

    .line 19
    invoke-virtual {p0, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 22
    move-result v2

    .line 23
    sget v3, Lk5/a$f;->Df:I

    .line 25
    invoke-virtual {p0, v3}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    .line 28
    move-result p0

    .line 29
    mul-int/lit8 v0, v0, 0x2

    .line 31
    mul-int/2addr v2, v1

    .line 32
    add-int/2addr v2, v0

    .line 33
    const/4 v0, 0x1

    .line 34
    invoke-static {v1, v0, p0, v2}, Landroidx/compose/foundation/text/u4;->a(IIII)I

    .line 37
    move-result p0

    .line 38
    return p0
.end method

.method private y(Landroid/content/Context;)I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/datepicker/o;->e:I

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return v0

    .line 6
    :cond_0
    invoke-direct {p0}, Lcom/google/android/material/datepicker/o;->r()Lcom/google/android/material/datepicker/DateSelector;

    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0, p1}, Lcom/google/android/material/datepicker/DateSelector;->c0(Landroid/content/Context;)I

    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method private z(Landroid/content/Context;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/o;->y:Lcom/google/android/material/internal/CheckableImageButton;

    .line 3
    sget-object v1, Lcom/google/android/material/datepicker/o;->A2:Ljava/lang/Object;

    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 8
    iget-object v0, p0, Lcom/google/android/material/datepicker/o;->y:Lcom/google/android/material/internal/CheckableImageButton;

    .line 10
    invoke-static {p1}, Lcom/google/android/material/datepicker/o;->p(Landroid/content/Context;)Landroid/graphics/drawable/Drawable;

    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/AppCompatImageButton;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 17
    iget-object p1, p0, Lcom/google/android/material/datepicker/o;->y:Lcom/google/android/material/internal/CheckableImageButton;

    .line 19
    iget v0, p0, Lcom/google/android/material/datepicker/o;->n:I

    .line 21
    if-eqz v0, :cond_0

    .line 23
    const/4 v0, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    :goto_0
    invoke-virtual {p1, v0}, Lcom/google/android/material/internal/CheckableImageButton;->setChecked(Z)V

    .line 29
    iget-object p1, p0, Lcom/google/android/material/datepicker/o;->y:Lcom/google/android/material/internal/CheckableImageButton;

    .line 31
    const/4 v0, 0x0

    .line 32
    invoke-static {p1, v0}, Landroidx/core/view/y1;->I1(Landroid/view/View;Landroidx/core/view/a;)V

    .line 35
    iget-object p1, p0, Lcom/google/android/material/datepicker/o;->y:Lcom/google/android/material/internal/CheckableImageButton;

    .line 37
    invoke-direct {p0, p1}, Lcom/google/android/material/datepicker/o;->Q(Lcom/google/android/material/internal/CheckableImageButton;)V

    .line 40
    iget-object p1, p0, Lcom/google/android/material/datepicker/o;->y:Lcom/google/android/material/internal/CheckableImageButton;

    .line 42
    invoke-direct {p0, p1}, Lcom/google/android/material/datepicker/o;->R(Lcom/google/android/material/internal/CheckableImageButton;)V

    .line 45
    iget-object p1, p0, Lcom/google/android/material/datepicker/o;->y:Lcom/google/android/material/internal/CheckableImageButton;

    .line 47
    new-instance v0, Lcom/google/android/material/datepicker/l;

    .line 49
    invoke-direct {v0, p0}, Lcom/google/android/material/datepicker/l;-><init>(Lcom/google/android/material/datepicker/o;)V

    .line 52
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 55
    return-void
.end method


# virtual methods
.method public E(Landroid/view/View;)V
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/o;->b:Ljava/util/LinkedHashSet;

    .line 3
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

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

.method public F(Landroid/view/View;)V
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object p1, p0, Lcom/google/android/material/datepicker/o;->a:Ljava/util/LinkedHashSet;

    .line 3
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    .line 6
    move-result-object p1

    .line 7
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/google/android/material/datepicker/p;

    .line 19
    invoke-virtual {p0}, Lcom/google/android/material/datepicker/o;->x()Ljava/lang/Object;

    .line 22
    move-result-object v1

    .line 23
    invoke-interface {v0, v1}, Lcom/google/android/material/datepicker/p;->a(Ljava/lang/Object;)V

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->dismiss()V

    .line 30
    return-void
.end method

.method public H(Landroid/content/DialogInterface$OnCancelListener;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/o;->c:Ljava/util/LinkedHashSet;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/AbstractCollection;->remove(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public I(Landroid/content/DialogInterface$OnDismissListener;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/o;->d:Ljava/util/LinkedHashSet;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/AbstractCollection;->remove(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public J(Landroid/view/View$OnClickListener;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/o;->b:Ljava/util/LinkedHashSet;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/AbstractCollection;->remove(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public K(Lcom/google/android/material/datepicker/p;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/material/datepicker/p<",
            "-TS;>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/o;->a:Ljava/util/LinkedHashSet;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/AbstractCollection;->remove(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method O(Ljava/lang/String;)V
    .locals 2
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/o;->x:Landroid/widget/TextView;

    .line 3
    invoke-direct {p0}, Lcom/google/android/material/datepicker/o;->t()Ljava/lang/String;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 10
    iget-object v0, p0, Lcom/google/android/material/datepicker/o;->x:Landroid/widget/TextView;

    .line 12
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 15
    return-void
.end method

.method public h(Landroid/content/DialogInterface$OnCancelListener;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/o;->c:Ljava/util/LinkedHashSet;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public i(Landroid/content/DialogInterface$OnDismissListener;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/o;->d:Ljava/util/LinkedHashSet;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public j(Landroid/view/View$OnClickListener;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/o;->b:Ljava/util/LinkedHashSet;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public k(Lcom/google/android/material/datepicker/p;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/material/datepicker/p<",
            "-TS;>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/o;->a:Ljava/util/LinkedHashSet;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public l()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/o;->c:Ljava/util/LinkedHashSet;

    .line 3
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->clear()V

    .line 6
    return-void
.end method

.method public m()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/o;->d:Ljava/util/LinkedHashSet;

    .line 3
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->clear()V

    .line 6
    return-void
.end method

.method public n()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/o;->b:Ljava/util/LinkedHashSet;

    .line 3
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->clear()V

    .line 6
    return-void
.end method

.method public o()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/o;->a:Ljava/util/LinkedHashSet;

    .line 3
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->clear()V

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
    iget-object v0, p0, Lcom/google/android/material/datepicker/o;->c:Ljava/util/LinkedHashSet;

    .line 3
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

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

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 1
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
    const-string v0, "OVERRIDE_THEME_RES_ID"

    .line 12
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 15
    move-result v0

    .line 16
    iput v0, p0, Lcom/google/android/material/datepicker/o;->e:I

    .line 18
    const-string v0, "DATE_SELECTOR_KEY"

    .line 20
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lcom/google/android/material/datepicker/DateSelector;

    .line 26
    iput-object v0, p0, Lcom/google/android/material/datepicker/o;->f:Lcom/google/android/material/datepicker/DateSelector;

    .line 28
    const-string v0, "CALENDAR_CONSTRAINTS_KEY"

    .line 30
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 36
    iput-object v0, p0, Lcom/google/android/material/datepicker/o;->h:Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 38
    const-string v0, "DAY_VIEW_DECORATOR_KEY"

    .line 40
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Lcom/google/android/material/datepicker/DayViewDecorator;

    .line 46
    iput-object v0, p0, Lcom/google/android/material/datepicker/o;->i:Lcom/google/android/material/datepicker/DayViewDecorator;

    .line 48
    const-string v0, "TITLE_TEXT_RES_ID_KEY"

    .line 50
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 53
    move-result v0

    .line 54
    iput v0, p0, Lcom/google/android/material/datepicker/o;->k:I

    .line 56
    const-string v0, "TITLE_TEXT_KEY"

    .line 58
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 61
    move-result-object v0

    .line 62
    iput-object v0, p0, Lcom/google/android/material/datepicker/o;->l:Ljava/lang/CharSequence;

    .line 64
    const-string v0, "INPUT_MODE_KEY"

    .line 66
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 69
    move-result v0

    .line 70
    iput v0, p0, Lcom/google/android/material/datepicker/o;->n:I

    .line 72
    const-string v0, "POSITIVE_BUTTON_TEXT_RES_ID_KEY"

    .line 74
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 77
    move-result v0

    .line 78
    iput v0, p0, Lcom/google/android/material/datepicker/o;->o:I

    .line 80
    const-string v0, "POSITIVE_BUTTON_TEXT_KEY"

    .line 82
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 85
    move-result-object v0

    .line 86
    iput-object v0, p0, Lcom/google/android/material/datepicker/o;->p:Ljava/lang/CharSequence;

    .line 88
    const-string v0, "POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY"

    .line 90
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 93
    move-result v0

    .line 94
    iput v0, p0, Lcom/google/android/material/datepicker/o;->q:I

    .line 96
    const-string v0, "POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY"

    .line 98
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 101
    move-result-object v0

    .line 102
    iput-object v0, p0, Lcom/google/android/material/datepicker/o;->r:Ljava/lang/CharSequence;

    .line 104
    const-string v0, "NEGATIVE_BUTTON_TEXT_RES_ID_KEY"

    .line 106
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 109
    move-result v0

    .line 110
    iput v0, p0, Lcom/google/android/material/datepicker/o;->s:I

    .line 112
    const-string v0, "NEGATIVE_BUTTON_TEXT_KEY"

    .line 114
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 117
    move-result-object v0

    .line 118
    iput-object v0, p0, Lcom/google/android/material/datepicker/o;->t:Ljava/lang/CharSequence;

    .line 120
    const-string v0, "NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY"

    .line 122
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 125
    move-result v0

    .line 126
    iput v0, p0, Lcom/google/android/material/datepicker/o;->u:I

    .line 128
    const-string v0, "NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY"

    .line 130
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 133
    move-result-object p1

    .line 134
    iput-object p1, p0, Lcom/google/android/material/datepicker/o;->v:Ljava/lang/CharSequence;

    .line 136
    iget-object p1, p0, Lcom/google/android/material/datepicker/o;->l:Ljava/lang/CharSequence;

    .line 138
    if-eqz p1, :cond_1

    .line 140
    goto :goto_0

    .line 141
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 144
    move-result-object p1

    .line 145
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 148
    move-result-object p1

    .line 149
    iget v0, p0, Lcom/google/android/material/datepicker/o;->k:I

    .line 151
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getText(I)Ljava/lang/CharSequence;

    .line 154
    move-result-object p1

    .line 155
    :goto_0
    iput-object p1, p0, Lcom/google/android/material/datepicker/o;->C:Ljava/lang/CharSequence;

    .line 157
    invoke-static {p1}, Lcom/google/android/material/datepicker/o;->s(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 160
    move-result-object p1

    .line 161
    iput-object p1, p0, Lcom/google/android/material/datepicker/o;->D:Ljava/lang/CharSequence;

    .line 163
    return-void
.end method

.method public final onCreateDialog(Landroid/os/Bundle;)Landroid/app/Dialog;
    .locals 5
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
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 10
    move-result-object v1

    .line 11
    invoke-direct {p0, v1}, Lcom/google/android/material/datepicker/o;->y(Landroid/content/Context;)I

    .line 14
    move-result v1

    .line 15
    invoke-direct {p1, v0, v1}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    .line 18
    invoke-virtual {p1}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 21
    move-result-object v0

    .line 22
    const v1, 0x101020d

    .line 25
    invoke-static {v0, v1}, Lcom/google/android/material/datepicker/o;->G(Landroid/content/Context;I)Z

    .line 28
    move-result v1

    .line 29
    iput-boolean v1, p0, Lcom/google/android/material/datepicker/o;->m:Z

    .line 31
    new-instance v1, Lcom/google/android/material/shape/k;

    .line 33
    sget v2, Lk5/a$c;->J8:I

    .line 35
    sget v3, Lk5/a$n;->Nj:I

    .line 37
    const/4 v4, 0x0

    .line 38
    invoke-direct {v1, v0, v4, v2, v3}, Lcom/google/android/material/shape/k;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 41
    iput-object v1, p0, Lcom/google/android/material/datepicker/o;->z:Lcom/google/android/material/shape/k;

    .line 43
    sget-object v1, Lk5/a$o;->E6:[I

    .line 45
    sget v2, Lk5/a$c;->J8:I

    .line 47
    sget v3, Lk5/a$n;->Nj:I

    .line 49
    invoke-virtual {v0, v4, v1, v2, v3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 52
    move-result-object v1

    .line 53
    sget v2, Lk5/a$o;->G6:I

    .line 55
    const/4 v3, 0x0

    .line 56
    invoke-virtual {v1, v2, v3}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 59
    move-result v2

    .line 60
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    .line 63
    iget-object v1, p0, Lcom/google/android/material/datepicker/o;->z:Lcom/google/android/material/shape/k;

    .line 65
    invoke-virtual {v1, v0}, Lcom/google/android/material/shape/k;->m0(Landroid/content/Context;)V

    .line 68
    iget-object v0, p0, Lcom/google/android/material/datepicker/o;->z:Lcom/google/android/material/shape/k;

    .line 70
    invoke-static {v2}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {v0, v1}, Lcom/google/android/material/shape/k;->D0(Landroid/content/res/ColorStateList;)V

    .line 77
    iget-object v0, p0, Lcom/google/android/material/datepicker/o;->z:Lcom/google/android/material/shape/k;

    .line 79
    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 82
    move-result-object v1

    .line 83
    invoke-virtual {v1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 86
    move-result-object v1

    .line 87
    invoke-virtual {v1}, Landroid/view/View;->getElevation()F

    .line 90
    move-result v1

    .line 91
    invoke-virtual {v0, v1}, Lcom/google/android/material/shape/k;->C0(F)V

    .line 94
    return-object p1
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 3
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
    iget-boolean p3, p0, Lcom/google/android/material/datepicker/o;->m:Z

    .line 3
    if-eqz p3, :cond_0

    .line 5
    sget p3, Lk5/a$k;->k0:I

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget p3, Lk5/a$k;->j0:I

    .line 10
    :goto_0
    invoke-virtual {p1, p3, p2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 17
    move-result-object p2

    .line 18
    iget-boolean p3, p0, Lcom/google/android/material/datepicker/o;->m:Z

    .line 20
    if-eqz p3, :cond_1

    .line 22
    sget p3, Lk5/a$h;->d1:I

    .line 24
    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    move-result-object p3

    .line 28
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    .line 30
    invoke-static {p2}, Lcom/google/android/material/datepicker/o;->w(Landroid/content/Context;)I

    .line 33
    move-result v1

    .line 34
    const/4 v2, -0x2

    .line 35
    invoke-direct {v0, v1, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 38
    invoke-virtual {p3, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    sget p3, Lk5/a$h;->e1:I

    .line 44
    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 47
    move-result-object p3

    .line 48
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    .line 50
    invoke-static {p2}, Lcom/google/android/material/datepicker/o;->w(Landroid/content/Context;)I

    .line 53
    move-result v1

    .line 54
    const/4 v2, -0x1

    .line 55
    invoke-direct {v0, v1, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 58
    invoke-virtual {p3, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 61
    :goto_1
    sget p3, Lk5/a$h;->s1:I

    .line 63
    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 66
    move-result-object p3

    .line 67
    check-cast p3, Landroid/widget/TextView;

    .line 69
    iput-object p3, p0, Lcom/google/android/material/datepicker/o;->x:Landroid/widget/TextView;

    .line 71
    const/4 v0, 0x1

    .line 72
    invoke-virtual {p3, v0}, Landroid/view/View;->setAccessibilityLiveRegion(I)V

    .line 75
    sget p3, Lk5/a$h;->u1:I

    .line 77
    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 80
    move-result-object p3

    .line 81
    check-cast p3, Lcom/google/android/material/internal/CheckableImageButton;

    .line 83
    iput-object p3, p0, Lcom/google/android/material/datepicker/o;->y:Lcom/google/android/material/internal/CheckableImageButton;

    .line 85
    sget p3, Lk5/a$h;->y1:I

    .line 87
    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 90
    move-result-object p3

    .line 91
    check-cast p3, Landroid/widget/TextView;

    .line 93
    iput-object p3, p0, Lcom/google/android/material/datepicker/o;->w:Landroid/widget/TextView;

    .line 95
    invoke-direct {p0, p2}, Lcom/google/android/material/datepicker/o;->z(Landroid/content/Context;)V

    .line 98
    sget p2, Lk5/a$h;->x:I

    .line 100
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 103
    move-result-object p2

    .line 104
    check-cast p2, Landroid/widget/Button;

    .line 106
    iput-object p2, p0, Lcom/google/android/material/datepicker/o;->A:Landroid/widget/Button;

    .line 108
    invoke-direct {p0}, Lcom/google/android/material/datepicker/o;->r()Lcom/google/android/material/datepicker/DateSelector;

    .line 111
    move-result-object p2

    .line 112
    invoke-interface {p2}, Lcom/google/android/material/datepicker/DateSelector;->I1()Z

    .line 115
    move-result p2

    .line 116
    if-eqz p2, :cond_2

    .line 118
    iget-object p2, p0, Lcom/google/android/material/datepicker/o;->A:Landroid/widget/Button;

    .line 120
    invoke-virtual {p2, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 123
    goto :goto_2

    .line 124
    :cond_2
    iget-object p2, p0, Lcom/google/android/material/datepicker/o;->A:Landroid/widget/Button;

    .line 126
    const/4 p3, 0x0

    .line 127
    invoke-virtual {p2, p3}, Landroid/view/View;->setEnabled(Z)V

    .line 130
    :goto_2
    iget-object p2, p0, Lcom/google/android/material/datepicker/o;->A:Landroid/widget/Button;

    .line 132
    sget-object p3, Lcom/google/android/material/datepicker/o;->y2:Ljava/lang/Object;

    .line 134
    invoke-virtual {p2, p3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 137
    iget-object p2, p0, Lcom/google/android/material/datepicker/o;->p:Ljava/lang/CharSequence;

    .line 139
    if-eqz p2, :cond_3

    .line 141
    iget-object p3, p0, Lcom/google/android/material/datepicker/o;->A:Landroid/widget/Button;

    .line 143
    invoke-virtual {p3, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 146
    goto :goto_3

    .line 147
    :cond_3
    iget p2, p0, Lcom/google/android/material/datepicker/o;->o:I

    .line 149
    if-eqz p2, :cond_4

    .line 151
    iget-object p3, p0, Lcom/google/android/material/datepicker/o;->A:Landroid/widget/Button;

    .line 153
    invoke-virtual {p3, p2}, Landroid/widget/TextView;->setText(I)V

    .line 156
    :cond_4
    :goto_3
    iget-object p2, p0, Lcom/google/android/material/datepicker/o;->r:Ljava/lang/CharSequence;

    .line 158
    if-eqz p2, :cond_5

    .line 160
    iget-object p3, p0, Lcom/google/android/material/datepicker/o;->A:Landroid/widget/Button;

    .line 162
    invoke-virtual {p3, p2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 165
    goto :goto_4

    .line 166
    :cond_5
    iget p2, p0, Lcom/google/android/material/datepicker/o;->q:I

    .line 168
    if-eqz p2, :cond_6

    .line 170
    iget-object p2, p0, Lcom/google/android/material/datepicker/o;->A:Landroid/widget/Button;

    .line 172
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 175
    move-result-object p3

    .line 176
    invoke-virtual {p3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 179
    move-result-object p3

    .line 180
    iget v0, p0, Lcom/google/android/material/datepicker/o;->q:I

    .line 182
    invoke-virtual {p3, v0}, Landroid/content/res/Resources;->getText(I)Ljava/lang/CharSequence;

    .line 185
    move-result-object p3

    .line 186
    invoke-virtual {p2, p3}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 189
    :cond_6
    :goto_4
    iget-object p2, p0, Lcom/google/android/material/datepicker/o;->A:Landroid/widget/Button;

    .line 191
    new-instance p3, Lcom/google/android/material/datepicker/m;

    .line 193
    invoke-direct {p3, p0}, Lcom/google/android/material/datepicker/m;-><init>(Lcom/google/android/material/datepicker/o;)V

    .line 196
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 199
    sget p2, Lk5/a$h;->o:I

    .line 201
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 204
    move-result-object p2

    .line 205
    check-cast p2, Landroid/widget/Button;

    .line 207
    sget-object p3, Lcom/google/android/material/datepicker/o;->z2:Ljava/lang/Object;

    .line 209
    invoke-virtual {p2, p3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 212
    iget-object p3, p0, Lcom/google/android/material/datepicker/o;->t:Ljava/lang/CharSequence;

    .line 214
    if-eqz p3, :cond_7

    .line 216
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 219
    goto :goto_5

    .line 220
    :cond_7
    iget p3, p0, Lcom/google/android/material/datepicker/o;->s:I

    .line 222
    if-eqz p3, :cond_8

    .line 224
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setText(I)V

    .line 227
    :cond_8
    :goto_5
    iget-object p3, p0, Lcom/google/android/material/datepicker/o;->v:Ljava/lang/CharSequence;

    .line 229
    if-eqz p3, :cond_9

    .line 231
    invoke-virtual {p2, p3}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 234
    goto :goto_6

    .line 235
    :cond_9
    iget p3, p0, Lcom/google/android/material/datepicker/o;->u:I

    .line 237
    if-eqz p3, :cond_a

    .line 239
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 242
    move-result-object p3

    .line 243
    invoke-virtual {p3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 246
    move-result-object p3

    .line 247
    iget v0, p0, Lcom/google/android/material/datepicker/o;->u:I

    .line 249
    invoke-virtual {p3, v0}, Landroid/content/res/Resources;->getText(I)Ljava/lang/CharSequence;

    .line 252
    move-result-object p3

    .line 253
    invoke-virtual {p2, p3}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 256
    :cond_a
    :goto_6
    new-instance p3, Lcom/google/android/material/datepicker/n;

    .line 258
    invoke-direct {p3, p0}, Lcom/google/android/material/datepicker/n;-><init>(Lcom/google/android/material/datepicker/o;)V

    .line 261
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 264
    return-object p1
.end method

.method public final onDismiss(Landroid/content/DialogInterface;)V
    .locals 2
    .param p1    # Landroid/content/DialogInterface;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/o;->d:Ljava/util/LinkedHashSet;

    .line 3
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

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
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Landroid/view/ViewGroup;

    .line 29
    if-eqz v0, :cond_1

    .line 31
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 34
    :cond_1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onDismiss(Landroid/content/DialogInterface;)V

    .line 37
    return-void
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 3
    .param p1    # Landroid/os/Bundle;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 4
    const-string v0, "OVERRIDE_THEME_RES_ID"

    .line 6
    iget v1, p0, Lcom/google/android/material/datepicker/o;->e:I

    .line 8
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 11
    const-string v0, "DATE_SELECTOR_KEY"

    .line 13
    iget-object v1, p0, Lcom/google/android/material/datepicker/o;->f:Lcom/google/android/material/datepicker/DateSelector;

    .line 15
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 18
    new-instance v0, Lcom/google/android/material/datepicker/CalendarConstraints$b;

    .line 20
    iget-object v1, p0, Lcom/google/android/material/datepicker/o;->h:Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 22
    invoke-direct {v0, v1}, Lcom/google/android/material/datepicker/CalendarConstraints$b;-><init>(Lcom/google/android/material/datepicker/CalendarConstraints;)V

    .line 25
    iget-object v1, p0, Lcom/google/android/material/datepicker/o;->j:Lcom/google/android/material/datepicker/j;

    .line 27
    if-nez v1, :cond_0

    .line 29
    const/4 v1, 0x0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-virtual {v1}, Lcom/google/android/material/datepicker/j;->y()Lcom/google/android/material/datepicker/Month;

    .line 34
    move-result-object v1

    .line 35
    :goto_0
    if-eqz v1, :cond_1

    .line 37
    iget-wide v1, v1, Lcom/google/android/material/datepicker/Month;->f:J

    .line 39
    invoke-virtual {v0, v1, v2}, Lcom/google/android/material/datepicker/CalendarConstraints$b;->d(J)Lcom/google/android/material/datepicker/CalendarConstraints$b;

    .line 42
    :cond_1
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/CalendarConstraints$b;->a()Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 45
    move-result-object v0

    .line 46
    const-string v1, "CALENDAR_CONSTRAINTS_KEY"

    .line 48
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 51
    const-string v0, "DAY_VIEW_DECORATOR_KEY"

    .line 53
    iget-object v1, p0, Lcom/google/android/material/datepicker/o;->i:Lcom/google/android/material/datepicker/DayViewDecorator;

    .line 55
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 58
    const-string v0, "TITLE_TEXT_RES_ID_KEY"

    .line 60
    iget v1, p0, Lcom/google/android/material/datepicker/o;->k:I

    .line 62
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 65
    const-string v0, "TITLE_TEXT_KEY"

    .line 67
    iget-object v1, p0, Lcom/google/android/material/datepicker/o;->l:Ljava/lang/CharSequence;

    .line 69
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 72
    const-string v0, "INPUT_MODE_KEY"

    .line 74
    iget v1, p0, Lcom/google/android/material/datepicker/o;->n:I

    .line 76
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 79
    const-string v0, "POSITIVE_BUTTON_TEXT_RES_ID_KEY"

    .line 81
    iget v1, p0, Lcom/google/android/material/datepicker/o;->o:I

    .line 83
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 86
    const-string v0, "POSITIVE_BUTTON_TEXT_KEY"

    .line 88
    iget-object v1, p0, Lcom/google/android/material/datepicker/o;->p:Ljava/lang/CharSequence;

    .line 90
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 93
    const-string v0, "POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY"

    .line 95
    iget v1, p0, Lcom/google/android/material/datepicker/o;->q:I

    .line 97
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 100
    const-string v0, "POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY"

    .line 102
    iget-object v1, p0, Lcom/google/android/material/datepicker/o;->r:Ljava/lang/CharSequence;

    .line 104
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 107
    const-string v0, "NEGATIVE_BUTTON_TEXT_RES_ID_KEY"

    .line 109
    iget v1, p0, Lcom/google/android/material/datepicker/o;->s:I

    .line 111
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 114
    const-string v0, "NEGATIVE_BUTTON_TEXT_KEY"

    .line 116
    iget-object v1, p0, Lcom/google/android/material/datepicker/o;->t:Ljava/lang/CharSequence;

    .line 118
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 121
    const-string v0, "NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY"

    .line 123
    iget v1, p0, Lcom/google/android/material/datepicker/o;->u:I

    .line 125
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 128
    const-string v0, "NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY"

    .line 130
    iget-object v1, p0, Lcom/google/android/material/datepicker/o;->v:Ljava/lang/CharSequence;

    .line 132
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 135
    return-void
.end method

.method public onStart()V
    .locals 9

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/fragment/app/o;->onStart()V

    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireDialog()Landroid/app/Dialog;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 11
    move-result-object v0

    .line 12
    iget-boolean v1, p0, Lcom/google/android/material/datepicker/o;->m:Z

    .line 14
    if-eqz v1, :cond_0

    .line 16
    const/4 v1, -0x1

    .line 17
    invoke-virtual {v0, v1, v1}, Landroid/view/Window;->setLayout(II)V

    .line 20
    iget-object v1, p0, Lcom/google/android/material/datepicker/o;->z:Lcom/google/android/material/shape/k;

    .line 22
    invoke-virtual {v0, v1}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 25
    invoke-direct {p0, v0}, Lcom/google/android/material/datepicker/o;->q(Landroid/view/Window;)V

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v1, -0x2

    .line 30
    invoke-virtual {v0, v1, v1}, Landroid/view/Window;->setLayout(II)V

    .line 33
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 36
    move-result-object v1

    .line 37
    sget v2, Lk5/a$f;->rf:I

    .line 39
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    .line 42
    move-result v5

    .line 43
    new-instance v1, Landroid/graphics/Rect;

    .line 45
    invoke-direct {v1, v5, v5, v5, v5}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 48
    new-instance v3, Landroid/graphics/drawable/InsetDrawable;

    .line 50
    iget-object v4, p0, Lcom/google/android/material/datepicker/o;->z:Lcom/google/android/material/shape/k;

    .line 52
    move v6, v5

    .line 53
    move v7, v5

    .line 54
    move v8, v5

    .line 55
    invoke-direct/range {v3 .. v8}, Landroid/graphics/drawable/InsetDrawable;-><init>(Landroid/graphics/drawable/Drawable;IIII)V

    .line 58
    invoke-virtual {v0, v3}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 61
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 64
    move-result-object v0

    .line 65
    new-instance v2, Lm5/a;

    .line 67
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireDialog()Landroid/app/Dialog;

    .line 70
    move-result-object v3

    .line 71
    invoke-direct {v2, v3, v1}, Lm5/a;-><init>(Landroid/app/Dialog;Landroid/graphics/Rect;)V

    .line 74
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 77
    :goto_0
    invoke-direct {p0}, Lcom/google/android/material/datepicker/o;->L()V

    .line 80
    return-void
.end method

.method public onStop()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/o;->g:Lcom/google/android/material/datepicker/w;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/w;->f()V

    .line 6
    invoke-super {p0}, Landroidx/fragment/app/o;->onStop()V

    .line 9
    return-void
.end method

.method public u()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/datepicker/o;->r()Lcom/google/android/material/datepicker/DateSelector;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v0, v1}, Lcom/google/android/material/datepicker/DateSelector;->I2(Landroid/content/Context;)Ljava/lang/String;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public v()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/datepicker/o;->n:I

    .line 3
    return v0
.end method

.method public final x()Ljava/lang/Object;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TS;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/datepicker/o;->r()Lcom/google/android/material/datepicker/DateSelector;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/google/android/material/datepicker/DateSelector;->R1()Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
