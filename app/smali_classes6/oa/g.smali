.class public final Loa/g;
.super Ljava/lang/Object;
.source "CharacterAIAccessibilityEventFilter_Factory.java"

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
        "Loa/f;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Ldagger/internal/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkid/common/configs/log/e;",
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
            "log4jUtilsProvider"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkid/common/configs/log/e;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Loa/g;->a:Ldagger/internal/t;

    .line 6
    return-void
.end method

.method public static a(Ldagger/internal/t;)Loa/g;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "log4jUtilsProvider"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkid/common/configs/log/e;",
            ">;)",
            "Loa/g;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Loa/g;

    .line 3
    invoke-direct {v0, p0}, Loa/g;-><init>(Ldagger/internal/t;)V

    .line 6
    return-object v0
.end method

.method public static c(Lcom/sand/airdroidkid/common/configs/log/e;)Loa/f;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "log4jUtils"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Loa/f;

    .line 3
    invoke-direct {v0, p0}, Loa/f;-><init>(Lcom/sand/airdroidkid/common/configs/log/e;)V

    .line 6
    return-object v0
.end method


# virtual methods
.method public b()Loa/f;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Loa/g;->a:Ldagger/internal/t;

    .line 3
    invoke-interface {v0}, Lwb/c;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/sand/airdroidkid/common/configs/log/e;

    .line 9
    new-instance v1, Loa/f;

    .line 11
    invoke-direct {v1, v0}, Loa/f;-><init>(Lcom/sand/airdroidkid/common/configs/log/e;)V

    .line 14
    return-object v1
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Loa/g;->b()Loa/f;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
