.class public final synthetic Landroidx/navigationevent/compose/q;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/navigationevent/compose/d0;

.field public final synthetic b:Landroidx/navigationevent/compose/g;

.field public final synthetic c:Landroidx/navigationevent/c;


# direct methods
.method public synthetic constructor <init>(Landroidx/navigationevent/compose/d0;Landroidx/navigationevent/compose/g;Landroidx/navigationevent/c;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/navigationevent/compose/q;->a:Landroidx/navigationevent/compose/d0;

    .line 6
    iput-object p2, p0, Landroidx/navigationevent/compose/q;->b:Landroidx/navigationevent/compose/g;

    .line 8
    iput-object p3, p0, Landroidx/navigationevent/compose/q;->c:Landroidx/navigationevent/c;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigationevent/compose/q;->a:Landroidx/navigationevent/compose/d0;

    .line 3
    iget-object v1, p0, Landroidx/navigationevent/compose/q;->b:Landroidx/navigationevent/compose/g;

    .line 5
    iget-object v2, p0, Landroidx/navigationevent/compose/q;->c:Landroidx/navigationevent/c;

    .line 7
    check-cast p1, Landroidx/compose/runtime/s1;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/navigationevent/compose/b0;->e(Landroidx/navigationevent/compose/d0;Landroidx/navigationevent/compose/g;Landroidx/navigationevent/c;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
