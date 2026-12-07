.class final Landroidx/compose/animation/w1$a;
.super Lkotlin/jvm/internal/Lambda;
.source "SharedElement.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/animation/w1;-><init>(Ljava/lang/Object;Landroidx/compose/animation/c2;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function0<",
        "Lo0/g;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSharedElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedElement.kt\nandroidx/compose/animation/SharedElement$momentumAnimationOffset$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,203:1\n118#2:204\n35#2,5:205\n119#2:210\n*S KotlinDebug\n*F\n+ 1 SharedElement.kt\nandroidx/compose/animation/SharedElement$momentumAnimationOffset$1\n*L\n106#1:204\n106#1:205,5\n106#1:210\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lo0/g;",
        "d",
        "()J"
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
        "SMAP\nSharedElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedElement.kt\nandroidx/compose/animation/SharedElement$momentumAnimationOffset$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,203:1\n118#2:204\n35#2,5:205\n119#2:210\n*S KotlinDebug\n*F\n+ 1 SharedElement.kt\nandroidx/compose/animation/SharedElement$momentumAnimationOffset$1\n*L\n106#1:204\n106#1:205,5\n106#1:210\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/animation/w1;


# direct methods
.method constructor <init>(Landroidx/compose/animation/w1;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/w1$a;->b:Landroidx/compose/animation/w1;

    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    return-void
.end method


# virtual methods
.method public final d()J
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/w1$a;->b:Landroidx/compose/animation/w1;

    .line 3
    invoke-static {v0}, Landroidx/compose/animation/w1;->a(Landroidx/compose/animation/w1;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_3

    .line 9
    iget-object v0, p0, Landroidx/compose/animation/w1$a;->b:Landroidx/compose/animation/w1;

    .line 11
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->l()Landroidx/compose/animation/c2;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroidx/compose/animation/c2;->o()Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_3

    .line 21
    iget-object v0, p0, Landroidx/compose/animation/w1$a;->b:Landroidx/compose/animation/w1;

    .line 23
    invoke-static {v0}, Landroidx/compose/animation/w1;->b(Landroidx/compose/animation/w1;)Landroidx/compose/animation/core/c;

    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Landroidx/compose/animation/core/c;->y()Z

    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_3

    .line 33
    iget-object v0, p0, Landroidx/compose/animation/w1$a;->b:Landroidx/compose/animation/w1;

    .line 35
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->g()Ljava/util/List;

    .line 38
    move-result-object v0

    .line 39
    move-object v1, v0

    .line 40
    check-cast v1, Ljava/util/Collection;

    .line 42
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 45
    move-result v1

    .line 46
    const/4 v2, 0x0

    .line 47
    :goto_0
    const/4 v3, 0x0

    .line 48
    if-ge v2, v1, :cond_1

    .line 50
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 53
    move-result-object v4

    .line 54
    move-object v5, v4

    .line 55
    check-cast v5, Landroidx/compose/animation/x1;

    .line 57
    invoke-virtual {v5}, Landroidx/compose/animation/x1;->r()Z

    .line 60
    move-result v5

    .line 61
    if-eqz v5, :cond_0

    .line 63
    goto :goto_1

    .line 64
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 66
    goto :goto_0

    .line 67
    :cond_1
    move-object v4, v3

    .line 68
    :goto_1
    check-cast v4, Landroidx/compose/animation/x1;

    .line 70
    if-eqz v4, :cond_3

    .line 72
    iget-object v0, p0, Landroidx/compose/animation/w1$a;->b:Landroidx/compose/animation/w1;

    .line 74
    invoke-virtual {v4}, Landroidx/compose/animation/x1;->d()Landroidx/compose/animation/t;

    .line 77
    move-result-object v1

    .line 78
    invoke-virtual {v1}, Landroidx/compose/animation/t;->d()Landroidx/compose/animation/core/z0;

    .line 81
    move-result-object v1

    .line 82
    instance-of v2, v1, Landroidx/compose/animation/core/s2;

    .line 84
    if-eqz v2, :cond_2

    .line 86
    check-cast v1, Landroidx/compose/animation/core/s2;

    .line 88
    invoke-virtual {v1}, Landroidx/compose/animation/core/s2;->h()F

    .line 91
    move-result v2

    .line 92
    invoke-virtual {v1}, Landroidx/compose/animation/core/s2;->i()F

    .line 95
    move-result v1

    .line 96
    sget-object v4, Lo0/g;->b:Lo0/g$a;

    .line 98
    invoke-static {v4}, Landroidx/compose/animation/core/l5;->f(Lo0/g$a;)J

    .line 101
    move-result-wide v4

    .line 102
    invoke-static {v4, v5}, Lo0/g;->d(J)Lo0/g;

    .line 105
    move-result-object v4

    .line 106
    new-instance v5, Landroidx/compose/animation/core/s2;

    .line 108
    invoke-direct {v5, v2, v1, v4}, Landroidx/compose/animation/core/s2;-><init>(FFLjava/lang/Object;)V

    .line 111
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->l()Landroidx/compose/animation/c2;

    .line 114
    move-result-object v1

    .line 115
    invoke-virtual {v1}, Landroidx/compose/animation/c2;->g()Lkotlinx/coroutines/r0;

    .line 118
    move-result-object v6

    .line 119
    new-instance v9, Landroidx/compose/animation/w1$a$a;

    .line 121
    invoke-direct {v9, v0, v5, v3}, Landroidx/compose/animation/w1$a$a;-><init>(Landroidx/compose/animation/w1;Landroidx/compose/animation/core/s2;Lkotlin/coroutines/Continuation;)V

    .line 124
    const/4 v7, 0x0

    .line 125
    const/4 v8, 0x0

    .line 126
    const/4 v10, 0x3

    .line 127
    const/4 v11, 0x0

    .line 128
    invoke-static/range {v6 .. v11}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 131
    :cond_2
    const/4 v1, 0x1

    .line 132
    invoke-static {v0, v1}, Landroidx/compose/animation/w1;->c(Landroidx/compose/animation/w1;Z)V

    .line 135
    :cond_3
    iget-object v0, p0, Landroidx/compose/animation/w1$a;->b:Landroidx/compose/animation/w1;

    .line 137
    invoke-static {v0}, Landroidx/compose/animation/w1;->b(Landroidx/compose/animation/w1;)Landroidx/compose/animation/core/c;

    .line 140
    move-result-object v0

    .line 141
    invoke-virtual {v0}, Landroidx/compose/animation/core/c;->v()Ljava/lang/Object;

    .line 144
    move-result-object v0

    .line 145
    check-cast v0, Lo0/g;

    .line 147
    invoke-virtual {v0}, Lo0/g;->B()J

    .line 150
    move-result-wide v0

    .line 151
    return-wide v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/animation/w1$a;->d()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Lo0/g;->d(J)Lo0/g;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
