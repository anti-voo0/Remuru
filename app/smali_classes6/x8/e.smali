.class public final synthetic Lx8/e;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/google/android/gms/tasks/OnFailureListener;


# instance fields
.field public final synthetic a:Lx8/h;


# direct methods
.method public synthetic constructor <init>(Lx8/h;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lx8/e;->a:Lx8/h;

    .line 6
    return-void
.end method


# virtual methods
.method public final onFailure(Ljava/lang/Exception;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lx8/e;->a:Lx8/h;

    .line 3
    invoke-static {v0, p1}, Lx8/h;->p(Lx8/h;Ljava/lang/Exception;)V

    .line 6
    return-void
.end method
