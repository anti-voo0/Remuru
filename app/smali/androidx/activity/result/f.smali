.class public final synthetic Landroidx/activity/result/f;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/activity/result/g;


# direct methods
.method public synthetic constructor <init>(Landroidx/activity/result/g;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/activity/result/f;->a:Landroidx/activity/result/g;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/result/f;->a:Landroidx/activity/result/g;

    .line 3
    new-instance v1, Landroidx/activity/result/g$a;

    .line 5
    invoke-direct {v1, v0}, Landroidx/activity/result/g$a;-><init>(Landroidx/activity/result/g;)V

    .line 8
    return-object v1
.end method
