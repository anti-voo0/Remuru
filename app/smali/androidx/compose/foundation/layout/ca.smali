.class final Landroidx/compose/foundation/layout/ca;
.super Landroidx/compose/foundation/layout/s6;
.source "WindowInsetsPadding.android.kt"

# interfaces
.implements Landroidx/compose/ui/node/g0;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u000e\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u0002B \u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0002\u0008\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\r\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000cJ!\u0010\u000e\u001a\u00020\n2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0004\u0008\u000e\u0010\tR\'\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0002\u0008\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010R$\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0011\u0010\u0012\u001a\u0004\u0008\u0013\u0010\u0014\"\u0004\u0008\u0015\u0010\u0016\u00a8\u0006\u0018"
    }
    d2 = {
        "Landroidx/compose/foundation/layout/ca;",
        "Landroidx/compose/foundation/layout/s6;",
        "Landroidx/compose/ui/node/g0;",
        "Lkotlin/Function1;",
        "Landroidx/compose/foundation/layout/xa;",
        "Landroidx/compose/foundation/layout/qa;",
        "Lkotlin/ExtensionFunctionType;",
        "insetsGetter",
        "<init>",
        "(Lkotlin/jvm/functions/Function1;)V",
        "",
        "Pb",
        "()V",
        "Qb",
        "vc",
        "u",
        "Lkotlin/jvm/functions/Function1;",
        "v",
        "Landroidx/compose/foundation/layout/xa;",
        "tc",
        "()Landroidx/compose/foundation/layout/xa;",
        "uc",
        "(Landroidx/compose/foundation/layout/xa;)V",
        "windowInsetsHolder",
        "foundation-layout"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private u:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/layout/xa;",
            "+",
            "Landroidx/compose/foundation/layout/qa;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private v:Landroidx/compose/foundation/layout/xa;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/layout/xa;",
            "+",
            "Landroidx/compose/foundation/layout/qa;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/foundation/layout/ya;->a()Landroidx/compose/foundation/layout/qa;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Landroidx/compose/foundation/layout/s6;-><init>(Landroidx/compose/foundation/layout/qa;)V

    .line 8
    iput-object p1, p0, Landroidx/compose/foundation/layout/ca;->u:Lkotlin/jvm/functions/Function1;

    .line 10
    return-void
.end method


# virtual methods
.method public Pb()V
    .locals 2

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/node/l;->a(Landroidx/compose/ui/node/j;)Landroid/view/View;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/foundation/layout/xa;->y:Landroidx/compose/foundation/layout/xa$a;

    .line 7
    invoke-virtual {v1, v0}, Landroidx/compose/foundation/layout/xa$a;->f(Landroid/view/View;)Landroidx/compose/foundation/layout/xa;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1, v0}, Landroidx/compose/foundation/layout/xa;->A(Landroid/view/View;)V

    .line 14
    iget-object v0, p0, Landroidx/compose/foundation/layout/ca;->u:Lkotlin/jvm/functions/Function1;

    .line 16
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Landroidx/compose/foundation/layout/qa;

    .line 22
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/layout/s6;->sc(Landroidx/compose/foundation/layout/qa;)V

    .line 25
    iput-object v1, p0, Landroidx/compose/foundation/layout/ca;->v:Landroidx/compose/foundation/layout/xa;

    .line 27
    invoke-super {p0}, Landroidx/compose/foundation/layout/n6;->Pb()V

    .line 30
    return-void
.end method

.method public Qb()V
    .locals 2

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/node/l;->a(Landroidx/compose/ui/node/j;)Landroid/view/View;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/layout/ca;->v:Landroidx/compose/foundation/layout/xa;

    .line 7
    if-eqz v1, :cond_0

    .line 9
    invoke-virtual {v1, v0}, Landroidx/compose/foundation/layout/xa;->c(Landroid/view/View;)V

    .line 12
    :cond_0
    invoke-super {p0}, Landroidx/compose/foundation/layout/n6;->Qb()V

    .line 15
    return-void
.end method

.method public final tc()Landroidx/compose/foundation/layout/xa;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/ca;->v:Landroidx/compose/foundation/layout/xa;

    .line 3
    return-object v0
.end method

.method public final uc(Landroidx/compose/foundation/layout/xa;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/layout/xa;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/layout/ca;->v:Landroidx/compose/foundation/layout/xa;

    .line 3
    return-void
.end method

.method public final vc(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/layout/xa;",
            "+",
            "Landroidx/compose/foundation/layout/qa;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/ca;->u:Lkotlin/jvm/functions/Function1;

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput-object p1, p0, Landroidx/compose/foundation/layout/ca;->u:Lkotlin/jvm/functions/Function1;

    .line 7
    iget-object v0, p0, Landroidx/compose/foundation/layout/ca;->v:Landroidx/compose/foundation/layout/xa;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Landroidx/compose/foundation/layout/qa;

    .line 17
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/layout/s6;->sc(Landroidx/compose/foundation/layout/qa;)V

    .line 20
    :cond_0
    return-void
.end method
