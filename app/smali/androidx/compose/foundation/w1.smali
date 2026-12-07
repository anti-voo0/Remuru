.class public final synthetic Landroidx/compose/foundation/w1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Landroidx/compose/ui/semantics/n;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Lkotlin/jvm/functions/Function0;

.field public final synthetic f:Lkotlin/jvm/functions/Function0;

.field public final synthetic g:Lkotlin/jvm/functions/Function0;


# direct methods
.method public synthetic constructor <init>(ZLjava/lang/String;Landroidx/compose/ui/semantics/n;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/foundation/w1;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/w1;->b:Ljava/lang/String;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/w1;->c:Landroidx/compose/ui/semantics/n;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/w1;->d:Ljava/lang/String;

    .line 12
    iput-object p5, p0, Landroidx/compose/foundation/w1;->e:Lkotlin/jvm/functions/Function0;

    .line 14
    iput-object p6, p0, Landroidx/compose/foundation/w1;->f:Lkotlin/jvm/functions/Function0;

    .line 16
    iput-object p7, p0, Landroidx/compose/foundation/w1;->g:Lkotlin/jvm/functions/Function0;

    .line 18
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/w1;->a:Z

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/w1;->b:Ljava/lang/String;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/w1;->c:Landroidx/compose/ui/semantics/n;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/w1;->d:Ljava/lang/String;

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/w1;->e:Lkotlin/jvm/functions/Function0;

    .line 11
    iget-object v5, p0, Landroidx/compose/foundation/w1;->f:Lkotlin/jvm/functions/Function0;

    .line 13
    iget-object v6, p0, Landroidx/compose/foundation/w1;->g:Lkotlin/jvm/functions/Function0;

    .line 15
    move-object v7, p1

    .line 16
    check-cast v7, Landroidx/compose/ui/g0;

    .line 18
    move-object v8, p2

    .line 19
    check-cast v8, Landroidx/compose/runtime/h0;

    .line 21
    check-cast p3, Ljava/lang/Integer;

    .line 23
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 26
    move-result v9

    .line 27
    invoke-static/range {v0 .. v9}, Landroidx/compose/foundation/a2;->e(ZLjava/lang/String;Landroidx/compose/ui/semantics/n;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;

    .line 30
    move-result-object p1

    .line 31
    return-object p1
.end method
