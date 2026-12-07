.class public final Landroidx/compose/ui/platform/j0;
.super Ljava/lang/Object;
.source "AndroidTextToolbar.android.kt"

# interfaces
.implements Landroidx/compose/ui/platform/b5;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005Jg\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00082\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00082\u000e\u0010\u000c\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00082\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00082\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010JW\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00082\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00082\u000e\u0010\u000c\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00082\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u001bR$\u0010\"\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d8\u0016@RX\u0096\u000e\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u001f\u001a\u0004\u0008 \u0010!\u00a8\u0006#"
    }
    d2 = {
        "Landroidx/compose/ui/platform/j0;",
        "Landroidx/compose/ui/platform/b5;",
        "Landroid/view/View;",
        "view",
        "<init>",
        "(Landroid/view/View;)V",
        "Lo0/j;",
        "rect",
        "Lkotlin/Function0;",
        "",
        "onCopyRequested",
        "onPasteRequested",
        "onCutRequested",
        "onSelectAllRequested",
        "onAutofillRequested",
        "d",
        "(Lo0/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V",
        "b",
        "(Lo0/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V",
        "c",
        "()V",
        "a",
        "Landroid/view/View;",
        "Landroid/view/ActionMode;",
        "Landroid/view/ActionMode;",
        "actionMode",
        "Lv0/d;",
        "Lv0/d;",
        "textActionModeCallback",
        "Landroidx/compose/ui/platform/d5;",
        "value",
        "Landroidx/compose/ui/platform/d5;",
        "getStatus",
        "()Landroidx/compose/ui/platform/d5;",
        "status",
        "ui"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final e:I = 0x8


# instance fields
.field private final a:Landroid/view/View;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Landroid/view/ActionMode;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final c:Lv0/d;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:Landroidx/compose/ui/platform/d5;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroid/view/View;)V
    .locals 10
    .param p1    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/platform/j0;->a:Landroid/view/View;

    .line 6
    new-instance v0, Lv0/d;

    .line 8
    new-instance v1, Landroidx/compose/ui/platform/j0$a;

    .line 10
    invoke-direct {v1, p0}, Landroidx/compose/ui/platform/j0$a;-><init>(Landroidx/compose/ui/platform/j0;)V

    .line 13
    const/16 v8, 0x7e

    .line 15
    const/4 v9, 0x0

    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x0

    .line 18
    const/4 v4, 0x0

    .line 19
    const/4 v5, 0x0

    .line 20
    const/4 v6, 0x0

    .line 21
    const/4 v7, 0x0

    .line 22
    invoke-direct/range {v0 .. v9}, Lv0/d;-><init>(Lkotlin/jvm/functions/Function0;Lo0/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 25
    iput-object v0, p0, Landroidx/compose/ui/platform/j0;->c:Lv0/d;

    .line 27
    sget-object p1, Landroidx/compose/ui/platform/d5;->Hidden:Landroidx/compose/ui/platform/d5;

    .line 29
    iput-object p1, p0, Landroidx/compose/ui/platform/j0;->d:Landroidx/compose/ui/platform/d5;

    .line 31
    return-void
.end method

.method public static final synthetic g(Landroidx/compose/ui/platform/j0;Landroid/view/ActionMode;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/j0;->b:Landroid/view/ActionMode;

    .line 3
    return-void
.end method


# virtual methods
.method public b(Lo0/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V
    .locals 7
    .param p1    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo0/j;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v6, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move-object v3, p3

    .line 6
    move-object v4, p4

    .line 7
    move-object v5, p5

    .line 8
    invoke-virtual/range {v0 .. v6}, Landroidx/compose/ui/platform/j0;->d(Lo0/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V

    .line 11
    return-void
.end method

.method public c()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/platform/d5;->Hidden:Landroidx/compose/ui/platform/d5;

    .line 3
    iput-object v0, p0, Landroidx/compose/ui/platform/j0;->d:Landroidx/compose/ui/platform/d5;

    .line 5
    iget-object v0, p0, Landroidx/compose/ui/platform/j0;->b:Landroid/view/ActionMode;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {v0}, Landroid/view/ActionMode;->finish()V

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, Landroidx/compose/ui/platform/j0;->b:Landroid/view/ActionMode;

    .line 15
    return-void
.end method

.method public d(Lo0/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V
    .locals 1
    .param p1    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo0/j;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/j0;->c:Lv0/d;

    .line 3
    invoke-virtual {v0, p1}, Lv0/d;->s(Lo0/j;)V

    .line 6
    iget-object p1, p0, Landroidx/compose/ui/platform/j0;->c:Lv0/d;

    .line 8
    invoke-virtual {p1, p2}, Lv0/d;->o(Lkotlin/jvm/functions/Function0;)V

    .line 11
    iget-object p1, p0, Landroidx/compose/ui/platform/j0;->c:Lv0/d;

    .line 13
    invoke-virtual {p1, p4}, Lv0/d;->p(Lkotlin/jvm/functions/Function0;)V

    .line 16
    iget-object p1, p0, Landroidx/compose/ui/platform/j0;->c:Lv0/d;

    .line 18
    invoke-virtual {p1, p3}, Lv0/d;->q(Lkotlin/jvm/functions/Function0;)V

    .line 21
    iget-object p1, p0, Landroidx/compose/ui/platform/j0;->c:Lv0/d;

    .line 23
    invoke-virtual {p1, p5}, Lv0/d;->r(Lkotlin/jvm/functions/Function0;)V

    .line 26
    iget-object p1, p0, Landroidx/compose/ui/platform/j0;->c:Lv0/d;

    .line 28
    invoke-virtual {p1, p6}, Lv0/d;->n(Lkotlin/jvm/functions/Function0;)V

    .line 31
    iget-object p1, p0, Landroidx/compose/ui/platform/j0;->b:Landroid/view/ActionMode;

    .line 33
    if-nez p1, :cond_0

    .line 35
    sget-object p1, Landroidx/compose/ui/platform/d5;->Shown:Landroidx/compose/ui/platform/d5;

    .line 37
    iput-object p1, p0, Landroidx/compose/ui/platform/j0;->d:Landroidx/compose/ui/platform/d5;

    .line 39
    sget-object p1, Landroidx/compose/ui/platform/c5;->a:Landroidx/compose/ui/platform/c5;

    .line 41
    iget-object p2, p0, Landroidx/compose/ui/platform/j0;->a:Landroid/view/View;

    .line 43
    new-instance p3, Lv0/a;

    .line 45
    iget-object p4, p0, Landroidx/compose/ui/platform/j0;->c:Lv0/d;

    .line 47
    invoke-direct {p3, p4}, Lv0/a;-><init>(Lv0/d;)V

    .line 50
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    const/4 p1, 0x1

    .line 54
    invoke-virtual {p2, p3, p1}, Landroid/view/View;->startActionMode(Landroid/view/ActionMode$Callback;I)Landroid/view/ActionMode;

    .line 57
    move-result-object p1

    .line 58
    iput-object p1, p0, Landroidx/compose/ui/platform/j0;->b:Landroid/view/ActionMode;

    .line 60
    return-void

    .line 61
    :cond_0
    if-eqz p1, :cond_1

    .line 63
    invoke-virtual {p1}, Landroid/view/ActionMode;->invalidate()V

    .line 66
    :cond_1
    return-void
.end method

.method public getStatus()Landroidx/compose/ui/platform/d5;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/j0;->d:Landroidx/compose/ui/platform/d5;

    .line 3
    return-object v0
.end method
