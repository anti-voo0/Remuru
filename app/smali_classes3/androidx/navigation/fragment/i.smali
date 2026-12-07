.class public final synthetic Landroidx/navigation/fragment/i;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/navigation/fragment/q;


# direct methods
.method public synthetic constructor <init>(Landroidx/navigation/fragment/q;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/navigation/fragment/i;->a:Landroidx/navigation/fragment/q;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/fragment/i;->a:Landroidx/navigation/fragment/q;

    .line 3
    check-cast p1, Landroidx/navigation/p0;

    .line 5
    invoke-static {v0, p1}, Landroidx/navigation/fragment/q;->w(Landroidx/navigation/fragment/q;Landroidx/navigation/p0;)Landroidx/lifecycle/j0;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
