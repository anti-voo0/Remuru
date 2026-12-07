.class public final Le3/b;
.super Ljava/lang/Object;
.source "NavComposeUtils.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0004\u001aV\u0010\r\u001a\u00020\n2\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002;\u0010\u000c\u001a7\u0008\u0001\u0012\u001d\u0012\u001b\u0012\u0008\u0012\u00060\u0004j\u0002`\u00050\u0003\u00a2\u0006\u000c\u0008\u0006\u0012\u0008\u0008\u0007\u0012\u0004\u0008\u0008(\u0008\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0002H\u0001\u00a2\u0006\u0004\u0008\r\u0010\u000e\u001a\u000f\u0010\u0010\u001a\u00020\u000fH\u0000\u00a2\u0006\u0004\u0008\u0010\u0010\u0011*\u000c\u0008\u0000\u0010\u0012\"\u00020\u00042\u00020\u0004\u00a8\u0006\u0013"
    }
    d2 = {
        "",
        "enabled",
        "Lkotlin/Function2;",
        "Lkotlinx/coroutines/flow/i;",
        "Landroidx/activity/m;",
        "Landroidx/navigation/compose/internal/BackEventCompat;",
        "Lkotlin/ParameterName;",
        "name",
        "progress",
        "Lkotlin/coroutines/Continuation;",
        "",
        "",
        "onBack",
        "b",
        "(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V",
        "",
        "d",
        "()Ljava/lang/String;",
        "BackEventCompat",
        "navigation-compose_release"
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
    invoke-static/range {p0 .. p5}, Le3/b;->c(ZLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final b(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 5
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
    const v0, 0x6c6a2a1a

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
    const/16 v4, 0x12

    .line 58
    if-ne v3, v4, :cond_7

    .line 60
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->n()Z

    .line 63
    move-result v3

    .line 64
    if-nez v3, :cond_6

    .line 66
    goto :goto_4

    .line 67
    :cond_6
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->E()V

    .line 70
    goto :goto_5

    .line 71
    :cond_7
    :goto_4
    if-eqz v1, :cond_8

    .line 73
    const/4 p0, 0x1

    .line 74
    :cond_8
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 77
    move-result v1

    .line 78
    if-eqz v1, :cond_9

    .line 80
    const/4 v1, -0x1

    .line 81
    const-string v3, "androidx.navigation.compose.internal.PredictiveBackHandler (NavComposeUtils.android.kt:30)"

    .line 83
    invoke-static {v0, v2, v1, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 86
    :cond_9
    and-int/lit8 v0, v2, 0x7e

    .line 88
    const/4 v1, 0x0

    .line 89
    invoke-static {p0, p1, p2, v0, v1}, Landroidx/activity/compose/i0;->g(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 92
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 95
    move-result v0

    .line 96
    if-eqz v0, :cond_a

    .line 98
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 101
    :cond_a
    :goto_5
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 104
    move-result-object p2

    .line 105
    if-eqz p2, :cond_b

    .line 107
    new-instance v0, Le3/a;

    .line 109
    invoke-direct {v0, p0, p1, p3, p4}, Le3/a;-><init>(ZLkotlin/jvm/functions/Function2;II)V

    .line 112
    check-cast p2, Landroidx/compose/runtime/m6;

    .line 114
    invoke-virtual {p2, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 117
    :cond_b
    return-void
.end method

.method private static final c(ZLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    or-int/lit8 p2, p2, 0x1

    .line 3
    invoke-static {p2}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result p2

    .line 7
    invoke-static {p0, p1, p4, p2, p3}, Le3/b;->b(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method public static final d()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
