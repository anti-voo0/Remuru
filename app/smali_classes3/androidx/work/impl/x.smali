.class public final synthetic Landroidx/work/impl/x;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Landroidx/work/impl/model/p;

.field public final synthetic c:Landroidx/work/c;

.field public final synthetic d:Landroidx/work/impl/WorkDatabase;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;Landroidx/work/impl/model/p;Landroidx/work/c;Landroidx/work/impl/WorkDatabase;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/work/impl/x;->a:Ljava/util/List;

    .line 6
    iput-object p2, p0, Landroidx/work/impl/x;->b:Landroidx/work/impl/model/p;

    .line 8
    iput-object p3, p0, Landroidx/work/impl/x;->c:Landroidx/work/c;

    .line 10
    iput-object p4, p0, Landroidx/work/impl/x;->d:Landroidx/work/impl/WorkDatabase;

    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/x;->a:Ljava/util/List;

    .line 3
    iget-object v1, p0, Landroidx/work/impl/x;->b:Landroidx/work/impl/model/p;

    .line 5
    iget-object v2, p0, Landroidx/work/impl/x;->c:Landroidx/work/c;

    .line 7
    iget-object v3, p0, Landroidx/work/impl/x;->d:Landroidx/work/impl/WorkDatabase;

    .line 9
    invoke-static {v0, v1, v2, v3}, Landroidx/work/impl/y;->b(Ljava/util/List;Landroidx/work/impl/model/p;Landroidx/work/c;Landroidx/work/impl/WorkDatabase;)V

    .line 12
    return-void
.end method
