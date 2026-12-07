.class public final synthetic Landroidx/compose/material/vl;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Landroidx/compose/material/em;

.field public final synthetic c:Lkotlin/jvm/functions/Function1;

.field public final synthetic d:Landroidx/compose/runtime/e5;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Landroidx/compose/material/em;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/e5;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/vl;->a:Ljava/lang/Object;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/vl;->b:Landroidx/compose/material/em;

    .line 8
    iput-object p3, p0, Landroidx/compose/material/vl;->c:Lkotlin/jvm/functions/Function1;

    .line 10
    iput-object p4, p0, Landroidx/compose/material/vl;->d:Landroidx/compose/runtime/e5;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/vl;->a:Ljava/lang/Object;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/vl;->b:Landroidx/compose/material/em;

    .line 5
    iget-object v2, p0, Landroidx/compose/material/vl;->c:Lkotlin/jvm/functions/Function1;

    .line 7
    iget-object v3, p0, Landroidx/compose/material/vl;->d:Landroidx/compose/runtime/e5;

    .line 9
    check-cast p1, Landroidx/compose/runtime/s1;

    .line 11
    invoke-static {v0, v1, v2, v3, p1}, Landroidx/compose/material/xl;->a(Ljava/lang/Object;Landroidx/compose/material/em;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/e5;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
