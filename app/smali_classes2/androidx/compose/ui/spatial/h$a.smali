.class final Landroidx/compose/ui/spatial/h$a;
.super Lkotlin/jvm/internal/Lambda;
.source "RectListDebugger.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/spatial/h;->a(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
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
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/ui/g0;

.field final synthetic c:I

.field final synthetic d:I


# direct methods
.method constructor <init>(Landroidx/compose/ui/g0;II)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/spatial/h$a;->b:Landroidx/compose/ui/g0;

    .line 3
    iput p2, p0, Landroidx/compose/ui/spatial/h$a;->c:I

    .line 5
    iput p3, p0, Landroidx/compose/ui/spatial/h$a;->d:I

    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 11
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
    .locals 2

    .prologue
    .line 1
    iget-object p2, p0, Landroidx/compose/ui/spatial/h$a;->b:Landroidx/compose/ui/g0;

    .line 3
    iget v0, p0, Landroidx/compose/ui/spatial/h$a;->c:I

    .line 5
    or-int/lit8 v0, v0, 0x1

    .line 7
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 10
    move-result v0

    .line 11
    iget v1, p0, Landroidx/compose/ui/spatial/h$a;->d:I

    .line 13
    invoke-static {p2, p1, v0, v1}, Landroidx/compose/ui/spatial/h;->a(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;II)V

    .line 16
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/spatial/h$a;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
