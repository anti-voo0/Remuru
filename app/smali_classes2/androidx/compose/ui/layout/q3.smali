.class public final Landroidx/compose/ui/layout/q3;
.super Ljava/lang/Object;
.source "TestModifierUpdater.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTestModifierUpdater.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TestModifierUpdater.kt\nandroidx/compose/ui/layout/TestModifierUpdaterKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,63:1\n1047#2,6:64\n293#3,11:70\n*S KotlinDebug\n*F\n+ 1 TestModifierUpdater.kt\nandroidx/compose/ui/layout/TestModifierUpdaterKt\n*L\n51#1:64,6\n54#1:70,11\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0004\u001a#\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/layout/p3;",
        "",
        "onAttached",
        "a",
        "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V",
        "ui"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTestModifierUpdater.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TestModifierUpdater.kt\nandroidx/compose/ui/layout/TestModifierUpdaterKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,63:1\n1047#2,6:64\n293#3,11:70\n*S KotlinDebug\n*F\n+ 1 TestModifierUpdater.kt\nandroidx/compose/ui/layout/TestModifierUpdaterKt\n*L\n51#1:64,6\n54#1:70,11\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V
    .locals 5
    .param p0    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x8ad
        key = -0x63b8f634
        startOffset = 0x684
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/layout/p3;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "I)V"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->ERROR:Lkotlin/DeprecationLevel;
        message = "It is a test API, do not use it in the real applications"
    .end annotation

    .prologue
    .line 1
    const v0, -0x63b8f634

    .line 4
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p1

    .line 8
    and-int/lit8 v1, p2, 0x6

    .line 10
    const/4 v2, 0x2

    .line 11
    if-nez v1, :cond_1

    .line 13
    invoke-interface {p1, p0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 19
    const/4 v1, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v1, v2

    .line 22
    :goto_0
    or-int/2addr v1, p2

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move v1, p2

    .line 25
    :goto_1
    and-int/lit8 v3, v1, 0x3

    .line 27
    const/4 v4, 0x0

    .line 28
    if-eq v3, v2, :cond_2

    .line 30
    const/4 v2, 0x1

    .line 31
    goto :goto_2

    .line 32
    :cond_2
    move v2, v4

    .line 33
    :goto_2
    and-int/lit8 v3, v1, 0x1

    .line 35
    invoke-interface {p1, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_7

    .line 41
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_3

    .line 47
    const/4 v2, -0x1

    .line 48
    const-string v3, "androidx.compose.ui.layout.TestModifierUpdaterLayout (TestModifierUpdater.kt:48)"

    .line 50
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 53
    :cond_3
    invoke-static {p1, v4}, Landroidx/compose/runtime/a0;->l(Landroidx/compose/runtime/h0;I)J

    .line 56
    move-result-wide v0

    .line 57
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 60
    move-result v0

    .line 61
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 64
    move-result-object v1

    .line 65
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 67
    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 70
    move-result-object v2

    .line 71
    if-ne v1, v2, :cond_4

    .line 73
    sget-object v1, Landroidx/compose/ui/layout/q3$c;->a:Landroidx/compose/ui/layout/q3$c;

    .line 75
    invoke-interface {p1, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 78
    :cond_4
    check-cast v1, Landroidx/compose/ui/layout/f1;

    .line 80
    sget-object v2, Landroidx/compose/ui/node/l0;->w2:Landroidx/compose/ui/node/l0$d;

    .line 82
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    invoke-static {}, Landroidx/compose/ui/node/l0;->v()Lkotlin/jvm/functions/Function0;

    .line 88
    move-result-object v2

    .line 89
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 92
    move-result-object v3

    .line 93
    if-eqz v3, :cond_6

    .line 95
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->e0()V

    .line 98
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 101
    move-result v3

    .line 102
    if-eqz v3, :cond_5

    .line 104
    invoke-interface {p1, v2}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 107
    goto :goto_3

    .line 108
    :cond_5
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->v()V

    .line 111
    :goto_3
    sget-object v2, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 113
    invoke-virtual {v2}, Landroidx/compose/ui/node/g$a;->f()Lkotlin/jvm/functions/Function2;

    .line 116
    move-result-object v3

    .line 117
    invoke-static {p1, v1, v3}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 120
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 123
    move-result-object v0

    .line 124
    invoke-virtual {v2}, Landroidx/compose/ui/node/g$a;->c()Lkotlin/jvm/functions/Function2;

    .line 127
    move-result-object v1

    .line 128
    invoke-static {p1, v0, v1}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 131
    new-instance v0, Landroidx/compose/ui/layout/q3$a;

    .line 133
    invoke-direct {v0, p0}, Landroidx/compose/ui/layout/q3$a;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 136
    invoke-static {p1, v0}, Landroidx/compose/runtime/q9;->j(Landroidx/compose/runtime/h0;Lkotlin/jvm/functions/Function1;)V

    .line 139
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->y()V

    .line 142
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 145
    move-result v0

    .line 146
    if-eqz v0, :cond_8

    .line 148
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 151
    goto :goto_4

    .line 152
    :cond_6
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 155
    const/4 p0, 0x0

    .line 156
    throw p0

    .line 157
    :cond_7
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 160
    :cond_8
    :goto_4
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 163
    move-result-object p1

    .line 164
    if-eqz p1, :cond_9

    .line 166
    new-instance v0, Landroidx/compose/ui/layout/q3$b;

    .line 168
    invoke-direct {v0, p0, p2}, Landroidx/compose/ui/layout/q3$b;-><init>(Lkotlin/jvm/functions/Function1;I)V

    .line 171
    check-cast p1, Landroidx/compose/runtime/m6;

    .line 173
    invoke-virtual {p1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 176
    :cond_9
    return-void
.end method
