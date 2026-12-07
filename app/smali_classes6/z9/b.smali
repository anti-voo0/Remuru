.class public final Lz9/b;
.super Ljava/lang/Object;
.source "ContentDetectAlertGreenDao_Factory.java"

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
        "Lz9/a;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Ldagger/internal/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkid/database/KidContentDetectAlertDao;",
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
            "kidContentDetectAlertDaoProvider"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkid/database/KidContentDetectAlertDao;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lz9/b;->a:Ldagger/internal/t;

    .line 6
    return-void
.end method

.method public static a(Ldagger/internal/t;)Lz9/b;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "kidContentDetectAlertDaoProvider"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkid/database/KidContentDetectAlertDao;",
            ">;)",
            "Lz9/b;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lz9/b;

    .line 3
    invoke-direct {v0, p0}, Lz9/b;-><init>(Ldagger/internal/t;)V

    .line 6
    return-object v0
.end method

.method public static c(Lcom/sand/airdroidkid/database/KidContentDetectAlertDao;)Lz9/a;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "kidContentDetectAlertDao"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lz9/a;

    .line 3
    invoke-direct {v0, p0}, Lz9/a;-><init>(Lcom/sand/airdroidkid/database/KidContentDetectAlertDao;)V

    .line 6
    return-object v0
.end method


# virtual methods
.method public b()Lz9/a;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lz9/b;->a:Ldagger/internal/t;

    .line 3
    invoke-interface {v0}, Lwb/c;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/sand/airdroidkid/database/KidContentDetectAlertDao;

    .line 9
    new-instance v1, Lz9/a;

    .line 11
    invoke-direct {v1, v0}, Lz9/a;-><init>(Lcom/sand/airdroidkid/database/KidContentDetectAlertDao;)V

    .line 14
    return-object v1
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lz9/b;->b()Lz9/a;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
