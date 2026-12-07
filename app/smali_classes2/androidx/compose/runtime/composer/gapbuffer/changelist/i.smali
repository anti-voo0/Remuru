.class public final synthetic Landroidx/compose/runtime/composer/gapbuffer/changelist/i;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/composer/gapbuffer/e;

.field public final synthetic b:Landroidx/compose/runtime/composer/gapbuffer/q;

.field public final synthetic c:Landroidx/compose/runtime/composer/gapbuffer/changelist/h;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/composer/gapbuffer/e;Landroidx/compose/runtime/composer/gapbuffer/q;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/i;->a:Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 6
    iput-object p2, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/i;->b:Landroidx/compose/runtime/composer/gapbuffer/q;

    .line 8
    iput-object p3, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/i;->c:Landroidx/compose/runtime/composer/gapbuffer/changelist/h;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/i;->a:Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/i;->b:Landroidx/compose/runtime/composer/gapbuffer/q;

    .line 5
    iget-object v2, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/i;->c:Landroidx/compose/runtime/composer/gapbuffer/changelist/h;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/compose/runtime/composer/gapbuffer/changelist/j;->a(Landroidx/compose/runtime/composer/gapbuffer/e;Landroidx/compose/runtime/composer/gapbuffer/q;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)Landroidx/compose/runtime/tooling/a;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
