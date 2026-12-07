.class final Landroidx/compose/material3/l9$s;
.super Ljava/lang/Object;
.source "DatePicker.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function4;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/l9;->o0(Ljava/lang/Long;JILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/h1;Lkotlin/ranges/IntRange;Landroidx/compose/material3/b8;Landroidx/compose/material3/xw;Landroidx/compose/material3/u7;Landroidx/compose/ui/focus/k0;Landroidx/compose/runtime/h0;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function4<",
        "Landroidx/compose/animation/k;",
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

.field final synthetic b:J

.field final synthetic c:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic d:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic e:Landroidx/compose/material3/internal/h1;

.field final synthetic f:Lkotlin/ranges/IntRange;

.field final synthetic g:Landroidx/compose/material3/b8;

.field final synthetic h:Landroidx/compose/material3/xw;

.field final synthetic i:Landroidx/compose/material3/u7;

.field final synthetic j:Landroidx/compose/ui/focus/k0;


# direct methods
.method constructor <init>(Ljava/lang/Long;JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/h1;Lkotlin/ranges/IntRange;Landroidx/compose/material3/b8;Landroidx/compose/material3/xw;Landroidx/compose/material3/u7;Landroidx/compose/ui/focus/k0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Long;",
            "J",
            "Lkotlin/jvm/functions/Function1<",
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
    iput-object p1, p0, Landroidx/compose/material3/l9$s;->a:Ljava/lang/Long;

    .line 3
    iput-wide p2, p0, Landroidx/compose/material3/l9$s;->b:J

    .line 5
    iput-object p4, p0, Landroidx/compose/material3/l9$s;->c:Lkotlin/jvm/functions/Function1;

    .line 7
    iput-object p5, p0, Landroidx/compose/material3/l9$s;->d:Lkotlin/jvm/functions/Function1;

    .line 9
    iput-object p6, p0, Landroidx/compose/material3/l9$s;->e:Landroidx/compose/material3/internal/h1;

    .line 11
    iput-object p7, p0, Landroidx/compose/material3/l9$s;->f:Lkotlin/ranges/IntRange;

    .line 13
    iput-object p8, p0, Landroidx/compose/material3/l9$s;->g:Landroidx/compose/material3/b8;

    .line 15
    iput-object p9, p0, Landroidx/compose/material3/l9$s;->h:Landroidx/compose/material3/xw;

    .line 17
    iput-object p10, p0, Landroidx/compose/material3/l9$s;->i:Landroidx/compose/material3/u7;

    .line 19
    iput-object p11, p0, Landroidx/compose/material3/l9$s;->j:Landroidx/compose/ui/focus/k0;

    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 24
    return-void
.end method


# virtual methods
.method public bridge synthetic H(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/animation/k;

    .line 3
    check-cast p2, Landroidx/compose/material3/hd;

    .line 5
    invoke-virtual {p2}, Landroidx/compose/material3/hd;->i()I

    .line 8
    move-result p2

    .line 9
    check-cast p3, Landroidx/compose/runtime/h0;

    .line 11
    check-cast p4, Ljava/lang/Number;

    .line 13
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 16
    move-result p4

    .line 17
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/compose/material3/l9$s;->d(Landroidx/compose/animation/k;ILandroidx/compose/runtime/h0;I)V

    .line 20
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    return-object p1
.end method

.method public final d(Landroidx/compose/animation/k;ILandroidx/compose/runtime/h0;I)V
    .locals 12
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move-object v10, p3

    .line 2
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 5
    move-result v1

    .line 6
    if-eqz v1, :cond_0

    .line 8
    const-string v1, "androidx.compose.material3.SwitchableDateEntryContent.<anonymous> (DatePicker.kt:1498)"

    .line 10
    const v2, 0x6d9548fb

    .line 13
    const/4 v3, -0x1

    .line 14
    move/from16 v4, p4

    .line 16
    invoke-static {v2, v4, v3, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 19
    :cond_0
    sget-object v1, Landroidx/compose/material3/hd;->b:Landroidx/compose/material3/hd$a;

    .line 21
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    invoke-static {}, Landroidx/compose/material3/hd;->b()I

    .line 27
    move-result v1

    .line 28
    if-ne p2, v1, :cond_1

    .line 30
    const v0, 0x5d670292

    .line 33
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 36
    iget-object v0, p0, Landroidx/compose/material3/l9$s;->a:Ljava/lang/Long;

    .line 38
    iget-wide v1, p0, Landroidx/compose/material3/l9$s;->b:J

    .line 40
    iget-object v3, p0, Landroidx/compose/material3/l9$s;->c:Lkotlin/jvm/functions/Function1;

    .line 42
    iget-object v4, p0, Landroidx/compose/material3/l9$s;->d:Lkotlin/jvm/functions/Function1;

    .line 44
    iget-object v5, p0, Landroidx/compose/material3/l9$s;->e:Landroidx/compose/material3/internal/h1;

    .line 46
    iget-object v6, p0, Landroidx/compose/material3/l9$s;->f:Lkotlin/ranges/IntRange;

    .line 48
    iget-object v7, p0, Landroidx/compose/material3/l9$s;->g:Landroidx/compose/material3/b8;

    .line 50
    iget-object v8, p0, Landroidx/compose/material3/l9$s;->h:Landroidx/compose/material3/xw;

    .line 52
    iget-object v9, p0, Landroidx/compose/material3/l9$s;->i:Landroidx/compose/material3/u7;

    .line 54
    const/4 v11, 0x0

    .line 55
    invoke-static/range {v0 .. v11}, Landroidx/compose/material3/l9;->H0(Ljava/lang/Long;JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/h1;Lkotlin/ranges/IntRange;Landroidx/compose/material3/b8;Landroidx/compose/material3/xw;Landroidx/compose/material3/u7;Landroidx/compose/runtime/h0;I)V

    .line 58
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->J()V

    .line 61
    goto :goto_0

    .line 62
    :cond_1
    invoke-static {}, Landroidx/compose/material3/hd;->a()I

    .line 65
    move-result v1

    .line 66
    if-ne p2, v1, :cond_2

    .line 68
    const v0, 0x5d674b60

    .line 71
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 74
    iget-object v0, p0, Landroidx/compose/material3/l9$s;->a:Ljava/lang/Long;

    .line 76
    iget-object v1, p0, Landroidx/compose/material3/l9$s;->c:Lkotlin/jvm/functions/Function1;

    .line 78
    iget-object v2, p0, Landroidx/compose/material3/l9$s;->e:Landroidx/compose/material3/internal/h1;

    .line 80
    iget-object v3, p0, Landroidx/compose/material3/l9$s;->f:Lkotlin/ranges/IntRange;

    .line 82
    iget-object v4, p0, Landroidx/compose/material3/l9$s;->g:Landroidx/compose/material3/b8;

    .line 84
    iget-object v5, p0, Landroidx/compose/material3/l9$s;->h:Landroidx/compose/material3/xw;

    .line 86
    iget-object v6, p0, Landroidx/compose/material3/l9$s;->i:Landroidx/compose/material3/u7;

    .line 88
    iget-object v7, p0, Landroidx/compose/material3/l9$s;->j:Landroidx/compose/ui/focus/k0;

    .line 90
    const/4 v9, 0x0

    .line 91
    move-object v8, v10

    .line 92
    invoke-static/range {v0 .. v9}, Landroidx/compose/material3/q7;->g(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/h1;Lkotlin/ranges/IntRange;Landroidx/compose/material3/b8;Landroidx/compose/material3/xw;Landroidx/compose/material3/u7;Landroidx/compose/ui/focus/k0;Landroidx/compose/runtime/h0;I)V

    .line 95
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->J()V

    .line 98
    goto :goto_0

    .line 99
    :cond_2
    const v0, 0x4f88ebe7

    .line 102
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 105
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->J()V

    .line 108
    :goto_0
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 111
    move-result v0

    .line 112
    if-eqz v0, :cond_3

    .line 114
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 117
    :cond_3
    return-void
.end method
