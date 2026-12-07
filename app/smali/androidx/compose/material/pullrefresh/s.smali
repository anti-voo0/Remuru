.class public final synthetic Landroidx/compose/material/pullrefresh/s;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/material/pullrefresh/r;

.field public final synthetic b:Z

.field public final synthetic c:Lkotlin/jvm/internal/Ref$FloatRef;

.field public final synthetic d:Lkotlin/jvm/internal/Ref$FloatRef;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material/pullrefresh/r;ZLkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/pullrefresh/s;->a:Landroidx/compose/material/pullrefresh/r;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/material/pullrefresh/s;->b:Z

    .line 8
    iput-object p3, p0, Landroidx/compose/material/pullrefresh/s;->c:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 10
    iput-object p4, p0, Landroidx/compose/material/pullrefresh/s;->d:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/pullrefresh/s;->a:Landroidx/compose/material/pullrefresh/r;

    .line 3
    iget-boolean v1, p0, Landroidx/compose/material/pullrefresh/s;->b:Z

    .line 5
    iget-object v2, p0, Landroidx/compose/material/pullrefresh/s;->c:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 7
    iget-object v3, p0, Landroidx/compose/material/pullrefresh/s;->d:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 9
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/material/pullrefresh/t;->a(Landroidx/compose/material/pullrefresh/r;ZLkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;)Lkotlin/Unit;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method
