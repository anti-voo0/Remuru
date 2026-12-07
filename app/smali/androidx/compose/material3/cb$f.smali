.class final Landroidx/compose/material3/cb$f;
.super Ljava/lang/Object;
.source "DateRangePicker.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/cb;->o(Ljava/lang/Long;Ljava/lang/Long;JILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/h1;Lkotlin/ranges/IntRange;Landroidx/compose/material3/b8;Landroidx/compose/material3/xw;Landroidx/compose/material3/u7;Landroidx/compose/ui/focus/k0;Landroidx/compose/runtime/h0;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function3<",
        "Landroidx/compose/material3/hd;",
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
.field final synthetic a:Ljava/lang/Long;

.field final synthetic b:Ljava/lang/Long;

.field final synthetic c:J

.field final synthetic d:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Ljava/lang/Long;",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic e:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic f:Landroidx/compose/material3/internal/h1;

.field final synthetic g:Lkotlin/ranges/IntRange;

.field final synthetic h:Landroidx/compose/material3/b8;

.field final synthetic i:Landroidx/compose/material3/xw;

.field final synthetic j:Landroidx/compose/material3/u7;

.field final synthetic k:Landroidx/compose/ui/focus/k0;


# direct methods
.method constructor <init>(Ljava/lang/Long;Ljava/lang/Long;JLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/h1;Lkotlin/ranges/IntRange;Landroidx/compose/material3/b8;Landroidx/compose/material3/xw;Landroidx/compose/material3/u7;Landroidx/compose/ui/focus/k0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Long;",
            "Ljava/lang/Long;",
            "J",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/Long;",
            "-",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/material3/internal/h1;",
            "Lkotlin/ranges/IntRange;",
            "Landroidx/compose/material3/b8;",
            "Landroidx/compose/material3/xw;",
            "Landroidx/compose/material3/u7;",
            "Landroidx/compose/ui/focus/k0;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/cb$f;->a:Ljava/lang/Long;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/cb$f;->b:Ljava/lang/Long;

    .line 5
    iput-wide p3, p0, Landroidx/compose/material3/cb$f;->c:J

    .line 7
    iput-object p5, p0, Landroidx/compose/material3/cb$f;->d:Lkotlin/jvm/functions/Function2;

    .line 9
    iput-object p6, p0, Landroidx/compose/material3/cb$f;->e:Lkotlin/jvm/functions/Function1;

    .line 11
    iput-object p7, p0, Landroidx/compose/material3/cb$f;->f:Landroidx/compose/material3/internal/h1;

    .line 13
    iput-object p8, p0, Landroidx/compose/material3/cb$f;->g:Lkotlin/ranges/IntRange;

    .line 15
    iput-object p9, p0, Landroidx/compose/material3/cb$f;->h:Landroidx/compose/material3/b8;

    .line 17
    iput-object p10, p0, Landroidx/compose/material3/cb$f;->i:Landroidx/compose/material3/xw;

    .line 19
    iput-object p11, p0, Landroidx/compose/material3/cb$f;->j:Landroidx/compose/material3/u7;

    .line 21
    iput-object p12, p0, Landroidx/compose/material3/cb$f;->k:Landroidx/compose/ui/focus/k0;

    .line 23
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 26
    return-void
.end method


# virtual methods
.method public final d(ILandroidx/compose/runtime/h0;I)V
    .locals 13
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move-object v11, p2

    .line 2
    and-int/lit8 v1, p3, 0x6

    .line 4
    if-nez v1, :cond_1

    .line 6
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 12
    const/4 v1, 0x4

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v1, 0x2

    .line 15
    :goto_0
    or-int v1, p3, v1

    .line 17
    goto :goto_1

    .line 18
    :cond_1
    move/from16 v1, p3

    .line 20
    :goto_1
    and-int/lit8 v2, v1, 0x13

    .line 22
    const/16 v3, 0x12

    .line 24
    if-eq v2, v3, :cond_2

    .line 26
    const/4 v2, 0x1

    .line 27
    goto :goto_2

    .line 28
    :cond_2
    const/4 v2, 0x0

    .line 29
    :goto_2
    and-int/lit8 v3, v1, 0x1

    .line 31
    invoke-interface {p2, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_7

    .line 37
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 40
    move-result v2

    .line 41
    if-eqz v2, :cond_3

    .line 43
    const-string v2, "androidx.compose.material3.SwitchableDateEntryContent.<anonymous> (DateRangePicker.kt:721)"

    .line 45
    const v3, -0x2e1fae41

    .line 48
    const/4 v4, -0x1

    .line 49
    invoke-static {v3, v1, v4, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 52
    :cond_3
    sget-object v1, Landroidx/compose/material3/hd;->b:Landroidx/compose/material3/hd$a;

    .line 54
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    invoke-static {}, Landroidx/compose/material3/hd;->b()I

    .line 60
    move-result v1

    .line 61
    if-ne p1, v1, :cond_4

    .line 63
    const v0, -0x24ed1556

    .line 66
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 69
    iget-object v0, p0, Landroidx/compose/material3/cb$f;->a:Ljava/lang/Long;

    .line 71
    iget-object v1, p0, Landroidx/compose/material3/cb$f;->b:Ljava/lang/Long;

    .line 73
    iget-wide v2, p0, Landroidx/compose/material3/cb$f;->c:J

    .line 75
    iget-object v4, p0, Landroidx/compose/material3/cb$f;->d:Lkotlin/jvm/functions/Function2;

    .line 77
    iget-object v5, p0, Landroidx/compose/material3/cb$f;->e:Lkotlin/jvm/functions/Function1;

    .line 79
    iget-object v6, p0, Landroidx/compose/material3/cb$f;->f:Landroidx/compose/material3/internal/h1;

    .line 81
    iget-object v7, p0, Landroidx/compose/material3/cb$f;->g:Lkotlin/ranges/IntRange;

    .line 83
    iget-object v8, p0, Landroidx/compose/material3/cb$f;->h:Landroidx/compose/material3/b8;

    .line 85
    iget-object v9, p0, Landroidx/compose/material3/cb$f;->i:Landroidx/compose/material3/xw;

    .line 87
    iget-object v10, p0, Landroidx/compose/material3/cb$f;->j:Landroidx/compose/material3/u7;

    .line 89
    const/4 v12, 0x0

    .line 90
    invoke-static/range {v0 .. v12}, Landroidx/compose/material3/cb;->t(Ljava/lang/Long;Ljava/lang/Long;JLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/h1;Lkotlin/ranges/IntRange;Landroidx/compose/material3/b8;Landroidx/compose/material3/xw;Landroidx/compose/material3/u7;Landroidx/compose/runtime/h0;I)V

    .line 93
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->J()V

    .line 96
    goto :goto_3

    .line 97
    :cond_4
    invoke-static {}, Landroidx/compose/material3/hd;->a()I

    .line 100
    move-result v1

    .line 101
    if-ne p1, v1, :cond_5

    .line 103
    const v0, -0x24ecc208

    .line 106
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 109
    iget-object v0, p0, Landroidx/compose/material3/cb$f;->a:Ljava/lang/Long;

    .line 111
    iget-object v1, p0, Landroidx/compose/material3/cb$f;->b:Ljava/lang/Long;

    .line 113
    iget-object v2, p0, Landroidx/compose/material3/cb$f;->d:Lkotlin/jvm/functions/Function2;

    .line 115
    iget-object v3, p0, Landroidx/compose/material3/cb$f;->f:Landroidx/compose/material3/internal/h1;

    .line 117
    iget-object v4, p0, Landroidx/compose/material3/cb$f;->g:Lkotlin/ranges/IntRange;

    .line 119
    iget-object v5, p0, Landroidx/compose/material3/cb$f;->h:Landroidx/compose/material3/b8;

    .line 121
    iget-object v6, p0, Landroidx/compose/material3/cb$f;->i:Landroidx/compose/material3/xw;

    .line 123
    iget-object v7, p0, Landroidx/compose/material3/cb$f;->j:Landroidx/compose/material3/u7;

    .line 125
    iget-object v8, p0, Landroidx/compose/material3/cb$f;->k:Landroidx/compose/ui/focus/k0;

    .line 127
    const/4 v10, 0x0

    .line 128
    move-object v9, v11

    .line 129
    invoke-static/range {v0 .. v10}, Landroidx/compose/material3/ka;->d(Ljava/lang/Long;Ljava/lang/Long;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/internal/h1;Lkotlin/ranges/IntRange;Landroidx/compose/material3/b8;Landroidx/compose/material3/xw;Landroidx/compose/material3/u7;Landroidx/compose/ui/focus/k0;Landroidx/compose/runtime/h0;I)V

    .line 132
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->J()V

    .line 135
    goto :goto_3

    .line 136
    :cond_5
    const v0, -0x78a3785d

    .line 139
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 142
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->J()V

    .line 145
    :goto_3
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 148
    move-result v0

    .line 149
    if-eqz v0, :cond_6

    .line 151
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 154
    :cond_6
    return-void

    .line 155
    :cond_7
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->E()V

    .line 158
    return-void
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/material3/hd;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/material3/hd;->i()I

    .line 6
    move-result p1

    .line 7
    check-cast p2, Landroidx/compose/runtime/h0;

    .line 9
    check-cast p3, Ljava/lang/Number;

    .line 11
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 14
    move-result p3

    .line 15
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material3/cb$f;->d(ILandroidx/compose/runtime/h0;I)V

    .line 18
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    return-object p1
.end method
