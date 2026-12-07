.class public final synthetic Landroidx/work/impl/utils/o;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Landroidx/work/impl/utils/p;

.field public final synthetic b:I

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Landroidx/work/impl/utils/p;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/work/impl/utils/o;->a:Landroidx/work/impl/utils/p;

    .line 6
    iput p2, p0, Landroidx/work/impl/utils/o;->b:I

    .line 8
    iput p3, p0, Landroidx/work/impl/utils/o;->c:I

    .line 10
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/utils/o;->a:Landroidx/work/impl/utils/p;

    .line 3
    iget v1, p0, Landroidx/work/impl/utils/o;->b:I

    .line 5
    iget v2, p0, Landroidx/work/impl/utils/o;->c:I

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/work/impl/utils/p;->a(Landroidx/work/impl/utils/p;II)Ljava/lang/Integer;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
