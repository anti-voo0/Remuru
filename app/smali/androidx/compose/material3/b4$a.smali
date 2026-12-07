.class final Landroidx/compose/material3/b4$a;
.super Ljava/lang/Object;
.source "Button.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/b4;->g(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/s3;Landroidx/compose/material3/u3;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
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
.field final synthetic a:J

.field final synthetic b:Landroidx/compose/foundation/layout/g8;

.field final synthetic c:Lkotlin/jvm/functions/Function3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function3<",
            "Landroidx/compose/foundation/layout/f9;",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(JLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Landroidx/compose/foundation/layout/g8;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/f9;",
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
    iput-wide p1, p0, Landroidx/compose/material3/b4$a;->a:J

    .line 3
    iput-object p3, p0, Landroidx/compose/material3/b4$a;->b:Landroidx/compose/foundation/layout/g8;

    .line 5
    iput-object p4, p0, Landroidx/compose/material3/b4$a;->c:Lkotlin/jvm/functions/Function3;

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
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
    if-eqz v0, :cond_3

    .line 18
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    const/4 v0, -0x1

    .line 25
    const-string v1, "androidx.compose.material3.Button.<anonymous> (Button.kt:138)"

    .line 27
    const v3, -0x1fed37a5

    .line 30
    invoke-static {v3, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 33
    :cond_1
    iget-wide v4, p0, Landroidx/compose/material3/b4$a;->a:J

    .line 35
    sget-object p2, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 37
    const/4 v0, 0x6

    .line 38
    invoke-virtual {p2, p1, v0}, Landroidx/compose/material3/qj;->e(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/ka0;

    .line 41
    move-result-object p2

    .line 42
    invoke-virtual {p2}, Landroidx/compose/material3/ka0;->w()Landroidx/compose/ui/text/v4;

    .line 45
    move-result-object v6

    .line 46
    new-instance p2, Landroidx/compose/material3/b4$a$a;

    .line 48
    iget-object v0, p0, Landroidx/compose/material3/b4$a;->b:Landroidx/compose/foundation/layout/g8;

    .line 50
    iget-object v1, p0, Landroidx/compose/material3/b4$a;->c:Lkotlin/jvm/functions/Function3;

    .line 52
    invoke-direct {p2, v0, v1}, Landroidx/compose/material3/b4$a$a;-><init>(Landroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;)V

    .line 55
    const/16 v0, 0x36

    .line 57
    const v1, 0x18e49c83

    .line 60
    invoke-static {v1, v2, p2, p1, v0}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 63
    move-result-object v7

    .line 64
    const/16 v9, 0x180

    .line 66
    move-object v8, p1

    .line 67
    invoke-static/range {v4 .. v9}, Landroidx/compose/material3/internal/k3;->b(JLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 70
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 73
    move-result p1

    .line 74
    if-eqz p1, :cond_2

    .line 76
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 79
    :cond_2
    return-void

    .line 80
    :cond_3
    move-object v8, p1

    .line 81
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->E()V

    .line 84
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/b4$a;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
