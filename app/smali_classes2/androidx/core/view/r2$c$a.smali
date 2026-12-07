.class Landroidx/core/view/r2$c$a;
.super Ljava/lang/Object;
.source "WindowInsetsAnimationCompat.java"

# interfaces
.implements Landroid/view/View$OnApplyWindowInsetsListener;


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x15
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/view/r2$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "a"
.end annotation


# static fields
.field private static final c:I = 0xa0

.field private static final d:I = 0xfa


# instance fields
.field final a:Landroidx/core/view/r2$b;

.field private b:Landroidx/core/view/o3;


# direct methods
.method constructor <init>(Landroid/view/View;Landroidx/core/view/r2$b;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p2, p0, Landroidx/core/view/r2$c$a;->a:Landroidx/core/view/r2$b;

    .line 6
    invoke-static {p1}, Landroidx/core/view/y1;->t0(Landroid/view/View;)Landroidx/core/view/o3;

    .line 9
    move-result-object p1

    .line 10
    if-eqz p1, :cond_0

    .line 12
    new-instance p2, Landroidx/core/view/o3$b;

    .line 14
    invoke-direct {p2, p1}, Landroidx/core/view/o3$b;-><init>(Landroidx/core/view/o3;)V

    .line 17
    invoke-virtual {p2}, Landroidx/core/view/o3$b;->a()Landroidx/core/view/o3;

    .line 20
    move-result-object p1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    :goto_0
    iput-object p1, p0, Landroidx/core/view/r2$c$a;->b:Landroidx/core/view/o3;

    .line 25
    return-void
.end method


# virtual methods
.method public onApplyWindowInsets(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 12

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/View;->isLaidOut()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-static {p2, p1}, Landroidx/core/view/o3;->M(Landroid/view/WindowInsets;Landroid/view/View;)Landroidx/core/view/o3;

    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Landroidx/core/view/r2$c$a;->b:Landroidx/core/view/o3;

    .line 13
    invoke-static {p1, p2}, Landroidx/core/view/r2$c;->q(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    .line 16
    move-result-object p1

    .line 17
    return-object p1

    .line 18
    :cond_0
    invoke-static {p2, p1}, Landroidx/core/view/o3;->M(Landroid/view/WindowInsets;Landroid/view/View;)Landroidx/core/view/o3;

    .line 21
    move-result-object v3

    .line 22
    iget-object v0, p0, Landroidx/core/view/r2$c$a;->b:Landroidx/core/view/o3;

    .line 24
    if-nez v0, :cond_1

    .line 26
    invoke-static {p1}, Landroidx/core/view/y1;->t0(Landroid/view/View;)Landroidx/core/view/o3;

    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, Landroidx/core/view/r2$c$a;->b:Landroidx/core/view/o3;

    .line 32
    :cond_1
    iget-object v0, p0, Landroidx/core/view/r2$c$a;->b:Landroidx/core/view/o3;

    .line 34
    if-nez v0, :cond_2

    .line 36
    iput-object v3, p0, Landroidx/core/view/r2$c$a;->b:Landroidx/core/view/o3;

    .line 38
    invoke-static {p1, p2}, Landroidx/core/view/r2$c;->q(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    .line 41
    move-result-object p1

    .line 42
    return-object p1

    .line 43
    :cond_2
    invoke-static {p1}, Landroidx/core/view/r2$c;->r(Landroid/view/View;)Landroidx/core/view/r2$b;

    .line 46
    move-result-object v0

    .line 47
    if-eqz v0, :cond_3

    .line 49
    iget-object v0, v0, Landroidx/core/view/r2$b;->a:Landroidx/core/view/o3;

    .line 51
    invoke-static {v0, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_3

    .line 57
    invoke-static {p1, p2}, Landroidx/core/view/r2$c;->q(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    .line 60
    move-result-object p1

    .line 61
    return-object p1

    .line 62
    :cond_3
    const/4 v0, 0x1

    .line 63
    new-array v1, v0, [I

    .line 65
    new-array v0, v0, [I

    .line 67
    iget-object v2, p0, Landroidx/core/view/r2$c$a;->b:Landroidx/core/view/o3;

    .line 69
    invoke-static {v3, v2, v1, v0}, Landroidx/core/view/r2$c;->i(Landroidx/core/view/o3;Landroidx/core/view/o3;[I[I)V

    .line 72
    const/4 v2, 0x0

    .line 73
    aget v1, v1, v2

    .line 75
    aget v0, v0, v2

    .line 77
    or-int v5, v1, v0

    .line 79
    if-nez v5, :cond_4

    .line 81
    iput-object v3, p0, Landroidx/core/view/r2$c$a;->b:Landroidx/core/view/o3;

    .line 83
    invoke-static {p1, p2}, Landroidx/core/view/r2$c;->q(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    .line 86
    move-result-object p1

    .line 87
    return-object p1

    .line 88
    :cond_4
    iget-object v4, p0, Landroidx/core/view/r2$c$a;->b:Landroidx/core/view/o3;

    .line 90
    invoke-static {v1, v0}, Landroidx/core/view/r2$c;->k(II)Landroid/view/animation/Interpolator;

    .line 93
    move-result-object v0

    .line 94
    new-instance v9, Landroidx/core/view/r2;

    .line 96
    and-int/lit8 v1, v5, 0x8

    .line 98
    if-eqz v1, :cond_5

    .line 100
    const-wide/16 v6, 0xa0

    .line 102
    goto :goto_0

    .line 103
    :cond_5
    const-wide/16 v6, 0xfa

    .line 105
    :goto_0
    invoke-direct {v9, v5, v0, v6, v7}, Landroidx/core/view/r2;-><init>(ILandroid/view/animation/Interpolator;J)V

    .line 108
    const/4 v0, 0x0

    .line 109
    invoke-virtual {v9, v0}, Landroidx/core/view/r2;->i(F)V

    .line 112
    const/4 v0, 0x2

    .line 113
    new-array v0, v0, [F

    .line 115
    fill-array-data v0, :array_0

    .line 118
    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 121
    move-result-object v0

    .line 122
    invoke-virtual {v9}, Landroidx/core/view/r2;->b()J

    .line 125
    move-result-wide v6

    .line 126
    invoke-virtual {v0, v6, v7}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 129
    move-result-object v11

    .line 130
    invoke-static {v3, v4, v5}, Landroidx/core/view/r2$c;->j(Landroidx/core/view/o3;Landroidx/core/view/o3;I)Landroidx/core/view/r2$a;

    .line 133
    move-result-object v10

    .line 134
    invoke-static {p1, v9, v3, v2}, Landroidx/core/view/r2$c;->n(Landroid/view/View;Landroidx/core/view/r2;Landroidx/core/view/o3;Z)V

    .line 137
    new-instance v0, Landroidx/core/view/r2$c$a$a;

    .line 139
    move-object v1, p0

    .line 140
    move-object v6, p1

    .line 141
    move-object v2, v9

    .line 142
    invoke-direct/range {v0 .. v6}, Landroidx/core/view/r2$c$a$a;-><init>(Landroidx/core/view/r2$c$a;Landroidx/core/view/r2;Landroidx/core/view/o3;Landroidx/core/view/o3;ILandroid/view/View;)V

    .line 145
    invoke-virtual {v11, v0}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 148
    new-instance p1, Landroidx/core/view/r2$c$a$b;

    .line 150
    invoke-direct {p1, p0, v2, v6}, Landroidx/core/view/r2$c$a$b;-><init>(Landroidx/core/view/r2$c$a;Landroidx/core/view/r2;Landroid/view/View;)V

    .line 153
    invoke-virtual {v11, p1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 156
    move-object v8, v6

    .line 157
    new-instance v6, Landroidx/core/view/r2$c$a$c;

    .line 159
    move-object v7, v1

    .line 160
    invoke-direct/range {v6 .. v11}, Landroidx/core/view/r2$c$a$c;-><init>(Landroidx/core/view/r2$c$a;Landroid/view/View;Landroidx/core/view/r2;Landroidx/core/view/r2$a;Landroid/animation/ValueAnimator;)V

    .line 163
    move-object p1, v6

    .line 164
    move-object v6, v8

    .line 165
    invoke-static {v6, p1}, Landroidx/core/view/g1;->a(Landroid/view/View;Ljava/lang/Runnable;)Landroidx/core/view/g1;

    .line 168
    iput-object v3, v1, Landroidx/core/view/r2$c$a;->b:Landroidx/core/view/o3;

    .line 170
    invoke-static {v6, p2}, Landroidx/core/view/r2$c;->q(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    .line 173
    move-result-object p1

    .line 174
    return-object p1

    .line 115
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method
