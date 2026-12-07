.class public final synthetic Landroidx/navigation/internal/w;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/Ref$BooleanRef;

.field public final synthetic b:Lkotlin/jvm/internal/Ref$BooleanRef;

.field public final synthetic c:Landroidx/navigation/internal/x;

.field public final synthetic d:Z

.field public final synthetic e:Lkotlin/collections/ArrayDeque;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/jvm/internal/Ref$BooleanRef;Landroidx/navigation/internal/x;ZLkotlin/collections/ArrayDeque;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/navigation/internal/w;->a:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 6
    iput-object p2, p0, Landroidx/navigation/internal/w;->b:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 8
    iput-object p3, p0, Landroidx/navigation/internal/w;->c:Landroidx/navigation/internal/x;

    .line 10
    iput-boolean p4, p0, Landroidx/navigation/internal/w;->d:Z

    .line 12
    iput-object p5, p0, Landroidx/navigation/internal/w;->e:Lkotlin/collections/ArrayDeque;

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/internal/w;->a:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 3
    iget-object v1, p0, Landroidx/navigation/internal/w;->b:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 5
    iget-object v2, p0, Landroidx/navigation/internal/w;->c:Landroidx/navigation/internal/x;

    .line 7
    iget-boolean v3, p0, Landroidx/navigation/internal/w;->d:Z

    .line 9
    iget-object v4, p0, Landroidx/navigation/internal/w;->e:Lkotlin/collections/ArrayDeque;

    .line 11
    move-object v5, p1

    .line 12
    check-cast v5, Landroidx/navigation/p0;

    .line 14
    invoke-static/range {v0 .. v5}, Landroidx/navigation/internal/x;->o(Lkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/jvm/internal/Ref$BooleanRef;Landroidx/navigation/internal/x;ZLkotlin/collections/ArrayDeque;Landroidx/navigation/p0;)Lkotlin/Unit;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method
