.class public final Landroidx/compose/material3/ye$a;
.super Ljava/lang/Object;
.source "AppBar.kt"

# interfaces
.implements Landroidx/compose/ui/input/nestedscroll/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/ye;-><init>(Landroidx/compose/material3/u2;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;Lkotlin/jvm/functions/Function0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/ExitAlwaysScrollBehavior$nestedScrollConnection$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,3517:1\n69#2:3518\n69#2:3521\n70#3:3519\n70#3:3522\n22#4:3520\n22#4:3523\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/ExitAlwaysScrollBehavior$nestedScrollConnection$1\n*L\n2380#1:3518\n2381#1:3521\n2380#1:3519\n2381#1:3522\n2380#1:3520\n2381#1:3523\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\'\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J \u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\tH\u0096@\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "androidx/compose/material3/ye$a",
        "Landroidx/compose/ui/input/nestedscroll/a;",
        "Lo0/g;",
        "consumed",
        "available",
        "Landroidx/compose/ui/input/nestedscroll/g;",
        "source",
        "L2",
        "(JJI)J",
        "Landroidx/compose/ui/unit/d0;",
        "M0",
        "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "material3"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/ExitAlwaysScrollBehavior$nestedScrollConnection$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,3517:1\n69#2:3518\n69#2:3521\n70#3:3519\n70#3:3522\n22#4:3520\n22#4:3523\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/ExitAlwaysScrollBehavior$nestedScrollConnection$1\n*L\n2380#1:3518\n2381#1:3521\n2380#1:3519\n2381#1:3522\n2380#1:3520\n2381#1:3523\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/material3/ye;


# direct methods
.method constructor <init>(Landroidx/compose/material3/ye;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/ye$a;->a:Landroidx/compose/material3/ye;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public L2(JJI)J
    .locals 2

    .prologue
    .line 1
    iget-object p3, p0, Landroidx/compose/material3/ye$a;->a:Landroidx/compose/material3/ye;

    .line 3
    invoke-virtual {p3}, Landroidx/compose/material3/ye;->g()Lkotlin/jvm/functions/Function0;

    .line 6
    move-result-object p3

    .line 7
    invoke-interface {p3}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 10
    move-result-object p3

    .line 11
    check-cast p3, Ljava/lang/Boolean;

    .line 13
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 16
    move-result p3

    .line 17
    if-nez p3, :cond_0

    .line 19
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 21
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    invoke-static {}, Lo0/g;->c()J

    .line 27
    move-result-wide p1

    .line 28
    return-wide p1

    .line 29
    :cond_0
    iget-object p3, p0, Landroidx/compose/material3/ye$a;->a:Landroidx/compose/material3/ye;

    .line 31
    invoke-virtual {p3}, Landroidx/compose/material3/ye;->getState()Landroidx/compose/material3/u2;

    .line 34
    move-result-object p3

    .line 35
    invoke-interface {p3}, Landroidx/compose/material3/u2;->e()F

    .line 38
    move-result p4

    .line 39
    const-wide v0, 0xffffffffL

    .line 44
    and-long/2addr p1, v0

    .line 45
    long-to-int p1, p1

    .line 46
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 49
    move-result p2

    .line 50
    add-float/2addr p2, p4

    .line 51
    invoke-interface {p3, p2}, Landroidx/compose/material3/u2;->f(F)V

    .line 54
    iget-object p2, p0, Landroidx/compose/material3/ye$a;->a:Landroidx/compose/material3/ye;

    .line 56
    invoke-virtual {p2}, Landroidx/compose/material3/ye;->getState()Landroidx/compose/material3/u2;

    .line 59
    move-result-object p2

    .line 60
    iget-object p3, p0, Landroidx/compose/material3/ye$a;->a:Landroidx/compose/material3/ye;

    .line 62
    invoke-virtual {p3}, Landroidx/compose/material3/ye;->getState()Landroidx/compose/material3/u2;

    .line 65
    move-result-object p3

    .line 66
    invoke-interface {p3}, Landroidx/compose/material3/u2;->d()F

    .line 69
    move-result p3

    .line 70
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 73
    move-result p1

    .line 74
    add-float/2addr p1, p3

    .line 75
    invoke-interface {p2, p1}, Landroidx/compose/material3/u2;->c(F)V

    .line 78
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 80
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    invoke-static {}, Lo0/g;->c()J

    .line 86
    move-result-wide p1

    .line 87
    return-wide p1
.end method

.method public M0(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/ui/unit/d0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p5, Landroidx/compose/material3/ye$a$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p5

    .line 6
    check-cast v0, Landroidx/compose/material3/ye$a$a;

    .line 8
    iget v1, v0, Landroidx/compose/material3/ye$a$a;->d:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/material3/ye$a$a;->d:I

    .line 19
    :goto_0
    move-object v6, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, Landroidx/compose/material3/ye$a$a;

    .line 23
    invoke-direct {v0, p0, p5}, Landroidx/compose/material3/ye$a$a;-><init>(Landroidx/compose/material3/ye$a;Lkotlin/coroutines/Continuation;)V

    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p5, v6, Landroidx/compose/material3/ye$a$a;->b:Ljava/lang/Object;

    .line 29
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 31
    iget v1, v6, Landroidx/compose/material3/ye$a$a;->d:I

    .line 33
    const/4 v7, 0x2

    .line 34
    const/4 v2, 0x1

    .line 35
    if-eqz v1, :cond_3

    .line 37
    if-eq v1, v2, :cond_2

    .line 39
    if-ne v1, v7, :cond_1

    .line 41
    iget-wide p1, v6, Landroidx/compose/material3/ye$a$a;->a:J

    .line 43
    invoke-static {p5}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 46
    move-object v1, p0

    .line 47
    goto/16 :goto_5

    .line 49
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 51
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 53
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 56
    throw p1

    .line 57
    :cond_2
    iget-wide p3, v6, Landroidx/compose/material3/ye$a$a;->a:J

    .line 59
    invoke-static {p5}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 62
    move-object v1, p0

    .line 63
    goto :goto_3

    .line 64
    :cond_3
    invoke-static {p5}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 67
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/d0;->n(J)F

    .line 70
    move-result p5

    .line 71
    const/4 v1, 0x0

    .line 72
    cmpl-float p5, p5, v1

    .line 74
    if-lez p5, :cond_5

    .line 76
    iget-object p5, p0, Landroidx/compose/material3/ye$a;->a:Landroidx/compose/material3/ye;

    .line 78
    invoke-virtual {p5}, Landroidx/compose/material3/ye;->getState()Landroidx/compose/material3/u2;

    .line 81
    move-result-object p5

    .line 82
    invoke-interface {p5}, Landroidx/compose/material3/u2;->d()F

    .line 85
    move-result p5

    .line 86
    cmpg-float p5, p5, v1

    .line 88
    if-nez p5, :cond_4

    .line 90
    goto :goto_2

    .line 91
    :cond_4
    iget-object p5, p0, Landroidx/compose/material3/ye$a;->a:Landroidx/compose/material3/ye;

    .line 93
    invoke-virtual {p5}, Landroidx/compose/material3/ye;->getState()Landroidx/compose/material3/u2;

    .line 96
    move-result-object p5

    .line 97
    invoke-interface {p5}, Landroidx/compose/material3/u2;->d()F

    .line 100
    move-result p5

    .line 101
    iget-object v3, p0, Landroidx/compose/material3/ye$a;->a:Landroidx/compose/material3/ye;

    .line 103
    invoke-virtual {v3}, Landroidx/compose/material3/ye;->getState()Landroidx/compose/material3/u2;

    .line 106
    move-result-object v3

    .line 107
    invoke-interface {v3}, Landroidx/compose/material3/u2;->b()F

    .line 110
    move-result v3

    .line 111
    cmpg-float p5, p5, v3

    .line 113
    if-nez p5, :cond_5

    .line 115
    :goto_2
    iget-object p5, p0, Landroidx/compose/material3/ye$a;->a:Landroidx/compose/material3/ye;

    .line 117
    invoke-virtual {p5}, Landroidx/compose/material3/ye;->getState()Landroidx/compose/material3/u2;

    .line 120
    move-result-object p5

    .line 121
    invoke-interface {p5, v1}, Landroidx/compose/material3/u2;->f(F)V

    .line 124
    :cond_5
    iput-wide p3, v6, Landroidx/compose/material3/ye$a$a;->a:J

    .line 126
    iput v2, v6, Landroidx/compose/material3/ye$a$a;->d:I

    .line 128
    move-object v1, p0

    .line 129
    move-wide v2, p1

    .line 130
    move-wide v4, p3

    .line 131
    invoke-static/range {v1 .. v6}, Landroidx/compose/ui/input/nestedscroll/a;->A6(Landroidx/compose/ui/input/nestedscroll/a;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 134
    move-result-object p5

    .line 135
    if-ne p5, v0, :cond_6

    .line 137
    goto :goto_4

    .line 138
    :cond_6
    move-wide p3, v4

    .line 139
    :goto_3
    check-cast p5, Landroidx/compose/ui/unit/d0;

    .line 141
    invoke-virtual {p5}, Landroidx/compose/ui/unit/d0;->v()J

    .line 144
    move-result-wide p1

    .line 145
    iget-object p5, v1, Landroidx/compose/material3/ye$a;->a:Landroidx/compose/material3/ye;

    .line 147
    invoke-virtual {p5}, Landroidx/compose/material3/ye;->getState()Landroidx/compose/material3/u2;

    .line 150
    move-result-object p5

    .line 151
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/d0;->n(J)F

    .line 154
    move-result p3

    .line 155
    iget-object p4, v1, Landroidx/compose/material3/ye$a;->a:Landroidx/compose/material3/ye;

    .line 157
    invoke-virtual {p4}, Landroidx/compose/material3/ye;->d()Landroidx/compose/animation/core/g0;

    .line 160
    move-result-object p4

    .line 161
    iget-object v2, v1, Landroidx/compose/material3/ye$a;->a:Landroidx/compose/material3/ye;

    .line 163
    invoke-virtual {v2}, Landroidx/compose/material3/ye;->c()Landroidx/compose/animation/core/n;

    .line 166
    move-result-object v2

    .line 167
    iput-wide p1, v6, Landroidx/compose/material3/ye$a$a;->a:J

    .line 169
    iput v7, v6, Landroidx/compose/material3/ye$a$a;->d:I

    .line 171
    invoke-static {p5, p3, p4, v2, v6}, Landroidx/compose/material3/p1;->T0(Landroidx/compose/material3/u2;FLandroidx/compose/animation/core/g0;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 174
    move-result-object p5

    .line 175
    if-ne p5, v0, :cond_7

    .line 177
    :goto_4
    return-object v0

    .line 178
    :cond_7
    :goto_5
    check-cast p5, Landroidx/compose/ui/unit/d0;

    .line 180
    invoke-virtual {p5}, Landroidx/compose/ui/unit/d0;->v()J

    .line 183
    move-result-wide p3

    .line 184
    invoke-static {p1, p2, p3, p4}, Landroidx/compose/ui/unit/d0;->q(JJ)J

    .line 187
    move-result-wide p1

    .line 188
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/d0;->b(J)Landroidx/compose/ui/unit/d0;

    .line 191
    move-result-object p1

    .line 192
    return-object p1
.end method
