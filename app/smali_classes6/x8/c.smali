.class public final synthetic Lx8/c;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/google/android/gms/tasks/OnCompleteListener;


# instance fields
.field public final synthetic a:Lx8/h;


# direct methods
.method public synthetic constructor <init>(Lx8/h;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lx8/c;->a:Lx8/h;

    .line 6
    return-void
.end method


# virtual methods
.method public final onComplete(Lcom/google/android/gms/tasks/Task;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lx8/c;->a:Lx8/h;

    .line 3
    invoke-static {v0, p1}, Lx8/h;->q(Lx8/h;Lcom/google/android/gms/tasks/Task;)V

    .line 6
    return-void
.end method
