.class public final synthetic Lcom/google/firebase/components/n;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/google/firebase/components/u;

.field public final synthetic b:Lr6/b;


# direct methods
.method public synthetic constructor <init>(Lcom/google/firebase/components/u;Lr6/b;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/firebase/components/n;->a:Lcom/google/firebase/components/u;

    .line 6
    iput-object p2, p0, Lcom/google/firebase/components/n;->b:Lr6/b;

    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/components/n;->a:Lcom/google/firebase/components/u;

    .line 3
    iget-object v1, p0, Lcom/google/firebase/components/n;->b:Lr6/b;

    .line 5
    invoke-virtual {v0, v1}, Lcom/google/firebase/components/u;->a(Lr6/b;)V

    .line 8
    return-void
.end method
