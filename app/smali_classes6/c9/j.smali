.class public final Lc9/j;
.super Ljava/lang/Object;
.source "DispatcherModule_ProvidesDefaultDispatcherProviderFactory.java"

# interfaces
.implements Ldagger/internal/h;


# annotations
.annotation build Ldagger/internal/e;
.end annotation

.annotation build Ldagger/internal/w;
.end annotation

.annotation build Ldagger/internal/x;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ldagger/internal/h<",
        "Lc9/k;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Lc9/h;


# direct methods
.method private constructor <init>(Lc9/h;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "module"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lc9/j;->a:Lc9/h;

    .line 6
    return-void
.end method

.method public static a(Lc9/h;)Lc9/j;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "module"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lc9/j;

    .line 3
    invoke-direct {v0, p0}, Lc9/j;-><init>(Lc9/h;)V

    .line 6
    return-object v0
.end method

.method public static c(Lc9/h;)Lc9/k;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "instance"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    new-instance p0, Lc9/g;

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    return-object p0
.end method


# virtual methods
.method public b()Lc9/k;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lc9/j;->a:Lc9/h;

    .line 3
    invoke-static {v0}, Lc9/j;->c(Lc9/h;)Lc9/k;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public get()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lc9/j;->a:Lc9/h;

    .line 3
    invoke-static {v0}, Lc9/j;->c(Lc9/h;)Lc9/k;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
