.class public final Landroidx/compose/foundation/text/b1$b$f;
.super Ljava/lang/Object;
.source "TextFieldSelectionState.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/b1$b;->a(Landroidx/compose/foundation/text/input/internal/selection/a0;Lo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function0<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextFieldSelectionState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionStateKt$menuItem$1\n+ 2 BasicTextField.kt\nandroidx/compose/foundation/text/BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1\n*L\n1#1,1977:1\n347#2,4:1978\n*E\n"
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTextFieldSelectionState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionStateKt$menuItem$1\n+ 2 BasicTextField.kt\nandroidx/compose/foundation/text/BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1\n*L\n1#1,1977:1\n347#2,4:1978\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/foundation/text/input/internal/selection/a0;

.field final synthetic b:Landroidx/compose/foundation/text/input/internal/selection/r0;

.field final synthetic c:Lkotlinx/coroutines/r0;

.field final synthetic d:Landroidx/compose/foundation/text/input/internal/selection/a0;


# direct methods
.method public constructor <init>(Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/internal/selection/r0;Lkotlinx/coroutines/r0;Landroidx/compose/foundation/text/input/internal/selection/a0;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/b1$b$f;->a:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/text/b1$b$f;->b:Landroidx/compose/foundation/text/input/internal/selection/r0;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/text/b1$b$f;->c:Lkotlinx/coroutines/r0;

    .line 7
    iput-object p4, p0, Landroidx/compose/foundation/text/b1$b$f;->d:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    return-void
.end method


# virtual methods
.method public final d()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/b1$b$f;->c:Lkotlinx/coroutines/r0;

    .line 3
    sget-object v2, Lkotlinx/coroutines/t0;->UNDISPATCHED:Lkotlinx/coroutines/t0;

    .line 5
    new-instance v3, Landroidx/compose/foundation/text/b1$b$c;

    .line 7
    iget-object v1, p0, Landroidx/compose/foundation/text/b1$b$f;->d:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-direct {v3, v1, v4}, Landroidx/compose/foundation/text/b1$b$c;-><init>(Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/coroutines/Continuation;)V

    .line 13
    const/4 v4, 0x1

    .line 14
    const/4 v5, 0x0

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 19
    iget-object v0, p0, Landroidx/compose/foundation/text/b1$b$f;->a:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 21
    iget-object v1, p0, Landroidx/compose/foundation/text/b1$b$f;->b:Landroidx/compose/foundation/text/input/internal/selection/r0;

    .line 23
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->x1(Landroidx/compose/foundation/text/input/internal/selection/r0;)V

    .line 26
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/b1$b$f;->d()V

    .line 4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object v0
.end method
