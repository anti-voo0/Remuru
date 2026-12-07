.class public final synthetic Landroidx/compose/runtime/o3;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/u3;

.field public final synthetic b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

.field public final synthetic c:Landroidx/compose/runtime/composer/linkbuffer/e0;

.field public final synthetic d:J

.field public final synthetic e:Landroidx/compose/runtime/v4;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/u3;Landroidx/compose/runtime/composer/linkbuffer/changelist/a;Landroidx/compose/runtime/composer/linkbuffer/e0;JLandroidx/compose/runtime/v4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/o3;->a:Landroidx/compose/runtime/u3;

    .line 6
    iput-object p2, p0, Landroidx/compose/runtime/o3;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 8
    iput-object p3, p0, Landroidx/compose/runtime/o3;->c:Landroidx/compose/runtime/composer/linkbuffer/e0;

    .line 10
    iput-wide p4, p0, Landroidx/compose/runtime/o3;->d:J

    .line 12
    iput-object p6, p0, Landroidx/compose/runtime/o3;->e:Landroidx/compose/runtime/v4;

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/o3;->a:Landroidx/compose/runtime/u3;

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/o3;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 5
    iget-object v2, p0, Landroidx/compose/runtime/o3;->c:Landroidx/compose/runtime/composer/linkbuffer/e0;

    .line 7
    iget-wide v3, p0, Landroidx/compose/runtime/o3;->d:J

    .line 9
    iget-object v5, p0, Landroidx/compose/runtime/o3;->e:Landroidx/compose/runtime/v4;

    .line 11
    invoke-static/range {v0 .. v5}, Landroidx/compose/runtime/u3;->W0(Landroidx/compose/runtime/u3;Landroidx/compose/runtime/composer/linkbuffer/changelist/a;Landroidx/compose/runtime/composer/linkbuffer/e0;JLandroidx/compose/runtime/v4;)Lkotlin/Unit;

    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method
