.class public final synthetic Landroidx/navigation/internal/o;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/Ref$BooleanRef;

.field public final synthetic b:Landroidx/navigation/internal/x;

.field public final synthetic c:Landroidx/navigation/a2;

.field public final synthetic d:Landroid/os/Bundle;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/Ref$BooleanRef;Landroidx/navigation/internal/x;Landroidx/navigation/a2;Landroid/os/Bundle;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/navigation/internal/o;->a:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 6
    iput-object p2, p0, Landroidx/navigation/internal/o;->b:Landroidx/navigation/internal/x;

    .line 8
    iput-object p3, p0, Landroidx/navigation/internal/o;->c:Landroidx/navigation/a2;

    .line 10
    iput-object p4, p0, Landroidx/navigation/internal/o;->d:Landroid/os/Bundle;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/internal/o;->a:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 3
    iget-object v1, p0, Landroidx/navigation/internal/o;->b:Landroidx/navigation/internal/x;

    .line 5
    iget-object v2, p0, Landroidx/navigation/internal/o;->c:Landroidx/navigation/a2;

    .line 7
    iget-object v3, p0, Landroidx/navigation/internal/o;->d:Landroid/os/Bundle;

    .line 9
    check-cast p1, Landroidx/navigation/p0;

    .line 11
    invoke-static {v0, v1, v2, v3, p1}, Landroidx/navigation/internal/x;->b(Lkotlin/jvm/internal/Ref$BooleanRef;Landroidx/navigation/internal/x;Landroidx/navigation/a2;Landroid/os/Bundle;Landroidx/navigation/p0;)Lkotlin/Unit;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
