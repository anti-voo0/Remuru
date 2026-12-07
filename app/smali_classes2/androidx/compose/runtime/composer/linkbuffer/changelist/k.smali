.class public final synthetic Landroidx/compose/runtime/composer/linkbuffer/changelist/k;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Landroidx/compose/runtime/composer/linkbuffer/w;

.field public final synthetic c:Landroidx/compose/runtime/composer/gapbuffer/changelist/h;


# direct methods
.method public synthetic constructor <init>(JLandroidx/compose/runtime/composer/linkbuffer/w;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/k;->a:J

    .line 6
    iput-object p3, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/k;->b:Landroidx/compose/runtime/composer/linkbuffer/w;

    .line 8
    iput-object p4, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/k;->c:Landroidx/compose/runtime/composer/gapbuffer/changelist/h;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/k;->a:J

    .line 3
    iget-object v2, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/k;->b:Landroidx/compose/runtime/composer/linkbuffer/w;

    .line 5
    iget-object v3, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/k;->c:Landroidx/compose/runtime/composer/gapbuffer/changelist/h;

    .line 7
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/runtime/composer/linkbuffer/changelist/l;->a(JLandroidx/compose/runtime/composer/linkbuffer/w;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)Landroidx/compose/runtime/tooling/a;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
