.class public final Landroidx/compose/foundation/text/input/internal/selection/g0$a;
.super Ljava/lang/Object;
.source "CommonContextMenuArea.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/input/internal/selection/g0;->f(Landroidx/compose/foundation/contextmenu/s;Landroidx/compose/foundation/contextmenu/u;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/o6;Z)V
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
    value = "SMAP\nCommonContextMenuArea.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonContextMenuArea.kt\nandroidx/compose/foundation/text/CommonContextMenuAreaKt$TextItem$2\n+ 2 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionStateKt\n*L\n1#1,264:1\n1943#2:265\n*E\n"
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
        "SMAP\nCommonContextMenuArea.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonContextMenuArea.kt\nandroidx/compose/foundation/text/CommonContextMenuAreaKt$TextItem$2\n+ 2 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionStateKt\n*L\n1#1,264:1\n1943#2:265\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/foundation/contextmenu/u;

.field final synthetic b:Lkotlin/jvm/functions/Function2;

.field final synthetic c:Landroidx/compose/foundation/text/input/internal/selection/a0;

.field final synthetic d:Landroidx/compose/foundation/text/o6;


# direct methods
.method public constructor <init>(Landroidx/compose/foundation/contextmenu/u;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/o6;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$a;->a:Landroidx/compose/foundation/contextmenu/u;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$a;->b:Lkotlin/jvm/functions/Function2;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$a;->c:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 7
    iput-object p4, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$a;->d:Landroidx/compose/foundation/text/o6;

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    return-void
.end method


# virtual methods
.method public final d()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$a;->b:Lkotlin/jvm/functions/Function2;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$a;->c:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$a;->d:Landroidx/compose/foundation/text/o6;

    .line 7
    invoke-interface {v0, v1, v2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$a;->a:Landroidx/compose/foundation/contextmenu/u;

    .line 12
    invoke-static {v0}, Landroidx/compose/foundation/contextmenu/v;->a(Landroidx/compose/foundation/contextmenu/u;)V

    .line 15
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/g0$a;->d()V

    .line 4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object v0
.end method
