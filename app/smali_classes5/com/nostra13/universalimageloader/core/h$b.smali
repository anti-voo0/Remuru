.class Lcom/nostra13/universalimageloader/core/h$b;
.super Ljava/lang/Object;
.source "LoadAndDisplayImageTask.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/nostra13/universalimageloader/core/h;->k(Lcom/nostra13/universalimageloader/core/assist/b$a;Ljava/lang/Throwable;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/nostra13/universalimageloader/core/assist/b$a;

.field final synthetic b:Ljava/lang/Throwable;

.field final synthetic c:Lcom/nostra13/universalimageloader/core/h;


# direct methods
.method constructor <init>(Lcom/nostra13/universalimageloader/core/h;Lcom/nostra13/universalimageloader/core/assist/b$a;Ljava/lang/Throwable;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/nostra13/universalimageloader/core/h$b;->c:Lcom/nostra13/universalimageloader/core/h;

    .line 3
    iput-object p2, p0, Lcom/nostra13/universalimageloader/core/h$b;->a:Lcom/nostra13/universalimageloader/core/assist/b$a;

    .line 5
    iput-object p3, p0, Lcom/nostra13/universalimageloader/core/h$b;->b:Ljava/lang/Throwable;

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/nostra13/universalimageloader/core/h$b;->c:Lcom/nostra13/universalimageloader/core/h;

    .line 3
    iget-object v0, v0, Lcom/nostra13/universalimageloader/core/h;->m:Lcom/nostra13/universalimageloader/core/c;

    .line 5
    invoke-virtual {v0}, Lcom/nostra13/universalimageloader/core/c;->O()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Lcom/nostra13/universalimageloader/core/h$b;->c:Lcom/nostra13/universalimageloader/core/h;

    .line 13
    iget-object v1, v0, Lcom/nostra13/universalimageloader/core/h;->k:Lcom/nostra13/universalimageloader/core/imageaware/a;

    .line 15
    iget-object v2, v0, Lcom/nostra13/universalimageloader/core/h;->m:Lcom/nostra13/universalimageloader/core/c;

    .line 17
    invoke-static {v0}, Lcom/nostra13/universalimageloader/core/h;->b(Lcom/nostra13/universalimageloader/core/h;)Lcom/nostra13/universalimageloader/core/e;

    .line 20
    move-result-object v0

    .line 21
    iget-object v0, v0, Lcom/nostra13/universalimageloader/core/e;->a:Landroid/content/res/Resources;

    .line 23
    invoke-virtual {v2, v0}, Lcom/nostra13/universalimageloader/core/c;->A(Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;

    .line 26
    move-result-object v0

    .line 27
    invoke-interface {v1, v0}, Lcom/nostra13/universalimageloader/core/imageaware/a;->d(Landroid/graphics/drawable/Drawable;)Z

    .line 30
    :cond_0
    iget-object v0, p0, Lcom/nostra13/universalimageloader/core/h$b;->c:Lcom/nostra13/universalimageloader/core/h;

    .line 32
    iget-object v1, v0, Lcom/nostra13/universalimageloader/core/h;->n:Le8/a;

    .line 34
    iget-object v0, v0, Lcom/nostra13/universalimageloader/core/h;->k:Lcom/nostra13/universalimageloader/core/imageaware/a;

    .line 36
    invoke-interface {v0}, Lcom/nostra13/universalimageloader/core/imageaware/a;->c()Landroid/view/View;

    .line 39
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    return-void
.end method
