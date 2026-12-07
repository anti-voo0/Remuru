.class Lcom/google/android/material/bottomsheet/BottomSheetBehavior$d;
.super Ljava/lang/Object;
.source "BottomSheetBehavior.java"

# interfaces
.implements Lcom/google/android/material/internal/g0$e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->O1(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Z

.field final synthetic b:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;


# direct methods
.method constructor <init>(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010
        }
        names = {
            null,
            null
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior$d;->b:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 3
    iput-boolean p2, p0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior$d;->a:Z

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;Landroidx/core/view/o3;Lcom/google/android/material/internal/g0$f;)Landroidx/core/view/o3;
    .locals 10

    .prologue
    .line 1
    const/16 v0, 0x207

    .line 3
    invoke-virtual {p2, v0}, Landroidx/core/view/o3;->f(I)Landroidx/core/graphics/m;

    .line 6
    move-result-object v0

    .line 7
    const/16 v1, 0x20

    .line 9
    invoke-virtual {p2, v1}, Landroidx/core/view/o3;->f(I)Landroidx/core/graphics/m;

    .line 12
    move-result-object v1

    .line 13
    iget-object v2, p0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior$d;->b:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 15
    iget v3, v0, Landroidx/core/graphics/m;->b:I

    .line 17
    invoke-static {v2, v3}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->b0(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;I)I

    .line 20
    invoke-static {p1}, Lcom/google/android/material/internal/g0;->s(Landroid/view/View;)Z

    .line 23
    move-result v2

    .line 24
    invoke-virtual {p1}, Landroid/view/View;->getPaddingBottom()I

    .line 27
    move-result v3

    .line 28
    invoke-virtual {p1}, Landroid/view/View;->getPaddingLeft()I

    .line 31
    move-result v4

    .line 32
    invoke-virtual {p1}, Landroid/view/View;->getPaddingRight()I

    .line 35
    move-result v5

    .line 36
    iget-object v6, p0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior$d;->b:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 38
    invoke-static {v6}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->c0(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)Z

    .line 41
    move-result v6

    .line 42
    if-eqz v6, :cond_0

    .line 44
    iget-object v3, p0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior$d;->b:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 46
    invoke-virtual {p2}, Landroidx/core/view/o3;->o()I

    .line 49
    move-result v6

    .line 50
    invoke-static {v3, v6}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->e0(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;I)I

    .line 53
    iget v3, p3, Lcom/google/android/material/internal/g0$f;->d:I

    .line 55
    iget-object v6, p0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior$d;->b:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 57
    invoke-static {v6}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->d0(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)I

    .line 60
    move-result v6

    .line 61
    add-int/2addr v3, v6

    .line 62
    :cond_0
    iget-object v6, p0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior$d;->b:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 64
    invoke-static {v6}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->f0(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)Z

    .line 67
    move-result v6

    .line 68
    if-eqz v6, :cond_2

    .line 70
    if-eqz v2, :cond_1

    .line 72
    iget v4, p3, Lcom/google/android/material/internal/g0$f;->c:I

    .line 74
    goto :goto_0

    .line 75
    :cond_1
    iget v4, p3, Lcom/google/android/material/internal/g0$f;->a:I

    .line 77
    :goto_0
    iget v6, v0, Landroidx/core/graphics/m;->a:I

    .line 79
    add-int/2addr v4, v6

    .line 80
    :cond_2
    iget-object v6, p0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior$d;->b:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 82
    invoke-static {v6}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->g0(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)Z

    .line 85
    move-result v6

    .line 86
    if-eqz v6, :cond_4

    .line 88
    if-eqz v2, :cond_3

    .line 90
    iget p3, p3, Lcom/google/android/material/internal/g0$f;->a:I

    .line 92
    goto :goto_1

    .line 93
    :cond_3
    iget p3, p3, Lcom/google/android/material/internal/g0$f;->c:I

    .line 95
    :goto_1
    iget v2, v0, Landroidx/core/graphics/m;->c:I

    .line 97
    add-int v5, p3, v2

    .line 99
    :cond_4
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 102
    move-result-object p3

    .line 103
    check-cast p3, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 105
    iget-object v2, p0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior$d;->b:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 107
    invoke-static {v2}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->h0(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)Z

    .line 110
    move-result v2

    .line 111
    const/4 v6, 0x0

    .line 112
    const/4 v7, 0x1

    .line 113
    if-eqz v2, :cond_5

    .line 115
    iget v2, p3, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 117
    iget v8, v0, Landroidx/core/graphics/m;->a:I

    .line 119
    if-eq v2, v8, :cond_5

    .line 121
    iput v8, p3, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 123
    move v2, v7

    .line 124
    goto :goto_2

    .line 125
    :cond_5
    move v2, v6

    .line 126
    :goto_2
    iget-object v8, p0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior$d;->b:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 128
    invoke-static {v8}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->i0(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)Z

    .line 131
    move-result v8

    .line 132
    if-eqz v8, :cond_6

    .line 134
    iget v8, p3, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 136
    iget v9, v0, Landroidx/core/graphics/m;->c:I

    .line 138
    if-eq v8, v9, :cond_6

    .line 140
    iput v9, p3, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 142
    move v2, v7

    .line 143
    :cond_6
    iget-object v8, p0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior$d;->b:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 145
    invoke-static {v8}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->O(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)Z

    .line 148
    move-result v8

    .line 149
    if-eqz v8, :cond_7

    .line 151
    iget v8, p3, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 153
    iget v0, v0, Landroidx/core/graphics/m;->b:I

    .line 155
    if-eq v8, v0, :cond_7

    .line 157
    iput v0, p3, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 159
    goto :goto_3

    .line 160
    :cond_7
    move v7, v2

    .line 161
    :goto_3
    if-eqz v7, :cond_8

    .line 163
    invoke-virtual {p1, p3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 166
    :cond_8
    invoke-virtual {p1}, Landroid/view/View;->getPaddingTop()I

    .line 169
    move-result p3

    .line 170
    invoke-virtual {p1, v4, p3, v5, v3}, Landroid/view/View;->setPadding(IIII)V

    .line 173
    iget-boolean p1, p0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior$d;->a:Z

    .line 175
    if-eqz p1, :cond_9

    .line 177
    iget-object p1, p0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior$d;->b:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 179
    iget p3, v1, Landroidx/core/graphics/m;->d:I

    .line 181
    invoke-static {p1, p3}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->P(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;I)I

    .line 184
    :cond_9
    iget-object p1, p0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior$d;->b:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 186
    invoke-static {p1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->c0(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)Z

    .line 189
    move-result p1

    .line 190
    if-nez p1, :cond_b

    .line 192
    iget-boolean p1, p0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior$d;->a:Z

    .line 194
    if-eqz p1, :cond_a

    .line 196
    goto :goto_4

    .line 197
    :cond_a
    return-object p2

    .line 198
    :cond_b
    :goto_4
    iget-object p1, p0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior$d;->b:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 200
    invoke-static {p1, v6}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->Q(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Z)V

    .line 203
    return-object p2
.end method
