.class final Landroidx/compose/material/yo$b;
.super Ljava/lang/Object;
.source "TextFieldImpl.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material/yo;->f(Landroidx/compose/material/wp;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/input/j1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/foundation/layout/g8;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/zn;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function3<",
        "Landroidx/compose/material/cc;",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Landroidx/compose/ui/graphics/h2;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/material/zn;

.field final synthetic b:Z

.field final synthetic c:Z

.field final synthetic d:Landroidx/compose/foundation/interaction/h;


# direct methods
.method constructor <init>(Landroidx/compose/material/zn;ZZLandroidx/compose/foundation/interaction/h;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material/yo$b;->a:Landroidx/compose/material/zn;

    .line 3
    iput-boolean p2, p0, Landroidx/compose/material/yo$b;->b:Z

    .line 5
    iput-boolean p3, p0, Landroidx/compose/material/yo$b;->c:Z

    .line 7
    iput-object p4, p0, Landroidx/compose/material/yo$b;->d:Landroidx/compose/foundation/interaction/h;

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/material/cc;Landroidx/compose/runtime/h0;I)J
    .locals 9
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0xf41
        key = 0x54d35da5
        startOffset = 0xde0
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    const v0, 0x54d35da5

    .line 4
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    const/4 v1, -0x1

    .line 14
    const-string v2, "androidx.compose.material.CommonDecorationBox.<anonymous> (TextFieldImpl.kt:95)"

    .line 16
    invoke-static {v0, p3, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 19
    :cond_0
    iget-object v3, p0, Landroidx/compose/material/yo$b;->a:Landroidx/compose/material/zn;

    .line 21
    iget-boolean v4, p0, Landroidx/compose/material/yo$b;->b:Z

    .line 23
    sget-object p3, Landroidx/compose/material/cc;->UnfocusedEmpty:Landroidx/compose/material/cc;

    .line 25
    if-ne p1, p3, :cond_1

    .line 27
    const/4 p1, 0x0

    .line 28
    :goto_0
    move v5, p1

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    iget-boolean p1, p0, Landroidx/compose/material/yo$b;->c:Z

    .line 32
    goto :goto_0

    .line 33
    :goto_1
    iget-object v6, p0, Landroidx/compose/material/yo$b;->d:Landroidx/compose/foundation/interaction/h;

    .line 35
    const/4 v8, 0x0

    .line 36
    move-object v7, p2

    .line 37
    invoke-interface/range {v3 .. v8}, Landroidx/compose/material/zn;->h(ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 40
    move-result-object p1

    .line 41
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 44
    move-result-object p1

    .line 45
    check-cast p1, Landroidx/compose/ui/graphics/h2;

    .line 47
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 50
    move-result-wide p1

    .line 51
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 54
    move-result p3

    .line 55
    if-eqz p3, :cond_2

    .line 57
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 60
    :cond_2
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->J()V

    .line 63
    return-wide p1
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/material/cc;

    .line 3
    check-cast p2, Landroidx/compose/runtime/h0;

    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    move-result p3

    .line 11
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material/yo$b;->d(Landroidx/compose/material/cc;Landroidx/compose/runtime/h0;I)J

    .line 14
    move-result-wide p1

    .line 15
    invoke-static {p1, p2}, Landroidx/compose/ui/graphics/h2;->n(J)Landroidx/compose/ui/graphics/h2;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method
