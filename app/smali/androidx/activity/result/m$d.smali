.class public final Landroidx/activity/result/m$d;
.super Landroidx/activity/result/i;
.source "ActivityResultRegistry.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/activity/result/m;->n(Ljava/lang/String;Landroidx/lifecycle/o0;Lb/a;Landroidx/activity/result/a;)Landroidx/activity/result/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/activity/result/i<",
        "TI;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00028\u00002\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\u0008\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u001e\u0010\r\u001a\u000c\u0012\u0004\u0012\u00028\u0000\u0012\u0002\u0008\u00030\n8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\u000e"
    }
    d2 = {
        "androidx/activity/result/m$d",
        "Landroidx/activity/result/i;",
        "input",
        "Landroidx/core/app/g;",
        "options",
        "",
        "c",
        "(Ljava/lang/Object;Landroidx/core/app/g;)V",
        "d",
        "()V",
        "Lb/a;",
        "a",
        "()Lb/a;",
        "contract",
        "activity"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Landroidx/activity/result/m;

.field final synthetic b:Ljava/lang/String;

.field final synthetic c:Lb/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb/a<",
            "TI;TO;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/activity/result/m;Ljava/lang/String;Lb/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/activity/result/m;",
            "Ljava/lang/String;",
            "Lb/a<",
            "TI;TO;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/activity/result/m$d;->a:Landroidx/activity/result/m;

    .line 3
    iput-object p2, p0, Landroidx/activity/result/m$d;->b:Ljava/lang/String;

    .line 5
    iput-object p3, p0, Landroidx/activity/result/m$d;->c:Lb/a;

    .line 7
    invoke-direct {p0}, Landroidx/activity/result/i;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public a()Lb/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lb/a<",
            "TI;*>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/result/m$d;->c:Lb/a;

    .line 3
    return-object v0
.end method

.method public c(Ljava/lang/Object;Landroidx/core/app/g;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TI;",
            "Landroidx/core/app/g;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/result/m$d;->a:Landroidx/activity/result/m;

    .line 3
    invoke-static {v0}, Landroidx/activity/result/m;->c(Landroidx/activity/result/m;)Ljava/util/Map;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/activity/result/m$d;->b:Ljava/lang/String;

    .line 9
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Landroidx/activity/result/m$d;->c:Lb/a;

    .line 15
    if-eqz v0, :cond_0

    .line 17
    check-cast v0, Ljava/lang/Number;

    .line 19
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 22
    move-result v0

    .line 23
    iget-object v1, p0, Landroidx/activity/result/m$d;->a:Landroidx/activity/result/m;

    .line 25
    invoke-static {v1}, Landroidx/activity/result/m;->d(Landroidx/activity/result/m;)Ljava/util/List;

    .line 28
    move-result-object v1

    .line 29
    iget-object v2, p0, Landroidx/activity/result/m$d;->b:Ljava/lang/String;

    .line 31
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 34
    :try_start_0
    iget-object v1, p0, Landroidx/activity/result/m$d;->a:Landroidx/activity/result/m;

    .line 36
    iget-object v2, p0, Landroidx/activity/result/m$d;->c:Lb/a;

    .line 38
    invoke-virtual {v1, v0, v2, p1, p2}, Landroidx/activity/result/m;->k(ILb/a;Ljava/lang/Object;Landroidx/core/app/g;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    return-void

    .line 42
    :catch_0
    move-exception p1

    .line 43
    iget-object p2, p0, Landroidx/activity/result/m$d;->a:Landroidx/activity/result/m;

    .line 45
    invoke-static {p2}, Landroidx/activity/result/m;->d(Landroidx/activity/result/m;)Ljava/util/List;

    .line 48
    move-result-object p2

    .line 49
    iget-object v0, p0, Landroidx/activity/result/m$d;->b:Ljava/lang/String;

    .line 51
    invoke-interface {p2, v0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 54
    throw p1

    .line 55
    :cond_0
    new-instance p2, Ljava/lang/StringBuilder;

    .line 57
    const-string v0, "Attempting to launch an unregistered ActivityResultLauncher with contract "

    .line 59
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 62
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 65
    const-string v0, " and input "

    .line 67
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 73
    const-string p1, ". You must ensure the ActivityResultLauncher is registered before calling launch()."

    .line 75
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    move-result-object p1

    .line 82
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 84
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 87
    move-result-object p1

    .line 88
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 91
    throw p2
.end method

.method public d()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/result/m$d;->a:Landroidx/activity/result/m;

    .line 3
    iget-object v1, p0, Landroidx/activity/result/m$d;->b:Ljava/lang/String;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/activity/result/m;->r(Ljava/lang/String;)V

    .line 8
    return-void
.end method
