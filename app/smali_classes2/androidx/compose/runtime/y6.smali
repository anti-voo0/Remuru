.class public final synthetic Landroidx/compose/runtime/y6;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/w6;

.field public final synthetic b:Landroidx/collection/s2;

.field public final synthetic c:Landroidx/collection/s2;

.field public final synthetic d:Ljava/util/List;

.field public final synthetic e:Ljava/util/List;

.field public final synthetic f:Landroidx/collection/s2;

.field public final synthetic g:Ljava/util/List;

.field public final synthetic h:Landroidx/collection/s2;

.field public final synthetic i:Ljava/util/Set;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/w6;Landroidx/collection/s2;Landroidx/collection/s2;Ljava/util/List;Ljava/util/List;Landroidx/collection/s2;Ljava/util/List;Landroidx/collection/s2;Ljava/util/Set;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/y6;->a:Landroidx/compose/runtime/w6;

    .line 6
    iput-object p2, p0, Landroidx/compose/runtime/y6;->b:Landroidx/collection/s2;

    .line 8
    iput-object p3, p0, Landroidx/compose/runtime/y6;->c:Landroidx/collection/s2;

    .line 10
    iput-object p4, p0, Landroidx/compose/runtime/y6;->d:Ljava/util/List;

    .line 12
    iput-object p5, p0, Landroidx/compose/runtime/y6;->e:Ljava/util/List;

    .line 14
    iput-object p6, p0, Landroidx/compose/runtime/y6;->f:Landroidx/collection/s2;

    .line 16
    iput-object p7, p0, Landroidx/compose/runtime/y6;->g:Ljava/util/List;

    .line 18
    iput-object p8, p0, Landroidx/compose/runtime/y6;->h:Landroidx/collection/s2;

    .line 20
    iput-object p9, p0, Landroidx/compose/runtime/y6;->i:Ljava/util/Set;

    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/y6;->a:Landroidx/compose/runtime/w6;

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/y6;->b:Landroidx/collection/s2;

    .line 5
    iget-object v2, p0, Landroidx/compose/runtime/y6;->c:Landroidx/collection/s2;

    .line 7
    iget-object v3, p0, Landroidx/compose/runtime/y6;->d:Ljava/util/List;

    .line 9
    iget-object v4, p0, Landroidx/compose/runtime/y6;->e:Ljava/util/List;

    .line 11
    iget-object v5, p0, Landroidx/compose/runtime/y6;->f:Landroidx/collection/s2;

    .line 13
    iget-object v6, p0, Landroidx/compose/runtime/y6;->g:Ljava/util/List;

    .line 15
    iget-object v7, p0, Landroidx/compose/runtime/y6;->h:Landroidx/collection/s2;

    .line 17
    iget-object v8, p0, Landroidx/compose/runtime/y6;->i:Ljava/util/Set;

    .line 19
    check-cast p1, Ljava/lang/Long;

    .line 21
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 24
    move-result-wide v9

    .line 25
    invoke-static/range {v0 .. v10}, Landroidx/compose/runtime/w6$j;->j(Landroidx/compose/runtime/w6;Landroidx/collection/s2;Landroidx/collection/s2;Ljava/util/List;Ljava/util/List;Landroidx/collection/s2;Ljava/util/List;Landroidx/collection/s2;Ljava/util/Set;J)Lkotlin/Unit;

    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method
