.class final Landroidx/compose/ui/node/b1$b;
.super Lkotlin/jvm/internal/Lambda;
.source "MeasurePassDelegate.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/node/b1;-><init>(Landroidx/compose/ui/node/q0;)V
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
    value = "SMAP\nMeasurePassDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeasurePassDelegate.kt\nandroidx/compose/ui/node/MeasurePassDelegate$layoutChildrenBlock$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,942:1\n35#2,5:943\n35#2,5:948\n*S KotlinDebug\n*F\n+ 1 MeasurePassDelegate.kt\nandroidx/compose/ui/node/MeasurePassDelegate$layoutChildrenBlock$1\n*L\n181#1:943,5\n186#1:948,5\n*E\n"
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
        "SMAP\nMeasurePassDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeasurePassDelegate.kt\nandroidx/compose/ui/node/MeasurePassDelegate$layoutChildrenBlock$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,942:1\n35#2,5:943\n35#2,5:948\n*S KotlinDebug\n*F\n+ 1 MeasurePassDelegate.kt\nandroidx/compose/ui/node/MeasurePassDelegate$layoutChildrenBlock$1\n*L\n181#1:943,5\n186#1:948,5\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/ui/node/b1;


# direct methods
.method constructor <init>(Landroidx/compose/ui/node/b1;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/node/b1$b;->b:Landroidx/compose/ui/node/b1;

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
    iget-object v0, p0, Landroidx/compose/ui/node/b1$b;->b:Landroidx/compose/ui/node/b1;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/node/b1;->N1(Landroidx/compose/ui/node/b1;)V

    .line 6
    iget-object v0, p0, Landroidx/compose/ui/node/b1$b;->b:Landroidx/compose/ui/node/b1;

    .line 8
    sget-object v1, Landroidx/compose/ui/node/b1$b$a;->b:Landroidx/compose/ui/node/b1$b$a;

    .line 10
    invoke-virtual {v0, v1}, Landroidx/compose/ui/node/b1;->b1(Lkotlin/jvm/functions/Function1;)V

    .line 13
    iget-object v0, p0, Landroidx/compose/ui/node/b1$b;->b:Landroidx/compose/ui/node/b1;

    .line 15
    invoke-virtual {v0}, Landroidx/compose/ui/node/b1;->P0()Landroidx/compose/ui/node/m1;

    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroidx/compose/ui/node/u0;->n3()Z

    .line 22
    move-result v0

    .line 23
    const/4 v1, 0x0

    .line 24
    if-eqz v0, :cond_0

    .line 26
    iget-object v0, p0, Landroidx/compose/ui/node/b1$b;->b:Landroidx/compose/ui/node/b1;

    .line 28
    invoke-virtual {v0}, Landroidx/compose/ui/node/b1;->C5()Landroidx/compose/ui/node/l0;

    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->W()Ljava/util/List;

    .line 35
    move-result-object v0

    .line 36
    move-object v2, v0

    .line 37
    check-cast v2, Ljava/util/Collection;

    .line 39
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 42
    move-result v2

    .line 43
    move v3, v1

    .line 44
    :goto_0
    if-ge v3, v2, :cond_0

    .line 46
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 49
    move-result-object v4

    .line 50
    check-cast v4, Landroidx/compose/ui/node/l0;

    .line 52
    invoke-virtual {v4}, Landroidx/compose/ui/node/l0;->H0()Landroidx/compose/ui/node/m1;

    .line 55
    move-result-object v4

    .line 56
    const/4 v5, 0x1

    .line 57
    invoke-virtual {v4, v5}, Landroidx/compose/ui/node/u0;->L3(Z)V

    .line 60
    add-int/lit8 v3, v3, 0x1

    .line 62
    goto :goto_0

    .line 63
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/node/b1$b;->b:Landroidx/compose/ui/node/b1;

    .line 65
    invoke-virtual {v0}, Landroidx/compose/ui/node/b1;->P0()Landroidx/compose/ui/node/m1;

    .line 68
    move-result-object v0

    .line 69
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->z2()Landroidx/compose/ui/layout/g1;

    .line 72
    move-result-object v0

    .line 73
    invoke-interface {v0}, Landroidx/compose/ui/layout/g1;->y()V

    .line 76
    iget-object v0, p0, Landroidx/compose/ui/node/b1$b;->b:Landroidx/compose/ui/node/b1;

    .line 78
    invoke-virtual {v0}, Landroidx/compose/ui/node/b1;->P0()Landroidx/compose/ui/node/m1;

    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {v0}, Landroidx/compose/ui/node/u0;->n3()Z

    .line 85
    move-result v0

    .line 86
    if-eqz v0, :cond_1

    .line 88
    iget-object v0, p0, Landroidx/compose/ui/node/b1$b;->b:Landroidx/compose/ui/node/b1;

    .line 90
    invoke-virtual {v0}, Landroidx/compose/ui/node/b1;->C5()Landroidx/compose/ui/node/l0;

    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->W()Ljava/util/List;

    .line 97
    move-result-object v0

    .line 98
    move-object v2, v0

    .line 99
    check-cast v2, Ljava/util/Collection;

    .line 101
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 104
    move-result v2

    .line 105
    move v3, v1

    .line 106
    :goto_1
    if-ge v3, v2, :cond_1

    .line 108
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 111
    move-result-object v4

    .line 112
    check-cast v4, Landroidx/compose/ui/node/l0;

    .line 114
    invoke-virtual {v4}, Landroidx/compose/ui/node/l0;->H0()Landroidx/compose/ui/node/m1;

    .line 117
    move-result-object v4

    .line 118
    invoke-virtual {v4, v1}, Landroidx/compose/ui/node/u0;->L3(Z)V

    .line 121
    add-int/lit8 v3, v3, 0x1

    .line 123
    goto :goto_1

    .line 124
    :cond_1
    iget-object v0, p0, Landroidx/compose/ui/node/b1$b;->b:Landroidx/compose/ui/node/b1;

    .line 126
    invoke-static {v0}, Landroidx/compose/ui/node/b1;->L1(Landroidx/compose/ui/node/b1;)V

    .line 129
    iget-object v0, p0, Landroidx/compose/ui/node/b1$b;->b:Landroidx/compose/ui/node/b1;

    .line 131
    sget-object v1, Landroidx/compose/ui/node/b1$b$b;->b:Landroidx/compose/ui/node/b1$b$b;

    .line 133
    invoke-virtual {v0, v1}, Landroidx/compose/ui/node/b1;->b1(Lkotlin/jvm/functions/Function1;)V

    .line 136
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/b1$b;->d()V

    .line 4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object v0
.end method
