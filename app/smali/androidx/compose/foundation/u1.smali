.class public final synthetic Landroidx/compose/foundation/u1;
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

.field public final synthetic g:Z

.field public final synthetic h:Lkotlin/jvm/functions/Function0;


# direct methods
.method public synthetic constructor <init>(ZLjava/lang/String;Landroidx/compose/ui/semantics/n;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/foundation/u1;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/u1;->b:Ljava/lang/String;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/u1;->c:Landroidx/compose/ui/semantics/n;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/u1;->d:Ljava/lang/String;

    .line 12
    iput-object p5, p0, Landroidx/compose/foundation/u1;->e:Lkotlin/jvm/functions/Function0;

    .line 14
    iput-object p6, p0, Landroidx/compose/foundation/u1;->f:Lkotlin/jvm/functions/Function0;

    .line 16
    iput-boolean p7, p0, Landroidx/compose/foundation/u1;->g:Z

    .line 18
    iput-object p8, p0, Landroidx/compose/foundation/u1;->h:Lkotlin/jvm/functions/Function0;

    .line 20
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/u1;->a:Z

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/u1;->b:Ljava/lang/String;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/u1;->c:Landroidx/compose/ui/semantics/n;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/u1;->d:Ljava/lang/String;

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/u1;->e:Lkotlin/jvm/functions/Function0;

    .line 11
    iget-object v5, p0, Landroidx/compose/foundation/u1;->f:Lkotlin/jvm/functions/Function0;

    .line 13
    iget-boolean v6, p0, Landroidx/compose/foundation/u1;->g:Z

    .line 15
    iget-object v7, p0, Landroidx/compose/foundation/u1;->h:Lkotlin/jvm/functions/Function0;

    .line 17
    move-object v8, p1

    .line 18
    check-cast v8, Landroidx/compose/ui/g0;

    .line 20
    move-object v9, p2

    .line 21
    check-cast v9, Landroidx/compose/runtime/h0;

    .line 23
    check-cast p3, Ljava/lang/Integer;

    .line 25
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 28
    move-result v10

    .line 29
    invoke-static/range {v0 .. v10}, Landroidx/compose/foundation/a2;->d(ZLjava/lang/String;Landroidx/compose/ui/semantics/n;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;

    .line 32
    move-result-object p1

    .line 33
    return-object p1
.end method
