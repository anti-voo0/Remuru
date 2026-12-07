.class public final synthetic Landroidx/work/impl/utils/f;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/work/impl/WorkDatabase;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Landroidx/work/impl/c1;


# direct methods
.method public synthetic constructor <init>(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;Landroidx/work/impl/c1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/work/impl/utils/f;->a:Landroidx/work/impl/WorkDatabase;

    .line 6
    iput-object p2, p0, Landroidx/work/impl/utils/f;->b:Ljava/lang/String;

    .line 8
    iput-object p3, p0, Landroidx/work/impl/utils/f;->c:Landroidx/work/impl/c1;

    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/utils/f;->a:Landroidx/work/impl/WorkDatabase;

    .line 3
    iget-object v1, p0, Landroidx/work/impl/utils/f;->b:Ljava/lang/String;

    .line 5
    iget-object v2, p0, Landroidx/work/impl/utils/f;->c:Landroidx/work/impl/c1;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/work/impl/utils/d$d;->d(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;Landroidx/work/impl/c1;)V

    .line 10
    return-void
.end method
