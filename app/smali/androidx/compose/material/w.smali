.class public final synthetic Landroidx/compose/material/w;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/material/z;

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material/z;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/w;->a:Landroidx/compose/material/z;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/w;->b:Ljava/lang/Object;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/w;->a:Landroidx/compose/material/z;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/w;->b:Ljava/lang/Object;

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/material/z;->d(Landroidx/compose/material/z;Ljava/lang/Object;)Lkotlin/Unit;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
