.class public final Loa/d;
.super Ljava/lang/Object;
.source "AccessibilityEventFilterProvider_Factory.java"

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
        "Loa/c;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Ldagger/internal/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldagger/internal/t<",
            "Loa/f;",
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
            "characterAIAccessibilityEventFilterProvider"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldagger/internal/t<",
            "Loa/f;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Loa/d;->a:Ldagger/internal/t;

    .line 6
    return-void
.end method

.method public static a(Ldagger/internal/t;)Loa/d;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "characterAIAccessibilityEventFilterProvider"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldagger/internal/t<",
            "Loa/f;",
            ">;)",
            "Loa/d;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Loa/d;

    .line 3
    invoke-direct {v0, p0}, Loa/d;-><init>(Ldagger/internal/t;)V

    .line 6
    return-object v0
.end method

.method public static c(Loa/f;)Loa/c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "characterAIAccessibilityEventFilter"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Loa/c;

    .line 3
    invoke-direct {v0, p0}, Loa/c;-><init>(Loa/f;)V

    .line 6
    return-object v0
.end method


# virtual methods
.method public b()Loa/c;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Loa/d;->a:Ldagger/internal/t;

    .line 3
    invoke-interface {v0}, Lwb/c;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Loa/f;

    .line 9
    new-instance v1, Loa/c;

    .line 11
    invoke-direct {v1, v0}, Loa/c;-><init>(Loa/f;)V

    .line 14
    return-object v1
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Loa/d;->b()Loa/c;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
