.class public final synthetic Landroidx/navigation/compose/y;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/navigation/compose/y;->a:Landroid/content/Context;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/compose/y;->a:Landroid/content/Context;

    .line 3
    check-cast p1, Landroid/os/Bundle;

    .line 5
    invoke-static {v0, p1}, Landroidx/navigation/compose/z;->b(Landroid/content/Context;Landroid/os/Bundle;)Landroidx/navigation/t2;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
