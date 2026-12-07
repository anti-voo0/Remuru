.class final Landroidx/compose/animation/b2$j$a;
.super Lkotlin/jvm/internal/Lambda;
.source "SharedTransitionScope.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/animation/b2$j;->d(Landroidx/compose/ui/layout/h;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/ui/layout/t2$a;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroidx/compose/ui/layout/t2$a;",
        "",
        "d",
        "(Landroidx/compose/ui/layout/t2$a;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic c:Landroidx/compose/ui/layout/t2;

.field final synthetic d:Landroidx/compose/animation/b2;


# direct methods
.method constructor <init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/layout/t2;Landroidx/compose/animation/b2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/compose/ui/layout/t2;",
            "Landroidx/compose/animation/b2;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/b2$j$a;->b:Lkotlin/jvm/functions/Function0;

    .line 3
    iput-object p2, p0, Landroidx/compose/animation/b2$j$a;->c:Landroidx/compose/ui/layout/t2;

    .line 5
    iput-object p3, p0, Landroidx/compose/animation/b2$j$a;->d:Landroidx/compose/animation/b2;

    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 11
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/layout/t2$a;)V
    .locals 13

    .prologue
    .line 1
    iget-object v1, p0, Landroidx/compose/animation/b2$j$a;->b:Lkotlin/jvm/functions/Function0;

    .line 3
    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Ljava/lang/Boolean;

    .line 9
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 15
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2$a;->X()Landroidx/compose/ui/layout/j0;

    .line 18
    move-result-object v2

    .line 19
    if-eqz v2, :cond_0

    .line 21
    move-object v3, v2

    .line 22
    iget-object v2, p0, Landroidx/compose/animation/b2$j$a;->d:Landroidx/compose/animation/b2;

    .line 24
    iget-object v1, p0, Landroidx/compose/animation/b2$j$a;->c:Landroidx/compose/ui/layout/t2;

    .line 26
    move-object v4, v3

    .line 27
    invoke-interface {v2, p1}, Landroidx/compose/ui/layout/b1;->T(Landroidx/compose/ui/layout/t2$a;)Landroidx/compose/ui/layout/j0;

    .line 30
    move-result-object v3

    .line 31
    const/4 v8, 0x6

    .line 32
    const/4 v9, 0x0

    .line 33
    const-wide/16 v5, 0x0

    .line 35
    const/4 v7, 0x0

    .line 36
    invoke-static/range {v2 .. v9}, Landroidx/compose/ui/layout/b1;->Y(Landroidx/compose/ui/layout/b1;Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;JZILjava/lang/Object;)J

    .line 39
    move-result-wide v9

    .line 40
    move-object v11, v2

    .line 41
    move-object v3, v4

    .line 42
    invoke-interface {v11, p1}, Landroidx/compose/ui/layout/b1;->T(Landroidx/compose/ui/layout/t2$a;)Landroidx/compose/ui/layout/j0;

    .line 45
    move-result-object v2

    .line 46
    const/4 v7, 0x6

    .line 47
    const/4 v8, 0x0

    .line 48
    const-wide/16 v4, 0x0

    .line 50
    const/4 v6, 0x0

    .line 51
    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/layout/j0;->F0(Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;JZILjava/lang/Object;)J

    .line 54
    move-result-wide v4

    .line 55
    invoke-static {v9, v10, v4, v5}, Lo0/g;->v(JJ)J

    .line 58
    move-result-wide v4

    .line 59
    invoke-interface {v11, p1}, Landroidx/compose/ui/layout/b1;->T(Landroidx/compose/ui/layout/t2$a;)Landroidx/compose/ui/layout/j0;

    .line 62
    move-result-object v2

    .line 63
    invoke-interface {v3, v2, v4, v5}, Landroidx/compose/ui/layout/j0;->w0(Landroidx/compose/ui/layout/j0;J)J

    .line 66
    move-result-wide v9

    .line 67
    invoke-interface {v11, p1}, Landroidx/compose/ui/layout/b1;->T(Landroidx/compose/ui/layout/t2$a;)Landroidx/compose/ui/layout/j0;

    .line 70
    move-result-object v2

    .line 71
    const-wide/16 v4, 0x0

    .line 73
    move-object v12, v3

    .line 74
    move-object v3, v2

    .line 75
    move-object v2, v12

    .line 76
    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/layout/j0;->F0(Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;JZILjava/lang/Object;)J

    .line 79
    move-result-wide v2

    .line 80
    invoke-static {v9, v10, v2, v3}, Lo0/g;->v(JJ)J

    .line 83
    move-result-wide v2

    .line 84
    invoke-static {v2, v3}, Landroidx/compose/ui/unit/s;->g(J)J

    .line 87
    move-result-wide v2

    .line 88
    const/4 v5, 0x2

    .line 89
    const/4 v6, 0x0

    .line 90
    const/4 v4, 0x0

    .line 91
    move-object v0, p1

    .line 92
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->T(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;JFILjava/lang/Object;)V

    .line 95
    return-void

    .line 96
    :cond_0
    iget-object v1, p0, Landroidx/compose/animation/b2$j$a;->c:Landroidx/compose/ui/layout/t2;

    .line 98
    const/4 v5, 0x4

    .line 99
    const/4 v6, 0x0

    .line 100
    const/4 v2, 0x0

    .line 101
    const/4 v3, 0x0

    .line 102
    const/4 v4, 0x0

    .line 103
    move-object v0, p1

    .line 104
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 107
    return-void

    .line 108
    :cond_1
    iget-object v1, p0, Landroidx/compose/animation/b2$j$a;->c:Landroidx/compose/ui/layout/t2;

    .line 110
    const/4 v5, 0x4

    .line 111
    const/4 v6, 0x0

    .line 112
    const/4 v2, 0x0

    .line 113
    const/4 v3, 0x0

    .line 114
    const/4 v4, 0x0

    .line 115
    move-object v0, p1

    .line 116
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 119
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/layout/t2$a;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/animation/b2$j$a;->d(Landroidx/compose/ui/layout/t2$a;)V

    .line 6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p1
.end method
