.class final Landroidx/compose/ui/platform/l1$d;
.super Lkotlin/jvm/internal/Lambda;
.source "ComposeViewContext.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/platform/l1;-><init>(Landroidx/compose/ui/platform/l1;Landroid/view/View;Landroidx/compose/runtime/m0;Landroidx/lifecycle/o0;Landroidx/savedstate/m;Landroidx/lifecycle/o2;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function0<",
        "Landroidx/compose/ui/platform/t1;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Landroidx/compose/ui/platform/t1;",
        "d",
        "()Landroidx/compose/ui/platform/t1;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/ui/platform/l1;


# direct methods
.method constructor <init>(Landroidx/compose/ui/platform/l1;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/l1$d;->b:Landroidx/compose/ui/platform/l1;

    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    return-void
.end method


# virtual methods
.method public final d()Landroidx/compose/ui/platform/t1;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l1$d;->b:Landroidx/compose/ui/platform/l1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/platform/l1;->t()J

    .line 6
    move-result-wide v0

    .line 7
    sget-object v2, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 9
    invoke-static {v2, v0, v1}, Landroidx/compose/foundation/h;->a(Landroidx/compose/ui/unit/v$a;J)Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    iget-object v0, p0, Landroidx/compose/ui/platform/l1$d;->b:Landroidx/compose/ui/platform/l1;

    .line 17
    invoke-virtual {v0}, Landroidx/compose/ui/platform/l1;->v()Landroid/view/View;

    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0}, Landroidx/compose/ui/platform/s0;->a(Landroid/view/View;)Landroidx/compose/ui/platform/t1;

    .line 24
    move-result-object v0

    .line 25
    return-object v0

    .line 26
    :cond_0
    sget-object v0, Landroidx/compose/ui/platform/t1;->c:Landroidx/compose/ui/platform/t1$a;

    .line 28
    iget-object v1, p0, Landroidx/compose/ui/platform/l1$d;->b:Landroidx/compose/ui/platform/l1;

    .line 30
    invoke-virtual {v1}, Landroidx/compose/ui/platform/l1;->t()J

    .line 33
    move-result-wide v1

    .line 34
    iget-object v3, p0, Landroidx/compose/ui/platform/l1$d;->b:Landroidx/compose/ui/platform/l1;

    .line 36
    invoke-virtual {v3}, Landroidx/compose/ui/platform/l1;->v()Landroid/view/View;

    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 43
    move-result-object v3

    .line 44
    invoke-static {v3}, Landroidx/compose/ui/unit/a;->a(Landroid/content/Context;)Landroidx/compose/ui/unit/e;

    .line 47
    move-result-object v3

    .line 48
    invoke-virtual {v0, v1, v2, v3}, Landroidx/compose/ui/platform/t1$a;->b(JLandroidx/compose/ui/unit/e;)Landroidx/compose/ui/platform/t1;

    .line 51
    move-result-object v0

    .line 52
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/platform/l1$d;->d()Landroidx/compose/ui/platform/t1;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
