.class public final synthetic Landroidx/paging/g;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/paging/r2;

.field public final synthetic b:Landroidx/paging/r2;

.field public final synthetic c:Landroidx/paging/h;

.field public final synthetic d:I

.field public final synthetic e:Landroidx/paging/r2;

.field public final synthetic f:Landroidx/paging/g4;

.field public final synthetic g:Ljava/lang/Runnable;


# direct methods
.method public synthetic constructor <init>(Landroidx/paging/r2;Landroidx/paging/r2;Landroidx/paging/h;ILandroidx/paging/r2;Landroidx/paging/g4;Ljava/lang/Runnable;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/paging/g;->a:Landroidx/paging/r2;

    .line 6
    iput-object p2, p0, Landroidx/paging/g;->b:Landroidx/paging/r2;

    .line 8
    iput-object p3, p0, Landroidx/paging/g;->c:Landroidx/paging/h;

    .line 10
    iput p4, p0, Landroidx/paging/g;->d:I

    .line 12
    iput-object p5, p0, Landroidx/paging/g;->e:Landroidx/paging/r2;

    .line 14
    iput-object p6, p0, Landroidx/paging/g;->f:Landroidx/paging/g4;

    .line 16
    iput-object p7, p0, Landroidx/paging/g;->g:Ljava/lang/Runnable;

    .line 18
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/g;->a:Landroidx/paging/r2;

    .line 3
    iget-object v1, p0, Landroidx/paging/g;->b:Landroidx/paging/r2;

    .line 5
    iget-object v2, p0, Landroidx/paging/g;->c:Landroidx/paging/h;

    .line 7
    iget v3, p0, Landroidx/paging/g;->d:I

    .line 9
    iget-object v4, p0, Landroidx/paging/g;->e:Landroidx/paging/r2;

    .line 11
    iget-object v5, p0, Landroidx/paging/g;->f:Landroidx/paging/g4;

    .line 13
    iget-object v6, p0, Landroidx/paging/g;->g:Ljava/lang/Runnable;

    .line 15
    invoke-static/range {v0 .. v6}, Landroidx/paging/h;->a(Landroidx/paging/r2;Landroidx/paging/r2;Landroidx/paging/h;ILandroidx/paging/r2;Landroidx/paging/g4;Ljava/lang/Runnable;)V

    .line 18
    return-void
.end method
