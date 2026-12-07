.class public final synthetic Landroidx/compose/runtime/saveable/o;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/saveable/t;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/saveable/t;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/saveable/o;->a:Landroidx/compose/runtime/saveable/t;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/saveable/o;->a:Landroidx/compose/runtime/saveable/t;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/runtime/saveable/t;->c(Landroidx/compose/runtime/saveable/t;Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
