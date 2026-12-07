.class public final synthetic Landroidx/compose/foundation/text/z1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/text/v4;

.field public final synthetic b:Landroidx/compose/ui/unit/x;

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:Landroidx/compose/ui/text/f;

.field public final synthetic e:Landroidx/compose/ui/unit/e;

.field public final synthetic f:Landroidx/compose/ui/text/font/y$b;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/unit/x;Ljava/util/List;Landroidx/compose/ui/text/f;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/z1;->a:Landroidx/compose/ui/text/v4;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/z1;->b:Landroidx/compose/ui/unit/x;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/z1;->c:Ljava/util/List;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/text/z1;->d:Landroidx/compose/ui/text/f;

    .line 12
    iput-object p5, p0, Landroidx/compose/foundation/text/z1;->e:Landroidx/compose/ui/unit/e;

    .line 14
    iput-object p6, p0, Landroidx/compose/foundation/text/z1;->f:Landroidx/compose/ui/text/font/y$b;

    .line 16
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/z1;->a:Landroidx/compose/ui/text/v4;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/z1;->b:Landroidx/compose/ui/unit/x;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/z1;->c:Ljava/util/List;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/text/z1;->d:Landroidx/compose/ui/text/f;

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/text/z1;->e:Landroidx/compose/ui/unit/e;

    .line 11
    iget-object v5, p0, Landroidx/compose/foundation/text/z1;->f:Landroidx/compose/ui/text/font/y$b;

    .line 13
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/text/c2;->a(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/unit/x;Ljava/util/List;Landroidx/compose/ui/text/f;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;)V

    .line 16
    return-void
.end method
