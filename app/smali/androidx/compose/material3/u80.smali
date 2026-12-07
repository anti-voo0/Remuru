.class final Landroidx/compose/material3/u80;
.super Ljava/lang/Object;
.source "Tooltip.kt"

# interfaces
.implements Landroidx/compose/ui/graphics/j5;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0002\u0018\u00002\u00020\u0001B%\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0015R\u0017\u0010\u001b\u001a\u00020\u00178\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010\u0019\u001a\u0004\u0008\u0016\u0010\u001aR\u0017\u0010\u001d\u001a\u00020\u00178\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001c\u0010\u0019\u001a\u0004\u0008\u0014\u0010\u001aR\u0017\u0010\u001f\u001a\u00020\u00178\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010\u0019\u001a\u0004\u0008\u0012\u0010\u001a\u00a8\u0006 "
    }
    d2 = {
        "Landroidx/compose/material3/u80;",
        "Landroidx/compose/ui/graphics/j5;",
        "Landroidx/compose/runtime/e5;",
        "Landroidx/compose/ui/graphics/v3;",
        "transformationMatrix",
        "tooltipShape",
        "caretShape",
        "<init>",
        "(Landroidx/compose/runtime/e5;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/j5;)V",
        "Lo0/n;",
        "size",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Landroidx/compose/ui/graphics/y3;",
        "a",
        "(JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/graphics/y3;",
        "b",
        "Landroidx/compose/runtime/e5;",
        "c",
        "Landroidx/compose/ui/graphics/j5;",
        "d",
        "Landroidx/compose/ui/graphics/d4;",
        "e",
        "Landroidx/compose/ui/graphics/d4;",
        "()Landroidx/compose/ui/graphics/d4;",
        "tooltipPath",
        "f",
        "combinedPath",
        "g",
        "caretPath",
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


# instance fields
.field private final b:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/ui/graphics/v3;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/ui/graphics/j5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/ui/graphics/j5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/compose/ui/graphics/d4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Landroidx/compose/ui/graphics/d4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Landroidx/compose/ui/graphics/d4;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/runtime/e5;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/j5;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/e5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/ui/graphics/v3;",
            ">;",
            "Landroidx/compose/ui/graphics/j5;",
            "Landroidx/compose/ui/graphics/j5;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/u80;->b:Landroidx/compose/runtime/e5;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/u80;->c:Landroidx/compose/ui/graphics/j5;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/u80;->d:Landroidx/compose/ui/graphics/j5;

    .line 10
    invoke-static {}, Landroidx/compose/ui/graphics/c1;->a()Landroidx/compose/ui/graphics/d4;

    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, Landroidx/compose/material3/u80;->e:Landroidx/compose/ui/graphics/d4;

    .line 16
    invoke-static {}, Landroidx/compose/ui/graphics/c1;->a()Landroidx/compose/ui/graphics/d4;

    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Landroidx/compose/material3/u80;->f:Landroidx/compose/ui/graphics/d4;

    .line 22
    invoke-static {}, Landroidx/compose/ui/graphics/c1;->a()Landroidx/compose/ui/graphics/d4;

    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p0, Landroidx/compose/material3/u80;->g:Landroidx/compose/ui/graphics/d4;

    .line 28
    return-void
.end method


# virtual methods
.method public a(JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/graphics/y3;
    .locals 7
    .param p3    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/u80;->e:Landroidx/compose/ui/graphics/d4;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/graphics/d4;->reset()V

    .line 6
    iget-object v0, p0, Landroidx/compose/material3/u80;->f:Landroidx/compose/ui/graphics/d4;

    .line 8
    invoke-interface {v0}, Landroidx/compose/ui/graphics/d4;->reset()V

    .line 11
    iget-object v0, p0, Landroidx/compose/material3/u80;->g:Landroidx/compose/ui/graphics/d4;

    .line 13
    invoke-interface {v0}, Landroidx/compose/ui/graphics/d4;->reset()V

    .line 16
    iget-object v0, p0, Landroidx/compose/material3/u80;->c:Landroidx/compose/ui/graphics/j5;

    .line 18
    invoke-interface {v0, p1, p2, p3, p4}, Landroidx/compose/ui/graphics/j5;->a(JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/graphics/y3;

    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Landroidx/compose/material3/u80;->d:Landroidx/compose/ui/graphics/j5;

    .line 24
    invoke-interface {v1, p1, p2, p3, p4}, Landroidx/compose/ui/graphics/j5;->a(JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/graphics/y3;

    .line 27
    move-result-object p1

    .line 28
    instance-of p2, v0, Landroidx/compose/ui/graphics/y3$a;

    .line 30
    const/4 p3, 0x2

    .line 31
    const/4 p4, 0x0

    .line 32
    if-eqz p2, :cond_0

    .line 34
    iget-object v1, p0, Landroidx/compose/material3/u80;->e:Landroidx/compose/ui/graphics/d4;

    .line 36
    check-cast v0, Landroidx/compose/ui/graphics/y3$a;

    .line 38
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/y3$a;->b()Landroidx/compose/ui/graphics/d4;

    .line 41
    move-result-object v2

    .line 42
    const/4 v6, 0x0

    .line 43
    const-wide/16 v3, 0x0

    .line 45
    const/4 v5, 0x2

    .line 46
    invoke-static/range {v1 .. v6}, Landroidx/compose/ui/graphics/d4;->z(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/d4;JILjava/lang/Object;)V

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    instance-of p2, v0, Landroidx/compose/ui/graphics/y3$c;

    .line 52
    if-eqz p2, :cond_1

    .line 54
    iget-object p2, p0, Landroidx/compose/material3/u80;->e:Landroidx/compose/ui/graphics/d4;

    .line 56
    check-cast v0, Landroidx/compose/ui/graphics/y3$c;

    .line 58
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/y3$c;->b()Lo0/l;

    .line 61
    move-result-object v0

    .line 62
    invoke-static {p2, v0, p4, p3, p4}, Landroidx/compose/ui/graphics/d4;->A(Landroidx/compose/ui/graphics/d4;Lo0/l;Landroidx/compose/ui/graphics/d4$c;ILjava/lang/Object;)V

    .line 65
    goto :goto_0

    .line 66
    :cond_1
    instance-of p2, v0, Landroidx/compose/ui/graphics/y3$b;

    .line 68
    if-eqz p2, :cond_5

    .line 70
    iget-object p2, p0, Landroidx/compose/material3/u80;->e:Landroidx/compose/ui/graphics/d4;

    .line 72
    check-cast v0, Landroidx/compose/ui/graphics/y3$b;

    .line 74
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/y3$b;->b()Lo0/j;

    .line 77
    move-result-object v0

    .line 78
    invoke-static {p2, v0, p4, p3, p4}, Landroidx/compose/ui/graphics/d4;->s(Landroidx/compose/ui/graphics/d4;Lo0/j;Landroidx/compose/ui/graphics/d4$c;ILjava/lang/Object;)V

    .line 81
    :goto_0
    instance-of p2, p1, Landroidx/compose/ui/graphics/y3$a;

    .line 83
    if-eqz p2, :cond_2

    .line 85
    iget-object v0, p0, Landroidx/compose/material3/u80;->g:Landroidx/compose/ui/graphics/d4;

    .line 87
    check-cast p1, Landroidx/compose/ui/graphics/y3$a;

    .line 89
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/y3$a;->b()Landroidx/compose/ui/graphics/d4;

    .line 92
    move-result-object v1

    .line 93
    const/4 v5, 0x0

    .line 94
    const-wide/16 v2, 0x0

    .line 96
    const/4 v4, 0x2

    .line 97
    invoke-static/range {v0 .. v5}, Landroidx/compose/ui/graphics/d4;->z(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/d4;JILjava/lang/Object;)V

    .line 100
    goto :goto_1

    .line 101
    :cond_2
    instance-of p2, p1, Landroidx/compose/ui/graphics/y3$c;

    .line 103
    if-eqz p2, :cond_3

    .line 105
    iget-object p2, p0, Landroidx/compose/material3/u80;->g:Landroidx/compose/ui/graphics/d4;

    .line 107
    check-cast p1, Landroidx/compose/ui/graphics/y3$c;

    .line 109
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/y3$c;->b()Lo0/l;

    .line 112
    move-result-object p1

    .line 113
    invoke-static {p2, p1, p4, p3, p4}, Landroidx/compose/ui/graphics/d4;->A(Landroidx/compose/ui/graphics/d4;Lo0/l;Landroidx/compose/ui/graphics/d4$c;ILjava/lang/Object;)V

    .line 116
    goto :goto_1

    .line 117
    :cond_3
    instance-of p2, p1, Landroidx/compose/ui/graphics/y3$b;

    .line 119
    if-eqz p2, :cond_4

    .line 121
    iget-object p2, p0, Landroidx/compose/material3/u80;->g:Landroidx/compose/ui/graphics/d4;

    .line 123
    check-cast p1, Landroidx/compose/ui/graphics/y3$b;

    .line 125
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/y3$b;->b()Lo0/j;

    .line 128
    move-result-object p1

    .line 129
    invoke-static {p2, p1, p4, p3, p4}, Landroidx/compose/ui/graphics/d4;->s(Landroidx/compose/ui/graphics/d4;Lo0/j;Landroidx/compose/ui/graphics/d4$c;ILjava/lang/Object;)V

    .line 132
    :goto_1
    iget-object p1, p0, Landroidx/compose/material3/u80;->g:Landroidx/compose/ui/graphics/d4;

    .line 134
    iget-object p2, p0, Landroidx/compose/material3/u80;->b:Landroidx/compose/runtime/e5;

    .line 136
    invoke-interface {p2}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 139
    move-result-object p2

    .line 140
    check-cast p2, Landroidx/compose/ui/graphics/v3;

    .line 142
    invoke-virtual {p2}, Landroidx/compose/ui/graphics/v3;->A()[F

    .line 145
    move-result-object p2

    .line 146
    invoke-interface {p1, p2}, Landroidx/compose/ui/graphics/d4;->a([F)V

    .line 149
    iget-object p1, p0, Landroidx/compose/material3/u80;->f:Landroidx/compose/ui/graphics/d4;

    .line 151
    iget-object p2, p0, Landroidx/compose/material3/u80;->e:Landroidx/compose/ui/graphics/d4;

    .line 153
    iget-object p3, p0, Landroidx/compose/material3/u80;->g:Landroidx/compose/ui/graphics/d4;

    .line 155
    sget-object p4, Landroidx/compose/ui/graphics/m4;->b:Landroidx/compose/ui/graphics/m4$a;

    .line 157
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 160
    invoke-static {}, Landroidx/compose/ui/graphics/m4;->d()I

    .line 163
    move-result p4

    .line 164
    invoke-interface {p1, p2, p3, p4}, Landroidx/compose/ui/graphics/d4;->V(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/d4;I)Z

    .line 167
    new-instance p1, Landroidx/compose/ui/graphics/y3$a;

    .line 169
    iget-object p2, p0, Landroidx/compose/material3/u80;->f:Landroidx/compose/ui/graphics/d4;

    .line 171
    invoke-direct {p1, p2}, Landroidx/compose/ui/graphics/y3$a;-><init>(Landroidx/compose/ui/graphics/d4;)V

    .line 174
    return-object p1

    .line 175
    :cond_4
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 177
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 180
    throw p1

    .line 181
    :cond_5
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 183
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 186
    throw p1
.end method

.method public final b()Landroidx/compose/ui/graphics/d4;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/u80;->g:Landroidx/compose/ui/graphics/d4;

    .line 3
    return-object v0
.end method

.method public final c()Landroidx/compose/ui/graphics/d4;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/u80;->f:Landroidx/compose/ui/graphics/d4;

    .line 3
    return-object v0
.end method

.method public final d()Landroidx/compose/ui/graphics/d4;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/u80;->e:Landroidx/compose/ui/graphics/d4;

    .line 3
    return-object v0
.end method
