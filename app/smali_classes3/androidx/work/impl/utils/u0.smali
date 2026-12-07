.class public final synthetic Landroidx/work/impl/utils/u0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/work/impl/utils/v0;

.field public final synthetic b:Ljava/util/UUID;

.field public final synthetic c:Landroidx/work/g;


# direct methods
.method public synthetic constructor <init>(Landroidx/work/impl/utils/v0;Ljava/util/UUID;Landroidx/work/g;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/work/impl/utils/u0;->a:Landroidx/work/impl/utils/v0;

    .line 6
    iput-object p2, p0, Landroidx/work/impl/utils/u0;->b:Ljava/util/UUID;

    .line 8
    iput-object p3, p0, Landroidx/work/impl/utils/u0;->c:Landroidx/work/g;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/utils/u0;->a:Landroidx/work/impl/utils/v0;

    .line 3
    iget-object v1, p0, Landroidx/work/impl/utils/u0;->b:Ljava/util/UUID;

    .line 5
    iget-object v2, p0, Landroidx/work/impl/utils/u0;->c:Landroidx/work/g;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/work/impl/utils/v0;->b(Landroidx/work/impl/utils/v0;Ljava/util/UUID;Landroidx/work/g;)Ljava/lang/Void;

    .line 10
    const/4 v0, 0x0

    .line 11
    return-object v0
.end method
