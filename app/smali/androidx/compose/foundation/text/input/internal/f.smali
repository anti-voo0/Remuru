.class public final synthetic Landroidx/compose/foundation/text/input/internal/f;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/compose/ui/platform/e3;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/text/input/internal/n7;

.field public final synthetic b:Landroidx/compose/ui/text/input/u;

.field public final synthetic c:Landroidx/compose/foundation/content/internal/c;

.field public final synthetic d:Landroidx/compose/foundation/text/input/internal/u;

.field public final synthetic e:Lkotlin/jvm/functions/Function1;

.field public final synthetic f:Landroidx/compose/foundation/text/input/internal/c1;

.field public final synthetic g:Landroidx/compose/foundation/text/input/internal/d7;

.field public final synthetic h:Lkotlin/jvm/functions/Function0;

.field public final synthetic i:Landroidx/compose/ui/platform/l5;

.field public final synthetic j:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/ui/text/input/u;Landroidx/compose/foundation/content/internal/c;Landroidx/compose/foundation/text/input/internal/u;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/input/internal/c1;Landroidx/compose/foundation/text/input/internal/d7;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/platform/l5;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/f;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/f;->b:Landroidx/compose/ui/text/input/u;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/input/internal/f;->c:Landroidx/compose/foundation/content/internal/c;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/text/input/internal/f;->d:Landroidx/compose/foundation/text/input/internal/u;

    .line 12
    iput-object p5, p0, Landroidx/compose/foundation/text/input/internal/f;->e:Lkotlin/jvm/functions/Function1;

    .line 14
    iput-object p6, p0, Landroidx/compose/foundation/text/input/internal/f;->f:Landroidx/compose/foundation/text/input/internal/c1;

    .line 16
    iput-object p7, p0, Landroidx/compose/foundation/text/input/internal/f;->g:Landroidx/compose/foundation/text/input/internal/d7;

    .line 18
    iput-object p8, p0, Landroidx/compose/foundation/text/input/internal/f;->h:Lkotlin/jvm/functions/Function0;

    .line 20
    iput-object p9, p0, Landroidx/compose/foundation/text/input/internal/f;->i:Landroidx/compose/ui/platform/l5;

    .line 22
    iput-object p10, p0, Landroidx/compose/foundation/text/input/internal/f;->j:Lkotlin/jvm/functions/Function1;

    .line 24
    return-void
.end method


# virtual methods
.method public final a(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/f;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/f;->b:Landroidx/compose/ui/text/input/u;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/f;->c:Landroidx/compose/foundation/content/internal/c;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/text/input/internal/f;->d:Landroidx/compose/foundation/text/input/internal/u;

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/text/input/internal/f;->e:Lkotlin/jvm/functions/Function1;

    .line 11
    iget-object v5, p0, Landroidx/compose/foundation/text/input/internal/f;->f:Landroidx/compose/foundation/text/input/internal/c1;

    .line 13
    iget-object v6, p0, Landroidx/compose/foundation/text/input/internal/f;->g:Landroidx/compose/foundation/text/input/internal/d7;

    .line 15
    iget-object v7, p0, Landroidx/compose/foundation/text/input/internal/f;->h:Lkotlin/jvm/functions/Function0;

    .line 17
    iget-object v8, p0, Landroidx/compose/foundation/text/input/internal/f;->i:Landroidx/compose/ui/platform/l5;

    .line 19
    iget-object v9, p0, Landroidx/compose/foundation/text/input/internal/f;->j:Lkotlin/jvm/functions/Function1;

    .line 21
    move-object v10, p1

    .line 22
    invoke-static/range {v0 .. v10}, Landroidx/compose/foundation/text/input/internal/e$c;->j(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/ui/text/input/u;Landroidx/compose/foundation/content/internal/c;Landroidx/compose/foundation/text/input/internal/u;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/input/internal/c1;Landroidx/compose/foundation/text/input/internal/d7;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/platform/l5;Lkotlin/jvm/functions/Function1;Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method
