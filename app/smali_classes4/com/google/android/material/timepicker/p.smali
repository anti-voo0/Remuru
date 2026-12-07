.class Lcom/google/android/material/timepicker/p;
.super Ljava/lang/Object;
.source "TimePickerTextInputPresenter.java"

# interfaces
.implements Lcom/google/android/material/timepicker/TimePickerView$f;
.implements Lcom/google/android/material/timepicker/l;


# static fields
.field private static final r:I = 0x3b

.field private static final s:I = 0xc

.field private static final t:I = 0x17

.field private static final u:I = 0x2

.field private static final v:I = 0x2


# instance fields
.field private final a:Landroid/widget/LinearLayout;

.field private final b:Lcom/google/android/material/timepicker/TimeModel;

.field private final c:Landroid/text/TextWatcher;

.field private final d:Landroid/text/TextWatcher;

.field private final e:Lcom/google/android/material/timepicker/ChipTextInputComboView;

.field private final f:Lcom/google/android/material/timepicker/ChipTextInputComboView;

.field private final g:Lcom/google/android/material/timepicker/m;

.field private final h:Landroid/widget/EditText;

.field private final i:Landroid/widget/EditText;

.field private final j:Landroid/widget/TextView;

.field private final k:Landroid/widget/TextView;

.field private final l:Ljava/lang/String;

.field private final m:Ljava/lang/String;

.field private final n:Ljava/lang/String;

.field private final o:Ljava/lang/String;

.field private final p:Ljava/lang/String;

.field private q:Lcom/google/android/material/button/MaterialButtonToggleGroup;


