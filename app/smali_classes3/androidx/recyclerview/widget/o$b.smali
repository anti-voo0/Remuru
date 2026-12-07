.class Landroidx/recyclerview/widget/o$b;
.super Ljava/lang/Object;
.source "ItemTouchHelper.java"

# interfaces
.implements Landroidx/recyclerview/widget/RecyclerView$r;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/recyclerview/widget/o;


# direct methods
.method constructor <init>(Landroidx/recyclerview/widget/o;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/recyclerview/widget/o$b;->a:Landroidx/recyclerview/widget/o;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public a(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V
    .locals 7
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/view/MotionEvent;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/recyclerview/widget/o$b;->a:Landroidx/recyclerview/widget/o;

    .line 3
    iget-object p1, p1, Landroidx/recyclerview/widget/o;->z:Landroidx/core/view/e0;

    .line 5
    invoke-virtual {p1, p2}, Landroidx/core/view/e0;->b(Landroid/view/MotionEvent;)Z

    .line 8
    iget-object p1, p0, Landroidx/recyclerview/widget/o$b;->a:Landroidx/recyclerview/widget/o;

    .line 10
    iget-object p1, p1, Landroidx/recyclerview/widget/o;->t:Landroid/view/VelocityTracker;

    .line 12
    if-eqz p1, :cond_0

    .line 14
    invoke-virtual {p1, p2}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    .line 17
    :cond_0
    iget-object p1, p0, Landroidx/recyclerview/widget/o$b;->a:Landroidx/recyclerview/widget/o;

    .line 19
    iget p1, p1, Landroidx/recyclerview/widget/o;->l:I

    .line 21
    const/4 v0, -0x1

    .line 22
    if-ne p1, v0, :cond_1

    .line 24
    goto/16 :goto_0

    .line 26
    :cond_1
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 29
    move-result p1

    .line 30
    iget-object v1, p0, Landroidx/recyclerview/widget/o$b;->a:Landroidx/recyclerview/widget/o;

    .line 32
    iget v1, v1, Landroidx/recyclerview/widget/o;->l:I

    .line 34
    invoke-virtual {p2, v1}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    .line 37
    move-result v1

    .line 38
    if-ltz v1, :cond_2

    .line 40
    iget-object v2, p0, Landroidx/recyclerview/widget/o$b;->a:Landroidx/recyclerview/widget/o;

    .line 42
    invoke-virtual {v2, p1, p2, v1}, Landroidx/recyclerview/widget/o;->i(ILandroid/view/MotionEvent;I)V

    .line 45
    :cond_2
    iget-object v2, p0, Landroidx/recyclerview/widget/o$b;->a:Landroidx/recyclerview/widget/o;

    .line 47
    iget-object v3, v2, Landroidx/recyclerview/widget/o;->c:Landroidx/recyclerview/widget/RecyclerView$e0;

    .line 49
    if-nez v3, :cond_3

    .line 51
    goto :goto_0

    .line 52
    :cond_3
    const/4 v4, 0x0

    .line 53
    const/4 v5, 0x1

    .line 54
    if-eq p1, v5, :cond_9

    .line 56
    const/4 v6, 0x2

    .line 57
    if-eq p1, v6, :cond_7

    .line 59
    const/4 v1, 0x3

    .line 60
    if-eq p1, v1, :cond_6

    .line 62
    const/4 v0, 0x6

    .line 63
    if-eq p1, v0, :cond_4

    .line 65
    goto :goto_0

    .line 66
    :cond_4
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 69
    move-result p1

    .line 70
    invoke-virtual {p2, p1}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 73
    move-result v0

    .line 74
    iget-object v1, p0, Landroidx/recyclerview/widget/o$b;->a:Landroidx/recyclerview/widget/o;

    .line 76
    iget v2, v1, Landroidx/recyclerview/widget/o;->l:I

    .line 78
    if-ne v0, v2, :cond_8

    .line 80
    if-nez p1, :cond_5

    .line 82
    move v4, v5

    .line 83
    :cond_5
    invoke-virtual {p2, v4}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 86
    move-result v0

    .line 87
    iput v0, v1, Landroidx/recyclerview/widget/o;->l:I

    .line 89
    iget-object v0, p0, Landroidx/recyclerview/widget/o$b;->a:Landroidx/recyclerview/widget/o;

    .line 91
    iget v1, v0, Landroidx/recyclerview/widget/o;->o:I

    .line 93
    invoke-virtual {v0, p2, v1, p1}, Landroidx/recyclerview/widget/o;->G(Landroid/view/MotionEvent;II)V

    .line 96
    return-void

    .line 97
    :cond_6
    iget-object p1, v2, Landroidx/recyclerview/widget/o;->t:Landroid/view/VelocityTracker;

    .line 99
    if-eqz p1, :cond_9

    .line 101
    invoke-virtual {p1}, Landroid/view/VelocityTracker;->clear()V

    .line 104
    goto :goto_1

    .line 105
    :cond_7
    if-ltz v1, :cond_8

    .line 107
    iget p1, v2, Landroidx/recyclerview/widget/o;->o:I

    .line 109
    invoke-virtual {v2, p2, p1, v1}, Landroidx/recyclerview/widget/o;->G(Landroid/view/MotionEvent;II)V

    .line 112
    iget-object p1, p0, Landroidx/recyclerview/widget/o$b;->a:Landroidx/recyclerview/widget/o;

    .line 114
    invoke-virtual {p1, v3}, Landroidx/recyclerview/widget/o;->t(Landroidx/recyclerview/widget/RecyclerView$e0;)V

    .line 117
    iget-object p1, p0, Landroidx/recyclerview/widget/o$b;->a:Landroidx/recyclerview/widget/o;

    .line 119
    iget-object p2, p1, Landroidx/recyclerview/widget/o;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 121
    iget-object p1, p1, Landroidx/recyclerview/widget/o;->s:Ljava/lang/Runnable;

    .line 123
    invoke-virtual {p2, p1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 126
    iget-object p1, p0, Landroidx/recyclerview/widget/o$b;->a:Landroidx/recyclerview/widget/o;

    .line 128
    iget-object p1, p1, Landroidx/recyclerview/widget/o;->s:Ljava/lang/Runnable;

    .line 130
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 133
    iget-object p1, p0, Landroidx/recyclerview/widget/o$b;->a:Landroidx/recyclerview/widget/o;

    .line 135
    iget-object p1, p1, Landroidx/recyclerview/widget/o;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 137
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 140
    :cond_8
    :goto_0
    return-void

    .line 141
    :cond_9
    :goto_1
    iget-object p1, p0, Landroidx/recyclerview/widget/o$b;->a:Landroidx/recyclerview/widget/o;

    .line 143
    const/4 p2, 0x0

    .line 144
    invoke-virtual {p1, p2, v4}, Landroidx/recyclerview/widget/o;->z(Landroidx/recyclerview/widget/RecyclerView$e0;I)V

    .line 147
    iget-object p1, p0, Landroidx/recyclerview/widget/o$b;->a:Landroidx/recyclerview/widget/o;

    .line 149
    iput v0, p1, Landroidx/recyclerview/widget/o;->l:I

    .line 151
    return-void
.end method

.method public c(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)Z
    .locals 5
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/view/MotionEvent;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/recyclerview/widget/o$b;->a:Landroidx/recyclerview/widget/o;

    .line 3
    iget-object p1, p1, Landroidx/recyclerview/widget/o;->z:Landroidx/core/view/e0;

    .line 5
    invoke-virtual {p1, p2}, Landroidx/core/view/e0;->b(Landroid/view/MotionEvent;)Z

    .line 8
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 11
    move-result p1

    .line 12
    const/4 v0, 0x1

    .line 13
    const/4 v1, 0x0

    .line 14
    if-nez p1, :cond_1

    .line 16
    iget-object p1, p0, Landroidx/recyclerview/widget/o$b;->a:Landroidx/recyclerview/widget/o;

    .line 18
    invoke-virtual {p2, v1}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 21
    move-result v2

    .line 22
    iput v2, p1, Landroidx/recyclerview/widget/o;->l:I

    .line 24
    iget-object p1, p0, Landroidx/recyclerview/widget/o$b;->a:Landroidx/recyclerview/widget/o;

    .line 26
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 29
    move-result v2

    .line 30
    iput v2, p1, Landroidx/recyclerview/widget/o;->d:F

    .line 32
    iget-object p1, p0, Landroidx/recyclerview/widget/o$b;->a:Landroidx/recyclerview/widget/o;

    .line 34
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 37
    move-result v2

    .line 38
    iput v2, p1, Landroidx/recyclerview/widget/o;->e:F

    .line 40
    iget-object p1, p0, Landroidx/recyclerview/widget/o$b;->a:Landroidx/recyclerview/widget/o;

    .line 42
    invoke-virtual {p1}, Landroidx/recyclerview/widget/o;->u()V

    .line 45
    iget-object p1, p0, Landroidx/recyclerview/widget/o$b;->a:Landroidx/recyclerview/widget/o;

    .line 47
    iget-object v2, p1, Landroidx/recyclerview/widget/o;->c:Landroidx/recyclerview/widget/RecyclerView$e0;

    .line 49
    if-nez v2, :cond_4

    .line 51
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/o;->m(Landroid/view/MotionEvent;)Landroidx/recyclerview/widget/o$h;

    .line 54
    move-result-object p1

    .line 55
    if-eqz p1, :cond_4

    .line 57
    iget-object v2, p0, Landroidx/recyclerview/widget/o$b;->a:Landroidx/recyclerview/widget/o;

    .line 59
    iget v3, v2, Landroidx/recyclerview/widget/o;->d:F

    .line 61
    iget v4, p1, Landroidx/recyclerview/widget/o$h;->j:F

    .line 63
    sub-float/2addr v3, v4

    .line 64
    iput v3, v2, Landroidx/recyclerview/widget/o;->d:F

    .line 66
    iget v3, v2, Landroidx/recyclerview/widget/o;->e:F

    .line 68
    iget v4, p1, Landroidx/recyclerview/widget/o$h;->k:F

    .line 70
    sub-float/2addr v3, v4

    .line 71
    iput v3, v2, Landroidx/recyclerview/widget/o;->e:F

    .line 73
    iget-object v3, p1, Landroidx/recyclerview/widget/o$h;->e:Landroidx/recyclerview/widget/RecyclerView$e0;

    .line 75
    invoke-virtual {v2, v3, v0}, Landroidx/recyclerview/widget/o;->l(Landroidx/recyclerview/widget/RecyclerView$e0;Z)V

    .line 78
    iget-object v2, p0, Landroidx/recyclerview/widget/o$b;->a:Landroidx/recyclerview/widget/o;

    .line 80
    iget-object v2, v2, Landroidx/recyclerview/widget/o;->a:Ljava/util/List;

    .line 82
    iget-object v3, p1, Landroidx/recyclerview/widget/o$h;->e:Landroidx/recyclerview/widget/RecyclerView$e0;

    .line 84
    iget-object v3, v3, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 86
    invoke-interface {v2, v3}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 89
    move-result v2

    .line 90
    if-eqz v2, :cond_0

    .line 92
    iget-object v2, p0, Landroidx/recyclerview/widget/o$b;->a:Landroidx/recyclerview/widget/o;

    .line 94
    iget-object v3, v2, Landroidx/recyclerview/widget/o;->m:Landroidx/recyclerview/widget/o$f;

    .line 96
    iget-object v2, v2, Landroidx/recyclerview/widget/o;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 98
    iget-object v4, p1, Landroidx/recyclerview/widget/o$h;->e:Landroidx/recyclerview/widget/RecyclerView$e0;

    .line 100
    invoke-virtual {v3, v2, v4}, Landroidx/recyclerview/widget/o$f;->c(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$e0;)V

    .line 103
    :cond_0
    iget-object v2, p0, Landroidx/recyclerview/widget/o$b;->a:Landroidx/recyclerview/widget/o;

    .line 105
    iget-object v3, p1, Landroidx/recyclerview/widget/o$h;->e:Landroidx/recyclerview/widget/RecyclerView$e0;

    .line 107
    iget p1, p1, Landroidx/recyclerview/widget/o$h;->f:I

    .line 109
    invoke-virtual {v2, v3, p1}, Landroidx/recyclerview/widget/o;->z(Landroidx/recyclerview/widget/RecyclerView$e0;I)V

    .line 112
    iget-object p1, p0, Landroidx/recyclerview/widget/o$b;->a:Landroidx/recyclerview/widget/o;

    .line 114
    iget v2, p1, Landroidx/recyclerview/widget/o;->o:I

    .line 116
    invoke-virtual {p1, p2, v2, v1}, Landroidx/recyclerview/widget/o;->G(Landroid/view/MotionEvent;II)V

    .line 119
    goto :goto_1

    .line 120
    :cond_1
    const/4 v2, 0x3

    .line 121
    const/4 v3, -0x1

    .line 122
    if-eq p1, v2, :cond_3

    .line 124
    if-ne p1, v0, :cond_2

    .line 126
    goto :goto_0

    .line 127
    :cond_2
    iget-object v2, p0, Landroidx/recyclerview/widget/o$b;->a:Landroidx/recyclerview/widget/o;

    .line 129
    iget v2, v2, Landroidx/recyclerview/widget/o;->l:I

    .line 131
    if-eq v2, v3, :cond_4

    .line 133
    invoke-virtual {p2, v2}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    .line 136
    move-result v2

    .line 137
    if-ltz v2, :cond_4

    .line 139
    iget-object v3, p0, Landroidx/recyclerview/widget/o$b;->a:Landroidx/recyclerview/widget/o;

    .line 141
    invoke-virtual {v3, p1, p2, v2}, Landroidx/recyclerview/widget/o;->i(ILandroid/view/MotionEvent;I)V

    .line 144
    goto :goto_1

    .line 145
    :cond_3
    :goto_0
    iget-object p1, p0, Landroidx/recyclerview/widget/o$b;->a:Landroidx/recyclerview/widget/o;

    .line 147
    iput v3, p1, Landroidx/recyclerview/widget/o;->l:I

    .line 149
    const/4 v2, 0x0

    .line 150
    invoke-virtual {p1, v2, v1}, Landroidx/recyclerview/widget/o;->z(Landroidx/recyclerview/widget/RecyclerView$e0;I)V

    .line 153
    :cond_4
    :goto_1
    iget-object p1, p0, Landroidx/recyclerview/widget/o$b;->a:Landroidx/recyclerview/widget/o;

    .line 155
    iget-object p1, p1, Landroidx/recyclerview/widget/o;->t:Landroid/view/VelocityTracker;

    .line 157
    if-eqz p1, :cond_5

    .line 159
    invoke-virtual {p1, p2}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    .line 162
    :cond_5
    iget-object p1, p0, Landroidx/recyclerview/widget/o$b;->a:Landroidx/recyclerview/widget/o;

    .line 164
    iget-object p1, p1, Landroidx/recyclerview/widget/o;->c:Landroidx/recyclerview/widget/RecyclerView$e0;

    .line 166
    if-eqz p1, :cond_6

    .line 168
    return v0

    .line 169
    :cond_6
    return v1
.end method

.method public e(Z)V
    .locals 2

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    return-void

    .line 4
    :cond_0
    iget-object p1, p0, Landroidx/recyclerview/widget/o$b;->a:Landroidx/recyclerview/widget/o;

    .line 6
    const/4 v0, 0x0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p1, v0, v1}, Landroidx/recyclerview/widget/o;->z(Landroidx/recyclerview/widget/RecyclerView$e0;I)V

    .line 11
    return-void
.end method
