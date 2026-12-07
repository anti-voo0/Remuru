.class final Landroidx/compose/ui/node/x0$c;
.super Lkotlin/jvm/internal/Lambda;
.source "LookaheadPassDelegate.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/node/x0;-><init>(Landroidx/compose/ui/node/q0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function0<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLookaheadPassDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LookaheadPassDelegate.kt\nandroidx/compose/ui/node/LookaheadPassDelegate$layoutChildrenBlock$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,874:1\n35#2,5:875\n35#2,5:880\n*S KotlinDebug\n*F\n+ 1 LookaheadPassDelegate.kt\nandroidx/compose/ui/node/LookaheadPassDelegate$layoutChildrenBlock$1\n*L\n220#1:875,5\n226#1:880,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "",
        "d",
        "()V"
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
        "SMAP\nLookaheadPassDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LookaheadPassDelegate.kt\nandroidx/compose/ui/node/LookaheadPassDelegate$layoutChildrenBlock$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,874:1\n35#2,5:875\n35#2,5:880\n*S KotlinDebug\n*F\n+ 1 LookaheadPassDelegate.kt\nandroidx/compose/ui/node/LookaheadPassDelegate$layoutChildrenBlock$1\n*L\n220#1:875,5\n226#1:880,5\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/ui/node/x0;


# direct methods
.method constructor <init>(Landroidx/compose/ui/node/x0;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/node/x0$c;->b:Landroidx/compose/ui/node/x0;

    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    return-void
.end method


# virtual methods
.method public final d()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0$c;->b:Landroidx/compose/ui/node/x0;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/node/x0;->N1(Landroidx/compose/ui/node/x0;)V

    .line 6
    iget-object v0, p0, Landroidx/compose/ui/node/x0$c;->b:Landroidx/compose/ui/node/x0;

    .line 8
    sget-object v1, Landroidx/compose/ui/node/x0$c$a;->b:Landroidx/compose/ui/node/x0$c$a;

    .line 10
    invoke-virtual {v0, v1}, Landroidx/compose/ui/node/x0;->b1(Lkotlin/jvm/functions/Function1;)V

    .line 13
    iget-object v0, p0, Landroidx/compose/ui/node/x0$c;->b:Landroidx/compose/ui/node/x0;

    .line 15
    invoke-virtual {v0}, Landroidx/compose/ui/node/x0;->P0()Landroidx/compose/ui/node/m1;

    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 22
    move-result-object v0

    .line 23
    const/4 v1, 0x0

    .line 24
    if-eqz v0, :cond_1

    .line 26
    invoke-virtual {v0}, Landroidx/compose/ui/node/u0;->n3()Z

    .line 29
    move-result v0

    .line 30
    iget-object v2, p0, Landroidx/compose/ui/node/x0$c;->b:Landroidx/compose/ui/node/x0;

    .line 32
    invoke-static {v2}, Landroidx/compose/ui/node/x0;->R1(Landroidx/compose/ui/node/x0;)Landroidx/compose/ui/node/l0;

    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {v2}, Landroidx/compose/ui/node/l0;->W()Ljava/util/List;

    .line 39
    move-result-object v2

    .line 40
    move-object v3, v2

    .line 41
    check-cast v3, Ljava/util/Collection;

    .line 43
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 46
    move-result v3

    .line 47
    move v4, v1

    .line 48
    :goto_0
    if-ge v4, v3, :cond_1

    .line 50
    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 53
    move-result-object v5

    .line 54
    check-cast v5, Landroidx/compose/ui/node/l0;

    .line 56
    invoke-virtual {v5}, Landroidx/compose/ui/node/l0;->H0()Landroidx/compose/ui/node/m1;

    .line 59
    move-result-object v5

    .line 60
    invoke-virtual {v5}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 63
    move-result-object v5

    .line 64
    if-eqz v5, :cond_0

    .line 66
    invoke-virtual {v5, v0}, Landroidx/compose/ui/node/u0;->L3(Z)V

    .line 69
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 71
    goto :goto_0

    .line 72
    :cond_1
    iget-object v0, p0, Landroidx/compose/ui/node/x0$c;->b:Landroidx/compose/ui/node/x0;

    .line 74
    invoke-virtual {v0}, Landroidx/compose/ui/node/x0;->P0()Landroidx/compose/ui/node/m1;

    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 81
    move-result-object v0

    .line 82
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 85
    invoke-virtual {v0}, Landroidx/compose/ui/node/v0;->z2()Landroidx/compose/ui/layout/g1;

    .line 88
    move-result-object v0

    .line 89
    invoke-interface {v0}, Landroidx/compose/ui/layout/g1;->y()V

    .line 92
    iget-object v0, p0, Landroidx/compose/ui/node/x0$c;->b:Landroidx/compose/ui/node/x0;

    .line 94
    invoke-virtual {v0}, Landroidx/compose/ui/node/x0;->P0()Landroidx/compose/ui/node/m1;

    .line 97
    move-result-object v0

    .line 98
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 101
    move-result-object v0

    .line 102
    if-eqz v0, :cond_3

    .line 104
    iget-object v0, p0, Landroidx/compose/ui/node/x0$c;->b:Landroidx/compose/ui/node/x0;

    .line 106
    invoke-static {v0}, Landroidx/compose/ui/node/x0;->R1(Landroidx/compose/ui/node/x0;)Landroidx/compose/ui/node/l0;

    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->W()Ljava/util/List;

    .line 113
    move-result-object v0

    .line 114
    move-object v2, v0

    .line 115
    check-cast v2, Ljava/util/Collection;

    .line 117
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 120
    move-result v2

    .line 121
    move v3, v1

    .line 122
    :goto_1
    if-ge v3, v2, :cond_3

    .line 124
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 127
    move-result-object v4

    .line 128
    check-cast v4, Landroidx/compose/ui/node/l0;

    .line 130
    invoke-virtual {v4}, Landroidx/compose/ui/node/l0;->H0()Landroidx/compose/ui/node/m1;

    .line 133
    move-result-object v4

    .line 134
    invoke-virtual {v4}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 137
    move-result-object v4

    .line 138
    if-eqz v4, :cond_2

    .line 140
    invoke-virtual {v4, v1}, Landroidx/compose/ui/node/u0;->L3(Z)V

    .line 143
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 145
    goto :goto_1

    .line 146
    :cond_3
    iget-object v0, p0, Landroidx/compose/ui/node/x0$c;->b:Landroidx/compose/ui/node/x0;

    .line 148
    invoke-static {v0}, Landroidx/compose/ui/node/x0;->L1(Landroidx/compose/ui/node/x0;)V

    .line 151
    iget-object v0, p0, Landroidx/compose/ui/node/x0$c;->b:Landroidx/compose/ui/node/x0;

    .line 153
    sget-object v1, Landroidx/compose/ui/node/x0$c$b;->b:Landroidx/compose/ui/node/x0$c$b;

    .line 155
    invoke-virtual {v0, v1}, Landroidx/compose/ui/node/x0;->b1(Lkotlin/jvm/functions/Function1;)V

    .line 158
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/x0$c;->d()V

    .line 4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object v0
.end method
