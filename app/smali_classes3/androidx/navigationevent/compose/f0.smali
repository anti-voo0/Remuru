.class public final synthetic Landroidx/navigationevent/compose/f0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/navigationevent/c;


# direct methods
.method public synthetic constructor <init>(Landroidx/navigationevent/c;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/navigationevent/compose/f0;->a:Landroidx/navigationevent/c;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigationevent/compose/f0;->a:Landroidx/navigationevent/c;

    .line 3
    check-cast p1, Landroidx/compose/runtime/s1;

    .line 5
    new-instance p1, Landroidx/navigationevent/compose/g0$b;

    .line 7
    invoke-direct {p1, v0}, Landroidx/navigationevent/compose/g0$b;-><init>(Landroidx/navigationevent/c;)V

    .line 10
    return-object p1
.end method
