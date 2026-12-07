.class public final synthetic Landroidx/navigation/a1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/navigation/y0$b;

.field public final synthetic b:Landroidx/navigation/p0;

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(Landroidx/navigation/y0$b;Landroidx/navigation/p0;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/navigation/a1;->a:Landroidx/navigation/y0$b;

    .line 6
    iput-object p2, p0, Landroidx/navigation/a1;->b:Landroidx/navigation/p0;

    .line 8
    iput-boolean p3, p0, Landroidx/navigation/a1;->c:Z

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/a1;->a:Landroidx/navigation/y0$b;

    .line 3
    iget-object v1, p0, Landroidx/navigation/a1;->b:Landroidx/navigation/p0;

    .line 5
    iget-boolean v2, p0, Landroidx/navigation/a1;->c:Z

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/navigation/y0$b;->p(Landroidx/navigation/y0$b;Landroidx/navigation/p0;Z)Lkotlin/Unit;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
