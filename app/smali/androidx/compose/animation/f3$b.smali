.class final Landroidx/compose/animation/f3$b;
.super Lkotlin/jvm/internal/Lambda;
.source "EnterExitTransition.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/animation/f3;->S(Landroidx/compose/ui/graphics/drawscope/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/animation/f3$b$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/animation/i0;",
        "Landroidx/compose/ui/graphics/h2;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Landroidx/compose/animation/i0;",
        "it",
        "Landroidx/compose/ui/graphics/h2;",
        "d",
        "(Landroidx/compose/animation/i0;)J"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/animation/f3;


# direct methods
.method constructor <init>(Landroidx/compose/animation/f3;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/f3$b;->b:Landroidx/compose/animation/f3;

    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/animation/i0;)J
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/animation/f3$b$a;->a:[I

    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_4

    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p1, v0, :cond_2

    .line 15
    const/4 v0, 0x3

    .line 16
    if-ne p1, v0, :cond_1

    .line 18
    iget-object p1, p0, Landroidx/compose/animation/f3$b;->b:Landroidx/compose/animation/f3;

    .line 20
    invoke-virtual {p1}, Landroidx/compose/animation/f3;->hc()Landroidx/compose/animation/p0;

    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1}, Landroidx/compose/animation/p0;->c()Landroidx/compose/animation/z2;

    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1}, Landroidx/compose/animation/z2;->p()Landroidx/compose/animation/d3;

    .line 31
    move-result-object p1

    .line 32
    if-eqz p1, :cond_0

    .line 34
    invoke-virtual {p1}, Landroidx/compose/animation/d3;->j()J

    .line 37
    move-result-wide v0

    .line 38
    return-wide v0

    .line 39
    :cond_0
    sget-object p1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 41
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 47
    move-result-wide v0

    .line 48
    return-wide v0

    .line 49
    :cond_1
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 51
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 54
    throw p1

    .line 55
    :cond_2
    iget-object p1, p0, Landroidx/compose/animation/f3$b;->b:Landroidx/compose/animation/f3;

    .line 57
    invoke-virtual {p1}, Landroidx/compose/animation/f3;->gc()Landroidx/compose/animation/n0;

    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p1}, Landroidx/compose/animation/n0;->b()Landroidx/compose/animation/z2;

    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p1}, Landroidx/compose/animation/z2;->p()Landroidx/compose/animation/d3;

    .line 68
    move-result-object p1

    .line 69
    if-eqz p1, :cond_3

    .line 71
    invoke-virtual {p1}, Landroidx/compose/animation/d3;->h()J

    .line 74
    move-result-wide v0

    .line 75
    return-wide v0

    .line 76
    :cond_3
    sget-object p1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 78
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 84
    move-result-wide v0

    .line 85
    return-wide v0

    .line 86
    :cond_4
    iget-object p1, p0, Landroidx/compose/animation/f3$b;->b:Landroidx/compose/animation/f3;

    .line 88
    invoke-virtual {p1}, Landroidx/compose/animation/f3;->gc()Landroidx/compose/animation/n0;

    .line 91
    move-result-object p1

    .line 92
    invoke-virtual {p1}, Landroidx/compose/animation/n0;->b()Landroidx/compose/animation/z2;

    .line 95
    move-result-object p1

    .line 96
    invoke-virtual {p1}, Landroidx/compose/animation/z2;->p()Landroidx/compose/animation/d3;

    .line 99
    move-result-object p1

    .line 100
    if-eqz p1, :cond_5

    .line 102
    invoke-virtual {p1}, Landroidx/compose/animation/d3;->j()J

    .line 105
    move-result-wide v0

    .line 106
    return-wide v0

    .line 107
    :cond_5
    iget-object p1, p0, Landroidx/compose/animation/f3$b;->b:Landroidx/compose/animation/f3;

    .line 109
    invoke-virtual {p1}, Landroidx/compose/animation/f3;->hc()Landroidx/compose/animation/p0;

    .line 112
    move-result-object p1

    .line 113
    invoke-virtual {p1}, Landroidx/compose/animation/p0;->c()Landroidx/compose/animation/z2;

    .line 116
    move-result-object p1

    .line 117
    invoke-virtual {p1}, Landroidx/compose/animation/z2;->p()Landroidx/compose/animation/d3;

    .line 120
    move-result-object p1

    .line 121
    if-eqz p1, :cond_6

    .line 123
    invoke-virtual {p1}, Landroidx/compose/animation/d3;->h()J

    .line 126
    move-result-wide v0

    .line 127
    return-wide v0

    .line 128
    :cond_6
    sget-object p1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 130
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 133
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 136
    move-result-wide v0

    .line 137
    return-wide v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/animation/i0;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/animation/f3$b;->d(Landroidx/compose/animation/i0;)J

    .line 6
    move-result-wide v0

    .line 7
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/h2;->n(J)Landroidx/compose/ui/graphics/h2;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
