.class final Landroidx/compose/material3/ck$d;
.super Ljava/lang/Object;
.source "Menu.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/ck;->i(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/yj;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic b:Landroidx/compose/material3/yj;

.field final synthetic c:Z

.field final synthetic d:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic e:Landroidx/compose/foundation/layout/f9;

.field final synthetic f:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/yj;ZLkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/f9;Lkotlin/jvm/functions/Function2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/material3/yj;",
            "Z",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/foundation/layout/f9;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/ck$d;->a:Lkotlin/jvm/functions/Function2;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/ck$d;->b:Landroidx/compose/material3/yj;

    .line 5
    iput-boolean p3, p0, Landroidx/compose/material3/ck$d;->c:Z

    .line 7
    iput-object p4, p0, Landroidx/compose/material3/ck$d;->d:Lkotlin/jvm/functions/Function2;

    .line 9
    iput-object p5, p0, Landroidx/compose/material3/ck$d;->e:Landroidx/compose/foundation/layout/f9;

    .line 11
    iput-object p6, p0, Landroidx/compose/material3/ck$d;->f:Lkotlin/jvm/functions/Function2;

    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
    .locals 7
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p2, 0x3

    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eq v0, v1, :cond_0

    .line 7
    move v0, v2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    and-int/lit8 v1, p2, 0x1

    .line 12
    invoke-interface {p1, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_5

    .line 18
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    const-string v0, "androidx.compose.material3.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:450)"

    .line 26
    const v1, 0x339e1c39

    .line 29
    const/4 v3, -0x1

    .line 30
    invoke-static {v1, p2, v3, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 33
    :cond_1
    iget-object p2, p0, Landroidx/compose/material3/ck$d;->a:Lkotlin/jvm/functions/Function2;

    .line 35
    const/16 v0, 0x36

    .line 37
    if-eqz p2, :cond_2

    .line 39
    const p2, -0x3388f364    # -6.476248E7f

    .line 42
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 45
    invoke-static {}, Landroidx/compose/material3/f7;->a()Landroidx/compose/runtime/g6;

    .line 48
    move-result-object p2

    .line 49
    iget-object v1, p0, Landroidx/compose/material3/ck$d;->b:Landroidx/compose/material3/yj;

    .line 51
    iget-boolean v3, p0, Landroidx/compose/material3/ck$d;->c:Z

    .line 53
    invoke-virtual {v1, v3}, Landroidx/compose/material3/yj;->i(Z)J

    .line 56
    move-result-wide v3

    .line 57
    invoke-static {v3, v4}, Landroidx/compose/ui/graphics/h2;->n(J)Landroidx/compose/ui/graphics/h2;

    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {p2, v1}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 64
    move-result-object p2

    .line 65
    new-instance v1, Landroidx/compose/material3/ck$d$a;

    .line 67
    iget-object v3, p0, Landroidx/compose/material3/ck$d;->a:Lkotlin/jvm/functions/Function2;

    .line 69
    invoke-direct {v1, v3}, Landroidx/compose/material3/ck$d$a;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 72
    const v3, 0x4a0413d4    # 2163957.0f

    .line 75
    invoke-static {v3, v2, v1, p1, v0}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 78
    move-result-object v1

    .line 79
    sget v3, Landroidx/compose/runtime/h6;->i:I

    .line 81
    or-int/lit8 v3, v3, 0x30

    .line 83
    invoke-static {p2, v1, p1, v3}, Landroidx/compose/runtime/y0;->f(Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 86
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->J()V

    .line 89
    goto :goto_1

    .line 90
    :cond_2
    const p2, -0x33841157    # -6.6042532E7f

    .line 93
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 96
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->J()V

    .line 99
    :goto_1
    invoke-static {}, Landroidx/compose/material3/f7;->a()Landroidx/compose/runtime/g6;

    .line 102
    move-result-object p2

    .line 103
    iget-object v1, p0, Landroidx/compose/material3/ck$d;->b:Landroidx/compose/material3/yj;

    .line 105
    iget-boolean v3, p0, Landroidx/compose/material3/ck$d;->c:Z

    .line 107
    invoke-virtual {v1, v3}, Landroidx/compose/material3/yj;->j(Z)J

    .line 110
    move-result-wide v3

    .line 111
    invoke-static {v3, v4}, Landroidx/compose/ui/graphics/h2;->n(J)Landroidx/compose/ui/graphics/h2;

    .line 114
    move-result-object v1

    .line 115
    invoke-virtual {p2, v1}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 118
    move-result-object p2

    .line 119
    new-instance v1, Landroidx/compose/material3/ck$d$b;

    .line 121
    iget-object v3, p0, Landroidx/compose/material3/ck$d;->e:Landroidx/compose/foundation/layout/f9;

    .line 123
    iget-object v4, p0, Landroidx/compose/material3/ck$d;->a:Lkotlin/jvm/functions/Function2;

    .line 125
    iget-object v5, p0, Landroidx/compose/material3/ck$d;->d:Lkotlin/jvm/functions/Function2;

    .line 127
    iget-object v6, p0, Landroidx/compose/material3/ck$d;->f:Lkotlin/jvm/functions/Function2;

    .line 129
    invoke-direct {v1, v3, v4, v5, v6}, Landroidx/compose/material3/ck$d$b;-><init>(Landroidx/compose/foundation/layout/f9;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V

    .line 132
    const v3, -0x3542ef07    # -6195324.5f

    .line 135
    invoke-static {v3, v2, v1, p1, v0}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 138
    move-result-object v1

    .line 139
    sget v3, Landroidx/compose/runtime/h6;->i:I

    .line 141
    or-int/lit8 v3, v3, 0x30

    .line 143
    invoke-static {p2, v1, p1, v3}, Landroidx/compose/runtime/y0;->f(Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 146
    iget-object p2, p0, Landroidx/compose/material3/ck$d;->d:Lkotlin/jvm/functions/Function2;

    .line 148
    if-eqz p2, :cond_3

    .line 150
    const p2, -0x33765c87    # -7.216225E7f

    .line 153
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 156
    invoke-static {}, Landroidx/compose/material3/f7;->a()Landroidx/compose/runtime/g6;

    .line 159
    move-result-object p2

    .line 160
    iget-object v1, p0, Landroidx/compose/material3/ck$d;->b:Landroidx/compose/material3/yj;

    .line 162
    iget-boolean v4, p0, Landroidx/compose/material3/ck$d;->c:Z

    .line 164
    invoke-virtual {v1, v4}, Landroidx/compose/material3/yj;->k(Z)J

    .line 167
    move-result-wide v4

    .line 168
    invoke-static {v4, v5}, Landroidx/compose/ui/graphics/h2;->n(J)Landroidx/compose/ui/graphics/h2;

    .line 171
    move-result-object v1

    .line 172
    invoke-virtual {p2, v1}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 175
    move-result-object p2

    .line 176
    new-instance v1, Landroidx/compose/material3/ck$d$c;

    .line 178
    iget-object v4, p0, Landroidx/compose/material3/ck$d;->d:Lkotlin/jvm/functions/Function2;

    .line 180
    invoke-direct {v1, v4}, Landroidx/compose/material3/ck$d$c;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 183
    const v4, -0x2ea31a35

    .line 186
    invoke-static {v4, v2, v1, p1, v0}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 189
    move-result-object v0

    .line 190
    invoke-static {p2, v0, p1, v3}, Landroidx/compose/runtime/y0;->f(Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 193
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->J()V

    .line 196
    goto :goto_2

    .line 197
    :cond_3
    const p2, -0x33716f37    # -7.4745416E7f

    .line 200
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 203
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->J()V

    .line 206
    :goto_2
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 209
    move-result p1

    .line 210
    if-eqz p1, :cond_4

    .line 212
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 215
    :cond_4
    return-void

    .line 216
    :cond_5
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 219
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/runtime/h0;

    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 8
    move-result p2

    .line 9
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/ck$d;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
