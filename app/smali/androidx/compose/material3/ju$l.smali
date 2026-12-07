.class final Landroidx/compose/material3/ju$l;
.super Ljava/lang/Object;
.source "SearchBar.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/ju;->p(Landroidx/compose/foundation/text/input/q;Landroidx/compose/material3/xv;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/input/c;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;III)V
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
.field final synthetic a:Landroidx/compose/material3/j40;

.field final synthetic b:Z

.field final synthetic c:Landroidx/compose/ui/graphics/j5;

.field final synthetic d:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/material3/j40;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/runtime/d9;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/j40;",
            "Z",
            "Landroidx/compose/ui/graphics/j5;",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/ju$l;->a:Landroidx/compose/material3/j40;

    .line 3
    iput-boolean p2, p0, Landroidx/compose/material3/ju$l;->b:Z

    .line 5
    iput-object p3, p0, Landroidx/compose/material3/ju$l;->c:Landroidx/compose/ui/graphics/j5;

    .line 7
    iput-object p4, p0, Landroidx/compose/material3/ju$l;->d:Landroidx/compose/runtime/d9;

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
    .locals 11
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
    const/4 v2, 0x0

    .line 5
    if-eq v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, v2

    .line 10
    :goto_0
    and-int/lit8 v1, p2, 0x1

    .line 12
    invoke-interface {p1, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_3

    .line 18
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    const-string v0, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous> (SearchBar.kt:1403)"

    .line 26
    const v1, 0x596eed32

    .line 29
    const/4 v3, -0x1

    .line 30
    invoke-static {v1, p2, v3, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 33
    :cond_1
    iget-object p2, p0, Landroidx/compose/material3/ju$l;->a:Landroidx/compose/material3/j40;

    .line 35
    iget-boolean v0, p0, Landroidx/compose/material3/ju$l;->b:Z

    .line 37
    iget-object v1, p0, Landroidx/compose/material3/ju$l;->d:Landroidx/compose/runtime/d9;

    .line 39
    invoke-static {v1}, Landroidx/compose/material3/ju;->G(Landroidx/compose/runtime/d9;)Z

    .line 42
    move-result v1

    .line 43
    invoke-virtual {p2, v0, v2, v1}, Landroidx/compose/material3/j40;->b(ZZZ)J

    .line 46
    move-result-wide v3

    .line 47
    sget-object p2, Lc0/h1;->FastEffects:Lc0/h1;

    .line 49
    const/4 v0, 0x6

    .line 50
    invoke-static {p2, p1, v0}, Landroidx/compose/material3/jm;->b(Lc0/h1;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;

    .line 53
    move-result-object v5

    .line 54
    const/4 v6, 0x0

    .line 55
    const/4 v7, 0x0

    .line 56
    const/4 v9, 0x0

    .line 57
    const/16 v10, 0xc

    .line 59
    move-object v8, p1

    .line 60
    invoke-static/range {v3 .. v10}, Landroidx/compose/animation/i2;->c(JLandroidx/compose/animation/core/n;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;

    .line 63
    move-result-object p1

    .line 64
    sget-object p2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 66
    new-instance v0, Landroidx/compose/material3/ju$l$a;

    .line 68
    invoke-direct {v0, p1}, Landroidx/compose/material3/ju$l$a;-><init>(Ljava/lang/Object;)V

    .line 71
    new-instance p1, Landroidx/compose/material3/nv$s;

    .line 73
    invoke-direct {p1, v0}, Landroidx/compose/material3/nv$s;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 76
    iget-object v0, p0, Landroidx/compose/material3/ju$l;->c:Landroidx/compose/ui/graphics/j5;

    .line 78
    invoke-static {p2, p1, v0}, Landroidx/compose/material3/internal/b4;->O(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/o2;Landroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;

    .line 81
    move-result-object p1

    .line 82
    invoke-static {p1, v8, v2}, Landroidx/compose/foundation/layout/c0;->b(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)V

    .line 85
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 88
    move-result p1

    .line 89
    if-eqz p1, :cond_2

    .line 91
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 94
    :cond_2
    return-void

    .line 95
    :cond_3
    move-object v8, p1

    .line 96
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->E()V

    .line 99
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/ju$l;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
