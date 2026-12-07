.class public final synthetic Landroidx/compose/material/rj;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/d9;

.field public final synthetic b:Lkotlin/jvm/internal/Ref$BooleanRef;

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/d9;Lkotlin/jvm/internal/Ref$BooleanRef;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/rj;->a:Landroidx/compose/runtime/d9;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/rj;->b:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 8
    iput-boolean p3, p0, Landroidx/compose/material/rj;->c:Z

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/rj;->a:Landroidx/compose/runtime/d9;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/rj;->b:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 5
    iget-boolean v2, p0, Landroidx/compose/material/rj;->c:Z

    .line 7
    check-cast p1, Landroidx/compose/ui/input/pointer/f0;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/compose/material/oj$j$a$a;->j(Landroidx/compose/runtime/d9;Lkotlin/jvm/internal/Ref$BooleanRef;ZLandroidx/compose/ui/input/pointer/f0;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
