.class final Landroidx/compose/animation/c2$f;
.super Lkotlin/jvm/internal/Lambda;
.source "SharedTransitionScope.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/animation/c2;->l0(Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;Landroidx/compose/animation/q;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Landroidx/compose/animation/y;Landroidx/compose/animation/b2$c;Landroidx/compose/animation/b2$b;ZFLandroidx/compose/animation/b2$a;)Landroidx/compose/ui/g0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function3<",
        "Landroidx/compose/ui/g0;",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Landroidx/compose/ui/g0;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSharedTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeImpl$sharedBounds$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1622:1\n1047#2,6:1623\n1047#2,6:1629\n*S KotlinDebug\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeImpl$sharedBounds$2\n*L\n1097#1:1623,6\n1102#1:1629,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "d",
        "(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSharedTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeImpl$sharedBounds$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1622:1\n1047#2,6:1623\n1047#2,6:1629\n*S KotlinDebug\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeImpl$sharedBounds$2\n*L\n1097#1:1623,6\n1102#1:1629,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/animation/q;

.field final synthetic c:Landroidx/compose/animation/n0;

.field final synthetic d:Landroidx/compose/animation/p0;

.field final synthetic e:Landroidx/compose/animation/b2$e;

.field final synthetic f:Landroidx/compose/animation/b2$c;


# direct methods
.method constructor <init>(Landroidx/compose/animation/q;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Landroidx/compose/animation/b2$e;Landroidx/compose/animation/b2$c;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/c2$f;->b:Landroidx/compose/animation/q;

    .line 3
    iput-object p2, p0, Landroidx/compose/animation/c2$f;->c:Landroidx/compose/animation/n0;

    .line 5
    iput-object p3, p0, Landroidx/compose/animation/c2$f;->d:Landroidx/compose/animation/p0;

    .line 7
    iput-object p4, p0, Landroidx/compose/animation/c2$f;->e:Landroidx/compose/animation/b2$e;

    .line 9
    iput-object p5, p0, Landroidx/compose/animation/c2$f;->f:Landroidx/compose/animation/b2$c;

    .line 11
    const/4 p1, 0x3

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 15
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;
    .locals 9
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0xf040
        key = -0xdee8125
        startOffset = 0xea28
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    const p1, -0xdee8125

    .line 4
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    const/4 v0, -0x1

    .line 14
    const-string v1, "androidx.compose.animation.SharedTransitionScopeImpl.sharedBounds.<anonymous> (SharedTransitionScope.kt:1087)"

    .line 16
    invoke-static {p1, p3, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 19
    :cond_0
    iget-object p1, p0, Landroidx/compose/animation/c2$f;->b:Landroidx/compose/animation/q;

    .line 21
    invoke-interface {p1}, Landroidx/compose/animation/q;->b()Landroidx/compose/animation/core/n3;

    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, Landroidx/compose/animation/c2$f;->c:Landroidx/compose/animation/n0;

    .line 27
    iget-object v2, p0, Landroidx/compose/animation/c2$f;->d:Landroidx/compose/animation/p0;

    .line 29
    iget-object p1, p0, Landroidx/compose/animation/c2$f;->e:Landroidx/compose/animation/b2$e;

    .line 31
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 34
    move-result p1

    .line 35
    iget-object p3, p0, Landroidx/compose/animation/c2$f;->e:Landroidx/compose/animation/b2$e;

    .line 37
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 40
    move-result-object v3

    .line 41
    if-nez p1, :cond_1

    .line 43
    sget-object p1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 45
    invoke-virtual {p1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 48
    move-result-object p1

    .line 49
    if-ne v3, p1, :cond_2

    .line 51
    :cond_1
    new-instance v3, Landroidx/compose/animation/c2$f$a;

    .line 53
    invoke-direct {v3, p3}, Landroidx/compose/animation/c2$f$a;-><init>(Landroidx/compose/animation/b2$e;)V

    .line 56
    invoke-interface {p2, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 59
    :cond_2
    move-object v4, v3

    .line 60
    check-cast v4, Lkotlin/jvm/functions/Function0;

    .line 62
    new-instance p1, Ljava/lang/StringBuilder;

    .line 64
    const-string p3, "enter/exit for "

    .line 66
    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 69
    iget-object p3, p0, Landroidx/compose/animation/c2$f;->e:Landroidx/compose/animation/b2$e;

    .line 71
    invoke-virtual {p3}, Landroidx/compose/animation/b2$e;->d()Ljava/lang/Object;

    .line 74
    move-result-object p3

    .line 75
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 78
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    move-result-object v5

    .line 82
    const/4 v8, 0x4

    .line 83
    const/4 v3, 0x0

    .line 84
    const/4 v7, 0x0

    .line 85
    move-object v6, p2

    .line 86
    invoke-static/range {v0 .. v8}, Landroidx/compose/animation/l0;->h(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;ZLkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/ui/g0;

    .line 89
    move-result-object p1

    .line 90
    iget-object p2, p0, Landroidx/compose/animation/c2$f;->f:Landroidx/compose/animation/b2$c;

    .line 92
    instance-of p2, p2, Landroidx/compose/animation/q1;

    .line 94
    if-eqz p2, :cond_5

    .line 96
    const p2, -0x3df9fa73

    .line 99
    invoke-interface {v6, p2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 102
    sget-object p2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 104
    iget-object p3, p0, Landroidx/compose/animation/c2$f;->f:Landroidx/compose/animation/b2$c;

    .line 106
    check-cast p3, Landroidx/compose/animation/q1;

    .line 108
    iget-object v0, p0, Landroidx/compose/animation/c2$f;->e:Landroidx/compose/animation/b2$e;

    .line 110
    invoke-interface {v6, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 113
    move-result v0

    .line 114
    iget-object v1, p0, Landroidx/compose/animation/c2$f;->e:Landroidx/compose/animation/b2$e;

    .line 116
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 119
    move-result-object v2

    .line 120
    if-nez v0, :cond_3

    .line 122
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 124
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 127
    move-result-object v0

    .line 128
    if-ne v2, v0, :cond_4

    .line 130
    :cond_3
    new-instance v2, Landroidx/compose/animation/c2$f$b;

    .line 132
    invoke-direct {v2, v1}, Landroidx/compose/animation/c2$f$b;-><init>(Landroidx/compose/animation/b2$e;)V

    .line 135
    invoke-interface {v6, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 138
    :cond_4
    check-cast v2, Lkotlin/jvm/functions/Function0;

    .line 140
    invoke-static {p2, p3, v2}, Landroidx/compose/animation/p2;->b(Landroidx/compose/ui/g0;Landroidx/compose/animation/q1;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;

    .line 143
    move-result-object p2

    .line 144
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->J()V

    .line 147
    goto :goto_0

    .line 148
    :cond_5
    const p2, -0x3df08f79

    .line 151
    invoke-interface {v6, p2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 154
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->J()V

    .line 157
    sget-object p2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 159
    :goto_0
    invoke-interface {p1, p2}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 162
    move-result-object p1

    .line 163
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 166
    move-result p2

    .line 167
    if-eqz p2, :cond_6

    .line 169
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 172
    :cond_6
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->J()V

    .line 175
    return-object p1
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/g0;

    .line 3
    check-cast p2, Landroidx/compose/runtime/h0;

    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    move-result p3

    .line 11
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/animation/c2$f;->d(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
