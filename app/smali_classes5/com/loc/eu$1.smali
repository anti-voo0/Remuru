.class final Lcom/loc/eu$1;
.super Ljava/lang/Object;
.source "CollectionManager.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/loc/eu;->b()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/loc/eu;


# direct methods
.method constructor <init>(Lcom/loc/eu;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/loc/eu$1;->a:Lcom/loc/eu;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/loc/eu$1;->a:Lcom/loc/eu;

    .line 3
    iget-object v1, v0, Lcom/loc/eu;->d:Lcom/loc/dy;

    .line 5
    if-eqz v1, :cond_0

    .line 7
    iget-object v0, v0, Lcom/loc/eu;->b:Lcom/loc/fj;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {v0}, Lcom/loc/fj;->a()Ljava/util/ArrayList;

    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Lcom/loc/dy;->b(Ljava/util/List;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    return-void

    .line 22
    :goto_0
    const-string v1, "cl"

    .line 24
    const-string v2, "upwr"

    .line 26
    invoke-static {v0, v1, v2}, Lcom/loc/fv;->a(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    return-void
.end method
