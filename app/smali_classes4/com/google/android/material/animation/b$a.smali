.class Lcom/google/android/material/animation/b$a;
.super Ljava/lang/Object;
.source "AnimationCoordinator.java"

# interfaces
.implements Landroidx/dynamicanimation/animation/h$q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/animation/b;->i()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/google/android/material/animation/b;


# direct methods
.method constructor <init>(Lcom/google/android/material/animation/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/animation/b$a;->a:Lcom/google/android/material/animation/b;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public a(Landroidx/dynamicanimation/animation/h;ZFF)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1, p0}, Landroidx/dynamicanimation/animation/h;->n(Landroidx/dynamicanimation/animation/h$q;)V

    .line 4
    iget-object p1, p0, Lcom/google/android/material/animation/b$a;->a:Lcom/google/android/material/animation/b;

    .line 6
    invoke-static {p1}, Lcom/google/android/material/animation/b;->a(Lcom/google/android/material/animation/b;)V

    .line 9
    return-void
.end method
