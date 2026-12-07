.class final Lcom/annimon/stream/function/p0$a$b;
.super Ljava/lang/Object;
.source "LongConsumer.java"

# interfaces
.implements Lcom/annimon/stream/function/p0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/annimon/stream/function/p0$a;->c(Lcom/annimon/stream/function/l1;Lcom/annimon/stream/function/p0;)Lcom/annimon/stream/function/p0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/annimon/stream/function/l1;

.field final synthetic b:Lcom/annimon/stream/function/p0;


# direct methods
.method constructor <init>(Lcom/annimon/stream/function/l1;Lcom/annimon/stream/function/p0;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/annimon/stream/function/p0$a$b;->a:Lcom/annimon/stream/function/l1;

    .line 3
    iput-object p2, p0, Lcom/annimon/stream/function/p0$a$b;->b:Lcom/annimon/stream/function/p0;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public b(J)V
    .locals 1

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/annimon/stream/function/p0$a$b;->a:Lcom/annimon/stream/function/l1;

    .line 3
    invoke-interface {v0, p1, p2}, Lcom/annimon/stream/function/l1;->b(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    return-void

    .line 7
    :catchall_0
    iget-object v0, p0, Lcom/annimon/stream/function/p0$a$b;->b:Lcom/annimon/stream/function/p0;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-interface {v0, p1, p2}, Lcom/annimon/stream/function/p0;->b(J)V

    .line 14
    :cond_0
    return-void
.end method
