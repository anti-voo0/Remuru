.class public final Landroidx/compose/material3/internal/k0;
.super Ljava/lang/Object;
.source "BackHandler.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0004\u001a\'\u0010\u0005\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002H\u0001\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001aV\u0010\u0010\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002;\u0010\u0004\u001a7\u0008\u0001\u0012\u001d\u0012\u001b\u0012\u0008\u0012\u00060\tj\u0002`\n0\u0008\u00a2\u0006\u000c\u0008\u000b\u0012\u0008\u0008\u000c\u0012\u0004\u0008\u0008(\r\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00030\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0007H\u0001\u00a2\u0006\u0004\u0008\u0010\u0010\u0011*\u000c\u0008\u0000\u0010\u0012\"\u00020\t2\u00020\t\u00a8\u0006\u0013"
    }
    d2 = {
        "",
        "enabled",
        "Lkotlin/Function0;",
        "",
        "onBack",
        "c",
        "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)V",
        "Lkotlin/Function2;",
        "Lkotlinx/coroutines/flow/i;",
        "Landroidx/activity/m;",
        "Landroidx/compose/material3/internal/BackEventCompat;",
        "Lkotlin/ParameterName;",
        "name",
        "progress",
        "Lkotlin/coroutines/Continuation;",
        "",
        "e",
        "(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V",
        "BackEventCompat",
        "material3"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static synthetic a(ZLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/material3/internal/k0;->f(ZLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(ZLkotlin/jvm/functions/Function0;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/material3/internal/k0;->d(ZLkotlin/jvm/functions/Function0;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final c(ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)V
    .locals 7
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    const v0, -0x4fd2508f

    .line 4
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p2

    .line 8
    and-int/lit8 v1, p4, 0x1

    .line 10
    if-eqz v1, :cond_0

    .line 12
    or-int/lit8 v2, p3, 0x6

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    and-int/lit8 v2, p3, 0x6

    .line 17
    if-nez v2, :cond_2

    .line 19
    invoke-interface {p2, p0}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_1

    .line 25
    const/4 v2, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 v2, 0x2

    .line 28
    :goto_0
    or-int/2addr v2, p3

    .line 29
    goto :goto_1

    .line 30
    :cond_2
    move v2, p3

    .line 31
    :goto_1
    and-int/lit8 v3, p4, 0x2

    .line 33
    if-eqz v3, :cond_3

    .line 35
    or-int/lit8 v2, v2, 0x30

    .line 37
    goto :goto_3

    .line 38
    :cond_3
    and-int/lit8 v3, p3, 0x30

    .line 40
    if-nez v3, :cond_5

    .line 42
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 45
    move-result v3

    .line 46
    if-eqz v3, :cond_4

    .line 48
    const/16 v3, 0x20

    .line 50
    goto :goto_2

    .line 51
    :cond_4
    const/16 v3, 0x10

    .line 53
    :goto_2
    or-int/2addr v2, v3

    .line 54
    :cond_5
    :goto_3
    and-int/lit8 v3, v2, 0x13

    .line 56
    const/4 v4, 0x1

    .line 57
    const/16 v5, 0x12

    .line 59
    const/4 v6, 0x0

    .line 60
    if-eq v3, v5, :cond_6

    .line 62
    move v3, v4

    .line 63
    goto :goto_4

    .line 64
    :cond_6
    move v3, v6

    .line 65
    :goto_4
    and-int/lit8 v5, v2, 0x1

    .line 67
    invoke-interface {p2, v3, v5}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 70
    move-result v3

    .line 71
    if-eqz v3, :cond_9

    .line 73
    if-eqz v1, :cond_7

    .line 75
    move p0, v4

    .line 76
    :cond_7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 79
    move-result v1

    .line 80
    if-eqz v1, :cond_8

    .line 82
    const/4 v1, -0x1

    .line 83
    const-string v3, "androidx.compose.material3.internal.BackHandler (BackHandler.android.kt:24)"

    .line 85
    invoke-static {v0, v2, v1, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 88
    :cond_8
    and-int/lit8 v0, v2, 0x7e

    .line 90
    invoke-static {p0, p1, p2, v0, v6}, Landroidx/activity/compose/n;->g(ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)V

    .line 93
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 96
    move-result v0

    .line 97
    if-eqz v0, :cond_a

    .line 99
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 102
    goto :goto_5

    .line 103
    :cond_9
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->E()V

    .line 106
    :cond_a
    :goto_5
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 109
    move-result-object p2

    .line 110
    if-eqz p2, :cond_b

    .line 112
    new-instance v0, Landroidx/compose/material3/internal/i0;

    .line 114
    invoke-direct {v0, p0, p1, p3, p4}, Landroidx/compose/material3/internal/i0;-><init>(ZLkotlin/jvm/functions/Function0;II)V

    .line 117
    check-cast p2, Landroidx/compose/runtime/m6;

    .line 119
    invoke-virtual {p2, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 122
    :cond_b
    return-void
.end method

.method private static final d(ZLkotlin/jvm/functions/Function0;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    or-int/lit8 p2, p2, 0x1

    .line 3
    invoke-static {p2}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result p2

    .line 7
    invoke-static {p0, p1, p4, p2, p3}, Landroidx/compose/material3/internal/k0;->c(ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method public static final e(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 7
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Lkotlinx/coroutines/flow/i<",
            "Landroidx/activity/m;",
            ">;-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    const v0, -0x55b4dc41

    .line 4
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p2

    .line 8
    and-int/lit8 v1, p4, 0x1

    .line 10
    if-eqz v1, :cond_0

    .line 12
    or-int/lit8 v2, p3, 0x6

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    and-int/lit8 v2, p3, 0x6

    .line 17
    if-nez v2, :cond_2

    .line 19
    invoke-interface {p2, p0}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_1

    .line 25
    const/4 v2, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 v2, 0x2

    .line 28
    :goto_0
    or-int/2addr v2, p3

    .line 29
    goto :goto_1

    .line 30
    :cond_2
    move v2, p3

    .line 31
    :goto_1
    and-int/lit8 v3, p4, 0x2

    .line 33
    if-eqz v3, :cond_3

    .line 35
    or-int/lit8 v2, v2, 0x30

    .line 37
    goto :goto_3

    .line 38
    :cond_3
    and-int/lit8 v3, p3, 0x30

    .line 40
    if-nez v3, :cond_5

    .line 42
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 45
    move-result v3

    .line 46
    if-eqz v3, :cond_4

    .line 48
    const/16 v3, 0x20

    .line 50
    goto :goto_2

    .line 51
    :cond_4
    const/16 v3, 0x10

    .line 53
    :goto_2
    or-int/2addr v2, v3

    .line 54
    :cond_5
    :goto_3
    and-int/lit8 v3, v2, 0x13

    .line 56
    const/4 v4, 0x1

    .line 57
    const/16 v5, 0x12

    .line 59
    const/4 v6, 0x0

    .line 60
    if-eq v3, v5, :cond_6

    .line 62
    move v3, v4

    .line 63
    goto :goto_4

    .line 64
    :cond_6
    move v3, v6

    .line 65
    :goto_4
    and-int/lit8 v5, v2, 0x1

    .line 67
    invoke-interface {p2, v3, v5}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 70
    move-result v3

    .line 71
    if-eqz v3, :cond_9

    .line 73
    if-eqz v1, :cond_7

    .line 75
    move p0, v4

    .line 76
    :cond_7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 79
    move-result v1

    .line 80
    if-eqz v1, :cond_8

    .line 82
    const/4 v1, -0x1

    .line 83
    const-string v3, "androidx.compose.material3.internal.PredictiveBackHandler (BackHandler.android.kt:32)"

    .line 85
    invoke-static {v0, v2, v1, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 88
    :cond_8
    and-int/lit8 v0, v2, 0x7e

    .line 90
    invoke-static {p0, p1, p2, v0, v6}, Landroidx/activity/compose/i0;->g(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 93
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 96
    move-result v0

    .line 97
    if-eqz v0, :cond_a

    .line 99
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 102
    goto :goto_5

    .line 103
    :cond_9
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->E()V

    .line 106
    :cond_a
    :goto_5
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 109
    move-result-object p2

    .line 110
    if-eqz p2, :cond_b

    .line 112
    new-instance v0, Landroidx/compose/material3/internal/j0;

    .line 114
    invoke-direct {v0, p0, p1, p3, p4}, Landroidx/compose/material3/internal/j0;-><init>(ZLkotlin/jvm/functions/Function2;II)V

    .line 117
    check-cast p2, Landroidx/compose/runtime/m6;

    .line 119
    invoke-virtual {p2, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 122
    :cond_b
    return-void
.end method

.method private static final f(ZLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    or-int/lit8 p2, p2, 0x1

    .line 3
    invoke-static {p2}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result p2

    .line 7
    invoke-static {p0, p1, p4, p2, p3}, Landroidx/compose/material3/internal/k0;->e(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method
