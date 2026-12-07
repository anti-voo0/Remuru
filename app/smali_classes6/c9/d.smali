.class public final Lc9/d;
.super Ljava/lang/Object;
.source "ConfigModule_ProvideAppConfigFactory.java"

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
        "Lcom/sand/airdroidkid/common/configs/app/a;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Lc9/c;


# direct methods
.method private constructor <init>(Lc9/c;)V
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
    iput-object p1, p0, Lc9/d;->a:Lc9/c;

    .line 6
    return-void
.end method

.method public static a(Lc9/c;)Lc9/d;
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
    new-instance v0, Lc9/d;

    .line 3
    invoke-direct {v0, p0}, Lc9/d;-><init>(Lc9/c;)V

    .line 6
    return-object v0
.end method

.method public static c(Lc9/c;)Lcom/sand/airdroidkid/common/configs/app/a;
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
    invoke-virtual {p0}, Lc9/c;->a()Lcom/sand/airdroidkid/common/configs/app/a;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Ldagger/internal/s;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    check-cast p0, Lcom/sand/airdroidkid/common/configs/app/a;

    .line 10
    return-object p0
.end method


# virtual methods
.method public b()Lcom/sand/airdroidkid/common/configs/app/a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lc9/d;->a:Lc9/c;

    .line 3
    invoke-static {v0}, Lc9/d;->c(Lc9/c;)Lcom/sand/airdroidkid/common/configs/app/a;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public get()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lc9/d;->a:Lc9/c;

    .line 3
    invoke-static {v0}, Lc9/d;->c(Lc9/c;)Lcom/sand/airdroidkid/common/configs/app/a;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
