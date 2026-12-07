.class final Landroidx/compose/animation/n$c$b;
.super Lkotlin/jvm/internal/Lambda;
.source "AnimatedContent.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/animation/n$c;->i(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/animation/core/n3$b<",
        "TS;>;",
        "Landroidx/compose/animation/core/z0<",
        "Landroidx/compose/ui/unit/v;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002\"\u0004\u0008\u0000\u0010\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u0001H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "S",
        "Landroidx/compose/animation/core/n3$b;",
        "Landroidx/compose/animation/core/z0;",
        "Landroidx/compose/ui/unit/v;",
        "d",
        "(Landroidx/compose/animation/core/n3$b;)Landroidx/compose/animation/core/z0;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/animation/n$c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/n$c<",
            "TS;>;"
        }
    .end annotation
.end field

.field final synthetic c:J


# direct methods
.method constructor <init>(Landroidx/compose/animation/n$c;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/n$c<",
            "TS;>;J)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/n$c$b;->b:Landroidx/compose/animation/n$c;

    .line 3
    iput-wide p2, p0, Landroidx/compose/animation/n$c$b;->c:J

    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 9
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/animation/core/n3$b;)Landroidx/compose/animation/core/z0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/n3$b<",
            "TS;>;)",
            "Landroidx/compose/animation/core/z0<",
            "Landroidx/compose/ui/unit/v;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/animation/core/n3$b;->l()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/compose/animation/n$c$b;->b:Landroidx/compose/animation/n$c;

    .line 7
    invoke-virtual {v1}, Landroidx/compose/animation/n$c;->hc()Landroidx/compose/animation/n;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Landroidx/compose/animation/n;->l()Ljava/lang/Object;

    .line 14
    move-result-object v1

    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    iget-object v0, p0, Landroidx/compose/animation/n$c$b;->b:Landroidx/compose/animation/n$c;

    .line 23
    iget-wide v1, p0, Landroidx/compose/animation/n$c$b;->c:J

    .line 25
    invoke-static {v0, v1, v2}, Landroidx/compose/animation/n$c;->gc(Landroidx/compose/animation/n$c;J)J

    .line 28
    move-result-wide v0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object v0, p0, Landroidx/compose/animation/n$c$b;->b:Landroidx/compose/animation/n$c;

    .line 32
    invoke-virtual {v0}, Landroidx/compose/animation/n$c;->hc()Landroidx/compose/animation/n;

    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Landroidx/compose/animation/n;->w()Landroidx/collection/r2;

    .line 39
    move-result-object v0

    .line 40
    invoke-interface {p1}, Landroidx/compose/animation/core/n3$b;->l()Ljava/lang/Object;

    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v0, v1}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Landroidx/compose/runtime/d9;

    .line 50
    if-eqz v0, :cond_1

    .line 52
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Landroidx/compose/ui/unit/v;

    .line 58
    invoke-virtual {v0}, Landroidx/compose/ui/unit/v;->q()J

    .line 61
    move-result-wide v0

    .line 62
    goto :goto_0

    .line 63
    :cond_1
    sget-object v0, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 65
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    invoke-static {}, Landroidx/compose/ui/unit/v;->a()J

    .line 71
    move-result-wide v0

    .line 72
    :goto_0
    iget-object v2, p0, Landroidx/compose/animation/n$c$b;->b:Landroidx/compose/animation/n$c;

    .line 74
    invoke-virtual {v2}, Landroidx/compose/animation/n$c;->hc()Landroidx/compose/animation/n;

    .line 77
    move-result-object v2

    .line 78
    invoke-virtual {v2}, Landroidx/compose/animation/n;->w()Landroidx/collection/r2;

    .line 81
    move-result-object v2

    .line 82
    invoke-interface {p1}, Landroidx/compose/animation/core/n3$b;->j()Ljava/lang/Object;

    .line 85
    move-result-object p1

    .line 86
    invoke-virtual {v2, p1}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    move-result-object p1

    .line 90
    check-cast p1, Landroidx/compose/runtime/d9;

    .line 92
    if-eqz p1, :cond_2

    .line 94
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 97
    move-result-object p1

    .line 98
    check-cast p1, Landroidx/compose/ui/unit/v;

    .line 100
    invoke-virtual {p1}, Landroidx/compose/ui/unit/v;->q()J

    .line 103
    move-result-wide v2

    .line 104
    goto :goto_1

    .line 105
    :cond_2
    sget-object p1, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 107
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 110
    invoke-static {}, Landroidx/compose/ui/unit/v;->a()J

    .line 113
    move-result-wide v2

    .line 114
    :goto_1
    iget-object p1, p0, Landroidx/compose/animation/n$c$b;->b:Landroidx/compose/animation/n$c;

    .line 116
    invoke-virtual {p1}, Landroidx/compose/animation/n$c;->jc()Landroidx/compose/runtime/d9;

    .line 119
    move-result-object p1

    .line 120
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 123
    move-result-object p1

    .line 124
    check-cast p1, Landroidx/compose/animation/l2;

    .line 126
    if-eqz p1, :cond_4

    .line 128
    invoke-interface {p1, v0, v1, v2, v3}, Landroidx/compose/animation/l2;->e(JJ)Landroidx/compose/animation/core/z0;

    .line 131
    move-result-object p1

    .line 132
    if-nez p1, :cond_3

    .line 134
    goto :goto_2

    .line 135
    :cond_3
    return-object p1

    .line 136
    :cond_4
    :goto_2
    const/4 p1, 0x0

    .line 137
    const/4 v0, 0x0

    .line 138
    const/high16 v1, 0x43c80000    # 400.0f

    .line 140
    const/4 v2, 0x5

    .line 141
    invoke-static {p1, v1, v0, v2, v0}, Landroidx/compose/animation/core/o;->r(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/s2;

    .line 144
    move-result-object p1

    .line 145
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/animation/core/n3$b;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/animation/n$c$b;->d(Landroidx/compose/animation/core/n3$b;)Landroidx/compose/animation/core/z0;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
