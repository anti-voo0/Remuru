.class public final synthetic Landroidx/paging/g3;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:I

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/paging/g3;->a:Ljava/util/List;

    .line 6
    iput p2, p0, Landroidx/paging/g3;->b:I

    .line 8
    iput p3, p0, Landroidx/paging/g3;->c:I

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/g3;->a:Ljava/util/List;

    .line 3
    iget v1, p0, Landroidx/paging/g3;->b:I

    .line 5
    iget v2, p0, Landroidx/paging/g3;->c:I

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/paging/d3$d;->d(Ljava/util/List;II)Landroidx/paging/b2$b;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
