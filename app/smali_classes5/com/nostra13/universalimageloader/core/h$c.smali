.class Lcom/nostra13/universalimageloader/core/h$c;
.super Ljava/lang/Object;
.source "LoadAndDisplayImageTask.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/nostra13/universalimageloader/core/h;->j()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/nostra13/universalimageloader/core/h;


# direct methods
.method constructor <init>(Lcom/nostra13/universalimageloader/core/h;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/nostra13/universalimageloader/core/h$c;->a:Lcom/nostra13/universalimageloader/core/h;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/nostra13/universalimageloader/core/h$c;->a:Lcom/nostra13/universalimageloader/core/h;

    .line 3
    iget-object v1, v0, Lcom/nostra13/universalimageloader/core/h;->n:Le8/a;

    .line 5
    iget-object v0, v0, Lcom/nostra13/universalimageloader/core/h;->k:Lcom/nostra13/universalimageloader/core/imageaware/a;

    .line 7
    invoke-interface {v0}, Lcom/nostra13/universalimageloader/core/imageaware/a;->c()Landroid/view/View;

    .line 10
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    return-void
.end method
