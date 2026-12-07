.class public final synthetic Landroidx/navigation/internal/r;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/Ref$BooleanRef;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Lkotlin/jvm/internal/Ref$IntRef;

.field public final synthetic d:Landroidx/navigation/internal/x;

.field public final synthetic e:Landroid/os/Bundle;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/Ref$BooleanRef;Ljava/util/List;Lkotlin/jvm/internal/Ref$IntRef;Landroidx/navigation/internal/x;Landroid/os/Bundle;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/navigation/internal/r;->a:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 6
    iput-object p2, p0, Landroidx/navigation/internal/r;->b:Ljava/util/List;

    .line 8
    iput-object p3, p0, Landroidx/navigation/internal/r;->c:Lkotlin/jvm/internal/Ref$IntRef;

    .line 10
    iput-object p4, p0, Landroidx/navigation/internal/r;->d:Landroidx/navigation/internal/x;

    .line 12
    iput-object p5, p0, Landroidx/navigation/internal/r;->e:Landroid/os/Bundle;

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/internal/r;->a:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 3
    iget-object v1, p0, Landroidx/navigation/internal/r;->b:Ljava/util/List;

    .line 5
    iget-object v2, p0, Landroidx/navigation/internal/r;->c:Lkotlin/jvm/internal/Ref$IntRef;

    .line 7
    iget-object v3, p0, Landroidx/navigation/internal/r;->d:Landroidx/navigation/internal/x;

    .line 9
    iget-object v4, p0, Landroidx/navigation/internal/r;->e:Landroid/os/Bundle;

    .line 11
    move-object v5, p1

    .line 12
    check-cast v5, Landroidx/navigation/p0;

    .line 14
    invoke-static/range {v0 .. v5}, Landroidx/navigation/internal/x;->i(Lkotlin/jvm/internal/Ref$BooleanRef;Ljava/util/List;Lkotlin/jvm/internal/Ref$IntRef;Landroidx/navigation/internal/x;Landroid/os/Bundle;Landroidx/navigation/p0;)Lkotlin/Unit;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method
