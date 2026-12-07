.class public final synthetic Landroidx/compose/runtime/g2;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/m2;

.field public final synthetic b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

.field public final synthetic c:Landroidx/compose/runtime/composer/gapbuffer/l;

.field public final synthetic d:Landroidx/compose/runtime/v4;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/m2;Landroidx/compose/runtime/composer/gapbuffer/changelist/a;Landroidx/compose/runtime/composer/gapbuffer/l;Landroidx/compose/runtime/v4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/g2;->a:Landroidx/compose/runtime/m2;

    .line 6
    iput-object p2, p0, Landroidx/compose/runtime/g2;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 8
    iput-object p3, p0, Landroidx/compose/runtime/g2;->c:Landroidx/compose/runtime/composer/gapbuffer/l;

    .line 10
    iput-object p4, p0, Landroidx/compose/runtime/g2;->d:Landroidx/compose/runtime/v4;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/g2;->a:Landroidx/compose/runtime/m2;

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/g2;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 5
    iget-object v2, p0, Landroidx/compose/runtime/g2;->c:Landroidx/compose/runtime/composer/gapbuffer/l;

    .line 7
    iget-object v3, p0, Landroidx/compose/runtime/g2;->d:Landroidx/compose/runtime/v4;

    .line 9
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/runtime/m2;->b1(Landroidx/compose/runtime/m2;Landroidx/compose/runtime/composer/gapbuffer/changelist/a;Landroidx/compose/runtime/composer/gapbuffer/l;Landroidx/compose/runtime/v4;)Lkotlin/Unit;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method
