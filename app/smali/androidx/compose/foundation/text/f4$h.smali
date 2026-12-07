.class final Landroidx/compose/foundation/text/f4$h;
.super Ljava/lang/Object;
.source "CoreTextField.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/f4;->g0(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/s5;Landroidx/compose/foundation/text/selection/s4;)Landroidx/compose/ui/g0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/ui/input/key/c;",
        "Ljava/lang/Boolean;",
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
.field final synthetic a:Landroidx/compose/foundation/text/s5;

.field final synthetic b:Landroidx/compose/foundation/text/selection/s4;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/s5;Landroidx/compose/foundation/text/selection/s4;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/f4$h;->a:Landroidx/compose/foundation/text/s5;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/text/f4$h;->b:Landroidx/compose/foundation/text/selection/s4;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public final d(Landroid/view/KeyEvent;)Ljava/lang/Boolean;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/f4$h;->a:Landroidx/compose/foundation/text/s5;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/s5;->g()Landroidx/compose/foundation/text/n4;

    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Landroidx/compose/foundation/text/n4;->Selection:Landroidx/compose/foundation/text/n4;

    .line 9
    if-ne v0, v1, :cond_0

    .line 11
    invoke-static {p1}, Landroidx/compose/foundation/text/c5;->a(Landroid/view/KeyEvent;)Z

    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 17
    iget-object p1, p0, Landroidx/compose/foundation/text/f4$h;->b:Landroidx/compose/foundation/text/selection/s4;

    .line 19
    const/4 v0, 0x0

    .line 20
    const/4 v1, 0x1

    .line 21
    invoke-static {p1, v0, v1, v0}, Landroidx/compose/foundation/text/selection/s4;->L(Landroidx/compose/foundation/text/selection/s4;Lo0/g;ILjava/lang/Object;)V

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v1, 0x0

    .line 26
    :goto_0
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/input/key/c;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/ui/input/key/c;->h()Landroid/view/KeyEvent;

    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/f4$h;->d(Landroid/view/KeyEvent;)Ljava/lang/Boolean;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
