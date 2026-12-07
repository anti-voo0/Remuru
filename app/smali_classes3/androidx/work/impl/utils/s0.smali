.class public final synthetic Landroidx/work/impl/utils/s0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/work/impl/utils/t0;

.field public final synthetic b:Ljava/util/UUID;

.field public final synthetic c:Landroidx/work/q;

.field public final synthetic d:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Landroidx/work/impl/utils/t0;Ljava/util/UUID;Landroidx/work/q;Landroid/content/Context;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/work/impl/utils/s0;->a:Landroidx/work/impl/utils/t0;

    .line 6
    iput-object p2, p0, Landroidx/work/impl/utils/s0;->b:Ljava/util/UUID;

    .line 8
    iput-object p3, p0, Landroidx/work/impl/utils/s0;->c:Landroidx/work/q;

    .line 10
    iput-object p4, p0, Landroidx/work/impl/utils/s0;->d:Landroid/content/Context;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/utils/s0;->a:Landroidx/work/impl/utils/t0;

    .line 3
    iget-object v1, p0, Landroidx/work/impl/utils/s0;->b:Ljava/util/UUID;

    .line 5
    iget-object v2, p0, Landroidx/work/impl/utils/s0;->c:Landroidx/work/q;

    .line 7
    iget-object v3, p0, Landroidx/work/impl/utils/s0;->d:Landroid/content/Context;

    .line 9
    invoke-static {v0, v1, v2, v3}, Landroidx/work/impl/utils/t0;->b(Landroidx/work/impl/utils/t0;Ljava/util/UUID;Landroidx/work/q;Landroid/content/Context;)Ljava/lang/Void;

    .line 12
    const/4 v0, 0x0

    .line 13
    return-object v0
.end method
