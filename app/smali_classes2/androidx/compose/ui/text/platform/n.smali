.class public final synthetic Landroidx/compose/ui/text/platform/n;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/graphics/x1;

.field public final synthetic b:J


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/graphics/x1;J)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/text/platform/n;->a:Landroidx/compose/ui/graphics/x1;

    .line 6
    iput-wide p2, p0, Landroidx/compose/ui/text/platform/n;->b:J

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/platform/n;->a:Landroidx/compose/ui/graphics/x1;

    .line 3
    iget-wide v1, p0, Landroidx/compose/ui/text/platform/n;->b:J

    .line 5
    invoke-static {v0, v1, v2}, Landroidx/compose/ui/text/platform/o;->a(Landroidx/compose/ui/graphics/x1;J)Landroid/graphics/Shader;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
