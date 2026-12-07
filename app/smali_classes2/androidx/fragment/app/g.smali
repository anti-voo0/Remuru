.class public final synthetic Landroidx/fragment/app/g;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/fragment/app/i1$d;

.field public final synthetic b:Landroidx/fragment/app/i1$d;

.field public final synthetic c:Landroidx/fragment/app/f$g;


# direct methods
.method public synthetic constructor <init>(Landroidx/fragment/app/i1$d;Landroidx/fragment/app/i1$d;Landroidx/fragment/app/f$g;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/fragment/app/g;->a:Landroidx/fragment/app/i1$d;

    .line 6
    iput-object p2, p0, Landroidx/fragment/app/g;->b:Landroidx/fragment/app/i1$d;

    .line 8
    iput-object p3, p0, Landroidx/fragment/app/g;->c:Landroidx/fragment/app/f$g;

    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/g;->a:Landroidx/fragment/app/i1$d;

    .line 3
    iget-object v1, p0, Landroidx/fragment/app/g;->b:Landroidx/fragment/app/i1$d;

    .line 5
    iget-object v2, p0, Landroidx/fragment/app/g;->c:Landroidx/fragment/app/f$g;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/fragment/app/f$g;->h(Landroidx/fragment/app/i1$d;Landroidx/fragment/app/i1$d;Landroidx/fragment/app/f$g;)V

    .line 10
    return-void
.end method
