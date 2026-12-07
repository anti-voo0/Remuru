.class public final synthetic Landroidx/paging/e3;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:Landroidx/paging/q1;

.field public final synthetic e:Landroidx/paging/q1;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;IILandroidx/paging/q1;Landroidx/paging/q1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/paging/e3;->a:Ljava/util/List;

    .line 6
    iput p2, p0, Landroidx/paging/e3;->b:I

    .line 8
    iput p3, p0, Landroidx/paging/e3;->c:I

    .line 10
    iput-object p4, p0, Landroidx/paging/e3;->d:Landroidx/paging/q1;

    .line 12
    iput-object p5, p0, Landroidx/paging/e3;->e:Landroidx/paging/q1;

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/e3;->a:Ljava/util/List;

    .line 3
    iget v1, p0, Landroidx/paging/e3;->b:I

    .line 5
    iget v2, p0, Landroidx/paging/e3;->c:I

    .line 7
    iget-object v3, p0, Landroidx/paging/e3;->d:Landroidx/paging/q1;

    .line 9
    iget-object v4, p0, Landroidx/paging/e3;->e:Landroidx/paging/q1;

    .line 11
    invoke-static {v0, v1, v2, v3, v4}, Landroidx/paging/d3$d;->b(Ljava/util/List;IILandroidx/paging/q1;Landroidx/paging/q1;)Landroidx/paging/b2$b;

    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method
