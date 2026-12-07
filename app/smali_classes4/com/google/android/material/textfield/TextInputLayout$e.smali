.class public Lcom/google/android/material/textfield/TextInputLayout$e;
.super Landroidx/core/view/a;
.source "TextInputLayout.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/textfield/TextInputLayout;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "e"
.end annotation


# instance fields
.field private final a:Lcom/google/android/material/textfield/TextInputLayout;


# direct methods
.method public constructor <init>(Lcom/google/android/material/textfield/TextInputLayout;)V
    .locals 0
    .param p1    # Lcom/google/android/material/textfield/TextInputLayout;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/core/view/a;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout$e;->a:Lcom/google/android/material/textfield/TextInputLayout;

    .line 6
    return-void
.end method


# virtual methods
.method public onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/b0;)V
    .locals 13
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/core/view/accessibility/b0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/core/view/a;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/b0;)V

    .line 4
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout$e;->a:Lcom/google/android/material/textfield/TextInputLayout;

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/textfield/TextInputLayout;->f0()Landroid/widget/EditText;

    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 12
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 15
    move-result-object v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout$e;->a:Lcom/google/android/material/textfield/TextInputLayout;

    .line 20
    invoke-virtual {v1}, Lcom/google/android/material/textfield/TextInputLayout;->v0()Ljava/lang/CharSequence;

    .line 23
    move-result-object v1

    .line 24
    iget-object v2, p0, Lcom/google/android/material/textfield/TextInputLayout$e;->a:Lcom/google/android/material/textfield/TextInputLayout;

    .line 26
    invoke-virtual {v2}, Lcom/google/android/material/textfield/TextInputLayout;->t0()Ljava/lang/CharSequence;

    .line 29
    move-result-object v2

    .line 30
    iget-object v3, p0, Lcom/google/android/material/textfield/TextInputLayout$e;->a:Lcom/google/android/material/textfield/TextInputLayout;

    .line 32
    invoke-virtual {v3}, Lcom/google/android/material/textfield/TextInputLayout;->n0()Ljava/lang/CharSequence;

    .line 35
    move-result-object v3

    .line 36
    iget-object v4, p0, Lcom/google/android/material/textfield/TextInputLayout$e;->a:Lcom/google/android/material/textfield/TextInputLayout;

    .line 38
    invoke-virtual {v4}, Lcom/google/android/material/textfield/TextInputLayout;->M0()Ljava/lang/CharSequence;

    .line 41
    move-result-object v4

    .line 42
    iget-object v5, p0, Lcom/google/android/material/textfield/TextInputLayout$e;->a:Lcom/google/android/material/textfield/TextInputLayout;

    .line 44
    invoke-virtual {v5}, Lcom/google/android/material/textfield/TextInputLayout;->X()I

    .line 47
    move-result v5

    .line 48
    iget-object v6, p0, Lcom/google/android/material/textfield/TextInputLayout$e;->a:Lcom/google/android/material/textfield/TextInputLayout;

    .line 50
    invoke-virtual {v6}, Lcom/google/android/material/textfield/TextInputLayout;->Y()Ljava/lang/CharSequence;

    .line 53
    move-result-object v6

    .line 54
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 57
    move-result v7

    .line 58
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 61
    move-result v8

    .line 62
    iget-object v9, p0, Lcom/google/android/material/textfield/TextInputLayout$e;->a:Lcom/google/android/material/textfield/TextInputLayout;

    .line 64
    invoke-virtual {v9}, Lcom/google/android/material/textfield/TextInputLayout;->l1()Z

    .line 67
    move-result v9

    .line 68
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 71
    move-result v10

    .line 72
    if-eqz v10, :cond_2

    .line 74
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 77
    move-result v11

    .line 78
    if-nez v11, :cond_1

    .line 80
    goto :goto_1

    .line 81
    :cond_1
    const/4 v11, 0x0

    .line 82
    goto :goto_2

    .line 83
    :cond_2
    :goto_1
    const/4 v11, 0x1

    .line 84
    :goto_2
    if-nez v8, :cond_3

    .line 86
    invoke-interface {v1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 89
    move-result-object v1

    .line 90
    goto :goto_3

    .line 91
    :cond_3
    const-string v1, ""

    .line 93
    :goto_3
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 96
    move-result v8

    .line 97
    const-string v12, ", "

    .line 99
    if-nez v8, :cond_5

    .line 101
    iget-object v8, p0, Lcom/google/android/material/textfield/TextInputLayout$e;->a:Lcom/google/android/material/textfield/TextInputLayout;

    .line 103
    invoke-static {v8}, Lcom/google/android/material/textfield/TextInputLayout;->h(Lcom/google/android/material/textfield/TextInputLayout;)Lcom/google/android/material/textfield/w;

    .line 106
    move-result-object v8

    .line 107
    invoke-virtual {v8}, Lcom/google/android/material/textfield/w;->y()Z

    .line 110
    move-result v8

    .line 111
    if-eqz v8, :cond_5

    .line 113
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 116
    move-result v8

    .line 117
    if-eqz v8, :cond_4

    .line 119
    invoke-interface {v2}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 122
    move-result-object v1

    .line 123
    goto :goto_4

    .line 124
    :cond_4
    new-instance v8, Ljava/lang/StringBuilder;

    .line 126
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 129
    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    invoke-virtual {v8, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 138
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 141
    move-result-object v1

    .line 142
    :cond_5
    :goto_4
    iget-object v2, p0, Lcom/google/android/material/textfield/TextInputLayout$e;->a:Lcom/google/android/material/textfield/TextInputLayout;

    .line 144
    invoke-static {v2}, Lcom/google/android/material/textfield/TextInputLayout;->i(Lcom/google/android/material/textfield/TextInputLayout;)Lcom/google/android/material/textfield/b0;

    .line 147
    move-result-object v2

    .line 148
    invoke-virtual {v2, p2}, Lcom/google/android/material/textfield/b0;->C(Landroidx/core/view/accessibility/b0;)V

    .line 151
    if-nez v7, :cond_6

    .line 153
    invoke-virtual {p2, v0}, Landroidx/core/view/accessibility/b0;->f2(Ljava/lang/CharSequence;)V

    .line 156
    goto :goto_5

    .line 157
    :cond_6
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 160
    move-result v2

    .line 161
    if-nez v2, :cond_7

    .line 163
    invoke-virtual {p2, v1}, Landroidx/core/view/accessibility/b0;->f2(Ljava/lang/CharSequence;)V

    .line 166
    if-nez v9, :cond_8

    .line 168
    if-eqz v4, :cond_8

    .line 170
    new-instance v2, Ljava/lang/StringBuilder;

    .line 172
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 175
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 178
    invoke-virtual {v2, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 184
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 187
    move-result-object v2

    .line 188
    invoke-virtual {p2, v2}, Landroidx/core/view/accessibility/b0;->f2(Ljava/lang/CharSequence;)V

    .line 191
    goto :goto_5

    .line 192
    :cond_7
    if-eqz v4, :cond_8

    .line 194
    invoke-virtual {p2, v4}, Landroidx/core/view/accessibility/b0;->f2(Ljava/lang/CharSequence;)V

    .line 197
    :cond_8
    :goto_5
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 200
    move-result v2

    .line 201
    if-nez v2, :cond_9

    .line 203
    invoke-virtual {p2, v1}, Landroidx/core/view/accessibility/b0;->C1(Ljava/lang/CharSequence;)V

    .line 206
    invoke-virtual {p2, v7}, Landroidx/core/view/accessibility/b0;->b2(Z)V

    .line 209
    :cond_9
    if-eqz v0, :cond_a

    .line 211
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 214
    move-result v0

    .line 215
    if-ne v0, v5, :cond_a

    .line 217
    goto :goto_6

    .line 218
    :cond_a
    const/4 v5, -0x1

    .line 219
    :goto_6
    invoke-virtual {p2, v5}, Landroidx/core/view/accessibility/b0;->L1(I)V

    .line 222
    if-eqz v11, :cond_c

    .line 224
    if-nez v10, :cond_b

    .line 226
    goto :goto_7

    .line 227
    :cond_b
    move-object v3, v6

    .line 228
    :goto_7
    invoke-virtual {p2, v3}, Landroidx/core/view/accessibility/b0;->w1(Ljava/lang/CharSequence;)V

    .line 231
    :cond_c
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout$e;->a:Lcom/google/android/material/textfield/TextInputLayout;

    .line 233
    invoke-static {v0}, Lcom/google/android/material/textfield/TextInputLayout;->g(Lcom/google/android/material/textfield/TextInputLayout;)Lcom/google/android/material/textfield/t;

    .line 236
    move-result-object v0

    .line 237
    invoke-virtual {v0}, Lcom/google/android/material/textfield/t;->q()Lcom/google/android/material/textfield/u;

    .line 240
    move-result-object v0

    .line 241
    invoke-virtual {v0, p1, p2}, Lcom/google/android/material/textfield/u;->o(Landroid/view/View;Landroidx/core/view/accessibility/b0;)V

    .line 244
    return-void
.end method

.method public onPopulateAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/view/accessibility/AccessibilityEvent;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/core/view/a;->onPopulateAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V

    .line 4
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout$e;->a:Lcom/google/android/material/textfield/TextInputLayout;

    .line 6
    invoke-static {v0}, Lcom/google/android/material/textfield/TextInputLayout;->g(Lcom/google/android/material/textfield/TextInputLayout;)Lcom/google/android/material/textfield/t;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/google/android/material/textfield/t;->q()Lcom/google/android/material/textfield/u;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, p1, p2}, Lcom/google/android/material/textfield/u;->p(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V

    .line 17
    return-void
.end method
