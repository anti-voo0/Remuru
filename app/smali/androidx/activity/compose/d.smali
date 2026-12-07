.class public final synthetic Landroidx/activity/compose/d;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/activity/compose/b;

.field public final synthetic b:Landroidx/activity/result/m;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lb/a;

.field public final synthetic e:Landroidx/compose/runtime/d9;


# direct methods
.method public synthetic constructor <init>(Landroidx/activity/compose/b;Landroidx/activity/result/m;Ljava/lang/String;Lb/a;Landroidx/compose/runtime/d9;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/activity/compose/d;->a:Landroidx/activity/compose/b;

    .line 6
    iput-object p2, p0, Landroidx/activity/compose/d;->b:Landroidx/activity/result/m;

    .line 8
    iput-object p3, p0, Landroidx/activity/compose/d;->c:Ljava/lang/String;

    .line 10
    iput-object p4, p0, Landroidx/activity/compose/d;->d:Lb/a;

    .line 12
    iput-object p5, p0, Landroidx/activity/compose/d;->e:Landroidx/compose/runtime/d9;

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/compose/d;->a:Landroidx/activity/compose/b;

    .line 3
    iget-object v1, p0, Landroidx/activity/compose/d;->b:Landroidx/activity/result/m;

    .line 5
    iget-object v2, p0, Landroidx/activity/compose/d;->c:Ljava/lang/String;

    .line 7
    iget-object v3, p0, Landroidx/activity/compose/d;->d:Lb/a;

    .line 9
    iget-object v4, p0, Landroidx/activity/compose/d;->e:Landroidx/compose/runtime/d9;

    .line 11
    move-object v5, p1

    .line 12
    check-cast v5, Landroidx/compose/runtime/s1;

    .line 14
    invoke-static/range {v0 .. v5}, Landroidx/activity/compose/f;->b(Landroidx/activity/compose/b;Landroidx/activity/result/m;Ljava/lang/String;Lb/a;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method
