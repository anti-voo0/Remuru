.class final Landroidx/compose/material3/k10$b$a;
.super Ljava/lang/Object;
.source "Snackbar.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/k10$b;->d(Landroidx/compose/runtime/h0;I)V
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
.field final synthetic a:Z

.field final synthetic b:Lkotlin/jvm/functions/Function2;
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

.field final synthetic c:Lkotlin/jvm/functions/Function2;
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

.field final synthetic e:Landroidx/compose/ui/text/v4;

.field final synthetic f:J

.field final synthetic g:J


# direct methods
.method constructor <init>(ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;JJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/text/v4;",
            "JJ)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/material3/k10$b$a;->a:Z

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/k10$b$a;->b:Lkotlin/jvm/functions/Function2;

    .line 5
    iput-object p3, p0, Landroidx/compose/material3/k10$b$a;->c:Lkotlin/jvm/functions/Function2;

    .line 7
    iput-object p4, p0, Landroidx/compose/material3/k10$b$a;->d:Lkotlin/jvm/functions/Function2;

    .line 9
    iput-object p5, p0, Landroidx/compose/material3/k10$b$a;->e:Landroidx/compose/ui/text/v4;

    .line 11
    iput-wide p6, p0, Landroidx/compose/material3/k10$b$a;->f:J

    .line 13
    iput-wide p8, p0, Landroidx/compose/material3/k10$b$a;->g:J

    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 18
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
    .locals 10
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v1, p2, 0x3

    .line 3
    const/4 v2, 0x2

    .line 4
    if-eq v1, v2, :cond_0

    .line 6
    const/4 v1, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v1, 0x0

    .line 9
    :goto_0
    and-int/lit8 v2, p2, 0x1

    .line 11
    invoke-interface {p1, v1, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_4

    .line 17
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_1

    .line 23
    const-string v1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:121)"

    .line 25
    const v2, 0x39cbc4b1

    .line 28
    const/4 v3, -0x1

    .line 29
    invoke-static {v2, p2, v3, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 32
    :cond_1
    iget-boolean v0, p0, Landroidx/compose/material3/k10$b$a;->a:Z

    .line 34
    if-eqz v0, :cond_2

    .line 36
    iget-object v0, p0, Landroidx/compose/material3/k10$b$a;->b:Lkotlin/jvm/functions/Function2;

    .line 38
    if-eqz v0, :cond_2

    .line 40
    const v0, -0xa129650

    .line 43
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 46
    iget-object v0, p0, Landroidx/compose/material3/k10$b$a;->c:Lkotlin/jvm/functions/Function2;

    .line 48
    iget-object v1, p0, Landroidx/compose/material3/k10$b$a;->b:Lkotlin/jvm/functions/Function2;

    .line 50
    iget-object v2, p0, Landroidx/compose/material3/k10$b$a;->d:Lkotlin/jvm/functions/Function2;

    .line 52
    iget-object v3, p0, Landroidx/compose/material3/k10$b$a;->e:Landroidx/compose/ui/text/v4;

    .line 54
    iget-wide v4, p0, Landroidx/compose/material3/k10$b$a;->f:J

    .line 56
    iget-wide v6, p0, Landroidx/compose/material3/k10$b$a;->g:J

    .line 58
    const/4 v9, 0x0

    .line 59
    move-object v8, p1

    .line 60
    invoke-static/range {v0 .. v9}, Landroidx/compose/material3/k10;->m(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;JJLandroidx/compose/runtime/h0;I)V

    .line 63
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->J()V

    .line 66
    goto :goto_1

    .line 67
    :cond_2
    const v0, -0xa1260e1

    .line 70
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 73
    iget-object v0, p0, Landroidx/compose/material3/k10$b$a;->c:Lkotlin/jvm/functions/Function2;

    .line 75
    iget-object v1, p0, Landroidx/compose/material3/k10$b$a;->b:Lkotlin/jvm/functions/Function2;

    .line 77
    iget-object v2, p0, Landroidx/compose/material3/k10$b$a;->d:Lkotlin/jvm/functions/Function2;

    .line 79
    iget-object v3, p0, Landroidx/compose/material3/k10$b$a;->e:Landroidx/compose/ui/text/v4;

    .line 81
    iget-wide v4, p0, Landroidx/compose/material3/k10$b$a;->f:J

    .line 83
    iget-wide v6, p0, Landroidx/compose/material3/k10$b$a;->g:J

    .line 85
    const/4 v9, 0x0

    .line 86
    move-object v8, p1

    .line 87
    invoke-static/range {v0 .. v9}, Landroidx/compose/material3/k10;->n(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;JJLandroidx/compose/runtime/h0;I)V

    .line 90
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->J()V

    .line 93
    :goto_1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 96
    move-result v0

    .line 97
    if-eqz v0, :cond_3

    .line 99
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 102
    :cond_3
    return-void

    .line 103
    :cond_4
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 106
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/k10$b$a;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
