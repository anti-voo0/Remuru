.class public final synthetic Landroidx/paging/t4;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/paging/h4$b;


# direct methods
.method public synthetic constructor <init>(Landroidx/paging/h4$b;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/paging/t4;->a:Landroidx/paging/h4$b;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/t4;->a:Landroidx/paging/h4$b;

    .line 3
    check-cast p1, Landroidx/paging/b;

    .line 5
    invoke-static {v0, p1}, Landroidx/paging/n4$e$a;->l(Landroidx/paging/h4$b;Landroidx/paging/b;)Z

    .line 8
    move-result p1

    .line 9
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