# direct methods
.method public constructor <init>(Landroid/widget/LinearLayout;Lcom/google/android/material/timepicker/TimeModel;)V
    .locals 8

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Lcom/google/android/material/timepicker/p$a;

    .line 6
    invoke-direct {v0, p0}, Lcom/google/android/material/timepicker/p$a;-><init>(Lcom/google/android/material/timepicker/p;)V

    .line 9
    iput-object v0, p0, Lcom/google/android/material/timepicker/p;->c:Landroid/text/TextWatcher;

    .line 11
    new-instance v0, Lcom/google/android/material/timepicker/p$b;

    .line 13
    invoke-direct {v0, p0}, Lcom/google/android/material/timepicker/p$b;-><init>(Lcom/google/android/material/timepicker/p;)V

    .line 16
    iput-object v0, p0, Lcom/google/android/material/timepicker/p;->d:Landroid/text/TextWatcher;

    .line 18
    iput-object p1, p0, Lcom/google/android/material/timepicker/p;->a:Landroid/widget/LinearLayout;

    .line 20
    iput-object p2, p0, Lcom/google/android/material/timepicker/p;->b:Lcom/google/android/material/timepicker/TimeModel;

    .line 22
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 25
    move-result-object v5

    .line 26
    sget v0, Lk5/a$h;->I0:I

    .line 28
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 34
    iput-object v0, p0, Lcom/google/android/material/timepicker/p;->e:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 36
    sget v1, Lk5/a$h;->F0:I

    .line 38
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    move-result-object v1

    .line 42
    move-object v7, v1

    .line 43
    check-cast v7, Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 45
    iput-object v7, p0, Lcom/google/android/material/timepicker/p;->f:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 47
    sget v1, Lk5/a$h;->H0:I

    .line 49
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 52
    move-result-object v1

    .line 53
    check-cast v1, Landroid/widget/TextView;

    .line 55
    iput-object v1, p0, Lcom/google/android/material/timepicker/p;->j:Landroid/widget/TextView;

    .line 57
    sget v2, Lk5/a$h;->H0:I

    .line 59
    invoke-virtual {v7, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 62
    move-result-object v2

    .line 63
    check-cast v2, Landroid/widget/TextView;

    .line 65
    iput-object v2, p0, Lcom/google/android/material/timepicker/p;->k:Landroid/widget/TextView;

    .line 67
    sget v3, Lk5/a$m;->m0:I

    .line 69
    invoke-virtual {v5, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 72
    move-result-object v3

    .line 73
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 76
    const/4 v3, 0x2

    .line 77
    invoke-virtual {v1, v3}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 80
    sget v1, Lk5/a$m;->j0:I

    .line 82
    invoke-virtual {v5, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 85
    move-result-object v1

    .line 86
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 89
    invoke-virtual {v2, v3}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 92
    sget v1, Lk5/a$m;->m0:I

    .line 94
    invoke-virtual {v5, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 97
    move-result-object v1

    .line 98
    iput-object v1, p0, Lcom/google/android/material/timepicker/p;->l:Ljava/lang/String;

    .line 100
    sget v1, Lk5/a$m;->j0:I

    .line 102
    invoke-virtual {v5, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 105
    move-result-object v1

    .line 106
    iput-object v1, p0, Lcom/google/android/material/timepicker/p;->m:Ljava/lang/String;

    .line 108
    sget v1, Lk5/a$m;->n0:I

    .line 110
    invoke-virtual {v5, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 113
    move-result-object v1

    .line 114
    iput-object v1, p0, Lcom/google/android/material/timepicker/p;->n:Ljava/lang/String;

    .line 116
    sget v1, Lk5/a$m;->k0:I

    .line 118
    invoke-virtual {v5, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 121
    move-result-object v1

    .line 122
    iput-object v1, p0, Lcom/google/android/material/timepicker/p;->o:Ljava/lang/String;

    .line 124
    sget v1, Lk5/a$m;->l0:I

    .line 126
    invoke-virtual {v5, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 129
    move-result-object v1

    .line 130
    iput-object v1, p0, Lcom/google/android/material/timepicker/p;->p:Ljava/lang/String;

    .line 132
    sget v1, Lk5/a$h;->A2:I

    .line 134
    const/16 v2, 0xc

    .line 136
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 139
    move-result-object v2

    .line 140
    invoke-virtual {v0, v1, v2}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->setTag(ILjava/lang/Object;)V

    .line 143
    sget v1, Lk5/a$h;->A2:I

    .line 145
    const/16 v2, 0xa

    .line 147
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 150
    move-result-object v2

    .line 151
    invoke-virtual {v7, v1, v2}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->setTag(ILjava/lang/Object;)V

    .line 154
    iget v1, p2, Lcom/google/android/material/timepicker/TimeModel;->a:I

    .line 156
    if-nez v1, :cond_0

    .line 158
    invoke-direct {p0}, Lcom/google/android/material/timepicker/p;->D()V

    .line 161
    :cond_0
    new-instance v1, Lcom/google/android/material/timepicker/o;

    .line 163
    invoke-direct {v1, p0}, Lcom/google/android/material/timepicker/o;-><init>(Lcom/google/android/material/timepicker/p;)V

    .line 166
    invoke-virtual {v7, v1}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 169
    invoke-virtual {v0, v1}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 172
    invoke-virtual {v7}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->i()Lcom/google/android/material/textfield/TextInputLayout;

    .line 175
    move-result-object v1

    .line 176
    invoke-virtual {v1}, Lcom/google/android/material/textfield/TextInputLayout;->f0()Landroid/widget/EditText;

    .line 179
    move-result-object v1

    .line 180
    iput-object v1, p0, Lcom/google/android/material/timepicker/p;->i:Landroid/widget/EditText;

    .line 182
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 185
    move-result-object v2

    .line 186
    sget v3, Lk5/a$m;->j0:I

    .line 188
    new-instance v4, Lcom/google/android/material/timepicker/p$e;

    .line 190
    invoke-direct {v4, p0, v2, v3}, Lcom/google/android/material/timepicker/p$e;-><init>(Lcom/google/android/material/timepicker/p;Landroid/content/res/Resources;I)V

    .line 193
    invoke-virtual {v1, v4}, Landroid/view/View;->setAccessibilityDelegate(Landroid/view/View$AccessibilityDelegate;)V

    .line 196
    invoke-virtual {v0}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->i()Lcom/google/android/material/textfield/TextInputLayout;

    .line 199
    move-result-object v1

    .line 200
    invoke-virtual {v1}, Lcom/google/android/material/textfield/TextInputLayout;->f0()Landroid/widget/EditText;

    .line 203
    move-result-object v1

    .line 204
    iput-object v1, p0, Lcom/google/android/material/timepicker/p;->h:Landroid/widget/EditText;

    .line 206
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 209
    move-result-object v2

    .line 210
    sget v3, Lk5/a$m;->m0:I

    .line 212
    new-instance v4, Lcom/google/android/material/timepicker/p$e;

    .line 214
    invoke-direct {v4, p0, v2, v3}, Lcom/google/android/material/timepicker/p$e;-><init>(Lcom/google/android/material/timepicker/p;Landroid/content/res/Resources;I)V

    .line 217
    invoke-virtual {v1, v4}, Landroid/view/View;->setAccessibilityDelegate(Landroid/view/View$AccessibilityDelegate;)V

    .line 220
    new-instance v1, Lcom/google/android/material/timepicker/m;

    .line 222
    invoke-direct {v1, v7, v0, p2}, Lcom/google/android/material/timepicker/m;-><init>(Lcom/google/android/material/timepicker/ChipTextInputComboView;Lcom/google/android/material/timepicker/ChipTextInputComboView;Lcom/google/android/material/timepicker/TimeModel;)V

    .line 225
    iput-object v1, p0, Lcom/google/android/material/timepicker/p;->g:Lcom/google/android/material/timepicker/m;

    .line 227
    new-instance v1, Lcom/google/android/material/timepicker/p$c;

    .line 229
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 232
    move-result-object v3

    .line 233
    sget v4, Lk5/a$m;->U:I

    .line 235
    move-object v2, p0

    .line 236
    move-object v6, p2

    .line 237
    invoke-direct/range {v1 .. v6}, Lcom/google/android/material/timepicker/p$c;-><init>(Lcom/google/android/material/timepicker/p;Landroid/content/Context;ILandroid/content/res/Resources;Lcom/google/android/material/timepicker/TimeModel;)V

    .line 240
    invoke-virtual {v7, v1}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->m(Landroidx/core/view/a;)V

    .line 243
    new-instance v1, Lcom/google/android/material/timepicker/p$d;

    .line 245
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 248
    move-result-object v3

    .line 249
    sget v4, Lk5/a$m;->W:I

    .line 251
    invoke-direct/range {v1 .. v6}, Lcom/google/android/material/timepicker/p$d;-><init>(Lcom/google/android/material/timepicker/p;Landroid/content/Context;ILandroid/content/res/Resources;Lcom/google/android/material/timepicker/TimeModel;)V

    .line 254
    invoke-virtual {v0, v1}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->m(Landroidx/core/view/a;)V

    .line 257
    invoke-virtual {p0}, Lcom/google/android/material/timepicker/p;->b()V

    .line 260
    return-void
.end method

.method private A()V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "FlaggedApi"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->e:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->o(Z)V

    .line 7
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->j:Landroid/widget/TextView;

    .line 9
    iget-object v1, p0, Lcom/google/android/material/timepicker/p;->n:Ljava/lang/String;

    .line 11
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 14
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->j:Landroid/widget/TextView;

    .line 16
    invoke-virtual {v0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1}, Landroid/view/View;->announceForAccessibility(Ljava/lang/CharSequence;)V

    .line 23
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->j:Landroid/widget/TextView;

    .line 25
    invoke-virtual {p0, v0}, Lcom/google/android/material/timepicker/p;->G(Landroid/view/View;)V

    .line 28
    return-void
.end method

.method private B(Lcom/google/android/material/timepicker/TimeModel;)V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/timepicker/p;->w()V

    .line 4
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->a:Landroid/widget/LinearLayout;

    .line 6
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 13
    move-result-object v0

    .line 14
    iget-object v0, v0, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 16
    iget v1, p1, Lcom/google/android/material/timepicker/TimeModel;->c:I

    .line 18
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    move-result-object v1

    .line 22
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 25
    move-result-object v1

    .line 26
    const-string v2, "%02d"

    .line 28
    invoke-static {v0, v2, v1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {p1}, Lcom/google/android/material/timepicker/TimeModel;->d()I

    .line 35
    move-result v3

    .line 36
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    move-result-object v3

    .line 40
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 43
    move-result-object v3

    .line 44
    invoke-static {v0, v2, v3}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 47
    move-result-object v0

    .line 48
    iget-object v2, p0, Lcom/google/android/material/timepicker/p;->e:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 50
    invoke-virtual {v2, v1}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->q(Ljava/lang/CharSequence;)V

    .line 53
    iget-object v1, p0, Lcom/google/android/material/timepicker/p;->f:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 55
    invoke-virtual {v1, v0}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->q(Ljava/lang/CharSequence;)V

    .line 58
    invoke-direct {p0}, Lcom/google/android/material/timepicker/p;->o()V

    .line 61
    iget p1, p1, Lcom/google/android/material/timepicker/TimeModel;->d:I

    .line 63
    invoke-virtual {p0, p1}, Lcom/google/android/material/timepicker/p;->f(I)V

    .line 66
    return-void
.end method

.method private C(Landroid/content/res/Resources;I)Landroid/view/View$AccessibilityDelegate;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/timepicker/p$e;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Lcom/google/android/material/timepicker/p$e;-><init>(Lcom/google/android/material/timepicker/p;Landroid/content/res/Resources;I)V

    .line 6
    return-object v0
.end method

.method private D()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->a:Landroid/widget/LinearLayout;

    .line 3
    sget v1, Lk5/a$h;->E0:I

    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/google/android/material/button/MaterialButtonToggleGroup;

    .line 11
    iput-object v0, p0, Lcom/google/android/material/timepicker/p;->q:Lcom/google/android/material/button/MaterialButtonToggleGroup;

    .line 13
    new-instance v1, Lcom/google/android/material/timepicker/n;

    .line 15
    invoke-direct {v1, p0}, Lcom/google/android/material/timepicker/n;-><init>(Lcom/google/android/material/timepicker/p;)V

    .line 18
    invoke-virtual {v0, v1}, Lcom/google/android/material/button/MaterialButtonToggleGroup;->b0(Lcom/google/android/material/button/MaterialButtonToggleGroup$b;)V

    .line 21
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->q:Lcom/google/android/material/button/MaterialButtonToggleGroup;

    .line 23
    const/4 v1, 0x0

    .line 24
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 27
    invoke-direct {p0}, Lcom/google/android/material/timepicker/p;->E()V

    .line 30
    return-void
.end method

.method private E()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->q:Lcom/google/android/material/button/MaterialButtonToggleGroup;

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v1, p0, Lcom/google/android/material/timepicker/p;->b:Lcom/google/android/material/timepicker/TimeModel;

    .line 8
    iget v1, v1, Lcom/google/android/material/timepicker/TimeModel;->e:I

    .line 10
    if-nez v1, :cond_1

    .line 12
    sget v1, Lk5/a$h;->C0:I

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    sget v1, Lk5/a$h;->D0:I

    .line 17
    :goto_0
    invoke-virtual {v0, v1}, Lcom/google/android/material/button/MaterialButtonToggleGroup;->c0(I)V

    .line 20
    return-void
.end method

.method private F(Landroid/view/View;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/16 v0, 0x11

    .line 3
    invoke-static {p1, v0}, Landroidx/core/view/y1;->r1(Landroid/view/View;I)Z

    .line 6
    return-void
.end method

.method public static synthetic d(Lcom/google/android/material/timepicker/p;Landroid/view/View;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    sget v0, Lk5/a$h;->A2:I

    .line 6
    invoke-virtual {p1, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Ljava/lang/Integer;

    .line 12
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 15
    move-result p1

    .line 16
    invoke-virtual {p0, p1}, Lcom/google/android/material/timepicker/p;->f(I)V

    .line 19
    return-void
.end method

.method public static synthetic e(Lcom/google/android/material/timepicker/p;Lcom/google/android/material/button/MaterialButtonToggleGroup;IZ)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    if-nez p3, :cond_0

    .line 6
    return-void

    .line 7
    :cond_0
    sget p1, Lk5/a$h;->D0:I

    .line 9
    if-ne p2, p1, :cond_1

    .line 11
    const/4 p1, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_1
    const/4 p1, 0x0

    .line 14
    :goto_0
    iget-object p0, p0, Lcom/google/android/material/timepicker/p;->b:Lcom/google/android/material/timepicker/TimeModel;

    .line 16
    invoke-virtual {p0, p1}, Lcom/google/android/material/timepicker/TimeModel;->i(I)V

    .line 19
    return-void
.end method

.method static synthetic g(Lcom/google/android/material/timepicker/p;)Lcom/google/android/material/timepicker/TimeModel;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/timepicker/p;->b:Lcom/google/android/material/timepicker/TimeModel;

    .line 3
    return-object p0
.end method

.method static synthetic h(Lcom/google/android/material/timepicker/p;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/timepicker/p;->t()V

    .line 4
    return-void
.end method

.method static synthetic i(Lcom/google/android/material/timepicker/p;)Landroid/widget/EditText;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/timepicker/p;->h:Landroid/widget/EditText;

    .line 3
    return-object p0
.end method

.method static synthetic j(Lcom/google/android/material/timepicker/p;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/timepicker/p;->A()V

    .line 4
    return-void
.end method

.method static synthetic k(Lcom/google/android/material/timepicker/p;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/timepicker/p;->s()V

    .line 4
    return-void
.end method

.method static synthetic l(Lcom/google/android/material/timepicker/p;)Landroid/widget/EditText;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/timepicker/p;->i:Landroid/widget/EditText;

    .line 3
    return-object p0
.end method

.method static synthetic m(Lcom/google/android/material/timepicker/p;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/timepicker/p;->z()V

    .line 4
    return-void
.end method

.method private o()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->i:Landroid/widget/EditText;

    .line 3
    iget-object v1, p0, Lcom/google/android/material/timepicker/p;->d:Landroid/text/TextWatcher;

    .line 5
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 8
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->h:Landroid/widget/EditText;

    .line 10
    iget-object v1, p0, Lcom/google/android/material/timepicker/p;->c:Landroid/text/TextWatcher;

    .line 12
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 15
    return-void
.end method

.method private p(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "audio"

    .line 3
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroid/media/AudioManager;

    .line 9
    if-eqz p1, :cond_0

    .line 11
    const/16 v0, 0x9

    .line 13
    invoke-virtual {p1, v0}, Landroid/media/AudioManager;->playSoundEffect(I)V

    .line 16
    :cond_0
    return-void
.end method

.method private s()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->f:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->o(Z)V

    .line 7
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->k:Landroid/widget/TextView;

    .line 9
    iget-object v1, p0, Lcom/google/android/material/timepicker/p;->m:Ljava/lang/String;

    .line 11
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 14
    return-void
.end method

.method private t()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->e:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->o(Z)V

    .line 7
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->j:Landroid/widget/TextView;

    .line 9
    iget-object v1, p0, Lcom/google/android/material/timepicker/p;->l:Ljava/lang/String;

    .line 11
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 14
    return-void
.end method

.method private static v(Landroid/content/Context;)Z
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "accessibility"

    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroid/view/accessibility/AccessibilityManager;

    .line 9
    if-eqz p0, :cond_0

    .line 11
    invoke-virtual {p0}, Landroid/view/accessibility/AccessibilityManager;->isTouchExplorationEnabled()Z

    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
.end method

.method private w()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->i:Landroid/widget/EditText;

    .line 3
    iget-object v1, p0, Lcom/google/android/material/timepicker/p;->d:Landroid/text/TextWatcher;

    .line 5
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->removeTextChangedListener(Landroid/text/TextWatcher;)V

    .line 8
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->h:Landroid/widget/EditText;

    .line 10
    iget-object v1, p0, Lcom/google/android/material/timepicker/p;->c:Landroid/text/TextWatcher;

    .line 12
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->removeTextChangedListener(Landroid/text/TextWatcher;)V

    .line 15
    return-void
.end method

.method private x(Lcom/google/android/material/timepicker/ChipTextInputComboView;Landroid/widget/TextView;)V
    .locals 0
    .param p1    # Lcom/google/android/material/timepicker/ChipTextInputComboView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/widget/TextView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->k()V

    .line 4
    invoke-virtual {p2}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p2, p1}, Landroid/view/View;->announceForAccessibility(Ljava/lang/CharSequence;)V

    .line 11
    return-void
.end method

.method private z()V
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "FlaggedApi"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->f:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->o(Z)V

    .line 7
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->k:Landroid/widget/TextView;

    .line 9
    iget-object v2, p0, Lcom/google/android/material/timepicker/p;->b:Lcom/google/android/material/timepicker/TimeModel;

    .line 11
    iget v2, v2, Lcom/google/android/material/timepicker/TimeModel;->a:I

    .line 13
    if-ne v2, v1, :cond_0

    .line 15
    iget-object v1, p0, Lcom/google/android/material/timepicker/p;->p:Ljava/lang/String;

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v1, p0, Lcom/google/android/material/timepicker/p;->o:Ljava/lang/String;

    .line 20
    :goto_0
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 23
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->k:Landroid/widget/TextView;

    .line 25
    invoke-virtual {v0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, v1}, Landroid/view/View;->announceForAccessibility(Ljava/lang/CharSequence;)V

    .line 32
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->k:Landroid/widget/TextView;

    .line 34
    invoke-virtual {p0, v0}, Lcom/google/android/material/timepicker/p;->G(Landroid/view/View;)V

    .line 37
    return-void
.end method


# virtual methods
.method G(Landroid/view/View;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/timepicker/p;->F(Landroid/view/View;)V

    .line 4
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 7
    move-result-object v0

    .line 8
    invoke-static {v0}, Lcom/google/android/material/timepicker/p;->v(Landroid/content/Context;)Z

    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 14
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 17
    move-result-object p1

    .line 18
    invoke-direct {p0, p1}, Lcom/google/android/material/timepicker/p;->p(Landroid/content/Context;)V

    .line 21
    :cond_0
    return-void
.end method

.method public a()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->a:Landroid/widget/LinearLayout;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 7
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->b:Lcom/google/android/material/timepicker/TimeModel;

    .line 9
    iget v0, v0, Lcom/google/android/material/timepicker/TimeModel;->d:I

    .line 11
    invoke-virtual {p0, v0}, Lcom/google/android/material/timepicker/p;->f(I)V

    .line 14
    return-void
.end method

.method public b()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/timepicker/p;->o()V

    .line 4
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->b:Lcom/google/android/material/timepicker/TimeModel;

    .line 6
    invoke-direct {p0, v0}, Lcom/google/android/material/timepicker/p;->B(Lcom/google/android/material/timepicker/TimeModel;)V

    .line 9
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->g:Lcom/google/android/material/timepicker/m;

    .line 11
    invoke-virtual {v0}, Lcom/google/android/material/timepicker/m;->a()V

    .line 14
    return-void
.end method

.method public c()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->a:Landroid/widget/LinearLayout;

    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getFocusedChild()Landroid/view/View;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-static {v0, v1}, Lcom/google/android/material/internal/g0;->r(Landroid/view/View;Z)V

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->a:Landroid/widget/LinearLayout;

    .line 15
    const/16 v1, 0x8

    .line 17
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 20
    return-void
.end method

.method public f(I)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->b:Lcom/google/android/material/timepicker/TimeModel;

    .line 3
    iput p1, v0, Lcom/google/android/material/timepicker/TimeModel;->d:I

    .line 5
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->e:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 7
    const/16 v1, 0xc

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x1

    .line 11
    if-ne p1, v1, :cond_0

    .line 13
    move v1, v3

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v1, v2

    .line 16
    :goto_0
    invoke-virtual {v0, v1}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->setChecked(Z)V

    .line 19
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->f:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 21
    const/16 v1, 0xa

    .line 23
    if-ne p1, v1, :cond_1

    .line 25
    move v2, v3

    .line 26
    :cond_1
    invoke-virtual {v0, v2}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->setChecked(Z)V

    .line 29
    invoke-direct {p0}, Lcom/google/android/material/timepicker/p;->E()V

    .line 32
    return-void
.end method

.method public invalidate()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->b:Lcom/google/android/material/timepicker/TimeModel;

    .line 3
    invoke-direct {p0, v0}, Lcom/google/android/material/timepicker/p;->B(Lcom/google/android/material/timepicker/TimeModel;)V

    .line 6
    return-void
.end method

.method n()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->f:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->j()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->f:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 11
    iget-object v1, p0, Lcom/google/android/material/timepicker/p;->k:Landroid/widget/TextView;

    .line 13
    invoke-direct {p0, v0, v1}, Lcom/google/android/material/timepicker/p;->x(Lcom/google/android/material/timepicker/ChipTextInputComboView;Landroid/widget/TextView;)V

    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->e:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 19
    invoke-virtual {v0}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->j()Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 25
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->e:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 27
    iget-object v1, p0, Lcom/google/android/material/timepicker/p;->j:Landroid/widget/TextView;

    .line 29
    invoke-direct {p0, v0, v1}, Lcom/google/android/material/timepicker/p;->x(Lcom/google/android/material/timepicker/ChipTextInputComboView;Landroid/widget/TextView;)V

    .line 32
    :cond_1
    return-void
.end method

.method public q()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->e:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->setChecked(Z)V

    .line 7
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->f:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 9
    invoke-virtual {v0, v1}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->setChecked(Z)V

    .line 12
    return-void
.end method

.method r()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/timepicker/p;->t()V

    .line 4
    invoke-direct {p0}, Lcom/google/android/material/timepicker/p;->s()V

    .line 7
    return-void
.end method

.method u()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->e:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->j()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 9
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->f:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 11
    invoke-virtual {v0}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->j()Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    return v0

    .line 20
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 21
    return v0
.end method

.method public y()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->e:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 3
    iget-object v1, p0, Lcom/google/android/material/timepicker/p;->b:Lcom/google/android/material/timepicker/TimeModel;

    .line 5
    iget v1, v1, Lcom/google/android/material/timepicker/TimeModel;->d:I

    .line 7
    const/16 v2, 0xc

    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x1

    .line 11
    if-ne v1, v2, :cond_0

    .line 13
    move v1, v4

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v1, v3

    .line 16
    :goto_0
    invoke-virtual {v0, v1}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->setChecked(Z)V

    .line 19
    iget-object v0, p0, Lcom/google/android/material/timepicker/p;->f:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 21
    iget-object v1, p0, Lcom/google/android/material/timepicker/p;->b:Lcom/google/android/material/timepicker/TimeModel;

    .line 23
    iget v1, v1, Lcom/google/android/material/timepicker/TimeModel;->d:I

    .line 25
    const/16 v2, 0xa

    .line 27
    if-ne v1, v2, :cond_1

    .line 29
    move v3, v4

    .line 30
    :cond_1
    invoke-virtual {v0, v3}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->setChecked(Z)V

    .line 33
    return-void
.end method
