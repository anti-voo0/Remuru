.class public final synthetic Landroidx/activity/result/k;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/lifecycle/j0;


# instance fields
.field public final synthetic a:Landroidx/activity/result/m;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Landroidx/activity/result/a;

.field public final synthetic d:Lb/a;


# direct methods
.method public synthetic constructor <init>(Landroidx/activity/result/m;Ljava/lang/String;Landroidx/activity/result/a;Lb/a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/activity/result/k;->a:Landroidx/activity/result/m;

    .line 6
    iput-object p2, p0, Landroidx/activity/result/k;->b:Ljava/lang/String;

    .line 8
    iput-object p3, p0, Landroidx/activity/result/k;->c:Landroidx/activity/result/a;

    .line 10
    iput-object p4, p0, Landroidx/activity/result/k;->d:Lb/a;

    .line 12
    return-void
.end method


# virtual methods
.method public final k(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/result/k;->a:Landroidx/activity/result/m;

    .line 3
    iget-object v1, p0, Landroidx/activity/result/k;->b:Ljava/lang/String;

    .line 5
    iget-object v2, p0, Landroidx/activity/result/k;->c:Landroidx/activity/result/a;

    .line 7
    iget-object v3, p0, Landroidx/activity/result/k;->d:Lb/a;

    .line 9
    move-object v4, p1

    .line 10
    move-object v5, p2

    .line 11
    invoke-static/range {v0 .. v5}, Landroidx/activity/result/m;->b(Landroidx/activity/result/m;Ljava/lang/String;Landroidx/activity/result/a;Lb/a;Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V

    .line 14
    return-void
.end method
