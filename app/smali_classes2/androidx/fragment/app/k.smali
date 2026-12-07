.class public final synthetic Landroidx/fragment/app/k;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/fragment/app/i1$d;

.field public final synthetic b:Landroidx/fragment/app/f$g;


# direct methods
.method public synthetic constructor <init>(Landroidx/fragment/app/i1$d;Landroidx/fragment/app/f$g;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/fragment/app/k;->a:Landroidx/fragment/app/i1$d;

    .line 6
    iput-object p2, p0, Landroidx/fragment/app/k;->b:Landroidx/fragment/app/f$g;

    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/k;->a:Landroidx/fragment/app/i1$d;

    .line 3
    iget-object v1, p0, Landroidx/fragment/app/k;->b:Landroidx/fragment/app/f$g;

    .line 5
    invoke-static {v0, v1}, Landroidx/fragment/app/f$g;->m(Landroidx/fragment/app/i1$d;Landroidx/fragment/app/f$g;)V

    .line 8
    return-void
.end method
