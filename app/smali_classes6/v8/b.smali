.class public final Lv8/b;
.super Ljava/lang/Object;
.source "ThirdPartChannelManager_Factory.java"

# interfaces
.implements Ldagger/internal/h;


# annotations
.annotation build Ldagger/internal/e;
.end annotation

.annotation build Ldagger/internal/w;
.end annotation

.annotation build Ldagger/internal/x;
    value = "javax.inject.Singleton"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ldagger/internal/h<",
        "Lv8/a;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Ldagger/internal/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldagger/internal/t<",
            "Landroid/content/Context;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>(Ldagger/internal/t;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "contextProvider"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldagger/internal/t<",
            "Landroid/content/Context;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lv8/b;->a:Ldagger/internal/t;

    .line 6
    return-void
.end method

.method public static a(Ldagger/internal/t;)Lv8/b;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "contextProvider"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldagger/internal/t<",
            "Landroid/content/Context;",
            ">;)",
            "Lv8/b;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lv8/b;

    .line 3
    invoke-direct {v0, p0}, Lv8/b;-><init>(Ldagger/internal/t;)V

    .line 6
    return-object v0
.end method

.method public static c(Landroid/content/Context;)Lv8/a;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "context"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lv8/a;

    .line 3
    invoke-direct {v0, p0}, Lv8/a;-><init>(Landroid/content/Context;)V

    .line 6
    return-object v0
.end method


# virtual methods
.method public b()Lv8/a;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lv8/b;->a:Ldagger/internal/t;

    .line 3
    invoke-interface {v0}, Lwb/c;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/content/Context;

    .line 9
    new-instance v1, Lv8/a;

    .line 11
    invoke-direct {v1, v0}, Lv8/a;-><init>(Landroid/content/Context;)V

    .line 14
    return-object v1
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lv8/b;->b()Lv8/a;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
